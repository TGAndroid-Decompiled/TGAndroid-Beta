package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class xva extends qa6 {
    public final dzc r;

    public xva(dzc dzcVar, Context context) {
        super(context);
        this.r = dzcVar;
    }

    @Override
    public final void g(View view, uf9 uf9Var) {
        ya yaVar = this.r.a;
        if (yaVar != null) {
            kf9 layoutManager = yaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, kf9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                uf9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
