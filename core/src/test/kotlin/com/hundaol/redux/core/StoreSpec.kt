package com.hundaol.redux.core

import com.hundaol.redux.AppendAction
import com.hundaol.redux.AppendState
import com.hundaol.redux.appendReducer
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class DefaultStoreSpec : FunSpec({

    test("middleware order") {
        val actions = mutableListOf<String>()
        val store = store(
            AppendState(),
            appendReducer,
            listOf(
                { dispatcher, stateProvider ->
                    { next ->
                        { action ->
                            actions.add("one:before:${action.string}")
                            next(action)
                            actions.add("one:after:${action.string}")
                        }
                    }
                },
                { dispatcher, stateProvider ->
                    { next ->
                        { action ->
                            actions.add("two:before:${action.string}")
                            next(action)
                            actions.add("two:after:${action.string}")
                        }
                    }
                },
            )
        )
        store.dispatch(AppendAction("hello"))
        store.dispatch(AppendAction("world"))
        store.stateProvider().string.shouldBe("helloworld")

        var i = 0
        actions.getOrNull(i++).shouldBe("one:before:hello")
        actions.getOrNull(i++).shouldBe("two:before:hello")
        actions.getOrNull(i++).shouldBe("two:after:hello")
        actions.getOrNull(i++).shouldBe("one:after:hello")
        actions.getOrNull(i++).shouldBe("one:before:world")
        actions.getOrNull(i++).shouldBe("two:before:world")
        actions.getOrNull(i++).shouldBe("two:after:world")
        actions.getOrNull(i++).shouldBe("one:after:world")
        actions.getOrNull(i++).shouldBe(null)
    }
})
