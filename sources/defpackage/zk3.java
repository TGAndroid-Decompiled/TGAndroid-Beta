package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class zk3 {
    public int a;
    public int b;
    public y2c c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static zk3 b(yk3 yk3Var, ko7 ko7Var) {
        ?? obj = new Object();
        obj.a = ko7Var.a;
        obj.b = ko7Var.m;
        String str = ko7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        y2c y2cVar = new y2c(spannableStringBuilder, 10.0f, cm.o());
        y2cVar.q(yk3Var);
        obj.c = y2cVar;
        obj.c.p(ug7.H5(m14.m(spannableStringBuilder, y2cVar.a.getFontMetricsInt(), false, null, 0), ko7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = cm.M(9.32f);
        y2c y2cVar2 = obj.c;
        obj.g = M + ((int) y2cVar2.c);
        y2cVar2.h();
        int[] iArr = j6c.l8;
        int i = iArr[ko7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = j6c.v0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = j6c.v0(null, this.f, false);
        }
        Paint paint = j6c.x0;
        int i = this.d;
        if (j6c.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(j6c.p1(f, i));
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, this.g, cm.M(14.66f));
        canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), j6c.x0);
        this.c.c(cm.M(4.66f), cm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
