package defpackage;

import android.net.Uri;
public final class xva extends h2c {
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
    public final yhf o;
    public final kz6 p;
    public final ez6 q;

    static {
        xy6 xy6Var = new xy6();
        xy6Var.a = "SinglePeriodTimeline";
        xy6Var.b = Uri.EMPTY;
        xy6Var.a();
    }

    public xva(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, yhf yhfVar, kz6 kz6Var, ez6 ez6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = yhfVar;
        kz6Var.getClass();
        this.p = kz6Var;
        this.q = ez6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final e2c f(int i, e2c e2cVar, boolean z) {
        Object obj;
        k7f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ha haVar = ha.c;
        e2cVar.h(null, obj2, 0, this.h, -this.j, false);
        return e2cVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        k7f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.g2c m(int r25, defpackage.g2c r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xva.m(int, g2c, long):g2c");
    }

    @Override
    public final int o() {
        return 1;
    }
}
