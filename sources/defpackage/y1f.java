package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class y1f extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        z1f z1fVar = (z1f) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) lceVar.H;
        z1fVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                z1fVar.b.q(oz5.p(r4f.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            z1fVar.c.setText(tonconnectsession.manifest.name);
            z1fVar.d.setText(an.L0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new z1f(context, krdVar);
    }
}
