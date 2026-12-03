package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zf2 implements ewb {
    public final fg2 a;

    public zf2(fg2 fg2Var) {
        this.a = fg2Var;
    }

    @Override
    public final void E(boolean z) {
        TLRPC.WallPaper wallPaper;
        fg2 fg2Var = this.a;
        cw1 cw1Var = fg2Var.q1;
        fg2Var.C1 = !fg2Var.C1;
        if (fg2Var.B1 != null) {
            fg2Var.E1 = true;
            cw1Var.w7 = true;
            if (fg2Var.E0()) {
                wallPaper = null;
            } else {
                wallPaper = fg2Var.n1.g;
            }
            TLRPC.WallPaper wallPaper2 = wallPaper;
            i14 i14Var = fg2Var.B1.a;
            boolean z2 = i14Var.a;
            aw1 aw1Var = fg2Var.n1;
            if (z2) {
                aw1Var.q(null, wallPaper2, z, Boolean.valueOf(fg2Var.C1), false);
            } else {
                aw1Var.q(i14Var, wallPaper2, z, Boolean.valueOf(fg2Var.C1), false);
            }
            cw1Var.w7 = false;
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
