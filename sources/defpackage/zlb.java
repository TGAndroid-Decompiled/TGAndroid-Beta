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
public final class zlb implements qv7 {
    public static zlb H2;
    public mn2 A0;
    public View A1;
    public final ukb A2;
    public final nlb B0;
    public View B1;
    public boolean B2;
    public elb C0;
    public uh8 C1;
    public boolean C2;
    public ud1 D0;
    public final sh8 D1;
    public boolean D2;
    public final w86 E;
    public final d3a E0;
    public TextureView E1;
    public jlb E2;
    public ValueAnimator F;
    public final z3c F0;
    public kh8 F1;
    public float F2;
    public ulb G;
    public final a4c G0;
    public mh8 G1;
    public ValueAnimator G2;
    public float H;
    public final rn2 H0;
    public File H1;
    public final RectF I;
    public final z3c I0;
    public ArrayList I1;
    public float J;
    public final qn2 J0;
    public ArrayList J1;
    public boolean K;
    public final frc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public iib L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public ky4 N0;
    public long N1;
    public long O;
    public vt3 O0;
    public boolean O1;
    public boolean P;
    public final ye9 P0;
    public int P1;
    public final qo Q;
    public final o61 Q0;
    public boolean Q1;
    public Runnable R;
    public final wkb R0;
    public boolean R1;
    public zmc S;
    public final no4 S0;
    public boolean S1;
    public int T;
    public final no4 T0;
    public boolean T1;
    public int U;
    public final tm5 U0;
    public float U1;
    public int V;
    public final tm5 V0;
    public int V1;
    public boolean W;
    public final ued W0;
    public boolean W1;
    public boolean X;
    public final xm5 X0;
    public boolean X1;
    public boolean Y;
    public final olb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final s83 a;
    public int a0;
    public final w2c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final wqc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final hv8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final plb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final vkb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final ft3 f1;
    public Runnable f2;
    public byte g0;
    public gb9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final jb9 h1;
    public veb h2;
    public final mlb i0;
    public gb9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final n91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final xm5 l1;
    public boolean l2;
    public final nib m0;
    public final xm5 m1;
    public pb6 m2;
    public final ylb n;
    public final FrameLayout n0;
    public final xm5 n1;
    public lu6 n2;
    public final no4 o0;
    public final xm5 o1;
    public ValueAnimator o2;
    public final jba p0;
    public final iv8 p1;
    public pza p2;
    public final yva q0;
    public final vfc q1;
    public Boolean q2;
    public final rlb r;
    public dkb r0;
    public kd1 r1;
    public kkb r2;
    public final po4 s;
    public final cn0 s0;
    public klb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public llb t1;
    public boolean t2;
    public final sz8 u0;
    public final w2c u1;
    public int u2;
    public boolean v0;
    public final o61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public dlb w1;
    public vlb w2;
    public long x;
    public String x0;
    public rj9 x1;
    public boolean x2;
    public qlb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public ikb y2;
    public bkb z0;
    public View z1;
    public f33 z2;

