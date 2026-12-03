package defpackage;
public final class xb4 implements Runnable {
    public final byte a;
    public final hc4 b;

    public xb4(hc4 hc4Var, byte b) {
        this.a = b;
        this.b = hc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hc4 hc4Var = this.b;
        switch (b) {
            case 0:
                hc4Var.v();
                return;
            default:
                hc4Var.requestLayout();
                return;
        }
    }
}
