package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class x0c implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public x0c(d9c d9cVar, ArrayList arrayList, uc ucVar) {
        this.a = (byte) 5;
        this.b = d9cVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        long j;
        TLObject b2;
        TLObject b22;
        int i = 2;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ul.g(k97.h0(((TLRPC.TodoItem) this.c).title, false));
                ((f1c) this.b).b(true);
                return;
            case 1:
                l6c l6cVar = (l6c) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    fk7 fk7Var = (fk7) arrayList.get(i3);
                    long j2 = -fk7Var.a;
                    qm6 qm6Var = (qm6) l6cVar.b.f(j2);
                    if (qm6Var != null) {
                        qm6Var.l(fk7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) l6cVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                break;
                            }
                            if (l6cVar.getMessagesController().B2(fk7Var.a)) {
                                j = ai3.n(((TLRPC.TL_forumTopic) arrayList2.get(i4)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i4)).id;
                            }
                            if (j == fk7Var.b) {
                                arrayList2.remove(i4);
                                l6cVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(fk7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    l6cVar.y(((Long) it.next()).longValue(), true);
                }
                return;
            case 2:
                Bundle bundle = new Bundle();
                l7c l7cVar = ((t6c) this.b).b;
                bundle.putLong("dialog_id", -l7cVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) this.c).id);
                l7cVar.presentFragment(new a29(bundle, null));
                return;
            case 3:
                h7c h7cVar = (h7c) this.b;
                String str = (String) this.c;
                ArrayList arrayList3 = h7cVar.f0;
                l7c l7cVar2 = h7cVar.w0;
                String lowerCase = str.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i5 = 0;
                while (true) {
                    ArrayList arrayList5 = l7cVar2.b;
                    if (i5 < arrayList5.size()) {
                        if (((e7c) arrayList5.get(i5)).c != null && ((e7c) arrayList5.get(i5)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((e7c) arrayList5.get(i5)).c);
                            ((e7c) arrayList5.get(i5)).c.searchQuery = lowerCase;
                        }
                        i5++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        h7cVar.N();
                        if (!arrayList3.isEmpty()) {
                            h7cVar.o0 = false;
                            h7cVar.r0.b(0);
                        }
                        h7cVar.L(str);
                        return;
                    }
                }
                break;
            case 4:
                r7c r7cVar = ((n7c) this.b).b.a;
                r7cVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) this.c).id));
                r7cVar.a0();
                return;
            case 5:
                d9c d9cVar = (d9c) this.b;
                qh7.s1(d9cVar.e).j4.d((ArrayList) this.c, -d9cVar.f);
                return;
            case 6:
                qh7.s1(((d9c) this.b).e).e3(0, ((TLRPC.Updates) this.c).chats.get(0).id, true);
                return;
            case 7:
                kd2 kd2Var = (kd2) this.b;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) this.c;
                if (kd2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    kd2Var.X(i);
                    return;
                }
                return;
            case 8:
                yt7 yt7Var = (yt7) this.b;
                jac jacVar = (jac) this.c;
                yt7Var.n(jacVar, 145);
                yt7Var.n(jacVar, 146);
                return;
            case 9:
                jbc jbcVar = (jbc) this.b;
                TLObject tLObject = (TLObject) this.c;
                yq9 yq9Var = jbcVar.o1;
                jbcVar.h1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        jbcVar.K1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (yq9Var != null) {
                            yq9Var.set(richMessage);
                            jbcVar.D1.D(yq9Var);
                            return;
                        }
                        return;
                    }
                }
                if (jbcVar.K1) {
                    jbcVar.dismiss();
                    yt7.e().k(298, 1, fg6.M0(2131743543, null));
                    return;
                }
                pvb.x(null, 2131743543, new h41((FrameLayout) jbcVar.b, jbcVar.H0), null);
                ebc ebcVar = jbcVar.s1.e;
                String str2 = jbcVar.r1;
                jbcVar.q1 = str2;
                ebcVar.setText(jbc.F0(str2, null, null, false));
                return;
            case 10:
                gt1 gt1Var = (gt1) this.b;
                ((o8) this.c).d(true);
                xbc.a(gt1Var.getContext(), gt1Var.d);
                return;
            case 11:
                ((tcc) this.c).K(((gt1) this.b).b, false, false);
                return;
            case 12:
                ((TwoStepVerificationActivity) this.b).r0((byte[]) this.c);
                return;
            case 13:
                ((TwoStepVerificationActivity) this.b).q0((TLRPC.TL_error) this.c);
                return;
            case 14:
                ((TwoStepVerificationActivity) this.b).j0((TL_account.updatePasswordSettings) this.c);
                return;
            case 15:
                ((lfc) this.b).t0((String) this.c);
                return;
            case 16:
                Runnable runnable = (Runnable) this.c;
                jm2[] jm2VarArr = ((lfc) this.b).x.f;
                int length = jm2VarArr.length;
                while (i2 < length) {
                    jm2VarArr[i2].E(0.0f);
                    i2++;
                }
                runnable.run();
                return;
            case 17:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = UndoView.j0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    return;
                }
                return;
            case 18:
                ((yfc) this.b).E.onClick((nsb) this.c);
                return;
            case 19:
                uic uicVar = (uic) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                uicVar.getClass();
                if (tLObject3 != null) {
                    uicVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject3).period / 60;
                    uicVar.getNotificationCenter().k(327, new Object[0]);
                    uicVar.r0 = false;
                    uicVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 20:
                yic yicVar = (yic) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList6 = yicVar.e;
                ArrayList arrayList7 = yicVar.d;
                if (tLObject4 instanceof TLRPC.messages_Chats) {
                    arrayList7.clear();
                    arrayList7.addAll(((TLRPC.messages_Chats) tLObject4).chats);
                }
                qh7.s1(yicVar.a).d4(arrayList7, false);
                yicVar.c = false;
                yicVar.b = true;
                int size = arrayList6.size();
                while (i2 < size) {
                    Object obj = arrayList6.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList6.clear();
                return;
            case 21:
                pjc pjcVar = (pjc) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                ArrayList arrayList8 = pjcVar.a2;
                arrayList8.clear();
                pjcVar.m2 = -1;
                if (tLObject5 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject5;
                    qh7 s1 = qh7.s1(pjcVar.a);
                    s1.k4(tL_contacts_found.users, false);
                    s1.d4(tL_contacts_found.chats, false);
                    HashSet hashSet2 = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList9 = tL_contacts_found.my_results;
                    int size2 = arrayList9.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        TLRPC.Peer peer = arrayList9.get(i7);
                        i7++;
                        long n = ai3.n(peer);
                        if (!hashSet2.contains(Long.valueOf(n)) && (b22 = s1.b2(n)) != null) {
                            arrayList8.add(b22);
                            hashSet2.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.results;
                    int size3 = arrayList10.size();
                    while (i2 < size3) {
                        TLRPC.Peer peer2 = arrayList10.get(i2);
                        i2++;
                        long n2 = ai3.n(peer2);
                        if (!hashSet2.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList8.add(b2);
                            hashSet2.add(Long.valueOf(n2));
                        }
                    }
                }
                pjcVar.b1(true, true);
                return;
            case 22:
                lc6 lc6Var = (lc6) this.c;
                if (((lia) this.b).a instanceof i2) {
                    lc6Var.cancel(false);
                    return;
                }
                return;
            case 23:
                ((VideoAds) this.b).lambda$showPremium$19((tr8) this.c);
                return;
            case 24:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 25:
                ((VideoAds) this.b).lambda$show$16((mkc) this.c);
                return;
            case 26:
                gi5.U0((Context) this.b, null, (a83) this.c, null);
                return;
            case 27:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            case 28:
                VideoFileRenderer.a((VideoFileRenderer) this.b, (VideoFrame) this.c);
                return;
            default:
                VideoFileRenderer.c((VideoFileRenderer) this.b, (CountDownLatch) this.c);
                return;
        }
    }

    public x0c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
