package defpackage;

import android.os.Bundle;
public final class y17 implements l27 {
    public final byte a;
    public final m27 b;

    public y17(m27 m27Var, b89 b89Var) {
        this.a = (byte) 1;
        this.b = m27Var;
    }

    @Override
    public final void a(t07 t07Var) {
        byte b = this.a;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                m27Var.j.m(t07Var);
                return;
            case 1:
                u17 u17Var = m27Var.j;
                u17Var.t();
                if (u17Var.t.S0() != null) {
                    jqf jqfVar = u17Var.e;
                    u17Var.q(t07Var);
                    jqfVar.getClass();
                    due.c(new sfa(-6));
                    return;
                }
                return;
            case 2:
                u17 u17Var2 = m27Var.j;
                u17Var2.t();
                u17Var2.t.S();
                return;
            case 3:
                u17 u17Var3 = m27Var.j;
                u17Var3.t();
                u17Var3.t.C();
                return;
            case 4:
                u17 u17Var4 = m27Var.j;
                u17Var4.t();
                u17Var4.t.L0();
                return;
            case 5:
                u17 u17Var5 = m27Var.j;
                u17Var5.t();
                u17Var5.t.K0();
                return;
            case 6:
                u17 u17Var6 = m27Var.j;
                u17Var6.getClass();
                wr5 c = due.c(Boolean.TRUE);
                q17 q17Var = new q17(u17Var6, t07Var, true);
                c.b(new ov4(c, q17Var, (byte) 0), new fg2(u17Var6, (byte) 3));
                return;
            case 7:
                u17 u17Var7 = m27Var.j;
                u17Var7.t();
                u17Var7.t.a();
                return;
            case 8:
                u17 u17Var8 = m27Var.j;
                u17Var8.t();
                u17Var8.t.stop();
                return;
            case 9:
                u17 u17Var9 = m27Var.j;
                u17Var9.t();
                tl8 tl8Var = u17Var9.t;
                if (gic.d0(tl8Var, u17Var9.p)) {
                    gic.L(tl8Var);
                    return;
                } else if (tl8Var != null && tl8Var.m0(1)) {
                    tl8Var.b();
                    return;
                } else {
                    return;
                }
            case 10:
                u17 u17Var10 = m27Var.j;
                u17Var10.t();
                u17Var10.t.J0();
                return;
            case 11:
                u17 u17Var11 = m27Var.j;
                u17Var11.t();
                u17Var11.t.d0();
                return;
            default:
                u17 u17Var12 = m27Var.j;
                u17Var12.t();
                tl8 tl8Var2 = u17Var12.t;
                String str = gic.a;
                if (tl8Var2 != null && tl8Var2.m0(1)) {
                    tl8Var2.b();
                    return;
                }
                return;
        }
    }

    public y17(m27 m27Var, byte b) {
        this.a = b;
        this.b = m27Var;
    }

    public y17(m27 m27Var, tea teaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = m27Var;
    }
}
