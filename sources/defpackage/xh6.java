package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xh6 implements fe {
    public final byte a;
    public final di6 b;

    public xh6(di6 di6Var, byte b) {
        this.a = b;
        this.b = di6Var;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        di6 di6Var = this.b;
        switch (b) {
            case 0:
                di6Var.c(true);
                di6Var.Q.J1(0, true, null, true);
                di6Var.n();
                return;
            case 1:
                di6Var.Q.s0.popup = false;
                di6Var.h(null);
                return;
            case 2:
                rj6 rj6Var = di6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj6Var.getParentActivity());
                String M0 = nd6.M0(2131743819, "TermsOfService");
                ie ieVar2 = alertDialog$Builder.a;
                ieVar2.S = M0;
                ieVar2.U = nd6.M0(2131743600, "TosDecline");
                alertDialog$Builder.j(nd6.M0(2131745016, "SignUp"), new xh6(di6Var, (byte) 3));
                alertDialog$Builder.g(nd6.M0(2131751537, "Decline"), new xh6(di6Var, (byte) 4));
                rj6Var.showDialog(ieVar2);
                return;
            case 3:
                di6Var.Q.s0.popup = false;
                di6Var.h(null);
                return;
            default:
                di6Var.c(true);
                di6Var.Q.J1(0, true, null, true);
                return;
        }
    }
}
