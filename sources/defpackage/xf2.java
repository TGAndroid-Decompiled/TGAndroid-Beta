package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class xf2 implements glc {
    public final byte a;
    public final ng2 b;

    public xf2(ng2 ng2Var, byte b) {
        this.a = b;
        this.b = ng2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ng2 ng2Var = this.b;
        switch (b) {
            case 0:
                ng2Var.U1 = (TL_stories.TL_premium_boostsStatus) obj;
                ng2Var.T1 = true;
                ng2Var.P0(true);
                ng2Var.S1 = false;
                return;
            default:
                hi1 hi1Var = (hi1) obj;
                if (ng2Var.getContext() != null) {
                    kw1 kw1Var = ng2Var.q1;
                    fa6 fa6Var = new fa6(22, ng2Var.a, ng2Var.H0, ng2Var.getContext(), kw1Var);
                    fa6Var.m1(hi1Var);
                    fa6Var.l1(ng2Var.U1, true);
                    fa6Var.n1(ng2Var.q1.a());
                    fa6Var.H2 = new wf2(ng2Var, (byte) 2);
                    fa6Var.show();
                    return;
                }
                return;
        }
    }
}
