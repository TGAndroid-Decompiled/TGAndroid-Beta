package defpackage;
public final class xx0 extends c6 {
    public final byte a;
    public final ny0 b;

    public xx0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!ny0Var.H.A()) {
                        ny0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    ny0Var.C0 = true;
                    ny0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    ny0Var.v();
                    return;
                }
                return;
        }
    }
}
