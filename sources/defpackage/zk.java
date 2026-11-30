package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class zk extends CharacterStyle {
    public final byte a;
    public final Object b;

    public zk(f59 f59Var) {
        this.a = (byte) 1;
        this.b = f59Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(hl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(xrb.v0(xrb.n6, (trb) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(xrb.v(xrb.p1(0.55f, textPaint.getColor()), xrb.p1(0.4f, ((f59) obj).J)));
                return;
            case 2:
                textPaint.setColor(xrb.v(xrb.p1(0.55f, textPaint.getColor()), xrb.p1(0.4f, xrb.v0(xrb.Fi, ((aq9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((dtc) obj).t0);
                return;
            default:
                float[] fArr = ((lvc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = fn2.f(fArr[8], swc.p(-9577217, 0, fArr), swc.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public zk(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
