package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class zg5 implements Runnable {
    public final ah5 a;

    public zg5(ah5 ah5Var) {
        this.a = ah5Var;
    }

    @Override
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
            if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || bf2.w(14, sharedInstance.getChat())) {
                ah5 ah5Var = this.a;
                bm.g3(ah5Var.f, 90L);
                try {
                    ah5Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                ah5Var.c = true;
            }
        }
    }
}
