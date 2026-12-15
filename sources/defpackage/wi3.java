package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class wi3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public FrameLayout c;
    public dg9 d;
    public wc9 e;
    public int f;
    public final xi3 h;

    public wi3(xi3 xi3Var, Context context) {
        super(context);
        this.h = xi3Var;
    }

    @Override
    public final void setTranslationX(float f) {
        wi3 wi3Var;
        super.setTranslationX(f);
        xi3 xi3Var = this.h;
        wi3[] wi3VarArr = xi3Var.f;
        if (xi3Var.n && (wi3Var = wi3VarArr[0]) == this) {
            xi3Var.e.j(Math.abs(wi3Var.getTranslationX()) / wi3VarArr[0].getMeasuredWidth(), wi3VarArr[1].f);
        }
    }
}
