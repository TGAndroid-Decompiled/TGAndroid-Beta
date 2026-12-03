package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class zh3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public a c;
    public mc9 d;
    public s1a e;
    public int f;
    public final ai3 h;

    public zh3(ai3 ai3Var, Context context) {
        super(context);
        this.h = ai3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        zh3 zh3Var;
        super.setTranslationX(f);
        ai3 ai3Var = this.h;
        zh3[] zh3VarArr = ai3Var.f;
        if (ai3Var.n && (zh3Var = zh3VarArr[0]) == this) {
            ai3Var.e.i(Math.abs(zh3Var.getTranslationX()) / zh3VarArr[0].getMeasuredWidth(), zh3VarArr[1].f);
        }
    }
}
