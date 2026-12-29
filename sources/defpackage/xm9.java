package defpackage;

import android.text.TextUtils;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class xm9 implements z6b {
    public static final SparseArray G = new SparseArray();
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public final int a;
    public final ArrayList b;
    public String c;
    public final ubf d;
    public final ArrayList e;
    public int f;
    public int g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public vm9 k;
    public long l;
    public final HashSet m;
    public final HashSet n;
    public final HashSet o;
    public final HashMap p;
    public final HashMap q;
    public final HashMap r;
    public wm9 s;
    public String t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public boolean y;
    public boolean z;

    public xm9(int i, long j, ubf ubfVar) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.e = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.m = new HashSet();
        this.n = new HashSet();
        this.o = new HashSet();
        this.p = new HashMap();
        this.q = new HashMap();
        this.r = new HashMap();
        this.s = wm9.b;
        this.B = false;
        this.C = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = ubfVar;
        j();
        for (int size = hn9.T.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = hn9.T;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        hn9.T.add(new WeakReference(this));
    }

    public static void A(HashSet hashSet, Number number, int i) {
        if (!hashSet.remove(number)) {
            hashSet.add(number);
            if (hashSet.size() >= i) {
                hashSet.clear();
            }
        }
    }

    public static HashMap l(int i) {
        SparseArray sparseArray = G;
        HashMap hashMap = (HashMap) sparseArray.get(i);
        if (hashMap == null) {
            HashMap hashMap2 = new HashMap();
            sparseArray.put(i, hashMap2);
            return hashMap2;
        }
        return hashMap;
    }

    @Override
    public final void a() {
        r(false);
    }

    @Override
    public final int b(int i) {
        return -1;
    }

    @Override
    public final int c() {
        return this.f;
    }

    @Override
    public final int e() {
        return this.e.size();
    }

    public final boolean f() {
        if (!this.z && !o() && mk7.w1(this.a).r4.s.f && mk7.w1(this.a).r4.D0.f) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        return !"hidden".equals(ss.c(mk7.w1(this.a).r4.u));
    }

    @Override
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        return !"hidden".equals(ss.c(mk7.w1(this.a).r4.v));
    }

    public final void i() {
        this.D++;
        if (this.C >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.C, true);
            this.C = -1;
        }
        this.A = false;
    }

    @Override
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        boolean z;
        ss ssVar = mk7.w1(this.a).r4;
        this.u = "default".equals(ss.c(ssVar.u));
        if ("default".equals(ss.c(ssVar.v)) && h()) {
            z = true;
        } else {
            z = false;
        }
        this.v = z;
        boolean f = f();
        this.w = f;
        if (!this.u && !this.v && !f) {
            this.u = g();
            this.v = h();
        }
    }

    public final void k(ArrayList arrayList, boolean z) {
        if (z) {
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                ?? tLObject = new TLObject();
                tLObject.document_id = longValue;
                arrayList.add(tLObject);
            }
        }
        Iterator it2 = this.n.iterator();
        while (it2.hasNext()) {
            int intValue = ((Integer) it2.next()).intValue();
            ?? tLObject2 = new TLObject();
            tLObject2.backdrop_id = intValue;
            arrayList.add(tLObject2);
        }
        Iterator it3 = this.o.iterator();
        while (it3.hasNext()) {
            long longValue2 = ((Long) it3.next()).longValue();
            ?? tLObject3 = new TLObject();
            tLObject3.document_id = longValue2;
            arrayList.add(tLObject3);
        }
    }

    public final long m() {
        ArrayList arrayList = this.b;
        if (arrayList.size() == 1) {
            return ((Long) arrayList.get(0)).longValue();
        }
        return 0L;
    }

    public final boolean n() {
        if (this.b.size() != 1) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        if (!n() && TextUtils.isEmpty(this.c) && this.s != wm9.c) {
            return false;
        }
        return true;
    }

    public final boolean p() {
        if (this.u) {
            if (!this.v || !h()) {
                if (!this.w || !f()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void q() {
        if (o()) {
            if (!this.u || !g()) {
                if (!this.v || !h()) {
                    this.u = g();
                    this.v = h();
                }
            }
        }
    }

    public final void r(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xm9.r(boolean):void");
    }

    public final void s() {
        boolean z = this.E;
        this.F = z;
        if (!z) {
            i();
            this.t = null;
            this.e.clear();
            r(true);
            ubf ubfVar = this.d;
            if (ubfVar != null) {
                ubfVar.a(Boolean.TRUE);
            }
        }
    }

    public final void t(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ArrayList arrayList;
        String str;
        if (tL_starGiftUnique != null) {
            int i = 0;
            while (true) {
                arrayList = this.e;
                if (i < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i);
                    if (tL_starGiftUnique2 == tL_starGiftUnique || ((str = tL_starGiftUnique2.slug) != null && str.equals(tL_starGiftUnique.slug))) {
                        break;
                    }
                    i++;
                } else {
                    return;
                }
            }
            arrayList.remove(i);
            int i2 = this.f;
            if (i2 > 0) {
                this.f = i2 - 1;
            }
            ubf ubfVar = this.d;
            if (ubfVar != null) {
                ubfVar.a(Boolean.FALSE);
            }
        }
    }

    public final void u(ArrayList arrayList) {
        ArrayList arrayList2 = this.b;
        if (arrayList.equals(arrayList2)) {
            return;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.m.clear();
        this.n.clear();
        this.o.clear();
        z();
        q();
        s();
    }

    public final void v(boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5 = false;
        if (z && g()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z2 && h()) {
            z5 = true;
        }
        if (z4 || z5 || (z3 && f())) {
            if (!f()) {
                z3 = this.w;
            }
            if (this.u == z4 && this.v == z5 && this.w == z3) {
                return;
            }
            this.u = z4;
            this.v = z5;
            this.w = z3;
            s();
        }
    }

    public final void w(String str) {
        String trim;
        String str2 = null;
        if (str == null) {
            trim = null;
        } else {
            trim = str.trim();
        }
        if (!TextUtils.isEmpty(trim)) {
            str2 = trim;
        }
        if (TextUtils.equals(this.c, str2)) {
            return;
        }
        this.c = str2;
        q();
        s();
    }

    public final void x(wm9 wm9Var) {
        if (this.s != wm9Var) {
            this.s = wm9Var;
            q();
            s();
        }
    }

    public final void y(q8e q8eVar) {
        boolean z;
        boolean z2;
        if (!this.z && !this.y) {
            boolean z3 = false;
            if (this.u && g()) {
                z = true;
            } else {
                z = false;
            }
            q8eVar.stars_only = z;
            if (this.v && h()) {
                z2 = true;
            } else {
                z2 = false;
            }
            q8eVar.ton_only = z2;
            if (this.w && f()) {
                z3 = true;
            }
            q8eVar.fragment_only = z3;
        }
    }

    public final void z() {
        vm9 vm9Var = (vm9) l(this.a).get(Long.valueOf(m()));
        if (this.k != vm9Var) {
            this.k = vm9Var;
            ArrayList arrayList = this.h;
            arrayList.clear();
            ArrayList arrayList2 = this.i;
            arrayList2.clear();
            ArrayList arrayList3 = this.j;
            arrayList3.clear();
            if (vm9Var != null) {
                arrayList.addAll(vm9Var.b);
                arrayList2.addAll(vm9Var.c);
                arrayList3.addAll(vm9Var.d);
            }
        }
    }

    @Override
    public final void d() {
    }
}
