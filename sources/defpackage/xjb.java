package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xjb implements uv7 {
    public static xjb K2;
    public String A0;
    public ui9 A1;
    public boolean A2;
    public p5c B0;
    public View B1;
    public gib B2;
    public aib C0;
    public View C1;
    public k23 C2;
    public um2 D0;
    public View D1;
    public final sib D2;
    public final ljb E0;
    public View E1;
    public boolean E2;
    public cjb F0;
    public kh8 F1;
    public boolean F2;
    public wd1 G0;
    public final ih8 G1;
    public boolean G2;
    public final z86 H;
    public final h2a H0;
    public TextureView H1;
    public hjb H2;
    public ValueAnimator I;
    public final roe I0;
    public zg8 I1;
    public float I2;
    public sjb J;
    public final soe J0;
    public bh8 J1;
    public ValueAnimator J2;
    public float K;
    public final zm2 K0;
    public File K1;
    public final RectF L;
    public final roe L0;
    public ArrayList L1;
    public float M;
    public final ym2 M0;
    public ArrayList M1;
    public boolean N;
    public final pdf N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public kgb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public jz4 Q0;
    public long Q1;
    public long R;
    public ku3 R0;
    public boolean R1;
    public boolean S;
    public final de9 S0;
    public int S1;
    public final cp T;
    public final v61 T0;
    public boolean T1;
    public Runnable U;
    public final uib U0;
    public boolean U1;
    public a8f V;
    public final gp4 V0;
    public boolean V1;
    public int W;
    public final gp4 W0;
    public boolean W1;
    public int X;
    public final um5 X0;
    public float X1;
    public int Y;
    public final um5 Y0;
    public int Y1;
    public boolean Z;
    public final k1g Z0;
    public boolean Z1;
    public final x73 a;
    public boolean a0;
    public final ym5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final mjb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final qne d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final gdf e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final wu8 f1;
    public boolean f2;
    public final RectF g0;
    public final njb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final tib h1;
    public boolean h2;
    private final Path i0;
    public final ut3 i1;
    public Runnable i2;
    public byte j0;
    public pa9 j1;
    public AnimatorSet j2;
    public int k0;
    public final sa9 k1;
    public oeb k2;
    public final kjb l0;
    public pa9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final wjb n;
    public final LinearLayout n0;
    public final t91 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final ym5 o1;
    public boolean o2;
    public final j1b p0;
    public final ym5 p1;
    public sb6 p2;
    public final FrameLayout q0;
    public final ym5 q1;
    public lu6 q2;
    public final pjb r;
    public final gp4 r0;
    public final ym5 r1;
    public ValueAnimator r2;
    public final ip4 s;
    public final jaa s0;
    public final xu8 s1;
    public xxa s2;
    public final hua t0;
    public final r0f t1;
    public Boolean t2;
    public cib u0;
    public md1 u1;
    public jib u2;
    public final tn0 v0;
    public ijb v1;
    public AnimatorSet v2;
    public boolean w;
    public final p20 w0;
    public jjb w1;
    public boolean w2;
    public long x;
    public final cu8 x0;
    public final qne x1;
    public int x2;
    public ojb y;
    public boolean y0;
    public final v61 y1;
    public ArrayList y2;
    public long z0;
    public bjb z1;
    public tjb z2;

    public xjb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        x73 x73Var = new x73();
        this.a = x73Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new cp((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new aib();
        this.L1 = null;
        this.M1 = null;
        this.N1 = null;
        this.S1 = 0;
        this.T1 = false;
        this.U1 = false;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = -3;
        this.a2 = false;
        xib xibVar = new xib(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new qz4() {
            @Override
            public final void a(nz4 nz4Var, int[] iArr) {
                de9 de9Var = xjb.this.S0;
                if (de9Var != null) {
                    de9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.H = LaunchActivity.d0();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.h = layoutParams;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        nm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        wjb wjbVar = new wjb(this, activity);
        this.n = wjbVar;
        nib nibVar = new nib(this, (byte) 7);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(wjbVar, nibVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        ip4 ip4Var = new ip4(activity, windowManager, this.n, layoutParams);
        this.s = ip4Var;
        ip4Var.a(new fjb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        wjb wjbVar2 = this.n;
        pjb pjbVar = new pjb(this, activity);
        this.r = pjbVar;
        wjbVar2.addView(pjbVar);
        pjb pjbVar2 = this.r;
        kjb kjbVar = new kjb(this, activity);
        this.l0 = kjbVar;
        pjbVar2.addView(kjbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new tn0(this.l0);
        this.w0 = new Object();
        pjb pjbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        pjbVar3.addView(frameLayout);
        pjb pjbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        pjbVar4.addView(frameLayout2);
        pjb pjbVar5 = this.r;
        j1b j1bVar = new j1b((byte) 5, activity, this);
        this.p0 = j1bVar;
        pjbVar5.addView(j1bVar);
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        pjb pjbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        pjbVar6.addView(frameLayout3);
        n41.a(this.n, new o00((byte) 16));
        ljb ljbVar = new ljb(this, activity, this.v0, this.r, x73Var);
        this.E0 = ljbVar;
        wjb wjbVar3 = this.n;
        Objects.requireNonNull(wjbVar3);
        ljbVar.setCancelGestures(new ghb(wjbVar3, (byte) 2));
        this.E0.setResetState(new gib(this, (byte) 22));
        this.l0.addView(this.E0, nqh.e(-1, -1, 119));
        this.E0.setOnClickListener(new hib(this, (byte) 14));
        kjb kjbVar2 = this.l0;
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        kjbVar2.setBackgroundColor(i2);
        kjb kjbVar3 = this.l0;
        hk hkVar = xef.a;
        kjbVar3.setOutlineProvider(new vef(0, nm.M(12.0f)));
        this.l0.setClipToOutline(true);
        gib gibVar = new gib(this, (byte) 23);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        h63 h63Var = h63.h;
        view.s = new sn((View) view, 0L, 350L, h63Var);
        view.M = new hh8(view, (byte) 0);
        view.y = gibVar;
        this.G1 = view;
        mjb mjbVar = new mjb(this, activity, this.v0, this.w0);
        this.b1 = mjbVar;
        mjbVar.setCollageView(this.E0);
        mjb mjbVar2 = this.b1;
        mjbVar2.w = new gib(this, (byte) 24);
        mjbVar2.setOnTapListener(new gib(this, (byte) 25));
        this.b1.setVisibility(8);
        mjb mjbVar3 = this.b1;
        mjbVar3.R = new gib(this, (byte) 26);
        this.l0.addView(mjbVar3, nqh.e(-1, -1, 119));
        this.l0.addView(this.G1, nqh.e(-1, -1, 119));
        wjb wjbVar4 = this.n;
        njb njbVar = new njb(this, activity, wjbVar4, wjbVar4, this.r, x73Var, this.v0);
        this.g1 = njbVar;
        njbVar.setAccount(i);
        this.g1.setUiBlurBitmap(new t6a((byte) 26));
        n41.a(this.p0, new tz(this, (byte) 24));
        this.g1.setOnHeightUpdate(new iib(this, (byte) 14));
        this.g1.setOnPeriodUpdate(new iib(this, (byte) 5));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new iib(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new iib(this, (byte) 7));
        cu8 cu8Var = new cu8((byte) 14, activity, this);
        this.x0 = cu8Var;
        this.r.addView(cu8Var);
        qne qneVar = new qne(activity, this.r, this.l0, x73Var, this.v0);
        this.d1 = qneVar;
        qneVar.setOnTimelineClick(new gib(this, (byte) 18));
        this.d1.setOnHeightChange(new gib(this, (byte) 19));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, nqh.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        gdf gdfVar = new gdf(activity);
        this.e1 = gdfVar;
        gdfVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, nqh.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, nqh.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, nqh.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        qne qneVar2 = new qne(activity, this.r, this.l0, x73Var, this.v0);
        this.x1 = qneVar2;
        qneVar2.b1 = true;
        qneVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, nqh.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        tib tibVar = new tib(this, activity, x73Var, this.v0);
        this.h1 = tibVar;
        tibVar.setVisibility(8);
        this.p0.addView(this.h1, nqh.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.r0 = imageView;
        imageView.setContentDescription(ki6.M0(2131754874, null));
        gp4 gp4Var = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        gp4Var.setScaleType(scaleType);
        this.r0.setImageResource(2131232292);
        gp4 gp4Var2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gp4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(aje.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new hib(this, (byte) 3));
        this.m0.addView(this.r0, nqh.e(56, 56, 51));
        this.s.a(this.r0);
        jaa jaaVar = new jaa(activity, i);
        this.s0 = jaaVar;
        jaaVar.a(false, false);
        this.s0.setOnClickListener(new zx8(this, activity, (byte) 29));
        this.m0.addView(this.s0, nqh.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        hua huaVar = new hua(activity);
        this.t0 = huaVar;
        huaVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(nm.o());
        this.t0.l(ki6.M0(2131745917, null), false);
        this.t0.getPaint().setShadowLayer(nm.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(nm.M(144.0f));
        this.m0.addView(this.t0, nqh.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, nqh.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        iib iibVar = new iib(this, (byte) 8);
        wjb wjbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = iibVar;
        imageView2.a = i;
        imageView2.b = wjbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(aje.d0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new th3(imageView2, (byte) 6));
        imageView2.f = new xj2(nm.M(18.0f), nm.M(2.0f), -1);
        imageView2.d();
        this.i1 = imageView2;
        ym5 ym5Var = new ym5(activity, 1);
        ym5Var.p(1.0f, -71.0f);
        ym5Var.d = 2000L;
        ym5Var.b0 = false;
        ym5Var.L.r(true, false);
        this.o1 = ym5Var;
        ym5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.o1, nqh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.k1 = imageView3;
        imageView3.setScaleType(scaleType);
        sa9 sa9Var = this.k1;
        kgb kgbVar = this.O1;
        if (kgbVar != null && kgbVar.Y) {
            i3 = 2131231772;
        } else {
            i3 = 2131231763;
        }
        sa9Var.setImageResource(i3);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(aje.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new hib(this, (byte) 4));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        t91 t91Var = new t91(activity);
        this.n1 = t91Var;
        t91Var.setBackground(aje.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new hib(this, (byte) 5));
        this.n0.addView(this.n1, nqh.r(46, 56, 53));
        this.n0.addView(this.k1, nqh.r(46, 56, 53));
        this.n0.addView(this.i1, nqh.e(46, 56, 53));
        roe roeVar = new roe(activity);
        this.I0 = roeVar;
        roeVar.setBackground(aje.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new hib(this, (byte) 6));
        this.I0.setOnLongClickListener(new ku(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, nqh.e(56, 56, 53));
        soe soeVar = new soe(activity);
        this.J0 = soeVar;
        soeVar.setContentDescription(ki6.M0(2131754882, null));
        this.J0.setOnClickListener(new hib(this, (byte) 7));
        boolean g0 = pv3.g0(activity);
        soe soeVar2 = this.J0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        soeVar2.setVisibility(i4);
        soe soeVar3 = this.J0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        soeVar3.setAlpha(f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, nqh.e(56, 56, 53));
        ?? roeVar2 = new roe(activity);
        this.K0 = roeVar2;
        roeVar2.setContentDescription(ki6.M0(2131754891, null));
        this.K0.setBackground(aje.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (um2) um2.a().get(6);
        }
        this.K0.setOnClickListener(new hib(this, (byte) 8));
        this.K0.a(new vm2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, nqh.e(56, 56, 53));
        roe roeVar3 = new roe(activity);
        this.L0 = roeVar3;
        roeVar3.setContentDescription(ki6.M0(2131754890, null));
        this.L0.setBackground(aje.d0(553648127, 1, -1));
        this.L0.a(new vm2(new um2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new hib(this, (byte) 9));
        this.s.a(this.L0);
        this.m0.addView(this.L0, nqh.e(56, 56, 53));
        ym2 ym2Var = new ym2(activity, this.s);
        this.M0 = ym2Var;
        ym2Var.a.B0(6);
        this.M0.setSelected((um2) null);
        this.M0.setOnLayoutClick(new iib(this, (byte) 9));
        this.m0.addView(this.M0, nqh.e(-1, 56, 53));
        ym5 ym5Var2 = new ym5(activity, 1);
        ym5Var2.p(1.0f, -20.0f);
        ym5Var2.d = 5000L;
        ym5Var2.j(true);
        ym5Var2.v(ki6.M0(2131744166, null));
        ym5Var2.u0 = new u0b((byte) 4);
        this.p1 = ym5Var2;
        ym5Var2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.p1, nqh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ym5 ym5Var3 = new ym5(activity, 2);
        ym5Var3.p(0.0f, 28.0f);
        ym5Var3.d = 5000L;
        ym5Var3.r(true);
        this.q1 = ym5Var3;
        this.m0.addView(ym5Var3, nqh.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ym5 ym5Var4 = new ym5(activity, 1);
        ym5Var4.p(1.0f, -20.0f);
        ym5Var4.d = 5000L;
        ym5Var4.v(ki6.M0(2131744154, null));
        this.r1 = ym5Var4;
        ym5Var4.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.r1, nqh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new sn((View) view2, 0L, 250L, h63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        uo uoVar = new uo(false, true, true);
        view2.c = uoVar;
        uoVar.n(0.3f, 250L, h63Var);
        uoVar.w(nm.M(13.0f));
        uoVar.u(-1);
        uoVar.x(nm.o());
        uoVar.setCallback(view2);
        uoVar.b = 1;
        view2.a(0L, false);
        this.N0 = view2;
        i0(false, false);
        this.m0.addView(this.N0, nqh.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        de9 de9Var = new de9(activity);
        this.S0 = de9Var;
        de9Var.setDelegate(xibVar);
        de9 de9Var2 = this.S0;
        if (this.S1 == 1) {
            z = true;
        } else {
            z = false;
        }
        de9Var2.r0 = -1.0f;
        de9Var2.s0 = z;
        de9Var2.invalidate();
        this.o0.addView(this.S0, nqh.e(-1, 100, 87));
        this.s.a(this.S0);
        de9 de9Var3 = this.S0;
        if (this.E0.i()) {
            f2 = this.E0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        de9Var3.e(true, f2);
        v61 v61Var = new v61(x73Var, activity, true);
        this.T0 = v61Var;
        v61Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(ki6.M0(2131748427, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, nqh.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new hib(this, (byte) 10));
        ym5 ym5Var5 = new ym5(activity, 3);
        ym5Var5.r(true);
        ym5Var5.v(ki6.M0(2131744164, null));
        ym5Var5.h = nm.M(320.0f);
        ym5Var5.d = 5000L;
        ym5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = ym5Var5;
        this.o0.addView(ym5Var5, nqh.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        k1g k1gVar = new k1g(activity);
        this.Z0 = k1gVar;
        k1gVar.Q = false;
        k1gVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, nqh.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new nib(this, (byte) 8));
        k1g k1gVar2 = this.Z0;
        this.X1 = 0.0f;
        k1gVar2.b(false, 0.0f);
        h2a h2aVar = new h2a(activity, i, new gib(this, (byte) 21));
        this.H0 = h2aVar;
        h2aVar.c = new iib(this, (byte) 10);
        this.o0.addView(h2aVar, nqh.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        uib uibVar = new uib(this, activity);
        this.U0 = uibVar;
        uibVar.setOnSwitchModeListener(new iib(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new iib(this, (byte) 12));
        this.q0.addView(this.U0, nqh.e(-1, 48, 55));
        this.s.a(this.U0);
        ?? imageView4 = new ImageView(activity);
        this.V0 = imageView4;
        imageView4.setContentDescription(ki6.M0(2131754747, null));
        this.V0.setImageResource(2131232806);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(aje.d0(553648127, 1, -1));
        this.q0.addView(this.V0, nqh.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new hib(this, (byte) 11));
        ?? imageView5 = new ImageView(activity);
        this.W0 = imageView5;
        imageView5.setContentDescription(ki6.M0(2131748429, null));
        this.W0.setImageResource(2131232807);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(aje.d0(553648127, 1, -1));
        this.q0.addView(this.W0, nqh.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new hib(this, (byte) 12));
        um5 um5Var = new um5(activity);
        this.X0 = um5Var;
        this.q0.addView(um5Var, nqh.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        um5 um5Var2 = new um5(activity);
        this.Y0 = um5Var2;
        um5Var2.a.t(ki6.M0(2131744153, null), false, true);
        um5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, nqh.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        v61 v61Var2 = new v61(x73Var, activity, true);
        v61Var2.setRoundRadius(24);
        this.y1 = v61Var2;
        v61Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(ki6.M0(2131744139, null), false, true);
        this.y1.setOnClickListener(new hib(this, (byte) 13));
        this.q0.addView(this.y1, nqh.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, nqh.e(-1, -1, 119));
        frameLayout5.a(0, 2131231752, ki6.M0(2131754809, null));
        frameLayout5.a(2, 2131232299, ki6.M0(2131754751, null));
        frameLayout5.a(1, 2131232301, ki6.M0(2131754802, null));
        frameLayout5.a(3, 2131231742, ki6.M0(2131751622, null));
        frameLayout5.a(4, 2131232298, ki6.M0(2131754806, null));
        String M0 = ki6.M0(2131745196, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        vu8 vu8Var = new vu8(frameLayout5, activity, M0, true);
        frameLayout5.c = vu8Var;
        vu8Var.setContentDescription(ki6.M0(2131745196, null));
        frameLayout5.addView(frameLayout5.c, nqh.c(-2.0f, -2));
        frameLayout5.e();
        this.f1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.f1.setOnClickListener(new iib(this, (byte) 13));
        this.q0.addView(this.f1, nqh.e(-1, 52, 23));
        r0f r0fVar = new r0f(activity);
        this.t1 = r0fVar;
        r0fVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, nqh.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        xu8 xu8Var = new xu8(activity, i, x73Var);
        this.s1 = xu8Var;
        this.l0.addView(xu8Var, nqh.e(-1, -1, 119));
        m0(false);
    }

    public static xjb D(Activity activity, int i) {
        xjb xjbVar = K2;
        if (xjbVar != null && (xjbVar.b != activity || xjbVar.c != i)) {
            xjbVar.p(false);
            xjbVar = null;
            K2 = null;
        }
        if (xjbVar == null) {
            xjb xjbVar2 = new xjb(activity, i);
            K2 = xjbVar2;
            return xjbVar2;
        }
        return xjbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = h50.e(context, 2131232804);
        int M = nm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new gjb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        xjb xjbVar = K2;
        if (xjbVar != null) {
            xjbVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        kgb kgbVar = this.O1;
        if (kgbVar != null) {
            return kgbVar.r();
        }
        return 1;
    }

    public final String B() {
        cjb cjbVar = this.F0;
        if (cjbVar != null && cjbVar.getCameraSession() != null) {
            if (this.F0.isFrontface() && !this.F0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.y2.get(this.x2);
            }
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final ku3 C() {
        if (this.R0 == null) {
            ku3 ku3Var = new ku3(this.b);
            this.R0 = ku3Var;
            this.o0.addView(ku3Var, nqh.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        int i;
        cjb cjbVar = this.F0;
        if (cjbVar != null && cjbVar.getCameraSession() != null) {
            if (this.F0.isFrontface() && !this.F0.getCameraSession().hasFlashModes()) {
                n();
                ArrayList arrayList = this.y2;
                if (this.x2 + 1 >= arrayList.size()) {
                    i = 0;
                } else {
                    i = this.x2 + 1;
                }
                return (String) arrayList.get(i);
            }
            return this.F0.getCameraSession().getNextFlashMode();
        }
        return null;
    }

    public final ImageView F() {
        if (this.m1 == null) {
            pa9 pa9Var = new pa9(2131624252, nm.M(28.0f), nm.M(28.0f), true, null);
            this.l1 = pa9Var;
            pa9Var.h = true;
            kgb kgbVar = this.O1;
            if (kgbVar != null && kgbVar.y0) {
                pa9Var.I(35);
                this.l1.L(36);
            } else {
                pa9Var.L(0);
                this.l1.I(0);
            }
            this.l1.d0 = true;
            int u0 = aje.u0(aje.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(aje.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new hib(this, (byte) 0));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, nqh.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        bjb bjbVar = this.z1;
        if (bjbVar == null) {
            return;
        }
        this.z2 = null;
        bjbVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-nm.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(nm.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-nm.M(32.0f));
        this.z1.setVisibility(8);
    }

    public final boolean H() {
        float f;
        if (this.E0.i()) {
            f = this.E0.getFilledProgress();
        } else {
            f = 0.0f;
        }
        if (!this.e2 && f >= 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean I() {
        jz4 jz4Var;
        if (!this.a0 && (jz4Var = this.Q0) != null) {
            if (jz4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (nm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + nm.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xjb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.W1 && this.O1 != null) {
            oeb oebVar = this.k2;
            if (oebVar != null) {
                nm.r(oebVar);
            }
            this.l2 = true;
            this.W1 = true;
            this.k2 = new oeb(this, runnable, (byte) 17);
            mjb mjbVar = this.b1;
            mjbVar.setAlpha(0.0f);
            mjbVar.setVisibility(0);
            mjbVar.n(this.O1, this.k2, j);
            mjbVar.q(this.O1, false);
            nm.i3(this.k2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xjb.L():boolean");
    }

    public final void M(int i, int i2) {
        long j;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        de9 de9Var = this.S0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            de9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        njb njbVar = this.g1;
        j1b j1bVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            j1bVar.setVisibility(i8);
            njbVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        gdf gdfVar = this.e1;
        mjb mjbVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            j1bVar.setVisibility(i5);
            this.k1.setVisibility(8);
            this.n1.setVisibility(8);
            this.i1.setVisibility(8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (i2 == 2) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            mjbVar.setVisibility(i6);
            this.d1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            if (i2 == 2) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            this.t0.setVisibility(i7);
            v();
            r0f r0fVar = this.t1;
            r0fVar.setAlpha(0.0f);
            r0fVar.setVisibility(8);
            gdfVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        ih8 ih8Var = this.G1;
        if (i2 == 1) {
            kgb kgbVar = this.O1;
            if (kgbVar == null || !kgbVar.n) {
                t();
                G();
            }
            if (ih8Var != null) {
                ih8Var.setAllowTouch(false);
            }
            mjbVar.x(2, false);
            mjbVar.x(3, false);
            mjbVar.x(4, false);
            mjbVar.x(5, false);
            mjbVar.x(7, false);
            kgb kgbVar2 = this.O1;
            j = 0;
            if (kgbVar2 != null && kgbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            gdfVar.setVisibility(i4);
            j1bVar.setAlpha(1.0f);
            j1bVar.setTranslationY(0.0f);
            kgb kgbVar3 = this.O1;
            if (kgbVar3 == null || kgbVar3.J0 == 0) {
                i9 = 0;
            }
            njbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            ku3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            ed3 ed3Var = C.h;
            if (ed3Var != null) {
                nm.r(ed3Var);
            }
            ed3 ed3Var2 = new ed3(C, (byte) 22);
            C.h = ed3Var2;
            nm.i3(ed3Var2, 3500L);
            de9Var.h();
        }
        this.Z1 = false;
        if (ih8Var != null) {
            if (i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ih8Var.setAllowTouch(z2);
        }
        if (njbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            njbVar.h0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            sy6.e0(i10).E(0);
            sy6.e0(i10).Z0(false, true, false, 0);
            sy6.e0(i10).Z0(false, true, false, 2);
            deb S1 = gj7.w1(i10).S1();
            if (S1.Q == j) {
                S1.R();
            }
            gj7.w1(i10).S1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xjb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            kjb kjbVar = this.l0;
            kjbVar.setAlpha(1.0f);
            kjbVar.setTranslationX(0.0f);
            kjbVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        gib gibVar = this.B2;
        if (gibVar != null) {
            gibVar.run();
            this.B2 = null;
        } else {
            P();
        }
        kgb kgbVar = this.O1;
        if (kgbVar != null) {
            if (kgbVar.n) {
                t();
                G();
                r();
            } else if (kgbVar.u) {
                if (kgbVar.K) {
                    this.b1.t(kgbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        si9 si9Var;
        int i;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.B2 = new gib(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        njb njbVar = this.g1;
        if (njbVar != null) {
            njbVar.f.v();
        }
        de9 de9Var = this.S0;
        if (de9Var != null) {
            de9Var.h();
        }
        xu8 xu8Var = this.s1;
        if (xu8Var != null) {
            deb S1 = gj7.w1(xu8Var.a).S1();
            nic nicVar = (nic) S1.i.f(b6f.h(S1.a).n);
            if (nicVar != null) {
                i = nicVar.stories.size();
            } else {
                i = 0;
            }
            xu8Var.b = S1.b.m() + i + 1;
            xu8Var.c.invalidate();
        }
        bjb bjbVar = this.z1;
        if (bjbVar != null && (si9Var = bjbVar.s0.d) != null) {
            si9Var.postRunnable(si9Var.x);
        }
        mjb mjbVar = this.b1;
        if (mjbVar != null) {
            mjbVar.x(0, false);
        }
        pu3 pu3Var = gj7.w1(this.c).S1().w;
        if (!pu3Var.c && !pu3Var.d) {
            pu3Var.d = true;
            lu3 lu3Var = new lu3(pu3Var, (byte) 1);
            xl7 b0 = xl7.b0(pu3Var.a);
            b0.a.b(new eg7((Object) b0, false, (Object) lu3Var, (byte) 18));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        bjb bjbVar;
        ijb ijbVar;
        jjb jjbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        bjb bjbVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (bjbVar2 = this.z1) != null) {
            bjbVar2.setVisibility(8);
        }
        if (i == -1) {
            this.g1.setVisibility(8);
            if (i2 == 2) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            this.k1.setVisibility(i3);
            if (i2 == 2) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            this.n1.setVisibility(i4);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            this.i1.setVisibility(i5);
            ImageView imageView = this.m1;
            if (imageView != null) {
                if (i2 == 2) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                imageView.setVisibility(i7);
            }
            if (i2 == 2) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            this.d1.setVisibility(i6);
            this.t0.setVisibility(8);
        }
        boolean z2 = true;
        if (i2 == -1) {
            z = true;
        } else {
            z = false;
        }
        this.b1.setAllowCropping(z);
        if ((i2 == 0 || i == 0) && (bjbVar = this.z1) != null) {
            bjbVar.H0.setLayerType(0, null);
        }
        ih8 ih8Var = this.G1;
        if (ih8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            ih8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            ijb ijbVar2 = this.v1;
            if (ijbVar2 != null) {
                ijbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ijbVar = this.v1) != null) {
            ijbVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            ijb ijbVar3 = this.v1;
            ijbVar3.y = null;
            f53 f53Var = ijbVar3.f;
            f53Var.P = null;
            f53Var.d = null;
            f53Var.N = false;
            ijbVar3.d.setVisibility(8);
            ijbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            jjb jjbVar2 = this.w1;
            if (jjbVar2 != null) {
                jjbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (jjbVar = this.w1) != null) {
            jjbVar.setVisibility(8);
            this.w1.setAppearProgress(0.0f);
            jjb jjbVar3 = this.w1;
            jjbVar3.b = null;
            f53 f53Var2 = jjbVar3.h;
            f53Var2.P = null;
            f53Var2.d = null;
            f53Var2.N = false;
            jjbVar3.e.setVisibility(8);
            jjbVar3.setVisibility(8);
        }
    }

    public final void R(rjb rjbVar) {
        iz n;
        wjb wjbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (gj7.w1(i).B2()) {
            jog.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wjbVar = this.n) != null && wjbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, wjbVar, layoutParams);
            windowManager.addView(wjbVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = gj7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (rjbVar != null) {
            this.J = rjbVar;
            this.N = rjbVar.a;
            rectF.set(rjbVar.c);
            this.K = rjbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = nm.q;
            rectF.set(0.0f, nm.M(100.0f), point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        pjb pjbVar = this.r;
        pjbVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        pjbVar.setTranslationX(0.0f);
        pjbVar.setTranslationY(0.0f);
        pjbVar.b(0.0f);
        pjbVar.setScaleX(1.0f);
        pjbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        e(1.0f, true, new gib(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(qjb qjbVar, kgb kgbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (gj7.w1(i2).B2()) {
            jog.b(i2);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = kgbVar;
        this.S1 = kgbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (qjbVar != null) {
            this.J = qjbVar;
            this.N = qjbVar.a;
            rectF.set(qjbVar.c);
            this.K = qjbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = nm.q;
            rectF.set(0.0f, nm.M(100.0f), point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        pjb pjbVar = this.r;
        pjbVar.c();
        boolean z = this.N;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.l0.setBackgroundColor(i);
        pjbVar.setTranslationX(0.0f);
        pjbVar.setTranslationY(0.0f);
        pjbVar.b(0.0f);
        pjbVar.setScaleX(1.0f);
        pjbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        kgb kgbVar2 = this.O1;
        if (kgbVar2 != null) {
            this.g1.setText(kgbVar2.C0);
        }
        K(new gib(this, (byte) 2), j);
        if (this.O1.b0) {
            i3 = 2;
        }
        J(i3, false);
        l0(-1, false, false);
        this.f1.b(false, false);
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void T() {
        g16 g16Var;
        mjb mjbVar = this.b1;
        if (mjbVar != null) {
            mjbVar.x(4, true);
        }
        njb njbVar = this.g1;
        if (njbVar != null && (g16Var = njbVar.Y0) != null) {
            g16Var.v();
            njbVar.Y0 = null;
        }
        lt8 lt8Var = new lt8((e) new djb(this, (byte) 1), 14, false);
        lt8Var.setOnDismissListener(new qib(this, (byte) 1));
        lt8Var.show();
    }

    public final void U(qjb qjbVar, kgb kgbVar) {
        int i;
        boolean z;
        int i2;
        iz n;
        wjb wjbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (gj7.w1(i3).B2()) {
            jog.b(i3);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wjbVar = this.n) != null && wjbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, wjbVar, layoutParams);
            windowManager.addView(wjbVar, layoutParams);
            g0();
        }
        this.O1 = kgbVar;
        fb1.a(i3, kgbVar);
        kgb kgbVar2 = this.O1;
        if (kgbVar2 != null && kgbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.S1 = i;
        if (kgbVar2 != null && kgbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.w0.g = z;
        if (this.z0 == 0 && (n = gj7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (qjbVar != null) {
            this.J = qjbVar;
            this.N = qjbVar.a;
            rectF.set(qjbVar.c);
            this.K = qjbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = nm.q;
            rectF.set(0.0f, nm.M(100.0f), point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        pjb pjbVar = this.r;
        pjbVar.c();
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.l0.setBackgroundColor(i2);
        pjbVar.setTranslationX(0.0f);
        pjbVar.setTranslationY(0.0f);
        pjbVar.b(0.0f);
        pjbVar.setScaleX(1.0f);
        pjbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        kgb kgbVar3 = this.O1;
        if (kgbVar3 != null) {
            this.g1.setText(kgbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new gib(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        ui9 ui9Var = this.A1;
        if (ui9Var != null) {
            ui9Var.bringToFront();
        }
        View view = this.B1;
        if (view != null) {
            view.bringToFront();
        }
        View view2 = this.C1;
        if (view2 != null) {
            view2.bringToFront();
        }
        View view3 = this.D1;
        if (view3 != null) {
            view3.bringToFront();
        }
        View view4 = this.E1;
        if (view4 != null) {
            view4.bringToFront();
        }
        r0f r0fVar = this.t1;
        if (r0fVar != null) {
            r0fVar.bringToFront();
        }
        ih8 ih8Var = this.G1;
        if (ih8Var != null) {
            ih8Var.bringToFront();
        }
        zg8 zg8Var = this.I1;
        if (zg8Var != null) {
            zg8Var.bringToFront();
        }
        bh8 bh8Var = this.J1;
        if (bh8Var != null) {
            bh8Var.bringToFront();
        }
        xu8 xu8Var = this.s1;
        if (xu8Var != null) {
            xu8Var.bringToFront();
        }
        md1 md1Var = this.u1;
        if (md1Var != null) {
            md1Var.bringToFront();
        }
    }

    public final void W(kgb kgbVar, boolean z) {
        File file;
        View view;
        float f;
        kgb kgbVar2;
        boolean z2;
        int i;
        if (kgbVar != null && this.b1.getWidth() > 0 && this.b1.getHeight() > 0) {
            if (z) {
                file = kgbVar.O0;
            } else {
                file = kgbVar.N0;
            }
            if (file != null) {
                file.delete();
            }
            if (this.E0.i()) {
                view = this.E0;
            } else {
                view = this.b1;
            }
            if (z) {
                f = 0.33333334f;
            } else {
                f = 1.0f;
            }
            int width = (int) (view.getWidth() * f);
            Bitmap createBitmap = Bitmap.createBitmap(width, (int) (view.getHeight() * f), Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(createBitmap);
            canvas.save();
            canvas.scale(f, f);
            nm.n0 = true;
            view.draw(canvas);
            nm.n0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            z9f textureView = this.b1.getTextureView();
            if (kgbVar.K && !kgbVar.u && textureView != null) {
                Bitmap bitmap = textureView.getBitmap();
                Matrix transform = textureView.getTransform(null);
                if (transform != null) {
                    Matrix matrix = new Matrix(transform);
                    matrix.postScale(f, f);
                    transform = matrix;
                }
                canvas.drawBitmap(bitmap, transform, paint);
                bitmap.recycle();
            }
            File file2 = kgbVar.Q0;
            if (file2 != null) {
                try {
                    Bitmap decodeFile = BitmapFactory.decodeFile(file2.getPath());
                    canvas.save();
                    float width2 = width / decodeFile.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(decodeFile, 0.0f, 0.0f, paint);
                    canvas.restore();
                    decodeFile.recycle();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
            File file3 = kgbVar.P0;
            if (file3 != null) {
                try {
                    Bitmap decodeFile2 = BitmapFactory.decodeFile(file3.getPath());
                    canvas.save();
                    float width3 = width / decodeFile2.getWidth();
                    canvas.scale(width3, width3);
                    canvas.drawBitmap(decodeFile2, 0.0f, 0.0f, paint);
                    canvas.restore();
                    decodeFile2.recycle();
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
            }
            bjb bjbVar = this.z1;
            if (bjbVar != null && bjbVar.v0 != null) {
                canvas.save();
                canvas.scale(f, f);
                bjb bjbVar2 = this.z1;
                bjbVar2.m0 = true;
                u58 u58Var = bjbVar2.v0;
                u58Var.a = true;
                u58Var.draw(canvas);
                bjb bjbVar3 = this.z1;
                bjbVar3.v0.a = false;
                bjbVar3.m0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = kgb.w(this.c, "jpg");
            if (z) {
                kgbVar2 = kgbVar;
                z2 = z;
                Utilities.g.b(new gh7(this, createBitmap, z2, w, kgbVar2, (byte) 23));
            } else {
                kgbVar2 = kgbVar;
                z2 = z;
                try {
                    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                    if (z2) {
                        i = 95;
                    } else {
                        i = 99;
                    }
                    createBitmap.compress(compressFormat, i, new FileOutputStream(w));
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
            }
            if (!z2) {
                kgbVar2.N0 = w;
            }
            kgbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        iz n;
        int size;
        char c;
        View[] viewPages;
        int i;
        k3f[] k3fVarArr;
        cib cibVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (cibVar != null) {
            cibVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        oy0 oy0Var = oy0.APP_ERROR;
        if (z) {
            ut3 ut3Var = this.i1;
            ut3Var.getClass();
            ut3Var.c(ki6.N0("VideoConvertFail"));
            oy0Var.a();
            vu8 vu8Var = this.f1.c;
            int i2 = -this.Y1;
            this.Y1 = i2;
            nm.F3(i2, vu8Var, null);
            return;
        }
        njb njbVar = this.g1;
        if (njbVar != null && njbVar.o()) {
            oy0Var.a();
            vo voVar = njbVar.w;
            int i3 = -this.Y1;
            this.Y1 = i3;
            nm.F3(i3, voVar, null);
            njbVar.e();
            return;
        }
        kgb kgbVar = this.O1;
        int i4 = this.c;
        if ((kgbVar == null || (!kgbVar.g && kgbVar.J0 == 0)) && (n = gj7.w1(i4).j0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = gj7.w1(i4).s5();
        x73 x73Var = this.a;
        char c2 = 1;
        if (njbVar != null && !this.O1.D0) {
            CharSequence text = njbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((the[]) spannable.getSpans(0, text.length(), the.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new u41(this.n, x73Var).Q(2131624361, 36, nm.S2(ki6.M0(2131744031, null), aje.Rc, 0, new rib(this, (byte) 2), x73Var)).k(true);
                    int i5 = -this.Y1;
                    this.Y1 = i5;
                    nm.F3(i5, njbVar, null);
                    return;
                }
            }
        }
        kgb kgbVar2 = this.O1;
        if (!kgbVar2.g && kgbVar2.J0 == 0) {
            if (this.R != 0) {
                kgbVar2.v0 = gj7.w1(i4).n1(this.R);
            }
            mjb mjbVar = this.b1;
            mjbVar.x(3, true);
            cib cibVar2 = new cib(this.b, this.O1.I0, x73Var);
            cibVar2.N0(this.O1.E0);
            cibVar2.M0(this.O1.v0);
            cibVar2.y1 = this.Q;
            cibVar2.N1 = new iib(this, (byte) 15);
            cibVar2.A0(!this.E0.i());
            ArrayList arrayList = this.M1;
            if (arrayList == null) {
                size = this.O1.r();
            } else {
                size = arrayList.size();
            }
            cibVar2.J0(size);
            cibVar2.H0(false);
            CharSequence text2 = njbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (k3f k3fVar : (k3f[]) ((Spanned) text2).getSpans(0, text2.length(), k3f.class)) {
                    if (k3fVar != null) {
                        try {
                            qzc b2 = gj7.w1(i4).b2(Long.valueOf(Long.parseLong(k3fVar.getURL())));
                            if (b2 != null && !n6f.D(b2) && n6f.p(b2) != null && !arrayList2.contains(b2)) {
                                arrayList2.add(n6f.p(b2));
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (text2 != null) {
                int i6 = 0;
                int i7 = -1;
                while (i6 < text2.length()) {
                    char charAt = text2.charAt(i6);
                    char c3 = c2;
                    if (charAt == '@') {
                        i7 = i6 + 1;
                    } else if (charAt == ' ') {
                        if (i7 != -1) {
                            String charSequence = text2.subSequence(i7, i6).toString();
                            TLObject g2 = gj7.w1(i4).g2(charSequence);
                            if (g2 instanceof qzc) {
                                qzc qzcVar = (qzc) g2;
                                if (!qzcVar.bot && !n6f.D(qzcVar)) {
                                    i = i4;
                                    if (qzcVar.id != 777000 && !n6f.B(qzcVar) && !arrayList2.contains(charSequence)) {
                                        arrayList2.add(charSequence);
                                    }
                                    i7 = -1;
                                    i6++;
                                    i4 = i;
                                    c2 = c3;
                                }
                            }
                        }
                        i = i4;
                        i7 = -1;
                        i6++;
                        i4 = i;
                        c2 = c3;
                    }
                    i = i4;
                    i6++;
                    i4 = i;
                    c2 = c3;
                }
                int i8 = i4;
                c = c2;
                if (i7 != -1) {
                    String charSequence2 = text2.subSequence(i7, text2.length()).toString();
                    TLObject g22 = gj7.w1(i8).g2(charSequence2);
                    if (g22 instanceof qzc) {
                        qzc qzcVar2 = (qzc) g22;
                        if (!qzcVar2.bot && !n6f.D(qzcVar2) && qzcVar2.id != 777000 && !n6f.B(qzcVar2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            cibVar2.L1 = arrayList2;
            cibVar2.P1 = new iib(this, (byte) 16);
            cibVar2.Q1 = new iib(this, (byte) 17);
            cibVar2.M1 = new nib(this, (byte) 11);
            this.u0 = cibVar2;
            kgb kgbVar3 = this.O1;
            if (kgbVar3.K) {
                if (mjbVar != null && !kgbVar3.f0 && this.j0 != 2) {
                    kgbVar3.e0 = mjbVar.getCurrentPosition();
                    d8f iibVar = new iib(this, (byte) 18);
                    View view = this.A1;
                    View view2 = this.D1;
                    View[] viewArr = new View[3];
                    viewArr[0] = mjbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    mjbVar.g(iibVar, viewArr);
                }
                cib cibVar3 = this.u0;
                Bitmap bitmap = this.O1.g0;
                gib gibVar = new gib(this, (byte) 28);
                if (bitmap != null) {
                    cibVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                cibVar3.U1 = bitmapDrawable;
                cibVar3.V1 = gibVar;
                ms1 ms1Var = cibVar3.k1;
                if (ms1Var != null) {
                    for (View view3 : ms1Var.getViewPages()) {
                        if (view3 instanceof xhb) {
                            xhb xhbVar = (xhb) view3;
                            xhbVar.h(false);
                            xhbVar.f(false);
                        }
                    }
                }
            }
            this.u0.setOnDismissListener(new qib(this, (byte) 0));
            this.u0.show();
            return;
        }
        kgbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(sjb sjbVar) {
        int i = 0;
        RectF rectF = this.L;
        if (sjbVar != null) {
            this.J = sjbVar;
            this.N = sjbVar.a;
            rectF.set(sjbVar.c);
            this.K = sjbVar.b;
        } else {
            this.J = null;
            this.N = false;
            Point point = nm.q;
            rectF.set(0.0f, nm.M(100.0f), point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        boolean z = this.N;
        if (!z && z) {
            i = -14737633;
        }
        this.l0.setBackgroundColor(i);
    }

    public final boolean Z() {
        Activity activity = this.b;
        if (activity != null && activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 112);
            return false;
        }
        return true;
    }

    public final void a0(boolean z) {
        boolean z2;
        if (!this.A2 || z) {
            this.w2 = false;
            Activity activity = this.b;
            if (activity != null) {
                if (activity.checkSelfPermission("android.permission.CAMERA") != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.w2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(2131232804).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    vo2 vo2Var = new vo2(new ColorDrawable(-14540254), mutate);
                    int M = nm.M(64.0f);
                    int M2 = nm.M(64.0f);
                    vo2Var.e = M;
                    vo2Var.f = M2;
                    this.E0.setCameraThumb(vo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = aje.F5;
                        alertDialog$Builder.l(2131624137, 72, aje.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder X2 = nm.X2(ki6.M0(2131746873, null));
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = X2;
                        alertDialog$Builder.j(ki6.M0(2131746865, null), new nib(this, (byte) 5));
                        alertDialog$Builder.g(ki6.M0(2131751695, null), null);
                        zeVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, 111);
                    this.A2 = true;
                }
            }
            if (!this.w2) {
                if (CameraController.getInstance().isCameraInitied()) {
                    q();
                } else {
                    CameraController.getInstance().initCamera(new gib(this, (byte) 15));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = rz4.a().c;
        sib sibVar = this.D2;
        if (!arrayList.contains(sibVar)) {
            arrayList.add(sibVar);
        }
        int i = this.c;
        yv7.f(i).a(this, yv7.H5);
        yv7.f(i).a(this, yv7.e3);
    }

    public final void b0(Runnable runnable) {
        cjb cjbVar = this.F0;
        if (cjbVar != null && cjbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new pdb(this, this.F0.getTextureView().getBitmap(), runnable, (byte) 6));
            } catch (Throwable unused) {
            }
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.n2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n2 = null;
        }
        this.o2 = false;
        pjb pjbVar = this.r;
        float f = pjbVar.a;
        float f2 = pjbVar.b;
        pjbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new iz1(this, f, f2, (byte) 8));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(h63.h);
        this.n2.addListener(new zib(this, (byte) 0));
        this.n2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        float f = 0.0f;
        int i = 0;
        if (z2) {
            view.setVisibility(0);
            ViewPropertyAnimator animate = view.animate();
            if (z) {
                f = 1.0f;
            }
            animate.alpha(f).setUpdateListener(new ajb(this, (byte) 1)).setListener(new yx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(h63.h).start();
            return;
        }
        view.animate().cancel();
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (z) {
            f = 1.0f;
        }
        view.setAlpha(f);
        n0();
    }

    public final void d(boolean z) {
        float height;
        boolean z2;
        int i;
        ku3 ku3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            jz4 jz4Var = this.Q0;
            if (jz4Var == null) {
                if (z) {
                    s(false);
                }
                jz4Var = this.Q0;
                if (jz4Var == null) {
                    return;
                }
            }
            if (jz4Var.b0) {
                this.u2 = new jib(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            xxa xxaVar = this.s2;
            if (xxaVar != null) {
                xxaVar.d();
                this.s2 = null;
            }
            jz4 jz4Var2 = this.Q0;
            if (jz4Var2 == null) {
                if (z) {
                    s(false);
                }
                jz4Var2 = this.Q0;
                if (jz4Var2 == null) {
                    return;
                }
            }
            jz4Var2.O = false;
            if (z && (ku3Var = this.R0) != null) {
                ku3Var.a(false);
            }
            int i2 = 4;
            pjb pjbVar = this.r;
            if (pjbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                pjbVar.setImportantForAccessibility(i);
            }
            jz4 jz4Var3 = this.Q0;
            if (z) {
                i2 = 0;
            }
            jz4Var3.setImportantForAccessibility(i2);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            wjb wjbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (wjbVar.getHeight() - this.Q0.h()) + (nm.n * 2.5f);
            }
            wjbVar.getHeight();
            jz4 jz4Var4 = this.Q0;
            jz4Var4.O = !z;
            if (this.n2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o2 = z2;
            if (z) {
                xxa xxaVar2 = new xxa(jz4Var4, xxa.p, height);
                this.s2 = xxaVar2;
                xxaVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new l32(this, height, (byte) 2));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new oib(this, (byte) 0));
                this.r2.addListener(new zib(this, (byte) 1));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(h63.h);
                this.r2.start();
                if (!this.W1) {
                    this.p2 = null;
                }
            }
            if (!z && this.j0 == 0 && !this.w2) {
                q();
            }
        }
    }

    public final void d0(boolean z) {
        WindowManager.LayoutParams layoutParams = this.h;
        if (z) {
            layoutParams.flags |= 128;
        } else {
            layoutParams.flags &= -129;
        }
        try {
            this.f.updateViewLayout(this.n, layoutParams);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xjb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
        }
        pjb pjbVar = this.r;
        if (z) {
            this.T.d();
            yv7.e().k(yv7.l1, 512);
            this.P = Float.valueOf(this.O);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new oib(this, (byte) 5));
            this.I.addListener(new fp4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.I.setDuration(250L);
                this.I.setInterpolator(h63.h);
            } else if (f <= 0.0f && pjbVar.a >= nm.M(20.0f)) {
                if (f < 0.0f && this.S) {
                    this.I.setDuration(200L);
                    this.I.setInterpolator(h63.h);
                    this.S = false;
                } else {
                    this.I.setDuration(400L);
                    this.I.setInterpolator(h63.h);
                }
            } else {
                this.I.setDuration(300L);
                this.I.setInterpolator(new pc4((byte) 1));
            }
            this.I.start();
            return;
        }
        this.P = null;
        this.M = f;
        i();
        pjbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        roe roeVar = this.I0;
        roeVar.clearAnimation();
        cjb cjbVar = this.F0;
        if ((cjbVar != null && cjbVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(roeVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    roeVar.setContentDescription(ki6.M0(2131754911, null));
                    i = 2131231764;
                }
            } else {
                str.equals("off");
            }
            roeVar.setContentDescription(ki6.M0(2131754910, null));
            i = 2131231765;
        } else {
            if (str.equals("on")) {
                roeVar.setContentDescription(ki6.M0(2131754909, null));
                i = 2131231766;
            }
            roeVar.setContentDescription(ki6.M0(2131754910, null));
            i = 2131231765;
        }
        if (roeVar.n != i) {
            roeVar.n = i;
            ValueAnimator valueAnimator = roeVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                roeVar.r = null;
            }
            roeVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(roeVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        ym2 ym2Var;
        if (z) {
            ym5 ym5Var = this.p1;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            ym5 ym5Var2 = this.q1;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
            }
            ym5 ym5Var3 = this.o1;
            if (ym5Var3 != null) {
                ym5Var3.f(true);
            }
            ym5 ym5Var4 = this.a1;
            if (ym5Var4 != null) {
                ym5Var4.f(true);
            }
        }
        if (this.e2 == z && this.f2 == H()) {
            return;
        }
        AnimatorSet animatorSet = this.d2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d2 = null;
        }
        this.e2 = z;
        this.f2 = H();
        if (z && (ym2Var = this.M0) != null && ym2Var.e) {
            ym2Var.a(false, z2);
        }
        m0(z2);
        uib uibVar = this.U0;
        um5 um5Var = this.Y0;
        um5 um5Var2 = this.X0;
        float f3 = 0.6f;
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.d2 = animatorSet2;
            Property property = View.ALPHA;
            if (z && this.j0 == 0 && !H()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(um5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.j0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = nm.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(um5Var2, property2, M3);
            if (z || this.j0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(um5Var, property, f3);
            if (!z && this.j0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = nm.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(um5Var, property2, M4);
            if (z || this.j0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(uibVar, property, f4);
            if (z || this.j0 != 0 || H()) {
                f5 = nm.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(uibVar, property2, f5));
            this.d2.setDuration(260L);
            this.d2.setInterpolator(h63.h);
            this.d2.start();
            return;
        }
        if (z && this.j0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        um5Var2.setAlpha(f);
        if (z && this.j0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = nm.M(16.0f);
        }
        um5Var2.setTranslationY(M);
        if (z || this.j0 != 0 || !H()) {
            f3 = 0.0f;
        }
        um5Var.setAlpha(f3);
        if (!z && this.j0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = nm.M(16.0f);
        }
        um5Var.setTranslationY(M2);
        if (z || this.j0 != 0 || H()) {
            f4 = 0.0f;
        }
        uibVar.setAlpha(f4);
        if (z || this.j0 != 0 || H()) {
            f5 = nm.M(16.0f);
        }
        uibVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        pa9 pa9Var = this.j1;
        if (pa9Var == null) {
            pa9 pa9Var2 = new pa9(2131624107, nm.M(28.0f), nm.M(28.0f), true, null);
            this.j1 = pa9Var2;
            pa9Var2.J *= 1.5f;
            pa9Var = pa9Var2;
        }
        this.k1.setAnimation(pa9Var);
        pa9 pa9Var3 = this.j1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            pa9Var3.J(i, false, false);
        } else if (z) {
            if (pa9Var3.e0 > 20) {
                pa9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
        } else {
            int i2 = pa9Var3.e0;
            if (i2 != 0 && i2 < 43) {
                pa9Var3.L(43);
                this.j1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        kgb kgbVar;
        Runnable runnable2;
        mjb mjbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        kh8 kh8Var = this.F1;
        if (kh8Var != null && (kgbVar = this.O1) != null) {
            kgbVar.j |= kh8Var.a();
            kgb kgbVar2 = this.O1;
            kh8 kh8Var2 = this.F1;
            File file = kgbVar2.Z0;
            if (file != null) {
                file.delete();
                kgbVar2.Z0 = null;
            }
            wu6 savedFilterState = kh8Var2.getSavedFilterState();
            kgbVar2.a1 = savedFilterState;
            if (!kgbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = kh8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = kgbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, kgbVar2.k0 / 2.0f, kgbVar2.l0 / 2.0f);
                        matrix.postRotate(-kgbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        kgbVar2.n0.preScale(kgbVar2.k0 / createBitmap.getWidth(), kgbVar2.l0 / createBitmap.getHeight());
                        kgbVar2.k0 = createBitmap.getWidth();
                        kgbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = kgbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            kgbVar2.Z0.delete();
                        }
                        String k = kgb.k(kgbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = kgbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        kgbVar2.Z0 = kgb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(kgbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                tg4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new ki7(kgbVar2, createBitmap, z, runnable2, (byte) 17));
                        }
                    }
                }
                runnable2 = runnable;
            } else {
                runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
            if (runnable2 == null) {
                kgb kgbVar3 = this.O1;
                if (!kgbVar3.K && (mjbVar = this.b1) != null) {
                    mjbVar.set(kgbVar3);
                }
            }
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new gq(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 != null && this.H1 != null) {
            kjb kjbVar = this.l0;
            if (kjbVar.getMeasuredWidth() > 0 && kjbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.O1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, kjbVar.getMeasuredWidth() / 2.0f, kjbVar.getMeasuredHeight() / 2.0f);
                    if ((this.O1.Q / 90) % 2 == 1) {
                        matrix.postScale(kjbVar.getMeasuredWidth() / kjbVar.getMeasuredHeight(), kjbVar.getMeasuredHeight() / kjbVar.getMeasuredWidth(), kjbVar.getMeasuredWidth() / 2.0f, kjbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / kjbVar.getMeasuredWidth()) * this.O1.k0, (1.0f / kjbVar.getMeasuredHeight()) * this.O1.l0);
                matrix.postConcat(this.O1.n0);
                matrix.postScale(kjbVar.getMeasuredWidth() / this.O1.i0, kjbVar.getMeasuredHeight() / this.O1.j0);
                this.H1.setTransform(matrix);
                this.H1.invalidate();
            }
        }
    }

    public final void h0(iz izVar, boolean z) {
        if (this.E2) {
            return;
        }
        gb6 gb6Var = new gb6(izVar.b(), this.c, null, this.b, new djb(this, (byte) 0));
        gb6Var.R1 = A();
        gb6Var.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        gb6Var.show();
    }

    public final void i() {
        ie8 ie8Var;
        if (this.N) {
            kjb kjbVar = this.l0;
            RectF rectF = this.h0;
            rectF.set(kjbVar.getLeft(), kjbVar.getTop(), kjbVar.getMeasuredWidth(), kjbVar.getMeasuredHeight());
            pjb pjbVar = this.r;
            rectF.offset(pjbVar.getX(), pjbVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            nm.Z1(f, rectF2, rectF, rectF3);
            kjbVar.setAlpha(this.M);
            kjbVar.setTranslationX((rectF3.left - kjbVar.getLeft()) - pjbVar.getX());
            kjbVar.setTranslationY((rectF3.top - kjbVar.getTop()) - pjbVar.getY());
            sjb sjbVar = this.J;
            if (sjbVar != null && (ie8Var = sjbVar.f) != null) {
                ie8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            kjbVar.setScaleX(rectF3.width() / kjbVar.getMeasuredWidth());
            kjbVar.setScaleY(rectF3.height() / kjbVar.getMeasuredHeight());
            this.m0.setAlpha(this.M);
            this.o0.setAlpha(this.M);
            this.p0.setAlpha(this.M);
            if (this.j0 == 2) {
                this.y1.setAlpha(this.M);
            }
        }
    }

    public final void i0(boolean z, boolean z2) {
        if (this.h2 != z) {
            this.h2 = z;
            float f = 0.0f;
            pdf pdfVar = this.N0;
            if (z2) {
                ViewPropertyAnimator animate = pdfVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(h63.h).withEndAction(new jib(this, z, (byte) 2)).start();
                return;
            }
            pdfVar.clearAnimation();
            if (z) {
                f = 1.0f;
            }
            this.N0.setAlpha(f);
            if (!z) {
                this.N0.b(false, false);
            }
        }
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xjb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        k1g k1gVar = this.Z0;
        if (k1gVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                nm.r(runnable);
            }
            rib ribVar = new rib(this, (byte) 0);
            this.i2 = ribVar;
            nm.i3(ribVar, 2000L);
        } else if (k1gVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            k1gVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                k1gVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.j2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(k1gVar, property, f));
            this.j2.addListener(new bpa(this, z, (byte) 3));
            this.j2.start();
            if (z) {
                rib ribVar2 = new rib(this, (byte) 1);
                this.i2 = ribVar2;
                nm.i3(ribVar2, 2000L);
            }
        }
    }

    public final void k() {
        kgb kgbVar;
        boolean z;
        if (this.z1 != null && (kgbVar = this.O1) != null && kgbVar.u) {
            File file = kgbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                kgbVar = this.O1;
                kgbVar.W0 = null;
            }
            kgbVar.W0 = kgb.w(this.c, "webp");
            bjb bjbVar = this.z1;
            kgb kgbVar2 = this.O1;
            ArrayList arrayList = kgbVar2.T0;
            if (this.S1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = bjbVar.k0(arrayList, false, false, true, z, kgbVar2);
            try {
                try {
                    k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.W0));
                    if (k0.isRecycled()) {
                        return;
                    }
                } catch (Throwable th) {
                    if (k0 != null && !k0.isRecycled()) {
                        k0.recycle();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
                try {
                    this.O1.W0.delete();
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                this.O1.W0 = null;
                if (k0 == null || k0.isRecycled()) {
                    return;
                }
            }
            k0.recycle();
        }
    }

    public final void k0() {
        cib cibVar = this.u0;
        if (cibVar != null) {
            cibVar.dismiss();
            this.u0 = null;
        }
        cib cibVar2 = new cib(this.b, 86400, this.a);
        cibVar2.L0();
        cibVar2.N0(this.C0);
        p5c p5cVar = this.B0;
        p5c p5cVar2 = p5cVar;
        if (p5cVar == null) {
            if (this.R != 0) {
                p5cVar2 = gj7.w1(this.c).n1(this.R);
            } else {
                p5cVar2 = new TLObject();
            }
        }
        cibVar2.M0(p5cVar2);
        cibVar2.y1 = this.Q;
        cibVar2.N1 = new iib(this, (byte) 19);
        cibVar2.A0(false);
        cibVar2.J0(1);
        cibVar2.H0(false);
        cibVar2.P1 = new iib(this, (byte) 20);
        cibVar2.M1 = new nib(this, (byte) 12);
        this.u0 = cibVar2;
        cibVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xjb.l0(int, boolean, boolean):void");
    }

    public final void m() {
        boolean z;
        if (this.O == 0.0f && this.M >= 1.0f && !this.G2) {
            z = false;
        } else {
            z = true;
        }
        if (z == this.F2) {
            return;
        }
        z86 z86Var = this.H;
        if (z86Var != null) {
            z86Var.b(!z);
        }
        this.F2 = z;
    }

    public final void m0(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        float f;
        boolean z7;
        cjb cjbVar;
        byte b = this.j0;
        ym2 ym2Var = this.M0;
        boolean z8 = false;
        if (b == 0 && this.S1 == 1 && !ym2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        ljb ljbVar = this.E0;
        boolean i = ljbVar.i();
        zm2 zm2Var = this.K0;
        zm2Var.setSelected(i);
        if (ym2Var != null && ym2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.r0, z3, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && this.c2 != null && !ym2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.I0, z4, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && (cjbVar = this.F0) != null && cjbVar.a && !ym2Var.e && !ljbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.J0, z5, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && !ym2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(zm2Var, z6, z);
        c0(this.L0, ym2Var.e, z);
        if (ljbVar.i()) {
            f = ljbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.S0.e(z, f);
        boolean z9 = ym2Var.e;
        ym5 ym5Var = this.r1;
        if (z9) {
            ym5Var.y();
        } else {
            ym5Var.f(true);
        }
        f(this.e2, z);
        if (this.S1 == -1 && this.j0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        nm.U3(this.W0, z7, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z8 = true;
        }
        nm.U3(this.V0, z8, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = gj7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add("auto");
            this.y2.add("on");
            float f = gj7.g1().getFloat("frontflash_warmth", 0.9f);
            ip4 ip4Var = this.s;
            ip4Var.o = f;
            ip4Var.n = ip4.f(f);
            ip4Var.g();
            ip4Var.p = gj7.g1().getFloat("frontflash_intensity", 1.0f);
            ip4Var.i();
        }
    }

    public final void n0() {
        roe roeVar = this.L0;
        roeVar.setTranslationX(-0.0f);
        float alpha = (roeVar.getAlpha() * nm.M(46.0f)) + 0.0f;
        soe soeVar = this.J0;
        soeVar.setTranslationX(-alpha);
        float alpha2 = (soeVar.getAlpha() * nm.M(46.0f)) + alpha;
        zm2 zm2Var = this.K0;
        zm2Var.setTranslationX(-alpha2);
        float alpha3 = (zm2Var.getAlpha() * nm.M(46.0f)) + alpha2;
        roe roeVar2 = this.I0;
        roeVar2.setTranslationX(-alpha3);
        float alpha4 = roeVar2.getAlpha();
        gp4 gp4Var = this.r0;
        gp4Var.setTranslationX(0.0f);
        float alpha5 = gp4Var.getAlpha();
        float M = (alpha4 * nm.M(46.0f)) + alpha3 + nm.M(8.0f);
        qx qxVar = this.M0.a;
        qxVar.setPadding((int) ((alpha5 * nm.M(46.0f)) + 0.0f + nm.M(8.0f)), 0, (int) M, 0);
        qxVar.invalidate();
    }

    public final void o() {
        cjb cjbVar = this.F0;
        boolean z = false;
        if (cjbVar != null && cjbVar.getTextureView() != null) {
            Bitmap bitmap = this.F0.getTextureView().getBitmap();
            if (bitmap == null) {
                this.g2 = false;
                return;
            }
            int width = bitmap.getWidth() / 12;
            int height = bitmap.getHeight() / 12;
            float f = 0.0f;
            for (int i = 0; i < 10; i++) {
                int i2 = 0;
                while (i2 < 10) {
                    i2++;
                    f += nm.B(bitmap.getPixel((i + 1) * width, i2 * height));
                }
            }
            bitmap.recycle();
            if (f / 100.0f < 0.22f) {
                z = true;
            }
            this.g2 = z;
            return;
        }
        this.g2 = false;
    }

    public final void o0(boolean z) {
        int i;
        pa9 pa9Var = this.l1;
        if (pa9Var != null) {
            int[] iArr = pa9Var.e;
            kgb kgbVar = this.O1;
            int i2 = 0;
            if (z) {
                if (kgbVar != null && kgbVar.y0) {
                    i2 = iArr[0];
                }
                pa9Var.L(i2);
                pa9 pa9Var2 = this.l1;
                if (pa9Var2 != null) {
                    pa9Var2.start();
                    return;
                }
                return;
            }
            if (kgbVar != null && kgbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            pa9Var.J(i, false, true);
            this.l1.L(i);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            cib cibVar = this.u0;
            if (cibVar != null) {
                cibVar.dismiss();
                this.u0 = null;
            }
            kgb kgbVar = this.O1;
            long j = 0;
            if (kgbVar != null && !kgbVar.h) {
                if ((this.w && kgbVar.g) || kgbVar.b != 0) {
                    kgbVar.j = false;
                }
                kgbVar.i(false);
            }
            this.O1 = null;
            a8f a8fVar = this.V;
            mjb mjbVar = this.b1;
            if (a8fVar != null && mjbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                ccf ccfVar = mjbVar.H;
                if (ccfVar != null) {
                    ccfVar.f0();
                    mjbVar.H.l0();
                    mjbVar.H = null;
                }
                ccf ccfVar2 = mjbVar.y;
                if (ccfVar2 != null) {
                    j = ccfVar2.S();
                    mjbVar.y.f0();
                    mjbVar.y.l0();
                    mjbVar.y = null;
                }
                ccf ccfVar3 = mjbVar.e;
                if (ccfVar3 != null) {
                    j = ccfVar3.S();
                    mjbVar.e.f0();
                    mjbVar.e.l0();
                    mjbVar.e = null;
                }
                a8fVar.a(Long.valueOf(j), new jib(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (mjbVar != null && !z) {
                mjbVar.set(null);
            }
            e(0.0f, z, new gib(this, (byte) 7));
            boolean z2 = this.N;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.f1.b(false, true);
            }
            rz4.a().c(this.D2);
            int i = this.c;
            yv7.f(i).n(this, yv7.H5);
            yv7.f(i).n(this, yv7.e3);
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        gib gibVar = new gib(this, (byte) 3);
        bjb bjbVar = this.z1;
        kgb kgbVar = this.O1;
        if (bjbVar != null && kgbVar != null) {
            kgbVar.f();
            boolean l0 = bjbVar.l0();
            boolean z = bjbVar.s0.getPainting().E;
            Utilities.g.b(new fea(this, bjbVar, kgbVar.i0, kgbVar.j0, kgbVar, z, l0, gibVar, (byte) 1));
            return;
        }
        gibVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.F0 == null && activity != null) {
            this.F0 = new cjb(this, activity, gj7.g1().getBoolean("stories_camera", false));
            de9 de9Var = this.S0;
            float f = 0.0f;
            if (de9Var != null) {
                de9Var.k0 = 0.0f;
                de9Var.l0.f(true, 0.0f);
            }
            this.F0.recordHevc = !this.E0.i();
            this.F0.setThumbDrawable(z());
            this.F0.initTexture();
            this.F0.setDelegate(new nib(this, (byte) 0));
            soe soeVar = this.J0;
            if (this.F0.a && this.j0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(soeVar, z, true);
            zm2 zm2Var = this.K0;
            if (!this.F0.a) {
                f = nm.M(46.0f);
            }
            zm2Var.setTranslationX(f);
            this.E0.setCameraView(this.F0);
            if (gj7.g1().getInt("storyhint2", 0) < 1) {
                this.a1.y();
                gj7.g1().edit().putInt("storyhint2", gj7.g1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!pv3.g0(this.F0.getContext()) || !gj7.g1().getBoolean("dualcam", pv3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && gj7.g1().getInt("storydualhint", 0) < 2) {
                this.p1.y();
            }
            wd1 wd1Var = this.G0;
            if (wd1Var == null) {
                wd1Var = new wd1(activity, new iib(this, (byte) 4));
                this.G0 = wd1Var;
            }
            wd1Var.a(this.F0);
            h2a h2aVar = this.H0;
            if (h2aVar != null) {
                ljb ljbVar = this.E0;
                Object blurRenderNode = ljbVar.getBlurRenderNode();
                h2aVar.J = ljbVar;
                h2aVar.K = blurRenderNode;
                h2aVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        cjb cjbVar;
        if ((this.T1 || this.U1) && (cjbVar = this.F0) != null && cjbVar.isFrontface()) {
            int i = this.x2;
            if (i == 2 || (i == 1 && this.g2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        kgb kgbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 == null && (kgbVar = this.O1) != null) {
            boolean z = kgbVar.K;
            mjb mjbVar = this.b1;
            wu6 wu6Var = null;
            if (!z) {
                if (kgbVar.Z0 == null) {
                    q = mjbVar.getPhotoBitmap();
                } else {
                    nib nibVar = new nib(this, (byte) 4);
                    Point point = nm.q;
                    q = kgb.q(nibVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.O1.K) {
                z9f textureView = mjbVar.getTextureView();
                int orientation = mjbVar.getOrientation();
                kgb kgbVar2 = this.O1;
                if (kgbVar2 != null) {
                    wu6Var = kgbVar2.a1;
                }
                kh8 kh8Var = new kh8(this.b, textureView, bitmap, null, orientation, wu6Var, null, 0, false, false, this.v0, this.a);
                this.F1 = kh8Var;
                this.r.addView(kh8Var);
                ih8 ih8Var = this.G1;
                if (ih8Var != null) {
                    ih8Var.setFilterView(this.F1);
                }
                TextureView myTextureView = this.F1.getMyTextureView();
                this.H1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                mjbVar.o(this.H1, this.F1);
                TextureView textureView2 = this.H1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.H1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                zg8 blurControl = this.F1.getBlurControl();
                this.I1 = blurControl;
                kjb kjbVar = this.l0;
                if (blurControl != null) {
                    kjbVar.addView(blurControl);
                }
                bh8 curveControl = this.F1.getCurveControl();
                this.J1 = curveControl;
                if (curveControl != null) {
                    kjbVar.addView(curveControl);
                }
                V();
                this.F1.getDoneTextView().setOnClickListener(new hib(this, (byte) 1));
                this.F1.getCancelTextView().setOnClickListener(new hib(this, (byte) 2));
                this.F1.getToolsView().setVisibility(8);
                this.F1.getToolsView().setAlpha(0.0f);
                this.F1.getToolsView().setTranslationY(nm.M(186.0f));
                this.F1.m0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        jz4 jz4Var = this.Q0;
        ljb ljbVar = this.E0;
        if (jz4Var != null) {
            if (ljbVar != null && ljbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            jz4 jz4Var2 = this.Q0;
            if (z3 != jz4Var2.T) {
                jz4Var = jz4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (jz4Var != null) {
            v();
        }
        lu6 lu6Var = this.q2;
        boolean z4 = !z;
        if (ljbVar != null && ljbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        jz4 jz4Var3 = new jz4(this, this.c, this.b, this.a, lu6Var, z, z4, z2);
        this.Q0 = jz4Var3;
        jz4Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(ljbVar.i());
        this.Q0.setMaxCount(Math.min(10, um2.b() - ljbVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new gib(this, (byte) 17));
        this.Q0.setOnSelectListener(new lq2(this, z, (byte) 2));
        this.Q0.setOnSelectMultipleListener(new io6(this, (byte) 2));
        sb6 sb6Var = this.p2;
        if (sb6Var != null) {
            r32 r32Var = this.Q0.e;
            r32Var.B = sb6Var;
            r32Var.k0();
        }
        this.n.addView(this.Q0, nqh.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xjb.t():void");
    }

    public final void u(boolean z) {
        wd1 wd1Var = this.G0;
        if (wd1Var != null) {
            wd1Var.f = null;
            Utilities.e.a((a79) wd1Var.h);
            this.G0 = null;
            ljb ljbVar = this.E0;
            if (ljbVar != null) {
                ljbVar.c.b(null);
            }
        }
        h2a h2aVar = this.H0;
        if (h2aVar != null) {
            h2aVar.J = null;
            h2aVar.K = null;
            h2aVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new gib(this, (byte) 9));
                return;
            }
            b0(new gib(this, (byte) 10));
            this.F0.destroy(true, null);
            nm.F2(this.F0);
            ljb ljbVar2 = this.E0;
            if (ljbVar2 != null) {
                ljbVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        jz4 jz4Var = this.Q0;
        if (jz4Var == null) {
            return;
        }
        this.n.removeView(jz4Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        xxa xxaVar = this.s2;
        if (xxaVar != null) {
            xxaVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        kh8 kh8Var = this.F1;
        if (kh8Var == null) {
            return;
        }
        kh8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        kjb kjbVar = this.l0;
        if (textureView != null) {
            kjbVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        zg8 zg8Var = this.I1;
        if (zg8Var != null) {
            kjbVar.removeView(zg8Var);
            this.I1 = null;
        }
        bh8 bh8Var = this.J1;
        if (bh8Var != null) {
            kjbVar.removeView(bh8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        bjb bjbVar = this.z1;
        if (bjbVar != null) {
            bjbVar.v0.removeAllViews();
            bjb bjbVar2 = this.z1;
            vd1 vd1Var = bjbVar2.Q1;
            if (vd1Var != null) {
                vd1Var.b.e();
                wd1 wd1Var = vd1Var.c;
                if (wd1Var != null) {
                    wd1Var.e();
                    vd1Var.c = null;
                }
            }
            bjbVar2.s0.h();
            bjbVar2.v0.setVisibility(8);
            bjbVar2.u0.setVisibility(8);
            bjbVar2.i0.postRunnable(new yt6((byte) 10));
            o58 o58Var = bjbVar2.U1;
            if (o58Var != null) {
                o58Var.dismiss();
            }
            po2 po2Var = bjbVar2.z1;
            if (po2Var != null) {
                po2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            ui9 ui9Var = this.A1;
            kjb kjbVar = this.l0;
            if (ui9Var != null) {
                kjbVar.removeView(ui9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                kjbVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                kjbVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                kjbVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                kjbVar.removeView(view4);
                this.E1 = null;
            }
        }
    }

    public final Drawable z() {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "cthumb.jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap != null) {
            return new BitmapDrawable(bitmap);
        }
        return this.b.getResources().getDrawable(2131231501);
    }
}
