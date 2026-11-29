package defpackage;
public final class yo2 implements Runnable {
    public final byte a;
    public final dp2 b;

    public yo2(dp2 dp2Var, byte b) {
        this.a = b;
        this.b = dp2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dp2 dp2Var = this.b;
        switch (b) {
            case 0:
                dp2Var.b0();
                return;
            default:
                op7 notificationCenter = dp2Var.getNotificationCenter();
                int i = ye7.t5;
                notificationCenter.k(2, 8192);
                return;
        }
    }
}
