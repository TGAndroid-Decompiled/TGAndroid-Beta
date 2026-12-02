package defpackage;

import android.content.Context;
public final class zhb extends pm5 {
    public final hib a;

    public zhb(hib hibVar, Context context) {
        super(context);
        this.a = hibVar;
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
