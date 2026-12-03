package defpackage;
public final class wd6 implements Runnable {
    public final byte a;
    public final yd6 b;

    public wd6(yd6 yd6Var, byte b) {
        this.a = b;
        this.b = yd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yd6 yd6Var = this.b;
        switch (b) {
            case 0:
                yd6Var.u();
                es7.f(yd6Var.e).k(176, Long.valueOf(yd6Var.s.id));
                yd6Var.E(true);
                return;
            case 1:
                yd6Var.A();
                return;
            case 2:
                yd6Var.B();
                return;
            case 3:
                es7.f(yd6Var.e).k(176, Long.valueOf(yd6Var.j()));
                return;
            case 4:
            case 7:
                yd6Var.G();
                return;
            case 5:
                yd6Var.B();
                return;
            case 6:
                if (!yd6Var.w) {
                    yd6Var.x();
                    return;
                }
                return;
            case 8:
                yd6Var.A();
                return;
            default:
                yd6Var.f();
                return;
        }
    }
}
