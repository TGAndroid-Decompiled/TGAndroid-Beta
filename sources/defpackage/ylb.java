package defpackage;

import android.content.Context;
public final class ylb extends bp5 {
    public final gmb a;

    public ylb(gmb gmbVar, Context context) {
        super(context);
        this.a = gmbVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
