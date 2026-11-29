package defpackage;

import android.content.Context;
public final class z59 extends xl4 {
    public final e69 V;

    public z59(e69 e69Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.V = e69Var;
    }

    @Override
    public final int getAdditionalHeight() {
        o57 o57Var;
        e69 e69Var = this.V;
        if (!e69Var.I.isEmpty() && (o57Var = e69Var.K) != null) {
            return hm.L(8.0f) + o57Var.getMeasuredHeight();
        }
        return 0;
    }
}
