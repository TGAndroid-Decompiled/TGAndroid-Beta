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
                if (cv1Var.fa != -1) {
                    cv1Var.getNotificationCenter().j(cv1Var.fa);
                    cv1Var.fa = -1;
                }
                if (g11.a) {
                    yc4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
            default:
                ar1Var.W = null;
                cv1 cv1Var2 = ar1Var.X;
                if (cv1Var2.fa != -1) {
                    cv1Var2.getNotificationCenter().j(cv1Var2.fa);
                    cv1Var2.fa = -1;
                }
                if (g11.a) {
                    yc4.b("chatItemAnimator enable notifications");
                    return;
                }
                return;
        }
    }
}
