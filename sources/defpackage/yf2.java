package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yf2 implements fwb {
    public final eg2 a;

    public yf2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    @Override
    public final void E(boolean z) {
        TLRPC.WallPaper wallPaper;
        eg2 eg2Var = this.a;
        bw1 bw1Var = eg2Var.q1;
        eg2Var.C1 = !eg2Var.C1;
        if (eg2Var.B1 != null) {
            eg2Var.E1 = true;
            bw1Var.w7 = true;
            if (eg2Var.E0()) {
                wallPaper = null;
            } else {
                wallPaper = eg2Var.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            h14 h14Var = eg2Var.B1.a;
            boolean z2 = h14Var.a;
            zv1 zv1Var = eg2Var.n1;
            if (z2) {
                zv1Var.q(null, wallPaper2, z, Boolean.valueOf(eg2Var.C1), false);
            } else {
                zv1Var.q(h14Var, wallPaper2, z, Boolean.valueOf(eg2Var.C1), false);
            }
            bw1Var.w7 = false;
        }
    }

    @Override
    public final boolean b() {
        return this.a.C1;
    }

    @Override
    public final boolean p() {
        return true;
    }
}
