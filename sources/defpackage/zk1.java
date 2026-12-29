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
public final class zk1 extends fua implements rle {
    public static zk1 w1;
    public static HashMap x1;
    public final RelativeSizeSpan A0;
    public final vo B0;
    public final vo C0;
    public final w61 D0;
    public int E0;
    public final t1 F0;
    public TL_stars.StarsAmount G0;
    public final vo H0;
    public final vo I0;
    public final ok1 J0;
    public final to2[] K0;
    public final LinearLayout L0;
    public final w61 M0;
    public final ou0 N0;
    public boolean O0;
    public boolean P0;
    public long Q0;
    public final wc R0;
    public o41 S0;
    public boolean T0;
    public int U0;
    public Runnable V0;
    public final vv8 W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final l8f a1;
    public final FrameLayout b1;
    public DecimalFormat c1;
    public final vk1 d1;
    public final boolean e1;
    public final boolean f1;
    public final d65 g1;
    public SpannableStringBuilder h1;
    public final fk1 i1;
    public double j1;
    public double k1;
    public a l1;
    public boolean m1;
    public boolean n1;
    public fbb o1;
    public final sbb p0;
    public fbb p1;
    public final ule q0;
    public fbb q1;
    public final int r0;
    public boolean r1;
    public final long s0;
    public final wk1 s1;
    public ujd t0;
    public final wk1 t1;
    public int u0;
    public final wk1 u1;
    public final SpannableStringBuilder v0;
    public final ek1 v1;
    public final SpannableStringBuilder w0;
    public final SpannableStringBuilder x0;
    public final SpannableStringBuilder y0;
    public final t1 z0;

