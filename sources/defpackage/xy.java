package defpackage;

import android.animation.AnimatorSet;
import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
public abstract class xy extends Dialog {
    public static final DecelerateInterpolator q0 = new DecelerateInterpolator(1.5f);
    public static final xa4 r0 = new xa4((byte) 0);
    public byte E;
    public Interpolator F;
    public boolean G;
    public final py H;
    public final qy I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public p1 O;
    public boolean P;
    public int Q;
    public DialogInterface.OnDismissListener R;
    public skc S;
    public wy T;
    public boolean U;
    public final oy V;
    public boolean W;
    public float X;
    public float Y;
    public TimeAnimator Z;
    public final hvb a;
    public float a0;
    public final uy b;
    public int b0;
    public final View c;
    public int c0;
    public f22 d;
    public boolean d0;
    public final n25 e;
    public final oy e0;
    public final y9 f;
    public boolean f0;
    public int g0;
    public final boolean h;
    public int h0;
    public final Paint i0;
    public final Rect j0;
    public float k0;
    public float l0;
    public VelocityTracker m0;
    public final byte n;
    public int n0;
    public boolean o0;
    public final int[] p0;
    public final Drawable r;
    public final int s;
    public final int w;
    public w22 x;
    public AnimatorSet y;

    public xy(Context context, hvb hvbVar) {
        super(context, 2131755352);
        this.e = new n25();
        y9 y9Var = new y9(new oy(this, (byte) 0));
        this.f = y9Var;
        this.h = true;
        this.n = (byte) 51;
        this.F = j63.h;
        py pyVar = new py(this, new oy(this, (byte) 1), (byte) 0);
        this.H = pyVar;
        this.J = true;
        this.K = true;
        this.T = wy.j;
        this.V = new oy(this, (byte) 2);
        this.b0 = -1;
        this.e0 = new oy(this, (byte) 3);
        this.i0 = new Paint();
        this.j0 = new Rect();
        this.n0 = -1;
        this.p0 = new int[2];
        this.a = hvbVar;
        Window window = getWindow();
        pl.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = a10.e(context, 2131232752);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.h5, hvbVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        uy uyVar = new uy(this, context);
        this.b = uyVar;
        this.c = new View(context);
        uyVar.setClipChildren(false);
        uyVar.setClipToPadding(false);
        if (i >= 30) {
            uyVar.setSystemUiVisibility(1792);
        } else {
            uyVar.setSystemUiVisibility(1280);
        }
        y9Var.setAlpha(0);
        m0 m0Var = new m0(this, (byte) 22);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(uyVar, m0Var);
        qy qyVar = new qy(this, uyVar);
        this.I = qyVar;
        pyVar.E = qyVar;
        pyVar.F = uyVar;
        qyVar.d.add(pyVar);
        pyVar.I = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            ef4.g(e, false);
        }
    }

    @Override
    public void dismiss() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy.dismiss():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.N) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.n0) {
                        if (motionEvent.getActionIndex() == 0) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        this.n0 = motionEvent.getPointerId(i3);
                    }
                } else {
                    this.n0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                }
            } else {
                this.o0 = true;
            }
        } else {
            this.k0 = motionEvent.getRawX();
            this.l0 = motionEvent.getRawY();
            this.n0 = motionEvent.getPointerId(0);
            this.o0 = false;
            VelocityTracker velocityTracker = this.m0;
            if (velocityTracker == null) {
                this.m0 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
        }
        VelocityTracker velocityTracker2 = this.m0;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.b0 >= 0 && motionEvent.getActionMasked() == 1) {
            uy uyVar = this.b;
            float scaledTouchSlop = ViewConfiguration.get(uyVar.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.k0;
            float rawY = motionEvent.getRawY() - this.l0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = uyVar.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.p0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + i) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + i2 && this.b0 >= 0) {
                            this.d0 = true;
                            oy oyVar = this.e0;
                            pl.r(oyVar);
                            pl.f3(oyVar, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i > 0 && f3 > f && f4 > f2 && !pl.n0) {
            Paint paint = this.i0;
            paint.setColor(-16777216);
            paint.setAlpha(i);
            canvas.drawRect(f, f2, f3, f4, paint);
        }
    }

    public final void f() {
        pl.r(this.e0);
        this.b0 = -1;
        this.d0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(tad tadVar) {
        if (this.L) {
            if (Build.VERSION.SDK_INT < 30) {
                qad qadVar = tadVar.a;
                int i = qadVar.f(8).d;
                nu5 g = qadVar.g(2);
                nu5 f = qadVar.f(519);
                if (i <= Math.max(Math.max(g.a, g.c), Math.max(g.d, Math.max(f.d, Math.max(f.a, f.c))))) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void j(View view) {
        if (view != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                if (inputMethodManager != null && inputMethodManager.isActive()) {
                    if (Build.VERSION.SDK_INT < 30 && this.T.g > 0 && view.getWindowToken() == this.b.getWindowToken()) {
                        boolean r = r(false);
                        if (!inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new sy(this, this.c0)) && r) {
                            t();
                            return;
                        }
                        return;
                    }
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    public final boolean k() {
        if (!this.W) {
            if (this.L) {
                if (!this.U) {
                    qy qyVar = this.I;
                    if (qyVar == null || qyVar.c <= 0) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean l() {
        if (!m() && o()) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        if (Math.min(this.g0, this.h0) >= pl.M(600.0f)) {
            return true;
        }
        return false;
    }

    public final boolean n(float f, float f2) {
        f22 f22Var = this.d;
        if (f22Var != null) {
            if (this.N || (this.O == null && !this.P && this.E != 1)) {
                int left = f22Var.getLeft();
                int i = this.w;
                if (f >= left + i && f <= this.d.getRight() - i) {
                    float y = this.d.getY();
                    w22 w22Var = (w22) this;
                    w22Var.T();
                    if (f2 >= y + w22Var.f3.u) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o() {
        if (this.g0 > this.h0) {
            return true;
        }
        return false;
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        uy uyVar = this.b;
        setContentView(uyVar, layoutParams);
        if (lvb.w0(null, lvb.s8, true) == -1) {
            uyVar.setSystemUiVisibility(uyVar.getSystemUiVisibility() | 8192);
        }
        this.d.setVisibility(4);
        uyVar.addView(this.d, 0, j0f.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        uyVar.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        pl.m(attributes);
        attributes.preferredRefreshRate = pl.s;
        window.setAttributes(attributes);
        x();
    }

    public abstract void q();

    public final boolean r(boolean z) {
        w22 w22Var;
        k22 k22Var;
        k22 k22Var2;
        long j;
        if (Build.VERSION.SDK_INT >= 30 || this.b0 >= 0 || this.T.g <= 0 || !this.L || (((k22Var = (w22Var = (w22) this).H1) != null && !k22Var.b()) || ((k22Var2 = w22Var.I1) != null && !k22Var2.b()))) {
            return false;
        }
        this.b0 = 0;
        this.c0++;
        this.d0 = false;
        w(false, true);
        if (z) {
            j = 2500;
        } else {
            j = 400;
        }
        oy oyVar = this.e0;
        pl.r(oyVar);
        pl.f3(oyVar, j);
        if (w22Var.d == null) {
            return true;
        }
        k22 k22Var3 = w22Var.H1;
        if (k22Var3 != null && k22Var3.getImeMode() == 1) {
            w22Var.v3 = true;
            w22Var.d.requestLayout();
            return true;
        }
        w22Var.h1(false);
        return true;
    }

    public final void s() {
        this.T = wy.j;
        this.G = false;
        this.W = false;
        TimeAnimator timeAnimator = this.Z;
        if (timeAnimator != null) {
            this.Z = null;
            timeAnimator.cancel();
        }
        f();
        this.a0 = 0.0f;
        qy qyVar = this.I;
        if (qyVar != null) {
            qyVar.c = 0;
        }
        this.U = false;
        oy oyVar = this.V;
        uy uyVar = this.b;
        uyVar.removeCallbacks(oyVar);
        py pyVar = this.H;
        pl.r(pyVar.y);
        pyVar.s = (byte) 1;
        pyVar.w = 0;
        pyVar.x = 0;
        pyVar.H = 0;
        pyVar.G = 0;
        pyVar.r = null;
        pyVar.k(null, false);
        ((w22) this).Q0();
        if (uyVar.isAttachedToWindow()) {
            uyVar.requestApplyInsets();
        }
    }

    @Override
    public void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        super.show();
        x();
        s();
        this.N = false;
        c();
        this.f.setAlpha(0);
        f22 f22Var = this.d;
        f22Var.setTranslationY(Math.max(f22Var.getHeight(), this.b.getHeight()));
        p1 p1Var = this.O;
        if (p1Var != null) {
            pl.r(p1Var);
        }
        this.Q = 2;
        p1 p1Var2 = new p1(this, (byte) 3);
        this.O = p1Var2;
        pl.f3(p1Var2, 150L);
    }

    public final void t() {
        if (this.b0 >= 0) {
            f();
            w(true, false);
            w22 w22Var = (w22) this;
            if (w22Var.d == null) {
                return;
            }
            k22 k22Var = w22Var.H1;
            if (k22Var != null && k22Var.getImeMode() == 1) {
                w22Var.v3 = true;
                w22Var.d.requestLayout();
                return;
            }
            w22Var.h1(true);
        }
    }

    public final void u(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5 = this.L;
        boolean z6 = false;
        if (z5 == z) {
            boolean z7 = this.M;
            if (z && z2) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z7 == z4) {
                return;
            }
        }
        if (z5 != z) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.L = z;
        if (z && z2) {
            z6 = true;
        }
        this.M = z6;
        x();
        if (z3) {
            this.b.requestApplyInsets();
        }
    }

    public final void v(View view) {
        if (view == null) {
            return;
        }
        if (this.b0 >= 0) {
            this.d0 = true;
            oy oyVar = this.e0;
            pl.r(oyVar);
            pl.f3(oyVar, 400L);
        }
        pl.G3(view);
    }

    public final void w(boolean z, boolean z2) {
        long j;
        long j2;
        Interpolator interpolator;
        float f;
        float f2;
        this.W = false;
        TimeAnimator timeAnimator = this.Z;
        if (timeAnimator != null) {
            this.Z = null;
            timeAnimator.cancel();
        }
        this.W = true;
        this.X = this.a0;
        this.Y = 0.0f;
        if (z2) {
            j = 32;
        } else {
            j = 0;
        }
        final long j3 = j;
        if (z2) {
            j2 = 180;
        } else if (z) {
            j2 = 200;
        } else {
            j2 = 160;
        }
        final long j4 = j2;
        if (z) {
            interpolator = q0;
        } else {
            interpolator = r0;
        }
        final Interpolator interpolator2 = interpolator;
        float f3 = 1.0f;
        if (Build.VERSION.SDK_INT >= 33) {
            f = ValueAnimator.getDurationScale();
        } else {
            Typeface typeface = pl.a;
            try {
                f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
            } catch (Exception unused) {
                f = 1.0f;
            }
        }
        float f4 = (float) (j3 + j4);
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i > 0) {
            f3 = f;
        }
        final float f5 = f4 * f3;
        if (i > 0) {
            f2 = f * 34.0f;
        } else {
            f2 = f5;
        }
        TimeAnimator timeAnimator2 = new TimeAnimator();
        final float[] fArr = new float[1];
        final float f6 = f2;
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f5, f6, j3, j4, interpolator2) {
            public final float[] b;
            public final float c;
            public final float d;
            public final byte e;
            public final short f;
            public final Interpolator g;

            {
                this.e = (int) j3;
                this.f = (int) j4;
                this.g = interpolator2;
            }

            @Override
            public final void onTimeUpdate(TimeAnimator timeAnimator3, long j5, long j6) {
                long j7 = this.e;
                long j8 = this.f;
                xy xyVar = xy.this;
                if (xyVar.Z != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float f7 = fArr2[0];
                float f8 = this.c;
                float min = Math.min(f8, Math.min((float) j6, this.d) + f7);
                fArr2[0] = min;
                xyVar.Y = this.g.getInterpolation(p1f.a((((min / f8) * ((float) (j7 + j8))) - ((float) j7)) / ((float) j8), 0.0f, 1.0f));
                if (fArr2[0] >= f8) {
                    xyVar.Z = null;
                    xyVar.W = false;
                    timeAnimator3.cancel();
                }
                xyVar.q();
            }
        });
        this.Z = timeAnimator2;
        timeAnimator2.start();
    }

    public final void x() {
        int i;
        int i2;
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (Build.VERSION.SDK_INT < 30 && this.L) {
                i = 16;
            } else {
                i = 48;
            }
            boolean z = this.L;
            if (z && this.M) {
                i |= 4;
            }
            int i3 = attributes.flags;
            if (z) {
                i2 = (-131073) & i3;
            } else {
                i2 = 131072 | i3;
            }
            if (attributes.softInputMode == i && i3 == i2) {
                return;
            }
            attributes.softInputMode = i;
            attributes.flags = i2;
            window.setAttributes(attributes);
        }
    }

    public void p() {
    }
}
