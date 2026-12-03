package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x9b implements m7, mj7 {
    public final mab a;

    public x9b(mab mabVar) {
        this.a = mabVar;
    }

    @Override
    public final void a(String str) {
        mab mabVar = this.a;
        new xs5(mabVar.getContext(), mabVar.e2, null, mabVar.H0).show();
    }

    @Override
    public final void k(int i) {
        String str;
        mab mabVar = this.a;
        e eVar = mabVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mabVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + yg7.s1(mabVar.a).N2 + "/addemoji/" + mabVar.I1.set.short_name;
            } else {
                str = "https://" + yg7.s1(mabVar.a).N2 + "/addstickers/" + mabVar.I1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = mabVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = mabVar.getContext();
                }
                aab aabVar = new aab(mabVar, context, str2, str2, mabVar.H0);
                if (eVar != null) {
                    eVar.showDialog(aabVar);
                    if (eVar instanceof bw1) {
                        boolean X7 = ((bw1) eVar).X7();
                        aabVar.g0 = X7;
                        aabVar.h = X7;
                        return;
                    }
                    return;
                }
                aabVar.show();
            } else if (i == 2) {
                try {
                    ol.g(str2);
                    new b41((FrameLayout) mabVar.b, mabVar.H0).k(false).j();
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            } else if (i == 3) {
                if (mabVar.H1) {
                    mabVar.A0();
                } else {
                    mabVar.C0();
                }
            } else if (i == 4) {
                rab.c(mabVar.I1.set, mabVar.H0, mabVar.getContext(), new z9b(mabVar, (byte) 0));
            } else if (i == 5) {
                rab.b(mabVar.I1.set, mabVar.H0, mabVar.getContext(), new y9b(mabVar, (byte) 2));
            }
        }
    }
}
