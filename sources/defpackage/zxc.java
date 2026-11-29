package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class zxc extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ayc aycVar = (ayc) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) ebcVar.H;
        aycVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                aycVar.b.q(ep5.p(r0d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            aycVar.c.setText(tonconnectsession.manifest.name);
            aycVar.d.setText(hm.J0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ayc(context, wqbVar);
    }
}
