package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class yv4 extends CharacterStyle {
    public final byte a;

    public yv4(t97 t97Var) {
        this.a = (byte) 1;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.baselineShift = Math.round(textPaint.getTextSize() * 0.0375f) + textPaint.baselineShift;
                return;
            case 1:
                textPaint.setTypeface(nm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(aje.v0(null, aje.h6, false));
                textPaint.setAlpha(alpha);
                return;
            case 2:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(aje.N2.getColor());
                return;
            case 3:
                textPaint.setColor(aje.i2.linkColor);
                return;
            case 4:
                textPaint.setColor(aje.i2.linkColor);
                return;
            case 5:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public yv4(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
