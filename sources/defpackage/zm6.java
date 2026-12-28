package defpackage;
public final class zm6 implements Runnable {
    public final byte a;
    public final an6 b;

    public zm6(an6 an6Var, byte b) {
        this.a = b;
        this.b = an6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        an6 an6Var = this.b;
        switch (b) {
            case 0:
                bn6 bn6Var = an6Var.d;
                if (an6Var.b) {
                    boolean z = bn6Var.Q;
                    pa9 pa9Var = bn6Var.P;
                    qj1 qj1Var = bn6Var.n;
                    if (z && System.currentTimeMillis() - an6Var.a >= 10000) {
                        qj1Var.setAnimation(pa9Var);
                        pa9Var.J(0, false, false);
                        pa9Var.v0 = new zm6(an6Var, (byte) 1);
                        qj1Var.d();
                        an6Var.a = System.currentTimeMillis();
                    }
                    qj1Var.postDelayed(an6Var.c, 1000L);
                    return;
                }
                return;
            case 1:
                nm.h3(new zm6(an6Var, (byte) 2));
                return;
            default:
                bn6 bn6Var2 = an6Var.d;
                pa9 pa9Var2 = bn6Var2.O;
                pa9Var2.J(0, false, false);
                bn6Var2.n.setAnimation(pa9Var2);
                return;
        }
    }
}
