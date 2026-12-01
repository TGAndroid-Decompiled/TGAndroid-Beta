package defpackage;
public final class xs1 implements Runnable {
    public final byte a;
    public final ys1 b;

    public xs1(ys1 ys1Var, byte b) {
        this.a = b;
        this.b = ys1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ys1 ys1Var = this.b;
        switch (b) {
            case 0:
                as1 as1Var = ys1Var.I.a0;
                if (as1Var != null) {
                    as1Var.o1();
                    return;
                }
                return;
            default:
                as1 as1Var2 = ys1Var.I.a0;
                if (as1Var2 != null) {
                    as1Var2.U0 = false;
                    bz1 bz1Var = as1Var2.V0;
                    if (bz1Var != null) {
                        bz1Var.s(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
