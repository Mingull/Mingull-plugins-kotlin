package dev.mingull.core.menuKit.exceptions

open class MenuManagerException : Exception {
    constructor() : super()

    constructor(message: String) : super("[MenuManager] $message")

    constructor(message: String, cause: Throwable) : super("[MenuManager] $message", cause)

    constructor(cause: Throwable) : super(cause)
}
