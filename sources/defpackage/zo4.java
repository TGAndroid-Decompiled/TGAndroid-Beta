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
public final class zo4 {
    public static final dta W = new dta(new ol4((byte) 8), new ol4((byte) 9));
    public static final dta X = new dta(new ol4((byte) 10), new ol4((byte) 11));
    public int A;
    public int B;
    public float E;
    public float F;
    public axa G;
    public axa H;
    public v5a J;
    public boolean K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public boolean R;
    public final zk8 a;
    public final wk8 b;
    public final Activity c;
    public final boolean d;
    public WindowManager e;
    public boolean g;
    public boolean h;
    public boolean i;
    public yo4 j;
    public ro4 k;
    public al8 l;
    public View m;
    public ImageView n;
    public ro4 o;
    public ImageView p;
    public xo4 q;
    public wo4 r;
    public ScaleGestureDetector s;
    public yi4 t;
    public boolean u;
    public boolean v;
    public View w;
    public boolean x;
    public ValueAnimator y;
    public boolean z;
    public final WindowManager.LayoutParams f = new WindowManager.LayoutParams();
    public float C = 1.0f;
    public float D = 1.4f;
    public final hmc I = new hmc(false);
    public final float[] S = new float[2];
    public final po4 T = new po4(this, (byte) 2);
    public final so4 U = new so4(this, (byte) 0);
    public final so4 V = new so4(this, (byte) 1);

    public zo4(zk8 zk8Var, Activity activity) {
        this.a = zk8Var;
        wk8 wk8Var = zk8Var.a;
        this.b = wk8Var;
        this.c = activity;
        this.d = wk8Var.N() == 1;
    }

    public static float e(float f, float f2) {
        return p1f.a(f, n(), (pl.q.y - f2) - n());
    }

    public static int j(float f) {
        float f2;
        Point point = pl.q;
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
        SharedPreferences sharedPreferences = (SharedPreferences) ap3.z(false).a;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        if (f3 != -1.0f) {
            n = p(f3, j);
        } else {
            n = (pl.q.x - j) - n();
        }
        if (f4 != -1.0f) {
            n2 = e(f4, j2);
        } else {
            n2 = n();
        }
        float f5 = n2 + pl.m;
        rectF.set(n, f5, j + n, j2 + f5);
    }

    public static float n() {
        return pl.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = pl.q.x;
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
        if (!this.d && this.b.z() && Settings.canDrawOverlays(this.c)) {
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
        boolean s = this.b.s();
        this.i = s;
        WindowManager.LayoutParams layoutParams2 = this.f;
        layoutParams2.flags = 520;
        if (s) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.A;
        layoutParams2.height = this.B;
        layoutParams2.x = (int) this.E;
        layoutParams2.y = (int) this.F;
        try {
            pl.u3(this.e, this.j, layoutParams2);
            this.e.addView(this.j, this.f);
            this.h = true;
            ee3.e("floating window added, overlay=" + this.g);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final boolean b() {
        if (!this.N && !this.K && !this.u && !this.s.isInProgress() && this.R) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        wk8 wk8Var = this.b;
        if (!wk8Var.B0()) {
            return false;
        }
        long k = wk8Var.k();
        long duration = wk8Var.getDuration();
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
            pl.r(this.V);
            this.z = false;
        }
        pl.r(this.U);
        pl.r(this.T);
        wo4 wo4Var = this.r;
        if (wo4Var != null) {
            wo4Var.removeCallbacks(wo4Var.b);
        }
        this.R = false;
        this.u = false;
        this.w = null;
        this.b.P();
    }

    public final void f(vj8 vj8Var) {
        m();
        al8 al8Var = this.l;
        this.l = null;
        if (al8Var != null) {
            pl.D2(al8Var);
        }
        View view = this.m;
        if (view != null) {
            pl.D2(view);
            this.m = null;
        }
        vj8Var.run();
        if (al8Var != null) {
            SurfaceTexture surfaceTexture = al8Var.a;
            al8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        yo4 yo4Var = this.j;
        if (yo4Var != null && yo4Var.isAttachedToWindow()) {
            int[] iArr = new int[2];
            this.j.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            rectF.set(i, i2, i + this.A, i2 + this.B);
            return;
        }
        float f = this.E;
        float f2 = this.F + pl.m;
        rectF.set(f, f2, this.A + f, this.B + f2);
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.E), (this.E + this.A) - pl.q.x);
    }

    public final int i() {
        float f;
        wk8 wk8Var = this.b;
        int Q = wk8Var.Q();
        int n0 = wk8Var.n0();
        if (Q > 0 && n0 > 0) {
            f = n0 / Q;
        } else {
            f = 0.5625f;
        }
        return j(f);
    }

    public final void l() {
        if (this.b.g()) {
            this.K = false;
        }
        u();
        s();
        t();
        wo4 wo4Var = this.r;
        if (wo4Var != null) {
            wo4Var.invalidate();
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
            ef4.g(e, true);
        }
    }

    public final void o() {
        this.O = true;
        d();
        this.G.d();
        this.H.d();
        float f = this.E;
        int i = this.A;
        float f2 = pl.q.x;
        if ((i / 2.0f) + f < f2 / 2.0f) {
            f2 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new rn1(this, this.j.getAlpha(), (byte) 5));
        ofFloat.addListener(new to4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(j63.f);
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
        duration.setInterpolator(j63.f);
        this.y.addUpdateListener(new zb4(this, (byte) 10));
        this.y.addListener(new to4(this, (byte) 1));
        this.y.start();
    }

    public final void r() {
        wk8 wk8Var = this.b;
        if (wk8Var.g()) {
            wk8Var.b();
        } else {
            if (this.K) {
                wk8Var.d(0L);
                this.K = false;
            }
            wk8Var.j();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.p == null) {
            return;
        }
        so4 so4Var = this.U;
        pl.r(so4Var);
        if (this.b.g()) {
            this.p.setImageResource(2131232568);
            pl.f3(so4Var, 500L);
            return;
        }
        boolean z = this.K;
        ImageView imageView = this.p;
        if (z) {
            imageView.setImageResource(2131232570);
        } else {
            imageView.setImageResource(2131232569);
        }
    }

    public final void t() {
        if (this.q != null && !this.K) {
            wk8 wk8Var = this.b;
            long duration = wk8Var.getDuration();
            if (duration > 0) {
                this.L = ((float) wk8Var.k()) / ((float) duration);
            }
            this.M = Math.max(this.M, wk8Var.o0());
            this.q.invalidate();
        }
    }

    public final void u() {
        if (this.h) {
            boolean s = this.b.s();
            boolean z = this.i;
            if (s != z) {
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
                axa axaVar = this.G;
                if (axaVar != null) {
                    axaVar.d();
                    this.H.d();
                }
            }
        }
    }
}
