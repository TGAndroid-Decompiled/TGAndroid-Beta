package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class x3d extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        y3d y3dVar = (y3d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) sgcVar.H;
        y3dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                y3dVar.b.q(ws5.p(q6d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            y3dVar.c.setText(tonconnectsession.manifest.name);
            y3dVar.d.setText(bm.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new y3d(context, iwbVar);
    }
}
