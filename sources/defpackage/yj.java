package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class yj extends FrameLayout {
    public final dj2[] a;

    public yj(Context context, dj2[] dj2VarArr) {
        super(context);
        this.a = dj2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        dj2[] dj2VarArr = this.a;
        if (dj2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, bm.M(7.0f) + dj2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
