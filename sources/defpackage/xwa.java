package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import org.telegram.ui.Dictation.DictationAsr;
public final class xwa extends q4f {
    public LinearLayout H;
    public uwa e;
    public String[] f;
    public wwa h;
    public wwa[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public xwa(String str) {
        this.n = new wwa[0];
        this.r = new String[0];
        this.x = new twa(this, (byte) 0);
        this.s = str;
    }

    public static boolean m0(java.lang.String r5, java.util.ArrayList r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xwa.m0(java.lang.String, java.util.ArrayList):boolean");
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        wwa wwaVar = new wwa(context, null, ki6.M0(2131744789, null), false, true);
        this.h = wwaVar;
        wwaVar.setOnClickListener(new vwa(this, (byte) 0));
        n0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        cr3.k();
        o0();
        p0();
        return this.fragmentView;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final wie getResourceProvider() {
        uwa uwaVar = this.e;
        if (uwaVar == null) {
            final wie resourceProvider = super.getResourceProvider();
            ?? r1 = new wie() {
                @Override
                public final boolean a() {
                    return aje.I.o();
                }

                @Override
                public final ColorFilter b() {
                    return aje.p3;
                }

                @Override
                public final Paint c(String str) {
                    return aje.W0(str);
                }

                @Override
                public final bha d() {
                    return aje.X;
                }

                @Override
                public final boolean e() {
                    return fna.B0;
                }

                @Override
                public final int f(int i) {
                    return h(i);
                }

                @Override
                public final boolean g() {
                    return false;
                }

                @Override
                public final Drawable getDrawable(String str) {
                    return null;
                }

                @Override
                public final int h(int i) {
                    xwa xwaVar = xwa.this;
                    boolean q0 = xwaVar.q0();
                    wie wieVar = resourceProvider;
                    if (q0 && i == aje.H6) {
                        return aje.u0(aje.xi, wieVar);
                    }
                    if (xwaVar.q0() && i == aje.F6) {
                        return ro2.f(0.28f, aje.u0(aje.xi, wieVar), -1);
                    }
                    return aje.u0(i, wieVar);
                }

                @Override
                public final int j(int i) {
                    return h(i);
                }

                @Override
                public final void i(int i, int i2) {
                }
            };
            this.e = r1;
            return r1;
        }
        return uwaVar;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        LinearLayout linearLayout = this.H;
        int i = 0;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(nm.M(21.0f), nm.M(16.0f), nm.M(21.0f), nm.M(13.0f));
            FrameLayout l0 = l0(2131232785, ki6.M0(2131744773, null), ki6.M0(2131744774, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = aje.k6;
            int u0 = aje.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(ki6.M0(2131744767, null)).append((CharSequence) " >");
            so2 so2Var = new so2(2131232074, 0);
            so2Var.a(i2);
            so2Var.c(nm.M(16.0f));
            so2Var.I = nm.M(10.0f);
            so2Var.r = -nm.M(4.5f);
            so2Var.s = nm.M(1.0f);
            append.setSpan(so2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(nm.M(6.75f), nm.M(3.0f), nm.M(5.0f), nm.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(nm.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(aje.q1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new vwa(this, (byte) 1));
            ((LinearLayout) l0.getChildAt(1)).addView(textView, nqh.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(l0(2131232786, ki6.M0(2131744754, null), ki6.M0(2131744775, null)));
            linearLayout.addView(l0(2131232784, ki6.M0(2131744788, null), ki6.M0(2131744776, null)), nqh.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(l0, nqh.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(aje.u0(aje.X5, getResourceProvider()));
            this.H = linearLayout;
        }
        arrayList.add(d3f.j(12, linearLayout));
        arrayList.add(d3f.E(null));
        d3f i3 = d3f.i(6, ki6.M0(2131744762, null));
        i3.N(gj7.g1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(d3f.E(ki6.M0(2131744761, null)));
        boolean T = DictationAsr.T(this.currentAccount);
        o4fVar.V();
        arrayList.add(d3f.u(3, ki6.M0(2131744731, null)));
        d3f y = d3f.y(10, ki6.M0(2131744729, null));
        y.N(T);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(ki6.M0(2131744733, null)).append((CharSequence) "  *");
        nt8 nt8Var = pt8.d().f;
        if (nt8Var != null) {
            bn bnVar = new bn(nm.M(18.0f), nm.M(18.0f), nt8Var);
            bnVar.setBounds(0, 0, nm.M(18.0f), nm.M(18.0f));
            append2.setSpan(new ImageSpan(bnVar, 2), append2.length() - 1, append2.length(), 33);
        }
        d3f y2 = d3f.y(11, append2);
        y2.N(!T);
        arrayList.add(y2);
        o4fVar.U();
        arrayList.add(d3f.E(ki6.M0(2131744730, null)));
        o4fVar.V();
        arrayList.add(d3f.u(2, ki6.M0(2131744770, null)));
        wwa wwaVar = this.h;
        if (wwaVar != null) {
            arrayList.add(d3f.j(1, wwaVar));
        }
        while (true) {
            wwa[] wwaVarArr = this.n;
            if (i >= wwaVarArr.length) {
                break;
            }
            wwa wwaVar2 = wwaVarArr[i];
            if (wwaVar2 != null) {
                arrayList.add(d3f.j(i + 100, wwaVar2));
            }
            i++;
        }
        boolean z = y21.a;
        this.y = DictationAsr.s();
        wwa[] wwaVarArr2 = this.n;
        if (wwaVarArr2.length > 0 && wwaVarArr2[wwaVarArr2.length - 1] != null) {
            wwa wwaVar3 = wwaVarArr2[wwaVarArr2.length - 1];
            if (!wwaVar3.K) {
                wwaVar3.K = true;
                wwaVar3.requestLayout();
                wwaVar3.invalidate();
            }
        }
        if (this.y) {
            d3f e = d3f.e(4, ki6.M0(2131744787, null));
            e.s = true;
            arrayList.add(e);
        }
        d3f e2 = d3f.e(5, ki6.M0(2131744786, null));
        e2.s = true;
        arrayList.add(e2);
        o4fVar.U();
        arrayList.add(d3f.E(null));
        d3f i4 = d3f.i(8, "Show Detected Languages");
        i4.N(DictationAsr.Y());
        arrayList.add(i4);
        arrayList.add(d3f.E(null));
        d3f i5 = d3f.i(13, ki6.M0(2131744756, null));
        i5.N(DictationAsr.X());
        arrayList.add(i5);
        arrayList.add(d3f.E(ki6.M0(2131744755, null)));
        r0();
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131744757, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        boolean z;
        xp3[] k0;
        boolean z2;
        int i = d3fVar.d;
        if (i != 4) {
            if (i != 5) {
                if (i != 6) {
                    if (i != 8) {
                        if (i != 13) {
                            if (i != 10) {
                                if (i == 11) {
                                    z2 = false;
                                } else {
                                    return;
                                }
                            } else {
                                z2 = true;
                            }
                            if (!z2 && !b6f.h(this.currentAccount).p()) {
                                n41 J = u41.b0(this).J(2131624228, nm.X2(ki6.M0(2131744732, null)), ki6.M0(2131743009, null), 2750, false, new twa(this, (byte) 1));
                                s31 s31Var = J.e;
                                if (s31Var instanceof u31) {
                                    ((u31) s31Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.T(this.currentAccount)) {
                                if (b6f.h(this.currentAccount).p()) {
                                    gj7.g1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (b6f.h(i2).o()) {
                                        yv7.f(i2).k(yv7.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean X = DictationAsr.X();
                            boolean z3 = !X;
                            if (z3 != DictationAsr.X()) {
                                gj7.g1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!X && DictationAsr.s()) {
                                    DictationAsr.H(true);
                                }
                                if (X) {
                                    for (xp3 xp3Var : DictationAsr.k0()) {
                                        synchronized (xp3Var) {
                                            DictationAsr.u0(xp3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        gj7.g1().edit().putBoolean("asr_show_detected", !DictationAsr.Y()).apply();
                    }
                } else {
                    gj7.g1().edit().putBoolean("asr_live_text", !gj7.g1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                LinkedHashSet linkedHashSet = ecf.l;
                gj7.g1().edit().putInt("videoCaptionsEpoch", gj7.g1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                zfb.M = null;
                zfb.N = null;
                ecf.l.clear();
                m92.d();
                for (int i3 = 0; i3 < 4; i3++) {
                    if (b6f.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        xl7 b0 = xl7.b0(i3);
                        b0.a.b(new yj7(b0, new ta(this, z, (byte) 7), (byte) 2));
                    }
                }
                return;
            }
        } else {
            DictationAsr.A();
        }
        this.a.j3.O(true);
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final FrameLayout l0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = aje.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(aje.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, nqh.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(aje.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        kd6 kd6Var = new kd6(parentActivity, getResourceProvider());
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setTextColor(aje.u0(aje.v6, getResourceProvider()));
        kd6Var.setLineSpacing(nm.M(1.5f), 1.0f);
        kd6Var.setText(str2);
        linearLayout.addView(kd6Var, nqh.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, nqh.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void n0(Context context) {
        boolean z;
        String str;
        String[] c0 = DictationAsr.c0();
        this.f = c0;
        ArrayList arrayList = new ArrayList(c0.length);
        int i = this.currentAccount;
        HashMap hashMap = sq3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        sq3.d(linkedHashMap, i);
        sq3.b(linkedHashMap);
        sq3.e(linkedHashMap);
        if (context != null) {
            sq3.c(linkedHashMap, context);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String str2 = (String) obj;
            int length = c0.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    String str3 = c0[i3];
                    if (sq3.i(str3, str2) && !m0(str3, arrayList)) {
                        arrayList.add(str3);
                        break;
                    }
                    i3++;
                }
            }
        }
        for (String str4 : c0) {
            if (!m0(str4, arrayList)) {
                arrayList.add(str4);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.r = strArr;
        this.n = new wwa[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            if (i4 < strArr.length - 1) {
                z = true;
            } else {
                z = false;
            }
            String r = mq3.r(strArr[i4]);
            wwa[] wwaVarArr = this.n;
            String str5 = strArr[i4];
            if (r != null) {
                str = r;
            } else {
                str = str5;
            }
            Context context2 = context;
            wwa wwaVar = new wwa(context2, str5, str, add, z);
            wwaVarArr[i4] = wwaVar;
            wwaVar.z0 = new mda(this, wwaVar, (byte) 23);
            wwaVar.A0 = new twa(this, (byte) 2);
            wwaVar.setOnClickListener(new zx8(this, wwaVar, (byte) 16));
            i4++;
            context = context2;
        }
    }

    public final void o0() {
        int i;
        int J1;
        if (this.s != null && this.a != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.r;
                if (i2 < strArr.length) {
                    if (sq3.i(strArr[i2], this.s)) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0 && (J1 = this.a.J1((i = i2 + 100))) >= 0) {
                this.s = null;
                boolean z = this.a.getLayoutManager() instanceof tb6;
                xa xaVar = this.a;
                if (z) {
                    ((tb6) xaVar.getLayoutManager()).g1(J1, nm.M(120.0f));
                } else {
                    xaVar.B0(J1);
                }
                nm.i3(new sk7(this, i, (byte) 23), 200L);
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    public final void p0() {
        xa xaVar;
        int J1;
        byte b = this.w;
        if (b != 0 && (xaVar = this.a) != null && (J1 = xaVar.J1(b)) >= 0) {
            this.w = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof tb6;
            xa xaVar2 = this.a;
            if (z) {
                ((tb6) xaVar2.getLayoutManager()).g1(J1, nm.M(120.0f));
            } else {
                xaVar2.B0(J1);
            }
            nm.i3(new jx1(this, b, (byte) 6), 200L);
        }
    }

    public final boolean q0() {
        if (nm.B(aje.u0(aje.X5, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void r0() {
        wwa[] wwaVarArr;
        wwa wwaVar = this.h;
        if (wwaVar != null) {
            wwaVar.f();
        }
        for (wwa wwaVar2 : this.n) {
            if (wwaVar2 != null) {
                wwaVar2.f();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public xwa() {
        this.n = new wwa[0];
        this.r = new String[0];
        this.x = new twa(this, (byte) 0);
    }
}
