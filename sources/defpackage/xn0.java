package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class xn0 extends mgf {
    public gb f;
    public final ku h;
    public final hu n;
    public woa r;
    public woa s;
    public String w;
    public final gb e = new gb(null, this.currentAccount, new mz(this, (byte) 17));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public xn0(ku kuVar, hu huVar) {
        this.h = kuVar;
        this.n = huVar;
    }

    public static boolean r0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !dd8.t(" ", lowerCase2, lowerCase) && !dd8.t(".", lowerCase2, lowerCase)) {
            String N3 = pm.N3(lowerCase);
            String N32 = pm.N3(lowerCase2);
            if (!N3.startsWith(N32) && !N3.contains(" ".concat(N32)) && !N3.contains(".".concat(N32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        bwe.h(ave.U6, getResourceProvider(), createView);
        this.a.z1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 8));
        voa B = this.simpleActionBar.B();
        this.s = B.b(2131296500, 2131232239, null, null, pm.M(54.0f), rf6.M0(2131754873, null));
        B.c(2131296496, 2131232123, pm.M(54.0f), rf6.M0(2131751521, null));
        voa E = this.simpleActionBar.E();
        getResourceProvider();
        woa a = E.a(0, 2131232517);
        a.O();
        a.H0 = new wn0(this);
        this.r = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        this.r.setContentDescription(rf6.M0(2131745365, null));
        this.a.l(new x(this, (byte) 7));
        r5b r5bVar = new r5b(context, null, 1, null);
        r5bVar.d.setText(rf6.M0(2131742228, null));
        r5bVar.e.setVisibility(8);
        r5bVar.e(false, false);
        r5bVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(r5bVar, g2i.c(-1.0f, -1));
        this.a.setEmptyView(r5bVar);
        return this.fragmentView;
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        CharSequence charSequence;
        tcd tcdVar;
        String str;
        String str2;
        mfc mfcVar;
        HashSet hashSet = this.y;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        gb gbVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = gbVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                z77 z77Var = (z77) obj;
                String a = ib.a(z77Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = eb.b;
                    aff M = aff.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = z77Var;
                    M.N(p0(z77Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!gbVar.f) {
                arrayList.add(aff.q(arrayList.size(), 32));
                arrayList.add(aff.q(arrayList.size(), 32));
                arrayList.add(aff.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = gbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                z77 z77Var2 = (z77) obj2;
                String a2 = ib.a(z77Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String L0 = pm.L0(a2, true);
                    d7g b = ba4.c().b(L0);
                    fac facVar = z77Var2.k;
                    if (facVar != null && (mfcVar = facVar.media) != null) {
                        tcdVar = mfcVar.webpage;
                    } else {
                        tcdVar = null;
                    }
                    if (tcdVar != null && !TextUtils.isEmpty(tcdVar.site_name)) {
                        str = tcdVar.site_name;
                    } else if (b != null && !TextUtils.isEmpty(b.d)) {
                        str = b.d;
                    } else {
                        str = null;
                    }
                    if (tcdVar != null && !TextUtils.isEmpty(tcdVar.title)) {
                        str2 = tcdVar.title;
                    } else {
                        str2 = null;
                    }
                    if (r0(L0, this.w) || r0(str, this.w) || r0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = eb.b;
                        aff M2 = aff.M(eb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = z77Var2;
                        M2.n = str3;
                        M2.N(p0(z77Var2));
                        arrayList.add(M2);
                    }
                }
            }
            ArrayList arrayList4 = this.f.a;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                z77 z77Var3 = (z77) obj3;
                String a3 = ib.a(z77Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = eb.b;
                    aff M3 = aff.M(eb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = z77Var3;
                    M3.n = str4;
                    M3.N(p0(z77Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(aff.q(arrayList.size(), 32));
                arrayList.add(aff.q(arrayList.size(), 32));
                arrayList.add(aff.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(aff.E(charSequence));
        }
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131742248, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void i0(aff affVar, View view) {
        if (affVar.J(eb.class)) {
            if (this.simpleActionBar.M()) {
                n0(affVar, view);
                return;
            }
            finishFragment();
            this.n.a(ib.a((z77) affVar.I));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        if (affVar.J(eb.class)) {
            n0(affVar, view);
            return true;
        }
        return false;
    }

    public final void m0() {
        this.simpleActionBar.L();
        this.x.clear();
        pm.e0(this.a, new un0((byte) 0));
    }

    public final void n0(aff affVar, View view) {
        fb fbVar = (fb) view;
        z77 z77Var = (z77) affVar.I;
        boolean p0 = p0(z77Var);
        HashSet hashSet = this.x;
        boolean z = false;
        if (p0) {
            if (z77Var != null) {
                hashSet.remove(Integer.valueOf(z77Var.j1()));
            }
            fbVar.setChecked(false);
        } else {
            if (z77Var != null) {
                hashSet.add(Integer.valueOf(z77Var.j1()));
            }
            fbVar.setChecked(true);
        }
        this.simpleActionBar.Z(hashSet.size(), this.simpleActionBar.M());
        boolean isEmpty = hashSet.isEmpty();
        poa poaVar = this.simpleActionBar;
        if (isEmpty) {
            poaVar.L();
        } else {
            poaVar.g0();
        }
        woa woaVar = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        pm.U3(woaVar, z, true);
    }

    public final void o0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = zhf.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        ku kuVar = this.h;
        if (kuVar != null) {
            kuVar.run();
        }
        pm.i3(new vn0(e, intValue, (byte) 0), 80L);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        poa poaVar = this.simpleActionBar;
        if (poaVar != null && poaVar.M()) {
            if (z) {
                m0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        this.e.a();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.e.c();
    }

    public final boolean p0(z77 z77Var) {
        if (z77Var != null) {
            if (this.x.contains(Integer.valueOf(z77Var.j1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q0(HashSet hashSet) {
        gg7.w1(this.currentAccount).X(new ArrayList(hashSet), null, null, zhf.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        gb gbVar = this.f;
        if (gbVar != null) {
            gbVar.b(new ArrayList(hashSet));
        }
        this.x.clear();
        this.simpleActionBar.L();
        this.a.j3.O(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
