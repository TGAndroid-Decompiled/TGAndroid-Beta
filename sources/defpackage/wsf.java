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
public final class wsf extends FrameLayout {
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public boolean V;
    public boolean W;
    public float a;
    public int a0;
    public float b;
    public float b0;
    public float c;
    public float c0;
    public float d;
    public float d0;
    public boolean e;
    public float e0;
    public int f;
    public boolean f0;
    public boolean g0;
    public int h;
    public ValueAnimator h0;
    public final vf0 i0;
    public ValueAnimator j0;
    public final fbb k0;
    public View.OnClickListener l0;
    public vsf m0;
    public WindowInsets n;
    public long n0;
    public final float r;
    final Path s;
    public final RectF w;
    public final Paint x;
    public final Drawable y;

    public wsf(Activity activity) {
        super(activity);
        this.s = new Path();
        this.w = new RectF();
        new Paint(1);
        Paint paint = new Paint(1);
        this.x = paint;
        this.H = -1.0f;
        this.I = -1.0f;
        this.N = 0.0f;
        this.O = 0.0f;
        this.U = -1.0f;
        this.V = true;
        this.i0 = new vf0(this, (byte) 16);
        this.k0 = new fbb(this, (byte) 23);
        this.r = ViewConfiguration.get(activity).getScaledTouchSlop();
        setOutlineProvider(new wm0(this, (byte) 10));
        setClipToOutline(true);
        paint.setColor(en2.p(-16777216, 102));
        this.y = activity.getDrawable(2131230926);
    }

    public final void a() {
        f();
        float f = this.b0;
        if (f >= 0.0f && !this.S) {
            e(f, this.c0, getMeasuredWidth(), getMeasuredHeight(), true);
            this.b0 = -1.0f;
            this.c0 = -1.0f;
        }
    }

