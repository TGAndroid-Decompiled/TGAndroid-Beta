package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class ym8 extends fn8 {
    public final an8 G;

    public ym8(an8 an8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = an8Var;
    }

    @Override
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                cw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(fn8 fn8Var) {
        this.G.d.p0(fn8Var);
    }
}
