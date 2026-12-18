package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class yk1 implements Runnable {
    public final byte a;
    public final rl1 b;
    public final njb c;
    public final TwoStepVerificationActivity d;

    public yk1(rl1 rl1Var, njb njbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = rl1Var;
        this.c = njbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        njb njbVar = this.c;
        rl1 rl1Var = this.b;
        switch (b) {
            case 0:
                rl1Var.D0.setLoading(false);
                njbVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                rl1Var.J0.setLoading(false);
                njbVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                rl1Var.J0.setLoading(false);
                njbVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
