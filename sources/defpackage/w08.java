package defpackage;
public final class w08 implements Runnable {
    public final byte a;
    public final vl2 b;

    public w08(vl2 vl2Var, byte b) {
        this.a = b;
        this.b = vl2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vl2 vl2Var = this.b;
        switch (b) {
            case 0:
                vl2Var.D(1.0f);
                return;
            default:
                vl2Var.D(1.0f);
                return;
        }
    }
}
