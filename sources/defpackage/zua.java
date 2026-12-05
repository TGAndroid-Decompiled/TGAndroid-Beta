package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class zua extends h96 {
    public final lyc r;

    public zua(lyc lycVar, Context context) {
        super(context);
        this.r = lycVar;
    }

    @Override
    public final void g(View view, pe9 pe9Var) {
        wa waVar = this.r.a;
        if (waVar != null) {
            fe9 layoutManager = waVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, fe9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                pe9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
