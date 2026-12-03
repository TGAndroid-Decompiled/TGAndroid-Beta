package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class yy6 extends rh3 {
    public boolean B0 = false;
    public pp C0;
    public zz6 D0;

    public yy6() {
        this.r0 = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        pp ppVar = this.C0;
        if (ppVar != null && !this.B0) {
            ((xy6) ppVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            sz6 sz6Var = new sz6(n());
            this.C0 = sz6Var;
            sz6Var.i(this.D0);
        } else {
            this.C0 = new xy6(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        pp ppVar = this.C0;
        if (ppVar != null) {
            if (this.B0) {
                ((sz6) ppVar).j();
            } else {
                ((xy6) ppVar).s();
            }
        }
    }
}
