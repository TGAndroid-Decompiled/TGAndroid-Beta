package defpackage;

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class xy implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;

    public xy(Object obj, long j, byte b) {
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
                fz fzVar = (fz) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!rgc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == dgc.h(fzVar.a).e()) {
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
                Runnable runnable = fzVar.e2;
                if (runnable != null) {
                    runnable.run();
                }
                fzVar.dismiss();
                return;
            case 1:
                yk3 yk3Var = (yk3) obj;
                fg7 messagesController = yk3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (!p2) {
                    yk3Var.getNotificationsController().T(j2, 3, 0L);
                } else {
                    yk3Var.getNotificationsController().T(j2, 4, 0L);
                }
                p31.A(yk3Var, !p2, null).j();
                yk3Var.finishPreviewFragment();
                return;
            case 2:
                m05 m05Var = (m05) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    m05Var.dismiss();
                    S2.presentFragment(ProfileActivity.Q2(j));
                    return;
                }
                return;
            case 3:
                lz5 lz5Var = (lz5) obj;
                lz5Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = lz5Var.i1;
                ConnectionsManager.getInstance(lz5Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new wx4(lz5Var, this.b, tL_messages_importChatInvite, (byte) 1), 2);
                return;
            case 4:
                ya8 ya8Var = (ya8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                ya8Var.z0.L(new ProfileActivity(bundle2, null));
                return;
            default:
                ((ia9) obj).f.a(Long.valueOf(j));
                return;
        }
    }
}
