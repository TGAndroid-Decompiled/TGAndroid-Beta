package defpackage;

import android.content.Context;
import android.view.View;
public final class w84 extends zef {
    static {
        zef.h(new zef());
    }

    public static aff i(String str, CharSequence charSequence, int i) {
        aff M = aff.M(w84.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((x84) view).a(affVar.A, affVar.m, affVar.n);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new x84(0, wueVar, context);
    }
}
