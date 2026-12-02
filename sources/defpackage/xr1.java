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
                bw1 bw1Var = yr1Var.X;
                if (bw1Var.ga != -1) {
                    bw1Var.getNotificationCenter().j(bw1Var.ga);
                    bw1Var.ga = -1;
                }
                if (d21.a) {
                    ve4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                yr1Var.W = null;
                bw1 bw1Var2 = yr1Var.X;
                if (bw1Var2.ga != -1) {
                    bw1Var2.getNotificationCenter().j(bw1Var2.ga);
                    bw1Var2.ga = -1;
                }
                if (d21.a) {
                    ve4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
