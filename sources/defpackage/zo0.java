package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class zo0 extends tff {
    private final Path c0;
    public final Paint d0;
    public boolean e0;
    public boolean f0;
    public final boolean g0;
    public final waa h0;
    public final wie i0;
    public final yp0 j0;
    public final bp0 k0;

    public zo0(bp0 bp0Var, Context context, waa waaVar, wie wieVar, yp0 yp0Var) {
        super(context, null);
        this.k0 = bp0Var;
        this.h0 = waaVar;
        this.i0 = wieVar;
        this.j0 = yp0Var;
        this.c0 = new Path();
        this.d0 = new Paint(1);
        this.g0 = nm.S1();
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (this.k0.k1.getCurrentPosition() == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        bp0 bp0Var = this.k0;
        zo0 zo0Var = bp0Var.k1;
        int u0 = aje.u0(aje.b5, this.i0);
        Paint paint = this.d0;
        paint.setColor(u0);
        if (this.e0) {
            int i3 = -nm.M(16.0f);
            yp0 yp0Var = this.j0;
            int i4 = yp0Var.m2;
            if (yp0Var.n1.getVisibility() == 0) {
                i = nm.M(16.0f) + nm.m;
            } else {
                i = 0;
            }
            int M = nm.M(10.0f) + Math.max(i3, i4 - i);
            waa waaVar = this.h0;
            int i5 = waaVar.n2;
            if (waaVar.g2.c == 1.0f) {
                i2 = nm.m;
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
            float M2 = nm.M(14.0f);
            RectF rectF = nm.P;
            rectF.set(0.0f, i6, getWidth(), nm.M(8.0f) + getHeight());
            canvas.drawRoundRect(rectF, M2, M2, paint);
            canvas.save();
            this.c0.rewind();
            this.c0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.c0);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        if (this.g0 || bp0Var.m1) {
            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        super.dispatchDraw(canvas);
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
                this.h0.a1(true);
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
        bp0 bp0Var = this.k0;
        zo0 zo0Var = bp0Var.k1;
        float positionAnimated = zo0Var.getPositionAnimated();
        if (positionAnimated > 0.0f && positionAnimated < 1.0f) {
            if (!this.e0) {
                this.e0 = true;
                if (bp0Var.d) {
                    nm.x1(bp0Var.l1.b);
                }
            }
        } else {
            this.e0 = false;
        }
        zo0Var.invalidate();
    }
}
