package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wlb implements o7, qr7 {
    public final lmb a;

    public wlb(lmb lmbVar) {
        this.a = lmbVar;
    }

    @Override
    public final void a(String str) {
        lmb lmbVar = this.a;
        new j06(lmbVar.getContext(), lmbVar.h2, null, lmbVar.K0).show();
    }

    @Override
    public final void g(int i) {
        String str;
        lmb lmbVar = this.a;
        e eVar = lmbVar.E1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = lmbVar.L1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + ep7.s1(lmbVar.a).S2 + "/addemoji/" + lmbVar.L1.set.short_name;
            } else {
                str = "https://" + ep7.s1(lmbVar.a).S2 + "/addstickers/" + lmbVar.L1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = lmbVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = lmbVar.getContext();
                }
                zlb zlbVar = new zlb(lmbVar, context, str2, str2, lmbVar.K0);
                if (eVar != null) {
                    eVar.showDialog(zlbVar);
                    if (eVar instanceof zw1) {
                        boolean b8 = ((zw1) eVar).b8();
                        zlbVar.j0 = b8;
                        zlbVar.h = b8;
                        return;
                    }
                    return;
                }
                zlbVar.show();
            } else if (i == 2) {
                try {
                    cm.g(str2);
                    new d51((FrameLayout) lmbVar.b, lmbVar.K0).k(false).j();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            } else if (i == 3) {
                if (lmbVar.K1) {
                    lmbVar.A0();
                } else {
                    lmbVar.C0();
                }
            } else if (i == 4) {
                qmb.c(lmbVar.L1.set, lmbVar.K0, lmbVar.getContext(), new bhb(lmbVar, (byte) 1));
            } else if (i == 5) {
                qmb.b(lmbVar.L1.set, lmbVar.K0, lmbVar.getContext(), new xlb(lmbVar, (byte) 2));
            }
        }
    }
}
