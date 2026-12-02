package defpackage;

import android.os.Bundle;
public final class z17 implements m27 {
    public final byte a;
    public final n27 b;

    public z17(n27 n27Var, c89 c89Var) {
        this.a = (byte) 1;
        this.b = n27Var;
    }

    @Override
    public final void a(u07 u07Var) {
        byte b = this.a;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                n27Var.j.m(u07Var);
                return;
            case 1:
                v17 v17Var = n27Var.j;
                v17Var.t();
                if (v17Var.t.S0() != null) {
                    kqf kqfVar = v17Var.e;
                    v17Var.q(u07Var);
                    kqfVar.getClass();
                    eue.c(new tfa(-6));
                    return;
                }
                return;
            case 2:
                v17 v17Var2 = n27Var.j;
                v17Var2.t();
                v17Var2.t.S();
                return;
            case 3:
                v17 v17Var3 = n27Var.j;
                v17Var3.t();
                v17Var3.t.C();
                return;
            case 4:
                v17 v17Var4 = n27Var.j;
                v17Var4.t();
                v17Var4.t.L0();
                return;
            case 5:
                v17 v17Var5 = n27Var.j;
                v17Var5.t();
                v17Var5.t.K0();
                return;
            case 6:
                v17 v17Var6 = n27Var.j;
                v17Var6.getClass();
                xr5 c = eue.c(Boolean.TRUE);
                r17 r17Var = new r17(v17Var6, u07Var, true);
                c.b(new pv4(c, r17Var, (byte) 0), new fg2(v17Var6, (byte) 3));
                return;
            case 7:
                v17 v17Var7 = n27Var.j;
                v17Var7.t();
                v17Var7.t.a();
                return;
            case 8:
                v17 v17Var8 = n27Var.j;
                v17Var8.t();
                v17Var8.t.stop();
                return;
            case 9:
                v17 v17Var9 = n27Var.j;
                v17Var9.t();
                ul8 ul8Var = v17Var9.t;
                if (hic.d0(ul8Var, v17Var9.p)) {
                    hic.L(ul8Var);
                    return;
                } else if (ul8Var != null && ul8Var.m0(1)) {
                    ul8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                v17 v17Var10 = n27Var.j;
                v17Var10.t();
                v17Var10.t.J0();
                return;
            case 11:
                v17 v17Var11 = n27Var.j;
                v17Var11.t();
                v17Var11.t.d0();
                return;
            default:
                v17 v17Var12 = n27Var.j;
                v17Var12.t();
                ul8 ul8Var2 = v17Var12.t;
                String str = hic.a;
                if (ul8Var2 != null && ul8Var2.m0(1)) {
                    ul8Var2.b();
                    return;
                }
                return;
        }
    }

    public z17(n27 n27Var, byte b) {
        this.a = b;
        this.b = n27Var;
    }

    public z17(n27 n27Var, uea ueaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = n27Var;
    }
}
