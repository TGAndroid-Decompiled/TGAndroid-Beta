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
import org.telegram.tlgen.TLMethod_messages_translateRichMessage;
import org.telegram.tlgen.TLMethod_messages_translateText;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wya implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public wya(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        hqc hqcVar = (hqc) this.c;
        long j = this.b;
        cqc cqcVar = (cqc) this.d;
        synchronized (hqcVar) {
            ArrayList arrayList = (ArrayList) hqcVar.M.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(cqcVar);
                if (arrayList.isEmpty()) {
                    hqcVar.M.remove(Long.valueOf(j));
                }
            }
        }
        TLMethod_messages_translateRichMessage tLMethod_messages_translateRichMessage = new TLMethod_messages_translateRichMessage();
        tLMethod_messages_translateRichMessage.flags |= 1;
        tLMethod_messages_translateRichMessage.peer = hqcVar.getMessagesController().m1(j);
        tLMethod_messages_translateRichMessage.id = cqcVar.b;
        tLMethod_messages_translateRichMessage.to_lang = hqc.E(cqcVar.d);
        int sendRequest = hqcVar.getConnectionsManager().sendRequest(tLMethod_messages_translateRichMessage, new im7(hqcVar, cqcVar, j, (byte) 21));
        synchronized (hqcVar) {
            cqcVar.f = sendRequest;
        }
    }

    private final void b() {
        int size;
        hqc hqcVar = (hqc) this.c;
        long j = this.b;
        bqc bqcVar = (bqc) this.d;
        synchronized (hqcVar) {
            ArrayList arrayList = (ArrayList) hqcVar.I.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(bqcVar);
                if (arrayList.isEmpty()) {
                    hqcVar.I.remove(Long.valueOf(j));
                }
            }
        }
        TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
        tLMethod_messages_translateText.flags |= 2;
        ArrayList arrayList2 = bqcVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            eqc eqcVar = (eqc) pair.first;
            eqc eqcVar2 = (eqc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = eqcVar.a;
            if (tL_textWithEntities != null && (eqcVar2 == null || eqcVar2.a == null)) {
                tLMethod_messages_translateText.text.add(tL_textWithEntities);
            }
            int size3 = eqcVar.b.size();
            if (eqcVar2 == null) {
                size = 0;
            } else {
                size = eqcVar2.b.size();
            }
            if (size3 != size) {
                ArrayList arrayList3 = eqcVar.b;
                int size4 = arrayList3.size();
                int i2 = 0;
                while (i2 < size4) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tLMethod_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = eqcVar.c;
            if (tL_textWithEntities2 != null && (eqcVar2 == null || eqcVar2.c == null)) {
                tLMethod_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tLMethod_messages_translateText.to_lang = hqc.E(bqcVar.e);
        int sendRequest = hqcVar.getConnectionsManager().sendRequest(tLMethod_messages_translateText, new im7(hqcVar, bqcVar, j, (byte) 20));
        synchronized (hqcVar) {
            bqcVar.h = sendRequest;
        }
    }

    @Override
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((a2b) this.c).k1.presentFragment(yx1.ma(((fi7) this.d).i1(), this.b));
                return;
            case 1:
                meb mebVar = (meb) this.c;
                long j2 = this.b;
                ((l31) this.d).c(false);
                mebVar.z2((int) j2, mebVar.getContext(), true);
                return;
            case 2:
                meb mebVar2 = (meb) this.c;
                long j3 = this.b;
                Runnable runnable = (Runnable) this.d;
                mebVar2.z2((int) j3, mebVar2.getContext(), true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                long j4 = this.b;
                TL_stories.Boost boost = (TL_stories.Boost) this.d;
                i01 i01Var = ((i01[]) this.c)[0];
                if (i01Var != null) {
                    i01Var.dismiss();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(yx1.ma(boost.giveaway_msg_id, j4));
                    return;
                }
                return;
            case 4:
                ((imb) this.c).K1((TLRPC.TL_messages_emojiGroups) this.d, this.b);
                return;
            case 5:
                upb upbVar = (upb) this.c;
                long j5 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = upbVar.a;
                upbVar.C.remove(Long.valueOf(j5));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    pq7.v1(i).o4(tL_stories_peerStories.users, false);
                    TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j5));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    upbVar.i.k(km3.n(peerStories.peer), peerStories);
                    if (a2 != null && (upbVar.N(a2) || a2.self)) {
                        upbVar.f(peerStories);
                        fqb fqbVar = upbVar.k;
                        fqbVar.b.a.b(new eqb(fqbVar, peerStories, (byte) 1));
                    }
                    StringBuilder o = j19.o(j5, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    tk4.b(o.toString());
                    j38.f(i).k(334, new Object[0]);
                    return;
                }
                return;
            case 6:
                tpb tpbVar = (tpb) this.c;
                long j6 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                upb upbVar2 = tpbVar.Q;
                xx3 xx3Var = upbVar2.w;
                tpbVar.d = true;
                bsb bsbVar = tpbVar.c;
                if (bsbVar.w) {
                    xx3Var.b(bsbVar);
                }
                bsbVar.w = false;
                bsbVar.x = null;
                if (!bsbVar.b0) {
                    ArrayList arrayList = xx3Var.b;
                    if (!bsbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            bsb bsbVar2 = (bsb) obj;
                            if (bsbVar2.g && bsbVar2.f == storyItem.id) {
                                arrayList2.add(bsbVar2);
                            }
                        }
                        xx3Var.c(arrayList2);
                        xx3Var.e(bsbVar);
                        bsbVar.b = Utilities.b.nextLong();
                        wx3 wx3Var = new wx3(bsbVar);
                        bsbVar.g = true;
                        wx3Var.G = true;
                        bsbVar.e = j6;
                        wx3Var.I = j6;
                        int i3 = storyItem.id;
                        bsbVar.f = i3;
                        wx3Var.H = i3;
                        long j7 = storyItem.expire_date * 1000;
                        bsbVar.J = j7;
                        wx3Var.L = j7;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j8 = document.id;
                            bsbVar.H = j8;
                            wx3Var.J = j8;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j9 = photo.id;
                                bsbVar.I = j9;
                                wx3Var.K = j9;
                            }
                        }
                        arrayList.remove(bsbVar);
                        arrayList.add(0, bsbVar);
                        xx3Var.a(wx3Var);
                    }
                }
                if (!tpbVar.b) {
                    upbVar2.R = false;
                    upbVar2.S = null;
                    return;
                }
                return;
            case 7:
                ((fqb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 8:
                ArrayList arrayList3 = (ArrayList) this.d;
                long j10 = this.b;
                et7 et7Var = ((fqb) this.c).b;
                SQLiteDatabase sQLiteDatabase = et7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j10 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    et7Var.p(th, true);
                    return;
                }
            case 9:
                long j11 = this.b;
                ((View) this.d).invalidate();
                pq7.v1(((jqb) this.c).a).R1().g0(j11, false);
                return;
            case 10:
                ((rtb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 11:
                qjc qjcVar = (qjc) this.c;
                long j12 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                qjcVar.c.put(j12, 0);
                ArrayList m = qjcVar.m(j12);
                if (m != null) {
                    j = m.size();
                } else {
                    j = 0;
                }
                if (j >= tL_messages_savedDialogsNotModified.count) {
                    qjcVar.d.put(j12, 1);
                    qjcVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j12, true).apply();
                }
                qjcVar.getNotificationCenter().k(329, Long.valueOf(j12), Boolean.FALSE);
                return;
            case 12:
                qjc qjcVar2 = (qjc) this.c;
                long j13 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                qjcVar2.n.delete(j13);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    qjcVar2.f.k(j13, arrayList4);
                    qjcVar2.h.put(j13, System.currentTimeMillis());
                    qjcVar2.getNotificationCenter().k(329, Long.valueOf(j13), Boolean.FALSE);
                    return;
                }
                return;
            case 13:
                qjc qjcVar3 = (qjc) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j14 = this.b;
                mv6 mv6Var = qjcVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    mv6 mv6Var2 = (mv6) qjcVar3.b.f(j14);
                    if (mv6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) mv6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            mv6Var.l(qjc.q(tL_forumTopic2.top_message, j14));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            mv6Var.k(qjc.q(i5, j14), tL_forumTopic2);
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
                    qjcVar3.z(j14, true);
                }
                if (arrayList6 != null) {
                    qjcVar3.w(j14, arrayList6, null);
                    return;
                }
                return;
            case 14:
                a();
                return;
            case 15:
                b();
                return;
            case 16:
                ((VideoCapturerDevice) this.c).lambda$init$5(this.b, (String) this.d);
                return;
            case 17:
                ((VideoCapturerDevice) this.c).lambda$init$2(this.b, (Point) this.d);
                return;
            case 18:
                ((VideoFramesRewinder) this.c).lambda$new$1((ArrayList) this.d, this.b);
                return;
            case 19:
                Object obj2 = this.d;
                long j15 = this.b;
                String str = ayc.a;
                ae4 ae4Var = ((ud4) ((x2d) ((s8b) this.c).c)).a;
                nf3 nf3Var = ae4Var.s;
                pl U = nf3Var.U();
                nf3Var.V(U, 26, new lb2(U, obj2, j15));
                if (ae4Var.T == obj2) {
                    ae4Var.m.e(26, new hv3((byte) 23));
                    return;
                }
                return;
            default:
                omd omdVar = (omd) this.c;
                nmd nmdVar = (nmd) this.d;
                long j16 = this.b;
                if (((nmd) omdVar.c) == nmdVar) {
                    lmd lmdVar = (lmd) omdVar.e;
                    if (lmdVar != null) {
                        cn.r(lmdVar);
                        omdVar.e = null;
                    }
                    synchronized (smd.y) {
                        smd smdVar = smd.A;
                        if (smdVar != null) {
                            smdVar.q();
                            smd.A = null;
                        }
                    }
                    omdVar.c = null;
                    nmdVar.c.run(j16);
                    omdVar.o();
                    return;
                }
                return;
        }
    }

    public wya(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
