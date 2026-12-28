package defpackage;

import android.view.WindowInsets;
public class yzf extends xzf {
    public dx5 n;

    public yzf(g0g g0gVar, WindowInsets windowInsets) {
        super(g0gVar, windowInsets);
        this.n = null;
    }

    @Override
    public g0g b() {
        return g0g.h(null, this.c.consumeStableInsets());
    }

    @Override
    public g0g c() {
        return g0g.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final dx5 i() {
        dx5 dx5Var = this.n;
        if (dx5Var == null) {
            WindowInsets windowInsets = this.c;
            dx5 b = dx5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return dx5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(dx5 dx5Var) {
        this.n = dx5Var;
    }
}
