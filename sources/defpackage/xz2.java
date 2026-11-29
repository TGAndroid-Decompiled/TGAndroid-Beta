package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class xz2 extends nz0 implements v94 {
    public static final int m2 = 0;
    public final w94 S1;
    public final fn0 T1;
    public final HashMap U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public String X1;
    public ncc Y1;
    public final c61 Z1;
    public final t8 a2;
    public final jp0 b2;
    public final xr4 c2;
    public final h75 d2;
    public final HashMap e2;
    public p15 f2;
    public int g2;
    public final int h2;
    public final FrameLayout i2;
    public HashSet j2;
    public final Rect k2;
    public te5 l2;

    public xz2(Context context, wqb wqbVar) {
        super(wqbVar, context, true);
        String country;
        r53 r53Var = r53.h;
        this.S1 = new w94(3, this, r53Var, 350L);
        this.T1 = new fn0(4, this, r53Var, 320L, false);
        this.U1 = new HashMap();
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.e2 = new HashMap();
        this.k2 = new Rect();
        this.x = true;
        this.n = false;
        this.F1 = false;
        this.v1 = false;
        this.h2 = ye7.t1(this.a).m4.S.f();
        hm.S(getWindow());
        u99 u99Var = this.n1;
        int i = this.u0;
        u99Var.setPadding(i, 0, i, hm.L(68.0f) + hm.n);
        this.n1.setClipToPadding(false);
        this.n1.j(new wp2(this, (byte) 4));
        this.n1.setOnItemClickListener(new uz2(this, wqbVar, context));
        c61 c61Var = new c61(wqbVar, context, true);
        this.Z1 = c61Var;
        c61Var.f();
        c61Var.setCountFilled(true);
        c61Var.setText(nd6.M0(2131745642, null));
        c61Var.setOnClickListener(new rz2(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.a2 = t8Var;
        asb.X(t8Var, brb.Ji, wqbVar);
        t8Var.setText(nd6.M0(2131745642, null));
        t8Var.setTypeface(hm.o());
        t8Var.setTextSize(1, 14.0f);
        t8Var.setGravity(17);
        t8Var.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        t8Var.setVisibility(8);
        s1f.a(t8Var);
        this.o1.u().addView(t8Var, dve.t(-2, 48, 16, 12, 0, 12, 0));
        t8Var.setOnClickListener(new rz2(this, (byte) 1));
        tr4 tr4Var = new tr4(context, wqbVar);
        String M0 = nd6.M0(2131746822, null);
        l7 l7Var = tr4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new b7(this, (byte) 17));
        xr4 xr4Var = new xr4(context, this.a);
        this.c2 = xr4Var;
        xr4Var.setDelegate(new sz2(this));
        jp0 jp0Var = new jp0(this, wqbVar, context);
        this.b2 = jp0Var;
        int i2 = this.u0;
        jp0Var.setPadding(i2, 0, i2, 0);
        jp0Var.addView(tr4Var, dve.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        jp0Var.addView(xr4Var, dve.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        h75 h75Var = new h75(18, wqbVar, context);
        this.d2 = h75Var;
        h75Var.setTranslationY(hm.L(48.0f));
        h75Var.b(nd6.M0(2131745506, null), nd6.M0(2131751390, null), new rz2(this, (byte) 2));
        jp0Var.addView(h75Var, dve.e(-1, 32, 48));
        this.b.addView(jp0Var, dve.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(hm.L(10.0f) + this.u0, hm.L(10.0f), hm.L(10.0f) + this.u0, hm.L(10.0f) + hm.n);
        frameLayout.addView(c61Var, dve.c(48.0f, -1));
        this.b.addView(frameLayout, dve.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.i2 = frameLayout2;
        frameLayout2.setTranslationY((-hm.n) - hm.L(68.0f));
        this.b.addView(frameLayout2, dve.e(-1, 150, 80));
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53Var);
        hd3Var.C = false;
        hd3Var.m = false;
        this.n1.setItemAnimator(hd3Var);
        this.n1.i(new vz2(this, wqbVar));
        zf2 zf2Var = new zf2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aec.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (nd6.D0().B != null) {
            country = nd6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new zf(zf2Var, (byte) 5));
        dy0 dy0Var = this.c;
        sz2 sz2Var = new sz2(this);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(dy0Var, sz2Var);
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 3) {
            Z0();
            this.d2.setTranslationY(hm.L(48.0f) + f);
            this.b2.invalidate();
        } else if (i == 4) {
            br4.d(this.a2, f);
        }
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new q92(this, (byte) 13), this.J0);
        this.Y1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131753249, null);
    }

    public final void Z0() {
        boolean z;
        int L = hm.L(56.0f) + a.getCurrentActionBarHeight() + hm.m + ((int) this.S1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - hm.n) - hm.L(34.0f);
        Rect rect = this.k2;
        if (rect.top == L && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, L, this.b.getMeasuredWidth(), measuredHeight);
        u99 u99Var = this.n1;
        u99Var.setClipBounds(rect);
        if (z) {
            u99Var.invalidate();
        }
    }

    public final void a1() {
        u99 u99Var;
        float f = hm.q.y;
        int i = 0;
        while (true) {
            u99Var = this.n1;
            if (i >= u99Var.getChildCount()) {
                break;
            }
            View childAt = u99Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + hm.m, f + hm.L(8.0f));
        jp0 jp0Var = this.b2;
        if (jp0Var.getTranslationY() != max) {
            jp0Var.setTranslationY(max);
            u99Var.invalidate();
        }
    }

    public final void b1(Pair pair) {
        HashMap hashMap = this.U1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.V1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new tz2(this, (byte) 0));
        HashSet hashSet = this.j2;
        HashMap hashMap2 = this.e2;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        for (TLRPC.TL_help_country tL_help_country : (List) hashMap.get((String) obj)) {
                            if (TextUtils.equals(str, tL_help_country.iso2)) {
                                break;
                            }
                        }
                    } else {
                        tL_help_country = null;
                        break;
                    }
                }
                if (tL_help_country != null) {
                    te5 te5Var = new te5(getContext(), tL_help_country);
                    te5Var.setOnClickListener(new rz2(this, (byte) 3));
                    this.c2.a(te5Var);
                    hashMap2.put(tL_help_country.iso2, te5Var);
                }
            }
        }
        this.Y1.O(true);
        this.Z1.c(hashMap2.size(), true);
    }

    @Override
    public final void c0() {
        Z0();
        a1();
    }

    public final void c1(View view) {
        te5 te5Var = (te5) view;
        if (te5Var.E) {
            this.l2 = null;
            this.c2.c(te5Var);
            String countryIso2 = te5Var.getCountryIso2();
            HashMap hashMap = this.e2;
            hashMap.remove(countryIso2);
            this.Z1.c(hashMap.size(), true);
            this.Y1.O(true);
            return;
        }
        te5 te5Var2 = this.l2;
        if (te5Var2 != null) {
            te5Var2.a();
        }
        this.l2 = te5Var;
        te5Var.b();
    }

    @Override
    public final void X(float f, int i) {
    }
}
