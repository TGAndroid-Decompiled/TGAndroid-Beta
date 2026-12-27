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
public final class yw0 implements qhe {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yw0(hy0 hy0Var, ey0 ey0Var, String str, fw0 fw0Var, String str2) {
        this.a = (byte) 0;
        this.b = hy0Var;
        this.e = ey0Var;
        this.c = str;
        this.f = fw0Var;
        this.d = str2;
    }

    @Override
    public final void a(Object obj) {
        final TLRPC.UserFull userFull;
        rx1 rx1Var;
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
                hy0 hy0Var = (hy0) obj6;
                ey0 ey0Var = (ey0) obj5;
                String str2 = (String) obj4;
                fw0 fw0Var = (fw0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    hy0Var.u(ey0Var, "secure_storage_failed", hy0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    fw0Var.j(str4);
                    hy0Var.u(ey0Var, "secure_storage_key_restored", hy0.y("req_id", str2, "value", (String) fw0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    hy0Var.u(ey0Var, "secure_storage_failed", hy0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                an.h3(new ul7((hy0) obj6, (File) obj, (df) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                an.h3(new ul7((ui1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (di1) obj3, (byte) 6));
                return;
            case 3:
                final rx1 rx1Var2 = (rx1) obj6;
                wf2 wf2Var = (wf2) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                if (user != null) {
                    userFull = rx1Var2.getMessagesController().c2(user.id);
                } else {
                    userFull = null;
                }
                y66 L = y66.L(rx1Var2, wf2Var);
                ica icaVar = new ica(rx1Var2.getParentActivity(), rx1Var2.Na);
                L.p = new zo1(icaVar, (byte) 1);
                vo7 vo7Var = new vo7(rx1Var2, user, str5, (byte) 10);
                y66 M = L.M();
                M.b(2131231249, qo6.M0(2131753710, null), new sq1(L, (byte) 0), false);
                M.k();
                M.b(2131232059, qo6.M0(2131751640, null), new fy0(rx1Var2, L, str5), false);
                M.b(2131231793, qo6.M0(2131754368, null), new tq1(vo7Var, (byte) 0), false);
                if (tL_contact == null && (user == null || !rx1Var2.getContactsController().j0.containsKey(Long.valueOf(user.id)))) {
                    L.b(2131232114, qo6.M0(2131754370, null), new s30(L, M, (byte) 4), false);
                    L.k();
                }
                if (user == null) {
                    L.b(2131231849, qo6.M0(2131748749, null), new do1(rx1Var2, str5, (byte) 8), false);
                    L.b(2131232100, qo6.M0(2131742968, null), new do1(rx1Var2, str5, (byte) 9), false);
                    L.b(2131232118, qo6.M0(2131751683, null), new do1(rx1Var2, str5, (byte) 10), false);
                    L.k();
                    L.p(13, -1, qo6.M0(2131747398, null));
                } else {
                    L.b(2131232128, qo6.M0(2131745157, null), new uq1(rx1Var2, user, (byte) 0), false);
                    if (!zfe.D(user)) {
                        L.b(2131232098, qo6.M0(2131742967, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                rx1 rx1Var3 = rx1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        lre.m(user, false, z, rx1Var3.getParentActivity(), userFull2, rx1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        lre.m(user, true, z2, rx1Var3.getParentActivity(), userFull3, rx1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232434, qo6.M0(2131743057, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                rx1 rx1Var3 = rx1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        lre.m(user, false, z, rx1Var3.getParentActivity(), userFull2, rx1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        lre.m(user, true, z2, rx1Var3.getParentActivity(), userFull3, rx1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232100, qo6.M0(2131742968, null), new do1(rx1Var2, str5, (byte) 6), false);
                    L.b(2131232118, qo6.M0(2131751683, null), new do1(rx1Var2, str5, (byte) 7), false);
                    L.k();
                    L.n(user, qo6.M0(2131742992, null), new fy0(rx1Var2, icaVar, user, (byte) 28));
                }
                icaVar.e(L);
                if (characterStyle instanceof rce) {
                    String url = ((rce) characterStyle).getURL();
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
                    icaVar.f(wf2Var, characterStyle, spannableString, false);
                } else {
                    icaVar.f(wf2Var, characterStyle, null, false);
                }
                rx1Var2.showDialog(icaVar);
                return;
            case 4:
                rx1 rx1Var3 = (rx1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                rh7 rh7Var = (rh7) obj3;
                Long l = (Long) obj;
                int i2 = rx1Var3.k4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    rx1Var = rx1Var3;
                    dl.I(rx1Var3.getParentActivity(), rx1Var3.q6, new mv((Object) rx1Var, (Object) tL_document, obj7, str6, (byte) 3), rx1Var.Na);
                } else {
                    rx1Var = rx1Var3;
                    rx1Var.getSendMessagesHelper().t0(tL_document, str6, rx1Var.q6, rx1Var.K5, rx1Var.q4, null, rx1Var.I5, rh7Var, true, 0, 0, false, obj7, rx1Var.h7(), l.longValue(), rx1Var.t7(), rx1Var.D5);
                }
                rx1Var.M7(false);
                rx1Var.e0.k(tL_document);
                rx1Var.e0.setFieldText("");
                return;
            case 5:
                zp3 zp3Var = (zp3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((df) obj5).dismiss();
                zp3Var.getMessagesController().g3(l2, null, 32);
                tp3 tp3Var = zp3Var.H2;
                zp3Var.removeSelfFromStack();
                ((fl1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (tp3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(zs7.a(-l2.longValue(), 0L));
                    tp3Var.s(zp3Var, arrayList, null, false, zp3Var.O2, zp3Var.P2, zp3Var.Q2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                j84 j84Var = ((i84) obj6).a;
                String str7 = j84Var.w;
                ArrayList arrayList5 = j84Var.r;
                ArrayList arrayList6 = j84Var.h;
                ArrayList arrayList7 = j84Var.s;
                j94 j94Var = j84Var.J;
                w74 w74Var = j94Var.T;
                if (((String) obj4).equals(str7)) {
                    j94Var.c0.d(false);
                    j84Var.H = true;
                    to9 adapter = w74Var.getAdapter();
                    j84 j84Var2 = j94Var.W;
                    if (adapter != j84Var2) {
                        w74Var.setAdapter(j84Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(j84Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        c84 c84Var = (c84) obj8;
                        if (longSparseIntArray.indexOfKey(c84Var.c.id) < 0) {
                            longSparseIntArray.append(c84Var.c.id, 1);
                            arrayList7.add(c84Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        c84 c84Var2 = (c84) obj9;
                        if (longSparseIntArray.indexOfKey(c84Var2.c.id) < 0) {
                            longSparseIntArray.append(c84Var2.c.id, 1);
                            arrayList7.add(c84Var2);
                        }
                    }
                    j84Var.f();
                    return;
                }
                return;
            case 7:
                uy7 uy7Var = (uy7) obj4;
                krd krdVar = (krd) obj2;
                xq1 xq1Var = (xq1) obj3;
                String str8 = (String) obj;
                ((jh5) obj6).d = false;
                ((z71) obj5).setLoading(false);
                if (str8 != null) {
                    x51.d0(str8, uy7Var.H, krdVar);
                }
                xq1Var.run();
                return;
            case 8:
                geb gebVar = (geb) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                v71[] v71VarArr = (v71[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new iab(gebVar.getContext(), gebVar.K0, gebVar.a, starGift.title, arrayList8, false).show();
                } else {
                    gebVar.x2(v71VarArr[0], qo6.a0(null, null, 2131749923, fc.R0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                return;
            default:
                uwd uwdVar = (uwd) obj4;
                z4f z4fVar = (z4f) obj2;
                qhe qheVar = (qhe) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                uwd.a((twd) obj6);
                if (!((boolean[]) obj5)[0]) {
                    twd d = uwd.d(uwdVar, "parseJSON");
                    try {
                        z4fVar.c = z4fVar.i(z4fVar.a, jSONObject);
                    } catch (Exception e2) {
                        uwd.c(uwdVar, "error: " + e2);
                        mk4.g(e2, true);
                    }
                    uwd.a(d);
                    qheVar.a(z4fVar);
                    TLRPC.TL_webPage tL_webPage = z4fVar.c;
                    if (tL_webPage != null) {
                        z4f.e.put(tL_webPage, z4fVar);
                    }
                    uwd.b(uwdVar);
                    return;
                }
                return;
        }
    }

    public yw0(i84 i84Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = i84Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public yw0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
