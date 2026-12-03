package defpackage;

import java.util.List;
public final class xm4 implements fa4 {
    public ha4 f;
    public v7c g;
    public ak7 i;
    public zm4 j;
    public int k;
    public int l;
    public wm4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final d38 b = new d38(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final u21 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.ga4 r32, defpackage.u21 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xm4.b(ga4, u21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        cd3 cd3Var = (cd3) ga4Var;
        nse.a(cd3Var, false, false);
        d38 d38Var = new d38(4);
        cd3Var.d(d38Var.a, 0, 4, false);
        if (d38Var.C() != 1716281667) {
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
            wm4 wm4Var = this.m;
            if (wm4Var != null) {
                wm4Var.d(j2);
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
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.f = ha4Var;
        this.g = ha4Var.e0(0, 1);
        ha4Var.B();
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
