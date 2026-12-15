package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class x98 extends TwoStepVerificationActivity {
    public final c64 d0;

    public x98(c64 c64Var) {
        this.d0 = c64Var;
    }

    @Override
    public final void onFragmentDestroy() {
        c64 c64Var = this.d0;
        if ((((kl4) c64Var.c) != null || ((b85) c64Var.d) != null) && !c64Var.b) {
            c64Var.f();
        }
        super.onFragmentDestroy();
    }
}
