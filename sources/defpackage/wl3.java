package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class wl3 {
    public int a;
    public int b;
    public eod c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static wl3 b(vl3 vl3Var, qp7 qp7Var) {
        ?? obj = new Object();
        obj.a = qp7Var.a;
        obj.b = qp7Var.m;
        String str = qp7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        eod eodVar = new eod(spannableStringBuilder, 10.0f, an.o());
        eodVar.q(vl3Var);
        obj.c = eodVar;
        obj.c.p(vh7.O5(p24.m(spannableStringBuilder, eodVar.a.getFontMetricsInt(), false, null, 0), qp7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = an.M(9.32f);
        eod eodVar2 = obj.c;
        obj.g = M + ((int) eodVar2.c);
        eodVar2.h();
        int[] iArr = ord.l8;
        int i = iArr[qp7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = ord.v0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = ord.v0(null, this.f, false);
        }
        Paint paint = ord.x0;
        int i = this.d;
        if (ord.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(ord.q1(f, i));
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, this.g, an.M(14.66f));
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), ord.x0);
        this.c.c(an.M(4.66f), an.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
