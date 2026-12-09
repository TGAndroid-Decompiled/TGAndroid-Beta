package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.StickersActivity;
public final class wx9 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public wx9(nma nmaVar, TLObject tLObject, Context context) {
        this.a = (byte) 25;
        this.b = nmaVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        int i;
        int indexOf;
        int K;
        TLRPC.Message message;
        int i2 = 0;
        r8 = false;
        boolean z = false;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                cy9 cy9Var = (cy9) this.b;
                cy9Var.a0 = (String) this.c;
                cy9Var.N();
                return;
            case 1:
                ArrayList arrayList = (ArrayList) this.c;
                cy9 cy9Var2 = ((by9) this.b).a;
                if (!cy9Var2.w) {
                    if (arrayList.isEmpty()) {
                        cy9Var2.C(true);
                        return;
                    } else if (cy9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant = new TLRPC.TL_groupCallParticipant();
                        cy9Var2.y = tL_groupCallParticipant;
                        tL_groupCallParticipant.peer = xi7.s1(cy9Var2.e).y1(cy9Var2.b);
                        cy9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup.semantics = "SIM";
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            tL_groupCallParticipantVideoSourceGroup.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj).channel));
                        }
                        cy9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup);
                        TLRPC.GroupCallParticipant groupCallParticipant = cy9Var2.y;
                        groupCallParticipant.video.endpoint = "unified";
                        groupCallParticipant.videoEndpoint = "unified";
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                jy9 jy9Var = (jy9) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!jy9Var.w && jy9Var.P) {
                    mf4.b("[LivePlayer] rejoin failed: " + tL_error.text);
                    jy9Var.K();
                    return;
                }
                return;
            case 3:
                ArrayList arrayList2 = (ArrayList) this.c;
                jy9 jy9Var2 = ((hy9) this.b).a;
                if (!jy9Var2.w) {
                    if (arrayList2.isEmpty()) {
                        jy9Var2.C(true);
                        return;
                    }
                    jy9Var2.C(false);
                    if (jy9Var2.y == null) {
                        TLRPC.TL_groupCallParticipant tL_groupCallParticipant2 = new TLRPC.TL_groupCallParticipant();
                        jy9Var2.y = tL_groupCallParticipant2;
                        tL_groupCallParticipant2.peer = xi7.s1(jy9Var2.e).y1(jy9Var2.b);
                        jy9Var2.y.video = new TLRPC.TL_groupCallParticipantVideo();
                        TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup2 = new TLRPC.TL_groupCallParticipantVideoSourceGroup();
                        tL_groupCallParticipantVideoSourceGroup2.semantics = "SIM";
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj2 = arrayList2.get(i4);
                            i4++;
                            tL_groupCallParticipantVideoSourceGroup2.sources.add(Integer.valueOf(((TL_phone.TL_groupCallStreamChannel) obj2).channel));
                        }
                        jy9Var2.y.video.source_groups.add(tL_groupCallParticipantVideoSourceGroup2);
                        TLRPC.GroupCallParticipant groupCallParticipant2 = jy9Var2.y;
                        groupCallParticipant2.video.endpoint = "unified";
                        groupCallParticipant2.videoEndpoint = "unified";
                        return;
                    }
                    return;
                }
                return;
            case 4:
                k1a k1aVar = (k1a) this.b;
                try {
                    SQLitePreparedStatement executeFast = ((ml7) this.c).b.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                bm.f3(new i1a(k1aVar, (byte) 0));
                return;
            case 5:
                i3a i3aVar = (i3a) this.b;
                String str = (String) this.c;
                i3aVar.J = str;
                if (i3aVar.r) {
                    i3aVar.f.g(str, true, false, i3aVar.s, i3aVar.w, i3aVar.y, i3aVar.x, -1, 1);
                }
                int i5 = njc.t0;
                ArrayList arrayList3 = new ArrayList(sx2.r(i5).f0);
                i3aVar.E = true;
                int i6 = i3aVar.G;
                i3aVar.G = i6 + 1;
                i3aVar.F = i6;
                i3aVar.f();
                Utilities.g.b(new q01(i3aVar, str, i6, arrayList3, i5, (byte) 8));
                return;
            case 6:
                ArrayList arrayList4 = (ArrayList) this.c;
                int i7 = ((p3a) this.b).m;
                try {
                    ml7.a0(i7).b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = ml7.a0(i7).b.executeFast("REPLACE INTO hashtag_recent_v2 VALUES(?, ?)");
                    while (true) {
                        if (i3 < arrayList4.size() && i3 != 100) {
                            n3a n3aVar = (n3a) arrayList4.get(i3);
                            executeFast2.requery();
                            executeFast2.bindString(1, n3aVar.a);
                            executeFast2.bindInteger(2, n3aVar.b);
                            executeFast2.step();
                            i3++;
                        }
                    }
                    executeFast2.dispose();
                    if (arrayList4.size() > 100) {
                        SQLitePreparedStatement executeFast3 = ml7.a0(i7).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE id = ?");
                        for (i = 100; i < arrayList4.size(); i++) {
                            executeFast3.requery();
                            executeFast3.bindString(1, ((n3a) arrayList4.get(i)).a);
                            executeFast3.step();
                        }
                        executeFast3.dispose();
                    }
                    ml7.a0(i7).b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 7:
                d5a d5aVar = (d5a) this.b;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.c;
                ArrayList arrayList5 = d5aVar.L;
                if (!arrayList5.isEmpty() && (indexOf = arrayList5.indexOf(tL_sponsoredPeer)) >= 0 && (K = d5aVar.K()) < d5aVar.b()) {
                    arrayList5.remove(indexOf);
                    d5aVar.s(K + 1 + indexOf);
                    int size3 = d5aVar.k0.e.size();
                    int size4 = arrayList5.size();
                    if (d5aVar.H0) {
                        size3 = Math.min(3, size3);
                    }
                    if (size4 + size3 <= 0) {
                        d5aVar.s(K);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((d5a) this.b).S();
                m41.b0((bm3) this.c).c(kh6.M0(2131754481, null)).j();
                return;
            case 9:
                t5a t5aVar = (t5a) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.c;
                message2.send_state = 2;
                t5aVar.getNotificationCenter().k(23, Integer.valueOf(message2.id));
                t5aVar.getSendMessagesHelper().c0(message2.id);
                t5aVar.getSendMessagesHelper().h0(message2.id, false);
                return;
            case 10:
                ((SecretMediaViewer) this.b).L = false;
                ((el8) this.c).a.v0(false, true);
                return;
            case 11:
                ((SecretMediaViewer) ((dq4) this.b).c).i((File) this.c);
                return;
            case 12:
                ((p6a) this.b).sendAccessibilityEvent((View) this.c, 4);
                return;
            case 13:
                m9a m9aVar = (m9a) this.b;
                m9aVar.v(null, false, false);
                ((e) this.c).presentFragment(new StickersActivity(5, m9aVar.M0));
                b9a b9aVar = m9aVar.V1;
                if (b9aVar != null) {
                    b9aVar.run();
                    return;
                }
                return;
            case 14:
                q9a q9aVar = (q9a) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList6 = q9aVar.T1;
                q9aVar.l2 = false;
                q9aVar.k2 = false;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    xi7.s1(q9aVar.a).k4(messages_messages.users, false);
                    xi7.s1(q9aVar.a).d4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList7 = messages_messages.messages;
                    int size5 = arrayList7.size();
                    int i8 = 0;
                    while (i8 < size5) {
                        TLRPC.Message message3 = arrayList7.get(i8);
                        i8++;
                        arrayList6.add(new pa7(q9aVar.a, message3, false, true));
                    }
                    if ((messages_messages instanceof TLRPC.TL_messages_messagesSlice) && arrayList6.size() < messages_messages.count) {
                        z = true;
                    }
                    q9aVar.j2 = z;
                    q9aVar.i2 = messages_messages.next_rate;
                } else {
                    q9aVar.j2 = false;
                    q9aVar.i2 = 0;
                }
                q9aVar.f2.O(true);
                return;
            case 15:
                q9a q9aVar2 = (q9a) this.b;
                q9aVar2.A2 = false;
                q9aVar2.S1.addAll((ArrayList) this.c);
                q9aVar2.f2.O(true);
                return;
            case 16:
                kba kbaVar = (kba) this.b;
                kbaVar.f = null;
                xba xbaVar = kbaVar.h;
                xbaVar.R = false;
                xbaVar.P.c = ((String) this.c).toLowerCase();
                xbaVar.e();
                return;
            case 17:
                TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) this.c;
                ((qfa) this.b).getMessagesController().X3(tL_updateShortSentMessage.pts, tL_updateShortSentMessage.date, tL_updateShortSentMessage.pts_count);
                return;
            case 18:
                qfa qfaVar = (qfa) this.b;
                pa7 pa7Var = (pa7) this.c;
                if (pa7Var != null && (message = pa7Var.k) != null) {
                    message.reqId = 0;
                    if (message.send_state == 3) {
                        message.send_state = 0;
                        qfaVar.getNotificationCenter().k(52, Long.valueOf(pa7.B0(pa7Var.k)), bh4.t(pa7Var));
                        return;
                    }
                    return;
                }
                return;
            case 19:
                hfa hfaVar = ((ffa) this.b).b;
                HashSet hashSet = hfaVar.c;
                hashSet.remove((String) this.c);
                qfa qfaVar2 = hfaVar.q;
                qfaVar2.getNotificationCenter().k(113, Long.valueOf(hfaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = hfaVar.g;
                    tL_messages_startHistoryImport.import_id = hfaVar.k;
                    qfaVar2.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new gfa(hfaVar, tL_messages_startHistoryImport));
                    return;
                }
                return;
            case 20:
                lfa lfaVar = (lfa) this.b;
                HashMap hashMap = lfaVar.a;
                hashMap.remove((String) this.c);
                lfaVar.o.getNotificationCenter().k(114, lfaVar.e);
                if (hashMap.isEmpty()) {
                    lfaVar.b();
                    return;
                }
                return;
            case 21:
                aga agaVar = (aga) this.b;
                kw1 kw1Var = (kw1) this.c;
                if (kw1Var != null) {
                    kw1Var.presentFragment(new PremiumPreviewFragment(0, "select_sender"));
                    agaVar.dismiss();
                    return;
                }
                return;
            case 22:
                ((WindowManager) this.c).removeView(((aga) this.b).C);
                return;
            case 23:
                bm.g((String) this.c);
                m41.b0((tja) this.b).k(false).j();
                return;
            case 24:
                ((tja) this.b).g0((TLRPC.TL_attachMenuBot) this.c);
                return;
            case 25:
                nma nmaVar = (nma) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    nmaVar.b2 = (TLRPC.TL_exportedMessageLink) tLObject2;
                    nmaVar.Q0();
                    if (nmaVar.d2) {
                        nmaVar.A0();
                    }
                }
                nmaVar.c2 = false;
                return;
            case 26:
                eqa eqaVar = (eqa) this.b;
                mz8 mz8Var = (mz8) this.c;
                eqaVar.G = null;
                eqaVar.H = null;
                mz8Var.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(220L).setListener(new h39(mz8Var, (byte) 20)).start();
                return;
            case 27:
                j5b j5bVar = (j5b) this.b;
                j5bVar.e = !j5bVar.e;
                ((Runnable[]) this.c)[0].run();
                j5bVar.k(true);
                return;
            case 28:
                leb lebVar = (leb) this.c;
                koa koaVar = ((kra) this.b).c0;
                if (koaVar != null) {
                    int i9 = lebVar.a;
                    koaVar.b.e(i9, koaVar.d.i(i9));
                    return;
                }
                return;
            default:
                m41.b0(((vpa) this.b).f.y1).Q(2131623990, 36, kh6.a0(null, null, 2131742327, ((TLRPC.Chat) this.c).title)).k(true);
                return;
        }
    }

    public wx9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
