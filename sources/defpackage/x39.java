package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
public final class x39 extends Drawable implements Animator.AnimatorListener {
    public static final RectF c0 = new RectF();
    public static final Rect d0 = new Rect();
    public static final int[] e0 = new int[2];
    public static final qn f0 = new qn("openFactor", (byte) 11);
    public static final qn g0 = new qn("openFactor", (byte) 12);
    public final bd2 E;
    public final s67 F;
    public float G;
    public Bitmap J;
    public BitmapShader K;
    public Paint M;
    public am0 Q;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public c31 X;
    public float Y;
    public float Z;
    public final y39 a;
    public final d29 b;
    public final LinearGradient f;
    public final u39[] x;
    public final Drawable y;
    public final Paint c = new Paint(1);
    public final Matrix d = new Matrix();
    private final Path e = new Path();
    public final RectF h = new RectF();
    public final RectF n = new RectF();
    public final RectF r = new RectF();
    public final RectF s = new RectF();
    public final RectF w = new RectF();
    public float H = 0.0f;
    public float I = 0.0f;
    public final Matrix L = new Matrix();
    public boolean N = false;
    public boolean O = false;
    public boolean P = false;
    public boolean R = true;
    public int S = -1;
    public final ObjectAnimator a0 = ObjectAnimator.ofFloat(this, f0, 1.0f).setDuration(560L);
    public final ObjectAnimator b0 = ObjectAnimator.ofFloat(this, g0, 1.0f).setDuration(240L);

