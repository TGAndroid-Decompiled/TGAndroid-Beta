package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
public final class wp8 extends b6b {
    public int a0;
    public boolean b0;
    public int c0;
    public final bq8 d0;

    public wp8(bq8 bq8Var, Context context) {
        super(context, null);
        this.d0 = bq8Var;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        b14 b14Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean S1 = an.S1();
        bq8 bq8Var = this.d0;
        if (S1) {
            bq8Var.k0 = (byte) 4;
        } else {
            Point point = an.q;
            if (point.x > point.y) {
                bq8Var.k0 = (byte) 4;
            } else {
                bq8Var.k0 = (byte) 3;
            }
        }
        this.b0 = true;
        int M = ((size2 - an.M(4.0f)) - an.M(4.0f)) / bq8Var.k0;
        bq8Var.V = M;
        if (this.c0 != M) {
            this.c0 = M;
            an.h3(new vp8(this, (byte) 0));
        }
        boolean z = bq8Var.c0;
        xp8 xp8Var = bq8Var.Q;
        if (z) {
            xp8Var.x1(1);
        } else {
            xp8Var.x1(Math.max(1, ((bq8Var.k0 - 1) * an.M(2.0f)) + (bq8Var.V * bq8Var.k0)));
        }
        this.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (an.M(20.0f) >= 0 && !an.E && bq8Var.h0 != null && bq8Var.d0.getParent() == this) {
            size4 -= bq8Var.h0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, 1073741824);
        }
        int i3 = size4;
        if (J > an.M(20.0f) && (b14Var = bq8Var.h0) != null) {
            this.b0 = true;
            b14Var.k();
            this.b0 = false;
        }
        b14 b14Var2 = bq8Var.h0;
        if (b14Var2 != null && b14Var2.e) {
            bq8Var.fragmentView.setTranslationY(0.0f);
            bq8Var.O.setTranslationY(0.0f);
            bq8Var.R.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        int i4 = 0;
        while (i4 < childCount) {
            int i5 = makeMeasureSpec;
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                b14 b14Var3 = bq8Var.h0;
                if (b14Var3 != null && b14Var3.n(childAt)) {
                    if (!an.E && !an.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (an.S1()) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
                        if (an.S1()) {
                            f = 200.0f;
                        } else {
                            f = 320.0f;
                        }
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.min(an.M(f), getPaddingTop() + (i3 - an.m)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - an.m), 1073741824));
                    }
                } else {
                    measureChildWithMargins(childAt, i, 0, i5, 0);
                }
            }
            i4++;
            makeMeasureSpec = i5;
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
