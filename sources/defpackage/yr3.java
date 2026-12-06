package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class yr3 extends oh0 {
    public ds3 d;

    @Override
    public final ie9 a() {
        ds3 ds3Var = new ds3(uic.t0, this.a);
        this.d = ds3Var;
        ds3Var.r = this;
        return ds3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ds3 ds3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = ds3Var.f;
        fs3 fs3Var = new fs3(context, ds3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            fs3Var.a((es3) arrayList.get(i4));
            fs3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((es3) arrayList.get(i4)).e = i3;
            i3 += fs3Var.getMeasuredHeight();
        }
        ds3Var.n = i3;
    }
}
