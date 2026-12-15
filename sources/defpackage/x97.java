package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class x97 extends CharacterStyle {
    public final byte a;

    public x97(y97 y97Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(bm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(gyb.v0(null, gyb.h6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(gyb.N2.getColor());
                return;
            case 2:
                textPaint.setColor(gyb.i2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public x97(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
