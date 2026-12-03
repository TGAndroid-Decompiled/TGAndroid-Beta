package defpackage;
public final class xa8 implements Runnable {
    public final byte a;
    public final hb8 b;

    public xa8(hb8 hb8Var, byte b) {
        this.a = b;
        this.b = hb8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hb8 hb8Var = this.b;
        switch (b) {
            case 0:
                nb8 nb8Var = hb8Var.x;
                ib8 ib8Var = nb8Var.K1;
                if (ib8Var != null) {
                    gib gibVar = ((xhb) ib8Var).d;
                    gibVar.Z0 = false;
                    gibVar.U();
                }
                nb8Var.e1(false);
                nb8Var.b3 = true;
                nb8Var.E0.E(true);
                return;
            case 1:
                nb8 nb8Var2 = hb8Var.x;
                nb8Var2.N3 = true;
                nb8Var2.setActive(false);
                return;
            case 2:
                nb8 nb8Var3 = hb8Var.x;
                nb8Var3.N3 = true;
                nb8Var3.setActive(false);
                return;
            default:
                ((xhb) hb8Var.x.K1).g(false);
                return;
        }
    }
}
