package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
public final class zc3 implements yo8, g67, nu3 {
    public final crb a;
    public final i2c b;
    public final k2c c;
    public final eq d;
    public final SparseArray e;
    public xe6 f;
    public r94 h;
    public erb n;
    public boolean r;

    public zc3(crb crbVar) {
        crbVar.getClass();
        this.a = crbVar;
        this.f = new xe6(smc.z().getThread());
        i2c i2cVar = new i2c();
        this.b = i2cVar;
        this.c = new k2c();
        ?? obj = new Object();
        obj.a = i2cVar;
        zu5 zu5Var = bv5.b;
        obj.b = li9.e;
        obj.c = qi9.h;
        this.d = obj;
        this.e = new SparseArray();
    }

    @Override
    public final void A(int i, zo8 zo8Var, zo8 zo8Var2) {
        if (i == 1) {
            this.r = false;
        }
        r94 r94Var = this.h;
        r94Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(r94Var, (bv5) eqVar.b, (c67) eqVar.e, (i2c) eqVar.a);
        ok Q = Q();
        V(Q, 11, new wc3(Q, i, zo8Var, zo8Var2));
    }

    @Override
    public final void B(vz6 vz6Var) {
        ok Q = Q();
        V(Q, 14, new vc3(Q, vz6Var, (byte) 11));
    }

    @Override
    public final void C(vz6 vz6Var) {
        ok Q = Q();
        V(Q, 15, new yc3(Q, vz6Var, (byte) 5));
    }

    @Override
    public final void D(l2c l2cVar, int i) {
        r94 r94Var = this.h;
        r94Var.getClass();
        eq eqVar = this.d;
        eqVar.d = eq.e(r94Var, (bv5) eqVar.b, (c67) eqVar.e, (i2c) eqVar.a);
        eqVar.s(r94Var.y0());
        ok Q = Q();
        V(Q, 0, new yc3(Q, i));
    }

