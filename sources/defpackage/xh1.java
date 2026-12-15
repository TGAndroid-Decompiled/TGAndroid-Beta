package defpackage;

import android.content.Context;
import android.view.View;
public final class xh1 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        yh1 yh1Var = (yh1) view;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        yh1Var.setText(charSequence);
        yh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new yh1(context, cybVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
