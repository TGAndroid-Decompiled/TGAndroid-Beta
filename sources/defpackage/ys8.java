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
public final class ys8 implements vpc {
    public final byte a;
    public final Object b;

    public ys8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        g5a g5aVar = (g5a) this.b;
        g5aVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        g5aVar.e = paint;
        Bitmap bitmap = g5aVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        g5aVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        g5aVar.f = new Matrix();
        t55 t55Var = g5aVar.h;
        t55Var.b((Bitmap) obj2);
        dm0.d(t55Var, g5aVar.s);
        ViewGroup viewGroup = g5aVar.E;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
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
        yca ycaVar = (yca) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        xca xcaVar = ycaVar.X1;
        xca xcaVar2 = ycaVar.W1;
        TLRPC.User user = ycaVar.P1;
        xca xcaVar3 = ycaVar.V1;
        if (xcaVar3 != null) {
            ArrayList arrayList2 = xcaVar3.d;
            if (xcaVar2 != null) {
                ArrayList arrayList3 = xcaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(znc.h(ycaVar.a).e()));
                arrayList.add(ykc.G(3, bm.M(64.0f)));
                int i5 = 29;
                if (xcaVar != null && !TextUtils.isEmpty(xcaVar.c.q)) {
                    ArrayList arrayList4 = xcaVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(qi3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(qi3.d(tLObject)));
                            ykc x = ykc.x(tLObject);
                            if (qi3.d(tLObject) == qi3.d(ycaVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (xcaVar.f) {
                        arrayList.add(ykc.p(29));
                        arrayList.add(ykc.p(29));
                        arrayList.add(ykc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(ykc.k(ycaVar.U1));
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
                        if (qi3.d((TLObject) obj4) == qi3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(qi3.d(user)))) {
                                if (bf2.V(ycaVar.O1)) {
                                    i4 = 2131752485;
                                } else {
                                    i4 = 2131749171;
                                }
                                arrayList.add(ykc.s(wi6.M0(i4, null)));
                                hashSet.add(Long.valueOf(qi3.d(user)));
                                ykc x2 = ykc.x(user);
                                if (qi3.d(user) == qi3.d(ycaVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(qi3.d(tLObject2)))) {
                        if (z) {
                            if (bf2.V(ycaVar.O1)) {
                                i3 = 2131752485;
                            } else {
                                i3 = 2131749171;
                            }
                            arrayList.add(ykc.s(wi6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(qi3.d(tLObject2)));
                        ykc x3 = ykc.x(tLObject2);
                        if (qi3.d(tLObject2) == qi3.d(ycaVar.R1)) {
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
                if (xcaVar3.f) {
                    arrayList.add(ykc.p(i10));
                    arrayList.add(ykc.p(i10));
                    arrayList.add(ykc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(qi3.d(user)))) {
                    if (bf2.V(ycaVar.O1)) {
                        i2 = 2131752245;
                    } else {
                        i2 = 2131749100;
                    }
                    arrayList.add(ykc.s(wi6.M0(i2, null)));
                    hashSet.add(Long.valueOf(qi3.d(user)));
                    ykc x4 = ykc.x(user);
                    if (qi3.d(user) == qi3.d(ycaVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(qi3.d(tLObject3)))) {
                        if (z2) {
                            if (bf2.V(ycaVar.O1)) {
                                i = 2131752245;
                            } else {
                                i = 2131749100;
                            }
                            arrayList.add(ykc.s(wi6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(qi3.d(tLObject3)));
                        ykc x5 = ykc.x(tLObject3);
                        if (qi3.d(tLObject3) == qi3.d(ycaVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && xcaVar2.f) {
                    arrayList.add(ykc.p(i10));
                    arrayList.add(ykc.p(i10));
                    arrayList.add(ykc.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        xca xcaVar = (xca) this.b;
        ArrayList arrayList = xcaVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = xcaVar.a;
        ArrayList arrayList2 = xcaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (xcaVar.r) {
                arrayList2.clear();
                xcaVar.r = false;
            }
            xcaVar.h = true;
            xcaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        pk7.u1(i).m4(channels_channelparticipants.users, false);
        pk7.u1(i).f4(channels_channelparticipants.chats, false);
        if (xcaVar.r) {
            arrayList2.clear();
            xcaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject d2 = pk7.u1(i).d2(qi3.n(channelParticipant.peer));
            if (d2 != null) {
                arrayList2.add(d2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            xcaVar.h = true;
        }
        xcaVar.f = false;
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
        dda ddaVar = (dda) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        r8b r8bVar = ddaVar.P1;
        if (r8bVar == null) {
            return;
        }
        ArrayList arrayList2 = r8bVar.l;
        arrayList.add(ykc.F(bm.M(16.0f)));
        if (r8bVar.i && arrayList2.isEmpty()) {
            ykc q = ykc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            ykc q2 = ykc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            ykc q3 = ykc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            ykc q4 = ykc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            ykc q5 = ykc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            ykc q6 = ykc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            ykc q7 = ykc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            ykc q8 = ykc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            ykc q9 = ykc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(ddaVar.O1))) {
                    ykc j2 = t35.j(savedStarGift, true, false);
                    HashSet hashSet = ddaVar.Q1;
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
            if (r8bVar.i || !r8bVar.j) {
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
                    ykc q10 = ykc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(ykc.F(bm.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        gda gdaVar = (gda) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        int i2 = gdaVar.S1;
        rhb rhbVar = gdaVar.Q1;
        if (rhbVar == null) {
            return;
        }
        arrayList.add(ykc.F(bm.M(16.0f)));
        ArrayList arrayList2 = rhbVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            fc7 fc7Var = (fc7) obj3;
            int i6 = xjb.c;
            ykc M = ykc.M(xjb.class);
            M.v = 1;
            M.A = 0;
            M.H = fc7Var;
            if (fc7Var != null && (storyItem = fc7Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            M.C = j;
            M.f = true;
            M.w = i2;
            M.N(gdaVar.R1.containsKey(Integer.valueOf(fc7Var.i1())));
            M.v = 1;
            arrayList.add(M);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (rhbVar.k() || !rhbVar.r) {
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
                ykc q = ykc.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(ykc.F(bm.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        jmc jmcVar = (jmc) obj2;
        ((bna) this.b).b0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        g2b g2bVar = (g2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        LinearLayout linearLayout = g2bVar.P1;
        if (linearLayout != null) {
            arrayList.add(ykc.k(linearLayout));
        }
        LinearLayout linearLayout2 = g2bVar.Q1;
        if (linearLayout2 != null) {
            arrayList.add(ykc.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        String str;
        u2b u2bVar = (u2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        ArrayList arrayList2 = u2bVar.U1;
        boolean z = u2bVar.l2;
        pf0 pf0Var = u2bVar.X1;
        ArrayList arrayList3 = u2bVar.S1;
        ArrayList arrayList4 = u2bVar.R1;
        pf0 pf0Var2 = u2bVar.W1;
        pf0 pf0Var3 = u2bVar.V1;
        ArrayList arrayList5 = u2bVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(ykc.F(bm.M(315.0f)));
            int i = 0;
            pf0Var3.a = 0;
            pf0Var3.b();
            pf0Var2.a = 0;
            pf0Var2.b();
            pf0Var.a = 0;
            pf0Var.b();
            int i2 = u2bVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(ykc.g(bm.W2(wi6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(r2b.i(i2, new q2b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(ykc.g(bm.W2(wi6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(r2b.i(i2, new q2b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(ykc.g(bm.W2(wi6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(r2b.i(i2, new q2b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) pf0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(ykc.g(bm.W2(wi6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(r2b.i(i2, new q2b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) pf0Var.b())));
                }
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((fbb) this.b).G0((ArrayList) obj, (jmc) obj2);
    }

    private final void k(Object obj, Object obj2) {
        int i;
        String e;
        qab qabVar = (qab) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        arrayList.add(ykc.k(qabVar.O1));
        arrayList.add(ykc.v(wi6.M0(2131743691, null)));
        ArrayList r = a9b.v(qabVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!qabVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = rab.b;
                    ykc M = ykc.M(rab.class);
                    M.d = i4;
                    M.A = i3;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = wi6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = mj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    M.n = e;
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i3 = i5;
                }
            }
            boolean z = qabVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747438;
                } else {
                    i = 2131747429;
                }
                String M0 = wi6.M0(i, null);
                int i7 = nab.b;
                ykc M2 = ykc.M(nab.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !qabVar.T1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(ykc.p(31));
            arrayList.add(ykc.p(31));
            arrayList.add(ykc.p(31));
        }
        arrayList.add(ykc.k(qabVar.P1));
    }

    private final void l(Object obj, Object obj2) {
        uab uabVar = (uab) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        long j = uabVar.O1;
        is0 is0Var = uabVar.P1;
        arrayList.add(ykc.m(is0Var));
        boolean z = uabVar.U1;
        if (z) {
            arrayList.add(ykc.v(wi6.M0(2131743691, null)));
        }
        ArrayList w = a9b.v(uabVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !uabVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(rab.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747429;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(ykc.k(is0Var));
                    arrayList.add(ykc.v(wi6.M0(2131743691, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(rab.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(rab.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = uabVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747438;
                            }
                            String M0 = wi6.M0(i5, null);
                            int i9 = nab.b;
                            ykc M = ykc.M(nab.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !uabVar.W1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        uabVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = uabVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747438;
                        }
                        String M02 = wi6.M0(i5, null);
                        int i10 = nab.b;
                        ykc M2 = ykc.M(nab.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !uabVar.W1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(rab.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(ykc.p(31));
                arrayList.add(ykc.p(31));
                arrayList.add(ykc.p(31));
            }
        }
        arrayList.add(ykc.k(uabVar.Q1));
    }

    @Override
    public final void a(java.lang.Object r30, java.lang.Object r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys8.a(java.lang.Object, java.lang.Object):void");
    }
}
