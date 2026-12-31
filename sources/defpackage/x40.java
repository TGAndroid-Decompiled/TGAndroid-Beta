package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.s;
public final class x40 implements ll8 {
    public final byte a;
    public final Object b;

    public x40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, ml8 ml8Var, ml8 ml8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(ex6 ex6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(ex6 ex6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(zye zyeVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(n74 n74Var) {
        byte b = this.a;
    }

    @Override
    public final void F(n74 n74Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e50) obj).h(n74Var);
                return;
            case 1:
                kt9 kt9Var = (kt9) obj;
                mr9 mr9Var = kt9Var.o;
                mr9Var.b("preview player error: code=" + n74Var.a);
                if (kt9Var.l0 != 5) {
                    kt9Var.l(n74Var);
                    return;
                }
                kt9Var.B();
                kt9Var.d.getClass();
                kt9Var.v();
                return;
            case 2:
                qe4.e("[RtmpStream] player error", n74Var);
                qv9 qv9Var = (qv9) obj;
                qv9Var.j.clear();
                e84 e84Var = qv9Var.f;
                if (e84Var != null) {
                    e84Var.t();
                    qv9Var.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(wd9 wd9Var) {
        byte b = this.a;
    }

    @Override
    public final void I(int i, boolean z) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return;
            default:
                bof bofVar = (bof) this.b;
                if (!bofVar.L && i == 3) {
                    bofVar.L = true;
                    if (bofVar.K && bofVar.M) {
                        bofVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(xk8 xk8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(jl8 jl8Var) {
        byte b = this.a;
    }

    @Override
    public final void M(ij7 ij7Var) {
        byte b = this.a;
    }

    @Override
    public final void N(int i, int i2) {
        byte b = this.a;
    }

    @Override
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                e50 e50Var = (e50) obj;
                v40 v40Var = e50Var.E;
                Handler handler = e50Var.i;
                if (e50Var.u != z) {
                    e50Var.u = z;
                    handler.removeCallbacks(v40Var);
                    if (z) {
                        handler.post(v40Var);
                    }
                    e50Var.f.getClass();
                    e50Var.n();
                    return;
                }
                return;
            case 1:
                kt9 kt9Var = (kt9) obj;
                if (kt9Var.l0 == 5) {
                    kt9Var.J(z);
                    return;
                }
                return;
            case 2:
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
    }

    @Override
    public final void e(dpf dpfVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                pv9 pv9Var = ((qv9) this.b).g;
                if (pv9Var != null && (i = dpfVar.a) > 0 && (i2 = dpfVar.b) > 0) {
                    pv9Var.a(i, i2);
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void f(int i) {
        byte b = this.a;
    }

    @Override
    public final void g(int i) {
        byte b = this.a;
    }

    @Override
    public final void h(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void i(kl8 kl8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                nb0 nb0Var = (nb0) this.b;
                ((qgb) nb0Var.g).a();
                ((oc) nb0Var.h).j();
                ((rgb) nb0Var.i).a();
                ((sgb) nb0Var.j).a();
                return;
            default:
                return;
        }
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
    }

    @Override
    public final void l(i10 i10Var) {
        byte b = this.a;
    }

    @Override
    public final void m(r8f r8fVar) {
        byte b = this.a;
    }

    @Override
    public final void o(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            case 1:
                kt9 kt9Var = (kt9) this.b;
                if (kt9Var.l0 == 5) {
                    s sVar = (s) kt9Var.d.b;
                    sVar.D(true);
                    sVar.w();
                    return;
                }
                return;
            case 2:
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void p(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void q(float f) {
        byte b = this.a;
    }

    @Override
    public final void r(int i, ww6 ww6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        e84 e84Var;
        e84 e84Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                e50 e50Var = (e50) obj;
                if (i == 4 && e50Var.G == 5 && (e84Var = e50Var.A) != null) {
                    e84Var.l1(e50Var.r);
                    e50Var.A.V(false);
                    return;
                }
                return;
            case 1:
                kt9 kt9Var = (kt9) obj;
                kt9Var.o.b("preview playback state=" + i);
                if (kt9Var.l0 == 5 && i == 4 && (e84Var2 = kt9Var.e0) != null) {
                    e84Var2.l1(kt9Var.S);
                    kt9Var.e0.V(true);
                    return;
                }
                return;
            case 2:
                qv9 qv9Var = (qv9) obj;
                if (i == 4) {
                    z = true;
                }
                qv9Var.l = z;
                if (qv9Var.f != null) {
                    StringBuilder sb = new StringBuilder("player state ");
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    str = String.valueOf(i);
                                } else {
                                    str = "ended";
                                }
                            } else {
                                str = "ready";
                            }
                        } else {
                            str = "buffering";
                        }
                    } else {
                        str = "idle";
                    }
                    sb.append(str);
                    sb.append(" at item ");
                    sb.append(qv9Var.f.l0());
                    sb.append("/");
                    sb.append(qv9Var.j.size());
                    sb.append(" +");
                    sb.append(qv9Var.f.k());
                    sb.append(" ms");
                    qv9Var.d(sb.toString());
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void v(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void x(w43 w43Var) {
        byte b = this.a;
    }

    @Override
    public final void z(t8f t8fVar) {
        byte b = this.a;
    }

    private final void B1() {
    }

    private final void C1() {
    }

    private final void D1() {
    }

    private final void E1() {
    }

    private final void A0(ex6 ex6Var) {
    }

    private final void B0(ex6 ex6Var) {
    }

    private final void C0(ex6 ex6Var) {
    }

    private final void D0(ex6 ex6Var) {
    }

    private final void E0(ex6 ex6Var) {
    }

    private final void F0(ij7 ij7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(ij7 ij7Var) {
    }

    private final void G1(int i) {
    }

    private final void H(int i) {
    }

    private final void H0(ij7 ij7Var) {
    }

    private final void H1(int i) {
    }

    private final void I0(ij7 ij7Var) {
    }

    private final void I1(int i) {
    }

    private final void J(int i) {
    }

    private final void J0(ij7 ij7Var) {
    }

    private final void J1(int i) {
    }

    private final void K1(boolean z) {
    }

    private final void L1(boolean z) {
    }

    private final void M1(boolean z) {
    }

    private final void N1(boolean z) {
    }

    private final void O(jl8 jl8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(xk8 xk8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(jl8 jl8Var) {
    }

    private final void Q0(xk8 xk8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(jl8 jl8Var) {
    }

    private final void R0(xk8 xk8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(jl8 jl8Var) {
    }

    private final void S0(xk8 xk8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(jl8 jl8Var) {
    }

    private final void T0(xk8 xk8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(w43 w43Var) {
    }

    private final void U0(int i) {
    }

    private final void V(wd9 wd9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(w43 w43Var) {
    }

    private final void W0(int i) {
    }

    private final void X(wd9 wd9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(w43 w43Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(wd9 wd9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a(i10 i10Var) {
    }

    private final void a0(w43 w43Var) {
    }

    private final void a1(int i) {
    }

    private final void b(i10 i10Var) {
    }

    private final void b0(wd9 wd9Var) {
    }

    private final void b1(n74 n74Var) {
    }

    private final void c(i10 i10Var) {
    }

    private final void c0(w43 w43Var) {
    }

    private final void c1(n74 n74Var) {
    }

    private final void d0(wd9 wd9Var) {
    }

    private final void d1(n74 n74Var) {
    }

    private final void e0(kl8 kl8Var) {
    }

    private final void e1(n74 n74Var) {
    }

    private final void e2(r8f r8fVar) {
    }

    private final void f0(kl8 kl8Var) {
    }

    private final void f1(n74 n74Var) {
    }

    private final void f2(r8f r8fVar) {
    }

    private final void g0(kl8 kl8Var) {
    }

    private final void g1(n74 n74Var) {
    }

    private final void g2(r8f r8fVar) {
    }

    private final void h0(kl8 kl8Var) {
    }

    private final void h1(n74 n74Var) {
    }

    private final void h2(r8f r8fVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(r8f r8fVar) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(t8f t8fVar) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(t8f t8fVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(t8f t8fVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(ex6 ex6Var) {
    }

    private final void m2(t8f t8fVar) {
    }

    private final void n(i10 i10Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(ex6 ex6Var) {
    }

    private final void n2(t8f t8fVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(ex6 ex6Var) {
    }

    private final void o2(dpf dpfVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(ex6 ex6Var) {
    }

    private final void p2(dpf dpfVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(ex6 ex6Var) {
    }

    private final void q2(dpf dpfVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(dpf dpfVar) {
    }

    private final void s(i10 i10Var) {
    }

    private final void s0(boolean z) {
    }

    private final void s2(float f) {
    }

    private final void t0(boolean z) {
    }

    private final void t1(int i) {
    }

    private final void t2(float f) {
    }

    private final void u(int i) {
    }

    private final void u0(boolean z) {
    }

    private final void u2(float f) {
    }

    private final void v1(int i) {
    }

    private final void v2(float f) {
    }

    private final void w(int i) {
    }

    private final void w2(float f) {
    }

    private final void x1(int i) {
    }

    private final void y(int i) {
    }

    private final void z1(int i) {
    }

    private final void K0(int i, boolean z) {
    }

    private final void L0(int i, boolean z) {
    }

    private final void M0(int i, boolean z) {
    }

    private final void N0(int i, boolean z) {
    }

    private final void O0(int i, boolean z) {
    }

    private final void U1(int i, int i2) {
    }

    private final void V1(int i, int i2) {
    }

    private final void W1(int i, int i2) {
    }

    private final void X1(int i, int i2) {
    }

    private final void Y1(int i, int i2) {
    }

    private final void Z1(zye zyeVar, int i) {
    }

    private final void a2(zye zyeVar, int i) {
    }

    private final void b2(zye zyeVar, int i) {
    }

    private final void c2(zye zyeVar, int i) {
    }

    private final void d2(zye zyeVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, ww6 ww6Var) {
    }

    private final void w0(int i, ww6 ww6Var) {
    }

    private final void x0(int i, ww6 ww6Var) {
    }

    private final void y0(int i, ww6 ww6Var) {
    }

    private final void z0(int i, ww6 ww6Var) {
    }

    private final void A1(int i, ml8 ml8Var, ml8 ml8Var2) {
    }

    private final void s1(int i, ml8 ml8Var, ml8 ml8Var2) {
    }

    private final void u1(int i, ml8 ml8Var, ml8 ml8Var2) {
    }

    private final void w1(int i, ml8 ml8Var, ml8 ml8Var2) {
    }

    private final void y1(int i, ml8 ml8Var, ml8 ml8Var2) {
    }
}
