package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z3e extends na {
    public final TLRPC.TL_forumTopic c;

    public z3e(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || z3e.class != obj.getClass()) {
            return false;
        }
        z3e z3eVar = (z3e) obj;
        if (this.a != z3eVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = z3eVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
