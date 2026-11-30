package defpackage;

import android.net.Uri;
public final class zpa extends xvb {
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
    public final obf o;
    public final lv6 p;
    public final fv6 q;

    static {
        yu6 yu6Var = new yu6();
        yu6Var.a = "SinglePeriodTimeline";
        yu6Var.b = Uri.EMPTY;
        yu6Var.a();
    }

    public zpa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, obf obfVar, lv6 lv6Var, fv6 fv6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = obfVar;
        lv6Var.getClass();
        this.p = lv6Var;
        this.q = fv6Var;
    }

    @Override
    public final int b(Object obj) {
        if (r != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final uvb f(int i, uvb uvbVar, boolean z) {
        Object obj;
        u0f.j(i, 1);
        if (z) {
            obj = r;
        } else {
            obj = null;
        }
        Object obj2 = obj;
        ea eaVar = ea.c;
        uvbVar.h(null, obj2, 0, this.h, -this.j, false);
        return uvbVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        u0f.j(i, 1);
        return r;
    }

    @Override
    public final defpackage.wvb m(int r25, defpackage.wvb r26, long r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpa.m(int, wvb, long):wvb");
    }

    @Override
    public final int o() {
        return 1;
    }
}
