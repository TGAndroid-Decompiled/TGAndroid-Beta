package defpackage;
public final class x17 implements Runnable {
    public final byte a;
    public final o27 b;

    public x17(o27 o27Var, byte b) {
        this.a = b;
        this.b = o27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o27 o27Var = this.b;
        switch (b) {
            case 0:
                o27Var.m0(new x17(o27Var, (byte) 1));
                return;
            default:
                o27Var.p0();
                return;
        }
    }
}
