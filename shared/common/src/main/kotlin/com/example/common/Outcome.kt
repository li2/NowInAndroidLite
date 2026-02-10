package org.kotlin.kmpspike.common

sealed class Outcome<out Success, out Failure> {
    data class Success<out Success>(val value: Success) : Outcome<Success, Nothing>()
    data class Failure<out Failure>(val value: Failure) : Outcome<Nothing, Failure>()
}

inline infix fun <Success, Failure, TransformedSuccess> Outcome<Success, Failure>.flatMap(
    transform: (Success) -> Outcome<TransformedSuccess, Failure>
): Outcome<TransformedSuccess, Failure> = when (this) {
    is Outcome.Success -> transform(this.value)
    is Outcome.Failure -> this
}

inline fun <Success, Failure> Outcome<Success, Failure>.getOrNull(): Success? = when (this) {
    is Outcome.Failure -> null
    is Outcome.Success -> this.value
}
