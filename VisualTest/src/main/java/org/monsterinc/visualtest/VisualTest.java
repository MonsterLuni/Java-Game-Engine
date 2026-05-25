/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.monsterinc.visualtest;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;

/**
 *
 * @author monst
 */
public class VisualTest {
    public static boolean dublew = false;

    public static void main(String[] args) {
        GLFW.glfwInit();
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MAJOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MINOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_PROFILE, GLFW.GLFW_OPENGL_CORE_PROFILE);

        long window = GLFW.glfwCreateWindow(200, 300, "This Window is OpenGL", 0, 0);
        if(window == 0){
            System.out.println("Failed to create window");
            GLFW.glfwTerminate();
        }
        GLFW.glfwSetFramebufferSizeCallback(window, new FrameBuffer());
        GLFW.glfwMakeContextCurrent(window);
        
        GL.createCapabilities();
        GL11.glViewport(0, 0, 200, 300);

        while(!GLFW.glfwWindowShouldClose(window)){
            // Input
            processInput(window);

            // Rendering
            if(dublew){
                GL11.glClearColor(0.3f, 0.2f, 1.0f, 0.4f);
            }
            else{
                GL11.glClearColor(0.2f, 0.3f, 0.3f, 1.0f);
            }
            
            GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);

            // Swap Buffers and Call events
            GLFW.glfwSwapBuffers(window);
            GLFW.glfwPollEvents();
            
        }
    }

    public static void processInput(long window){
        if(GLFW.glfwGetKey(window, GLFW.GLFW_KEY_ESCAPE) == GLFW.GLFW_PRESS){
            GLFW.glfwSetWindowShouldClose(window, true);
        }
        if(GLFW.glfwGetKey(window, GLFW.GLFW_KEY_W) == GLFW.GLFW_PRESS){
            System.out.println("W is Pressed");
            dublew = true;
        }
        if(GLFW.glfwGetKey(window, GLFW.GLFW_KEY_W) == GLFW.GLFW_RELEASE){
            System.out.println("W is Released");
            dublew = false;
        }
    }
}
