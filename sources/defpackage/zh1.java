package defpackage;

import android.content.Context;
import android.view.View;
public final class zh1 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ai1 ai1Var = (ai1) view;
        CharSequence charSequence = v6fVar.m;
        CharSequence charSequence2 = v6fVar.n;
        ai1Var.setText(charSequence);
        ai1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new ai1(context, uleVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
