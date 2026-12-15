package defpackage;

import android.graphics.Paint;
public final class xza extends eb6 {
    public final Paint q;
    public int r;
    public final yxb s;

    public xza(zl1 zl1Var, yxb yxbVar) {
        super(zl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = yxbVar;
        this.c.setStrokeWidth(bm.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = hp2.f(0.3f, cyb.u0(cyb.X5, this.s), this.m);
    }
}
