package defpackage;

import android.content.Context;
public final class yhb extends om5 {
    public final gib a;

    public yhb(gib gibVar, Context context) {
        super(context);
        this.a = gibVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        z30 z30Var = this.a.G0;
        if (z30Var != null) {
            z30Var.m();
        }
    }
}
