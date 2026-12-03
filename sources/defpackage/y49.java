package defpackage;
public final class y49 implements Runnable {
    public final byte a;
    public final c59 b;

    public y49(c59 c59Var, byte b) {
        this.a = b;
        this.b = c59Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c59 c59Var = this.b;
        switch (b) {
            case 0:
                if (c59Var.h == null && c59Var.d != null && !c59Var.isFinished && c59Var.getParentActivity() != null) {
                    c59Var.g0(c59Var.d.H0(), 0.0f, true);
                    c59Var.h.setVisibility(4);
                    r04 r04Var = c59Var.y;
                    if (r04Var != null) {
                        r04Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                r04 r04Var2 = c59Var.y;
                if (r04Var2 != null) {
                    r04Var2.invalidate();
                }
                c59Var.n0();
                return;
            default:
                c59Var.l0();
                return;
        }
    }
}
