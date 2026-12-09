package defpackage;

import android.content.Context;
import android.view.View;
public final class xa7 extends erc {
    public final Context a;
    public final rb7 b;

    public xa7(rb7 rb7Var, Context context) {
        this.b = rb7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new lb7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((ob7) this.b.e.a.get(i)).a;
    }
}
