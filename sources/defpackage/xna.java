package defpackage;

import org.telegram.tgnet.tl.TL_update;
public final class xna implements Runnable {
    public final byte a;
    public final eqa b;
    public final TL_update.TL_updateNewChannelMessage c;

    public xna(eqa eqaVar, TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = tL_updateNewChannelMessage;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.getMessagesController().a4(tL_updateNewChannelMessage.pts, tL_updateNewChannelMessage.pts_count, tL_updateNewChannelMessage.message.peer_id.channel_id);
                return;
            default:
                eqaVar.getMessagesController().a4(tL_updateNewChannelMessage.pts, tL_updateNewChannelMessage.pts_count, tL_updateNewChannelMessage.message.peer_id.channel_id);
                return;
        }
    }
}
