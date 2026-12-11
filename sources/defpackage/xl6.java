package defpackage;
public final class xl6 implements Runnable {
    public final byte a;
    public final yl6 b;

    public xl6(yl6 yl6Var, byte b) {
        this.a = b;
        this.b = yl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yl6 yl6Var = this.b;
        switch (b) {
            case 0:
                zl6 zl6Var = yl6Var.d;
                if (yl6Var.b) {
                    boolean z = zl6Var.M;
                    z99 z99Var = zl6Var.L;
                    lj1 lj1Var = zl6Var.n;
                    if (z && System.currentTimeMillis() - yl6Var.a >= 10000) {
                        lj1Var.setAnimation(z99Var);
                        z99Var.J(0, false, false);
                        z99Var.u0 = new xl6(yl6Var, (byte) 1);
                        lj1Var.d();
                        yl6Var.a = System.currentTimeMillis();
                    }
                    lj1Var.postDelayed(yl6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                am.f3(new xl6(yl6Var, (byte) 2));
                return;
            default:
                zl6 zl6Var2 = yl6Var.d;
                z99 z99Var2 = zl6Var2.K;
                z99Var2.J(0, false, false);
                zl6Var2.n.setAnimation(z99Var2);
                return;
        }
    }
}
