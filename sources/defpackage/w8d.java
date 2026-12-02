package defpackage;

import android.view.WindowInsets;
public class w8d extends v8d {
    public fu5 n;

    public w8d(e9d e9dVar, WindowInsets windowInsets) {
        super(e9dVar, windowInsets);
        this.n = null;
    }

    @Override
    public e9d b() {
        return e9d.h(null, this.c.consumeStableInsets());
    }

    @Override
    public e9d c() {
        return e9d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final fu5 i() {
        fu5 fu5Var = this.n;
        if (fu5Var == null) {
            WindowInsets windowInsets = this.c;
            fu5 b = fu5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return fu5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(fu5 fu5Var) {
        this.n = fu5Var;
    }
}
