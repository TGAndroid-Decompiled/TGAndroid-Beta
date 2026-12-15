package defpackage;

import android.content.Context;
import android.view.View;
public final class xh1 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        yh1 yh1Var = (yh1) view;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        yh1Var.setText(charSequence);
        yh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new yh1(context, rxbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
