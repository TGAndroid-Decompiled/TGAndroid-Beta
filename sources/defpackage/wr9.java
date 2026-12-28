package defpackage;

import android.content.Context;
import android.view.View;
public final class wr9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        xr9 xr9Var = (xr9) view;
        xr9Var.set((ylc) d3fVar.H);
        xr9Var.setTranslationLoading(d3fVar.e);
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.d == d3fVar2.d && d3fVar.H == d3fVar2.H && d3fVar.e == d3fVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        xr9 xr9Var = new xr9(i, wieVar, context);
        xr9Var.setPadding(nm.M(20.0f), 0, nm.M(20.0f), nm.M(16.0f));
        return xr9Var;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.d == d3fVar2.d) {
            return true;
        }
        return false;
    }
}
