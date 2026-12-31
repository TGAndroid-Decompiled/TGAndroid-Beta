package defpackage;

import android.view.MenuItem;
public final class w57 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final x57 b;

    public w57(x57 x57Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = x57Var;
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
