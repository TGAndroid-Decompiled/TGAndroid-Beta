package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class xi8 {
    public static final a27 u = new a27(new Object());
    public final xvb a;
    public final a27 b;
    public final long c;
    public final long d;
    public final int e;
    public final p64 f;
    public final boolean g;
    public final s5c h;
    public final b6c i;
    public final List j;
    public final a27 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final yi8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public xi8(xvb xvbVar, a27 a27Var, long j, long j2, int i, p64 p64Var, boolean z, s5c s5cVar, b6c b6cVar, List list, a27 a27Var2, boolean z2, int i2, int i3, yi8 yi8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = xvbVar;
        this.b = a27Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = p64Var;
        this.g = z;
        this.h = s5cVar;
        this.i = b6cVar;
        this.j = list;
        this.k = a27Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = yi8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static xi8 k(b6c b6cVar) {
        tvb tvbVar = xvb.a;
        s5c s5cVar = s5c.d;
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        yi8 yi8Var = yi8.d;
        a27 a27Var = u;
        return new xi8(tvbVar, a27Var, -9223372036854775807L, 0L, 1, null, false, s5cVar, b6cVar, yc9Var, a27Var, false, 1, 0, yi8Var, 0L, 0L, 0L, 0L, false);
    }

    public final xi8 a() {
        return new xi8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final xi8 b(boolean z) {
        return new xi8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final xi8 c(a27 a27Var) {
        return new xi8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, a27Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final xi8 d(a27 a27Var, long j, long j2, long j3, long j4, s5c s5cVar, b6c b6cVar, List list) {
        return new xi8(this.a, a27Var, j2, j3, this.e, this.f, this.g, s5cVar, b6cVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final xi8 e(int i, int i2, boolean z) {
        return new xi8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final xi8 f(p64 p64Var) {
        return new xi8(this.a, this.b, this.c, this.d, this.e, p64Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final xi8 g(yi8 yi8Var) {
        return new xi8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, yi8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final xi8 h(int i) {
        return new xi8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final xi8 i(boolean z) {
        return new xi8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final xi8 j(xvb xvbVar) {
        return new xi8(xvbVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long l() {
        long j;
        long j2;
        if (!m()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return egc.T(egc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}
