package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yo0 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yo0(ap0 ap0Var, TL_stories.PrepaidGiveaway prepaidGiveaway, long j, e eVar) {
        this.a = (byte) 0;
        this.c = ap0Var;
        this.d = prepaidGiveaway;
        this.b = j;
        this.e = eVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        int i2;
        boolean z2;
        String str;
        TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway;
        long j;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ap0 ap0Var = (ap0) obj3;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = ap0Var.Z1;
                ArrayList arrayList2 = ap0Var.X1;
                TLRPC.Chat chat = ap0Var.W1;
                ArrayList arrayList3 = ap0Var.Y1;
                ArrayList arrayList4 = ap0Var.a2;
                n8 n8Var = ap0Var.l2;
                if (!n8Var.a.R) {
                    if (ap0Var.e1()) {
                        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                            tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                        } else {
                            tL_prepaidStarsGiveaway = null;
                        }
                        if (tL_prepaidStarsGiveaway != null) {
                            j = tL_prepaidStarsGiveaway.stars;
                        } else {
                            j = 0;
                        }
                        zw4 zw4Var = new zw4(ap0Var, prepaidGiveaway, tL_prepaidStarsGiveaway, this.b, j, (byte) 2);
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = nd6.M0(2131753152, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            ieVar.U = hm.S2(nd6.M0(2131753153, null));
                            alertDialog$Builder.j(nd6.M0(2131744540, null), new zg0(zw4Var, (byte) 7));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), new rn0((byte) 1));
                            alertDialog$Builder.o();
                            return;
                        }
                        return;
                    }
                    int i3 = ap0Var.c2;
                    int i4 = po0.w;
                    if (i3 == 3) {
                        Activity W = hm.W(ap0Var.getContext());
                        if (W == null) {
                            W = LaunchActivity.H1;
                        }
                        if (W != null && !W.isFinishing()) {
                            TL_stars.TL_starsGiveawayOption c1 = ap0Var.c1(ap0Var.k2);
                            int a1 = ap0Var.a1();
                            if (c1 != null) {
                                n8Var.a.setLoading(true);
                                int i5 = ap0Var.e2;
                                int i6 = t08.w;
                                if (i5 == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                e0b v = e0b.v(ap0Var.a, false);
                                int n = oo0.n(ap0Var.h2);
                                boolean z3 = ap0Var.s2;
                                boolean z4 = ap0Var.r2;
                                String str2 = ap0Var.q2;
                                wf2 wf2Var = new wf2(ap0Var, c1, (byte) 4);
                                int i7 = v.a;
                                if (!ye7.t1(i7).j5()) {
                                    e Q2 = LaunchActivity.Q();
                                    if (Q2 != null && Q2.getContext() != null) {
                                        e0b.d0(Q2.getContext(), Q2.getResourceProvider());
                                        return;
                                    } else {
                                        e0b.d0(W, null);
                                        return;
                                    }
                                }
                                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                                tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z2;
                                tL_inputStorePaymentStarsGiveaway.winners_are_visible = z3;
                                boolean z5 = true;
                                tL_inputStorePaymentStarsGiveaway.stars = c1.stars;
                                ye7.t1(i7);
                                tL_inputStorePaymentStarsGiveaway.boost_peer = ye7.m1(chat);
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 2;
                                    int size = arrayList2.size();
                                    int i8 = 0;
                                    while (i8 < size) {
                                        Object obj4 = arrayList2.get(i8);
                                        i8++;
                                        boolean z6 = z5;
                                        ArrayList<TLRPC.InputPeer> arrayList5 = tL_inputStorePaymentStarsGiveaway.additional_peers;
                                        ye7.t1(i7);
                                        arrayList5.add(ye7.l1((TLObject) obj4));
                                        z5 = z6;
                                    }
                                }
                                int size2 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size2) {
                                    Object obj5 = arrayList.get(i9);
                                    i9++;
                                    tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj5)).iso2);
                                }
                                if (!tL_inputStorePaymentStarsGiveaway.countries_iso2.isEmpty()) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 4;
                                }
                                if (z4) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 16;
                                    tL_inputStorePaymentStarsGiveaway.prize_description = str2;
                                }
                                jaa.B(i7);
                                tL_inputStorePaymentStarsGiveaway.random_id = jaa.D();
                                tL_inputStorePaymentStarsGiveaway.until_date = n;
                                tL_inputStorePaymentStarsGiveaway.currency = c1.currency;
                                tL_inputStorePaymentStarsGiveaway.amount = c1.amount;
                                tL_inputStorePaymentStarsGiveaway.users = a1;
                                if (!f21.b() && dj0.h().j() && (str = c1.store_product) != null) {
                                    ?? obj6 = new Object();
                                    obj6.b = "inapp";
                                    obj6.a = str;
                                    dj0.h().o(Arrays.asList(obj6.a()), new ou(v, wf2Var, tL_inputStorePaymentStarsGiveaway, W, (byte) 24));
                                    return;
                                }
                                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGiveaway;
                                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                JSONObject u = wx0.u(e0b.F(), false);
                                if (u != null) {
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                    tL_dataJSON.data = u.toString();
                                    tL_payments_getPaymentForm.flags |= 1;
                                }
                                tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                                ConnectionsManager.getInstance(i7).sendRequest(tL_payments_getPaymentForm, new dq8(v, wf2Var, tL_inputInvoiceStars, (byte) 19));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (ap0Var.d2 == 1) {
                        ArrayList c = oo0.c(arrayList3.size(), arrayList4);
                        for (int i10 = 0; i10 < c.size(); i10++) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i10);
                            if (tL_premiumGiftCodeOption.months == ap0Var.g2 && arrayList3.size() > 0) {
                                if (oo0.j()) {
                                    Context context = ap0Var.getContext();
                                    wqb wqbVar = ap0Var.J0;
                                    if (tL_premiumGiftCodeOption.store_product == null) {
                                        ArrayList arrayList6 = new ArrayList();
                                        int size3 = arrayList4.size();
                                        int i11 = 0;
                                        while (i11 < size3) {
                                            Object obj7 = arrayList4.get(i11);
                                            i11++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) obj7;
                                            if (tL_premiumGiftCodeOption2.months == tL_premiumGiftCodeOption.months && tL_premiumGiftCodeOption2.store_product != null) {
                                                arrayList6.add(Integer.valueOf(tL_premiumGiftCodeOption2.users));
                                            }
                                        }
                                        String join = TextUtils.join(", ", arrayList6);
                                        int i12 = tL_premiumGiftCodeOption.users;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wqbVar, context);
                                        String M02 = nd6.M0(2131753263, "BoostingReduceQuantity");
                                        ie ieVar2 = alertDialog$Builder2.a;
                                        ieVar2.S = M02;
                                        ieVar2.U = hm.S2(nd6.G(i12, "BoostingReduceUsersTextPlural", join));
                                        alertDialog$Builder2.j(nd6.M0(2131747526, "OK"), new ou9((byte) 22));
                                        alertDialog$Builder2.o();
                                        return;
                                    }
                                }
                                n8Var.b(true);
                                oo0.m(arrayList3, tL_premiumGiftCodeOption, ap0Var.W1, null, eVar, new to0(ap0Var, (byte) 0), new to0(ap0Var, (byte) 1));
                                return;
                            }
                        }
                        return;
                    } else {
                        ArrayList c2 = oo0.c(ap0Var.a1(), arrayList4);
                        for (int i13 = 0; i13 < c2.size(); i13++) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption3 = (TLRPC.TL_premiumGiftCodeOption) c2.get(i13);
                            if (tL_premiumGiftCodeOption3.months == ap0Var.g2) {
                                if (oo0.j()) {
                                    List list = ap0Var.T1;
                                    Context context2 = ap0Var.getContext();
                                    wqb wqbVar2 = ap0Var.J0;
                                    to0 to0Var = new to0(ap0Var, (byte) 2);
                                    if (tL_premiumGiftCodeOption3.store_product == null) {
                                        ArrayList arrayList7 = new ArrayList();
                                        int size4 = arrayList4.size();
                                        int i14 = 0;
                                        while (i14 < size4) {
                                            Object obj8 = arrayList4.get(i14);
                                            i14++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption4 = (TLRPC.TL_premiumGiftCodeOption) obj8;
                                            if (tL_premiumGiftCodeOption4.months == tL_premiumGiftCodeOption3.months && tL_premiumGiftCodeOption4.store_product != null && list.contains(Integer.valueOf(tL_premiumGiftCodeOption4.users))) {
                                                arrayList7.add(tL_premiumGiftCodeOption4);
                                            }
                                        }
                                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption5 = (TLRPC.TL_premiumGiftCodeOption) arrayList7.get(0);
                                        int size5 = arrayList7.size();
                                        int i15 = 0;
                                        while (i15 < size5) {
                                            Object obj9 = arrayList7.get(i15);
                                            i15++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption6 = (TLRPC.TL_premiumGiftCodeOption) obj9;
                                            int i16 = tL_premiumGiftCodeOption3.users;
                                            int i17 = tL_premiumGiftCodeOption6.users;
                                            if (i16 > i17 && i17 > tL_premiumGiftCodeOption5.users) {
                                                tL_premiumGiftCodeOption5 = tL_premiumGiftCodeOption6;
                                            }
                                        }
                                        String G = nd6.G(tL_premiumGiftCodeOption5.months, "GiftMonths", new Object[0]);
                                        int i18 = tL_premiumGiftCodeOption3.users;
                                        int i19 = tL_premiumGiftCodeOption5.users;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wqbVar2, context2);
                                        String M03 = nd6.M0(2131753263, "BoostingReduceQuantity");
                                        ie ieVar3 = alertDialog$Builder3.a;
                                        ieVar3.S = M03;
                                        ieVar3.U = hm.S2(nd6.G(i18, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i19)));
                                        alertDialog$Builder3.j(nd6.M0(2131746036, "Reduce"), new o(to0Var, tL_premiumGiftCodeOption5, (byte) 20));
                                        alertDialog$Builder3.g(nd6.M0(2131752538, "Cancel"), new ou9((byte) 22));
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                }
                                int i20 = ap0Var.e2;
                                int i21 = t08.w;
                                if (i20 == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int n2 = oo0.n(ap0Var.h2);
                                n8Var.b(true);
                                boolean z7 = ap0Var.s2;
                                boolean z8 = ap0Var.r2;
                                String str3 = ap0Var.q2;
                                to0 to0Var2 = new to0(ap0Var, (byte) 3);
                                to0 to0Var3 = new to0(ap0Var, (byte) 4);
                                boolean j2 = oo0.j();
                                int i22 = aec.t0;
                                if (!j2) {
                                    ye7 t1 = ye7.t1(i22);
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aec.t0);
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                                    TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
                                    TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                    tL_inputStorePaymentPremiumGiveaway.only_new_subscribers = z;
                                    tL_inputStorePaymentPremiumGiveaway.winners_are_visible = z7;
                                    tL_inputStorePaymentPremiumGiveaway.prize_description = str3;
                                    tL_inputStorePaymentPremiumGiveaway.until_date = n2;
                                    int i23 = tL_inputStorePaymentPremiumGiveaway.flags;
                                    tL_inputStorePaymentPremiumGiveaway.flags = i23 | 6;
                                    if (z8) {
                                        tL_inputStorePaymentPremiumGiveaway.flags = i23 | 22;
                                    }
                                    tL_inputStorePaymentPremiumGiveaway.random_id = System.currentTimeMillis();
                                    tL_inputStorePaymentPremiumGiveaway.additional_peers = new ArrayList<>();
                                    int size6 = arrayList2.size();
                                    int i24 = 0;
                                    while (i24 < size6) {
                                        Object obj10 = arrayList2.get(i24);
                                        int i25 = i24 + 1;
                                        TLObject tLObject = (TLObject) obj10;
                                        if (tLObject instanceof TLRPC.Chat) {
                                            i = size6;
                                            i2 = i25;
                                            tL_inputStorePaymentPremiumGiveaway.additional_peers.add(t1.k1(-((TLRPC.Chat) tLObject).id));
                                        } else {
                                            i = size6;
                                            i2 = i25;
                                        }
                                        size6 = i;
                                        i24 = i2;
                                    }
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = t1.k1(-chat.id);
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = t1.k1(-chat.id);
                                    tL_inputStorePaymentPremiumGiveaway.currency = tL_premiumGiftCodeOption3.currency;
                                    tL_inputStorePaymentPremiumGiveaway.amount = tL_premiumGiftCodeOption3.amount;
                                    int size7 = arrayList.size();
                                    int i26 = 0;
                                    while (i26 < size7) {
                                        Object obj11 = arrayList.get(i26);
                                        i26++;
                                        tL_inputStorePaymentPremiumGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj11)).iso2);
                                    }
                                    tL_inputInvoicePremiumGiftCode.purpose = tL_inputStorePaymentPremiumGiveaway;
                                    tL_inputInvoicePremiumGiftCode.option = tL_premiumGiftCodeOption3;
                                    JSONObject u2 = wx0.u(eVar.getResourceProvider(), false);
                                    if (u2 != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm2.theme_params = tL_dataJSON2;
                                        tL_dataJSON2.data = u2.toString();
                                        tL_payments_getPaymentForm2.flags |= 1;
                                    }
                                    tL_payments_getPaymentForm2.invoice = tL_inputInvoicePremiumGiftCode;
                                    connectionsManager.sendRequest(tL_payments_getPaymentForm2, new io0(to0Var3, t1, tL_inputInvoicePremiumGiftCode, eVar, to0Var2, (byte) 0));
                                    return;
                                }
                                ye7 t12 = ye7.t1(i22);
                                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(aec.t0);
                                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway2 = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                tL_inputStorePaymentPremiumGiveaway2.only_new_subscribers = z;
                                tL_inputStorePaymentPremiumGiveaway2.winners_are_visible = z7;
                                tL_inputStorePaymentPremiumGiveaway2.prize_description = str3;
                                tL_inputStorePaymentPremiumGiveaway2.until_date = n2;
                                int i27 = tL_inputStorePaymentPremiumGiveaway2.flags;
                                tL_inputStorePaymentPremiumGiveaway2.flags = i27 | 6;
                                if (z8) {
                                    tL_inputStorePaymentPremiumGiveaway2.flags = i27 | 22;
                                }
                                tL_inputStorePaymentPremiumGiveaway2.random_id = System.currentTimeMillis();
                                tL_inputStorePaymentPremiumGiveaway2.additional_peers = new ArrayList<>();
                                int size8 = arrayList2.size();
                                int i28 = 0;
                                while (i28 < size8) {
                                    Object obj12 = arrayList2.get(i28);
                                    i28++;
                                    TLObject tLObject2 = (TLObject) obj12;
                                    if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_inputStorePaymentPremiumGiveaway2.additional_peers.add(t12.k1(-((TLRPC.Chat) tLObject2).id));
                                    }
                                }
                                tL_inputStorePaymentPremiumGiveaway2.boost_peer = t12.k1(-chat.id);
                                int size9 = arrayList.size();
                                int i29 = 0;
                                while (i29 < size9) {
                                    Object obj13 = arrayList.get(i29);
                                    i29++;
                                    tL_inputStorePaymentPremiumGiveaway2.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj13)).iso2);
                                }
                                ?? obj14 = new Object();
                                obj14.b = "inapp";
                                obj14.a = tL_premiumGiftCodeOption3.store_product;
                                dj0.h().o(Arrays.asList(obj14.a()), new ki(tL_inputStorePaymentPremiumGiveaway2, tL_premiumGiftCodeOption3, connectionsManager2, to0Var3, to0Var2, eVar, (byte) 3));
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 1:
                e33 e33Var = (e33) obj3;
                c61 c61Var = (c61) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, e33Var.J0, (Context) obj2);
                String M04 = nd6.M0(2131748520, null);
                ie ieVar4 = alertDialog$Builder4.a;
                ieVar4.S = M04;
                ieVar4.U = nd6.M0(2131748521, null);
                alertDialog$Builder4.j(nd6.M0(2131745719, null), new qt0(e33Var, c61Var, this.b, (byte) 2));
                alertDialog$Builder4.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                return;
            default:
                bl3 bl3Var = (bl3) obj3;
                bl3Var.finishPreviewFragment();
                hm.d3(new gc7(bl3Var, (ee7) obj2, (TLRPC.Dialog) obj, this.b, (byte) 7), 100L);
                return;
        }
    }

    public yo0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
