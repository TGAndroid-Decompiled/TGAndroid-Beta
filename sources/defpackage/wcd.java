package defpackage;

import android.view.WindowInsets;
public class wcd extends vcd {
    public sw5 n;

    public wcd(edd eddVar, WindowInsets windowInsets) {
        super(eddVar, windowInsets);
        this.n = null;
    }

    @Override
    public edd b() {
        return edd.h(null, this.c.consumeStableInsets());
    }

    @Override
    public edd c() {
        return edd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final sw5 i() {
        sw5 sw5Var = this.n;
        if (sw5Var == null) {
            WindowInsets windowInsets = this.c;
            sw5 b = sw5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return sw5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(sw5 sw5Var) {
        this.n = sw5Var;
    }
}
