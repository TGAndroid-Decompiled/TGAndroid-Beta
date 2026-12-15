package defpackage;

import android.content.Context;
import android.view.View;
public final class xh1 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        yh1 yh1Var = (yh1) view;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        yh1Var.setText(charSequence);
        yh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new yh1(context, yxbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
