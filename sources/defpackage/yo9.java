package defpackage;

import android.content.Context;
import android.view.View;
public final class yo9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        zo9 zo9Var = (zo9) view;
        nm0 nm0Var = (nm0) v6fVar.H;
        zo9Var.a = nm0Var;
        zo9Var.I = (xo9) v6fVar.I;
        zo9Var.c(nm0Var);
        zo9Var.i();
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        zo9 zo9Var = new zo9(i, uleVar, context);
        zo9Var.setBackground(new nq9(yle.u0(yle.X5, uleVar)));
        return zo9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
