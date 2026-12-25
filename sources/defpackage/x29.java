package defpackage;
public final class x29 implements Runnable {
    public final byte a;
    public final c39 b;

    public x29(c39 c39Var, byte b) {
        this.a = b;
        this.b = c39Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c39 c39Var = this.b;
        switch (b) {
            case 0:
                ro2 ro2Var = c39Var.h;
                if (ro2Var != null) {
                    ro2Var.close();
                    return;
                }
                return;
            default:
                c39Var.a();
                return;
        }
    }
}
