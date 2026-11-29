package com.dotgears;

import android.util.Log;

public class BitmapText {
    public static String digits = "0123456789";
    protected int maximumHeight;
    protected int spacing;
    protected int x;
    protected int y;
    protected int alignment;
    protected float scale;
    public AtlasRegion[] glyphs = new AtlasRegion[256];
    protected int[] widths = new int[256];
    public char[] text = new char[256];
    public char[] reversedText = new char[256];
    public int textLength = 0;

    public BitmapText(final String prefix, final int spacing) {
        final AtlasRegion[] regions = GameController.current.findRegions(prefix);
        for (int index = 0; index < regions.length; index++) {
            final int digit = Integer.parseInt(regions[index].name.split("_")[1]);
            this.glyphs[digit] = regions[index];
            this.widths[digit] = regions[index].width;
            this.maximumHeight = this.maximumHeight > regions[index].height ? this.maximumHeight : regions[index].height;
            Log.i("FlappyBird", "Number: " + regions[index].name + " " + digit);
        }
        this.widths[32] = this.widths[48];
        this.spacing = spacing;
    }

    public void format(final int value, int digitsToWrite) {
        this.textLength = 0;
        int remaining = value;
        for (; digitsToWrite > 0; digitsToWrite--) {
            if (remaining <= 0) {
                continue;
            }
            final int digit = remaining % 10;
            remaining /= 10;
            this.reversedText[this.textLength] = digits.charAt(digit);
            this.textLength++;
        }
        for (int index = 0; index < this.textLength; index++) {
            this.text[index] = this.reversedText[(this.textLength - index) - 1];
        }
        if (this.textLength == 0) {
            this.text[0] = '0';
            this.textLength = 1;
        }
    }

    public void setDrawParameters(final int x, final int y, final int alignment, final float scale) {
        this.x = x;
        this.y = y;
        this.alignment = alignment;
        this.scale = scale;
    }

    public void draw(final GameController game) {
        final int length = this.textLength;
        int totalWidth = 0;
        for (int index = 0; index < length; index++) {
            totalWidth = totalWidth + this.widths[this.text[index]] - this.spacing;
        }
        final int paddedWidth = totalWidth + 2;
        final int height = this.maximumHeight;
        if ((this.alignment & 2) != 0) {
            this.x -= paddedWidth / 2;
        } else if ((this.alignment & 1) != 0) {
            this.x -= paddedWidth;
        }
        if ((this.alignment & 4) != 0) {
            this.y -= height / 2;
        } else if ((this.alignment & 8) != 0) {
            this.y -= height;
        }
        int cursorX = this.x;
        int cursorY = this.y;
        for (int index = 0; index < length; index++) {
            if (this.glyphs[this.text[index]] != null) {
                game.drawRegion(this.glyphs[this.text[index]], cursorX, cursorY, this.scale);
            }
            cursorX = cursorX + this.widths[this.text[index]] - this.spacing;
        }
    }
}
