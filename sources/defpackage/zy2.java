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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.a;
public final class zy2 extends sz0 implements ka4 {
    public static final int l2 = 0;
    public final la4 R1;
    public final zn0 S1;
    public final HashMap T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public String W1;
    public kgf X1;
    public final k61 Y1;
    public final w8 Z1;
    public final xp0 a2;
    public final zs4 b2;
    public final qa5 c2;
    public final HashMap d2;
    public tq9 e2;
    public int f2;
    public final int g2;
    public final FrameLayout h2;
    public HashSet i2;
    public final Rect j2;
    public sg5 k2;

    public zy2(Context context, wue wueVar) {
        super(2, 0, wueVar, context, true);
        String country;
        t43 t43Var = t43.h;
        this.R1 = new la4(3, this, t43Var, 350L);
        this.S1 = new zn0(4, this, t43Var, 320L, false);
        this.T1 = new HashMap();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.d2 = new HashMap();
        this.j2 = new Rect();
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.u1 = false;
        this.g2 = gg7.w1(this.a).r4.Z.f();
        pm.T(getWindow());
        rb9 rb9Var = this.m1;
        int i = this.v0;
        rb9Var.setPadding(i, 0, i, pm.M(68.0f) + pm.n);
        this.m1.setClipToPadding(false);
        this.m1.l(new qo2(this, (byte) 5));
        this.m1.setOnItemClickListener(new wy2(this, wueVar, context));
        k61 k61Var = new k61(wueVar, context, true);
        this.Y1 = k61Var;
        k61Var.f();
        k61Var.setCountFilled(true);
        k61Var.setText(rf6.M0(2131745475, null));
        k61Var.setOnClickListener(new ty2(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.Z1 = w8Var;
        bwe.X(w8Var, ave.Bi, wueVar);
        w8Var.setText(rf6.M0(2131745475, null));
        w8Var.setTypeface(pm.o());
        w8Var.setTextSize(1, 14.0f);
        w8Var.setGravity(17);
        w8Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        w8Var.setVisibility(8);
        u8i.a(w8Var);
        this.n1.y().addView(w8Var, g2i.t(-2, 48, 16, 12, 0, 12, 0));
        w8Var.setOnClickListener(new ty2(this, (byte) 1));
        vs4 vs4Var = new vs4(context, wueVar);
        String M0 = rf6.M0(2131746658, null);
        n7 n7Var = vs4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new u(this, (byte) 21));
        zs4 zs4Var = new zs4(context, this.a);
        this.b2 = zs4Var;
        zs4Var.setDelegate(new uy2(this));
        xp0 xp0Var = new xp0(this, wueVar, context);
        this.a2 = xp0Var;
        int i2 = this.v0;
        xp0Var.setPadding(i2, 0, i2, 0);
        xp0Var.addView(vs4Var, g2i.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        xp0Var.addView(zs4Var, g2i.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        qa5 qa5Var = new qa5(18, wueVar, context);
        this.c2 = qa5Var;
        qa5Var.setTranslationY(pm.M(48.0f));
        qa5Var.b(rf6.M0(2131745339, null), rf6.M0(2131751380, null), new ty2(this, (byte) 2));
        xp0Var.addView(qa5Var, g2i.e(-1, 32, 48));
        this.b.addView(xp0Var, g2i.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pm.M(10.0f) + this.v0, pm.M(10.0f), pm.M(10.0f) + this.v0, pm.M(10.0f) + pm.n);
        frameLayout.addView(k61Var, g2i.c(48.0f, -1));
        this.b.addView(frameLayout, g2i.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        frameLayout2.setTranslationY((-pm.n) - pm.M(68.0f));
        this.b.addView(frameLayout2, g2i.e(-1, 150, 80));
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43Var);
        ad3Var.C = false;
        ad3Var.m = false;
        this.m1.setItemAnimator(ad3Var);
        this.m1.i(new xy2(this, wueVar));
        af2 af2Var = new af2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
        ?? tLMethod = new TLMethod();
        if (rf6.D0().B != null) {
            country = rf6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod.lang_code = country;
        connectionsManager.sendRequest(tLMethod, new hg(af2Var, (byte) 5));
        jy0 jy0Var = this.c;
        uy2 uy2Var = new uy2(this);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(jy0Var, uy2Var);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new z82(this, (byte) 13), this.K0);
        this.X1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131753243, null);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 3) {
            U0();
            this.c2.setTranslationY(pm.M(48.0f) + f);
            this.a2.invalidate();
        } else if (i == 4) {
            ds4.d(this.Z1, f);
        }
    }

    public final void U0() {
        boolean z;
        int M = pm.M(56.0f) + a.getCurrentActionBarHeight() + pm.m + ((int) this.R1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - pm.n) - pm.M(34.0f);
        Rect rect = this.j2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        rb9 rb9Var = this.m1;
        rb9Var.setClipBounds(rect);
        if (z) {
            rb9Var.invalidate();
        }
    }

    public final void V0() {
        rb9 rb9Var;
        float f = pm.q.y;
        int i = 0;
        while (true) {
            rb9Var = this.m1;
            if (i >= rb9Var.getChildCount()) {
                break;
            }
            View childAt = rb9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + pm.m, f + pm.M(8.0f));
        xp0 xp0Var = this.a2;
        if (xp0Var.getTranslationY() != max) {
            xp0Var.setTranslationY(max);
            rb9Var.invalidate();
        }
    }

    public final void W0(Pair pair) {
        HashMap hashMap = this.T1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.U1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new vy2(this, (byte) 0));
        HashSet hashSet = this.i2;
        HashMap hashMap2 = this.d2;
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
                        for (qjd qjdVar : (List) hashMap.get((String) obj)) {
                            if (TextUtils.equals(str, qjdVar.iso2)) {
                                break;
                            }
                        }
                    } else {
                        qjdVar = null;
                        break;
                    }
                }
                if (qjdVar != null) {
                    sg5 sg5Var = new sg5(getContext(), qjdVar);
                    sg5Var.setOnClickListener(new ty2(this, (byte) 3));
                    this.b2.a(sg5Var);
                    hashMap2.put(qjdVar.iso2, sg5Var);
                }
            }
        }
        this.X1.O(true);
        this.Y1.c(hashMap2.size(), true);
    }

    public final void X0(View view) {
        sg5 sg5Var = (sg5) view;
        if (sg5Var.H) {
            this.k2 = null;
            this.b2.c(sg5Var);
            String countryIso2 = sg5Var.getCountryIso2();
            HashMap hashMap = this.d2;
            hashMap.remove(countryIso2);
            this.Y1.c(hashMap.size(), true);
            this.X1.O(true);
            return;
        }
        sg5 sg5Var2 = this.k2;
        if (sg5Var2 != null) {
            sg5Var2.a();
        }
        this.k2 = sg5Var;
        sg5Var.b();
    }

    @Override
    public final void Y() {
        U0();
        V0();
    }

    @Override
    public final void G0(float f, int i) {
    }
}
