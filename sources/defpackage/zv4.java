package defpackage;
public final class zv4 implements Runnable {
    public final byte a;
    public final aw4 b;

    public zv4(aw4 aw4Var, byte b) {
        this.a = b;
        this.b = aw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aw4 aw4Var = this.b;
        switch (b) {
            case 0:
                if (aw4Var.d.K == aw4Var) {
                    aw4Var.d.a0 = false;
                    aw4Var.d.b0 = null;
                    aw4Var.d.h();
                    return;
                }
                return;
            default:
                if (aw4Var.d.K == aw4Var && !aw4Var.b) {
                    aw4Var.d.a0 = true;
                    Runnable runnable = aw4Var.d.b0;
                    aw4Var.d.b0 = null;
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
