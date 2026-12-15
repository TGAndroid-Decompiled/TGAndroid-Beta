package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class zqa extends pw1 {
    public final tsa f;

    public zqa(tsa tsaVar, Context context, ir5 ir5Var, Bundle bundle) {
        super(context, ir5Var, bundle);
        this.f = tsaVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