    @Override
    public final void E(d94 d94Var) {
        ok Q;
        c67 c67Var;
        if ((d94Var instanceof d94) && (c67Var = d94Var.r) != null) {
            Q = R(c67Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new yw2(Q, d94Var, (byte) 26));
    }

    @Override
    public final void F(d94 d94Var) {
        ok Q;
        c67 c67Var;
        if ((d94Var instanceof d94) && (c67Var = d94Var.r) != null) {
            Q = R(c67Var);
        } else {
            Q = Q();
        }
        V(Q, 10, new ow2(Q, d94Var, (byte) 14));
    }

    @Override
    public final void G(li9 li9Var) {
        ok Q = Q();
        V(Q, 27, new vc3(Q, li9Var, (byte) 0));
    }

    @Override
    public final void H(int i, boolean z) {
        ok Q = Q();
        V(Q, -1, new yw2(Q, z, i, (byte) 19));
    }

    @Override
    public final void I(int i, c67 c67Var) {
        ok T = T(i, c67Var);
        V(T, 1027, new vc3(T, (byte) 26));
    }

    @Override
    public final void J(lo8 lo8Var) {
        ok Q = Q();
        V(Q, 12, new yw2(Q, lo8Var, (byte) 17));
    }

    @Override
    public final void K(wo8 wo8Var) {
        ok Q = Q();
        V(Q, 13, new yc3(Q, wo8Var, (byte) 8));
    }

    @Override
    public final void L(nm7 nm7Var) {
        ok Q = Q();
        V(Q, 28, new yw2(Q, nm7Var, (byte) 21));
    }

    @Override
    public final void M(int i, int i2) {
        ok U = U();
        V(U, 24, new vc3(U, i, i2));
    }

    @Override
    public final void N(int i, c67 c67Var, bm2 bm2Var) {
        ok T = T(i, c67Var);
        V(T, 1023, new yc3(T, bm2Var, (byte) 3));
    }

    @Override
    public final void O(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var, int i2) {
        ok T = T(i, c67Var);
        V(T, 1000, new vc3(T, eh6Var, rz6Var, i2));
    }

    @Override
    public final void P(boolean z) {
        ok Q = Q();
        V(Q, 7, new yw2(Q, z));
    }

    public final ok Q() {
        return R((c67) this.d.d);
    }

    public final ok R(c67 c67Var) {
        l2c l2cVar;
        this.h.getClass();
        if (c67Var == null) {
            l2cVar = null;
        } else {
            l2cVar = (l2c) ((qi9) this.d.c).get(c67Var);
        }
        if (c67Var != null && l2cVar != null) {
            return S(l2cVar, l2cVar.g(c67Var.a, this.b).c, c67Var);
        }
        int l0 = this.h.l0();
        l2c y0 = this.h.y0();
        if (l0 >= y0.o()) {
            y0 = l2c.a;
        }
        return S(y0, l0, null);
    }

    public final ok S(l2c l2cVar, int i, c67 c67Var) {
        c67 c67Var2;
        boolean z;
        if (l2cVar.p()) {
            c67Var2 = null;
        } else {
            c67Var2 = c67Var;
        }
        this.a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (l2cVar.equals(this.h.y0()) && i == this.h.l0()) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (c67Var2 != null && c67Var2.c()) {
            if (z && this.h.k0() == c67Var2.b && this.h.L() == c67Var2.c) {
                j = this.h.n();
            }
        } else if (z) {
            j = this.h.Y();
        } else if (!l2cVar.p()) {
            j = smc.i0(l2cVar.m(i, this.c, 0L).k);
        }
        return new ok(elapsedRealtime, l2cVar, i, c67Var2, j, this.h.y0(), this.h.l0(), (c67) this.d.d, this.h.n(), this.h.o());
    }

    public final ok T(int i, c67 c67Var) {
        this.h.getClass();
        if (c67Var != null) {
            if (((l2c) ((qi9) this.d.c).get(c67Var)) != null) {
                return R(c67Var);
            }
            return S(l2c.a, i, c67Var);
        }
        l2c y0 = this.h.y0();
        if (i >= y0.o()) {
            y0 = l2c.a;
        }
        return S(y0, i, null);
    }

    public final ok U() {
        return R((c67) this.d.f);
    }

    public final void V(ok okVar, int i, ue6 ue6Var) {
        this.e.put(i, okVar);
        this.f.e(i, ue6Var);
    }

    public final void W(r94 r94Var, Looper looper) {
        boolean z;
        boolean z2 = true;
        if (this.h != null && !((bv5) this.d.b).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        o7f.p(z);
        this.h = r94Var;
        this.n = this.a.a(looper, null);
        xe6 xe6Var = this.f;
        l92 l92Var = new l92(this, r94Var, (byte) 19);
        crb crbVar = this.a;
        if (crbVar == null) {
            z2 = false;
        }
        o7f.p(z2);
        this.f = new xe6(xe6Var.d, looper, looper.getThread(), crbVar, l92Var, xe6Var.i);
    }

    @Override
    public final void a(int i, c67 c67Var, Exception exc) {
        ok T = T(i, c67Var);
        V(T, 1024, new vc3(T, exc, (byte) 17));
    }

    @Override
    public final void b(uqc uqcVar) {
        ok U = U();
        V(U, 25, new xc3(U, uqcVar));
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
    public final void i(int i, c67 c67Var, rz6 rz6Var) {
        ok T = T(i, c67Var);
        V(T, 1004, new l92((Object) T, (Object) rz6Var, (byte) 20));
    }

    @Override
    public final void j(boolean z) {
        ok U = U();
        V(U, 23, new vc3(U, z, (byte) 29));
    }

    @Override
    public final void k(int i, c67 c67Var, rz6 rz6Var) {
        ok T = T(i, c67Var);
        V(T, 1005, new vc3(T, rz6Var, (byte) 25));
    }

    @Override
    public final void l(y00 y00Var) {
        ok U = U();
        V(U, 20, new yw2(U, y00Var, (byte) 20));
    }

    @Override
    public final void m(mcc mccVar) {
        ok Q = Q();
        V(Q, 19, new vc3(Q, mccVar, (byte) 28));
    }

    @Override
    public final void n(int i, c67 c67Var, int i2) {
        ok T = T(i, c67Var);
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
    public final void r(int i, nz6 nz6Var) {
        ok Q = Q();
        V(Q, 1, new yc3(Q, nz6Var, i));
    }

    @Override
    public final void s(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var) {
        ok T = T(i, c67Var);
        V(T, 1002, new vc3(T, (Object) eh6Var, (Object) rz6Var, (byte) 14));
    }

    @Override
    public final void t(int i) {
        ok Q = Q();
        V(Q, 4, new vc3(Q, i, (byte) 2));
    }

    @Override
    public final void u(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var) {
        ok T = T(i, c67Var);
        V(T, 1001, new vc3(T, (Object) eh6Var, (Object) rz6Var, (byte) 18));
    }

    @Override
    public final void v(boolean z) {
        ok Q = Q();
        V(Q, 9, new yc3(Q, z));
    }

    @Override
    public final void w(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        ok T = T(i, c67Var);
        V(T, 1003, new ow2(T, eh6Var, rz6Var, iOException, z));
    }

    @Override
    public final void x(i73 i73Var) {
        ok Q = Q();
        V(Q, 27, new vc3(Q, i73Var, (byte) 4));
    }

    @Override
    public final void y(int i, c67 c67Var) {
        ok T = T(i, c67Var);
        V(T, 1025, new yc3(T));
    }

    @Override
    public final void z(pcc pccVar) {
        ok Q = Q();
        V(Q, 2, new yw2(Q, pccVar, (byte) 27));
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d(xo8 xo8Var) {
    }

    @Override
    public final void f(boolean z) {
    }

    @Override
    public final void h(int i) {
    }
}
