package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class y77 extends CharacterStyle {
    public final byte a;

    public y77(z77 z77Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(pl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(lvb.w0(null, lvb.n6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(lvb.T2.getColor());
                return;
            case 2:
                textPaint.setColor(lvb.o2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public y77(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
