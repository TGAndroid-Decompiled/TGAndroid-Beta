package defpackage;
public final class wl9 implements Runnable {
    public final byte a;
    public final zl9 b;

    public wl9(zl9 zl9Var, byte b) {
        this.a = b;
        this.b = zl9Var;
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
                zl9 zl9Var = this.b;
                bm9 bm9Var = zl9Var.T;
                try {
                    zl9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                bm9Var.q0 = bm9Var.a0.indexOf(zl9Var.e);
                bm9Var.p0 = zl9Var.e;
                bm9Var.invalidate();
                return;
        }
    }
}
