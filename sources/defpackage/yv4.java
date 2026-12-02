package defpackage;
public final class yv4 implements Runnable {
    public final byte a;
    public final zv4 b;

    public yv4(zv4 zv4Var, byte b) {
        this.a = b;
        this.b = zv4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zv4 zv4Var = this.b;
        switch (b) {
            case 0:
                if (zv4Var.d.K == zv4Var) {
                    zv4Var.d.a0 = false;
                    zv4Var.d.b0 = null;
                    zv4Var.d.h();
                    return;
                }
                return;
            default:
                if (zv4Var.d.K == zv4Var && !zv4Var.b) {
                    zv4Var.d.a0 = true;
                    Runnable runnable = zv4Var.d.b0;
                    zv4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
