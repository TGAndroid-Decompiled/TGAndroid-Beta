package defpackage;

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class xz implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;

    public xz(Object obj, long j, byte b) {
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
                f00 f00Var = (f00) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!moc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == znc.h(f00Var.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        T.presentFragment(new ProfileActivity(bundle, null));
                    } else {
                        return;
                    }
                }
                Runnable runnable = f00Var.e2;
                if (runnable != null) {
                    runnable.run();
                }
                f00Var.dismiss();
                return;
            case 1:
                om3 om3Var = (om3) obj;
                pk7 messagesController = om3Var.getMessagesController();
                long j2 = this.b;
                boolean r2 = messagesController.r2(j2, 0L, null);
                if (!r2) {
                    om3Var.getNotificationsController().T(j2, 3, 0L);
                } else {
                    om3Var.getNotificationsController().T(j2, 4, 0L);
                }
                j41.A(om3Var, !r2, null).j();
                om3Var.finishPreviewFragment();
                return;
            case 2:
                a45 a45Var = (a45) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    a45Var.dismiss();
                    T2.presentFragment(ProfileActivity.d3(j));
                    return;
                }
                return;
            case 3:
                j36 j36Var = (j36) obj;
                j36Var.dismiss();
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                tLMethod_messages_importChatInvite.hash = j36Var.i1;
                ConnectionsManager.getInstance(j36Var.a).sendRequestTyped(tLMethod_messages_importChatInvite, null, new f05(j36Var, this.b, tLMethod_messages_importChatInvite, (byte) 1), 2);
                return;
            case 4:
                vg8 vg8Var = (vg8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                vg8Var.k0.L(new ProfileActivity(bundle2, null));
                return;
            default:
                ((pg9) obj).f.a(Long.valueOf(j));
                return;
        }
    }
}
