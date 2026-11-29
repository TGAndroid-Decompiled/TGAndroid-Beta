package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class ze3 implements hjc {
    public final whc a;
    public final xhc b;
    public final cic c;
    public final ArrayDeque d;
    public final dl4 e;
    public Surface f;
    public np4 g;
    public long h;
    public fjc i;
    public Executor j;
    public uhc k;

    public ze3(whc whcVar, xhc xhcVar, vjb vjbVar) {
        this.a = whcVar;
        this.b = xhcVar;
        whcVar.k = vjbVar;
        dl4 dl4Var = new dl4(new uh2(whcVar, (byte) 23));
        this.e = dl4Var;
        this.c = new cic(new si2(this), whcVar, xhcVar, dl4Var);
        this.d = new ArrayDeque();
        this.g = new np4(new mp4());
        this.h = -9223372036854775807L;
        this.i = fjc.C;
        this.j = new lc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final boolean a() {
        cic cicVar = this.c;
        long j = cicVar.k;
        if (j != -9223372036854775807L && cicVar.j == j) {
            return true;
        }
        return false;
    }

    @Override
    public final Surface b() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override
    public final void c(Surface surface, lpa lpaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final void d(float f) {
        this.a.g(f);
    }

    @Override
    public final void e() {
        this.b.b();
        whc whcVar = this.a;
        whcVar.d = false;
        whcVar.h = -9223372036854775807L;
        bic bicVar = whcVar.b;
        bicVar.d = false;
        yhc yhcVar = bicVar.c;
        if (yhcVar != null) {
            yhcVar.b();
        }
        bicVar.a();
    }

    @Override
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void g(ci4 ci4Var) {
        this.i = ci4Var;
        this.j = tp3.a;
    }

    @Override
    public final void h(np4 np4Var, long j, int i, List list) {
        long j2;
        long j3;
        kze.p(list.isEmpty());
        int i2 = np4Var.A;
        int i3 = np4Var.B;
        np4 np4Var2 = this.g;
        int i4 = np4Var2.A;
        cic cicVar = this.c;
        if (i2 != i4 || i3 != np4Var2.B) {
            ir irVar = cicVar.d;
            long j4 = cicVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            irVar.a(j2, new ijc(i2, i3));
        }
        float f = np4Var.F;
        if (f != this.g.F) {
            dl4 dl4Var = this.e;
            dl4Var.f = f;
            dl4Var.a.c();
            dl4Var.b.c();
            dl4Var.c = false;
            dl4Var.d = -9223372036854775807L;
            dl4Var.e = 0;
            dl4Var.c();
        }
        this.g = np4Var;
        if (j != this.h) {
            if (cicVar.f.c == 0) {
                cicVar.b.e(i);
                cicVar.m = j;
            } else {
                ir irVar2 = cicVar.e;
                long j5 = cicVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                irVar2.a(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void i(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void j() {
        cic cicVar = this.c;
        long j = cicVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            cicVar.i = Long.MIN_VALUE;
            cicVar.j = Long.MIN_VALUE;
        }
        cicVar.k = j;
    }

    @Override
    public final void k(int i) {
        bic bicVar = this.a.b;
        if (bicVar.i == i) {
            return;
        }
        bicVar.i = i;
        bicVar.c(true);
    }

    @Override
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean m(long j, xo6 xo6Var) {
        this.d.add(xo6Var);
        cic cicVar = this.c;
        mu4 mu4Var = cicVar.f;
        int i = mu4Var.c;
        long[] jArr = (long[]) mu4Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r5 = new long[length];
                int length2 = jArr.length;
                int i2 = mu4Var.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r5, 0, i3);
                System.arraycopy((long[]) mu4Var.e, 0, r5, i3, i2);
                mu4Var.a = 0;
                int i4 = mu4Var.c;
                mu4Var.b = i4 - 1;
                mu4Var.e = r5;
                mu4Var.d = length - 1;
                i = i4;
                jArr = r5;
            } else {
                okb.c();
                return false;
            }
        }
        int i5 = (mu4Var.b + 1) & mu4Var.d;
        mu4Var.b = i5;
        jArr[i5] = j;
        mu4Var.c = i + 1;
        cicVar.i = j;
        cicVar.k = -9223372036854775807L;
        this.j.execute(new ke3(this, (byte) 1));
        return true;
    }

    @Override
    public final boolean n(np4 np4Var) {
        return true;
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            whc whcVar = this.a;
            whcVar.b.b();
            whcVar.f = -9223372036854775807L;
            whcVar.e = Math.min(whcVar.e, 1);
            whcVar.h = -9223372036854775807L;
            whcVar.m = false;
        }
        this.b.b();
        cic cicVar = this.c;
        ir irVar = cicVar.d;
        mu4 mu4Var = cicVar.f;
        mu4Var.a = 0;
        mu4Var.b = -1;
        mu4Var.c = 0;
        cicVar.i = -9223372036854775807L;
        cicVar.j = -9223372036854775807L;
        cicVar.k = -9223372036854775807L;
        ir irVar2 = cicVar.e;
        if (irVar2.p() > 0) {
            if (irVar2.p() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            kze.f(z2);
            while (irVar2.p() > 1) {
                irVar2.i();
            }
            Object i = irVar2.i();
            i.getClass();
            cicVar.m = ((Long) i).longValue();
        }
        if (irVar.p() > 0) {
            if (irVar.p() > 0) {
                z3 = true;
            }
            kze.f(z3);
            while (irVar.p() > 1) {
                irVar.i();
            }
            Object i2 = irVar.i();
            i2.getClass();
            irVar.a(0L, (ijc) i2);
        }
        this.d.clear();
    }

    @Override
    public final void p(List list) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void q(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (i74 e) {
            throw new gjc(e, this.g);
        }
    }

    @Override
    public final void r(boolean z) {
        this.a.c(z);
    }

    @Override
    public final boolean s(boolean z) {
        return this.a.b(z);
    }

    @Override
    public final void t(uhc uhcVar) {
        this.k = uhcVar;
    }

    @Override
    public final void u() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void w() {
        whc whcVar = this.a;
        if (whcVar.e == 0) {
            whcVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
