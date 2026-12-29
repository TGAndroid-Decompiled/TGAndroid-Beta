package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ydb implements m7, an7 {
    public final meb a;

    public ydb(meb mebVar) {
        this.a = mebVar;
    }

    @Override
    public final void a(String str) {
        meb mebVar = this.a;
        new uv5(mebVar.getContext(), mebVar.h2, null, mebVar.K0).show();
    }

    @Override
    public final void h(int i) {
        String str;
        meb mebVar = this.a;
        e eVar = mebVar.E1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.L1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + mk7.w1(mebVar.a).S2 + "/addemoji/" + mebVar.L1.set.short_name;
            } else {
                str = "https://" + mk7.w1(mebVar.a).S2 + "/addstickers/" + mebVar.L1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = mebVar.G1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = mebVar.getContext();
                }
                aeb aebVar = new aeb(mebVar, context, str2, str2, mebVar.K0);
                if (eVar != null) {
                    eVar.showDialog(aebVar);
                    if (eVar instanceof yv1) {
                        boolean g8 = ((yv1) eVar).g8();
                        aebVar.j0 = g8;
                        aebVar.h = g8;
                        return;
                    }
                    return;
                }
                aebVar.show();
            } else if (i == 2) {
                try {
                    nm.g(str2);
                    new v41((FrameLayout) mebVar.b, mebVar.K0).k(false).j();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            } else if (i == 3) {
                if (mebVar.K1) {
                    mebVar.B0();
                } else {
                    mebVar.D0();
                }
            } else if (i == 4) {
                qeb.c(mebVar.L1.set, mebVar.K0, mebVar.getContext(), new h9b(mebVar, (byte) 1));
            } else if (i == 5) {
                qeb.b(mebVar.L1.set, mebVar.K0, mebVar.getContext(), new zdb(mebVar, (byte) 2));
            }
        }
    }
}
