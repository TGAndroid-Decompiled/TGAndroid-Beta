package defpackage;
public final class wk9 implements Runnable {
    public final byte a;
    public final zk9 b;

    public wk9(zk9 zk9Var, byte b) {
        this.a = b;
        this.b = zk9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().x() != null && !this.b.a.getImageReceiver().x().m0 && !this.b.a.getImageReceiver().x().u()) {
                    this.b.a.getImageReceiver().x().start();
                }
                this.b.I = false;
                return;
            default:
                zk9 zk9Var = this.b;
                bl9 bl9Var = zk9Var.T;
                try {
                    zk9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                bl9Var.q0 = bl9Var.a0.indexOf(zk9Var.e);
                bl9Var.p0 = zk9Var.e;
                bl9Var.invalidate();
                return;
        }
    }
}
