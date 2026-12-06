package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class zx0 extends kua implements iz0 {
    public final Paint T;
    public boolean U;
    public final RectF V;
    private final Path W;
    public final ay0 a0;

    public zx0(ay0 ay0Var, Context context) {
        super(context, null);
        this.a0 = ay0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.T = new Paint(1);
        this.V = new RectF();
        this.W = new Path();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.a7));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.u8));
        hashSet.add(Integer.valueOf(svb.G8));
        hashSet.add(Integer.valueOf(svb.E8));
        hashSet.add(Integer.valueOf(svb.F8));
        hashSet.add(Integer.valueOf(svb.I5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        float f;
        ay0 ay0Var = this.a0;
        v58 v58Var = ay0Var.u0;
        Rect rect = ay0Var.n;
        Rect rect2 = ay0Var.h;
        if (!this.U) {
            int visibility = v58Var.getVisibility();
            Paint paint2 = this.T;
            if (visibility != 0) {
                float f2 = ay0Var.h0;
                if (f2 < 1.0f && f2 > 0.0f) {
                    paint2.setColor(svb.r1(ay0Var.S0, ay0Var.T));
                    int i = rect2.left;
                    if (i > 0) {
                        canvas.drawRect(0.0f, 0.0f, i, getHeight(), paint2);
                    }
                    if (rect2.top > 0) {
                        canvas.drawRect(0.0f, 0.0f, getWidth(), rect2.top, paint2);
                    }
                    if (rect2.bottom > 0) {
                        canvas.drawRect(0.0f, getHeight() - rect2.bottom, getWidth(), getHeight(), paint2);
                    }
                    if (rect2.right > 0) {
                        canvas.drawRect(getWidth() - rect2.right, 0.0f, getWidth(), getHeight(), paint2);
                    }
                }
            }
            if (ay0Var.w != null && !ul.Q1()) {
                canvas.save();
                canvas.translate((1.0f - ay0Var.h0) * rect.left, 0.0f);
                yy0 yy0Var = ay0Var.w;
                int W1 = ul.W1(ay0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
                getHeight();
                yy0Var.a(canvas, true, false, W1, 1.0f - ay0Var.h0);
                canvas.translate((1.0f - ay0Var.h0) * (-rect.left), 0.0f);
                z = true;
            } else {
                z = false;
            }
            super.dispatchDraw(canvas);
            if (z) {
                canvas.restore();
            }
            if (v58Var.getVisibility() != 0) {
                paint2.setColor(svb.r1(ay0Var.S0, ay0Var.T));
                int i2 = rect2.left;
                if (i2 > 0) {
                    paint = paint2;
                    canvas.drawRect(0.0f, 0.0f, (1.0f - ay0Var.h0) * i2, getHeight(), paint);
                } else {
                    paint = paint2;
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - ay0Var.h0) * rect2.top, paint);
                }
                if (rect2.bottom > 0) {
                    float height = getHeight();
                    float f3 = rect2.bottom;
                    wx0 wx0Var = ay0Var.n0;
                    if (wx0Var != null && wx0Var.getTotalHeight() > 0) {
                        f = 1.0f;
                    } else {
                        f = 1.0f - ay0Var.h0;
                    }
                    canvas.drawRect(0.0f, height - (f3 * f), getWidth(), getHeight(), paint);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(ez6.B(1.0f, ay0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cz0 cz0Var;
        ay0 ay0Var = this.a0;
        Rect rect = ay0Var.n;
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            cz0Var = launchActivity.O();
        } else {
            cz0Var = null;
        }
        if (cz0Var != null && rect != null) {
            int i = (int) ((1.0f - ay0Var.h0) * ((int) cz0Var.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !ul.Q1()) {
                return cz0Var.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float T1;
        ay0 ay0Var = this.a0;
        Rect rect = ay0Var.n;
        Paint paint = ay0Var.P;
        xx0 xx0Var = ay0Var.Y;
        Drawable drawable = ay0Var.a0;
        if (this.U) {
            return;
        }
        super.draw(canvas);
        if (ul.Q1()) {
            f = 0.0f;
        } else {
            f = ay0Var.c;
        }
        paint.setColor(ay0Var.a);
        paint.setAlpha((int) ((1.0f - ay0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean Q1 = ul.Q1();
        rx0 rx0Var = ay0Var.x;
        if (Q1) {
            T1 = ul.T1(rx0Var.getTranslationY() + ul.M(12.0f), ul.m / 2.0f, ay0Var.c);
        } else {
            T1 = ul.T1(rx0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + ul.m, f) + ul.M(12.0f);
        }
        canvas.scale(f2, f2, getWidth() / 2.0f, T1);
        canvas.drawLine((getWidth() / 2.0f) - ul.M(16.0f), T1, (getWidth() / 2.0f) + ul.M(16.0f), T1, paint);
        canvas.restore();
        drawable.setAlpha((int) (xx0Var.getAlpha() * 255.0f));
        float translationY = xx0Var.getTranslationY() + xx0Var.getY() + xx0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        ay0 ay0Var = this.a0;
        if (view == ay0Var.x && ay0Var.j0 && ay0Var.l0 > 0 && ay0Var.k0 > 0) {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + ul.W1(ay0Var.i0, ay0Var.k0, view.getWidth()), view.getY() + ul.W1(ay0Var.i0, ay0Var.l0, view.getHeight()));
            z = true;
        } else {
            z = false;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public RectF getRect() {
        rx0 rx0Var = this.a0.x;
        RectF rectF = this.V;
        rectF.set(rx0Var.getLeft(), rx0Var.getTranslationY() + ul.M(24.0f), rx0Var.getRight(), getHeight());
        return rectF;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new tz((byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        boolean z;
        ay0 ay0Var = this.a0;
        Paint paint = ay0Var.V;
        Paint paint2 = ay0Var.R;
        rx0 rx0Var = ay0Var.x;
        if (!this.U) {
            super.onDraw(canvas);
            if (ay0Var.u0.getVisibility() != 0) {
                canvas.save();
                yy0 yy0Var = ay0Var.w;
                float f = 1.0f;
                if (yy0Var != null) {
                    int width = getWidth();
                    getHeight();
                    canvas2 = canvas;
                    yy0Var.a(canvas2, false, false, width, 1.0f - ay0Var.h0);
                } else {
                    canvas2 = canvas;
                }
                if (!ay0Var.X) {
                    int w0 = svb.w0(svb.d6, ay0Var.G);
                    paint2.setColor(w0);
                    ay0Var.E.setFlickerViewColor(w0);
                    uw uwVar = ay0Var.Z0;
                    if (uwVar != null) {
                        if (ul.B(paint2.getColor()) <= 0.721f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        uwVar.b(z, false);
                        ay0Var.Z0.setBackgroundColor(paint2.getColor());
                    }
                }
                RectF rectF = ul.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawRect(rectF, ay0Var.Q);
                cz0 cz0Var = ay0Var.s;
                if (cz0Var != null) {
                    i = (int) cz0Var.H;
                } else {
                    i = 0;
                }
                paint.setColor(ay0Var.S);
                float M = ul.M(16.0f);
                if (!ul.Q1()) {
                    f = 1.0f - ay0Var.c;
                }
                float f2 = M * f;
                rectF.set(ul.W1(ay0Var.h0, rx0Var.getLeft(), 0), ul.T1(rx0Var.getTranslationY(), 0.0f, ay0Var.c), rx0Var.getRight(), rx0Var.getTranslationY() + ul.M(24.0f) + f2);
                canvas2.drawRoundRect(rectF, f2, f2, paint);
                int left = rx0Var.getLeft();
                rectF.set(ul.W1(ay0Var.h0, left, 0), rx0Var.getTranslationY() + ul.M(24.0f), ul.W1(ay0Var.h0, rx0Var.getRight(), getWidth()), getHeight() - i);
                canvas2.drawRect(rectF, paint2);
                canvas2.restore();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ay0 ay0Var = this.a0;
        rx0 rx0Var = ay0Var.x;
        if (motionEvent.getAction() == 0 && (motionEvent.getY() <= ul.T1(rx0Var.getTranslationY() + ul.M(24.0f), 0.0f, ay0Var.c) || motionEvent.getX() > rx0Var.getRight() || motionEvent.getX() < rx0Var.getLeft())) {
            ay0Var.m(true);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setDrawingFromOverlay(boolean z) {
        if (this.U != z) {
            this.U = z;
            invalidate();
            ay0 ay0Var = this.a0;
            ay0Var.L();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null && ay0Var.f0) {
                launchActivity.D0(ay0Var.T);
            }
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        ay0 ay0Var = this.a0;
        Paint paint = ay0Var.R;
        zx0 zx0Var = ay0Var.f;
        xx0 xx0Var = ay0Var.Y;
        nvb nvbVar = ay0Var.G;
        if (xx0Var != null && zx0Var != null) {
            try {
                if (ay0Var.E != null && paint != null) {
                    if (!ay0Var.W) {
                        int i = ay0Var.w0;
                        if (i < 0) {
                            i = svb.d6;
                        }
                        int w02 = svb.w0(i, nvbVar);
                        int i2 = ay0Var.S;
                        if (w02 != i2) {
                            ay0Var.S = w02;
                            if ((xx0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) xx0Var.getBackground()).getColor() == i2) {
                                xx0Var.setBackgroundColor(ay0Var.S);
                            }
                        }
                    }
                    if (ay0Var.J0 && ay0Var.n0 != null && (w0 = svb.w0(svb.a7, nvbVar)) != ay0Var.T) {
                        ay0Var.D(w0, false);
                        ay0Var.J0 = true;
                    }
                    if (ay0Var.a == ay0Var.b) {
                        int x0 = svb.x0(null, svb.xj, false);
                        ay0Var.b = x0;
                        ay0Var.a = x0;
                    }
                    int color = paint.getColor();
                    if (!ay0Var.W) {
                        color = (((((((((((color * 31) + svb.w0(svb.G6, nvbVar)) * 31) + svb.w0(svb.u8, nvbVar)) * 31) + svb.w0(svb.G8, nvbVar)) * 31) + svb.w0(svb.E8, nvbVar)) * 31) + svb.w0(svb.F8, nvbVar)) * 31) + svb.w0(svb.I5, nvbVar);
                    }
                    if (!ay0Var.K0 || color != ay0Var.L0) {
                        ay0Var.K0 = true;
                        ay0Var.L0 = color;
                        ay0Var.F();
                    }
                    ay0Var.J();
                    zx0Var.invalidate();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        ay0 ay0Var = this.a0;
        rx0 rx0Var = ay0Var.x;
        RectF rectF3 = this.V;
        rectF3.set(rx0Var.getLeft(), rx0Var.getTranslationY() + ul.M(24.0f), rx0Var.getRight(), getHeight());
        ul.c2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.W.rewind();
        float M = ul.M(16.0f);
        float f3 = 1.0f;
        if (!ul.Q1()) {
            f3 = 1.0f - ay0Var.c;
        }
        float T1 = ul.T1(M * f3, ul.M(18.0f), f);
        this.W.addRoundRect(rectF2, T1, T1, Path.Direction.CW);
        canvas.clipPath(this.W);
        canvas.drawPaint(ay0Var.R);
        if (rx0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * ul.M(51.0f)) + Math.max(rx0Var.getY(), rectF2.top));
            rx0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return T1;
    }
}
