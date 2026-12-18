package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class zj extends FrameLayout {
    public final gk2[] a;

    public zj(Context context, gk2[] gk2VarArr) {
        super(context);
        this.a = gk2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        gk2[] gk2VarArr = this.a;
        if (gk2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, cm.M(7.0f) + gk2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
