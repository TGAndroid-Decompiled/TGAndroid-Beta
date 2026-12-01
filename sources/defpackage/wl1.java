package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class wl1 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final boolean c;

    public wl1(ov1 ov1Var, int i) {
        this.a = (byte) 4;
        this.b = ov1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        String str;
        int i2;
        int i3;
        yc2 yc2Var;
        z77 messageObject;
        byte b = this.a;
        boolean z = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.e = ov1Var.getMessagesController().M0(Long.valueOf(ov1Var.e.id));
                if (ov1Var.X7()) {
                    TLRPC.Chat chat = ov1Var.e;
                    if (chat.in_news || !ae2.r0(chat)) {
                        ov1Var.ub = false;
                        if (z && !ov1Var.e.in_news) {
                            ov1Var.O4(true, false, true);
                            return;
                        }
                        if (ov1Var.e.in_news) {
                            i = 2131752488;
                        } else {
                            i = 2131752490;
                        }
                        ov1Var.Xb(i);
                    }
                }
                ov1Var.Nc(false);
                return;
            case 1:
                if (z) {
                    str = "upload_speed";
                } else {
                    str = "download_speed";
                }
                ov1Var.presentFragment(new PremiumPreviewFragment(0, str));
                return;
            case 2:
                ov1Var.getNotificationsController().G(ov1Var.l6, 0L, !z ? 1 : 0);
                ov1Var.Nc(false);
                if (z) {
                    i2 = 2131752302;
                } else {
                    i2 = 2131752380;
                }
                ov1Var.Xb(i2);
                return;
            case 3:
                ov1Var.getMessagesController().b(!z ? 1 : 0, 0, ov1Var.l6);
                if (z) {
                    i3 = 2131752232;
                } else {
                    i3 = 2131752425;
                }
                ov1Var.Xb(i3);
                return;
            case 4:
                jr1 jr1Var = ov1Var.A0;
                if (jr1Var != null) {
                    int childCount = jr1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = ov1Var.A0.getChildAt(i4);
                        if ((childAt instanceof yc2) && (messageObject = (yc2Var = (yc2) childAt).getMessageObject()) != null && messageObject.T(ov1Var.V3)) {
                            yc2Var.J3(z ? 1 : 0, true, true);
                        }
                    }
                }
                ov1Var.V3 = null;
                return;
            default:
                ov1Var.ed(0, z);
                return;
        }
    }

    public wl1(ov1 ov1Var, boolean z, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = z;
    }
}
