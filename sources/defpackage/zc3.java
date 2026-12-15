package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class zc3 implements wo8, e67, nu3 {
    public final arb a;
    public final g2c b;
    public final i2c c;
    public final eq d;
    public final SparseArray e;
    public ve6 f;
    public r94 h;
    public crb n;
    public boolean r;

    public zc3(arb arbVar) {
        arbVar.getClass();
        this.a = arbVar;
        this.f = new ve6(pmc.z().getThread());
        g2c g2cVar = new g2c();
        this.b = g2cVar;
        this.c = new i2c();
        ?? obj = new Object();
        obj.a = g2cVar;
        xu5 xu5Var = zu5.b;
        obj.b = ji9.e;
        obj.c = oi9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, xo8 xo8Var, xo8 xo8Var2) {
        if (i == 1) {
            this.r = false;
        }
        r94 r94Var = this.h;
        r94Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(r94Var, (zu5) eqVar.b, (a67) eqVar.e, (g2c) eqVar.a);
        ok Q = Q();
        V(Q, 11, new wc3(Q, i, xo8Var, xo8Var2));
    }

    @Override
    public final void B(tz6 tz6Var) {
        ok Q = Q();
        V(Q, 14, new vc3(Q, tz6Var, (byte) 11));
    }

    @Override
    public final void C(tz6 tz6Var) {
        ok Q = Q();
        V(Q, 15, new yc3(Q, tz6Var, (byte) 5));
    }

    @Override
    public final void D(j2c j2cVar, int i) {
        r94 r94Var = this.h;
        r94Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(r94Var, (zu5) eqVar.b, (a67) eqVar.e, (g2c) eqVar.a);
        eqVar.s(r94Var.y0());
        ok Q = Q();
        V(Q, 0, new yc3(Q, i));
    }

    @Override
    public final void E(d94 d94Var) {
        ok Q;
        a67 a67Var;
        if ((d94Var instanceof d94) && (a67Var = d94Var.r) != null) {
            Q = R(a67Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new yw2(Q, d94Var, (byte) 26));
    }

    @Override
    public final void F(d94 d94Var) {
        ok Q;
        a67 a67Var;
        if ((d94Var instanceof d94) && (a67Var = d94Var.r) != null) {
            Q = R(a67Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new ow2(Q, d94Var, (byte) 14));
    }

    @Override
    public final void G(ji9 ji9Var) {
        ok Q = Q();
        V(Q, 27, new vc3(Q, ji9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        ok Q = Q();
        V(Q, -1, new yw2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, a67 a67Var) {
        ok T = T(i, a67Var);
        V(T, 1027, new vc3(T, (byte) 26));
    }

    @Override
    public final void J(jo8 jo8Var) {
        ok Q = Q();
        V(Q, 12, new yw2(Q, jo8Var, (byte) 17));
    }

    @Override
    public final void K(uo8 uo8Var) {
        ok Q = Q();
        V(Q, 13, new yc3(Q, uo8Var, (byte) 8));
    }

    @Override
    public final void L(lm7 lm7Var) {
        ok Q = Q();
        V(Q, 28, new yw2(Q, lm7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        ok U = U();
        V(U, 24, new vc3(U, i, i2));
    }

    @Override
    public final void N(int i, a67 a67Var, bm2 bm2Var) {
        ok T = T(i, a67Var);
        V(T, 1023, new yc3(T, bm2Var, (byte) 3));
    }

    @Override
    public final void O(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var, int i2) {
        ok T = T(i, a67Var);
        V(T, 1000, new vc3(T, ch6Var, pz6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        ok Q = Q();
        V(Q, 7, new yw2(Q, z));
    }

    public final ok Q() {
        return R((a67) this.d.d);
    }

    public final ok R(a67 a67Var) {
        j2c j2cVar;
        this.h.getClass();
        if (a67Var == null) {
            j2cVar = null;
        } else {
            j2cVar = (j2c) ((oi9) this.d.c).get(a67Var);
        }
        if (a67Var != null && j2cVar != null) {
            return S(j2cVar, j2cVar.g(a67Var.a, this.b).c, a67Var);
        }
        int l0 = this.h.l0();
        j2c y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = j2c.a;
        }
        return S(y0, l0, null);
    }

    public final ok S(j2c j2cVar, int i, a67 a67Var) {
        a67 a67Var2;
        boolean z;
        if (j2cVar.p()) {
            a67Var2 = null;
        } else {
            a67Var2 = a67Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (j2cVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (a67Var2 != null && a67Var2.c()) {
            if (z && this.h.k0() == a67Var2.b && this.h.L() == a67Var2.c) {
                j = this.h.n();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!j2cVar.p()) {
            j = pmc.i0(j2cVar.m(i, this.c, 0L).k);
        }
        return new ok(elapsedRealtime, j2cVar, i, a67Var2, j, this.h.y0(), this.h.l0(), (a67) this.d.d, this.h.n(), this.h.o());
    }

    public final ok T(int i, a67 a67Var) {
        this.h.getClass();
        if (a67Var != null) {
            if (((j2c) ((oi9) this.d.c).get(a67Var)) != null) {
                return R(a67Var);
            }
            return S(j2c.a, i, a67Var);
        }
        j2c y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = j2c.a;
        }
        return S(y0, i, null);
    }

    public final ok U() {
        return R((a67) this.d.f);
    }

    public final void V(ok okVar, int i, se6 se6Var) {
        this.e.put(i, okVar);
        this.f.e(i, se6Var);
    }

    public final void W(r94 r94Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((zu5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        m7f.p(z);
        this.h = r94Var;
        this.n = this.a.a(looper, null);
        ve6 ve6Var = this.f;
        l92 l92Var = new l92(this, r94Var, (byte) 19);
        arb arbVar = this.a;
        if (arbVar == null) {
            z2 = false;
        }
        m7f.p(z2);
        this.f = new ve6(ve6Var.d, looper, looper.getThread(), arbVar, l92Var, ve6Var.i);
    }

    @Override
    public final void a(int i, a67 a67Var, Exception exc) {
        ok T = T(i, a67Var);
        V(T, 1024, new vc3(T, exc, (byte) 17));
    }

    @Override
    public final void b(sqc sqcVar) {
        ok U = U();
        V(U, 25, new xc3(U, sqcVar));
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
    public final void i(int i, a67 a67Var, pz6 pz6Var) {
        ok T = T(i, a67Var);
        V(T, 1004, new l92((Object) T, (Object) pz6Var, (byte) 20));
    }

    @Override
    public final void j(boolean z) {
        ok U = U();
        V(U, 23, new vc3(U, z, (byte) 29));
    }

    @Override
    public final void k(int i, a67 a67Var, pz6 pz6Var) {
        ok T = T(i, a67Var);
        V(T, 1005, new vc3(T, pz6Var, (byte) 25));
    }

    @Override
    public final void l(y00 y00Var) {
        ok U = U();
        V(U, 20, new yw2(U, y00Var, (byte) 20));
    }

    @Override
    public final void m(kcc kccVar) {
        ok Q = Q();
        V(Q, 19, new vc3(Q, kccVar, (byte) 28));
    }

    @Override
    public final void n(int i, a67 a67Var, int i2) {
        ok T = T(i, a67Var);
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
    public final void r(int i, lz6 lz6Var) {
        ok Q = Q();
        V(Q, 1, new yc3(Q, lz6Var, i));
    }

    @Override
    public final void s(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var) {
        ok T = T(i, a67Var);
        V(T, 1002, new vc3(T, (Object) ch6Var, (Object) pz6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        ok Q = Q();
        V(Q, 4, new vc3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var) {
        ok T = T(i, a67Var);
        V(T, 1001, new vc3(T, (Object) ch6Var, (Object) pz6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        ok Q = Q();
        V(Q, 9, new yc3(Q, z));
    }

    @Override
    public final void w(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var, IOException iOException, boolean z) {
        ok T = T(i, a67Var);
        V(T, 1003, new ow2(T, ch6Var, pz6Var, iOException, z));
    }

    @Override
    public final void x(i73 i73Var) {
        ok Q = Q();
        V(Q, 27, new vc3(Q, i73Var, (byte) 4));
    }

    @Override
    public final void y(int i, a67 a67Var) {
        ok T = T(i, a67Var);
        V(T, 1025, new yc3(T));
    }

    @Override
    public final void z(ncc nccVar) {
        ok Q = Q();
        V(Q, 2, new yw2(Q, nccVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d(vo8 vo8Var) {
    }

    @Override
    public final void f(boolean z) {
    }

    @Override
    public final void h(int i) {
    }
}
