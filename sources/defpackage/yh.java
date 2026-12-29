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

    public yh(int i, w61 w61Var, dz0 dz0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = w61Var;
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
                nm.h3(new tf(tLObject, this.b, (w61) obj2, (dz0) obj, this.c, tL_error));
                return;
            case 1:
                nm.h3(new v00((bv0) obj2, (av0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                zd2 zd2Var = (zd2) obj2;
                dc7 dc7Var = (dc7) obj;
                if (tLObject != null) {
                    okd okdVar = (okd) tLObject;
                    if (okdVar.stories.size() > 0) {
                        storyItem = okdVar.stories.get(0);
                    } else {
                        storyItem = null;
                    }
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    nm.h3(new qh7(zd2Var, dc7Var, this.c, storyItem2, (byte) 6));
                    return;
                }
                return;
            case 3:
                nm.h3(new v00((zz6) obj2, tLObject, this.b, (ubf) obj, this.c, (byte) 5));
                return;
            case 4:
                nm.h3(new tf((kd7) obj2, tL_error, tLObject, this.c, this.b, (bxb) obj));
                return;
            case 5:
                mk7 mk7Var = (mk7) obj2;
                ecd ecdVar = (ecd) obj;
                if (i == mk7Var.u2) {
                    mk7Var.t2 = 0;
                    ofd ofdVar = (ofd) tLObject;
                    if (ofdVar != null && !ofdVar.dialogs.isEmpty()) {
                        mk7Var.getMessagesStorage().s1(ecdVar.users, ecdVar.chats, true, true);
                        ydd yddVar = new ydd();
                        yddVar.chats = ofdVar.chats;
                        yddVar.users = ofdVar.users;
                        yddVar.dialogs = ofdVar.dialogs;
                        yddVar.messages = ofdVar.messages;
                        mk7Var.getMessagesStorage().j1(yddVar, 2);
                        nm.h3(new qh7(mk7Var, ecdVar, ofdVar, this.c, (byte) 1));
                    } else {
                        nm.h3(new ei7(mk7Var, (byte) 0));
                    }
                    mk7Var.s2 = false;
                    return;
                }
                return;
            case 6:
                nm.h3(new v00((xm9) obj2, this.b, tLObject, (String) obj, this.c));
                return;
            case 7:
                nm.h3(new ef7((w61) obj2, (dz0[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                nm.h3(new v00((xfb) obj2, tLObject, this.b, (String) obj, this.c, (byte) 13));
                return;
        }
    }

    public yh(kd7 kd7Var, long j, int i, bxb bxbVar) {
        this.a = (byte) 4;
        this.d = kd7Var;
        this.c = j;
        this.b = i;
        this.e = bxbVar;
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
