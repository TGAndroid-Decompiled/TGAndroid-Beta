package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z99 implements ihc {
    public final byte a;
    public final ea9 b;

    public z99(ea9 ea9Var, byte b) {
        this.a = b;
        this.b = ea9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        ea9 ea9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                lec lecVar = (lec) obj2;
                arrayList.clear();
                ArrayList arrayList2 = ea9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = bh3.n(messagePeerVote.peer);
                    TLObject b2 = fg7.s1(ea9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    xy xyVar = new xy(ea9Var, n, (byte) 5);
                    int i3 = ba9.b;
                    cdc K = cdc.K(ba9.class);
                    K.H = b2;
                    K.C = n;
                    K.A = i2;
                    K.E = xyVar;
                    arrayList.add(K);
                }
                if (!ea9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = ca9.b;
                        arrayList.add(cdc.K(ca9.class));
                        arrayList.add(cdc.K(ca9.class));
                        arrayList.add(cdc.K(ca9.class));
                        arrayList.add(cdc.K(ca9.class));
                        arrayList.add(cdc.K(ca9.class));
                        return;
                    }
                    int i5 = da9.b;
                    arrayList.add(cdc.K(da9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = ea9Var.a;
                ea9Var.i = false;
                if (tL_messages_votesList != null) {
                    fg7.s1(i6).j4(tL_messages_votesList.users, false);
                    fg7.s1(i6).c4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    ea9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    ea9Var.h = z;
                    ea9Var.j.addAll(tL_messages_votesList.votes);
                    ea9Var.e.run();
                    return;
                }
                ea9Var.g = null;
                ea9Var.h = true;
                return;
        }
    }
}
