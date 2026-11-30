package defpackage;
public final class wq9 implements Runnable {
    public final byte a;
    public final ar9 b;

    public wq9(ar9 ar9Var, byte b) {
        this.a = b;
        this.b = ar9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ar9 ar9Var = this.b;
        switch (b) {
            case 0:
                ar9Var.c();
                return;
            default:
                ar9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(t43.h).setDuration(280L).start();
                ar9Var.c = System.currentTimeMillis();
                ar9Var.invalidate();
                try {
                    ar9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                gl.e3(ar9Var.h, 59500L);
                return;
        }
    }
}
