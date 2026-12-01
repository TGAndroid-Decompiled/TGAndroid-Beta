package defpackage;

import android.view.WindowInsets;
public class w7d extends v7d {
    public lt5 n;

    public w7d(e8d e8dVar, WindowInsets windowInsets) {
        super(e8dVar, windowInsets);
        this.n = null;
    }

    @Override
    public e8d b() {
        return e8d.h(null, this.c.consumeStableInsets());
    }

    @Override
    public e8d c() {
        return e8d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override
    public final lt5 i() {
        lt5 lt5Var = this.n;
        if (lt5Var == null) {
            WindowInsets windowInsets = this.c;
            lt5 b = lt5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            this.n = b;
            return b;
        }
        return lt5Var;
    }

    @Override
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override
    public void s(lt5 lt5Var) {
        this.n = lt5Var;
    }
}
