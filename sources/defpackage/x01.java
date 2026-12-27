package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
public final class x01 extends View {
    public float H;
    public float I;
    public long J;
    public boolean K;
    public boolean L;
    public VelocityTracker M;
    public float N;
    public boolean O;
    public float P;
    public Bitmap Q;
    public BitmapShader R;
    public Paint S;
    public Matrix T;
    public final RectF U;
    public final ArrayList V;
    public View W;
    public p01 a;
    public ValueAnimator a0;
    public u01 b;
    public boolean b0;
    public m01 c;
    public float c0;
    public ValueAnimator d;
    public ValueAnimator d0;
    public float e;
    public final int[] e0;
    public final go f;
    public final int[] f0;
    public final RectF g0;
    public final OverScroller h;
    public final RectF h0;
    public final RectF i0;
    private final Path j0;
    public eod k0;
    public boolean l0;
    public e4a m0;
    public final int n;
    public t63 n0;
    public final int r;
    public int s;
    public final t01 w;
    public w01 x;
    public boolean y;

    public x01(LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = new go(this, 0L, 350L, d93.h);
        this.U = new RectF();
        this.V = new ArrayList();
        this.e0 = new int[2];
        this.f0 = new int[2];
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Path();
        setWillNotDraw(false);
        this.h = new OverScroller(launchActivity);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(launchActivity);
        this.n = viewConfiguration.getScaledMaximumFlingVelocity();
        this.r = viewConfiguration.getScaledMinimumFlingVelocity();
        t01 t01Var = new t01(this, this);
        this.w = t01Var;
        sne.l(this, t01Var);
        setImportantForAccessibility(2);
        kne.i(this, new tg0(this, (byte) 18));
    }

