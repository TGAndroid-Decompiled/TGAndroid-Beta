package defpackage;

import org.telegram.ui.LaunchActivity;
public final class x76 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final long c;
    public final bxb d;

    public x76(yv1 yv1Var, long j, bxb bxbVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = j;
        this.d = bxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bxb bxbVar = this.d;
        long j = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                v41.b0(yv1Var).I(2131624237, fj6.M0(2131744414, null), nm.X2(fj6.G((int) j, "StarsSubscriptionCompletedText", bxbVar.title))).k(true);
                return;
            default:
                v41.b0(yv1Var).I(2131624237, fj6.M0(2131744414, null), nm.X2(fj6.G((int) j, "StarsSubscriptionCompletedText", bxbVar.title))).k(true);
                return;
        }
    }
}
