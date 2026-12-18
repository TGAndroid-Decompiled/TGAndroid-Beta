package defpackage;
public final class x97 implements Runnable {
    public final byte a;
    public final na7 b;

    public x97(na7 na7Var, byte b) {
        this.a = b;
        this.b = na7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        na7 na7Var = this.b;
        switch (b) {
            case 0:
                na7Var.m0(new x97(na7Var, (byte) 1));
                return;
            default:
                na7Var.p0();
                return;
        }
    }
}
