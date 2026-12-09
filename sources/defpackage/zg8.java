package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class zg8 extends hva {
    public int T;
    public boolean U;
    public int V;
    public final eh8 W;

    public zg8(eh8 eh8Var, Context context) {
        super(context, null);
        this.W = eh8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        xw3 xw3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean R1 = bm.R1();
        eh8 eh8Var = this.W;
        if (R1) {
            eh8Var.h0 = (byte) 4;
        } else {
            Point point = bm.q;
            if (point.x > point.y) {
                eh8Var.h0 = (byte) 4;
            } else {
                eh8Var.h0 = (byte) 3;
            }
        }
        this.U = true;
        int M = ((size2 - bm.M(4.0f)) - bm.M(4.0f)) / eh8Var.h0;
        eh8Var.S = M;
        if (this.V != M) {
            this.V = M;
            bm.f3(new o28(this, (byte) 22));
        }
        boolean z = eh8Var.Z;
        ah8 ah8Var = eh8Var.N;
        if (z) {
            ah8Var.x1(1);
        } else {
            ah8Var.x1(Math.max(1, ((eh8Var.h0 - 1) * bm.M(2.0f)) + (eh8Var.S * eh8Var.h0)));
        }
        this.U = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (bm.M(20.0f) >= 0 && !bm.E && eh8Var.e0 != null && eh8Var.a0.getParent() == this) {
            size4 -= eh8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > bm.M(20.0f) && (xw3Var = eh8Var.e0) != null) {
            this.U = true;
            xw3Var.k();
            this.U = false;
        }
        xw3 xw3Var2 = eh8Var.e0;
        if (xw3Var2 != null && xw3Var2.e) {
            eh8Var.fragmentView.setTranslationY(0.0f);
            eh8Var.L.setTranslationY(0.0f);
            eh8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                xw3 xw3Var3 = eh8Var.e0;
                if (xw3Var3 != null && xw3Var3.n(childAt)) {
                    if (!bm.E && !bm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (bm.R1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (bm.R1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(f), getPaddingTop() + (i3 - bm.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - bm.m), 1073741824));
                    }
                } else {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }
}
