package dev.veyl.hitbox;

import net.fabricmc.api.ClientModInitializer;

public final class VeylHitboxClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HitboxConfig.load();
        System.out.println("[Veyl-Hitbox] Loaded. Extra targeting margin: " + HitboxConfig.getExtraMargin());
    }
}
