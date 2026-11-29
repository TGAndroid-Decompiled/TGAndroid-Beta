package defpackage;
public final class wz6 implements Runnable {
    public final byte a;
    public final n07 b;

    public wz6(n07 n07Var, byte b) {
        this.a = b;
        this.b = n07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n07 n07Var = this.b;
        switch (b) {
            case 0:
                n07Var.m0(new wz6(n07Var, (byte) 1));
                return;
            default:
                n07Var.p0();
                return;
        }
    }
}
