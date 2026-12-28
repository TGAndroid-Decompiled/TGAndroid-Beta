package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yk1 extends msa implements tie {
    public static yk1 w1;
    public static HashMap x1;
    public final RelativeSizeSpan A0;
    public final vo B0;
    public final vo C0;
    public final v61 D0;
    public int E0;
    public final t1 F0;
    public TL_stars.StarsAmount G0;
    public final vo H0;
    public final vo I0;
    public final nk1 J0;
    public final so2[] K0;
    public final LinearLayout L0;
    public final v61 M0;
    public final ou0 N0;
    public boolean O0;
    public boolean P0;
    public long Q0;
    public final wc R0;
    public n41 S0;
    public boolean T0;
    public int U0;
    public Runnable V0;
    public final cu8 W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final t4f a1;
    public final FrameLayout b1;
    public DecimalFormat c1;
    public final uk1 d1;
    public final boolean e1;
    public final boolean f1;
    public final c65 g1;
    public SpannableStringBuilder h1;
    public final ek1 i1;
    public double j1;
    public double k1;
    public a l1;
    public boolean m1;
    public boolean n1;
    public m9b o1;
    public final z9b p0;
    public m9b p1;
    public final wie q0;
    public m9b q1;
    public final int r0;
    public boolean r1;
    public final long s0;
    public final vk1 s1;
    public ahd t0;
    public final vk1 t1;
    public int u0;
    public final vk1 u1;
    public final SpannableStringBuilder v0;
    public final dk1 v1;
    public final SpannableStringBuilder w0;
    public final SpannableStringBuilder x0;
    public final SpannableStringBuilder y0;
    public final t1 z0;

    public yk1(Activity activity, z9b z9bVar, int i, long j, wie wieVar, c65 c65Var, boolean z, boolean z2) {
        super(activity);
        this.G0 = TL_stars.StarsAmount.ofStars(0L);
        this.K0 = new so2[1];
        this.O0 = false;
        this.P0 = true;
        this.T0 = true;
        this.U0 = -1;
        this.m1 = false;
        this.n1 = false;
        this.r1 = false;
        String M0 = ki6.M0(2131748018, null);
        vk1 vk1Var = new vk1();
        vk1Var.a = false;
        vk1Var.b = "TON";
        vk1Var.h = "XTR";
        vk1Var.c = M0;
        this.s1 = vk1Var;
        String M02 = ki6.M0(2131748017, null);
        vk1 vk1Var2 = new vk1();
        vk1Var2.a = false;
        vk1Var2.b = "TON";
        vk1Var2.h = "XTR";
        vk1Var2.c = M02;
        this.t1 = vk1Var2;
        String M03 = ki6.M0(2131748016, null);
        vk1 vk1Var3 = new vk1();
        vk1Var3.a = false;
        vk1Var3.b = "TON";
        vk1Var3.h = "XTR";
        vk1Var3.c = M03;
        this.u1 = vk1Var3;
        this.v1 = new dk1(this, (byte) 7);
        this.g1 = c65Var;
        this.e1 = z;
        this.f1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.c1 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.c1.setMaximumFractionDigits(12);
        this.c1.setGroupingUsed(false);
        this.p0 = z9bVar;
        this.q0 = wieVar;
        this.r0 = i;
        this.s0 = j;
        long j2 = -j;
        tub O0 = gj7.w1(i).O0(Long.valueOf(j2));
        if (O0 != null) {
            this.u0 = O0.level;
        }
        gj7.w1(i).I0().a(j, new mg2(this, (byte) 14));
        I(false);
        if (z) {
            ?? tLMethod = new TLMethod();
            tLMethod.dark = aje.I.o();
            tLMethod.ton = true;
            tLMethod.peer = gj7.w1(i).n1(j);
            vub P0 = gj7.w1(i).P0(j2);
            if (P0 != null) {
                boolean z3 = P0.restricted_sponsored;
                this.m1 = z3;
                this.n1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hk1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        tub O02 = gj7.w1(i).O0(Long.valueOf(j2));
        this.v0 = nm.I2(nm.S2(ki6.a0(null, null, 2131748033, 50), -1, 3, new fx0(z9bVar, activity, wieVar, (byte) 20), wieVar), true);
        this.w0 = nm.I2(nm.S2(ki6.M0(gj7.w1(i).r4.j3.f ? 2131748039 : 2131748037, null), -1, 3, new dk1(this, (byte) 0), null), true);
        this.x0 = nm.I2(nm.S2(ki6.M0(z2 ? z ? 2131748013 : 2131748015 : 2131748011, null), -1, 3, new ek1(this, z2 ? z ? 2131748012 : 2131748014 : 2131748010, (byte) 0), wieVar), true);
        this.y0 = nm.I2(nm.S2(ki6.M0(pe2.V(O02) ? 2131748006 : 2131748005, null), -1, 0, new dk1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new pp6(this, (byte) 15));
        this.W0 = new cu8((byte) 10, activity, this);
        uk1 uk1Var = new uk1(this, activity, i, j, z9bVar.getClassGuid(), new dk1(this, (byte) 2), wieVar);
        this.d1 = uk1Var;
        t1 t1Var = new t1((byte) 4, activity, false);
        this.z0 = t1Var;
        t1Var.setOrientation(1);
        int i2 = aje.X5;
        cke.h(i2, wieVar, t1Var);
        t1Var.setPadding(0, 0, 0, nm.M(17.0f));
        vo voVar = new vo(activity, false, true, true);
        this.B0 = voVar;
        voVar.setTypeface(nm.o());
        int i3 = aje.A6;
        cke.U(voVar, i3, wieVar);
        voVar.setTextSize(nm.M(32.0f));
        voVar.setGravity(17);
        this.A0 = new RelativeSizeSpan(0.6770833f);
        t1Var.addView(voVar, nqh.t(-1, 38, 49, 22, 15, 22, 0));
        vo voVar2 = new vo(activity, true, true, true);
        this.C0 = voVar2;
        voVar2.setGravity(17);
        int i4 = aje.s6;
        cke.U(voVar2, i4, wieVar);
        voVar2.setTextSize(nm.M(14.0f));
        t1Var.addView(voVar2, nqh.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        v61 v61Var = new v61(wieVar, activity, true);
        v61Var.setRoundRadius(24);
        this.D0 = v61Var;
        v61Var.setEnabled(gj7.w1(i).r4.j3.f);
        v61Var.i(ki6.M0(2131747985, null), false, true);
        v61Var.setVisibility(8);
        v61Var.setOnClickListener(new gd1(this, z9bVar, (byte) 3));
        t1Var.addView(v61Var, nqh.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var2 = new t1((byte) 5, activity, false);
        this.F0 = t1Var2;
        t1Var2.setOrientation(1);
        cke.h(i2, wieVar, t1Var2);
        t1Var2.setPadding(0, 0, 0, nm.M(17.0f));
        vo voVar3 = new vo(activity, false, true, true);
        this.H0 = voVar3;
        voVar3.setTypeface(nm.o());
        cke.U(voVar3, i3, wieVar);
        voVar3.setTextSize(nm.M(32.0f));
        voVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        t1Var2.addView(voVar3, nqh.t(-1, 38, 49, 22, 15, 22, 0));
        vo voVar4 = new vo(activity, true, true, true);
        this.I0 = voVar4;
        voVar4.setGravity(17);
        cke.U(voVar4, i4, wieVar);
        voVar4.setTextSize(nm.M(14.0f));
        t1Var2.addView(voVar4, nqh.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ou0 ou0Var = new ou0((byte) 1, activity, this);
        this.N0 = ou0Var;
        ou0Var.setVisibility(8);
        ou0Var.setText(ki6.M0(2131752896, null));
        ou0Var.setLeftPadding(nm.M(36.0f));
        wc wcVar = new wc(activity, (byte) 2);
        this.R0 = wcVar;
        wcVar.setFocusable(false);
        cke.X(wcVar, i3, wieVar);
        wcVar.setCursorSize(nm.M(20.0f));
        wcVar.setCursorWidth(1.5f);
        wcVar.setBackground(null);
        wcVar.setTextSize(1, 18.0f);
        wcVar.setMaxLines(1);
        int M = nm.M(16.0f);
        wcVar.setPadding(nm.M(6.0f), M, M, M);
        wcVar.setInputType(2);
        wcVar.setTypeface(Typeface.DEFAULT);
        cke.C(wcVar, aje.fg, wieVar);
        cke.l(wcVar, 36, aje.gg, wieVar);
        wcVar.setGravity(ki6.a0 ? 5 : 3);
        wcVar.setOnFocusChangeListener(new lu0(this, (byte) 1));
        wcVar.addTextChangedListener(new mk1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout.addView(imageView, nqh.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(wcVar, nqh.p(-1, -2, 1.0f, 119));
        ou0Var.e(wcVar);
        ou0Var.addView(linearLayout, nqh.e(-1, -2, 48));
        t1Var2.addView(ou0Var, nqh.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.L0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? v61Var2 = new v61(wieVar, activity, true);
        v61Var2.setRoundRadius(24);
        this.J0 = v61Var2;
        v61Var2.setEnabled(false);
        v61Var2.i(ki6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        v61Var2.setVisibility(0);
        v61Var2.setOnClickListener(new yf(this, i, z9bVar, (byte) 1));
        v61 v61Var3 = new v61(wieVar, activity, true);
        v61Var3.setRoundRadius(24);
        this.M0 = v61Var3;
        v61Var3.setEnabled(false);
        v61Var3.i(ki6.M0(2131748008, null), false, true);
        v61Var3.setOnClickListener(new wi(this, i, j, activity));
        linearLayout2.addView((View) v61Var2, nqh.p(-1, 48, 1.0f, 119));
        if (pe2.V(O02)) {
            linearLayout2.addView(new Space(activity), nqh.p(8, 48, 0.0f, 119));
            linearLayout2.addView(v61Var3, nqh.p(-1, 48, 1.0f, 119));
        }
        t1Var2.addView(linearLayout2, nqh.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        wcVar.setOnEditorActionListener(new zg(this, z9bVar, (byte) 1));
        this.i1 = new ek1(this, i, (byte) 2);
        t4f t4fVar = new t4f(z9bVar, new d(this, (byte) 24), new ck1(this), new pn0(this, (byte) 24));
        this.a1 = t4fVar;
        ih2 ih2Var = new ih2((Object) this, (byte) 5);
        t4fVar.i3 = ih2Var;
        t4fVar.setLayoutManager(ih2Var);
        t4fVar.setClipToPadding(false);
        t4fVar.z1();
        t4fVar.setCaptureSectionsDecoratorAllowed(true);
        t4fVar.j3.r = false;
        v(t4fVar, new ck1(this));
        y(uk1Var, uk1Var.b, new pn0((byte) 23));
        z(uk1Var.d);
        uk1Var.d.setLayoutParams(nqh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (c65Var != null) {
            c65Var.b(t4fVar);
        }
        LinearLayout m = rh4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b1 = frameLayout;
        cke.h(aje.U6, wieVar, frameLayout);
        frameLayout.addView(m, nqh.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624240, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        int i5 = aje.xj;
        cke.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(ki6.M0(2131748416, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = aje.yj;
        cke.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(ki6.M0(2131748415, null));
        textView2.setGravity(1);
        m.addView((View) imageView2, nqh.t(120, 120, 1, 0, 0, 0, 20));
        m.addView(textView, nqh.t(-2, -2, 1, 0, 0, 0, 10));
        m.addView(textView2, nqh.r(-2, -2, 1));
        addView(frameLayout, nqh.e(-1, -1, 119));
    }

    public static dz0 J(wie wieVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        dz0 h = g59.h(1, wieVar, context, false);
        LinearLayout j = g59.j(context, 1);
        j.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231622);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = nm.M(80.0f);
        int i10 = aje.xi;
        ShapeDrawable I = aje.I(M, aje.u0(i10, wieVar));
        yje M2 = cke.M(i10);
        imageView.setBackground(I);
        cke.j(imageView, I, M2, null, wieVar);
        j.addView(imageView, nqh.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        du2.t(textView, 1, 20.0f);
        int i11 = aje.A6;
        cke.X(textView, i11, wieVar);
        if (z) {
            i = 2131752981;
        } else {
            i = 2131748023;
        }
        textView.setText(ki6.M0(i, null));
        j.addView(textView, nqh.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131752990;
        } else {
            i2 = 2131748032;
        }
        String M0 = ki6.M0(i2, null);
        if (z) {
            i3 = 2131752989;
        } else {
            i3 = 2131748031;
        }
        j.addView(new a6(context, 2131232103, M0, ki6.M0(i3, null), wieVar), nqh.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131752988;
        } else {
            i4 = 2131748030;
        }
        String M02 = ki6.M0(i4, null);
        if (z) {
            i5 = 2131752987;
        } else {
            i5 = 2131748029;
        }
        j.addView(new a6(context, 2131231827, M02, ki6.M0(i5, null), wieVar), nqh.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131752986;
        } else {
            i6 = 2131748028;
        }
        String M03 = ki6.M0(i6, null);
        if (z) {
            i7 = 2131752985;
        } else {
            i7 = 2131748027;
        }
        j.addView(new a6(context, 2131231837, M03, ki6.M0(i7, null), wieVar), nqh.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        cke.h(aje.X6, wieVar, view);
        j.addView(view, nqh.n(1.0f / nm.p, -1, 55, 12, 0, 12, 0));
        mn mnVar = new mn(context);
        mnVar.setGravity(17);
        mnVar.setTextSize(1, 20.0f);
        mnVar.setTypeface(nm.o());
        cke.X(mnVar, i11, wieVar);
        SpannableString spannableString = new SpannableString("💎");
        so2 so2Var = new so2(2131231971, 0);
        so2Var.d = false;
        so2Var.L = 0.9f;
        so2Var.M = 0.9f;
        so2Var.b(mnVar.getPaint().getFontMetricsInt());
        so2Var.K = 0.9f;
        spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131752982;
        } else {
            i8 = 2131748024;
        }
        mnVar.setText(nm.L2(ki6.M0(i8, null), spannableString, "💎"));
        j.addView(mnVar, nqh.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        kd6 kd6Var = new kd6(context, wieVar);
        kd6Var.setGravity(17);
        kd6Var.setTextSize(1, 14.0f);
        cke.X(kd6Var, i11, wieVar);
        cke.G(kd6Var, aje.Rc, wieVar);
        if (z) {
            i9 = 2131752983;
        } else {
            i9 = 2131748025;
        }
        kd6Var.setText(nm.d4(nm.X2(ki6.M0(i9, null)), new a6f(context, z, (byte) 8)));
        j.addView(kd6Var, nqh.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        v61 h2 = emb.h(24, wieVar, context, true);
        h2.i(ki6.M0(2131749190, null), false, true);
        h2.setOnClickListener(new ki(h, (byte) 2));
        j.addView(h2, nqh.t(-1, 48, 55, 10, 25, 10, 14));
        h.Q = j;
        return h;
    }

    public static SpannableStringBuilder L(CharSequence charSequence, TextPaint textPaint, float f, float f2, boolean z) {
        int i;
        if (x1 == null) {
            x1 = new HashMap();
        }
        int i2 = textPaint.getFontMetricsInt().bottom;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i3 = ((i2 * i) * ((int) (f * 100.0f))) - ((int) (100.0f * f2));
        SpannableString spannableString = (SpannableString) x1.get(Integer.valueOf(i3));
        if (spannableString == null) {
            spannableString = new SpannableString("T");
            if (z) {
                so2 so2Var = new so2(2131231971, 0);
                so2Var.d = false;
                so2Var.L = f;
                so2Var.M = f;
                so2Var.a(aje.i6);
                so2Var.b(textPaint.getFontMetricsInt());
                so2Var.K = 0.9f;
                spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
            } else {
                so2 so2Var2 = new so2(2131231969, 0);
                so2Var2.d = false;
                so2Var2.L = f;
                so2Var2.M = f;
                so2Var2.s = f2;
                so2Var2.K = 0.95f;
                spannableString.setSpan(so2Var2, 0, spannableString.length(), 33);
            }
            x1.put(Integer.valueOf(i3), spannableString);
        }
        return nm.N2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, wie wieVar) {
        long j2;
        String M0;
        long j3;
        long j4;
        long j5;
        char c;
        boolean z;
        boolean z2;
        int i2;
        String str;
        String r;
        tub tubVar;
        dz0 h = g59.h(1, wieVar, context, false);
        LinearLayout j6 = g59.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = ki6.M0(2131747995, null);
            j2 = 0;
            j3 = tL_broadcastRevenueTransactionWithdrawal.date;
            j4 = tL_broadcastRevenueTransactionWithdrawal.amount;
            boolean z4 = tL_broadcastRevenueTransactionWithdrawal.pending;
            z2 = tL_broadcastRevenueTransactionWithdrawal.failed;
            z = z4;
            j5 = 0;
            c = 65535;
        } else {
            j2 = 0;
            if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
                TL_stats.TL_broadcastRevenueTransactionProceeds tL_broadcastRevenueTransactionProceeds = (TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction;
                M0 = ki6.M0(2131747997, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = ki6.M0(2131747996, null);
                j3 = tL_broadcastRevenueTransactionRefund.from_date;
                j4 = tL_broadcastRevenueTransactionRefund.amount;
                j5 = 0;
            } else {
                return;
            }
            c = 1;
            z = false;
            z2 = false;
        }
        long j7 = j4;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setMaximumFractionDigits(12);
        decimalFormat.setGroupingUsed(false);
        TextView textView = new TextView(context);
        textView.setGravity(17);
        vs8.w(textView, 1, 18.0f);
        if (c < 0) {
            i2 = aje.k7;
        } else {
            i2 = aje.f8;
        }
        cke.X(textView, i2, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (c < 0) {
            str = "-";
        } else {
            str = "+";
        }
        spannableStringBuilder.append((CharSequence) str);
        long j8 = j3;
        spannableStringBuilder.append((CharSequence) decimalFormat.format(Math.round((Math.abs(j7) / 1.0E9d) * 100000.0d) / 100000.0d));
        spannableStringBuilder.append((CharSequence) " TON");
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.3333334f), 0, indexOf, 33);
        }
        textView.setText(spannableStringBuilder);
        j6.addView(textView, nqh.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        cke.X(textView2, aje.s6, wieVar);
        if (z) {
            textView2.setText(ki6.M0(2131747992, null));
        } else if (j8 == j2) {
            textView2.setText(ki6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(ki6.Q(j8));
        } else {
            textView2.setText(ki6.Q(j8) + " - " + ki6.Q(j5));
        }
        if (z2) {
            cke.X(textView2, aje.k7, wieVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", ki6.M0(2131747993, null)));
        }
        j6.addView(textView2, nqh.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        vs8.w(textView3, 1, 14.0f);
        cke.X(textView3, aje.A6, wieVar);
        textView3.setText(M0);
        j6.addView(textView3, nqh.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = nm.M(28.0f);
            int M2 = nm.M(28.0f);
            int i3 = aje.Li;
            ShapeDrawable a0 = aje.a0(M, M2, aje.u0(i3, wieVar));
            yje M3 = cke.M(i3);
            frameLayout.setBackground(a0);
            cke.j(frameLayout, a0, M3, null, wieVar);
            if (j < j2) {
                tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    r = "";
                    tubVar = O0;
                } else {
                    r = O0.title;
                    tubVar = O0;
                }
            } else {
                qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
                r = n6f.r(b2);
                tubVar = b2;
            }
            cg0 cg0Var = new cg0(context);
            cg0Var.setRoundRadius(nm.M(28.0f));
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.n(tubVar);
            cg0Var.g(tubVar, sd0Var);
            frameLayout.addView(cg0Var, nqh.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            cke.X(textView4, aje.d5, wieVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, nqh.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, nqh.t(-2, 28, 1, 42, 10, 42, 0));
        }
        v61 h2 = emb.h(24, wieVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                h2.i(ki6.M0(2131747994, null), false, true);
                h2.setOnClickListener(new gd1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(h2, nqh.t(-1, 48, 55, 18, 30, 18, 14));
                h.Q = j6;
                h.show();
            }
        }
        h2.i(ki6.M0(2131747396, null), false, true);
        h2.setOnClickListener(new ki(h, (byte) 3));
        j6.addView(h2, nqh.t(-1, 48, 55, 18, 30, 18, 14));
        h.Q = j6;
        h.show();
    }

    public final void E(egd egdVar) {
        boolean z;
        FrameLayout frameLayout;
        dm1 dm1Var;
        ArrayList arrayList;
        if (this.q1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.k1 = egdVar.usd_rate;
        m9b o0 = z9b.o0(egdVar.revenue_graph, ki6.M0(2131748034, null), 2, false);
        this.q1 = o0;
        if (o0 != null && (dm1Var = o0.d) != null && (arrayList = dm1Var.d) != null && !arrayList.isEmpty() && this.q1.d.d.get(0) != null) {
            ((cm1) this.q1.d.d.get(0)).g = aje.Tj;
            this.q1.d.h = (float) ((1.0d / this.k1) / 100.0d);
        }
        M(false, egdVar.status);
        if (!this.e1 && (frameLayout = this.b1) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(h63.h).withEndAction(new dk1(this, (byte) 4)).start();
        }
        t4f t4fVar = this.a1;
        if (t4fVar != null) {
            t4fVar.j3.O(!z);
            if (z) {
                t4fVar.B0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.e1 && this.r1 && gj7.g1().getBoolean("monetizationadshint", true)) {
            this.p0.showDialog(J(this.q0, getContext(), false));
            gj7.g1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, y2c y2cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod<?> tLMethod;
        z9b z9bVar = this.p0;
        if (z9bVar != null) {
            Activity parentActivity = z9bVar.getParentActivity();
            int i = this.r0;
            qzc f = b6f.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.s0;
                if (z) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.ton = false;
                    tLMethod2.peer = gj7.w1(i).n1(j);
                    y2c y2cVar2 = y2cVar;
                    if (y2cVar == null) {
                        y2cVar2 = new TLObject();
                    }
                    tLMethod2.password = y2cVar2;
                    tLMethod2.flags |= 2;
                    tLMethod2.amount = this.Q0;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.ton = true;
                    tLMethod3.peer = gj7.w1(i).n1(j);
                    y2c y2cVar3 = y2cVar;
                    if (y2cVar == null) {
                        y2cVar3 = new TLObject();
                    }
                    tLMethod3.password = y2cVar3;
                    tLMethod = tLMethod3;
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ik1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
            }
        }
    }

    public final boolean H(float f, float f2) {
        if (this.b1.getVisibility() != 0 && c() && f >= 0.0f && f < getWidth() && f2 >= getTabsTop() && f2 < getHeight()) {
            return true;
        }
        return false;
    }

    public final void I(boolean z) {
        if (!this.f1) {
            return;
        }
        int i = this.r0;
        bv0 g = bv0.g(i);
        long j = this.s0;
        egd h = g.h(j, z);
        if (h != null) {
            nm.h3(new nj1(this, h, (byte) 2));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gj7.w1(i).n1(j);
        tLMethod.dark = aje.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hk1(this, (byte) 2));
    }

    public final void K() {
        uk1 uk1Var = this.d1;
        dk1 dk1Var = uk1Var.h;
        boolean[] zArr = uk1Var.x;
        boolean a = uk1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    uk1Var.r.clear();
                    uk1Var.n = "";
                } else {
                    uk1Var.s.clear();
                    uk1Var.w = "";
                }
                zArr[i] = false;
                uk1Var.c(i);
            }
        }
        if (uk1Var.a() != a && dk1Var != null) {
            uk1Var.e();
            dk1Var.run();
        }
    }

    public final void M(boolean z, pqc pqcVar) {
        vk1 vk1Var;
        int i;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        o4f o4fVar;
        long j;
        vk1 vk1Var2;
        int i5;
        int i6;
        yk1 yk1Var = this;
        vk1 vk1Var3 = yk1Var.u1;
        vk1 vk1Var4 = yk1Var.t1;
        vo voVar = yk1Var.C0;
        RelativeSizeSpan relativeSizeSpan = yk1Var.A0;
        vo voVar2 = yk1Var.B0;
        vk1 vk1Var5 = yk1Var.s1;
        if (z) {
            if (yk1Var.e1) {
                vk1Var5.a = true;
                long j2 = pqcVar.available_balance.amount;
                vk1Var5.d = j2;
                double d = j2 / 1.0E9d;
                vk1Var5.e = (long) (yk1Var.j1 * d * 100.0d);
                if (yk1Var.c1 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    vk1Var2 = vk1Var3;
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    yk1Var.c1 = decimalFormat;
                    decimalFormat.setMinimumFractionDigits(2);
                    i5 = 6;
                    yk1Var.c1.setMaximumFractionDigits(6);
                    yk1Var.c1.setGroupingUsed(false);
                } else {
                    vk1Var2 = vk1Var3;
                    i5 = 6;
                }
                DecimalFormat decimalFormat2 = yk1Var.c1;
                if (d > 1.5d) {
                    i5 = 2;
                }
                decimalFormat2.setMaximumFractionDigits(i5);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + yk1Var.c1.format(d), voVar2.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                voVar2.setText(spannableStringBuilder);
                voVar.setText("≈" + ck0.h().e(j, "USD"));
                vk1Var5.f = "USD";
                vk1Var4.a = true;
                long j3 = pqcVar.current_balance.amount;
                vk1Var4.d = j3;
                yk1Var = this;
                double d2 = yk1Var.j1;
                vk1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
                vk1Var4.f = "USD";
                vk1 vk1Var6 = vk1Var2;
                vk1Var6.a = true;
                long j4 = pqcVar.overall_revenue.amount;
                vk1Var6.d = j4;
                vk1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                vk1Var6.f = "USD";
                yk1Var.r1 = true;
                if (pqcVar.available_balance.amount > 0 && pqcVar.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                yk1Var.D0.setVisibility(i6);
            } else {
                return;
            }
        } else {
            double d3 = yk1Var.k1;
            if (d3 != 0.0d) {
                vk1Var5.g = true;
                TL_stars.StarsAmount starsAmount3 = pqcVar.available_balance;
                vk1Var5.i = starsAmount3;
                vk1Var5.j = (long) (starsAmount3.amount * d3 * 100.0d);
                int i7 = pqcVar.next_withdrawal_at;
                nk1 nk1Var = yk1Var.J0;
                if (voVar2 != null && voVar != null) {
                    vk1Var = vk1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(s7b.j1(false, TextUtils.concat("XTR ", s7b.P0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    yk1Var.G0 = starsAmount3;
                    yk1Var.H0.setText(spannableStringBuilder2);
                    yk1Var.I0.setText("≈" + ck0.h().e((long) (yk1Var.k1 * starsAmount3.amount * 100.0d), "USD"));
                    if (starsAmount3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    yk1Var.N0.setVisibility(i4);
                    if (yk1Var.P0) {
                        yk1Var.O0 = true;
                        long j5 = starsAmount3.amount;
                        yk1Var.Q0 = j5;
                        String l = Long.toString(j5);
                        wc wcVar = yk1Var.R0;
                        wcVar.setText(l);
                        wcVar.setSelection(wcVar.getText().length());
                        i = 0;
                        yk1Var.O0 = false;
                        if (yk1Var.Q0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        nk1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    v61 v61Var = yk1Var.M0;
                    if (v61Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        v61Var.setEnabled(z2);
                    }
                    yk1Var.E0 = i7;
                    ek1 ek1Var = yk1Var.i1;
                    nm.r(ek1Var);
                    ek1Var.run();
                } else {
                    vk1Var = vk1Var3;
                    i = 0;
                }
                vk1Var5.f = "USD";
                vk1Var4.g = true;
                vk1Var4.i = pqcVar.current_balance;
                double d4 = yk1Var.k1;
                vk1Var4.j = (long) (starsAmount.amount * d4 * 100.0d);
                vk1Var4.f = "USD";
                vk1 vk1Var7 = vk1Var;
                vk1Var7.g = true;
                vk1Var7.i = pqcVar.overall_revenue;
                vk1Var7.j = (long) (starsAmount2.amount * d4 * 100.0d);
                vk1Var7.f = "USD";
                yk1Var.r1 = true;
                LinearLayout linearLayout = yk1Var.L0;
                if (linearLayout != null) {
                    if (pqcVar.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (nk1Var != null) {
                    if (pqcVar.available_balance.amount <= 0) {
                        boolean z4 = y21.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    nk1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        t4f t4fVar = yk1Var.a1;
        if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
            o4fVar.O(true);
        }
    }

    public View getTransactionTabs() {
        return this.d1.d;
    }

    @Override
    public final void onAttachedToWindow() {
        w1 = this;
        super.onAttachedToWindow();
        F();
    }

    @Override
    public final void onDetachedFromWindow() {
        w1 = null;
        super.onDetachedFromWindow();
        a aVar = this.l1;
        if (aVar != null) {
            aVar.setCastShadows(true);
        }
    }

    public void setActionBar(a aVar) {
        this.l1 = aVar;
    }

    public void setTabsPinnedChangedListener(Runnable runnable) {
        this.V0 = runnable;
    }

    @Override
    public final void updateColors() {
        try {
            wc wcVar = this.R0;
            if (wcVar != null) {
                wcVar.setHandlesColor(aje.u0(aje.gg, this.q0));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
