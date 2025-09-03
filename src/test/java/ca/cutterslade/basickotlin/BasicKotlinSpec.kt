package ca.cutterslade.basickotlin

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.booleans.shouldBeTrue

class BasicKotlinSpec: FunSpec({
  test("hello world test") {
    true.shouldBeTrue()
  }
})
