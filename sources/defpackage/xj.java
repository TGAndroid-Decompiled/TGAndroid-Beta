package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class xj extends FrameLayout {
    public final ri2[] a;

    public xj(Context context, ri2[] ri2VarArr) {
        super(context);
        this.a = ri2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ri2[] ri2VarArr = this.a;
        if (ri2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, am.M(7.0f) + ri2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
