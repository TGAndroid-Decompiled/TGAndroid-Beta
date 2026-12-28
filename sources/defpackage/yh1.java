package defpackage;

import android.content.Context;
import android.view.View;
public final class yh1 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        zh1 zh1Var = (zh1) view;
        CharSequence charSequence = d3fVar.m;
        CharSequence charSequence2 = d3fVar.n;
        zh1Var.setText(charSequence);
        zh1Var.r.setText(charSequence2);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new zh1(context, wieVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
