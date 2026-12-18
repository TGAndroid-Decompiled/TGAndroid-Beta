package defpackage;
public final class ys1 implements Runnable {
    public final byte a;
    public final zs1 b;

    public ys1(zs1 zs1Var, byte b) {
        this.a = b;
        this.b = zs1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zs1 zs1Var = this.b;
        switch (b) {
            case 0:
                zs1Var.W = null;
                zw1 zw1Var = zs1Var.X;
                if (zw1Var.na != -1) {
                    zw1Var.getNotificationCenter().j(zw1Var.na);
                    zw1Var.na = -1;
                }
                if (g31.a) {
                    pj4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                zs1Var.W = null;
                zw1 zw1Var2 = zs1Var.X;
                if (zw1Var2.na != -1) {
                    zw1Var2.getNotificationCenter().j(zw1Var2.na);
                    zw1Var2.na = -1;
                }
                if (g31.a) {
                    pj4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
