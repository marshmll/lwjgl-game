package com.renan.game.eng;


import com.renan.game.eng.core.*;
import com.renan.game.eng.graphics.Render;
import com.renan.game.eng.graphics.Scene;
import com.renan.game.eng.interfaces.IGameLogic;

public class Engine {
    private final Context ctx;
    private final IGameLogic gameLogic;
    private final Render render;

    public Engine(String windowTitle, IGameLogic gameLogic) {
        this.gameLogic = gameLogic;
        Window window = new Window(windowTitle);
        ctx = new Context(window, new Scene(window));
        render =  new Render(ctx);
        gameLogic.init();
    }

    private void cleanup() {
        gameLogic.cleanup();
        render.cleanup();
        ctx.cleanup();
    }

    public void run() {
        Configuration conf = Configuration.getInstance();
        long initialTime = System.currentTimeMillis();
        float timeU = 1000.0f / conf.getUps();
        double deltaUpdate = 0.0;

        long updateTime = initialTime;
        Window window = ctx.window();
        while (!window.shouldClose()) {
            long now = System.currentTimeMillis();
            deltaUpdate = (now - initialTime) / timeU;

            window.pollEvents();
            gameLogic.input();
            window.resetInput();

            if (deltaUpdate >= 1) {
                long diffTimeMillis = now - updateTime;
                gameLogic.update();
                updateTime = now;
                deltaUpdate--;
            }

            render.render(ctx);
            initialTime = now;
        }

        cleanup();
    }
}
