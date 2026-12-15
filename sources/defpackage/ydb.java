package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ydb implements o7, ul7 {
    public final meb a;

    public ydb(meb mebVar) {
        this.a = mebVar;
    }

    @Override
    public final void a(String str) {
        meb mebVar = this.a;
        new lv5(mebVar.getContext(), mebVar.e2, null, mebVar.H0).show();
    }

    @Override
    public final void l(int i) {
        String str;
        meb mebVar = this.a;
        e eVar = mebVar.B1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.I1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + ij7.s1(mebVar.a).P2 + "/addemoji/" + mebVar.I1.set.short_name;
            } else {
                str = "https://" + ij7.s1(mebVar.a).P2 + "/addstickers/" + mebVar.I1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = mebVar.D1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = mebVar.getContext();
                }
                aeb aebVar = new aeb(mebVar, context, str2, str2, mebVar.H0);
                if (eVar != null) {
                    eVar.showDialog(aebVar);
                    if (eVar instanceof gw1) {
                        boolean U7 = ((gw1) eVar).U7();
                        aebVar.g0 = U7;
                        aebVar.h = U7;
                        return;
                    }
                    return;
                }
                aebVar.show();
            } else if (i == 2) {
                try {
                    bm.g(str2);
                    new m41((FrameLayout) mebVar.b, mebVar.H0).k(false).j();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            } else if (i == 3) {
                if (mebVar.H1) {
                    mebVar.A0();
                } else {
                    mebVar.C0();
                }
            } else if (i == 4) {
                reb.c(mebVar.I1.set, mebVar.H0, mebVar.getContext(), new c9b(mebVar, (byte) 1));
            } else if (i == 5) {
                reb.b(mebVar.I1.set, mebVar.H0, mebVar.getContext(), new zdb(mebVar, (byte) 2));
            }
        }
    }
}
