package defpackage;
public final class w79 implements Runnable {
    public final byte a;
    public final a89 b;

    public w79(a89 a89Var, byte b) {
        this.a = b;
        this.b = a89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a89 a89Var = this.b;
        switch (b) {
            case 0:
                if (a89Var.h == null && a89Var.d != null && !a89Var.isFinished && a89Var.getParentActivity() != null) {
                    a89Var.g0(a89Var.d.H0(), 0.0f, true);
                    a89Var.h.setVisibility(4);
                    a14 a14Var = a89Var.y;
                    if (a14Var != null) {
                        a14Var.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                a14 a14Var2 = a89Var.y;
                if (a14Var2 != null) {
                    a14Var2.invalidate();
                }
                a89Var.n0();
                return;
            default:
                a89Var.l0();
                return;
        }
    }
}
