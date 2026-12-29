package defpackage;

import android.content.Context;
import android.view.View;
public final class zv9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((bw9) view).d((nm0) v6fVar.H, (yv9) v6fVar.I, v6fVar.s);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        bw9 bw9Var = new bw9(context, uleVar);
        bw9Var.setBackground(new nq9(yle.u0(yle.X5, uleVar)));
        return bw9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
