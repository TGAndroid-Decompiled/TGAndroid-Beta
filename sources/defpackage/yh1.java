package defpackage;

import android.content.Context;
public final class yh1 extends wl5 {
    public final gd6 r;

    public yh1(Context context, ayb aybVar) {
        super(context, aybVar);
        int i;
        gd6 gd6Var = new gd6(context, aybVar);
        this.r = gd6Var;
        gd6Var.setTextSize(1, 14.0f);
        gzb.X(gd6Var, eyb.t6, aybVar);
        gzb.G(gd6Var, eyb.F6, aybVar);
        gd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        if (ii6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(gd6Var, j3f.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
