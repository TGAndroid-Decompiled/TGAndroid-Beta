package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.tlgen.TLMethod_fragment_assignUsername;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;
public final class wbc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public wbc(ykc ykcVar, ArrayList arrayList, wd wdVar) {
        this.a = (byte) 7;
        this.b = ykcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        long j;
        TLObject f2;
        TLObject f22;
        wvc wvcVar;
        byte b = this.a;
        int i = 2;
        TLRPC.User user = null;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ybc ybcVar = (ybc) obj2;
                Bitmap bitmap = (Bitmap) obj;
                if (ybcVar.n && !ybcVar.l) {
                    ybcVar.d.add(new xbc(ybcVar, bitmap));
                    ybcVar.n = false;
                    ybcVar.q.invalidate();
                    return;
                }
                return;
            case 1:
                cn.g((String) obj);
                ((adc) obj2).b(true);
                return;
            case 2:
                cn.g(qh7.i0(((TLRPC.TodoItem) obj).title, false));
                ((adc) obj2).b(true);
                return;
            case 3:
                gic gicVar = (gic) obj2;
                ArrayList arrayList = (ArrayList) obj;
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    ps7 ps7Var = (ps7) arrayList.get(i4);
                    long j2 = -ps7Var.a;
                    jv6 jv6Var = (jv6) gicVar.b.f(j2);
                    if (jv6Var != null) {
                        jv6Var.l(ps7Var.b);
                    }
                    ArrayList arrayList2 = (ArrayList) gicVar.a.f(j2);
                    if (arrayList2 != null) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList2.size()) {
                                break;
                            }
                            if (gicVar.getMessagesController().F2(ps7Var.a)) {
                                j = im3.n(((TLRPC.TL_forumTopic) arrayList2.get(i5)).from_id);
                            } else {
                                j = ((TLRPC.TL_forumTopic) arrayList2.get(i5)).id;
                            }
                            if (j == ps7Var.b) {
                                arrayList2.remove(i5);
                                gicVar.getNotificationCenter().k(116, Long.valueOf(-j2), Long.valueOf(ps7Var.b));
                                hashSet.add(Long.valueOf(j2));
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    gicVar.z(((Long) it.next()).longValue(), true);
                }
                return;
            case 4:
                Bundle bundle = new Bundle();
                gjc gjcVar = ((oic) obj2).b;
                bundle.putLong("dialog_id", -gjcVar.a);
                bundle.putLong("topic_id", ((TLRPC.TL_forumTopic) obj).id);
                gjcVar.presentFragment(new sb9(bundle, null));
                return;
            case 5:
                cjc cjcVar = (cjc) obj2;
                String str = (String) obj;
                ArrayList arrayList3 = cjcVar.i0;
                gjc gjcVar2 = cjcVar.z0;
                String lowerCase = str.trim().toLowerCase();
                ArrayList arrayList4 = new ArrayList();
                int i6 = 0;
                while (true) {
                    ArrayList arrayList5 = gjcVar2.b;
                    if (i6 < arrayList5.size()) {
                        if (((zic) arrayList5.get(i6)).c != null && ((zic) arrayList5.get(i6)).c.title.toLowerCase().contains(lowerCase)) {
                            arrayList4.add(((zic) arrayList5.get(i6)).c);
                            ((zic) arrayList5.get(i6)).c.searchQuery = lowerCase;
                        }
                        i6++;
                    } else {
                        arrayList3.clear();
                        arrayList3.addAll(arrayList4);
                        cjcVar.N();
                        if (!arrayList3.isEmpty()) {
                            cjcVar.r0 = false;
                            cjcVar.u0.b(0);
                        }
                        cjcVar.L(str);
                        return;
                    }
                }
                break;
            case 6:
                mjc mjcVar = ((ijc) obj2).b.a;
                mjcVar.e.remove(Integer.valueOf(((TLRPC.TL_forumTopic) obj).id));
                mjcVar.h0();
                return;
            case 7:
                ykc ykcVar = (ykc) obj2;
                cq7.w1(ykcVar.e).m4.e((ArrayList) obj, -ykcVar.f);
                return;
            case 8:
                cq7.w1(((ykc) obj2).e).j3(0, ((TLRPC.Updates) obj).chats.get(0).id, true);
                return;
            case 9:
                wf2 wf2Var = (wf2) obj2;
                TLRPC.TL_messages_transcribedAudio tL_messages_transcribedAudio = (TLRPC.TL_messages_transcribedAudio) obj;
                if (wf2Var != null) {
                    if (tL_messages_transcribedAudio.trial_remains_num > 0) {
                        i = 1;
                    }
                    wf2Var.V(i);
                    return;
                }
                return;
            case 10:
                v28 v28Var = (v28) obj2;
                gmc gmcVar = (gmc) obj;
                v28Var.n(gmcVar, 145);
                v28Var.n(gmcVar, 146);
                return;
            case 11:
                umc umcVar = (umc) obj2;
                m3a m3aVar = umcVar.e;
                zp9 g = ((v06) obj).g();
                ma7 ma7Var = umcVar.d;
                ug3 ug3Var = (ug3) m3aVar.b;
                we4 we4Var = ug3Var.o;
                l8f.a(we4Var, g, (String) ma7Var.c, (String) ma7Var.d);
                r29 r29Var = ug3Var.h;
                ye4 a = we4Var.a();
                qmc qmcVar = (qmc) r29Var.b;
                qmcVar.c();
                qmcVar.f.e(-1, new p0c(r29Var, a));
                if (qmcVar.a()) {
                    s14 s14Var = qmcVar.s;
                    s14Var.getClass();
                    s14Var.g(a);
                }
                qmcVar.o = null;
                return;
            case 12:
                onc oncVar = (onc) obj2;
                TLObject tLObject = (TLObject) obj;
                k0a k0aVar = oncVar.r1;
                oncVar.k1 = null;
                if (tLObject instanceof TLRPC.TL_messages_translatedRichMessage) {
                    TLRPC.TL_messages_translatedRichMessage tL_messages_translatedRichMessage = (TLRPC.TL_messages_translatedRichMessage) tLObject;
                    if (!tL_messages_translatedRichMessage.result.isEmpty() && tL_messages_translatedRichMessage.result.get(0) != null) {
                        oncVar.N1 = false;
                        TL_iv.RichMessage richMessage = tL_messages_translatedRichMessage.result.get(0);
                        if (k0aVar != null) {
                            k0aVar.set(richMessage);
                            oncVar.G1.D(k0aVar);
                            return;
                        }
                        return;
                    }
                }
                if (oncVar.N1) {
                    oncVar.dismiss();
                    v28.e().k(302, 1, uo6.M0(2131743395, null));
                    return;
                }
                bxb.v(null, 2131743395, new b61((FrameLayout) oncVar.b, oncVar.K0), null);
                jnc jncVar = oncVar.v1.e;
                String str2 = oncVar.u1;
                oncVar.t1 = str2;
                jncVar.setText(onc.G0(str2, null, null));
                return;
            case 13:
                vu1 vu1Var = (vu1) obj2;
                ((o8) obj).d(true);
                coc.a(vu1Var.getContext(), vu1Var.d);
                return;
            case 14:
                ((yoc) obj).K(((vu1) obj2).b, false, false);
                return;
            case 15:
                ((TwoStepVerificationActivity) obj2).q0((TLMethod_account_updatePasswordSettings) obj);
                return;
            case 16:
                ((TwoStepVerificationActivity) obj2).y0((TLRPC.TL_error) obj);
                return;
            case 17:
                ((TwoStepVerificationActivity) obj2).z0((byte[]) obj);
                return;
            case 18:
                ((lrc) obj2).v0((String) obj);
                return;
            case 19:
                Runnable runnable = (Runnable) obj;
                for (cp2 cp2Var : ((lrc) obj2).s.f) {
                    cp2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 20:
                UndoView undoView = (UndoView) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i7 = UndoView.m0;
                if (tLObject2 instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject2));
                    return;
                }
                return;
            case 21:
                ((yrc) obj2).E.onClick((z3c) obj);
                return;
            case 22:
                utc utcVar = (utc) obj2;
                TLObject tLObject3 = (TLObject) obj;
                vtc vtcVar = utcVar.g;
                utcVar.f = -1;
                utcVar.d = false;
                if (tLObject3 instanceof TL_stars.unlistedStarGifts) {
                    TL_stars.unlistedStarGifts unlistedstargifts = (TL_stars.unlistedStarGifts) tLObject3;
                    cq7.w1(vtcVar.a).p4(unlistedstargifts.users, false);
                    cq7.w1(vtcVar.a).i4(unlistedstargifts.chats, false);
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
                            utcVar.b.add(tL_savedStarGift);
                        }
                    }
                    String str3 = unlistedstargifts.next_offset;
                    utcVar.c = str3;
                    utcVar.e = (TextUtils.isEmpty(str3) || unlistedstargifts.gifts.isEmpty()) ? true : true;
                } else {
                    utcVar.e = true;
                }
                vtcVar.V1.O(true);
                cn.h3(new ulc(vtcVar, (byte) 9), 150L);
                return;
            case 23:
                yuc yucVar = (yuc) obj2;
                TLObject tLObject4 = (TLObject) obj;
                yucVar.getClass();
                if (tLObject4 != null) {
                    yucVar.t0 = ((TLRPC.TL_defaultHistoryTTL) tLObject4).period / 60;
                    yucVar.getNotificationCenter().k(331, new Object[0]);
                    yucVar.u0 = false;
                    yucVar.v0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 24:
                cvc cvcVar = (cvc) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList7 = cvcVar.e;
                ArrayList arrayList8 = cvcVar.d;
                if (tLObject5 instanceof TLRPC.messages_Chats) {
                    arrayList8.clear();
                    arrayList8.addAll(((TLRPC.messages_Chats) tLObject5).chats);
                }
                cq7.w1(cvcVar.a).i4(arrayList8, false);
                cvcVar.c = false;
                cvcVar.b = true;
                int size2 = arrayList7.size();
                while (i3 < size2) {
                    Object obj3 = arrayList7.get(i3);
                    i3++;
                    ((Runnable) obj3).run();
                }
                arrayList7.clear();
                return;
            case 25:
                svc svcVar = (svc) obj2;
                TLObject tLObject6 = (TLObject) obj;
                ArrayList arrayList9 = svcVar.d2;
                arrayList9.clear();
                svcVar.p2 = -1;
                if (tLObject6 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject6;
                    cq7 w1 = cq7.w1(svcVar.a);
                    w1.p4(tL_contacts_found.users, false);
                    w1.i4(tL_contacts_found.chats, false);
                    HashSet hashSet2 = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.my_results;
                    int size3 = arrayList10.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TLRPC.Peer peer = arrayList10.get(i9);
                        i9++;
                        long n = im3.n(peer);
                        if (!hashSet2.contains(Long.valueOf(n)) && (f22 = w1.f2(n)) != null) {
                            arrayList9.add(f22);
                            hashSet2.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList11 = tL_contacts_found.results;
                    int size4 = arrayList11.size();
                    while (i2 < size4) {
                        TLRPC.Peer peer2 = arrayList11.get(i2);
                        i2++;
                        long n2 = im3.n(peer2);
                        if (!hashSet2.contains(Long.valueOf(n2)) && (f2 = w1.f2(n2)) != null) {
                            arrayList9.add(f2);
                            hashSet2.add(Long.valueOf(n2));
                        }
                    }
                }
                svcVar.c1(true, true);
                return;
            case 26:
                dwc dwcVar = (dwc) obj2;
                dwcVar.a((awc) obj);
                if (dwcVar.l && (wvcVar = dwcVar.m) != null) {
                    wvcVar.run();
                    return;
                }
                return;
            case 27:
                ((dwc) obj2).l = false;
                ((ewc) obj).dismiss();
                return;
            case 28:
                dwc dwcVar2 = (dwc) obj2;
                TLObject tLObject7 = (TLObject) obj;
                StringBuilder sb = new StringBuilder("@");
                String str4 = dwcVar2.d;
                sb.append(str4);
                String sb2 = sb.toString();
                if (tLObject7 instanceof TLRPC.User) {
                    user = (TLRPC.User) tLObject7;
                }
                boolean v = lvc.v(user);
                ef efVar = new ef(3, dwcVar2.f, dwcVar2.a);
                boolean[] zArr = new boolean[1];
                int i10 = dwcVar2.b;
                sg5 sg5Var = new sg5(zArr, efVar, v, dwcVar2, tLObject7, sb2);
                TLMethod_fragment_assignUsername tLMethod_fragment_assignUsername = new TLMethod_fragment_assignUsername();
                tLMethod_fragment_assignUsername.username = str4;
                tLMethod_fragment_assignUsername.peer = cq7.o1(tLObject7);
                efVar.setOnCancelListener(new ah(zArr, dwcVar2, ConnectionsManager.getInstance(i10).sendRequest(tLMethod_fragment_assignUsername, new hd5(sg5Var, (byte) 1), 1024)));
                efVar.r(300L);
                return;
            default:
                dwc dwcVar3 = (dwc) obj2;
                TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) obj;
                c F = c.F(dwcVar3.b);
                String str5 = "@" + dwcVar3.d;
                long C = F.C();
                long j3 = tL_assignUsernameResultWallet.amount;
                if (C < j3) {
                    fwc.k().t(uo6.a0(null, null, 2131749476, c.t(tL_assignUsernameResultWallet.amount, false)), null).j();
                    return;
                }
                se5 se5Var = new se5(tL_assignUsernameResultWallet.nft_address, j3, tL_assignUsernameResultWallet.payload, null, 3);
                ef efVar2 = new ef(3, dwcVar3.f, dwcVar3.a);
                F.w0(se5Var, new ie(efVar2, (byte) 2), new fx0(efVar2, dwcVar3, se5Var, str5, false, (byte) 24), new yvc(efVar2, str5, (byte) 0));
                return;
        }
    }

    public wbc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
