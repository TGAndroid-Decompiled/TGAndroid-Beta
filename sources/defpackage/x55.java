package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class x55 extends rh3 {
    public final ColorDrawable F;

    public x55(g65 g65Var) {
        this.F = new ColorDrawable(g65Var.B1);
    }

    @Override
    public final boolean r(vo9 vo9Var, gh9 gh9Var, int i, int i2, int i3, int i4) {
        View view = vo9Var.a;
        if (view instanceof d65) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / cn.M(44.0f));
        }
        return super.r(vo9Var, gh9Var, i, i2, i3, i4);
    }

    @Override
    public final void x(vo9 vo9Var) {
        vo9Var.a.setTranslationZ(0.0f);
        vo9Var.a.setBackground(null);
    }
}
