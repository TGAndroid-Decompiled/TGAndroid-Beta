package defpackage;

import android.content.Context;
import android.view.View;
public final class x32 extends m96 {
    public final ds0 r;

    public x32(ds0 ds0Var, Context context) {
        super(context);
        this.r = ds0Var;
    }

    @Override
    public final int k(int i, View view) {
        return to9.f(7.0f, ((z32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
