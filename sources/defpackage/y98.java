package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class y98 extends TwoStepVerificationActivity {
    public final d64 d0;

    public y98(d64 d64Var) {
        this.d0 = d64Var;
    }

    @Override
    public final void onFragmentDestroy() {
        d64 d64Var = this.d0;
        if ((((ll4) d64Var.c) != null || ((c85) d64Var.d) != null) && !d64Var.b) {
            d64Var.f();
        }
        super.onFragmentDestroy();
    }
}
