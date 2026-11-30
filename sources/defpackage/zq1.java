package defpackage;
public final class zq1 implements Runnable {
    public final byte a;
    public final ar1 b;

    public zq1(ar1 ar1Var, byte b) {
        this.a = b;
        this.b = ar1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ar1 ar1Var = this.b;
        switch (b) {
            case 0:
                ar1Var.W = null;
                cv1 cv1Var = ar1Var.X;
                if (cv1Var.ga != -1) {
                    cv1Var.getNotificationCenter().j(cv1Var.ga);
                    cv1Var.ga = -1;
                }
                if (g11.a) {
                    ed4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                ar1Var.W = null;
                cv1 cv1Var2 = ar1Var.X;
                if (cv1Var2.ga != -1) {
                    cv1Var2.getNotificationCenter().j(cv1Var2.ga);
                    cv1Var2.ga = -1;
                }
                if (g11.a) {
                    ed4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
