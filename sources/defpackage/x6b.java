package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
public final class x6b extends yh6 {
    public final kxe r;

    public x6b(kxe kxeVar, Context context) {
        super(context);
        this.r = kxeVar;
    }

    @Override
    public final void g(View view, kp9 kp9Var) {
        za zaVar = this.r.a;
        if (zaVar != null) {
            ap9 layoutManager = zaVar.getLayoutManager();
            layoutManager.getClass();
            int[] iArr = {0, ap9.y(view) - layoutManager.E()};
            int i = iArr[0];
            int i2 = iArr[1];
            int m = m(Math.max(Math.abs(i), Math.abs(i2)));
            if (m > 0) {
                kp9Var.b(i, i2, m, this.j);
            }
        }
    }

    @Override
    public final float l(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
