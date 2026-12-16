package dev.mingull.core.menuKit

enum class Rows(val rows: Int) {
    ONE(1),
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6);

    val slots = rows * 9
}
