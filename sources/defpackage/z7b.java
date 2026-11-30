package defpackage;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class z7b implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public z7b(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        r7c r7cVar = (r7c) this.c;
        long j = this.b;
        m7c m7cVar = (m7c) this.d;
        synchronized (r7cVar) {
            ArrayList arrayList = (ArrayList) r7cVar.I.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(m7cVar);
                if (arrayList.isEmpty()) {
                    r7cVar.I.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = r7cVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = m7cVar.b;
        tL_messages_translateRichMessage.to_lang = r7c.D(m7cVar.d);
        int sendRequest = r7cVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new w97(r7cVar, m7cVar, j, (byte) 21));
        synchronized (r7cVar) {
            m7cVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        r7c r7cVar = (r7c) this.c;
        long j = this.b;
        l7c l7cVar = (l7c) this.d;
        synchronized (r7cVar) {
            ArrayList arrayList = (ArrayList) r7cVar.E.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(l7cVar);
                if (arrayList.isEmpty()) {
                    r7cVar.E.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = l7cVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            o7c o7cVar = (o7c) pair.first;
            o7c o7cVar2 = (o7c) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = o7cVar.a;
            if (tL_textWithEntities != null && (o7cVar2 == null || o7cVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = o7cVar.b.size();
            if (o7cVar2 == null) {
                size = 0;
            } else {
                size = o7cVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = o7cVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = o7cVar.c;
            if (tL_textWithEntities2 != null && (o7cVar2 == null || o7cVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = r7c.D(l7cVar.e);
        int sendRequest = r7cVar.getConnectionsManager().sendRequest(tL_messages_translateText, new w97(r7cVar, l7cVar, j, (byte) 20));
        synchronized (r7cVar) {
            l7cVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                s8b s8bVar = (s8b) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = s8bVar.a;
                s8bVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    ce7.s1(i).j4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    s8bVar.i.k(fg3.n(peerStories.peer), peerStories);
                    if (X1 != null && (s8bVar.N(X1) || X1.self)) {
                        s8bVar.f(peerStories);
                        d9b d9bVar = s8bVar.k;
                        d9bVar.b.a.c(new c9b(d9bVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = km8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    yc4.b(o.toString());
                    ep7.f(i).k(328, new Object[0]);
                    return;
                }
                return;
            case 1:
                r8b r8bVar = (r8b) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                s8b s8bVar2 = r8bVar.N;
                kr3 kr3Var = s8bVar2.w;
                r8bVar.d = true;
                rab rabVar = r8bVar.c;
                if (rabVar.w) {
                    kr3Var.b(rabVar);
                }
                rabVar.w = false;
                rabVar.x = null;
                if (!rabVar.b0) {
                    ArrayList arrayList = kr3Var.b;
                    if (!rabVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            rab rabVar2 = (rab) obj;
                            if (rabVar2.g && rabVar2.f == storyItem.id) {
                                arrayList2.add(rabVar2);
                            }
                        }
                        kr3Var.c(arrayList2);
                        kr3Var.e(rabVar);
                        rabVar.b = Utilities.b.nextLong();
                        jr3 jr3Var = new jr3(rabVar);
                        rabVar.g = true;
                        jr3Var.G = true;
                        rabVar.e = j3;
                        jr3Var.I = j3;
                        int i3 = storyItem.id;
                        rabVar.f = i3;
                        jr3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        rabVar.J = j4;
                        jr3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            rabVar.H = j5;
                            jr3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                rabVar.I = j6;
                                jr3Var.K = j6;
                            }
                        }
                        arrayList.remove(rabVar);
                        arrayList.add(0, rabVar);
                        kr3Var.a(jr3Var);
                    }
                }
                if (!r8bVar.b) {
                    s8bVar2.R = false;
                    s8bVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((d9b) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                rg7 rg7Var = ((d9b) this.c).b;
                SQLiteDatabase sQLiteDatabase = rg7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    rg7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                ce7.s1(((h9b) this.c).a).O1().g0(j8, false);
                return;
            case 5:
                ((jcb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                h1c h1cVar = (h1c) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                h1cVar.c.put(j9, 0);
                ArrayList l = h1cVar.l(j9);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    h1cVar.d.put(j9, 1);
                    h1cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                h1cVar.getNotificationCenter().k(323, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                h1c h1cVar2 = (h1c) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                h1cVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    h1cVar2.f.k(j10, arrayList4);
                    h1cVar2.h.put(j10, System.currentTimeMillis());
                    h1cVar2.getNotificationCenter().k(323, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                h1c h1cVar3 = (h1c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                ej6 ej6Var = h1cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    ej6 ej6Var2 = (ej6) h1cVar3.b.f(j11);
                    if (ej6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) ej6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            ej6Var.l(h1c.p(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            ej6Var.k(h1c.p(i5, j11), tL_forumTopic2);
                            z = true;
                        } else if (tL_forumTopic.top_message == -1 || tL_forumTopic.topMessage == null) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(tL_forumTopic);
                        }
                    }
                }
                if (z) {
                    h1cVar3.y(j11, true);
                }
                if (arrayList6 != null) {
                    h1cVar3.v(j11, arrayList6, null);
                    return;
                }
                return;
            case 9:
                a();
                return;
            case 10:
                b();
                return;
            case 11:
                ((VideoCapturerDevice) this.c).lambda$init$5(this.b, (String) this.d);
                return;
            case 12:
                ((VideoCapturerDevice) this.c).lambda$init$2(this.b, (Point) this.d);
                return;
            case 13:
                ((VideoFramesRewinder) this.c).lambda$new$1((ArrayList) this.d, this.b);
                return;
            case 14:
                Object obj2 = this.d;
                long j12 = this.b;
                String str = xec.a;
                b74 b74Var = ((w64) ((mic) ((z9b) this.c).c)).a;
                na3 na3Var = b74Var.s;
                tj U = na3Var.U();
                na3Var.V(U, 26, new w72(U, obj2, j12));
                if (b74Var.T == obj2) {
                    b74Var.m.e(26, new bv3((byte) 17));
                    return;
                }
                return;
            default:
                i1d i1dVar = (i1d) this.c;
                h1d h1dVar = (h1d) this.d;
                long j13 = this.b;
                if (((h1d) i1dVar.c) == h1dVar) {
                    f1d f1dVar = (f1d) i1dVar.e;
                    if (f1dVar != null) {
                        gl.r(f1dVar);
                        i1dVar.e = null;
                    }
                    synchronized (m1d.y) {
                        m1d m1dVar = m1d.A;
                        if (m1dVar != null) {
                            m1dVar.q();
                            m1d.A = null;
                        }
                    }
                    i1dVar.c = null;
                    h1dVar.c.run(j13);
                    i1dVar.L();
                    return;
                }
                return;
        }
    }

    public z7b(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
