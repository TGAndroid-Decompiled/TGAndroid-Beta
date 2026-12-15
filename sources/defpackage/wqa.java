package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class wqa extends pw1 {
    public final qsa f;

    public wqa(qsa qsaVar, Context context, fr5 fr5Var, Bundle bundle) {
        super(context, fr5Var, bundle);
        this.f = qsaVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
