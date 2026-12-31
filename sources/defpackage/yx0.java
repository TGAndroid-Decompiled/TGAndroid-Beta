package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class yx0 extends nq0 {
    public final cy0 s;

    public yx0(cy0 cy0Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.s = cy0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && pm.S1() && !pm.E && !pm.R1()) {
            Point point = pm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
