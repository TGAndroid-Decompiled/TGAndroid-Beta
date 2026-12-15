package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class xx4 extends View {
    public int a;
    public final ay4 b;

    public xx4(ay4 ay4Var, Context context) {
        super(context);
        this.b = ay4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ay4 ay4Var = this.b;
        js0 js0Var = ay4Var.e;
        ArrayList arrayList = ay4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (ay4Var.f0 == ay4.m0) {
                i3 = arrayList.size();
            } else {
                List list = ay4Var.g0;
                if (list != null) {
                    int size2 = list.size() + (ay4Var.d0 ? 1 : 0);
                    if (ay4Var.e0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (bm.q.y - bm.M(62.0f)) - (((int) (((int) (size / js0Var.J)) * ay4Var.P)) * ((int) Math.ceil(i3 / js0Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
