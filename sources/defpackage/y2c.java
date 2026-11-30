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
public final class y2c extends rqa {
    public boolean m0;
    public final Paint n0;
    public final r3c o0;

    public y2c(r3c r3cVar, Context context) {
        super(context, null);
        this.o0 = r3cVar;
        setWillNotDraw(false);
        this.n0 = new Paint();
    }

    @Override
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        if (Build.VERSION.SDK_INT >= 29 && qia.f()) {
            r3c r3cVar = this.o0;
            if (r3cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                r3cVar.j1.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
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
    public final void J(Canvas canvas, ArrayList arrayList) {
        int i = 0;
        while (true) {
            r3c r3cVar = this.o0;
            if (i < r3cVar.O.getChildCount()) {
                View childAt = r3cVar.O.getChildAt(i);
                if (childAt.getY() < hl.M(100.0f) && childAt.getVisibility() == 0) {
                    int save = canvas.save();
                    canvas.translate(childAt.getX() + r3cVar.O.getX(), childAt.getY() + r3cVar.O.getY() + getY());
                    if (arrayList != null && (childAt instanceof oqa)) {
                        arrayList.add((oqa) childAt);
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
        r3c r3cVar = this.o0;
        j15 j15Var = r3cVar.k1;
        j15 j15Var2 = r3cVar.j1;
        gr3 gr3Var = r3cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && gr3Var != null) {
            r3cVar.x0();
            gk3 gk3Var = r3cVar.N0;
            if (gk3Var != null) {
                measuredWidth = gk3Var.fragmentView.getMeasuredWidth();
            } else {
                measuredWidth = getMeasuredWidth();
            }
            gk3 gk3Var2 = r3cVar.N0;
            if (gk3Var2 != null) {
                measuredHeight = gk3Var2.fragmentView.getMeasuredHeight();
            } else {
                measuredHeight = getMeasuredHeight();
            }
            if (j15Var2 != null && !j15Var2.r && j15Var2.k(measuredWidth, measuredHeight)) {
                gr3Var.b(j15Var2.i(measuredWidth, measuredHeight), -3);
                j15Var2.j();
            }
            if (j15Var != null && !j15Var.r && j15Var.k(measuredWidth, measuredHeight)) {
                gr3Var.b(j15Var.i(measuredWidth, measuredHeight), -2);
                j15Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (r3cVar.isInPreviewMode()) {
            int themedColor = r3cVar.getThemedColor(xrb.d6);
            Paint paint = this.n0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (r3cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), hl.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), xrb.j0);
        } else {
            canvas2 = canvas;
        }
        if (r3cVar.N0 == null) {
            hl.P(canvas2, this, r3cVar.getThemedColor(xrb.d6), r3cVar.h1, 1.0f);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        float f;
        r3c r3cVar = this.o0;
        aVar = ((e) r3cVar).actionBar;
        if (view == aVar && !r3cVar.isInPreviewMode()) {
            aVar2 = ((e) r3cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) r3cVar).actionBar;
            float height = aVar3.getHeight();
            tmc tmcVar = r3cVar.b1;
            if (tmcVar != null && tmcVar.getVisibility() != 8) {
                f = r3cVar.b1.getMeasuredHeight();
            } else {
                f = 0.0f;
            }
            int i = (int) (y + ((int) ((f * r3cVar.X) + height)));
            ((ActionBarLayout) r3cVar.getParentLayout()).n(canvas, (int) ((1.0f - r3cVar.X) * 255.0f), i);
            float f2 = r3cVar.X;
            if (f2 > 0.0f) {
                if (f2 < 1.0f) {
                    int alpha = xrb.j0.getAlpha();
                    xrb.j0.setAlpha((int) (alpha * r3cVar.X));
                    float f3 = i;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, xrb.j0);
                    xrb.j0.setAlpha(alpha);
                } else {
                    float f4 = i;
                    canvas.drawLine(0.0f, f4, getMeasuredWidth(), f4, xrb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y2c.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        r3c r3cVar = this.o0;
        xu8 xu8Var = r3cVar.p0;
        if (xu8Var != null) {
            this.m0 = true;
            ViewGroup.LayoutParams layoutParams = xu8Var.getLayoutParams();
            int M = hl.M(51.0f);
            int i4 = r3cVar.h1;
            layoutParams.height = M + i4;
            r3cVar.p0.setPadding(0, 0, 0, i4);
            this.m0 = false;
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
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }
}
