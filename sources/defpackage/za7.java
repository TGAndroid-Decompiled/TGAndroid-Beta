package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class za7 extends CharacterStyle {
    public final byte a;

    public za7(ab7 ab7Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(bm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(p0c.v0(null, p0c.h6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(p0c.N2.getColor());
                return;
            case 2:
                textPaint.setColor(p0c.i2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public za7(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
