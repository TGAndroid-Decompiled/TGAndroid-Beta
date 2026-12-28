package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zue extends la {
    public final TLRPC.TL_forumTopic c;

    public zue(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || zue.class != obj.getClass()) {
            return false;
        }
        zue zueVar = (zue) obj;
        if (this.a != zueVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = zueVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
