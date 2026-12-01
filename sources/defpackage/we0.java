package defpackage;

import android.graphics.Paint;
public final class we0 extends s76 {
    public final ysb q;
    public final Paint r;
    public int s;

    public we0(bl1 bl1Var, ysb ysbVar) {
        super(bl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = ysbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = yn2.f(0.3f, ctb.v0(ctb.d6, this.q), this.m);
    }
}
