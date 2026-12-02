package defpackage;

import android.net.Uri;
public final class wra extends xxb {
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
    public final rdf o;
    public final cx6 p;
    public final ww6 q;

    static {
        pw6 pw6Var = new pw6();
        pw6Var.a = "SinglePeriodTimeline";
        pw6Var.b = Uri.EMPTY;
        pw6Var.a();
    }

    public wra(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, rdf rdfVar, cx6 cx6Var, ww6 ww6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = rdfVar;
        cx6Var.getClass();
        this.p = cx6Var;
        this.q = ww6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final uxb f(int i, uxb uxbVar, boolean z) {
        Object obj;
        w2f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ea eaVar = ea.c;
        uxbVar.h(null, obj2, 0, this.h, -this.j, false);
        return uxbVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        w2f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.wxb m(int r25, defpackage.wxb r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wra.m(int, wxb, long):wxb");
    }

    @Override
    public final int o() {
        return 1;
    }
}
