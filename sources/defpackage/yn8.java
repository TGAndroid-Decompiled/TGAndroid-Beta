package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class yn8 {
    public static final a67 u = new a67(new Object());
    public final cne a;
    public final a67 b;
    public final long c;
    public final long d;
    public final int e;
    public final n94 f;
    public final boolean g;
    public final xwe h;
    public final gxe i;
    public final List j;
    public final a67 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final zn8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public yn8(cne cneVar, a67 a67Var, long j, long j2, int i, n94 n94Var, boolean z, xwe xweVar, gxe gxeVar, List list, a67 a67Var2, boolean z2, int i2, int i3, zn8 zn8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = cneVar;
        this.b = a67Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = n94Var;
        this.g = z;
        this.h = xweVar;
        this.i = gxeVar;
        this.j = list;
        this.k = a67Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = zn8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static yn8 k(gxe gxeVar) {
        yme ymeVar = cne.a;
        xwe xweVar = xwe.d;
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        zn8 zn8Var = zn8.d;
        a67 a67Var = u;
        return new yn8(ymeVar, a67Var, -9223372036854775807L, 0L, 1, null, false, xweVar, gxeVar, oh9Var, a67Var, false, 1, 0, zn8Var, 0L, 0L, 0L, 0L, false);
    }

    public final yn8 a() {
        return new yn8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final yn8 b(boolean z) {
        return new yn8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final yn8 c(a67 a67Var) {
        return new yn8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, a67Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final yn8 d(a67 a67Var, long j, long j2, long j3, long j4, xwe xweVar, gxe gxeVar, List list) {
        return new yn8(this.a, a67Var, j2, j3, this.e, this.f, this.g, xweVar, gxeVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final yn8 e(int i, int i2, boolean z) {
        return new yn8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final yn8 f(n94 n94Var) {
        return new yn8(this.a, this.b, this.c, this.d, this.e, n94Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final yn8 g(zn8 zn8Var) {
        return new yn8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, zn8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final yn8 h(int i) {
        return new yn8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final yn8 i(boolean z) {
        return new yn8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final yn8 j(cne cneVar) {
        return new yn8(cneVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return t7f.X(t7f.n0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}
