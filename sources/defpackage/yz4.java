package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class yz4 extends CharacterStyle {
    public final byte a;

    public yz4(rg7 rg7Var) {
        this.a = (byte) 1;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.baselineShift = Math.round(textPaint.getTextSize() * 0.0375f) + textPaint.baselineShift;
                return;
            case 1:
                textPaint.setTypeface(an.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ord.v0(null, ord.h6, false));
                textPaint.setAlpha(alpha);
                return;
            case 2:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(ord.N2.getColor());
                return;
            case 3:
                textPaint.setColor(ord.i2.linkColor);
                return;
            case 4:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public yz4(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
