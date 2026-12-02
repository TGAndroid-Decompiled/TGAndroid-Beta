package defpackage;
public final class x41 implements Runnable {
    public final byte a;
    public final e51 b;

    public x41(e51 e51Var, byte b) {
        this.a = b;
        this.b = e51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e51 e51Var = this.b;
        switch (b) {
            case 0:
                e51Var.j0();
                return;
            case 1:
                e51Var.n0();
                return;
            default:
                x41 x41Var = e51Var.e;
                ol.r(x41Var);
                ol.e3(x41Var, 5000L);
                return;
        }
    }
}
