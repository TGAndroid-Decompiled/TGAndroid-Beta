package defpackage;

import android.graphics.Paint;
public final class w1b extends tb6 {
    public final Paint q;
    public int r;
    public final k0c s;

    public w1b(wl1 wl1Var, k0c k0cVar) {
        super(wl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = k0cVar;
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
        this.r = fp2.f(0.3f, p0c.u0(p0c.X5, this.s), this.m);
    }
}
