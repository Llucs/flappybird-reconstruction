package com.dotgears;

public class ScoreNumber {
    public int glyphWidth;
    public int glyphHeight;
    private AtlasRegion[] glyphs;

    public ScoreNumber(final String prefix) {
        this.glyphs = GameController.current.findRegions(prefix);
        this.glyphWidth = this.glyphs[0].width;
        this.glyphHeight = this.glyphs[0].height;
    }

    public void draw(final GameController game, final int value, final int right, final int y, final boolean leadingZeros, final int digits) {
        int nextNumber;
        int cursor = right - this.glyphWidth;
        boolean drawZero = true;
        int number = value;
        int remaining = digits;
        while (remaining > 0) {
            if (number > 0 || drawZero) {
                final int digit = number % 10;
                game.drawRegion(this.glyphs[digit].id, cursor, y, 1.0f, 1.0f, 1.0f);
                nextNumber = number / 10;
                cursor -= this.glyphWidth;
                drawZero = leadingZeros;
            } else {
                nextNumber = number;
            }
            remaining--;
            number = nextNumber;
        }
    }
}
