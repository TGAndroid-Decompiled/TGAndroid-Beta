package defpackage;
public final class yr1 implements Runnable {
    public final byte a;
    public final zr1 b;

    public yr1(zr1 zr1Var, byte b) {
        this.a = b;
        this.b = zr1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zr1 zr1Var = this.b;
        switch (b) {
            case 0:
                zr1Var.W = null;
                cw1 cw1Var = zr1Var.X;
                if (cw1Var.ga != -1) {
                    cw1Var.getNotificationCenter().j(cw1Var.ga);
                    cw1Var.ga = -1;
                }
                if (e21.a) {
                    ve4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                zr1Var.W = null;
                cw1 cw1Var2 = zr1Var.X;
                if (cw1Var2.ga != -1) {
                    cw1Var2.getNotificationCenter().j(cw1Var2.ga);
                    cw1Var2.ga = -1;
                }
                if (e21.a) {
                    ve4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
