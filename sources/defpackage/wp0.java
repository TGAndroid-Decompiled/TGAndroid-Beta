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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wp0 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wp0(yp0 yp0Var, ymc ymcVar, long j, e eVar) {
        this.a = (byte) 0;
        this.c = yp0Var;
        this.d = ymcVar;
        this.b = j;
        this.e = eVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        boolean z2;
        String str;
        anc ancVar;
        long j;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                yp0 yp0Var = (yp0) obj3;
                ymc ymcVar = (ymc) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = yp0Var.Y1;
                ArrayList arrayList2 = yp0Var.W1;
                bxb bxbVar = yp0Var.V1;
                ArrayList arrayList3 = yp0Var.X1;
                ArrayList arrayList4 = yp0Var.Z1;
                n8 n8Var = yp0Var.k2;
                if (!n8Var.a.U) {
                    if (yp0Var.Z0()) {
                        if (ymcVar instanceof anc) {
                            ancVar = (anc) ymcVar;
                        } else {
                            ancVar = null;
                        }
                        if (ancVar != null) {
                            j = ancVar.stars;
                        } else {
                            j = 0;
                        }
                        a15 a15Var = new a15(yp0Var, ymcVar, ancVar, this.b, j, (byte) 2);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = fj6.M0(2131753146, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = nm.X2(fj6.M0(2131753147, null));
                            alertDialog$Builder.j(fj6.M0(2131744335, null), new ag0(a15Var, (byte) 8));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), new pn0((byte) 3));
                            alertDialog$Builder.o();
                            return;
                        }
                        return;
                    }
                    int i2 = yp0Var.b2;
                    int i3 = np0.w;
                    byte b2 = 2;
                    if (i2 == 3) {
                        Activity X = nm.X(yp0Var.getContext());
                        if (X == null) {
                            X = LaunchActivity.N1;
                        }
                        if (X != null && !X.isFinishing()) {
                            etc X0 = yp0Var.X0(yp0Var.j2);
                            int V0 = yp0Var.V0();
                            if (X0 != null) {
                                n8Var.a.setLoading(true);
                                int i4 = yp0Var.d2;
                                int i5 = x88.w;
                                if (i4 == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                h7b v = h7b.v(yp0Var.a, false);
                                int n = mp0.n(yp0Var.g2);
                                boolean z3 = yp0Var.r2;
                                boolean z4 = yp0Var.q2;
                                String str2 = yp0Var.p2;
                                kg2 kg2Var = new kg2(yp0Var, X0, (byte) 4);
                                int i6 = v.a;
                                if (!mk7.w1(i6).n5()) {
                                    e R2 = LaunchActivity.R();
                                    if (R2 != null && R2.getContext() != null) {
                                        h7b.d0(R2.getContext(), R2.getResourceProvider());
                                        return;
                                    } else {
                                        h7b.d0(X, null);
                                        return;
                                    }
                                }
                                kbc kbcVar = new kbc();
                                kbcVar.only_new_subscribers = z2;
                                kbcVar.winners_are_visible = z3;
                                boolean z5 = true;
                                kbcVar.stars = X0.stars;
                                mk7.w1(i6);
                                kbcVar.boost_peer = mk7.o1(bxbVar);
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    kbcVar.flags |= 2;
                                    int size = arrayList2.size();
                                    int i7 = 0;
                                    while (i7 < size) {
                                        Object obj4 = arrayList2.get(i7);
                                        i7++;
                                        boolean z6 = z5;
                                        ArrayList<g8c> arrayList5 = kbcVar.additional_peers;
                                        mk7.w1(i6);
                                        arrayList5.add(mk7.r1((TLObject) obj4));
                                        z5 = z6;
                                    }
                                }
                                int size2 = arrayList.size();
                                int i8 = 0;
                                while (i8 < size2) {
                                    Object obj5 = arrayList.get(i8);
                                    i8++;
                                    kbcVar.countries_iso2.add(((nbd) ((TLObject) obj5)).iso2);
                                }
                                if (!kbcVar.countries_iso2.isEmpty()) {
                                    kbcVar.flags |= 4;
                                }
                                if (z4) {
                                    kbcVar.flags |= 16;
                                    kbcVar.prize_description = str2;
                                }
                                oha.B(i6);
                                kbcVar.random_id = oha.D();
                                kbcVar.until_date = n;
                                kbcVar.currency = X0.currency;
                                kbcVar.amount = X0.amount;
                                kbcVar.users = V0;
                                if (!z21.b() && ck0.h().j() && (str = X0.store_product) != null) {
                                    ?? obj6 = new Object();
                                    obj6.b = "inapp";
                                    obj6.a = str;
                                    ck0.h().o(Arrays.asList(obj6.a()), new yu(v, kg2Var, kbcVar, X, (byte) 24));
                                    return;
                                }
                                ?? tLObject = new TLObject();
                                tLObject.purpose = kbcVar;
                                ?? tLMethod = new TLMethod();
                                JSONObject u = ny0.u(h7b.F(), false);
                                if (u != null) {
                                    ?? tLObject2 = new TLObject();
                                    tLMethod.theme_params = tLObject2;
                                    tLObject2.data = u.toString();
                                }
                                tLMethod.invoice = tLObject;
                                ConnectionsManager.getInstance(i6).sendRequest(tLMethod, new pc8(v, kg2Var, (Object) tLObject, (byte) 22));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (yp0Var.c2 == 1) {
                        ArrayList c = mp0.c(arrayList3.size(), arrayList4);
                        int i9 = 0;
                        while (i9 < c.size()) {
                            umc umcVar = (umc) c.get(i9);
                            if (umcVar.months == yp0Var.f2 && arrayList3.size() > 0) {
                                if (mp0.j()) {
                                    Context context = yp0Var.getContext();
                                    ule uleVar = yp0Var.K0;
                                    if (umcVar.store_product == null) {
                                        ArrayList arrayList6 = new ArrayList();
                                        int size3 = arrayList4.size();
                                        int i10 = 0;
                                        while (i10 < size3) {
                                            Object obj7 = arrayList4.get(i10);
                                            i10++;
                                            umc umcVar2 = (umc) obj7;
                                            if (umcVar2.months == umcVar.months && umcVar2.store_product != null) {
                                                arrayList6.add(Integer.valueOf(umcVar2.users));
                                            }
                                        }
                                        String join = TextUtils.join(", ", arrayList6);
                                        int i11 = umcVar.users;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, uleVar, context);
                                        String M02 = fj6.M0(2131753257, "BoostingReduceQuantity");
                                        ze zeVar2 = alertDialog$Builder2.a;
                                        zeVar2.V = M02;
                                        zeVar2.X = nm.X2(fj6.G(i11, "BoostingReduceUsersTextPlural", join));
                                        alertDialog$Builder2.j(fj6.M0(2131747363, "OK"), new xha((byte) 7));
                                        alertDialog$Builder2.o();
                                        return;
                                    }
                                }
                                n8Var.b(true);
                                mp0.m(arrayList3, umcVar, yp0Var.V1, null, eVar, new rp0(yp0Var, (byte) 1), new rp0(yp0Var, b2));
                                return;
                            }
                            i9++;
                            b2 = 2;
                        }
                        return;
                    } else {
                        ArrayList c2 = mp0.c(yp0Var.V0(), arrayList4);
                        for (int i12 = 0; i12 < c2.size(); i12++) {
                            umc umcVar3 = (umc) c2.get(i12);
                            if (umcVar3.months == yp0Var.f2) {
                                if (mp0.j()) {
                                    List list = yp0Var.S1;
                                    Context context2 = yp0Var.getContext();
                                    ule uleVar2 = yp0Var.K0;
                                    rp0 rp0Var = new rp0(yp0Var, (byte) 3);
                                    if (umcVar3.store_product == null) {
                                        ArrayList arrayList7 = new ArrayList();
                                        int size4 = arrayList4.size();
                                        int i13 = 0;
                                        while (i13 < size4) {
                                            Object obj8 = arrayList4.get(i13);
                                            i13++;
                                            umc umcVar4 = (umc) obj8;
                                            if (umcVar4.months == umcVar3.months && umcVar4.store_product != null && list.contains(Integer.valueOf(umcVar4.users))) {
                                                arrayList7.add(umcVar4);
                                            }
                                        }
                                        umc umcVar5 = (umc) arrayList7.get(0);
                                        int size5 = arrayList7.size();
                                        int i14 = 0;
                                        while (i14 < size5) {
                                            Object obj9 = arrayList7.get(i14);
                                            i14++;
                                            umc umcVar6 = (umc) obj9;
                                            int i15 = umcVar3.users;
                                            int i16 = umcVar6.users;
                                            if (i15 > i16 && i16 > umcVar5.users) {
                                                umcVar5 = umcVar6;
                                            }
                                        }
                                        String G = fj6.G(umcVar5.months, "GiftMonths", new Object[0]);
                                        int i17 = umcVar3.users;
                                        int i18 = umcVar5.users;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, uleVar2, context2);
                                        String M03 = fj6.M0(2131753257, "BoostingReduceQuantity");
                                        ze zeVar3 = alertDialog$Builder3.a;
                                        zeVar3.V = M03;
                                        zeVar3.X = nm.X2(fj6.G(i17, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i18)));
                                        alertDialog$Builder3.j(fj6.M0(2131745872, "Reduce"), new n(rp0Var, umcVar5, (byte) 20));
                                        alertDialog$Builder3.g(fj6.M0(2131752532, "Cancel"), new xha((byte) 7));
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                }
                                int i19 = yp0Var.d2;
                                int i20 = x88.w;
                                if (i19 == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int n2 = mp0.n(yp0Var.g2);
                                n8Var.b(true);
                                boolean z7 = yp0Var.r2;
                                boolean z8 = yp0Var.q2;
                                String str3 = yp0Var.p2;
                                rp0 rp0Var2 = new rp0(yp0Var, (byte) 4);
                                rp0 rp0Var3 = new rp0(yp0Var, (byte) 5);
                                boolean j2 = mp0.j();
                                int i21 = t9f.w0;
                                if (!j2) {
                                    mk7 w1 = mk7.w1(i21);
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
                                    ?? tLMethod2 = new TLMethod();
                                    ?? tLObject3 = new TLObject();
                                    hbc hbcVar = new hbc();
                                    hbcVar.only_new_subscribers = z;
                                    hbcVar.winners_are_visible = z7;
                                    hbcVar.prize_description = str3;
                                    hbcVar.until_date = n2;
                                    int i22 = hbcVar.flags;
                                    hbcVar.flags = i22 | 6;
                                    if (z8) {
                                        hbcVar.flags = i22 | 22;
                                    }
                                    hbcVar.random_id = System.currentTimeMillis();
                                    hbcVar.additional_peers = new ArrayList<>();
                                    int size6 = arrayList2.size();
                                    int i23 = 0;
                                    while (i23 < size6) {
                                        Object obj10 = arrayList2.get(i23);
                                        int i24 = i23 + 1;
                                        TLObject tLObject4 = (TLObject) obj10;
                                        if (tLObject4 instanceof bxb) {
                                            i = i24;
                                            hbcVar.additional_peers.add(w1.n1(-((bxb) tLObject4).id));
                                        } else {
                                            i = i24;
                                        }
                                        i23 = i;
                                    }
                                    hbcVar.boost_peer = w1.n1(-bxbVar.id);
                                    hbcVar.boost_peer = w1.n1(-bxbVar.id);
                                    hbcVar.currency = umcVar3.currency;
                                    hbcVar.amount = umcVar3.amount;
                                    int size7 = arrayList.size();
                                    int i25 = 0;
                                    while (i25 < size7) {
                                        Object obj11 = arrayList.get(i25);
                                        i25++;
                                        hbcVar.countries_iso2.add(((nbd) ((TLObject) obj11)).iso2);
                                    }
                                    tLObject3.purpose = hbcVar;
                                    tLObject3.option = umcVar3;
                                    JSONObject u2 = ny0.u(eVar.getResourceProvider(), false);
                                    if (u2 != null) {
                                        ?? tLObject5 = new TLObject();
                                        tLMethod2.theme_params = tLObject5;
                                        tLObject5.data = u2.toString();
                                    }
                                    tLMethod2.invoice = tLObject3;
                                    connectionsManager.sendRequest(tLMethod2, new hp0(rp0Var3, w1, (Object) tLObject3, eVar, rp0Var2, (byte) 0));
                                    return;
                                }
                                mk7 w12 = mk7.w1(i21);
                                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(t9f.w0);
                                hbc hbcVar2 = new hbc();
                                hbcVar2.only_new_subscribers = z;
                                hbcVar2.winners_are_visible = z7;
                                hbcVar2.prize_description = str3;
                                hbcVar2.until_date = n2;
                                int i26 = hbcVar2.flags;
                                hbcVar2.flags = i26 | 6;
                                if (z8) {
                                    hbcVar2.flags = i26 | 22;
                                }
                                hbcVar2.random_id = System.currentTimeMillis();
                                hbcVar2.additional_peers = new ArrayList<>();
                                int size8 = arrayList2.size();
                                int i27 = 0;
                                while (i27 < size8) {
                                    Object obj12 = arrayList2.get(i27);
                                    i27++;
                                    TLObject tLObject6 = (TLObject) obj12;
                                    if (tLObject6 instanceof bxb) {
                                        hbcVar2.additional_peers.add(w12.n1(-((bxb) tLObject6).id));
                                    }
                                }
                                hbcVar2.boost_peer = w12.n1(-bxbVar.id);
                                int size9 = arrayList.size();
                                int i28 = 0;
                                while (i28 < size9) {
                                    Object obj13 = arrayList.get(i28);
                                    i28++;
                                    hbcVar2.countries_iso2.add(((nbd) ((TLObject) obj13)).iso2);
                                }
                                ?? obj14 = new Object();
                                obj14.b = "inapp";
                                obj14.a = umcVar3.store_product;
                                ck0.h().o(Arrays.asList(obj14.a()), new ui(hbcVar2, umcVar3, connectionsManager2, rp0Var3, rp0Var2, eVar, (byte) 2));
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 1:
                u33 u33Var = (u33) obj3;
                w61 w61Var = (w61) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, u33Var.K0, (Context) obj2);
                String M04 = fj6.M0(2131748434, null);
                ze zeVar4 = alertDialog$Builder4.a;
                zeVar4.V = M04;
                zeVar4.X = fj6.M0(2131748435, null);
                alertDialog$Builder4.j(fj6.M0(2131745552, null), new hu0(u33Var, w61Var, this.b, (byte) 2));
                alertDialog$Builder4.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                return;
            default:
                an3 an3Var = (an3) obj3;
                an3Var.finishPreviewFragment();
                nm.i3(new qh7(an3Var, (sj7) obj2, (g0c) obj, this.b, (byte) 7), 100L);
                return;
        }
    }

    public wp0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
