package defpackage;

import android.content.Context;
import android.view.View;
public final class yc8 extends cqa {
    public int a0;
    public boolean b0;
    public final ad8 c0;

    public yc8(ad8 ad8Var, Context context) {
        super(context, null);
        this.c0 = ad8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yc8 yc8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = pm.M(20.0f);
        int i4 = 0;
        ad8 ad8Var = this.c0;
        if (M >= 0) {
            if (!pm.E) {
                size2 -= ad8Var.S.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.b0 = true;
            ad8Var.S.k();
            this.b0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                jw3 jw3Var = ad8Var.S;
                if (jw3Var != null && jw3Var.n(childAt)) {
                    if (!pm.E && !pm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (pm.S1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (pm.S1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(f), this.getPaddingTop() + (size2 - pm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - pm.m), 1073741824));
                    }
                } else {
                    yc8Var = this;
                    i3 = i;
                    yc8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = yc8Var;
                    i = i3;
                }
            }
            yc8Var = this;
            i3 = i;
            i4++;
            this = yc8Var;
            i = i3;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.b0) {
            return;
        }
        super.requestLayout();
    }
}
