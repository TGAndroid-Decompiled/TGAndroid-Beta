package defpackage;

import android.content.Context;
public final class yk9 extends it4 {
    public final dl9 b0;

    public yk9(dl9 dl9Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.b0 = dl9Var;
    }

    @Override
    public final int getAdditionalHeight() {
        rg7 rg7Var;
        dl9 dl9Var = this.b0;
        if (!dl9Var.L.isEmpty() && (rg7Var = dl9Var.N) != null) {
            return an.M(8.0f) + rg7Var.getMeasuredHeight();
        }
        return 0;
    }
}
