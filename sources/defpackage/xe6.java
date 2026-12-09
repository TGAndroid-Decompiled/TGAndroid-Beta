package defpackage;

import android.view.View;
public final class xe6 extends je3 {
    public final wc8 F;

    public xe6(wc8 wc8Var) {
        this.F = wc8Var;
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
    public final void P(ig9 ig9Var) {
        this.F.c.invalidate();
    }
}
