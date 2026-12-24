package defpackage;

import org.telegram.tgnet.tl.TL_update;
public final class wna implements Runnable {
    public final byte a;
    public final eqa b;
    public final TL_update.TL_updateNewMessage c;

    public wna(eqa eqaVar, TL_update.TL_updateNewMessage tL_updateNewMessage, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = tL_updateNewMessage;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewMessage tL_updateNewMessage = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.getMessagesController().b4(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
            case 1:
                eqaVar.getMessagesController().b4(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
            default:
                eqaVar.getMessagesController().b4(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
        }
    }
}
