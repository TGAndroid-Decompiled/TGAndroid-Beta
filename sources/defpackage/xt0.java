package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class xt0 implements Runnable {
    public final byte a;
    public final ju0 b;
    public final TwoStepVerificationActivity c;

    public xt0(ju0 ju0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = ju0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        ju0 ju0Var = this.b;
        switch (b) {
            case 0:
                ju0Var.i0.setLoading(false);
                ju0Var.presentFragment(twoStepVerificationActivity);
                return;
            default:
                ju0Var.b0.setLoading(false);
                ju0Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
