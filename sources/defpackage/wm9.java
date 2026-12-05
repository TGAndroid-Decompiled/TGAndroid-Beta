package defpackage;
public final class wm9 implements Runnable {
    public final byte a;
    public final nn9 b;

    public wm9(nn9 nn9Var, byte b) {
        this.a = b;
        this.b = nn9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nn9 nn9Var = this.b;
        switch (b) {
            case 0:
                nn9Var.G0();
                return;
            case 1:
                if (nn9Var.L0 != 0) {
                    nn9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (nn9Var.L0 != 1) {
                    nn9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (nn9Var.L0 != 2) {
                    nn9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                nn9Var.n0();
                return;
            case 5:
                nn9Var.w0(2147483646, 0, true);
                eb7 eb7Var = nn9Var.P0;
                if (eb7Var != null) {
                    eb7Var.f(false);
                    nn9Var.P0 = null;
                    return;
                }
                return;
            default:
                nn9Var.w0(0, 0, false);
                eb7 eb7Var2 = nn9Var.P0;
                if (eb7Var2 != null) {
                    eb7Var2.f(true);
                    nn9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
