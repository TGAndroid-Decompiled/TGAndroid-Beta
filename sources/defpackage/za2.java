package defpackage;
public final class za2 implements Runnable {
    public final byte a;
    public final ib2 b;

    public za2(ib2 ib2Var, byte b) {
        this.a = b;
        this.b = ib2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ib2 ib2Var = this.b;
        switch (b) {
            case 0:
                ib2 ib2Var2 = this.b;
                ib2Var2.W(true, 2147483646, 0, 0L, false);
                vj7 vj7Var = ib2Var2.o0;
                if (vj7Var != null) {
                    vj7Var.f(false);
                    ib2Var2.o0 = null;
                    return;
                }
                return;
            case 1:
                ib2 ib2Var3 = this.b;
                ib2Var3.W(false, 0, 0, 0L, false);
                vj7 vj7Var2 = ib2Var3.o0;
                if (vj7Var2 != null) {
                    vj7Var2.f(true);
                    ib2Var3.o0 = null;
                    return;
                }
                return;
            case 2:
                if (!mfe.h(ib2Var.M).p()) {
                    new w19(ib2Var.d.n1, ib2Var.getContext(), ib2Var.M, 43, true).show();
                    return;
                }
                return;
            case 3:
                if (ib2Var.d0 && ib2Var.f0 == null && ib2Var.g0 == 0) {
                    ib2Var.q0();
                    return;
                }
                return;
            case 4:
                zz9 zz9Var = ib2Var.O;
                if (zz9Var != null) {
                    zz9Var.setSendEnabled(ib2Var.N.R3());
                    return;
                }
                return;
            default:
                ib2Var.y0();
                return;
        }
    }
}
