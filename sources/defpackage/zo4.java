package defpackage;
public final class zo4 implements Runnable {
    public final byte a;
    public final gp4 b;

    public zo4(gp4 gp4Var, byte b) {
        this.a = b;
        this.b = gp4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gp4 gp4Var = this.b;
        switch (b) {
            case 0:
                gp4Var.t();
                if (gp4Var.b.g()) {
                    bm.g3(this, 500L);
                    return;
                }
                return;
            default:
                if (gp4Var.b.K()) {
                    bm.g3(this, 1500L);
                    return;
                }
                gp4Var.x = false;
                gp4Var.q(false);
                gp4Var.z = false;
                return;
        }
    }
}
