package dev.fernandfable.world;

import net.minecraft.world.level.Level;

/** Four gentle seasons, each lasting seven Minecraft days (28-day year). */
public enum Season {
    SPRING, SUMMER, AUTUMN, WINTER;

    public static Season at(Level level) {
        long day = Math.max(0L, level.getDayTime() / 24000L);
        return values()[(int)((day / 7L) % 4L)];
    }

    public static int dayOfSeason(Level level) {
        long day = Math.max(0L, level.getDayTime() / 24000L);
        return (int)(day % 7L) + 1;
    }

    public static long year(Level level) {
        long day = Math.max(0L, level.getDayTime() / 24000L);
        return day / 28L + 1L;
    }
}
