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
public final class ydb implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public ydb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        ndc ndcVar = (ndc) this.c;
        long j = this.b;
        idc idcVar = (idc) this.d;
        synchronized (ndcVar) {
            ArrayList arrayList = (ArrayList) ndcVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(idcVar);
                if (arrayList.isEmpty()) {
                    ndcVar.J.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = ndcVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = idcVar.b;
        tL_messages_translateRichMessage.to_lang = ndc.E(idcVar.d);
        int sendRequest = ndcVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new pe7(ndcVar, idcVar, j, (byte) 21));
        synchronized (ndcVar) {
            idcVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        ndc ndcVar = (ndc) this.c;
        long j = this.b;
        hdc hdcVar = (hdc) this.d;
        synchronized (ndcVar) {
            ArrayList arrayList = (ArrayList) ndcVar.F.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(hdcVar);
                if (arrayList.isEmpty()) {
                    ndcVar.F.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = hdcVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            kdc kdcVar = (kdc) pair.first;
            kdc kdcVar2 = (kdc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = kdcVar.a;
            if (tL_textWithEntities != null && (kdcVar2 == null || kdcVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = kdcVar.b.size();
            if (kdcVar2 == null) {
                size = 0;
            } else {
                size = kdcVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = kdcVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = kdcVar.c;
            if (tL_textWithEntities2 != null && (kdcVar2 == null || kdcVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = ndc.E(hdcVar.e);
        int sendRequest = ndcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new pe7(ndcVar, hdcVar, j, (byte) 20));
        synchronized (ndcVar) {
            hdcVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                reb rebVar = (reb) this.c;
                long j2 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = rebVar.a;
                rebVar.C.remove(Long.valueOf(j2));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    xi7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j2));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    rebVar.i.k(gi3.n(peerStories.peer), peerStories);
                    if (X1 != null && (rebVar.N(X1) || X1.self)) {
                        rebVar.f(peerStories);
                        cfb cfbVar = rebVar.k;
                        cfbVar.b.a.b(new bfb(cfbVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = js8.o(j2, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    mf4.b(o.toString());
                    dv7.f(i).k(330, new Object[0]);
                    return;
                }
                return;
            case 1:
                qeb qebVar = (qeb) this.c;
                long j3 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                reb rebVar2 = qebVar.N;
                lt3 lt3Var = rebVar2.w;
                qebVar.d = true;
                pgb pgbVar = qebVar.c;
                if (pgbVar.w) {
                    lt3Var.b(pgbVar);
                }
                pgbVar.w = false;
                pgbVar.x = null;
                if (!pgbVar.b0) {
                    ArrayList arrayList = lt3Var.b;
                    if (!pgbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            pgb pgbVar2 = (pgb) obj;
                            if (pgbVar2.g && pgbVar2.f == storyItem.id) {
                                arrayList2.add(pgbVar2);
                            }
                        }
                        lt3Var.c(arrayList2);
                        lt3Var.e(pgbVar);
                        pgbVar.b = Utilities.b.nextLong();
                        kt3 kt3Var = new kt3(pgbVar);
                        pgbVar.g = true;
                        kt3Var.G = true;
                        pgbVar.e = j3;
                        kt3Var.I = j3;
                        int i3 = storyItem.id;
                        pgbVar.f = i3;
                        kt3Var.H = i3;
                        long j4 = storyItem.expire_date * 1000;
                        pgbVar.J = j4;
                        kt3Var.L = j4;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j5 = document.id;
                            pgbVar.H = j5;
                            kt3Var.J = j5;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j6 = photo.id;
                                pgbVar.I = j6;
                                kt3Var.K = j6;
                            }
                        }
                        arrayList.remove(pgbVar);
                        arrayList.add(0, pgbVar);
                        lt3Var.a(kt3Var);
                    }
                }
                if (!qebVar.b) {
                    rebVar2.R = false;
                    rebVar2.S = null;
                    return;
                }
                return;
            case 2:
                ((cfb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j7 = this.b;
                ml7 ml7Var = ((cfb) this.c).b;
                SQLiteDatabase sQLiteDatabase = ml7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j7 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    ml7Var.p(th, true);
                    return;
                }
            case 4:
                long j8 = this.b;
                ((View) this.d).invalidate();
                xi7.s1(((gfb) this.c).a).O1().g0(j8, false);
                return;
            case 5:
                ((fib) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                f7c f7cVar = (f7c) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                f7cVar.c.put(j9, 0);
                ArrayList l = f7cVar.l(j9);
                if (l != null) {
                    j = l.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    f7cVar.d.put(j9, 1);
                    f7cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j9, true).apply();
                }
                f7cVar.getNotificationCenter().k(325, Long.valueOf(j9), Boolean.FALSE);
                return;
            case 7:
                f7c f7cVar2 = (f7c) this.c;
                long j10 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                f7cVar2.n.delete(j10);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    f7cVar2.f.k(j10, arrayList4);
                    f7cVar2.h.put(j10, System.currentTimeMillis());
                    f7cVar2.getNotificationCenter().k(325, Long.valueOf(j10), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                f7c f7cVar3 = (f7c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j11 = this.b;
                wn6 wn6Var = f7cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    wn6 wn6Var2 = (wn6) f7cVar3.b.f(j11);
                    if (wn6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) wn6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            wn6Var.l(f7c.p(tL_forumTopic2.top_message, j11));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            wn6Var.k(f7c.p(i5, j11), tL_forumTopic2);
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
                    f7cVar3.y(j11, true);
                }
                if (arrayList6 != null) {
                    f7cVar3.v(j11, arrayList6, null);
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
                String str = wkc.a;
                b94 b94Var = ((w84) ((ooc) ((vec) this.c).c)).a;
                nc3 nc3Var = b94Var.s;
                ok U = nc3Var.U();
                nc3Var.V(U, 26, new n92(U, obj2, j12));
                if (b94Var.T == obj2) {
                    b94Var.m.e(26, new hu3((byte) 19));
                    return;
                }
                return;
            default:
                t7d t7dVar = (t7d) this.c;
                s7d s7dVar = (s7d) this.d;
                long j13 = this.b;
                if (((s7d) t7dVar.b) == s7dVar) {
                    q7d q7dVar = (q7d) t7dVar.d;
                    if (q7dVar != null) {
                        bm.r(q7dVar);
                        t7dVar.d = null;
                    }
                    synchronized (x7d.y) {
                        x7d x7dVar = x7d.A;
                        if (x7dVar != null) {
                            x7dVar.q();
                            x7d.A = null;
                        }
                    }
                    t7dVar.b = null;
                    s7dVar.c.run(j13);
                    t7dVar.q();
                    return;
                }
                return;
        }
    }

    public ydb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
