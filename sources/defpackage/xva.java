package defpackage;

import android.graphics.Paint;
public final class xva extends l86 {
    public final Paint q;
    public int r;
    public final rtb s;

    public xva(ol1 ol1Var, rtb rtbVar) {
        super(ol1Var, false, null);
        Paint paint = new Paint();
        this.q = paint;
        this.r = 0;
        this.s = rtbVar;
        this.c.setStrokeWidth(ol.O(1.0f));
        Paint paint2 = this.c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint.setStyle(style);
        this.c.setAntiAlias(false);
    }

    @Override
    public final void a() {
        super.a();
        this.r = lo2.f(0.3f, wtb.v0(wtb.d6, this.s), this.m);
    }
}
