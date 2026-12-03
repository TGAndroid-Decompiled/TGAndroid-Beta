package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w5c extends ka {
    public final TLRPC.TL_forumTopic c;

    public w5c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || w5c.class != obj.getClass()) {
            return false;
        }
        w5c w5cVar = (w5c) obj;
        if (this.a != w5cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = w5cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
