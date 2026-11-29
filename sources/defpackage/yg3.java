package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class yg3 {
    public int a;
    public int b;
    public qnb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static yg3 b(xg3 xg3Var, ee7 ee7Var) {
        ?? obj = new Object();
        obj.a = ee7Var.a;
        obj.b = ee7Var.m;
        String str = ee7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        qnb qnbVar = new qnb(spannableStringBuilder, 10.0f, hm.o());
        qnbVar.q(xg3Var);
        obj.c = qnbVar;
        obj.c.p(s67.A5(uw3.m(spannableStringBuilder, qnbVar.a.getFontMetricsInt(), false, null, 0), ee7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int L = hm.L(9.32f);
        qnb qnbVar2 = obj.c;
        obj.g = L + ((int) qnbVar2.c);
        qnbVar2.h();
        int[] iArr = brb.r8;
        int i = iArr[ee7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = brb.w0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = brb.w0(null, this.f, false);
        }
        Paint paint = brb.z0;
        int i = this.d;
        if (brb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(brb.p1(f, i));
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, this.g, hm.L(14.66f));
        canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), brb.z0);
        this.c.c(hm.L(4.66f), hm.L(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
