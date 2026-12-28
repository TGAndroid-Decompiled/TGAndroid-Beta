package defpackage;

import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
public final class zg5 implements Runnable {
    public final byte a;
    public final GroupCallMessage b;

    public zg5(GroupCallMessage groupCallMessage, byte b) {
        this.a = b;
        this.b = groupCallMessage;
    }

    @Override
    public final void run() {
        byte b = this.a;
        GroupCallMessage groupCallMessage = this.b;
        switch (b) {
            case 0:
                GroupCallMessagesController.lambda$sendCallMessage$4(groupCallMessage);
                return;
            default:
                groupCallMessage.notifyStateUpdate();
                return;
        }
    }
}
