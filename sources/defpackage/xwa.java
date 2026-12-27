package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class xwa extends tr3 {
    public final ywa n;

    public xwa(ywa ywaVar, Context context, int i, krd krdVar) {
        super(i, krdVar, context, true, true);
        this.n = ywaVar;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        hs5 hs5Var = (hs5) pp9Var.a;
        bxa bxaVar = this.n.O;
        TLRPC.User user = null;
        if (bxaVar.b2 || bxaVar.c2) {
            int i2 = ord.Wg;
            int i3 = ord.Og;
            qsd.X(hs5Var.b, i2, null);
            hs5Var.L = i3;
            hs5Var.w.b(ord.v5, i3, ord.w5);
        }
        t9c t9cVar = (t9c) q57.e0(bxaVar.a).m1.get(i);
        TLRPC.Peer peer = t9cVar.peer;
        long j = peer.user_id;
        if (j != 0) {
            user = kq7.w1(bxaVar.a).b2(Long.valueOf(t9cVar.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = kq7.w1(bxaVar.a).O0(Long.valueOf(t9cVar.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = kq7.w1(bxaVar.a).O0(Long.valueOf(t9cVar.peer.chat_id));
                } else {
                    chat = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == hs5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        hs5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = zfe.k(user, true);
        } else if (chat != null) {
            str = chat.title;
        } else {
            str = "";
        }
        hs5Var.a(j, true, str);
        if (bxaVar.O1.h(j) >= 0) {
            z2 = true;
        }
        if (hs5Var.x) {
            hs5Var.w.a(z2, z);
        }
    }
}
