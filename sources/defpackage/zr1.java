package defpackage;
public final class zr1 implements Runnable {
    public final byte a;
    public final as1 b;

    public zr1(as1 as1Var, byte b) {
        this.a = b;
        this.b = as1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        as1 as1Var = this.b;
        switch (b) {
            case 0:
                as1Var.W = null;
                zv1 zv1Var = as1Var.X;
                if (zv1Var.la != -1) {
                    zv1Var.getNotificationCenter().j(zv1Var.la);
                    zv1Var.la = -1;
                }
                if (l21.a) {
                    zf4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                as1Var.W = null;
                zv1 zv1Var2 = as1Var.X;
                if (zv1Var2.la != -1) {
                    zv1Var2.getNotificationCenter().j(zv1Var2.la);
                    zv1Var2.la = -1;
                }
                if (l21.a) {
                    zf4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
