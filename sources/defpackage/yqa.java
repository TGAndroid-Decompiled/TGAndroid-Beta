package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class yqa extends m86 {
    public final rzf r;

    public yqa(rzf rzfVar, Context context) {
        super(context);
        this.r = rzfVar;
    }

    @Override
    public final void g(View view, mc9 mc9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            cc9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, cc9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                mc9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
