package defpackage;

import android.content.Context;
import android.view.ViewGroup;
public final class wa8 extends zn9 {
    public final Context c;
    public final ya8 d;

    public wa8(ya8 ya8Var, Context context) {
        this.d = ya8Var;
        this.c = context;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        float f;
        xa8 xa8Var = (xa8) vo9Var.a;
        ViewGroup.LayoutParams layoutParams = xa8Var.getLayoutParams();
        ya8 ya8Var = this.d;
        layoutParams.height = ((ya8Var.getHeight() - ya8Var.getPaddingTop()) - ya8Var.getPaddingBottom()) / 2;
        vm8 vm8Var = ya8Var.l3;
        if (vm8Var != null) {
            xa8Var.a = vm8Var.b(i);
            xa8Var.invalidate();
            if (ya8Var.k3 == i) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            xa8Var.b = f;
            xa8Var.invalidate();
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new vo9(new xa8(this.d, this.c));
    }
}
