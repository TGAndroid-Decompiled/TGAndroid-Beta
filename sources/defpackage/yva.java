package defpackage;

import android.graphics.Paint;
public final class yva extends n86 {
    public final Paint q;
    public int r;
    public final stb s;

    public yva(pl1 pl1Var, stb stbVar) {
        super(pl1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = stbVar;
        this.c.setStrokeWidth(pl.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = mo2.f(0.3f, wtb.v0(wtb.d6, this.s), this.m);
    }
}
