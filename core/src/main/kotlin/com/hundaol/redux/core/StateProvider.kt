package com.hundaol.redux.core

typealias StateProvider<S> = () -> S

fun <S : Any, T : Any> StateProvider<S>.map(
    block: (S) -> T,
): StateProvider<T> = { block(this@map()) }