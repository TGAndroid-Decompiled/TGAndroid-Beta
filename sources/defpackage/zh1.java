package defpackage;

import android.content.Context;
public final class zh1 extends zl5 {
    public final kd6 r;

    public zh1(Context context, wie wieVar) {
        super(context, wieVar);
        int i;
        kd6 kd6Var = new kd6(context, wieVar);
        this.r = kd6Var;
        kd6Var.setTextSize(1, 14.0f);
        cke.X(kd6Var, aje.t6, wieVar);
        cke.G(kd6Var, aje.F6, wieVar);
        kd6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(kd6Var, nqh.d(-2, -2.0f, i | 48, 10.0f, 14.0f, 10.0f, 0.0f));
    }
}
