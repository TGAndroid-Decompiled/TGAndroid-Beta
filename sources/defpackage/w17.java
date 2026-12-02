package defpackage;
public final class w17 implements Runnable {
    public final byte a;
    public final n27 b;

    public w17(n27 n27Var, byte b) {
        this.a = b;
        this.b = n27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                n27Var.m0(new w17(n27Var, (byte) 1));
                return;
            default:
                n27Var.p0();
                return;
        }
    }
}
