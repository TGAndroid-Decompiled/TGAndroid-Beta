package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
public final class wg1 extends dh1 {
    public final j9d V;
    public final fh1 W;

    public wg1(fh1 fh1Var, Context context) {
        super(fh1Var, context);
        this.W = fh1Var;
        this.V = new j9d();
    }

    @Override
    public final void N(Drawable drawable) {
        j9d j9dVar = this.V;
        p55 c = j9dVar.c(drawable);
        j9dVar.a(c);
        Typeface typeface = bm.a;
        fh1 fh1Var = this.W;
        fh1Var.a.a = c;
        j02 j02Var = fh1Var.X;
        if (j02Var != null) {
            j02Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sl4 sl4Var = sl4.f;
        if (sl4Var != null && sl4Var.a) {
            cd0 cd0Var = (cd0) sl4.t().d;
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
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null && fc7Var.q4() && fc7Var.T != 0) {
            long E0 = fc7.E0(fc7Var.k);
            fh1 fh1Var = this.W;
            if (E0 == (-fh1Var.f.id)) {
                MediaController.y().o0(fh1Var.O0(false), fh1Var.f0, fh1Var.e0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        fh1 fh1Var = this.W;
        p55 p55Var = fh1Var.a.a;
        if (p55Var instanceof t55) {
            t55 t55Var = (t55) p55Var;
            t55Var.h = size;
            t55Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        measureChildWithMargins(((e) fh1Var).actionBar, i, 0, i2, 0);
        int measuredHeight = ((e) fh1Var).actionBar.getMeasuredHeight();
        if (((e) fh1Var).actionBar.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8 && childAt != ((e) fh1Var).actionBar) {
                if (childAt != fh1Var.w && childAt != fh1Var.n) {
                    if (childAt == fh1Var.I) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), View.MeasureSpec.getSize(i2)) + (fh1Var.e << 1), 1073741824));
                }
            }
        }
    }
}
