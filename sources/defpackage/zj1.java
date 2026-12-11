package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class zj1 implements Runnable {
    public final byte a;
    public final sk1 b;
    public final cab c;
    public final TwoStepVerificationActivity d;

    public zj1(sk1 sk1Var, cab cabVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = sk1Var;
        this.c = cabVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        cab cabVar = this.c;
        sk1 sk1Var = this.b;
        switch (b) {
            case 0:
                sk1Var.A0.setLoading(false);
                cabVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                sk1Var.G0.setLoading(false);
                cabVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                sk1Var.G0.setLoading(false);
                cabVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
