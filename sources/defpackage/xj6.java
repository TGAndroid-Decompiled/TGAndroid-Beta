package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xj6 implements md {
    public final byte a;
    public final dk6 b;

    public xj6(dk6 dk6Var, byte b) {
        this.a = b;
        this.b = dk6Var;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        dk6 dk6Var = this.b;
        switch (b) {
            case 0:
                dk6Var.c(true);
                dk6Var.Q.J1(0, true, null, true);
                dk6Var.n();
                return;
            case 1:
                dk6Var.Q.s0.popup = false;
                dk6Var.h(null);
                return;
            case 2:
                rl6 rl6Var = dk6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl6Var.getParentActivity());
                String M0 = of6.M0(2131743837, "TermsOfService");
                pd pdVar2 = alertDialog$Builder.a;
                pdVar2.S = M0;
                pdVar2.U = of6.M0(2131743618, "TosDecline");
                alertDialog$Builder.j(of6.M0(2131745035, "SignUp"), new xj6(dk6Var, (byte) 3));
                alertDialog$Builder.g(of6.M0(2131751561, "Decline"), new xj6(dk6Var, (byte) 4));
                rl6Var.showDialog(pdVar2);
                return;
            case 3:
                dk6Var.Q.s0.popup = false;
                dk6Var.h(null);
                return;
            default:
                dk6Var.c(true);
                dk6Var.Q.J1(0, true, null, true);
                return;
        }
    }
}
