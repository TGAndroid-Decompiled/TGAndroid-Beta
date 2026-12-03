package defpackage;
public final class wt9 implements Runnable {
    public final byte a;
    public final zt9 b;

    public wt9(zt9 zt9Var, byte b) {
        this.a = b;
        this.b = zt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zt9 zt9Var = this.b;
        switch (b) {
            case 0:
                zt9Var.c();
                return;
            default:
                zt9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(j63.h).setDuration(280L).start();
                zt9Var.c = System.currentTimeMillis();
                zt9Var.invalidate();
                try {
                    zt9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                ol.e3(zt9Var.h, 59500L);
                return;
        }
    }
}
