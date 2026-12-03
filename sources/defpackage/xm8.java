package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
public final class xm8 extends en8 {
    public final zm8 G;

    public xm8(zm8 zm8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = zm8Var;
    }

    @Override
    public final void h(oz ozVar, ActionMode actionMode) {
        if (ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(16908321) != null) {
                bw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override
    public final void k(en8 en8Var) {
        this.G.d.p0(en8Var);
    }
}
