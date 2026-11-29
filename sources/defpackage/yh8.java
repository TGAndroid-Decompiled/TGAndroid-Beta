package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class yh8 {
    public static final s17 u = new s17(new Object());
    public final cvb a;
    public final s17 b;
    public final long c;
    public final long d;
    public final int e;
    public final i74 f;
    public final boolean g;
    public final v4c h;
    public final e5c i;
    public final List j;
    public final s17 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final zh8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public yh8(cvb cvbVar, s17 s17Var, long j, long j2, int i, i74 i74Var, boolean z, v4c v4cVar, e5c e5cVar, List list, s17 s17Var2, boolean z2, int i2, int i3, zh8 zh8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = cvbVar;
        this.b = s17Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = i74Var;
        this.g = z;
        this.h = v4cVar;
        this.i = e5cVar;
        this.j = list;
        this.k = s17Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = zh8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static yh8 k(e5c e5cVar) {
        yub yubVar = cvb.a;
        v4c v4cVar = v4c.d;
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        zh8 zh8Var = zh8.d;
        s17 s17Var = u;
        return new yh8(yubVar, s17Var, -9223372036854775807L, 0L, 1, null, false, v4cVar, e5cVar, bc9Var, s17Var, false, 1, 0, zh8Var, 0L, 0L, 0L, 0L, false);
    }

    public final yh8 a() {
        return new yh8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final yh8 b(boolean z) {
        return new yh8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final yh8 c(s17 s17Var) {
        return new yh8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, s17Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final yh8 d(s17 s17Var, long j, long j2, long j3, long j4, v4c v4cVar, e5c e5cVar, List list) {
        return new yh8(this.a, s17Var, j2, j3, this.e, this.f, this.g, v4cVar, e5cVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final yh8 e(int i, int i2, boolean z) {
        return new yh8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final yh8 f(i74 i74Var) {
        return new yh8(this.a, this.b, this.c, this.d, this.e, i74Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final yh8 g(zh8 zh8Var) {
        return new yh8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, zh8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final yh8 h(int i) {
        return new yh8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final yh8 i(boolean z) {
        return new yh8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final yh8 j(cvb cvbVar) {
        return new yh8(cvbVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return ifc.T(ifc.i0(j2) + (((float) (SystemClock.elapsedRealtime() - j)) * this.o.a));
    }

    public final boolean m() {
        if (this.e == 3 && this.l && this.n == 0) {
            return true;
        }
        return false;
    }
}
