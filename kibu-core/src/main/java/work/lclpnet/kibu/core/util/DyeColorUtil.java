package work.lclpnet.kibu.core.util;

import net.minecraft.util.CommonColors;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.level.block.ColorCollection;
import net.minecraft.world.level.material.MapColor;

/**
 * Color values of {@link DyeColor}.
 */
public final class DyeColorUtil {

    /**
     * Opaque ARGB text colors, as {@code DyeColor.getTextColor()} provided them before Minecraft 26.4.
     * Vanilla only keeps these in the client-only {@code AbstractSignRenderer.BRIGHT_TEXT_COLORS}.
     */
    public static final ColorCollection<Integer> TEXT_COLORS = new ColorCollection<>(
            0xFFFFFFFF, // white
            0xFFFF681F, // orange
            0xFFFF00FF, // magenta
            0xFF9AC0CD, // light blue
            0xFFFFFF00, // yellow
            0xFFBFFF00, // lime
            0xFFFF69B4, // pink
            0xFF808080, // gray
            0xFFD3D3D3, // light gray
            0xFF00FFFF, // cyan
            0xFFA020F0, // purple
            0xFF0000FF, // blue
            0xFF8B4513, // brown
            0xFF00FF00, // green
            0xFFFF0000, // red
            0xFF000000  // black
    );

    private DyeColorUtil() {}

    /**
     * @param color The dye color.
     * @return The opaque ARGB texture tint color, formerly {@code DyeColor.getTextureDiffuseColor()}.
     */
    public static int getTextureDiffuseColor(DyeColor color) {
        return CommonColors.TEXTURE_TINT_COLORS.pick(color);
    }

    /**
     * @param color The dye color.
     * @return The RGB firework color (no alpha), formerly {@code DyeColor.getFireworkColor()}.
     */
    public static int getFireworkColor(DyeColor color) {
        return FireworkExplosion.defaultFireworkTint(color);
    }

    /**
     * @param color The dye color.
     * @return The opaque ARGB text color, formerly {@code DyeColor.getTextColor()}.
     */
    public static int getTextColor(DyeColor color) {
        return TEXT_COLORS.pick(color);
    }

    /**
     * @param color The dye color.
     * @return The map color, formerly {@code DyeColor.getMapColor()}.
     */
    public static MapColor getMapColor(DyeColor color) {
        return MapColor.DYE_TO_DEFAULT_COLOR.pick(color);
    }
}
