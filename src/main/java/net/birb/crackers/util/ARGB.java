package net.birb.crackers.util;

/**
 * Tiny packed-colour helper.
 * <p>
 * The finders tag their hits with a colour, but Crackers no longer renders
 * anything in the world, so the value is only ever stored (see
 * {@link net.birb.crackers.render.Cuboid}). Vanilla's colour utility class has
 * been renamed several times across Minecraft versions ({@code FastColor} ->
 * {@code ARGB}), so we keep our own trivial version-independent replacement and
 * the finders simply import this one instead.
 */
public final class ARGB {

    private ARGB() {
    }

    /** Opaque colour from 0-255 red/green/blue components. */
    public static int color(int red, int green, int blue) {
        return 0xFF000000 | ((red & 0xFF) << 16) | ((green & 0xFF) << 8) | (blue & 0xFF);
    }
}
