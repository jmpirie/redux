package com.hundaol.redux.core

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class StateProviderSpec : FunSpec({

    test("map") {
        val stateProvider0: StateProvider<String> = { "yabba" }
        val stateProvider1 = stateProvider0.map { it.length }
        stateProvider0().shouldBe("yabba")
        stateProvider1().shouldBe(5)
        stateProvider0().shouldBe("yabba")
        stateProvider1().shouldBe(5)
    }
})