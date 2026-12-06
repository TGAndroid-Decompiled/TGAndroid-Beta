package defpackage;
public final class wy7 implements Runnable {
    public final byte a;
    public final az7 b;

    public wy7(az7 az7Var, byte b) {
        this.a = b;
        this.b = az7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                if (az7Var.g2) {
                    az7Var.g2 = false;
                    az7Var.Y1.setLoading(false);
                    az7Var.V0();
                    return;
                }
                return;
            case 1:
                if (!az7Var.e2) {
                    az7Var.e2 = true;
                    az7Var.d2 = false;
                    az7Var.c2 = false;
                    az7Var.dismiss();
                    Runnable runnable = az7Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!az7Var.f2) {
                    az7Var.f2 = true;
                    ta5 ta5Var = az7Var.o2;
                    if (ta5Var != null) {
                        ta5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                az7Var.U0();
                return;
            default:
                az7Var.dismiss();
                return;
        }
    }
}
