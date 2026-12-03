package defpackage;
public final class wl3 implements Runnable {
    public final byte a;
    public final dm3 b;

    public wl3(dm3 dm3Var, byte b) {
        this.a = b;
        this.b = dm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dm3 dm3Var = this.b;
        switch (b) {
            case 0:
                for (rl3 rl3Var : dm3Var.S.f0) {
                    ((w86) rl3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                dm3Var.K();
                return;
        }
    }
}
