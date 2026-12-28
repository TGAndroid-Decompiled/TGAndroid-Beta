package defpackage;
public final class xl0 implements paf {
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
                    mf3 mf3Var = zl0Var.h;
                    mf3Var.getClass();
                    mf3Var.b();
                    mb3.c();
                    return;
                }
                zl0Var.s = true;
                return;
            case 1:
                zl0Var.r++;
                zl0Var.u();
                return;
            default:
                m55 m55Var = zl0Var.n;
                if (m55Var != null) {
                    m55Var.a();
                }
                zl0Var.d.clear();
                return;
        }
    }
}
