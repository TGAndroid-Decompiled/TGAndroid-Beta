package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class zo8 implements yjc {
    public final byte a;
    public final Object b;

    public zo8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        d1a d1aVar = (d1a) this.b;
        d1aVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        d1aVar.e = paint;
        Bitmap bitmap = d1aVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        d1aVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        d1aVar.f = new Matrix();
        g35 g35Var = d1aVar.h;
        g35Var.a((Bitmap) obj2);
        sl0.d(g35Var, d1aVar.s);
        ViewGroup viewGroup = d1aVar.E;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        ahc ahcVar = (ahc) obj2;
        ((ArrayList) obj).add(rfc.k(((ai5) this.b).P1));
    }

    private final void d(Object obj, Object obj2) {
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
        u8a u8aVar = (u8a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        t8a t8aVar = u8aVar.X1;
        t8a t8aVar2 = u8aVar.W1;
        TLRPC.User user = u8aVar.P1;
        t8a t8aVar3 = u8aVar.V1;
        if (t8aVar3 != null) {
            ArrayList arrayList2 = t8aVar3.d;
            if (t8aVar2 != null) {
                ArrayList arrayList3 = t8aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(nic.h(u8aVar.a).e()));
                arrayList.add(rfc.F(3, pl.M(64.0f)));
                int i5 = 29;
                if (t8aVar != null && !TextUtils.isEmpty(t8aVar.c.q)) {
                    ArrayList arrayList4 = t8aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(uh3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(uh3.d(tLObject)));
                            rfc x = rfc.x(tLObject);
                            if (uh3.d(tLObject) == uh3.d(u8aVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.M(z7);
                            arrayList.add(x);
                        }
                    }
                    if (t8aVar.f) {
                        arrayList.add(rfc.p(29));
                        arrayList.add(rfc.p(29));
                        arrayList.add(rfc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(rfc.k(u8aVar.U1));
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
                        if (uh3.d((TLObject) obj4) == uh3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(uh3.d(user)))) {
                                if (ne2.V(u8aVar.O1)) {
                                    i4 = 2131752483;
                                } else {
                                    i4 = 2131749245;
                                }
                                arrayList.add(rfc.s(ag6.M0(i4, null)));
                                hashSet.add(Long.valueOf(uh3.d(user)));
                                rfc x2 = rfc.x(user);
                                if (uh3.d(user) == uh3.d(u8aVar.R1)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                x2.M(z6);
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
                    if (!hashSet.contains(Long.valueOf(uh3.d(tLObject2)))) {
                        if (z) {
                            if (ne2.V(u8aVar.O1)) {
                                i3 = 2131752483;
                            } else {
                                i3 = 2131749245;
                            }
                            arrayList.add(rfc.s(ag6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(uh3.d(tLObject2)));
                        rfc x3 = rfc.x(tLObject2);
                        if (uh3.d(tLObject2) == uh3.d(u8aVar.R1)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        x3.M(z5);
                        arrayList.add(x3);
                    }
                    i5 = i9;
                }
                int i10 = i5;
                if (t8aVar3.f) {
                    arrayList.add(rfc.p(i10));
                    arrayList.add(rfc.p(i10));
                    arrayList.add(rfc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(uh3.d(user)))) {
                    if (ne2.V(u8aVar.O1)) {
                        i2 = 2131752246;
                    } else {
                        i2 = 2131749174;
                    }
                    arrayList.add(rfc.s(ag6.M0(i2, null)));
                    hashSet.add(Long.valueOf(uh3.d(user)));
                    rfc x4 = rfc.x(user);
                    if (uh3.d(user) == uh3.d(u8aVar.R1)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    x4.M(z4);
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
                    if (!hashSet.contains(Long.valueOf(uh3.d(tLObject3)))) {
                        if (z2) {
                            if (ne2.V(u8aVar.O1)) {
                                i = 2131752246;
                            } else {
                                i = 2131749174;
                            }
                            arrayList.add(rfc.s(ag6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(uh3.d(tLObject3)));
                        rfc x5 = rfc.x(tLObject3);
                        if (uh3.d(tLObject3) == uh3.d(u8aVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.M(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && t8aVar2.f) {
                    arrayList.add(rfc.p(i10));
                    arrayList.add(rfc.p(i10));
                    arrayList.add(rfc.p(i10));
                }
            }
        }
    }

    private final void e(Object obj, Object obj2) {
        t8a t8aVar = (t8a) this.b;
        ArrayList arrayList = t8aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = t8aVar.a;
        ArrayList arrayList2 = t8aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (t8aVar.r) {
                arrayList2.clear();
                t8aVar.r = false;
            }
            t8aVar.h = true;
            t8aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        kh7.s1(i).k4(channels_channelparticipants.users, false);
        kh7.s1(i).d4(channels_channelparticipants.chats, false);
        if (t8aVar.r) {
            arrayList2.clear();
            t8aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = kh7.s1(i).b2(uh3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            t8aVar.h = true;
        }
        t8aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        z8a z8aVar = (z8a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        f4b f4bVar = z8aVar.P1;
        if (f4bVar == null) {
            return;
        }
        ArrayList arrayList2 = f4bVar.l;
        arrayList.add(rfc.E(pl.M(16.0f)));
        if (f4bVar.i && arrayList2.isEmpty()) {
            rfc q = rfc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            rfc q2 = rfc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            rfc q3 = rfc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            rfc q4 = rfc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            rfc q5 = rfc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            rfc q6 = rfc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            rfc q7 = rfc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            rfc q8 = rfc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            rfc q9 = rfc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(z8aVar.O1))) {
                    int i5 = j15.b;
                    rfc L = rfc.L(j15.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = z8aVar.Q1;
                    int i6 = savedStarGift.msg_id;
                    if (i6 == 0) {
                        j = savedStarGift.saved_id;
                    } else {
                        j = i6;
                    }
                    L.M(hashSet.contains(Long.valueOf(j)));
                    L.v = 1;
                    arrayList.add(L);
                    i3--;
                    if (i3 == 0) {
                        i3 = 3;
                    }
                }
            }
            if (f4bVar.i || !f4bVar.j) {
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
                    rfc q10 = rfc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(rfc.E(pl.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        c9a c9aVar = (c9a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        int i2 = c9aVar.S1;
        fdb fdbVar = c9aVar.Q1;
        if (fdbVar == null) {
            return;
        }
        arrayList.add(rfc.E(pl.M(16.0f)));
        ArrayList arrayList2 = fdbVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            e97 e97Var = (e97) obj3;
            int i6 = bfb.c;
            rfc L = rfc.L(bfb.class);
            L.v = 1;
            L.A = 0;
            L.H = e97Var;
            if (e97Var != null && (storyItem = e97Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            L.C = j;
            L.f = true;
            L.w = i2;
            L.M(c9aVar.R1.containsKey(Integer.valueOf(e97Var.f1())));
            L.v = 1;
            arrayList.add(L);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (fdbVar.k() || !fdbVar.r) {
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
                rfc q = rfc.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(rfc.E(pl.M(68.0f)));
    }

    private final void h(Object obj, Object obj2) {
        kea keaVar = (kea) this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (updates != null) {
            keaVar.getMessagesController().Z3(updates, false);
        }
    }

    private final void i(Object obj, Object obj2) {
        ahc ahcVar = (ahc) obj2;
        ((nia) this.b).b0((ArrayList) obj);
    }

    private final void j(Object obj, Object obj2) {
        xxa xxaVar = (xxa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        LinearLayout linearLayout = xxaVar.P1;
        if (linearLayout != null) {
            arrayList.add(rfc.k(linearLayout));
        }
        LinearLayout linearLayout2 = xxaVar.Q1;
        if (linearLayout2 != null) {
            arrayList.add(rfc.k(linearLayout2));
        }
    }

    private final void k(Object obj, Object obj2) {
        String str;
        mya myaVar = (mya) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        ArrayList arrayList2 = myaVar.U1;
        boolean z = myaVar.l2;
        ef0 ef0Var = myaVar.X1;
        ArrayList arrayList3 = myaVar.S1;
        ArrayList arrayList4 = myaVar.R1;
        ef0 ef0Var2 = myaVar.W1;
        ef0 ef0Var3 = myaVar.V1;
        ArrayList arrayList5 = myaVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(rfc.E(pl.M(315.0f)));
            int i = 0;
            ef0Var3.a = 0;
            ef0Var3.b();
            ef0Var2.a = 0;
            ef0Var2.b();
            ef0Var.a = 0;
            ef0Var.b();
            int i2 = myaVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(rfc.g(pl.U2(ag6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(jya.i(i2, new iya((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(rfc.g(pl.U2(ag6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(jya.i(i2, new iya((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(rfc.g(pl.U2(ag6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(jya.i(i2, new iya((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) ef0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(rfc.g(pl.U2(ag6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(jya.i(i2, new iya((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) ef0Var.b())));
                }
            }
        }
    }

    private final void l(Object obj, Object obj2) {
        ((t6b) this.b).F0((ArrayList) obj, (ahc) obj2);
    }

    private final void m(Object obj, Object obj2) {
        int i;
        String e;
        d6b d6bVar = (d6b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        arrayList.add(rfc.k(d6bVar.O1));
        arrayList.add(rfc.v(ag6.M0(2131743808, null)));
        ArrayList r = o4b.v(d6bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!d6bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = e6b.b;
                    rfc L = rfc.L(e6b.class);
                    L.d = i4;
                    L.A = i3;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = ag6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = bj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    L.n = e;
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i3 = i5;
                }
            }
            boolean z = d6bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747519;
                } else {
                    i = 2131747510;
                }
                String M0 = ag6.M0(i, null);
                int i7 = a6b.b;
                rfc L2 = rfc.L(a6b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = !d6bVar.T1;
                L2.r = true;
                arrayList.add(L2);
            }
        } else {
            arrayList.add(rfc.p(31));
            arrayList.add(rfc.p(31));
            arrayList.add(rfc.p(31));
        }
        arrayList.add(rfc.k(d6bVar.P1));
    }

    private final void n(Object obj, Object obj2) {
        h6b h6bVar = (h6b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        long j = h6bVar.O1;
        bs0 bs0Var = h6bVar.P1;
        arrayList.add(rfc.m(bs0Var));
        boolean z = h6bVar.U1;
        if (z) {
            cq1.p(2131743808, null, arrayList);
        }
        ArrayList w = o4b.v(h6bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !h6bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(e6b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747510;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(rfc.k(bs0Var));
                    arrayList.add(rfc.v(ag6.M0(2131743808, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(e6b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(e6b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = h6bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747519;
                            }
                            String M0 = ag6.M0(i5, null);
                            int i9 = a6b.b;
                            rfc L = rfc.L(a6b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = !h6bVar.W1;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        h6bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = h6bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747519;
                        }
                        String M02 = ag6.M0(i5, null);
                        int i10 = a6b.b;
                        rfc L2 = rfc.L(a6b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = !h6bVar.W1;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(e6b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(rfc.p(31));
                arrayList.add(rfc.p(31));
                arrayList.add(rfc.p(31));
            }
        }
        arrayList.add(rfc.k(h6bVar.Q1));
    }

    @Override
    public final void a(java.lang.Object r29, java.lang.Object r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo8.a(java.lang.Object, java.lang.Object):void");
    }
}
