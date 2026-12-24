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
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xq0 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xq0(zq0 zq0Var, TL_stories.PrepaidGiveaway prepaidGiveaway, long j, e eVar) {
        this.a = (byte) 0;
        this.c = zq0Var;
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
                zq0 zq0Var = (zq0) obj3;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = zq0Var.Y1;
                ArrayList arrayList2 = zq0Var.W1;
                TLRPC.Chat chat = zq0Var.V1;
                ArrayList arrayList3 = zq0Var.X1;
                ArrayList arrayList4 = zq0Var.Z1;
                p8 p8Var = zq0Var.k2;
                if (!p8Var.a.U) {
                    if (zq0Var.Z0()) {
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
                        f55 f55Var = new f55(zq0Var, prepaidGiveaway, tL_prepaidStarsGiveaway, this.b, j, (byte) 2);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = xo6.M0(2131753146, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            efVar.X = cn.W2(xo6.M0(2131753147, null));
                            alertDialog$Builder.j(xo6.M0(2131744365, null), new wg0(f55Var, (byte) 8));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), new po0((byte) 3));
                            alertDialog$Builder.o();
                            return;
                        }
                        return;
                    }
                    int i3 = zq0Var.b2;
                    int i4 = oq0.w;
                    if (i3 == 3) {
                        Activity X = cn.X(zq0Var.getContext());
                        if (X == null) {
                            X = LaunchActivity.O1;
                        }
                        if (X != null && !X.isFinishing()) {
                            TL_stars.TL_starsGiveawayOption X0 = zq0Var.X0(zq0Var.j2);
                            int V0 = zq0Var.V0();
                            if (X0 != null) {
                                p8Var.a.setLoading(true);
                                int i5 = zq0Var.d2;
                                int i6 = ef8.w;
                                if (i5 == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ygb v = ygb.v(zq0Var.a, false);
                                boolean z3 = z2;
                                int n = nq0.n(zq0Var.g2);
                                boolean z4 = zq0Var.r2;
                                boolean z5 = zq0Var.q2;
                                String str2 = zq0Var.p2;
                                ej2 ej2Var = new ej2(zq0Var, X0, (byte) 4);
                                int i7 = v.a;
                                if (!pq7.v1(i7).n5()) {
                                    e R2 = LaunchActivity.R();
                                    if (R2 != null && R2.getContext() != null) {
                                        ygb.d0(R2.getContext(), R2.getResourceProvider());
                                        return;
                                    } else {
                                        ygb.d0(X, null);
                                        return;
                                    }
                                }
                                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                                tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z3;
                                tL_inputStorePaymentStarsGiveaway.winners_are_visible = z4;
                                tL_inputStorePaymentStarsGiveaway.stars = X0.stars;
                                pq7.v1(i7);
                                tL_inputStorePaymentStarsGiveaway.boost_peer = pq7.o1(chat);
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 2;
                                    int size = arrayList2.size();
                                    int i8 = 0;
                                    while (i8 < size) {
                                        Object obj4 = arrayList2.get(i8);
                                        i8++;
                                        Activity activity = X;
                                        ArrayList<TLRPC.InputPeer> arrayList5 = tL_inputStorePaymentStarsGiveaway.additional_peers;
                                        pq7.v1(i7);
                                        arrayList5.add(pq7.n1((TLObject) obj4));
                                        X = activity;
                                    }
                                }
                                Activity activity2 = X;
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
                                if (z5) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 16;
                                    tL_inputStorePaymentStarsGiveaway.prize_description = str2;
                                }
                                eqa.B(i7);
                                tL_inputStorePaymentStarsGiveaway.random_id = eqa.D();
                                tL_inputStorePaymentStarsGiveaway.until_date = n;
                                tL_inputStorePaymentStarsGiveaway.currency = X0.currency;
                                tL_inputStorePaymentStarsGiveaway.amount = X0.amount;
                                tL_inputStorePaymentStarsGiveaway.users = V0;
                                if (!g41.b() && yk0.h().j() && (str = X0.store_product) != null) {
                                    z53 z53Var = new z53();
                                    z53Var.c = "inapp";
                                    z53Var.b = str;
                                    yk0.h().o(Arrays.asList(z53Var.a()), new ov(v, ej2Var, tL_inputStorePaymentStarsGiveaway, activity2, (byte) 24));
                                    return;
                                }
                                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGiveaway;
                                TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                                JSONObject u = sz0.u(ygb.F(), false);
                                if (u != null) {
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                                    tL_dataJSON.data = u.toString();
                                }
                                tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                                ConnectionsManager.getInstance(i7).sendRequest(tLMethod_payments_getPaymentForm, new zi8(v, ej2Var, tL_inputInvoiceStars, (byte) 25));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (zq0Var.c2 == 1) {
                        ArrayList c = nq0.c(arrayList3.size(), arrayList4);
                        for (int i10 = 0; i10 < c.size(); i10++) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i10);
                            if (tL_premiumGiftCodeOption.months == zq0Var.f2 && arrayList3.size() > 0) {
                                if (nq0.j()) {
                                    Context context = zq0Var.getContext();
                                    h8c h8cVar = zq0Var.K0;
                                    if (tL_premiumGiftCodeOption.store_product == null) {
                                        ArrayList arrayList6 = new ArrayList();
                                        int size3 = arrayList4.size();
                                        int i11 = 0;
                                        while (i11 < size3) {
                                            Object obj6 = arrayList4.get(i11);
                                            i11++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) obj6;
                                            if (tL_premiumGiftCodeOption2.months == tL_premiumGiftCodeOption.months && tL_premiumGiftCodeOption2.store_product != null) {
                                                arrayList6.add(Integer.valueOf(tL_premiumGiftCodeOption2.users));
                                            }
                                        }
                                        String join = TextUtils.join(", ", arrayList6);
                                        int i12 = tL_premiumGiftCodeOption.users;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, h8cVar, context);
                                        String M02 = xo6.M0(2131753257, "BoostingReduceQuantity");
                                        ef efVar2 = alertDialog$Builder2.a;
                                        efVar2.V = M02;
                                        efVar2.X = cn.W2(xo6.G(i12, "BoostingReduceUsersTextPlural", join));
                                        alertDialog$Builder2.j(xo6.M0(2131747393, "OK"), new vga((byte) 8));
                                        alertDialog$Builder2.o();
                                        return;
                                    }
                                }
                                p8Var.b(true);
                                nq0.m(arrayList3, tL_premiumGiftCodeOption, zq0Var.V1, null, eVar, new sq0(zq0Var, (byte) 0), new sq0(zq0Var, (byte) 1));
                                return;
                            }
                        }
                        return;
                    } else {
                        ArrayList c2 = nq0.c(zq0Var.V0(), arrayList4);
                        for (int i13 = 0; i13 < c2.size(); i13++) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption3 = (TLRPC.TL_premiumGiftCodeOption) c2.get(i13);
                            if (tL_premiumGiftCodeOption3.months == zq0Var.f2) {
                                if (nq0.j()) {
                                    List list = zq0Var.S1;
                                    Context context2 = zq0Var.getContext();
                                    h8c h8cVar2 = zq0Var.K0;
                                    sq0 sq0Var = new sq0(zq0Var, (byte) 2);
                                    if (tL_premiumGiftCodeOption3.store_product == null) {
                                        ArrayList arrayList7 = new ArrayList();
                                        int size4 = arrayList4.size();
                                        int i14 = 0;
                                        while (i14 < size4) {
                                            Object obj7 = arrayList4.get(i14);
                                            i14++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption4 = (TLRPC.TL_premiumGiftCodeOption) obj7;
                                            if (tL_premiumGiftCodeOption4.months == tL_premiumGiftCodeOption3.months && tL_premiumGiftCodeOption4.store_product != null && list.contains(Integer.valueOf(tL_premiumGiftCodeOption4.users))) {
                                                arrayList7.add(tL_premiumGiftCodeOption4);
                                            }
                                        }
                                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption5 = (TLRPC.TL_premiumGiftCodeOption) arrayList7.get(0);
                                        int size5 = arrayList7.size();
                                        int i15 = 0;
                                        while (i15 < size5) {
                                            Object obj8 = arrayList7.get(i15);
                                            i15++;
                                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption6 = (TLRPC.TL_premiumGiftCodeOption) obj8;
                                            int i16 = tL_premiumGiftCodeOption3.users;
                                            int i17 = tL_premiumGiftCodeOption6.users;
                                            if (i16 > i17 && i17 > tL_premiumGiftCodeOption5.users) {
                                                tL_premiumGiftCodeOption5 = tL_premiumGiftCodeOption6;
                                            }
                                        }
                                        String G = xo6.G(tL_premiumGiftCodeOption5.months, "GiftMonths", new Object[0]);
                                        int i18 = tL_premiumGiftCodeOption3.users;
                                        int i19 = tL_premiumGiftCodeOption5.users;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, h8cVar2, context2);
                                        String M03 = xo6.M0(2131753257, "BoostingReduceQuantity");
                                        ef efVar3 = alertDialog$Builder3.a;
                                        efVar3.V = M03;
                                        efVar3.X = cn.W2(xo6.G(i18, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i19)));
                                        alertDialog$Builder3.j(xo6.M0(2131745902, "Reduce"), new n(sq0Var, tL_premiumGiftCodeOption5, (byte) 20));
                                        alertDialog$Builder3.g(xo6.M0(2131752532, "Cancel"), new vga((byte) 8));
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                }
                                int i20 = zq0Var.d2;
                                int i21 = ef8.w;
                                if (i20 == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int n2 = nq0.n(zq0Var.g2);
                                p8Var.b(true);
                                boolean z6 = zq0Var.r2;
                                boolean z7 = zq0Var.q2;
                                String str3 = zq0Var.p2;
                                sq0 sq0Var2 = new sq0(zq0Var, (byte) 3);
                                sq0 sq0Var3 = new sq0(zq0Var, (byte) 4);
                                boolean j2 = nq0.j();
                                int i22 = hwc.w0;
                                if (!j2) {
                                    pq7 v1 = pq7.v1(i22);
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hwc.w0);
                                    TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm2 = new TLMethod_payments_getPaymentForm();
                                    TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
                                    TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                    tL_inputStorePaymentPremiumGiveaway.only_new_subscribers = z;
                                    tL_inputStorePaymentPremiumGiveaway.winners_are_visible = z6;
                                    tL_inputStorePaymentPremiumGiveaway.prize_description = str3;
                                    tL_inputStorePaymentPremiumGiveaway.until_date = n2;
                                    int i23 = tL_inputStorePaymentPremiumGiveaway.flags;
                                    tL_inputStorePaymentPremiumGiveaway.flags = i23 | 6;
                                    if (z7) {
                                        tL_inputStorePaymentPremiumGiveaway.flags = i23 | 22;
                                    }
                                    tL_inputStorePaymentPremiumGiveaway.random_id = System.currentTimeMillis();
                                    tL_inputStorePaymentPremiumGiveaway.additional_peers = new ArrayList<>();
                                    int size6 = arrayList2.size();
                                    int i24 = 0;
                                    while (i24 < size6) {
                                        Object obj9 = arrayList2.get(i24);
                                        int i25 = i24 + 1;
                                        TLObject tLObject = (TLObject) obj9;
                                        if (tLObject instanceof TLRPC.Chat) {
                                            i2 = i25;
                                            tL_inputStorePaymentPremiumGiveaway.additional_peers.add(v1.m1(-((TLRPC.Chat) tLObject).id));
                                        } else {
                                            i2 = i25;
                                        }
                                        i24 = i2;
                                    }
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = v1.m1(-chat.id);
                                    tL_inputStorePaymentPremiumGiveaway.boost_peer = v1.m1(-chat.id);
                                    tL_inputStorePaymentPremiumGiveaway.currency = tL_premiumGiftCodeOption3.currency;
                                    tL_inputStorePaymentPremiumGiveaway.amount = tL_premiumGiftCodeOption3.amount;
                                    int size7 = arrayList.size();
                                    int i26 = 0;
                                    while (i26 < size7) {
                                        Object obj10 = arrayList.get(i26);
                                        i26++;
                                        tL_inputStorePaymentPremiumGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj10)).iso2);
                                    }
                                    tL_inputInvoicePremiumGiftCode.purpose = tL_inputStorePaymentPremiumGiveaway;
                                    tL_inputInvoicePremiumGiftCode.option = tL_premiumGiftCodeOption3;
                                    JSONObject u2 = sz0.u(eVar.getResourceProvider(), false);
                                    if (u2 != null) {
                                        TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                                        tLMethod_payments_getPaymentForm2.theme_params = tL_dataJSON2;
                                        tL_dataJSON2.data = u2.toString();
                                    }
                                    tLMethod_payments_getPaymentForm2.invoice = tL_inputInvoicePremiumGiftCode;
                                    connectionsManager.sendRequest(tLMethod_payments_getPaymentForm2, new hq0(sq0Var3, v1, tL_inputInvoicePremiumGiftCode, eVar, sq0Var2, (byte) 0));
                                    return;
                                }
                                pq7 v12 = pq7.v1(i22);
                                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(hwc.w0);
                                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway2 = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                tL_inputStorePaymentPremiumGiveaway2.only_new_subscribers = z;
                                tL_inputStorePaymentPremiumGiveaway2.winners_are_visible = z6;
                                tL_inputStorePaymentPremiumGiveaway2.prize_description = str3;
                                tL_inputStorePaymentPremiumGiveaway2.until_date = n2;
                                int i27 = tL_inputStorePaymentPremiumGiveaway2.flags;
                                tL_inputStorePaymentPremiumGiveaway2.flags = i27 | 6;
                                if (z7) {
                                    tL_inputStorePaymentPremiumGiveaway2.flags = i27 | 22;
                                }
                                tL_inputStorePaymentPremiumGiveaway2.random_id = System.currentTimeMillis();
                                tL_inputStorePaymentPremiumGiveaway2.additional_peers = new ArrayList<>();
                                int size8 = arrayList2.size();
                                int i28 = 0;
                                while (i28 < size8) {
                                    Object obj11 = arrayList2.get(i28);
                                    int i29 = i28 + 1;
                                    TLObject tLObject2 = (TLObject) obj11;
                                    if (tLObject2 instanceof TLRPC.Chat) {
                                        i = i29;
                                        tL_inputStorePaymentPremiumGiveaway2.additional_peers.add(v12.m1(-((TLRPC.Chat) tLObject2).id));
                                    } else {
                                        i = i29;
                                    }
                                    i28 = i;
                                }
                                tL_inputStorePaymentPremiumGiveaway2.boost_peer = v12.m1(-chat.id);
                                int size9 = arrayList.size();
                                int i30 = 0;
                                while (i30 < size9) {
                                    Object obj12 = arrayList.get(i30);
                                    i30++;
                                    tL_inputStorePaymentPremiumGiveaway2.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj12)).iso2);
                                }
                                z53 z53Var2 = new z53();
                                z53Var2.c = "inapp";
                                z53Var2.b = tL_premiumGiftCodeOption3.store_product;
                                yk0.h().o(Arrays.asList(z53Var2.a()), new fj(tL_inputStorePaymentPremiumGiveaway2, tL_premiumGiftCodeOption3, connectionsManager2, sq0Var3, sq0Var2, eVar, (byte) 3));
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 1:
                y63 y63Var = (y63) obj3;
                f81 f81Var = (f81) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, y63Var.K0, (Context) obj2);
                String M04 = xo6.M0(2131748434, null);
                ef efVar4 = alertDialog$Builder4.a;
                efVar4.V = M04;
                efVar4.X = xo6.M0(2131748435, null);
                alertDialog$Builder4.j(xo6.M0(2131745582, null), new mv0(y63Var, f81Var, this.b, (byte) 2));
                alertDialog$Builder4.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                return;
            default:
                gq3 gq3Var = (gq3) obj3;
                gq3Var.finishPreviewFragment();
                cn.h3(new qn7(gq3Var, (vp7) obj2, (TLRPC.Dialog) obj, this.b, (byte) 7), 100L);
                return;
        }
    }

    public xq0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
