package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class woa extends ow1 {
    public final oqa f;

    public woa(oqa oqaVar, Context context, fp5 fp5Var, Bundle bundle) {
        super(context, fp5Var, bundle);
        this.f = oqaVar;
    }

    @Override
    public final void b(boolean z) {
        t7 t7Var = this.f.q0;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
    }
}
