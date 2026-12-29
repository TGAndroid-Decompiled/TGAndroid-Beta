package defpackage;

import android.content.Context;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class yp8 implements zgf {
    public final int a;
    public fv5 b;
    public et4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public wgf h;
    public Executor i;
    public boolean j;
    public final bq8 k;

    public yp8(bq8 bq8Var, Context context) {
        int i;
        this.k = bq8Var;
        if (lbf.Q(context)) {
            i = 1;
        } else {
            i = 5;
        }
        this.a = i;
        yr4 yr4Var = fv5.b;
        this.b = gj9.e;
        this.f = -9223372036854775807L;
        this.h = wgf.F;
        this.i = bq8.B;
    }

    @Override
    public final Surface a() {
        wyh.q(this.j);
        aff affVar = this.k.p;
        affVar.getClass();
        return affVar.j(0);
    }

    @Override
    public final void b() {
        long j = this.f;
        bq8 bq8Var = this.k;
        bq8Var.x = j;
        if (bq8Var.w >= j) {
            bq8Var.e.b();
            bq8Var.y = true;
        }
    }

    @Override
    public final boolean c() {
        if (this.j) {
            bq8 bq8Var = this.k;
            if (bq8Var.u == 0 && bq8Var.y && bq8Var.e.c()) {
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
        bq8 bq8Var = this.k;
        long j = bq8Var.w;
        bq8Var.b(false);
        aff affVar = bq8Var.p;
        affVar.getClass();
        affVar.d();
        bq8Var.w = j;
    }

    @Override
    public final void e(float f) {
        bq8 bq8Var = this.k;
        bq8Var.j.c(f);
        bq8Var.e.e(f);
    }

    @Override
    public final void f(Surface surface, pwa pwaVar) {
        bq8 bq8Var = this.k;
        Pair pair = bq8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((pwa) bq8Var.t.second).equals(pwaVar)) {
            return;
        }
        bq8Var.t = Pair.create(surface, pwaVar);
        bq8Var.c(surface, pwaVar.a, pwaVar.b);
    }

    @Override
    public final boolean g(long j, xgf xgfVar) {
        long j2;
        long j3;
        int i;
        wyh.q(this.j);
        long j4 = j + this.e;
        bq8 bq8Var = this.k;
        sef sefVar = bq8Var.j;
        if (sefVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * sefVar.c) + sefVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = bq8Var.i;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.g) < 2) {
                this.g = i + 1;
                ((av6) xgfVar).b();
                return true;
            }
        }
        int i2 = bq8Var.z;
        if (i2 != -1 && i2 == bq8Var.A) {
            aff affVar = bq8Var.p;
            affVar.getClass();
            if (affVar.g(0) < this.a) {
                aff affVar2 = bq8Var.p;
                affVar2.getClass();
                if (affVar2.f(0)) {
                    this.f = j4;
                    ((av6) xgfVar).a(j4 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void h() {
        bq8 bq8Var = this.k;
        if (bq8Var.d) {
            bq8Var.e.h();
        }
    }

    @Override
    public final void i(nk4 nk4Var) {
        this.h = nk4Var;
        this.i = cs3.a;
    }

    @Override
    public final void j() {
        bq8 bq8Var = this.k;
        if (bq8Var.d) {
            bq8Var.e.j();
        }
    }

    @Override
    public final void k(long j) {
        this.e = j;
    }

    @Override
    public final void l(int i) {
        this.k.e.l(i);
    }

    @Override
    public final void m() {
        pwa pwaVar = pwa.c;
        int i = pwaVar.a;
        int i2 = pwaVar.b;
        bq8 bq8Var = this.k;
        bq8Var.c(null, i, i2);
        bq8Var.t = null;
    }

    @Override
    public final boolean n(defpackage.et4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp8.n(et4):boolean");
    }

    @Override
    public final void o(boolean z) {
        boolean z2 = this.j;
        bq8 bq8Var = this.k;
        if (z2) {
            aff affVar = bq8Var.p;
            affVar.getClass();
            affVar.flush();
        }
        this.f = -9223372036854775807L;
        bq8Var.b(z);
    }

    @Override
    public final void p(List list) {
        if (!this.b.equals(list)) {
            this.b = fv5.q(list);
            et4 et4Var = this.c;
            if (et4Var != null) {
                x(et4Var);
            }
        }
    }

    @Override
    public final void q(long j, long j2) {
        this.k.e.q(j + this.e, j2);
    }

    @Override
    public final void r(boolean z) {
        bq8 bq8Var = this.k;
        if (bq8Var.d) {
            bq8Var.e.r(z);
        }
    }

    @Override
    public final void release() {
        bq8 bq8Var = this.k;
        if (bq8Var.v == 2) {
            return;
        }
        krb krbVar = bq8Var.o;
        if (krbVar != null) {
            krbVar.h();
        }
        aff affVar = bq8Var.p;
        if (affVar != null) {
            affVar.release();
        }
        bq8Var.t = null;
        bq8Var.v = (byte) 2;
    }

    @Override
    public final boolean s(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z && this.j) {
            z2 = true;
        } else {
            z2 = false;
        }
        bq8 bq8Var = this.k;
        bh3 bh3Var = bq8Var.e;
        if (z2 && bq8Var.u == 0) {
            z3 = true;
        }
        return bh3Var.a.b(z3);
    }

    @Override
    public final void t(gef gefVar) {
        bq8 bq8Var = this.k;
        bq8Var.q = gefVar;
        bq8Var.e.k = gefVar;
    }

    @Override
    public final boolean u() {
        return this.j;
    }

    @Override
    public final void v(int i, long j, et4 et4Var, List list) {
        long j2;
        wyh.q(this.j);
        this.b = fv5.q(list);
        boolean z = true;
        this.d = true;
        this.c = et4Var;
        bq8 bq8Var = this.k;
        bq8Var.x = -9223372036854775807L;
        bq8Var.y = false;
        x(et4Var);
        long j3 = this.f;
        if (j3 != -9223372036854775807L) {
            z = false;
        }
        if (!bq8Var.d && !z) {
            return;
        }
        if (z) {
            j2 = -4611686018427387904L;
        } else {
            j2 = 1 + j3;
        }
        long j4 = j2;
        bq8Var.k.b(j4, new aq8(this.e + j, i, j4));
    }

    @Override
    public final void w() {
        bq8 bq8Var = this.k;
        bh3 bh3Var = bq8Var.e;
        if (bq8Var.k.u() == 0) {
            bh3Var.w();
            return;
        }
        ur urVar = new ur();
        boolean z = true;
        while (bq8Var.k.u() > 0) {
            aq8 aq8Var = (aq8) bq8Var.k.m();
            aq8Var.getClass();
            if (z) {
                int i = aq8Var.b;
                if (i != 0 && i != 1) {
                    bh3Var.w();
                } else {
                    aq8Var = new aq8(aq8Var.a, 0, aq8Var.c);
                }
                z = false;
            }
            urVar.b(aq8Var.c, aq8Var);
        }
        bq8Var.k = urVar;
    }

    public final void x(et4 et4Var) {
        dt4 a = et4Var.a();
        xn2 xn2Var = et4Var.L;
        if (xn2Var == null || !xn2Var.f()) {
            xn2Var = xn2.h;
        }
        a.K = xn2Var;
        et4 et4Var2 = new et4(a);
        int i = 1;
        if (!this.d) {
            i = 2;
        }
        int i2 = i;
        aff affVar = this.k.p;
        affVar.getClass();
        affVar.l(0, i2, et4Var2, this.b, 0L);
    }
}
