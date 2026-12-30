package io.github.steelstormglitch.godcraft;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;

@Mod(GodCraft.MOD_ID)
public final class GodCraft {
    public static final String MOD_ID = "godcraft";

    public GodCraft() {
        LogUtils.getLogger().info("GodCraft initialized");
    }
}
