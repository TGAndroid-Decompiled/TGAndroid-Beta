package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
public final class xz4 extends je3 {
    public final ColorDrawable F;

    public xz4(g05 g05Var) {
        this.F = new ColorDrawable(g05Var.y1);
    }

    @Override
    public final boolean r(ig9 ig9Var, t89 t89Var, int i, int i2, int i3, int i4) {
        View view = ig9Var.a;
        if (view instanceof d05) {
            view.setBackground(this.F);
            view.setTranslationZ(Math.abs(i4 - i2) / bm.M(44.0f));
        }
        return super.r(ig9Var, t89Var, i, i2, i3, i4);
    }

    @Override
    public final void x(ig9 ig9Var) {
        ig9Var.a.setTranslationZ(0.0f);
        ig9Var.a.setBackground(null);
    }
}
