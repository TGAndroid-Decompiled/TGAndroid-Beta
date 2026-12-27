package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ym9 implements jhe {
    public final byte a;
    public final dn9 b;

    public ym9(dn9 dn9Var, byte b) {
        this.a = b;
        this.b = dn9Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        boolean z = false;
        dn9 dn9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                wde wdeVar = (wde) obj2;
                arrayList.clear();
                ArrayList arrayList2 = dn9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = dm3.n(messagePeerVote.peer);
                    TLObject f2 = kq7.w1(dn9Var.a).f2(n);
                    int i2 = messagePeerVote.date;
                    a10 a10Var = new a10(dn9Var, n, (byte) 5);
                    int i3 = an9.b;
                    lce M = lce.M(an9.class);
                    M.H = f2;
                    M.C = n;
                    M.A = i2;
                    M.E = a10Var;
                    arrayList.add(M);
                }
                if (!dn9Var.h) {
                    if (arrayList2.isEmpty()) {
                        int i4 = bn9.b;
                        arrayList.add(lce.M(bn9.class));
                        arrayList.add(lce.M(bn9.class));
                        arrayList.add(lce.M(bn9.class));
                        arrayList.add(lce.M(bn9.class));
                        arrayList.add(lce.M(bn9.class));
                        return;
                    }
                    int i5 = cn9.b;
                    arrayList.add(lce.M(cn9.class));
                    return;
                }
                return;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i6 = dn9Var.a;
                dn9Var.i = false;
                if (tL_messages_votesList != null) {
                    kq7.w1(i6).q4(tL_messages_votesList.users, false);
                    kq7.w1(i6).j4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    dn9Var.g = str;
                    if (str == null) {
                        z = true;
                    }
                    dn9Var.h = z;
                    dn9Var.j.addAll(tL_messages_votesList.votes);
                    dn9Var.e.run();
                    return;
                }
                dn9Var.g = null;
                dn9Var.h = true;
                return;
        }
    }
}
