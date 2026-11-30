package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z7b implements m7, sh7 {
    public final p8b a;

    public z7b(p8b p8bVar) {
        this.a = p8bVar;
    }

    @Override
    public final void a(String str) {
        p8b p8bVar = this.a;
        new hr5(p8bVar.getContext(), p8bVar.i2, null, p8bVar.J0).show();
    }

    @Override
    public final void m(int i) {
        String str;
        p8b p8bVar = this.a;
        e eVar = p8bVar.F1;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p8bVar.M1;
        if (tL_messages_stickerSet != null) {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            if (stickerSet != null && stickerSet.emojis) {
                str = "https://" + ef7.s1(p8bVar.a).N2 + "/addemoji/" + p8bVar.M1.set.short_name;
            } else {
                str = "https://" + ef7.s1(p8bVar.a).N2 + "/addstickers/" + p8bVar.M1.set.short_name;
            }
            String str2 = str;
            if (i == 1) {
                Context context = p8bVar.H1;
                if (context == null && eVar != null) {
                    context = eVar.getParentActivity();
                }
                if (context == null) {
                    context = p8bVar.getContext();
                }
                d8b d8bVar = new d8b(p8bVar, context, str2, str2, p8bVar.J0);
                if (eVar != null) {
                    eVar.showDialog(d8bVar);
                    if (eVar instanceof cv1) {
                        boolean W7 = ((cv1) eVar).W7();
                        d8bVar.i0 = W7;
                        d8bVar.n = W7;
                        return;
                    }
                    return;
                }
                d8bVar.show();
            } else if (i == 2) {
                try {
                    hl.g(str2);
                    new e31((FrameLayout) p8bVar.b, p8bVar.J0).k(false).j();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            } else if (i == 3) {
                if (p8bVar.L1) {
                    p8bVar.G0();
                } else {
                    p8bVar.I0();
                }
            } else if (i == 4) {
                u8b.c(p8bVar.M1.set, p8bVar.J0, p8bVar.getContext(), new b8b(p8bVar, (byte) 0));
            } else if (i == 5) {
                u8b.b(p8bVar.M1.set, p8bVar.J0, p8bVar.getContext(), new a8b(p8bVar, (byte) 2));
            }
        }
    }
}
