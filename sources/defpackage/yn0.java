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
public final class yn0 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yn0(ao0 ao0Var, TL_stories.PrepaidGiveaway prepaidGiveaway, long j, e eVar) {
        this.a = (byte) 0;
        this.c = ao0Var;
        this.d = prepaidGiveaway;
        this.b = j;
        this.e = eVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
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
                ao0 ao0Var = (ao0) obj3;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = ao0Var.Z1;
                ArrayList arrayList2 = ao0Var.X1;
                TLRPC.Chat chat = ao0Var.W1;
                ArrayList arrayList3 = ao0Var.Y1;
                ArrayList arrayList4 = ao0Var.a2;
                n8 n8Var = ao0Var.l2;
                if (!n8Var.a.R) {
                    if (ao0Var.e1()) {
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
                        ew4 ew4Var = new ew4(ao0Var, prepaidGiveaway, tL_prepaidStarsGiveaway, this.b, j, (byte) 2);
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = sc6.M0(2131753176, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            hdVar.U = gl.T2(sc6.M0(2131753177, null));
                            alertDialog$Builder.j(sc6.M0(2131744564, null), new tg0(ew4Var, (byte) 5));
                            alertDialog$Builder.g(sc6.M0(2131752562, null), new rm0((byte) 1));
                            alertDialog$Builder.o();
                            return;
                        }
                        return;
                    }
                    int i2 = ao0Var.c2;
                    int i3 = pn0.w;
                    byte b2 = 2;
                    byte b3 = 16;
                    if (i2 == 3) {
                        Activity X = gl.X(ao0Var.getContext());
                        if (X == null) {
                            X = LaunchActivity.H1;
                        }
                        if (X != null && !X.isFinishing()) {
                            TL_stars.TL_starsGiveawayOption c1 = ao0Var.c1(ao0Var.k2);
                            int a1 = ao0Var.a1();
                            if (c1 != null) {
                                n8Var.a.setLoading(true);
                                int i4 = ao0Var.e2;
                                int i5 = h08.w;
                                if (i4 == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                wza v = wza.v(ao0Var.a, false);
                                int n = on0.n(ao0Var.h2);
                                boolean z3 = ao0Var.s2;
                                boolean z4 = ao0Var.r2;
                                String str2 = ao0Var.q2;
                                ze2 ze2Var = new ze2(ao0Var, c1, (byte) 2);
                                int i6 = v.a;
                                if (!ce7.s1(i6).i5()) {
                                    e Q2 = LaunchActivity.Q();
                                    if (Q2 != null && Q2.getContext() != null) {
                                        wza.d0(Q2.getContext(), Q2.getResourceProvider());
                                        return;
                                    } else {
                                        wza.d0(X, null);
                                        return;
                                    }
                                }
                                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                                tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z2;
                                tL_inputStorePaymentStarsGiveaway.winners_are_visible = z3;
                                tL_inputStorePaymentStarsGiveaway.stars = c1.stars;
                                ce7.s1(i6);
                                tL_inputStorePaymentStarsGiveaway.boost_peer = ce7.l1(chat);
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 2;
                                    int size = arrayList2.size();
                                    int i7 = 0;
                                    while (i7 < size) {
                                        Object obj4 = arrayList2.get(i7);
                                        i7++;
                                        ArrayList<TLRPC.InputPeer> arrayList5 = tL_inputStorePaymentStarsGiveaway.additional_peers;
                                        ce7.s1(i6);
                                        arrayList5.add(ce7.k1((TLObject) obj4));
                                    }
                                }
                                int size2 = arrayList.size();
                                int i8 = 0;
                                while (i8 < size2) {
                                    Object obj5 = arrayList.get(i8);
                                    i8++;
                                    tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj5)).iso2);
                                }
                                if (!tL_inputStorePaymentStarsGiveaway.countries_iso2.isEmpty()) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 4;
                                }
                                if (z4) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 16;
                                    tL_inputStorePaymentStarsGiveaway.prize_description = str2;
                                }
                                eaa.B(i6);
                                tL_inputStorePaymentStarsGiveaway.random_id = eaa.D();
                                tL_inputStorePaymentStarsGiveaway.until_date = n;
                                tL_inputStorePaymentStarsGiveaway.currency = c1.currency;
                                tL_inputStorePaymentStarsGiveaway.amount = c1.amount;
                                tL_inputStorePaymentStarsGiveaway.users = a1;
                                if (!g11.b() && di0.h().j() && (str = c1.store_product) != null) {
                                    ?? obj6 = new Object();
                                    obj6.b = "inapp";
                                    obj6.a = str;
                                    di0.h().o(Arrays.asList(obj6.a()), new ot(v, ze2Var, tL_inputStorePaymentStarsGiveaway, X, (byte) 24));
                                    return;
                                }
                                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGiveaway;
                                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                JSONObject u = xw0.u(wza.F(), false);
                                if (u != null) {
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                    tL_dataJSON.data = u.toString();
                                    tL_payments_getPaymentForm.flags |= 1;
                                }
                                tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                                ConnectionsManager.getInstance(i6).sendRequest(tL_payments_getPaymentForm, new qp8(v, ze2Var, tL_inputInvoiceStars, (byte) 20));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (ao0Var.d2 == 1) {
                        ArrayList c = on0.c(arrayList3.size(), arrayList4);
                        int i9 = 0;
                        while (i9 < c.size()) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i9);
                            if (tL_premiumGiftCodeOption.months == ao0Var.g2 && arrayList3.size() > 0) {
                                if (on0.j()) {
                                    Context context = ao0Var.getContext();
                                    kqb kqbVar = ao0Var.J0;
                                    if (tL_premiumGiftCodeOption.store_product == null) {
                                        ArrayList arrayList6 = new ArrayList();
                                        int size3 = arrayList4.size();
                                        int i10 = 0;
                                        while (i10 < size3) {
                                            Object obj7 = arrayList4.get(i10);
                                            i10++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) obj7;
                                            if (tL_premiumGiftCodeOption2.months == tL_premiumGiftCodeOption.months && tL_premiumGiftCodeOption2.store_product != null) {
                                                arrayList6.add(Integer.valueOf(tL_premiumGiftCodeOption2.users));
                                            }
                                        }
                                        String join = TextUtils.join(", ", arrayList6);
                                        int i11 = tL_premiumGiftCodeOption.users;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, kqbVar, context);
                                        String M02 = sc6.M0(2131753287, "BoostingReduceQuantity");
                                        hd hdVar2 = alertDialog$Builder2.a;
                                        hdVar2.S = M02;
                                        hdVar2.U = gl.T2(sc6.G(i11, "BoostingReduceUsersTextPlural", join));
                                        alertDialog$Builder2.j(sc6.M0(2131747550, "OK"), new eu9(b3));
                                        alertDialog$Builder2.o();
                                        return;
                                    }
                                }
                                n8Var.b(true);
                                on0.m(arrayList3, tL_premiumGiftCodeOption, ao0Var.W1, null, eVar, new tn0(ao0Var, (byte) 0), new tn0(ao0Var, (byte) 1));
                                return;
                            }
                            i9++;
                            b3 = 16;
                        }
                        return;
                    } else {
                        ArrayList c2 = on0.c(ao0Var.a1(), arrayList4);
                        int i12 = 0;
                        while (i12 < c2.size()) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption3 = (TLRPC.TL_premiumGiftCodeOption) c2.get(i12);
                            if (tL_premiumGiftCodeOption3.months == ao0Var.g2) {
                                if (on0.j()) {
                                    List list = ao0Var.T1;
                                    Context context2 = ao0Var.getContext();
                                    kqb kqbVar2 = ao0Var.J0;
                                    tn0 tn0Var = new tn0(ao0Var, b2);
                                    if (tL_premiumGiftCodeOption3.store_product == null) {
                                        ArrayList arrayList7 = new ArrayList();
                                        int size4 = arrayList4.size();
                                        int i13 = 0;
                                        while (i13 < size4) {
                                            Object obj8 = arrayList4.get(i13);
                                            i13++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption4 = (TLRPC.TL_premiumGiftCodeOption) obj8;
                                            if (tL_premiumGiftCodeOption4.months == tL_premiumGiftCodeOption3.months && tL_premiumGiftCodeOption4.store_product != null && list.contains(Integer.valueOf(tL_premiumGiftCodeOption4.users))) {
                                                arrayList7.add(tL_premiumGiftCodeOption4);
                                            }
                                        }
                                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption5 = (TLRPC.TL_premiumGiftCodeOption) arrayList7.get(0);
                                        int size5 = arrayList7.size();
                                        int i14 = 0;
                                        while (i14 < size5) {
                                            Object obj9 = arrayList7.get(i14);
                                            i14++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption6 = (TLRPC.TL_premiumGiftCodeOption) obj9;
                                            int i15 = tL_premiumGiftCodeOption3.users;
                                            int i16 = tL_premiumGiftCodeOption6.users;
                                            if (i15 > i16 && i16 > tL_premiumGiftCodeOption5.users) {
                                                tL_premiumGiftCodeOption5 = tL_premiumGiftCodeOption6;
                                            }
                                        }
                                        String G = sc6.G(tL_premiumGiftCodeOption5.months, "GiftMonths", new Object[0]);
                                        int i17 = tL_premiumGiftCodeOption3.users;
                                        int i18 = tL_premiumGiftCodeOption5.users;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, kqbVar2, context2);
                                        String M03 = sc6.M0(2131753287, "BoostingReduceQuantity");
                                        hd hdVar3 = alertDialog$Builder3.a;
                                        hdVar3.S = M03;
                                        hdVar3.U = gl.T2(sc6.G(i17, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i18)));
                                        alertDialog$Builder3.j(sc6.M0(2131746060, "Reduce"), new o(tn0Var, tL_premiumGiftCodeOption5, (byte) 20));
                                        alertDialog$Builder3.g(sc6.M0(2131752562, "Cancel"), new eu9((byte) 16));
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                }
                                int i19 = ao0Var.e2;
                                int i20 = h08.w;
                                if (i19 == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int n2 = on0.n(ao0Var.h2);
                                n8Var.b(true);
                                boolean z5 = ao0Var.s2;
                                boolean z6 = ao0Var.r2;
                                String str3 = ao0Var.q2;
                                tn0 tn0Var2 = new tn0(ao0Var, (byte) 3);
                                tn0 tn0Var3 = new tn0(ao0Var, (byte) 4);
                                boolean j2 = on0.j();
                                int i21 = pdc.t0;
                                if (!j2) {
                                    ce7 s1 = ce7.s1(i21);
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pdc.t0);
                                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                                    TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
                                    TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                    tL_inputStorePaymentPremiumGiveaway.only_new_subscribers = z;
                                    tL_inputStorePaymentPremiumGiveaway.winners_are_visible = z5;
                                    tL_inputStorePaymentPremiumGiveaway.prize_description = str3;
                                    tL_inputStorePaymentPremiumGiveaway.until_date = n2;
                                    int i22 = tL_inputStorePaymentPremiumGiveaway.flags;
                                    tL_inputStorePaymentPremiumGiveaway.flags = i22 | 6;
                                    if (z6) {
                                        tL_inputStorePaymentPremiumGiveaway.flags = i22 | 22;
                                    }
                                    tL_inputStorePaymentPremiumGiveaway.random_id = System.currentTimeMillis();
                                    tL_inputStorePaymentPremiumGiveaway.additional_peers = new ArrayList<>();
                                    int size6 = arrayList2.size();
                                    int i23 = 0;
                                    while (i23 < size6) {
                                        Object obj10 = arrayList2.get(i23);
                                        int i24 = i23 + 1;
                                        TLObject tLObject = (TLObject) obj10;
                                        if (tLObject instanceof TLRPC.Chat) {
                                            i = i24;
                                            tL_inputStorePaymentPremiumGiveaway.additional_peers.add(s1.j1(-((TLRPC.Chat) tLObject).id));
                                        } else {
                                            i = i24;
                                        }
                                        i23 = i;
                                    }
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = s1.j1(-chat.id);
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = s1.j1(-chat.id);
                                    tL_inputStorePaymentPremiumGiveaway.currency = tL_premiumGiftCodeOption3.currency;
                                    tL_inputStorePaymentPremiumGiveaway.amount = tL_premiumGiftCodeOption3.amount;
                                    int size7 = arrayList.size();
                                    int i25 = 0;
                                    while (i25 < size7) {
                                        Object obj11 = arrayList.get(i25);
                                        i25++;
                                        tL_inputStorePaymentPremiumGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj11)).iso2);
                                    }
                                    tL_inputInvoicePremiumGiftCode.purpose = tL_inputStorePaymentPremiumGiveaway;
                                    tL_inputInvoicePremiumGiftCode.option = tL_premiumGiftCodeOption3;
                                    JSONObject u2 = xw0.u(eVar.getResourceProvider(), false);
                                    if (u2 != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                                        tL_payments_getPaymentForm2.theme_params = tL_dataJSON2;
                                        tL_dataJSON2.data = u2.toString();
                                        tL_payments_getPaymentForm2.flags |= 1;
                                    }
                                    tL_payments_getPaymentForm2.invoice = tL_inputInvoicePremiumGiftCode;
                                    connectionsManager.sendRequest(tL_payments_getPaymentForm2, new in0(tn0Var3, s1, tL_inputInvoicePremiumGiftCode, eVar, tn0Var2, (byte) 0));
                                    return;
                                }
                                ce7 s12 = ce7.s1(i21);
                                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(pdc.t0);
                                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway2 = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                tL_inputStorePaymentPremiumGiveaway2.only_new_subscribers = z;
                                tL_inputStorePaymentPremiumGiveaway2.winners_are_visible = z5;
                                tL_inputStorePaymentPremiumGiveaway2.prize_description = str3;
                                tL_inputStorePaymentPremiumGiveaway2.until_date = n2;
                                int i26 = tL_inputStorePaymentPremiumGiveaway2.flags;
                                tL_inputStorePaymentPremiumGiveaway2.flags = i26 | 6;
                                if (z6) {
                                    tL_inputStorePaymentPremiumGiveaway2.flags = i26 | 22;
                                }
                                tL_inputStorePaymentPremiumGiveaway2.random_id = System.currentTimeMillis();
                                tL_inputStorePaymentPremiumGiveaway2.additional_peers = new ArrayList<>();
                                int size8 = arrayList2.size();
                                int i27 = 0;
                                while (i27 < size8) {
                                    Object obj12 = arrayList2.get(i27);
                                    i27++;
                                    TLObject tLObject2 = (TLObject) obj12;
                                    if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_inputStorePaymentPremiumGiveaway2.additional_peers.add(s12.j1(-((TLRPC.Chat) tLObject2).id));
                                    }
                                }
                                tL_inputStorePaymentPremiumGiveaway2.boost_peer = s12.j1(-chat.id);
                                int size9 = arrayList.size();
                                int i28 = 0;
                                while (i28 < size9) {
                                    Object obj13 = arrayList.get(i28);
                                    i28++;
                                    tL_inputStorePaymentPremiumGiveaway2.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj13)).iso2);
                                }
                                ?? obj14 = new Object();
                                obj14.b = "inapp";
                                obj14.a = tL_premiumGiftCodeOption3.store_product;
                                di0.h().o(Arrays.asList(obj14.a()), new jh(tL_inputStorePaymentPremiumGiveaway2, tL_premiumGiftCodeOption3, connectionsManager2, tn0Var3, tn0Var2, eVar, (byte) 3));
                                return;
                            }
                            i12++;
                            b2 = b2;
                        }
                        return;
                    }
                }
                return;
            case 1:
                h23 h23Var = (h23) obj3;
                d51 d51Var = (d51) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, h23Var.J0, (Context) obj2);
                String M04 = sc6.M0(2131748544, null);
                hd hdVar4 = alertDialog$Builder4.a;
                hdVar4.S = M04;
                hdVar4.U = sc6.M0(2131748545, null);
                alertDialog$Builder4.j(sc6.M0(2131745743, null), new ps0(h23Var, d51Var, this.b, (byte) 2));
                alertDialog$Builder4.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                return;
            default:
                dk3 dk3Var = (dk3) obj3;
                dk3Var.finishPreviewFragment();
                gl.e3(new jb7(dk3Var, (id7) obj2, (TLRPC.Dialog) obj, this.b, (byte) 7), 100L);
                return;
        }
    }

    public yn0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
