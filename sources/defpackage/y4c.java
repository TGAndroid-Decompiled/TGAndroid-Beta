package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y4c implements qz8 {
    public final TLRPC.TL_forumTopic a;
    public final z4c b;

    public y4c(z4c z4cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = z4cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void m() {
        c5c c5cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        c5cVar.Y(tL_forumTopic.id);
        gl.e3(new sdb(this, tL_forumTopic, (byte) 22), 300L);
    }

    @Override
    public final void e(cu7 cu7Var) {
    }
}
