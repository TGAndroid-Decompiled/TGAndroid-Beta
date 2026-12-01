package defpackage;

import android.content.Context;
public final class x79 extends rm4 {
    public final c89 V;

    public x79(c89 c89Var, Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.V = c89Var;
    }

    @Override
    public final int getAdditionalHeight() {
        u67 u67Var;
        c89 c89Var = this.V;
        if (!c89Var.I.isEmpty() && (u67Var = c89Var.K) != null) {
            return gl.M(8.0f) + u67Var.getMeasuredHeight();
        }
        return 0;
    }
}
