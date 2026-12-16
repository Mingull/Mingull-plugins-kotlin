package dev.mingull.core.menuKit

import net.kyori.adventure.text.Component
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.ItemMeta

class Icon private constructor(val itemStack: ItemStack, val meta: ItemMeta?) {
    var playerAction: ((Player) -> Unit)? = null
    var eventAction: ((Player, InventoryClickEvent) -> Unit)? = null

    val item: ItemStack
        get() = itemStack.clone()

    val material: Material
        get() = itemStack.type

    var amount: Int
        get() = itemStack.amount
        set(value) {
            itemStack.amount = value
        }

    val lore: List<Component>
        get() = meta?.lore() ?: emptyList()

    constructor(material: Material) : this(material, Component.text(material.name))

    constructor(material: Material, amount: Int) : this(material, Component.text(material.name), amount)

    constructor(material: Material, name: Component) : this(material, name, 1)

    constructor(material: Material, name: Component, amount: Int) : this(ItemStack(material, amount)) {
        setDisplayName(name)
    }

    private constructor(item: ItemStack) : this(item, item.itemMeta)

    companion object {
        @JvmStatic
        fun from(item: ItemStack): Icon = Icon(item)
    }

    fun setDisplayName(displayName: Component): Icon = apply {
        meta?.displayName(displayName)
        itemStack.itemMeta = meta
    }

    fun getDisplayName(): Component? = meta?.displayName()

    fun setMaterial(material: Material): Icon {
        return Icon(material, getDisplayName() ?: Component.empty(), amount)
            .setLore(*lore.toTypedArray())
            .setActionIfPresent(playerAction, eventAction)
    }

    fun addLore(loreText: Component?): Icon = apply {
        if (loreText == null) return@apply

        val lore = lore.toMutableList()
        lore.add(loreText)

        setLore(*lore.toTypedArray())
    }

    fun addEmptyLore(): Icon = addLore(Component.empty())

    fun setLore(vararg loreLines: Component): Icon = apply {
        meta?.lore(loreLines.toList())
        itemStack.itemMeta = meta
    }

    fun <T : ItemMeta> addMetadata(metaClass: Class<T>, consumer: (T) -> Unit): Icon = apply {
        val metadata = meta ?: return@apply

        if (metaClass.isInstance(metadata)) {
            consumer(metaClass.cast(metadata))
            itemStack.itemMeta = metadata
        }
    }

    fun addMetadata(consumer: (ItemMeta) -> Unit): Icon = apply {
        val metadata = meta ?: return@apply

        consumer(metadata)
        itemStack.itemMeta = metadata
    }

    fun hasMetadata(): Boolean = meta != null && itemStack.hasItemMeta()

    fun setAction(action: (Player) -> Unit): Icon = apply {
        playerAction = action
        eventAction = null
    }

    fun setAction(action: (Player, InventoryClickEvent) -> Unit): Icon = apply {
        eventAction = action
        playerAction = null
    }

    fun click(player: Player) {
        playerAction?.invoke(player)
    }

    fun click(player: Player, event: InventoryClickEvent) {
        eventAction?.invoke(player, event)
    }

    private fun setActionIfPresent(
        playerAction: ((Player) -> Unit)?,
        eventAction: ((Player, InventoryClickEvent) -> Unit)?
    ): Icon = apply {
        this.playerAction = playerAction
        this.eventAction = eventAction
    }
}