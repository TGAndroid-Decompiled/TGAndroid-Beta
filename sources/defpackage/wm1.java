package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class wm1 implements Runnable {
    public final byte a;
    public final kw1 b;
    public final boolean c;

    public wm1(kw1 kw1Var, int i) {
        this.a = (byte) 4;
        this.b = kw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        String str;
        int i2;
        int i3;
        vd2 vd2Var;
        pa7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.e = kw1Var.getMessagesController().M0(Long.valueOf(kw1Var.e.id));
                if (kw1Var.Y7()) {
                    TLRPC.Chat chat = kw1Var.e;
                    if (chat.in_news || !we2.r0(chat)) {
                        kw1Var.ub = false;
                        if (z && !kw1Var.e.in_news) {
                            kw1Var.P4(true, false, true);
                            return;
                        }
                        if (kw1Var.e.in_news) {
                            i = 2131752489;
                        } else {
                            i = 2131752491;
                        }
                        kw1Var.Zb(i);
                        if (z && kw1Var.e.in_news) {
                            sn1 sn1Var = kw1Var.zb;
                            if (kw1Var.Y7() && !kw1Var.isFinishing()) {
                                kw1Var.vb = true;
                                bm.r(sn1Var);
                                bm.g3(sn1Var, 3000L);
                            }
                        }
                    }
                }
                kw1Var.Qc(kw1Var.vb);
                return;
            case 1:
                if (z) {
                    str = "upload_speed";
                } else {
                    str = "download_speed";
                }
                kw1Var.presentFragment(new PremiumPreviewFragment(0, str));
                return;
            case 2:
                kw1Var.getNotificationsController().G(kw1Var.l6, 0L, !z ? 1 : 0);
                kw1Var.Qc(false);
                if (z) {
                    i2 = 2131752303;
                } else {
                    i2 = 2131752381;
                }
                kw1Var.Zb(i2);
                return;
            case 3:
                kw1Var.getMessagesController().b(!z ? 1 : 0, 0, kw1Var.l6);
                if (z) {
                    i3 = 2131752233;
                } else {
                    i3 = 2131752426;
                }
                kw1Var.Zb(i3);
                return;
            case 4:
                hs1 hs1Var = kw1Var.A0;
                if (hs1Var != null) {
                    int childCount = hs1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = kw1Var.A0.getChildAt(i4);
                        if ((childAt instanceof vd2) && (messageObject = (vd2Var = (vd2) childAt).getMessageObject()) != null && messageObject.T(kw1Var.V3)) {
                            vd2Var.H3(z ? 1 : 0, true, true);
                        }
                    }
                }
                kw1Var.V3 = null;
                return;
            default:
                kw1Var.id(0, z);
                return;
        }
    }

    public wm1(kw1 kw1Var, boolean z, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = z;
    }
}
