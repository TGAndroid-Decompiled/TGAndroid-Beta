package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class zi3 implements a1d {
    public final uyc a;
    public final vyc b;
    public final azc c;
    public final ArrayDeque d;
    public final pr4 e;
    public Surface f;
    public ew4 g;
    public long h;
    public x0d i;
    public Executor j;
    public jyc k;

    public zi3(uyc uycVar, vyc vycVar, dzb dzbVar) {
        this.a = uycVar;
        this.b = vycVar;
        uycVar.k = dzbVar;
        pr4 pr4Var = new pr4(new lz2(uycVar, (byte) 19));
        this.e = pr4Var;
        this.c = new azc(new yk2(this), uycVar, vycVar, pr4Var);
        this.d = new ArrayDeque();
        this.g = new ew4(new dw4());
        this.h = -9223372036854775807L;
        this.i = x0d.F;
        this.j = new tc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final Surface a() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override
    public final void b() {
        azc azcVar = this.c;
        long j = azcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            azcVar.i = Long.MIN_VALUE;
            azcVar.j = Long.MIN_VALUE;
        }
        azcVar.k = j;
    }

    @Override
    public final boolean c() {
        azc azcVar = this.c;
        long j = azcVar.k;
        if (j != -9223372036854775807L && azcVar.j == j) {
            return true;
        }
        return false;
    }

    @Override
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e(float f) {
        this.a.g(f);
    }

    @Override
    public final void f(Surface surface, h4b h4bVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final boolean g(long j, y0d y0dVar) {
        this.d.add(y0dVar);
        azc azcVar = this.c;
        azcVar.f.b(j);
        azcVar.i = j;
        azcVar.k = -9223372036854775807L;
        this.j.execute(new pi3(this, (byte) 2));
        return true;
    }

    @Override
    public final void h() {
        this.b.b();
        uyc uycVar = this.a;
        uycVar.d = false;
        uycVar.h = -9223372036854775807L;
        zyc zycVar = uycVar.b;
        zycVar.d = false;
        wyc wycVar = zycVar.c;
        if (wycVar != null) {
            wycVar.b();
        }
        zycVar.a();
    }

    @Override
    public final void i() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void j(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void k(int i) {
        zyc zycVar = this.a.b;
        if (zycVar.i == i) {
            return;
        }
        zycVar.i = i;
        zycVar.c(true);
    }

    @Override
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean m(ew4 ew4Var) {
        return true;
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            uyc uycVar = this.a;
            uycVar.b.b();
            uycVar.f = -9223372036854775807L;
            uycVar.e = Math.min(uycVar.e, 1);
            uycVar.h = -9223372036854775807L;
            uycVar.m = false;
        }
        this.b.b();
        azc azcVar = this.c;
        jr jrVar = azcVar.d;
        o15 o15Var = azcVar.f;
        o15Var.a = 0;
        o15Var.b = -1;
        o15Var.c = 0;
        azcVar.i = -9223372036854775807L;
        azcVar.j = -9223372036854775807L;
        azcVar.k = -9223372036854775807L;
        jr jrVar2 = azcVar.e;
        if (jrVar2.u() > 0) {
            if (jrVar2.u() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            nif.f(z2);
            while (jrVar2.u() > 1) {
                jrVar2.m();
            }
            Object m = jrVar2.m();
            m.getClass();
            azcVar.m = ((Long) m).longValue();
        }
        if (jrVar.u() > 0) {
            if (jrVar.u() > 0) {
                z3 = true;
            }
            nif.f(z3);
            while (jrVar.u() > 1) {
                jrVar.m();
            }
            Object m2 = jrVar.m();
            m2.getClass();
            jrVar.b(0L, (b1d) m2);
        }
        this.d.clear();
    }

    @Override
    public final void o(List list) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void p(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (dc4 e) {
            throw new z0d(e, this.g);
        }
    }

    @Override
    public final void q(boolean z) {
        this.a.c(z);
    }

    @Override
    public final boolean r(boolean z) {
        return this.a.b(z);
    }

    @Override
    public final void s(jyc jycVar) {
        this.k = jycVar;
    }

    @Override
    public final void t(ah3 ah3Var) {
        this.i = ah3Var;
        this.j = bu3.a;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void v(int i, long j, ew4 ew4Var, List list) {
        long j2;
        long j3;
        nif.q(list.isEmpty());
        int i2 = ew4Var.A;
        int i3 = ew4Var.B;
        ew4 ew4Var2 = this.g;
        int i4 = ew4Var2.A;
        azc azcVar = this.c;
        if (i2 != i4 || i3 != ew4Var2.B) {
            jr jrVar = azcVar.d;
            long j4 = azcVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            jrVar.b(j2, new b1d(i2, i3));
        }
        float f = ew4Var.F;
        if (f != this.g.F) {
            pr4 pr4Var = this.e;
            pr4Var.f = f;
            pr4Var.a.c();
            pr4Var.b.c();
            pr4Var.c = false;
            pr4Var.d = -9223372036854775807L;
            pr4Var.e = 0;
            pr4Var.c();
        }
        this.g = ew4Var;
        if (j != this.h) {
            if (azcVar.f.c == 0) {
                azcVar.b.e(i);
                azcVar.m = j;
            } else {
                jr jrVar2 = azcVar.e;
                long j5 = azcVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                jrVar2.b(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void w() {
        uyc uycVar = this.a;
        if (uycVar.e == 0) {
            uycVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
