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
import org.telegram.tgnet.tl.TL_stories;
public final class xq8 implements w7f {
    public final byte a;
    public final Object b;

    public xq8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        q2a q2aVar = (q2a) this.b;
        q2aVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        q2aVar.e = paint;
        Bitmap bitmap = q2aVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        q2aVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        q2aVar.f = new Matrix();
        y65 y65Var = q2aVar.h;
        y65Var.b((Bitmap) obj2);
        vm0.d(y65Var, q2aVar.s);
        ViewGroup viewGroup = q2aVar.H;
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
        daa daaVar = (daa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        o4f o4fVar = (o4f) obj2;
        caa caaVar = daaVar.a2;
        caa caaVar2 = daaVar.Z1;
        qzc qzcVar = daaVar.S1;
        caa caaVar3 = daaVar.Y1;
        if (caaVar3 != null) {
            ArrayList arrayList2 = caaVar3.d;
            if (caaVar2 != null) {
                ArrayList arrayList3 = caaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(b6f.h(daaVar.a).e()));
                arrayList.add(d3f.G(3, nm.M(64.0f)));
                int i5 = 29;
                if (caaVar != null && !TextUtils.isEmpty(caaVar.c.q)) {
                    ArrayList arrayList4 = caaVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(fj3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(fj3.d(tLObject)));
                            d3f x = d3f.x(tLObject);
                            if (fj3.d(tLObject) == fj3.d(daaVar.U1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (caaVar.f) {
                        arrayList.add(d3f.p(29));
                        arrayList.add(d3f.p(29));
                        arrayList.add(d3f.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(d3f.k(daaVar.X1));
                        return;
                    }
                    return;
                }
                if (qzcVar != null) {
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            break;
                        }
                        Object obj4 = arrayList2.get(i7);
                        i7++;
                        if (fj3.d((TLObject) obj4) == fj3.d(qzcVar)) {
                            if (!hashSet.contains(Long.valueOf(fj3.d(qzcVar)))) {
                                if (pe2.V(daaVar.R1)) {
                                    i4 = 2131752453;
                                } else {
                                    i4 = 2131749141;
                                }
                                arrayList.add(d3f.s(ki6.M0(i4, null)));
                                hashSet.add(Long.valueOf(fj3.d(qzcVar)));
                                d3f x2 = d3f.x(qzcVar);
                                if (fj3.d(qzcVar) == fj3.d(daaVar.U1)) {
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
                    if (!hashSet.contains(Long.valueOf(fj3.d(tLObject2)))) {
                        if (z) {
                            if (pe2.V(daaVar.R1)) {
                                i3 = 2131752453;
                            } else {
                                i3 = 2131749141;
                            }
                            arrayList.add(d3f.s(ki6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(fj3.d(tLObject2)));
                        d3f x3 = d3f.x(tLObject2);
                        if (fj3.d(tLObject2) == fj3.d(daaVar.U1)) {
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
                if (caaVar3.f) {
                    arrayList.add(d3f.p(i10));
                    arrayList.add(d3f.p(i10));
                    arrayList.add(d3f.p(i10));
                }
                if (qzcVar != null && !hashSet.contains(Long.valueOf(fj3.d(qzcVar)))) {
                    if (pe2.V(daaVar.R1)) {
                        i2 = 2131752213;
                    } else {
                        i2 = 2131749070;
                    }
                    arrayList.add(d3f.s(ki6.M0(i2, null)));
                    hashSet.add(Long.valueOf(fj3.d(qzcVar)));
                    d3f x4 = d3f.x(qzcVar);
                    if (fj3.d(qzcVar) == fj3.d(daaVar.U1)) {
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
                    if (!hashSet.contains(Long.valueOf(fj3.d(tLObject3)))) {
                        if (z2) {
                            if (pe2.V(daaVar.R1)) {
                                i = 2131752213;
                            } else {
                                i = 2131749070;
                            }
                            arrayList.add(d3f.s(ki6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(fj3.d(tLObject3)));
                        d3f x5 = d3f.x(tLObject3);
                        if (fj3.d(tLObject3) == fj3.d(daaVar.U1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && caaVar2.f) {
                    arrayList.add(d3f.p(i10));
                    arrayList.add(d3f.p(i10));
                    arrayList.add(d3f.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        caa caaVar = (caa) this.b;
        ArrayList arrayList = caaVar.e;
        l6d l6dVar = (l6d) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = caaVar.a;
        ArrayList arrayList2 = caaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (caaVar.r) {
                arrayList2.clear();
                caaVar.r = false;
            }
            caaVar.h = true;
            caaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        gj7.w1(i).q4(l6dVar.users, false);
        gj7.w1(i).j4(l6dVar.chats, false);
        if (caaVar.r) {
            arrayList2.clear();
            caaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = l6dVar.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = gj7.w1(i).f2(fj3.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (l6dVar.participants.size() < 30) {
            caaVar.h = true;
        }
        caaVar.f = false;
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
        iaa iaaVar = (iaa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        o4f o4fVar = (o4f) obj2;
        f5b f5bVar = iaaVar.S1;
        if (f5bVar == null) {
            return;
        }
        ArrayList arrayList2 = f5bVar.l;
        arrayList.add(d3f.F(nm.M(16.0f)));
        if (f5bVar.i && arrayList2.isEmpty()) {
            d3f q = d3f.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            d3f q2 = d3f.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            d3f q3 = d3f.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            d3f q4 = d3f.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            d3f q5 = d3f.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            d3f q6 = d3f.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            d3f q7 = d3f.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            d3f q8 = d3f.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            d3f q9 = d3f.q(9, 34);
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
                dmc dmcVar = (dmc) obj3;
                if (!dmcVar.collection_id.contains(Integer.valueOf(iaaVar.R1))) {
                    d3f j2 = o45.j(dmcVar, true, false);
                    HashSet hashSet = iaaVar.T1;
                    int i5 = dmcVar.msg_id;
                    if (i5 == 0) {
                        j = dmcVar.saved_id;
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
            if (f5bVar.i || !f5bVar.j) {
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
                    d3f q10 = d3f.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(d3f.F(nm.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        laa laaVar = (laa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        o4f o4fVar = (o4f) obj2;
        int i2 = laaVar.V1;
        wdb wdbVar = laaVar.T1;
        if (wdbVar == null) {
            return;
        }
        arrayList.add(d3f.F(nm.M(16.0f)));
        ArrayList arrayList2 = wdbVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            xa7 xa7Var = (xa7) obj3;
            int i6 = agb.c;
            d3f M = d3f.M(agb.class);
            M.v = 1;
            M.A = 0;
            M.H = xa7Var;
            if (xa7Var != null && (storyItem = xa7Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            M.C = j;
            M.f = true;
            M.w = i2;
            M.N(laaVar.U1.containsKey(Integer.valueOf(xa7Var.j1())));
            M.v = 1;
            arrayList.add(M);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (wdbVar.k() || !wdbVar.r) {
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
                d3f q = d3f.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(d3f.F(nm.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        o4f o4fVar = (o4f) obj2;
        ((zja) this.b).j0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        sya syaVar = (sya) this.b;
        ArrayList arrayList = (ArrayList) obj;
        o4f o4fVar = (o4f) obj2;
        LinearLayout linearLayout = syaVar.S1;
        if (linearLayout != null) {
            arrayList.add(d3f.k(linearLayout));
        }
        LinearLayout linearLayout2 = syaVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(d3f.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        String str;
        gza gzaVar = (gza) this.b;
        ArrayList arrayList = (ArrayList) obj;
        o4f o4fVar = (o4f) obj2;
        ArrayList arrayList2 = gzaVar.X1;
        boolean z = gzaVar.o2;
        fg0 fg0Var = gzaVar.a2;
        ArrayList arrayList3 = gzaVar.V1;
        ArrayList arrayList4 = gzaVar.U1;
        fg0 fg0Var2 = gzaVar.Z1;
        fg0 fg0Var3 = gzaVar.Y1;
        ArrayList arrayList5 = gzaVar.W1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(d3f.F(nm.M(315.0f)));
            int i = 0;
            fg0Var3.a = 0;
            fg0Var3.e();
            fg0Var2.a = 0;
            fg0Var2.e();
            fg0Var.a = 0;
            fg0Var.e();
            int i2 = gzaVar.d2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(d3f.g(nm.X2(ki6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(dza.i(i2, new cza((rpc) fg0Var3.e(), (xpc) fg0Var2.e(), (tpc) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(d3f.g(nm.X2(ki6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(dza.i(i2, new cza((rpc) fg0Var3.e(), (xpc) fg0Var2.e(), (tpc) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(d3f.g(nm.X2(ki6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(dza.i(i2, new cza((rpc) obj5, (xpc) fg0Var2.e(), (tpc) fg0Var.e())));
                }
            } else if (i2 == 2) {
                arrayList.add(d3f.g(nm.X2(ki6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(dza.i(i2, new cza((rpc) fg0Var3.e(), (xpc) obj6, (tpc) fg0Var.e())));
                }
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((s7b) this.b).N0((ArrayList) obj, (o4f) obj2);
    }

    private final void k(Object obj, Object obj2) {
        int i;
        String e;
        d7b d7bVar = (d7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        o4f o4fVar = (o4f) obj2;
        arrayList.add(d3f.k(d7bVar.R1));
        arrayList.add(d3f.v(ki6.M0(2131743663, null)));
        ArrayList r = o5b.v(d7bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                lqc lqcVar = (lqc) r.get(i4);
                if (!d7bVar.W1 && lqcVar.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = e7b.b;
                    d3f M = d3f.M(e7b.class);
                    M.d = i4;
                    M.A = i3;
                    long j = lqcVar.stars;
                    M.C = j;
                    M.m = ki6.H(' ', "StarsCount", (int) j);
                    if (lqcVar.loadingStorePrice) {
                        e = null;
                    } else {
                        e = ck0.h().e(lqcVar.amount, lqcVar.currency);
                    }
                    M.n = e;
                    M.H = lqcVar;
                    arrayList.add(M);
                    i3 = i5;
                }
            }
            boolean z = d7bVar.W1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747410;
                } else {
                    i = 2131747401;
                }
                String M0 = ki6.M0(i, null);
                int i7 = a7b.b;
                d3f M2 = d3f.M(a7b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !d7bVar.W1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(d3f.p(31));
            arrayList.add(d3f.p(31));
            arrayList.add(d3f.p(31));
        }
        arrayList.add(d3f.k(d7bVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        h7b h7bVar = (h7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        o4f o4fVar = (o4f) obj2;
        long j = h7bVar.R1;
        ys0 ys0Var = h7bVar.S1;
        arrayList.add(d3f.m(ys0Var));
        boolean z = h7bVar.X1;
        if (z) {
            arrayList.add(d3f.v(ki6.M0(2131743663, null)));
        }
        ArrayList w = o5b.v(h7bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    uqc uqcVar = (uqc) w.get(i4);
                    if (uqcVar.stars >= j) {
                        if (uqcVar.extended && !h7bVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(e7b.i(i4, i3, uqcVar));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747401;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(d3f.k(ys0Var));
                    arrayList.add(d3f.v(ki6.M0(2131743663, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        uqc uqcVar2 = (uqc) w.get(i7);
                        if (uqcVar2.stars >= j) {
                            arrayList.add(e7b.i(i7, i3, uqcVar2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(e7b.i(i8, i3, (uqc) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = h7bVar.Z1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747410;
                            }
                            String M0 = ki6.M0(i5, null);
                            int i9 = a7b.b;
                            d3f M = d3f.M(a7b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !h7bVar.Z1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        h7bVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = h7bVar.Z1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747410;
                        }
                        String M02 = ki6.M0(i5, null);
                        int i10 = a7b.b;
                        d3f M2 = d3f.M(a7b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !h7bVar.Z1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(e7b.i(i11, i3, (uqc) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(d3f.p(31));
                arrayList.add(d3f.p(31));
                arrayList.add(d3f.p(31));
            }
        }
        arrayList.add(d3f.k(h7bVar.T1));
    }

    @Override
    public final void a(java.lang.Object r30, java.lang.Object r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq8.a(java.lang.Object, java.lang.Object):void");
    }
}
