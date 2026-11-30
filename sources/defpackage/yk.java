package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class yk extends CharacterStyle {
    public final byte a;
    public final Object b;

    public yk(z39 z39Var) {
        this.a = (byte) 1;
        this.b = z39Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(gl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(pqb.v0(pqb.n6, (kqb) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(pqb.v(pqb.p1(0.55f, textPaint.getColor()), pqb.p1(0.4f, ((z39) obj).J)));
                return;
            case 2:
                textPaint.setColor(pqb.v(pqb.p1(0.55f, textPaint.getColor()), pqb.p1(0.4f, pqb.v0(pqb.Fi, ((so9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((trc) obj).t0);
                return;
            default:
                float[] fArr = ((auc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = en2.f(fArr[8], ivc.p(-9577217, 0, fArr), ivc.p(-9577217, 3, fArr));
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
