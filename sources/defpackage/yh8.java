package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class yh8 extends TwoStepVerificationActivity {
    public final x94 g0;

    public yh8(x94 x94Var) {
        this.g0 = x94Var;
    }

    @Override
    public final void onFragmentDestroy() {
        x94 x94Var = this.g0;
        if ((((lb5) x94Var.d) != null || ((ud5) x94Var.e) != null) && !x94Var.c) {
            x94Var.f();
        }
        super.onFragmentDestroy();
    }
}
