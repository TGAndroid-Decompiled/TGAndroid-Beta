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
public final class z4c extends psa {
    public boolean q0;
    public final Paint r0;
    public final r5c s0;

    public z4c(r5c r5cVar, Context context) {
        super(context, null);
        this.s0 = r5cVar;
        setWillNotDraw(false);
        this.r0 = new Paint();
    }

    @Override
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        if (Build.VERSION.SDK_INT >= 29 && mka.f()) {
            r5c r5cVar = this.s0;
            if (r5cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                r5cVar.j1.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
            r5c r5cVar = this.s0;
            if (i < r5cVar.O.getChildCount()) {
                View childAt = r5cVar.O.getChildAt(i);
                if (childAt.getY() < pl.M(100.0f) && childAt.getVisibility() == 0) {
                    int save = canvas.save();
                    canvas.translate(childAt.getX() + r5cVar.O.getX(), childAt.getY() + r5cVar.O.getY() + getY());
                    if (arrayList != null && (childAt instanceof msa)) {
                        arrayList.add((msa) childAt);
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
        r5c r5cVar = this.s0;
        c35 c35Var = r5cVar.k1;
        c35 c35Var2 = r5cVar.j1;
        vs3 vs3Var = r5cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && vs3Var != null) {
            r5cVar.y0();
            sl3 sl3Var = r5cVar.N0;
            if (sl3Var != null) {
                measuredWidth = sl3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            sl3 sl3Var2 = r5cVar.N0;
            if (sl3Var2 != null) {
                measuredHeight = sl3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (c35Var2 != null && !c35Var2.r && c35Var2.k(measuredWidth, measuredHeight)) {
                vs3Var.b(c35Var2.i(measuredWidth, measuredHeight), -3);
                c35Var2.j();
            }
            if (c35Var != null && !c35Var.r && c35Var.k(measuredWidth, measuredHeight)) {
                vs3Var.b(c35Var.i(measuredWidth, measuredHeight), -2);
                c35Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (r5cVar.isInPreviewMode()) {
            int themedColor = r5cVar.getThemedColor(wtb.d6);
            Paint paint = this.r0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (r5cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), pl.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), wtb.j0);
        } else {
            canvas2 = canvas;
        }
        if (r5cVar.N0 == null) {
            pl.P(canvas2, this, r5cVar.getThemedColor(wtb.d6), r5cVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        r5c r5cVar = this.s0;
        aVar = ((e) r5cVar).actionBar;
        if (view == aVar && !r5cVar.isInPreviewMode()) {
            aVar2 = ((e) r5cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) r5cVar).actionBar;
            float height = aVar3.getHeight();
            voc vocVar = r5cVar.b1;
            if (vocVar != null && vocVar.getVisibility() != 8) {
                f = r5cVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * r5cVar.X) + height)));
            ((ActionBarLayout) r5cVar.getParentLayout()).n(canvas, (int) ((1.0f - r5cVar.X) * 255.0f), i);
            float f2 = r5cVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = wtb.j0.getAlpha();
                    wtb.j0.setAlpha((int) (alpha * r5cVar.X));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z4c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        r5c r5cVar = this.s0;
        sw8 sw8Var = r5cVar.p0;
        if (sw8Var != null) {
            this.q0 = true;
            ViewGroup.LayoutParams layoutParams = sw8Var.getLayoutParams();
            int M = pl.M(51.0f);
            int i4 = r5cVar.h1;
            layoutParams.height = M + i4;
            r5cVar.p0.setPadding(0, 0, 0, i4);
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
