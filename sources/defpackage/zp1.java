package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zp1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final int c;
    public final TLObject d;
    public final TLRPC.TL_error e;
    public final int f;
    public final ab7 h;
    public final TLRPC.TL_messages_getDiscussionMessage n;
    public final TLRPC.Chat r;
    public final int s;
    public final ab7 w;

    public zp1(gw1 gw1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, ab7 ab7Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, ab7 ab7Var2, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = ab7Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = ab7Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gw1 gw1Var = this.b;
                gw1Var.y6(new zp1(gw1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                gw1 gw1Var2 = this.b;
                if (this.c == gw1Var2.md) {
                    gw1Var2.od = -1;
                    TLObject tLObject = this.d;
                    if (tLObject != null) {
                        gw1Var2.td = (TLRPC.messages_Messages) tLObject;
                    } else if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                        lj7.g5(hi6.M0(2131752413, null), gw1Var2);
                        gw1Var2.pd = 0;
                        gw1Var2.qd = false;
                        gw1Var2.A0.m1();
                        return;
                    }
                    gw1Var2.Ma(gw1Var2.sd, gw1Var2.td, this.f, this.h, this.n, this.r, this.s, this.w);
                    return;
                }
                return;
        }
    }
}
