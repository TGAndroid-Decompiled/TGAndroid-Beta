package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class y4c extends osa {
    public boolean q0;
    public final Paint r0;
    public final q5c s0;

    public y4c(q5c q5cVar, Context context) {
        super(context, null);
        this.s0 = q5cVar;
        setWillNotDraw(false);
        this.r0 = new Paint();
    }

    @Override
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        if (Build.VERSION.SDK_INT >= 29 && lka.f()) {
            q5c q5cVar = this.s0;
            if (q5cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                q5cVar.j1.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(178);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override
    public final void K(Canvas canvas, ArrayList arrayList) {
        int i = 0;
        while (true) {
            q5c q5cVar = this.s0;
            if (i < q5cVar.O.getChildCount()) {
                View childAt = q5cVar.O.getChildAt(i);
                if (childAt.getY() < ol.M(100.0f) && childAt.getVisibility() == 0) {
                    int save = canvas.save();
                    canvas.translate(childAt.getX() + q5cVar.O.getX(), childAt.getY() + q5cVar.O.getY() + getY());
                    if (arrayList != null && (childAt instanceof lsa)) {
                        arrayList.add((lsa) childAt);
                    }
                    childAt.draw(canvas);
                    canvas.restoreToCount(save);
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int measuredWidth;
        int measuredHeight;
        q5c q5cVar = this.s0;
        a35 a35Var = q5cVar.k1;
        a35 a35Var2 = q5cVar.j1;
        us3 us3Var = q5cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && us3Var != null) {
            q5cVar.y0();
            rl3 rl3Var = q5cVar.N0;
            if (rl3Var != null) {
                measuredWidth = rl3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            rl3 rl3Var2 = q5cVar.N0;
            if (rl3Var2 != null) {
                measuredHeight = rl3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (a35Var2 != null && !a35Var2.r && a35Var2.k(measuredWidth, measuredHeight)) {
                us3Var.b(a35Var2.i(measuredWidth, measuredHeight), -3);
                a35Var2.j();
            }
            if (a35Var != null && !a35Var.r && a35Var.k(measuredWidth, measuredHeight)) {
                us3Var.b(a35Var.i(measuredWidth, measuredHeight), -2);
                a35Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (q5cVar.isInPreviewMode()) {
            int themedColor = q5cVar.getThemedColor(wtb.d6);
            Paint paint = this.r0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (q5cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), ol.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), wtb.j0);
        } else {
            canvas2 = canvas;
        }
        if (q5cVar.N0 == null) {
            ol.P(canvas2, this, q5cVar.getThemedColor(wtb.d6), q5cVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        q5c q5cVar = this.s0;
        aVar = ((e) q5cVar).actionBar;
        if (view == aVar && !q5cVar.isInPreviewMode()) {
            aVar2 = ((e) q5cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) q5cVar).actionBar;
            float height = aVar3.getHeight();
            uoc uocVar = q5cVar.b1;
            if (uocVar != null && uocVar.getVisibility() != 8) {
                f = q5cVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * q5cVar.X) + height)));
            ((ActionBarLayout) q5cVar.getParentLayout()).n(canvas, (int) ((1.0f - q5cVar.X) * 255.0f), i);
            float f2 = q5cVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = wtb.j0.getAlpha();
                    wtb.j0.setAlpha((int) (alpha * q5cVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, wtb.j0);
                    wtb.j0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, wtb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        q5c q5cVar = this.s0;
        rw8 rw8Var = q5cVar.p0;
        if (rw8Var != null) {
            this.q0 = true;
            ViewGroup.LayoutParams layoutParams = rw8Var.getLayoutParams();
            int M = ol.M(51.0f);
            int i4 = q5cVar.h1;
            layoutParams.height = M + i4;
            q5cVar.p0.setPadding(0, 0, 0, i4);
            this.q0 = false;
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
        if (this.q0) {
            return;
        }
        super.requestLayout();
    }
}