    public zk1(Activity activity, sbb sbbVar, int i, long j, ule uleVar, d65 d65Var, boolean z, boolean z2) {
        super(activity);
        this.G0 = TL_stars.StarsAmount.ofStars(0L);
        this.K0 = new to2[1];
        this.O0 = false;
        this.P0 = true;
        this.T0 = true;
        this.U0 = -1;
        this.m1 = false;
        this.n1 = false;
        this.r1 = false;
        String M0 = fj6.M0(2131747985, null);
        wk1 wk1Var = new wk1();
        wk1Var.a = false;
        wk1Var.b = "TON";
        wk1Var.h = "XTR";
        wk1Var.c = M0;
        this.s1 = wk1Var;
        String M02 = fj6.M0(2131747984, null);
        wk1 wk1Var2 = new wk1();
        wk1Var2.a = false;
        wk1Var2.b = "TON";
        wk1Var2.h = "XTR";
        wk1Var2.c = M02;
        this.t1 = wk1Var2;
        String M03 = fj6.M0(2131747983, null);
        wk1 wk1Var3 = new wk1();
        wk1Var3.a = false;
        wk1Var3.b = "TON";
        wk1Var3.h = "XTR";
        wk1Var3.c = M03;
        this.u1 = wk1Var3;
        this.v1 = new ek1(this, (byte) 7);
        this.g1 = d65Var;
        this.e1 = z;
        this.f1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.c1 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.c1.setMaximumFractionDigits(12);
        this.c1.setGroupingUsed(false);
        this.p0 = sbbVar;
        this.q0 = uleVar;
        this.r0 = i;
        this.s0 = j;
        long j2 = -j;
        bxb O0 = mk7.w1(i).O0(Long.valueOf(j2));
        if (O0 != null) {
            this.u0 = O0.level;
        }
        mk7.w1(i).I0().a(j, new ng2(this, (byte) 14));
        I(false);
        if (z) {
            ?? tLMethod = new TLMethod();
            tLMethod.dark = yle.I.o();
            tLMethod.ton = true;
            tLMethod.peer = mk7.w1(i).n1(j);
            dxb P0 = mk7.w1(i).P0(j2);
            if (P0 != null) {
                boolean z3 = P0.restricted_sponsored;
                this.m1 = z3;
                this.n1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ik1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        bxb O02 = mk7.w1(i).O0(Long.valueOf(j2));
        this.v0 = nm.I2(nm.S2(fj6.a0(null, null, 2131748000, 50), -1, 3, new kw0(sbbVar, activity, uleVar, (byte) 21), uleVar), true);
        this.w0 = nm.I2(nm.S2(fj6.M0(mk7.w1(i).r4.l3.f ? 2131748006 : 2131748004, null), -1, 3, new ek1(this, (byte) 0), null), true);
        this.x0 = nm.I2(nm.S2(fj6.M0(z2 ? z ? 2131747980 : 2131747982 : 2131747978, null), -1, 3, new fk1(this, z2 ? z ? 2131747979 : 2131747981 : 2131747977, (byte) 0), uleVar), true);
        this.y0 = nm.I2(nm.S2(fj6.M0(qe2.V(O02) ? 2131747973 : 2131747972, null), -1, 0, new ek1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new kq6(this, (byte) 15));
        this.W0 = new vv8((byte) 10, activity, this);
        vk1 vk1Var = new vk1(this, activity, i, j, sbbVar.getClassGuid(), new ek1(this, (byte) 2), uleVar);
        this.d1 = vk1Var;
        t1 t1Var = new t1((byte) 4, activity, false);
        this.z0 = t1Var;
        t1Var.setOrientation(1);
        int i2 = yle.X5;
        ane.h(i2, uleVar, t1Var);
        t1Var.setPadding(0, 0, 0, nm.M(17.0f));
        vo voVar = new vo(activity, false, true, true);
        this.B0 = voVar;
        voVar.setTypeface(nm.o());
        int i3 = yle.A6;
        ane.U(voVar, i3, uleVar);
        voVar.setTextSize(nm.M(32.0f));
        voVar.setGravity(17);
        this.A0 = new RelativeSizeSpan(0.6770833f);
        t1Var.addView(voVar, euh.t(-1, 38, 49, 22, 15, 22, 0));
        vo voVar2 = new vo(activity, true, true, true);
        this.C0 = voVar2;
        voVar2.setGravity(17);
        int i4 = yle.s6;
        ane.U(voVar2, i4, uleVar);
        voVar2.setTextSize(nm.M(14.0f));
        t1Var.addView(voVar2, euh.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        w61 w61Var = new w61(uleVar, activity, true);
        w61Var.setRoundRadius(24);
        this.D0 = w61Var;
        w61Var.setEnabled(mk7.w1(i).r4.l3.f);
        w61Var.i(fj6.M0(2131747952, null), false, true);
        w61Var.setVisibility(8);
        w61Var.setOnClickListener(new hd1(this, sbbVar, (byte) 3));
        t1Var.addView(w61Var, euh.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var2 = new t1((byte) 5, activity, false);
        this.F0 = t1Var2;
        t1Var2.setOrientation(1);
        ane.h(i2, uleVar, t1Var2);
        t1Var2.setPadding(0, 0, 0, nm.M(17.0f));
        vo voVar3 = new vo(activity, false, true, true);
        this.H0 = voVar3;
        voVar3.setTypeface(nm.o());
        ane.U(voVar3, i3, uleVar);
        voVar3.setTextSize(nm.M(32.0f));
        voVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        t1Var2.addView(voVar3, euh.t(-1, 38, 49, 22, 15, 22, 0));
        vo voVar4 = new vo(activity, true, true, true);
        this.I0 = voVar4;
        voVar4.setGravity(17);
        ane.U(voVar4, i4, uleVar);
        voVar4.setTextSize(nm.M(14.0f));
        t1Var2.addView(voVar4, euh.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ou0 ou0Var = new ou0((byte) 1, activity, this);
        this.N0 = ou0Var;
        ou0Var.setVisibility(8);
        ou0Var.setText(fj6.M0(2131752896, null));
        ou0Var.setLeftPadding(nm.M(36.0f));
        wc wcVar = new wc(activity, (byte) 2);
        this.R0 = wcVar;
        wcVar.setFocusable(false);
        ane.X(wcVar, i3, uleVar);
        wcVar.setCursorSize(nm.M(20.0f));
        wcVar.setCursorWidth(1.5f);
        wcVar.setBackground(null);
        wcVar.setTextSize(1, 18.0f);
        wcVar.setMaxLines(1);
        int M = nm.M(16.0f);
        wcVar.setPadding(nm.M(6.0f), M, M, M);
        wcVar.setInputType(2);
        wcVar.setTypeface(Typeface.DEFAULT);
        ane.C(wcVar, yle.fg, uleVar);
        ane.l(wcVar, 36, yle.gg, uleVar);
        wcVar.setGravity(fj6.a0 ? 5 : 3);
        wcVar.setOnFocusChangeListener(new lu0(this, (byte) 1));
        wcVar.addTextChangedListener(new nk1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout.addView(imageView, euh.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(wcVar, euh.p(-1, -2, 1.0f, 119));
        ou0Var.e(wcVar);
        ou0Var.addView(linearLayout, euh.e(-1, -2, 48));
        t1Var2.addView(ou0Var, euh.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.L0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? w61Var2 = new w61(uleVar, activity, true);
        w61Var2.setRoundRadius(24);
        this.J0 = w61Var2;
        w61Var2.setEnabled(false);
        w61Var2.i(fj6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        w61Var2.setVisibility(0);
        w61Var2.setOnClickListener(new yf(this, i, sbbVar, (byte) 1));
        w61 w61Var3 = new w61(uleVar, activity, true);
        w61Var3.setRoundRadius(24);
        this.M0 = w61Var3;
        w61Var3.setEnabled(false);
        w61Var3.i(fj6.M0(2131747975, null), false, true);
        w61Var3.setOnClickListener(new wi(this, i, j, activity));
        linearLayout2.addView((View) w61Var2, euh.p(-1, 48, 1.0f, 119));
        if (qe2.V(O02)) {
            linearLayout2.addView(new Space(activity), euh.p(8, 48, 0.0f, 119));
            linearLayout2.addView(w61Var3, euh.p(-1, 48, 1.0f, 119));
        }
        t1Var2.addView(linearLayout2, euh.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        wcVar.setOnEditorActionListener(new zg(this, sbbVar, (byte) 1));
        this.i1 = new fk1(this, i, (byte) 2);
        l8f l8fVar = new l8f(sbbVar, new d(this, (byte) 24), new dk1(this), new pn0(this, (byte) 24));
        this.a1 = l8fVar;
        jh2 jh2Var = new jh2((Object) this, (byte) 5);
        l8fVar.i3 = jh2Var;
        l8fVar.setLayoutManager(jh2Var);
        l8fVar.setClipToPadding(false);
        l8fVar.z1();
        l8fVar.setCaptureSectionsDecoratorAllowed(true);
        l8fVar.j3.r = false;
        v(l8fVar, new dk1(this));
        y(vk1Var, vk1Var.b, new pn0((byte) 23));
        z(vk1Var.d);
        vk1Var.d.setLayoutParams(euh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (d65Var != null) {
            d65Var.b(l8fVar);
        }
        LinearLayout m = sh4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b1 = frameLayout;
        ane.h(yle.U6, uleVar, frameLayout);
        frameLayout.addView(m, euh.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624240, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        int i5 = yle.xj;
        ane.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(fj6.M0(2131748413, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = yle.yj;
        ane.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(fj6.M0(2131748412, null));
        textView2.setGravity(1);
        m.addView((View) imageView2, euh.t(120, 120, 1, 0, 0, 0, 20));
        m.addView(textView, euh.t(-2, -2, 1, 0, 0, 0, 10));
        m.addView(textView2, euh.r(-2, -2, 1));
        addView(frameLayout, euh.e(-1, -1, 119));
    }

    public static dz0 J(ule uleVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        dz0 h = y69.h(1, uleVar, context, false);
        LinearLayout j = y69.j(context, 1);
        j.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231622);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = nm.M(80.0f);
        int i10 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i10, uleVar));
        wme M2 = ane.M(i10);
        imageView.setBackground(I);
        ane.j(imageView, I, M2, null, uleVar);
        j.addView(imageView, euh.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        eu2.t(textView, 1, 20.0f);
        int i11 = yle.A6;
        ane.X(textView, i11, uleVar);
        if (z) {
            i = 2131752981;
        } else {
            i = 2131747990;
        }
        textView.setText(fj6.M0(i, null));
        j.addView(textView, euh.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131752990;
        } else {
            i2 = 2131747999;
        }
        String M0 = fj6.M0(i2, null);
        if (z) {
            i3 = 2131752989;
        } else {
            i3 = 2131747998;
        }
        j.addView(new a6(context, 2131232103, M0, fj6.M0(i3, null), uleVar), euh.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131752988;
        } else {
            i4 = 2131747997;
        }
        String M02 = fj6.M0(i4, null);
        if (z) {
            i5 = 2131752987;
        } else {
            i5 = 2131747996;
        }
        j.addView(new a6(context, 2131231827, M02, fj6.M0(i5, null), uleVar), euh.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131752986;
        } else {
            i6 = 2131747995;
        }
        String M03 = fj6.M0(i6, null);
        if (z) {
            i7 = 2131752985;
        } else {
            i7 = 2131747994;
        }
        j.addView(new a6(context, 2131231837, M03, fj6.M0(i7, null), uleVar), euh.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        ane.h(yle.X6, uleVar, view);
        j.addView(view, euh.n(1.0f / nm.p, -1, 55, 12, 0, 12, 0));
        mn mnVar = new mn(context);
        mnVar.setGravity(17);
        mnVar.setTextSize(1, 20.0f);
        mnVar.setTypeface(nm.o());
        ane.X(mnVar, i11, uleVar);
        SpannableString spannableString = new SpannableString("💎");
        to2 to2Var = new to2(2131231971, 0);
        to2Var.d = false;
        to2Var.L = 0.9f;
        to2Var.M = 0.9f;
        to2Var.b(mnVar.getPaint().getFontMetricsInt());
        to2Var.K = 0.9f;
        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131752982;
        } else {
            i8 = 2131747991;
        }
        mnVar.setText(nm.L2(fj6.M0(i8, null), spannableString, "💎"));
        j.addView(mnVar, euh.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        od6 od6Var = new od6(context, uleVar);
        od6Var.setGravity(17);
        od6Var.setTextSize(1, 14.0f);
        ane.X(od6Var, i11, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        if (z) {
            i9 = 2131752983;
        } else {
            i9 = 2131747992;
        }
        od6Var.setText(nm.d4(nm.X2(fj6.M0(i9, null)), new s9f(context, z, (byte) 8)));
        j.addView(od6Var, euh.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        w61 h2 = mob.h(24, uleVar, context, true);
        h2.i(fj6.M0(2131749190, null), false, true);
        h2.setOnClickListener(new ki(h, (byte) 2));
        j.addView(h2, euh.t(-1, 48, 55, 10, 25, 10, 14));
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
                to2 to2Var = new to2(2131231971, 0);
                to2Var.d = false;
                to2Var.L = f;
                to2Var.M = f;
                to2Var.a(yle.i6);
                to2Var.b(textPaint.getFontMetricsInt());
                to2Var.K = 0.9f;
                spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
            } else {
                to2 to2Var2 = new to2(2131231969, 0);
                to2Var2.d = false;
                to2Var2.L = f;
                to2Var2.M = f;
                to2Var2.s = f2;
                to2Var2.K = 0.95f;
                spannableString.setSpan(to2Var2, 0, spannableString.length(), 33);
            }
            x1.put(Integer.valueOf(i3), spannableString);
        }
        return nm.N2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, ule uleVar) {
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
        bxb bxbVar;
        dz0 h = y69.h(1, uleVar, context, false);
        LinearLayout j6 = y69.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = fj6.M0(2131747962, null);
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
                M0 = fj6.M0(2131747964, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = fj6.M0(2131747963, null);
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
        nu8.w(textView, 1, 18.0f);
        if (c < 0) {
            i2 = yle.k7;
        } else {
            i2 = yle.f8;
        }
        ane.X(textView, i2, null);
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
        j6.addView(textView, euh.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        ane.X(textView2, yle.s6, uleVar);
        if (z) {
            textView2.setText(fj6.M0(2131747959, null));
        } else if (j8 == j2) {
            textView2.setText(fj6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(fj6.Q(j8));
        } else {
            textView2.setText(fj6.Q(j8) + " - " + fj6.Q(j5));
        }
        if (z2) {
            ane.X(textView2, yle.k7, uleVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", fj6.M0(2131747960, null)));
        }
        j6.addView(textView2, euh.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        nu8.w(textView3, 1, 14.0f);
        ane.X(textView3, yle.A6, uleVar);
        textView3.setText(M0);
        j6.addView(textView3, euh.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = nm.M(28.0f);
            int M2 = nm.M(28.0f);
            int i3 = yle.Li;
            ShapeDrawable a0 = yle.a0(M, M2, yle.u0(i3, uleVar));
            wme M3 = ane.M(i3);
            frameLayout.setBackground(a0);
            ane.j(frameLayout, a0, M3, null, uleVar);
            if (j < j2) {
                bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    r = "";
                    bxbVar = O0;
                } else {
                    r = O0.title;
                    bxbVar = O0;
                }
            } else {
                k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
                r = faf.r(b2);
                bxbVar = b2;
            }
            cg0 cg0Var = new cg0(context);
            cg0Var.setRoundRadius(nm.M(28.0f));
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.n(bxbVar);
            cg0Var.g(bxbVar, sd0Var);
            frameLayout.addView(cg0Var, euh.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            ane.X(textView4, yle.d5, uleVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, euh.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, euh.t(-2, 28, 1, 42, 10, 42, 0));
        }
        w61 h2 = mob.h(24, uleVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                h2.i(fj6.M0(2131747961, null), false, true);
                h2.setOnClickListener(new hd1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(h2, euh.t(-1, 48, 55, 18, 30, 18, 14));
                h.Q = j6;
                h.show();
            }
        }
        h2.i(fj6.M0(2131747363, null), false, true);
        h2.setOnClickListener(new ki(h, (byte) 3));
        j6.addView(h2, euh.t(-1, 48, 55, 18, 30, 18, 14));
        h.Q = j6;
        h.show();
    }

    public final void E(yid yidVar) {
        boolean z;
        FrameLayout frameLayout;
        em1 em1Var;
        ArrayList arrayList;
        if (this.q1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.k1 = yidVar.usd_rate;
        fbb o0 = sbb.o0(yidVar.revenue_graph, fj6.M0(2131748001, null), 2, false);
        this.q1 = o0;
        if (o0 != null && (em1Var = o0.d) != null && (arrayList = em1Var.d) != null && !arrayList.isEmpty() && this.q1.d.d.get(0) != null) {
            ((dm1) this.q1.d.d.get(0)).g = yle.Tj;
            this.q1.d.h = (float) ((1.0d / this.k1) / 100.0d);
        }
        M(false, yidVar.status);
        if (!this.e1 && (frameLayout = this.b1) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(i63.h).withEndAction(new ek1(this, (byte) 4)).start();
        }
        l8f l8fVar = this.a1;
        if (l8fVar != null) {
            l8fVar.j3.O(!z);
            if (z) {
                l8fVar.B0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.e1 && this.r1 && mk7.g1().getBoolean("monetizationadshint", true)) {
            this.p0.showDialog(J(this.q0, getContext(), false));
            mk7.g1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, p5c p5cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod<?> tLMethod;
        sbb sbbVar = this.p0;
        if (sbbVar != null) {
            Activity parentActivity = sbbVar.getParentActivity();
            int i = this.r0;
            k2d f = t9f.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.s0;
                if (z) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.ton = false;
                    tLMethod2.peer = mk7.w1(i).n1(j);
                    p5c p5cVar2 = p5cVar;
                    if (p5cVar == null) {
                        p5cVar2 = new TLObject();
                    }
                    tLMethod2.password = p5cVar2;
                    tLMethod2.flags |= 2;
                    tLMethod2.amount = this.Q0;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.ton = true;
                    tLMethod3.peer = mk7.w1(i).n1(j);
                    p5c p5cVar3 = p5cVar;
                    if (p5cVar == null) {
                        p5cVar3 = new TLObject();
                    }
                    tLMethod3.password = p5cVar3;
                    tLMethod = tLMethod3;
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new jk1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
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
        yid h = g.h(j, z);
        if (h != null) {
            nm.h3(new oj1(this, h, (byte) 2));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = mk7.w1(i).n1(j);
        tLMethod.dark = yle.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ik1(this, (byte) 2));
    }

    public final void K() {
        vk1 vk1Var = this.d1;
        ek1 ek1Var = vk1Var.h;
        boolean[] zArr = vk1Var.x;
        boolean a = vk1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    vk1Var.r.clear();
                    vk1Var.n = "";
                } else {
                    vk1Var.s.clear();
                    vk1Var.w = "";
                }
                zArr[i] = false;
                vk1Var.c(i);
            }
        }
        if (vk1Var.a() != a && ek1Var != null) {
            vk1Var.e();
            ek1Var.run();
        }
    }

    public final void M(boolean z, htc htcVar) {
        wk1 wk1Var;
        int i;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        f8f f8fVar;
        long j;
        wk1 wk1Var2;
        int i5;
        int i6;
        zk1 zk1Var = this;
        wk1 wk1Var3 = zk1Var.u1;
        wk1 wk1Var4 = zk1Var.t1;
        vo voVar = zk1Var.C0;
        RelativeSizeSpan relativeSizeSpan = zk1Var.A0;
        vo voVar2 = zk1Var.B0;
        wk1 wk1Var5 = zk1Var.s1;
        if (z) {
            if (zk1Var.e1) {
                wk1Var5.a = true;
                long j2 = htcVar.available_balance.amount;
                wk1Var5.d = j2;
                double d = j2 / 1.0E9d;
                wk1Var5.e = (long) (zk1Var.j1 * d * 100.0d);
                if (zk1Var.c1 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    wk1Var2 = wk1Var3;
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    zk1Var.c1 = decimalFormat;
                    decimalFormat.setMinimumFractionDigits(2);
                    i5 = 6;
                    zk1Var.c1.setMaximumFractionDigits(6);
                    zk1Var.c1.setGroupingUsed(false);
                } else {
                    wk1Var2 = wk1Var3;
                    i5 = 6;
                }
                DecimalFormat decimalFormat2 = zk1Var.c1;
                if (d > 1.5d) {
                    i5 = 2;
                }
                decimalFormat2.setMaximumFractionDigits(i5);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + zk1Var.c1.format(d), voVar2.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                voVar2.setText(spannableStringBuilder);
                voVar.setText("≈" + ck0.h().e(j, "USD"));
                wk1Var5.f = "USD";
                wk1Var4.a = true;
                long j3 = htcVar.current_balance.amount;
                wk1Var4.d = j3;
                zk1Var = this;
                double d2 = zk1Var.j1;
                wk1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
                wk1Var4.f = "USD";
                wk1 wk1Var6 = wk1Var2;
                wk1Var6.a = true;
                long j4 = htcVar.overall_revenue.amount;
                wk1Var6.d = j4;
                wk1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                wk1Var6.f = "USD";
                zk1Var.r1 = true;
                if (htcVar.available_balance.amount > 0 && htcVar.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                zk1Var.D0.setVisibility(i6);
            } else {
                return;
            }
        } else {
            double d3 = zk1Var.k1;
            if (d3 != 0.0d) {
                wk1Var5.g = true;
                TL_stars.StarsAmount starsAmount3 = htcVar.available_balance;
                wk1Var5.i = starsAmount3;
                wk1Var5.j = (long) (starsAmount3.amount * d3 * 100.0d);
                int i7 = htcVar.next_withdrawal_at;
                ok1 ok1Var = zk1Var.J0;
                if (voVar2 != null && voVar != null) {
                    wk1Var = wk1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(l9b.j1(false, TextUtils.concat("XTR ", l9b.P0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    zk1Var.G0 = starsAmount3;
                    zk1Var.H0.setText(spannableStringBuilder2);
                    zk1Var.I0.setText("≈" + ck0.h().e((long) (zk1Var.k1 * starsAmount3.amount * 100.0d), "USD"));
                    if (starsAmount3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    zk1Var.N0.setVisibility(i4);
                    if (zk1Var.P0) {
                        zk1Var.O0 = true;
                        long j5 = starsAmount3.amount;
                        zk1Var.Q0 = j5;
                        String l = Long.toString(j5);
                        wc wcVar = zk1Var.R0;
                        wcVar.setText(l);
                        wcVar.setSelection(wcVar.getText().length());
                        i = 0;
                        zk1Var.O0 = false;
                        if (zk1Var.Q0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ok1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    w61 w61Var = zk1Var.M0;
                    if (w61Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        w61Var.setEnabled(z2);
                    }
                    zk1Var.E0 = i7;
                    fk1 fk1Var = zk1Var.i1;
                    nm.r(fk1Var);
                    fk1Var.run();
                } else {
                    wk1Var = wk1Var3;
                    i = 0;
                }
                wk1Var5.f = "USD";
                wk1Var4.g = true;
                wk1Var4.i = htcVar.current_balance;
                double d4 = zk1Var.k1;
                wk1Var4.j = (long) (starsAmount.amount * d4 * 100.0d);
                wk1Var4.f = "USD";
                wk1 wk1Var7 = wk1Var;
                wk1Var7.g = true;
                wk1Var7.i = htcVar.overall_revenue;
                wk1Var7.j = (long) (starsAmount2.amount * d4 * 100.0d);
                wk1Var7.f = "USD";
                zk1Var.r1 = true;
                LinearLayout linearLayout = zk1Var.L0;
                if (linearLayout != null) {
                    if (htcVar.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (ok1Var != null) {
                    if (htcVar.available_balance.amount <= 0) {
                        boolean z4 = z21.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    ok1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        l8f l8fVar = zk1Var.a1;
        if (l8fVar != null && (f8fVar = l8fVar.j3) != null) {
            f8fVar.O(true);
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
                wcVar.setHandlesColor(yle.u0(yle.gg, this.q0));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
