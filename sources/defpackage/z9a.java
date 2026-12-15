package defpackage;

import android.content.Context;
public final class z9a extends qcb {
    public final c9a I3;

    public z9a(c9a c9aVar, Context context, int i, yxb yxbVar) {
        super(i, yxbVar, context);
        this.I3 = c9aVar;
    }

    @Override
    public final boolean I1() {
        if (!ye6.e(16388) && this.I3.G.a0 != 4) {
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
