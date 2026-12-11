package defpackage;

import android.content.Context;
import android.view.View;
public final class za6 extends rd0 {
    public final m91 e;

    public za6(m91 m91Var, Context context) {
        super(context, false);
        this.e = m91Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int j;
        int min = Math.min(3, ((bb6) this.e.d).x);
        if (min == 0) {
            j = 0;
        } else {
            j = kq1.j(min, 1, 20, 32);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(j), 1073741824), i2);
    }
}
