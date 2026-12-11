package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class wf2 implements xkc {
    public final byte a;
    public final mg2 b;

    public wf2(mg2 mg2Var, byte b) {
        this.a = b;
        this.b = mg2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mg2 mg2Var = this.b;
        switch (b) {
            case 0:
                mg2Var.U1 = (TL_stories.TL_premium_boostsStatus) obj;
                mg2Var.T1 = true;
                mg2Var.P0(true);
                mg2Var.S1 = false;
                return;
            default:
                fi1 fi1Var = (fi1) obj;
                if (mg2Var.getContext() != null) {
                    hw1 hw1Var = mg2Var.q1;
                    da6 da6Var = new da6(22, mg2Var.a, mg2Var.H0, mg2Var.getContext(), hw1Var);
                    da6Var.m1(fi1Var);
                    da6Var.l1(mg2Var.U1, true);
                    da6Var.n1(mg2Var.q1.a());
                    da6Var.H2 = new vf2(mg2Var, (byte) 2);
                    da6Var.show();
                    return;
                }
                return;
        }
    }
}
