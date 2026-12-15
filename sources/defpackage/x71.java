package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class x71 extends j91 {
    public final byte I = 0;
    public final Object J;

    public x71(yh3 yh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = yh3Var;
    }

    public final void f(boolean z) {
        l81 l81Var = (l81) this.J;
        if (z) {
            on0 on0Var = l81Var.T;
            if (on0Var != null) {
                on0Var.a(true, true);
            }
            l81.c0(l81Var).f0();
            return;
        }
        l81.d0(l81Var).L();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((yh3) this.J).m1 - a.getCurrentActionBarHeight()) - bm.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public x71(l81 l81Var, Context context, l81 l81Var2, l45 l45Var, hua huaVar) {
        super(context, l81Var2, l45Var, huaVar);
        this.J = l81Var;
    }
}
