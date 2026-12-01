package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
public final class ym8 implements ihc {
    public final byte a;
    public final Object b;

    public ym8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym8.b(java.lang.Object, java.lang.Object):void");
    }

    private final void c(Object obj, Object obj2) {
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
        t6a t6aVar = (t6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lec lecVar = (lec) obj2;
        s6a s6aVar = t6aVar.X1;
        s6a s6aVar2 = t6aVar.W1;
        TLRPC.User user = t6aVar.P1;
        s6a s6aVar3 = t6aVar.V1;
        if (s6aVar3 != null) {
            ArrayList arrayList2 = s6aVar3.d;
            if (s6aVar2 != null) {
                ArrayList arrayList3 = s6aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(yfc.h(t6aVar.a).e()));
                arrayList.add(cdc.E(3, gl.M(64.0f)));
                int i5 = 29;
                if (s6aVar != null && !TextUtils.isEmpty(s6aVar.c.q)) {
                    ArrayList arrayList4 = s6aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(bh3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(bh3.d(tLObject)));
                            cdc w = cdc.w(tLObject);
                            if (bh3.d(tLObject) == bh3.d(t6aVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            w.L(z7);
                            arrayList.add(w);
                        }
                    }
                    if (s6aVar.f) {
                        arrayList.add(cdc.p(29));
                        arrayList.add(cdc.p(29));
                        arrayList.add(cdc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(cdc.k(t6aVar.U1));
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
                        if (bh3.d((TLObject) obj4) == bh3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(bh3.d(user)))) {
                                if (ae2.V(t6aVar.O1)) {
                                    i4 = 2131752483;
                                } else {
                                    i4 = 2131749245;
                                }
                                arrayList.add(cdc.r(ue6.M0(i4, null)));
                                hashSet.add(Long.valueOf(bh3.d(user)));
                                cdc w2 = cdc.w(user);
                                if (bh3.d(user) == bh3.d(t6aVar.R1)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                w2.L(z6);
                                arrayList.add(w2);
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
                    if (!hashSet.contains(Long.valueOf(bh3.d(tLObject2)))) {
                        if (z) {
                            if (ae2.V(t6aVar.O1)) {
                                i3 = 2131752483;
                            } else {
                                i3 = 2131749245;
                            }
                            arrayList.add(cdc.r(ue6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(bh3.d(tLObject2)));
                        cdc w3 = cdc.w(tLObject2);
                        if (bh3.d(tLObject2) == bh3.d(t6aVar.R1)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        w3.L(z5);
                        arrayList.add(w3);
                    }
                    i5 = i9;
                }
                int i10 = i5;
                if (s6aVar3.f) {
                    arrayList.add(cdc.p(i10));
                    arrayList.add(cdc.p(i10));
                    arrayList.add(cdc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(bh3.d(user)))) {
                    if (ae2.V(t6aVar.O1)) {
                        i2 = 2131752246;
                    } else {
                        i2 = 2131749174;
                    }
                    arrayList.add(cdc.r(ue6.M0(i2, null)));
                    hashSet.add(Long.valueOf(bh3.d(user)));
                    cdc w4 = cdc.w(user);
                    if (bh3.d(user) == bh3.d(t6aVar.R1)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    w4.L(z4);
                    arrayList.add(w4);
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
                    if (!hashSet.contains(Long.valueOf(bh3.d(tLObject3)))) {
                        if (z2) {
                            if (ae2.V(t6aVar.O1)) {
                                i = 2131752246;
                            } else {
                                i = 2131749174;
                            }
                            arrayList.add(cdc.r(ue6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(bh3.d(tLObject3)));
                        cdc w5 = cdc.w(tLObject3);
                        if (bh3.d(tLObject3) == bh3.d(t6aVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        w5.L(z3);
                        arrayList.add(w5);
                    }
                }
                if (!arrayList3.isEmpty() && s6aVar2.f) {
                    arrayList.add(cdc.p(i10));
                    arrayList.add(cdc.p(i10));
                    arrayList.add(cdc.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        s6a s6aVar = (s6a) this.b;
        ArrayList arrayList = s6aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = s6aVar.a;
        ArrayList arrayList2 = s6aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (s6aVar.r) {
                arrayList2.clear();
                s6aVar.r = false;
            }
            s6aVar.h = true;
            s6aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        fg7.s1(i).j4(channels_channelparticipants.users, false);
        fg7.s1(i).c4(channels_channelparticipants.chats, false);
        if (s6aVar.r) {
            arrayList2.clear();
            s6aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = fg7.s1(i).b2(bh3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            s6aVar.h = true;
        }
        s6aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        int i;
        long j;
        z6a z6aVar = (z6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lec lecVar = (lec) obj2;
        w1b w1bVar = z6aVar.P1;
        if (w1bVar == null) {
            return;
        }
        ArrayList arrayList2 = w1bVar.l;
        arrayList.add(cdc.D(gl.M(16.0f)));
        if (w1bVar.i && arrayList2.isEmpty()) {
            cdc q = cdc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            cdc q2 = cdc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            cdc q3 = cdc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            cdc q4 = cdc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            cdc q5 = cdc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            cdc q6 = cdc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            cdc q7 = cdc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            cdc q8 = cdc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            cdc q9 = cdc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(z6aVar.O1))) {
                    int i5 = f05.b;
                    cdc K = cdc.K(f05.class);
                    K.v = 1;
                    K.A = 0;
                    K.H = savedStarGift;
                    K.r = true;
                    K.f = true;
                    K.s = false;
                    HashSet hashSet = z6aVar.Q1;
                    int i6 = savedStarGift.msg_id;
                    if (i6 == 0) {
                        j = savedStarGift.saved_id;
                    } else {
                        j = i6;
                    }
                    K.L(hashSet.contains(Long.valueOf(j)));
                    K.v = 1;
                    arrayList.add(K);
                    i3--;
                    if (i3 == 0) {
                        i3 = 3;
                    }
                }
            }
            if (w1bVar.i || !w1bVar.j) {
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
                    cdc q10 = cdc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(cdc.D(gl.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        c7a c7aVar = (c7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lec lecVar = (lec) obj2;
        int i2 = c7aVar.S1;
        tab tabVar = c7aVar.Q1;
        if (tabVar == null) {
            return;
        }
        arrayList.add(cdc.D(gl.M(16.0f)));
        ArrayList arrayList2 = tabVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            z77 z77Var = (z77) obj3;
            int i6 = pcb.c;
            cdc K = cdc.K(pcb.class);
            K.v = 1;
            K.A = 0;
            K.H = z77Var;
            if (z77Var != null && (storyItem = z77Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            K.C = j;
            K.f = true;
            K.w = i2;
            K.L(c7aVar.R1.containsKey(Integer.valueOf(z77Var.e1())));
            K.v = 1;
            arrayList.add(K);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (tabVar.k() || !tabVar.r) {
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
                cdc q = cdc.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(cdc.D(gl.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        String str;
        bwa bwaVar = (bwa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lec lecVar = (lec) obj2;
        ArrayList arrayList2 = bwaVar.U1;
        boolean z = bwaVar.l2;
        qe0 qe0Var = bwaVar.X1;
        ArrayList arrayList3 = bwaVar.S1;
        ArrayList arrayList4 = bwaVar.R1;
        qe0 qe0Var2 = bwaVar.W1;
        qe0 qe0Var3 = bwaVar.V1;
        ArrayList arrayList5 = bwaVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(cdc.D(gl.M(315.0f)));
            int i = 0;
            qe0Var3.a = 0;
            qe0Var3.b();
            qe0Var2.a = 0;
            qe0Var2.b();
            qe0Var.a = 0;
            qe0Var.b();
            int i2 = bwaVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(cdc.g(gl.T2(ue6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(yva.i(i2, new xva((TL_stars.starGiftAttributeBackdrop) qe0Var3.b(), (TL_stars.starGiftAttributePattern) qe0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(cdc.g(gl.T2(ue6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(yva.i(i2, new xva((TL_stars.starGiftAttributeBackdrop) qe0Var3.b(), (TL_stars.starGiftAttributePattern) qe0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(cdc.g(gl.T2(ue6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(yva.i(i2, new xva((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) qe0Var2.b(), (TL_stars.starGiftAttributeModel) qe0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(cdc.g(gl.T2(ue6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(yva.i(i2, new xva((TL_stars.starGiftAttributeBackdrop) qe0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) qe0Var.b())));
                }
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        int i;
        String e;
        u3b u3bVar = (u3b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lec lecVar = (lec) obj2;
        arrayList.add(cdc.k(u3bVar.O1));
        arrayList.add(cdc.u(ue6.M0(2131743859, null)));
        ArrayList r = f2b.v(u3bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!u3bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = v3b.b;
                    cdc K = cdc.K(v3b.class);
                    K.d = i4;
                    K.A = i3;
                    long j = tL_starsGiftOption.stars;
                    K.C = j;
                    K.m = ue6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = ni0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    K.n = e;
                    K.H = tL_starsGiftOption;
                    arrayList.add(K);
                    i3 = i5;
                }
            }
            boolean z = u3bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747564;
                } else {
                    i = 2131747555;
                }
                String M0 = ue6.M0(i, null);
                int i7 = r3b.b;
                cdc K2 = cdc.K(r3b.class);
                K2.d = -1;
                K2.m = M0;
                K2.f = !u3bVar.T1;
                K2.r = true;
                arrayList.add(K2);
            }
        } else {
            arrayList.add(cdc.p(31));
            arrayList.add(cdc.p(31));
            arrayList.add(cdc.p(31));
        }
        arrayList.add(cdc.k(u3bVar.P1));
    }

    private final void i(Object obj, Object obj2) {
        y3b y3bVar = (y3b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lec lecVar = (lec) obj2;
        long j = y3bVar.O1;
        or0 or0Var = y3bVar.P1;
        arrayList.add(cdc.m(or0Var));
        boolean z = y3bVar.U1;
        if (z) {
            pp1.o(2131743859, null, arrayList);
        }
        ArrayList w = f2b.v(y3bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !y3bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(v3b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747555;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(cdc.k(or0Var));
                    arrayList.add(cdc.u(ue6.M0(2131743859, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(v3b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(v3b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = y3bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747564;
                            }
                            String M0 = ue6.M0(i5, null);
                            int i9 = r3b.b;
                            cdc K = cdc.K(r3b.class);
                            K.d = -1;
                            K.m = M0;
                            K.f = !y3bVar.W1;
                            K.r = true;
                            arrayList.add(K);
                        }
                    } else {
                        y3bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = y3bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747564;
                        }
                        String M02 = ue6.M0(i5, null);
                        int i10 = r3b.b;
                        cdc K2 = cdc.K(r3b.class);
                        K2.d = -1;
                        K2.m = M02;
                        K2.f = !y3bVar.W1;
                        K2.r = true;
                        arrayList.add(K2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(v3b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(cdc.p(31));
                arrayList.add(cdc.p(31));
                arrayList.add(cdc.p(31));
            }
        }
        arrayList.add(cdc.k(y3bVar.Q1));
    }

    private final void j(Object obj, Object obj2) {
        int i;
        z3b z3bVar = (z3b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lec lecVar = (lec) obj2;
        pp1.o(2131743859, null, arrayList);
        ArrayList w = f2b.v(z3bVar.a, false).w();
        if (w != null && !w.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < w.size(); i4++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                if (tL_starsTopupOption.extended && !z3bVar.Q1) {
                    i2++;
                } else {
                    arrayList.add(v3b.i(i4, i3, tL_starsTopupOption));
                    i3++;
                }
            }
            boolean z = z3bVar.Q1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747564;
                } else {
                    i = 2131747555;
                }
                String M0 = ue6.M0(i, null);
                int i5 = r3b.b;
                cdc K = cdc.K(r3b.class);
                K.d = -1;
                K.m = M0;
                K.f = !z3bVar.Q1;
                K.r = true;
                arrayList.add(K);
            }
        } else {
            arrayList.add(cdc.p(31));
            arrayList.add(cdc.p(31));
            arrayList.add(cdc.p(31));
            arrayList.add(cdc.p(31));
            arrayList.add(cdc.p(31));
        }
        arrayList.add(cdc.k(z3bVar.O1));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        int i;
        float f;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        ArrayList arrayList;
        HashSet hashSet;
        int i6;
        String str2;
        boolean z6;
        byte b = this.a;
        char c = 3;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                return;
            case 1:
                vn8 vn8Var = (vn8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                lec lecVar = (lec) obj2;
                String M0 = ue6.M0(2131754261, null);
                cdc cdcVar = new cdc(2);
                cdcVar.m = M0;
                cdcVar.k = 2131623947;
                arrayList2.add(cdcVar);
                cdc i7 = cdc.i(1, ue6.M0(2131754262, null));
                i7.L(vn8Var.n);
                arrayList2.add(i7);
                arrayList2.add(cdc.B(2, null));
                if (vn8Var.n) {
                    pp1.o(2131746596, null, arrayList2);
                    int[] a = xra.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) vn8Var.getMessagesController().l4.Q1.f());
                    we8 we8Var = new we8((byte) 4);
                    wra wraVar = new wra();
                    wraVar.c = a;
                    wraVar.d = (byte) 20;
                    wraVar.e = we8Var;
                    vn8Var.b.d((int) Utilities.k(vn8Var.r, 10000L, 0L), wraVar, new ul7(vn8Var, (byte) 17));
                    arrayList2.add(cdc.j(3, vn8Var.b));
                    if (vn8Var.r > 0) {
                        str = vn8Var.Z();
                    } else {
                        str = null;
                    }
                    arrayList2.add(cdc.B(4, str));
                    TLRPC.Chat M02 = vn8Var.getMessagesController().M0(Long.valueOf(vn8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(ae2.K(M02, false))) {
                        vn8Var.c.setLink(vn8Var.getMessagesController().N2 + "/" + ae2.K(M02, false) + "?direct");
                        arrayList2.add(cdc.u(ue6.M0(2131752351, null)));
                        arrayList2.add(cdc.j(5, vn8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                zn8 zn8Var = (zn8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                lec lecVar2 = (lec) obj2;
                ArrayList arrayList4 = zn8Var.e;
                ArrayList arrayList5 = zn8Var.n;
                if (zn8Var.d == null) {
                    arrayList3.add(cdc.q(-1, 7));
                    arrayList3.add(cdc.q(-2, 7));
                    arrayList3.add(cdc.q(-3, 7));
                    zn8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(zn8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(cdc.r(ue6.M0(2131745442, null)));
                    }
                    int size = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj4 = arrayList4.get(i8);
                        i8++;
                        cdc cdcVar2 = new cdc(33);
                        cdcVar2.H = (z77) obj4;
                        arrayList3.add(cdcVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(cdc.r(ue6.M0(2131745443, null)));
                    }
                    int size2 = arrayList5.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj5 = arrayList5.get(i9);
                        i9++;
                        cdc cdcVar3 = new cdc(33);
                        cdcVar3.H = (z77) obj5;
                        arrayList3.add(cdcVar3);
                    }
                }
                if (zn8Var.w || ((zn8Var.N && !zn8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !zn8Var.s))) {
                    arrayList3.add(cdc.q(zn8Var.M * 3, 7));
                    arrayList3.add(cdc.q((zn8Var.M * 3) + 1, 7));
                    arrayList3.add(cdc.q((zn8Var.M * 3) + 2, 7));
                }
                zn8Var.R = arrayList3.isEmpty();
                return;
            case 3:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.E0(true);
                    return;
                }
                return;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                Bitmap bitmap = (Bitmap) obj;
                RectF rectF = ProfileActivity.Z6;
                c25 c25Var = profileActivity.Q6;
                c25Var.a((Bitmap) obj2);
                fl0.d(c25Var, profileActivity.fragmentView);
                profileActivity.R6.d();
                return;
            case 5:
                py8 py8Var = (py8) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                lec lecVar3 = (lec) obj2;
                vsb vsbVar = py8Var.c;
                yka ykaVar = py8Var.a;
                w1b w1bVar = py8Var.e;
                if (w1bVar != null) {
                    if ((!w1bVar.e || w1bVar.g != 783) && w1bVar.l.size() <= 0) {
                        w1b w1bVar2 = py8Var.e;
                        if (w1bVar2.j && !w1bVar2.i) {
                            return;
                        }
                    }
                    w1b w1bVar3 = py8Var.e;
                    if (w1bVar3 != null && (i3 = w1bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    w1b w1bVar4 = py8Var.e;
                    if (w1bVar4 != null) {
                        ArrayList arrayList7 = w1bVar4.l;
                        int size3 = arrayList7.size();
                        int i10 = 0;
                        while (true) {
                            int i11 = 3;
                            while (i10 < size3) {
                                Object obj6 = arrayList7.get(i10);
                                i10++;
                                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                                boolean z7 = py8Var.d;
                                int i12 = f05.b;
                                cdc K = cdc.K(f05.class);
                                K.v = 1;
                                K.A = 0;
                                K.H = savedStarGift;
                                K.r = true;
                                K.f = false;
                                K.s = z7;
                                if (py8Var.h && (py8Var.e != ykaVar.d || savedStarGift.pinned_to_top)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                K.h = z;
                                arrayList6.add(K);
                                i11--;
                                if (i11 == 0) {
                                    break;
                                }
                            }
                            w1b w1bVar5 = py8Var.e;
                            if (w1bVar5.i || !w1bVar5.j) {
                                int i13 = 0;
                                while (true) {
                                    if (i11 <= 0) {
                                        i2 = 3;
                                    } else {
                                        i2 = i11;
                                    }
                                    if (i13 < i2) {
                                        i13++;
                                        cdc q = cdc.q(i13, 34);
                                        q.v = 1;
                                        arrayList6.add(q);
                                    }
                                }
                            }
                        }
                    }
                    if (ykaVar.d == py8Var.e) {
                        arrayList6.add(cdc.D(gl.M(20.0f)));
                        if (ykaVar.c == yfc.h(py8Var.b).e()) {
                            int i14 = zsb.z6;
                            int v0 = zsb.v0(i14, vsbVar);
                            String M03 = ue6.M0(2131746390, null);
                            int M = gl.M(24.0f);
                            int i15 = qy8.b;
                            cdc K2 = cdc.K(qy8.class);
                            K2.m = M03;
                            K2.A = 17;
                            K2.C = v0;
                            K2.B = 14.0f;
                            K2.i = M;
                            K2.k = 0;
                            K2.r = false;
                            K2.H = vsbVar;
                            K2.I = Integer.valueOf(i14);
                            arrayList6.add(K2);
                        }
                        arrayList6.add(cdc.D(gl.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(cdc.D(gl.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (py8Var.I) {
                            f = 42.0f;
                        } else {
                            f = 12.0f;
                        }
                        arrayList6.add(0, cdc.D(gl.M(f)));
                    }
                    if (py8Var.f.getSpanCount() != max) {
                        gl.d3(new ay8(py8Var, max, (byte) 1));
                    }
                    ykaVar.p();
                    ykaVar.post(new ux8(ykaVar, (byte) 3));
                    return;
                }
                return;
            case 6:
                h09 h09Var = (h09) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!h09Var.T && !h09Var.S) {
                    h09Var.H = bitmap2;
                    h09Var.n.invalidate();
                    h09Var.d();
                    h09Var.F.a(bitmap3);
                    h09Var.h.post(new d09(h09Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 7:
                e39 e39Var = (e39) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = e39Var.e;
                e39Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    e39Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        e39Var.b.serializeToStream(serializedData);
                        fg7.s1(e39Var.a).Y3.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                }
                if (shareThemeBackdrops != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                e39Var.d = z2;
                ArrayList arrayList9 = new ArrayList(arrayList8);
                arrayList8.clear();
                int size4 = arrayList9.size();
                int i16 = 0;
                while (i16 < size4) {
                    Object obj7 = arrayList9.get(i16);
                    i16++;
                    ((Runnable) obj7).run();
                }
                return;
            case 8:
                eg9 eg9Var = (eg9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                lec lecVar4 = (lec) obj2;
                qec qecVar = eg9Var.f;
                fg9 fg9Var = eg9Var.w;
                ArrayList arrayList11 = fg9Var.n1;
                uo0 uo0Var = eg9Var.h;
                if (uo0Var.getMeasuredHeight() <= 0) {
                    uo0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), Integer.MIN_VALUE));
                }
                cdc D = cdc.D(uo0Var.getMeasuredHeight());
                D.d = -1;
                D.t = true;
                arrayList10.add(D);
                int measuredHeight = (int) ((uo0Var.getMeasuredHeight() / gl.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = eg9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || eg9Var.c != null || eg9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || eg9Var.c != null) {
                        Context context = eg9Var.getContext();
                        int i17 = zsb.L6;
                        int i18 = fg9.r1;
                        li5 li5Var = new li5(context, i17, 21, 0, 0, false, false, fg9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = eg9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            li5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = eg9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                li5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        xtb.h(zsb.h5, fg9Var.H0, li5Var);
                        cdc k = cdc.k(li5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (eg9Var.b != null) {
                        for (int i19 = 0; i19 < eg9Var.b.options.size(); i19++) {
                            cdc cdcVar4 = new cdc(30);
                            cdcVar4.m = eg9Var.b.options.get(i19).text;
                            cdcVar4.k = 2131232067;
                            cdcVar4.d = i19;
                            arrayList10.add(cdcVar4);
                            measuredHeight += 50;
                        }
                    } else if (eg9Var.c != null) {
                        for (int i20 = 0; i20 < eg9Var.c.options.size(); i20++) {
                            cdc cdcVar5 = new cdc(30);
                            cdcVar5.m = eg9Var.c.options.get(i20).text;
                            cdcVar5.k = 2131232067;
                            cdcVar5.d = i20;
                            arrayList10.add(cdcVar5);
                            measuredHeight += 50;
                        }
                    } else if (eg9Var.d != null) {
                        if (eg9Var.n == null) {
                            Context context2 = eg9Var.getContext();
                            int i21 = fg9.r1;
                            dg9 dg9Var = new dg9(eg9Var, context2, fg9Var.H0);
                            eg9Var.n = dg9Var;
                            dg9Var.setShowLimitWhenNear(100);
                        }
                        gv3 gv3Var = eg9Var.n.d;
                        if (eg9Var.d.optional) {
                            i4 = 2131745955;
                        } else {
                            i4 = 2131745961;
                        }
                        gv3Var.setHint(ue6.M0(i4, null));
                        cdc k2 = cdc.k(eg9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = fg9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745957;
                            } else {
                                i5 = 2131745960;
                            }
                            arrayList10.add(cdc.C(ue6.M0(i5, null)));
                        } else if (bh3.D(j)) {
                            arrayList10.add(cdc.C(ue6.M0(2131745956, null)));
                        } else if (ae2.V(fg7.s1(fg9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(cdc.C(ue6.M0(2131745959, null)));
                        } else {
                            arrayList10.add(cdc.C(ue6.M0(2131745958, null)));
                        }
                        if (eg9Var.r == null) {
                            o51 o51Var = new o51(fg9Var.H0, eg9Var.getContext(), true);
                            eg9Var.s = o51Var;
                            o51Var.i(ue6.M0(2131745954, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(eg9Var.getContext());
                            eg9Var.r = frameLayout;
                            xtb.h(zsb.h5, fg9Var.H0, frameLayout);
                            eg9Var.r.addView(eg9Var.s, rxe.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(eg9Var.getContext());
                            xtb.h(zsb.d7, fg9Var.H0, view);
                            eg9Var.r.addView(view, rxe.a(-1.0f, 1.0f / gl.p, 48));
                        }
                        o51 o51Var2 = eg9Var.s;
                        if (!eg9Var.d.optional && TextUtils.isEmpty(eg9Var.n.getText())) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        o51Var2.setEnabled(z3);
                        eg9Var.s.setOnClickListener(new ds8(eg9Var, (byte) 6));
                        cdc k3 = cdc.k(eg9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((cdc) m00.g(1, arrayList10)).j = true;
                    if (fg9Var.k1 && eg9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(eg9Var.getContext());
                        Drawable mutate = eg9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        xtb.x(frameLayout2, mutate, zsb.b7, fg9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        xtb.x(frameLayout2, colorDrawable, zsb.a7, fg9Var.H0, PorterDuff.Mode.SRC_IN);
                        co2 co2Var = new co2(colorDrawable, mutate, 0, 0);
                        co2Var.x = true;
                        frameLayout2.setBackground(co2Var);
                        t96 t96Var = new t96(eg9Var.getContext(), null);
                        t96Var.setTextSize(1, 14.0f);
                        t96Var.setText(gl.I2(ue6.M0(2131745952, null), fg9Var.H0, null));
                        xtb.X(t96Var, zsb.A6, fg9Var.H0);
                        t96Var.setGravity(17);
                        frameLayout2.addView(t96Var, rxe.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        cdc k4 = cdc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (qecVar != null) {
                    int i22 = fg9.r1;
                    if (fg9Var.b.getMeasuredHeight() - gl.m < gl.M(measuredHeight)) {
                        qecVar.f3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    qecVar.f3.j1(true);
                    return;
                }
                return;
            case 9:
                fi9 fi9Var = (fi9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                lec lecVar5 = (lec) obj2;
                wh9 wh9Var = fi9Var.e;
                ArrayList arrayList13 = wh9Var.e;
                int size5 = arrayList13.size();
                int i23 = 0;
                while (i23 < size5) {
                    Object obj8 = arrayList13.get(i23);
                    i23++;
                    arrayList12.add(f05.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (wh9Var.z || !wh9Var.A) {
                    cdc q2 = cdc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    cdc q3 = cdc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    cdc q4 = cdc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (wh9Var.e.isEmpty()) {
                        cdc q5 = cdc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        cdc q6 = cdc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        cdc q7 = cdc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        cdc q8 = cdc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        cdc q9 = cdc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        cdc q10 = cdc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        cdc q11 = cdc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        cdc q12 = cdc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        cdc q13 = cdc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        cdc q14 = cdc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        cdc q15 = cdc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        cdc q16 = cdc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !wh9Var.z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                fi9Var.s0(z4);
                return;
            case 10:
                ei9 ei9Var = (ei9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                lec lecVar6 = (lec) obj2;
                di9 di9Var = ei9Var.P1;
                if (di9Var != null) {
                    w1b w1bVar6 = di9Var.b;
                    wh9 wh9Var2 = di9Var.c;
                    if (w1bVar6 != null && wh9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(ei9Var.a).getCurrentTime();
                        arrayList14.add(cdc.t(-1, ue6.M0(2131749708, null)));
                        ArrayList arrayList15 = w1bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z8 = true;
                        int i24 = 0;
                        int i25 = 0;
                        while (i25 < size6) {
                            Object obj9 = arrayList15.get(i25);
                            i25++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            char c2 = c;
                            if (ei9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) || mx7.n(savedStarGift2.gift)) {
                                c = c2;
                            } else {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                cdc i26 = f05.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i26.g = z5;
                                arrayList14.add(i26);
                                i24++;
                                c = c2;
                                z8 = false;
                            }
                        }
                        if (!w1bVar6.i && w1bVar6.j) {
                            if (z8) {
                                arrayList14.add(cdc.g(ue6.M0(2131749707, null)));
                            }
                        } else {
                            int i27 = i24 % 3;
                            int i28 = 6 - i27;
                            for (int i29 = 0; i29 < i28; i29++) {
                                cdc q17 = cdc.q((i29 - i27) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (wh9Var2.f > 0 || ei9Var.a2) {
                            ei9Var.a2 = true;
                            String M04 = ue6.M0(2131749710, null);
                            cdc cdcVar6 = new cdc(42);
                            cdcVar6.d = -2;
                            cdcVar6.p = M04;
                            arrayList14.add(cdcVar6);
                            HorizontalScrollView horizontalScrollView = ei9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(cdc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = wh9Var2.e;
                            int size7 = arrayList16.size();
                            int i30 = 0;
                            while (i30 < size7) {
                                Object obj10 = arrayList16.get(i30);
                                i30++;
                                arrayList14.add(f05.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (wh9Var2.z || !wh9Var2.A) {
                                cdc q18 = cdc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                cdc q19 = cdc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                cdc q20 = cdc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                cdc q21 = cdc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                cdc q22 = cdc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                cdc q23 = cdc.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 11:
                lec lecVar7 = (lec) obj2;
                ((ArrayList) obj).add(cdc.k(((wg5) obj3).P1));
                return;
            case 12:
                nj9 nj9Var = (nj9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                lec lecVar8 = (lec) obj2;
                arrayList17.add(cdc.j(1, nj9Var.R1));
                arrayList17.add(cdc.j(3, nj9Var.U1));
                if (nj9Var.Z1 != null) {
                    arrayList17.add(cdc.j(2, nj9Var.S1));
                    return;
                }
                return;
            case 13:
                en9.Q3((en9[]) obj3, (ArrayList) obj, (lec) obj2);
                return;
            case 14:
                b(obj, obj2);
                return;
            case 15:
                cz9 cz9Var = (cz9) obj3;
                cz9Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                cz9Var.e = paint;
                Bitmap bitmap4 = cz9Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                cz9Var.d = bitmapShader;
                paint.setShader(bitmapShader);
                cz9Var.f = new Matrix();
                c25 c25Var2 = cz9Var.h;
                c25Var2.a((Bitmap) obj2);
                fl0.d(c25Var2, cz9Var.s);
                ViewGroup viewGroup = cz9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 16:
                lec lecVar9 = (lec) obj2;
                ((ArrayList) obj).add(cdc.k(((wg5) obj3).P1));
                return;
            case 17:
                c(obj, obj2);
                return;
            case 18:
                d(obj, obj2);
                return;
            case 19:
                e(obj, obj2);
                return;
            case 20:
                f(obj, obj2);
                return;
            case 21:
                kca kcaVar = (kca) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    kcaVar.getMessagesController().Y3(updates, false);
                    return;
                }
                return;
            case 22:
                lec lecVar10 = (lec) obj2;
                ((nga) obj3).a0((ArrayList) obj);
                return;
            case 23:
                nva nvaVar = (nva) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                lec lecVar11 = (lec) obj2;
                LinearLayout linearLayout = nvaVar.P1;
                if (linearLayout != null) {
                    arrayList18.add(cdc.k(linearLayout));
                }
                LinearLayout linearLayout2 = nvaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList18.add(cdc.k(linearLayout2));
                    return;
                }
                return;
            case 24:
                g(obj, obj2);
                return;
            case 25:
                ((i4b) obj3).E0((ArrayList) obj, (lec) obj2);
                return;
            case 26:
                h(obj, obj2);
                return;
            case 27:
                i(obj, obj2);
                return;
            case 28:
                j(obj, obj2);
                return;
            default:
                f4b f4bVar = (f4b) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                lec lecVar12 = (lec) obj2;
                boolean z9 = f4bVar.e;
                int i31 = f4bVar.d;
                long j2 = f4bVar.f;
                int i32 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                int i33 = f4bVar.c;
                if (i32 != 0) {
                    wt0 g = wt0.g(i33);
                    ArrayList arrayList20 = g.k(j2).a[i31];
                    int size8 = arrayList20.size();
                    int i34 = 0;
                    while (i34 < size8) {
                        Object obj11 = arrayList20.get(i34);
                        i34++;
                        int i35 = c4b.b;
                        cdc K3 = cdc.K(c4b.class);
                        K3.H = (TL_stars.StarsTransaction) obj11;
                        K3.r = true;
                        arrayList19.add(K3);
                    }
                    if (!g.k(j2).e[i31]) {
                        arrayList19.add(cdc.q(arrayList19.size(), 7));
                        arrayList19.add(cdc.q(arrayList19.size(), 7));
                        arrayList19.add(cdc.q(arrayList19.size(), 7));
                        return;
                    }
                    return;
                }
                f2b v = f2b.v(i33, z9);
                ArrayList[] arrayListArr = v.q;
                if (z9 && o45.c(i33)) {
                    if (f4bVar.n == null) {
                        f4bVar.n = new k7c();
                    }
                    f4bVar.r = c.D(i33).y();
                    ArrayList arrayList21 = arrayListArr[i31];
                    k7c k7cVar = f4bVar.n;
                    n45 n45Var = o45.b[i33];
                    String y = c.D(i33).y();
                    HashSet hashSet2 = k7cVar.a;
                    HashSet hashSet3 = k7cVar.a;
                    HashMap hashMap = k7cVar.b;
                    hashSet2.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet3.add(y);
                    }
                    hashMap.clear();
                    k7cVar.b(4, new ArrayList(hashSet3));
                    if (n45Var != null && n45Var.g == null && System.currentTimeMillis() - n45Var.e <= 600000 && i31 != 1) {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.id = "earnings:" + n45Var.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = n45Var.c;
                        wallettransaction.date = n45Var.d;
                        wallettransaction.peer = new h7c(y);
                        arrayList19.add(j7c.i(wallettransaction, k7cVar));
                    }
                    HashSet e2 = o45.e(i33);
                    int size9 = arrayList21.size();
                    int i36 = 0;
                    while (i36 < size9) {
                        Object obj12 = arrayList21.get(i36);
                        i36++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj12;
                        String str3 = starsTransaction.id;
                        if (str3 != null && ((e2.contains(str3) || (n45Var != null && starsTransaction.id.equals(n45Var.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder("earnings:");
                            if (n45Var != null) {
                                arrayList = arrayList21;
                                if (starsTransaction.id.equals(n45Var.g)) {
                                    str2 = n45Var.b;
                                    sb.append(str2);
                                    wallettransaction2.id = sb.toString();
                                    if (!starsTransaction.pending && !starsTransaction.failed) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    wallettransaction2.pending = z6;
                                    wallettransaction2.failed = starsTransaction.failed;
                                    hashSet = e2;
                                    i6 = size9;
                                    wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                    wallettransaction2.date = starsTransaction.date;
                                    wallettransaction2.peer = new h7c(y);
                                    arrayList19.add(j7c.i(wallettransaction2, k7cVar));
                                }
                            } else {
                                arrayList = arrayList21;
                            }
                            str2 = starsTransaction.id;
                            sb.append(str2);
                            wallettransaction2.id = sb.toString();
                            if (!starsTransaction.pending) {
                            }
                            z6 = false;
                            wallettransaction2.pending = z6;
                            wallettransaction2.failed = starsTransaction.failed;
                            hashSet = e2;
                            i6 = size9;
                            wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                            wallettransaction2.date = starsTransaction.date;
                            wallettransaction2.peer = new h7c(y);
                            arrayList19.add(j7c.i(wallettransaction2, k7cVar));
                        } else {
                            arrayList = arrayList21;
                            hashSet = e2;
                            i6 = size9;
                            int i37 = c4b.b;
                            cdc K4 = cdc.K(c4b.class);
                            K4.H = starsTransaction;
                            K4.r = false;
                            arrayList19.add(K4);
                        }
                        arrayList21 = arrayList;
                        e2 = hashSet;
                        size9 = i6;
                    }
                } else {
                    ArrayList arrayList22 = arrayListArr[i31];
                    int size10 = arrayList22.size();
                    int i38 = 0;
                    while (i38 < size10) {
                        Object obj13 = arrayList22.get(i38);
                        i38++;
                        int i39 = c4b.b;
                        cdc K5 = cdc.K(c4b.class);
                        K5.H = (TL_stars.StarsTransaction) obj13;
                        K5.r = false;
                        arrayList19.add(K5);
                    }
                }
                if (!v.u[i31]) {
                    arrayList19.add(cdc.q(arrayList19.size(), 7));
                    arrayList19.add(cdc.q(arrayList19.size(), 7));
                    arrayList19.add(cdc.q(arrayList19.size(), 7));
                    return;
                }
                return;
        }
    }
}
