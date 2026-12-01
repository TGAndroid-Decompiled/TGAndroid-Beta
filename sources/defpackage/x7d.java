package defpackage;

import android.view.WindowInsets;
public class x7d extends w7d {
    public kt5 n;

    public x7d(f8d f8dVar, WindowInsets windowInsets) {
        super(f8dVar, windowInsets);
        this.n = null;
    }

    @Override
    public f8d b() {
        return f8d.h(null, this.c.consumeStableInsets());
    }

    @Override
    public f8d c() {
        return f8d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final kt5 i() {
        kt5 kt5Var = this.n;
        if (kt5Var == null) {
            WindowInsets windowInsets = this.c;
            kt5 b = kt5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return kt5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(kt5 kt5Var) {
        this.n = kt5Var;
    }
}
