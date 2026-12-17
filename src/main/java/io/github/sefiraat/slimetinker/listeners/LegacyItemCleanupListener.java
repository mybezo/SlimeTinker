package io.github.sefiraat.slimetinker.listeners;

import io.github.sefiraat.slimetinker.utils.ItemUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

/**
 * Cleans up Tinker's items made before some traits were disabled
 * (removes the disabled trait lines and caps enchantment levels).
 */
public class LegacyItemCleanupListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        cleanAll(event.getPlayer());
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) {
        if (event.getPlayer() instanceof Player player) {
            cleanAll(player);
        }
    }

    @EventHandler
    public void onHeld(PlayerItemHeldEvent event) {
        PlayerInventory inventory = event.getPlayer().getInventory();
        ItemStack item = inventory.getItem(event.getNewSlot());
        if (ItemUtils.cleanupLegacyItem(item)) {
            inventory.setItem(event.getNewSlot(), item);
        }
    }

    private static void cleanAll(Player player) {
        PlayerInventory inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            ItemStack item = inventory.getItem(slot);
            if (ItemUtils.cleanupLegacyItem(item)) {
                inventory.setItem(slot, item);
            }
        }
    }
}
