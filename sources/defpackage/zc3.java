package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class zc3 implements vo8, d67, mu3 {
    public final wqb a;
    public final e2c b;
    public final g2c c;
    public final eq d;
    public final SparseArray e;
    public ue6 f;
    public q94 h;
    public yqb n;
    public boolean r;

    public zc3(wqb wqbVar) {
        wqbVar.getClass();
        this.a = wqbVar;
        this.f = new ue6(nmc.z().getThread());
        e2c e2cVar = new e2c();
        this.b = e2cVar;
        this.c = new g2c();
        ?? obj = new Object();
        obj.a = e2cVar;
        wu5 wu5Var = yu5.b;
        obj.b = ii9.e;
        obj.c = ni9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, wo8 wo8Var, wo8 wo8Var2) {
        if (i == 1) {
            this.r = false;
        }
        q94 q94Var = this.h;
        q94Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(q94Var, (yu5) eqVar.b, (z57) eqVar.e, (e2c) eqVar.a);
        ok Q = Q();
        V(Q, 11, new wc3(Q, i, wo8Var, wo8Var2));
    }

    @Override
    public final void B(sz6 sz6Var) {
        ok Q = Q();
        V(Q, 14, new vc3(Q, sz6Var, (byte) 11));
    }

    @Override
    public final void C(sz6 sz6Var) {
        ok Q = Q();
        V(Q, 15, new yc3(Q, sz6Var, (byte) 5));
    }

    @Override
    public final void D(h2c h2cVar, int i) {
        q94 q94Var = this.h;
        q94Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(q94Var, (yu5) eqVar.b, (z57) eqVar.e, (e2c) eqVar.a);
        eqVar.s(q94Var.y0());
        ok Q = Q();
        V(Q, 0, new yc3(Q, i));
    }

    @Override
    public final void E(c94 c94Var) {
        ok Q;
        z57 z57Var;
        if ((c94Var instanceof c94) && (z57Var = c94Var.r) != null) {
            Q = R(z57Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new yw2(Q, c94Var, (byte) 26));
    }

    @Override
    public final void F(c94 c94Var) {
        ok Q;
        z57 z57Var;
        if ((c94Var instanceof c94) && (z57Var = c94Var.r) != null) {
            Q = R(z57Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new ow2(Q, c94Var, (byte) 14));
    }

    @Override
    public final void G(ii9 ii9Var) {
        ok Q = Q();
        V(Q, 27, new vc3(Q, ii9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        ok Q = Q();
        V(Q, -1, new yw2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, z57 z57Var) {
        ok T = T(i, z57Var);
        V(T, 1027, new vc3(T, (byte) 26));
    }

    @Override
    public final void J(io8 io8Var) {
        ok Q = Q();
        V(Q, 12, new yw2(Q, io8Var, (byte) 17));
    }

    @Override
    public final void K(to8 to8Var) {
        ok Q = Q();
        V(Q, 13, new yc3(Q, to8Var, (byte) 8));
    }

    @Override
    public final void L(km7 km7Var) {
        ok Q = Q();
        V(Q, 28, new yw2(Q, km7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        ok U = U();
        V(U, 24, new vc3(U, i, i2));
    }

    @Override
    public final void N(int i, z57 z57Var, bm2 bm2Var) {
        ok T = T(i, z57Var);
        V(T, 1023, new yc3(T, bm2Var, (byte) 3));
    }

    @Override
    public final void O(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var, int i2) {
        ok T = T(i, z57Var);
        V(T, 1000, new vc3(T, bh6Var, oz6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        ok Q = Q();
        V(Q, 7, new yw2(Q, z));
    }

    public final ok Q() {
        return R((z57) this.d.d);
    }

    public final ok R(z57 z57Var) {
        h2c h2cVar;
        this.h.getClass();
        if (z57Var == null) {
            h2cVar = null;
        } else {
            h2cVar = (h2c) ((ni9) this.d.c).get(z57Var);
        }
        if (z57Var != null && h2cVar != null) {
            return S(h2cVar, h2cVar.g(z57Var.a, this.b).c, z57Var);
        }
        int l0 = this.h.l0();
        h2c y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = h2c.a;
        }
        return S(y0, l0, null);
    }

    public final ok S(h2c h2cVar, int i, z57 z57Var) {
        z57 z57Var2;
        boolean z;
        if (h2cVar.p()) {
            z57Var2 = null;
        } else {
            z57Var2 = z57Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (h2cVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (z57Var2 != null && z57Var2.c()) {
            if (z && this.h.k0() == z57Var2.b && this.h.L() == z57Var2.c) {
                j = this.h.n();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!h2cVar.p()) {
            j = nmc.i0(h2cVar.m(i, this.c, 0L).k);
        }
        return new ok(elapsedRealtime, h2cVar, i, z57Var2, j, this.h.y0(), this.h.l0(), (z57) this.d.d, this.h.n(), this.h.o());
    }

    public final ok T(int i, z57 z57Var) {
        this.h.getClass();
        if (z57Var != null) {
            if (((h2c) ((ni9) this.d.c).get(z57Var)) != null) {
                return R(z57Var);
            }
            return S(h2c.a, i, z57Var);
        }
        h2c y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = h2c.a;
        }
        return S(y0, i, null);
    }

    public final ok U() {
        return R((z57) this.d.f);
    }

    public final void V(ok okVar, int i, re6 re6Var) {
        this.e.put(i, okVar);
        this.f.e(i, re6Var);
    }

    public final void W(q94 q94Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((yu5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        k7f.p(z);
        this.h = q94Var;
        this.n = this.a.a(looper, null);
        ue6 ue6Var = this.f;
        l92 l92Var = new l92(this, q94Var, (byte) 19);
        wqb wqbVar = this.a;
        if (wqbVar == null) {
            z2 = false;
        }
        k7f.p(z2);
        this.f = new ue6(ue6Var.d, looper, looper.getThread(), wqbVar, l92Var, ue6Var.i);
    }

    @Override
    public final void a(int i, z57 z57Var, Exception exc) {
        ok T = T(i, z57Var);
        V(T, 1024, new vc3(T, exc, (byte) 17));
    }

    @Override
    public final void b(qqc qqcVar) {
        ok U = U();
        V(U, 25, new xc3(U, qqcVar));
    }

    @Override
    public final void c(int i) {
        ok Q = Q();
        V(Q, 6, new yw2(Q, i));
    }

    @Override
    public final void e(int i) {
        ok U = U();
        V(U, 21, new vc3(U, i, (byte) 21));
    }

    @Override
    public final void g(int i) {
        ok Q = Q();
        V(Q, 8, new vc3(Q, i, (byte) 3));
    }

    @Override
    public final void i(int i, z57 z57Var, oz6 oz6Var) {
        ok T = T(i, z57Var);
        V(T, 1004, new l92((Object) T, (Object) oz6Var, (byte) 20));
    }

    @Override
    public final void j(boolean z) {
        ok U = U();
        V(U, 23, new vc3(U, z, (byte) 29));
    }

    @Override
    public final void k(int i, z57 z57Var, oz6 oz6Var) {
        ok T = T(i, z57Var);
        V(T, 1005, new vc3(T, oz6Var, (byte) 25));
    }

    @Override
    public final void l(y00 y00Var) {
        ok U = U();
        V(U, 20, new yw2(U, y00Var, (byte) 20));
    }

    @Override
    public final void m(icc iccVar) {
        ok Q = Q();
        V(Q, 19, new vc3(Q, iccVar, (byte) 28));
    }

    @Override
    public final void n(int i, z57 z57Var, int i2) {
        ok T = T(i, z57Var);
        V(T, 1022, new vc3(T, i2, (byte) 16));
    }

    @Override
    public final void o(boolean z) {
        ok Q = Q();
        V(Q, 3, new vc3(Q, z, (byte) 22));
    }

    @Override
    public final void p(int i, boolean z) {
        ok Q = Q();
        V(Q, 5, new yw2(Q, z, i, (byte) 28));
    }

    @Override
    public final void q(float f) {
        ok U = U();
        V(U, 22, new yc3(U, f));
    }

    @Override
    public final void r(int i, kz6 kz6Var) {
        ok Q = Q();
        V(Q, 1, new yc3(Q, kz6Var, i));
    }

    @Override
    public final void s(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var) {
        ok T = T(i, z57Var);
        V(T, 1002, new vc3(T, (Object) bh6Var, (Object) oz6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        ok Q = Q();
        V(Q, 4, new vc3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var) {
        ok T = T(i, z57Var);
        V(T, 1001, new vc3(T, (Object) bh6Var, (Object) oz6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        ok Q = Q();
        V(Q, 9, new yc3(Q, z));
    }

    @Override
    public final void w(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var, IOException iOException, boolean z) {
        ok T = T(i, z57Var);
        V(T, 1003, new ow2(T, bh6Var, oz6Var, iOException, z));
    }

    @Override
    public final void x(i73 i73Var) {
        ok Q = Q();
        V(Q, 27, new vc3(Q, i73Var, (byte) 4));
    }

    @Override
    public final void y(int i, z57 z57Var) {
        ok T = T(i, z57Var);
        V(T, 1025, new yc3(T));
    }

    @Override
    public final void z(lcc lccVar) {
        ok Q = Q();
        V(Q, 2, new yw2(Q, lccVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d(uo8 uo8Var) {
    }

    @Override
    public final void f(boolean z) {
    }

    @Override
    public final void h(int i) {
    }
}
