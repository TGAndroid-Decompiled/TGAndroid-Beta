package defpackage;

import android.content.Context;
import android.view.View;
public final class w22 extends dbc {
    static {
        dbc.h(new dbc());
    }

    public static ebc i(CharSequence charSequence, String str) {
        ebc K = ebc.K(w22.class);
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        x22 x22Var = (x22) view;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        x22Var.b.setText(charSequence);
        x22Var.c.setText(charSequence2);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new x22(context, wqbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
