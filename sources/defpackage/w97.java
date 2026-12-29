package defpackage;

import android.view.MenuItem;
public final class w97 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final x97 b;

    public w97(x97 x97Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = x97Var;
        this.a = onActionExpandListener;
    }

    @Override
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.a.onMenuItemActionCollapse(this.b.f(menuItem));
    }

    @Override
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.a.onMenuItemActionExpand(this.b.f(menuItem));
    }
}
