package defpackage;
public final class xi1 implements Runnable {
    public final byte a;
    public final gj1 b;

    public xi1(gj1 gj1Var, byte b) {
        this.a = b;
        this.b = gj1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gj1 gj1Var = this.b;
        switch (b) {
            case 0:
                gj1Var.m0(true);
                return;
            case 1:
                gj1Var.l0 = true;
                gj1Var.n0();
                return;
            case 2:
                gj1Var.E = null;
                gj1Var.F = null;
                gj1Var.n0 = null;
                gj1Var.o0 = null;
                gj1Var.q0 = null;
                gj1Var.p0 = null;
                gj1Var.r0 = 0.0d;
                gj1Var.j0(false, true);
                gj1Var.f.n(null, null, gj1Var.w, null);
                gj1Var.n.setAnimation(gj1Var.L);
                gj1Var.L.H(0);
                return;
            default:
                gj1Var.l0 = true;
                if (gj1Var.y.length() > 0) {
                    gj1Var.e0(gj1Var.y.getText().toString());
                }
                gj1Var.n0();
                return;
        }
    }
}
