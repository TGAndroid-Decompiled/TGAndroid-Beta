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
public final class y3b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public y3b(ahb ahbVar, qd qdVar, TLObject tLObject, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TLRPC.TL_error tL_error) {
        this.a = (byte) 5;
        this.c = ahbVar;
        this.b = qdVar;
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
        xx9 xx9Var = null;
        r4 = null;
        TL_stars.SavedStarGift savedStarGift = null;
        int i = 0;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.b;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                o4b o4bVar = (o4b) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                yjc yjcVar = (yjc) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) obj;
                if (tL_error != null) {
                    yjcVar.a(Boolean.FALSE, tL_error.text);
                    return;
                }
                if (tLObject instanceof TLRPC.PaymentForm) {
                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                    paymentForm.invoice.recurring = true;
                    kh7.s1(o4bVar.a).k4(paymentForm.users, false);
                    pVar = new p(paymentForm, tL_inputInvoiceStars, null);
                } else if (tLObject instanceof TLRPC.PaymentReceipt) {
                    pVar = new p((TLRPC.PaymentReceipt) tLObject);
                }
                if (pVar != null) {
                    pVar.a1 = new eqa(yjcVar, (byte) 7);
                    e Q = LaunchActivity.Q();
                    if (Q != 0) {
                        if (pl.u1(Q)) {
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
                yjcVar.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                return;
            case 1:
                List list = (List) obj5;
                yjc yjcVar2 = (yjc) obj3;
                TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup = (TLRPC.TL_inputStorePaymentStarsTopup) obj4;
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    ef4.b("StarsController.buy queryProductDetails done: no products");
                    pl.e3(new z55(yjcVar2, (byte) 4));
                    return;
                }
                nv8 nv8Var = (nv8) list.get(0);
                kv8 a = nv8Var.a();
                if (a == null) {
                    ef4.b("StarsController.buy queryProductDetails done: no details");
                    pl.e3(new z55(yjcVar2, (byte) 5));
                    return;
                }
                tL_inputStorePaymentStarsTopup.currency = a.c;
                tL_inputStorePaymentStarsTopup.amount = (long) (Math.pow(10.0d, bj0.h().g(tL_starsTopupOption.currency)) * (a.b / 1000000.0d));
                bj0.h().c(nv8Var.c, new tw(yjcVar2, (byte) 17));
                bj0.h().h = new z55(yjcVar2, (byte) 6);
                ef4.b("StarsController.buy launchBillingFlow");
                bj0 h = bj0.h();
                k5 a2 = k5.a(nic.t0);
                y17 y17Var = new y17((byte) 7, false);
                y17Var.V((nv8) list.get(0));
                h.k(activity, a2, tL_inputStorePaymentStarsTopup, Collections.singletonList(y17Var.v()));
                return;
            case 2:
                TLObject tLObject2 = (TLObject) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj3;
                fkc fkcVar = (fkc) obj;
                int i2 = ((o4b) obj5).a;
                ((qd) obj4).dismiss();
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    kh7.s1(i2).k4(tL_payments_savedStarGifts.users, false);
                    kh7.s1(i2).d4(tL_payments_savedStarGifts.chats, false);
                    while (i < tL_payments_savedStarGifts.gifts.size()) {
                        TL_stars.SavedStarGift savedStarGift2 = tL_payments_savedStarGifts.gifts.get(i);
                        if (((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) && ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id == savedStarGift2.msg_id) || ((inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) && ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id == savedStarGift2.saved_id)) {
                            savedStarGift = savedStarGift2;
                        } else {
                            i++;
                        }
                    }
                }
                fkcVar.a(savedStarGift);
                return;
            case 3:
                zbb zbbVar = (zbb) obj5;
                String str2 = (String) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                TLObject tLObject3 = (TLObject) obj2;
                TextView textView = (TextView) obj;
                zbbVar.f2 = 0;
                String str3 = zbbVar.e2;
                if (str3 != null && str3.equals(str2)) {
                    if (tL_error2 == null && (tLObject3 instanceof TLRPC.TL_boolTrue)) {
                        textView.setText(ag6.M0(2131748981, null));
                        jwb.X(textView, lvb.w6, zbbVar.H0);
                        zbbVar.g2 = true;
                        return;
                    }
                    textView.setText(ag6.M0(2131748976, null));
                    jwb.X(textView, lvb.p7, zbbVar.H0);
                    zbbVar.g2 = false;
                    return;
                }
                return;
            case 4:
                TLObject tLObject4 = (TLObject) obj2;
                ArrayList arrayList = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj;
                String str4 = ((TLRPC.TL_messages_getStickers) obj4).emoticon;
                gcb gcbVar = ((fcb) obj5).a;
                if (str4.equals(gcbVar.S)) {
                    gcbVar.P = 0;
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
                            gcbVar.J.put(arrayList, gcbVar.S);
                            if (size == 0) {
                                gcbVar.K.add(arrayList);
                            }
                            gcbVar.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ahb ahbVar = (ahb) obj5;
                TLObject tLObject5 = (TLObject) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                fhb fhbVar = ahbVar.a0;
                ((qd) obj3).dismiss();
                if (tLObject5 instanceof TL_phone.groupCallStreamRtmpUrl) {
                    v33[] v33VarArr = new v33[1];
                    Context context = ahbVar.getContext();
                    int i3 = fhb.T1;
                    int i4 = fhbVar.a;
                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject5;
                    if (!fhbVar.B1) {
                        xx9Var = new xx9(ahbVar, v33VarArr, (byte) 15);
                    }
                    v33 v33Var = new v33(context, i4, getgroupcallstreamrtmpurl, groupcallstreamrtmpurl, xx9Var, new w73());
                    v33VarArr[0] = v33Var;
                    v33Var.show();
                    return;
                } else if (tL_error3 != null) {
                    cy0 cy0Var = fhbVar.c;
                    int i5 = fhb.T1;
                    new c41(cy0Var, fhbVar.H0).g0(tL_error3, true);
                    return;
                } else {
                    return;
                }
            case 6:
                emb embVar = (emb) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj3;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                        u31 I = c41.b0(S).I(2131624034, ag6.M0(2131746532, null), ag6.M0(2131746531, null));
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
                        ak7.a0(embVar.a).m2(userFull, false);
                    }
                    if (tL_error4 != null && (str = tL_error4.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(embVar.b.getContext());
                        String M0 = ag6.M0(2131746528, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131746529, null);
                        a10.u(null, 2131747505, alertDialog$Builder, null);
                        return;
                    }
                    zt2.u(null, 2131743475, c41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            case 7:
                ((xzb) obj5).e((ViewGroup) obj4, (hvb) obj3, (rm0) obj2, (oib) obj);
                return;
            case 8:
                x8c x8cVar = (x8c) obj5;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj3;
                ny5 ny5Var = (ny5) obj2;
                ny5 ny5Var2 = (ny5) obj;
                bw1 bw1Var = x8cVar.s;
                if (((kh7) obj4).p2(x8cVar.f, tL_forumTopic.id, null)) {
                    ny5Var.v();
                    qv7.n(x8cVar.e).G(x8cVar.f, tL_forumTopic.id, false);
                    if (c41.a(bw1Var)) {
                        c41.z(bw1Var, 4, 0, x8cVar.h).j();
                        return;
                    }
                    return;
                }
                ny5Var.N(ny5Var2);
                return;
            case 9:
                ncc nccVar = (ncc) obj5;
                e97 e97Var = (e97) obj4;
                String str5 = (String) obj3;
                u21 u21Var = (u21) obj2;
                e97Var.k.originalLanguage = str5;
                nccVar.getMessagesStorage().a2(u21Var.a, e97Var.k);
                nccVar.M.remove(u21Var);
                ((qq2) obj).a(str5);
                return;
            case 10:
                ((WalletEngine2) obj5).lambda$emulateSendNFT$22((AtomicBoolean) obj4, (yjc) obj3, (TL_wallet.walletTransaction) obj2, (String) obj);
                return;
            case 11:
                ((WalletEngine2) obj5).lambda$prepareSend$52((akc) obj4, (TL_wallet.sendTransfer) obj3, (String) obj2, (String) obj);
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                WebView webView = (WebView) obj4;
                yx8 yx8Var = (yx8) obj3;
                String str6 = (String) obj2;
                gv0 gv0Var = (gv0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    boolean z = e21.a;
                    webView.onPause();
                    webView.destroy();
                    pl.D2(webView);
                    pl.D2(yx8Var);
                    try {
                        jSONObject = new JSONObject(str6);
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                    gv0Var.a(jSONObject);
                    return;
                }
                return;
        }
    }

    public y3b(emb embVar, TLObject tLObject, TLRPC.UserFull userFull, TL_account.TL_birthday tL_birthday, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = embVar;
        this.e = tLObject;
        this.b = userFull;
        this.f = tL_birthday;
        this.d = tL_error;
    }

    public y3b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public y3b(Object obj, Object obj2, TLObject tLObject, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = tLObject;
        this.b = obj3;
        this.f = obj4;
    }

    public y3b(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = tLObject;
        this.e = tLObject2;
        this.f = callback;
    }
}
