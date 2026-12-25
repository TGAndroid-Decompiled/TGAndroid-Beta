package defpackage;

import android.content.Context;
public final class w86 extends un9 {
    public final a96 i3;

    public w86(a96 a96Var, Context context) {
        super(context, null);
        this.i3 = a96Var;
    }

    @Override
    public final void requestLayout() {
        if (this.i3.s1) {
            return;
        }
        super.requestLayout();
    }
}
