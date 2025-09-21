package com.hundaol.redux.core

typealias Dispatcher<A> = (A) -> Unit

fun <S : Any, A : Any> Store<S, A>.dispatch(action: A) {
    dispatcher(action)
}

fun <A : Any, B : Any> Dispatcher<A>.map(
    block: (B) -> A,
): Dispatcher<B> = { b ->
    this@map(block(b))
}
