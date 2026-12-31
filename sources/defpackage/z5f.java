package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class z5f extends cqa {
    public boolean a0;
    public final Paint b0;
    public final l6f c0;

    public z5f(l6f l6fVar, Context context) {
        super(context, null);
        this.c0 = l6fVar;
        setWillNotDraw(false);
        this.b0 = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        l6f l6fVar = this.c0;
        k45 k45Var = l6fVar.n1;
        k45 k45Var2 = l6fVar.m1;
        ts3 ts3Var = l6fVar.l1;
        if (Build.VERSION.SDK_INT >= 31 && ts3Var != null) {
            l6fVar.F0();
            jl3 jl3Var = l6fVar.Q0;
            if (jl3Var != null) {
                measuredWidth = jl3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            jl3 jl3Var2 = l6fVar.Q0;
            if (jl3Var2 != null) {
                measuredHeight = jl3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (k45Var2 != null && !k45Var2.r && k45Var2.l(measuredWidth, measuredHeight)) {
                ts3Var.b(k45Var2.j(measuredWidth, measuredHeight), -3);
                k45Var2.k();
            }
            if (k45Var != null && !k45Var.r && k45Var.l(measuredWidth, measuredHeight)) {
                ts3Var.b(k45Var.j(measuredWidth, measuredHeight), -2);
                k45Var.k();
            }
        }
        super.dispatchDraw(canvas);
        if (l6fVar.isInPreviewMode()) {
            int themedColor = l6fVar.getThemedColor(ave.X5);
            Paint paint = this.b0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (l6fVar.a0 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), pm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), ave.h0);
        } else {
            canvas2 = canvas;
        }
        if (l6fVar.Q0 == null) {
            pm.P(canvas2, this, l6fVar.getThemedColor(ave.X5), l6fVar.k1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        l6f l6fVar = this.c0;
        aVar = ((e) l6fVar).actionBar;
        if (view == aVar && !l6fVar.isInPreviewMode()) {
            aVar2 = ((e) l6fVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) l6fVar).actionBar;
            float height = aVar3.getHeight();
            trf trfVar = l6fVar.e1;
            if (trfVar != null && trfVar.getVisibility() != 8) {
                f = l6fVar.e1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * l6fVar.a0) + height)));
            ((ActionBarLayout) l6fVar.getParentLayout()).o(canvas, (int) ((1.0f - l6fVar.a0) * 255.0f), i);
            float f2 = l6fVar.a0;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = ave.h0.getAlpha();
                    ave.h0.setAlpha((int) (alpha * l6fVar.a0));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, ave.h0);
                    ave.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, ave.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z5f.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        l6f l6fVar = this.c0;
        yi8 yi8Var = l6fVar.s0;
        if (yi8Var != null) {
            this.a0 = true;
            ViewGroup.LayoutParams layoutParams = yi8Var.getLayoutParams();
            int M = pm.M(51.0f);
            int i4 = l6fVar.k1;
            layoutParams.height = M + i4;
            l6fVar.s0.setPadding(0, 0, 0, i4);
            this.a0 = false;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt instanceof a) {
                childAt.measure(i, 0);
                i5 = childAt.getMeasuredHeight();
            }
        }
        int i7 = 0;
        while (i7 < getChildCount()) {
            View childAt2 = getChildAt(i7);
            if (!(childAt2 instanceof a)) {
                if (childAt2.getFitsSystemWindows()) {
                    measureChildWithMargins(childAt2, i, 0, i2, 0);
                } else {
                    i3 = i5;
                    measureChildWithMargins(childAt2, i, 0, i2, i3);
                    i7++;
                    i5 = i3;
                }
            }
            i3 = i5;
            i7++;
            i5 = i3;
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final void requestLayout() {
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }
}
