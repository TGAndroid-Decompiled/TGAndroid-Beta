package defpackage;
public final class x39 implements Runnable {
    public final byte a;
    public final c49 b;

    public x39(c49 c49Var, byte b) {
        this.a = b;
        this.b = c49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c49 c49Var = this.b;
        switch (b) {
            case 0:
                to2 to2Var = c49Var.h;
                if (to2Var != null) {
                    to2Var.close();
                    return;
                }
                return;
            default:
                c49Var.a();
                return;
        }
    }
}
