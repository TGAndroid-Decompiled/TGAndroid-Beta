package defpackage;

import android.content.Context;
import android.view.View;
public final class zb extends c3f {
    static {
        c3f.h(new c3f());
    }

    public static d3f i(int i, int i2, CharSequence charSequence, String str) {
        d3f M = d3f.M(zb.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231111;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ((ac) view).a(d3fVar.A, d3fVar.k, d3fVar.m, d3fVar.n);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new ac(context, wieVar);
    }
}
