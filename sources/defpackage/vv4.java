package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class vv4 extends View {
    public int a;
    public final yv4 b;

    public vv4(yv4 yv4Var, Context context) {
        super(context);
        this.b = yv4Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        yv4 yv4Var = this.b;
        lr0 lr0Var = yv4Var.e;
        ArrayList arrayList = yv4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i5 = this.a;
        if (i5 == -1) {
            if (yv4Var.f0 == yv4.m0) {
                i3 = arrayList.size();
            } else {
                List list = yv4Var.g0;
                if (list != null) {
                    int size2 = list.size() + (yv4Var.d0 ? 1 : 0);
                    if (yv4Var.e0) {
                        i4 = arrayList.size();
                    } else {
                        i4 = 0;
                    }
                    i3 = i4 + size2;
                } else {
                    i3 = 0;
                }
            }
            setMeasuredDimension(size, Math.max(0, (gl.q.y - gl.M(62.0f)) - (((int) (((int) (size / lr0Var.J)) * yv4Var.P)) * ((int) Math.ceil(i3 / lr0Var.J)))));
            return;
        }
        setMeasuredDimension(size, i5);
    }
}
