package defpackage;

import android.content.Context;
import android.view.View;
public final class xa4 extends u6f {
    static {
        u6f.h(new u6f());
    }

    public static v6f i(String str, CharSequence charSequence, int i) {
        v6f M = v6f.M(xa4.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((ya4) view).a(v6fVar.A, v6fVar.m, v6fVar.n);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new ya4(0, uleVar, context);
    }
}
