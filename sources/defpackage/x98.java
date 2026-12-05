package defpackage;
public final class x98 implements Runnable {
    public final byte a;
    public final ia8 b;

    public x98(ia8 ia8Var, byte b) {
        this.a = b;
        this.b = ia8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ia8 ia8Var = this.b;
        switch (b) {
            case 0:
                if (ia8Var.H) {
                    ia8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                ia8Var.h();
                return;
            default:
                int i = ia8.r0;
                ia8Var.h();
                return;
        }
    }
}
