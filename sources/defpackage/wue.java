package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wue implements q39 {
    public final TLRPC.TL_forumTopic a;
    public final xue b;

    public wue(xue xueVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = xueVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void k() {
        ave aveVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        aveVar.h0(tL_forumTopic.id);
        nm.i3(new joe(this, tL_forumTopic, (byte) 5), 300L);
    }

    @Override
    public final void i(ky7 ky7Var) {
    }
}
