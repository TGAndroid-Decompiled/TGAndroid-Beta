package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class yf3 implements ooc {
    public final cnc a;
    public final dnc b;
    public final inc c;
    public final ArrayDeque d;
    public final gn4 e;
    public Surface f;
    public sr4 g;
    public long h;
    public moc i;
    public Executor j;
    public anc k;

    public yf3(cnc cncVar, dnc dncVar, epb epbVar) {
        this.a = cncVar;
        this.b = dncVar;
        cncVar.k = epbVar;
        gn4 gn4Var = new gn4(new lv2(cncVar, (byte) 21));
        this.e = gn4Var;
        this.c = new inc(new jj2(this), cncVar, dncVar, gn4Var);
        this.d = new ArrayDeque();
        this.g = new sr4(new rr4());
        this.h = -9223372036854775807L;
        this.i = moc.C;
        this.j = new sc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final boolean a() {
        inc incVar = this.c;
        long j = incVar.k;
        if (j != -9223372036854775807L && incVar.j == j) {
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
    public final void c(Surface surface, xua xuaVar) {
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
        cnc cncVar = this.a;
        cncVar.d = false;
        cncVar.h = -9223372036854775807L;
        hnc hncVar = cncVar.b;
        hncVar.d = false;
        enc encVar = hncVar.c;
        if (encVar != null) {
            encVar.b();
        }
        hncVar.a();
    }

    @Override
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void g(sr4 sr4Var, long j, int i, List list) {
        long j2;
        long j3;
        g5f.p(list.isEmpty());
        int i2 = sr4Var.A;
        int i3 = sr4Var.B;
        sr4 sr4Var2 = this.g;
        int i4 = sr4Var2.A;
        inc incVar = this.c;
        if (i2 != i4 || i3 != sr4Var2.B) {
            hr hrVar = incVar.d;
            long j4 = incVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            hrVar.b(j2, new poc(i2, i3));
        }
        float f = sr4Var.F;
        if (f != this.g.F) {
            gn4 gn4Var = this.e;
            gn4Var.f = f;
            gn4Var.a.c();
            gn4Var.b.c();
            gn4Var.c = false;
            gn4Var.d = -9223372036854775807L;
            gn4Var.e = 0;
            gn4Var.c();
        }
        this.g = sr4Var;
        if (j != this.h) {
            if (incVar.f.c == 0) {
                incVar.b.e(i);
                incVar.m = j;
            } else {
                hr hrVar2 = incVar.e;
                long j5 = incVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                hrVar2.b(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void i() {
        inc incVar = this.c;
        long j = incVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            incVar.i = Long.MIN_VALUE;
            incVar.j = Long.MIN_VALUE;
        }
        incVar.k = j;
    }

    @Override
    public final void j(int i) {
        hnc hncVar = this.a.b;
        if (hncVar.i == i) {
            return;
        }
        hncVar.i = i;
        hncVar.c(true);
    }

    @Override
    public final void k() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean l(long j, ts6 ts6Var) {
        this.d.add(ts6Var);
        inc incVar = this.c;
        tw4 tw4Var = incVar.f;
        int i = tw4Var.c;
        long[] jArr = (long[]) tw4Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r5 = new long[length];
                int length2 = jArr.length;
                int i2 = tw4Var.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r5, 0, i3);
                System.arraycopy((long[]) tw4Var.e, 0, r5, i3, i2);
                tw4Var.a = 0;
                int i4 = tw4Var.c;
                tw4Var.b = i4 - 1;
                tw4Var.e = r5;
                tw4Var.d = length - 1;
                i = i4;
                jArr = r5;
            } else {
                xpb.b();
                return false;
            }
        }
        int i5 = (tw4Var.b + 1) & tw4Var.d;
        tw4Var.b = i5;
        jArr[i5] = j;
        tw4Var.c = i + 1;
        incVar.i = j;
        incVar.k = -9223372036854775807L;
        this.j.execute(new kf3(this, (byte) 1));
        return true;
    }

    @Override
    public final boolean m(sr4 sr4Var) {
        return true;
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            cnc cncVar = this.a;
            cncVar.b.b();
            cncVar.f = -9223372036854775807L;
            cncVar.e = Math.min(cncVar.e, 1);
            cncVar.h = -9223372036854775807L;
            cncVar.m = false;
        }
        this.b.b();
        inc incVar = this.c;
        hr hrVar = incVar.d;
        tw4 tw4Var = incVar.f;
        tw4Var.a = 0;
        tw4Var.b = -1;
        tw4Var.c = 0;
        incVar.i = -9223372036854775807L;
        incVar.j = -9223372036854775807L;
        incVar.k = -9223372036854775807L;
        hr hrVar2 = incVar.e;
        if (hrVar2.s() > 0) {
            if (hrVar2.s() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            g5f.f(z2);
            while (hrVar2.s() > 1) {
                hrVar2.l();
            }
            Object l = hrVar2.l();
            l.getClass();
            incVar.m = ((Long) l).longValue();
        }
        if (hrVar.s() > 0) {
            if (hrVar.s() > 0) {
                z3 = true;
            }
            g5f.f(z3);
            while (hrVar.s() > 1) {
                hrVar.l();
            }
            Object l2 = hrVar.l();
            l2.getClass();
            hrVar.b(0L, (poc) l2);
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
        } catch (m84 e) {
            throw new noc(e, this.g);
        }
    }

    @Override
    public final void q(w64 w64Var) {
        this.i = w64Var;
        this.j = vq3.a;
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
    public final void t(anc ancVar) {
        this.k = ancVar;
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
        cnc cncVar = this.a;
        if (cncVar.e == 0) {
            cncVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
