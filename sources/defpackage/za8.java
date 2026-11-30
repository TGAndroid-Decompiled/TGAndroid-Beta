package defpackage;

import android.content.Context;
import android.view.View;
public final class za8 extends rqa {
    public int m0;
    public boolean n0;
    public final bb8 o0;

    public za8(bb8 bb8Var, Context context) {
        super(context, null);
        this.o0 = bb8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        za8 za8Var;
        int i3;
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = hl.M(20.0f);
        int i4 = 0;
        bb8 bb8Var = this.o0;
        if (M >= 0) {
            if (!hl.E) {
                size2 -= bb8Var.P.getEmojiPadding();
                i2 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            }
        } else {
            this.n0 = true;
            bb8Var.P.j();
            this.n0 = false;
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                vu3 vu3Var = bb8Var.P;
                if (vu3Var != null && vu3Var.l(childAt)) {
                    if (!hl.E && !hl.P1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (hl.P1()) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        if (hl.P1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(f), this.getPaddingTop() + (size2 - hl.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - hl.m), 1073741824));
                    }
                } else {
                    za8Var = this;
                    i3 = i;
                    za8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = za8Var;
                    i = i3;
                }
            }
            za8Var = this;
            i3 = i;
            i4++;
            this = za8Var;
            i = i3;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.n0) {
            return;
        }
        super.requestLayout();
    }
}
