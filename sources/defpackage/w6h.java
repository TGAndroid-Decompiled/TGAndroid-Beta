package defpackage;

import android.content.Context;
public final class w6h extends m23 {
    public final xj7 b;

    public w6h(xj7 xj7Var) {
        super((byte) 4);
        this.b = xj7Var;
    }

    @Override
    public final Object a(Object obj) {
        epg w41Var;
        wp5 wp5Var = (wp5) obj;
        Context b = this.b.b();
        b55.b.getClass();
        if (u55.a(b) >= 204700000) {
            w41Var = new txf(b, wp5Var);
        } else {
            w41Var = new w41(b, wp5Var);
        }
        return new tph(wp5Var, w41Var, tii.c());
    }
}
