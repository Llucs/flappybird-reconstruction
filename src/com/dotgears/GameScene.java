package com.dotgears;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;

import com.dotgears.flappy.FlappyScene;
import com.dotgears.flappybird.R;

import org.andengine.entity.scene.IOnSceneTouchListener;
import org.andengine.entity.scene.Scene;
import org.andengine.entity.sprite.Sprite;
import org.andengine.input.touch.TouchEvent;
import org.andengine.opengl.texture.region.TextureRegion;
import org.andengine.opengl.vbo.VertexBufferObjectManager;


public class GameScene extends Scene implements IOnSceneTouchListener {
    public static Sprite[] drawables;
    static int drawIndex;
    public GameActivity activity;
    public int storedBestScore;
    public final int drawableCapacity = 50;
    float[] touchX = new float[10];
    float[] touchY = new float[10];
    boolean touchPending = false;
    int lastTouchX = 0;
    int lastTouchY = 0;

    public GameScene(final GameActivity activity, final TextureRegion atlasRegion) {
        this.activity = activity;
        this.storedBestScore = activity.getSharedPreferences("FlappyBird", 0).getInt("score", 0);
        GameController.current = new FlappyScene(this.storedBestScore, 0, activity.getApplication().getResources().openRawResource(R.raw.atlas));
        GameController.current.initialize();
        MathUtils.randomize((int) System.currentTimeMillis());
        drawables = new Sprite[this.drawableCapacity];
        for (int index = 0; index < this.drawableCapacity; index++) {
            final TextureRegion region = atlasRegion.deepCopy();
            drawables[index] = new Sprite(0, 0, region, activity.getEngine().getVertexBufferObjectManager());
            drawables[index].setVisible(false);
            attachChild(drawables[index]);
        }
        setOnSceneTouchListener(this);
    }

    public static void drawQuad(final int x, final int y, final int right, final int bottom,
                                final float u, final float v, final float rightU, final float bottomV,
                                final float alpha) {
        final Sprite drawable = drawables[drawIndex];
        drawable.set(x, y, right, bottom, u, v, rightU, bottomV);
        drawable.setAlpha(alpha);
        drawable.setVisible(true);
        drawIndex++;
    }

    public static void drawQuad(final int x, final int y, final int right, final int bottom,
                                final float u, final float v, final float rightU, final float bottomV,
                                final float alpha, final float rotation) {
        final Sprite drawable = drawables[drawIndex];
        MathUtils.rotate(x, y, (x + right) * 0.5f, (y + bottom) * 0.5f, rotation);
        final float corner0X = MathUtils.rotatedX - x;
        final float corner0Y = MathUtils.rotatedY - y;
        MathUtils.rotate(x, bottom, (x + right) * 0.5f, (y + bottom) * 0.5f, rotation);
        final float corner1X = MathUtils.rotatedX - x;
        final float corner1Y = MathUtils.rotatedY - y;
        MathUtils.rotate(right, y, (x + right) * 0.5f, (y + bottom) * 0.5f, rotation);
        final float corner2X = MathUtils.rotatedX - x;
        final float corner2Y = MathUtils.rotatedY - y;
        MathUtils.rotate(right, bottom, (x + right) * 0.5f, (y + bottom) * 0.5f, rotation);
        final float corner3X = MathUtils.rotatedX - x;
        final float corner3Y = MathUtils.rotatedY - y;
        drawable.set(x, y, right, bottom, u, v, rightU, bottomV,
                corner0X, corner0Y, corner1X, corner1Y, corner2X, corner2Y, corner3X, corner3Y);
        drawable.setAlpha(alpha);
        drawable.setVisible(true);
        drawIndex++;
    }

    public void resetDrawables() {
        for (int index = 0; index < this.drawableCapacity; index++) {
            drawables[index].setVisible(false);
        }
        drawIndex = 0;
    }

    @Override
    protected void onManagedUpdate(final float secondsElapsed) {
        super.onManagedUpdate(secondsElapsed);
        resetDrawables();
        GameController.current.setTouchPoints(this.touchX, this.touchY);
        if (this.touchPending) {
            GameController.current.handleInput(this.lastTouchX, this.lastTouchY);
            GameController.current.handleTouch(this.lastTouchX, this.lastTouchY,
                    this.lastTouchX, this.lastTouchY);
            this.touchPending = false;
        }
        GameController.current.update();
        for (int index = 0; index < GameController.current.actionCount; index++) {
            final int code = GameController.current.actionCodes[index];
            switch (code) {
                case 6:
                    this.activity.d();
                    break;
                case 7:
                    this.activity.c();
                    break;
                case 8:
                    this.activity.d();
                    break;
                case 0: {
                    final int value = (int) GameController.current.actionValues[index];
                    if (this.activity.o()) {
                        this.activity.gameHelper.getGamesClient().submitScore("CgkI5J2sk6QXEAIQAA", value);
                    }
                    if (value > this.storedBestScore) {
                        final SharedPreferences.Editor editor = this.activity.getSharedPreferences("FlappyBird", 0).edit();
                        editor.clear();
                        editor.putInt("score", (int) GameController.current.actionValues[index]);
                        editor.commit();
                        this.storedBestScore = value;
                    }
                    break;
                }
                case 1:
                    if (this.activity.o()) {
                        this.activity.startActivityForResult(this.activity.n().getLeaderboardIntent("CgkI5J2sk6QXEAIQAA"), 1);
                    } else {
                        this.activity.p();
                    }
                    break;
                case 9:
                    this.activity.e();
                    break;
                case 10:
                    this.activity.h();
                    break;
                case 11:
                    this.activity.f();
                    break;
                case 13:
                    this.activity.i();
                    break;
                case 12:
                    this.activity.g();
                    break;
                case 2: {
                    final Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("http://www.amazon.com/gp/mas/dl/android?p=com.dotgears.flappybird"));
                    this.activity.startActivity(intent);
                    break;
                }
                default:
                    break;
            }
        }
    }

    @Override
    public boolean onSceneTouchEvent(final Scene scene, final TouchEvent event) {
        if (event.isActionDown()) {
            if (GameController.current != null) {
                this.touchPending = true;
                this.lastTouchX = (int) event.getX();
                this.lastTouchY = (int) event.getY();
            }
            this.touchX[event.getPointerID() % 10] = event.getX();
            this.touchY[event.getPointerID() % 10] = event.getY();
        } else if (event.isActionUp() || event.isActionOutside() || event.isActionCancel()) {
            GameController controller;
            controller = GameController.current;
            this.touchX[event.getPointerID() % 10] = -100.0f;
            this.touchY[event.getPointerID() % 10] = -100.0f;
        }
        return true;
    }
}
