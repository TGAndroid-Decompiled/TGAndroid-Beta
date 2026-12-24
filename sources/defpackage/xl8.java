package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class xl8 implements kyc {
    public final byte a;
    public final jn8 b;

    public xl8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                jn8Var.getClass();
                jn8Var.o3 = ((Long) obj).longValue();
                dm8 dm8Var = jn8Var.F1;
                if (dm8Var != null) {
                    dm8Var.R(true);
                    jn8Var.F1.Q2();
                }
                jn8Var.b0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    lwb lwbVar = jn8Var.n0;
                    if (lwbVar != null) {
                        lwbVar.n1 = false;
                        lwbVar.U();
                        return;
                    }
                    return;
                }
                jn8Var.m3 = tL_premium_boostsStatus;
                pq7.v1(jn8Var.g2).H0().b(jn8Var.f1, tL_premium_boostsStatus, new je5(jn8Var, tL_premium_boostsStatus, (byte) 24));
                return;
        }
    }
}
