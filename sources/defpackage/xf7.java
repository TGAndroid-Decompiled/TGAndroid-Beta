package defpackage;

import android.view.MenuItem;
public final class xf7 implements MenuItem.OnActionExpandListener {
    public final MenuItem.OnActionExpandListener a;
    public final yf7 b;

    public xf7(yf7 yf7Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = yf7Var;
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
