package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class xg1 extends fh1 {
    public final f4d U;
    public final hh1 V;

    public xg1(hh1 hh1Var, Context context) {
        super(hh1Var, context);
        this.V = hh1Var;
        this.U = new f4d();
    }

    @Override
    public final void N(Drawable drawable) {
        f4d f4dVar = this.U;
        q45 c = f4dVar.c(drawable);
        f4dVar.a(c);
        Typeface typeface = bm.a;
        hh1 hh1Var = this.V;
        hh1Var.a.a = c;
        t02 t02Var = hh1Var.X;
        if (t02Var != null) {
            t02Var.invalidate();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        hl4 hl4Var = hl4.f;
        if (hl4Var != null && hl4Var.a) {
            bd0 bd0Var = (bd0) hl4.r().d;
            if (bd0Var != null) {
                bd0Var.onTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null && pa7Var.h4() && pa7Var.T != 0) {
            long B0 = pa7.B0(pa7Var.k);
            hh1 hh1Var = this.V;
            if (B0 == (-hh1Var.f.id)) {
                MediaController.z().s0(hh1Var.N0(false), hh1Var.f0, hh1Var.e0, true);
            }
        }
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg1.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        hh1 hh1Var = this.V;
        q45 q45Var = hh1Var.a.a;
        if (q45Var instanceof r45) {
            ((r45) q45Var).c(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) hh1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) hh1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) hh1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) hh1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt != hh1Var.w && childAt != hh1Var.n) {
                        if (childAt == hh1Var.I) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824));
                        } else {
                            measureChildWithMargins(childAt, i, 0, i2, 0);
                        }
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(bm.M(10.0f), View.MeasureSpec.getSize(i2)) + (hh1Var.e << 1), 1073741824));
                    }
                }
            }
        }
    }
}
