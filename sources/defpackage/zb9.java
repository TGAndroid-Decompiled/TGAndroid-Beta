package defpackage;
public final class zb9 implements Runnable {
    public final byte a;
    public final cc9 b;

    public zb9(cc9 cc9Var, byte b) {
        this.a = b;
        this.b = cc9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().y() != null && !this.b.a.getImageReceiver().y().l0 && !this.b.a.getImageReceiver().y().u()) {
                    this.b.a.getImageReceiver().y().start();
                }
                this.b.F = false;
                return;
            default:
                cc9 cc9Var = this.b;
                ec9 ec9Var = cc9Var.Q;
                try {
                    cc9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                ec9Var.n0 = ec9Var.U.indexOf(cc9Var.e);
                ec9Var.m0 = cc9Var.e;
                ec9Var.invalidate();
                return;
        }
    }
}
