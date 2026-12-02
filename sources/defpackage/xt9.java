package defpackage;
public final class xt9 implements Runnable {
    public final byte a;
    public final au9 b;

    public xt9(au9 au9Var, byte b) {
        this.a = b;
        this.b = au9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        au9 au9Var = this.b;
        switch (b) {
            case 0:
                au9Var.c();
                return;
            default:
                au9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(j63.h).setDuration(280L).start();
                au9Var.c = System.currentTimeMillis();
                au9Var.invalidate();
                try {
                    au9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                ol.e3(au9Var.h, 59500L);
                return;
        }
    }
}
