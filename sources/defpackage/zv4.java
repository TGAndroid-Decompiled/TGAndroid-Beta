package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class zv4 extends CharacterStyle {
    public final byte a;

    public zv4(za7 za7Var) {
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
                textPaint.setColor(yle.v0(null, yle.h6, false));
                textPaint.setAlpha(alpha);
                return;
            case 2:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(yle.N2.getColor());
                return;
            case 3:
                textPaint.setColor(yle.i2.linkColor);
                return;
            case 4:
                textPaint.setColor(yle.i2.linkColor);
                return;
            case 5:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public zv4(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
