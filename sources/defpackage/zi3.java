package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class zi3 {
    public int a;
    public int b;
    public mie c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static zi3 b(yi3 yi3Var, sj7 sj7Var) {
        ?? obj = new Object();
        obj.a = sj7Var.a;
        obj.b = sj7Var.m;
        String str = sj7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        mie mieVar = new mie(spannableStringBuilder, 10.0f, nm.o());
        mieVar.q(yi3Var);
        obj.c = mieVar;
        obj.c.p(dc7.Q5(oz3.m(spannableStringBuilder, mieVar.a.getFontMetricsInt(), false, null, 0), sj7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = nm.M(9.32f);
        mie mieVar2 = obj.c;
        obj.g = M + ((int) mieVar2.c);
        mieVar2.h();
        int[] iArr = yle.l8;
        int i = iArr[sj7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = yle.v0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = yle.v0(null, this.f, false);
        }
        Paint paint = yle.x0;
        int i = this.d;
        if (yle.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(yle.q1(f, i));
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, this.g, nm.M(14.66f));
        canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), yle.x0);
        this.c.c(nm.M(4.66f), nm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
