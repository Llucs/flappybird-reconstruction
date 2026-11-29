package com.dotgears.flappy;

import com.dotgears.AtlasRegion;
import com.dotgears.GameController;
import com.dotgears.GameEntity;
import com.dotgears.Tween;

public class ReadyBanner extends GameEntity {
    public Tween alphaTween;
    public AtlasRegion readyText;
    public AtlasRegion tutorial;
    int state;

    public ReadyBanner() {
        this.readyText = GameController.current.findRegion("text_ready");
        this.tutorial = GameController.current.findRegion("tutorial");
        this.alphaTween = new Tween();
    }

    public void start() {
        this.active = true;
        this.visible = true;
        this.alphaTween.start(0.0f, 1.0f, 0, 0.5f);
        this.state = 0;
    }

    @Override
    public void update(final float secondsElapsed) {
        this.alphaTween.update(secondsElapsed);
        switch (this.state) {
            case 0:
                if (this.alphaTween.finished) {
                    this.state = 1;
                }
                break;
            case 2:
                if (this.alphaTween.finished) {
                    this.active = true;
                    this.visible = false;
                }
                break;
            default:
                break;
        }
    }

    @Override
    public void draw(final GameController game) {
        game.drawRegion(this.readyText, (288 - this.readyText.width) >> 1, 146, this.alphaTween.value);
        game.drawRegion(this.tutorial, (288 - this.tutorial.width) >> 1, 220, this.alphaTween.value);
    }
}
