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
public final class y03 extends wz0 implements ab4 {
    public static final int i2 = 0;
    public final bb4 O1;
    public final nn0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public bic U1;
    public final l61 V1;
    public final v8 W1;
    public final rp0 X1;
    public final fu4 Y1;
    public final bb5 Z1;
    public final HashMap a2;
    public oo6 b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public mi5 h2;

    public y03(Context context, iwb iwbVar) {
        super(iwbVar, context, true);
        String country;
        t63 t63Var = t63.h;
        this.O1 = new bb4(3, this, t63Var, 350L);
        this.P1 = new nn0(4, this, t63Var, 320L, false);
        this.Q1 = new HashMap();
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.a2 = new HashMap();
        this.g2 = new Rect();
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.r1 = false;
        this.d2 = xi7.s1(this.a).n4.U.f();
        bm.T(getWindow());
        hf9 hf9Var = this.j1;
        int i = this.s0;
        hf9Var.setPadding(i, 0, i, bm.M(68.0f) + bm.n);
        this.j1.setClipToPadding(false);
        this.j1.j(new qq2(this, (byte) 4));
        this.j1.setOnItemClickListener(new v03(this, iwbVar, context));
        l61 l61Var = new l61(iwbVar, context, true);
        this.V1 = l61Var;
        l61Var.f();
        l61Var.setCountFilled(true);
        l61Var.setText(kh6.M0(2131745610, null));
        l61Var.setOnClickListener(new s03(this, (byte) 0));
        v8 v8Var = new v8(this, context);
        this.W1 = v8Var;
        lxb.X(v8Var, nwb.Hi, iwbVar);
        v8Var.setText(kh6.M0(2131745610, null));
        v8Var.setTypeface(bm.o());
        v8Var.setTextSize(1, 14.0f);
        v8Var.setGravity(17);
        v8Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        v8Var.setVisibility(8);
        w7f.a(v8Var);
        this.k1.x().addView(v8Var, k1f.t(-2, 48, 16, 12, 0, 12, 0));
        v8Var.setOnClickListener(new s03(this, (byte) 1));
        bu4 bu4Var = new bu4(context, iwbVar);
        String M0 = kh6.M0(2131746793, null);
        n7 n7Var = bu4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 16));
        fu4 fu4Var = new fu4(context, this.a);
        this.Y1 = fu4Var;
        fu4Var.setDelegate(new t03(this));
        rp0 rp0Var = new rp0(this, iwbVar, context);
        this.X1 = rp0Var;
        int i3 = this.s0;
        rp0Var.setPadding(i3, 0, i3, 0);
        rp0Var.addView(bu4Var, k1f.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        rp0Var.addView(fu4Var, k1f.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        bb5 bb5Var = new bb5(18, iwbVar, context);
        this.Z1 = bb5Var;
        bb5Var.setTranslationY(bm.M(48.0f));
        bb5Var.b(kh6.M0(2131745474, null), kh6.M0(2131751415, null), new s03(this, (byte) 2));
        rp0Var.addView(bb5Var, k1f.e(-1, 32, 48));
        this.b.addView(rp0Var, k1f.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(10.0f) + this.s0, bm.M(10.0f), bm.M(10.0f) + this.s0, bm.M(10.0f) + bm.n);
        frameLayout.addView(l61Var, k1f.c(48.0f, -1));
        this.b.addView(frameLayout, k1f.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-bm.n) - bm.M(68.0f));
        this.b.addView(frameLayout2, k1f.e(-1, 150, 80));
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63Var);
        je3Var.C = false;
        je3Var.m = false;
        this.j1.setItemAnimator(je3Var);
        this.j1.i(new w03(this, iwbVar));
        sg2 sg2Var = new sg2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(njc.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (kh6.D0().B != null) {
            country = kh6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new tf(sg2Var, (byte) 5));
        my0 my0Var = this.c;
        t03 t03Var = new t03(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(my0Var, t03Var);
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, true, new ka2(this, (byte) 13), this.H0);
        this.U1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131753274, null);
    }

    public final void T0() {
        boolean z;
        int M = bm.M(56.0f) + a.getCurrentActionBarHeight() + bm.m + ((int) this.O1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - bm.n) - bm.M(34.0f);
        Rect rect = this.g2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        hf9 hf9Var = this.j1;
        hf9Var.setClipBounds(rect);
        if (z) {
            hf9Var.invalidate();
        }
    }

    public final void U0() {
        hf9 hf9Var;
        float f = bm.q.y;
        int i = 0;
        while (true) {
            hf9Var = this.j1;
            if (i >= hf9Var.getChildCount()) {
                break;
            }
            View childAt = hf9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + bm.m, f + bm.M(8.0f));
        rp0 rp0Var = this.X1;
        if (rp0Var.getTranslationY() != max) {
            rp0Var.setTranslationY(max);
            hf9Var.invalidate();
        }
    }

    public final void V0(Pair pair) {
        HashMap hashMap = this.Q1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.R1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new u03(this, (byte) 0));
        HashSet hashSet = this.f2;
        HashMap hashMap2 = this.a2;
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
                    mi5 mi5Var = new mi5(getContext(), tL_help_country);
                    mi5Var.setOnClickListener(new s03(this, (byte) 3));
                    this.Y1.a(mi5Var);
                    hashMap2.put(tL_help_country.iso2, mi5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        mi5 mi5Var = (mi5) view;
        if (mi5Var.E) {
            this.h2 = null;
            this.Y1.c(mi5Var);
            String countryIso2 = mi5Var.getCountryIso2();
            HashMap hashMap = this.a2;
            hashMap.remove(countryIso2);
            this.V1.c(hashMap.size(), true);
            this.U1.O(true);
            return;
        }
        mi5 mi5Var2 = this.h2;
        if (mi5Var2 != null) {
            mi5Var2.a();
        }
        this.h2 = mi5Var;
        mi5Var.b();
    }

    @Override
    public final void Y() {
        T0();
        U0();
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 3) {
            T0();
            this.Z1.setTranslationY(bm.M(48.0f) + f);
            this.X1.invalidate();
        } else if (i == 4) {
            it4.d(this.W1, f);
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
