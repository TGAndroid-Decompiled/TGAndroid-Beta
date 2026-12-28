package defpackage;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class waa extends d01 {
    public final v61 R1;
    public final vaa S1;
    public final id5 T1;
    public final zaa U1;
    public final Paint V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final HashSet Y1;
    public final HashSet Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final HashMap c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final LinkedHashMap f2;
    public final sn g2;
    public String h2;
    public oaa i2;
    public int j2;
    public final tub k2;
    public byte l2;
    public yo0 m2;
    public int n2;
    public w37 o2;
    public final uaa p2;

    public waa(e eVar, long j) {
        super(eVar, false);
        this.V1 = new Paint(1);
        this.W1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.X1 = arrayList;
        this.Y1 = new HashSet();
        this.Z1 = new HashSet();
        this.a2 = new ArrayList();
        this.b2 = new ArrayList();
        this.c2 = new HashMap();
        this.d2 = new ArrayList();
        this.e2 = new ArrayList();
        this.f2 = new LinkedHashMap();
        this.j2 = nm.M(134.0f);
        this.p2 = new uaa(this, (byte) 0);
        this.v0 = 0;
        this.k2 = gj7.w1(this.a).O0(Long.valueOf(-j));
        ((ViewGroup) this.n1.getParent()).removeView(this.n1);
        ViewGroup viewGroup = this.b;
        h63 h63Var = h63.h;
        this.g2 = new sn(viewGroup, 0L, 350L, h63Var);
        zaa zaaVar = new zaa(getContext(), this.K0);
        this.U1 = zaaVar;
        zaaVar.setOnCloseClickListener(new paa(this, (byte) 7));
        zaaVar.setText(F0());
        zaaVar.setCloseImageVisible(true);
        zaaVar.f.c(false, 0.0f);
        vaa vaaVar = new vaa(this, getContext(), this.K0);
        this.S1 = vaaVar;
        int i = aje.b5;
        cke.h(i, this.K0, vaaVar);
        vaaVar.setOnSearchTextChange(new raa(this, (byte) 0));
        this.T1 = new id5(getContext(), this.K0);
        f1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.v0;
        viewGroup2.addView(zaaVar, nqh.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.v0;
        viewGroup3.addView(vaaVar, nqh.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ys0 ys0Var = new ys0(getContext(), this.K0, (kf9) null);
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(10.0f));
        cke.h(i, this.K0, ys0Var);
        v61 v61Var = new v61(this.K0, getContext(), true);
        this.R1 = v61Var;
        v61Var.setOnClickListener(new qaa(this, (byte) 1));
        ys0Var.addView(v61Var, nqh.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.v0;
        viewGroup4.addView(ys0Var, nqh.f(-2.0f, -1, 87, i4, 0, i4, 0));
        oaa oaaVar = this.i2;
        kf9 kf9Var = this.m1;
        oaaVar.n = arrayList;
        oaaVar.f = kf9Var;
        int i5 = this.v0;
        kf9Var.setPadding(i5, 0, i5, nm.M(60.0f));
        this.m1.l(new rc7(this, (byte) 25));
        this.m1.setOnItemClickListener(new saa(this, (byte) 0));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63Var);
        qe3Var.C = false;
        qe3Var.m = false;
        this.m1.setItemAnimator(qe3Var);
        this.m1.i(new ws(this, (byte) 13));
        e1(false, true);
        W0(1, null, true);
        W0(3, null, true);
    }

    public static boolean X0(t8d t8dVar, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (vs8.B(t8dVar)) {
                String lowerCase = nm.N3(t8dVar.default_name).toLowerCase();
                if (!lowerCase.startsWith(str) && !g59.s(" ", str, lowerCase)) {
                    String lowerCase2 = nm.N3(t8dVar.iso2).toLowerCase();
                    if (lowerCase2.startsWith(str) || g59.s(" ", str, lowerCase2)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void C() {
        super.C();
        nm.r(this.p2);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        oaa oaaVar = new oaa(this.K0, getContext(), true);
        this.i2 = oaaVar;
        return oaaVar;
    }

    @Override
    public final CharSequence F0() {
        byte b = this.l2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    return "";
                }
                return ki6.M0(2131753243, null);
            }
            return ki6.M0(2131753558, null);
        }
        return ki6.M0(2131749369, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        vaa vaaVar;
        boolean z;
        this.n2 = i;
        zaa zaaVar = this.U1;
        zaaVar.setTranslationY(Math.max(i, (((zaaVar.getMeasuredHeight() - nm.m) - nm.M(40.0f)) / 2.0f) + nm.m));
        float translationY = zaaVar.getTranslationY() + zaaVar.getMeasuredHeight();
        this.S1.setTranslationY(translationY);
        this.m1.setTranslationY((vaaVar.getMeasuredHeight() + zaaVar.getMeasuredHeight()) - nm.M(16.0f));
        int u0 = aje.u0(aje.b5, this.K0);
        Paint paint = this.V1;
        paint.setColor(u0);
        int max = Math.max(0, i);
        if (max < nm.m) {
            z = true;
        } else {
            z = false;
        }
        sn snVar = this.g2;
        int Y1 = nm.Y1(snVar.e(z), max, 0);
        RectF rectF = nm.P;
        rectF.set(this.v0, Y1, this.b.getWidth() - this.v0, nm.M(14.0f) + this.b.getHeight());
        float M = (1.0f - snVar.c) * nm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.h2)) {
            this.h2 = null;
            this.S1.setText("");
            nm.r(this.p2);
            ArrayList arrayList = this.a2;
            arrayList.clear();
            arrayList.addAll(mp0.f(this.k2.id));
            e1(false, false);
            e1(true, true);
        }
    }

    public final void V0(boolean z, Pair pair) {
        if (z) {
            HashMap hashMap = this.c2;
            hashMap.putAll((Map) pair.first);
            this.d2.addAll((Collection) pair.second);
            Map.EL.forEach(hashMap, new i03(this, (byte) 1));
        }
        if (this.l2 == 3) {
            e1(true, true);
            a1(true);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        d1(false, true);
    }

    public final void W0(int i, String str, boolean z) {
        oub oubVar;
        String country;
        tub tubVar = this.k2;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                taa taaVar = new taa(this, z, (byte) 1);
                ?? connectionsManager = ConnectionsManager.getInstance(b6f.w0);
                ?? tLMethod = new TLMethod();
                if (ki6.D0().B != null) {
                    country = ki6.D0().B.c();
                } else {
                    country = Locale.getDefault().getCountry();
                }
                tLMethod.lang_code = country;
                connectionsManager.sendRequest(tLMethod, new fg(taaVar, (byte) 4));
                return;
            }
            long j = tubVar.id;
            raa raaVar = new raa(this, (byte) 1);
            gj7 w1 = gj7.w1(b6f.w0);
            ?? connectionsManager2 = ConnectionsManager.getInstance(b6f.w0);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.q = str;
            tLMethod2.limit = 50;
            connectionsManager2.sendRequest(tLMethod2, new xe7(w1, j, raaVar, (byte) 1));
            return;
        }
        long j2 = tubVar.id;
        taa taaVar2 = new taa(this, z, (byte) 0);
        gj7 w12 = gj7.w1(b6f.w0);
        ?? connectionsManager3 = ConnectionsManager.getInstance(b6f.w0);
        ?? tLMethod3 = new TLMethod();
        tLMethod3.channel = w12.j1(j2);
        if (str == null) {
            oubVar = new oub((byte) 3);
        } else {
            oubVar = new TLObject();
        }
        tLMethod3.filter = oubVar;
        if (str == null) {
            str = "";
        }
        oubVar.q = str;
        tLMethod3.offset = 0;
        tLMethod3.limit = 50;
        connectionsManager3.sendRequest(tLMethod3, new wm(w12, taaVar2, (byte) 2));
    }

    public final void Y0(int i, ArrayList arrayList) {
        long j;
        this.l2 = i;
        this.h2 = null;
        HashSet hashSet = this.Z1;
        hashSet.clear();
        HashSet hashSet2 = this.Y1;
        hashSet2.clear();
        ArrayList arrayList2 = this.a2;
        arrayList2.clear();
        LinkedHashMap linkedHashMap = this.f2;
        linkedHashMap.clear();
        if (i != 1) {
            if (i == 2) {
                arrayList2.addAll(mp0.f(this.k2.id));
            }
        } else {
            arrayList2.addAll(this.b2);
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof v5c) {
                    j = -((v5c) tLObject).chat_id;
                } else {
                    j = 0;
                }
                if (tLObject instanceof r5c) {
                    j = -((r5c) tLObject).channel_id;
                }
                if (tLObject instanceof tub) {
                    j = -((tub) tLObject).id;
                }
                if (tLObject instanceof qzc) {
                    j = ((qzc) tLObject).id;
                }
                if (tLObject instanceof t8d) {
                    j = ((t8d) tLObject).default_name.hashCode();
                }
                hashSet2.add(Long.valueOf(j));
                linkedHashMap.put(Long.valueOf(j), tLObject);
            }
        }
        hashSet.addAll(hashSet2);
        vaa vaaVar = this.S1;
        vaaVar.setText("");
        vaaVar.d.b(false);
        vaaVar.b(false, hashSet2, new paa(this, (byte) 5), this.e2);
        f1();
        e1(false, true);
        this.U1.setText(F0());
        c1(false);
        a1(false);
    }

    public final void Z0(boolean z) {
        bp0 bp0Var;
        HashSet hashSet = this.Y1;
        if (hashSet.size() != 0 || z) {
            byte b = this.l2;
            LinkedHashMap linkedHashMap = this.f2;
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = this.e2;
                        int size = arrayList2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            t8d t8dVar = (t8d) obj;
                            if (hashSet.contains(Long.valueOf(t8dVar.default_name.hashCode()))) {
                                arrayList.add(t8dVar);
                            }
                        }
                        w37 w37Var = this.o2;
                        if (w37Var != null) {
                            ((bp0) w37Var.d).k1.E(0);
                            yp0 yp0Var = (yp0) w37Var.b;
                            ArrayList arrayList3 = yp0Var.Y1;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            yp0Var.b1(false, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                for (TLObject tLObject : linkedHashMap.values()) {
                    if (tLObject instanceof tub) {
                        tub tubVar = (tub) tLObject;
                        if (hashSet.contains(Long.valueOf(-tubVar.id))) {
                            arrayList4.add(tubVar);
                        }
                    }
                }
                w37 w37Var2 = this.o2;
                if (w37Var2 != null) {
                    ((bp0) w37Var2.d).k1.E(0);
                    yp0 yp0Var2 = (yp0) w37Var2.b;
                    ArrayList arrayList5 = yp0Var2.W1;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    yp0Var2.b1(!bp0Var.d, true);
                    return;
                }
                return;
            }
            ArrayList arrayList6 = new ArrayList();
            for (TLObject tLObject2 : linkedHashMap.values()) {
                if (tLObject2 instanceof qzc) {
                    qzc qzcVar = (qzc) tLObject2;
                    if (hashSet.contains(Long.valueOf(qzcVar.id))) {
                        arrayList6.add(qzcVar);
                    }
                }
            }
            w37 w37Var3 = this.o2;
            if (w37Var3 != null) {
                ((bp0) w37Var3.d).k1.E(0);
                yp0 yp0Var3 = (yp0) w37Var3.b;
                ArrayList arrayList7 = yp0Var3.X1;
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                if (arrayList6.isEmpty()) {
                    int i2 = np0.w;
                    yp0Var3.c2 = 0;
                } else {
                    int i3 = np0.w;
                    yp0Var3.c2 = 1;
                }
                yp0Var3.h2 = 0;
                yp0Var3.b1(false, true);
                yp0Var3.a1(true);
                yp0Var3.S0();
            }
        }
    }

    public final void a1(boolean z) {
        kf9 kf9Var = this.m1;
        if (z) {
            vb6 vb6Var = new vb6(getContext(), 2, 0.6f);
            vb6Var.a = 1;
            vb6Var.p = nm.M(38.0f);
            kf9Var.getLayoutManager().v0(vb6Var);
            return;
        }
        kf9Var.B0(0);
    }

    public final void b1() {
        String M0;
        byte b = this.l2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    M0 = "";
                } else {
                    M0 = ki6.G((int) mp0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]);
                }
            } else {
                M0 = ki6.G((int) mp0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]);
            }
        } else {
            M0 = ki6.M0(2131753227, null);
        }
        w37 w37Var = this.o2;
        if (w37Var != null) {
            new u41(((bp0) w37Var.d).c, (wie) w37Var.c).Q(2131623982, 36, M0).k(true);
        }
    }

    public final void c1(boolean z) {
        String M0;
        v61 v61Var = this.R1;
        boolean z2 = false;
        v61Var.setShowZero(false);
        byte b = this.l2;
        if (b != 1) {
            if (b != 2 && b != 3) {
                M0 = "";
            } else {
                M0 = ki6.M0(2131745508, null);
            }
        } else {
            M0 = ki6.M0(2131753244, null);
        }
        v61Var.i(M0, z, true);
        HashSet hashSet = this.Y1;
        v61Var.c(hashSet.size(), z);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        v61Var.setEnabled(z2);
    }

    public final void d1(boolean z, boolean z2) {
        int i;
        oaa oaaVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.l2 == 1) {
            String M0 = ki6.M0(2131749211, null);
            naa naaVar = new naa(9, false);
            naaVar.h = (byte) 1;
            naaVar.i = 2131231886;
            naaVar.f = M0;
            arrayList2.add(naaVar);
        }
        naa naaVar2 = new naa(10, false);
        id5 id5Var = this.T1;
        naaVar2.p = id5Var;
        arrayList2.add(naaVar2);
        byte b = this.l2;
        HashSet hashSet = this.Y1;
        if (b == 3) {
            ArrayList arrayList3 = this.d2;
            int size = arrayList3.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                String str = (String) obj;
                ArrayList arrayList4 = new ArrayList();
                for (t8d t8dVar : (List) this.c2.get(str)) {
                    if (TextUtils.isEmpty(this.h2) || X0(t8dVar, nm.N3(this.h2).toLowerCase())) {
                        i += nm.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(t8dVar.default_name.hashCode()));
                        naa naaVar3 = new naa(6, true);
                        naaVar3.e = t8dVar;
                        naaVar3.j = contains;
                        arrayList4.add(naaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    String upperCase = str.toUpperCase();
                    naa naaVar4 = new naa(7, false);
                    naaVar4.f = upperCase;
                    arrayList2.add(naaVar4);
                    arrayList2.addAll(arrayList4);
                    i = nm.M(32.0f) + i;
                }
                arrayList3 = arrayList5;
            }
        } else {
            i = 0;
        }
        ArrayList arrayList6 = this.a2;
        int size2 = arrayList6.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            i3++;
            p5c p5cVar = (p5c) obj2;
            i += nm.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(fj3.m(p5cVar)));
            naa naaVar5 = new naa(3, true);
            naaVar5.d = p5cVar;
            naaVar5.c = null;
            naaVar5.j = contains2;
            arrayList2.add(naaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new naa(5, false));
            i += nm.M(150.0f);
        }
        int max = Math.max(0, ((int) (nm.q.y * 0.6f)) - i);
        naa naaVar6 = new naa(-1, false);
        naaVar6.k = max;
        arrayList2.add(naaVar6);
        if (hashSet.size() > 0 && this.l2 != 3) {
            id5Var.a(ki6.M0(2131743079, null), new qaa(this, (byte) 0));
        } else if (z) {
            id5Var.setRightText(null);
        } else {
            ck ckVar = id5Var.b;
            ckVar.c(null, false, true);
            ckVar.setOnClickListener(null);
            ckVar.setVisibility(0);
        }
        if (z2 && (oaaVar = this.i2) != null) {
            if (z) {
                oaaVar.E(arrayList, arrayList2);
            } else {
                oaaVar.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        yo0 yo0Var = this.m2;
        if (yo0Var != null) {
            yo0Var.run();
        }
    }

    public final void e1(boolean z, boolean z2) {
        d1(z, z2);
        int i = 0;
        while (true) {
            kf9 kf9Var = this.m1;
            if (i < kf9Var.getChildCount()) {
                View childAt = kf9Var.getChildAt(i);
                if (childAt instanceof hba) {
                    int U = RecyclerView.U(childAt) - 1;
                    if (U >= 0) {
                        ArrayList arrayList = this.X1;
                        if (U < arrayList.size()) {
                            hba hbaVar = (hba) childAt;
                            hbaVar.c(((naa) arrayList.get(U)).j, z);
                            hbaVar.i(z, 1.0f);
                        }
                    }
                    i++;
                }
                if (childAt instanceof yaa) {
                    yaa yaaVar = (yaa) childAt;
                    yaaVar.c(this.Y1.contains(Long.valueOf(yaaVar.getCountry().default_name.hashCode())), true);
                }
                i++;
            } else {
                c1(z);
                return;
            }
        }
    }

    public final void f1() {
        String str;
        String H;
        byte b = this.l2;
        id5 id5Var = this.T1;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    H = "";
                } else {
                    H = ki6.G((int) mp0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
                    id5Var.setLayerHeight(1);
                }
            } else {
                H = ki6.G((int) mp0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
                id5Var.setLayerHeight(32);
            }
        } else {
            tub tubVar = this.k2;
            if (pe2.V(tubVar)) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            H = ki6.H(',', str, Math.max(0, this.i2.F(tubVar) - 1));
            id5Var.setLayerHeight(32);
        }
        id5Var.setText(H);
    }
}
