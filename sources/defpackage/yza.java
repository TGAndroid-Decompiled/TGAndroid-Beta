package defpackage;

import android.graphics.Paint;
public final class yza extends fb6 {
    public final Paint q;
    public int r;
    public final ayb s;

    public yza(zl1 zl1Var, ayb aybVar) {
        super(zl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = aybVar;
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
        this.r = hp2.f(0.3f, eyb.u0(eyb.X5, this.s), this.m);
    }
}
