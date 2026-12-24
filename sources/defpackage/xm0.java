package defpackage;
public final class xm0 implements z0d {
    public final byte a;
    public final zm0 b;

    public xm0(zm0 zm0Var, byte b) {
        this.a = b;
        this.b = zm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zm0 zm0Var = this.b;
        switch (b) {
            case 0:
                if (zm0Var.d.isEmpty()) {
                    qi3 qi3Var = zm0Var.h;
                    qi3Var.getClass();
                    qi3Var.b();
                    re3.c();
                    return;
                }
                zm0Var.s = true;
                return;
            case 1:
                zm0Var.r++;
                zm0Var.u();
                return;
            default:
                u95 u95Var = zm0Var.n;
                if (u95Var != null) {
                    u95Var.a();
                }
                zm0Var.d.clear();
                return;
        }
    }
}
