package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
public final class wd2 {
    public final cw1 a;
    public final ArrayList b = new ArrayList(10);
    public final ArrayList c = new ArrayList(10);
    public final ArrayList d = new ArrayList(10);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public wd2(cw1 cw1Var) {
        this.a = cw1Var;
    }

    public final void a(lu1 lu1Var, int i, int i2, long j) {
        TL_stories.StoryItem storyItem;
        TL_stories.StoryItem storyItem2;
        TLRPC.MessageMedia messageMedia;
        final wd2 wd2Var = this;
        ArrayList G = lu1Var.G();
        cw1 cw1Var = wd2Var.a;
        if (!cw1Var.W7() && i >= 0 && i2 >= 0) {
            int i3 = lu1Var.K;
            int i4 = (i2 - i3) - 10;
            int i5 = (i - i3) + 10;
            if (i4 < 0) {
                i4 = 0;
            }
            if (i5 > G.size()) {
                i5 = G.size();
            }
            ArrayList arrayList = wd2Var.b;
            arrayList.clear();
            ArrayList arrayList2 = wd2Var.c;
            arrayList2.clear();
            ArrayList arrayList3 = wd2Var.d;
            arrayList3.clear();
            while (i4 < i5) {
                u87 u87Var = (u87) G.get(i4);
                if (cw1Var.m4 != u87Var && u87Var.f1() > 0 && ((u87Var.k.action == null || u87Var.z()) && j - u87Var.E > 15000)) {
                    u87Var.E = j;
                    arrayList.add(u87Var);
                }
                if (cw1Var.m4 != u87Var && u87Var.f1() > 0 && ((u87Var.r2() || ((messageMedia = u87Var.k.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (u87Var.k.media.extended_media.get(0) instanceof TLRPC.TL_messageExtendedMediaPreview))) && j - u87Var.F > 30000)) {
                    u87Var.F = j;
                    arrayList2.add(u87Var);
                }
                int i6 = u87Var.D;
                if (i6 == 23 || i6 == 24 || u87Var.k.replyStory != null) {
                    if (i6 != 23 && i6 != 24) {
                        storyItem2 = u87Var.k.replyStory;
                    } else {
                        storyItem2 = u87Var.k.media.storyItem;
                    }
                    if (storyItem2 != null && !(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && j - storyItem2.lastUpdateTime > 300000) {
                        storyItem2.lastUpdateTime = j;
                        arrayList3.add(u87Var);
                    }
                }
                i4++;
            }
            long a = cw1Var.a();
            if (!arrayList.isEmpty()) {
                TLRPC.TL_messages_getMessagesReactions tL_messages_getMessagesReactions = new TLRPC.TL_messages_getMessagesReactions();
                tL_messages_getMessagesReactions.peer = cw1Var.getMessagesController().j1(a);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    tL_messages_getMessagesReactions.id.add(Integer.valueOf(((u87) arrayList.get(i7)).f1()));
                }
                Integer valueOf = Integer.valueOf(cw1Var.getConnectionsManager().sendRequest(tL_messages_getMessagesReactions, new RequestDelegate(wd2Var) {
                    public final wd2 b;

                    {
                        this.b = wd2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        wd2 wd2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    wd2Var2.a.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    return;
                                }
                                return;
                            default:
                                if (tL_error == null) {
                                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                                    for (int i8 = 0; i8 < updates.updates.size(); i8++) {
                                        if (updates.updates.get(i8) instanceof TL_update.TL_updateMessageReactions) {
                                            ((TL_update.TL_updateMessageReactions) updates.updates.get(i8)).updateUnreadState = false;
                                        }
                                    }
                                    wd2Var2.a.getMessagesController().Z3(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                }));
                ArrayList arrayList4 = wd2Var.e;
                arrayList4.add(valueOf);
                if (arrayList4.size() > 5) {
                    cw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList4.remove(0)).intValue(), true);
                }
            }
            long a2 = cw1Var.a();
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList5 = wd2Var.f;
            if (!isEmpty) {
                TLRPC.TL_messages_getExtendedMedia tL_messages_getExtendedMedia = new TLRPC.TL_messages_getExtendedMedia();
                tL_messages_getExtendedMedia.peer = cw1Var.getMessagesController().j1(a2);
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    tL_messages_getExtendedMedia.id.add(Integer.valueOf(((u87) arrayList2.get(i8)).f1()));
                }
                arrayList5.add(Integer.valueOf(cw1Var.getConnectionsManager().sendRequest(tL_messages_getExtendedMedia, new RequestDelegate(wd2Var) {
                    public final wd2 b;

                    {
                        this.b = wd2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        wd2 wd2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    wd2Var2.a.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                                    return;
                                }
                                return;
                            default:
                                if (tL_error == null) {
                                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                                    for (int i82 = 0; i82 < updates.updates.size(); i82++) {
                                        if (updates.updates.get(i82) instanceof TL_update.TL_updateMessageReactions) {
                                            ((TL_update.TL_updateMessageReactions) updates.updates.get(i82)).updateUnreadState = false;
                                        }
                                    }
                                    wd2Var2.a.getMessagesController().Z3(updates, false);
                                    return;
                                }
                                return;
                        }
                    }
                })));
                if (arrayList5.size() > 10) {
                    cw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
            if (!arrayList3.isEmpty()) {
                int i9 = 0;
                while (i9 < arrayList3.size()) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    u87 u87Var2 = (u87) arrayList3.get(i9);
                    new TL_stories.TL_storyItem();
                    int i10 = u87Var2.D;
                    if (i10 != 23 && i10 != 24) {
                        TLRPC.Message message = u87Var2.k;
                        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                        if (messageReplyHeader != null) {
                            storyItem = message.replyStory;
                            storyItem.dialogId = vh3.n(messageReplyHeader.peer);
                        } else {
                            i9++;
                            wd2Var = this;
                        }
                    } else {
                        TLRPC.MessageMedia messageMedia2 = u87Var2.k.media;
                        TL_stories.StoryItem storyItem3 = messageMedia2.storyItem;
                        storyItem3.dialogId = messageMedia2.user_id;
                        storyItem = storyItem3;
                    }
                    long j2 = storyItem.dialogId;
                    tL_stories_getStoriesByID.peer = cw1Var.getMessagesController().j1(j2);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    arrayList5.add(Integer.valueOf(cw1Var.getConnectionsManager().sendRequest(tL_stories_getStoriesByID, new og(wd2Var, storyItem.id, u87Var2, j2, (byte) 2))));
                    i9++;
                    wd2Var = this;
                }
                if (arrayList5.size() > 10) {
                    cw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
        }
    }
}
