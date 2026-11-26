package com.shotadft.morefix.neoforge;

import net.neoforged.fml.common.Mod;

import com.shotadft.morefix.MoreFix;

@Mod(MoreFix.MOD_ID)
public final class MoreFixNeoForge {
    public MoreFixNeoForge() {
        // Run our common setup.
        MoreFix.init();
    }
}
