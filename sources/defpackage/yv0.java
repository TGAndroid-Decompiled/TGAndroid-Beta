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
public final class yv0 implements ubf {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yv0(hx0 hx0Var, fx0 fx0Var, String str, fv0 fv0Var, String str2) {
        this.a = (byte) 0;
        this.b = hx0Var;
        this.e = fx0Var;
        this.c = str;
        this.f = fv0Var;
        this.d = str2;
    }

    @Override
    public final void a(Object obj) {
        final l2d l2dVar;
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
                fx0 fx0Var = (fx0) obj5;
                String str2 = (String) obj4;
                fv0 fv0Var = (fv0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    hx0Var.u(fx0Var, "secure_storage_failed", hx0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    fv0Var.j(str4);
                    hx0Var.u(fx0Var, "secure_storage_key_restored", hx0.y("req_id", str2, "value", (String) fv0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    hx0Var.u(fx0Var, "secure_storage_failed", hx0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                nm.h3(new qg7((hx0) obj6, (File) obj, (ze) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                nm.h3(new qg7((kh1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (wg1) obj3, (byte) 6));
                return;
            case 3:
                final yv1 yv1Var2 = (yv1) obj6;
                pd2 pd2Var = (pd2) obj5;
                String str5 = (String) obj4;
                zzb zzbVar = (zzb) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final k2d k2dVar = (k2d) obj;
                if (k2dVar != null) {
                    l2dVar = yv1Var2.getMessagesController().c2(k2dVar.id);
                } else {
                    l2dVar = null;
                }
                h16 L = h16.L(yv1Var2, pd2Var);
                l4a l4aVar = new l4a(yv1Var2.getParentActivity(), yv1Var2.Na);
                L.p = new pn1(l4aVar, (byte) 1);
                xi7 xi7Var = new xi7(yv1Var2, k2dVar, str5, (byte) 10);
                h16 M = L.M();
                M.b(2131231249, fj6.M0(2131753710, null), new hp1(L, (byte) 0), false);
                M.k();
                M.b(2131232059, fj6.M0(2131751640, null), new ip1(yv1Var2, L, str5, (byte) 0), false);
                M.b(2131231793, fj6.M0(2131754368, null), new jp1(xi7Var, (byte) 0), false);
                if (zzbVar == null && (k2dVar == null || !yv1Var2.getContactsController().j0.containsKey(Long.valueOf(k2dVar.id)))) {
                    L.b(2131232114, fj6.M0(2131754370, null), new d30(L, M, (byte) 4), false);
                    L.k();
                }
                if (k2dVar == null) {
                    L.b(2131231849, fj6.M0(2131748749, null), new tm1(yv1Var2, str5, (byte) 8), false);
                    L.b(2131232100, fj6.M0(2131742933, null), new tm1(yv1Var2, str5, (byte) 9), false);
                    L.b(2131232118, fj6.M0(2131751683, null), new tm1(yv1Var2, str5, (byte) 10), false);
                    L.k();
                    L.p(13, -1, fj6.M0(2131747365, null));
                } else {
                    L.b(2131232128, fj6.M0(2131745124, null), new kp1(yv1Var2, k2dVar, (byte) 0), false);
                    if (!faf.D(k2dVar)) {
                        L.b(2131232098, fj6.M0(2131742932, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                yv1 yv1Var3 = yv1Var2;
                                switch (b2) {
                                    case 0:
                                        l2d l2dVar2 = l2dVar;
                                        if (l2dVar2 != null && l2dVar2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        ulf.m(k2dVar, false, z, yv1Var3.getParentActivity(), l2dVar2, yv1Var3.getAccountInstance());
                                        return;
                                    default:
                                        l2d l2dVar3 = l2dVar;
                                        if (l2dVar3 != null && l2dVar3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        ulf.m(k2dVar, true, z2, yv1Var3.getParentActivity(), l2dVar3, yv1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232434, fj6.M0(2131743023, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                yv1 yv1Var3 = yv1Var2;
                                switch (b2) {
                                    case 0:
                                        l2d l2dVar2 = l2dVar;
                                        if (l2dVar2 != null && l2dVar2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        ulf.m(k2dVar, false, z, yv1Var3.getParentActivity(), l2dVar2, yv1Var3.getAccountInstance());
                                        return;
                                    default:
                                        l2d l2dVar3 = l2dVar;
                                        if (l2dVar3 != null && l2dVar3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        ulf.m(k2dVar, true, z2, yv1Var3.getParentActivity(), l2dVar3, yv1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232100, fj6.M0(2131742933, null), new tm1(yv1Var2, str5, (byte) 6), false);
                    L.b(2131232118, fj6.M0(2131751683, null), new tm1(yv1Var2, str5, (byte) 7), false);
                    L.k();
                    L.n(k2dVar, fj6.M0(2131742957, null), new kw0(yv1Var2, l4aVar, k2dVar, (byte) 29));
                }
                l4aVar.e(L);
                if (characterStyle instanceof b7f) {
                    String url = ((b7f) characterStyle).getURL();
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
                    l4aVar.f(pd2Var, characterStyle, spannableString, false);
                } else {
                    l4aVar.f(pd2Var, characterStyle, null, false);
                }
                yv1Var2.showDialog(l4aVar);
                return;
            case 4:
                yv1 yv1Var3 = (yv1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                yb7 yb7Var = (yb7) obj3;
                Long l = (Long) obj;
                int i2 = yv1Var3.k4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    yv1Var = yv1Var3;
                    qk.I(yv1Var3.getParentActivity(), yv1Var3.q6, new yu((Object) yv1Var, (Object) tL_document, obj7, str6, (byte) 3), yv1Var.Na);
                } else {
                    yv1Var = yv1Var3;
                    yv1Var.getSendMessagesHelper().t0(tL_document, str6, yv1Var.q6, yv1Var.K5, yv1Var.q4, null, yv1Var.I5, yb7Var, true, 0, 0, false, obj7, yv1Var.h7(), l.longValue(), yv1Var.t7(), yv1Var.D5);
                }
                yv1Var.M7(false);
                yv1Var.e0.k(tL_document);
                yv1Var.e0.setFieldText("");
                return;
            case 5:
                an3 an3Var = (an3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((ze) obj5).dismiss();
                an3Var.getMessagesController().e3(l2, null, 32);
                um3 um3Var = an3Var.H2;
                an3Var.removeSelfFromStack();
                ((vj1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (um3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bn7.a(-l2.longValue(), 0L));
                    um3Var.t(an3Var, arrayList, null, false, an3Var.O2, an3Var.P2, an3Var.Q2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                v44 v44Var = ((u44) obj6).a;
                String str7 = v44Var.w;
                ArrayList arrayList5 = v44Var.r;
                ArrayList arrayList6 = v44Var.h;
                ArrayList arrayList7 = v44Var.s;
                u54 u54Var = v44Var.J;
                i44 i44Var = u54Var.T;
                if (((String) obj4).equals(str7)) {
                    u54Var.c0.d(false);
                    v44Var.H = true;
                    gh9 adapter = i44Var.getAdapter();
                    v44 v44Var2 = u54Var.W;
                    if (adapter != v44Var2) {
                        i44Var.setAdapter(v44Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(v44Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        o44 o44Var = (o44) obj8;
                        if (longSparseIntArray.indexOfKey(o44Var.c.id) < 0) {
                            longSparseIntArray.append(o44Var.c.id, 1);
                            arrayList7.add(o44Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        o44 o44Var2 = (o44) obj9;
                        if (longSparseIntArray.indexOfKey(o44Var2.c.id) < 0) {
                            longSparseIntArray.append(o44Var2.c.id, 1);
                            arrayList7.add(o44Var2);
                        }
                    }
                    v44Var.f();
                    return;
                }
                return;
            case 7:
                ts7 ts7Var = (ts7) obj4;
                ule uleVar = (ule) obj2;
                qp1 qp1Var = (qp1) obj3;
                String str8 = (String) obj;
                ((hd5) obj6).d = false;
                ((w61) obj5).setLoading(false);
                if (str8 != null) {
                    v41.d0(str8, ts7Var.H, uleVar);
                }
                qp1Var.run();
                return;
            case 8:
                v4b v4bVar = (v4b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                xrc xrcVar = (xrc) obj4;
                s61[] s61VarArr = (s61[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new a1b(v4bVar.getContext(), v4bVar.K0, v4bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    v4bVar.x2(s61VarArr[0], fj6.a0(null, null, 2131749923, dc.R0(h3i.a(xrcVar))), false);
                }
                zArr[0] = false;
                return;
            default:
                xqe xqeVar = (xqe) obj4;
                fzf fzfVar = (fzf) obj2;
                ubf ubfVar = (ubf) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                xqe.a((wqe) obj6);
                if (!((boolean[]) obj5)[0]) {
                    wqe d = xqe.d(xqeVar, "parseJSON");
                    try {
                        fzfVar.c = fzfVar.i(fzfVar.a, jSONObject);
                    } catch (Exception e2) {
                        xqe.c(xqeVar, "error: " + e2);
                        ug4.g(e2, true);
                    }
                    xqe.a(d);
                    ubfVar.a(fzfVar);
                    e5d e5dVar = fzfVar.c;
                    if (e5dVar != null) {
                        fzf.e.put(e5dVar, fzfVar);
                    }
                    xqe.b(xqeVar);
                    return;
                }
                return;
        }
    }

    public yv0(u44 u44Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = u44Var;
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
