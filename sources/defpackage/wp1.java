package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getDiscussionMessage;
public final class wp1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final int c;
    public final TLObject d;
    public final TLRPC.TL_error e;
    public final int f;
    public final fc7 h;
    public final TLMethod_messages_getDiscussionMessage n;
    public final TLRPC.Chat r;
    public final int s;
    public final fc7 w;

    public wp1(zv1 zv1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, fc7 fc7Var, TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, fc7 fc7Var2, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = fc7Var;
        this.n = tLMethod_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = fc7Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zv1 zv1Var = this.b;
                zv1Var.y6(new wp1(zv1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                zv1 zv1Var2 = this.b;
                if (this.c == zv1Var2.pd) {
                    zv1Var2.rd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject != null) {
                        zv1Var2.wd = (TLRPC.messages_Messages) tLObject;
                    } else if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                        pk7.i5(wi6.M0(2131752413, null), zv1Var2);
                        zv1Var2.sd = 0;
                        zv1Var2.td = false;
                        zv1Var2.B0.n1();
                        return;
                    }
                    zv1Var2.Oa(zv1Var2.vd, zv1Var2.wd, this.f, this.h, this.n, this.r, this.s, this.w);
                    return;
                }
                return;
        }
    }
}
