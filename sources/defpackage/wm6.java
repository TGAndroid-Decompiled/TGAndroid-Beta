package defpackage;
public final class wm6 implements Runnable {
    public final byte a;
    public final ym6 b;

    public wm6(ym6 ym6Var, byte b) {
        this.a = b;
        this.b = ym6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ym6 ym6Var = this.b;
        switch (b) {
            case 0:
                ym6Var.u();
                e38.f(ym6Var.e).k(178, Long.valueOf(ym6Var.s.id));
                ym6Var.E(true);
                return;
            case 1:
                ym6Var.A();
                return;
            case 2:
                ym6Var.B();
                return;
            case 3:
                e38.f(ym6Var.e).k(178, Long.valueOf(ym6Var.j()));
                return;
            case 4:
            case 7:
                ym6Var.G();
                return;
            case 5:
                ym6Var.B();
                return;
            case 6:
                if (!ym6Var.w) {
                    ym6Var.x();
                    return;
                }
                return;
            case 8:
                ym6Var.A();
                return;
            default:
                ym6Var.f();
                return;
        }
    }
}
