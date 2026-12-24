package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class za6 implements RequestDelegate {
    public final byte a;
    public final qb6 b;

    public za6(qb6 qb6Var, byte b) {
        this.a = b;
        this.b = qb6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        qb6 qb6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new n86(qb6Var, tLObject, (byte) 3));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.g3(qb6Var.y2);
                    return;
                }
                return;
            default:
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(tL_messages_inactiveChats.chats.size(), tL_messages_inactiveChats.dates.size());
                    int i = 0;
                    while (true) {
                        qb6 qb6Var2 = this.b;
                        if (i < min) {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(qb6Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = wi6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = wi6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = wi6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (bf2.n0(chat)) {
                                arrayList.add(wi6.a0("InactiveChatSignature", null, 2131748883, wi6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (bf2.T(chat)) {
                                arrayList.add(wi6.a0("InactiveChannelSignature", null, 2131748884, G));
                            } else {
                                arrayList.add(wi6.a0("InactiveChatSignature", null, 2131748883, wi6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            bm.g3(new cb6(qb6Var2, arrayList, min, tL_messages_inactiveChats, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
