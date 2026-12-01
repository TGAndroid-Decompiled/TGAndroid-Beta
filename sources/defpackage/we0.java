package defpackage;

import android.graphics.Paint;
public final class we0 extends r76 {
    public final vsb q;
    public final Paint r;
    public int s;

    public we0(bl1 bl1Var, vsb vsbVar) {
        super(bl1Var, false, null);
        Paint paint = new Paint();
        this.r = paint;
        this.s = 0;
        this.q = vsbVar;
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.s = yn2.f(0.3f, zsb.v0(zsb.d6, this.q), this.m);
    }
}
