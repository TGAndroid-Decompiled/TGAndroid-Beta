package defpackage;

import android.content.Context;
import android.view.View;
public final class zb extends u6f {
    static {
        u6f.h(new u6f());
    }

    public static v6f i(int i, int i2, CharSequence charSequence, String str) {
        v6f M = v6f.M(zb.class);
        M.d = i;
        M.A = i2;
        M.k = 2131231111;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((ac) view).a(v6fVar.A, v6fVar.k, v6fVar.m, v6fVar.n);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new ac(context, uleVar);
    }
}
