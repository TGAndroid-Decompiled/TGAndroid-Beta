package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class wr8 extends ds8 {
    public final yr8 J;

    public wr8(yr8 yr8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = yr8Var;
    }

    @Override
    public final void h(p00 p00Var, ActionMode actionMode) {
        if (p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                yv1.M6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override
    public final void k(ds8 ds8Var) {
        this.J.d.x0(ds8Var);
    }
}
