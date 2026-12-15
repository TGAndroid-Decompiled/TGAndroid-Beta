package defpackage;

import android.content.Context;
public final class yh1 extends vl5 {
    public final fd6 r;

    public yh1(Context context, yxb yxbVar) {
        super(context, yxbVar);
        int i;
        fd6 fd6Var = new fd6(context, yxbVar);
        this.r = fd6Var;
        fd6Var.setTextSize(1, 14.0f);
        ezb.X(fd6Var, cyb.t6, yxbVar);
        ezb.G(fd6Var, cyb.F6, yxbVar);
        fd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        if (hi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(fd6Var, h3f.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
