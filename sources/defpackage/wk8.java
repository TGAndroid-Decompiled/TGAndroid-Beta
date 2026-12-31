package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class wk8 {
    public static final k37 u = new k37(new Object());
    public final zye a;
    public final k37 b;
    public final long c;
    public final long d;
    public final int e;
    public final n74 f;
    public final boolean g;
    public final j8f h;
    public final mo6 i;
    public final List j;
    public final k37 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final xk8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public wk8(zye zyeVar, k37 k37Var, long j, long j2, int i, n74 n74Var, boolean z, j8f j8fVar, mo6 mo6Var, List list, k37 k37Var2, boolean z2, int i2, int i3, xk8 xk8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = zyeVar;
        this.b = k37Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = n74Var;
        this.g = z;
        this.h = j8fVar;
        this.i = mo6Var;
        this.j = list;
        this.k = k37Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = xk8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static wk8 k(mo6 mo6Var) {
        vye vyeVar = zye.a;
        j8f j8fVar = j8f.d;
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        xk8 xk8Var = xk8.d;
        k37 k37Var = u;
        return new wk8(vyeVar, k37Var, -9223372036854775807L, 0L, 1, null, false, j8fVar, mo6Var, wd9Var, k37Var, false, 1, 0, xk8Var, 0L, 0L, 0L, 0L, false);
    }

    public final wk8 a() {
        return new wk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final wk8 b(boolean z) {
        return new wk8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final wk8 c(k37 k37Var) {
        return new wk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, k37Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final wk8 d(k37 k37Var, long j, long j2, long j3, long j4, j8f j8fVar, mo6 mo6Var, List list) {
        return new wk8(this.a, k37Var, j2, j3, this.e, this.f, this.g, j8fVar, mo6Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final wk8 e(int i, int i2, boolean z) {
        return new wk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final wk8 f(n74 n74Var) {
        return new wk8(this.a, this.b, this.c, this.d, this.e, n74Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final wk8 g(xk8 xk8Var) {
        return new wk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, xk8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final wk8 h(int i) {
        return new wk8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final wk8 i(boolean z) {
        return new wk8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final wk8 j(zye zyeVar) {
        return new wk8(zyeVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return pjf.X(pjf.n0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}
