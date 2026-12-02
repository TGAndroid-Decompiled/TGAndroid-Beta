package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class yj6 implements md {
    public final byte a;
    public final ek6 b;

    public yj6(ek6 ek6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ek6Var.c(true);
                ek6Var.Q.J1(0, true, null, true);
                ek6Var.n();
                return;
            case 1:
                ek6Var.Q.s0.popup = false;
                ek6Var.h(null);
                return;
            case 2:
                sl6 sl6Var = ek6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
                String M0 = pf6.M0(2131743837, "TermsOfService");
                pd pdVar2 = alertDialog$Builder.a;
                pdVar2.S = M0;
                pdVar2.U = pf6.M0(2131743618, "TosDecline");
                alertDialog$Builder.j(pf6.M0(2131745035, "SignUp"), new yj6(ek6Var, (byte) 3));
                alertDialog$Builder.g(pf6.M0(2131751561, "Decline"), new yj6(ek6Var, (byte) 4));
                sl6Var.showDialog(pdVar2);
                return;
            case 3:
                ek6Var.Q.s0.popup = false;
                ek6Var.h(null);
                return;
            default:
                ek6Var.c(true);
                ek6Var.Q.J1(0, true, null, true);
                return;
        }
    }
}
