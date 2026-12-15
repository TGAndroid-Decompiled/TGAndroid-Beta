package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wd7 implements RequestDelegate {
    public final byte a;
    public final oj7 b;
    public final long c;

    public wd7(oj7 oj7Var, long j, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    oj7Var.T3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    oj7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 4:
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    oj7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    bm.f3(new ef7(oj7Var, tLObject, j));
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    return;
                } else {
                    oj7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    return;
                } else {
                    oj7Var.getClass();
                    return;
                }
            case 9:
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 10:
                oj7Var.getMessagesStorage().u1(j);
                return;
            case 11:
                if (tL_error == null) {
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    oj7 oj7Var2 = this.b;
                    cm7 messagesStorage = oj7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    tr3 tr3Var = messagesStorage.a;
                    long j2 = this.c;
                    tr3Var.b(new fk7(messagesStorage, i, j2, (byte) 7));
                    bm.f3(new kw6(oj7Var2, j2, tL_chatOnlines, (byte) 7));
                    return;
                }
                return;
            case 13:
                if (tL_error == null) {
                    oj7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new le7(oj7Var, j, (byte) 19), 1000L);
                    return;
                }
                return;
            case 14:
                if (tL_error == null) {
                    oj7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new le7(oj7Var, j, (byte) 21), 1000L);
                    return;
                }
                oj7Var.getClass();
                return;
            case 15:
                if (j != 0) {
                    oj7Var.getMessagesStorage().u1(j);
                }
                if (tLObject != null) {
                    oj7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 16:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j3 = -j;
                    if (oj7Var.N0(j3) == null) {
                        oj7Var.e3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    oj7Var.e3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                bm.f3(new ef7(oj7Var, j, tLObject));
                return;
        }
    }
}
