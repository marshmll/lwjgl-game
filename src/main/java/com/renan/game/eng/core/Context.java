package com.renan.game.eng.core;

import com.renan.game.eng.graphics.Scene;

public record Context(Window window, Scene scene) {

    public void cleanup() {
        window.cleanup();
    }
}
