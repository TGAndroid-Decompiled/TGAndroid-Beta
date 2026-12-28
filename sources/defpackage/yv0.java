package defpackage;

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class yv0 implements d8f {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yv0(hx0 hx0Var, ex0 ex0Var, String str, fv0 fv0Var, String str2) {
        this.a = (byte) 0;
        this.b = hx0Var;
        this.e = ex0Var;
        this.c = str;
        this.f = fv0Var;
        this.d = str2;
    }

    @Override
    public final void a(Object obj) {
        final rzc rzcVar;
        yv1 yv1Var;
        byte b = this.a;
        String str = "";
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        int i = 0;
        switch (b) {
            case 0:
                hx0 hx0Var = (hx0) obj6;
                ex0 ex0Var = (ex0) obj5;
                String str2 = (String) obj4;
                fv0 fv0Var = (fv0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    hx0Var.u(ex0Var, "secure_storage_failed", hx0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    fv0Var.j(str4);
                    hx0Var.u(ex0Var, "secure_storage_key_restored", hx0.y("req_id", str2, "value", (String) fv0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    hx0Var.u(ex0Var, "secure_storage_failed", hx0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                nm.h3(new jf7((hx0) obj6, (File) obj, (ze) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                nm.h3(new jf7((jh1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (vg1) obj3, (byte) 6));
                return;
            case 3:
                final yv1 yv1Var2 = (yv1) obj6;
                od2 od2Var = (od2) obj5;
                String str5 = (String) obj4;
                rxb rxbVar = (rxb) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final qzc qzcVar = (qzc) obj;
                if (qzcVar != null) {
                    rzcVar = yv1Var2.getMessagesController().c2(qzcVar.id);
                } else {
                    rzcVar = null;
                }
                g16 L = g16.L(yv1Var2, od2Var);
                q2a q2aVar = new q2a(yv1Var2.getParentActivity(), yv1Var2.Na);
                L.p = new on1(q2aVar, (byte) 1);
                sh7 sh7Var = new sh7(yv1Var2, qzcVar, str5, (byte) 10);
                g16 M = L.M();
                M.b(2131231249, ki6.M0(2131753710, null), new dp1(L, (byte) 0), false);
                M.k();
                M.b(2131232059, ki6.M0(2131751640, null), new fx0(yv1Var2, L, str5), false);
                M.b(2131231793, ki6.M0(2131754368, null), new ep1(sh7Var, (byte) 0), false);
                if (rxbVar == null && (qzcVar == null || !yv1Var2.getContactsController().j0.containsKey(Long.valueOf(qzcVar.id)))) {
                    L.b(2131232114, ki6.M0(2131754370, null), new d30(L, M, (byte) 4), false);
                    L.k();
                }
                if (qzcVar == null) {
                    L.b(2131231849, ki6.M0(2131748749, null), new sm1(yv1Var2, str5, (byte) 8), false);
                    L.b(2131232100, ki6.M0(2131742968, null), new sm1(yv1Var2, str5, (byte) 9), false);
                    L.b(2131232118, ki6.M0(2131751683, null), new sm1(yv1Var2, str5, (byte) 10), false);
                    L.k();
                    L.p(13, -1, ki6.M0(2131747398, null));
                } else {
                    L.b(2131232128, ki6.M0(2131745157, null), new fp1(yv1Var2, qzcVar, (byte) 0), false);
                    if (!n6f.D(qzcVar)) {
                        L.b(2131232098, ki6.M0(2131742967, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                yv1 yv1Var3 = yv1Var2;
                                switch (b2) {
                                    case 0:
                                        rzc rzcVar2 = rzcVar;
                                        if (rzcVar2 != null && rzcVar2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        yhf.m(qzcVar, false, z, yv1Var3.getParentActivity(), rzcVar2, yv1Var3.getAccountInstance());
                                        return;
                                    default:
                                        rzc rzcVar3 = rzcVar;
                                        if (rzcVar3 != null && rzcVar3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        yhf.m(qzcVar, true, z2, yv1Var3.getParentActivity(), rzcVar3, yv1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232434, ki6.M0(2131743057, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                yv1 yv1Var3 = yv1Var2;
                                switch (b2) {
                                    case 0:
                                        rzc rzcVar2 = rzcVar;
                                        if (rzcVar2 != null && rzcVar2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        yhf.m(qzcVar, false, z, yv1Var3.getParentActivity(), rzcVar2, yv1Var3.getAccountInstance());
                                        return;
                                    default:
                                        rzc rzcVar3 = rzcVar;
                                        if (rzcVar3 != null && rzcVar3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        yhf.m(qzcVar, true, z2, yv1Var3.getParentActivity(), rzcVar3, yv1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232100, ki6.M0(2131742968, null), new sm1(yv1Var2, str5, (byte) 6), false);
                    L.b(2131232118, ki6.M0(2131751683, null), new sm1(yv1Var2, str5, (byte) 7), false);
                    L.k();
                    L.n(qzcVar, ki6.M0(2131742992, null), new fx0(yv1Var2, q2aVar, qzcVar, (byte) 28));
                }
                q2aVar.e(L);
                if (characterStyle instanceof j3f) {
                    String url = ((j3f) characterStyle).getURL();
                    if (url != null) {
                        str = url;
                    }
                    String trim = str.trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, 204).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    q2aVar.f(od2Var, characterStyle, spannableString, false);
                } else {
                    q2aVar.f(od2Var, characterStyle, null, false);
                }
                yv1Var2.showDialog(q2aVar);
                return;
            case 4:
                yv1 yv1Var3 = (yv1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                sa7 sa7Var = (sa7) obj3;
                Long l = (Long) obj;
                int i2 = yv1Var3.k4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    yv1Var = yv1Var3;
                    qk.I(yv1Var3.getParentActivity(), yv1Var3.q6, new yu((Object) yv1Var, (Object) tL_document, obj7, str6, (byte) 3), yv1Var.Na);
                } else {
                    yv1Var = yv1Var3;
                    yv1Var.getSendMessagesHelper().t0(tL_document, str6, yv1Var.q6, yv1Var.K5, yv1Var.q4, null, yv1Var.I5, sa7Var, true, 0, 0, false, obj7, yv1Var.h7(), l.longValue(), yv1Var.t7(), yv1Var.D5);
                }
                yv1Var.M7(false);
                yv1Var.e0.k(tL_document);
                yv1Var.e0.setFieldText("");
                return;
            case 5:
                zm3 zm3Var = (zm3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((ze) obj5).dismiss();
                zm3Var.getMessagesController().g3(l2, null, 32);
                tm3 tm3Var = zm3Var.H2;
                zm3Var.removeSelfFromStack();
                ((uj1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (tm3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(wl7.a(-l2.longValue(), 0L));
                    tm3Var.t(zm3Var, arrayList, null, false, zm3Var.O2, zm3Var.P2, zm3Var.Q2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                u44 u44Var = ((t44) obj6).a;
                String str7 = u44Var.w;
                ArrayList arrayList5 = u44Var.r;
                ArrayList arrayList6 = u44Var.h;
                ArrayList arrayList7 = u44Var.s;
                t54 t54Var = u44Var.J;
                h44 h44Var = t54Var.T;
                if (((String) obj4).equals(str7)) {
                    t54Var.c0.d(false);
                    u44Var.H = true;
                    of9 adapter = h44Var.getAdapter();
                    u44 u44Var2 = t54Var.W;
                    if (adapter != u44Var2) {
                        h44Var.setAdapter(u44Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(u44Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        n44 n44Var = (n44) obj8;
                        if (longSparseIntArray.indexOfKey(n44Var.c.id) < 0) {
                            longSparseIntArray.append(n44Var.c.id, 1);
                            arrayList7.add(n44Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        n44 n44Var2 = (n44) obj9;
                        if (longSparseIntArray.indexOfKey(n44Var2.c.id) < 0) {
                            longSparseIntArray.append(n44Var2.c.id, 1);
                            arrayList7.add(n44Var2);
                        }
                    }
                    u44Var.f();
                    return;
                }
                return;
            case 7:
                or7 or7Var = (or7) obj4;
                wie wieVar = (wie) obj2;
                mp1 mp1Var = (mp1) obj3;
                String str8 = (String) obj;
                ((fd5) obj6).d = false;
                ((v61) obj5).setLoading(false);
                if (str8 != null) {
                    u41.d0(str8, or7Var.H, wieVar);
                }
                mp1Var.run();
                return;
            case 8:
                c3b c3bVar = (c3b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                fpc fpcVar = (fpc) obj4;
                r61[] r61VarArr = (r61[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new gza(c3bVar.getContext(), c3bVar.K0, c3bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    c3bVar.x2(r61VarArr[0], ki6.a0(null, null, 2131749923, dc.R0(pzh.a(fpcVar))), false);
                }
                zArr[0] = false;
                return;
            default:
                wne wneVar = (wne) obj4;
                jvf jvfVar = (jvf) obj2;
                d8f d8fVar = (d8f) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                wne.a((vne) obj6);
                if (!((boolean[]) obj5)[0]) {
                    vne d = wne.d(wneVar, "parseJSON");
                    try {
                        jvfVar.c = jvfVar.i(jvfVar.a, jSONObject);
                    } catch (Exception e2) {
                        wne.c(wneVar, "error: " + e2);
                        tg4.g(e2, true);
                    }
                    wne.a(d);
                    d8fVar.a(jvfVar);
                    k2d k2dVar = jvfVar.c;
                    if (k2dVar != null) {
                        jvf.e.put(k2dVar, jvfVar);
                    }
                    wne.b(wneVar);
                    return;
                }
                return;
        }
    }

    public yv0(t44 t44Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = t44Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public yv0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
