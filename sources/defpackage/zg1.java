package defpackage;

import android.content.Context;
import android.view.View;
public final class zg1 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ah1 ah1Var = (ah1) view;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        ah1Var.setText(charSequence);
        ah1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new ah1(context, atbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
