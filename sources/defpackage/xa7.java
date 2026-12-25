package defpackage;

import android.os.Bundle;
public final class xa7 implements kb7 {
    public final byte a;
    public final lb7 b;

    public xa7(lb7 lb7Var, nj9 nj9Var) {
        this.a = (byte) 1;
        this.b = lb7Var;
    }

    @Override
    public final void a(s97 s97Var) {
        byte b = this.a;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                lb7Var.j.m(s97Var);
                return;
            case 1:
                ta7 ta7Var = lb7Var.j;
                ta7Var.t();
                if (ta7Var.t.S0() != null) {
                    h5g h5gVar = ta7Var.e;
                    ta7Var.q(s97Var);
                    h5gVar.getClass();
                    vaf.c(new csa(-6));
                    return;
                }
                return;
            case 2:
                ta7 ta7Var2 = lb7Var.j;
                ta7Var2.t();
                ta7Var2.t.S();
                return;
            case 3:
                ta7 ta7Var3 = lb7Var.j;
                ta7Var3.t();
                ta7Var3.t.C();
                return;
            case 4:
                ta7 ta7Var4 = lb7Var.j;
                ta7Var4.t();
                ta7Var4.t.L0();
                return;
            case 5:
                ta7 ta7Var5 = lb7Var.j;
                ta7Var5.t();
                ta7Var5.t.K0();
                return;
            case 6:
                ta7 ta7Var6 = lb7Var.j;
                ta7Var6.getClass();
                m06 c = vaf.c(Boolean.TRUE);
                pa7 pa7Var = new pa7(ta7Var6, s97Var, true);
                c.b(new d25(c, pa7Var, (byte) 0), new bj2(ta7Var6, (byte) 2));
                return;
            case 7:
                ta7 ta7Var7 = lb7Var.j;
                ta7Var7.t();
                ta7Var7.t.d();
                return;
            case 8:
                ta7 ta7Var8 = lb7Var.j;
                ta7Var8.t();
                ta7Var8.t.stop();
                return;
            case 9:
                ta7 ta7Var9 = lb7Var.j;
                ta7Var9.t();
                pw8 pw8Var = ta7Var9.t;
                if (swc.i0(pw8Var, ta7Var9.p)) {
                    swc.N(pw8Var);
                    return;
                } else if (pw8Var != null && pw8Var.m0(1)) {
                    pw8Var.a();
                    return;
                } else {
                    return;
                }
            case 10:
                ta7 ta7Var10 = lb7Var.j;
                ta7Var10.t();
                ta7Var10.t.J0();
                return;
            case 11:
                ta7 ta7Var11 = lb7Var.j;
                ta7Var11.t();
                ta7Var11.t.d0();
                return;
            default:
                ta7 ta7Var12 = lb7Var.j;
                ta7Var12.t();
                pw8 pw8Var2 = ta7Var12.t;
                String str = swc.a;
                if (pw8Var2 != null && pw8Var2.m0(1)) {
                    pw8Var2.a();
                    return;
                }
                return;
        }
    }

    public xa7(lb7 lb7Var, byte b) {
        this.a = b;
        this.b = lb7Var;
    }

    public xa7(lb7 lb7Var, dra draVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = lb7Var;
    }
}
