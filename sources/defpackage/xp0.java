package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
public final class xp0 {
    public final RectF a = new RectF();
    public final mn b;
    public final mn c;
    public final mn d;
    public final mn e;
    public final lm f;
    public final lm g;
    public final mn h;
    public final mn i;
    public final v51 j;
    public final Paint k;
    public final io l;
    public int m;
    public final hg0 n;
    public final kj2 o;
    public final ff1 p;

    public xp0(zp0 zp0Var) {
        r53 r53Var = r53.h;
        this.b = new mn(zp0Var, 0L, 320L, r53Var);
        this.c = new mn(zp0Var, 0L, 320L, r53Var);
        this.d = new mn(zp0Var, 0L, 320L, r53Var);
        this.e = new mn(zp0Var, 0L, 320L, r53Var);
        this.f = new lm(zp0Var, 320L, r53Var, 0);
        this.g = new lm(zp0Var, 320L, r53Var, 0);
        this.h = new mn(zp0Var, 0L, 320L, r53Var);
        this.i = new mn(zp0Var, 0L, 320L, r53Var);
        this.j = new v51(zp0Var);
        this.k = new Paint(1);
        io ioVar = new io(true, false, true);
        this.l = ioVar;
        hg0 Y = brb.Y(0, 9, 9);
        this.n = Y;
        kj2 kj2Var = new kj2(-1);
        this.o = kj2Var;
        ff1 ff1Var = new ff1();
        this.p = ff1Var;
        ioVar.b = 17;
        ioVar.w(hm.L(14.0f));
        ioVar.x(hm.o());
        ioVar.N = hm.q.x << 2;
        ioVar.q(true);
        ioVar.setCallback(zp0Var);
        kj2Var.setCallback(zp0Var);
        Y.setCallback(zp0Var);
        ff1Var.l = true;
        ff1Var.m = 2.0f;
    }
}
