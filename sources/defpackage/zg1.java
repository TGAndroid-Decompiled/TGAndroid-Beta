package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
public final class zg1 extends gh1 {
    public final o5d V;
    public final ih1 W;

    public zg1(ih1 ih1Var, Context context) {
        super(ih1Var, context);
        this.W = ih1Var;
        this.V = new o5d();
    }

    @Override
    public final void N(Drawable drawable) {
        o5d o5dVar = this.V;
        b55 c = o5dVar.c(drawable);
        o5dVar.a(c);
        Typeface typeface = bm.a;
        ih1 ih1Var = this.W;
        ih1Var.a.a = c;
        q02 q02Var = ih1Var.X;
        if (q02Var != null) {
            q02Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        tl4 tl4Var = tl4.f;
        if (tl4Var != null && tl4Var.a) {
            cd0 cd0Var = (cd0) tl4.t().d;
            if (cd0Var != null) {
                cd0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var != null && xa7Var.i4() && xa7Var.T != 0) {
            long B0 = xa7.B0(xa7Var.k);
            ih1 ih1Var = this.W;
            if (B0 == (-ih1Var.f.id)) {
                MediaController.y().o0(ih1Var.O0(false), ih1Var.f0, ih1Var.e0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ih1 ih1Var = this.W;
        b55 b55Var = ih1Var.a.a;
        if (b55Var instanceof f55) {
            f55 f55Var = (f55) b55Var;
            f55Var.h = size;
            f55Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        measureChildWithMargins(((e) ih1Var).actionBar, i, 0, i2, 0);
        int measuredHeight = ((e) ih1Var).actionBar.getMeasuredHeight();
        if (((e) ih1Var).actionBar.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8 && childAt != ((e) ih1Var).actionBar) {
                if (childAt != ih1Var.w && childAt != ih1Var.n) {
                    if (childAt == ih1Var.I) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), View.MeasureSpec.getSize(i2)) + (ih1Var.e << 1), 1073741824));
                }
            }
        }
    }
}
