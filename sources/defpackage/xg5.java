package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class xg5 implements Runnable {
    public final yg5 a;

    public xg5(yg5 yg5Var) {
        this.a = yg5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || bf2.w(14, sharedInstance.getChat())) {
                yg5 yg5Var = this.a;
                bm.g3(yg5Var.f, 90L);
                try {
                    yg5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                yg5Var.c = true;
            }
        }
    }
}
