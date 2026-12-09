package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
public final class zh3 {
    public int a;
    public int b;
    public dtb c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public static zh3 b(yh3 yh3Var, di7 di7Var) {
        ?? obj = new Object();
        obj.a = di7Var.a;
        obj.b = di7Var.m;
        String str = di7Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.toUpperCase());
        dtb dtbVar = new dtb(spannableStringBuilder, 10.0f, bm.o());
        dtbVar.q(yh3Var);
        obj.c = dtbVar;
        obj.c.p(pa7.C5(dy3.m(spannableStringBuilder, dtbVar.a.getFontMetricsInt(), false, null, 0), di7Var.c, obj.c.a.getFontMetricsInt(), false));
        obj.c.n(26);
        int M = bm.M(9.32f);
        dtb dtbVar2 = obj.c;
        obj.g = M + ((int) dtbVar2.c);
        dtbVar2.h();
        int[] iArr = nwb.r8;
        int i = iArr[di7Var.m % iArr.length];
        obj.f = i;
        obj.e = true;
        obj.d = nwb.x0(null, i, false);
        return obj;
    }

    public final void a(Canvas canvas) {
        float f;
        if (this.e) {
            this.d = nwb.x0(null, this.f, false);
        }
        Paint paint = nwb.z0;
        int i = this.d;
        if (nwb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        paint.setColor(nwb.r1(f, i));
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, this.g, bm.M(14.66f));
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), nwb.z0);
        this.c.c(bm.M(4.66f), bm.M(14.66f) / 2.0f, 1.0f, this.d, canvas);
    }
}
