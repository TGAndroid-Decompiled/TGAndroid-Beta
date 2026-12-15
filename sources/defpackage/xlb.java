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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xlb implements ov7 {
    public static xlb H2;
    public mn2 A0;
    public View A1;
    public final skb A2;
    public final llb B0;
    public View B1;
    public boolean B2;
    public clb C0;
    public sh8 C1;
    public boolean C2;
    public ud1 D0;
    public final qh8 D1;
    public boolean D2;
    public final u86 E;
    public final b3a E0;
    public TextureView E1;
    public hlb E2;
    public ValueAnimator F;
    public final x3c F0;
    public ih8 F1;
    public float F2;
    public slb G;
    public final y3c G0;
    public kh8 G1;
    public ValueAnimator G2;
    public float H;
    public final rn2 H0;
    public File H1;
    public final RectF I;
    public final x3c I0;
    public ArrayList I1;
    public float J;
    public final qn2 J0;
    public ArrayList J1;
    public boolean K;
    public final drc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public gib L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public iy4 N0;
    public long N1;
    public long O;
    public vt3 O0;
    public boolean O1;
    public boolean P;
    public final we9 P0;
    public int P1;
    public final qo Q;
    public final o61 Q0;
    public boolean Q1;
    public Runnable R;
    public final ukb R0;
    public boolean R1;
    public wmc S;
    public final no4 S0;
    public boolean S1;
    public int T;
    public final no4 T0;
    public boolean T1;
    public int U;
    public final rm5 U0;
    public float U1;
    public int V;
    public final rm5 V0;
    public int V1;
    public boolean W;
    public final sed W0;
    public boolean W1;
    public boolean X;
    public final vm5 X0;
    public boolean X1;
    public boolean Y;
    public final mlb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final s83 a;
    public int a0;
    public final u2c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final uqc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final fv8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final nlb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final tkb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final ft3 f1;
    public Runnable f2;
    public byte g0;
    public eb9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final hb9 h1;
    public teb h2;
    public final klb i0;
    public eb9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final n91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final vm5 l1;
    public boolean l2;
    public final lib m0;
    public final vm5 m1;
    public nb6 m2;
    public final wlb n;
    public final FrameLayout n0;
    public final vm5 n1;
    public ju6 n2;
    public final no4 o0;
    public final vm5 o1;
    public ValueAnimator o2;
    public final hba p0;
    public final gv8 p1;
    public nza p2;
    public final wva q0;
    public final tfc q1;
    public Boolean q2;
    public final plb r;
    public bkb r0;
    public kd1 r1;
    public ikb r2;
    public final po4 s;
    public final cn0 s0;
    public ilb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public jlb t1;
    public boolean t2;
    public final qz8 u0;
    public final u2c u1;
    public int u2;
    public boolean v0;
    public final o61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public blb w1;
    public tlb w2;
    public long x;
    public String x0;
    public pj9 x1;
    public boolean x2;
    public olb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public gkb y2;
    public zjb z0;
    public View z1;
    public f33 z2;

    public xlb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        s83 s83Var = new s83();
        this.a = s83Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new qo((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new zjb();
        this.I1 = null;
        this.J1 = null;
        this.K1 = null;
        this.P1 = 0;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.T1 = false;
        this.V1 = -3;
        this.X1 = false;
        xkb xkbVar = new xkb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new py4() {
            @Override
            public final void a(my4 my4Var, int[] iArr) {
                we9 we9Var = xlb.this.P0;
                if (we9Var != null) {
                    we9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.E = LaunchActivity.c0();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.h = layoutParams;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        bm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        wlb wlbVar = new wlb(this, activity);
        this.n = wlbVar;
        mkb mkbVar = new mkb(this, (byte) 7);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(wlbVar, mkbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        po4 po4Var = new po4(activity, windowManager, this.n, layoutParams);
        this.s = po4Var;
        po4Var.a(new flb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        wlb wlbVar2 = this.n;
        plb plbVar = new plb(this, activity);
        this.r = plbVar;
        wlbVar2.addView(plbVar);
        plb plbVar2 = this.r;
        klb klbVar = new klb(this, activity);
        this.i0 = klbVar;
        plbVar2.addView(klbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new cn0(this.i0);
        this.t0 = new Object();
        plb plbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        plbVar3.addView(frameLayout);
        plb plbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        plbVar4.addView(frameLayout2);
        plb plbVar5 = this.r;
        lib libVar = new lib((byte) 1, activity, this);
        this.m0 = libVar;
        plbVar5.addView(libVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        plb plbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        plbVar6.addView(frameLayout3);
        e41.a(this.n, new zz((byte) 16));
        llb llbVar = new llb(this, activity, this.s0, this.r, s83Var);
        this.B0 = llbVar;
        wlb wlbVar3 = this.n;
        Objects.requireNonNull(wlbVar3);
        llbVar.setCancelGestures(new y8b(wlbVar3, (byte) 20));
        this.B0.setResetState(new gkb(this, (byte) 21));
        this.i0.addView(this.B0, j3f.e(-1, -1, 119));
        this.B0.setOnClickListener(new okb(this, (byte) 13));
        klb klbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        klbVar2.setBackgroundColor(i2);
        klb klbVar3 = this.i0;
        sj sjVar = jsc.a;
        klbVar3.setOutlineProvider(new hsc(0, bm.M(12.0f)));
        this.i0.setClipToOutline(true);
        gkb gkbVar = new gkb(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        f73 f73Var = f73.h;
        view.s = new gn((View) view, 0L, 350L, f73Var);
        view.J = new j38(view, (byte) 20);
        view.y = gkbVar;
        this.D1 = view;
        mlb mlbVar = new mlb(this, activity, this.s0, this.t0);
        this.Y0 = mlbVar;
        mlbVar.setCollageView(this.B0);
        mlb mlbVar2 = this.Y0;
        mlbVar2.w = new gkb(this, (byte) 23);
        mlbVar2.setOnTapListener(new gkb(this, (byte) 24));
        this.Y0.setVisibility(8);
        mlb mlbVar3 = this.Y0;
        mlbVar3.O = new gkb(this, (byte) 25);
        this.i0.addView(mlbVar3, j3f.e(-1, -1, 119));
        this.i0.addView(this.D1, j3f.e(-1, -1, 119));
        wlb wlbVar4 = this.n;
        nlb nlbVar = new nlb(this, activity, wlbVar4, wlbVar4, this.r, s83Var, this.s0);
        this.d1 = nlbVar;
        nlbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new kja((byte) 21));
        e41.a(this.m0, new dz(this, (byte) 23));
        this.d1.setOnHeightUpdate(new hkb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new hkb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new hkb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new hkb(this, (byte) 7));
        qz8 qz8Var = new qz8((byte) 13, activity, this);
        this.u0 = qz8Var;
        this.r.addView(qz8Var);
        u2c u2cVar = new u2c(activity, this.r, this.i0, s83Var, this.s0);
        this.a1 = u2cVar;
        u2cVar.setOnTimelineClick(new gkb(this, (byte) 17));
        this.a1.setOnHeightChange(new gkb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, j3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        uqc uqcVar = new uqc(activity);
        this.b1 = uqcVar;
        uqcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, j3f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, j3f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, j3f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        u2c u2cVar2 = new u2c(activity, this.r, this.i0, s83Var, this.s0);
        this.u1 = u2cVar2;
        u2cVar2.Y0 = true;
        u2cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, j3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        tkb tkbVar = new tkb(this, activity, s83Var, this.s0);
        this.e1 = tkbVar;
        tkbVar.setVisibility(8);
        this.m0.addView(this.e1, j3f.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(ii6.M0(2131754874, null));
        no4 no4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        no4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232287);
        no4 no4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        no4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(eyb.c0(553648127, 1, -1));
        this.o0.setOnClickListener(new okb(this, (byte) 2));
        this.j0.addView(this.o0, j3f.e(56, 56, 51));
        this.s.a(this.o0);
        hba hbaVar = new hba(activity, i);
        this.p0 = hbaVar;
        hbaVar.a(false, false);
        this.p0.setOnClickListener(new ly8(this, activity, (byte) 29));
        this.j0.addView(this.p0, j3f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        wva wvaVar = new wva(activity);
        this.q0 = wvaVar;
        wvaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(ii6.M0(2131745995, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, j3f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, j3f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        hkb hkbVar = new hkb(this, (byte) 8);
        wlb wlbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = hkbVar;
        imageView2.a = i;
        imageView2.b = wlbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(eyb.c0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new vh3(imageView2, (byte) 5));
        imageView2.f = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        vm5 vm5Var = new vm5(activity, 1);
        vm5Var.o(1.0f, -71.0f);
        vm5Var.d = 2000L;
        vm5Var.V = false;
        vm5Var.I.r(true, false);
        this.l1 = vm5Var;
        vm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, j3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        hb9 hb9Var = this.h1;
        gib gibVar = this.L1;
        if (gibVar != null && gibVar.Y) {
            i3 = 2131231767;
        } else {
            i3 = 2131231758;
        }
        hb9Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(eyb.c0(553648127, 1, -1));
        this.h1.setOnClickListener(new okb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        n91 n91Var = new n91(activity);
        this.k1 = n91Var;
        n91Var.setBackground(eyb.c0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new okb(this, (byte) 4));
        this.k0.addView(this.k1, j3f.r(46, 56, 53));
        this.k0.addView(this.h1, j3f.r(46, 56, 53));
        this.k0.addView(this.f1, j3f.e(46, 56, 53));
        x3c x3cVar = new x3c(activity);
        this.F0 = x3cVar;
        x3cVar.setBackground(eyb.c0(553648127, 1, -1));
        this.F0.setOnClickListener(new okb(this, (byte) 5));
        this.F0.setOnLongClickListener(new yt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, j3f.e(56, 56, 53));
        y3c y3cVar = new y3c(activity);
        this.G0 = y3cVar;
        y3cVar.setContentDescription(ii6.M0(2131754882, null));
        this.G0.setOnClickListener(new okb(this, (byte) 6));
        boolean g0 = bv3.g0(activity);
        y3c y3cVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        y3cVar2.setVisibility(i4);
        y3c y3cVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        y3cVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, j3f.e(56, 56, 53));
        ?? x3cVar2 = new x3c(activity);
        this.H0 = x3cVar2;
        x3cVar2.setContentDescription(ii6.M0(2131754891, null));
        this.H0.setBackground(eyb.c0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (mn2) mn2.a().get(6);
        }
        this.H0.setOnClickListener(new okb(this, (byte) 7));
        this.H0.a(new nn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, j3f.e(56, 56, 53));
        x3c x3cVar3 = new x3c(activity);
        this.I0 = x3cVar3;
        x3cVar3.setContentDescription(ii6.M0(2131754890, null));
        this.I0.setBackground(eyb.c0(553648127, 1, -1));
        this.I0.a(new nn2(new mn2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new okb(this, (byte) 8));
        this.s.a(this.I0);
        this.j0.addView(this.I0, j3f.e(56, 56, 53));
        qn2 qn2Var = new qn2(activity, this.s);
        this.J0 = qn2Var;
        qn2Var.a.A0(6);
        this.J0.setSelected((mn2) null);
        this.J0.setOnLayoutClick(new hkb(this, (byte) 9));
        this.j0.addView(this.J0, j3f.e(-1, 56, 53));
        vm5 vm5Var2 = new vm5(activity, 1);
        vm5Var2.o(1.0f, -20.0f);
        vm5Var2.d = 5000L;
        vm5Var2.j(true);
        vm5Var2.u(ii6.M0(2131744273, null));
        vm5Var2.r0 = new hxa((byte) 6);
        this.m1 = vm5Var2;
        vm5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, j3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        vm5 vm5Var3 = new vm5(activity, 2);
        vm5Var3.o(0.0f, 28.0f);
        vm5Var3.d = 5000L;
        vm5Var3.q(true);
        this.n1 = vm5Var3;
        this.j0.addView(vm5Var3, j3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        vm5 vm5Var4 = new vm5(activity, 1);
        vm5Var4.o(1.0f, -20.0f);
        vm5Var4.d = 5000L;
        vm5Var4.u(ii6.M0(2131744261, null));
        this.o1 = vm5Var4;
        vm5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, j3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new gn((View) view2, 0L, 250L, f73Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        io ioVar = new io(false, true, true);
        view2.c = ioVar;
        ioVar.n(0.3f, 250L, f73Var);
        ioVar.w(bm.M(13.0f));
        ioVar.u(-1);
        ioVar.x(bm.o());
        ioVar.setCallback(view2);
        ioVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, j3f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.M();
        we9 we9Var = new we9(activity);
        this.P0 = we9Var;
        we9Var.setDelegate(xkbVar);
        we9 we9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        we9Var2.o0 = -1.0f;
        we9Var2.p0 = z;
        we9Var2.invalidate();
        this.l0.addView(this.P0, j3f.e(-1, 100, 87));
        this.s.a(this.P0);
        we9 we9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        we9Var3.e(true, f2);
        o61 o61Var = new o61(s83Var, activity, true);
        this.Q0 = o61Var;
        o61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(ii6.M0(2131748506, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, j3f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new okb(this, (byte) 9));
        vm5 vm5Var5 = new vm5(activity, 3);
        vm5Var5.q(true);
        vm5Var5.u(ii6.M0(2131744271, null));
        vm5Var5.h = bm.M(320.0f);
        vm5Var5.d = 5000L;
        vm5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = vm5Var5;
        this.l0.addView(vm5Var5, j3f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        sed sedVar = new sed(activity);
        this.W0 = sedVar;
        sedVar.N = false;
        sedVar.setAlpha(0.0f);
        this.l0.addView(this.W0, j3f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new mkb(this, (byte) 8));
        sed sedVar2 = this.W0;
        this.U1 = 0.0f;
        sedVar2.b(false, 0.0f);
        b3a b3aVar = new b3a(activity, i, new gkb(this, (byte) 20));
        this.E0 = b3aVar;
        b3aVar.c = new hkb(this, (byte) 10);
        this.l0.addView(b3aVar, j3f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        ukb ukbVar = new ukb(this, activity);
        this.R0 = ukbVar;
        ukbVar.setOnSwitchModeListener(new hkb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new hkb(this, (byte) 12));
        this.n0.addView(this.R0, j3f.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(ii6.M0(2131754747, null));
        this.S0.setImageResource(2131232801);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(eyb.c0(553648127, 1, -1));
        this.n0.addView(this.S0, j3f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new okb(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(ii6.M0(2131748508, null));
        this.T0.setImageResource(2131232802);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(eyb.c0(553648127, 1, -1));
        this.n0.addView(this.T0, j3f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new okb(this, (byte) 11));
        rm5 rm5Var = new rm5(activity);
        this.U0 = rm5Var;
        this.n0.addView(rm5Var, j3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        rm5 rm5Var2 = new rm5(activity);
        this.V0 = rm5Var2;
        rm5Var2.a.t(ii6.M0(2131744260, null), false, true);
        rm5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, j3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o61 o61Var2 = new o61(s83Var, activity, true);
        o61Var2.setRoundRadius(24);
        this.v1 = o61Var2;
        o61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(ii6.M0(2131744246, null), false, true);
        this.v1.setOnClickListener(new okb(this, (byte) 12));
        this.n0.addView(this.v1, j3f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, j3f.e(-1, -1, 119));
        frameLayout5.a(0, 2131231747, ii6.M0(2131754809, null));
        frameLayout5.a(2, 2131232294, ii6.M0(2131754751, null));
        frameLayout5.a(1, 2131232296, ii6.M0(2131754802, null));
        frameLayout5.a(3, 2131231737, ii6.M0(2131751658, null));
        frameLayout5.a(4, 2131232293, ii6.M0(2131754806, null));
        String M0 = ii6.M0(2131745274, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        ev8 ev8Var = new ev8(frameLayout5, activity, M0, true);
        frameLayout5.c = ev8Var;
        ev8Var.setContentDescription(ii6.M0(2131745274, null));
        frameLayout5.addView(frameLayout5.c, j3f.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new hkb(this, (byte) 13));
        this.n0.addView(this.c1, j3f.e(-1, 52, 23));
        tfc tfcVar = new tfc(activity);
        this.q1 = tfcVar;
        tfcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, j3f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        gv8 gv8Var = new gv8(activity, i, s83Var);
        this.p1 = gv8Var;
        this.i0.addView(gv8Var, j3f.e(-1, -1, 119));
        m0(false);
    }

    public static xlb D(Activity activity, int i) {
        xlb xlbVar = H2;
        if (xlbVar != null && (xlbVar.b != activity || xlbVar.c != i)) {
            xlbVar.p(false);
            xlbVar = null;
            H2 = null;
        }
        if (xlbVar == null) {
            xlb xlbVar2 = new xlb(activity, i);
            H2 = xlbVar2;
            return xlbVar2;
        }
        return xlbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = o40.e(context, 2131232799);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new glb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        xlb xlbVar = H2;
        if (xlbVar != null) {
            xlbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        gib gibVar = this.L1;
        if (gibVar != null) {
            return gibVar.r();
        }
        return 1;
    }

    public final String B() {
        clb clbVar = this.C0;
        if (clbVar != null && clbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final vt3 C() {
        if (this.O0 == null) {
            vt3 vt3Var = new vt3(this.b);
            this.O0 = vt3Var;
            this.l0.addView(vt3Var, j3f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        clb clbVar = this.C0;
        if (clbVar != null && clbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                ArrayList arrayList = this.v2;
                if (this.u2 + 1 >= arrayList.size()) {
                    i = 0;
                } else {
                    i = this.u2 + 1;
                }
                return (String) arrayList.get(i);
            }
            return this.C0.getCameraSession().getNextFlashMode();
        }
        return null;
    }

    public final ImageView F() {
        if (this.j1 == null) {
            eb9 eb9Var = new eb9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = eb9Var;
            eb9Var.h = true;
            gib gibVar = this.L1;
            if (gibVar != null && gibVar.y0) {
                eb9Var.I(35);
                this.i1.L(36);
            } else {
                eb9Var.L(0);
                this.i1.I(0);
            }
            this.i1.a0 = true;
            int u0 = eyb.u0(eyb.D9, this.a);
            this.i1.M(u0, "Sunny");
            this.i1.M(u0, "Path 6");
            this.i1.M(u0, "Path");
            this.i1.M(u0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(eyb.c0(553648127, 1, -1));
            this.j1.setOnClickListener(new okb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, j3f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        blb blbVar = this.w1;
        if (blbVar == null) {
            return;
        }
        this.w2 = null;
        blbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-bm.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(bm.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-bm.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        float f;
        if (this.B0.i()) {
            f = this.B0.getFilledProgress();
        } else {
            f = 0.0f;
        }
        if (!this.b2 && f >= 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean I() {
        iy4 iy4Var;
        if (!this.X && (iy4Var = this.N0) != null) {
            if (iy4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xlb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            teb tebVar = this.h2;
            if (tebVar != null) {
                bm.r(tebVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new teb(this, runnable, (byte) 27);
            mlb mlbVar = this.Y0;
            mlbVar.setAlpha(0.0f);
            mlbVar.setVisibility(0);
            mlbVar.n(this.L1, this.h2, j);
            mlbVar.q(this.L1, false);
            bm.g3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xlb.L():boolean");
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
        we9 we9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            we9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        nlb nlbVar = this.d1;
        lib libVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            libVar.setVisibility(i8);
            nlbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        uqc uqcVar = this.b1;
        mlb mlbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            libVar.setVisibility(i5);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (i2 == 2) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            mlbVar.setVisibility(i6);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            if (i2 == 2) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            this.q0.setVisibility(i7);
            v();
            tfc tfcVar = this.q1;
            tfcVar.setAlpha(0.0f);
            tfcVar.setVisibility(8);
            uqcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        qh8 qh8Var = this.D1;
        if (i2 == 1) {
            gib gibVar = this.L1;
            if (gibVar == null || !gibVar.n) {
                t();
                G();
            }
            if (qh8Var != null) {
                qh8Var.setAllowTouch(false);
            }
            mlbVar.x(2, false);
            mlbVar.x(3, false);
            mlbVar.x(4, false);
            mlbVar.x(5, false);
            mlbVar.x(7, false);
            gib gibVar2 = this.L1;
            j = 0;
            if (gibVar2 != null && gibVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            uqcVar.setVisibility(i4);
            libVar.setAlpha(1.0f);
            libVar.setTranslationY(0.0f);
            gib gibVar3 = this.L1;
            if (gibVar3 == null || gibVar3.J0 == 0) {
                i9 = 0;
            }
            nlbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            vt3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            xf3 xf3Var = C.h;
            if (xf3Var != null) {
                bm.r(xf3Var);
            }
            xf3 xf3Var2 = new xf3(C, (byte) 18);
            C.h = xf3Var2;
            bm.g3(xf3Var2, 3500L);
            we9Var.h();
        }
        this.W1 = false;
        if (qh8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            qh8Var.setAllowTouch(z2);
        }
        if (nlbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            nlbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            qy6.d0(i10).D(0);
            qy6.d0(i10).Y0(false, true, false, 0);
            qy6.d0(i10).Y0(false, true, false, 2);
            cgb O1 = mj7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            mj7.s1(i10).O1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xlb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            klb klbVar = this.i0;
            klbVar.setAlpha(1.0f);
            klbVar.setTranslationX(0.0f);
            klbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        gkb gkbVar = this.y2;
        if (gkbVar != null) {
            gkbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        gib gibVar = this.L1;
        if (gibVar != null) {
            if (gibVar.n) {
                t();
                G();
                r();
            } else if (gibVar.u) {
                if (gibVar.K) {
                    this.Y0.t(gibVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        nj9 nj9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new gkb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        nlb nlbVar = this.d1;
        if (nlbVar != null) {
            nlbVar.f.v();
        }
        we9 we9Var = this.P0;
        if (we9Var != null) {
            we9Var.h();
        }
        gv8 gv8Var = this.p1;
        if (gv8Var != null) {
            cgb O1 = mj7.s1(gv8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(glc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            gv8Var.b = O1.b.m() + i + 1;
            gv8Var.c.invalidate();
        }
        blb blbVar = this.w1;
        if (blbVar != null && (nj9Var = blbVar.p0.d) != null) {
            nj9Var.postRunnable(nj9Var.x);
        }
        mlb mlbVar = this.Y0;
        if (mlbVar != null) {
            mlbVar.x(0, false);
        }
        au3 au3Var = mj7.s1(this.c).O1().w;
        if (!au3Var.c && !au3Var.d) {
            au3Var.d = true;
            wt3 wt3Var = new wt3(au3Var, (byte) 1);
            am7 a0 = am7.a0(au3Var.a);
            a0.a.b(new qg7((Object) a0, false, (Object) wt3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        blb blbVar;
        ilb ilbVar;
        jlb jlbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        blb blbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (blbVar2 = this.w1) != null) {
            blbVar2.setVisibility(8);
        }
        if (i == -1) {
            this.d1.setVisibility(8);
            if (i2 == 2) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            this.h1.setVisibility(i3);
            if (i2 == 2) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            this.k1.setVisibility(i4);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            this.f1.setVisibility(i5);
            ImageView imageView = this.j1;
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
            this.a1.setVisibility(i6);
            this.q0.setVisibility(8);
        }
        boolean z2 = true;
        if (i2 == -1) {
            z = true;
        } else {
            z = false;
        }
        this.Y0.setAllowCropping(z);
        if ((i2 == 0 || i == 0) && (blbVar = this.w1) != null) {
            blbVar.E0.setLayerType(0, null);
        }
        qh8 qh8Var = this.D1;
        if (qh8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            qh8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            ilb ilbVar2 = this.s1;
            if (ilbVar2 != null) {
                ilbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ilbVar = this.s1) != null) {
            ilbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            ilb ilbVar3 = this.s1;
            ilbVar3.y = null;
            d63 d63Var = ilbVar3.f;
            d63Var.M = null;
            d63Var.d = null;
            d63Var.K = false;
            ilbVar3.d.setVisibility(8);
            ilbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            jlb jlbVar2 = this.t1;
            if (jlbVar2 != null) {
                jlbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (jlbVar = this.t1) != null) {
            jlbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            jlb jlbVar3 = this.t1;
            jlbVar3.b = null;
            d63 d63Var2 = jlbVar3.h;
            d63Var2.M = null;
            d63Var2.d = null;
            d63Var2.K = false;
            jlbVar3.e.setVisibility(8);
            jlbVar3.setVisibility(8);
        }
    }

    public final void R(rlb rlbVar) {
        uy n;
        wlb wlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (mj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wlbVar = this.n) != null && wlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, wlbVar, layoutParams);
            windowManager.addView(wlbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = mj7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (rlbVar != null) {
            this.G = rlbVar;
            this.K = rlbVar.a;
            rectF.set(rlbVar.c);
            this.H = rlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        plb plbVar = this.r;
        plbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        plbVar.setTranslationX(0.0f);
        plbVar.setTranslationY(0.0f);
        plbVar.b(0.0f);
        plbVar.setScaleX(1.0f);
        plbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        e(1.0f, true, new gkb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(qlb qlbVar, gib gibVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (mj7.s1(i2).x2()) {
            i5.b(i2);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = gibVar;
        this.P1 = gibVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (qlbVar != null) {
            this.G = qlbVar;
            this.K = qlbVar.a;
            rectF.set(qlbVar.c);
            this.H = qlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        plb plbVar = this.r;
        plbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        plbVar.setTranslationX(0.0f);
        plbVar.setTranslationY(0.0f);
        plbVar.b(0.0f);
        plbVar.setScaleX(1.0f);
        plbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        gib gibVar2 = this.L1;
        if (gibVar2 != null) {
            this.d1.setText(gibVar2.C0);
        }
        K(new gkb(this, (byte) 2), j);
        if (this.L1.b0) {
            i3 = 2;
        }
        J(i3, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        t06 t06Var;
        mlb mlbVar = this.Y0;
        if (mlbVar != null) {
            mlbVar.x(4, true);
        }
        nlb nlbVar = this.d1;
        if (nlbVar != null && (t06Var = nlbVar.V0) != null) {
            t06Var.v();
            nlbVar.V0 = null;
        }
        st8 st8Var = new st8((e) new dlb(this, (byte) 1), 14, false);
        st8Var.setOnDismissListener(new qkb(this, (byte) 1));
        st8Var.show();
    }

    public final void U(qlb qlbVar, gib gibVar) {
        int i;
        boolean z;
        int i2;
        uy n;
        wlb wlbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (mj7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wlbVar = this.n) != null && wlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, wlbVar, layoutParams);
            windowManager.addView(wlbVar, layoutParams);
            g0();
        }
        this.L1 = gibVar;
        dkb.a(i3, gibVar);
        gib gibVar2 = this.L1;
        if (gibVar2 != null && gibVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (gibVar2 != null && gibVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = mj7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (qlbVar != null) {
            this.G = qlbVar;
            this.K = qlbVar.a;
            rectF.set(qlbVar.c);
            this.H = qlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        plb plbVar = this.r;
        plbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        plbVar.setTranslationX(0.0f);
        plbVar.setTranslationY(0.0f);
        plbVar.b(0.0f);
        plbVar.setScaleX(1.0f);
        plbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        gib gibVar3 = this.L1;
        if (gibVar3 != null) {
            this.d1.setText(gibVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new gkb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        pj9 pj9Var = this.x1;
        if (pj9Var != null) {
            pj9Var.bringToFront();
        }
        View view = this.y1;
        if (view != null) {
            view.bringToFront();
        }
        View view2 = this.z1;
        if (view2 != null) {
            view2.bringToFront();
        }
        View view3 = this.A1;
        if (view3 != null) {
            view3.bringToFront();
        }
        View view4 = this.B1;
        if (view4 != null) {
            view4.bringToFront();
        }
        tfc tfcVar = this.q1;
        if (tfcVar != null) {
            tfcVar.bringToFront();
        }
        qh8 qh8Var = this.D1;
        if (qh8Var != null) {
            qh8Var.bringToFront();
        }
        ih8 ih8Var = this.F1;
        if (ih8Var != null) {
            ih8Var.bringToFront();
        }
        kh8 kh8Var = this.G1;
        if (kh8Var != null) {
            kh8Var.bringToFront();
        }
        gv8 gv8Var = this.p1;
        if (gv8Var != null) {
            gv8Var.bringToFront();
        }
        kd1 kd1Var = this.r1;
        if (kd1Var != null) {
            kd1Var.bringToFront();
        }
    }

    public final void W(gib gibVar, boolean z) {
        File file;
        View view;
        float f;
        gib gibVar2;
        boolean z2;
        int i;
        if (gibVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = gibVar.O0;
            } else {
                file = gibVar.N0;
            }
            if (file != null) {
                file.delete();
            }
            if (this.B0.i()) {
                view = this.B0;
            } else {
                view = this.Y0;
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
            bm.n0 = true;
            view.draw(canvas);
            bm.n0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            voc textureView = this.Y0.getTextureView();
            if (gibVar.K && !gibVar.u && textureView != null) {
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
            File file2 = gibVar.Q0;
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
                    cg4.g(e, true);
                }
            }
            File file3 = gibVar.P0;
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
                    cg4.g(e2, true);
                }
            }
            blb blbVar = this.w1;
            if (blbVar != null && blbVar.s0 != null) {
                canvas.save();
                canvas.scale(f, f);
                blb blbVar2 = this.w1;
                blbVar2.j0 = true;
                n58 n58Var = blbVar2.s0;
                n58Var.a = true;
                n58Var.draw(canvas);
                blb blbVar3 = this.w1;
                blbVar3.s0.a = false;
                blbVar3.j0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = gib.w(this.c, "jpg");
            if (z) {
                gibVar2 = gibVar;
                z2 = z;
                Utilities.g.b(new jh7(this, createBitmap, z2, w, gibVar2, (byte) 22));
            } else {
                gibVar2 = gibVar;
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
                    cg4.g(e3, true);
                }
            }
            if (!z2) {
                gibVar2.N0 = w;
            }
            gibVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        uy n;
        int size;
        char c;
        View[] viewPages;
        pic[] picVarArr;
        bkb bkbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (bkbVar != null) {
            bkbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.APP_ERROR;
        if (z) {
            ft3 ft3Var = this.f1;
            ft3Var.getClass();
            ft3Var.c(ii6.N0("VideoConvertFail"));
            gy0Var.a();
            ev8 ev8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            bm.D3(i, ev8Var, null);
            return;
        }
        nlb nlbVar = this.d1;
        if (nlbVar != null && nlbVar.o()) {
            gy0Var.a();
            jo joVar = nlbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.D3(i2, joVar, null);
            nlbVar.e();
            return;
        }
        gib gibVar = this.L1;
        int i3 = this.c;
        if ((gibVar == null || (!gibVar.g && gibVar.J0 == 0)) && (n = mj7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = mj7.s1(i3).m5();
        s83 s83Var = this.a;
        char c2 = 1;
        if (nlbVar != null && !this.L1.D0) {
            CharSequence text = nlbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((ywb[]) spannable.getSpans(0, text.length(), ywb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, s83Var).Q(2131624344, 36, bm.Q2(ii6.M0(2131744138, null), eyb.Rc, 0, new rkb(this, (byte) 1), s83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    bm.D3(i4, nlbVar, null);
                    return;
                }
            }
        }
        gib gibVar2 = this.L1;
        if (!gibVar2.g && gibVar2.J0 == 0) {
            if (this.O != 0) {
                gibVar2.v0 = mj7.s1(i3).j1(this.O);
            }
            mlb mlbVar = this.Y0;
            mlbVar.x(3, true);
            bkb bkbVar2 = new bkb(this.b, this.L1.I0, s83Var);
            bkbVar2.M0(this.L1.E0);
            bkbVar2.L0(this.L1.v0);
            bkbVar2.v1 = this.N;
            bkbVar2.K1 = new hkb(this, (byte) 15);
            bkbVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            bkbVar2.I0(size);
            bkbVar2.G0(false);
            CharSequence text2 = nlbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (pic picVar : (pic[]) ((Spanned) text2).getSpans(0, text2.length(), pic.class)) {
                    if (picVar != null) {
                        try {
                            TLRPC.User X1 = mj7.s1(i3).X1(Long.valueOf(Long.parseLong(picVar.getURL())));
                            if (X1 != null && !tlc.D(X1) && tlc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(tlc.p(X1));
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (text2 != null) {
                int i5 = 0;
                int i6 = -1;
                while (i5 < text2.length()) {
                    char charAt = text2.charAt(i5);
                    char c3 = c2;
                    if (charAt == '@') {
                        i6 = i5 + 1;
                    } else if (charAt == ' ') {
                        if (i6 != -1) {
                            String charSequence = text2.subSequence(i6, i5).toString();
                            TLObject c22 = mj7.s1(i3).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !tlc.D(user) && user.id != 777000 && !tlc.B(user) && !arrayList2.contains(charSequence)) {
                                    arrayList2.add(charSequence);
                                }
                            }
                        }
                        i6 = -1;
                    }
                    i5++;
                    c2 = c3;
                }
                c = c2;
                if (i6 != -1) {
                    String charSequence2 = text2.subSequence(i6, text2.length()).toString();
                    TLObject c23 = mj7.s1(i3).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !tlc.D(user2) && user2.id != 777000 && !tlc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            bkbVar2.I1 = arrayList2;
            bkbVar2.M1 = new hkb(this, (byte) 16);
            bkbVar2.N1 = new hkb(this, (byte) 17);
            bkbVar2.J1 = new mkb(this, (byte) 11);
            this.r0 = bkbVar2;
            gib gibVar3 = this.L1;
            if (gibVar3.K) {
                if (mlbVar != null && !gibVar3.f0 && this.g0 != 2) {
                    gibVar3.e0 = mlbVar.getCurrentPosition();
                    zmc hkbVar = new hkb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = mlbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    mlbVar.g(hkbVar, viewArr);
                }
                bkb bkbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                gkb gkbVar = new gkb(this, (byte) 27);
                if (bitmap != null) {
                    bkbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                bkbVar3.R1 = bitmapDrawable;
                bkbVar3.S1 = gkbVar;
                rs1 rs1Var = bkbVar3.h1;
                if (rs1Var != null) {
                    for (View view3 : rs1Var.getViewPages()) {
                        if (view3 instanceof vjb) {
                            vjb vjbVar = (vjb) view3;
                            vjbVar.h(false);
                            vjbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new qkb(this, (byte) 0));
            this.r0.show();
            return;
        }
        gibVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(slb slbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (slbVar != null) {
            this.G = slbVar;
            this.K = slbVar.a;
            rectF.set(slbVar.c);
            this.H = slbVar.b;
        } else {
            this.G = null;
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        boolean z = this.K;
        if (!z && z) {
            i = -14737633;
        }
        this.i0.setBackgroundColor(i);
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
        if (!this.x2 || z) {
            this.t2 = false;
            Activity activity = this.b;
            if (activity != null) {
                if (activity.checkSelfPermission("android.permission.CAMERA") != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.t2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(2131232799).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    lp2 lp2Var = new lp2(new ColorDrawable(-14540254), mutate);
                    int M = bm.M(64.0f);
                    int M2 = bm.M(64.0f);
                    lp2Var.e = M;
                    lp2Var.f = M2;
                    this.B0.setCameraThumb(lp2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = eyb.F5;
                        alertDialog$Builder.l(2131624120, 72, eyb.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = bm.V2(ii6.M0(2131746950, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = V2;
                        alertDialog$Builder.j(ii6.M0(2131746942, null), new mkb(this, (byte) 5));
                        alertDialog$Builder.g(ii6.M0(2131751731, null), null);
                        deVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, 111);
                    this.x2 = true;
                }
            }
            if (!this.t2) {
                if (CameraController.getInstance().isCameraInitied()) {
                    q();
                } else {
                    CameraController.getInstance().initCamera(new gkb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = qy4.a().c;
        skb skbVar = this.A2;
        if (!arrayList.contains(skbVar)) {
            arrayList.add(skbVar);
        }
        int i = this.c;
        sv7.f(i).a(this, sv7.D5);
        sv7.f(i).a(this, sv7.e3);
    }

    public final void b0(Runnable runnable) {
        clb clbVar = this.C0;
        if (clbVar != null && clbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new kza(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 27));
            } catch (Throwable unused) {
            }
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.k2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.k2 = null;
        }
        this.l2 = false;
        plb plbVar = this.r;
        float f = plbVar.a;
        float f2 = plbVar.b;
        plbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 8));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(f73.h);
        this.k2.addListener(new zkb(this, (byte) 0));
        this.k2.start();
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
            animate.alpha(f).setUpdateListener(new alb(this, (byte) 1)).setListener(new nx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(f73.h).start();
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
        vt3 vt3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            iy4 iy4Var = this.N0;
            if (iy4Var == null) {
                if (z) {
                    s(false);
                }
                iy4Var = this.N0;
                if (iy4Var == null) {
                    return;
                }
            }
            if (iy4Var.V) {
                this.r2 = new ikb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            nza nzaVar = this.p2;
            if (nzaVar != null) {
                nzaVar.d();
                this.p2 = null;
            }
            iy4 iy4Var2 = this.N0;
            if (iy4Var2 == null) {
                if (z) {
                    s(false);
                }
                iy4Var2 = this.N0;
                if (iy4Var2 == null) {
                    return;
                }
            }
            iy4Var2.L = false;
            if (z && (vt3Var = this.O0) != null) {
                vt3Var.a(false);
            }
            int i2 = 4;
            plb plbVar = this.r;
            if (plbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                plbVar.setImportantForAccessibility(i);
            }
            iy4 iy4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            iy4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            wlb wlbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (wlbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            }
            wlbVar.getHeight();
            iy4 iy4Var4 = this.N0;
            iy4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                nza nzaVar2 = new nza(iy4Var4, nza.p, height);
                this.p2 = nzaVar2;
                nzaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new nkb(this, (byte) 0));
                this.o2.addListener(new zkb(this, (byte) 1));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(f73.h);
                this.o2.start();
                if (!this.T1) {
                    this.m2 = null;
                }
            }
            if (!z && this.g0 == 0 && !this.t2) {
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
            cg4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xlb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        plb plbVar = this.r;
        if (z) {
            this.Q.d();
            sv7.e().k(sv7.l1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new nkb(this, (byte) 5));
            this.F.addListener(new mo4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(f73.h);
            } else if (f <= 0.0f && plbVar.a >= bm.M(20.0f)) {
                if (f < 0.0f && this.P) {
                    this.F.setDuration(200L);
                    this.F.setInterpolator(f73.h);
                    this.P = false;
                } else {
                    this.F.setDuration(400L);
                    this.F.setInterpolator(f73.h);
                }
            } else {
                this.F.setDuration(300L);
                this.F.setInterpolator(new vb4((byte) 1));
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        plbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        x3c x3cVar = this.F0;
        x3cVar.clearAnimation();
        clb clbVar = this.C0;
        if ((clbVar != null && clbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(x3cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    x3cVar.setContentDescription(ii6.M0(2131754911, null));
                    i = 2131231759;
                }
            } else {
                str.equals("off");
            }
            x3cVar.setContentDescription(ii6.M0(2131754910, null));
            i = 2131231760;
        } else {
            if (str.equals("on")) {
                x3cVar.setContentDescription(ii6.M0(2131754909, null));
                i = 2131231761;
            }
            x3cVar.setContentDescription(ii6.M0(2131754910, null));
            i = 2131231760;
        }
        if (x3cVar.n != i) {
            x3cVar.n = i;
            ValueAnimator valueAnimator = x3cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                x3cVar.r = null;
            }
            x3cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(x3cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        qn2 qn2Var;
        if (z) {
            vm5 vm5Var = this.m1;
            if (vm5Var != null) {
                vm5Var.f(true);
            }
            vm5 vm5Var2 = this.n1;
            if (vm5Var2 != null) {
                vm5Var2.f(true);
            }
            vm5 vm5Var3 = this.l1;
            if (vm5Var3 != null) {
                vm5Var3.f(true);
            }
            vm5 vm5Var4 = this.X0;
            if (vm5Var4 != null) {
                vm5Var4.f(true);
            }
        }
        if (this.b2 == z && this.c2 == H()) {
            return;
        }
        AnimatorSet animatorSet = this.a2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.a2 = null;
        }
        this.b2 = z;
        this.c2 = H();
        if (z && (qn2Var = this.J0) != null && qn2Var.e) {
            qn2Var.a(false, z2);
        }
        m0(z2);
        ukb ukbVar = this.R0;
        rm5 rm5Var = this.V0;
        rm5 rm5Var2 = this.U0;
        float f3 = 0.6f;
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.a2 = animatorSet2;
            Property property = View.ALPHA;
            if (z && this.g0 == 0 && !H()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rm5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rm5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(rm5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(rm5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ukbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = bm.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(ukbVar, property2, f5));
            this.a2.setDuration(260L);
            this.a2.setInterpolator(f73.h);
            this.a2.start();
            return;
        }
        if (z && this.g0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        rm5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = bm.M(16.0f);
        }
        rm5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        rm5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(16.0f);
        }
        rm5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        ukbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = bm.M(16.0f);
        }
        ukbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        eb9 eb9Var = this.g1;
        if (eb9Var == null) {
            eb9 eb9Var2 = new eb9(2131624090, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = eb9Var2;
            eb9Var2.G *= 1.5f;
            eb9Var = eb9Var2;
        }
        this.h1.setAnimation(eb9Var);
        eb9 eb9Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            eb9Var3.J(i, false, false);
        } else if (z) {
            if (eb9Var3.b0 > 20) {
                eb9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
        } else {
            int i2 = eb9Var3.b0;
            if (i2 != 0 && i2 < 43) {
                eb9Var3.L(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        gib gibVar;
        Runnable runnable2;
        mlb mlbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        sh8 sh8Var = this.C1;
        if (sh8Var != null && (gibVar = this.L1) != null) {
            gibVar.j |= sh8Var.a();
            gib gibVar2 = this.L1;
            sh8 sh8Var2 = this.C1;
            File file = gibVar2.Z0;
            if (file != null) {
                file.delete();
                gibVar2.Z0 = null;
            }
            wu6 savedFilterState = sh8Var2.getSavedFilterState();
            gibVar2.a1 = savedFilterState;
            if (!gibVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = sh8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = gibVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, gibVar2.k0 / 2.0f, gibVar2.l0 / 2.0f);
                        matrix.postRotate(-gibVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        gibVar2.n0.preScale(gibVar2.k0 / createBitmap.getWidth(), gibVar2.l0 / createBitmap.getHeight());
                        gibVar2.k0 = createBitmap.getWidth();
                        gibVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = gibVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            gibVar2.Z0.delete();
                        }
                        String k = gib.k(gibVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = gibVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        gibVar2.Z0 = gib.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(gibVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                cg4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new oi7(gibVar2, createBitmap, z, runnable2, (byte) 17));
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
                gib gibVar3 = this.L1;
                if (!gibVar3.K && (mlbVar = this.Y0) != null) {
                    mlbVar.set(gibVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new up(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 != null && this.E1 != null) {
            klb klbVar = this.i0;
            if (klbVar.getMeasuredWidth() > 0 && klbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, klbVar.getMeasuredWidth() / 2.0f, klbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(klbVar.getMeasuredWidth() / klbVar.getMeasuredHeight(), klbVar.getMeasuredHeight() / klbVar.getMeasuredWidth(), klbVar.getMeasuredWidth() / 2.0f, klbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / klbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / klbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(klbVar.getMeasuredWidth() / this.L1.i0, klbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        cb6 cb6Var = new cb6(uyVar.b(), this.c, null, this.b, new dlb(this, (byte) 0));
        cb6Var.O1 = A();
        cb6Var.setOnDismissListener(new tx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        cb6Var.show();
    }

    public final void i() {
        le8 le8Var;
        if (this.K) {
            klb klbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(klbVar.getLeft(), klbVar.getTop(), klbVar.getMeasuredWidth(), klbVar.getMeasuredHeight());
            plb plbVar = this.r;
            rectF.offset(plbVar.getX(), plbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Y1(f, rectF2, rectF, rectF3);
            klbVar.setAlpha(this.J);
            klbVar.setTranslationX((rectF3.left - klbVar.getLeft()) - plbVar.getX());
            klbVar.setTranslationY((rectF3.top - klbVar.getTop()) - plbVar.getY());
            slb slbVar = this.G;
            if (slbVar != null && (le8Var = slbVar.f) != null) {
                le8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            klbVar.setScaleX(rectF3.width() / klbVar.getMeasuredWidth());
            klbVar.setScaleY(rectF3.height() / klbVar.getMeasuredHeight());
            this.j0.setAlpha(this.J);
            this.l0.setAlpha(this.J);
            this.m0.setAlpha(this.J);
            if (this.g0 == 2) {
                this.v1.setAlpha(this.J);
            }
        }
    }

    public final void i0(boolean z, boolean z2) {
        if (this.e2 != z) {
            this.e2 = z;
            float f = 0.0f;
            drc drcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = drcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(f73.h).withEndAction(new ikb(this, z, (byte) 2)).start();
                return;
            }
            drcVar.clearAnimation();
            if (z) {
                f = 1.0f;
            }
            this.K0.setAlpha(f);
            if (!z) {
                this.K0.b(false, false);
            }
        }
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xlb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        sed sedVar = this.W0;
        if (sedVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            gkb gkbVar = new gkb(this, (byte) 29);
            this.f2 = gkbVar;
            bm.g3(gkbVar, 2000L);
        } else if (sedVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            sedVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                sedVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(sedVar, property, f));
            this.g2.addListener(new iaa((byte) 5, this, z));
            this.g2.start();
            if (z) {
                rkb rkbVar = new rkb(this, (byte) 0);
                this.f2 = rkbVar;
                bm.g3(rkbVar, 2000L);
            }
        }
    }

    public final void k() {
        gib gibVar;
        boolean z;
        if (this.w1 != null && (gibVar = this.L1) != null && gibVar.u) {
            File file = gibVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                gibVar = this.L1;
                gibVar.W0 = null;
            }
            gibVar.W0 = gib.w(this.c, "webp");
            blb blbVar = this.w1;
            gib gibVar2 = this.L1;
            ArrayList arrayList = gibVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = blbVar.k0(arrayList, false, false, true, z, gibVar2);
            try {
                try {
                    k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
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
                cg4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
                this.L1.W0 = null;
                if (k0 == null || k0.isRecycled()) {
                    return;
                }
            }
            k0.recycle();
        }
    }

    public final void k0() {
        bkb bkbVar = this.r0;
        if (bkbVar != null) {
            bkbVar.dismiss();
            this.r0 = null;
        }
        bkb bkbVar2 = new bkb(this.b, 86400, this.a);
        bkbVar2.K0();
        bkbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = mj7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        bkbVar2.L0(inputPeer);
        bkbVar2.v1 = this.N;
        bkbVar2.K1 = new hkb(this, (byte) 19);
        bkbVar2.z0(false);
        bkbVar2.I0(1);
        bkbVar2.G0(false);
        bkbVar2.M1 = new hkb(this, (byte) 20);
        bkbVar2.J1 = new mkb(this, (byte) 12);
        this.r0 = bkbVar2;
        bkbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xlb.l0(int, boolean, boolean):void");
    }

    public final void m() {
        boolean z;
        if (this.L == 0.0f && this.J >= 1.0f && !this.D2) {
            z = false;
        } else {
            z = true;
        }
        if (z == this.C2) {
            return;
        }
        u86 u86Var = this.E;
        if (u86Var != null) {
            u86Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        float f;
        boolean z7;
        clb clbVar;
        byte b = this.g0;
        qn2 qn2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !qn2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        llb llbVar = this.B0;
        boolean i = llbVar.i();
        rn2 rn2Var = this.H0;
        rn2Var.setSelected(i);
        if (qn2Var != null && qn2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.o0, z3, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && this.Z1 != null && !qn2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.F0, z4, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (clbVar = this.C0) != null && clbVar.a && !qn2Var.e && !llbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.G0, z5, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && !qn2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(rn2Var, z6, z);
        c0(this.I0, qn2Var.e, z);
        if (llbVar.i()) {
            f = llbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = qn2Var.e;
        vm5 vm5Var = this.o1;
        if (z9) {
            vm5Var.w();
        } else {
            vm5Var.f(true);
        }
        f(this.b2, z);
        if (this.P1 == -1 && this.g0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        bm.S3(this.T0, z7, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z8 = true;
        }
        bm.S3(this.S0, z8, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = mj7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = mj7.e1().getFloat("frontflash_warmth", 0.9f);
            po4 po4Var = this.s;
            po4Var.o = f;
            po4Var.n = po4.f(f);
            po4Var.g();
            po4Var.p = mj7.e1().getFloat("frontflash_intensity", 1.0f);
            po4Var.i();
        }
    }

    public final void n0() {
        x3c x3cVar = this.I0;
        x3cVar.setTranslationX(-0.0f);
        float alpha = (x3cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        y3c y3cVar = this.G0;
        y3cVar.setTranslationX(-alpha);
        float alpha2 = (y3cVar.getAlpha() * bm.M(46.0f)) + alpha;
        rn2 rn2Var = this.H0;
        rn2Var.setTranslationX(-alpha2);
        float alpha3 = (rn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        x3c x3cVar2 = this.F0;
        x3cVar2.setTranslationX(-alpha3);
        float alpha4 = x3cVar2.getAlpha();
        no4 no4Var = this.o0;
        no4Var.setTranslationX(0.0f);
        float alpha5 = no4Var.getAlpha();
        float M = (alpha4 * bm.M(46.0f)) + alpha3 + bm.M(8.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((alpha5 * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) M, 0);
        exVar.invalidate();
    }

    public final void o() {
        clb clbVar = this.C0;
        boolean z = false;
        if (clbVar != null && clbVar.getTextureView() != null) {
            Bitmap bitmap = this.C0.getTextureView().getBitmap();
            if (bitmap == null) {
                this.d2 = false;
                return;
            }
            int width = bitmap.getWidth() / 12;
            int height = bitmap.getHeight() / 12;
            float f = 0.0f;
            for (int i = 0; i < 10; i++) {
                int i2 = 0;
                while (i2 < 10) {
                    i2++;
                    f += bm.B(bitmap.getPixel((i + 1) * width, i2 * height));
                }
            }
            bitmap.recycle();
            if (f / 100.0f < 0.22f) {
                z = true;
            }
            this.d2 = z;
            return;
        }
        this.d2 = false;
    }

    public final void o0(boolean z) {
        int i;
        eb9 eb9Var = this.i1;
        if (eb9Var != null) {
            int[] iArr = eb9Var.e;
            gib gibVar = this.L1;
            int i2 = 0;
            if (z) {
                if (gibVar != null && gibVar.y0) {
                    i2 = iArr[0];
                }
                eb9Var.L(i2);
                eb9 eb9Var2 = this.i1;
                if (eb9Var2 != null) {
                    eb9Var2.start();
                    return;
                }
                return;
            }
            if (gibVar != null && gibVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            eb9Var.J(i, false, true);
            this.i1.L(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            bkb bkbVar = this.r0;
            if (bkbVar != null) {
                bkbVar.dismiss();
                this.r0 = null;
            }
            gib gibVar = this.L1;
            long j = 0;
            if (gibVar != null && !gibVar.h) {
                if ((this.w && gibVar.g) || gibVar.b != 0) {
                    gibVar.j = false;
                }
                gibVar.i(false);
            }
            this.L1 = null;
            wmc wmcVar = this.S;
            mlb mlbVar = this.Y0;
            if (wmcVar != null && mlbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                vpc vpcVar = mlbVar.E;
                if (vpcVar != null) {
                    vpcVar.f0();
                    mlbVar.E.l0();
                    mlbVar.E = null;
                }
                vpc vpcVar2 = mlbVar.y;
                if (vpcVar2 != null) {
                    j = vpcVar2.S();
                    mlbVar.y.f0();
                    mlbVar.y.l0();
                    mlbVar.y = null;
                }
                vpc vpcVar3 = mlbVar.e;
                if (vpcVar3 != null) {
                    j = vpcVar3.S();
                    mlbVar.e.f0();
                    mlbVar.e.l0();
                    mlbVar.e = null;
                }
                wmcVar.a(Long.valueOf(j), new ikb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (mlbVar != null && !z) {
                mlbVar.set(null);
            }
            e(0.0f, z, new gkb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            qy4.a().c(this.A2);
            int i = this.c;
            sv7.f(i).n(this, sv7.D5);
            sv7.f(i).n(this, sv7.e3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        gkb gkbVar = new gkb(this, (byte) 3);
        blb blbVar = this.w1;
        gib gibVar = this.L1;
        if (blbVar != null && gibVar != null) {
            gibVar.f();
            boolean l0 = blbVar.l0();
            boolean z = blbVar.p0.getPainting().E;
            Utilities.g.b(new bfa(this, blbVar, gibVar.i0, gibVar.j0, gibVar, z, l0, gkbVar, (byte) 1));
            return;
        }
        gkbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new clb(this, activity, mj7.e1().getBoolean("stories_camera", false));
            we9 we9Var = this.P0;
            float f = 0.0f;
            if (we9Var != null) {
                we9Var.h0 = 0.0f;
                we9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new mkb(this, (byte) 0));
            y3c y3cVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(y3cVar, z, true);
            rn2 rn2Var = this.H0;
            if (!this.C0.a) {
                f = bm.M(46.0f);
            }
            rn2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (mj7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                mj7.e1().edit().putInt("storyhint2", mj7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!bv3.g0(this.C0.getContext()) || !mj7.e1().getBoolean("dualcam", bv3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && mj7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            ud1 ud1Var = this.D0;
            if (ud1Var == null) {
                ud1Var = new ud1(activity, new hkb(this, (byte) 4));
                this.D0 = ud1Var;
            }
            ud1Var.a(this.C0);
            b3a b3aVar = this.E0;
            if (b3aVar != null) {
                llb llbVar = this.B0;
                Object blurRenderNode = llbVar.getBlurRenderNode();
                b3aVar.G = llbVar;
                b3aVar.H = blurRenderNode;
                b3aVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        clb clbVar;
        if ((this.Q1 || this.R1) && (clbVar = this.C0) != null && clbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        gib gibVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (gibVar = this.L1) != null) {
            boolean z = gibVar.K;
            mlb mlbVar = this.Y0;
            wu6 wu6Var = null;
            if (!z) {
                if (gibVar.Z0 == null) {
                    q = mlbVar.getPhotoBitmap();
                } else {
                    mkb mkbVar = new mkb(this, (byte) 4);
                    Point point = bm.q;
                    q = gib.q(mkbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                voc textureView = mlbVar.getTextureView();
                int orientation = mlbVar.getOrientation();
                gib gibVar2 = this.L1;
                if (gibVar2 != null) {
                    wu6Var = gibVar2.a1;
                }
                sh8 sh8Var = new sh8(this.b, textureView, bitmap, null, orientation, wu6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = sh8Var;
                this.r.addView(sh8Var);
                qh8 qh8Var = this.D1;
                if (qh8Var != null) {
                    qh8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                mlbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                ih8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                klb klbVar = this.i0;
                if (blurControl != null) {
                    klbVar.addView(blurControl);
                }
                kh8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    klbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new okb(this, (byte) 0));
                this.C1.getCancelTextView().setOnClickListener(new okb(this, (byte) 1));
                this.C1.getToolsView().setVisibility(8);
                this.C1.getToolsView().setAlpha(0.0f);
                this.C1.getToolsView().setTranslationY(bm.M(186.0f));
                this.C1.j0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        iy4 iy4Var = this.N0;
        llb llbVar = this.B0;
        if (iy4Var != null) {
            if (llbVar != null && llbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            iy4 iy4Var2 = this.N0;
            if (z3 != iy4Var2.Q) {
                iy4Var = iy4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (iy4Var != null) {
            v();
        }
        ju6 ju6Var = this.n2;
        boolean z4 = !z;
        if (llbVar != null && llbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        iy4 iy4Var3 = new iy4(this, this.c, this.b, this.a, ju6Var, z, z4, z2);
        this.N0 = iy4Var3;
        iy4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(llbVar.i());
        this.N0.setMaxCount(Math.min(10, mn2.b() - llbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new gkb(this, (byte) 16));
        this.N0.setOnSelectListener(new zq2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new eo6(this, (byte) 2));
        nb6 nb6Var = this.m2;
        if (nb6Var != null) {
            js0 js0Var = this.N0.e;
            js0Var.B = nb6Var;
            js0Var.k0();
        }
        this.n.addView(this.N0, j3f.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xlb.t():void");
    }

    public final void u(boolean z) {
        ud1 ud1Var = this.D0;
        if (ud1Var != null) {
            ud1Var.f = null;
            Utilities.e.a((q79) ud1Var.h);
            this.D0 = null;
            llb llbVar = this.B0;
            if (llbVar != null) {
                llbVar.c.b(null);
            }
        }
        b3a b3aVar = this.E0;
        if (b3aVar != null) {
            b3aVar.G = null;
            b3aVar.H = null;
            b3aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new gkb(this, (byte) 9));
                return;
            }
            b0(new gkb(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.E2(this.C0);
            llb llbVar2 = this.B0;
            if (llbVar2 != null) {
                llbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        iy4 iy4Var = this.N0;
        if (iy4Var == null) {
            return;
        }
        this.n.removeView(iy4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        nza nzaVar = this.p2;
        if (nzaVar != null) {
            nzaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        sh8 sh8Var = this.C1;
        if (sh8Var == null) {
            return;
        }
        sh8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        klb klbVar = this.i0;
        if (textureView != null) {
            klbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        ih8 ih8Var = this.F1;
        if (ih8Var != null) {
            klbVar.removeView(ih8Var);
            this.F1 = null;
        }
        kh8 kh8Var = this.G1;
        if (kh8Var != null) {
            klbVar.removeView(kh8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        blb blbVar = this.w1;
        if (blbVar != null) {
            blbVar.s0.removeAllViews();
            blb blbVar2 = this.w1;
            td1 td1Var = blbVar2.L1;
            if (td1Var != null) {
                td1Var.b.f();
                ud1 ud1Var = td1Var.c;
                if (ud1Var != null) {
                    ud1Var.e();
                    td1Var.c = null;
                }
            }
            blbVar2.p0.h();
            blbVar2.s0.setVisibility(8);
            blbVar2.r0.setVisibility(8);
            blbVar2.f0.postRunnable(new ln6((byte) 12));
            h58 h58Var = blbVar2.P1;
            if (h58Var != null) {
                h58Var.dismiss();
            }
            fp2 fp2Var = blbVar2.u1;
            if (fp2Var != null) {
                fp2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            pj9 pj9Var = this.x1;
            klb klbVar = this.i0;
            if (pj9Var != null) {
                klbVar.removeView(pj9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                klbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                klbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                klbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                klbVar.removeView(view4);
                this.B1 = null;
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
        return this.b.getResources().getDrawable(2131231498);
    }
}
