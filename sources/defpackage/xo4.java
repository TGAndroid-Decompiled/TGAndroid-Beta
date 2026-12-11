package defpackage;
public final class xo4 implements Runnable {
    public final byte a;
    public final ep4 b;

    public xo4(ep4 ep4Var, byte b) {
        this.a = b;
        this.b = ep4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ep4 ep4Var = this.b;
        switch (b) {
            case 0:
                ep4Var.t();
                if (ep4Var.b.f()) {
                    am.g3(this, 500L);
                    return;
                }
                return;
            default:
                if (ep4Var.b.I()) {
                    am.g3(this, 1500L);
                    return;
                }
                ep4Var.x = false;
                ep4Var.q(false);
                ep4Var.z = false;
                return;
        }
    }
}
