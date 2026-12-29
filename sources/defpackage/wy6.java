package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.c;
public final class wy6 implements ubf {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public wy6(luf lufVar, ubf ubfVar, c cVar, fb5 fb5Var) {
        this.a = (byte) 23;
        this.b = lufVar;
        this.c = ubfVar;
        this.d = fb5Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.Document document;
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        int i;
        jfb jfbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        v41 i2;
        String str;
        int i3 = 0;
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                ry6 ry6Var = (ry6) this.d;
                ArrayList arrayList2 = (ArrayList) obj;
                if (!zArr[0]) {
                    arrayListArr[0] = arrayList2;
                    ry6Var.run();
                    zArr[0] = true;
                    return;
                }
                return;
            case 1:
                String str2 = (String) this.b;
                cg0 cg0Var = (cg0) this.c;
                String str3 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j = oz3.j(str2, null);
                    for (int i4 = 0; i4 < j.size(); i4++) {
                        ((mz3) j.get(i4)).c = oz3.c(((mz3) j.get(i4)).c.toString());
                    }
                    int i5 = 0;
                    while (true) {
                        if (i5 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i5);
                            int size = j.size();
                            int i6 = 0;
                            while (i6 < size) {
                                Object obj2 = j.get(i6);
                                i6++;
                                mz3 mz3Var = (mz3) obj2;
                                for (int i7 = 0; i7 < tL_messages_stickerSet.packs.size(); i7++) {
                                    if (!tL_messages_stickerSet.packs.get(i7).documents.contains(Long.valueOf(document.id)) || !TextUtils.equals(oz3.c(tL_messages_stickerSet.packs.get(i7).emoticon), mz3Var.c)) {
                                    }
                                }
                            }
                        } else {
                            document = null;
                        }
                        i5++;
                    }
                    if (document != null) {
                        cg0Var.q(au5.b(document), str3, bt3.f(document, yle.g6, 0.2f, null), document);
                        cg0Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                wsb[] wsbVarArr = (wsb[]) this.c;
                cg7 cg7Var = (cg7) this.d;
                l2d l2dVar = (l2d) obj;
                if (!((boolean[]) this.b)[0]) {
                    if (l2dVar != null) {
                        wsbVarArr[0] = l2dVar.bot_info;
                    }
                    nm.h3(cg7Var);
                    return;
                }
                return;
            case 3:
                ov7 ov7Var = (ov7) this.b;
                k2d k2dVar = (k2d) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                if (ov7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (k2dVar != null) {
                        intent2.putExtra("name", jx2.m(0, k2dVar.first_name, k2dVar.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str4.startsWith("+")) {
                        k2d f = t9f.h(ov7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                ?? obj3 = new Object();
                                obj3.a = split[2];
                                String str5 = split[0];
                                obj3.c = str5;
                                obj3.d = split[1];
                                List list = (List) hashMap.get(str5);
                                if (list == null) {
                                    String str6 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str6, list);
                                }
                                list.add(obj3);
                            } else {
                                bufferedReader.close();
                                String str7 = (f == null || (str7 = f.phone) == null) ? "" : "";
                                int min = Math.min(4, str7.length());
                                while (true) {
                                    if (min >= 1) {
                                        List list2 = (List) hashMap.get(str7.substring(0, min));
                                        if (list2 != null && list2.size() > 0) {
                                            String str8 = ((d03) list2.get(0)).c;
                                            if (str8.endsWith("0") && str4.startsWith("0")) {
                                                str4 = str4.substring(1);
                                            }
                                            str4 = zt6.o("+", str8, str4);
                                            i3 = 1;
                                        } else {
                                            min--;
                                        }
                                    }
                                }
                                if (i3 == 0) {
                                    Context context = a.b;
                                    if (context != null) {
                                        country = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US);
                                    } else {
                                        country = Locale.getDefault().getCountry();
                                    }
                                    if (country.endsWith("0") && str4.startsWith("0")) {
                                        str4 = str4.substring(1);
                                    }
                                    str4 = zt6.o("+", country, str4);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str4);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    ov7Var.a.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.b;
                Boolean bool2 = (Boolean) this.c;
                String str9 = (String) this.d;
                if (!((Boolean) obj).booleanValue()) {
                    i = 2131749484;
                } else if (bool2.booleanValue()) {
                    i = 2131749481;
                } else {
                    i = 2131749482;
                }
                v38.x(tL_starGiftUnique, fj6.a0(null, null, i, str9), null);
                return;
            case 5:
                eg8 eg8Var = (eg8) this.b;
                ArrayList arrayList4 = new ArrayList(1);
                arrayList4.add((oac) obj);
                f24 f24Var = new f24(((lmb) this.c).f, eg8Var.getContext(), (y73) this.d, arrayList4);
                pg8 pg8Var = eg8Var.C0.u1;
                if (pg8Var != null) {
                    ((cmb) pg8Var).h(f24Var);
                    return;
                }
                return;
            case 6:
                og8 og8Var = (og8) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ubf ubfVar = (ubf) obj;
                tg8 tg8Var = og8Var.x;
                if ((storyItem instanceof ifb) && (jfbVar = ((ifb) storyItem).a) != null) {
                    s28 s28Var = new s28(jfbVar, storyItem2, ubfVar, (byte) 13);
                    if (jfbVar.F != 0) {
                        ConnectionsManager.getInstance(jfbVar.c).cancelRequest(jfbVar.F, true);
                        jfbVar.F = 0;
                    }
                    jfbVar.C = false;
                    jfbVar.D = false;
                    jfbVar.H(s28Var);
                    return;
                }
                kde kdeVar = new kde();
                kdeVar.peer = mk7.w1(tg8Var.g2).n1(storyItem.dialogId);
                kdeVar.id.add(Integer.valueOf(storyItem.id));
                ConnectionsManager.getInstance(tg8Var.g2).sendRequest(kdeVar, new pc8(og8Var, storyItem, ubfVar, (byte) 1));
                return;
            case 7:
                qfb qfbVar = (qfb) obj;
                tg8 tg8Var2 = ((og8) this.b).x;
                tg8Var2.w1.b(qfbVar.a, tg8Var2.f1, (TL_stories.StoryItem) this.c);
                h50.w(fj6.a0(null, null, 2131744151, qfbVar.b), new v41(tg8Var2.G0, (y73) this.d), 2131623990, 36);
                return;
            case 8:
                o29 o29Var = (o29) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = ((HashSet) this.c).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i8 = qba.i(tL_messages_stickerSet2, num + "️⃣");
                    if (i8 == null) {
                        i8 = qba.i(tL_messages_stickerSet2, num + "⃣");
                    }
                    if (i8 == null) {
                        String[] strArr = r29.s;
                        ug4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        return;
                    }
                    hashMap2.put(num, i8);
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    o29Var.e.add(imageReceiver);
                    imageReceiver.k1 = new p29(new Runnable[]{new zw8(o29Var, imageReceiver, (byte) 24)});
                    imageReceiver.b0(au5.b((TLRPC.Document) entry.getValue()), "80_80", null, null, tL_messages_stickerSet2, 0);
                    imageReceiver.H();
                    hashMap3.put(num2, imageReceiver);
                }
                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                    Integer num3 = (Integer) arrayList5.get(i9);
                    num3.getClass();
                    o29Var.d.add((q29) hashMap3.get(num3));
                }
                o29Var.g[0] = true;
                o29Var.a();
                return;
            case 9:
                a4a a4aVar = (a4a) this.b;
                mk7 mk7Var = (mk7) this.c;
                String str10 = (String) this.d;
                Long l = (Long) obj;
                if (l == null) {
                    a4aVar.a(null);
                    return;
                }
                TLObject f2 = mk7Var.f2(l.longValue());
                if (f2 instanceof k2d) {
                    a4aVar.a(new b4a(str10, (k2d) f2, (byte) 0));
                    return;
                } else if (f2 instanceof bxb) {
                    a4aVar.a(new b4a(str10, (bxb) f2, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 10:
                ArrayList arrayList6 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i10 = ((qba) this.b).c0;
                ArrayList u0 = zz6.e0(i10).u0(5);
                HashSet hashSet = new HashSet();
                String N3 = nm.N3((String) this.c);
                String concat = " ".concat(N3);
                if (u0 != null) {
                    for (int i11 = 0; i11 < u0.size(); i11++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i11);
                        if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && tL_messages_stickerSet3.documents != null && !hashSet.contains(Long.valueOf(stickerSet2.id))) {
                            String N32 = nm.N3(tL_messages_stickerSet3.set.title);
                            if (N32.startsWith(N3) || N32.contains(concat)) {
                                arrayList6.add(new nba(N32));
                                arrayList6.addAll(tL_messages_stickerSet3.documents);
                                hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList7 = zz6.e0(i10).w0[1];
                if (arrayList7 != null) {
                    while (i3 < arrayList7.size()) {
                        juc jucVar = (juc) arrayList7.get(i3);
                        if (jucVar != null && (stickerSet = jucVar.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                            String N33 = nm.N3(jucVar.set.title);
                            if (N33.startsWith(N3) || N33.contains(concat)) {
                                if (jucVar instanceof nuc) {
                                    TLRPC.TL_messages_stickerSet n0 = zz6.e0(i10).n0(zz6.c0(jucVar.set), Integer.valueOf(jucVar.set.hash), true, false, null);
                                    if (n0 != null) {
                                        arrayList = n0.documents;
                                    } else {
                                        arrayList = null;
                                    }
                                } else if (jucVar instanceof luc) {
                                    arrayList = ((luc) jucVar).documents;
                                } else {
                                    arrayList = jucVar.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList6.add(new nba(jucVar.set.title));
                                    arrayList6.addAll(arrayList);
                                    hashSet.add(Long.valueOf(jucVar.set.id));
                                }
                            }
                        }
                        i3++;
                    }
                }
                runnable.run();
                return;
            case 11:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                cn.g(((qba) this.b).c0).f(arrayList8);
                int size2 = arrayList8.size();
                while (i3 < size2) {
                    Object obj4 = arrayList8.get(i3);
                    i3++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj4).id));
                }
                runnable2.run();
                return;
            case 12:
                v4b v4bVar = (v4b) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                yn9 yn9Var = (yn9) this.d;
                Boolean bool3 = (Boolean) obj;
                if (bool3.booleanValue()) {
                    v4bVar.W2.add(starGift.slug);
                }
                yn9Var.a(bool3);
                return;
            case 13:
                boolean[] zArr2 = (boolean[]) this.b;
                bw0 bw0Var = (bw0) this.c;
                int[] iArr = (int[]) this.d;
                Boolean bool4 = (Boolean) obj;
                if (!zArr2[0]) {
                    if (!bool4.booleanValue()) {
                        zArr2[0] = true;
                        bw0Var.a(Boolean.FALSE);
                        return;
                    }
                    int i12 = iArr[0] - 1;
                    iArr[0] = i12;
                    if (i12 == 0) {
                        bw0Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                v4b v4bVar2 = (v4b) this.b;
                e21 e21Var = (e21) obj;
                e21Var.d();
                v4bVar2.j1(((Long) this.c).longValue(), new wy6(v4bVar2, e21Var, (a45[]) this.d, (byte) 17));
                return;
            case 15:
                v4b v4bVar3 = (v4b) this.b;
                a45 a45Var = (a45) this.d;
                String str11 = (String) obj;
                ((e21) this.c).b();
                if (!c.P(str11)) {
                    if (str11 != null) {
                        if (a45Var != null) {
                            i2 = new v41(a45Var.c, v4bVar3.K0);
                        } else {
                            i2 = v4bVar3.i();
                        }
                        i2.f0(str11, false);
                        return;
                    }
                    if (a45Var != null) {
                        a45Var.dismiss();
                    }
                    v4bVar3.dismiss();
                    e T = LaunchActivity.T();
                    if (T instanceof wrf) {
                        ((wrf) T).h1();
                        return;
                    }
                    return;
                }
                return;
            case 16:
                v4b v4bVar4 = (v4b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.c;
                wy6 wy6Var = (wy6) this.d;
                Boolean bool5 = (Boolean) obj;
                if (bool5.booleanValue()) {
                    v4bVar4.V2.add(tL_starGiftUnique2.slug);
                }
                wy6Var.a(bool5);
                return;
            case 17:
                v4b v4bVar5 = (v4b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((e21) this.c).b();
                ((a45[]) this.d)[0].dismiss();
                if (tL_error != null) {
                    nm.h3(new o1b(v4bVar5, tL_error, (byte) 6));
                    return;
                } else {
                    v4bVar5.dismiss();
                    return;
                }
            case 18:
                ze zeVar = (ze) this.c;
                oeb oebVar = (oeb) this.d;
                ((ze) this.b).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    zeVar.dismiss();
                    return;
                }
                oebVar.setErrorText(".");
                nm.F3(-6.0f, oebVar, null);
                oy0.APP_ERROR.a();
                nm.J3(oebVar);
                return;
            case 19:
                ubf ubfVar2 = (ubf) this.c;
                g8c g8cVar = (g8c) this.d;
                ((ze) this.b).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ubfVar2.a(g8cVar);
                    return;
                }
                return;
            case 20:
                bgf bgfVar = (bgf) this.b;
                String[] strArr2 = (String[]) this.c;
                uhb uhbVar = (uhb) this.d;
                Boolean bool6 = (Boolean) obj;
                vk8 vk8Var = bgfVar.a;
                if (bgfVar.i == strArr2) {
                    bgfVar.c();
                    if (!bool6.booleanValue()) {
                        PhotoViewer photoViewer = vk8Var.a;
                        mob.w(null, 2131748393, new v41(photoViewer.i0, photoViewer.z2), null);
                    } else if (bgfVar.b == uhbVar && bgfVar.d) {
                        bgfVar.a(false);
                        n92.h();
                    }
                    vk8Var.a();
                    return;
                }
                return;
            case 21:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.b;
                rm5 rm5Var = (rm5) this.c;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.d;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    rm5Var.a(wallettransaction2);
                    return;
                }
                return;
            case 22:
                kt7[] kt7VarArr = (kt7[]) this.c;
                ule uleVar = (ule) this.d;
                String str12 = (String) obj;
                ((w61) this.b).setLoading(false);
                if (!c.P(str12)) {
                    if (!TextUtils.isEmpty(str12)) {
                        new v41(kt7VarArr[0].H, uleVar).f0(str12, false);
                        return;
                    } else {
                        kt7VarArr[0].dismiss();
                        return;
                    }
                }
                return;
            case 23:
                ((luf) this.b).n0((ubf) this.c, (fb5) this.d, (pa5) obj);
                return;
            case 24:
                ((l59) ((View) obj)).w((k2d) this.b, null, (CharSequence) this.c, (CharSequence) this.d, false, false);
                return;
            case 25:
                pvf pvfVar = (pvf) this.b;
                c cVar = (c) this.c;
                k2d k2dVar2 = (k2d) this.d;
                String str13 = (String) obj;
                if (!pvfVar.r) {
                    if (!TextUtils.isEmpty(str13) && c.b(pvfVar.f, cVar.A())) {
                        ha5 ha5Var = new ha5(cVar, str13, pvfVar.e, null, new ew0(pvfVar, cVar, k2dVar2, str13));
                        cVar.H0(ha5Var);
                        pvfVar.n = new s45(ha5Var, (byte) 5);
                        return;
                    }
                    pvfVar.h = false;
                    pvfVar.d0.setLoading(false);
                    v41 b0 = v41.b0(pvfVar);
                    if (TextUtils.isEmpty(str13)) {
                        str = fj6.M0(2131742426, null);
                    } else {
                        str = "WALLET_CHANGED";
                    }
                    b0.f0(str, false);
                    return;
                }
                return;
            default:
                kt7 kt7Var = (kt7) this.c;
                ule uleVar2 = (ule) this.d;
                String str14 = (String) obj;
                ((w61) this.b).setLoading(false);
                if (str14 == null) {
                    kt7Var.dismiss();
                    return;
                } else {
                    v41.d0(str14, kt7Var.H, uleVar2);
                    return;
                }
        }
    }

    public wy6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
