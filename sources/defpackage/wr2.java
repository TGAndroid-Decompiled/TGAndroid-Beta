package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class wr2 implements jhe {
    public final byte a;
    public final bs2 b;

    public wr2(bs2 bs2Var, byte b) {
        this.a = b;
        this.b = bs2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        bs2 bs2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                wde wdeVar = (wde) obj2;
                arrayList.add(lce.l(0, bs2Var.h));
                lce c = lce.c(1, 2131232191, qo6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(lce.G(2, an.M(14.0f)));
                ArrayList arrayList2 = bs2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(lce.u(3, qo6.M0(2131751892, null)));
                    ArrayList arrayList3 = bs2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull P0 = bs2Var.getMessagesController().P0(chat.id);
                        lce x = lce.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = P0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = qo6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = qo6.M0(2131748418, null);
                        }
                        x.n = M0;
                        arrayList.add(x);
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    x51.b0(bs2Var).g0(tL_error, false);
                    return;
                } else {
                    rt2.d(0, bs2Var.b, bs2Var);
                    return;
                }
        }
    }
}
