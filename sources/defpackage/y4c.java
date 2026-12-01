package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y4c extends ja {
    public final TLRPC.TL_forumTopic c;

    public y4c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || y4c.class != obj.getClass()) {
            return false;
        }
        y4c y4cVar = (y4c) obj;
        if (this.a != y4cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = y4cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
