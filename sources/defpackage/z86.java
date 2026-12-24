package defpackage;

import android.content.Context;
public final class z86 extends uo9 {
    public final d96 i3;

    public z86(d96 d96Var, Context context) {
        super(context, null);
        this.i3 = d96Var;
    }

    @Override
    public final void requestLayout() {
        if (this.i3.s1) {
            return;
        }
        super.requestLayout();
    }
}
