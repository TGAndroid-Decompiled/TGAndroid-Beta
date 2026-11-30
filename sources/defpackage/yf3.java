package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class yf3 {
    public int a;
    public int b;
    public enb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static yf3 b(xf3 xf3Var, id7 id7Var) {
        ?? obj = new Object();
        obj.a = id7Var.a;
        obj.b = id7Var.m;
        String str = id7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        enb enbVar = new enb(spannableStringBuilder, 10.0f, gl.o());
        enbVar.q(xf3Var);
        obj.c = enbVar;
        obj.c.p(y57.A5(yv3.m(spannableStringBuilder, enbVar.a.getFontMetricsInt(), false, null, 0), id7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = gl.M(9.32f);
        enb enbVar2 = obj.c;
        obj.g = M + ((int) enbVar2.c);
        enbVar2.h();
        int[] iArr = pqb.r8;
        int i = iArr[id7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = pqb.w0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = pqb.w0(null, this.f, false);
        }
        Paint paint = pqb.z0;
        int i = this.d;
        if (pqb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(pqb.p1(f, i));
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, this.g, gl.M(14.66f));
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), pqb.z0);
        this.c.c(gl.M(4.66f), gl.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
