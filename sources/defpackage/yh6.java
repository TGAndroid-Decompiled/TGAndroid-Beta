package defpackage;
public final class yh6 implements Runnable {
    public final byte a;
    public final pi6 b;

    public yh6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                pi6Var.v0();
                return;
            case 1:
                ep5 ep5Var = pi6Var.G;
                if (ep5Var != null) {
                    pi6Var.F.h(ep5Var);
                    pi6Var.G = null;
                    return;
                }
                return;
            case 2:
                pi6Var.y0();
                return;
            case 3:
                pi6Var.getLocationController().o(0, pi6Var.m0, true);
                pi6Var.y = false;
                return;
            case 4:
                a65 a65Var = pi6Var.F;
                if (a65Var != null) {
                    a65Var.n(am.M(70.0f), 0, am.M(70.0f), pi6Var.p0());
                }
                if (!pi6Var.O.getRadiusSet()) {
                    double d = pi6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    bq4 bq4Var = pi6Var.L;
                    if (i > 0) {
                        bq4Var.J(d);
                    } else if (bq4Var != null) {
                        bq4Var.E();
                        pi6Var.L = null;
                    }
                }
                pi6Var.O = null;
                return;
            case 5:
                pi6Var.E0();
                return;
            case 6:
                pi6Var.E0();
                return;
            default:
                am.f3(new yh6(pi6Var, (byte) 1));
                return;
        }
    }
}
