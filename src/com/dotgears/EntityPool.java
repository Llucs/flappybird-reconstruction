package com.dotgears;

public class EntityPool extends GameEntity {
    public GameEntity[] items = new GameEntity[30];
    int cursor;
    int count;

    public int size() {
        return this.count;
    }

    public void update(final float secondsElapsed) {
        for (int index = 0; index < this.size(); index++) {
            this.items[index].update(secondsElapsed);
        }
    }

    public void draw(final GameController game) {
        for (int index = 0; index < this.size(); index++) {
            this.items[index].draw(game);
        }
    }

    public void add(final GameEntity entity) {
        this.items[this.count] = entity;
        this.cursor = 0;
        this.count++;
    }

    public void clearVisibility() {
        for (int index = 0; index < this.size(); index++) {
            this.items[index].active = false;
            this.items[index].visible = false;
        }
        this.cursor = 0;
    }

    GameEntity nextInactive() {
        final GameEntity entity = this.items[this.cursor];
        this.cursor++;
        if (this.cursor == this.size()) {
            this.cursor = 0;
        }
        return entity;
    }
}
