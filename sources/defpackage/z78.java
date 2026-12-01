package defpackage;
public final class z78 implements Runnable {
    public final byte a;
    public final k88 b;

    public z78(k88 k88Var, byte b) {
        this.a = b;
        this.b = k88Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k88 k88Var = this.b;
        switch (b) {
            case 0:
                if (k88Var.H) {
                    k88Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                k88Var.h();
                return;
            default:
                int i = k88.r0;
                k88Var.h();
                return;
        }
    }
}
