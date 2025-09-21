package com.hundaol.redux

import com.hundaol.redux.core.Middleware
import com.hundaol.redux.core.Reducer

data class CountAction(val amount: Int)
data class CountState(val count: Int = 0)

val countReducer: Reducer<CountState, CountAction> =
    { state, action -> state.copy(count = state.count + action.amount) }

val plexMiddleware: Middleware<CountState, CountAction> = { dispatcher, stateProvider ->
    { next ->
        { action ->
            when (action.amount) {
                0 -> {}
                10 -> next(CountAction(100))
                20 -> dispatcher(CountAction(10))
                else -> next(action)
            }
        }
    }
}

data class AppendAction(val string: String)
data class AppendState(val string: String = "")

val appendReducer: Reducer<AppendState, AppendAction> = { state, action ->
    state.copy(string = "${state.string}${action.string}")
}

fun noop(vararg a: Any) {}