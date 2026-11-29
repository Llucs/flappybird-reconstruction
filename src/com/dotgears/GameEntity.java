package com.dotgears;

public class GameEntity {
    public boolean active;
    public boolean visible;

    public GameEntity() {
        this.active = false;
        this.visible = false;
    }

    public void update(final float secondsElapsed) {
    }

    public void draw(final GameController game) {
    }
}
