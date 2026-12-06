package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class xj1 implements Runnable {
    public final byte a;
    public final pk1 b;
    public final l9b c;
    public final TwoStepVerificationActivity d;

    public xj1(pk1 pk1Var, l9b l9bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = pk1Var;
        this.c = l9bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        l9b l9bVar = this.c;
        pk1 pk1Var = this.b;
        switch (b) {
            case 0:
                pk1Var.A0.setLoading(false);
                l9bVar.presentFragment(twoStepVerificationActivity);
                return;
            case 1:
                pk1Var.G0.setLoading(false);
                l9bVar.presentFragment(twoStepVerificationActivity);
                return;
            default:
                pk1Var.G0.setLoading(false);
                l9bVar.presentFragment(twoStepVerificationActivity);
                return;
        }
    }
}
