package defpackage;
public final class zb4 implements Runnable {
    public final byte a;
    public final mc4 b;

    public zb4(mc4 mc4Var, byte b) {
        this.a = b;
        this.b = mc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mc4 mc4Var = this.b;
        switch (b) {
            case 0:
                mc4Var.C();
                return;
            default:
                mc4Var.requestLayout();
                return;
        }
    }
}
