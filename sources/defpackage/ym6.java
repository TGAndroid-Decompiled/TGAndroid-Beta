package defpackage;
public final class ym6 implements Runnable {
    public final byte a;
    public final zm6 b;

    public ym6(zm6 zm6Var, byte b) {
        this.a = b;
        this.b = zm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zm6 zm6Var = this.b;
        switch (b) {
            case 0:
                an6 an6Var = zm6Var.d;
                if (zm6Var.b) {
                    boolean z = an6Var.M;
                    gb9 gb9Var = an6Var.L;
                    oj1 oj1Var = an6Var.n;
                    if (z && System.currentTimeMillis() - zm6Var.a >= 10000) {
                        oj1Var.setAnimation(gb9Var);
                        gb9Var.J(0, false, false);
                        gb9Var.u0 = new ym6(zm6Var, (byte) 1);
                        oj1Var.d();
                        zm6Var.a = System.currentTimeMillis();
                    }
                    oj1Var.postDelayed(zm6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                bm.f3(new ym6(zm6Var, (byte) 2));
                return;
            default:
                an6 an6Var2 = zm6Var.d;
                gb9 gb9Var2 = an6Var2.K;
                gb9Var2.J(0, false, false);
                an6Var2.n.setAnimation(gb9Var2);
                return;
        }
    }
}
