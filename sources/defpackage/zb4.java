package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class zb4 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ac4 ac4Var = (ac4) view;
        ac4Var.a((TLRPC.StickerSetCovered) gicVar.H, z, gicVar.u, false);
        ac4Var.f.a(gicVar.u, false);
        ac4Var.setAddOnClickListener(gicVar.E);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new ac4(context, yxbVar);
    }
}
