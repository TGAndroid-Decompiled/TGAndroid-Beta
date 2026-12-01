package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class x61 extends i81 {
    public final byte I = 1;
    public final Object J;

    public x61(ig3 ig3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = ig3Var;
    }

    public final void f(boolean z) {
        l71 l71Var = (l71) this.J;
        if (z) {
            qm0 qm0Var = l71Var.T;
            if (qm0Var != null) {
                qm0Var.a(true, true);
            }
            l71.b0(l71Var).g0();
            return;
        }
        l71.c0(l71Var).M();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((ig3) this.J).m1 - a.getCurrentActionBarHeight()) - gl.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public x61(l71 l71Var, Context context, l71 l71Var2, j15 j15Var, xpa xpaVar) {
        super(context, l71Var2, j15Var, xpaVar);
        this.J = l71Var;
    }
}
