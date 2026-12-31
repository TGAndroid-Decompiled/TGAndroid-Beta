package defpackage;

import android.content.Context;
import android.view.View;
public final class yy2 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        s6a s6aVar = (s6a) view;
        s6aVar.w = (qjd) affVar.H;
        s6aVar.f();
        s6aVar.setDivider(z);
        s6aVar.c(affVar.e, false);
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.K(affVar2);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        s6a s6aVar = new s6a(context, wueVar);
        s6aVar.setBackground(null);
        return s6aVar;
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.L(affVar2);
    }
}
