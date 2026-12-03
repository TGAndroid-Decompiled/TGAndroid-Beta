package defpackage;
public final class xv4 implements Runnable {
    public final byte a;
    public final yv4 b;

    public xv4(yv4 yv4Var, byte b) {
        this.a = b;
        this.b = yv4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yv4 yv4Var = this.b;
        switch (b) {
            case 0:
                if (yv4Var.d.K == yv4Var) {
                    yv4Var.d.a0 = false;
                    yv4Var.d.b0 = null;
                    yv4Var.d.h();
                    return;
                }
                return;
            default:
                if (yv4Var.d.K == yv4Var && !yv4Var.b) {
                    yv4Var.d.a0 = true;
                    Runnable runnable = yv4Var.d.b0;
                    yv4Var.d.b0 = null;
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
