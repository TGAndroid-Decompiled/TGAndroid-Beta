package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class zx8 implements rvc {
    public final byte a;
    public final Object b;

    public zx8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        boolean z6;
        boolean z7;
        wia wiaVar = (wia) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ksc kscVar = (ksc) obj2;
        via viaVar = wiaVar.a2;
        via viaVar2 = wiaVar.Z1;
        TLRPC.User user = wiaVar.S1;
        via viaVar3 = wiaVar.Y1;
        if (viaVar3 != null) {
            ArrayList arrayList2 = viaVar3.d;
            if (viaVar2 != null) {
                ArrayList arrayList3 = viaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(ztc.h(wiaVar.a).e()));
                arrayList.add(zqc.G(3, cm.M(64.0f)));
                int i5 = 29;
                if (viaVar != null && !TextUtils.isEmpty(viaVar.c.q)) {
                    ArrayList arrayList4 = viaVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(gl3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(gl3.d(tLObject)));
                            zqc x = zqc.x(tLObject);
                            if (gl3.d(tLObject) == gl3.d(wiaVar.U1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (viaVar.f) {
                        arrayList.add(zqc.p(29));
                        arrayList.add(zqc.p(29));
                        arrayList.add(zqc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(zqc.k(wiaVar.X1));
                        return;
                    }
                    return;
                }
                if (user != null) {
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            break;
                        }
                        Object obj4 = arrayList2.get(i7);
                        i7++;
                        if (gl3.d((TLObject) obj4) == gl3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(gl3.d(user)))) {
                                if (dg2.V(wiaVar.R1)) {
                                    i4 = 2131752485;
                                } else {
                                    i4 = 2131749184;
                                }
                                arrayList.add(zqc.s(on6.M0(i4, null)));
                                hashSet.add(Long.valueOf(gl3.d(user)));
                                zqc x2 = zqc.x(user);
                                if (gl3.d(user) == gl3.d(wiaVar.U1)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                x2.N(z6);
                                arrayList.add(x2);
                                z = false;
                            }
                        }
                    }
                }
                z = true;
                int size3 = arrayList2.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj5 = arrayList2.get(i8);
                    i8++;
                    TLObject tLObject2 = (TLObject) obj5;
                    int i9 = i5;
                    if (!hashSet.contains(Long.valueOf(gl3.d(tLObject2)))) {
                        if (z) {
                            if (dg2.V(wiaVar.R1)) {
                                i3 = 2131752485;
                            } else {
                                i3 = 2131749184;
                            }
                            arrayList.add(zqc.s(on6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(gl3.d(tLObject2)));
                        zqc x3 = zqc.x(tLObject2);
                        if (gl3.d(tLObject2) == gl3.d(wiaVar.U1)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        x3.N(z5);
                        arrayList.add(x3);
                    }
                    i5 = i9;
                }
                int i10 = i5;
                if (viaVar3.f) {
                    arrayList.add(zqc.p(i10));
                    arrayList.add(zqc.p(i10));
                    arrayList.add(zqc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(gl3.d(user)))) {
                    if (dg2.V(wiaVar.R1)) {
                        i2 = 2131752248;
                    } else {
                        i2 = 2131749113;
                    }
                    arrayList.add(zqc.s(on6.M0(i2, null)));
                    hashSet.add(Long.valueOf(gl3.d(user)));
                    zqc x4 = zqc.x(user);
                    if (gl3.d(user) == gl3.d(wiaVar.U1)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    x4.N(z4);
                    arrayList.add(x4);
                    z2 = false;
                } else {
                    z2 = true;
                }
                int size4 = arrayList3.size();
                int i11 = 0;
                while (i11 < size4) {
                    Object obj6 = arrayList3.get(i11);
                    i11++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(gl3.d(tLObject3)))) {
                        if (z2) {
                            if (dg2.V(wiaVar.R1)) {
                                i = 2131752248;
                            } else {
                                i = 2131749113;
                            }
                            arrayList.add(zqc.s(on6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(gl3.d(tLObject3)));
                        zqc x5 = zqc.x(tLObject3);
                        if (gl3.d(tLObject3) == gl3.d(wiaVar.U1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && viaVar2.f) {
                    arrayList.add(zqc.p(i10));
                    arrayList.add(zqc.p(i10));
                    arrayList.add(zqc.p(i10));
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        via viaVar = (via) this.b;
        ArrayList arrayList = viaVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = viaVar.a;
        ArrayList arrayList2 = viaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (viaVar.r) {
                arrayList2.clear();
                viaVar.r = false;
            }
            viaVar.h = true;
            viaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        ep7.s1(i).k4(channels_channelparticipants.users, false);
        ep7.s1(i).d4(channels_channelparticipants.chats, false);
        if (viaVar.r) {
            arrayList2.clear();
            viaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = ep7.s1(i).b2(gl3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            viaVar.h = true;
        }
        viaVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        long j;
        bja bjaVar = (bja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ksc kscVar = (ksc) obj2;
        reb rebVar = bjaVar.S1;
        if (rebVar == null) {
            return;
        }
        ArrayList arrayList2 = rebVar.l;
        arrayList.add(zqc.F(cm.M(16.0f)));
        if (rebVar.i && arrayList2.isEmpty()) {
            zqc q = zqc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            zqc q2 = zqc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            zqc q3 = zqc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            zqc q4 = zqc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            zqc q5 = zqc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            zqc q6 = zqc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            zqc q7 = zqc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            zqc q8 = zqc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            zqc q9 = zqc.q(9, 34);
            q9.v = 1;
            arrayList.add(q9);
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 3;
            int i4 = 0;
            while (i4 < size) {
                Object obj3 = arrayList2.get(i4);
                i4++;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!savedStarGift.collection_id.contains(Integer.valueOf(bjaVar.R1))) {
                    zqc j2 = n75.j(savedStarGift, true, false);
                    HashSet hashSet = bjaVar.T1;
                    int i5 = savedStarGift.msg_id;
                    if (i5 == 0) {
                        j = savedStarGift.saved_id;
                    } else {
                        j = i5;
                    }
                    j2.N(hashSet.contains(Long.valueOf(j)));
                    j2.v = 1;
                    arrayList.add(j2);
                    i3--;
                    if (i3 == 0) {
                        i3 = 3;
                    }
                }
            }
            if (rebVar.i || !rebVar.j) {
                while (true) {
                    if (i3 <= 0) {
                        i = 3;
                    } else {
                        i = i3;
                    }
                    if (i2 >= i) {
                        break;
                    }
                    i2++;
                    zqc q10 = zqc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(zqc.F(cm.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        eja ejaVar = (eja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ksc kscVar = (ksc) obj2;
        int i2 = ejaVar.V1;
        onb onbVar = ejaVar.T1;
        if (onbVar == null) {
            return;
        }
        arrayList.add(zqc.F(cm.M(16.0f)));
        ArrayList arrayList2 = onbVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            ug7 ug7Var = (ug7) obj3;
            int i6 = qpb.c;
            zqc M = zqc.M(qpb.class);
            M.v = 1;
            M.A = 0;
            M.H = ug7Var;
            if (ug7Var != null && (storyItem = ug7Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            M.C = j;
            M.f = true;
            M.w = i2;
            M.N(ejaVar.U1.containsKey(Integer.valueOf(ug7Var.f1())));
            M.v = 1;
            arrayList.add(M);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (onbVar.k() || !onbVar.r) {
            while (true) {
                if (i4 <= 0) {
                    i = i2;
                } else {
                    i = i4;
                }
                if (i3 >= i) {
                    break;
                }
                i3++;
                zqc q = zqc.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(zqc.F(cm.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        String str;
        t8b t8bVar = (t8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ksc kscVar = (ksc) obj2;
        ArrayList arrayList2 = t8bVar.X1;
        boolean z = t8bVar.o2;
        ag0 ag0Var = t8bVar.a2;
        ArrayList arrayList3 = t8bVar.V1;
        ArrayList arrayList4 = t8bVar.U1;
        ag0 ag0Var2 = t8bVar.Z1;
        ag0 ag0Var3 = t8bVar.Y1;
        ArrayList arrayList5 = t8bVar.W1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(zqc.F(cm.M(315.0f)));
            int i = 0;
            ag0Var3.a = 0;
            ag0Var3.e();
            ag0Var2.a = 0;
            ag0Var2.e();
            ag0Var.a = 0;
            ag0Var.e();
            int i2 = t8bVar.d2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(zqc.g(cm.V2(on6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(q8b.i(i2, new p8b((TL_stars.starGiftAttributeBackdrop) ag0Var3.e(), (TL_stars.starGiftAttributePattern) ag0Var2.e(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(zqc.g(cm.V2(on6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(q8b.i(i2, new p8b((TL_stars.starGiftAttributeBackdrop) ag0Var3.e(), (TL_stars.starGiftAttributePattern) ag0Var2.e(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(zqc.g(cm.V2(on6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(q8b.i(i2, new p8b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) ag0Var2.e(), (TL_stars.starGiftAttributeModel) ag0Var.e())));
                }
            } else if (i2 == 2) {
                arrayList.add(zqc.g(cm.V2(on6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(q8b.i(i2, new p8b((TL_stars.starGiftAttributeBackdrop) ag0Var3.e(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) ag0Var.e())));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        int i;
        String e;
        qgb qgbVar = (qgb) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ksc kscVar = (ksc) obj2;
        arrayList.add(zqc.k(qgbVar.R1));
        arrayList.add(zqc.v(on6.M0(2131743734, null)));
        ArrayList r = afb.v(qgbVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!qgbVar.W1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = rgb.b;
                    zqc M = zqc.M(rgb.class);
                    M.d = i4;
                    M.A = i3;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = on6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = yj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    M.n = e;
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i3 = i5;
                }
            }
            boolean z = qgbVar.W1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747451;
                } else {
                    i = 2131747442;
                }
                String M0 = on6.M0(i, null);
                int i7 = ngb.b;
                zqc M2 = zqc.M(ngb.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !qgbVar.W1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(zqc.p(31));
            arrayList.add(zqc.p(31));
            arrayList.add(zqc.p(31));
        }
        arrayList.add(zqc.k(qgbVar.S1));
    }

    private final void h(Object obj, Object obj2) {
        ugb ugbVar = (ugb) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ksc kscVar = (ksc) obj2;
        long j = ugbVar.R1;
        at0 at0Var = ugbVar.S1;
        arrayList.add(zqc.m(at0Var));
        boolean z = ugbVar.X1;
        if (z) {
            arrayList.add(zqc.v(on6.M0(2131743734, null)));
        }
        ArrayList w = afb.v(ugbVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !ugbVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(rgb.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747442;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(zqc.k(at0Var));
                    arrayList.add(zqc.v(on6.M0(2131743734, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(rgb.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(rgb.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = ugbVar.Z1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747451;
                            }
                            String M0 = on6.M0(i5, null);
                            int i9 = ngb.b;
                            zqc M = zqc.M(ngb.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !ugbVar.Z1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        ugbVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = ugbVar.Z1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747451;
                        }
                        String M02 = on6.M0(i5, null);
                        int i10 = ngb.b;
                        zqc M2 = zqc.M(ngb.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !ugbVar.Z1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(rgb.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(zqc.p(31));
                arrayList.add(zqc.p(31));
                arrayList.add(zqc.p(31));
            }
        }
        arrayList.add(zqc.k(ugbVar.T1));
    }

    @Override
    public final void a(java.lang.Object r30, java.lang.Object r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zx8.a(java.lang.Object, java.lang.Object):void");
    }
}
