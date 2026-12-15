package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class zc3 implements so8, a67, ku3 {
    public final pqb a;
    public final x1c b;
    public final z1c c;
    public final eq d;
    public final SparseArray e;
    public se6 f;
    public o94 h;
    public rqb n;
    public boolean r;

    public zc3(pqb pqbVar) {
        pqbVar.getClass();
        this.a = pqbVar;
        this.f = new se6(gmc.z().getThread());
        x1c x1cVar = new x1c();
        this.b = x1cVar;
        this.c = new z1c();
        ?? obj = new Object();
        obj.a = x1cVar;
        uu5 uu5Var = wu5.b;
        obj.b = fi9.e;
        obj.c = ki9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, to8 to8Var, to8 to8Var2) {
        if (i == 1) {
            this.r = false;
        }
        o94 o94Var = this.h;
        o94Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(o94Var, (wu5) eqVar.b, (w57) eqVar.e, (x1c) eqVar.a);
        ok Q = Q();
        V(Q, 11, new wc3(Q, i, to8Var, to8Var2));
    }

    @Override
    public final void B(pz6 pz6Var) {
        ok Q = Q();
        V(Q, 14, new vc3(Q, pz6Var, (byte) 11));
    }

    @Override
    public final void C(pz6 pz6Var) {
        ok Q = Q();
        V(Q, 15, new yc3(Q, pz6Var, (byte) 5));
    }

    @Override
    public final void D(a2c a2cVar, int i) {
        o94 o94Var = this.h;
        o94Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(o94Var, (wu5) eqVar.b, (w57) eqVar.e, (x1c) eqVar.a);
        eqVar.s(o94Var.y0());
        ok Q = Q();
        V(Q, 0, new yc3(Q, i));
    }

    @Override
    public final void E(a94 a94Var) {
        ok Q;
        w57 w57Var;
        if ((a94Var instanceof a94) && (w57Var = a94Var.r) != null) {
            Q = R(w57Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new yw2(Q, a94Var, (byte) 26));
    }

    @Override
    public final void F(a94 a94Var) {
        ok Q;
        w57 w57Var;
        if ((a94Var instanceof a94) && (w57Var = a94Var.r) != null) {
            Q = R(w57Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new ow2(Q, a94Var, (byte) 14));
    }

    @Override
    public final void G(fi9 fi9Var) {
        ok Q = Q();
        V(Q, 27, new vc3(Q, fi9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        ok Q = Q();
        V(Q, -1, new yw2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, w57 w57Var) {
        ok T = T(i, w57Var);
        V(T, 1027, new vc3(T, (byte) 26));
    }

    @Override
    public final void J(fo8 fo8Var) {
        ok Q = Q();
        V(Q, 12, new yw2(Q, fo8Var, (byte) 17));
    }

    @Override
    public final void K(qo8 qo8Var) {
        ok Q = Q();
        V(Q, 13, new yc3(Q, qo8Var, (byte) 8));
    }

    @Override
    public final void L(hm7 hm7Var) {
        ok Q = Q();
        V(Q, 28, new yw2(Q, hm7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        ok U = U();
        V(U, 24, new vc3(U, i, i2));
    }

    @Override
    public final void N(int i, w57 w57Var, bm2 bm2Var) {
        ok T = T(i, w57Var);
        V(T, 1023, new yc3(T, bm2Var, (byte) 3));
    }

    @Override
    public final void O(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var, int i2) {
        ok T = T(i, w57Var);
        V(T, 1000, new vc3(T, zg6Var, lz6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        ok Q = Q();
        V(Q, 7, new yw2(Q, z));
    }

    public final ok Q() {
        return R((w57) this.d.d);
    }

    public final ok R(w57 w57Var) {
        a2c a2cVar;
        this.h.getClass();
        if (w57Var == null) {
            a2cVar = null;
        } else {
            a2cVar = (a2c) ((ki9) this.d.c).get(w57Var);
        }
        if (w57Var != null && a2cVar != null) {
            return S(a2cVar, a2cVar.g(w57Var.a, this.b).c, w57Var);
        }
        int l0 = this.h.l0();
        a2c y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = a2c.a;
        }
        return S(y0, l0, null);
    }

    public final ok S(a2c a2cVar, int i, w57 w57Var) {
        w57 w57Var2;
        boolean z;
        if (a2cVar.p()) {
            w57Var2 = null;
        } else {
            w57Var2 = w57Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a2cVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (w57Var2 != null && w57Var2.c()) {
            if (z && this.h.k0() == w57Var2.b && this.h.L() == w57Var2.c) {
                j = this.h.n();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!a2cVar.p()) {
            j = gmc.i0(a2cVar.m(i, this.c, 0L).k);
        }
        return new ok(elapsedRealtime, a2cVar, i, w57Var2, j, this.h.y0(), this.h.l0(), (w57) this.d.d, this.h.n(), this.h.o());
    }

    public final ok T(int i, w57 w57Var) {
        this.h.getClass();
        if (w57Var != null) {
            if (((a2c) ((ki9) this.d.c).get(w57Var)) != null) {
                return R(w57Var);
            }
            return S(a2c.a, i, w57Var);
        }
        a2c y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = a2c.a;
        }
        return S(y0, i, null);
    }

    public final ok U() {
        return R((w57) this.d.f);
    }

    public final void V(ok okVar, int i, pe6 pe6Var) {
        this.e.put(i, okVar);
        this.f.e(i, pe6Var);
    }

    public final void W(o94 o94Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((wu5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        a7f.p(z);
        this.h = o94Var;
        this.n = this.a.a(looper, null);
        se6 se6Var = this.f;
        l92 l92Var = new l92(this, o94Var, (byte) 19);
        pqb pqbVar = this.a;
        if (pqbVar == null) {
            z2 = false;
        }
        a7f.p(z2);
        this.f = new se6(se6Var.d, looper, looper.getThread(), pqbVar, l92Var, se6Var.i);
    }

    @Override
    public final void a(int i, w57 w57Var, Exception exc) {
        ok T = T(i, w57Var);
        V(T, 1024, new vc3(T, exc, (byte) 17));
    }

    @Override
    public final void b(iqc iqcVar) {
        ok U = U();
        V(U, 25, new xc3(U, iqcVar));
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
    public final void i(int i, w57 w57Var, lz6 lz6Var) {
        ok T = T(i, w57Var);
        V(T, 1004, new l92((Object) T, (Object) lz6Var, (byte) 20));
    }

    @Override
    public final void j(boolean z) {
        ok U = U();
        V(U, 23, new vc3(U, z, (byte) 29));
    }

    @Override
    public final void k(int i, w57 w57Var, lz6 lz6Var) {
        ok T = T(i, w57Var);
        V(T, 1005, new vc3(T, lz6Var, (byte) 25));
    }

    @Override
    public final void l(y00 y00Var) {
        ok U = U();
        V(U, 20, new yw2(U, y00Var, (byte) 20));
    }

    @Override
    public final void m(bcc bccVar) {
        ok Q = Q();
        V(Q, 19, new vc3(Q, bccVar, (byte) 28));
    }

    @Override
    public final void n(int i, w57 w57Var, int i2) {
        ok T = T(i, w57Var);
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
    public final void r(int i, hz6 hz6Var) {
        ok Q = Q();
        V(Q, 1, new yc3(Q, hz6Var, i));
    }

    @Override
    public final void s(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var) {
        ok T = T(i, w57Var);
        V(T, 1002, new vc3(T, (Object) zg6Var, (Object) lz6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        ok Q = Q();
        V(Q, 4, new vc3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var) {
        ok T = T(i, w57Var);
        V(T, 1001, new vc3(T, (Object) zg6Var, (Object) lz6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        ok Q = Q();
        V(Q, 9, new yc3(Q, z));
    }

    @Override
    public final void w(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var, IOException iOException, boolean z) {
        ok T = T(i, w57Var);
        V(T, 1003, new ow2(T, zg6Var, lz6Var, iOException, z));
    }

    @Override
    public final void x(i73 i73Var) {
        ok Q = Q();
        V(Q, 27, new vc3(Q, i73Var, (byte) 4));
    }

    @Override
    public final void y(int i, w57 w57Var) {
        ok T = T(i, w57Var);
        V(T, 1025, new yc3(T));
    }

    @Override
    public final void z(ecc eccVar) {
        ok Q = Q();
        V(Q, 2, new yw2(Q, eccVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d(ro8 ro8Var) {
    }

    @Override
    public final void f(boolean z) {
    }

    @Override
    public final void h(int i) {
    }
}
