package defpackage;

import android.content.Context;
public final class xh1 extends zk5 {
    public final ic6 r;

    public xh1(Context context, iwb iwbVar) {
        super(context, iwbVar);
        int i;
        ic6 ic6Var = new ic6(context, iwbVar);
        this.r = ic6Var;
        ic6Var.setTextSize(1, 14.0f);
        lxb.X(ic6Var, nwb.z6, iwbVar);
        lxb.G(ic6Var, nwb.L6, iwbVar);
        ic6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        if (kh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(ic6Var, k1f.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
