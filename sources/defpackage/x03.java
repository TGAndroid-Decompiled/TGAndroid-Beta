package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class x03 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        taa taaVar = (taa) view;
        taaVar.w = (TLRPC.TL_help_country) sgcVar.H;
        taaVar.f();
        taaVar.setDivider(z);
        taaVar.c(sgcVar.e, false);
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.J(sgcVar2);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        taa taaVar = new taa(context, iwbVar);
        taaVar.setBackground(null);
        return taaVar;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.K(sgcVar2);
    }
}
