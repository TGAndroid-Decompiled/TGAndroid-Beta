package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class y30 implements gl8 {
    public final byte a;
    public final Object b;

    public y30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, hl8 hl8Var, hl8 hl8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(jx6 jx6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(jx6 jx6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(wxb wxbVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(f84 f84Var) {
        byte b = this.a;
    }

    @Override
    public final void F(f84 f84Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e40) obj).g(f84Var);
                return;
            case 1:
                su9 su9Var = (su9) obj;
                dt9 dt9Var = su9Var.m;
                dt9Var.b("preview player error: code=" + f84Var.a);
                su9Var.h(f84Var);
                return;
            case 2:
                ue4.e("[RtmpStream] player error", f84Var);
                ax9 ax9Var = (ax9) obj;
                ax9Var.j.clear();
                t84 t84Var = ax9Var.f;
                if (t84Var != null) {
                    t84Var.t();
                    ax9Var.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(se9 se9Var) {
        byte b = this.a;
    }

    @Override
    public final void H(int i, boolean z) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return;
            default:
                llc llcVar = (llc) this.b;
                if (!llcVar.I && i == 3) {
                    llcVar.I = true;
                    if (llcVar.H && llcVar.J) {
                        llcVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(tk8 tk8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(el8 el8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(zj7 zj7Var) {
        byte b = this.a;
    }

    @Override
    public final void M(int i, int i2) {
        byte b = this.a;
    }

    @Override
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                e40 e40Var = (e40) obj;
                v30 v30Var = e40Var.E;
                Handler handler = e40Var.i;
                if (e40Var.u != z) {
                    e40Var.u = z;
                    handler.removeCallbacks(v30Var);
                    if (z) {
                        handler.post(v30Var);
                    }
                    e40Var.f.getClass();
                    e40Var.m();
                    return;
                }
                return;
            case 1:
                su9 su9Var = (su9) obj;
                if (su9Var.b0 == 5) {
                    su9Var.z(z);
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
    public final void a(hmc hmcVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                zw9 zw9Var = ((ax9) this.b).g;
                if (zw9Var != null && (i = hmcVar.a) > 0 && (i2 = hmcVar.b) > 0) {
                    zw9Var.a(i, i2);
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
    }

    @Override
    public final void c(fl8 fl8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                na0 na0Var = (na0) this.b;
                ((qjb) na0Var.g).a();
                ((rjb) na0Var.h).a();
                ((sjb) na0Var.i).a();
                ((tjb) na0Var.j).a();
                return;
            default:
                return;
        }
    }

    @Override
    public final void d(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void e(int i) {
        byte b = this.a;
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
    public final void i(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void l(n00 n00Var) {
        byte b = this.a;
    }

    @Override
    public final void m(z7c z7cVar) {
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
                su9 su9Var = (su9) this.b;
                if (su9Var.b0 == 5) {
                    ((r) su9Var.d.b).o();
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
    public final void r(int i, bx6 bx6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        t84 t84Var;
        t84 t84Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                e40 e40Var = (e40) obj;
                if (i == 4 && e40Var.G == 5 && (t84Var = e40Var.A) != null) {
                    t84Var.k1(e40Var.r);
                    e40Var.A.V(false);
                    return;
                }
                return;
            case 1:
                su9 su9Var = (su9) obj;
                su9Var.m.b("preview playback state=" + i);
                if (su9Var.b0 == 5 && i == 4 && (t84Var2 = su9Var.X) != null) {
                    t84Var2.k1(su9Var.L);
                    su9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                ax9 ax9Var = (ax9) obj;
                if (i == 4) {
                    z = true;
                }
                ax9Var.l = z;
                if (ax9Var.f != null) {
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
                    sb.append(ax9Var.f.l0());
                    sb.append("/");
                    sb.append(ax9Var.j.size());
                    sb.append(" +");
                    sb.append(ax9Var.f.k());
                    sb.append(" ms");
                    ax9Var.c(sb.toString());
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
    public final void x(m63 m63Var) {
        byte b = this.a;
    }

    @Override
    public final void z(c8c c8cVar) {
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

    private final void A0(jx6 jx6Var) {
    }

    private final void B0(jx6 jx6Var) {
    }

    private final void C0(jx6 jx6Var) {
    }

    private final void D0(jx6 jx6Var) {
    }

    private final void E0(jx6 jx6Var) {
    }

    private final void F0(zj7 zj7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(zj7 zj7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(zj7 zj7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(zj7 zj7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(zj7 zj7Var) {
    }

    private final void J1(int i) {
    }

    private final void K1(boolean z) {
    }

    private final void L1(boolean z) {
    }

    private final void M1(boolean z) {
    }

    private final void N(int i) {
    }

    private final void N1(boolean z) {
    }

    private final void O(el8 el8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(tk8 tk8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(el8 el8Var) {
    }

    private final void Q0(tk8 tk8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(el8 el8Var) {
    }

    private final void R0(tk8 tk8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(el8 el8Var) {
    }

    private final void S0(tk8 tk8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(el8 el8Var) {
    }

    private final void T0(tk8 tk8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(m63 m63Var) {
    }

    private final void U0(int i) {
    }

    private final void V(se9 se9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(m63 m63Var) {
    }

    private final void W0(int i) {
    }

    private final void X(se9 se9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(m63 m63Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(se9 se9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a0(m63 m63Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(se9 se9Var) {
    }

    private final void b1(f84 f84Var) {
    }

    private final void c0(m63 m63Var) {
    }

    private final void c1(f84 f84Var) {
    }

    private final void d0(se9 se9Var) {
    }

    private final void d1(f84 f84Var) {
    }

    private final void e0(fl8 fl8Var) {
    }

    private final void e1(f84 f84Var) {
    }

    private final void e2(z7c z7cVar) {
    }

    private final void f0(fl8 fl8Var) {
    }

    private final void f1(f84 f84Var) {
    }

    private final void f2(z7c z7cVar) {
    }

    private final void g0(fl8 fl8Var) {
    }

    private final void g1(f84 f84Var) {
    }

    private final void g2(z7c z7cVar) {
    }

    private final void h(n00 n00Var) {
    }

    private final void h0(fl8 fl8Var) {
    }

    private final void h1(f84 f84Var) {
    }

    private final void h2(z7c z7cVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(z7c z7cVar) {
    }

    private final void j(n00 n00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(c8c c8cVar) {
    }

    private final void k(n00 n00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(c8c c8cVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(c8c c8cVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(jx6 jx6Var) {
    }

    private final void m2(c8c c8cVar) {
    }

    private final void n(n00 n00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(jx6 jx6Var) {
    }

    private final void n2(c8c c8cVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(jx6 jx6Var) {
    }

    private final void o2(hmc hmcVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(jx6 jx6Var) {
    }

    private final void p2(hmc hmcVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(jx6 jx6Var) {
    }

    private final void q2(hmc hmcVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(hmc hmcVar) {
    }

    private final void s(n00 n00Var) {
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

    private final void Z1(wxb wxbVar, int i) {
    }

    private final void a2(wxb wxbVar, int i) {
    }

    private final void b2(wxb wxbVar, int i) {
    }

    private final void c2(wxb wxbVar, int i) {
    }

    private final void d2(wxb wxbVar, int i) {
    }

    private final void i1(int i, boolean z) {
    }

    private final void j1(int i, boolean z) {
    }

    private final void k1(int i, boolean z) {
    }

    private final void l1(int i, boolean z) {
    }

    private final void v0(int i, bx6 bx6Var) {
    }

    private final void w0(int i, bx6 bx6Var) {
    }

    private final void x0(int i, bx6 bx6Var) {
    }

    private final void y0(int i, bx6 bx6Var) {
    }

    private final void z0(int i, bx6 bx6Var) {
    }

    private final void A1(int i, hl8 hl8Var, hl8 hl8Var2) {
    }

    private final void s1(int i, hl8 hl8Var, hl8 hl8Var2) {
    }

    private final void u1(int i, hl8 hl8Var, hl8 hl8Var2) {
    }

    private final void w1(int i, hl8 hl8Var, hl8 hl8Var2) {
    }

    private final void y1(int i, hl8 hl8Var, hl8 hl8Var2) {
    }
}
