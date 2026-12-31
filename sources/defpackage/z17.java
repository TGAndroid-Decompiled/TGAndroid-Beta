package defpackage;
public final class z17 implements Runnable {
    public final byte a;
    public final g27 b;
    public final yl8 c;

    public z17(g27 g27Var, yl8 yl8Var, byte b) {
        this.a = b;
        this.b = g27Var;
        this.c = yl8Var;
    }

    @Override
    public final void run() {
        zye zyeVar;
        byte b = this.a;
        yl8 yl8Var = this.c;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                g27Var.p.D(g27Var.f0(yl8Var));
                x80 x80Var = g27Var.l;
                if (yl8Var.q().a(17)) {
                    zyeVar = yl8Var.y0();
                } else {
                    zyeVar = zye.a;
                }
                x80Var.S(zyeVar);
                return;
            default:
                g27Var.p.D(g27Var.f0(yl8Var));
                return;
        }
    }
}
