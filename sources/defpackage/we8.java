package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class we8 extends FrameLayout {
    public pe8 a;
    public FrameLayout b;
    public a c;
    public rb9 d;
    public int e;
    public final xe8 f;

    public we8(xe8 xe8Var, Context context) {
        super(context);
        this.f = xe8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        we8 we8Var;
        super.setTranslationX(f);
        xe8 xe8Var = this.f;
        we8[] we8VarArr = xe8Var.n;
        if (xe8Var.s && (we8Var = we8VarArr[0]) == this) {
            xe8Var.h.j(Math.abs(we8Var.getTranslationX()) / we8VarArr[0].getMeasuredWidth(), we8VarArr[1].e);
        }
    }
}
