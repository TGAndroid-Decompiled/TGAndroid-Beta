package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class xp2 implements vmc {
    public final byte a;
    public final bq2 b;

    public xp2(bq2 bq2Var, byte b) {
        this.a = b;
        this.b = bq2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String M0;
        int i;
        byte b = this.a;
        bq2 bq2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                vjc vjcVar = (vjc) obj2;
                arrayList.add(kic.l(0, bq2Var.h));
                kic c = kic.c(1, 2131232186, ki6.M0(2131751898, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(kic.G(2, bm.M(14.0f)));
                ArrayList arrayList2 = bq2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(kic.u(3, ki6.M0(2131751928, null)));
                    ArrayList arrayList3 = bq2Var.n;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList3.get(i2);
                        i2++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = bq2Var.getMessagesController().N0(chat.id);
                        kic x = kic.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            if (arrayList4 != null) {
                                i = arrayList4.size();
                            } else {
                                i = 0;
                            }
                            M0 = ki6.G(i, "Chats", new Object[0]);
                        } else {
                            M0 = ki6.M0(2131748497, null);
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
                    m41.b0(bq2Var).g0(tL_error, false);
                    return;
                } else {
                    rr2.d(0, bq2Var.b, bq2Var);
                    return;
                }
        }
    }
}
