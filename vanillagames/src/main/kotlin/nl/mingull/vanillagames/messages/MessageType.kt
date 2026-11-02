package nl.mingull.vanillagames.messages

enum class MessageType(val path: String, val isList: Boolean) {
    // plugin
    PLUGIN_RELOAD_SUCCESS("plugin.reload-success"),
    PLUGIN_RELOAD_FAILURE("plugin.reload-failure"),

    // Command
    COMMAND_PLAYER_ONLY("command.player-only"),
    COMMAND_INVALID_USAGE("command.invalid-usage"),
    COMMAND_NO_PERMISSION("command.no-permission"),
    COMMAND_UNKNOWN("command.unknown");

    constructor(path: String) : this(path, false)
}