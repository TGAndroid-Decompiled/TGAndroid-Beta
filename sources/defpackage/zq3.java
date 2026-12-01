package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class zq3 extends wg0 {
    public er3 d;

    @Override
    public final bc9 a() {
        er3 er3Var = new er3(bgc.t0, this.a);
        this.d = er3Var;
        er3Var.r = this;
        return er3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        er3 er3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = er3Var.f;
        gr3 gr3Var = new gr3(context, er3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            gr3Var.a((fr3) arrayList.get(i4));
            gr3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, Integer.MIN_VALUE));
            ((fr3) arrayList.get(i4)).e = i3;
            i3 += gr3Var.getMeasuredHeight();
        }
        er3Var.n = i3;
    }
}
