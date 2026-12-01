package defpackage;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class zh9 implements b2b {
    public boolean A;
    public int B;
    public final int a;
    public final ArrayList b;
    public String c;
    public final vhc d;
    public final ArrayList e;
    public int f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public long j;
    public final HashSet k;
    public final HashSet l;
    public final HashSet m;
    public final HashMap n;
    public final HashMap o;
    public final HashMap p;
    public yh9 q;
    public String r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public zh9(int i, long j, vhc vhcVar) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.e = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.k = new HashSet();
        this.l = new HashSet();
        this.m = new HashSet();
        this.n = new HashMap();
        this.o = new HashMap();
        this.p = new HashMap();
        this.q = yh9.a;
        this.A = false;
        this.B = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = vhcVar;
        j();
        for (int size = ii9.c0.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = ii9.c0;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        ii9.c0.add(new WeakReference(this));
    }

    @Override
    public final void a() {
        o(false);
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
        if (!this.y && !this.w && !l() && fg7.s1(this.a).l4.s.f && fg7.s1(this.a).l4.v0.f) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        return !"hidden".equals(fr.a(fg7.s1(this.a).l4.u));
    }

    @Override
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        fr frVar = fg7.s1(this.a).l4;
        if (frVar.v0.f && !"hidden".equals(fr.a(frVar.v))) {
            return true;
        }
        return false;
    }

    public final void i() {
        if (this.B >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.B, true);
            this.B = -1;
        }
        this.z = false;
    }

    @Override
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        boolean z;
        fr frVar = fg7.s1(this.a).l4;
        this.s = "default".equals(fr.a(frVar.u));
        if ("default".equals(fr.a(frVar.v)) && h()) {
            z = true;
        } else {
            z = false;
        }
        this.t = z;
        boolean f = f();
        this.u = f;
        if (!this.s && !this.t && !f) {
            this.s = g();
            this.t = h();
        }
    }

    public final void k(ArrayList arrayList, boolean z) {
        int i = 0;
        if (z) {
            HashSet hashSet = this.k;
            if (!hashSet.isEmpty()) {
                ArrayList arrayList2 = this.g;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    if (!hashSet.contains(Long.valueOf(stargiftattributemodel.document.id))) {
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = stargiftattributemodel.document.id;
                        arrayList.add(stargiftattributeidmodel);
                    }
                }
            }
        }
        HashSet hashSet2 = this.l;
        if (!hashSet2.isEmpty()) {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                if (!hashSet2.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    TL_stars.starGiftAttributeIdBackdrop stargiftattributeidbackdrop = new TL_stars.starGiftAttributeIdBackdrop();
                    stargiftattributeidbackdrop.backdrop_id = stargiftattributebackdrop.backdrop_id;
                    arrayList.add(stargiftattributeidbackdrop);
                }
            }
        }
        HashSet hashSet3 = this.m;
        if (!hashSet3.isEmpty()) {
            ArrayList arrayList4 = this.i;
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj3 = arrayList4.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                if (!hashSet3.contains(Long.valueOf(stargiftattributepattern.document.id))) {
                    TL_stars.starGiftAttributeIdPattern stargiftattributeidpattern = new TL_stars.starGiftAttributeIdPattern();
                    stargiftattributeidpattern.document_id = stargiftattributepattern.document.id;
                    arrayList.add(stargiftattributeidpattern);
                }
            }
        }
    }

    public final boolean l() {
        if (this.b.size() > 1 || !TextUtils.isEmpty(this.c)) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        if (this.s && !this.t && !this.u) {
            return true;
        }
        return false;
    }

    public final void n() {
        if (l()) {
            if (!this.s || !g()) {
                if (!this.t || !h()) {
                    this.s = g();
                    this.t = h();
                }
            }
        }
    }

    public final void o(boolean z) {
        boolean z2;
        TL_stars.getResaleStarGifts getresalestargifts;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        if (!this.z) {
            if (z || !this.A) {
                boolean z11 = false;
                if (!this.y && !this.x && ((!this.s || !g()) && ((!this.t || !h()) && (!this.u || !f())))) {
                    boolean z12 = this.A;
                    ArrayList arrayList = this.e;
                    if (z12 && arrayList.isEmpty() && this.f == 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    this.A = true;
                    this.r = null;
                    arrayList.clear();
                    this.f = 0;
                    this.v = 0;
                    this.n.clear();
                    this.o.clear();
                    this.p.clear();
                    if (z10 && this.d != null) {
                        gl.d3(new v89(this, (byte) 8));
                        return;
                    }
                    return;
                }
                this.z = true;
                String str = this.r;
                if (str == null) {
                    str = "";
                }
                boolean l = l();
                ArrayList arrayList2 = this.i;
                ArrayList arrayList3 = this.h;
                ArrayList arrayList4 = this.g;
                yh9 yh9Var = yh9.a;
                yh9 yh9Var2 = yh9.c;
                ArrayList arrayList5 = this.b;
                if (l && !this.y && !this.x) {
                    TL_stars.getResaleStarGiftsMerged getresalestargiftsmerged = new TL_stars.getResaleStarGiftsMerged();
                    getresalestargiftsmerged.gift_ids.addAll(arrayList5);
                    getresalestargiftsmerged.query = this.c;
                    getresalestargiftsmerged.offset = str;
                    getresalestargiftsmerged.limit = 15;
                    if (this.s && g()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    getresalestargiftsmerged.stars_only = z6;
                    if (this.t && h()) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    getresalestargiftsmerged.ton_only = z7;
                    yh9 yh9Var3 = this.q;
                    if (yh9Var3 == yh9Var2) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    getresalestargiftsmerged.sort_by_num = z8;
                    if (yh9Var3 == yh9Var) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    getresalestargiftsmerged.sort_by_price = z9;
                    long j = this.j;
                    if (j != 0) {
                        getresalestargiftsmerged.flags |= 1;
                        getresalestargiftsmerged.attributes_hash = j;
                    } else if (arrayList4.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
                        getresalestargiftsmerged.flags |= 1;
                        getresalestargiftsmerged.attributes_hash = 0L;
                    }
                    ArrayList<TL_stars.StarGiftAttributeId> arrayList6 = getresalestargiftsmerged.attributes;
                    if (arrayList5.size() > 1) {
                        z11 = true;
                    }
                    k(arrayList6, !z11);
                    getresalestargifts = getresalestargiftsmerged;
                } else {
                    TL_stars.getResaleStarGifts getresalestargifts2 = new TL_stars.getResaleStarGifts();
                    getresalestargifts2.gift_id = ((Long) arrayList5.get(0)).longValue();
                    getresalestargifts2.offset = str;
                    getresalestargifts2.limit = 15;
                    boolean z13 = this.y;
                    getresalestargifts2.for_craft = z13;
                    if (!z13 && !this.x) {
                        if (this.s && g()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        getresalestargifts2.stars_only = z3;
                        if (this.t && h()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        getresalestargifts2.ton_only = z4;
                        if (this.u && f()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        getresalestargifts2.fragment_only = z5;
                    }
                    yh9 yh9Var4 = this.q;
                    if (yh9Var4 == yh9Var2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    getresalestargifts2.sort_by_num = z2;
                    if (yh9Var4 == yh9Var) {
                        z11 = true;
                    }
                    getresalestargifts2.sort_by_price = z11;
                    long j2 = this.j;
                    if (j2 != 0) {
                        getresalestargifts2.flags |= 1;
                        getresalestargifts2.attributes_hash = j2;
                    } else if (arrayList4.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
                        getresalestargifts2.flags |= 1;
                        getresalestargifts2.attributes_hash = 0L;
                    }
                    if (!this.k.isEmpty() || !this.l.isEmpty() || !this.m.isEmpty()) {
                        getresalestargifts2.flags |= 8;
                        k(getresalestargifts2.attributes, true);
                    }
                    getresalestargifts = getresalestargifts2;
                }
                this.B = ConnectionsManager.getInstance(this.a).sendRequest(getresalestargifts, new bp7(this, str, (byte) 17));
            }
        }
    }

    public final void p() {
        i();
        this.r = null;
        this.e.clear();
        o(true);
        vhc vhcVar = this.d;
        if (vhcVar != null) {
            vhcVar.a(Boolean.TRUE);
        }
    }

    public final void q(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ArrayList arrayList;
        String str;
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
        vhc vhcVar = this.d;
        if (vhcVar != null) {
            vhcVar.a(Boolean.FALSE);
        }
    }

    public final void r(boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (z && g()) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z2 && h()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z3 && f()) {
            z6 = true;
        }
        if (z4 || z5 || z6) {
            if (this.s == z4 && this.t == z5 && this.u == z6) {
                return;
            }
            this.s = z4;
            this.t = z5;
            this.u = z6;
            p();
        }
    }

    public final void s(String str) {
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
        n();
        p();
    }

    public final void t(yh9 yh9Var) {
        if (this.q != yh9Var) {
            this.q = yh9Var;
            p();
        }
    }

    @Override
    public final void d() {
    }
}
