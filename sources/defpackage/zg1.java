package defpackage;

import android.content.Context;
import android.view.View;
public final class zg1 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ah1 ah1Var = (ah1) view;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        ah1Var.setText(charSequence);
        ah1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new ah1(context, ysbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
