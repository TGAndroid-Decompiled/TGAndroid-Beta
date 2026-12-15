package defpackage;

import android.view.View;
public final class xf6 extends ve3 {
    public final vd8 F;

    public xf6(vd8 vd8Var) {
        this.F = vd8Var;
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
    public final void P(hh9 hh9Var) {
        this.F.c.invalidate();
    }
}
