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
public final class xnb implements tw7 {
    public static xnb H2;
    public kn2 A0;
    public View A1;
    public final smb A2;
    public final mnb B0;
    public View B1;
    public boolean B2;
    public cnb C0;
    public jj8 C1;
    public boolean C2;
    public rd1 D0;
    public final hj8 D1;
    public boolean D2;
    public final i96 E;
    public final x4a E0;
    public TextureView E1;
    public hnb E2;
    public ValueAnimator F;
    public final p6c F0;
    public zi8 F1;
    public float F2;
    public tnb G;
    public final q6c G0;
    public bj8 G1;
    public ValueAnimator G2;
    public float H;
    public final pn2 H0;
    public File H1;
    public final RectF I;
    public final p6c I0;
    public ArrayList I1;
    public float J;
    public final on2 J0;
    public ArrayList J1;
    public boolean K;
    public final muc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public hkb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public oy4 N0;
    public long N1;
    public long O;
    public yt3 O0;
    public boolean O1;
    public boolean P;
    public final tg9 P0;
    public int P1;
    public final qo Q;
    public final l61 Q0;
    public boolean Q1;
    public Runnable R;
    public final umb R0;
    public boolean R1;
    public zpc S;
    public final lo4 S0;
    public boolean S1;
    public int T;
    public final lo4 T0;
    public boolean T1;
    public int U;
    public final en5 U0;
    public float U1;
    public int V;
    public final en5 V0;
    public int V1;
    public boolean W;
    public final eid W0;
    public boolean W1;
    public boolean X;
    public final in5 X0;
    public boolean X1;
    public boolean Y;
    public final nnb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final n83 a;
    public int a0;
    public final m5c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final duc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final yw8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final onb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final tmb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final it3 f1;
    public Runnable f2;
    public byte g0;
    public cd9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final fd9 h1;
    public ijb h2;
    public final knb i0;
    public cd9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final k91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final in5 l1;
    public boolean l2;
    public final lnb m0;
    public final in5 m1;
    public bc6 m2;
    public final wnb n;
    public final FrameLayout n0;
    public final in5 n1;
    public mv6 n2;
    public final lo4 o0;
    public final in5 o1;
    public ValueAnimator o2;
    public final eda p0;
    public final zw8 p1;
    public l1b p2;
    public final xxa q0;
    public final kic q1;
    public Boolean q2;
    public final qnb r;
    public bmb r0;
    public hd1 r1;
    public imb r2;
    public final no4 s;
    public final an0 s0;
    public inb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public jnb t1;
    public boolean t2;
    public final g19 u0;
    public final m5c u1;
    public int u2;
    public boolean v0;
    public final l61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public bnb w1;
    public unb w2;
    public long x;
    public String x0;
    public ml9 x1;
    public boolean x2;
    public pnb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public gmb y2;
    public zlb z0;
    public View z1;
    public d33 z2;

