package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
public final class w18 extends yde implements a38 {
    public v18 I;
    public int K;
    public final bl3 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean x;
    public final ArrayList r = new ArrayList();
    public final HashSet s = new HashSet();
    public final HashSet w = new HashSet();
    public final ArrayList y = new ArrayList();
    public final HashSet H = new HashSet();
    public final HashSet J = new HashSet();
    public int L = -1;

    public w18(bl3 bl3Var) {
        this.e = bl3Var;
    }

    public static di4 m0(String str) {
        di4 di4Var = new di4("settings_".concat(str), str);
        di4Var.d = true;
        return di4Var;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        u18 u18Var = new u18(this);
        u18Var.m = false;
        u18Var.C = true;
        u18Var.o(d93.h);
        u18Var.n(350L);
        zaVar.setItemAnimator(u18Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.W3) {
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
        } else if (i == e38.R) {
            if (!this.h) {
                HashSet hashSet = this.H;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(p18.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    qp7 qp7Var = (qp7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(qp7Var.a))) {
                        hashSet.add(Integer.valueOf(qp7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.J;
                hashSet3.clear();
                HashSet g = p18.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(p18.c(this.currentAccount));
                }
            }
            za zaVar2 = this.a;
            if (zaVar2 != null) {
                zaVar2.j3.O(true);
            }
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, wde wdeVar) {
        boolean z;
        String str;
        int i = 0;
        arrayList.add(lce.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(lce.v(qo6.M0(2131747849, null)));
                di4 m0 = m0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                    String valueOf = String.valueOf(interestCategory.id);
                    bi4 bi4Var = new bi4(interestCategory.title, valueOf, interestCategory.emoji);
                    bi4Var.d = interestCategory.emoji_document_id;
                    m0.i.add(bi4Var);
                    if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                        m0.j.add(valueOf);
                    }
                }
                m0.k = new s18(this, (byte) 2);
                arrayList.add(ci4.i(m0));
                arrayList.add(lce.E(qo6.M0(2131747848, null)));
            }
        }
        boolean L3 = getMessagesController().L3();
        if (L3 && p18.e(this.currentAccount).d) {
            z = true;
        } else {
            z = false;
        }
        if (L3) {
            if (this.I == null) {
                v18 v18Var = new v18(this, getParentActivity(), getResourceProvider());
                this.I = v18Var;
                TextView[] textViewArr = {v18Var.c, v18Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(an.o());
                }
                this.I.setPadding(an.M(20.0f), an.M(15.0f), an.M(21.0f), an.M(4.0f));
                this.I.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = e28.l(this.currentAccount);
            String H0 = a8e.H0(l);
            v18 v18Var2 = this.I;
            String concat = qo6.M0(2131747842, null).concat(" ");
            if (H0 == null) {
                str = l;
            } else {
                str = H0;
            }
            v18Var2.a(concat, str, null, new pw6(this, (byte) 6), false, null, null);
            this.I.updateColors();
            arrayList.add(lce.j(10, this.I));
            lce i4 = lce.i(2, qo6.M0(2131747843, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(lce.G(11, an.M(14.0f)));
        }
        if (z) {
            arrayList.add(lce.v(qo6.M0(2131747826, null)));
            di4 m02 = m0("languages");
            y08.p0(m02, this.currentAccount, this.J);
            m02.k = new s18(this, (byte) 3);
            arrayList.add(ci4.i(m02));
            arrayList.add(lce.G(12, an.M(14.0f)));
        }
        lce i5 = lce.i(1, qo6.M0(2131747851, null));
        i5.N(p18.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(lce.E(qo6.M0(2131747850, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(lce.v(qo6.M0(2131747856, null)));
            di4 m03 = m0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                qp7 qp7Var = (qp7) obj2;
                m03.i.add(new bi4(qp7Var.b, String.valueOf(qp7Var.a), null));
                if (this.H.contains(Integer.valueOf(qp7Var.a))) {
                    m03.j.add(String.valueOf(qp7Var.a));
                }
            }
            m03.k = new s18(this, (byte) 4);
            arrayList.add(ci4.i(m03));
            arrayList.add(lce.E(qo6.M0(2131747855, null)));
        }
        if (this.K > 0) {
            String M0 = qo6.M0(2131747854, null);
            String valueOf2 = String.valueOf(this.K);
            lce lceVar = new lce(43);
            lceVar.d = 3;
            lceVar.m = M0;
            lceVar.n = valueOf2;
            arrayList.add(lceVar);
            arrayList.add(lce.E(qo6.M0(2131747852, null)));
        }
    }

    @Override
    public final CharSequence i0() {
        return qo6.M0(2131747857, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(lce lceVar, View view) {
        int i = lceVar.d;
        if (i == 3) {
            presentFragment(new e18(new s18(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !p18.e(i2).a;
            if (!kq7.w1(i2).d4.getBoolean("news_src_archive_answered", false)) {
                kq7.w1(i2).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            p18 e = p18.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else if (i == 2) {
            boolean z2 = p18.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && p18.g(this.currentAccount) == null) {
                HashSet hashSet = this.J;
                hashSet.clear();
                hashSet.addAll(p18.c(this.currentAccount));
                p18.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!kq7.w1(i3).d4.getBoolean("news_tr_answered", false)) {
                kq7.w1(i3).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            p18 e2 = p18.e(i3);
            e2.d = z3;
            e2.q(i3);
            this.n = true;
        } else {
            return;
        }
        this.f = true;
        this.a.j3.O(true);
    }

    @Override
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    public final void l0() {
        this.f = true;
        this.a.j3.O(true);
    }

    public final void n0(HashSet hashSet) {
        HashSet hashSet2 = this.J;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        p18.o(this.currentAccount, hashSet2);
        this.n = true;
        l0();
    }

    public final void o0(String str) {
        if (str.equals(e28.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.J;
        if (equals) {
            l2h.b(this, fi4.S, e28.l(this.currentAccount), new HashSet(hashSet), null, new s18(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        p18.o(this.currentAccount, hashSet);
        this.n = true;
        l0();
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList d = p18.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        if (arrayList.isEmpty()) {
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            int i = 0;
            while (i < size) {
                Object obj = V0.get(i);
                i++;
                qp7 qp7Var = (qp7) obj;
                if (p18.i(qp7Var)) {
                    arrayList.add(qp7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(p18.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            qp7 qp7Var2 = (qp7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(qp7Var2.a))) {
                this.H.add(Integer.valueOf(qp7Var2.a));
            }
        }
        HashSet g = p18.g(this.currentAccount);
        HashSet hashSet2 = this.J;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(p18.c(this.currentAccount));
        }
        ?? tLMethod = new TLMethod();
        tLMethod.offset = "";
        tLMethod.limit = 1;
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate(this) {
            public final w18 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final w18 w18Var = this.b;
                switch (b) {
                    case 0:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                w18 w18Var2 = w18Var;
                                switch (b2) {
                                    case 0:
                                        w18Var2.q0(tLObject2);
                                        return;
                                    default:
                                        w18Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                w18 w18Var2 = w18Var;
                                switch (b2) {
                                    case 0:
                                        w18Var2.q0(tLObject2);
                                        return;
                                    default:
                                        w18Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        TL_feed.TL_interestCategories f = p18.f(this.currentAccount);
        if (f != null) {
            u0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new asc((byte) 16), new vy0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TLMethod<>(), new RequestDelegate(this) {
            public final w18 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final w18 w18Var = this.b;
                switch (b) {
                    case 0:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                w18 w18Var2 = w18Var;
                                switch (b2) {
                                    case 0:
                                        w18Var2.q0(tLObject2);
                                        return;
                                    default:
                                        w18Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        an.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                w18 w18Var2 = w18Var;
                                switch (b2) {
                                    case 0:
                                        w18Var2.q0(tLObject2);
                                        return;
                                    default:
                                        w18Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        getNotificationCenter().a(this, e38.R);
        getNotificationCenter().a(this, e38.W3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        boolean z;
        boolean z2;
        bl3 bl3Var;
        getNotificationCenter().n(this, e38.R);
        getNotificationCenter().n(this, e38.W3);
        super.onFragmentDestroy();
        boolean z3 = this.x;
        HashSet hashSet = this.s;
        if (z3 && !hashSet.isEmpty() && !hashSet.equals(this.w)) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.h;
        boolean z5 = this.f;
        if (!z5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z5 && (bl3Var = this.e) != null) {
            y08 y08Var = (y08) bl3Var.b;
            y08Var.s0 = null;
            u08[] u08VarArr = y08Var.b;
            y08Var.g2(u08VarArr[0]);
            y08Var.g2(u08VarArr[1]);
            y08Var.v0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        t18 t18Var = new t18(new boolean[]{false}, iArr, z2, this.e, z4);
        if (z) {
            iArr[0] = 2;
            j2d j2dVar = new j2d();
            j2dVar.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(j2dVar, new wo7(i, j2dVar, t18Var, (byte) 11));
        }
        if (z4) {
            iArr[0] = iArr[0] + 1;
            p18.l(i, t18Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            p18.k(i, t18Var);
        }
        t18Var.a(Boolean.TRUE);
    }

    @Override
    public final void onResume() {
        long j;
        super.onResume();
        int i = this.L;
        this.L = -1;
        if (i >= 0 && i != this.K) {
            xr7 xr7Var = new xr7(this, i, (byte) 4);
            if (i == 0) {
                j = 320;
            } else {
                j = 0;
            }
            an.i3(xr7Var, j);
        }
    }

    public final void p0(String str) {
        int parseInt = Integer.parseInt(str);
        Integer valueOf = Integer.valueOf(parseInt);
        HashSet hashSet = this.H;
        if (hashSet.contains(valueOf) && hashSet.size() == 1) {
            return;
        }
        if (!hashSet.remove(Integer.valueOf(parseInt))) {
            hashSet.add(Integer.valueOf(parseInt));
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hashSet2.add(Integer.valueOf(((qp7) obj).a));
        }
        p18.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        l0();
    }

    public final void q0(TLObject tLObject) {
        za zaVar;
        if (tLObject instanceof TL_feed.TL_interestCategories) {
            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
            int i = this.currentAccount;
            p18 e = p18.e(i);
            e.i = true;
            e.h = tL_interestCategories;
            e.r(i);
            if (u0(tL_interestCategories) && (zaVar = this.a) != null) {
                zaVar.j3.O(true);
            }
        }
    }

    public final void r0(TLObject tLObject) {
        if (tLObject instanceof xjc) {
            int i = ((xjc) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = p18.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.K) {
                this.K = i;
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
            }
        }
    }

    public final void s0() {
        l2h.b(this, this.I.b, e28.l(this.currentAccount), null, new s18(this, (byte) 1), null);
    }

    public final void t0(String str) {
        int i = this.currentAccount;
        p18 e = p18.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        l0();
    }

    public final boolean u0(org.telegram.tgnet.tl.TL_feed.TL_interestCategories r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w18.u0(org.telegram.tgnet.tl.TL_feed$TL_interestCategories):boolean");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
