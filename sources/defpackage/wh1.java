package defpackage;

import android.content.Context;
import android.view.View;
public final class wh1 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        xh1 xh1Var = (xh1) view;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        xh1Var.setText(charSequence);
        xh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new xh1(context, iwbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
