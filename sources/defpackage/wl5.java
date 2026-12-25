package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.ui.LaunchActivity;
public abstract class wl5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;

    public wl5(LaunchActivity launchActivity) {
        super(launchActivity);
        this.c = new LinkedHashMap(16);
    }

    public final void a(i8d i8dVar) {
        addView(i8dVar);
        this.c.put(i8dVar, new vl5(i8dVar, new w85(this, (byte) 13)));
    }

    public final void b(boolean z, boolean z2) {
        boolean z3;
        int min;
        int i;
        boolean z4;
        gg4 gg4Var;
        int measuredWidth;
        int i2;
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth2 > measuredHeight) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (measuredWidth2 > 0 && measuredHeight > 0) {
            LinkedHashMap linkedHashMap = this.c;
            int i3 = 0;
            for (vl5 vl5Var : linkedHashMap.values()) {
                if (vl5Var.h) {
                    i3++;
                }
            }
            if (i3 == 0) {
                i3 = 1;
            }
            if (!z3) {
                int min2 = Math.min(cn.M(50.0f) + Math.max((int) ((measuredWidth2 - (cn.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
                min = cn.M(76.0f);
                i = (measuredWidth2 - (i3 * min2)) / 2;
                measuredWidth2 = min2;
            } else {
                min = Math.min(cn.M(50.0f) + Math.max((int) ((measuredHeight - (cn.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
                i = (measuredHeight - (i3 * min)) / 2;
            }
            int i4 = 0;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                vl5 vl5Var2 = (vl5) entry.getValue();
                boolean z5 = vl5Var2.h;
                i8d i8dVar = vl5Var2.e;
                gg4 gg4Var2 = vl5Var2.b;
                ep0 ep0Var = vl5Var2.c;
                gg4 gg4Var3 = vl5Var2.a;
                if (z5) {
                    if (!z3) {
                        measuredWidth = ((measuredWidth2 - i8dVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                        i2 = getMeasuredHeight() - cn.M(76.0f);
                    } else {
                        measuredWidth = ((measuredWidth2 - i8dVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                        i2 = (min * i4) + i;
                    }
                    if (!z2 && ((z || gg4Var3.h) && ep0Var.f)) {
                        gg4Var3.a(measuredWidth);
                    } else {
                        gg4Var3.c(measuredWidth);
                    }
                    if (!z2 && ((z || gg4Var2.h) && ep0Var.f)) {
                        gg4Var2.a(i2);
                    } else {
                        gg4Var2.c(i2);
                    }
                    i4++;
                }
                boolean z6 = vl5Var2.h;
                if (!z2 && (z || ((gg4Var = ep0Var.h) != null && gg4Var.h))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ep0Var.a(z6, z4);
            }
            invalidate();
        }
    }

    public final void c(i8d i8dVar, boolean z, boolean z2) {
        vl5 vl5Var = (vl5) this.c.get(i8dVar);
        if (vl5Var != null && vl5Var.h != z) {
            vl5Var.h = z;
            b(z2, false);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(76.0f), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cn.M(76.0f), 1073741824);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(makeMeasureSpec, makeMeasureSpec2);
        }
        if (this.a == size && this.b == size2) {
            b(true, false);
            return;
        }
        b(false, true);
        this.a = size;
        this.b = size2;
    }
}