    public x39(y39 y39Var, bd2 bd2Var, ArrayList arrayList, d29 d29Var) {
        this.b = d29Var;
        this.a = y39Var;
        this.E = bd2Var;
        this.F = bd2Var.getMessageObject();
        this.x = new u39[Math.min(5, arrayList.size())];
        int i = 0;
        while (true) {
            u39[] u39VarArr = this.x;
            if (i < u39VarArr.length) {
                u39VarArr[i] = new u39(this, ((Long) arrayList.get(i)).longValue());
                i++;
            } else {
                this.c.setStyle(Paint.Style.FILL);
                Drawable mutate = y39Var.getContext().getDrawable(2131232690).mutate();
                this.y = mutate;
                bd2Var.setHideSideButtonByQuickShare(true);
                y39Var.performHapticFeedback(3, 1);
                int v0 = brb.v0(brb.G8, this.E.getResourcesProvider());
                mutate.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.Ke, false), PorterDuff.Mode.MULTIPLY));
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(100.0f), new int[]{v0, 16777215 & v0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.f = linearGradient;
                this.c.setShader(linearGradient);
                ObjectAnimator objectAnimator = this.a0;
                LinearInterpolator linearInterpolator = w39.b;
                objectAnimator.setInterpolator(linearInterpolator);
                this.a0.addListener(this);
                this.b0.setInterpolator(linearInterpolator);
                this.b0.addListener(this);
                hm.j2(new nk7(this, (byte) 26), 15.0f);
                return;
            }
        }
    }

    public static float b(float f, float f2, float f3, float f4) {
        return (float) Math.toDegrees((float) Math.atan2(f4 - f2, f3 - f));
    }

    public static PointF g(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        float f7 = f4 - f;
        float f8 = f5 - f2;
        float sqrt = (float) Math.sqrt(Math.pow(f8, 2.0d) + Math.pow(f7, 2.0d));
        if (sqrt <= f3 + f6 && sqrt >= Math.abs(f3 - f6)) {
            float f9 = f3 * f3;
            float f10 = ((sqrt * sqrt) + (f9 - (f6 * f6))) / (2.0f * sqrt);
            float sqrt2 = (float) Math.sqrt(f9 - (f10 * f10));
            float d = ow6.d(f10, f7, sqrt, f);
            float d2 = ow6.d(f10, f8, sqrt, f2);
            float f11 = (f8 * sqrt2) / sqrt;
            float f12 = d + f11;
            float f13 = (sqrt2 * f7) / sqrt;
            float f14 = d2 - f13;
            float f15 = d - f11;
            float f16 = d2 + f13;
            if (f12 != f15 && f12 < f15) {
                if (z) {
                    return new PointF(f12, f14);
                }
                return new PointF(f15, f16);
            } else if (f14 > f16) {
                return new PointF(f12, f14);
            } else {
                return new PointF(f15, f16);
            }
        }
        return null;
    }

    public static float h(float f, float f2, float f3) {
        return te4.A(f2, f, f3, f);
    }

    public static v39 j(Interpolator interpolator, int i, int i2, int i3, boolean z) {
        float f = i3;
        return new v39(z, i / f, i2 / f, interpolator);
    }

    public static float k(float f) {
        if (f <= 0.0f) {
            return f + 180.0f;
        }
        return f - 180.0f;
    }

    public final void a(Path path, RectF rectF, float f, float f2, boolean z, boolean z2) {
        float f3 = f2 - f;
        if (z) {
            if (f3 > 0.0f) {
                f3 -= 360.0f;
            }
        } else if (f3 < 0.0f) {
            f3 += 360.0f;
        }
        if (Math.abs(f3) > 270.0f && z2) {
            this.R = false;
        }
        path.arcTo(rectF, f, f3);
    }

    public final void c() {
        double sqrt;
        boolean z;
        float f;
        float interpolation = 1.0f - w39.p.getInterpolation(this.H);
        RectF rectF = this.n;
        RectF rectF2 = this.h;
        rectF.set(rectF2);
        rectF.offset(0.0f, -((w39.h.getInterpolation(this.H) - w39.i.getInterpolation(this.H)) * hm.L(13.0f)));
        float h = h(rectF.height(), (hm.L(2.0f) * interpolation) + hm.L(i0f.a), w39.l.getInterpolation(this.H)) / 2.0f;
        v39 v39Var = w39.m;
        float h2 = h(rectF.width(), (hm.L(10.0f) * interpolation) + i(), v39Var.getInterpolation(this.H));
        float f2 = h * 2.0f;
        float max = Math.max(h2, f2);
        float interpolation2 = (v39Var.getInterpolation(this.H) * Math.min(hm.L(-12.0f) + this.G, (max - Math.max(rectF.width(), f2)) / 2.0f)) + rectF2.centerX() + h;
        float interpolation3 = ((rectF2.bottom - h) - 1.0f) - (w39.n.getInterpolation(this.H) * ((hm.L(6.0f) * interpolation) + hm.L(38.0f)));
        RectF rectF3 = this.r;
        rectF3.left = interpolation2 - max;
        rectF3.top = interpolation3 - h;
        rectF3.right = interpolation2;
        rectF3.bottom = interpolation3 + h;
        if (this.R && !this.N) {
            float h3 = h(hm.L(5.0f), hm.L(3.0f), w39.o.getInterpolation(this.H));
            float f3 = rectF3.bottom + h3;
            double width = (rectF.width() / 2.0f) + h3;
            double abs = Math.abs(f3 - rectF.centerY());
            if (width <= abs) {
                sqrt = 0.0d;
            } else {
                sqrt = Math.sqrt((width * width) - (abs * abs));
            }
            float f4 = (float) sqrt;
            float centerX = rectF.centerX() - f4;
            boolean z2 = true;
            if (centerX < (rectF3.height() / 2.0f) + rectF3.left) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                PointF g = g(rectF.centerX(), rectF.centerY(), (rectF.height() / 2.0f) + h3, (rectF3.height() / 2.0f) + rectF3.left, rectF3.centerY(), (rectF3.height() / 2.0f) + h3, true);
                if (g != null) {
                    centerX = g.x;
                    f3 = g.y;
                } else {
                    this.R = false;
                }
            }
            RectF rectF4 = this.s;
            rectF4.set(centerX - h3, f3 - h3, centerX + h3, f3 + h3);
            float f5 = rectF3.bottom + h3;
            float centerX2 = rectF.centerX() + f4;
            if (centerX2 <= rectF3.right - (rectF3.height() / 2.0f)) {
                z2 = false;
            }
            if (z2) {
                PointF g2 = g(rectF.centerX(), rectF.centerY(), (rectF.height() / 2.0f) + h3, rectF3.right - (rectF3.height() / 2.0f), rectF3.centerY(), (rectF3.height() / 2.0f) + h3, false);
                if (g2 != null) {
                    centerX2 = g2.x;
                    f5 = g2.y;
                } else {
                    this.R = false;
                }
            }
            RectF rectF5 = this.w;
            rectF5.set(centerX2 - h3, f5 - h3, centerX2 + h3, f5 + h3);
            float abs2 = Math.abs(rectF4.centerX() - rectF5.centerX());
            float abs3 = Math.abs(rectF4.centerY() - rectF5.centerY());
            if (Math.sqrt((abs3 * abs3) + (abs2 * abs2)) <= (rectF5.width() + rectF4.width()) / 2.0f && this.R) {
                this.R = false;
            }
            if (this.R) {
                Path path = this.e;
                path.reset();
                float b = b(rectF.centerX(), rectF.centerY(), rectF5.centerX(), rectF5.centerY());
                float b2 = b(rectF.centerX(), rectF.centerY(), rectF4.centerX(), rectF4.centerY());
                a(path, rectF, b, b2, false, false);
                float f6 = -90.0f;
                if (z) {
                    f = b(rectF4.centerX(), rectF4.centerY(), (rectF3.height() / 2.0f) + rectF3.left, rectF3.centerY());
                } else {
                    f = -90.0f;
                }
                float k = k(b2);
                float f7 = f;
                a(path, rectF4, k, f7, true, true);
                if (!z) {
                    path.lineTo((rectF3.height() / 2.0f) + rectF3.left, rectF3.bottom);
                }
                float f8 = rectF3.left;
                float f9 = rectF3.bottom;
                RectF rectF6 = c0;
                rectF6.set(f8, rectF3.top, rectF3.height() + f8, f9);
                a(path, rectF6, k(f7), -90.0f, false, false);
                path.lineTo(rectF3.right - (rectF3.height() / 2.0f), rectF3.top);
                if (z2) {
                    f6 = b(rectF5.centerX(), rectF5.centerY(), rectF3.right - (rectF3.height() / 2.0f), rectF3.centerY());
                }
                rectF6.set(rectF3.right - rectF3.height(), rectF3.top, rectF3.right, rectF3.bottom);
                a(path, rectF6, -90.0f, k(f6), false, false);
                if (!z2) {
                    path.lineTo(rectF5.centerX(), rectF3.bottom);
                }
                a(path, rectF5, f6, k(b), true, true);
                path.close();
            }
        }
    }

    public final void d() {
        this.b0.start();
        this.P = true;
        if (this.N && !this.U) {
            am0 am0Var = new am0(new ez7(this, (byte) 27));
            this.Q = am0Var;
            RectF rectF = this.r;
            am0Var.b((int) rectF.width(), (int) (rectF.height() + hm.L(30.0f)), 4.0f, hm.L(10.0f));
        }
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        f(canvas, false, 255);
    }

    public final void e() {
        u39[] u39VarArr;
        this.E.setHideSideButtonByQuickShare(false);
        if (!this.U) {
            this.U = true;
            Bitmap bitmap = this.J;
            if (bitmap != null) {
                bitmap.recycle();
            }
            am0 am0Var = this.Q;
            if (am0Var != null) {
                am0Var.a();
            }
            for (u39 u39Var : this.x) {
                am0 am0Var2 = u39Var.f;
                if (am0Var2 != null) {
                    am0Var2.a();
                }
                am0 am0Var3 = u39Var.e;
                if (am0Var3 != null) {
                    am0Var3.a();
                }
            }
        }
    }

    public final void f(android.graphics.Canvas r32, boolean r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x39.f(android.graphics.Canvas, boolean, int):void");
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    public final int i() {
        return hm.L((53 * this.x.length) + 7);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ObjectAnimator objectAnimator = this.a0;
        d29 d29Var = this.b;
        if (animator == objectAnimator) {
            this.E.setHideSideButtonByQuickShare(false);
            this.N = true;
            invalidateSelf();
            if (this.O) {
                d29Var.run();
            }
        } else if (animator == this.b0) {
            this.O = true;
            invalidateSelf();
            c31 c31Var = this.X;
            if (c31Var != null) {
                c31Var.a.setVisibility(0);
            }
            if (this.N) {
                d29Var.run();
            }
        }
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override
    public final void onAnimationStart(Animator animator) {
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
