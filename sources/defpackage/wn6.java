package defpackage;

import android.util.Pair;
import android.view.KeyEvent;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class wn6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public wn6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        e eVar;
        int i;
        x03 x03Var;
        int i2;
        int i3;
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        byte b = this.a;
        int i4 = 2;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        int i5 = 0;
        boolean z3 = false;
        switch (b) {
            case 0:
                xn6 xn6Var = (xn6) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                o61 o61Var = xn6Var.b;
                no6 no6Var = xn6Var.w;
                xn6Var.s = -1;
                if (tLObject instanceof TLRPC.auth_SentCode) {
                    xn6Var.f = false;
                    o61Var.setLoading(false);
                    ir5 parentLayout = no6Var.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            eVar = null;
                        } else {
                            eVar = (e) ds1.p(1, fragmentStack);
                        }
                        ArrayList arrayList2 = new ArrayList(fragmentStack);
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj4 = arrayList2.get(i6);
                            i6++;
                            e eVar2 = (e) obj4;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            ((ActionBarLayout) parentLayout).j(true, false);
                        }
                    }
                    no6Var.r1(xn6Var.d, (TLRPC.auth_SentCode) tLObject, true);
                    return;
                } else if (tL_error != null) {
                    String str2 = tL_error.text;
                    if (str2 != null && str2.startsWith("FLOOD_WAIT_")) {
                        bm.g3(new sn6(xn6Var, (byte) 0), Integer.parseInt(tL_error.text.substring(11)) * 1000);
                        return;
                    }
                    String str3 = tL_error.text;
                    if (str3 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                        no6Var.L1(0, true, null, true);
                        no6Var.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, null));
                        return;
                    }
                    xn6Var.e = tL_error.text;
                    xn6Var.f = false;
                    o61Var.setLoading(false);
                    new m41(no6Var.a0, null).H(2131624012, ki6.a0(null, null, 2131743436, tL_error.text));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj2;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) obj;
                no6 no6Var2 = ((xn6) obj3).w;
                no6Var2.e = true;
                no6 no6Var3 = (no6) LaunchActivity.M();
                if (no6Var3 == null) {
                    i = ((e) no6Var2).currentAccount;
                    no6Var3 = new no6(i);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(no6Var3);
                    }
                }
                no6Var3.H1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 2:
                mo6 mo6Var = (mo6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                ko6 ko6Var = mo6Var.a;
                if (tLObject2 != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject2;
                    if (ko6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList3 = mo6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList3 != null) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList3.size()) {
                                    if (arrayList3.get(i7) != null && ((x03) arrayList3.get(i7)).a.equals(upperCase)) {
                                        x03Var = (x03) arrayList3.get(i7);
                                    } else {
                                        i7++;
                                    }
                                } else {
                                    x03Var = null;
                                }
                            }
                            if (x03Var != null) {
                                ko6Var.setText(x03Var.c);
                                mo6Var.F = (byte) 0;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                yq6 yq6Var = (yq6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj2;
                if (((TLRPC.TL_error) obj) == null) {
                    yq6 yq6Var2 = yq6Var.t0.a;
                    while (true) {
                        ArrayList arrayList4 = yq6Var2.k0;
                        if (i5 < arrayList4.size()) {
                            if (((TLRPC.TL_chatInviteExported) arrayList4.get(i5)).link.equals(tL_chatInviteExported.link)) {
                                qq6 m0 = yq6Var2.m0();
                                arrayList4.remove(i5);
                                yq6Var2.o0(m0);
                                return;
                            }
                            i5++;
                        } else {
                            return;
                        }
                    }
                } else {
                    yq6Var.getClass();
                    return;
                }
            case 4:
                sy6 sy6Var = (sy6) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                sy6Var.R.put(str4, tL_messages_stickerSet);
                sy6Var.S.k(tL_messages_stickerSet.set.id, str4);
                sy6Var.getNotificationCenter().k(64, str4);
                return;
            case 5:
                ((sy6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                return;
            case 6:
                sy6 sy6Var2 = (sy6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                qw6 qw6Var = (qw6) obj;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    db7 db7Var = (db7) arrayList5.get(i8);
                    TLRPC.TL_message e0 = sy6Var2.getMessagesStorage().e0(db7Var.f1(), db7.B0(db7Var.k));
                    TLRPC.Message message = db7Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    db7Var.k6(false);
                }
                qw6Var.run();
                return;
            case 7:
                sy6 sy6Var3 = (sy6) obj3;
                ArrayList arrayList6 = (ArrayList) obj2;
                bm7 bm7Var = (bm7) obj;
                HashMap hashMap2 = sy6Var3.A1;
                wo6 wo6Var = sy6Var3.B1;
                wo6 wo6Var2 = sy6Var3.z1;
                if (arrayList6 != null) {
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        int intValue = ((Integer) arrayList6.get(i9)).intValue();
                        long j = intValue;
                        bm7 bm7Var2 = (bm7) wo6Var.f(j);
                        if (bm7Var2 != null) {
                            hashMap2.remove(bm7Var2);
                            ArrayList arrayList7 = (ArrayList) wo6Var2.f(bm7Var2.a);
                            if (arrayList7 != null) {
                                int i10 = 0;
                                while (i10 < arrayList7.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i10);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList7.remove(i10);
                                        i10--;
                                    }
                                    i10++;
                                }
                                if (arrayList7.isEmpty()) {
                                    wo6Var2.l(bm7Var2.a);
                                }
                            }
                            wo6Var.l(j);
                            sy6Var3.getNotificationCenter().k(72, null, bm7Var2);
                        }
                    }
                    return;
                } else if (bm7Var != null) {
                    hashMap2.remove(bm7Var);
                    wo6Var2.l(bm7Var.a);
                    sy6Var3.getNotificationCenter().k(72, null, bm7Var);
                    return;
                } else {
                    return;
                }
            case 8:
                sy6 sy6Var4 = (sy6) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject3 != null) {
                    boolean z4 = tLObject3 instanceof TL_account.TL_savedRingtoneConverted;
                    wv9 wv9Var = sy6Var4.A0;
                    if (z4) {
                        wv9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject3).document);
                        return;
                    } else {
                        wv9Var.a(document);
                        return;
                    }
                }
                return;
            case 9:
                int i11 = 3;
                sy6 sy6Var5 = (sy6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str5 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = sy6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = sy6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        sy6Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = tL_emojiKeywordsDifference.keywords.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i12);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size3 = tL_emojiKeyword.emoticons.size();
                                int i13 = 0;
                                while (i13 < size3) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(i11, tL_emojiKeyword.emoticons.get(i13));
                                    executeFast.step();
                                    i13++;
                                    i11 = 3;
                                }
                            } else if (emojiKeyword instanceof TLRPC.TL_emojiKeywordDeleted) {
                                TLRPC.TL_emojiKeywordDeleted tL_emojiKeywordDeleted = (TLRPC.TL_emojiKeywordDeleted) emojiKeyword;
                                String lowerCase2 = tL_emojiKeywordDeleted.keyword.toLowerCase();
                                int size4 = tL_emojiKeywordDeleted.emoticons.size();
                                for (int i14 = 0; i14 < size4; i14++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, tL_emojiKeywordDeleted.emoticons.get(i14));
                                    executeFast2.step();
                                }
                            }
                            i12++;
                            i11 = 3;
                        }
                        sy6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = sy6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    bm.f3(new iw6(sy6Var5, str5, (byte) 4));
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 10:
                c67 c67Var = (c67) obj;
                zc3 zc3Var = ((i07) obj3).c;
                li9 f = ((yu5) obj2).f();
                eq eqVar = zc3Var.d;
                r94 r94Var = zc3Var.h;
                r94Var.getClass();
                eqVar.b = bv5.q(f);
                if (!f.isEmpty()) {
                    eqVar.e = (c67) f.get(0);
                    c67Var.getClass();
                    eqVar.f = c67Var;
                }
                if (((c67) eqVar.d) == null) {
                    eqVar.d = eq.e(r94Var, (bv5) eqVar.b, (c67) eqVar.e, (i2c) eqVar.a);
                }
                eqVar.s(r94Var.y0());
                return;
            case 11:
                g47 g47Var = (g47) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                su6 su6Var = g47Var.u;
                if (su6Var != null) {
                    g47Var.t.p0(su6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    g47Var.h.n0();
                    g47Var.g.T();
                }
                countDownLatch.countDown();
                return;
            case 12:
                d47 d47Var = (d47) obj3;
                d37 d37Var = (d37) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                g47 g47Var2 = d47Var.b;
                if (g47Var2.h(d37Var)) {
                    g47Var2.a(keyEvent, false, false);
                } else {
                    x47 x47Var = g47Var2.h;
                    y47 y47Var = d37Var.a;
                    y47Var.getClass();
                    x47Var.getClass();
                    x47Var.g0(1, new k47(x47Var, (byte) 9), y47Var, true);
                }
                d47Var.a = null;
                return;
            case 13:
                g47 g47Var3 = (g47) obj3;
                e37 e37Var = (e37) obj;
                if (!g47Var3.i()) {
                    g47Var3.t();
                    a5f.b(g47Var3.t, e37Var);
                    return;
                }
                return;
            case 14:
                Pair pair = (Pair) obj2;
                ((m67) obj3).b.i.N(((Integer) pair.first).intValue(), (c67) pair.second, (bm2) obj);
                return;
            case 15:
                Pair pair2 = (Pair) obj2;
                ((m67) obj3).b.i.a(((Integer) pair2.first).intValue(), (c67) pair2.second, (Exception) obj);
                return;
            case 16:
                z77 z77Var = (z77) obj3;
                String str6 = (String) obj;
                TLObject tLObject4 = (TLObject) obj2;
                z77Var.F0 = 0;
                if (str6.equals(z77Var.E0) && (tLObject4 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject4;
                    ArrayList arrayList8 = z77Var.B0;
                    if (arrayList8 != null) {
                        i2 = arrayList8.size();
                    } else {
                        i2 = 0;
                    }
                    z77Var.F("sticker_search_".concat(str6), tL_messages_stickers.stickers);
                    ArrayList arrayList9 = z77Var.B0;
                    if (arrayList9 != null) {
                        i3 = arrayList9.size();
                    } else {
                        i3 = 0;
                    }
                    if (!z77Var.p0 && (arrayList = z77Var.B0) != null && !arrayList.isEmpty()) {
                        z77Var.H();
                        e87 e87Var = z77Var.W;
                        if (z77Var.K() > 0) {
                            z3 = true;
                        }
                        e87Var.a(z3);
                        z77Var.p0 = true;
                    }
                    if (i2 != i3) {
                        z77Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                z77 z77Var2 = (z77) obj3;
                z77Var2.q0 = null;
                z77Var2.W((wo6) obj, (ArrayList) obj2, true);
                return;
            case 18:
                ic7 ic7Var = (ic7) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                TLObject tLObject5 = (TLObject) obj2;
                cyb cybVar = ic7Var.c;
                TextView textView = ic7Var.f;
                TextView textView2 = ic7Var.e;
                if (tL_error2 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error2.text)) {
                        textView2.setText(ki6.M0(2131746835, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error2.text)) {
                        ic7Var.F = true;
                        textView2.setText(ki6.M0(2131746839, null));
                        textView.setText(ki6.M0(2131746837, null));
                    } else {
                        textView2.setText(ki6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new m41(x21.a(ic7Var.getContext()), cybVar).g0(tL_error2, false);
                    }
                } else if (tLObject5 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject5).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i15 = calendar.get(6);
                        int i16 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i17 = calendar.get(6);
                        int i18 = calendar.get(1);
                        if (i17 == i15 && i16 == i18) {
                            str = ki6.a0(null, null, 2131746836, ki6.D0().o0().format(new Date(j2)));
                        } else if (i17 + 1 == i15 && i16 == i18) {
                            str = ki6.a0(null, null, 2131746834, ki6.D0().o0().format(new Date(j2)));
                        } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                            str = ki6.a0(null, null, 2131746838, ki6.D0().p0().format(new Date(j2)), ki6.D0().o0().format(new Date(j2)));
                        } else {
                            str = ki6.a0(null, null, 2131746838, ki6.D0().B0().format(new Date(j2)), ki6.D0().o0().format(new Date(j2)));
                        }
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = ic7Var.d.animate().alpha(1.0f);
                f73 f73Var = f73.h;
                ft8.u(alpha, f73Var, 320L);
                ic7Var.h.animate().alpha(0.0f).setInterpolator(f73Var).setDuration(320L).start();
                if (ic7Var.F) {
                    int i19 = gyb.c6;
                    zv9 V = gyb.V(gyb.u0(i19, cybVar), 6, 0);
                    ezb M = izb.M(i19);
                    ic7Var.setBackground(V);
                    izb.j(ic7Var, V, null, M, cybVar);
                    ic7Var.setOnClickListener(new gc7(ic7Var, (byte) 0));
                    return;
                }
                ic7Var.setBackground(null);
                ic7Var.setOnClickListener(null);
                return;
            case 19:
                oj7 oj7Var = (oj7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                wo6 wo6Var3 = oj7Var.X4;
                if (tLObject6 instanceof Vector) {
                    ArrayList<T> arrayList11 = ((Vector) tLObject6).objects;
                    int i20 = 0;
                    z = false;
                    while (i20 < Math.min(arrayList10.size(), arrayList11.size())) {
                        long longValue = ((Long) arrayList10.get(i20)).longValue();
                        if (arrayList11.get(i20) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList11.get(i20);
                            z = z;
                            if (!wlc.d((TL_account.RequirementToContact) wo6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact != null && !(requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    wo6Var3.k(longValue, requirementToContact);
                                } else {
                                    wo6Var3.l(longValue);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = oj7Var.Y1(longValue);
                            if (Y1 != null) {
                                if (wlc.a(Y1, requirementToContact)) {
                                    oj7Var.getMessagesStorage().p2(Y1, true);
                                }
                            } else {
                                cm7 messagesStorage = oj7Var.getMessagesStorage();
                                messagesStorage.a.b(new kw6(messagesStorage, longValue, requirementToContact, (byte) 8));
                            }
                            z = true;
                        }
                        i20++;
                        z = z;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    oj7Var.getNotificationCenter().k(208, new Object[0]);
                    return;
                }
                return;
            case 20:
                oj7 oj7Var2 = (oj7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i21 = (int) jArr[1];
                oj7Var2.getSendMessagesHelper().c0(i21);
                oj7Var2.getSendMessagesHelper().h0(i21, false);
                uv7 notificationCenter = oj7Var2.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i21);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                oj7Var2.getNotificationCenter().k(22, Integer.valueOf(i21), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                return;
            case 21:
                ((oj7) obj3).getNotificationCenter().k(185, (fyb) obj2, (eyb) obj);
                return;
            case 22:
                de[] deVarArr = (de[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar3 = (e) obj;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new jp1(zArr, (byte) 4));
                    eVar3.showDialog(deVarArr[0]);
                    return;
                }
                return;
            case 23:
                oj7 oj7Var3 = (oj7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                wo6 wo6Var4 = oj7Var3.T;
                ArrayList arrayList12 = oj7Var3.y;
                if (longSparseIntArray != null) {
                    int i22 = 0;
                    z2 = false;
                    while (i22 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i22);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) wo6Var4.f(keyAt);
                        int i23 = i4;
                        if (dialog == null) {
                            int i24 = 0;
                            while (true) {
                                if (i24 < arrayList12.size()) {
                                    if (((TLRPC.Dialog) arrayList12.get(i24)).id == keyAt) {
                                        wo6Var4.k(keyAt, (TLRPC.Dialog) arrayList12.get(i24));
                                        dialog = (TLRPC.Dialog) arrayList12.get(i24);
                                    } else {
                                        i24++;
                                    }
                                }
                            }
                        }
                        if (dialog == null) {
                            boolean z5 = o21.a;
                            oj7Var3.d0.put(keyAt, longSparseIntArray.valueAt(i22));
                        } else {
                            int i25 = dialog.unread_count;
                            int valueAt = longSparseIntArray.valueAt(i22);
                            dialog.unread_count = valueAt;
                            boolean z6 = o21.a;
                            if (i25 != 0) {
                                if (valueAt == 0) {
                                    oj7Var3.p2(keyAt, 0L, null);
                                    if (!z2) {
                                        z2 = oj7Var3.l0();
                                    }
                                }
                            } else if (!dialog.unread_mark && valueAt != 0) {
                                oj7Var3.p2(keyAt, 0L, null);
                                if (!z2) {
                                    z2 = oj7Var3.l0();
                                }
                            }
                        }
                        i22++;
                        i4 = i23;
                    }
                } else {
                    z2 = false;
                }
                int i26 = i4;
                if (longSparseIntArray2 != null) {
                    for (int i27 = 0; i27 < longSparseIntArray2.size(); i27++) {
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) wo6Var4.f(longSparseIntArray2.keyAt(i27));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i27);
                            if (oj7Var3.p0.contains(Long.valueOf(dialog2.id))) {
                                uv7 notificationCenter2 = oj7Var3.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog2.id);
                                Integer valueOf5 = Integer.valueOf(dialog2.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf4;
                                objArr[1] = 0L;
                                objArr[i26] = valueOf5;
                                notificationCenter2.k(96, objArr);
                            }
                            if (!z2) {
                                int i28 = 0;
                                while (true) {
                                    ti7[] ti7VarArr = oj7Var3.N;
                                    if (i28 < ti7VarArr.length) {
                                        ti7 ti7Var = ti7VarArr[i28];
                                        if (ti7Var != null && (ti7Var.g & 32) != 0) {
                                            z2 = true;
                                        } else {
                                            i28++;
                                        }
                                    }
                                }
                                if (!z2) {
                                    z2 = oj7Var3.l0();
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    oj7Var3.i5(null);
                    oj7Var3.getNotificationCenter().k(3, new Object[0]);
                }
                oj7Var3.getNotificationCenter().k(i26, 256);
                if (longSparseIntArray != null) {
                    oj7Var3.getNotificationsController().J(longSparseIntArray);
                    return;
                }
                return;
            case 24:
                ((oj7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (rg7) obj);
                return;
            case 25:
                ((oj7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (lk3) obj);
                return;
            case 26:
                oj7 oj7Var4 = (oj7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                oj7Var4.k4(updates.users, false);
                oj7Var4.d4(updates.chats, false);
                ((Runnable) obj).run();
                return;
            case 27:
                oj7 oj7Var5 = (oj7) obj3;
                ArrayList arrayList13 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList13.isEmpty()) {
                    bm.f3(new ce7(oj7Var5, arrayList13, (byte) 6));
                }
                oj7Var5.getMessagesStorage().n1(updates_channeldifference.new_messages, true, false, false, oj7Var5.getDownloadController().l(), false, 0, 0L);
                return;
            case 28:
                ((oj7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                return;
            default:
                oj7 oj7Var6 = (oj7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                oj7Var6.getMessagesStorage().S1(chatFull, false);
                uv7 notificationCenter3 = oj7Var6.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter3.k(33, chatFull, 0, bool2, bool2);
                return;
        }
    }

    public wn6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
