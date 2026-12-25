package defpackage;

import org.telegram.tgnet.tl.TL_update;
public final class wma implements Runnable {
    public final byte a;
    public final epa b;
    public final TL_update.TL_updateNewMessage c;

    public wma(epa epaVar, TL_update.TL_updateNewMessage tL_updateNewMessage, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = tL_updateNewMessage;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewMessage tL_updateNewMessage = this.c;
        epa epaVar = this.b;
        switch (b) {
            case 0:
                epaVar.getMessagesController().c4(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
            case 1:
                epaVar.getMessagesController().c4(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
            default:
                epaVar.getMessagesController().c4(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
        }
    }
}
