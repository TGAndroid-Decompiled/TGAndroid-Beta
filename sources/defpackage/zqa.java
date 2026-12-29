package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class zqa extends gw1 {
    public final nsa f;

    public zqa(nsa nsaVar, Context context, lr5 lr5Var, Bundle bundle) {
        super(context, lr5Var, bundle);
        this.f = nsaVar;
    }

    @Override
    public final void b(boolean z) {
        r7 r7Var = this.f.e0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
