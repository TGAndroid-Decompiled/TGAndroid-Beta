package defpackage;
public final class zh6 implements Runnable {
    public final byte a;
    public final qi6 b;

    public zh6(qi6 qi6Var, byte b) {
        this.a = b;
        this.b = qi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qi6 qi6Var = this.b;
        switch (b) {
            case 0:
                qi6Var.u0();
                return;
            case 1:
                fp5 fp5Var = qi6Var.G;
                if (fp5Var != null) {
                    qi6Var.F.h(fp5Var);
                    qi6Var.G = null;
                    return;
                }
                return;
            case 2:
                qi6Var.x0();
                return;
            case 3:
                qi6Var.getLocationController().o(0, qi6Var.m0, true);
                qi6Var.y = false;
                return;
            case 4:
                a65 a65Var = qi6Var.F;
                if (a65Var != null) {
                    a65Var.n(bm.M(70.0f), 0, bm.M(70.0f), qi6Var.o0());
                }
                if (!qi6Var.O.getRadiusSet()) {
                    double d = qi6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    dq4 dq4Var = qi6Var.L;
                    if (i > 0) {
                        dq4Var.F(d);
                    } else if (dq4Var != null) {
                        dq4Var.B();
                        qi6Var.L = null;
                    }
                }
                qi6Var.O = null;
                return;
            case 5:
                qi6Var.D0();
                return;
            case 6:
                qi6Var.D0();
                return;
            default:
                bm.f3(new zh6(qi6Var, (byte) 1));
                return;
        }
    }
}
