package defpackage;
public final class yl6 implements Runnable {
    public final byte a;
    public final zl6 b;

    public yl6(zl6 zl6Var, byte b) {
        this.a = b;
        this.b = zl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zl6 zl6Var = this.b;
        switch (b) {
            case 0:
                am6 am6Var = zl6Var.d;
                if (zl6Var.b) {
                    boolean z = am6Var.M;
                    ia9 ia9Var = am6Var.L;
                    oj1 oj1Var = am6Var.n;
                    if (z && System.currentTimeMillis() - zl6Var.a >= 10000) {
                        oj1Var.setAnimation(ia9Var);
                        ia9Var.J(0, false, false);
                        ia9Var.u0 = new yl6(zl6Var, (byte) 1);
                        oj1Var.d();
                        zl6Var.a = System.currentTimeMillis();
                    }
                    oj1Var.postDelayed(zl6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                bm.f3(new yl6(zl6Var, (byte) 2));
                return;
            default:
                am6 am6Var2 = zl6Var.d;
                ia9 ia9Var2 = am6Var2.K;
                ia9Var2.J(0, false, false);
                am6Var2.n.setAnimation(ia9Var2);
                return;
        }
    }
}
