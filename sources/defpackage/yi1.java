package defpackage;
public final class yi1 implements Runnable {
    public final byte a;
    public final hj1 b;

    public yi1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hj1 hj1Var = this.b;
        switch (b) {
            case 0:
                hj1Var.m0(true);
                return;
            case 1:
                hj1Var.l0 = true;
                hj1Var.n0();
                return;
            case 2:
                hj1Var.E = null;
                hj1Var.F = null;
                hj1Var.n0 = null;
                hj1Var.o0 = null;
                hj1Var.q0 = null;
                hj1Var.p0 = null;
                hj1Var.r0 = 0.0d;
                hj1Var.j0(false, true);
                hj1Var.f.n(null, null, hj1Var.w, null);
                hj1Var.n.setAnimation(hj1Var.L);
                hj1Var.L.I(0);
                return;
            default:
                hj1Var.l0 = true;
                if (hj1Var.y.length() > 0) {
                    hj1Var.e0(hj1Var.y.getText().toString());
                }
                hj1Var.n0();
                return;
        }
    }
}
