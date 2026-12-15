package defpackage;

import org.telegram.tgnet.TLRPC;
public final class x9c extends na {
    public final TLRPC.TL_forumTopic c;

    public x9c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || x9c.class != obj.getClass()) {
            return false;
        }
        x9c x9cVar = (x9c) obj;
        if (this.a != x9cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = x9cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
