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
public final class x8a extends FrameLayout {
    public float H;
    public int I;
    public boolean J;
    public boolean K;
    public int L;
    public float M;
    public final Paint N;
    public boolean O;
    public float P;
    public float Q;
    public boolean R;
    public final y8a S;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final w8a s;
    public final int w;
    public final int x;
    public float y;

    public x8a(y8a y8aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.S = y8aVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new w8a(this, (byte) 1);
        this.N = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, f8a f8aVar) {
        float max = Math.max(-f(), f);
        b();
        y8a y8aVar = this.S;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(y8aVar.l0 + y8aVar.m0, max);
        y8aVar.n0 = ofFloat;
        ofFloat.setDuration(j);
        y8aVar.n0.setInterpolator(d93.h);
        y8aVar.n0.addUpdateListener(new d79(this, (byte) 21));
        y8aVar.n0.addListener(new oy(this, f8aVar, (byte) 10));
        y8aVar.n0.start();
    }

    public final void b() {
        y8a y8aVar = this.S;
        z8b z8bVar = y8aVar.o0;
        if (z8bVar != null) {
            y8aVar.o0 = null;
            z8bVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = y8aVar.n0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            y8aVar.n0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        y8a y8aVar = this.S;
        if (y8aVar.W && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.H;
        if (Math.abs(rawY) > this.h && Math.abs(rawY) > Math.abs(motionEvent.getX() - this.y)) {
            if (y8aVar.W) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public final void d(Canvas canvas) {
        y8a y8aVar = this.S;
        float f = y8aVar.X;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, y8aVar.U.b)) * y8aVar.j0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, getWidth(), getHeight() + y8aVar.j0);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((y8aVar.C0 != 0 || y8aVar.D0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = y8aVar.m0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(an.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, y8aVar.C0 | (-16777216), y8aVar.D0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(y8aVar.C0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(gr2.p(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        v8a v8aVar;
        y8a y8aVar = this.S;
        x8a x8aVar = y8aVar.f;
        if (Build.VERSION.SDK_INT >= 31 && (v8aVar = y8aVar.s) != null && x8aVar != null) {
            v8aVar.a(x8aVar.getWidth(), x8aVar.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f;
        boolean z = false;
        this.I = 0;
        y8a y8aVar = this.S;
        TextureView textureView = y8aVar.n;
        int height = textureView.getHeight();
        if (y8aVar.g() && height > 0 && y8aVar.f0 > y8aVar.e0) {
            float scaleX = textureView.getScaleX();
            float f2 = height;
            float f3 = f2 * scaleX;
            if (Math.abs(f3 - y8aVar.f0) < Math.abs(f3 - y8aVar.e0)) {
                z = true;
            }
            if (z) {
                f = y8aVar.f0;
            } else {
                f = y8aVar.e0;
            }
            float f4 = f / f2;
            float width = textureView.getWidth() / 2.0f;
            float f5 = f2 / 2.0f;
            float f6 = 1.0f - scaleX;
            textureView.setTranslationX(((textureView.getPivotX() - width) * f6) + textureView.getTranslationX());
            textureView.setTranslationY(((textureView.getPivotY() - f5) * f6) + textureView.getTranslationY());
            textureView.setPivotX(width);
            textureView.setPivotY(f5);
            ValueAnimator valueAnimator = y8aVar.b0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                y8aVar.b0 = null;
            }
            y8aVar.Z = z;
            textureView.animate().scaleX(f4).scaleY(f4).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(d93.f).withEndAction(new vc8((byte) 8, this, z)).start();
            y8aVar.j();
            return;
        }
        textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(d93.f).start();
        y8aVar.j();
    }

    public final float f() {
        return Math.max(1, this.S.h0);
    }

    public final int g() {
        y8a y8aVar = this.S;
        return Math.max(0, Math.round(Math.min(0.0f, y8aVar.l0) + y8aVar.h0));
    }

    public final boolean h(float f) {
        if (!this.S.W && f < g()) {
            return true;
        }
        return false;
    }

    public final void i() {
        float f;
        this.I = 0;
        y8a y8aVar = this.S;
        float f2 = 0.0f;
        y8aVar.m0 = 0.0f;
        y8aVar.I.setTranslationY(0.0f);
        FrameLayout frameLayout = y8aVar.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = y8aVar.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.O = false;
        if (y8aVar.b0 == null) {
            float f3 = y8aVar.a0;
            boolean z = y8aVar.Z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f3 != f) {
                if (z) {
                    f2 = 1.0f;
                }
                y8aVar.a0 = f2;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        y8a y8aVar = this.S;
        float f2 = y8aVar.l0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            y8aVar.l0 = max;
            setTranslationY(Math.max(0.0f, max));
            y8aVar.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-y8aVar.l0) / f()))) {
                requestLayout();
                invalidate();
                y8aVar.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        y8a y8aVar = this.S;
        if (y8aVar.m0 != min) {
            y8aVar.m0 = min;
            if (!y8aVar.W) {
                float f3 = min * 0.5f;
                y8aVar.I.setTranslationY(f3);
                y8aVar.h.setTranslationY(f3);
                invalidate();
            }
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        y8a y8aVar = this.S;
        z8b z8bVar = new z8b(new mt4(y8aVar.l0 + y8aVar.m0));
        z8bVar.m = xr1.k(f, f3, 1.0f);
        z8bVar.a = f2;
        z8bVar.f(1.0f);
        z8bVar.b(new y30(this, (byte) 14));
        z8bVar.a(new j52(this, f, (byte) 1));
        y8aVar.o0 = z8bVar;
        z8bVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        y8a y8aVar = this.S;
        FrameLayout frameLayout = y8aVar.h;
        TextureView textureView = y8aVar.n;
        this.I = i;
        if (i == 1) {
            b();
            this.H = motionEvent.getRawY() - (y8aVar.l0 + y8aVar.m0);
            VelocityTracker velocityTracker = this.n;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.n = velocityTracker;
            }
            velocityTracker.clear();
        } else if (i == 2) {
            this.H = motionEvent.getRawY();
        } else if (i == 3) {
            this.M = Math.max(1.0f, (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0)));
            this.P = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
            this.Q = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
            textureView.animate().cancel();
            textureView.setPivotX((this.P - frameLayout.getLeft()) - textureView.getLeft());
            textureView.setPivotY((this.Q - frameLayout.getTop()) - textureView.getTop());
            frameLayout.setTranslationY(0.0f);
            an.r(y8aVar.t0);
        }
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        v8a v8aVar;
        super.onDescendantInvalidated(view, view2);
        y8a y8aVar = this.S;
        if (view2 == y8aVar.n) {
            if (y8aVar.I0 >= 0) {
                float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - y8aVar.I0)) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                y8aVar.C0 = gr2.f(cos, y8aVar.E0, y8aVar.G0);
                y8aVar.D0 = gr2.f(cos, y8aVar.F0, y8aVar.H0);
                if (min >= 1.0f) {
                    y8aVar.I0 = -1L;
                }
                invalidate();
            }
            x8a x8aVar = y8aVar.f;
            if (Build.VERSION.SDK_INT >= 31 && (v8aVar = y8aVar.s) != null && x8aVar != null) {
                v8aVar.a(x8aVar.getWidth(), x8aVar.getHeight());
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
        y8a y8aVar = this.S;
        if (!y8aVar.M0 && !y8aVar.N.L && y8aVar.Y == null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if ((actionMasked == 2 || actionMasked == 5) && this.I == 0 && (c = c(motionEvent)) != 0) {
                    m(c, motionEvent);
                    return true;
                }
            } else {
                this.y = motionEvent.getX();
                this.H = motionEvent.getRawY();
                this.I = 0;
                this.J = h(motionEvent.getY());
                if (!this.r.isFinished()) {
                    b();
                    m(1, motionEvent);
                    return true;
                } else if (this.J) {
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
        y8a y8aVar = this.S;
        LinearLayout linearLayout = y8aVar.J;
        n4b n4bVar = y8aVar.I;
        TextureView textureView = y8aVar.n;
        UndoView undoView = y8aVar.M;
        t26 t26Var = y8aVar.U;
        FrameLayout frameLayout = y8aVar.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.O) {
            this.O = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = y8aVar.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = y8aVar.H;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = t26Var.a;
        n4bVar.layout(i7, this.L, n4bVar.getMeasuredWidth() + i7, n4bVar.getMeasuredHeight() + this.L);
        int M = (i6 - t26Var.d) - an.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - an.M(8.0f);
        undoView.layout(an.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + an.M(8.0f) + i7, M2);
        y8aVar.N.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.R) {
            this.R = false;
            if (y8aVar.W) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new f8a(y8aVar, (byte) 8)).start();
                return;
            }
            j(getHeight() - y8aVar.h0);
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
        y8a y8aVar = this.S;
        FrameLayout frameLayout = y8aVar.h;
        w4b w4bVar = y8aVar.N;
        n4b n4bVar = y8aVar.I;
        Display defaultDisplay = y8aVar.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        if (y8aVar.V != z || !this.K) {
            boolean z2 = this.K;
            y8aVar.V = z;
            this.K = true;
            b();
            i();
            y8aVar.l0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            w4bVar.a(false);
            if (z2 && !an.S1() && y8aVar.V == y8aVar.h() && !y8aVar.W) {
                y8aVar.m(true, false);
            }
            if (!y8aVar.g()) {
                y8aVar.d0 = false;
                an.r(y8aVar.c0);
                y8aVar.l(false, false);
            }
            y8aVar.k(true, false);
            y8aVar.r();
            y8aVar.t();
            invalidate();
        }
        t26 t26Var = y8aVar.U;
        int i3 = t26Var.a;
        int i4 = t26Var.d;
        int i5 = t26Var.b;
        int i6 = (size - i3) - t26Var.c;
        float f = y8aVar.X;
        n4bVar.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), 0);
        y8aVar.J.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(92.0f), 1073741824));
        y8aVar.M.measure(g19.g(16.0f, i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        w4bVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        y8aVar.y.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + n4bVar.getMeasuredHeight() + i5, 1073741824));
        y8aVar.H.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(164.0f) + i4, 1073741824));
        View backButton = n4bVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            y8aVar.k0 = n4bVar.getMeasuredHeight() - backButton.getBottom();
            if (y8aVar.i0 != top || y8aVar.j0 != height + left) {
                y8aVar.i0 = top;
                y8aVar.j0 = height + left;
                invalidate();
            }
        } else if (y8aVar.j0 == 0) {
            y8aVar.j0 = an.M(29.0f);
            post(new w8a(this, (byte) 0));
        }
        float M2 = i6 - (an.M(7.0f) << 1);
        float f2 = y8aVar.w0;
        float f3 = 1.7777778f;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        y8aVar.h0 = Math.max(i5, size2 - ((an.M(8.0f) + (an.M(92.0f) + (an.M(16.0f) + (((an.M(7.0f) + (n4bVar.getMeasuredHeight() + y8aVar.i0)) - y8aVar.k0) + Math.min(Math.round(M2 / f2), (int) (size2 * 0.45f)))))) + i4));
        y8aVar.g0 = Math.max(g() + y8aVar.i0, i5);
        this.L = Math.round(an.Y1(f, max, i5));
        int M3 = an.M(7.0f) + t26Var.a;
        int M4 = (an.M(7.0f) + (n4bVar.getMeasuredHeight() + y8aVar.g0)) - y8aVar.k0;
        int round = Math.round(an.Y1(f, M3, 0));
        int round2 = Math.round(an.Y1(f, M4, 0));
        int round3 = Math.round(an.Y1(f, M3 + M, size));
        int round4 = Math.round(an.Y1(f, M4 + min, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f4 = y8aVar.w0;
        if (f4 > 0.0f) {
            f3 = f4;
        }
        float min2 = Math.min(rect.width() / f3, rect.height());
        float max2 = Math.max(rect.width() / f3, rect.height());
        y8aVar.e0 = min2;
        y8aVar.f0 = max2;
        float V1 = an.V1(min2, max2, y8aVar.a0);
        int round5 = Math.round(V1);
        int round6 = Math.round(V1 * f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) y8aVar.n.getLayoutParams();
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
        y8a y8aVar = this.S;
        FrameLayout frameLayout = y8aVar.h;
        TextureView textureView = y8aVar.n;
        if (!y8aVar.M0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked != 5) {
                                if (actionMasked == 6 && this.I == 3) {
                                    e();
                                    return true;
                                }
                            }
                        }
                    }
                    if (this.I == 0 && !this.J && (c = c(motionEvent)) != 0) {
                        m(c, motionEvent);
                    }
                    int i2 = this.I;
                    if (i2 == 1) {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
                        this.n.addMovement(obtain);
                        obtain.recycle();
                        k(motionEvent.getRawY() - this.H);
                        return true;
                    } else if (i2 == 2) {
                        frameLayout.setTranslationY(motionEvent.getRawY() - this.H);
                        return true;
                    } else if (i2 == 3 && motionEvent.getPointerCount() >= 2) {
                        if (y8aVar.g() && textureView.getHeight() > 0) {
                            f2 = y8aVar.e0 / textureView.getHeight();
                        } else {
                            f2 = 1.0f;
                        }
                        float max = Math.max(0.5f * f2, Math.min(f2 * 4.0f, ((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / this.M));
                        textureView.setScaleX(max);
                        textureView.setScaleY(max);
                        textureView.setTranslationX(((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f) - this.P);
                        textureView.setTranslationY(((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f) - this.Q);
                    }
                }
                if (motionEvent.getActionMasked() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                int i3 = this.I;
                if (i3 == 1) {
                    this.n.computeCurrentVelocity(1000);
                    float yVelocity = this.n.getYVelocity();
                    int height = getHeight() - y8aVar.h0;
                    if (y8aVar.l0 < 0.0f) {
                        float f3 = f();
                        if (z && Math.abs(yVelocity) >= this.w) {
                            f = Math.max(-i, Math.min(this.x, yVelocity));
                        } else {
                            f = 0.0f;
                        }
                        if (y8aVar.m0 < 0.0f) {
                            l(-f3, 0.0f, 380.0f);
                        } else {
                            b();
                            int round = Math.round(y8aVar.l0);
                            int round2 = Math.round(f);
                            float f4 = -f3;
                            int round3 = Math.round(f4);
                            OverScroller overScroller = this.r;
                            overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                            if (overScroller.getFinalY() > f4) {
                                if (y8aVar.h0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + y8aVar.U.b) {
                                    overScroller.abortAnimation();
                                    l(f4, f, 180.0f);
                                }
                            }
                            postOnAnimation(this.s);
                        }
                    } else if (z && (yVelocity > an.M(700.0f) || (y8aVar.l0 > height / 3.0f && yVelocity > (-an.M(300.0f))))) {
                        y8aVar.dismiss();
                    } else {
                        a(0.0f, 250L, null);
                    }
                } else if (i3 == 2) {
                    if (z && Math.abs(frameLayout.getTranslationY()) > an.M(120.0f)) {
                        y8aVar.m(false, true);
                        y8aVar.a.setRequestedOrientation(-1);
                    } else {
                        frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(d93.f).start();
                    }
                } else if (i3 == 3) {
                    e();
                } else if (z && this.J && h(motionEvent.getY())) {
                    y8aVar.dismiss();
                } else if (z && y8aVar.W) {
                    y8aVar.k(!y8aVar.q0, true);
                }
                this.I = 0;
                return true;
            }
            this.y = motionEvent.getX();
            this.H = motionEvent.getRawY();
            this.I = 0;
            this.J = h(motionEvent.getY());
            return true;
        }
        return true;
    }

    @Override
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        y8a y8aVar = this.S;
        if (y8aVar.n != null) {
            y8aVar.v();
        }
    }
}
