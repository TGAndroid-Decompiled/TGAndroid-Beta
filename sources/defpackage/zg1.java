package defpackage;

import android.content.Context;
import android.view.View;
public final class zg1 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ah1 ah1Var = (ah1) view;
        CharSequence charSequence = cdcVar.m;
        CharSequence charSequence2 = cdcVar.n;
        ah1Var.setText(charSequence);
        ah1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new ah1(context, vsbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
