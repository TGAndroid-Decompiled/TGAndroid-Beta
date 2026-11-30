package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class yl3 extends k99 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final kqb h;

    public yl3(int i, kqb kqbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = kqbVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override
    public final int b() {
        return ot6.d0(this.d).j1.size();
    }

    @Override
    public void t(na9 na9Var, int i) {
        TLRPC.Chat chat;
        String str;
        dh5 dh5Var = (dh5) na9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) ot6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = ce7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ce7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ce7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        dh5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = cec.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = pp4.j(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        dh5Var.a(j, true, str);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        dh5 dh5Var = new dh5(this.h, this.c, this.e);
        if (this.f && !dh5Var.y) {
            dh5Var.y = true;
            ep7.f(dh5Var.h).h(dh5Var, ep7.k3, new ik3(dh5Var, (byte) 17));
        }
        dh5Var.setLayoutParams(new z99(gl.M(80.0f), gl.M(86.0f)));
        return new na9(dh5Var);
    }
}
