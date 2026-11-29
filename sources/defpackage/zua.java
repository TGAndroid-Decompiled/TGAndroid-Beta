package defpackage;

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;
public final class zua implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public zua(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.d = obj6;
    }

    @Override
    public final void run() {
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        String str;
        e S;
        String str2;
        byte b = this.a;
        boolean z = true;
        Object obj = this.d;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                final sxa sxaVar = (sxa) obj6;
                TLObject tLObject = (TLObject) obj5;
                final CharSequence charSequence = (CharSequence) obj4;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                sxaVar.getClass();
                if (tLObject instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList = paymentForm.invoice.prices;
                    int size = arrayList.size();
                    long j = 0;
                    int i = 0;
                    while (i < size) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                        i++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout = new LinearLayout(sxaVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(hm.L(23.0f), 0, hm.L(23.0f), 0);
                    TextView b2 = k3f.b(sxaVar.getContext(), 16.0f, brb.j5, false, null);
                    b2.setText(nd6.M0(2131749967, null));
                    linearLayout.addView(b2, dve.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    hmb hmbVar = new hmb(sxaVar.getContext(), sxaVar.J0);
                    fmb b3 = hmbVar.b(charSequence);
                    b3.setFilled(true);
                    osa osaVar = (osa) b3.getChildAt(0);
                    osaVar.setTextSize(1, 12.0f);
                    osaVar.setGravity(17);
                    linearLayout.addView(hmbVar, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sxaVar.J0, sxaVar.getContext());
                    alertDialog$Builder.a.S = nd6.M0(2131749966, null);
                    alertDialog$Builder.n(linearLayout);
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    final long j2 = j;
                    alertDialog$Builder.j(h2b.T0(nd6.a0(null, null, 2131749968, Integer.valueOf((int) j))), new fe() {
                        @Override
                        public final void v(ie ieVar, int i2) {
                            sxa sxaVar2 = sxa.this;
                            sxaVar2.getClass();
                            l11 g = ieVar.g(-1, true, true);
                            g.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(sxaVar2.a).sendRequest(tL_payments_sendStarsForm, new xi3(sxaVar2, g, ieVar, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder.o();
                    return;
                } else if (tL_error != null) {
                    sxaVar.j().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 1:
                sxa sxaVar2 = (sxa) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                uy4[] uy4VarArr = (uy4[]) obj4;
                Long l = (Long) obj3;
                cu9 cu9Var = (cu9) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    ye7.t1(sxaVar2.a).k4(tL_users_userFull.users, false);
                    ye7.t1(sxaVar2.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        b10.v(nd6.a0(null, null, 2131743365, fh3.s(l.longValue())), new d41(uy4VarArr[0].c, sxaVar2.J0), 2131624012, 36);
                        return;
                    } else {
                        cu9Var.run();
                        return;
                    }
                }
                v31 Z = sxaVar2.j().Z(tL_error2);
                Z.u = true;
                Z.j();
                return;
            case 2:
                e0b e0bVar = (e0b) obj6;
                List list = (List) obj5;
                wf2 wf2Var = (wf2) obj4;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj3;
                gj0 gj0Var = (gj0) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    hm.c3(new xya(wf2Var, (byte) 0));
                    return;
                }
                kr8 kr8Var = (kr8) list.get(0);
                if (kr8Var.a() == null) {
                    hm.c3(new xya(wf2Var, (byte) 1));
                    return;
                }
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                ConnectionsManager.getInstance(e0bVar.a).sendRequest(tL_payments_canPurchaseStore, new mo0(kr8Var, gj0Var, (kfc) wf2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 4));
                return;
            case 3:
                ((boolean[]) obj5)[0] = true;
                ((e0b) obj6).Y((s67) obj4, (TLRPC.InputInvoice) obj3, (TLRPC.TL_payments_paymentFormStars) obj2, new p72((rfc) obj, (byte) 5));
                return;
            case 4:
                e0b e0bVar2 = (e0b) obj6;
                Runnable runnable = (Runnable) obj5;
                s67 s67Var = (s67) obj4;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj3;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) obj2;
                rfc rfcVar = (rfc) obj;
                if (!e0bVar2.e) {
                    e0b.c("NO_BALANCE");
                    runnable.run();
                    return;
                }
                e0bVar2.X(s67Var, inputInvoice, tL_payments_paymentFormStars, runnable, rfcVar);
                return;
            case 5:
                e0b e0bVar3 = (e0b) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                s67 s67Var2 = (s67) obj4;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) obj3;
                zo1 zo1Var = (zo1) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_payments_paymentFormStars) {
                    e0bVar3.X(s67Var2, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject3, zo1Var, null);
                } else {
                    if (tL_error3 == null) {
                        str = "NO_PAYMENT_FORM";
                    } else {
                        str = tL_error3.text;
                    }
                    e0b.c(str);
                }
                zo1Var.run();
                return;
            case 6:
                uza uzaVar = (uza) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj4;
                vza vzaVar = (vza) obj3;
                rfc rfcVar2 = (rfc) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                long j3 = uzaVar.b;
                int i2 = uzaVar.a;
                HashMap hashMap = uzaVar.h;
                ArrayList arrayList2 = uzaVar.e;
                uzaVar.k = false;
                if (tLObject4 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject4;
                    arrayList2.remove(tL_starGiftCollection);
                    arrayList2.add(tL_starGiftCollection2);
                    hashMap.remove(-1);
                    int i3 = tL_starGiftCollection2.collection_id;
                    vzaVar.d = i3;
                    hashMap.put(Integer.valueOf(i3), vzaVar);
                    uzaVar.j();
                    op7.f(i2).k(233, Long.valueOf(j3), uzaVar);
                    rfcVar2.a(tL_starGiftCollection2);
                    return;
                }
                if (tL_error4 != null && (S = LaunchActivity.S()) != null) {
                    d41.b0(S).g0(tL_error4, false);
                }
                arrayList2.remove(tL_starGiftCollection);
                hashMap.remove(-1);
                uzaVar.j();
                op7.f(i2).k(233, Long.valueOf(j3), uzaVar);
                return;
            case 7:
                p7b p7bVar = (p7b) obj6;
                TLObject tLObject5 = (TLObject) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                int[] iArr = (int[]) obj;
                if ((tLObject5 instanceof TLRPC.TL_stickers_suggestedShortName) && (str2 = ((TLRPC.TL_stickers_suggestedShortName) tLObject5).short_name) != null) {
                    editTextBoldCursor.setText(str2);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    p7bVar.F0(textView, editTextBoldCursor.getText().toString(), true);
                } else {
                    z = false;
                }
                textView2.setVisibility(0);
                editTextBoldCursor.setPadding(textView2.getMeasuredWidth(), hm.L(4.0f), 0, 0);
                if (!z) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                return;
            case 8:
                s8b s8bVar = (s8b) obj6;
                ArrayList arrayList3 = (ArrayList) obj5;
                HashSet hashSet = (HashSet) obj;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) s8bVar.e);
                sb.append("{");
                sb.append(s8bVar.d);
                sb.append("} preloadCache {");
                sb.append(z8b.k0(arrayList3));
                mk9.s("}", sb);
                ArrayList arrayList4 = s8bVar.g;
                arrayList4.clear();
                arrayList4.addAll((ArrayList) obj4);
                s8bVar.t = false;
                int i4 = s8bVar.c;
                ye7.t1(i4).k4((ArrayList) obj3, true);
                ye7.t1(i4).d4((ArrayList) obj2, true);
                if (s8bVar.v) {
                    s8bVar.v = false;
                    s8bVar.y = null;
                    s8bVar.j();
                    return;
                }
                s8bVar.m.addAll(hashSet);
                s8bVar.k.clear();
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    s8bVar.t((s67) arrayList3.get(i5), true);
                }
                s8bVar.d(false);
                r8b r8bVar = s8bVar.y;
                if (r8bVar != null) {
                    r8bVar.a(0);
                    s8bVar.y = null;
                }
                op7.f(i4).k(330, s8bVar);
                return;
            case 9:
                ((VideoSource) obj6).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) obj5, (Integer) obj4, (VideoSource.AspectRatio) obj3, (Integer) obj2, (Integer) obj);
                return;
            case 10:
                ((WalletEngine2) obj6).lambda$prepareTonConnectTransferPair$8((byte[]) obj5, (r65) obj4, (String) obj3, (r65) obj2, (kfc) obj);
                return;
            case 11:
                ((WalletEngine2) obj6).lambda$prepareSendNFT$29((String) obj5, (String) obj4, (String) obj3, (byte[]) obj2, (kfc) obj);
                return;
            default:
                TLObject tLObject6 = (TLObject) obj5;
                ye7 ye7Var = (ye7) obj4;
                TLRPC.User[] userArr = (TLRPC.User[]) obj3;
                yzc yzcVar = (yzc) obj2;
                f62 f62Var = (f62) obj;
                ((int[]) obj6)[0] = 0;
                if (tLObject6 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject6;
                    ye7Var.k4(tL_contacts_resolvedPeer.users, false);
                    ye7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User Y1 = ye7Var.Y1(Long.valueOf(fh3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = Y1;
                    if (Y1 != null) {
                        yzcVar.run();
                        return;
                    }
                }
                f62Var.a(null);
                return;
        }
    }
}
