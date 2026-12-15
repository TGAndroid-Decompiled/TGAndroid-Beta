package defpackage;
public final class wi6 implements Runnable {
    public final byte a;
    public final nj6 b;

    public wi6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                nj6Var.v0();
                return;
            case 1:
                bq5 bq5Var = nj6Var.G;
                if (bq5Var != null) {
                    nj6Var.F.h(bq5Var);
                    nj6Var.G = null;
                    return;
                }
                return;
            case 2:
                nj6Var.y0();
                return;
            case 3:
                nj6Var.getLocationController().o(0, nj6Var.m0, true);
                nj6Var.y = false;
                return;
            case 4:
                s65 s65Var = nj6Var.F;
                if (s65Var != null) {
                    s65Var.n(bm.M(70.0f), 0, bm.M(70.0f), nj6Var.p0());
                }
                if (!nj6Var.O.getRadiusSet()) {
                    double d = nj6Var.M;
                    int i = (d > 0.0d ? 1 : (d == 0.0d ? 0 : -1));
                    qq4 qq4Var = nj6Var.L;
                    if (i > 0) {
                        qq4Var.E(d);
                    } else if (qq4Var != null) {
                        qq4Var.B();
                        nj6Var.L = null;
                    }
                }
                nj6Var.O = null;
                return;
            case 5:
                nj6Var.E0();
                return;
            case 6:
                nj6Var.E0();
                return;
            default:
                bm.f3(new wi6(nj6Var, (byte) 1));
                return;
        }
    }
}
