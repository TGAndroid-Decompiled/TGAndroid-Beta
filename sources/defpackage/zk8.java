package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
public final class zk8 implements hmc {
    public js5 a;
    public dr4 b;
    public long c;
    public int d;
    public Executor e;
    public final dl8 f;

    public zk8(dl8 dl8Var, Context context) {
        this.f = dl8Var;
        hic.O(context);
        hs5 hs5Var = js5.b;
        this.a = te9.e;
        this.e = dl8.q;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final Surface b() {
        w2f.p(false);
        throw null;
    }

    @Override
    public final void c(Surface surface, hsa hsaVar) {
        dl8 dl8Var = this.f;
        Pair pair = dl8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((hsa) dl8Var.l.second).equals(hsaVar)) {
            return;
        }
        dl8Var.l = Pair.create(surface, hsaVar);
        int i = hsaVar.a;
    }

    @Override
    public final void d() {
        dl8 dl8Var = this.f;
        if (dl8Var.d) {
            dl8Var.e.d();
        }
    }

    @Override
    public final void e(float f) {
        dl8 dl8Var = this.f;
        dl8Var.i.c(f);
        dl8Var.e.e(f);
    }

    @Override
    public final void f() {
        dl8 dl8Var = this.f;
        if (dl8Var.d) {
            dl8Var.e.f();
        }
    }

    @Override
    public final void g(dr4 dr4Var, long j, int i, List list) {
        w2f.p(false);
        this.a = js5.q(list);
        this.b = dr4Var;
        cr4 a = dr4Var.a();
        sn2 sn2Var = dr4Var.L;
        if (sn2Var == null || !sn2Var.d()) {
            sn2Var = sn2.h;
        }
        a.K = sn2Var;
        new dr4(a);
        throw null;
    }

    @Override
    public final void h(long j) {
        this.c = j;
    }

    @Override
    public final void i() {
        dl8 dl8Var = this.f;
        if (dl8Var.o >= -9223372036854775807L) {
            dl8Var.e.i();
        }
    }

    @Override
    public final void j(int i) {
        this.f.e.j(i);
    }

    @Override
    public final void k() {
        int i = hsa.c.a;
        this.f.l = null;
    }

    @Override
    public final boolean l(long j, xq6 xq6Var) {
        long j2;
        long j3;
        int i;
        w2f.p(false);
        long j4 = j + this.c;
        dl8 dl8Var = this.f;
        xkc xkcVar = dl8Var.i;
        if (xkcVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * xkcVar.c) + xkcVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = dl8Var.h;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                ar6 ar6Var = xq6Var.c;
                iq6 iq6Var = xq6Var.a;
                int i2 = xq6Var.b;
                Trace.beginSection("dropVideoBuffer");
                iq6Var.c(i2);
                Trace.endSection();
                ar6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = dl8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override
    public final boolean m(dr4 dr4Var) {
        boolean z;
        boolean z2;
        dl8 dl8Var = this.f;
        boolean z3 = true;
        if (dl8Var.n == 0) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        sn2 sn2Var = dr4Var.L;
        if (sn2Var == null || !sn2Var.d()) {
            sn2Var = sn2.h;
        }
        int i = sn2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && kue.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        rmb rmbVar = dl8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        dl8Var.k = rmbVar.a(myLooper, null);
                        dl8Var.b.a();
                        throw null;
                    }
                }
            } catch (p15 e) {
                throw new gmc(e, dr4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !kue.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z3 = false;
            }
        } else if (i == 7) {
            z3 = kue.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z3 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            bmd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            sn2 sn2Var2 = sn2.h;
        } else if (i == 2 || i == 10) {
            sn2 sn2Var3 = sn2.h;
        }
        rmb rmbVar2 = dl8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        dl8Var.k = rmbVar2.a(myLooper2, null);
        dl8Var.b.a();
        throw null;
    }

    @Override
    public final void n(boolean z) {
        uq uqVar;
        dl8 dl8Var = this.f;
        pf3 pf3Var = dl8Var.e;
        if (dl8Var.n == 1) {
            dl8Var.m++;
            pf3Var.n(z);
            while (true) {
                int s = dl8Var.j.s();
                uqVar = dl8Var.j;
                if (s <= 1) {
                    break;
                }
                uqVar.l();
            }
            if (uqVar.s() != 1) {
                dl8Var.o = -9223372036854775807L;
                tmb tmbVar = dl8Var.k;
                tmbVar.getClass();
                tmbVar.e(new rj8(dl8Var, (byte) 1));
                return;
            }
            ((cl8) dl8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void o(List list) {
        if (!this.a.equals(list)) {
            this.a = js5.q(list);
            dr4 dr4Var = this.b;
            if (dr4Var == null) {
                return;
            }
            cr4 a = dr4Var.a();
            sn2 sn2Var = dr4Var.L;
            if (sn2Var == null || !sn2Var.d()) {
                sn2Var = sn2.h;
            }
            a.K = sn2Var;
            new dr4(a);
            throw null;
        }
    }

    @Override
    public final void p(long j, long j2) {
        this.f.e.p(j + this.c, j2);
    }

    @Override
    public final void q(boolean z) {
        dl8 dl8Var = this.f;
        if (dl8Var.d) {
            dl8Var.e.q(z);
        }
    }

    @Override
    public final boolean r(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override
    public final void release() {
        dl8 dl8Var = this.f;
        if (dl8Var.n == 2) {
            return;
        }
        tmb tmbVar = dl8Var.k;
        if (tmbVar != null) {
            tmbVar.f();
        }
        dl8Var.l = null;
        dl8Var.n = (byte) 2;
    }

    @Override
    public final void s(ukc ukcVar) {
        this.f.e.k = ukcVar;
    }

    @Override
    public final void u(nz3 nz3Var) {
        this.e = nq3.a;
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final void w() {
        dl8 dl8Var = this.f;
        if (dl8Var.j.s() == 0) {
            dl8Var.e.w();
            return;
        }
        uq uqVar = new uq();
        if (dl8Var.j.s() <= 0) {
            dl8Var.j = uqVar;
        } else {
            ((cl8) dl8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void t() {
    }
}
