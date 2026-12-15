package defpackage;

import android.content.Context;
public final class w9a extends ncb {
    public final z8a I3;

    public w9a(z8a z8aVar, Context context, int i, rxb rxbVar) {
        super(i, rxbVar, context);
        this.I3 = z8aVar;
    }

    @Override
    public final boolean I1() {
        if (!we6.e(16388) && this.I3.G.a0 != 4) {
            return false;
        }
        return true;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
