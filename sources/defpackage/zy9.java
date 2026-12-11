package defpackage;
public final class zy9 implements Runnable {
    public final byte a;
    public final gz9 b;
    public final Runnable c;

    public zy9(gz9 gz9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = gz9Var;
        this.c = runnable;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        gz9 gz9Var = this.b;
        switch (b) {
            case 0:
                if (!gz9Var.h) {
                    runnable.run();
                    return;
                }
                return;
            default:
                if (!gz9Var.h) {
                    gz9Var.h = true;
                    gz9Var.e.C();
                    gz9Var.b.removeCallbacks(gz9Var.n);
                    a94 a94Var = gz9Var.f;
                    if (a94Var != null) {
                        a94Var.g1();
                        gz9Var.f = null;
                    }
                    gz9Var.g = null;
                    gz9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
