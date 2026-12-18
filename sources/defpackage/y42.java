package defpackage;

import android.content.Context;
import android.view.View;
public final class y42 extends vg6 {
    public final z42 r;

    public y42(z42 z42Var, Context context) {
        super(context);
        this.r = z42Var;
    }

    @Override
    public final int k(int i, View view) {
        return le9.g(7.0f, ((b52) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
