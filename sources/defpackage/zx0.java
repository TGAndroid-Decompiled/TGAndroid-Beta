package defpackage;

import android.graphics.Point;
import android.view.View;
import org.telegram.ui.ActionBar.a;
public final class zx0 extends a {
    @Override
    public final void onMeasure(int i, int i2) {
        if (pm.S1() && !pm.E && !pm.R1()) {
            Point point = pm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
