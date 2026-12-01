package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class yk extends CharacterStyle {
    public final byte a;
    public final Object b;

    public yk(j69 j69Var) {
        this.a = (byte) 1;
        this.b = j69Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(gl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(etb.v0(etb.n6, (atb) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(etb.v(etb.p1(0.55f, textPaint.getColor()), etb.p1(0.4f, ((j69) obj).J)));
                return;
            case 2:
                textPaint.setColor(etb.v(etb.p1(0.55f, textPaint.getColor()), etb.p1(0.4f, etb.v0(etb.Fi, ((er9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((iuc) obj).t0);
                return;
            default:
                float[] fArr = ((pwc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = yn2.f(fArr[8], xxc.p(-9577217, 0, fArr), xxc.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public yk(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