    public final void b() {
        WindowInsets windowInsets;
        float systemWindowInsetTop;
        WindowInsets windowInsets2;
        float systemWindowInsetBottom;
        if (getMeasuredWidth() > 0 && this.H < 0.0f) {
            ViewParent parent = getParent();
            if (parent == null) {
                return;
            }
            if (this.n == null) {
                systemWindowInsetTop = 0.0f;
            } else {
                systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.L;
            }
            if (this.n == null) {
                systemWindowInsetBottom = 0.0f;
            } else {
                systemWindowInsetBottom = windowInsets2.getSystemWindowInsetBottom() + this.M;
            }
            View view = (View) parent;
            this.b0 = (getTranslationX() - this.J) / (((view.getMeasuredWidth() - this.J) - this.K) - getMeasuredWidth());
            this.c0 = (getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop) - getMeasuredHeight());
            this.b0 = Math.max(0.0f, Math.min(1.0f, this.b0));
            this.c0 = Math.max(0.0f, Math.min(1.0f, this.c0));
            return;
        }
        this.b0 = -1.0f;
        this.c0 = -1.0f;
    }

    public final void c(boolean z, boolean z2) {
        wsf wsfVar;
        wsf wsfVar2;
        if (getMeasuredWidth() <= 0 || getVisibility() != 0) {
            z2 = false;
        }
        float f = 1.0f;
        if (!z2) {
            if (this.Q != z) {
                this.Q = z;
                this.R = z;
                if (!z) {
                    f = 0.0f;
                }
                this.N = f;
                requestLayout();
                invalidateOutline();
            }
        } else if (this.S) {
            this.R = z;
        } else {
            boolean z3 = this.Q;
            if (z) {
                if (!z3) {
                    this.Q = true;
                    this.R = z;
                    f();
                    float f2 = this.H;
                    if (f2 >= 0.0f) {
                        wsfVar2 = this;
                        wsfVar2.e(f2, this.I, (int) (getMeasuredWidth() * 0.23f), (int) (getMeasuredHeight() * 0.23f), false);
                    } else {
                        wsfVar2 = this;
                    }
                    wsfVar2.Q = false;
                    wsfVar2.S = true;
                    float translationX = wsfVar2.getTranslationX();
                    float translationY = wsfVar2.getTranslationY();
                    wsfVar2.setTranslationX(0.0f);
                    wsfVar2.setTranslationY(0.0f);
                    wsfVar2.invalidate();
                    ValueAnimator valueAnimator = wsfVar2.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(wsfVar2.N, 1.0f);
                    wsfVar2.h0 = ofFloat;
                    ofFloat.addUpdateListener(wsfVar2.i0);
                    wsfVar2.h0.setDuration(300L);
                    wsfVar2.h0.start();
                    wsfVar2.animate().setListener(null).cancel();
                    ViewPropertyAnimator duration = wsfVar2.animate().scaleX(0.23f).scaleY(0.23f).translationX(translationX - ((wsfVar2.getMeasuredWidth() - (wsfVar2.getMeasuredWidth() * 0.23f)) / 2.0f)).translationY(translationY - ((wsfVar2.getMeasuredHeight() - (wsfVar2.getMeasuredHeight() * 0.23f)) / 2.0f)).alpha(1.0f).setStartDelay(0L).setDuration(300L);
                    t43 t43Var = t43.f;
                    duration.setInterpolator(t43Var).setListener(new ja4(wsfVar2, translationX, translationY, (byte) 1)).setInterpolator(t43Var).start();
                    return;
                }
                wsfVar = this;
            } else {
                wsfVar = this;
                if (z3) {
                    wsfVar.R = z;
                    float translationX2 = wsfVar.getTranslationX();
                    float translationY2 = wsfVar.getTranslationY();
                    wsfVar.f();
                    wsfVar.Q = false;
                    wsfVar.S = true;
                    wsfVar.requestLayout();
                    wsfVar.animate().setListener(null).cancel();
                    wsfVar.getViewTreeObserver().addOnPreDrawListener(new usf(wsfVar, translationX2, translationY2));
                    return;
                }
                f = 0.0f;
            }
            wsfVar.N = f;
            wsfVar.Q = z;
            wsfVar.R = z;
            wsfVar.requestLayout();
        }
    }

    public final void d(float f, float f2) {
        ViewParent parent = getParent();
        if (this.Q && parent != null && ((View) parent).getMeasuredWidth() <= 0 && getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
            e(f, f2, getMeasuredWidth(), getMeasuredHeight(), true);
            return;
        }
        this.H = f;
        this.I = f2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wsf wsfVar;
        if (this.d0 >= 0.0f) {
            if (!this.g0) {
                animate().setListener(null).cancel();
            }
            setTranslationX(this.d0);
            setTranslationY(this.e0);
            if (!this.g0) {
                setScaleX(1.0f);
                setScaleY(1.0f);
                setAlpha(1.0f);
            }
            this.d0 = -1.0f;
            this.e0 = -1.0f;
        }
        if (this.H >= 0.0f && this.Q && getMeasuredWidth() > 0) {
            wsfVar = this;
            wsfVar.e(this.H, this.I, getMeasuredWidth(), getMeasuredHeight(), false);
            wsfVar.H = -1.0f;
            wsfVar.I = -1.0f;
        } else {
            wsfVar = this;
        }
        super.dispatchDraw(canvas);
        if (!wsfVar.S) {
            boolean z = wsfVar.Q;
            boolean z2 = wsfVar.R;
            if (z != z2) {
                wsfVar.c(z2, true);
            }
        }
        int measuredWidth = wsfVar.getMeasuredWidth() >> 1;
        int measuredHeight = wsfVar.getMeasuredHeight() - ((int) ((pm.M(18.0f) * 1.0f) / wsfVar.getScaleY()));
        canvas.save();
        float f = measuredWidth;
        float f2 = measuredHeight;
        canvas.scale((1.0f / wsfVar.getScaleX()) * wsfVar.N * wsfVar.O, (1.0f / wsfVar.getScaleY()) * wsfVar.N * wsfVar.O, f, f2);
        canvas.drawCircle(f, f2, pm.M(14.0f), wsfVar.x);
        Drawable drawable = wsfVar.y;
        drawable.setBounds(vp1.z(2, measuredWidth, drawable), vp1.y(2, measuredHeight, drawable), vp1.w(2, measuredWidth, drawable), vp1.j(2, measuredHeight, drawable));
        drawable.draw(canvas);
        canvas.restore();
        if (wsfVar.S) {
            wsfVar.invalidate();
        }
    }

    public final void e(float f, float f2, int i, int i2, boolean z) {
        WindowInsets windowInsets;
        float systemWindowInsetTop;
        WindowInsets windowInsets2;
        long j;
        ViewParent parent = getParent();
        if (parent != null && this.Q && !this.S && this.V) {
            float f3 = 0.0f;
            if (this.n == null) {
                systemWindowInsetTop = 0.0f;
            } else {
                systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.L;
            }
            if (this.n != null) {
                f3 = windowInsets2.getSystemWindowInsetBottom() + this.M;
            }
            View view = (View) parent;
            float A = of4.A((view.getMeasuredWidth() - this.J) - this.K, i, f, this.J);
            float A2 = of4.A((view.getMeasuredHeight() - f3) - systemWindowInsetTop, i2, f2, systemWindowInsetTop);
            if (z) {
                animate().setListener(null).cancel();
                ViewPropertyAnimator alpha = animate().scaleX(1.0f).scaleY(1.0f).translationX(A).translationY(A2).alpha(1.0f);
                if (this.P) {
                    j = 0;
                } else {
                    j = 150;
                }
                alpha.setStartDelay(j).setDuration(150L).setInterpolator(t43.f).start();
                return;
            }
            if (!this.W) {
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
        this.J = pm.M(16.0f);
        this.K = pm.M(16.0f);
        if (this.P) {
            M = pm.M(60.0f);
        } else {
            M = pm.M(16.0f);
        }
        this.L = M;
        if (this.P) {
            f = 100.0f;
        }
        this.M = pm.M(f) + this.a0;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.T = false;
        if (this.Q) {
            size = (int) (size * 0.23f);
            size2 = (int) (size2 * 0.23f);
            this.T = true;
        } else if (!this.f0) {
            setTranslationX(0.0f);
            setTranslationY(0.0f);
        }
        vsf vsfVar = this.m0;
        if (vsfVar != null) {
            float f = this.N;
            ((ysf) vsfVar).b.h0.d(this.T, f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        if (getMeasuredHeight() != this.f && getMeasuredWidth() != this.h) {
            this.s.reset();
            RectF rectF = this.w;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.s.addRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), Path.Direction.CW);
            this.s.toggleInverseFillType();
        }
        this.f = getMeasuredHeight();
        this.h = getMeasuredWidth();
        f();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wsf.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCornerRadius(float f) {
        this.U = f;
        invalidateOutline();
    }

    public void setDelegate(vsf vsfVar) {
        this.m0 = vsfVar;
    }

    public void setInsets(WindowInsets windowInsets) {
        this.n = windowInsets;
    }

    public void setIsActive(boolean z) {
        this.V = z;
    }

    public void setOnTapListener(View.OnClickListener onClickListener) {
        this.l0 = onClickListener;
    }

    public void setRelativePosition(wsf wsfVar) {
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
            systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.L;
        }
        if (this.n == null) {
            systemWindowInsetBottom = 0.0f;
        } else {
            systemWindowInsetBottom = windowInsets2.getSystemWindowInsetBottom() + this.M;
        }
        View view = (View) parent;
        d(Math.min(1.0f, Math.max(0.0f, (wsfVar.getTranslationX() - this.J) / (((view.getMeasuredWidth() - this.J) - this.K) - wsfVar.getMeasuredWidth()))), Math.min(1.0f, Math.max(0.0f, (wsfVar.getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop) - wsfVar.getMeasuredHeight()))));
    }

    public void setUiVisible(boolean z) {
        if (getParent() == null) {
            this.P = z;
        } else {
            this.P = z;
        }
    }
}
