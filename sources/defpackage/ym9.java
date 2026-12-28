package defpackage;

import android.content.Context;
import android.view.View;
public final class ym9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((zm9) view).i((nm0) d3fVar.H, (gq9) d3fVar.I);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        zm9 zm9Var = new zm9(i, wieVar, context);
        zm9Var.setBackground(new uo9(aje.u0(aje.X5, wieVar)));
        return zm9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
