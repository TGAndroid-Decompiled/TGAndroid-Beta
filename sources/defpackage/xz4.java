package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class xz4 extends he3 {
    public final ColorDrawable F;
    public final g05 G;

    public xz4(g05 g05Var) {
        this.G = g05Var;
        this.F = new ColorDrawable(g05Var.z1);
    }

    @Override
    public final void m() {
        this.G.m1 = false;
        super.m();
    }

    @Override
    public final boolean r(zf9 zf9Var, k89 k89Var, int i, int i2, int i3, int i4) {
        if (this.G.m1) {
            v(zf9Var);
            return false;
        }
        View view = zf9Var.a;
        if (view instanceof d05) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / am.M(44.0f));
        }
        return super.r(zf9Var, k89Var, i, i2, i3, i4);
    }

    @Override
    public final void x(zf9 zf9Var) {
        zf9Var.a.setTranslationZ(0.0f);
        zf9Var.a.setBackground(null);
    }
}
