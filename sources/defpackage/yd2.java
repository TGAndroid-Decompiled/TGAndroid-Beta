package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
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
import android.text.style.ForegroundColorSpan;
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
public class yd2 extends rg0 implements m9a, ku5, mt3, xyb, tw7, nb4, mr5, f16 {
    public static final float[] ve = new float[8];
    public static TextPaint we;
    public static TextPaint xe;
    public static TextPaint ye;
    public int A0;
    public long A1;
    public int A2;
    public StaticLayout A3;
    public final ArrayList A4;
    public int A5;
    public boolean A6;
    public int A7;
    public tx9 A8;
    public boolean A9;
    public String Aa;
    public final fe2 Ab;
    public boolean Ac;
    public float Ad;
    public boolean B0;
    public boolean B1;
    public int B2;
    public io B3;
    public ci6 B4;
    public boolean B5;
    public boolean B6;
    public int B7;
    public dxb B8;
    public boolean B9;
    public TLRPC.User Ba;
    public boolean Bb;
    public Drawable Bc;
    public int Bd;
    public boolean C0;
    public boolean C1;
    public int C2;
    public io C3;
    public ArrayList C4;
    public String C5;
    public int C6;
    public boolean C7;
    public dxb C8;
    public boolean C9;
    public TLRPC.Chat Ca;
    public boolean Cb;
    public Paint Cc;
    public int Cd;
    public final Rect D0;
    public byte D1;
    public int D2;
    public StaticLayout D3;
    public CharacterStyle D4;
    public TLRPC.Message D5;
    public float D6;
    public final Rect D7;
    public int D8;
    public float D9;
    public TLRPC.FileLocation Da;
    public boolean Db;
    private final Path Dc;
    public int Dd;
    public boolean E;
    public int E0;
    public float E1;
    public boolean E2;
    public long E3;
    private Path E4;
    public boolean E5;
    public long E6;
    public boolean E7;
    public int E8;
    public float E9;
    public String Ea;
    public final gn Eb;
    public boolean Ec;
    public dc7 Ed;
    public boolean F;
    public int F0;
    public boolean F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public int F5;
    public boolean F6;
    public final ImageReceiver F7;
    public gp8 F8;
    public StaticLayout F9;
    public Object Fa;
    public b64 Fb;
    public float Fc;
    public boolean Fd;
    public boolean G;
    public int G0;
    public byte G1;
    public boolean G2;
    public dxb G3;
    public final md2 G4;
    public int G5;
    public boolean G6;
    public final ad0 G7;
    public boolean G8;
    public int G9;
    public long Ga;
    public boolean Gb;
    public float Gc;
    public boolean Gd;
    public boolean H;
    public int H0;
    public float H1;
    public b61 H2;
    public dxb H3;
    public final t9a H4;
    public boolean H5;
    public boolean H6;
    public boolean H7;
    public boolean H8;
    private Path H9;
    public String Ha;
    public final ld2 Hb;
    public sd2 Hc;
    public long Hd;
    public boolean I;
    public int I0;
    public int I1;
    public int I2;
    public dxb I3;
    public final w7 I4;
    public boolean I5;
    public boolean I6;
    public boolean I7;
    public boolean I8;
    public final StaticLayout[] I9;
    public om Ia;
    public int Ib;
    public sd2 Ic;
    public long Id;
    public boolean J;
    public boolean J0;
    public int J1;
    public final Drawable[] J2;
    public boolean J3;
    public int J4;
    public float J5;
    public boolean J6;
    public boolean J7;
    public boolean J8;
    public int J9;
    public om Ja;
    public int Jb;
    public CharSequence Jc;
    public long Jd;
    public ac7 K;
    public boolean K0;
    public long K1;
    public final vd2[] K2;
    public boolean K3;
    public int K4;
    public boolean K5;
    public boolean K6;
    public final ImageReceiver K7;
    public int K8;
    public boolean K9;
    public TLRPC.User Ka;
    public float Kb;
    public boolean Kc;
    public final RectF Kd;
    public xb7 L;
    public int L0;
    public long L1;
    public final int[] L2;
    public boolean L3;
    public boolean L4;
    public final ArrayList L5;
    public boolean L6;
    public int L7;
    public int L8;
    public float L9;
    public TLRPC.User La;
    public boolean Lb;
    public boolean Lc;
    public final RectF Ld;
    public boolean M;
    public int M0;
    public byte M1;
    public final RectF M2;
    public boolean M3;
    public fd2 M4;
    public jd2 M5;
    public int M6;
    public Drawable[] M7;
    public int M8;
    public int M9;
    public TLRPC.Chat Ma;
    public ValueAnimator Mb;
    public int Mc;
    public boolean Md;
    public final wja N;
    public float N0;
    public TLRPC.Document N1;
    public final int[] N2;
    public int N3;
    public gd2 N4;
    public int N5;
    public xd2 N6;
    public int[] N7;
    public final Rect N8;
    public int N9;
    public String Na;
    public byte Nb;
    public sd2 Nc;
    public final RectF Nd;
    public final wf9 O;
    public boolean O0;
    public boolean O1;
    public float O2;
    public int O3;
    public StaticLayout O4;
    public boolean O5;
    public int O6;
    public Drawable O7;
    public final RectF O8;
    public final float[] O9;
    public String Oa;
    public final ld2 Ob;
    public Drawable Oc;
    public boolean Od;
    public final g45 P;
    public boolean P0;
    public ue3 P1;
    public SpannableStringBuilder P2;
    public int P3;
    public double P4;
    public boolean P5;
    public boolean P6;
    public Drawable P7;
    private final Path P8;
    public float P9;
    public boolean Pa;
    public final SparseArray Pb;
    public final AtomicReference Pc;
    public dxb Pd;
    public final i45 Q;
    public final RadialProgress2 Q0;
    public int Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public int Q5;
    public eb7 Q6;
    public int Q7;
    public final float[] Q8;
    public float Q9;
    public boolean Qa;
    public boolean Qb;
    public long Qc;
    public cd9 Qd;
    public boolean R;
    public final RadialProgress2 R0;
    public boolean R1;
    public boolean R2;
    public int R3;
    public int R4;
    public d1b R5;
    public eb7 R6;
    public boolean R7;
    public gn R8;
    public StaticLayout R9;
    public boolean Ra;
    public boolean Rb;
    public int Rc;
    public int Rd;
    public long S;
    public boolean S0;
    public boolean S1;
    public long S2;
    public boolean S3;
    public final ArrayList S4;
    public boolean S5;
    public int S6;
    public boolean S7;
    public kd6 S8;
    public int S9;
    public xm Sa;
    public float Sb;
    public int Sc;
    public Paint Sd;
    public dxb T;
    public final int[] T0;
    public boolean T1;
    public boolean T2;
    public boolean T3;
    public final ArrayList T4;
    public fc7 T5;
    public int T6;
    public boolean T7;
    public ci6 T8;
    public int T9;
    public xm Ta;
    public float Tb;
    public int Tc;
    public Paint Td;
    public kd6 U;
    public final hm U0;
    public boolean U1;
    public boolean U2;
    public boolean U3;
    public float U4;
    public fc7 U5;
    public int U6;
    public CheckBoxBase U7;
    public ArrayList U8;
    public int U9;
    public xm Ua;
    public float Ub;
    public int Uc;
    public final b61 Ud;
    public CornerPathEffect V;
    public final ImageReceiver V0;
    public boolean V1;
    public int V2;
    public int V3;
    public int V4;
    public ac7 V5;
    public int V6;
    public StaticLayout V7;
    public boolean V8;
    public int V9;
    public xm Va;
    public float Vb;
    public float Vc;
    public float Vd;
    public int W;
    public ColorMatrixColorFilter W0;
    public int W1;
    public nd2 W2;
    public int W3;
    public int W4;
    public boolean W5;
    public int W6;
    public StaticLayout W7;
    public byte W8;
    public CharSequence W9;
    public xm Wa;
    public long Wb;
    public float Wc;
    public Paint Wd;
    public final ad0 X0;
    public int X1;
    public int X2;
    public int X3;
    public float X4;
    public boolean X5;
    public boolean X6;
    public final AtomicReference X7;
    public boolean X8;
    public boolean X9;
    public b61 Xa;
    public float Xb;
    public x50 Xc;
    public Paint Xd;
    public be2 Y0;
    public int Y1;
    public tx9 Y2;
    public int Y3;
    public boolean Y4;
    public boolean Y5;
    public vkc Y6;
    public final ImageReceiver Y7;
    public byte Y8;
    public boolean Y9;
    public b61 Ya;
    public float Yb;
    public xcd Yc;
    public float Yd;
    public zc1 Z0;
    public int Z1;
    public boolean Z2;
    public byte Z3;
    public boolean Z4;
    public boolean Z5;
    public vkc Z6;
    public int Z7;
    public boolean Z8;
    public Paint Z9;
    public b61 Za;
    public boolean Zb;
    public boolean Zc;
    public int Zd;
    public long a0;
    public Paint a1;
    public int a2;
    public boolean a3;
    public int a4;
    public boolean a5;
    public dk5 a6;
    public int a7;
    public int a8;
    public boolean a9;
    Path aa;
    public float ab;
    public float ac;
    public boolean ad;
    public dc7 ae;
    public dxb b0;
    public cd9 b1;
    public int b2;
    public int b3;
    public boolean b4;
    public boolean b5;
    public AnimatorSet b6;
    public boolean b7;
    public float b8;
    public boolean b9;
    private Path ba;
    public float bb;
    public float bc;
    public lq7 bd;
    public float be;
    public kd6 c0;
    public Paint c1;
    public int c2;
    public tx9 c3;
    public boolean c4;
    public boolean c5;
    public final int c6;
    public boolean c7;
    public int c8;
    public byte c9;
    public final float[] ca;
    public tx9 cb;
    public float cc;
    public boolean cd;
    public float ce;
    public CornerPathEffect d0;
    public Paint d1;
    public float d2;
    public int d3;
    public boolean d4;
    public boolean d5;
    public final int d6;
    public boolean d7;
    public int d8;
    public boolean d9;
    public d1b da;
    private Path db;
    public int dc;
    public final hd2 dd;
    public final qy1 de;
    public boolean e;
    public int e0;
    public Paint e1;
    public float e2;
    public tx9 e3;
    public final RectF e4;
    public boolean e5;
    public boolean e6;
    public float e7;
    public int e8;
    private Path e9;
    public float ea;
    public final RectF eb;
    public boolean ec;
    public Runnable ed;
    public RectF ee;
    public boolean f;
    public dbc f0;
    public nfb f1;
    public int f2;
    public boolean f3;
    public final RectF f4;
    public boolean f5;
    public int f6;
    public int f7;
    public int f8;
    private Path f9;
    public float fa;
    public final RectF fb;
    public final db7 fc;
    public Runnable fd;
    private final Path fe;
    public int g0;
    public boolean g1;
    public StaticLayout g2;
    public final fz9 g3;
    public TLObject g4;
    public int g5;
    public byte[] g6;
    public int g7;
    public int g8;
    public float[] g9;
    public float ga;
    public int gb;
    public jsc gc;
    public int gd;
    public ColorFilter[] ge;
    public int h;
    public rrb h0;
    public float h1;
    public StaticLayout h2;
    public StaticLayout h3;
    public TLRPC.PhotoSize h4;
    public float h5;
    public byte[] h6;
    public boolean h7;
    public boolean h8;
    public float[] h9;
    public float ha;
    public float hb;
    public od2 hc;
    public int hd;
    public int[] he;
    public int i0;
    public float i1;
    public float i2;
    public int i3;
    public TLRPC.PhotoSize i4;
    public boolean i5;
    public boolean i6;
    public int i7;
    public boolean i8;
    public float i9;
    public c1b ia;
    public float ib;
    public k0c ic;
    public boolean id;
    public Paint ie;
    public long j0;
    public boolean j1;
    public float j2;
    public int j3;
    public BitmapDrawable j4;
    public boolean j5;
    public boolean j6;
    public int j7;
    public boolean j8;
    public float j9;
    public Integer ja;
    public int jb;
    public final boolean jc;
    public float jd;
    public boolean je;
    public int k0;
    public boolean k1;
    public float k2;
    public boolean k3;
    public String k4;
    public float k5;
    public boolean k6;
    public CheckBoxBase[] k7;
    public boolean k8;
    public float k9;
    private Path ka;
    public rd2 kb;
    public final b57 kc;
    public Paint kd;
    public boolean ke;
    public b61 l0;
    public CheckBoxBase l1;
    public float l2;
    public de2 l3;
    public String l4;
    public int l5;
    public boolean l6;
    public kw5 l7;
    public boolean l8;
    public float l9;
    public float[] la;
    public final wa7 lb;
    public final ArrayList lc;
    public Drawable ld;
    public boolean le;
    public om m0;
    public CheckBoxBase m1;
    public boolean m2;
    public int m3;
    public boolean m4;
    public TLRPC.Poll m5;
    public boolean m6;
    public ci6 m7;
    public gn m8;
    public StaticLayout m9;
    public final float ma;
    public int mb;
    public final Stack mc;
    public boolean md;
    public final RectF me;
    public da4 n;
    public boolean n0;
    public boolean n1;
    public b61 n2;
    public int n3;
    public float n4;
    public ArrayList n5;
    public boolean n6;
    public float n7;
    public float n8;
    public int n9;
    public float na;
    public int nb;
    private final Path nc;
    public urb nd;
    public boolean ne;
    public int o0;
    public boolean o1;
    public StaticLayout o2;
    public int o3;
    public float o4;
    public int o5;
    public boolean o6;
    public long o7;
    public float o8;
    public boolean o9;
    public float oa;
    public int ob;
    public vj2 oc;
    public int od;
    public float oe;
    public int p0;
    public float p1;
    public StaticLayout p2;
    public dc7 p3;
    public long p4;
    public v5c p5;
    public boolean p6;
    public ImageReceiver[] p7;
    public TLRPC.PhotoSize p8;
    public boolean p9;
    public StaticLayout pa;
    public int pb;
    public final hd2 pc;
    public sd2 pd;
    public float pe;
    public int q0;
    public long q1;
    public StaticLayout q2;
    public dc7 q3;
    public long q4;
    public gn q5;
    public boolean q6;
    public ad0[] q7;
    public int q8;
    public boolean q9;
    public int qa;
    public int qb;
    public final hd2 qc;
    public StaticLayout qd;
    public int qe;
    public boolean r;
    public int r0;
    public int r1;
    public StaticLayout r2;
    public mc9 r3;
    public boolean r4;
    public int r5;
    public boolean r6;
    public boolean[] r7;
    public Drawable r8;
    public StaticLayout r9;
    public String ra;
    public float rb;
    public long rc;
    public String rd;
    public int re;
    public vk1 s;
    public ae2 s0;
    public pd0 s1;
    public float s2;
    public CharSequence s3;
    public boolean s4;
    public int s5;
    public boolean s6;
    public StaticLayout s7;
    public yl9 s8;
    public final RectF s9;
    public d1b sa;
    public boolean sb;
    public float sc;
    public kd6 sd;
    public float se;
    public ce2 t0;
    public gp2 t1;
    public float t2;
    public dc7 t3;
    public bn t4;
    public boolean t5;
    public boolean t6;
    public qn t7;
    public yl9 t8;
    public b61 t9;
    private Path ta;
    public float tb;
    public float tc;
    private final Path td;
    public final gn te;
    public int u0;
    public qs4 u1;
    public boolean u2;
    public int u3;
    public vd6 u4;
    public boolean u5;
    public boolean u6;
    public boolean u7;
    public yl9 u8;
    public RectF u9;
    public final float[] ua;
    public int ub;
    public eb7[] uc;
    public final RectF ud;
    public TL_stars.StarGift ue;
    public int v0;
    public boolean v1;
    public RectF v2;
    public float v3;
    public cc7 v4;
    public float v5;
    public boolean v6;
    public int v7;
    public yl9 v8;
    public sn0 v9;
    public StaticLayout va;
    public int vb;
    public boolean vc;
    public Paint vd;
    public final vk9 w;
    public int w0;
    public boolean w1;
    public zd2 w2;
    public float w3;
    public int w4;
    public int w5;
    public long w6;
    public int w7;
    public yl9 w8;
    public int w9;
    public int wa;
    public int wb;
    public boolean wc;
    private final Path wd;
    public boolean x;
    public int x0;
    public boolean x1;
    public ee2 x2;
    public int x3;
    public final rd6 x4;
    public float x5;
    public boolean x6;
    public boolean x7;
    public boolean x8;
    public float x9;
    public String xa;
    public boolean xb;
    public int xc;
    public float xd;
    public final mn0 y;
    public int y0;
    public boolean y1;
    public byte y2;
    public int y3;
    public int y4;
    public float y5;
    public boolean y6;
    public int y7;
    public qbb y8;
    public float y9;
    public StaticLayout ya;
    public final boolean yb;
    public float yc;
    public float yd;
    public int z0;
    public boolean z1;
    public CharSequence z2;
    public int z3;
    public final ArrayList z4;
    public int z5;
    public boolean z6;
    public int z7;
    public int z8;
    public float z9;
    public int za;
    public float zb;
    public float zc;
    public float zd;

    public yd2(Context context, int i, boolean z, b57 b57Var, k0c k0cVar) {
        super(context);
        boolean z2;
        this.f = true;
        this.w = new vk9((byte) 2);
        a73 a73Var = a73.h;
        this.y = new mn0(0, this, a73Var, 380L, false);
        wja wjaVar = new wja(null);
        this.N = wjaVar;
        this.O = new wf9(this, wjaVar);
        this.P = new g45(this);
        this.Q = new i45(this);
        this.D0 = new Rect();
        this.H0 = -1;
        this.I0 = -1;
        this.T0 = new int[4];
        this.J2 = new Drawable[2];
        this.K2 = new vd2[2];
        this.L2 = new int[2];
        this.M2 = new RectF();
        this.N2 = new int[]{16842910, 16842919};
        this.m3 = -1;
        this.n3 = -1;
        this.e4 = new RectF();
        this.f4 = new RectF();
        this.n4 = 1.0f;
        this.o4 = 1.0f;
        this.w4 = -1;
        this.x4 = new rd6(this);
        this.z4 = new ArrayList();
        this.A4 = new ArrayList();
        this.E4 = new Path();
        this.S4 = new ArrayList();
        this.T4 = new ArrayList();
        this.V4 = -1;
        this.W4 = -1;
        this.Y4 = true;
        this.L5 = new ArrayList();
        this.f6 = -1;
        this.G6 = true;
        this.L6 = true;
        this.M6 = 511;
        this.g7 = 100;
        this.D7 = new Rect();
        this.X7 = new AtomicReference();
        this.N8 = new Rect();
        this.O8 = new RectF();
        this.P8 = new Path();
        this.Q8 = new float[8];
        this.s9 = new RectF();
        this.I9 = new StaticLayout[2];
        this.O9 = new float[2];
        this.X9 = true;
        this.ba = new Path();
        this.ca = new float[8];
        this.ma = 1.0f;
        this.ta = new Path();
        this.ua = new float[8];
        this.eb = new RectF();
        this.fb = new RectF();
        if (Build.VERSION.SDK_INT == 28) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.yb = z2;
        this.zb = 1.0f;
        this.Ab = new fe2(this);
        this.Eb = new gn(200L, this, a73.g);
        this.Hb = new ld2(this, (byte) 0);
        this.Ob = new ld2(this, (byte) 1);
        this.Pb = new SparseArray();
        this.dc = -1;
        this.fc = new db7();
        this.lc = new ArrayList();
        this.mc = new Stack();
        this.nc = new Path();
        this.pc = new hd2(this, (byte) 11);
        this.qc = new hd2(this, (byte) 2);
        this.xc = -1;
        this.Ac = false;
        this.Dc = new Path();
        this.Pc = new AtomicReference();
        this.Qc = -1L;
        this.cd = false;
        this.dd = new hd2(this, (byte) 0);
        this.md = true;
        this.td = new Path();
        this.ud = new RectF();
        this.wd = new Path();
        this.Dd = -1;
        this.Kd = new RectF();
        this.Ld = new RectF();
        this.Nd = new RectF();
        this.Ud = new b61(this);
        this.Yd = 1.0f;
        this.de = new qy1(Float.class, "animationOffsetX", (byte) 1);
        this.fe = new Path();
        this.me = new RectF();
        this.te = new gn(this, 0L, 240L, a73Var);
        this.d6 = i;
        this.ic = k0cVar;
        wjaVar.b = k0cVar;
        this.jc = z;
        this.kc = b57Var;
        if (b57Var == null) {
            this.kc = new b57(context, (byte) 21);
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
        this.lb = drawable;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.F7 = imageReceiver;
        imageReceiver.z1 = true;
        imageReceiver.o0(bm.M(21.0f));
        this.G7 = new ad0((k0c) null);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.Y7 = imageReceiver2;
        imageReceiver2.z1 = true;
        imageReceiver2.o0(bm.M(4.0f));
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.K7 = imageReceiver3;
        imageReceiver3.z1 = true;
        imageReceiver3.o0(bm.M(26.1f));
        this.c6 = ot3.q(i).k();
        this.X0 = new ad0((k0c) null);
        hm hmVar = new hm(this, this, (byte) 3);
        this.U0 = hmVar;
        hmVar.z1 = true;
        hmVar.m0 = true;
        hmVar.h1 = this;
        ImageReceiver imageReceiver4 = new ImageReceiver(this);
        this.V0 = imageReceiver4;
        imageReceiver4.z1 = true;
        imageReceiver4.m0 = true;
        this.Q0 = new RadialProgress2(this, k0cVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, k0cVar);
        this.R0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(bm.M(15.0f));
        md2 md2Var = new md2(this, this);
        this.G4 = md2Var;
        md2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        gn gnVar = new gn(125L, 600L, a73Var);
        obj.v = gnVar;
        obj.w = 1.0f;
        gn gnVar2 = new gn(150L, a73.f);
        obj.B = gnVar2;
        obj.J = false;
        if (t9a.N == null) {
            t9a.N = new Paint(1);
            t9a.O = new Paint(1);
            Paint paint = t9a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            t9a.O.setStyle(style);
        }
        this.H4 = obj;
        obj.k = this;
        obj.n = this;
        gnVar2.a = this;
        gnVar.a = this;
        this.I4 = new w7(this, (byte) 1);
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
        drawable2.n = k0cVar;
        drawable2.j = this;
        this.g3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static StaticLayout L1(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3, int i4) {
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
        return gcb.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, bm.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static int N1(xb7 xb7Var) {
        int i = 0;
        if (xb7Var != null) {
            if ((xb7Var.l & 2) == 0) {
                i = bm.M(4.0f);
            }
            if ((xb7Var.l & 1) == 0) {
                return bm.M(4.0f) + i;
            }
        }
        return i;
    }

    public static int O1(StaticLayout staticLayout) {
        if (staticLayout.getLineCount() <= 0) {
            return 0;
        }
        return (int) Math.ceil(staticLayout.getLineWidth(0));
    }

    public static boolean O2(sd2 sd2Var, float f, float f2) {
        RectF rectF = sd2Var.d;
        if (f >= rectF.left - bm.M(6.0f) && f <= rectF.right + bm.M(6.0f) && f2 >= rectF.top - bm.M(4.0f) && f2 <= rectF.bottom + bm.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static void Q3(nd2 nd2Var, dc7 dc7Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (dc7Var != null) {
            ArrayList arrayList = dc7Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    nd2Var.f(((cc7) arrayList.get(0)).e, z);
                    return;
                }
                nd2Var.b = p0c.i2;
                CharSequence charSequence = dc7Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = bm.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = nd2Var.b;
                if (textPaint == null) {
                    textPaint = nd2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                nd2Var.f(staticLayout, z);
                return;
            }
        }
        nd2Var.f(null, z);
    }

    public static android.graphics.PointF U1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.U1(int, int, int, int):android.graphics.PointF");
    }

    public static void Z0(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((bm.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static boolean Z2(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static int[] c2(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        gzb gzbVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof alc) && (gzbVar = ((alc) characterStyle).a) != null && (messageEntity = gzbVar.d) != null) {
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

    public static String c4(fc7 fc7Var, fc7 fc7Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!fc7Var.w1 && !fc7Var.A4() && !fc7.k4(fc7Var.k) && !fc7.n5(fc7Var.k)) {
            if (!fc7Var.r1 || fc7Var.k.date != 2147483646) {
                if (fc7Var.V != 0) {
                    return wi6.T(fc7Var.V) + ", " + wi6.D0().o0().format(fc7Var.V * 1000);
                } else if (fc7Var.k2) {
                    return wi6.T(fc7Var2.k.date) + ", " + wi6.D0().o0().format(fc7Var2.k.date * 1000);
                } else if (z) {
                    if (pk7.u1(fc7Var.K1).n4.m0.f) {
                        if (i == 0 && fc7Var.i3()) {
                            i = ConnectionsManager.getInstance(fc7Var.K1).getCurrentTime();
                        }
                        return wi6.L(i);
                    }
                    return wi6.M0(2131751166, null) + " " + wi6.D0().o0().format(fc7Var2.k.date * 1000);
                } else if (fc7Var.o2 && (messageFwdHeader = (message = fc7Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(fc7.r1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = fc7Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return wi6.O(i2);
                } else {
                    return wi6.D0().o0().format(fc7Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static SpannableStringBuilder d4(CharSequence charSequence) {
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

    public static boolean g3() {
        return nf6.e(2);
    }

    private long getAuthorBotVerificationId() {
        fc7 fc7Var;
        TLRPC.User user = this.Ba;
        if (user != null) {
            return qi3.c(user);
        }
        if (this.Ca != null && (fc7Var = this.T5) != null && fc7.E0(fc7Var.k) != 1271266957 && this.Ca.signature_profiles) {
            long n = qi3.n(this.T5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.d6;
            if (i >= 0) {
                TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(n));
                if (Z1 != null) {
                    return qi3.c(Z1);
                }
            } else {
                TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    return qi3.c(M0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.Ba;
        if (user != null) {
            return moc.r(user);
        }
        TLRPC.Chat chat = this.Ca;
        fc7 fc7Var = this.T5;
        if (chat != null) {
            if (fc7Var != null && fc7.E0(fc7Var.k) != 1271266957 && this.Ca.signature_profiles) {
                long n = qi3.n(this.T5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.d6;
                if (i >= 0) {
                    TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(n));
                    if (Z1 != null) {
                        return moc.r(Z1);
                    }
                } else {
                    TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-n));
                    if (M0 != null) {
                        return M0.title;
                    }
                }
            }
            return this.Ca.title;
        } else if (fc7Var != null && fc7Var.A4()) {
            return this.T5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        fc7 fc7Var;
        TLRPC.User user = this.Ba;
        if (user != null) {
            Long i = moc.i(user);
            TLRPC.User user2 = this.Ba;
            if (i != null) {
                TLRPC.EmojiStatus emojiStatus = user2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ha = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return i;
            } else if (user2.premium) {
                return a.b.getDrawable(2131232321).mutate();
            } else {
                return null;
            }
        } else if (this.Ca != null && (fc7Var = this.T5) != null && fc7.E0(fc7Var.k) != 1271266957 && this.Ca.signature_profiles) {
            long n = qi3.n(this.T5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.d6;
            if (i2 >= 0) {
                TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(n));
                if (Z1 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = Z1.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Ha = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return moc.i(Z1);
            }
            TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ha = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(qi3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (B2()) {
            return bm.M(24.0f);
        }
        if (X3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return bm.M(f);
    }

    private static TextPaint getCompactAdminPaint() {
        TextPaint textPaint = ye;
        if (textPaint == null) {
            textPaint = new TextPaint(p0c.O2);
            ye = textPaint;
        }
        textPaint.setTypeface(p0c.O2.getTypeface());
        ye.setTextSize(p0c.O2.getTextSize() - bm.M(1.5f));
        return ye;
    }

    private float getCompactAfterTextTimeX() {
        int M;
        int compactLeft = getCompactLeft();
        if (this.h7) {
            M = 0;
        } else {
            M = this.T5.v2 + bm.M(6.0f);
        }
        return compactLeft + M;
    }

    private float getCompactAfterTextTimeY() {
        int lineBaseline;
        ArrayList arrayList = this.T5.C2;
        cc7 cc7Var = (cc7) o40.h(1, arrayList);
        StaticLayout staticLayout = cc7Var.e;
        if (staticLayout != null && staticLayout.getLineCount() != 0 && this.R9.getLineCount() != 0) {
            int lineCount = cc7Var.e.getLineCount() - 1;
            fe2 fe2Var = this.Ab;
            float r = cc7Var.r(arrayList, fe2Var) + this.u0 + cc7Var.f + fe2Var.k0;
            boolean z = this.h7;
            StaticLayout staticLayout2 = cc7Var.e;
            if (z) {
                lineBaseline = bm.M(2.0f) + staticLayout2.getLineBottom(lineCount);
            } else {
                lineBaseline = staticLayout2.getLineBaseline(lineCount) - this.R9.getLineBaseline(0);
            }
            return r + lineBaseline;
        }
        return (this.j7 - bm.M(7.5f)) - this.R9.getHeight();
    }

    private int getCompactHeaderColor() {
        return p0c.u0(p0c.z6, this.ic);
    }

    private static int getCompactHeaderTextShrink() {
        return bm.M(1.0f);
    }

    private int getCompactInShift() {
        if (B2()) {
            return (((getCompactAvatarColumnWidth() + (bm.M(16.0f) - Math.round(bm.O(0.75f)))) + getCompactWideInset()) - bm.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameLift() {
        if (m2()) {
            return bm.M(2.0f);
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (G2() && (i = this.S9) > 0) {
            return bm.M(6.0f) + i + getCompactPaidShift();
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.C9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Ga != 0) {
            compactLeft += bm.M(20.0f);
        }
        if (this.m9 != null) {
            compactLeft += this.n9;
        }
        if (this.Fa != null && this.W6 <= 0) {
            compactLeft += bm.M(1.0f) + (bm.M(20.0f) - bm.M(2.0f));
        }
        if (this.r9 != null) {
            int i = 0;
            float lineWidth = this.r9.getLineWidth(0) + bm.M(8.0f);
            if (k2()) {
                i = bm.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + bm.M(6.0f) + getCompactPaidShift();
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.I) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = ((bm.M(f) + this.Mc) - getCompactNameLift()) + this.Ab.k0;
        StaticLayout staticLayout = this.m9;
        if (staticLayout != null && this.R9 != null && staticLayout.getLineCount() > 0 && this.R9.getLineCount() > 0) {
            M += this.m9.getLineBaseline(0) - this.R9.getLineBaseline(0);
        }
        ac7 ac7Var = this.K;
        if (ac7Var != null) {
            zb7 zb7Var = ac7Var.m;
            if (zb7Var.j) {
                return (zb7Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactPaidShift() {
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7.E0(fc7Var.k) < 0 && getStarsPrice() > 0) {
            return bm.M(2.0f);
        }
        return 0;
    }

    private int getCompactReactionsTrimDp() {
        if (B2() && this.T5 != null && this.K == null && !this.O.p && !this.C7) {
            return 1;
        }
        return 0;
    }

    private int getCompactSideButtonColumn() {
        fc7 fc7Var;
        if (this.Qb && this.W8 != 0 && (fc7Var = this.T5) != null && fc7Var.d5()) {
            return bm.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (B2()) {
            return bm.M(71.0f) * this.e7;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.d7) {
            return bm.M(71.0f);
        }
        return 0;
    }

    private float getCompactTextRight() {
        float left;
        if (this.K != null && this.L != null) {
            float compactContentWidth = getCompactContentWidth() + getCompactLeft();
            if (A2()) {
                left = this.pe;
            } else {
                left = getLeft();
            }
            return compactContentWidth - left;
        }
        return getCompactRight();
    }

    private int getCompactWideInset() {
        if (B2()) {
            return this.T5.B0();
        }
        return 0;
    }

    private jw1 getDraftMessageMeasureController() {
        rd2 rd2Var = this.kb;
        if (rd2Var != null) {
            return rd2Var.Y();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.W0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            bm.p2(colorMatrix, 0.9f);
            bm.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.W0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private gp2 getForwardVerifiedSpan() {
        gp2 gp2Var = this.t1;
        if (gp2Var == null) {
            jp2 jp2Var = new jp2(getContext().getResources().getDrawable(2131232830).mutate(), getContext().getResources().getDrawable(2131232831).mutate());
            jp2Var.x = true;
            gp2Var = new gp2(0, jp2Var);
            this.t1 = gp2Var;
            gp2Var.d = false;
        }
        ((jp2) gp2Var.c).b.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.u9, this.ic), PorterDuff.Mode.MULTIPLY));
        this.t1.c((int) (p0c.R2.getTextSize() * 0.95f));
        return this.t1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.t1) {
            parentWidth = this.L0;
        }
        if (!bm.E && bm.S1()) {
            if (!bm.R1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - bm.o1(parentWidth, 0, 0);
            }
            return parentWidth;
        }
        return parentWidth;
    }

    private int getNameAvatarCompactSize() {
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.X2()) {
            return 20;
        }
        return 16;
    }

    private float getNameAvatarOffset() {
        float f;
        if (C2()) {
            f = getNameAvatarCompactSize() + 5;
        } else {
            f = 32.33f;
        }
        return bm.M(f);
    }

    private int getNameHeight() {
        int i;
        fc7 fc7Var;
        if (this.C9 && !C2()) {
            if (this.r9 == null) {
                return bm.M(31.0f);
            }
            return bm.M(37.66f);
        }
        if (B2() && (fc7Var = this.T5) != null && fc7Var.V2()) {
            i = bm.M(2.0f);
        } else {
            i = 0;
        }
        return ((int) (p0c.Q2.getTextSize() + bm.M(5.0f))) + i;
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        fe2 fe2Var = this.Ab;
        boolean z = fe2Var.Q2;
        boolean z2 = this.C9;
        float f3 = 0.0f;
        if (z) {
            f = bm.X1(!z2, z2, fe2Var.L1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = p0c.Q2.getTextSize() + bm.M(5.0f);
        if (this.r9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = bm.M(f2);
        if (!C2()) {
            f3 = f;
        }
        return bm.V1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        ac7 ac7Var = this.K;
        if (ac7Var != null && !ac7Var.d.isEmpty() && (messageReplies = ((fc7) this.K.d.get(0)).k.replies) != null) {
            return messageReplies.recent_repliers;
        }
        TLRPC.MessageReplies messageReplies2 = this.T5.k.replies;
        if (messageReplies2 != null) {
            return messageReplies2.recent_repliers;
        }
        return null;
    }

    private int getSelectionOverlayColor() {
        int i;
        k0c k0cVar = this.ic;
        if (k0cVar == null) {
            return 0;
        }
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.X3()) {
            i = p0c.Jc;
        } else {
            i = p0c.ma;
        }
        return k0cVar.h(i);
    }

    private int[] getSpokenWords() {
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.k != null && fc7Var.d5() && !fc7Var.M2) {
            return fc7Var.k.voiceTranscriptionWords;
        }
        return null;
    }

    private float getUseTranscribeButtonProgress() {
        fe2 fe2Var = this.Ab;
        boolean z = fe2Var.o1;
        boolean z2 = this.L4;
        if (z) {
            float f = fe2Var.L1;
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

    private float getVoiceHeaderShift() {
        fc7 fc7Var = this.T5;
        if (fc7Var != null && this.M1 == 3 && this.p3 != null && !this.w1 && this.K == null && fc7Var.d5()) {
            float c = this.p3.c(this.Ab) - bm.M(48.0f);
            if (c > 0.0f && Q2()) {
                return Math.max(0.0f, Math.min(c, (-this.Sc) - getVoiceHeaderTop()));
            }
        }
        return 0.0f;
    }

    public static StaticLayout h3(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder d4 = d4(charSequence);
        if (d4 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(d4, textPaint, i, truncateAt);
            int M = bm.M(2.0f) + Math.max(1, (int) Math.ceil(Math.max(textPaint.measureText(ellipsize, 0, ellipsize.length()), Layout.getDesiredWidth(ellipsize, textPaint))));
            return gcb.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void q0(ImageReceiver imageReceiver) {
        Bitmap m;
        if (imageReceiver != null && (m = imageReceiver.m()) != null) {
            m.recycle();
            imageReceiver.e0(null);
        }
    }

    public static StaticLayout x(SpannableStringBuilder spannableStringBuilder, TextPaint textPaint, int i, int[] iArr, int[] iArr2) {
        return StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, i).setIndents(iArr, iArr2).setMaxLines(2).setBreakStrategy(0).setHyphenationFrequency(0).setEllipsize(TextUtils.TruncateAt.END).setIncludePad(false).build();
    }

    public static td2 x0(int i, String str, int i2, float f) {
        td2 td2Var = new td2();
        td2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, p0c.G2, i2, TextUtils.TruncateAt.END), p0c.G2, bm.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        td2Var.d = staticLayout;
        td2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            td2Var.c = ((float) (td2Var.b - Math.ceil(td2Var.d.getLineWidth(0)))) / 2.0f;
            td2Var.c -= (int) td2Var.d.getLineLeft(0);
        }
        return td2Var;
    }

    public static boolean x2(float f, float f2, float f3, float f4) {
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

    public final void A() {
        StaticLayout staticLayout;
        if (this.T5.D == 20 && (staticLayout = this.pa) != null) {
            hm hmVar = this.U0;
            this.na = xr1.y(hmVar.N0, staticLayout.getWidth(), 2.0f, this.S6);
            this.oa = xr1.y(hmVar.O0, this.pa.getHeight(), 2.0f, this.U6 + hmVar.M0);
        }
    }

    public final void A0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = fu5.z().t(uf4.D(document));
        if (t != null) {
            z0(t[0], t[1]);
        } else {
            z0(this.T5.H0, document.size);
        }
    }

    public final void A1(android.graphics.Canvas r43, float r44, boolean r45, float r46, android.text.StaticLayout r47, float r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.A1(android.graphics.Canvas, float, boolean, float, android.text.StaticLayout, float, boolean):void");
    }

    public final boolean A2() {
        ac7 ac7Var;
        if (B2() && (ac7Var = this.K) != null && this.L != null && !ac7Var.b && !ac7Var.i) {
            return true;
        }
        return false;
    }

    public final boolean A3(boolean z) {
        zj7 zj7Var;
        yd2 yd2Var;
        if (this.T5.d3()) {
            Drawable s = this.U0.s();
            if (s instanceof bd9) {
                final bd9 bd9Var = (bd9) s;
                String F0 = this.T5.F0();
                TLRPC.TL_messages_stickerSet p0 = uz6.e0(this.d6).p0(F0);
                if (p0 == null) {
                    uz6.e0(this.d6).f1(F0, true, true);
                    return false;
                }
                int G0 = this.T5.G0();
                if ("🎰".equals(this.T5.F0())) {
                    if (G0 >= 0 && G0 <= 64) {
                        cza czaVar = (cza) bd9Var;
                        if (czaVar.T0 == null && !czaVar.U0) {
                            int i = G0 - 1;
                            int T = cza.T(i & 3);
                            int T2 = cza.T((i >> 2) & 3);
                            int T3 = cza.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            czaVar.a1 = T;
                            czaVar.b1 = T2;
                            czaVar.c1 = T3;
                            fc7 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            czaVar.U0 = true;
                            yd2Var = this;
                            Utilities.e.b(new x85(czaVar, p0, i2, messageObject, yd2Var, z, (byte) 4));
                        } else {
                            yd2Var = this;
                        }
                        if (yd2Var.T5.X3()) {
                            bd9Var.O(Integer.MAX_VALUE, yd2Var.Hb);
                        }
                        yd2Var.T5.n1 = false;
                    } else {
                        yd2Var = this;
                    }
                    if (bd9Var.l0 == null && !bd9Var.X0 && p0.documents.size() > 0) {
                        cza czaVar2 = (cza) bd9Var;
                        if (czaVar2.l0 == null && !czaVar2.X0) {
                            czaVar2.X0 = true;
                            Utilities.e.b(new ef7(czaVar2, p0, yd2Var.getMessageObject().K1, yd2Var.getMessageObject(), yd2Var, (byte) 28));
                            return true;
                        }
                    }
                } else {
                    if (bd9Var.l0 == null && !bd9Var.X0 && p0.documents.size() > 0) {
                        TLRPC.Document document = p0.documents.get(0);
                        uf4.I(this.d6);
                        File M = uf4.M(document, null, true, true);
                        if (bd9Var.l0 == null && !bd9Var.X0) {
                            final String z2 = bm.z2(M, 0);
                            if (TextUtils.isEmpty(z2)) {
                                ot3.q(this.d6).a(uf4.t(null, document), this.T5, this);
                                uf4.I(this.d6).a0(document, p0, 1, 1);
                            } else {
                                bd9Var.X0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final bd9 bd9Var2 = bd9Var;
                                                String str = z2;
                                                if (bd9Var2.V0) {
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            bd9 bd9Var3 = bd9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    bd9Var3.X0 = false;
                                                                    if (!bd9Var3.U0 && bd9Var3.V0) {
                                                                        bd9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    bd9Var3.g();
                                                                    bd9Var3.E();
                                                                    bd9Var3.t();
                                                                    return;
                                                                default:
                                                                    bd9Var3.U0 = false;
                                                                    if (!bd9Var3.X0 && bd9Var3.V0) {
                                                                        bd9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                bd9Var2.T0 = RLottieNative.b(str, null, null, null);
                                                if (bd9Var2.T0 != null) {
                                                    i3 = bd9Var2.T0.a[0];
                                                }
                                                if (bd9Var2.T0 != null) {
                                                    int i4 = bd9Var2.T0.a[1];
                                                }
                                                bm.g3(new cm7(bd9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final bd9 bd9Var3 = bd9Var;
                                                bd9Var3.l0 = RLottieNative.b(z2, bd9Var3.e, null, null);
                                                bm.g3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        bd9 bd9Var32 = bd9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                bd9Var32.X0 = false;
                                                                if (!bd9Var32.U0 && bd9Var32.V0) {
                                                                    bd9Var32.y(true);
                                                                    return;
                                                                }
                                                                bd9Var32.g();
                                                                bd9Var32.E();
                                                                bd9Var32.t();
                                                                return;
                                                            default:
                                                                bd9Var32.U0 = false;
                                                                if (!bd9Var32.X0 && bd9Var32.V0) {
                                                                    bd9Var32.y(true);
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
                        ot3.q(this.d6).v(this);
                    }
                    if (G0 >= 0 && G0 < p0.documents.size()) {
                        if (!z && this.T5.X3() && (zj7Var = (zj7) pk7.u1(this.d6).D3.get(F0)) != null && zj7Var.b == G0) {
                            bd9Var.O(zj7Var.a, this.Hb);
                        }
                        TLRPC.Document document2 = p0.documents.get(Math.max(G0, 0));
                        uf4.I(this.d6);
                        File M2 = uf4.M(document2, null, true, true);
                        if (bd9Var.T0 == null && !bd9Var.U0) {
                            final String z22 = bm.z2(M2, 0);
                            if (TextUtils.isEmpty(z22)) {
                                ot3.q(this.d6).a(uf4.t(null, document2), this.T5, this);
                                uf4.I(this.d6).a0(document2, p0, 1, 1);
                                this.T5.n1 = false;
                            } else {
                                if (z && bd9Var.R == null && bd9Var.S == null && bd9Var.Q == null) {
                                    bd9Var.K = (byte) 2;
                                    bd9Var.W0 = true;
                                }
                                bd9Var.U0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final bd9 bd9Var2 = bd9Var;
                                                String str = z22;
                                                if (bd9Var2.V0) {
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            bd9 bd9Var32 = bd9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    bd9Var32.X0 = false;
                                                                    if (!bd9Var32.U0 && bd9Var32.V0) {
                                                                        bd9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    bd9Var32.g();
                                                                    bd9Var32.E();
                                                                    bd9Var32.t();
                                                                    return;
                                                                default:
                                                                    bd9Var32.U0 = false;
                                                                    if (!bd9Var32.X0 && bd9Var32.V0) {
                                                                        bd9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                bd9Var2.T0 = RLottieNative.b(str, null, null, null);
                                                if (bd9Var2.T0 != null) {
                                                    i3 = bd9Var2.T0.a[0];
                                                }
                                                if (bd9Var2.T0 != null) {
                                                    int i4 = bd9Var2.T0.a[1];
                                                }
                                                bm.g3(new cm7(bd9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final bd9 bd9Var3 = bd9Var;
                                                bd9Var3.l0 = RLottieNative.b(z22, bd9Var3.e, null, null);
                                                bm.g3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        bd9 bd9Var32 = bd9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                bd9Var32.X0 = false;
                                                                if (!bd9Var32.U0 && bd9Var32.V0) {
                                                                    bd9Var32.y(true);
                                                                    return;
                                                                }
                                                                bd9Var32.g();
                                                                bd9Var32.E();
                                                                bd9Var32.t();
                                                                return;
                                                            default:
                                                                bd9Var32.U0 = false;
                                                                if (!bd9Var32.X0 && bd9Var32.V0) {
                                                                    bd9Var32.y(true);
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
                        ot3.q(this.d6).v(this);
                        this.T5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int B() {
        if (this.w1) {
            return 4;
        }
        return 8;
    }

    public final void B0(int i) {
        int i2;
        int u0;
        int i3;
        int i4;
        int i5;
        if (this.T5.Q4()) {
            if (this.T5.Y3()) {
                i5 = p0c.Ib;
            } else {
                i5 = p0c.vd;
            }
            u0 = p0c.u0(i5, this.ic);
        } else {
            if (i == 0) {
                if (this.H5) {
                    if (this.T5.Y3()) {
                        i3 = p0c.Cb;
                    } else {
                        i3 = p0c.id;
                    }
                    u0 = p0c.u0(i3, this.ic);
                } else {
                    yl9 yl9Var = this.t8;
                    if (yl9Var != null) {
                        u0 = yl9Var.h();
                    } else {
                        yl9 yl9Var2 = this.v8;
                        if (yl9Var2 != null) {
                            u0 = yl9Var2.h();
                        }
                    }
                }
            }
            if (this.T5.Y3()) {
                i2 = p0c.Ib;
            } else {
                i2 = p0c.vd;
            }
            u0 = p0c.u0(i2, this.ic);
        }
        Drawable[] drawableArr = this.J2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            pd2 pd2Var = new pd2(this, i);
            vd2[] vd2VarArr = this.K2;
            vd2VarArr[i] = pd2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.T5.Y3()) {
                i4 = p0c.Ib;
            } else {
                i4 = p0c.vd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{p0c.u0(i4, this.ic) & 436207615}), null, vd2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            p0c.F1(drawable, u0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
    }

    public final void B1(float f, float f2, Canvas canvas, boolean z) {
        int i;
        float f3;
        fc7 fc7Var = this.T5;
        if (fc7Var == null) {
            return;
        }
        if (this.Pd == null) {
            this.Pd = new dxb(wi6.M0(2131742983, null), 14.0f, bm.o());
            this.Sd = new Paint(1);
            Paint paint = new Paint(1);
            this.Td = paint;
            paint.setColor(-16777216);
            this.Td.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            cd9 cd9Var = new cd9(2131624301, bm.M(26.0f), bm.M(26.0f));
            this.Qd = cd9Var;
            cd9Var.I(0);
            this.Qd.F(true);
            this.Qd.N(this);
        }
        if (fc7Var.Y3()) {
            i = p0c.Dc;
        } else {
            i = p0c.lk;
        }
        int u0 = p0c.u0(i, this.ic);
        if (this.Rd != u0) {
            this.Rd = u0;
            cd9 cd9Var2 = this.Qd;
            cd9Var2.a0 = true;
            cd9Var2.M(u0, "Artboard Outlines");
            this.Qd.j();
            this.Qd.R(0L);
        }
        float M = bm.M(28.0f);
        float M2 = bm.M(22.0f);
        float M3 = bm.M(8.0f) + M2 + bm.M(3.0f) + this.Pd.c + bm.M(12.0f);
        float f4 = this.v3;
        dc7 dc7Var = this.p3;
        if (dc7Var != null) {
            f3 = dc7Var.c;
        } else {
            f3 = M3;
        }
        float max = (Math.max(M3, f3) / 2.0f) + f4;
        float f5 = M3 / 2.0f;
        float f6 = M / 2.0f;
        RectF rectF = this.Nd;
        rectF.set(max - f5, f - f6, f5 + max, f + f6);
        float a = this.Ud.a(0.04f);
        canvas.save();
        canvas.scale(a, a, max, f);
        if (z) {
            this.Td.setAlpha((int) (255.0f * f2));
            canvas.drawRoundRect(rectF, f6, f6, this.Td);
            canvas.restore();
            return;
        }
        this.Sd.setColor(p0c.p1(0.156f * f2, u0));
        canvas.drawRoundRect(rectF, f6, f6, this.Sd);
        int M4 = (int) ((rectF.left + bm.M(8.0f)) - bm.M(2.0f));
        int M5 = (int) (f - bm.M(13.0f));
        this.Qd.setBounds(M4, M5, bm.M(26.0f) + M4, bm.M(26.0f) + M5);
        this.Qd.setAlpha((int) (Color.alpha(u0) * f2));
        this.Qd.draw(canvas);
        this.Pd.c(rectF.left + bm.M(8.0f) + M2 + bm.M(3.0f), f, f2, u0, canvas);
        canvas.restore();
    }

    public final boolean B2() {
        fc7 fc7Var;
        if (C2() && (fc7Var = this.T5) != null && !fc7Var.Y3()) {
            return true;
        }
        return false;
    }

    public final void B3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            lq7 lq7Var = this.bd;
            fe2 fe2Var = this.Ab;
            if (lq7Var != null && lq7Var.h) {
                this.jd = 0.0f;
            } else {
                float f = i2 + i4 + fe2Var.j0;
                this.jd = f - ((int) f);
            }
            drawable.setBounds((int) (i + fe2Var.h0), (int) (i2 + fe2Var.k0), (int) (i + i3 + fe2Var.i0), (int) (i2 + i4 + fe2Var.j0));
            if (drawable == this.Q6) {
                this.N8.set(drawable.getBounds());
            }
        }
    }

    @Override
    public final void C(boolean z) {
        boolean z2;
        byte b = this.M1;
        if (b != 3 && b != 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        g4(true, z2, false);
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
        if (this.Ab.i && !z6) {
            return;
        }
        this.Kb = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Mb = ofFloat;
        if (z6) {
            ofFloat.setDuration(220L);
        } else {
            ofFloat.setDuration(150L);
        }
        this.Mb.setInterpolator(a73.f);
        this.Jb = i;
        this.Ib = i2;
        this.Mb.addUpdateListener(new k30((byte) 2, this, z));
        this.Mb.addListener(new a8((byte) 17, this, z));
        this.Lb = true;
        this.Mb.start();
    }

    public final void C1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.C1(android.graphics.Canvas, int):void");
    }

    public final boolean C2() {
        fc7 fc7Var = this.T5;
        if (fc7Var != null) {
            return fc7Var.Y2();
        }
        return p0c.g1(this.ic);
    }

    public final void C3() {
        this.B6 = true;
        this.C6 = 1000;
        this.E6 = System.currentTimeMillis();
        invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean D(MotionEvent motionEvent) {
        RectF rectF;
        rd2 rd2Var;
        tx9 tx9Var;
        boolean z = false;
        if (this.r9 != null && (rectF = this.u9) != null && (this.Ba != null || this.Ca != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) R1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.r9.getText());
                sn0[] sn0VarArr = (sn0[]) spannableString.getSpans(0, spannableString.length(), sn0.class);
                if (contains && sn0VarArr != null && sn0VarArr.length > 0) {
                    z = true;
                }
                this.a3 = z;
                if (z && (tx9Var = this.c3) != null) {
                    tx9Var.setHotspot((int) motionEvent.getX(), (int) R1(motionEvent));
                    this.c3.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.a3 && (rd2Var = this.kb) != null) {
                    rd2Var.o(this);
                }
                tx9 tx9Var2 = this.c3;
                if (tx9Var2 != null) {
                    tx9Var2.setState(StateSet.NOTHING);
                }
                this.a3 = false;
            }
            return this.a3;
        }
        this.a3 = false;
        return false;
    }

    public final void D0() {
        fc7 fc7Var;
        rd2 rd2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.T5.y2() && !this.T5.y5()) {
            fc7 fc7Var2 = this.T5;
            if (!fc7Var2.O0) {
                if (this.kb != null && fc7Var2.y4()) {
                    this.kb.b1(this);
                    return;
                } else {
                    a4(this.h1, this.i1);
                    return;
                }
            }
        }
        fc7 fc7Var3 = this.T5;
        int i = fc7Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = fc7Var3.k;
            if (message != null && (messageMedia = message.media) != null && !messageMedia.extended_media.isEmpty()) {
                TLRPC.ReplyMarkup replyMarkup = this.T5.k.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList.get(i2);
                        i2++;
                        Iterator<TL_keyboard.KeyboardInlineButton> it = keyboardInlineButtonRow.buttons.iterator();
                        if (it.hasNext()) {
                            this.kb.g2(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !fc7Var3.S2()) {
            fc7 fc7Var4 = this.T5;
            int i3 = fc7Var4.D;
            if (i3 == 12) {
                long j = fc7.r1(fc7Var4.k).user_id;
                if (j != 0) {
                    user = pk7.u1(this.d6).Z1(Long.valueOf(j));
                } else {
                    user = null;
                }
                this.kb.c0(this, user, this.h1, this.i1);
            } else if (i3 == 5) {
                if (this.R3 != -1) {
                    E0(false);
                } else if (MediaController.y().H(this.T5) && !MediaController.y().G()) {
                    MediaController.y().P(this.T5, true);
                } else {
                    this.kb.v2(this, this.T5);
                }
            } else if (i3 == 8) {
                int i4 = this.R3;
                if (i4 != -1 && (i4 != 1 || !this.C1 || !this.K5)) {
                    if (i4 == 2 || i4 == 0) {
                        E0(false);
                        return;
                    }
                    return;
                }
                this.kb.v0(this, this.h1, this.i1, false);
            } else if (this.M1 != 4 && !fc7Var4.J2(true)) {
                fc7 fc7Var5 = this.T5;
                int i5 = fc7Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.M1;
                    if (b == 1) {
                        if (this.R3 == -1) {
                            this.kb.v0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (fc7Var5.a1 != null) {
                        rd2 rd2Var2 = this.kb;
                        if (rd2Var2 != null) {
                            rd2Var2.v0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.R3 == -1 && (webPage = fc7.r1(fc7Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.kb.C1(this.T5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                s11.u(getContext(), webPage.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.U1) {
                        if (this.R3 == -1) {
                            this.kb.v0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (rd2Var = this.kb) != null) {
                        if (i5 == 16) {
                            rd2Var.z(this, 0.0f, 0.0f);
                            return;
                        } else {
                            rd2Var.p2(this, this.V3, this.W3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.kb.v0(this, this.h1, this.i1, false);
            } else if (this.R3 != -1 && (!this.z1 || (!this.K5 && (((fc7Var = this.T5) == null || !fc7Var.J2(true)) && (!hqa.v0 || !this.C1))))) {
                if (this.z1) {
                    E0(true);
                    return;
                }
                int i6 = this.R3;
                if (i6 == 0 || i6 == 3) {
                    E0(false);
                }
            } else {
                this.kb.v0(this, this.h1, this.i1, false);
            }
        } else {
            int i7 = this.R3;
            if (i7 == -1) {
                this.kb.v0(this, this.h1, this.i1, false);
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
        Drawable f22;
        float f7;
        float f8;
        float f9;
        boolean z6;
        boolean z7;
        String str;
        Drawable f23;
        float q;
        float f10;
        String str2;
        Drawable f24;
        if (f4 != 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = (f4 * 0.5f) + 0.5f;
        float f12 = f * f4;
        this.O.getClass();
        int alpha = p0c.N2.getAlpha();
        float h2 = h2(f2);
        StaticLayout staticLayout = this.ya;
        fe2 fe2Var = this.Ab;
        float f13 = 0.0f;
        if (staticLayout == null && !fe2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = fe2Var.i1;
            if (z8) {
                f5 = this.U9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = fe2Var.G;
            d = 1.0d;
            if (z9 && fe2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && fe2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && fe2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Qb || !fe2Var.m1) && z8 && !z3) {
                float f15 = fe2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = fe2Var.L1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            ac7 ac7Var = this.K;
            if (ac7Var != null) {
                zb7 zb7Var = ac7Var.m;
                if (zb7Var.j) {
                    f14 += zb7Var.g;
                }
            }
            if (fe2Var.x0) {
                f14 += this.ce;
            }
            boolean X3 = X3();
            fc7 fc7Var = this.T5;
            if (X3) {
                if (fc7Var.b6()) {
                    f22 = f2("drawableMsgStickerReplies");
                } else {
                    f22 = p0c.V3;
                }
            } else if (!fc7Var.Y3()) {
                if (z) {
                    f22 = p0c.L3;
                } else {
                    f22 = p0c.K3;
                }
            } else {
                f22 = f2("drawableMsgOutReplies");
            }
            float q2 = rg0.q(f22, f14, h2, p0c.N2.getTextSize());
            if (z3) {
                f7 = fe2Var.L1 * f12;
            } else if (z4) {
                f7 = (1.0f - fe2Var.L1) * f12;
            } else {
                f7 = f12;
            }
            f22.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, ho4.w(bm.M(3.0f) + q2, this.za, 2.0f, f14), f22.getBounds().centerY());
            }
            f22.draw(canvas);
            f22.setAlpha(255);
            if (fe2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = q2;
                    p0c.N2.setAlpha((int) ((1.0d - fe2Var.L1) * alpha));
                    canvas.translate(f14 + f8 + bm.M(3.0f), h2);
                    fe2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = q2;
                }
                p0c.N2.setAlpha((int) (alpha * f7));
            } else {
                f8 = q2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + bm.M(3.0f), h2);
            StaticLayout staticLayout2 = this.ya;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = fe2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.ya != null) {
                f13 = f8 + this.za + bm.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (fe2Var.G) {
                p0c.N2.setAlpha(alpha);
            }
            fe2Var.K = f14;
        }
        if (this.va != null) {
            boolean z10 = fe2Var.i1;
            if (z10) {
                f10 = this.U9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Qb || !fe2Var.m1) && z10) {
                float f18 = fe2Var.L;
                float f19 = fe2Var.L1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            ac7 ac7Var2 = this.K;
            if (ac7Var2 != null) {
                zb7 zb7Var2 = ac7Var2.m;
                if (zb7Var2.j) {
                    f17 += zb7Var2.g;
                }
            }
            if (fe2Var.x0) {
                f17 += this.ce;
            }
            boolean X32 = X3();
            fc7 fc7Var2 = this.T5;
            if (X32) {
                if (fc7Var2.b6()) {
                    f24 = f2("drawableMsgStickerViews");
                } else {
                    f24 = p0c.U3;
                }
            } else if (!fc7Var2.Y3()) {
                if (z) {
                    f24 = p0c.H3;
                } else {
                    f24 = p0c.G3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                f24 = f2(str2);
            }
            float q3 = rg0.q(f24, f17, bm.M(1.5f) + h2, p0c.N2.getTextSize() - bm.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((bm.M(3.0f) + f24.getIntrinsicWidth()) + this.wa) / 2.0f) + f17, f24.getBounds().centerY());
            }
            f24.setAlpha((int) (f12 * 255.0f));
            f24.draw(canvas);
            f24.setAlpha(255);
            if (fe2Var.e2 != null) {
                canvas.save();
                p0c.N2.setAlpha((int) ((d - fe2Var.L1) * alpha));
                canvas.translate(f17 + q3 + bm.M(3.0f), h2);
                fe2Var.e2.draw(canvas);
                canvas.restore();
                p0c.N2.setAlpha((int) (alpha * fe2Var.L1));
            }
            canvas.save();
            canvas.translate(f17 + q3 + bm.M(3.0f), h2);
            this.va.draw(canvas);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.wa + q3 + bm.M(f6) + f13;
            if (fe2Var.e2 != null) {
                p0c.N2.setAlpha(alpha);
            }
            fe2Var.M = f17;
        }
        boolean z11 = this.t6;
        if (!z11 && !fe2Var.C) {
            return;
        }
        boolean z12 = fe2Var.i1;
        if (z12) {
            f9 = this.U9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = fe2Var.C;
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
        if (!this.Qb && z12 && !z6) {
            float f21 = fe2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f25 = fe2Var.L1;
                f20 = (f20 * f25) + ((1.0f - f25) * f21);
            }
        }
        ac7 ac7Var3 = this.K;
        if (ac7Var3 != null) {
            zb7 zb7Var3 = ac7Var3.m;
            if (zb7Var3.j) {
                f20 += zb7Var3.g;
            }
        }
        if (fe2Var.x0) {
            f20 += this.ce;
        }
        boolean X33 = X3();
        fc7 fc7Var3 = this.T5;
        if (X33) {
            if (fc7Var3.b6()) {
                f23 = f2("drawableMsgStickerPinned");
            } else {
                f23 = p0c.T3;
            }
        } else if (!fc7Var3.Y3()) {
            if (z) {
                f23 = p0c.P3;
            } else {
                f23 = p0c.O3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            f23 = f2(str);
        }
        if (fe2Var.C) {
            boolean z14 = this.t6;
            float f26 = fe2Var.L1;
            float f27 = f12 * 255.0f;
            if (z14) {
                f23.setAlpha((int) (f27 * f26));
                q = rg0.q(f23, f20, h2, p0c.N2.getTextSize() + bm.M(1.0f));
            } else {
                f23.setAlpha((int) ((1.0f - f26) * f27));
                q = rg0.q(f23, f20, h2, p0c.N2.getTextSize() + bm.M(1.0f));
            }
        } else {
            f23.setAlpha((int) (f12 * 255.0f));
            q = rg0.q(f23, f20, h2, p0c.N2.getTextSize() + bm.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (q / 2.0f) + f20, f23.getBounds().centerY());
        }
        f23.draw(canvas);
        f23.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        fe2Var.D = f20;
    }

    public final boolean D2() {
        fc7 fc7Var;
        int i;
        if (B2() && !this.E && !this.T5.Z2() && (i = (fc7Var = this.T5).D) != 16 && i != 27 && !fc7Var.q3() && !this.T5.A4()) {
            fc7 fc7Var2 = this.T5;
            if (fc7Var2.G != null || fc7Var2.d1() != 0 || this.T5.k.post) {
                xb7 xb7Var = this.L;
                if (xb7Var == null || (xb7Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void D3(byte[] bArr) {
        fc7 fc7Var = this.U5;
        if (fc7Var == null) {
            fc7Var = this.T5;
        }
        if (fc7Var == null) {
            this.r3 = null;
            return;
        }
        mc9 mc9Var = this.r3;
        if (mc9Var == null || !mc9Var.f || !Arrays.equals(mc9Var.g, bArr)) {
            this.r3 = new mc9(this, fc7Var.i1(), bArr);
        }
        this.B0 = true;
    }

    public final boolean E(MotionEvent motionEvent) {
        rd2 rd2Var;
        if (this.r9 == null || (rd2Var = this.kb) == null || !rd2Var.b()) {
            return false;
        }
        boolean contains = this.s9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.t9 == null) {
            this.t9 = new b61(this);
        }
        if (motionEvent.getAction() == 0) {
            this.t9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.t9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.t9.i) {
                this.kb.S1(this);
            }
            this.t9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.t9.c(false);
        }
        return this.t9.i;
    }

    public final void E0(boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.E0(boolean):void");
    }

    public final void E1(Canvas canvas, float f, Runnable runnable) {
        eb7 eb7Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.c5()) {
            RadialProgress2 radialProgress2 = this.Q0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            wt6 wt6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((bm.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * bm.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((bm.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * bm.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = bm.P;
            rectF3.set(rectF2);
            rectF3.inset(-bm.M(1.0f), -bm.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (J2()) {
                eb7Var = this.R6;
            } else {
                eb7Var = this.Q6;
            }
            wt6Var.B = eb7Var;
            radialProgress2.j.B = eb7Var;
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
                canvas2.scale(f4, f4, rectF2.centerX(), bm.V1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.b1 == null) {
                    cd9 cd9Var = new cd9(2131624022, bm.M(32.0f), bm.M(32.0f), true, null);
                    this.b1 = cd9Var;
                    cd9Var.N(this);
                    this.b1.F(true);
                    this.b1.G(1);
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
                    i2 = p0c.u0(i3, this.ic);
                } else {
                    i2 = radialProgress2.n;
                }
                this.c1.setColor(i2);
                this.e1.setColor(i2);
                wt6Var.a(false);
                this.c1.setShader(wt6Var.d.getShader());
                this.e1.setShader(wt6Var.d.getShader());
                rectF3.set(this.b1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.c1);
                this.b1.m(canvas2, this.d1, 0L);
                canvas2.restore();
                canvas2.restore();
                this.e1.setAlpha((int) (255.0f * f3));
                this.e1.setStrokeWidth(bm.M(1.66f));
                RectF rectF4 = this.f4;
                rectF4.set(rectF2);
                rectF4.inset(bm.M(3.0f), bm.M(3.0f));
                t9a t9aVar = this.H4;
                canvas2.drawArc(rectF4, -90.0f, (1.0f - t9aVar.K) * (-360.0f), false, this.e1);
                v5c v5cVar = this.p5;
                if (v5cVar == null) {
                    v5cVar = new v5c();
                    this.p5 = v5cVar;
                }
                v5cVar.a((1.0f - t9aVar.K) * (-360.0f), f3, canvas, this.e1, rectF4);
                canvas2 = canvas;
            } else {
                cd9 cd9Var2 = this.b1;
                if (cd9Var2 != null) {
                    cd9Var2.y(true);
                    this.b1 = null;
                    if (this.p5 != null) {
                        this.p5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, bm.M((f * 1.5f) + 10.0f) * f, this.a1);
            canvas2.restore();
            if (this.Z0 == null) {
                zc1 zc1Var = new zc1(3);
                this.Z0 = zc1Var;
                z = false;
                zc1Var.g(-1, 0, 0);
                zc1 zc1Var2 = this.Z0;
                zc1Var2.i = 14.0f;
                zc1Var2.e(10.0f);
                this.Z0.a.setStrokeWidth(bm.O(1.5f));
                z2 = true;
                this.Z0.f(1, false, false);
                this.Z0.j = -bm.O(0.33f);
                this.Z0.k = bm.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            zc1 zc1Var3 = this.Z0;
            zc1Var3.i = f * 14.0f;
            zc1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - bm.M(10.0f), sin - bm.M(10.0f), bm.M(10.0f) + cos, bm.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, bm.M(10.0f) * f, paint);
            zc1 zc1Var4 = this.Z0;
            if (bm.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            zc1Var4.d(z2);
            zc1 zc1Var5 = this.Z0;
            zc1Var5.n = cos;
            zc1Var5.o = sin;
            zc1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean E2() {
        if (m2() && this.E && this.L == null && !this.B9 && this.Mc == 0) {
            return true;
        }
        return false;
    }

    public final void E3(CharacterStyle characterStyle) {
        int i;
        int i2;
        int i3;
        int i4;
        fc7 fc7Var = this.U5;
        if (fc7Var == null) {
            fc7Var = this.T5;
        }
        this.B0 = false;
        ArrayList arrayList = this.A4;
        if (fc7Var != null && fc7Var.k.message != null && characterStyle != null) {
            if (this.p3 != null && !TextUtils.isEmpty(fc7Var.z)) {
                CharSequence charSequence = fc7Var.z;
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
                        for (int i6 = 0; i6 < this.p3.f.size(); i6++) {
                            cc7 cc7Var = (cc7) this.p3.f.get(i6);
                            if (i4 >= cc7Var.n && i4 < cc7Var.r) {
                                this.A0 = i6;
                                this.B0 = false;
                                u3();
                                try {
                                    kd6 o3 = o3();
                                    o3.d(cc7Var.e, i4, 0.0f);
                                    cc7Var.e.getSelectionPath(i4, i3, o3);
                                    if (i3 >= cc7Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.p3.f.size(); i7++) {
                                            cc7 cc7Var2 = (cc7) this.p3.f.get(i7);
                                            int i8 = cc7Var2.r - cc7Var2.n;
                                            kd6 o32 = o3();
                                            o32.d(cc7Var2.e, 0, cc7Var2.w);
                                            cc7Var2.e.getSelectionPath(0, i3 - cc7Var2.n, o32);
                                            if (i3 < (cc7Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = fc7Var.v;
            if ((charSequence2 instanceof Spanned) && fc7Var.C2 != null) {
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
                    for (int i10 = 0; i10 < fc7Var.C2.size(); i10++) {
                        cc7 cc7Var3 = (cc7) fc7Var.C2.get(i10);
                        if (i2 >= cc7Var3.n && i2 < cc7Var3.r) {
                            this.A0 = i10;
                            this.B0 = false;
                            u3();
                            try {
                                kd6 o33 = o3();
                                o33.d(cc7Var3.e, i2, 0.0f);
                                cc7Var3.e.getSelectionPath(i2, i, o33);
                                if (i >= cc7Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < fc7Var.C2.size(); i11++) {
                                        cc7 cc7Var4 = (cc7) fc7Var.C2.get(i11);
                                        int i12 = cc7Var4.r - cc7Var4.n;
                                        kd6 o34 = o3();
                                        o34.d(cc7Var4.e, 0, cc7Var4.w);
                                        cc7Var4.e.getSelectionPath(0, i - cc7Var4.n, o34);
                                        if (i < (cc7Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                zf4.g(e2, true);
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
                u3();
                invalidate();
            }
        } else if (!arrayList.isEmpty()) {
            this.A0 = -1;
            this.B0 = false;
            u3();
            invalidate();
        }
    }

    public final boolean F(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.F(android.view.MotionEvent):boolean");
    }

    public final void F0() {
        int i;
        int i2;
        int i3 = this.a4;
        int i4 = this.d6;
        RadialProgress2 radialProgress2 = this.Q0;
        if (i3 == 0) {
            this.a4 = 1;
            radialProgress2.n(false, 0.0f);
            fc7 fc7Var = this.T5;
            if (fc7Var != null && !fc7Var.S2()) {
                this.T5.P = true;
            }
            byte b = this.M1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    A0(this.N1);
                    uf4 I = uf4.I(i4);
                    TLRPC.Document document = this.N1;
                    fc7 fc7Var2 = this.T5;
                    if (fc7.d6(fc7Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    I.a0(document, fc7Var2, 2, i2);
                    this.T5.l1 = false;
                }
            } else {
                uf4 I2 = uf4.I(i4);
                TLRPC.Document document2 = this.N1;
                fc7 fc7Var3 = this.T5;
                if (fc7.d6(fc7Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                I2.a0(document2, fc7Var3, 2, i);
                this.T5.l1 = false;
            }
            radialProgress2.j(getMiniIconForCurrentState(), false, true);
            invalidate();
        } else if (i3 == 1) {
            byte b2 = this.M1;
            if ((b2 == 3 || b2 == 5 || b2 == 7) && MediaController.y().H(this.T5)) {
                MediaController.y().l(true, true, false, false);
            }
            this.a4 = 0;
            this.T5.l1 = true;
            uf4.I(i4).g(this.N1);
            radialProgress2.j(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final gd2 F1() {
        gd2 gd2Var = this.N4;
        if (gd2Var == null) {
            gd2 gd2Var2 = new gd2(this);
            this.N4 = gd2Var2;
            return gd2Var2;
        }
        return gd2Var;
    }

    public final boolean F2() {
        ArrayList arrayList;
        if (m2() && !D2() && this.K == null) {
            fc7 fc7Var = this.T5;
            int i = fc7Var.D;
            if ((i == 0 || i == 19) && !this.R1 && !this.T1 && !this.U1 && this.j0 == 0 && this.R9 != null && this.O.p && !fc7Var.x2 && (arrayList = fc7Var.C2) != null && !arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void F3(int i) {
        fc7 fc7Var = this.U5;
        if (fc7Var == null) {
            fc7Var = this.T5;
        }
        if (fc7Var == null) {
            this.r3 = null;
            return;
        }
        mc9 mc9Var = this.r3;
        if (mc9Var == null || !mc9Var.e || mc9Var.c != (-i)) {
            this.r3 = new mc9(this, fc7Var.i1(), i);
        }
        this.B0 = true;
    }

    public final void G0() {
        fc7 fc7Var = this.T5;
        if (fc7Var != null) {
            fc7Var.L0 = !fc7Var.L0;
            rd2 rd2Var = this.kb;
            if (rd2Var != null) {
                rd2Var.t1(this, true);
            }
        }
    }

    public final be2 G1() {
        be2 be2Var = this.Y0;
        if (be2Var == null) {
            be2 be2Var2 = new be2(this);
            this.Y0 = be2Var2;
            return be2Var2;
        }
        return be2Var;
    }

    public final boolean G2() {
        if (this.T5 != null && this.K == null && !this.E5 && D2() && R2()) {
            return true;
        }
        return false;
    }

    public final void G3(String str) {
        H3(false, -1, str, false);
    }

    public final boolean H(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.H(android.view.MotionEvent):boolean");
    }

    public final void H0(Canvas canvas, float f) {
        ArrayList arrayList;
        float f2;
        float f3;
        if (this.p3 == null) {
            return;
        }
        float f4 = this.w3;
        float f5 = this.v3;
        fe2 fe2Var = this.Ab;
        if (fe2Var.x0) {
            if (fe2Var.D0) {
                f4 -= getTranslationY();
                f3 = fe2Var.h0;
            } else if (fe2Var.t0) {
                float f6 = fe2Var.L1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (fe2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * fe2Var.s0);
            } else if (!fc7.b5(this.T5.k) || !TextUtils.isEmpty(this.T5.z)) {
                f3 = fe2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (fe2Var.b1) {
            float f11 = fe2Var.L1;
            if (f11 != 1.0f) {
                dc7 dc7Var = fe2Var.c1;
                if (dc7Var != null) {
                    arrayList = dc7Var.f;
                } else {
                    arrayList = null;
                }
                xm xmVar = fe2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (dc7Var != null) {
                    f2 = dc7Var.e;
                } else {
                    f2 = 0.0f;
                }
                I0(f8, f9, canvas, arrayList, xmVar, false, f12, f2, true);
                dc7 dc7Var2 = this.p3;
                if (dc7Var2 != null) {
                    arrayList2 = dc7Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                xm xmVar2 = this.Sa;
                float f13 = f * fe2Var.L1;
                if (dc7Var2 != null) {
                    f10 = dc7Var2.e;
                }
                I0(f8, f9, canvas, arrayList3, xmVar2, true, f13, f10, true);
                return;
            }
        }
        dc7 dc7Var3 = this.p3;
        if (dc7Var3 != null) {
            arrayList2 = dc7Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        xm xmVar3 = this.Sa;
        if (dc7Var3 != null) {
            f10 = dc7Var3.e;
        }
        I0(f8, f9, canvas, arrayList4, xmVar3, true, f, f10, true);
    }

    public final boolean H1(ud2 ud2Var, kd6 kd6Var, Layout layout, int i) {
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
                } else if (characterStyleArr[i2] == this.D4) {
                    ud2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (ud2Var.b != i) {
            return false;
        }
        kd6Var.rewind();
        int spanStart = spanned.getSpanStart(this.D4);
        int spanEnd = spanned.getSpanEnd(this.D4);
        kd6Var.c = true;
        kd6Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, kd6Var);
        kd6Var.a();
        this.B4.l();
        return true;
    }

    public final boolean H2(fc7 fc7Var) {
        int i = fc7.r1(this.T5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.d6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - fc7Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - fc7Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean H3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.H3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final boolean I(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.C7) {
            int x = (int) motionEvent.getX();
            int R1 = (int) R1(motionEvent);
            xb7 xb7Var = this.L;
            if (xb7Var != null) {
                int i = xb7Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof yd2)) {
                            yd2 yd2Var = (yd2) childAt;
                            if (yd2Var.C7 && yd2Var.K == this.K) {
                                int i3 = yd2Var.L.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - yd2Var.getLeft(), (R1(motionEvent) + getTop()) - yd2Var.getTop(), 0);
                                    boolean I = yd2Var.I(obtain);
                                    obtain.recycle();
                                    return I;
                                }
                            }
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            Drawable[] drawableArr = this.J2;
            if (action == 0) {
                if (this.D7.contains(x, R1)) {
                    if (this.T5.z4()) {
                        this.L2[1] = 2;
                        this.E7 = true;
                        Drawable drawable2 = drawableArr[1];
                        if (drawable2 != null) {
                            drawable2.setHotspot(x, R1);
                            drawableArr[1].setState(this.N2);
                        }
                        z2();
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.E7) {
                    rd2 rd2Var = this.kb;
                    if (rd2Var != null) {
                        if (this.x6) {
                            rd2Var.g1(this);
                        } else {
                            rd2Var.L0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.E7 = false;
                    z2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.E7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, R1);
            }
        }
        return false;
    }

    public final void I0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.xm r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.I0(float, float, android.graphics.Canvas, java.util.ArrayList, xm, boolean, float, float, boolean):void");
    }

    public final boolean I1(ud2 ud2Var, kd6 kd6Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (H1(ud2Var, kd6Var, ((cc7) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean I2() {
        k0c k0cVar = this.ic;
        if (k0cVar != null) {
            return k0cVar.a();
        }
        return p0c.I.o();
    }

    public final void I3(float f, float f2, float f3, float f4) {
        hm hmVar = this.U0;
        hmVar.g0(f, f2, f3, f4);
        byte b = this.M1;
        if (b != 4 && b != 2) {
            return;
        }
        this.P3 = (int) (hmVar.L0 + bm.M(8.0f));
        int M = (int) (hmVar.M0 + bm.M(8.0f));
        this.Q3 = M;
        int i = this.P3;
        int M2 = bm.M(24.0f) + this.Q3;
        this.R0.o(i, M, bm.M(24.0f) + i, M2);
        this.N3 = (int) xr1.y(hmVar.N0, bm.M(48.0f), 2.0f, f);
        int y = (int) xr1.y(hmVar.O0, bm.M(48.0f), 2.0f, hmVar.M0);
        this.O3 = y;
        int i2 = this.N3;
        int i3 = this.O3;
        this.Q0.o(i2, y, bm.M(48.0f) + i2, bm.M(48.0f) + i3);
    }

    public final boolean J(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.T5.D == 12) {
            zd2 zd2Var = this.w2;
            if (zd2Var == null) {
                zd2Var = new zd2(this);
                this.w2 = zd2Var;
            }
            yd2 yd2Var = zd2Var.a;
            fc7 fc7Var = yd2Var.T5;
            int[] iArr = yd2Var.N2;
            Drawable[] drawableArr = yd2Var.J2;
            if (fc7Var.D == 12) {
                int x = (int) motionEvent.getX();
                int R1 = (int) yd2Var.R1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = zd2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < zd2Var.g.size(); i++) {
                            td2 td2Var = (td2) zd2Var.g.get(i);
                            float f = x;
                            float f2 = R1;
                            if (td2Var.e.contains(f, f2)) {
                                b61 b61Var = td2Var.f;
                                if (b61Var == null) {
                                    b61Var = new b61(yd2Var);
                                    td2Var.f = b61Var;
                                }
                                b61Var.c(true);
                                tx9 tx9Var = td2Var.g;
                                if (tx9Var != null) {
                                    tx9Var.setHotspot(f, f2);
                                    td2Var.g.setState(iArr);
                                }
                                yd2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = R1;
                    if (yd2Var.v2.contains(f3, f4)) {
                        zd2Var.h = true;
                        yd2Var.Ya.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        yd2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (zd2Var.h) {
                        if (yd2Var.kb != null) {
                            ArrayList arrayList2 = zd2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                yd2Var.kb.A1(yd2Var, ((td2) zd2Var.g.get(0)).a);
                            } else {
                                yd2Var.kb.A1(yd2Var, 5);
                            }
                        }
                        yd2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        zd2Var.h = false;
                        yd2Var.Ya.c(false);
                        yd2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = zd2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < zd2Var.g.size(); i2++) {
                            td2 td2Var2 = (td2) zd2Var.g.get(i2);
                            b61 b61Var2 = td2Var2.f;
                            if (b61Var2 != null && b61Var2.i) {
                                rd2 rd2Var = yd2Var.kb;
                                if (rd2Var != null) {
                                    rd2Var.A1(yd2Var, td2Var2.a);
                                }
                                tx9 tx9Var2 = td2Var2.g;
                                if (tx9Var2 != null) {
                                    tx9Var2.setState(StateSet.NOTHING);
                                }
                                td2Var2.f.c(false);
                                yd2Var.playSoundEffect(0);
                                yd2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (zd2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, R1);
                        return false;
                    }
                    ArrayList arrayList4 = zd2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= zd2Var.g.size()) {
                                break;
                            }
                            td2 td2Var3 = (td2) zd2Var.g.get(i3);
                            b61 b61Var3 = td2Var3.f;
                            if (b61Var3 != null && b61Var3.i) {
                                tx9 tx9Var3 = td2Var3.g;
                                if (tx9Var3 != null) {
                                    tx9Var3.setHotspot(x, R1);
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

    public final void J0(Canvas canvas, float f) {
        lq7 lq7Var;
        fc7 fc7Var = this.T5;
        if (fc7Var != null && !fc7Var.A4()) {
            float f2 = this.u0;
            fe2 fe2Var = this.Ab;
            if (fe2Var.m2) {
                float f3 = fe2Var.o2;
                float f4 = fe2Var.L1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (fe2Var.L1 != 1.0f && fe2Var.H0 && ((lq7Var = this.bd) == null || !lq7Var.h)) {
                canvas.save();
                eb7 eb7Var = this.Q6;
                if (eb7Var != null) {
                    Rect bounds = eb7Var.getBounds();
                    if (this.T5.Y3() && !this.F6 && !this.F) {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(10.0f), bounds.bottom - bm.M(4.0f));
                    } else {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(4.0f), bounds.bottom - bm.M(4.0f));
                    }
                }
                I0(this.o0, f5, canvas, fe2Var.I0, fe2Var.P0, false, (1.0f - fe2Var.L1) * f, this.T5.y2, false);
                fc7 fc7Var2 = this.T5;
                I0(this.o0, f5, canvas, fc7Var2.C2, this.Sa, true, f * fe2Var.L1, fc7Var2.y2, false);
                canvas.restore();
            } else {
                fc7 fc7Var3 = this.T5;
                I0(this.o0, f5, canvas, fc7Var3.C2, this.Sa, true, f, fc7Var3.y2, false);
            }
        }
        if (V3()) {
            H0(canvas, f);
        }
    }

    public final int J1(int[] iArr, float f, float f2) {
        dc7 dc7Var;
        int i = -1;
        if (this.p3 != null) {
            float f3 = this.v3;
            if (f >= f3) {
                float f4 = this.w3;
                if (f2 >= f4 && f <= f3 + dc7Var.c) {
                    fe2 fe2Var = this.Ab;
                    if (f2 <= f4 + dc7Var.c(fe2Var)) {
                        float voiceHeaderShift = getVoiceHeaderShift();
                        float f5 = 0.0f;
                        if (voiceHeaderShift > 0.0f && f2 < (this.w3 + voiceHeaderShift) - bm.M(4.0f)) {
                            return -1;
                        }
                        float f6 = f2 - this.w3;
                        cc7 cc7Var = null;
                        int i2 = 0;
                        while (i2 < this.p3.f.size()) {
                            cc7 cc7Var2 = (cc7) this.p3.f.get(i2);
                            if (cc7Var != null && cc7Var2.r(this.p3.f, fe2Var) > f6) {
                                break;
                            }
                            i2++;
                            cc7Var = cc7Var2;
                        }
                        if (cc7Var != null && cc7Var.e != null) {
                            float f7 = this.v3;
                            if (cc7Var.n()) {
                                f5 = this.p3.e;
                            }
                            float f8 = f - (f7 - f5);
                            int lineForVertical = cc7Var.e.getLineForVertical((int) (f6 - (cc7Var.r(this.p3.f, fe2Var) + cc7Var.f)));
                            float lineLeft = cc7Var.e.getLineLeft(lineForVertical);
                            if (f8 >= lineLeft && f8 <= cc7Var.e.getLineWidth(lineForVertical) + lineLeft) {
                                int offsetForHorizontal = cc7Var.e.getOffsetForHorizontal(lineForVertical, f8) + cc7Var.n;
                                for (int i3 = 0; i3 + 3 < iArr.length; i3 += 4) {
                                    if (iArr[i3] <= offsetForHorizontal && offsetForHorizontal < iArr[i3 + 1]) {
                                        return i3;
                                    }
                                    if (i < 0 && iArr[i3 + 1] == offsetForHorizontal) {
                                        i = i3;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return i;
    }

    public boolean J2() {
        if (((isPressed() && this.G6) || ((!this.G6 && this.z6) || this.A6)) && !b4() && !u2()) {
            fc7 fc7Var = this.T5;
            if (fc7Var == null || !fc7Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J3(defpackage.fc7 r113, defpackage.ac7 r114, boolean r115, boolean r116, boolean r117, boolean r118) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.J3(fc7, ac7, boolean, boolean, boolean, boolean):void");
    }

    public final boolean K(MotionEvent motionEvent) {
        if (this.T5.I3()) {
            int x = (int) motionEvent.getX();
            int R1 = (int) R1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                float f2 = this.P9;
                if (f >= f2 && f <= f2 + this.S9) {
                    float f3 = R1;
                    float f4 = this.Q9;
                    if (f3 >= f4 && f3 <= f4 + bm.M(20.0f)) {
                        this.m4 = true;
                        invalidate();
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.m4) {
                this.m4 = false;
                playSoundEffect(0);
                this.kb.a1();
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final void K0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.K0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final void K1() {
        fc7 fc7Var = this.U5;
        if (fc7Var == null) {
            fc7Var = this.T5;
        }
        fc7 fc7Var2 = fc7Var;
        this.T5 = null;
        K3(fc7Var2, this.K, this.F, this.E, this.G);
    }

    public final boolean K2() {
        if (!this.k1 && !this.B6 && !this.A6) {
            return false;
        }
        return true;
    }

    public void K3(fc7 fc7Var, ac7 ac7Var, boolean z, boolean z2, boolean z3) {
        L3(fc7Var, ac7Var, z, z2, z3, false);
    }

    public final boolean L(MotionEvent motionEvent) {
        float f;
        rd2 rd2Var;
        fc7 fc7Var = this.T5;
        if (fc7Var == null || fc7Var.Q0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.j0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - bm.M(f);
        float f3 = this.S9;
        if (this.T5.B0) {
            f2 = 1.0f - this.n4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - bm.M(2.0f);
        int timeY = ((int) getTimeY()) - bm.M(2.0f);
        RectF rectF = bm.P;
        rectF.set(M2, timeY, bm.M(16.0f) + M2 + this.S9, bm.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), R1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.l0 == null) {
                    this.l0 = new b61(this);
                }
                this.Ac = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.Ac = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.Ac && (rd2Var = this.kb) != null) {
                rd2Var.r2(this);
            }
            this.Ac = false;
        } else if (motionEvent.getAction() == 3) {
            this.Ac = false;
        }
        b61 b61Var = this.l0;
        if (b61Var != null) {
            b61Var.c(this.Ac);
        }
        return this.Ac;
    }

    public final boolean L0() {
        fc7 fc7Var;
        if (this.jc && (fc7Var = this.T5) != null && fc7Var.Y3() && p0c.u0(p0c.ob, this.ic) != 0) {
            return true;
        }
        return false;
    }

    public final boolean L2() {
        if (this.U5 != null) {
            return this.Y5;
        }
        return this.G;
    }

    public void L3(fc7 fc7Var, ac7 ac7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.O0) {
            J3(fc7Var, ac7Var, z, z2, z3, z4);
            return;
        }
        this.U5 = fc7Var;
        this.V5 = ac7Var;
        this.X5 = z;
        this.W5 = z2;
        this.Y5 = z3;
        this.Z5 = z4;
    }

    public final boolean M(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.T1) {
            be2 G1 = G1();
            yd2 yd2Var = G1.a;
            boolean z = yd2Var.T1;
            ArrayList arrayList = yd2Var.L5;
            rd6 rd6Var = yd2Var.x4;
            if (z) {
                int x = (int) motionEvent.getX();
                int R1 = (int) yd2Var.R1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (yd2Var.O1 && yd2Var.y1 && yd2Var.R3 != -1 && x >= (i2 = yd2Var.N3) && x <= bm.M(48.0f) + i2 && R1 >= (i3 = yd2Var.O3) && R1 <= bm.M(48.0f) + i3 && yd2Var.Q0.i.q != 4) {
                        yd2Var.S3 = true;
                        yd2Var.invalidate();
                        return true;
                    } else if (yd2Var.O1 && yd2Var.U0.G(x, R1)) {
                        G1.v = true;
                        return true;
                    } else if (yd2Var.p2 == null || R1 < yd2Var.Y1) {
                        return false;
                    } else {
                        try {
                            int M = x - ((yd2Var.p0 + bm.M(10.0f)) + yd2Var.a2);
                            int i4 = R1 - yd2Var.Y1;
                            int lineForVertical = yd2Var.p2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = yd2Var.p2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = yd2Var.p2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + yd2Var.p2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) yd2Var.T5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof zkc) && !zkc.h) || bm.E1()) {
                                return false;
                            }
                            vd6 vd6Var = yd2Var.u4;
                            if (vd6Var == null || vd6Var.i != clickableSpanArr[0]) {
                                rd6Var.l(vd6Var, true);
                                vd6 vd6Var2 = new vd6(clickableSpanArr[0], yd2Var.ic, f, i4, 0);
                                yd2Var.u4 = vd6Var2;
                                if (yd2Var.T5.Y3()) {
                                    i = p0c.xc;
                                } else {
                                    i = p0c.we;
                                }
                                vd6Var2.d(p0c.u0(i, yd2Var.ic));
                                yd2Var.y0 = -10;
                                yd2Var.y4 = 2;
                                try {
                                    kd6 b = yd2Var.u4.b();
                                    int[] c2 = c2(spannable, yd2Var.u4.i);
                                    b.d(yd2Var.p2, c2[0], 0.0f);
                                    yd2Var.p2.getSelectionPath(c2[0], c2[1], b);
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                rd6Var.a(yd2Var.u4, 2);
                            }
                            yd2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (yd2Var.y4 != 2 && !G1.v && !yd2Var.S3) {
                        yd2Var.t3(2);
                        return false;
                    } else if (yd2Var.S3) {
                        yd2Var.S3 = false;
                        yd2Var.playSoundEffect(0);
                        yd2Var.E0(false);
                        yd2Var.invalidate();
                        return false;
                    } else {
                        vd6 vd6Var3 = yd2Var.u4;
                        if (vd6Var3 != null) {
                            CharacterStyle characterStyle = vd6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                s11.u(yd2Var.getContext(), ((URLSpan) yd2Var.u4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(yd2Var);
                            }
                            yd2Var.t3(2);
                            return false;
                        }
                        G1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            dq0 dq0Var = (dq0) arrayList.get(i5);
                            if (rtb.c(dq0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                yd2Var.playSoundEffect(0);
                                yd2Var.kb.R0(yd2Var, dq0Var.i);
                                yd2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        yd2Var.t3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean M0(android.graphics.Canvas r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.M0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final ColorFilter M1(int i, int i2) {
        ColorFilter[] colorFilterArr = this.ge;
        if (colorFilterArr == null) {
            this.he = new int[3];
            colorFilterArr = new ColorFilter[3];
            this.ge = colorFilterArr;
        }
        if (i2 != this.he[i] || colorFilterArr[i] == null) {
            this.he[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.ge[i];
    }

    public final boolean M2() {
        TLRPC.Chat chat = this.Ma;
        if (chat != null) {
            return chat.verified;
        }
        TLRPC.User user = this.Ka;
        if (user != null && user.verified) {
            return true;
        }
        return false;
    }

    public final void M3(int i) {
        this.h = i;
    }

    @Override
    public final void N(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.N(java.lang.String):void");
    }

    public void N0(Canvas canvas) {
        if (!this.T5.O0 && this.ea != 1.0f) {
            hm hmVar = this.U0;
            int[] iArr = hmVar.X0;
            float f = iArr[0];
            float[] fArr = this.ca;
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
            this.ba.rewind();
            RectF rectF = bm.P;
            rectF.set(hmVar.L0, hmVar.M0, hmVar.v(), hmVar.w());
            Path path = this.ba;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, fArr, direction);
            canvas.save();
            canvas.clipPath(this.ba);
            if (this.ea != 0.0f) {
                this.ba.rewind();
                this.ba.addCircle(this.fa, this.ga, this.ha * this.ea, direction);
                canvas.clipPath(this.ba, Region.Op.DIFFERENCE);
            }
            if (this.T5.y5()) {
                hmVar.g(canvas);
            } else {
                float f5 = hmVar.L0;
                float f6 = hmVar.M0;
                float f7 = hmVar.N0;
                float f8 = hmVar.O0;
                ImageReceiver imageReceiver = this.V0;
                imageReceiver.g0(f5, f6, f7, f8);
                imageReceiver.q0(hmVar.X0);
                imageReceiver.g(canvas);
            }
            O0(canvas);
            canvas.restore();
        }
    }

    public final boolean N2(float f) {
        if (this.Q6 != null) {
            int i = this.S6;
            if (f >= i && f <= i + this.T6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void N3(int i, int i2) {
        eb7 eb7Var;
        this.L0 = i;
        this.M0 = i2;
        this.ub = i2;
        if ((this.T5 != null && p2() && this.T5.b6()) || ((eb7Var = this.Q6) != null && eb7Var.a != null)) {
            invalidate();
        }
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.O():void");
    }

    public void O0(Canvas canvas) {
        if (this.ia == null) {
            return;
        }
        canvas.save();
        hm hmVar = this.U0;
        canvas.translate(hmVar.L0, hmVar.M0);
        this.ia.c(canvas, this, (int) hmVar.N0, (int) hmVar.O0, hmVar.getAlpha(), this.id);
        canvas.restore();
        invalidate();
    }

    public final void O3() {
        P3(getX(), this.tb, getMeasuredWidth(), this.ub);
    }

    public final boolean P(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.P(android.view.MotionEvent):boolean");
    }

    public final boolean P0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        fc7 fc7Var;
        rd2 rd2Var;
        String str;
        boolean c = rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.d6;
        if (!c && !rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (rtb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                pia B = pia.B(i2);
                fc7 fc7Var2 = this.T5;
                if (fc7Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(fc7.E0(fc7Var2.k));
                    sb.append("_");
                    sb.append(fc7Var2.i1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (rd2Var = this.kb) != null && rd2Var.s1(this, 3) && TextUtils.equals(this.kb.X0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            pia B2 = pia.B(i2);
            if (this.T5 != null && keyboardButtonProto != null) {
                if (rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(fc7.E0(fc7Var.k) + "_" + fc7Var.i1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final int P1(TLObject tLObject) {
        int F;
        fk7 fk7Var;
        if (tLObject instanceof TLRPC.User) {
            F = moc.f((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            return 0;
        } else {
            F = bf2.F((TLRPC.Chat) tLObject);
        }
        if (F < 7) {
            return p0c.u0(p0c.l8[F], this.ic);
        }
        gk7 gk7Var = pk7.u1(this.d6).H3;
        if (gk7Var != null) {
            fk7Var = gk7Var.d(F);
        } else {
            fk7Var = null;
        }
        if (fk7Var != null) {
            return fk7Var.e(0, this.ic);
        }
        return p0c.u0(p0c.zd, this.ic);
    }

    public final boolean P2() {
        if (this.U5 != null) {
            return this.Z5;
        }
        return this.H;
    }

    public final void P3(float f, float f2, int i, int i2) {
        this.N.c(i, i2, f, f2 + this.W + this.g0 + this.i0);
    }

    public final boolean Q(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.Q(android.view.MotionEvent):boolean");
    }

    public final void Q0(float r8, android.graphics.Canvas r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.Q0(float, android.graphics.Canvas, boolean):void");
    }

    public final eb7 Q1(boolean z) {
        boolean z2;
        if (z) {
            xb7 xb7Var = this.L;
            if (xb7Var != null && (xb7Var.l & 8) == 0 && this.K.i && !this.J) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean Y3 = this.T5.Y3();
            boolean z3 = this.F6;
            if (Y3) {
                if (!z3 && !this.J && !z2) {
                    this.Q6 = p3("drawableMsgOut");
                } else {
                    this.Q6 = p3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.J && !z2) {
                this.Q6 = (eb7) f2("drawableMsgIn");
            } else {
                this.Q6 = (eb7) f2("drawableMsgInMedia");
            }
        }
        this.Q6.f();
        return this.Q6;
    }

    public final boolean Q2() {
        int i;
        fc7 fc7Var = this.T5;
        if (fc7Var != null && this.M1 == 3 && this.p3 != null && !this.w1 && this.K == null && fc7Var.d5()) {
            rd2 rd2Var = this.kb;
            if (rd2Var != null) {
                i = rd2Var.B0();
            } else {
                i = 0;
            }
            if (i > 0 && getMeasuredHeight() >= i * 0.75f) {
                return true;
            }
        }
        return false;
    }

    public final int R() {
        return uf4.I(this.d6).l(getFilename());
    }

    public final void R0(android.graphics.Canvas r43, defpackage.dc7 r44, boolean r45, boolean r46, float r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.R0(android.graphics.Canvas, dc7, boolean, boolean, float):void");
    }

    public final float R1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.W) - this.g0) - this.i0;
    }

    public final boolean R2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        fc7 fc7Var = this.T5;
        if (!fc7Var.m2) {
            if (fc7.E0(fc7Var.k) != 489000 || (message = this.T5.k) == null || message.fwd_from == null) {
                if (!this.T5.A4() && !this.T5.F3()) {
                    if (!this.j6 || this.y6) {
                        TLRPC.Message message2 = this.T5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || qi3.n(peer) != qi3.n(this.T5.k.peer_id)) {
                            if (!D2()) {
                                if (!this.y6 || this.T5.D != 0) {
                                    if (!this.E && this.A9 && this.i6) {
                                        if (this.T5.Y3()) {
                                            if ((this.T5.J4() && this.T5.y3()) || this.T5.k2) {
                                                return true;
                                            }
                                        } else {
                                            return true;
                                        }
                                    }
                                    if (!this.T5.I3() || this.T5.k.fwd_from.from_id != null) {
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

    public final void R3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.f != z) {
            this.f = z;
            O();
            if (z) {
                invalidate();
            }
        }
        hm hmVar = this.U0;
        float f4 = f - hmVar.M0;
        float measuredHeight = f2 - (getMeasuredHeight() - hmVar.w());
        float f5 = hmVar.O0;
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
        this.r = z2;
        hmVar.A1 = z2;
    }

    public final boolean S(MotionEvent motionEvent) {
        tx9 tx9Var;
        yd2 yd2Var;
        rd2 rd2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.B9 && this.m9 != null && (tx9Var = this.Y2) != null && (this.Ba != null || this.Ca != null)) {
            boolean contains = tx9Var.getBounds().contains((int) motionEvent.getX(), (int) R1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.Z2 = contains;
                if (contains) {
                    this.Y2.setHotspot((int) motionEvent.getX(), (int) R1(motionEvent));
                    this.Y2.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.Z2 && (rd2Var = this.kb) != null) {
                    if (this.X6) {
                        TLRPC.User user = this.La;
                        if (user != null && user.bot_inline_placeholder == null) {
                            rd2Var.z0(this, user.id);
                        } else {
                            String p = moc.p(user);
                            rd2 rd2Var2 = this.kb;
                            if (p == null) {
                                p = this.T5.k.via_bot_name;
                            }
                            rd2Var2.k0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.Ba;
                        if (user2 != null) {
                            rd2Var.c0(this, user2, motionEvent.getX(), R1(motionEvent));
                        } else {
                            TLRPC.Chat chat3 = this.Ca;
                            if (chat3 != null) {
                                TLRPC.MessageFwdHeader messageFwdHeader = this.T5.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    int i2 = messageFwdHeader.channel_post;
                                    chat = this.Ma;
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
                                yd2Var = this;
                                rd2Var.f2(yd2Var, chat2, i, this.h1, this.i1, false);
                                yd2Var.Y2.setState(StateSet.NOTHING);
                                yd2Var.Z2 = false;
                                return yd2Var.Z2;
                            }
                        }
                    }
                }
                yd2Var = this;
                yd2Var.Y2.setState(StateSet.NOTHING);
                yd2Var.Z2 = false;
                return yd2Var.Z2;
            }
            yd2Var = this;
            return yd2Var.Z2;
        }
        this.Z2 = false;
        return false;
    }

    public final void S0(Canvas canvas) {
        fc7 fc7Var;
        float f;
        fc7 fc7Var2 = this.T5;
        if ((fc7Var2 == null || !fc7Var2.A4()) && (fc7Var = this.T5) != null && !fc7Var.x4()) {
            fc7 fc7Var3 = this.T5;
            if (fc7Var3.D != 27 && !fc7Var3.w4() && this.m1 != null) {
                if (this.n1 || this.o1) {
                    xb7 xb7Var = this.L;
                    if (xb7Var != null) {
                        int i = xb7Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    ac7 ac7Var = this.K;
                    if (ac7Var != null && ac7Var.d.size() > 1) {
                        f = (getTop() + this.K.m.f) - getTranslationY();
                    } else {
                        f = y + this.Ab.k0;
                    }
                    canvas.translate(this.f7 - getCompactSideMenuShift(), f + this.jd);
                    this.m1.a(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final String S1(fc7 fc7Var) {
        if (this.E5) {
            return wi6.N0("PsaMessage_" + fc7Var.k.fwd_from.psa_type);
        }
        return wi6.M0(2131750516, null);
    }

    public final boolean S2(fc7 fc7Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = fc7Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            rd2 rd2Var = this.kb;
            if (rd2Var == null || rd2Var.P()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void S3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        aw9 aw9Var;
        fe2 fe2Var;
        cc7 cc7Var;
        fc7 fc7Var;
        this.Rc = i;
        this.Tc = i2;
        this.Uc = i3;
        this.L0 = i4;
        this.M0 = i5;
        this.Wc = f2;
        this.Vc = f;
        this.ub = i5;
        this.vb = i6;
        this.wb = i7;
        this.Sc = i8;
        if ((!this.L5.isEmpty() || (this.s != null && (fc7Var = this.T5) != null && fc7Var.D == 27)) && this.tb != f2) {
            invalidate();
        }
        this.tb = f2;
        if (i3 != this.M0 || f != this.N0) {
            this.N0 = f;
            this.M0 = i3;
        }
        if (this.T5 != null && p2() && this.T5.b6()) {
            invalidate();
        }
        fc7 fc7Var2 = this.T5;
        if (fc7Var2 != null && fc7Var2.C2 != null) {
            int i11 = i - this.u0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.T5.C2.size();
                fe2Var = this.Ab;
                if (i12 >= size || ((cc7) this.T5.C2.get(i12)).r(this.T5.C2, fe2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.T5.C2.size()) {
                float r = ((cc7) this.T5.C2.get(i13)).r(this.T5.C2, fe2Var);
                float l = cc7Var.f + r + cc7Var.l(fe2Var) + cc7Var.h;
                float f3 = i11;
                if (x2(r, l, f3, i11 + i2)) {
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
                if (this.Sa != null) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= this.Sa.a.size()) {
                            break;
                        }
                        wm wmVar = (wm) this.Sa.a.get(i17);
                        if (wmVar != null && wmVar.n) {
                            float y = (0.0f - getY()) - wmVar.r;
                            float y2 = (this.h - getY()) - wmVar.r;
                            Rect rect = wmVar.e;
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
        fc7 fc7Var3 = this.T5;
        if (fc7Var3 != null && (aw9Var = fc7Var3.z2) != null) {
            ArrayList arrayList = aw9Var.g;
            int i18 = i - this.u0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                wu9 wu9Var = (wu9) arrayList.get(i21);
                if (wu9Var.T || wu9Var.U) {
                    float f4 = wu9Var.P;
                    float f5 = i18 + i2;
                    if (x2(f4, wu9Var.J() + f4, i18, f5)) {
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
        ArrayList arrayList2 = this.T4;
        if (!arrayList2.isEmpty()) {
            int i22 = -1;
            int i23 = -1;
            for (int i24 = 0; i24 < arrayList2.size(); i24++) {
                wd2 wd2Var = (wd2) arrayList2.get(i24);
                int i25 = wd2Var.b + this.mb;
                if (x2(i25, i25 + wd2Var.c, this.Rc, i10 + this.Tc)) {
                    if (i23 == -1) {
                        i23 = i24;
                    }
                    i22 = i24;
                }
            }
            if (this.W4 != i22 || this.V4 != i23) {
                this.W4 = i22;
                this.V4 = i23;
                invalidate();
            }
        }
        float voiceHeaderShift = getVoiceHeaderShift();
        if (Math.abs(voiceHeaderShift - this.Vd) >= 0.5f) {
            this.Vd = voiceHeaderShift;
            invalidate();
        }
        if (this.a9) {
            if (Math.abs(this.l9 - Math.max(Math.min(bm.M(4.0f) + (-this.Sc), this.j9 - bm.M(42.0f)), bm.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        wf9 wf9Var = this.O;
        int i26 = wf9Var.c;
        boolean x2 = x2(i26, i26 + wf9Var.m, this.Rc, i9 + this.Tc);
        if (this.Y4 != x2) {
            this.Y4 = x2;
            invalidate();
        }
    }

    public final boolean T(MotionEvent motionEvent) {
        rd2 rd2Var;
        TLRPC.User user;
        TLRPC.Document document;
        if (this.B9 && this.m9 != null && this.Y2 != null && ((this.Ba != null || this.Ca != null) && this.Fa != null && this.Ia != null)) {
            boolean contains = this.e3.getBounds().contains((int) motionEvent.getX(), (int) R1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.f3 = contains;
                if (contains) {
                    this.e3.setHotspot((int) motionEvent.getX(), (int) R1(motionEvent));
                    this.e3.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.f3 && (rd2Var = this.kb) != null && (user = this.Ba) != null) {
                    Drawable drawable = this.Ia.f[0];
                    if (drawable instanceof qm) {
                        document = ((qm) drawable).e;
                    } else {
                        document = null;
                    }
                    rd2Var.B(this, user, document, this.Ha);
                    y2();
                }
                this.e3.setState(StateSet.NOTHING);
                this.f3 = false;
            }
            return this.f3;
        }
        this.f3 = false;
        return false;
    }

    public final void T0(Canvas canvas, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, boolean z3) {
        boolean z4;
        float M;
        int i;
        int u0;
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
        fe2 fe2Var = this.Ab;
        wf9 wf9Var = this.O;
        if (z) {
            if (!this.T5.Y3()) {
                yp7 yp7Var = p0c.y3;
                if (X3()) {
                    u0 = p0c.u0(p0c.ed, this.ic);
                } else {
                    if (z3) {
                        i = p0c.zb;
                    } else {
                        i = p0c.ed;
                    }
                    u0 = p0c.u0(i, this.ic);
                }
                yp7Var.a(u0);
                if (X3()) {
                    f7 = (getPhotoBottom() + this.w0) - bm.M(9.0f);
                } else {
                    if (!this.F && !this.E) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - bm.M(f6)) + f3;
                    if (this.Qb && !B2()) {
                        if (this.J) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (wf9Var.i(fe2Var.L1) + bm.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.T5.r1) {
                    i2 = bm.M(11.0f);
                }
                rg0.s(yp7Var, f4 + i2, f7 - bm.M(12.0f));
                yp7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, yp7Var.getBounds().centerX(), yp7Var.getBounds().centerY());
                }
                yp7Var.draw(canvas);
                yp7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.T5.Y3()) {
            if (!this.T5.r1) {
                i2 = bm.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (X3()) {
                M = (getPhotoBottom() + this.w0) - bm.M(21.5f);
            } else {
                if (!this.F && !this.E) {
                    f12 = 20.5f;
                }
                M = (f - bm.M(f12)) + f3;
                if (this.Qb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * wf9Var.i(fe2Var.L1);
                }
            }
            RectF rectF = this.f4;
            rectF.set(f11, M, bm.M(14.0f) + f11, bm.M(14.0f) + M);
            int alpha = p0c.Z1.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            p0c.Z1.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), p0c.Z1);
            p0c.Z1.setAlpha(alpha);
            Drawable f22 = f2("drawableMsgError");
            rg0.s(f22, f11 + bm.M(6.0f), M + bm.M(2.0f));
            f22.setAlpha(i3);
            f22.draw(canvas);
            f22.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final float T1(boolean z) {
        float f;
        mc9 mc9Var;
        float f2;
        if (!this.k1 && this.B6) {
            int i = this.C6;
            if (i >= 300) {
                f2 = 1.0f;
            } else {
                f2 = i / 300.0f;
            }
            f = f2 * 1.0f;
        } else {
            f = 1.0f;
        }
        if (!z && (mc9Var = this.r3) != null) {
            return (1.0f - mc9Var.k.f(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean T2(defpackage.fc7 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.T2(fc7):boolean");
    }

    public final void T3(int r25, defpackage.fc7 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.T3(int, fc7):void");
    }

    public final boolean U(defpackage.fc7 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.U(fc7):boolean");
    }

    public final void U0(Canvas canvas, float f) {
        int i;
        int i2;
        if (this.W8 == 3) {
            int M = bm.M(32.0f);
            if (this.s7 != null) {
                this.j9 -= bm.M(18.0f);
                M += bm.M(18.0f);
            }
            float f2 = this.i9;
            float f3 = this.j9 + M;
            RectF rectF = this.f4;
            rectF.set(f2, this.j9, bm.M(32.0f) + f2, f3);
            O3();
            float M2 = bm.M(16.0f);
            float M3 = bm.M(16.0f);
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i3 == 0 && this.Z8) {
                i = 2;
            } else {
                i = 1;
            }
            canvas.drawRoundRect(rectF, M2, M3, d2(f, i));
            Drawable Q0 = p0c.Q0("drawableCommentSticker");
            if (B2()) {
                Drawable drawable = this.ld;
                if (drawable == null) {
                    drawable = Q0.getConstantState().newDrawable().mutate();
                    this.ld = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.Na, this.ic), PorterDuff.Mode.SRC_IN));
                Q0 = this.ld;
            }
            rg0.s(Q0, this.i9 + bm.M(4.0f), this.j9 + bm.M(4.0f));
            if (i3 != 0) {
                Q0.setAlpha((int) (f * 255.0f));
                Q0.draw(canvas);
                Q0.setAlpha(255);
            } else {
                Q0.draw(canvas);
            }
            if (this.s7 != null) {
                TextPaint textPaint = p0c.y2;
                if (B2()) {
                    i2 = p0c.Na;
                } else {
                    i2 = p0c.Id;
                }
                textPaint.setColor(p0c.u0(i2, this.ic));
                p0c.y2.setAlpha((int) (f * 255.0f));
                fe2 fe2Var = this.Ab;
                if (fe2Var.V) {
                    if (fe2Var.W != null) {
                        canvas.save();
                        p0c.y2.setAlpha((int) ((1.0d - fe2Var.L1) * 255.0d * f));
                        canvas.translate(this.i9 + ((bm.M(32.0f) - fe2Var.Y) / 2), this.j9 + bm.M(30.0f));
                        fe2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    p0c.y2.setAlpha((int) (fe2Var.L1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.i9 + ((bm.M(32.0f) - this.A7) / 2), this.j9 + bm.M(30.0f));
                this.s7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final boolean U2() {
        if (this.U5 != null) {
            return this.X5;
        }
        return this.F;
    }

    public final void U3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.T5.Y3()) {
            TextPaint textPaint = p0c.i2;
            int i5 = p0c.Qc;
            textPaint.setColor(p0c.u0(i5, this.ic));
            p0c.r2.setColor(p0c.u0(i5, this.ic));
            p0c.j2.setColor(p0c.u0(i5, this.ic));
            p0c.k2.setColor(p0c.u0(i5, this.ic));
            p0c.l2.setColor(p0c.u0(i5, this.ic));
            TextPaint textPaint2 = p0c.r2;
            TextPaint textPaint3 = p0c.T2;
            TextPaint textPaint4 = p0c.U2;
            TextPaint textPaint5 = p0c.i2;
            TextPaint textPaint6 = p0c.j2;
            TextPaint textPaint7 = p0c.k2;
            TextPaint textPaint8 = p0c.l2;
            int u0 = p0c.u0(p0c.Sc, this.ic);
            textPaint8.linkColor = u0;
            textPaint7.linkColor = u0;
            textPaint6.linkColor = u0;
            textPaint5.linkColor = u0;
            textPaint4.linkColor = u0;
            textPaint3.linkColor = u0;
            textPaint2.linkColor = u0;
        } else {
            TextPaint textPaint9 = p0c.i2;
            int i6 = p0c.Pc;
            textPaint9.setColor(p0c.u0(i6, this.ic));
            p0c.r2.setColor(p0c.u0(i6, this.ic));
            p0c.j2.setColor(p0c.u0(i6, this.ic));
            p0c.k2.setColor(p0c.u0(i6, this.ic));
            p0c.l2.setColor(p0c.u0(i6, this.ic));
            TextPaint textPaint10 = p0c.r2;
            TextPaint textPaint11 = p0c.T2;
            TextPaint textPaint12 = p0c.U2;
            TextPaint textPaint13 = p0c.i2;
            TextPaint textPaint14 = p0c.j2;
            TextPaint textPaint15 = p0c.k2;
            TextPaint textPaint16 = p0c.l2;
            int u02 = p0c.u0(p0c.Rc, this.ic);
            textPaint16.linkColor = u02;
            textPaint15.linkColor = u02;
            textPaint14.linkColor = u02;
            textPaint13.linkColor = u02;
            textPaint12.linkColor = u02;
            textPaint11.linkColor = u02;
            textPaint10.linkColor = u02;
        }
        if (this.N1 != null) {
            byte b = this.M1;
            md2 md2Var = this.G4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.T5.Y3()) {
                        int u03 = p0c.u0(p0c.hc, this.ic);
                        int u04 = p0c.u0(p0c.ic, this.ic);
                        int i7 = p0c.kc;
                        md2Var.f(u03, u04, p0c.u0(i7, this.ic), p0c.u0(i7, this.ic), p0c.u0(p0c.jc, this.ic));
                    } else if (this.R1 && this.t8 != null) {
                        int b2 = p0c.b(p0c.u0(p0c.fe, this.ic), this.t8.h());
                        int b3 = p0c.b(p0c.u0(p0c.ge, this.ic), this.t8.h());
                        int i8 = p0c.ie;
                        md2Var.f(b2, b3, p0c.b(p0c.u0(i8, this.ic), this.t8.h()), p0c.b(p0c.u0(i8, this.ic), this.t8.h()), p0c.b(p0c.u0(p0c.he, this.ic), this.t8.h()));
                    } else {
                        int u05 = p0c.u0(p0c.fe, this.ic);
                        int u06 = p0c.u0(p0c.ge, this.ic);
                        int i9 = p0c.ie;
                        md2Var.f(u05, u06, p0c.u0(i9, this.ic), p0c.u0(i9, this.ic), p0c.u0(p0c.he, this.ic));
                    }
                }
            } else {
                boolean Y3 = this.T5.Y3();
                t9a t9aVar = this.H4;
                if (Y3) {
                    t9aVar.e(p0c.u0(p0c.lc, this.ic), p0c.u0(p0c.nc, this.ic), p0c.u0(p0c.mc, this.ic));
                    int u07 = p0c.u0(p0c.hc, this.ic);
                    int u08 = p0c.u0(p0c.ic, this.ic);
                    int i10 = p0c.kc;
                    md2Var.f(u07, u08, p0c.u0(i10, this.ic), p0c.u0(i10, this.ic), p0c.u0(p0c.jc, this.ic));
                } else if (this.R1 && this.t8 != null) {
                    t9aVar.e(p0c.b(p0c.u0(p0c.je, this.ic), this.t8.h()), p0c.b(p0c.u0(p0c.le, this.ic), this.t8.h()), p0c.b(p0c.u0(p0c.ke, this.ic), this.t8.h()));
                    int b4 = p0c.b(p0c.u0(p0c.fe, this.ic), this.t8.h());
                    int b5 = p0c.b(p0c.u0(p0c.ge, this.ic), this.t8.h());
                    int i11 = p0c.ie;
                    md2Var.f(b4, b5, p0c.b(p0c.u0(i11, this.ic), this.t8.h()), p0c.b(p0c.u0(i11, this.ic), this.t8.h()), p0c.b(p0c.u0(p0c.he, this.ic), this.t8.h()));
                } else if (B2()) {
                    int u09 = p0c.u0(p0c.je, this.ic);
                    t9aVar.e(u09, p0c.u0(p0c.le, this.ic), p0c.p1(2.2f, u09));
                    int u010 = p0c.u0(p0c.fe, this.ic);
                    int u011 = p0c.u0(p0c.ge, this.ic);
                    int i12 = p0c.ie;
                    md2Var.f(u010, u011, p0c.u0(i12, this.ic), p0c.u0(i12, this.ic), p0c.u0(p0c.he, this.ic));
                } else {
                    t9aVar.e(p0c.u0(p0c.je, this.ic), p0c.u0(p0c.le, this.ic), p0c.u0(p0c.ke, this.ic));
                    int u012 = p0c.u0(p0c.fe, this.ic);
                    int u013 = p0c.u0(p0c.ge, this.ic);
                    int i13 = p0c.ie;
                    md2Var.f(u012, u013, p0c.u0(i13, this.ic), p0c.u0(i13, this.ic), p0c.u0(p0c.he, this.ic));
                }
            }
        }
        fc7 fc7Var = this.T5;
        if (fc7Var.D == 5) {
            TextPaint textPaint17 = p0c.N2;
            if (B2()) {
                if (this.T5.Y3()) {
                    i3 = p0c.dc;
                } else {
                    i3 = p0c.Yd;
                }
            } else {
                i3 = p0c.Tc;
            }
            int u014 = p0c.u0(i3, this.ic);
            boolean J2 = J2();
            fc7 fc7Var2 = this.T5;
            if (J2) {
                if (fc7Var2.Y3()) {
                    i4 = p0c.Yb;
                } else {
                    i4 = p0c.Zd;
                }
            } else if (fc7Var2.Y3()) {
                i4 = p0c.dc;
            } else {
                i4 = p0c.Yd;
            }
            textPaint17.setColor(fp2.f(getVideoTranscriptionProgress(), u014, p0c.u0(i4, this.ic)));
        } else if (this.F6) {
            if (fc7Var.b6()) {
                p0c.N2.setColor(p0c.u0(p0c.Tc, this.ic));
            } else {
                p0c.N2.setColor(p0c.u0(p0c.Vd, this.ic));
            }
        } else if (fc7Var.Y3()) {
            TextPaint textPaint18 = p0c.N2;
            if (J2()) {
                i2 = p0c.Yb;
            } else {
                i2 = p0c.dc;
            }
            textPaint18.setColor(p0c.u0(i2, this.ic));
        } else {
            TextPaint textPaint19 = p0c.N2;
            if (J2()) {
                i = p0c.Zd;
            } else {
                i = p0c.Yd;
            }
            textPaint19.setColor(p0c.u0(i, this.ic));
        }
    }

    public final boolean V(MotionEvent motionEvent) {
        byte b;
        xb7 xb7Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!C2() || this.T5.D == 16) && (((b = this.M1) != 5 && b != 1) || (xb7Var = this.L) == null || (xb7Var.l & 4) != 0)) {
            int i3 = this.T5.D;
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
                int R1 = (int) R1(motionEvent);
                int action = motionEvent.getAction();
                Drawable[] drawableArr = this.J2;
                if (action == 0) {
                    fc7 fc7Var = this.T5;
                    if (fc7Var.D == 16) {
                        boolean T4 = fc7Var.T4();
                        int i4 = this.V3;
                        if (x >= i4) {
                            if (wi6.a0) {
                                M = 0;
                            } else {
                                M = this.g7 - bm.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!T4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= bm.M(i + 30) + i5 && R1 >= this.W3 - bm.M(14.0f)) {
                                if (R1 <= bm.M(50.0f) + this.W3) {
                                    this.c4 = true;
                                    this.L2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.V3;
                                        if (wi6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.g7 - bm.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!T4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = bm.M(i2) + i7;
                                        Drawable[] drawableArr2 = p0c.A4;
                                        int x2 = xr1.x(2, M3, drawableArr2[T4 ? 1 : 0]);
                                        int m = xr1.m(2, this.W3, drawableArr2[T4 ? 1 : 0]);
                                        drawableArr[0].setBounds(x2 - bm.M(20.0f), m - bm.M(20.0f), bm.M(20.0f) + x2, bm.M(20.0f) + m);
                                        drawableArr[0].setHotspot(x, R1);
                                        drawableArr[0].setState(this.N2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.V3 - bm.M(20.0f)) {
                        if (x <= bm.M(20.0f) + this.V3 && R1 >= this.W3 - bm.M(4.0f)) {
                            if (R1 <= bm.M(30.0f) + this.W3) {
                                this.c4 = true;
                                invalidate();
                                return true;
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (this.c4) {
                        if (this.T5.D == 16 && (drawable2 = drawableArr[0]) != null) {
                            drawable2.setState(StateSet.NOTHING);
                        }
                        this.c4 = false;
                        playSoundEffect(0);
                        this.kb.p2(this, this.V3, this.W3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.T5.D == 16 && this.c4 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, R1);
                }
            }
        }
        return false;
    }

    public final void V0(android.graphics.Canvas r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.V0(android.graphics.Canvas, float):void");
    }

    public final String V1(long j) {
        TLRPC.Chat M0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.d6;
        if (i > 0) {
            TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(j));
            if (Z1 != null) {
                return moc.r(Z1);
            }
            return null;
        } else if (i < 0 && (M0 = pk7.u1(i2).M0(Long.valueOf(-j))) != null) {
            return M0.title;
        } else {
            return null;
        }
    }

    public final boolean V2() {
        if (this.U5 != null) {
            return this.W5;
        }
        return this.E;
    }

    public final boolean V3() {
        ac7 ac7Var;
        fc7 fc7Var = this.T5;
        if (fc7Var != null && !fc7Var.t1 && !fc7Var.A4()) {
            xb7 xb7Var = this.L;
            if ((xb7Var == null || ((ac7Var = this.K) != null && ac7Var.i && (xb7Var.l & 8) == 0)) && !this.Ab.x0) {
                if (!this.x || !fc7.b5(this.T5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean W(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.W(android.view.MotionEvent):boolean");
    }

    public final void W0(Canvas canvas, float f, float f2, float f3) {
        this.ne = false;
        if (m2() && D2() && this.m9 != null && f3 > 0.0f) {
            float M = bm.M(40.0f);
            float compactAvatarColumnWidth = f - getCompactAvatarColumnWidth();
            float height = ((this.m9.getHeight() / 2.0f) + f2) - bm.M(11.0f);
            this.me.set(compactAvatarColumnWidth, height, compactAvatarColumnWidth + M, height + M);
            ImageReceiver imageReceiver = this.F7;
            float f4 = imageReceiver.L0;
            float f5 = imageReceiver.M0;
            float f6 = imageReceiver.N0;
            float f7 = imageReceiver.O0;
            float alpha = imageReceiver.getAlpha();
            boolean z = imageReceiver.R0;
            imageReceiver.t0(true, false);
            imageReceiver.g0(compactAvatarColumnWidth, height, M, M);
            imageReceiver.setAlpha(f3);
            imageReceiver.g(canvas);
            imageReceiver.g0(f4, f5, f6, f7);
            imageReceiver.setAlpha(alpha);
            imageReceiver.t0(z, false);
            this.ne = true;
            float f8 = (M / 2.0f) + compactAvatarColumnWidth;
            if (this.Ec) {
                this.Ec = false;
                float f9 = this.Gc;
                xd2 xd2Var = this.N6;
                if (xd2Var != null) {
                    xd2Var.f.set(f8, f9, this.Fc, height - bm.M(3.0f));
                    xd2 xd2Var2 = this.N6;
                    RectF rectF = xd2Var2.f;
                    Matrix matrix = xd2Var2.j;
                    canvas.getMatrix(matrix);
                    matrix.mapRect(rectF);
                    this.N6.g = this.Cc.getColor();
                    if (this.M6 != 511) {
                        return;
                    }
                }
                Path path = this.Dc;
                float f10 = this.Fc;
                float M2 = bm.M(7.0f);
                path.rewind();
                path.moveTo(f8, height - bm.M(3.0f));
                path.lineTo(f8, f9 + M2);
                path.quadTo(f8, f9, M2 + f8, f9);
                path.lineTo(f10, f9);
                canvas.drawPath(this.Dc, this.Cc);
            }
        }
    }

    public final float W1(boolean z) {
        int compactAvatarColumnDp;
        a73 a73Var;
        float f = this.be;
        fc7 fc7Var = this.T5;
        if (fc7Var != null && !fc7Var.Y3()) {
            if (z) {
                if (!this.n1) {
                    if (this.o1) {
                        a73Var = a73.i;
                    }
                } else {
                    a73Var = a73.g;
                }
                this.r1 = (int) Math.ceil(a73Var.getInterpolation(this.p1) * bm.M(35.0f));
                if (this.T5.D == 36) {
                    if (bm.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.r1 = 0;
                    }
                }
            }
            f += this.r1;
            if (B2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.c7 && this.L != null) {
                if (m3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                return (bm.M(71 - compactAvatarColumnDp) * this.e7) + f;
            }
        }
        return f;
    }

    public final boolean W2() {
        if (this.Qb && this.Rb) {
            return true;
        }
        return false;
    }

    public final boolean W3() {
        if (!C2()) {
            if ((this.K == null || (this.L.l & 4) != 0) && !this.R1) {
                fc7 fc7Var = this.T5;
                if (fc7Var != null) {
                    if (!fc7Var.k2 && !fc7Var.A4()) {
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

    public final boolean X(MotionEvent motionEvent) {
        qo8 V1;
        rd2 rd2Var = this.kb;
        if (rd2Var == null) {
            V1 = null;
        } else {
            V1 = rd2Var.V1();
        }
        qo8 qo8Var = V1;
        int i = 0;
        if (this.T5 != null) {
            hm hmVar = this.U0;
            if (hmVar.D() && qo8Var != null && !this.T5.C4() && !this.T5.M2() && ((!fc7.V4(this.T5.k) || this.K5) && !this.Qb && !this.T5.P2() && ((!this.T5.e3() || fc7.D3(this.T5.k)) && !this.T5.y5()))) {
                fc7 fc7Var = this.T5;
                c1b c1bVar = this.ia;
                if (c1bVar != null) {
                    Integer num = (Integer) c1bVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return qo8Var.b(motionEvent, this, hmVar, fc7Var, i);
            }
        }
        return false;
    }

    public final void X0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.X0(android.graphics.Canvas):void");
    }

    public final TLObject X1(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.d6;
        if (i > 0) {
            return pk7.u1(i2).Z1(Long.valueOf(j));
        }
        if (i < 0) {
            return pk7.u1(i2).M0(Long.valueOf(-j));
        }
        return null;
    }

    public final boolean X2() {
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.c5()) {
            return false;
        }
        return true;
    }

    public final boolean X3() {
        fc7 fc7Var;
        fc7 fc7Var2;
        byte b = this.Nb;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!B2()) {
            if (!v4() && ((!this.F6 || ((this.p3 != null && !this.w1) || (!this.O.p && ((fc7Var2 = this.T5) == null || (!fc7Var2.S2() && !this.T5.q4()))))) && ((fc7Var = this.T5) == null || fc7Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    public final void Y() {
        zr8 zr8Var;
        zr8 zr8Var2;
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.c4()) {
            ee2 ee2Var = this.x2;
            if (ee2Var != null && (zr8Var2 = ee2Var.n) != null) {
                zr8Var2.d();
            }
            ee2 ee2Var2 = this.x2;
            if (ee2Var2 != null && (zr8Var = ee2Var2.m) != null) {
                zr8Var.d();
            }
        }
    }

    public final void Y0(Canvas canvas) {
        float f;
        float f2;
        yd2 yd2Var;
        Canvas canvas2;
        int i = 0;
        this.Ec = false;
        if (this.Kc || this.Lc) {
            xb7 xb7Var = this.L;
            if (xb7Var == null || (xb7Var.c == 0 && xb7Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                we.setColor(compactHeaderColor);
                xe.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                if (this.I) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float compactHeaderTextShrink = (getCompactHeaderTextShrink() * 0.6f) + bm.M(f);
                if (m2() && this.E && !D2()) {
                    f2 = bm.M(2.0f);
                } else {
                    float O = bm.O(-0.5f);
                    if (m2()) {
                        i = bm.M(1.0f);
                    }
                    f2 = i + O;
                }
                float f3 = compactHeaderTextShrink - f2;
                if (this.Kc) {
                    yd2Var = this;
                    canvas2 = canvas;
                    yd2Var.a1(canvas2, this.Hc, compactLeft, f3, compactHeaderColor);
                    f3 += bm.M(24.0f);
                } else {
                    yd2Var = this;
                    canvas2 = canvas;
                }
                if (yd2Var.Lc) {
                    yd2Var.a1(canvas2, yd2Var.Ic, compactLeft, f3, compactHeaderColor);
                }
            }
        }
    }

    public final ImageReceiver Y1(int i) {
        TLRPC.PollAnswer pollAnswer;
        zr8 zr8Var;
        zr8 zr8Var2;
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.D == 17) {
            if (i == -2) {
                ee2 ee2Var = this.x2;
                if (ee2Var != null && (zr8Var2 = ee2Var.m) != null) {
                    return zr8Var2.b;
                }
                return null;
            } else if (i == -3) {
                ee2 ee2Var2 = this.x2;
                if (ee2Var2 != null && (zr8Var = ee2Var2.n) != null) {
                    return zr8Var.b;
                }
                return null;
            } else {
                ArrayList arrayList = this.T4;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        wd2 wd2Var = (wd2) obj;
                        xr8 xr8Var = wd2Var.x;
                        if (xr8Var != null && (pollAnswer = wd2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return xr8Var.c;
                        }
                    }
                }
            }
        }
        dk5 dk5Var = this.a6;
        if (dk5Var != null) {
            ArrayList arrayList2 = dk5Var.c;
            bk5 bk5Var = dk5Var.b;
            if (bk5Var != null && i >= 0 && i < bk5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) dk5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((ck5) arrayList2.get(i3)).G == messageExtendedMedia) {
                        return ((ck5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.U0;
    }

    public final boolean Y2() {
        fc7 fc7Var;
        if (this.d7 && (fc7Var = this.T5) != null && !fc7Var.Y3() && this.L == null && !B2()) {
            return true;
        }
        return false;
    }

    public final void Y3(int i, boolean z, boolean z2) {
        float f;
        float f2 = 0.0f;
        if (i == -1 || i == 0) {
            if (this.u5 != z) {
                this.u5 = z;
                if (!z2) {
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    this.v5 = f;
                } else {
                    invalidate();
                }
            } else {
                return;
            }
        }
        if ((i != -1 && i != 1) || this.I5 == z) {
            return;
        }
        this.I5 = z;
        if (!z2) {
            if (z) {
                f2 = 1.0f;
            }
            this.J5 = f2;
            return;
        }
        setInvalidatesParent(true);
        invalidate();
    }

    public final void Z(boolean z) {
        fc7 fc7Var;
        boolean z2;
        fc7 fc7Var2;
        byte[] bArr;
        ee2 ee2Var = this.x2;
        if (ee2Var != null && ee2Var.k != null && (fc7Var = this.T5) != null && fc7Var.c4()) {
            TLRPC.MessageMedia q1 = fc7.q1(this.T5);
            boolean z3 = false;
            if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) q1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            ns8 ns8Var = this.x2.k;
            if (z2) {
                pia B = pia.B(this.d6);
                if (this.T5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + fc7Var2.H1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            mn0 mn0Var = ns8Var.f;
            if (mn0Var.f != z3) {
                mn0Var.a(z3, z);
            }
        }
    }

    public final float Z1(int i) {
        wd2 wd2Var;
        if (i >= 0) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                int i2 = ((wd2) arrayList.get(i)).b;
                int i3 = this.mb;
                float f = i2 + i3;
                fe2 fe2Var = this.Ab;
                if (fe2Var.u2) {
                    float f2 = fe2Var.L1;
                    f += ((1.0f - f2) * fe2Var.v2) + (i3 * f2);
                    if (this.T5.z5()) {
                        f -= this.mb;
                    }
                }
                if (fe2Var.x0) {
                    f += fe2Var.k0;
                }
                return f + wd2Var.c + bm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void Z3() {
        hm hmVar = this.U0;
        a4((hmVar.N0 / 2.0f) + hmVar.L0, (hmVar.O0 / 2.0f) + hmVar.M0);
    }

    @Override
    public final boolean a() {
        ac7 ac7Var = this.K;
        if ((ac7Var == null || !ac7Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean a0(MotionEvent motionEvent) {
        sd2 sd2Var;
        sd2 sd2Var2;
        sd2 sd2Var3;
        sd2 sd2Var4;
        rd2 rd2Var;
        int i;
        yd2 yd2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.Kc && !this.Lc) {
            if (this.V7 != null && (rd2Var = this.kb) != null && rd2Var.h0()) {
                float x = motionEvent.getX();
                float R1 = R1(motionEvent);
                boolean b6 = this.T5.b6();
                int i2 = this.Z7;
                if (b6) {
                    i = Math.max(this.c8, this.e8) + i2;
                } else {
                    i = this.T6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.Z7 && x <= i) {
                        float f = this.a8;
                        if (R1 >= f && R1 <= f + this.b8) {
                            this.j8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.n8 = x;
                            this.o8 = getY() + R1;
                            tx9 tx9Var = this.cb;
                            if (tx9Var != null) {
                                tx9Var.setHotspot(x, R1);
                                this.k8 = false;
                                this.l8 = true;
                                postDelayed(new hd2(this, (byte) 3), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            b61 b61Var = this.Xa;
                            if (b61Var != null) {
                                b61Var.c(true);
                                this.ab = x;
                                this.bb = R1;
                            }
                            t();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.j8) {
                            n();
                            this.j8 = false;
                            tx9 tx9Var2 = this.cb;
                            if (tx9Var2 != null) {
                                if (!this.k8) {
                                    tx9Var2.setState(new int[]{16842919, 16842910});
                                    post(new hd2(this, (byte) 4));
                                } else {
                                    tx9Var2.setState(new int[0]);
                                }
                                this.k8 = false;
                                this.l8 = false;
                                invalidate();
                            }
                            b61 b61Var2 = this.Xa;
                            if (b61Var2 != null) {
                                b61Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Pa;
                            rd2 rd2Var2 = this.kb;
                            if (z) {
                                if (rd2Var2 != null) {
                                    TLRPC.Chat chat = this.Ma;
                                    if (chat != null) {
                                        rd2Var2.f2(this, chat, this.T5.k.fwd_from.channel_post, this.h1, this.i1, false);
                                        yd2Var = this;
                                    } else {
                                        yd2Var = this;
                                        TLRPC.User user = yd2Var.Ka;
                                        if (user != null) {
                                            rd2Var2.c0(yd2Var, user, yd2Var.h1, yd2Var.i1);
                                        } else if (yd2Var.Na != null) {
                                            rd2Var2.Y0(yd2Var);
                                        }
                                    }
                                }
                            } else {
                                yd2Var = this;
                                if (rd2Var2 != null && (yd2Var.T5.H2() || yd2Var.T5.o4() || yd2Var.R7 || ((message = yd2Var.T5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    yd2Var.kb.L(yd2Var, yd2Var.T5.R1(), x, R1, false);
                                }
                            }
                        }
                    } else {
                        yd2Var = this;
                        if (motionEvent.getAction() == 3) {
                            yd2Var.j8 = false;
                            yd2Var.k8 = false;
                            tx9 tx9Var3 = yd2Var.cb;
                            if (tx9Var3 != null) {
                                tx9Var3.setState(new int[0]);
                            }
                            yd2Var.invalidate();
                            b61 b61Var3 = yd2Var.Xa;
                            if (b61Var3 != null) {
                                b61Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= yd2Var.Z7 && x <= i) {
                                float f2 = yd2Var.a8;
                                if (R1 >= f2 && R1 <= f2 + yd2Var.b8) {
                                    if (yd2Var.cb != null && yd2Var.l8) {
                                        if (Math.sqrt(Math.pow((yd2Var.getY() + R1) - yd2Var.o8, 2.0d) + Math.pow(x - yd2Var.n8, 2.0d)) > 0.75d) {
                                            yd2Var.l8 = false;
                                        }
                                    }
                                }
                            }
                            yd2Var.j8 = false;
                            yd2Var.k8 = false;
                            yd2Var.l8 = false;
                            tx9 tx9Var4 = yd2Var.cb;
                            if (tx9Var4 != null) {
                                tx9Var4.setState(new int[0]);
                            }
                            yd2Var.invalidate();
                            b61 b61Var4 = yd2Var.Xa;
                            if (b61Var4 != null) {
                                b61Var4.c(false);
                            }
                        }
                    }
                    return yd2Var.j8;
                }
                yd2Var = this;
                return yd2Var.j8;
            }
        } else {
            float x2 = motionEvent.getX();
            float R12 = R1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.kb != null) {
                    if (this.Kc && (sd2Var4 = this.Hc) != null && O2(sd2Var4, x2, R12)) {
                        sd2Var2 = this.Hc;
                    } else if (this.Lc && (sd2Var3 = this.Ic) != null && O2(sd2Var3, x2, R12)) {
                        sd2Var2 = this.Ic;
                    } else {
                        sd2Var2 = null;
                    }
                    if (sd2Var2 != null && (sd2Var2.a || this.kb.h0())) {
                        this.Nc = sd2Var2;
                        sd2Var2.e.c(true);
                        tx9 tx9Var5 = sd2Var2.p;
                        if (tx9Var5 != null) {
                            tx9Var5.setHotspot(x2, R12);
                            sd2Var2.p.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        t();
                        return true;
                    }
                }
            } else if (action == 1) {
                sd2 sd2Var5 = this.Nc;
                if (sd2Var5 != null) {
                    n();
                    r3();
                    playSoundEffect(0);
                    if (sd2Var5.a) {
                        TLRPC.Chat chat2 = this.Ma;
                        if (chat2 != null) {
                            this.kb.f2(this, chat2, this.T5.k.fwd_from.channel_post, this.h1, this.i1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Ka;
                        rd2 rd2Var3 = this.kb;
                        if (user2 != null) {
                            rd2Var3.c0(this, user2, this.h1, this.i1);
                            return true;
                        }
                        rd2Var3.Y0(this);
                        return true;
                    }
                    this.kb.L(this, this.T5.R1(), x2, R12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    r3();
                } else if (action == 2 && (sd2Var = this.Nc) != null && !O2(sd2Var, x2, R12)) {
                    n();
                    r3();
                }
                if (this.Nc != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a1(Canvas canvas, sd2 sd2Var, float f, float f2, int i) {
        boolean z;
        float f3;
        float f4;
        int p1;
        float f5;
        int i2;
        int intrinsicHeight;
        RectF rectF;
        float M;
        StaticLayout staticLayout;
        int i3;
        float lineLeft;
        int i4;
        int i5;
        Layout layout;
        int i6;
        xd2 xd2Var;
        boolean z2;
        StaticLayout staticLayout2;
        float f6 = f2;
        int M2 = bm.M(16.0f);
        boolean z3 = sd2Var.a;
        ImageReceiver imageReceiver = sd2Var.b;
        RectF rectF2 = sd2Var.d;
        if (!z3 && m2() && D2() && this.m9 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f6 -= bm.M(1.0f);
            f4 = 4.0f;
            f3 = 1.0f;
            float f7 = M2;
            rectF2.set(f - bm.M(4.0f), f6, (((f - bm.M(4.0f)) + sd2Var.o) - f7) - bm.M(6.0f), f7 + f6);
        } else {
            f3 = 1.0f;
            f4 = 4.0f;
            rectF2.set(f, f6, sd2Var.o + f, M2 + f6);
        }
        if (sd2Var.i != null && (staticLayout2 = sd2Var.h) != null) {
            rectF2.bottom += staticLayout2.getLineBottom(1) - sd2Var.h.getLineBottom(0);
        }
        canvas.save();
        float a = sd2Var.e.a(0.02f);
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        int i7 = sd2Var.n;
        if (this.N6 != null) {
            p1 = p0c.p1(0.15f, i);
        } else if (i7 != 0) {
            if (I2()) {
                f5 = 0.16f;
            } else {
                f5 = 0.11f;
            }
            p1 = p0c.p1(f5, i7);
        } else {
            p1 = p0c.p1(0.83f, p0c.u0(p0c.sd, this.ic));
        }
        tx9 tx9Var = sd2Var.p;
        if (tx9Var == null) {
            sd2Var.q = p1;
            tx9 W = p0c.W(p1, 12, 12);
            sd2Var.p = W;
            W.setCallback(this);
        } else if (sd2Var.q != p1) {
            sd2Var.q = p1;
            p0c.F1(tx9Var, p1, true);
        }
        sd2Var.p.setBounds((int) (rectF2.left - bm.M(8.0f)), (int) (rectF2.top - bm.M(f4)), (int) (rectF2.right + bm.M(8.0f)), (int) (rectF2.bottom + bm.M(f4)));
        if (z3 || l3(2)) {
            sd2Var.p.draw(canvas);
        }
        if (!z3 && l3(2)) {
            int i8 = sd2Var.n;
            if (i8 == 0) {
                i8 = i;
            }
            rd2 rd2Var = this.kb;
            if (rd2Var != null && rd2Var.s1(this, 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            b1(canvas, sd2Var, i8, z2);
        }
        if (this.Oc == null) {
            this.Oc = getContext().getResources().getDrawable(2131232346).mutate();
        }
        if (z3) {
            i2 = p0c.u0(p0c.h8, this.ic);
        } else {
            i2 = sd2Var.n;
            if (i2 == 0) {
                i2 = i;
            }
        }
        Drawable drawable = this.Oc;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(i2, mode));
        int intrinsicWidth = this.Oc.getIntrinsicWidth();
        float f8 = M2;
        float f9 = f8 / 2.0f;
        float f10 = f + f9;
        int i9 = (int) (f10 - (intrinsicWidth / 2.0f));
        int i10 = (int) (((M2 - intrinsicHeight) / 2.0f) + f6);
        int i11 = i9 + intrinsicWidth;
        boolean z4 = z;
        int intrinsicHeight2 = i10 + this.Oc.getIntrinsicHeight();
        this.Oc.setBounds(i9, i10, i11, intrinsicHeight2);
        if (!z3 && (xd2Var = this.N6) != null) {
            xd2Var.a.set(rectF2);
            xd2 xd2Var2 = this.N6;
            rectF = rectF2;
            RectF rectF3 = xd2Var2.a;
            Matrix matrix = xd2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF3);
            if (!z4) {
                this.N6.d.set(i9, i10, i11, intrinsicHeight2);
                xd2 xd2Var3 = this.N6;
                RectF rectF4 = xd2Var3.d;
                Matrix matrix2 = xd2Var3.j;
                canvas.getMatrix(matrix2);
                matrix2.mapRect(rectF4);
            }
        } else {
            rectF = rectF2;
        }
        canvas.save();
        float f11 = f3 / a;
        canvas.scale(f11, f11, rectF.centerX(), rectF.centerY());
        if (!z3) {
            canvas.scale(-1.0f, f3, f10, f6 + f9);
            if (l3(16) && !z4) {
                this.Oc.draw(canvas);
            }
        } else {
            Drawable drawable2 = this.Bc;
            if (drawable2 == null) {
                drawable2 = getContext().getResources().getDrawable(2131231117).mutate();
                this.Bc = drawable2;
            }
            drawable2.setColorFilter(new PorterDuffColorFilter(i2, mode));
            int M3 = bm.M(15.0f);
            int i12 = (int) (f10 - (M3 / 2.0f));
            int i13 = (int) (((M2 - M3) / 2.0f) + f6);
            this.Bc.setBounds(i12, i13, i12 + M3, M3 + i13);
            this.Bc.draw(canvas);
        }
        canvas.restore();
        if (z4) {
            float f12 = f6 + f9;
            if (this.Cc == null) {
                Paint paint = new Paint(1);
                this.Cc = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.Cc.setStrokeCap(Paint.Cap.ROUND);
                this.Cc.setStrokeJoin(Paint.Join.ROUND);
            }
            this.Cc.setStrokeWidth(bm.M(2.0f));
            boolean I2 = I2();
            int i14 = sd2Var.n;
            Paint paint2 = this.Cc;
            float f13 = 0.45f;
            if (i14 != 0) {
                if (!I2) {
                    f13 = 0.4f;
                }
                paint2.setColor(p0c.p1(f13, i14));
            } else {
                int u0 = p0c.u0(p0c.z6, this.ic);
                if (!I2) {
                    f13 = 0.35f;
                }
                paint2.setColor(p0c.p1(f13, u0));
            }
            this.Ec = true;
            this.Fc = f - bm.M(f4);
            this.Gc = f12;
        }
        if (z4) {
            M = f;
        } else {
            M = f + f8 + bm.M(1.0f);
        }
        if (sd2Var.f != null) {
            we.setColor(i2);
            Z0(canvas, sd2Var.f, M, f6);
            we.setColor(i);
            M += bm.M(f4) + O1(sd2Var.f);
        }
        if (sd2Var.m) {
            imageReceiver.g0(M, f6, f8, f8);
            imageReceiver.setAlpha(1.0f);
            if (z3 || l3(4)) {
                imageReceiver.g(canvas);
            }
            M += bm.M(5.0f) + M2;
        }
        StaticLayout staticLayout3 = sd2Var.g;
        if (staticLayout3 != null) {
            if (z3) {
                staticLayout3.getPaint().setColor(i2);
            } else if (sd2Var.n != 0) {
                staticLayout3.getPaint().setColor(sd2Var.n);
            }
            if (!z3 && this.N6 != null) {
                float height = ((M2 - sd2Var.g.getHeight()) / 2.0f) + f6;
                this.N6.b.set(M, height, sd2Var.g.getLineWidth(0) + M, sd2Var.g.getHeight() + height);
                xd2 xd2Var4 = this.N6;
                RectF rectF5 = xd2Var4.b;
                Matrix matrix3 = xd2Var4.j;
                canvas.getMatrix(matrix3);
                matrix3.mapRect(rectF5);
                this.N6.h = sd2Var.g;
            }
            if (z3 || l3(4)) {
                Z0(canvas, sd2Var.g, M, f6);
            }
            if (z3 || sd2Var.n != 0) {
                sd2Var.g.getPaint().setColor(i);
            }
            M += bm.M(f4) + O1(sd2Var.g);
        }
        if (sd2Var.h != null) {
            if (!z3 && this.N6 != null) {
                float height2 = ((M2 - staticLayout.getHeight()) / 2.0f) + f6;
                this.N6.c.set(M, height2, sd2Var.h.getLineWidth(0) + M, sd2Var.h.getHeight() + height2);
                xd2 xd2Var5 = this.N6;
                RectF rectF6 = xd2Var5.c;
                Matrix matrix4 = xd2Var5.j;
                canvas.getMatrix(matrix4);
                matrix4.mapRect(rectF6);
            }
            canvas.save();
            int i15 = sd2Var.j;
            if (i15 > 0) {
                lineLeft = M - i15;
                i3 = 0;
            } else {
                i3 = 0;
                lineLeft = M - sd2Var.h.getLineLeft(0);
            }
            canvas.translate(lineLeft, ((M2 - sd2Var.h.getLineBottom(i3)) / 2.0f) + f6);
            if (z3) {
                int color = sd2Var.h.getPaint().getColor();
                sd2Var.h.getPaint().setColor(i2);
                sd2Var.h.draw(canvas);
                sd2Var.h.getPaint().setColor(color);
            } else if (l3(8)) {
                int i16 = sd2Var.n;
                if (i16 != 0) {
                    i4 = fp2.f(0.75f, i, i16);
                } else {
                    i4 = i;
                }
                sd2Var.h.getPaint().setColor(i4);
                int i17 = sd2Var.j;
                AtomicReference atomicReference = this.Pc;
                ArrayList arrayList = this.lc;
                if (i17 > 0 && sd2Var.h != null && sd2Var.k != null && !arrayList.isEmpty() && ((layout = (Layout) atomicReference.get()) == null || !layout.getText().toString().equals(sd2Var.h.getText().toString()) || layout.getWidth() != sd2Var.h.getWidth() || layout.getHeight() != sd2Var.h.getHeight())) {
                    CharSequence text = sd2Var.h.getText();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        int i18 = 0;
                        hzb[] hzbVarArr = (hzb[]) spanned.getSpans(0, spanned.length(), hzb.class);
                        int length = hzbVarArr.length;
                        int i19 = 0;
                        while (i19 < length) {
                            hzb hzbVar = hzbVarArr[i19];
                            if (hzbVar.b()) {
                                i6 = i4;
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i18), spanned.getSpanStart(hzbVar), spanned.getSpanEnd(hzbVar), spanned.getSpanFlags(hzbVar));
                                spannableStringBuilder.removeSpan(hzbVar);
                            } else {
                                i6 = i4;
                            }
                            i19++;
                            i4 = i6;
                            i18 = 0;
                        }
                    }
                    i5 = i4;
                    atomicReference.set(x(spannableStringBuilder, sd2Var.h.getPaint(), sd2Var.h.getWidth(), sd2Var.k, sd2Var.l));
                } else {
                    i5 = i4;
                }
                int i20 = i5;
                d1b.g(this, this.n0, i20, -bm.M(2.0f), atomicReference, 0, sd2Var.h, arrayList, canvas, false);
                bn.drawAnimatedEmojis(canvas, sd2Var.h, this.Ta, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, M1(2, i20));
                sd2Var.h.getPaint().setColor(i);
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final float a2(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                int i2 = ((wd2) arrayList.get(i)).b;
                int i3 = this.mb;
                float f = i2 + i3;
                fe2 fe2Var = this.Ab;
                if (fe2Var.u2) {
                    float f2 = fe2Var.L1;
                    f += ((1.0f - f2) * fe2Var.v2) + (i3 * f2);
                    if (this.T5.z5()) {
                        f -= this.mb;
                    }
                }
                if (fe2Var.x0) {
                    f += fe2Var.k0;
                }
                return f - bm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final boolean a3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.a3():boolean");
    }

    public final void a4(float f, float f2) {
        yd2 yd2Var;
        hm hmVar = this.U0;
        this.ha = (float) Math.sqrt(Math.pow(hmVar.O0, 2.0d) + Math.pow(hmVar.N0, 2.0d));
        fc7 fc7Var = this.T5;
        if (!fc7Var.O0 && this.ea == 0.0f) {
            if (fc7Var.D == 3) {
                fc7Var.M1 = true;
                fc7Var.Q0 = true;
                yd2Var = this;
                yd2Var.J3(fc7Var, this.K, this.F, this.E, this.G, this.H);
                fc7 fc7Var2 = yd2Var.T5;
                fc7Var2.Q0 = false;
                fc7Var2.M1 = false;
                if (yd2Var.K != null) {
                    yd2Var.Q0.n(false, 0.0f);
                }
            } else {
                yd2Var = this;
            }
            yd2Var.fa = f;
            yd2Var.ga = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(u7f.a(yd2Var.ha * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(a73.j);
            duration.addUpdateListener(new a02(yd2Var, (byte) 8));
            duration.addListener(new qd2(yd2Var, (byte) 0));
            duration.start();
        }
    }

    @Override
    public final void b(boolean z, boolean z2) {
        this.Qa = z;
        if (z) {
            this.Ra = z2;
        } else {
            this.Ra = false;
        }
    }

    public final boolean b0(MotionEvent motionEvent) {
        fc7 fc7Var = this.T5;
        if (fc7Var == null || fc7Var.z2 == null || fc7Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
        motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
        aw9 aw9Var = this.T5.z2;
        rd2 rd2Var = this.kb;
        aw9Var.E = this;
        aw9Var.F = rd2Var;
        boolean L = aw9Var.L(motionEvent);
        motionEvent.offsetLocation(this.o0, topicSeparatorTopPadding);
        return L;
    }

    public final void b1(Canvas canvas, sd2 sd2Var, int i, boolean z) {
        ci6 ci6Var;
        ci6 ci6Var2;
        ci6 ci6Var3;
        if (!z) {
            if (sd2Var.s && (ci6Var3 = sd2Var.r) != null) {
                ci6Var3.a();
            }
        } else if (!sd2Var.s && (ci6Var = sd2Var.r) != null) {
            ci6Var.c = -1L;
            ci6Var.b = -1L;
        }
        sd2Var.s = z;
        float[] fArr = sd2Var.t;
        RectF rectF = sd2Var.d;
        if (!z && ((ci6Var2 = sd2Var.r) == null || !ci6Var2.d())) {
            ci6 ci6Var4 = sd2Var.r;
            if (ci6Var4 != null) {
                ci6Var4.b = -1L;
                return;
            }
            return;
        }
        ci6 ci6Var5 = sd2Var.r;
        if (ci6Var5 == null) {
            ci6Var5 = new ci6();
            sd2Var.r = ci6Var5;
            ci6Var5.D = true;
            ci6Var5.t = 3.5f;
            ci6Var5.u = 0.5f;
        }
        ci6Var5.h(p0c.p1(0.1f, i), p0c.p1(0.3f, i), p0c.p1(0.3f, i), p0c.p1(1.25f, i));
        Arrays.fill(fArr, bm.M(12.0f));
        RectF rectF2 = bm.P;
        rectF2.set(rectF.left - bm.M(6.0f), rectF.top - bm.M(4.0f), rectF.right + bm.M(6.0f), rectF.bottom + bm.M(4.0f));
        sd2Var.r.f(rectF2);
        sd2Var.r.j(fArr);
        sd2Var.r.x.setStrokeWidth(bm.M(1.0f));
        sd2Var.r.draw(canvas);
        invalidate();
    }

    public final int b2(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((wd2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final boolean b3() {
        fc7 fc7Var = this.T5;
        aw9 aw9Var = fc7Var.z2;
        if (fc7Var.D == 36 && aw9Var != null) {
            ArrayList arrayList = aw9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof hx9)) {
                return true;
            }
        }
        return false;
    }

    public final boolean b4() {
        rd2 rd2Var;
        if (getCurrentMessagesGroup() == null && (rd2Var = this.kb) != null && rd2Var.x2() != null && this.kb.x2().y(this.T5)) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(float f) {
        fc7 fc7Var = this.T5;
        if (fc7Var == null) {
            return;
        }
        fc7Var.b0 = f;
        MediaController.y().f0(this.T5, f);
        l4();
    }

    public final boolean c0(int i, MotionEvent motionEvent) {
        int i2;
        d1b d1bVar;
        int i3;
        int i4;
        dc7 dc7Var;
        dc7 dc7Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        ac7 ac7Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.T5.F2() && (ac7Var = this.K) != null && !ac7Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof yd2) {
                        yd2 yd2Var = (yd2) childAt;
                        ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                        xb7 currentPosition = yd2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.K.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && yd2Var != this) {
                                motionEvent.offsetLocation(getLeft() - yd2Var.getLeft(), getTop() - yd2Var.getTop());
                                boolean c0 = yd2Var.c0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - yd2Var.getLeft()), -(getTop() - yd2Var.getTop()));
                                return c0;
                            }
                        }
                    }
                }
            }
            if (!this.S5) {
                int x = (int) motionEvent.getX();
                int R1 = (int) R1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                fe2 fe2Var = this.Ab;
                if (actionMasked == 0) {
                    int i11 = this.o0;
                    if (x >= i11 && R1 >= (i7 = this.u0)) {
                        fc7 fc7Var = this.T5;
                        if (x <= i11 + fc7Var.w2 && R1 <= fc7Var.i6(fe2Var) + i7) {
                            ArrayList arrayList = this.T5.C2;
                            for (int i12 = 0; i12 < arrayList.size() && ((cc7) arrayList.get(i12)).r(this.T5.C2, fe2Var) <= R1; i12++) {
                                cc7 cc7Var = (cc7) arrayList.get(i12);
                                if (cc7Var.n()) {
                                    i8 = (int) this.T5.y2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = cc7Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    d1b d1bVar2 = (d1b) obj;
                                    boolean z2 = z;
                                    if (d1bVar2.getBounds().contains((x - this.o0) + i8, (int) ((R1 - this.u0) - cc7Var.r(this.T5.C2, fe2Var)))) {
                                        this.R5 = d1bVar2;
                                        return z2;
                                    }
                                    z = z2;
                                }
                            }
                        }
                    }
                    boolean z3 = z;
                    if (this.p3 != null) {
                        float f = x;
                        float f2 = this.v3;
                        if (f >= f2) {
                            float f3 = R1;
                            float f4 = this.w3;
                            if (f3 >= f4 && f <= f2 + dc7Var.c && f3 <= f4 + dc7Var.c(fe2Var)) {
                                ArrayList arrayList3 = this.p3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((cc7) arrayList3.get(i14)).r(this.p3.f, fe2Var) <= f3; i14++) {
                                    cc7 cc7Var2 = (cc7) arrayList3.get(i14);
                                    if (cc7Var2.n()) {
                                        i6 = (int) this.p3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = cc7Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        d1b d1bVar3 = (d1b) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (d1bVar3.getBounds().contains((int) ((f - this.v3) + i6), (int) ((f3 - this.w3) - cc7Var2.r(this.p3.f, fe2Var)))) {
                                            this.R5 = d1bVar3;
                                            return z3;
                                        }
                                        arrayList3 = arrayList5;
                                        f = f5;
                                    }
                                }
                            }
                        }
                    }
                    if (this.t3 != null) {
                        float f6 = x;
                        float f7 = this.x5;
                        if (f6 >= f7) {
                            float f8 = R1;
                            float f9 = this.y5;
                            if (f8 > f9 && f6 <= f7 + dc7Var2.c && f8 <= f9 + dc7Var2.c(fe2Var)) {
                                ArrayList arrayList6 = this.t3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((cc7) arrayList6.get(i16)).r(this.t3.f, fe2Var) <= f8; i16++) {
                                    cc7 cc7Var3 = (cc7) arrayList6.get(i16);
                                    if (cc7Var3.n()) {
                                        i5 = (int) this.t3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = cc7Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        d1b d1bVar4 = (d1b) obj3;
                                        if (d1bVar4.getBounds().contains((int) ((f6 - this.x5) + i5), (int) ((f8 - this.y5) - cc7Var3.r(this.t3.f, fe2Var)))) {
                                            this.R5 = d1bVar4;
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
                } else if (actionMasked == 1 && this.R5 != null) {
                    playSoundEffect(0);
                    this.nc.rewind();
                    dc7 dc7Var3 = this.t3;
                    if (dc7Var3 != null) {
                        ArrayList arrayList8 = dc7Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            cc7 cc7Var4 = (cc7) obj4;
                            ArrayList arrayList9 = cc7Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((d1b) obj5).getBounds();
                                this.nc.addRect(bounds.left, cc7Var4.r(this.t3.f, fe2Var) + bounds.top, bounds.right, cc7Var4.r(this.t3.f, fe2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    dc7 dc7Var4 = this.p3;
                    if (dc7Var4 != null) {
                        ArrayList arrayList10 = dc7Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            cc7 cc7Var5 = (cc7) obj6;
                            ArrayList arrayList11 = cc7Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((d1b) obj7).getBounds();
                                this.nc.addRect(bounds2.left, cc7Var5.r(this.p3.f, fe2Var) + bounds2.top, bounds2.right, cc7Var5.r(this.p3.f, fe2Var) + bounds2.bottom, Path.Direction.CW);
                            }
                        }
                    } else {
                        ArrayList arrayList12 = this.T5.C2;
                        if (arrayList12 != null) {
                            int size8 = arrayList12.size();
                            int i22 = 0;
                            while (i22 < size8) {
                                Object obj8 = arrayList12.get(i22);
                                i22++;
                                cc7 cc7Var6 = (cc7) obj8;
                                ArrayList arrayList13 = cc7Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((d1b) obj9).getBounds();
                                    this.nc.addRect(bounds3.left, cc7Var6.r(this.T5.C2, fe2Var) + bounds3.top, bounds3.right, cc7Var6.r(this.T5.C2, fe2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.nc;
                    RectF rectF = this.f4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.S5 = true;
                    this.R5.q = new hd2(this, (byte) 9);
                    dc7 dc7Var5 = this.t3;
                    if (dc7Var5 != null) {
                        ArrayList arrayList14 = dc7Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            cc7 cc7Var7 = (cc7) obj10;
                            if (cc7Var7.n()) {
                                i4 = (int) this.t3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = cc7Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((d1b) obj11).j((x - this.x5) + i4, (R1 - cc7Var7.r(this.t3.f, fe2Var)) - this.y5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    dc7 dc7Var6 = this.p3;
                    if (dc7Var6 != null) {
                        ArrayList arrayList16 = dc7Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            cc7 cc7Var8 = (cc7) obj12;
                            if (cc7Var8.n()) {
                                i3 = (int) this.p3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = cc7Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((d1b) obj13).j((x - this.v3) + i3, (R1 - cc7Var8.r(this.p3.f, fe2Var)) - this.w3, sqrt, false);
                                x = x;
                            }
                        }
                    } else {
                        ArrayList arrayList18 = this.T5.C2;
                        if (arrayList18 != null) {
                            int size14 = arrayList18.size();
                            int i28 = 0;
                            while (i28 < size14) {
                                Object obj14 = arrayList18.get(i28);
                                i28++;
                                cc7 cc7Var9 = (cc7) obj14;
                                if (cc7Var9.n()) {
                                    i2 = (int) this.T5.y2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = cc7Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((d1b) obj15).j((x - this.o0) + i2, (R1 - cc7Var9.r(this.T5.C2, fe2Var)) - this.u0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof bi9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof yd2) {
                                yd2 yd2Var2 = (yd2) childAt2;
                                ArrayList arrayList20 = yd2Var2.lc;
                                if (yd2Var2.getMessageObject() != null && yd2Var2.getMessageObject().R1() == getMessageObject().i1() && !arrayList20.isEmpty()) {
                                    ((d1b) arrayList20.get(0)).q = new jc2(this, yd2Var2, (byte) 5);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((d1b) obj16).j(d1bVar.getBounds().centerX(), d1bVar.getBounds().centerY(), sqrt, false);
                                    }
                                }
                            }
                        }
                    }
                    this.R5 = null;
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final void c1(android.graphics.Canvas r53, boolean r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.c1(android.graphics.Canvas, boolean):void");
    }

    public final boolean c3() {
        hx9 u4 = u4();
        if (u4 != null) {
            long j = this.rc;
            long j2 = 0;
            if (j != 0) {
                kfd kfdVar = u4.g0;
                if (kfdVar != null) {
                    j2 = kfdVar.t;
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

    @Override
    public final void computeScroll() {
        super.computeScroll();
        vk1 vk1Var = this.s;
        if (vk1Var != null) {
            vk1Var.b();
        }
    }

    @Override
    public final void d(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        rd2 rd2Var = this.kb;
        if (rd2Var != null) {
            rd2Var.c1(this, reactionCount, z, f, f2);
        }
    }

    public final boolean d0(MotionEvent motionEvent) {
        int[] spokenWords = getSpokenWords();
        if (spokenWords != null && this.p3 != null && !this.n1 && !b4()) {
            float x = motionEvent.getX();
            float R1 = R1(motionEvent);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        this.xc = -1;
                        return false;
                    }
                    if (this.xc >= 0) {
                        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                        if (Math.abs(x - this.yc) > scaledTouchSlop || Math.abs(R1 - this.zc) > scaledTouchSlop) {
                            this.xc = -1;
                            return false;
                        }
                        return true;
                    }
                    return false;
                }
                int i = this.xc;
                if (i >= 0) {
                    this.xc = -1;
                    if (J1(spokenWords, x, R1) == i) {
                        playSoundEffect(0);
                        fc7 fc7Var = this.T5;
                        if (fc7Var != null) {
                            long j = spokenWords[i + 2];
                            MediaController y = MediaController.y();
                            if (y.H(fc7Var)) {
                                y.g0(fc7Var, j);
                            } else if (this.R3 == 0) {
                                long j2 = fc7Var.f0;
                                if (j2 <= 0) {
                                    j2 = (long) (fc7Var.P0() * 1000.0d);
                                }
                                if (j2 > 0) {
                                    fc7Var.c0 = Utilities.l(((float) j) / ((float) j2));
                                }
                                E0(false);
                            }
                            invalidate();
                            return true;
                        }
                    }
                    return true;
                }
                return false;
            }
            int J1 = J1(spokenWords, x, R1);
            this.xc = J1;
            this.yc = x;
            this.zc = R1;
            if (J1 < 0) {
                return false;
            }
            return true;
        }
        this.xc = -1;
        return false;
    }

    public final void d1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.d1(android.graphics.Canvas):void");
    }

    public Paint d2(float f, int i) {
        return this.N.b(f, i);
    }

    public final void d3(int i, int i2) {
        xb7 xb7Var = this.L;
        float f = xb7Var.p;
        float f2 = xb7Var.r;
        this.oe = f - f2;
        this.pe = f2;
        this.qe = (int) xb7Var.q;
        this.re = (int) ((i * xb7Var.s) / (i2 / 1000.0f));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fc7 fc7Var;
        if (i == xw7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == xw7.n1) {
            setSpoilersSuppressed(true);
        } else if (i == xw7.G0) {
            TLRPC.User user = this.Ba;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.T5);
            }
        } else if (i == xw7.q4) {
            invalidate();
        } else if (i == xw7.Z2 && (fc7Var = this.T5) != null) {
            TLRPC.MessageMedia messageMedia = fc7Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                K3(fc7Var, this.K, this.F, this.E, this.G);
            }
        }
    }

    @Override
    public final void e(RectF rectF) {
        RectF rectF2 = this.ee;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final void e0() {
        byte b;
        fc7 fc7Var = this.T5;
        if (fc7Var != null) {
            TLRPC.MessageMedia r1 = fc7.r1(fc7Var.k);
            if ((r1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) r1).game_outcome != null && !this.R) {
                Drawable s = this.U0.s();
                if (s instanceof bd9) {
                    bd9 bd9Var = (bd9) s;
                    if ((bd9Var.l0 != null || bd9Var.X0) && !this.R && (b = bd9Var.K) != 1 && b == 2) {
                        if (!bd9Var.W0) {
                            float p = bd9Var.p();
                            if (bd9Var.T0 != null) {
                                p = bd9Var.b0 / bd9Var.Z0;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.R = true;
                        rd2 rd2Var = this.kb;
                        if (rd2Var != null) {
                            rd2Var.t1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void e1(Canvas canvas, float f) {
        if (!this.T5.A4() && !this.T5.Q4() && !this.R1 && !this.T1 && !this.U1) {
            return;
        }
        G1().a(canvas, f);
    }

    public final int e2(int i) {
        return p0c.u0(i, this.ic);
    }

    public final int e3(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.e3(int):int");
    }

    public final void e4(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                wd2 wd2Var = (wd2) arrayList.get(i);
                if (this.kb.Q0(this, wd2Var.t, !wd2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long E0 = fc7.E0(this.T5.k);
                    int i2 = this.d6;
                    long M = bf2.M(pk7.u1(i2).M0(Long.valueOf(E0)), pk7.u1(i2).N0(E0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) fc7.q1(this.T5);
                    int i3 = this.d6;
                    fc7.l6(i3, M, tL_messageMediaToDo, wd2Var.t.id, !wd2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!wd2Var.i) {
                        TLObject d2 = pk7.u1(i2).d2(M);
                        wd2Var.y.k(d2);
                        wd2Var.z.S(d2, wd2Var.y, null);
                        wd2Var.q = new dxb(qi3.l(d2), 12.0f, null);
                    }
                    this.k7[i].f(-1, !wd2Var.i, true);
                    if (this.B3 != null) {
                        if (!this.T5.Y3() && fc7.E0(this.T5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.B3.t(wi6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(fc7.C0(tL_messageMediaToDo)), qi3.k(znc.t0, this.T5.d1())), true, true);
                        } else {
                            this.B3.t(wi6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(fc7.C0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    wd2Var.i = !wd2Var.i;
                    invalidate();
                    return;
                }
                this.c5 = false;
            }
        }
    }

    @Override
    public final void f(Canvas canvas, float f) {
        if (this.ee == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.fe.rewind();
        this.fe.addRoundRect(this.ee, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.fe);
        if (L0()) {
            canvas.save();
            canvas.translate(0.0f, getPaddingTop());
            M0(canvas, true, false);
            canvas.restore();
        }
        draw(canvas);
        canvas.restore();
    }

    public final boolean f0(MotionEvent motionEvent) {
        if (!this.x8 || this.B8 == null || this.Za == null || this.kb == null) {
            return false;
        }
        float x = motionEvent.getX();
        float R1 = R1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.fb;
        if (action == 0) {
            if (rectF.contains(x, R1)) {
                this.Za.c(true);
                tx9 tx9Var = this.A8;
                if (tx9Var != null) {
                    tx9Var.setHotspot(x, R1);
                    this.A8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.Za.i && !rectF.contains(x, R1)) {
                this.Za.c(false);
                tx9 tx9Var2 = this.A8;
                if (tx9Var2 != null) {
                    tx9Var2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.Za.i) {
                this.kb.H(this);
            }
            this.Za.c(false);
            tx9 tx9Var3 = this.A8;
            if (tx9Var3 != null) {
                tx9Var3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.Za.c(false);
            tx9 tx9Var4 = this.A8;
            if (tx9Var4 != null) {
                tx9Var4.setState(new int[0]);
            }
        }
        return this.Za.i;
    }

    public final void f1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.f1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final Drawable f2(String str) {
        Drawable drawable;
        k0c k0cVar = this.ic;
        if (k0cVar != null) {
            drawable = k0cVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return p0c.Q0(str);
    }

    public final void f3(boolean z) {
        int currentBackgroundLeft;
        float f;
        int M;
        int extraTextX;
        int i;
        float f2;
        int M2;
        int currentBackgroundLeft2;
        boolean Y3 = this.T5.Y3();
        int i2 = 0;
        fe2 fe2Var = this.Ab;
        if (Y3) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.S6 + fe2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + bm.M(11.0f) + currentBackgroundLeft2;
            this.o0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.S6 + fe2Var.h0);
            } else {
                currentBackgroundLeft = getCurrentBackgroundLeft();
            }
            if (this.T5.D == 19) {
                M = 0;
            } else {
                if (!this.F6 && this.J) {
                    f = 11.0f;
                } else {
                    f = 17.0f;
                }
                M = bm.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.o0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.T1) {
            this.o0 = bm.M(11.0f) + extraTextX;
            int M3 = bm.M(14.0f) + this.mb;
            this.u0 = M3;
            StaticLayout staticLayout = this.g2;
            if (staticLayout != null) {
                this.u0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.U1) {
            int M4 = bm.M(14.0f) + this.mb;
            this.u0 = M4;
            StaticLayout staticLayout2 = this.g2;
            if (staticLayout2 != null) {
                this.u0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.T5.D == 19) {
            this.u0 = bm.M(6.0f) + this.mb;
            if (!this.T5.X3()) {
                this.o0 = getCurrentBackgroundLeft();
            } else {
                this.o0 -= bm.M(4.0f);
            }
        } else {
            int M5 = bm.M(8.0f) + this.mb;
            this.u0 = M5;
            fc7 fc7Var = this.T5;
            float f4 = 2.0f;
            if (fc7Var.D == 36) {
                if (this.w1 && this.p3 != null && b3()) {
                    this.u0 = nu9.w(7.0f, this.p3.b(), this.u0);
                } else {
                    aw9 aw9Var = this.T5.z2;
                    if (aw9Var != null && aw9Var.X()) {
                        int i3 = this.u0;
                        if (this.mb <= 0) {
                            f4 = -3.0f;
                        }
                        this.u0 = bm.M(f4) + i3;
                    }
                }
            } else {
                if (fc7Var.F2 && (i = hqa.V0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += bm.M(f4);
                    this.u0 = M5;
                }
                if (this.T5.F2 && this.mb > 0) {
                    this.u0 = bm.M(5.0f) + M5;
                }
            }
        }
        if (this.T5.A4()) {
            this.q0 = bm.M(14.0f) + this.u0;
        } else {
            boolean z2 = this.v1;
            int i4 = this.u0;
            if (z2) {
                this.q0 = bm.M(10.0f) + i4;
                this.u0 = nu9.w(13.0f, this.W1, this.u0);
                if (this.u2 && !this.U1 && !this.T5.F3()) {
                    this.u0 = bm.M(44.0f) + this.u0;
                }
            } else {
                this.q0 = bm.M(10.0f) + this.T5.i6(fe2Var) + i4;
            }
        }
        if (this.v1) {
            M2 = bm.M(10.0f) + this.T5.i6(fe2Var) + this.u0;
        } else {
            int i5 = this.q0 + this.W1;
            if (this.u2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = bm.M(f2) + i5;
            if (this.W1 <= 0) {
                f3 = -8.0f;
            }
            M2 = bm.M(f3) + M6;
        }
        this.r0 = M2;
        this.p0 = this.o0;
        if (this.T5.y2 != 0.0f && this.V7 != null) {
            int M7 = this.g7 - bm.M(31.0f);
            fc7 fc7Var2 = this.T5;
            int i6 = M7 - fc7Var2.w2;
            if (!this.h7) {
                int i7 = this.S9;
                if (fc7Var2.Y3()) {
                    i2 = 20;
                }
                i6 = vu8.C(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.o0 = (i6 - getExtraTimeX()) + this.o0;
            }
        }
    }

    public final void f4() {
        fc7 fc7Var;
        int i;
        boolean z;
        aw9 aw9Var;
        ArrayList arrayList;
        if (this.Zc && (fc7Var = this.T5) != null) {
            boolean z2 = false;
            if (fc7Var.Y1) {
                i = qm.f();
            } else {
                i = 0;
            }
            dc7 dc7Var = this.p3;
            if (dc7Var != null && (arrayList = dc7Var.f) != null) {
                this.Sa = bn.update(i, (View) this, false, this.Sa, (ArrayList<cc7>) arrayList);
            } else {
                rd2 rd2Var = this.kb;
                if (rd2Var != null && rd2Var.i()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Sa = bn.update(i, this, z, this.Sa, this.T5.C2);
            }
            fc7 fc7Var2 = this.T5;
            if (fc7Var2.D == 36 && (aw9Var = fc7Var2.z2) != null) {
                rd2 rd2Var2 = this.kb;
                if (rd2Var2 == null || !rd2Var2.i()) {
                    z2 = true;
                }
                aw9Var.v = z2;
                this.T5.z2.a0(i);
            }
        }
    }

    @Override
    public final void g(float f) {
        fc7 fc7Var = this.T5;
        if (fc7Var == null) {
            return;
        }
        fc7Var.b0 = f;
        fc7Var.i0 = (int) (fc7Var.P0() * f);
        l4();
    }

    public final boolean g0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.g0(android.view.MotionEvent):boolean");
    }

    public final void g1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        fc7 fc7Var = this.T5;
        if (fc7Var != null && !fc7Var.A4()) {
            float f3 = this.u0;
            fe2 fe2Var = this.Ab;
            if (fe2Var.m2) {
                float f4 = fe2Var.o2;
                float f5 = fe2Var.L1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (fe2Var.L1 != 1.0f && fe2Var.H0) {
                canvas.save();
                eb7 eb7Var = this.Q6;
                if (eb7Var != null) {
                    Rect bounds = eb7Var.getBounds();
                    if (this.T5.Y3() && !this.F6 && !this.F) {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(10.0f), bounds.bottom - bm.M(4.0f));
                    } else {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(4.0f), bounds.bottom - bm.M(4.0f));
                    }
                }
                lq7 lq7Var = this.bd;
                if (lq7Var != null && lq7Var.h) {
                    fc7 fc7Var2 = this.T5;
                    f1(this.o0, f, canvas, fc7Var2.C2, fc7Var2.y2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    f1(this.o0, f, canvas, fe2Var.I0, fe2Var.O0, false, 1.0f - fe2Var.L1, true, false, false, false);
                    fc7 fc7Var3 = this.T5;
                    f1(this.o0, f, canvas, fc7Var3.C2, fc7Var3.y2, true, fe2Var.L1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = fe2Var.E1;
            if (z && this.Q6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.v1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float z2 = ho4.z(1.0f, fe2Var.L1, this.T5.i6(fe2Var) * i2, f3);
                    float f6 = fe2Var.o2;
                    if (this.v1) {
                        i3 = 1;
                    }
                    f2 = z2;
                    f = f6 - ((this.T5.i6(fe2Var) * i3) * fe2Var.L1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(this.Q6.getBounds());
                if (this.T5.Y3() && !this.F6 && !this.F) {
                    rectF.left += bm.M(4.0f);
                    M = rectF.right - bm.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += bm.M(4.0f);
                    M = rectF.right - bm.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = fe2Var.o2;
                canvas.clipRect(f7, f8, M, this.T5.i6(fe2Var) + f8 + bm.M(4.0f));
                fc7 fc7Var4 = this.T5;
                f1(this.o0, f, canvas, fc7Var4.C2, fc7Var4.y2, false, 1.0f - fe2Var.L1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.Q6.getBounds());
                if (this.T5.Y3() && !this.F6 && !this.F) {
                    rectF.left += bm.M(4.0f);
                    M2 = rectF.right - bm.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += bm.M(4.0f);
                    M2 = rectF.right - bm.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.u0, M2, bm.M(4.0f) + this.T5.i6(fe2Var) + i);
                fc7 fc7Var5 = this.T5;
                f1(this.o0, f2, canvas, fc7Var5.C2, fc7Var5.y2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            fc7 fc7Var6 = this.T5;
            f1(this.o0, f, canvas, fc7Var6.C2, fc7Var6.y2, true, 1.0f, true, false, false, false);
        }
    }

    public final Paint g2(String str) {
        Paint paint;
        k0c k0cVar = this.ic;
        if (k0cVar != null) {
            paint = k0cVar.c(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return p0c.V0(str);
    }

    public final void g4(boolean r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.g4(boolean, boolean, boolean):void");
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new ed2(this);
    }

    public int getAdditionalPaddingHeight() {
        return this.gd;
    }

    public CharSequence getAdminAccessibilityText() {
        StaticLayout staticLayout = this.r9;
        if (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r9.getText());
        sn0[] sn0VarArr = (sn0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), sn0.class);
        for (int length = sn0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(sn0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(sn0VarArr[length]);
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
        if (this.yb) {
            return this.zb;
        }
        return super.getAlpha();
    }

    public defpackage.bn[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.getAnimatedEmojiSpans():bn[]");
    }

    public float getAnimationOffsetX() {
        return this.ce;
    }

    public ImageReceiver getAvatarImage() {
        if (this.J6) {
            return this.F7;
        }
        return null;
    }

    public wa7 getBackgroundDrawable() {
        return this.lb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        xb7 xb7Var = this.L;
        int i2 = 0;
        if (xb7Var != null) {
            int i3 = 4;
            if ((xb7Var.l & 4) == 0) {
                i = bm.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.L.l & 8) == 0) {
                fc7 fc7Var = this.T5;
                if (fc7Var != null && fc7Var.Y3()) {
                    i3 = 3;
                }
                i += bm.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.J;
        if (!z || !this.I) {
            if (z) {
                i2 = bm.M(1.0f);
            } else {
                i2 = bm.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.j7) - i2) + i;
        if (!this.F6) {
            if (this.I) {
                backgroundDrawableTop += bm.M(1.0f);
            }
            if (this.J) {
                return bm.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        fc7 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.Y3()) {
            boolean z = this.Qb;
            int i3 = this.i7 - this.g7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * bm.M(9.0f)));
            }
            if (this.F6) {
                i2 = bm.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Qb) {
            if (!Y2()) {
                if ((this.i6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || fc7.E0(messageObject.k) == 489000)) && this.J6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = bm.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * bm.M(6.0f)));
        } else {
            if (!Y2()) {
                if ((this.i6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || fc7.E0(messageObject.k) == 489000)) && this.J6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = bm.M(f2);
            if (!this.F6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + bm.M(f) + M;
        }
        ac7 ac7Var = this.K;
        if (ac7Var != null && !ac7Var.i && (i = this.L.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Qb) {
            if (this.J) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * bm.M(6.0f)));
            }
        } else if (!this.F6 && this.J) {
            return bm.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        fc7 fc7Var;
        fc7 fc7Var2;
        int i2 = this.g7;
        if (this.Qb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * bm.M(3.0f)));
            if (this.J && (fc7Var2 = this.T5) != null && fc7Var2.Y3()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * bm.M(6.0f)));
            }
            if (this.J && ((fc7Var = this.T5) == null || !fc7Var.Y3())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * bm.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.F6) {
                M = 0;
            } else {
                M = bm.M(3.0f);
            }
            i = i2 - M;
            if (!this.F6 && this.J) {
                i -= bm.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        xb7 xb7Var = this.L;
        int i2 = 0;
        if (xb7Var != null && (xb7Var.l & 4) == 0) {
            i = 0 - bm.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.I) {
            i2 = bm.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.F6 && this.I) {
            return i3 - bm.M(1.0f);
        }
        return i3;
    }

    public int getBackgroundHeight() {
        return this.ub;
    }

    public ImageReceiver getBlurredPhotoImage() {
        return this.V0;
    }

    public int getBottomActionPadding() {
        fe2 fe2Var = this.Ab;
        if (fe2Var.C1) {
            return bm.Y1(fe2Var.L1, fe2Var.B1, this.e0);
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
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.Y3()) {
            z = true;
        } else {
            z = false;
        }
        if (m3()) {
            if (this.L != null) {
                f2 = 73.0f;
            } else {
                fc7 fc7Var2 = this.T5;
                if (fc7Var2 != null && fc7Var2.k2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = bm.M(f2);
        } else {
            i = 0;
        }
        if (z && (U(this.T5) || this.L4)) {
            i2 = bm.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.L5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            fc7 fc7Var3 = this.T5;
            if (fc7Var3 != null && fc7Var3.Y3()) {
                M = (getMeasuredWidth() - widthForButtons) - bm.M(10.0f);
            } else {
                int i4 = this.S6;
                if (!this.F6 && !this.J) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + bm.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((dq0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.T != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.T.j()) - bm.M(18.0f))) / 2);
        }
        if (this.f0 != null) {
            backgroundDrawableLeft = Math.min(this.f7 - ((int) getCompactSideMenuShift()), backgroundDrawableLeft);
        }
        return Math.max(0, backgroundDrawableLeft);
    }

    @Override
    public int getBoundsRight() {
        int i;
        float f;
        int M;
        fc7 fc7Var = this.T5;
        if (fc7Var != null && !fc7Var.Y3() && (U(this.T5) || this.L4)) {
            i = bm.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.L5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            fc7 fc7Var2 = this.T5;
            if (fc7Var2 != null && fc7Var2.Y3()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - bm.M(10.0f);
            } else {
                int i2 = this.S6;
                if (!this.F6 && !this.J) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + bm.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                dq0 dq0Var = (dq0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (dq0Var.c * f2)) + M + ((int) (dq0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.T != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.T.j() + getParentWidth()) + bm.M(18.0f))) / 2);
        }
        if (this.f0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public dc7 getCaptionLayout() {
        return this.p3;
    }

    public float getCaptionX() {
        fe2 fe2Var = this.Ab;
        if (fe2Var.x0) {
            if (fe2Var.D0) {
                this.v3 += fe2Var.h0;
            } else if (fe2Var.t0) {
                float f = this.v3;
                float f2 = fe2Var.L1;
                this.v3 = ho4.z(1.0f, f2, fe2Var.r0, f * f2);
            } else if (!fc7.b5(this.T5.k) || !TextUtils.isEmpty(this.T5.z)) {
                this.v3 += fe2Var.h0;
            }
        }
        return this.v3;
    }

    public float getCaptionY() {
        float f = this.w3;
        fe2 fe2Var = this.Ab;
        if (fe2Var.x0) {
            if (fe2Var.D0) {
                return f - getTranslationY();
            }
            if (fe2Var.t0) {
                float f2 = fe2Var.L1;
                return ho4.z(1.0f, f2, fe2Var.s0, f * f2);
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
        int i = this.i7;
        if (hqa.V0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - bm.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean b6 = this.T5.b6();
        float f = this.Q9;
        if (b6) {
            intrinsicHeight = f2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = p0c.z3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactAvatarColumnDp() {
        if (m2()) {
            return 51;
        }
        return 0;
    }

    public int getCompactAvatarColumnWidth() {
        if (m2()) {
            return bm.M(51.0f);
        }
        return 0;
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (bm.S1()) {
            parentWidth = bm.S0();
        } else {
            parentWidth = getParentWidth();
        }
        return (((parentWidth - bm.M(32.0f)) - getCompactSideMenuWidth()) - getCompactAvatarColumnWidth()) - (getCompactWideInset() << 1);
    }

    public int getCompactLeft() {
        return getCompactAvatarColumnWidth() + (bm.M(16.0f) - Math.round(bm.O(0.75f))) + getCompactWideInset();
    }

    public int getCompactMessageSpacing() {
        xb7 xb7Var;
        int i;
        int i2;
        int i3 = 0;
        if (this.T5 == null || !C2() || ((xb7Var = this.L) != null && (xb7Var.l & 4) == 0)) {
            return 0;
        }
        if (!this.T5.Y3() && !this.je) {
            i = bm.M(-1.0f);
        } else {
            i = 0;
        }
        if (B2() && this.T5.W2() && !this.ke) {
            i2 = bm.M(8.0f);
        } else {
            i2 = 0;
        }
        if (this.le) {
            i2 /= 2;
        }
        int i4 = i + i2;
        if (this.T5.V2()) {
            i3 = bm.M(4.0f);
        }
        return i4 + i3;
    }

    public int getCompactRight() {
        return ((getMeasuredWidth() - bm.M(16.0f)) - getCompactSideMenuWidth()) - getCompactWideInset();
    }

    public int getCurrentBackgroundLeft() {
        eb7 eb7Var = this.Q6;
        if (eb7Var == null) {
            return 0;
        }
        int i = eb7Var.getBounds().left;
        if (!this.T5.Y3() && this.Ab.A0 != 1.0f) {
            boolean z = this.Qb;
            if ((z || !this.F6) && !this.J) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * bm.M(6.0f)));
                }
                return i - bm.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        eb7 eb7Var = this.Q6;
        if (eb7Var == null) {
            return getWidth();
        }
        int i = eb7Var.getBounds().right;
        if (this.T5.Y3() && this.Ab.A0 != 1.0f && (((z = this.Qb) || !this.F6) && !this.J)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * bm.M(6.0f)) + i);
            }
            return bm.M(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.Ca;
    }

    public ac7 getCurrentMessagesGroup() {
        return this.K;
    }

    public xb7 getCurrentPosition() {
        return this.L;
    }

    public TLRPC.User getCurrentUser() {
        return this.Ba;
    }

    public rd2 getDelegate() {
        return this.kb;
    }

    @Override
    public float getDeltaBottom() {
        return this.Ab.j0;
    }

    public float getDeltaLeft() {
        return this.Ab.h0;
    }

    public float getDeltaRight() {
        return this.Ab.i0;
    }

    public float getDeltaTop() {
        return this.Ab.k0;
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
        fe2 fe2Var = this.Ab;
        if (z) {
            Typeface typeface = bm.a;
            M2 = this.p0 - bm.M(10.0f);
        } else {
            if (this.U1) {
                Typeface typeface2 = bm.a;
                i = this.p0;
                M3 = bm.M(1.0f);
            } else if (this.T5.A4()) {
                Typeface typeface3 = bm.a;
                i = this.p0;
                M3 = bm.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.T5.Y3()) {
                    f = getExtraTextX() + bm.M(12.0f) + this.S6;
                    if (this.T5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.c8, this.e8) + f) + bm.M(14.0f)) - bm.q.x);
                    }
                } else {
                    boolean z2 = this.F6;
                    int i3 = this.S6;
                    if (z2) {
                        M = bm.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.J) {
                            f3 = 18.0f;
                        }
                        M = bm.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + fe2Var.h0) - bm.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (fe2Var != null) {
            f2 = fe2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.T5.Y3() && !this.F6 && !this.J) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - bm.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + bm.M(10.0f);
        if (Math.abs(this.c2) > 1) {
            i4 = ((M4 - bm.M(20.0f)) - this.b2) - this.c2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.Y1;
        fe2 fe2Var = this.Ab;
        if (!fe2Var.s2) {
            f = (-fe2Var.k0) + fe2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.p2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        fc7 fc7Var;
        xb7 xb7Var = this.L;
        if ((xb7Var == null || xb7Var.h) && (fc7Var = this.T5) != null) {
            return fc7Var.Q0();
        }
        return null;
    }

    public dc7 getExplanationLayout() {
        return this.t3;
    }

    public float getExplanationX() {
        return this.x5;
    }

    public float getExplanationY() {
        return this.y5;
    }

    public int getExtraInsetHeight() {
        int i;
        int i2 = this.z3;
        boolean o2 = o2();
        wf9 wf9Var = this.O;
        if (o2) {
            if (wf9Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += bm.M(i + 2) + this.s0.r;
        }
        if (this.C7) {
            i2 += getCommentButtonHeight();
        }
        if (!wf9Var.p) {
            this.T5.getClass();
            return i2 + wf9Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = hqa.V0;
        if (i >= 15) {
            return bm.M(2.0f);
        }
        if (i >= 11) {
            return bm.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!B2()) {
            if (!this.T5.Y3() && ((!this.F6 || this.p3 != null) && (i = hqa.V0) > 11)) {
                return bm.M((i - 11) / 1.5f);
            }
            if (!this.T5.Y3() && this.Rb && this.J6 && this.T5.D == 5) {
                return (int) ((bm.f3(this.c7, C2()) - bm.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        ae2 ae2Var = this.s0;
        if (ae2Var != null) {
            return ae2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        fc7 fc7Var = this.T5;
        if (fc7Var != null) {
            int i = fc7Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.h4;
                if (photoSize != null) {
                    return uf4.t(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.M1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return uf4.t(null, this.N1);
                }
                TLRPC.PhotoSize photoSize2 = this.h4;
                if (photoSize2 != null) {
                    return uf4.t(null, photoSize2);
                }
            } else if (!fc7Var.E0) {
                if (fc7Var.y0 && !TextUtils.isEmpty(fc7Var.k.attachPath)) {
                    return this.T5.k.attachPath;
                }
                if (!this.T5.w4() || (b = this.M1) == 3 || b == 5) {
                    return this.T5.W0();
                }
            }
        }
        return null;
    }

    public int getForwardNameCenterX() {
        TLRPC.User user = this.Ba;
        if (user != null && user.id == 0) {
            return (int) this.F7.q();
        }
        return (int) (this.L9 + this.J1);
    }

    public float getHighlightAlpha() {
        return T1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.getIconForCurrentState():int");
    }

    public float getLastTouchX() {
        return this.h1;
    }

    public float getLastTouchY() {
        return this.i1;
    }

    public int getLayoutHeight() {
        return this.j7;
    }

    public int getMaxNameWidth() {
        int min;
        int M;
        int i;
        int M2;
        fc7 fc7Var;
        fc7 fc7Var2;
        int i2;
        float f;
        int parentWidth;
        int compactAvatarColumnDp;
        xb7 xb7Var;
        if (B2() && this.K == null) {
            return getCompactContentWidth();
        }
        byte b = this.M1;
        if (b != 6 && b != 8 && (i2 = (fc7Var2 = this.T5).D) != 5) {
            ac7 ac7Var = this.K;
            int i3 = 0;
            if (ac7Var != null && !ac7Var.i) {
                if (bm.S1()) {
                    parentWidth = bm.S0();
                } else {
                    parentWidth = getParentWidth();
                }
                int i4 = 0;
                while (i3 < this.K.e.size()) {
                    if (((xb7) this.K.e.get(i3)).c != 0) {
                        break;
                    }
                    i4 = (int) (Math.ceil(((xb7Var.e + xb7Var.j) / 1000.0f) * parentWidth) + i4);
                    i3++;
                }
                if (this.c7) {
                    compactAvatarColumnDp = 71;
                } else if (m3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                return i4 - bm.M(compactAvatarColumnDp + 31);
            } else if (i2 == 19) {
                int i5 = fc7Var2.w2;
                int M3 = bm.q.x - bm.M(52.0f);
                if (this.J6) {
                    i3 = bm.M(48.0f);
                }
                return Math.max(i5, (int) ((M3 - i3) * 0.5f));
            } else {
                int i6 = this.g7;
                if (fc7Var2.o2 && fc7Var2.Y3() && U(this.T5)) {
                    i6 -= bm.M(25.0f);
                }
                if (this.F6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                return i6 - bm.M(f);
            }
        }
        float f2 = 42.0f;
        if (bm.S1()) {
            min = bm.S0();
            if (this.c7) {
                f2 = 71.0f;
            } else if (!m3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = bm.M(f2);
        } else {
            min = Math.min(getParentWidth(), bm.q.y);
            if (this.c7) {
                f2 = 71.0f;
            } else if (!m3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = bm.M(f2);
        }
        int i7 = min - M;
        fc7 fc7Var3 = this.T5;
        if (fc7Var3 != null && fc7Var3.o2 && fc7Var3.Y3() && U(this.T5)) {
            i7 -= bm.M(25.0f);
        }
        if (this.Rb && ((fc7Var = this.T5) == null || !fc7Var.d5())) {
            i = i7 - (this.g7 - (bm.f3(this.c7, C2()) - bm.u));
            M2 = bm.M(57.0f);
        } else if (this.c7 && (this.T5.D == 5 || this.M1 == 6)) {
            return this.g7 - bm.M(57.0f);
        } else {
            i = i7 - this.g7;
            M2 = bm.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        fe2 fe2Var = this.Ab;
        if (fe2Var.a2) {
            return bm.Y1(fe2Var.L1, fe2Var.Z1, this.X1);
        }
        return this.X1;
    }

    @Override
    public fc7 getMessageObject() {
        fc7 fc7Var = this.U5;
        if (fc7Var != null) {
            return fc7Var;
        }
        return this.T5;
    }

    public int getMiniIconForCurrentState() {
        int i = this.a4;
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
        float f = this.y9 + this.x9;
        int i2 = this.W6;
        if (i2 > 0) {
            i = i2 - bm.M(32.0f);
        } else {
            i = this.n9;
        }
        return (int) (f + i + bm.M(2.0f) + (bm.M(20.0f) / 2));
    }

    public int getNameStatusY() {
        int height;
        float f = this.z9;
        StaticLayout staticLayout = this.m9;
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
        return this.c6;
    }

    public float getPaddingTopAnimated() {
        return getTopicSeparatorTopPadding() + this.W + this.i0;
    }

    public int getParentWidth() {
        int i;
        fc7 fc7Var = this.T5;
        if (fc7Var == null) {
            fc7Var = this.U5;
        }
        if (fc7Var != null && fc7Var.t1 && (i = this.L0) > 0) {
            return i;
        }
        return bm.q.x;
    }

    public float getPhotoBottom() {
        if (v4()) {
            float f = this.tc;
            if (f > 0.0f) {
                return f;
            }
            return this.j7 - bm.M(5.0f);
        }
        dk5 dk5Var = this.a6;
        if (dk5Var != null) {
            return dk5Var.e + dk5Var.h;
        }
        return this.U0.w();
    }

    public ImageReceiver getPhotoImage() {
        return this.U0;
    }

    public ArrayList<wd2> getPollButtons() {
        return this.T4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().Y3()) {
            return (bm.M(3.0f) + this.i7) - this.g7;
        }
        if (this.d7) {
            return bm.M(82.0f);
        }
        if (m3()) {
            return bm.M(59.0f);
        }
        return getCompactAvatarColumnWidth() + bm.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.g7) - bm.M(15.0f);
    }

    public fc7 getPrimaryMessageObject() {
        fc7 fc7Var;
        fc7 fc7Var2 = this.T5;
        if (fc7Var2 != null && this.K != null && fc7Var2.F2()) {
            fc7Var = this.K.c();
        } else {
            fc7Var = null;
        }
        if (fc7Var != null) {
            return fc7Var;
        }
        return this.T5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.Q0;
    }

    public wf9 getReactionsLayout() {
        return this.O;
    }

    public int getRepliesCount() {
        ac7 ac7Var = this.K;
        if (ac7Var != null && !ac7Var.d.isEmpty()) {
            return ((fc7) this.K.d.get(0)).Q1();
        }
        return this.T5.Q1();
    }

    public k0c getResourcesProvider() {
        return this.ic;
    }

    public RectF getScrimBlockBounds() {
        return this.ee;
    }

    public t9a getSeekBarWaveform() {
        return this.H4;
    }

    public wja getServiceFill() {
        return this.N;
    }

    public float getSideButtonStartX() {
        return this.i9;
    }

    public float getSideButtonStartY() {
        return this.j9;
    }

    @Override
    public float getSlidingOffsetX() {
        return this.be;
    }

    public long getStarsPrice() {
        TLRPC.Message message;
        long j;
        TLRPC.Message message2;
        ac7 ac7Var = this.K;
        if (ac7Var != null) {
            ArrayList arrayList = ac7Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fc7 fc7Var = (fc7) obj;
                if (fc7Var != null && (message2 = fc7Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        fc7 fc7Var2 = this.T5;
        if (fc7Var2 == null || (message = fc7Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        fe2 fe2Var = this.Ab;
        if (fe2Var.z1) {
            return bm.Y1(fe2Var.L1, fe2Var.y1, this.W);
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
        return this.n4;
    }

    public float getTimeX() {
        int i;
        fe2 fe2Var = this.Ab;
        if (fe2Var.i1) {
            i = bm.Y1(fe2Var.L1, fe2Var.h1, this.U9);
        } else {
            i = this.U9;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (X3()) {
            if (this.C7) {
                i2 = B2() ? getCommentButtonHeight() : bm.M(41.3f);
            }
        } else if (this.T5.A4()) {
            i = -bm.M(48.0f);
            if (this.h7) {
                i -= bm.M(4.0f);
            }
            return h2(i);
        } else if (this.C7) {
            i2 = B2() ? getCommentButtonHeight() : bm.M(43.0f);
        }
        i = -i2;
        return h2(i);
    }

    public int getTopMediaOffset() {
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.D == 14) {
            return this.X1 + this.mb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        fe2 fe2Var = this.Ab;
        if (fe2Var.v1) {
            return bm.Y1(fe2Var.L1, fe2Var.u1, this.g0);
        }
        return this.g0;
    }

    public fe2 getTransitionParams() {
        return this.Ab;
    }

    public float getVideoTranscriptionProgress() {
        fc7 fc7Var;
        fe2 fe2Var = this.Ab;
        if (fe2Var != null && (fc7Var = this.T5) != null && fc7Var.q4()) {
            boolean z = fe2Var.m1;
            boolean z2 = this.L6;
            if (z) {
                float f = fe2Var.L1;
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
        return this.tb;
    }

    public float getVoiceHeaderTop() {
        return this.O3 - bm.M(10.0f);
    }

    public int getWidthForButtons() {
        fe2 fe2Var = this.Ab;
        if (fe2Var.O1) {
            return bm.Y1(fe2Var.L1, fe2Var.P1, this.N5);
        }
        return this.N5;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.T5.H0 = j;
        z0(j, j2);
        if (this.z1) {
            this.R0.n(true, min);
        } else {
            this.Q0.n(true, min);
        }
        byte b = this.M1;
        if (b != 3 && b != 5) {
            if (this.Z3 != 0) {
                if (this.a4 != 1) {
                    g4(false, false, false);
                }
            } else if (this.R3 != 1) {
                g4(false, false, false);
            }
        } else if (this.Z3 != 0) {
            if (this.a4 != 1) {
                g4(false, false, false);
            }
        } else if (this.R3 != 4) {
            g4(false, false, false);
        }
    }

    public final boolean h0(MotionEvent motionEvent) {
        ryb x2;
        boolean z;
        boolean z2;
        int M;
        int i;
        ae2 ae2Var;
        int M2;
        int extraTextX;
        int i2;
        ac7 ac7Var;
        rd2 rd2Var = this.kb;
        if (rd2Var != null && (x2 = rd2Var.x2()) != null && (x2.a() || x2.d())) {
            ArrayList arrayList = this.T5.C2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            aw9 aw9Var = this.T5.z2;
            if (aw9Var != null && !aw9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || l2() || z2) && ((this.k1 || this.K != null) && (this.K == null || this.kb.N()))) {
                if (this.T5.F2() && (ac7Var = this.K) != null && !ac7Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof yd2) {
                                yd2 yd2Var = (yd2) childAt;
                                ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                                xb7 currentPosition = yd2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.K.a && (currentPosition.l & B()) != 0 && (currentPosition.l & 1) != 0) {
                                    x2.c = (int) yd2Var.v3;
                                    x2.d = (int) yd2Var.w3;
                                    x2.a0(yd2Var);
                                    if (yd2Var == this) {
                                        return x2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - yd2Var.getLeft(), getTop() - yd2Var.getTop());
                                    boolean L = x2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - yd2Var.getLeft()), -(getTop() - yd2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    fc7 fc7Var = this.T5;
                    if (fc7Var != null && !fc7Var.t1 && (ae2Var = this.s0) != null && ae2Var.g != null && R1(motionEvent) >= this.r0) {
                        x2.r0 = false;
                        x2.t0 = true;
                        x2.v0 = false;
                        ac7 ac7Var2 = this.K;
                        if (ac7Var2 != null && !ac7Var2.i) {
                            i2 = (int) this.v3;
                        } else {
                            float f = 12.0f;
                            if (this.T5.Y3()) {
                                int extraTextX2 = getExtraTextX() + bm.M(12.0f) + this.S6;
                                if (this.T5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (bm.M(14.0f) + (Math.max(this.c8, this.e8) + extraTextX2)) - bm.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.F6;
                                int i4 = this.S6;
                                if (z3) {
                                    M2 = bm.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.J) {
                                        f = 18.0f;
                                    }
                                    M2 = bm.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.Ab.h0)) - bm.M(1.33f);
                        int i5 = this.r0;
                        x2.c = (bm.M(10.0f) + M3) - this.s0.o;
                        x2.d = bm.M(22.0f) + i5;
                    } else {
                        if (z2 && b3()) {
                            if (R1(motionEvent) < this.T5.z2.t() + this.u0) {
                                x2.r0 = false;
                                x2.t0 = false;
                                x2.v0 = true;
                                int i6 = this.o0;
                                int i7 = this.u0;
                                x2.c = i6;
                                x2.d = i7;
                            }
                        }
                        if (l2()) {
                            x2.r0 = false;
                            x2.t0 = false;
                            x2.v0 = false;
                            x2.c = (int) this.v3;
                            x2.d = (int) this.w3;
                        } else {
                            fc7 fc7Var2 = this.T5;
                            if (fc7Var2 != null && !fc7Var2.t1 && this.p2 != null && (!this.v1 ? R1(motionEvent) > this.Y1 : R1(motionEvent) < this.u0)) {
                                x2.r0 = true;
                                x2.t0 = false;
                                x2.v0 = false;
                                if (this.T1) {
                                    i = this.p0 - bm.M(10.0f);
                                } else {
                                    boolean z4 = this.U1;
                                    int i8 = this.p0;
                                    if (z4) {
                                        M = bm.M(1.0f);
                                    } else {
                                        M = bm.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = bm.M(10.0f) + i + this.a2;
                                int i9 = this.Y1;
                                x2.c = M4;
                                x2.d = i9;
                            } else if (z2) {
                                x2.r0 = false;
                                x2.t0 = false;
                                x2.v0 = true;
                                int i10 = this.o0;
                                int i11 = this.u0;
                                x2.c = i10;
                                x2.d = i11;
                            } else {
                                x2.r0 = false;
                                x2.t0 = false;
                                x2.v0 = false;
                                int i12 = this.o0;
                                int i13 = this.u0;
                                x2.c = i12;
                                x2.d = i13;
                            }
                        }
                    }
                    x2.a0(this);
                    return x2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public final void h1(android.graphics.Canvas r59, float r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.h1(android.graphics.Canvas, float):void");
    }

    public final float h2(float f) {
        float f2;
        float f3;
        if (G2() && this.R9 != null) {
            return getCompactNameTimeY();
        }
        if (F2() && this.R9 != null) {
            return getCompactAfterTextTimeY();
        }
        if (X3() && this.M1 != 7) {
            return ((getPhotoBottom() + this.w0) - bm.M(7.3f)) - this.R9.getHeight();
        }
        int i = this.j7;
        if (!this.F && !this.E) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - bm.M(f2)) - this.R9.getHeight()) + f;
        boolean z = this.Qb;
        fe2 fe2Var = this.Ab;
        if (z && !B2()) {
            if (this.J) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.O.i(fe2Var.L1) + bm.M(f3));
        }
        ac7 ac7Var = this.K;
        if (ac7Var != null) {
            zb7 zb7Var = ac7Var.m;
            float f4 = M + zb7Var.h;
            if (zb7Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (fe2Var.j0 - fe2Var.k0) + M;
    }

    public final void h4() {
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
        fc7 fc7Var = this.T5;
        int i9 = fc7Var.D;
        float f5 = 0.0f;
        fe2 fe2Var = this.Ab;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.M1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.S1) {
                int i11 = this.S6;
                if (!fc7Var.Y3()) {
                    f7 = 17.0f;
                }
                this.v3 = bm.M(f7) + i11 + this.u3;
                int i12 = this.v0 - this.x3;
                if (this.I) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - bm.M(f6)) - this.W1) - bm.M(17.0f);
                if (this.C7 && this.W8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.w3 = bm.V1(M, bm.M(9.0f) + this.mb, k3());
            } else {
                if (this.Qb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.T5.Y3()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.v3 = bm.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.S6;
                    if (!fc7Var.Y3() && !this.F6 && !this.J) {
                        f7 = 17.0f;
                    }
                    this.v3 = bm.M(f7) + i13 + this.u3;
                }
                int i14 = this.v0 - this.x3;
                if (this.I) {
                    f6 = 9.0f;
                }
                int M3 = i14 - bm.M(f6);
                if (this.C7 && this.W8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                wf9 wf9Var = this.O;
                if (!wf9Var.p) {
                    i6 = wf9Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.w3 = bm.V1(M, bm.M(9.0f) + this.mb, k3());
            }
        } else {
            if (fe2Var.g0) {
                f2 = fe2Var.n0;
                f3 = fe2Var.o0;
                f = fe2Var.q0;
            } else {
                hm hmVar = this.U0;
                float f8 = hmVar.L0;
                float f9 = hmVar.M0;
                f = hmVar.O0;
                f2 = f8;
                f3 = f9;
            }
            this.v3 = f2 + bm.M(5.0f) + this.u3;
            if (B2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (A2()) {
                    f4 = this.pe;
                } else if (this.K != null && this.L != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.v3 = compactLeft - f4;
            }
            M = f3 + f + bm.M(6.0f);
            float M4 = f + bm.M(6.0f);
            dc7 dc7Var = this.p3;
            if (dc7Var == null) {
                i = 0;
            } else {
                i = -dc7Var.b();
            }
            this.w3 = bm.V1(M4, i - bm.M(4.0f), k3()) + f3;
            z = false;
        }
        this.v3 += getExtraTextX();
        fc7 fc7Var2 = this.T5;
        if (fc7Var2 != null && (i2 = fc7Var2.D) != 0 && i2 != 24 && !fc7Var2.F3() && !this.T5.A4()) {
            if (z && o2()) {
                this.w3 -= (1.0f - k3()) * (bm.M(16.0f) + this.s0.r);
            }
            if (z) {
                ae2 ae2Var = this.s0;
                if (ae2Var != null) {
                    i4 = ae2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = bm.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            dc7 dc7Var2 = this.p3;
            if (dc7Var2 != null) {
                i10 = bm.M(4.0f) + dc7Var2.c(fe2Var);
            }
            this.r0 = (int) ((f10 + bm.Y1(k3(), i10, bm.M(6.0f))) - fe2Var.k0);
        }
        fc7 fc7Var3 = this.T5;
        if (fc7Var3 != null && fc7Var3.D == 17) {
            float f11 = this.w3;
            ee2 ee2Var = this.x2;
            if (ee2Var != null) {
                f5 = ee2Var.q;
            }
            this.w3 = f11 + f5;
        }
    }

    @Override
    public final boolean i() {
        ac7 ac7Var = this.K;
        if (ac7Var != null && ac7Var.i) {
            xb7 xb7Var = this.L;
            if (xb7Var != null && (xb7Var.l & 4) != 0) {
                return this.E;
            }
            return true;
        }
        return this.E;
    }

    public final boolean i0(MotionEvent motionEvent) {
        if (this.T5.A4() && this.T5.b1) {
            int x = (int) motionEvent.getX();
            int R1 = (int) R1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.k2 - bm.M(6.0f) && f <= this.k2 + this.i2 + bm.M(6.0f)) {
                    float f2 = R1;
                    if (f2 >= this.l2 - bm.M(2.0f) && f2 <= this.l2 + this.j2 + bm.M(2.0f)) {
                        b61 b61Var = this.n2;
                        if (b61Var != null) {
                            b61Var.c(true);
                        }
                        this.m2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.m2) {
                rd2 rd2Var = this.kb;
                if (rd2Var != null) {
                    rd2Var.J1();
                }
                b61 b61Var2 = this.n2;
                if (b61Var2 != null) {
                    b61Var2.c(false);
                }
                playSoundEffect(0);
                this.m2 = false;
            }
        }
        return false;
    }

    public final void i1(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.i1(android.graphics.Canvas):void");
    }

    public final int i2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.T4;
            if (i2 < arrayList.size()) {
                TLRPC.TodoItem todoItem = ((wd2) arrayList.get(i2)).t;
                if (todoItem != null && todoItem.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public c1b i3() {
        return c1b.e(this);
    }

    public final void i4() {
        TLRPC.Chat chat;
        if (this.T5 != null) {
            int i = this.d6;
            pk7 u1 = pk7.u1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.T5.k.fwd_from;
            long e = znc.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (fc7.E0(this.T5.k) == e || fc7.E0(this.T5.k) == 1271266957)) {
                this.Ca = pk7.u1(i).M0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (fc7.E0(this.T5.k) == 489000) {
                    long n = qi3.n(messageFwdHeader.from_id);
                    if (n >= 0) {
                        this.Ba = u1.Z1(Long.valueOf(n));
                        return;
                    } else {
                        this.Ca = u1.M0(Long.valueOf(-n));
                        return;
                    }
                }
                TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                if (peer != null) {
                    long j = peer.user_id;
                    if (j != 0) {
                        if (!this.k6) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 instanceof TLRPC.TL_peerUser) {
                                this.Ba = u1.Z1(Long.valueOf(peer2.user_id));
                                return;
                            }
                        }
                        this.Ba = u1.Z1(Long.valueOf(j));
                        return;
                    } else if (peer.channel_id != 0) {
                        if (this.T5.t4()) {
                            TLRPC.Peer peer3 = messageFwdHeader.from_id;
                            if (peer3 instanceof TLRPC.TL_peerUser) {
                                this.Ba = u1.Z1(Long.valueOf(peer3.user_id));
                                return;
                            }
                        }
                        this.Ca = u1.M0(Long.valueOf(messageFwdHeader.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = peer.chat_id;
                        if (j2 != 0) {
                            TLRPC.Peer peer4 = messageFwdHeader.from_id;
                            if (peer4 instanceof TLRPC.TL_peerUser) {
                                this.Ba = u1.Z1(Long.valueOf(peer4.user_id));
                                return;
                            } else {
                                this.Ca = u1.M0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || fc7.E0(this.T5.k) == e)) {
                    this.Ba = u1.Z1(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || fc7.E0(this.T5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.Ba = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || fc7.E0(this.T5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.Ba = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long E0 = fc7.E0(this.T5.k);
                long d1 = this.T5.d1();
                TLRPC.Chat chat2 = null;
                if (qi3.y(d1)) {
                    chat = u1.M0(Long.valueOf(-d1));
                } else {
                    chat = null;
                }
                if (qi3.y(E0)) {
                    chat2 = u1.M0(Long.valueOf(-E0));
                }
                if (qi3.B(fc7.E0(this.T5.k))) {
                    if (this.T5.Y3()) {
                        this.Ba = znc.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat a1 = u1.a1(Integer.valueOf((int) (fc7.E0(this.T5.k) & 4294967295L)));
                    if (a1 != null) {
                        this.Ba = u1.Z1(Long.valueOf(a1.user_id));
                    }
                } else if (qi3.D(d1) && (!this.T5.k.post || (chat != null && chat.signature_profiles))) {
                    this.Ba = u1.Z1(Long.valueOf(d1));
                } else if (this.T5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.Ca = chat2;
                } else if (qi3.y(d1)) {
                    this.Ca = chat;
                } else {
                    TLRPC.Message message = this.T5.k;
                    if (message.post) {
                        this.Ca = u1.M0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
    }

    @Override
    public void invalidate() {
        fc7 fc7Var;
        if (this.T5 != null) {
            Runnable runnable = this.ed;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.fd;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate();
            if (!this.e6) {
                if (this.K != null) {
                    if (this.x4.a <= 0 && this.O.p && ((fc7Var = this.T5) == null || !fc7Var.t1)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (getParent() != null) {
                View view = (View) getParent();
                if (view.getParent() != null) {
                    view.invalidate();
                    ((View) view.getParent()).invalidate();
                }
            }
        }
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        if (this.K != null) {
            z2();
        }
    }

    public final boolean j0(MotionEvent motionEvent) {
        fd2 fd2Var;
        tx9 tx9Var;
        if (this.L4 && ((!this.Rb || getVideoTranscriptionProgress() > 0.0f || this.T2) && (fd2Var = this.M4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float R1 = R1(motionEvent);
            if (action != 1 && action != 3) {
                if (fd2Var.v.contains((int) x, (int) R1)) {
                    if (action == 0) {
                        fd2Var.A = true;
                    }
                    if (fd2Var.A && (tx9Var = fd2Var.q) != null) {
                        tx9Var.setHotspot(x, R1);
                        fd2Var.q.setState(tfc.P);
                        fd2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (fd2Var.A && action == 1) {
                fd2Var.t();
                return true;
            } else {
                fd2Var.A = false;
            }
        }
        return false;
    }

    public void j1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.j1(android.graphics.Canvas):void");
    }

    public final int j2(int i) {
        if (B2() && this.M1 == 3 && getMeasuredWidth() != 0) {
            return bm.M(77.0f) + (getCompactRight() - i);
        }
        return Integer.MAX_VALUE;
    }

    public final void j3(fc7 fc7Var) {
        long j;
        TLRPC.User Z1;
        String replace;
        String str;
        int i;
        float f;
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
        float f2;
        long j5;
        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome;
        TLRPC.Message message;
        boolean z4;
        ac7 ac7Var;
        TLRPC.Chat M0;
        fc7 primaryMessageObject = getPrimaryMessageObject();
        long d1 = fc7Var.d1();
        boolean z5 = fc7Var.r1;
        int i4 = this.d6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User Z12 = pk7.u1(fc7Var.K1).Z1(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (Z12 == null) {
                    replace = null;
                } else {
                    replace = moc.r(Z12);
                }
            } else {
                TLRPC.Message message2 = fc7Var.k;
                if (message2.post_author != null) {
                    if (this.n6 && fc7Var.d1() == fc7.E0(fc7Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = fc7Var.k.post_author.replace("\n", "");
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
                                replace = wi6.M0(2131748892, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", wi6.D0().B0().format(date), wi6.D0().o0().format(date));
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + wi6.M0(2131748892, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!fc7Var.Y3() && d1 > 0 && fc7Var.k.post && (Z1 = pk7.u1(i4).Z1(Long.valueOf(d1))) != null) {
                        replace = yx2.m(0, Z1.first_name, Z1.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (fc7.E0(fc7Var.k) < j && (M0 = pk7.u1(i4).M0(Long.valueOf(-fc7.E0(fc7Var.k)))) != null && M0.signature_profiles && (fc7Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.T5.z3()) {
            pk7.u1(i4).Z1(Long.valueOf(d1));
        }
        boolean C2 = fc7Var.C2();
        if (!fc7Var.r1 && !fc7Var.k.edit_hide) {
            if (this.L != null && (ac7Var = this.K) != null && !ac7Var.d.isEmpty()) {
                this.Bb = false;
                C2 = ((fc7) this.K.d.get(0)).C2();
                if (!((fc7) this.K.d.get(0)).k.edit_hide) {
                    int size = this.K.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        fc7 fc7Var2 = (fc7) this.K.d.get(i6);
                        if ((fc7Var2.k.flags & 32768) != 0 || fc7Var2.i3()) {
                            this.Bb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((fc7Var.k.flags & 32768) == 0 && !fc7Var.i3()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.Bb = z4;
            }
        } else {
            this.Bb = false;
        }
        fc7 fc7Var3 = this.T5;
        boolean z6 = this.Bb;
        ac7 ac7Var2 = this.K;
        if (ac7Var2 != null) {
            ArrayList arrayList = ac7Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                fc7 fc7Var4 = (fc7) arrayList.get(i7);
                if (fc7Var4 != null && (message = fc7Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = fc7Var.k.edit_date;
        }
        String c4 = c4(fc7Var3, fc7Var, z6, i);
        if (this.T5.k.video_processing_pending) {
            c4 = wi6.a0(null, null, 2131745436, c4);
        }
        if (replace != null) {
            TLRPC.Message message3 = fc7Var.k;
            if (message3.via_business_bot_id != j) {
                this.W9 = ho4.o(c4, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.W9 = o40.j(" ", c4);
                } else {
                    this.W9 = o40.j(", ", c4);
                }
            }
        } else {
            this.W9 = c4;
        }
        TLRPC.MessageMedia r1 = fc7.r1(this.T5.k);
        if ((r1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) r1).game_outcome != null) {
            TLRPC.MessageMedia r12 = fc7.r1(this.T5.k);
            if ((r12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) r12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", fbb.L0(j5), "  ", this.W9);
            this.W9 = concat;
            f = -0.33f;
            this.W9 = fbb.T0(concat, 0.55f, bm.M(-0.33f), 1.05f);
        } else {
            f = -0.33f;
        }
        if (fc7.E0(this.T5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            this.W9 = TextUtils.concat("⭐️", bm.p0((int) j2, 0), "  ", this.W9);
            gp2[] gp2VarArr = new gp2[1];
            boolean C22 = C2();
            CharSequence charSequence2 = this.W9;
            if (C22) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            this.W9 = fbb.Z0(false, charSequence2, 0.8f, gp2VarArr, f2, bm.M(f) - (C22 ? 1 : 0), 0.94f);
            if (gp2VarArr[0] != null && C2() && !I2()) {
                gp2VarArr[0].x = 0.9f;
            }
        }
        TLRPC.Message message4 = this.T5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.W9 = TextUtils.concat(wi6.M0(2131748163, null), ", ", this.W9);
            } else if (i3 == 15724800) {
                this.W9 = TextUtils.concat(wi6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.W9);
            } else if (i3 == 7862400) {
                this.W9 = TextUtils.concat(wi6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.W9);
            } else if (i3 == 2592000) {
                this.W9 = TextUtils.concat(wi6.M0(2131748179, null), ", ", this.W9);
            } else if (i3 == 1209600) {
                this.W9 = TextUtils.concat(wi6.M0(2131748195, null), ", ", this.W9);
            } else if (i3 == 604800) {
                this.W9 = TextUtils.concat(wi6.M0(2131748164, null), ", ", this.W9);
            } else if (i3 == 86400) {
                this.W9 = TextUtils.concat(wi6.M0(2131748194, null), ", ", this.W9);
            } else {
                this.W9 = TextUtils.concat(wi6.a0(null, null, 2131748165, Integer.valueOf(i3)), ", ", this.W9);
            }
        }
        TextPaint textPaint = p0c.N2;
        CharSequence charSequence3 = this.W9;
        if (charSequence3 == null) {
            length = 0;
        } else {
            length = charSequence3.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence3, 0, length));
        this.S9 = ceil;
        this.T9 = ceil;
        fc7 fc7Var5 = this.T5;
        if ((fc7Var5.r1 && fc7Var5.k.date == 2147483646) || fc7Var5.w1) {
            this.S9 = ceil - bm.M(8.0f);
        }
        rd2 rd2Var = this.kb;
        if (rd2Var != null && rd2Var.U() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = fc7Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.xa = wi6.S(null, Math.max(1, message5.views));
            this.wa = (int) Math.ceil(p0c.N2.measureText(S2));
            this.S9 = (int) (this.wa + (((p0c.N2.getTextSize() - bm.M(2.0f)) * p0c.G3.getIntrinsicWidth()) / p0c.G3.getIntrinsicHeight()) + bm.M(10.0f) + this.S9);
        }
        if (fc7Var.D == 20) {
            wi6 D0 = wi6.D0();
            TLRPC.MessageMedia messageMedia = fc7Var.k.media;
            String a0 = wi6.a0(null, null, 2131747004, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.ra = a0;
            this.qa = (int) Math.ceil(p0c.p2.measureText(a0));
        }
        if (this.i6 && this.n6 && ((!this.r6 || this.p6) && C2 && !B2())) {
            this.Aa = wi6.S(null, getRepliesCount());
            this.za = (int) Math.ceil(p0c.N2.measureText(S));
            this.S9 = (int) (this.za + (((p0c.N2.getTextSize() - bm.M(2.0f)) * p0c.K3.getIntrinsicWidth()) / p0c.K3.getIntrinsicHeight()) + bm.M(10.0f) + this.S9);
        } else {
            this.Aa = null;
        }
        if (this.t6) {
            this.S9 = nu9.w(3.0f, p0c.O3.getIntrinsicWidth(), this.S9);
        }
        if (fc7Var.r1) {
            if (fc7Var.w4()) {
                this.S9 = bm.M(18.0f) + this.S9;
            } else if (fc7Var.x4() && fc7Var.k.peer_id.channel_id != j && !fc7Var.J4()) {
                this.S9 = bm.M(18.0f) + this.S9;
            }
        }
        if (this.T5.a6()) {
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
                rd2 rd2Var2 = this.kb;
                if (rd2Var2 != null && rd2Var2.i()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.m0 = new om(bm.M(14.0f), 23, this, z3);
            }
            if (this.k0 == this.T5.i1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.m0.g(sy3.g(effect.emoticon), z2);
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
            this.k0 = this.T5.i1();
        }
        if (this.j0 != j && !this.T5.w1) {
            this.S9 = bm.M(18.0f) + this.S9;
        }
        if (replace != null) {
            int i8 = this.a7;
            if (i8 == 0) {
                i8 = bm.M(1000.0f);
                this.a7 = i8;
            }
            int i9 = i8 - this.S9;
            if (B2() && (i9 = Math.min(i9, Math.min(bm.M(72.0f), (getCompactContentWidth() - this.S9) - bm.M(160.0f)))) < bm.M(40.0f)) {
                int indexOf = TextUtils.indexOf(this.W9, o40.j(", ", c4));
                if (indexOf >= 0) {
                    int ceil2 = (int) Math.ceil(p0c.N2.measureText(", "));
                    this.W9 = new SpannableStringBuilder(this.W9).delete(indexOf, indexOf + 2);
                    this.T9 -= ceil2;
                    this.S9 -= ceil2;
                }
                i9 = 0;
            }
            if (fc7Var.Y3()) {
                if (fc7Var.D == 5) {
                    M = bm.M(20.0f);
                } else {
                    M = bm.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = sy3.m(replace, p0c.N2.getFontMetricsInt(), false, null, 0);
            int ceil3 = (int) Math.ceil(p0c.N2.measureText(m, 0, m.length()));
            this.V9 = Math.min(ceil3, i9);
            if (ceil3 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, p0c.N2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil3;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (fc7Var.k.via_business_bot_id != j) {
                spannableStringBuilder.append(this.W9);
                spannableStringBuilder.append(charSequence);
            } else {
                spannableStringBuilder.append(charSequence);
                spannableStringBuilder.append(this.W9);
            }
            this.W9 = spannableStringBuilder;
            this.T9 += i2;
            this.S9 += i2;
            return;
        }
        this.V9 = 0;
    }

    public final void j4() {
        Window window;
        if (this.Fb == null) {
            Activity X = bm.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                b64 b64Var = new b64(window, new bf1(this, (byte) 24));
                this.Fb = b64Var;
                if (this.O0) {
                    b64Var.a();
                }
            }
        }
        b64 b64Var2 = this.Fb;
        if (b64Var2 != null) {
            b64Var2.i();
        }
    }

    @Override
    public final boolean k() {
        return this.Ra;
    }

    public final boolean k0(MotionEvent motionEvent) {
        boolean z;
        fc7 fc7Var;
        TLRPC.Message message;
        boolean z2 = this.Md;
        b61 b61Var = this.Ud;
        if (z2 && this.p3 != null) {
            RectF rectF = this.Nd;
            if (!rectF.isEmpty() && this.T5 != null && !this.n1 && !b4()) {
                float x = motionEvent.getX();
                float R1 = R1(motionEvent);
                if (x >= rectF.left - bm.M(6.0f) && x <= rectF.right + bm.M(6.0f) && R1 >= rectF.top - bm.M(8.0f) && R1 <= rectF.bottom + bm.M(8.0f)) {
                    z = true;
                } else {
                    z = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (z) {
                        this.Od = true;
                        b61Var.c(true);
                        return true;
                    }
                } else if (this.Od) {
                    if (motionEvent.getAction() == 2) {
                        if (!z) {
                            this.Od = false;
                            b61Var.c(false);
                            return true;
                        }
                    } else {
                        this.Od = false;
                        b61Var.c(false);
                        if (motionEvent.getAction() == 1 && z && (message = (fc7Var = this.T5).k) != null) {
                            message.voiceTranscriptionExpanded = true;
                            int i = this.d6;
                            en7.a0(i).h2(fc7.E0(fc7Var.k), fc7Var.i1(), fc7Var.k);
                            xw7 f = xw7.f(i);
                            Boolean bool = Boolean.TRUE;
                            f.k(xw7.C1, fc7Var, null, null, bool, bool);
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        if (this.Od) {
            this.Od = false;
            b61Var.c(false);
        }
        return false;
    }

    public final void k1(Canvas canvas, RectF rectF) {
        float f;
        this.E4.rewind();
        this.E4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.E4);
        hm hmVar = this.U0;
        float alpha = hmVar.getAlpha();
        if (this.T5.p4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        hmVar.setAlpha(f * alpha);
        hmVar.g(canvas);
        hmVar.setAlpha(alpha);
        canvas.restore();
        Paint g2 = g2("paintChatTimeBackground");
        int alpha2 = g2.getAlpha();
        g2.setAlpha((int) (alpha2 * this.o4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, g2);
        g2.setAlpha(alpha2);
    }

    public final boolean k2() {
        if (!this.o9) {
            if (!this.q9 || !B2()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final float k3() {
        fe2 fe2Var = this.Ab;
        boolean z = fe2Var.G1;
        boolean z2 = this.w1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return bm.V1(f2, f, fe2Var.L1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public final void k4(fc7 fc7Var) {
        boolean z;
        boolean z2;
        String D;
        int i = 0;
        this.G8 = false;
        if (fc7Var.D == 9 && this.M1 == 1 && !this.O1 && this.K == null && this.L == null) {
            TLRPC.Document I0 = fc7Var.I0();
            int i2 = this.d6;
            xr3 xr3Var = ip8.a;
            if (!pk7.u1(i2).n4.K0.f && I0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(I0.mime_type) || ((D = uf4.D(I0)) != null && D.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = I0.size;
                    if (j > 0 && j <= 2097152 && !ip8.c.containsKey(Long.valueOf(I0.id))) {
                        if (this.F8 == null) {
                            this.F8 = new gp8();
                        }
                        this.M8 = this.g7 - bm.M(11.0f);
                        dp8 dp8Var = (dp8) ip8.b.get(Long.valueOf(I0.id));
                        if (dp8Var != null) {
                            try {
                                this.K8 = this.F8.f(dp8Var, this.M8);
                                z = true;
                            } catch (Throwable th) {
                                zf4.g(th, true);
                                long j2 = I0.id;
                                ip8.b.remove(Long.valueOf(j2));
                                ip8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.M8;
                            Paint paint = gp8.B;
                            this.K8 = Math.round((i3 * 7.0f) / 5.0f);
                            ip8.b(this.d6, fc7Var, new jc2(this, fc7Var, (byte) 3));
                            z = false;
                        }
                        this.I8 = z;
                        if (this.mb == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.H8 = z2;
                        if (!z2) {
                            i = bm.M(6.0f);
                        }
                        this.mb += this.K8 + i;
                        this.G8 = true;
                    }
                }
            }
        }
    }

    @Override
    public final boolean l() {
        ac7 ac7Var = this.K;
        if (ac7Var != null && ac7Var.i) {
            xb7 xb7Var = this.L;
            if (xb7Var != null && (xb7Var.l & 8) != 0) {
                return this.F;
            }
            return true;
        }
        return this.F;
    }

    public final boolean l0() {
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.D == 17) {
            TLRPC.MessageMedia r1 = fc7.r1(fc7Var.k);
            if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) r1).results.has_unread_votes;
            }
        }
        return false;
    }

    public boolean l1(Canvas canvas) {
        fc7 fc7Var;
        int i;
        fn l;
        int i2;
        boolean z;
        fc7 fc7Var2 = this.T5;
        boolean z2 = false;
        hm hmVar = this.U0;
        if (fc7Var2 != null && fc7Var2.N3() && (l = hmVar.l()) != null && (i2 = l.d[4]) > 0) {
            float l2 = 1.0f - Utilities.l(((i2 - 90) - l.o()) / 500.0f);
            if (l2 > 0.0f) {
                if (l2 < 1.0f) {
                    z = hmVar.g(canvas);
                } else {
                    z = true;
                }
                hmVar.U0 = true;
                float alpha = hmVar.getAlpha();
                hmVar.setAlpha(l2 * alpha);
                hmVar.g(canvas);
                hmVar.setAlpha(alpha);
                hmVar.U0 = false;
                return z;
            }
        }
        boolean g = hmVar.g(canvas);
        if (this.M1 == 4 && this.K5 && (fc7Var = this.T5) != null && fc7.V4(fc7Var.k) && !this.Qb && !fc7.D3(this.T5.k) && !this.T5.N3() && !this.T5.y5() && !PhotoViewer.O0(this.T5)) {
            fn l3 = hmVar.l();
            if (l3 != null) {
                CharSequence charSequence = this.T5.z;
                if (charSequence != null && charSequence.length() > 0) {
                    z2 = true;
                }
                fc7 fc7Var3 = this.T5;
                if (z2) {
                    i = 10;
                } else {
                    i = 30;
                }
                q92.a(this, canvas, this.d6, fc7Var3, l3, hmVar, i);
                return g;
            }
            q92.e(this);
            return g;
        }
        q92.e(this);
        return g;
    }

    public final boolean l2() {
        if (this.p3 != null) {
            return true;
        }
        return false;
    }

    public final boolean l3(int i) {
        if ((this.M6 & i) != 0) {
            return true;
        }
        return false;
    }

    public final void l4() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        zr8 zr8Var;
        zr8 zr8Var2;
        fc7 fc7Var = this.T5;
        if (fc7Var != null) {
            od2 od2Var = this.hc;
            if (od2Var != null && od2Var.rewindCount != 0 && od2Var.rewindByBackSeek) {
                fc7Var.b0 = od2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.T5.c4()) {
                ee2 ee2Var = this.x2;
                if (ee2Var != null && (zr8Var2 = ee2Var.m) != null) {
                    zr8Var2.p(true);
                }
                ee2 ee2Var2 = this.x2;
                if (ee2Var2 != null && (zr8Var = ee2Var2.n) != null) {
                    zr8Var.p(true);
                }
            }
            byte b = this.M1;
            md2 md2Var = this.G4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (md2Var != null) {
                    md2Var.a();
                }
                if (this.A3 != null) {
                    if (!PhotoViewer.O0(this.T5)) {
                        if (MediaController.y().w0 == this.T5) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                fn l = this.U0.l();
                if (l != null) {
                    fc7 fc7Var2 = this.T5;
                    int i2 = l.d[4] / 1000;
                    fc7Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = fc7Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !fc7Var2.y5() && fc7.V4(this.T5.k) && l.s()) {
                        this.kb.i0(this.T5);
                    }
                } else {
                    d3 = 0.0d;
                }
                if (d3 == 0.0d) {
                    d3 = this.T5.P0();
                }
                if (MediaController.y().H(this.T5)) {
                    d3 -= this.T5.b0 * d3;
                } else if (l != null) {
                    if (d3 != 0.0d) {
                        d3 = Math.max(0.0d, d3 - (l.o() / 1000));
                    }
                    if (this.kb != null && l.o() >= 3000) {
                        this.kb.w0();
                    }
                }
                if (this.P4 != d3) {
                    String h0 = bm.h0((int) d3, false, false);
                    this.F3 = (int) Math.ceil(p0c.w2.measureText(h0));
                    this.A3 = new StaticLayout(h0, p0c.w2, this.F3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.P4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Qb;
            t9a t9aVar = this.H4;
            if (z3) {
                if (this.F4) {
                    if (!t9aVar.f) {
                        t9aVar.g(true, this.T5.b0);
                    }
                } else {
                    if (!md2Var.e) {
                        md2Var.g(this.T5.b0);
                        md2Var.q = this.T5.g0;
                    }
                    md2Var.a();
                }
                TLRPC.Document I0 = this.T5.I0();
                if (I0 != null) {
                    for (int i3 = 0; i3 < I0.attributes.size(); i3++) {
                        TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i3);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                            d2 = documentAttribute.duration;
                            break;
                        }
                    }
                }
                d2 = 0.0d;
                long j = this.Qc;
                if (j >= 0) {
                    d2 = j;
                } else if (MediaController.y().H(this.T5)) {
                    d2 = Math.max(0.0d, d2 - this.T5.i0);
                }
                if (this.P4 != d2) {
                    this.P4 = d2;
                    String h02 = bm.h0((int) d2, true, false);
                    this.Q4 = (int) Math.ceil(p0c.N2.measureText(h02));
                    this.O4 = new StaticLayout(h02, p0c.N2, this.Q4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                float f = this.T5.b0;
                if (f != 0.0f) {
                    this.cc = f;
                    if (f > 0.9f) {
                        this.cc = 1.0f;
                    }
                }
                invalidate();
            } else if (this.N1 != null) {
                if (this.F4) {
                    if (!t9aVar.f) {
                        t9aVar.g(true, this.T5.b0);
                    }
                    z = true;
                } else {
                    if (!md2Var.e) {
                        md2Var.g(this.T5.b0);
                        md2Var.q = this.T5.g0;
                    }
                    md2Var.i(this.T5);
                    z = false;
                }
                byte b2 = this.M1;
                if (b2 == 5) {
                    z = true;
                }
                if (b2 == 3) {
                    long j2 = this.Qc;
                    if (j2 >= 0) {
                        d = j2;
                    } else if (!MediaController.y().H(this.T5)) {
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
                        d = this.T5.i0;
                    }
                    if (this.P4 != d) {
                        this.P4 = d;
                        String h03 = bm.h0((int) d, true, false);
                        this.Q4 = (int) Math.ceil(p0c.H2.measureText(h03));
                        this.O4 = new StaticLayout(h03, p0c.H2, this.Q4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double P0 = this.T5.P0();
                    if (MediaController.y().H(this.T5)) {
                        i = this.T5.i0;
                    }
                    double d5 = i;
                    if (this.P4 != d5) {
                        this.P4 = d5;
                        this.O4 = new StaticLayout(bm.l0(i, (int) P0), p0c.H2, (int) Math.ceil(p0c.H2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                    z2 = z;
                }
                if (z2) {
                    invalidate();
                }
            }
        }
    }

    @Override
    public final void m(long j, long j2) {
        float min;
        int i;
        TLRPC.Message message;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.T5.H0 = j;
        RadialProgress2 radialProgress2 = this.Q0;
        radialProgress2.n(true, min);
        if (j == j2 && ((this.L != null || ((message = this.T5.k) != null && message.paid_message_stars > 0)) && pia.B(this.d6).I(this.T5.i1()) && ((i = this.R3) == 1 || (i == 4 && this.M1 == 5)))) {
            this.S0 = true;
            getIconForCurrentState();
            radialProgress2.setIcon(6, false, true);
        }
        long j3 = this.A1;
        if (j3 > 0 && Math.abs(j3 - j2) > 1048576) {
            this.A1 = j2;
        }
        z0(j, j2);
    }

    public final boolean m0(float f, int i) {
        wf9 wf9Var = this.O;
        if (!wf9Var.H) {
            return false;
        }
        float y = getY() + wf9Var.c;
        if (y <= f || (y + wf9Var.m) - bm.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void m1(Canvas canvas) {
        if (this.G8 && this.F8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                n1(canvas);
            } catch (Throwable th) {
                zf4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.G8 = false;
                long j = this.T5.I0().id;
                ip8.b.remove(Long.valueOf(j));
                ip8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.kb != null) {
                    bm.g3(new hd2(this, (byte) 7));
                }
            }
        }
    }

    public final boolean m2() {
        if (B2() && this.T5.t2()) {
            return true;
        }
        return false;
    }

    public final boolean m3() {
        fc7 fc7Var;
        if (!B2()) {
            if (!this.i6 || this.l6 || ((this.K6 && !this.o6) || (fc7Var = this.T5) == null || fc7Var.Y3() || !this.T5.w5())) {
                fc7 fc7Var2 = this.T5;
                if (fc7Var2 == null || fc7.E0(fc7Var2.k) != 489000) {
                    fc7 fc7Var3 = this.T5;
                    if (fc7Var3 != null) {
                        if (fc7Var3.m2 || fc7Var3.k.guestchat_via_from != null) {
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

    public final void m4() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.S0) {
            return;
        }
        boolean z4 = true;
        if ((!this.A6 && !this.z6 && !isPressed()) || (this.O1 && this.U0.A())) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !this.S3) {
            z2 = false;
        } else {
            z2 = true;
        }
        RadialProgress2 radialProgress2 = this.Q0;
        radialProgress2.m(z2, false);
        if (this.Z3 != 0) {
            if (!z && !this.U3) {
                z3 = false;
            } else {
                z3 = true;
            }
            radialProgress2.m(z3, true);
        }
        if (!z && !this.T3) {
            z4 = false;
        }
        this.R0.m(z4, false);
    }

    public final int n0() {
        return uf4.I(this.d6).n(getFilename());
    }

    public final void n1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.n1(android.graphics.Canvas):void");
    }

    public final boolean n2() {
        if (B2()) {
            fc7 fc7Var = this.T5;
            if (fc7Var.D != 27 && !fc7Var.A4() && !m2() && !this.T5.Z2()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void n3(Canvas canvas) {
        xd2 xd2Var = this.N6;
        if (xd2Var != null && this.R9 != null) {
            xd2Var.e.set(-bm.M(4.0f), -bm.M(4.0f), bm.M(4.0f) + this.S9, bm.M(6.0f) + this.R9.getHeight());
            xd2 xd2Var2 = this.N6;
            RectF rectF = xd2Var2.e;
            Matrix matrix = xd2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF);
        }
    }

    public final void n4() {
        fc7 fc7Var;
        int i;
        float f;
        int compactAvatarColumnDp;
        float f2;
        int i2;
        if (!this.T5.a6()) {
            return;
        }
        wf9 wf9Var = this.O;
        if (!wf9Var.p) {
            xb7 xb7Var = this.L;
            if (xb7Var != null) {
                int i3 = xb7Var.l;
                if ((i3 & 8) == 0 || (i3 & 1) == 0) {
                    return;
                }
            }
            fc7 fc7Var2 = this.T5;
            int i4 = 0;
            if (fc7Var2.D != 19 && !fc7Var2.M2() && !this.T5.S2()) {
                float f3 = 11.0f;
                if (this.T5.Y3()) {
                    wf9Var.b = bm.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Qb) {
                    int M = bm.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.J) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    int M2 = bm.M(bm.Y1(getVideoTranscriptionProgress(), 0, i2)) + M;
                    wf9Var.b = M2;
                    wf9Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * bm.M(9.0f)));
                } else {
                    int M3 = bm.M((this.F6 || !this.J) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    wf9Var.b = M3;
                    if (this.F6) {
                        wf9Var.b = M3 - bm.M(9.0f);
                    }
                }
            } else if (this.T5.Y3()) {
                wf9Var.b = (getMeasuredWidth() - wf9Var.o) - bm.M(16.0f);
            } else {
                wf9Var.b = getCurrentBackgroundLeft();
            }
            if (B2()) {
                float compactLeft = getCompactLeft();
                if (A2()) {
                    f2 = this.pe;
                } else if (this.K != null && this.L != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                wf9Var.b = (int) (compactLeft - f2);
            }
            if (!this.T5.Y3() && this.L != null && !B2()) {
                float f4 = wf9Var.b;
                if (m3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                wf9Var.b = (int) (f4 - (bm.M(64 - compactAvatarColumnDp) * this.e7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - bm.M(10 - getCompactReactionsTrimDp())) - wf9Var.m;
            wf9Var.c = backgroundDrawableBottom;
            if (this.C7) {
                if (B2()) {
                    i4 = getCommentButtonHeight();
                } else {
                    if (this.T5.D == 29 && l2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i4 = bm.M(f);
                }
            }
            int i5 = backgroundDrawableBottom - i4;
            wf9Var.c = i5;
            if (this.h7 && (!this.K9 || !this.R1 || this.M1 != 3)) {
                wf9Var.c = i5 - bm.M(16.0f);
            }
            if (this.T5.D != 9 && !b3() && this.p3 != null && (((i = (fc7Var = this.T5).D) != 2 && i != 17 && (!fc7Var.X3() || !this.K9 || this.O1)) || ((this.L != null && this.K != null) || this.T5.D == 29))) {
                wf9Var.c -= bm.M(14.0f);
            }
            wf9Var.c += wf9Var.k;
        }
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
        fc7 fc7Var = this.T5;
        if (fc7Var != null && imageReceiver == this.U0 && fc7Var.P2()) {
            this.kb.Z(this.T5);
        }
    }

    public final void o1(Canvas canvas, int i) {
        int i2;
        dc7 dc7Var;
        fc7 fc7Var;
        rd2 rd2Var = this.kb;
        int i3 = 0;
        if (rd2Var != null) {
            if (!rd2Var.s1(this, 1)) {
                this.D4 = null;
                ArrayList arrayList = this.C4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.C4.size(); i4++) {
                        ud2 ud2Var = (ud2) this.C4.get(i4);
                        if (!ud2Var.a.d()) {
                            ud2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle f0 = this.kb.f0(this);
                if (f0 != this.D4) {
                    this.D4 = f0;
                    ci6 ci6Var = this.B4;
                    if (ci6Var != null) {
                        ci6Var.a();
                        this.B4 = null;
                    }
                    ci6 ci6Var2 = new ci6();
                    this.B4 = ci6Var2;
                    ci6Var2.D = true;
                    kd6 kd6Var = new kd6(true);
                    this.B4.m(kd6Var);
                    this.B4.k(5.0f);
                    ?? obj = new Object();
                    obj.a = this.B4;
                    obj.b = -3;
                    ArrayList arrayList2 = this.C4;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        this.C4 = arrayList2;
                    }
                    arrayList2.add(obj);
                    if (this.D4 != null && !H1(obj, kd6Var, this.p2, -2) && (((dc7Var = this.p3) == null || !I1(obj, kd6Var, dc7Var.f)) && (fc7Var = this.T5) != null)) {
                        I1(obj, kd6Var, fc7Var.C2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.C4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            fc7 fc7Var2 = this.T5;
            if (fc7Var2 != null && fc7Var2.Y3()) {
                i2 = p0c.xc;
            } else {
                i2 = p0c.we;
            }
            int u0 = p0c.u0(i2, this.ic);
            while (i3 < this.C4.size()) {
                ud2 ud2Var2 = (ud2) this.C4.get(i3);
                if (ud2Var2.b == i) {
                    ci6 ci6Var3 = ud2Var2.a;
                    ci6Var3.h(p0c.p1(0.85f, u0), p0c.p1(2.0f, u0), p0c.p1(3.5f, u0), p0c.p1(6.0f, u0));
                    ci6Var3.draw(canvas);
                    invalidate();
                    if (ci6Var3.c()) {
                        this.C4.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
        }
    }

    public final boolean o2() {
        ae2 ae2Var = this.s0;
        if (ae2Var != null && ae2Var.b) {
            return true;
        }
        return false;
    }

    public final kd6 o3() {
        kd6 kd6Var;
        ArrayList arrayList = this.z4;
        if (!arrayList.isEmpty()) {
            kd6Var = (kd6) arrayList.get(0);
            arrayList.remove(0);
        } else {
            kd6Var = new kd6(true);
        }
        kd6Var.reset();
        this.A4.add(kd6Var);
        return kd6Var;
    }

    public final void o4(fc7 fc7Var) {
        String str;
        CharSequence concat;
        int i;
        if (fc7Var != null && fc7Var.y5()) {
            int i2 = 0;
            if (!fc7Var.u4()) {
                concat = null;
            } else {
                TLRPC.Message message = fc7Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (fc7Var.f3 == null) {
                        fc7Var.f3 = new SpannableString("v");
                        gp2 gp2Var = new gp2(2131231992, 0);
                        gp2Var.r = -bm.M(3.0f);
                        gp2Var.F = bm.M(13.0f);
                        SpannableString spannableString = fc7Var.f3;
                        spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(fc7Var.f3, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(fc7Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = xr1.q(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (fc7Var.g3 == null) {
                        fc7Var.g3 = new SpannableString("p");
                        gp2 gp2Var2 = new gp2(2131232579, 0);
                        gp2Var2.r = bm.M(1.0f);
                        gp2Var2.F = bm.M(13.0f);
                        SpannableString spannableString2 = fc7Var.g3;
                        spannableString2.setSpan(gp2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(fc7Var.g3, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(p0c.w2.measureText((String) charSequence));
                    this.F3 = ceil;
                    this.A3 = new StaticLayout(TextUtils.ellipsize(charSequence, p0c.w2, ceil, TextUtils.TruncateAt.END), p0c.w2, this.F3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = p0c.x2;
                    if (getMeasuredWidth() > 0) {
                        i = getMeasuredWidth();
                    } else {
                        i = 9999;
                    }
                    StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.A3 = staticLayout;
                    if (staticLayout.getLineCount() > 0) {
                        i2 = (int) this.A3.getLineWidth(0);
                    }
                    this.F3 = i2;
                }
                invalidate();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        yd2 yd2Var;
        float f;
        Integer num;
        float f2;
        zr8 zr8Var;
        zr8 zr8Var2;
        rd0 rd0Var;
        super.onAttachedToWindow();
        xcd xcdVar = this.Yc;
        if (xcdVar != null) {
            xcdVar.a();
            this.Yc = null;
        }
        xcd xcdVar2 = new xcd(xw7.f(this.d6), this);
        xcdVar2.b(xw7.G0);
        xcdVar2.c(xw7.o1);
        xcdVar2.c(xw7.n1);
        xcdVar2.c(xw7.q4);
        xcdVar2.c(xw7.Z2);
        this.Yc = xcdVar2;
        fc7 fc7Var = this.T5;
        if (fc7Var != null) {
            fc7Var.k1 = false;
            aw9 aw9Var = fc7Var.z2;
            if (aw9Var != null) {
                aw9Var.b(this);
            }
        }
        aw9 aw9Var2 = this.Ab.M0;
        if (aw9Var2 != null) {
            aw9Var2.b(this);
        }
        de2 de2Var = this.l3;
        if (de2Var != null && (rd0Var = de2Var.b) != null) {
            rd0Var.e();
        }
        ee2 ee2Var = this.x2;
        if (ee2Var != null && (zr8Var2 = ee2Var.m) != null) {
            zr8Var2.a();
        }
        ee2 ee2Var2 = this.x2;
        if (ee2Var2 != null && (zr8Var = ee2Var2.n) != null) {
            zr8Var.a();
        }
        ArrayList arrayList = this.T4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wd2) obj).a();
        }
        fc7 fc7Var2 = this.U5;
        if (fc7Var2 != null) {
            fc7Var2.k1 = false;
            yd2Var = this;
            yd2Var.J3(fc7Var2, this.V5, this.X5, this.W5, this.Y5, this.Z5);
            yd2Var.U5 = null;
            yd2Var.V5 = null;
        } else {
            yd2Var = this;
        }
        CheckBoxBase checkBoxBase = yd2Var.m1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = yd2Var.l1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        dbc dbcVar = yd2Var.f0;
        if (dbcVar != null) {
            dbcVar.a();
        }
        CheckBoxBase checkBoxBase3 = yd2Var.U7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (yd2Var.k7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = yd2Var.k7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        yd2Var.O0 = true;
        float f3 = 0.0f;
        yd2Var.ce = 0.0f;
        yd2Var.be = 0.0f;
        yd2Var.r1 = 0;
        yd2Var.s4();
        ImageReceiver imageReceiver = yd2Var.F7;
        imageReceiver.n0((View) yd2Var.getParent());
        imageReceiver.H();
        sd2 sd2Var = yd2Var.Hc;
        if (sd2Var != null) {
            sd2Var.b.H();
        }
        sd2 sd2Var2 = yd2Var.Ic;
        if (sd2Var2 != null) {
            sd2Var2.b.H();
        }
        yd2Var.O();
        fc7 fc7Var3 = yd2Var.T5;
        if (fc7Var3 != null) {
            yd2Var.setAvatar(fc7Var3);
        }
        byte b = yd2Var.M1;
        if (b == 4 && yd2Var.K5) {
            boolean H = MediaController.y().H(yd2Var.T5);
            yd2Var.F1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            yd2Var.H1 = f2;
            yd2Var.G1 = (byte) 0;
        } else {
            yd2Var.F1 = false;
            yd2Var.H1 = 0.0f;
            if ((b == 4 || b == 2) && yd2Var.B1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            yd2Var.E1 = f;
        }
        if (yd2Var.getDelegate() != null && yd2Var.getDelegate().x2() != null) {
            ryb x2 = yd2Var.getDelegate().x2();
            x2.getClass();
            if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().i1() == x2.w) {
                x2.W = yd2Var;
            }
        }
        if (yd2Var.M1 == 5) {
            boolean H2 = MediaController.y().H(yd2Var.T5);
            gd2 F1 = yd2Var.F1();
            if (H2) {
                f3 = 1.0f;
            }
            F1.h = f3;
        }
        wf9 wf9Var = yd2Var.O;
        ArrayList arrayList2 = wf9Var.s;
        wf9Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((tf9) arrayList2.get(i3)).a();
        }
        b64 b64Var = yd2Var.Fb;
        if (b64Var != null) {
            b64Var.a();
        }
        dk5 dk5Var = yd2Var.a6;
        if (dk5Var != null) {
            ArrayList arrayList3 = dk5Var.c;
            if (!dk5Var.C) {
                dk5Var.C = true;
                c1b c1bVar = dk5Var.l;
                if (c1bVar != null) {
                    c1bVar.b(dk5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    ck5 ck5Var = (ck5) arrayList3.get(i4);
                    if (!ck5Var.O) {
                        ck5Var.O = true;
                        ck5Var.f.H();
                    }
                }
            }
        }
        yd2Var.j4();
        fc7 fc7Var4 = yd2Var.T5;
        if (fc7Var4 != null && fc7Var4.D == 20 && yd2Var.pa != null) {
            yd2Var.invalidate();
        }
        om omVar = yd2Var.Ia;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = yd2Var.Ja;
        if (omVar2 != null) {
            omVar2.a();
        }
        c1b c1bVar2 = yd2Var.ia;
        if (c1bVar2 != null) {
            if (c1bVar2.i) {
                c1b i32 = yd2Var.i3();
                yd2Var.ia = i32;
                Integer num2 = yd2Var.ja;
                if (num2 != null) {
                    i32.k.put(yd2Var, num2);
                }
            } else {
                c1bVar2.a(yd2Var);
            }
        } else {
            fc7 fc7Var5 = yd2Var.T5;
            if (fc7Var5 != null && fc7Var5.y2()) {
                c1b i33 = yd2Var.i3();
                yd2Var.ia = i33;
                if (i33 != null && (num = yd2Var.ja) != null) {
                    i33.k.put(yd2Var, num);
                }
            }
        }
        vk1 vk1Var = yd2Var.s;
        if (vk1Var != null) {
            ArrayList arrayList4 = vk1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((uk1) arrayList4.get(i5)).a();
            }
        }
        nfb nfbVar = yd2Var.f1;
        if (nfbVar != null) {
            for (int i6 = 0; i6 < nfbVar.b; i6++) {
                nfbVar.c[i6].b(yd2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ce2 ce2Var;
        rd0 rd0Var;
        p03 p03Var;
        zr8 zr8Var;
        zr8 zr8Var2;
        super.onDetachedFromWindow();
        q92.e(this);
        xcd xcdVar = this.Yc;
        if (xcdVar != null) {
            xcdVar.a();
            this.Yc = null;
        }
        AnimatorSet animatorSet = this.b6;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.b6 = null;
            setScaleX(1.0f);
            setScaleY(1.0f);
            setRotation(0.0f);
        }
        CheckBoxBase checkBoxBase = this.m1;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        ee2 ee2Var = this.x2;
        if (ee2Var != null && (zr8Var2 = ee2Var.m) != null) {
            zr8Var2.b.J();
            zr8Var2.y.e();
        }
        ee2 ee2Var2 = this.x2;
        if (ee2Var2 != null && (zr8Var = ee2Var2.n) != null) {
            zr8Var.b.J();
            zr8Var.y.e();
        }
        ee2 ee2Var3 = this.x2;
        if (ee2Var3 != null && (p03Var = ee2Var3.j) != null) {
            p03Var.b();
            this.x2.j = null;
        }
        aw9 aw9Var = this.T5.z2;
        if (aw9Var != null) {
            aw9Var.f(this);
        }
        fe2 fe2Var = this.Ab;
        aw9 aw9Var2 = fe2Var.M0;
        if (aw9Var2 != null) {
            aw9Var2.f(this);
        }
        ArrayList arrayList = this.T4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wd2) obj).b();
        }
        de2 de2Var = this.l3;
        if (de2Var != null && (rd0Var = de2Var.b) != null) {
            rd0Var.f();
        }
        CheckBoxBase checkBoxBase2 = this.l1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = false;
        }
        if (this.k7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = this.k7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = false;
                i2++;
            }
        }
        CheckBoxBase checkBoxBase3 = this.U7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = false;
        }
        this.O0 = false;
        dk5 dk5Var = this.a6;
        if (dk5Var != null) {
            dk5Var.f();
        }
        this.F7.J();
        sd2 sd2Var = this.Hc;
        if (sd2Var != null) {
            sd2Var.b.J();
        }
        sd2 sd2Var2 = this.Ic;
        if (sd2Var2 != null) {
            sd2Var2.b.J();
        }
        dbc dbcVar = this.f0;
        if (dbcVar != null) {
            dbcVar.b();
        }
        O();
        if (this.J3 && (ce2Var = this.t0) != null && ce2Var.d != null && ce2Var.e != null) {
            fu5 z = fu5.z();
            String str = this.t0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.J3 = false;
        }
        nfb nfbVar = this.f1;
        if (nfbVar != null) {
            nfbVar.a(this);
        }
        ot3.q(this.d6).v(this);
        if (getDelegate() != null && getDelegate().x2() != null) {
            ryb x2 = getDelegate().x2();
            x2.getClass();
            if (getMessageObject() != null && getMessageObject().i1() == x2.w) {
                x2.W = null;
            }
        }
        fe2Var.w0 = false;
        if (MediaController.y().H(this.T5)) {
            x50 x50Var = p0c.X4;
            if (x50Var == null) {
                x50Var = new x50();
                p0c.X4 = x50Var;
            }
            x50Var.i = null;
        }
        ValueAnimator valueAnimator = this.Mb;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Mb.cancel();
        }
        this.O.p();
        this.Lb = false;
        b64 b64Var = this.Fb;
        if (b64Var != null) {
            b64Var.g();
        }
        om omVar = this.Ia;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = this.Ja;
        if (omVar2 != null) {
            omVar2.b();
        }
        c1b c1bVar = this.ia;
        if (c1bVar != null) {
            c1bVar.b(this);
        }
        vk1 vk1Var = this.s;
        if (vk1Var != null) {
            ArrayList arrayList2 = vk1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                uk1 uk1Var = (uk1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = uk1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].J();
                        i4++;
                    }
                }
            }
        }
        tj2.e().h(this.dd);
    }

    @Override
    public void onDraw(Canvas canvas) {
        d1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        hx9 u4 = u4();
        int i = 0;
        if (u4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
            motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
            Rect rect = u4.b;
            if (u4.g0 != null && u4.h0) {
                motionEvent.offsetLocation((-rect.left) + u4.m0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < u4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < u4.l0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    u4.g0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - u4.m0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.o0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int R1 = (int) R1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.Pb;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, R1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.dc) {
                        this.dc = keyAt;
                        w3(keyAt, 32768, null);
                    }
                    return true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 10) {
            this.dc = 0;
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean r28, int r29, int r30, int r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        yd2 yd2Var;
        int i3;
        fc7 fc7Var = this.T5;
        boolean z = true;
        if (fc7Var != null && (fc7Var.J() || this.Y3 != bm.q.y)) {
            this.C0 = true;
            fc7 fc7Var2 = this.T5;
            this.T5 = null;
            yd2Var = this;
            yd2Var.K3(fc7Var2, this.K, this.F, this.E, this.G);
            yd2Var.C0 = false;
        } else {
            yd2Var = this;
        }
        yd2Var.q4();
        int M = (((((yd2Var.W + yd2Var.g0) + yd2Var.i0) + yd2Var.v0) + yd2Var.x0) + yd2Var.e0) - bm.M(yd2Var.getCompactReactionsTrimDp());
        jw1 draftMessageMeasureController = yd2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null && draftMessageMeasureController.a(yd2Var.T5)) {
            int max = Math.max(0, (((draftMessageMeasureController.a.getHeight() - draftMessageMeasureController.a.getPaddingTop()) - draftMessageMeasureController.a.getPaddingBottom()) - draftMessageMeasureController.d) - M);
            if (max <= 0) {
                z = false;
            }
            draftMessageMeasureController.e = z;
            if (draftMessageMeasureController.b > 0 && !z) {
                draftMessageMeasureController.b(0, 0L);
            }
            i3 = max + M;
        } else {
            i3 = M;
        }
        yd2Var.gd = Math.max(0, i3 - M);
        yd2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.P6) {
            fc7 fc7Var = this.T5;
            if (fc7Var != null && (charSequence2 = fc7Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.T5.v);
                return;
            }
            fc7 fc7Var2 = this.T5;
            if (fc7Var2 != null && (charSequence = fc7Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.T5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean p() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.p():boolean");
    }

    public final void p0(Bitmap bitmap, boolean z) {
        boolean V4 = fc7.V4(this.T5.k);
        hm hmVar = this.U0;
        if (V4) {
            if (MediaController.y().H(this.T5)) {
                hmVar.u0 = false;
                hmVar.v0();
                return;
            }
            hmVar.u0 = true;
            hmVar.u0(false);
            return;
        }
        if (z) {
            fc7 fc7Var = MediaController.y().v0;
            if (fc7Var != null && fc7Var.q4()) {
                z = false;
            } else {
                z = true;
            }
        }
        hmVar.u0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            hmVar.Z = null;
            hmVar.b0 = null;
            hmVar.c0 = null;
            hmVar.d0 = null;
            hmVar.a1.setShader(null);
            hmVar.s0(bitmapDrawable);
            hmVar.m1 = true;
            hmVar.i1 = 0.0f;
            hmVar.w0(hmVar.n0);
        }
        if (z) {
            hmVar.u0(false);
        } else {
            hmVar.v0();
        }
    }

    public final void p1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.p1(android.graphics.Canvas):void");
    }

    public final boolean p2() {
        k0c k0cVar = this.ic;
        if (k0cVar != null) {
            return k0cVar.g();
        }
        return p0c.X.e();
    }

    public final eb7 p3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        eb7 eb7Var = (eb7) f2(str);
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.Y3() && b3()) {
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
            k0c k0cVar = this.ic;
            int i5 = rfd.c[0];
            if (k0cVar != null) {
                i2 = k0cVar.j(i5);
            } else {
                i2 = p0c.dm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (k0cVar != null) {
                    o = k0cVar.a();
                } else {
                    o = p0c.I.o();
                }
                int b = rfd.b(k0cVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int s = p0c.s(i3, b);
                if (r1 != 0) {
                    s = p0c.s(s, p0c.u0(p0c.Mc, k0cVar));
                }
                valueOf = Integer.valueOf(s);
            }
            if (valueOf != null) {
                eb7[] eb7VarArr = this.uc;
                if (eb7VarArr == null) {
                    eb7VarArr = new eb7[4];
                    this.uc = eb7VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (eb7VarArr[i6] == null) {
                    eb7VarArr[i6] = new eb7(i, true, r1, this.ic);
                }
                eb7 eb7Var2 = this.uc[i6];
                eb7Var2.w = valueOf;
                return eb7Var2;
            }
        }
        return eb7Var;
    }

    public final void p4() {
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
        int i10 = -bm.M(i + 92);
        int j2 = j2(this.J4);
        fe2 fe2Var = this.Ab;
        boolean z = fe2Var.x0;
        md2 md2Var = this.G4;
        t9a t9aVar = this.H4;
        float f2 = 10.0f;
        if (z && ((b = this.M1) == 3 || b == 7)) {
            int min = Math.min(j2, this.g7);
            int min2 = Math.min(j2, (int) ((this.g7 - fe2Var.l0) + fe2Var.m0));
            int min3 = Math.min(j2, (int) ((this.g7 - fe2Var.h0) + fe2Var.i0));
            if (this.Qb && !this.L6) {
                min3 = (int) ((getVideoTranscriptionProgress() * bm.M(8.0f)) + min3);
                min2 += bm.M(8.0f);
            }
            if (fe2Var.l0 == 0.0f && fe2Var.m0 == 0.0f) {
                min2 = min3;
            }
            if (t9aVar != null) {
                if (fe2Var.o1) {
                    int M = (min3 + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - bm.M(f2);
                    int M3 = bm.M(30.0f);
                    int i11 = min + i10;
                    if (!this.L4) {
                        i8 = -bm.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i12 = i11 + i8;
                    int i13 = min2 + i10;
                    if (this.L4) {
                        i9 = -bm.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    t9aVar.h(M2, M3, i12, i13 + i9);
                } else {
                    int M4 = (min3 + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    t9aVar.h(M4 - bm.M(f2), bm.M(30.0f), (min + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress())), (min2 + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (md2Var != null) {
                int useTranscribeButtonProgress = min3 - ((int) (getUseTranscribeButtonProgress() * bm.M(34.0f)));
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
                md2Var.h(useTranscribeButtonProgress - bm.M(i6 + i7), bm.M(30.0f));
                return;
            }
            return;
        }
        int min4 = Math.min(j2, this.g7);
        if (t9aVar != null) {
            int i14 = i10 + min4;
            if (fe2Var.o1) {
                int M5 = i14 - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.R1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - bm.M(f);
                int M7 = bm.M(30.0f);
                if (!this.L4) {
                    i4 = -bm.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i15 = i4 + i14;
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int M8 = i15 - bm.M(f2);
                if (this.L4) {
                    i5 = -bm.M(34.0f);
                } else {
                    i5 = 0;
                }
                t9aVar.h(M6, M7, M8, i14 + i5);
            } else {
                int M9 = i14 - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - bm.M(f2);
                t9aVar.h(M10, bm.M(30.0f), M10, M10);
            }
        }
        if (md2Var != null) {
            int useTranscribeButtonProgress2 = min4 - ((int) (getUseTranscribeButtonProgress() * bm.M(34.0f)));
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
            md2Var.h(useTranscribeButtonProgress2 - bm.M(i2 + i3), bm.M(30.0f));
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        yd2 yd2Var;
        ArrayList arrayList;
        rd2 rd2Var = this.kb;
        int i2 = 0;
        if (rd2Var != null && rd2Var.u2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                E0(false);
                return true;
            } else if (this.T5.D == 16) {
                this.kb.p2(this, this.V3, this.W3);
                return true;
            } else {
                D0();
                return true;
            }
        }
        if (i == 2131296267) {
            F0();
        } else if (i == 2131296264) {
            rd2 rd2Var2 = this.kb;
            if (rd2Var2 != null) {
                if (this.T5.D == 16) {
                    rd2Var2.z(this, 0.0f, 0.0f);
                } else {
                    rd2Var2.p2(this, this.V3, this.W3);
                }
            }
        } else {
            if (i == 2131296265) {
                rd2 rd2Var3 = this.kb;
                if (rd2Var3 != null) {
                    TLRPC.Chat chat = this.Ma;
                    if (chat != null) {
                        yd2Var = this;
                        rd2Var3.f2(yd2Var, chat, this.T5.k.fwd_from.channel_post, this.h1, this.i1, false);
                    } else {
                        yd2Var = this;
                        TLRPC.User user = yd2Var.Ka;
                        if (user != null) {
                            rd2Var3.c0(yd2Var, user, yd2Var.h1, yd2Var.i1);
                        } else if (yd2Var.Na != null) {
                            rd2Var3.Y0(yd2Var);
                        }
                    }
                }
            } else {
                yd2Var = this;
                if (i == 2131296270) {
                    rd2 rd2Var4 = yd2Var.kb;
                    if (rd2Var4 != null) {
                        rd2Var4.H(yd2Var);
                    }
                } else if (i == 2131296263 && yd2Var.kb != null && (arrayList = yd2Var.T5.C2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        cc7 cc7Var = (cc7) obj;
                        if (cc7Var.O) {
                            yd2Var.kb.v1(cc7Var);
                            break;
                        }
                    }
                }
            }
            if ((!fc7.b5(yd2Var.T5.k) || yd2Var.T5.q4() || (yd2Var.T5.S3() && MediaController.y().H(yd2Var.T5))) && yd2Var.I4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        yd2Var = this;
        if (!fc7.b5(yd2Var.T5.k)) {
        }
        return true;
    }

    public void q1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Qb;
        float f2 = 1.0f;
        wf9 wf9Var = this.O;
        if (z2) {
            wf9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.Y4 && t2()) {
            if (wf9Var.a > 0.0f) {
                O3();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (wf9Var.a > 0.0f ? 1 : (wf9Var.a == 0.0f ? 0 : -1));
            fe2 fe2Var = this.Ab;
            if (i <= 0 && fe2Var.x0 && this.L == null && !this.Qb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + fe2Var.j0);
                wf9Var.A = 0.0f;
                wf9Var.B = false;
                if (fe2Var.h) {
                    f2 = fe2Var.L1;
                }
                wf9Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                wf9Var.A = 0.0f;
                wf9Var.B = false;
                if (fe2Var.h) {
                    f2 = fe2Var.L1;
                }
                wf9Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final boolean q2() {
        fc7 fc7Var = this.T5;
        if ((fc7Var != null && fc7Var.x2()) || this.P5) {
            return true;
        }
        return false;
    }

    public final void q3() {
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.C2 != null) {
            for (int i = 0; i < this.T5.C2.size(); i++) {
                cc7 cc7Var = (cc7) this.T5.C2.get(i);
                tx9 tx9Var = cc7Var.T;
                if (tx9Var != null) {
                    tx9Var.setCallback(this);
                    cc7Var.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.p3 != null) {
            for (int i2 = 0; i2 < this.p3.f.size(); i2++) {
                cc7 cc7Var2 = (cc7) this.p3.f.get(i2);
                tx9 tx9Var2 = cc7Var2.T;
                if (tx9Var2 != null) {
                    tx9Var2.setCallback(this);
                    cc7Var2.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (B2()) {
            invalidate();
        }
    }

    public final void q4() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().x2() != null && getDelegate().x2().y(this.T5)) {
            ryb x2 = getDelegate().x2();
            int i3 = 0;
            if (x2.q0) {
                c = 2;
            } else if (x2.s0) {
                c = 3;
            } else if (x2.u0) {
                c = 4;
            } else if (l2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.T1) {
                    i2 = this.p0 - bm.M(10.0f);
                } else {
                    boolean z = this.U1;
                    int i4 = this.p0;
                    if (z) {
                        M2 = bm.M(1.0f);
                    } else {
                        M2 = bm.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().x2().b0(bm.M(10.0f) + i2 + this.a2, this.Y1);
            } else if (c == 1) {
                h4();
                getDelegate().x2().b0((int) this.v3, (int) this.w3);
            } else if (c == 3) {
                ac7 ac7Var = this.K;
                if (ac7Var != null && !ac7Var.i) {
                    i = (int) this.v3;
                } else {
                    float f = 12.0f;
                    if (this.T5.Y3()) {
                        i = getExtraTextX() + bm.M(12.0f) + this.S6;
                        if (this.T5.D == 19) {
                            i -= Math.max(0, (bm.M(14.0f) + (Math.max(this.c8, this.e8) + i)) - bm.q.x);
                        }
                    } else {
                        boolean z2 = this.F6;
                        int i5 = this.S6;
                        if (z2) {
                            M = bm.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.J) {
                                f = 18.0f;
                            }
                            M = bm.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.Ab.h0)) - bm.M(1.33f);
                int i6 = this.r0;
                h4();
                ryb x22 = getDelegate().x2();
                int M4 = bm.M(10.0f) + M3;
                ae2 ae2Var = this.s0;
                if (ae2Var != null) {
                    i3 = ae2Var.o;
                }
                x22.b0(M4 - i3, bm.M(22.0f) + i6);
            } else {
                getDelegate().x2().b0(this.o0, this.u0);
            }
        }
    }

    public final int r0(fc7 fc7Var, ac7 ac7Var, boolean z) {
        ac7 ac7Var2 = ac7Var;
        hm hmVar = this.U0;
        hmVar.p0 = true;
        ImageReceiver imageReceiver = this.F7;
        imageReceiver.p0 = true;
        ImageReceiver imageReceiver2 = this.Y7;
        imageReceiver2.p0 = true;
        ImageReceiver imageReceiver3 = this.K7;
        imageReceiver3.p0 = true;
        int i = 0;
        if (ac7Var2 != null) {
            ArrayList arrayList = ac7Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != ac7Var2.f.size()) {
                    ac7Var2.a();
                }
                this.Zd = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    fc7 fc7Var2 = (fc7) arrayList.get(i);
                    xb7 e = ac7Var2.e(fc7Var2);
                    if (e != null && (e.l & 1) != 0) {
                        J3(fc7Var2, ac7Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.s3)) {
                            h4();
                            this.Zd = (int) (i2 + this.w3);
                            this.ae = this.p3;
                        }
                        i2 = this.v0 + this.x0 + i2;
                    }
                    i++;
                    ac7Var2 = ac7Var;
                }
                return i2;
            }
        }
        J3(fc7Var, ac7Var, false, false, false, false);
        hmVar.p0 = false;
        imageReceiver.p0 = false;
        imageReceiver2.p0 = false;
        imageReceiver3.p0 = false;
        h4();
        return this.v0 + this.x0;
    }

    public final boolean r1(Canvas canvas) {
        boolean z = this.Qb;
        float f = 1.0f;
        wf9 wf9Var = this.O;
        if (z) {
            wf9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.Y4 || !t2()) {
            return false;
        }
        if (wf9Var.a > 0.0f) {
            O3();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (wf9Var.a > 0.0f ? 1 : (wf9Var.a == 0.0f ? 0 : -1));
        fe2 fe2Var = this.Ab;
        if (i <= 0 && fe2Var.x0 && this.L == null && !this.Qb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + fe2Var.j0);
            if (fe2Var.h) {
                f = fe2Var.L1;
            }
            wf9Var.e(canvas, f);
            canvas.restore();
        } else {
            if (fe2Var.h) {
                f = fe2Var.L1;
            }
            wf9Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final boolean r2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.r2():boolean");
    }

    public final void r3() {
        sd2 sd2Var = this.Nc;
        if (sd2Var != null) {
            tx9 tx9Var = sd2Var.p;
            if (tx9Var != null) {
                tx9Var.setState(StateSet.NOTHING);
            }
            this.Nc.e.c(false);
            this.Nc = null;
            invalidate();
        }
    }

    public final void r4(int i, int i2) {
        ArrayList arrayList;
        dc7 dc7Var = this.p3;
        fe2 fe2Var = this.Ab;
        if (dc7Var != null && (arrayList = dc7Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                cc7 cc7Var = (cc7) obj;
                ArrayList arrayList2 = cc7Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((d1b) obj2).i((i - cc7Var.r(this.p3.f, fe2Var)) - this.v3, getWidth(), (i2 - cc7Var.r(this.p3.f, fe2Var)) - this.w3);
                }
            }
        }
        StaticLayout staticLayout = this.W7;
        if (staticLayout != null) {
            float height = (-this.a8) - staticLayout.getHeight();
            ArrayList arrayList3 = this.lc;
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                ((d1b) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            ArrayList arrayList4 = getMessageObject().C2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                cc7 cc7Var2 = (cc7) obj4;
                ArrayList arrayList5 = cc7Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((d1b) obj5).i((i - cc7Var2.r(getMessageObject().C2, fe2Var)) - this.u0, getWidth(), (i2 - cc7Var2.r(getMessageObject().C2, fe2Var)) - this.u0);
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.C0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0(yd2 yd2Var) {
        if (yd2Var == null) {
            return;
        }
        yd2Var.i6 = this.i6;
        yd2Var.v6 = this.v6;
        yd2Var.k6 = this.k6;
        yd2Var.l6 = this.l6;
        yd2Var.m6 = this.m6;
        yd2Var.n6 = this.n6;
        yd2Var.o6 = this.o6;
        yd2Var.p6 = this.p6;
        yd2Var.q6 = this.q6;
        yd2Var.r6 = this.r6;
        yd2Var.s6 = this.s6;
        yd2Var.t6 = this.t6;
        yd2Var.w6 = this.w6;
        yd2Var.x6 = this.x6;
        yd2Var.y6 = this.y6;
        yd2Var.b7 = this.b7;
        yd2Var.c7 = this.c7;
        yd2Var.d7 = this.d7;
        yd2Var.e7 = this.e7;
        yd2Var.f7 = this.f7;
    }

    public final void s1(Canvas canvas, aw9 aw9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (aw9Var != null && f > 0.0f && aw9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.o0, this.u0);
            aw9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean s2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.s2():boolean");
    }

    public final void s3() {
        zd2 zd2Var = this.w2;
        if (zd2Var != null) {
            zd2Var.h = false;
        }
        b61 b61Var = this.Ya;
        if (b61Var != null) {
            b61Var.c(false);
        }
        Drawable drawable = this.J2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        zd2 zd2Var2 = this.w2;
        if (zd2Var2 != null && zd2Var2.g != null) {
            for (int i = 0; i < this.w2.g.size(); i++) {
                td2 td2Var = (td2) this.w2.g.get(i);
                b61 b61Var2 = td2Var.f;
                if (b61Var2 != null) {
                    b61Var2.c(false);
                }
                tx9 tx9Var = td2Var.g;
                if (tx9Var != null) {
                    tx9Var.setState(StateSet.NOTHING);
                }
            }
        }
    }

    public void s4() {
        int compactAvatarColumnDp;
        fc7 fc7Var = this.T5;
        if (fc7Var == null) {
            return;
        }
        float f = this.be + this.ce;
        if (!fc7Var.Y3() || this.T5.E2) {
            f += this.r1;
        }
        if (B2()) {
            f += getCompactSideMenuShift();
        } else if (this.c7 && !this.T5.Y3() && this.L != null) {
            if (m3()) {
                compactAvatarColumnDp = 48;
            } else {
                compactAvatarColumnDp = getCompactAvatarColumnDp();
            }
            f += bm.M(71 - compactAvatarColumnDp) * this.e7;
        }
        setTranslationX(f);
    }

    public void setAllowAssistant(boolean z) {
        this.P6 = z;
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
        if (this.yb) {
            this.zb = f;
            invalidate();
        } else {
            super.setAlpha(f);
        }
        xb7 xb7Var = this.L;
        if ((xb7Var != null && (xb7Var.c != 0 || xb7Var.a != 0)) || ((this.x && !fc7.b5(this.T5.k)) || this.V7 == null || this.W7 == null)) {
            xb7 xb7Var2 = this.L;
            if (xb7Var2 != null) {
                int i = xb7Var2.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return;
                }
            }
            this.O.getClass();
        }
        invalidate();
    }

    public void setAnimationOffsetX(float f) {
        if (this.ce != f) {
            this.ce = f;
            s4();
        }
    }

    public void setAvatar(fc7 fc7Var) {
        if (fc7Var != null) {
            if (!this.J6 && !n2() && !m2()) {
                this.Da = null;
                return;
            }
            Drawable drawable = fc7Var.n2;
            ImageReceiver imageReceiver = this.F7;
            if (drawable != null) {
                imageReceiver.e0(drawable);
                return;
            }
            TLRPC.User user = this.Ba;
            ad0 ad0Var = this.G7;
            if (user != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (userProfilePhoto != null) {
                    this.Da = userProfilePhoto.photo_small;
                } else {
                    this.Da = null;
                }
                ad0Var.q(user);
                imageReceiver.T(this.Ba, ad0Var, null, nf6.e(360928), 1, false);
                return;
            }
            TLRPC.Chat chat = this.Ca;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    this.Da = chatPhoto.photo_small;
                } else {
                    this.Da = null;
                }
                if (chat.signature_profiles && fc7.E0(fc7Var.k) != 1271266957) {
                    long n = qi3.n(fc7Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = fc7Var.K1;
                    if (i >= 0) {
                        TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(n));
                        ad0Var.q(Z1);
                        imageReceiver.S(Z1, ad0Var, null);
                        return;
                    }
                    TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-n));
                    ad0Var.p(M0);
                    imageReceiver.S(M0, ad0Var, null);
                    return;
                }
                ad0Var.p(this.Ca);
                imageReceiver.S(this.Ca, ad0Var, null);
            } else if (fc7Var.A4()) {
                TLRPC.Photo photo = fc7Var.V0;
                if (photo != null) {
                    imageReceiver.b0(gu5.i(uf4.y(photo.sizes, bm.M(50.0f), false, null, true), fc7Var.V0), "50_50", ad0Var, null, null, 0);
                }
            } else {
                this.Da = null;
                ad0Var.j(fc7Var.d1(), null, null, null);
                imageReceiver.b0(null, null, ad0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.setBackgroundTopY(boolean):void");
    }

    public void setCompactAfterOwn(boolean z) {
        this.je = z;
    }

    public void setCompactAfterService(boolean z) {
        this.ke = z;
    }

    public void setCompactAfterUnread(boolean z) {
        this.le = z;
    }

    public void setDelegate(rd2 rd2Var) {
        this.kb = rd2Var;
    }

    public void setDrawSelectionBackground(boolean z) {
        if (this.k1 != z) {
            this.k1 = z;
            invalidate();
        }
    }

    public void setEnterTransitionInProgress(boolean z) {
        this.x = z;
        invalidate();
    }

    public void setFullyDraw(boolean z) {
        this.K0 = z;
    }

    public void setHideSideButtonByQuickShare(boolean z) {
        if (this.V8 != z) {
            this.V8 = z;
            boolean z2 = this.e6;
            this.e6 = true;
            invalidate();
            this.e6 = z2;
        }
    }

    public void setHighlighted(boolean z) {
        if (this.A6 != z) {
            this.A6 = z;
            if (z) {
                this.r3 = null;
                this.B6 = false;
                this.C6 = 0;
            } else {
                this.E6 = System.currentTimeMillis();
                this.B6 = true;
                this.C6 = 300;
            }
            m4();
            if (this.F4) {
                this.H4.o = J2();
            } else {
                this.G4.p = J2();
            }
            invalidate();
            if (getParent() != null) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setImageCoords(RectF rectF) {
        I3(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public void setInstantButtonPressed(boolean z) {
        b61 b61Var = this.H2;
        if (b61Var == null) {
            b61Var = new b61(this);
            this.H2 = b61Var;
        }
        this.G2 = z;
        b61Var.c(z);
    }

    public void setInvalidateListener(Runnable runnable) {
        this.fd = runnable;
    }

    public void setInvalidateSpoilersParent(boolean z) {
        this.n0 = z;
    }

    public void setInvalidatesParent(boolean z) {
        this.e6 = z;
    }

    public void setIsUpdating(boolean z) {
        this.P0 = true;
    }

    public void setMessageObjectInternal(defpackage.fc7 r68) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.setMessageObjectInternal(fc7):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.ed = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        m4();
        if (this.F4) {
            this.H4.o = J2();
        } else {
            this.G4.p = J2();
        }
        invalidate();
    }

    public void setResourcesProvider(k0c k0cVar) {
        this.ic = k0cVar;
        this.N.b = k0cVar;
        RadialProgress2 radialProgress2 = this.Q0;
        if (radialProgress2 != null) {
            radialProgress2.F = k0cVar;
        }
        RadialProgress2 radialProgress22 = this.R0;
        if (radialProgress22 != null) {
            radialProgress22.F = k0cVar;
        }
        fz9 fz9Var = this.g3;
        if (fz9Var != null) {
            fz9Var.n = k0cVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.ee = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        ho4.a(this, z);
    }

    public void setScrimReaction(Integer num) {
        this.O.z = num;
    }

    public void setSelectedBackgroundProgress(float f) {
        this.rb = f;
        invalidate();
    }

    public void setShowTopic(boolean z) {
        if (this.md != z) {
            this.md = z;
            y2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.be != f) {
            this.be = f;
            s4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.lc;
            if (i >= arrayList.size()) {
                break;
            }
            ((d1b) arrayList.get(i)).invalidateSelf();
            i++;
        }
        dc7 dc7Var = this.p3;
        if (dc7Var != null && dc7Var.f != null) {
            for (int i2 = 0; i2 < this.p3.f.size(); i2++) {
                cc7 cc7Var = (cc7) this.p3.f.get(i2);
                for (int i3 = 0; i3 < cc7Var.y.size(); i3++) {
                    ((d1b) cc7Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            for (int i4 = 0; i4 < getMessageObject().C2.size(); i4++) {
                cc7 cc7Var2 = (cc7) getMessageObject().C2.get(i4);
                for (int i5 = 0; i5 < cc7Var2.y.size(); i5++) {
                    ((d1b) cc7Var2.y.get(i5)).invalidateSelf();
                }
            }
        }
    }

    public void setTimeAlpha(float f) {
        this.n4 = f;
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
    }

    public final void t0(yd2 yd2Var) {
        c1b c1bVar;
        if (yd2Var != null && (c1bVar = yd2Var.ia) != null) {
            int i = (Integer) c1bVar.k.get(yd2Var);
            if (i == null) {
                i = 0;
            }
            this.ja = i;
            c1b c1bVar2 = this.ia;
            if (c1bVar2 != null) {
                c1bVar2.k.put(this, i);
            }
        }
    }

    public final void t1(Canvas canvas) {
        float f;
        boolean z;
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
        if (this.Rb) {
            f = bm.M(4.0f);
        } else {
            f = 0.0f;
        }
        boolean z2 = true;
        if (MediaController.y().H(this.T5) && MediaController.y().G()) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !this.Zb) {
            z2 = false;
        }
        float f11 = this.Tb;
        if (z) {
            if (f11 != 1.0f) {
                float f12 = f11 + 0.07272727f;
                this.Tb = f12;
                if (f12 > 1.0f) {
                    this.Tb = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f11 != 0.0f) {
            float f13 = f11 - 0.10666667f;
            this.Tb = f13;
            if (f13 < 0.0f) {
                this.Tb = 0.0f;
            } else {
                invalidate();
            }
        }
        float f14 = this.Ub;
        if (z2) {
            if (f14 != 1.0f) {
                float f15 = f14 + 0.10666667f;
                this.Ub = f15;
                if (f15 > 1.0f) {
                    this.Ub = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f14 != 0.0f) {
            float f16 = f14 - 0.10666667f;
            this.Ub = f16;
            if (f16 < 0.0f) {
                this.Ub = 0.0f;
            } else {
                invalidate();
            }
        }
        if (z) {
            f2 = bm.H.getInterpolation(this.Tb);
        } else {
            f2 = this.Tb;
        }
        fe2 fe2Var = this.Ab;
        if (fe2Var.l2) {
            boolean z3 = this.Rb;
            float f17 = fe2Var.L1;
            if (!z3) {
                f17 = 1.0f - f17;
            }
            f = bm.M(4.0f) * f17;
        }
        float M = (bm.M(16.0f) * f2) + f;
        int i2 = (this.Tb > 0.0f ? 1 : (this.Tb == 0.0f ? 0 : -1));
        hm hmVar = this.U0;
        if (i2 > 0) {
            float f18 = hmVar.N0 / 2.0f;
            on9 on9Var = p0c.mm;
            if (on9Var == null) {
                on9Var = new on9((byte) 4);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, fp2.p(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                on9Var.b = radialGradient;
                Paint paint = new Paint();
                on9Var.c = paint;
                on9Var.d = new Matrix();
                paint.setShader(radialGradient);
                p0c.mm = on9Var;
            }
            float q = hmVar.q();
            float r = hmVar.r();
            float f19 = this.Tb;
            Paint paint2 = (Paint) on9Var.c;
            f5 = 255.0f;
            Matrix matrix = (Matrix) on9Var.d;
            f3 = 2.0f;
            f4 = 0.10666667f;
            if (((int) q) + (((int) r) << 12) + (((int) f18) << 24) != 0) {
                matrix.reset();
                float f20 = f18 / 100.0f;
                matrix.setTranslate(q, r);
                matrix.preScale(f20, f20);
                ((RadialGradient) on9Var.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f19 * 255.0f));
            canvas.drawCircle(q, r, f18, paint2);
        } else {
            f3 = 2.0f;
            f4 = 0.10666667f;
            f5 = 255.0f;
        }
        float O = bm.O(1.5f) + hmVar.L0 + M;
        float O2 = bm.O(1.5f) + hmVar.M0 + M;
        float v = (hmVar.v() - bm.O(1.5f)) - M;
        float w = (hmVar.w() - bm.O(1.5f)) - M;
        RectF rectF = this.f4;
        rectF.set(O, O2, v, w);
        if (this.Sb == 1.0f && (this.R1 || getVideoTranscriptionProgress() <= 0.0f)) {
            i = -1;
        } else {
            int alpha = p0c.e2.getAlpha();
            Paint paint3 = p0c.e2;
            float f21 = this.Sb;
            if (!this.R1) {
                f6 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f6 = 1.0f;
            }
            paint3.setAlpha((int) (f21 * f6 * alpha));
            i = alpha;
        }
        jsc jscVar = this.gc;
        if (jscVar != null && jscVar.j) {
            float f22 = hmVar.L0;
            float f23 = hmVar.M0;
            jscVar.setBounds((int) f22, (int) f23, (int) (f22 + hmVar.N0), (int) (f23 + hmVar.O0));
            this.gc.draw(canvas);
        }
        int alpha2 = p0c.e2.getAlpha();
        float strokeWidth = p0c.e2.getStrokeWidth();
        if (this.Sb == 1.0f) {
            f7 = this.T5.b0;
        } else {
            f7 = this.cc;
        }
        if (f2 > 0.0f) {
            float width = rectF.width() / f3;
            p0c.e2.setStrokeWidth((0.5f * strokeWidth * this.Tb) + strokeWidth);
            p0c.e2.setAlpha((int) (alpha2 * this.Tb * 0.3f));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, p0c.e2);
            p0c.e2.setAlpha(alpha2);
            double d = ((-360.0f) * f7) + 180.0f;
            f8 = 0.0f;
            float f24 = f2;
            double d2 = width;
            this.Xb = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
            this.Yb = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            p0c.g2.setColor(-1);
            Paint paint4 = p0c.g2;
            float min = Math.min(1.0f, f24) * f5;
            if (!this.R1) {
                f10 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f10 = 1.0f;
            }
            paint4.setAlpha((int) (min * f10));
            canvas.drawCircle(this.Xb, this.Yb, (bm.M(3.0f) * this.Ub) + (bm.M(5.0f) * f24) + bm.M(3.0f), p0c.g2);
        } else {
            f8 = 0.0f;
        }
        float f25 = this.bc;
        if (f25 != f8) {
            float f26 = f25 - f4;
            this.bc = f26;
            if (f26 < f8) {
                f9 = f8;
                this.bc = f9;
            } else {
                f9 = f8;
                invalidate();
            }
        } else {
            f9 = f8;
        }
        if (this.bc != f9) {
            if (i == -1) {
                i = p0c.e2.getAlpha();
            }
            float f27 = alpha2;
            p0c.e2.setAlpha((int) ((1.0f - this.bc) * f27));
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, p0c.e2);
            p0c.e2.setAlpha((int) (f27 * this.bc));
            canvas.drawArc(rectF, -90.0f, this.ac * 360.0f, false, p0c.e2);
            i = i;
        } else {
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, p0c.e2);
        }
        if (i != -1) {
            p0c.e2.setAlpha(i);
        }
        p0c.e2.setStrokeWidth(strokeWidth);
    }

    public final boolean t2() {
        fc7 fc7Var = this.T5;
        if (fc7Var != null && fc7Var.a6()) {
            xb7 xb7Var = this.L;
            if (xb7Var != null) {
                int i = xb7Var.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return false;
                }
            }
            this.O.getClass();
            return true;
        }
        return false;
    }

    public final void t3(int i) {
        rd6 rd6Var;
        rd6 rd6Var2 = this.x4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < rd6Var2.a; i2++) {
                if (((Pair) ((ArrayList) rd6Var2.e).get(i2)).second == valueOf) {
                    rd6Var2.k(i2);
                }
            }
        } else {
            rd6Var2.e(true);
        }
        ae2 ae2Var = this.s0;
        if (ae2Var != null && (rd6Var = ae2Var.i) != null) {
            rd6Var.e(true);
        }
        this.t4 = null;
        ae2 ae2Var2 = this.s0;
        if (ae2Var2 != null) {
            ae2Var2.j = null;
        }
        if (this.u4 != null) {
            if (this.y4 == i || i == -1) {
                this.u4 = null;
                this.y4 = -1;
                this.vc = false;
                this.wc = false;
                invalidate();
            }
        }
    }

    public final void t4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.t4():void");
    }

    public final boolean u() {
        if (this.T5.y2() && !this.T5.O0 && this.ea == 0.0f && this.V0.m() != null) {
            return false;
        }
        return true;
    }

    public final void u0(yd2 yd2Var) {
        yd2Var.S3(this.Rc, this.Tc, this.Uc, this.Vc, this.Wc, this.L0, this.M0, this.vb, this.wb, this.Sc);
    }

    public final void u1(Canvas canvas, Integer num, float f, boolean z) {
        xb7 xb7Var = this.L;
        if (xb7Var != null) {
            int i = xb7Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        wf9 wf9Var = this.O;
        wf9Var.getClass();
        wf9Var.A = f;
        wf9Var.B = z;
        wf9Var.d(canvas, this.Ab.L1, num);
    }

    public final boolean u2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final void u3() {
        if (this.r3 != null) {
            this.r3 = null;
        }
        ArrayList arrayList = this.A4;
        if (arrayList.isEmpty()) {
            return;
        }
        this.z4.addAll(arrayList);
        arrayList.clear();
    }

    public final hx9 u4() {
        if (this.T5 != null && b3()) {
            return (hx9) this.T5.z2.g.get(0);
        }
        return null;
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.v():void");
    }

    public final void v0() {
        if (this.p7 == null) {
            this.p7 = new ImageReceiver[3];
            this.q7 = new ad0[3];
            this.r7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.p7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.p7[i].o0(bm.M(12.0f));
                    this.q7[i] = new ad0((k0c) null);
                    this.q7[i].s(bm.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v1(nu1 nu1Var, Canvas canvas, int i, Integer num, float f) {
        xb7 xb7Var = this.L;
        if (xb7Var != null) {
            int i2 = xb7Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        wf9 wf9Var = this.O;
        wf9Var.getClass();
        wf9Var.A = f;
        wf9Var.f(nu1Var, canvas, i, num);
    }

    public final boolean v2() {
        ArrayList arrayList;
        dc7 dc7Var = this.p3;
        if (dc7Var != null && (arrayList = dc7Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((cc7) obj).y.isEmpty()) {
                    return true;
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            ArrayList arrayList2 = getMessageObject().C2;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                if (!((cc7) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void v3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        hd2 hd2Var = this.pc;
        vk9 vk9Var = this.w;
        vk9Var.a(hd2Var);
        hd2 hd2Var2 = this.qc;
        vk9Var.a(hd2Var2);
        fc7 fc7Var = this.T5;
        if (fc7Var != null) {
            boolean isEmpty = TextUtils.isEmpty(fc7Var.z);
            fc7 fc7Var2 = this.T5;
            if (!isEmpty) {
                charSequence = fc7Var2.z;
            } else {
                charSequence = fc7Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = ls4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    ls4[] ls4VarArr = (ls4[]) spanned.getSpans(0, spanned.length(), ls4.class);
                    for (ls4 ls4Var : ls4VarArr) {
                        if (ls4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(ls4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(ls4Var.b.date));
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
                        vk9Var.a(hd2Var2);
                        vk8 vk8Var = new vk8(vk9Var, hd2Var2, (byte) 12);
                        vk9Var.a.put(hd2Var2, vk8Var);
                        if (j8 > 0) {
                            bm.h3(vk8Var, j8);
                        } else {
                            bm.g3(vk8Var);
                        }
                    }
                }
            }
        }
    }

    public final boolean v4() {
        if (this.T5 != null && b3() && !B2()) {
            if ((TextUtils.isEmpty(this.T5.z) || this.w1) && this.O.p) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        tx9 tx9Var;
        xr8 xr8Var;
        jr8 jr8Var;
        sd2 sd2Var;
        sd2 sd2Var2;
        sd2 sd2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.J2;
            if (drawable != drawableArr[0] && drawable != this.B3 && drawable != drawableArr[1]) {
                be2 be2Var = this.Y0;
                if (be2Var != null) {
                    tx9Var = be2Var.x;
                } else {
                    tx9Var = null;
                }
                if (drawable == tx9Var || drawable == this.Y2 || drawable == this.cb || ((drawable != null && (((sd2Var = this.Hc) != null && drawable == sd2Var.p) || (((sd2Var2 = this.Ic) != null && drawable == sd2Var2.p) || ((sd2Var3 = this.pd) != null && drawable == sd2Var3.p)))) || ((this.O != null && (drawable instanceof io)) || (drawable instanceof ci6)))) {
                    return true;
                }
                ee2 ee2Var = this.x2;
                if (ee2Var == null || (jr8Var = ee2Var.l) == null || (drawable != jr8Var && drawable != jr8Var.a)) {
                    ArrayList arrayList = this.T4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        wd2 wd2Var = (wd2) obj;
                        if (wd2Var.w != drawable && ((xr8Var = wd2Var.x) == null || (drawable != xr8Var && drawable != xr8Var.a && drawable != xr8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public final void w(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.w(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final int w0(int i, fc7 fc7Var) {
        TLRPC.Document I0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        gd2 gd2Var;
        gd2 gd2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = fc7Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            I0 = messageMedia.document;
            this.N1 = I0;
        } else if (fc7Var.D == 0) {
            TLRPC.MessageMedia r1 = fc7.r1(fc7Var.k);
            if (r1 == null) {
                webPage = null;
            } else {
                webPage = r1.webpage;
            }
            if (webPage == null) {
                I0 = null;
            } else {
                I0 = webPage.document;
            }
            this.N1 = I0;
        } else {
            I0 = fc7Var.I0();
            this.N1 = I0;
        }
        int i4 = 0;
        if (I0 != null) {
            double d = 0.0d;
            if (fc7.a5(I0)) {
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
                Typeface typeface = bm.a;
                p0c.H2.measureText("00:00");
                this.a7 = i3 - bm.M(18.0f);
                j3(fc7Var);
                int M = bm.M(174.0f) + this.S9;
                if (!this.R1) {
                    this.g7 = Math.min(i3, M + ((int) Math.ceil(p0c.H2.measureText(bm.h0((int) d, true, false)))));
                }
                this.H4.m = fc7Var;
                return 0;
            } else if (fc7.U4(this.N1)) {
                this.M1 = (byte) 4;
                if (!fc7Var.y5()) {
                    l4();
                    String j0 = bm.j0(this.N1.size, false, false);
                    this.i3 = (int) Math.ceil(p0c.w2.measureText(j0));
                    this.h3 = new StaticLayout(j0, p0c.w2, this.i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (fc7.T3(this.N1)) {
                F1();
                this.M1 = (byte) 5;
                int M2 = i3 - bm.M(92.0f);
                if (M2 < 0) {
                    M2 = bm.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(fc7Var.C1(true).replace('\n', ' '), p0c.I2, i6 - bm.M(12.0f), truncateAt);
                gd2 gd2Var3 = this.N4;
                TextPaint textPaint = p0c.I2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                gd2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.N4.d.getLineCount() > 0) {
                    this.N4.e = -((int) Math.ceil(gd2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.N4.d.getLineWidth(0);
                    if (bm.M(104.0f) + lineWidth > this.g7) {
                        this.g7 = bm.M(104.0f) + lineWidth;
                    }
                }
                this.N4.f = new StaticLayout(TextUtils.ellipsize(fc7Var.A1(true).replace('\n', ' '), p0c.J2, i6, truncateAt), p0c.J2, i6, alignment, 1.0f, 0.0f, false);
                if (this.N4.f.getLineCount() > 0) {
                    this.N4.g = -((int) Math.ceil(gd2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.N4.f.getLineWidth(0);
                    if (bm.M(104.0f) + lineWidth2 > this.g7) {
                        this.g7 = bm.M(104.0f) + lineWidth2;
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
                int ceil = (int) Math.ceil(p0c.H2.measureText(bm.l0(i7, i7)));
                this.a7 = this.g7 - bm.M(28.0f);
                return ceil;
            } else if (fc7.C3(this.N1, fc7Var.F2())) {
                this.M1 = (byte) 2;
                if (!fc7Var.y5()) {
                    String M0 = wi6.M0(2131753956, "AttachGif");
                    this.F3 = (int) Math.ceil(p0c.w2.measureText(M0));
                    TextPaint textPaint2 = p0c.w2;
                    int i8 = this.F3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.A3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = bm.j0(this.N1.size, false, false);
                    this.i3 = (int) Math.ceil(p0c.w2.measureText(j02));
                    this.h3 = new StaticLayout(j02, p0c.w2, this.i3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.N1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.N1.mime_type.toLowerCase().startsWith("video/mp4"))) || fc7.g3(this.N1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.O1 = z;
                if (!z) {
                    i3 += bm.M(30.0f);
                }
                int i9 = i3;
                this.M1 = (byte) 1;
                String D = uf4.D(this.N1);
                if (D.length() == 0) {
                    D = wi6.M0(2131753960, "AttachDocument");
                }
                StaticLayout c = gcb.c(D, p0c.A2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
                this.h3 = c;
                this.j3 = Integer.MIN_VALUE;
                if (c != null && c.getLineCount() > 0) {
                    int i10 = 0;
                    for (int i11 = 0; i11 < this.h3.getLineCount(); i11++) {
                        i10 = Math.max(i10, (int) Math.ceil(this.h3.getLineWidth(i11)));
                        this.j3 = Math.max(this.j3, (int) Math.ceil(-this.h3.getLineLeft(i11)));
                    }
                    i2 = Math.min(i9, i10);
                } else {
                    this.j3 = 0;
                    i2 = i9;
                }
                int min = Math.min(i9 - bm.M(30.0f), (int) Math.ceil(p0c.w2.measureText("000.0 mm / ".concat(bm.j0(this.N1.size, false, false)))));
                this.F3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(bm.j0(this.N1.size, false, false) + " " + uf4.C(this.N1), p0c.w2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.F3 < 0) {
                        this.F3 = bm.M(10.0f);
                    }
                    this.A3 = new StaticLayout(ellipsize2, p0c.w2, this.F3 + bm.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (this.O1) {
                    this.h4 = uf4.y(fc7Var.p0, 320, false, null, false);
                    this.i4 = uf4.y(fc7Var.p0, 40, false, null, false);
                    if (this.T5.H3() || (ot3.q(this.d6).l() & 1) == 0) {
                        this.h4 = null;
                    }
                    TLRPC.PhotoSize photoSize2 = this.h4;
                    hm hmVar = this.U0;
                    if (photoSize2 != null && photoSize2 != this.i4) {
                        BitmapDrawable bitmapDrawable = this.T5.I1;
                        if (bitmapDrawable != null) {
                            this.i4 = null;
                            this.j4 = bitmapDrawable;
                        }
                        photoSize = photoSize2;
                    } else {
                        this.h4 = null;
                        hmVar.G0 = true;
                        hmVar.H0 = true;
                    }
                    this.k4 = "86_86_b";
                    hmVar.X(gu5.f(photoSize, fc7Var.n0), "86_86", gu5.f(this.i4, fc7Var.n0), this.k4, this.j4, 0L, null, fc7Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void w1(Canvas canvas, boolean z) {
        float f;
        char c;
        float f2;
        int i;
        int i2;
        float f3;
        float f4;
        float M;
        float f5;
        float f6;
        ac7 ac7Var;
        if ((!this.V8 || z) && this.W8 != 0) {
            xb7 xb7Var = this.L;
            if (xb7Var == null || (ac7Var = this.K) == null || !ac7Var.i || xb7Var.h) {
                boolean Y3 = this.T5.Y3();
                fe2 fe2Var = this.Ab;
                if (Y3) {
                    float M2 = fe2Var.j1 - bm.M(40.0f);
                    this.i9 = M2;
                    ac7 ac7Var2 = this.K;
                    if (ac7Var2 != null) {
                        this.i9 = (ac7Var2.m.e - this.ce) + M2;
                    }
                } else {
                    float M3 = bm.M(8.0f) + fe2Var.k1;
                    this.i9 = M3;
                    ac7 ac7Var3 = this.K;
                    if (ac7Var3 != null) {
                        this.i9 = (ac7Var3.m.g - this.ce) + M3;
                    }
                    if (B2()) {
                        this.i9 = Math.min(this.i9, getCompactRight() - bm.M(32.0f));
                    }
                }
                float f7 = 0.0f;
                if (this.W8 == 4) {
                    this.j9 = bm.M(6.0f);
                } else {
                    float M4 = (this.j7 + fe2Var.j0) - bm.M(41.0f);
                    this.j9 = M4;
                    fc7 fc7Var = this.T5;
                    if (fc7Var.D == 19 && fc7Var.w2 < this.T9) {
                        M4 -= bm.M(22.0f);
                        this.j9 = M4;
                    }
                    ac7 ac7Var4 = this.K;
                    if (ac7Var4 != null) {
                        zb7 zb7Var = ac7Var4.m;
                        float f8 = M4 + zb7Var.h;
                        this.j9 = f8;
                        if (zb7Var.j) {
                            this.j9 = f8 - getTranslationY();
                        }
                    }
                    if (this.T5.a6()) {
                        wf9 wf9Var = this.O;
                        wf9Var.getClass();
                        if (this.Qb) {
                            this.j9 -= (1.0f - getVideoTranscriptionProgress()) * wf9Var.i(fe2Var.L1);
                        } else if (wf9Var.a > 0.0f) {
                            this.j9 -= wf9Var.i(fe2Var.L1);
                        }
                    }
                }
                if (this.W8 != 4) {
                    float M5 = ((this.j7 + fe2Var.j0) - bm.M(32.0f)) / 2.0f;
                    if (this.j9 < M5) {
                        this.j9 = M5;
                    }
                }
                if (this.T5.D == 19) {
                    if (this.W8 == 3 && this.s7 != null) {
                        f6 = bm.M(18.0f);
                        this.j9 = f6;
                    } else {
                        this.j9 = 0.0f;
                        f6 = 0.0f;
                    }
                    this.j9 = f6 + this.mb;
                }
                if (!this.T5.Y3() && this.Qb && !this.R1) {
                    if (this.J6) {
                        M = (bm.f3(this.c7, C2()) - bm.u) * 0.7f;
                    } else {
                        M = bm.M(50.0f);
                    }
                    if (this.Rb) {
                        f5 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f5 = 0.0f;
                    }
                    if (this.Rb) {
                        f7 = bm.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (fe2Var.l2) {
                        boolean z2 = this.Rb;
                        float f9 = fe2Var.L1;
                        if (!z2) {
                            f9 = 1.0f - f9;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f9 * M;
                        boolean z3 = this.Rb;
                        float f10 = fe2Var.L1;
                        if (!z3) {
                            f10 = 1.0f - f10;
                        }
                        f7 = (1.0f - getVideoTranscriptionProgress()) * f10 * bm.M(28.0f);
                    }
                    this.i9 -= f5;
                    this.j9 -= f7;
                    if (B2()) {
                        float compactRight = getCompactRight() - bm.M(32.0f);
                        this.i9 = bm.V1(Math.min(this.U0.v() + bm.M(8.0f), compactRight), Math.min(this.i9 + f5, compactRight), getVideoTranscriptionProgress());
                    }
                }
                int i3 = 1;
                this.X8 = true;
                if (this.W8 == 3) {
                    if (!this.x || fc7.b5(this.T5.k)) {
                        U0(canvas, 1.0f);
                        return;
                    }
                    return;
                }
                float f11 = this.i9;
                float f12 = this.j9;
                float M6 = bm.M(32.0f) + f11;
                float f13 = this.j9;
                if (this.Y8 == 5) {
                    f = 64.0f;
                } else {
                    f = 32.0f;
                }
                RectF rectF = this.f4;
                rectF.set(f11, f12, M6, f13 + bm.M(f));
                if (rectF.right >= getMeasuredWidth()) {
                    this.X8 = false;
                    return;
                }
                int i4 = (int) ((1.0f - this.y.e) * 255.0f);
                if (i4 != 255) {
                    float f14 = this.i9;
                    f2 = 32.0f;
                    i = -1;
                    c = 0;
                    i2 = canvas.saveLayerAlpha(f14, this.j9, bm.M(32.0f) + f14, this.j9 + bm.M(64.0f), i4);
                } else {
                    c = 0;
                    f2 = 32.0f;
                    i = -1;
                    i2 = -1;
                }
                O3();
                if (this.W8 == 4 && this.Y8 == 5 && this.Z8) {
                    Path path = this.e9;
                    if (path == null) {
                        this.e9 = new Path();
                    } else {
                        path.rewind();
                    }
                    Path path2 = this.f9;
                    if (path2 == null) {
                        this.f9 = new Path();
                    } else {
                        path2.rewind();
                    }
                    if (this.g9 == null) {
                        float[] fArr = new float[8];
                        this.g9 = fArr;
                        float M7 = bm.M(16.0f);
                        fArr[3] = M7;
                        fArr[2] = M7;
                        fArr[1] = M7;
                        fArr[c] = M7;
                    }
                    if (this.h9 == null) {
                        this.h9 = r2;
                        float M8 = bm.M(16.0f);
                        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                    }
                    RectF rectF2 = bm.P;
                    float f15 = this.i9;
                    f3 = 16.0f;
                    f4 = 2.0f;
                    rectF2.set(f15, this.j9, bm.M(f2) + f15, this.j9 + bm.M(f2));
                    Path path3 = this.e9;
                    float[] fArr3 = this.g9;
                    Path.Direction direction = Path.Direction.CW;
                    path3.addRoundRect(rectF2, fArr3, direction);
                    rectF2.set(this.i9, this.j9 + bm.M(f2), this.i9 + bm.M(f2), this.j9 + bm.M(64.0f));
                    this.f9.addRoundRect(rectF2, this.h9, direction);
                    byte b = this.c9;
                    Path path4 = this.e9;
                    if (b == 4) {
                        canvas.drawPath(path4, d2(1.0f, 2));
                        canvas.drawPath(this.f9, d2(1.0f, 1));
                    } else {
                        canvas.drawPath(path4, d2(1.0f, 1));
                        canvas.drawPath(this.f9, d2(1.0f, 2));
                    }
                } else {
                    f3 = 16.0f;
                    f4 = 2.0f;
                    float M9 = bm.M(16.0f);
                    float M10 = bm.M(16.0f);
                    if (this.Z8) {
                        i3 = 2;
                    }
                    canvas.drawRoundRect(rectF, M9, M10, d2(1.0f, i3));
                }
                byte b2 = this.W8;
                if (b2 == 2) {
                    Drawable f22 = f2("drawableGoIcon");
                    rg0.s(f22, (this.i9 + bm.M(f3)) - (f22.getIntrinsicWidth() / f4), (this.j9 + bm.M(f3)) - (f22.getIntrinsicHeight() / f4));
                    f22.draw(canvas);
                } else {
                    float f16 = this.i9;
                    if (b2 == 4) {
                        int M11 = (int) (f16 + bm.M(f3));
                        int M12 = (int) (this.j9 + bm.M(f3));
                        Drawable f23 = f2("drawableCloseIcon");
                        int intrinsicWidth = f23.getIntrinsicWidth() / 2;
                        int intrinsicHeight = f23.getIntrinsicHeight() / 2;
                        f23.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                        rg0.s(f23, this.i9 + bm.M(4.0f), this.j9 + bm.M(4.0f));
                        canvas.save();
                        canvas.scale(0.65f, 0.65f, f23.getBounds().centerX(), f23.getBounds().centerY());
                        f23.draw(canvas);
                        canvas.restore();
                        if (this.Y8 == 5) {
                            Drawable f24 = f2("drawableMoreIcon");
                            int intrinsicWidth2 = f24.getIntrinsicWidth() / 2;
                            int intrinsicHeight2 = f24.getIntrinsicHeight() / 2;
                            f24.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                            rg0.s(f24, this.i9 + bm.M(4.0f), this.j9 + bm.M(34.0f));
                            f24.draw(canvas);
                        }
                    } else {
                        int M13 = (int) (f16 + bm.M(f3));
                        int M14 = (int) (this.j9 + bm.M(f3));
                        Drawable f25 = f2("drawableShareIcon");
                        int intrinsicWidth3 = f25.getIntrinsicWidth() / 2;
                        int intrinsicHeight3 = f25.getIntrinsicHeight() / 2;
                        f25.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                        rg0.s(f25, this.i9 + bm.M(4.0f), this.j9 + bm.M(4.0f));
                        f25.draw(canvas);
                    }
                }
                if (i2 != i) {
                    canvas.restoreToCount(i2);
                }
            }
        }
    }

    public final void w2(int i, int i2, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                break;
            }
            cc7 cc7Var = (cc7) arrayList.get(i4);
            if (i >= cc7Var.n && i < cc7Var.r) {
                this.A0 = i4;
                u3();
                try {
                    kd6 o3 = o3();
                    o3.c = true;
                    o3.d(cc7Var.e, i, 0.0f);
                    cc7Var.e.getSelectionPath(i, i2, o3);
                    o3.a();
                    float f = cc7Var.w + cc7Var.h;
                    if (i2 >= cc7Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            cc7 cc7Var2 = (cc7) arrayList.get(i5);
                            int i6 = cc7Var2.r - cc7Var2.n;
                            kd6 o32 = o3();
                            o32.c = true;
                            float f2 = f + cc7Var2.f;
                            o32.d(cc7Var2.e, 0, f2);
                            f = f2 + cc7Var2.w + cc7Var2.h;
                            cc7Var2.e.getSelectionPath(0, i2 - cc7Var2.n, o32);
                            o32.a();
                            if (i2 < (cc7Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.B0) {
                        this.B6 = true;
                        this.C6 = 2500;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.m3 = -1;
        this.n3 = -1;
    }

    public final void w3(int i, int i2, String str) {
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

    public final void x1(Canvas canvas, dc7 dc7Var, Path path, boolean z, float f, float f2, float f3) {
        CornerPathEffect cornerPathEffect;
        float f4;
        int i;
        if (!path.isEmpty() && f2 > 0.0f) {
            RectF rectF = this.ud;
            path.computeBounds(rectF, false);
            canvas.save();
            canvas.scale(f, f, rectF.centerX(), rectF.centerY());
            this.vd.setColor(p0c.p1(f2 * f3, this.Bd));
            Paint paint = this.vd;
            if (z) {
                cornerPathEffect = kd6.c();
            } else {
                cornerPathEffect = null;
            }
            paint.setPathEffect(cornerPathEffect);
            canvas.drawPath(path, this.vd);
            canvas.clipRect(rectF);
            canvas.clipPath(path);
            float f5 = 1.0f / f;
            canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
            ArrayList arrayList = dc7Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                cc7 cc7Var = (cc7) obj;
                StaticLayout staticLayout = cc7Var.e;
                if (staticLayout != null) {
                    TextPaint paint2 = staticLayout.getPaint();
                    int color = paint2.getColor();
                    paint2.setColor(p0c.p1(f3, fp2.f(f2, fp2.p(color, 255), this.Cd)));
                    canvas.save();
                    if (cc7Var.n()) {
                        float f6 = dc7Var.e;
                        if (cc7Var.J) {
                            i = bm.M(10.0f);
                        } else {
                            i = 0;
                        }
                        f4 = f6 - i;
                    } else {
                        f4 = 0.0f;
                    }
                    canvas.translate(-f4, cc7Var.r(dc7Var.f, this.Ab) + this.jd + cc7Var.f);
                    cc7Var.e.draw(canvas);
                    canvas.restore();
                    paint2.setColor(color);
                }
            }
            canvas.restore();
        }
    }

    public final void x3(boolean z, boolean z2) {
        ac7 ac7Var;
        ac7 ac7Var2;
        int i;
        fc7 fc7Var;
        if (!z2 || (fc7Var = this.T5) == null || !fc7Var.a0) {
            if (z) {
                this.r3 = null;
                CheckBoxBase checkBoxBase = this.m1;
                k0c k0cVar = this.ic;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, k0cVar, this);
                    this.m1 = checkBoxBase2;
                    if (this.O0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.H != k0cVar) {
                    checkBoxBase.H = k0cVar;
                    checkBoxBase.b();
                }
                CheckBoxBase checkBoxBase3 = this.m1;
                if (C2()) {
                    i = p0c.a7;
                } else {
                    i = -1;
                }
                checkBoxBase3.A = i;
            }
            if (z && (((ac7Var = this.K) != null && ac7Var.d.size() > 1) || ((ac7Var2 = this.V5) != null && ac7Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase4 = this.l1;
                k0c k0cVar2 = this.ic;
                if (checkBoxBase4 == null) {
                    CheckBoxBase checkBoxBase5 = new CheckBoxBase(21, k0cVar2, this);
                    this.l1 = checkBoxBase5;
                    if (!checkBoxBase5.y) {
                        checkBoxBase5.y = true;
                        checkBoxBase5.b();
                    }
                    if (this.O0) {
                        this.l1.l = true;
                    }
                } else if (checkBoxBase4.H != k0cVar2) {
                    checkBoxBase4.H = k0cVar2;
                    checkBoxBase4.b();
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
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            invalidate();
            y2();
        }
    }

    public final void y0() {
        float f;
        float f2;
        int i;
        int measureText;
        boolean z;
        if (this.u2) {
            B0(0);
        }
        if (this.u2 && this.r2 == null) {
            this.D2 = bm.M(33.0f);
            CharSequence charSequence = this.z2;
            if (charSequence == null) {
                byte b = this.y2;
                if (b == 12) {
                    charSequence = wi6.M0(2131747401, null);
                } else if (b == 1) {
                    charSequence = wi6.M0(2131747405, null);
                } else if (b == 29) {
                    charSequence = wi6.M0(2131747402, null);
                } else if (b == 13) {
                    charSequence = wi6.M0(2131745185, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = wi6.M0(2131747379, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = wi6.M0(2131747409, null);
                } else if (b == 10) {
                    charSequence = wi6.M0(2131747406, null);
                } else if (b == 2) {
                    charSequence = wi6.M0(2131747393, null);
                } else if (b == 3) {
                    charSequence = wi6.M0(2131747380, null);
                } else if (b == 5) {
                    charSequence = wi6.M0(2131743030, null);
                } else if (b == 6) {
                    charSequence = wi6.M0(2131747407, null);
                } else if (b == 7) {
                    charSequence = wi6.M0(2131747377, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = wi6.M0(2131742840, null);
                    } else if (b == 14) {
                        charSequence = wi6.M0(2131743032, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = wi6.M0(2131752893, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = wi6.M0(2131747382, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = wi6.M0(2131743015, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = wi6.M0(2131753333, null);
                        } else if (b == 20) {
                            charSequence = wi6.M0(2131747397, null);
                        } else if (b == 21) {
                            charSequence = wi6.M0(2131754215, null);
                        } else if (b == 23) {
                            charSequence = wi6.M0(2131747378, null);
                        } else if (b == 24) {
                            charSequence = wi6.M0(2131747400, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.ue;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.d6).getCurrentTime()) {
                                    charSequence = wi6.M0(2131747394, null);
                                    z = false;
                                } else {
                                    if (this.ue.sold_out) {
                                        charSequence = wi6.M0(2131747395, null);
                                    } else {
                                        charSequence = wi6.M0(2131747396, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new gp2(2131231122, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = wi6.M0(2131747376, null);
                            }
                        } else if (b == 27) {
                            charSequence = wi6.M0(2131748752, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = wi6.M0(2131743031, null);
                        } else {
                            charSequence = wi6.M0(2131748865, null);
                        }
                    } else {
                        charSequence = wi6.M0(2131753603, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) fc7.r1(this.T5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = wi6.M0(2131742839, null);
                    } else {
                        charSequence = wi6.M0(2131742840, null);
                    }
                }
            }
            if (this.T5.A4() && this.g7 < (measureText = (int) (p0c.G2.measureText(charSequence, 0, charSequence.length()) + bm.M(75.0f)))) {
                this.g7 = measureText;
            }
            int M = this.g7 - bm.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, p0c.G2, M, TextUtils.TruncateAt.END), p0c.G2, bm.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            int i2 = this.g7;
            byte b2 = this.y2;
            if (b2 != 82 && b2 != 81 && b2 != 80 && b2 != 84 && b2 != 83) {
                f2 = 34.0f;
            } else {
                f2 = 13.0f;
            }
            this.D2 = i2 - bm.M(f2);
            int M2 = bm.M(46.0f) + this.v0;
            this.v0 = M2;
            if (this.T5.D == 12) {
                this.v0 = bm.M(14.0f) + M2;
            }
            if (this.T5.A4()) {
                this.v0 = bm.M(2.0f) + this.v0;
            }
            StaticLayout staticLayout2 = this.r2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.D2 - Math.ceil(this.r2.getLineWidth(0)))) / 2;
                if (this.y2 == 0) {
                    i = bm.M(8.0f);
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

    public final void y1(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, float f2, float f3, float f4, boolean z6, boolean z7) {
        float photoBottom;
        float f5;
        float f6;
        float f7;
        int M;
        int M2;
        int i;
        Drawable f22;
        Drawable drawable;
        int u0;
        float f8;
        fc7 fc7Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.M1 != 7 || ((fc7Var = this.T5) != null && fc7Var.p4())) {
            photoBottom = getPhotoBottom() + this.w0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.O.i(this.Ab.L1) + bm.M(this.J ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - bm.M(8.5f);
        fc7 fc7Var2 = this.T5;
        float M4 = (fc7Var2 == null || !fc7Var2.S2()) ? 0.0f : bm.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            yp7 yp7Var = p0c.y3;
            if (X3()) {
                if (this.T5.b6()) {
                    f5 = 1.0f;
                    u0 = p0c.u0(p0c.Tc, this.ic);
                    int i2 = this.i7;
                    f8 = z5 ? 24.0f : 22.0f;
                    yp7Var.getClass();
                    f7 = 4.0f;
                    rg0.s(yp7Var, ((i2 - bm.M(f8)) - bm.M(12.0f)) + M4, (M3 - bm.M(12.0f)) + f2);
                    yp7Var.setAlpha((int) (this.n4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    u0 = p0c.u0(p0c.ed, this.ic);
                    int i3 = this.i7;
                    f8 = z5 ? 24.0f : 22.0f;
                    yp7Var.getClass();
                    rg0.s(yp7Var, ((i3 - bm.M(f8)) - bm.M(12.0f)) + M4, (M3 - bm.M(12.0f)) + f2);
                    yp7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                u0 = p0c.u0(p0c.yb, this.ic);
                yp7Var.getClass();
                f6 = 18.5f;
                rg0.s(yp7Var, (this.i7 - bm.M(18.5f)) - bm.M(12.0f), ((f3 - bm.M(8.5f)) - bm.M(12.0f)) + f2);
                yp7Var.setAlpha((int) (f10 * 255.0f));
            }
            yp7Var.a(u0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, yp7Var.getBounds().centerX(), yp7Var.getBounds().centerY());
            }
            yp7Var.draw(canvas);
            yp7Var.setAlpha(255);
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
            if (X3()) {
                if (z6) {
                    canvas.save();
                }
                if (this.T5.b6()) {
                    drawable = f2("drawableMsgStickerCheck");
                    if (z) {
                        if (z6) {
                            canvas.translate(bm.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        rg0.s(drawable, ((this.i7 - bm.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        rg0.s(drawable, ((this.i7 - bm.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.n4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * bm.M(4.8f), 0.0f);
                        }
                        rg0.s(p0c.z3, (this.i7 - bm.M(z5 ? 28.3f : 26.3f)) - p0c.z3.getIntrinsicWidth(), (M3 - p0c.z3.getIntrinsicHeight()) + f2);
                    } else {
                        rg0.s(p0c.z3, (this.i7 - bm.M(z5 ? 23.5f : 21.5f)) - p0c.z3.getIntrinsicWidth(), (M3 - p0c.z3.getIntrinsicHeight()) + f2);
                    }
                    p0c.z3.setAlpha((int) (this.n4 * 255.0f * f10));
                    drawable = p0c.z3;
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
                        canvas.translate((f5 - f4) * bm.M(f7), 0.0f);
                    }
                    f22 = f2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    rg0.s(f22, ((this.i7 - bm.M(22.5f)) - f22.getIntrinsicWidth()) + M4, ((f3 - bm.M((this.F || this.E) ? 9.0f : 8.0f)) - f22.getIntrinsicHeight()) + f2);
                } else {
                    f22 = f2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    rg0.s(f22, ((this.i7 - bm.M(f6)) - f22.getIntrinsicWidth()) + M4, ((f3 - bm.M((this.F || this.E) ? 9.0f : 8.0f)) - f22.getIntrinsicHeight()) + f2);
                }
                f22.setAlpha((int) (f10 * 255.0f));
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, f22.getBounds().centerX(), f22.getBounds().centerY());
                }
                f22.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                f22.setAlpha(255);
            }
        }
        if (z) {
            if (X3()) {
                Drawable f23 = this.T5.b6() ? f2("drawableMsgStickerHalfCheck") : p0c.A3;
                rg0.s(f23, ((this.i7 - bm.M(z5 ? 23.5f : 21.5f)) - f23.getIntrinsicWidth()) + M4, (M3 - f23.getIntrinsicHeight()) + f2);
                f23.setAlpha((int) (this.n4 * 255.0f * f10));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, f23.getBounds().centerX(), f23.getBounds().centerY());
                }
                f23.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                f23.setAlpha(255);
            } else {
                Drawable f24 = f2(z7 ? "drawableMsgOutHalfCheckSelected" : "drawableMsgOutHalfCheck");
                rg0.s(f24, (this.i7 - bm.M(18.0f)) - f24.getIntrinsicWidth(), ((f3 - bm.M((this.F || this.E) ? 9.0f : 8.0f)) - f24.getIntrinsicHeight()) + f2);
                f24.setAlpha((int) (f10 * 255.0f));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, f24.getBounds().centerX(), f24.getBounds().centerY());
                }
                f24.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                f24.setAlpha(255);
            }
        }
        if (z4) {
            boolean X3 = X3();
            int i4 = this.i7;
            if (X3) {
                M = i4 - bm.M(34.5f);
                M2 = bm.M(26.5f);
            } else {
                M = i4 - bm.M(32.0f);
                if (!this.F && !this.E) {
                    f11 = 21.0f;
                }
                M2 = bm.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.f4;
            rectF.set((int) (M + M4), f12, bm.M(14.0f) + i, bm.M(14.0f) + f12);
            int alpha = p0c.Z1.getAlpha();
            p0c.Z1.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, bm.M(f5), bm.M(f5), p0c.Z1);
            p0c.Z1.setAlpha(alpha);
            rg0.s(p0c.d4, bm.M(6.0f) + i, f12 + bm.M(2.0f));
            p0c.d4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, p0c.d4.getBounds().centerX(), p0c.d4.getBounds().centerY());
            }
            p0c.d4.draw(canvas);
            p0c.d4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final void y2() {
        rd2 rd2Var = this.kb;
        if (rd2Var != null && rd2Var.i()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void y3(boolean z, boolean z2) {
        this.G6 = z;
        this.z6 = z2;
        m4();
        if (this.F4) {
            this.H4.o = J2();
        } else {
            this.G4.p = J2();
        }
        invalidate();
    }

    public final void z(int i, int i2, int i3) {
        int o1;
        boolean z;
        int i4;
        boolean z2;
        aw9 aw9Var;
        boolean z3;
        if (this.T5.A4()) {
            this.g7 = bm.M(31.0f) + i3;
        } else if (v4()) {
            this.g7 = bm.M(31.0f) + i3;
        } else {
            wf9 wf9Var = this.O;
            if (!wf9Var.p) {
                o1 = wf9Var.r;
            } else {
                o1 = this.T5.o1();
            }
            boolean z4 = false;
            if (!wf9Var.p) {
                if (i - o1 >= i2 && !this.T5.x2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.U1) {
                    this.v0 = bm.M(14.0f) + this.v0;
                }
            } else if ((this.v1 || ((!this.R1 || this.T5.A4()) && !o2() && !this.S1 && !this.T1 && !this.U1)) && i - o1 >= i2 && !this.T5.x2) {
                z = false;
            } else {
                z = true;
            }
            if (this.T5.Q4()) {
                z = true;
            }
            if (wf9Var.p && (aw9Var = this.T5.z2) != null) {
                ArrayList arrayList = aw9Var.h;
                ArrayList arrayList2 = aw9Var.g;
                if (!arrayList2.isEmpty() && !aw9Var.d && !aw9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((tu9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((wu9) o40.h(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            fc7 fc7Var = this.T5;
            if ((fc7Var.G2 && wf9Var.p) || ((fc7Var.K2 && wf9Var.p) || fc7Var.F3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (wf9Var.p && b3() && !TextUtils.isEmpty(this.T5.z) && !this.w1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!G2() && (!m2() || !this.E || D2())) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.v0 = bm.M(i4) + this.v0;
                    this.h7 = true;
                }
                int M = bm.M(31.0f) + Math.max(i3, o1);
                this.g7 = M;
                boolean Y3 = this.T5.Y3();
                int i6 = this.S9;
                if (Y3) {
                    i6 += bm.M(17.0f);
                }
                this.g7 = j47.e(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - o1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.g7 = bm.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.g7 = bm.M(31.0f) + Math.max(i3, o1 + i2);
                }
            }
            if (B2()) {
                this.g7 = bm.M(31.0f) + i;
            }
        }
    }

    public final void z0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.z0(long, long):void");
    }

    public void z1(float r18, android.graphics.Canvas r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.z1(float, android.graphics.Canvas, boolean):void");
    }

    public final void z2() {
        if (this.K != null && getParent() != null) {
            ((ViewGroup) getParent()).invalidate();
        }
        invalidate();
    }

    public final void z3(boolean z, boolean z2, boolean z3) {
        fc7 fc7Var;
        if (z || !z3 || (fc7Var = this.T5) == null || !fc7Var.a0) {
            CheckBoxBase checkBoxBase = this.m1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.l1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            wa7 wa7Var = this.lb;
            float f = 0.0f;
            if (wa7Var.e == z2) {
                if (wa7Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    wa7Var.d = f;
                    wa7Var.f = false;
                    return;
                }
                return;
            }
            wa7Var.e = z2;
            wa7Var.f = z3;
            if (z3) {
                wa7Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                wa7Var.d = f;
            }
            wa7Var.a();
            yd2 yd2Var = wa7Var.m;
            if (yd2Var != null) {
                yd2Var.invalidate();
                if (yd2Var.getParent() != null) {
                    ((ViewGroup) yd2Var.getParent()).invalidate();
                }
            }
        }
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void o0(float f, int i) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        if (this.T5 != null) {
            Runnable runnable = this.ed;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.fd;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate(i, i2, i3, i4);
            if (!this.e6 || getParent() == null) {
                return;
            }
            ((View) getParent()).invalidate(((int) getX()) + i, ((int) getY()) + i2, ((int) getX()) + i3, ((int) getY()) + i4);
        }
    }

    public void setBackgroundTopY(int i) {
        int i2;
        int i3;
        eb7 eb7Var = this.Q6;
        int i4 = this.L0;
        int i5 = this.M0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = bm.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.N0;
                eb7Var.p((int) (i + f), i3, i2, (int) f, this.vb, this.wb, this.E, (this.F && this.Ab.A0 == 1.0f) ? false : true);
                eb7Var.u = q2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.N0;
        eb7Var.p((int) (i + f2), i3, i2, (int) f2, this.vb, this.wb, this.E, (this.F && this.Ab.A0 == 1.0f) ? false : true);
        eb7Var.u = q2();
    }

    public yd2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
