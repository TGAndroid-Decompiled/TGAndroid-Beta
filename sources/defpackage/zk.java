package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class zk extends FrameLayout {
    public final jl2[] a;

    public zk(Context context, jl2[] jl2VarArr) {
        super(context);
        this.a = jl2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jl2[] jl2VarArr = this.a;
        if (jl2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, cn.M(7.0f) + jl2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
