package defpackage;

import android.content.Context;
public final class wvb extends wu5 {
    public final ewb a;

    public wvb(ewb ewbVar, Context context) {
        super(context);
        this.a = ewbVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        s50 s50Var = this.a.J0;
        if (s50Var != null) {
            s50Var.m();
        }
    }
}
