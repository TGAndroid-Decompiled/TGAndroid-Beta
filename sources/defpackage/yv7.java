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
public final class yv7 extends i8f implements ax7 {
    public xv7 I;
    public int K;
    public final v87 e;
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

    public yv7(v87 v87Var) {
        this.e = v87Var;
    }

    public static le4 m0(String str) {
        le4 le4Var = new le4("settings_".concat(str), str);
        le4Var.d = true;
        return le4Var;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        xa xaVar = this.a;
        wv7 wv7Var = new wv7(this);
        wv7Var.m = false;
        wv7Var.C = true;
        wv7Var.o(i63.h);
        wv7Var.n(350L);
        xaVar.setItemAnimator(wv7Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.W3) {
            xa xaVar = this.a;
            if (xaVar != null) {
                xaVar.j3.O(true);
            }
        } else if (i == ex7.R) {
            if (!this.h) {
                HashSet hashSet = this.H;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(rv7.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    sj7 sj7Var = (sj7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(sj7Var.a))) {
                        hashSet.add(Integer.valueOf(sj7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.J;
                hashSet3.clear();
                HashSet g = rv7.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(rv7.c(this.currentAccount));
                }
            }
            xa xaVar2 = this.a;
            if (xaVar2 != null) {
                xaVar2.j3.O(true);
            }
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        boolean z;
        String str;
        int i = 0;
        arrayList.add(v6f.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(v6f.v(fj6.M0(2131747816, null)));
                le4 m0 = m0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    zad zadVar = (zad) obj;
                    String valueOf = String.valueOf(zadVar.id);
                    je4 je4Var = new je4(zadVar.title, valueOf, zadVar.emoji);
                    je4Var.d = zadVar.emoji_document_id;
                    m0.i.add(je4Var);
                    if (this.s.contains(Integer.valueOf(zadVar.id))) {
                        m0.j.add(valueOf);
                    }
                }
                m0.k = new uv7(this, (byte) 2);
                arrayList.add(ke4.i(m0));
                arrayList.add(v6f.E(fj6.M0(2131747815, null)));
            }
        }
        boolean J3 = getMessagesController().J3();
        if (J3 && rv7.e(this.currentAccount).d) {
            z = true;
        } else {
            z = false;
        }
        if (J3) {
            if (this.I == null) {
                xv7 xv7Var = new xv7(this, getParentActivity(), getResourceProvider());
                this.I = xv7Var;
                TextView[] textViewArr = {xv7Var.c, xv7Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(nm.o());
                }
                this.I.setPadding(nm.M(20.0f), nm.M(15.0f), nm.M(21.0f), nm.M(4.0f));
                this.I.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = fw7.l(this.currentAccount);
            String I0 = h2f.I0(l);
            xv7 xv7Var2 = this.I;
            String concat = fj6.M0(2131747809, null).concat(" ");
            if (I0 == null) {
                str = l;
            } else {
                str = I0;
            }
            xv7Var2.a(concat, str, null, new cr6(this, (byte) 6), false, null, null);
            this.I.updateColors();
            arrayList.add(v6f.j(10, this.I));
            v6f i4 = v6f.i(2, fj6.M0(2131747810, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(v6f.G(11, nm.M(14.0f)));
        }
        if (z) {
            arrayList.add(v6f.v(fj6.M0(2131747793, null)));
            le4 m02 = m0("languages");
            xu7.p0(m02, this.currentAccount, this.J);
            m02.k = new uv7(this, (byte) 3);
            arrayList.add(ke4.i(m02));
            arrayList.add(v6f.G(12, nm.M(14.0f)));
        }
        v6f i5 = v6f.i(1, fj6.M0(2131747818, null));
        i5.N(rv7.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(v6f.E(fj6.M0(2131747817, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(v6f.v(fj6.M0(2131747823, null)));
            le4 m03 = m0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                sj7 sj7Var = (sj7) obj2;
                m03.i.add(new je4(sj7Var.b, String.valueOf(sj7Var.a), null));
                if (this.H.contains(Integer.valueOf(sj7Var.a))) {
                    m03.j.add(String.valueOf(sj7Var.a));
                }
            }
            m03.k = new uv7(this, (byte) 4);
            arrayList.add(ke4.i(m03));
            arrayList.add(v6f.E(fj6.M0(2131747822, null)));
        }
        if (this.K > 0) {
            String M0 = fj6.M0(2131747821, null);
            String valueOf2 = String.valueOf(this.K);
            v6f v6fVar = new v6f(43);
            v6fVar.d = 3;
            v6fVar.m = M0;
            v6fVar.n = valueOf2;
            arrayList.add(v6fVar);
            arrayList.add(v6f.E(fj6.M0(2131747819, null)));
        }
    }

    @Override
    public final CharSequence i0() {
        return fj6.M0(2131747824, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(v6f v6fVar, View view) {
        int i = v6fVar.d;
        if (i == 3) {
            presentFragment(new dv7(new uv7(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !rv7.e(i2).a;
            if (!mk7.w1(i2).d4.getBoolean("news_src_archive_answered", false)) {
                mk7.w1(i2).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            rv7 e = rv7.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else if (i == 2) {
            boolean z2 = rv7.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && rv7.g(this.currentAccount) == null) {
                HashSet hashSet = this.J;
                hashSet.clear();
                hashSet.addAll(rv7.c(this.currentAccount));
                rv7.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!mk7.w1(i3).d4.getBoolean("news_tr_answered", false)) {
                mk7.w1(i3).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            rv7 e2 = rv7.e(i3);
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
    public final boolean k0(v6f v6fVar, View view) {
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
        rv7.o(this.currentAccount, hashSet2);
        this.n = true;
        l0();
    }

    public final void o0(String str) {
        if (str.equals(fw7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.J;
        if (equals) {
            wwh.b(this, ne4.S, fw7.l(this.currentAccount), new HashSet(hashSet), null, new uv7(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        rv7.o(this.currentAccount, hashSet);
        this.n = true;
        l0();
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList d = rv7.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        if (arrayList.isEmpty()) {
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            int i = 0;
            while (i < size) {
                Object obj = V0.get(i);
                i++;
                sj7 sj7Var = (sj7) obj;
                if (rv7.i(sj7Var)) {
                    arrayList.add(sj7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(rv7.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            sj7 sj7Var2 = (sj7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(sj7Var2.a))) {
                this.H.add(Integer.valueOf(sj7Var2.a));
            }
        }
        HashSet g = rv7.g(this.currentAccount);
        HashSet hashSet2 = this.J;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(rv7.c(this.currentAccount));
        }
        ?? tLMethod = new TLMethod();
        tLMethod.offset = "";
        tLMethod.limit = 1;
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate(this) {
            public final yv7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final yv7 yv7Var = this.b;
                switch (b) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                yv7 yv7Var2 = yv7Var;
                                switch (b2) {
                                    case 0:
                                        yv7Var2.q0(tLObject2);
                                        return;
                                    default:
                                        yv7Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                yv7 yv7Var2 = yv7Var;
                                switch (b2) {
                                    case 0:
                                        yv7Var2.q0(tLObject2);
                                        return;
                                    default:
                                        yv7Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        xad f = rv7.f(this.currentAccount);
        if (f != null) {
            u0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new cnd((byte) 23), new vx0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TLMethod<>(), new RequestDelegate(this) {
            public final yv7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final yv7 yv7Var = this.b;
                switch (b) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                yv7 yv7Var2 = yv7Var;
                                switch (b2) {
                                    case 0:
                                        yv7Var2.q0(tLObject2);
                                        return;
                                    default:
                                        yv7Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                yv7 yv7Var2 = yv7Var;
                                switch (b2) {
                                    case 0:
                                        yv7Var2.q0(tLObject2);
                                        return;
                                    default:
                                        yv7Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        getNotificationCenter().a(this, ex7.R);
        getNotificationCenter().a(this, ex7.W3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        boolean z;
        boolean z2;
        v87 v87Var;
        getNotificationCenter().n(this, ex7.R);
        getNotificationCenter().n(this, ex7.W3);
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
        if (z5 && (v87Var = this.e) != null) {
            xu7 xu7Var = (xu7) v87Var.b;
            xu7Var.s0 = null;
            tu7[] tu7VarArr = xu7Var.b;
            xu7Var.g2(tu7VarArr[0]);
            xu7Var.g2(tu7VarArr[1]);
            xu7Var.v0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        vv7 vv7Var = new vv7(new boolean[]{false}, iArr, z2, this.e, z4);
        if (z) {
            iArr[0] = 2;
            hxd hxdVar = new hxd();
            hxdVar.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(hxdVar, new zi7(i, hxdVar, vv7Var, (byte) 11));
        }
        if (z4) {
            iArr[0] = iArr[0] + 1;
            rv7.l(i, vv7Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            rv7.k(i, vv7Var);
        }
        vv7Var.a(Boolean.TRUE);
    }

    @Override
    public final void onResume() {
        long j;
        super.onResume();
        int i = this.L;
        this.L = -1;
        if (i >= 0 && i != this.K) {
            yl7 yl7Var = new yl7(this, i, (byte) 4);
            if (i == 0) {
                j = 320;
            } else {
                j = 0;
            }
            nm.i3(yl7Var, j);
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
            hashSet2.add(Integer.valueOf(((sj7) obj).a));
        }
        rv7.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        l0();
    }

    public final void q0(TLObject tLObject) {
        xa xaVar;
        if (tLObject instanceof xad) {
            xad xadVar = (xad) tLObject;
            int i = this.currentAccount;
            rv7 e = rv7.e(i);
            e.i = true;
            e.h = xadVar;
            e.r(i);
            if (u0(xadVar) && (xaVar = this.a) != null) {
                xaVar.j3.O(true);
            }
        }
    }

    public final void r0(TLObject tLObject) {
        if (tLObject instanceof vad) {
            int i = ((vad) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = rv7.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.K) {
                this.K = i;
                xa xaVar = this.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                }
            }
        }
    }

    public final void s0() {
        wwh.b(this, this.I.b, fw7.l(this.currentAccount), null, new uv7(this, (byte) 1), null);
    }

    public final void t0(String str) {
        int i = this.currentAccount;
        rv7 e = rv7.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        l0();
    }

    public final boolean u0(defpackage.xad r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv7.u0(xad):boolean");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
