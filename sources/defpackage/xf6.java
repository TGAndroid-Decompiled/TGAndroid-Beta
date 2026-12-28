package defpackage;

import android.view.View;
public final class xf6 extends qe3 {
    public final qd8 F;

    public xf6(qd8 qd8Var) {
        this.F = qd8Var;
    }

    @Override
    public final float A(View view) {
        return 0.5f;
    }

    @Override
    public final void M() {
        this.F.c.invalidate();
    }

    @Override
    public final void P(kg9 kg9Var) {
        this.F.c.invalidate();
    }
}
