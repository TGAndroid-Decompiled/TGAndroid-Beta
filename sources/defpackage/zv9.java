package defpackage;
public final class zv9 implements Runnable {
    public final byte a;
    public final cw9 b;

    public zv9(cw9 cw9Var, byte b) {
        this.a = b;
        this.b = cw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cw9 cw9Var = this.b;
        switch (b) {
            case 0:
                cw9Var.c();
                return;
            default:
                cw9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(r63.h).setDuration(280L).start();
                cw9Var.c = System.currentTimeMillis();
                cw9Var.invalidate();
                try {
                    cw9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                am.g3(cw9Var.h, 59500L);
                return;
        }
    }
}
