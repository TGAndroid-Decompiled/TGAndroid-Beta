package defpackage;
public final class x49 implements Runnable {
    public final byte a;
    public final b59 b;

    public x49(b59 b59Var, byte b) {
        this.a = b;
        this.b = b59Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b59 b59Var = this.b;
        switch (b) {
            case 0:
                if (b59Var.h == null && b59Var.d != null && !b59Var.isFinished && b59Var.getParentActivity() != null) {
                    b59Var.g0(b59Var.d.H0(), 0.0f, true);
                    b59Var.h.setVisibility(4);
                    q04 q04Var = b59Var.y;
                    if (q04Var != null) {
                        q04Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                q04 q04Var2 = b59Var.y;
                if (q04Var2 != null) {
                    q04Var2.invalidate();
                }
                b59Var.n0();
                return;
            default:
                b59Var.l0();
                return;
        }
    }
}
