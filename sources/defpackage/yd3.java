package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class yd3 implements wic {
    public final lhc a;
    public final mhc b;
    public final rhc c;
    public final ArrayDeque d;
    public final vk4 e;
    public Surface f;
    public ip4 g;
    public long h;
    public uic i;
    public Executor j;
    public jhc k;

    public yd3(lhc lhcVar, mhc mhcVar, ljb ljbVar) {
        this.a = lhcVar;
        this.b = mhcVar;
        lhcVar.k = ljbVar;
        vk4 vk4Var = new vk4(new qt2(lhcVar, (byte) 21));
        this.e = vk4Var;
        this.c = new rhc(new uy6(this), lhcVar, mhcVar, vk4Var);
        this.d = new ArrayDeque();
        this.g = new ip4(new hp4());
        this.h = -9223372036854775807L;
        this.i = uic.C;
        this.j = new hc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final boolean a() {
        rhc rhcVar = this.c;
        long j = rhcVar.k;
        if (j != -9223372036854775807L && rhcVar.j == j) {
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
    public final void c(Surface surface, dpa dpaVar) {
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
        lhc lhcVar = this.a;
        lhcVar.d = false;
        lhcVar.h = -9223372036854775807L;
        qhc qhcVar = lhcVar.b;
        qhcVar.d = false;
        nhc nhcVar = qhcVar.c;
        if (nhcVar != null) {
            nhcVar.b();
        }
        qhcVar.a();
    }

    @Override
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void g(ip4 ip4Var, long j, int i, List list) {
        long j2;
        long j3;
        yye.p(list.isEmpty());
        int i2 = ip4Var.A;
        int i3 = ip4Var.B;
        ip4 ip4Var2 = this.g;
        int i4 = ip4Var2.A;
        rhc rhcVar = this.c;
        if (i2 != i4 || i3 != ip4Var2.B) {
            iq iqVar = rhcVar.d;
            long j4 = rhcVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            iqVar.a(j2, new xic(i2, i3));
        }
        float f = ip4Var.F;
        if (f != this.g.F) {
            vk4 vk4Var = this.e;
            vk4Var.f = f;
            vk4Var.a.c();
            vk4Var.b.c();
            vk4Var.c = false;
            vk4Var.d = -9223372036854775807L;
            vk4Var.e = 0;
            vk4Var.c();
        }
        this.g = ip4Var;
        if (j != this.h) {
            if (rhcVar.f.c == 0) {
                rhcVar.b.e(i);
                rhcVar.m = j;
            } else {
                iq iqVar2 = rhcVar.e;
                long j5 = rhcVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                iqVar2.a(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void i(e44 e44Var) {
        this.i = e44Var;
        this.j = wo3.a;
    }

    @Override
    public final void j() {
        rhc rhcVar = this.c;
        long j = rhcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            rhcVar.i = Long.MIN_VALUE;
            rhcVar.j = Long.MIN_VALUE;
        }
        rhcVar.k = j;
    }

    @Override
    public final void k(int i) {
        qhc qhcVar = this.a.b;
        if (qhcVar.i == i) {
            return;
        }
        qhcVar.i = i;
        qhcVar.c(true);
    }

    @Override
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean m(long j, do6 do6Var) {
        this.d.add(do6Var);
        rhc rhcVar = this.c;
        aj6 aj6Var = rhcVar.f;
        int i = aj6Var.c;
        long[] jArr = (long[]) aj6Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r5 = new long[length];
                int length2 = jArr.length;
                int i2 = aj6Var.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r5, 0, i3);
                System.arraycopy((long[]) aj6Var.e, 0, r5, i3, i2);
                aj6Var.a = 0;
                int i4 = aj6Var.c;
                aj6Var.b = i4 - 1;
                aj6Var.e = r5;
                aj6Var.d = length - 1;
                i = i4;
                jArr = r5;
            } else {
                wtb.g();
                return false;
            }
        }
        int i5 = (aj6Var.b + 1) & aj6Var.d;
        aj6Var.b = i5;
        jArr[i5] = j;
        aj6Var.c = i + 1;
        rhcVar.i = j;
        rhcVar.k = -9223372036854775807L;
        this.j.execute(new ee2(this, (byte) 29));
        return true;
    }

    @Override
    public final boolean n(ip4 ip4Var) {
        return true;
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            lhc lhcVar = this.a;
            lhcVar.b.b();
            lhcVar.f = -9223372036854775807L;
            lhcVar.e = Math.min(lhcVar.e, 1);
            lhcVar.h = -9223372036854775807L;
            lhcVar.m = false;
        }
        this.b.b();
        rhc rhcVar = this.c;
        iq iqVar = rhcVar.d;
        aj6 aj6Var = rhcVar.f;
        aj6Var.a = 0;
        aj6Var.b = -1;
        aj6Var.c = 0;
        rhcVar.i = -9223372036854775807L;
        rhcVar.j = -9223372036854775807L;
        rhcVar.k = -9223372036854775807L;
        iq iqVar2 = rhcVar.e;
        if (iqVar2.p() > 0) {
            if (iqVar2.p() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            yye.f(z2);
            while (iqVar2.p() > 1) {
                iqVar2.i();
            }
            Object i = iqVar2.i();
            i.getClass();
            rhcVar.m = ((Long) i).longValue();
        }
        if (iqVar.p() > 0) {
            if (iqVar.p() > 0) {
                z3 = true;
            }
            yye.f(z3);
            while (iqVar.p() > 1) {
                iqVar.i();
            }
            Object i2 = iqVar.i();
            i2.getClass();
            iqVar.a(0L, (xic) i2);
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
        } catch (n64 e) {
            throw new vic(e, this.g);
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
    public final void t(jhc jhcVar) {
        this.k = jhcVar;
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
        lhc lhcVar = this.a;
        if (lhcVar.e == 0) {
            lhcVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
