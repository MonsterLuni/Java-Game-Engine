package org.monsterinc.visualtest;

import org.lwjgl.glfw.GLFWFramebufferSizeCallbackI;
import org.lwjgl.opengl.GL11;

public class FrameBuffer implements GLFWFramebufferSizeCallbackI{
    @Override
    public void invoke(long window, int width, int height) {
        GL11.glViewport(0, 0, width, height);
    }
}