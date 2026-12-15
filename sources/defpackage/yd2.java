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
public class yd2 extends rg0 implements r7a, au5, jt3, qwb, qv7, qb4, br5, u06 {
    public static final float[] ge = new float[8];
    public static TextPaint he;
    public static TextPaint ie;
    public int A0;
    public long A1;
    public int A2;
    public StaticLayout A3;
    public final ArrayList A4;
    public int A5;
    public boolean A6;
    public int A7;
    public zv9 A8;
    public boolean A9;
    public String Aa;
    public final fe2 Ab;
    public boolean Ac;
    public long Ad;
    public boolean B0;
    public boolean B1;
    public int B2;
    public io B3;
    public qh6 B4;
    public boolean B5;
    public boolean B6;
    public int B7;
    public xub B8;
    public boolean B9;
    public TLRPC.User Ba;
    public boolean Bb;
    public td2 Bc;
    public long Bd;
    public boolean C0;
    public boolean C1;
    public int C2;
    public io C3;
    public ArrayList C4;
    public String C5;
    public int C6;
    public boolean C7;
    public xub C8;
    public boolean C9;
    public TLRPC.Chat Ca;
    public boolean Cb;
    public td2 Cc;
    public long Cd;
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
    public boolean Dc;
    public final RectF Dd;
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
    public final RectF Ed;
    public boolean F;
    public int F0;
    public boolean F1;
    public boolean F2;
    public int F3;
    public boolean F4;
    public int F5;
    public boolean F6;
    public final ImageReceiver F7;
    public qn8 F8;
    public StaticLayout F9;
    public Object Fa;
    public d64 Fb;
    public int Fc;
    public boolean Fd;
    public boolean G;
    public int G0;
    public byte G1;
    public boolean G2;
    public xub G3;
    public final nd2 G4;
    public int G5;
    public boolean G6;
    public final ad0 G7;
    public boolean G8;
    public int G9;
    public long Ga;
    public boolean Gb;
    public td2 Gc;
    public final RectF Gd;
    public boolean H;
    public int H0;
    public float H1;
    public e61 H2;
    public xub H3;
    public final y7a H4;
    public boolean H5;
    public boolean H6;
    public boolean H7;
    public boolean H8;
    private Path H9;
    public String Ha;
    public final md2 Hb;
    public Drawable Hc;
    public boolean Hd;
    public boolean I;
    public int I0;
    public int I1;
    public int I2;
    public xub I3;
    public final w7 I4;
    public boolean I5;
    public boolean I6;
    public boolean I7;
    public boolean I8;
    public final StaticLayout[] I9;
    public om Ia;
    public int Ib;
    public final AtomicReference Ic;
    public xub Id;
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
    public long Jc;
    public gb9 Jd;
    public ya7 K;
    public boolean K0;
    public long K1;
    public final wd2[] K2;
    public boolean K3;
    public int K4;
    public boolean K5;
    public boolean K6;
    public final ImageReceiver K7;
    public int K8;
    public boolean K9;
    public TLRPC.User Ka;
    public float Kb;
    public int Kc;
    public int Kd;
    public va7 L;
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
    public int Lc;
    public Paint Ld;
    public boolean M;
    public int M0;
    public byte M1;
    public final RectF M2;
    public boolean M3;
    public gd2 M4;
    public kd2 M5;
    public int M6;
    public Drawable[] M7;
    public int M8;
    public int M9;
    public TLRPC.Chat Ma;
    public ValueAnimator Mb;
    public int Mc;
    public final e61 Md;
    public final aia N;
    public float N0;
    public TLRPC.Document N1;
    public final int[] N2;
    public int N3;
    public hd2 N4;
    public int N5;
    public ud1 N6;
    public int[] N7;
    public final Rect N8;
    public int N9;
    public String Na;
    public byte Nb;
    public int Nc;
    public float Nd;
    public final be9 O;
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
    public final md2 Ob;
    public float Oc;
    public Paint Od;
    public final x35 P;
    public boolean P0;
    public lp3 P1;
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
    public float Pc;
    public Paint Pd;
    public final z35 Q;
    public final RadialProgress2 Q0;
    public int Q1;
    public boolean Q2;
    public int Q3;
    public int Q4;
    public int Q5;
    public ca7 Q6;
    public int Q7;
    public final float[] Q8;
    public float Q9;
    public boolean Qa;
    public boolean Qb;
    public x50 Qc;
    public float Qd;
    public boolean R;
    public final RadialProgress2 R0;
    public boolean R1;
    public boolean R2;
    public int R3;
    public int R4;
    public fza R5;
    public ca7 R6;
    public boolean R7;
    public gn R8;
    public StaticLayout R9;
    public boolean Ra;
    public boolean Rb;
    public s9d Rc;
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
    public yc6 S8;
    public int S9;
    public xm Sa;
    public float Sb;
    public boolean Sc;
    public bb7 Sd;
    public xub T;
    public final int[] T0;
    public boolean T1;
    public boolean T2;
    public boolean T3;
    public final ArrayList T4;
    public db7 T5;
    public int T6;
    public boolean T7;
    public qh6 T8;
    public int T9;
    public xm Ta;
    public float Tb;
    public boolean Tc;
    public float Td;
    public yc6 U;
    public final hm U0;
    public boolean U1;
    public boolean U2;
    public boolean U3;
    public float U4;
    public db7 U5;
    public int U6;
    public CheckBoxBase U7;
    public ArrayList U8;
    public int U9;
    public xm Ua;
    public float Ub;
    public jp7 Uc;
    public float Ud;
    public CornerPathEffect V;
    public final ImageReceiver V0;
    public boolean V1;
    public int V2;
    public int V3;
    public int V4;
    public ya7 V5;
    public int V6;
    public StaticLayout V7;
    public boolean V8;
    public int V9;
    public xm Va;
    public float Vb;
    public boolean Vc;
    public final xy1 Vd;
    public int W;
    public ColorMatrixColorFilter W0;
    public int W1;
    public od2 W2;
    public int W3;
    public int W4;
    public boolean W5;
    public int W6;
    public StaticLayout W7;
    public byte W8;
    public CharSequence W9;
    public xm Wa;
    public long Wb;
    public final id2 Wc;
    public RectF Wd;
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
    public e61 Xa;
    public float Xb;
    public Runnable Xc;
    private final Path Xd;
    public be2 Y0;
    public int Y1;
    public zv9 Y2;
    public int Y3;
    public boolean Y4;
    public boolean Y5;
    public hic Y6;
    public final ImageReceiver Y7;
    public byte Y8;
    public boolean Y9;
    public e61 Ya;
    public float Yb;
    public Runnable Yc;
    public ColorFilter[] Yd;
    public cd1 Z0;
    public int Z1;
    public boolean Z2;
    public byte Z3;
    public boolean Z4;
    public boolean Z5;
    public hic Z6;
    public int Z7;
    public boolean Z8;
    public Paint Z9;
    public e61 Za;
    public boolean Zb;
    public int Zc;
    public int[] Zd;
    public long a0;
    public Paint a1;
    public int a2;
    public boolean a3;
    public int a4;
    public boolean a5;
    public sj5 a6;
    public int a7;
    public int a8;
    public boolean a9;
    Path aa;
    public float ab;
    public float ac;
    public int ad;
    public Paint ae;
    public xub b0;
    public gb9 b1;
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
    public boolean bd;
    public float be;
    public yc6 c0;
    public Paint c1;
    public int c2;
    public zv9 c3;
    public boolean c4;
    public boolean c5;
    public final int c6;
    public boolean c7;
    public int c8;
    public byte c9;
    public final float[] ca;
    public zv9 cb;
    public float cc;
    public float cd;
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
    public fza da;
    private Path db;
    public int dc;
    public Paint dd;
    public int de;
    public boolean e;
    public int e0;
    public Paint e1;
    public float e2;
    public zv9 e3;
    public final RectF e4;
    public boolean e5;
    public boolean e6;
    public float e7;
    public int e8;
    private Path e9;
    public float ea;
    public final RectF eb;
    public boolean ec;
    public Drawable ed;
    public int ee;
    public boolean f;
    public o8c f0;
    public sdb f1;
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
    public final ba7 fc;
    public boolean fd;
    public TL_stars.StarGift fe;
    public int g0;
    public boolean g1;
    public StaticLayout g2;
    public final kx9 g3;
    public TLObject g4;
    public int g5;
    public byte[] g6;
    public int g7;
    public int g8;
    public float[] g9;
    public float ga;
    public int gb;
    public epc gc;
    public opb gd;
    public int h;
    public lpb h0;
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
    public pd2 hc;
    public int hd;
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
    public eza ia;
    public float ib;
    public cyb ic;
    public td2 id;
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
    public StaticLayout jd;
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
    public sd2 kb;
    public final y37 kc;
    public String kd;
    public e61 l0;
    public CheckBoxBase l1;
    public float l2;
    public de2 l3;
    public String l4;
    public int l5;
    public boolean l6;
    public aw5 l7;
    public boolean l8;
    public float l9;
    public float[] la;
    public final u97 lb;
    public final ArrayList lc;
    public yc6 ld;
    public om m0;
    public CheckBoxBase m1;
    public boolean m2;
    public int m3;
    public boolean m4;
    public TLRPC.Poll m5;
    public boolean m6;
    public qh6 m7;
    public gn m8;
    public StaticLayout m9;
    public final float ma;
    public int mb;
    public final Stack mc;
    private final Path md;
    public ga4 n;
    public boolean n0;
    public boolean n1;
    public e61 n2;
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
    public final RectF nd;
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
    public Paint od;
    public int p0;
    public float p1;
    public StaticLayout p2;
    public bb7 p3;
    public long p4;
    public f3c p5;
    public boolean p6;
    public ImageReceiver[] p7;
    public TLRPC.PhotoSize p8;
    public boolean p9;
    public StaticLayout pa;
    public int pb;
    public final id2 pc;
    private final Path pd;
    public int q0;
    public long q1;
    public StaticLayout q2;
    public bb7 q3;
    public long q4;
    public gn q5;
    public boolean q6;
    public ad0[] q7;
    public int q8;
    public boolean q9;
    public int qa;
    public int qb;
    public final id2 qc;
    public float qd;
    public boolean r;
    public int r0;
    public int r1;
    public StaticLayout r2;
    public ra9 r3;
    public boolean r4;
    public int r5;
    public boolean r6;
    public boolean[] r7;
    public Drawable r8;
    public StaticLayout r9;
    public String ra;
    public float rb;
    public long rc;
    public float rd;
    public yk1 s;
    public ae2 s0;
    public pd0 s1;
    public float s2;
    public CharSequence s3;
    public boolean s4;
    public int s5;
    public boolean s6;
    public StaticLayout s7;
    public ck9 s8;
    public final RectF s9;
    public fza sa;
    public boolean sb;
    public float sc;
    public float sd;
    public ce2 t0;
    public ip2 t1;
    public float t2;
    public bb7 t3;
    public bn t4;
    public boolean t5;
    public boolean t6;
    public qn t7;
    public ck9 t8;
    public e61 t9;
    private Path ta;
    public float tb;
    public float tc;
    public float td;
    public int u0;
    public qs4 u1;
    public boolean u2;
    public int u3;
    public jd6 u4;
    public boolean u5;
    public boolean u6;
    public boolean u7;
    public ck9 u8;
    public RectF u9;
    public final float[] ua;
    public int ub;
    public ca7[] uc;
    public int ud;
    public int v0;
    public boolean v1;
    public RectF v2;
    public float v3;
    public ab7 v4;
    public float v5;
    public boolean v6;
    public int v7;
    public ck9 v8;
    public un0 v9;
    public StaticLayout va;
    public int vb;
    public boolean vc;
    public int vd;
    public final an2 w;
    public int w0;
    public boolean w1;
    public zd2 w2;
    public float w3;
    public int w4;
    public int w5;
    public long w6;
    public int w7;
    public ck9 w8;
    public int w9;
    public int wa;
    public int wb;
    public boolean wc;
    public int wd;
    public boolean x;
    public int x0;
    public boolean x1;
    public ee2 x2;
    public int x3;
    public final fd6 x4;
    public float x5;
    public boolean x6;
    public boolean x7;
    public boolean x8;
    public float x9;
    public String xa;
    public boolean xb;
    public int xc;
    public bb7 xd;
    public final on0 y;
    public int y0;
    public boolean y1;
    public byte y2;
    public int y3;
    public int y4;
    public float y5;
    public boolean y6;
    public int y7;
    public x9b y8;
    public float y9;
    public StaticLayout ya;
    public final boolean yb;
    public float yc;
    public boolean yd;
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
    public boolean zd;

