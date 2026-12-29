package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class x30 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final j40 e;

    public x30(j40 j40Var, Activity activity) {
        super(activity);
        this.e = j40Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new tz(this, (byte) 1));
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
        j40 j40Var = this.e;
        r30 r30Var = j40Var.q1;
        y30 y30Var = j40Var.l1;
        boolean z = j40Var.m2;
        if (j40Var.p2.size() <= 1) {
            j40Var.t0.setBounds(0, (getMeasuredHeight() - j40Var.w1.getMeasuredHeight()) - j40Var.u0, getMeasuredWidth(), getMeasuredHeight());
            j40Var.t0.draw(canvas);
            if (z) {
                y30Var.setVisibility(8);
            }
        } else if (r30Var.getVisibility() == 0) {
            int M = nm.M(13.0f);
            int translationY = (int) (r30Var.getTranslationY() + ((j40Var.s2 - j40Var.u0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + nm.M(10.0f);
            }
            int M2 = nm.M(20.0f) + translationY;
            int M3 = nm.M(15.0f) + getMeasuredHeight();
            int i = j40Var.u0;
            int i2 = M3 + i;
            if (!z && i + translationY < a.getCurrentActionBarHeight()) {
                float M4 = nm.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - j40Var.u0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            int i3 = (int) ((1.0f - f) * nm.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            j40Var.t0.setBounds(0, i4, getMeasuredWidth(), i2);
            j40Var.t0.draw(canvas);
            RectF rectF = this.a;
            if (!z && f2 != 1.0f) {
                f3 = 20.0f;
                yle.q0.setColor(yle.u0(yle.b5, j40Var.K0));
                f4 = 4.0f;
                rectF.set(j40Var.v0, j40Var.u0 + i4, getMeasuredWidth() - j40Var.v0, nm.M(24.0f) + j40Var.u0 + i4);
                canvas.drawRoundRect(rectF, nm.M(12.0f) * f2, nm.M(12.0f) * f2, yle.q0);
            } else {
                f3 = 20.0f;
                f4 = 4.0f;
            }
            if (!z && f2 != 0.0f) {
                int M5 = nm.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, nm.M(f4) + i5);
                int u0 = yle.u0(yle.rj, j40Var.K0);
                int alpha = Color.alpha(u0);
                yle.q0.setColor(u0);
                yle.q0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), yle.q0);
            }
            if (z) {
                y30Var.setVisibility(0);
                int i6 = (i4 - nm.m) - j40Var.u0;
                float max = Math.max(0.0f, sh4.z(1.0f, j40Var.J2, nm.M(6.0f), nm.M(f3) + i6) - y30Var.getTop());
                y30Var.setTranslationY(max);
                j40Var.m1.setTranslationY(max);
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x30.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j40 j40Var = this.e;
        j40Var.Q0();
        j40Var.P0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int paddingBottom;
        int i5;
        j40 j40Var = this.e;
        m30 m30Var = j40Var.w1;
        m30 m30Var2 = j40Var.a2;
        r30 r30Var = j40Var.q1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (m30Var2.getTag() != null) {
                j40Var.M0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        if (!j40Var.o1 && !j40Var.d) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        m30Var.setVisibility(i3);
        j40Var.n1.setVisibility(m30Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) r30Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + nm.m;
        ((FrameLayout.LayoutParams) j40Var.m1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + nm.m;
        ((FrameLayout.LayoutParams) m30Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int i6 = 52;
        if (!j40Var.E0() && !j40Var.r2) {
            i4 = 52;
        } else {
            i4 = 0;
        }
        int M2 = nm.M(179 + i4);
        if (j40Var.p2.size() > 1) {
            M2 += (nm.M(56.0f) * j40Var.p2.size()) + j40Var.u0;
        }
        if (!j40Var.p1 && !j40Var.d) {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = nm.M(8.0f) + (paddingTop - M2);
            if (!j40Var.E0() && !j40Var.r2) {
                i5 = 52;
            } else {
                i5 = 0;
            }
            if (M > paddingTop - nm.M(i5 + 329)) {
                if (j40Var.E0() || j40Var.r2) {
                    i6 = 0;
                }
                M = paddingTop - nm.M(i6 + 329);
            }
            if (M < 0) {
                M = 0;
            }
        } else {
            M = nm.M(8.0f);
        }
        if (j40Var.n2) {
            M = 0;
        }
        if (r30Var.getPaddingTop() != M) {
            if (j40Var.p1 && j40Var.d) {
                paddingBottom = 0;
            } else {
                paddingBottom = r30Var.getPaddingBottom();
            }
            r30Var.setPadding(0, M, 0, paddingBottom);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        getMeasuredHeight();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e.L && super.onTouchEvent(motionEvent)) {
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
