package defpackage;
public final class zl9 implements Runnable {
    public final byte a;
    public final dm9 b;

    public zl9(dm9 dm9Var, byte b) {
        this.a = b;
        this.b = dm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dm9 dm9Var = this.b;
        switch (b) {
            case 0:
                dm9Var.T0();
                return;
            default:
                dm9Var.d2.O(true);
                bm.g3(new zl9(dm9Var, (byte) 0), 150L);
                return;
        }
    }
}
