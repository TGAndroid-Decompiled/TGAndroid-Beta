package defpackage;

import android.content.Context;
public final class zhb extends qm5 {
    public final hib a;

    public zhb(hib hibVar, Context context) {
        super(context);
        this.a = hibVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        a40 a40Var = this.a.G0;
        if (a40Var != null) {
            a40Var.m();
        }
    }
}
