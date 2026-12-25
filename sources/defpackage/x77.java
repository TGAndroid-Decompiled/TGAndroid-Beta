package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class x77 extends fm3 {
    public boolean E0 = false;
    public er F0;
    public y87 G0;

    public x77() {
        this.u0 = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    @Override
    public final void I() {
        super.I();
        er erVar = this.F0;
        if (erVar != null && !this.E0) {
            ((w77) erVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.E0) {
            r87 r87Var = new r87(n());
            this.F0 = r87Var;
            r87Var.i(this.G0);
        } else {
            this.F0 = new w77(n());
        }
        return this.F0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
        er erVar = this.F0;
        if (erVar != null) {
            if (this.E0) {
                ((r87) erVar).j();
            } else {
                ((w77) erVar).s();
            }
        }
    }
}
