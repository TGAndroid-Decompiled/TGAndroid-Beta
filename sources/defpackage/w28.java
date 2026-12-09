package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class w28 extends mf9 {
    public final Context c;
    public final y28 d;

    public w28(y28 y28Var, Context context) {
        this.d = y28Var;
        this.c = context;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        float f;
        x28 x28Var = (x28) ig9Var.a;
        ViewGroup.LayoutParams layoutParams = x28Var.getLayoutParams();
        y28 y28Var = this.d;
        layoutParams.height = ((y28Var.getHeight() - y28Var.getPaddingTop()) - y28Var.getPaddingBottom()) / 2;
        ue8 ue8Var = y28Var.j3;
        if (ue8Var != null) {
            x28Var.a = ue8Var.b(i);
            x28Var.invalidate();
            if (y28Var.i3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            x28Var.b = f;
            x28Var.invalidate();
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        return new ig9(new x28(this.d, this.c));
    }
}
