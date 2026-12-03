package defpackage;

import android.os.Handler;
import org.telegram.ui.Components.r;
public final class z30 implements hl8 {
    public final byte a;
    public final Object b;

    public z30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, il8 il8Var, il8 il8Var2) {
        byte b = this.a;
    }

    @Override
    public final void B(lx6 lx6Var) {
        byte b = this.a;
    }

    @Override
    public final void C(lx6 lx6Var) {
        byte b = this.a;
    }

    @Override
    public final void D(wxb wxbVar, int i) {
        byte b = this.a;
    }

    @Override
    public final void E(g84 g84Var) {
        byte b = this.a;
    }

    @Override
    public final void F(g84 g84Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((f40) obj).g(g84Var);
                return;
            case 1:
                tu9 tu9Var = (tu9) obj;
                et9 et9Var = tu9Var.m;
                et9Var.b("preview player error: code=" + g84Var.a);
                tu9Var.h(g84Var);
                return;
            case 2:
                ve4.e("[RtmpStream] player error", g84Var);
                bx9 bx9Var = (bx9) obj;
                bx9Var.j.clear();
                u84 u84Var = bx9Var.f;
                if (u84Var != null) {
                    u84Var.t();
                    bx9Var.f.a();
                    return;
                }
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final void G(te9 te9Var) {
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
                mlc mlcVar = (mlc) this.b;
                if (!mlcVar.I && i == 3) {
                    mlcVar.I = true;
                    if (mlcVar.H && mlcVar.J) {
                        mlcVar.g0();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void J(uk8 uk8Var) {
        byte b = this.a;
    }

    @Override
    public final void K(fl8 fl8Var) {
        byte b = this.a;
    }

    @Override
    public final void L(ak7 ak7Var) {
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
                f40 f40Var = (f40) obj;
                w30 w30Var = f40Var.E;
                Handler handler = f40Var.i;
                if (f40Var.u != z) {
                    f40Var.u = z;
                    handler.removeCallbacks(w30Var);
                    if (z) {
                        handler.post(w30Var);
                    }
                    f40Var.f.getClass();
                    f40Var.m();
                    return;
                }
                return;
            case 1:
                tu9 tu9Var = (tu9) obj;
                if (tu9Var.b0 == 5) {
                    tu9Var.z(z);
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
    public final void a(imc imcVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                ax9 ax9Var = ((bx9) this.b).g;
                if (ax9Var != null && (i = imcVar.a) > 0 && (i2 = imcVar.b) > 0) {
                    ax9Var.a(i, i2);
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
    public final void c(gl8 gl8Var) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                oa0 oa0Var = (oa0) this.b;
                ((rjb) oa0Var.g).a();
                ((sjb) oa0Var.h).a();
                ((tjb) oa0Var.i).a();
                ((ujb) oa0Var.j).a();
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
    public final void l(o00 o00Var) {
        byte b = this.a;
    }

    @Override
    public final void m(a8c a8cVar) {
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
                tu9 tu9Var = (tu9) this.b;
                if (tu9Var.b0 == 5) {
                    ((r) tu9Var.d.b).o();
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
    public final void r(int i, dx6 dx6Var) {
        byte b = this.a;
    }

    @Override
    public final void t(int i) {
        u84 u84Var;
        u84 u84Var2;
        String str;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                f40 f40Var = (f40) obj;
                if (i == 4 && f40Var.G == 5 && (u84Var = f40Var.A) != null) {
                    u84Var.k1(f40Var.r);
                    f40Var.A.V(false);
                    return;
                }
                return;
            case 1:
                tu9 tu9Var = (tu9) obj;
                tu9Var.m.b("preview playback state=" + i);
                if (tu9Var.b0 == 5 && i == 4 && (u84Var2 = tu9Var.X) != null) {
                    u84Var2.k1(tu9Var.L);
                    tu9Var.X.V(true);
                    return;
                }
                return;
            case 2:
                bx9 bx9Var = (bx9) obj;
                if (i == 4) {
                    z = true;
                }
                bx9Var.l = z;
                if (bx9Var.f != null) {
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
                    sb.append(bx9Var.f.l0());
                    sb.append("/");
                    sb.append(bx9Var.j.size());
                    sb.append(" +");
                    sb.append(bx9Var.f.k());
                    sb.append(" ms");
                    bx9Var.c(sb.toString());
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
    public final void x(n63 n63Var) {
        byte b = this.a;
    }

    @Override
    public final void z(d8c d8cVar) {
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

    private final void A0(lx6 lx6Var) {
    }

    private final void B0(lx6 lx6Var) {
    }

    private final void C0(lx6 lx6Var) {
    }

    private final void D0(lx6 lx6Var) {
    }

    private final void E0(lx6 lx6Var) {
    }

    private final void F0(ak7 ak7Var) {
    }

    private final void F1(int i) {
    }

    private final void G0(ak7 ak7Var) {
    }

    private final void G1(int i) {
    }

    private final void H0(ak7 ak7Var) {
    }

    private final void H1(int i) {
    }

    private final void I(int i) {
    }

    private final void I0(ak7 ak7Var) {
    }

    private final void I1(int i) {
    }

    private final void J0(ak7 ak7Var) {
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

    private final void O(fl8 fl8Var) {
    }

    private final void O1(boolean z) {
    }

    private final void P0(uk8 uk8Var) {
    }

    private final void P1(boolean z) {
    }

    private final void Q(fl8 fl8Var) {
    }

    private final void Q0(uk8 uk8Var) {
    }

    private final void Q1(boolean z) {
    }

    private final void R(fl8 fl8Var) {
    }

    private final void R0(uk8 uk8Var) {
    }

    private final void R1(boolean z) {
    }

    private final void S(fl8 fl8Var) {
    }

    private final void S0(uk8 uk8Var) {
    }

    private final void S1(boolean z) {
    }

    private final void T(fl8 fl8Var) {
    }

    private final void T0(uk8 uk8Var) {
    }

    private final void T1(boolean z) {
    }

    private final void U(n63 n63Var) {
    }

    private final void U0(int i) {
    }

    private final void V(te9 te9Var) {
    }

    private final void V0(int i) {
    }

    private final void W(n63 n63Var) {
    }

    private final void W0(int i) {
    }

    private final void X(te9 te9Var) {
    }

    private final void X0(int i) {
    }

    private final void Y(n63 n63Var) {
    }

    private final void Y0(int i) {
    }

    private final void Z(te9 te9Var) {
    }

    private final void Z0(int i) {
    }

    private final void a0(n63 n63Var) {
    }

    private final void a1(int i) {
    }

    private final void b0(te9 te9Var) {
    }

    private final void b1(g84 g84Var) {
    }

    private final void c0(n63 n63Var) {
    }

    private final void c1(g84 g84Var) {
    }

    private final void d0(te9 te9Var) {
    }

    private final void d1(g84 g84Var) {
    }

    private final void e0(gl8 gl8Var) {
    }

    private final void e1(g84 g84Var) {
    }

    private final void e2(a8c a8cVar) {
    }

    private final void f0(gl8 gl8Var) {
    }

    private final void f1(g84 g84Var) {
    }

    private final void f2(a8c a8cVar) {
    }

    private final void g0(gl8 gl8Var) {
    }

    private final void g1(g84 g84Var) {
    }

    private final void g2(a8c a8cVar) {
    }

    private final void h(o00 o00Var) {
    }

    private final void h0(gl8 gl8Var) {
    }

    private final void h1(g84 g84Var) {
    }

    private final void h2(a8c a8cVar) {
    }

    private final void i0(boolean z) {
    }

    private final void i2(a8c a8cVar) {
    }

    private final void j(o00 o00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void j2(d8c d8cVar) {
    }

    private final void k(o00 o00Var) {
    }

    private final void k0(boolean z) {
    }

    private final void k2(d8c d8cVar) {
    }

    private final void l0(boolean z) {
    }

    private final void l2(d8c d8cVar) {
    }

    private final void m0(boolean z) {
    }

    private final void m1(lx6 lx6Var) {
    }

    private final void m2(d8c d8cVar) {
    }

    private final void n(o00 o00Var) {
    }

    private final void n0(boolean z) {
    }

    private final void n1(lx6 lx6Var) {
    }

    private final void n2(d8c d8cVar) {
    }

    private final void o0(boolean z) {
    }

    private final void o1(lx6 lx6Var) {
    }

    private final void o2(imc imcVar) {
    }

    private final void p0(boolean z) {
    }

    private final void p1(lx6 lx6Var) {
    }

    private final void p2(imc imcVar) {
    }

    private final void q0(boolean z) {
    }

    private final void q1(lx6 lx6Var) {
    }

    private final void q2(imc imcVar) {
    }

    private final void r0(boolean z) {
    }

    private final void r1(int i) {
    }

    private final void r2(imc imcVar) {
    }

    private final void s(o00 o00Var) {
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

    private final void v0(int i, dx6 dx6Var) {
    }

    private final void w0(int i, dx6 dx6Var) {
    }

    private final void x0(int i, dx6 dx6Var) {
    }

    private final void y0(int i, dx6 dx6Var) {
    }

    private final void z0(int i, dx6 dx6Var) {
    }

    private final void A1(int i, il8 il8Var, il8 il8Var2) {
    }

    private final void s1(int i, il8 il8Var, il8 il8Var2) {
    }

    private final void u1(int i, il8 il8Var, il8 il8Var2) {
    }

    private final void w1(int i, il8 il8Var, il8 il8Var2) {
    }

    private final void y1(int i, il8 il8Var, il8 il8Var2) {
    }
}
