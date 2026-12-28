package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class zh8 extends FrameLayout {
    public sh8 a;
    public FrameLayout b;
    public a c;
    public kf9 d;
    public int e;
    public final ai8 f;

    public zh8(ai8 ai8Var, Context context) {
        super(context);
        this.f = ai8Var;
    }

    @Override
    public final void setTranslationX(float f) {
        zh8 zh8Var;
        super.setTranslationX(f);
        ai8 ai8Var = this.f;
        zh8[] zh8VarArr = ai8Var.n;
        if (ai8Var.s && (zh8Var = zh8VarArr[0]) == this) {
            ai8Var.h.j(Math.abs(zh8Var.getTranslationX()) / zh8VarArr[0].getMeasuredWidth(), zh8VarArr[1].e);
        }
    }
}
