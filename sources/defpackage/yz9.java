package defpackage;

import android.animation.ValueAnimator;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import android.view.Display;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class yz9 extends FrameLayout {
    public float E;
    public int F;
    public boolean G;
    public boolean H;
    public int I;
    public float J;
    public final Paint K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public final zz9 P;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final xz9 s;
    public final int w;
    public final int x;
    public float y;

    public yz9(zz9 zz9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.P = zz9Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new xz9(this, (byte) 1);
        this.K = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, gz9 gz9Var) {
        float max = Math.max(-f(), f);
        b();
        zz9 zz9Var = this.P;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(zz9Var.i0 + zz9Var.j0, max);
        zz9Var.k0 = ofFloat;
        ofFloat.setDuration(j);
        zz9Var.k0.setInterpolator(f73.h);
        zz9Var.k0.addUpdateListener(new b29(this, (byte) 18));
        zz9Var.k0.addListener(new nx(this, gz9Var, (byte) 10));
        zz9Var.k0.start();
    }

    public final void b() {
        zz9 zz9Var = this.P;
        jza jzaVar = zz9Var.l0;
        if (jzaVar != null) {
            zz9Var.l0 = null;
            jzaVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = zz9Var.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            zz9Var.k0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        zz9 zz9Var = this.P;
        if (zz9Var.T && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.E;
        if (Math.abs(rawY) > this.h && Math.abs(rawY) > Math.abs(motionEvent.getX() - this.y)) {
            if (zz9Var.T) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public final void d(Canvas canvas) {
        zz9 zz9Var = this.P;
        float f = zz9Var.U;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, zz9Var.R.b)) * zz9Var.g0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, getWidth(), getHeight() + zz9Var.g0);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((zz9Var.z0 != 0 || zz9Var.A0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = zz9Var.j0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(bm.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, zz9Var.z0 | (-16777216), zz9Var.A0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(zz9Var.z0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(hp2.o(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wz9 wz9Var;
        zz9 zz9Var = this.P;
        yz9 yz9Var = zz9Var.f;
        if (Build.VERSION.SDK_INT >= 31 && (wz9Var = zz9Var.s) != null && yz9Var != null) {
            wz9Var.a(yz9Var.getWidth(), yz9Var.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f;
        boolean z = false;
        this.F = 0;
        zz9 zz9Var = this.P;
        TextureView textureView = zz9Var.n;
        int height = textureView.getHeight();
        if (zz9Var.g() && height > 0 && zz9Var.c0 > zz9Var.b0) {
            float scaleX = textureView.getScaleX();
            float f2 = height;
            float f3 = f2 * scaleX;
            if (Math.abs(f3 - zz9Var.c0) < Math.abs(f3 - zz9Var.b0)) {
                z = true;
            }
            if (z) {
                f = zz9Var.c0;
            } else {
                f = zz9Var.b0;
            }
            float f4 = f / f2;
            float width = textureView.getWidth() / 2.0f;
            float f5 = f2 / 2.0f;
            float f6 = 1.0f - scaleX;
            textureView.setTranslationX(((textureView.getPivotX() - width) * f6) + textureView.getTranslationX());
            textureView.setTranslationY(((textureView.getPivotY() - f5) * f6) + textureView.getTranslationY());
            textureView.setPivotX(width);
            textureView.setPivotY(f5);
            ValueAnimator valueAnimator = zz9Var.Y;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                zz9Var.Y = null;
            }
            zz9Var.W = z;
            textureView.animate().scaleX(f4).scaleY(f4).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(f73.f).withEndAction(new ec8((byte) 8, this, z)).start();
            zz9Var.j();
            return;
        }
        textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(f73.f).start();
        zz9Var.j();
    }

    public final float f() {
        return Math.max(1, this.P.e0);
    }

    public final int g() {
        zz9 zz9Var = this.P;
        return Math.max(0, Math.round(Math.min(0.0f, zz9Var.i0) + zz9Var.e0));
    }

    public final boolean h(float f) {
        if (!this.P.T && f < g()) {
            return true;
        }
        return false;
    }

    public final void i() {
        float f;
        this.F = 0;
        zz9 zz9Var = this.P;
        float f2 = 0.0f;
        zz9Var.j0 = 0.0f;
        zz9Var.F.setTranslationY(0.0f);
        FrameLayout frameLayout = zz9Var.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = zz9Var.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.L = false;
        if (zz9Var.Y == null) {
            float f3 = zz9Var.X;
            boolean z = zz9Var.W;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f3 != f) {
                if (z) {
                    f2 = 1.0f;
                }
                zz9Var.X = f2;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        zz9 zz9Var = this.P;
        float f2 = zz9Var.i0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            zz9Var.i0 = max;
            setTranslationY(Math.max(0.0f, max));
            zz9Var.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-zz9Var.i0) / f()))) {
                requestLayout();
                invalidate();
                zz9Var.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        zz9 zz9Var = this.P;
        if (zz9Var.j0 != min) {
            zz9Var.j0 = min;
            if (!zz9Var.T) {
                float f3 = min * 0.5f;
                zz9Var.F.setTranslationY(f3);
                zz9Var.h.setTranslationY(f3);
                invalidate();
            }
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        zz9 zz9Var = this.P;
        jza jzaVar = new jza(new so4(zz9Var.i0 + zz9Var.j0));
        jzaVar.m = ds1.n(f, f3, 1.0f);
        jzaVar.a = f2;
        jzaVar.f(1.0f);
        jzaVar.b(new p20(this, (byte) 14));
        jzaVar.a(new s32(this, f, (byte) 1));
        zz9Var.l0 = jzaVar;
        jzaVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        zz9 zz9Var = this.P;
        FrameLayout frameLayout = zz9Var.h;
        TextureView textureView = zz9Var.n;
        this.F = i;
        if (i == 1) {
            b();
            this.E = motionEvent.getRawY() - (zz9Var.i0 + zz9Var.j0);
            VelocityTracker velocityTracker = this.n;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.n = velocityTracker;
            }
            velocityTracker.clear();
        } else if (i == 2) {
            this.E = motionEvent.getRawY();
        } else if (i == 3) {
            this.J = Math.max(1.0f, (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0)));
            this.M = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
            this.N = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
            textureView.animate().cancel();
            textureView.setPivotX((this.M - frameLayout.getLeft()) - textureView.getLeft());
            textureView.setPivotY((this.N - frameLayout.getTop()) - textureView.getTop());
            frameLayout.setTranslationY(0.0f);
            bm.r(zz9Var.q0);
        }
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        wz9 wz9Var;
        super.onDescendantInvalidated(view, view2);
        zz9 zz9Var = this.P;
        if (view2 == zz9Var.n) {
            if (zz9Var.F0 >= 0) {
                float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - zz9Var.F0)) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                zz9Var.z0 = hp2.f(cos, zz9Var.B0, zz9Var.D0);
                zz9Var.A0 = hp2.f(cos, zz9Var.C0, zz9Var.E0);
                if (min >= 1.0f) {
                    zz9Var.F0 = -1L;
                }
                invalidate();
            }
            yz9 yz9Var = zz9Var.f;
            if (Build.VERSION.SDK_INT >= 31 && (wz9Var = zz9Var.s) != null && yz9Var != null) {
                wz9Var.a(yz9Var.getWidth(), yz9Var.getHeight());
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        d(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int c;
        zz9 zz9Var = this.P;
        if (!zz9Var.J0 && !zz9Var.K.I && zz9Var.V == null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if ((actionMasked == 2 || actionMasked == 5) && this.F == 0 && (c = c(motionEvent)) != 0) {
                    m(c, motionEvent);
                    return true;
                }
            } else {
                this.y = motionEvent.getX();
                this.E = motionEvent.getRawY();
                this.F = 0;
                this.G = h(motionEvent.getY());
                if (!this.r.isFinished()) {
                    b();
                    m(1, motionEvent);
                    return true;
                } else if (this.G) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        zz9 zz9Var = this.P;
        LinearLayout linearLayout = zz9Var.G;
        yua yuaVar = zz9Var.F;
        TextureView textureView = zz9Var.n;
        UndoView undoView = zz9Var.J;
        sw5 sw5Var = zz9Var.R;
        FrameLayout frameLayout = zz9Var.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.L) {
            this.L = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = zz9Var.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = zz9Var.E;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = sw5Var.a;
        yuaVar.layout(i7, this.I, yuaVar.getMeasuredWidth() + i7, yuaVar.getMeasuredHeight() + this.I);
        int M = (i6 - sw5Var.d) - bm.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - bm.M(8.0f);
        undoView.layout(bm.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + bm.M(8.0f) + i7, M2);
        zz9Var.K.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.O) {
            this.O = false;
            if (zz9Var.T) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new gz9(zz9Var, (byte) 8)).start();
                return;
            }
            j(getHeight() - zz9Var.e0);
            a(0.0f, 350L, null);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int M;
        int min;
        int max;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        zz9 zz9Var = this.P;
        FrameLayout frameLayout = zz9Var.h;
        hva hvaVar = zz9Var.K;
        yua yuaVar = zz9Var.F;
        Display defaultDisplay = zz9Var.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        if (zz9Var.S != z || !this.H) {
            boolean z2 = this.H;
            zz9Var.S = z;
            this.H = true;
            b();
            i();
            zz9Var.i0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            hvaVar.a(false);
            if (z2 && !bm.R1() && zz9Var.S == zz9Var.h() && !zz9Var.T) {
                zz9Var.m(true, false);
            }
            if (!zz9Var.g()) {
                zz9Var.a0 = false;
                bm.r(zz9Var.Z);
                zz9Var.l(false, false);
            }
            zz9Var.k(true, false);
            zz9Var.r();
            zz9Var.t();
            invalidate();
        }
        sw5 sw5Var = zz9Var.R;
        int i3 = sw5Var.a;
        int i4 = sw5Var.d;
        int i5 = sw5Var.b;
        int i6 = (size - i3) - sw5Var.c;
        float f = zz9Var.U;
        yuaVar.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), 0);
        zz9Var.G.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(92.0f), 1073741824));
        zz9Var.J.measure(zs8.f(16.0f, i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        hvaVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        zz9Var.y.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + yuaVar.getMeasuredHeight() + i5, 1073741824));
        zz9Var.E.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(164.0f) + i4, 1073741824));
        View backButton = yuaVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            zz9Var.h0 = yuaVar.getMeasuredHeight() - backButton.getBottom();
            if (zz9Var.f0 != top || zz9Var.g0 != height + left) {
                zz9Var.f0 = top;
                zz9Var.g0 = height + left;
                invalidate();
            }
        } else if (zz9Var.g0 == 0) {
            zz9Var.g0 = bm.M(29.0f);
            post(new xz9(this, (byte) 0));
        }
        float M2 = i6 - (bm.M(7.0f) << 1);
        float f2 = zz9Var.t0;
        float f3 = 1.7777778f;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        zz9Var.e0 = Math.max(i5, size2 - ((bm.M(8.0f) + (bm.M(92.0f) + (bm.M(16.0f) + (((bm.M(7.0f) + (yuaVar.getMeasuredHeight() + zz9Var.f0)) - zz9Var.h0) + Math.min(Math.round(M2 / f2), (int) (size2 * 0.45f)))))) + i4));
        zz9Var.d0 = Math.max(g() + zz9Var.f0, i5);
        this.I = Math.round(bm.X1(f, max, i5));
        int M3 = bm.M(7.0f) + sw5Var.a;
        int M4 = (bm.M(7.0f) + (yuaVar.getMeasuredHeight() + zz9Var.d0)) - zz9Var.h0;
        int round = Math.round(bm.X1(f, M3, 0));
        int round2 = Math.round(bm.X1(f, M4, 0));
        int round3 = Math.round(bm.X1(f, M3 + M, size));
        int round4 = Math.round(bm.X1(f, M4 + min, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f4 = zz9Var.t0;
        if (f4 > 0.0f) {
            f3 = f4;
        }
        float min2 = Math.min(rect.width() / f3, rect.height());
        float max2 = Math.max(rect.width() / f3, rect.height());
        zz9Var.b0 = min2;
        zz9Var.c0 = max2;
        float U1 = bm.U1(min2, max2, zz9Var.X);
        int round5 = Math.round(U1);
        int round6 = Math.round(U1 * f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zz9Var.n.getLayoutParams();
        if (layoutParams.width != round6 || layoutParams.height != round5) {
            layoutParams.width = round6;
            layoutParams.height = round5;
            frameLayout.forceLayout();
        }
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(rect.height(), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        float f;
        int i;
        float f2;
        int c;
        zz9 zz9Var = this.P;
        FrameLayout frameLayout = zz9Var.h;
        TextureView textureView = zz9Var.n;
        if (!zz9Var.J0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked != 5) {
                                if (actionMasked == 6 && this.F == 3) {
                                    e();
                                    return true;
                                }
                            }
                        }
                    }
                    if (this.F == 0 && !this.G && (c = c(motionEvent)) != 0) {
                        m(c, motionEvent);
                    }
                    int i2 = this.F;
                    if (i2 == 1) {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
                        this.n.addMovement(obtain);
                        obtain.recycle();
                        k(motionEvent.getRawY() - this.E);
                        return true;
                    } else if (i2 == 2) {
                        frameLayout.setTranslationY(motionEvent.getRawY() - this.E);
                        return true;
                    } else if (i2 == 3 && motionEvent.getPointerCount() >= 2) {
                        if (zz9Var.g() && textureView.getHeight() > 0) {
                            f2 = zz9Var.b0 / textureView.getHeight();
                        } else {
                            f2 = 1.0f;
                        }
                        float max = Math.max(0.5f * f2, Math.min(f2 * 4.0f, ((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / this.J));
                        textureView.setScaleX(max);
                        textureView.setScaleY(max);
                        textureView.setTranslationX(((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f) - this.M);
                        textureView.setTranslationY(((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f) - this.N);
                    }
                }
                if (motionEvent.getActionMasked() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                int i3 = this.F;
                if (i3 == 1) {
                    this.n.computeCurrentVelocity(1000);
                    float yVelocity = this.n.getYVelocity();
                    int height = getHeight() - zz9Var.e0;
                    if (zz9Var.i0 < 0.0f) {
                        float f3 = f();
                        if (z && Math.abs(yVelocity) >= this.w) {
                            f = Math.max(-i, Math.min(this.x, yVelocity));
                        } else {
                            f = 0.0f;
                        }
                        if (zz9Var.j0 < 0.0f) {
                            l(-f3, 0.0f, 380.0f);
                        } else {
                            b();
                            int round = Math.round(zz9Var.i0);
                            int round2 = Math.round(f);
                            float f4 = -f3;
                            int round3 = Math.round(f4);
                            OverScroller overScroller = this.r;
                            overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                            if (overScroller.getFinalY() > f4) {
                                if (zz9Var.e0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + zz9Var.R.b) {
                                    overScroller.abortAnimation();
                                    l(f4, f, 180.0f);
                                }
                            }
                            postOnAnimation(this.s);
                        }
                    } else if (z && (yVelocity > bm.M(700.0f) || (zz9Var.i0 > height / 3.0f && yVelocity > (-bm.M(300.0f))))) {
                        zz9Var.dismiss();
                    } else {
                        a(0.0f, 250L, null);
                    }
                } else if (i3 == 2) {
                    if (z && Math.abs(frameLayout.getTranslationY()) > bm.M(120.0f)) {
                        zz9Var.m(false, true);
                        zz9Var.a.setRequestedOrientation(-1);
                    } else {
                        frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(f73.f).start();
                    }
                } else if (i3 == 3) {
                    e();
                } else if (z && this.G && h(motionEvent.getY())) {
                    zz9Var.dismiss();
                } else if (z && zz9Var.T) {
                    zz9Var.k(!zz9Var.n0, true);
                }
                this.F = 0;
                return true;
            }
            this.y = motionEvent.getX();
            this.E = motionEvent.getRawY();
            this.F = 0;
            this.G = h(motionEvent.getY());
            return true;
        }
        return true;
    }

    @Override
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        zz9 zz9Var = this.P;
        if (zz9Var.n != null) {
            zz9Var.v();
        }
    }
}
