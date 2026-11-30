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
public final class wl8 implements ggc {
    public final byte a;
    public final Object b;

    public wl8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl8.b(java.lang.Object, java.lang.Object):void");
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
        u5a u5aVar = (u5a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        t5a t5aVar = u5aVar.b2;
        t5a t5aVar2 = u5aVar.a2;
        TLRPC.User user = u5aVar.T1;
        t5a t5aVar3 = u5aVar.Z1;
        if (t5aVar3 != null) {
            ArrayList arrayList2 = t5aVar3.d;
            if (t5aVar2 != null) {
                ArrayList arrayList3 = t5aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(wec.h(u5aVar.a).e()));
                arrayList.add(acc.E(3, hl.M(64.0f)));
                int i5 = 29;
                if (t5aVar != null && !TextUtils.isEmpty(t5aVar.c.q)) {
                    ArrayList arrayList4 = t5aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(ig3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(ig3.d(tLObject)));
                            acc w = acc.w(tLObject);
                            if (ig3.d(tLObject) == ig3.d(u5aVar.V1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            w.L(z7);
                            arrayList.add(w);
                        }
                    }
                    if (t5aVar.f) {
                        arrayList.add(acc.p(29));
                        arrayList.add(acc.p(29));
                        arrayList.add(acc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(acc.k(u5aVar.Y1));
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
                        if (ig3.d((TLObject) obj4) == ig3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(ig3.d(user)))) {
                                if (gd2.V(u5aVar.S1)) {
                                    i4 = 2131752483;
                                } else {
                                    i4 = 2131749245;
                                }
                                arrayList.add(acc.r(xd6.M0(i4, null)));
                                hashSet.add(Long.valueOf(ig3.d(user)));
                                acc w2 = acc.w(user);
                                if (ig3.d(user) == ig3.d(u5aVar.V1)) {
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
                    if (!hashSet.contains(Long.valueOf(ig3.d(tLObject2)))) {
                        if (z) {
                            if (gd2.V(u5aVar.S1)) {
                                i3 = 2131752483;
                            } else {
                                i3 = 2131749245;
                            }
                            arrayList.add(acc.r(xd6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(ig3.d(tLObject2)));
                        acc w3 = acc.w(tLObject2);
                        if (ig3.d(tLObject2) == ig3.d(u5aVar.V1)) {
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
                if (t5aVar3.f) {
                    arrayList.add(acc.p(i10));
                    arrayList.add(acc.p(i10));
                    arrayList.add(acc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(ig3.d(user)))) {
                    if (gd2.V(u5aVar.S1)) {
                        i2 = 2131752246;
                    } else {
                        i2 = 2131749174;
                    }
                    arrayList.add(acc.r(xd6.M0(i2, null)));
                    hashSet.add(Long.valueOf(ig3.d(user)));
                    acc w4 = acc.w(user);
                    if (ig3.d(user) == ig3.d(u5aVar.V1)) {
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
                    if (!hashSet.contains(Long.valueOf(ig3.d(tLObject3)))) {
                        if (z2) {
                            if (gd2.V(u5aVar.S1)) {
                                i = 2131752246;
                            } else {
                                i = 2131749174;
                            }
                            arrayList.add(acc.r(xd6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(ig3.d(tLObject3)));
                        acc w5 = acc.w(tLObject3);
                        if (ig3.d(tLObject3) == ig3.d(u5aVar.V1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        w5.L(z3);
                        arrayList.add(w5);
                    }
                }
                if (!arrayList3.isEmpty() && t5aVar2.f) {
                    arrayList.add(acc.p(i10));
                    arrayList.add(acc.p(i10));
                    arrayList.add(acc.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        t5a t5aVar = (t5a) this.b;
        ArrayList arrayList = t5aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = t5aVar.a;
        ArrayList arrayList2 = t5aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (t5aVar.r) {
                arrayList2.clear();
                t5aVar.r = false;
            }
            t5aVar.h = true;
            t5aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        ef7.s1(i).j4(channels_channelparticipants.users, false);
        ef7.s1(i).c4(channels_channelparticipants.chats, false);
        if (t5aVar.r) {
            arrayList2.clear();
            t5aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = ef7.s1(i).b2(ig3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            t5aVar.h = true;
        }
        t5aVar.f = false;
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
        z5a z5aVar = (z5a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        v0b v0bVar = z5aVar.T1;
        if (v0bVar == null) {
            return;
        }
        ArrayList arrayList2 = v0bVar.l;
        arrayList.add(acc.D(hl.M(16.0f)));
        if (v0bVar.i && arrayList2.isEmpty()) {
            acc q = acc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            acc q2 = acc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            acc q3 = acc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            acc q4 = acc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            acc q5 = acc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            acc q6 = acc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            acc q7 = acc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            acc q8 = acc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            acc q9 = acc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(z5aVar.S1))) {
                    int i5 = jz4.b;
                    acc K = acc.K(jz4.class);
                    K.v = 1;
                    K.A = 0;
                    K.H = savedStarGift;
                    K.r = true;
                    K.f = true;
                    K.s = false;
                    HashSet hashSet = z5aVar.U1;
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
            if (v0bVar.i || !v0bVar.j) {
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
                    acc q10 = acc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(acc.D(hl.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        c6a c6aVar = (c6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        int i2 = c6aVar.W1;
        s9b s9bVar = c6aVar.U1;
        if (s9bVar == null) {
            return;
        }
        arrayList.add(acc.D(hl.M(16.0f)));
        ArrayList arrayList2 = s9bVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            a77 a77Var = (a77) obj3;
            int i6 = obb.c;
            acc K = acc.K(obb.class);
            K.v = 1;
            K.A = 0;
            K.H = a77Var;
            if (a77Var != null && (storyItem = a77Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            K.C = j;
            K.f = true;
            K.w = i2;
            K.L(c6aVar.V1.containsKey(Integer.valueOf(a77Var.e1())));
            K.v = 1;
            arrayList.add(K);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (s9bVar.k() || !s9bVar.r) {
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
                acc q = acc.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(acc.D(hl.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        String str;
        ava avaVar = (ava) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        ArrayList arrayList2 = avaVar.Y1;
        boolean z = avaVar.p2;
        ge0 ge0Var = avaVar.b2;
        ArrayList arrayList3 = avaVar.W1;
        ArrayList arrayList4 = avaVar.V1;
        ge0 ge0Var2 = avaVar.a2;
        ge0 ge0Var3 = avaVar.Z1;
        ArrayList arrayList5 = avaVar.X1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(acc.D(hl.M(315.0f)));
            int i = 0;
            ge0Var3.a = 0;
            ge0Var3.b();
            ge0Var2.a = 0;
            ge0Var2.b();
            ge0Var.a = 0;
            ge0Var.b();
            int i2 = avaVar.e2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(acc.g(hl.T2(xd6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(xua.i(i2, new wua((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(acc.g(hl.T2(xd6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(xua.i(i2, new wua((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(acc.g(hl.T2(xd6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(xua.i(i2, new wua((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) ge0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(acc.g(hl.T2(xd6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(xua.i(i2, new wua((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) ge0Var.b())));
                }
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        int i;
        String e;
        t2b t2bVar = (t2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        arrayList.add(acc.k(t2bVar.S1));
        arrayList.add(acc.u(xd6.M0(2131743859, null)));
        ArrayList r = e1b.v(t2bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!t2bVar.X1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = u2b.b;
                    acc K = acc.K(u2b.class);
                    K.d = i4;
                    K.A = i3;
                    long j = tL_starsGiftOption.stars;
                    K.C = j;
                    K.m = xd6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = di0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    K.n = e;
                    K.H = tL_starsGiftOption;
                    arrayList.add(K);
                    i3 = i5;
                }
            }
            boolean z = t2bVar.X1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747564;
                } else {
                    i = 2131747555;
                }
                String M0 = xd6.M0(i, null);
                int i7 = q2b.b;
                acc K2 = acc.K(q2b.class);
                K2.d = -1;
                K2.m = M0;
                K2.f = !t2bVar.X1;
                K2.r = true;
                arrayList.add(K2);
            }
        } else {
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
        }
        arrayList.add(acc.k(t2bVar.T1));
    }

    private final void i(Object obj, Object obj2) {
        x2b x2bVar = (x2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        long j = x2bVar.S1;
        dr0 dr0Var = x2bVar.T1;
        arrayList.add(acc.m(dr0Var));
        boolean z = x2bVar.Y1;
        if (z) {
            dp1.o(2131743859, null, arrayList);
        }
        ArrayList w = e1b.v(x2bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !x2bVar.a2 && z2) {
                            i2++;
                        } else {
                            arrayList.add(u2b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747555;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(acc.k(dr0Var));
                    arrayList.add(acc.u(xd6.M0(2131743859, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(u2b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(u2b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = x2bVar.a2;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747564;
                            }
                            String M0 = xd6.M0(i5, null);
                            int i9 = q2b.b;
                            acc K = acc.K(q2b.class);
                            K.d = -1;
                            K.m = M0;
                            K.f = !x2bVar.a2;
                            K.r = true;
                            arrayList.add(K);
                        }
                    } else {
                        x2bVar.a2 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = x2bVar.a2;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747564;
                        }
                        String M02 = xd6.M0(i5, null);
                        int i10 = q2b.b;
                        acc K2 = acc.K(q2b.class);
                        K2.d = -1;
                        K2.m = M02;
                        K2.f = !x2bVar.a2;
                        K2.r = true;
                        arrayList.add(K2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(u2b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(acc.p(31));
                arrayList.add(acc.p(31));
                arrayList.add(acc.p(31));
            }
        }
        arrayList.add(acc.k(x2bVar.U1));
    }

    private final void j(Object obj, Object obj2) {
        int i;
        y2b y2bVar = (y2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        dp1.o(2131743859, null, arrayList);
        ArrayList w = e1b.v(y2bVar.a, false).w();
        if (w != null && !w.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < w.size(); i4++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                if (tL_starsTopupOption.extended && !y2bVar.U1) {
                    i2++;
                } else {
                    arrayList.add(u2b.i(i4, i3, tL_starsTopupOption));
                    i3++;
                }
            }
            boolean z = y2bVar.U1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747564;
                } else {
                    i = 2131747555;
                }
                String M0 = xd6.M0(i, null);
                int i5 = q2b.b;
                acc K = acc.K(q2b.class);
                K.d = -1;
                K.m = M0;
                K.f = !y2bVar.U1;
                K.r = true;
                arrayList.add(K);
            }
        } else {
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
        }
        arrayList.add(acc.k(y2bVar.S1));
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
                tm8 tm8Var = (tm8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                jdc jdcVar = (jdc) obj2;
                String M0 = xd6.M0(2131754261, null);
                acc accVar = new acc(2);
                accVar.m = M0;
                accVar.k = 2131623947;
                arrayList2.add(accVar);
                acc i7 = acc.i(1, xd6.M0(2131754262, null));
                i7.L(tm8Var.n);
                arrayList2.add(i7);
                arrayList2.add(acc.B(2, null));
                if (tm8Var.n) {
                    dp1.o(2131746596, null, arrayList2);
                    int[] a = wqa.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) tm8Var.getMessagesController().l4.Q1.f());
                    vd8 vd8Var = new vd8((byte) 4);
                    vqa vqaVar = new vqa();
                    vqaVar.c = a;
                    vqaVar.d = (byte) 20;
                    vqaVar.e = vd8Var;
                    tm8Var.b.d((int) Utilities.k(tm8Var.r, 10000L, 0L), vqaVar, new uk7(tm8Var, (byte) 17));
                    arrayList2.add(acc.j(3, tm8Var.b));
                    if (tm8Var.r > 0) {
                        str = tm8Var.Z();
                    } else {
                        str = null;
                    }
                    arrayList2.add(acc.B(4, str));
                    TLRPC.Chat M02 = tm8Var.getMessagesController().M0(Long.valueOf(tm8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(gd2.K(M02, false))) {
                        tm8Var.c.setLink(tm8Var.getMessagesController().N2 + "/" + gd2.K(M02, false) + "?direct");
                        arrayList2.add(acc.u(xd6.M0(2131752351, null)));
                        arrayList2.add(acc.j(5, tm8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                xm8 xm8Var = (xm8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                jdc jdcVar2 = (jdc) obj2;
                ArrayList arrayList4 = xm8Var.e;
                ArrayList arrayList5 = xm8Var.n;
                if (xm8Var.d == null) {
                    arrayList3.add(acc.q(-1, 7));
                    arrayList3.add(acc.q(-2, 7));
                    arrayList3.add(acc.q(-3, 7));
                    xm8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(xm8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(acc.r(xd6.M0(2131745442, null)));
                    }
                    int size = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj4 = arrayList4.get(i8);
                        i8++;
                        acc accVar2 = new acc(33);
                        accVar2.H = (a77) obj4;
                        arrayList3.add(accVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(acc.r(xd6.M0(2131745443, null)));
                    }
                    int size2 = arrayList5.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj5 = arrayList5.get(i9);
                        i9++;
                        acc accVar3 = new acc(33);
                        accVar3.H = (a77) obj5;
                        arrayList3.add(accVar3);
                    }
                }
                if (xm8Var.w || ((xm8Var.N && !xm8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !xm8Var.s))) {
                    arrayList3.add(acc.q(xm8Var.M * 3, 7));
                    arrayList3.add(acc.q((xm8Var.M * 3) + 1, 7));
                    arrayList3.add(acc.q((xm8Var.M * 3) + 2, 7));
                }
                xm8Var.R = arrayList3.isEmpty();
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
                f15 f15Var = profileActivity.Q6;
                f15Var.a((Bitmap) obj2);
                uk0.c(f15Var, profileActivity.fragmentView);
                profileActivity.R6.d();
                return;
            case 5:
                px8 px8Var = (px8) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                jdc jdcVar3 = (jdc) obj2;
                trb trbVar = px8Var.c;
                wja wjaVar = px8Var.a;
                v0b v0bVar = px8Var.e;
                if (v0bVar != null) {
                    if ((!v0bVar.e || v0bVar.g != 783) && v0bVar.l.size() <= 0) {
                        v0b v0bVar2 = px8Var.e;
                        if (v0bVar2.j && !v0bVar2.i) {
                            return;
                        }
                    }
                    v0b v0bVar3 = px8Var.e;
                    if (v0bVar3 != null && (i3 = v0bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    v0b v0bVar4 = px8Var.e;
                    if (v0bVar4 != null) {
                        ArrayList arrayList7 = v0bVar4.l;
                        int size3 = arrayList7.size();
                        int i10 = 0;
                        while (true) {
                            int i11 = 3;
                            while (i10 < size3) {
                                Object obj6 = arrayList7.get(i10);
                                i10++;
                                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                                boolean z7 = px8Var.d;
                                int i12 = jz4.b;
                                acc K = acc.K(jz4.class);
                                K.v = 1;
                                K.A = 0;
                                K.H = savedStarGift;
                                K.r = true;
                                K.f = false;
                                K.s = z7;
                                if (px8Var.h && (px8Var.e != wjaVar.d || savedStarGift.pinned_to_top)) {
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
                            v0b v0bVar5 = px8Var.e;
                            if (v0bVar5.i || !v0bVar5.j) {
                                int i13 = 0;
                                while (true) {
                                    if (i11 <= 0) {
                                        i2 = 3;
                                    } else {
                                        i2 = i11;
                                    }
                                    if (i13 < i2) {
                                        i13++;
                                        acc q = acc.q(i13, 34);
                                        q.v = 1;
                                        arrayList6.add(q);
                                    }
                                }
                            }
                        }
                    }
                    if (wjaVar.d == px8Var.e) {
                        arrayList6.add(acc.D(hl.M(20.0f)));
                        if (wjaVar.c == wec.h(px8Var.b).e()) {
                            int i14 = xrb.z6;
                            int v0 = xrb.v0(i14, trbVar);
                            String M03 = xd6.M0(2131746390, null);
                            int M = hl.M(24.0f);
                            int i15 = qx8.b;
                            acc K2 = acc.K(qx8.class);
                            K2.m = M03;
                            K2.A = 17;
                            K2.C = v0;
                            K2.B = 14.0f;
                            K2.i = M;
                            K2.k = 0;
                            K2.r = false;
                            K2.H = trbVar;
                            K2.I = Integer.valueOf(i14);
                            arrayList6.add(K2);
                        }
                        arrayList6.add(acc.D(hl.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(acc.D(hl.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (px8Var.I) {
                            f = 42.0f;
                        } else {
                            f = 12.0f;
                        }
                        arrayList6.add(0, acc.D(hl.M(f)));
                    }
                    if (px8Var.f.getSpanCount() != max) {
                        hl.d3(new ax8(px8Var, max, (byte) 1));
                    }
                    wjaVar.p();
                    wjaVar.post(new uw8(wjaVar, (byte) 3));
                    return;
                }
                return;
            case 6:
                hz8 hz8Var = (hz8) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!hz8Var.T && !hz8Var.S) {
                    hz8Var.H = bitmap2;
                    hz8Var.n.invalidate();
                    hz8Var.d();
                    hz8Var.F.a(bitmap3);
                    hz8Var.h.post(new dz8(hz8Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 7:
                e29 e29Var = (e29) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = e29Var.e;
                e29Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    e29Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        e29Var.b.serializeToStream(serializedData);
                        ef7.s1(e29Var.a).Y3.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                }
                if (shareThemeBackdrops != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                e29Var.d = z2;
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
                df9 df9Var = (df9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                jdc jdcVar4 = (jdc) obj2;
                odc odcVar = df9Var.f;
                ef9 ef9Var = df9Var.w;
                ArrayList arrayList11 = ef9Var.r1;
                jo0 jo0Var = df9Var.h;
                if (jo0Var.getMeasuredHeight() <= 0) {
                    jo0Var.measure(View.MeasureSpec.makeMeasureSpec(hl.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(120.0f), Integer.MIN_VALUE));
                }
                acc D = acc.D(jo0Var.getMeasuredHeight());
                D.d = -1;
                D.t = true;
                arrayList10.add(D);
                int measuredHeight = (int) ((jo0Var.getMeasuredHeight() / hl.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = df9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || df9Var.c != null || df9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || df9Var.c != null) {
                        Context context = df9Var.getContext();
                        int i17 = xrb.L6;
                        int i18 = ef9.v1;
                        oh5 oh5Var = new oh5(context, i17, 21, 0, 0, false, false, ef9Var.J0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = df9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            oh5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = df9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                oh5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        vsb.h(xrb.h5, ef9Var.J0, oh5Var);
                        acc k = acc.k(oh5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (df9Var.b != null) {
                        for (int i19 = 0; i19 < df9Var.b.options.size(); i19++) {
                            acc accVar4 = new acc(30);
                            accVar4.m = df9Var.b.options.get(i19).text;
                            accVar4.k = 2131232067;
                            accVar4.d = i19;
                            arrayList10.add(accVar4);
                            measuredHeight += 50;
                        }
                    } else if (df9Var.c != null) {
                        for (int i20 = 0; i20 < df9Var.c.options.size(); i20++) {
                            acc accVar5 = new acc(30);
                            accVar5.m = df9Var.c.options.get(i20).text;
                            accVar5.k = 2131232067;
                            accVar5.d = i20;
                            arrayList10.add(accVar5);
                            measuredHeight += 50;
                        }
                    } else if (df9Var.d != null) {
                        if (df9Var.n == null) {
                            Context context2 = df9Var.getContext();
                            int i21 = ef9.v1;
                            cf9 cf9Var = new cf9(df9Var, context2, ef9Var.J0);
                            df9Var.n = cf9Var;
                            cf9Var.setShowLimitWhenNear(100);
                        }
                        mu3 mu3Var = df9Var.n.d;
                        if (df9Var.d.optional) {
                            i4 = 2131745955;
                        } else {
                            i4 = 2131745961;
                        }
                        mu3Var.setHint(xd6.M0(i4, null));
                        acc k2 = acc.k(df9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = ef9Var.t1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745957;
                            } else {
                                i5 = 2131745960;
                            }
                            arrayList10.add(acc.C(xd6.M0(i5, null)));
                        } else if (ig3.D(j)) {
                            arrayList10.add(acc.C(xd6.M0(2131745956, null)));
                        } else if (gd2.V(ef7.s1(ef9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(acc.C(xd6.M0(2131745959, null)));
                        } else {
                            arrayList10.add(acc.C(xd6.M0(2131745958, null)));
                        }
                        if (df9Var.r == null) {
                            d51 d51Var = new d51(ef9Var.J0, df9Var.getContext(), true);
                            df9Var.s = d51Var;
                            d51Var.i(xd6.M0(2131745954, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(df9Var.getContext());
                            df9Var.r = frameLayout;
                            vsb.h(xrb.h5, ef9Var.J0, frameLayout);
                            df9Var.r.addView(df9Var.s, rwe.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(df9Var.getContext());
                            vsb.h(xrb.d7, ef9Var.J0, view);
                            df9Var.r.addView(view, rwe.a(-1.0f, 1.0f / hl.p, 48));
                        }
                        d51 d51Var2 = df9Var.s;
                        if (!df9Var.d.optional && TextUtils.isEmpty(df9Var.n.getText())) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        d51Var2.setEnabled(z3);
                        df9Var.s.setOnClickListener(new cr8(df9Var, (byte) 6));
                        acc k3 = acc.k(df9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((acc) b00.g(1, arrayList10)).j = true;
                    if (ef9Var.o1 && df9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(df9Var.getContext());
                        Drawable mutate = df9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        vsb.x(frameLayout2, mutate, xrb.b7, ef9Var.J0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        vsb.x(frameLayout2, colorDrawable, xrb.a7, ef9Var.J0, PorterDuff.Mode.SRC_IN);
                        jn2 jn2Var = new jn2(colorDrawable, mutate, 0, 0);
                        jn2Var.x = true;
                        frameLayout2.setBackground(jn2Var);
                        v86 v86Var = new v86(df9Var.getContext(), null);
                        v86Var.setTextSize(1, 14.0f);
                        v86Var.setText(hl.I2(xd6.M0(2131745952, null), ef9Var.J0, null));
                        vsb.X(v86Var, xrb.A6, ef9Var.J0);
                        v86Var.setGravity(17);
                        frameLayout2.addView(v86Var, rwe.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        acc k4 = acc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (odcVar != null) {
                    int i22 = ef9.v1;
                    if (ef9Var.b.getMeasuredHeight() - hl.m < hl.M(measuredHeight)) {
                        odcVar.f3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    odcVar.f3.j1(true);
                    return;
                }
                return;
            case 9:
                eh9 eh9Var = (eh9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                jdc jdcVar5 = (jdc) obj2;
                vg9 vg9Var = eh9Var.e;
                ArrayList arrayList13 = vg9Var.e;
                int size5 = arrayList13.size();
                int i23 = 0;
                while (i23 < size5) {
                    Object obj8 = arrayList13.get(i23);
                    i23++;
                    arrayList12.add(jz4.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (vg9Var.z || !vg9Var.A) {
                    acc q2 = acc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    acc q3 = acc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    acc q4 = acc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (vg9Var.e.isEmpty()) {
                        acc q5 = acc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        acc q6 = acc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        acc q7 = acc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        acc q8 = acc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        acc q9 = acc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        acc q10 = acc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        acc q11 = acc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        acc q12 = acc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        acc q13 = acc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        acc q14 = acc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        acc q15 = acc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        acc q16 = acc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !vg9Var.z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                eh9Var.s0(z4);
                return;
            case 10:
                dh9 dh9Var = (dh9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                jdc jdcVar6 = (jdc) obj2;
                ch9 ch9Var = dh9Var.T1;
                if (ch9Var != null) {
                    v0b v0bVar6 = ch9Var.b;
                    vg9 vg9Var2 = ch9Var.c;
                    if (v0bVar6 != null && vg9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(dh9Var.a).getCurrentTime();
                        arrayList14.add(acc.t(-1, xd6.M0(2131749708, null)));
                        ArrayList arrayList15 = v0bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z8 = true;
                        int i24 = 0;
                        int i25 = 0;
                        while (i25 < size6) {
                            Object obj9 = arrayList15.get(i25);
                            i25++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            char c2 = c;
                            if (dh9Var.b2.contains(Long.valueOf(savedStarGift2.gift.id)) || lw7.n(savedStarGift2.gift)) {
                                c = c2;
                            } else {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                acc i26 = jz4.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i26.g = z5;
                                arrayList14.add(i26);
                                i24++;
                                c = c2;
                                z8 = false;
                            }
                        }
                        if (!v0bVar6.i && v0bVar6.j) {
                            if (z8) {
                                arrayList14.add(acc.g(xd6.M0(2131749707, null)));
                            }
                        } else {
                            int i27 = i24 % 3;
                            int i28 = 6 - i27;
                            for (int i29 = 0; i29 < i28; i29++) {
                                acc q17 = acc.q((i29 - i27) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (vg9Var2.f > 0 || dh9Var.e2) {
                            dh9Var.e2 = true;
                            String M04 = xd6.M0(2131749710, null);
                            acc accVar6 = new acc(42);
                            accVar6.d = -2;
                            accVar6.p = M04;
                            arrayList14.add(accVar6);
                            HorizontalScrollView horizontalScrollView = dh9Var.U1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(acc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = vg9Var2.e;
                            int size7 = arrayList16.size();
                            int i30 = 0;
                            while (i30 < size7) {
                                Object obj10 = arrayList16.get(i30);
                                i30++;
                                arrayList14.add(jz4.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (vg9Var2.z || !vg9Var2.A) {
                                acc q18 = acc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                acc q19 = acc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                acc q20 = acc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                acc q21 = acc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                acc q22 = acc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                acc q23 = acc.q(15, 35);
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
                jdc jdcVar7 = (jdc) obj2;
                ((ArrayList) obj).add(acc.k(((zf5) obj3).T1));
                return;
            case 12:
                mi9 mi9Var = (mi9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                jdc jdcVar8 = (jdc) obj2;
                arrayList17.add(acc.j(1, mi9Var.V1));
                arrayList17.add(acc.j(3, mi9Var.Y1));
                if (mi9Var.d2 != null) {
                    arrayList17.add(acc.j(2, mi9Var.W1));
                    return;
                }
                return;
            case 13:
                em9.N3((em9[]) obj3, (ArrayList) obj, (jdc) obj2);
                return;
            case 14:
                b(obj, obj2);
                return;
            case 15:
                dy9 dy9Var = (dy9) obj3;
                dy9Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                dy9Var.e = paint;
                Bitmap bitmap4 = dy9Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                dy9Var.d = bitmapShader;
                paint.setShader(bitmapShader);
                dy9Var.f = new Matrix();
                f15 f15Var2 = dy9Var.h;
                f15Var2.a((Bitmap) obj2);
                uk0.c(f15Var2, dy9Var.s);
                ViewGroup viewGroup = dy9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 16:
                jdc jdcVar9 = (jdc) obj2;
                ((ArrayList) obj).add(acc.k(((zf5) obj3).T1));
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
                kba kbaVar = (kba) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    kbaVar.getMessagesController().Y3(updates, false);
                    return;
                }
                return;
            case 22:
                jdc jdcVar10 = (jdc) obj2;
                ((mfa) obj3).a0((ArrayList) obj);
                return;
            case 23:
                mua muaVar = (mua) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                jdc jdcVar11 = (jdc) obj2;
                LinearLayout linearLayout = muaVar.T1;
                if (linearLayout != null) {
                    arrayList18.add(acc.k(linearLayout));
                }
                LinearLayout linearLayout2 = muaVar.U1;
                if (linearLayout2 != null) {
                    arrayList18.add(acc.k(linearLayout2));
                    return;
                }
                return;
            case 24:
                g(obj, obj2);
                return;
            case 25:
                ((h3b) obj3).E0((ArrayList) obj, (jdc) obj2);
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
                e3b e3bVar = (e3b) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                jdc jdcVar12 = (jdc) obj2;
                boolean z9 = e3bVar.e;
                int i31 = e3bVar.d;
                long j2 = e3bVar.f;
                int i32 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                int i33 = e3bVar.c;
                if (i32 != 0) {
                    kt0 g = kt0.g(i33);
                    ArrayList arrayList20 = g.k(j2).a[i31];
                    int size8 = arrayList20.size();
                    int i34 = 0;
                    while (i34 < size8) {
                        Object obj11 = arrayList20.get(i34);
                        i34++;
                        int i35 = b3b.b;
                        acc K3 = acc.K(b3b.class);
                        K3.H = (TL_stars.StarsTransaction) obj11;
                        K3.r = true;
                        arrayList19.add(K3);
                    }
                    if (!g.k(j2).e[i31]) {
                        arrayList19.add(acc.q(arrayList19.size(), 7));
                        arrayList19.add(acc.q(arrayList19.size(), 7));
                        arrayList19.add(acc.q(arrayList19.size(), 7));
                        return;
                    }
                    return;
                }
                e1b v = e1b.v(i33, z9);
                ArrayList[] arrayListArr = v.q;
                if (z9 && r35.c(i33)) {
                    if (e3bVar.n == null) {
                        e3bVar.n = new i6c();
                    }
                    e3bVar.r = c.D(i33).y();
                    ArrayList arrayList21 = arrayListArr[i31];
                    i6c i6cVar = e3bVar.n;
                    q35 q35Var = r35.b[i33];
                    String y = c.D(i33).y();
                    HashSet hashSet2 = i6cVar.a;
                    HashSet hashSet3 = i6cVar.a;
                    HashMap hashMap = i6cVar.b;
                    hashSet2.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet3.add(y);
                    }
                    hashMap.clear();
                    i6cVar.b(4, new ArrayList(hashSet3));
                    if (q35Var != null && q35Var.g == null && System.currentTimeMillis() - q35Var.e <= 600000 && i31 != 1) {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.id = "earnings:" + q35Var.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = q35Var.c;
                        wallettransaction.date = q35Var.d;
                        wallettransaction.peer = new f6c(y);
                        arrayList19.add(h6c.i(wallettransaction, i6cVar));
                    }
                    HashSet e2 = r35.e(i33);
                    int size9 = arrayList21.size();
                    int i36 = 0;
                    while (i36 < size9) {
                        Object obj12 = arrayList21.get(i36);
                        i36++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj12;
                        String str3 = starsTransaction.id;
                        if (str3 != null && ((e2.contains(str3) || (q35Var != null && starsTransaction.id.equals(q35Var.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder("earnings:");
                            if (q35Var != null) {
                                arrayList = arrayList21;
                                if (starsTransaction.id.equals(q35Var.g)) {
                                    str2 = q35Var.b;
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
                                    wallettransaction2.peer = new f6c(y);
                                    arrayList19.add(h6c.i(wallettransaction2, i6cVar));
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
                            wallettransaction2.peer = new f6c(y);
                            arrayList19.add(h6c.i(wallettransaction2, i6cVar));
                        } else {
                            arrayList = arrayList21;
                            hashSet = e2;
                            i6 = size9;
                            int i37 = b3b.b;
                            acc K4 = acc.K(b3b.class);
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
                        int i39 = b3b.b;
                        acc K5 = acc.K(b3b.class);
                        K5.H = (TL_stars.StarsTransaction) obj13;
                        K5.r = false;
                        arrayList19.add(K5);
                    }
                }
                if (!v.u[i31]) {
                    arrayList19.add(acc.q(arrayList19.size(), 7));
                    arrayList19.add(acc.q(arrayList19.size(), 7));
                    arrayList19.add(acc.q(arrayList19.size(), 7));
                    return;
                }
                return;
        }
    }
}
