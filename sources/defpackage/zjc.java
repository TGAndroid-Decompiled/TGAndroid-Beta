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
public final class zjc extends i6b {
    public boolean a0;
    public final Paint b0;
    public final qkc c0;

    public zjc(qkc qkcVar, Context context) {
        super(context, null);
        this.c0 = qkcVar;
        setWillNotDraw(false);
        this.b0 = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        qkc qkcVar = this.c0;
        lb5 lb5Var = qkcVar.n1;
        lb5 lb5Var2 = qkcVar.m1;
        qx3 qx3Var = qkcVar.l1;
        if (Build.VERSION.SDK_INT >= 31 && qx3Var != null) {
            qkcVar.G0();
            gq3 gq3Var = qkcVar.Q0;
            if (gq3Var != null) {
                measuredWidth = gq3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            gq3 gq3Var2 = qkcVar.Q0;
            if (gq3Var2 != null) {
                measuredHeight = gq3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (lb5Var2 != null && !lb5Var2.r && lb5Var2.l(measuredWidth, measuredHeight)) {
                qx3Var.b(lb5Var2.j(measuredWidth, measuredHeight), -3);
                lb5Var2.k();
            }
            if (lb5Var != null && !lb5Var.r && lb5Var.l(measuredWidth, measuredHeight)) {
                qx3Var.b(lb5Var.j(measuredWidth, measuredHeight), -2);
                lb5Var.k();
            }
        }
        super.dispatchDraw(canvas);
        if (qkcVar.isInPreviewMode()) {
            int themedColor = qkcVar.getThemedColor(l8c.X5);
            Paint paint = this.b0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (qkcVar.a0 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), cn.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), l8c.h0);
        } else {
            canvas2 = canvas;
        }
        if (qkcVar.Q0 == null) {
            cn.P(canvas2, this, qkcVar.getThemedColor(l8c.X5), qkcVar.k1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        qkc qkcVar = this.c0;
        aVar = ((e) qkcVar).actionBar;
        if (view == aVar && !qkcVar.isInPreviewMode()) {
            aVar2 = ((e) qkcVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) qkcVar).actionBar;
            float height = aVar3.getHeight();
            y5d y5dVar = qkcVar.e1;
            if (y5dVar != null && y5dVar.getVisibility() != 8) {
                f = qkcVar.e1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * qkcVar.a0) + height)));
            ((ActionBarLayout) qkcVar.getParentLayout()).o(canvas, (int) ((1.0f - qkcVar.a0) * 255.0f), i);
            float f2 = qkcVar.a0;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = l8c.h0.getAlpha();
                    l8c.h0.setAlpha((int) (alpha * qkcVar.a0));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, l8c.h0);
                    l8c.h0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, l8c.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zjc.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        qkc qkcVar = this.c0;
        p89 p89Var = qkcVar.s0;
        if (p89Var != null) {
            this.a0 = true;
            ViewGroup.LayoutParams layoutParams = p89Var.getLayoutParams();
            int M = cn.M(51.0f);
            int i4 = qkcVar.k1;
            layoutParams.height = M + i4;
            qkcVar.s0.setPadding(0, 0, 0, i4);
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
