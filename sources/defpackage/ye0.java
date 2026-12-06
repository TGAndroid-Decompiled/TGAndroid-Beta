package defpackage;

import android.view.ViewGroup;
public final class ye0 extends d1e {
    public final ViewGroup a;
    public final bf0 b;

    public ye0(bf0 bf0Var, ViewGroup viewGroup) {
        this.b = bf0Var;
        this.a = viewGroup;
    }

    @Override
    public final void a() {
        this.a.invalidate();
    }
}
