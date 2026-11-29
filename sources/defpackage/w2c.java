package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w2c implements ox8 {
    public final TLRPC.TL_forumTopic a;
    public final x2c b;

    public w2c(x2c x2cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = x2cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void j() {
        a3c a3cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        a3cVar.Z(tL_forumTopic.id);
        hm.d3(new wbb(this, tL_forumTopic, (byte) 19), 300L);
    }

    @Override
    public final void e(bs7 bs7Var) {
    }
}
