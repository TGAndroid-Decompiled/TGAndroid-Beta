package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class zy4 extends View {
    public int a;
    public final cz4 b;

    public zy4(cz4 cz4Var, Context context) {
        super(context);
        this.b = cz4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        cz4 cz4Var = this.b;
        r32 r32Var = cz4Var.e;
        ArrayList arrayList = cz4Var.f0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (cz4Var.i0 == cz4.p0) {
                i3 = arrayList.size();
            } else {
                List list = cz4Var.j0;
                if (list != null) {
                    int size2 = list.size() + (cz4Var.g0 ? 1 : 0);
                    if (cz4Var.h0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (nm.q.y - nm.M(62.0f)) - (((int) (((int) (size / r32Var.J)) * cz4Var.S)) * ((int) Math.ceil(i3 / r32Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
