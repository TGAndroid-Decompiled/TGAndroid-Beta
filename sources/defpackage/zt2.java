package defpackage;
public final class zt2 implements Runnable {
    public final byte a;
    public final lu2 b;

    public zt2(lu2 lu2Var, byte b) {
        this.a = b;
        this.b = lu2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lu2 lu2Var = this.b;
        switch (b) {
            case 0:
                lu2Var.c0();
                return;
            case 1:
                if (lu2Var.K) {
                    lu2Var.d.d.requestFocus();
                    gl.F3(lu2Var.d.d);
                    return;
                }
                return;
            default:
                lu2Var.presentFragment(cv1.ga(lu2Var.I), true);
                return;
        }
    }
}
