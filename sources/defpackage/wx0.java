package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class wx0 extends cq0 {
    public final ay0 s;

    public wx0(ay0 ay0Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.s = ay0Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && ul.Q1() && !ul.E && !ul.P1()) {
            Point point = ul.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
