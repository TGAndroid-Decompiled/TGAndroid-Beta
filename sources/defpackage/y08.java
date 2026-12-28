package defpackage;
public final class y08 implements Runnable {
    public final byte a;
    public final c18 b;

    public y08(c18 c18Var, byte b) {
        this.a = b;
        this.b = c18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                if (c18Var.j2) {
                    c18Var.j2 = false;
                    c18Var.b2.setLoading(false);
                    c18Var.W0();
                    return;
                }
                return;
            case 1:
                if (!c18Var.h2) {
                    c18Var.h2 = true;
                    c18Var.g2 = false;
                    c18Var.f2 = false;
                    c18Var.dismiss();
                    Runnable runnable = c18Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!c18Var.i2) {
                    c18Var.i2 = true;
                    Runnable runnable2 = c18Var.s2;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                c18Var.V0();
                return;
            default:
                c18Var.dismiss();
                return;
        }
    }
}
