package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;
public final class w91 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public w91(byte b, Object obj, boolean z) {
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
                oa1 oa1Var = (oa1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    oa1Var.getMessagesController().Z3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        oa1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new w91((byte) 0, oa1Var, z));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ul.e3(new we7((qv1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                za2 za2Var = (za2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    za2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new tic((byte) 11, za2Var, z));
                    return;
                }
                ul.e3(new ua2(za2Var, (byte) 3));
                return;
            case 3:
                ul.e3(new zg((ob2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                ul.e3(new we7((gx4) obj, tLObject, z, (byte) 21));
                return;
            case 5:
                ul.e3(new zg((lh5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                qh7 qh7Var = (qh7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                qh7Var.F0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    qh7Var.Z3(updates, false);
                    return;
                }
                return;
            case 7:
                ul.e3(new hg7((h78) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                ul.e3(new hg7(pVar, tL_error, tLObject, this.b, (byte) 11));
                return;
            case 9:
                ul.e3(new ic8((ld8) obj, tL_error, tLObject, z));
                return;
            case 10:
                zf8 zf8Var = (zf8) obj;
                if (tLObject != null) {
                    ul.e3(new jw6(zf8Var, tLObject, z, (byte) 12));
                    return;
                }
                return;
            case 11:
                lfc lfcVar = (lfc) obj;
                lfcVar.getClass();
                ul.e3(new hg7(lfcVar, tL_error, tLObject, this.b, (byte) 20));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                ul.e3(new mrc((WallpapersListActivity) obj, tLObject, z, (byte) 2));
                return;
        }
    }
}
