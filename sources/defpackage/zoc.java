package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.widget.FrameLayout;
public final class zoc extends FrameLayout {
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public float R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public float W;
    public float a;
    public float a0;
    public float b;
    public float b0;
    public float c;
    public boolean c0;
    public float d;
    public boolean d0;
    public boolean e;
    public ValueAnimator e0;
    public int f;
    public final me0 f0;
    public ValueAnimator g0;
    public int h;
    public final y1c h0;
    public View.OnClickListener i0;
    public yoc j0;
    public long k0;
    public WindowInsets n;
    public final float r;
    final Path s;
    public final RectF w;
    public final Paint x;
    public final Drawable y;

    public zoc(Activity activity) {
        super(activity);
        this.s = new Path();
        this.w = new RectF();
        new Paint(1);
        Paint paint = new Paint(1);
        this.x = paint;
        this.E = -1.0f;
        this.F = -1.0f;
        this.K = 0.0f;
        this.L = 0.0f;
        this.R = -1.0f;
        this.S = true;
        this.f0 = new me0(this, (byte) 17);
        this.h0 = new y1c(this, (byte) 11);
        this.r = ViewConfiguration.get(activity).getScaledTouchSlop();
        setOutlineProvider(new ol0(this, (byte) 8));
        setClipToOutline(true);
        paint.setColor(yn2.o(-16777216, 102));
        this.y = activity.getDrawable(2131230925);
    }

    public final void a() {
        f();
        float f = this.V;
        if (f >= 0.0f && !this.P) {
            e(f, this.W, getMeasuredWidth(), getMeasuredHeight(), true);
            this.V = -1.0f;
            this.W = -1.0f;
        }
    }

