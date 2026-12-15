package defpackage;
public final class x05 implements Runnable {
    public final byte a;
    public final g15 b;

    public x05(g15 g15Var, byte b) {
        this.a = b;
        this.b = g15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g15 g15Var = this.b;
        switch (b) {
            case 0:
                g15Var.n.setVisibility(8);
                return;
            case 1:
                if (!g15Var.B) {
                    g15Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                g15Var.b.presentFragment(new g9b());
                return;
            case 3:
                g15Var.b.presentFragment(new nrb());
                return;
            case 4:
                if (!g15Var.A) {
                    g15Var.i.setVisibility(8);
                }
                g15Var.f.a.z0();
                return;
            default:
                g15Var.f();
                return;
        }
    }
}
