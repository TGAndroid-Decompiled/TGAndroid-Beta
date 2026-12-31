package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zj6 implements te {
    public final byte a;
    public final gk6 b;

    public zj6(gk6 gk6Var, byte b) {
        this.a = b;
        this.b = gk6Var;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        gk6 gk6Var = this.b;
        switch (b) {
            case 0:
                gk6Var.c(true);
                gk6Var.U.a2(0, true, null, true);
                gk6Var.n();
                return;
            case 1:
                gk6Var.U.y0.popup = false;
                gk6Var.h(null);
                return;
            case 2:
                tl6 tl6Var = gk6Var.U;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                String M0 = rf6.M0(2131743611, "TermsOfService");
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.V = M0;
                bfVar2.X = rf6.M0(2131743390, "TosDecline");
                alertDialog$Builder.j(rf6.M0(2131744843, "SignUp"), new zj6(gk6Var, (byte) 3));
                alertDialog$Builder.g(rf6.M0(2131751527, "Decline"), new zj6(gk6Var, (byte) 4));
                tl6Var.showDialog(bfVar2);
                return;
            case 3:
                gk6Var.U.y0.popup = false;
                gk6Var.h(null);
                return;
            default:
                gk6Var.c(true);
                gk6Var.U.a2(0, true, null, true);
                return;
        }
    }
}
