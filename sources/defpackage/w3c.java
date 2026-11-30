package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w3c extends ka {
    public final TLRPC.TL_forumTopic c;

    public w3c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || w3c.class != obj.getClass()) {
            return false;
        }
        w3c w3cVar = (w3c) obj;
        if (this.a != w3cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = w3cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
