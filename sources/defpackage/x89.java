package defpackage;
public final class x89 implements Runnable {
    public final byte a;
    public final a99 b;

    public x89(a99 a99Var, byte b) {
        this.a = b;
        this.b = a99Var;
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
                a99 a99Var = this.b;
                c99 c99Var = a99Var.T;
                try {
                    a99Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                c99Var.q0 = c99Var.a0.indexOf(a99Var.e);
                c99Var.p0 = a99Var.e;
                c99Var.invalidate();
                return;
        }
    }
}
