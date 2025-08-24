package com.renan.game.eng.input;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWCharCallbackI;
import org.lwjgl.glfw.GLFWKeyCallbackI;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.lwjgl.glfw.GLFW.*;

public class KeyboardInput implements GLFWKeyCallbackI {
    private final Map<Integer, Boolean> singlePressKeyMap;
    private final long windowHandle;
    private final List<GLFWKeyCallbackI> callbacks;

    public KeyboardInput(long windowHandle) {
        singlePressKeyMap = new HashMap<>();
        this.windowHandle = windowHandle;
        callbacks = new ArrayList<>();
        glfwSetKeyCallback(windowHandle, this);
    }

    public void addKeyCallback(GLFWKeyCallbackI callback) {
        callbacks.add(callback);
    }

    public void input() {
        glfwPollEvents();
    }

    @Override
    public void invoke(long window, int key, int scancode, int action, int mods) {
        singlePressKeyMap.put(key, action == GLFW.GLFW_PRESS);
        int numCallbacks = callbacks.size();
        for (int i = 0; i < numCallbacks; i++) {
            callbacks.get(i).invoke(window, key, scancode, action, mods);
        }
    }

    public boolean keyPressed(int keyCode) {
        return glfwGetKey(windowHandle, keyCode) == GLFW_PRESS;
    }

    public boolean keySinglePress(int keyCode) {
        Boolean value = singlePressKeyMap.get(keyCode);
        return value != null && value;
    }

    public void resetInput() {
        singlePressKeyMap.clear();
    }

    public void setCharCallBack(GLFWCharCallbackI charCallback) {
        glfwSetCharCallback(windowHandle, charCallback);
    }
}
