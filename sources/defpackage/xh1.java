package defpackage;

import android.content.Context;
import android.view.View;
public final class xh1 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        yh1 yh1Var = (yh1) view;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        yh1Var.setText(charSequence);
        yh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new yh1(context, aybVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
