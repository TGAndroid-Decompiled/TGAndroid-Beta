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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wj1 extends wpa implements vsb {
    public static wj1 t1;
    public static HashMap u1;
    public final o51 A0;
    public int B0;
    public final u1 C0;
    public TL_stars.StarsAmount D0;
    public final hn E0;
    public final hn F0;
    public final lj1 G0;
    public final zn2[] H0;
    public final LinearLayout I0;
    public final o51 J0;
    public final it0 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public final jt0 O0;
    public h31 P0;
    public boolean Q0;
    public int R0;
    public Runnable S0;
    public final hv8 T0;
    public int U0;
    public int V0;
    public int W0;
    public final tec X0;
    public final FrameLayout Y0;
    public DecimalFormat Z0;
    public final sj1 a1;
    public final boolean b1;
    public final boolean c1;
    public final k15 d1;
    public SpannableStringBuilder e1;
    public final cj1 f1;
    public double g1;
    public double h1;
    public a i1;
    public boolean j1;
    public boolean k1;
    public h6b l1;
    public final v6b m0;
    public h6b m1;
    public final ysb n0;
    public h6b n1;
    public final int o0;
    public boolean o1;
    public final long p0;
    public final tj1 p1;
    public TL_stories.TL_premium_boostsStatus q0;
    public final tj1 q1;
    public int r0;
    public final tj1 r1;
    public final SpannableStringBuilder s0;
    public final bj1 s1;
    public final SpannableStringBuilder t0;
    public final SpannableStringBuilder u0;
    public final SpannableStringBuilder v0;
    public final u1 w0;
    public final RelativeSizeSpan x0;
    public final hn y0;
    public final hn z0;

    public wj1(Activity activity, v6b v6bVar, int i, long j, ysb ysbVar, k15 k15Var, boolean z, boolean z2) {
        super(activity);
        this.D0 = TL_stars.StarsAmount.ofStars(0L);
        this.H0 = new zn2[1];
        this.L0 = false;
        this.M0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.j1 = false;
        this.k1 = false;
        this.o1 = false;
        String M0 = ve6.M0(2131748130, null);
        tj1 tj1Var = new tj1();
        tj1Var.a = false;
        tj1Var.b = "TON";
        tj1Var.h = "XTR";
        tj1Var.c = M0;
        this.p1 = tj1Var;
        String M02 = ve6.M0(2131748129, null);
        tj1 tj1Var2 = new tj1();
        tj1Var2.a = false;
        tj1Var2.b = "TON";
        tj1Var2.h = "XTR";
        tj1Var2.c = M02;
        this.q1 = tj1Var2;
        String M03 = ve6.M0(2131748128, null);
        tj1 tj1Var3 = new tj1();
        tj1Var3.a = false;
        tj1Var3.b = "TON";
        tj1Var3.h = "XTR";
        tj1Var3.c = M03;
        this.r1 = tj1Var3;
        this.s1 = new bj1(this, (byte) 7);
        this.d1 = k15Var;
        this.b1 = z;
        this.c1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.Z0 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.Z0.setMaximumFractionDigits(12);
        this.Z0.setGroupingUsed(false);
        this.m0 = v6bVar;
        this.n0 = ysbVar;
        this.o0 = i;
        this.p0 = j;
        long j2 = -j;
        TLRPC.Chat M04 = fg7.s1(i).M0(Long.valueOf(j2));
        if (M04 != null) {
            this.r0 = M04.level;
        }
        fg7.s1(i).G0().a(j, new wf2(this, (byte) 15));
        I(false);
        if (z) {
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.dark = ctb.I.o();
            tL_payments_getStarsRevenueStats.ton = true;
            tL_payments_getStarsRevenueStats.peer = fg7.s1(i).j1(j);
            TLRPC.ChatFull N0 = fg7.s1(i).N0(j2);
            if (N0 != null) {
                boolean z3 = N0.restricted_sponsored;
                this.j1 = z3;
                this.k1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new fj1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        TLRPC.Chat M05 = fg7.s1(i).M0(Long.valueOf(j2));
        this.s0 = gl.E2(gl.O2(ve6.a0(null, null, 2131748145, 50), -1, 3, new fv0(v6bVar, activity, ysbVar, (byte) 21), ysbVar), true);
        this.t0 = gl.E2(gl.O2(ve6.M0(fg7.s1(i).l4.c3.f ? 2131748151 : 2131748149, null), -1, 3, new bj1(this, (byte) 0), null), true);
        this.u0 = gl.E2(gl.O2(ve6.M0(z2 ? z ? 2131748125 : 2131748127 : 2131748123, null), -1, 3, new cj1(this, z2 ? z ? 2131748124 : 2131748126 : 2131748122, (byte) 0), ysbVar), true);
        this.v0 = gl.E2(gl.O2(ve6.M0(ae2.V(M05) ? 2131748118 : 2131748117, null), -1, 0, new bj1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new yl6(this, (byte) 16));
        this.T0 = new hv8((byte) 8, activity, this);
        sj1 sj1Var = new sj1(this, activity, i, j, v6bVar.getClassGuid(), new bj1(this, (byte) 2), ysbVar);
        this.a1 = sj1Var;
        u1 u1Var = new u1((byte) 3, activity, false);
        this.w0 = u1Var;
        u1Var.setOrientation(1);
        int i2 = ctb.d6;
        aub.h(i2, ysbVar, u1Var);
        u1Var.setPadding(0, 0, 0, gl.M(17.0f));
        hn hnVar = new hn(activity, false, true, true);
        this.y0 = hnVar;
        hnVar.setTypeface(gl.o());
        int i3 = ctb.G6;
        aub.U(hnVar, i3, ysbVar);
        hnVar.setTextSize(gl.M(32.0f));
        hnVar.setGravity(17);
        this.x0 = new RelativeSizeSpan(0.6770833f);
        u1Var.addView(hnVar, uxe.t(-1, 38, 49, 22, 15, 22, 0));
        hn hnVar2 = new hn(activity, true, true, true);
        this.z0 = hnVar2;
        hnVar2.setGravity(17);
        int i4 = ctb.y6;
        aub.U(hnVar2, i4, ysbVar);
        hnVar2.setTextSize(gl.M(14.0f));
        u1Var.addView(hnVar2, uxe.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        o51 o51Var = new o51(ysbVar, activity, true);
        o51Var.setRoundRadius(24);
        this.A0 = o51Var;
        o51Var.setEnabled(fg7.s1(i).l4.c3.f);
        o51Var.i(ve6.M0(2131748097, null), false, true);
        o51Var.setVisibility(8);
        o51Var.setOnClickListener(new fc1(this, v6bVar, (byte) 3));
        u1Var.addView(o51Var, uxe.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var2 = new u1((byte) 4, activity, false);
        this.C0 = u1Var2;
        u1Var2.setOrientation(1);
        aub.h(i2, ysbVar, u1Var2);
        u1Var2.setPadding(0, 0, 0, gl.M(17.0f));
        hn hnVar3 = new hn(activity, false, true, true);
        this.E0 = hnVar3;
        hnVar3.setTypeface(gl.o());
        aub.U(hnVar3, i3, ysbVar);
        hnVar3.setTextSize(gl.M(32.0f));
        hnVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        u1Var2.addView(hnVar3, uxe.t(-1, 38, 49, 22, 15, 22, 0));
        hn hnVar4 = new hn(activity, true, true, true);
        this.F0 = hnVar4;
        hnVar4.setGravity(17);
        aub.U(hnVar4, i4, ysbVar);
        hnVar4.setTextSize(gl.M(14.0f));
        u1Var2.addView(hnVar4, uxe.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        it0 it0Var = new it0((byte) 1, activity, this);
        this.K0 = it0Var;
        it0Var.setVisibility(8);
        it0Var.setText(ve6.M0(2131752926, null));
        it0Var.setLeftPadding(gl.M(36.0f));
        jt0 jt0Var = new jt0(activity, (byte) 1);
        this.O0 = jt0Var;
        jt0Var.setFocusable(false);
        aub.X(jt0Var, i3, ysbVar);
        jt0Var.setCursorSize(gl.M(20.0f));
        jt0Var.setCursorWidth(1.5f);
        jt0Var.setBackground(null);
        jt0Var.setTextSize(1, 18.0f);
        jt0Var.setMaxLines(1);
        int M = gl.M(16.0f);
        jt0Var.setPadding(gl.M(6.0f), M, M, M);
        jt0Var.setInputType(2);
        jt0Var.setTypeface(Typeface.DEFAULT);
        aub.C(jt0Var, ctb.lg, ysbVar);
        aub.l(jt0Var, 36, ctb.mg, ysbVar);
        jt0Var.setGravity(ve6.a0 ? 5 : 3);
        jt0Var.setOnFocusChangeListener(new ft0(this, (byte) 1));
        jt0Var.addTextChangedListener(new kj1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232778);
        linearLayout.addView(imageView, uxe.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(jt0Var, uxe.p(-1, -2, 1.0f, 119));
        it0Var.e(jt0Var);
        it0Var.addView(linearLayout, uxe.e(-1, -2, 48));
        u1Var2.addView(it0Var, uxe.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.I0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? o51Var2 = new o51(ysbVar, activity, true);
        o51Var2.setRoundRadius(24);
        this.G0 = o51Var2;
        o51Var2.setEnabled(false);
        o51Var2.i(ve6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        o51Var2.setVisibility(0);
        o51Var2.setOnClickListener(new zd(this, i, v6bVar, (byte) 1));
        o51 o51Var3 = new o51(ysbVar, activity, true);
        o51Var3.setRoundRadius(24);
        this.J0 = o51Var3;
        o51Var3.setEnabled(false);
        o51Var3.i(ve6.M0(2131748120, null), false, true);
        o51Var3.setOnClickListener(new ih(this, i, j, activity));
        linearLayout2.addView((View) o51Var2, uxe.p(-1, 48, 1.0f, 119));
        if (ae2.V(M05)) {
            linearLayout2.addView(new Space(activity), uxe.p(8, 48, 0.0f, 119));
            linearLayout2.addView(o51Var3, uxe.p(-1, 48, 1.0f, 119));
        }
        u1Var2.addView(linearLayout2, uxe.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        jt0Var.setOnEditorActionListener(new gf(this, v6bVar, (byte) 1));
        this.f1 = new cj1(this, i, (byte) 2);
        tec tecVar = new tec(v6bVar, new c(this, (byte) 24), new aj1(this), new cn0(this, (byte) 22));
        this.X0 = tecVar;
        rg2 rg2Var = new rg2((Object) this, (byte) 5);
        tecVar.f3 = rg2Var;
        tecVar.setLayoutManager(rg2Var);
        tecVar.setClipToPadding(false);
        tecVar.x1();
        tecVar.setCaptureSectionsDecoratorAllowed(true);
        tecVar.g3.r = false;
        v(tecVar, new aj1(this));
        y(sj1Var, sj1Var.b, new cn0((byte) 21));
        z(sj1Var.d);
        sj1Var.d.setLayoutParams(uxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (k15Var != null) {
            k15Var.b(tecVar);
        }
        LinearLayout l = of4.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Y0 = frameLayout;
        aub.h(ctb.a7, ysbVar, frameLayout);
        frameLayout.addView(l, uxe.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624225, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i5 = ctb.Fj;
        aub.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(ve6.M0(2131748523, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = ctb.Gj;
        aub.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(ve6.M0(2131748522, null));
        textView2.setGravity(1);
        l.addView((View) imageView2, uxe.t(120, 120, 1, 0, 0, 0, 20));
        l.addView(textView, uxe.t(-2, -2, 1, 0, 0, 0, 10));
        l.addView(textView2, uxe.r(-2, -2, 1));
        addView(frameLayout, uxe.e(-1, -1, 119));
    }

    public static yx0 J(ysb ysbVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        yx0 h = mm9.h(1, ysbVar, context, false);
        LinearLayout i10 = mm9.i(context, 1);
        i10.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231619);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(80.0f);
        int i11 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.v0(i11, ysbVar));
        wtb M2 = aub.M(i11);
        imageView.setBackground(K);
        aub.j(imageView, K, M2, null, ysbVar);
        i10.addView(imageView, uxe.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        et2.s(textView, 1, 20.0f);
        int i12 = ctb.G6;
        aub.X(textView, i12, ysbVar);
        if (z) {
            i = 2131753011;
        } else {
            i = 2131748135;
        }
        textView.setText(ve6.M0(i, null));
        i10.addView(textView, uxe.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131753020;
        } else {
            i2 = 2131748144;
        }
        String M0 = ve6.M0(i2, null);
        if (z) {
            i3 = 2131753019;
        } else {
            i3 = 2131748143;
        }
        i10.addView(new b6(context, 2131232096, M0, ve6.M0(i3, null), ysbVar), uxe.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131753018;
        } else {
            i4 = 2131748142;
        }
        String M02 = ve6.M0(i4, null);
        if (z) {
            i5 = 2131753017;
        } else {
            i5 = 2131748141;
        }
        i10.addView(new b6(context, 2131231821, M02, ve6.M0(i5, null), ysbVar), uxe.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131753016;
        } else {
            i6 = 2131748140;
        }
        String M03 = ve6.M0(i6, null);
        if (z) {
            i7 = 2131753015;
        } else {
            i7 = 2131748139;
        }
        i10.addView(new b6(context, 2131231831, M03, ve6.M0(i7, null), ysbVar), uxe.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        aub.h(ctb.d7, ysbVar, view);
        i10.addView(view, uxe.n(1.0f / gl.p, -1, 55, 12, 0, 12, 0));
        fm fmVar = new fm(context);
        fmVar.setGravity(17);
        fmVar.setTextSize(1, 20.0f);
        fmVar.setTypeface(gl.o());
        aub.X(fmVar, i12, ysbVar);
        SpannableString spannableString = new SpannableString("💎");
        zn2 zn2Var = new zn2(2131231964, 0);
        zn2Var.d = false;
        zn2Var.I = 0.9f;
        zn2Var.J = 0.9f;
        zn2Var.b(fmVar.getPaint().getFontMetricsInt());
        zn2Var.H = 0.9f;
        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131753012;
        } else {
            i8 = 2131748136;
        }
        fmVar.setText(gl.H2(ve6.M0(i8, null), spannableString, "💎"));
        i10.addView(fmVar, uxe.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        t96 t96Var = new t96(context, ysbVar);
        t96Var.setGravity(17);
        t96Var.setTextSize(1, 14.0f);
        aub.X(t96Var, i12, ysbVar);
        aub.G(t96Var, ctb.Xc, ysbVar);
        if (z) {
            i9 = 2131753013;
        } else {
            i9 = 2131748137;
        }
        t96Var.setText(gl.Y3(gl.T2(ve6.M0(i9, null)), new agc((byte) 8, context, z)));
        i10.addView(t96Var, uxe.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        o51 i13 = nsb.i(24, ysbVar, context, true);
        i13.i(ve6.M0(2131749294, null), false, true);
        i13.setOnClickListener(new qg(h, (byte) 2));
        i10.addView(i13, uxe.t(-1, 48, 55, 10, 25, 10, 14));
        h.N = i10;
        return h;
    }

    public static SpannableStringBuilder L(CharSequence charSequence, TextPaint textPaint, float f, float f2, boolean z) {
        int i;
        if (u1 == null) {
            u1 = new HashMap();
        }
        int i2 = textPaint.getFontMetricsInt().bottom;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i3 = ((i2 * i) * ((int) (f * 100.0f))) - ((int) (100.0f * f2));
        SpannableString spannableString = (SpannableString) u1.get(Integer.valueOf(i3));
        if (spannableString == null) {
            spannableString = new SpannableString("T");
            if (z) {
                zn2 zn2Var = new zn2(2131231964, 0);
                zn2Var.d = false;
                zn2Var.I = f;
                zn2Var.J = f;
                zn2Var.a(ctb.o6);
                zn2Var.b(textPaint.getFontMetricsInt());
                zn2Var.H = 0.9f;
                spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
            } else {
                zn2 zn2Var2 = new zn2(2131231962, 0);
                zn2Var2.d = false;
                zn2Var2.I = f;
                zn2Var2.J = f;
                zn2Var2.s = f2;
                zn2Var2.H = 0.95f;
                spannableString.setSpan(zn2Var2, 0, spannableString.length(), 33);
            }
            u1.put(Integer.valueOf(i3), spannableString);
        }
        return gl.J2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, ysb ysbVar) {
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
        TLRPC.Chat chat;
        yx0 h = mm9.h(1, ysbVar, context, false);
        LinearLayout i3 = mm9.i(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = ve6.M0(2131748107, null);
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
                M0 = ve6.M0(2131748109, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = ve6.M0(2131748108, null);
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
        long j6 = j4;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setMaximumFractionDigits(12);
        decimalFormat.setGroupingUsed(false);
        TextView textView = new TextView(context);
        textView.setGravity(17);
        yo8.v(textView, 1, 18.0f);
        if (c < 0) {
            i2 = ctb.q7;
        } else {
            i2 = ctb.l8;
        }
        aub.X(textView, i2, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (c < 0) {
            str = "-";
        } else {
            str = "+";
        }
        spannableStringBuilder.append((CharSequence) str);
        long j7 = j3;
        spannableStringBuilder.append((CharSequence) decimalFormat.format(Math.round((Math.abs(j6) / 1.0E9d) * 100000.0d) / 100000.0d));
        spannableStringBuilder.append((CharSequence) " TON");
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.3333334f), 0, indexOf, 33);
        }
        textView.setText(spannableStringBuilder);
        i3.addView(textView, uxe.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        aub.X(textView2, ctb.y6, ysbVar);
        if (z) {
            textView2.setText(ve6.M0(2131748104, null));
        } else if (j7 == j2) {
            textView2.setText(ve6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(ve6.Q(j7));
        } else {
            textView2.setText(ve6.Q(j7) + " - " + ve6.Q(j5));
        }
        if (z2) {
            aub.X(textView2, ctb.q7, ysbVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", ve6.M0(2131748105, null)));
        }
        i3.addView(textView2, uxe.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        yo8.v(textView3, 1, 14.0f);
        aub.X(textView3, ctb.G6, ysbVar);
        textView3.setText(M0);
        i3.addView(textView3, uxe.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = gl.M(28.0f);
            int M2 = gl.M(28.0f);
            int i4 = ctb.Ti;
            ShapeDrawable c0 = ctb.c0(M, M2, ctb.v0(i4, ysbVar));
            wtb M3 = aub.M(i4);
            frameLayout.setBackground(c0);
            aub.j(frameLayout, c0, M3, null, ysbVar);
            if (j < j2) {
                TLRPC.Chat M02 = fg7.s1(i).M0(Long.valueOf(-j));
                if (M02 == null) {
                    r = "";
                    chat = M02;
                } else {
                    r = M02.title;
                    chat = M02;
                }
            } else {
                TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
                r = ogc.r(X1);
                chat = X1;
            }
            ne0 ne0Var = new ne0(context);
            ne0Var.setRoundRadius(gl.M(28.0f));
            bc0 bc0Var = new bc0((ysb) null);
            bc0Var.k(chat);
            ne0Var.g(chat, bc0Var);
            frameLayout.addView(ne0Var, uxe.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            aub.X(textView4, ctb.j5, ysbVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, uxe.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            i3.addView(frameLayout, uxe.t(-2, 28, 1, 42, 10, 42, 0));
        }
        o51 i5 = nsb.i(24, ysbVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                i5.i(ve6.M0(2131748106, null), false, true);
                i5.setOnClickListener(new fc1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                i3.addView(i5, uxe.t(-1, 48, 55, 18, 30, 18, 14));
                h.N = i3;
                h.show();
            }
        }
        i5.i(ve6.M0(2131747550, null), false, true);
        i5.setOnClickListener(new qg(h, (byte) 3));
        i3.addView(i5, uxe.t(-1, 48, 55, 18, 30, 18, 14));
        h.N = i3;
        h.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        boolean z;
        FrameLayout frameLayout;
        cl1 cl1Var;
        ArrayList arrayList;
        if (this.n1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.h1 = tL_payments_starsRevenueStats.usd_rate;
        h6b f0 = v6b.f0(tL_payments_starsRevenueStats.revenue_graph, ve6.M0(2131748146, null), 2, false);
        this.n1 = f0;
        if (f0 != null && (cl1Var = f0.d) != null && (arrayList = cl1Var.d) != null && !arrayList.isEmpty() && this.n1.d.d.get(0) != null) {
            ((bl1) this.n1.d.d.get(0)).g = ctb.bk;
            this.n1.d.h = (float) ((1.0d / this.h1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.b1 && (frameLayout = this.Y0) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(q53.h).withEndAction(new bj1(this, (byte) 6)).start();
        }
        tec tecVar = this.X0;
        if (tecVar != null) {
            tecVar.g3.O(!z);
            if (z) {
                tecVar.z0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.b1 && this.o1 && fg7.e1().getBoolean("monetizationadshint", true)) {
            this.m0.showDialog(J(this.n0, getContext(), false));
            fg7.e1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        v6b v6bVar = this.m0;
        if (v6bVar != null) {
            Activity parentActivity = v6bVar.getParentActivity();
            int i = this.o0;
            TLRPC.User f = bgc.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.p0;
                if (z) {
                    tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                    tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = fg7.s1(i).j1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                    tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                    tL_payments_getStarsRevenueWithdrawalUrl.amount = this.N0;
                } else {
                    tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                    tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = fg7.s1(i).j1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
                }
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new gj1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
            }
        }
    }

    public final boolean H(float f, float f2) {
        if (this.Y0.getVisibility() != 0 && c() && f >= 0.0f && f < getWidth() && f2 >= getTabsTop() && f2 < getHeight()) {
            return true;
        }
        return false;
    }

    public final void I(boolean z) {
        if (!this.c1) {
            return;
        }
        int i = this.o0;
        wt0 g = wt0.g(i);
        long j = this.p0;
        TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
        if (h != null) {
            gl.d3(new l31(this, h, (byte) 29));
            return;
        }
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        tL_payments_getStarsRevenueStats.peer = fg7.s1(i).j1(j);
        tL_payments_getStarsRevenueStats.dark = ctb.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new fj1(this, (byte) 2));
    }

    public final void K() {
        sj1 sj1Var = this.a1;
        bj1 bj1Var = sj1Var.f;
        boolean[] zArr = sj1Var.w;
        boolean a = sj1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    sj1Var.n.clear();
                    sj1Var.h = "";
                } else {
                    sj1Var.r.clear();
                    sj1Var.s = "";
                }
                zArr[i] = false;
                sj1Var.c(i);
            } else {
                return;
            }
        }
        if (sj1Var.a() != a && bj1Var != null) {
            sj1Var.e();
            bj1Var.run();
        }
    }

    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        tj1 tj1Var;
        int i;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        oec oecVar;
        long j;
        tj1 tj1Var2;
        int i5;
        int i6;
        wj1 wj1Var = this;
        tj1 tj1Var3 = wj1Var.r1;
        tj1 tj1Var4 = wj1Var.q1;
        hn hnVar = wj1Var.z0;
        RelativeSizeSpan relativeSizeSpan = wj1Var.x0;
        hn hnVar2 = wj1Var.y0;
        tj1 tj1Var5 = wj1Var.p1;
        if (z) {
            tj1Var5.a = true;
            long j2 = tL_starsRevenueStatus.available_balance.amount;
            tj1Var5.d = j2;
            double d = j2 / 1.0E9d;
            tj1Var5.e = (long) (wj1Var.g1 * d * 100.0d);
            if (wj1Var.Z0 == null) {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setDecimalSeparator('.');
                tj1Var2 = tj1Var3;
                DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                wj1Var.Z0 = decimalFormat;
                decimalFormat.setMinimumFractionDigits(2);
                i5 = 6;
                wj1Var.Z0.setMaximumFractionDigits(6);
                wj1Var.Z0.setGroupingUsed(false);
            } else {
                tj1Var2 = tj1Var3;
                i5 = 6;
            }
            DecimalFormat decimalFormat2 = wj1Var.Z0;
            if (d > 1.5d) {
                i5 = 2;
            }
            decimalFormat2.setMaximumFractionDigits(i5);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + wj1Var.Z0.format(d), hnVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
            }
            hnVar2.setText(spannableStringBuilder);
            hnVar.setText("≈" + ni0.h().e(j, "USD"));
            tj1Var5.f = "USD";
            tj1Var4.a = true;
            long j3 = tL_starsRevenueStatus.current_balance.amount;
            tj1Var4.d = j3;
            wj1Var = this;
            double d2 = wj1Var.g1;
            tj1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
            tj1Var4.f = "USD";
            tj1 tj1Var6 = tj1Var2;
            tj1Var6.a = true;
            long j4 = tL_starsRevenueStatus.overall_revenue.amount;
            tj1Var6.d = j4;
            tj1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
            tj1Var6.f = "USD";
            wj1Var.o1 = true;
            if (tL_starsRevenueStatus.available_balance.amount > 0 && tL_starsRevenueStatus.withdrawal_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            wj1Var.A0.setVisibility(i6);
        } else {
            double d3 = wj1Var.h1;
            if (d3 != 0.0d) {
                tj1Var5.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus.available_balance;
                tj1Var5.i = starsAmount3;
                tj1Var5.j = (long) (starsAmount3.amount * d3 * 100.0d);
                int i7 = tL_starsRevenueStatus.next_withdrawal_at;
                lj1 lj1Var = wj1Var.G0;
                if (hnVar2 != null && hnVar != null) {
                    tj1Var = tj1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(l4b.a1(false, TextUtils.concat("XTR ", l4b.G0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    wj1Var.D0 = starsAmount3;
                    wj1Var.E0.setText(spannableStringBuilder2);
                    wj1Var.F0.setText("≈" + ni0.h().e((long) (wj1Var.h1 * starsAmount3.amount * 100.0d), "USD"));
                    if (starsAmount3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    wj1Var.K0.setVisibility(i4);
                    if (wj1Var.M0) {
                        wj1Var.L0 = true;
                        long j5 = starsAmount3.amount;
                        wj1Var.N0 = j5;
                        String l = Long.toString(j5);
                        jt0 jt0Var = wj1Var.O0;
                        jt0Var.setText(l);
                        jt0Var.setSelection(jt0Var.getText().length());
                        i = 0;
                        wj1Var.L0 = false;
                        if (wj1Var.N0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        lj1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    o51 o51Var = wj1Var.J0;
                    if (o51Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        o51Var.setEnabled(z2);
                    }
                    wj1Var.B0 = i7;
                    cj1 cj1Var = wj1Var.f1;
                    gl.r(cj1Var);
                    cj1Var.run();
                } else {
                    tj1Var = tj1Var3;
                    i = 0;
                }
                tj1Var5.f = "USD";
                tj1Var4.g = true;
                tj1Var4.i = tL_starsRevenueStatus.current_balance;
                double d4 = wj1Var.h1;
                tj1Var4.j = (long) (starsAmount.amount * d4 * 100.0d);
                tj1Var4.f = "USD";
                tj1 tj1Var7 = tj1Var;
                tj1Var7.g = true;
                tj1Var7.i = tL_starsRevenueStatus.overall_revenue;
                tj1Var7.j = (long) (starsAmount2.amount * d4 * 100.0d);
                tj1Var7.f = "USD";
                wj1Var.o1 = true;
                LinearLayout linearLayout = wj1Var.I0;
                if (linearLayout != null) {
                    if (tL_starsRevenueStatus.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (lj1Var != null) {
                    if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                        boolean z4 = r11.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    lj1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        tec tecVar = wj1Var.X0;
        if (tecVar != null && (oecVar = tecVar.g3) != null) {
            oecVar.O(true);
        }
    }

    public View getTransactionTabs() {
        return this.a1.d;
    }

    @Override
    public final void onAttachedToWindow() {
        t1 = this;
        super.onAttachedToWindow();
        F();
    }

    @Override
    public final void onDetachedFromWindow() {
        t1 = null;
        super.onDetachedFromWindow();
        a aVar = this.i1;
        if (aVar != null) {
            aVar.setCastShadows(true);
        }
    }

    public void setActionBar(a aVar) {
        this.i1 = aVar;
    }

    public void setTabsPinnedChangedListener(Runnable runnable) {
        this.S0 = runnable;
    }

    @Override
    public final void updateColors() {
        try {
            jt0 jt0Var = this.O0;
            if (jt0Var != null) {
                jt0Var.setHandlesColor(ctb.v0(ctb.mg, this.n0));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
