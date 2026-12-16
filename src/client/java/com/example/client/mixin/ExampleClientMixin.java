package com.example.client.mixin;

import net.minecraft.client.util.Window;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Window.class)
public class ExampleClientMixin {

    @Redirect(
        method = "<init>",
        at = @At(
            value = "INVOKE",
            target = "Lorg/lwjgl/glfw/GLFW;glfwWindowHint(II)V",
            remap = false
        )
    )
    private void forceOpenGL21(int hint, int value) {
        if (hint == GLFW.GLFW_CONTEXT_VERSION_MAJOR) {
            GLFW.glfwWindowHint(hint, 2);
        } else if (hint == GLFW.GLFW_CONTEXT_VERSION_MINOR) {
            GLFW.glfwWindowHint(hint, 1);
        } else if (hint == GLFW.GLFW_OPENGL_PROFILE) {
            GLFW.glfwWindowHint(hint, GLFW.GLFW_OPENGL_ANY_PROFILE);
        } else if (hint == GLFW.GLFW_OPENGL_FORWARD_COMPAT) {
            GLFW.glfwWindowHint(hint, GLFW.GLFW_FALSE);
        } else {
            GLFW.glfwWindowHint(hint, value);
        }
    }
}
