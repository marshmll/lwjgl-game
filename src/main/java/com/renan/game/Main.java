package com.renan.game;

import com.renan.game.eng.Engine;
import com.renan.game.eng.interfaces.IGameLogic;

class GameLogic implements IGameLogic {

    @Override
    public void cleanup() {

    }

    @Override
    public void init() {

    }

    @Override
    public void input() {

    }

    @Override
    public void update() {
    }
}

public class Main {
    public static void main(String[] args) {
        GameLogic gameLogic = new GameLogic();
        Engine engine = new Engine("Teste", gameLogic);
        engine.run();
    }
}