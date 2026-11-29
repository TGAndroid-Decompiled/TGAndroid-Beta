package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class zl extends CharacterStyle {
    public final byte a;
    public final Object b;

    public zl(g49 g49Var) {
        this.a = (byte) 1;
        this.b = g49Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(hm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(brb.v0(brb.n6, (wqb) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(brb.v(brb.p1(0.55f, textPaint.getColor()), brb.p1(0.4f, ((g49) obj).J)));
                return;
            case 2:
                textPaint.setColor(brb.v(brb.p1(0.55f, textPaint.getColor()), brb.p1(0.4f, brb.v0(brb.Fi, ((cp9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((dsc) obj).t0);
                return;
            default:
                float[] fArr = ((kuc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = co2.f(fArr[8], rvc.p(-9577217, 0, fArr), rvc.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public zl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
