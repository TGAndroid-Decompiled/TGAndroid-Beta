package defpackage;
public final class wj9 implements Runnable {
    public final byte a;
    public final nk9 b;

    public wj9(nk9 nk9Var, byte b) {
        this.a = b;
        this.b = nk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nk9 nk9Var = this.b;
        switch (b) {
            case 0:
                nk9Var.F0();
                return;
            case 1:
                if (nk9Var.L0 != 0) {
                    nk9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (nk9Var.L0 != 1) {
                    nk9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (nk9Var.L0 != 2) {
                    nk9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                nk9Var.m0();
                return;
            case 5:
                nk9Var.v0(2147483646, 0, true);
                z87 z87Var = nk9Var.P0;
                if (z87Var != null) {
                    z87Var.f(false);
                    nk9Var.P0 = null;
                    return;
                }
                return;
            default:
                nk9Var.v0(0, 0, false);
                z87 z87Var2 = nk9Var.P0;
                if (z87Var2 != null) {
                    z87Var2.f(true);
                    nk9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
