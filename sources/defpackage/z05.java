package defpackage;
public final class z05 implements Runnable {
    public final byte a;
    public final i15 b;

    public z05(i15 i15Var, byte b) {
        this.a = b;
        this.b = i15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                i15Var.n.setVisibility(8);
                return;
            case 1:
                if (!i15Var.B) {
                    i15Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                i15Var.b.presentFragment(new j9b());
                return;
            case 3:
                i15Var.b.presentFragment(new urb());
                return;
            case 4:
                if (!i15Var.A) {
                    i15Var.i.setVisibility(8);
                }
                i15Var.f.a.z0();
                return;
            default:
                i15Var.f();
                return;
        }
    }
}
