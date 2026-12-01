package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class xd8 extends FrameLayout {
    public qd8 a;
    public FrameLayout b;
    public a c;
    public qb9 d;
    public int e;
    public final yd8 f;

    public xd8(yd8 yd8Var, Context context) {
        super(context);
        this.f = yd8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        xd8 xd8Var;
        super.setTranslationX(f);
        yd8 yd8Var = this.f;
        xd8[] xd8VarArr = yd8Var.n;
        if (yd8Var.s && (xd8Var = xd8VarArr[0]) == this) {
            yd8Var.h.i(Math.abs(xd8Var.getTranslationX()) / xd8VarArr[0].getMeasuredWidth(), xd8VarArr[1].e);
        }
    }
}
