package defpackage;
public final class wl0 implements oyc {
    public final byte a;
    public final yl0 b;

    public wl0(yl0 yl0Var, byte b) {
        this.a = b;
        this.b = yl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yl0 yl0Var = this.b;
        switch (b) {
            case 0:
                if (yl0Var.d.isEmpty()) {
                    lh3 lh3Var = yl0Var.h;
                    lh3Var.getClass();
                    lh3Var.b();
                    nd3.c();
                    return;
                }
                yl0Var.s = true;
                return;
            case 1:
                yl0Var.r++;
                yl0Var.u();
                return;
            default:
                l85 l85Var = yl0Var.n;
                if (l85Var != null) {
                    l85Var.a();
                }
                yl0Var.d.clear();
                return;
        }
    }
}
