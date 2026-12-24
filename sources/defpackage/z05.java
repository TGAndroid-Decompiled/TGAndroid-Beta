package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class z05 extends qe3 {
    public final ColorDrawable F;
    public final i15 G;

    public z05(i15 i15Var) {
        this.G = i15Var;
        this.F = new ColorDrawable(i15Var.z1);
    }

    @Override
    public final void m() {
        this.G.m1 = false;
        super.m();
    }

    @Override
    public final boolean r(cj9 cj9Var, mb9 mb9Var, int i, int i2, int i3, int i4) {
        if (this.G.m1) {
            v(cj9Var);
            return false;
        }
        View view = cj9Var.a;
        if (view instanceof f15) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / bm.M(44.0f));
        }
        return super.r(cj9Var, mb9Var, i, i2, i3, i4);
    }

    @Override
    public final void x(cj9 cj9Var) {
        cj9Var.a.setTranslationZ(0.0f);
        cj9Var.a.setBackground(null);
    }
}
