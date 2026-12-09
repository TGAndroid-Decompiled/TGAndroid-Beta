package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
public final class xt7 extends dic implements zu7 {
    public wt7 F;
    public int H;
    public final so4 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean x;
    public final ArrayList r = new ArrayList();
    public final HashSet s = new HashSet();
    public final HashSet w = new HashSet();
    public final ArrayList y = new ArrayList();
    public final HashSet E = new HashSet();
    public final HashSet G = new HashSet();
    public int I = -1;

    public xt7(so4 so4Var) {
        this.e = so4Var;
    }

    public static dd4 e0(String str) {
        dd4 dd4Var = new dd4("settings_".concat(str), str);
        dd4Var.d = true;
        return dd4Var;
    }

    @Override
    public final void Z(ArrayList arrayList, bic bicVar) {
        boolean z;
        String str;
        int i = 0;
        arrayList.add(sgc.F(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(sgc.v(kh6.M0(2131747950, null)));
                dd4 e0 = e0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                    String valueOf = String.valueOf(interestCategory.id);
                    bd4 bd4Var = new bd4(interestCategory.title, valueOf, interestCategory.emoji);
                    bd4Var.d = interestCategory.emoji_document_id;
                    e0.i.add(bd4Var);
                    if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                        e0.j.add(valueOf);
                    }
                }
                e0.k = new tt7(this, (byte) 2);
                arrayList.add(cd4.i(e0));
                arrayList.add(sgc.D(kh6.M0(2131747949, null)));
            }
        }
        boolean p = getUserConfig().p();
        if (p && qt7.e(this.currentAccount).d) {
            z = true;
        } else {
            z = false;
        }
        if (p) {
            if (this.F == null) {
                wt7 wt7Var = new wt7(this, getParentActivity(), getResourceProvider());
                this.F = wt7Var;
                TextView[] textViewArr = {wt7Var.c, wt7Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(bm.o());
                }
                this.F.setPadding(bm.M(20.0f), bm.M(15.0f), bm.M(21.0f), bm.M(4.0f));
                this.F.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = fu7.l(this.currentAccount);
            String A0 = dcc.A0(dcc.F0(l, null, null, true));
            wt7 wt7Var2 = this.F;
            String concat = kh6.M0(2131747943, null).concat(" ");
            if (A0 == null) {
                str = l;
            } else {
                str = A0;
            }
            wt7Var2.a(concat, str, null, new sc7(this, (byte) 2), false, null, null);
            this.F.updateColors();
            arrayList.add(sgc.j(10, this.F));
            sgc i4 = sgc.i(2, kh6.M0(2131747944, null));
            i4.M(z);
            arrayList.add(i4);
            arrayList.add(sgc.F(11, bm.M(14.0f)));
        }
        if (z) {
            arrayList.add(sgc.v(kh6.M0(2131747927, null)));
            dd4 e02 = e0("languages");
            zs7.h0(e02, this.currentAccount, this.G);
            e02.k = new tt7(this, (byte) 3);
            arrayList.add(cd4.i(e02));
            arrayList.add(sgc.F(12, bm.M(14.0f)));
        }
        sgc i5 = sgc.i(1, kh6.M0(2131747952, null));
        i5.M(qt7.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(sgc.D(kh6.M0(2131747951, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(sgc.v(kh6.M0(2131747957, null)));
            dd4 e03 = e0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                di7 di7Var = (di7) obj2;
                e03.i.add(new bd4(di7Var.b, String.valueOf(di7Var.a), null));
                if (this.E.contains(Integer.valueOf(di7Var.a))) {
                    e03.j.add(String.valueOf(di7Var.a));
                }
            }
            e03.k = new tt7(this, (byte) 4);
            arrayList.add(cd4.i(e03));
            arrayList.add(sgc.D(kh6.M0(2131747956, null)));
        }
        if (this.H > 0) {
            String M0 = kh6.M0(2131747955, null);
            String valueOf2 = String.valueOf(this.H);
            sgc sgcVar = new sgc(43);
            sgcVar.d = 3;
            sgcVar.m = M0;
            sgcVar.n = valueOf2;
            arrayList.add(sgcVar);
            arrayList.add(sgc.D(kh6.M0(2131747953, null)));
        }
    }

    @Override
    public final CharSequence a0() {
        return kh6.M0(2131747958, null);
    }

    @Override
    public final void b0(sgc sgcVar, View view) {
        int i = sgcVar.d;
        if (i == 3) {
            presentFragment(new ft7(new tt7(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !qt7.e(i2).a;
            if (!xi7.s1(i2).a4.getBoolean("news_src_archive_answered", false)) {
                xi7.s1(i2).a4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            qt7 e = qt7.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else if (i == 2) {
            boolean z2 = qt7.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && qt7.g(this.currentAccount) == null) {
                HashSet hashSet = this.G;
                hashSet.clear();
                hashSet.addAll(qt7.c(this.currentAccount));
                qt7.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!xi7.s1(i3).a4.getBoolean("news_tr_answered", false)) {
                xi7.s1(i3).a4.edit().putBoolean("news_tr_answered", true).apply();
            }
            qt7 e2 = qt7.e(i3);
            e2.d = z3;
            e2.q(i3);
            this.n = true;
        } else {
            return;
        }
        this.f = true;
        this.a.h3.O(true);
    }

    @Override
    public final boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        vt7 vt7Var = new vt7(this);
        vt7Var.m = false;
        vt7Var.C = true;
        vt7Var.o(t63.h);
        vt7Var.n(350L);
        zaVar.setItemAnimator(vt7Var);
        return this.fragmentView;
    }

    public final void d0() {
        this.f = true;
        this.a.h3.O(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.R) {
            if (!this.h) {
                HashSet hashSet = this.E;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(qt7.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    di7 di7Var = (di7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(di7Var.a))) {
                        hashSet.add(Integer.valueOf(di7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.G;
                hashSet3.clear();
                HashSet g = qt7.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(qt7.c(this.currentAccount));
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.h3.O(true);
            }
        }
    }

    public final void f0(HashSet hashSet) {
        HashSet hashSet2 = this.G;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        qt7.o(this.currentAccount, hashSet2);
        this.n = true;
        d0();
    }

    public final void g0(String str) {
        if (str.equals(fu7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.G;
        if (equals) {
            y3f.b(this, fd4.P, fu7.l(this.currentAccount), new HashSet(hashSet), null, new tt7(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        qt7.o(this.currentAccount, hashSet);
        this.n = true;
        d0();
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(String str) {
        int parseInt = Integer.parseInt(str);
        Integer valueOf = Integer.valueOf(parseInt);
        HashSet hashSet = this.E;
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
            hashSet2.add(Integer.valueOf(((di7) obj).a));
        }
        qt7.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        d0();
    }

    public final void i0(TLObject tLObject) {
        za zaVar;
        if (tLObject instanceof TL_feed.TL_interestCategories) {
            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
            int i = this.currentAccount;
            qt7 e = qt7.e(i);
            e.i = true;
            e.h = tL_interestCategories;
            e.r(i);
            if (m0(tL_interestCategories) && (zaVar = this.a) != null) {
                zaVar.h3.O(true);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLObject tLObject) {
        if (tLObject instanceof TL_feed.HiddenChannels) {
            int i = ((TL_feed.HiddenChannels) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = qt7.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.H) {
                this.H = i;
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                }
            }
        }
    }

    public final void k0() {
        y3f.b(this, this.F.b, fu7.l(this.currentAccount), null, new tt7(this, (byte) 1), null);
    }

    public final void l0(String str) {
        int i = this.currentAccount;
        qt7 e = qt7.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        d0();
    }

    public final boolean m0(org.telegram.tgnet.tl.TL_feed.TL_interestCategories r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt7.m0(org.telegram.tgnet.tl.TL_feed$TL_interestCategories):boolean");
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList d = qt7.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        if (arrayList.isEmpty()) {
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            int i = 0;
            while (i < size) {
                Object obj = T0.get(i);
                i++;
                di7 di7Var = (di7) obj;
                if (qt7.i(di7Var)) {
                    arrayList.add(di7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(qt7.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            di7 di7Var2 = (di7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(di7Var2.a))) {
                this.E.add(Integer.valueOf(di7Var2.a));
            }
        }
        HashSet g = qt7.g(this.currentAccount);
        HashSet hashSet2 = this.G;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(qt7.c(this.currentAccount));
        }
        TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
        tL_feed_getHiddenChannels.limit = 1;
        getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new RequestDelegate(this) {
            public final xt7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final xt7 xt7Var = this.b;
                switch (b) {
                    case 0:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                xt7 xt7Var2 = xt7Var;
                                switch (b2) {
                                    case 0:
                                        xt7Var2.i0(tLObject2);
                                        return;
                                    default:
                                        xt7Var2.j0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                xt7 xt7Var2 = xt7Var;
                                switch (b2) {
                                    case 0:
                                        xt7Var2.i0(tLObject2);
                                        return;
                                    default:
                                        xt7Var2.j0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        TL_feed.TL_interestCategories f = qt7.f(this.currentAccount);
        if (f != null) {
            m0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new RequestDelegate(this) {
            public final xt7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final xt7 xt7Var = this.b;
                switch (b) {
                    case 0:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                xt7 xt7Var2 = xt7Var;
                                switch (b2) {
                                    case 0:
                                        xt7Var2.i0(tLObject2);
                                        return;
                                    default:
                                        xt7Var2.j0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                xt7 xt7Var2 = xt7Var;
                                switch (b2) {
                                    case 0:
                                        xt7Var2.i0(tLObject2);
                                        return;
                                    default:
                                        xt7Var2.j0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        getNotificationCenter().a(this, dv7.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        boolean z;
        boolean z2;
        so4 so4Var;
        getNotificationCenter().n(this, dv7.R);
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
        if (z5 && (so4Var = this.e) != null) {
            zs7 zs7Var = (zs7) so4Var.b;
            zs7Var.n0 = null;
            vs7[] vs7VarArr = zs7Var.b;
            zs7Var.Y1(vs7VarArr[0]);
            zs7Var.Y1(vs7VarArr[1]);
            zs7Var.p0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        ut7 ut7Var = new ut7(new boolean[]{false}, iArr, z2, this.e, z4);
        if (z) {
            iArr[0] = 2;
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setInterestCategories, new jh7(i, tL_feed_setInterestCategories, ut7Var, (byte) 12));
        }
        if (z4) {
            iArr[0] = iArr[0] + 1;
            qt7.l(i, ut7Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            qt7.k(i, ut7Var);
        }
        ut7Var.a(Boolean.TRUE);
    }

    @Override
    public final void onResume() {
        long j;
        super.onResume();
        int i = this.I;
        this.I = -1;
        if (i >= 0 && i != this.H) {
            xh7 xh7Var = new xh7(this, i, (byte) 5);
            if (i == 0) {
                j = 320;
            } else {
                j = 0;
            }
            bm.g3(xh7Var, j);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
