package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zxe implements i59 {
    public final TLRPC.TL_forumTopic a;
    public final aye b;

    public zxe(aye ayeVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = ayeVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void k() {
        dye dyeVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        dyeVar.h0(tL_forumTopic.id);
        nm.i3(new lne(this, tL_forumTopic, (byte) 10), 300L);
    }

    @Override
    public final void i(qz7 qz7Var) {
    }
}