    public static void g(ViewGroup viewGroup, float f, final x0 x0Var) {
        if (viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0) {
            final SurfaceTexture d = zl.d();
            d.setDefaultBufferSize(viewGroup.getWidth(), viewGroup.getHeight());
            final Surface surface = new Surface(d);
            final Bitmap createBitmap = Bitmap.createBitmap(viewGroup.getWidth(), viewGroup.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
            lockHardwareCanvas.translate(0.0f, f);
            viewGroup.draw(lockHardwareCanvas);
            surface.unlockCanvasAndPost(lockHardwareCanvas);
            PixelCopy.request(surface, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() {
                @Override
                public final void onPixelCopyFinished(int i) {
                    x0 x0Var2 = x0.this;
                    Bitmap bitmap = createBitmap;
                    Surface surface2 = surface;
                    SurfaceTexture surfaceTexture = d;
                    if (i == 0) {
                        x0Var2.a(bitmap);
                    } else {
                        bitmap.recycle();
                        x0Var2.a(null);
                    }
                    surface2.release();
                    surfaceTexture.release();
                }
            }, new Handler());
            return;
        }
        x0Var.a(null);
    }

    private float getScrollStep() {
        return an.M(200.0f);
    }

    private void setModalAccessibility(boolean z) {
        int i;
        int i2;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        setImportantForAccessibility(i);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt != this) {
                    if (z) {
                        i2 = 4;
                    } else {
                        i2 = 0;
                    }
                    childAt.setImportantForAccessibility(i2);
                }
            }
        }
        t01 t01Var = this.w;
        if (t01Var != null) {
            t01Var.i();
        }
        if (z) {
            sendAccessibilityEvent(32);
        }
    }

    public final void a(boolean z) {
        float f;
        if (this.b0 == z) {
            return;
        }
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.b0 = z;
        p01 p01Var = this.a;
        if (p01Var != null) {
            p01Var.b = false;
            p01Var.invalidate();
        }
        setModalAccessibility(z);
        invalidate();
        float f2 = this.c0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new q01(this, (byte) 0));
        this.d0.addListener(new k01(this, (byte) 1));
        this.d0.setInterpolator(d93.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    public final void b(u01 u01Var) {
        ValueAnimator valueAnimator;
        if (this.a == null) {
            return;
        }
        if (this.b != null && (valueAnimator = this.d) != null) {
            valueAnimator.end();
            this.d = null;
        }
        this.b = u01Var;
        u01Var.b(false);
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        o01 c = u01Var.c();
        p01 p01Var = this.a;
        ArrayList<o01> tabs = p01Var.getTabs();
        ArrayList<m01> tabDrawables = p01Var.getTabDrawables();
        m01 m01Var = new m01(p01Var, c);
        m01Var.e.f(true, -1.0f);
        m01Var.f.f(true, 0.0f);
        tabDrawables.add(m01Var);
        tabs.add(0, c);
        for (int i = 0; i < tabDrawables.size(); i++) {
            m01 m01Var2 = tabDrawables.get(i);
            int indexOf = tabs.indexOf(m01Var2.a);
            m01Var2.d = indexOf;
            if (indexOf >= 0) {
                m01Var2.c = indexOf;
            }
        }
        p01Var.n();
        p01Var.o(true);
        p01Var.invalidate();
        n01 n01Var = p01Var.e;
        if (n01Var != null) {
            n01Var.i();
        }
        this.c = m01Var;
        post(new lu0(u01Var, (byte) 10));
        invalidate();
        this.e = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new q01(this, (byte) 2));
        this.d.addListener(new k8(this, c, u01Var, (byte) 2));
        an.n(this.d, 220.0d, 30.0d);
        ValueAnimator valueAnimator3 = this.d;
        valueAnimator3.setDuration(((float) valueAnimator3.getDuration()) * 1.1f);
        this.d.start();
    }

    public final float c(boolean z) {
        return (e(z) - Math.min(3.0f, e(z))) - (Utilities.i(4.0f - e(z), 0.5f, 0.0f) * (Math.min(3.0f, e(z)) / 3.0f));
    }

    @Override
    public final void computeScroll() {
        OverScroller overScroller = this.h;
        if (overScroller.computeScrollOffset()) {
            setScrollOffset(overScroller.getCurrY() / getScrollStep());
            postInvalidateOnAnimation();
        }
    }

    public final float d(boolean z) {
        return Utilities.i(e(z), 1.0f, 0.0f) * ((-getScrollWindow()) / 3.0f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        float f;
        ArrayList arrayList;
        float f2;
        float scrollMin;
        e4a h0;
        int i;
        float f3;
        int i2;
        int i3;
        ArrayList arrayList2;
        int i4;
        float f4;
        float f5;
        float f6;
        float f7;
        int i5;
        Canvas canvas2 = canvas;
        super.dispatchDraw(canvas);
        u01 u01Var = this.b;
        float f8 = 1.0f;
        float f9 = 0.0f;
        int i6 = 1;
        int[] iArr = this.e0;
        int[] iArr2 = this.f0;
        int i7 = 0;
        RectF rectF2 = this.g0;
        if (u01Var != null) {
            getLocationOnScreen(iArr2);
            this.a.getLocationOnScreen(iArr);
            this.a.d(rectF2, 0.0f);
            rectF2.offset(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
            canvas2.save();
            canvas2.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - this.s);
            v01 mo22d = this.b.mo22d();
            float f10 = this.e;
            RectF rectF3 = this.i0;
            float y = mo22d.y(canvas2, rectF2, f10, rectF3, f10);
            if (this.c != null) {
                this.j0.rewind();
                this.j0.addRoundRect(rectF3, y, y, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.j0);
                float d = de9.d(1.0f, this.e, an.M(50.0f), rectF3.top);
                rectF2.set(rectF3.left, d, rectF3.right, an.M(50.0f) + d);
                this.a.setupTab(this.c);
                this.c.a(y, this.e, 1.0f, canvas, rectF2);
                canvas2 = canvas;
                rectF = rectF2;
                canvas2.restore();
            } else {
                canvas2 = canvas2;
                rectF = rectF2;
            }
            canvas2.restore();
        } else {
            rectF = rectF2;
        }
        if (this.c0 <= 0.0f) {
            return;
        }
        canvas2.save();
        View view = this.W;
        RectF rectF4 = this.U;
        if (view != null) {
            view.getLocationOnScreen(iArr);
            getLocationOnScreen(iArr2);
            rectF4.set(iArr[0] - iArr2[0], iArr[1] - iArr2[1], this.W.getWidth() + i5, this.W.getHeight() + (iArr[1] - iArr2[1]));
        } else {
            iArr[1] = 0;
            iArr[0] = 0;
            rectF4.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        canvas2.clipRect(rectF4);
        canvas2.translate(rectF4.left, rectF4.top);
        float width = rectF4.width();
        float height = rectF4.height();
        float f11 = 255.0f;
        if (this.Q != null) {
            this.T.reset();
            float width2 = rectF4.width() / this.Q.getWidth();
            this.T.postScale(width2, width2);
            this.R.setLocalMatrix(this.T);
            this.S.setAlpha((int) (this.c0 * 255.0f));
            canvas2.drawRect(0.0f, 0.0f, width, height, this.S);
        }
        Canvas canvas3 = canvas;
        canvas3.saveLayerAlpha(0.0f, 0.0f, width, height, 255, 31);
        float M = an.M(55.0f) + an.M(40.0f) + an.m;
        float M2 = an.M(68.0f);
        int min = (int) Math.min(an.M(340.0f), 0.95f * width);
        if (an.S1()) {
            f = rectF4.height() * 0.5f;
        } else {
            f = 0.75f * height;
        }
        int i8 = (int) f;
        float f12 = width / 2.0f;
        float f13 = 0.0f;
        int i9 = 0;
        while (true) {
            arrayList = this.V;
            f2 = f11;
            if (i9 >= arrayList.size()) {
                break;
            }
            if (((w01) arrayList.get(i9)).d.d >= 0) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            f13 += f7;
            i9++;
            f11 = f2;
        }
        float f14 = this.f.f(false, f13);
        if (getScrollWindow() <= 0.0f) {
            scrollMin = 0.0f;
        } else {
            scrollMin = ((getScrollMin() - getScrollOffset()) / (getScrollWindow() * 0.15f)) * 0.2f;
        }
        float V1 = an.V1(0.0f, 1.0f - Utilities.i(scrollMin, 1.0f, 0.0f), this.c0);
        int i10 = 0;
        while (true) {
            int i11 = i7;
            if (i10 >= arrayList.size() + 1) {
                break;
            }
            if (i10 == arrayList.size()) {
                f3 = M2;
                i3 = min;
                f4 = V1;
                i2 = i10;
                arrayList2 = arrayList;
                f6 = f8;
                i = i6;
                f5 = M;
            } else {
                w01 w01Var = (w01) arrayList.get(i10);
                i = i6;
                if (i10 < arrayList.size()) {
                    m01 m01Var = w01Var.d;
                }
                m01 m01Var2 = w01Var.d;
                float f15 = f8;
                float[] fArr = w01Var.h;
                float f16 = f9;
                float[] fArr2 = w01Var.g;
                float f17 = M;
                Matrix matrix = w01Var.f;
                float c = (f14 - f15) - m01Var2.c();
                f3 = M2;
                i2 = i10;
                float max = (c - Math.max(getScrollMin(), getScrollOffset())) / getScrollWindow();
                float min2 = (Math.min(5.0f, c) * an.M(6.0f)) + f17;
                float f18 = i8;
                float f19 = ((((height - f3) - (0.26f * f18)) - min2) * max) + min2;
                float f20 = min / 2.0f;
                i3 = min;
                arrayList2 = arrayList;
                RectF rectF5 = this.h0;
                rectF5.set(f12 - f20, f19, f12 + f20, f19 + f18);
                if ((rectF5.top > height || rectF5.bottom < f16 || V1 < 0.1f) && c < f14 - 3.0f) {
                    i4 = i;
                } else {
                    i4 = i11;
                }
                boolean z = i4;
                this.a.d(rectF, Utilities.i(m01Var2.c(), f15, f16));
                rectF.offset(this.a.getX(), this.a.getY());
                an.e2(V1, rectF, rectF5, rectF5);
                p01 p01Var = this.a;
                if (p01Var != null) {
                    p01Var.setupTab(m01Var2);
                }
                if (rectF5.top <= height && rectF5.bottom >= 0.0f) {
                    canvas3.save();
                    w01Var.a.set(rectF5);
                    matrix.reset();
                    fArr2[i11] = rectF5.left;
                    float f21 = rectF5.top;
                    fArr2[i] = f21;
                    float f22 = rectF5.right;
                    fArr2[2] = f22;
                    fArr2[3] = f21;
                    fArr2[4] = f22;
                    fArr2[5] = (rectF5.height() * 1.0f) + f21;
                    fArr2[6] = rectF5.left;
                    fArr2[7] = (rectF5.height() * 1.0f) + rectF5.top;
                    fArr[i11] = rectF5.left;
                    fArr[i] = rectF5.top - an.M(0.0f);
                    fArr[2] = rectF5.right;
                    fArr[3] = rectF5.top - an.M(0.0f);
                    float f23 = V1 * 1.0f;
                    fArr[4] = (an.V1(1.0f, 0.83f, f23) * (rectF5.width() / 2.0f)) + rectF5.centerX();
                    fArr[5] = (an.V1(1.0f, 0.6f, f23) * ((rectF5.height() * 1.0f) + an.M(0.0f))) + (rectF5.top - an.M(0.0f));
                    fArr[6] = rectF5.centerX() - (an.V1(1.0f, 0.83f, f23) * (rectF5.width() / 2.0f));
                    fArr[7] = (an.V1(1.0f, 0.6f, f23) * ((rectF5.height() * 1.0f) + an.M(0.0f))) + (rectF5.top - an.M(0.0f));
                    matrix.setPolyToPoly(fArr2, 0, fArr, 0, 4);
                    canvas3.concat(matrix);
                    float V12 = an.V1(m01Var2.b(), 1.0f, this.c0);
                    float V13 = an.V1(Utilities.l((c - f14) + 2.0f), 1.0f, Utilities.l((V1 - 0.1f) / 0.8f));
                    f6 = 1.0f;
                    f4 = V1;
                    f5 = f17;
                    Canvas canvas4 = canvas3;
                    w01Var.b(canvas4, rectF5, z, V12, f23, V13);
                    canvas3 = canvas4;
                    canvas3.restore();
                } else {
                    f4 = V1;
                    f5 = f17;
                    f6 = 1.0f;
                }
            }
            i10 = i2 + 1;
            M = f5;
            V1 = f4;
            i6 = i;
            i7 = i11;
            f8 = f6;
            M2 = f3;
            min = i3;
            arrayList = arrayList2;
            f9 = 0.0f;
        }
        float f24 = M;
        int i12 = i6;
        canvas3.save();
        if (this.n0 == null) {
            this.n0 = new t63((byte) 13);
        }
        RectF rectF6 = an.P;
        rectF6.set(0.0f, 0.0f, width, f24);
        this.n0.l(canvas3, rectF6, i12, this.c0);
        canvas3.restore();
        canvas3.restore();
        if (this.k0 == null) {
            this.k0 = new eod(qo6.M0(2131753054, null), 14.0f, an.o());
        }
        if (this.m0 == null || this.l0 != ord.I.o()) {
            boolean o = ord.I.o();
            this.l0 = o;
            if (o) {
                h0 = ord.h0(64, 64, 64, 64, 553648127, 872415231, 872415231);
                this.m0 = h0;
            } else {
                h0 = ord.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688);
                this.m0 = h0;
            }
            h0.setCallback(this);
        }
        float M3 = this.k0.c + an.M(24.0f);
        float f25 = (width - M3) / 2.0f;
        this.m0.setBounds((int) f25, (int) ((f24 - (an.M(95.0f) / 2.0f)) - an.M(14.0f)), (int) ((M3 + width) / 2.0f), (int) ((f24 - (an.M(95.0f) / 2.0f)) + an.M(14.0f)));
        this.m0.setAlpha((int) (this.c0 * f2));
        this.m0.draw(canvas3);
        this.k0.c(f25 + an.M(12.0f), f24 - (an.M(95.0f) / 2.0f), this.c0, -1, canvas3);
        canvas.restore();
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        t01 t01Var;
        if (this.c0 > 0.0f && (t01Var = this.w) != null && t01Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x01.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float e(boolean z) {
        float f;
        float f2 = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                break;
            }
            if (((w01) arrayList.get(i)).d.d >= 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            f2 += f;
            i++;
        }
        if (z) {
            return this.f.f(false, f2);
        }
        return f2;
    }

    public final void f() {
        float f;
        m01 m01Var;
        p01 p01Var = this.a;
        if (p01Var != null && (p01Var.getParent() instanceof View)) {
            HashSet hashSet = nz0.e1;
            if (!hashSet.isEmpty()) {
                Iterator it = new HashSet(hashSet).iterator();
                while (it.hasNext()) {
                    ((nz0) it.next()).m(true);
                }
                an.i3(new lu0(this, (byte) 11), 100L);
                return;
            }
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.d = null;
            }
            View view = (View) this.a.getParent();
            this.W = view;
            int[] iArr = this.e0;
            if (view != null) {
                view.getLocationOnScreen(iArr);
            } else {
                iArr[1] = 0;
                iArr[0] = 0;
            }
            int[] iArr2 = this.f0;
            getLocationOnScreen(iArr2);
            int i = iArr[0] - iArr2[0];
            int i2 = iArr[1] - iArr2[1];
            this.U.set(i, iArr[1] - iArr2[1], this.W.getWidth() + i, this.W.getHeight() + i2);
            View view2 = this.W;
            an.n0 = true;
            this.Q = an.l2(14.0f, 14, view2);
            an.n0 = false;
            Paint paint = new Paint(1);
            this.S = paint;
            Bitmap bitmap = this.Q;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            this.R = bitmapShader;
            paint.setShader(bitmapShader);
            ColorMatrix colorMatrix = new ColorMatrix();
            if (ord.I.o()) {
                f = 0.08f;
            } else {
                f = 0.25f;
            }
            an.i(colorMatrix, f);
            this.S.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            this.T = new Matrix();
            ArrayList arrayList = this.V;
            arrayList.clear();
            ArrayList<o01> tabs = this.a.getTabs();
            ArrayList<m01> tabDrawables = this.a.getTabDrawables();
            for (int size = tabs.size() - 1; size >= 0; size--) {
                o01 o01Var = tabs.get(size);
                int i3 = 0;
                while (true) {
                    if (i3 < tabDrawables.size()) {
                        m01Var = tabDrawables.get(i3);
                        if (m01Var.a == o01Var) {
                            break;
                        }
                        i3++;
                    } else {
                        m01Var = null;
                        break;
                    }
                }
                if (m01Var != null) {
                    arrayList.add(new w01(this, o01Var, m01Var));
                }
            }
            this.f.f(true, arrayList.size());
            setScrollOffset(getScrollMax());
            a(true);
        }
    }

    public float getScrollMax() {
        return c(true);
    }

    public float getScrollMin() {
        return d(true);
    }

    public float getScrollOffset() {
        return this.P;
    }

    public float getScrollRange() {
        return e(true);
    }

    public float getScrollWindow() {
        return Math.min(3.0f, getScrollRange());
    }

    public final void h(float f) {
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.P, f);
        this.a0 = ofFloat;
        ofFloat.addUpdateListener(new q01(this, (byte) 1));
        this.a0.setDuration(250L);
        this.a0.setInterpolator(d93.h);
        this.a0.start();
    }

    public void setScrollOffset(float f) {
        this.P = f;
    }

    public void setTabsView(p01 p01Var) {
        this.a = p01Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.m0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void setSlowerDismiss(boolean z) {
    }
}
