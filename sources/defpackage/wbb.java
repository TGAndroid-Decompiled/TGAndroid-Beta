package defpackage;

import android.content.Context;
import android.view.View;
public final class wbb extends ya8 {
    public final xbb V3;

    public wbb(xbb xbbVar, Context context, ohb ohbVar, wa8 wa8Var, d73 d73Var) {
        super(context, ohbVar, wa8Var, d73Var);
        this.V3 = xbbVar;
    }

    @Override
    public final boolean C0() {
        if (getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.V3.f.getCurrentItem()) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate() {
        if (sl5.c) {
            sl5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (sl5.c) {
            sl5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
