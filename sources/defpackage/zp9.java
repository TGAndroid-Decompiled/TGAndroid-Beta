package defpackage;
public final class zp9 implements Runnable {
    public final byte a;
    public final qq9 b;

    public zp9(qq9 qq9Var, byte b) {
        this.a = b;
        this.b = qq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qq9 qq9Var = this.b;
        switch (b) {
            case 0:
                qq9Var.O0();
                return;
            case 1:
                if (qq9Var.O0 != 0) {
                    qq9Var.e0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (qq9Var.O0 != 1) {
                    qq9Var.l0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (qq9Var.O0 != 2) {
                    qq9Var.z0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                qq9Var.v0();
                return;
            case 5:
                qq9Var.E0(2147483646, 0, true);
                be7 be7Var = qq9Var.S0;
                if (be7Var != null) {
                    be7Var.f(false);
                    qq9Var.S0 = null;
                    return;
                }
                return;
            default:
                qq9Var.E0(0, 0, false);
                be7 be7Var2 = qq9Var.S0;
                if (be7Var2 != null) {
                    be7Var2.f(true);
                    qq9Var.S0 = null;
                    return;
                }
                return;
        }
    }
}
