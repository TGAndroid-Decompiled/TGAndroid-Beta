package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;
public final class wa1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public wa1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.Poll poll;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                nb1 nb1Var = (nb1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    nb1Var.getMessagesController().Z3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        nb1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new wa1((byte) 0, nb1Var, z));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cm.f3(new hm7((jw1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                ic2 ic2Var = (ic2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ic2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new ytc((byte) 11, ic2Var, z));
                    return;
                }
                cm.f3(new cc2(ic2Var, (byte) 3));
                return;
            case 3:
                cm.f3(new gh((xc2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                cm.f3(new hm7((d25) obj, tLObject, z, (byte) 22));
                return;
            case 5:
                cm.f3(new gh((ho5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                ep7 ep7Var = (ep7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                ep7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    ep7Var.Z3(updates, false);
                    return;
                }
                return;
            case 7:
                cm.f3(new ho7((Object) ((bg8) obj), (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                return;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                cm.f3(new ho7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                return;
            case 9:
                cm.f3(new yf8((fm8) obj, tL_error, tLObject, z));
                return;
            case 10:
                so8 so8Var = (so8) obj;
                if (tLObject != null) {
                    cm.f3(new w37(so8Var, tLObject, z, (byte) 12));
                    return;
                }
                return;
            case 11:
                mqc mqcVar = (mqc) obj;
                mqcVar.getClass();
                cm.f3(new ho7((Object) mqcVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                cm.f3(new txc((WallpapersListActivity) obj, tLObject, z, (byte) 4));
                return;
        }
    }
}
