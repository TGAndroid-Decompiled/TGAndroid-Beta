package defpackage;

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class vz implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;

    public vz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                d00 d00Var = (d00) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!rjc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == djc.h(d00Var.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        S.presentFragment(new ProfileActivity(bundle, null));
                    } else {
                        return;
                    }
                }
                Runnable runnable = d00Var.e2;
                if (runnable != null) {
                    runnable.run();
                }
                d00Var.dismiss();
                return;
            case 1:
                am3 am3Var = (am3) obj;
                li7 messagesController = am3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (!p2) {
                    am3Var.getNotificationsController().T(j2, 3, 0L);
                } else {
                    am3Var.getNotificationsController().T(j2, 4, 0L);
                }
                m41.A(am3Var, !p2, null).j();
                am3Var.finishPreviewFragment();
                return;
            case 2:
                a35 a35Var = (a35) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    a35Var.dismiss();
                    S2.presentFragment(ProfileActivity.b3(j));
                    return;
                }
                return;
            case 3:
                x16 x16Var = (x16) obj;
                x16Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = x16Var.i1;
                ConnectionsManager.getInstance(x16Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new iz4(x16Var, this.b, tL_messages_importChatInvite, (byte) 1), 2);
                return;
            case 4:
                zd8 zd8Var = (zd8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                zd8Var.j0.L(new ProfileActivity(bundle2, null));
                return;
            default:
                ((md9) obj).f.a(Long.valueOf(j));
                return;
        }
    }
}
