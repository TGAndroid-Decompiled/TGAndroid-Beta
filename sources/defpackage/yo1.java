package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class yo1 implements Runnable {
    public final byte a = 0;
    public final zv1 b;
    public final boolean c;
    public final long d;

    public yo1(zv1 zv1Var, long j, boolean z) {
        this.b = zv1Var;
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
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.o9(j3, z);
                return;
            default:
                ps1 ps1Var = zv1Var.b0;
                if (ps1Var != null) {
                    MediaController y = MediaController.y();
                    if (!ps1Var.N2 && !ps1Var.u3 && y.I() && !y.J() && y.f1 == ps1Var.v3) {
                        ps1Var.d1 = false;
                        ay1 ay1Var = ps1Var.c1;
                        if (ay1Var != null) {
                            ay1Var.j(g02.a, false);
                        }
                        ps1Var.x4 = true;
                        ps1Var.u3 = true;
                        xz1 xz1Var = ps1Var.O3;
                        if (xz1Var != null) {
                            xz1Var.j0(1);
                        }
                        ps1Var.C2(0, true);
                        if (z) {
                            ps1Var.P = true;
                            l lVar = ps1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            uz6 e0 = uz6.e0(ps1Var.R);
                            long j4 = ps1Var.F3;
                            zv1 zv1Var2 = ps1Var.E3;
                            if (zv1Var2 != null && zv1Var2.y4) {
                                j2 = zv1Var2.c();
                            } else {
                                j2 = 0;
                            }
                            e0.i2(j4, j2, true);
                        }
                        if (j3 > 0) {
                            j = System.currentTimeMillis() - j3;
                        } else {
                            j = y.i1;
                        }
                        ps1Var.X1 = j;
                        e02 e02Var = ps1Var.Z0;
                        if (e02Var != null) {
                            e02Var.a(j);
                        }
                        ps1Var.j5 = true;
                        ps1Var.n2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public yo1(zv1 zv1Var, boolean z, long j) {
        this.b = zv1Var;
        this.c = z;
        this.d = j;
    }
}
