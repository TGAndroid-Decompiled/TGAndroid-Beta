package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class y72 extends pm8 {
    public final c30 G;

    public y72(c30 c30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = c30Var;
    }

    @Override
    public final void h(bz bzVar, ActionMode actionMode) {
        if (bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                ov1.E6(menu, ((ov1) ((b82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        q53 q53Var = b82.E1;
        ((b82) this.G.e).p0(this, z);
    }

    @Override
    public final void k(pm8 pm8Var) {
        q53 q53Var = b82.E1;
        ((b82) this.G.e).q0(pm8Var);
    }

    @Override
    public final void l(bz bzVar) {
        ((b82) this.G.e).d.A0(bzVar, true);
    }
}
