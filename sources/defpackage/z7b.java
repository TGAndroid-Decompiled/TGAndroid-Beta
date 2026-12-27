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
public final class z7b extends yde {
    public LinearLayout H;
    public w7b e;
    public String[] f;
    public y7b h;
    public y7b[] n;
    public String[] r;
    public String s;
    public byte w;
    public final Runnable x;
    public boolean y;

    public z7b(String str) {
        this.n = new y7b[0];
        this.r = new String[0];
        this.x = new v7b(this, (byte) 0);
        this.s = str;
    }

    public static boolean m0(java.lang.String r5, java.util.ArrayList r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7b.m0(java.lang.String, java.util.ArrayList):boolean");
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        y7b y7bVar = new y7b(context, null, qo6.M0(2131744789, null), false, true);
        this.h = y7bVar;
        y7bVar.setOnClickListener(new x7b(this, (byte) 0));
        n0(context);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.p(this.x);
        du3.k();
        o0();
        p0();
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final krd getResourceProvider() {
        w7b w7bVar = this.e;
        if (w7bVar == null) {
            final krd resourceProvider = super.getResourceProvider();
            ?? r1 = new krd() {
                @Override
                public final boolean a() {
                    return ord.I.o();
                }

                @Override
                public final ColorFilter b() {
                    return ord.p3;
                }

                @Override
                public final Paint c(String str) {
                    return ord.W0(str);
                }

                @Override
                public final era d() {
                    return ord.X;
                }

                @Override
                public final boolean e() {
                    return pxa.B0;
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
                    z7b z7bVar = z7b.this;
                    boolean q0 = z7bVar.q0();
                    krd krdVar = resourceProvider;
                    if (q0 && i == ord.H6) {
                        return ord.u0(ord.xi, krdVar);
                    }
                    if (z7bVar.q0() && i == ord.F6) {
                        return gr2.f(0.28f, ord.u0(ord.xi, krdVar), -1);
                    }
                    return ord.u0(i, krdVar);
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
        return w7bVar;
    }

    @Override
    public final void h0(ArrayList arrayList, wde wdeVar) {
        LinearLayout linearLayout = this.H;
        int i = 0;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(an.M(21.0f), an.M(16.0f), an.M(21.0f), an.M(13.0f));
            FrameLayout l0 = l0(2131232785, qo6.M0(2131744773, null), qo6.M0(2131744774, null));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i2 = ord.k6;
            int u0 = ord.u0(i2, getResourceProvider());
            textView.setTextColor(u0);
            SpannableStringBuilder append = new SpannableStringBuilder(qo6.M0(2131744767, null)).append((CharSequence) " >");
            hr2 hr2Var = new hr2(2131232074, 0);
            hr2Var.a(i2);
            hr2Var.c(an.M(16.0f));
            hr2Var.I = an.M(10.0f);
            hr2Var.r = -an.M(4.5f);
            hr2Var.s = an.M(1.0f);
            append.setSpan(hr2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(an.M(6.75f), an.M(3.0f), an.M(5.0f), an.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(an.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(ord.q1(0.14f, u0)), null, gradientDrawable));
            textView.setOnClickListener(new x7b(this, (byte) 1));
            ((LinearLayout) l0.getChildAt(1)).addView(textView, tzg.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(l0(2131232786, qo6.M0(2131744754, null), qo6.M0(2131744775, null)));
            linearLayout.addView(l0(2131232784, qo6.M0(2131744788, null), qo6.M0(2131744776, null)), tzg.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(l0, tzg.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(ord.u0(ord.X5, getResourceProvider()));
            this.H = linearLayout;
        }
        arrayList.add(lce.j(12, linearLayout));
        arrayList.add(lce.E(null));
        lce i3 = lce.i(6, qo6.M0(2131744762, null));
        i3.N(kq7.g1().getBoolean("asr_live_text", true));
        arrayList.add(i3);
        arrayList.add(lce.E(qo6.M0(2131744761, null)));
        boolean T = DictationAsr.T(this.currentAccount);
        wdeVar.V();
        arrayList.add(lce.u(3, qo6.M0(2131744731, null)));
        lce y = lce.y(10, qo6.M0(2131744729, null));
        y.N(T);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(qo6.M0(2131744733, null)).append((CharSequence) "  *");
        y19 y19Var = a29.d().f;
        if (y19Var != null) {
            on onVar = new on(an.M(18.0f), an.M(18.0f), y19Var);
            onVar.setBounds(0, 0, an.M(18.0f), an.M(18.0f));
            append2.setSpan(new ImageSpan(onVar, 2), append2.length() - 1, append2.length(), 33);
        }
        lce y2 = lce.y(11, append2);
        y2.N(!T);
        arrayList.add(y2);
        wdeVar.U();
        arrayList.add(lce.E(qo6.M0(2131744730, null)));
        wdeVar.V();
        arrayList.add(lce.u(2, qo6.M0(2131744770, null)));
        y7b y7bVar = this.h;
        if (y7bVar != null) {
            arrayList.add(lce.j(1, y7bVar));
        }
        while (true) {
            y7b[] y7bVarArr = this.n;
            if (i >= y7bVarArr.length) {
                break;
            }
            y7b y7bVar2 = y7bVarArr[i];
            if (y7bVar2 != null) {
                arrayList.add(lce.j(i + 100, y7bVar2));
            }
            i++;
        }
        boolean z = a41.a;
        this.y = DictationAsr.s();
        y7b[] y7bVarArr2 = this.n;
        if (y7bVarArr2.length > 0 && y7bVarArr2[y7bVarArr2.length - 1] != null) {
            y7b y7bVar3 = y7bVarArr2[y7bVarArr2.length - 1];
            if (!y7bVar3.K) {
                y7bVar3.K = true;
                y7bVar3.requestLayout();
                y7bVar3.invalidate();
            }
        }
        if (this.y) {
            lce e = lce.e(4, qo6.M0(2131744787, null));
            e.s = true;
            arrayList.add(e);
        }
        lce e2 = lce.e(5, qo6.M0(2131744786, null));
        e2.s = true;
        arrayList.add(e2);
        wdeVar.U();
        arrayList.add(lce.E(null));
        lce i4 = lce.i(8, "Show Detected Languages");
        i4.N(DictationAsr.Y());
        arrayList.add(i4);
        arrayList.add(lce.E(null));
        lce i5 = lce.i(13, qo6.M0(2131744756, null));
        i5.N(DictationAsr.X());
        arrayList.add(i5);
        arrayList.add(lce.E(qo6.M0(2131744755, null)));
        r0();
    }

    @Override
    public final CharSequence i0() {
        return qo6.M0(2131744757, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(lce lceVar, View view) {
        boolean z;
        ys3[] k0;
        boolean z2;
        int i = lceVar.d;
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
                            if (!z2 && !mfe.h(this.currentAccount).p()) {
                                q51 J = x51.b0(this).J(2131624228, an.X2(qo6.M0(2131744732, null)), qo6.M0(2131743009, null), 2750, false, new v7b(this, (byte) 1));
                                u41 u41Var = J.e;
                                if (u41Var instanceof x41) {
                                    ((x41) u41Var).b.setMaxLines(5);
                                }
                                J.j();
                                return;
                            } else if (z2 != DictationAsr.T(this.currentAccount)) {
                                if (mfe.h(this.currentAccount).p()) {
                                    kq7.g1().edit().putBoolean("asr_local_premium", z2).apply();
                                }
                                for (int i2 = 0; i2 < 4; i2++) {
                                    if (mfe.h(i2).o()) {
                                        e38.f(i2).k(e38.G1, new Object[0]);
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            boolean X = DictationAsr.X();
                            boolean z3 = !X;
                            if (z3 != DictationAsr.X()) {
                                kq7.g1().edit().putBoolean("asr_paragraphs", z3).apply();
                                if (!X && DictationAsr.s()) {
                                    DictationAsr.H(true);
                                }
                                if (X) {
                                    for (ys3 ys3Var : DictationAsr.k0()) {
                                        synchronized (ys3Var) {
                                            DictationAsr.u0(ys3Var);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        kq7.g1().edit().putBoolean("asr_show_detected", !DictationAsr.Y()).apply();
                    }
                } else {
                    kq7.g1().edit().putBoolean("asr_live_text", !kq7.g1().getBoolean("asr_live_text", true)).apply();
                }
            } else {
                LinkedHashSet linkedHashSet = tle.l;
                kq7.g1().edit().putInt("videoCaptionsEpoch", kq7.g1().getInt("videoCaptionsEpoch", 0) + 1).apply();
                jrb.M = null;
                jrb.N = null;
                tle.l.clear();
                nb2.d();
                for (int i3 = 0; i3 < 4; i3++) {
                    if (mfe.h(i3).o()) {
                        if (i3 == this.currentAccount) {
                            z = true;
                        } else {
                            z = false;
                        }
                        at7 b0 = at7.b0(i3);
                        b0.a.b(new vq7(b0, new va((byte) 7, this, z), (byte) 3));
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
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    public final FrameLayout l0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = ord.A6;
        imageView.setColorFilter(new PorterDuffColorFilter(ord.u0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, tzg.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(ord.u0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        pj6 pj6Var = new pj6(parentActivity, getResourceProvider());
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setTextColor(ord.u0(ord.v6, getResourceProvider()));
        pj6Var.setLineSpacing(an.M(1.5f), 1.0f);
        pj6Var.setText(str2);
        linearLayout.addView(pj6Var, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, tzg.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void n0(Context context) {
        boolean z;
        String str;
        String[] c0 = DictationAsr.c0();
        this.f = c0;
        ArrayList arrayList = new ArrayList(c0.length);
        int i = this.currentAccount;
        HashMap hashMap = tt3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        tt3.d(linkedHashMap, i);
        tt3.b(linkedHashMap);
        tt3.e(linkedHashMap);
        if (context != null) {
            tt3.c(linkedHashMap, context);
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
                    if (tt3.i(str3, str2) && !m0(str3, arrayList)) {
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
        this.n = new y7b[strArr.length];
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < strArr.length) {
            boolean add = hashSet.add(DictationAsr.j0(strArr[i4]));
            if (i4 < strArr.length - 1) {
                z = true;
            } else {
                z = false;
            }
            String t = nt3.t(strArr[i4]);
            y7b[] y7bVarArr = this.n;
            String str5 = strArr[i4];
            if (t != null) {
                str = t;
            } else {
                str = str5;
            }
            Context context2 = context;
            y7b y7bVar = new y7b(context2, str5, str, add, z);
            y7bVarArr[i4] = y7bVar;
            y7bVar.z0 = new tja(this, y7bVar, (byte) 26);
            y7bVar.A0 = new v7b(this, (byte) 2);
            y7bVar.setOnClickListener(new n69(this, y7bVar, (byte) 16));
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
                    if (tt3.i(strArr[i2], this.s)) {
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
                boolean z = this.a.getLayoutManager() instanceof xh6;
                za zaVar = this.a;
                if (z) {
                    ((xh6) zaVar.getLayoutManager()).g1(J1, an.M(120.0f));
                } else {
                    zaVar.B0(J1);
                }
                an.i3(new xr7(this, i, (byte) 23), 200L);
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        DictationAsr.t0(this.x);
        super.onFragmentDestroy();
    }

    public final void p0() {
        za zaVar;
        int J1;
        byte b = this.w;
        if (b != 0 && (zaVar = this.a) != null && (J1 = zaVar.J1(b)) >= 0) {
            this.w = (byte) 0;
            boolean z = this.a.getLayoutManager() instanceof xh6;
            za zaVar2 = this.a;
            if (z) {
                ((xh6) zaVar2.getLayoutManager()).g1(J1, an.M(120.0f));
            } else {
                zaVar2.B0(J1);
            }
            an.i3(new dz1(this, b, (byte) 6), 200L);
        }
    }

    public final boolean q0() {
        if (an.B(ord.u0(ord.X5, super.getResourceProvider())) < 0.5f) {
            return true;
        }
        return false;
    }

    public final void r0() {
        y7b[] y7bVarArr;
        y7b y7bVar = this.h;
        if (y7bVar != null) {
            y7bVar.f();
        }
        for (y7b y7bVar2 : this.n) {
            if (y7bVar2 != null) {
                y7bVar2.f();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public z7b() {
        this.n = new y7b[0];
        this.r = new String[0];
        this.x = new v7b(this, (byte) 0);
    }
}
