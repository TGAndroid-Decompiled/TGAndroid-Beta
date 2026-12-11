package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class zg implements RequestDelegate {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public zg(int i, l61 l61Var, vy0 vy0Var, long j) {
        this.a = (byte) 0;
        this.b = i;
        this.d = l61Var;
        this.e = vy0Var;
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
                am.f3(new af(tLObject, this.b, (l61) obj2, (vy0) obj, this.c, tL_error));
                return;
            case 1:
                am.f3(new f00((tu0) obj2, (su0) obj, this.b, tLObject, this.c, (byte) 2));
                return;
            case 2:
                de2 de2Var = (de2) obj2;
                ca7 ca7Var = (ca7) obj;
                if (tLObject != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
                    if (tL_stories_stories.stories.size() > 0) {
                        storyItem = tL_stories_stories.stories.get(0);
                    } else {
                        storyItem = null;
                    }
                    if (storyItem == null) {
                        storyItem = new TL_stories.TL_storyItemDeleted();
                    }
                    TL_stories.StoryItem storyItem2 = storyItem;
                    storyItem2.lastUpdateTime = System.currentTimeMillis();
                    storyItem2.id = i;
                    am.f3(new rf7(de2Var, ca7Var, this.c, storyItem2, (byte) 6));
                    return;
                }
                return;
            case 3:
                am.f3(new f00((rx6) obj2, tLObject, this.b, (xkc) obj, this.c, (byte) 5));
                return;
            case 4:
                am.f3(new af((nb7) obj2, tL_error, tLObject, this.c, this.b, (TLRPC.Chat) obj));
                return;
            case 5:
                li7 li7Var = (li7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                if (i == li7Var.r2) {
                    li7Var.q2 = 0;
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (tL_messages_peerDialogs != null && !tL_messages_peerDialogs.dialogs.isEmpty()) {
                        li7Var.getMessagesStorage().o1(tL_help_promoData.users, tL_help_promoData.chats, true, true);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.chats = tL_messages_peerDialogs.chats;
                        tL_messages_dialogs.users = tL_messages_peerDialogs.users;
                        tL_messages_dialogs.dialogs = tL_messages_peerDialogs.dialogs;
                        tL_messages_dialogs.messages = tL_messages_peerDialogs.messages;
                        li7Var.getMessagesStorage().f1(tL_messages_dialogs, 2);
                        am.f3(new rf7(li7Var, tL_help_promoData, tL_messages_peerDialogs, this.c, (byte) 1));
                    } else {
                        am.f3(new xf7(li7Var, (byte) 1));
                    }
                    li7Var.p2 = false;
                    return;
                }
                return;
            case 6:
                am.f3(new gd7((l61) obj2, (vy0[]) obj, this.b, this.c, (byte) 18));
                return;
            default:
                am.f3(new f00((meb) obj2, tLObject, this.b, (String) obj, this.c, (byte) 13));
                return;
        }
    }

    public zg(nb7 nb7Var, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 4;
        this.d = nb7Var;
        this.c = j;
        this.b = i;
        this.e = chat;
    }

    public zg(Object obj, int i, Object obj2, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = j;
    }

    public zg(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = j;
    }
}
