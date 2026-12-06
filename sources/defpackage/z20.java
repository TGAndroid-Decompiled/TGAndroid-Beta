package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class z20 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final l30 e;

    public z20(l30 l30Var, Activity activity) {
        super(activity);
        this.e = l30Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new yy(this, (byte) 1));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        l30 l30Var = this.e;
        t20 t20Var = l30Var.n1;
        a30 a30Var = l30Var.i1;
        boolean z = l30Var.j2;
        if (l30Var.m2.size() <= 1) {
            l30Var.q0.setBounds(0, (getMeasuredHeight() - l30Var.t1.getMeasuredHeight()) - l30Var.r0, getMeasuredWidth(), getMeasuredHeight());
            l30Var.q0.draw(canvas);
            if (z) {
                a30Var.setVisibility(8);
            }
        } else if (t20Var.getVisibility() == 0) {
            int M = ul.M(13.0f);
            int translationY = (int) (t20Var.getTranslationY() + ((l30Var.p2 - l30Var.r0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + ul.M(10.0f);
            }
            int M2 = ul.M(20.0f) + translationY;
            int M3 = ul.M(15.0f) + getMeasuredHeight();
            int i = l30Var.r0;
            int i2 = M3 + i;
            if (!z && i + translationY < a.getCurrentActionBarHeight()) {
                float M4 = ul.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - l30Var.r0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            int i3 = (int) ((1.0f - f) * ul.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            l30Var.q0.setBounds(0, i4, getMeasuredWidth(), i2);
            l30Var.q0.draw(canvas);
            RectF rectF = this.a;
            if (!z && f2 != 1.0f) {
                f3 = 20.0f;
                svb.s0.setColor(svb.w0(svb.h5, l30Var.H0));
                f4 = 4.0f;
                rectF.set(l30Var.s0, l30Var.r0 + i4, getMeasuredWidth() - l30Var.s0, ul.M(24.0f) + l30Var.r0 + i4);
                canvas.drawRoundRect(rectF, ul.M(12.0f) * f2, ul.M(12.0f) * f2, svb.s0);
            } else {
                f3 = 20.0f;
                f4 = 4.0f;
            }
            if (!z && f2 != 0.0f) {
                int M5 = ul.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, ul.M(f4) + i5);
                int w0 = svb.w0(svb.xj, l30Var.H0);
                int alpha = Color.alpha(w0);
                svb.s0.setColor(w0);
                svb.s0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), svb.s0);
            }
            if (z) {
                a30Var.setVisibility(0);
                int i6 = (i4 - ul.m) - l30Var.r0;
                float max = Math.max(0.0f, xg4.A(1.0f, l30Var.G2, ul.M(6.0f), ul.M(f3) + i6) - a30Var.getTop());
                a30Var.setTranslationY(max);
                l30Var.j1.setTranslationY(max);
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z20.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        l30 l30Var = this.e;
        l30Var.P0();
        l30Var.O0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int paddingBottom;
        int i5;
        l30 l30Var = this.e;
        o20 o20Var = l30Var.t1;
        o20 o20Var2 = l30Var.X1;
        t20 t20Var = l30Var.n1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (o20Var2.getTag() != null) {
                l30Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        if (!l30Var.l1 && !l30Var.d) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        o20Var.setVisibility(i3);
        l30Var.k1.setVisibility(o20Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) t20Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + ul.m;
        ((FrameLayout.LayoutParams) l30Var.j1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + ul.m;
        ((FrameLayout.LayoutParams) o20Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int i6 = 52;
        if (!l30Var.D0() && !l30Var.o2) {
            i4 = 52;
        } else {
            i4 = 0;
        }
        int M2 = ul.M(179 + i4);
        if (l30Var.m2.size() > 1) {
            M2 += (ul.M(56.0f) * l30Var.m2.size()) + l30Var.r0;
        }
        if (!l30Var.m1 && !l30Var.d) {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = ul.M(8.0f) + (paddingTop - M2);
            if (!l30Var.D0() && !l30Var.o2) {
                i5 = 52;
            } else {
                i5 = 0;
            }
            if (M > paddingTop - ul.M(i5 + 329)) {
                if (l30Var.D0() || l30Var.o2) {
                    i6 = 0;
                }
                M = paddingTop - ul.M(i6 + 329);
            }
            if (M < 0) {
                M = 0;
            }
        } else {
            M = ul.M(8.0f);
        }
        if (l30Var.k2) {
            M = 0;
        }
        if (t20Var.getPaddingTop() != M) {
            if (l30Var.m1 && l30Var.d) {
                paddingBottom = 0;
            } else {
                paddingBottom = t20Var.getPaddingBottom();
            }
            t20Var.setPadding(0, M, 0, paddingBottom);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        getMeasuredHeight();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
