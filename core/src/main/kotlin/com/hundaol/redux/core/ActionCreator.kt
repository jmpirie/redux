package com.hundaol.redux.core

typealias ActionCreator<S, A> = (S) -> A?

fun <S : Any, A : Any> Store<S, A>.dispatch(actionCreator: ActionCreator<S, A>) {
    actionCreator(stateProvider())?.let { action ->
        dispatcher(action)
    }
}
