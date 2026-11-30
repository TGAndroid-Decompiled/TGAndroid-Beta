package defpackage;

import android.graphics.Point;
import android.view.View;
public final class vw0 extends i22 {
    @Override
    public final void onMeasure(int i, int i2) {
        if (hl.P1() && !hl.E && !hl.O1()) {
            Point point = hl.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
