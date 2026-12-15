package defpackage;

import android.net.Uri;
public final class yva extends j2c {
    public static final Object r = new Object();
    public final long e;
    public final long f;
    public final long g = -9223372036854775807L;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final aif o;
    public final lz6 p;
    public final fz6 q;

    static {
        yy6 yy6Var = new yy6();
        yy6Var.a = "SinglePeriodTimeline";
        yy6Var.b = Uri.EMPTY;
        yy6Var.a();
    }

    public yva(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, aif aifVar, lz6 lz6Var, fz6 fz6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = aifVar;
        lz6Var.getClass();
        this.p = lz6Var;
        this.q = fz6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final g2c f(int i, g2c g2cVar, boolean z) {
        Object obj;
        m7f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ha haVar = ha.c;
        g2cVar.h(null, obj2, 0, this.h, -this.j, false);
        return g2cVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        m7f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.i2c m(int r25, defpackage.i2c r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yva.m(int, i2c, long):i2c");
    }

    @Override
    public final int o() {
        return 1;
    }
}
