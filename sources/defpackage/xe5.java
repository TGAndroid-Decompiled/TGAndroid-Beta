package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class xe5 implements Runnable {
    public final ye5 a;

    public xe5(ye5 ye5Var) {
        this.a = ye5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || se2.w(14, sharedInstance.getChat())) {
                ye5 ye5Var = this.a;
                ul.f3(ye5Var.f, 90L);
                try {
                    ye5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                ye5Var.c = true;
            }
        }
    }
}
