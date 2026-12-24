package defpackage;

import android.content.Context;
public final class x26 extends bi9 {
    public final b36 f3;

    public x26(b36 b36Var, Context context) {
        super(context, null);
        this.f3 = b36Var;
    }

    @Override
    public final void requestLayout() {
        if (this.f3.p1) {
            return;
        }
        super.requestLayout();
    }
}
