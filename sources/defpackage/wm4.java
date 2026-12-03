package defpackage;

import java.util.List;
public final class wm4 implements ea4 {
    public ga4 f;
    public u7c g;
    public zj7 i;
    public ym4 j;
    public int k;
    public int l;
    public vm4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final c38 b = new c38(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final t21 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.fa4 r32, defpackage.t21 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm4.b(fa4, t21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        bd3 bd3Var = (bd3) fa4Var;
        nse.a(bd3Var, false, false);
        c38 c38Var = new c38(4);
        bd3Var.d(c38Var.a, 0, 4, false);
        if (c38Var.C() != 1716281667) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            vm4 vm4Var = this.m;
            if (vm4Var != null) {
                vm4Var.d(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.o = j3;
        this.n = 0;
        this.b.K(0);
    }

    @Override
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        this.f = ga4Var;
        this.g = ga4Var.e0(0, 1);
        ga4Var.B();
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
