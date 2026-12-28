package com.edgerunners.sandevistan.client.animation;

import com.edgerunners.sandevistan.SandevistanMod;
import dev.kosmx.playerAnim.api.layered.AnimationStack;
import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.api.layered.ModifierLayer;
import dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.core.data.KeyframeAnimation;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.ResourceLocation;

public final class SandevistanAnimator {

    private static final ResourceLocation ACTIVATION_ANIM =
            new ResourceLocation(SandevistanMod.MODID, "sandevistan_activate");

    private static final ModifierLayer<IAnimation> LAYER = new ModifierLayer<>();
    private static boolean registered = false;

    private SandevistanAnimator() {
    }

    public static void ensureRegistered(LocalPlayer player) {
        if (registered) {
            return;
        }
        AnimationStack stack = PlayerAnimationAccess.getPlayerAnimLayer(player);
        stack.addAnimLayer(1500, LAYER);
        registered = true;
    }

    public static void playActivation(LocalPlayer player) {
        ensureRegistered(player);
        try {
            KeyframeAnimation animation = PlayerAnimationRegistry.getAnimation(ACTIVATION_ANIM);
            if (animation != null) {
                LAYER.setAnimation(new KeyframeAnimationPlayer(animation));
            }
        } catch (Throwable ignored) {
        }
    }

    public static void stop() {
        LAYER.setAnimation(null);
    }
}
