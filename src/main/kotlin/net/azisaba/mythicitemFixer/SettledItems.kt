package net.azisaba.mythicitemFixer

import org.bukkit.inventory.ItemStack

/**
 * Item stacks already found to need no change, so repeated scans (join, world change, closing a chest,
 * the periodic scan) skip them instead of comparing them with the MythicMobs definitions again.
 * Keyed by the stack's content (amount ignored), least recently used entries are dropped past [limit].
 * Must be cleared whenever the definitions or exclusions change. Main thread only.
 */
class SettledItems(private val limit: Int = 8192) {
    private val items = object : LinkedHashMap<ItemStack, Boolean>(256, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<ItemStack, Boolean>?): Boolean = size > limit
    }

    fun contains(item: ItemStack): Boolean = items.containsKey(item.asOne())

    fun add(item: ItemStack) {
        items[item.asOne()] = true
    }

    fun clear() = items.clear()
}
