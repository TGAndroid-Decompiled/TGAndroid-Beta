package defpackage;
public final class zh1 implements Runnable {
    public final byte a;
    public final ii1 b;

    public zh1(ii1 ii1Var, byte b) {
        this.a = b;
        this.b = ii1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ii1 ii1Var = this.b;
        switch (b) {
            case 0:
                ii1Var.k0(true);
                return;
            case 1:
                ii1Var.l0 = true;
                ii1Var.l0();
                return;
            case 2:
                ii1Var.E = null;
                ii1Var.F = null;
                ii1Var.n0 = null;
                ii1Var.o0 = null;
                ii1Var.q0 = null;
                ii1Var.p0 = null;
                ii1Var.r0 = 0.0d;
                ii1Var.h0(false, true);
                ii1Var.f.n(null, null, ii1Var.w, null);
                ii1Var.n.setAnimation(ii1Var.L);
                ii1Var.L.H(0);
                return;
            default:
                ii1Var.l0 = true;
                if (ii1Var.y.length() > 0) {
                    ii1Var.c0(ii1Var.y.getText().toString());
                }
                ii1Var.l0();
                return;
        }
    }
}
