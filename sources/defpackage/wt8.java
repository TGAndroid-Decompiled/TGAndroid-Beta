package defpackage;
public final class wt8 implements Runnable {
    public final byte a;
    public final yt8 b;

    public wt8(yt8 yt8Var, byte b) {
        this.a = b;
        this.b = yt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yt8 yt8Var = this.b;
        switch (b) {
            case 0:
                yt8Var.d.a(false);
                return;
            default:
                Runnable runnable = yt8Var.L;
                yt8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = yt8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
