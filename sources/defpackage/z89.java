package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z89 implements ggc {
    public final byte a;
    public final e99 b;

    public z89(e99 e99Var, byte b) {
        this.a = b;
        this.b = e99Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        e99 e99Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jdc jdcVar = (jdc) obj2;
                arrayList.clear();
                ArrayList arrayList2 = e99Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = ig3.n(messagePeerVote.peer);
                    TLObject b2 = ef7.s1(e99Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    ly lyVar = new ly(e99Var, n, (byte) 5);
                    int i3 = b99.b;
                    acc K = acc.K(b99.class);
                    K.H = b2;
                    K.C = n;
                    K.A = i2;
                    K.E = lyVar;
                    arrayList.add(K);
                }
                if (!e99Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = c99.b;
                        arrayList.add(acc.K(c99.class));
                        arrayList.add(acc.K(c99.class));
                        arrayList.add(acc.K(c99.class));
                        arrayList.add(acc.K(c99.class));
                        arrayList.add(acc.K(c99.class));
                        return;
                    }
                    int i5 = d99.b;
                    arrayList.add(acc.K(d99.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = e99Var.a;
                e99Var.i = false;
                if (tL_messages_votesList != null) {
                    ef7.s1(i6).j4(tL_messages_votesList.users, false);
                    ef7.s1(i6).c4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    e99Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    e99Var.h = z;
                    e99Var.j.addAll(tL_messages_votesList.votes);
                    e99Var.e.run();
                    return;
                }
                e99Var.g = null;
                e99Var.h = true;
                return;
        }
    }
}
