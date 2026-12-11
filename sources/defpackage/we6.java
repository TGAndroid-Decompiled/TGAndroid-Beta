package defpackage;

import android.view.View;
public final class we6 extends he3 {
    public final nc8 F;

    public we6(nc8 nc8Var) {
        this.F = nc8Var;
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
    public final void P(zf9 zf9Var) {
        this.F.c.invalidate();
    }
}
