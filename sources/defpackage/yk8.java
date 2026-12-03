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
public final class yk8 implements gmc {
    public is5 a;
    public cr4 b;
    public long c;
    public int d;
    public Executor e;
    public final cl8 f;

    public yk8(cl8 cl8Var, Context context) {
        this.f = cl8Var;
        gic.O(context);
        gs5 gs5Var = is5.b;
        this.a = se9.e;
        this.e = cl8.q;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final Surface b() {
        v2f.p(false);
        throw null;
    }

    @Override
    public final void c(Surface surface, gsa gsaVar) {
        cl8 cl8Var = this.f;
        Pair pair = cl8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((gsa) cl8Var.l.second).equals(gsaVar)) {
            return;
        }
        cl8Var.l = Pair.create(surface, gsaVar);
        int i = gsaVar.a;
    }

    @Override
    public final void d() {
        cl8 cl8Var = this.f;
        if (cl8Var.d) {
            cl8Var.e.d();
        }
    }

    @Override
    public final void e(float f) {
        cl8 cl8Var = this.f;
        cl8Var.i.c(f);
        cl8Var.e.e(f);
    }

    @Override
    public final void f() {
        cl8 cl8Var = this.f;
        if (cl8Var.d) {
            cl8Var.e.f();
        }
    }

    @Override
    public final void g(cr4 cr4Var, long j, int i, List list) {
        v2f.p(false);
        this.a = is5.q(list);
        this.b = cr4Var;
        br4 a = cr4Var.a();
        sn2 sn2Var = cr4Var.L;
        if (sn2Var == null || !sn2Var.d()) {
            sn2Var = sn2.h;
        }
        a.K = sn2Var;
        new cr4(a);
        throw null;
    }

    @Override
    public final void h(long j) {
        this.c = j;
    }

    @Override
    public final void i() {
        cl8 cl8Var = this.f;
        if (cl8Var.o >= -9223372036854775807L) {
            cl8Var.e.i();
        }
    }

    @Override
    public final void j(int i) {
        this.f.e.j(i);
    }

    @Override
    public final void k() {
        int i = gsa.c.a;
        this.f.l = null;
    }

    @Override
    public final boolean l(long j, wq6 wq6Var) {
        long j2;
        long j3;
        int i;
        v2f.p(false);
        long j4 = j + this.c;
        cl8 cl8Var = this.f;
        wkc wkcVar = cl8Var.i;
        if (wkcVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * wkcVar.c) + wkcVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = cl8Var.h;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.d) < 2) {
                this.d = i + 1;
                zq6 zq6Var = wq6Var.c;
                hq6 hq6Var = wq6Var.a;
                int i2 = wq6Var.b;
                Trace.beginSection("dropVideoBuffer");
                hq6Var.c(i2);
                Trace.endSection();
                zq6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = cl8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override
    public final boolean m(cr4 cr4Var) {
        boolean z;
        boolean z2;
        cl8 cl8Var = this.f;
        boolean z3 = true;
        if (cl8Var.n == 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        sn2 sn2Var = cr4Var.L;
        if (sn2Var == null || !sn2Var.d()) {
            sn2Var = sn2.h;
        }
        int i = sn2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && jue.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        qmb qmbVar = cl8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        cl8Var.k = qmbVar.a(myLooper, null);
                        cl8Var.b.a();
                        throw null;
                    }
                }
            } catch (o15 e) {
                throw new fmc(e, cr4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !jue.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z3 = false;
            }
        } else if (i == 7) {
            z3 = jue.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z3 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            amd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            sn2 sn2Var2 = sn2.h;
        } else if (i == 2 || i == 10) {
            sn2 sn2Var3 = sn2.h;
        }
        qmb qmbVar2 = cl8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        cl8Var.k = qmbVar2.a(myLooper2, null);
        cl8Var.b.a();
        throw null;
    }

    @Override
    public final void n(boolean z) {
        uq uqVar;
        cl8 cl8Var = this.f;
        pf3 pf3Var = cl8Var.e;
        if (cl8Var.n == 1) {
            cl8Var.m++;
            pf3Var.n(z);
            while (true) {
                int s = cl8Var.j.s();
                uqVar = cl8Var.j;
                if (s <= 1) {
                    break;
                }
                uqVar.l();
            }
            if (uqVar.s() != 1) {
                cl8Var.o = -9223372036854775807L;
                smb smbVar = cl8Var.k;
                smbVar.getClass();
                smbVar.e(new qj8(cl8Var, (byte) 1));
                return;
            }
            ((bl8) cl8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void o(List list) {
        if (!this.a.equals(list)) {
            this.a = is5.q(list);
            cr4 cr4Var = this.b;
            if (cr4Var == null) {
                return;
            }
            br4 a = cr4Var.a();
            sn2 sn2Var = cr4Var.L;
            if (sn2Var == null || !sn2Var.d()) {
                sn2Var = sn2.h;
            }
            a.K = sn2Var;
            new cr4(a);
            throw null;
        }
    }

    @Override
    public final void p(long j, long j2) {
        this.f.e.p(j + this.c, j2);
    }

    @Override
    public final void q(boolean z) {
        cl8 cl8Var = this.f;
        if (cl8Var.d) {
            cl8Var.e.q(z);
        }
    }

    @Override
    public final boolean r(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override
    public final void release() {
        cl8 cl8Var = this.f;
        if (cl8Var.n == 2) {
            return;
        }
        smb smbVar = cl8Var.k;
        if (smbVar != null) {
            smbVar.f();
        }
        cl8Var.l = null;
        cl8Var.n = (byte) 2;
    }

    @Override
    public final void s(tkc tkcVar) {
        this.f.e.k = tkcVar;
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
        cl8 cl8Var = this.f;
        if (cl8Var.j.s() == 0) {
            cl8Var.e.w();
            return;
        }
        uq uqVar = new uq();
        if (cl8Var.j.s() <= 0) {
            cl8Var.j = uqVar;
        } else {
            ((bl8) cl8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override
    public final void t() {
    }
}
