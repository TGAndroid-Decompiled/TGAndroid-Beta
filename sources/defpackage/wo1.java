package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class wo1 implements Runnable {
    public final byte a = 0;
    public final bw1 b;
    public final boolean c;
    public final long d;

    public wo1(bw1 bw1Var, long j, boolean z) {
        this.b = bw1Var;
        this.d = j;
        this.c = z;
    }

    @Override
    public final void run() {
        long j;
        long j2;
        byte b = this.a;
        long j3 = this.d;
        boolean z = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.p9(j3, z);
                return;
            default:
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!ns1Var.N2 && !ns1Var.u3 && z2.I() && !z2.J() && z2.h1 == ns1Var.v3) {
                        ns1Var.d1 = false;
                        by1 by1Var = ns1Var.c1;
                        if (by1Var != null) {
                            by1Var.j(h02.a, false);
                        }
                        ns1Var.x4 = true;
                        ns1Var.u3 = true;
                        zz1 zz1Var = ns1Var.O3;
                        if (zz1Var != null) {
                            zz1Var.z0(1);
                        }
                        ns1Var.B2(0, true);
                        if (z) {
                            ns1Var.P = true;
                            l lVar = ns1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            sw6 d0 = sw6.d0(ns1Var.R);
                            long j4 = ns1Var.F3;
                            bw1 bw1Var2 = ns1Var.E3;
                            if (bw1Var2 != null && bw1Var2.x4) {
                                j2 = bw1Var2.c();
                            } else {
                                j2 = 0;
                            }
                            d0.h2(j4, j2, true);
                        }
                        if (j3 > 0) {
                            j = System.currentTimeMillis() - j3;
                        } else {
                            j = z2.l1;
                        }
                        ns1Var.X1 = j;
                        f02 f02Var = ns1Var.Z0;
                        if (f02Var != null) {
                            f02Var.a(j);
                        }
                        ns1Var.j5 = true;
                        ns1Var.m2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public wo1(bw1 bw1Var, boolean z, long j) {
        this.b = bw1Var;
        this.c = z;
        this.d = j;
    }
}
