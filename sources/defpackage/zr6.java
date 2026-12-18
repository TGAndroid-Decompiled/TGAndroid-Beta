package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zr6 implements wd {
    public final byte a;
    public final fs6 b;

    public zr6(fs6 fs6Var, byte b) {
        this.a = b;
        this.b = fs6Var;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        fs6 fs6Var = this.b;
        switch (b) {
            case 0:
                fs6Var.c(true);
                fs6Var.T.S1(0, true, null, true);
                fs6Var.n();
                return;
            case 1:
                fs6Var.T.x0.popup = false;
                fs6Var.h(null);
                return;
            case 2:
                ut6 ut6Var = fs6Var.T;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
                String M0 = on6.M0(2131743718, "TermsOfService");
                ee eeVar2 = alertDialog$Builder.a;
                eeVar2.V = M0;
                eeVar2.X = on6.M0(2131743499, "TosDecline");
                alertDialog$Builder.j(on6.M0(2131744918, "SignUp"), new zr6(fs6Var, (byte) 3));
                alertDialog$Builder.g(on6.M0(2131751563, "Decline"), new zr6(fs6Var, (byte) 4));
                ut6Var.showDialog(eeVar2);
                return;
            case 3:
                fs6Var.T.x0.popup = false;
                fs6Var.h(null);
                return;
            default:
                fs6Var.c(true);
                fs6Var.T.S1(0, true, null, true);
                return;
        }
    }
}
