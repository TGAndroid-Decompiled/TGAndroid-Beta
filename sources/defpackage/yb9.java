package defpackage;

import android.content.Context;
public final class yb9 extends kp4 {
    public final dc9 b0;

    public yb9(dc9 dc9Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.b0 = dc9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        t97 t97Var;
        dc9 dc9Var = this.b0;
        if (!dc9Var.L.isEmpty() && (t97Var = dc9Var.N) != null) {
            return nm.M(8.0f) + t97Var.getMeasuredHeight();
        }
        return 0;
    }
}
