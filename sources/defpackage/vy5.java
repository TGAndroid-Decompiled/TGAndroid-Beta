package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class vy5 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final jz5 d;

    public vy5(jz5 jz5Var, Context context) {
        super(context);
        this.d = jz5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        boolean z;
        boolean z2;
        jz5 jz5Var = this.d;
        int M = (jz5Var.P1 - jz5Var.r0) - bm.M(8.0f);
        int M2 = bm.M(36.0f) + getMeasuredHeight();
        int i2 = jz5Var.r0;
        int i3 = bm.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        boolean z3 = true;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / bm.m);
            } else {
                f = 1.0f;
            }
            int i7 = jz5Var.r0;
            int i8 = i4 + i7;
            int i9 = bm.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i4) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        jz5Var.q0.setBounds(0, i4, getMeasuredWidth(), bm.M(10.0f) + i5 + bm.n);
        jz5Var.q0.draw(canvas);
        if (f != 1.0f) {
            vxb.q0.setColor(vxb.v0(null, vxb.b5, false));
            int i10 = jz5Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(jz5Var.s0, jz5Var.r0 + i4, getMeasuredWidth() - jz5Var.s0, bm.M(24.0f) + i10);
            canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, vxb.q0);
        }
        if (i > 0) {
            vxb.q0.setColor(vxb.v0(null, vxb.b5, false));
            canvas.drawRect(jz5Var.s0, bm.m - i, getMeasuredWidth() - jz5Var.s0, bm.m, vxb.q0);
        }
        if (i > bm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        if (bm.B(vxb.u0(vxb.b5, jz5Var.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (bm.B(vxb.s(vxb.u0(vxb.m8, jz5Var.H0), 855638016)) <= 0.721f) {
            z3 = false;
        }
        this.c = Boolean.valueOf(z);
        if (!z) {
            z2 = z3;
        }
        bm.q3(jz5Var.getWindow(), z2);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            jz5 jz5Var = this.d;
            if (jz5Var.P1 != 0 && motionEvent.getY() < jz5Var.P1) {
                jz5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d.D0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        jz5 jz5Var = this.d;
        jz5Var.Q1 = true;
        int i3 = jz5Var.s0;
        setPadding(i3, bm.m, i3, 0);
        jz5Var.Q1 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        this.b = true;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.d.Q1) {
            return;
        }
        super.requestLayout();
    }
}
