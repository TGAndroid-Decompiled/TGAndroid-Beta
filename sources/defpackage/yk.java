package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class yk extends FrameLayout {
    public final al2[] a;

    public yk(Context context, al2[] al2VarArr) {
        super(context);
        this.a = al2VarArr;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        al2[] al2VarArr = this.a;
        if (al2VarArr[0] != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, an.M(7.0f) + al2VarArr[0].getMeasuredHeight() + measuredHeight);
        }
    }
}
