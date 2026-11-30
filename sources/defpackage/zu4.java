package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class zu4 extends View {
    public int a;
    public final cv4 b;

    public zu4(cv4 cv4Var, Context context) {
        super(context);
        this.b = cv4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        cv4 cv4Var = this.b;
        ar0 ar0Var = cv4Var.e;
        ArrayList arrayList = cv4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (cv4Var.f0 == cv4.m0) {
                i3 = arrayList.size();
            } else {
                List list = cv4Var.g0;
                if (list != null) {
                    int size2 = list.size() + (cv4Var.d0 ? 1 : 0);
                    if (cv4Var.e0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (hl.q.y - hl.M(62.0f)) - (((int) (((int) (size / ar0Var.J)) * cv4Var.P)) * ((int) Math.ceil(i3 / ar0Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
