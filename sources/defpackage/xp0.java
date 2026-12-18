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
public final class xp0 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xp0(zp0 zp0Var, TL_stories.PrepaidGiveaway prepaidGiveaway, long j, e eVar) {
        this.a = (byte) 0;
        this.c = zp0Var;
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
                zp0 zp0Var = (zp0) obj3;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = zp0Var.Y1;
                ArrayList arrayList2 = zp0Var.W1;
                TLRPC.Chat chat = zp0Var.V1;
                ArrayList arrayList3 = zp0Var.X1;
                ArrayList arrayList4 = zp0Var.Z1;
                p8 p8Var = zp0Var.k2;
                if (!p8Var.a.U) {
                    if (zp0Var.Y0()) {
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
                        b45 b45Var = new b45(zp0Var, prepaidGiveaway, tL_prepaidStarsGiveaway, this.b, j, (byte) 2);
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
                            String M0 = on6.M0(2131753178, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            eeVar.X = cm.V2(on6.M0(2131753179, null));
                            alertDialog$Builder.j(on6.M0(2131744439, null), new xh0(b45Var, (byte) 6));
                            alertDialog$Builder.g(on6.M0(2131752564, null), new pn0((byte) 3));
                            alertDialog$Builder.o();
                            return;
                        }
                        return;
                    }
                    int i3 = zp0Var.b2;
                    int i4 = op0.w;
                    String str2 = "inapp";
                    if (i3 == 3) {
                        Activity X = cm.X(zp0Var.getContext());
                        if (X == null) {
                            X = LaunchActivity.L1;
                        }
                        if (X != null && !X.isFinishing()) {
                            TL_stars.TL_starsGiveawayOption W0 = zp0Var.W0(zp0Var.j2);
                            int U0 = zp0Var.U0();
                            if (W0 != null) {
                                p8Var.a.setLoading(true);
                                int i5 = zp0Var.d2;
                                int i6 = pd8.w;
                                if (i5 == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                afb v = afb.v(zp0Var.a, false);
                                int n = np0.n(zp0Var.g2);
                                boolean z3 = zp0Var.r2;
                                boolean z4 = zp0Var.q2;
                                String str3 = zp0Var.p2;
                                ai2 ai2Var = new ai2(zp0Var, W0, (byte) 2);
                                int i7 = v.a;
                                if (!ep7.s1(i7).j5()) {
                                    e Q2 = LaunchActivity.Q();
                                    if (Q2 != null && Q2.getContext() != null) {
                                        afb.d0(Q2.getContext(), Q2.getResourceProvider());
                                        return;
                                    } else {
                                        afb.d0(X, null);
                                        return;
                                    }
                                }
                                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                                tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z2;
                                tL_inputStorePaymentStarsGiveaway.winners_are_visible = z3;
                                tL_inputStorePaymentStarsGiveaway.stars = W0.stars;
                                ep7.s1(i7);
                                tL_inputStorePaymentStarsGiveaway.boost_peer = ep7.l1(chat);
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 2;
                                    int size = arrayList2.size();
                                    int i8 = 0;
                                    while (i8 < size) {
                                        Object obj4 = arrayList2.get(i8);
                                        i8++;
                                        Activity activity = X;
                                        ArrayList<TLRPC.InputPeer> arrayList5 = tL_inputStorePaymentStarsGiveaway.additional_peers;
                                        ep7.s1(i7);
                                        arrayList5.add(ep7.k1((TLObject) obj4));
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
                                if (z4) {
                                    tL_inputStorePaymentStarsGiveaway.flags |= 16;
                                    tL_inputStorePaymentStarsGiveaway.prize_description = str3;
                                }
                                noa.B(i7);
                                tL_inputStorePaymentStarsGiveaway.random_id = noa.D();
                                tL_inputStorePaymentStarsGiveaway.until_date = n;
                                tL_inputStorePaymentStarsGiveaway.currency = W0.currency;
                                tL_inputStorePaymentStarsGiveaway.amount = W0.amount;
                                tL_inputStorePaymentStarsGiveaway.users = U0;
                                if (!g31.b() && yj0.h().j() && (str = W0.store_product) != null) {
                                    pa5 pa5Var = new pa5();
                                    pa5Var.c = "inapp";
                                    pa5Var.b = str;
                                    yj0.h().o(Arrays.asList(pa5Var.a()), new ou(v, ai2Var, tL_inputStorePaymentStarsGiveaway, activity2, (byte) 24));
                                    return;
                                }
                                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                                tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGiveaway;
                                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                                JSONObject u = ty0.u(afb.F(), false);
                                if (u != null) {
                                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                                    tL_dataJSON.data = u.toString();
                                    tL_payments_getPaymentForm.flags |= 1;
                                }
                                tL_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                                ConnectionsManager.getInstance(i7).sendRequest(tL_payments_getPaymentForm, new nh8(v, ai2Var, tL_inputInvoiceStars, (byte) 25));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    byte b2 = 2;
                    if (zp0Var.c2 == 1) {
                        ArrayList c = np0.c(arrayList3.size(), arrayList4);
                        for (int i10 = 0; i10 < c.size(); i10++) {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i10);
                            if (tL_premiumGiftCodeOption.months == zp0Var.f2 && arrayList3.size() > 0) {
                                if (np0.j()) {
                                    Context context = zp0Var.getContext();
                                    f6c f6cVar = zp0Var.K0;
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
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, f6cVar, context);
                                        String M02 = on6.M0(2131753289, "BoostingReduceQuantity");
                                        ee eeVar2 = alertDialog$Builder2.a;
                                        eeVar2.V = M02;
                                        eeVar2.X = cm.V2(on6.G(i12, "BoostingReduceUsersTextPlural", join));
                                        alertDialog$Builder2.j(on6.M0(2131747437, "OK"), new ffa((byte) 8));
                                        alertDialog$Builder2.o();
                                        return;
                                    }
                                }
                                p8Var.b(true);
                                np0.m(arrayList3, tL_premiumGiftCodeOption, zp0Var.V1, null, eVar, new sp0(zp0Var, (byte) 0), new sp0(zp0Var, (byte) 1));
                                return;
                            }
                        }
                        return;
                    }
                    ArrayList c2 = np0.c(zp0Var.U0(), arrayList4);
                    int i13 = 0;
                    while (i13 < c2.size()) {
                        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption3 = (TLRPC.TL_premiumGiftCodeOption) c2.get(i13);
                        if (tL_premiumGiftCodeOption3.months == zp0Var.f2) {
                            if (np0.j()) {
                                List list = zp0Var.S1;
                                Context context2 = zp0Var.getContext();
                                f6c f6cVar2 = zp0Var.K0;
                                sp0 sp0Var = new sp0(zp0Var, b2);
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
                                    String G = on6.G(tL_premiumGiftCodeOption5.months, "GiftMonths", new Object[0]);
                                    int i18 = tL_premiumGiftCodeOption3.users;
                                    int i19 = tL_premiumGiftCodeOption5.users;
                                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, f6cVar2, context2);
                                    String M03 = on6.M0(2131753289, "BoostingReduceQuantity");
                                    ee eeVar3 = alertDialog$Builder3.a;
                                    eeVar3.V = M03;
                                    eeVar3.X = cm.V2(on6.G(i18, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i19)));
                                    alertDialog$Builder3.j(on6.M0(2131745947, "Reduce"), new n(sp0Var, tL_premiumGiftCodeOption5, (byte) 20));
                                    alertDialog$Builder3.g(on6.M0(2131752564, "Cancel"), new ffa((byte) 8));
                                    alertDialog$Builder3.o();
                                    return;
                                }
                            }
                            int i20 = zp0Var.d2;
                            int i21 = pd8.w;
                            if (i20 == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int n2 = np0.n(zp0Var.g2);
                            p8Var.b(true);
                            boolean z5 = zp0Var.r2;
                            boolean z6 = zp0Var.q2;
                            String str4 = zp0Var.p2;
                            sp0 sp0Var2 = new sp0(zp0Var, (byte) 3);
                            String str5 = str2;
                            sp0 sp0Var3 = new sp0(zp0Var, (byte) 4);
                            boolean j2 = np0.j();
                            int i22 = ztc.w0;
                            if (!j2) {
                                ep7 s1 = ep7.s1(i22);
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ztc.w0);
                                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm2 = new TLRPC.TL_payments_getPaymentForm();
                                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = new TLRPC.TL_inputInvoicePremiumGiftCode();
                                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                                tL_inputStorePaymentPremiumGiveaway.only_new_subscribers = z;
                                tL_inputStorePaymentPremiumGiveaway.winners_are_visible = z5;
                                tL_inputStorePaymentPremiumGiveaway.prize_description = str4;
                                tL_inputStorePaymentPremiumGiveaway.until_date = n2;
                                int i23 = tL_inputStorePaymentPremiumGiveaway.flags;
                                tL_inputStorePaymentPremiumGiveaway.flags = i23 | 6;
                                if (z6) {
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
                                        tL_inputStorePaymentPremiumGiveaway.additional_peers.add(s1.j1(-((TLRPC.Chat) tLObject).id));
                                    } else {
                                        i2 = i25;
                                    }
                                    i24 = i2;
                                }
                                tL_inputStorePaymentPremiumGiveaway.boost_peer = s1.j1(-chat.id);
                                tL_inputStorePaymentPremiumGiveaway.boost_peer = s1.j1(-chat.id);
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
                                JSONObject u2 = ty0.u(eVar.getResourceProvider(), false);
                                if (u2 != null) {
                                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                                    tL_payments_getPaymentForm2.theme_params = tL_dataJSON2;
                                    tL_dataJSON2.data = u2.toString();
                                    tL_payments_getPaymentForm2.flags |= 1;
                                }
                                tL_payments_getPaymentForm2.invoice = tL_inputInvoicePremiumGiftCode;
                                connectionsManager.sendRequest(tL_payments_getPaymentForm2, new hp0(sp0Var3, s1, tL_inputInvoicePremiumGiftCode, eVar, sp0Var2, (byte) 0));
                                return;
                            }
                            ep7 s12 = ep7.s1(i22);
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(ztc.w0);
                            TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway2 = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                            tL_inputStorePaymentPremiumGiveaway2.only_new_subscribers = z;
                            tL_inputStorePaymentPremiumGiveaway2.winners_are_visible = z5;
                            tL_inputStorePaymentPremiumGiveaway2.prize_description = str4;
                            tL_inputStorePaymentPremiumGiveaway2.until_date = n2;
                            int i27 = tL_inputStorePaymentPremiumGiveaway2.flags;
                            tL_inputStorePaymentPremiumGiveaway2.flags = i27 | 6;
                            if (z6) {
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
                                    tL_inputStorePaymentPremiumGiveaway2.additional_peers.add(s12.j1(-((TLRPC.Chat) tLObject2).id));
                                } else {
                                    i = i29;
                                }
                                i28 = i;
                            }
                            tL_inputStorePaymentPremiumGiveaway2.boost_peer = s12.j1(-chat.id);
                            int size9 = arrayList.size();
                            int i30 = 0;
                            while (i30 < size9) {
                                Object obj12 = arrayList.get(i30);
                                i30++;
                                tL_inputStorePaymentPremiumGiveaway2.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj12)).iso2);
                            }
                            pa5 pa5Var2 = new pa5();
                            pa5Var2.c = str5;
                            pa5Var2.b = tL_premiumGiftCodeOption3.store_product;
                            yj0.h().o(Arrays.asList(pa5Var2.a()), new fi(tL_inputStorePaymentPremiumGiveaway2, tL_premiumGiftCodeOption3, connectionsManager2, sp0Var3, sp0Var2, eVar, (byte) 3));
                            return;
                        }
                        i13++;
                        str2 = str2;
                        b2 = b2;
                    }
                    return;
                }
                return;
            case 1:
                v53 v53Var = (v53) obj3;
                f71 f71Var = (f71) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, v53Var.K0, (Context) obj2);
                String M04 = on6.M0(2131748480, null);
                ee eeVar4 = alertDialog$Builder4.a;
                eeVar4.V = M04;
                eeVar4.X = on6.M0(2131748481, null);
                alertDialog$Builder4.j(on6.M0(2131745627, null), new mu0(v53Var, f71Var, this.b, (byte) 2));
                alertDialog$Builder4.g(on6.M0(2131752564, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                return;
            default:
                bp3 bp3Var = (bp3) obj3;
                bp3Var.finishPreviewFragment();
                cm.g3(new jm7(bp3Var, (ko7) obj2, (TLRPC.Dialog) obj, this.b, (byte) 7), 100L);
                return;
        }
    }

    public xp0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
