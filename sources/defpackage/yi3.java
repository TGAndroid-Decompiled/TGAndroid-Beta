package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class yi3 {
    public int a;
    public int b;
    public qfe c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static yi3 b(xi3 xi3Var, ni7 ni7Var) {
        ?? obj = new Object();
        obj.a = ni7Var.a;
        obj.b = ni7Var.m;
        String str = ni7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        qfe qfeVar = new qfe(spannableStringBuilder, 10.0f, nm.o());
        qfeVar.q(xi3Var);
        obj.c = qfeVar;
        obj.c.p(xa7.P5(nz3.m(spannableStringBuilder, qfeVar.a.getFontMetricsInt(), false, null, 0), ni7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = nm.M(9.32f);
        qfe qfeVar2 = obj.c;
        obj.g = M + ((int) qfeVar2.c);
        qfeVar2.h();
        int[] iArr = aje.l8;
        int i = iArr[ni7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = aje.v0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = aje.v0(null, this.f, false);
        }
        Paint paint = aje.x0;
        int i = this.d;
        if (aje.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(aje.q1(f, i));
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, this.g, nm.M(14.66f));
        canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), aje.x0);
        this.c.c(nm.M(4.66f), nm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
