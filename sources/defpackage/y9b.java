package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y9b implements m7, nj7 {
    public final nab a;

    public y9b(nab nabVar) {
        this.a = nabVar;
    }

    @Override
    public final void a(String str) {
        nab nabVar = this.a;
        new ys5(nabVar.getContext(), nabVar.e2, null, nabVar.H0).show();
    }

    @Override
    public final void k(int i) {
        String str;
        nab nabVar = this.a;
        e eVar = nabVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = nabVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + zg7.s1(nabVar.a).N2 + "/addemoji/" + nabVar.I1.set.short_name;
            } else {
                str = "https://" + zg7.s1(nabVar.a).N2 + "/addstickers/" + nabVar.I1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = nabVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = nabVar.getContext();
                }
                bab babVar = new bab(nabVar, context, str2, str2, nabVar.H0);
                if (eVar != null) {
                    eVar.showDialog(babVar);
                    if (eVar instanceof bw1) {
                        boolean X7 = ((bw1) eVar).X7();
                        babVar.g0 = X7;
                        babVar.h = X7;
                        return;
                    }
                    return;
                }
                babVar.show();
            } else if (i == 2) {
                try {
                    ol.g(str2);
                    new b41((FrameLayout) nabVar.b, nabVar.H0).k(false).j();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            } else if (i == 3) {
                if (nabVar.H1) {
                    nabVar.A0();
                } else {
                    nabVar.C0();
                }
            } else if (i == 4) {
                sab.c(nabVar.I1.set, nabVar.H0, nabVar.getContext(), new aab(nabVar, (byte) 0));
            } else if (i == 5) {
                sab.b(nabVar.I1.set, nabVar.H0, nabVar.getContext(), new z9b(nabVar, (byte) 2));
            }
        }
    }
}
