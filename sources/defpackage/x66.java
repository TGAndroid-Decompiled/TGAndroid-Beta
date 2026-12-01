package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class x66 implements RequestDelegate {
    public final byte a;
    public final o76 b;

    public x66(o76 o76Var, byte b) {
        this.a = b;
        this.b = o76Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        o76 o76Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new tj5(o76Var, tLObject, (byte) 28));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gl.d3(o76Var.y2);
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
                        o76 o76Var2 = this.b;
                        if (i < min) {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(o76Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = ue6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = ue6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = ue6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (ae2.n0(chat)) {
                                arrayList.add(ue6.a0("InactiveChatSignature", null, 2131748957, ue6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (ae2.T(chat)) {
                                arrayList.add(ue6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(ue6.a0("InactiveChatSignature", null, 2131748957, ue6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            gl.d3(new a76(o76Var2, arrayList, min, tL_messages_inactiveChats, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
