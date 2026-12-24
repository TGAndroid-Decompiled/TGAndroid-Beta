package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class xx0 extends gq0 {
    public final by0 s;

    public xx0(by0 by0Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.s = by0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && bm.S1() && !bm.E && !bm.R1()) {
            Point point = bm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
