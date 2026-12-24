package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class y9c implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public y9c(imc imcVar, ArrayList arrayList, wd wdVar) {
        this.a = (byte) 11;
        this.b = imcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        long j;
        TLObject e2;
        TLObject e22;
        byte b = this.a;
        int i = 2;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hbc hbcVar = (hbc) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                if (hbcVar.n == 3) {
                    sharedPreferences.edit().putBoolean("bganimationhint", true).commit();
                    hbcVar.F0.c(hbcVar.P0[0]);
                    return;
                }
                return;
            case 1:
                ((qbc) obj2).i0((TLRPC.TL_theme) obj);
                return;
            case 2:
                ((qbc) obj2).h0((String) obj);
                return;
            case 3:
                ((f) obj2).H1((k8c) obj);
                return;
            case 4:
                idc idcVar = (idc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (idcVar.n && !idcVar.l) {
                    idcVar.d.add(new hdc(idcVar, bitmap));
                    idcVar.n = false;
                    idcVar.q.invalidate();
                    return;
                }
                return;
            case 5:
                cn.g((String) obj);
                ((kec) obj2).b(true);
                return;
            case 6:
                cn.g(fi7.i0(((TLRPC.TodoItem) obj).title, false));
                ((kec) obj2).b(true);
                return;
            case 7:
                qjc qjcVar = (qjc) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    dt7 dt7Var = (dt7) arrayList.get(i4);
                    long j2 = -dt7Var.a;
                    mv6 mv6Var = (mv6) qjcVar.b.f(j2);
                    if (mv6Var != null) {
                        mv6Var.l(dt7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) qjcVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList2.size()) {
                                break;
                            }
                            if (qjcVar.getMessagesController().E2(dt7Var.a)) {
                                j = km3.n(((TLRPC.TL_forumTopic) arrayList2.get(i5)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i5)).id;
                            }
                            if (j == dt7Var.b) {
                                arrayList2.remove(i5);
                                qjcVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(dt7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    qjcVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 8:
                Bundle bundle = new Bundle();
                qkc qkcVar = ((yjc) obj2).b;
                bundle.putLong("dialog_id", -qkcVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                qkcVar.presentFragment(new rc9(bundle, null));
                return;
            case 9:
                mkc mkcVar = (mkc) obj2;
                String str = (String) obj;
                ArrayList arrayList3 = mkcVar.i0;
                qkc qkcVar2 = mkcVar.z0;
                String lowerCase = str.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i6 = 0;
                while (true) {
                    ArrayList arrayList5 = qkcVar2.b;
                    if (i6 < arrayList5.size()) {
                        if (((jkc) arrayList5.get(i6)).c != null && ((jkc) arrayList5.get(i6)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((jkc) arrayList5.get(i6)).c);
                            ((jkc) arrayList5.get(i6)).c.searchQuery = lowerCase;
                        }
                        i6++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        mkcVar.N();
                        if (!arrayList3.isEmpty()) {
                            mkcVar.r0 = false;
                            mkcVar.u0.b(0);
                        }
                        mkcVar.L(str);
                        return;
                    }
                }
                break;
            case 10:
                wkc wkcVar = ((skc) obj2).b.a;
                wkcVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                wkcVar.h0();
                return;
            case 11:
                imc imcVar = (imc) obj2;
                pq7.v1(imcVar.e).m4.e((ArrayList) obj, -imcVar.f);
                return;
            case 12:
                pq7.v1(((imc) obj2).e).i3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 13:
                xf2 xf2Var = (xf2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (xf2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    xf2Var.W(i);
                    return;
                }
                return;
            case 14:
                j38 j38Var = (j38) obj2;
                onc oncVar = (onc) obj;
                j38Var.n(oncVar, 145);
                j38Var.n(oncVar, 146);
                return;
            case 15:
                coc cocVar = (coc) obj2;
                n4a n4aVar = cocVar.e;
                zq9 g = ((z06) obj).g();
                bb7 bb7Var = cocVar.d;
                wg3 wg3Var = (wg3) n4aVar.b;
                ye4 ye4Var = wg3Var.o;
                q9f.a(ye4Var, g, (String) bb7Var.c, (String) bb7Var.d);
                r39 r39Var = wg3Var.h;
                af4 a = ye4Var.a();
                ync yncVar = (ync) r39Var.b;
                yncVar.c();
                yncVar.f.e(-1, new jzb(r39Var, a));
                if (yncVar.a()) {
                    u14 u14Var = yncVar.s;
                    u14Var.getClass();
                    u14Var.g(a);
                }
                yncVar.o = null;
                return;
            case 16:
                voc vocVar = (voc) obj2;
                TLObject tLObject = (TLObject) obj;
                l1a l1aVar = vocVar.r1;
                vocVar.k1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        vocVar.N1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (l1aVar != null) {
                            l1aVar.set(richMessage);
                            vocVar.G1.D(l1aVar);
                            return;
                        }
                        return;
                    }
                }
                if (vocVar.N1) {
                    vocVar.dismiss();
                    j38.e().k(302, 1, xo6.M0(2131743392, null));
                    return;
                }
                xyb.v(null, 2131743392, new d61((FrameLayout) vocVar.b, vocVar.K0), null);
                qoc qocVar = vocVar.v1.e;
                String str2 = vocVar.u1;
                vocVar.t1 = str2;
                qocVar.setText(voc.G0(str2, null, null));
                return;
            case 17:
                xu1 xu1Var = (xu1) obj2;
                ((o8) obj).d(true);
                lpc.a(xu1Var.getContext(), xu1Var.d);
                return;
            case 18:
                ((hqc) obj).K(((xu1) obj2).b, false, false);
                return;
            case 19:
                ((TwoStepVerificationActivity) obj2).q0((TLMethod_account_updatePasswordSettings) obj);
                return;
            case 20:
                ((TwoStepVerificationActivity) obj2).y0((TLRPC.TL_error) obj);
                return;
            case 21:
                ((TwoStepVerificationActivity) obj2).z0((byte[]) obj);
                return;
            case 22:
                ((usc) obj2).u0((String) obj);
                return;
            case 23:
                Runnable runnable = (Runnable) obj;
                for (ep2 ep2Var : ((usc) obj2).s.f) {
                    ep2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 24:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i7 = UndoView.m0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    return;
                }
                return;
            case 25:
                ((htc) obj2).E.onClick((f5c) obj);
                return;
            case 26:
                dvc dvcVar = (dvc) obj2;
                TLObject tLObject3 = (TLObject) obj;
                evc evcVar = dvcVar.g;
                dvcVar.f = -1;
                dvcVar.d = false;
                if (tLObject3 instanceof TL_stars.unlistedStarGifts) {
                    TL_stars.unlistedStarGifts unlistedstargifts = (TL_stars.unlistedStarGifts) tLObject3;
                    pq7.v1(evcVar.a).o4(unlistedstargifts.users, false);
                    pq7.v1(evcVar.a).h4(unlistedstargifts.chats, false);
                    ArrayList<TL_stars.StarGift> arrayList6 = unlistedstargifts.gifts;
                    int size = arrayList6.size();
                    int i8 = 0;
                    while (i8 < size) {
                        TL_stars.StarGift starGift = arrayList6.get(i8);
                        i8++;
                        TL_stars.StarGift starGift2 = starGift;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_savedStarGift tL_savedStarGift = new TL_stars.TL_savedStarGift();
                            tL_savedStarGift.gift = starGift2;
                            tL_savedStarGift.name_hidden = true;
                            dvcVar.b.add(tL_savedStarGift);
                        }
                    }
                    String str3 = unlistedstargifts.next_offset;
                    dvcVar.c = str3;
                    dvcVar.e = (TextUtils.isEmpty(str3) || unlistedstargifts.gifts.isEmpty()) ? true : true;
                } else {
                    dvcVar.e = true;
                }
                evcVar.V1.O(true);
                cn.h3(new bpc(evcVar, (byte) 7), 150L);
                return;
            case 27:
                hwc hwcVar = (hwc) obj2;
                TLObject tLObject4 = (TLObject) obj;
                hwcVar.getClass();
                if (tLObject4 != null) {
                    hwcVar.t0 = ((TLRPC.TL_defaultHistoryTTL) tLObject4).period / 60;
                    hwcVar.getNotificationCenter().k(331, new Object[0]);
                    hwcVar.u0 = false;
                    hwcVar.v0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 28:
                lwc lwcVar = (lwc) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = lwcVar.e;
                ArrayList arrayList8 = lwcVar.d;
                if (tLObject5 instanceof TLRPC.messages_Chats) {
                    arrayList8.clear();
                    arrayList8.addAll(((TLRPC.messages_Chats) tLObject5).chats);
                }
                pq7.v1(lwcVar.a).h4(arrayList8, false);
                lwcVar.c = false;
                lwcVar.b = true;
                int size2 = arrayList7.size();
                while (i3 < size2) {
                    Object obj3 = arrayList7.get(i3);
                    i3++;
                    ((Runnable) obj3).run();
                }
                arrayList7.clear();
                return;
            default:
                bxc bxcVar = (bxc) obj2;
                TLObject tLObject6 = (TLObject) obj;
                ArrayList arrayList9 = bxcVar.d2;
                arrayList9.clear();
                bxcVar.p2 = -1;
                if (tLObject6 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject6;
                    pq7 v1 = pq7.v1(bxcVar.a);
                    v1.o4(tL_contacts_found.users, false);
                    v1.h4(tL_contacts_found.chats, false);
                    HashSet hashSet2 = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.my_results;
                    int size3 = arrayList10.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TLRPC.Peer peer = arrayList10.get(i9);
                        i9++;
                        long n = km3.n(peer);
                        if (!hashSet2.contains(Long.valueOf(n)) && (e22 = v1.e2(n)) != null) {
                            arrayList9.add(e22);
                            hashSet2.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList11 = tL_contacts_found.results;
                    int size4 = arrayList11.size();
                    while (i2 < size4) {
                        TLRPC.Peer peer2 = arrayList11.get(i2);
                        i2++;
                        long n2 = km3.n(peer2);
                        if (!hashSet2.contains(Long.valueOf(n2)) && (e2 = v1.e2(n2)) != null) {
                            arrayList9.add(e2);
                            hashSet2.add(Long.valueOf(n2));
                        }
                    }
                }
                bxcVar.c1(true, true);
                return;
        }
    }

    public y9c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
