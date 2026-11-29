package defpackage;
public final class xt2 implements Runnable {
    public final byte a;
    public final vz6 b;
    public final uy6 c;

    public xt2(vz6 vz6Var, uy6 uy6Var, byte b) {
        this.a = b;
        this.b = vz6Var;
        this.c = uy6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uy6 uy6Var = this.c;
        vz6 vz6Var = this.b;
        switch (b) {
            case 0:
                if (!vz6Var.i()) {
                    if (vz6Var.x) {
                        if (!vz6.j(uy6Var)) {
                            if (vz6Var.h(uy6Var)) {
                                vz6Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    vz6Var.e.getClass();
                    return;
                }
                return;
            case 1:
                vz6Var.g.S(uy6Var, Integer.MIN_VALUE, 1, p17.X(new c17((byte) 2)));
                return;
            case 2:
                vz6Var.g.S(uy6Var, Integer.MIN_VALUE, 9, p17.X(new c17((byte) 7)));
                return;
            case 3:
                vz6Var.g.S(uy6Var, Integer.MIN_VALUE, 7, p17.X(new c17((byte) 4)));
                return;
            case 4:
                vz6Var.g.S(uy6Var, Integer.MIN_VALUE, 12, p17.X(new c17((byte) 6)));
                return;
            case 5:
                vz6Var.g.S(uy6Var, Integer.MIN_VALUE, 11, p17.X(new c17((byte) 3)));
                return;
            case 6:
                vz6Var.g.S(uy6Var, Integer.MIN_VALUE, 3, p17.X(new c17((byte) 8)));
                return;
            case 7:
                vz6Var.g.S(uy6Var, Integer.MIN_VALUE, 1, p17.X(new c17((byte) 2)));
                return;
            case 8:
                vz6Var.g.Q(uy6Var, Integer.MIN_VALUE);
                return;
            default:
                vz6Var.g.Q(uy6Var, Integer.MIN_VALUE);
                return;
        }
    }
}
