package defpackage;
public final class wm0 implements nzc {
    public final byte a;
    public final ym0 b;

    public wm0(ym0 ym0Var, byte b) {
        this.a = b;
        this.b = ym0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ym0 ym0Var = this.b;
        switch (b) {
            case 0:
                if (ym0Var.d.isEmpty()) {
                    oi3 oi3Var = ym0Var.h;
                    oi3Var.getClass();
                    oi3Var.b();
                    pe3.c();
                    return;
                }
                ym0Var.s = true;
                return;
            case 1:
                ym0Var.r++;
                ym0Var.u();
                return;
            default:
                s95 s95Var = ym0Var.n;
                if (s95Var != null) {
                    s95Var.a();
                }
                ym0Var.d.clear();
                return;
        }
    }
}
