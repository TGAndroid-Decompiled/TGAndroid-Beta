package defpackage;

import android.content.Context;
public final class w5a extends u7b {
    public final z4a H3;

    public w5a(z4a z4aVar, Context context, int i, atb atbVar) {
        super(i, atbVar, context);
        this.H3 = z4aVar;
    }

    @Override
    public final boolean H1() {
        if (!mb6.e(16388) && this.H3.G.a0 != 4) {
            return false;
        }
        return true;
    }

    @Override
    public final void N1(int i) {
        super.N1(i);
        this.H3.d(false);
    }
}