    public zlb(Activity activity, int i) {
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
        this.z0 = new bkb();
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
        zkb zkbVar = new zkb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new ry4() {
            @Override
            public final void a(oy4 oy4Var, int[] iArr) {
                ye9 ye9Var = zlb.this.P0;
                if (ye9Var != null) {
                    ye9Var.h();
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
        ylb ylbVar = new ylb(this, activity);
        this.n = ylbVar;
        okb okbVar = new okb(this, (byte) 7);
        WeakHashMap weakHashMap = vrc.a;
        nrc.i(ylbVar, okbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        po4 po4Var = new po4(activity, windowManager, this.n, layoutParams);
        this.s = po4Var;
        po4Var.a(new hlb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        ylb ylbVar2 = this.n;
        rlb rlbVar = new rlb(this, activity);
        this.r = rlbVar;
        ylbVar2.addView(rlbVar);
        rlb rlbVar2 = this.r;
        mlb mlbVar = new mlb(this, activity);
        this.i0 = mlbVar;
        rlbVar2.addView(mlbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new cn0(this.i0);
        this.t0 = new Object();
        rlb rlbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        rlbVar3.addView(frameLayout);
        rlb rlbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        rlbVar4.addView(frameLayout2);
        rlb rlbVar5 = this.r;
        nib nibVar = new nib((byte) 1, activity, this);
        this.m0 = nibVar;
        rlbVar5.addView(nibVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        rlb rlbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        rlbVar6.addView(frameLayout3);
        e41.a(this.n, new zz((byte) 16));
        nlb nlbVar = new nlb(this, activity, this.s0, this.r, s83Var);
        this.B0 = nlbVar;
        ylb ylbVar3 = this.n;
        Objects.requireNonNull(ylbVar3);
        nlbVar.setCancelGestures(new g8b(ylbVar3, (byte) 21));
        this.B0.setResetState(new ikb(this, (byte) 21));
        this.i0.addView(this.B0, l3f.e(-1, -1, 119));
        this.B0.setOnClickListener(new qkb(this, (byte) 13));
        mlb mlbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        mlbVar2.setBackgroundColor(i2);
        mlb mlbVar3 = this.i0;
        sj sjVar = lsc.a;
        mlbVar3.setOutlineProvider(new jsc(0, bm.M(12.0f)));
        this.i0.setClipToOutline(true);
        ikb ikbVar = new ikb(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        f73 f73Var = f73.h;
        view.s = new gn((View) view, 0L, 350L, f73Var);
        view.J = new j28(view, (byte) 21);
        view.y = ikbVar;
        this.D1 = view;
        olb olbVar = new olb(this, activity, this.s0, this.t0);
        this.Y0 = olbVar;
        olbVar.setCollageView(this.B0);
        olb olbVar2 = this.Y0;
        olbVar2.w = new ikb(this, (byte) 23);
        olbVar2.setOnTapListener(new ikb(this, (byte) 24));
        this.Y0.setVisibility(8);
        olb olbVar3 = this.Y0;
        olbVar3.O = new ikb(this, (byte) 25);
        this.i0.addView(olbVar3, l3f.e(-1, -1, 119));
        this.i0.addView(this.D1, l3f.e(-1, -1, 119));
        ylb ylbVar4 = this.n;
        plb plbVar = new plb(this, activity, ylbVar4, ylbVar4, this.r, s83Var, this.s0);
        this.d1 = plbVar;
        plbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new mja((byte) 21));
        e41.a(this.m0, new dz(this, (byte) 23));
        this.d1.setOnHeightUpdate(new jkb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new jkb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new jkb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new jkb(this, (byte) 7));
        sz8 sz8Var = new sz8((byte) 13, activity, this);
        this.u0 = sz8Var;
        this.r.addView(sz8Var);
        w2c w2cVar = new w2c(activity, this.r, this.i0, s83Var, this.s0);
        this.a1 = w2cVar;
        w2cVar.setOnTimelineClick(new ikb(this, (byte) 17));
        this.a1.setOnHeightChange(new ikb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, l3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        wqc wqcVar = new wqc(activity);
        this.b1 = wqcVar;
        wqcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, l3f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, l3f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, l3f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        w2c w2cVar2 = new w2c(activity, this.r, this.i0, s83Var, this.s0);
        this.u1 = w2cVar2;
        w2cVar2.Y0 = true;
        w2cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, l3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        vkb vkbVar = new vkb(this, activity, s83Var, this.s0);
        this.e1 = vkbVar;
        vkbVar.setVisibility(8);
        this.m0.addView(this.e1, l3f.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(ki6.M0(2131754874, null));
        no4 no4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        no4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232287);
        no4 no4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        no4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(gyb.c0(553648127, 1, -1));
        this.o0.setOnClickListener(new qkb(this, (byte) 2));
        this.j0.addView(this.o0, l3f.e(56, 56, 51));
        this.s.a(this.o0);
        jba jbaVar = new jba(activity, i);
        this.p0 = jbaVar;
        jbaVar.a(false, false);
        this.p0.setOnClickListener(new ny8(this, activity, (byte) 29));
        this.j0.addView(this.p0, l3f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        yva yvaVar = new yva(activity);
        this.q0 = yvaVar;
        yvaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(ki6.M0(2131745995, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, l3f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, l3f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        jkb jkbVar = new jkb(this, (byte) 8);
        ylb ylbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = jkbVar;
        imageView2.a = i;
        imageView2.b = ylbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(gyb.c0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new vh3(imageView2, (byte) 5));
        imageView2.f = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        xm5 xm5Var = new xm5(activity, 1);
        xm5Var.o(1.0f, -71.0f);
        xm5Var.d = 2000L;
        xm5Var.V = false;
        xm5Var.I.r(true, false);
        this.l1 = xm5Var;
        xm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, l3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        jb9 jb9Var = this.h1;
        iib iibVar = this.L1;
        if (iibVar != null && iibVar.Y) {
            i3 = 2131231767;
        } else {
            i3 = 2131231758;
        }
        jb9Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(gyb.c0(553648127, 1, -1));
        this.h1.setOnClickListener(new qkb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        n91 n91Var = new n91(activity);
        this.k1 = n91Var;
        n91Var.setBackground(gyb.c0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new qkb(this, (byte) 4));
        this.k0.addView(this.k1, l3f.r(46, 56, 53));
        this.k0.addView(this.h1, l3f.r(46, 56, 53));
        this.k0.addView(this.f1, l3f.e(46, 56, 53));
        z3c z3cVar = new z3c(activity);
        this.F0 = z3cVar;
        z3cVar.setBackground(gyb.c0(553648127, 1, -1));
        this.F0.setOnClickListener(new qkb(this, (byte) 5));
        this.F0.setOnLongClickListener(new yt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, l3f.e(56, 56, 53));
        a4c a4cVar = new a4c(activity);
        this.G0 = a4cVar;
        a4cVar.setContentDescription(ki6.M0(2131754882, null));
        this.G0.setOnClickListener(new qkb(this, (byte) 6));
        boolean g0 = bv3.g0(activity);
        a4c a4cVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        a4cVar2.setVisibility(i4);
        a4c a4cVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        a4cVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, l3f.e(56, 56, 53));
        ?? z3cVar2 = new z3c(activity);
        this.H0 = z3cVar2;
        z3cVar2.setContentDescription(ki6.M0(2131754891, null));
        this.H0.setBackground(gyb.c0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (mn2) mn2.a().get(6);
        }
        this.H0.setOnClickListener(new qkb(this, (byte) 7));
        this.H0.a(new nn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, l3f.e(56, 56, 53));
        z3c z3cVar3 = new z3c(activity);
        this.I0 = z3cVar3;
        z3cVar3.setContentDescription(ki6.M0(2131754890, null));
        this.I0.setBackground(gyb.c0(553648127, 1, -1));
        this.I0.a(new nn2(new mn2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new qkb(this, (byte) 8));
        this.s.a(this.I0);
        this.j0.addView(this.I0, l3f.e(56, 56, 53));
        qn2 qn2Var = new qn2(activity, this.s);
        this.J0 = qn2Var;
        qn2Var.a.A0(6);
        this.J0.setSelected((mn2) null);
        this.J0.setOnLayoutClick(new jkb(this, (byte) 9));
        this.j0.addView(this.J0, l3f.e(-1, 56, 53));
        xm5 xm5Var2 = new xm5(activity, 1);
        xm5Var2.o(1.0f, -20.0f);
        xm5Var2.d = 5000L;
        xm5Var2.j(true);
        xm5Var2.u(ki6.M0(2131744273, null));
        xm5Var2.r0 = new jxa((byte) 6);
        this.m1 = xm5Var2;
        xm5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, l3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        xm5 xm5Var3 = new xm5(activity, 2);
        xm5Var3.o(0.0f, 28.0f);
        xm5Var3.d = 5000L;
        xm5Var3.q(true);
        this.n1 = xm5Var3;
        this.j0.addView(xm5Var3, l3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        xm5 xm5Var4 = new xm5(activity, 1);
        xm5Var4.o(1.0f, -20.0f);
        xm5Var4.d = 5000L;
        xm5Var4.u(ki6.M0(2131744261, null));
        this.o1 = xm5Var4;
        xm5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, l3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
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
        this.j0.addView(this.K0, l3f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.M();
        ye9 ye9Var = new ye9(activity);
        this.P0 = ye9Var;
        ye9Var.setDelegate(zkbVar);
        ye9 ye9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        ye9Var2.o0 = -1.0f;
        ye9Var2.p0 = z;
        ye9Var2.invalidate();
        this.l0.addView(this.P0, l3f.e(-1, 100, 87));
        this.s.a(this.P0);
        ye9 ye9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        ye9Var3.e(true, f2);
        o61 o61Var = new o61(s83Var, activity, true);
        this.Q0 = o61Var;
        o61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(ki6.M0(2131748506, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, l3f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new qkb(this, (byte) 9));
        xm5 xm5Var5 = new xm5(activity, 3);
        xm5Var5.q(true);
        xm5Var5.u(ki6.M0(2131744271, null));
        xm5Var5.h = bm.M(320.0f);
        xm5Var5.d = 5000L;
        xm5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = xm5Var5;
        this.l0.addView(xm5Var5, l3f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        ued uedVar = new ued(activity);
        this.W0 = uedVar;
        uedVar.N = false;
        uedVar.setAlpha(0.0f);
        this.l0.addView(this.W0, l3f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new okb(this, (byte) 8));
        ued uedVar2 = this.W0;
        this.U1 = 0.0f;
        uedVar2.b(false, 0.0f);
        d3a d3aVar = new d3a(activity, i, new ikb(this, (byte) 20));
        this.E0 = d3aVar;
        d3aVar.c = new jkb(this, (byte) 10);
        this.l0.addView(d3aVar, l3f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        wkb wkbVar = new wkb(this, activity);
        this.R0 = wkbVar;
        wkbVar.setOnSwitchModeListener(new jkb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new jkb(this, (byte) 12));
        this.n0.addView(this.R0, l3f.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(ki6.M0(2131754747, null));
        this.S0.setImageResource(2131232801);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(gyb.c0(553648127, 1, -1));
        this.n0.addView(this.S0, l3f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new qkb(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(ki6.M0(2131748508, null));
        this.T0.setImageResource(2131232802);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(gyb.c0(553648127, 1, -1));
        this.n0.addView(this.T0, l3f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new qkb(this, (byte) 11));
        tm5 tm5Var = new tm5(activity);
        this.U0 = tm5Var;
        this.n0.addView(tm5Var, l3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        tm5 tm5Var2 = new tm5(activity);
        this.V0 = tm5Var2;
        tm5Var2.a.t(ki6.M0(2131744260, null), false, true);
        tm5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, l3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o61 o61Var2 = new o61(s83Var, activity, true);
        o61Var2.setRoundRadius(24);
        this.v1 = o61Var2;
        o61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(ki6.M0(2131744246, null), false, true);
        this.v1.setOnClickListener(new qkb(this, (byte) 12));
        this.n0.addView(this.v1, l3f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, l3f.e(-1, -1, 119));
        frameLayout5.a(0, 2131231747, ki6.M0(2131754809, null));
        frameLayout5.a(2, 2131232294, ki6.M0(2131754751, null));
        frameLayout5.a(1, 2131232296, ki6.M0(2131754802, null));
        frameLayout5.a(3, 2131231737, ki6.M0(2131751658, null));
        frameLayout5.a(4, 2131232293, ki6.M0(2131754806, null));
        String M0 = ki6.M0(2131745274, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        gv8 gv8Var = new gv8(frameLayout5, activity, M0, true);
        frameLayout5.c = gv8Var;
        gv8Var.setContentDescription(ki6.M0(2131745274, null));
        frameLayout5.addView(frameLayout5.c, l3f.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new jkb(this, (byte) 13));
        this.n0.addView(this.c1, l3f.e(-1, 52, 23));
        vfc vfcVar = new vfc(activity);
        this.q1 = vfcVar;
        vfcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, l3f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        iv8 iv8Var = new iv8(activity, i, s83Var);
        this.p1 = iv8Var;
        this.i0.addView(iv8Var, l3f.e(-1, -1, 119));
        m0(false);
    }

    public static zlb D(Activity activity, int i) {
        zlb zlbVar = H2;
        if (zlbVar != null && (zlbVar.b != activity || zlbVar.c != i)) {
            zlbVar.p(false);
            zlbVar = null;
            H2 = null;
        }
        if (zlbVar == null) {
            zlb zlbVar2 = new zlb(activity, i);
            H2 = zlbVar2;
            return zlbVar2;
        }
        return zlbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = o40.e(context, 2131232799);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new ilb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        zlb zlbVar = H2;
        if (zlbVar != null) {
            zlbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        iib iibVar = this.L1;
        if (iibVar != null) {
            return iibVar.r();
        }
        return 1;
    }

    public final String B() {
        elb elbVar = this.C0;
        if (elbVar != null && elbVar.getCameraSession() != null) {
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
            this.l0.addView(vt3Var, l3f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        elb elbVar = this.C0;
        if (elbVar != null && elbVar.getCameraSession() != null) {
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
            gb9 gb9Var = new gb9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = gb9Var;
            gb9Var.h = true;
            iib iibVar = this.L1;
            if (iibVar != null && iibVar.y0) {
                gb9Var.I(35);
                this.i1.L(36);
            } else {
                gb9Var.L(0);
                this.i1.I(0);
            }
            this.i1.a0 = true;
            int u0 = gyb.u0(gyb.D9, this.a);
            this.i1.M(u0, "Sunny");
            this.i1.M(u0, "Path 6");
            this.i1.M(u0, "Path");
            this.i1.M(u0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(gyb.c0(553648127, 1, -1));
            this.j1.setOnClickListener(new qkb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, l3f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        dlb dlbVar = this.w1;
        if (dlbVar == null) {
            return;
        }
        this.w2 = null;
        dlbVar.getTopLayout().setAlpha(0.0f);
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
        ky4 ky4Var;
        if (!this.X && (ky4Var = this.N0) != null) {
            if (ky4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            veb vebVar = this.h2;
            if (vebVar != null) {
                bm.r(vebVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new veb(this, runnable, (byte) 27);
            olb olbVar = this.Y0;
            olbVar.setAlpha(0.0f);
            olbVar.setVisibility(0);
            olbVar.n(this.L1, this.h2, j);
            olbVar.q(this.L1, false);
            bm.g3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlb.L():boolean");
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
        ye9 ye9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            ye9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        plb plbVar = this.d1;
        nib nibVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            nibVar.setVisibility(i8);
            plbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        wqc wqcVar = this.b1;
        olb olbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            nibVar.setVisibility(i5);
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
            olbVar.setVisibility(i6);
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
            vfc vfcVar = this.q1;
            vfcVar.setAlpha(0.0f);
            vfcVar.setVisibility(8);
            wqcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        sh8 sh8Var = this.D1;
        if (i2 == 1) {
            iib iibVar = this.L1;
            if (iibVar == null || !iibVar.n) {
                t();
                G();
            }
            if (sh8Var != null) {
                sh8Var.setAllowTouch(false);
            }
            olbVar.x(2, false);
            olbVar.x(3, false);
            olbVar.x(4, false);
            olbVar.x(5, false);
            olbVar.x(7, false);
            iib iibVar2 = this.L1;
            j = 0;
            if (iibVar2 != null && iibVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            wqcVar.setVisibility(i4);
            nibVar.setAlpha(1.0f);
            nibVar.setTranslationY(0.0f);
            iib iibVar3 = this.L1;
            if (iibVar3 == null || iibVar3.J0 == 0) {
                i9 = 0;
            }
            plbVar.setVisibility(i9);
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
            ye9Var.h();
        }
        this.W1 = false;
        if (sh8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            sh8Var.setAllowTouch(z2);
        }
        if (plbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            plbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            sy6.d0(i10).D(0);
            sy6.d0(i10).Y0(false, true, false, 0);
            sy6.d0(i10).Y0(false, true, false, 2);
            egb O1 = oj7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            oj7.s1(i10).O1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            mlb mlbVar = this.i0;
            mlbVar.setAlpha(1.0f);
            mlbVar.setTranslationX(0.0f);
            mlbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        ikb ikbVar = this.y2;
        if (ikbVar != null) {
            ikbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        iib iibVar = this.L1;
        if (iibVar != null) {
            if (iibVar.n) {
                t();
                G();
                r();
            } else if (iibVar.u) {
                if (iibVar.K) {
                    this.Y0.t(iibVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        pj9 pj9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new ikb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        plb plbVar = this.d1;
        if (plbVar != null) {
            plbVar.f.v();
        }
        ye9 ye9Var = this.P0;
        if (ye9Var != null) {
            ye9Var.h();
        }
        iv8 iv8Var = this.p1;
        if (iv8Var != null) {
            egb O1 = oj7.s1(iv8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(ilc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            iv8Var.b = O1.b.m() + i + 1;
            iv8Var.c.invalidate();
        }
        dlb dlbVar = this.w1;
        if (dlbVar != null && (pj9Var = dlbVar.p0.d) != null) {
            pj9Var.postRunnable(pj9Var.x);
        }
        olb olbVar = this.Y0;
        if (olbVar != null) {
            olbVar.x(0, false);
        }
        au3 au3Var = oj7.s1(this.c).O1().w;
        if (!au3Var.c && !au3Var.d) {
            au3Var.d = true;
            wt3 wt3Var = new wt3(au3Var, (byte) 1);
            cm7 a0 = cm7.a0(au3Var.a);
            a0.a.b(new sg7((Object) a0, false, (Object) wt3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        dlb dlbVar;
        klb klbVar;
        llb llbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        dlb dlbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (dlbVar2 = this.w1) != null) {
            dlbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (dlbVar = this.w1) != null) {
            dlbVar.E0.setLayerType(0, null);
        }
        sh8 sh8Var = this.D1;
        if (sh8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            sh8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            klb klbVar2 = this.s1;
            if (klbVar2 != null) {
                klbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (klbVar = this.s1) != null) {
            klbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            klb klbVar3 = this.s1;
            klbVar3.y = null;
            d63 d63Var = klbVar3.f;
            d63Var.M = null;
            d63Var.d = null;
            d63Var.K = false;
            klbVar3.d.setVisibility(8);
            klbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            llb llbVar2 = this.t1;
            if (llbVar2 != null) {
                llbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (llbVar = this.t1) != null) {
            llbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            llb llbVar3 = this.t1;
            llbVar3.b = null;
            d63 d63Var2 = llbVar3.h;
            d63Var2.M = null;
            d63Var2.d = null;
            d63Var2.K = false;
            llbVar3.e.setVisibility(8);
            llbVar3.setVisibility(8);
        }
    }

    public final void R(tlb tlbVar) {
        uy n;
        ylb ylbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (oj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ylbVar = this.n) != null && ylbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, ylbVar, layoutParams);
            windowManager.addView(ylbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = oj7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (tlbVar != null) {
            this.G = tlbVar;
            this.K = tlbVar.a;
            rectF.set(tlbVar.c);
            this.H = tlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        rlb rlbVar = this.r;
        rlbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        rlbVar.setTranslationX(0.0f);
        rlbVar.setTranslationY(0.0f);
        rlbVar.b(0.0f);
        rlbVar.setScaleX(1.0f);
        rlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        e(1.0f, true, new ikb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(slb slbVar, iib iibVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (oj7.s1(i2).x2()) {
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
        this.L1 = iibVar;
        this.P1 = iibVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (slbVar != null) {
            this.G = slbVar;
            this.K = slbVar.a;
            rectF.set(slbVar.c);
            this.H = slbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        rlb rlbVar = this.r;
        rlbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        rlbVar.setTranslationX(0.0f);
        rlbVar.setTranslationY(0.0f);
        rlbVar.b(0.0f);
        rlbVar.setScaleX(1.0f);
        rlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        iib iibVar2 = this.L1;
        if (iibVar2 != null) {
            this.d1.setText(iibVar2.C0);
        }
        K(new ikb(this, (byte) 2), j);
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
        v06 v06Var;
        olb olbVar = this.Y0;
        if (olbVar != null) {
            olbVar.x(4, true);
        }
        plb plbVar = this.d1;
        if (plbVar != null && (v06Var = plbVar.V0) != null) {
            v06Var.v();
            plbVar.V0 = null;
        }
        ut8 ut8Var = new ut8((e) new flb(this, (byte) 1), 14, false);
        ut8Var.setOnDismissListener(new skb(this, (byte) 1));
        ut8Var.show();
    }

    public final void U(slb slbVar, iib iibVar) {
        int i;
        boolean z;
        int i2;
        uy n;
        ylb ylbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (oj7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ylbVar = this.n) != null && ylbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, ylbVar, layoutParams);
            windowManager.addView(ylbVar, layoutParams);
            g0();
        }
        this.L1 = iibVar;
        fkb.a(i3, iibVar);
        iib iibVar2 = this.L1;
        if (iibVar2 != null && iibVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (iibVar2 != null && iibVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = oj7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (slbVar != null) {
            this.G = slbVar;
            this.K = slbVar.a;
            rectF.set(slbVar.c);
            this.H = slbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        rlb rlbVar = this.r;
        rlbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        rlbVar.setTranslationX(0.0f);
        rlbVar.setTranslationY(0.0f);
        rlbVar.b(0.0f);
        rlbVar.setScaleX(1.0f);
        rlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        iib iibVar3 = this.L1;
        if (iibVar3 != null) {
            this.d1.setText(iibVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new ikb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        rj9 rj9Var = this.x1;
        if (rj9Var != null) {
            rj9Var.bringToFront();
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
        vfc vfcVar = this.q1;
        if (vfcVar != null) {
            vfcVar.bringToFront();
        }
        sh8 sh8Var = this.D1;
        if (sh8Var != null) {
            sh8Var.bringToFront();
        }
        kh8 kh8Var = this.F1;
        if (kh8Var != null) {
            kh8Var.bringToFront();
        }
        mh8 mh8Var = this.G1;
        if (mh8Var != null) {
            mh8Var.bringToFront();
        }
        iv8 iv8Var = this.p1;
        if (iv8Var != null) {
            iv8Var.bringToFront();
        }
        kd1 kd1Var = this.r1;
        if (kd1Var != null) {
            kd1Var.bringToFront();
        }
    }

    public final void W(iib iibVar, boolean z) {
        File file;
        View view;
        float f;
        iib iibVar2;
        boolean z2;
        int i;
        if (iibVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = iibVar.O0;
            } else {
                file = iibVar.N0;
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
            xoc textureView = this.Y0.getTextureView();
            if (iibVar.K && !iibVar.u && textureView != null) {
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
            File file2 = iibVar.Q0;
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
            File file3 = iibVar.P0;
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
            dlb dlbVar = this.w1;
            if (dlbVar != null && dlbVar.s0 != null) {
                canvas.save();
                canvas.scale(f, f);
                dlb dlbVar2 = this.w1;
                dlbVar2.j0 = true;
                p58 p58Var = dlbVar2.s0;
                p58Var.a = true;
                p58Var.draw(canvas);
                dlb dlbVar3 = this.w1;
                dlbVar3.s0.a = false;
                dlbVar3.j0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = iib.w(this.c, "jpg");
            if (z) {
                iibVar2 = iibVar;
                z2 = z;
                Utilities.g.b(new lh7(this, createBitmap, z2, w, iibVar2, (byte) 22));
            } else {
                iibVar2 = iibVar;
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
                iibVar2.N0 = w;
            }
            iibVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        uy n;
        int size;
        char c;
        View[] viewPages;
        ric[] ricVarArr;
        dkb dkbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (dkbVar != null) {
            dkbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.APP_ERROR;
        if (z) {
            ft3 ft3Var = this.f1;
            ft3Var.getClass();
            ft3Var.c(ki6.N0("VideoConvertFail"));
            gy0Var.a();
            gv8 gv8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            bm.D3(i, gv8Var, null);
            return;
        }
        plb plbVar = this.d1;
        if (plbVar != null && plbVar.o()) {
            gy0Var.a();
            jo joVar = plbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.D3(i2, joVar, null);
            plbVar.e();
            return;
        }
        iib iibVar = this.L1;
        int i3 = this.c;
        if ((iibVar == null || (!iibVar.g && iibVar.J0 == 0)) && (n = oj7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = oj7.s1(i3).m5();
        s83 s83Var = this.a;
        char c2 = 1;
        if (plbVar != null && !this.L1.D0) {
            CharSequence text = plbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((axb[]) spannable.getSpans(0, text.length(), axb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, s83Var).Q(2131624344, 36, bm.Q2(ki6.M0(2131744138, null), gyb.Rc, 0, new tkb(this, (byte) 1), s83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    bm.D3(i4, plbVar, null);
                    return;
                }
            }
        }
        iib iibVar2 = this.L1;
        if (!iibVar2.g && iibVar2.J0 == 0) {
            if (this.O != 0) {
                iibVar2.v0 = oj7.s1(i3).j1(this.O);
            }
            olb olbVar = this.Y0;
            olbVar.x(3, true);
            dkb dkbVar2 = new dkb(this.b, this.L1.I0, s83Var);
            dkbVar2.M0(this.L1.E0);
            dkbVar2.L0(this.L1.v0);
            dkbVar2.v1 = this.N;
            dkbVar2.K1 = new jkb(this, (byte) 15);
            dkbVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            dkbVar2.I0(size);
            dkbVar2.G0(false);
            CharSequence text2 = plbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (ric ricVar : (ric[]) ((Spanned) text2).getSpans(0, text2.length(), ric.class)) {
                    if (ricVar != null) {
                        try {
                            TLRPC.User X1 = oj7.s1(i3).X1(Long.valueOf(Long.parseLong(ricVar.getURL())));
                            if (X1 != null && !wlc.D(X1) && wlc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(wlc.p(X1));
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
                            TLObject c22 = oj7.s1(i3).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !wlc.D(user) && user.id != 777000 && !wlc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject c23 = oj7.s1(i3).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !wlc.D(user2) && user2.id != 777000 && !wlc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            dkbVar2.I1 = arrayList2;
            dkbVar2.M1 = new jkb(this, (byte) 16);
            dkbVar2.N1 = new jkb(this, (byte) 17);
            dkbVar2.J1 = new okb(this, (byte) 11);
            this.r0 = dkbVar2;
            iib iibVar3 = this.L1;
            if (iibVar3.K) {
                if (olbVar != null && !iibVar3.f0 && this.g0 != 2) {
                    iibVar3.e0 = olbVar.getCurrentPosition();
                    cnc jkbVar = new jkb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = olbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    olbVar.g(jkbVar, viewArr);
                }
                dkb dkbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                ikb ikbVar = new ikb(this, (byte) 27);
                if (bitmap != null) {
                    dkbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                dkbVar3.R1 = bitmapDrawable;
                dkbVar3.S1 = ikbVar;
                rs1 rs1Var = dkbVar3.h1;
                if (rs1Var != null) {
                    for (View view3 : rs1Var.getViewPages()) {
                        if (view3 instanceof xjb) {
                            xjb xjbVar = (xjb) view3;
                            xjbVar.h(false);
                            xjbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new skb(this, (byte) 0));
            this.r0.show();
            return;
        }
        iibVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(ulb ulbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (ulbVar != null) {
            this.G = ulbVar;
            this.K = ulbVar.a;
            rectF.set(ulbVar.c);
            this.H = ulbVar.b;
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
                        int i = gyb.F5;
                        alertDialog$Builder.l(2131624120, 72, gyb.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = bm.V2(ki6.M0(2131746950, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = V2;
                        alertDialog$Builder.j(ki6.M0(2131746942, null), new okb(this, (byte) 5));
                        alertDialog$Builder.g(ki6.M0(2131751731, null), null);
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
                    CameraController.getInstance().initCamera(new ikb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = sy4.a().c;
        ukb ukbVar = this.A2;
        if (!arrayList.contains(ukbVar)) {
            arrayList.add(ukbVar);
        }
        int i = this.c;
        uv7.f(i).a(this, uv7.D5);
        uv7.f(i).a(this, uv7.e3);
    }

    public final void b0(Runnable runnable) {
        elb elbVar = this.C0;
        if (elbVar != null && elbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new mza(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 27));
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
        rlb rlbVar = this.r;
        float f = rlbVar.a;
        float f2 = rlbVar.b;
        rlbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 8));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(f73.h);
        this.k2.addListener(new blb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new clb(this, (byte) 1)).setListener(new nx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(f73.h).start();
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
            ky4 ky4Var = this.N0;
            if (ky4Var == null) {
                if (z) {
                    s(false);
                }
                ky4Var = this.N0;
                if (ky4Var == null) {
                    return;
                }
            }
            if (ky4Var.V) {
                this.r2 = new kkb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            pza pzaVar = this.p2;
            if (pzaVar != null) {
                pzaVar.d();
                this.p2 = null;
            }
            ky4 ky4Var2 = this.N0;
            if (ky4Var2 == null) {
                if (z) {
                    s(false);
                }
                ky4Var2 = this.N0;
                if (ky4Var2 == null) {
                    return;
                }
            }
            ky4Var2.L = false;
            if (z && (vt3Var = this.O0) != null) {
                vt3Var.a(false);
            }
            int i2 = 4;
            rlb rlbVar = this.r;
            if (rlbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                rlbVar.setImportantForAccessibility(i);
            }
            ky4 ky4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            ky4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            ylb ylbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (ylbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            }
            ylbVar.getHeight();
            ky4 ky4Var4 = this.N0;
            ky4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                pza pzaVar2 = new pza(ky4Var4, pza.p, height);
                this.p2 = pzaVar2;
                pzaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new pkb(this, (byte) 0));
                this.o2.addListener(new blb(this, (byte) 1));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        rlb rlbVar = this.r;
        if (z) {
            this.Q.d();
            uv7.e().k(uv7.l1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new pkb(this, (byte) 5));
            this.F.addListener(new mo4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(f73.h);
            } else if (f <= 0.0f && rlbVar.a >= bm.M(20.0f)) {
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
        rlbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        z3c z3cVar = this.F0;
        z3cVar.clearAnimation();
        elb elbVar = this.C0;
        if ((elbVar != null && elbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(z3cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    z3cVar.setContentDescription(ki6.M0(2131754911, null));
                    i = 2131231759;
                }
            } else {
                str.equals("off");
            }
            z3cVar.setContentDescription(ki6.M0(2131754910, null));
            i = 2131231760;
        } else {
            if (str.equals("on")) {
                z3cVar.setContentDescription(ki6.M0(2131754909, null));
                i = 2131231761;
            }
            z3cVar.setContentDescription(ki6.M0(2131754910, null));
            i = 2131231760;
        }
        if (z3cVar.n != i) {
            z3cVar.n = i;
            ValueAnimator valueAnimator = z3cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                z3cVar.r = null;
            }
            z3cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(z3cVar, z, true);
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
            xm5 xm5Var = this.m1;
            if (xm5Var != null) {
                xm5Var.f(true);
            }
            xm5 xm5Var2 = this.n1;
            if (xm5Var2 != null) {
                xm5Var2.f(true);
            }
            xm5 xm5Var3 = this.l1;
            if (xm5Var3 != null) {
                xm5Var3.f(true);
            }
            xm5 xm5Var4 = this.X0;
            if (xm5Var4 != null) {
                xm5Var4.f(true);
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
        wkb wkbVar = this.R0;
        tm5 tm5Var = this.V0;
        tm5 tm5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tm5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(tm5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(tm5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(tm5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(wkbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = bm.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(wkbVar, property2, f5));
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
        tm5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = bm.M(16.0f);
        }
        tm5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        tm5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(16.0f);
        }
        tm5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        wkbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = bm.M(16.0f);
        }
        wkbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        gb9 gb9Var = this.g1;
        if (gb9Var == null) {
            gb9 gb9Var2 = new gb9(2131624090, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = gb9Var2;
            gb9Var2.G *= 1.5f;
            gb9Var = gb9Var2;
        }
        this.h1.setAnimation(gb9Var);
        gb9 gb9Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            gb9Var3.J(i, false, false);
        } else if (z) {
            if (gb9Var3.b0 > 20) {
                gb9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
        } else {
            int i2 = gb9Var3.b0;
            if (i2 != 0 && i2 < 43) {
                gb9Var3.L(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        iib iibVar;
        Runnable runnable2;
        olb olbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        uh8 uh8Var = this.C1;
        if (uh8Var != null && (iibVar = this.L1) != null) {
            iibVar.j |= uh8Var.a();
            iib iibVar2 = this.L1;
            uh8 uh8Var2 = this.C1;
            File file = iibVar2.Z0;
            if (file != null) {
                file.delete();
                iibVar2.Z0 = null;
            }
            yu6 savedFilterState = uh8Var2.getSavedFilterState();
            iibVar2.a1 = savedFilterState;
            if (!iibVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = uh8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = iibVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, iibVar2.k0 / 2.0f, iibVar2.l0 / 2.0f);
                        matrix.postRotate(-iibVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        iibVar2.n0.preScale(iibVar2.k0 / createBitmap.getWidth(), iibVar2.l0 / createBitmap.getHeight());
                        iibVar2.k0 = createBitmap.getWidth();
                        iibVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = iibVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            iibVar2.Z0.delete();
                        }
                        String k = iib.k(iibVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = iibVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        iibVar2.Z0 = iib.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(iibVar2.Z0);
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
                            Utilities.i.b(new qi7(iibVar2, createBitmap, z, runnable2, (byte) 17));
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
                iib iibVar3 = this.L1;
                if (!iibVar3.K && (olbVar = this.Y0) != null) {
                    olbVar.set(iibVar3);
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
            mlb mlbVar = this.i0;
            if (mlbVar.getMeasuredWidth() > 0 && mlbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, mlbVar.getMeasuredWidth() / 2.0f, mlbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(mlbVar.getMeasuredWidth() / mlbVar.getMeasuredHeight(), mlbVar.getMeasuredHeight() / mlbVar.getMeasuredWidth(), mlbVar.getMeasuredWidth() / 2.0f, mlbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / mlbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / mlbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(mlbVar.getMeasuredWidth() / this.L1.i0, mlbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        eb6 eb6Var = new eb6(uyVar.b(), this.c, null, this.b, new flb(this, (byte) 0));
        eb6Var.O1 = A();
        eb6Var.setOnDismissListener(new tx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        eb6Var.show();
    }

    public final void i() {
        ne8 ne8Var;
        if (this.K) {
            mlb mlbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(mlbVar.getLeft(), mlbVar.getTop(), mlbVar.getMeasuredWidth(), mlbVar.getMeasuredHeight());
            rlb rlbVar = this.r;
            rectF.offset(rlbVar.getX(), rlbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Y1(f, rectF2, rectF, rectF3);
            mlbVar.setAlpha(this.J);
            mlbVar.setTranslationX((rectF3.left - mlbVar.getLeft()) - rlbVar.getX());
            mlbVar.setTranslationY((rectF3.top - mlbVar.getTop()) - rlbVar.getY());
            ulb ulbVar = this.G;
            if (ulbVar != null && (ne8Var = ulbVar.f) != null) {
                ne8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            mlbVar.setScaleX(rectF3.width() / mlbVar.getMeasuredWidth());
            mlbVar.setScaleY(rectF3.height() / mlbVar.getMeasuredHeight());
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
            frc frcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = frcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(f73.h).withEndAction(new kkb(this, z, (byte) 2)).start();
                return;
            }
            frcVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        ued uedVar = this.W0;
        if (uedVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            ikb ikbVar = new ikb(this, (byte) 29);
            this.f2 = ikbVar;
            bm.g3(ikbVar, 2000L);
        } else if (uedVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            uedVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                uedVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(uedVar, property, f));
            this.g2.addListener(new kaa((byte) 5, this, z));
            this.g2.start();
            if (z) {
                tkb tkbVar = new tkb(this, (byte) 0);
                this.f2 = tkbVar;
                bm.g3(tkbVar, 2000L);
            }
        }
    }

    public final void k() {
        iib iibVar;
        boolean z;
        if (this.w1 != null && (iibVar = this.L1) != null && iibVar.u) {
            File file = iibVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                iibVar = this.L1;
                iibVar.W0 = null;
            }
            iibVar.W0 = iib.w(this.c, "webp");
            dlb dlbVar = this.w1;
            iib iibVar2 = this.L1;
            ArrayList arrayList = iibVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = dlbVar.k0(arrayList, false, false, true, z, iibVar2);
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
        dkb dkbVar = this.r0;
        if (dkbVar != null) {
            dkbVar.dismiss();
            this.r0 = null;
        }
        dkb dkbVar2 = new dkb(this.b, 86400, this.a);
        dkbVar2.K0();
        dkbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = oj7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        dkbVar2.L0(inputPeer);
        dkbVar2.v1 = this.N;
        dkbVar2.K1 = new jkb(this, (byte) 19);
        dkbVar2.z0(false);
        dkbVar2.I0(1);
        dkbVar2.G0(false);
        dkbVar2.M1 = new jkb(this, (byte) 20);
        dkbVar2.J1 = new okb(this, (byte) 12);
        this.r0 = dkbVar2;
        dkbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlb.l0(int, boolean, boolean):void");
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
        w86 w86Var = this.E;
        if (w86Var != null) {
            w86Var.b(!z);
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
        elb elbVar;
        byte b = this.g0;
        qn2 qn2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !qn2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        nlb nlbVar = this.B0;
        boolean i = nlbVar.i();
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
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (elbVar = this.C0) != null && elbVar.a && !qn2Var.e && !nlbVar.i()) {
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
        if (nlbVar.i()) {
            f = nlbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = qn2Var.e;
        xm5 xm5Var = this.o1;
        if (z9) {
            xm5Var.w();
        } else {
            xm5Var.f(true);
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
            this.u2 = oj7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = oj7.e1().getFloat("frontflash_warmth", 0.9f);
            po4 po4Var = this.s;
            po4Var.o = f;
            po4Var.n = po4.f(f);
            po4Var.g();
            po4Var.p = oj7.e1().getFloat("frontflash_intensity", 1.0f);
            po4Var.i();
        }
    }

    public final void n0() {
        z3c z3cVar = this.I0;
        z3cVar.setTranslationX(-0.0f);
        float alpha = (z3cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        a4c a4cVar = this.G0;
        a4cVar.setTranslationX(-alpha);
        float alpha2 = (a4cVar.getAlpha() * bm.M(46.0f)) + alpha;
        rn2 rn2Var = this.H0;
        rn2Var.setTranslationX(-alpha2);
        float alpha3 = (rn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        z3c z3cVar2 = this.F0;
        z3cVar2.setTranslationX(-alpha3);
        float alpha4 = z3cVar2.getAlpha();
        no4 no4Var = this.o0;
        no4Var.setTranslationX(0.0f);
        float alpha5 = no4Var.getAlpha();
        float M = (alpha4 * bm.M(46.0f)) + alpha3 + bm.M(8.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((alpha5 * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) M, 0);
        exVar.invalidate();
    }

    public final void o() {
        elb elbVar = this.C0;
        boolean z = false;
        if (elbVar != null && elbVar.getTextureView() != null) {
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
        gb9 gb9Var = this.i1;
        if (gb9Var != null) {
            int[] iArr = gb9Var.e;
            iib iibVar = this.L1;
            int i2 = 0;
            if (z) {
                if (iibVar != null && iibVar.y0) {
                    i2 = iArr[0];
                }
                gb9Var.L(i2);
                gb9 gb9Var2 = this.i1;
                if (gb9Var2 != null) {
                    gb9Var2.start();
                    return;
                }
                return;
            }
            if (iibVar != null && iibVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            gb9Var.J(i, false, true);
            this.i1.L(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            dkb dkbVar = this.r0;
            if (dkbVar != null) {
                dkbVar.dismiss();
                this.r0 = null;
            }
            iib iibVar = this.L1;
            long j = 0;
            if (iibVar != null && !iibVar.h) {
                if ((this.w && iibVar.g) || iibVar.b != 0) {
                    iibVar.j = false;
                }
                iibVar.i(false);
            }
            this.L1 = null;
            zmc zmcVar = this.S;
            olb olbVar = this.Y0;
            if (zmcVar != null && olbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                xpc xpcVar = olbVar.E;
                if (xpcVar != null) {
                    xpcVar.f0();
                    olbVar.E.l0();
                    olbVar.E = null;
                }
                xpc xpcVar2 = olbVar.y;
                if (xpcVar2 != null) {
                    j = xpcVar2.S();
                    olbVar.y.f0();
                    olbVar.y.l0();
                    olbVar.y = null;
                }
                xpc xpcVar3 = olbVar.e;
                if (xpcVar3 != null) {
                    j = xpcVar3.S();
                    olbVar.e.f0();
                    olbVar.e.l0();
                    olbVar.e = null;
                }
                zmcVar.a(Long.valueOf(j), new kkb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (olbVar != null && !z) {
                olbVar.set(null);
            }
            e(0.0f, z, new ikb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            sy4.a().c(this.A2);
            int i = this.c;
            uv7.f(i).n(this, uv7.D5);
            uv7.f(i).n(this, uv7.e3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        ikb ikbVar = new ikb(this, (byte) 3);
        dlb dlbVar = this.w1;
        iib iibVar = this.L1;
        if (dlbVar != null && iibVar != null) {
            iibVar.f();
            boolean l0 = dlbVar.l0();
            boolean z = dlbVar.p0.getPainting().E;
            Utilities.g.b(new dfa(this, dlbVar, iibVar.i0, iibVar.j0, iibVar, z, l0, ikbVar, (byte) 1));
            return;
        }
        ikbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new elb(this, activity, oj7.e1().getBoolean("stories_camera", false));
            ye9 ye9Var = this.P0;
            float f = 0.0f;
            if (ye9Var != null) {
                ye9Var.h0 = 0.0f;
                ye9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new okb(this, (byte) 0));
            a4c a4cVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(a4cVar, z, true);
            rn2 rn2Var = this.H0;
            if (!this.C0.a) {
                f = bm.M(46.0f);
            }
            rn2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (oj7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                oj7.e1().edit().putInt("storyhint2", oj7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!bv3.g0(this.C0.getContext()) || !oj7.e1().getBoolean("dualcam", bv3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && oj7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            ud1 ud1Var = this.D0;
            if (ud1Var == null) {
                ud1Var = new ud1(activity, new jkb(this, (byte) 4));
                this.D0 = ud1Var;
            }
            ud1Var.a(this.C0);
            d3a d3aVar = this.E0;
            if (d3aVar != null) {
                nlb nlbVar = this.B0;
                Object blurRenderNode = nlbVar.getBlurRenderNode();
                d3aVar.G = nlbVar;
                d3aVar.H = blurRenderNode;
                d3aVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        elb elbVar;
        if ((this.Q1 || this.R1) && (elbVar = this.C0) != null && elbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        iib iibVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (iibVar = this.L1) != null) {
            boolean z = iibVar.K;
            olb olbVar = this.Y0;
            yu6 yu6Var = null;
            if (!z) {
                if (iibVar.Z0 == null) {
                    q = olbVar.getPhotoBitmap();
                } else {
                    okb okbVar = new okb(this, (byte) 4);
                    Point point = bm.q;
                    q = iib.q(okbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                xoc textureView = olbVar.getTextureView();
                int orientation = olbVar.getOrientation();
                iib iibVar2 = this.L1;
                if (iibVar2 != null) {
                    yu6Var = iibVar2.a1;
                }
                uh8 uh8Var = new uh8(this.b, textureView, bitmap, null, orientation, yu6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = uh8Var;
                this.r.addView(uh8Var);
                sh8 sh8Var = this.D1;
                if (sh8Var != null) {
                    sh8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                olbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                kh8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                mlb mlbVar = this.i0;
                if (blurControl != null) {
                    mlbVar.addView(blurControl);
                }
                mh8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    mlbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new qkb(this, (byte) 0));
                this.C1.getCancelTextView().setOnClickListener(new qkb(this, (byte) 1));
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
        ky4 ky4Var = this.N0;
        nlb nlbVar = this.B0;
        if (ky4Var != null) {
            if (nlbVar != null && nlbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            ky4 ky4Var2 = this.N0;
            if (z3 != ky4Var2.Q) {
                ky4Var = ky4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (ky4Var != null) {
            v();
        }
        lu6 lu6Var = this.n2;
        boolean z4 = !z;
        if (nlbVar != null && nlbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ky4 ky4Var3 = new ky4(this, this.c, this.b, this.a, lu6Var, z, z4, z2);
        this.N0 = ky4Var3;
        ky4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(nlbVar.i());
        this.N0.setMaxCount(Math.min(10, mn2.b() - nlbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new ikb(this, (byte) 16));
        this.N0.setOnSelectListener(new zq2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new go6(this, (byte) 2));
        pb6 pb6Var = this.m2;
        if (pb6Var != null) {
            js0 js0Var = this.N0.e;
            js0Var.B = pb6Var;
            js0Var.k0();
        }
        this.n.addView(this.N0, l3f.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlb.t():void");
    }

    public final void u(boolean z) {
        ud1 ud1Var = this.D0;
        if (ud1Var != null) {
            ud1Var.f = null;
            Utilities.e.a((s79) ud1Var.h);
            this.D0 = null;
            nlb nlbVar = this.B0;
            if (nlbVar != null) {
                nlbVar.c.b(null);
            }
        }
        d3a d3aVar = this.E0;
        if (d3aVar != null) {
            d3aVar.G = null;
            d3aVar.H = null;
            d3aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new ikb(this, (byte) 9));
                return;
            }
            b0(new ikb(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.E2(this.C0);
            nlb nlbVar2 = this.B0;
            if (nlbVar2 != null) {
                nlbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        ky4 ky4Var = this.N0;
        if (ky4Var == null) {
            return;
        }
        this.n.removeView(ky4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        pza pzaVar = this.p2;
        if (pzaVar != null) {
            pzaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        uh8 uh8Var = this.C1;
        if (uh8Var == null) {
            return;
        }
        uh8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        mlb mlbVar = this.i0;
        if (textureView != null) {
            mlbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        kh8 kh8Var = this.F1;
        if (kh8Var != null) {
            mlbVar.removeView(kh8Var);
            this.F1 = null;
        }
        mh8 mh8Var = this.G1;
        if (mh8Var != null) {
            mlbVar.removeView(mh8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        dlb dlbVar = this.w1;
        if (dlbVar != null) {
            dlbVar.s0.removeAllViews();
            dlb dlbVar2 = this.w1;
            td1 td1Var = dlbVar2.L1;
            if (td1Var != null) {
                td1Var.b.f();
                ud1 ud1Var = td1Var.c;
                if (ud1Var != null) {
                    ud1Var.e();
                    td1Var.c = null;
                }
            }
            dlbVar2.p0.h();
            dlbVar2.s0.setVisibility(8);
            dlbVar2.r0.setVisibility(8);
            dlbVar2.f0.postRunnable(new nn6((byte) 12));
            j58 j58Var = dlbVar2.P1;
            if (j58Var != null) {
                j58Var.dismiss();
            }
            fp2 fp2Var = dlbVar2.u1;
            if (fp2Var != null) {
                fp2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            rj9 rj9Var = this.x1;
            mlb mlbVar = this.i0;
            if (rj9Var != null) {
                mlbVar.removeView(rj9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                mlbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                mlbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                mlbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                mlbVar.removeView(view4);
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
