package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class zx extends uwa implements vz0 {
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public final Paint d0;
    public final sn e0;
    public boolean f0;
    private final Path g0;
    public final RectF h0;
    public final RectF i0;
    private Path j0;
    public boolean k0;
    public final ay l0;

    public zx(ay ayVar, Context context) {
        super(context, null);
        this.l0 = ayVar;
        this.a0 = new Paint(1);
        this.b0 = new Paint(1);
        this.c0 = new Paint(1);
        this.d0 = new Paint(1);
        new Paint(1);
        this.e0 = new sn(this, 0L, 420L, i63.h);
        this.g0 = new Path();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        float f;
        boolean z4;
        int i2;
        boolean z5;
        ay ayVar = this.l0;
        l lVar = ayVar.O;
        if (this.f0) {
            return;
        }
        float min = Math.min(ayVar.x, 1.0f - ayVar.y);
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - ayVar.M) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = ayVar.y() - nm.M(20.0f);
        if (y < a.getCurrentActionBarHeight() + nm.m && min > 0.95f) {
            z = true;
        } else {
            z = false;
        }
        if (ayVar.J != z) {
            ayVar.J = z;
            ayVar.u();
        }
        float e = this.e0.e(z);
        boolean z6 = ayVar.K;
        int i3 = (e > 0.999f ? 1 : (e == 0.999f ? 0 : -1));
        if (i3 >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z6 != z2) {
            if (i3 >= 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            ayVar.K = z5;
            ayVar.r();
        }
        int Y1 = nm.Y1(Utilities.l(e), y, 0);
        float max = Math.max(1.0f - ayVar.x, ayVar.y) * ayVar.x();
        canvas.save();
        canvas.translate(getWidth() * ayVar.M, max);
        float f2 = Y1;
        int height = getHeight();
        RectF rectF = this.h0;
        rectF.set(0.0f, f2, getWidth(), nm.M(16.0f) + height);
        float f3 = 1.0f - e;
        float M = nm.M(24.0f) * f3;
        int i4 = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        if (i4 < 0) {
            Paint paint2 = this.b0;
            paint2.setColor(0);
            i = 0;
            z3 = z;
            f = 0.0f;
            paint2.setShadowLayer(nm.M(18.0f), 0.0f, -nm.M(3.0f), yle.q1(min * 0.26f, -16777216));
            canvas.drawRoundRect(rectF, M, M, paint2);
        } else {
            z3 = z;
            i = 0;
            f = 0.0f;
        }
        if (M <= f) {
            canvas.clipRect(rectF);
        } else {
            this.g0.rewind();
            this.g0.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas.clipPath(this.g0);
        }
        int backgroundColor = lVar.y0[1].getBackgroundColor();
        Paint paint3 = this.c0;
        paint3.setColor(backgroundColor);
        canvas.drawRect(rectF, paint3);
        paint3.setColor(lVar.y0[i].getBackgroundColor());
        RectF rectF2 = nm.P;
        rectF2.set(rectF);
        rectF2.left = lVar.y0[i].getX();
        canvas.drawRect(rectF2, paint3);
        fv fvVar = lVar.l0;
        if (z3 && nm.M(20.0f) + y <= nm.m + lVar.N0) {
            z4 = true;
        } else {
            z4 = i;
        }
        fvVar.w0 = z4;
        if (e > 0.0f) {
            canvas.save();
            float Y12 = nm.Y1(e, nm.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, Y12);
            lVar.l0.a(y69.v(20.0f, y, 1) - Y12, e, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!nm.n0 && (!lVar.y0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (i4 < 0) {
            if (nm.B(ayVar.v()) < 0.721f) {
                i2 = -1;
            } else {
                i2 = -16777216;
            }
            int f4 = so2.f(e, yle.q1(0.15f, i2), -16777216);
            Paint paint4 = this.d0;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width = getWidth() / 2.0f;
            float M2 = ((nm.M(20.0f) / 2.0f) + f2) - (nm.M(8.0f) * e);
            float Y13 = nm.Y1(e, nm.M(32.0f), nm.M(48.0f)) / 2.0f;
            rectF.set(width - Y13, M2 - nm.M(2.0f), width + Y13, M2 + nm.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int y;
        if (motionEvent.getAction() == 0) {
            float y2 = motionEvent.getY();
            ay ayVar = this.l0;
            if (ayVar.J) {
                y = 0;
            } else {
                y = ayVar.y();
            }
            if (y2 < y) {
                ayVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public RectF getRect() {
        int y;
        ay ayVar = this.l0;
        if (ayVar.J) {
            y = 0;
        } else {
            y = ayVar.y() - nm.M(20.0f);
        }
        float max = Math.max(1.0f - ayVar.x, ayVar.y) * ayVar.x();
        RectF rectF = this.i0;
        rectF.set(0.0f, max + y, getWidth(), getHeight());
        return rectF;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.l0.A();
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        boolean z;
        boolean onNestedPreFling = super.onNestedPreFling(view, f, f2);
        ay ayVar = this.l0;
        l lVar = ayVar.O;
        if (!lVar.T0.w()) {
            k kVar = lVar.y0[0];
            if (kVar.b()) {
                z = !kVar.b.canScrollVertically(-1);
            } else {
                z = false;
            }
            if (z && f2 < -1000.0f) {
                ayVar.a(true);
            } else {
                ayVar.n(false, null);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            yje yjeVar = lVar.T0;
            nm.r(yjeVar.f0);
            yjeVar.z = false;
        }
        this.k0 = true;
        return onNestedPreFling;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        boolean z;
        boolean z2;
        ay ayVar = this.l0;
        l lVar = ayVar.O;
        if (!ayVar.L) {
            if (i2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ayVar.L = z2;
        }
        k kVar = lVar.y0[0];
        if (kVar.b()) {
            z = !kVar.b.canScrollVertically(-1);
        } else {
            z = false;
        }
        if (z && !lVar.T0.w()) {
            iArr[1] = Math.min((int) (ayVar.x() * ayVar.y), i2);
            ayVar.y = Utilities.i(ayVar.y - (i2 / ayVar.x()), 1.0f, 0.0f);
            ayVar.A();
            ayVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        yje yjeVar = lVar.T0;
        nm.r(yjeVar.f0);
        yjeVar.z = false;
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.k0 = false;
        if (i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        ay ayVar = this.l0;
        ayVar.L = false;
        if (!this.k0 && !ayVar.O.T0.w()) {
            if (ayVar.y > 0.25f) {
                ayVar.a(true);
            } else {
                ayVar.n(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.f0 != z) {
            this.f0 = z;
            invalidate();
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        nm.Z1(f, rectF2, rectF, rectF2);
        ay ayVar = this.l0;
        l lVar = ayVar.O;
        float min = Math.min(ayVar.x, 1.0f - ayVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - ayVar.M) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float Y1 = nm.Y1(f, nm.M(16.0f), nm.M(18.0f));
        int i = 0;
        int v0 = yle.v0(null, yle.X5, false);
        Paint paint2 = this.c0;
        paint2.setColor(v0);
        this.j0.rewind();
        this.j0.addRoundRect(rectF2, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.j0, paint2);
        if (getChildCount() == 1) {
            if (ayVar.J) {
                canvas.save();
                canvas.clipPath(this.j0);
                canvas.translate(0.0f, rectF2.top);
                lVar.l0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float V1 = nm.V1(1.0f, 0.99f, f);
            float f4 = V1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(V1, V1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.j0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / V1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            float f6 = (-ayVar.y()) + rectF2.top;
            if (ayVar.J) {
                i = lVar.l0.getMeasuredHeight();
            }
            canvas.translate(0.0f, (i * f3) + f6);
            childAt.draw(canvas);
            canvas.restore();
        }
        return Y1;
    }
}
