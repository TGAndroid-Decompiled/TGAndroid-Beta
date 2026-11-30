package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class z68 implements gfc {
    public final byte a;
    public final m88 b;

    public z68(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                m88Var.getClass();
                m88Var.u3 = ((Long) obj).longValue();
                f78 f78Var = m88Var.L1;
                if (f78Var != null) {
                    f78Var.P(true);
                    m88Var.L1.K2();
                }
                m88Var.h0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    cfb cfbVar = m88Var.t0;
                    if (cfbVar != null) {
                        cfbVar.k1 = false;
                        cfbVar.U();
                        return;
                    }
                    return;
                }
                m88Var.s3 = tL_premium_boostsStatus;
                ce7.s1(m88Var.m2).G0().b(m88Var.l1, tL_premium_boostsStatus, new s45(m88Var, tL_premium_boostsStatus, (byte) 18));
                return;
        }
    }
}
