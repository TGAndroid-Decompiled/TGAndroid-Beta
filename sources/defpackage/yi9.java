package defpackage;
public final class yi9 implements Runnable {
    public final byte a;
    public final qj9 b;

    public yi9(qj9 qj9Var, byte b) {
        this.a = b;
        this.b = qj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qj9 qj9Var = this.b;
        switch (b) {
            case 0:
                qj9Var.G0();
                return;
            case 1:
                if (qj9Var.L0 != 0) {
                    qj9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (qj9Var.L0 != 1) {
                    qj9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (qj9Var.L0 != 2) {
                    qj9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                qj9Var.n0();
                return;
            case 5:
                qj9Var.w0(2147483646, 0, true);
                r87 r87Var = qj9Var.P0;
                if (r87Var != null) {
                    r87Var.f(false);
                    qj9Var.P0 = null;
                    return;
                }
                return;
            default:
                qj9Var.w0(0, 0, false);
                r87 r87Var2 = qj9Var.P0;
                if (r87Var2 != null) {
                    r87Var2.f(true);
                    qj9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
