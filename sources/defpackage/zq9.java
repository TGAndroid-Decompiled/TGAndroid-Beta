package defpackage;

import android.content.Context;
import android.view.View;
public final class zq9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((ar9) view).g((vl0) sgcVar.H, (yq9) sgcVar.I);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new ar9(i, iwbVar, context);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
