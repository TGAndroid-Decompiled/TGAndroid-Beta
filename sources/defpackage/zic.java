package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zic extends na {
    public final TLRPC.TL_forumTopic c;

    public zic(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zic.class == obj.getClass()) {
            zic zicVar = (zic) obj;
            int i = this.a;
            if (i == zicVar.a && i == 0 && this.c.id == zicVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
