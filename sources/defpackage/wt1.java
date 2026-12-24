package defpackage;
public final class wt1 implements Runnable {
    public final byte a;
    public final xt1 b;

    public wt1(xt1 xt1Var, byte b) {
        this.a = b;
        this.b = xt1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xt1 xt1Var = this.b;
        switch (b) {
            case 0:
                xt1Var.W = null;
                yx1 yx1Var = xt1Var.X;
                if (yx1Var.pa != -1) {
                    yx1Var.getNotificationCenter().j(yx1Var.pa);
                    yx1Var.pa = -1;
                }
                if (g41.a) {
                    tk4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                xt1Var.W = null;
                yx1 yx1Var2 = xt1Var.X;
                if (yx1Var2.pa != -1) {
                    yx1Var2.getNotificationCenter().j(yx1Var2.pa);
                    yx1Var2.pa = -1;
                }
                if (g41.a) {
                    tk4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
