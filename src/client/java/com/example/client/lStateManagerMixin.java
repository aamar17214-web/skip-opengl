package com.example.mixin.client;

import com.mojang.blaze3d.platform.GlStateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = GlStateManager.class, remap = false)
public class GlStateManagerMixin {

    @Inject(method = "_getError", at = @At("HEAD"), cancellable = true)
    private static void ignoreOpenGLErrors(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(0);
    }
}
