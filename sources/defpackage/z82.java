package defpackage;
public final class z82 implements Runnable {
    public final byte a;
    public final j92 b;

    public z82(j92 j92Var, byte b) {
        this.a = b;
        this.b = j92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j92 j92Var = this.b;
        switch (b) {
            case 0:
                j92 j92Var2 = this.b;
                j92Var2.W(true, 2147483646, 0, 0L, false);
                sa7 sa7Var = j92Var2.l0;
                if (sa7Var != null) {
                    sa7Var.f(false);
                    j92Var2.l0 = null;
                    return;
                }
                return;
            case 1:
                j92 j92Var3 = this.b;
                j92Var3.W(false, 0, 0, 0L, false);
                sa7 sa7Var2 = j92Var3.l0;
                if (sa7Var2 != null) {
                    sa7Var2.f(true);
                    j92Var3.l0 = null;
                    return;
                }
                return;
            case 2:
                if (!xgc.h(j92Var.J).p()) {
                    new cq8(j92Var.d.k1, j92Var.getContext(), j92Var.J, 43, true).show();
                    return;
                }
                return;
            case 3:
                if (j92Var.a0 && j92Var.c0 == null && j92Var.d0 == 0) {
                    j92Var.p0();
                    return;
                }
                return;
            case 4:
                co9 co9Var = j92Var.L;
                if (co9Var != null) {
                    co9Var.setSendEnabled(j92Var.K.P3());
                    return;
                }
                return;
            default:
                j92Var.x0();
                return;
        }
    }
}
