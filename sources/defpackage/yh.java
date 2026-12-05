package defpackage;

import android.app.Activity;
import android.widget.FrameLayout;
public final class yh extends FrameLayout {
    public final ii2[] a;

    public yh(Activity activity, ii2[] ii2VarArr) {
        super(activity);
        this.a = ii2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ii2[] ii2VarArr = this.a;
        if (ii2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, pl.M(7.0f) + ii2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
