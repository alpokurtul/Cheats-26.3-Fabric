package com.benim.mappreview;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

import java.util.HashMap;
import java.util.Map;

/** Harita verisini bir doku olarak önbelleğe alır ve önizleme olarak çizer. */
public final class MapPreviewRenderer {
    private static final int SIZE = 128;
    /** Veri değişmese de bu kadar tick'te bir yeniden yüklenir (sunucudan gelen güncellemeler için). */
    private static final int REFRESH_TICKS = 40;
    private static final Map<Integer, Cache> CACHE = new HashMap<>();
    private static int tickCounter;

    private MapPreviewRenderer() {
    }

    private static final class Cache {
        final Identifier id;
        final DynamicTexture texture;
        MapItemSavedData source;
        int updatedAt = Integer.MIN_VALUE;

        Cache(Identifier id, DynamicTexture texture) {
            this.id = id;
            this.texture = texture;
        }
    }

    public static void tick() {
        tickCounter++;
    }

    /** Fare bir harita eşyasının üstündeyken çağrılır. (x, y) çizimin sol üst köşesidir. */
    public static void draw(GuiGraphicsExtractor g, ItemStack stack, int x, int y) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || stack.getItem() != Items.FILLED_MAP) return;

        MapId mapId = stack.get(DataComponents.MAP_ID);
        if (mapId == null) return;

        MapItemSavedData data = MapItem.getSavedData(stack, mc.level);
        if (data == null) {
            g.text(mc.font, "Harita verisi henüz gelmedi", x, y, 0xFFFFFFFF);
            return;
        }

        Cache cache = CACHE.computeIfAbsent(mapId.id(), MapPreviewRenderer::create);
        if (cache.source != data || tickCounter - cache.updatedAt > REFRESH_TICKS) {
            upload(cache, data);
        }
        g.blit(cache.id, x, y, SIZE, SIZE, 0f, 0f, (float) SIZE, (float) SIZE);
    }

    private static Cache create(int mapIdValue) {
        Identifier id = Identifier.fromNamespaceAndPath("mappreview", "map_" + mapIdValue);
        DynamicTexture texture = new DynamicTexture("mappreview_" + mapIdValue, SIZE, SIZE, false);
        Minecraft.getInstance().getTextureManager().register(id, texture);
        return new Cache(id, texture);
    }

    private static void upload(Cache cache, MapItemSavedData data) {
        NativeImage pixels = cache.texture.getPixels();
        byte[] colors = data.colors;
        for (int i = 0; i < SIZE * SIZE && i < colors.length; i++) {
            int packed = colors[i] & 0xFF;
            int px = i % SIZE;
            int py = i / SIZE;
            if (packed == 0) {
                pixels.setPixel(px, py, 0);
                continue;
            }
            int argb = MapColor.getColorFromPackedId(packed);
            int r = (argb >> 16) & 0xFF;
            int gr = (argb >> 8) & 0xFF;
            int b = argb & 0xFF;
            // NativeImage ABGR bekler
            pixels.setPixel(px, py, 0xFF000000 | (b << 16) | (gr << 8) | r);
        }
        cache.texture.upload();
        cache.source = data;
        cache.updatedAt = tickCounter;
    }
}