    public xnb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        n83 n83Var = new n83();
        this.a = n83Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new qo((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new zlb();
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
        xmb xmbVar = new xmb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new vy4() {
            @Override
            public final void a(sy4 sy4Var, int[] iArr) {
                tg9 tg9Var = xnb.this.P0;
                if (tg9Var != null) {
                    tg9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.E = LaunchActivity.d0();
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
        wnb wnbVar = new wnb(this, activity);
        this.n = wnbVar;
        mmb mmbVar = new mmb(this, (byte) 7);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(wnbVar, mmbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        no4 no4Var = new no4(activity, windowManager, this.n, layoutParams);
        this.s = no4Var;
        no4Var.a(new fnb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        wnb wnbVar2 = this.n;
        qnb qnbVar = new qnb(this, activity);
        this.r = qnbVar;
        wnbVar2.addView(qnbVar);
        qnb qnbVar2 = this.r;
        knb knbVar = new knb(this, activity);
        this.i0 = knbVar;
        qnbVar2.addView(knbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new an0(this.i0);
        this.t0 = new Object();
        qnb qnbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        qnbVar3.addView(frameLayout);
        qnb qnbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        qnbVar4.addView(frameLayout2);
        qnb qnbVar5 = this.r;
        lnb lnbVar = new lnb((byte) 0, activity, this);
        this.m0 = lnbVar;
        qnbVar5.addView(lnbVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        qnb qnbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        qnbVar6.addView(frameLayout3);
        b41.a(this.n, new a00((byte) 15));
        mnb mnbVar = new mnb(this, activity, this.s0, this.r, n83Var);
        this.B0 = mnbVar;
        wnb wnbVar3 = this.n;
        Objects.requireNonNull(wnbVar3);
        mnbVar.setCancelGestures(new mcb(wnbVar3, (byte) 18));
        this.B0.setResetState(new gmb(this, (byte) 21));
        this.i0.addView(this.B0, n6f.e(-1, -1, 119));
        this.B0.setOnClickListener(new omb(this, (byte) 13));
        knb knbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        knbVar2.setBackgroundColor(i2);
        knb knbVar3 = this.i0;
        sj sjVar = svc.a;
        knbVar3.setOutlineProvider(new qvc(0, bm.M(12.0f)));
        this.i0.setClipToOutline(true);
        gmb gmbVar = new gmb(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        a73 a73Var = a73.h;
        view.s = new gn((View) view, 0L, 350L, a73Var);
        view.J = new a58(view, (byte) 20);
        view.y = gmbVar;
        this.D1 = view;
        nnb nnbVar = new nnb(this, activity, this.s0, this.t0);
        this.Y0 = nnbVar;
        nnbVar.setCollageView(this.B0);
        nnb nnbVar2 = this.Y0;
        nnbVar2.w = new gmb(this, (byte) 23);
        nnbVar2.setOnTapListener(new gmb(this, (byte) 24));
        this.Y0.setVisibility(8);
        nnb nnbVar3 = this.Y0;
        nnbVar3.O = new gmb(this, (byte) 25);
        this.i0.addView(nnbVar3, n6f.e(-1, -1, 119));
        this.i0.addView(this.D1, n6f.e(-1, -1, 119));
        wnb wnbVar4 = this.n;
        onb onbVar = new onb(this, activity, wnbVar4, wnbVar4, this.r, n83Var, this.s0);
        this.d1 = onbVar;
        onbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new ila((byte) 21));
        b41.a(this.m0, new dz(this, (byte) 24));
        this.d1.setOnHeightUpdate(new hmb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new hmb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new hmb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new hmb(this, (byte) 7));
        g19 g19Var = new g19((byte) 13, activity, this);
        this.u0 = g19Var;
        this.r.addView(g19Var);
        m5c m5cVar = new m5c(activity, this.r, this.i0, n83Var, this.s0);
        this.a1 = m5cVar;
        m5cVar.setOnTimelineClick(new gmb(this, (byte) 17));
        this.a1.setOnHeightChange(new gmb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, n6f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a1.setTimeHintContainer(this.Z0);
        duc ducVar = new duc(activity);
        this.b1 = ducVar;
        ducVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, n6f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, n6f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, n6f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        m5c m5cVar2 = new m5c(activity, this.r, this.i0, n83Var, this.s0);
        this.u1 = m5cVar2;
        m5cVar2.Y0 = true;
        m5cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, n6f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        tmb tmbVar = new tmb(this, activity, n83Var, this.s0);
        this.e1 = tmbVar;
        tmbVar.setVisibility(8);
        this.m0.addView(this.e1, n6f.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(wi6.M0(2131754874, null));
        lo4 lo4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        lo4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232291);
        lo4 lo4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lo4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(p0c.d0(553648127, 1, -1));
        this.o0.setOnClickListener(new omb(this, (byte) 2));
        this.j0.addView(this.o0, n6f.e(56, 56, 51));
        this.s.a(this.o0);
        eda edaVar = new eda(activity, i);
        this.p0 = edaVar;
        edaVar.a(false, false);
        this.p0.setOnClickListener(new b09(this, activity, (byte) 29));
        this.j0.addView(this.p0, n6f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        xxa xxaVar = new xxa(activity);
        this.q0 = xxaVar;
        xxaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(wi6.M0(2131745945, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, n6f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, n6f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        hmb hmbVar = new hmb(this, (byte) 8);
        wnb wnbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = hmbVar;
        imageView2.a = i;
        imageView2.b = wnbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(p0c.d0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new th3(imageView2, (byte) 5));
        imageView2.f = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        in5 in5Var = new in5(activity, 1);
        in5Var.o(1.0f, -71.0f);
        in5Var.d = 2000L;
        in5Var.V = false;
        in5Var.I.r(true, false);
        this.l1 = in5Var;
        in5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, n6f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        fd9 fd9Var = this.h1;
        hkb hkbVar = this.L1;
        if (hkbVar != null && hkbVar.Y) {
            i3 = 2131231771;
        } else {
            i3 = 2131231762;
        }
        fd9Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(p0c.d0(553648127, 1, -1));
        this.h1.setOnClickListener(new omb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        k91 k91Var = new k91(activity);
        this.k1 = k91Var;
        k91Var.setBackground(p0c.d0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new omb(this, (byte) 4));
        this.k0.addView(this.k1, n6f.r(46, 56, 53));
        this.k0.addView(this.h1, n6f.r(46, 56, 53));
        this.k0.addView(this.f1, n6f.e(46, 56, 53));
        p6c p6cVar = new p6c(activity);
        this.F0 = p6cVar;
        p6cVar.setBackground(p0c.d0(553648127, 1, -1));
        this.F0.setOnClickListener(new omb(this, (byte) 5));
        this.F0.setOnLongClickListener(new yt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, n6f.e(56, 56, 53));
        q6c q6cVar = new q6c(activity);
        this.G0 = q6cVar;
        q6cVar.setContentDescription(wi6.M0(2131754882, null));
        this.G0.setOnClickListener(new omb(this, (byte) 6));
        boolean g0 = cv3.g0(activity);
        q6c q6cVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        q6cVar2.setVisibility(i4);
        q6c q6cVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        q6cVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, n6f.e(56, 56, 53));
        ?? p6cVar2 = new p6c(activity);
        this.H0 = p6cVar2;
        p6cVar2.setContentDescription(wi6.M0(2131754891, null));
        this.H0.setBackground(p0c.d0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (kn2) kn2.a().get(6);
        }
        this.H0.setOnClickListener(new omb(this, (byte) 7));
        this.H0.a(new ln2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, n6f.e(56, 56, 53));
        p6c p6cVar3 = new p6c(activity);
        this.I0 = p6cVar3;
        p6cVar3.setContentDescription(wi6.M0(2131754890, null));
        this.I0.setBackground(p0c.d0(553648127, 1, -1));
        this.I0.a(new ln2(new kn2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new omb(this, (byte) 8));
        this.s.a(this.I0);
        this.j0.addView(this.I0, n6f.e(56, 56, 53));
        on2 on2Var = new on2(activity, this.s);
        this.J0 = on2Var;
        on2Var.a.B0(6);
        this.J0.setSelected((kn2) null);
        this.J0.setOnLayoutClick(new hmb(this, (byte) 9));
        this.j0.addView(this.J0, n6f.e(-1, 56, 53));
        in5 in5Var2 = new in5(activity, 1);
        in5Var2.o(1.0f, -20.0f);
        in5Var2.d = 5000L;
        in5Var2.j(true);
        in5Var2.u(wi6.M0(2131744194, null));
        in5Var2.r0 = new g4b((byte) 5);
        this.m1 = in5Var2;
        in5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, n6f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        in5 in5Var3 = new in5(activity, 2);
        in5Var3.o(0.0f, 28.0f);
        in5Var3.d = 5000L;
        in5Var3.q(true);
        this.n1 = in5Var3;
        this.j0.addView(in5Var3, n6f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        in5 in5Var4 = new in5(activity, 1);
        in5Var4.o(1.0f, -20.0f);
        in5Var4.d = 5000L;
        in5Var4.u(wi6.M0(2131744182, null));
        this.o1 = in5Var4;
        in5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, n6f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new gn((View) view2, 0L, 250L, a73Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        io ioVar = new io(false, true, true);
        view2.c = ioVar;
        ioVar.n(0.3f, 250L, a73Var);
        ioVar.w(bm.M(13.0f));
        ioVar.u(-1);
        ioVar.x(bm.o());
        ioVar.setCallback(view2);
        ioVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, n6f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.M();
        tg9 tg9Var = new tg9(activity);
        this.P0 = tg9Var;
        tg9Var.setDelegate(xmbVar);
        tg9 tg9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        tg9Var2.o0 = -1.0f;
        tg9Var2.p0 = z;
        tg9Var2.invalidate();
        this.l0.addView(this.P0, n6f.e(-1, 100, 87));
        this.s.a(this.P0);
        tg9 tg9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        tg9Var3.e(true, f2);
        l61 l61Var = new l61(n83Var, activity, true);
        this.Q0 = l61Var;
        l61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(wi6.M0(2131748457, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, n6f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new omb(this, (byte) 9));
        in5 in5Var5 = new in5(activity, 3);
        in5Var5.q(true);
        in5Var5.u(wi6.M0(2131744192, null));
        in5Var5.h = bm.M(320.0f);
        in5Var5.d = 5000L;
        in5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = in5Var5;
        this.l0.addView(in5Var5, n6f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        eid eidVar = new eid(activity);
        this.W0 = eidVar;
        eidVar.N = false;
        eidVar.setAlpha(0.0f);
        this.l0.addView(this.W0, n6f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new mmb(this, (byte) 8));
        eid eidVar2 = this.W0;
        this.U1 = 0.0f;
        eidVar2.b(false, 0.0f);
        x4a x4aVar = new x4a(activity, i, new gmb(this, (byte) 20));
        this.E0 = x4aVar;
        x4aVar.c = new hmb(this, (byte) 10);
        this.l0.addView(x4aVar, n6f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        umb umbVar = new umb(this, activity);
        this.R0 = umbVar;
        umbVar.setOnSwitchModeListener(new hmb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new hmb(this, (byte) 12));
        this.n0.addView(this.R0, n6f.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(wi6.M0(2131754747, null));
        this.S0.setImageResource(2131232805);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(p0c.d0(553648127, 1, -1));
        this.n0.addView(this.S0, n6f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new omb(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(wi6.M0(2131748459, null));
        this.T0.setImageResource(2131232806);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(p0c.d0(553648127, 1, -1));
        this.n0.addView(this.T0, n6f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new omb(this, (byte) 11));
        en5 en5Var = new en5(activity);
        this.U0 = en5Var;
        this.n0.addView(en5Var, n6f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        en5 en5Var2 = new en5(activity);
        this.V0 = en5Var2;
        en5Var2.a.t(wi6.M0(2131744181, null), false, true);
        en5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, n6f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        l61 l61Var2 = new l61(n83Var, activity, true);
        l61Var2.setRoundRadius(24);
        this.v1 = l61Var2;
        l61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(wi6.M0(2131744167, null), false, true);
        this.v1.setOnClickListener(new omb(this, (byte) 12));
        this.n0.addView(this.v1, n6f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, n6f.e(-1, -1, 119));
        frameLayout5.a(0, 2131231751, wi6.M0(2131754809, null));
        frameLayout5.a(2, 2131232298, wi6.M0(2131754751, null));
        frameLayout5.a(1, 2131232300, wi6.M0(2131754802, null));
        frameLayout5.a(3, 2131231741, wi6.M0(2131751655, null));
        frameLayout5.a(4, 2131232297, wi6.M0(2131754806, null));
        String M0 = wi6.M0(2131745224, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        xw8 xw8Var = new xw8(frameLayout5, activity, M0, true);
        frameLayout5.c = xw8Var;
        xw8Var.setContentDescription(wi6.M0(2131745224, null));
        frameLayout5.addView(frameLayout5.c, n6f.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new hmb(this, (byte) 13));
        this.n0.addView(this.c1, n6f.e(-1, 52, 23));
        kic kicVar = new kic(activity);
        this.q1 = kicVar;
        kicVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, n6f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        zw8 zw8Var = new zw8(activity, i, n83Var);
        this.p1 = zw8Var;
        this.i0.addView(zw8Var, n6f.e(-1, -1, 119));
        m0(false);
    }

    public static xnb D(Activity activity, int i) {
        xnb xnbVar = H2;
        if (xnbVar != null && (xnbVar.b != activity || xnbVar.c != i)) {
            xnbVar.p(false);
            xnbVar = null;
            H2 = null;
        }
        if (xnbVar == null) {
            xnb xnbVar2 = new xnb(activity, i);
            H2 = xnbVar2;
            return xnbVar2;
        }
        return xnbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = o40.e(context, 2131232803);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new gnb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        xnb xnbVar = H2;
        if (xnbVar != null) {
            xnbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        hkb hkbVar = this.L1;
        if (hkbVar != null) {
            return hkbVar.r();
        }
        return 1;
    }

    public final String B() {
        cnb cnbVar = this.C0;
        if (cnbVar != null && cnbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final yt3 C() {
        if (this.O0 == null) {
            yt3 yt3Var = new yt3(this.b);
            this.O0 = yt3Var;
            this.l0.addView(yt3Var, n6f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        cnb cnbVar = this.C0;
        if (cnbVar != null && cnbVar.getCameraSession() != null) {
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
            cd9 cd9Var = new cd9(2131624239, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = cd9Var;
            cd9Var.h = true;
            hkb hkbVar = this.L1;
            if (hkbVar != null && hkbVar.y0) {
                cd9Var.I(35);
                this.i1.L(36);
            } else {
                cd9Var.L(0);
                this.i1.I(0);
            }
            this.i1.a0 = true;
            int u0 = p0c.u0(p0c.D9, this.a);
            this.i1.M(u0, "Sunny");
            this.i1.M(u0, "Path 6");
            this.i1.M(u0, "Path");
            this.i1.M(u0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(p0c.d0(553648127, 1, -1));
            this.j1.setOnClickListener(new omb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, n6f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        bnb bnbVar = this.w1;
        if (bnbVar == null) {
            return;
        }
        this.w2 = null;
        bnbVar.getTopLayout().setAlpha(0.0f);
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
        oy4 oy4Var;
        if (!this.X && (oy4Var = this.N0) != null) {
            if (oy4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xnb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            ijb ijbVar = this.h2;
            if (ijbVar != null) {
                bm.r(ijbVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new ijb(this, runnable, (byte) 8);
            nnb nnbVar = this.Y0;
            nnbVar.setAlpha(0.0f);
            nnbVar.setVisibility(0);
            nnbVar.n(this.L1, this.h2, j);
            nnbVar.q(this.L1, false);
            bm.h3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xnb.L():boolean");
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
        tg9 tg9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            tg9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        onb onbVar = this.d1;
        lnb lnbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            lnbVar.setVisibility(i8);
            onbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        duc ducVar = this.b1;
        nnb nnbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            lnbVar.setVisibility(i5);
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
            nnbVar.setVisibility(i6);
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
            kic kicVar = this.q1;
            kicVar.setAlpha(0.0f);
            kicVar.setVisibility(8);
            ducVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        hj8 hj8Var = this.D1;
        if (i2 == 1) {
            hkb hkbVar = this.L1;
            if (hkbVar == null || !hkbVar.n) {
                t();
                G();
            }
            if (hj8Var != null) {
                hj8Var.setAllowTouch(false);
            }
            nnbVar.x(2, false);
            nnbVar.x(3, false);
            nnbVar.x(4, false);
            nnbVar.x(5, false);
            nnbVar.x(7, false);
            hkb hkbVar2 = this.L1;
            j = 0;
            if (hkbVar2 != null && hkbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            ducVar.setVisibility(i4);
            lnbVar.setAlpha(1.0f);
            lnbVar.setTranslationY(0.0f);
            hkb hkbVar3 = this.L1;
            if (hkbVar3 == null || hkbVar3.J0 == 0) {
                i9 = 0;
            }
            onbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            yt3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            uf3 uf3Var = C.h;
            if (uf3Var != null) {
                bm.r(uf3Var);
            }
            uf3 uf3Var2 = new uf3(C, (byte) 16);
            C.h = uf3Var2;
            bm.h3(uf3Var2, 3500L);
            tg9Var.h();
        }
        this.W1 = false;
        if (hj8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            hj8Var.setAllowTouch(z2);
        }
        if (onbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            onbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            uz6.e0(i10).E(0);
            uz6.e0(i10).Z0(false, true, false, 0);
            uz6.e0(i10).Z0(false, true, false, 2);
            yhb Q1 = pk7.u1(i10).Q1();
            if (Q1.Q == j) {
                Q1.R();
            }
            pk7.u1(i10).Q1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xnb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            knb knbVar = this.i0;
            knbVar.setAlpha(1.0f);
            knbVar.setTranslationX(0.0f);
            knbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        gmb gmbVar = this.y2;
        if (gmbVar != null) {
            gmbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        hkb hkbVar = this.L1;
        if (hkbVar != null) {
            if (hkbVar.n) {
                t();
                G();
                r();
            } else if (hkbVar.u) {
                if (hkbVar.K) {
                    this.Y0.t(hkbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        kl9 kl9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new gmb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        onb onbVar = this.d1;
        if (onbVar != null) {
            onbVar.f.v();
        }
        tg9 tg9Var = this.P0;
        if (tg9Var != null) {
            tg9Var.h();
        }
        zw8 zw8Var = this.p1;
        if (zw8Var != null) {
            yhb Q1 = pk7.u1(zw8Var.a).Q1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) Q1.i.f(znc.h(Q1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            zw8Var.b = Q1.b.m() + i + 1;
            zw8Var.c.invalidate();
        }
        bnb bnbVar = this.w1;
        if (bnbVar != null && (kl9Var = bnbVar.p0.d) != null) {
            kl9Var.postRunnable(kl9Var.x);
        }
        nnb nnbVar = this.Y0;
        if (nnbVar != null) {
            nnbVar.x(0, false);
        }
        du3 du3Var = pk7.u1(this.c).Q1().w;
        if (!du3Var.c && !du3Var.d) {
            du3Var.d = true;
            zt3 zt3Var = new zt3(du3Var, (byte) 1);
            en7 a0 = en7.a0(du3Var.a);
            a0.a.b(new vh7((Object) a0, false, (Object) zt3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        bnb bnbVar;
        inb inbVar;
        jnb jnbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        bnb bnbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (bnbVar2 = this.w1) != null) {
            bnbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (bnbVar = this.w1) != null) {
            bnbVar.E0.setLayerType(0, null);
        }
        hj8 hj8Var = this.D1;
        if (hj8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            hj8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            inb inbVar2 = this.s1;
            if (inbVar2 != null) {
                inbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (inbVar = this.s1) != null) {
            inbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            inb inbVar3 = this.s1;
            inbVar3.y = null;
            y53 y53Var = inbVar3.f;
            y53Var.M = null;
            y53Var.d = null;
            y53Var.K = false;
            inbVar3.d.setVisibility(8);
            inbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            jnb jnbVar2 = this.t1;
            if (jnbVar2 != null) {
                jnbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (jnbVar = this.t1) != null) {
            jnbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            jnb jnbVar3 = this.t1;
            jnbVar3.b = null;
            y53 y53Var2 = jnbVar3.h;
            y53Var2.M = null;
            y53Var2.d = null;
            y53Var2.K = false;
            jnbVar3.e.setVisibility(8);
            jnbVar3.setVisibility(8);
        }
    }

    public final void R(snb snbVar) {
        uy n;
        wnb wnbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (pk7.u1(i).y2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wnbVar = this.n) != null && wnbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.w3(windowManager, wnbVar, layoutParams);
            windowManager.addView(wnbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = pk7.u1(i).Q1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (snbVar != null) {
            this.G = snbVar;
            this.K = snbVar.a;
            rectF.set(snbVar.c);
            this.H = snbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        qnb qnbVar = this.r;
        qnbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        qnbVar.setTranslationX(0.0f);
        qnbVar.setTranslationY(0.0f);
        qnbVar.b(0.0f);
        qnbVar.setScaleX(1.0f);
        qnbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.i2(this.b);
        e(1.0f, true, new gmb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(rnb rnbVar, hkb hkbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (pk7.u1(i2).y2()) {
            i5.b(i2);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.w3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = hkbVar;
        this.P1 = hkbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (rnbVar != null) {
            this.G = rnbVar;
            this.K = rnbVar.a;
            rectF.set(rnbVar.c);
            this.H = rnbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        qnb qnbVar = this.r;
        qnbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        qnbVar.setTranslationX(0.0f);
        qnbVar.setTranslationY(0.0f);
        qnbVar.b(0.0f);
        qnbVar.setScaleX(1.0f);
        qnbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.i2(this.b);
        hkb hkbVar2 = this.L1;
        if (hkbVar2 != null) {
            this.d1.setText(hkbVar2.C0);
        }
        K(new gmb(this, (byte) 2), j);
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
        g16 g16Var;
        nnb nnbVar = this.Y0;
        if (nnbVar != null) {
            nnbVar.x(4, true);
        }
        onb onbVar = this.d1;
        if (onbVar != null && (g16Var = onbVar.V0) != null) {
            g16Var.v();
            onbVar.V0 = null;
        }
        lv8 lv8Var = new lv8((e) new dnb(this, (byte) 1), 14, false);
        lv8Var.setOnDismissListener(new qmb(this, (byte) 1));
        lv8Var.show();
    }

    public final void U(rnb rnbVar, hkb hkbVar) {
        int i;
        boolean z;
        int i2;
        uy n;
        wnb wnbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (pk7.u1(i3).y2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (wnbVar = this.n) != null && wnbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.w3(windowManager, wnbVar, layoutParams);
            windowManager.addView(wnbVar, layoutParams);
            g0();
        }
        this.L1 = hkbVar;
        dmb.a(i3, hkbVar);
        hkb hkbVar2 = this.L1;
        if (hkbVar2 != null && hkbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (hkbVar2 != null && hkbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = pk7.u1(i3).Q1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (rnbVar != null) {
            this.G = rnbVar;
            this.K = rnbVar.a;
            rectF.set(rnbVar.c);
            this.H = rnbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        qnb qnbVar = this.r;
        qnbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        qnbVar.setTranslationX(0.0f);
        qnbVar.setTranslationY(0.0f);
        qnbVar.b(0.0f);
        qnbVar.setScaleX(1.0f);
        qnbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.i2(this.b);
        hkb hkbVar3 = this.L1;
        if (hkbVar3 != null) {
            this.d1.setText(hkbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new gmb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        ml9 ml9Var = this.x1;
        if (ml9Var != null) {
            ml9Var.bringToFront();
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
        kic kicVar = this.q1;
        if (kicVar != null) {
            kicVar.bringToFront();
        }
        hj8 hj8Var = this.D1;
        if (hj8Var != null) {
            hj8Var.bringToFront();
        }
        zi8 zi8Var = this.F1;
        if (zi8Var != null) {
            zi8Var.bringToFront();
        }
        bj8 bj8Var = this.G1;
        if (bj8Var != null) {
            bj8Var.bringToFront();
        }
        zw8 zw8Var = this.p1;
        if (zw8Var != null) {
            zw8Var.bringToFront();
        }
        hd1 hd1Var = this.r1;
        if (hd1Var != null) {
            hd1Var.bringToFront();
        }
    }

    public final void W(hkb hkbVar, boolean z) {
        File file;
        View view;
        float f;
        hkb hkbVar2;
        boolean z2;
        int i;
        if (hkbVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = hkbVar.O0;
            } else {
                file = hkbVar.N0;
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
            bsc textureView = this.Y0.getTextureView();
            if (hkbVar.K && !hkbVar.u && textureView != null) {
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
            File file2 = hkbVar.Q0;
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
                    zf4.g(e, true);
                }
            }
            File file3 = hkbVar.P0;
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
                    zf4.g(e2, true);
                }
            }
            bnb bnbVar = this.w1;
            if (bnbVar != null && bnbVar.s0 != null) {
                canvas.save();
                canvas.scale(f, f);
                bnb bnbVar2 = this.w1;
                bnbVar2.j0 = true;
                h78 h78Var = bnbVar2.s0;
                h78Var.a = true;
                h78Var.draw(canvas);
                bnb bnbVar3 = this.w1;
                bnbVar3.s0.a = false;
                bnbVar3.j0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = hkb.w(this.c, "jpg");
            if (z) {
                hkbVar2 = hkbVar;
                z2 = z;
                Utilities.g.b(new oi7(this, createBitmap, z2, w, hkbVar2, (byte) 23));
            } else {
                hkbVar2 = hkbVar;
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
                    zf4.g(e3, true);
                }
            }
            if (!z2) {
                hkbVar2.N0 = w;
            }
            hkbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        uy n;
        int size;
        char c;
        View[] viewPages;
        flc[] flcVarArr;
        bmb bmbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (bmbVar != null) {
            bmbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        cy0 cy0Var = cy0.APP_ERROR;
        if (z) {
            it3 it3Var = this.f1;
            it3Var.getClass();
            it3Var.c(wi6.N0("VideoConvertFail"));
            cy0Var.a();
            xw8 xw8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            bm.E3(i, xw8Var, null);
            return;
        }
        onb onbVar = this.d1;
        if (onbVar != null && onbVar.o()) {
            cy0Var.a();
            jo joVar = onbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.E3(i2, joVar, null);
            onbVar.e();
            return;
        }
        hkb hkbVar = this.L1;
        int i3 = this.c;
        if ((hkbVar == null || (!hkbVar.g && hkbVar.J0 == 0)) && (n = pk7.u1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = pk7.u1(i3).o5();
        n83 n83Var = this.a;
        char c2 = 1;
        if (onbVar != null && !this.L1.D0) {
            CharSequence text = onbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((hzb[]) spannable.getSpans(0, text.length(), hzb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new j41(this.n, n83Var).Q(2131624345, 36, bm.R2(wi6.M0(2131744059, null), p0c.Rc, 0, new rmb(this, (byte) 1), n83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    bm.E3(i4, onbVar, null);
                    return;
                }
            }
        }
        hkb hkbVar2 = this.L1;
        if (!hkbVar2.g && hkbVar2.J0 == 0) {
            if (this.O != 0) {
                hkbVar2.v0 = pk7.u1(i3).l1(this.O);
            }
            nnb nnbVar = this.Y0;
            nnbVar.x(3, true);
            bmb bmbVar2 = new bmb(this.b, this.L1.I0, n83Var);
            bmbVar2.N0(this.L1.E0);
            bmbVar2.M0(this.L1.v0);
            bmbVar2.v1 = this.N;
            bmbVar2.K1 = new hmb(this, (byte) 15);
            bmbVar2.A0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            bmbVar2.J0(size);
            bmbVar2.H0(false);
            CharSequence text2 = onbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (flc flcVar : (flc[]) ((Spanned) text2).getSpans(0, text2.length(), flc.class)) {
                    if (flcVar != null) {
                        try {
                            TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(Long.parseLong(flcVar.getURL())));
                            if (Z1 != null && !moc.D(Z1) && moc.p(Z1) != null && !arrayList2.contains(Z1)) {
                                arrayList2.add(moc.p(Z1));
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
                            TLObject e2 = pk7.u1(i3).e2(charSequence);
                            if (e2 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) e2;
                                if (!user.bot && !moc.D(user) && user.id != 777000 && !moc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject e22 = pk7.u1(i3).e2(charSequence2);
                    if (e22 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) e22;
                        if (!user2.bot && !moc.D(user2) && user2.id != 777000 && !moc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            bmbVar2.I1 = arrayList2;
            bmbVar2.M1 = new hmb(this, (byte) 16);
            bmbVar2.N1 = new hmb(this, (byte) 17);
            bmbVar2.J1 = new mmb(this, (byte) 11);
            this.r0 = bmbVar2;
            hkb hkbVar3 = this.L1;
            if (hkbVar3.K) {
                if (nnbVar != null && !hkbVar3.f0 && this.g0 != 2) {
                    hkbVar3.e0 = nnbVar.getCurrentPosition();
                    cqc hmbVar = new hmb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = nnbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    nnbVar.g(hmbVar, viewArr);
                }
                bmb bmbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                gmb gmbVar = new gmb(this, (byte) 27);
                if (bitmap != null) {
                    bmbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                bmbVar3.R1 = bitmapDrawable;
                bmbVar3.S1 = gmbVar;
                ks1 ks1Var = bmbVar3.h1;
                if (ks1Var != null) {
                    for (View view3 : ks1Var.getViewPages()) {
                        if (view3 instanceof vlb) {
                            vlb vlbVar = (vlb) view3;
                            vlbVar.h(false);
                            vlbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new qmb(this, (byte) 0));
            this.r0.show();
            return;
        }
        hkbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(tnb tnbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (tnbVar != null) {
            this.G = tnbVar;
            this.K = tnbVar.a;
            rectF.set(tnbVar.c);
            this.H = tnbVar.b;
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
                    Drawable mutate = activity.getResources().getDrawable(2131232803).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    jp2 jp2Var = new jp2(new ColorDrawable(-14540254), mutate);
                    int M = bm.M(64.0f);
                    int M2 = bm.M(64.0f);
                    jp2Var.e = M;
                    jp2Var.f = M2;
                    this.B0.setCameraThumb(jp2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = p0c.F5;
                        alertDialog$Builder.l(2131624121, 72, p0c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder W2 = bm.W2(wi6.M0(2131746901, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = W2;
                        alertDialog$Builder.j(wi6.M0(2131746893, null), new mmb(this, (byte) 5));
                        alertDialog$Builder.g(wi6.M0(2131751728, null), null);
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
                    CameraController.getInstance().initCamera(new gmb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = wy4.a().c;
        smb smbVar = this.A2;
        if (!arrayList.contains(smbVar)) {
            arrayList.add(smbVar);
        }
        int i = this.c;
        xw7.f(i).a(this, xw7.G5);
        xw7.f(i).a(this, xw7.e3);
    }

    public final void b0(Runnable runnable) {
        cnb cnbVar = this.C0;
        if (cnbVar != null && cnbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new djb(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 5));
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
        qnb qnbVar = this.r;
        float f = qnbVar.a;
        float f2 = qnbVar.b;
        qnbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new gz1(this, f, f2, (byte) 9));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(a73.h);
        this.k2.addListener(new zmb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new anb(this, (byte) 1)).setListener(new nx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(a73.h).start();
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
        yt3 yt3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            oy4 oy4Var = this.N0;
            if (oy4Var == null) {
                if (z) {
                    s(false);
                }
                oy4Var = this.N0;
                if (oy4Var == null) {
                    return;
                }
            }
            if (oy4Var.V) {
                this.r2 = new imb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            l1b l1bVar = this.p2;
            if (l1bVar != null) {
                l1bVar.d();
                this.p2 = null;
            }
            oy4 oy4Var2 = this.N0;
            if (oy4Var2 == null) {
                if (z) {
                    s(false);
                }
                oy4Var2 = this.N0;
                if (oy4Var2 == null) {
                    return;
                }
            }
            oy4Var2.L = false;
            if (z && (yt3Var = this.O0) != null) {
                yt3Var.a(false);
            }
            int i2 = 4;
            qnb qnbVar = this.r;
            if (qnbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                qnbVar.setImportantForAccessibility(i);
            }
            oy4 oy4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            oy4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            wnb wnbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (wnbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            }
            wnbVar.getHeight();
            oy4 oy4Var4 = this.N0;
            oy4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                l1b l1bVar2 = new l1b(oy4Var4, l1b.p, height);
                this.p2 = l1bVar2;
                l1bVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new l32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new nmb(this, (byte) 0));
                this.o2.addListener(new zmb(this, (byte) 1));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(a73.h);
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
            zf4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xnb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        qnb qnbVar = this.r;
        if (z) {
            this.Q.d();
            xw7.e().k(xw7.l1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new nmb(this, (byte) 5));
            this.F.addListener(new ko4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(a73.h);
            } else if (f <= 0.0f && qnbVar.a >= bm.M(20.0f)) {
                if (f < 0.0f && this.P) {
                    this.F.setDuration(200L);
                    this.F.setInterpolator(a73.h);
                    this.P = false;
                } else {
                    this.F.setDuration(400L);
                    this.F.setInterpolator(a73.h);
                }
            } else {
                this.F.setDuration(300L);
                this.F.setInterpolator(new sb4((byte) 1));
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        qnbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        p6c p6cVar = this.F0;
        p6cVar.clearAnimation();
        cnb cnbVar = this.C0;
        if ((cnbVar != null && cnbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(p6cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    p6cVar.setContentDescription(wi6.M0(2131754911, null));
                    i = 2131231763;
                }
            } else {
                str.equals("off");
            }
            p6cVar.setContentDescription(wi6.M0(2131754910, null));
            i = 2131231764;
        } else {
            if (str.equals("on")) {
                p6cVar.setContentDescription(wi6.M0(2131754909, null));
                i = 2131231765;
            }
            p6cVar.setContentDescription(wi6.M0(2131754910, null));
            i = 2131231764;
        }
        if (p6cVar.n != i) {
            p6cVar.n = i;
            ValueAnimator valueAnimator = p6cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                p6cVar.r = null;
            }
            p6cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(p6cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        on2 on2Var;
        if (z) {
            in5 in5Var = this.m1;
            if (in5Var != null) {
                in5Var.f(true);
            }
            in5 in5Var2 = this.n1;
            if (in5Var2 != null) {
                in5Var2.f(true);
            }
            in5 in5Var3 = this.l1;
            if (in5Var3 != null) {
                in5Var3.f(true);
            }
            in5 in5Var4 = this.X0;
            if (in5Var4 != null) {
                in5Var4.f(true);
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
        if (z && (on2Var = this.J0) != null && on2Var.e) {
            on2Var.a(false, z2);
        }
        m0(z2);
        umb umbVar = this.R0;
        en5 en5Var = this.V0;
        en5 en5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(en5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(en5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(en5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(en5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(umbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = bm.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(umbVar, property2, f5));
            this.a2.setDuration(260L);
            this.a2.setInterpolator(a73.h);
            this.a2.start();
            return;
        }
        if (z && this.g0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        en5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = bm.M(16.0f);
        }
        en5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        en5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(16.0f);
        }
        en5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        umbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = bm.M(16.0f);
        }
        umbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        cd9 cd9Var = this.g1;
        if (cd9Var == null) {
            cd9 cd9Var2 = new cd9(2131624091, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = cd9Var2;
            cd9Var2.G *= 1.5f;
            cd9Var = cd9Var2;
        }
        this.h1.setAnimation(cd9Var);
        cd9 cd9Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            cd9Var3.J(i, false, false);
        } else if (z) {
            if (cd9Var3.b0 > 20) {
                cd9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
        } else {
            int i2 = cd9Var3.b0;
            if (i2 != 0 && i2 < 43) {
                cd9Var3.L(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        hkb hkbVar;
        Runnable runnable2;
        nnb nnbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        jj8 jj8Var = this.C1;
        if (jj8Var != null && (hkbVar = this.L1) != null) {
            hkbVar.j |= jj8Var.a();
            hkb hkbVar2 = this.L1;
            jj8 jj8Var2 = this.C1;
            File file = hkbVar2.Z0;
            if (file != null) {
                file.delete();
                hkbVar2.Z0 = null;
            }
            zv6 savedFilterState = jj8Var2.getSavedFilterState();
            hkbVar2.a1 = savedFilterState;
            if (!hkbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = jj8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = hkbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, hkbVar2.k0 / 2.0f, hkbVar2.l0 / 2.0f);
                        matrix.postRotate(-hkbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        hkbVar2.n0.preScale(hkbVar2.k0 / createBitmap.getWidth(), hkbVar2.l0 / createBitmap.getHeight());
                        hkbVar2.k0 = createBitmap.getWidth();
                        hkbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = hkbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            hkbVar2.Z0.delete();
                        }
                        String k = hkb.k(hkbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = hkbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        hkbVar2.Z0 = hkb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(hkbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new sj7(hkbVar2, createBitmap, z, runnable2, (byte) 17));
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
                hkb hkbVar3 = this.L1;
                if (!hkbVar3.K && (nnbVar = this.Y0) != null) {
                    nnbVar.set(hkbVar3);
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
            knb knbVar = this.i0;
            if (knbVar.getMeasuredWidth() > 0 && knbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, knbVar.getMeasuredWidth() / 2.0f, knbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(knbVar.getMeasuredWidth() / knbVar.getMeasuredHeight(), knbVar.getMeasuredHeight() / knbVar.getMeasuredWidth(), knbVar.getMeasuredWidth() / 2.0f, knbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / knbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / knbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(knbVar.getMeasuredWidth() / this.L1.i0, knbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        qb6 qb6Var = new qb6(uyVar.b(), this.c, null, this.b, new dnb(this, (byte) 0));
        qb6Var.O1 = A();
        qb6Var.setOnDismissListener(new mx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        qb6Var.show();
    }

    public final void i() {
        cg8 cg8Var;
        if (this.K) {
            knb knbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(knbVar.getLeft(), knbVar.getTop(), knbVar.getMeasuredWidth(), knbVar.getMeasuredHeight());
            qnb qnbVar = this.r;
            rectF.offset(qnbVar.getX(), qnbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Z1(f, rectF2, rectF, rectF3);
            knbVar.setAlpha(this.J);
            knbVar.setTranslationX((rectF3.left - knbVar.getLeft()) - qnbVar.getX());
            knbVar.setTranslationY((rectF3.top - knbVar.getTop()) - qnbVar.getY());
            tnb tnbVar = this.G;
            if (tnbVar != null && (cg8Var = tnbVar.f) != null) {
                cg8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            knbVar.setScaleX(rectF3.width() / knbVar.getMeasuredWidth());
            knbVar.setScaleY(rectF3.height() / knbVar.getMeasuredHeight());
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
            muc mucVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = mucVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(a73.h).withEndAction(new imb(this, z, (byte) 2)).start();
                return;
            }
            mucVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xnb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        eid eidVar = this.W0;
        if (eidVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            gmb gmbVar = new gmb(this, (byte) 29);
            this.f2 = gmbVar;
            bm.h3(gmbVar, 2000L);
        } else if (eidVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            eidVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                eidVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(eidVar, property, f));
            this.g2.addListener(new uma((byte) 4, this, z));
            this.g2.start();
            if (z) {
                rmb rmbVar = new rmb(this, (byte) 0);
                this.f2 = rmbVar;
                bm.h3(rmbVar, 2000L);
            }
        }
    }

    public final void k() {
        hkb hkbVar;
        boolean z;
        if (this.w1 != null && (hkbVar = this.L1) != null && hkbVar.u) {
            File file = hkbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                hkbVar = this.L1;
                hkbVar.W0 = null;
            }
            hkbVar.W0 = hkb.w(this.c, "webp");
            bnb bnbVar = this.w1;
            hkb hkbVar2 = this.L1;
            ArrayList arrayList = hkbVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = bnbVar.k0(arrayList, false, false, true, z, hkbVar2);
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
                zf4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    zf4.g(e3, true);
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
        bmb bmbVar = this.r0;
        if (bmbVar != null) {
            bmbVar.dismiss();
            this.r0 = null;
        }
        bmb bmbVar2 = new bmb(this.b, 86400, this.a);
        bmbVar2.L0();
        bmbVar2.N0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = pk7.u1(this.c).l1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        bmbVar2.M0(inputPeer);
        bmbVar2.v1 = this.N;
        bmbVar2.K1 = new hmb(this, (byte) 19);
        bmbVar2.A0(false);
        bmbVar2.J0(1);
        bmbVar2.H0(false);
        bmbVar2.M1 = new hmb(this, (byte) 20);
        bmbVar2.J1 = new mmb(this, (byte) 12);
        this.r0 = bmbVar2;
        bmbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xnb.l0(int, boolean, boolean):void");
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
        i96 i96Var = this.E;
        if (i96Var != null) {
            i96Var.b(!z);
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
        cnb cnbVar;
        byte b = this.g0;
        on2 on2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !on2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        mnb mnbVar = this.B0;
        boolean i = mnbVar.i();
        pn2 pn2Var = this.H0;
        pn2Var.setSelected(i);
        if (on2Var != null && on2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.o0, z3, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && this.Z1 != null && !on2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.F0, z4, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (cnbVar = this.C0) != null && cnbVar.a && !on2Var.e && !mnbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.G0, z5, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && !on2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(pn2Var, z6, z);
        c0(this.I0, on2Var.e, z);
        if (mnbVar.i()) {
            f = mnbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = on2Var.e;
        in5 in5Var = this.o1;
        if (z9) {
            in5Var.x();
        } else {
            in5Var.f(true);
        }
        f(this.b2, z);
        if (this.P1 == -1 && this.g0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        bm.T3(this.T0, z7, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z8 = true;
        }
        bm.T3(this.S0, z8, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = pk7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = pk7.e1().getFloat("frontflash_warmth", 0.9f);
            no4 no4Var = this.s;
            no4Var.o = f;
            no4Var.n = no4.f(f);
            no4Var.g();
            no4Var.p = pk7.e1().getFloat("frontflash_intensity", 1.0f);
            no4Var.i();
        }
    }

    public final void n0() {
        p6c p6cVar = this.I0;
        p6cVar.setTranslationX(-0.0f);
        float alpha = (p6cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        q6c q6cVar = this.G0;
        q6cVar.setTranslationX(-alpha);
        float alpha2 = (q6cVar.getAlpha() * bm.M(46.0f)) + alpha;
        pn2 pn2Var = this.H0;
        pn2Var.setTranslationX(-alpha2);
        float alpha3 = (pn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        p6c p6cVar2 = this.F0;
        p6cVar2.setTranslationX(-alpha3);
        float alpha4 = p6cVar2.getAlpha();
        lo4 lo4Var = this.o0;
        lo4Var.setTranslationX(0.0f);
        float alpha5 = lo4Var.getAlpha();
        float M = (alpha4 * bm.M(46.0f)) + alpha3 + bm.M(8.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((alpha5 * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) M, 0);
        exVar.invalidate();
    }

    public final void o() {
        cnb cnbVar = this.C0;
        boolean z = false;
        if (cnbVar != null && cnbVar.getTextureView() != null) {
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
        cd9 cd9Var = this.i1;
        if (cd9Var != null) {
            int[] iArr = cd9Var.e;
            hkb hkbVar = this.L1;
            int i2 = 0;
            if (z) {
                if (hkbVar != null && hkbVar.y0) {
                    i2 = iArr[0];
                }
                cd9Var.L(i2);
                cd9 cd9Var2 = this.i1;
                if (cd9Var2 != null) {
                    cd9Var2.start();
                    return;
                }
                return;
            }
            if (hkbVar != null && hkbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            cd9Var.J(i, false, true);
            this.i1.L(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            bmb bmbVar = this.r0;
            if (bmbVar != null) {
                bmbVar.dismiss();
                this.r0 = null;
            }
            hkb hkbVar = this.L1;
            long j = 0;
            if (hkbVar != null && !hkbVar.h) {
                if ((this.w && hkbVar.g) || hkbVar.b != 0) {
                    hkbVar.j = false;
                }
                hkbVar.i(false);
            }
            this.L1 = null;
            zpc zpcVar = this.S;
            nnb nnbVar = this.Y0;
            if (zpcVar != null && nnbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                ctc ctcVar = nnbVar.E;
                if (ctcVar != null) {
                    ctcVar.f0();
                    nnbVar.E.l0();
                    nnbVar.E = null;
                }
                ctc ctcVar2 = nnbVar.y;
                if (ctcVar2 != null) {
                    j = ctcVar2.S();
                    nnbVar.y.f0();
                    nnbVar.y.l0();
                    nnbVar.y = null;
                }
                ctc ctcVar3 = nnbVar.e;
                if (ctcVar3 != null) {
                    j = ctcVar3.S();
                    nnbVar.e.f0();
                    nnbVar.e.l0();
                    nnbVar.e = null;
                }
                zpcVar.a(Long.valueOf(j), new imb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (nnbVar != null && !z) {
                nnbVar.set(null);
            }
            e(0.0f, z, new gmb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            wy4.a().c(this.A2);
            int i = this.c;
            xw7.f(i).n(this, xw7.G5);
            xw7.f(i).n(this, xw7.e3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        gmb gmbVar = new gmb(this, (byte) 3);
        bnb bnbVar = this.w1;
        hkb hkbVar = this.L1;
        if (bnbVar != null && hkbVar != null) {
            hkbVar.f();
            boolean l0 = bnbVar.l0();
            boolean z = bnbVar.p0.getPainting().E;
            Utilities.g.b(new yga(this, bnbVar, hkbVar.i0, hkbVar.j0, hkbVar, z, l0, gmbVar, (byte) 1));
            return;
        }
        gmbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new cnb(this, activity, pk7.e1().getBoolean("stories_camera", false));
            tg9 tg9Var = this.P0;
            float f = 0.0f;
            if (tg9Var != null) {
                tg9Var.h0 = 0.0f;
                tg9Var.i0.f(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new mmb(this, (byte) 0));
            q6c q6cVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(q6cVar, z, true);
            pn2 pn2Var = this.H0;
            if (!this.C0.a) {
                f = bm.M(46.0f);
            }
            pn2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (pk7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.x();
                pk7.e1().edit().putInt("storyhint2", pk7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!cv3.g0(this.C0.getContext()) || !pk7.e1().getBoolean("dualcam", cv3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && pk7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.x();
            }
            rd1 rd1Var = this.D0;
            if (rd1Var == null) {
                rd1Var = new rd1(activity, new hmb(this, (byte) 4));
                this.D0 = rd1Var;
            }
            rd1Var.a(this.C0);
            x4a x4aVar = this.E0;
            if (x4aVar != null) {
                mnb mnbVar = this.B0;
                Object blurRenderNode = mnbVar.getBlurRenderNode();
                x4aVar.G = mnbVar;
                x4aVar.H = blurRenderNode;
                x4aVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        cnb cnbVar;
        if ((this.Q1 || this.R1) && (cnbVar = this.C0) != null && cnbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        hkb hkbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (hkbVar = this.L1) != null) {
            boolean z = hkbVar.K;
            nnb nnbVar = this.Y0;
            zv6 zv6Var = null;
            if (!z) {
                if (hkbVar.Z0 == null) {
                    q = nnbVar.getPhotoBitmap();
                } else {
                    mmb mmbVar = new mmb(this, (byte) 4);
                    Point point = bm.q;
                    q = hkb.q(mmbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                bsc textureView = nnbVar.getTextureView();
                int orientation = nnbVar.getOrientation();
                hkb hkbVar2 = this.L1;
                if (hkbVar2 != null) {
                    zv6Var = hkbVar2.a1;
                }
                jj8 jj8Var = new jj8(this.b, textureView, bitmap, null, orientation, zv6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = jj8Var;
                this.r.addView(jj8Var);
                hj8 hj8Var = this.D1;
                if (hj8Var != null) {
                    hj8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                nnbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                zi8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                knb knbVar = this.i0;
                if (blurControl != null) {
                    knbVar.addView(blurControl);
                }
                bj8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    knbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new omb(this, (byte) 0));
                this.C1.getCancelTextView().setOnClickListener(new omb(this, (byte) 1));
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
        oy4 oy4Var = this.N0;
        mnb mnbVar = this.B0;
        if (oy4Var != null) {
            if (mnbVar != null && mnbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            oy4 oy4Var2 = this.N0;
            if (z3 != oy4Var2.Q) {
                oy4Var = oy4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (oy4Var != null) {
            v();
        }
        mv6 mv6Var = this.n2;
        boolean z4 = !z;
        if (mnbVar != null && mnbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        oy4 oy4Var3 = new oy4(this, this.c, this.b, this.a, mv6Var, z, z4, z2);
        this.N0 = oy4Var3;
        oy4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(mnbVar.i());
        this.N0.setMaxCount(Math.min(10, kn2.b() - mnbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new gmb(this, (byte) 16));
        this.N0.setOnSelectListener(new xq2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new to6(this, (byte) 2));
        bc6 bc6Var = this.m2;
        if (bc6Var != null) {
            r32 r32Var = this.N0.e;
            r32Var.B = bc6Var;
            r32Var.k0();
        }
        this.n.addView(this.N0, n6f.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xnb.t():void");
    }

    public final void u(boolean z) {
        rd1 rd1Var = this.D0;
        if (rd1Var != null) {
            rd1Var.f = null;
            Utilities.e.a((n99) rd1Var.h);
            this.D0 = null;
            mnb mnbVar = this.B0;
            if (mnbVar != null) {
                mnbVar.c.b(null);
            }
        }
        x4a x4aVar = this.E0;
        if (x4aVar != null) {
            x4aVar.G = null;
            x4aVar.H = null;
            x4aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new gmb(this, (byte) 9));
                return;
            }
            b0(new gmb(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.F2(this.C0);
            mnb mnbVar2 = this.B0;
            if (mnbVar2 != null) {
                mnbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        oy4 oy4Var = this.N0;
        if (oy4Var == null) {
            return;
        }
        this.n.removeView(oy4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        l1b l1bVar = this.p2;
        if (l1bVar != null) {
            l1bVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        jj8 jj8Var = this.C1;
        if (jj8Var == null) {
            return;
        }
        jj8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        knb knbVar = this.i0;
        if (textureView != null) {
            knbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        zi8 zi8Var = this.F1;
        if (zi8Var != null) {
            knbVar.removeView(zi8Var);
            this.F1 = null;
        }
        bj8 bj8Var = this.G1;
        if (bj8Var != null) {
            knbVar.removeView(bj8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        bnb bnbVar = this.w1;
        if (bnbVar != null) {
            bnbVar.s0.removeAllViews();
            bnb bnbVar2 = this.w1;
            qd1 qd1Var = bnbVar2.N1;
            if (qd1Var != null) {
                qd1Var.b.e();
                rd1 rd1Var = qd1Var.c;
                if (rd1Var != null) {
                    rd1Var.e();
                    qd1Var.c = null;
                }
            }
            bnbVar2.p0.h();
            bnbVar2.s0.setVisibility(8);
            bnbVar2.r0.setVisibility(8);
            bnbVar2.f0.postRunnable(new ft6((byte) 11));
            a78 a78Var = bnbVar2.R1;
            if (a78Var != null) {
                a78Var.dismiss();
            }
            dp2 dp2Var = bnbVar2.w1;
            if (dp2Var != null) {
                dp2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            ml9 ml9Var = this.x1;
            knb knbVar = this.i0;
            if (ml9Var != null) {
                knbVar.removeView(ml9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                knbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                knbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                knbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                knbVar.removeView(view4);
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
        return this.b.getResources().getDrawable(2131231500);
    }
}
