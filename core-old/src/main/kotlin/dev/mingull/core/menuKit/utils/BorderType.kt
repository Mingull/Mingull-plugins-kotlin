package dev.mingull.core.menuKit.utils

enum class BorderType(val type: String) {
    FULL("full"),
    TOP("top"),
    BOTTOM("bottom"),
    TOP_BOTTOM("top_bottom"),
    LEFT("left"),
    RIGHT("right"),
    LEFT_RIGHT("left_right"),
    NONE("none");

    companion object {
        fun fromString(text: String): BorderType? {
            for (b in entries) {
                if (b.type.equals(text, ignoreCase = true)) {
                    return b
                }
            }
            return null
        }
    }
}
