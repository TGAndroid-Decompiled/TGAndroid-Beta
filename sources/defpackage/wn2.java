package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class wn2 implements ggc {
    public final byte a;
    public final ao2 b;

    public wn2(ao2 ao2Var, byte b) {
        this.a = b;
        this.b = ao2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        ao2 ao2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jdc jdcVar = (jdc) obj2;
                arrayList.add(acc.l(0, ao2Var.h));
                acc c = acc.c(1, 2131232184, xd6.M0(2131751896, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(acc.E(2, hl.M(14.0f)));
                ArrayList arrayList2 = ao2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(acc.t(3, xd6.M0(2131751926, null)));
                    ArrayList arrayList3 = ao2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = ao2Var.getMessagesController().N0(chat.id);
                        acc w = acc.w(chat);
                        long j = chat.id;
                        w.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = xd6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = xd6.M0(2131748525, null);
                        }
                        w.n = M0;
                        arrayList.add(w);
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    e31.b0(ao2Var).g0(tL_error, false);
                    return;
                } else {
                    qp2.d(0, ao2Var.b, ao2Var);
                    return;
                }
        }
    }
}
