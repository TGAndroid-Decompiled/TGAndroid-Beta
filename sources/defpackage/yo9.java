package defpackage;
public final class yo9 implements Runnable {
    public final byte a;
    public final pp9 b;

    public yo9(pp9 pp9Var, byte b) {
        this.a = b;
        this.b = pp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pp9 pp9Var = this.b;
        switch (b) {
            case 0:
                pp9Var.H0();
                return;
            case 1:
                if (pp9Var.L0 != 0) {
                    pp9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (pp9Var.L0 != 1) {
                    pp9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (pp9Var.L0 != 2) {
                    pp9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                pp9Var.o0();
                return;
            case 5:
                pp9Var.x0(2147483646, 0, true);
                yc7 yc7Var = pp9Var.P0;
                if (yc7Var != null) {
                    yc7Var.f(false);
                    pp9Var.P0 = null;
                    return;
                }
                return;
            default:
                pp9Var.x0(0, 0, false);
                yc7 yc7Var2 = pp9Var.P0;
                if (yc7Var2 != null) {
                    yc7Var2.f(true);
                    pp9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
