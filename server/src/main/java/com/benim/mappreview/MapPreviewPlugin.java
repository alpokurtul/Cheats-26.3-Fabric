package com.benim.mappreview;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Bir GUI (ör. /ah) açıldığında içindeki harita eşyalarının verisini oyuncuya gönderir.
 * Böylece istemci eşyayı almadan map resmini çizebilir.
 */
public class MapPreviewPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onOpen(InventoryOpenEvent event) {
        if (!(event.getPlayer() instanceof Player player)) return;
        Inventory top = event.getView().getTopInventory();

        // GUI'ler eşyaları bazen gecikmeli yükler, bu yüzden birkaç kez gönder
        for (long delay : new long[]{1L, 10L, 40L}) {
            getServer().getScheduler().runTaskLater(this, () -> sendMaps(player, top), delay);
        }
    }

    private void sendMaps(Player player, Inventory inv) {
        if (!player.isOnline()) return;
        for (ItemStack item : inv.getContents()) {
            if (item == null || item.getType() != Material.FILLED_MAP) continue;
            if (item.getItemMeta() instanceof MapMeta meta && meta.hasMapView()) {
                player.sendMap(meta.getMapView());
            }
        }
    }
}
