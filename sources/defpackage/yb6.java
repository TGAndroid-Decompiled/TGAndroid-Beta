package defpackage;

import android.content.Context;
import android.view.View;
public final class yb6 extends sd0 {
    public final p91 e;

    public yb6(p91 p91Var, Context context) {
        super(context, false);
        this.e = p91Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int l;
        int min = Math.min(3, ((ac6) this.e.d).x);
        if (min == 0) {
            l = 0;
        } else {
            l = ds1.l(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(l), 1073741824), i2);
    }
}
