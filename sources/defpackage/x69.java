package defpackage;

import android.content.Context;
public final class x69 extends ul4 {
    public final c79 V;

    public x69(c79 c79Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.V = c79Var;
    }

    @Override
    public final int getAdditionalHeight() {
        w57 w57Var;
        c79 c79Var = this.V;
        if (!c79Var.I.isEmpty() && (w57Var = c79Var.K) != null) {
            return hl.M(8.0f) + w57Var.getMeasuredHeight();
        }
        return 0;
    }
}
