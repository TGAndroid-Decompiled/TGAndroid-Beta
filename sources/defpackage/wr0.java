package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
public final class wr0 {
    public final RectF a = new RectF();
    public final io b;
    public final io c;
    public final io d;
    public final io e;
    public final gn f;
    public final gn g;
    public final io h;
    public final io i;
    public final v71 j;
    public final Paint k;
    public final jp l;
    public int m;
    public final l4a n;
    public final tm2 o;
    public final jh1 p;

    public wr0(yr0 yr0Var) {
        m93 m93Var = m93.h;
        this.b = new io(yr0Var, 0L, 320L, m93Var);
        this.c = new io(yr0Var, 0L, 320L, m93Var);
        this.d = new io(yr0Var, 0L, 320L, m93Var);
        this.e = new io(yr0Var, 0L, 320L, m93Var);
        this.f = new gn(yr0Var, 320L, m93Var, 0);
        this.g = new gn(yr0Var, 320L, m93Var, 0);
        this.h = new io(yr0Var, 0L, 320L, m93Var);
        this.i = new io(yr0Var, 0L, 320L, m93Var);
        this.j = new v71(yr0Var);
        this.k = new Paint(1);
        jp jpVar = new jp(true, false, true);
        this.l = jpVar;
        l4a W = l8c.W(0, 9, 9);
        this.n = W;
        tm2 tm2Var = new tm2(-1);
        this.o = tm2Var;
        jh1 jh1Var = new jh1();
        this.p = jh1Var;
        jpVar.b = 17;
        jpVar.w(cn.M(14.0f));
        jpVar.x(cn.o());
        jpVar.N = cn.q.x << 2;
        jpVar.q(true);
        jpVar.setCallback(yr0Var);
        tm2Var.setCallback(yr0Var);
        W.setCallback(yr0Var);
        jh1Var.l = true;
        jh1Var.m = 2.0f;
    }
}
