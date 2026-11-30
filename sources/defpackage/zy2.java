package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class zy2 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        g5a g5aVar = (g5a) view;
        g5aVar.w = (TLRPC.TL_help_country) tacVar.H;
        g5aVar.f();
        g5aVar.setDivider(z);
        g5aVar.c(tacVar.e, false);
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        return tacVar.I(tacVar2);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        g5a g5aVar = new g5a(context, kqbVar);
        g5aVar.setBackground(null);
        return g5aVar;
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.J(tacVar2);
    }
}
