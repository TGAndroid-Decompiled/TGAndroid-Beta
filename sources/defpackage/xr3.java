package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public class xr3 extends tn9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final z6c h;

    public xr3(int i, z6c z6cVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = z6cVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final int b() {
        return i57.e0(this.d).m1.size();
    }

    @Override
    public void t(vo9 vo9Var, int i) {
        TLRPC.Chat chat;
        String str;
        ms5 ms5Var = (ms5) vo9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) i57.e0(i2).m1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = cq7.w1(i2).b2(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = cq7.w1(i2).O0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = cq7.w1(i2).O0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        ms5Var.setTag(Long.valueOf(j));
        if (user != null) {
            str = lvc.k(user, true);
        } else if (chat != null) {
            if (chat.monoforum) {
                str = nx4.i(i2, chat, false);
            } else {
                str = chat.title;
            }
        } else {
            str = "";
        }
        ms5Var.a(j, true, str);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        ms5 ms5Var = new ms5(this.h, this.c, this.e);
        if (this.f && !ms5Var.y) {
            ms5Var.y = true;
            v28.f(ms5Var.h).h(ms5Var, v28.o3, new jq3(ms5Var, (byte) 18));
        }
        ms5Var.setLayoutParams(new ho9(cn.M(80.0f), cn.M(86.0f)));
        return new vo9(ms5Var);
    }
}
