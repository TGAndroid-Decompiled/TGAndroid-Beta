package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xb4 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        yb4 yb4Var = (yb4) view;
        yb4Var.a((TLRPC.StickerSetCovered) zhcVar.H, z, zhcVar.u, false);
        yb4Var.f.a(zhcVar.u, false);
        yb4Var.setAddOnClickListener(zhcVar.E);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new yb4(context, rxbVar);
    }
}
