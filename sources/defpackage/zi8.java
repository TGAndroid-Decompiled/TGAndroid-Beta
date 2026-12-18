package defpackage;
public final class zi8 implements Runnable {
    public final byte a;
    public final jj8 b;

    public zi8(jj8 jj8Var, byte b) {
        this.a = b;
        this.b = jj8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jj8 jj8Var = this.b;
        switch (b) {
            case 0:
                if (jj8Var.K) {
                    jj8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                jj8Var.h();
                return;
            default:
                int i = jj8.u0;
                jj8Var.h();
                return;
        }
    }
}
