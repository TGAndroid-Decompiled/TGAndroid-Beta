package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xb4 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        yb4 yb4Var = (yb4) view;
        yb4Var.a((TLRPC.StickerSetCovered) ykcVar.H, z, ykcVar.u, false);
        yb4Var.f.a(ykcVar.u, false);
        yb4Var.setAddOnClickListener(ykcVar.E);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new yb4(context, k0cVar);
    }
}
