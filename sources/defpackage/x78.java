package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class x78 extends TwoStepVerificationActivity {
    public final k54 e0;

    public x78(k54 k54Var) {
        this.e0 = k54Var;
    }

    @Override
    public final void onFragmentDestroy() {
        k54 k54Var = this.e0;
        if ((((sk4) k54Var.c) != null || ((f65) k54Var.d) != null) && !k54Var.b) {
            k54Var.f();
        }
        super.onFragmentDestroy();
    }
}
