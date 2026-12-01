package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class yk extends CharacterStyle {
    public final byte a;
    public final Object b;

    public yk(e69 e69Var) {
        this.a = (byte) 1;
        this.b = e69Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(gl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(zsb.v0(zsb.n6, (vsb) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(zsb.v(zsb.p1(0.55f, textPaint.getColor()), zsb.p1(0.4f, ((e69) obj).J)));
                return;
            case 2:
                textPaint.setColor(zsb.v(zsb.p1(0.55f, textPaint.getColor()), zsb.p1(0.4f, zsb.v0(zsb.Fi, ((ar9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((duc) obj).t0);
                return;
            default:
                float[] fArr = ((lwc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = yn2.f(fArr[8], txc.p(-9577217, 0, fArr), txc.p(-9577217, 3, fArr));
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
