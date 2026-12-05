package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class zf8 extends FrameLayout {
    public sf8 a;
    public FrameLayout b;
    public a c;
    public td9 d;
    public int e;
    public final ag8 f;

    public zf8(ag8 ag8Var, Context context) {
        super(context);
        this.f = ag8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        zf8 zf8Var;
        super.setTranslationX(f);
        ag8 ag8Var = this.f;
        zf8[] zf8VarArr = ag8Var.n;
        if (ag8Var.s && (zf8Var = zf8VarArr[0]) == this) {
            ag8Var.h.i(Math.abs(zf8Var.getTranslationX()) / zf8VarArr[0].getMeasuredWidth(), zf8VarArr[1].e);
        }
    }
}
