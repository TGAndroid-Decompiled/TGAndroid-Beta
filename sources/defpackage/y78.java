package defpackage;
public final class y78 implements Runnable {
    public final byte a;
    public final j88 b;

    public y78(j88 j88Var, byte b) {
        this.a = b;
        this.b = j88Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j88 j88Var = this.b;
        switch (b) {
            case 0:
                if (j88Var.H) {
                    j88Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                j88Var.h();
                return;
            default:
                int i = j88.r0;
                j88Var.h();
                return;
        }
    }
}
