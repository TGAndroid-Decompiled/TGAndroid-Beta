package defpackage;

import android.content.Context;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class vw8 implements k3d {
    public final int a;
    public b16 b;
    public ix4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public h3d h;
    public Executor i;
    public boolean j;
    public final yw8 k;

    public vw8(yw8 yw8Var, Context context) {
        int i;
        this.k = yw8Var;
        if (ayc.Q(context)) {
            i = 1;
        } else {
            i = 5;
        }
        this.a = i;
        bw4 bw4Var = b16.b;
        this.b = zq9.e;
        this.f = -9223372036854775807L;
        this.h = h3d.F;
        this.i = yw8.B;
    }

    @Override
    public final Surface a() {
        alf.q(this.j);
        o1d o1dVar = this.k.p;
        o1dVar.getClass();
        return o1dVar.j(0);
    }

    @Override
    public final void b() {
        long j = this.f;
        yw8 yw8Var = this.k;
        yw8Var.x = j;
        if (yw8Var.w >= j) {
            yw8Var.e.b();
            yw8Var.y = true;
        }
    }

    @Override
    public final boolean c() {
        if (this.j) {
            yw8 yw8Var = this.k;
            if (yw8Var.u == 0 && yw8Var.y && yw8Var.e.c()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d() {
        if (!this.j) {
            return;
        }
        yw8 yw8Var = this.k;
        long j = yw8Var.w;
        yw8Var.b(false);
        o1d o1dVar = yw8Var.p;
        o1dVar.getClass();
        o1dVar.d();
        yw8Var.w = j;
    }

    @Override
    public final void e(float f) {
        yw8 yw8Var = this.k;
        yw8Var.j.c(f);
        yw8Var.e.e(f);
    }

    @Override
    public final void f(Surface surface, d6b d6bVar) {
        yw8 yw8Var = this.k;
        Pair pair = yw8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((d6b) yw8Var.t.second).equals(d6bVar)) {
            return;
        }
        yw8Var.t = Pair.create(surface, d6bVar);
        yw8Var.d(surface, d6bVar.a, d6bVar.b);
    }

    @Override
    public final boolean g(long j, i3d i3dVar) {
        long j2;
        long j3;
        int i;
        alf.q(this.j);
        long j4 = j + this.e;
        yw8 yw8Var = this.k;
        g1d g1dVar = yw8Var.j;
        if (g1dVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * g1dVar.c) + g1dVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = yw8Var.i;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.g) < 2) {
                this.g = i + 1;
                ((z07) i3dVar).b();
                return true;
            }
        }
        int i2 = yw8Var.z;
        if (i2 != -1 && i2 == yw8Var.A) {
            o1d o1dVar = yw8Var.p;
            o1dVar.getClass();
            if (o1dVar.g(0) < this.a) {
                o1d o1dVar2 = yw8Var.p;
                o1dVar2.getClass();
                if (o1dVar2.f(0)) {
                    this.f = j4;
                    ((z07) i3dVar).a(j4 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void h() {
        yw8 yw8Var = this.k;
        if (yw8Var.d) {
            yw8Var.e.h();
        }
    }

    @Override
    public final void i() {
        yw8 yw8Var = this.k;
        if (yw8Var.d) {
            yw8Var.e.i();
        }
    }

    @Override
    public final void j(long j) {
        this.e = j;
    }

    @Override
    public final void k(int i) {
        this.k.e.k(i);
    }

    @Override
    public final void l() {
        d6b d6bVar = d6b.c;
        int i = d6bVar.a;
        int i2 = d6bVar.b;
        yw8 yw8Var = this.k;
        yw8Var.d(null, i, i2);
        yw8Var.t = null;
    }

    @Override
    public final boolean m(defpackage.ix4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vw8.m(ix4):boolean");
    }

    @Override
    public final void n(boolean z) {
        boolean z2 = this.j;
        yw8 yw8Var = this.k;
        if (z2) {
            o1d o1dVar = yw8Var.p;
            o1dVar.getClass();
            o1dVar.flush();
        }
        this.f = -9223372036854775807L;
        yw8Var.b(z);
    }

    @Override
    public final void o(List list) {
        if (!this.b.equals(list)) {
            this.b = b16.q(list);
            ix4 ix4Var = this.c;
            if (ix4Var != null) {
                x(ix4Var);
            }
        }
    }

    @Override
    public final void p(long j, long j2) {
        this.k.e.p(j + this.e, j2);
    }

    @Override
    public final void q(boolean z) {
        yw8 yw8Var = this.k;
        if (yw8Var.d) {
            yw8Var.e.q(z);
        }
    }

    @Override
    public final boolean r(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z && this.j) {
            z2 = true;
        } else {
            z2 = false;
        }
        yw8 yw8Var = this.k;
        ek3 ek3Var = yw8Var.e;
        if (z2 && yw8Var.u == 0) {
            z3 = true;
        }
        return ek3Var.a.b(z3);
    }

    @Override
    public final void release() {
        yw8 yw8Var = this.k;
        if (yw8Var.v == 2) {
            return;
        }
        h1c h1cVar = yw8Var.o;
        if (h1cVar != null) {
            h1cVar.h();
        }
        o1d o1dVar = yw8Var.p;
        if (o1dVar != null) {
            o1dVar.release();
        }
        yw8Var.t = null;
        yw8Var.v = (byte) 2;
    }

    @Override
    public final void s(u0d u0dVar) {
        yw8 yw8Var = this.k;
        yw8Var.q = u0dVar;
        yw8Var.e.k = u0dVar;
    }

    @Override
    public final void t(ei3 ei3Var) {
        this.h = ei3Var;
        this.i = iv3.a;
    }

    @Override
    public final boolean u() {
        return this.j;
    }

    @Override
    public final void v(int i, long j, ix4 ix4Var, List list) {
        long j2;
        alf.q(this.j);
        this.b = b16.q(list);
        boolean z = true;
        this.d = true;
        this.c = ix4Var;
        yw8 yw8Var = this.k;
        yw8Var.x = -9223372036854775807L;
        yw8Var.y = false;
        x(ix4Var);
        long j3 = this.f;
        if (j3 != -9223372036854775807L) {
            z = false;
        }
        if (!yw8Var.d && !z) {
            return;
        }
        if (z) {
            j2 = -4611686018427387904L;
        } else {
            j2 = 1 + j3;
        }
        long j4 = j2;
        yw8Var.k.b(j4, new xw8(this.e + j, i, j4));
    }

    @Override
    public final void w() {
        yw8 yw8Var = this.k;
        ek3 ek3Var = yw8Var.e;
        if (yw8Var.k.u() == 0) {
            ek3Var.w();
            return;
        }
        js jsVar = new js();
        boolean z = true;
        while (yw8Var.k.u() > 0) {
            xw8 xw8Var = (xw8) yw8Var.k.m();
            xw8Var.getClass();
            if (z) {
                int i = xw8Var.b;
                if (i != 0 && i != 1) {
                    ek3Var.w();
                } else {
                    xw8Var = new xw8(xw8Var.a, 0, xw8Var.c);
                }
                z = false;
            }
            jsVar.b(xw8Var.c, xw8Var);
        }
        yw8Var.k = jsVar;
    }

    public final void x(ix4 ix4Var) {
        hx4 a = ix4Var.a();
        tq2 tq2Var = ix4Var.L;
        if (tq2Var == null || !tq2Var.f()) {
            tq2Var = tq2.h;
        }
        a.K = tq2Var;
        ix4 ix4Var2 = new ix4(a);
        int i = 1;
        if (!this.d) {
            i = 2;
        }
        int i2 = i;
        o1d o1dVar = this.k.p;
        o1dVar.getClass();
        o1dVar.l(0, i2, ix4Var2, this.b, 0L);
    }
}
