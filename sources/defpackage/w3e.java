package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w3e implements mc9 {
    public final TLRPC.TL_forumTopic a;
    public final x3e b;

    public w3e(x3e x3eVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = x3eVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void m() {
        a4e a4eVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        a4eVar.h0(tL_forumTopic.id);
        an.i3(new rud(this, tL_forumTopic, (byte) 8), 300L);
    }

    @Override
    public final void i(q58 q58Var) {
    }
}
