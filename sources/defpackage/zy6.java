package defpackage;

import android.app.Dialog;
import android.content.res.Configuration;
public class zy6 extends rh3 {
    public boolean B0 = false;
    public pp C0;
    public a07 D0;

    public zy6() {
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
            ((yy6) ppVar).i(false);
        }
    }

    @Override
    public final Dialog P() {
        if (this.B0) {
            tz6 tz6Var = new tz6(n());
            this.C0 = tz6Var;
            tz6Var.i(this.D0);
        } else {
            this.C0 = new yy6(n());
        }
        return this.C0;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        this.V = true;
        pp ppVar = this.C0;
        if (ppVar != null) {
            if (this.B0) {
                ((tz6) ppVar).j();
            } else {
                ((yy6) ppVar).s();
            }
        }
    }
}
