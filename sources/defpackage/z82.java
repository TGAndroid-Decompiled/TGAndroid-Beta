package defpackage;
public final class z82 implements Runnable {
    public final byte a;
    public final h92 b;

    public z82(h92 h92Var, byte b) {
        this.a = b;
        this.b = h92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h92 h92Var = this.b;
        switch (b) {
            case 0:
                h92 h92Var2 = this.b;
                h92Var2.W(true, 2147483646, 0, 0L, false);
                vc7 vc7Var = h92Var2.o0;
                if (vc7Var != null) {
                    vc7Var.f(false);
                    h92Var2.o0 = null;
                    return;
                }
                return;
            case 1:
                h92 h92Var3 = this.b;
                h92Var3.W(false, 0, 0, 0L, false);
                vc7 vc7Var2 = h92Var3.o0;
                if (vc7Var2 != null) {
                    vc7Var2.f(true);
                    h92Var3.o0 = null;
                    return;
                }
                return;
            case 2:
                if (!b6f.h(h92Var.M).p()) {
                    new lt8(h92Var.d.n1, h92Var.getContext(), h92Var.M, 43, true).show();
                    return;
                }
                return;
            case 3:
                if (h92Var.d0 && h92Var.f0 == null && h92Var.g0 == 0) {
                    h92Var.q0();
                    return;
                }
                return;
            case 4:
                rq9 rq9Var = h92Var.O;
                if (rq9Var != null) {
                    rq9Var.setSendEnabled(h92Var.N.R3());
                    return;
                }
                return;
            default:
                h92Var.y0();
                return;
        }
    }
}
