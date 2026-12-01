package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class zn1 implements Runnable {
    public final byte a = 0;
    public final ov1 b;
    public final boolean c;
    public final long d;

    public zn1(ov1 ov1Var, long j, boolean z) {
        this.b = ov1Var;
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
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.p9(j3, z);
                return;
            default:
                as1 as1Var = ov1Var.a0;
                if (as1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!as1Var.N2 && !as1Var.u3 && z2.I() && !z2.J() && z2.h1 == as1Var.v3) {
                        as1Var.d1 = false;
                        ox1 ox1Var = as1Var.c1;
                        if (ox1Var != null) {
                            ox1Var.j(uz1.a, false);
                        }
                        as1Var.x4 = true;
                        as1Var.u3 = true;
                        mz1 mz1Var = as1Var.O3;
                        if (mz1Var != null) {
                            mz1Var.z0(1);
                        }
                        as1Var.E2(0, true);
                        if (z) {
                            as1Var.P = true;
                            l lVar = as1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            nv6 d0 = nv6.d0(as1Var.R);
                            long j4 = as1Var.F3;
                            ov1 ov1Var2 = as1Var.E3;
                            if (ov1Var2 != null && ov1Var2.x4) {
                                j2 = ov1Var2.c();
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
                        as1Var.X1 = j;
                        sz1 sz1Var = as1Var.Z0;
                        if (sz1Var != null) {
                            sz1Var.a(j);
                        }
                        as1Var.j5 = true;
                        as1Var.p2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public zn1(ov1 ov1Var, boolean z, long j) {
        this.b = ov1Var;
        this.c = z;
        this.d = j;
    }
}
