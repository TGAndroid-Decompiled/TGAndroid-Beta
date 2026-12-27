package defpackage;
public final class xy0 extends d6 {
    public final byte a;
    public final nz0 b;

    public xy0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!nz0Var.H.A()) {
                        nz0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    nz0Var.C0 = true;
                    nz0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    nz0Var.v();
                    return;
                }
                return;
        }
    }
}
