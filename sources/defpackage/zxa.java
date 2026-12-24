package defpackage;

import android.net.Uri;
public final class zxa extends y4c {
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
    public final klf o;
    public final p07 p;
    public final j07 q;

    static {
        c07 c07Var = new c07();
        c07Var.a = "SinglePeriodTimeline";
        c07Var.b = Uri.EMPTY;
        c07Var.a();
    }

    public zxa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, klf klfVar, p07 p07Var, j07 j07Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = klfVar;
        p07Var.getClass();
        this.p = p07Var;
        this.q = j07Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final v4c f(int i, v4c v4cVar, boolean z) {
        Object obj;
        uaf.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ha haVar = ha.c;
        v4cVar.h(null, obj2, 0, this.h, -this.j, false);
        return v4cVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        uaf.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.x4c m(int r25, defpackage.x4c r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.m(int, x4c, long):x4c");
    }

    @Override
    public final int o() {
        return 1;
    }
}
