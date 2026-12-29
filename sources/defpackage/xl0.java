package defpackage;
public final class xl0 implements lef {
    public final byte a;
    public final zl0 b;

    public xl0(zl0 zl0Var, byte b) {
        this.a = b;
        this.b = zl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zl0 zl0Var = this.b;
        switch (b) {
            case 0:
                if (zl0Var.d.isEmpty()) {
                    nf3 nf3Var = zl0Var.h;
                    nf3Var.getClass();
                    nf3Var.b();
                    nb3.c();
                    return;
                }
                zl0Var.s = true;
                return;
            case 1:
                zl0Var.r++;
                zl0Var.u();
                return;
            default:
                n55 n55Var = zl0Var.n;
                if (n55Var != null) {
                    n55Var.a();
                }
                zl0Var.d.clear();
                return;
        }
    }
}
