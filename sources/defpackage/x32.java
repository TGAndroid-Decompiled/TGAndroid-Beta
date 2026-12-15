package defpackage;

import android.content.Context;
import android.view.View;
public final class x32 extends pb6 {
    public final js0 r;

    public x32(js0 js0Var, Context context) {
        super(context);
        this.r = js0Var;
    }

    @Override
    public final int k(int i, View view) {
        return qs9.f(7.0f, ((z32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
