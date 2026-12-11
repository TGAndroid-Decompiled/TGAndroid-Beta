package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class yh3 {
    public int a;
    public int b;
    public ysb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static yh3 b(xh3 xh3Var, qh7 qh7Var) {
        ?? obj = new Object();
        obj.a = qh7Var.a;
        obj.b = qh7Var.m;
        String str = qh7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        ysb ysbVar = new ysb(spannableStringBuilder, 10.0f, am.o());
        ysbVar.q(xh3Var);
        obj.c = ysbVar;
        obj.c.p(ca7.D5(ay3.m(spannableStringBuilder, ysbVar.a.getFontMetricsInt(), false, null, 0), qh7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = am.M(9.32f);
        ysb ysbVar2 = obj.c;
        obj.g = M + ((int) ysbVar2.c);
        ysbVar2.h();
        int[] iArr = jwb.r8;
        int i = iArr[qh7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = jwb.x0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = jwb.x0(null, this.f, false);
        }
        Paint paint = jwb.z0;
        int i = this.d;
        if (jwb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(jwb.r1(f, i));
        RectF rectF = am.P;
        rectF.set(0.0f, 0.0f, this.g, am.M(14.66f));
        canvas.drawRoundRect(rectF, am.M(4.0f), am.M(4.0f), jwb.z0);
        this.c.c(am.M(4.66f), am.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
