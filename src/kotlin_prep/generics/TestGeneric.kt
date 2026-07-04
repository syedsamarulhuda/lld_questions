package kotlin_prep.generics

class TestGeneric<T> {

    fun printValue(
        value: T
    ) {
        println(value)
    }

    fun <R> print(
        value: R
    ) {
        println(value)
    }
}