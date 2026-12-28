package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class yh implements RequestDelegate {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public yh(int i, v61 v61Var, dz0 dz0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = v61Var;
        this.e = dz0Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                nm.h3(new tf(tLObject, this.b, (v61) obj2, (dz0) obj, this.c, tL_error));
                return;
            case 1:
                nm.h3(new v00((bv0) obj2, (av0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                yd2 yd2Var = (yd2) obj2;
                xa7 xa7Var = (xa7) obj;
                if (tLObject != null) {
                    uhd uhdVar = (uhd) tLObject;
                    if (uhdVar.stories.size() > 0) {
                        storyItem = uhdVar.stories.get(0);
                    } else {
                        storyItem = null;
                    }
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    nm.h3(new kg7(yd2Var, xa7Var, this.c, storyItem2, (byte) 6));
                    return;
                }
                return;
            case 3:
                nm.h3(new v00((sy6) obj2, tLObject, this.b, (d8f) obj, this.c, (byte) 5));
                return;
            case 4:
                nm.h3(new tf((ec7) obj2, tL_error, tLObject, this.c, this.b, (tub) obj));
                return;
            case 5:
                gj7 gj7Var = (gj7) obj2;
                k9d k9dVar = (k9d) obj;
                if (i == gj7Var.u2) {
                    gj7Var.t2 = 0;
                    vcd vcdVar = (vcd) tLObject;
                    if (vcdVar != null && !vcdVar.dialogs.isEmpty()) {
                        gj7Var.getMessagesStorage().r1(k9dVar.users, k9dVar.chats, true, true);
                        ebd ebdVar = new ebd();
                        ebdVar.chats = vcdVar.chats;
                        ebdVar.users = vcdVar.users;
                        ebdVar.dialogs = vcdVar.dialogs;
                        ebdVar.messages = vcdVar.messages;
                        gj7Var.getMessagesStorage().i1(ebdVar, 2);
                        nm.h3(new kg7(gj7Var, k9dVar, vcdVar, this.c, (byte) 1));
                    } else {
                        nm.h3(new yg7(gj7Var, (byte) 0));
                    }
                    gj7Var.s2 = false;
                    return;
                }
                return;
            case 6:
                nm.h3(new xd7((v61) obj2, (dz0[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                nm.h3(new v00((deb) obj2, tLObject, this.b, (String) obj, this.c, (byte) 12));
                return;
        }
    }

    public yh(ec7 ec7Var, long j, int i, tub tubVar) {
        this.a = (byte) 4;
        this.d = ec7Var;
        this.c = j;
        this.b = i;
        this.e = tubVar;
    }

    public yh(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public yh(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
