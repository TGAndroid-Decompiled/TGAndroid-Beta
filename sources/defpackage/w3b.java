package defpackage;

import android.net.Uri;
public final class w3b extends uac {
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
    public final ipf o;
    public final g57 p;
    public final a57 q;

    static {
        t47 t47Var = new t47();
        t47Var.b = "SinglePeriodTimeline";
        t47Var.e = Uri.EMPTY;
        t47Var.a();
    }

    public w3b(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, ipf ipfVar, g57 g57Var, a57 a57Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = ipfVar;
        g57Var.getClass();
        this.p = g57Var;
        this.q = a57Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final rac f(int i, rac racVar, boolean z) {
        Object obj;
        nif.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ha haVar = ha.c;
        racVar.h(null, obj2, 0, this.h, -this.j, false);
        return racVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        nif.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.tac m(int r25, defpackage.tac r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w3b.m(int, tac, long):tac");
    }

    @Override
    public final int o() {
        return 1;
    }
}
