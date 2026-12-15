package defpackage;
public final class xi6 implements Runnable {
    public final byte a;
    public final oj6 b;

    public xi6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                oj6Var.v0();
                return;
            case 1:
                cq5 cq5Var = oj6Var.G;
                if (cq5Var != null) {
                    oj6Var.F.h(cq5Var);
                    oj6Var.G = null;
                    return;
                }
                return;
            case 2:
                oj6Var.y0();
                return;
            case 3:
                oj6Var.getLocationController().o(0, oj6Var.m0, true);
                oj6Var.y = false;
                return;
            case 4:
                t65 t65Var = oj6Var.F;
                if (t65Var != null) {
                    t65Var.n(bm.M(70.0f), 0, bm.M(70.0f), oj6Var.p0());
                }
                if (!oj6Var.O.getRadiusSet()) {
                    double d = oj6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    rq4 rq4Var = oj6Var.L;
                    if (i > 0) {
                        rq4Var.F(d);
                    } else if (rq4Var != null) {
                        rq4Var.D();
                        oj6Var.L = null;
                    }
                }
                oj6Var.O = null;
                return;
            case 5:
                oj6Var.E0();
                return;
            case 6:
                oj6Var.E0();
                return;
            default:
                bm.f3(new xi6(oj6Var, (byte) 1));
                return;
        }
    }
}
