package defpackage;

import android.app.Activity;
import android.content.Context;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.p;
public final class y4b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public y4b(zhb zhbVar, ce ceVar, TLObject tLObject, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = zhbVar;
        this.b = ceVar;
        this.e = tLObject;
        this.f = getgroupcallstreamrtmpurl;
        this.d = tL_error;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        p pVar = null;
        JSONObject jSONObject = null;
        yn9 yn9Var = null;
        r3 = null;
        TL_stars.SavedStarGift savedStarGift = null;
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.b;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                o5b o5bVar = (o5b) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                qkc qkcVar = (qkc) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj;
                if (tL_error != null) {
                    qkcVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                    paymentForm.invoice.recurring = true;
                    li7.s1(o5bVar.a).k4(paymentForm.users, false);
                    pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject);
                }
                if (pVar != null) {
                    pVar.a1 = new una(qkcVar, (byte) 9);
                    e Q = LaunchActivity.Q();
                    if (Q != 0) {
                        if (am.v1(Q)) {
                            ?? obj6 = new Object();
                            obj6.a = true;
                            Q.showAsSheet(pVar, obj6);
                            return;
                        }
                        Q.presentFragment(pVar);
                        return;
                    }
                    return;
                }
                qkcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 1:
                List list = (List) obj5;
                qkc qkcVar2 = (qkc) obj3;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj4;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    lf4.b("StarsController.buy queryProductDetails done: no products");
                    am.f3(new j75(qkcVar2, (byte) 4));
                    return;
                }
                ow8 ow8Var = (ow8) list.get(0);
                lw8 a = ow8Var.a();
                if (a == null) {
                    lf4.b("StarsController.buy queryProductDetails done: no details");
                    am.f3(new j75(qkcVar2, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                mj0.h().c(ow8Var.c, new cx(qkcVar2, (byte) 17));
                mj0.h().h = new j75(qkcVar2, (byte) 6);
                lf4.b("StarsController.buy launchBillingFlow");
                mj0 h = mj0.h();
                k5 a2 = k5.a(djc.t0);
                w27 w27Var = new w27((byte) 7, false);
                w27Var.T((ow8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(w27Var.o()));
                return;
            case 2:
                TLObject tLObject2 = (TLObject) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj3;
                xkc xkcVar = (xkc) obj;
                int i2 = ((o5b) obj5).a;
                ((ce) obj4).dismiss();
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    li7.s1(i2).k4(tL_payments_savedStarGifts.users, false);
                    li7.s1(i2).d4(tL_payments_savedStarGifts.chats, false);
                    while (i < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift2 = tL_payments_savedStarGifts.gifts.get(i);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift2.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift2.saved_id)) {
                            savedStarGift = savedStarGift2;
                        } else {
                            i++;
                        }
                    }
                }
                xkcVar.a(savedStarGift);
                return;
            case 3:
                adb adbVar = (adb) obj5;
                String str2 = (String) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                adbVar.f2 = 0;
                String str3 = adbVar.e2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(jh6.M0(2131748965, null));
                        hxb.X(textView, jwb.w6, adbVar.H0);
                        adbVar.g2 = true;
                        return;
                    }
                    textView.setText(jh6.M0(2131748960, null));
                    hxb.X(textView, jwb.p7, adbVar.H0);
                    adbVar.g2 = false;
                    return;
                }
                return;
            case 4:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                hdb hdbVar = ((gdb) obj5).a;
                if (str4.equals(hdbVar.S)) {
                    hdbVar.P = 0;
                    if (tLObject4 instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject4;
                        int size = arrayList.size();
                        int size2 = tL_messages_stickers.stickers.size();
                        while (i < size2) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i);
                            if (longSparseArray.indexOfKey(document.id) < 0) {
                                arrayList.add(document);
                            }
                            i++;
                        }
                        if (size != arrayList.size()) {
                            hdbVar.J.put(arrayList, hdbVar.S);
                            if (size == 0) {
                                hdbVar.K.add(arrayList);
                            }
                            hdbVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                zhb zhbVar = (zhb) obj5;
                TLObject tLObject5 = (TLObject) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                eib eibVar = zhbVar.a0;
                ((ce) obj3).dismiss();
                if (tLObject5 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    e43[] e43VarArr = new e43[1];
                    Context context = zhbVar.getContext();
                    int i3 = eib.T1;
                    int i4 = eibVar.a;
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject5;
                    if (!eibVar.B1) {
                        yn9Var = new yn9(zhbVar, e43VarArr, (byte) 16);
                    }
                    e43 e43Var = new e43(context, i4, getgroupcallstreamrtmpurl, groupcallstreamrtmpurl, yn9Var, new e83());
                    e43VarArr[0] = e43Var;
                    e43Var.show();
                    return;
                } else if (tL_error3 != null) {
                    my0 my0Var = eibVar.c;
                    int i5 = eib.T1;
                    new m41(my0Var, eibVar.H0).g0(tL_error3, true);
                    return;
                } else {
                    return;
                }
            case 6:
                enb enbVar = (enb) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        e41 I = m41.b0(S).I(2131624034, jh6.M0(2131746516, null), jh6.M0(2131746515, null));
                        I.j = 5000;
                        I.j();
                        return;
                    }
                    if (userFull != null) {
                        int i6 = userFull.flags2;
                        if (tL_birthday == null) {
                            userFull.flags2 = i6 & (-33);
                        } else {
                            userFull.flags2 = i6 | 32;
                        }
                        userFull.birthday = tL_birthday;
                        zk7.a0(enbVar.a).m2(userFull, false);
                    }
                    if (tL_error4 != null && (str = tL_error4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(enbVar.b.getContext());
                        String M0 = jh6.M0(2131746512, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        ceVar.U = jh6.M0(2131746513, null);
                        j10.u(null, 2131747489, alertDialog$Builder, null);
                        return;
                    }
                    ku2.u(null, 2131743453, m41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            case 7:
                ((t0c) obj5).e((ViewGroup) obj4, (ewb) obj3, (cn0) obj2, (ojb) obj);
                return;
            case 8:
                r9c r9cVar = (r9c) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                uz5 uz5Var = (uz5) obj2;
                uz5 uz5Var2 = (uz5) obj;
                hw1 hw1Var = r9cVar.s;
                if (((li7) obj4).p2(r9cVar.f, tL_forumTopic.id, null)) {
                    uz5Var.v();
                    pw7.n(r9cVar.e).G(r9cVar.f, tL_forumTopic.id, false);
                    if (m41.a(hw1Var)) {
                        m41.z(hw1Var, 4, 0, r9cVar.h).j();
                        return;
                    }
                    return;
                }
                uz5Var.N(uz5Var2);
                return;
            case 9:
                hdc hdcVar = (hdc) obj5;
                ca7 ca7Var = (ca7) obj4;
                String str5 = (String) obj3;
                e31 e31Var = (e31) obj2;
                ca7Var.k.originalLanguage = str5;
                hdcVar.getMessagesStorage().a2(e31Var.a, ca7Var.k);
                hdcVar.M.remove(e31Var);
                ((yq2) obj).a(str5);
                return;
            case 10:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj4, (qkc) obj3, (TL_wallet.walletTransaction) obj2, (String) obj);
                return;
            case 11:
                ((WalletEngine2) obj5).lambda$prepareSend$52((skc) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                dz8 dz8Var = (dz8) obj3;
                String str6 = (String) obj2;
                qv0 qv0Var = (qv0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = o21.a;
                    webView.onPause();
                    webView.destroy();
                    am.E2(webView);
                    am.E2(dz8Var);
                    try {
                        jSONObject = new JSONObject(str6);
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                    qv0Var.a(jSONObject);
                    return;
                }
                return;
        }
    }

    public y4b(enb enbVar, TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = enbVar;
        this.e = tLObject;
        this.b = userFull;
        this.f = tL_birthday;
        this.d = tL_error;
    }

    public y4b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public y4b(Object obj, Object obj2, TLObject tLObject, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = tLObject;
        this.b = obj3;
        this.f = obj4;
    }

    public y4b(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = tLObject;
        this.e = tLObject2;
        this.f = callback;
    }
}
