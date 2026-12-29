package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class zd2 {
    public final yv1 a;
    public final ArrayList b = new ArrayList(10);
    public final ArrayList c = new ArrayList(10);
    public final ArrayList d = new ArrayList(10);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public zd2(yv1 yv1Var) {
        this.a = yv1Var;
    }

    public final void a(lu1 lu1Var, int i, int i2, long j) {
        TL_stories.StoryItem storyItem;
        TL_stories.StoryItem storyItem2;
        TLRPC.MessageMedia messageMedia;
        final zd2 zd2Var = this;
        ArrayList G = lu1Var.G();
        yv1 yv1Var = zd2Var.a;
        if (!yv1Var.f8() && i >= 0 && i2 >= 0) {
            int i3 = lu1Var.N;
            int i4 = (i2 - i3) - 10;
            int i5 = (i - i3) + 10;
            if (i4 < 0) {
                i4 = 0;
            }
            if (i5 > G.size()) {
                i5 = G.size();
            }
            ArrayList arrayList = zd2Var.b;
            arrayList.clear();
            ArrayList arrayList2 = zd2Var.c;
            arrayList2.clear();
            ArrayList arrayList3 = zd2Var.d;
            arrayList3.clear();
            while (i4 < i5) {
                dc7 dc7Var = (dc7) G.get(i4);
                if (yv1Var.q4 != dc7Var && dc7Var.j1() > 0 && ((dc7Var.k.action == null || dc7Var.z()) && j - dc7Var.E > 15000)) {
                    dc7Var.E = j;
                    arrayList.add(dc7Var);
                }
                if (yv1Var.q4 != dc7Var && dc7Var.j1() > 0 && ((dc7Var.B2() || ((messageMedia = dc7Var.k.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) && !messageMedia.extended_media.isEmpty() && (dc7Var.k.media.extended_media.get(0) instanceof yhc))) && j - dc7Var.F > 30000)) {
                    dc7Var.F = j;
                    arrayList2.add(dc7Var);
                }
                int i6 = dc7Var.D;
                if (i6 == 23 || i6 == 24 || dc7Var.k.replyStory != null) {
                    if (i6 != 23 && i6 != 24) {
                        storyItem2 = dc7Var.k.replyStory;
                    } else {
                        storyItem2 = dc7Var.k.media.storyItem;
                    }
                    if (storyItem2 != null && !(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && j - storyItem2.lastUpdateTime > 300000) {
                        storyItem2.lastUpdateTime = j;
                        arrayList3.add(dc7Var);
                    }
                }
                i4++;
            }
            long a = yv1Var.a();
            if (!arrayList.isEmpty()) {
                ?? tLMethod = new TLMethod();
                tLMethod.id = new ArrayList<>();
                tLMethod.peer = yv1Var.getMessagesController().n1(a);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    tLMethod.id.add(Integer.valueOf(((dc7) arrayList.get(i7)).j1()));
                }
                Integer valueOf = Integer.valueOf(yv1Var.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate(zd2Var) {
                    public final zd2 b;

                    {
                        this.b = zd2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        zd2 zd2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    zd2Var2.a.getMessagesController().d4((y1d) tLObject, false);
                                    return;
                                }
                                return;
                            default:
                                if (tL_error == null) {
                                    y1d y1dVar = (y1d) tLObject;
                                    for (int i8 = 0; i8 < y1dVar.updates.size(); i8++) {
                                        if (y1dVar.updates.get(i8) instanceof qyc) {
                                            ((qyc) y1dVar.updates.get(i8)).updateUnreadState = false;
                                        }
                                    }
                                    zd2Var2.a.getMessagesController().d4(y1dVar, false);
                                    return;
                                }
                                return;
                        }
                    }
                }));
                ArrayList arrayList4 = zd2Var.e;
                arrayList4.add(valueOf);
                if (arrayList4.size() > 5) {
                    yv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList4.remove(0)).intValue(), true);
                }
            }
            long a2 = yv1Var.a();
            boolean isEmpty = arrayList2.isEmpty();
            ArrayList arrayList5 = zd2Var.f;
            if (!isEmpty) {
                h1e h1eVar = new h1e();
                h1eVar.peer = yv1Var.getMessagesController().n1(a2);
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    h1eVar.id.add(Integer.valueOf(((dc7) arrayList2.get(i8)).j1()));
                }
                arrayList5.add(Integer.valueOf(yv1Var.getConnectionsManager().sendRequest(h1eVar, new RequestDelegate(zd2Var) {
                    public final zd2 b;

                    {
                        this.b = zd2Var;
                    }

                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        byte b = r2;
                        zd2 zd2Var2 = this.b;
                        switch (b) {
                            case 0:
                                if (tL_error == null) {
                                    zd2Var2.a.getMessagesController().d4((y1d) tLObject, false);
                                    return;
                                }
                                return;
                            default:
                                if (tL_error == null) {
                                    y1d y1dVar = (y1d) tLObject;
                                    for (int i82 = 0; i82 < y1dVar.updates.size(); i82++) {
                                        if (y1dVar.updates.get(i82) instanceof qyc) {
                                            ((qyc) y1dVar.updates.get(i82)).updateUnreadState = false;
                                        }
                                    }
                                    zd2Var2.a.getMessagesController().d4(y1dVar, false);
                                    return;
                                }
                                return;
                        }
                    }
                })));
                if (arrayList5.size() > 10) {
                    yv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
            if (!arrayList3.isEmpty()) {
                int i9 = 0;
                while (i9 < arrayList3.size()) {
                    kde kdeVar = new kde();
                    dc7 dc7Var2 = (dc7) arrayList3.get(i9);
                    new TL_stories.TL_storyItem();
                    int i10 = dc7Var2.D;
                    if (i10 != 23 && i10 != 24) {
                        TLRPC.Message message = dc7Var2.k;
                        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                        if (messageReplyHeader != null) {
                            storyItem = message.replyStory;
                            storyItem.dialogId = gj3.n(messageReplyHeader.peer);
                        } else {
                            i9++;
                            zd2Var = this;
                        }
                    } else {
                        TLRPC.MessageMedia messageMedia2 = dc7Var2.k.media;
                        TL_stories.StoryItem storyItem3 = messageMedia2.storyItem;
                        storyItem3.dialogId = messageMedia2.user_id;
                        storyItem = storyItem3;
                    }
                    long j2 = storyItem.dialogId;
                    kdeVar.peer = yv1Var.getMessagesController().n1(j2);
                    kdeVar.id.add(Integer.valueOf(storyItem.id));
                    arrayList5.add(Integer.valueOf(yv1Var.getConnectionsManager().sendRequest(kdeVar, new yh(zd2Var, storyItem.id, dc7Var2, j2, (byte) 2))));
                    i9++;
                    zd2Var = this;
                }
                if (arrayList5.size() > 10) {
                    yv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList5.remove(0)).intValue(), false);
                }
            }
        }
    }
}
