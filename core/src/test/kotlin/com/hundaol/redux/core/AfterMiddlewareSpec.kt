package com.hundaol.redux.core

import com.hundaol.redux.AppendAction
import com.hundaol.redux.AppendState
import com.hundaol.redux.appendReducer
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class AfterMiddlewareSpec : FunSpec({

    test("noop") {
        val store = store(
            AppendState(),
            appendReducer,
            listOf(
                afterMiddleware { dispatcher, beforeState, afterState, action -> }
            )
        )
        store.dispatch(AppendAction("yabba"))
        store.dispatch(AppendAction("dabba"))
        store.dispatch(AppendAction("doo"))
        store.stateProvider().string.shouldBe("yabbadabbadoo")
    }

    test("dispatch uppercase") {
        val store = store(
            AppendState(),
            appendReducer,
            listOf(
                afterMiddleware { dispatcher, beforeState, afterState, action ->
                    if (action.string.toCharArray().any { it.isLowerCase() })
                        dispatcher(AppendAction(action.string.uppercase()))
                }
            )
        )
        store.dispatch(AppendAction("yabba"))
        store.dispatch(AppendAction("dabba"))
        store.dispatch(AppendAction("doo"))
        store.stateProvider().string.shouldBe("yabbaYABBAdabbaDABBAdooDOO")
    }
})
