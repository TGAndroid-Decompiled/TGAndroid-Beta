package defpackage;

import android.content.Context;
public final class yh1 extends tl5 {
    public final dd6 r;

    public yh1(Context context, rxb rxbVar) {
        super(context, rxbVar);
        int i;
        dd6 dd6Var = new dd6(context, rxbVar);
        this.r = dd6Var;
        dd6Var.setTextSize(1, 14.0f);
        xyb.X(dd6Var, vxb.t6, rxbVar);
        xyb.G(dd6Var, vxb.F6, rxbVar);
        dd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        if (fi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(dd6Var, x2f.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