    public yd2(Context context, int i, boolean z, y37 y37Var, cyb cybVar) {
        super(context);
        boolean z2;
        this.f = true;
        this.w = new an2((byte) 1);
        f73 f73Var = f73.h;
        this.y = new on0(0, this, f73Var, 380L, false);
        aia aiaVar = new aia(null);
        this.N = aiaVar;
        this.O = new be9(this, aiaVar);
        this.P = new x35(this);
        this.Q = new z35(this);
        this.D0 = new Rect();
        this.H0 = -1;
        this.I0 = -1;
        this.T0 = new int[4];
        this.J2 = new Drawable[2];
        this.K2 = new wd2[2];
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
        this.x4 = new fd6(this);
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
        this.M6 = 255;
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
        this.Eb = new gn(200L, this, f73.g);
        this.Hb = new md2(this, (byte) 0);
        this.Ob = new md2(this, (byte) 1);
        this.Pb = new SparseArray();
        this.dc = -1;
        this.fc = new ba7();
        this.lc = new ArrayList();
        this.mc = new Stack();
        this.nc = new Path();
        this.pc = new id2(this, (byte) 11);
        this.qc = new id2(this, (byte) 2);
        this.xc = -1;
        this.Ac = false;
        this.Ic = new AtomicReference();
        this.Jc = -1L;
        this.Vc = false;
        this.Wc = new id2(this, (byte) 0);
        this.fd = true;
        this.md = new Path();
        this.nd = new RectF();
        this.pd = new Path();
        this.wd = -1;
        this.Dd = new RectF();
        this.Ed = new RectF();
        this.Gd = new RectF();
        this.Md = new e61(this);
        this.Qd = 1.0f;
        this.Vd = new xy1(Float.class, "animationOffsetX", (byte) 1);
        this.Xd = new Path();
        this.d6 = i;
        this.ic = cybVar;
        aiaVar.b = cybVar;
        this.jc = z;
        this.kc = y37Var;
        if (y37Var == null) {
            this.kc = new y37(context, (byte) 20);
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
        imageReceiver.A1 = true;
        imageReceiver.q0(bm.M(21.0f));
        this.G7 = new ad0((cyb) null);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.Y7 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.q0(bm.M(4.0f));
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.K7 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.q0(bm.M(26.1f));
        this.c6 = lt3.q(i).k();
        this.X0 = new ad0((cyb) null);
        hm hmVar = new hm(this, this, (byte) 3);
        this.U0 = hmVar;
        hmVar.A1 = true;
        hmVar.m0 = true;
        hmVar.h1 = this;
        ImageReceiver imageReceiver4 = new ImageReceiver(this);
        this.V0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.m0 = true;
        this.Q0 = new RadialProgress2(this, cybVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, cybVar);
        this.R0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(bm.M(15.0f));
        nd2 nd2Var = new nd2(this, this);
        this.G4 = nd2Var;
        nd2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        gn gnVar = new gn(125L, 600L, f73Var);
        obj.v = gnVar;
        obj.w = 1.0f;
        gn gnVar2 = new gn(150L, f73.f);
        obj.B = gnVar2;
        obj.J = false;
        if (y7a.N == null) {
            y7a.N = new Paint(1);
            y7a.O = new Paint(1);
            Paint paint = y7a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            y7a.O.setStyle(style);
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
        drawable2.n = cybVar;
        drawable2.j = this;
        this.g3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static boolean F2(td2 td2Var, float f, float f2) {
        RectF rectF = td2Var.d;
        if (f >= rectF.left - bm.M(6.0f) && f <= rectF.right + bm.M(6.0f) && f2 >= rectF.top - bm.M(4.0f) && f2 <= rectF.bottom + bm.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static void G3(od2 od2Var, bb7 bb7Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (bb7Var != null) {
            ArrayList arrayList = bb7Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    od2Var.f(((ab7) arrayList.get(0)).e, z);
                    return;
                }
                od2Var.b = gyb.i2;
                CharSequence charSequence = bb7Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = bm.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = od2Var.b;
                if (textPaint == null) {
                    textPaint = od2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                od2Var.f(staticLayout, z);
                return;
            }
        }
        od2Var.f(null, z);
    }

    public static StaticLayout J1(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3, int i4) {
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
        return nab.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, bm.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static int L1(va7 va7Var) {
        int i = 0;
        if (va7Var != null) {
            if ((va7Var.l & 2) == 0) {
                i = bm.M(4.0f);
            }
            if ((va7Var.l & 1) == 0) {
                return bm.M(4.0f) + i;
            }
        }
        return i;
    }

    public static int M1(StaticLayout staticLayout) {
        if (staticLayout.getLineCount() <= 0) {
            return 0;
        }
        return (int) Math.ceil(staticLayout.getLineWidth(0));
    }

    public static boolean Q2(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static android.graphics.PointF R1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.R1(int, int, int, int):android.graphics.PointF");
    }

    public static String S3(db7 db7Var, db7 db7Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!db7Var.w1 && !db7Var.s4() && !db7.c4(db7Var.k) && !db7.f5(db7Var.k)) {
            if (!db7Var.r1 || db7Var.k.date != 2147483646) {
                if (db7Var.V != 0) {
                    return ki6.T(db7Var.V) + ", " + ki6.D0().o0().format(db7Var.V * 1000);
                } else if (db7Var.j2) {
                    return ki6.T(db7Var2.k.date) + ", " + ki6.D0().o0().format(db7Var2.k.date * 1000);
                } else if (z) {
                    if (oj7.s1(db7Var.K1).n4.h0.f) {
                        if (i == 0 && db7Var.a3()) {
                            i = ConnectionsManager.getInstance(db7Var.K1).getCurrentTime();
                        }
                        return ki6.L(i);
                    }
                    return ki6.M0(2131751169, null) + " " + ki6.D0().o0().format(db7Var2.k.date * 1000);
                } else if (db7Var.n2 && (messageFwdHeader = (message = db7Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(db7.o1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = db7Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return ki6.O(i2);
                } else {
                    return ki6.D0().o0().format(db7Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static SpannableStringBuilder T3(CharSequence charSequence) {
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

    public static void X0(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((bm.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static boolean X2() {
        return bf6.e(2);
    }

    public static int[] Y1(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        zwb zwbVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof mic) && (zwbVar = ((mic) characterStyle).a) != null && (messageEntity = zwbVar.d) != null) {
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

    public static StaticLayout Y2(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder T3 = T3(charSequence);
        if (T3 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(T3, textPaint, i, truncateAt);
            int M = bm.M(2.0f) + Math.max(1, (int) Math.ceil(Math.max(textPaint.measureText(ellipsize, 0, ellipsize.length()), Layout.getDesiredWidth(ellipsize, textPaint))));
            return nab.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    private long getAuthorBotVerificationId() {
        db7 db7Var;
        TLRPC.User user = this.Ba;
        if (user != null) {
            return si3.c(user);
        }
        if (this.Ca != null && (db7Var = this.T5) != null && db7.B0(db7Var.k) != 1271266957 && this.Ca.signature_profiles) {
            long n = si3.n(this.T5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.d6;
            if (i >= 0) {
                TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    return si3.c(X1);
                }
            } else {
                TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    return si3.c(M0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.Ba;
        if (user != null) {
            return wlc.r(user);
        }
        TLRPC.Chat chat = this.Ca;
        db7 db7Var = this.T5;
        if (chat != null) {
            if (db7Var != null && db7.B0(db7Var.k) != 1271266957 && this.Ca.signature_profiles) {
                long n = si3.n(this.T5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.d6;
                if (i >= 0) {
                    TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(n));
                    if (X1 != null) {
                        return wlc.r(X1);
                    }
                } else {
                    TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-n));
                    if (M0 != null) {
                        return M0.title;
                    }
                }
            }
            return this.Ca.title;
        } else if (db7Var != null && db7Var.s4()) {
            return this.T5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        db7 db7Var;
        TLRPC.User user = this.Ba;
        if (user != null) {
            Long i = wlc.i(user);
            TLRPC.User user2 = this.Ba;
            if (i != null) {
                TLRPC.EmojiStatus emojiStatus = user2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ha = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return i;
            } else if (user2.premium) {
                return a.b.getDrawable(2131232317).mutate();
            } else {
                return null;
            }
        } else if (this.Ca != null && (db7Var = this.T5) != null && db7.B0(db7Var.k) != 1271266957 && this.Ca.signature_profiles) {
            long n = si3.n(this.T5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.d6;
            if (i2 >= 0) {
                TLRPC.User X1 = oj7.s1(i3).X1(Long.valueOf(n));
                if (X1 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = X1.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Ha = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return wlc.i(X1);
            }
            TLRPC.Chat M0 = oj7.s1(i3).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ha = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(si3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (v2()) {
            return bm.M(24.0f);
        }
        if (N3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return bm.M(f);
    }

    private int getCompactHeaderColor() {
        return hp2.k(gyb.u0(gyb.Ma, this.ic), gyb.u0(gyb.oa, this.ic));
    }

    private int getCompactInShift() {
        if (v2()) {
            return (bm.M(16.0f) - bm.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (y2() && (i = this.S9) > 0) {
            return bm.M(6.0f) + i;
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
            compactLeft += bm.M(20.0f);
        }
        if (this.r9 != null) {
            int i = 0;
            float lineWidth = this.r9.getLineWidth(0) + bm.M(8.0f);
            if (this.o9) {
                i = bm.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + bm.M(6.0f);
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.I) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = bm.M(f) + this.Fc + this.Ab.k0;
        StaticLayout staticLayout = this.m9;
        if (staticLayout != null && this.R9 != null && staticLayout.getLineCount() > 0 && this.R9.getLineCount() > 0) {
            M += this.m9.getLineBaseline(0) - this.R9.getLineBaseline(0);
        }
        ya7 ya7Var = this.K;
        if (ya7Var != null) {
            xa7 xa7Var = ya7Var.m;
            if (xa7Var.j) {
                return (xa7Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactSideButtonColumn() {
        db7 db7Var;
        if (this.Qb && this.W8 != 0 && (db7Var = this.T5) != null && db7Var.V4()) {
            return bm.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (v2()) {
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

    private qw1 getDraftMessageMeasureController() {
        sd2 sd2Var = this.kb;
        if (sd2Var != null) {
            return sd2Var.a0();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.W0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            bm.o2(colorMatrix, 0.9f);
            bm.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.W0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private ip2 getForwardVerifiedSpan() {
        ip2 ip2Var = this.t1;
        if (ip2Var == null) {
            lp2 lp2Var = new lp2(getContext().getResources().getDrawable(2131232826).mutate(), getContext().getResources().getDrawable(2131232827).mutate());
            lp2Var.x = true;
            ip2Var = new ip2(0, lp2Var);
            this.t1 = ip2Var;
            ip2Var.d = false;
        }
        lp2 lp2Var2 = (lp2) ip2Var.c;
        Drawable drawable = lp2Var2.a;
        int u0 = gyb.u0(gyb.t9, this.ic);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
        lp2Var2.b.setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.u9, this.ic), mode));
        this.t1.c((int) (gyb.R2.getTextSize() * 0.95f));
        return this.t1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.t1) {
            parentWidth = this.L0;
        }
        if (!bm.E && bm.R1()) {
            if (!bm.Q1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - bm.n1(parentWidth, 0, 0);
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
        return bm.M(f);
    }

    private int getNameHeight() {
        if (this.C9 && !w2()) {
            if (this.r9 == null) {
                return bm.M(31.0f);
            }
            return bm.M(37.66f);
        }
        return (int) (gyb.Q2.getTextSize() + bm.M(5.0f));
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        fe2 fe2Var = this.Ab;
        boolean z = fe2Var.Q2;
        boolean z2 = this.C9;
        float f3 = 0.0f;
        if (z) {
            f = bm.W1(!z2, z2, fe2Var.L1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = gyb.Q2.getTextSize() + bm.M(5.0f);
        if (this.r9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = bm.M(f2);
        if (!w2()) {
            f3 = f;
        }
        return bm.U1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        ya7 ya7Var = this.K;
        if (ya7Var != null && !ya7Var.d.isEmpty() && (messageReplies = ((db7) this.K.d.get(0)).k.replies) != null) {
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
        cyb cybVar = this.ic;
        if (cybVar == null) {
            return 0;
        }
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.P3()) {
            i = gyb.Jc;
        } else {
            i = gyb.ma;
        }
        return cybVar.i(i);
    }

    private int[] getSpokenWords() {
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.k != null && db7Var.V4() && !db7Var.L2) {
            return db7Var.k.voiceTranscriptionWords;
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
        db7 db7Var = this.T5;
        if (db7Var != null && this.M1 == 3 && this.p3 != null && !this.w1 && this.K == null && db7Var.V4()) {
            float c = this.p3.c(this.Ab) - bm.M(48.0f);
            if (c > 0.0f && H2()) {
                return Math.max(0.0f, Math.min(c, (-this.Lc) - getVoiceHeaderTop()));
            }
        }
        return 0.0f;
    }

    public static void p0(ImageReceiver imageReceiver) {
        Bitmap n;
        if (imageReceiver != null && (n = imageReceiver.n()) != null) {
            n.recycle();
            imageReceiver.g0(null);
        }
    }

    public static boolean r2(float f, float f2, float f3, float f4) {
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

    public static ud2 w0(int i, String str, int i2, float f) {
        ud2 ud2Var = new ud2();
        ud2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, gyb.G2, i2, TextUtils.TruncateAt.END), gyb.G2, bm.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        ud2Var.d = staticLayout;
        ud2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            ud2Var.c = ((float) (ud2Var.b - Math.ceil(ud2Var.d.getLineWidth(0)))) / 2.0f;
            ud2Var.c -= (int) ud2Var.d.getLineLeft(0);
        }
        return ud2Var;
    }

    public final void A() {
        StaticLayout staticLayout;
        if (this.T5.D == 20 && (staticLayout = this.pa) != null) {
            hm hmVar = this.U0;
            this.na = ds1.y(hmVar.N0, staticLayout.getWidth(), 2.0f, this.S6);
            this.oa = ds1.y(hmVar.O0, this.pa.getHeight(), 2.0f, this.U6 + hmVar.M0);
        }
    }

    public final void A0(int i) {
        int i2;
        int u0;
        int i3;
        int i4;
        int i5;
        if (this.T5.I4()) {
            if (this.T5.Q3()) {
                i5 = gyb.Ib;
            } else {
                i5 = gyb.vd;
            }
            u0 = gyb.u0(i5, this.ic);
        } else {
            if (i == 0) {
                if (this.H5) {
                    if (this.T5.Q3()) {
                        i3 = gyb.Cb;
                    } else {
                        i3 = gyb.id;
                    }
                    u0 = gyb.u0(i3, this.ic);
                } else {
                    ck9 ck9Var = this.t8;
                    if (ck9Var != null) {
                        u0 = ck9Var.h();
                    } else {
                        ck9 ck9Var2 = this.v8;
                        if (ck9Var2 != null) {
                            u0 = ck9Var2.h();
                        }
                    }
                }
            }
            if (this.T5.Q3()) {
                i2 = gyb.Ib;
            } else {
                i2 = gyb.vd;
            }
            u0 = gyb.u0(i2, this.ic);
        }
        Drawable[] drawableArr = this.J2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            qd2 qd2Var = new qd2(this, i);
            wd2[] wd2VarArr = this.K2;
            wd2VarArr[i] = qd2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.T5.Q3()) {
                i4 = gyb.Ib;
            } else {
                i4 = gyb.vd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{gyb.u0(i4, this.ic) & 436207615}), null, wd2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            gyb.F1(drawable, u0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
    }

    public final void A1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.A1(android.graphics.Canvas, int):void");
    }

    public boolean A2() {
        if (((isPressed() && this.G6) || ((!this.G6 && this.z6) || this.A6)) && !R3() && !o2()) {
            db7 db7Var = this.T5;
            if (db7Var == null || !db7Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void A3(defpackage.db7 r117, defpackage.ya7 r118, boolean r119, boolean r120, boolean r121, boolean r122) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.A3(db7, ya7, boolean, boolean, boolean, boolean):void");
    }

    public final int B() {
        if (this.w1) {
            return 4;
        }
        return 8;
    }

    public final void B0(int i, int i2, boolean z) {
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
        this.Mb.setInterpolator(f73.f);
        this.Jb = i;
        this.Ib = i2;
        this.Mb.addUpdateListener(new k30((byte) 2, this, z));
        this.Mb.addListener(new a8((byte) 18, this, z));
        this.Lb = true;
        this.Mb.start();
    }

    public final void B1(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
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
        float p;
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
        int alpha = gyb.N2.getAlpha();
        float d2 = d2(f2);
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
            ya7 ya7Var = this.K;
            if (ya7Var != null) {
                xa7 xa7Var = ya7Var.m;
                if (xa7Var.j) {
                    f14 += xa7Var.g;
                }
            }
            if (fe2Var.x0) {
                f14 += this.Ud;
            }
            boolean N3 = N3();
            db7 db7Var = this.T5;
            if (N3) {
                if (db7Var.T5()) {
                    b2 = b2("drawableMsgStickerReplies");
                } else {
                    b2 = gyb.V3;
                }
            } else if (!db7Var.Q3()) {
                if (z) {
                    b2 = gyb.L3;
                } else {
                    b2 = gyb.K3;
                }
            } else {
                b2 = b2("drawableMsgOutReplies");
            }
            float p2 = rg0.p(b2, f14, d2, gyb.N2.getTextSize());
            if (z3) {
                f7 = fe2Var.L1 * f12;
            } else if (z4) {
                f7 = (1.0f - fe2Var.L1) * f12;
            } else {
                f7 = f12;
            }
            b2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, jo4.f(bm.M(3.0f) + p2, this.za, 2.0f, f14), b2.getBounds().centerY());
            }
            b2.draw(canvas);
            b2.setAlpha(255);
            if (fe2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = p2;
                    gyb.N2.setAlpha((int) ((1.0d - fe2Var.L1) * alpha));
                    canvas.translate(f14 + f8 + bm.M(3.0f), d2);
                    fe2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = p2;
                }
                gyb.N2.setAlpha((int) (alpha * f7));
            } else {
                f8 = p2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + bm.M(3.0f), d2);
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
                gyb.N2.setAlpha(alpha);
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
            ya7 ya7Var2 = this.K;
            if (ya7Var2 != null) {
                xa7 xa7Var2 = ya7Var2.m;
                if (xa7Var2.j) {
                    f17 += xa7Var2.g;
                }
            }
            if (fe2Var.x0) {
                f17 += this.Ud;
            }
            boolean N32 = N3();
            db7 db7Var2 = this.T5;
            if (N32) {
                if (db7Var2.T5()) {
                    b23 = b2("drawableMsgStickerViews");
                } else {
                    b23 = gyb.U3;
                }
            } else if (!db7Var2.Q3()) {
                if (z) {
                    b23 = gyb.H3;
                } else {
                    b23 = gyb.G3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                b23 = b2(str2);
            }
            float p3 = rg0.p(b23, f17, bm.M(1.5f) + d2, gyb.N2.getTextSize() - bm.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((bm.M(3.0f) + b23.getIntrinsicWidth()) + this.wa) / 2.0f) + f17, b23.getBounds().centerY());
            }
            b23.setAlpha((int) (f12 * 255.0f));
            b23.draw(canvas);
            b23.setAlpha(255);
            if (fe2Var.e2 != null) {
                canvas.save();
                gyb.N2.setAlpha((int) ((d - fe2Var.L1) * alpha));
                canvas.translate(f17 + p3 + bm.M(3.0f), d2);
                fe2Var.e2.draw(canvas);
                canvas.restore();
                gyb.N2.setAlpha((int) (alpha * fe2Var.L1));
            }
            canvas.save();
            canvas.translate(f17 + p3 + bm.M(3.0f), d2);
            this.va.draw(canvas);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.wa + p3 + bm.M(f6) + f13;
            if (fe2Var.e2 != null) {
                gyb.N2.setAlpha(alpha);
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
                float f22 = fe2Var.L1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        ya7 ya7Var3 = this.K;
        if (ya7Var3 != null) {
            xa7 xa7Var3 = ya7Var3.m;
            if (xa7Var3.j) {
                f20 += xa7Var3.g;
            }
        }
        if (fe2Var.x0) {
            f20 += this.Ud;
        }
        boolean N33 = N3();
        db7 db7Var3 = this.T5;
        if (N33) {
            if (db7Var3.T5()) {
                b22 = b2("drawableMsgStickerPinned");
            } else {
                b22 = gyb.T3;
            }
        } else if (!db7Var3.Q3()) {
            if (z) {
                b22 = gyb.P3;
            } else {
                b22 = gyb.O3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            b22 = b2(str);
        }
        if (fe2Var.C) {
            boolean z14 = this.t6;
            float f23 = fe2Var.L1;
            float f24 = f12 * 255.0f;
            if (z14) {
                b22.setAlpha((int) (f24 * f23));
                p = rg0.p(b22, f20, d2, gyb.N2.getTextSize() + bm.M(1.0f));
            } else {
                b22.setAlpha((int) ((1.0f - f23) * f24));
                p = rg0.p(b22, f20, d2, gyb.N2.getTextSize() + bm.M(1.0f));
            }
        } else {
            b22.setAlpha((int) (f12 * 255.0f));
            p = rg0.p(b22, f20, d2, gyb.N2.getTextSize() + bm.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (p / 2.0f) + f20, b22.getBounds().centerY());
        }
        b22.draw(canvas);
        b22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        fe2Var.D = f20;
    }

    public final boolean B2() {
        if (!this.k1 && !this.B6 && !this.A6) {
            return false;
        }
        return true;
    }

    public void B3(db7 db7Var, ya7 ya7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.O0) {
            A3(db7Var, ya7Var, z, z2, z3, z4);
            return;
        }
        this.U5 = db7Var;
        this.V5 = ya7Var;
        this.X5 = z;
        this.W5 = z2;
        this.Y5 = z3;
        this.Z5 = z4;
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
        W3(true, z2, false);
    }

    public final void C0() {
        db7 db7Var;
        sd2 sd2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.T5.u2() && !this.T5.q5()) {
            db7 db7Var2 = this.T5;
            if (!db7Var2.O0) {
                if (this.kb != null && db7Var2.q4()) {
                    this.kb.n1(this);
                    return;
                } else {
                    Q3(this.h1, this.i1);
                    return;
                }
            }
        }
        db7 db7Var3 = this.T5;
        int i = db7Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = db7Var3.k;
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
                            this.kb.i2(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !db7Var3.O2()) {
            db7 db7Var4 = this.T5;
            int i3 = db7Var4.D;
            if (i3 == 12) {
                long j = db7.o1(db7Var4.k).user_id;
                if (j != 0) {
                    user = oj7.s1(this.d6).X1(Long.valueOf(j));
                } else {
                    user = null;
                }
                this.kb.d0(this, user, this.h1, this.i1);
            } else if (i3 == 5) {
                if (this.R3 != -1) {
                    D0(false);
                } else if (MediaController.y().H(this.T5) && !MediaController.y().G()) {
                    MediaController.y().P(this.T5, true);
                } else {
                    this.kb.y2(this, this.T5);
                }
            } else if (i3 == 8) {
                int i4 = this.R3;
                if (i4 != -1 && (i4 != 1 || !this.C1 || !this.K5)) {
                    if (i4 == 2 || i4 == 0) {
                        D0(false);
                        return;
                    }
                    return;
                }
                this.kb.C0(this, this.h1, this.i1, false);
            } else if (this.M1 != 4 && !db7Var4.F2(true)) {
                db7 db7Var5 = this.T5;
                int i5 = db7Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.M1;
                    if (b == 1) {
                        if (this.R3 == -1) {
                            this.kb.C0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (db7Var5.a1 != null) {
                        sd2 sd2Var2 = this.kb;
                        if (sd2Var2 != null) {
                            sd2Var2.C0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.R3 == -1 && (webPage = db7.o1(db7Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.kb.I1(this.T5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                v11.u(getContext(), webPage.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.U1) {
                        if (this.R3 == -1) {
                            this.kb.C0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (sd2Var = this.kb) != null) {
                        if (i5 == 16) {
                            sd2Var.B(this, 0.0f, 0.0f);
                            return;
                        } else {
                            sd2Var.q2(this, this.V3, this.W3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.kb.C0(this, this.h1, this.i1, false);
            } else if (this.R3 != -1 && (!this.z1 || (!this.K5 && (((db7Var = this.T5) == null || !db7Var.F2(true)) && (!joa.w0 || !this.C1))))) {
                if (this.z1) {
                    D0(true);
                    return;
                }
                int i6 = this.R3;
                if (i6 == 0 || i6 == 3) {
                    D0(false);
                }
            } else {
                this.kb.C0(this, this.h1, this.i1, false);
            }
        } else {
            int i7 = this.R3;
            if (i7 == -1) {
                this.kb.C0(this, this.h1, this.i1, false);
            } else if (i7 == 0) {
                D0(false);
            }
        }
    }

    public final void C1(Canvas canvas, float f, Runnable runnable) {
        ca7 ca7Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.U4()) {
            RadialProgress2 radialProgress2 = this.Q0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            ts6 ts6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((bm.X1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * bm.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((bm.X1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * bm.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = bm.P;
            rectF3.set(rectF2);
            rectF3.inset(-bm.M(1.0f), -bm.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (A2()) {
                ca7Var = this.R6;
            } else {
                ca7Var = this.Q6;
            }
            ts6Var.B = ca7Var;
            radialProgress2.j.B = ca7Var;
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
                canvas2.scale(f4, f4, rectF2.centerX(), bm.U1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.b1 == null) {
                    gb9 gb9Var = new gb9(2131624022, bm.M(32.0f), bm.M(32.0f), true, null);
                    this.b1 = gb9Var;
                    gb9Var.N(this);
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
                    i2 = gyb.u0(i3, this.ic);
                } else {
                    i2 = radialProgress2.n;
                }
                this.c1.setColor(i2);
                this.e1.setColor(i2);
                ts6Var.a(false);
                this.c1.setShader(ts6Var.d.getShader());
                this.e1.setShader(ts6Var.d.getShader());
                rectF3.set(this.b1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.c1);
                this.b1.m(canvas, this.d1, false, 0L, 0);
                canvas.restore();
                canvas.restore();
                this.e1.setAlpha((int) (255.0f * f3));
                this.e1.setStrokeWidth(bm.M(1.66f));
                RectF rectF4 = this.f4;
                rectF4.set(rectF2);
                rectF4.inset(bm.M(3.0f), bm.M(3.0f));
                y7a y7aVar = this.H4;
                canvas.drawArc(rectF4, -90.0f, (1.0f - y7aVar.K) * (-360.0f), false, this.e1);
                f3c f3cVar = this.p5;
                if (f3cVar == null) {
                    f3cVar = new f3c();
                    this.p5 = f3cVar;
                }
                f3cVar.a((1.0f - y7aVar.K) * (-360.0f), f3, canvas, this.e1, rectF4);
                canvas2 = canvas;
            } else {
                gb9 gb9Var2 = this.b1;
                if (gb9Var2 != null) {
                    gb9Var2.y(true);
                    this.b1 = null;
                    if (this.p5 != null) {
                        this.p5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, bm.M((f * 1.5f) + 10.0f) * f, this.a1);
            canvas2.restore();
            if (this.Z0 == null) {
                cd1 cd1Var = new cd1(3);
                this.Z0 = cd1Var;
                z = false;
                cd1Var.g(-1, 0, 0);
                cd1 cd1Var2 = this.Z0;
                cd1Var2.i = 14.0f;
                cd1Var2.e(10.0f);
                this.Z0.a.setStrokeWidth(bm.O(1.5f));
                z2 = true;
                this.Z0.f(1, false, false);
                this.Z0.j = -bm.O(0.33f);
                this.Z0.k = bm.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            cd1 cd1Var3 = this.Z0;
            cd1Var3.i = f * 14.0f;
            cd1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - bm.M(10.0f), sin - bm.M(10.0f), bm.M(10.0f) + cos, bm.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, bm.M(10.0f) * f, paint);
            cd1 cd1Var4 = this.Z0;
            if (bm.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            cd1Var4.d(z2);
            cd1 cd1Var5 = this.Z0;
            cd1Var5.n = cos;
            cd1Var5.o = sin;
            cd1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean C2() {
        if (this.U5 != null) {
            return this.Y5;
        }
        return this.G;
    }

    public final void C3(int i) {
        this.h = i;
    }

    public final boolean D(MotionEvent motionEvent) {
        RectF rectF;
        sd2 sd2Var;
        zv9 zv9Var;
        boolean z = false;
        if (this.r9 != null && (rectF = this.u9) != null && (this.Ba != null || this.Ca != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) O1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.r9.getText());
                un0[] un0VarArr = (un0[]) spannableString.getSpans(0, spannableString.length(), un0.class);
                if (contains && un0VarArr != null && un0VarArr.length > 0) {
                    z = true;
                }
                this.a3 = z;
                if (z && (zv9Var = this.c3) != null) {
                    zv9Var.setHotspot((int) motionEvent.getX(), (int) O1(motionEvent));
                    this.c3.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.a3 && (sd2Var = this.kb) != null) {
                    sd2Var.r(this);
                }
                zv9 zv9Var2 = this.c3;
                if (zv9Var2 != null) {
                    zv9Var2.setState(StateSet.NOTHING);
                }
                this.a3 = false;
            }
            return this.a3;
        }
        this.a3 = false;
        return false;
    }

    public final void D0(boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.D0(boolean):void");
    }

    public final hd2 D1() {
        hd2 hd2Var = this.N4;
        if (hd2Var == null) {
            hd2 hd2Var2 = new hd2(this);
            this.N4 = hd2Var2;
            return hd2Var2;
        }
        return hd2Var;
    }

    public final boolean D2() {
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

    public final void D3(int i, int i2) {
        ca7 ca7Var;
        this.L0 = i;
        this.M0 = i2;
        this.ub = i2;
        if ((this.T5 != null && j2() && this.T5.T5()) || ((ca7Var = this.Q6) != null && ca7Var.a != null)) {
            invalidate();
        }
    }

    public final void E0() {
        int i;
        int i2;
        int i3 = this.a4;
        int i4 = this.d6;
        RadialProgress2 radialProgress2 = this.Q0;
        if (i3 == 0) {
            this.a4 = 1;
            radialProgress2.n(false, 0.0f);
            db7 db7Var = this.T5;
            if (db7Var != null && !db7Var.O2()) {
                this.T5.P = true;
            }
            byte b = this.M1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    z0(this.N1);
                    xf4 H = xf4.H(i4);
                    TLRPC.Document document = this.N1;
                    db7 db7Var2 = this.T5;
                    if (db7.V5(db7Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    H.Z(document, db7Var2, 2, i2);
                    this.T5.l1 = false;
                }
            } else {
                xf4 H2 = xf4.H(i4);
                TLRPC.Document document2 = this.N1;
                db7 db7Var3 = this.T5;
                if (db7.V5(db7Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                H2.Z(document2, db7Var3, 2, i);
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
            xf4.H(i4).g(this.N1);
            radialProgress2.j(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final be2 E1() {
        be2 be2Var = this.Y0;
        if (be2Var == null) {
            be2 be2Var2 = new be2(this);
            this.Y0 = be2Var2;
            return be2Var2;
        }
        return be2Var;
    }

    public final boolean E2(float f) {
        if (this.Q6 != null) {
            int i = this.S6;
            if (f >= i && f <= i + this.T6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void E3() {
        F3(getX(), this.tb, getMeasuredWidth(), this.ub);
    }

    public final boolean F(MotionEvent motionEvent) {
        sd2 sd2Var;
        if (this.r9 == null || (sd2Var = this.kb) == null || !sd2Var.b()) {
            return false;
        }
        boolean contains = this.s9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.t9 == null) {
            this.t9 = new e61(this);
        }
        if (motionEvent.getAction() == 0) {
            this.t9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.t9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.t9.i) {
                this.kb.W1(this);
            }
            this.t9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.t9.c(false);
        }
        return this.t9.i;
    }

    public final void F0() {
        db7 db7Var = this.T5;
        if (db7Var != null) {
            db7Var.L0 = !db7Var.L0;
            sd2 sd2Var = this.kb;
            if (sd2Var != null) {
                sd2Var.D1(this, true);
            }
        }
    }

    public final boolean F1(vd2 vd2Var, yc6 yc6Var, Layout layout, int i) {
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
                    vd2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (vd2Var.b != i) {
            return false;
        }
        yc6Var.rewind();
        int spanStart = spanned.getSpanStart(this.D4);
        int spanEnd = spanned.getSpanEnd(this.D4);
        yc6Var.c = true;
        yc6Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, yc6Var);
        yc6Var.a();
        this.B4.l();
        return true;
    }

    public final void F3(float f, float f2, int i, int i2) {
        this.N.c(i, i2, f, f2 + this.W + this.g0 + this.i0);
    }

    public final boolean G(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.G(android.view.MotionEvent):boolean");
    }

    public final void G0(Canvas canvas, float f) {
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
            } else if (!db7.T4(this.T5.k) || !TextUtils.isEmpty(this.T5.z)) {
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
                bb7 bb7Var = fe2Var.c1;
                if (bb7Var != null) {
                    arrayList = bb7Var.f;
                } else {
                    arrayList = null;
                }
                xm xmVar = fe2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (bb7Var != null) {
                    f2 = bb7Var.e;
                } else {
                    f2 = 0.0f;
                }
                H0(f8, f9, canvas, arrayList, xmVar, false, f12, f2, true);
                bb7 bb7Var2 = this.p3;
                if (bb7Var2 != null) {
                    arrayList2 = bb7Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                xm xmVar2 = this.Sa;
                float f13 = f * fe2Var.L1;
                if (bb7Var2 != null) {
                    f10 = bb7Var2.e;
                }
                H0(f8, f9, canvas, arrayList3, xmVar2, true, f13, f10, true);
                return;
            }
        }
        bb7 bb7Var3 = this.p3;
        if (bb7Var3 != null) {
            arrayList2 = bb7Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        xm xmVar3 = this.Sa;
        if (bb7Var3 != null) {
            f10 = bb7Var3.e;
        }
        H0(f8, f9, canvas, arrayList4, xmVar3, true, f, f10, true);
    }

    public final boolean G1(vd2 vd2Var, yc6 yc6Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (F1(vd2Var, yc6Var, ((ab7) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean G2() {
        if (this.U5 != null) {
            return this.Z5;
        }
        return this.H;
    }

    public final boolean H(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.H(android.view.MotionEvent):boolean");
    }

    public final void H0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.xm r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.H0(float, float, android.graphics.Canvas, java.util.ArrayList, xm, boolean, float, float, boolean):void");
    }

    public final int H1(int[] iArr, float f, float f2) {
        bb7 bb7Var;
        int i = -1;
        if (this.p3 != null) {
            float f3 = this.v3;
            if (f >= f3) {
                float f4 = this.w3;
                if (f2 >= f4 && f <= f3 + bb7Var.c) {
                    fe2 fe2Var = this.Ab;
                    if (f2 <= f4 + bb7Var.c(fe2Var)) {
                        float voiceHeaderShift = getVoiceHeaderShift();
                        float f5 = 0.0f;
                        if (voiceHeaderShift > 0.0f && f2 < (this.w3 + voiceHeaderShift) - bm.M(4.0f)) {
                            return -1;
                        }
                        float f6 = f2 - this.w3;
                        ab7 ab7Var = null;
                        int i2 = 0;
                        while (i2 < this.p3.f.size()) {
                            ab7 ab7Var2 = (ab7) this.p3.f.get(i2);
                            if (ab7Var != null && ab7Var2.r(this.p3.f, fe2Var) > f6) {
                                break;
                            }
                            i2++;
                            ab7Var = ab7Var2;
                        }
                        if (ab7Var != null && ab7Var.e != null) {
                            float f7 = this.v3;
                            if (ab7Var.n()) {
                                f5 = this.p3.e;
                            }
                            float f8 = f - (f7 - f5);
                            int lineForVertical = ab7Var.e.getLineForVertical((int) (f6 - (ab7Var.r(this.p3.f, fe2Var) + ab7Var.f)));
                            float lineLeft = ab7Var.e.getLineLeft(lineForVertical);
                            if (f8 >= lineLeft && f8 <= ab7Var.e.getLineWidth(lineForVertical) + lineLeft) {
                                int offsetForHorizontal = ab7Var.e.getOffsetForHorizontal(lineForVertical, f8) + ab7Var.n;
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

    public final boolean H2() {
        int i;
        db7 db7Var = this.T5;
        if (db7Var != null && this.M1 == 3 && this.p3 != null && !this.w1 && this.K == null && db7Var.V4()) {
            sd2 sd2Var = this.kb;
            if (sd2Var != null) {
                i = sd2Var.I0();
            } else {
                i = 0;
            }
            if (i > 0 && getMeasuredHeight() >= i * 0.75f) {
                return true;
            }
        }
        return false;
    }

    public final void H3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.f != z) {
            this.f = z;
            N();
            if (z) {
                invalidate();
            }
        }
        hm hmVar = this.U0;
        float f4 = f - hmVar.M0;
        float measuredHeight = f2 - (getMeasuredHeight() - hmVar.x());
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
        hmVar.B1 = z2;
    }

    public final boolean I(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.C7) {
            int x = (int) motionEvent.getX();
            int O1 = (int) O1(motionEvent);
            va7 va7Var = this.L;
            if (va7Var != null) {
                int i = va7Var.l;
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
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - yd2Var.getLeft(), (O1(motionEvent) + getTop()) - yd2Var.getTop(), 0);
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
                if (this.D7.contains(x, O1)) {
                    if (this.T5.r4()) {
                        this.L2[1] = 2;
                        this.E7 = true;
                        Drawable drawable2 = drawableArr[1];
                        if (drawable2 != null) {
                            drawable2.setHotspot(x, O1);
                            drawableArr[1].setState(this.N2);
                        }
                        t2();
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.E7) {
                    sd2 sd2Var = this.kb;
                    if (sd2Var != null) {
                        if (this.x6) {
                            sd2Var.s1(this);
                        } else {
                            sd2Var.R0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.E7 = false;
                    t2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.E7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, O1);
            }
        }
        return false;
    }

    public final void I0(Canvas canvas, float f) {
        jp7 jp7Var;
        db7 db7Var = this.T5;
        if (db7Var != null && !db7Var.s4()) {
            float f2 = this.u0;
            fe2 fe2Var = this.Ab;
            if (fe2Var.m2) {
                float f3 = fe2Var.o2;
                float f4 = fe2Var.L1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (fe2Var.L1 != 1.0f && fe2Var.H0 && ((jp7Var = this.Uc) == null || !jp7Var.h)) {
                canvas.save();
                ca7 ca7Var = this.Q6;
                if (ca7Var != null) {
                    Rect bounds = ca7Var.getBounds();
                    if (this.T5.Q3() && !this.F6 && !this.F) {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(10.0f), bounds.bottom - bm.M(4.0f));
                    } else {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(4.0f), bounds.bottom - bm.M(4.0f));
                    }
                }
                H0(this.o0, f5, canvas, fe2Var.I0, fe2Var.P0, false, (1.0f - fe2Var.L1) * f, this.T5.x2, false);
                db7 db7Var2 = this.T5;
                H0(this.o0, f5, canvas, db7Var2.B2, this.Sa, true, f * fe2Var.L1, db7Var2.x2, false);
                canvas.restore();
            } else {
                db7 db7Var3 = this.T5;
                H0(this.o0, f5, canvas, db7Var3.B2, this.Sa, true, f, db7Var3.x2, false);
            }
        }
        if (L3()) {
            G0(canvas, f);
        }
    }

    public final void I1() {
        db7 db7Var = this.U5;
        if (db7Var == null) {
            db7Var = this.T5;
        }
        db7 db7Var2 = db7Var;
        this.T5 = null;
        B3(db7Var2, this.K, this.F, this.E, this.G, false);
    }

    public final boolean I2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        db7 db7Var = this.T5;
        if (!db7Var.l2) {
            if (db7.B0(db7Var.k) != 489000 || (message = this.T5.k) == null || message.fwd_from == null) {
                if (!this.T5.s4() && !this.T5.x3()) {
                    if (!this.j6 || this.y6) {
                        TLRPC.Message message2 = this.T5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || si3.n(peer) != si3.n(this.T5.k.peer_id)) {
                            if (!x2()) {
                                if (!this.y6 || this.T5.D != 0) {
                                    if (!this.E && this.A9 && this.i6) {
                                        if (this.T5.Q3()) {
                                            if ((this.T5.B4() && this.T5.q3()) || this.T5.j2) {
                                                return true;
                                            }
                                        } else {
                                            return true;
                                        }
                                    }
                                    if (!this.T5.A3() || this.T5.k.fwd_from.from_id != null) {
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

    public final void I3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        gu9 gu9Var;
        fe2 fe2Var;
        ab7 ab7Var;
        db7 db7Var;
        this.Kc = i;
        this.Mc = i2;
        this.Nc = i3;
        this.L0 = i4;
        this.M0 = i5;
        this.Pc = f2;
        this.Oc = f;
        this.ub = i5;
        this.vb = i6;
        this.wb = i7;
        this.Lc = i8;
        if ((!this.L5.isEmpty() || (this.s != null && (db7Var = this.T5) != null && db7Var.D == 27)) && this.tb != f2) {
            invalidate();
        }
        this.tb = f2;
        if (i3 != this.M0 || f != this.N0) {
            this.N0 = f;
            this.M0 = i3;
        }
        if (this.T5 != null && j2() && this.T5.T5()) {
            invalidate();
        }
        db7 db7Var2 = this.T5;
        if (db7Var2 != null && db7Var2.B2 != null) {
            int i11 = i - this.u0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.T5.B2.size();
                fe2Var = this.Ab;
                if (i12 >= size || ((ab7) this.T5.B2.get(i12)).r(this.T5.B2, fe2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.T5.B2.size()) {
                float r = ((ab7) this.T5.B2.get(i13)).r(this.T5.B2, fe2Var);
                float l = ab7Var.f + r + ab7Var.l(fe2Var) + ab7Var.h;
                float f3 = i11;
                if (r2(r, l, f3, i11 + i2)) {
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
        db7 db7Var3 = this.T5;
        if (db7Var3 != null && (gu9Var = db7Var3.y2) != null) {
            ArrayList arrayList = gu9Var.g;
            int i18 = i - this.u0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                bt9 bt9Var = (bt9) arrayList.get(i21);
                if (bt9Var.T || bt9Var.U) {
                    float f4 = bt9Var.P;
                    float f5 = i18 + i2;
                    if (r2(f4, bt9Var.J() + f4, i18, f5)) {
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
                xd2 xd2Var = (xd2) arrayList2.get(i24);
                int i25 = xd2Var.b + this.mb;
                if (r2(i25, i25 + xd2Var.c, this.Kc, i10 + this.Mc)) {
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
        if (Math.abs(voiceHeaderShift - this.Nd) >= 0.5f) {
            this.Nd = voiceHeaderShift;
            invalidate();
        }
        if (this.a9) {
            if (Math.abs(this.l9 - Math.max(Math.min(bm.M(4.0f) + (-this.Lc), this.j9 - bm.M(42.0f)), bm.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        be9 be9Var = this.O;
        int i26 = be9Var.c;
        boolean r2 = r2(i26, i26 + be9Var.m, this.Kc, i9 + this.Mc);
        if (this.Y4 != r2) {
            this.Y4 = r2;
            invalidate();
        }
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
            db7 db7Var = yd2Var.T5;
            int[] iArr = yd2Var.N2;
            Drawable[] drawableArr = yd2Var.J2;
            if (db7Var.D == 12) {
                int x = (int) motionEvent.getX();
                int O1 = (int) yd2Var.O1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = zd2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < zd2Var.g.size(); i++) {
                            ud2 ud2Var = (ud2) zd2Var.g.get(i);
                            float f = x;
                            float f2 = O1;
                            if (ud2Var.e.contains(f, f2)) {
                                e61 e61Var = ud2Var.f;
                                if (e61Var == null) {
                                    e61Var = new e61(yd2Var);
                                    ud2Var.f = e61Var;
                                }
                                e61Var.c(true);
                                zv9 zv9Var = ud2Var.g;
                                if (zv9Var != null) {
                                    zv9Var.setHotspot(f, f2);
                                    ud2Var.g.setState(iArr);
                                }
                                yd2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = O1;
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
                                yd2Var.kb.G1(yd2Var, ((ud2) zd2Var.g.get(0)).a);
                            } else {
                                yd2Var.kb.G1(yd2Var, 5);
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
                            ud2 ud2Var2 = (ud2) zd2Var.g.get(i2);
                            e61 e61Var2 = ud2Var2.f;
                            if (e61Var2 != null && e61Var2.i) {
                                sd2 sd2Var = yd2Var.kb;
                                if (sd2Var != null) {
                                    sd2Var.G1(yd2Var, ud2Var2.a);
                                }
                                zv9 zv9Var2 = ud2Var2.g;
                                if (zv9Var2 != null) {
                                    zv9Var2.setState(StateSet.NOTHING);
                                }
                                ud2Var2.f.c(false);
                                yd2Var.playSoundEffect(0);
                                yd2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (zd2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, O1);
                        return false;
                    }
                    ArrayList arrayList4 = zd2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= zd2Var.g.size()) {
                                break;
                            }
                            ud2 ud2Var3 = (ud2) zd2Var.g.get(i3);
                            e61 e61Var3 = ud2Var3.f;
                            if (e61Var3 != null && e61Var3.i) {
                                zv9 zv9Var3 = ud2Var3.g;
                                if (zv9Var3 != null) {
                                    zv9Var3.setHotspot(x, O1);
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

    public final void J0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.J0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final boolean J2(db7 db7Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = db7Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            sd2 sd2Var = this.kb;
            if (sd2Var == null || sd2Var.R()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J3(int r21, defpackage.db7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.J3(int, db7):void");
    }

    public final boolean K(MotionEvent motionEvent) {
        if (this.T5.A3()) {
            int x = (int) motionEvent.getX();
            int O1 = (int) O1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                float f2 = this.P9;
                if (f >= f2 && f <= f2 + this.S9) {
                    float f3 = O1;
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
                this.kb.k1();
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final boolean K0() {
        db7 db7Var;
        if (this.jc && (db7Var = this.T5) != null && db7Var.Q3() && gyb.u0(gyb.ob, this.ic) != 0) {
            return true;
        }
        return false;
    }

    public final ColorFilter K1(int i, int i2) {
        ColorFilter[] colorFilterArr = this.Yd;
        if (colorFilterArr == null) {
            this.Zd = new int[3];
            colorFilterArr = new ColorFilter[3];
            this.Yd = colorFilterArr;
        }
        if (i2 != this.Zd[i] || colorFilterArr[i] == null) {
            this.Zd[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.Yd[i];
    }

    public final boolean K2(defpackage.db7 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.K2(db7):boolean");
    }

    public final void K3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.T5.Q3()) {
            TextPaint textPaint = gyb.i2;
            int i5 = gyb.Qc;
            textPaint.setColor(gyb.u0(i5, this.ic));
            gyb.r2.setColor(gyb.u0(i5, this.ic));
            gyb.j2.setColor(gyb.u0(i5, this.ic));
            gyb.k2.setColor(gyb.u0(i5, this.ic));
            gyb.l2.setColor(gyb.u0(i5, this.ic));
            TextPaint textPaint2 = gyb.r2;
            TextPaint textPaint3 = gyb.T2;
            TextPaint textPaint4 = gyb.U2;
            TextPaint textPaint5 = gyb.i2;
            TextPaint textPaint6 = gyb.j2;
            TextPaint textPaint7 = gyb.k2;
            TextPaint textPaint8 = gyb.l2;
            int u0 = gyb.u0(gyb.Sc, this.ic);
            textPaint8.linkColor = u0;
            textPaint7.linkColor = u0;
            textPaint6.linkColor = u0;
            textPaint5.linkColor = u0;
            textPaint4.linkColor = u0;
            textPaint3.linkColor = u0;
            textPaint2.linkColor = u0;
        } else {
            TextPaint textPaint9 = gyb.i2;
            int i6 = gyb.Pc;
            textPaint9.setColor(gyb.u0(i6, this.ic));
            gyb.r2.setColor(gyb.u0(i6, this.ic));
            gyb.j2.setColor(gyb.u0(i6, this.ic));
            gyb.k2.setColor(gyb.u0(i6, this.ic));
            gyb.l2.setColor(gyb.u0(i6, this.ic));
            TextPaint textPaint10 = gyb.r2;
            TextPaint textPaint11 = gyb.T2;
            TextPaint textPaint12 = gyb.U2;
            TextPaint textPaint13 = gyb.i2;
            TextPaint textPaint14 = gyb.j2;
            TextPaint textPaint15 = gyb.k2;
            TextPaint textPaint16 = gyb.l2;
            int u02 = gyb.u0(gyb.Rc, this.ic);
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
            nd2 nd2Var = this.G4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.T5.Q3()) {
                        int u03 = gyb.u0(gyb.hc, this.ic);
                        int u04 = gyb.u0(gyb.ic, this.ic);
                        int i7 = gyb.kc;
                        nd2Var.f(u03, u04, gyb.u0(i7, this.ic), gyb.u0(i7, this.ic), gyb.u0(gyb.jc, this.ic));
                    } else if (this.R1 && this.t8 != null) {
                        int b2 = gyb.b(gyb.u0(gyb.fe, this.ic), this.t8.h());
                        int b3 = gyb.b(gyb.u0(gyb.ge, this.ic), this.t8.h());
                        int i8 = gyb.ie;
                        nd2Var.f(b2, b3, gyb.b(gyb.u0(i8, this.ic), this.t8.h()), gyb.b(gyb.u0(i8, this.ic), this.t8.h()), gyb.b(gyb.u0(gyb.he, this.ic), this.t8.h()));
                    } else {
                        int u05 = gyb.u0(gyb.fe, this.ic);
                        int u06 = gyb.u0(gyb.ge, this.ic);
                        int i9 = gyb.ie;
                        nd2Var.f(u05, u06, gyb.u0(i9, this.ic), gyb.u0(i9, this.ic), gyb.u0(gyb.he, this.ic));
                    }
                }
            } else {
                boolean Q3 = this.T5.Q3();
                y7a y7aVar = this.H4;
                if (Q3) {
                    int u07 = gyb.u0(gyb.lc, this.ic);
                    int u08 = gyb.u0(gyb.nc, this.ic);
                    int u09 = gyb.u0(gyb.mc, this.ic);
                    y7aVar.p = u07;
                    y7aVar.q = u08;
                    y7aVar.r = u09;
                    int u010 = gyb.u0(gyb.hc, this.ic);
                    int u011 = gyb.u0(gyb.ic, this.ic);
                    int i10 = gyb.kc;
                    nd2Var.f(u010, u011, gyb.u0(i10, this.ic), gyb.u0(i10, this.ic), gyb.u0(gyb.jc, this.ic));
                } else if (this.R1 && this.t8 != null) {
                    int b4 = gyb.b(gyb.u0(gyb.je, this.ic), this.t8.h());
                    int b5 = gyb.b(gyb.u0(gyb.le, this.ic), this.t8.h());
                    int b6 = gyb.b(gyb.u0(gyb.ke, this.ic), this.t8.h());
                    y7aVar.p = b4;
                    y7aVar.q = b5;
                    y7aVar.r = b6;
                    int b7 = gyb.b(gyb.u0(gyb.fe, this.ic), this.t8.h());
                    int b8 = gyb.b(gyb.u0(gyb.ge, this.ic), this.t8.h());
                    int i11 = gyb.ie;
                    nd2Var.f(b7, b8, gyb.b(gyb.u0(i11, this.ic), this.t8.h()), gyb.b(gyb.u0(i11, this.ic), this.t8.h()), gyb.b(gyb.u0(gyb.he, this.ic), this.t8.h()));
                } else {
                    int u012 = gyb.u0(gyb.je, this.ic);
                    int u013 = gyb.u0(gyb.le, this.ic);
                    int u014 = gyb.u0(gyb.ke, this.ic);
                    y7aVar.p = u012;
                    y7aVar.q = u013;
                    y7aVar.r = u014;
                    int u015 = gyb.u0(gyb.fe, this.ic);
                    int u016 = gyb.u0(gyb.ge, this.ic);
                    int i12 = gyb.ie;
                    nd2Var.f(u015, u016, gyb.u0(i12, this.ic), gyb.u0(i12, this.ic), gyb.u0(gyb.he, this.ic));
                }
            }
        }
        db7 db7Var = this.T5;
        if (db7Var.D == 5) {
            TextPaint textPaint17 = gyb.N2;
            if (v2()) {
                if (this.T5.Q3()) {
                    i3 = gyb.dc;
                } else {
                    i3 = gyb.Yd;
                }
            } else {
                i3 = gyb.Tc;
            }
            int u017 = gyb.u0(i3, this.ic);
            boolean A2 = A2();
            db7 db7Var2 = this.T5;
            if (A2) {
                if (db7Var2.Q3()) {
                    i4 = gyb.Yb;
                } else {
                    i4 = gyb.Zd;
                }
            } else if (db7Var2.Q3()) {
                i4 = gyb.dc;
            } else {
                i4 = gyb.Yd;
            }
            textPaint17.setColor(hp2.f(getVideoTranscriptionProgress(), u017, gyb.u0(i4, this.ic)));
        } else if (this.F6) {
            if (db7Var.T5()) {
                gyb.N2.setColor(gyb.u0(gyb.Tc, this.ic));
            } else {
                gyb.N2.setColor(gyb.u0(gyb.Vd, this.ic));
            }
        } else if (db7Var.Q3()) {
            TextPaint textPaint18 = gyb.N2;
            if (A2()) {
                i2 = gyb.Yb;
            } else {
                i2 = gyb.dc;
            }
            textPaint18.setColor(gyb.u0(i2, this.ic));
        } else {
            TextPaint textPaint19 = gyb.N2;
            if (A2()) {
                i = gyb.Zd;
            } else {
                i = gyb.Yd;
            }
            textPaint19.setColor(gyb.u0(i, this.ic));
        }
    }

    public final boolean L(MotionEvent motionEvent) {
        float f;
        sd2 sd2Var;
        db7 db7Var = this.T5;
        if (db7Var == null || db7Var.N0() == null) {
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
        boolean contains = rectF.contains(motionEvent.getX(), O1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.l0 == null) {
                    this.l0 = new e61(this);
                }
                this.Ac = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.Ac = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.Ac && (sd2Var = this.kb) != null) {
                sd2Var.t2(this);
            }
            this.Ac = false;
        } else if (motionEvent.getAction() == 3) {
            this.Ac = false;
        }
        e61 e61Var = this.l0;
        if (e61Var != null) {
            e61Var.c(this.Ac);
        }
        return this.Ac;
    }

    public final boolean L0(android.graphics.Canvas r35, boolean r36, boolean r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.L0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final boolean L2() {
        if (this.U5 != null) {
            return this.X5;
        }
        return this.F;
    }

    public final boolean L3() {
        ya7 ya7Var;
        db7 db7Var = this.T5;
        if (db7Var != null && !db7Var.t1 && !db7Var.s4()) {
            va7 va7Var = this.L;
            if ((va7Var == null || ((ya7Var = this.K) != null && ya7Var.i && (va7Var.l & 8) == 0)) && !this.Ab.x0) {
                if (!this.x || !db7.T4(this.T5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean M(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.T1) {
            be2 E1 = E1();
            yd2 yd2Var = E1.a;
            boolean z = yd2Var.T1;
            ArrayList arrayList = yd2Var.L5;
            fd6 fd6Var = yd2Var.x4;
            if (z) {
                int x = (int) motionEvent.getX();
                int O1 = (int) yd2Var.O1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (yd2Var.O1 && yd2Var.y1 && yd2Var.R3 != -1 && x >= (i2 = yd2Var.N3) && x <= bm.M(48.0f) + i2 && O1 >= (i3 = yd2Var.O3) && O1 <= bm.M(48.0f) + i3 && yd2Var.Q0.i.q != 4) {
                        yd2Var.S3 = true;
                        yd2Var.invalidate();
                        return true;
                    } else if (yd2Var.O1 && yd2Var.U0.H(x, O1)) {
                        E1.v = true;
                        return true;
                    } else if (yd2Var.p2 == null || O1 < yd2Var.Y1) {
                        return false;
                    } else {
                        try {
                            int M = x - ((yd2Var.p0 + bm.M(10.0f)) + yd2Var.a2);
                            int i4 = O1 - yd2Var.Y1;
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
                            if (((clickableSpanArr[0] instanceof lic) && !lic.h) || bm.D1()) {
                                return false;
                            }
                            jd6 jd6Var = yd2Var.u4;
                            if (jd6Var == null || jd6Var.i != clickableSpanArr[0]) {
                                fd6Var.l(jd6Var, true);
                                jd6 jd6Var2 = new jd6(clickableSpanArr[0], yd2Var.ic, f, i4, 0);
                                yd2Var.u4 = jd6Var2;
                                if (yd2Var.T5.Q3()) {
                                    i = gyb.xc;
                                } else {
                                    i = gyb.we;
                                }
                                jd6Var2.d(gyb.u0(i, yd2Var.ic));
                                yd2Var.y0 = -10;
                                yd2Var.y4 = 2;
                                try {
                                    yc6 b = yd2Var.u4.b();
                                    int[] Y1 = Y1(spannable, yd2Var.u4.i);
                                    b.d(yd2Var.p2, Y1[0], 0.0f);
                                    yd2Var.p2.getSelectionPath(Y1[0], Y1[1], b);
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                fd6Var.a(yd2Var.u4, 2);
                            }
                            yd2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (yd2Var.y4 != 2 && !E1.v && !yd2Var.S3) {
                        yd2Var.k3(2);
                        return false;
                    } else if (yd2Var.S3) {
                        yd2Var.S3 = false;
                        yd2Var.playSoundEffect(0);
                        yd2Var.D0(false);
                        yd2Var.invalidate();
                        return false;
                    } else {
                        jd6 jd6Var3 = yd2Var.u4;
                        if (jd6Var3 != null) {
                            CharacterStyle characterStyle = jd6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                v11.u(yd2Var.getContext(), ((URLSpan) yd2Var.u4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(yd2Var);
                            }
                            yd2Var.k3(2);
                            return false;
                        }
                        E1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            fq0 fq0Var = (fq0) arrayList.get(i5);
                            if (lrb.c(fq0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                yd2Var.playSoundEffect(0);
                                yd2Var.kb.Z0(yd2Var, fq0Var.i);
                                yd2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        yd2Var.k3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void M0(Canvas canvas) {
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
            rectF.set(hmVar.L0, hmVar.M0, hmVar.w(), hmVar.x());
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
            if (this.T5.q5()) {
                hmVar.h(canvas, null);
            } else {
                float f5 = hmVar.L0;
                float f6 = hmVar.M0;
                float f7 = hmVar.N0;
                float f8 = hmVar.O0;
                ImageReceiver imageReceiver = this.V0;
                imageReceiver.i0(f5, f6, f7, f8);
                imageReceiver.s0(hmVar.X0);
                imageReceiver.h(canvas, null);
            }
            N0(canvas);
            canvas.restore();
        }
    }

    public final boolean M2() {
        if (this.U5 != null) {
            return this.W5;
        }
        return this.E;
    }

    public final boolean M3() {
        if (!w2()) {
            if ((this.K == null || (this.L.l & 4) != 0) && !this.R1) {
                db7 db7Var = this.T5;
                if (db7Var != null) {
                    if (!db7Var.j2 && !db7Var.s4()) {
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

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.N():void");
    }

    public void N0(Canvas canvas) {
        if (this.ia == null) {
            return;
        }
        canvas.save();
        hm hmVar = this.U0;
        canvas.translate(hmVar.L0, hmVar.M0);
        this.ia.c(canvas, this, (int) hmVar.N0, (int) hmVar.O0, hmVar.getAlpha(), this.bd);
        canvas.restore();
        invalidate();
    }

    public final ca7 N1(boolean z) {
        boolean z2;
        if (z) {
            va7 va7Var = this.L;
            if (va7Var != null && (va7Var.l & 8) == 0 && this.K.i && !this.J) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean Q3 = this.T5.Q3();
            boolean z3 = this.F6;
            if (Q3) {
                if (!z3 && !this.J && !z2) {
                    this.Q6 = g3("drawableMsgOut");
                } else {
                    this.Q6 = g3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.J && !z2) {
                this.Q6 = (ca7) b2("drawableMsgIn");
            } else {
                this.Q6 = (ca7) b2("drawableMsgInMedia");
            }
        }
        this.Q6.g();
        return this.Q6;
    }

    public final boolean N2() {
        if (this.Qb && this.Rb) {
            return true;
        }
        return false;
    }

    public final boolean N3() {
        db7 db7Var;
        db7 db7Var2;
        byte b = this.Nb;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!v2()) {
            if (!l4() && ((!this.F6 || ((this.p3 != null && !this.w1) || (!this.O.p && ((db7Var2 = this.T5) == null || (!db7Var2.O2() && !this.T5.i4()))))) && ((db7Var = this.T5) == null || db7Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    @Override
    public final void O(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.O(java.lang.String):void");
    }

    public final boolean O0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        db7 db7Var;
        sd2 sd2Var;
        String str;
        boolean c = lrb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.d6;
        if (!c && !lrb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !lrb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !lrb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (lrb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                tga B = tga.B(i2);
                db7 db7Var2 = this.T5;
                if (db7Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(db7.B0(db7Var2.k));
                    sb.append("_");
                    sb.append(db7Var2.f1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (lrb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) lrb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (sd2Var = this.kb) != null && sd2Var.B1(this, 3) && TextUtils.equals(this.kb.e1(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            tga B2 = tga.B(i2);
            if (this.T5 != null && keyboardButtonProto != null) {
                if (lrb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!lrb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (lrb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(db7.B0(db7Var.k) + "_" + db7Var.f1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final float O1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.W) - this.g0) - this.i0;
    }

    public final boolean O2() {
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.U4()) {
            return false;
        }
        return true;
    }

    public final void O3(int i, boolean z, boolean z2) {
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

    public final boolean P(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.P(android.view.MotionEvent):boolean");
    }

    public final void P0(float r8, android.graphics.Canvas r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.P0(float, android.graphics.Canvas, boolean):void");
    }

    public final String P1(db7 db7Var) {
        if (this.E5) {
            return ki6.N0("PsaMessage_" + db7Var.k.fwd_from.psa_type);
        }
        return ki6.M0(2131750519, null);
    }

    public final boolean P2() {
        db7 db7Var;
        if (this.d7 && (db7Var = this.T5) != null && !db7Var.Q3() && this.L == null && !v2()) {
            return true;
        }
        return false;
    }

    public final void P3() {
        hm hmVar = this.U0;
        Q3((hmVar.N0 / 2.0f) + hmVar.L0, (hmVar.O0 / 2.0f) + hmVar.M0);
    }

    public final boolean Q(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.Q(android.view.MotionEvent):boolean");
    }

    public final void Q0(android.graphics.Canvas r47, defpackage.bb7 r48, boolean r49, boolean r50, float r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.Q0(android.graphics.Canvas, bb7, boolean, boolean, float):void");
    }

    public final float Q1(boolean z) {
        float f;
        ra9 ra9Var;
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
        if (!z && (ra9Var = this.r3) != null) {
            return (1.0f - ra9Var.k.e(false, 1.0f)) * f;
        }
        return f;
    }

    public final void Q3(float f, float f2) {
        yd2 yd2Var;
        hm hmVar = this.U0;
        this.ha = (float) Math.sqrt(Math.pow(hmVar.O0, 2.0d) + Math.pow(hmVar.N0, 2.0d));
        db7 db7Var = this.T5;
        if (!db7Var.O0 && this.ea == 0.0f) {
            if (db7Var.D == 3) {
                db7Var.M1 = true;
                db7Var.Q0 = true;
                yd2Var = this;
                yd2Var.A3(db7Var, this.K, this.F, this.E, this.G, this.H);
                db7 db7Var2 = yd2Var.T5;
                db7Var2.Q0 = false;
                db7Var2.M1 = false;
                if (yd2Var.K != null) {
                    yd2Var.Q0.n(false, 0.0f);
                }
            } else {
                yd2Var = this;
            }
            yd2Var.fa = f;
            yd2Var.ga = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(q4f.a(yd2Var.ha * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(f73.j);
            duration.addUpdateListener(new h02(yd2Var, (byte) 8));
            duration.addListener(new rd2(yd2Var, (byte) 0));
            duration.start();
        }
    }

    public final boolean R() {
        return xf4.H(this.d6).l(getFilename());
    }

    public final void R0(Canvas canvas) {
        db7 db7Var;
        float f;
        db7 db7Var2 = this.T5;
        if ((db7Var2 == null || !db7Var2.s4()) && (db7Var = this.T5) != null && !db7Var.p4()) {
            db7 db7Var3 = this.T5;
            if (db7Var3.D != 27 && !db7Var3.o4() && this.m1 != null) {
                if (this.n1 || this.o1) {
                    va7 va7Var = this.L;
                    if (va7Var != null) {
                        int i = va7Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    ya7 ya7Var = this.K;
                    if (ya7Var != null && ya7Var.d.size() > 1) {
                        f = (getTop() + this.K.m.f) - getTranslationY();
                    } else {
                        f = y + this.Ab.k0;
                    }
                    canvas.translate(this.f7 - getCompactSideMenuShift(), f + this.cd);
                    this.m1.a(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean R2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.R2():boolean");
    }

    public final boolean R3() {
        sd2 sd2Var;
        if (getCurrentMessagesGroup() == null && (sd2Var = this.kb) != null && sd2Var.B2() != null && this.kb.B2().y(this.T5)) {
            return true;
        }
        return false;
    }

    public final boolean S(MotionEvent motionEvent) {
        zv9 zv9Var;
        yd2 yd2Var;
        sd2 sd2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.B9 && this.m9 != null && (zv9Var = this.Y2) != null && (this.Ba != null || this.Ca != null)) {
            boolean contains = zv9Var.getBounds().contains((int) motionEvent.getX(), (int) O1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.Z2 = contains;
                if (contains) {
                    this.Y2.setHotspot((int) motionEvent.getX(), (int) O1(motionEvent));
                    this.Y2.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.Z2 && (sd2Var = this.kb) != null) {
                    if (this.X6) {
                        TLRPC.User user = this.La;
                        if (user != null && user.bot_inline_placeholder == null) {
                            sd2Var.G0(this, user.id);
                        } else {
                            String p = wlc.p(user);
                            sd2 sd2Var2 = this.kb;
                            if (p == null) {
                                p = this.T5.k.via_bot_name;
                            }
                            sd2Var2.n0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.Ba;
                        if (user2 != null) {
                            sd2Var.d0(this, user2, motionEvent.getX(), O1(motionEvent));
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
                                sd2Var.h2(yd2Var, chat2, i, this.h1, this.i1, false);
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

    public final void S0(Canvas canvas, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, boolean z3) {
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
        be9 be9Var = this.O;
        if (z) {
            if (!this.T5.Q3()) {
                wo7 wo7Var = gyb.y3;
                if (N3()) {
                    u0 = gyb.u0(gyb.ed, this.ic);
                } else {
                    if (z3) {
                        i = gyb.zb;
                    } else {
                        i = gyb.ed;
                    }
                    u0 = gyb.u0(i, this.ic);
                }
                wo7Var.a(u0);
                if (N3()) {
                    f7 = (getPhotoBottom() + this.w0) - bm.M(9.0f);
                } else {
                    if (!this.F && !this.E) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - bm.M(f6)) + f3;
                    if (this.Qb && !v2()) {
                        if (this.J) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (be9Var.i(fe2Var.L1) + bm.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.T5.r1) {
                    i2 = bm.M(11.0f);
                }
                rg0.s(wo7Var, f4 + i2, f7 - bm.M(12.0f));
                wo7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, wo7Var.getBounds().centerX(), wo7Var.getBounds().centerY());
                }
                wo7Var.draw(canvas);
                wo7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.T5.Q3()) {
            if (!this.T5.r1) {
                i2 = bm.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (N3()) {
                M = (getPhotoBottom() + this.w0) - bm.M(21.5f);
            } else {
                if (!this.F && !this.E) {
                    f12 = 20.5f;
                }
                M = (f - bm.M(f12)) + f3;
                if (this.Qb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * be9Var.i(fe2Var.L1);
                }
            }
            RectF rectF = this.f4;
            rectF.set(f11, M, bm.M(14.0f) + f11, bm.M(14.0f) + M);
            int alpha = gyb.Z1.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            gyb.Z1.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, bm.M(1.0f), bm.M(1.0f), gyb.Z1);
            gyb.Z1.setAlpha(alpha);
            Drawable b2 = b2("drawableMsgError");
            rg0.s(b2, f11 + bm.M(6.0f), M + bm.M(2.0f));
            b2.setAlpha(i3);
            b2.draw(canvas);
            b2.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final String S1(long j) {
        TLRPC.Chat M0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.d6;
        if (i > 0) {
            TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(j));
            if (X1 != null) {
                return wlc.r(X1);
            }
            return null;
        } else if (i < 0 && (M0 = oj7.s1(i2).M0(Long.valueOf(-j))) != null) {
            return M0.title;
        } else {
            return null;
        }
    }

    public final boolean S2() {
        db7 db7Var = this.T5;
        gu9 gu9Var = db7Var.y2;
        if (db7Var.D == 36 && gu9Var != null) {
            ArrayList arrayList = gu9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof mv9)) {
                return true;
            }
        }
        return false;
    }

    public final boolean T(MotionEvent motionEvent) {
        sd2 sd2Var;
        TLRPC.User user;
        TLRPC.Document document;
        if (this.B9 && this.m9 != null && this.Y2 != null && ((this.Ba != null || this.Ca != null) && this.Fa != null && this.Ia != null)) {
            boolean contains = this.e3.getBounds().contains((int) motionEvent.getX(), (int) O1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.f3 = contains;
                if (contains) {
                    this.e3.setHotspot((int) motionEvent.getX(), (int) O1(motionEvent));
                    this.e3.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.f3 && (sd2Var = this.kb) != null && (user = this.Ba) != null) {
                    Drawable drawable = this.Ia.f[0];
                    if (drawable instanceof qm) {
                        document = ((qm) drawable).e;
                    } else {
                        document = null;
                    }
                    sd2Var.D(this, user, document, this.Ha);
                    s2();
                }
                this.e3.setState(StateSet.NOTHING);
                this.f3 = false;
            }
            return this.f3;
        }
        this.f3 = false;
        return false;
    }

    public final void T0(Canvas canvas, float f) {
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
            E3();
            float M2 = bm.M(16.0f);
            float M3 = bm.M(16.0f);
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i3 == 0 && this.Z8) {
                i = 2;
            } else {
                i = 1;
            }
            canvas.drawRoundRect(rectF, M2, M3, Z1(f, i));
            Drawable P0 = gyb.P0("drawableCommentSticker");
            if (v2()) {
                Drawable drawable = this.ed;
                if (drawable == null) {
                    drawable = P0.getConstantState().newDrawable().mutate();
                    this.ed = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.Na, this.ic), PorterDuff.Mode.SRC_IN));
                P0 = this.ed;
            }
            rg0.s(P0, this.i9 + bm.M(4.0f), this.j9 + bm.M(4.0f));
            if (i3 != 0) {
                P0.setAlpha((int) (f * 255.0f));
                P0.draw(canvas);
                P0.setAlpha(255);
            } else {
                P0.draw(canvas);
            }
            if (this.s7 != null) {
                TextPaint textPaint = gyb.y2;
                if (v2()) {
                    i2 = gyb.Na;
                } else {
                    i2 = gyb.Id;
                }
                textPaint.setColor(gyb.u0(i2, this.ic));
                gyb.y2.setAlpha((int) (f * 255.0f));
                fe2 fe2Var = this.Ab;
                if (fe2Var.V) {
                    if (fe2Var.W != null) {
                        canvas.save();
                        gyb.y2.setAlpha((int) ((1.0d - fe2Var.L1) * 255.0d * f));
                        canvas.translate(this.i9 + ((bm.M(32.0f) - fe2Var.Y) / 2), this.j9 + bm.M(30.0f));
                        fe2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    gyb.y2.setAlpha((int) (fe2Var.L1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.i9 + ((bm.M(32.0f) - this.A7) / 2), this.j9 + bm.M(30.0f));
                this.s7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float T1(boolean z) {
        f73 f73Var;
        float f = this.Td;
        db7 db7Var = this.T5;
        if (db7Var != null && !db7Var.Q3()) {
            int i = 0;
            if (z) {
                if (!this.n1) {
                    if (this.o1) {
                        f73Var = f73.i;
                    }
                } else {
                    f73Var = f73.g;
                }
                this.r1 = (int) Math.ceil(f73Var.getInterpolation(this.p1) * bm.M(35.0f));
                if (this.T5.D == 36) {
                    if (bm.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.r1 = 0;
                    }
                }
            }
            f += this.r1;
            if (v2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.c7 && this.L != null) {
                if (d3()) {
                    i = 48;
                }
                return (bm.M(71 - i) * this.e7) + f;
            }
        }
        return f;
    }

    public final boolean T2() {
        mv9 k4 = k4();
        if (k4 != null) {
            long j = this.rc;
            long j2 = 0;
            if (j != 0) {
                ccd ccdVar = k4.g0;
                if (ccdVar != null) {
                    j2 = ccdVar.t;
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

    public final boolean U(defpackage.db7 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.U(db7):boolean");
    }

    public final void U0(android.graphics.Canvas r38, float r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.U0(android.graphics.Canvas, float):void");
    }

    public final ImageReceiver U1(int i) {
        TLRPC.PollAnswer pollAnswer;
        jq8 jq8Var;
        jq8 jq8Var2;
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.D == 17) {
            if (i == -2) {
                ee2 ee2Var = this.x2;
                if (ee2Var != null && (jq8Var2 = ee2Var.m) != null) {
                    return jq8Var2.b;
                }
                return null;
            } else if (i == -3) {
                ee2 ee2Var2 = this.x2;
                if (ee2Var2 != null && (jq8Var = ee2Var2.n) != null) {
                    return jq8Var.b;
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
                        xd2 xd2Var = (xd2) obj;
                        hq8 hq8Var = xd2Var.x;
                        if (hq8Var != null && (pollAnswer = xd2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return hq8Var.c;
                        }
                    }
                }
            }
        }
        sj5 sj5Var = this.a6;
        if (sj5Var != null) {
            ArrayList arrayList2 = sj5Var.c;
            qj5 qj5Var = sj5Var.b;
            if (qj5Var != null && i >= 0 && i < qj5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) sj5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((rj5) arrayList2.get(i3)).G == messageExtendedMedia) {
                        return ((rj5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.U0;
    }

    public final void U2(int i, int i2) {
        va7 va7Var = this.L;
        float f = va7Var.p;
        float f2 = va7Var.r;
        this.be = f - f2;
        this.ce = f2;
        this.de = (int) va7Var.q;
        this.ee = (int) ((i * va7Var.s) / (i2 / 1000.0f));
    }

    public final void U3(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                xd2 xd2Var = (xd2) arrayList.get(i);
                if (this.kb.X0(this, xd2Var.t, !xd2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long B0 = db7.B0(this.T5.k);
                    int i2 = this.d6;
                    long M = bf2.M(oj7.s1(i2).M0(Long.valueOf(B0)), oj7.s1(i2).N0(B0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) db7.n1(this.T5);
                    int i3 = this.d6;
                    db7.d6(i3, M, tL_messageMediaToDo, xd2Var.t.id, !xd2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!xd2Var.i) {
                        TLObject b2 = oj7.s1(i2).b2(M);
                        xd2Var.y.k(b2);
                        xd2Var.z.U(b2, xd2Var.y, null);
                        xd2Var.q = new xub(si3.l(b2), 12.0f, null);
                    }
                    this.k7[i].f(-1, !xd2Var.i, true);
                    if (this.B3 != null) {
                        if (!this.T5.Q3() && db7.B0(this.T5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.B3.t(ki6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(db7.z0(tL_messageMediaToDo)), si3.k(ilc.t0, this.T5.a1())), true, true);
                        } else {
                            this.B3.t(ki6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(db7.z0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    xd2Var.i = !xd2Var.i;
                    invalidate();
                    return;
                }
                this.c5 = false;
            }
        }
    }

    public final boolean V(MotionEvent motionEvent) {
        byte b;
        va7 va7Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!w2() || this.T5.D == 16) && (((b = this.M1) != 5 && b != 1) || (va7Var = this.L) == null || (va7Var.l & 4) != 0)) {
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
                int O1 = (int) O1(motionEvent);
                int action = motionEvent.getAction();
                Drawable[] drawableArr = this.J2;
                if (action == 0) {
                    db7 db7Var = this.T5;
                    if (db7Var.D == 16) {
                        boolean L4 = db7Var.L4();
                        int i4 = this.V3;
                        if (x >= i4) {
                            if (ki6.a0) {
                                M = 0;
                            } else {
                                M = this.g7 - bm.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!L4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= bm.M(i + 30) + i5 && O1 >= this.W3 - bm.M(14.0f)) {
                                if (O1 <= bm.M(50.0f) + this.W3) {
                                    this.c4 = true;
                                    this.L2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.V3;
                                        if (ki6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.g7 - bm.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!L4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = bm.M(i2) + i7;
                                        Drawable[] drawableArr2 = gyb.A4;
                                        int x2 = ds1.x(2, M3, drawableArr2[L4 ? 1 : 0]);
                                        int m = ds1.m(2, this.W3, drawableArr2[L4 ? 1 : 0]);
                                        drawableArr[0].setBounds(x2 - bm.M(20.0f), m - bm.M(20.0f), bm.M(20.0f) + x2, bm.M(20.0f) + m);
                                        drawableArr[0].setHotspot(x, O1);
                                        drawableArr[0].setState(this.N2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.V3 - bm.M(20.0f)) {
                        if (x <= bm.M(20.0f) + this.V3 && O1 >= this.W3 - bm.M(4.0f)) {
                            if (O1 <= bm.M(30.0f) + this.W3) {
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
                        this.kb.q2(this, this.V3, this.W3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.T5.D == 16 && this.c4 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, O1);
                }
            }
        }
        return false;
    }

    public final void V0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.V0(android.graphics.Canvas):void");
    }

    public final float V1(int i) {
        xd2 xd2Var;
        if (i >= 0) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                int i2 = ((xd2) arrayList.get(i)).b;
                int i3 = this.mb;
                float f = i2 + i3;
                fe2 fe2Var = this.Ab;
                if (fe2Var.u2) {
                    float f2 = fe2Var.L1;
                    f += ((1.0f - f2) * fe2Var.v2) + (i3 * f2);
                    if (this.T5.r5()) {
                        f -= this.mb;
                    }
                }
                if (fe2Var.x0) {
                    f += fe2Var.k0;
                }
                return f + xd2Var.c + bm.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final int V2(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.V2(int):int");
    }

    public final void V3() {
        db7 db7Var;
        int i;
        boolean z;
        gu9 gu9Var;
        ArrayList arrayList;
        if (this.Sc && (db7Var = this.T5) != null) {
            boolean z2 = false;
            if (db7Var.X1) {
                i = qm.f();
            } else {
                i = 0;
            }
            bb7 bb7Var = this.p3;
            if (bb7Var != null && (arrayList = bb7Var.f) != null) {
                this.Sa = bn.update(i, (View) this, false, this.Sa, (ArrayList<ab7>) arrayList);
            } else {
                sd2 sd2Var = this.kb;
                if (sd2Var != null && sd2Var.m()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Sa = bn.update(i, this, z, this.Sa, this.T5.B2);
            }
            db7 db7Var2 = this.T5;
            if (db7Var2.D == 36 && (gu9Var = db7Var2.y2) != null) {
                sd2 sd2Var2 = this.kb;
                if (sd2Var2 == null || !sd2Var2.m()) {
                    z2 = true;
                }
                gu9Var.v = z2;
                this.T5.y2.a0(i);
            }
        }
    }

    public final boolean W(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.W(android.view.MotionEvent):boolean");
    }

    public final void W0(Canvas canvas) {
        float f;
        yd2 yd2Var;
        Canvas canvas2;
        if (this.Dc || this.Ec) {
            va7 va7Var = this.L;
            if (va7Var == null || (va7Var.c == 0 && va7Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                he.setColor(compactHeaderColor);
                ie.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                if (this.I) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float M = bm.M(f);
                if (this.Dc) {
                    yd2Var = this;
                    canvas2 = canvas;
                    yd2Var.Y0(canvas2, this.Bc, compactLeft, M, compactHeaderColor);
                    M += bm.M(24.0f);
                } else {
                    yd2Var = this;
                    canvas2 = canvas;
                }
                if (yd2Var.Ec) {
                    yd2Var.Y0(canvas2, yd2Var.Cc, compactLeft, M, compactHeaderColor);
                }
            }
        }
    }

    public final float W1(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                int i2 = ((xd2) arrayList.get(i)).b;
                int i3 = this.mb;
                float f = i2 + i3;
                fe2 fe2Var = this.Ab;
                if (fe2Var.u2) {
                    float f2 = fe2Var.L1;
                    f += ((1.0f - f2) * fe2Var.v2) + (i3 * f2);
                    if (this.T5.r5()) {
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

    public final void W2(boolean z) {
        int currentBackgroundLeft;
        float f;
        int M;
        int extraTextX;
        int i;
        float f2;
        int M2;
        int currentBackgroundLeft2;
        boolean Q3 = this.T5.Q3();
        int i2 = 0;
        fe2 fe2Var = this.Ab;
        if (Q3) {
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
            if (!this.T5.P3()) {
                this.o0 = getCurrentBackgroundLeft();
            } else {
                this.o0 -= bm.M(4.0f);
            }
        } else {
            int M5 = bm.M(8.0f) + this.mb;
            this.u0 = M5;
            db7 db7Var = this.T5;
            float f4 = 2.0f;
            if (db7Var.D == 36) {
                if (this.w1 && this.p3 != null && S2()) {
                    this.u0 = ss9.v(7.0f, this.p3.b(), this.u0);
                } else {
                    gu9 gu9Var = this.T5.y2;
                    if (gu9Var != null && gu9Var.X()) {
                        int i3 = this.u0;
                        if (this.mb <= 0) {
                            f4 = -3.0f;
                        }
                        this.u0 = bm.M(f4) + i3;
                    }
                }
            } else {
                if (db7Var.E2 && (i = joa.U0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += bm.M(f4);
                    this.u0 = M5;
                }
                if (this.T5.E2 && this.mb > 0) {
                    this.u0 = bm.M(5.0f) + M5;
                }
            }
        }
        if (this.T5.s4()) {
            this.q0 = bm.M(14.0f) + this.u0;
        } else {
            boolean z2 = this.v1;
            int i4 = this.u0;
            if (z2) {
                this.q0 = bm.M(10.0f) + i4;
                this.u0 = ss9.v(13.0f, this.W1, this.u0);
                if (this.u2 && !this.U1 && !this.T5.x3()) {
                    this.u0 = bm.M(44.0f) + this.u0;
                }
            } else {
                this.q0 = bm.M(10.0f) + this.T5.a6(fe2Var) + i4;
            }
        }
        if (this.v1) {
            M2 = bm.M(10.0f) + this.T5.a6(fe2Var) + this.u0;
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
        if (this.T5.x2 != 0.0f && this.V7 != null) {
            int M7 = this.g7 - bm.M(31.0f);
            db7 db7Var2 = this.T5;
            int i6 = M7 - db7Var2.v2;
            if (!this.h7) {
                int i7 = this.S9;
                if (db7Var2.Q3()) {
                    i2 = 20;
                }
                i6 = ft8.C(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.o0 = (i6 - getExtraTimeX()) + this.o0;
            }
        }
    }

    public final void W3(boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.W3(boolean, boolean, boolean):void");
    }

    public final boolean X(MotionEvent motionEvent) {
        an8 Y1;
        sd2 sd2Var = this.kb;
        if (sd2Var == null) {
            Y1 = null;
        } else {
            Y1 = sd2Var.Y1();
        }
        an8 an8Var = Y1;
        int i = 0;
        if (this.T5 != null) {
            hm hmVar = this.U0;
            if (hmVar.E() && an8Var != null && !this.T5.u4() && !this.T5.I2() && ((!db7.N4(this.T5.k) || this.K5) && !this.Qb && !this.T5.L2() && ((!this.T5.W2() || db7.v3(this.T5.k)) && !this.T5.q5()))) {
                db7 db7Var = this.T5;
                eza ezaVar = this.ia;
                if (ezaVar != null) {
                    Integer num = (Integer) ezaVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return an8Var.b(motionEvent, this, hmVar, db7Var, i);
            }
        }
        return false;
    }

    public final int X1(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.T4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((xd2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final void X3() {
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
        db7 db7Var = this.T5;
        int i9 = db7Var.D;
        float f5 = 0.0f;
        fe2 fe2Var = this.Ab;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.M1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.S1) {
                int i11 = this.S6;
                if (!db7Var.Q3()) {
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
                this.w3 = bm.U1(M, bm.M(9.0f) + this.mb, b3());
            } else {
                if (this.Qb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.T5.Q3()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.v3 = bm.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.S6;
                    if (!db7Var.Q3() && !this.F6 && !this.J) {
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
                be9 be9Var = this.O;
                if (!be9Var.p) {
                    i6 = be9Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.w3 = bm.U1(M, bm.M(9.0f) + this.mb, b3());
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
            if (v2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (u2()) {
                    f4 = this.ce;
                } else if (this.K != null && this.L != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.v3 = compactLeft - f4;
            }
            M = f3 + f + bm.M(6.0f);
            float M4 = f + bm.M(6.0f);
            bb7 bb7Var = this.p3;
            if (bb7Var == null) {
                i = 0;
            } else {
                i = -bb7Var.b();
            }
            this.w3 = bm.U1(M4, i - bm.M(4.0f), b3()) + f3;
            z = false;
        }
        this.v3 += getExtraTextX();
        db7 db7Var2 = this.T5;
        if (db7Var2 != null && (i2 = db7Var2.D) != 0 && i2 != 24 && !db7Var2.x3() && !this.T5.s4()) {
            if (z && i2()) {
                this.w3 -= (1.0f - b3()) * (bm.M(16.0f) + this.s0.r);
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
            bb7 bb7Var2 = this.p3;
            if (bb7Var2 != null) {
                i10 = bm.M(4.0f) + bb7Var2.c(fe2Var);
            }
            this.r0 = (int) ((f10 + bm.X1(b3(), i10, bm.M(6.0f))) - fe2Var.k0);
        }
        db7 db7Var3 = this.T5;
        if (db7Var3 != null && db7Var3.D == 17) {
            float f11 = this.w3;
            ee2 ee2Var = this.x2;
            if (ee2Var != null) {
                f5 = ee2Var.q;
            }
            this.w3 = f11 + f5;
        }
    }

    public final void Y() {
        jq8 jq8Var;
        jq8 jq8Var2;
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.U3()) {
            ee2 ee2Var = this.x2;
            if (ee2Var != null && (jq8Var2 = ee2Var.n) != null) {
                jq8Var2.c();
            }
            ee2 ee2Var2 = this.x2;
            if (ee2Var2 != null && (jq8Var = ee2Var2.m) != null) {
                jq8Var.c();
            }
        }
    }

    public final void Y0(android.graphics.Canvas r21, defpackage.td2 r22, float r23, float r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.Y0(android.graphics.Canvas, td2, float, float, int):void");
    }

    public final void Y3() {
        TLRPC.Chat chat;
        if (this.T5 != null) {
            int i = this.d6;
            oj7 s1 = oj7.s1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.T5.k.fwd_from;
            long e = ilc.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (db7.B0(this.T5.k) == e || db7.B0(this.T5.k) == 1271266957)) {
                this.Ca = oj7.s1(i).M0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (db7.B0(this.T5.k) == 489000) {
                    long n = si3.n(messageFwdHeader.from_id);
                    if (n >= 0) {
                        this.Ba = s1.X1(Long.valueOf(n));
                        return;
                    } else {
                        this.Ca = s1.M0(Long.valueOf(-n));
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
                                this.Ba = s1.X1(Long.valueOf(peer2.user_id));
                                return;
                            }
                        }
                        this.Ba = s1.X1(Long.valueOf(j));
                        return;
                    } else if (peer.channel_id != 0) {
                        if (this.T5.l4()) {
                            TLRPC.Peer peer3 = messageFwdHeader.from_id;
                            if (peer3 instanceof TLRPC.TL_peerUser) {
                                this.Ba = s1.X1(Long.valueOf(peer3.user_id));
                                return;
                            }
                        }
                        this.Ca = s1.M0(Long.valueOf(messageFwdHeader.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = peer.chat_id;
                        if (j2 != 0) {
                            TLRPC.Peer peer4 = messageFwdHeader.from_id;
                            if (peer4 instanceof TLRPC.TL_peerUser) {
                                this.Ba = s1.X1(Long.valueOf(peer4.user_id));
                                return;
                            } else {
                                this.Ca = s1.M0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || db7.B0(this.T5.k) == e)) {
                    this.Ba = s1.X1(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || db7.B0(this.T5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.Ba = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || db7.B0(this.T5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.Ba = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long B0 = db7.B0(this.T5.k);
                long a1 = this.T5.a1();
                TLRPC.Chat chat2 = null;
                if (si3.y(a1)) {
                    chat = s1.M0(Long.valueOf(-a1));
                } else {
                    chat = null;
                }
                if (si3.y(B0)) {
                    chat2 = s1.M0(Long.valueOf(-B0));
                }
                if (si3.B(db7.B0(this.T5.k))) {
                    if (this.T5.Q3()) {
                        this.Ba = ilc.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat a12 = s1.a1(Integer.valueOf((int) (db7.B0(this.T5.k) & 4294967295L)));
                    if (a12 != null) {
                        this.Ba = s1.X1(Long.valueOf(a12.user_id));
                    }
                } else if (si3.D(a1) && (!this.T5.k.post || (chat != null && chat.signature_profiles))) {
                    this.Ba = s1.X1(Long.valueOf(a1));
                } else if (this.T5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.Ca = chat2;
                } else if (si3.y(a1)) {
                    this.Ca = chat;
                } else {
                    TLRPC.Message message = this.T5.k;
                    if (message.post) {
                        this.Ca = s1.M0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
    }

    public final void Z(boolean z) {
        db7 db7Var;
        boolean z2;
        db7 db7Var2;
        byte[] bArr;
        ee2 ee2Var = this.x2;
        if (ee2Var != null && ee2Var.k != null && (db7Var = this.T5) != null && db7Var.U3()) {
            TLRPC.MessageMedia n1 = db7.n1(this.T5);
            boolean z3 = false;
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) n1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            xq8 xq8Var = this.x2.k;
            if (z2) {
                tga B = tga.B(this.d6);
                if (this.T5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + db7Var2.E1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            on0 on0Var = xq8Var.f;
            if (on0Var.f != z3) {
                on0Var.a(z3, z);
            }
        }
    }

    public final void Z0(Canvas canvas, td2 td2Var, int i, boolean z) {
        qh6 qh6Var;
        qh6 qh6Var2;
        qh6 qh6Var3;
        if (!z) {
            if (td2Var.n && (qh6Var3 = td2Var.m) != null) {
                qh6Var3.a();
            }
        } else if (!td2Var.n && (qh6Var = td2Var.m) != null) {
            qh6Var.c = -1L;
            qh6Var.b = -1L;
        }
        td2Var.n = z;
        float[] fArr = td2Var.o;
        RectF rectF = td2Var.d;
        if (!z && ((qh6Var2 = td2Var.m) == null || !qh6Var2.d())) {
            qh6 qh6Var4 = td2Var.m;
            if (qh6Var4 != null) {
                qh6Var4.b = -1L;
                return;
            }
            return;
        }
        qh6 qh6Var5 = td2Var.m;
        if (qh6Var5 == null) {
            qh6Var5 = new qh6();
            td2Var.m = qh6Var5;
            qh6Var5.D = true;
            qh6Var5.t = 3.5f;
            qh6Var5.u = 0.5f;
        }
        qh6Var5.h(gyb.p1(0.1f, i), gyb.p1(0.3f, i), gyb.p1(0.3f, i), gyb.p1(1.25f, i));
        Arrays.fill(fArr, bm.M(6.0f));
        RectF rectF2 = bm.P;
        rectF2.set(rectF.left - bm.M(6.0f), rectF.top - bm.M(4.0f), rectF.right + bm.M(6.0f), rectF.bottom + bm.M(4.0f));
        td2Var.m.f(rectF2);
        td2Var.m.j(fArr);
        td2Var.m.x.setStrokeWidth(bm.M(1.0f));
        td2Var.m.draw(canvas);
        invalidate();
    }

    public Paint Z1(float f, int i) {
        return this.N.b(f, i);
    }

    public eza Z2() {
        return eza.e(this);
    }

    public final void Z3() {
        Window window;
        if (this.Fb == null) {
            Activity X = bm.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                d64 d64Var = new d64(window, new ff1(this, (byte) 23));
                this.Fb = d64Var;
                if (this.O0) {
                    d64Var.a();
                }
            }
        }
        d64 d64Var2 = this.Fb;
        if (d64Var2 != null) {
            d64Var2.i();
        }
    }

    @Override
    public final boolean a() {
        ya7 ya7Var = this.K;
        if ((ya7Var == null || !ya7Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean a0(MotionEvent motionEvent) {
        td2 td2Var;
        td2 td2Var2;
        td2 td2Var3;
        td2 td2Var4;
        sd2 sd2Var;
        int i;
        yd2 yd2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.Dc && !this.Ec) {
            if (this.V7 != null && (sd2Var = this.kb) != null && sd2Var.k0()) {
                float x = motionEvent.getX();
                float O1 = O1(motionEvent);
                boolean T5 = this.T5.T5();
                int i2 = this.Z7;
                if (T5) {
                    i = Math.max(this.c8, this.e8) + i2;
                } else {
                    i = this.T6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.Z7 && x <= i) {
                        float f = this.a8;
                        if (O1 >= f && O1 <= f + this.b8) {
                            this.j8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.n8 = x;
                            this.o8 = getY() + O1;
                            zv9 zv9Var = this.cb;
                            if (zv9Var != null) {
                                zv9Var.setHotspot(x, O1);
                                this.k8 = false;
                                this.l8 = true;
                                postDelayed(new id2(this, (byte) 3), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            e61 e61Var = this.Xa;
                            if (e61Var != null) {
                                e61Var.c(true);
                                this.ab = x;
                                this.bb = O1;
                            }
                            v();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.j8) {
                            n();
                            this.j8 = false;
                            zv9 zv9Var2 = this.cb;
                            if (zv9Var2 != null) {
                                if (!this.k8) {
                                    zv9Var2.setState(new int[]{16842919, 16842910});
                                    post(new id2(this, (byte) 4));
                                } else {
                                    zv9Var2.setState(new int[0]);
                                }
                                this.k8 = false;
                                this.l8 = false;
                                invalidate();
                            }
                            e61 e61Var2 = this.Xa;
                            if (e61Var2 != null) {
                                e61Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Pa;
                            sd2 sd2Var2 = this.kb;
                            if (z) {
                                if (sd2Var2 != null) {
                                    TLRPC.Chat chat = this.Ma;
                                    if (chat != null) {
                                        sd2Var2.h2(this, chat, this.T5.k.fwd_from.channel_post, this.h1, this.i1, false);
                                        yd2Var = this;
                                    } else {
                                        yd2Var = this;
                                        TLRPC.User user = yd2Var.Ka;
                                        if (user != null) {
                                            sd2Var2.d0(yd2Var, user, yd2Var.h1, yd2Var.i1);
                                        } else if (yd2Var.Na != null) {
                                            sd2Var2.f1(yd2Var);
                                        }
                                    }
                                }
                            } else {
                                yd2Var = this;
                                if (sd2Var2 != null && (yd2Var.T5.D2() || yd2Var.T5.g4() || yd2Var.R7 || ((message = yd2Var.T5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    yd2Var.kb.N(yd2Var, yd2Var.T5.O1(), x, O1, false);
                                }
                            }
                        }
                    } else {
                        yd2Var = this;
                        if (motionEvent.getAction() == 3) {
                            yd2Var.j8 = false;
                            yd2Var.k8 = false;
                            zv9 zv9Var3 = yd2Var.cb;
                            if (zv9Var3 != null) {
                                zv9Var3.setState(new int[0]);
                            }
                            yd2Var.invalidate();
                            e61 e61Var3 = yd2Var.Xa;
                            if (e61Var3 != null) {
                                e61Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= yd2Var.Z7 && x <= i) {
                                float f2 = yd2Var.a8;
                                if (O1 >= f2 && O1 <= f2 + yd2Var.b8) {
                                    if (yd2Var.cb != null && yd2Var.l8) {
                                        if (Math.sqrt(Math.pow((yd2Var.getY() + O1) - yd2Var.o8, 2.0d) + Math.pow(x - yd2Var.n8, 2.0d)) > 0.75d) {
                                            yd2Var.l8 = false;
                                        }
                                    }
                                }
                            }
                            yd2Var.j8 = false;
                            yd2Var.k8 = false;
                            yd2Var.l8 = false;
                            zv9 zv9Var4 = yd2Var.cb;
                            if (zv9Var4 != null) {
                                zv9Var4.setState(new int[0]);
                            }
                            yd2Var.invalidate();
                            e61 e61Var4 = yd2Var.Xa;
                            if (e61Var4 != null) {
                                e61Var4.c(false);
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
            float O12 = O1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.kb != null) {
                    if (this.Dc && (td2Var4 = this.Bc) != null && F2(td2Var4, x2, O12)) {
                        td2Var2 = this.Bc;
                    } else if (this.Ec && (td2Var3 = this.Cc) != null && F2(td2Var3, x2, O12)) {
                        td2Var2 = this.Cc;
                    } else {
                        td2Var2 = null;
                    }
                    if (td2Var2 != null && (td2Var2.a || this.kb.k0())) {
                        this.Gc = td2Var2;
                        td2Var2.e.c(true);
                        zv9 zv9Var5 = td2Var2.k;
                        if (zv9Var5 != null) {
                            zv9Var5.setHotspot(x2, O12);
                            td2Var2.k.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        v();
                        return true;
                    }
                }
            } else if (action == 1) {
                td2 td2Var5 = this.Gc;
                if (td2Var5 != null) {
                    n();
                    i3();
                    playSoundEffect(0);
                    if (td2Var5.a) {
                        TLRPC.Chat chat2 = this.Ma;
                        if (chat2 != null) {
                            this.kb.h2(this, chat2, this.T5.k.fwd_from.channel_post, this.h1, this.i1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Ka;
                        sd2 sd2Var3 = this.kb;
                        if (user2 != null) {
                            sd2Var3.d0(this, user2, this.h1, this.i1);
                            return true;
                        }
                        sd2Var3.f1(this);
                        return true;
                    }
                    this.kb.N(this, this.T5.O1(), x2, O12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    i3();
                } else if (action == 2 && (td2Var = this.Gc) != null && !F2(td2Var, x2, O12)) {
                    n();
                    i3();
                }
                if (this.Gc != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a1(Canvas canvas, float f) {
        bb7 bb7Var;
        be9 be9Var;
        Paint paint;
        td2 td2Var;
        td2 td2Var2;
        if (v2() && this.T5 != null && f > 0.0f) {
            if (this.ae == null) {
                this.ae = new Paint(1);
            }
            float compactLeft = getCompactLeft();
            ArrayList arrayList = this.T5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                compactLeft = Math.max(compactLeft, this.o0 + this.T5.v2);
            }
            if (this.p3 != null) {
                compactLeft = Math.max(compactLeft, this.v3 + bb7Var.c);
            }
            if (this.O1) {
                hm hmVar = this.U0;
                if (hmVar.R0) {
                    compactLeft = Math.max(compactLeft, hmVar.w());
                }
            }
            if (this.B9 && this.m9 != null) {
                compactLeft = Math.max(compactLeft, getCompactLeft() + this.w9);
            }
            if (this.Dc && (td2Var2 = this.Bc) != null) {
                compactLeft = Math.max(compactLeft, td2Var2.d.right);
            }
            if (this.Ec && (td2Var = this.Cc) != null) {
                compactLeft = Math.max(compactLeft, td2Var.d.right);
            }
            if (!this.O.p) {
                compactLeft = Math.max(compactLeft, be9Var.b + be9Var.o);
            }
            if (this.T5.D != 0 && !this.O1) {
                compactLeft = Math.max(compactLeft, getBackgroundDrawableRight() - bm.M(10.0f));
            }
            if (this.R9 != null) {
                compactLeft = Math.max(compactLeft, this.U9 + this.S9);
            }
            float M = bm.M(8.0f);
            RectF rectF = bm.P;
            rectF.set(M, bm.M(2.0f) + getPaddingTop(), Math.min(compactLeft + M, getMeasuredWidth() - M), getMeasuredHeight() - bm.M(2.0f));
            this.ae.setColor(gyb.u0(gyb.oa, this.ic));
            this.ae.setAlpha((int) (paint.getAlpha() * f));
            float M2 = bm.M(joa.U0);
            canvas.drawRoundRect(rectF, M2, M2, this.ae);
        }
    }

    public final int a2(int i) {
        return gyb.u0(i, this.ic);
    }

    public final void a3(db7 db7Var) {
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
        ya7 ya7Var;
        TLRPC.Chat M0;
        db7 primaryMessageObject = getPrimaryMessageObject();
        long a1 = db7Var.a1();
        boolean z5 = db7Var.r1;
        int i4 = this.d6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User X12 = oj7.s1(db7Var.K1).X1(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (X12 == null) {
                    replace = null;
                } else {
                    replace = wlc.r(X12);
                }
            } else {
                TLRPC.Message message2 = db7Var.k;
                if (message2.post_author != null) {
                    if (this.n6 && db7Var.a1() == db7.B0(db7Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = db7Var.k.post_author.replace("\n", "");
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
                                replace = ki6.M0(2131748941, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", ki6.D0().B0().format(date), ki6.D0().o0().format(date));
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + ki6.M0(2131748941, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!db7Var.Q3() && a1 > 0 && db7Var.k.post && (X1 = oj7.s1(i4).X1(Long.valueOf(a1))) != null) {
                        replace = by2.m(0, X1.first_name, X1.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (db7.B0(db7Var.k) < j && (M0 = oj7.s1(i4).M0(Long.valueOf(-db7.B0(db7Var.k)))) != null && M0.signature_profiles && (db7Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.T5.r3()) {
            oj7.s1(i4).X1(Long.valueOf(a1));
        }
        boolean y2 = db7Var.y2();
        if (!db7Var.r1 && !db7Var.k.edit_hide) {
            if (this.L != null && (ya7Var = this.K) != null && !ya7Var.d.isEmpty()) {
                this.Bb = false;
                y2 = ((db7) this.K.d.get(0)).y2();
                if (!((db7) this.K.d.get(0)).k.edit_hide) {
                    int size = this.K.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        db7 db7Var2 = (db7) this.K.d.get(i6);
                        if ((db7Var2.k.flags & 32768) != 0 || db7Var2.a3()) {
                            this.Bb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((db7Var.k.flags & 32768) == 0 && !db7Var.a3()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.Bb = z4;
            }
        } else {
            this.Bb = false;
        }
        db7 db7Var3 = this.T5;
        boolean z6 = this.Bb;
        ya7 ya7Var2 = this.K;
        if (ya7Var2 != null) {
            ArrayList arrayList = ya7Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                db7 db7Var4 = (db7) arrayList.get(i7);
                if (db7Var4 != null && (message = db7Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = db7Var.k.edit_date;
        }
        String S3 = S3(db7Var3, db7Var, z6, i);
        if (this.T5.k.video_processing_pending) {
            S3 = ki6.a0(null, null, 2131745486, S3);
        }
        if (replace != null) {
            TLRPC.Message message3 = db7Var.k;
            if (message3.via_business_bot_id != j) {
                this.W9 = jo4.o(S3, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.W9 = o40.j(" ", S3);
                } else {
                    this.W9 = o40.j(", ", S3);
                }
            }
        } else {
            this.W9 = S3;
        }
        TLRPC.MessageMedia o1 = db7.o1(this.T5.k);
        if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null) {
            TLRPC.MessageMedia o12 = db7.o1(this.T5.k);
            if ((o12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", m9b.L0(j5), "  ", this.W9);
            this.W9 = concat;
            this.W9 = m9b.T0(concat, 0.55f, bm.M(-0.33f), 1.05f);
        }
        if (db7.B0(this.T5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            CharSequence concat2 = TextUtils.concat("⭐️", bm.p0((int) j2, 0), "  ", this.W9);
            this.W9 = concat2;
            this.W9 = m9b.Z0(false, concat2, 0.8f, null, bm.M(-0.33f), 0.94f);
        }
        TLRPC.Message message4 = this.T5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.W9 = TextUtils.concat(ki6.M0(2131748212, null), ", ", this.W9);
            } else if (i3 == 15724800) {
                this.W9 = TextUtils.concat(ki6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.W9);
            } else if (i3 == 7862400) {
                this.W9 = TextUtils.concat(ki6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.W9);
            } else if (i3 == 2592000) {
                this.W9 = TextUtils.concat(ki6.M0(2131748228, null), ", ", this.W9);
            } else if (i3 == 1209600) {
                this.W9 = TextUtils.concat(ki6.M0(2131748244, null), ", ", this.W9);
            } else if (i3 == 604800) {
                this.W9 = TextUtils.concat(ki6.M0(2131748213, null), ", ", this.W9);
            } else if (i3 == 86400) {
                this.W9 = TextUtils.concat(ki6.M0(2131748243, null), ", ", this.W9);
            } else {
                this.W9 = TextUtils.concat(ki6.a0(null, null, 2131748214, Integer.valueOf(i3)), ", ", this.W9);
            }
        }
        TextPaint textPaint = gyb.N2;
        CharSequence charSequence2 = this.W9;
        if (charSequence2 == null) {
            length = 0;
        } else {
            length = charSequence2.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence2, 0, length));
        this.S9 = ceil;
        this.T9 = ceil;
        db7 db7Var5 = this.T5;
        if ((db7Var5.r1 && db7Var5.k.date == 2147483646) || db7Var5.w1) {
            this.S9 = ceil - bm.M(8.0f);
        }
        sd2 sd2Var = this.kb;
        if (sd2Var != null && sd2Var.W() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = db7Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.xa = ki6.S(null, Math.max(1, message5.views));
            this.wa = (int) Math.ceil(gyb.N2.measureText(S2));
            this.S9 = (int) (this.wa + (((gyb.N2.getTextSize() - bm.M(2.0f)) * gyb.G3.getIntrinsicWidth()) / gyb.G3.getIntrinsicHeight()) + bm.M(10.0f) + this.S9);
        }
        if (db7Var.D == 20) {
            ki6 D0 = ki6.D0();
            TLRPC.MessageMedia messageMedia = db7Var.k.media;
            String a0 = ki6.a0(null, null, 2131747053, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.ra = a0;
            this.qa = (int) Math.ceil(gyb.p2.measureText(a0));
        }
        if (this.i6 && this.n6 && ((!this.r6 || this.p6) && y2)) {
            this.Aa = ki6.S(null, getRepliesCount());
            this.za = (int) Math.ceil(gyb.N2.measureText(S));
            this.S9 = (int) (this.za + (((gyb.N2.getTextSize() - bm.M(2.0f)) * gyb.K3.getIntrinsicWidth()) / gyb.K3.getIntrinsicHeight()) + bm.M(10.0f) + this.S9);
        } else {
            this.Aa = null;
        }
        if (this.t6) {
            this.S9 = ss9.v(3.0f, gyb.O3.getIntrinsicWidth(), this.S9);
        }
        if (db7Var.r1) {
            if (db7Var.o4()) {
                this.S9 = bm.M(18.0f) + this.S9;
            } else if (db7Var.p4() && db7Var.k.peer_id.channel_id != j && !db7Var.B4()) {
                this.S9 = bm.M(18.0f) + this.S9;
            }
        }
        if (this.T5.S5()) {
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
                sd2 sd2Var2 = this.kb;
                if (sd2Var2 != null && sd2Var2.m()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.m0 = new om(bm.M(14.0f), 23, this, z3);
            }
            if (this.k0 == this.T5.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.m0.g(ry3.g(effect.emoticon), z2);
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
            this.k0 = this.T5.f1();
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
            if (db7Var.Q3()) {
                if (db7Var.D == 5) {
                    M = bm.M(20.0f);
                } else {
                    M = bm.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = ry3.m(replace, gyb.N2.getFontMetricsInt(), false, null, 0);
            int ceil2 = (int) Math.ceil(gyb.N2.measureText(m, 0, m.length()));
            this.V9 = Math.min(ceil2, i9);
            if (ceil2 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, gyb.N2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (db7Var.k.via_business_bot_id != j) {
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

    public final void a4(db7 db7Var) {
        boolean z;
        boolean z2;
        String C;
        int i = 0;
        this.G8 = false;
        if (db7Var.D == 9 && this.M1 == 1 && !this.O1 && this.K == null && this.L == null) {
            TLRPC.Document F0 = db7Var.F0();
            int i2 = this.d6;
            ur3 ur3Var = sn8.a;
            if (!oj7.s1(i2).n4.E0.f && F0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(F0.mime_type) || ((C = xf4.C(F0)) != null && C.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = F0.size;
                    if (j > 0 && j <= 2097152 && !sn8.c.containsKey(Long.valueOf(F0.id))) {
                        if (this.F8 == null) {
                            this.F8 = new qn8();
                        }
                        this.M8 = this.g7 - bm.M(11.0f);
                        nn8 nn8Var = (nn8) sn8.b.get(Long.valueOf(F0.id));
                        if (nn8Var != null) {
                            try {
                                this.K8 = this.F8.f(nn8Var, this.M8);
                                z = true;
                            } catch (Throwable th) {
                                cg4.g(th, true);
                                long j2 = F0.id;
                                sn8.b.remove(Long.valueOf(j2));
                                sn8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.M8;
                            Paint paint = qn8.B;
                            this.K8 = Math.round((i3 * 7.0f) / 5.0f);
                            sn8.b(this.d6, db7Var, new kc2(this, db7Var, (byte) 3));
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
    public final void b(boolean z, boolean z2) {
        this.Qa = z;
        if (z) {
            this.Ra = z2;
        } else {
            this.Ra = false;
        }
    }

    public final boolean b0(MotionEvent motionEvent) {
        db7 db7Var = this.T5;
        if (db7Var == null || db7Var.y2 == null || db7Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
        motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
        gu9 gu9Var = this.T5.y2;
        sd2 sd2Var = this.kb;
        gu9Var.E = this;
        gu9Var.F = sd2Var;
        boolean L = gu9Var.L(motionEvent);
        motionEvent.offsetLocation(this.o0, topicSeparatorTopPadding);
        return L;
    }

    public final void b1(android.graphics.Canvas r56, boolean r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.b1(android.graphics.Canvas, boolean):void");
    }

    public final Drawable b2(String str) {
        Drawable drawable;
        cyb cybVar = this.ic;
        if (cybVar != null) {
            drawable = cybVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return gyb.P0(str);
    }

    public final float b3() {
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
            return bm.U1(f2, f, fe2Var.L1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public final void b4() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        jq8 jq8Var;
        jq8 jq8Var2;
        db7 db7Var = this.T5;
        if (db7Var != null) {
            pd2 pd2Var = this.hc;
            if (pd2Var != null && pd2Var.rewindCount != 0 && pd2Var.rewindByBackSeek) {
                db7Var.b0 = pd2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.T5.U3()) {
                ee2 ee2Var = this.x2;
                if (ee2Var != null && (jq8Var2 = ee2Var.m) != null) {
                    jq8Var2.p(true);
                }
                ee2 ee2Var2 = this.x2;
                if (ee2Var2 != null && (jq8Var = ee2Var2.n) != null) {
                    jq8Var.p(true);
                }
            }
            byte b = this.M1;
            nd2 nd2Var = this.G4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (nd2Var != null) {
                    nd2Var.a();
                }
                if (this.A3 != null) {
                    if (!PhotoViewer.N0(this.T5)) {
                        if (MediaController.y().w0 == this.T5) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                fn m = this.U0.m();
                if (m != null) {
                    db7 db7Var2 = this.T5;
                    int i2 = m.d[4] / 1000;
                    db7Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = db7Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !db7Var2.q5() && db7.N4(this.T5.k) && m.s()) {
                        this.kb.l0(this.T5);
                    }
                } else {
                    d3 = 0.0d;
                }
                if (d3 == 0.0d) {
                    d3 = this.T5.M0();
                }
                if (MediaController.y().H(this.T5)) {
                    d3 -= this.T5.b0 * d3;
                } else if (m != null) {
                    if (d3 != 0.0d) {
                        d3 = Math.max(0.0d, d3 - (m.o() / 1000));
                    }
                    if (this.kb != null && m.o() >= 3000) {
                        this.kb.D0();
                    }
                }
                if (this.P4 != d3) {
                    String h0 = bm.h0((int) d3, false, false);
                    this.F3 = (int) Math.ceil(gyb.w2.measureText(h0));
                    this.A3 = new StaticLayout(h0, gyb.w2, this.F3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.P4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Qb;
            y7a y7aVar = this.H4;
            if (z3) {
                if (this.F4) {
                    if (!y7aVar.f) {
                        y7aVar.f(true, this.T5.b0);
                    }
                } else {
                    if (!nd2Var.e) {
                        nd2Var.g(this.T5.b0);
                        nd2Var.q = this.T5.g0;
                    }
                    nd2Var.a();
                }
                TLRPC.Document F0 = this.T5.F0();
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
                long j = this.Jc;
                if (j >= 0) {
                    d2 = j;
                } else if (MediaController.y().H(this.T5)) {
                    d2 = Math.max(0.0d, d2 - this.T5.i0);
                }
                if (this.P4 != d2) {
                    this.P4 = d2;
                    String h02 = bm.h0((int) d2, true, false);
                    this.Q4 = (int) Math.ceil(gyb.N2.measureText(h02));
                    this.O4 = new StaticLayout(h02, gyb.N2, this.Q4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
                    if (!y7aVar.f) {
                        y7aVar.f(true, this.T5.b0);
                    }
                    z = true;
                } else {
                    if (!nd2Var.e) {
                        nd2Var.g(this.T5.b0);
                        nd2Var.q = this.T5.g0;
                    }
                    nd2Var.i(this.T5);
                    z = false;
                }
                byte b2 = this.M1;
                if (b2 == 5) {
                    z = true;
                }
                if (b2 == 3) {
                    long j2 = this.Jc;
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
                        this.Q4 = (int) Math.ceil(gyb.H2.measureText(h03));
                        this.O4 = new StaticLayout(h03, gyb.H2, this.Q4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double M0 = this.T5.M0();
                    if (MediaController.y().H(this.T5)) {
                        i = this.T5.i0;
                    }
                    double d5 = i;
                    if (this.P4 != d5) {
                        this.P4 = d5;
                        this.O4 = new StaticLayout(bm.l0(i, (int) M0), gyb.H2, (int) Math.ceil(gyb.H2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        sd2 sd2Var = this.kb;
        if (sd2Var != null) {
            sd2Var.o1(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(int i, MotionEvent motionEvent) {
        int i2;
        fza fzaVar;
        int i3;
        int i4;
        bb7 bb7Var;
        bb7 bb7Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        ya7 ya7Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.T5.B2() && (ya7Var = this.K) != null && !ya7Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof yd2) {
                        yd2 yd2Var = (yd2) childAt;
                        ya7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                        va7 currentPosition = yd2Var.getCurrentPosition();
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
                int O1 = (int) O1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                fe2 fe2Var = this.Ab;
                if (actionMasked == 0) {
                    int i11 = this.o0;
                    if (x >= i11 && O1 >= (i7 = this.u0)) {
                        db7 db7Var = this.T5;
                        if (x <= i11 + db7Var.v2 && O1 <= db7Var.a6(fe2Var) + i7) {
                            ArrayList arrayList = this.T5.B2;
                            for (int i12 = 0; i12 < arrayList.size() && ((ab7) arrayList.get(i12)).r(this.T5.B2, fe2Var) <= O1; i12++) {
                                ab7 ab7Var = (ab7) arrayList.get(i12);
                                if (ab7Var.n()) {
                                    i8 = (int) this.T5.x2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = ab7Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    fza fzaVar2 = (fza) obj;
                                    boolean z2 = z;
                                    if (fzaVar2.getBounds().contains((x - this.o0) + i8, (int) ((O1 - this.u0) - ab7Var.r(this.T5.B2, fe2Var)))) {
                                        this.R5 = fzaVar2;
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
                            float f3 = O1;
                            float f4 = this.w3;
                            if (f3 >= f4 && f <= f2 + bb7Var.c && f3 <= f4 + bb7Var.c(fe2Var)) {
                                ArrayList arrayList3 = this.p3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((ab7) arrayList3.get(i14)).r(this.p3.f, fe2Var) <= f3; i14++) {
                                    ab7 ab7Var2 = (ab7) arrayList3.get(i14);
                                    if (ab7Var2.n()) {
                                        i6 = (int) this.p3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = ab7Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        fza fzaVar3 = (fza) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (fzaVar3.getBounds().contains((int) ((f - this.v3) + i6), (int) ((f3 - this.w3) - ab7Var2.r(this.p3.f, fe2Var)))) {
                                            this.R5 = fzaVar3;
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
                            float f8 = O1;
                            float f9 = this.y5;
                            if (f8 > f9 && f6 <= f7 + bb7Var2.c && f8 <= f9 + bb7Var2.c(fe2Var)) {
                                ArrayList arrayList6 = this.t3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((ab7) arrayList6.get(i16)).r(this.t3.f, fe2Var) <= f8; i16++) {
                                    ab7 ab7Var3 = (ab7) arrayList6.get(i16);
                                    if (ab7Var3.n()) {
                                        i5 = (int) this.t3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = ab7Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        fza fzaVar4 = (fza) obj3;
                                        if (fzaVar4.getBounds().contains((int) ((f6 - this.x5) + i5), (int) ((f8 - this.y5) - ab7Var3.r(this.t3.f, fe2Var)))) {
                                            this.R5 = fzaVar4;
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
                    bb7 bb7Var3 = this.t3;
                    if (bb7Var3 != null) {
                        ArrayList arrayList8 = bb7Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            ab7 ab7Var4 = (ab7) obj4;
                            ArrayList arrayList9 = ab7Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((fza) obj5).getBounds();
                                this.nc.addRect(bounds.left, ab7Var4.r(this.t3.f, fe2Var) + bounds.top, bounds.right, ab7Var4.r(this.t3.f, fe2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    bb7 bb7Var4 = this.p3;
                    if (bb7Var4 != null) {
                        ArrayList arrayList10 = bb7Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            ab7 ab7Var5 = (ab7) obj6;
                            ArrayList arrayList11 = ab7Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((fza) obj7).getBounds();
                                this.nc.addRect(bounds2.left, ab7Var5.r(this.p3.f, fe2Var) + bounds2.top, bounds2.right, ab7Var5.r(this.p3.f, fe2Var) + bounds2.bottom, Path.Direction.CW);
                            }
                        }
                    } else {
                        ArrayList arrayList12 = this.T5.B2;
                        if (arrayList12 != null) {
                            int size8 = arrayList12.size();
                            int i22 = 0;
                            while (i22 < size8) {
                                Object obj8 = arrayList12.get(i22);
                                i22++;
                                ab7 ab7Var6 = (ab7) obj8;
                                ArrayList arrayList13 = ab7Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((fza) obj9).getBounds();
                                    this.nc.addRect(bounds3.left, ab7Var6.r(this.T5.B2, fe2Var) + bounds3.top, bounds3.right, ab7Var6.r(this.T5.B2, fe2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.nc;
                    RectF rectF = this.f4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.S5 = true;
                    this.R5.q = new id2(this, (byte) 9);
                    bb7 bb7Var5 = this.t3;
                    if (bb7Var5 != null) {
                        ArrayList arrayList14 = bb7Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            ab7 ab7Var7 = (ab7) obj10;
                            if (ab7Var7.n()) {
                                i4 = (int) this.t3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = ab7Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((fza) obj11).j((x - this.x5) + i4, (O1 - ab7Var7.r(this.t3.f, fe2Var)) - this.y5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    bb7 bb7Var6 = this.p3;
                    if (bb7Var6 != null) {
                        ArrayList arrayList16 = bb7Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            ab7 ab7Var8 = (ab7) obj12;
                            if (ab7Var8.n()) {
                                i3 = (int) this.p3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = ab7Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((fza) obj13).j((x - this.v3) + i3, (O1 - ab7Var8.r(this.p3.f, fe2Var)) - this.w3, sqrt, false);
                                x = x;
                            }
                        }
                    } else {
                        ArrayList arrayList18 = this.T5.B2;
                        if (arrayList18 != null) {
                            int size14 = arrayList18.size();
                            int i28 = 0;
                            while (i28 < size14) {
                                Object obj14 = arrayList18.get(i28);
                                i28++;
                                ab7 ab7Var9 = (ab7) obj14;
                                if (ab7Var9.n()) {
                                    i2 = (int) this.T5.x2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = ab7Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((fza) obj15).j((x - this.o0) + i2, (O1 - ab7Var9.r(this.T5.B2, fe2Var)) - this.u0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof gg9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof yd2) {
                                yd2 yd2Var2 = (yd2) childAt2;
                                ArrayList arrayList20 = yd2Var2.lc;
                                if (yd2Var2.getMessageObject() != null && yd2Var2.getMessageObject().O1() == getMessageObject().f1() && !arrayList20.isEmpty()) {
                                    ((fza) arrayList20.get(0)).q = new kc2(this, yd2Var2, (byte) 5);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((fza) obj16).j(fzaVar.getBounds().centerX(), fzaVar.getBounds().centerY(), sqrt, false);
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

    public final void c1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.c1(android.graphics.Canvas):void");
    }

    public final Paint c2(String str) {
        Paint paint;
        cyb cybVar = this.ic;
        if (cybVar != null) {
            paint = cybVar.c(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return gyb.U0(str);
    }

    public final boolean c3(int i) {
        if ((this.M6 & i) != 0) {
            return true;
        }
        return false;
    }

    public final void c4() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.S0) {
            return;
        }
        boolean z4 = true;
        if ((!this.A6 && !this.z6 && !isPressed()) || (this.O1 && this.U0.B())) {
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

    @Override
    public final void computeScroll() {
        super.computeScroll();
        yk1 yk1Var = this.s;
        if (yk1Var != null) {
            yk1Var.b();
        }
    }

    @Override
    public final void d(RectF rectF) {
        RectF rectF2 = this.Wd;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final boolean d0(MotionEvent motionEvent) {
        int[] spokenWords = getSpokenWords();
        if (spokenWords != null && this.p3 != null && !this.n1 && !R3()) {
            float x = motionEvent.getX();
            float O1 = O1(motionEvent);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        this.xc = -1;
                        return false;
                    }
                    if (this.xc >= 0) {
                        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                        if (Math.abs(x - this.yc) > scaledTouchSlop || Math.abs(O1 - this.zc) > scaledTouchSlop) {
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
                    if (H1(spokenWords, x, O1) == i) {
                        playSoundEffect(0);
                        db7 db7Var = this.T5;
                        if (db7Var != null) {
                            long j = spokenWords[i + 2];
                            MediaController y = MediaController.y();
                            if (y.H(db7Var)) {
                                y.g0(db7Var, j);
                            } else if (this.R3 == 0) {
                                long j2 = db7Var.f0;
                                if (j2 <= 0) {
                                    j2 = (long) (db7Var.M0() * 1000.0d);
                                }
                                if (j2 > 0) {
                                    db7Var.c0 = Utilities.l(((float) j) / ((float) j2));
                                }
                                D0(false);
                            }
                            invalidate();
                            return true;
                        }
                    }
                    return true;
                }
                return false;
            }
            int H1 = H1(spokenWords, x, O1);
            this.xc = H1;
            this.yc = x;
            this.zc = O1;
            if (H1 < 0) {
                return false;
            }
            return true;
        }
        this.xc = -1;
        return false;
    }

    public final void d1(Canvas canvas, float f) {
        if (!this.T5.s4() && !this.T5.I4() && !this.R1 && !this.T1 && !this.U1) {
            return;
        }
        E1().a(canvas, f);
    }

    public final float d2(float f) {
        float f2;
        float f3;
        if (y2() && this.R9 != null) {
            return getCompactNameTimeY();
        }
        if (N3() && this.M1 != 7) {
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
        if (z && !v2()) {
            if (this.J) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.O.i(fe2Var.L1) + bm.M(f3));
        }
        ya7 ya7Var = this.K;
        if (ya7Var != null) {
            xa7 xa7Var = ya7Var.m;
            float f4 = M + xa7Var.h;
            if (xa7Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (fe2Var.j0 - fe2Var.k0) + M;
    }

    public final boolean d3() {
        db7 db7Var;
        if (!v2()) {
            if (!this.i6 || this.l6 || ((this.K6 && !this.o6) || (db7Var = this.T5) == null || db7Var.Q3() || !this.T5.o5())) {
                db7 db7Var2 = this.T5;
                if (db7Var2 == null || db7.B0(db7Var2.k) != 489000) {
                    db7 db7Var3 = this.T5;
                    if (db7Var3 != null) {
                        if (db7Var3.l2 || db7Var3.k.guestchat_via_from != null) {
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

    public final void d4() {
        db7 db7Var;
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        if (!this.T5.S5()) {
            return;
        }
        be9 be9Var = this.O;
        if (!be9Var.p) {
            va7 va7Var = this.L;
            if (va7Var != null) {
                int i4 = va7Var.l;
                if ((i4 & 8) == 0 || (i4 & 1) == 0) {
                    return;
                }
            }
            db7 db7Var2 = this.T5;
            int i5 = 0;
            if (db7Var2.D != 19 && !db7Var2.I2() && !this.T5.O2()) {
                float f3 = 11.0f;
                if (this.T5.Q3()) {
                    be9Var.b = bm.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Qb) {
                    int M = bm.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.J) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    int M2 = bm.M(bm.X1(getVideoTranscriptionProgress(), 0, i3)) + M;
                    be9Var.b = M2;
                    be9Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * bm.M(9.0f)));
                } else {
                    int M3 = bm.M((this.F6 || !this.J) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    be9Var.b = M3;
                    if (this.F6) {
                        be9Var.b = M3 - bm.M(9.0f);
                    }
                }
            } else if (this.T5.Q3()) {
                be9Var.b = (getMeasuredWidth() - be9Var.o) - bm.M(16.0f);
            } else {
                be9Var.b = getCurrentBackgroundLeft();
            }
            if (v2()) {
                float compactLeft = getCompactLeft();
                if (u2()) {
                    f2 = this.ce;
                } else if (this.K != null && this.L != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                be9Var.b = (int) (compactLeft - f2);
            }
            if (!this.T5.Q3() && this.L != null && !v2()) {
                float f4 = be9Var.b;
                if (d3()) {
                    i2 = 48;
                } else {
                    i2 = 0;
                }
                be9Var.b = (int) (f4 - (bm.M(64 - i2) * this.e7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - bm.M(10.0f)) - be9Var.m;
            be9Var.c = backgroundDrawableBottom;
            if (this.C7) {
                if (v2()) {
                    i5 = getCommentButtonHeight();
                } else {
                    if (this.T5.D == 29 && g2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i5 = bm.M(f);
                }
            }
            int i6 = backgroundDrawableBottom - i5;
            be9Var.c = i6;
            if (this.h7 && (!this.K9 || !this.R1 || this.M1 != 3)) {
                be9Var.c = i6 - bm.M(16.0f);
            }
            if (this.T5.D != 9 && !S2() && this.p3 != null && (((i = (db7Var = this.T5).D) != 2 && i != 17 && (!db7Var.P3() || !this.K9 || this.O1)) || ((this.L != null && this.K != null) || this.T5.D == 29))) {
                be9Var.c -= bm.M(14.0f);
            }
            be9Var.c += be9Var.k;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        db7 db7Var;
        if (i == uv7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == uv7.n1) {
            setSpoilersSuppressed(true);
        } else if (i == uv7.G0) {
            TLRPC.User user = this.Ba;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.T5);
            }
        } else if (i == uv7.n4) {
            invalidate();
        } else if (i == uv7.Z2 && (db7Var = this.T5) != null) {
            TLRPC.MessageMedia messageMedia = db7Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                B3(db7Var, this.K, this.F, this.E, this.G, false);
            }
        }
    }

    @Override
    public final void e(Canvas canvas, float f) {
        if (this.Wd == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.Xd.rewind();
        this.Xd.addRoundRect(this.Wd, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.Xd);
        if (K0()) {
            canvas.save();
            canvas.translate(0.0f, getPaddingTop());
            L0(canvas, true, false);
            canvas.restore();
        }
        draw(canvas);
        canvas.restore();
    }

    public final void e0() {
        byte b;
        db7 db7Var = this.T5;
        if (db7Var != null) {
            TLRPC.MessageMedia o1 = db7.o1(db7Var.k);
            if ((o1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) o1).game_outcome != null && !this.R) {
                Drawable t = this.U0.t();
                if (t instanceof fb9) {
                    fb9 fb9Var = (fb9) t;
                    if ((fb9Var.n0 != null || fb9Var.Z0) && !this.R && (b = fb9Var.K) != 1 && b == 2) {
                        if (!fb9Var.Y0) {
                            float p = fb9Var.p();
                            if (fb9Var.V0 != null) {
                                p = fb9Var.b0 / fb9Var.b1;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.R = true;
                        sd2 sd2Var = this.kb;
                        if (sd2Var != null) {
                            sd2Var.D1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void e1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.e1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final int e2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.T4;
            if (i2 < arrayList.size()) {
                TLRPC.TodoItem todoItem = ((xd2) arrayList.get(i2)).t;
                if (todoItem != null && todoItem.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void e3(Canvas canvas) {
        ud1 ud1Var = this.N6;
        if (ud1Var != null && this.R9 != null) {
            ((RectF) ud1Var.e).set(-bm.M(4.0f), -bm.M(4.0f), bm.M(4.0f) + this.S9, bm.M(6.0f) + this.R9.getHeight());
            ud1 ud1Var2 = this.N6;
            Matrix matrix = (Matrix) ud1Var2.g;
            canvas.getMatrix(matrix);
            matrix.mapRect((RectF) ud1Var2.e);
        }
    }

    public final void e4(db7 db7Var) {
        String str;
        CharSequence concat;
        int i;
        if (db7Var != null && db7Var.q5()) {
            int i2 = 0;
            if (!db7Var.m4()) {
                concat = null;
            } else {
                TLRPC.Message message = db7Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (db7Var.Z2 == null) {
                        db7Var.Z2 = new SpannableString("v");
                        ip2 ip2Var = new ip2(2131231988, 0);
                        ip2Var.r = -bm.M(3.0f);
                        ip2Var.F = bm.M(13.0f);
                        SpannableString spannableString = db7Var.Z2;
                        spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(db7Var.Z2, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(db7Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = ds1.q(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (db7Var.a3 == null) {
                        db7Var.a3 = new SpannableString("p");
                        ip2 ip2Var2 = new ip2(2131232575, 0);
                        ip2Var2.r = bm.M(1.0f);
                        ip2Var2.F = bm.M(13.0f);
                        SpannableString spannableString2 = db7Var.a3;
                        spannableString2.setSpan(ip2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(db7Var.a3, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(gyb.w2.measureText((String) charSequence));
                    this.F3 = ceil;
                    this.A3 = new StaticLayout(TextUtils.ellipsize(charSequence, gyb.w2, ceil, TextUtils.TruncateAt.END), gyb.w2, this.F3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = gyb.x2;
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
    public final void f(float f) {
        db7 db7Var = this.T5;
        if (db7Var == null) {
            return;
        }
        db7Var.b0 = f;
        MediaController.y().f0(this.T5, f);
        b4();
    }

    public final boolean f0(MotionEvent motionEvent) {
        if (!this.x8 || this.B8 == null || this.Za == null || this.kb == null) {
            return false;
        }
        float x = motionEvent.getX();
        float O1 = O1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.fb;
        if (action == 0) {
            if (rectF.contains(x, O1)) {
                this.Za.c(true);
                zv9 zv9Var = this.A8;
                if (zv9Var != null) {
                    zv9Var.setHotspot(x, O1);
                    this.A8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.Za.i && !rectF.contains(x, O1)) {
                this.Za.c(false);
                zv9 zv9Var2 = this.A8;
                if (zv9Var2 != null) {
                    zv9Var2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.Za.i) {
                this.kb.K(this);
            }
            this.Za.c(false);
            zv9 zv9Var3 = this.A8;
            if (zv9Var3 != null) {
                zv9Var3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.Za.c(false);
            zv9 zv9Var4 = this.A8;
            if (zv9Var4 != null) {
                zv9Var4.setState(new int[0]);
            }
        }
        return this.Za.i;
    }

    public final void f1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        db7 db7Var = this.T5;
        if (db7Var != null && !db7Var.s4()) {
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
                ca7 ca7Var = this.Q6;
                if (ca7Var != null) {
                    Rect bounds = ca7Var.getBounds();
                    if (this.T5.Q3() && !this.F6 && !this.F) {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(10.0f), bounds.bottom - bm.M(4.0f));
                    } else {
                        canvas.clipRect(bm.M(4.0f) + bounds.left, bm.M(4.0f) + bounds.top, bounds.right - bm.M(4.0f), bounds.bottom - bm.M(4.0f));
                    }
                }
                jp7 jp7Var = this.Uc;
                if (jp7Var != null && jp7Var.h) {
                    db7 db7Var2 = this.T5;
                    e1(this.o0, f, canvas, db7Var2.B2, db7Var2.x2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    e1(this.o0, f, canvas, fe2Var.I0, fe2Var.O0, false, 1.0f - fe2Var.L1, true, false, false, false);
                    db7 db7Var3 = this.T5;
                    e1(this.o0, f, canvas, db7Var3.B2, db7Var3.x2, true, fe2Var.L1, true, false, false, false);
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
                    float z2 = jo4.z(1.0f, fe2Var.L1, this.T5.a6(fe2Var) * i2, f3);
                    float f6 = fe2Var.o2;
                    if (this.v1) {
                        i3 = 1;
                    }
                    f2 = z2;
                    f = f6 - ((this.T5.a6(fe2Var) * i3) * fe2Var.L1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(this.Q6.getBounds());
                if (this.T5.Q3() && !this.F6 && !this.F) {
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
                canvas.clipRect(f7, f8, M, this.T5.a6(fe2Var) + f8 + bm.M(4.0f));
                db7 db7Var4 = this.T5;
                e1(this.o0, f, canvas, db7Var4.B2, db7Var4.x2, false, 1.0f - fe2Var.L1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.Q6.getBounds());
                if (this.T5.Q3() && !this.F6 && !this.F) {
                    rectF.left += bm.M(4.0f);
                    M2 = rectF.right - bm.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += bm.M(4.0f);
                    M2 = rectF.right - bm.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.u0, M2, bm.M(4.0f) + this.T5.a6(fe2Var) + i);
                db7 db7Var5 = this.T5;
                e1(this.o0, f2, canvas, db7Var5.B2, db7Var5.x2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            db7 db7Var6 = this.T5;
            e1(this.o0, f, canvas, db7Var6.B2, db7Var6.x2, true, 1.0f, true, false, false, false);
        }
    }

    public final int f2(int i) {
        if (v2() && this.M1 == 3 && getMeasuredWidth() != 0) {
            return bm.M(77.0f) + (getCompactRight() - i);
        }
        return Integer.MAX_VALUE;
    }

    public final yc6 f3() {
        yc6 yc6Var;
        ArrayList arrayList = this.z4;
        if (!arrayList.isEmpty()) {
            yc6Var = (yc6) arrayList.get(0);
            arrayList.remove(0);
        } else {
            yc6Var = new yc6(true);
        }
        yc6Var.reset();
        this.A4.add(yc6Var);
        return yc6Var;
    }

    public final void f4() {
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
        int f2 = f2(this.J4);
        fe2 fe2Var = this.Ab;
        boolean z = fe2Var.x0;
        nd2 nd2Var = this.G4;
        y7a y7aVar = this.H4;
        float f3 = 10.0f;
        if (z && ((b = this.M1) == 3 || b == 7)) {
            int min = Math.min(f2, this.g7);
            int min2 = Math.min(f2, (int) ((this.g7 - fe2Var.l0) + fe2Var.m0));
            int min3 = Math.min(f2, (int) ((this.g7 - fe2Var.h0) + fe2Var.i0));
            if (this.Qb && !this.L6) {
                min3 = (int) ((getVideoTranscriptionProgress() * bm.M(8.0f)) + min3);
                min2 += bm.M(8.0f);
            }
            if (fe2Var.l0 == 0.0f && fe2Var.m0 == 0.0f) {
                min2 = min3;
            }
            if (y7aVar != null) {
                if (fe2Var.o1) {
                    int M = (min3 + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f3 = 0.0f;
                    }
                    int M2 = M - bm.M(f3);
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
                    y7aVar.g(M2, M3, i12, i13 + i9);
                } else {
                    int M4 = (min3 + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f3 = 0.0f;
                    }
                    y7aVar.g(M4 - bm.M(f3), bm.M(30.0f), (min + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress())), (min2 + i10) - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (nd2Var != null) {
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
                nd2Var.h(useTranscribeButtonProgress - bm.M(i6 + i7), bm.M(30.0f));
                return;
            }
            return;
        }
        int min4 = Math.min(f2, this.g7);
        if (y7aVar != null) {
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
                    f3 = 0.0f;
                }
                int M8 = i15 - bm.M(f3);
                if (this.L4) {
                    i5 = -bm.M(34.0f);
                } else {
                    i5 = 0;
                }
                y7aVar.g(M6, M7, M8, i14 + i5);
            } else {
                int M9 = i14 - ((int) (bm.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.R1) {
                    f3 = 0.0f;
                }
                int M10 = M9 - bm.M(f3);
                y7aVar.g(M10, bm.M(30.0f), M10, M10);
            }
        }
        if (nd2Var != null) {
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
            nd2Var.h(useTranscribeButtonProgress2 - bm.M(i2 + i3), bm.M(30.0f));
        }
    }

    @Override
    public final boolean g() {
        ya7 ya7Var = this.K;
        if (ya7Var != null && ya7Var.i) {
            va7 va7Var = this.L;
            if (va7Var != null && (va7Var.l & 4) != 0) {
                return this.E;
            }
            return true;
        }
        return this.E;
    }

    public final boolean g0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.g0(android.view.MotionEvent):boolean");
    }

    public final void g1(android.graphics.Canvas r64, float r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.g1(android.graphics.Canvas, float):void");
    }

    public final boolean g2() {
        if (this.p3 != null) {
            return true;
        }
        return false;
    }

    public final ca7 g3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        ca7 ca7Var = (ca7) b2(str);
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.Q3() && S2()) {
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
            cyb cybVar = this.ic;
            int i5 = icd.c[0];
            if (cybVar != null) {
                i2 = cybVar.k(i5);
            } else {
                i2 = gyb.dm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (cybVar != null) {
                    o = cybVar.a();
                } else {
                    o = gyb.I.o();
                }
                int b = icd.b(cybVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int s = gyb.s(i3, b);
                if (r1 != 0) {
                    s = gyb.s(s, gyb.u0(gyb.Mc, cybVar));
                }
                valueOf = Integer.valueOf(s);
            }
            if (valueOf != null) {
                ca7[] ca7VarArr = this.uc;
                if (ca7VarArr == null) {
                    ca7VarArr = new ca7[4];
                    this.uc = ca7VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (ca7VarArr[i6] == null) {
                    ca7VarArr[i6] = new ca7(i, true, r1, this.ic);
                }
                ca7 ca7Var2 = this.uc[i6];
                ca7Var2.w = valueOf;
                return ca7Var2;
            }
        }
        return ca7Var;
    }

    public final void g4() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().B2() != null && getDelegate().B2().y(this.T5)) {
            kwb B2 = getDelegate().B2();
            int i3 = 0;
            if (B2.q0) {
                c = 2;
            } else if (B2.s0) {
                c = 3;
            } else if (B2.u0) {
                c = 4;
            } else if (g2()) {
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
                getDelegate().B2().b0(bm.M(10.0f) + i2 + this.a2, this.Y1);
            } else if (c == 1) {
                X3();
                getDelegate().B2().b0((int) this.v3, (int) this.w3);
            } else if (c == 3) {
                ya7 ya7Var = this.K;
                if (ya7Var != null && !ya7Var.i) {
                    i = (int) this.v3;
                } else {
                    float f = 12.0f;
                    if (this.T5.Q3()) {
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
                X3();
                kwb B22 = getDelegate().B2();
                int M4 = bm.M(10.0f) + M3;
                ae2 ae2Var = this.s0;
                if (ae2Var != null) {
                    i3 = ae2Var.o;
                }
                B22.b0(M4 - i3, bm.M(22.0f) + i6);
            } else {
                getDelegate().B2().b0(this.o0, this.u0);
            }
        }
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new fd2(this);
    }

    public int getAdditionalPaddingHeight() {
        return this.Zc;
    }

    public CharSequence getAdminAccessibilityText() {
        StaticLayout staticLayout = this.r9;
        if (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r9.getText());
        un0[] un0VarArr = (un0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), un0.class);
        for (int length = un0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(un0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(un0VarArr[length]);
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
        return this.Ud;
    }

    public ImageReceiver getAvatarImage() {
        if (this.J6) {
            return this.F7;
        }
        return null;
    }

    public u97 getBackgroundDrawable() {
        return this.lb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        va7 va7Var = this.L;
        int i2 = 0;
        if (va7Var != null) {
            int i3 = 4;
            if ((va7Var.l & 4) == 0) {
                i = bm.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.L.l & 8) == 0) {
                db7 db7Var = this.T5;
                if (db7Var != null && db7Var.Q3()) {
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
        db7 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.Q3()) {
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
            if (!P2()) {
                if ((this.i6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || db7.B0(messageObject.k) == 489000)) && this.J6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = bm.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * bm.M(6.0f)));
        } else {
            if (!P2()) {
                if ((this.i6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || db7.B0(messageObject.k) == 489000)) && this.J6) {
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
        ya7 ya7Var = this.K;
        if (ya7Var != null && !ya7Var.i && (i = this.L.j) != 0) {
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
        db7 db7Var;
        db7 db7Var2;
        int i2 = this.g7;
        if (this.Qb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * bm.M(3.0f)));
            if (this.J && (db7Var2 = this.T5) != null && db7Var2.Q3()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * bm.M(6.0f)));
            }
            if (this.J && ((db7Var = this.T5) == null || !db7Var.Q3())) {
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
        va7 va7Var = this.L;
        int i2 = 0;
        if (va7Var != null && (va7Var.l & 4) == 0) {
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
            return bm.X1(fe2Var.L1, fe2Var.B1, this.e0);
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
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.Q3()) {
            z = true;
        } else {
            z = false;
        }
        if (d3()) {
            if (this.L != null) {
                f2 = 73.0f;
            } else {
                db7 db7Var2 = this.T5;
                if (db7Var2 != null && db7Var2.j2) {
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
            db7 db7Var3 = this.T5;
            if (db7Var3 != null && db7Var3.Q3()) {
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
                i5 = Math.max(i5, ((int) (((fq0) arrayList.get(i6)).c * widthForButtons)) + M);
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
        db7 db7Var = this.T5;
        if (db7Var != null && !db7Var.Q3() && (U(this.T5) || this.L4)) {
            i = bm.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.L5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            db7 db7Var2 = this.T5;
            if (db7Var2 != null && db7Var2.Q3()) {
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
                fq0 fq0Var = (fq0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (fq0Var.c * f2)) + M + ((int) (fq0Var.e * f2)));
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

    public bb7 getCaptionLayout() {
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
                this.v3 = jo4.z(1.0f, f2, fe2Var.r0, f * f2);
            } else if (!db7.T4(this.T5.k) || !TextUtils.isEmpty(this.T5.z)) {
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
                return jo4.z(1.0f, f2, fe2Var.s0, f * f2);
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
        if (joa.U0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - bm.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean T5 = this.T5.T5();
        float f = this.Q9;
        if (T5) {
            intrinsicHeight = b2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = gyb.z3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (bm.R1()) {
            parentWidth = bm.R0();
        } else {
            parentWidth = getParentWidth();
        }
        return (parentWidth - bm.M(32.0f)) - getCompactSideMenuWidth();
    }

    public int getCompactLeft() {
        return bm.M(16.0f);
    }

    public int getCompactRight() {
        return (getMeasuredWidth() - bm.M(16.0f)) - getCompactSideMenuWidth();
    }

    public int getCurrentBackgroundLeft() {
        ca7 ca7Var = this.Q6;
        if (ca7Var == null) {
            return 0;
        }
        int i = ca7Var.getBounds().left;
        if (!this.T5.Q3() && this.Ab.A0 != 1.0f) {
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
        ca7 ca7Var = this.Q6;
        if (ca7Var == null) {
            return getWidth();
        }
        int i = ca7Var.getBounds().right;
        if (this.T5.Q3() && this.Ab.A0 != 1.0f && (((z = this.Qb) || !this.F6) && !this.J)) {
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

    public ya7 getCurrentMessagesGroup() {
        return this.K;
    }

    public va7 getCurrentPosition() {
        return this.L;
    }

    public TLRPC.User getCurrentUser() {
        return this.Ba;
    }

    public sd2 getDelegate() {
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
            } else if (this.T5.s4()) {
                Typeface typeface3 = bm.a;
                i = this.p0;
                M3 = bm.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.T5.Q3()) {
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
        if (this.T5.Q3() && !this.F6 && !this.J) {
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
        db7 db7Var;
        va7 va7Var = this.L;
        if ((va7Var == null || va7Var.h) && (db7Var = this.T5) != null) {
            return db7Var.N0();
        }
        return null;
    }

    public bb7 getExplanationLayout() {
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
        boolean i22 = i2();
        be9 be9Var = this.O;
        if (i22) {
            if (be9Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += bm.M(i + 2) + this.s0.r;
        }
        if (this.C7) {
            i2 += getCommentButtonHeight();
        }
        if (!be9Var.p) {
            this.T5.getClass();
            return i2 + be9Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = joa.U0;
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
        if (!v2()) {
            if (!this.T5.Q3() && ((!this.F6 || this.p3 != null) && (i = joa.U0) > 11)) {
                return bm.M((i - 11) / 1.5f);
            }
            if (!this.T5.Q3() && this.Rb && this.J6 && this.T5.D == 5) {
                return (int) ((bm.e3(this.c7, w2()) - bm.u) * 0.7f);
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
        db7 db7Var = this.T5;
        if (db7Var != null) {
            int i = db7Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.h4;
                if (photoSize != null) {
                    return xf4.s(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.M1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return xf4.s(null, this.N1);
                }
                TLRPC.PhotoSize photoSize2 = this.h4;
                if (photoSize2 != null) {
                    return xf4.s(null, photoSize2);
                }
            } else if (!db7Var.E0) {
                if (db7Var.y0 && !TextUtils.isEmpty(db7Var.k.attachPath)) {
                    return this.T5.k.attachPath;
                }
                if (!this.T5.o4() || (b = this.M1) == 3 || b == 5) {
                    return this.T5.T0();
                }
            }
        }
        return null;
    }

    public int getForwardNameCenterX() {
        TLRPC.User user = this.Ba;
        if (user != null && user.id == 0) {
            return (int) this.F7.r();
        }
        return (int) (this.L9 + this.J1);
    }

    public float getHighlightAlpha() {
        return Q1(false);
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
        db7 db7Var;
        db7 db7Var2;
        int i2;
        int i3;
        float f;
        int M3;
        int parentWidth;
        va7 va7Var;
        if (v2() && this.K == null) {
            return getCompactContentWidth();
        }
        byte b = this.M1;
        if (b != 6 && b != 8 && (i2 = (db7Var2 = this.T5).D) != 5) {
            ya7 ya7Var = this.K;
            int i4 = 0;
            if (ya7Var != null && !ya7Var.i) {
                if (bm.R1()) {
                    parentWidth = bm.R0();
                } else {
                    parentWidth = getParentWidth();
                }
                i3 = 0;
                for (int i5 = 0; i5 < this.K.e.size(); i5++) {
                    if (((va7) this.K.e.get(i5)).c != 0) {
                        break;
                    }
                    i3 = (int) (Math.ceil(((va7Var.e + va7Var.j) / 1000.0f) * parentWidth) + i3);
                }
                if (this.c7) {
                    i4 = 71;
                } else if (d3()) {
                    i4 = 48;
                }
                M3 = bm.M(i4 + 31);
            } else if (i2 == 19) {
                int i6 = db7Var2.v2;
                int M4 = bm.q.x - bm.M(52.0f);
                if (this.J6) {
                    i4 = bm.M(48.0f);
                }
                return Math.max(i6, (int) ((M4 - i4) * 0.5f));
            } else {
                i3 = this.g7;
                if (db7Var2.n2 && db7Var2.Q3() && U(this.T5)) {
                    i3 -= bm.M(25.0f);
                }
                if (this.F6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                M3 = bm.M(f);
            }
            return i3 - M3;
        }
        float f2 = 0.0f;
        if (bm.R1()) {
            min = bm.R0();
            if (this.c7) {
                f2 = 71.0f;
            } else if (d3()) {
                f2 = 42.0f;
            }
            M = bm.M(f2);
        } else {
            min = Math.min(getParentWidth(), bm.q.y);
            if (this.c7) {
                f2 = 71.0f;
            } else if (d3()) {
                f2 = 42.0f;
            }
            M = bm.M(f2);
        }
        int i7 = min - M;
        db7 db7Var3 = this.T5;
        if (db7Var3 != null && db7Var3.n2 && db7Var3.Q3() && U(this.T5)) {
            i7 -= bm.M(25.0f);
        }
        if (this.Rb && ((db7Var = this.T5) == null || !db7Var.V4())) {
            i = i7 - (this.g7 - (bm.e3(this.c7, w2()) - bm.u));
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
            return bm.X1(fe2Var.L1, fe2Var.Z1, this.X1);
        }
        return this.X1;
    }

    @Override
    public db7 getMessageObject() {
        db7 db7Var = this.U5;
        if (db7Var != null) {
            return db7Var;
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
        db7 db7Var = this.T5;
        if (db7Var == null) {
            db7Var = this.U5;
        }
        if (db7Var != null && db7Var.t1 && (i = this.L0) > 0) {
            return i;
        }
        return bm.q.x;
    }

    public float getPhotoBottom() {
        if (l4()) {
            float f = this.tc;
            if (f > 0.0f) {
                return f;
            }
            return this.j7 - bm.M(5.0f);
        }
        sj5 sj5Var = this.a6;
        if (sj5Var != null) {
            return sj5Var.e + sj5Var.h;
        }
        return this.U0.x();
    }

    public ImageReceiver getPhotoImage() {
        return this.U0;
    }

    public ArrayList<xd2> getPollButtons() {
        return this.T4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().Q3()) {
            return (bm.M(3.0f) + this.i7) - this.g7;
        }
        if (this.d7) {
            return bm.M(82.0f);
        }
        if (d3()) {
            return bm.M(59.0f);
        }
        return bm.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.g7) - bm.M(15.0f);
    }

    public db7 getPrimaryMessageObject() {
        db7 db7Var;
        db7 db7Var2 = this.T5;
        if (db7Var2 != null && this.K != null && db7Var2.B2()) {
            db7Var = this.K.c();
        } else {
            db7Var = null;
        }
        if (db7Var != null) {
            return db7Var;
        }
        return this.T5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.Q0;
    }

    public be9 getReactionsLayout() {
        return this.O;
    }

    public int getRepliesCount() {
        ya7 ya7Var = this.K;
        if (ya7Var != null && !ya7Var.d.isEmpty()) {
            return ((db7) this.K.d.get(0)).N1();
        }
        return this.T5.N1();
    }

    public cyb getResourcesProvider() {
        return this.ic;
    }

    public RectF getScrimBlockBounds() {
        return this.Wd;
    }

    public y7a getSeekBarWaveform() {
        return this.H4;
    }

    public aia getServiceFill() {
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
        return this.Td;
    }

    public long getStarsPrice() {
        TLRPC.Message message;
        long j;
        TLRPC.Message message2;
        ya7 ya7Var = this.K;
        if (ya7Var != null) {
            ArrayList arrayList = ya7Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                db7 db7Var = (db7) obj;
                if (db7Var != null && (message2 = db7Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        db7 db7Var2 = this.T5;
        if (db7Var2 == null || (message = db7Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        fe2 fe2Var = this.Ab;
        if (fe2Var.z1) {
            return bm.X1(fe2Var.L1, fe2Var.y1, this.W);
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
            i = bm.X1(fe2Var.L1, fe2Var.h1, this.U9);
        } else {
            i = this.U9;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (N3()) {
            if (this.C7) {
                i2 = v2() ? getCommentButtonHeight() : bm.M(41.3f);
            }
        } else if (this.T5.s4()) {
            i = -bm.M(48.0f);
            if (this.h7) {
                i -= bm.M(4.0f);
            }
            return d2(i);
        } else if (this.C7) {
            i2 = v2() ? getCommentButtonHeight() : bm.M(43.0f);
        }
        i = -i2;
        return d2(i);
    }

    public int getTopMediaOffset() {
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.D == 14) {
            return this.X1 + this.mb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        fe2 fe2Var = this.Ab;
        if (fe2Var.v1) {
            return bm.X1(fe2Var.L1, fe2Var.u1, this.g0);
        }
        return this.g0;
    }

    public fe2 getTransitionParams() {
        return this.Ab;
    }

    public float getVideoTranscriptionProgress() {
        db7 db7Var;
        fe2 fe2Var = this.Ab;
        if (fe2Var != null && (db7Var = this.T5) != null && db7Var.i4()) {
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
            return bm.X1(fe2Var.L1, fe2Var.P1, this.N5);
        }
        return this.N5;
    }

    @Override
    public final void h(float f) {
        db7 db7Var = this.T5;
        if (db7Var == null) {
            return;
        }
        db7Var.b0 = f;
        db7Var.i0 = (int) (db7Var.M0() * f);
        b4();
    }

    public final boolean h0(MotionEvent motionEvent) {
        kwb B2;
        boolean z;
        boolean z2;
        int M;
        int i;
        ae2 ae2Var;
        int M2;
        int extraTextX;
        int i2;
        ya7 ya7Var;
        sd2 sd2Var = this.kb;
        if (sd2Var != null && (B2 = sd2Var.B2()) != null && (B2.a() || B2.d())) {
            ArrayList arrayList = this.T5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            gu9 gu9Var = this.T5.y2;
            if (gu9Var != null && !gu9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || g2() || z2) && ((this.k1 || this.K != null) && (this.K == null || this.kb.P()))) {
                if (this.T5.B2() && (ya7Var = this.K) != null && !ya7Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof yd2) {
                                yd2 yd2Var = (yd2) childAt;
                                ya7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                                va7 currentPosition = yd2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.K.a && (currentPosition.l & B()) != 0 && (currentPosition.l & 1) != 0) {
                                    B2.c = (int) yd2Var.v3;
                                    B2.d = (int) yd2Var.w3;
                                    B2.a0(yd2Var);
                                    if (yd2Var == this) {
                                        return B2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - yd2Var.getLeft(), getTop() - yd2Var.getTop());
                                    boolean L = B2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - yd2Var.getLeft()), -(getTop() - yd2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    db7 db7Var = this.T5;
                    if (db7Var != null && !db7Var.t1 && (ae2Var = this.s0) != null && ae2Var.g != null && O1(motionEvent) >= this.r0) {
                        B2.r0 = false;
                        B2.t0 = true;
                        B2.v0 = false;
                        ya7 ya7Var2 = this.K;
                        if (ya7Var2 != null && !ya7Var2.i) {
                            i2 = (int) this.v3;
                        } else {
                            float f = 12.0f;
                            if (this.T5.Q3()) {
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
                        B2.c = (bm.M(10.0f) + M3) - this.s0.o;
                        B2.d = bm.M(22.0f) + i5;
                    } else {
                        if (z2 && S2()) {
                            if (O1(motionEvent) < this.T5.y2.t() + this.u0) {
                                B2.r0 = false;
                                B2.t0 = false;
                                B2.v0 = true;
                                int i6 = this.o0;
                                int i7 = this.u0;
                                B2.c = i6;
                                B2.d = i7;
                            }
                        }
                        if (g2()) {
                            B2.r0 = false;
                            B2.t0 = false;
                            B2.v0 = false;
                            B2.c = (int) this.v3;
                            B2.d = (int) this.w3;
                        } else {
                            db7 db7Var2 = this.T5;
                            if (db7Var2 != null && !db7Var2.t1 && this.p2 != null && (!this.v1 ? O1(motionEvent) > this.Y1 : O1(motionEvent) < this.u0)) {
                                B2.r0 = true;
                                B2.t0 = false;
                                B2.v0 = false;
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
                                B2.c = M4;
                                B2.d = i9;
                            } else if (z2) {
                                B2.r0 = false;
                                B2.t0 = false;
                                B2.v0 = true;
                                int i10 = this.o0;
                                int i11 = this.u0;
                                B2.c = i10;
                                B2.d = i11;
                            } else {
                                B2.r0 = false;
                                B2.t0 = false;
                                B2.v0 = false;
                                int i12 = this.o0;
                                int i13 = this.u0;
                                B2.c = i12;
                                B2.d = i13;
                            }
                        }
                    }
                    B2.a0(this);
                    return B2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public final void h1(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.h1(android.graphics.Canvas):void");
    }

    public final boolean h2() {
        if (v2()) {
            db7 db7Var = this.T5;
            if (db7Var.D != 27 && !db7Var.s4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void h3() {
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.B2 != null) {
            for (int i = 0; i < this.T5.B2.size(); i++) {
                ab7 ab7Var = (ab7) this.T5.B2.get(i);
                zv9 zv9Var = ab7Var.T;
                if (zv9Var != null) {
                    zv9Var.setCallback(this);
                    ab7Var.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.p3 != null) {
            for (int i2 = 0; i2 < this.p3.f.size(); i2++) {
                ab7 ab7Var2 = (ab7) this.p3.f.get(i2);
                zv9 zv9Var2 = ab7Var2.T;
                if (zv9Var2 != null) {
                    zv9Var2.setCallback(this);
                    ab7Var2.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (v2()) {
            invalidate();
        }
    }

    public final void h4(int i, int i2) {
        ArrayList arrayList;
        bb7 bb7Var = this.p3;
        fe2 fe2Var = this.Ab;
        if (bb7Var != null && (arrayList = bb7Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ab7 ab7Var = (ab7) obj;
                ArrayList arrayList2 = ab7Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((fza) obj2).i((i - ab7Var.r(this.p3.f, fe2Var)) - this.v3, getWidth(), (i2 - ab7Var.r(this.p3.f, fe2Var)) - this.w3);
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
                ((fza) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList4 = getMessageObject().B2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                ab7 ab7Var2 = (ab7) obj4;
                ArrayList arrayList5 = ab7Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((fza) obj5).i((i - ab7Var2.r(getMessageObject().B2, fe2Var)) - this.u0, getWidth(), (i2 - ab7Var2.r(getMessageObject().B2, fe2Var)) - this.u0);
                }
            }
        }
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.T5.H0 = j;
        y0(j, j2);
        if (this.z1) {
            this.R0.n(true, min);
        } else {
            this.Q0.n(true, min);
        }
        byte b = this.M1;
        if (b != 3 && b != 5) {
            if (this.Z3 != 0) {
                if (this.a4 != 1) {
                    W3(false, false, false);
                }
            } else if (this.R3 != 1) {
                W3(false, false, false);
            }
        } else if (this.Z3 != 0) {
            if (this.a4 != 1) {
                W3(false, false, false);
            }
        } else if (this.R3 != 4) {
            W3(false, false, false);
        }
    }

    public final boolean i0(MotionEvent motionEvent) {
        if (this.T5.s4() && this.T5.b1) {
            int x = (int) motionEvent.getX();
            int O1 = (int) O1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.k2 - bm.M(6.0f) && f <= this.k2 + this.i2 + bm.M(6.0f)) {
                    float f2 = O1;
                    if (f2 >= this.l2 - bm.M(2.0f) && f2 <= this.l2 + this.j2 + bm.M(2.0f)) {
                        e61 e61Var = this.n2;
                        if (e61Var != null) {
                            e61Var.c(true);
                        }
                        this.m2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.m2) {
                sd2 sd2Var = this.kb;
                if (sd2Var != null) {
                    sd2Var.Q1();
                }
                e61 e61Var2 = this.n2;
                if (e61Var2 != null) {
                    e61Var2.c(false);
                }
                playSoundEffect(0);
                this.m2 = false;
            }
        }
        return false;
    }

    public void i1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.i1(android.graphics.Canvas):void");
    }

    public final boolean i2() {
        ae2 ae2Var = this.s0;
        if (ae2Var != null && ae2Var.b) {
            return true;
        }
        return false;
    }

    public final void i3() {
        td2 td2Var = this.Gc;
        if (td2Var != null) {
            zv9 zv9Var = td2Var.k;
            if (zv9Var != null) {
                zv9Var.setState(StateSet.NOTHING);
            }
            this.Gc.e.c(false);
            this.Gc = null;
            invalidate();
        }
    }

    public void i4() {
        int i;
        db7 db7Var = this.T5;
        if (db7Var == null) {
            return;
        }
        float f = this.Td + this.Ud;
        if (!db7Var.Q3() || this.T5.D2) {
            f += this.r1;
        }
        if (v2()) {
            f += getCompactSideMenuShift();
        } else if (this.c7 && !this.T5.Q3() && this.L != null) {
            if (d3()) {
                i = 48;
            } else {
                i = 0;
            }
            f += bm.M(71 - i) * this.e7;
        }
        setTranslationX(f);
    }

    @Override
    public void invalidate() {
        db7 db7Var;
        if (this.T5 != null) {
            Runnable runnable = this.Xc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Yc;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate();
            if (!this.e6) {
                if (this.K != null) {
                    if (this.x4.a <= 0 && this.O.p && ((db7Var = this.T5) == null || !db7Var.t1)) {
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
            t2();
        }
    }

    public final boolean j0(MotionEvent motionEvent) {
        gd2 gd2Var;
        zv9 zv9Var;
        if (this.L4 && ((!this.Rb || getVideoTranscriptionProgress() > 0.0f || this.T2) && (gd2Var = this.M4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float O1 = O1(motionEvent);
            if (action != 1 && action != 3) {
                if (gd2Var.v.contains((int) x, (int) O1)) {
                    if (action == 0) {
                        gd2Var.A = true;
                    }
                    if (gd2Var.A && (zv9Var = gd2Var.q) != null) {
                        zv9Var.setHotspot(x, O1);
                        gd2Var.q.setState(edc.O);
                        gd2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (gd2Var.A && action == 1) {
                gd2Var.t();
                return true;
            } else {
                gd2Var.A = false;
            }
        }
        return false;
    }

    public final void j1(Canvas canvas, RectF rectF) {
        float f;
        this.E4.rewind();
        this.E4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.E4);
        hm hmVar = this.U0;
        float alpha = hmVar.getAlpha();
        if (this.T5.h4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        hmVar.setAlpha(f * alpha);
        hmVar.h(canvas, null);
        hmVar.setAlpha(alpha);
        canvas.restore();
        Paint c2 = c2("paintChatTimeBackground");
        int alpha2 = c2.getAlpha();
        c2.setAlpha((int) (alpha2 * this.o4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, c2);
        c2.setAlpha(alpha2);
    }

    public final boolean j2() {
        cyb cybVar = this.ic;
        if (cybVar != null) {
            return cybVar.g();
        }
        return gyb.X.e();
    }

    public final void j3() {
        zd2 zd2Var = this.w2;
        if (zd2Var != null) {
            zd2Var.h = false;
        }
        e61 e61Var = this.Ya;
        if (e61Var != null) {
            e61Var.c(false);
        }
        Drawable drawable = this.J2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        zd2 zd2Var2 = this.w2;
        if (zd2Var2 != null && zd2Var2.g != null) {
            for (int i = 0; i < this.w2.g.size(); i++) {
                ud2 ud2Var = (ud2) this.w2.g.get(i);
                e61 e61Var2 = ud2Var.f;
                if (e61Var2 != null) {
                    e61Var2.c(false);
                }
                zv9 zv9Var = ud2Var.g;
                if (zv9Var != null) {
                    zv9Var.setState(StateSet.NOTHING);
                }
            }
        }
    }

    public final void j4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.j4():void");
    }

    @Override
    public final boolean k() {
        return this.Ra;
    }

    public final boolean k0(MotionEvent motionEvent) {
        boolean z;
        db7 db7Var;
        TLRPC.Message message;
        boolean z2 = this.Fd;
        e61 e61Var = this.Md;
        if (z2 && this.p3 != null) {
            RectF rectF = this.Gd;
            if (!rectF.isEmpty() && this.T5 != null && !this.n1 && !R3()) {
                float x = motionEvent.getX();
                float O1 = O1(motionEvent);
                if (x >= rectF.left - bm.M(6.0f) && x <= rectF.right + bm.M(6.0f) && O1 >= rectF.top - bm.M(8.0f) && O1 <= rectF.bottom + bm.M(8.0f)) {
                    z = true;
                } else {
                    z = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (z) {
                        this.Hd = true;
                        e61Var.c(true);
                        return true;
                    }
                } else if (this.Hd) {
                    if (motionEvent.getAction() == 2) {
                        if (!z) {
                            this.Hd = false;
                            e61Var.c(false);
                            return true;
                        }
                    } else {
                        this.Hd = false;
                        e61Var.c(false);
                        if (motionEvent.getAction() == 1 && z && (message = (db7Var = this.T5).k) != null) {
                            message.voiceTranscriptionExpanded = true;
                            int i = this.d6;
                            cm7.a0(i).h2(db7.B0(db7Var.k), db7Var.f1(), db7Var.k);
                            uv7 f = uv7.f(i);
                            Boolean bool = Boolean.TRUE;
                            f.k(uv7.C1, db7Var, null, null, bool, bool);
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        if (this.Hd) {
            this.Hd = false;
            e61Var.c(false);
        }
        return false;
    }

    public boolean k1(Canvas canvas) {
        fn m;
        int i;
        boolean z;
        db7 db7Var = this.T5;
        hm hmVar = this.U0;
        if (db7Var != null && db7Var.F3() && (m = hmVar.m()) != null && (i = m.d[4]) > 0) {
            float l = 1.0f - Utilities.l(((i - 90) - m.o()) / 500.0f);
            if (l > 0.0f) {
                if (l < 1.0f) {
                    z = hmVar.h(canvas, null);
                } else {
                    z = true;
                }
                hmVar.U0 = true;
                float alpha = hmVar.getAlpha();
                hmVar.setAlpha(l * alpha);
                hmVar.h(canvas, null);
                hmVar.setAlpha(alpha);
                hmVar.U0 = false;
                return z;
            }
        }
        return hmVar.h(canvas, null);
    }

    public final boolean k2() {
        db7 db7Var = this.T5;
        if ((db7Var != null && db7Var.t2()) || this.P5) {
            return true;
        }
        return false;
    }

    public final void k3(int i) {
        fd6 fd6Var;
        fd6 fd6Var2 = this.x4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < fd6Var2.a; i2++) {
                if (((Pair) ((ArrayList) fd6Var2.e).get(i2)).second == valueOf) {
                    fd6Var2.k(i2);
                }
            }
        } else {
            fd6Var2.e(true);
        }
        ae2 ae2Var = this.s0;
        if (ae2Var != null && (fd6Var = ae2Var.i) != null) {
            fd6Var.e(true);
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

    public final mv9 k4() {
        if (this.T5 != null && S2()) {
            return (mv9) this.T5.y2.g.get(0);
        }
        return null;
    }

    @Override
    public final boolean l() {
        ya7 ya7Var = this.K;
        if (ya7Var != null && ya7Var.i) {
            va7 va7Var = this.L;
            if (va7Var != null && (va7Var.l & 8) != 0) {
                return this.F;
            }
            return true;
        }
        return this.F;
    }

    public final boolean l0() {
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.D == 17) {
            TLRPC.MessageMedia o1 = db7.o1(db7Var.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) o1).results.has_unread_votes;
            }
        }
        return false;
    }

    public final void l1(Canvas canvas) {
        if (this.G8 && this.F8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                m1(canvas);
            } catch (Throwable th) {
                cg4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.G8 = false;
                long j = this.T5.F0().id;
                sn8.b.remove(Long.valueOf(j));
                sn8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.kb != null) {
                    bm.f3(new id2(this, (byte) 7));
                }
            }
        }
    }

    public final boolean l2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.l2():boolean");
    }

    public final void l3() {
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

    public final boolean l4() {
        if (this.T5 != null && S2() && !v2()) {
            if ((TextUtils.isEmpty(this.T5.z) || this.w1) && this.O.p) {
                return true;
            }
            return false;
        }
        return false;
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
        if (j == j2 && ((this.L != null || ((message = this.T5.k) != null && message.paid_message_stars > 0)) && tga.B(this.d6).I(this.T5.f1()) && ((i = this.R3) == 1 || (i == 4 && this.M1 == 5)))) {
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

    public final boolean m0(float f, int i) {
        be9 be9Var = this.O;
        if (!be9Var.H) {
            return false;
        }
        float y = getY() + be9Var.c;
        if (y <= f || (y + be9Var.m) - bm.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void m1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.m1(android.graphics.Canvas):void");
    }

    public final boolean m2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.m2():boolean");
    }

    public final void m3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        id2 id2Var = this.pc;
        an2 an2Var = this.w;
        an2Var.a(id2Var);
        id2 id2Var2 = this.qc;
        an2Var.a(id2Var2);
        db7 db7Var = this.T5;
        if (db7Var != null) {
            boolean isEmpty = TextUtils.isEmpty(db7Var.z);
            db7 db7Var2 = this.T5;
            if (!isEmpty) {
                charSequence = db7Var2.z;
            } else {
                charSequence = db7Var2.v;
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
                        an2Var.a(id2Var2);
                        hl8 hl8Var = new hl8(an2Var, id2Var2, (byte) 7);
                        an2Var.a.put(id2Var2, hl8Var);
                        if (j8 > 0) {
                            bm.g3(hl8Var, j8);
                        } else {
                            bm.f3(hl8Var);
                        }
                    }
                }
            }
        }
    }

    public final boolean n0() {
        oh4 oh4Var;
        xf4 H = xf4.H(this.d6);
        String filename = getFilename();
        if (filename == null || (oh4Var = (oh4) H.h.get(filename)) == null || !oh4Var.T) {
            return false;
        }
        oh4Var.T = false;
        return true;
    }

    public final void n1(Canvas canvas, int i) {
        int i2;
        bb7 bb7Var;
        db7 db7Var;
        sd2 sd2Var = this.kb;
        int i3 = 0;
        if (sd2Var != null) {
            if (!sd2Var.B1(this, 1)) {
                this.D4 = null;
                ArrayList arrayList = this.C4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.C4.size(); i4++) {
                        vd2 vd2Var = (vd2) this.C4.get(i4);
                        if (!vd2Var.a.d()) {
                            vd2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle g0 = this.kb.g0(this);
                if (g0 != this.D4) {
                    this.D4 = g0;
                    qh6 qh6Var = this.B4;
                    if (qh6Var != null) {
                        qh6Var.a();
                        this.B4 = null;
                    }
                    qh6 qh6Var2 = new qh6();
                    this.B4 = qh6Var2;
                    qh6Var2.D = true;
                    yc6 yc6Var = new yc6(true);
                    this.B4.m(yc6Var);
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
                    if (this.D4 != null && !F1(obj, yc6Var, this.p2, -2) && (((bb7Var = this.p3) == null || !G1(obj, yc6Var, bb7Var.f)) && (db7Var = this.T5) != null)) {
                        G1(obj, yc6Var, db7Var.B2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.C4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            db7 db7Var2 = this.T5;
            if (db7Var2 != null && db7Var2.Q3()) {
                i2 = gyb.xc;
            } else {
                i2 = gyb.we;
            }
            int u0 = gyb.u0(i2, this.ic);
            while (i3 < this.C4.size()) {
                vd2 vd2Var2 = (vd2) this.C4.get(i3);
                if (vd2Var2.b == i) {
                    qh6 qh6Var3 = vd2Var2.a;
                    qh6Var3.h(gyb.p1(0.85f, u0), gyb.p1(2.0f, u0), gyb.p1(3.5f, u0), gyb.p1(6.0f, u0));
                    qh6Var3.draw(canvas);
                    invalidate();
                    if (qh6Var3.c()) {
                        this.C4.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
        }
    }

    public final boolean n2() {
        db7 db7Var = this.T5;
        if (db7Var != null && db7Var.S5()) {
            va7 va7Var = this.L;
            if (va7Var != null) {
                int i = va7Var.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return false;
                }
            }
            this.O.getClass();
            return true;
        }
        return false;
    }

    public final void n3(int i, int i2, String str) {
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
    public final boolean o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.o():boolean");
    }

    public final void o0(Bitmap bitmap, boolean z) {
        boolean N4 = db7.N4(this.T5.k);
        hm hmVar = this.U0;
        if (N4) {
            if (MediaController.y().H(this.T5)) {
                hmVar.u0 = false;
                hmVar.x0();
                return;
            }
            hmVar.u0 = true;
            hmVar.w0(false);
            return;
        }
        if (z) {
            db7 db7Var = MediaController.y().v0;
            if (db7Var != null && db7Var.i4()) {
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
            hmVar.u0(bitmapDrawable);
            hmVar.n1 = true;
            hmVar.i1 = 0.0f;
            hmVar.y0(hmVar.n0);
        }
        if (z) {
            hmVar.w0(false);
        } else {
            hmVar.x0();
        }
    }

    public final void o1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.o1(android.graphics.Canvas):void");
    }

    public final boolean o2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final void o3(boolean z, boolean z2) {
        ya7 ya7Var;
        ya7 ya7Var2;
        db7 db7Var;
        if (!z2 || (db7Var = this.T5) == null || !db7Var.a0) {
            if (z) {
                this.r3 = null;
                CheckBoxBase checkBoxBase = this.m1;
                cyb cybVar = this.ic;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, cybVar, this);
                    this.m1 = checkBoxBase2;
                    if (this.O0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.F != cybVar) {
                    checkBoxBase.F = cybVar;
                    checkBoxBase.b();
                }
            }
            if (z && (((ya7Var = this.K) != null && ya7Var.d.size() > 1) || ((ya7Var2 = this.V5) != null && ya7Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase3 = this.l1;
                cyb cybVar2 = this.ic;
                if (checkBoxBase3 == null) {
                    CheckBoxBase checkBoxBase4 = new CheckBoxBase(21, cybVar2, this);
                    this.l1 = checkBoxBase4;
                    if (!checkBoxBase4.y) {
                        checkBoxBase4.y = true;
                        checkBoxBase4.b();
                    }
                    if (this.O0) {
                        this.l1.l = true;
                    }
                } else if (checkBoxBase3.F != cybVar2) {
                    checkBoxBase3.F = cybVar2;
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
    public final void onAttachedToWindow() {
        yd2 yd2Var;
        float f;
        Integer num;
        float f2;
        jq8 jq8Var;
        jq8 jq8Var2;
        rd0 rd0Var;
        super.onAttachedToWindow();
        s9d s9dVar = this.Rc;
        if (s9dVar != null) {
            s9dVar.a();
            this.Rc = null;
        }
        s9d s9dVar2 = new s9d(uv7.f(this.d6), this);
        s9dVar2.b(uv7.G0);
        s9dVar2.c(uv7.o1);
        s9dVar2.c(uv7.n1);
        s9dVar2.c(uv7.n4);
        s9dVar2.c(uv7.Z2);
        this.Rc = s9dVar2;
        db7 db7Var = this.T5;
        if (db7Var != null) {
            db7Var.k1 = false;
            gu9 gu9Var = db7Var.y2;
            if (gu9Var != null) {
                gu9Var.b(this);
            }
        }
        gu9 gu9Var2 = this.Ab.M0;
        if (gu9Var2 != null) {
            gu9Var2.b(this);
        }
        de2 de2Var = this.l3;
        if (de2Var != null && (rd0Var = de2Var.b) != null) {
            rd0Var.e();
        }
        ee2 ee2Var = this.x2;
        if (ee2Var != null && (jq8Var2 = ee2Var.m) != null) {
            jq8Var2.a();
        }
        ee2 ee2Var2 = this.x2;
        if (ee2Var2 != null && (jq8Var = ee2Var2.n) != null) {
            jq8Var.a();
        }
        ArrayList arrayList = this.T4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xd2) obj).a();
        }
        db7 db7Var2 = this.U5;
        if (db7Var2 != null) {
            db7Var2.k1 = false;
            yd2Var = this;
            yd2Var.A3(db7Var2, this.V5, this.X5, this.W5, this.Y5, this.Z5);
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
        o8c o8cVar = yd2Var.f0;
        if (o8cVar != null) {
            o8cVar.a();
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
        yd2Var.Ud = 0.0f;
        yd2Var.Td = 0.0f;
        yd2Var.r1 = 0;
        yd2Var.i4();
        ImageReceiver imageReceiver = yd2Var.F7;
        imageReceiver.p0((View) yd2Var.getParent());
        imageReceiver.I();
        td2 td2Var = yd2Var.Bc;
        if (td2Var != null) {
            td2Var.b.I();
        }
        td2 td2Var2 = yd2Var.Cc;
        if (td2Var2 != null) {
            td2Var2.b.I();
        }
        yd2Var.N();
        db7 db7Var3 = yd2Var.T5;
        if (db7Var3 != null) {
            yd2Var.setAvatar(db7Var3);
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
        if (yd2Var.getDelegate() != null && yd2Var.getDelegate().B2() != null) {
            kwb B2 = yd2Var.getDelegate().B2();
            B2.getClass();
            if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().f1() == B2.w) {
                B2.W = yd2Var;
            }
        }
        if (yd2Var.M1 == 5) {
            boolean H2 = MediaController.y().H(yd2Var.T5);
            hd2 D1 = yd2Var.D1();
            if (H2) {
                f3 = 1.0f;
            }
            D1.h = f3;
        }
        be9 be9Var = yd2Var.O;
        ArrayList arrayList2 = be9Var.s;
        be9Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((yd9) arrayList2.get(i3)).a();
        }
        d64 d64Var = yd2Var.Fb;
        if (d64Var != null) {
            d64Var.a();
        }
        sj5 sj5Var = yd2Var.a6;
        if (sj5Var != null) {
            ArrayList arrayList3 = sj5Var.c;
            if (!sj5Var.C) {
                sj5Var.C = true;
                eza ezaVar = sj5Var.l;
                if (ezaVar != null) {
                    ezaVar.b(sj5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    rj5 rj5Var = (rj5) arrayList3.get(i4);
                    if (!rj5Var.O) {
                        rj5Var.O = true;
                        rj5Var.f.I();
                    }
                }
            }
        }
        yd2Var.Z3();
        db7 db7Var4 = yd2Var.T5;
        if (db7Var4 != null && db7Var4.D == 20 && yd2Var.pa != null) {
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
        eza ezaVar2 = yd2Var.ia;
        if (ezaVar2 != null) {
            if (ezaVar2.i) {
                eza Z2 = yd2Var.Z2();
                yd2Var.ia = Z2;
                Integer num2 = yd2Var.ja;
                if (num2 != null) {
                    Z2.k.put(yd2Var, num2);
                }
            } else {
                ezaVar2.a(yd2Var);
            }
        } else {
            db7 db7Var5 = yd2Var.T5;
            if (db7Var5 != null && db7Var5.u2()) {
                eza Z22 = yd2Var.Z2();
                yd2Var.ia = Z22;
                if (Z22 != null && (num = yd2Var.ja) != null) {
                    Z22.k.put(yd2Var, num);
                }
            }
        }
        yk1 yk1Var = yd2Var.s;
        if (yk1Var != null) {
            ArrayList arrayList4 = yk1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((xk1) arrayList4.get(i5)).a();
            }
        }
        sdb sdbVar = yd2Var.f1;
        if (sdbVar != null) {
            for (int i6 = 0; i6 < sdbVar.b; i6++) {
                sdbVar.c[i6].b(yd2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ce2 ce2Var;
        rd0 rd0Var;
        s03 s03Var;
        jq8 jq8Var;
        jq8 jq8Var2;
        super.onDetachedFromWindow();
        s9d s9dVar = this.Rc;
        if (s9dVar != null) {
            s9dVar.a();
            this.Rc = null;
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
        if (ee2Var != null && (jq8Var2 = ee2Var.m) != null) {
            jq8Var2.b.K();
            jq8Var2.y.e();
        }
        ee2 ee2Var2 = this.x2;
        if (ee2Var2 != null && (jq8Var = ee2Var2.n) != null) {
            jq8Var.b.K();
            jq8Var.y.e();
        }
        ee2 ee2Var3 = this.x2;
        if (ee2Var3 != null && (s03Var = ee2Var3.j) != null) {
            s03Var.b();
            this.x2.j = null;
        }
        gu9 gu9Var = this.T5.y2;
        if (gu9Var != null) {
            gu9Var.f(this);
        }
        fe2 fe2Var = this.Ab;
        gu9 gu9Var2 = fe2Var.M0;
        if (gu9Var2 != null) {
            gu9Var2.f(this);
        }
        ArrayList arrayList = this.T4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xd2) obj).b();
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
        sj5 sj5Var = this.a6;
        if (sj5Var != null) {
            sj5Var.f();
        }
        this.F7.K();
        td2 td2Var = this.Bc;
        if (td2Var != null) {
            td2Var.b.K();
        }
        td2 td2Var2 = this.Cc;
        if (td2Var2 != null) {
            td2Var2.b.K();
        }
        o8c o8cVar = this.f0;
        if (o8cVar != null) {
            o8cVar.b();
        }
        N();
        if (this.J3 && (ce2Var = this.t0) != null && ce2Var.d != null && ce2Var.e != null) {
            ut5 z = ut5.z();
            String str = this.t0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.J3 = false;
        }
        sdb sdbVar = this.f1;
        if (sdbVar != null) {
            sdbVar.a(this);
        }
        lt3.q(this.d6).v(this);
        if (getDelegate() != null && getDelegate().B2() != null) {
            kwb B2 = getDelegate().B2();
            B2.getClass();
            if (getMessageObject() != null && getMessageObject().f1() == B2.w) {
                B2.W = null;
            }
        }
        fe2Var.w0 = false;
        if (MediaController.y().H(this.T5)) {
            x50 x50Var = gyb.X4;
            if (x50Var == null) {
                x50Var = new x50();
                gyb.X4 = x50Var;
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
        d64 d64Var = this.Fb;
        if (d64Var != null) {
            d64Var.g();
        }
        om omVar = this.Ia;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = this.Ja;
        if (omVar2 != null) {
            omVar2.b();
        }
        eza ezaVar = this.ia;
        if (ezaVar != null) {
            ezaVar.b(this);
        }
        yk1 yk1Var = this.s;
        if (yk1Var != null) {
            ArrayList arrayList2 = yk1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                xk1 xk1Var = (xk1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = xk1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].K();
                        i4++;
                    }
                }
            }
        }
        tj2.d().g(this.Wc);
    }

    @Override
    public void onDraw(Canvas canvas) {
        c1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        mv9 k4 = k4();
        int i = 0;
        if (k4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
            motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
            Rect rect = k4.b;
            if (k4.g0 != null && k4.h0) {
                motionEvent.offsetLocation((-rect.left) + k4.m0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < k4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < k4.l0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    k4.g0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - k4.m0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.o0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int O1 = (int) O1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.Pb;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, O1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.dc) {
                        this.dc = keyAt;
                        n3(keyAt, 32768, null);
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
        db7 db7Var = this.T5;
        boolean z = true;
        if (db7Var != null && (db7Var.I() || this.Y3 != bm.q.y)) {
            this.C0 = true;
            db7 db7Var2 = this.T5;
            this.T5 = null;
            yd2Var = this;
            yd2Var.B3(db7Var2, this.K, this.F, this.E, this.G, false);
            yd2Var.C0 = false;
        } else {
            yd2Var = this;
        }
        yd2Var.g4();
        int i4 = yd2Var.W + yd2Var.g0 + yd2Var.i0 + yd2Var.v0 + yd2Var.x0 + yd2Var.e0;
        qw1 draftMessageMeasureController = yd2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null && draftMessageMeasureController.a(yd2Var.T5)) {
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
        yd2Var.Zc = Math.max(0, i3 - i4);
        yd2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.P6) {
            db7 db7Var = this.T5;
            if (db7Var != null && (charSequence2 = db7Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.T5.v);
                return;
            }
            db7 db7Var2 = this.T5;
            if (db7Var2 != null && (charSequence = db7Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.T5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void p1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Qb;
        float f2 = 1.0f;
        be9 be9Var = this.O;
        if (z2) {
            be9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.Y4 && n2()) {
            if (be9Var.a > 0.0f) {
                E3();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (be9Var.a > 0.0f ? 1 : (be9Var.a == 0.0f ? 0 : -1));
            fe2 fe2Var = this.Ab;
            if (i <= 0 && fe2Var.x0 && this.L == null && !this.Qb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + fe2Var.j0);
                be9Var.A = 0.0f;
                be9Var.B = false;
                if (fe2Var.h) {
                    f2 = fe2Var.L1;
                }
                be9Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                be9Var.A = 0.0f;
                be9Var.B = false;
                if (fe2Var.h) {
                    f2 = fe2Var.L1;
                }
                be9Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final boolean p2() {
        ArrayList arrayList;
        bb7 bb7Var = this.p3;
        if (bb7Var != null && (arrayList = bb7Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((ab7) obj).y.isEmpty()) {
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
                if (!((ab7) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void p3(boolean z, boolean z2) {
        this.G6 = z;
        this.z6 = z2;
        c4();
        if (this.F4) {
            this.H4.o = A2();
        } else {
            this.G4.p = A2();
        }
        invalidate();
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        yd2 yd2Var;
        ArrayList arrayList;
        sd2 sd2Var = this.kb;
        int i2 = 0;
        if (sd2Var != null && sd2Var.w2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                D0(false);
                return true;
            } else if (this.T5.D == 16) {
                this.kb.q2(this, this.V3, this.W3);
                return true;
            } else {
                C0();
                return true;
            }
        }
        if (i == 2131296267) {
            E0();
        } else if (i == 2131296264) {
            sd2 sd2Var2 = this.kb;
            if (sd2Var2 != null) {
                if (this.T5.D == 16) {
                    sd2Var2.B(this, 0.0f, 0.0f);
                } else {
                    sd2Var2.q2(this, this.V3, this.W3);
                }
            }
        } else {
            if (i == 2131296265) {
                sd2 sd2Var3 = this.kb;
                if (sd2Var3 != null) {
                    TLRPC.Chat chat = this.Ma;
                    if (chat != null) {
                        yd2Var = this;
                        sd2Var3.h2(yd2Var, chat, this.T5.k.fwd_from.channel_post, this.h1, this.i1, false);
                    } else {
                        yd2Var = this;
                        TLRPC.User user = yd2Var.Ka;
                        if (user != null) {
                            sd2Var3.d0(yd2Var, user, yd2Var.h1, yd2Var.i1);
                        } else if (yd2Var.Na != null) {
                            sd2Var3.f1(yd2Var);
                        }
                    }
                }
            } else {
                yd2Var = this;
                if (i == 2131296270) {
                    sd2 sd2Var4 = yd2Var.kb;
                    if (sd2Var4 != null) {
                        sd2Var4.K(yd2Var);
                    }
                } else if (i == 2131296263 && yd2Var.kb != null && (arrayList = yd2Var.T5.B2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        ab7 ab7Var = (ab7) obj;
                        if (ab7Var.O) {
                            yd2Var.kb.E1(ab7Var);
                            break;
                        }
                    }
                }
            }
            if ((!db7.T4(yd2Var.T5.k) || yd2Var.T5.i4() || (yd2Var.T5.K3() && MediaController.y().H(yd2Var.T5))) && yd2Var.I4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        yd2Var = this;
        if (!db7.T4(yd2Var.T5.k)) {
        }
        return true;
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        db7 db7Var = this.T5;
        if (db7Var != null && imageReceiver == this.U0 && db7Var.L2()) {
            this.kb.b0(this.T5);
        }
    }

    public final int q0(db7 db7Var, ya7 ya7Var, boolean z) {
        ya7 ya7Var2 = ya7Var;
        hm hmVar = this.U0;
        hmVar.p0 = true;
        ImageReceiver imageReceiver = this.F7;
        imageReceiver.p0 = true;
        ImageReceiver imageReceiver2 = this.Y7;
        imageReceiver2.p0 = true;
        ImageReceiver imageReceiver3 = this.K7;
        imageReceiver3.p0 = true;
        int i = 0;
        if (ya7Var2 != null) {
            ArrayList arrayList = ya7Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != ya7Var2.f.size()) {
                    ya7Var2.a();
                }
                this.Rd = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    db7 db7Var2 = (db7) arrayList.get(i);
                    va7 d = ya7Var2.d(db7Var2);
                    if (d != null && (d.l & 1) != 0) {
                        A3(db7Var2, ya7Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.s3)) {
                            X3();
                            this.Rd = (int) (i2 + this.w3);
                            this.Sd = this.p3;
                        }
                        i2 = this.v0 + this.x0 + i2;
                    }
                    i++;
                    ya7Var2 = ya7Var;
                }
                return i2;
            }
        }
        A3(db7Var, ya7Var, false, false, false, false);
        hmVar.p0 = false;
        imageReceiver.p0 = false;
        imageReceiver2.p0 = false;
        imageReceiver3.p0 = false;
        X3();
        return this.v0 + this.x0;
    }

    public final boolean q1(Canvas canvas) {
        boolean z = this.Qb;
        float f = 1.0f;
        be9 be9Var = this.O;
        if (z) {
            be9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.Y4 || !n2()) {
            return false;
        }
        if (be9Var.a > 0.0f) {
            E3();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (be9Var.a > 0.0f ? 1 : (be9Var.a == 0.0f ? 0 : -1));
        fe2 fe2Var = this.Ab;
        if (i <= 0 && fe2Var.x0 && this.L == null && !this.Qb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + fe2Var.j0);
            if (fe2Var.h) {
                f = fe2Var.L1;
            }
            be9Var.e(canvas, f);
            canvas.restore();
        } else {
            if (fe2Var.h) {
                f = fe2Var.L1;
            }
            be9Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final void q2(int i, int i2, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                break;
            }
            ab7 ab7Var = (ab7) arrayList.get(i4);
            if (i >= ab7Var.n && i < ab7Var.r) {
                this.A0 = i4;
                l3();
                try {
                    yc6 f3 = f3();
                    f3.c = true;
                    f3.d(ab7Var.e, i, 0.0f);
                    ab7Var.e.getSelectionPath(i, i2, f3);
                    f3.a();
                    float f = ab7Var.w + ab7Var.h;
                    if (i2 >= ab7Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            ab7 ab7Var2 = (ab7) arrayList.get(i5);
                            int i6 = ab7Var2.r - ab7Var2.n;
                            yc6 f32 = f3();
                            f32.c = true;
                            float f2 = f + ab7Var2.f;
                            f32.d(ab7Var2.e, 0, f2);
                            f = f2 + ab7Var2.w + ab7Var2.h;
                            ab7Var2.e.getSelectionPath(0, i2 - ab7Var2.n, f32);
                            f32.a();
                            if (i2 < (ab7Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.B0) {
                        this.B6 = true;
                        this.C6 = 2500;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.m3 = -1;
        this.n3 = -1;
    }

    public final void q3(boolean z, boolean z2, boolean z3) {
        db7 db7Var;
        if (z || !z3 || (db7Var = this.T5) == null || !db7Var.a0) {
            CheckBoxBase checkBoxBase = this.m1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.l1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            u97 u97Var = this.lb;
            float f = 0.0f;
            if (u97Var.e == z2) {
                if (u97Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    u97Var.d = f;
                    u97Var.f = false;
                    return;
                }
                return;
            }
            u97Var.e = z2;
            u97Var.f = z3;
            if (z3) {
                u97Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                u97Var.d = f;
            }
            u97Var.a();
            yd2 yd2Var = u97Var.m;
            if (yd2Var != null) {
                yd2Var.invalidate();
                if (yd2Var.getParent() != null) {
                    ((ViewGroup) yd2Var.getParent()).invalidate();
                }
            }
        }
    }

    public final void r0(yd2 yd2Var) {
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

    public final void r1(Canvas canvas, gu9 gu9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (gu9Var != null && f > 0.0f && gu9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.o0, this.u0);
            gu9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean r3(boolean z) {
        xi7 xi7Var;
        yd2 yd2Var;
        if (this.T5.V2()) {
            Drawable t = this.U0.t();
            if (t instanceof fb9) {
                final fb9 fb9Var = (fb9) t;
                String C0 = this.T5.C0();
                TLRPC.TL_messages_stickerSet o0 = sy6.d0(this.d6).o0(C0);
                if (o0 == null) {
                    sy6.d0(this.d6).e1(C0, true, true);
                    return false;
                }
                int D0 = this.T5.D0();
                if ("🎰".equals(this.T5.C0())) {
                    if (D0 >= 0 && D0 <= 64) {
                        dxa dxaVar = (dxa) fb9Var;
                        if (dxaVar.V0 == null && !dxaVar.W0) {
                            int i = D0 - 1;
                            int T = dxa.T(i & 3);
                            int T2 = dxa.T((i >> 2) & 3);
                            int T3 = dxa.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            dxaVar.c1 = T;
                            dxaVar.d1 = T2;
                            dxaVar.e1 = T3;
                            db7 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            dxaVar.W0 = true;
                            yd2Var = this;
                            Utilities.e.b(new p85(dxaVar, o0, i2, messageObject, yd2Var, z, (byte) 5));
                        } else {
                            yd2Var = this;
                        }
                        if (yd2Var.T5.P3()) {
                            fb9Var.O(Integer.MAX_VALUE, yd2Var.Hb);
                        }
                        yd2Var.T5.n1 = false;
                    } else {
                        yd2Var = this;
                    }
                    if (fb9Var.n0 == null && !fb9Var.Z0 && o0.documents.size() > 0) {
                        dxa dxaVar2 = (dxa) fb9Var;
                        if (dxaVar2.n0 == null && !dxaVar2.Z0) {
                            dxaVar2.Z0 = true;
                            Utilities.e.b(new de7(dxaVar2, o0, yd2Var.getMessageObject().K1, yd2Var.getMessageObject(), yd2Var, (byte) 27));
                            return true;
                        }
                    }
                } else {
                    if (fb9Var.n0 == null && !fb9Var.Z0 && o0.documents.size() > 0) {
                        TLRPC.Document document = o0.documents.get(0);
                        xf4.H(this.d6);
                        File L = xf4.L(document, null, true, true);
                        if (fb9Var.n0 == null && !fb9Var.Z0) {
                            final String y2 = bm.y2(L, 0);
                            if (TextUtils.isEmpty(y2)) {
                                lt3.q(this.d6).a(xf4.s(null, document), this.T5, this);
                                xf4.H(this.d6).Z(document, o0, 1, 1);
                            } else {
                                fb9Var.Z0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final fb9 fb9Var2 = fb9Var;
                                                String str = y2;
                                                if (fb9Var2.X0) {
                                                    bm.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            fb9 fb9Var3 = fb9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    fb9Var3.Z0 = false;
                                                                    if (!fb9Var3.W0 && fb9Var3.X0) {
                                                                        fb9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    fb9Var3.g();
                                                                    fb9Var3.E();
                                                                    fb9Var3.t();
                                                                    return;
                                                                default:
                                                                    fb9Var3.W0 = false;
                                                                    if (!fb9Var3.Z0 && fb9Var3.X0) {
                                                                        fb9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                fb9Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (fb9Var2.V0 != null) {
                                                    i3 = fb9Var2.V0.a[0];
                                                }
                                                if (fb9Var2.V0 != null) {
                                                    int i4 = fb9Var2.V0.a[1];
                                                }
                                                bm.f3(new mi7(fb9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final fb9 fb9Var3 = fb9Var;
                                                fb9Var3.n0 = RLottieNative.b(y2, fb9Var3.e, null, null);
                                                bm.f3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        fb9 fb9Var32 = fb9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                fb9Var32.Z0 = false;
                                                                if (!fb9Var32.W0 && fb9Var32.X0) {
                                                                    fb9Var32.y(true);
                                                                    return;
                                                                }
                                                                fb9Var32.g();
                                                                fb9Var32.E();
                                                                fb9Var32.t();
                                                                return;
                                                            default:
                                                                fb9Var32.W0 = false;
                                                                if (!fb9Var32.Z0 && fb9Var32.X0) {
                                                                    fb9Var32.y(true);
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
                        lt3.q(this.d6).v(this);
                    }
                    if (D0 >= 0 && D0 < o0.documents.size()) {
                        if (!z && this.T5.P3() && (xi7Var = (xi7) oj7.s1(this.d6).D3.get(C0)) != null && xi7Var.b == D0) {
                            fb9Var.O(xi7Var.a, this.Hb);
                        }
                        TLRPC.Document document2 = o0.documents.get(Math.max(D0, 0));
                        xf4.H(this.d6);
                        File L2 = xf4.L(document2, null, true, true);
                        if (fb9Var.V0 == null && !fb9Var.W0) {
                            final String y22 = bm.y2(L2, 0);
                            if (TextUtils.isEmpty(y22)) {
                                lt3.q(this.d6).a(xf4.s(null, document2), this.T5, this);
                                xf4.H(this.d6).Z(document2, o0, 1, 1);
                                this.T5.n1 = false;
                            } else {
                                if (z && fb9Var.R == null && fb9Var.S == null && fb9Var.Q == null) {
                                    fb9Var.K = (byte) 2;
                                    fb9Var.Y0 = true;
                                }
                                fb9Var.W0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final fb9 fb9Var2 = fb9Var;
                                                String str = y22;
                                                if (fb9Var2.X0) {
                                                    bm.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            fb9 fb9Var32 = fb9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    fb9Var32.Z0 = false;
                                                                    if (!fb9Var32.W0 && fb9Var32.X0) {
                                                                        fb9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    fb9Var32.g();
                                                                    fb9Var32.E();
                                                                    fb9Var32.t();
                                                                    return;
                                                                default:
                                                                    fb9Var32.W0 = false;
                                                                    if (!fb9Var32.Z0 && fb9Var32.X0) {
                                                                        fb9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                fb9Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (fb9Var2.V0 != null) {
                                                    i3 = fb9Var2.V0.a[0];
                                                }
                                                if (fb9Var2.V0 != null) {
                                                    int i4 = fb9Var2.V0.a[1];
                                                }
                                                bm.f3(new mi7(fb9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final fb9 fb9Var3 = fb9Var;
                                                fb9Var3.n0 = RLottieNative.b(y22, fb9Var3.e, null, null);
                                                bm.f3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        fb9 fb9Var32 = fb9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                fb9Var32.Z0 = false;
                                                                if (!fb9Var32.W0 && fb9Var32.X0) {
                                                                    fb9Var32.y(true);
                                                                    return;
                                                                }
                                                                fb9Var32.g();
                                                                fb9Var32.E();
                                                                fb9Var32.t();
                                                                return;
                                                            default:
                                                                fb9Var32.W0 = false;
                                                                if (!fb9Var32.Z0 && fb9Var32.X0) {
                                                                    fb9Var32.y(true);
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
                        lt3.q(this.d6).v(this);
                        this.T5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.C0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0(yd2 yd2Var) {
        eza ezaVar;
        if (yd2Var != null && (ezaVar = yd2Var.ia) != null) {
            int i = (Integer) ezaVar.k.get(yd2Var);
            if (i == null) {
                i = 0;
            }
            this.ja = i;
            eza ezaVar2 = this.ia;
            if (ezaVar2 != null) {
                ezaVar2.k.put(this, i);
            }
        }
    }

    public final void s1(Canvas canvas) {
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
            en9 en9Var = gyb.mm;
            if (en9Var == null) {
                en9Var = new en9((byte) 3);
                f5 = 255.0f;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, hp2.o(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                en9Var.b = radialGradient;
                Paint paint = new Paint();
                en9Var.c = paint;
                en9Var.d = new Matrix();
                paint.setShader(radialGradient);
                gyb.mm = en9Var;
            } else {
                f5 = 255.0f;
            }
            float r = hmVar.r();
            float s = hmVar.s();
            float f19 = this.Tb;
            Paint paint2 = (Paint) en9Var.c;
            Matrix matrix = (Matrix) en9Var.d;
            f3 = 2.0f;
            f4 = 0.10666667f;
            if (((int) r) + (((int) s) << 12) + (((int) f18) << 24) != 0) {
                matrix.reset();
                float f20 = f18 / 100.0f;
                matrix.setTranslate(r, s);
                matrix.preScale(f20, f20);
                ((RadialGradient) en9Var.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f19 * f5));
            canvas.drawCircle(r, s, f18, paint2);
        } else {
            f3 = 2.0f;
            f4 = 0.10666667f;
            f5 = 255.0f;
        }
        float O = bm.O(1.5f) + hmVar.L0 + M;
        float O2 = bm.O(1.5f) + hmVar.M0 + M;
        float w = (hmVar.w() - bm.O(1.5f)) - M;
        float x = (hmVar.x() - bm.O(1.5f)) - M;
        RectF rectF = this.f4;
        rectF.set(O, O2, w, x);
        if (this.Sb == 1.0f && (this.R1 || getVideoTranscriptionProgress() <= 0.0f)) {
            i = -1;
        } else {
            int alpha = gyb.e2.getAlpha();
            Paint paint3 = gyb.e2;
            float f21 = this.Sb;
            if (!this.R1) {
                f6 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f6 = 1.0f;
            }
            paint3.setAlpha((int) (f21 * f6 * alpha));
            i = alpha;
        }
        epc epcVar = this.gc;
        if (epcVar != null && epcVar.j) {
            float f22 = hmVar.L0;
            float f23 = hmVar.M0;
            epcVar.setBounds((int) f22, (int) f23, (int) (f22 + hmVar.N0), (int) (f23 + hmVar.O0));
            this.gc.draw(canvas);
        }
        int alpha2 = gyb.e2.getAlpha();
        float strokeWidth = gyb.e2.getStrokeWidth();
        if (this.Sb == 1.0f) {
            f7 = this.T5.b0;
        } else {
            f7 = this.cc;
        }
        if (f2 > 0.0f) {
            float width = rectF.width() / f3;
            gyb.e2.setStrokeWidth((0.5f * strokeWidth * this.Tb) + strokeWidth);
            gyb.e2.setAlpha((int) (alpha2 * this.Tb * 0.3f));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, gyb.e2);
            gyb.e2.setAlpha(alpha2);
            double d = ((-360.0f) * f7) + 180.0f;
            f8 = 0.0f;
            float f24 = f2;
            double d2 = width;
            this.Xb = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
            this.Yb = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            gyb.g2.setColor(-1);
            Paint paint4 = gyb.g2;
            float min = Math.min(1.0f, f24) * f5;
            if (!this.R1) {
                f10 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f10 = 1.0f;
            }
            paint4.setAlpha((int) (min * f10));
            canvas.drawCircle(this.Xb, this.Yb, (bm.M(3.0f) * this.Ub) + (bm.M(5.0f) * f24) + bm.M(3.0f), gyb.g2);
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
                i = gyb.e2.getAlpha();
            }
            float f27 = alpha2;
            gyb.e2.setAlpha((int) ((1.0f - this.bc) * f27));
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, gyb.e2);
            gyb.e2.setAlpha((int) (f27 * this.bc));
            canvas.drawArc(rectF, -90.0f, this.ac * 360.0f, false, gyb.e2);
            i = i;
        } else {
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, gyb.e2);
        }
        if (i != -1) {
            gyb.e2.setAlpha(i);
        }
        gyb.e2.setStrokeWidth(strokeWidth);
    }

    public final void s2() {
        sd2 sd2Var = this.kb;
        if (sd2Var != null && sd2Var.m()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void s3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            jp7 jp7Var = this.Uc;
            fe2 fe2Var = this.Ab;
            if (jp7Var != null && jp7Var.h) {
                this.cd = 0.0f;
            } else {
                float f = i2 + i4 + fe2Var.j0;
                this.cd = f - ((int) f);
            }
            drawable.setBounds((int) (i + fe2Var.h0), (int) (i2 + fe2Var.k0), (int) (i + i3 + fe2Var.i0), (int) (i2 + i4 + fe2Var.j0));
            if (drawable == this.Q6) {
                this.N8.set(drawable.getBounds());
            }
        }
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
        va7 va7Var = this.L;
        if ((va7Var != null && (va7Var.c != 0 || va7Var.a != 0)) || ((this.x && !db7.T4(this.T5.k)) || this.V7 == null || this.W7 == null)) {
            va7 va7Var2 = this.L;
            if (va7Var2 != null) {
                int i = va7Var2.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return;
                }
            }
            this.O.getClass();
        }
        invalidate();
    }

    public void setAnimationOffsetX(float f) {
        if (this.Ud != f) {
            this.Ud = f;
            i4();
        }
    }

    public void setAvatar(db7 db7Var) {
        if (db7Var != null) {
            if (!this.J6 && !h2()) {
                this.Da = null;
                return;
            }
            Drawable drawable = db7Var.m2;
            ImageReceiver imageReceiver = this.F7;
            if (drawable != null) {
                imageReceiver.g0(drawable);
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
                imageReceiver.V(this.Ba, ad0Var, null, bf6.e(360928), 1, false);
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
                if (chat.signature_profiles && db7.B0(db7Var.k) != 1271266957) {
                    long n = si3.n(db7Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = db7Var.K1;
                    if (i >= 0) {
                        TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(n));
                        ad0Var.q(X1);
                        imageReceiver.U(X1, ad0Var, null);
                        return;
                    }
                    TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-n));
                    ad0Var.p(M0);
                    imageReceiver.U(M0, ad0Var, null);
                    return;
                }
                ad0Var.p(this.Ca);
                imageReceiver.U(this.Ca, ad0Var, null);
            } else if (db7Var.s4()) {
                TLRPC.Photo photo = db7Var.V0;
                if (photo != null) {
                    imageReceiver.d0(vt5.i(xf4.x(photo.sizes, bm.M(50.0f), false, null, true), db7Var.V0), "50_50", ad0Var, null, null, 0);
                }
            } else {
                this.Da = null;
                ad0Var.j(db7Var.a1(), null, null, null);
                imageReceiver.d0(null, null, ad0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.setBackgroundTopY(boolean):void");
    }

    public void setDelegate(sd2 sd2Var) {
        this.kb = sd2Var;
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
            c4();
            if (this.F4) {
                this.H4.o = A2();
            } else {
                this.G4.p = A2();
            }
            invalidate();
            if (getParent() != null) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setImageCoords(RectF rectF) {
        z3(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public void setInstantButtonPressed(boolean z) {
        e61 e61Var = this.H2;
        if (e61Var == null) {
            e61Var = new e61(this);
            this.H2 = e61Var;
        }
        this.G2 = z;
        e61Var.c(z);
    }

    public void setInvalidateListener(Runnable runnable) {
        this.Yc = runnable;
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

    public void setMessageObjectInternal(defpackage.db7 r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.setMessageObjectInternal(db7):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.Xc = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        c4();
        if (this.F4) {
            this.H4.o = A2();
        } else {
            this.G4.p = A2();
        }
        invalidate();
    }

    public void setResourcesProvider(cyb cybVar) {
        this.ic = cybVar;
        this.N.b = cybVar;
        RadialProgress2 radialProgress2 = this.Q0;
        if (radialProgress2 != null) {
            radialProgress2.F = cybVar;
        }
        RadialProgress2 radialProgress22 = this.R0;
        if (radialProgress22 != null) {
            radialProgress22.F = cybVar;
        }
        kx9 kx9Var = this.g3;
        if (kx9Var != null) {
            kx9Var.n = cybVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.Wd = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        jo4.a(this, z);
    }

    public void setScrimReaction(Integer num) {
        this.O.z = num;
    }

    public void setSelectedBackgroundProgress(float f) {
        this.rb = f;
        invalidate();
    }

    public void setShowTopic(boolean z) {
        if (this.fd != z) {
            this.fd = z;
            s2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.Td != f) {
            this.Td = f;
            i4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.lc;
            if (i >= arrayList.size()) {
                break;
            }
            ((fza) arrayList.get(i)).invalidateSelf();
            i++;
        }
        bb7 bb7Var = this.p3;
        if (bb7Var != null && bb7Var.f != null) {
            for (int i2 = 0; i2 < this.p3.f.size(); i2++) {
                ab7 ab7Var = (ab7) this.p3.f.get(i2);
                for (int i3 = 0; i3 < ab7Var.y.size(); i3++) {
                    ((fza) ab7Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            for (int i4 = 0; i4 < getMessageObject().B2.size(); i4++) {
                ab7 ab7Var2 = (ab7) getMessageObject().B2.get(i4);
                for (int i5 = 0; i5 < ab7Var2.y.size(); i5++) {
                    ((fza) ab7Var2.y.get(i5)).invalidateSelf();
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

    @Override
    public final void t(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.t(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void t0(yd2 yd2Var) {
        yd2Var.I3(this.Kc, this.Mc, this.Nc, this.Oc, this.Pc, this.L0, this.M0, this.vb, this.wb, this.Lc);
    }

    public final void t1(Canvas canvas, Integer num, float f, boolean z) {
        va7 va7Var = this.L;
        if (va7Var != null) {
            int i = va7Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        be9 be9Var = this.O;
        be9Var.getClass();
        be9Var.A = f;
        be9Var.B = z;
        be9Var.d(canvas, this.Ab.L1, num);
    }

    public final void t2() {
        if (this.K != null && getParent() != null) {
            ((ViewGroup) getParent()).invalidate();
        }
        invalidate();
    }

    public final void t3() {
        this.B6 = true;
        this.C6 = 1000;
        this.E6 = System.currentTimeMillis();
        invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            invalidate();
            s2();
        }
    }

    public final void u0() {
        if (this.p7 == null) {
            this.p7 = new ImageReceiver[3];
            this.q7 = new ad0[3];
            this.r7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.p7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.p7[i].q0(bm.M(12.0f));
                    this.q7[i] = new ad0((cyb) null);
                    this.q7[i].s(bm.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void u1(uu1 uu1Var, Canvas canvas, int i, Integer num, float f) {
        va7 va7Var = this.L;
        if (va7Var != null) {
            int i2 = va7Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        be9 be9Var = this.O;
        be9Var.getClass();
        be9Var.A = f;
        be9Var.f(uu1Var, canvas, i, num);
    }

    public final boolean u2() {
        ya7 ya7Var;
        if (v2() && (ya7Var = this.K) != null && this.L != null && !ya7Var.b && !ya7Var.i) {
            return true;
        }
        return false;
    }

    public final void u3(byte[] bArr) {
        db7 db7Var = this.U5;
        if (db7Var == null) {
            db7Var = this.T5;
        }
        if (db7Var == null) {
            this.r3 = null;
            return;
        }
        ra9 ra9Var = this.r3;
        if (ra9Var == null || !ra9Var.f || !Arrays.equals(ra9Var.g, bArr)) {
            this.r3 = new ra9(this, db7Var.f1(), bArr);
        }
        this.B0 = true;
    }

    public final int v0(int i, db7 db7Var) {
        TLRPC.Document F0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        hd2 hd2Var;
        hd2 hd2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = db7Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            F0 = messageMedia.document;
            this.N1 = F0;
        } else if (db7Var.D == 0) {
            TLRPC.MessageMedia o1 = db7.o1(db7Var.k);
            if (o1 == null) {
                webPage = null;
            } else {
                webPage = o1.webpage;
            }
            if (webPage == null) {
                F0 = null;
            } else {
                F0 = webPage.document;
            }
            this.N1 = F0;
        } else {
            F0 = db7Var.F0();
            this.N1 = F0;
        }
        int i4 = 0;
        if (F0 != null) {
            double d = 0.0d;
            if (db7.S4(F0)) {
                D1();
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
                gyb.H2.measureText("00:00");
                this.a7 = i3 - bm.M(18.0f);
                a3(db7Var);
                int M = bm.M(174.0f) + this.S9;
                if (!this.R1) {
                    this.g7 = Math.min(i3, M + ((int) Math.ceil(gyb.H2.measureText(bm.h0((int) d, true, false)))));
                }
                this.H4.m = db7Var;
                return 0;
            } else if (db7.M4(this.N1)) {
                this.M1 = (byte) 4;
                if (!db7Var.q5()) {
                    b4();
                    String j0 = bm.j0(this.N1.size, false, false);
                    this.i3 = (int) Math.ceil(gyb.w2.measureText(j0));
                    this.h3 = new StaticLayout(j0, gyb.w2, this.i3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (db7.L3(this.N1)) {
                D1();
                this.M1 = (byte) 5;
                int M2 = i3 - bm.M(92.0f);
                if (M2 < 0) {
                    M2 = bm.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(db7Var.z1(true).replace('\n', ' '), gyb.I2, i6 - bm.M(12.0f), truncateAt);
                hd2 hd2Var3 = this.N4;
                TextPaint textPaint = gyb.I2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                hd2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.N4.d.getLineCount() > 0) {
                    this.N4.e = -((int) Math.ceil(hd2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.N4.d.getLineWidth(0);
                    if (bm.M(104.0f) + lineWidth > this.g7) {
                        this.g7 = bm.M(104.0f) + lineWidth;
                    }
                }
                this.N4.f = new StaticLayout(TextUtils.ellipsize(db7Var.x1(true).replace('\n', ' '), gyb.J2, i6, truncateAt), gyb.J2, i6, alignment, 1.0f, 0.0f, false);
                if (this.N4.f.getLineCount() > 0) {
                    this.N4.g = -((int) Math.ceil(hd2Var.f.getLineLeft(0)));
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
                int ceil = (int) Math.ceil(gyb.H2.measureText(bm.l0(i7, i7)));
                this.a7 = this.g7 - bm.M(28.0f);
                return ceil;
            } else if (db7.u3(this.N1, db7Var.B2())) {
                this.M1 = (byte) 2;
                if (!db7Var.q5()) {
                    String M0 = ki6.M0(2131753956, "AttachGif");
                    this.F3 = (int) Math.ceil(gyb.w2.measureText(M0));
                    TextPaint textPaint2 = gyb.w2;
                    int i8 = this.F3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.A3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = bm.j0(this.N1.size, false, false);
                    this.i3 = (int) Math.ceil(gyb.w2.measureText(j02));
                    this.h3 = new StaticLayout(j02, gyb.w2, this.i3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.N1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.N1.mime_type.toLowerCase().startsWith("video/mp4"))) || db7.Y2(this.N1)) {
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
                String C = xf4.C(this.N1);
                if (C.length() == 0) {
                    C = ki6.M0(2131753960, "AttachDocument");
                }
                StaticLayout c = nab.c(C, gyb.A2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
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
                int min = Math.min(i9 - bm.M(30.0f), (int) Math.ceil(gyb.w2.measureText("000.0 mm / ".concat(bm.j0(this.N1.size, false, false)))));
                this.F3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(bm.j0(this.N1.size, false, false) + " " + xf4.B(this.N1), gyb.w2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.F3 < 0) {
                        this.F3 = bm.M(10.0f);
                    }
                    this.A3 = new StaticLayout(ellipsize2, gyb.w2, this.F3 + bm.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                if (this.O1) {
                    this.h4 = xf4.x(db7Var.p0, 320, false, null, false);
                    this.i4 = xf4.x(db7Var.p0, 40, false, null, false);
                    if (this.T5.z3() || (lt3.q(this.d6).l() & 1) == 0) {
                        this.h4 = null;
                    }
                    TLRPC.PhotoSize photoSize2 = this.h4;
                    if (photoSize2 != null && photoSize2 != this.i4) {
                        BitmapDrawable bitmapDrawable = this.T5.I1;
                        if (bitmapDrawable != null) {
                            this.i4 = null;
                            this.j4 = bitmapDrawable;
                        }
                        photoSize = photoSize2;
                    } else {
                        this.h4 = null;
                        hm hmVar = this.U0;
                        hmVar.G0 = true;
                        hmVar.H0 = true;
                    }
                    this.k4 = "86_86_b";
                    this.U0.Z(vt5.f(photoSize, db7Var.n0), "86_86", vt5.f(this.i4, db7Var.n0), this.k4, this.j4, 0L, null, db7Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void v1(Canvas canvas, boolean z) {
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
        ya7 ya7Var;
        if ((!this.V8 || z) && this.W8 != 0) {
            va7 va7Var = this.L;
            if (va7Var == null || (ya7Var = this.K) == null || !ya7Var.i || va7Var.h) {
                boolean Q3 = this.T5.Q3();
                fe2 fe2Var = this.Ab;
                if (Q3) {
                    float M2 = fe2Var.j1 - bm.M(40.0f);
                    this.i9 = M2;
                    ya7 ya7Var2 = this.K;
                    if (ya7Var2 != null) {
                        this.i9 = (ya7Var2.m.e - this.Ud) + M2;
                    }
                } else {
                    float M3 = bm.M(8.0f) + fe2Var.k1;
                    this.i9 = M3;
                    ya7 ya7Var3 = this.K;
                    if (ya7Var3 != null) {
                        this.i9 = (ya7Var3.m.g - this.Ud) + M3;
                    }
                    if (v2()) {
                        this.i9 = Math.min(this.i9, getCompactRight() - bm.M(32.0f));
                    }
                }
                float f7 = 0.0f;
                if (this.W8 == 4) {
                    this.j9 = bm.M(6.0f);
                } else {
                    float M4 = (this.j7 + fe2Var.j0) - bm.M(41.0f);
                    this.j9 = M4;
                    db7 db7Var = this.T5;
                    if (db7Var.D == 19 && db7Var.v2 < this.T9) {
                        M4 -= bm.M(22.0f);
                        this.j9 = M4;
                    }
                    ya7 ya7Var4 = this.K;
                    if (ya7Var4 != null) {
                        xa7 xa7Var = ya7Var4.m;
                        float f8 = M4 + xa7Var.h;
                        this.j9 = f8;
                        if (xa7Var.j) {
                            this.j9 = f8 - getTranslationY();
                        }
                    }
                    if (this.T5.S5()) {
                        be9 be9Var = this.O;
                        be9Var.getClass();
                        if (this.Qb) {
                            this.j9 -= (1.0f - getVideoTranscriptionProgress()) * be9Var.i(fe2Var.L1);
                        } else if (be9Var.a > 0.0f) {
                            this.j9 -= be9Var.i(fe2Var.L1);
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
                if (!this.T5.Q3() && this.Qb && !this.R1) {
                    if (this.J6) {
                        M = (bm.e3(this.c7, w2()) - bm.u) * 0.7f;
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
                    if (v2()) {
                        float compactRight = getCompactRight() - bm.M(32.0f);
                        this.i9 = bm.U1(Math.min(this.U0.w() + bm.M(8.0f), compactRight), Math.min(this.i9 + f5, compactRight), getVideoTranscriptionProgress());
                    }
                }
                int i3 = 1;
                this.X8 = true;
                if (this.W8 == 3) {
                    if (!this.x || db7.T4(this.T5.k)) {
                        T0(canvas, 1.0f);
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
                E3();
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
                        canvas.drawPath(path4, Z1(1.0f, 2));
                        canvas.drawPath(this.f9, Z1(1.0f, 1));
                    } else {
                        canvas.drawPath(path4, Z1(1.0f, 1));
                        canvas.drawPath(this.f9, Z1(1.0f, 2));
                    }
                } else {
                    f3 = 16.0f;
                    f4 = 2.0f;
                    float M9 = bm.M(16.0f);
                    float M10 = bm.M(16.0f);
                    if (this.Z8) {
                        i3 = 2;
                    }
                    canvas.drawRoundRect(rectF, M9, M10, Z1(1.0f, i3));
                }
                byte b2 = this.W8;
                if (b2 == 2) {
                    Drawable b22 = b2("drawableGoIcon");
                    rg0.s(b22, (this.i9 + bm.M(f3)) - (b22.getIntrinsicWidth() / f4), (this.j9 + bm.M(f3)) - (b22.getIntrinsicHeight() / f4));
                    b22.draw(canvas);
                } else {
                    float f16 = this.i9;
                    if (b2 == 4) {
                        int M11 = (int) (f16 + bm.M(f3));
                        int M12 = (int) (this.j9 + bm.M(f3));
                        Drawable b23 = b2("drawableCloseIcon");
                        int intrinsicWidth = b23.getIntrinsicWidth() / 2;
                        int intrinsicHeight = b23.getIntrinsicHeight() / 2;
                        b23.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                        rg0.s(b23, this.i9 + bm.M(4.0f), this.j9 + bm.M(4.0f));
                        canvas.save();
                        canvas.scale(0.65f, 0.65f, b23.getBounds().centerX(), b23.getBounds().centerY());
                        b23.draw(canvas);
                        canvas.restore();
                        if (this.Y8 == 5) {
                            Drawable b24 = b2("drawableMoreIcon");
                            int intrinsicWidth2 = b24.getIntrinsicWidth() / 2;
                            int intrinsicHeight2 = b24.getIntrinsicHeight() / 2;
                            b24.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                            rg0.s(b24, this.i9 + bm.M(4.0f), this.j9 + bm.M(34.0f));
                            b24.draw(canvas);
                        }
                    } else {
                        int M13 = (int) (f16 + bm.M(f3));
                        int M14 = (int) (this.j9 + bm.M(f3));
                        Drawable b25 = b2("drawableShareIcon");
                        int intrinsicWidth3 = b25.getIntrinsicWidth() / 2;
                        int intrinsicHeight3 = b25.getIntrinsicHeight() / 2;
                        b25.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                        rg0.s(b25, this.i9 + bm.M(4.0f), this.j9 + bm.M(4.0f));
                        b25.draw(canvas);
                    }
                }
                if (i2 != i) {
                    canvas.restoreToCount(i2);
                }
            }
        }
    }

    public final boolean v2() {
        db7 db7Var;
        if (w2() && (db7Var = this.T5) != null && !db7Var.Q3()) {
            return true;
        }
        return false;
    }

    public final void v3(CharacterStyle characterStyle) {
        int i;
        int i2;
        int i3;
        int i4;
        db7 db7Var = this.U5;
        if (db7Var == null) {
            db7Var = this.T5;
        }
        this.B0 = false;
        ArrayList arrayList = this.A4;
        if (db7Var != null && db7Var.k.message != null && characterStyle != null) {
            if (this.p3 != null && !TextUtils.isEmpty(db7Var.z)) {
                CharSequence charSequence = db7Var.z;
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
                            ab7 ab7Var = (ab7) this.p3.f.get(i6);
                            if (i4 >= ab7Var.n && i4 < ab7Var.r) {
                                this.A0 = i6;
                                this.B0 = false;
                                l3();
                                try {
                                    yc6 f3 = f3();
                                    f3.d(ab7Var.e, i4, 0.0f);
                                    ab7Var.e.getSelectionPath(i4, i3, f3);
                                    if (i3 >= ab7Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.p3.f.size(); i7++) {
                                            ab7 ab7Var2 = (ab7) this.p3.f.get(i7);
                                            int i8 = ab7Var2.r - ab7Var2.n;
                                            yc6 f32 = f3();
                                            f32.d(ab7Var2.e, 0, ab7Var2.w);
                                            ab7Var2.e.getSelectionPath(0, i3 - ab7Var2.n, f32);
                                            if (i3 < (ab7Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = db7Var.v;
            if ((charSequence2 instanceof Spanned) && db7Var.B2 != null) {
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
                    for (int i10 = 0; i10 < db7Var.B2.size(); i10++) {
                        ab7 ab7Var3 = (ab7) db7Var.B2.get(i10);
                        if (i2 >= ab7Var3.n && i2 < ab7Var3.r) {
                            this.A0 = i10;
                            this.B0 = false;
                            l3();
                            try {
                                yc6 f33 = f3();
                                f33.d(ab7Var3.e, i2, 0.0f);
                                ab7Var3.e.getSelectionPath(i2, i, f33);
                                if (i >= ab7Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < db7Var.B2.size(); i11++) {
                                        ab7 ab7Var4 = (ab7) db7Var.B2.get(i11);
                                        int i12 = ab7Var4.r - ab7Var4.n;
                                        yc6 f34 = f3();
                                        f34.d(ab7Var4.e, 0, ab7Var4.w);
                                        ab7Var4.e.getSelectionPath(0, i - ab7Var4.n, f34);
                                        if (i < (ab7Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                cg4.g(e2, true);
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
                l3();
                invalidate();
            }
        } else if (!arrayList.isEmpty()) {
            this.A0 = -1;
            this.B0 = false;
            l3();
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        zv9 zv9Var;
        hq8 hq8Var;
        tp8 tp8Var;
        td2 td2Var;
        td2 td2Var2;
        td2 td2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.J2;
            if (drawable != drawableArr[0] && drawable != this.B3 && drawable != drawableArr[1]) {
                be2 be2Var = this.Y0;
                if (be2Var != null) {
                    zv9Var = be2Var.x;
                } else {
                    zv9Var = null;
                }
                if (drawable == zv9Var || drawable == this.Y2 || drawable == this.cb || ((drawable != null && (((td2Var = this.Bc) != null && drawable == td2Var.k) || (((td2Var2 = this.Cc) != null && drawable == td2Var2.k) || ((td2Var3 = this.id) != null && drawable == td2Var3.k)))) || ((this.O != null && (drawable instanceof io)) || (drawable instanceof qh6)))) {
                    return true;
                }
                ee2 ee2Var = this.x2;
                if (ee2Var == null || (tp8Var = ee2Var.l) == null || (drawable != tp8Var && drawable != tp8Var.a)) {
                    ArrayList arrayList = this.T4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        xd2 xd2Var = (xd2) obj;
                        if (xd2Var.w != drawable && ((hq8Var = xd2Var.x) == null || (drawable != hq8Var && drawable != hq8Var.a && drawable != hq8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean w() {
        if (this.T5.u2() && !this.T5.O0 && this.ea == 0.0f && this.V0.n() != null) {
            return false;
        }
        return true;
    }

    public final void w1(Canvas canvas, bb7 bb7Var, Path path, boolean z, float f, float f2, float f3) {
        CornerPathEffect cornerPathEffect;
        float f4;
        int i;
        if (!path.isEmpty() && f2 > 0.0f) {
            RectF rectF = this.nd;
            path.computeBounds(rectF, false);
            canvas.save();
            canvas.scale(f, f, rectF.centerX(), rectF.centerY());
            this.od.setColor(gyb.p1(f2 * f3, this.ud));
            Paint paint = this.od;
            if (z) {
                cornerPathEffect = yc6.c();
            } else {
                cornerPathEffect = null;
            }
            paint.setPathEffect(cornerPathEffect);
            canvas.drawPath(path, this.od);
            canvas.clipRect(rectF);
            canvas.clipPath(path);
            float f5 = 1.0f / f;
            canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
            ArrayList arrayList = bb7Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ab7 ab7Var = (ab7) obj;
                StaticLayout staticLayout = ab7Var.e;
                if (staticLayout != null) {
                    TextPaint paint2 = staticLayout.getPaint();
                    int color = paint2.getColor();
                    paint2.setColor(gyb.p1(f3, hp2.f(f2, hp2.o(color, 255), this.vd)));
                    canvas.save();
                    if (ab7Var.n()) {
                        float f6 = bb7Var.e;
                        if (ab7Var.J) {
                            i = bm.M(10.0f);
                        } else {
                            i = 0;
                        }
                        f4 = f6 - i;
                    } else {
                        f4 = 0.0f;
                    }
                    canvas.translate(-f4, ab7Var.r(bb7Var.f, this.Ab) + this.cd + ab7Var.f);
                    ab7Var.e.draw(canvas);
                    canvas.restore();
                    paint2.setColor(color);
                }
            }
            canvas.restore();
        }
    }

    public final boolean w2() {
        db7 db7Var = this.T5;
        if (db7Var != null) {
            return db7Var.R2();
        }
        return gyb.g1(this.ic);
    }

    public final void w3(int i) {
        db7 db7Var = this.U5;
        if (db7Var == null) {
            db7Var = this.T5;
        }
        if (db7Var == null) {
            this.r3 = null;
            return;
        }
        ra9 ra9Var = this.r3;
        if (ra9Var == null || !ra9Var.e || ra9Var.c != (-i)) {
            this.r3 = new ra9(this, db7Var.f1(), i);
        }
        this.B0 = true;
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
            this.D2 = bm.M(33.0f);
            CharSequence charSequence = this.z2;
            if (charSequence == null) {
                byte b = this.y2;
                if (b == 12) {
                    charSequence = ki6.M0(2131747450, null);
                } else if (b == 1) {
                    charSequence = ki6.M0(2131747454, null);
                } else if (b == 29) {
                    charSequence = ki6.M0(2131747451, null);
                } else if (b == 13) {
                    charSequence = ki6.M0(2131745235, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = ki6.M0(2131747428, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = ki6.M0(2131747458, null);
                } else if (b == 10) {
                    charSequence = ki6.M0(2131747455, null);
                } else if (b == 2) {
                    charSequence = ki6.M0(2131747442, null);
                } else if (b == 3) {
                    charSequence = ki6.M0(2131747429, null);
                } else if (b == 5) {
                    charSequence = ki6.M0(2131743111, null);
                } else if (b == 6) {
                    charSequence = ki6.M0(2131747456, null);
                } else if (b == 7) {
                    charSequence = ki6.M0(2131747426, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = ki6.M0(2131742921, null);
                    } else if (b == 14) {
                        charSequence = ki6.M0(2131743113, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = ki6.M0(2131752893, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = ki6.M0(2131747431, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = ki6.M0(2131743096, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = ki6.M0(2131753333, null);
                        } else if (b == 20) {
                            charSequence = ki6.M0(2131747446, null);
                        } else if (b == 21) {
                            charSequence = ki6.M0(2131754215, null);
                        } else if (b == 23) {
                            charSequence = ki6.M0(2131747427, null);
                        } else if (b == 24) {
                            charSequence = ki6.M0(2131747449, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.fe;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.d6).getCurrentTime()) {
                                    charSequence = ki6.M0(2131747443, null);
                                    z = false;
                                } else {
                                    if (this.fe.sold_out) {
                                        charSequence = ki6.M0(2131747444, null);
                                    } else {
                                        charSequence = ki6.M0(2131747445, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new ip2(2131231122, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = ki6.M0(2131747425, null);
                            }
                        } else if (b == 27) {
                            charSequence = ki6.M0(2131748801, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = ki6.M0(2131743112, null);
                        } else {
                            charSequence = ki6.M0(2131748914, null);
                        }
                    } else {
                        charSequence = ki6.M0(2131753603, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) db7.o1(this.T5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = ki6.M0(2131742920, null);
                    } else {
                        charSequence = ki6.M0(2131742921, null);
                    }
                }
            }
            if (this.T5.s4() && this.g7 < (measureText = (int) (gyb.G2.measureText(charSequence, 0, charSequence.length()) + bm.M(75.0f)))) {
                this.g7 = measureText;
            }
            int M = this.g7 - bm.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, gyb.G2, M, TextUtils.TruncateAt.END), gyb.G2, bm.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            if (this.T5.s4()) {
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

    public final void x1(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, float f2, float f3, float f4, boolean z6, boolean z7) {
        float photoBottom;
        float f5;
        float f6;
        float f7;
        int M;
        int M2;
        int i;
        Drawable b2;
        Drawable drawable;
        int u0;
        float f8;
        db7 db7Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.M1 != 7 || ((db7Var = this.T5) != null && db7Var.h4())) {
            photoBottom = getPhotoBottom() + this.w0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.O.i(this.Ab.L1) + bm.M(this.J ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - bm.M(8.5f);
        db7 db7Var2 = this.T5;
        float M4 = (db7Var2 == null || !db7Var2.O2()) ? 0.0f : bm.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            wo7 wo7Var = gyb.y3;
            if (N3()) {
                if (this.T5.T5()) {
                    f5 = 1.0f;
                    u0 = gyb.u0(gyb.Tc, this.ic);
                    int i2 = this.i7;
                    f8 = z5 ? 24.0f : 22.0f;
                    wo7Var.getClass();
                    f7 = 4.0f;
                    rg0.s(wo7Var, ((i2 - bm.M(f8)) - bm.M(12.0f)) + M4, (M3 - bm.M(12.0f)) + f2);
                    wo7Var.setAlpha((int) (this.n4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    u0 = gyb.u0(gyb.ed, this.ic);
                    int i3 = this.i7;
                    f8 = z5 ? 24.0f : 22.0f;
                    wo7Var.getClass();
                    rg0.s(wo7Var, ((i3 - bm.M(f8)) - bm.M(12.0f)) + M4, (M3 - bm.M(12.0f)) + f2);
                    wo7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                u0 = gyb.u0(gyb.yb, this.ic);
                wo7Var.getClass();
                f6 = 18.5f;
                rg0.s(wo7Var, (this.i7 - bm.M(18.5f)) - bm.M(12.0f), ((f3 - bm.M(8.5f)) - bm.M(12.0f)) + f2);
                wo7Var.setAlpha((int) (f10 * 255.0f));
            }
            wo7Var.a(u0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, wo7Var.getBounds().centerX(), wo7Var.getBounds().centerY());
            }
            wo7Var.draw(canvas);
            wo7Var.setAlpha(255);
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
            if (N3()) {
                if (z6) {
                    canvas.save();
                }
                if (this.T5.T5()) {
                    drawable = b2("drawableMsgStickerCheck");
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
                        rg0.s(gyb.z3, (this.i7 - bm.M(z5 ? 28.3f : 26.3f)) - gyb.z3.getIntrinsicWidth(), (M3 - gyb.z3.getIntrinsicHeight()) + f2);
                    } else {
                        rg0.s(gyb.z3, (this.i7 - bm.M(z5 ? 23.5f : 21.5f)) - gyb.z3.getIntrinsicWidth(), (M3 - gyb.z3.getIntrinsicHeight()) + f2);
                    }
                    gyb.z3.setAlpha((int) (this.n4 * 255.0f * f10));
                    drawable = gyb.z3;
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
                    b2 = b2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    rg0.s(b2, ((this.i7 - bm.M(22.5f)) - b2.getIntrinsicWidth()) + M4, ((f3 - bm.M((this.F || this.E) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
                } else {
                    b2 = b2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    rg0.s(b2, ((this.i7 - bm.M(f6)) - b2.getIntrinsicWidth()) + M4, ((f3 - bm.M((this.F || this.E) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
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
            if (N3()) {
                Drawable b22 = this.T5.T5() ? b2("drawableMsgStickerHalfCheck") : gyb.A3;
                rg0.s(b22, ((this.i7 - bm.M(z5 ? 23.5f : 21.5f)) - b22.getIntrinsicWidth()) + M4, (M3 - b22.getIntrinsicHeight()) + f2);
                b22.setAlpha((int) (this.n4 * 255.0f * f10));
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
                rg0.s(b23, (this.i7 - bm.M(18.0f)) - b23.getIntrinsicWidth(), ((f3 - bm.M((this.F || this.E) ? 9.0f : 8.0f)) - b23.getIntrinsicHeight()) + f2);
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
            boolean N3 = N3();
            int i4 = this.i7;
            if (N3) {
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
            int alpha = gyb.Z1.getAlpha();
            gyb.Z1.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, bm.M(f5), bm.M(f5), gyb.Z1);
            gyb.Z1.setAlpha(alpha);
            rg0.s(gyb.d4, bm.M(6.0f) + i, f12 + bm.M(2.0f));
            gyb.d4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, gyb.d4.getBounds().centerX(), gyb.d4.getBounds().centerY());
            }
            gyb.d4.draw(canvas);
            gyb.d4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final boolean x2() {
        db7 db7Var;
        int i;
        if (v2() && !this.E && (i = (db7Var = this.T5).D) != 16 && i != 27 && !db7Var.i3() && !this.T5.s4()) {
            db7 db7Var2 = this.T5;
            if (db7Var2.G != null || db7Var2.a1() != 0 || this.T5.k.post) {
                va7 va7Var = this.L;
                if (va7Var == null || (va7Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void x3(String str) {
        y3(false, -1, str, false);
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.y():void");
    }

    public final void y0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.y0(long, long):void");
    }

    public void y1(float r18, android.graphics.Canvas r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.y1(float, android.graphics.Canvas, boolean):void");
    }

    public final boolean y2() {
        if (this.T5 != null && this.K == null && !this.E5 && x2() && I2()) {
            return true;
        }
        return false;
    }

    public final boolean y3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.y3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final void z(int i, int i2, int i3) {
        int l1;
        boolean z;
        int i4;
        boolean z2;
        gu9 gu9Var;
        boolean z3;
        if (this.T5.s4()) {
            this.g7 = bm.M(31.0f) + i3;
        } else if (l4()) {
            this.g7 = bm.M(31.0f) + i3;
        } else {
            be9 be9Var = this.O;
            if (!be9Var.p) {
                l1 = be9Var.r;
            } else {
                l1 = this.T5.l1();
            }
            boolean z4 = false;
            if (!be9Var.p) {
                if (i - l1 >= i2 && !this.T5.w2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.U1) {
                    this.v0 = bm.M(14.0f) + this.v0;
                }
            } else if ((this.v1 || ((!this.R1 || this.T5.s4()) && !i2() && !this.S1 && !this.T1 && !this.U1)) && i - l1 >= i2 && !this.T5.w2) {
                z = false;
            } else {
                z = true;
            }
            if (this.T5.I4()) {
                z = true;
            }
            if (be9Var.p && (gu9Var = this.T5.y2) != null) {
                ArrayList arrayList = gu9Var.h;
                ArrayList arrayList2 = gu9Var.g;
                if (!arrayList2.isEmpty() && !gu9Var.d && !gu9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((ys9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((bt9) o40.h(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            db7 db7Var = this.T5;
            if ((db7Var.F2 && be9Var.p) || ((db7Var.J2 && be9Var.p) || db7Var.x3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (be9Var.p && S2() && !TextUtils.isEmpty(this.T5.z) && !this.w1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!y2()) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.v0 = bm.M(i4) + this.v0;
                    this.h7 = true;
                }
                int M = bm.M(31.0f) + Math.max(i3, l1);
                this.g7 = M;
                boolean Q3 = this.T5.Q3();
                int i6 = this.S9;
                if (Q3) {
                    i6 += bm.M(17.0f);
                }
                this.g7 = g37.e(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - l1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.g7 = bm.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.g7 = bm.M(31.0f) + Math.max(i3, l1 + i2);
                }
            }
            if (v2()) {
                this.g7 = bm.M(31.0f) + i;
            }
        }
    }

    public final void z0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = ut5.z().t(xf4.C(document));
        if (t != null) {
            y0(t[0], t[1]);
        } else {
            y0(this.T5.H0, document.size);
        }
    }

    public final void z1(android.graphics.Canvas r43, float r44, boolean r45, float r46, android.text.StaticLayout r47, float r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.z1(android.graphics.Canvas, float, boolean, float, android.text.StaticLayout, float, boolean):void");
    }

    public final boolean z2(db7 db7Var) {
        int i = db7.o1(this.T5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.d6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - db7Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - db7Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public final void z3(float f, float f2, float f3, float f4) {
        hm hmVar = this.U0;
        hmVar.i0(f, f2, f3, f4);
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
        this.N3 = (int) ds1.y(hmVar.N0, bm.M(48.0f), 2.0f, f);
        int y = (int) ds1.y(hmVar.O0, bm.M(48.0f), 2.0f, hmVar.M0);
        this.O3 = y;
        int i2 = this.N3;
        int i3 = this.O3;
        this.Q0.o(i2, y, bm.M(48.0f) + i2, bm.M(48.0f) + i3);
    }

    @Override
    public final void E(float f, int i) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        if (this.T5 != null) {
            Runnable runnable = this.Xc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Yc;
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
        ca7 ca7Var = this.Q6;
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
                ca7Var.q((int) (i + f), i3, i2, (int) f, this.vb, this.wb, this.E, (this.F && this.Ab.A0 == 1.0f) ? false : true);
                ca7Var.u = k2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.N0;
        ca7Var.q((int) (i + f2), i3, i2, (int) f2, this.vb, this.wb, this.E, (this.F && this.Ab.A0 == 1.0f) ? false : true);
        ca7Var.u = k2();
    }

    public yd2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
