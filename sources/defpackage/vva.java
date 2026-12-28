package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class vva extends ub6 {
    public final xnf r;

    public vva(xnf xnfVar, Context context) {
        super(context);
        this.r = xnfVar;
    }

    @Override
    public final void g(View view, fg9 fg9Var) {
        xa xaVar = this.r.a;
        if (xaVar != null) {
            vf9 layoutManager = xaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, vf9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                fg9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
