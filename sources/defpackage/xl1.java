package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class xl1 implements Runnable {
    public final byte a;
    public final pm1 b;
    public final llb c;
    public final TwoStepVerificationActivity d;

    public xl1(pm1 pm1Var, llb llbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = pm1Var;
        this.c = llbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        llb llbVar = this.c;
        pm1 pm1Var = this.b;
        switch (b) {
            case 0:
                pm1Var.D0.setLoading(false);
                llbVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                pm1Var.J0.setLoading(false);
                llbVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                pm1Var.J0.setLoading(false);
                llbVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
