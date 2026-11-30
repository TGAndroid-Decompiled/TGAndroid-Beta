package defpackage;
public final class ya6 implements Runnable {
    public final byte a;
    public final ab6 b;

    public ya6(ab6 ab6Var, byte b) {
        this.a = b;
        this.b = ab6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ab6 ab6Var = this.b;
        switch (b) {
            case 0:
                ab6Var.u();
                ep7.f(ab6Var.e).k(177, Long.valueOf(ab6Var.s.id));
                ab6Var.E(true);
                return;
            case 1:
                ab6Var.A();
                return;
            case 2:
                ab6Var.B();
                return;
            case 3:
                ep7.f(ab6Var.e).k(177, Long.valueOf(ab6Var.j()));
                return;
            case 4:
            case 7:
                ab6Var.G();
                return;
            case 5:
                ab6Var.B();
                return;
            case 6:
                if (!ab6Var.w) {
                    ab6Var.x();
                    return;
                }
                return;
            case 8:
                ab6Var.A();
                return;
            default:
                ab6Var.f();
                return;
        }
    }
}
