package defpackage;
public final class x91 implements Runnable {
    public final byte a;
    public final ta1 b;

    public x91(ta1 ta1Var, byte b) {
        this.a = b;
        this.b = ta1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ta1 ta1Var = this.b;
        switch (b) {
            case 0:
                ta1Var.l0(false);
                return;
            default:
                ta1Var.c0();
                return;
        }
    }
}
