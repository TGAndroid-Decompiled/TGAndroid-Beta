package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class we3 implements glc {
    public final vjc a;
    public final wjc b;
    public final bkc c;
    public final ArrayDeque d;
    public final xl4 e;
    public Surface f;
    public jq4 g;
    public long h;
    public elc i;
    public Executor j;
    public tjc k;

    public we3(vjc vjcVar, wjc wjcVar, ulb ulbVar) {
        this.a = vjcVar;
        this.b = wjcVar;
        vjcVar.k = ulbVar;
        xl4 xl4Var = new xl4(new ku2(vjcVar, (byte) 21));
        this.e = xl4Var;
        this.c = new bkc(new ni2(this), vjcVar, wjcVar, xl4Var);
        this.d = new ArrayDeque();
        this.g = new jq4(new iq4());
        this.h = -9223372036854775807L;
        this.i = elc.C;
        this.j = new hc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final boolean a() {
        bkc bkcVar = this.c;
        long j = bkcVar.k;
        if (j != -9223372036854775807L && bkcVar.j == j) {
            return true;
        }
        return false;
    }

    @Override
    public final void b(sq3 sq3Var) {
        this.i = sq3Var;
        this.j = sp3.a;
    }

    @Override
    public final Surface c() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override
    public final void d(Surface surface, nra nraVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final void e(float f) {
        this.a.g(f);
    }

    @Override
    public final void f() {
        this.b.b();
        vjc vjcVar = this.a;
        vjcVar.d = false;
        vjcVar.h = -9223372036854775807L;
        akc akcVar = vjcVar.b;
        akcVar.d = false;
        xjc xjcVar = akcVar.c;
        if (xjcVar != null) {
            xjcVar.b();
        }
        akcVar.a();
    }

    @Override
    public final void g() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void h(jq4 jq4Var, long j, int i, List list) {
        long j2;
        long j3;
        u1f.p(list.isEmpty());
        int i2 = jq4Var.A;
        int i3 = jq4Var.B;
        jq4 jq4Var2 = this.g;
        int i4 = jq4Var2.A;
        bkc bkcVar = this.c;
        if (i2 != i4 || i3 != jq4Var2.B) {
            hq hqVar = bkcVar.d;
            long j4 = bkcVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            hqVar.b(j2, new hlc(i2, i3));
        }
        float f = jq4Var.F;
        if (f != this.g.F) {
            xl4 xl4Var = this.e;
            xl4Var.f = f;
            xl4Var.a.c();
            xl4Var.b.c();
            xl4Var.c = false;
            xl4Var.d = -9223372036854775807L;
            xl4Var.e = 0;
            xl4Var.c();
        }
        this.g = jq4Var;
        if (j != this.h) {
            if (bkcVar.f.c == 0) {
                bkcVar.b.e(i);
                bkcVar.m = j;
            } else {
                hq hqVar2 = bkcVar.e;
                long j5 = bkcVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                hqVar2.b(j3, Long.valueOf(j));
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
        bkc bkcVar = this.c;
        long j = bkcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            bkcVar.i = Long.MIN_VALUE;
            bkcVar.j = Long.MIN_VALUE;
        }
        bkcVar.k = j;
    }

    @Override
    public final void k(int i) {
        akc akcVar = this.a.b;
        if (akcVar.i == i) {
            return;
        }
        akcVar.i = i;
        akcVar.c(true);
    }

    @Override
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean m(long j, dq6 dq6Var) {
        this.d.add(dq6Var);
        bkc bkcVar = this.c;
        iv4 iv4Var = bkcVar.f;
        int i = iv4Var.c;
        long[] jArr = (long[]) iv4Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r5 = new long[length];
                int length2 = jArr.length;
                int i2 = iv4Var.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r5, 0, i3);
                System.arraycopy((long[]) iv4Var.e, 0, r5, i3, i2);
                iv4Var.a = 0;
                int i4 = iv4Var.c;
                iv4Var.b = i4 - 1;
                iv4Var.e = r5;
                iv4Var.d = length - 1;
                i = i4;
                jArr = r5;
            } else {
                nmb.c();
                return false;
            }
        }
        int i5 = (iv4Var.b + 1) & iv4Var.d;
        iv4Var.b = i5;
        jArr[i5] = j;
        iv4Var.c = i + 1;
        bkcVar.i = j;
        bkcVar.k = -9223372036854775807L;
        this.j.execute(new ie3(this, (byte) 1));
        return true;
    }

    @Override
    public final boolean n(jq4 jq4Var) {
        return true;
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            vjc vjcVar = this.a;
            vjcVar.b.b();
            vjcVar.f = -9223372036854775807L;
            vjcVar.e = Math.min(vjcVar.e, 1);
            vjcVar.h = -9223372036854775807L;
            vjcVar.m = false;
        }
        this.b.b();
        bkc bkcVar = this.c;
        hq hqVar = bkcVar.d;
        iv4 iv4Var = bkcVar.f;
        iv4Var.a = 0;
        iv4Var.b = -1;
        iv4Var.c = 0;
        bkcVar.i = -9223372036854775807L;
        bkcVar.j = -9223372036854775807L;
        bkcVar.k = -9223372036854775807L;
        hq hqVar2 = bkcVar.e;
        if (hqVar2.s() > 0) {
            if (hqVar2.s() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            u1f.f(z2);
            while (hqVar2.s() > 1) {
                hqVar2.l();
            }
            Object l = hqVar2.l();
            l.getClass();
            bkcVar.m = ((Long) l).longValue();
        }
        if (hqVar.s() > 0) {
            if (hqVar.s() > 0) {
                z3 = true;
            }
            u1f.f(z3);
            while (hqVar.s() > 1) {
                hqVar.l();
            }
            Object l2 = hqVar.l();
            l2.getClass();
            hqVar.b(0L, (hlc) l2);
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
        } catch (k74 e) {
            throw new flc(e, this.g);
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
    public final void t(tjc tjcVar) {
        this.k = tjcVar;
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
        vjc vjcVar = this.a;
        if (vjcVar.e == 0) {
            vjcVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
