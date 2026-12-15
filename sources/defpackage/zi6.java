package defpackage;
public final class zi6 implements Runnable {
    public final byte a;
    public final qj6 b;

    public zi6(qj6 qj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                qj6Var.v0();
                return;
            case 1:
                eq5 eq5Var = qj6Var.G;
                if (eq5Var != null) {
                    qj6Var.F.h(eq5Var);
                    qj6Var.G = null;
                    return;
                }
                return;
            case 2:
                qj6Var.y0();
                return;
            case 3:
                qj6Var.getLocationController().o(0, qj6Var.m0, true);
                qj6Var.y = false;
                return;
            case 4:
                v65 v65Var = qj6Var.F;
                if (v65Var != null) {
                    v65Var.n(bm.M(70.0f), 0, bm.M(70.0f), qj6Var.p0());
                }
                if (!qj6Var.O.getRadiusSet()) {
                    double d = qj6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    rq4 rq4Var = qj6Var.L;
                    if (i > 0) {
                        rq4Var.F(d);
                    } else if (rq4Var != null) {
                        rq4Var.D();
                        qj6Var.L = null;
                    }
                }
                qj6Var.O = null;
                return;
            case 5:
                qj6Var.E0();
                return;
            case 6:
                qj6Var.E0();
                return;
            default:
                bm.f3(new zi6(qj6Var, (byte) 1));
                return;
        }
    }
}
