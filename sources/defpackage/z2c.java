package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z2c extends ka {
    public final TLRPC.TL_forumTopic c;

    public z2c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || z2c.class != obj.getClass()) {
            return false;
        }
        z2c z2cVar = (z2c) obj;
        if (this.a != z2cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = z2cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
