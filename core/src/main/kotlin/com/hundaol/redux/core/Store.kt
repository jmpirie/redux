package com.hundaol.redux.core

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.update

interface Store<S : Any, A : Any> {
    val dispatcher: Dispatcher<A>
    val stateProvider: StateProvider<S>
    val state: S

    val states: StateFlow<S>
}

fun <S : Any, A : Any> store(
    initialState: S,
    reducer: Reducer<S, A>,
    middleware: List<Middleware<S, A>> = emptyList(),
): Store<S, A> = DefaultStore(
    initialState = initialState,
    reducer = reducer,
    middleware = middleware,
)

internal class DefaultStore<S : Any, A : Any>(
    initialState: S,
    private val reducer: Reducer<S, A>,
    middleware: List<Middleware<S, A>> = emptyList(),
) : Store<S, A> {

    private val _states = MutableStateFlow(initialState)
    override val states = _states.asStateFlow()

    override val state: S get() = states.value

    override val stateProvider: StateProvider<S> = { state }

    private var depth: Int = 0

    override val dispatcher: Dispatcher<A> = { action ->
        _dispatcher(action)
    }

    private val _dispatcher: Dispatcher<A> = middleware
        .reversed()
        .fold(
            initial = { a ->
                depth++ == 0 || throw Throwable("Concurrent or re-entrant action dispatch")
                _states.update { s -> reducer(s, a) }
                --depth == 0 || throw Throwable("Concurrent or re-entrant action dispatch")
            },
            operation = { next, middleware ->
                middleware(dispatcher, stateProvider)(next)
            })
}
