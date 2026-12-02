package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class xn0 extends woc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final e8a e0;
    public final stb f0;
    public final xo0 g0;
    public final ao0 h0;

    public xn0(ao0 ao0Var, Context context, e8a e8aVar, stb stbVar, xo0 xo0Var) {
        super(context, null);
        this.h0 = ao0Var;
        this.e0 = e8aVar;
        this.f0 = stbVar;
        this.g0 = xo0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = ol.P1();
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        if (this.h0.h1.getCurrentPosition() == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        float f;
        ao0 ao0Var = this.h0;
        xn0 xn0Var = ao0Var.h1;
        int v0 = xtb.v0(xtb.h5, this.f0);
        Paint paint = this.a0;
        paint.setColor(v0);
        if (this.b0) {
            int i3 = -ol.M(16.0f);
            xo0 xo0Var = this.g0;
            int i4 = xo0Var.j2;
            if (xo0Var.k1.getVisibility() == 0) {
                i = ol.M(16.0f) + ol.m;
            } else {
                i = 0;
            }
            int M = ol.M(10.0f) + Math.max(i3, i4 - i);
            e8a e8aVar = this.e0;
            int i5 = e8aVar.k2;
            if (e8aVar.d2.c == 1.0f) {
                i2 = ol.m;
            } else {
                i2 = 0;
            }
            int max = Math.max(0, i5 - i2);
            float abs = Math.abs(M - max);
            if (xn0Var.getCurrentPosition() == 0) {
                float positionAnimated = xn0Var.getPositionAnimated() * abs;
                if (M < max) {
                    f = M + positionAnimated;
                } else {
                    f = M - positionAnimated;
                }
            } else {
                float positionAnimated2 = (1.0f - xn0Var.getPositionAnimated()) * abs;
                if (max < M) {
                    f = max + positionAnimated2;
                } else {
                    f = max - positionAnimated2;
                }
            }
            int i6 = (int) f;
            float M2 = ol.M(14.0f);
            RectF rectF = ol.P;
            rectF.set(0.0f, i6, getWidth(), ol.M(8.0f) + getHeight());
            canvas.drawRoundRect(rectF, M2, M2, paint);
            canvas.save();
            this.W.rewind();
            this.W.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.W);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        if (this.d0 || ao0Var.j1) {
            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final float getAvailableTranslationX() {
        if (!this.d0 && !this.h0.j1) {
            return super.getAvailableTranslationX();
        }
        return getMeasuredWidth();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = this.c0;
        boolean z3 = this.h0.d;
        if (z2 != z3) {
            this.c0 = z3;
            if (z3) {
                this.e0.Z0(true);
            }
        }
    }

    @Override
    public final void t() {
        this.b0 = false;
        this.h0.h1.invalidate();
    }

    @Override
    public final void v(boolean z) {
        ao0 ao0Var = this.h0;
        xn0 xn0Var = ao0Var.h1;
        float positionAnimated = xn0Var.getPositionAnimated();
        if (positionAnimated > 0.0f && positionAnimated < 1.0f) {
            if (!this.b0) {
                this.b0 = true;
                if (ao0Var.d) {
                    ol.u1(ao0Var.i1.b);
                }
            }
        } else {
            this.b0 = false;
        }
        xn0Var.invalidate();
    }
}
