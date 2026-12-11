package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class w87 extends CharacterStyle {
    public final byte a;

    public w87(x87 x87Var) {
        this.a = (byte) 0;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setTypeface(am.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(jwb.x0(null, jwb.n6, false));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setTextSize(textPaint.getTextSize() * 0.8f);
                textPaint.setColor(jwb.T2.getColor());
                return;
            case 2:
                textPaint.setColor(jwb.o2.linkColor);
                return;
            case 3:
                return;
            default:
                textPaint.setAlpha(128);
                return;
        }
    }

    public w87(byte b) {
        this.a = b;
    }

    private final void a(TextPaint textPaint) {
    }
}
