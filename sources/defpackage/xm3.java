package defpackage;
public final class xm3 implements Runnable {
    public final byte a;
    public final in3 b;

    public xm3(in3 in3Var, byte b) {
        this.a = b;
        this.b = in3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        in3 in3Var = this.b;
        switch (b) {
            case 0:
                zi4 zi4Var = in3Var.E0;
                if (zi4Var != null) {
                    ((ri3) zi4Var).i(false, null, in3Var.C0, in3Var.D0);
                    return;
                }
                return;
            default:
                in3Var.c = fn3.d;
                in3Var.M.clear();
                int i = in3Var.J0;
                if (i >= 0 && i < in3Var.b()) {
                    in3Var.g(in3Var.J0);
                }
                in3Var.P();
                return;
        }
    }
}
