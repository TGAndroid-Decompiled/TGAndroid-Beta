package defpackage;

import android.content.Context;
public final class zy5 extends ub9 {
    public final dz5 f3;

    public zy5(dz5 dz5Var, Context context) {
        super(context, null);
        this.f3 = dz5Var;
    }

    @Override
    public final void requestLayout() {
        if (this.f3.p1) {
            return;
        }
        super.requestLayout();
    }
}
