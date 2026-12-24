package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class yj8 extends FrameLayout {
    public rj8 a;
    public FrameLayout b;
    public a c;
    public bi9 d;
    public int e;
    public final zj8 f;

    public yj8(zj8 zj8Var, Context context) {
        super(context);
        this.f = zj8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        yj8 yj8Var;
        super.setTranslationX(f);
        zj8 zj8Var = this.f;
        yj8[] yj8VarArr = zj8Var.n;
        if (zj8Var.s && (yj8Var = yj8VarArr[0]) == this) {
            zj8Var.h.j(Math.abs(yj8Var.getTranslationX()) / yj8VarArr[0].getMeasuredWidth(), yj8VarArr[1].e);
        }
    }
}
