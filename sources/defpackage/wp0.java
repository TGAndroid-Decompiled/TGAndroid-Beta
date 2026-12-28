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

    public wp0(yp0 yp0Var, gkc gkcVar, long j, e eVar) {
        this.a = (byte) 0;
        this.c = yp0Var;
        this.d = gkcVar;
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
        ikc ikcVar;
        long j;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                yp0 yp0Var = (yp0) obj3;
                gkc gkcVar = (gkc) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = yp0Var.Y1;
                ArrayList arrayList2 = yp0Var.W1;
                tub tubVar = yp0Var.V1;
                ArrayList arrayList3 = yp0Var.X1;
                ArrayList arrayList4 = yp0Var.Z1;
                n8 n8Var = yp0Var.k2;
                if (!n8Var.a.U) {
                    if (yp0Var.Z0()) {
                        if (gkcVar instanceof ikc) {
                            ikcVar = (ikc) gkcVar;
                        } else {
                            ikcVar = null;
                        }
                        if (ikcVar != null) {
                            j = ikcVar.stars;
                        } else {
                            j = 0;
                        }
                        z05 z05Var = new z05(yp0Var, gkcVar, ikcVar, this.b, j, (byte) 2);
                        e R = LaunchActivity.R();
                        if (R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, R.getResourceProvider(), R.getContext());
                            String M0 = ki6.M0(2131753146, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            zeVar.X = nm.X2(ki6.M0(2131753147, null));
                            alertDialog$Builder.j(ki6.M0(2131744368, null), new ag0(z05Var, (byte) 8));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), new pn0((byte) 3));
                            alertDialog$Builder.o();
                            return;
                        }
                        return;
                    }
                    int i3 = yp0Var.b2;
                    int i4 = np0.w;
                    byte b2 = 2;
                    if (i3 == 3) {
                        Activity X = nm.X(yp0Var.getContext());
                        if (X == null) {
                            X = LaunchActivity.N1;
                        }
                        if (X != null && !X.isFinishing()) {
                            mqc X0 = yp0Var.X0(yp0Var.j2);
                            int V0 = yp0Var.V0();
                            if (X0 != null) {
                                n8Var.a.setLoading(true);
                                int i5 = yp0Var.d2;
                                int i6 = f78.w;
                                if (i5 == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                o5b v = o5b.v(yp0Var.a, false);
                                boolean z3 = z2;
                                int n = mp0.n(yp0Var.g2);
                                boolean z4 = yp0Var.r2;
                                boolean z5 = yp0Var.q2;
                                String str2 = yp0Var.p2;
                                jg2 jg2Var = new jg2(yp0Var, X0, (byte) 4);
                                int i7 = v.a;
                                if (!gj7.w1(i7).p5()) {
                                    e R2 = LaunchActivity.R();
                                    if (R2 != null && R2.getContext() != null) {
                                        o5b.d0(R2.getContext(), R2.getResourceProvider());
                                        return;
                                    } else {
                                        o5b.d0(X, null);
                                        return;
                                    }
                                }
                                t8c t8cVar = new t8c();
                                t8cVar.only_new_subscribers = z3;
                                t8cVar.winners_are_visible = z4;
                                t8cVar.stars = X0.stars;
                                gj7.w1(i7);
                                t8cVar.boost_peer = gj7.o1(tubVar);
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    t8cVar.flags |= 2;
                                    int size = arrayList2.size();
                                    int i8 = 0;
                                    while (i8 < size) {
                                        Object obj4 = arrayList2.get(i8);
                                        i8++;
                                        Activity activity = X;
                                        ArrayList<p5c> arrayList5 = t8cVar.additional_peers;
                                        gj7.w1(i7);
                                        arrayList5.add(gj7.r1((TLObject) obj4));
                                        X = activity;
                                    }
                                }
                                Activity activity2 = X;
                                int size2 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size2) {
                                    Object obj5 = arrayList.get(i9);
                                    i9++;
                                    t8cVar.countries_iso2.add(((t8d) ((TLObject) obj5)).iso2);
                                }
                                if (!t8cVar.countries_iso2.isEmpty()) {
                                    t8cVar.flags |= 4;
                                }
                                if (z5) {
                                    t8cVar.flags |= 16;
                                    t8cVar.prize_description = str2;
                                }
                                vfa.B(i7);
                                t8cVar.random_id = vfa.D();
                                t8cVar.until_date = n;
                                t8cVar.currency = X0.currency;
                                t8cVar.amount = X0.amount;
                                t8cVar.users = V0;
                                if (!y21.b() && ck0.h().j() && (str = X0.store_product) != null) {
                                    ?? obj6 = new Object();
                                    obj6.b = "inapp";
                                    obj6.a = str;
                                    ck0.h().o(Arrays.asList(obj6.a()), new yu(v, jg2Var, t8cVar, activity2, (byte) 24));
                                    return;
                                }
                                ?? tLObject = new TLObject();
                                tLObject.purpose = t8cVar;
                                ?? tLMethod = new TLMethod();
                                JSONObject u = ny0.u(o5b.F(), false);
                                if (u != null) {
                                    ?? tLObject2 = new TLObject();
                                    tLMethod.theme_params = tLObject2;
                                    tLObject2.data = u.toString();
                                }
                                tLMethod.invoice = tLObject;
                                ConnectionsManager.getInstance(i7).sendRequest(tLMethod, new zv8(v, jg2Var, tLObject, (byte) 19));
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (yp0Var.c2 == 1) {
                        ArrayList c = mp0.c(arrayList3.size(), arrayList4);
                        int i10 = 0;
                        while (i10 < c.size()) {
                            ckc ckcVar = (ckc) c.get(i10);
                            if (ckcVar.months == yp0Var.f2 && arrayList3.size() > 0) {
                                if (mp0.j()) {
                                    Context context = yp0Var.getContext();
                                    wie wieVar = yp0Var.K0;
                                    if (ckcVar.store_product == null) {
                                        ArrayList arrayList6 = new ArrayList();
                                        int size3 = arrayList4.size();
                                        int i11 = 0;
                                        while (i11 < size3) {
                                            Object obj7 = arrayList4.get(i11);
                                            i11++;
                                            ckc ckcVar2 = (ckc) obj7;
                                            if (ckcVar2.months == ckcVar.months && ckcVar2.store_product != null) {
                                                arrayList6.add(Integer.valueOf(ckcVar2.users));
                                            }
                                        }
                                        String join = TextUtils.join(", ", arrayList6);
                                        int i12 = ckcVar.users;
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wieVar, context);
                                        String M02 = ki6.M0(2131753257, "BoostingReduceQuantity");
                                        ze zeVar2 = alertDialog$Builder2.a;
                                        zeVar2.V = M02;
                                        zeVar2.X = nm.X2(ki6.G(i12, "BoostingReduceUsersTextPlural", join));
                                        alertDialog$Builder2.j(ki6.M0(2131747396, "OK"), new t6a((byte) 8));
                                        alertDialog$Builder2.o();
                                        return;
                                    }
                                }
                                n8Var.b(true);
                                mp0.m(arrayList3, ckcVar, yp0Var.V1, null, eVar, new rp0(yp0Var, (byte) 1), new rp0(yp0Var, b2));
                                return;
                            }
                            i10++;
                            b2 = 2;
                        }
                        return;
                    } else {
                        ArrayList c2 = mp0.c(yp0Var.V0(), arrayList4);
                        for (int i13 = 0; i13 < c2.size(); i13++) {
                            ckc ckcVar3 = (ckc) c2.get(i13);
                            if (ckcVar3.months == yp0Var.f2) {
                                if (mp0.j()) {
                                    List list = yp0Var.S1;
                                    Context context2 = yp0Var.getContext();
                                    wie wieVar2 = yp0Var.K0;
                                    rp0 rp0Var = new rp0(yp0Var, (byte) 3);
                                    if (ckcVar3.store_product == null) {
                                        ArrayList arrayList7 = new ArrayList();
                                        int size4 = arrayList4.size();
                                        int i14 = 0;
                                        while (i14 < size4) {
                                            Object obj8 = arrayList4.get(i14);
                                            i14++;
                                            ckc ckcVar4 = (ckc) obj8;
                                            if (ckcVar4.months == ckcVar3.months && ckcVar4.store_product != null && list.contains(Integer.valueOf(ckcVar4.users))) {
                                                arrayList7.add(ckcVar4);
                                            }
                                        }
                                        ckc ckcVar5 = (ckc) arrayList7.get(0);
                                        int size5 = arrayList7.size();
                                        int i15 = 0;
                                        while (i15 < size5) {
                                            Object obj9 = arrayList7.get(i15);
                                            i15++;
                                            ckc ckcVar6 = (ckc) obj9;
                                            int i16 = ckcVar3.users;
                                            int i17 = ckcVar6.users;
                                            if (i16 > i17 && i17 > ckcVar5.users) {
                                                ckcVar5 = ckcVar6;
                                            }
                                        }
                                        String G = ki6.G(ckcVar5.months, "GiftMonths", new Object[0]);
                                        int i18 = ckcVar3.users;
                                        int i19 = ckcVar5.users;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wieVar2, context2);
                                        String M03 = ki6.M0(2131753257, "BoostingReduceQuantity");
                                        ze zeVar3 = alertDialog$Builder3.a;
                                        zeVar3.V = M03;
                                        zeVar3.X = nm.X2(ki6.G(i18, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i19)));
                                        alertDialog$Builder3.j(ki6.M0(2131745905, "Reduce"), new n(rp0Var, ckcVar5, (byte) 20));
                                        alertDialog$Builder3.g(ki6.M0(2131752532, "Cancel"), new t6a((byte) 8));
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                }
                                int i20 = yp0Var.d2;
                                int i21 = f78.w;
                                if (i20 == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int n2 = mp0.n(yp0Var.g2);
                                n8Var.b(true);
                                boolean z6 = yp0Var.r2;
                                boolean z7 = yp0Var.q2;
                                String str3 = yp0Var.p2;
                                rp0 rp0Var2 = new rp0(yp0Var, (byte) 4);
                                rp0 rp0Var3 = new rp0(yp0Var, (byte) 5);
                                boolean j2 = mp0.j();
                                int i22 = b6f.w0;
                                if (!j2) {
                                    gj7 w1 = gj7.w1(i22);
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
                                    ?? tLMethod2 = new TLMethod();
                                    ?? tLObject3 = new TLObject();
                                    q8c q8cVar = new q8c();
                                    q8cVar.only_new_subscribers = z;
                                    q8cVar.winners_are_visible = z6;
                                    q8cVar.prize_description = str3;
                                    q8cVar.until_date = n2;
                                    int i23 = q8cVar.flags;
                                    q8cVar.flags = i23 | 6;
                                    if (z7) {
                                        q8cVar.flags = i23 | 22;
                                    }
                                    q8cVar.random_id = System.currentTimeMillis();
                                    q8cVar.additional_peers = new ArrayList<>();
                                    int size6 = arrayList2.size();
                                    int i24 = 0;
                                    while (i24 < size6) {
                                        Object obj10 = arrayList2.get(i24);
                                        int i25 = i24 + 1;
                                        TLObject tLObject4 = (TLObject) obj10;
                                        if (tLObject4 instanceof tub) {
                                            i2 = i25;
                                            q8cVar.additional_peers.add(w1.n1(-((tub) tLObject4).id));
                                        } else {
                                            i2 = i25;
                                        }
                                        i24 = i2;
                                    }
                                    q8cVar.boost_peer = w1.n1(-tubVar.id);
                                    q8cVar.boost_peer = w1.n1(-tubVar.id);
                                    q8cVar.currency = ckcVar3.currency;
                                    q8cVar.amount = ckcVar3.amount;
                                    int size7 = arrayList.size();
                                    int i26 = 0;
                                    while (i26 < size7) {
                                        Object obj11 = arrayList.get(i26);
                                        i26++;
                                        q8cVar.countries_iso2.add(((t8d) ((TLObject) obj11)).iso2);
                                    }
                                    tLObject3.purpose = q8cVar;
                                    tLObject3.option = ckcVar3;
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
                                gj7 w12 = gj7.w1(i22);
                                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(b6f.w0);
                                q8c q8cVar2 = new q8c();
                                q8cVar2.only_new_subscribers = z;
                                q8cVar2.winners_are_visible = z6;
                                q8cVar2.prize_description = str3;
                                q8cVar2.until_date = n2;
                                int i27 = q8cVar2.flags;
                                q8cVar2.flags = i27 | 6;
                                if (z7) {
                                    q8cVar2.flags = i27 | 22;
                                }
                                q8cVar2.random_id = System.currentTimeMillis();
                                q8cVar2.additional_peers = new ArrayList<>();
                                int size8 = arrayList2.size();
                                int i28 = 0;
                                while (i28 < size8) {
                                    Object obj12 = arrayList2.get(i28);
                                    int i29 = i28 + 1;
                                    TLObject tLObject6 = (TLObject) obj12;
                                    if (tLObject6 instanceof tub) {
                                        i = i29;
                                        q8cVar2.additional_peers.add(w12.n1(-((tub) tLObject6).id));
                                    } else {
                                        i = i29;
                                    }
                                    i28 = i;
                                }
                                q8cVar2.boost_peer = w12.n1(-tubVar.id);
                                int size9 = arrayList.size();
                                int i30 = 0;
                                while (i30 < size9) {
                                    Object obj13 = arrayList.get(i30);
                                    i30++;
                                    q8cVar2.countries_iso2.add(((t8d) ((TLObject) obj13)).iso2);
                                }
                                ?? obj14 = new Object();
                                obj14.b = "inapp";
                                obj14.a = ckcVar3.store_product;
                                ck0.h().o(Arrays.asList(obj14.a()), new ui(q8cVar2, ckcVar3, connectionsManager2, rp0Var3, rp0Var2, eVar, (byte) 2));
                                return;
                            }
                        }
                        return;
                    }
                }
                return;
            case 1:
                t33 t33Var = (t33) obj3;
                v61 v61Var = (v61) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, t33Var.K0, (Context) obj2);
                String M04 = ki6.M0(2131748437, null);
                ze zeVar4 = alertDialog$Builder4.a;
                zeVar4.V = M04;
                zeVar4.X = ki6.M0(2131748438, null);
                alertDialog$Builder4.j(ki6.M0(2131745585, null), new hu0(t33Var, v61Var, this.b, (byte) 2));
                alertDialog$Builder4.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                return;
            default:
                zm3 zm3Var = (zm3) obj3;
                zm3Var.finishPreviewFragment();
                nm.i3(new kg7(zm3Var, (ni7) obj2, (yxb) obj, this.b, (byte) 7), 100L);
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
