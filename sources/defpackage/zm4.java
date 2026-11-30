package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.provider.Settings;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import org.telegram.messenger.a;
public final class zm4 {
    public static final upa W = new upa(new oj4((byte) 8), new oj4((byte) 9));
    public static final upa X = new upa(new oj4((byte) 10), new oj4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public pta G;
    public pta H;
    public u2a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final wh8 a;
    public final th8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public ym4 j;
    public rm4 k;
    public xh8 l;
    public View m;
    public ImageView n;
    public rm4 o;
    public ImageView p;
    public xm4 q;
    public wm4 r;
    public ScaleGestureDetector s;
    public yj3 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final qic I = new qic(false);
    public final float[] S = new float[2];
    public final om4 T = new om4(this, (byte) 2);
    public final sm4 U = new sm4(this, (byte) 0);
    public final sm4 V = new sm4(this, (byte) 1);

    public zm4(wh8 wh8Var, Activity activity) {
        this.a = wh8Var;
        th8 th8Var = wh8Var.a;
        this.b = th8Var;
        this.c = activity;
        this.d = th8Var.R() == 1;
    }

    public static float e(float f, float f2) {
        return xxe.a(f, n(), (hl.q.y - f2) - n());
    }

    public static int j(float f) {
        float f2;
        Point point = hl.q;
        float min = Math.min(point.x, point.y);
        if (f >= 1.0f) {
            f2 = 0.35f;
        } else {
            f2 = 0.6f;
        }
        return (int) (min * f2);
    }

    public static void k(RectF rectF, int i, int i2) {
        float f;
        float n;
        float n2;
        if (i > 0 && i2 > 0) {
            f = i2 / i;
        } else {
            f = 0.5625f;
        }
        SharedPreferences sharedPreferences = (SharedPreferences) zh4.K(false).b;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        if (f3 != -1.0f) {
            n = p(f3, j);
        } else {
            n = (hl.q.x - j) - n();
        }
        if (f4 != -1.0f) {
            n2 = e(f4, j2);
        } else {
            n2 = n();
        }
        float f5 = n2 + hl.m;
        rectF.set(n, f5, j + n, j2 + f5);
    }

    public static float n() {
        return hl.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = hl.q.x;
        if (f3 >= i / 2.0f) {
            return (i - f2) - n();
        }
        return n();
    }

    public final void a() {
        boolean z;
        Context context;
        int i;
        if (this.h) {
            return;
        }
        if (!this.d && this.b.D() && Settings.canDrawOverlays(this.c)) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        if (z) {
            context = a.b;
        } else {
            context = this.c;
        }
        this.e = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParams = this.f;
        layoutParams.token = null;
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (this.g) {
            if (Build.VERSION.SDK_INT >= 26) {
                i = 2038;
            } else {
                i = 2002;
            }
            layoutParams.type = i;
        } else {
            layoutParams.type = 2;
        }
        boolean v = this.b.v();
        this.i = v;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (v) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            hl.t3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            rc3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final boolean b() {
        if (!this.N && !this.K && !this.u && !this.s.isInProgress() && this.R) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        th8 th8Var = this.b;
        if (!th8Var.z0()) {
            return false;
        }
        long k = th8Var.k();
        long duration = th8Var.getDuration();
        if (k == -9223372036854775807L || duration < 15000) {
            return false;
        }
        return true;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.z) {
            hl.r(this.V);
            this.z = false;
        }
        hl.r(this.U);
        hl.r(this.T);
        wm4 wm4Var = this.r;
        if (wm4Var != null) {
            wm4Var.removeCallbacks(wm4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.S();
    }

    public final void f(a68 a68Var) {
        m();
        xh8 xh8Var = this.l;
        this.l = null;
        if (xh8Var != null) {
            hl.C2(xh8Var);
        }
        View view = this.m;
        if (view != null) {
            hl.C2(view);
            this.m = null;
        }
        a68Var.run();
        if (xh8Var != null) {
            SurfaceTexture surfaceTexture = xh8Var.a;
            xh8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        ym4 ym4Var = this.j;
        if (ym4Var != null && ym4Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            rectF.set(i, i2, i + this.A, i2 + this.B);
            return;
        }
        float f = this.E;
        float f2 = this.F + hl.m;
        rectF.set(f, f2, this.A + f, this.B + f2);
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - hl.q.x);
    }

    public final int i() {
        float f;
        th8 th8Var = this.b;
        int T = th8Var.T();
        int o0 = th8Var.o0();
        if (T > 0 && o0 > 0) {
            f = o0 / T;
        } else {
            f = 0.5625f;
        }
        return j(f);
    }

    public final void l() {
        if (this.b.i()) {
            this.K = false;
        }
        u();
        s();
        t();
        wm4 wm4Var = this.r;
        if (wm4Var != null) {
            wm4Var.invalidate();
        }
    }

    public final void m() {
        if (!this.h) {
            return;
        }
        this.h = false;
        try {
            this.e.removeViewImmediate(this.j);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void o() {
        this.O = true;
        d();
        this.G.d();
        this.H.d();
        float f = this.E;
        int i = this.A;
        float f2 = hl.q.x;
        if ((i / 2.0f) + f < f2 / 2.0f) {
            f2 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new sm1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new tm4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(v43.f);
        ofFloat.start();
    }

    public final void q(boolean z) {
        if (this.o == null) {
            return;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
        this.y = duration;
        duration.setInterpolator(v43.f);
        this.y.addUpdateListener(new gi4(this, (byte) 3));
        this.y.addListener(new tm4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        th8 th8Var = this.b;
        if (th8Var.i()) {
            th8Var.b();
        } else {
            if (this.K) {
                th8Var.g(0L);
                this.K = false;
            }
            th8Var.j();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        sm4 sm4Var = this.U;
        hl.r(sm4Var);
        if (this.b.i()) {
            this.p.setImageResource(2131232563);
            hl.e3(sm4Var, 500L);
            return;
        }
        boolean z = this.K;
        ImageView imageView = this.p;
        if (z) {
            imageView.setImageResource(2131232565);
        } else {
            imageView.setImageResource(2131232564);
        }
    }

    public final void t() {
        if (this.q != null && !this.K) {
            th8 th8Var = this.b;
            long duration = th8Var.getDuration();
            if (duration > 0) {
                this.L = ((float) th8Var.k()) / ((float) duration);
            }
            this.M = Math.max(this.M, th8Var.p0());
            this.q.invalidate();
        }
    }

    public final void u() {
        if (this.h) {
            boolean v = this.b.v();
            boolean z = this.i;
            if (v != z) {
                this.i = !z;
                WindowManager.LayoutParams layoutParams = this.f;
                if (!z) {
                    layoutParams.flags |= 8192;
                } else {
                    layoutParams.flags &= -8193;
                }
                v();
            }
        }
    }

    public final void v() {
        if (this.h) {
            try {
                this.e.updateViewLayout(this.j, this.f);
            } catch (IllegalArgumentException unused) {
                pta ptaVar = this.G;
                if (ptaVar != null) {
                    ptaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
