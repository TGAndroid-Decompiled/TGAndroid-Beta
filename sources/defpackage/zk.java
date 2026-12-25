package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class zk extends FrameLayout {
    public final hl2[] a;

    public zk(Context context, hl2[] hl2VarArr) {
        super(context);
        this.a = hl2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        hl2[] hl2VarArr = this.a;
        if (hl2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, cn.M(7.0f) + hl2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
