package defpackage;

import android.os.Bundle;
public final class zz6 implements m07 {
    public final byte a;
    public final n07 b;

    public zz6(n07 n07Var, h59 h59Var) {
        this.a = (byte) 1;
        this.b = n07Var;
    }

    @Override
    public final void a(uy6 uy6Var) {
        byte b = this.a;
        n07 n07Var = this.b;
        switch (b) {
            case 0:
                n07Var.j.m(uy6Var);
                return;
            case 1:
                vz6 vz6Var = n07Var.j;
                vz6Var.t();
                if (vz6Var.t.S0() != null) {
                    bnf bnfVar = vz6Var.e;
                    vz6Var.q(uy6Var);
                    bnfVar.getClass();
                    pqe.c(new zca(-6));
                    return;
                }
                return;
            case 2:
                vz6 vz6Var2 = n07Var.j;
                vz6Var2.t();
                vz6Var2.t.S();
                return;
            case 3:
                vz6 vz6Var3 = n07Var.j;
                vz6Var3.t();
                vz6Var3.t.C();
                return;
            case 4:
                vz6 vz6Var4 = n07Var.j;
                vz6Var4.t();
                vz6Var4.t.L0();
                return;
            case 5:
                vz6 vz6Var5 = n07Var.j;
                vz6Var5.t();
                vz6Var5.t.K0();
                return;
            case 6:
                vz6 vz6Var6 = n07Var.j;
                vz6Var6.getClass();
                yp5 c = pqe.c(Boolean.TRUE);
                rz6 rz6Var = new rz6(vz6Var6, uy6Var, true);
                c.b(new zt4(c, rz6Var, (byte) 0), new vf2(vz6Var6, (byte) 3));
                return;
            case 7:
                vz6 vz6Var7 = n07Var.j;
                vz6Var7.t();
                vz6Var7.t.a();
                return;
            case 8:
                vz6 vz6Var8 = n07Var.j;
                vz6Var8.t();
                vz6Var8.t.stop();
                return;
            case 9:
                vz6 vz6Var9 = n07Var.j;
                vz6Var9.t();
                zi8 zi8Var = vz6Var9.t;
                if (ifc.d0(zi8Var, vz6Var9.p)) {
                    ifc.L(zi8Var);
                    return;
                } else if (zi8Var != null && zi8Var.m0(1)) {
                    zi8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                vz6 vz6Var10 = n07Var.j;
                vz6Var10.t();
                vz6Var10.t.J0();
                return;
            case 11:
                vz6 vz6Var11 = n07Var.j;
                vz6Var11.t();
                vz6Var11.t.d0();
                return;
            default:
                vz6 vz6Var12 = n07Var.j;
                vz6Var12.t();
                zi8 zi8Var2 = vz6Var12.t;
                String str = ifc.a;
                if (zi8Var2 != null && zi8Var2.m0(1)) {
                    zi8Var2.b();
                    return;
                }
                return;
        }
    }

    public zz6(n07 n07Var, byte b) {
        this.a = b;
        this.b = n07Var;
    }

    public zz6(n07 n07Var, aca acaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = n07Var;
    }
}