    public final void b() {
        WindowInsets windowInsets;
        float systemWindowInsetTop;
        WindowInsets windowInsets2;
        float systemWindowInsetBottom;
        if (getMeasuredWidth() > 0 && this.E < 0.0f) {
            ViewParent parent = getParent();
            if (parent == null) {
                return;
            }
            if (this.n == null) {
                systemWindowInsetTop = 0.0f;
            } else {
                systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.I;
            }
            if (this.n == null) {
                systemWindowInsetBottom = 0.0f;
            } else {
                systemWindowInsetBottom = windowInsets2.getSystemWindowInsetBottom() + this.J;
            }
            View view = (View) parent;
            this.V = (getTranslationX() - this.G) / (((view.getMeasuredWidth() - this.G) - this.H) - getMeasuredWidth());
            this.W = (getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop) - getMeasuredHeight());
            this.V = Math.max(0.0f, Math.min(1.0f, this.V));
            this.W = Math.max(0.0f, Math.min(1.0f, this.W));
            return;
        }
        this.V = -1.0f;
        this.W = -1.0f;
    }

    public final void c(boolean z, boolean z2) {
        zoc zocVar;
        zoc zocVar2;
        if (getMeasuredWidth() <= 0 || getVisibility() != 0) {
            z2 = false;
        }
        float f = 1.0f;
        if (!z2) {
            if (this.N != z) {
                this.N = z;
                this.O = z;
                if (!z) {
                    f = 0.0f;
                }
                this.K = f;
                requestLayout();
                invalidateOutline();
            }
        } else if (this.P) {
            this.O = z;
        } else {
            boolean z3 = this.N;
            if (z) {
                if (!z3) {
                    this.N = true;
                    this.O = z;
                    f();
                    float f2 = this.E;
                    if (f2 >= 0.0f) {
                        zocVar2 = this;
                        zocVar2.e(f2, this.F, (int) (getMeasuredWidth() * 0.23f), (int) (getMeasuredHeight() * 0.23f), false);
                    } else {
                        zocVar2 = this;
                    }
                    zocVar2.N = false;
                    zocVar2.P = true;
                    float translationX = zocVar2.getTranslationX();
                    float translationY = zocVar2.getTranslationY();
                    zocVar2.setTranslationX(0.0f);
                    zocVar2.setTranslationY(0.0f);
                    zocVar2.invalidate();
                    ValueAnimator valueAnimator = zocVar2.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(zocVar2.K, 1.0f);
                    zocVar2.e0 = ofFloat;
                    ofFloat.addUpdateListener(zocVar2.f0);
                    zocVar2.e0.setDuration(300L);
                    zocVar2.e0.start();
                    zocVar2.animate().setListener(null).cancel();
                    ViewPropertyAnimator duration = zocVar2.animate().scaleX(0.23f).scaleY(0.23f).translationX(translationX - ((zocVar2.getMeasuredWidth() - (zocVar2.getMeasuredWidth() * 0.23f)) / 2.0f)).translationY(translationY - ((zocVar2.getMeasuredHeight() - (zocVar2.getMeasuredHeight() * 0.23f)) / 2.0f)).alpha(1.0f).setStartDelay(0L).setDuration(300L);
                    q53 q53Var = q53.f;
                    duration.setInterpolator(q53Var).setListener(new y94(zocVar2, translationX, translationY, (byte) 1)).setInterpolator(q53Var).start();
                    return;
                }
                zocVar = this;
            } else {
                zocVar = this;
                if (z3) {
                    zocVar.O = z;
                    float translationX2 = zocVar.getTranslationX();
                    float translationY2 = zocVar.getTranslationY();
                    zocVar.f();
                    zocVar.N = false;
                    zocVar.P = true;
                    zocVar.requestLayout();
                    zocVar.animate().setListener(null).cancel();
                    zocVar.getViewTreeObserver().addOnPreDrawListener(new xoc(zocVar, translationX2, translationY2));
                    return;
                }
                f = 0.0f;
            }
            zocVar.K = f;
            zocVar.N = z;
            zocVar.O = z;
            zocVar.requestLayout();
        }
    }

    public final void d(float f, float f2) {
        ViewParent parent = getParent();
        if (this.N && parent != null && ((View) parent).getMeasuredWidth() <= 0 && getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
            e(f, f2, getMeasuredWidth(), getMeasuredHeight(), true);
            return;
        }
        this.E = f;
        this.F = f2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zoc zocVar;
        if (this.a0 >= 0.0f) {
            if (!this.d0) {
                animate().setListener(null).cancel();
            }
            setTranslationX(this.a0);
            setTranslationY(this.b0);
            if (!this.d0) {
                setScaleX(1.0f);
                setScaleY(1.0f);
                setAlpha(1.0f);
            }
            this.a0 = -1.0f;
            this.b0 = -1.0f;
        }
        if (this.E >= 0.0f && this.N && getMeasuredWidth() > 0) {
            zocVar = this;
            zocVar.e(this.E, this.F, getMeasuredWidth(), getMeasuredHeight(), false);
            zocVar.E = -1.0f;
            zocVar.F = -1.0f;
        } else {
            zocVar = this;
        }
        super.dispatchDraw(canvas);
        if (!zocVar.P) {
            boolean z = zocVar.N;
            boolean z2 = zocVar.O;
            if (z != z2) {
                zocVar.c(z2, true);
            }
        }
        int measuredWidth = zocVar.getMeasuredWidth() >> 1;
        int measuredHeight = zocVar.getMeasuredHeight() - ((int) ((gl.M(18.0f) * 1.0f) / zocVar.getScaleY()));
        canvas.save();
        float f = measuredWidth;
        float f2 = measuredHeight;
        canvas.scale((1.0f / zocVar.getScaleX()) * zocVar.K * zocVar.L, (1.0f / zocVar.getScaleY()) * zocVar.K * zocVar.L, f, f2);
        canvas.drawCircle(f, f2, gl.M(14.0f), zocVar.x);
        Drawable drawable = zocVar.y;
        drawable.setBounds(pp1.A(2, measuredWidth, drawable), pp1.y(2, measuredHeight, drawable), pp1.w(2, measuredWidth, drawable), pp1.i(2, measuredHeight, drawable));
        drawable.draw(canvas);
        canvas.restore();
        if (zocVar.P) {
            zocVar.invalidate();
        }
    }

    public final void e(float f, float f2, int i, int i2, boolean z) {
        WindowInsets windowInsets;
        float systemWindowInsetTop;
        WindowInsets windowInsets2;
        long j;
        ViewParent parent = getParent();
        if (parent != null && this.N && !this.P && this.S) {
            float f3 = 0.0f;
            if (this.n == null) {
                systemWindowInsetTop = 0.0f;
            } else {
                systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.I;
            }
            if (this.n != null) {
                f3 = windowInsets2.getSystemWindowInsetBottom() + this.J;
            }
            View view = (View) parent;
            float A = of4.A((view.getMeasuredWidth() - this.G) - this.H, i, f, this.G);
            float A2 = of4.A((view.getMeasuredHeight() - f3) - systemWindowInsetTop, i2, f2, systemWindowInsetTop);
            if (z) {
                animate().setListener(null).cancel();
                ViewPropertyAnimator alpha = animate().scaleX(1.0f).scaleY(1.0f).translationX(A).translationY(A2).alpha(1.0f);
                if (this.M) {
                    j = 0;
                } else {
                    j = 150;
                }
                alpha.setStartDelay(j).setDuration(150L).setInterpolator(q53.f).start();
                return;
            }
            if (!this.T) {
                animate().setListener(null).cancel();
                setScaleX(1.0f);
                setScaleY(1.0f);
                animate().alpha(1.0f).setDuration(150L).start();
            }
            setTranslationX(A);
            setTranslationY(A2);
        }
    }

    public final void f() {
        int M;
        float f = 16.0f;
        this.G = gl.M(16.0f);
        this.H = gl.M(16.0f);
        if (this.M) {
            M = gl.M(60.0f);
        } else {
            M = gl.M(16.0f);
        }
        this.I = M;
        if (this.M) {
            f = 100.0f;
        }
        this.J = gl.M(f) + this.U;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.Q = false;
        if (this.N) {
            size = (int) (size * 0.23f);
            size2 = (int) (size2 * 0.23f);
            this.Q = true;
        } else if (!this.c0) {
            setTranslationX(0.0f);
            setTranslationY(0.0f);
        }
        yoc yocVar = this.j0;
        if (yocVar != null) {
            float f = this.K;
            ((bpc) yocVar).b.e0.d(this.Q, f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        if (getMeasuredHeight() != this.f && getMeasuredWidth() != this.h) {
            this.s.reset();
            RectF rectF = this.w;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.s.addRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), Path.Direction.CW);
            this.s.toggleInverseFillType();
        }
        this.f = getMeasuredHeight();
        this.h = getMeasuredWidth();
        f();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zoc.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCornerRadius(float f) {
        this.R = f;
        invalidateOutline();
    }

    public void setDelegate(yoc yocVar) {
        this.j0 = yocVar;
    }

    public void setInsets(WindowInsets windowInsets) {
        this.n = windowInsets;
    }

    public void setIsActive(boolean z) {
        this.S = z;
    }

    public void setOnTapListener(View.OnClickListener onClickListener) {
        this.i0 = onClickListener;
    }

    public void setRelativePosition(zoc zocVar) {
        WindowInsets windowInsets;
        float systemWindowInsetTop;
        WindowInsets windowInsets2;
        float systemWindowInsetBottom;
        ViewParent parent = getParent();
        if (parent == null) {
            return;
        }
        if (this.n == null) {
            systemWindowInsetTop = 0.0f;
        } else {
            systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.I;
        }
        if (this.n == null) {
            systemWindowInsetBottom = 0.0f;
        } else {
            systemWindowInsetBottom = windowInsets2.getSystemWindowInsetBottom() + this.J;
        }
        View view = (View) parent;
        d(Math.min(1.0f, Math.max(0.0f, (zocVar.getTranslationX() - this.G) / (((view.getMeasuredWidth() - this.G) - this.H) - zocVar.getMeasuredWidth()))), Math.min(1.0f, Math.max(0.0f, (zocVar.getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop) - zocVar.getMeasuredHeight()))));
    }

    public void setUiVisible(boolean z) {
        if (getParent() == null) {
            this.M = z;
        } else {
            this.M = z;
        }
    }
}
