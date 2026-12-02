package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.Pair;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.PhotoViewer;
public class yc2 extends tf0 implements l3a, nq5, qr3, nrb, kr7, y94, pn5, gx5 {
    public static final float[] Jd = new float[8];
    public static TextPaint Kd;
    public static TextPaint Ld;
    public int A0;
    public long A1;
    public int A2;
    public StaticLayout A3;
    public CharacterStyle A4;
    public TLRPC.Message A5;
    public float A6;
    public final ImageReceiver A7;
    public jj8 A8;
    public StaticLayout A9;
    public Object Aa;
    public k44 Ab;
    public Drawable Ac;
    private final Path Ad;
    public boolean B0;
    public boolean B1;
    public int B2;
    public long B3;
    private Path B4;
    public boolean B5;
    public long B6;
    public final bc0 B7;
    public boolean B8;
    public int B9;
    public long Ba;
    public boolean Bb;
    public final AtomicReference Bc;
    public ColorFilter[] Bd;
    public boolean C0;
    public boolean C1;
    public int C2;
    public int C3;
    public boolean C4;
    public int C5;
    public boolean C6;
    public boolean C7;
    public boolean C8;
    private Path C9;
    public String Ca;
    public final nc2 Cb;
    public long Cc;
    public int[] Cd;
    public final Rect D0;
    public byte D1;
    public int D2;
    public upb D3;
    public final oc2 D4;
    public int D5;
    public boolean D6;
    public boolean D7;
    public boolean D8;
    public final StaticLayout[] D9;
    public tl Da;
    public int Db;
    public int Dc;
    public Paint Dd;
    public final qm0 E;
    public int E0;
    public float E1;
    public boolean E2;
    public upb E3;
    public final s3a E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public boolean E8;
    public int E9;
    public tl Ea;
    public int Eb;
    public int Ec;
    public float Ed;
    public boolean F;
    public int F0;
    public boolean F1;
    public boolean F2;
    public upb F3;
    public final u7 F4;
    public boolean F5;
    public boolean F6;
    public final ImageReceiver F7;
    public int F8;
    public boolean F9;
    public TLRPC.User Fa;
    public float Fb;
    public int Fc;
    public float Fd;
    public boolean G;
    public int G0;
    public byte G1;
    public boolean G2;
    public boolean G3;
    public int G4;
    public float G5;
    public boolean G6;
    public int G7;
    public int G8;
    public float G9;
    public TLRPC.User Ga;
    public boolean Gb;
    public int Gc;
    public int Gd;
    public boolean H;
    public int H0;
    public float H1;
    public h51 H2;
    public boolean H3;
    public int H4;
    public boolean H5;
    public boolean H6;
    public Drawable[] H7;
    public int H8;
    public int H9;
    public TLRPC.Chat Ha;
    public ValueAnimator Hb;
    public float Hc;
    public int Hd;
    public boolean I;
    public int I0;
    public int I1;
    public int I2;
    public boolean I3;
    public boolean I4;
    public final ArrayList I5;
    public boolean I6;
    public int[] I7;
    public final Rect I8;
    public int I9;
    public String Ia;
    public byte Ib;
    public float Ic;
    public TL_stars.StarGift Id;
    public boolean J;
    public boolean J0;
    public int J1;
    public final Drawable[] J2;
    public boolean J3;
    public hc2 J4;
    public lc2 J5;
    public int J6;
    public Drawable J7;
    public final RectF J8;
    public final float[] J9;
    public String Ja;
    public final nc2 Jb;
    public y40 Jc;
    public boolean K;
    public boolean K0;
    public long K1;
    public final wc2[] K2;
    public int K3;
    public ic2 K4;
    public int K5;
    public boolean K6;
    public Drawable K7;
    private final Path K8;
    public float K9;
    public boolean Ka;
    public final SparseArray Kb;
    public sda Kc;
    public u77 L;
    public int L0;
    public long L1;
    public final int[] L2;
    public int L3;
    public StaticLayout L4;
    public boolean L5;
    public y67 L6;
    public int L7;
    public final float[] L8;
    public float L9;
    public boolean La;
    public boolean Lb;
    public boolean Lc;
    public r77 M;
    public int M0;
    public byte M1;
    public final RectF M2;
    public int M3;
    public double M4;
    public boolean M5;
    public y67 M6;
    public boolean M7;
    public lm M8;
    public StaticLayout M9;
    public boolean Ma;
    public boolean Mb;
    public boolean Mc;
    public boolean N;
    public float N0;
    public TLRPC.Document N1;
    public final int[] N2;
    public int N3;
    public int N4;
    public int N5;
    public int N6;
    public boolean N7;
    public j96 N8;
    public int N9;
    public cm Na;
    public float Nb;
    public gm7 Nc;
    public final p99 O;
    public boolean O0;
    public boolean O1;
    public float O2;
    public int O3;
    public int O4;
    public mua O5;
    public int O6;
    public boolean O7;
    public ae6 O8;
    public int O9;
    public cm Oa;
    public float Ob;
    public boolean Oc;
    public final r05 P;
    public boolean P0;
    public un3 P1;
    public SpannableStringBuilder P2;
    public boolean P3;
    public final ArrayList P4;
    public boolean P5;
    public int P6;
    public CheckBoxBase P7;
    public ArrayList P8;
    public int P9;
    public cm Pa;
    public float Pb;
    public final jc2 Pc;
    public final t05 Q;
    public final RadialProgress2 Q0;
    public int Q1;
    public boolean Q2;
    public boolean Q3;
    public final ArrayList Q4;
    public z77 Q5;
    public int Q6;
    public StaticLayout Q7;
    public boolean Q8;
    public int Q9;
    public cm Qa;
    public float Qb;
    public Runnable Qc;
    public boolean R;
    public final RadialProgress2 R0;
    public boolean R1;
    public boolean R2;
    public boolean R3;
    public float R4;
    public z77 R5;
    public int R6;
    public StaticLayout R7;
    public byte R8;
    public CharSequence R9;
    public cm Ra;
    public long Rb;
    public Runnable Rc;
    public long S;
    public boolean S0;
    public boolean S1;
    public long S2;
    public int S3;
    public int S4;
    public u77 S5;
    public boolean S6;
    public final AtomicReference S7;
    public boolean S8;
    public boolean S9;
    public h51 Sa;
    public float Sb;
    public int Sc;
    public upb T;
    public final int[] T0;
    public boolean T1;
    public boolean T2;
    public int T3;
    public int T4;
    public boolean T5;
    public edc T6;
    public final ImageReceiver T7;
    public byte T8;
    public boolean T9;
    public h51 Ta;
    public float Tb;
    public int Tc;
    public j96 U;
    public final ml U0;
    public boolean U1;
    public int U2;
    public int U3;
    public float U4;
    public boolean U5;
    public edc U6;
    public int U7;
    public boolean U8;
    public Paint U9;
    public h51 Ua;
    public boolean Ub;
    public boolean Uc;
    public CornerPathEffect V;
    public final ImageReceiver V0;
    public boolean V1;
    public rf0 V2;
    public int V3;
    public boolean V4;
    public boolean V5;
    public int V6;
    public int V7;
    public boolean V8;
    Path V9;
    public float Va;
    public float Vb;
    public float Vc;
    public int W;
    public ColorMatrixColorFilter W0;
    public int W1;
    public boolean W2;
    public byte W3;
    public boolean W4;
    public boolean W5;
    public boolean W6;
    public float W7;
    public boolean W8;
    private Path W9;
    public float Wa;
    public float Wb;
    public Paint Wc;
    public final bc0 X0;
    public int X1;
    public boolean X2;
    public int X3;
    public boolean X4;
    public gg5 X5;
    public boolean X6;
    public int X7;
    public byte X8;
    public final float[] X9;
    public rf0 Xa;
    public float Xb;
    public Drawable Xc;
    public bd2 Y0;
    public int Y1;
    public int Y2;
    public boolean Y3;
    public boolean Y4;
    public AnimatorSet Y5;
    public boolean Y6;
    public int Y7;
    public boolean Y8;
    public mua Y9;
    private Path Ya;
    public int Yb;
    public boolean Yc;
    public cc1 Z0;
    public int Z1;
    public rf0 Z2;
    public boolean Z3;
    public boolean Z4;
    public final int Z5;
    public float Z6;
    public int Z7;
    private Path Z8;
    public float Z9;
    public final RectF Za;
    public boolean Zb;
    public kkb Zc;
    public long a0;
    public Paint a1;
    public int a2;
    public int a3;
    public boolean a4;
    public boolean a5;
    public final int a6;
    public int a7;
    public int a8;
    private Path a9;
    public float aa;
    public final RectF ab;
    public final x67 ac;
    public int ad;
    public upb b0;
    public t69 b1;
    public int b2;
    public rf0 b3;
    public final RectF b4;
    public boolean b5;
    public boolean b6;
    public int b7;
    public int b8;
    public float[] b9;
    public float ba;
    public int bb;
    public yjc bc;
    public tc2 bd;
    public j96 c0;
    public Paint c1;
    public int c2;
    public boolean c3;
    public final RectF c4;
    public boolean c5;
    public int c6;
    public boolean c7;
    public boolean c8;
    public float[] c9;
    public float ca;
    public float cb;
    public pc2 cc;
    public StaticLayout cd;
    public CornerPathEffect d0;
    public Paint d1;
    public float d2;
    public final ft9 d3;
    public TLObject d4;
    public int d5;
    public byte[] d6;
    public int d7;
    public boolean d8;
    public float d9;
    public lua da;
    public float db;
    public atb dc;
    public String dd;
    public int e0;
    public Paint e1;
    public float e2;
    public StaticLayout e3;
    public TLRPC.PhotoSize e4;
    public float e5;
    public byte[] e6;
    public int e7;
    public boolean e8;
    public float e9;
    public Integer ea;
    public int eb;
    public final boolean ec;
    public j96 ed;
    public boolean f;
    public i3c f0;
    public t8b f1;
    public int f2;
    public int f3;
    public TLRPC.PhotoSize f4;
    public boolean f5;
    public boolean f6;
    public CheckBoxBase[] f7;
    public boolean f8;
    public float f9;
    private Path fa;
    public sc2 fb;
    public final u07 fc;
    private final Path fd;
    public int g0;
    public boolean g1;
    public StaticLayout g2;
    public int g3;
    public BitmapDrawable g4;
    public boolean g5;
    public boolean g6;
    public ns5 g7;
    public boolean g8;
    public float g9;
    public float[] ga;
    public final q67 gb;
    public final ArrayList gc;
    public final RectF gd;
    public boolean h;
    public hkb h0;
    public float h1;
    public StaticLayout h2;
    public boolean h3;
    public String h4;
    public float h5;
    public boolean h6;
    public ae6 h7;
    public lm h8;
    public StaticLayout h9;
    public final float ha;
    public int hb;
    public final Stack hc;
    public Paint hd;
    public int i0;
    public float i1;
    public float i2;
    public dd2 i3;
    public String i4;
    public int i5;
    public boolean i6;
    public float i7;
    public float i8;
    public int i9;
    public float ia;
    public int ib;
    private final Path ic;
    public int id;
    public long j0;
    public boolean j1;
    public float j2;
    public int j3;
    public boolean j4;
    public TLRPC.Poll j5;
    public boolean j6;
    public long j7;
    public float j8;
    public boolean j9;
    public float ja;
    public int jb;
    public boolean jc;
    public x77 jd;
    public int k0;
    public boolean k1;
    public float k2;
    public int k3;
    public float k4;
    public ArrayList k5;
    public boolean k6;
    public ImageReceiver[] k7;
    public TLRPC.PhotoSize k8;
    public boolean k9;
    public StaticLayout ka;
    public int kb;
    public ni2 kc;
    public boolean kd;
    public h51 l0;
    public CheckBoxBase l1;
    public float l2;
    public int l3;
    public float l4;
    public int l5;
    public boolean l6;
    public bc0[] l7;
    public int l8;
    public boolean l9;
    public int la;
    public int lb;
    public final jc2 lc;
    public boolean ld;
    public tl m0;
    public CheckBoxBase m1;
    public boolean m2;
    public x77 m3;
    public long m4;
    public yxb m5;
    public boolean m6;
    public boolean[] m7;
    public Drawable m8;
    public StaticLayout m9;
    public String ma;
    public float mb;
    public final jc2 mc;
    public long md;
    public int n;
    public boolean n0;
    public boolean n1;
    public h51 n2;
    public x77 n3;
    public long n4;
    public lm n5;
    public boolean n6;
    public StaticLayout n7;
    public uf9 n8;
    public final RectF n9;
    public mua na;
    public boolean nb;
    public long nc;
    public long nd;
    public int o0;
    public boolean o1;
    public StaticLayout o2;
    public e69 o3;
    public boolean o4;
    public int o5;
    public boolean o6;
    public qm o7;
    public uf9 o8;
    public h51 o9;
    private Path oa;
    public float ob;
    public float oc;
    public long od;
    public int p0;
    public float p1;
    public StaticLayout p2;
    public CharSequence p3;
    public boolean p4;
    public int p5;
    public boolean p6;
    public boolean p7;
    public uf9 p8;
    public RectF p9;
    public final float[] pa;
    public int pb;
    public float pc;
    public final RectF pd;
    public int q0;
    public long q1;
    public StaticLayout q2;
    public x77 q3;
    public gm q4;
    public boolean q5;
    public boolean q6;
    public int q7;
    public uf9 q8;
    public wm0 q9;
    public StaticLayout qa;
    public int qb;
    public y67[] qc;
    public final RectF qd;
    public n84 r;
    public int r0;
    public int r1;
    public StaticLayout r2;
    public int r3;
    public u96 r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public uf9 r8;
    public int r9;
    public int ra;
    public int rb;
    public boolean rc;
    public Paint rd;
    public boolean s;
    public ad2 s0;
    public qc0 s1;
    public float s2;
    public float s3;
    public w77 s4;
    public float s5;
    public boolean s6;
    public boolean s7;
    public boolean s8;
    public float s9;
    public String sa;
    public boolean sb;
    public boolean sc;
    public Paint sd;
    public cd2 t0;
    public zn2 t1;
    public float t2;
    public float t3;
    public int t4;
    public int t5;
    public long t6;
    public int t7;
    public x4b t8;
    public float t9;
    public StaticLayout ta;
    public final boolean tb;
    public boolean tc;
    public float td;
    public int u0;
    public rq4 u1;
    public boolean u2;
    public int u3;
    public final q96 u4;
    public float u5;
    public boolean u6;
    public int u7;
    public int u8;
    public float u9;
    public int ua;
    public float ub;
    public tc2 uc;
    public int ud;
    public int v0;
    public boolean v1;
    public RectF v2;
    public int v3;
    public int v4;
    public float v5;
    public boolean v6;
    public int v7;
    public rf0 v8;
    public boolean v9;
    public String va;
    public final fd2 vb;
    public tc2 vc;
    public x77 vd;
    public ak1 w;
    public int w0;
    public boolean w1;
    public zc2 w2;
    public int w3;
    public final ArrayList w4;
    public int w5;
    public boolean w6;
    public int w7;
    public upb w8;
    public boolean w9;
    public TLRPC.User wa;
    public boolean wb;
    public boolean wc;
    public float wd;
    public final se9 x;
    public int x0;
    public boolean x1;
    public ed2 x2;
    public StaticLayout x3;
    public final ArrayList x4;
    public int x5;
    public boolean x6;
    public boolean x7;
    public upb x8;
    public boolean x9;
    public TLRPC.Chat xa;
    public boolean xb;
    public boolean xc;
    public float xd;
    public boolean y;
    public int y0;
    public boolean y1;
    public byte y2;
    public gn y3;
    public ae6 y4;
    public boolean y5;
    public boolean y6;
    public final Rect y7;
    public int y8;
    public float y9;
    public TLRPC.FileLocation ya;
    public boolean yb;
    public int yc;
    public final ey1 yd;
    public int z0;
    public boolean z1;
    public CharSequence z2;
    public gn z3;
    public ArrayList z4;
    public String z5;
    public int z6;
    public boolean z7;
    public int z8;
    public float z9;
    public String za;
    public final lm zb;
    public tc2 zc;
    public RectF zd;

    public yc2(Context context, int i, boolean z, u07 u07Var, atb atbVar) {
        super(context);
        boolean z2;
        this.h = true;
        this.x = new se9();
        q53 q53Var = q53.h;
        this.E = new qm0(0, this, q53Var, 380L, false);
        this.O = new p99(this);
        this.P = new r05(this);
        this.Q = new t05(this);
        this.D0 = new Rect();
        this.H0 = -1;
        this.I0 = -1;
        this.T0 = new int[4];
        this.J2 = new Drawable[2];
        this.K2 = new wc2[2];
        this.L2 = new int[2];
        this.M2 = new RectF();
        this.N2 = new int[]{16842910, 16842919};
        this.j3 = -1;
        this.k3 = -1;
        this.b4 = new RectF();
        this.c4 = new RectF();
        this.k4 = 1.0f;
        this.l4 = 1.0f;
        this.t4 = -1;
        this.u4 = new q96(this);
        this.w4 = new ArrayList();
        this.x4 = new ArrayList();
        this.B4 = new Path();
        this.P4 = new ArrayList();
        this.Q4 = new ArrayList();
        this.S4 = -1;
        this.T4 = -1;
        this.V4 = true;
        this.I5 = new ArrayList();
        this.c6 = -1;
        this.D6 = true;
        this.I6 = true;
        this.b7 = 100;
        this.y7 = new Rect();
        this.S7 = new AtomicReference();
        this.I8 = new Rect();
        this.J8 = new RectF();
        this.K8 = new Path();
        this.L8 = new float[8];
        this.n9 = new RectF();
        this.D9 = new StaticLayout[2];
        this.J9 = new float[2];
        this.S9 = true;
        this.W9 = new Path();
        this.X9 = new float[8];
        this.ha = 1.0f;
        this.oa = new Path();
        this.pa = new float[8];
        this.Za = new RectF();
        this.ab = new RectF();
        if (Build.VERSION.SDK_INT == 28) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.tb = z2;
        this.ub = 1.0f;
        this.vb = new fd2(this);
        this.zb = new lm(200L, this, q53.g);
        this.Cb = new nc2(this, (byte) 0);
        this.Jb = new nc2(this, (byte) 1);
        this.Kb = new SparseArray();
        this.Yb = -1;
        this.ac = new x67();
        this.gc = new ArrayList();
        this.hc = new Stack();
        this.ic = new Path();
        this.lc = new jc2(this, (byte) 11);
        this.mc = new jc2(this, (byte) 2);
        this.tc = false;
        this.Bc = new AtomicReference();
        this.Cc = -1L;
        this.Oc = false;
        this.Pc = new jc2(this, (byte) 0);
        this.Yc = true;
        this.fd = new Path();
        this.gd = new RectF();
        this.id = -1;
        this.pd = new RectF();
        this.qd = new RectF();
        this.td = 1.0f;
        this.yd = new ey1(Float.class, "animationOffsetX", (byte) 1);
        this.Ad = new Path();
        this.a6 = i;
        this.dc = atbVar;
        this.ec = z;
        this.fc = u07Var;
        if (u07Var == null) {
            this.fc = new u07(context, (byte) 20);
        }
        setClipChildren(false);
        setClipToPadding(false);
        ?? drawable = new Drawable();
        drawable.a = new Paint(1);
        drawable.b = null;
        drawable.h = -1.0f;
        drawable.i = -1.0f;
        drawable.j = -1.0f;
        drawable.k = -1.0f;
        drawable.m = this;
        this.gb = drawable;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.A7 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(gl.M(21.0f));
        this.B7 = new bc0((atb) null);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.T7 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.q0(gl.M(4.0f));
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.F7 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.q0(gl.M(26.1f));
        this.Z5 = sr3.q(i).k();
        this.X0 = new bc0((atb) null);
        ml mlVar = new ml(this, this, (byte) 3);
        this.U0 = mlVar;
        mlVar.A1 = true;
        mlVar.m0 = true;
        mlVar.h1 = this;
        ImageReceiver imageReceiver4 = new ImageReceiver(this);
        this.V0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.m0 = true;
        this.Q0 = new RadialProgress2(this, atbVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, atbVar);
        this.R0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(gl.M(15.0f));
        oc2 oc2Var = new oc2(this, this);
        this.D4 = oc2Var;
        oc2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        lm lmVar = new lm(125L, 600L, q53Var);
        obj.v = lmVar;
        obj.w = 1.0f;
        lm lmVar2 = new lm(150L, q53.f);
        obj.B = lmVar2;
        obj.J = false;
        if (s3a.N == null) {
            s3a.N = new Paint(1);
            s3a.O = new Paint(1);
            Paint paint = s3a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            s3a.O.setStyle(style);
        }
        this.E4 = obj;
        obj.k = this;
        obj.n = this;
        lmVar2.a = this;
        lmVar.a = this;
        this.F4 = new u7(this, (byte) 1);
        ?? drawable2 = new Drawable();
        drawable2.a = 0L;
        drawable2.b = false;
        drawable2.c = new Paint(1);
        drawable2.d = 0.47f;
        drawable2.e = 0.0f;
        drawable2.f = 0.32f;
        drawable2.g = 1;
        drawable2.h = 1;
        drawable2.i = 1;
        drawable2.m = 255;
        drawable2.n = atbVar;
        drawable2.j = this;
        this.d3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static boolean F2(tc2 tc2Var, float f, float f2) {
        RectF rectF = tc2Var.d;
        if (f >= rectF.left - gl.M(6.0f) && f <= rectF.right + gl.M(6.0f) && f2 >= rectF.top - gl.M(4.0f) && f2 <= rectF.bottom + gl.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static StaticLayout K1(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3, int i4) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        int i5 = i;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            staticLayout.getLineDirections(i7);
            if (staticLayout.getLineLeft(i7) != 0.0f || staticLayout.isRtlCharAt(staticLayout.getLineStart(i7)) || staticLayout.isRtlCharAt(staticLayout.getLineEnd(i7))) {
                i5 = i2;
            }
            int lineEnd = staticLayout.getLineEnd(i7);
            if (lineEnd == charSequence.length()) {
                break;
            }
            int i8 = (lineEnd - 1) + i6;
            if (spannableStringBuilder.charAt(i8) == ' ') {
                spannableStringBuilder.replace(i8, i8 + 1, (CharSequence) "\n");
            } else if (spannableStringBuilder.charAt(i8) != '\n') {
                spannableStringBuilder.insert(i8, (CharSequence) "\n");
                i6++;
            }
            if (i7 == staticLayout.getLineCount() - 1 || i7 == i4 - 1) {
                break;
            }
        }
        int i9 = i5;
        return n5b.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, gl.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static int M1(r77 r77Var) {
        int i = 0;
        if (r77Var != null) {
            if ((r77Var.l & 2) == 0) {
                i = gl.M(4.0f);
            }
            if ((r77Var.l & 1) == 0) {
                return gl.M(4.0f) + i;
            }
        }
        return i;
    }

    public static int N1(StaticLayout staticLayout) {
        if (staticLayout.getLineCount() <= 0) {
            return 0;
        }
        return (int) Math.ceil(staticLayout.getLineWidth(0));
    }

    public static String N3(z77 z77Var, z77 z77Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!z77Var.w1 && !z77Var.q4() && !z77.a4(z77Var.k) && !z77.c5(z77Var.k)) {
            if (!z77Var.r1 || z77Var.k.date != 2147483646) {
                if (z77Var.V != 0) {
                    return ue6.T(z77Var.V) + ", " + ue6.D0().o0().format(z77Var.V * 1000);
                } else if (z77Var.j2) {
                    return ue6.T(z77Var2.k.date) + ", " + ue6.D0().o0().format(z77Var2.k.date * 1000);
                } else if (z) {
                    if (fg7.s1(z77Var.K1).l4.f0.f) {
                        if (i == 0 && z77Var.Y2()) {
                            i = ConnectionsManager.getInstance(z77Var.K1).getCurrentTime();
                        }
                        return ue6.L(i);
                    }
                    return ue6.M0(2131751167, null) + " " + ue6.D0().o0().format(z77Var2.k.date * 1000);
                } else if (z77Var.n2 && (messageFwdHeader = (message = z77Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(z77.n1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = z77Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return ue6.O(i2);
                } else {
                    return ue6.D0().o0().format(z77Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static SpannableStringBuilder O3(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (int i = 0; i < spannableStringBuilder.length(); i++) {
            char charAt = spannableStringBuilder.charAt(i);
            if (charAt == '\n' || charAt == '\r' || charAt == '\t' || charAt == 8232 || charAt == 8233) {
                spannableStringBuilder.replace(i, i + 1, (CharSequence) " ");
            }
        }
        return spannableStringBuilder;
    }

    public static boolean P2(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static android.graphics.PointF S1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.S1(int, int, int, int):android.graphics.PointF");
    }

    public static boolean W2() {
        return mb6.e(2);
    }

    public static StaticLayout X2(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder O3 = O3(charSequence);
        if (O3 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(O3, textPaint, i, truncateAt);
            int M = gl.M(2.0f) + Math.max(1, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())));
            return n5b.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void Y0(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((gl.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static int[] Z1(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        wrb wrbVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof jdc) && (wrbVar = ((jdc) characterStyle).a) != null && (messageEntity = wrbVar.d) != null) {
            i = messageEntity.offset;
            i2 = messageEntity.length + i;
            z = true;
        } else {
            i = 0;
            i2 = 0;
            z = false;
        }
        if (!z) {
            i = spannable.getSpanStart(characterStyle);
            i2 = spannable.getSpanEnd(characterStyle);
        }
        return new int[]{i, i2};
    }

    private long getAuthorBotVerificationId() {
        z77 z77Var;
        TLRPC.User user = this.wa;
        if (user != null) {
            return bh3.c(user);
        }
        if (this.xa != null && (z77Var = this.Q5) != null && z77.B0(z77Var.k) != 1271266957 && this.xa.signature_profiles) {
            long n = bh3.n(this.Q5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.a6;
            if (i >= 0) {
                TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    return bh3.c(X1);
                }
            } else {
                TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    return bh3.c(M0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.wa;
        if (user != null) {
            return rgc.r(user);
        }
        TLRPC.Chat chat = this.xa;
        z77 z77Var = this.Q5;
        if (chat != null) {
            if (z77Var != null && z77.B0(z77Var.k) != 1271266957 && this.xa.signature_profiles) {
                long n = bh3.n(this.Q5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.a6;
                if (i >= 0) {
                    TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(n));
                    if (X1 != null) {
                        return rgc.r(X1);
                    }
                } else {
                    TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-n));
                    if (M0 != null) {
                        return M0.title;
                    }
                }
            }
            return this.xa.title;
        } else if (z77Var != null && z77Var.q4()) {
            return this.Q5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        z77 z77Var;
        TLRPC.User user = this.wa;
        if (user != null) {
            Long i = rgc.i(user);
            TLRPC.User user2 = this.wa;
            if (i != null) {
                TLRPC.EmojiStatus emojiStatus = user2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ca = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return i;
            } else if (user2.premium) {
                return a.b.getDrawable(2131232315).mutate();
            } else {
                return null;
            }
        } else if (this.xa != null && (z77Var = this.Q5) != null && z77.B0(z77Var.k) != 1271266957 && this.xa.signature_profiles) {
            long n = bh3.n(this.Q5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.a6;
            if (i2 >= 0) {
                TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(n));
                if (X1 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = X1.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Ca = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return rgc.i(X1);
            }
            TLRPC.Chat M0 = fg7.s1(i3).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ca = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(bh3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (v2()) {
            return gl.M(24.0f);
        }
        if (I3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return gl.M(f);
    }

    private int getCompactHeaderColor() {
        return yn2.k(etb.v0(etb.Sa, this.dc), etb.v0(etb.ua, this.dc));
    }

    private int getCompactInShift() {
        if (v2()) {
            return (gl.M(16.0f) - gl.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (y2() && (i = this.N9) > 0) {
            return gl.M(6.0f) + i;
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.x9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Ba != 0) {
            compactLeft += gl.M(20.0f);
        }
        if (this.h9 != null) {
            compactLeft += this.i9;
        }
        if (this.Aa != null && this.R6 <= 0) {
            compactLeft += gl.M(20.0f);
        }
        if (this.m9 != null) {
            int i = 0;
            float lineWidth = this.m9.getLineWidth(0) + gl.M(8.0f);
            if (this.j9) {
                i = gl.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + gl.M(6.0f);
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.J) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = gl.M(f) + this.yc + this.vb.k0;
        StaticLayout staticLayout = this.h9;
        if (staticLayout != null && this.M9 != null && staticLayout.getLineCount() > 0 && this.M9.getLineCount() > 0) {
            M += this.h9.getLineBaseline(0) - this.M9.getLineBaseline(0);
        }
        u77 u77Var = this.L;
        if (u77Var != null) {
            t77 t77Var = u77Var.m;
            if (t77Var.j) {
                return (t77Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactSideButtonColumn() {
        z77 z77Var;
        if (this.Lb && this.R8 != 0 && (z77Var = this.Q5) != null && z77Var.S4()) {
            return gl.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (v2()) {
            return gl.M(71.0f) * this.Z6;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.Y6) {
            return gl.M(71.0f);
        }
        return 0;
    }

    private xv1 getDraftMessageMeasureController() {
        sc2 sc2Var = this.fb;
        if (sc2Var != null) {
            return sc2Var.S();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.W0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            gl.m2(colorMatrix, 0.9f);
            gl.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.W0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private zn2 getForwardVerifiedSpan() {
        zn2 zn2Var = this.t1;
        if (zn2Var == null) {
            co2 co2Var = new co2(getContext().getResources().getDrawable(2131232819).mutate(), getContext().getResources().getDrawable(2131232820).mutate());
            co2Var.x = true;
            zn2Var = new zn2(0, co2Var);
            this.t1 = zn2Var;
            zn2Var.d = false;
        }
        co2 co2Var2 = (co2) zn2Var.c;
        Drawable drawable = co2Var2.a;
        int v0 = etb.v0(etb.z9, this.dc);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
        co2Var2.b.setColorFilter(new PorterDuffColorFilter(etb.v0(etb.A9, this.dc), mode));
        this.t1.c((int) (etb.X2.getTextSize() * 0.95f));
        return this.t1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.t1) {
            parentWidth = this.L0;
        }
        if (!gl.E && gl.P1()) {
            if (!gl.O1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - gl.l1(parentWidth, 0, 0);
            }
            return parentWidth;
        }
        return parentWidth;
    }

    private float getNameAvatarOffset() {
        float f;
        if (w2()) {
            f = 21.0f;
        } else {
            f = 32.33f;
        }
        return gl.M(f);
    }

    private int getNameHeight() {
        if (this.x9 && !w2()) {
            if (this.m9 == null) {
                return gl.M(31.0f);
            }
            return gl.M(37.66f);
        }
        return (int) (etb.W2.getTextSize() + gl.M(5.0f));
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        fd2 fd2Var = this.vb;
        boolean z = fd2Var.Q2;
        boolean z2 = this.x9;
        float f3 = 0.0f;
        if (z) {
            f = gl.U1(!z2, z2, fd2Var.L1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = etb.W2.getTextSize() + gl.M(5.0f);
        if (this.m9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = gl.M(f2);
        if (!w2()) {
            f3 = f;
        }
        return gl.S1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        u77 u77Var = this.L;
        if (u77Var != null && !u77Var.d.isEmpty() && (messageReplies = ((z77) this.L.d.get(0)).k.replies) != null) {
            return messageReplies.recent_repliers;
        }
        TLRPC.MessageReplies messageReplies2 = this.Q5.k.replies;
        if (messageReplies2 != null) {
            return messageReplies2.recent_repliers;
        }
        return null;
    }

    private int getSelectionOverlayColor() {
        int i;
        atb atbVar = this.dc;
        if (atbVar == null) {
            return 0;
        }
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.N3()) {
            i = etb.Pc;
        } else {
            i = etb.sa;
        }
        return atbVar.i(i);
    }

    private float getUseTranscribeButtonProgress() {
        fd2 fd2Var = this.vb;
        boolean z = fd2Var.o1;
        boolean z2 = this.I4;
        if (z) {
            float f = fd2Var.L1;
            if (z2) {
                return f;
            }
            return 1.0f - f;
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public static void p0(ImageReceiver imageReceiver) {
        Bitmap n;
        if (imageReceiver != null && (n = imageReceiver.n()) != null) {
            n.recycle();
            imageReceiver.g0(null);
        }
    }

    public static boolean q2(float f, float f2, float f3, float f4) {
        if (f <= f3) {
            if (f2 >= f3) {
                return true;
            }
            return false;
        } else if (f <= f4) {
            return true;
        } else {
            return false;
        }
    }

    public static uc2 w0(int i, String str, int i2, float f) {
        uc2 uc2Var = new uc2();
        uc2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, etb.M2, i2, TextUtils.TruncateAt.END), etb.M2, gl.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        uc2Var.d = staticLayout;
        uc2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            uc2Var.c = ((float) (uc2Var.b - Math.ceil(uc2Var.d.getLineWidth(0)))) / 2.0f;
            uc2Var.c -= (int) uc2Var.d.getLineLeft(0);
        }
        return uc2Var;
    }

    public final void A(int i, int i2, int i3) {
        int k1;
        boolean z;
        int i4;
        boolean z2;
        bq9 bq9Var;
        boolean z3;
        if (this.Q5.q4()) {
            this.b7 = gl.M(31.0f) + i3;
        } else if (g4()) {
            this.b7 = gl.M(31.0f) + i3;
        } else {
            p99 p99Var = this.O;
            if (!p99Var.p) {
                k1 = p99Var.r;
            } else {
                k1 = this.Q5.k1();
            }
            boolean z4 = false;
            if (!p99Var.p) {
                if (i - k1 >= i2 && !this.Q5.w2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.U1) {
                    this.v0 = gl.M(14.0f) + this.v0;
                }
            } else if ((this.v1 || ((!this.R1 || this.Q5.q4()) && !h2() && !this.S1 && !this.T1 && !this.U1)) && i - k1 >= i2 && !this.Q5.w2) {
                z = false;
            } else {
                z = true;
            }
            if (this.Q5.F4()) {
                z = true;
            }
            if (p99Var.p && (bq9Var = this.Q5.y2) != null) {
                ArrayList arrayList = bq9Var.h;
                ArrayList arrayList2 = bq9Var.g;
                if (!arrayList2.isEmpty() && !bq9Var.d && !bq9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((uo9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((xo9) m00.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            z77 z77Var = this.Q5;
            if ((z77Var.F2 && p99Var.p) || ((z77Var.J2 && p99Var.p) || z77Var.v3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (p99Var.p && R2() && !TextUtils.isEmpty(this.Q5.z) && !this.w1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!y2()) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.v0 = gl.M(i4) + this.v0;
                    this.c7 = true;
                }
                int M = gl.M(31.0f) + Math.max(i3, k1);
                this.b7 = M;
                boolean O3 = this.Q5.O3();
                int i6 = this.N9;
                if (O3) {
                    i6 += gl.M(17.0f);
                }
                this.b7 = rw6.e(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - k1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.b7 = gl.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.b7 = gl.M(31.0f) + Math.max(i3, k1 + i2);
                }
            }
            if (v2()) {
                this.b7 = gl.M(31.0f) + i;
            }
        }
    }

    public final void A0(int i) {
        int i2;
        int v0;
        int i3;
        int i4;
        int i5;
        if (this.Q5.F4()) {
            if (this.Q5.O3()) {
                i5 = etb.Ob;
            } else {
                i5 = etb.Bd;
            }
            v0 = etb.v0(i5, this.dc);
        } else {
            if (i == 0) {
                if (this.E5) {
                    if (this.Q5.O3()) {
                        i3 = etb.Ib;
                    } else {
                        i3 = etb.od;
                    }
                    v0 = etb.v0(i3, this.dc);
                } else {
                    uf9 uf9Var = this.o8;
                    if (uf9Var != null) {
                        v0 = uf9Var.h();
                    } else {
                        uf9 uf9Var2 = this.q8;
                        if (uf9Var2 != null) {
                            v0 = uf9Var2.h();
                        }
                    }
                }
            }
            if (this.Q5.O3()) {
                i2 = etb.Ob;
            } else {
                i2 = etb.Bd;
            }
            v0 = etb.v0(i2, this.dc);
        }
        Drawable[] drawableArr = this.J2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            qc2 qc2Var = new qc2(this, i);
            wc2[] wc2VarArr = this.K2;
            wc2VarArr[i] = qc2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.Q5.O3()) {
                i4 = etb.Ob;
            } else {
                i4 = etb.Bd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{etb.v0(i4, this.dc) & 436207615}), null, wc2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            etb.F1(drawable, v0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
    }

    public void A1(float r16, android.graphics.Canvas r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.A1(float, android.graphics.Canvas, boolean):void");
    }

    public boolean A2() {
        if (((isPressed() && this.D6) || ((!this.D6 && this.w6) || this.x6)) && !M3() && !n2()) {
            z77 z77Var = this.Q5;
            if (z77Var == null || !z77Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void A3(int i) {
        this.n = i;
    }

    @Override
    public final void B(boolean z) {
        boolean z2;
        byte b = this.M1;
        if (b != 3 && b != 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        R3(true, z2, false);
    }

    public final void B1(Canvas canvas, float f, boolean z, float f2, StaticLayout staticLayout, float f3, boolean z2) {
        int i;
        float f4;
        RectF rectF;
        int i2;
        char c;
        char c2;
        char c3;
        int i3;
        int i4;
        int i5;
        float M;
        int i6;
        float f5;
        boolean z3;
        fd2 fd2Var;
        int i7;
        float f6;
        boolean z4;
        float f7;
        boolean z5;
        int i8;
        yc2 yc2Var;
        String str;
        float f8;
        float M2;
        fd2 fd2Var2;
        boolean z6;
        float f9;
        int i9;
        fd2 fd2Var3;
        boolean z7;
        float f10;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        Paint c22;
        float f11;
        float f12;
        int M3;
        boolean z13;
        float photoBottom;
        int i11;
        int i12;
        float f13;
        boolean z14;
        fd2 fd2Var4;
        float f14;
        float f15;
        boolean z15;
        int i13;
        boolean z16;
        z77 z77Var;
        TextPaint textPaint;
        int i14;
        int i15;
        yc2 yc2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!yc2Var2.S9 || yc2Var2.N) && yc2Var2.I3()) || staticLayout == null) {
            return;
        }
        z77 z77Var2 = yc2Var2.Q5;
        if ((!z77Var2.Z || yc2Var2.M == null) && (i = z77Var2.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = etb.T2;
                if (yc2Var2.v2()) {
                    i14 = yc2Var2.Q5.O3() ? etb.jc : etb.ee;
                } else {
                    i14 = etb.Zc;
                }
                int v0 = etb.v0(i14, yc2Var2.dc);
                boolean A2 = yc2Var2.A2();
                z77 z77Var3 = yc2Var2.Q5;
                if (A2) {
                    i15 = z77Var3.O3() ? etb.ec : etb.fe;
                } else {
                    i15 = z77Var3.O3() ? etb.jc : etb.ee;
                }
                textPaint2.setColor(yn2.f(yc2Var2.getVideoTranscriptionProgress(), v0, etb.v0(i15, yc2Var2.dc)));
            } else {
                boolean I3 = yc2Var2.I3();
                z77 z77Var4 = yc2Var2.Q5;
                if (I3) {
                    if (z77Var4.O5()) {
                        etb.T2.setColor(etb.v0(etb.Zc, yc2Var2.dc));
                    } else {
                        etb.T2.setColor(etb.v0(etb.be, yc2Var2.dc));
                    }
                } else if (z77Var4.O3()) {
                    etb.T2.setColor(etb.v0(z2 ? etb.ec : etb.jc, yc2Var2.dc));
                } else {
                    etb.T2.setColor(etb.v0(z2 ? etb.fe : etb.ee, yc2Var2.dc));
                }
            }
            if (yc2Var2.y2()) {
                etb.T2.setColor(etb.v0(z2 ? etb.de : etb.ce, yc2Var2.dc));
            }
            float f16 = yc2Var2.getTransitionParams().K1 ? yc2Var2.getTransitionParams().L1 * f : f;
            if (f16 != 1.0f) {
                etb.T2.setAlpha((int) (textPaint.getAlpha() * f16));
            }
            canvas2.save();
            if (yc2Var2.K && !yc2Var2.I3() && !yc2Var2.y2()) {
                canvas2.translate(0.0f, gl.M(2.0f));
            }
            float f17 = yc2Var2.e7;
            fd2 fd2Var5 = yc2Var2.vb;
            if (fd2Var5.x0) {
                f17 += fd2Var5.j0;
            }
            u77 u77Var = yc2Var2.L;
            if (u77Var == null || !u77Var.m.j) {
                f4 = f2;
            } else {
                f17 -= yc2Var2.getTranslationY();
                f4 = f2 + yc2Var2.L.m.g;
            }
            float f18 = f17;
            float f19 = f4;
            if (yc2Var2.K && yc2Var2.I3()) {
                f18 += gl.M(1.0f);
            }
            float f20 = f18;
            if (fd2Var5.x0) {
                float f21 = yc2Var2.xd;
                f4 += f21;
                f19 += f21;
            }
            float f22 = f4;
            boolean N5 = yc2Var2.Q5.N5();
            p99 p99Var = yc2Var2.O;
            if (N5) {
                p99Var.getClass();
            }
            if (fd2Var5.U0) {
                f19 = rw6.B(1.0f, fd2Var5.L1, fd2Var5.Z0, f19);
            }
            float f23 = f19;
            boolean I32 = yc2Var2.I3();
            RectF rectF2 = yc2Var2.c4;
            ml mlVar = yc2Var2.U0;
            if (I32) {
                if (yc2Var2.x7) {
                    i10 = yc2Var2.v2() ? yc2Var2.getCommentButtonHeight() : gl.M(41.3f);
                } else {
                    i10 = 0;
                }
                int i16 = -i10;
                if (yc2Var2.Q5.O5()) {
                    c22 = yc2Var2.c2("paintChatActionBackground");
                } else {
                    c22 = yc2Var2.c2("paintChatTimeBackground");
                }
                int alpha = c22.getAlpha();
                float f24 = f16;
                etb.T2.setAlpha((int) (yc2Var2.k4 * 255.0f * f24));
                z77 z77Var5 = yc2Var2.Q5;
                if (z77Var5 == null || z77Var5.D != 4) {
                    f11 = f20;
                    f12 = f24;
                } else {
                    float f25 = mlVar.G() ? 1.0f : mlVar.i1;
                    if (!mlVar.E()) {
                        f25 = 0.0f;
                    }
                    f11 = f20;
                    f12 = gl.S1(0.35f, 1.0f, f25);
                }
                z77 z77Var6 = yc2Var2.Q5;
                if (z77Var6 != null && z77Var6.B0) {
                    tl tlVar = yc2Var2.m0;
                    f12 *= tlVar == null ? 0.0f : tlVar.e();
                }
                c22.setAlpha((int) psb.C(alpha, yc2Var2.k4, f12, 0.6f));
                if (yc2Var2.g4()) {
                    int M4 = gl.M(8.0f);
                    int i17 = wja.U0;
                    if (i17 > 2) {
                        i17 -= 2;
                    }
                    M3 = Math.min(M4, gl.M(i17));
                    z13 = wja.U0 >= 10;
                    i2 = 2;
                } else {
                    byte b = yc2Var2.M1;
                    if (b != 7 && b != 6 && yc2Var2.Q5.D != 19) {
                        int[] iArr = mlVar.X0;
                        i2 = 2;
                        M3 = Math.min(gl.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z13 = wja.U0 >= 10;
                    } else {
                        i2 = 2;
                        int M5 = gl.M(4.0f);
                        z77 z77Var7 = yc2Var2.Q5;
                        M3 = M5 + ((z77Var7 == null || !z77Var7.M2()) ? 0 : gl.M(8.0f));
                        z13 = false;
                    }
                }
                z77 z77Var8 = yc2Var2.Q5;
                float M6 = f22 + ((z77Var8 == null || !z77Var8.M2()) ? 0 : gl.M(-6.0f));
                if (yc2Var2.j0 != 0) {
                    M6 -= gl.M(18.0f);
                }
                float M7 = M6 - gl.M(z13 ? 6.0f : 4.0f);
                z77 z77Var9 = yc2Var2.Q5;
                float M8 = (z77Var9 == null || !z77Var9.M2()) ? 0.0f : gl.M(2.0f);
                float f26 = f12;
                float f27 = M6;
                if (yc2Var2.M1 != 7 || ((z77Var = yc2Var2.Q5) != null && z77Var.f4())) {
                    photoBottom = yc2Var2.getPhotoBottom() + yc2Var2.w0;
                } else {
                    photoBottom = f11 - ((1.0f - yc2Var2.getVideoTranscriptionProgress()) * (p99Var.i(fd2Var5.L1) + gl.M(yc2Var2.K ? 4.0f : 5.0f)));
                }
                float f28 = photoBottom;
                float M9 = f28 - gl.M(23.0f);
                float max = Math.max(gl.M(17.0f), etb.T2.getTextSize() + gl.M(5.0f));
                float f29 = M7 - M8;
                float f30 = M8 + M7 + f3;
                int i18 = z13 ? 12 : 8;
                if (yc2Var2.Q5.O3()) {
                    i11 = i18;
                    i12 = (yc2Var2.Q5.D == 19 ? 4 : 0) + 20;
                } else {
                    i11 = i18;
                    i12 = 0;
                }
                rectF2.set(f29, M9, f30 + gl.M(i11 + i12), M9 + max);
                gg5 gg5Var = yc2Var2.X5;
                if (gg5Var != null) {
                    gg5Var.c(canvas2, rectF2, M3);
                } else if (!z77.a4(yc2Var2.Q5.k)) {
                    if (yc2Var2.Q5.t2() && yc2Var2.Q5.D != 5) {
                        yc2Var2.B4.rewind();
                        float f31 = M3;
                        yc2Var2.B4.addRoundRect(rectF2, f31, f31, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(yc2Var2.B4);
                        ImageReceiver imageReceiver = yc2Var2.Q5.l5() ? mlVar : yc2Var2.V0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint c23 = yc2Var2.c2("paintChatTimeBackground");
                        int alpha3 = c23.getAlpha();
                        c23.setAlpha((int) (alpha3 * yc2Var2.l4 * 0.4f));
                        canvas2.drawRoundRect(rectF2, f31, f31, c23);
                        c23.setAlpha(alpha3);
                    } else {
                        yc2Var2.y();
                        float f32 = M3;
                        canvas2.drawRoundRect(rectF2, f32, f32, c22);
                        if (c22 == yc2Var2.c2("paintChatActionBackground") && yc2Var2.i2()) {
                            int alpha4 = etb.h2.getAlpha();
                            etb.h2.setAlpha((int) (alpha4 * yc2Var2.k4 * f26));
                            canvas2.drawRoundRect(rectF2, f32, f32, etb.h2);
                            etb.h2.setAlpha(alpha4);
                        }
                    }
                }
                c22.setAlpha(alpha);
                float f33 = -staticLayout.getLineLeft(0);
                z77 z77Var10 = yc2Var2.Q5;
                float M10 = f33 + ((z77Var10 == null || !z77Var10.M2()) ? 0 : gl.M(-6.0f));
                if (yc2Var2.Q5.N5()) {
                    p99Var.getClass();
                }
                if ((!ae2.T(yc2Var2.xa) || yc2Var2.xa.megagroup) && (yc2Var2.Q5.k.flags & 1024) == 0 && yc2Var2.ta == null && !yc2Var2.q6) {
                    f13 = M10;
                    rectF = rectF2;
                    f16 = f24;
                    f20 = f11;
                    i5 = i16;
                    z14 = false;
                    c = 6;
                    c2 = 7;
                    c3 = 4;
                } else {
                    float lineWidth = (yc2Var2.N9 - staticLayout.getLineWidth(0)) + M10;
                    p99Var.getClass();
                    int b2 = fd2Var5.b();
                    int i19 = fd2Var5.b2;
                    if (i19 >= 0 && i19 != b2 && !yc2Var2.Gb) {
                        yc2Var2.C0(i19, b2, z);
                    }
                    boolean z17 = yc2Var2.Gb;
                    if (z17) {
                        b2 = yc2Var2.Db;
                    }
                    boolean z18 = (b2 & 4) != 0;
                    boolean z19 = (b2 & 8) != 0;
                    if (z17) {
                        int i20 = yc2Var2.Eb;
                        if ((i20 & 4) != 0) {
                            i13 = i20;
                            z16 = true;
                        } else {
                            i13 = i20;
                            z16 = false;
                        }
                        boolean z20 = (i13 & 8) != 0;
                        float f34 = i16;
                        fd2Var4 = fd2Var5;
                        f14 = lineWidth;
                        rectF = rectF2;
                        float f35 = f11;
                        c = 6;
                        c3 = 4;
                        z14 = false;
                        i5 = i16;
                        c2 = 7;
                        yc2Var2.T0(canvas2, z16, z20, f35, f24, f34, f27, 1.0f - yc2Var2.Fb, z2);
                        boolean z21 = z16;
                        boolean z22 = z20;
                        boolean z23 = z18;
                        boolean z24 = z19;
                        yc2Var2.T0(canvas, z23, z24, f35, f24, f34, f27, yc2Var2.Fb, z2);
                        f20 = f35;
                        f15 = f27;
                        z15 = z23;
                        f16 = f24;
                        if (!yc2Var2.Q5.O3()) {
                            if (!z21 && !z22) {
                                yc2Var2.D1(canvas, f16, f34, f15, 1.0f - yc2Var2.Fb, z2);
                            }
                            if (!z15 && !z24) {
                                yc2Var2.D1(canvas, f16, f34, f15, yc2Var2.Fb, z2);
                            }
                        }
                    } else {
                        fd2Var4 = fd2Var5;
                        f14 = lineWidth;
                        rectF = rectF2;
                        boolean z25 = z18;
                        boolean z26 = z19;
                        float f36 = f11;
                        i5 = i16;
                        c = 6;
                        c2 = 7;
                        c3 = 4;
                        z14 = false;
                        if (!yc2Var2.Q5.O3() && !z25 && !z26) {
                            yc2Var2.D1(canvas, f24, i5, f27, 1.0f, z2);
                        }
                        yc2Var2 = this;
                        yc2Var2.T0(canvas, z25, z26, f36, f24, i5, f27, 1.0f, z2);
                        f20 = f36;
                        f15 = f27;
                        z15 = z25;
                        f16 = f24;
                    }
                    if (yc2Var2.Q5.O3()) {
                        canvas2 = canvas;
                        yc2Var2.D1(canvas2, f16, i5, f15, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    fd2Var5 = fd2Var4;
                    fd2Var5.b2 = fd2Var4.b();
                    if (z15 && z && yc2Var2.getParent() != null) {
                        ((View) yc2Var2.getParent()).invalidate();
                    }
                    f13 = f14;
                }
                canvas2.save();
                float f37 = f23 + f13;
                yc2Var2.K9 = f37;
                float M11 = (f28 - gl.M(7.3f)) - staticLayout.getHeight();
                yc2Var2.L9 = M11;
                canvas2.translate(f37, M11);
                mua.g(canvas2, staticLayout);
                canvas2.restore();
                etb.T2.setAlpha(255);
                z3 = z13;
                i8 = z14;
            } else {
                rectF = rectF2;
                i2 = 2;
                c = 6;
                c2 = 7;
                c3 = 4;
                if (yc2Var2.Q5.q4()) {
                    i4 = -gl.M(48.0f);
                    if (yc2Var2.c7) {
                        i4 -= gl.M(4.0f);
                    }
                } else {
                    if (yc2Var2.x7) {
                        i3 = yc2Var2.v2() ? yc2Var2.getCommentButtonHeight() : gl.M(43.0f);
                    } else {
                        i3 = 0;
                    }
                    i4 = -i3;
                }
                i5 = i4;
                if (yc2Var2.y2()) {
                    M = yc2Var2.getCompactNameTimeY();
                } else {
                    M = ((f20 - gl.M((yc2Var2.G || yc2Var2.F) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i5;
                }
                float f38 = -staticLayout.getLineLeft(0);
                if (yc2Var2.Q5.N5()) {
                    p99Var.getClass();
                }
                if ((!ae2.T(yc2Var2.xa) || yc2Var2.xa.megagroup) && (yc2Var2.Q5.k.flags & 1024) == 0 && yc2Var2.ta == null && !fd2Var5.G && !yc2Var2.q6 && !fd2Var5.C) {
                    i6 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f38;
                    p99Var.getClass();
                    int b3 = fd2Var5.b();
                    int i21 = fd2Var5.b2;
                    if (i21 >= 0 && i21 != b3 && !yc2Var2.Gb) {
                        yc2Var2.C0(i21, b3, z);
                    }
                    boolean z27 = yc2Var2.Gb;
                    if (z27) {
                        b3 = yc2Var2.Db;
                    }
                    boolean z28 = (b3 & 4) != 0;
                    boolean z29 = (b3 & 8) != 0;
                    if (z27) {
                        int i22 = yc2Var2.Eb;
                        boolean z30 = (i22 & 4) != 0;
                        if ((i22 & 8) != 0) {
                            f7 = M;
                            z5 = true;
                        } else {
                            f7 = M;
                            z5 = false;
                        }
                        float f39 = i5;
                        fd2Var = fd2Var5;
                        i7 = 0;
                        f5 = f7;
                        float f40 = f16;
                        boolean z31 = z30;
                        yc2Var2.T0(canvas2, z31, z5, f20, f40, f39, f22, 1.0f - yc2Var2.Fb, z2);
                        boolean z32 = z5;
                        boolean z33 = z28;
                        boolean z34 = z29;
                        yc2Var2.T0(canvas, z33, z34, f20, f40, f39, f22, yc2Var2.Fb, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z33;
                        f16 = f40;
                        if (!yc2Var2.Q5.O3()) {
                            if (!z31 && !z32) {
                                yc2Var2.D1(canvas, f16, f39, f6, 1.0f - yc2Var2.Fb, z2);
                            }
                            if (!z4 && !z34) {
                                yc2Var2.D1(canvas, f16, f39, f6, yc2Var2.Fb, z2);
                            }
                        }
                    } else {
                        fd2Var = fd2Var5;
                        i7 = 0;
                        boolean z35 = z28;
                        boolean z36 = z29;
                        f5 = M;
                        if (!yc2Var2.Q5.O3() && !z35 && !z36) {
                            yc2Var2.D1(canvas, f16, i5, f22, 1.0f, z2);
                        }
                        yc2Var2 = this;
                        float f41 = f16;
                        yc2Var2.T0(canvas, z35, z36, f20, f41, i5, f22, 1.0f, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z35;
                        f16 = f41;
                    }
                    if (yc2Var2.Q5.O3()) {
                        canvas2 = canvas;
                        yc2Var2.D1(canvas2, f16, i5, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    fd2Var5 = fd2Var;
                    fd2Var5.b2 = fd2Var.b();
                    if (z4 && z && yc2Var2.getParent() != null) {
                        ((View) yc2Var2.getParent()).invalidate();
                    }
                    f38 = lineWidth2;
                    i6 = i7;
                }
                canvas2.save();
                if (fd2Var5.U0 && fd2Var5.L1 != 1.0f) {
                    if (fd2Var5.V0 != null) {
                        canvas2.translate(f23 + f38, f5);
                        int alpha5 = etb.T2.getAlpha();
                        etb.T2.setAlpha((int) (alpha5 * fd2Var5.L1));
                        fd2Var5.V0.draw(canvas2);
                        etb.T2.setAlpha(alpha5);
                        mua.g(canvas2, fd2Var5.W0);
                    } else {
                        int alpha6 = etb.T2.getAlpha();
                        canvas2.save();
                        canvas2.translate(fd2Var5.h1 + f38, f5);
                        float f42 = alpha6;
                        etb.T2.setAlpha((int) ((1.0f - fd2Var5.L1) * f42));
                        mua.g(canvas2, fd2Var5.W0);
                        canvas2.restore();
                        canvas2.translate(f23 + f38, f5);
                        etb.T2.setAlpha((int) (f42 * fd2Var5.L1));
                        mua.g(canvas2, staticLayout);
                        etb.T2.setAlpha(alpha6);
                    }
                } else {
                    float f43 = f23 + f38;
                    yc2Var2.K9 = f43;
                    yc2Var2.L9 = f5;
                    canvas2.translate(f43, f5);
                    mua.g(canvas2, staticLayout);
                }
                canvas2.restore();
                z3 = i6 == 1 ? 1 : 0;
                i8 = i6;
            }
            int i23 = i5;
            if (yc2Var2.Q5.O3()) {
                int b4 = fd2Var5.b();
                int i24 = fd2Var5.b2;
                if (i24 >= 0 && i24 != b4 && !yc2Var2.Gb) {
                    yc2Var2.C0(i24, b4, z);
                }
                if (yc2Var2.Gb) {
                    b4 = yc2Var2.Db;
                }
                int i25 = (b4 & 1) != 0 ? true : i8;
                int i26 = (b4 & 2) != 0 ? true : i8;
                if ((b4 & 4) != 0) {
                    fd2Var2 = fd2Var5;
                    z6 = true;
                } else {
                    fd2Var2 = fd2Var5;
                    z6 = i8;
                }
                boolean z37 = (b4 & 8) != 0 ? true : i8;
                if (yc2Var2.Vc != 0.0f) {
                    canvas2.save();
                    f9 = 0.0f;
                    canvas2.translate(0.0f, yc2Var2.Vc);
                    i9 = 1;
                } else {
                    f9 = 0.0f;
                    i9 = i8;
                }
                if (yc2Var2.Gb) {
                    int i27 = yc2Var2.Eb;
                    if ((i27 & 1) != 0) {
                        z7 = i26;
                        f10 = f16;
                        z8 = true;
                    } else {
                        z7 = i26;
                        f10 = f16;
                        z8 = i8;
                    }
                    boolean z38 = (i27 & 2) != 0 ? true : i8;
                    if ((i27 & 4) != 0) {
                        z9 = z6;
                        z10 = true;
                    } else {
                        z9 = z6;
                        z10 = i8;
                    }
                    if ((i27 & 8) != 0) {
                        z11 = z37;
                        z12 = true;
                    } else {
                        z11 = z37;
                        z12 = i8;
                    }
                    if (!z10 && z38 && z7 && !z8 && i25) {
                        fd2Var3 = fd2Var2;
                        f8 = f9;
                        z6 = z9;
                        str = "paintChatTimeBackground";
                        yc2Var2.z1(canvas2, i25, z7, z6, z11, f10, z3, i23, f20, yc2Var2.Fb, true, z2);
                    } else {
                        fd2Var3 = fd2Var2;
                        f8 = f9;
                        boolean z39 = z7;
                        boolean z40 = i25;
                        str = "paintChatTimeBackground";
                        float f44 = i23;
                        yc2Var2.z1(canvas, z8, z38, z10, z12, f10, z3, f44, f20, 1.0f - yc2Var2.Fb, false, z2);
                        z6 = z9;
                        yc2Var2.z1(canvas, z40, z39, z6, z11, f10, z3, f44, f20, yc2Var2.Fb, false, z2);
                    }
                    yc2Var = this;
                    canvas2 = canvas;
                } else {
                    fd2Var3 = fd2Var2;
                    f8 = f9;
                    str = "paintChatTimeBackground";
                    canvas2 = canvas;
                    z1(canvas2, i25, i26, z6, z37, f16, z3, i23, f20, 1.0f, false, z2);
                    yc2Var = this;
                }
                if (i9 != 0) {
                    canvas2.restore();
                }
                fd2Var3.b2 = fd2Var3.b();
                if (z && z6 && yc2Var.getParent() != null) {
                    ((View) yc2Var.getParent()).invalidate();
                }
            } else {
                yc2Var = yc2Var2;
                str = "paintChatTimeBackground";
                f8 = 0.0f;
            }
            canvas2.restore();
            if (yc2Var.ka != null) {
                if (yc2Var.ia == f8 || yc2Var.ja == f8) {
                    yc2Var.C();
                }
                yc2Var.oa.rewind();
                RectF rectF3 = gl.P;
                rectF3.set(mlVar.L0, mlVar.M0, mlVar.w(), mlVar.x());
                int[] iArr2 = mlVar.X0;
                float f45 = iArr2[i8];
                float[] fArr = yc2Var.pa;
                fArr[1] = f45;
                fArr[i8] = f45;
                float f46 = iArr2[1];
                fArr[3] = f46;
                fArr[i2] = f46;
                float f47 = iArr2[i2];
                fArr[5] = f47;
                fArr[c3] = f47;
                float f48 = iArr2[3];
                fArr[c2] = f48;
                fArr[c] = f48;
                Path path = yc2Var.oa;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF3, fArr, direction);
                canvas2.save();
                canvas2.clipPath(yc2Var.oa);
                yc2Var.oa.rewind();
                rectF3.set(yc2Var.ia - gl.M(12.0f), yc2Var.ja - gl.M(8.0f), yc2Var.ia + etb.L3.getIntrinsicWidth() + gl.M(14.0f) + yc2Var.ka.getWidth() + gl.M(12.0f), yc2Var.ja + yc2Var.ka.getHeight() + gl.M(8.0f));
                yc2Var.oa.addRoundRect(rectF3, gl.M(32.0f), gl.M(32.0f), direction);
                canvas2.clipPath(yc2Var.oa, Region.Op.DIFFERENCE);
                if (yc2Var.da == null) {
                    mua muaVar = yc2Var.na;
                    if (muaVar == null) {
                        muaVar = new mua();
                        yc2Var.na = muaVar;
                    }
                    muaVar.i(yn2.o(-1, 82));
                    yc2Var.na.setBounds((int) mlVar.L0, (int) mlVar.M0, (int) mlVar.w(), (int) mlVar.x());
                    yc2Var.na.draw(canvas2);
                }
                yc2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, yc2Var.getWidth(), yc2Var.getHeight(), (int) (yc2Var.ha * 255.0f), 31);
                int alpha7 = etb.i2.getAlpha();
                etb.i2.setAlpha((int) (alpha7 * 0.7f));
                canvas.drawRoundRect(rectF3, gl.M(32.0f), gl.M(32.0f), etb.i2);
                etb.i2.setAlpha(alpha7);
                canvas.translate(yc2Var.ia + gl.M(4.0f), yc2Var.ja);
                Drawable drawable = etb.L3;
                int i28 = i8;
                drawable.setBounds(i28, i28, drawable.getIntrinsicWidth(), etb.L3.getIntrinsicHeight());
                etb.L3.draw(canvas);
                canvas.translate(etb.L3.getIntrinsicWidth() + gl.M(6.0f), f8);
                mua.g(canvas, yc2Var.ka);
                canvas.restore();
                if (yc2Var.q2 != null && mlVar.R0 && yc2Var.A2 == 0) {
                    int i29 = wja.U0;
                    int i30 = i2;
                    if (i29 > i30) {
                        M2 = gl.M(i29 - i30);
                        z3 = wja.U0 < 10 ? i28 : true;
                    } else {
                        M2 = gl.M(i29);
                    }
                    int M12 = (int) (mlVar.L0 + gl.M(9.0f));
                    int M13 = (int) (mlVar.M0 + gl.M(6.0f));
                    RectF rectF4 = rectF;
                    rectF4.set(M12 - gl.M(4.0f), M13 - gl.M(1.5f), gl.M(z3 ? 2.0f : f8) + gl.M(4.0f) + yc2Var.Z1 + M12, gl.M(1.5f) + yc2Var.q2.getHeight() + M13);
                    canvas.drawRoundRect(rectF4, M2, M2, yc2Var.c2(str));
                    canvas.save();
                    if (!z3) {
                        i30 = i28;
                    }
                    canvas.translate(M12 + i30, M13);
                    mua.g(canvas, yc2Var.q2);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean B2() {
        if (!this.k1 && !this.y6 && !this.x6) {
            return false;
        }
        return true;
    }

    public final void B3(int i, int i2) {
        y67 y67Var;
        this.L0 = i;
        this.M0 = i2;
        this.pb = i2;
        if ((this.Q5 != null && i2() && this.Q5.O5()) || ((y67Var = this.L6) != null && y67Var.a != null)) {
            invalidate();
        }
    }

    public final void C() {
        StaticLayout staticLayout;
        if (this.Q5.D == 20 && (staticLayout = this.ka) != null) {
            ml mlVar = this.U0;
            this.ia = pp1.z(mlVar.N0, staticLayout.getWidth(), 2.0f, this.N6);
            this.ja = pp1.z(mlVar.O0, this.ka.getHeight(), 2.0f, this.P6 + mlVar.M0);
        }
    }

    public final void C0(int i, int i2, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if ((i2 & 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i2 & 2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 1) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if ((i & 2) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((i & 4) == 0 && z5 && z3 && !z4 && z2) {
            z6 = true;
        }
        if (this.vb.i && !z6) {
            return;
        }
        this.Fb = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Hb = ofFloat;
        if (z6) {
            ofFloat.setDuration(220L);
        } else {
            ofFloat.setDuration(150L);
        }
        this.Hb.setInterpolator(q53.f);
        this.Eb = i;
        this.Db = i2;
        this.Hb.addUpdateListener(new n20((byte) 2, this, z));
        this.Hb.addListener(new y7((byte) 18, this, z));
        this.Gb = true;
        this.Hb.start();
    }

    public final void C1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.C1(android.graphics.Canvas, int):void");
    }

    public final boolean C2() {
        if (this.R5 != null) {
            return this.V5;
        }
        return this.H;
    }

    public final void C3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.h != z) {
            this.h = z;
            P();
            if (z) {
                invalidate();
            }
        }
        ml mlVar = this.U0;
        float f4 = f - mlVar.M0;
        float measuredHeight = f2 - (getMeasuredHeight() - mlVar.x());
        float f5 = mlVar.O0;
        if (f4 > 0.0f) {
            f3 = f5 - f4;
        } else {
            f3 = f5;
        }
        if (measuredHeight > 0.0f) {
            f3 -= measuredHeight;
        }
        if (f3 / f5 < 0.25f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.s = z2;
        mlVar.B1 = z2;
    }

    public final void D0() {
        z77 z77Var;
        sc2 sc2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.Q5.t2() && !this.Q5.l5()) {
            z77 z77Var2 = this.Q5;
            if (!z77Var2.O0) {
                if (this.fb != null && z77Var2.o4()) {
                    this.fb.U0(this);
                    return;
                } else {
                    L3(this.h1, this.i1);
                    return;
                }
            }
        }
        z77 z77Var3 = this.Q5;
        int i = z77Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = z77Var3.k;
            if (message != null && (messageMedia = message.media) != null && !messageMedia.extended_media.isEmpty()) {
                TLRPC.ReplyMarkup replyMarkup = this.Q5.k.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList.get(i2);
                        i2++;
                        Iterator<TL_keyboard.KeyboardInlineButton> it = keyboardInlineButtonRow.buttons.iterator();
                        if (it.hasNext()) {
                            this.fb.X1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !z77Var3.M2()) {
            z77 z77Var4 = this.Q5;
            int i3 = z77Var4.D;
            if (i3 == 12) {
                long j = z77.n1(z77Var4.k).user_id;
                if (j != 0) {
                    user = fg7.s1(this.a6).X1(Long.valueOf(j));
                } else {
                    user = null;
                }
                this.fb.W(this, user, this.h1, this.i1);
            } else if (i3 == 5) {
                if (this.O3 != -1) {
                    E0(false);
                } else if (MediaController.z().H(this.Q5) && !MediaController.z().G()) {
                    MediaController.z().U(this.Q5, true);
                } else {
                    this.fb.n2(this, this.Q5);
                }
            } else if (i3 == 8) {
                int i4 = this.O3;
                if (i4 != -1 && (i4 != 1 || !this.C1 || !this.H5)) {
                    if (i4 == 2 || i4 == 0) {
                        E0(false);
                        return;
                    }
                    return;
                }
                this.fb.r0(this, this.h1, this.i1, false);
            } else if (this.M1 != 4 && !z77Var4.D2(true)) {
                z77 z77Var5 = this.Q5;
                int i5 = z77Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.M1;
                    if (b == 1) {
                        if (this.O3 == -1) {
                            this.fb.r0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (z77Var5.a1 != null) {
                        sc2 sc2Var2 = this.fb;
                        if (sc2Var2 != null) {
                            sc2Var2.r0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.O3 == -1 && (webPage = z77.n1(z77Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.fb.w1(this.Q5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                y01.u(getContext(), webPage.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.U1) {
                        if (this.O3 == -1) {
                            this.fb.r0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (sc2Var = this.fb) != null) {
                        if (i5 == 16) {
                            sc2Var.u(this, 0.0f, 0.0f);
                            return;
                        } else {
                            sc2Var.d2(this, this.S3, this.T3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.fb.r0(this, this.h1, this.i1, false);
            } else if (this.O3 != -1 && (!this.z1 || (!this.H5 && (((z77Var = this.Q5) == null || !z77Var.D2(true)) && (!wja.x0 || !this.C1))))) {
                if (this.z1) {
                    E0(true);
                    return;
                }
                int i6 = this.O3;
                if (i6 == 0 || i6 == 3) {
                    E0(false);
                }
            } else {
                this.fb.r0(this, this.h1, this.i1, false);
            }
        } else {
            int i7 = this.O3;
            if (i7 == -1) {
                this.fb.r0(this, this.h1, this.i1, false);
            } else if (i7 == 0) {
                E0(false);
            }
        }
    }

    public final void D1(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        boolean z2;
        float f5;
        float f6;
        double d;
        boolean z3;
        boolean z4;
        boolean z5;
        Drawable b2;
        float f7;
        float f8;
        float f9;
        boolean z6;
        boolean z7;
        String str;
        Drawable b22;
        float r;
        float f10;
        String str2;
        Drawable b23;
        if (f4 != 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = (f4 * 0.5f) + 0.5f;
        float f12 = f * f4;
        this.O.getClass();
        int alpha = etb.T2.getAlpha();
        float d2 = d2(f2);
        StaticLayout staticLayout = this.ta;
        fd2 fd2Var = this.vb;
        float f13 = 0.0f;
        if (staticLayout == null && !fd2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = fd2Var.i1;
            if (z8) {
                f5 = this.P9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = fd2Var.G;
            d = 1.0d;
            if (z9 && fd2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && fd2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && fd2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Lb || !fd2Var.m1) && z8 && !z3) {
                float f15 = fd2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = fd2Var.L1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            u77 u77Var = this.L;
            if (u77Var != null) {
                t77 t77Var = u77Var.m;
                if (t77Var.j) {
                    f14 += t77Var.g;
                }
            }
            if (fd2Var.x0) {
                f14 += this.xd;
            }
            boolean I3 = I3();
            z77 z77Var = this.Q5;
            if (I3) {
                if (z77Var.O5()) {
                    b2 = b2("drawableMsgStickerReplies");
                } else {
                    b2 = etb.b4;
                }
            } else if (!z77Var.O3()) {
                if (z) {
                    b2 = etb.R3;
                } else {
                    b2 = etb.Q3;
                }
            } else {
                b2 = b2("drawableMsgOutReplies");
            }
            float r2 = tf0.r(b2, f14, d2, etb.T2.getTextSize());
            if (z3) {
                f7 = fd2Var.L1 * f12;
            } else if (z4) {
                f7 = (1.0f - fd2Var.L1) * f12;
            } else {
                f7 = f12;
            }
            b2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, nf4.e(gl.M(3.0f) + r2, this.ua, 2.0f, f14), b2.getBounds().centerY());
            }
            b2.draw(canvas);
            b2.setAlpha(255);
            if (fd2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = r2;
                    etb.T2.setAlpha((int) ((1.0d - fd2Var.L1) * alpha));
                    canvas.translate(f14 + f8 + gl.M(3.0f), d2);
                    fd2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = r2;
                }
                etb.T2.setAlpha((int) (alpha * f7));
            } else {
                f8 = r2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + gl.M(3.0f), d2);
            StaticLayout staticLayout2 = this.ta;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = fd2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.ta != null) {
                f13 = f8 + this.ua + gl.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (fd2Var.G) {
                etb.T2.setAlpha(alpha);
            }
            fd2Var.K = f14;
        }
        if (this.qa != null) {
            boolean z10 = fd2Var.i1;
            if (z10) {
                f10 = this.P9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Lb || !fd2Var.m1) && z10) {
                float f18 = fd2Var.L;
                float f19 = fd2Var.L1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            u77 u77Var2 = this.L;
            if (u77Var2 != null) {
                t77 t77Var2 = u77Var2.m;
                if (t77Var2.j) {
                    f17 += t77Var2.g;
                }
            }
            if (fd2Var.x0) {
                f17 += this.xd;
            }
            boolean I32 = I3();
            z77 z77Var2 = this.Q5;
            if (I32) {
                if (z77Var2.O5()) {
                    b23 = b2("drawableMsgStickerViews");
                } else {
                    b23 = etb.a4;
                }
            } else if (!z77Var2.O3()) {
                if (z) {
                    b23 = etb.N3;
                } else {
                    b23 = etb.M3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                b23 = b2(str2);
            }
            float r3 = tf0.r(b23, f17, gl.M(1.5f) + d2, etb.T2.getTextSize() - gl.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((gl.M(3.0f) + b23.getIntrinsicWidth()) + this.ra) / 2.0f) + f17, b23.getBounds().centerY());
            }
            b23.setAlpha((int) (f12 * 255.0f));
            b23.draw(canvas);
            b23.setAlpha(255);
            if (fd2Var.e2 != null) {
                canvas.save();
                etb.T2.setAlpha((int) ((d - fd2Var.L1) * alpha));
                canvas.translate(f17 + r3 + gl.M(3.0f), d2);
                mua.g(canvas, fd2Var.e2);
                canvas.restore();
                etb.T2.setAlpha((int) (alpha * fd2Var.L1));
            }
            canvas.save();
            canvas.translate(f17 + r3 + gl.M(3.0f), d2);
            mua.g(canvas, this.qa);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.ra + r3 + gl.M(f6) + f13;
            if (fd2Var.e2 != null) {
                etb.T2.setAlpha(alpha);
            }
            fd2Var.M = f17;
        }
        boolean z11 = this.q6;
        if (!z11 && !fd2Var.C) {
            return;
        }
        boolean z12 = fd2Var.i1;
        if (z12) {
            f9 = this.P9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = fd2Var.C;
        if (z13 && z11) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z13 && !z11) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (!this.Lb && z12 && !z6) {
            float f21 = fd2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = fd2Var.L1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        u77 u77Var3 = this.L;
        if (u77Var3 != null) {
            t77 t77Var3 = u77Var3.m;
            if (t77Var3.j) {
                f20 += t77Var3.g;
            }
        }
        if (fd2Var.x0) {
            f20 += this.xd;
        }
        boolean I33 = I3();
        z77 z77Var3 = this.Q5;
        if (I33) {
            if (z77Var3.O5()) {
                b22 = b2("drawableMsgStickerPinned");
            } else {
                b22 = etb.Z3;
            }
        } else if (!z77Var3.O3()) {
            if (z) {
                b22 = etb.V3;
            } else {
                b22 = etb.U3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            b22 = b2(str);
        }
        if (fd2Var.C) {
            boolean z14 = this.q6;
            float f23 = fd2Var.L1;
            float f24 = f12 * 255.0f;
            if (z14) {
                b22.setAlpha((int) (f24 * f23));
                r = tf0.r(b22, f20, d2, etb.T2.getTextSize() + gl.M(1.0f));
            } else {
                b22.setAlpha((int) ((1.0f - f23) * f24));
                r = tf0.r(b22, f20, d2, etb.T2.getTextSize() + gl.M(1.0f));
            }
        } else {
            b22.setAlpha((int) (f12 * 255.0f));
            r = tf0.r(b22, f20, d2, etb.T2.getTextSize() + gl.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (r / 2.0f) + f20, b22.getBounds().centerY());
        }
        b22.draw(canvas);
        b22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        fd2Var.D = f20;
    }

    public final boolean D2() {
        TLRPC.Chat chat = this.Ha;
        if (chat != null) {
            return chat.verified;
        }
        TLRPC.User user = this.Fa;
        if (user != null && user.verified) {
            return true;
        }
        return false;
    }

    public final void D3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        bq9 bq9Var;
        fd2 fd2Var;
        w77 w77Var;
        z77 z77Var;
        this.Dc = i;
        this.Fc = i2;
        this.Gc = i3;
        this.L0 = i4;
        this.M0 = i5;
        this.Ic = f2;
        this.Hc = f;
        this.pb = i5;
        this.qb = i6;
        this.rb = i7;
        this.Ec = i8;
        if ((!this.I5.isEmpty() || (this.w != null && (z77Var = this.Q5) != null && z77Var.D == 27)) && this.ob != f2) {
            invalidate();
        }
        this.ob = f2;
        if (i3 != this.M0 || f != this.N0) {
            this.N0 = f;
            this.M0 = i3;
        }
        if (this.Q5 != null && i2() && this.Q5.O5()) {
            invalidate();
        }
        z77 z77Var2 = this.Q5;
        if (z77Var2 != null && z77Var2.B2 != null) {
            int i11 = i - this.u0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.Q5.B2.size();
                fd2Var = this.vb;
                if (i12 >= size || ((w77) this.Q5.B2.get(i12)).r(this.Q5.B2, fd2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.Q5.B2.size()) {
                float r = ((w77) this.Q5.B2.get(i13)).r(this.Q5.B2, fd2Var);
                float l = w77Var.f + r + w77Var.l(fd2Var) + w77Var.h;
                float f3 = i11;
                if (q2(r, l, f3, i11 + i2)) {
                    if (i15 == -1) {
                        i15 = i13;
                    }
                    i14++;
                    i16 = i13;
                } else if (r > f3) {
                    break;
                }
                i13++;
            }
            if (this.E0 == i16 && this.F0 == i15 && this.G0 == i14) {
                if (this.Na != null) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= this.Na.a.size()) {
                            break;
                        }
                        bm bmVar = (bm) this.Na.a.get(i17);
                        if (bmVar != null && bmVar.n) {
                            float y = (0.0f - getY()) - bmVar.r;
                            float y2 = (this.n - getY()) - bmVar.r;
                            Rect rect = bmVar.e;
                            if (rect.bottom >= y && rect.top <= y2) {
                                invalidate();
                                break;
                            }
                        }
                        i17++;
                    }
                }
            } else {
                this.E0 = i16;
                this.F0 = i15;
                this.G0 = i14;
                invalidate();
            }
        }
        z77 z77Var3 = this.Q5;
        if (z77Var3 != null && (bq9Var = z77Var3.y2) != null) {
            ArrayList arrayList = bq9Var.g;
            int i18 = i - this.u0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                xo9 xo9Var = (xo9) arrayList.get(i21);
                if (xo9Var.T || xo9Var.U) {
                    float f4 = xo9Var.P;
                    float f5 = i18 + i2;
                    if (q2(f4, xo9Var.J() + f4, i18, f5)) {
                        if (i19 == -1) {
                            i19 = i21;
                        }
                        i20 = i21;
                    } else if (f4 > f5) {
                        break;
                    }
                }
            }
            if (this.H0 != i19 || this.I0 != i20) {
                this.H0 = i19;
                this.I0 = i20;
                invalidate();
            }
        }
        ArrayList arrayList2 = this.Q4;
        if (!arrayList2.isEmpty()) {
            int i22 = -1;
            int i23 = -1;
            for (int i24 = 0; i24 < arrayList2.size(); i24++) {
                xc2 xc2Var = (xc2) arrayList2.get(i24);
                int i25 = xc2Var.b + this.hb;
                if (q2(i25, i25 + xc2Var.c, this.Dc, i10 + this.Fc)) {
                    if (i23 == -1) {
                        i23 = i24;
                    }
                    i22 = i24;
                }
            }
            if (this.T4 != i22 || this.S4 != i23) {
                this.T4 = i22;
                this.S4 = i23;
                invalidate();
            }
        }
        if (this.V8) {
            if (Math.abs(this.g9 - Math.max(Math.min(gl.M(4.0f) + (-this.Ec), this.e9 - gl.M(42.0f)), gl.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        p99 p99Var = this.O;
        int i26 = p99Var.c;
        boolean q2 = q2(i26, i26 + p99Var.m, this.Dc, i9 + this.Fc);
        if (this.V4 != q2) {
            this.V4 = q2;
            invalidate();
        }
    }

    public final int E() {
        if (this.w1) {
            return 4;
        }
        return 8;
    }

    public final void E0(boolean z) {
        float f;
        z77 z77Var;
        z77 z77Var2;
        TLRPC.PhotoSize photoSize;
        String str;
        int i;
        RadialProgress2 radialProgress2;
        int i2;
        z77 z77Var3;
        if (this.fb != null && this.Q5.o4() && this.Q5.t2() && !this.Q5.l5() && !this.Q5.O0) {
            this.fb.U0(this);
            return;
        }
        z77 z77Var4 = this.Q5;
        if (z77Var4 != null && !z77Var4.M2()) {
            this.Q5.P = true;
        }
        int i3 = this.O3;
        RadialProgress2 radialProgress22 = this.R0;
        int i4 = this.a6;
        ml mlVar = this.U0;
        RadialProgress2 radialProgress23 = this.Q0;
        if (i3 == 0 && (!this.z1 || z)) {
            byte b = this.M1;
            if (b != 3 && b != 5 && (b != 7 || (z77Var3 = this.Q5) == null || !z77Var3.S4() || !this.Q5.z0)) {
                if (z) {
                    radialProgress22.o(false, 0.0f);
                } else {
                    radialProgress23.o(false, 0.0f);
                }
                if (this.e4 != null && (mlVar.E() || this.f4 == null)) {
                    photoSize = this.e4;
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !"s".equals(photoSize.type)) {
                        str = this.h4;
                    } else {
                        str = this.i4;
                    }
                } else {
                    photoSize = this.f4;
                    str = this.i4;
                }
                if (z77.Q5(this.Q5.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                z77 z77Var5 = this.Q5;
                int i5 = z77Var5.D;
                if (i5 != 1 && i5 != 20) {
                    if (i5 == 8) {
                        ud4.H(i4).Z(this.N1, this.Q5, 2, 0);
                        if (this.Q5.H0 > 0) {
                            z0(this.N1);
                        }
                        radialProgress2 = radialProgress23;
                    } else if (this.Lb) {
                        if (z77Var5.k4()) {
                            ud4 H = ud4.H(i4);
                            TLRPC.Document F0 = this.Q5.F0();
                            z77 z77Var6 = this.Q5;
                            if (z77.Q5(z77Var6.k)) {
                                i2 = 2;
                            } else {
                                i2 = 1;
                            }
                            H.Z(F0, z77Var6, 2, i2);
                            radialProgress2 = radialProgress23;
                        } else {
                            z77 z77Var7 = this.Q5;
                            z77Var7.h0 = 2.0f;
                            TLRPC.Document F02 = z77Var7.F0();
                            mlVar.r = true;
                            String str2 = str;
                            radialProgress2 = radialProgress23;
                            mlVar.Z(iq5.b(F02), null, iq5.f(photoSize, F02), str2, null, F02.size, null, this.Q5, 0);
                        }
                        this.yb = true;
                        invalidate();
                    } else {
                        radialProgress2 = radialProgress23;
                        if (i5 == 9) {
                            ud4.H(i4).Z(this.N1, this.Q5, 2, 0);
                            if (this.Q5.H0 > 0) {
                                z0(this.N1);
                            }
                        } else {
                            byte b2 = this.M1;
                            if (b2 == 4) {
                                ud4.H(i4).Z(this.N1, this.Q5, 1, i);
                                z77 z77Var8 = this.Q5;
                                if (z77Var8.H0 > 0) {
                                    z0(z77Var8.F0());
                                }
                            } else if (i5 == 0 && b2 != 0) {
                                if (b2 == 2) {
                                    mlVar.r = true;
                                    mlVar.Z(iq5.b(this.N1), null, iq5.c(this.e4, this.N1), this.i4, null, this.N1.size, null, this.Q5, i);
                                    z77 z77Var9 = this.Q5;
                                    z77Var9.h0 = 2.0f;
                                    if (z77Var9.H0 > 0) {
                                        z0(z77Var9.F0());
                                    }
                                } else if (b2 == 1) {
                                    ud4.H(i4).Z(this.N1, this.Q5, 2, 0);
                                } else if (b2 == 8) {
                                    mlVar.Z(iq5.b(this.N1), this.h4, iq5.c(this.e4, this.N1), "b1", null, 0L, "jpg", this.Q5, 1);
                                }
                            } else {
                                mlVar.r = true;
                                mlVar.Z(iq5.f(this.e4, this.d4), this.h4, iq5.f(this.f4, this.d4), this.i4, this.g4, 0L, null, this.Q5, 0);
                            }
                        }
                    }
                } else {
                    radialProgress2 = radialProgress23;
                    mlVar.r = true;
                    mlVar.Z(iq5.f(this.e4, this.d4), this.h4, iq5.f(this.f4, this.d4), this.i4, this.g4, this.e4.size, null, this.Q5, i);
                }
                this.Q5.l1 = false;
                this.O3 = 1;
                if (z) {
                    radialProgress22.setIcon(14, false, true);
                } else {
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                }
                invalidate();
                return;
            }
            if (this.X3 == 0) {
                ud4.H(i4).Z(this.N1, this.Q5, 2, 0);
                this.Q5.l1 = false;
            }
            if (this.fb.n2(this, this.Q5)) {
                if (this.W3 == 2 && this.X3 != 1) {
                    this.X3 = 1;
                    radialProgress23.o(false, 0.0f);
                    radialProgress23.k(getMiniIconForCurrentState(), false, true);
                }
                W3();
                this.O3 = 1;
                radialProgress23.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (i3 == 1 && (!this.z1 || z)) {
            mlVar.r = false;
            byte b3 = this.M1;
            if (b3 != 3 && b3 != 5 && (b3 != 7 || (z77Var2 = this.Q5) == null || !z77Var2.S4())) {
                if (this.Q5.N3() && !this.z1 && (this.Q5.n4() || this.Q5.Y2())) {
                    if (radialProgress23.i.q != 6) {
                        this.fb.y1(this);
                        return;
                    }
                    return;
                }
                z77 z77Var10 = this.Q5;
                z77Var10.l1 = true;
                byte b4 = this.M1;
                if (b4 != 2 && b4 != 4 && b4 != 1 && b4 != 8) {
                    int i6 = z77Var10.D;
                    if (i6 != 0 && i6 != 1 && i6 != 20 && i6 != 8 && i6 != 5) {
                        if (i6 == 9) {
                            ud4.H(i4).g(this.Q5.F0());
                        }
                    } else {
                        hq5 z2 = hq5.z();
                        String str3 = mlVar.R;
                        if (str3 != null) {
                            z2.s.c(new lp5(z2, str3, (byte) 3));
                        }
                        mlVar.c();
                    }
                } else {
                    ud4.H(i4).g(this.N1);
                }
                this.O3 = 0;
                if (z) {
                    radialProgress22.setIcon(2, false, true);
                } else {
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                }
                invalidate();
            } else if (MediaController.z().U(this.Q5, true)) {
                this.O3 = 0;
                radialProgress23.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (i3 == 2) {
            z77 z77Var11 = this.Q5;
            if (z77Var11 != null && z77Var11.D == 23) {
                this.fb.r0(this, 0.0f, 0.0f, false);
            } else if (this.M1 == 7 && z77Var11 != null && z77Var11.S4()) {
                if (this.X3 == 0) {
                    ud4.H(i4).Z(this.N1, this.Q5, 2, 0);
                    this.Q5.l1 = false;
                }
                if (this.fb.n2(this, this.Q5)) {
                    if (this.W3 == 2 && this.X3 != 1) {
                        this.X3 = 1;
                        radialProgress23.o(false, 0.0f);
                        radialProgress23.k(getMiniIconForCurrentState(), false, true);
                    }
                    W3();
                    this.O3 = 1;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
                if (this.Lb) {
                    this.yb = true;
                    invalidate();
                }
            } else {
                byte b5 = this.M1;
                if (b5 != 3 && b5 != 5) {
                    if (this.Lb) {
                        z77 z77Var12 = MediaController.z().v0;
                        if (z77Var12 == null || !z77Var12.g4()) {
                            mlVar.u0 = true;
                            mlVar.w0(false);
                        }
                    } else {
                        mlVar.u0 = true;
                        mlVar.w0(false);
                    }
                    this.Q5.h0 = 0.0f;
                    this.O3 = -1;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    return;
                }
                radialProgress23.o(false, 0.0f);
                ud4.H(i4).Z(this.N1, this.Q5, 2, 0);
                this.Q5.l1 = false;
                this.O3 = 4;
                radialProgress23.setIcon(getIconForCurrentState(), true, true);
                invalidate();
            }
        } else if (i3 != 3 && i3 != 0) {
            if (i3 == 4) {
                byte b6 = this.M1;
                if (b6 == 3 || b6 == 5 || (b6 == 7 && (z77Var = this.Q5) != null && z77Var.S4())) {
                    if ((this.Q5.N3() && (this.Q5.n4() || this.Q5.Y2())) || this.Q5.m4()) {
                        sc2 sc2Var = this.fb;
                        if (sc2Var != null && radialProgress23.i.q != 6) {
                            sc2Var.y1(this);
                            return;
                        }
                        return;
                    }
                    this.Q5.l1 = true;
                    ud4.H(i4).g(this.N1);
                    this.O3 = 2;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
            }
        } else {
            if (this.W3 == 2 && this.X3 != 1) {
                this.X3 = 1;
                f = 0.0f;
                radialProgress23.o(false, 0.0f);
                radialProgress23.k(getMiniIconForCurrentState(), false, true);
            } else {
                f = 0.0f;
            }
            sc2 sc2Var2 = this.fb;
            if (sc2Var2 != null) {
                sc2Var2.r0(this, f, f, false);
            }
        }
    }

    public final void E1(Canvas canvas, float f, Runnable runnable) {
        y67 y67Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.R4()) {
            RadialProgress2 radialProgress2 = this.Q0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            dp6 dp6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((gl.V1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * gl.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((gl.V1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * gl.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = gl.P;
            rectF3.set(rectF2);
            rectF3.inset(-gl.M(1.0f), -gl.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (A2()) {
                y67Var = this.M6;
            } else {
                y67Var = this.L6;
            }
            dp6Var.B = y67Var;
            radialProgress2.j.B = y67Var;
            radialProgress2.I = f;
            runnable.run();
            if (this.a1 == null) {
                Paint paint2 = new Paint(1);
                this.a1 = paint2;
                f2 = 1.0f;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            } else {
                f2 = 1.0f;
            }
            if (f < f2) {
                canvas2.save();
                float f3 = f2 - f;
                float f4 = 0.7f * f3;
                canvas2.scale(f4, f4, rectF2.centerX(), gl.S1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.b1 == null) {
                    t69 t69Var = new t69(2131624022, gl.M(32.0f), gl.M(32.0f), true, null);
                    this.b1 = t69Var;
                    t69Var.M(this);
                    this.b1.E(true);
                    this.b1.F(1);
                    this.b1.start();
                }
                this.b1.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (this.c1 == null) {
                    i = 1;
                    this.c1 = new Paint(1);
                } else {
                    i = 1;
                }
                if (this.d1 == null) {
                    Paint paint3 = new Paint(i);
                    this.d1 = paint3;
                    paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                if (this.e1 == null) {
                    Paint paint4 = new Paint(i);
                    this.e1 = paint4;
                    paint4.setStyle(Paint.Style.STROKE);
                }
                int i3 = radialProgress2.u;
                if (i3 >= 0) {
                    i2 = etb.v0(i3, this.dc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.c1.setColor(i2);
                this.e1.setColor(i2);
                dp6Var.a(false);
                this.c1.setShader(dp6Var.d.getShader());
                this.e1.setShader(dp6Var.d.getShader());
                rectF3.set(this.b1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.c1);
                this.b1.l(canvas, this.d1, false, 0L, 0);
                canvas.restore();
                canvas.restore();
                this.e1.setAlpha((int) (255.0f * f3));
                this.e1.setStrokeWidth(gl.M(1.66f));
                RectF rectF4 = this.c4;
                rectF4.set(rectF2);
                rectF4.inset(gl.M(3.0f), gl.M(3.0f));
                s3a s3aVar = this.E4;
                canvas.drawArc(rectF4, -90.0f, (1.0f - s3aVar.K) * (-360.0f), false, this.e1);
                yxb yxbVar = this.m5;
                if (yxbVar == null) {
                    yxbVar = new yxb();
                    this.m5 = yxbVar;
                }
                yxbVar.a((1.0f - s3aVar.K) * (-360.0f), f3, canvas, this.e1, rectF4);
                canvas2 = canvas;
            } else {
                t69 t69Var2 = this.b1;
                if (t69Var2 != null) {
                    t69Var2.x(true);
                    this.b1 = null;
                    if (this.m5 != null) {
                        this.m5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, gl.M((f * 1.5f) + 10.0f) * f, this.a1);
            canvas2.restore();
            if (this.Z0 == null) {
                cc1 cc1Var = new cc1(3);
                this.Z0 = cc1Var;
                z = false;
                cc1Var.g(-1, 0, 0);
                cc1 cc1Var2 = this.Z0;
                cc1Var2.i = 14.0f;
                cc1Var2.e(10.0f);
                this.Z0.a.setStrokeWidth(gl.O(1.5f));
                z2 = true;
                this.Z0.f(1, false, false);
                this.Z0.j = -gl.O(0.33f);
                this.Z0.k = gl.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            cc1 cc1Var3 = this.Z0;
            cc1Var3.i = f * 14.0f;
            cc1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - gl.M(10.0f), sin - gl.M(10.0f), gl.M(10.0f) + cos, gl.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, gl.M(10.0f) * f, paint);
            cc1 cc1Var4 = this.Z0;
            if (gl.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            cc1Var4.d(z2);
            cc1 cc1Var5 = this.Z0;
            cc1Var5.n = cos;
            cc1Var5.o = sin;
            cc1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean E2(float f) {
        if (this.L6 != null) {
            int i = this.N6;
            if (f >= i && f <= i + this.O6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void E3(int r21, defpackage.z77 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.E3(int, z77):void");
    }

    public final boolean F(MotionEvent motionEvent) {
        RectF rectF;
        sc2 sc2Var;
        rf0 rf0Var;
        boolean z = false;
        if (this.m9 != null && (rectF = this.p9) != null && (this.wa != null || this.xa != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.m9.getText());
                wm0[] wm0VarArr = (wm0[]) spannableString.getSpans(0, spannableString.length(), wm0.class);
                if (contains && wm0VarArr != null && wm0VarArr.length > 0) {
                    z = true;
                }
                this.X2 = z;
                if (z && (rf0Var = this.Z2) != null) {
                    rf0Var.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.Z2.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.X2 && (sc2Var = this.fb) != null) {
                    sc2Var.l(this);
                }
                rf0 rf0Var2 = this.Z2;
                if (rf0Var2 != null) {
                    rf0Var2.setState(StateSet.NOTHING);
                }
                this.X2 = false;
            }
            return this.X2;
        }
        this.X2 = false;
        return false;
    }

    public final void F0() {
        int i;
        int i2;
        int i3 = this.X3;
        int i4 = this.a6;
        RadialProgress2 radialProgress2 = this.Q0;
        if (i3 == 0) {
            this.X3 = 1;
            radialProgress2.o(false, 0.0f);
            z77 z77Var = this.Q5;
            if (z77Var != null && !z77Var.M2()) {
                this.Q5.P = true;
            }
            byte b = this.M1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    z0(this.N1);
                    ud4 H = ud4.H(i4);
                    TLRPC.Document document = this.N1;
                    z77 z77Var2 = this.Q5;
                    if (z77.Q5(z77Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    H.Z(document, z77Var2, 2, i2);
                    this.Q5.l1 = false;
                }
            } else {
                ud4 H2 = ud4.H(i4);
                TLRPC.Document document2 = this.N1;
                z77 z77Var3 = this.Q5;
                if (z77.Q5(z77Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                H2.Z(document2, z77Var3, 2, i);
                this.Q5.l1 = false;
            }
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        } else if (i3 == 1) {
            byte b2 = this.M1;
            if ((b2 == 3 || b2 == 5 || b2 == 7) && MediaController.z().H(this.Q5)) {
                MediaController.z().m(true, true, false, false);
            }
            this.X3 = 0;
            this.Q5.l1 = true;
            ud4.H(i4).g(this.N1);
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final ic2 F1() {
        ic2 ic2Var = this.K4;
        if (ic2Var == null) {
            ic2 ic2Var2 = new ic2(this);
            this.K4 = ic2Var2;
            return ic2Var2;
        }
        return ic2Var;
    }

    public final void F3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.Q5.O3()) {
            TextPaint textPaint = etb.o2;
            int i5 = etb.Wc;
            textPaint.setColor(etb.v0(i5, this.dc));
            etb.x2.setColor(etb.v0(i5, this.dc));
            etb.p2.setColor(etb.v0(i5, this.dc));
            etb.q2.setColor(etb.v0(i5, this.dc));
            etb.r2.setColor(etb.v0(i5, this.dc));
            TextPaint textPaint2 = etb.x2;
            TextPaint textPaint3 = etb.Z2;
            TextPaint textPaint4 = etb.a3;
            TextPaint textPaint5 = etb.o2;
            TextPaint textPaint6 = etb.p2;
            TextPaint textPaint7 = etb.q2;
            TextPaint textPaint8 = etb.r2;
            int v0 = etb.v0(etb.Yc, this.dc);
            textPaint8.linkColor = v0;
            textPaint7.linkColor = v0;
            textPaint6.linkColor = v0;
            textPaint5.linkColor = v0;
            textPaint4.linkColor = v0;
            textPaint3.linkColor = v0;
            textPaint2.linkColor = v0;
        } else {
            TextPaint textPaint9 = etb.o2;
            int i6 = etb.Vc;
            textPaint9.setColor(etb.v0(i6, this.dc));
            etb.x2.setColor(etb.v0(i6, this.dc));
            etb.p2.setColor(etb.v0(i6, this.dc));
            etb.q2.setColor(etb.v0(i6, this.dc));
            etb.r2.setColor(etb.v0(i6, this.dc));
            TextPaint textPaint10 = etb.x2;
            TextPaint textPaint11 = etb.Z2;
            TextPaint textPaint12 = etb.a3;
            TextPaint textPaint13 = etb.o2;
            TextPaint textPaint14 = etb.p2;
            TextPaint textPaint15 = etb.q2;
            TextPaint textPaint16 = etb.r2;
            int v02 = etb.v0(etb.Xc, this.dc);
            textPaint16.linkColor = v02;
            textPaint15.linkColor = v02;
            textPaint14.linkColor = v02;
            textPaint13.linkColor = v02;
            textPaint12.linkColor = v02;
            textPaint11.linkColor = v02;
            textPaint10.linkColor = v02;
        }
        if (this.N1 != null) {
            byte b = this.M1;
            oc2 oc2Var = this.D4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.Q5.O3()) {
                        int v03 = etb.v0(etb.nc, this.dc);
                        int v04 = etb.v0(etb.oc, this.dc);
                        int i7 = etb.qc;
                        oc2Var.f(v03, v04, etb.v0(i7, this.dc), etb.v0(i7, this.dc), etb.v0(etb.pc, this.dc));
                    } else if (this.R1 && this.o8 != null) {
                        int b2 = etb.b(etb.v0(etb.le, this.dc), this.o8.h());
                        int b3 = etb.b(etb.v0(etb.me, this.dc), this.o8.h());
                        int i8 = etb.oe;
                        oc2Var.f(b2, b3, etb.b(etb.v0(i8, this.dc), this.o8.h()), etb.b(etb.v0(i8, this.dc), this.o8.h()), etb.b(etb.v0(etb.ne, this.dc), this.o8.h()));
                    } else {
                        int v05 = etb.v0(etb.le, this.dc);
                        int v06 = etb.v0(etb.me, this.dc);
                        int i9 = etb.oe;
                        oc2Var.f(v05, v06, etb.v0(i9, this.dc), etb.v0(i9, this.dc), etb.v0(etb.ne, this.dc));
                    }
                }
            } else {
                boolean O3 = this.Q5.O3();
                s3a s3aVar = this.E4;
                if (O3) {
                    int v07 = etb.v0(etb.rc, this.dc);
                    int v08 = etb.v0(etb.tc, this.dc);
                    int v09 = etb.v0(etb.sc, this.dc);
                    s3aVar.p = v07;
                    s3aVar.q = v08;
                    s3aVar.r = v09;
                    int v010 = etb.v0(etb.nc, this.dc);
                    int v011 = etb.v0(etb.oc, this.dc);
                    int i10 = etb.qc;
                    oc2Var.f(v010, v011, etb.v0(i10, this.dc), etb.v0(i10, this.dc), etb.v0(etb.pc, this.dc));
                } else if (this.R1 && this.o8 != null) {
                    int b4 = etb.b(etb.v0(etb.pe, this.dc), this.o8.h());
                    int b5 = etb.b(etb.v0(etb.re, this.dc), this.o8.h());
                    int b6 = etb.b(etb.v0(etb.qe, this.dc), this.o8.h());
                    s3aVar.p = b4;
                    s3aVar.q = b5;
                    s3aVar.r = b6;
                    int b7 = etb.b(etb.v0(etb.le, this.dc), this.o8.h());
                    int b8 = etb.b(etb.v0(etb.me, this.dc), this.o8.h());
                    int i11 = etb.oe;
                    oc2Var.f(b7, b8, etb.b(etb.v0(i11, this.dc), this.o8.h()), etb.b(etb.v0(i11, this.dc), this.o8.h()), etb.b(etb.v0(etb.ne, this.dc), this.o8.h()));
                } else {
                    int v012 = etb.v0(etb.pe, this.dc);
                    int v013 = etb.v0(etb.re, this.dc);
                    int v014 = etb.v0(etb.qe, this.dc);
                    s3aVar.p = v012;
                    s3aVar.q = v013;
                    s3aVar.r = v014;
                    int v015 = etb.v0(etb.le, this.dc);
                    int v016 = etb.v0(etb.me, this.dc);
                    int i12 = etb.oe;
                    oc2Var.f(v015, v016, etb.v0(i12, this.dc), etb.v0(i12, this.dc), etb.v0(etb.ne, this.dc));
                }
            }
        }
        z77 z77Var = this.Q5;
        if (z77Var.D == 5) {
            TextPaint textPaint17 = etb.T2;
            if (v2()) {
                if (this.Q5.O3()) {
                    i3 = etb.jc;
                } else {
                    i3 = etb.ee;
                }
            } else {
                i3 = etb.Zc;
            }
            int v017 = etb.v0(i3, this.dc);
            boolean A2 = A2();
            z77 z77Var2 = this.Q5;
            if (A2) {
                if (z77Var2.O3()) {
                    i4 = etb.ec;
                } else {
                    i4 = etb.fe;
                }
            } else if (z77Var2.O3()) {
                i4 = etb.jc;
            } else {
                i4 = etb.ee;
            }
            textPaint17.setColor(yn2.f(getVideoTranscriptionProgress(), v017, etb.v0(i4, this.dc)));
        } else if (this.C6) {
            if (z77Var.O5()) {
                etb.T2.setColor(etb.v0(etb.Zc, this.dc));
            } else {
                etb.T2.setColor(etb.v0(etb.be, this.dc));
            }
        } else if (z77Var.O3()) {
            TextPaint textPaint18 = etb.T2;
            if (A2()) {
                i2 = etb.ec;
            } else {
                i2 = etb.jc;
            }
            textPaint18.setColor(etb.v0(i2, this.dc));
        } else {
            TextPaint textPaint19 = etb.T2;
            if (A2()) {
                i = etb.fe;
            } else {
                i = etb.ee;
            }
            textPaint19.setColor(etb.v0(i, this.dc));
        }
    }

    public final boolean G(MotionEvent motionEvent) {
        sc2 sc2Var;
        if (this.m9 == null || (sc2Var = this.fb) == null || !sc2Var.b()) {
            return false;
        }
        boolean contains = this.n9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.o9 == null) {
            this.o9 = new h51(this);
        }
        if (motionEvent.getAction() == 0) {
            this.o9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.o9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.o9.i) {
                this.fb.J1(this);
            }
            this.o9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.o9.c(false);
        }
        return this.o9.i;
    }

    public final void G0() {
        z77 z77Var = this.Q5;
        if (z77Var != null) {
            z77Var.L0 = !z77Var.L0;
            sc2 sc2Var = this.fb;
            if (sc2Var != null) {
                sc2Var.o1(this, true);
            }
        }
    }

    public final bd2 G1() {
        bd2 bd2Var = this.Y0;
        if (bd2Var == null) {
            bd2 bd2Var2 = new bd2(this);
            this.Y0 = bd2Var2;
            return bd2Var2;
        }
        return bd2Var;
    }

    public final boolean G2() {
        if (this.R5 != null) {
            return this.W5;
        }
        return this.I;
    }

    public final boolean G3() {
        u77 u77Var;
        z77 z77Var = this.Q5;
        if (z77Var != null && !z77Var.t1 && !z77Var.q4()) {
            r77 r77Var = this.M;
            if ((r77Var == null || ((u77Var = this.L) != null && u77Var.i && (r77Var.l & 8) == 0)) && !this.vb.x0) {
                if (!this.y || !z77.Q4(this.Q5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean H(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.H(android.view.MotionEvent):boolean");
    }

    public final void H0(Canvas canvas, float f) {
        ArrayList arrayList;
        float f2;
        float f3;
        if (this.m3 == null) {
            return;
        }
        float f4 = this.t3;
        float f5 = this.s3;
        fd2 fd2Var = this.vb;
        if (fd2Var.x0) {
            if (fd2Var.D0) {
                f4 -= getTranslationY();
                f3 = fd2Var.h0;
            } else if (fd2Var.t0) {
                float f6 = fd2Var.L1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (fd2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * fd2Var.s0);
            } else if (!z77.Q4(this.Q5.k) || !TextUtils.isEmpty(this.Q5.z)) {
                f3 = fd2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (fd2Var.b1) {
            float f11 = fd2Var.L1;
            if (f11 != 1.0f) {
                x77 x77Var = fd2Var.c1;
                if (x77Var != null) {
                    arrayList = x77Var.e;
                } else {
                    arrayList = null;
                }
                cm cmVar = fd2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (x77Var != null) {
                    f2 = x77Var.d;
                } else {
                    f2 = 0.0f;
                }
                I0(f8, f9, canvas, arrayList, cmVar, false, f12, f2, true);
                x77 x77Var2 = this.m3;
                if (x77Var2 != null) {
                    arrayList2 = x77Var2.e;
                }
                ArrayList arrayList3 = arrayList2;
                cm cmVar2 = this.Na;
                float f13 = f * fd2Var.L1;
                if (x77Var2 != null) {
                    f10 = x77Var2.d;
                }
                I0(f8, f9, canvas, arrayList3, cmVar2, true, f13, f10, true);
                return;
            }
        }
        x77 x77Var3 = this.m3;
        if (x77Var3 != null) {
            arrayList2 = x77Var3.e;
        }
        ArrayList arrayList4 = arrayList2;
        cm cmVar3 = this.Na;
        if (x77Var3 != null) {
            f10 = x77Var3.d;
        }
        I0(f8, f9, canvas, arrayList4, cmVar3, true, f, f10, true);
    }

    public final boolean H1(vc2 vc2Var, j96 j96Var, Layout layout, int i) {
        if (layout == null || !(layout.getText() instanceof Spanned)) {
            return false;
        }
        Spanned spanned = (Spanned) layout.getText();
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= characterStyleArr.length) {
                    break;
                } else if (characterStyleArr[i2] == this.A4) {
                    vc2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (vc2Var.b != i) {
            return false;
        }
        j96Var.rewind();
        int spanStart = spanned.getSpanStart(this.A4);
        int spanEnd = spanned.getSpanEnd(this.A4);
        j96Var.c = true;
        j96Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, j96Var);
        j96Var.a();
        this.y4.k();
        return true;
    }

    public final boolean H2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        z77 z77Var = this.Q5;
        if (!z77Var.l2) {
            if (z77.B0(z77Var.k) != 489000 || (message = this.Q5.k) == null || message.fwd_from == null) {
                if (!this.Q5.q4() && !this.Q5.v3()) {
                    if (!this.g6 || this.v6) {
                        TLRPC.Message message2 = this.Q5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || bh3.n(peer) != bh3.n(this.Q5.k.peer_id)) {
                            if (!x2()) {
                                if (!this.v6 || this.Q5.D != 0) {
                                    if (!this.F && this.v9 && this.f6) {
                                        if (this.Q5.O3()) {
                                            if ((this.Q5.z4() && this.Q5.o3()) || this.Q5.j2) {
                                                return true;
                                            }
                                        } else {
                                            return true;
                                        }
                                    }
                                    if (!this.Q5.y3() || this.Q5.k.fwd_from.from_id != null) {
                                        return false;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean H3() {
        if (!w2()) {
            if ((this.L == null || (this.M.l & 4) != 0) && !this.R1) {
                z77 z77Var = this.Q5;
                if (z77Var != null) {
                    if (!z77Var.j2 && !z77Var.q4()) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean I(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.I(android.view.MotionEvent):boolean");
    }

    public final void I0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.cm r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.I0(float, float, android.graphics.Canvas, java.util.ArrayList, cm, boolean, float, float, boolean):void");
    }

    public final boolean I1(vc2 vc2Var, j96 j96Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (H1(vc2Var, j96Var, ((w77) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean I2(z77 z77Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = z77Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            sc2 sc2Var = this.fb;
            if (sc2Var == null || sc2Var.N()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean I3() {
        z77 z77Var;
        z77 z77Var2;
        byte b = this.Ib;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!v2()) {
            if (!g4() && ((!this.C6 || ((this.m3 != null && !this.w1) || (!this.O.p && ((z77Var2 = this.Q5) == null || (!z77Var2.M2() && !this.Q5.g4()))))) && ((z77Var = this.Q5) == null || z77Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    public final boolean J(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.x7) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            r77 r77Var = this.M;
            if (r77Var != null) {
                int i = r77Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof yc2)) {
                            yc2 yc2Var = (yc2) childAt;
                            if (yc2Var.x7 && yc2Var.L == this.L) {
                                int i3 = yc2Var.M.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - yc2Var.getLeft(), (P1(motionEvent) + getTop()) - yc2Var.getTop(), 0);
                                    boolean J = yc2Var.J(obtain);
                                    obtain.recycle();
                                    return J;
                                }
                            }
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            Drawable[] drawableArr = this.J2;
            if (action == 0) {
                if (this.y7.contains(x, P1)) {
                    if (this.Q5.p4()) {
                        this.L2[1] = 2;
                        this.z7 = true;
                        Drawable drawable2 = drawableArr[1];
                        if (drawable2 != null) {
                            drawable2.setHotspot(x, P1);
                            drawableArr[1].setState(this.N2);
                        }
                        t2();
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.z7) {
                    sc2 sc2Var = this.fb;
                    if (sc2Var != null) {
                        if (this.u6) {
                            sc2Var.Z0(this);
                        } else {
                            sc2Var.F0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.z7 = false;
                    t2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.z7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, P1);
            }
        }
        return false;
    }

    public final void J0(Canvas canvas, float f) {
        gm7 gm7Var;
        z77 z77Var = this.Q5;
        if (z77Var != null && !z77Var.q4()) {
            float f2 = this.u0;
            fd2 fd2Var = this.vb;
            if (fd2Var.m2) {
                float f3 = fd2Var.o2;
                float f4 = fd2Var.L1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (fd2Var.L1 != 1.0f && fd2Var.H0 && ((gm7Var = this.Nc) == null || !gm7Var.h)) {
                canvas.save();
                y67 y67Var = this.L6;
                if (y67Var != null) {
                    Rect bounds = y67Var.getBounds();
                    if (this.Q5.O3() && !this.C6 && !this.G) {
                        canvas.clipRect(gl.M(4.0f) + bounds.left, gl.M(4.0f) + bounds.top, bounds.right - gl.M(10.0f), bounds.bottom - gl.M(4.0f));
                    } else {
                        canvas.clipRect(gl.M(4.0f) + bounds.left, gl.M(4.0f) + bounds.top, bounds.right - gl.M(4.0f), bounds.bottom - gl.M(4.0f));
                    }
                }
                I0(this.o0, f5, canvas, fd2Var.I0, fd2Var.P0, false, (1.0f - fd2Var.L1) * f, this.Q5.x2, false);
                z77 z77Var2 = this.Q5;
                I0(this.o0, f5, canvas, z77Var2.B2, this.Na, true, f * fd2Var.L1, z77Var2.x2, false);
                canvas.restore();
            } else {
                z77 z77Var3 = this.Q5;
                I0(this.o0, f5, canvas, z77Var3.B2, this.Na, true, f, z77Var3.x2, false);
            }
        }
        if (G3()) {
            H0(canvas, f);
        }
    }

    public final void J1() {
        z77 z77Var = this.R5;
        if (z77Var == null) {
            z77Var = this.Q5;
        }
        z77 z77Var2 = z77Var;
        this.Q5 = null;
        z3(z77Var2, this.L, this.G, this.F, this.H, false);
    }

    public final boolean J2(defpackage.z77 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.J2(z77):boolean");
    }

    public final void J3(int i, boolean z, boolean z2) {
        float f;
        float f2 = 0.0f;
        if (i == -1 || i == 0) {
            if (this.r5 != z) {
                this.r5 = z;
                if (!z2) {
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    this.s5 = f;
                } else {
                    invalidate();
                }
            } else {
                return;
            }
        }
        if ((i != -1 && i != 1) || this.F5 == z) {
            return;
        }
        this.F5 = z;
        if (!z2) {
            if (z) {
                f2 = 1.0f;
            }
            this.G5 = f2;
            return;
        }
        setInvalidatesParent(true);
        invalidate();
    }

    public final boolean K(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.Q5.D == 12) {
            zc2 zc2Var = this.w2;
            if (zc2Var == null) {
                zc2Var = new zc2(this);
                this.w2 = zc2Var;
            }
            yc2 yc2Var = zc2Var.a;
            z77 z77Var = yc2Var.Q5;
            int[] iArr = yc2Var.N2;
            Drawable[] drawableArr = yc2Var.J2;
            if (z77Var.D == 12) {
                int x = (int) motionEvent.getX();
                int P1 = (int) yc2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = zc2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < zc2Var.g.size(); i++) {
                            uc2 uc2Var = (uc2) zc2Var.g.get(i);
                            float f = x;
                            float f2 = P1;
                            if (uc2Var.e.contains(f, f2)) {
                                h51 h51Var = uc2Var.f;
                                if (h51Var == null) {
                                    h51Var = new h51(yc2Var);
                                    uc2Var.f = h51Var;
                                }
                                h51Var.c(true);
                                rf0 rf0Var = uc2Var.g;
                                if (rf0Var != null) {
                                    rf0Var.setHotspot(f, f2);
                                    uc2Var.g.setState(iArr);
                                }
                                yc2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = P1;
                    if (yc2Var.v2.contains(f3, f4)) {
                        zc2Var.h = true;
                        yc2Var.Ta.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        yc2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (zc2Var.h) {
                        if (yc2Var.fb != null) {
                            ArrayList arrayList2 = zc2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                yc2Var.fb.t1(yc2Var, ((uc2) zc2Var.g.get(0)).a);
                            } else {
                                yc2Var.fb.t1(yc2Var, 5);
                            }
                        }
                        yc2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        zc2Var.h = false;
                        yc2Var.Ta.c(false);
                        yc2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = zc2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < zc2Var.g.size(); i2++) {
                            uc2 uc2Var2 = (uc2) zc2Var.g.get(i2);
                            h51 h51Var2 = uc2Var2.f;
                            if (h51Var2 != null && h51Var2.i) {
                                sc2 sc2Var = yc2Var.fb;
                                if (sc2Var != null) {
                                    sc2Var.t1(yc2Var, uc2Var2.a);
                                }
                                rf0 rf0Var2 = uc2Var2.g;
                                if (rf0Var2 != null) {
                                    rf0Var2.setState(StateSet.NOTHING);
                                }
                                uc2Var2.f.c(false);
                                yc2Var.playSoundEffect(0);
                                yc2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (zc2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    ArrayList arrayList4 = zc2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= zc2Var.g.size()) {
                                break;
                            }
                            uc2 uc2Var3 = (uc2) zc2Var.g.get(i3);
                            h51 h51Var3 = uc2Var3.f;
                            if (h51Var3 != null && h51Var3.i) {
                                rf0 rf0Var3 = uc2Var3.g;
                                if (rf0Var3 != null) {
                                    rf0Var3.setHotspot(x, P1);
                                    return false;
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void K0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.K0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final boolean K2() {
        if (this.R5 != null) {
            return this.U5;
        }
        return this.G;
    }

    public final void K3() {
        ml mlVar = this.U0;
        L3((mlVar.N0 / 2.0f) + mlVar.L0, (mlVar.O0 / 2.0f) + mlVar.M0);
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        z77 z77Var = this.Q5;
        if (z77Var != null && imageReceiver == this.U0 && z77Var.J2()) {
            this.fb.T(this.Q5);
        }
    }

    public final boolean L0() {
        z77 z77Var;
        if (this.ec && (z77Var = this.Q5) != null && z77Var.O3() && etb.v0(etb.ub, this.dc) != 0) {
            return true;
        }
        return false;
    }

    public final ColorFilter L1(int i, int i2) {
        ColorFilter[] colorFilterArr = this.Bd;
        if (colorFilterArr == null) {
            this.Cd = new int[3];
            colorFilterArr = new ColorFilter[3];
            this.Bd = colorFilterArr;
        }
        if (i2 != this.Cd[i] || colorFilterArr[i] == null) {
            this.Cd[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.Bd[i];
    }

    public final boolean L2() {
        if (this.R5 != null) {
            return this.T5;
        }
        return this.F;
    }

    public final void L3(float f, float f2) {
        yc2 yc2Var;
        ml mlVar = this.U0;
        this.ca = (float) Math.sqrt(Math.pow(mlVar.O0, 2.0d) + Math.pow(mlVar.N0, 2.0d));
        z77 z77Var = this.Q5;
        if (!z77Var.O0 && this.Z9 == 0.0f) {
            if (z77Var.D == 3) {
                z77Var.M1 = true;
                z77Var.Q0 = true;
                yc2Var = this;
                yc2Var.y3(z77Var, this.L, this.G, this.F, this.H, this.I);
                z77 z77Var2 = yc2Var.Q5;
                z77Var2.Q0 = false;
                z77Var2.M1 = false;
                if (yc2Var.L != null) {
                    yc2Var.Q0.o(false, 0.0f);
                }
            } else {
                yc2Var = this;
            }
            yc2Var.aa = f;
            yc2Var.ba = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(bze.a(yc2Var.ca * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(q53.j);
            duration.addUpdateListener(new ts1(yc2Var, (byte) 9));
            duration.addListener(new rc2(yc2Var, (byte) 0));
            duration.start();
        }
    }

    public final boolean M(MotionEvent motionEvent) {
        float f;
        sc2 sc2Var;
        z77 z77Var = this.Q5;
        if (z77Var == null || z77Var.M0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.j0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - gl.M(f);
        float f3 = this.N9;
        if (this.Q5.B0) {
            f2 = 1.0f - this.k4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - gl.M(2.0f);
        int timeY = ((int) getTimeY()) - gl.M(2.0f);
        RectF rectF = gl.P;
        rectF.set(M2, timeY, gl.M(16.0f) + M2 + this.N9, gl.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), P1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.l0 == null) {
                    this.l0 = new h51(this);
                }
                this.tc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.tc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.tc && (sc2Var = this.fb) != null) {
                sc2Var.i2(this);
            }
            this.tc = false;
        } else if (motionEvent.getAction() == 3) {
            this.tc = false;
        }
        h51 h51Var = this.l0;
        if (h51Var != null) {
            h51Var.c(this.tc);
        }
        return this.tc;
    }

    public final boolean M0(android.graphics.Canvas r44, boolean r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.M0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final boolean M2() {
        if (this.Lb && this.Mb) {
            return true;
        }
        return false;
    }

    public final boolean M3() {
        sc2 sc2Var;
        if (getCurrentMessagesGroup() == null && (sc2Var = this.fb) != null && sc2Var.p2() != null && this.fb.p2().y(this.Q5)) {
            return true;
        }
        return false;
    }

    public final boolean N(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.T1) {
            bd2 G1 = G1();
            yc2 yc2Var = G1.a;
            boolean z = yc2Var.T1;
            ArrayList arrayList = yc2Var.I5;
            q96 q96Var = yc2Var.u4;
            if (z) {
                int x = (int) motionEvent.getX();
                int P1 = (int) yc2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (yc2Var.O1 && yc2Var.y1 && yc2Var.O3 != -1 && x >= (i2 = yc2Var.K3) && x <= gl.M(48.0f) + i2 && P1 >= (i3 = yc2Var.L3) && P1 <= gl.M(48.0f) + i3 && yc2Var.Q0.i.q != 4) {
                        yc2Var.P3 = true;
                        yc2Var.invalidate();
                        return true;
                    } else if (yc2Var.O1 && yc2Var.U0.H(x, P1)) {
                        G1.v = true;
                        return true;
                    } else if (yc2Var.p2 == null || P1 < yc2Var.Y1) {
                        return false;
                    } else {
                        try {
                            int M = x - ((yc2Var.p0 + gl.M(10.0f)) + yc2Var.a2);
                            int i4 = P1 - yc2Var.Y1;
                            int lineForVertical = yc2Var.p2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = yc2Var.p2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = yc2Var.p2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + yc2Var.p2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) yc2Var.Q5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof idc) && !idc.h) || gl.B1()) {
                                return false;
                            }
                            u96 u96Var = yc2Var.r4;
                            if (u96Var == null || u96Var.i != clickableSpanArr[0]) {
                                q96Var.l(u96Var, true);
                                u96 u96Var2 = new u96(clickableSpanArr[0], yc2Var.dc, f, i4, 0);
                                yc2Var.r4 = u96Var2;
                                if (yc2Var.Q5.O3()) {
                                    i = etb.Dc;
                                } else {
                                    i = etb.Ce;
                                }
                                u96Var2.d(etb.v0(i, yc2Var.dc));
                                yc2Var.y0 = -10;
                                yc2Var.v4 = 2;
                                try {
                                    j96 b = yc2Var.r4.b();
                                    int[] Z1 = Z1(spannable, yc2Var.r4.i);
                                    b.d(yc2Var.p2, Z1[0], 0.0f);
                                    yc2Var.p2.getSelectionPath(Z1[0], Z1[1], b);
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                }
                                q96Var.a(yc2Var.r4, 2);
                            }
                            yc2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (yc2Var.v4 != 2 && !G1.v && !yc2Var.P3) {
                        yc2Var.i3(2);
                        return false;
                    } else if (yc2Var.P3) {
                        yc2Var.P3 = false;
                        yc2Var.playSoundEffect(0);
                        yc2Var.E0(false);
                        yc2Var.invalidate();
                        return false;
                    } else {
                        u96 u96Var3 = yc2Var.r4;
                        if (u96Var3 != null) {
                            CharacterStyle characterStyle = u96Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                y01.u(yc2Var.getContext(), ((URLSpan) yc2Var.r4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(yc2Var);
                            }
                            yc2Var.i3(2);
                            return false;
                        }
                        G1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            hp0 hp0Var = (hp0) arrayList.get(i5);
                            if (hmb.c(hp0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                yc2Var.playSoundEffect(0);
                                yc2Var.fb.L0(yc2Var, hp0Var.i);
                                yc2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        yc2Var.i3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void N0(Canvas canvas) {
        if (!this.Q5.O0 && this.Z9 != 1.0f) {
            ml mlVar = this.U0;
            int[] iArr = mlVar.X0;
            float f = iArr[0];
            float[] fArr = this.X9;
            fArr[1] = f;
            fArr[0] = f;
            float f2 = iArr[1];
            fArr[3] = f2;
            fArr[2] = f2;
            float f3 = iArr[2];
            fArr[5] = f3;
            fArr[4] = f3;
            float f4 = iArr[3];
            fArr[7] = f4;
            fArr[6] = f4;
            this.W9.rewind();
            RectF rectF = gl.P;
            rectF.set(mlVar.L0, mlVar.M0, mlVar.w(), mlVar.x());
            Path path = this.W9;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, fArr, direction);
            canvas.save();
            canvas.clipPath(this.W9);
            if (this.Z9 != 0.0f) {
                this.W9.rewind();
                this.W9.addCircle(this.aa, this.ba, this.ca * this.Z9, direction);
                canvas.clipPath(this.W9, Region.Op.DIFFERENCE);
            }
            if (this.Q5.l5()) {
                mlVar.h(canvas, null);
            } else {
                float f5 = mlVar.L0;
                float f6 = mlVar.M0;
                float f7 = mlVar.N0;
                float f8 = mlVar.O0;
                ImageReceiver imageReceiver = this.V0;
                imageReceiver.i0(f5, f6, f7, f8);
                imageReceiver.s0(mlVar.X0);
                imageReceiver.h(canvas, null);
            }
            O0(canvas);
            canvas.restore();
        }
    }

    public final boolean N2() {
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.R4()) {
            return false;
        }
        return true;
    }

    @Override
    public final void O(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.O(java.lang.String):void");
    }

    public void O0(Canvas canvas) {
        if (this.da == null) {
            return;
        }
        canvas.save();
        ml mlVar = this.U0;
        canvas.translate(mlVar.L0, mlVar.M0);
        this.da.c(canvas, this, (int) mlVar.N0, (int) mlVar.O0, mlVar.getAlpha(), this.Uc);
        canvas.restore();
        invalidate();
    }

    public final y67 O1(boolean z) {
        boolean z2;
        if (z) {
            r77 r77Var = this.M;
            if (r77Var != null && (r77Var.l & 8) == 0 && this.L.i && !this.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean O3 = this.Q5.O3();
            boolean z3 = this.C6;
            if (O3) {
                if (!z3 && !this.K && !z2) {
                    this.L6 = d3("drawableMsgOut");
                } else {
                    this.L6 = d3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.K && !z2) {
                this.L6 = (y67) b2("drawableMsgIn");
            } else {
                this.L6 = (y67) b2("drawableMsgInMedia");
            }
        }
        this.L6.f();
        return this.L6;
    }

    public final boolean O2() {
        z77 z77Var;
        if (this.Y6 && (z77Var = this.Q5) != null && !z77Var.O3() && this.M == null && !v2()) {
            return true;
        }
        return false;
    }

    public final void P() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.P():void");
    }

    public final boolean P0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        z77 z77Var;
        sc2 sc2Var;
        String str;
        boolean c = hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.a6;
        if (!c && !hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (hmb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                oca B = oca.B(i2);
                z77 z77Var2 = this.Q5;
                if (z77Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(z77.B0(z77Var2.k));
                    sb.append("_");
                    sb.append(z77Var2.e1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (sc2Var = this.fb) != null && sc2Var.n1(this, 3) && TextUtils.equals(this.fb.P0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            oca B2 = oca.B(i2);
            if (this.Q5 != null && keyboardButtonProto != null) {
                if (hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(z77.B0(z77Var.k) + "_" + z77Var.e1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final float P1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.W) - this.g0) - this.i0;
    }

    public final void P3(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                xc2 xc2Var = (xc2) arrayList.get(i);
                if (this.fb.J0(this, xc2Var.t, !xc2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long B0 = z77.B0(this.Q5.k);
                    int i2 = this.a6;
                    long M = ae2.M(fg7.s1(i2).M0(Long.valueOf(B0)), fg7.s1(i2).N0(B0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) z77.m1(this.Q5);
                    int i3 = this.a6;
                    z77.Y5(i3, M, tL_messageMediaToDo, xc2Var.t.id, !xc2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!xc2Var.i) {
                        TLObject b2 = fg7.s1(i2).b2(M);
                        xc2Var.y.k(b2);
                        xc2Var.z.U(b2, xc2Var.y, null);
                        xc2Var.q = new upb(bh3.l(b2), 12.0f, null);
                    }
                    this.f7[i].f(-1, !xc2Var.i, true);
                    if (this.y3 != null) {
                        if (!this.Q5.O3() && z77.B0(this.Q5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.y3.t(ue6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(z77.z0(tL_messageMediaToDo)), bh3.k(dgc.t0, this.Q5.Z0())), true, true);
                        } else {
                            this.y3.t(ue6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(z77.z0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    xc2Var.i = !xc2Var.i;
                    invalidate();
                    return;
                }
                this.Z4 = false;
            }
        }
    }

    public final boolean Q(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.Q(android.view.MotionEvent):boolean");
    }

    public final void Q0(float r8, android.graphics.Canvas r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.Q0(float, android.graphics.Canvas, boolean):void");
    }

    public final String Q1(z77 z77Var) {
        if (this.B5) {
            return ue6.N0("PsaMessage_" + z77Var.k.fwd_from.psa_type);
        }
        return ue6.M0(2131750517, null);
    }

    public final boolean Q2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.Q2():boolean");
    }

    public final void Q3() {
        z77 z77Var;
        int i;
        boolean z;
        bq9 bq9Var;
        ArrayList arrayList;
        if (this.Lc && (z77Var = this.Q5) != null) {
            boolean z2 = false;
            if (z77Var.X1) {
                i = vl.f();
            } else {
                i = 0;
            }
            x77 x77Var = this.m3;
            if (x77Var != null && (arrayList = x77Var.e) != null) {
                this.Na = gm.update(i, (View) this, false, this.Na, (ArrayList<w77>) arrayList);
            } else {
                sc2 sc2Var = this.fb;
                if (sc2Var != null && sc2Var.g()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Na = gm.update(i, this, z, this.Na, this.Q5.B2);
            }
            z77 z77Var2 = this.Q5;
            if (z77Var2.D == 36 && (bq9Var = z77Var2.y2) != null) {
                sc2 sc2Var2 = this.fb;
                if (sc2Var2 == null || !sc2Var2.g()) {
                    z2 = true;
                }
                bq9Var.v = z2;
                this.Q5.y2.a0(i);
            }
        }
    }

    public final boolean R(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.R(android.view.MotionEvent):boolean");
    }

    public final void R0(android.graphics.Canvas r34, defpackage.x77 r35, boolean r36, boolean r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.R0(android.graphics.Canvas, x77, boolean, boolean, float):void");
    }

    public final float R1(boolean z) {
        float f;
        e69 e69Var;
        float f2;
        if (!this.k1 && this.y6) {
            int i = this.z6;
            if (i >= 300) {
                f2 = 1.0f;
            } else {
                f2 = i / 300.0f;
            }
            f = f2 * 1.0f;
        } else {
            f = 1.0f;
        }
        if (!z && (e69Var = this.o3) != null) {
            return (1.0f - e69Var.k.e(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean R2() {
        z77 z77Var = this.Q5;
        bq9 bq9Var = z77Var.y2;
        if (z77Var.D == 36 && bq9Var != null) {
            ArrayList arrayList = bq9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof hr9)) {
                return true;
            }
        }
        return false;
    }

    public final void R3(boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.R3(boolean, boolean, boolean):void");
    }

    public final boolean S() {
        return ud4.H(this.a6).l(getFilename());
    }

    public final void S0(Canvas canvas) {
        z77 z77Var;
        float f;
        z77 z77Var2 = this.Q5;
        if ((z77Var2 == null || !z77Var2.q4()) && (z77Var = this.Q5) != null && !z77Var.n4()) {
            z77 z77Var3 = this.Q5;
            if (z77Var3.D != 27 && !z77Var3.m4() && this.m1 != null) {
                if (this.n1 || this.o1) {
                    r77 r77Var = this.M;
                    if (r77Var != null) {
                        int i = r77Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    u77 u77Var = this.L;
                    if (u77Var != null && u77Var.d.size() > 1) {
                        f = (getTop() + this.L.m.f) - getTranslationY();
                    } else {
                        f = y + this.vb.k0;
                    }
                    canvas.translate(this.a7 - getCompactSideMenuShift(), f + this.Vc);
                    this.m1.a(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean S2() {
        hr9 f4 = f4();
        if (f4 != null) {
            long j = this.nc;
            long j2 = 0;
            if (j != 0) {
                p6d p6dVar = f4.g0;
                if (p6dVar != null) {
                    j2 = p6dVar.t;
                }
                if (j2 == j) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void S3() {
        float f;
        float f2;
        float f3;
        float M;
        int i;
        float f4;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        z77 z77Var = this.Q5;
        int i9 = z77Var.D;
        float f5 = 0.0f;
        fd2 fd2Var = this.vb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.M1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.S1) {
                int i11 = this.N6;
                if (!z77Var.O3()) {
                    f7 = 17.0f;
                }
                this.s3 = gl.M(f7) + i11 + this.r3;
                int i12 = this.v0 - this.u3;
                if (this.J) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - gl.M(f6)) - this.W1) - gl.M(17.0f);
                if (this.x7 && this.R8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.t3 = gl.S1(M, gl.M(9.0f) + this.hb, a3());
            } else {
                if (this.Lb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.Q5.O3()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.s3 = gl.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.N6;
                    if (!z77Var.O3() && !this.C6 && !this.K) {
                        f7 = 17.0f;
                    }
                    this.s3 = gl.M(f7) + i13 + this.r3;
                }
                int i14 = this.v0 - this.u3;
                if (this.J) {
                    f6 = 9.0f;
                }
                int M3 = i14 - gl.M(f6);
                if (this.x7 && this.R8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                p99 p99Var = this.O;
                if (!p99Var.p) {
                    i6 = p99Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.t3 = gl.S1(M, gl.M(9.0f) + this.hb, a3());
            }
        } else {
            if (fd2Var.g0) {
                f2 = fd2Var.n0;
                f3 = fd2Var.o0;
                f = fd2Var.q0;
            } else {
                ml mlVar = this.U0;
                float f8 = mlVar.L0;
                float f9 = mlVar.M0;
                f = mlVar.O0;
                f2 = f8;
                f3 = f9;
            }
            this.s3 = f2 + gl.M(5.0f) + this.r3;
            if (v2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (u2()) {
                    f4 = this.Fd;
                } else if (this.L != null && this.M != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.s3 = compactLeft - f4;
            }
            M = f3 + f + gl.M(6.0f);
            float M4 = f + gl.M(6.0f);
            x77 x77Var = this.m3;
            if (x77Var == null) {
                i = 0;
            } else {
                i = -x77Var.b();
            }
            this.t3 = gl.S1(M4, i - gl.M(4.0f), a3()) + f3;
            z = false;
        }
        this.s3 += getExtraTextX();
        z77 z77Var2 = this.Q5;
        if (z77Var2 != null && (i2 = z77Var2.D) != 0 && i2 != 24 && !z77Var2.v3() && !this.Q5.q4()) {
            if (z && h2()) {
                this.t3 -= (1.0f - a3()) * (gl.M(16.0f) + this.s0.r);
            }
            if (z) {
                ad2 ad2Var = this.s0;
                if (ad2Var != null) {
                    i4 = ad2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = gl.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            x77 x77Var2 = this.m3;
            if (x77Var2 != null) {
                i10 = gl.M(4.0f) + x77Var2.c(fd2Var);
            }
            this.r0 = (int) ((f10 + gl.V1(a3(), i10, gl.M(6.0f))) - fd2Var.k0);
        }
        z77 z77Var3 = this.Q5;
        if (z77Var3 != null && z77Var3.D == 17) {
            float f11 = this.t3;
            ed2 ed2Var = this.x2;
            if (ed2Var != null) {
                f5 = ed2Var.q;
            }
            this.t3 = f11 + f5;
        }
    }

    public final boolean T(MotionEvent motionEvent) {
        rf0 rf0Var;
        yc2 yc2Var;
        sc2 sc2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.w9 && this.h9 != null && (rf0Var = this.V2) != null && (this.wa != null || this.xa != null)) {
            boolean contains = rf0Var.getBounds().contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.W2 = contains;
                if (contains) {
                    this.V2.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.V2.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.W2 && (sc2Var = this.fb) != null) {
                    if (this.S6) {
                        TLRPC.User user = this.Ga;
                        if (user != null && user.bot_inline_placeholder == null) {
                            sc2Var.v0(this, user.id);
                        } else {
                            String p = rgc.p(user);
                            sc2 sc2Var2 = this.fb;
                            if (p == null) {
                                p = this.Q5.k.via_bot_name;
                            }
                            sc2Var2.h0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.wa;
                        if (user2 != null) {
                            sc2Var.W(this, user2, motionEvent.getX(), P1(motionEvent));
                        } else {
                            TLRPC.Chat chat3 = this.xa;
                            if (chat3 != null) {
                                TLRPC.MessageFwdHeader messageFwdHeader = this.Q5.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    int i2 = messageFwdHeader.channel_post;
                                    chat = this.Ha;
                                    i = i2;
                                } else {
                                    chat = chat3;
                                    i = 0;
                                }
                                if (chat != null) {
                                    chat2 = chat;
                                } else {
                                    chat2 = chat3;
                                }
                                yc2Var = this;
                                sc2Var.W1(yc2Var, chat2, i, this.h1, this.i1, false);
                                yc2Var.V2.setState(StateSet.NOTHING);
                                yc2Var.W2 = false;
                                return yc2Var.W2;
                            }
                        }
                    }
                }
                yc2Var = this;
                yc2Var.V2.setState(StateSet.NOTHING);
                yc2Var.W2 = false;
                return yc2Var.W2;
            }
            yc2Var = this;
            return yc2Var.W2;
        }
        this.W2 = false;
        return false;
    }

    public final void T0(Canvas canvas, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, boolean z3) {
        boolean z4;
        float M;
        int i;
        int v0;
        float f6;
        float f7;
        float f8;
        int i2 = 0;
        if (f5 != 1.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        float f9 = (f5 * 0.5f) + 0.5f;
        float f10 = f2 * f5;
        fd2 fd2Var = this.vb;
        p99 p99Var = this.O;
        if (z) {
            if (!this.Q5.O3()) {
                tl7 tl7Var = etb.E3;
                if (I3()) {
                    v0 = etb.v0(etb.kd, this.dc);
                } else {
                    if (z3) {
                        i = etb.Fb;
                    } else {
                        i = etb.kd;
                    }
                    v0 = etb.v0(i, this.dc);
                }
                tl7Var.a(v0);
                if (I3()) {
                    f7 = (getPhotoBottom() + this.w0) - gl.M(9.0f);
                } else {
                    if (!this.G && !this.F) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - gl.M(f6)) + f3;
                    if (this.Lb && !v2()) {
                        if (this.K) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (p99Var.i(fd2Var.L1) + gl.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.Q5.r1) {
                    i2 = gl.M(11.0f);
                }
                tf0.t(tl7Var, f4 + i2, f7 - gl.M(12.0f));
                tl7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, tl7Var.getBounds().centerX(), tl7Var.getBounds().centerY());
                }
                tl7Var.draw(canvas);
                tl7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.Q5.O3()) {
            if (!this.Q5.r1) {
                i2 = gl.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (I3()) {
                M = (getPhotoBottom() + this.w0) - gl.M(21.5f);
            } else {
                if (!this.G && !this.F) {
                    f12 = 20.5f;
                }
                M = (f - gl.M(f12)) + f3;
                if (this.Lb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * p99Var.i(fd2Var.L1);
                }
            }
            RectF rectF = this.c4;
            rectF.set(f11, M, gl.M(14.0f) + f11, gl.M(14.0f) + M);
            int alpha = etb.b2.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            etb.b2.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, gl.M(1.0f), gl.M(1.0f), etb.b2);
            etb.b2.setAlpha(alpha);
            Drawable b2 = b2("drawableMsgError");
            tf0.t(b2, f11 + gl.M(6.0f), M + gl.M(2.0f));
            b2.setAlpha(i3);
            b2.draw(canvas);
            b2.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final String T1(long j) {
        TLRPC.Chat M0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a6;
        if (i > 0) {
            TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j));
            if (X1 != null) {
                return rgc.r(X1);
            }
            return null;
        } else if (i < 0 && (M0 = fg7.s1(i2).M0(Long.valueOf(-j))) != null) {
            return M0.title;
        } else {
            return null;
        }
    }

    public final void T2(int i, int i2) {
        r77 r77Var = this.M;
        float f = r77Var.p;
        float f2 = r77Var.r;
        this.Ed = f - f2;
        this.Fd = f2;
        this.Gd = (int) r77Var.q;
        this.Hd = (int) ((i * r77Var.s) / (i2 / 1000.0f));
    }

    public final void T3() {
        TLRPC.Chat chat;
        if (this.Q5 != null) {
            int i = this.a6;
            fg7 s1 = fg7.s1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.Q5.k.fwd_from;
            long e = dgc.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (z77.B0(this.Q5.k) == e || z77.B0(this.Q5.k) == 1271266957)) {
                this.xa = fg7.s1(i).M0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (z77.B0(this.Q5.k) == 489000) {
                    long n = bh3.n(messageFwdHeader.from_id);
                    if (n >= 0) {
                        this.wa = s1.X1(Long.valueOf(n));
                        return;
                    } else {
                        this.xa = s1.M0(Long.valueOf(-n));
                        return;
                    }
                }
                TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                if (peer != null) {
                    long j = peer.user_id;
                    if (j != 0) {
                        if (!this.h6) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 instanceof TLRPC.TL_peerUser) {
                                this.wa = s1.X1(Long.valueOf(peer2.user_id));
                                return;
                            }
                        }
                        this.wa = s1.X1(Long.valueOf(j));
                        return;
                    } else if (peer.channel_id != 0) {
                        if (this.Q5.j4()) {
                            TLRPC.Peer peer3 = messageFwdHeader.from_id;
                            if (peer3 instanceof TLRPC.TL_peerUser) {
                                this.wa = s1.X1(Long.valueOf(peer3.user_id));
                                return;
                            }
                        }
                        this.xa = s1.M0(Long.valueOf(messageFwdHeader.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = peer.chat_id;
                        if (j2 != 0) {
                            TLRPC.Peer peer4 = messageFwdHeader.from_id;
                            if (peer4 instanceof TLRPC.TL_peerUser) {
                                this.wa = s1.X1(Long.valueOf(peer4.user_id));
                                return;
                            } else {
                                this.xa = s1.M0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || z77.B0(this.Q5.k) == e)) {
                    this.wa = s1.X1(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || z77.B0(this.Q5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.wa = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || z77.B0(this.Q5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.wa = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long B0 = z77.B0(this.Q5.k);
                long Z0 = this.Q5.Z0();
                TLRPC.Chat chat2 = null;
                if (bh3.y(Z0)) {
                    chat = s1.M0(Long.valueOf(-Z0));
                } else {
                    chat = null;
                }
                if (bh3.y(B0)) {
                    chat2 = s1.M0(Long.valueOf(-B0));
                }
                if (bh3.B(z77.B0(this.Q5.k))) {
                    if (this.Q5.O3()) {
                        this.wa = dgc.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat a1 = s1.a1(Integer.valueOf((int) (z77.B0(this.Q5.k) & 4294967295L)));
                    if (a1 != null) {
                        this.wa = s1.X1(Long.valueOf(a1.user_id));
                    }
                } else if (bh3.D(Z0) && (!this.Q5.k.post || (chat != null && chat.signature_profiles))) {
                    this.wa = s1.X1(Long.valueOf(Z0));
                } else if (this.Q5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.xa = chat2;
                } else if (bh3.y(Z0)) {
                    this.xa = chat;
                } else {
                    TLRPC.Message message = this.Q5.k;
                    if (message.post) {
                        this.xa = s1.M0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
    }

    public final boolean U(MotionEvent motionEvent) {
        sc2 sc2Var;
        TLRPC.User user;
        TLRPC.Document document;
        if (this.w9 && this.h9 != null && this.V2 != null && ((this.wa != null || this.xa != null) && this.Aa != null && this.Da != null)) {
            boolean contains = this.b3.getBounds().contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.c3 = contains;
                if (contains) {
                    this.b3.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.b3.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.c3 && (sc2Var = this.fb) != null && (user = this.wa) != null) {
                    Drawable drawable = this.Da.f[0];
                    if (drawable instanceof vl) {
                        document = ((vl) drawable).e;
                    } else {
                        document = null;
                    }
                    sc2Var.z(this, user, document, this.Ca);
                    r2();
                }
                this.b3.setState(StateSet.NOTHING);
                this.c3 = false;
            }
            return this.c3;
        }
        this.c3 = false;
        return false;
    }

    public final void U0(Canvas canvas, float f) {
        int i;
        if (this.R8 == 3) {
            int M = gl.M(32.0f);
            if (this.n7 != null) {
                this.e9 -= gl.M(18.0f);
                M += gl.M(18.0f);
            }
            float f2 = this.d9;
            float f3 = this.e9 + M;
            RectF rectF = this.c4;
            rectF.set(f2, this.e9, gl.M(32.0f) + f2, f3);
            y();
            int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            String str = "paintChatActionBackground";
            if (i2 != 0) {
                int alpha = c2("paintChatActionBackground").getAlpha();
                c2("paintChatActionBackground").setAlpha((int) (alpha * f));
                canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), c2("paintChatActionBackground"));
                c2("paintChatActionBackground").setAlpha(alpha);
            } else {
                float M2 = gl.M(16.0f);
                float M3 = gl.M(16.0f);
                if (this.U8) {
                    str = "paintChatActionBackgroundSelected";
                }
                canvas.drawRoundRect(rectF, M2, M3, c2(str));
            }
            if (i2()) {
                if (i2 != 0) {
                    int alpha2 = etb.h2.getAlpha();
                    etb.h2.setAlpha((int) (alpha2 * f));
                    canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), etb.h2);
                    etb.h2.setAlpha(alpha2);
                } else {
                    canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), etb.h2);
                }
            }
            Drawable P0 = etb.P0("drawableCommentSticker");
            if (v2()) {
                Drawable drawable = this.Xc;
                if (drawable == null) {
                    drawable = P0.getConstantState().newDrawable().mutate();
                    this.Xc = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(etb.v0(etb.Ta, this.dc), PorterDuff.Mode.SRC_IN));
                P0 = this.Xc;
            }
            tf0.t(P0, this.d9 + gl.M(4.0f), this.e9 + gl.M(4.0f));
            if (i2 != 0) {
                P0.setAlpha((int) (f * 255.0f));
                P0.draw(canvas);
                P0.setAlpha(255);
            } else {
                P0.draw(canvas);
            }
            if (this.n7 != null) {
                TextPaint textPaint = etb.E2;
                if (v2()) {
                    i = etb.Ta;
                } else {
                    i = etb.Od;
                }
                textPaint.setColor(etb.v0(i, this.dc));
                etb.E2.setAlpha((int) (f * 255.0f));
                fd2 fd2Var = this.vb;
                if (fd2Var.V) {
                    if (fd2Var.W != null) {
                        canvas.save();
                        etb.E2.setAlpha((int) ((1.0d - fd2Var.L1) * 255.0d * f));
                        canvas.translate(this.d9 + ((gl.M(32.0f) - fd2Var.Y) / 2), this.e9 + gl.M(30.0f));
                        fd2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    etb.E2.setAlpha((int) (fd2Var.L1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.d9 + ((gl.M(32.0f) - this.v7) / 2), this.e9 + gl.M(30.0f));
                this.n7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float U1(boolean z) {
        q53 q53Var;
        float f = this.wd;
        z77 z77Var = this.Q5;
        if (z77Var != null && !z77Var.O3()) {
            int i = 0;
            if (z) {
                if (!this.n1) {
                    if (this.o1) {
                        q53Var = q53.i;
                    }
                } else {
                    q53Var = q53.g;
                }
                this.r1 = (int) Math.ceil(q53Var.getInterpolation(this.p1) * gl.M(35.0f));
                if (this.Q5.D == 36) {
                    if (gl.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.r1 = 0;
                    }
                }
            }
            f += this.r1;
            if (v2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.X6 && this.M != null) {
                if (b3()) {
                    i = 48;
                }
                return (gl.M(71 - i) * this.Z6) + f;
            }
        }
        return f;
    }

    public final int U2(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.U2(int):int");
    }

    public final void U3() {
        Window window;
        if (this.Ab == null) {
            Activity X = gl.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                k44 k44Var = new k44(window, new fe1(this, (byte) 24));
                this.Ab = k44Var;
                if (this.O0) {
                    k44Var.a();
                }
            }
        }
        k44 k44Var2 = this.Ab;
        if (k44Var2 != null) {
            k44Var2.i();
        }
    }

    public final boolean V(defpackage.z77 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.V(z77):boolean");
    }

    public final void V0(android.graphics.Canvas r38, float r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.V0(android.graphics.Canvas, float):void");
    }

    public final ImageReceiver V1(int i) {
        TLRPC.PollAnswer pollAnswer;
        cm8 cm8Var;
        cm8 cm8Var2;
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.D == 17) {
            if (i == -2) {
                ed2 ed2Var = this.x2;
                if (ed2Var != null && (cm8Var2 = ed2Var.m) != null) {
                    return cm8Var2.b;
                }
                return null;
            } else if (i == -3) {
                ed2 ed2Var2 = this.x2;
                if (ed2Var2 != null && (cm8Var = ed2Var2.n) != null) {
                    return cm8Var.b;
                }
                return null;
            } else {
                ArrayList arrayList = this.Q4;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        xc2 xc2Var = (xc2) obj;
                        am8 am8Var = xc2Var.x;
                        if (am8Var != null && (pollAnswer = xc2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return am8Var.c;
                        }
                    }
                }
            }
        }
        gg5 gg5Var = this.X5;
        if (gg5Var != null) {
            ArrayList arrayList2 = gg5Var.c;
            eg5 eg5Var = gg5Var.b;
            if (eg5Var != null && i >= 0 && i < eg5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) gg5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((fg5) arrayList2.get(i3)).G == messageExtendedMedia) {
                        return ((fg5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.U0;
    }

    public final void V2(boolean z) {
        int currentBackgroundLeft;
        float f;
        int M;
        int extraTextX;
        int i;
        float f2;
        int M2;
        int currentBackgroundLeft2;
        boolean O3 = this.Q5.O3();
        int i2 = 0;
        fd2 fd2Var = this.vb;
        if (O3) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.N6 + fd2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + gl.M(11.0f) + currentBackgroundLeft2;
            this.o0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.N6 + fd2Var.h0);
            } else {
                currentBackgroundLeft = getCurrentBackgroundLeft();
            }
            if (this.Q5.D == 19) {
                M = 0;
            } else {
                if (!this.C6 && this.K) {
                    f = 11.0f;
                } else {
                    f = 17.0f;
                }
                M = gl.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.o0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.T1) {
            this.o0 = gl.M(11.0f) + extraTextX;
            int M3 = gl.M(14.0f) + this.hb;
            this.u0 = M3;
            StaticLayout staticLayout = this.g2;
            if (staticLayout != null) {
                this.u0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.U1) {
            int M4 = gl.M(14.0f) + this.hb;
            this.u0 = M4;
            StaticLayout staticLayout2 = this.g2;
            if (staticLayout2 != null) {
                this.u0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.Q5.D == 19) {
            this.u0 = gl.M(6.0f) + this.hb;
            if (!this.Q5.N3()) {
                this.o0 = getCurrentBackgroundLeft();
            } else {
                this.o0 -= gl.M(4.0f);
            }
        } else {
            int M5 = gl.M(8.0f) + this.hb;
            this.u0 = M5;
            z77 z77Var = this.Q5;
            float f4 = 2.0f;
            if (z77Var.D == 36) {
                if (this.w1 && this.m3 != null && R2()) {
                    this.u0 = nm9.v(7.0f, this.m3.b(), this.u0);
                } else {
                    bq9 bq9Var = this.Q5.y2;
                    if (bq9Var != null && bq9Var.X()) {
                        int i3 = this.u0;
                        if (this.hb <= 0) {
                            f4 = -3.0f;
                        }
                        this.u0 = gl.M(f4) + i3;
                    }
                }
            } else {
                if (z77Var.E2 && (i = wja.U0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += gl.M(f4);
                    this.u0 = M5;
                }
                if (this.Q5.E2 && this.hb > 0) {
                    this.u0 = gl.M(5.0f) + M5;
                }
            }
        }
        if (this.Q5.q4()) {
            this.q0 = gl.M(14.0f) + this.u0;
        } else {
            boolean z2 = this.v1;
            int i4 = this.u0;
            if (z2) {
                this.q0 = gl.M(10.0f) + i4;
                this.u0 = nm9.v(13.0f, this.W1, this.u0);
                if (this.u2 && !this.U1 && !this.Q5.v3()) {
                    this.u0 = gl.M(44.0f) + this.u0;
                }
            } else {
                this.q0 = gl.M(10.0f) + this.Q5.V5(fd2Var) + i4;
            }
        }
        if (this.v1) {
            M2 = gl.M(10.0f) + this.Q5.V5(fd2Var) + this.u0;
        } else {
            int i5 = this.q0 + this.W1;
            if (this.u2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = gl.M(f2) + i5;
            if (this.W1 <= 0) {
                f3 = -8.0f;
            }
            M2 = gl.M(f3) + M6;
        }
        this.r0 = M2;
        this.p0 = this.o0;
        if (this.Q5.x2 != 0.0f && this.Q7 != null) {
            int M7 = this.b7 - gl.M(31.0f);
            z77 z77Var2 = this.Q5;
            int i6 = M7 - z77Var2.v2;
            if (!this.c7) {
                int i7 = this.N9;
                if (z77Var2.O3()) {
                    i2 = 20;
                }
                i6 = zo8.B(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.o0 = (i6 - getExtraTimeX()) + this.o0;
            }
        }
    }

    public final void V3(z77 z77Var) {
        boolean z;
        boolean z2;
        String C;
        int i = 0;
        this.B8 = false;
        if (z77Var.D == 9 && this.M1 == 1 && !this.O1 && this.L == null && this.M == null) {
            TLRPC.Document F0 = z77Var.F0();
            int i2 = this.a6;
            aq3 aq3Var = lj8.a;
            if (!fg7.s1(i2).l4.E0.f && F0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(F0.mime_type) || ((C = ud4.C(F0)) != null && C.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = F0.size;
                    if (j > 0 && j <= 2097152 && !lj8.c.containsKey(Long.valueOf(F0.id))) {
                        if (this.A8 == null) {
                            this.A8 = new jj8();
                        }
                        this.H8 = this.b7 - gl.M(11.0f);
                        gj8 gj8Var = (gj8) lj8.b.get(Long.valueOf(F0.id));
                        if (gj8Var != null) {
                            try {
                                this.F8 = this.A8.f(gj8Var, this.H8);
                                z = true;
                            } catch (Throwable th) {
                                zd4.g(th, true);
                                long j2 = F0.id;
                                lj8.b.remove(Long.valueOf(j2));
                                lj8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.H8;
                            Paint paint = jj8.B;
                            this.F8 = Math.round((i3 * 7.0f) / 5.0f);
                            e3(z77Var);
                            z = false;
                        }
                        this.D8 = z;
                        if (this.hb == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.C8 = z2;
                        if (!z2) {
                            i = gl.M(6.0f);
                        }
                        this.hb += this.F8 + i;
                        this.B8 = true;
                    }
                }
            }
        }
    }

    public final boolean W(MotionEvent motionEvent) {
        byte b;
        r77 r77Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!w2() || this.Q5.D == 16) && (((b = this.M1) != 5 && b != 1) || (r77Var = this.M) == null || (r77Var.l & 4) != 0)) {
            int i3 = this.Q5.D;
            if (i3 == 16) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (!z) {
                if ((b == 1 || i3 == 12 || b == 5 || b == 4 || b == 2 || i3 == 8) && !this.T1 && !this.U1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                int x = (int) motionEvent.getX();
                int P1 = (int) P1(motionEvent);
                int action = motionEvent.getAction();
                Drawable[] drawableArr = this.J2;
                if (action == 0) {
                    z77 z77Var = this.Q5;
                    if (z77Var.D == 16) {
                        boolean I4 = z77Var.I4();
                        int i4 = this.S3;
                        if (x >= i4) {
                            if (ue6.a0) {
                                M = 0;
                            } else {
                                M = this.b7 - gl.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!I4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= gl.M(i + 30) + i5 && P1 >= this.T3 - gl.M(14.0f)) {
                                if (P1 <= gl.M(50.0f) + this.T3) {
                                    this.Z3 = true;
                                    this.L2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.S3;
                                        if (ue6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.b7 - gl.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!I4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = gl.M(i2) + i7;
                                        Drawable[] drawableArr2 = etb.G4;
                                        int w = pp1.w(2, M3, drawableArr2[I4 ? 1 : 0]);
                                        int i8 = pp1.i(2, this.T3, drawableArr2[I4 ? 1 : 0]);
                                        drawableArr[0].setBounds(w - gl.M(20.0f), i8 - gl.M(20.0f), gl.M(20.0f) + w, gl.M(20.0f) + i8);
                                        drawableArr[0].setHotspot(x, P1);
                                        drawableArr[0].setState(this.N2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.S3 - gl.M(20.0f)) {
                        if (x <= gl.M(20.0f) + this.S3 && P1 >= this.T3 - gl.M(4.0f)) {
                            if (P1 <= gl.M(30.0f) + this.T3) {
                                this.Z3 = true;
                                invalidate();
                                return true;
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (this.Z3) {
                        if (this.Q5.D == 16 && (drawable2 = drawableArr[0]) != null) {
                            drawable2.setState(StateSet.NOTHING);
                        }
                        this.Z3 = false;
                        playSoundEffect(0);
                        this.fb.d2(this, this.S3, this.T3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.Q5.D == 16 && this.Z3 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, P1);
                }
            }
        }
        return false;
    }

    public final void W0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.W0(android.graphics.Canvas):void");
    }

    public final float W1(int i) {
        xc2 xc2Var;
        if (i >= 0) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                int i2 = ((xc2) arrayList.get(i)).b;
                int i3 = this.hb;
                float f = i2 + i3;
                fd2 fd2Var = this.vb;
                if (fd2Var.u2) {
                    float f2 = fd2Var.L1;
                    f += ((1.0f - f2) * fd2Var.v2) + (i3 * f2);
                    if (this.Q5.m5()) {
                        f -= this.hb;
                    }
                }
                if (fd2Var.x0) {
                    f += fd2Var.k0;
                }
                return f + xc2Var.c + gl.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void W3() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        cm8 cm8Var;
        cm8 cm8Var2;
        z77 z77Var = this.Q5;
        if (z77Var != null) {
            pc2 pc2Var = this.cc;
            if (pc2Var != null && pc2Var.rewindCount != 0 && pc2Var.rewindByBackSeek) {
                z77Var.b0 = pc2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.Q5.S3()) {
                ed2 ed2Var = this.x2;
                if (ed2Var != null && (cm8Var2 = ed2Var.m) != null) {
                    cm8Var2.p(true);
                }
                ed2 ed2Var2 = this.x2;
                if (ed2Var2 != null && (cm8Var = ed2Var2.n) != null) {
                    cm8Var.p(true);
                }
            }
            byte b = this.M1;
            oc2 oc2Var = this.D4;
            double d4 = 0.0d;
            int i = 0;
            if (b == 4) {
                if (oc2Var != null) {
                    oc2Var.a();
                }
                if (this.x3 != null) {
                    if (!PhotoViewer.N0(this.Q5)) {
                        if (MediaController.z().w0 == this.Q5) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                km m = this.U0.m();
                if (m != null) {
                    z77 z77Var2 = this.Q5;
                    int i2 = m.d[4] / 1000;
                    z77Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = z77Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !z77Var2.l5() && z77.K4(this.Q5.k) && m.s()) {
                        this.fb.e0(this.Q5);
                    }
                } else {
                    d3 = 0.0d;
                }
                if (d3 == 0.0d) {
                    d3 = this.Q5.L0();
                }
                if (MediaController.z().H(this.Q5)) {
                    d3 -= this.Q5.b0 * d3;
                } else if (m != null) {
                    if (d3 != 0.0d) {
                        d3 -= m.o() / 1000;
                    }
                    if (this.fb != null && m.o() >= 3000) {
                        this.fb.s0();
                    }
                }
                if (this.M4 != d3) {
                    String h0 = gl.h0((int) d3, false, false);
                    this.C3 = (int) Math.ceil(etb.C2.measureText(h0));
                    this.x3 = new StaticLayout(h0, etb.C2, this.C3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.M4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Lb;
            s3a s3aVar = this.E4;
            if (z3) {
                if (this.C4) {
                    if (!s3aVar.f) {
                        s3aVar.f(true, this.Q5.b0);
                    }
                } else {
                    if (!oc2Var.e) {
                        oc2Var.g(this.Q5.b0);
                        oc2Var.q = this.Q5.g0;
                    }
                    oc2Var.a();
                }
                TLRPC.Document F0 = this.Q5.F0();
                if (F0 != null) {
                    for (int i3 = 0; i3 < F0.attributes.size(); i3++) {
                        TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i3);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                            d2 = documentAttribute.duration;
                            break;
                        }
                    }
                }
                d2 = 0.0d;
                long j = this.Cc;
                if (j >= 0) {
                    d2 = j;
                } else if (MediaController.z().H(this.Q5)) {
                    d2 = Math.max(0.0d, d2 - this.Q5.i0);
                }
                if (this.M4 != d2) {
                    this.M4 = d2;
                    String h02 = gl.h0((int) d2, true, false);
                    this.N4 = (int) Math.ceil(etb.T2.measureText(h02));
                    this.L4 = new StaticLayout(h02, etb.T2, this.N4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                float f = this.Q5.b0;
                if (f != 0.0f) {
                    this.Xb = f;
                    if (f > 0.9f) {
                        this.Xb = 1.0f;
                    }
                }
                invalidate();
            } else if (this.N1 != null) {
                if (this.C4) {
                    if (!s3aVar.f) {
                        s3aVar.f(true, this.Q5.b0);
                    }
                    z = true;
                } else {
                    if (!oc2Var.e) {
                        oc2Var.g(this.Q5.b0);
                        oc2Var.q = this.Q5.g0;
                    }
                    oc2Var.i(this.Q5);
                    z = false;
                }
                byte b2 = this.M1;
                if (b2 == 5) {
                    z = true;
                }
                if (b2 == 3) {
                    long j2 = this.Cc;
                    if (j2 >= 0) {
                        d = j2;
                    } else if (!MediaController.z().H(this.Q5)) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= this.N1.attributes.size()) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute2 = this.N1.attributes.get(i4);
                            if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                                d4 = documentAttribute2.duration;
                                break;
                            }
                            i4++;
                        }
                        d = d4;
                    } else {
                        d = this.Q5.i0;
                    }
                    if (this.M4 != d) {
                        this.M4 = d;
                        String h03 = gl.h0((int) d, true, false);
                        this.N4 = (int) Math.ceil(etb.N2.measureText(h03));
                        this.L4 = new StaticLayout(h03, etb.N2, this.N4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double L0 = this.Q5.L0();
                    if (MediaController.z().H(this.Q5)) {
                        i = this.Q5.i0;
                    }
                    double d5 = i;
                    if (this.M4 != d5) {
                        this.M4 = d5;
                        this.L4 = new StaticLayout(gl.l0(i, (int) L0), etb.N2, (int) Math.ceil(etb.N2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                    z2 = z;
                }
                if (z2) {
                    invalidate();
                }
            }
        }
    }

    public final boolean X(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.X(android.view.MotionEvent):boolean");
    }

    public final void X0(Canvas canvas) {
        float f;
        yc2 yc2Var;
        Canvas canvas2;
        if (this.wc || this.xc) {
            r77 r77Var = this.M;
            if (r77Var == null || (r77Var.c == 0 && r77Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                Kd.setColor(compactHeaderColor);
                Ld.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                if (this.J) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float M = gl.M(f);
                if (this.wc) {
                    yc2Var = this;
                    canvas2 = canvas;
                    yc2Var.Z0(canvas2, this.uc, compactLeft, M, compactHeaderColor);
                    M += gl.M(24.0f);
                } else {
                    yc2Var = this;
                    canvas2 = canvas;
                }
                if (yc2Var.xc) {
                    yc2Var.Z0(canvas2, yc2Var.vc, compactLeft, M, compactHeaderColor);
                }
            }
        }
    }

    public final float X1(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                int i2 = ((xc2) arrayList.get(i)).b;
                int i3 = this.hb;
                float f = i2 + i3;
                fd2 fd2Var = this.vb;
                if (fd2Var.u2) {
                    float f2 = fd2Var.L1;
                    f += ((1.0f - f2) * fd2Var.v2) + (i3 * f2);
                    if (this.Q5.m5()) {
                        f -= this.hb;
                    }
                }
                if (fd2Var.x0) {
                    f += fd2Var.k0;
                }
                return f - gl.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void X3() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.S0) {
            return;
        }
        boolean z4 = true;
        if ((!this.x6 && !this.w6 && !isPressed()) || (this.O1 && this.U0.B())) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !this.P3) {
            z2 = false;
        } else {
            z2 = true;
        }
        RadialProgress2 radialProgress2 = this.Q0;
        radialProgress2.n(z2, false);
        if (this.W3 != 0) {
            if (!z && !this.R3) {
                z3 = false;
            } else {
                z3 = true;
            }
            radialProgress2.n(z3, true);
        }
        if (!z && !this.Q3) {
            z4 = false;
        }
        this.R0.n(z4, false);
    }

    public final boolean Y(MotionEvent motionEvent) {
        si8 M1;
        sc2 sc2Var = this.fb;
        if (sc2Var == null) {
            M1 = null;
        } else {
            M1 = sc2Var.M1();
        }
        si8 si8Var = M1;
        int i = 0;
        if (this.Q5 != null) {
            ml mlVar = this.U0;
            if (mlVar.E() && si8Var != null && !this.Q5.s4() && !this.Q5.G2() && ((!z77.K4(this.Q5.k) || this.H5) && !this.Lb && !this.Q5.J2() && ((!this.Q5.U2() || z77.t3(this.Q5.k)) && !this.Q5.l5()))) {
                z77 z77Var = this.Q5;
                lua luaVar = this.da;
                if (luaVar != null) {
                    Integer num = (Integer) luaVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return si8Var.b(motionEvent, this, mlVar, z77Var, i);
            }
        }
        return false;
    }

    public final int Y1(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((xc2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public lua Y2() {
        return lua.e(this);
    }

    public final void Y3() {
        z77 z77Var;
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        if (!this.Q5.N5()) {
            return;
        }
        p99 p99Var = this.O;
        if (!p99Var.p) {
            r77 r77Var = this.M;
            if (r77Var != null) {
                int i4 = r77Var.l;
                if ((i4 & 8) == 0 || (i4 & 1) == 0) {
                    return;
                }
            }
            z77 z77Var2 = this.Q5;
            int i5 = 0;
            if (z77Var2.D != 19 && !z77Var2.G2() && !this.Q5.M2()) {
                float f3 = 11.0f;
                if (this.Q5.O3()) {
                    p99Var.b = gl.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Lb) {
                    int M = gl.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.K) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    int M2 = gl.M(gl.V1(getVideoTranscriptionProgress(), 0, i3)) + M;
                    p99Var.b = M2;
                    p99Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * gl.M(9.0f)));
                } else {
                    int M3 = gl.M((this.C6 || !this.K) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    p99Var.b = M3;
                    if (this.C6) {
                        p99Var.b = M3 - gl.M(9.0f);
                    }
                }
            } else if (this.Q5.O3()) {
                p99Var.b = (getMeasuredWidth() - p99Var.o) - gl.M(16.0f);
            } else {
                p99Var.b = getCurrentBackgroundLeft();
            }
            if (v2()) {
                float compactLeft = getCompactLeft();
                if (u2()) {
                    f2 = this.Fd;
                } else if (this.L != null && this.M != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                p99Var.b = (int) (compactLeft - f2);
            }
            if (!this.Q5.O3() && this.M != null && !v2()) {
                float f4 = p99Var.b;
                if (b3()) {
                    i2 = 48;
                } else {
                    i2 = 0;
                }
                p99Var.b = (int) (f4 - (gl.M(64 - i2) * this.Z6));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - gl.M(10.0f)) - p99Var.m;
            p99Var.c = backgroundDrawableBottom;
            if (this.x7) {
                if (v2()) {
                    i5 = getCommentButtonHeight();
                } else {
                    if (this.Q5.D == 29 && f2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i5 = gl.M(f);
                }
            }
            int i6 = backgroundDrawableBottom - i5;
            p99Var.c = i6;
            if (this.c7 && (!this.F9 || !this.R1 || this.M1 != 3)) {
                p99Var.c = i6 - gl.M(16.0f);
            }
            if (this.Q5.D != 9 && !R2() && this.m3 != null && (((i = (z77Var = this.Q5).D) != 2 && i != 17 && (!z77Var.N3() || !this.F9 || this.O1)) || ((this.M != null && this.L != null) || this.Q5.D == 29))) {
                p99Var.c -= gl.M(14.0f);
            }
            p99Var.c += p99Var.k;
        }
    }

    public final void Z() {
        cm8 cm8Var;
        cm8 cm8Var2;
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.S3()) {
            ed2 ed2Var = this.x2;
            if (ed2Var != null && (cm8Var2 = ed2Var.n) != null) {
                cm8Var2.c();
            }
            ed2 ed2Var2 = this.x2;
            if (ed2Var2 != null && (cm8Var = ed2Var2.m) != null) {
                cm8Var.c();
            }
        }
    }

    public final void Z0(Canvas canvas, tc2 tc2Var, float f, float f2, int i) {
        int i2;
        int intrinsicWidth;
        int intrinsicHeight;
        boolean z;
        int M = gl.M(16.0f);
        RectF rectF = tc2Var.d;
        ImageReceiver imageReceiver = tc2Var.b;
        boolean z2 = tc2Var.a;
        float f3 = M;
        rectF.set(f, f2, tc2Var.j + f, f2 + f3);
        canvas.save();
        float a = tc2Var.e.a(0.02f);
        RectF rectF2 = tc2Var.d;
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        int p1 = etb.p1(0.15f, i);
        rf0 rf0Var = tc2Var.k;
        if (rf0Var == null) {
            tc2Var.l = p1;
            rf0 Y = etb.Y(p1, 6, 6);
            tc2Var.k = Y;
            Y.setCallback(this);
        } else if (tc2Var.l != p1) {
            tc2Var.l = p1;
            etb.F1(rf0Var, p1, true);
        }
        tc2Var.k.setBounds((int) (rectF2.left - gl.M(6.0f)), (int) (rectF2.top - gl.M(4.0f)), (int) (rectF2.right + gl.M(6.0f)), (int) (rectF2.bottom + gl.M(4.0f)));
        tc2Var.k.draw(canvas);
        if (!z2) {
            sc2 sc2Var = this.fb;
            if (sc2Var != null && sc2Var.n1(this, 0)) {
                z = true;
            } else {
                z = false;
            }
            a1(canvas, tc2Var, i, z);
        }
        if (this.Ac == null) {
            this.Ac = getContext().getResources().getDrawable(2131232340).mutate();
        }
        if (z2) {
            i2 = etb.v0(etb.Fd, this.dc);
        } else {
            i2 = i;
        }
        this.Ac.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        int i3 = (int) (((M - intrinsicWidth) / 2.0f) + f);
        int i4 = (int) (((M - intrinsicHeight) / 2.0f) + f2);
        this.Ac.setBounds(i3, i4, this.Ac.getIntrinsicWidth() + i3, this.Ac.getIntrinsicHeight() + i4);
        canvas.save();
        if (!z2) {
            float f4 = f3 / 2.0f;
            canvas.scale(-1.0f, 1.0f, f + f4, f4 + f2);
        }
        this.Ac.draw(canvas);
        canvas.restore();
        float M2 = f + f3 + gl.M(6.0f);
        if (tc2Var.f != null) {
            Kd.setColor(i2);
            Y0(canvas, tc2Var.f, M2, f2);
            Kd.setColor(i);
            M2 += gl.M(4.0f) + N1(tc2Var.f);
        }
        if (tc2Var.i) {
            imageReceiver.i0(M2, f2, f3, f3);
            imageReceiver.setAlpha(1.0f);
            imageReceiver.h(canvas, null);
            M2 += gl.M(5.0f) + M;
        }
        StaticLayout staticLayout = tc2Var.g;
        if (staticLayout != null) {
            if (z2) {
                staticLayout.getPaint().setColor(yn2.k(etb.p1(0.7f, i2), etb.v0(etb.ua, this.dc)));
            }
            Y0(canvas, tc2Var.g, M2, f2);
            if (z2) {
                tc2Var.g.getPaint().setColor(i);
            }
            M2 += gl.M(4.0f) + N1(tc2Var.g);
        }
        if (tc2Var.h != null) {
            canvas.save();
            canvas.translate(M2 - tc2Var.h.getLineLeft(0), ((M - tc2Var.h.getHeight()) / 2.0f) + f2);
            if (z2) {
                tc2Var.h.draw(canvas);
            } else {
                StaticLayout staticLayout2 = tc2Var.h;
                AtomicReference atomicReference = this.Bc;
                ArrayList arrayList = this.gc;
                mua.h(this, this.n0, i, -gl.M(2.0f), atomicReference, 0, staticLayout2, arrayList, canvas, false);
                gm.drawAnimatedEmojis(canvas, tc2Var.h, this.Oa, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, L1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final void Z2(z77 z77Var) {
        long j;
        TLRPC.User X1;
        String replace;
        String str;
        int i;
        long j2;
        int length;
        boolean z;
        long j3;
        int i2;
        int M;
        boolean z2;
        long j4;
        boolean z3;
        String S;
        Locale locale;
        String S2;
        int i3;
        long j5;
        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome;
        TLRPC.Message message;
        boolean z4;
        u77 u77Var;
        TLRPC.Chat M0;
        z77 primaryMessageObject = getPrimaryMessageObject();
        long Z0 = z77Var.Z0();
        boolean z5 = z77Var.r1;
        int i4 = this.a6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User X12 = fg7.s1(z77Var.K1).X1(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (X12 == null) {
                    replace = null;
                } else {
                    replace = rgc.r(X12);
                }
            } else {
                TLRPC.Message message2 = z77Var.k;
                if (message2.post_author != null) {
                    if (this.k6 && z77Var.Z0() == z77.B0(z77Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = z77Var.k.post_author.replace("\n", "");
                    }
                } else {
                    TLRPC.MessageFwdHeader messageFwdHeader = message2.fwd_from;
                    if (messageFwdHeader != null) {
                        String str2 = messageFwdHeader.post_author;
                        if (str2 != null) {
                            replace = str2.replace("\n", "");
                        } else if (messageFwdHeader.imported) {
                            int i5 = messageFwdHeader.date;
                            if (i5 == message2.date) {
                                replace = ue6.M0(2131748966, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", ue6.D0().B0().format(date), ue6.D0().o0().format(date));
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + ue6.M0(2131748966, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!z77Var.O3() && Z0 > 0 && z77Var.k.post && (X1 = fg7.s1(i4).X1(Long.valueOf(Z0))) != null) {
                        replace = pw2.m(0, X1.first_name, X1.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (z77.B0(z77Var.k) < j && (M0 = fg7.s1(i4).M0(Long.valueOf(-z77.B0(z77Var.k)))) != null && M0.signature_profiles && (z77Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.Q5.p3()) {
            fg7.s1(i4).X1(Long.valueOf(Z0));
        }
        boolean x2 = z77Var.x2();
        if (!z77Var.r1 && !z77Var.k.edit_hide) {
            if (this.M != null && (u77Var = this.L) != null && !u77Var.d.isEmpty()) {
                this.wb = false;
                x2 = ((z77) this.L.d.get(0)).x2();
                if (!((z77) this.L.d.get(0)).k.edit_hide) {
                    int size = this.L.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        z77 z77Var2 = (z77) this.L.d.get(i6);
                        if ((z77Var2.k.flags & 32768) != 0 || z77Var2.Y2()) {
                            this.wb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((z77Var.k.flags & 32768) == 0 && !z77Var.Y2()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.wb = z4;
            }
        } else {
            this.wb = false;
        }
        z77 z77Var3 = this.Q5;
        boolean z6 = this.wb;
        u77 u77Var2 = this.L;
        if (u77Var2 != null) {
            ArrayList arrayList = u77Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                z77 z77Var4 = (z77) arrayList.get(i7);
                if (z77Var4 != null && (message = z77Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = z77Var.k.edit_date;
        }
        String N3 = N3(z77Var3, z77Var, z6, i);
        if (this.Q5.k.video_processing_pending) {
            N3 = ue6.a0(null, null, 2131745561, N3);
        }
        if (replace != null) {
            TLRPC.Message message3 = z77Var.k;
            if (message3.via_business_bot_id != j) {
                this.R9 = nf4.p(N3, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.R9 = m00.i(" ", N3);
                } else {
                    this.R9 = m00.i(", ", N3);
                }
            }
        } else {
            this.R9 = N3;
        }
        TLRPC.MessageMedia n1 = z77.n1(this.Q5.k);
        if ((n1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) n1).game_outcome != null) {
            TLRPC.MessageMedia n12 = z77.n1(this.Q5.k);
            if ((n12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) n12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", m4b.K0(j5), "  ", this.R9);
            this.R9 = concat;
            this.R9 = m4b.S0(concat, 0.55f, gl.M(-0.33f), 1.05f);
        }
        if (z77.B0(this.Q5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            CharSequence concat2 = TextUtils.concat("⭐️", gl.p0((int) j2, 0), "  ", this.R9);
            this.R9 = concat2;
            this.R9 = m4b.Y0(false, concat2, 0.8f, null, gl.M(-0.33f), 0.94f);
        }
        TLRPC.Message message4 = this.Q5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.R9 = TextUtils.concat(ue6.M0(2131748237, null), ", ", this.R9);
            } else if (i3 == 15724800) {
                this.R9 = TextUtils.concat(ue6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.R9);
            } else if (i3 == 7862400) {
                this.R9 = TextUtils.concat(ue6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.R9);
            } else if (i3 == 2592000) {
                this.R9 = TextUtils.concat(ue6.M0(2131748253, null), ", ", this.R9);
            } else if (i3 == 1209600) {
                this.R9 = TextUtils.concat(ue6.M0(2131748269, null), ", ", this.R9);
            } else if (i3 == 604800) {
                this.R9 = TextUtils.concat(ue6.M0(2131748238, null), ", ", this.R9);
            } else if (i3 == 86400) {
                this.R9 = TextUtils.concat(ue6.M0(2131748268, null), ", ", this.R9);
            } else {
                this.R9 = TextUtils.concat(ue6.a0(null, null, 2131748239, Integer.valueOf(i3)), ", ", this.R9);
            }
        }
        TextPaint textPaint = etb.T2;
        CharSequence charSequence2 = this.R9;
        if (charSequence2 == null) {
            length = 0;
        } else {
            length = charSequence2.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence2, 0, length));
        this.N9 = ceil;
        this.O9 = ceil;
        z77 z77Var5 = this.Q5;
        if ((z77Var5.r1 && z77Var5.k.date == 2147483646) || z77Var5.w1) {
            this.N9 = ceil - gl.M(8.0f);
        }
        sc2 sc2Var = this.fb;
        if (sc2Var != null && sc2Var.O() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = z77Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.sa = ue6.S(null, Math.max(1, message5.views));
            this.ra = (int) Math.ceil(etb.T2.measureText(S2));
            this.N9 = (int) (this.ra + (((etb.T2.getTextSize() - gl.M(2.0f)) * etb.M3.getIntrinsicWidth()) / etb.M3.getIntrinsicHeight()) + gl.M(10.0f) + this.N9);
        }
        if (z77Var.D == 20) {
            ue6 D0 = ue6.D0();
            TLRPC.MessageMedia messageMedia = z77Var.k.media;
            String a0 = ue6.a0(null, null, 2131747125, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.ma = a0;
            this.la = (int) Math.ceil(etb.v2.measureText(a0));
        }
        if (this.f6 && this.k6 && ((!this.o6 || this.m6) && x2)) {
            this.va = ue6.S(null, getRepliesCount());
            this.ua = (int) Math.ceil(etb.T2.measureText(S));
            this.N9 = (int) (this.ua + (((etb.T2.getTextSize() - gl.M(2.0f)) * etb.Q3.getIntrinsicWidth()) / etb.Q3.getIntrinsicHeight()) + gl.M(10.0f) + this.N9);
        } else {
            this.va = null;
        }
        if (this.q6) {
            this.N9 = nm9.v(3.0f, etb.U3.getIntrinsicWidth(), this.N9);
        }
        if (z77Var.r1) {
            if (z77Var.m4()) {
                this.N9 = gl.M(18.0f) + this.N9;
            } else if (z77Var.n4() && z77Var.k.peer_id.channel_id != j && !z77Var.z4()) {
                this.N9 = gl.M(18.0f) + this.N9;
            }
        }
        if (this.Q5.N5()) {
            this.O.getClass();
        }
        TLRPC.TL_availableEffect effect = getEffect();
        long j6 = this.j0;
        if (effect != null) {
            j3 = effect.id;
        } else {
            j3 = j;
        }
        if (j6 != j3) {
            if (this.m0 == null) {
                sc2 sc2Var2 = this.fb;
                if (sc2Var2 != null && sc2Var2.g()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.m0 = new tl(gl.M(14.0f), 23, this, z3);
            }
            if (this.k0 == this.Q5.e1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.m0.g(yw3.g(effect.emoticon), z2);
                } else if ((effect.flags & 1) != 0) {
                    this.m0.j(effect.static_icon_id, z2);
                }
            } else {
                this.m0.g(null, z2);
            }
            if (effect != null) {
                j4 = effect.id;
            } else {
                j4 = j;
            }
            this.j0 = j4;
            this.k0 = this.Q5.e1();
        }
        if (this.j0 != j && !this.Q5.w1) {
            this.N9 = gl.M(18.0f) + this.N9;
        }
        if (replace != null) {
            int i8 = this.V6;
            if (i8 == 0) {
                i8 = gl.M(1000.0f);
                this.V6 = i8;
            }
            int i9 = i8 - this.N9;
            if (z77Var.O3()) {
                if (z77Var.D == 5) {
                    M = gl.M(20.0f);
                } else {
                    M = gl.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = yw3.m(replace, etb.T2.getFontMetricsInt(), false, null, 0);
            int ceil2 = (int) Math.ceil(etb.T2.measureText(m, 0, m.length()));
            this.Q9 = Math.min(ceil2, i9);
            if (ceil2 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, etb.T2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (z77Var.k.via_business_bot_id != j) {
                spannableStringBuilder.append(this.R9);
                spannableStringBuilder.append(charSequence);
            } else {
                spannableStringBuilder.append(charSequence);
                spannableStringBuilder.append(this.R9);
            }
            this.R9 = spannableStringBuilder;
            this.O9 += i2;
            this.N9 += i2;
            return;
        }
        this.Q9 = 0;
    }

    public final void Z3(z77 z77Var) {
        String str;
        CharSequence concat;
        int i;
        if (z77Var != null && z77Var.l5()) {
            int i2 = 0;
            if (!z77Var.k4()) {
                concat = null;
            } else {
                TLRPC.Message message = z77Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (z77Var.Y2 == null) {
                        z77Var.Y2 = new SpannableString("v");
                        zn2 zn2Var = new zn2(2131231986, 0);
                        zn2Var.r = -gl.M(3.0f);
                        zn2Var.F = gl.M(13.0f);
                        SpannableString spannableString = z77Var.Y2;
                        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(z77Var.Y2, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(z77Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = pp1.n(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (z77Var.Z2 == null) {
                        z77Var.Z2 = new SpannableString("p");
                        zn2 zn2Var2 = new zn2(2131232569, 0);
                        zn2Var2.r = gl.M(1.0f);
                        zn2Var2.F = gl.M(13.0f);
                        SpannableString spannableString2 = z77Var.Z2;
                        spannableString2.setSpan(zn2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(z77Var.Z2, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(etb.C2.measureText((String) charSequence));
                    this.C3 = ceil;
                    this.x3 = new StaticLayout(TextUtils.ellipsize(charSequence, etb.C2, ceil, TextUtils.TruncateAt.END), etb.C2, this.C3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = etb.D2;
                    if (getMeasuredWidth() > 0) {
                        i = getMeasuredWidth();
                    } else {
                        i = 9999;
                    }
                    StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.x3 = staticLayout;
                    if (staticLayout.getLineCount() > 0) {
                        i2 = (int) this.x3.getLineWidth(0);
                    }
                    this.C3 = i2;
                }
                invalidate();
            }
        }
    }

    @Override
    public final boolean a() {
        u77 u77Var = this.L;
        if ((u77Var == null || !u77Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final void a0(boolean z) {
        z77 z77Var;
        boolean z2;
        z77 z77Var2;
        byte[] bArr;
        ed2 ed2Var = this.x2;
        if (ed2Var != null && ed2Var.k != null && (z77Var = this.Q5) != null && z77Var.S3()) {
            TLRPC.MessageMedia m1 = z77.m1(this.Q5);
            boolean z3 = false;
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) m1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            qm8 qm8Var = this.x2.k;
            if (z2) {
                oca B = oca.B(this.a6);
                if (this.Q5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + z77Var2.D1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            qm0 qm0Var = qm8Var.f;
            if (qm0Var.f != z3) {
                qm0Var.a(z3, z);
            }
        }
    }

    public final void a1(Canvas canvas, tc2 tc2Var, int i, boolean z) {
        ae6 ae6Var;
        ae6 ae6Var2;
        ae6 ae6Var3;
        if (!z) {
            if (tc2Var.n && (ae6Var3 = tc2Var.m) != null) {
                ae6Var3.a();
            }
        } else if (!tc2Var.n && (ae6Var = tc2Var.m) != null) {
            ae6Var.c = -1L;
            ae6Var.b = -1L;
        }
        tc2Var.n = z;
        float[] fArr = tc2Var.o;
        RectF rectF = tc2Var.d;
        if (!z && ((ae6Var2 = tc2Var.m) == null || !ae6Var2.d())) {
            ae6 ae6Var4 = tc2Var.m;
            if (ae6Var4 != null) {
                ae6Var4.b = -1L;
                return;
            }
            return;
        }
        ae6 ae6Var5 = tc2Var.m;
        if (ae6Var5 == null) {
            ae6Var5 = new ae6();
            tc2Var.m = ae6Var5;
            ae6Var5.D = true;
            ae6Var5.t = 3.5f;
            ae6Var5.u = 0.5f;
        }
        ae6Var5.g(etb.p1(0.1f, i), etb.p1(0.3f, i), etb.p1(0.3f, i), etb.p1(1.25f, i));
        Arrays.fill(fArr, gl.M(6.0f));
        RectF rectF2 = gl.P;
        rectF2.set(rectF.left - gl.M(6.0f), rectF.top - gl.M(4.0f), rectF.right + gl.M(6.0f), rectF.bottom + gl.M(4.0f));
        tc2Var.m.e(rectF2);
        tc2Var.m.i(fArr);
        tc2Var.m.x.setStrokeWidth(gl.M(1.0f));
        tc2Var.m.draw(canvas);
        invalidate();
    }

    public final int a2(int i) {
        return etb.v0(i, this.dc);
    }

    public final float a3() {
        fd2 fd2Var = this.vb;
        boolean z = fd2Var.G1;
        boolean z2 = this.w1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return gl.S1(f2, f, fd2Var.L1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public final void a4() {
        int i;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        byte b;
        int i6;
        int i7;
        int i8;
        int i9;
        if (this.R1) {
            i = 10;
        } else {
            i = 0;
        }
        int i10 = -gl.M(i + 92);
        fd2 fd2Var = this.vb;
        boolean z = fd2Var.x0;
        oc2 oc2Var = this.D4;
        s3a s3aVar = this.E4;
        float f2 = 10.0f;
        if (z && ((b = this.M1) == 3 || b == 7)) {
            int i11 = this.b7;
            float f3 = i11;
            int i12 = (int) ((f3 - fd2Var.l0) + fd2Var.m0);
            int i13 = (int) ((f3 - fd2Var.h0) + fd2Var.i0);
            if (this.Lb && !this.I6) {
                i13 = (int) ((getVideoTranscriptionProgress() * gl.M(8.0f)) + i13);
                i12 += gl.M(8.0f);
            }
            if (fd2Var.l0 == 0.0f && fd2Var.m0 == 0.0f) {
                i12 = i13;
            }
            if (s3aVar != null) {
                if (fd2Var.o1) {
                    int M = (i13 + i10) - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - gl.M(f2);
                    int M3 = gl.M(30.0f);
                    int i14 = i11 + i10;
                    if (!this.I4) {
                        i8 = -gl.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i15 = i14 + i8;
                    int i16 = i12 + i10;
                    if (this.I4) {
                        i9 = -gl.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    s3aVar.g(M2, M3, i15, i16 + i9);
                } else {
                    int M4 = (i13 + i10) - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    s3aVar.g(M4 - gl.M(f2), gl.M(30.0f), (i11 + i10) - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress())), (i12 + i10) - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (oc2Var != null) {
                int useTranscribeButtonProgress = i13 - ((int) (getUseTranscribeButtonProgress() * gl.M(34.0f)));
                if (this.M1 == 5) {
                    i6 = 65;
                } else {
                    i6 = 72;
                }
                if (this.R1) {
                    i7 = 20;
                } else {
                    i7 = 0;
                }
                oc2Var.h(useTranscribeButtonProgress - gl.M(i6 + i7), gl.M(30.0f));
                return;
            }
            return;
        }
        if (s3aVar != null) {
            boolean z2 = fd2Var.o1;
            int i17 = this.b7 + i10;
            if (z2) {
                int M5 = i17 - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.R1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - gl.M(f);
                int M7 = gl.M(30.0f);
                int i18 = this.b7 + i10;
                if (!this.I4) {
                    i4 = -gl.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i19 = i18 + i4;
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int M8 = i19 - gl.M(f2);
                int i20 = this.b7 + i10;
                if (this.I4) {
                    i5 = -gl.M(34.0f);
                } else {
                    i5 = 0;
                }
                s3aVar.g(M6, M7, M8, i20 + i5);
            } else {
                int M9 = i17 - ((int) (gl.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - gl.M(f2);
                s3aVar.g(M10, gl.M(30.0f), M10, M10);
            }
        }
        if (oc2Var != null) {
            int useTranscribeButtonProgress2 = this.b7 - ((int) (getUseTranscribeButtonProgress() * gl.M(34.0f)));
            if (this.M1 == 5) {
                i2 = 65;
            } else {
                i2 = 72;
            }
            if (this.R1) {
                i3 = 20;
            } else {
                i3 = 0;
            }
            oc2Var.h(useTranscribeButtonProgress2 - gl.M(i2 + i3), gl.M(30.0f));
        }
    }

    @Override
    public final void b(boolean z, boolean z2) {
        this.La = z;
        if (z) {
            this.Ma = z2;
        } else {
            this.Ma = false;
        }
    }

    @Override
    public final void b0(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.b0(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void b1(Canvas canvas, float f) {
        x77 x77Var;
        p99 p99Var;
        Paint paint;
        tc2 tc2Var;
        tc2 tc2Var2;
        if (v2() && this.Q5 != null && f > 0.0f) {
            if (this.Dd == null) {
                this.Dd = new Paint(1);
            }
            float compactLeft = getCompactLeft();
            ArrayList arrayList = this.Q5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                compactLeft = Math.max(compactLeft, this.o0 + this.Q5.v2);
            }
            if (this.m3 != null) {
                compactLeft = Math.max(compactLeft, this.s3 + x77Var.c);
            }
            if (this.O1) {
                ml mlVar = this.U0;
                if (mlVar.R0) {
                    compactLeft = Math.max(compactLeft, mlVar.w());
                }
            }
            if (this.w9 && this.h9 != null) {
                compactLeft = Math.max(compactLeft, getCompactLeft() + this.r9);
            }
            if (this.wc && (tc2Var2 = this.uc) != null) {
                compactLeft = Math.max(compactLeft, tc2Var2.d.right);
            }
            if (this.xc && (tc2Var = this.vc) != null) {
                compactLeft = Math.max(compactLeft, tc2Var.d.right);
            }
            if (!this.O.p) {
                compactLeft = Math.max(compactLeft, p99Var.b + p99Var.o);
            }
            if (this.Q5.D != 0 && !this.O1) {
                compactLeft = Math.max(compactLeft, getBackgroundDrawableRight() - gl.M(10.0f));
            }
            if (this.M9 != null) {
                compactLeft = Math.max(compactLeft, this.P9 + this.N9);
            }
            float M = gl.M(8.0f);
            RectF rectF = gl.P;
            rectF.set(M, gl.M(2.0f) + getPaddingTop(), Math.min(compactLeft + M, getMeasuredWidth() - M), getMeasuredHeight() - gl.M(2.0f));
            this.Dd.setColor(etb.v0(etb.ua, this.dc));
            this.Dd.setAlpha((int) (paint.getAlpha() * f));
            float M2 = gl.M(wja.U0);
            canvas.drawRoundRect(rectF, M2, M2, this.Dd);
        }
    }

    public final Drawable b2(String str) {
        Drawable drawable;
        atb atbVar = this.dc;
        if (atbVar != null) {
            drawable = atbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return etb.P0(str);
    }

    public final boolean b3() {
        z77 z77Var;
        if (!v2()) {
            if (!this.f6 || this.i6 || ((this.H6 && !this.l6) || (z77Var = this.Q5) == null || z77Var.O3() || !this.Q5.j5())) {
                z77 z77Var2 = this.Q5;
                if (z77Var2 == null || z77.B0(z77Var2.k) != 489000) {
                    z77 z77Var3 = this.Q5;
                    if (z77Var3 != null) {
                        if (z77Var3.l2 || z77Var3.k.guestchat_via_from != null) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void b4() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().p2() != null && getDelegate().p2().y(this.Q5)) {
            hrb p2 = getDelegate().p2();
            int i3 = 0;
            if (p2.q0) {
                c = 2;
            } else if (p2.s0) {
                c = 3;
            } else if (p2.u0) {
                c = 4;
            } else if (f2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.T1) {
                    i2 = this.p0 - gl.M(10.0f);
                } else {
                    boolean z = this.U1;
                    int i4 = this.p0;
                    if (z) {
                        M2 = gl.M(1.0f);
                    } else {
                        M2 = gl.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().p2().b0(gl.M(10.0f) + i2 + this.a2, this.Y1);
            } else if (c == 1) {
                S3();
                getDelegate().p2().b0((int) this.s3, (int) this.t3);
            } else if (c == 3) {
                u77 u77Var = this.L;
                if (u77Var != null && !u77Var.i) {
                    i = (int) this.s3;
                } else {
                    float f = 12.0f;
                    if (this.Q5.O3()) {
                        i = getExtraTextX() + gl.M(12.0f) + this.N6;
                        if (this.Q5.D == 19) {
                            i -= Math.max(0, (gl.M(14.0f) + (Math.max(this.X7, this.Z7) + i)) - gl.q.x);
                        }
                    } else {
                        boolean z2 = this.C6;
                        int i5 = this.N6;
                        if (z2) {
                            M = gl.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.K) {
                                f = 18.0f;
                            }
                            M = gl.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.vb.h0)) - gl.M(1.33f);
                int i6 = this.r0;
                S3();
                hrb p22 = getDelegate().p2();
                int M4 = gl.M(10.0f) + M3;
                ad2 ad2Var = this.s0;
                if (ad2Var != null) {
                    i3 = ad2Var.o;
                }
                p22.b0(M4 - i3, gl.M(22.0f) + i6);
            } else {
                getDelegate().p2().b0(this.o0, this.u0);
            }
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        sc2 sc2Var = this.fb;
        if (sc2Var != null) {
            sc2Var.V0(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(MotionEvent motionEvent) {
        tc2 tc2Var;
        tc2 tc2Var2;
        tc2 tc2Var3;
        tc2 tc2Var4;
        sc2 sc2Var;
        int i;
        yc2 yc2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.wc && !this.xc) {
            if (this.Q7 != null && (sc2Var = this.fb) != null && sc2Var.d0()) {
                float x = motionEvent.getX();
                float P1 = P1(motionEvent);
                boolean O5 = this.Q5.O5();
                int i2 = this.U7;
                if (O5) {
                    i = Math.max(this.X7, this.Z7) + i2;
                } else {
                    i = this.O6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.U7 && x <= i) {
                        float f = this.V7;
                        if (P1 >= f && P1 <= f + this.W7) {
                            this.e8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.i8 = x;
                            this.j8 = getY() + P1;
                            rf0 rf0Var = this.Xa;
                            if (rf0Var != null) {
                                rf0Var.setHotspot(x, P1);
                                this.f8 = false;
                                this.g8 = true;
                                postDelayed(new jc2(this, (byte) 3), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            h51 h51Var = this.Sa;
                            if (h51Var != null) {
                                h51Var.c(true);
                                this.Va = x;
                                this.Wa = P1;
                            }
                            u();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.e8) {
                            o();
                            this.e8 = false;
                            rf0 rf0Var2 = this.Xa;
                            if (rf0Var2 != null) {
                                if (!this.f8) {
                                    rf0Var2.setState(new int[]{16842919, 16842910});
                                    post(new jc2(this, (byte) 4));
                                } else {
                                    rf0Var2.setState(new int[0]);
                                }
                                this.f8 = false;
                                this.g8 = false;
                                invalidate();
                            }
                            h51 h51Var2 = this.Sa;
                            if (h51Var2 != null) {
                                h51Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Ka;
                            sc2 sc2Var2 = this.fb;
                            if (z) {
                                if (sc2Var2 != null) {
                                    TLRPC.Chat chat = this.Ha;
                                    if (chat != null) {
                                        sc2Var2.W1(this, chat, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                                        yc2Var = this;
                                    } else {
                                        yc2Var = this;
                                        TLRPC.User user = yc2Var.Fa;
                                        if (user != null) {
                                            sc2Var2.W(yc2Var, user, yc2Var.h1, yc2Var.i1);
                                        } else if (yc2Var.Ia != null) {
                                            sc2Var2.Q0(yc2Var);
                                        }
                                    }
                                }
                            } else {
                                yc2Var = this;
                                if (sc2Var2 != null && (yc2Var.Q5.B2() || yc2Var.Q5.e4() || yc2Var.M7 || ((message = yc2Var.Q5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    yc2Var.fb.H(yc2Var, yc2Var.Q5.N1(), x, P1, false);
                                }
                            }
                        }
                    } else {
                        yc2Var = this;
                        if (motionEvent.getAction() == 3) {
                            yc2Var.e8 = false;
                            yc2Var.f8 = false;
                            rf0 rf0Var3 = yc2Var.Xa;
                            if (rf0Var3 != null) {
                                rf0Var3.setState(new int[0]);
                            }
                            yc2Var.invalidate();
                            h51 h51Var3 = yc2Var.Sa;
                            if (h51Var3 != null) {
                                h51Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= yc2Var.U7 && x <= i) {
                                float f2 = yc2Var.V7;
                                if (P1 >= f2 && P1 <= f2 + yc2Var.W7) {
                                    if (yc2Var.Xa != null && yc2Var.g8) {
                                        if (Math.sqrt(Math.pow((yc2Var.getY() + P1) - yc2Var.j8, 2.0d) + Math.pow(x - yc2Var.i8, 2.0d)) > 0.75d) {
                                            yc2Var.g8 = false;
                                        }
                                    }
                                }
                            }
                            yc2Var.e8 = false;
                            yc2Var.f8 = false;
                            yc2Var.g8 = false;
                            rf0 rf0Var4 = yc2Var.Xa;
                            if (rf0Var4 != null) {
                                rf0Var4.setState(new int[0]);
                            }
                            yc2Var.invalidate();
                            h51 h51Var4 = yc2Var.Sa;
                            if (h51Var4 != null) {
                                h51Var4.c(false);
                            }
                        }
                    }
                    return yc2Var.e8;
                }
                yc2Var = this;
                return yc2Var.e8;
            }
        } else {
            float x2 = motionEvent.getX();
            float P12 = P1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.fb != null) {
                    if (this.wc && (tc2Var4 = this.uc) != null && F2(tc2Var4, x2, P12)) {
                        tc2Var2 = this.uc;
                    } else if (this.xc && (tc2Var3 = this.vc) != null && F2(tc2Var3, x2, P12)) {
                        tc2Var2 = this.vc;
                    } else {
                        tc2Var2 = null;
                    }
                    if (tc2Var2 != null && (tc2Var2.a || this.fb.d0())) {
                        this.zc = tc2Var2;
                        tc2Var2.e.c(true);
                        rf0 rf0Var5 = tc2Var2.k;
                        if (rf0Var5 != null) {
                            rf0Var5.setHotspot(x2, P12);
                            tc2Var2.k.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        u();
                        return true;
                    }
                }
            } else if (action == 1) {
                tc2 tc2Var5 = this.zc;
                if (tc2Var5 != null) {
                    o();
                    g3();
                    playSoundEffect(0);
                    if (tc2Var5.a) {
                        TLRPC.Chat chat2 = this.Ha;
                        if (chat2 != null) {
                            this.fb.W1(this, chat2, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Fa;
                        sc2 sc2Var3 = this.fb;
                        if (user2 != null) {
                            sc2Var3.W(this, user2, this.h1, this.i1);
                            return true;
                        }
                        sc2Var3.Q0(this);
                        return true;
                    }
                    this.fb.H(this, this.Q5.N1(), x2, P12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    g3();
                } else if (action == 2 && (tc2Var = this.zc) != null && !F2(tc2Var, x2, P12)) {
                    o();
                    g3();
                }
                if (this.zc != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c1(android.graphics.Canvas r46, boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.c1(android.graphics.Canvas, boolean):void");
    }

    public Paint c2(String str) {
        Paint paint;
        atb atbVar = this.dc;
        if (atbVar != null) {
            paint = atbVar.e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return etb.T0(str);
    }

    public final j96 c3() {
        j96 j96Var;
        ArrayList arrayList = this.w4;
        if (!arrayList.isEmpty()) {
            j96Var = (j96) arrayList.get(0);
            arrayList.remove(0);
        } else {
            j96Var = new j96(true);
        }
        j96Var.reset();
        this.x4.add(j96Var);
        return j96Var;
    }

    public final void c4(int i, int i2) {
        ArrayList arrayList;
        x77 x77Var = this.m3;
        fd2 fd2Var = this.vb;
        if (x77Var != null && (arrayList = x77Var.e) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                w77 w77Var = (w77) obj;
                ArrayList arrayList2 = w77Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((mua) obj2).j((i - w77Var.r(this.m3.e, fd2Var)) - this.s3, getWidth(), (i2 - w77Var.r(this.m3.e, fd2Var)) - this.t3);
                }
            }
        }
        StaticLayout staticLayout = this.R7;
        if (staticLayout != null) {
            float height = (-this.V7) - staticLayout.getHeight();
            ArrayList arrayList3 = this.gc;
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                ((mua) obj3).j(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList4 = getMessageObject().B2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                w77 w77Var2 = (w77) obj4;
                ArrayList arrayList5 = w77Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((mua) obj5).j((i - w77Var2.r(getMessageObject().B2, fd2Var)) - this.u0, getWidth(), (i2 - w77Var2.r(getMessageObject().B2, fd2Var)) - this.u0);
                }
            }
        }
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        ak1 ak1Var = this.w;
        if (ak1Var != null) {
            ak1Var.b();
        }
    }

    public final boolean d0(MotionEvent motionEvent) {
        z77 z77Var = this.Q5;
        if (z77Var == null || z77Var.y2 == null || z77Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
        motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
        bq9 bq9Var = this.Q5.y2;
        sc2 sc2Var = this.fb;
        bq9Var.E = this;
        bq9Var.F = sc2Var;
        boolean L = bq9Var.L(motionEvent);
        motionEvent.offsetLocation(this.o0, topicSeparatorTopPadding);
        return L;
    }

    public final void d1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.d1(android.graphics.Canvas):void");
    }

    public final float d2(float f) {
        float f2;
        float f3;
        if (y2() && this.M9 != null) {
            return getCompactNameTimeY();
        }
        if (I3() && this.M1 != 7) {
            return ((getPhotoBottom() + this.w0) - gl.M(7.3f)) - this.M9.getHeight();
        }
        int i = this.e7;
        if (!this.G && !this.F) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - gl.M(f2)) - this.M9.getHeight()) + f;
        boolean z = this.Lb;
        fd2 fd2Var = this.vb;
        if (z && !v2()) {
            if (this.K) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.O.i(fd2Var.L1) + gl.M(f3));
        }
        u77 u77Var = this.L;
        if (u77Var != null) {
            t77 t77Var = u77Var.m;
            float f4 = M + t77Var.h;
            if (t77Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (fd2Var.j0 - fd2Var.k0) + M;
    }

    public final y67 d3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        y67 y67Var = (y67) b2(str);
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.O3() && R2()) {
            int i4 = 0;
            if (!"drawableMsgOutSelected".equals(str) && !"drawableMsgOutMediaSelected".equals(str)) {
                r1 = 0;
            } else {
                r1 = 1;
            }
            if (!"drawableMsgOutMedia".equals(str) && !"drawableMsgOutMediaSelected".equals(str)) {
                i = 0;
            } else {
                i = 1;
            }
            atb atbVar = this.dc;
            int i5 = w6d.c[0];
            if (atbVar != null) {
                i2 = atbVar.k(i5);
            } else {
                i2 = etb.lm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (atbVar != null) {
                    o = atbVar.b();
                } else {
                    o = etb.I.o();
                }
                int b = w6d.b(atbVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int v = etb.v(i3, b);
                if (r1 != 0) {
                    v = etb.v(v, etb.v0(etb.Sc, atbVar));
                }
                valueOf = Integer.valueOf(v);
            }
            if (valueOf != null) {
                y67[] y67VarArr = this.qc;
                if (y67VarArr == null) {
                    y67VarArr = new y67[4];
                    this.qc = y67VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (y67VarArr[i6] == null) {
                    y67VarArr[i6] = new y67(i, true, r1, this.dc);
                }
                y67 y67Var2 = this.qc[i6];
                y67Var2.w = valueOf;
                return y67Var2;
            }
        }
        return y67Var;
    }

    public void d4() {
        int i;
        z77 z77Var = this.Q5;
        if (z77Var == null) {
            return;
        }
        float f = this.wd + this.xd;
        if (!z77Var.O3() || this.Q5.D2) {
            f += this.r1;
        }
        if (v2()) {
            f += getCompactSideMenuShift();
        } else if (this.X6 && !this.Q5.O3() && this.M != null) {
            if (b3()) {
                i = 48;
            } else {
                i = 0;
            }
            f += gl.M(71 - i) * this.Z6;
        }
        setTranslationX(f);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 z77Var;
        if (i == or7.m1) {
            setSpoilersSuppressed(false);
        } else if (i == or7.l1) {
            setSpoilersSuppressed(true);
        } else if (i == or7.E0) {
            TLRPC.User user = this.wa;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.Q5);
            }
        } else if (i == or7.l4) {
            invalidate();
        } else if (i == or7.X2 && (z77Var = this.Q5) != null) {
            TLRPC.MessageMedia messageMedia = z77Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                z3(z77Var, this.L, this.G, this.F, this.H, false);
            }
        }
    }

    @Override
    public final void e(RectF rectF) {
        RectF rectF2 = this.zd;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final boolean e0(int i, MotionEvent motionEvent) {
        int i2;
        mua muaVar;
        int i3;
        int i4;
        x77 x77Var;
        x77 x77Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        u77 u77Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.Q5.z2() && (u77Var = this.L) != null && !u77Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof yc2) {
                        yc2 yc2Var = (yc2) childAt;
                        u77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
                        r77 currentPosition = yc2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.L.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && yc2Var != this) {
                                motionEvent.offsetLocation(getLeft() - yc2Var.getLeft(), getTop() - yc2Var.getTop());
                                boolean e0 = yc2Var.e0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - yc2Var.getLeft()), -(getTop() - yc2Var.getTop()));
                                return e0;
                            }
                        }
                    }
                }
            }
            if (!this.P5) {
                int x = (int) motionEvent.getX();
                int P1 = (int) P1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                fd2 fd2Var = this.vb;
                if (actionMasked == 0) {
                    int i11 = this.o0;
                    if (x >= i11 && P1 >= (i7 = this.u0)) {
                        z77 z77Var = this.Q5;
                        if (x <= i11 + z77Var.v2 && P1 <= z77Var.V5(fd2Var) + i7) {
                            ArrayList arrayList = this.Q5.B2;
                            for (int i12 = 0; i12 < arrayList.size() && ((w77) arrayList.get(i12)).r(this.Q5.B2, fd2Var) <= P1; i12++) {
                                w77 w77Var = (w77) arrayList.get(i12);
                                if (w77Var.n()) {
                                    i8 = (int) this.Q5.x2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = w77Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    mua muaVar2 = (mua) obj;
                                    boolean z2 = z;
                                    if (muaVar2.getBounds().contains((x - this.o0) + i8, (int) ((P1 - this.u0) - w77Var.r(this.Q5.B2, fd2Var)))) {
                                        this.O5 = muaVar2;
                                        return z2;
                                    }
                                    z = z2;
                                }
                            }
                        }
                    }
                    boolean z3 = z;
                    if (this.m3 != null) {
                        float f = x;
                        float f2 = this.s3;
                        if (f >= f2) {
                            float f3 = P1;
                            float f4 = this.t3;
                            if (f3 >= f4 && f <= f2 + x77Var.c && f3 <= f4 + x77Var.c(fd2Var)) {
                                ArrayList arrayList3 = this.m3.e;
                                for (int i14 = 0; i14 < arrayList3.size() && ((w77) arrayList3.get(i14)).r(this.m3.e, fd2Var) <= f3; i14++) {
                                    w77 w77Var2 = (w77) arrayList3.get(i14);
                                    if (w77Var2.n()) {
                                        i6 = (int) this.m3.d;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = w77Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        mua muaVar3 = (mua) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (muaVar3.getBounds().contains((int) ((f - this.s3) + i6), (int) ((f3 - this.t3) - w77Var2.r(this.m3.e, fd2Var)))) {
                                            this.O5 = muaVar3;
                                            return z3;
                                        }
                                        arrayList3 = arrayList5;
                                        f = f5;
                                    }
                                }
                            }
                        }
                    }
                    if (this.q3 != null) {
                        float f6 = x;
                        float f7 = this.u5;
                        if (f6 >= f7) {
                            float f8 = P1;
                            float f9 = this.v5;
                            if (f8 > f9 && f6 <= f7 + x77Var2.c && f8 <= f9 + x77Var2.c(fd2Var)) {
                                ArrayList arrayList6 = this.q3.e;
                                for (int i16 = 0; i16 < arrayList6.size() && ((w77) arrayList6.get(i16)).r(this.q3.e, fd2Var) <= f8; i16++) {
                                    w77 w77Var3 = (w77) arrayList6.get(i16);
                                    if (w77Var3.n()) {
                                        i5 = (int) this.q3.d;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = w77Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        mua muaVar4 = (mua) obj3;
                                        if (muaVar4.getBounds().contains((int) ((f6 - this.u5) + i5), (int) ((f8 - this.v5) - w77Var3.r(this.q3.e, fd2Var)))) {
                                            this.O5 = muaVar4;
                                            return z3;
                                        }
                                    }
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                } else if (actionMasked == 1 && this.O5 != null) {
                    playSoundEffect(0);
                    this.ic.rewind();
                    x77 x77Var3 = this.q3;
                    if (x77Var3 != null) {
                        ArrayList arrayList8 = x77Var3.e;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            w77 w77Var4 = (w77) obj4;
                            ArrayList arrayList9 = w77Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((mua) obj5).getBounds();
                                this.ic.addRect(bounds.left, w77Var4.r(this.q3.e, fd2Var) + bounds.top, bounds.right, w77Var4.r(this.q3.e, fd2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    x77 x77Var4 = this.m3;
                    if (x77Var4 != null) {
                        ArrayList arrayList10 = x77Var4.e;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            w77 w77Var5 = (w77) obj6;
                            ArrayList arrayList11 = w77Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((mua) obj7).getBounds();
                                this.ic.addRect(bounds2.left, w77Var5.r(this.m3.e, fd2Var) + bounds2.top, bounds2.right, w77Var5.r(this.m3.e, fd2Var) + bounds2.bottom, Path.Direction.CW);
                            }
                        }
                    } else {
                        ArrayList arrayList12 = this.Q5.B2;
                        if (arrayList12 != null) {
                            int size8 = arrayList12.size();
                            int i22 = 0;
                            while (i22 < size8) {
                                Object obj8 = arrayList12.get(i22);
                                i22++;
                                w77 w77Var6 = (w77) obj8;
                                ArrayList arrayList13 = w77Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((mua) obj9).getBounds();
                                    this.ic.addRect(bounds3.left, w77Var6.r(this.Q5.B2, fd2Var) + bounds3.top, bounds3.right, w77Var6.r(this.Q5.B2, fd2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.ic;
                    RectF rectF = this.c4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.P5 = true;
                    this.O5.q = new jc2(this, (byte) 9);
                    x77 x77Var5 = this.q3;
                    if (x77Var5 != null) {
                        ArrayList arrayList14 = x77Var5.e;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            w77 w77Var7 = (w77) obj10;
                            if (w77Var7.n()) {
                                i4 = (int) this.q3.d;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = w77Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((mua) obj11).k((x - this.u5) + i4, (P1 - w77Var7.r(this.q3.e, fd2Var)) - this.v5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    x77 x77Var6 = this.m3;
                    if (x77Var6 != null) {
                        ArrayList arrayList16 = x77Var6.e;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            w77 w77Var8 = (w77) obj12;
                            if (w77Var8.n()) {
                                i3 = (int) this.m3.d;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = w77Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((mua) obj13).k((x - this.s3) + i3, (P1 - w77Var8.r(this.m3.e, fd2Var)) - this.t3, sqrt, false);
                                x = x;
                            }
                        }
                    } else {
                        ArrayList arrayList18 = this.Q5.B2;
                        if (arrayList18 != null) {
                            int size14 = arrayList18.size();
                            int i28 = 0;
                            while (i28 < size14) {
                                Object obj14 = arrayList18.get(i28);
                                i28++;
                                w77 w77Var9 = (w77) obj14;
                                if (w77Var9.n()) {
                                    i2 = (int) this.Q5.x2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = w77Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((mua) obj15).k((x - this.o0) + i2, (P1 - w77Var9.r(this.Q5.B2, fd2Var)) - this.u0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof ub9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof yc2) {
                                yc2 yc2Var2 = (yc2) childAt2;
                                ArrayList arrayList20 = yc2Var2.gc;
                                if (yc2Var2.getMessageObject() != null && yc2Var2.getMessageObject().N1() == getMessageObject().e1() && !arrayList20.isEmpty()) {
                                    ((mua) arrayList20.get(0)).q = new kb2(this, yc2Var2, (byte) 6);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((mua) obj16).k(muaVar.getBounds().centerX(), muaVar.getBounds().centerY(), sqrt, false);
                                    }
                                }
                            }
                        }
                    }
                    this.O5 = null;
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final void e1(Canvas canvas, float f) {
        if (!this.Q5.q4() && !this.Q5.F4() && !this.R1 && !this.T1 && !this.U1) {
            return;
        }
        G1().a(canvas, f);
    }

    public final int e2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.Q4;
            if (i2 < arrayList.size()) {
                TLRPC.TodoItem todoItem = ((xc2) arrayList.get(i2)).t;
                if (todoItem != null && todoItem.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void e3(z77 z77Var) {
        final int i = this.a6;
        kb2 kb2Var = new kb2(this, z77Var, (byte) 4);
        aq3 aq3Var = lj8.a;
        TLRPC.Document F0 = z77Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (!fg7.s1(i).l4.E0.f && lj8.b.get(Long.valueOf(j)) == null && !lj8.c.containsKey(Long.valueOf(j))) {
                HashMap hashMap = lj8.d;
                ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j));
                if (arrayList != null) {
                    arrayList.add(kb2Var);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(kb2Var);
                hashMap.put(Long.valueOf(j), arrayList2);
                final TLRPC.Message message = z77Var.k;
                final String language = ue6.D0().y.getLanguage();
                final float f = gl.p;
                aq3 aq3Var2 = lj8.a;
                if (aq3Var2 == null) {
                    aq3Var2 = new aq3("pkpass", true);
                    lj8.a = aq3Var2;
                }
                aq3Var2.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj8.run():void");
                    }
                });
            }
        }
    }

    public final void e4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.e4():void");
    }

    @Override
    public final void f(Canvas canvas, float f) {
        if (this.zd == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.Ad.rewind();
        this.Ad.addRoundRect(this.zd, gl.M(8.0f), gl.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.Ad);
        if (L0()) {
            canvas.save();
            canvas.translate(0.0f, getPaddingTop());
            M0(canvas, true, false);
            canvas.restore();
        }
        draw(canvas);
        canvas.restore();
    }

    public final void f0() {
        byte b;
        z77 z77Var = this.Q5;
        if (z77Var != null) {
            TLRPC.MessageMedia n1 = z77.n1(z77Var.k);
            if ((n1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) n1).game_outcome != null && !this.R) {
                Drawable t = this.U0.t();
                if (t instanceof s69) {
                    s69 s69Var = (s69) t;
                    if ((s69Var.n0 != null || s69Var.Z0) && !this.R && (b = s69Var.K) != 1 && b == 2) {
                        if (!s69Var.Y0) {
                            float o = s69Var.o();
                            if (s69Var.V0 != null) {
                                o = s69Var.b0 / s69Var.b1;
                            }
                            if (o <= 0.95f) {
                                return;
                            }
                        }
                        this.R = true;
                        sc2 sc2Var = this.fb;
                        if (sc2Var != null) {
                            sc2Var.o1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void f1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.f1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final boolean f2() {
        if (this.m3 != null) {
            return true;
        }
        return false;
    }

    public final void f3() {
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.B2 != null) {
            for (int i = 0; i < this.Q5.B2.size(); i++) {
                w77 w77Var = (w77) this.Q5.B2.get(i);
                rf0 rf0Var = w77Var.T;
                if (rf0Var != null) {
                    rf0Var.setCallback(this);
                    w77Var.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.m3 != null) {
            for (int i2 = 0; i2 < this.m3.e.size(); i2++) {
                w77 w77Var2 = (w77) this.m3.e.get(i2);
                rf0 rf0Var2 = w77Var2.T;
                if (rf0Var2 != null) {
                    rf0Var2.setCallback(this);
                    w77Var2.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (v2()) {
            invalidate();
        }
    }

    public final hr9 f4() {
        if (this.Q5 != null && R2()) {
            return (hr9) this.Q5.y2.g.get(0);
        }
        return null;
    }

    @Override
    public final void g(float f) {
        z77 z77Var = this.Q5;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.z().k0(this.Q5, f);
        W3();
    }

    public final boolean g0(MotionEvent motionEvent) {
        if (!this.s8 || this.w8 == null || this.Ua == null || this.fb == null) {
            return false;
        }
        float x = motionEvent.getX();
        float P1 = P1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.ab;
        if (action == 0) {
            if (rectF.contains(x, P1)) {
                this.Ua.c(true);
                rf0 rf0Var = this.v8;
                if (rf0Var != null) {
                    rf0Var.setHotspot(x, P1);
                    this.v8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.Ua.i && !rectF.contains(x, P1)) {
                this.Ua.c(false);
                rf0 rf0Var2 = this.v8;
                if (rf0Var2 != null) {
                    rf0Var2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.Ua.i) {
                this.fb.G(this);
            }
            this.Ua.c(false);
            rf0 rf0Var3 = this.v8;
            if (rf0Var3 != null) {
                rf0Var3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.Ua.c(false);
            rf0 rf0Var4 = this.v8;
            if (rf0Var4 != null) {
                rf0Var4.setState(new int[0]);
            }
        }
        return this.Ua.i;
    }

    public final void g1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        z77 z77Var = this.Q5;
        if (z77Var != null && !z77Var.q4()) {
            float f3 = this.u0;
            fd2 fd2Var = this.vb;
            if (fd2Var.m2) {
                float f4 = fd2Var.o2;
                float f5 = fd2Var.L1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (fd2Var.L1 != 1.0f && fd2Var.H0) {
                canvas.save();
                y67 y67Var = this.L6;
                if (y67Var != null) {
                    Rect bounds = y67Var.getBounds();
                    if (this.Q5.O3() && !this.C6 && !this.G) {
                        canvas.clipRect(gl.M(4.0f) + bounds.left, gl.M(4.0f) + bounds.top, bounds.right - gl.M(10.0f), bounds.bottom - gl.M(4.0f));
                    } else {
                        canvas.clipRect(gl.M(4.0f) + bounds.left, gl.M(4.0f) + bounds.top, bounds.right - gl.M(4.0f), bounds.bottom - gl.M(4.0f));
                    }
                }
                gm7 gm7Var = this.Nc;
                if (gm7Var != null && gm7Var.h) {
                    z77 z77Var2 = this.Q5;
                    f1(this.o0, f, canvas, z77Var2.B2, z77Var2.x2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    f1(this.o0, f, canvas, fd2Var.I0, fd2Var.O0, false, 1.0f - fd2Var.L1, true, false, false, false);
                    z77 z77Var3 = this.Q5;
                    f1(this.o0, f, canvas, z77Var3.B2, z77Var3.x2, true, fd2Var.L1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = fd2Var.E1;
            if (z && this.L6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.v1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float A = nf4.A(1.0f, fd2Var.L1, this.Q5.V5(fd2Var) * i2, f3);
                    float f6 = fd2Var.o2;
                    if (this.v1) {
                        i3 = 1;
                    }
                    f2 = A;
                    f = f6 - ((this.Q5.V5(fd2Var) * i3) * fd2Var.L1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = gl.P;
                rectF.set(this.L6.getBounds());
                if (this.Q5.O3() && !this.C6 && !this.G) {
                    rectF.left += gl.M(4.0f);
                    M = rectF.right - gl.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += gl.M(4.0f);
                    M = rectF.right - gl.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = fd2Var.o2;
                canvas.clipRect(f7, f8, M, this.Q5.V5(fd2Var) + f8 + gl.M(4.0f));
                z77 z77Var4 = this.Q5;
                f1(this.o0, f, canvas, z77Var4.B2, z77Var4.x2, false, 1.0f - fd2Var.L1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.L6.getBounds());
                if (this.Q5.O3() && !this.C6 && !this.G) {
                    rectF.left += gl.M(4.0f);
                    M2 = rectF.right - gl.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += gl.M(4.0f);
                    M2 = rectF.right - gl.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.u0, M2, gl.M(4.0f) + this.Q5.V5(fd2Var) + i);
                z77 z77Var5 = this.Q5;
                f1(this.o0, f2, canvas, z77Var5.B2, z77Var5.x2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            z77 z77Var6 = this.Q5;
            f1(this.o0, f, canvas, z77Var6.B2, z77Var6.x2, true, 1.0f, true, false, false, false);
        }
    }

    public final boolean g2() {
        if (v2()) {
            z77 z77Var = this.Q5;
            if (z77Var.D != 27 && !z77Var.q4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g3() {
        tc2 tc2Var = this.zc;
        if (tc2Var != null) {
            rf0 rf0Var = tc2Var.k;
            if (rf0Var != null) {
                rf0Var.setState(StateSet.NOTHING);
            }
            this.zc.e.c(false);
            this.zc = null;
            invalidate();
        }
    }

    public final boolean g4() {
        if (this.Q5 != null && R2() && !v2()) {
            if ((TextUtils.isEmpty(this.Q5.z) || this.w1) && this.O.p) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new gc2(this);
    }

    public int getAdditionalPaddingHeight() {
        return this.Sc;
    }

    public CharSequence getAdminAccessibilityText() {
        StaticLayout staticLayout = this.m9;
        if (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.m9.getText());
        wm0[] wm0VarArr = (wm0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), wm0.class);
        for (int length = wm0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(wm0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(wm0VarArr[length]);
            if (spanStart >= 0 && spanEnd >= spanStart) {
                spannableStringBuilder.delete(spanStart, spanEnd);
            }
        }
        String trim = spannableStringBuilder.toString().trim();
        if (TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    @Override
    public float getAlpha() {
        if (this.tb) {
            return this.ub;
        }
        return super.getAlpha();
    }

    public defpackage.gm[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.getAnimatedEmojiSpans():gm[]");
    }

    public float getAnimationOffsetX() {
        return this.xd;
    }

    public ImageReceiver getAvatarImage() {
        if (this.G6) {
            return this.A7;
        }
        return null;
    }

    public q67 getBackgroundDrawable() {
        return this.gb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        r77 r77Var = this.M;
        int i2 = 0;
        if (r77Var != null) {
            int i3 = 4;
            if ((r77Var.l & 4) == 0) {
                i = gl.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.M.l & 8) == 0) {
                z77 z77Var = this.Q5;
                if (z77Var != null && z77Var.O3()) {
                    i3 = 3;
                }
                i += gl.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.K;
        if (!z || !this.J) {
            if (z) {
                i2 = gl.M(1.0f);
            } else {
                i2 = gl.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.e7) - i2) + i;
        if (!this.C6) {
            if (this.J) {
                backgroundDrawableTop += gl.M(1.0f);
            }
            if (this.K) {
                return gl.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        z77 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.O3()) {
            boolean z = this.Lb;
            int i3 = this.d7 - this.b7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * gl.M(9.0f)));
            }
            if (this.C6) {
                i2 = gl.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Lb) {
            if (!O2()) {
                if ((this.f6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || z77.B0(messageObject.k) == 489000)) && this.G6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = gl.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * gl.M(6.0f)));
        } else {
            if (!O2()) {
                if ((this.f6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || z77.B0(messageObject.k) == 489000)) && this.G6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = gl.M(f2);
            if (!this.C6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + gl.M(f) + M;
        }
        u77 u77Var = this.L;
        if (u77Var != null && !u77Var.i && (i = this.M.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Lb) {
            if (this.K) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * gl.M(6.0f)));
            }
        } else if (!this.C6 && this.K) {
            return gl.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        z77 z77Var;
        z77 z77Var2;
        int i2 = this.b7;
        if (this.Lb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * gl.M(3.0f)));
            if (this.K && (z77Var2 = this.Q5) != null && z77Var2.O3()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * gl.M(6.0f)));
            }
            if (this.K && ((z77Var = this.Q5) == null || !z77Var.O3())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * gl.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.C6) {
                M = 0;
            } else {
                M = gl.M(3.0f);
            }
            i = i2 - M;
            if (!this.C6 && this.K) {
                i -= gl.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        r77 r77Var = this.M;
        int i2 = 0;
        if (r77Var != null && (r77Var.l & 4) == 0) {
            i = 0 - gl.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.J) {
            i2 = gl.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.C6 && this.J) {
            return i3 - gl.M(1.0f);
        }
        return i3;
    }

    public int getBackgroundHeight() {
        return this.pb;
    }

    public ImageReceiver getBlurredPhotoImage() {
        return this.V0;
    }

    public int getBottomActionPadding() {
        fd2 fd2Var = this.vb;
        if (fd2Var.C1) {
            return gl.V1(fd2Var.L1, fd2Var.B1, this.e0);
        }
        return this.e0;
    }

    @Override
    public int getBoundsLeft() {
        boolean z;
        int i;
        int i2;
        float f;
        int M;
        int i3;
        float f2;
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.O3()) {
            z = true;
        } else {
            z = false;
        }
        if (b3()) {
            if (this.M != null) {
                f2 = 73.0f;
            } else {
                z77 z77Var2 = this.Q5;
                if (z77Var2 != null && z77Var2.j2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = gl.M(f2);
        } else {
            i = 0;
        }
        if (z && (V(this.Q5) || this.I4)) {
            i2 = gl.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.I5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            z77 z77Var3 = this.Q5;
            if (z77Var3 != null && z77Var3.O3()) {
                M = (getMeasuredWidth() - widthForButtons) - gl.M(10.0f);
            } else {
                int i4 = this.N6;
                if (!this.C6 && !this.K) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + gl.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((hp0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.T != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.T.j()) - gl.M(18.0f))) / 2);
        }
        if (this.f0 != null) {
            backgroundDrawableLeft = Math.min(this.a7 - ((int) getCompactSideMenuShift()), backgroundDrawableLeft);
        }
        return Math.max(0, backgroundDrawableLeft);
    }

    @Override
    public int getBoundsRight() {
        int i;
        float f;
        int M;
        z77 z77Var = this.Q5;
        if (z77Var != null && !z77Var.O3() && (V(this.Q5) || this.I4)) {
            i = gl.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.I5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            z77 z77Var2 = this.Q5;
            if (z77Var2 != null && z77Var2.O3()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - gl.M(10.0f);
            } else {
                int i2 = this.N6;
                if (!this.C6 && !this.K) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + gl.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hp0 hp0Var = (hp0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (hp0Var.c * f2)) + M + ((int) (hp0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.T != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.T.j() + getParentWidth()) + gl.M(18.0f))) / 2);
        }
        if (this.f0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public x77 getCaptionLayout() {
        return this.m3;
    }

    public float getCaptionX() {
        fd2 fd2Var = this.vb;
        if (fd2Var.x0) {
            if (fd2Var.D0) {
                this.s3 += fd2Var.h0;
            } else if (fd2Var.t0) {
                float f = this.s3;
                float f2 = fd2Var.L1;
                this.s3 = nf4.A(1.0f, f2, fd2Var.r0, f * f2);
            } else if (!z77.Q4(this.Q5.k) || !TextUtils.isEmpty(this.Q5.z)) {
                this.s3 += fd2Var.h0;
            }
        }
        return this.s3;
    }

    public float getCaptionY() {
        float f = this.t3;
        fd2 fd2Var = this.vb;
        if (fd2Var.x0) {
            if (fd2Var.D0) {
                return f - getTranslationY();
            }
            if (fd2Var.t0) {
                float f2 = fd2Var.L1;
                return nf4.A(1.0f, f2, fd2Var.s0, f * f2);
            }
        }
        return f;
    }

    @Override
    public float getCheckBoxTranslation() {
        return this.r1;
    }

    public int getChecksX() {
        float f;
        int i = this.d7;
        if (wja.U0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - gl.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean O5 = this.Q5.O5();
        float f = this.L9;
        if (O5) {
            intrinsicHeight = b2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = etb.F3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (gl.P1()) {
            parentWidth = gl.Q0();
        } else {
            parentWidth = getParentWidth();
        }
        return (parentWidth - gl.M(32.0f)) - getCompactSideMenuWidth();
    }

    public int getCompactLeft() {
        return gl.M(16.0f);
    }

    public int getCompactRight() {
        return (getMeasuredWidth() - gl.M(16.0f)) - getCompactSideMenuWidth();
    }

    public int getCurrentBackgroundLeft() {
        y67 y67Var = this.L6;
        if (y67Var == null) {
            return 0;
        }
        int i = y67Var.getBounds().left;
        if (!this.Q5.O3() && this.vb.A0 != 1.0f) {
            boolean z = this.Lb;
            if ((z || !this.C6) && !this.K) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * gl.M(6.0f)));
                }
                return i - gl.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        y67 y67Var = this.L6;
        if (y67Var == null) {
            return getWidth();
        }
        int i = y67Var.getBounds().right;
        if (this.Q5.O3() && this.vb.A0 != 1.0f && (((z = this.Lb) || !this.C6) && !this.K)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * gl.M(6.0f)) + i);
            }
            return gl.M(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.xa;
    }

    public u77 getCurrentMessagesGroup() {
        return this.L;
    }

    public r77 getCurrentPosition() {
        return this.M;
    }

    public TLRPC.User getCurrentUser() {
        return this.wa;
    }

    public sc2 getDelegate() {
        return this.fb;
    }

    @Override
    public float getDeltaBottom() {
        return this.vb.j0;
    }

    public float getDeltaLeft() {
        return this.vb.h0;
    }

    public float getDeltaRight() {
        return this.vb.i0;
    }

    public float getDeltaTop() {
        return this.vb.k0;
    }

    public float getDescriptionLayoutX() {
        int M;
        int extraTextX;
        float f;
        float M2;
        int i;
        int M3;
        int i2;
        boolean z = this.T1;
        float f2 = 0.0f;
        fd2 fd2Var = this.vb;
        if (z) {
            Typeface typeface = gl.a;
            M2 = this.p0 - gl.M(10.0f);
        } else {
            if (this.U1) {
                Typeface typeface2 = gl.a;
                i = this.p0;
                M3 = gl.M(1.0f);
            } else if (this.Q5.q4()) {
                Typeface typeface3 = gl.a;
                i = this.p0;
                M3 = gl.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.Q5.O3()) {
                    f = getExtraTextX() + gl.M(12.0f) + this.N6;
                    if (this.Q5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.X7, this.Z7) + f) + gl.M(14.0f)) - gl.q.x);
                    }
                } else {
                    boolean z2 = this.C6;
                    int i3 = this.N6;
                    if (z2) {
                        M = gl.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.K) {
                            f3 = 18.0f;
                        }
                        M = gl.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + fd2Var.h0) - gl.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (fd2Var != null) {
            f2 = fd2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.Q5.O3() && !this.C6 && !this.K) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - gl.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + gl.M(10.0f);
        if (Math.abs(this.c2) > 1) {
            i4 = ((M4 - gl.M(20.0f)) - this.b2) - this.c2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.Y1;
        fd2 fd2Var = this.vb;
        if (!fd2Var.s2) {
            f = (-fd2Var.k0) + fd2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.p2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        z77 z77Var;
        r77 r77Var = this.M;
        if ((r77Var == null || r77Var.h) && (z77Var = this.Q5) != null) {
            return z77Var.M0();
        }
        return null;
    }

    public x77 getExplanationLayout() {
        return this.q3;
    }

    public float getExplanationX() {
        return this.u5;
    }

    public float getExplanationY() {
        return this.v5;
    }

    public int getExtraInsetHeight() {
        int i;
        int i2 = this.w3;
        boolean h2 = h2();
        p99 p99Var = this.O;
        if (h2) {
            if (p99Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += gl.M(i + 2) + this.s0.r;
        }
        if (this.x7) {
            i2 += getCommentButtonHeight();
        }
        if (!p99Var.p) {
            this.Q5.getClass();
            return i2 + p99Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = wja.U0;
        if (i >= 15) {
            return gl.M(2.0f);
        }
        if (i >= 11) {
            return gl.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!v2()) {
            if (!this.Q5.O3() && ((!this.C6 || this.m3 != null) && (i = wja.U0) > 11)) {
                return gl.M((i - 11) / 1.5f);
            }
            if (!this.Q5.O3() && this.Mb && this.G6 && this.Q5.D == 5) {
                return (int) ((gl.c3(this.X6, w2()) - gl.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        ad2 ad2Var = this.s0;
        if (ad2Var != null) {
            return ad2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        z77 z77Var = this.Q5;
        if (z77Var != null) {
            int i = z77Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.e4;
                if (photoSize != null) {
                    return ud4.s(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.M1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return ud4.s(null, this.N1);
                }
                TLRPC.PhotoSize photoSize2 = this.e4;
                if (photoSize2 != null) {
                    return ud4.s(null, photoSize2);
                }
            } else if (!z77Var.E0) {
                if (z77Var.y0 && !TextUtils.isEmpty(z77Var.k.attachPath)) {
                    return this.Q5.k.attachPath;
                }
                if (!this.Q5.m4() || (b = this.M1) == 3 || b == 5) {
                    return this.Q5.S0();
                }
            }
        }
        return null;
    }

    public int getForwardNameCenterX() {
        TLRPC.User user = this.wa;
        if (user != null && user.id == 0) {
            return (int) this.A7.r();
        }
        return (int) (this.G9 + this.J1);
    }

    public float getHighlightAlpha() {
        return R1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.getIconForCurrentState():int");
    }

    public float getLastTouchX() {
        return this.h1;
    }

    public float getLastTouchY() {
        return this.i1;
    }

    public int getLayoutHeight() {
        return this.e7;
    }

    public int getMaxNameWidth() {
        int min;
        int M;
        int i;
        int M2;
        z77 z77Var;
        z77 z77Var2;
        int i2;
        int i3;
        float f;
        int M3;
        int parentWidth;
        r77 r77Var;
        if (v2() && this.L == null) {
            return getCompactContentWidth();
        }
        byte b = this.M1;
        if (b != 6 && b != 8 && (i2 = (z77Var2 = this.Q5).D) != 5) {
            u77 u77Var = this.L;
            int i4 = 0;
            if (u77Var != null && !u77Var.i) {
                if (gl.P1()) {
                    parentWidth = gl.Q0();
                } else {
                    parentWidth = getParentWidth();
                }
                i3 = 0;
                for (int i5 = 0; i5 < this.L.e.size(); i5++) {
                    if (((r77) this.L.e.get(i5)).c != 0) {
                        break;
                    }
                    i3 = (int) (Math.ceil(((r77Var.e + r77Var.j) / 1000.0f) * parentWidth) + i3);
                }
                if (this.X6) {
                    i4 = 71;
                } else if (b3()) {
                    i4 = 48;
                }
                M3 = gl.M(i4 + 31);
            } else if (i2 == 19) {
                int i6 = z77Var2.v2;
                int M4 = gl.q.x - gl.M(52.0f);
                if (this.G6) {
                    i4 = gl.M(48.0f);
                }
                return Math.max(i6, (int) ((M4 - i4) * 0.5f));
            } else {
                i3 = this.b7;
                if (z77Var2.n2 && z77Var2.O3() && V(this.Q5)) {
                    i3 -= gl.M(25.0f);
                }
                if (this.C6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                M3 = gl.M(f);
            }
            return i3 - M3;
        }
        float f2 = 0.0f;
        if (gl.P1()) {
            min = gl.Q0();
            if (this.X6) {
                f2 = 71.0f;
            } else if (b3()) {
                f2 = 42.0f;
            }
            M = gl.M(f2);
        } else {
            min = Math.min(getParentWidth(), gl.q.y);
            if (this.X6) {
                f2 = 71.0f;
            } else if (b3()) {
                f2 = 42.0f;
            }
            M = gl.M(f2);
        }
        int i7 = min - M;
        z77 z77Var3 = this.Q5;
        if (z77Var3 != null && z77Var3.n2 && z77Var3.O3() && V(this.Q5)) {
            i7 -= gl.M(25.0f);
        }
        if (this.Mb && ((z77Var = this.Q5) == null || !z77Var.S4())) {
            i = i7 - (this.b7 - (gl.c3(this.X6, w2()) - gl.u));
            M2 = gl.M(57.0f);
        } else if (this.X6 && (this.Q5.D == 5 || this.M1 == 6)) {
            return this.b7 - gl.M(57.0f);
        } else {
            i = i7 - this.b7;
            M2 = gl.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        fd2 fd2Var = this.vb;
        if (fd2Var.a2) {
            return gl.V1(fd2Var.L1, fd2Var.Z1, this.X1);
        }
        return this.X1;
    }

    @Override
    public z77 getMessageObject() {
        z77 z77Var = this.R5;
        if (z77Var != null) {
            return z77Var;
        }
        return this.Q5;
    }

    public int getMiniIconForCurrentState() {
        int i = this.X3;
        if (i < 0) {
            return 4;
        }
        if (i == 0) {
            return 2;
        }
        return 3;
    }

    public int getNameStatusX() {
        int i;
        float f = this.t9 + this.s9;
        int i2 = this.R6;
        if (i2 > 0) {
            i = i2 - gl.M(32.0f);
        } else {
            i = this.i9;
        }
        return (int) (f + i + gl.M(2.0f) + (gl.M(20.0f) / 2));
    }

    public int getNameStatusY() {
        int height;
        float f = this.u9;
        StaticLayout staticLayout = this.h9;
        if (staticLayout == null) {
            height = 0;
        } else {
            height = staticLayout.getHeight();
        }
        return (int) (f + (height / 2));
    }

    public int getNoSoundIconCenterX() {
        return this.I1;
    }

    @Override
    public int getObserverTag() {
        return this.Z5;
    }

    public float getPaddingTopAnimated() {
        return getTopicSeparatorTopPadding() + this.W + this.i0;
    }

    public int getParentWidth() {
        int i;
        z77 z77Var = this.Q5;
        if (z77Var == null) {
            z77Var = this.R5;
        }
        if (z77Var != null && z77Var.t1 && (i = this.L0) > 0) {
            return i;
        }
        return gl.q.x;
    }

    public float getPhotoBottom() {
        if (g4()) {
            float f = this.pc;
            if (f > 0.0f) {
                return f;
            }
            return this.e7 - gl.M(5.0f);
        }
        gg5 gg5Var = this.X5;
        if (gg5Var != null) {
            return gg5Var.e + gg5Var.h;
        }
        return this.U0.x();
    }

    public ImageReceiver getPhotoImage() {
        return this.U0;
    }

    public ArrayList<xc2> getPollButtons() {
        return this.Q4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().O3()) {
            return (gl.M(3.0f) + this.d7) - this.b7;
        }
        if (this.Y6) {
            return gl.M(82.0f);
        }
        if (b3()) {
            return gl.M(59.0f);
        }
        return gl.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.b7) - gl.M(15.0f);
    }

    public z77 getPrimaryMessageObject() {
        z77 z77Var;
        z77 z77Var2 = this.Q5;
        if (z77Var2 != null && this.L != null && z77Var2.z2()) {
            z77Var = this.L.c();
        } else {
            z77Var = null;
        }
        if (z77Var != null) {
            return z77Var;
        }
        return this.Q5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.Q0;
    }

    public p99 getReactionsLayout() {
        return this.O;
    }

    public int getRepliesCount() {
        u77 u77Var = this.L;
        if (u77Var != null && !u77Var.d.isEmpty()) {
            return ((z77) this.L.d.get(0)).M1();
        }
        return this.Q5.M1();
    }

    public atb getResourcesProvider() {
        return this.dc;
    }

    public RectF getScrimBlockBounds() {
        return this.zd;
    }

    public s3a getSeekBarWaveform() {
        return this.E4;
    }

    public float getSideButtonStartX() {
        return this.d9;
    }

    public float getSideButtonStartY() {
        return this.e9;
    }

    @Override
    public float getSlidingOffsetX() {
        return this.wd;
    }

    public long getStarsPrice() {
        TLRPC.Message message;
        long j;
        TLRPC.Message message2;
        u77 u77Var = this.L;
        if (u77Var != null) {
            ArrayList arrayList = u77Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                z77 z77Var = (z77) obj;
                if (z77Var != null && (message2 = z77Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        z77 z77Var2 = this.Q5;
        if (z77Var2 == null || (message = z77Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        fd2 fd2Var = this.vb;
        if (fd2Var.z1) {
            return gl.V1(fd2Var.L1, fd2Var.y1, this.W);
        }
        return this.W;
    }

    public TLRPC.Document getStreamingMedia() {
        byte b = this.M1;
        if (b != 4 && b != 7 && b != 2) {
            return null;
        }
        return this.N1;
    }

    public int getTextX() {
        return this.o0;
    }

    public int getTextY() {
        return this.u0;
    }

    public float getTimeAlpha() {
        return this.k4;
    }

    public float getTimeX() {
        int i;
        fd2 fd2Var = this.vb;
        if (fd2Var.i1) {
            i = gl.V1(fd2Var.L1, fd2Var.h1, this.P9);
        } else {
            i = this.P9;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (I3()) {
            if (this.x7) {
                i2 = v2() ? getCommentButtonHeight() : gl.M(41.3f);
            }
        } else if (this.Q5.q4()) {
            i = -gl.M(48.0f);
            if (this.c7) {
                i -= gl.M(4.0f);
            }
            return d2(i);
        } else if (this.x7) {
            i2 = v2() ? getCommentButtonHeight() : gl.M(43.0f);
        }
        i = -i2;
        return d2(i);
    }

    public int getTopMediaOffset() {
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.D == 14) {
            return this.X1 + this.hb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        fd2 fd2Var = this.vb;
        if (fd2Var.v1) {
            return gl.V1(fd2Var.L1, fd2Var.u1, this.g0);
        }
        return this.g0;
    }

    public fd2 getTransitionParams() {
        return this.vb;
    }

    public float getVideoTranscriptionProgress() {
        z77 z77Var;
        fd2 fd2Var = this.vb;
        if (fd2Var != null && (z77Var = this.Q5) != null && z77Var.g4()) {
            boolean z = fd2Var.m1;
            boolean z2 = this.I6;
            if (z) {
                float f = fd2Var.L1;
                if (z2) {
                    return f;
                }
                return 1.0f - f;
            } else if (!z2) {
                return 0.0f;
            }
        }
        return 1.0f;
    }

    public float getViewTop() {
        return this.ob;
    }

    public int getWidthForButtons() {
        fd2 fd2Var = this.vb;
        if (fd2Var.O1) {
            return gl.V1(fd2Var.L1, fd2Var.P1, this.K5);
        }
        return this.K5;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.Q5.H0 = j;
        y0(j, j2);
        if (this.z1) {
            this.R0.o(true, min);
        } else {
            this.Q0.o(true, min);
        }
        byte b = this.M1;
        if (b != 3 && b != 5) {
            if (this.W3 != 0) {
                if (this.X3 != 1) {
                    R3(false, false, false);
                }
            } else if (this.O3 != 1) {
                R3(false, false, false);
            }
        } else if (this.W3 != 0) {
            if (this.X3 != 1) {
                R3(false, false, false);
            }
        } else if (this.O3 != 4) {
            R3(false, false, false);
        }
    }

    public final boolean h0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.h0(android.view.MotionEvent):boolean");
    }

    public final void h1(android.graphics.Canvas r63, float r64) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.h1(android.graphics.Canvas, float):void");
    }

    public final boolean h2() {
        ad2 ad2Var = this.s0;
        if (ad2Var != null && ad2Var.b) {
            return true;
        }
        return false;
    }

    public final void h3() {
        zc2 zc2Var = this.w2;
        if (zc2Var != null) {
            zc2Var.h = false;
        }
        h51 h51Var = this.Ta;
        if (h51Var != null) {
            h51Var.c(false);
        }
        Drawable drawable = this.J2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        zc2 zc2Var2 = this.w2;
        if (zc2Var2 != null && zc2Var2.g != null) {
            for (int i = 0; i < this.w2.g.size(); i++) {
                uc2 uc2Var = (uc2) this.w2.g.get(i);
                h51 h51Var2 = uc2Var.f;
                if (h51Var2 != null) {
                    h51Var2.c(false);
                }
                rf0 rf0Var = uc2Var.g;
                if (rf0Var != null) {
                    rf0Var.setState(StateSet.NOTHING);
                }
            }
        }
    }

    @Override
    public final void i(float f) {
        z77 z77Var = this.Q5;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        z77Var.i0 = (int) (z77Var.L0() * f);
        W3();
    }

    public final boolean i0(MotionEvent motionEvent) {
        hrb p2;
        boolean z;
        boolean z2;
        int M;
        int i;
        ad2 ad2Var;
        int M2;
        int extraTextX;
        int i2;
        u77 u77Var;
        sc2 sc2Var = this.fb;
        if (sc2Var != null && (p2 = sc2Var.p2()) != null && (p2.a() || p2.d())) {
            ArrayList arrayList = this.Q5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            bq9 bq9Var = this.Q5.y2;
            if (bq9Var != null && !bq9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || f2() || z2) && ((this.k1 || this.L != null) && (this.L == null || this.fb.K()))) {
                if (this.Q5.z2() && (u77Var = this.L) != null && !u77Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof yc2) {
                                yc2 yc2Var = (yc2) childAt;
                                u77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
                                r77 currentPosition = yc2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.L.a && (currentPosition.l & E()) != 0 && (currentPosition.l & 1) != 0) {
                                    p2.c = (int) yc2Var.s3;
                                    p2.d = (int) yc2Var.t3;
                                    p2.a0(yc2Var);
                                    if (yc2Var == this) {
                                        return p2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - yc2Var.getLeft(), getTop() - yc2Var.getTop());
                                    boolean L = p2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - yc2Var.getLeft()), -(getTop() - yc2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    z77 z77Var = this.Q5;
                    if (z77Var != null && !z77Var.t1 && (ad2Var = this.s0) != null && ad2Var.g != null && P1(motionEvent) >= this.r0) {
                        p2.r0 = false;
                        p2.t0 = true;
                        p2.v0 = false;
                        u77 u77Var2 = this.L;
                        if (u77Var2 != null && !u77Var2.i) {
                            i2 = (int) this.s3;
                        } else {
                            float f = 12.0f;
                            if (this.Q5.O3()) {
                                int extraTextX2 = getExtraTextX() + gl.M(12.0f) + this.N6;
                                if (this.Q5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (gl.M(14.0f) + (Math.max(this.X7, this.Z7) + extraTextX2)) - gl.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.C6;
                                int i4 = this.N6;
                                if (z3) {
                                    M2 = gl.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.K) {
                                        f = 18.0f;
                                    }
                                    M2 = gl.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.vb.h0)) - gl.M(1.33f);
                        int i5 = this.r0;
                        p2.c = (gl.M(10.0f) + M3) - this.s0.o;
                        p2.d = gl.M(22.0f) + i5;
                    } else {
                        if (z2 && R2()) {
                            if (P1(motionEvent) < this.Q5.y2.t() + this.u0) {
                                p2.r0 = false;
                                p2.t0 = false;
                                p2.v0 = true;
                                int i6 = this.o0;
                                int i7 = this.u0;
                                p2.c = i6;
                                p2.d = i7;
                            }
                        }
                        if (f2()) {
                            p2.r0 = false;
                            p2.t0 = false;
                            p2.v0 = false;
                            p2.c = (int) this.s3;
                            p2.d = (int) this.t3;
                        } else {
                            z77 z77Var2 = this.Q5;
                            if (z77Var2 != null && !z77Var2.t1 && this.p2 != null && (!this.v1 ? P1(motionEvent) > this.Y1 : P1(motionEvent) < this.u0)) {
                                p2.r0 = true;
                                p2.t0 = false;
                                p2.v0 = false;
                                if (this.T1) {
                                    i = this.p0 - gl.M(10.0f);
                                } else {
                                    boolean z4 = this.U1;
                                    int i8 = this.p0;
                                    if (z4) {
                                        M = gl.M(1.0f);
                                    } else {
                                        M = gl.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = gl.M(10.0f) + i + this.a2;
                                int i9 = this.Y1;
                                p2.c = M4;
                                p2.d = i9;
                            } else if (z2) {
                                p2.r0 = false;
                                p2.t0 = false;
                                p2.v0 = true;
                                int i10 = this.o0;
                                int i11 = this.u0;
                                p2.c = i10;
                                p2.d = i11;
                            } else {
                                p2.r0 = false;
                                p2.t0 = false;
                                p2.v0 = false;
                                int i12 = this.o0;
                                int i13 = this.u0;
                                p2.c = i12;
                                p2.d = i13;
                            }
                        }
                    }
                    p2.a0(this);
                    return p2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public final void i1(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.i1(android.graphics.Canvas):void");
    }

    public final boolean i2() {
        atb atbVar = this.dc;
        if (atbVar != null) {
            return atbVar.h();
        }
        return etb.b1();
    }

    public final void i3(int i) {
        q96 q96Var;
        q96 q96Var2 = this.u4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < q96Var2.a; i2++) {
                if (((Pair) ((ArrayList) q96Var2.e).get(i2)).second == valueOf) {
                    q96Var2.k(i2);
                }
            }
        } else {
            q96Var2.e(true);
        }
        ad2 ad2Var = this.s0;
        if (ad2Var != null && (q96Var = ad2Var.i) != null) {
            q96Var.e(true);
        }
        this.q4 = null;
        ad2 ad2Var2 = this.s0;
        if (ad2Var2 != null) {
            ad2Var2.j = null;
        }
        if (this.r4 != null) {
            if (this.v4 == i || i == -1) {
                this.r4 = null;
                this.v4 = -1;
                this.rc = false;
                this.sc = false;
                invalidate();
            }
        }
    }

    @Override
    public void invalidate() {
        sc2 sc2Var;
        if (this.Q5 != null) {
            Runnable runnable = this.e;
            if (runnable != null) {
                runnable.run();
            }
            Runnable runnable2 = this.Qc;
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            Runnable runnable3 = this.Rc;
            if (runnable3 != null) {
                runnable3.run();
            }
            super.invalidate();
            if ((this.b6 || (this.L != null && s2())) && getParent() != null) {
                View view = (View) getParent();
                if (view.getParent() != null) {
                    view.invalidate();
                    ((View) view.getParent()).invalidate();
                }
            }
            if (this.jc && (sc2Var = this.fb) != null) {
                sc2Var.d();
            }
        }
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        if (this.L != null) {
            t2();
        }
    }

    @Override
    public final boolean j() {
        u77 u77Var = this.L;
        if (u77Var != null && u77Var.i) {
            r77 r77Var = this.M;
            if (r77Var != null && (r77Var.l & 4) != 0) {
                return this.F;
            }
            return true;
        }
        return this.F;
    }

    public final boolean j0(MotionEvent motionEvent) {
        if (this.Q5.q4() && this.Q5.b1) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.k2 - gl.M(6.0f) && f <= this.k2 + this.i2 + gl.M(6.0f)) {
                    float f2 = P1;
                    if (f2 >= this.l2 - gl.M(2.0f) && f2 <= this.l2 + this.j2 + gl.M(2.0f)) {
                        h51 h51Var = this.n2;
                        if (h51Var != null) {
                            h51Var.c(true);
                        }
                        this.m2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.m2) {
                sc2 sc2Var = this.fb;
                if (sc2Var != null) {
                    sc2Var.C1();
                }
                h51 h51Var2 = this.n2;
                if (h51Var2 != null) {
                    h51Var2.c(false);
                }
                playSoundEffect(0);
                this.m2 = false;
            }
        }
        return false;
    }

    public void j1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.j1(android.graphics.Canvas):void");
    }

    public final boolean j2() {
        z77 z77Var = this.Q5;
        if ((z77Var != null && z77Var.s2()) || this.M5) {
            return true;
        }
        return false;
    }

    public final void j3() {
        if (this.o3 != null) {
            this.o3 = null;
        }
        ArrayList arrayList = this.x4;
        if (arrayList.isEmpty()) {
            return;
        }
        this.w4.addAll(arrayList);
        arrayList.clear();
    }

    public final boolean k0(MotionEvent motionEvent) {
        hc2 hc2Var;
        rf0 rf0Var;
        if (this.I4 && ((!this.Mb || getVideoTranscriptionProgress() > 0.0f || this.T2) && (hc2Var = this.J4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float P1 = P1(motionEvent);
            if (action != 1 && action != 3) {
                if (hc2Var.v.contains((int) x, (int) P1)) {
                    if (action == 0) {
                        hc2Var.A = true;
                    }
                    if (hc2Var.A && (rf0Var = hc2Var.q) != null) {
                        rf0Var.setHotspot(x, P1);
                        hc2Var.q.setState(z7c.O);
                        hc2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (hc2Var.A && action == 1) {
                hc2Var.t();
                return true;
            } else {
                hc2Var.A = false;
            }
        }
        return false;
    }

    public final void k1(Canvas canvas, RectF rectF) {
        float f;
        this.B4.rewind();
        this.B4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.B4);
        ml mlVar = this.U0;
        float alpha = mlVar.getAlpha();
        if (this.Q5.f4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        mlVar.setAlpha(f * alpha);
        mlVar.h(canvas, null);
        mlVar.setAlpha(alpha);
        canvas.restore();
        Paint c2 = c2("paintChatTimeBackground");
        int alpha2 = c2.getAlpha();
        c2.setAlpha((int) (alpha2 * this.l4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, c2);
        c2.setAlpha(alpha2);
    }

    public final boolean k2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.k2():boolean");
    }

    public final void k3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        jc2 jc2Var = this.lc;
        se9 se9Var = this.x;
        se9Var.a(jc2Var);
        jc2 jc2Var2 = this.mc;
        se9Var.a(jc2Var2);
        z77 z77Var = this.Q5;
        if (z77Var != null) {
            boolean isEmpty = TextUtils.isEmpty(z77Var.z);
            z77 z77Var2 = this.Q5;
            if (!isEmpty) {
                charSequence = z77Var2.z;
            } else {
                charSequence = z77Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = mq4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    mq4[] mq4VarArr = (mq4[]) spanned.getSpans(0, spanned.length(), mq4.class);
                    for (mq4 mq4Var : mq4VarArr) {
                        if (mq4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(mq4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(mq4Var.b.date));
                        }
                    }
                }
                if (arrayList != null && !arrayList.isEmpty()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int size = arrayList.size();
                    long j5 = Long.MAX_VALUE;
                    long j6 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        long intValue = ((Integer) obj).intValue() * 1000;
                        long abs = Math.abs(intValue - currentTimeMillis);
                        if (abs < j5) {
                            j6 = intValue;
                            j5 = abs;
                        }
                    }
                    long j7 = currentTimeMillis - j6;
                    if (j5 < 63000) {
                        if (j7 > 0) {
                            j = 1000 - (j7 % 1000);
                        } else {
                            j = (-j7) % 1000;
                        }
                    } else if (j5 < 3780000) {
                        j2 = 60000;
                        if (j7 > 0) {
                            j4 = j7 % 60000;
                            j = j2 - j4;
                        } else {
                            j3 = (-j7) % 60000;
                            j = j3;
                        }
                    } else if (j5 < 90720000) {
                        j2 = 3600000;
                        if (j7 > 0) {
                            j4 = j7 % 3600000;
                            j = j2 - j4;
                        } else {
                            j3 = (-j7) % 3600000;
                            j = j3;
                        }
                    } else {
                        j = -1;
                    }
                    if (j > 0) {
                        long j8 = j + 100;
                        se9Var.a(jc2Var2);
                        n68 n68Var = new n68(se9Var, jc2Var2, (byte) 23);
                        se9Var.a.put(jc2Var2, n68Var);
                        if (j8 > 0) {
                            gl.e3(n68Var, j8);
                        } else {
                            gl.d3(n68Var);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void l(long j, long j2) {
        float min;
        int i;
        TLRPC.Message message;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.Q5.H0 = j;
        RadialProgress2 radialProgress2 = this.Q0;
        radialProgress2.o(true, min);
        if (j == j2 && ((this.M != null || ((message = this.Q5.k) != null && message.paid_message_stars > 0)) && oca.B(this.a6).I(this.Q5.e1()) && ((i = this.O3) == 1 || (i == 4 && this.M1 == 5)))) {
            this.S0 = true;
            getIconForCurrentState();
            radialProgress2.setIcon(6, false, true);
        }
        long j3 = this.A1;
        if (j3 > 0 && Math.abs(j3 - j2) > 1048576) {
            this.A1 = j2;
        }
        y0(j, j2);
    }

    public final boolean l0() {
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.D == 17) {
            TLRPC.MessageMedia n1 = z77.n1(z77Var.k);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) n1).results.has_unread_votes;
            }
        }
        return false;
    }

    public boolean l1(Canvas canvas) {
        km m;
        int i;
        boolean z;
        z77 z77Var = this.Q5;
        ml mlVar = this.U0;
        if (z77Var != null && z77Var.D3() && (m = mlVar.m()) != null && (i = m.d[4]) > 0) {
            float l = 1.0f - Utilities.l(((i - 90) - m.o()) / 500.0f);
            if (l > 0.0f) {
                if (l < 1.0f) {
                    z = mlVar.h(canvas, null);
                } else {
                    z = true;
                }
                mlVar.U0 = true;
                float alpha = mlVar.getAlpha();
                mlVar.setAlpha(l * alpha);
                mlVar.h(canvas, null);
                mlVar.setAlpha(alpha);
                mlVar.U0 = false;
                return z;
            }
        }
        return mlVar.h(canvas, null);
    }

    public final boolean l2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.l2():boolean");
    }

    public final void l3(int i, int i2, String str) {
        if (((AccessibilityManager) getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
            obtain.setPackageName(getContext().getPackageName());
            obtain.setSource(this, i);
            if (str != null) {
                obtain.getText().add(str);
            }
            if (getParent() != null) {
                getParent().requestSendAccessibilityEvent(this, obtain);
            }
        }
    }

    @Override
    public final boolean m() {
        return this.Ma;
    }

    public final boolean m0(float f, int i) {
        p99 p99Var = this.O;
        if (!p99Var.H) {
            return false;
        }
        float y = getY() + p99Var.c;
        if (y <= f || (y + p99Var.m) - gl.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void m1(Canvas canvas) {
        if (this.B8 && this.A8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                n1(canvas);
            } catch (Throwable th) {
                zd4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.B8 = false;
                long j = this.Q5.F0().id;
                lj8.b.remove(Long.valueOf(j));
                lj8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.fb != null) {
                    gl.d3(new jc2(this, (byte) 7));
                }
            }
        }
    }

    public final boolean m2() {
        z77 z77Var = this.Q5;
        if (z77Var != null && z77Var.N5()) {
            r77 r77Var = this.M;
            if (r77Var != null) {
                int i = r77Var.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return false;
                }
            }
            this.O.getClass();
            return true;
        }
        return false;
    }

    public final void m3(boolean z, boolean z2) {
        u77 u77Var;
        u77 u77Var2;
        z77 z77Var;
        if (!z2 || (z77Var = this.Q5) == null || !z77Var.a0) {
            if (z) {
                this.o3 = null;
                CheckBoxBase checkBoxBase = this.m1;
                atb atbVar = this.dc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, atbVar, this);
                    this.m1 = checkBoxBase2;
                    if (this.O0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.F != atbVar) {
                    checkBoxBase.F = atbVar;
                    checkBoxBase.b();
                }
            }
            if (z && (((u77Var = this.L) != null && u77Var.d.size() > 1) || ((u77Var2 = this.S5) != null && u77Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase3 = this.l1;
                atb atbVar2 = this.dc;
                if (checkBoxBase3 == null) {
                    CheckBoxBase checkBoxBase4 = new CheckBoxBase(21, atbVar2, this);
                    this.l1 = checkBoxBase4;
                    if (!checkBoxBase4.y) {
                        checkBoxBase4.y = true;
                        checkBoxBase4.b();
                    }
                    if (this.O0) {
                        this.l1.l = true;
                    }
                } else if (checkBoxBase3.F != atbVar2) {
                    checkBoxBase3.F = atbVar2;
                    checkBoxBase3.b();
                }
            }
            float f = 0.0f;
            if (this.n1 == z) {
                if (z2 != this.o1 && !z2) {
                    if (z) {
                        f = 1.0f;
                    }
                    this.p1 = f;
                    invalidate();
                    return;
                }
                return;
            }
            this.o1 = z2;
            this.n1 = z;
            if (z2) {
                this.q1 = SystemClock.elapsedRealtime();
            } else {
                if (z) {
                    f = 1.0f;
                }
                this.p1 = f;
            }
            invalidate();
        }
    }

    @Override
    public final boolean n() {
        u77 u77Var = this.L;
        if (u77Var != null && u77Var.i) {
            r77 r77Var = this.M;
            if (r77Var != null && (r77Var.l & 8) != 0) {
                return this.G;
            }
            return true;
        }
        return this.G;
    }

    public final boolean n0() {
        kf4 kf4Var;
        ud4 H = ud4.H(this.a6);
        String filename = getFilename();
        if (filename == null || (kf4Var = (kf4) H.h.get(filename)) == null || !kf4Var.T) {
            return false;
        }
        kf4Var.T = false;
        return true;
    }

    public final void n1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.n1(android.graphics.Canvas):void");
    }

    public final boolean n2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final void n3(boolean z, boolean z2) {
        this.D6 = z;
        this.w6 = z2;
        X3();
        if (this.C4) {
            this.E4.o = A2();
        } else {
            this.D4.p = A2();
        }
        invalidate();
    }

    public final void o0(Bitmap bitmap, boolean z) {
        boolean K4 = z77.K4(this.Q5.k);
        ml mlVar = this.U0;
        if (K4) {
            if (MediaController.z().H(this.Q5)) {
                mlVar.u0 = false;
                mlVar.x0();
                return;
            }
            mlVar.u0 = true;
            mlVar.w0(false);
            return;
        }
        if (z) {
            z77 z77Var = MediaController.z().v0;
            if (z77Var != null && z77Var.g4()) {
                z = false;
            } else {
                z = true;
            }
        }
        mlVar.u0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            mlVar.Z = null;
            mlVar.b0 = null;
            mlVar.c0 = null;
            mlVar.d0 = null;
            mlVar.a1.setShader(null);
            mlVar.u0(bitmapDrawable);
            mlVar.n1 = true;
            mlVar.i1 = 0.0f;
            mlVar.y0(mlVar.n0);
        }
        if (z) {
            mlVar.w0(false);
        } else {
            mlVar.x0();
        }
    }

    public final void o1(Canvas canvas, int i) {
        int i2;
        x77 x77Var;
        z77 z77Var;
        sc2 sc2Var = this.fb;
        int i3 = 0;
        if (sc2Var != null) {
            if (!sc2Var.n1(this, 1)) {
                this.A4 = null;
                ArrayList arrayList = this.z4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.z4.size(); i4++) {
                        vc2 vc2Var = (vc2) this.z4.get(i4);
                        if (!vc2Var.a.d()) {
                            vc2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle a0 = this.fb.a0(this);
                if (a0 != this.A4) {
                    this.A4 = a0;
                    ae6 ae6Var = this.y4;
                    if (ae6Var != null) {
                        ae6Var.a();
                        this.y4 = null;
                    }
                    ae6 ae6Var2 = new ae6();
                    this.y4 = ae6Var2;
                    ae6Var2.D = true;
                    j96 j96Var = new j96(true);
                    this.y4.l(j96Var);
                    this.y4.j(5.0f);
                    ?? obj = new Object();
                    obj.a = this.y4;
                    obj.b = -3;
                    ArrayList arrayList2 = this.z4;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        this.z4 = arrayList2;
                    }
                    arrayList2.add(obj);
                    if (this.A4 != null && !H1(obj, j96Var, this.p2, -2) && (((x77Var = this.m3) == null || !I1(obj, j96Var, x77Var.e)) && (z77Var = this.Q5) != null)) {
                        I1(obj, j96Var, z77Var.B2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.z4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            z77 z77Var2 = this.Q5;
            if (z77Var2 != null && z77Var2.O3()) {
                i2 = etb.Dc;
            } else {
                i2 = etb.Ce;
            }
            int v0 = etb.v0(i2, this.dc);
            while (i3 < this.z4.size()) {
                vc2 vc2Var2 = (vc2) this.z4.get(i3);
                if (vc2Var2.b == i) {
                    ae6 ae6Var3 = vc2Var2.a;
                    ae6Var3.g(etb.p1(0.85f, v0), etb.p1(2.0f, v0), etb.p1(3.5f, v0), etb.p1(6.0f, v0));
                    ae6Var3.draw(canvas);
                    invalidate();
                    if (ae6Var3.c()) {
                        this.z4.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
        }
    }

    public final boolean o2() {
        ArrayList arrayList;
        x77 x77Var = this.m3;
        if (x77Var != null && (arrayList = x77Var.e) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((w77) obj).y.isEmpty()) {
                    return true;
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList2 = getMessageObject().B2;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                if (!((w77) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void o3(boolean z, boolean z2, boolean z3) {
        z77 z77Var;
        if (z || !z3 || (z77Var = this.Q5) == null || !z77Var.a0) {
            CheckBoxBase checkBoxBase = this.m1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.l1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            q67 q67Var = this.gb;
            float f = 0.0f;
            if (q67Var.e == z2) {
                if (q67Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    q67Var.d = f;
                    q67Var.f = false;
                    return;
                }
                return;
            }
            q67Var.e = z2;
            q67Var.f = z3;
            if (z3) {
                q67Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                q67Var.d = f;
            }
            q67Var.a();
            yc2 yc2Var = q67Var.m;
            if (yc2Var != null) {
                yc2Var.invalidate();
                if (yc2Var.getParent() != null) {
                    ((ViewGroup) yc2Var.getParent()).invalidate();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        yc2 yc2Var;
        float f;
        float f2;
        cm8 cm8Var;
        cm8 cm8Var2;
        sc0 sc0Var;
        super.onAttachedToWindow();
        sda sdaVar = this.Kc;
        if (sdaVar != null) {
            sdaVar.a();
            this.Kc = null;
        }
        sda sdaVar2 = new sda(or7.f(this.a6), this);
        sdaVar2.b(or7.E0);
        sdaVar2.d(or7.m1);
        sdaVar2.d(or7.l1);
        sdaVar2.d(or7.l4);
        sdaVar2.d(or7.X2);
        this.Kc = sdaVar2;
        z77 z77Var = this.Q5;
        if (z77Var != null) {
            z77Var.k1 = false;
            bq9 bq9Var = z77Var.y2;
            if (bq9Var != null) {
                bq9Var.b(this);
            }
        }
        bq9 bq9Var2 = this.vb.M0;
        if (bq9Var2 != null) {
            bq9Var2.b(this);
        }
        dd2 dd2Var = this.i3;
        if (dd2Var != null && (sc0Var = dd2Var.b) != null) {
            sc0Var.e();
        }
        ed2 ed2Var = this.x2;
        if (ed2Var != null && (cm8Var2 = ed2Var.m) != null) {
            cm8Var2.a();
        }
        ed2 ed2Var2 = this.x2;
        if (ed2Var2 != null && (cm8Var = ed2Var2.n) != null) {
            cm8Var.a();
        }
        ArrayList arrayList = this.Q4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xc2) obj).a();
        }
        z77 z77Var2 = this.R5;
        if (z77Var2 != null) {
            z77Var2.k1 = false;
            yc2Var = this;
            yc2Var.y3(z77Var2, this.S5, this.U5, this.T5, this.V5, this.W5);
            yc2Var.R5 = null;
            yc2Var.S5 = null;
        } else {
            yc2Var = this;
        }
        CheckBoxBase checkBoxBase = yc2Var.m1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = yc2Var.l1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        i3c i3cVar = yc2Var.f0;
        if (i3cVar != null) {
            i3cVar.a();
        }
        CheckBoxBase checkBoxBase3 = yc2Var.P7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (yc2Var.f7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = yc2Var.f7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        yc2Var.O0 = true;
        float f3 = 0.0f;
        yc2Var.xd = 0.0f;
        yc2Var.wd = 0.0f;
        yc2Var.r1 = 0;
        yc2Var.d4();
        ImageReceiver imageReceiver = yc2Var.A7;
        imageReceiver.p0((View) yc2Var.getParent());
        imageReceiver.I();
        tc2 tc2Var = yc2Var.uc;
        if (tc2Var != null) {
            tc2Var.b.I();
        }
        tc2 tc2Var2 = yc2Var.vc;
        if (tc2Var2 != null) {
            tc2Var2.b.I();
        }
        yc2Var.P();
        z77 z77Var3 = yc2Var.Q5;
        if (z77Var3 != null) {
            yc2Var.setAvatar(z77Var3);
        }
        byte b = yc2Var.M1;
        if (b == 4 && yc2Var.H5) {
            boolean H = MediaController.z().H(yc2Var.Q5);
            yc2Var.F1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            yc2Var.H1 = f2;
            yc2Var.G1 = (byte) 0;
        } else {
            yc2Var.F1 = false;
            yc2Var.H1 = 0.0f;
            if ((b == 4 || b == 2) && yc2Var.B1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            yc2Var.E1 = f;
        }
        if (yc2Var.getDelegate() != null && yc2Var.getDelegate().p2() != null) {
            hrb p2 = yc2Var.getDelegate().p2();
            p2.getClass();
            if (yc2Var.getMessageObject() != null && yc2Var.getMessageObject().e1() == p2.w) {
                p2.W = yc2Var;
            }
        }
        if (yc2Var.M1 == 5) {
            boolean H2 = MediaController.z().H(yc2Var.Q5);
            ic2 F1 = yc2Var.F1();
            if (H2) {
                f3 = 1.0f;
            }
            F1.h = f3;
        }
        p99 p99Var = yc2Var.O;
        ArrayList arrayList2 = p99Var.s;
        p99Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((m99) arrayList2.get(i3)).a();
        }
        k44 k44Var = yc2Var.Ab;
        if (k44Var != null) {
            k44Var.a();
        }
        gg5 gg5Var = yc2Var.X5;
        if (gg5Var != null) {
            ArrayList arrayList3 = gg5Var.c;
            if (!gg5Var.C) {
                gg5Var.C = true;
                lua luaVar = gg5Var.l;
                if (luaVar != null) {
                    luaVar.b(gg5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    fg5 fg5Var = (fg5) arrayList3.get(i4);
                    if (!fg5Var.O) {
                        fg5Var.O = true;
                        fg5Var.f.I();
                    }
                }
            }
        }
        yc2Var.U3();
        z77 z77Var4 = yc2Var.Q5;
        if (z77Var4 != null && z77Var4.D == 20 && yc2Var.ka != null) {
            yc2Var.invalidate();
        }
        tl tlVar = yc2Var.Da;
        if (tlVar != null) {
            tlVar.a();
        }
        tl tlVar2 = yc2Var.Ea;
        if (tlVar2 != null) {
            tlVar2.a();
        }
        lua luaVar2 = yc2Var.da;
        if (luaVar2 != null) {
            if (luaVar2.i) {
                lua Y2 = yc2Var.Y2();
                yc2Var.da = Y2;
                Integer num = yc2Var.ea;
                if (num != null) {
                    Y2.k.put(yc2Var, num);
                }
            } else {
                luaVar2.a(yc2Var);
            }
        }
        ak1 ak1Var = yc2Var.w;
        if (ak1Var != null) {
            ArrayList arrayList4 = ak1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((zj1) arrayList4.get(i5)).a();
            }
        }
        t8b t8bVar = yc2Var.f1;
        if (t8bVar != null) {
            for (int i6 = 0; i6 < t8bVar.b; i6++) {
                t8bVar.c[i6].b(yc2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        cd2 cd2Var;
        sc0 sc0Var;
        fz2 fz2Var;
        cm8 cm8Var;
        cm8 cm8Var2;
        super.onDetachedFromWindow();
        sda sdaVar = this.Kc;
        if (sdaVar != null) {
            sdaVar.a();
            this.Kc = null;
        }
        AnimatorSet animatorSet = this.Y5;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Y5 = null;
            setScaleX(1.0f);
            setScaleY(1.0f);
            setRotation(0.0f);
        }
        CheckBoxBase checkBoxBase = this.m1;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        ed2 ed2Var = this.x2;
        if (ed2Var != null && (cm8Var2 = ed2Var.m) != null) {
            cm8Var2.b.K();
            cm8Var2.y.f();
        }
        ed2 ed2Var2 = this.x2;
        if (ed2Var2 != null && (cm8Var = ed2Var2.n) != null) {
            cm8Var.b.K();
            cm8Var.y.f();
        }
        ed2 ed2Var3 = this.x2;
        if (ed2Var3 != null && (fz2Var = ed2Var3.j) != null) {
            fz2Var.b();
            this.x2.j = null;
        }
        bq9 bq9Var = this.Q5.y2;
        if (bq9Var != null) {
            bq9Var.f(this);
        }
        fd2 fd2Var = this.vb;
        bq9 bq9Var2 = fd2Var.M0;
        if (bq9Var2 != null) {
            bq9Var2.f(this);
        }
        ArrayList arrayList = this.Q4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xc2) obj).b();
        }
        dd2 dd2Var = this.i3;
        if (dd2Var != null && (sc0Var = dd2Var.b) != null) {
            sc0Var.f();
        }
        CheckBoxBase checkBoxBase2 = this.l1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = false;
        }
        if (this.f7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = this.f7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = false;
                i2++;
            }
        }
        CheckBoxBase checkBoxBase3 = this.P7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = false;
        }
        this.O0 = false;
        gg5 gg5Var = this.X5;
        if (gg5Var != null) {
            gg5Var.f();
        }
        this.A7.K();
        tc2 tc2Var = this.uc;
        if (tc2Var != null) {
            tc2Var.b.K();
        }
        tc2 tc2Var2 = this.vc;
        if (tc2Var2 != null) {
            tc2Var2.b.K();
        }
        i3c i3cVar = this.f0;
        if (i3cVar != null) {
            i3cVar.b();
        }
        P();
        if (this.G3 && (cd2Var = this.t0) != null && cd2Var.d != null && cd2Var.e != null) {
            hq5 z = hq5.z();
            String str = this.t0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.G3 = false;
        }
        t8b t8bVar = this.f1;
        if (t8bVar != null) {
            t8bVar.a(this);
        }
        sr3.q(this.a6).v(this);
        if (getDelegate() != null && getDelegate().p2() != null) {
            hrb p2 = getDelegate().p2();
            p2.getClass();
            if (getMessageObject() != null && getMessageObject().e1() == p2.w) {
                p2.W = null;
            }
        }
        fd2Var.w0 = false;
        if (MediaController.z().H(this.Q5)) {
            y40 y40Var = etb.d5;
            if (y40Var == null) {
                y40Var = new y40();
                etb.d5 = y40Var;
            }
            y40Var.i = null;
        }
        ValueAnimator valueAnimator = this.Hb;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Hb.cancel();
        }
        this.O.p();
        this.Gb = false;
        k44 k44Var = this.Ab;
        if (k44Var != null) {
            k44Var.g();
        }
        tl tlVar = this.Da;
        if (tlVar != null) {
            tlVar.b();
        }
        tl tlVar2 = this.Ea;
        if (tlVar2 != null) {
            tlVar2.b();
        }
        lua luaVar = this.da;
        if (luaVar != null) {
            luaVar.b(this);
        }
        ak1 ak1Var = this.w;
        if (ak1Var != null) {
            ArrayList arrayList2 = ak1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                zj1 zj1Var = (zj1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = zj1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].K();
                        i4++;
                    }
                }
            }
        }
        li2.d().g(this.Pc);
    }

    @Override
    public void onDraw(Canvas canvas) {
        d1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        hr9 f4 = f4();
        int i = 0;
        if (f4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
            motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
            Rect rect = f4.b;
            if (f4.g0 != null && f4.h0) {
                motionEvent.offsetLocation((-rect.left) + f4.m0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < f4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < f4.l0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f4.g0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - f4.m0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.o0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int P1 = (int) P1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.Kb;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, P1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.Yb) {
                        this.Yb = keyAt;
                        l3(keyAt, 32768, null);
                    }
                    return true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 10) {
            this.Yb = 0;
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean r28, int r29, int r30, int r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        yc2 yc2Var;
        int i3;
        z77 z77Var = this.Q5;
        boolean z = true;
        if (z77Var != null && (z77Var.I() || this.V3 != gl.q.y)) {
            this.C0 = true;
            z77 z77Var2 = this.Q5;
            this.Q5 = null;
            yc2Var = this;
            yc2Var.z3(z77Var2, this.L, this.G, this.F, this.H, false);
            yc2Var.C0 = false;
        } else {
            yc2Var = this;
        }
        yc2Var.b4();
        int i4 = yc2Var.W + yc2Var.g0 + yc2Var.i0 + yc2Var.v0 + yc2Var.x0 + yc2Var.e0;
        xv1 draftMessageMeasureController = yc2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null && draftMessageMeasureController.a(yc2Var.Q5)) {
            int max = Math.max(0, (((draftMessageMeasureController.a.getHeight() - draftMessageMeasureController.a.getPaddingTop()) - draftMessageMeasureController.a.getPaddingBottom()) - draftMessageMeasureController.d) - i4);
            if (max <= 0) {
                z = false;
            }
            draftMessageMeasureController.e = z;
            if (draftMessageMeasureController.b > 0 && !z) {
                draftMessageMeasureController.b(0, 0L);
            }
            i3 = max + i4;
        } else {
            i3 = i4;
        }
        yc2Var.Sc = Math.max(0, i3 - i4);
        yc2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.K6) {
            z77 z77Var = this.Q5;
            if (z77Var != null && (charSequence2 = z77Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.Q5.v);
                return;
            }
            z77 z77Var2 = this.Q5;
            if (z77Var2 != null && (charSequence = z77Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.Q5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void p() {
        sc2 sc2Var;
        if (this.Q5 != null) {
            Runnable runnable = this.Qc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Rc;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate();
            if ((this.b6 || (this.L != null && s2())) && getParent() != null) {
                View view = (View) getParent();
                if (view.getParent() != null) {
                    view.invalidate();
                    ((View) view.getParent()).invalidate();
                }
            }
            if (this.jc && (sc2Var = this.fb) != null) {
                sc2Var.d();
            }
        }
    }

    public final void p1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.p1(android.graphics.Canvas):void");
    }

    public final void p2(int i, int i2, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                break;
            }
            w77 w77Var = (w77) arrayList.get(i4);
            if (i >= w77Var.n && i < w77Var.r) {
                this.A0 = i4;
                j3();
                try {
                    j96 c3 = c3();
                    c3.c = true;
                    c3.d(w77Var.e, i, 0.0f);
                    w77Var.e.getSelectionPath(i, i2, c3);
                    c3.a();
                    float f = w77Var.w + w77Var.h;
                    if (i2 >= w77Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            w77 w77Var2 = (w77) arrayList.get(i5);
                            int i6 = w77Var2.r - w77Var2.n;
                            j96 c32 = c3();
                            c32.c = true;
                            float f2 = f + w77Var2.f;
                            c32.d(w77Var2.e, 0, f2);
                            f = f2 + w77Var2.w + w77Var2.h;
                            w77Var2.e.getSelectionPath(0, i2 - w77Var2.n, c32);
                            c32.a();
                            if (i2 < (w77Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.B0) {
                        this.y6 = true;
                        this.z6 = 2500;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.j3 = -1;
        this.k3 = -1;
    }

    public final boolean p3(boolean z) {
        pf7 pf7Var;
        yc2 yc2Var;
        if (this.Q5.T2()) {
            Drawable t = this.U0.t();
            if (t instanceof s69) {
                final s69 s69Var = (s69) t;
                String C0 = this.Q5.C0();
                TLRPC.TL_messages_stickerSet o0 = nv6.d0(this.a6).o0(C0);
                if (o0 == null) {
                    nv6.d0(this.a6).e1(C0, true, true);
                    return false;
                }
                int D0 = this.Q5.D0();
                if ("🎰".equals(this.Q5.C0())) {
                    if (D0 >= 0 && D0 <= 64) {
                        lsa lsaVar = (lsa) s69Var;
                        if (lsaVar.V0 == null && !lsaVar.W0) {
                            int i = D0 - 1;
                            int S = lsa.S(i & 3);
                            int S2 = lsa.S((i >> 2) & 3);
                            int S3 = lsa.S(i >> 4);
                            if (S == 4 && S2 == 4 && S3 == 4) {
                                S = 5;
                                S3 = 5;
                                S2 = 5;
                            }
                            lsaVar.c1 = S;
                            lsaVar.d1 = S2;
                            lsaVar.e1 = S3;
                            z77 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            lsaVar.W0 = true;
                            yc2Var = this;
                            Utilities.e.c(new f55(lsaVar, o0, i2, messageObject, yc2Var, z, (byte) 5));
                        } else {
                            yc2Var = this;
                        }
                        if (yc2Var.Q5.N3()) {
                            s69Var.N(Integer.MAX_VALUE, yc2Var.Cb);
                        }
                        yc2Var.Q5.n1 = false;
                    } else {
                        yc2Var = this;
                    }
                    if (s69Var.n0 == null && !s69Var.Z0 && o0.documents.size() > 0) {
                        lsa lsaVar2 = (lsa) s69Var;
                        if (lsaVar2.n0 == null && !lsaVar2.Z0) {
                            lsaVar2.Z0 = true;
                            Utilities.e.c(new va7(lsaVar2, o0, yc2Var.getMessageObject().K1, yc2Var.getMessageObject(), yc2Var, (byte) 27));
                            return true;
                        }
                    }
                } else {
                    if (s69Var.n0 == null && !s69Var.Z0 && o0.documents.size() > 0) {
                        TLRPC.Document document = o0.documents.get(0);
                        ud4.H(this.a6);
                        File L = ud4.L(document, null, true, true);
                        if (s69Var.n0 == null && !s69Var.Z0) {
                            final String w2 = gl.w2(L, 0);
                            if (TextUtils.isEmpty(w2)) {
                                sr3.q(this.a6).a(ud4.s(null, document), this.Q5, this);
                                ud4.H(this.a6).Z(document, o0, 1, 1);
                            } else {
                                s69Var.Z0 = true;
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final s69 s69Var2 = s69Var;
                                                String str = w2;
                                                if (s69Var2.X0) {
                                                    gl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            s69 s69Var3 = s69Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    s69Var3.Z0 = false;
                                                                    if (!s69Var3.W0 && s69Var3.X0) {
                                                                        s69Var3.x(true);
                                                                        return;
                                                                    }
                                                                    s69Var3.g();
                                                                    s69Var3.D();
                                                                    s69Var3.s();
                                                                    return;
                                                                default:
                                                                    s69Var3.W0 = false;
                                                                    if (!s69Var3.Z0 && s69Var3.X0) {
                                                                        s69Var3.x(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                s69Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (s69Var2.V0 != null) {
                                                    i3 = s69Var2.V0.a[0];
                                                }
                                                if (s69Var2.V0 != null) {
                                                    int i4 = s69Var2.V0.a[1];
                                                }
                                                gl.d3(new xh7(s69Var2, i3, (byte) 12));
                                                return;
                                            default:
                                                final s69 s69Var3 = s69Var;
                                                s69Var3.n0 = RLottieNative.b(w2, s69Var3.e, null, null);
                                                gl.d3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        s69 s69Var32 = s69Var3;
                                                        switch (b) {
                                                            case 0:
                                                                s69Var32.Z0 = false;
                                                                if (!s69Var32.W0 && s69Var32.X0) {
                                                                    s69Var32.x(true);
                                                                    return;
                                                                }
                                                                s69Var32.g();
                                                                s69Var32.D();
                                                                s69Var32.s();
                                                                return;
                                                            default:
                                                                s69Var32.W0 = false;
                                                                if (!s69Var32.Z0 && s69Var32.X0) {
                                                                    s69Var32.x(true);
                                                                    return;
                                                                }
                                                                return;
                                                        }
                                                    }
                                                });
                                                return;
                                        }
                                    }
                                });
                            }
                        }
                        sr3.q(this.a6).v(this);
                    }
                    if (D0 >= 0 && D0 < o0.documents.size()) {
                        if (!z && this.Q5.N3() && (pf7Var = (pf7) fg7.s1(this.a6).B3.get(C0)) != null && pf7Var.b == D0) {
                            s69Var.N(pf7Var.a, this.Cb);
                        }
                        TLRPC.Document document2 = o0.documents.get(Math.max(D0, 0));
                        ud4.H(this.a6);
                        File L2 = ud4.L(document2, null, true, true);
                        if (s69Var.V0 == null && !s69Var.W0) {
                            final String w22 = gl.w2(L2, 0);
                            if (TextUtils.isEmpty(w22)) {
                                sr3.q(this.a6).a(ud4.s(null, document2), this.Q5, this);
                                ud4.H(this.a6).Z(document2, o0, 1, 1);
                                this.Q5.n1 = false;
                            } else {
                                if (z && s69Var.R == null && s69Var.S == null && s69Var.Q == null) {
                                    s69Var.K = (byte) 2;
                                    s69Var.Y0 = true;
                                }
                                s69Var.W0 = true;
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final s69 s69Var2 = s69Var;
                                                String str = w22;
                                                if (s69Var2.X0) {
                                                    gl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            s69 s69Var32 = s69Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    s69Var32.Z0 = false;
                                                                    if (!s69Var32.W0 && s69Var32.X0) {
                                                                        s69Var32.x(true);
                                                                        return;
                                                                    }
                                                                    s69Var32.g();
                                                                    s69Var32.D();
                                                                    s69Var32.s();
                                                                    return;
                                                                default:
                                                                    s69Var32.W0 = false;
                                                                    if (!s69Var32.Z0 && s69Var32.X0) {
                                                                        s69Var32.x(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                s69Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (s69Var2.V0 != null) {
                                                    i3 = s69Var2.V0.a[0];
                                                }
                                                if (s69Var2.V0 != null) {
                                                    int i4 = s69Var2.V0.a[1];
                                                }
                                                gl.d3(new xh7(s69Var2, i3, (byte) 12));
                                                return;
                                            default:
                                                final s69 s69Var3 = s69Var;
                                                s69Var3.n0 = RLottieNative.b(w22, s69Var3.e, null, null);
                                                gl.d3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        s69 s69Var32 = s69Var3;
                                                        switch (b) {
                                                            case 0:
                                                                s69Var32.Z0 = false;
                                                                if (!s69Var32.W0 && s69Var32.X0) {
                                                                    s69Var32.x(true);
                                                                    return;
                                                                }
                                                                s69Var32.g();
                                                                s69Var32.D();
                                                                s69Var32.s();
                                                                return;
                                                            default:
                                                                s69Var32.W0 = false;
                                                                if (!s69Var32.Z0 && s69Var32.X0) {
                                                                    s69Var32.x(true);
                                                                    return;
                                                                }
                                                                return;
                                                        }
                                                    }
                                                });
                                                return;
                                        }
                                    }
                                });
                            }
                        }
                        sr3.q(this.a6).v(this);
                        this.Q5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        yc2 yc2Var;
        ArrayList arrayList;
        sc2 sc2Var = this.fb;
        int i2 = 0;
        if (sc2Var != null && sc2Var.m2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                E0(false);
                return true;
            } else if (this.Q5.D == 16) {
                this.fb.d2(this, this.S3, this.T3);
                return true;
            } else {
                D0();
                return true;
            }
        }
        if (i == 2131296267) {
            F0();
        } else if (i == 2131296264) {
            sc2 sc2Var2 = this.fb;
            if (sc2Var2 != null) {
                if (this.Q5.D == 16) {
                    sc2Var2.u(this, 0.0f, 0.0f);
                } else {
                    sc2Var2.d2(this, this.S3, this.T3);
                }
            }
        } else {
            if (i == 2131296265) {
                sc2 sc2Var3 = this.fb;
                if (sc2Var3 != null) {
                    TLRPC.Chat chat = this.Ha;
                    if (chat != null) {
                        yc2Var = this;
                        sc2Var3.W1(yc2Var, chat, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                    } else {
                        yc2Var = this;
                        TLRPC.User user = yc2Var.Fa;
                        if (user != null) {
                            sc2Var3.W(yc2Var, user, yc2Var.h1, yc2Var.i1);
                        } else if (yc2Var.Ia != null) {
                            sc2Var3.Q0(yc2Var);
                        }
                    }
                }
            } else {
                yc2Var = this;
                if (i == 2131296270) {
                    sc2 sc2Var4 = yc2Var.fb;
                    if (sc2Var4 != null) {
                        sc2Var4.G(yc2Var);
                    }
                } else if (i == 2131296263 && yc2Var.fb != null && (arrayList = yc2Var.Q5.B2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        w77 w77Var = (w77) obj;
                        if (w77Var.O) {
                            yc2Var.fb.q1(w77Var);
                            break;
                        }
                    }
                }
            }
            if ((!z77.Q4(yc2Var.Q5.k) || yc2Var.Q5.g4() || (yc2Var.Q5.I3() && MediaController.z().H(yc2Var.Q5))) && yc2Var.F4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        yc2Var = this;
        if (!z77.Q4(yc2Var.Q5.k)) {
        }
        return true;
    }

    @Override
    public final boolean q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.q():boolean");
    }

    public final int q0(z77 z77Var, u77 u77Var, boolean z) {
        u77 u77Var2 = u77Var;
        ml mlVar = this.U0;
        mlVar.p0 = true;
        ImageReceiver imageReceiver = this.A7;
        imageReceiver.p0 = true;
        ImageReceiver imageReceiver2 = this.T7;
        imageReceiver2.p0 = true;
        ImageReceiver imageReceiver3 = this.F7;
        imageReceiver3.p0 = true;
        int i = 0;
        if (u77Var2 != null) {
            ArrayList arrayList = u77Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != u77Var2.f.size()) {
                    u77Var2.a();
                }
                this.ud = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    z77 z77Var2 = (z77) arrayList.get(i);
                    r77 d = u77Var2.d(z77Var2);
                    if (d != null && (d.l & 1) != 0) {
                        y3(z77Var2, u77Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.p3)) {
                            S3();
                            this.ud = (int) (i2 + this.t3);
                            this.vd = this.m3;
                        }
                        i2 = this.v0 + this.x0 + i2;
                    }
                    i++;
                    u77Var2 = u77Var;
                }
                return i2;
            }
        }
        y3(z77Var, u77Var, false, false, false, false);
        mlVar.p0 = false;
        imageReceiver.p0 = false;
        imageReceiver2.p0 = false;
        imageReceiver3.p0 = false;
        S3();
        return this.v0 + this.x0;
    }

    public void q1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Lb;
        float f2 = 1.0f;
        p99 p99Var = this.O;
        if (z2) {
            p99Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.V4 && m2()) {
            if (p99Var.a > 0.0f) {
                y();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (p99Var.a > 0.0f ? 1 : (p99Var.a == 0.0f ? 0 : -1));
            fd2 fd2Var = this.vb;
            if (i <= 0 && fd2Var.x0 && this.M == null && !this.Lb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + fd2Var.j0);
                p99Var.A = 0.0f;
                p99Var.B = false;
                if (fd2Var.h) {
                    f2 = fd2Var.L1;
                }
                p99Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                p99Var.A = 0.0f;
                p99Var.B = false;
                if (fd2Var.h) {
                    f2 = fd2Var.L1;
                }
                p99Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final void q3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            gm7 gm7Var = this.Nc;
            fd2 fd2Var = this.vb;
            if (gm7Var != null && gm7Var.h) {
                this.Vc = 0.0f;
            } else {
                float f = i2 + i4 + fd2Var.j0;
                this.Vc = f - ((int) f);
            }
            drawable.setBounds((int) (i + fd2Var.h0), (int) (i2 + fd2Var.k0), (int) (i + i3 + fd2Var.i0), (int) (i2 + i4 + fd2Var.j0));
            if (drawable == this.L6) {
                this.I8.set(drawable.getBounds());
            }
        }
    }

    public final void r0(yc2 yc2Var) {
        if (yc2Var == null) {
            return;
        }
        yc2Var.f6 = this.f6;
        yc2Var.s6 = this.s6;
        yc2Var.h6 = this.h6;
        yc2Var.i6 = this.i6;
        yc2Var.j6 = this.j6;
        yc2Var.k6 = this.k6;
        yc2Var.l6 = this.l6;
        yc2Var.m6 = this.m6;
        yc2Var.n6 = this.n6;
        yc2Var.o6 = this.o6;
        yc2Var.p6 = this.p6;
        yc2Var.q6 = this.q6;
        yc2Var.t6 = this.t6;
        yc2Var.u6 = this.u6;
        yc2Var.v6 = this.v6;
        yc2Var.W6 = this.W6;
        yc2Var.X6 = this.X6;
        yc2Var.Y6 = this.Y6;
        yc2Var.Z6 = this.Z6;
        yc2Var.a7 = this.a7;
    }

    public final boolean r1(Canvas canvas) {
        boolean z = this.Lb;
        float f = 1.0f;
        p99 p99Var = this.O;
        if (z) {
            p99Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.V4 || !m2()) {
            return false;
        }
        if (p99Var.a > 0.0f) {
            y();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (p99Var.a > 0.0f ? 1 : (p99Var.a == 0.0f ? 0 : -1));
        fd2 fd2Var = this.vb;
        if (i <= 0 && fd2Var.x0 && this.M == null && !this.Lb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + fd2Var.j0);
            if (fd2Var.h) {
                f = fd2Var.L1;
            }
            p99Var.e(canvas, f);
            canvas.restore();
        } else {
            if (fd2Var.h) {
                f = fd2Var.L1;
            }
            p99Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final void r2() {
        sc2 sc2Var = this.fb;
        if (sc2Var != null && sc2Var.g()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void r3() {
        this.y6 = true;
        this.z6 = 1000;
        this.B6 = System.currentTimeMillis();
        invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void requestLayout() {
        if (this.C0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0(yc2 yc2Var) {
        lua luaVar;
        if (yc2Var != null && (luaVar = yc2Var.da) != null) {
            int i = (Integer) luaVar.k.get(yc2Var);
            if (i == null) {
                i = 0;
            }
            this.ea = i;
            lua luaVar2 = this.da;
            if (luaVar2 != null) {
                luaVar2.k.put(this, i);
            }
        }
    }

    public final void s1(Canvas canvas, bq9 bq9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (bq9Var != null && f > 0.0f && bq9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.o0, this.u0);
            bq9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean s2() {
        if (this.u4.a <= 0 && this.O.p) {
            z77 z77Var = this.Q5;
            if (z77Var == null || !z77Var.t1) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void s3(byte[] bArr) {
        z77 z77Var = this.R5;
        if (z77Var == null) {
            z77Var = this.Q5;
        }
        if (z77Var == null) {
            this.o3 = null;
            return;
        }
        e69 e69Var = this.o3;
        if (e69Var == null || !e69Var.f || !Arrays.equals(e69Var.g, bArr)) {
            this.o3 = new e69(this, z77Var.e1(), bArr);
        }
        this.B0 = true;
    }

    public void setAllowAssistant(boolean z) {
        this.K6 = z;
    }

    @Override
    public void setAlpha(float f) {
        boolean z;
        boolean z2 = false;
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (getAlpha() == 1.0f) {
            z2 = true;
        }
        if (z != z2) {
            invalidate();
        }
        if (this.tb) {
            this.ub = f;
            invalidate();
        } else {
            super.setAlpha(f);
        }
        r77 r77Var = this.M;
        if ((r77Var != null && (r77Var.c != 0 || r77Var.a != 0)) || ((this.y && !z77.Q4(this.Q5.k)) || this.Q7 == null || this.R7 == null)) {
            r77 r77Var2 = this.M;
            if (r77Var2 != null) {
                int i = r77Var2.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return;
                }
            }
            this.O.getClass();
        }
        invalidate();
    }

    public void setAnimationOffsetX(float f) {
        if (this.xd != f) {
            this.xd = f;
            d4();
        }
    }

    public void setAvatar(z77 z77Var) {
        if (z77Var != null) {
            if (!this.G6 && !g2()) {
                this.ya = null;
                return;
            }
            Drawable drawable = z77Var.m2;
            ImageReceiver imageReceiver = this.A7;
            if (drawable != null) {
                imageReceiver.g0(drawable);
                return;
            }
            TLRPC.User user = this.wa;
            bc0 bc0Var = this.B7;
            if (user != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (userProfilePhoto != null) {
                    this.ya = userProfilePhoto.photo_small;
                } else {
                    this.ya = null;
                }
                bc0Var.q(user);
                imageReceiver.V(this.wa, bc0Var, null, mb6.e(360928), 1, false);
                return;
            }
            TLRPC.Chat chat = this.xa;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    this.ya = chatPhoto.photo_small;
                } else {
                    this.ya = null;
                }
                if (chat.signature_profiles && z77.B0(z77Var.k) != 1271266957) {
                    long n = bh3.n(z77Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = z77Var.K1;
                    if (i >= 0) {
                        TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(n));
                        bc0Var.q(X1);
                        imageReceiver.U(X1, bc0Var, null);
                        return;
                    }
                    TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-n));
                    bc0Var.p(M0);
                    imageReceiver.U(M0, bc0Var, null);
                    return;
                }
                bc0Var.p(this.xa);
                imageReceiver.U(this.xa, bc0Var, null);
            } else if (z77Var.q4()) {
                TLRPC.Photo photo = z77Var.V0;
                if (photo != null) {
                    imageReceiver.d0(iq5.i(ud4.x(photo.sizes, gl.M(50.0f), false, null, true), z77Var.V0), "50_50", bc0Var, null, null, 0);
                }
            } else {
                this.ya = null;
                bc0Var.j(z77Var.Z0(), null, null, null);
                imageReceiver.d0(null, null, bc0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.setBackgroundTopY(boolean):void");
    }

    public void setDelegate(sc2 sc2Var) {
        this.fb = sc2Var;
    }

    public void setDrawSelectionBackground(boolean z) {
        if (this.k1 != z) {
            this.k1 = z;
            invalidate();
        }
    }

    public void setEnterTransitionInProgress(boolean z) {
        this.y = z;
        invalidate();
    }

    public void setFullyDraw(boolean z) {
        this.K0 = z;
    }

    public void setHideSideButtonByQuickShare(boolean z) {
        if (this.Q8 != z) {
            this.Q8 = z;
            boolean z2 = this.b6;
            this.b6 = true;
            invalidate();
            this.b6 = z2;
        }
    }

    public void setHighlighted(boolean z) {
        if (this.x6 != z) {
            this.x6 = z;
            if (z) {
                this.o3 = null;
                this.y6 = false;
                this.z6 = 0;
            } else {
                this.B6 = System.currentTimeMillis();
                this.y6 = true;
                this.z6 = 300;
            }
            X3();
            if (this.C4) {
                this.E4.o = A2();
            } else {
                this.D4.p = A2();
            }
            invalidate();
            if (getParent() != null) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setImageCoords(RectF rectF) {
        x3(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public void setInstantButtonPressed(boolean z) {
        h51 h51Var = this.H2;
        if (h51Var == null) {
            h51Var = new h51(this);
            this.H2 = h51Var;
        }
        this.G2 = z;
        h51Var.c(z);
    }

    public void setInvalidateListener(Runnable runnable) {
        this.Rc = runnable;
    }

    public void setInvalidateSpoilersParent(boolean z) {
        this.n0 = z;
    }

    public void setInvalidatesParent(boolean z) {
        this.b6 = z;
    }

    public void setIsUpdating(boolean z) {
        this.P0 = true;
    }

    public void setMessageObjectInternal(defpackage.z77 r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.setMessageObjectInternal(z77):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.Qc = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        X3();
        if (this.C4) {
            this.E4.o = A2();
        } else {
            this.D4.p = A2();
        }
        invalidate();
    }

    public void setResourcesProvider(atb atbVar) {
        this.dc = atbVar;
        RadialProgress2 radialProgress2 = this.Q0;
        if (radialProgress2 != null) {
            radialProgress2.F = atbVar;
        }
        RadialProgress2 radialProgress22 = this.R0;
        if (radialProgress22 != null) {
            radialProgress22.F = atbVar;
        }
        ft9 ft9Var = this.d3;
        if (ft9Var != null) {
            ft9Var.n = atbVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.zd = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        nf4.a(this, z);
    }

    public void setScrimReaction(Integer num) {
        this.O.z = num;
    }

    public void setSelectedBackgroundProgress(float f) {
        this.mb = f;
        invalidate();
    }

    public void setShowTopic(boolean z) {
        if (this.Yc != z) {
            this.Yc = z;
            r2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.wd != f) {
            this.wd = f;
            d4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.gc;
            if (i >= arrayList.size()) {
                break;
            }
            ((mua) arrayList.get(i)).invalidateSelf();
            i++;
        }
        x77 x77Var = this.m3;
        if (x77Var != null && x77Var.e != null) {
            for (int i2 = 0; i2 < this.m3.e.size(); i2++) {
                w77 w77Var = (w77) this.m3.e.get(i2);
                for (int i3 = 0; i3 < w77Var.y.size(); i3++) {
                    ((mua) w77Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            for (int i4 = 0; i4 < getMessageObject().B2.size(); i4++) {
                w77 w77Var2 = (w77) getMessageObject().B2.get(i4);
                for (int i5 = 0; i5 < w77Var2.y.size(); i5++) {
                    ((mua) w77Var2.y.get(i5)).invalidateSelf();
                }
            }
        }
    }

    public void setTimeAlpha(float f) {
        this.k4 = f;
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
    }

    public final void t0(yc2 yc2Var) {
        yc2Var.D3(this.Dc, this.Fc, this.Gc, this.Hc, this.Ic, this.L0, this.M0, this.qb, this.rb, this.Ec);
    }

    public final void t1(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i;
        float f7;
        float f8;
        float f9;
        float f10;
        if (this.Mb) {
            f = gl.M(4.0f);
        } else {
            f = 0.0f;
        }
        if (MediaController.z().H(this.Q5) && MediaController.z().G()) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.Ub) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = this.Ob;
        if (z) {
            if (f11 != 1.0f) {
                float f12 = f11 + 0.07272727f;
                this.Ob = f12;
                if (f12 > 1.0f) {
                    this.Ob = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f11 != 0.0f) {
            float f13 = f11 - 0.10666667f;
            this.Ob = f13;
            if (f13 < 0.0f) {
                this.Ob = 0.0f;
            } else {
                invalidate();
            }
        }
        float f14 = this.Pb;
        if (z2) {
            if (f14 != 1.0f) {
                float f15 = f14 + 0.10666667f;
                this.Pb = f15;
                if (f15 > 1.0f) {
                    this.Pb = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f14 != 0.0f) {
            float f16 = f14 - 0.10666667f;
            this.Pb = f16;
            if (f16 < 0.0f) {
                this.Pb = 0.0f;
            } else {
                invalidate();
            }
        }
        if (z) {
            f2 = gl.H.getInterpolation(this.Ob);
        } else {
            f2 = this.Ob;
        }
        fd2 fd2Var = this.vb;
        if (fd2Var.l2) {
            boolean z3 = this.Mb;
            float f17 = fd2Var.L1;
            if (!z3) {
                f17 = 1.0f - f17;
            }
            f = gl.M(4.0f) * f17;
        }
        float M = (gl.M(16.0f) * f2) + f;
        int i2 = (this.Ob > 0.0f ? 1 : (this.Ob == 0.0f ? 0 : -1));
        ml mlVar = this.U0;
        if (i2 > 0) {
            float f18 = mlVar.N0 / 2.0f;
            is9 is9Var = etb.um;
            if (is9Var == null) {
                is9Var = new is9((byte) 1, false);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, yn2.o(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                is9Var.b = radialGradient;
                Paint paint = new Paint();
                is9Var.c = paint;
                is9Var.d = new Matrix();
                paint.setShader(radialGradient);
                etb.um = is9Var;
            }
            float r = mlVar.r();
            float s = mlVar.s();
            float f19 = this.Ob;
            Paint paint2 = (Paint) is9Var.c;
            f5 = 255.0f;
            Matrix matrix = (Matrix) is9Var.d;
            f3 = 2.0f;
            f4 = 0.10666667f;
            if (((int) r) + (((int) s) << 12) + (((int) f18) << 24) != 0) {
                matrix.reset();
                float f20 = f18 / 100.0f;
                matrix.setTranslate(r, s);
                matrix.preScale(f20, f20);
                ((RadialGradient) is9Var.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f19 * 255.0f));
            canvas.drawCircle(r, s, f18, paint2);
        } else {
            f3 = 2.0f;
            f4 = 0.10666667f;
            f5 = 255.0f;
        }
        float O = gl.O(1.5f) + mlVar.L0 + M;
        float O2 = gl.O(1.5f) + mlVar.M0 + M;
        float w = (mlVar.w() - gl.O(1.5f)) - M;
        float x = (mlVar.x() - gl.O(1.5f)) - M;
        RectF rectF = this.c4;
        rectF.set(O, O2, w, x);
        if (this.Nb == 1.0f && (this.R1 || getVideoTranscriptionProgress() <= 0.0f)) {
            i = -1;
        } else {
            int alpha = etb.k2.getAlpha();
            Paint paint3 = etb.k2;
            float f21 = this.Nb;
            if (!this.R1) {
                f6 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f6 = 1.0f;
            }
            paint3.setAlpha((int) (f21 * f6 * alpha));
            i = alpha;
        }
        yjc yjcVar = this.bc;
        if (yjcVar != null && yjcVar.j) {
            float f22 = mlVar.L0;
            float f23 = mlVar.M0;
            yjcVar.setBounds((int) f22, (int) f23, (int) (f22 + mlVar.N0), (int) (f23 + mlVar.O0));
            this.bc.draw(canvas);
        }
        int alpha2 = etb.k2.getAlpha();
        float strokeWidth = etb.k2.getStrokeWidth();
        if (this.Nb == 1.0f) {
            f7 = this.Q5.b0;
        } else {
            f7 = this.Xb;
        }
        if (f2 > 0.0f) {
            float width = rectF.width() / f3;
            etb.k2.setStrokeWidth((0.5f * strokeWidth * this.Ob) + strokeWidth);
            etb.k2.setAlpha((int) (alpha2 * this.Ob * 0.3f));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, etb.k2);
            etb.k2.setAlpha(alpha2);
            double d = ((-360.0f) * f7) + 180.0f;
            f8 = 0.0f;
            float f24 = f2;
            double d2 = width;
            this.Sb = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
            this.Tb = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            etb.m2.setColor(-1);
            Paint paint4 = etb.m2;
            float min = Math.min(1.0f, f24) * f5;
            if (!this.R1) {
                f10 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f10 = 1.0f;
            }
            paint4.setAlpha((int) (min * f10));
            canvas.drawCircle(this.Sb, this.Tb, (gl.M(3.0f) * this.Pb) + (gl.M(5.0f) * f24) + gl.M(3.0f), etb.m2);
        } else {
            f8 = 0.0f;
        }
        float f25 = this.Wb;
        if (f25 != f8) {
            float f26 = f25 - f4;
            this.Wb = f26;
            if (f26 < f8) {
                f9 = f8;
                this.Wb = f9;
            } else {
                f9 = f8;
                invalidate();
            }
        } else {
            f9 = f8;
        }
        if (this.Wb != f9) {
            if (i == -1) {
                i = etb.k2.getAlpha();
            }
            float f27 = alpha2;
            etb.k2.setAlpha((int) ((1.0f - this.Wb) * f27));
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, etb.k2);
            etb.k2.setAlpha((int) (f27 * this.Wb));
            canvas.drawArc(rectF, -90.0f, this.Vb * 360.0f, false, etb.k2);
            i = i;
        } else {
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, etb.k2);
        }
        if (i != -1) {
            etb.k2.setAlpha(i);
        }
        etb.k2.setStrokeWidth(strokeWidth);
    }

    public final void t2() {
        if (this.L != null && getParent() != null) {
            ((ViewGroup) getParent()).invalidate();
        }
        invalidate();
    }

    public final void t3(CharacterStyle characterStyle) {
        int i;
        int i2;
        int i3;
        int i4;
        z77 z77Var = this.R5;
        if (z77Var == null) {
            z77Var = this.Q5;
        }
        this.B0 = false;
        ArrayList arrayList = this.x4;
        if (z77Var != null && z77Var.k.message != null && characterStyle != null) {
            if (this.m3 != null && !TextUtils.isEmpty(z77Var.z)) {
                CharSequence charSequence = z77Var.z;
                if (charSequence instanceof Spannable) {
                    Spanned spanned = (Spanned) charSequence;
                    CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
                    if (characterStyleArr != null && characterStyleArr.length > 0) {
                        for (CharacterStyle characterStyle2 : characterStyleArr) {
                            if (characterStyle2 == characterStyle) {
                                i4 = spanned.getSpanStart(characterStyle);
                                i3 = spanned.getSpanEnd(characterStyle);
                                break;
                            }
                        }
                    }
                    i3 = -1;
                    i4 = -1;
                    if (i4 >= 0 && i3 >= 0) {
                        int i5 = i3 - i4;
                        for (int i6 = 0; i6 < this.m3.e.size(); i6++) {
                            w77 w77Var = (w77) this.m3.e.get(i6);
                            if (i4 >= w77Var.n && i4 < w77Var.r) {
                                this.A0 = i6;
                                this.B0 = false;
                                j3();
                                try {
                                    j96 c3 = c3();
                                    c3.d(w77Var.e, i4, 0.0f);
                                    w77Var.e.getSelectionPath(i4, i3, c3);
                                    if (i3 >= w77Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.m3.e.size(); i7++) {
                                            w77 w77Var2 = (w77) this.m3.e.get(i7);
                                            int i8 = w77Var2.r - w77Var2.n;
                                            j96 c32 = c3();
                                            c32.d(w77Var2.e, 0, w77Var2.w);
                                            w77Var2.e.getSelectionPath(0, i3 - w77Var2.n, c32);
                                            if (i3 < (w77Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = z77Var.v;
            if ((charSequence2 instanceof Spanned) && z77Var.B2 != null) {
                Spanned spanned2 = (Spanned) charSequence2;
                CharacterStyle[] characterStyleArr2 = (CharacterStyle[]) spanned2.getSpans(0, spanned2.length(), CharacterStyle.class);
                if (characterStyleArr2 != null && characterStyleArr2.length > 0) {
                    for (CharacterStyle characterStyle3 : characterStyleArr2) {
                        if (characterStyle3 == characterStyle) {
                            i2 = spanned2.getSpanStart(characterStyle);
                            i = spanned2.getSpanEnd(characterStyle);
                            break;
                        }
                    }
                }
                i = -1;
                i2 = -1;
                if (i2 >= 0 && i >= 0) {
                    int i9 = i - i2;
                    for (int i10 = 0; i10 < z77Var.B2.size(); i10++) {
                        w77 w77Var3 = (w77) z77Var.B2.get(i10);
                        if (i2 >= w77Var3.n && i2 < w77Var3.r) {
                            this.A0 = i10;
                            this.B0 = false;
                            j3();
                            try {
                                j96 c33 = c3();
                                c33.d(w77Var3.e, i2, 0.0f);
                                w77Var3.e.getSelectionPath(i2, i, c33);
                                if (i >= w77Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < z77Var.B2.size(); i11++) {
                                        w77 w77Var4 = (w77) z77Var.B2.get(i11);
                                        int i12 = w77Var4.r - w77Var4.n;
                                        j96 c34 = c3();
                                        c34.d(w77Var4.e, 0, w77Var4.w);
                                        w77Var4.e.getSelectionPath(0, i - w77Var4.n, c34);
                                        if (i < (w77Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                zd4.g(e2, true);
                            }
                            invalidate();
                            return;
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.A0 = -1;
                this.B0 = false;
                j3();
                invalidate();
            }
        } else if (!arrayList.isEmpty()) {
            this.A0 = -1;
            this.B0 = false;
            j3();
            invalidate();
        }
    }

    public final void u0() {
        if (this.k7 == null) {
            this.k7 = new ImageReceiver[3];
            this.l7 = new bc0[3];
            this.m7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.k7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.k7[i].q0(gl.M(12.0f));
                    this.l7[i] = new bc0((atb) null);
                    this.l7[i].s(gl.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void u1(Canvas canvas, Integer num, float f, boolean z) {
        r77 r77Var = this.M;
        if (r77Var != null) {
            int i = r77Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        p99 p99Var = this.O;
        p99Var.getClass();
        p99Var.A = f;
        p99Var.B = z;
        p99Var.d(canvas, this.vb.L1, num);
    }

    public final boolean u2() {
        u77 u77Var;
        if (v2() && (u77Var = this.L) != null && this.M != null && !u77Var.b && !u77Var.i) {
            return true;
        }
        return false;
    }

    public final void u3(int i) {
        z77 z77Var = this.R5;
        if (z77Var == null) {
            z77Var = this.Q5;
        }
        if (z77Var == null) {
            this.o3 = null;
            return;
        }
        e69 e69Var = this.o3;
        if (e69Var == null || !e69Var.e || e69Var.c != (-i)) {
            this.o3 = new e69(this, z77Var.e1(), i);
        }
        this.B0 = true;
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            invalidate();
            r2();
        }
    }

    public final int v0(int i, z77 z77Var) {
        TLRPC.Document F0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        ic2 ic2Var;
        ic2 ic2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = z77Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            F0 = messageMedia.document;
            this.N1 = F0;
        } else if (z77Var.D == 0) {
            TLRPC.MessageMedia n1 = z77.n1(z77Var.k);
            if (n1 == null) {
                webPage = null;
            } else {
                webPage = n1.webpage;
            }
            if (webPage == null) {
                F0 = null;
            } else {
                F0 = webPage.document;
            }
            this.N1 = F0;
        } else {
            F0 = z77Var.F0();
            this.N1 = F0;
        }
        int i4 = 0;
        if (F0 != null) {
            double d = 0.0d;
            if (z77.P4(F0)) {
                F1();
                this.M1 = (byte) 3;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.N1.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = this.N1.attributes.get(i5);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                        d = documentAttribute.duration;
                        break;
                    }
                    i5++;
                }
                Typeface typeface = gl.a;
                etb.N2.measureText("00:00");
                this.V6 = i3 - gl.M(18.0f);
                Z2(z77Var);
                int M = gl.M(174.0f) + this.N9;
                if (!this.R1) {
                    this.b7 = Math.min(i3, M + ((int) Math.ceil(etb.N2.measureText(gl.h0((int) d, true, false)))));
                }
                this.E4.m = z77Var;
                return 0;
            } else if (z77.J4(this.N1)) {
                this.M1 = (byte) 4;
                if (!z77Var.l5()) {
                    W3();
                    String j0 = gl.j0(this.N1.size, false, false);
                    this.f3 = (int) Math.ceil(etb.C2.measureText(j0));
                    this.e3 = new StaticLayout(j0, etb.C2, this.f3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (z77.J3(this.N1)) {
                F1();
                this.M1 = (byte) 5;
                int M2 = i3 - gl.M(92.0f);
                if (M2 < 0) {
                    M2 = gl.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(z77Var.y1(true).replace('\n', ' '), etb.O2, i6 - gl.M(12.0f), truncateAt);
                ic2 ic2Var3 = this.K4;
                TextPaint textPaint = etb.O2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                ic2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.K4.d.getLineCount() > 0) {
                    this.K4.e = -((int) Math.ceil(ic2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.K4.d.getLineWidth(0);
                    if (gl.M(104.0f) + lineWidth > this.b7) {
                        this.b7 = gl.M(104.0f) + lineWidth;
                    }
                }
                this.K4.f = new StaticLayout(TextUtils.ellipsize(z77Var.w1(true).replace('\n', ' '), etb.P2, i6, truncateAt), etb.P2, i6, alignment, 1.0f, 0.0f, false);
                if (this.K4.f.getLineCount() > 0) {
                    this.K4.g = -((int) Math.ceil(ic2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.K4.f.getLineWidth(0);
                    if (gl.M(104.0f) + lineWidth2 > this.b7) {
                        this.b7 = gl.M(104.0f) + lineWidth2;
                    }
                }
                while (true) {
                    if (i4 >= this.N1.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute2 = this.N1.attributes.get(i4);
                    if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                        d = documentAttribute2.duration;
                        break;
                    }
                    i4++;
                }
                int i7 = (int) d;
                int ceil = (int) Math.ceil(etb.N2.measureText(gl.l0(i7, i7)));
                this.V6 = this.b7 - gl.M(28.0f);
                return ceil;
            } else if (z77.s3(this.N1, z77Var.z2())) {
                this.M1 = (byte) 2;
                if (!z77Var.l5()) {
                    String M0 = ue6.M0(2131753956, "AttachGif");
                    this.C3 = (int) Math.ceil(etb.C2.measureText(M0));
                    TextPaint textPaint2 = etb.C2;
                    int i8 = this.C3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.x3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = gl.j0(this.N1.size, false, false);
                    this.f3 = (int) Math.ceil(etb.C2.measureText(j02));
                    this.e3 = new StaticLayout(j02, etb.C2, this.f3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.N1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.N1.mime_type.toLowerCase().startsWith("video/mp4"))) || z77.W2(this.N1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.O1 = z;
                if (!z) {
                    i3 += gl.M(30.0f);
                }
                int i9 = i3;
                this.M1 = (byte) 1;
                String C = ud4.C(this.N1);
                if (C.length() == 0) {
                    C = ue6.M0(2131753960, "AttachDocument");
                }
                StaticLayout c = n5b.c(C, etb.G2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
                this.e3 = c;
                this.g3 = Integer.MIN_VALUE;
                if (c != null && c.getLineCount() > 0) {
                    int i10 = 0;
                    for (int i11 = 0; i11 < this.e3.getLineCount(); i11++) {
                        i10 = Math.max(i10, (int) Math.ceil(this.e3.getLineWidth(i11)));
                        this.g3 = Math.max(this.g3, (int) Math.ceil(-this.e3.getLineLeft(i11)));
                    }
                    i2 = Math.min(i9, i10);
                } else {
                    this.g3 = 0;
                    i2 = i9;
                }
                int min = Math.min(i9 - gl.M(30.0f), (int) Math.ceil(etb.C2.measureText("000.0 mm / ".concat(gl.j0(this.N1.size, false, false)))));
                this.C3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(gl.j0(this.N1.size, false, false) + " " + ud4.B(this.N1), etb.C2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.C3 < 0) {
                        this.C3 = gl.M(10.0f);
                    }
                    this.x3 = new StaticLayout(ellipsize2, etb.C2, this.C3 + gl.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                if (this.O1) {
                    this.e4 = ud4.x(z77Var.p0, 320, false, null, false);
                    this.f4 = ud4.x(z77Var.p0, 40, false, null, false);
                    if (this.Q5.x3() || (sr3.q(this.a6).l() & 1) == 0) {
                        this.e4 = null;
                    }
                    TLRPC.PhotoSize photoSize2 = this.e4;
                    if (photoSize2 != null && photoSize2 != this.f4) {
                        BitmapDrawable bitmapDrawable = this.Q5.I1;
                        if (bitmapDrawable != null) {
                            this.f4 = null;
                            this.g4 = bitmapDrawable;
                        }
                        photoSize = photoSize2;
                    } else {
                        this.e4 = null;
                        ml mlVar = this.U0;
                        mlVar.G0 = true;
                        mlVar.H0 = true;
                    }
                    this.h4 = "86_86_b";
                    this.U0.Z(iq5.f(photoSize, z77Var.n0), "86_86", iq5.f(this.f4, z77Var.n0), this.h4, this.g4, 0L, null, z77Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void v1(cu1 cu1Var, Canvas canvas, int i, Integer num, float f) {
        r77 r77Var = this.M;
        if (r77Var != null) {
            int i2 = r77Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        p99 p99Var = this.O;
        p99Var.getClass();
        p99Var.A = f;
        p99Var.f(cu1Var, canvas, i, num);
    }

    public final boolean v2() {
        z77 z77Var;
        if (w2() && (z77Var = this.Q5) != null && !z77Var.O3()) {
            return true;
        }
        return false;
    }

    public final void v3(String str) {
        w3(false, -1, str, false);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        rf0 rf0Var;
        am8 am8Var;
        ml8 ml8Var;
        tc2 tc2Var;
        tc2 tc2Var2;
        tc2 tc2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.J2;
            if (drawable != drawableArr[0] && drawable != this.y3 && drawable != drawableArr[1]) {
                bd2 bd2Var = this.Y0;
                if (bd2Var != null) {
                    rf0Var = bd2Var.x;
                } else {
                    rf0Var = null;
                }
                if (drawable == rf0Var || drawable == this.V2 || drawable == this.Xa || ((drawable != null && (((tc2Var = this.uc) != null && drawable == tc2Var.k) || (((tc2Var2 = this.vc) != null && drawable == tc2Var2.k) || ((tc2Var3 = this.bd) != null && drawable == tc2Var3.k)))) || ((this.O != null && (drawable instanceof gn)) || (drawable instanceof ae6)))) {
                    return true;
                }
                ed2 ed2Var = this.x2;
                if (ed2Var == null || (ml8Var = ed2Var.l) == null || (drawable != ml8Var && drawable != ml8Var.a)) {
                    ArrayList arrayList = this.Q4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        xc2 xc2Var = (xc2) obj;
                        if (xc2Var.w != drawable && ((am8Var = xc2Var.x) == null || (drawable != am8Var && drawable != am8Var.a && drawable != am8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean w() {
        if (this.Q5.t2() && !this.Q5.O0 && this.Z9 == 0.0f && this.V0.n() != null) {
            return false;
        }
        return true;
    }

    public final void w1(Canvas canvas, RectF rectF, float f) {
        String str;
        y();
        if (this.U8) {
            str = "paintChatActionBackgroundSelected";
        } else {
            str = "paintChatActionBackground";
        }
        canvas.drawRoundRect(rectF, f, f, c2(str));
        if (i2()) {
            canvas.drawRoundRect(rectF, f, f, etb.h2);
        }
    }

    public final boolean w2() {
        z77 z77Var = this.Q5;
        if (z77Var != null) {
            return z77Var.P2();
        }
        return etb.g1(this.dc);
    }

    public final boolean w3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.w3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final void x() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.x():void");
    }

    public final void x0() {
        float f;
        float f2;
        int i;
        int measureText;
        boolean z;
        if (this.u2) {
            A0(0);
        }
        if (this.u2 && this.r2 == null) {
            this.D2 = gl.M(33.0f);
            CharSequence charSequence = this.z2;
            if (charSequence == null) {
                byte b = this.y2;
                if (b == 12) {
                    charSequence = ue6.M0(2131747522, null);
                } else if (b == 1) {
                    charSequence = ue6.M0(2131747526, null);
                } else if (b == 29) {
                    charSequence = ue6.M0(2131747523, null);
                } else if (b == 13) {
                    charSequence = ue6.M0(2131745316, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = ue6.M0(2131747500, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = ue6.M0(2131747530, null);
                } else if (b == 10) {
                    charSequence = ue6.M0(2131747527, null);
                } else if (b == 2) {
                    charSequence = ue6.M0(2131747514, null);
                } else if (b == 3) {
                    charSequence = ue6.M0(2131747501, null);
                } else if (b == 5) {
                    charSequence = ue6.M0(2131743195, null);
                } else if (b == 6) {
                    charSequence = ue6.M0(2131747528, null);
                } else if (b == 7) {
                    charSequence = ue6.M0(2131747498, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = ue6.M0(2131743006, null);
                    } else if (b == 14) {
                        charSequence = ue6.M0(2131743197, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = ue6.M0(2131752891, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = ue6.M0(2131747503, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = ue6.M0(2131743180, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = ue6.M0(2131753331, null);
                        } else if (b == 20) {
                            charSequence = ue6.M0(2131747518, null);
                        } else if (b == 21) {
                            charSequence = ue6.M0(2131754215, null);
                        } else if (b == 23) {
                            charSequence = ue6.M0(2131747499, null);
                        } else if (b == 24) {
                            charSequence = ue6.M0(2131747521, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.Id;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.a6).getCurrentTime()) {
                                    charSequence = ue6.M0(2131747515, null);
                                    z = false;
                                } else {
                                    if (this.Id.sold_out) {
                                        charSequence = ue6.M0(2131747516, null);
                                    } else {
                                        charSequence = ue6.M0(2131747517, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new zn2(2131231122, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = ue6.M0(2131747497, null);
                            }
                        } else if (b == 27) {
                            charSequence = ue6.M0(2131748826, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = ue6.M0(2131743196, null);
                        } else {
                            charSequence = ue6.M0(2131748939, null);
                        }
                    } else {
                        charSequence = ue6.M0(2131753601, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) z77.n1(this.Q5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = ue6.M0(2131743005, null);
                    } else {
                        charSequence = ue6.M0(2131743006, null);
                    }
                }
            }
            if (this.Q5.q4() && this.b7 < (measureText = (int) (etb.M2.measureText(charSequence, 0, charSequence.length()) + gl.M(75.0f)))) {
                this.b7 = measureText;
            }
            int M = this.b7 - gl.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, etb.M2, M, TextUtils.TruncateAt.END), etb.M2, gl.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.r2 = staticLayout;
            int lineCount = staticLayout.getLineCount();
            float f3 = 0.0f;
            if (lineCount > 0) {
                f = this.r2.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s2 = f;
            if (this.r2.getLineCount() > 0) {
                f3 = this.r2.getLineLeft(0);
            }
            this.t2 = f3;
            int i2 = this.b7;
            byte b2 = this.y2;
            if (b2 != 82 && b2 != 81 && b2 != 80 && b2 != 84 && b2 != 83) {
                f2 = 34.0f;
            } else {
                f2 = 13.0f;
            }
            this.D2 = i2 - gl.M(f2);
            int M2 = gl.M(46.0f) + this.v0;
            this.v0 = M2;
            if (this.Q5.D == 12) {
                this.v0 = gl.M(14.0f) + M2;
            }
            if (this.Q5.q4()) {
                this.v0 = gl.M(2.0f) + this.v0;
            }
            StaticLayout staticLayout2 = this.r2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.D2 - Math.ceil(this.r2.getLineWidth(0)))) / 2;
                if (this.y2 == 0) {
                    i = gl.M(8.0f);
                } else {
                    i = 0;
                }
                this.B2 = ceil + i;
                int lineLeft = (int) this.r2.getLineLeft(0);
                this.C2 = lineLeft;
                this.B2 += -lineLeft;
            }
        }
    }

    public final void x1(Canvas canvas, boolean z) {
        float f;
        float f2;
        boolean z2;
        int i;
        float f3;
        float M;
        float f4;
        u77 u77Var;
        if ((!this.Q8 || z) && this.R8 != 0) {
            r77 r77Var = this.M;
            if (r77Var == null || (u77Var = this.L) == null || !u77Var.i || r77Var.h) {
                boolean O3 = this.Q5.O3();
                fd2 fd2Var = this.vb;
                if (O3) {
                    float M2 = fd2Var.j1 - gl.M(40.0f);
                    this.d9 = M2;
                    u77 u77Var2 = this.L;
                    if (u77Var2 != null) {
                        this.d9 = (u77Var2.m.e - this.xd) + M2;
                    }
                } else {
                    float M3 = gl.M(8.0f) + fd2Var.k1;
                    this.d9 = M3;
                    u77 u77Var3 = this.L;
                    if (u77Var3 != null) {
                        this.d9 = (u77Var3.m.g - this.xd) + M3;
                    }
                    if (v2()) {
                        this.d9 = Math.min(this.d9, getCompactRight() - gl.M(32.0f));
                    }
                }
                float f5 = 0.0f;
                if (this.R8 == 4) {
                    this.e9 = gl.M(6.0f);
                } else {
                    float M4 = (this.e7 + fd2Var.j0) - gl.M(41.0f);
                    this.e9 = M4;
                    z77 z77Var = this.Q5;
                    if (z77Var.D == 19 && z77Var.v2 < this.O9) {
                        M4 -= gl.M(22.0f);
                        this.e9 = M4;
                    }
                    u77 u77Var4 = this.L;
                    if (u77Var4 != null) {
                        t77 t77Var = u77Var4.m;
                        float f6 = M4 + t77Var.h;
                        this.e9 = f6;
                        if (t77Var.j) {
                            this.e9 = f6 - getTranslationY();
                        }
                    }
                    if (this.Q5.N5()) {
                        p99 p99Var = this.O;
                        p99Var.getClass();
                        if (this.Lb) {
                            this.e9 -= (1.0f - getVideoTranscriptionProgress()) * p99Var.i(fd2Var.L1);
                        } else if (p99Var.a > 0.0f) {
                            this.e9 -= p99Var.i(fd2Var.L1);
                        }
                    }
                }
                if (this.R8 != 4) {
                    float M5 = ((this.e7 + fd2Var.j0) - gl.M(32.0f)) / 2.0f;
                    if (this.e9 < M5) {
                        this.e9 = M5;
                    }
                }
                if (this.Q5.D == 19) {
                    if (this.R8 == 3 && this.n7 != null) {
                        this.e9 = gl.M(18.0f);
                    } else {
                        this.e9 = 0.0f;
                    }
                }
                if (!this.Q5.O3() && this.Lb && !this.R1) {
                    if (this.G6) {
                        M = (gl.c3(this.X6, w2()) - gl.u) * 0.7f;
                    } else {
                        M = gl.M(50.0f);
                    }
                    if (this.Mb) {
                        f4 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f4 = 0.0f;
                    }
                    if (this.Mb) {
                        f5 = gl.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (fd2Var.l2) {
                        boolean z3 = this.Mb;
                        float f7 = fd2Var.L1;
                        if (!z3) {
                            f7 = 1.0f - f7;
                        }
                        f4 = (1.0f - getVideoTranscriptionProgress()) * f7 * M;
                        boolean z4 = this.Mb;
                        float f8 = fd2Var.L1;
                        if (!z4) {
                            f8 = 1.0f - f8;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f8 * gl.M(28.0f);
                    }
                    this.d9 -= f4;
                    this.e9 -= f5;
                    if (v2()) {
                        float compactRight = getCompactRight() - gl.M(32.0f);
                        this.d9 = gl.S1(Math.min(this.U0.w() + gl.M(8.0f), compactRight), Math.min(this.d9 + f4, compactRight), getVideoTranscriptionProgress());
                    }
                }
                this.S8 = true;
                if (this.R8 == 3) {
                    if (!this.y || z77.Q4(this.Q5.k)) {
                        U0(canvas, 1.0f);
                    }
                } else if (!wra.l0) {
                    float f9 = this.d9;
                    float f10 = this.e9;
                    float M6 = gl.M(32.0f) + f9;
                    float f11 = this.e9;
                    if (this.T8 == 5) {
                        f = 64.0f;
                    } else {
                        f = 32.0f;
                    }
                    RectF rectF = this.c4;
                    rectF.set(f9, f10, M6, f11 + gl.M(f));
                    if (rectF.right >= getMeasuredWidth()) {
                        this.S8 = false;
                        return;
                    }
                    int i2 = (int) ((1.0f - this.E.e) * 255.0f);
                    if (i2 != 255) {
                        float f12 = this.d9;
                        f2 = 32.0f;
                        z2 = false;
                        i = canvas.saveLayerAlpha(f12, this.e9, gl.M(32.0f) + f12, this.e9 + gl.M(64.0f), i2);
                    } else {
                        f2 = 32.0f;
                        z2 = false;
                        i = -1;
                    }
                    y();
                    String str = "paintChatActionBackground";
                    if (this.R8 == 4 && this.T8 == 5 && this.U8) {
                        Path path = this.Z8;
                        if (path == null) {
                            this.Z8 = new Path();
                        } else {
                            path.rewind();
                        }
                        Path path2 = this.a9;
                        if (path2 == null) {
                            this.a9 = new Path();
                        } else {
                            path2.rewind();
                        }
                        boolean z5 = z2;
                        if (this.b9 == null) {
                            float[] fArr = new float[8];
                            this.b9 = fArr;
                            f3 = 2.0f;
                            float M7 = gl.M(16.0f);
                            fArr[3] = M7;
                            fArr[2] = M7;
                            fArr[1] = M7;
                            fArr[z5 ? 1 : 0] = M7;
                        } else {
                            f3 = 2.0f;
                        }
                        if (this.c9 == null) {
                            this.c9 = r3;
                            float M8 = gl.M(16.0f);
                            float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                        }
                        RectF rectF2 = gl.P;
                        float f13 = this.d9;
                        rectF2.set(f13, this.e9, gl.M(f2) + f13, this.e9 + gl.M(f2));
                        Path path3 = this.Z8;
                        float[] fArr3 = this.b9;
                        Path.Direction direction = Path.Direction.CW;
                        path3.addRoundRect(rectF2, fArr3, direction);
                        rectF2.set(this.d9, this.e9 + gl.M(f2), this.d9 + gl.M(f2), this.e9 + gl.M(64.0f));
                        this.a9.addRoundRect(rectF2, this.c9, direction);
                        byte b = this.X8;
                        Path path4 = this.Z8;
                        if (b == 4) {
                            canvas.drawPath(path4, c2("paintChatActionBackgroundSelected"));
                            canvas.drawPath(this.a9, c2("paintChatActionBackground"));
                        } else {
                            canvas.drawPath(path4, c2("paintChatActionBackground"));
                            canvas.drawPath(this.a9, c2("paintChatActionBackgroundSelected"));
                        }
                    } else {
                        f3 = 2.0f;
                        float M9 = gl.M(16.0f);
                        float M10 = gl.M(16.0f);
                        if (this.U8) {
                            str = "paintChatActionBackgroundSelected";
                        }
                        canvas.drawRoundRect(rectF, M9, M10, c2(str));
                    }
                    if (i2()) {
                        canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), etb.h2);
                    }
                    byte b2 = this.R8;
                    if (b2 == 2) {
                        Drawable b22 = b2("drawableGoIcon");
                        tf0.t(b22, (this.d9 + gl.M(16.0f)) - (b22.getIntrinsicWidth() / f3), (this.e9 + gl.M(16.0f)) - (b22.getIntrinsicHeight() / f3));
                        b22.draw(canvas);
                    } else {
                        float f14 = this.d9;
                        if (b2 == 4) {
                            int M11 = (int) (f14 + gl.M(16.0f));
                            int M12 = (int) (this.e9 + gl.M(16.0f));
                            Drawable b23 = b2("drawableCloseIcon");
                            int intrinsicWidth = b23.getIntrinsicWidth() / 2;
                            int intrinsicHeight = b23.getIntrinsicHeight() / 2;
                            b23.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                            tf0.t(b23, this.d9 + gl.M(4.0f), this.e9 + gl.M(4.0f));
                            canvas.save();
                            canvas.scale(0.65f, 0.65f, b23.getBounds().centerX(), b23.getBounds().centerY());
                            b23.draw(canvas);
                            canvas.restore();
                            if (this.T8 == 5) {
                                Drawable b24 = b2("drawableMoreIcon");
                                int intrinsicWidth2 = b24.getIntrinsicWidth() / 2;
                                int intrinsicHeight2 = b24.getIntrinsicHeight() / 2;
                                b24.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                                tf0.t(b24, this.d9 + gl.M(4.0f), this.e9 + gl.M(34.0f));
                                b24.draw(canvas);
                            }
                        } else {
                            int M13 = (int) (f14 + gl.M(16.0f));
                            int M14 = (int) (this.e9 + gl.M(16.0f));
                            Drawable b25 = b2("drawableShareIcon");
                            int intrinsicWidth3 = b25.getIntrinsicWidth() / 2;
                            int intrinsicHeight3 = b25.getIntrinsicHeight() / 2;
                            b25.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                            tf0.t(b25, this.d9 + gl.M(4.0f), this.e9 + gl.M(4.0f));
                            b25.draw(canvas);
                        }
                    }
                    if (i != -1) {
                        canvas.restoreToCount(i);
                    }
                }
            }
        }
    }

    public final boolean x2() {
        z77 z77Var;
        int i;
        if (v2() && !this.F && (i = (z77Var = this.Q5).D) != 16 && i != 27 && !z77Var.g3() && !this.Q5.q4()) {
            z77 z77Var2 = this.Q5;
            if (z77Var2.G != null || z77Var2.Z0() != 0 || this.Q5.k.post) {
                r77 r77Var = this.M;
                if (r77Var == null || (r77Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void x3(float f, float f2, float f3, float f4) {
        ml mlVar = this.U0;
        mlVar.i0(f, f2, f3, f4);
        byte b = this.M1;
        if (b != 4 && b != 2) {
            return;
        }
        this.M3 = (int) (mlVar.L0 + gl.M(8.0f));
        int M = (int) (mlVar.M0 + gl.M(8.0f));
        this.N3 = M;
        int i = this.M3;
        int M2 = gl.M(24.0f) + this.N3;
        this.R0.p(i, M, gl.M(24.0f) + i, M2);
        this.K3 = (int) pp1.z(mlVar.N0, gl.M(48.0f), 2.0f, f);
        int z = (int) pp1.z(mlVar.O0, gl.M(48.0f), 2.0f, mlVar.M0);
        this.L3 = z;
        int i2 = this.K3;
        int i3 = this.L3;
        this.Q0.p(i2, z, gl.M(48.0f) + i2, gl.M(48.0f) + i3);
    }

    public final void y() {
        z(getX(), this.ob, getMeasuredWidth(), this.pb);
    }

    public final void y0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.y0(long, long):void");
    }

    public final void y1(Canvas canvas, Path path, float f, int i) {
        if (f <= 0.0f) {
            return;
        }
        RectF rectF = this.gd;
        path.computeBounds(rectF, false);
        float f2 = (0.25f * f) + 0.75f;
        canvas.save();
        canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
        this.hd.setColor(etb.p1(f * 0.2f, i));
        this.hd.setPathEffect(j96.c());
        canvas.drawPath(path, this.hd);
        canvas.restore();
    }

    public final boolean y2() {
        if (this.Q5 != null && this.L == null && !this.B5 && x2() && H2()) {
            return true;
        }
        return false;
    }

    public final void y3(defpackage.z77 r116, defpackage.u77 r117, boolean r118, boolean r119, boolean r120, boolean r121) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.y3(z77, u77, boolean, boolean, boolean, boolean):void");
    }

    public final void z(float f, float f2, int i, int i2) {
        atb atbVar = this.dc;
        int i3 = this.W;
        if (atbVar != null) {
            atbVar.c(f, f2 + i3 + this.g0 + this.i0, i, i2);
        } else {
            etb.q(f, f2 + i3 + this.g0 + this.i0, i, i2);
        }
    }

    public final void z0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = hq5.z().t(ud4.C(document));
        if (t != null) {
            y0(t[0], t[1]);
        } else {
            y0(this.Q5.H0, document.size);
        }
    }

    public final void z1(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, float f2, float f3, float f4, boolean z6, boolean z7) {
        float photoBottom;
        float f5;
        float f6;
        float f7;
        int M;
        int M2;
        int i;
        Drawable b2;
        Drawable drawable;
        int v0;
        float f8;
        z77 z77Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.M1 != 7 || ((z77Var = this.Q5) != null && z77Var.f4())) {
            photoBottom = getPhotoBottom() + this.w0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.O.i(this.vb.L1) + gl.M(this.K ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - gl.M(8.5f);
        z77 z77Var2 = this.Q5;
        float M4 = (z77Var2 == null || !z77Var2.M2()) ? 0.0f : gl.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            tl7 tl7Var = etb.E3;
            if (I3()) {
                if (this.Q5.O5()) {
                    f5 = 1.0f;
                    v0 = etb.v0(etb.Zc, this.dc);
                    int i2 = this.d7;
                    f8 = z5 ? 24.0f : 22.0f;
                    tl7Var.getClass();
                    f7 = 4.0f;
                    tf0.t(tl7Var, ((i2 - gl.M(f8)) - gl.M(12.0f)) + M4, (M3 - gl.M(12.0f)) + f2);
                    tl7Var.setAlpha((int) (this.k4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    v0 = etb.v0(etb.kd, this.dc);
                    int i3 = this.d7;
                    f8 = z5 ? 24.0f : 22.0f;
                    tl7Var.getClass();
                    tf0.t(tl7Var, ((i3 - gl.M(f8)) - gl.M(12.0f)) + M4, (M3 - gl.M(12.0f)) + f2);
                    tl7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                v0 = etb.v0(etb.Eb, this.dc);
                tl7Var.getClass();
                f6 = 18.5f;
                tf0.t(tl7Var, (this.d7 - gl.M(18.5f)) - gl.M(12.0f), ((f3 - gl.M(8.5f)) - gl.M(12.0f)) + f2);
                tl7Var.setAlpha((int) (f10 * 255.0f));
            }
            tl7Var.a(v0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, tl7Var.getBounds().centerX(), tl7Var.getBounds().centerY());
            }
            tl7Var.draw(canvas);
            tl7Var.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
            invalidate();
        } else {
            f5 = 1.0f;
            f6 = 18.5f;
            f7 = 4.0f;
        }
        if (z2) {
            if (I3()) {
                if (z6) {
                    canvas.save();
                }
                if (this.Q5.O5()) {
                    drawable = b2("drawableMsgStickerCheck");
                    if (z) {
                        if (z6) {
                            canvas.translate(gl.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        tf0.t(drawable, ((this.d7 - gl.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        tf0.t(drawable, ((this.d7 - gl.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.k4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * gl.M(4.8f), 0.0f);
                        }
                        tf0.t(etb.F3, (this.d7 - gl.M(z5 ? 28.3f : 26.3f)) - etb.F3.getIntrinsicWidth(), (M3 - etb.F3.getIntrinsicHeight()) + f2);
                    } else {
                        tf0.t(etb.F3, (this.d7 - gl.M(z5 ? 23.5f : 21.5f)) - etb.F3.getIntrinsicWidth(), (M3 - etb.F3.getIntrinsicHeight()) + f2);
                    }
                    etb.F3.setAlpha((int) (this.k4 * 255.0f * f10));
                    drawable = etb.F3;
                }
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, drawable.getBounds().centerX(), drawable.getBounds().centerY());
                }
                drawable.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                drawable.setAlpha(255);
            } else {
                if (z6) {
                    canvas.save();
                }
                if (z) {
                    if (z6) {
                        canvas.translate((f5 - f4) * gl.M(f7), 0.0f);
                    }
                    b2 = b2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    tf0.t(b2, ((this.d7 - gl.M(22.5f)) - b2.getIntrinsicWidth()) + M4, ((f3 - gl.M((this.G || this.F) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
                } else {
                    b2 = b2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    tf0.t(b2, ((this.d7 - gl.M(f6)) - b2.getIntrinsicWidth()) + M4, ((f3 - gl.M((this.G || this.F) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
                }
                b2.setAlpha((int) (f10 * 255.0f));
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, b2.getBounds().centerX(), b2.getBounds().centerY());
                }
                b2.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                b2.setAlpha(255);
            }
        }
        if (z) {
            if (I3()) {
                Drawable b22 = this.Q5.O5() ? b2("drawableMsgStickerHalfCheck") : etb.G3;
                tf0.t(b22, ((this.d7 - gl.M(z5 ? 23.5f : 21.5f)) - b22.getIntrinsicWidth()) + M4, (M3 - b22.getIntrinsicHeight()) + f2);
                b22.setAlpha((int) (this.k4 * 255.0f * f10));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, b22.getBounds().centerX(), b22.getBounds().centerY());
                }
                b22.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                b22.setAlpha(255);
            } else {
                Drawable b23 = b2(z7 ? "drawableMsgOutHalfCheckSelected" : "drawableMsgOutHalfCheck");
                tf0.t(b23, (this.d7 - gl.M(18.0f)) - b23.getIntrinsicWidth(), ((f3 - gl.M((this.G || this.F) ? 9.0f : 8.0f)) - b23.getIntrinsicHeight()) + f2);
                b23.setAlpha((int) (f10 * 255.0f));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, b23.getBounds().centerX(), b23.getBounds().centerY());
                }
                b23.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                b23.setAlpha(255);
            }
        }
        if (z4) {
            boolean I3 = I3();
            int i4 = this.d7;
            if (I3) {
                M = i4 - gl.M(34.5f);
                M2 = gl.M(26.5f);
            } else {
                M = i4 - gl.M(32.0f);
                if (!this.G && !this.F) {
                    f11 = 21.0f;
                }
                M2 = gl.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.c4;
            rectF.set((int) (M + M4), f12, gl.M(14.0f) + i, gl.M(14.0f) + f12);
            int alpha = etb.b2.getAlpha();
            etb.b2.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, gl.M(f5), gl.M(f5), etb.b2);
            etb.b2.setAlpha(alpha);
            tf0.t(etb.j4, gl.M(6.0f) + i, f12 + gl.M(2.0f));
            etb.j4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, etb.j4.getBounds().centerX(), etb.j4.getBounds().centerY());
            }
            etb.j4.draw(canvas);
            etb.j4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final boolean z2(z77 z77Var) {
        int i = z77.n1(this.Q5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.a6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - z77Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - z77Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public void z3(z77 z77Var, u77 u77Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.O0) {
            y3(z77Var, u77Var, z, z2, z3, z4);
            return;
        }
        this.R5 = z77Var;
        this.S5 = u77Var;
        this.U5 = z;
        this.T5 = z2;
        this.V5 = z3;
        this.W5 = z4;
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        sc2 sc2Var;
        if (this.Q5 != null) {
            Runnable runnable = this.Qc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Rc;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate(i, i2, i3, i4);
            if (this.b6 && getParent() != null) {
                ((View) getParent()).invalidate(((int) getX()) + i, ((int) getY()) + i2, ((int) getX()) + i3, ((int) getY()) + i4);
            }
            if (!this.jc || (sc2Var = this.fb) == null) {
                return;
            }
            sc2Var.d();
        }
    }

    public void setBackgroundTopY(int i) {
        int i2;
        int i3;
        y67 y67Var = this.L6;
        int i4 = this.L0;
        int i5 = this.M0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = gl.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.N0;
                y67Var.p((int) (i + f), i3, i2, (int) f, this.qb, this.rb, this.F, (this.G && this.vb.A0 == 1.0f) ? false : true);
                y67Var.u = j2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.N0;
        y67Var.p((int) (i + f2), i3, i2, (int) f2, this.qb, this.rb, this.F, (this.G && this.vb.A0 == 1.0f) ? false : true);
        y67Var.u = j2();
    }

    public yc2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
