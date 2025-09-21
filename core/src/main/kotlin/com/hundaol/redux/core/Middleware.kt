package com.hundaol.redux.core

typealias Middleware<S, A> = (Dispatcher<A>, StateProvider<S>) -> (Dispatcher<A>) -> Dispatcher<A>

fun <S : Any, A : Any> beforeMiddleware(
    block: (Dispatcher<A>, Dispatcher<A>, S, A) -> Unit,
): Middleware<S, A> = { dispatcher, stateProvider ->
    { next ->
        { action ->
            block(dispatcher, next, stateProvider(), action)
        }
    }
}

fun <S : Any, A : Any> afterMiddleware(
    block: (Dispatcher<A>, S, S, A) -> Unit,
): Middleware<S, A> = { dispatcher, stateProvider ->
    { next ->
        { action ->
            val beforeState = stateProvider()
            next(action)
            val afterState = stateProvider()
            block(dispatcher, beforeState, afterState, action)
        }
    }
}

fun <S : Any, A : Any> inspectMiddleware(
    onBeforeState: (Int, S) -> Unit = { _, _ -> },
    onAction: (Int, A) -> Unit = { _, _ -> },
    onAfterState: (Int, S) -> Unit = { _, _ -> },
): Middleware<S, A> {
    var actionCount = 0
    return { _, stateProvider ->
        { next ->
            { action ->
                val i = actionCount++

                val state0 = stateProvider()
                onBeforeState(i, state0)

                onAction(i, action)
                next(action)

                val state1 = stateProvider()
                onAfterState(i, state1)
            }
        }
    }
}

fun <S : Any, A : Any> logMiddleware(
    logBefore: Boolean = true,
    logAction: Boolean = true,
    logAfter: Boolean = true,
    formatState: (S) -> String = { it.toString() },
    formatAction: (A) -> String = { it.toString() },
): Middleware<S, A> {
    return inspectMiddleware(
        onBeforeState = { i, state ->
            println("vvv")
            if (logBefore) println("BEFORE ($i): ${formatState(state)}")
        },
        onAction = { i, action ->
            if (logAction) println("ACTION ($i): ${formatAction(action)}")
        },
        onAfterState = { i, state ->
            if (logAfter) println("AFTER ($i): ${formatState(state)}")
            println("^^^")
        },
    )
}
