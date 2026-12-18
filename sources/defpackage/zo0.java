package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class zo0 extends p3d {
    private final Path c0;
    public final Paint d0;
    public boolean e0;
    public boolean f0;
    public final boolean g0;
    public final nja h0;
    public final f6c i0;
    public final zp0 j0;
    public final cp0 k0;

    public zo0(cp0 cp0Var, Context context, nja njaVar, f6c f6cVar, zp0 zp0Var) {
        super(context, null);
        this.k0 = cp0Var;
        this.h0 = njaVar;
        this.i0 = f6cVar;
        this.j0 = zp0Var;
        this.c0 = new Path();
        this.d0 = new Paint(1);
        this.g0 = cm.R1();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        cp0 cp0Var = this.k0;
        zo0 zo0Var = cp0Var.k1;
        int u0 = j6c.u0(j6c.b5, this.i0);
        Paint paint = this.d0;
        paint.setColor(u0);
        if (this.e0) {
            int i3 = -cm.M(16.0f);
            zp0 zp0Var = this.j0;
            int i4 = zp0Var.m2;
            if (zp0Var.n1.getVisibility() == 0) {
                i = cm.M(16.0f) + cm.m;
            } else {
                i = 0;
            }
            int M = cm.M(10.0f) + Math.max(i3, i4 - i);
            nja njaVar = this.h0;
            int i5 = njaVar.n2;
            if (njaVar.g2.c == 1.0f) {
                i2 = cm.m;
            } else {
                i2 = 0;
            }
            int max = Math.max(0, i5 - i2);
            float abs = Math.abs(M - max);
            if (zo0Var.getCurrentPosition() == 0) {
                float positionAnimated = zo0Var.getPositionAnimated() * abs;
                if (M < max) {
                    f = M + positionAnimated;
                } else {
                    f = M - positionAnimated;
                }
            } else {
                float positionAnimated2 = (1.0f - zo0Var.getPositionAnimated()) * abs;
                if (max < M) {
                    f = max + positionAnimated2;
                } else {
                    f = max - positionAnimated2;
                }
            }
            int i6 = (int) f;
            float M2 = cm.M(14.0f);
            RectF rectF = cm.P;
            rectF.set(0.0f, i6, getWidth(), cm.M(8.0f) + getHeight());
            canvas.drawRoundRect(rectF, M2, M2, paint);
            canvas.save();
            this.c0.rewind();
            this.c0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.c0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        if (this.g0 || cp0Var.m1) {
            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        if (this.k0.k1.getCurrentPosition() == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final float getAvailableTranslationX() {
        if (!this.g0 && !this.k0.m1) {
            return super.getAvailableTranslationX();
        }
        return getMeasuredWidth();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = this.f0;
        boolean z3 = this.k0.d;
        if (z2 != z3) {
            this.f0 = z3;
            if (z3) {
                this.h0.Z0(true);
            }
        }
    }

    @Override
    public final void u() {
        this.e0 = false;
        this.k0.k1.invalidate();
    }

    @Override
    public final void w(boolean z) {
        cp0 cp0Var = this.k0;
        zo0 zo0Var = cp0Var.k1;
        float positionAnimated = zo0Var.getPositionAnimated();
        if (positionAnimated > 0.0f && positionAnimated < 1.0f) {
            if (!this.e0) {
                this.e0 = true;
                if (cp0Var.d) {
                    cm.w1(cp0Var.l1.b);
                }
            }
        } else {
            this.e0 = false;
        }
        zo0Var.invalidate();
    }
}
