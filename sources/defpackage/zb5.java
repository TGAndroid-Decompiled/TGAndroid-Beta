package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.ui.LaunchActivity;
public final class zb5 extends ViewGroup {
    public int a;
    public int b;
    public final LinkedHashMap c;
    public final OvershootInterpolator d;
    public int e;
    public final rd5 f;

    public zb5(rd5 rd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = rd5Var;
        this.c = new LinkedHashMap(16);
        this.d = new OvershootInterpolator(1.5f);
    }

    public final void a(kvf kvfVar) {
        addView(kvfVar);
        this.c.put(kvfVar, new sd5(kvfVar, new u65(this, (byte) 10)));
    }

    public final void b(boolean z, boolean z2) {
        boolean z3;
        int min;
        int i;
        boolean z4;
        la4 la4Var;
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
            for (sd5 sd5Var : linkedHashMap.values()) {
                if (sd5Var.h) {
                    i3++;
                }
            }
            if (i3 == 0) {
                i3 = 1;
            }
            if (!z3) {
                int min2 = Math.min(pm.M(50.0f) + Math.max((int) ((measuredWidth2 - (pm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredWidth2 / i3);
                min = pm.M(76.0f);
                i = (measuredWidth2 - (i3 * min2)) / 2;
                measuredWidth2 = min2;
            } else {
                min = Math.min(pm.M(50.0f) + Math.max((int) ((measuredHeight - (pm.M(50.0f) * i3)) / (i3 + 0.333f)), 0), measuredHeight / i3);
                i = (measuredHeight - (i3 * min)) / 2;
            }
            int i4 = 0;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                sd5 sd5Var2 = (sd5) entry.getValue();
                boolean z5 = sd5Var2.h;
                kvf kvfVar = sd5Var2.e;
                la4 la4Var2 = sd5Var2.b;
                zn0 zn0Var = sd5Var2.c;
                la4 la4Var3 = sd5Var2.a;
                if (z5) {
                    if (!z3) {
                        measuredWidth = ((measuredWidth2 - kvfVar.getMeasuredWidth()) / 2) + (measuredWidth2 * i4) + i;
                        i2 = getMeasuredHeight() - pm.M(76.0f);
                    } else {
                        measuredWidth = ((measuredWidth2 - kvfVar.getMeasuredWidth()) / 2) + (getMeasuredWidth() - measuredWidth2);
                        i2 = (min * i4) + i;
                    }
                    if (!z2 && ((z || la4Var3.h) && zn0Var.f)) {
                        la4Var3.a(measuredWidth);
                    } else {
                        la4Var3.c(measuredWidth);
                    }
                    if (!z2 && ((z || la4Var2.h) && zn0Var.f)) {
                        la4Var2.a(i2);
                    } else {
                        la4Var2.c(i2);
                    }
                    i4++;
                }
                boolean z6 = sd5Var2.h;
                if (!z2 && (z || ((la4Var = zn0Var.h) != null && la4Var.h))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zn0Var.a(z6, z4);
            }
            invalidate();
        }
    }

    public final void c(kvf kvfVar, boolean z, boolean z2) {
        sd5 sd5Var = (sd5) this.c.get(kvfVar);
        if (sd5Var != null && sd5Var.h != z) {
            sd5Var.h = z;
            b(z2, false);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb5.dispatchDraw(android.graphics.Canvas):void");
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(76.0f), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pm.M(76.0f), 1073741824);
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
