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
public final class vz2 extends zy0 implements y94 {
    public static final int i2 = 0;
    public final z94 O1;
    public final qm0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public qec U1;
    public final o51 V1;
    public final t8 W1;
    public final uo0 X1;
    public final ts4 Y1;
    public final m85 Z1;
    public final HashMap a2;
    public sed b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public zf5 h2;

    public vz2(Context context, atb atbVar) {
        super(atbVar, context, true);
        String country;
        q53 q53Var = q53.h;
        this.O1 = new z94(3, this, q53Var, 350L);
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
        ub9 ub9Var = this.j1;
        int i = this.s0;
        ub9Var.setPadding(i, 0, i, gl.M(68.0f) + gl.n);
        this.j1.setClipToPadding(false);
        this.j1.j(new tp2(this, (byte) 4));
        this.j1.setOnItemClickListener(new sz2(this, atbVar, context));
        o51 o51Var = new o51(atbVar, context, true);
        this.V1 = o51Var;
        o51Var.f();
        o51Var.setCountFilled(true);
        o51Var.setText(ue6.M0(2131745661, null));
        o51Var.setOnClickListener(new pz2(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.W1 = t8Var;
        cub.X(t8Var, etb.Ji, atbVar);
        t8Var.setText(ue6.M0(2131745661, null));
        t8Var.setTypeface(gl.o());
        t8Var.setTextSize(1, 14.0f);
        t8Var.setGravity(17);
        t8Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        t8Var.setVisibility(8);
        g4f.a(t8Var);
        this.k1.x().addView(t8Var, vxe.t(-2, 48, 16, 12, 0, 12, 0));
        t8Var.setOnClickListener(new pz2(this, (byte) 1));
        ps4 ps4Var = new ps4(context, atbVar);
        String M0 = ue6.M0(2131746841, null);
        l7 l7Var = ps4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new b7(this, (byte) 16));
        ts4 ts4Var = new ts4(context, this.a);
        this.Y1 = ts4Var;
        ts4Var.setDelegate(new qz2(this));
        uo0 uo0Var = new uo0(this, atbVar, context);
        this.X1 = uo0Var;
        int i3 = this.s0;
        uo0Var.setPadding(i3, 0, i3, 0);
        uo0Var.addView(ps4Var, vxe.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        uo0Var.addView(ts4Var, vxe.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        m85 m85Var = new m85(18, atbVar, context);
        this.Z1 = m85Var;
        m85Var.setTranslationY(gl.M(48.0f));
        m85Var.b(ue6.M0(2131745525, null), ue6.M0(2131751414, null), new pz2(this, (byte) 2));
        uo0Var.addView(m85Var, vxe.e(-1, 32, 48));
        this.b.addView(uo0Var, vxe.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(10.0f) + this.s0, gl.M(10.0f), gl.M(10.0f) + this.s0, gl.M(10.0f) + gl.n);
        frameLayout.addView(o51Var, vxe.c(48.0f, -1));
        this.b.addView(frameLayout, vxe.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-gl.n) - gl.M(68.0f));
        this.b.addView(frameLayout2, vxe.e(-1, 150, 80));
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53Var);
        fd3Var.C = false;
        fd3Var.m = false;
        this.j1.setItemAnimator(fd3Var);
        this.j1.i(new tz2(this, atbVar));
        wf2 wf2Var = new wf2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dgc.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (ue6.D0().B != null) {
            country = ue6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new xe(wf2Var, (byte) 5));
        px0 px0Var = this.c;
        qz2 qz2Var = new qz2(this);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(px0Var, qz2Var);
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, true, new o92(this, (byte) 13), this.H0);
        this.U1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131753273, null);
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
        ub9 ub9Var = this.j1;
        ub9Var.setClipBounds(rect);
        if (z) {
            ub9Var.invalidate();
        }
    }

    public final void U0() {
        ub9 ub9Var;
        float f = gl.q.y;
        int i = 0;
        while (true) {
            ub9Var = this.j1;
            if (i >= ub9Var.getChildCount()) {
                break;
            }
            View childAt = ub9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + gl.m, f + gl.M(8.0f));
        uo0 uo0Var = this.X1;
        if (uo0Var.getTranslationY() != max) {
            uo0Var.setTranslationY(max);
            ub9Var.invalidate();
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
                    zf5 zf5Var = new zf5(getContext(), tL_help_country);
                    zf5Var.setOnClickListener(new pz2(this, (byte) 3));
                    this.Y1.a(zf5Var);
                    hashMap2.put(tL_help_country.iso2, zf5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        zf5 zf5Var = (zf5) view;
        if (zf5Var.E) {
            this.h2 = null;
            this.Y1.c(zf5Var);
            String countryIso2 = zf5Var.getCountryIso2();
            HashMap hashMap = this.a2;
            hashMap.remove(countryIso2);
            this.V1.c(hashMap.size(), true);
            this.U1.O(true);
            return;
        }
        zf5 zf5Var2 = this.h2;
        if (zf5Var2 != null) {
            zf5Var2.a();
        }
        this.h2 = zf5Var;
        zf5Var.b();
    }

    @Override
    public final void Y() {
        T0();
        U0();
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 3) {
            T0();
            this.Z1.setTranslationY(gl.M(48.0f) + f);
            this.X1.invalidate();
        } else if (i == 4) {
            xr4.d(this.W1, f);
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
