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
public final class vz2 extends zy0 implements z94 {
    public static final int i2 = 0;
    public final aa4 O1;
    public final qm0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public oec U1;
    public final o51 V1;
    public final t8 W1;
    public final uo0 X1;
    public final us4 Y1;
    public final n85 Z1;
    public final HashMap a2;
    public red b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public ag5 h2;

    public vz2(Context context, ysb ysbVar) {
        super(ysbVar, context, true);
        String country;
        q53 q53Var = q53.h;
        this.O1 = new aa4(3, this, q53Var, 350L);
        this.P1 = new qm0(4, this, q53Var, 320L, false);
        this.Q1 = new HashMap();
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.a2 = new HashMap();
        this.g2 = new Rect();
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.r1 = false;
        this.d2 = fg7.s1(this.a).l4.S.f();
        gl.T(getWindow());
        tb9 tb9Var = this.j1;
        int i = this.s0;
        tb9Var.setPadding(i, 0, i, gl.M(68.0f) + gl.n);
        this.j1.setClipToPadding(false);
        this.j1.j(new tp2(this, (byte) 4));
        this.j1.setOnItemClickListener(new sz2(this, ysbVar, context));
        o51 o51Var = new o51(ysbVar, context, true);
        this.V1 = o51Var;
        o51Var.f();
        o51Var.setCountFilled(true);
        o51Var.setText(ve6.M0(2131745666, null));
        o51Var.setOnClickListener(new pz2(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.W1 = t8Var;
        aub.X(t8Var, ctb.Ji, ysbVar);
        t8Var.setText(ve6.M0(2131745666, null));
        t8Var.setTypeface(gl.o());
        t8Var.setTextSize(1, 14.0f);
        t8Var.setGravity(17);
        t8Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        t8Var.setVisibility(8);
        f4f.a(t8Var);
        this.k1.x().addView(t8Var, uxe.t(-2, 48, 16, 12, 0, 12, 0));
        t8Var.setOnClickListener(new pz2(this, (byte) 1));
        qs4 qs4Var = new qs4(context, ysbVar);
        String M0 = ve6.M0(2131746846, null);
        l7 l7Var = qs4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new b7(this, (byte) 16));
        us4 us4Var = new us4(context, this.a);
        this.Y1 = us4Var;
        us4Var.setDelegate(new qz2(this));
        uo0 uo0Var = new uo0(this, ysbVar, context);
        this.X1 = uo0Var;
        int i3 = this.s0;
        uo0Var.setPadding(i3, 0, i3, 0);
        uo0Var.addView(qs4Var, uxe.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        uo0Var.addView(us4Var, uxe.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        n85 n85Var = new n85(18, ysbVar, context);
        this.Z1 = n85Var;
        n85Var.setTranslationY(gl.M(48.0f));
        n85Var.b(ve6.M0(2131745530, null), ve6.M0(2131751414, null), new pz2(this, (byte) 2));
        uo0Var.addView(n85Var, uxe.e(-1, 32, 48));
        this.b.addView(uo0Var, uxe.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(10.0f) + this.s0, gl.M(10.0f), gl.M(10.0f) + this.s0, gl.M(10.0f) + gl.n);
        frameLayout.addView(o51Var, uxe.c(48.0f, -1));
        this.b.addView(frameLayout, uxe.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-gl.n) - gl.M(68.0f));
        this.b.addView(frameLayout2, uxe.e(-1, 150, 80));
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53Var);
        fd3Var.C = false;
        fd3Var.m = false;
        this.j1.setItemAnimator(fd3Var);
        this.j1.i(new tz2(this, ysbVar));
        wf2 wf2Var = new wf2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(bgc.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (ve6.D0().B != null) {
            country = ve6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new xe(wf2Var, (byte) 5));
        px0 px0Var = this.c;
        qz2 qz2Var = new qz2(this);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(px0Var, qz2Var);
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(tb9Var, getContext(), this.a, 0, true, new o92(this, (byte) 13), this.H0);
        this.U1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        return ve6.M0(2131753273, null);
    }

    public final void T0() {
        boolean z;
        int M = gl.M(56.0f) + a.getCurrentActionBarHeight() + gl.m + ((int) this.O1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - gl.n) - gl.M(34.0f);
        Rect rect = this.g2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        tb9 tb9Var = this.j1;
        tb9Var.setClipBounds(rect);
        if (z) {
            tb9Var.invalidate();
        }
    }

    public final void U0() {
        tb9 tb9Var;
        float f = gl.q.y;
        int i = 0;
        while (true) {
            tb9Var = this.j1;
            if (i >= tb9Var.getChildCount()) {
                break;
            }
            View childAt = tb9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + gl.m, f + gl.M(8.0f));
        uo0 uo0Var = this.X1;
        if (uo0Var.getTranslationY() != max) {
            uo0Var.setTranslationY(max);
            tb9Var.invalidate();
        }
    }

    public final void V0(Pair pair) {
        HashMap hashMap = this.Q1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.R1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new rz2(this, (byte) 0));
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
                    ag5 ag5Var = new ag5(getContext(), tL_help_country);
                    ag5Var.setOnClickListener(new pz2(this, (byte) 3));
                    this.Y1.a(ag5Var);
                    hashMap2.put(tL_help_country.iso2, ag5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        ag5 ag5Var = (ag5) view;
        if (ag5Var.E) {
            this.h2 = null;
            this.Y1.c(ag5Var);
            String countryIso2 = ag5Var.getCountryIso2();
            HashMap hashMap = this.a2;
            hashMap.remove(countryIso2);
            this.V1.c(hashMap.size(), true);
            this.U1.O(true);
            return;
        }
        ag5 ag5Var2 = this.h2;
        if (ag5Var2 != null) {
            ag5Var2.a();
        }
        this.h2 = ag5Var;
        ag5Var.b();
    }

    @Override
    public final void Y() {
        T0();
        U0();
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 3) {
            T0();
            this.Z1.setTranslationY(gl.M(48.0f) + f);
            this.X1.invalidate();
        } else if (i == 4) {
            yr4.d(this.W1, f);
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
