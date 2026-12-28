package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xhb extends FrameLayout implements View.OnClickListener, uv7 {
    public final id5 H;
    public final v78 I;
    public boolean J;
    public ze K;
    public long L;
    public String M;
    public final ArrayList N;
    public final ArrayList O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public float S;
    public ValueAnimator T;
    public boolean U;
    public int V;
    public boolean W;
    public int a;
    public int a0;
    public final xo6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final cib d0;
    public final FrameLayout e;
    public final kf9 f;
    public final tb6 h;
    public final thb n;
    public final vhb r;
    public final View s;
    public final v61 w;
    public final v61 x;
    public final rhb y;

    public xhb(cib cibVar, Context context) {
        super(context);
        this.d0 = cibVar;
        this.b = new xo6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = cib.W1;
        id5 id5Var = new id5(context, cibVar.K0);
        this.H = id5Var;
        rhb rhbVar = new rhb(this, context, cibVar.K0, new ohb(this, (byte) 4));
        this.y = rhbVar;
        int i2 = aje.b5;
        cke.h(i2, cibVar.K0, rhbVar);
        rhbVar.setOnSearchTextChange(new phb(this, (byte) 3));
        v78 v78Var = new v78(context, cibVar.K0);
        this.I = v78Var;
        v78Var.h = new ohb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, nm.M(56.0f) + nm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, nqh.e(-1, -1, 119));
        kf9 kf9Var = new kf9(context, cibVar.K0);
        this.f = kf9Var;
        kf9Var.setClipToPadding(false);
        kf9Var.setTranslateSelector(true);
        thb thbVar = new thb(this, context, cibVar.K0, rhbVar, new pe8(cibVar, (byte) 2));
        this.n = thbVar;
        kf9Var.setAdapter(thbVar);
        thbVar.h = kf9Var;
        tb6 tb6Var = new tb6();
        this.h = tb6Var;
        kf9Var.setLayoutManager(tb6Var);
        kf9Var.setOnScrollListener(new x62(this, (byte) 2));
        kf9Var.setOnItemClickListener(new dx9(this, context, (byte) 11));
        frameLayout.addView(kf9Var, nqh.c(-1.0f, -1));
        shb shbVar = new shb(this);
        shbVar.n(350L);
        shbVar.o(h63.h);
        shbVar.C = false;
        shbVar.m = false;
        kf9Var.setItemAnimator(shbVar);
        frameLayout.addView(rhbVar, nqh.e(-1, -2, 55));
        frameLayout.addView(id5Var, nqh.e(-1, 32, 55));
        addView(v78Var, nqh.e(-1, -2, 55));
        vhb vhbVar = new vhb(this, context);
        this.r = vhbVar;
        vhbVar.setClickable(true);
        vhbVar.setOrientation(1);
        vhbVar.setPadding(nm.M(10.0f) + cibVar.v0, nm.M(10.0f), nm.M(10.0f) + cibVar.v0, nm.M(10.0f));
        cke.h(i2, cibVar.K0, vhbVar);
        v61 v61Var = new v61(cibVar.K0, context, true);
        this.w = v61Var;
        v61Var.setOnClickListener(new qhb(this, (byte) 1));
        v61Var.f();
        vhbVar.addView(v61Var, nqh.r(-1, 48, 87));
        v61 v61Var2 = new v61(cibVar.K0, context, false);
        this.x = v61Var2;
        v61Var2.setOnClickListener(new qhb(this, (byte) 2));
        v61Var2.f();
        vhbVar.addView(v61Var2, nqh.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        cke.h(i2, cibVar.K0, view);
        addView(view, nqh.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(vhbVar, nqh.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof qzc) {
                qzc qzcVar = (qzc) tLObject;
                String lowerCase = nm.N3(n6f.r(qzcVar)).toLowerCase();
                if (!lowerCase.startsWith(str) && !g59.s(" ", str, lowerCase)) {
                    String lowerCase2 = nm.N3(n6f.p(qzcVar)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !g59.s(" ", str, lowerCase2)) {
                        ArrayList<g1d> arrayList = qzcVar.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                g1d g1dVar = arrayList.get(i);
                                if (g1dVar.active && nm.N3(g1dVar.username).toLowerCase().startsWith(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            } else if (tLObject instanceof tub) {
                tub tubVar = (tub) tLObject;
                String lowerCase3 = nm.N3(tubVar.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !g59.s(" ", str, lowerCase3)) {
                    String lowerCase4 = nm.N3(pe2.K(tubVar, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !g59.s(" ", str, lowerCase4)) {
                        ArrayList<g1d> arrayList2 = tubVar.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                g1d g1dVar2 = arrayList2.get(i2);
                                if (g1dVar2.active && nm.N3(g1dVar2.username).toLowerCase().startsWith(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void a(boolean z) {
        if (this.a == 6) {
            ArrayList arrayList = this.c;
            arrayList.clear();
            int i = cib.W1;
            arrayList.addAll(gj7.w1(this.d0.a).S1().L);
            int i2 = 0;
            while (true) {
                xo6 xo6Var = this.b;
                if (i2 >= xo6Var.m()) {
                    break;
                }
                long j = xo6Var.j(i2);
                if (((Boolean) xo6Var.n(i2)).booleanValue()) {
                    if (!arrayList.contains(Long.valueOf(j))) {
                        arrayList.add(Long.valueOf(j));
                    }
                } else {
                    arrayList.remove(Long.valueOf(j));
                }
                i2++;
            }
            if (z) {
                h(true);
                f(true);
                g(true);
            }
        }
    }

    public final void b(int i) {
        int i2;
        this.a = i;
        this.b.b();
        ArrayList arrayList = this.c;
        arrayList.clear();
        HashMap hashMap = this.d;
        hashMap.clear();
        cib cibVar = this.d0;
        if (i == 4) {
            arrayList.addAll(cibVar.m1);
            hashMap.putAll(cibVar.n1);
        } else if (i == 5) {
            arrayList.addAll(cibVar.C1);
        } else if (i == 1) {
            int i3 = cib.W1;
            ArrayList D0 = cibVar.D0();
            for (int i4 = 0; i4 < D0.size(); i4 = fhg.f(i4, 1, ((qzc) D0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(cibVar.p1);
        } else if (i == 3) {
            arrayList.addAll(cibVar.q1);
            hashMap.putAll(cibVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        rhb rhbVar = this.y;
        rhbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        rhbVar.setVisibility(i2);
        rhbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        kf9 kf9Var = this.f;
        if (i5 != 0) {
            kf9Var.B0(0);
        }
        kf9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -h50.d(150.0f, Math.min(nm.M(150.0f), this.y.O), 0);
        while (true) {
            kf9 kf9Var = this.f;
            if (i < kf9Var.getChildCount()) {
                View childAt = kf9Var.getChildAt(i);
                if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                    return Math.max(f, childAt.getY());
                }
                i++;
            } else {
                return f;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vub vubVar;
        ze zeVar;
        if (i == yv7.V && (vubVar = (vub) objArr[0]) != null && (zeVar = this.K) != null && this.L == vubVar.id) {
            zeVar.b(350L);
            this.K = null;
            this.L = -1L;
            e(vubVar.id, vubVar.participants);
        }
    }

    public final void e(long j, lwb lwbVar) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = this.a;
        int i2 = 0;
        if (i != 1 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        cib cibVar = this.d0;
        if (lwbVar != null && lwbVar.participants != null) {
            for (int i3 = 0; i3 < lwbVar.participants.size(); i3++) {
                long j2 = lwbVar.participants.get(i3).user_id;
                int i4 = cib.W1;
                qzc b2 = gj7.w1(cibVar.a).b2(Long.valueOf(j2));
                if (b2 != null && !n6f.D(b2) && !b2.bot && b2.id != 777000 && j2 != 0) {
                    if (z && !b2.contact) {
                        arrayList2.add(Long.valueOf(j2));
                    } else {
                        arrayList.add(Long.valueOf(j2));
                    }
                    this.c.remove(Long.valueOf(j2));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            if (arrayList.isEmpty()) {
                Context context = getContext();
                int i5 = cib.W1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cibVar.K0, context);
                alertDialog$Builder.a.X = ki6.M0(2131743988, null);
                vs8.z(null, 2131752532, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = cib.W1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, cibVar.K0, context2);
            alertDialog$Builder2.a.X = ki6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(ki6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new hu0(this, j, arrayList, (byte) 10));
            vs8.z(null, 2131752532, alertDialog$Builder2, null);
            return;
        }
        this.d.put(Long.valueOf(j), arrayList);
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            this.b.k(((Long) obj).longValue(), Boolean.TRUE);
        }
        j(true);
        f(true);
        g(true);
        this.y.P = true;
    }

    public final void f(boolean z) {
        boolean z2;
        int i;
        int i2 = this.a;
        cib cibVar = this.d0;
        v61 v61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        v61 v61Var2 = this.w;
        if (i2 == 0) {
            v61Var2.setShowZero(false);
            v61Var2.setEnabled(true);
            v61Var2.c(0, z);
            if (cibVar.E1) {
                v61Var2.i(ki6.M0(2131744004, null), z, true);
            } else if (cibVar.S1) {
                v61Var2.i(ki6.M0(2131744004, null), z, true);
            } else {
                int i4 = cibVar.B1;
                if (i4 == 1) {
                    if (cibVar.D1) {
                        i = 2131744069;
                    } else {
                        i = 2131744008;
                    }
                    v61Var2.i(ki6.M0(i, null), z, true);
                } else {
                    v61Var2.i(ki6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            v61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            v61Var2.setShowZero(false);
            v61Var2.setEnabled(true);
            v61Var2.i(ki6.M0(2131744003, null), z, true);
            v61Var2.c(arrayList.size(), z);
            v61Var.setVisibility(8);
            return;
        }
        vhb vhbVar = this.r;
        if (i2 == 3) {
            int size = cib.I0(arrayList, this.d).size();
            cibVar.s1 = size;
            v61Var2.i(ki6.M0(2131744004, null), z, true);
            v61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            vhbVar.a(z2, z);
            v61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            v61Var2.setEnabled(z3);
            v61Var.setVisibility(8);
        } else if (i2 == 2) {
            v61Var2.setShowZero(false);
            v61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                v61Var2.i(ki6.M0(2131744004, null), z, true);
                v61Var2.c(0, z);
            } else {
                v61Var2.i(ki6.M0(2131744009, null), z, true);
                v61Var2.c(arrayList.size(), z);
            }
            v61Var.setVisibility(8);
        } else if (i2 == 5) {
            v61Var2.setShowZero(true);
            v61Var2.setEnabled(!arrayList.isEmpty());
            v61Var2.c(arrayList.size(), z);
            v61Var.setVisibility(8);
        } else if (i2 == 6) {
            v61Var2.setShowZero(false);
            v61Var2.setEnabled(true);
            v61Var2.i(ki6.M0(2131744003, null), z, true);
            int i5 = cib.W1;
            deb S1 = gj7.w1(cibVar.a).S1();
            if (!S1.O) {
                while (true) {
                    xo6 xo6Var = this.b;
                    if (i3 >= xo6Var.m()) {
                        break;
                    }
                    long j = xo6Var.j(i3);
                    ((Boolean) xo6Var.n(i3)).getClass();
                    S1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                v61Var2.c(arrayList.size(), z);
            }
            v61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = cib.I0(cibVar.m1, cibVar.n1).size();
            cibVar.o1 = size2;
            v61Var2.i(ki6.M0(2131744004, null), z, true);
            v61Var2.setShowZero(false);
            vhbVar.a(false, z);
            v61Var2.c(size2, z);
            v61Var2.setEnabled(true);
            v61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        boolean z2;
        cib cibVar = this.d0;
        ArrayList arrayList2 = cibVar.C1;
        HashMap hashMap = cibVar.r1;
        ArrayList arrayList3 = cibVar.q1;
        ArrayList arrayList4 = cibVar.p1;
        HashMap hashMap2 = cibVar.n1;
        ArrayList arrayList5 = cibVar.m1;
        int i = this.a;
        HashMap hashMap3 = this.d;
        ArrayList arrayList6 = this.c;
        if (i == 4) {
            arrayList5.clear();
            hashMap2.clear();
            arrayList5.addAll(arrayList6);
            hashMap2.putAll(hashMap3);
        } else if (i == 2) {
            arrayList4.clear();
            arrayList4.addAll(arrayList6);
        } else if (i == 3) {
            arrayList3.clear();
            hashMap.clear();
            arrayList3.addAll(arrayList6);
            hashMap.putAll(hashMap3);
        } else if (i == 0) {
            arrayList2.clear();
            arrayList2.addAll(arrayList6);
        }
        if (this.a == 3 && (cibVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    cibVar.G1 = i2;
                }
            } else {
                this.V = cibVar.G1;
                cibVar.G1 = 3;
            }
        }
        HashSet I0 = cib.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            nhb nhbVar = (nhb) arrayList.get(i3);
            if (nhbVar != null) {
                byte b = nhbVar.i;
                if (b > 0) {
                    if (cibVar.G1 != b) {
                        z3 = false;
                    }
                    nhbVar.k = z3;
                    nhbVar.l = false;
                } else {
                    qzc qzcVar = nhbVar.g;
                    if (qzcVar != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(qzcVar.id));
                        nhbVar.k = contains;
                        if (contains || !I0.contains(Long.valueOf(nhbVar.g.id))) {
                            z3 = false;
                        }
                        nhbVar.l = z3;
                    } else {
                        tub tubVar = nhbVar.h;
                        if (tubVar != null) {
                            nhbVar.k = hashMap3.containsKey(Long.valueOf(tubVar.id));
                            nhbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            kf9 kf9Var = this.f;
            if (i4 < kf9Var.getChildCount()) {
                View childAt = kf9Var.getChildAt(i4);
                if ((childAt instanceof bib) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                    nhb nhbVar2 = (nhb) arrayList.get(U);
                    bib bibVar = (bib) childAt;
                    if (!nhbVar2.k && !nhbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    bibVar.c(z2, z);
                    tub tubVar2 = nhbVar2.h;
                    float f = 1.0f;
                    if (tubVar2 != null) {
                        if (cibVar.F0(tubVar2) > 200) {
                            f = 0.3f;
                        }
                        bibVar.b(z, f);
                    } else {
                        if (nhbVar2.l && !nhbVar2.k) {
                            f = 0.5f;
                        }
                        bibVar.b(z, f);
                    }
                }
                i4++;
            } else {
                i(z);
                return;
            }
        }
    }

    public final void h(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xhb.h(boolean):void");
    }

    public final void i(boolean z) {
        id5 id5Var = this.H;
        if (id5Var == null) {
            return;
        }
        if (cib.I0(this.c, this.d).size() > 0) {
            id5Var.a(ki6.M0(2131743079, null), new qhb(this, (byte) 0));
        } else if (z) {
            id5Var.setRightText(null);
        } else {
            ck ckVar = id5Var.b;
            ckVar.c(null, false, true);
            ckVar.setOnClickListener(null);
            ckVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        rhb rhbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object O0;
        HashSet I0 = cib.I0(this.c, this.d);
        int i = this.a;
        cib cibVar = this.d0;
        if (i == 3) {
            cibVar.s1 = I0.size();
        } else if (i == 4) {
            cibVar.o1 = I0.size();
        }
        gj7 w1 = gj7.w1(cibVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            rhbVar = this.y;
            ArrayList arrayList4 = rhbVar.e;
            arrayList = rhbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            pj5 pj5Var = (pj5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(pj5Var.getUid()))) {
                arrayList2.add(pj5Var);
            }
            i2++;
        }
        Iterator it = I0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (((pj5) arrayList.get(i3)).getUid() != longValue) {
                        i3++;
                    }
                } else {
                    if (longValue >= 0) {
                        O0 = w1.b2(l);
                    } else {
                        O0 = w1.O0(l);
                    }
                    Object obj = O0;
                    if (obj != null) {
                        pj5 pj5Var2 = new pj5(getContext(), obj, null, true, cibVar.K0);
                        pj5Var2.setOnClickListener(this);
                        arrayList3.add(pj5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        dba dbaVar = rhbVar.d;
        ArrayList arrayList5 = dbaVar.e;
        ArrayList arrayList6 = dbaVar.d;
        ArrayList arrayList7 = dbaVar.f;
        zhb zhbVar = (zhb) dbaVar.n;
        zhbVar.L = true;
        ArrayList arrayList8 = zhbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = dbaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((pj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        dbaVar.c();
        if (z) {
            dbaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            dbaVar.b = animatorSet;
            animatorSet.addListener(new yhb(dbaVar, arrayList2, (byte) 0));
            arrayList7.clear();
            arrayList6.clear();
            arrayList5.clear();
            int i5 = 0;
            while (true) {
                int size = arrayList2.size();
                property = View.ALPHA;
                property2 = View.SCALE_Y;
                property3 = View.SCALE_X;
                if (i5 >= size) {
                    break;
                }
                pj5 pj5Var3 = (pj5) arrayList2.get(i5);
                arrayList5.add(pj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                pj5 pj5Var4 = (pj5) arrayList3.get(i6);
                arrayList6.add(pj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(pj5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                dbaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            dbaVar.b = null;
            dbaVar.c = false;
            zhbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            dbaVar.addView((View) arrayList3.get(i8));
        }
        dbaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        float f = 1.0f;
        rhb rhbVar = this.y;
        if (!z && !this.b0 && getTranslationX() == 0.0f) {
            if (!this.R || Math.abs(this.S - c) > 1.0f) {
                this.R = true;
                ValueAnimator valueAnimator = this.T;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.T = null;
                }
                float translationY = rhbVar.getTranslationY();
                this.S = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.T = ofFloat;
                ofFloat.addUpdateListener(new ogb(this, (byte) 2));
                this.T.addListener(new jxa(this, (byte) 10));
                this.T.setInterpolator(new LinearInterpolator());
                this.T.setDuration(180L);
                this.T.start();
            }
        } else {
            this.R = false;
            ValueAnimator valueAnimator2 = this.T;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.T = null;
            }
            rhbVar.setTranslationY(c);
        }
        boolean z3 = this.J;
        v78 v78Var = this.I;
        if (!z3) {
            v78Var.setVisibility(8);
            return;
        }
        v78Var.setVisibility(0);
        float f2 = -v78Var.getHeight();
        int i = 0;
        while (true) {
            kf9 kf9Var = this.f;
            if (i < kf9Var.getChildCount()) {
                View childAt = kf9Var.getChildAt(i);
                if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                    f2 = this.e.getPaddingTop() + childAt.getY();
                    break;
                }
                i++;
            } else {
                z2 = true;
                break;
            }
        }
        if (this.U != z2) {
            this.U = z2;
            ff0 ff0Var = (ff0) v78Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            ff0Var.c(true, f);
        }
        v78Var.setTranslationY(Math.max(nm.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = cib.W1;
        yv7.f(this.d0.a).b(this, yv7.V);
    }

    @Override
    public final void onClick(View view) {
        rhb rhbVar = this.y;
        if (!rhbVar.e.contains(view)) {
            return;
        }
        pj5 pj5Var = (pj5) view;
        if (pj5Var.H) {
            rhbVar.f = null;
            dba dbaVar = rhbVar.d;
            zhb zhbVar = (zhb) dbaVar.n;
            zhbVar.L = true;
            zhbVar.e.remove(pj5Var);
            pj5Var.setOnClickListener(null);
            dbaVar.c();
            dbaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            dbaVar.b = animatorSet;
            animatorSet.addListener(new e98((Object) dbaVar, (Object) pj5Var, (byte) 21));
            ArrayList arrayList = dbaVar.h;
            arrayList.clear();
            arrayList.add(pj5Var);
            ArrayList arrayList2 = dbaVar.d;
            arrayList2.clear();
            dbaVar.e.clear();
            arrayList2.add(pj5Var);
            ArrayList arrayList3 = dbaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(pj5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(pj5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(pj5Var, View.ALPHA, 1.0f, 0.0f));
            dbaVar.requestLayout();
            long uid = pj5Var.getUid();
            Iterator it = this.d.entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                ArrayList arrayList4 = this.c;
                if (hasNext) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((ArrayList) entry.getValue()).contains(Long.valueOf(uid))) {
                        it.remove();
                        arrayList4.addAll((Collection) entry.getValue());
                        arrayList4.remove(Long.valueOf(uid));
                    }
                } else {
                    arrayList4.remove(Long.valueOf(uid));
                    g(true);
                    f(true);
                    return;
                }
            }
        } else {
            pj5 pj5Var2 = rhbVar.f;
            if (pj5Var2 != null) {
                pj5Var2.a();
                rhbVar.f = null;
            }
            rhbVar.f = pj5Var;
            pj5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = cib.W1;
        yv7.f(this.d0.a).n(this, yv7.V);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        float f;
        float f2;
        int i3 = cib.W1;
        cib cibVar = this.d0;
        int i4 = cibVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        int i5 = nm.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = nm.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.c0;
        boolean z2 = cibVar.d;
        vhb vhbVar = this.r;
        kf9 kf9Var = this.f;
        if (z != z2) {
            float c = c();
            if (cibVar.d && c + Math.min(nm.M(150.0f), this.y.O) > kf9Var.getPaddingTop()) {
                vb6 vb6Var = new vb6(getContext(), 2, 0.7f);
                vb6Var.a = 1;
                vb6Var.p = -nm.M(56.0f);
                this.h.v0(vb6Var);
            }
            int i6 = this.a;
            boolean z3 = cibVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.a0;
                } else {
                    f2 = 0.0f;
                }
                vhbVar.setTranslationY(f2);
                if (cibVar.d) {
                    f3 = this.a0;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.a0;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = vhbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    vhbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                vhbVar.d = ofFloat;
                ofFloat.addUpdateListener(new uhb(vhbVar, (byte) 1));
                vhbVar.d.addListener(new jxa(vhbVar, (byte) 11));
                vhbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = vhbVar.d;
                h63 h63Var = ib.w;
                valueAnimator2.setInterpolator(h63Var);
                vhbVar.d.start();
                boolean z4 = cibVar.d;
                int i8 = this.a0;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(h63Var).withEndAction(new ohb(this, (byte) 0)).start();
            }
            this.c0 = cibVar.d;
        }
        kf9Var.setPadding(0, 0, 0, vhbVar.getMeasuredHeight());
    }
}
