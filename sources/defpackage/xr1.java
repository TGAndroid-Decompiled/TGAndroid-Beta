package defpackage;
public final class xr1 implements Runnable {
    public final byte a;
    public final yr1 b;

    public xr1(yr1 yr1Var, byte b) {
        this.a = b;
        this.b = yr1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yr1 yr1Var = this.b;
        switch (b) {
            case 0:
                yr1Var.W = null;
                zv1 zv1Var = yr1Var.X;
                if (zv1Var.fa != -1) {
                    zv1Var.getNotificationCenter().j(zv1Var.fa);
                    zv1Var.fa = -1;
                }
                if (f21.a) {
                    fd4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                yr1Var.W = null;
                zv1 zv1Var2 = yr1Var.X;
                if (zv1Var2.fa != -1) {
                    zv1Var2.getNotificationCenter().j(zv1Var2.fa);
                    zv1Var2.fa = -1;
                }
                if (f21.a) {
                    fd4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
