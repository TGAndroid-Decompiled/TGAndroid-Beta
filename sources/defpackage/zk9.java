package defpackage;
public final class zk9 implements Runnable {
    public final byte a;
    public final ql9 b;

    public zk9(ql9 ql9Var, byte b) {
        this.a = b;
        this.b = ql9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ql9 ql9Var = this.b;
        switch (b) {
            case 0:
                ql9Var.F0();
                return;
            case 1:
                if (ql9Var.L0 != 0) {
                    ql9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (ql9Var.L0 != 1) {
                    ql9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (ql9Var.L0 != 2) {
                    ql9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                ql9Var.m0();
                return;
            case 5:
                ql9Var.v0(2147483646, 0, true);
                aa7 aa7Var = ql9Var.P0;
                if (aa7Var != null) {
                    aa7Var.f(false);
                    ql9Var.P0 = null;
                    return;
                }
                return;
            default:
                ql9Var.v0(0, 0, false);
                aa7 aa7Var2 = ql9Var.P0;
                if (aa7Var2 != null) {
                    aa7Var2.f(true);
                    ql9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
