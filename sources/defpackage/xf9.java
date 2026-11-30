package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class xf9 extends e implements b94 {
    public static final ArrayList c0 = new ArrayList();
    public HorizontalScrollView E;
    public LinearLayout F;
    public gf9 G;
    public gf9 H;
    public gf9 I;
    public doa J;
    public String K;
    public final le9 L;
    public gf9 M;
    public gf9 N;
    public pk4 O;
    public int P;
    public int Q;
    public float R;
    public FrameLayout S;
    public ValueAnimator T;
    public float U;
    public ol0 V;
    public b05 W;
    public xg2 X;
    public boolean Y;
    public ValueAnimator Z;
    public final fm0 a;
    public int a0;
    public final long b;
    public LinearLayout b0;
    public final long c;
    public final String d;
    public final of9 e;
    public gfc f;
    public m34 h;
    public View n;
    public FrameLayout r;
    public FrameLayout s;
    public TextView w;
    public ot8 x;
    public boolean y;

    public xf9(long j, String str, long j2, kqb kqbVar) {
        super(null);
        this.a = new fm0(0, this, t43.h, 380L, false);
        this.L = new le9(this, (byte) 0);
        this.U = 1.0f;
        boolean z = true;
        this.Y = true;
        this.b = j;
        this.d = str;
        this.c = j2;
        this.resourceProvider = kqbVar;
        of9 of9Var = new of9(this.currentAccount, j2, new me9(this, (byte) 1));
        z = (j == 0 || j == pdc.h(of9Var.a).e()) ? false : z;
        of9Var.w = z;
        if (z) {
            of9Var.j();
        }
        this.e = of9Var;
        of9Var.o(false);
    }

    public static void m0(hcc hccVar) {
        hccVar.setVerticalFadingEdgeEnabled(true);
        hccVar.setFadingEdgeLength(gl.M(24.0f));
    }

    public final void X(gf9 gf9Var, boolean z) {
        int M = gl.M(6.0f);
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        frameLayout.setPadding(M, M, M, M);
        int i = 0;
        jl0 c = getBaseSimpleGlass().c.c(frameLayout, null, false);
        c.q(this.V);
        c.s(gl.M(20.0f));
        c.r(M);
        frameLayout.setBackground(c);
        frameLayout.addView(gf9Var, que.c(40.0f, -2));
        frameLayout.setOnClickListener(new up8(gf9Var, (byte) 8));
        g1f.a(frameLayout);
        LinearLayout linearLayout = this.F;
        if (!z) {
            i = -4;
        }
        linearLayout.addView(frameLayout, que.t(-2, -2, 16, 0, 0, i, 0));
    }

    public final ArrayList Y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        ArrayList arrayList3 = wza.v(this.currentAccount, false).H;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (starGift instanceof TL_stars.TL_starGift) {
                if (this.e.b.contains(Long.valueOf(starGift.id))) {
                    arrayList.add(starGift);
                } else if (starGift.availability_resale > 0) {
                    arrayList2.add(starGift);
                }
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final boolean Z() {
        int M0;
        of9 of9Var = this.e;
        if (!of9Var.z && !of9Var.A && (this.h.getLayoutManager() instanceof a66) && (M0 = ((a66) this.h.getLayoutManager()).M0()) != -1 && M0 >= of9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void a0() {
        if (!this.Y) {
            return;
        }
        this.simpleActionBar.F(true, true);
    }

    public final void b0() {
        boolean z;
        of9 of9Var = this.e;
        HashSet hashSet = of9Var.l;
        HashSet hashSet2 = of9Var.m;
        HashSet hashSet3 = of9Var.k;
        boolean z2 = false;
        if (hashSet.isEmpty() && hashSet3.isEmpty() && hashSet2.isEmpty()) {
            boolean z3 = of9Var.s;
            boolean z4 = of9Var.t;
            boolean z5 = of9Var.u;
            of9Var.j();
            if (z3 == of9Var.s && z4 == of9Var.t && z5 == of9Var.u) {
                z = false;
            } else {
                z = true;
            }
            of9Var.s = z3;
            of9Var.t = z4;
            of9Var.u = z5;
            if (!z && TextUtils.isEmpty(of9Var.c)) {
                z2 = true;
            }
        }
        if (this.simpleActionBar.L) {
            gl.r(this.L);
            this.K = null;
            this.simpleActionBar.o(true);
        }
        of9Var.s(null);
        of9Var.l.clear();
        hashSet3.clear();
        hashSet2.clear();
        if (z2) {
            of9Var.s = of9Var.g();
            of9Var.t = of9Var.h();
            of9Var.u = of9Var.f();
        } else {
            of9Var.j();
        }
        xg2 xg2Var = this.X;
        if (xg2Var != null) {
            xg2Var.a(of9Var.m(), true);
        }
        of9Var.p();
    }

    public final void c0(Context context) {
        if (this.Y) {
            of9 of9Var = this.e;
            if (of9Var.g.isEmpty()) {
                return;
            }
            gv5 gv5Var = new gv5(this, this.I, false, false);
            gv5Var.t = false;
            gv5Var.j0 = true;
            gv5Var.d0(0.0f, gl.M(-8.0f));
            gv5Var.c0 = true;
            gv5Var.p = new xn1(gv5Var, (byte) 4);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(of9Var.g);
            Collections.sort(arrayList, new pe9(this, (byte) 1));
            m34 m34Var = new m34(this, new qe9(this, strArr, arrayList, (byte) 1), new re9(this, r13, (byte) 1), null, (byte) 3);
            m34Var.g3.r = false;
            hcc[] hccVarArr = {m34Var};
            m0(m34Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            nrb.s(imageView, pqb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            hu3 hu3Var = new hu3(context, this.resourceProvider);
            hu3Var.setTextSize(1, 16.0f);
            hu3Var.setInputType(573441);
            hu3Var.setRawInputType(573441);
            nrb.D(hu3Var, pqb.A6, this.resourceProvider);
            nrb.l(hu3Var, 30, pqb.G6, this.resourceProvider);
            hu3Var.setCursorSize(gl.M(19.0f));
            hu3Var.setCursorWidth(1.5f);
            hu3Var.setHint(sc6.M0(2131749948, null));
            nrb.X(hu3Var, pqb.E8, this.resourceProvider);
            hu3Var.setBackground(null);
            frameLayout.addView(hu3Var, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            hu3Var.addTextChangedListener(new qy(strArr, m34Var, false, (byte) 13));
            if (arrayList.size() > 8) {
                gv5Var.r(frameLayout, que.o(-1, 44));
                gv5Var.k();
            }
            if (!of9Var.k.isEmpty()) {
                gv5Var.b(2131232365, sc6.M0(2131745390, null), new se9(this, hccVarArr, gv5Var, (byte) 1), false);
            }
            gv5Var.q(m34Var);
            o0(this.I, gv5Var);
        }
    }

    @Override
    public final View createView(final Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 9));
        u0();
        t0();
        wza.v(this.currentAccount, false).U();
        doa a = this.simpleActionBar.v().a(0, 2131232505);
        this.J = a;
        a.setVisibility(8);
        doa doaVar = this.J;
        doaVar.N();
        doaVar.C0 = new q10(this, (byte) 20);
        this.J.setSearchFieldHint(sc6.M0(2131749945, null));
        FrameLayout jpaVar = new jpa(context, null);
        nrb.h(pqb.a7, getResourceProvider(), jpaVar);
        this.fragmentView = jpaVar;
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        m34 m34Var = new m34(this, new jl8(this, (byte) 8), new ve9(this), new q09(this, (byte) 8), (byte) 2);
        this.h = m34Var;
        m34Var.g3.r = false;
        m34Var.setSpanCount(3);
        this.h.j(new cb8(this, (byte) 11));
        jpaVar.addView(this.h, que.e(-1, -1, 119));
        ot8 ot8Var = new ot8(context, new View.OnClickListener(this) {
            public final xf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                xf9 xf9Var = this.b;
                switch (b) {
                    case 0:
                        of9 of9Var = xf9Var.e;
                        of9Var.l.clear();
                        of9Var.k.clear();
                        of9Var.m.clear();
                        of9Var.p();
                        return;
                    case 1:
                        xf9Var.h0();
                        return;
                    case 2:
                        xf9Var.a0();
                        return;
                    default:
                        xf9Var.b0();
                        return;
                }
            }
        }, this.resourceProvider);
        this.x = ot8Var;
        this.y = false;
        ot8Var.setAlpha(0.0f);
        this.x.setScaleX(0.95f);
        this.x.setScaleY(0.95f);
        this.x.setVisibility(8);
        jpaVar.addView(this.x, que.e(-1, -1, 119));
        of9 of9Var = this.e;
        if (of9Var.e.isEmpty() && !of9Var.z && of9Var.A) {
            r0(true);
        }
        View view = new View(context);
        this.n = view;
        jpaVar.addView(view, que.e(-1, 0, 48));
        baseSimpleGlass.h(jpaVar, this.h, this.simpleActionBar, this.resourceProvider);
        ll0 ll0Var = baseSimpleGlass.c;
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.a(view2));
        this.simpleActionBar.setBackground(null);
        af9 af9Var = new af9(this.currentAccount, this.resourceProvider, context);
        jl0 c = ll0Var.c(af9Var, null, false);
        c.q(awd.l(this.resourceProvider));
        c.s(gl.M(23.0f));
        c.r(gl.M(6.0f));
        af9Var.setBackground(c);
        g1f.a(af9Var);
        af9Var.setOnClickListener(new sz8(this, af9Var, (byte) 4));
        af9Var.setOnWidthChanged(new me9(this, (byte) 0));
        this.simpleActionBar.addView(af9Var, que.e(-2, 58, 5));
        this.simpleActionBar.setSearchCloseAnchor(af9Var);
        this.V = awd.l(this.resourceProvider);
        LinearLayout linearLayout = new LinearLayout(context);
        this.F = linearLayout;
        linearLayout.setOrientation(0);
        this.F.setClipChildren(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.E = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        this.E.setOverScrollMode(2);
        this.E.addView(this.F);
        this.E.setClipChildren(false);
        jpaVar.addView(this.E, que.e(-1, 52, 55));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(gl.M(4.0f), 0, gl.M(15.0f), 0);
        linearLayout2.setOrientation(0);
        final xg2 xg2Var = new xg2(24, this.resourceProvider, context);
        this.X = xg2Var;
        xg2Var.b(pqb.h7, pqb.j7, pqb.k7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(of9Var.m(), false);
        xg2Var.setDrawBackgroundAsArc(10);
        xg2Var.setTranslationX(gl.M(4.0f));
        xg2Var.setScaleX(0.8f);
        xg2Var.setScaleY(0.8f);
        linearLayout2.addView(xg2Var, que.r(26, 26, 16));
        TextView textView = new TextView(context);
        int i = pqb.G6;
        nrb.X(textView, i, this.resourceProvider);
        ks2.r(14.0f, 1, 2131749391, textView, null);
        linearLayout2.addView(textView, que.t(-2, -2, 16, 9, 0, 0, 0));
        int M = gl.M(20.0f);
        int i2 = pqb.Fi;
        int p1 = pqb.p1(0.1f, getThemedColor(i2));
        linearLayout2.setBackground(pqb.i0(M, M, M, M, 0, p1, p1));
        this.b0 = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        View view3 = this.s;
        jl0 c2 = ll0Var.c(view3, null, false);
        c2.q(awd.l(this.resourceProvider));
        c2.r(gl.M(8.0f));
        c2.s(gl.M(20.0f));
        view3.setBackground(c2);
        this.s.setOnClickListener(new View.OnClickListener(this) {
            public final xf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view4) {
                switch (r3) {
                    case 0:
                        of9 of9Var2 = this.b.e;
                        if (of9Var2 != null) {
                            if (of9Var2.m()) {
                                of9Var2.r(true, true, true);
                            } else {
                                of9Var2.r(true, false, false);
                            }
                            xg2Var.a(of9Var2.m(), true);
                            return;
                        }
                        return;
                    default:
                        final xf9 xf9Var = this.b;
                        of9 of9Var3 = xf9Var.e;
                        if (xf9Var.Y) {
                            gv5 K = gv5.K(xf9Var, xf9Var.H);
                            K.b(2131231897, sc6.M0(2131745858, null), new le9(xf9Var, (byte) 1), false);
                            K.b(2131231895, sc6.M0(2131745862, null), new le9(xf9Var, (byte) 2), false);
                            K.b(2131231896, sc6.M0(2131745860, null), new le9(xf9Var, (byte) 3), false);
                            boolean h = of9Var3.h();
                            boolean g = of9Var3.g();
                            int i3 = (of9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final rr8 rr8Var = new rr8(xf9Var, K, xg2Var, a8VarArr, (byte) 11);
                            if (i3 > 1 && of9Var3.h()) {
                                boolean z = of9Var3.t;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        rr8 rr8Var2 = rr8Var;
                                        xf9 xf9Var2 = xf9Var;
                                        switch (b) {
                                            case 0:
                                                of9 of9Var4 = xf9Var2.e;
                                                of9Var4.r(of9Var4.s, !of9Var4.t, of9Var4.u);
                                                rr8Var2.run();
                                                return;
                                            case 1:
                                                of9 of9Var5 = xf9Var2.e;
                                                of9Var5.r(!of9Var5.s, of9Var5.t, of9Var5.u);
                                                rr8Var2.run();
                                                return;
                                            default:
                                                of9 of9Var6 = xf9Var2.e;
                                                of9Var6.r(of9Var6.s, of9Var6.t, !of9Var6.u);
                                                rr8Var2.run();
                                                return;
                                        }
                                    }
                                }, sc6.M0(2131749393, null), z);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && of9Var3.g()) {
                                boolean z2 = of9Var3.s;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        rr8 rr8Var2 = rr8Var;
                                        xf9 xf9Var2 = xf9Var;
                                        switch (b) {
                                            case 0:
                                                of9 of9Var4 = xf9Var2.e;
                                                of9Var4.r(of9Var4.s, !of9Var4.t, of9Var4.u);
                                                rr8Var2.run();
                                                return;
                                            case 1:
                                                of9 of9Var5 = xf9Var2.e;
                                                of9Var5.r(!of9Var5.s, of9Var5.t, of9Var5.u);
                                                rr8Var2.run();
                                                return;
                                            default:
                                                of9 of9Var6 = xf9Var2.e;
                                                of9Var6.r(of9Var6.s, of9Var6.t, !of9Var6.u);
                                                rr8Var2.run();
                                                return;
                                        }
                                    }
                                }, sc6.M0(2131749395, null), z2);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && of9Var3.f()) {
                                boolean z3 = of9Var3.u;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        rr8 rr8Var2 = rr8Var;
                                        xf9 xf9Var2 = xf9Var;
                                        switch (b) {
                                            case 0:
                                                of9 of9Var4 = xf9Var2.e;
                                                of9Var4.r(of9Var4.s, !of9Var4.t, of9Var4.u);
                                                rr8Var2.run();
                                                return;
                                            case 1:
                                                of9 of9Var5 = xf9Var2.e;
                                                of9Var5.r(!of9Var5.s, of9Var5.t, of9Var5.u);
                                                rr8Var2.run();
                                                return;
                                            default:
                                                of9 of9Var6 = xf9Var2.e;
                                                of9Var6.r(of9Var6.s, of9Var6.t, !of9Var6.u);
                                                rr8Var2.run();
                                                return;
                                        }
                                    }
                                }, sc6.M0(2131749392, null), z3);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, gl.M(-8.0f));
                            xf9Var.o0(xf9Var.H, K);
                            return;
                        }
                        return;
                }
            }
        });
        this.s.addView(linearLayout2, que.c(-1.0f, -2));
        g1f.b(this.s, 0.04f, 1.5f);
        jpaVar.addView(this.s, que.e(-2, 56, 81));
        if (!of9Var.g() || (!of9Var.h() && !of9Var.f())) {
            this.s.setVisibility(8);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        View view4 = this.r;
        jl0 c3 = ll0Var.c(view4, null, false);
        c3.q(awd.l(this.resourceProvider));
        c3.r(gl.M(8.0f));
        c3.s(gl.M(22.0f));
        view4.setBackground(c3);
        jpaVar.addView(this.r, que.e(-2, 60, 81));
        this.w = new TextView(context);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        spannableStringBuilder.setSpan(new fn2(2131232103, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131749954, null));
        this.w.setText(spannableStringBuilder);
        nrb.X(this.w, i2, getResourceProvider());
        this.w.setTypeface(gl.o());
        this.w.setPadding(gl.M(20.0f), 0, gl.M(20.0f), 0);
        TextView textView2 = this.w;
        int M2 = gl.M(22.0f);
        int p12 = pqb.p1(0.1f, getThemedColor(i2));
        textView2.setBackground(pqb.i0(M2, M2, M2, M2, 0, p12, p12));
        this.w.setGravity(17);
        this.r.setOnClickListener(new View.OnClickListener(this) {
            public final xf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                xf9 xf9Var = this.b;
                switch (b) {
                    case 0:
                        of9 of9Var2 = xf9Var.e;
                        of9Var2.l.clear();
                        of9Var2.k.clear();
                        of9Var2.m.clear();
                        of9Var2.p();
                        return;
                    case 1:
                        xf9Var.h0();
                        return;
                    case 2:
                        xf9Var.a0();
                        return;
                    default:
                        xf9Var.b0();
                        return;
                }
            }
        });
        this.r.addView(this.w, que.c(-1.0f, -2));
        this.r.setVisibility(8);
        g1f.b(this.r, 0.05f, 1.5f);
        onInsets(0, 0, 0, 0);
        int M3 = gl.M(6.0f);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setPadding(M3, M3, M3, M3);
        jl0 c4 = getBaseSimpleGlass().c.c(frameLayout3, null, false);
        c4.q(this.V);
        c4.s(gl.M(20.0f));
        c4.r(M3);
        frameLayout3.setBackground(c4);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232505);
        nrb.s(imageView, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        frameLayout3.addView(imageView, que.c(40.0f, 40));
        frameLayout3.setContentDescription(sc6.M0(2131745556, null));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final xf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                xf9 xf9Var = this.b;
                switch (b) {
                    case 0:
                        of9 of9Var2 = xf9Var.e;
                        of9Var2.l.clear();
                        of9Var2.k.clear();
                        of9Var2.m.clear();
                        of9Var2.p();
                        return;
                    case 1:
                        xf9Var.h0();
                        return;
                    case 2:
                        xf9Var.a0();
                        return;
                    default:
                        xf9Var.b0();
                        return;
                }
            }
        });
        g1f.a(frameLayout3);
        this.F.addView(frameLayout3, que.t(-2, -2, 16, 0, 0, -4, 0));
        this.S = frameLayout3;
        gf9 gf9Var = new gf9(this.resourceProvider, context, true);
        this.G = gf9Var;
        X(gf9Var, false);
        this.G.setOnClickListener(new View.OnClickListener(this) {
            public final xf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r2;
                xf9 xf9Var = this.b;
                switch (b) {
                    case 0:
                        of9 of9Var2 = xf9Var.e;
                        of9Var2.l.clear();
                        of9Var2.k.clear();
                        of9Var2.m.clear();
                        of9Var2.p();
                        return;
                    case 1:
                        xf9Var.h0();
                        return;
                    case 2:
                        xf9Var.a0();
                        return;
                    default:
                        xf9Var.b0();
                        return;
                }
            }
        });
        q0();
        gf9 gf9Var2 = new gf9(this.resourceProvider, context, true);
        this.H = gf9Var2;
        gf9Var2.setSorting(of9Var.q);
        X(this.H, false);
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final xf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view42) {
                switch (r3) {
                    case 0:
                        of9 of9Var2 = this.b.e;
                        if (of9Var2 != null) {
                            if (of9Var2.m()) {
                                of9Var2.r(true, true, true);
                            } else {
                                of9Var2.r(true, false, false);
                            }
                            xg2Var.a(of9Var2.m(), true);
                            return;
                        }
                        return;
                    default:
                        final xf9 xf9Var = this.b;
                        of9 of9Var3 = xf9Var.e;
                        if (xf9Var.Y) {
                            gv5 K = gv5.K(xf9Var, xf9Var.H);
                            K.b(2131231897, sc6.M0(2131745858, null), new le9(xf9Var, (byte) 1), false);
                            K.b(2131231895, sc6.M0(2131745862, null), new le9(xf9Var, (byte) 2), false);
                            K.b(2131231896, sc6.M0(2131745860, null), new le9(xf9Var, (byte) 3), false);
                            boolean h = of9Var3.h();
                            boolean g = of9Var3.g();
                            int i3 = (of9Var3.f() ? 1 : 0) + (g ? 1 : 0) + (h ? 1 : 0);
                            if (i3 > 1) {
                                K.k();
                            }
                            a8[] a8VarArr = new a8[4];
                            final rr8 rr8Var = new rr8(xf9Var, K, xg2Var, a8VarArr, (byte) 11);
                            if (i3 > 1 && of9Var3.h()) {
                                boolean z = of9Var3.t;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        rr8 rr8Var2 = rr8Var;
                                        xf9 xf9Var2 = xf9Var;
                                        switch (b) {
                                            case 0:
                                                of9 of9Var4 = xf9Var2.e;
                                                of9Var4.r(of9Var4.s, !of9Var4.t, of9Var4.u);
                                                rr8Var2.run();
                                                return;
                                            case 1:
                                                of9 of9Var5 = xf9Var2.e;
                                                of9Var5.r(!of9Var5.s, of9Var5.t, of9Var5.u);
                                                rr8Var2.run();
                                                return;
                                            default:
                                                of9 of9Var6 = xf9Var2.e;
                                                of9Var6.r(of9Var6.s, of9Var6.t, !of9Var6.u);
                                                rr8Var2.run();
                                                return;
                                        }
                                    }
                                }, sc6.M0(2131749393, null), z);
                                a8VarArr[2] = K.B();
                            }
                            if (i3 > 1 && of9Var3.g()) {
                                boolean z2 = of9Var3.s;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        rr8 rr8Var2 = rr8Var;
                                        xf9 xf9Var2 = xf9Var;
                                        switch (b) {
                                            case 0:
                                                of9 of9Var4 = xf9Var2.e;
                                                of9Var4.r(of9Var4.s, !of9Var4.t, of9Var4.u);
                                                rr8Var2.run();
                                                return;
                                            case 1:
                                                of9 of9Var5 = xf9Var2.e;
                                                of9Var5.r(!of9Var5.s, of9Var5.t, of9Var5.u);
                                                rr8Var2.run();
                                                return;
                                            default:
                                                of9 of9Var6 = xf9Var2.e;
                                                of9Var6.r(of9Var6.s, of9Var6.t, !of9Var6.u);
                                                rr8Var2.run();
                                                return;
                                        }
                                    }
                                }, sc6.M0(2131749395, null), z2);
                                a8VarArr[1] = K.B();
                            }
                            if (i3 > 1 && of9Var3.f()) {
                                boolean z3 = of9Var3.u;
                                K.h(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r3;
                                        rr8 rr8Var2 = rr8Var;
                                        xf9 xf9Var2 = xf9Var;
                                        switch (b) {
                                            case 0:
                                                of9 of9Var4 = xf9Var2.e;
                                                of9Var4.r(of9Var4.s, !of9Var4.t, of9Var4.u);
                                                rr8Var2.run();
                                                return;
                                            case 1:
                                                of9 of9Var5 = xf9Var2.e;
                                                of9Var5.r(!of9Var5.s, of9Var5.t, of9Var5.u);
                                                rr8Var2.run();
                                                return;
                                            default:
                                                of9 of9Var6 = xf9Var2.e;
                                                of9Var6.r(of9Var6.s, of9Var6.t, !of9Var6.u);
                                                rr8Var2.run();
                                                return;
                                        }
                                    }
                                }, sc6.M0(2131749392, null), z3);
                                a8VarArr[3] = K.B();
                            }
                            K.t = false;
                            K.j0 = true;
                            K.d0(0.0f, gl.M(-8.0f));
                            xf9Var.o0(xf9Var.H, K);
                            return;
                        }
                        return;
                }
            }
        });
        gf9 gf9Var3 = new gf9(this.resourceProvider, context, true);
        this.I = gf9Var3;
        gf9Var3.setValue(sc6.M0(2131750340, null));
        X(this.I, false);
        this.I.setOnClickListener(new View.OnClickListener(this) {
            public final xf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                xf9 xf9Var = this.b;
                switch (b) {
                    case 0:
                        xf9Var.c0(context2);
                        return;
                    case 1:
                        xf9Var.d0(context2);
                        return;
                    default:
                        xf9Var.f0(context2);
                        return;
                }
            }
        });
        gf9 gf9Var4 = new gf9(this.resourceProvider, context, true);
        this.M = gf9Var4;
        gf9Var4.setValue(sc6.M0(2131750341, null));
        X(this.M, false);
        this.M.setOnClickListener(new View.OnClickListener(this) {
            public final xf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                xf9 xf9Var = this.b;
                switch (b) {
                    case 0:
                        xf9Var.c0(context2);
                        return;
                    case 1:
                        xf9Var.d0(context2);
                        return;
                    default:
                        xf9Var.f0(context2);
                        return;
                }
            }
        });
        gf9 gf9Var5 = new gf9(this.resourceProvider, context, true);
        this.N = gf9Var5;
        gf9Var5.setValue(sc6.M0(2131750333, null));
        X(this.N, true);
        this.N.setOnClickListener(new View.OnClickListener(this) {
            public final xf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view5) {
                byte b = r3;
                Context context2 = context;
                xf9 xf9Var = this.b;
                switch (b) {
                    case 0:
                        xf9Var.c0(context2);
                        return;
                    case 1:
                        xf9Var.d0(context2);
                        return;
                    default:
                        xf9Var.f0(context2);
                        return;
                }
            }
        });
        pk4 pk4Var = new pk4(getParentActivity());
        this.O = pk4Var;
        jpaVar.addView(pk4Var, que.c(-1.0f, -1));
        l0(false, false);
        return jpaVar;
    }

    public final void d0(Context context) {
        if (this.Y) {
            of9 of9Var = this.e;
            if (of9Var.h.isEmpty()) {
                return;
            }
            gv5 gv5Var = new gv5(this, this.M, false, false);
            gv5Var.t = false;
            gv5Var.j0 = true;
            gv5Var.d0(0.0f, gl.M(-8.0f));
            gv5Var.c0 = true;
            gv5Var.p = new xn1(gv5Var, (byte) 3);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(of9Var.h);
            Collections.sort(arrayList, new pe9(this, (byte) 0));
            m34 m34Var = new m34(this, new qe9(this, strArr, arrayList, (byte) 0), new re9(this, r13, (byte) 0), null, (byte) 4);
            m34Var.g3.r = false;
            hcc[] hccVarArr = {m34Var};
            m0(m34Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            nrb.s(imageView, pqb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            hu3 hu3Var = new hu3(context, this.resourceProvider);
            hu3Var.setTextSize(1, 16.0f);
            hu3Var.setInputType(573441);
            hu3Var.setRawInputType(573441);
            nrb.D(hu3Var, pqb.A6, this.resourceProvider);
            nrb.l(hu3Var, 30, pqb.G6, this.resourceProvider);
            hu3Var.setCursorSize(gl.M(19.0f));
            hu3Var.setCursorWidth(1.5f);
            hu3Var.setHint(sc6.M0(2131749948, null));
            nrb.X(hu3Var, pqb.E8, this.resourceProvider);
            hu3Var.setBackground(null);
            frameLayout.addView(hu3Var, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            hu3Var.addTextChangedListener(new qy(strArr, m34Var, false, (byte) 14));
            if (arrayList.size() > 8) {
                gv5Var.r(frameLayout, que.o(-1, 44));
                gv5Var.k();
            }
            if (!of9Var.l.isEmpty()) {
                gv5Var.b(2131232365, sc6.M0(2131745390, null), new se9(this, hccVarArr, gv5Var, (byte) 0), false);
            }
            gv5Var.q(m34Var);
            o0(this.M, gv5Var);
        }
    }

    public final void e0(af9 af9Var) {
        if (this.simpleActionBar.L) {
            return;
        }
        gv5 K = gv5.K(this, af9Var);
        af9Var.b(K, new me9(this, (byte) 2), new a88(this, af9Var, K, (byte) 23));
    }

    public final void f0(Context context) {
        if (this.Y) {
            of9 of9Var = this.e;
            if (of9Var.i.isEmpty()) {
                return;
            }
            gv5 gv5Var = new gv5(this, this.N, false, false);
            gv5Var.t = false;
            gv5Var.j0 = true;
            gv5Var.d0(0.0f, gl.M(-8.0f));
            gv5Var.c0 = true;
            gv5Var.p = new xn1(gv5Var, (byte) 6);
            String[] strArr = {""};
            ArrayList arrayList = new ArrayList(of9Var.i);
            Collections.sort(arrayList, new pe9(this, (byte) 2));
            m34 m34Var = new m34(this, new qe9(this, strArr, arrayList, (byte) 3), new re9(this, r14, (byte) 3), null, (byte) 5);
            m34Var.g3.r = false;
            hcc[] hccVarArr = {m34Var};
            m0(m34Var);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131232756);
            nrb.s(imageView, pqb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            frameLayout.addView(imageView, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
            hu3 hu3Var = new hu3(context, this.resourceProvider);
            hu3Var.setTextSize(1, 16.0f);
            hu3Var.setInputType(573441);
            hu3Var.setRawInputType(573441);
            nrb.D(hu3Var, pqb.A6, this.resourceProvider);
            nrb.l(hu3Var, 30, pqb.G6, this.resourceProvider);
            hu3Var.setCursorSize(gl.M(19.0f));
            hu3Var.setCursorWidth(1.5f);
            hu3Var.setHint(sc6.M0(2131749948, null));
            nrb.X(hu3Var, pqb.E8, this.resourceProvider);
            hu3Var.setBackground(null);
            frameLayout.addView(hu3Var, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
            hu3Var.addTextChangedListener(new qy(strArr, m34Var, false, (byte) 11));
            if (arrayList.size() > 8) {
                gv5Var.r(frameLayout, que.o(-1, 44));
                gv5Var.k();
            }
            if (!of9Var.m.isEmpty()) {
                gv5Var.b(2131232365, sc6.M0(2131745390, null), new se9(this, hccVarArr, gv5Var, (byte) 2), false);
            }
            gv5Var.q(m34Var);
            o0(this.N, gv5Var);
        }
    }

    public final void g0(Integer num) {
        this.simpleActionBar.setTitleMinSideInset(gl.M(6.0f) + num.intValue());
    }

    public final void h0() {
        if (this.Y) {
            ArrayList Y = Y();
            if (Y.size() <= 1 && this.e.b.size() <= 1) {
                return;
            }
            Activity parentActivity = getParentActivity();
            gv5 gv5Var = new gv5(this, this.G, false, false);
            gv5Var.t = false;
            gv5Var.j0 = true;
            gv5Var.d0(0.0f, gl.M(-8.0f));
            gv5Var.c0 = true;
            gv5Var.p = new xn1(gv5Var, (byte) 5);
            String[] strArr = {""};
            m34 m34Var = new m34(this, new qe9(this, strArr, Y, (byte) 2), new re9(this, r12, (byte) 2), null, (byte) 1);
            m34Var.g3.r = false;
            hcc[] hccVarArr = {m34Var};
            m0(m34Var);
            if (Y.size() > 8) {
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(2131232756);
                nrb.s(imageView, pqb.F8, getResourceProvider(), PorterDuff.Mode.SRC_IN);
                frameLayout.addView(imageView, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                hu3 hu3Var = new hu3(parentActivity, this.resourceProvider);
                hu3Var.setTextSize(1, 16.0f);
                hu3Var.setInputType(573441);
                hu3Var.setRawInputType(573441);
                nrb.D(hu3Var, pqb.A6, this.resourceProvider);
                nrb.l(hu3Var, 30, pqb.G6, this.resourceProvider);
                hu3Var.setCursorSize(gl.M(19.0f));
                hu3Var.setCursorWidth(1.5f);
                hu3Var.setHint(sc6.M0(2131749948, null));
                nrb.X(hu3Var, pqb.E8, this.resourceProvider);
                hu3Var.setBackground(null);
                frameLayout.addView(hu3Var, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                hu3Var.addTextChangedListener(new qy(strArr, m34Var, false, (byte) 12));
                gv5Var.r(frameLayout, que.o(-1, 44));
                gv5Var.k();
            }
            gv5Var.q(m34Var);
            o0(this.G, gv5Var);
        }
    }

    public final void i0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == pdc.h(this.currentAccount).e()) {
            this.e.q(tL_starGiftUnique);
            if (j == pdc.h(this.currentAccount).e()) {
                e31 b0 = e31.b0(this);
                TLRPC.Document document = tL_starGiftUnique.getDocument();
                String M0 = sc6.M0(2131752860, null);
                StringBuilder sb = new StringBuilder();
                sb.append(tL_starGiftUnique.title);
                sb.append(" #");
                w21 O = b0.O(document, M0, sc6.a0(null, null, 2131752861, uv6.m(tL_starGiftUnique.num, ',', sb)));
                O.s = false;
                O.j();
            } else {
                w21 O2 = e31.b0(this).O(tL_starGiftUnique.getDocument(), sc6.M0(2131752858, null), sc6.a0(null, null, 2131752859, fg3.r(this.currentAccount, j)));
                O2.s = false;
                O2.j();
            }
            this.O.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        xe9 xe9Var = new xe9(bundle, tL_starGiftUnique, j);
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof nx0) && z) {
                ((nx0) dialog).O0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(xe9Var, false, z);
            }
        } else {
            presentFragment(xe9Var, true, z);
        }
        gfc gfcVar = this.f;
        if (gfcVar != null) {
            gfcVar.a(Boolean.valueOf(z));
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().H0) && en2.h(getThemedColor(pqb.a7)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(hcc[] hccVarArr, tac tacVar, View view) {
        Object obj = tacVar.H;
        if (obj instanceof TL_stars.StarGift) {
            long j = ((TL_stars.StarGift) obj).id;
            of9 of9Var = this.e;
            ArrayList arrayList = new ArrayList(of9Var.b);
            if (arrayList.contains(Long.valueOf(j))) {
                if (arrayList.size() <= 1) {
                    gl.B3(-3.0f, view, null);
                    return;
                }
                arrayList.remove(Long.valueOf(j));
            } else {
                int f = ce7.s1(this.currentAccount).l4.w.f();
                if (arrayList.size() >= f) {
                    gl.B3(-3.0f, view, null);
                    e31.b0(this).Q(2131623982, 36, sc6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
                    return;
                }
                arrayList.add(Long.valueOf(j));
            }
            ArrayList arrayList2 = of9Var.b;
            if (!arrayList.isEmpty() && !arrayList.equals(arrayList2)) {
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                of9Var.g.clear();
                of9Var.h.clear();
                of9Var.i.clear();
                of9Var.k.clear();
                of9Var.l.clear();
                of9Var.m.clear();
                of9Var.j = 0L;
                of9Var.n();
                of9Var.p();
            }
            u0();
            q0();
            hcc hccVar = hccVarArr[0];
            if (hccVar != null) {
                hccVar.g3.O(true);
            }
        }
    }

    public final void k0(tac tacVar) {
        Object obj = tacVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            kxa kxaVar = new kxa(getParentActivity(), this.currentAccount, this.b, this.resourceProvider, null);
            kxaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.e);
            kxaVar.M2 = new ve9(this);
            showDialog(kxaVar);
        }
    }

    public final void l0(boolean z, boolean z2) {
        float f;
        if (this.Y == z) {
            return;
        }
        this.Y = z;
        ValueAnimator valueAnimator = this.Z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z = null;
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R, f);
            this.Z = ofFloat;
            ofFloat.addUpdateListener(new te9(this, (byte) 0));
            this.Z.setInterpolator(t43.h);
            this.Z.setDuration(420L);
            this.Z.start();
            return;
        }
        this.R = f;
        s0();
    }

    public final void n0(boolean z) {
        float f;
        if (this.S == null) {
            return;
        }
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.U;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.T = ofFloat;
        ofFloat.addUpdateListener(new te9(this, (byte) 1));
        this.T.setDuration(220L);
        this.T.setInterpolator(t43.f);
        this.T.start();
    }

    public final void o0(gf9 gf9Var, gv5 gv5Var) {
        if (!(gf9Var.getParent() instanceof FrameLayout)) {
            gv5Var.c0();
        } else {
            p0((FrameLayout) gf9Var.getParent(), gf9Var, true, gv5Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null && vnaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, gl.m);
        }
        this.P = i2;
        this.Q = Math.max(i4, gl.n);
        if (this.h == null) {
            return;
        }
        int M = gl.M(40.0f) + eg0.f(this.P);
        int M2 = gl.M(47.0f);
        int i5 = -eg0.e(this.P);
        int i6 = (-eg0.e(this.Q)) - M2;
        gl.w3(this.h, gl.M(7.33f), i5, gl.M(7.33f), i6);
        this.h.setPadding(0, (gl.M(4.0f) + M) - i5, 0, (gl.M(56.0f) + this.Q) - i6);
        this.n.getLayoutParams().height = gl.M(6.0f) + M;
        this.n.requestLayout();
        gl.w3(this.x, 0, a.getCurrentActionBarHeight() + this.P, 0, 0);
        ((FrameLayout.LayoutParams) this.s.getLayoutParams()).bottomMargin = this.Q;
        ((FrameLayout.LayoutParams) this.r.getLayoutParams()).bottomMargin = this.Q;
        this.s.requestLayout();
        this.r.requestLayout();
        s0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int p1 = pqb.p1(0.1f, getThemedColor(pqb.Fi));
            if (p1 != this.a0) {
                this.a0 = p1;
                TextView textView = this.w;
                if (textView != null) {
                    pqb.F1(textView.getBackground(), p1, true);
                }
                LinearLayout linearLayout = this.b0;
                if (linearLayout != null) {
                    pqb.F1(linearLayout.getBackground(), p1, true);
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p0(FrameLayout frameLayout, View view, boolean z, gv5 gv5Var) {
        foa simpleMenuOverlay = getSimpleMenuOverlay();
        b05 b05Var = this.W;
        if (b05Var == null) {
            b05Var = new b05(getBaseSimpleGlass(), this.V, this.resourceProvider, gl.M(6.0f));
            this.W = b05Var;
        }
        if (!b05Var.e(frameLayout, view, z, simpleMenuOverlay, gv5Var)) {
            gv5Var.c0();
        } else {
            simpleMenuOverlay.setOnClosed(new uc(gv5Var.F, (byte) 5));
        }
    }

    public final void q0() {
        String H;
        if (this.G == null) {
            return;
        }
        int size = this.e.b.size();
        gf9 gf9Var = this.G;
        if (size <= 1) {
            H = sc6.M0(2131749967, null);
        } else {
            H = sc6.H(',', "Gift2ResaleFilterCollections", size);
        }
        gf9Var.setValue(H);
    }

    public final void r0(boolean z) {
        float f;
        float f2;
        ot8 ot8Var = this.x;
        if (ot8Var == null || this.y == z) {
            return;
        }
        this.y = z;
        ot8Var.setVisibility(0);
        ViewPropertyAnimator animate = this.x.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.95f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.95f;
        }
        scaleX.scaleY(f3).setInterpolator(t43.h).setDuration(320L).setListener(new dg4((byte) 27, this, z)).start();
    }

    public final void s0() {
        int i;
        if (this.E == null) {
            return;
        }
        float f = this.R;
        float M = gl.M(47.0f) * f;
        this.E.setTranslationY((eg0.f(this.P) - gl.M(6.0f)) - M);
        this.E.setAlpha(1.0f - f);
        HorizontalScrollView horizontalScrollView = this.E;
        if (f >= 1.0f) {
            i = 8;
        } else {
            i = 0;
        }
        horizontalScrollView.setVisibility(i);
        float f2 = -M;
        this.h.setTranslationY(f2);
        this.n.setTranslationY(f2);
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            this.s.setTranslationY((-gl.M(52.0f)) * f);
            wq4.d(this.r, f);
        }
    }

    public final void t0() {
        String H;
        vna vnaVar = this.simpleActionBar;
        if (vnaVar == null) {
            return;
        }
        int i = this.e.f;
        if (i <= 0) {
            H = sc6.M0(2131749946, null);
        } else {
            H = sc6.H(',', "Gift2ListingsCount", i);
        }
        vnaVar.setSubtitle(H);
    }

    public final void u0() {
        if (this.simpleActionBar == null) {
            return;
        }
        ArrayList arrayList = this.e.b;
        int size = arrayList.size();
        String str = null;
        String str2 = this.d;
        if (size == 1) {
            int i = 0;
            long longValue = ((Long) arrayList.get(0)).longValue();
            ArrayList arrayList2 = wza.v(this.currentAccount, false).H;
            int size2 = arrayList2.size();
            while (true) {
                if (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    if (starGift.id == longValue && !TextUtils.isEmpty(starGift.title)) {
                        str = starGift.title;
                        break;
                    }
                } else if (longValue == this.c) {
                    str = str2;
                }
            }
        }
        if (str == null) {
            if (arrayList.size() != 1) {
                str2 = sc6.H(',', "Gift2ResaleCollectionsTitle", arrayList.size());
            }
            str = str2;
        }
        this.simpleActionBar.setTitle(str);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v0(float f, int i) {
    }
}
