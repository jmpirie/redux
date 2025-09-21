package com.hundaol.redux.core

import com.hundaol.redux.AppendAction
import com.hundaol.redux.AppendState
import com.hundaol.redux.appendReducer
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class BeforeMiddlewareSpec : FunSpec({

    test("noop") {
        val store = store(
            AppendState(),
            appendReducer,
            listOf(
                beforeMiddleware { dispatcher, next, state, action -> }
            )
        )
        store.dispatch(AppendAction("yabba"))
        store.dispatch(AppendAction("dabba"))
        store.dispatch(AppendAction("doo"))
        store.stateProvider().string.shouldBe("")
    }

    test("next uppercase") {
        val store = store(
            AppendState(),
            appendReducer,
            listOf(
                beforeMiddleware { dispatcher, next, state, action ->
                    next(AppendAction(action.string.uppercase()))
                }
            )
        )
        store.dispatch(AppendAction("yabba"))
        store.dispatch(AppendAction("dabba"))
        store.dispatch(AppendAction("doo"))
        store.stateProvider().string.shouldBe("YABBADABBADOO")
    }

    test("next then dispatch uppercase") {
        val store = store(
            AppendState(),
            appendReducer,
            listOf(
                beforeMiddleware { dispatcher, next, state, action ->
                    next(action)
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

    test("dispatch uppercase then next") {
        val store = store(
            AppendState(),
            appendReducer,
            listOf(
                beforeMiddleware { dispatcher, next, state, action ->
                    if (action.string.toCharArray().any { it.isLowerCase() })
                        dispatcher(AppendAction(action.string.uppercase()))
                    next(action)
                }
            )
        )
        store.dispatch(AppendAction("yabba"))
        store.dispatch(AppendAction("dabba"))
        store.dispatch(AppendAction("doo"))
        store.stateProvider().string.shouldBe("YABBAyabbaDABBAdabbaDOOdoo")
    }
})
