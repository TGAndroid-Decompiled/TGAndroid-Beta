package defpackage;

import android.content.Context;
public final class yh1 extends yl5 {
    public final id6 r;

    public yh1(Context context, cyb cybVar) {
        super(context, cybVar);
        int i;
        id6 id6Var = new id6(context, cybVar);
        this.r = id6Var;
        id6Var.setTextSize(1, 14.0f);
        izb.X(id6Var, gyb.t6, cybVar);
        izb.G(id6Var, gyb.F6, cybVar);
        id6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(id6Var, l3f.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
