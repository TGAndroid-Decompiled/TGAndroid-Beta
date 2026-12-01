package defpackage;
public final class wk9 implements Runnable {
    public final byte a;
    public final nl9 b;

    public wk9(nl9 nl9Var, byte b) {
        this.a = b;
        this.b = nl9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                nl9Var.F0();
                return;
            case 1:
                if (nl9Var.L0 != 0) {
                    nl9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (nl9Var.L0 != 1) {
                    nl9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (nl9Var.L0 != 2) {
                    nl9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                nl9Var.m0();
                return;
            case 5:
                nl9Var.v0(2147483646, 0, true);
                z97 z97Var = nl9Var.P0;
                if (z97Var != null) {
                    z97Var.f(false);
                    nl9Var.P0 = null;
                    return;
                }
                return;
            default:
                nl9Var.v0(0, 0, false);
                z97 z97Var2 = nl9Var.P0;
                if (z97Var2 != null) {
                    z97Var2.f(true);
                    nl9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
