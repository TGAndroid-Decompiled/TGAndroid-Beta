package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class zg1 extends gh1 {
    public final y5d V;
    public final ih1 W;

    public zg1(ih1 ih1Var, Context context) {
        super(ih1Var, context);
        this.W = ih1Var;
        this.V = new y5d();
    }

    @Override
    public final void N(Drawable drawable) {
        y5d y5dVar = this.V;
        d55 c = y5dVar.c(drawable);
        y5dVar.a(c);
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
        vl4 vl4Var = vl4.f;
        if (vl4Var != null && vl4Var.a) {
            cd0 cd0Var = (cd0) vl4.t().d;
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
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null && ab7Var.i4() && ab7Var.T != 0) {
            long B0 = ab7.B0(ab7Var.k);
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
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ih1 ih1Var = this.W;
        d55 d55Var = ih1Var.a.a;
        if (d55Var instanceof h55) {
            h55 h55Var = (h55) d55Var;
            h55Var.h = size;
            h55Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) ih1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) ih1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) ih1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) ih1Var).actionBar;
                if (childAt != aVar4) {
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
}
