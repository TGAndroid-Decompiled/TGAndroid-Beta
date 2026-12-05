package defpackage;

import org.telegram.tgnet.TLRPC;
public final class x6c extends ka {
    public final TLRPC.TL_forumTopic c;

    public x6c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x6c.class == obj.getClass()) {
            x6c x6cVar = (x6c) obj;
            int i = this.a;
            if (i == x6cVar.a && i == 0 && this.c.id == x6cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
