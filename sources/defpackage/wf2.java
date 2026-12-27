package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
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
public class wf2 extends ai0 implements rga, tz5, ax3, xpd, a38, ag4, rw5, x66 {
    public static final float[] Ee = new float[8];
    public static TextPaint Fe;
    public static TextPaint Ge;
    public static TextPaint He;
    public static TextPaint Ie;
    public static TextPaint Je;
    public int A0;
    public boolean A1;
    public cg2 A2;
    public int A3;
    public final mj6 A4;
    public float A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public float A9;
    private Path Aa;
    public float Ab;
    public float Ac;
    public String Ad;
    public int Ae;
    public int B0;
    public boolean B1;
    public byte B2;
    public int B3;
    public int B4;
    public float B5;
    public boolean B6;
    public int B7;
    public hjb B8;
    public float B9;
    public final float[] Ba;
    public int Bb;
    public vg7[] Bc;
    public fj6 Bd;
    public float Be;
    public int C0;
    public boolean C1;
    public CharSequence C2;
    public int C3;
    public final ArrayList C4;
    public int C5;
    public boolean C6;
    public int C7;
    public int C8;
    public float C9;
    public StaticLayout Ca;
    public int Cb;
    public boolean Cc;
    private final Path Cd;
    public final go Ce;
    public int D0;
    public long D1;
    public int D2;
    public StaticLayout D3;
    public final ArrayList D4;
    public int D5;
    public boolean D6;
    public int D7;
    public e4a D8;
    public boolean D9;
    public int Da;
    public int Db;
    public boolean Dc;
    public final RectF Dd;
    public TL_stars.StarGift De;
    public boolean E0;
    public boolean E1;
    public int E2;
    public hp E3;
    public wn6 E4;
    public boolean E5;
    public boolean E6;
    public int E7;
    public eod E8;
    public boolean E9;
    public String Ea;
    public boolean Eb;
    public int Ec;
    public Paint Ed;
    public boolean F0;
    public boolean F1;
    public int F2;
    public hp F3;
    public ArrayList F4;
    public String F5;
    public int F6;
    public boolean F7;
    public eod F8;
    public boolean F9;
    public StaticLayout Fa;
    public final boolean Fb;
    public float Fc;
    private final Path Fd;
    public final Rect G0;
    public byte G1;
    public int G2;
    public StaticLayout G3;
    public CharacterStyle G4;
    public TLRPC.Message G5;
    public float G6;
    public final Rect G7;
    public int G8;
    public float G9;
    public int Ga;
    public float Gb;
    public float Gc;
    public float Gd;
    public boolean H;
    public int H0;
    public float H1;
    public boolean H2;
    public long H3;
    private Path H4;
    public boolean H5;
    public long H6;
    public boolean H7;
    public int H8;
    public float H9;
    public String Ha;
    public final dg2 Hb;
    public boolean Hc;
    public float Hd;
    public boolean I;
    public int I0;
    public boolean I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public int I5;
    public boolean I6;
    public final kf2 I7;
    public ov8 I8;
    public StaticLayout I9;
    public TLRPC.User Ia;
    public boolean Ib;
    public Drawable Ic;
    public float Id;
    public boolean J;
    public int J0;
    public byte J1;
    public boolean J2;
    public eod J3;
    public final lf2 J4;
    public int J5;
    public boolean J6;
    public final je0 J7;
    public boolean J8;
    public int J9;
    public TLRPC.Chat Ja;
    public boolean Jb;
    public Paint Jc;
    public float Jd;
    public boolean K;
    public int K0;
    public float K1;
    public p71 K2;
    public eod K3;
    public final yga K4;
    public boolean K5;
    public boolean K6;
    public boolean K7;
    public boolean K8;
    private Path K9;
    public TLRPC.FileLocation Ka;
    public boolean Kb;
    private final Path Kc;
    public int Kd;
    public boolean L;
    public int L0;
    public int L1;
    public int L2;
    public eod L3;
    public final w7 L4;
    public boolean L5;
    public boolean L6;
    public boolean L7;
    public boolean L8;
    public final StaticLayout[] L9;
    public String La;
    public final go Lb;
    public boolean Lc;
    public int Ld;
    public boolean M;
    public boolean M0;
    public int M1;
    public final Drawable[] M2;
    public boolean M3;
    public int M4;
    public float M5;
    public boolean M6;
    public boolean M7;
    public boolean M8;
    public int M9;
    public Object Ma;
    public x94 Mb;
    public float Mc;
    public int Md;
    public qh7 N;
    public boolean N0;
    public long N1;
    public final tf2[] N2;
    public boolean N3;
    public int N4;
    public boolean N5;
    public boolean N6;
    public final ImageReceiver N7;
    public int N8;
    public boolean N9;
    public long Na;
    public boolean Nb;
    public float Nc;
    public th7 Nd;
    public nh7 O;
    public int O0;
    public long O1;
    public final int[] O2;
    public boolean O3;
    public boolean O4;
    public final ArrayList O5;
    public boolean O6;
    public int O7;
    public int O8;
    public float O9;
    public String Oa;
    public final jf2 Ob;
    public qf2 Oc;
    public boolean Od;
    public boolean P;
    public int P0;
    public byte P1;
    public final RectF P2;
    public boolean P3;
    public cf2 P4;
    public gf2 P5;
    public int P6;
    public Drawable[] P7;
    public int P8;
    public int P9;
    public nn Pa;
    public int Pb;
    public qf2 Pc;
    public boolean Pd;
    public final gra Q;
    public float Q0;
    public TLRPC.Document Q1;
    public final int[] Q2;
    public int Q3;
    public df2 Q4;
    public int Q5;
    public vf2 Q6;
    public int[] Q7;
    public final Rect Q8;
    public int Q9;
    public nn Qa;
    public int Qb;
    public CharSequence Qc;
    public long Qd;
    public final km9 R;
    public boolean R0;
    public boolean R1;
    public float R2;
    public int R3;
    public StaticLayout R4;
    public boolean R5;
    public int R6;
    public Drawable R7;
    public final RectF R8;
    public final float[] R9;
    public TLRPC.User Ra;
    public float Rb;
    public boolean Rc;
    public long Rd;
    public final c95 S;
    public boolean S0;
    public t63 S1;
    public SpannableStringBuilder S2;
    public int S3;
    public double S4;
    public boolean S5;
    public boolean S6;
    public Drawable S7;
    private final Path S8;
    public float S9;
    public TLRPC.User Sa;
    public boolean Sb;
    public boolean Sc;
    public long Sd;
    public final e95 T;
    public final RadialProgress2 T0;
    public int T1;
    public boolean T2;
    public int T3;
    public int T4;
    public int T5;
    public vg7 T6;
    public int T7;
    public final float[] T8;
    public float T9;
    public TLRPC.Chat Ta;
    public ValueAnimator Tb;
    public int Tc;
    public final RectF Td;
    public boolean U;
    public final RadialProgress2 U0;
    public boolean U1;
    public boolean U2;
    public int U3;
    public int U4;
    public r8b U5;
    public vg7 U6;
    public boolean U7;
    public go U8;
    public StaticLayout U9;
    public String Ua;
    public byte Ub;
    public boolean Uc;
    public final RectF Ud;
    public long V;
    public boolean V0;
    public boolean V1;
    public long V2;
    public boolean V3;
    public final ArrayList V4;
    public boolean V5;
    public int V6;
    public boolean V7;
    public fj6 V8;
    public int V9;
    public String Va;
    public final jf2 Vb;
    public int Vc;
    public boolean Vd;
    public eod W;
    public final int[] W0;
    public boolean W1;
    public boolean W2;
    public boolean W3;
    public final ArrayList W4;
    public vh7 W5;
    public int W6;
    public boolean W7;
    public wn6 W8;
    public int W9;
    public boolean Wa;
    public final SparseArray Wb;
    public qf2 Wc;
    public final RectF Wd;
    public final kf2 X0;
    public boolean X1;
    public boolean X2;
    public boolean X3;
    public float X4;
    public vh7 X5;
    public int X6;
    public CheckBoxBase X7;
    public ArrayList X8;
    public int X9;
    public boolean Xa;
    public boolean Xb;
    public Drawable Xc;
    public boolean Xd;
    public final ImageReceiver Y0;
    public boolean Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public qh7 Y5;
    public int Y6;
    public StaticLayout Y7;
    public boolean Y8;
    public int Y9;
    public boolean Ya;
    public boolean Yb;
    public final AtomicReference Yc;
    public eod Yd;
    public ColorMatrixColorFilter Z0;
    public int Z1;
    public mf2 Z2;
    public int Z3;
    public int Z4;
    public boolean Z5;
    public int Z6;
    public StaticLayout Z7;
    public byte Z8;
    public CharSequence Z9;
    public wn Za;
    public float Zb;
    public long Zc;
    public qj9 Zd;
    public fj6 a0;
    public final je0 a1;
    public int a2;
    public int a3;
    public int a4;
    public float a5;
    public boolean a6;
    public boolean a7;
    public final AtomicReference a8;
    public boolean a9;
    public boolean aa;
    public wn ab;
    public float ac;
    public int ad;
    public int ae;
    public CornerPathEffect b0;
    public zf2 b1;
    public int b2;
    public e4a b3;
    public int b4;
    public boolean b5;
    public boolean b6;
    public ice b7;
    public final ImageReceiver b8;
    public byte b9;
    public boolean ba;
    public wn bb;
    public float bc;
    public int bd;
    public Paint be;
    public int c0;
    public me1 c1;
    public int c2;
    public boolean c3;
    public byte c4;
    public boolean c5;
    public boolean c6;
    public ice c7;
    public int c8;
    public boolean c9;
    public Paint ca;
    public wn cb;
    public float cc;
    public int cd;
    public Paint ce;
    public long d0;
    public Paint d1;
    public int d2;
    public boolean d3;
    public int d4;
    public boolean d5;
    public jp5 d6;
    public int d7;
    public int d8;
    public boolean d9;
    Path da;
    public wn db;
    public long dc;
    public int dd;
    public final p71 de;
    public boolean e;
    public eod e0;
    public qj9 e1;
    public int e2;
    public int e3;
    public boolean e4;
    public boolean e5;
    public AnimatorSet e6;
    public boolean e7;
    public float e8;
    public boolean e9;
    public g6a ea;
    public p71 eb;
    public float ec;
    public float ed;
    public float ee;
    public boolean f;
    public fj6 f0;
    public Paint f1;
    public int f2;
    public e4a f3;
    public boolean f4;
    public boolean f5;
    public final int f6;
    public boolean f7;
    public int f8;
    public byte f9;
    private Path fa;
    public p71 fb;
    public float fc;
    public float fd;
    public Paint fe;
    public CornerPathEffect g0;
    public Paint g1;
    public float g2;
    public int g3;
    public boolean g4;
    public boolean g5;
    public final int g6;
    public boolean g7;
    public int g8;
    public boolean g9;
    public final float[] ga;
    public p71 gb;
    public boolean gc;
    public g70 gd;
    public Paint ge;
    public int h;
    public int h0;
    public Paint h1;
    public float h2;
    public e4a h3;
    public final RectF h4;
    public boolean h5;
    public boolean h6;
    public float h7;
    public int h8;
    private Path h9;
    public final hf2 ha;
    public float hb;
    public float hc;
    public t5f hd;
    public float he;
    public f2e i0;
    public bnb i1;
    public int i2;
    public boolean i3;
    public final RectF i4;
    public boolean i5;
    public int i6;
    public int i7;
    public int i8;
    private Path i9;
    private Path ia;
    public float ib;
    public float ic;
    public boolean id;
    public int ie;
    public int j0;
    public boolean j1;
    public StaticLayout j2;
    public final y5a j3;
    public TLObject j4;
    public int j5;
    public byte[] j6;
    public int j7;
    public int j8;
    public float[] j9;
    public final float[] ja;
    public e4a jb;
    public float jc;
    public boolean jd;
    public th7 je;
    public gzb k0;
    public float k1;
    public StaticLayout k2;
    public StaticLayout k3;
    public TLRPC.PhotoSize k4;
    public float k5;
    public byte[] k6;
    public boolean k7;
    public boolean k8;
    public float[] k9;
    public r8b ka;
    private Path kb;
    public int kc;
    public lw7 kd;
    public float ke;
    public int l0;
    public float l1;
    public float l2;
    public int l3;
    public TLRPC.PhotoSize l4;
    public boolean l5;
    public boolean l6;
    public int l7;
    public boolean l8;
    public float l9;
    public float la;
    public final RectF lb;
    public boolean lc;
    public boolean ld;
    public float le;
    public long m0;
    public boolean m1;
    public float m2;
    public int m3;
    public BitmapDrawable m4;
    public boolean m5;
    public boolean m6;
    public int m7;
    public boolean m8;
    public float m9;
    public float ma;
    public final RectF mb;
    public final ug7 mc;
    public final ef2 md;
    public final l02 me;
    public je4 n;
    public int n0;
    public boolean n1;
    public float n2;
    public boolean n3;
    public String n4;
    public float n5;
    public boolean n6;
    public CheckBoxBase[] n7;
    public boolean n8;
    public float n9;
    public float na;
    public int nb;
    public yje nc;
    public Runnable nd;
    public RectF ne;
    public p71 o0;
    public CheckBoxBase o1;
    public float o2;
    public bg2 o3;
    public String o4;
    public int o5;
    public boolean o6;
    public u16 o7;
    public boolean o8;
    public float o9;
    public float oa;
    public float ob;
    public nf2 oc;
    public Runnable od;
    private final Path oe;
    public nn p0;
    public CheckBoxBase p1;
    public boolean p2;
    public int p3;
    public boolean p4;
    public TLRPC.Poll p5;
    public boolean p6;
    public wn6 p7;
    public go p8;
    public StaticLayout p9;
    public q8b pa;
    public float pb;
    public krd pc;
    public int pd;
    public ColorFilter[] pe;
    public boolean q0;
    public boolean q1;
    public p71 q2;
    public int q3;
    public float q4;
    public ArrayList q5;
    public boolean q6;
    public float q7;
    public float q8;
    public int q9;
    public Integer qa;
    public int qb;
    public final boolean qc;
    public int qd;
    public int[] qe;
    public boolean r;
    public int r0;
    public boolean r1;
    public StaticLayout r2;
    public int r3;
    public float r4;
    public int r5;
    public boolean r6;
    public long r7;
    public float r8;
    public boolean r9;
    private Path ra;
    public pf2 rb;
    public final ta7 rc;
    public boolean rd;
    public Paint re;
    public mm1 s;
    public int s0;
    public float s1;
    public StaticLayout s2;
    public th7 s3;
    public long s4;
    public xwd s5;
    public boolean s6;
    public ImageReceiver[] s7;
    public TLRPC.PhotoSize s8;
    public boolean s9;
    public float[] sa;
    public final og7 sb;
    public final ArrayList sc;
    public float sd;
    public boolean se;
    public int t0;
    public long t1;
    public StaticLayout t2;
    public th7 t3;
    public long t4;
    public go t5;
    public boolean t6;
    public je0[] t7;
    public int t8;
    public boolean t9;
    public final float ta;
    public int tb;
    public final Stack tc;
    public Paint td;
    public boolean te;
    public int u0;
    public int u1;
    public StaticLayout u2;
    public bj9 u3;
    public boolean u4;
    public int u5;
    public boolean u6;
    public boolean[] u7;
    public Drawable u8;
    public StaticLayout u9;
    public float ua;
    public int ub;
    private final Path uc;
    public Drawable ud;
    public boolean ue;
    public yf2 v0;
    public ye0 v1;
    public float v2;
    public CharSequence v3;
    public boolean v4;
    public int v5;
    public boolean v6;
    public StaticLayout v7;
    public ms9 v8;
    public final RectF v9;
    public float va;
    public int vb;
    public sa7 vc;
    public boolean vd;
    public final RectF ve;
    public final e09 w;
    public ag2 w0;
    public hr2 w1;
    public float w2;
    public th7 w3;
    public ao w4;
    public boolean w5;
    public boolean w6;
    public qo w7;
    public ms9 w8;
    public p71 w9;
    public StaticLayout wa;
    public int wb;
    public final ef2 wc;
    public jzb wd;
    public boolean we;
    public boolean x;
    public int x0;
    public kx4 x1;
    public boolean x2;
    public int x3;
    public qj6 x4;
    public boolean x5;
    public boolean x6;
    public boolean x7;
    public ms9 x8;
    public RectF x9;
    public int xa;
    public int xb;
    public final ef2 xc;
    public int xd;
    public float xe;
    public final bp0 y;
    public int y0;
    public boolean y1;
    public RectF y2;
    public float y3;
    public sh7 y4;
    public float y5;
    public boolean y6;
    public int y7;
    public ms9 y8;
    public hp0 y9;
    public String ya;
    public float yb;
    public long yc;
    public qf2 yd;
    public float ye;
    public int z0;
    public boolean z1;
    public xf2 z2;
    public float z3;
    public int z4;
    public int z5;
    public long z6;
    public int z7;
    public ms9 z8;
    public int z9;
    public r8b za;
    public boolean zb;
    public float zc;
    public StaticLayout zd;
    public int ze;

    public wf2(Context context, int i, boolean z, ta7 ta7Var, krd krdVar) {
        super(context);
        boolean z2;
        this.f = true;
        this.w = new e09((byte) 0);
        d93 d93Var = d93.h;
        this.y = new bp0(0, this, d93Var, 380L, false);
        gra graVar = new gra(null);
        this.Q = graVar;
        this.R = new km9(this, graVar);
        this.S = new c95(this);
        this.T = new e95(this);
        this.G0 = new Rect();
        this.K0 = -1;
        this.L0 = -1;
        this.W0 = new int[4];
        this.M2 = new Drawable[2];
        this.N2 = new tf2[2];
        this.O2 = new int[2];
        this.P2 = new RectF();
        this.Q2 = new int[]{16842910, 16842919};
        this.p3 = -1;
        this.q3 = -1;
        this.h4 = new RectF();
        this.i4 = new RectF();
        this.q4 = 1.0f;
        this.r4 = 1.0f;
        this.z4 = -1;
        this.A4 = new mj6(this);
        this.C4 = new ArrayList();
        this.D4 = new ArrayList();
        this.H4 = new Path();
        this.V4 = new ArrayList();
        this.W4 = new ArrayList();
        this.Y4 = -1;
        this.Z4 = -1;
        this.b5 = true;
        this.O5 = new ArrayList();
        this.i6 = -1;
        this.J6 = true;
        this.O6 = true;
        this.P6 = 511;
        this.j7 = 100;
        this.G7 = new Rect();
        this.a8 = new AtomicReference();
        this.Q8 = new Rect();
        this.R8 = new RectF();
        this.S8 = new Path();
        this.T8 = new float[8];
        this.v9 = new RectF();
        this.L9 = new StaticLayout[2];
        this.R9 = new float[2];
        this.aa = true;
        this.ga = new float[2];
        this.ha = new hf2(this);
        this.ia = new Path();
        this.ja = new float[8];
        this.ta = 1.0f;
        this.Aa = new Path();
        this.Ba = new float[8];
        this.lb = new RectF();
        this.mb = new RectF();
        if (Build.VERSION.SDK_INT == 28) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Fb = z2;
        this.Gb = 1.0f;
        this.Hb = new dg2(this);
        this.Lb = new go(200L, this, d93.g);
        this.Ob = new jf2(this, (byte) 0);
        this.Vb = new jf2(this, (byte) 1);
        this.Wb = new SparseArray();
        this.kc = -1;
        this.mc = new ug7();
        this.sc = new ArrayList();
        this.tc = new Stack();
        this.uc = new Path();
        this.wc = new ef2(this, (byte) 2);
        this.xc = new ef2(this, (byte) 3);
        this.Ec = -1;
        this.Hc = false;
        this.Kc = new Path();
        this.Yc = new AtomicReference();
        this.Zc = -1L;
        this.ld = false;
        this.md = new ef2(this, (byte) 0);
        this.vd = true;
        this.Cd = new Path();
        this.Dd = new RectF();
        this.Fd = new Path();
        this.Md = -1;
        this.Td = new RectF();
        this.Ud = new RectF();
        this.Wd = new RectF();
        this.de = new p71(this);
        this.he = 1.0f;
        this.me = new l02(Float.class, "animationOffsetX", (byte) 1);
        this.oe = new Path();
        this.ve = new RectF();
        this.Ce = new go(this, 0L, 240L, d93Var);
        this.g6 = i;
        this.pc = krdVar;
        graVar.b = krdVar;
        this.qc = z;
        this.rc = ta7Var;
        if (ta7Var == null) {
            this.rc = new ta7(context, (byte) 24);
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
        this.sb = drawable;
        kf2 kf2Var = new kf2(this);
        this.I7 = kf2Var;
        kf2Var.C1 = true;
        kf2Var.p0(an.M(21.0f));
        this.J7 = new je0((krd) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b8 = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.p0(an.M(4.0f));
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.N7 = imageReceiver2;
        imageReceiver2.C1 = true;
        imageReceiver2.p0(an.M(26.1f));
        this.f6 = cx3.q(i).k();
        this.a1 = new je0((krd) null);
        kf2 kf2Var2 = new kf2(this, this);
        this.X0 = kf2Var2;
        kf2Var2.C1 = true;
        kf2Var2.p0 = true;
        kf2Var2.k1 = this;
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.Y0 = imageReceiver3;
        imageReceiver3.C1 = true;
        imageReceiver3.p0 = true;
        this.T0 = new RadialProgress2(this, krdVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, krdVar);
        this.U0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(an.M(15.0f));
        lf2 lf2Var = new lf2(this, this);
        this.J4 = lf2Var;
        lf2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        go goVar = new go(125L, 600L, d93Var);
        obj.v = goVar;
        obj.w = 1.0f;
        go goVar2 = new go(150L, d93.f);
        obj.B = goVar2;
        obj.J = false;
        if (yga.N == null) {
            yga.N = new Paint(1);
            yga.O = new Paint(1);
            Paint paint = yga.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            yga.O.setStyle(style);
        }
        this.K4 = obj;
        obj.k = this;
        obj.n = this;
        goVar2.a = this;
        goVar.a = this;
        this.L4 = new w7(this, (byte) 1);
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
        drawable2.n = krdVar;
        drawable2.j = this;
        this.j3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static StaticLayout O1(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3, int i4) {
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
        return xjb.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, an.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static boolean P2(qf2 qf2Var, float f, float f2) {
        RectF rectF = qf2Var.d;
        if (f >= rectF.left - an.M(6.0f) && f <= rectF.right + an.M(6.0f) && f2 >= rectF.top - an.M(4.0f) && f2 <= rectF.bottom + an.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static int Q1(nh7 nh7Var) {
        int i = 0;
        if (nh7Var != null) {
            if ((nh7Var.l & 2) == 0) {
                i = an.M(4.0f);
            }
            if ((nh7Var.l & 1) == 0) {
                return an.M(4.0f) + i;
            }
        }
        return i;
    }

    public static int R1(StaticLayout staticLayout) {
        if (staticLayout.getLineCount() <= 0) {
            return 0;
        }
        return (int) Math.ceil(staticLayout.getLineWidth(0));
    }

    public static void S3(mf2 mf2Var, th7 th7Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (th7Var != null) {
            ArrayList arrayList = th7Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    mf2Var.f(((sh7) arrayList.get(0)).e, z);
                    return;
                }
                mf2Var.b = ord.i2;
                CharSequence charSequence = th7Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = an.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = mf2Var.b;
                if (textPaint == null) {
                    textPaint = mf2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                mf2Var.f(staticLayout, z);
                return;
            }
        }
        mf2Var.f(null, z);
    }

    public static android.graphics.PointF W1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.W1(int, int, int, int):android.graphics.PointF");
    }

    public static void a1(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((an.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static boolean a3(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static int[] d2(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        gqd gqdVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof nce) && (gqdVar = ((nce) characterStyle).a) != null && (messageEntity = gqdVar.d) != null) {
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

    public static String e4(vh7 vh7Var, vh7 vh7Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!vh7Var.w1 && !vh7Var.C4() && !vh7.m4(vh7Var.k) && !vh7.p5(vh7Var.k)) {
            if (!vh7Var.r1 || vh7Var.k.date != 2147483646) {
                if (vh7Var.V != 0) {
                    return qo6.T(vh7Var.V) + ", " + qo6.D0().o0().format(vh7Var.V * 1000);
                } else if (vh7Var.k2) {
                    return qo6.T(vh7Var2.k.date) + ", " + qo6.D0().o0().format(vh7Var2.k.date * 1000);
                } else if (z) {
                    if (kq7.w1(vh7Var.K1).r4.m0.f) {
                        if (i == 0 && vh7Var.k3()) {
                            i = ConnectionsManager.getInstance(vh7Var.K1).getCurrentTime();
                        }
                        return qo6.L(i);
                    }
                    return qo6.M0(2131751133, null) + " " + qo6.D0().o0().format(vh7Var2.k.date * 1000);
                } else if (vh7Var.o2 && (messageFwdHeader = (message = vh7Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(vh7.r1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = vh7Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return qo6.O(i2);
                } else {
                    return qo6.D0().o0().format(vh7Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static SpannableStringBuilder f4(CharSequence charSequence) {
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

    private long getAuthorBotVerificationId() {
        vh7 vh7Var;
        TLRPC.User user = this.Ia;
        if (user != null) {
            return dm3.c(user);
        }
        if (this.Ja != null && (vh7Var = this.W5) != null && vh7.E0(vh7Var.k) != 1271266957 && this.Ja.signature_profiles) {
            long n = dm3.n(this.W5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.g6;
            if (i >= 0) {
                TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(n));
                if (b2 != null) {
                    return dm3.c(b2);
                }
            } else {
                TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-n));
                if (O0 != null) {
                    return dm3.c(O0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.Ia;
        if (user != null) {
            return zfe.r(user);
        }
        TLRPC.Chat chat = this.Ja;
        vh7 vh7Var = this.W5;
        if (chat != null) {
            if (vh7Var != null && vh7.E0(vh7Var.k) != 1271266957 && this.Ja.signature_profiles) {
                long n = dm3.n(this.W5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.g6;
                if (i >= 0) {
                    TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(n));
                    if (b2 != null) {
                        return zfe.r(b2);
                    }
                } else {
                    TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-n));
                    if (O0 != null) {
                        return O0.title;
                    }
                }
            }
            return this.Ja.title;
        } else if (vh7Var != null && vh7Var.C4()) {
            return this.W5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        vh7 vh7Var;
        TLRPC.User user = this.Ia;
        if (user != null) {
            Long i = zfe.i(user);
            TLRPC.User user2 = this.Ia;
            if (i != null) {
                TLRPC.EmojiStatus emojiStatus = user2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return i;
            } else if (user2.premium) {
                return a.b.getDrawable(2131232322).mutate();
            } else {
                return null;
            }
        } else if (this.Ja != null && (vh7Var = this.W5) != null && vh7.E0(vh7Var.k) != 1271266957 && this.Ja.signature_profiles) {
            long n = dm3.n(this.W5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.g6;
            if (i2 >= 0) {
                TLRPC.User b2 = kq7.w1(i3).b2(Long.valueOf(n));
                if (b2 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = b2.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return zfe.i(b2);
            }
            TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = O0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(dm3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (C2()) {
            return an.M(24.0f);
        }
        if (Z3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return an.M(f);
    }

    private static TextPaint getCompactAdminPaint() {
        TextPaint textPaint = Je;
        if (textPaint == null) {
            textPaint = new TextPaint(ord.O2);
            Je = textPaint;
        }
        textPaint.setTypeface(ord.O2.getTypeface());
        Je.setTextSize(ord.O2.getTextSize() - an.M(1.5f));
        return Je;
    }

    private float getCompactAfterTextTimeX() {
        int M;
        int compactLeft = getCompactLeft();
        if (this.k7) {
            M = 0;
        } else {
            M = this.W5.v2 + an.M(6.0f);
        }
        return compactLeft + M;
    }

    private float getCompactAfterTextTimeY() {
        int lineBaseline;
        ArrayList arrayList = this.W5.C2;
        sh7 sh7Var = (sh7) w50.g(1, arrayList);
        StaticLayout staticLayout = sh7Var.e;
        if (staticLayout != null && staticLayout.getLineCount() != 0 && this.U9.getLineCount() != 0) {
            int lineCount = sh7Var.e.getLineCount() - 1;
            dg2 dg2Var = this.Hb;
            float r = sh7Var.r(arrayList, dg2Var) + this.x0 + sh7Var.f + dg2Var.k0;
            boolean z = this.k7;
            StaticLayout staticLayout2 = sh7Var.e;
            if (z) {
                lineBaseline = an.M(2.0f) + staticLayout2.getLineBottom(lineCount);
            } else {
                lineBaseline = staticLayout2.getLineBaseline(lineCount) - this.U9.getLineBaseline(0);
            }
            return r + lineBaseline;
        }
        return (this.m7 - an.M(7.5f)) - this.U9.getHeight();
    }

    private int getCompactHeaderAboveNameHeight() {
        if (this.Uc) {
            return 0;
        }
        return this.Tc;
    }

    private int getCompactHeaderColor() {
        return ord.u0(ord.z6, this.pc);
    }

    private static int getCompactHeaderTextShrink() {
        return an.M(1.0f);
    }

    private int getCompactInShift() {
        if (C2()) {
            return (((getCompactAvatarColumnWidth() + an.M(12.0f)) + getCompactWideInset()) - an.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameLift() {
        if (n2()) {
            return an.M(2.0f);
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (H2() && (i = this.V9) > 0) {
            return an.M(8.0f) + i + getCompactPaidShift();
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.F9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Na != 0) {
            compactLeft += an.M(20.0f);
        }
        if (this.p9 != null) {
            compactLeft += this.q9;
        }
        if (this.Ma != null && this.Z6 <= 0) {
            compactLeft += an.M(1.0f) + (an.M(20.0f) - an.M(2.0f));
        }
        if (this.u9 != null) {
            int i = 0;
            float lineWidth = this.u9.getLineWidth(0) + an.M(8.0f);
            if (l2()) {
                i = an.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + an.M(8.0f) + getCompactPaidShift();
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.L) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = ((an.M(f) + getCompactHeaderAboveNameHeight()) - getCompactNameLift()) + this.Hb.k0;
        StaticLayout staticLayout = this.p9;
        if (staticLayout != null && this.U9 != null && staticLayout.getLineCount() > 0 && this.U9.getLineCount() > 0) {
            M += this.p9.getLineBaseline(0) - this.U9.getLineBaseline(0);
        }
        qh7 qh7Var = this.N;
        if (qh7Var != null) {
            ph7 ph7Var = qh7Var.m;
            if (ph7Var.j) {
                return (ph7Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactPaidShift() {
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7.E0(vh7Var.k) < 0 && getStarsPrice() > 0) {
            return an.M(2.0f);
        }
        return 0;
    }

    private int getCompactReactionsGap() {
        if (C2()) {
            return an.M(6.0f);
        }
        return 0;
    }

    private int getCompactReactionsTrimDp() {
        if (C2() && this.W5 != null && this.N == null && !this.R.p && !this.F7) {
            return 1;
        }
        return 0;
    }

    private int getCompactSideButtonColumn() {
        vh7 vh7Var;
        if (this.Xb && this.Z8 != 0 && (vh7Var = this.W5) != null && vh7Var.f5()) {
            return an.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (C2()) {
            return an.M(71.0f) * this.h7;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.g7) {
            return an.M(71.0f);
        }
        return 0;
    }

    private float getCompactTextRight() {
        float left;
        if (this.N != null && this.O != null) {
            float compactContentWidth = getCompactContentWidth() + getCompactLeft();
            if (B2()) {
                left = this.ye;
            } else {
                left = getLeft();
            }
            return compactContentWidth - left;
        }
        return getCompactRight();
    }

    private int getCompactWideInset() {
        if (C2()) {
            return this.W5.B0();
        }
        return 0;
    }

    private by1 getDraftMessageMeasureController() {
        pf2 pf2Var = this.rb;
        if (pf2Var != null) {
            return pf2Var.T();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.Z0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            an.p2(colorMatrix, 0.9f);
            an.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.Z0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private hr2 getForwardVerifiedSpan() {
        hr2 hr2Var = this.w1;
        if (hr2Var == null) {
            kr2 kr2Var = new kr2(getContext().getResources().getDrawable(2131232831).mutate(), getContext().getResources().getDrawable(2131232832).mutate());
            kr2Var.x = true;
            hr2Var = new hr2(0, kr2Var);
            this.w1 = hr2Var;
            hr2Var.d = false;
        }
        ((kr2) hr2Var.c).b.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.u9, this.pc), PorterDuff.Mode.MULTIPLY));
        this.w1.c((int) (ord.R2.getTextSize() * 0.95f));
        return this.w1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.t1) {
            parentWidth = this.O0;
        }
        if (!an.E && an.S1()) {
            if (!an.R1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - an.o1(parentWidth, 0, 0);
            }
            return parentWidth;
        }
        return parentWidth;
    }

    private int getNameAvatarCompactSize() {
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.b3()) {
            return 20;
        }
        return 16;
    }

    private float getNameAvatarOffset() {
        float f;
        if (D2()) {
            f = getNameAvatarCompactSize() + 5;
        } else {
            f = 32.33f;
        }
        return an.M(f);
    }

    private int getNameHeight() {
        int i;
        vh7 vh7Var;
        if (this.F9 && !D2()) {
            if (this.u9 == null) {
                return an.M(31.0f);
            }
            return an.M(37.66f);
        }
        if (C2() && (vh7Var = this.W5) != null && vh7Var.Z2()) {
            i = an.M(2.0f);
        } else {
            i = 0;
        }
        return ((int) (ord.Q2.getTextSize() + an.M(5.0f))) + i;
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        dg2 dg2Var = this.Hb;
        boolean z = dg2Var.S2;
        boolean z2 = this.F9;
        float f3 = 0.0f;
        if (z) {
            f = an.X1(!z2, z2, dg2Var.N1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = ord.Q2.getTextSize() + an.M(5.0f);
        if (this.u9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = an.M(f2);
        if (!D2()) {
            f3 = f;
        }
        return an.V1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        qh7 qh7Var = this.N;
        if (qh7Var != null && !qh7Var.d.isEmpty() && (messageReplies = ((vh7) this.N.d.get(0)).k.replies) != null) {
            return messageReplies.recent_repliers;
        }
        TLRPC.MessageReplies messageReplies2 = this.W5.k.replies;
        if (messageReplies2 != null) {
            return messageReplies2.recent_repliers;
        }
        return null;
    }

    private g7a getRoundVideoTimeline() {
        TLRPC.Document document;
        vh7 vh7Var = this.W5;
        if (vh7Var != null) {
            document = vh7Var.I0();
        } else {
            document = null;
        }
        if (document == null) {
            return null;
        }
        return this.W5.V1(f7a.a(document.id));
    }

    private int getSelectionOverlayColor() {
        int i;
        krd krdVar = this.pc;
        if (krdVar == null) {
            return 0;
        }
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.Z3()) {
            i = ord.Jc;
        } else {
            i = ord.ma;
        }
        return krdVar.h(i);
    }

    private int[] getSpokenWords() {
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.k != null && vh7Var.f5() && !vh7Var.M2) {
            return vh7Var.k.voiceTranscriptionWords;
        }
        return null;
    }

    private float getUseTranscribeButtonProgress() {
        dg2 dg2Var = this.Hb;
        boolean z = dg2Var.q1;
        boolean z2 = this.O4;
        if (z) {
            float f = dg2Var.N1;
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
        vh7 vh7Var = this.W5;
        if (vh7Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && vh7Var.f5()) {
            float c = this.s3.c(this.Hb) - an.M(48.0f);
            if (c > 0.0f && R2()) {
                return ayb.z(-this.bd, getVoiceHeaderTop(), c, 0.0f);
            }
        }
        return 0.0f;
    }

    public static boolean i3() {
        return il6.e(2);
    }

    public static StaticLayout j3(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder f4 = f4(charSequence);
        if (f4 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(f4, textPaint, i, truncateAt);
            int M = an.M(2.0f) + Math.max(1, (int) Math.ceil(Math.max(textPaint.measureText(ellipsize, 0, ellipsize.length()), Layout.getDesiredWidth(ellipsize, textPaint))));
            return xjb.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void k4() {
        if (Fe == null) {
            TextPaint textPaint = new TextPaint(1);
            Fe = textPaint;
            Ge = ayb.h(textPaint, 1);
            TextPaint textPaint2 = new TextPaint(1);
            He = textPaint2;
            Ie = ayb.h(textPaint2, 1);
        }
        float textSize = ord.i2.getTextSize() * 0.75f;
        Fe.setTextSize(textSize);
        Ge.setTextSize(textSize);
        He.setTextSize(ord.S2.getTextSize() - getCompactHeaderTextShrink());
        Ie.setTextSize(ord.T2.getTextSize() - getCompactHeaderTextShrink());
    }

    public static void q0(ImageReceiver imageReceiver) {
        Bitmap m;
        if (imageReceiver != null && (m = imageReceiver.m()) != null) {
            m.recycle();
            imageReceiver.f0(null);
        }
    }

    public static StaticLayout t(SpannableStringBuilder spannableStringBuilder, TextPaint textPaint, int i, int[] iArr, int[] iArr2) {
        return StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, i).setIndents(iArr, iArr2).setMaxLines(2).setBreakStrategy(0).setHyphenationFrequency(0).setEllipsize(TextUtils.TruncateAt.END).setIncludePad(false).build();
    }

    public static rf2 x0(int i, String str, int i2, float f) {
        rf2 rf2Var = new rf2();
        rf2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, ord.G2, i2, TextUtils.TruncateAt.END), ord.G2, an.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        rf2Var.d = staticLayout;
        rf2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            rf2Var.c = ((float) (rf2Var.b - Math.ceil(rf2Var.d.getLineWidth(0)))) / 2.0f;
            rf2Var.c -= (int) rf2Var.d.getLineLeft(0);
        }
        return rf2Var;
    }

    public static boolean y2(float f, float f2, float f3, float f4) {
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

    public final boolean A(MotionEvent motionEvent) {
        pf2 pf2Var;
        if (this.u9 == null || (pf2Var = this.rb) == null || !pf2Var.b()) {
            return false;
        }
        boolean contains = this.v9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.w9 == null) {
            this.w9 = new p71(this);
        }
        if (motionEvent.getAction() == 0) {
            this.w9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.w9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.w9.i) {
                this.rb.H1(this);
            }
            this.w9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.w9.c(false);
        }
        return this.w9.i;
    }

    public final void A0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = nz5.z().t(hk4.D(document));
        if (t != null) {
            z0(t[0], t[1]);
        } else {
            z0(this.W5.H0, document.size);
        }
    }

    public final void A1(Canvas canvas, th7 th7Var, Path path, boolean z, float f, float f2, float f3) {
        CornerPathEffect cornerPathEffect;
        float f4;
        int i;
        if (!path.isEmpty() && f2 > 0.0f) {
            RectF rectF = this.Dd;
            path.computeBounds(rectF, false);
            canvas.save();
            canvas.scale(f, f, rectF.centerX(), rectF.centerY());
            this.Ed.setColor(ord.q1(f2 * f3, this.Kd));
            Paint paint = this.Ed;
            if (z) {
                cornerPathEffect = fj6.c();
            } else {
                cornerPathEffect = null;
            }
            paint.setPathEffect(cornerPathEffect);
            canvas.drawPath(path, this.Ed);
            canvas.clipRect(rectF);
            canvas.clipPath(path);
            float f5 = 1.0f / f;
            canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
            ArrayList arrayList = th7Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                sh7 sh7Var = (sh7) obj;
                StaticLayout staticLayout = sh7Var.e;
                if (staticLayout != null) {
                    TextPaint paint2 = staticLayout.getPaint();
                    int color = paint2.getColor();
                    paint2.setColor(ord.q1(f3, gr2.f(f2, gr2.p(color, 255), this.Ld)));
                    canvas.save();
                    if (sh7Var.n()) {
                        float f6 = th7Var.e;
                        if (sh7Var.M) {
                            i = an.M(10.0f);
                        } else {
                            i = 0;
                        }
                        f4 = f6 - i;
                    } else {
                        f4 = 0.0f;
                    }
                    canvas.translate(-f4, sh7Var.r(th7Var.f, this.Hb) + this.sd + sh7Var.f);
                    sh7Var.e.draw(canvas);
                    canvas.restore();
                    paint2.setColor(color);
                }
            }
            canvas.restore();
        }
    }

    public final void A2() {
        if (this.N != null && getParent() != null) {
            ((ViewGroup) getParent()).invalidate();
        }
        invalidate();
    }

    public final void A3(boolean z, boolean z2) {
        this.J6 = z;
        this.C6 = z2;
        p4();
        if (this.I4) {
            this.K4.o = K2();
        } else {
            this.J4.p = K2();
        }
        invalidate();
    }

    public final boolean B(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.B(android.view.MotionEvent):boolean");
    }

    public final void B0(int i) {
        int i2;
        int u0;
        int i3;
        int i4;
        int i5;
        if (this.W5.S4()) {
            if (this.W5.a4()) {
                i5 = ord.Ib;
            } else {
                i5 = ord.vd;
            }
            u0 = ord.u0(i5, this.pc);
        } else {
            if (i == 0) {
                if (this.K5) {
                    if (this.W5.a4()) {
                        i3 = ord.Cb;
                    } else {
                        i3 = ord.id;
                    }
                    u0 = ord.u0(i3, this.pc);
                } else {
                    ms9 ms9Var = this.w8;
                    if (ms9Var != null) {
                        u0 = ms9Var.h();
                    } else {
                        ms9 ms9Var2 = this.y8;
                        if (ms9Var2 != null) {
                            u0 = ms9Var2.h();
                        }
                    }
                }
            }
            if (this.W5.a4()) {
                i2 = ord.Ib;
            } else {
                i2 = ord.vd;
            }
            u0 = ord.u0(i2, this.pc);
        }
        Drawable[] drawableArr = this.M2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            of2 of2Var = new of2(this, i);
            tf2[] tf2VarArr = this.N2;
            tf2VarArr[i] = of2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.W5.a4()) {
                i4 = ord.Ib;
            } else {
                i4 = ord.vd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{ord.u0(i4, this.pc) & 436207615}), null, tf2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            ord.G1(drawable, u0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
    }

    public final void B1(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, float f2, float f3, float f4, boolean z6, boolean z7) {
        float photoBottom;
        float f5;
        float f6;
        float f7;
        int M;
        int M2;
        int i;
        Drawable g2;
        Drawable drawable;
        int u0;
        float f8;
        vh7 vh7Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.P1 != 7 || ((vh7Var = this.W5) != null && vh7Var.r4())) {
            photoBottom = getPhotoBottom() + this.z0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.R.i(this.Hb.N1) + an.M(this.M ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - an.M(8.5f);
        vh7 vh7Var2 = this.W5;
        float M4 = (vh7Var2 == null || !vh7Var2.W2()) ? 0.0f : an.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            zv7 zv7Var = ord.y3;
            if (Z3()) {
                if (this.W5.d6()) {
                    f5 = 1.0f;
                    u0 = ord.u0(D2() ? ord.za : ord.Tc, this.pc);
                    int i2 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    zv7Var.getClass();
                    f7 = 4.0f;
                    ai0.p(zv7Var, ((i2 - an.M(f8)) - an.M(12.0f)) + M4, (M3 - an.M(12.0f)) + f2);
                    zv7Var.setAlpha((int) (this.q4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    u0 = ord.u0(ord.ed, this.pc);
                    int i3 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    zv7Var.getClass();
                    ai0.p(zv7Var, ((i3 - an.M(f8)) - an.M(12.0f)) + M4, (M3 - an.M(12.0f)) + f2);
                    zv7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                u0 = ord.u0(ord.yb, this.pc);
                zv7Var.getClass();
                f6 = 18.5f;
                ai0.p(zv7Var, (this.l7 - an.M(18.5f)) - an.M(12.0f), ((f3 - an.M(8.5f)) - an.M(12.0f)) + f2);
                zv7Var.setAlpha((int) (f10 * 255.0f));
            }
            zv7Var.a(u0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, zv7Var.getBounds().centerX(), zv7Var.getBounds().centerY());
            }
            zv7Var.draw(canvas);
            zv7Var.setAlpha(255);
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
            if (Z3()) {
                if (z6) {
                    canvas.save();
                }
                if (this.W5.d6()) {
                    drawable = g2("drawableMsgStickerCheck");
                    if (z) {
                        if (z6) {
                            canvas.translate(an.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        ai0.p(drawable, ((this.l7 - an.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        ai0.p(drawable, ((this.l7 - an.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.q4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * an.M(4.8f), 0.0f);
                        }
                        ai0.p(ord.z3, (this.l7 - an.M(z5 ? 28.3f : 26.3f)) - ord.z3.getIntrinsicWidth(), (M3 - ord.z3.getIntrinsicHeight()) + f2);
                    } else {
                        ai0.p(ord.z3, (this.l7 - an.M(z5 ? 23.5f : 21.5f)) - ord.z3.getIntrinsicWidth(), (M3 - ord.z3.getIntrinsicHeight()) + f2);
                    }
                    ord.z3.setAlpha((int) (this.q4 * 255.0f * f10));
                    drawable = ord.z3;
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
                        canvas.translate((f5 - f4) * an.M(f7), 0.0f);
                    }
                    g2 = g2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    ai0.p(g2, ((this.l7 - an.M(22.5f)) - g2.getIntrinsicWidth()) + M4, ((f3 - an.M((this.I || this.H) ? 9.0f : 8.0f)) - g2.getIntrinsicHeight()) + f2);
                } else {
                    g2 = g2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    ai0.p(g2, ((this.l7 - an.M(f6)) - g2.getIntrinsicWidth()) + M4, ((f3 - an.M((this.I || this.H) ? 9.0f : 8.0f)) - g2.getIntrinsicHeight()) + f2);
                }
                g2.setAlpha((int) (f10 * 255.0f));
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, g2.getBounds().centerX(), g2.getBounds().centerY());
                }
                g2.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                g2.setAlpha(255);
            }
        }
        if (z) {
            if (Z3()) {
                Drawable g22 = this.W5.d6() ? g2("drawableMsgStickerHalfCheck") : ord.A3;
                ai0.p(g22, ((this.l7 - an.M(z5 ? 23.5f : 21.5f)) - g22.getIntrinsicWidth()) + M4, (M3 - g22.getIntrinsicHeight()) + f2);
                g22.setAlpha((int) (this.q4 * 255.0f * f10));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, g22.getBounds().centerX(), g22.getBounds().centerY());
                }
                g22.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                g22.setAlpha(255);
            } else {
                Drawable g23 = g2(z7 ? "drawableMsgOutHalfCheckSelected" : "drawableMsgOutHalfCheck");
                ai0.p(g23, (this.l7 - an.M(18.0f)) - g23.getIntrinsicWidth(), ((f3 - an.M((this.I || this.H) ? 9.0f : 8.0f)) - g23.getIntrinsicHeight()) + f2);
                g23.setAlpha((int) (f10 * 255.0f));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, g23.getBounds().centerX(), g23.getBounds().centerY());
                }
                g23.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                g23.setAlpha(255);
            }
        }
        if (z4) {
            boolean Z3 = Z3();
            int i4 = this.l7;
            if (Z3) {
                M = i4 - an.M(34.5f);
                M2 = an.M(26.5f);
            } else {
                M = i4 - an.M(32.0f);
                if (!this.I && !this.H) {
                    f11 = 21.0f;
                }
                M2 = an.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.i4;
            rectF.set((int) (M + M4), f12, an.M(14.0f) + i, an.M(14.0f) + f12);
            int alpha = ord.Z1.getAlpha();
            ord.Z1.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, an.M(f5), an.M(f5), ord.Z1);
            ord.Z1.setAlpha(alpha);
            ai0.p(ord.d4, an.M(6.0f) + i, f12 + an.M(2.0f));
            ord.d4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, ord.d4.getBounds().centerX(), ord.d4.getBounds().centerY());
            }
            ord.d4.draw(canvas);
            ord.d4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final boolean B2() {
        qh7 qh7Var;
        if (C2() && (qh7Var = this.N) != null && this.O != null && !qh7Var.b && !qh7Var.i) {
            return true;
        }
        return false;
    }

    public final void B3(boolean z, boolean z2, boolean z3) {
        vh7 vh7Var;
        if (z || !z3 || (vh7Var = this.W5) == null || !vh7Var.a0) {
            CheckBoxBase checkBoxBase = this.p1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.o1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            og7 og7Var = this.sb;
            float f = 0.0f;
            if (og7Var.e == z2) {
                if (og7Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    og7Var.d = f;
                    og7Var.f = false;
                    return;
                }
                return;
            }
            og7Var.e = z2;
            og7Var.f = z3;
            if (z3) {
                og7Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                og7Var.d = f;
            }
            og7Var.a();
            wf2 wf2Var = og7Var.m;
            if (wf2Var != null) {
                wf2Var.invalidate();
                if (wf2Var.getParent() != null) {
                    ((ViewGroup) wf2Var.getParent()).invalidate();
                }
            }
        }
    }

    public final boolean C(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.C(android.view.MotionEvent):boolean");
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
        if (this.Hb.i && !z6) {
            return;
        }
        this.Rb = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Tb = ofFloat;
        if (z6) {
            ofFloat.setDuration(220L);
        } else {
            ofFloat.setDuration(150L);
        }
        this.Tb.setInterpolator(d93.f);
        this.Qb = i;
        this.Pb = i2;
        this.Tb.addUpdateListener(new t40((byte) 2, this, z));
        this.Tb.addListener(new a8((byte) 17, this, z));
        this.Sb = true;
        this.Tb.start();
    }

    public void C1(float r18, android.graphics.Canvas r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.C1(float, android.graphics.Canvas, boolean):void");
    }

    public final boolean C2() {
        vh7 vh7Var;
        if (D2() && (vh7Var = this.W5) != null && !vh7Var.a4()) {
            return true;
        }
        return false;
    }

    public final boolean C3(boolean z) {
        up7 up7Var;
        wf2 wf2Var;
        if (this.W5.f3()) {
            Drawable s = this.X0.s();
            if (s instanceof pj9) {
                final pj9 pj9Var = (pj9) s;
                String F0 = this.W5.F0();
                TLRPC.TL_messages_stickerSet p0 = q57.e0(this.g6).p0(F0);
                if (p0 == null) {
                    q57.e0(this.g6).f1(F0, true, true);
                    return false;
                }
                int G0 = this.W5.G0();
                if ("🎰".equals(this.W5.F0())) {
                    if (G0 >= 0 && G0 <= 64) {
                        p6b p6bVar = (p6b) pj9Var;
                        if (p6bVar.W0 == null && !p6bVar.X0) {
                            int i = G0 - 1;
                            int T = p6b.T(i & 3);
                            int T2 = p6b.T((i >> 2) & 3);
                            int T3 = p6b.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            p6bVar.d1 = T;
                            p6bVar.e1 = T2;
                            p6bVar.f1 = T3;
                            vh7 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            p6bVar.X0 = true;
                            wf2Var = this;
                            Utilities.e.b(new fe5(p6bVar, p0, i2, messageObject, wf2Var, z, (byte) 4));
                        } else {
                            wf2Var = this;
                        }
                        if (wf2Var.W5.Z3()) {
                            pj9Var.O(Integer.MAX_VALUE, wf2Var.Ob);
                        }
                        wf2Var.W5.n1 = false;
                    } else {
                        wf2Var = this;
                    }
                    if (pj9Var.o0 == null && !pj9Var.a1 && p0.documents.size() > 0) {
                        p6b p6bVar2 = (p6b) pj9Var;
                        if (p6bVar2.o0 == null && !p6bVar2.a1) {
                            p6bVar2.a1 = true;
                            Utilities.e.b(new tk7(p6bVar2, p0, wf2Var.getMessageObject().K1, wf2Var.getMessageObject(), wf2Var, (byte) 28));
                            return true;
                        }
                    }
                } else {
                    if (pj9Var.o0 == null && !pj9Var.a1 && p0.documents.size() > 0) {
                        TLRPC.Document document = p0.documents.get(0);
                        hk4.I(this.g6);
                        File M = hk4.M(document, null, true, true);
                        if (pj9Var.o0 == null && !pj9Var.a1) {
                            final String z2 = an.z2(M, 0);
                            if (TextUtils.isEmpty(z2)) {
                                cx3.q(this.g6).a(hk4.t(null, document), this.W5, this);
                                hk4.I(this.g6).a0(document, p0, 1, 1);
                            } else {
                                pj9Var.a1 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final pj9 pj9Var2 = pj9Var;
                                                String str = z2;
                                                if (pj9Var2.Y0) {
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            pj9 pj9Var3 = pj9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    pj9Var3.a1 = false;
                                                                    if (!pj9Var3.X0 && pj9Var3.Y0) {
                                                                        pj9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    pj9Var3.g();
                                                                    pj9Var3.E();
                                                                    pj9Var3.t();
                                                                    return;
                                                                default:
                                                                    pj9Var3.X0 = false;
                                                                    if (!pj9Var3.a1 && pj9Var3.Y0) {
                                                                        pj9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                pj9Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (pj9Var2.W0 != null) {
                                                    i3 = pj9Var2.W0.a[0];
                                                }
                                                if (pj9Var2.W0 != null) {
                                                    int i4 = pj9Var2.W0.a[1];
                                                }
                                                an.h3(new xr7(pj9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final pj9 pj9Var3 = pj9Var;
                                                pj9Var3.o0 = RLottieNative.b(z2, pj9Var3.e, null, null);
                                                an.h3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        pj9 pj9Var32 = pj9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                pj9Var32.a1 = false;
                                                                if (!pj9Var32.X0 && pj9Var32.Y0) {
                                                                    pj9Var32.y(true);
                                                                    return;
                                                                }
                                                                pj9Var32.g();
                                                                pj9Var32.E();
                                                                pj9Var32.t();
                                                                return;
                                                            default:
                                                                pj9Var32.X0 = false;
                                                                if (!pj9Var32.a1 && pj9Var32.Y0) {
                                                                    pj9Var32.y(true);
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
                        cx3.q(this.g6).v(this);
                    }
                    if (G0 >= 0 && G0 < p0.documents.size()) {
                        if (!z && this.W5.Z3() && (up7Var = (up7) kq7.w1(this.g6).G3.get(F0)) != null && up7Var.b == G0) {
                            pj9Var.O(up7Var.a, this.Ob);
                        }
                        TLRPC.Document document2 = p0.documents.get(Math.max(G0, 0));
                        hk4.I(this.g6);
                        File M2 = hk4.M(document2, null, true, true);
                        if (pj9Var.W0 == null && !pj9Var.X0) {
                            final String z22 = an.z2(M2, 0);
                            if (TextUtils.isEmpty(z22)) {
                                cx3.q(this.g6).a(hk4.t(null, document2), this.W5, this);
                                hk4.I(this.g6).a0(document2, p0, 1, 1);
                                this.W5.n1 = false;
                            } else {
                                if (z && pj9Var.U == null && pj9Var.V == null && pj9Var.T == null) {
                                    pj9Var.N = (byte) 2;
                                    pj9Var.Z0 = true;
                                }
                                pj9Var.X0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final pj9 pj9Var2 = pj9Var;
                                                String str = z22;
                                                if (pj9Var2.Y0) {
                                                    an.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            pj9 pj9Var32 = pj9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    pj9Var32.a1 = false;
                                                                    if (!pj9Var32.X0 && pj9Var32.Y0) {
                                                                        pj9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    pj9Var32.g();
                                                                    pj9Var32.E();
                                                                    pj9Var32.t();
                                                                    return;
                                                                default:
                                                                    pj9Var32.X0 = false;
                                                                    if (!pj9Var32.a1 && pj9Var32.Y0) {
                                                                        pj9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                pj9Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (pj9Var2.W0 != null) {
                                                    i3 = pj9Var2.W0.a[0];
                                                }
                                                if (pj9Var2.W0 != null) {
                                                    int i4 = pj9Var2.W0.a[1];
                                                }
                                                an.h3(new xr7(pj9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final pj9 pj9Var3 = pj9Var;
                                                pj9Var3.o0 = RLottieNative.b(z22, pj9Var3.e, null, null);
                                                an.h3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        pj9 pj9Var32 = pj9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                pj9Var32.a1 = false;
                                                                if (!pj9Var32.X0 && pj9Var32.Y0) {
                                                                    pj9Var32.y(true);
                                                                    return;
                                                                }
                                                                pj9Var32.g();
                                                                pj9Var32.E();
                                                                pj9Var32.t();
                                                                return;
                                                            default:
                                                                pj9Var32.X0 = false;
                                                                if (!pj9Var32.a1 && pj9Var32.Y0) {
                                                                    pj9Var32.y(true);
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
                        cx3.q(this.g6).v(this);
                        this.W5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean D(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.F7) {
            int x = (int) motionEvent.getX();
            int T1 = (int) T1(motionEvent);
            nh7 nh7Var = this.O;
            if (nh7Var != null) {
                int i = nh7Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof wf2)) {
                            wf2 wf2Var = (wf2) childAt;
                            if (wf2Var.F7 && wf2Var.N == this.N) {
                                int i3 = wf2Var.O.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - wf2Var.getLeft(), (T1(motionEvent) + getTop()) - wf2Var.getTop(), 0);
                                    boolean D = wf2Var.D(obtain);
                                    obtain.recycle();
                                    return D;
                                }
                            }
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            Drawable[] drawableArr = this.M2;
            if (action == 0) {
                if (this.G7.contains(x, T1)) {
                    if (this.W5.B4()) {
                        this.O2[1] = 2;
                        this.H7 = true;
                        Drawable drawable2 = drawableArr[1];
                        if (drawable2 != null) {
                            drawable2.setHotspot(x, T1);
                            drawableArr[1].setState(this.Q2);
                        }
                        A2();
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.H7) {
                    pf2 pf2Var = this.rb;
                    if (pf2Var != null) {
                        if (this.A6) {
                            pf2Var.Z0(this);
                        } else {
                            pf2Var.D0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.H7 = false;
                    A2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.H7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, T1);
            }
        }
        return false;
    }

    public final void D0() {
        vh7 vh7Var;
        pf2 pf2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.W5.C2() && !this.W5.A5()) {
            vh7 vh7Var2 = this.W5;
            if (!vh7Var2.O0) {
                if (this.rb != null && vh7Var2.A4()) {
                    this.rb.T0(this);
                    return;
                } else {
                    c4(this.k1, this.l1);
                    return;
                }
            }
        }
        vh7 vh7Var3 = this.W5;
        int i = vh7Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = vh7Var3.k;
            if (message != null && (messageMedia = message.media) != null && !messageMedia.extended_media.isEmpty()) {
                TLRPC.ReplyMarkup replyMarkup = this.W5.k.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList.get(i2);
                        i2++;
                        Iterator<TL_keyboard.KeyboardInlineButton> it = keyboardInlineButtonRow.buttons.iterator();
                        if (it.hasNext()) {
                            this.rb.V1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !vh7Var3.W2()) {
            vh7 vh7Var4 = this.W5;
            int i3 = vh7Var4.D;
            if (i3 == 12) {
                long j = vh7.r1(vh7Var4.k).user_id;
                if (j != 0) {
                    user = kq7.w1(this.g6).b2(Long.valueOf(j));
                } else {
                    user = null;
                }
                this.rb.X(this, user, this.k1, this.l1);
            } else if (i3 == 5) {
                if (this.U3 != -1) {
                    E0(false);
                } else if (MediaController.x().H(this.W5) && !MediaController.x().G()) {
                    MediaController.x().P(this.W5, true);
                } else {
                    this.rb.j2(this, this.W5);
                }
            } else if (i3 == 8) {
                int i4 = this.U3;
                if (i4 != -1 && (i4 != 1 || !this.F1 || !this.N5)) {
                    if (i4 == 2 || i4 == 0) {
                        E0(false);
                        return;
                    }
                    return;
                }
                this.rb.p0(this, this.k1, this.l1, false);
            } else if (this.P1 != 4 && !vh7Var4.N2(true)) {
                vh7 vh7Var5 = this.W5;
                int i5 = vh7Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.P1;
                    if (b == 1) {
                        if (this.U3 == -1) {
                            this.rb.p0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (vh7Var5.a1 != null) {
                        pf2 pf2Var2 = this.rb;
                        if (pf2Var2 != null) {
                            pf2Var2.p0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.U3 == -1 && (webPage = vh7.r1(vh7Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.rb.u1(this.W5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                g31.u(getContext(), webPage.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.X1) {
                        if (this.U3 == -1) {
                            this.rb.p0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (pf2Var = this.rb) != null) {
                        if (i5 == 16) {
                            pf2Var.w(this, 0.0f, 0.0f);
                            return;
                        } else {
                            pf2Var.c2(this, this.Y3, this.Z3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.rb.p0(this, this.k1, this.l1, false);
            } else if (this.U3 != -1 && (!this.C1 || (!this.N5 && (((vh7Var = this.W5) == null || !vh7Var.N2(true)) && (!pxa.v0 || !this.F1))))) {
                if (this.C1) {
                    E0(true);
                    return;
                }
                int i6 = this.U3;
                if (i6 == 0 || i6 == 3) {
                    E0(false);
                }
            } else {
                this.rb.p0(this, this.k1, this.l1, false);
            }
        } else {
            int i7 = this.U3;
            if (i7 == -1) {
                this.rb.p0(this, this.k1, this.l1, false);
            } else if (i7 == 0) {
                E0(false);
            }
        }
    }

    public final void D1(Canvas canvas, float f, boolean z, float f2, StaticLayout staticLayout, float f3, boolean z2) {
        int i;
        float f4;
        dg2 dg2Var;
        kf2 kf2Var;
        String str;
        char c;
        char c2;
        char c3;
        int i2;
        int i3;
        int i4;
        float M;
        char c4;
        float f5;
        boolean z3;
        char c5;
        float f6;
        boolean z4;
        float f7;
        boolean z5;
        char c6;
        wf2 wf2Var;
        float f8;
        char c7;
        char c8;
        char c9;
        float M2;
        int i5;
        boolean z6;
        boolean z7;
        float f9;
        boolean z8;
        boolean z9;
        float f10;
        ?? r15;
        dg2 dg2Var2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i6;
        Paint h2;
        float f11;
        float f12;
        int M3;
        boolean z16;
        float photoBottom;
        km9 km9Var;
        int i7;
        float f13;
        int i8;
        boolean z17;
        float f14;
        dg2 dg2Var3;
        float f15;
        float f16;
        boolean z18;
        int i9;
        boolean z19;
        boolean z20;
        boolean z21;
        vh7 vh7Var;
        vh7 vh7Var2;
        TextPaint textPaint;
        int i10;
        int i11;
        wf2 wf2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!wf2Var2.aa || wf2Var2.P) && wf2Var2.Z3()) || staticLayout == null) {
            return;
        }
        vh7 vh7Var3 = wf2Var2.W5;
        if ((!vh7Var3.Z || wf2Var2.O == null) && (i = vh7Var3.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = ord.N2;
                if (wf2Var2.C2()) {
                    i10 = wf2Var2.W5.a4() ? ord.dc : ord.Yd;
                } else {
                    i10 = ord.Tc;
                }
                int u0 = ord.u0(i10, wf2Var2.pc);
                boolean K2 = wf2Var2.K2();
                vh7 vh7Var4 = wf2Var2.W5;
                if (K2) {
                    i11 = vh7Var4.a4() ? ord.Yb : ord.Zd;
                } else {
                    i11 = vh7Var4.a4() ? ord.dc : ord.Yd;
                }
                textPaint2.setColor(gr2.f(wf2Var2.getVideoTranscriptionProgress(), u0, ord.u0(i11, wf2Var2.pc)));
            } else {
                boolean Z3 = wf2Var2.Z3();
                vh7 vh7Var5 = wf2Var2.W5;
                if (Z3) {
                    if (vh7Var5.d6()) {
                        ord.N2.setColor(ord.u0(wf2Var2.D2() ? ord.za : ord.Tc, wf2Var2.pc));
                    } else {
                        ord.N2.setColor(ord.u0(ord.Vd, wf2Var2.pc));
                    }
                } else if (vh7Var5.a4()) {
                    ord.N2.setColor(ord.u0(z2 ? ord.Yb : ord.dc, wf2Var2.pc));
                } else {
                    ord.N2.setColor(ord.u0(z2 ? ord.Zd : ord.Yd, wf2Var2.pc));
                }
            }
            if (wf2Var2.H2() || wf2Var2.G2()) {
                ord.N2.setColor(ord.u0(z2 ? ord.Zd : ord.Yd, wf2Var2.pc));
            }
            float f17 = wf2Var2.getTransitionParams().M1 ? wf2Var2.getTransitionParams().N1 * f : f;
            if (f17 != 1.0f) {
                ord.N2.setAlpha((int) (textPaint.getAlpha() * f17));
            }
            canvas2.save();
            if (wf2Var2.M && !wf2Var2.Z3() && !wf2Var2.H2() && !wf2Var2.G2()) {
                canvas2.translate(0.0f, an.M(2.0f));
            }
            float f18 = wf2Var2.m7;
            dg2 dg2Var4 = wf2Var2.Hb;
            if (dg2Var4.x0) {
                f18 += dg2Var4.j0;
            }
            qh7 qh7Var = wf2Var2.N;
            if (qh7Var == null || !qh7Var.m.j) {
                f4 = f2;
            } else {
                f18 -= wf2Var2.getTranslationY();
                f4 = f2 + wf2Var2.N.m.g;
            }
            float f19 = f18;
            float f20 = f4;
            if (wf2Var2.M && wf2Var2.Z3()) {
                f19 += an.M(1.0f);
            }
            float f21 = f19;
            if (dg2Var4.x0) {
                float f22 = wf2Var2.le;
                f4 += f22;
                f20 += f22;
            }
            float f23 = f4;
            boolean c62 = wf2Var2.W5.c6();
            km9 km9Var2 = wf2Var2.R;
            if (c62) {
                km9Var2.getClass();
            }
            if (dg2Var4.U0) {
                f20 = de9.d(1.0f, dg2Var4.N1, dg2Var4.Z0, f20);
            }
            float f24 = f20;
            boolean Z32 = wf2Var2.Z3();
            RectF rectF = wf2Var2.i4;
            kf2 kf2Var2 = wf2Var2.X0;
            if (Z32) {
                if (wf2Var2.F7) {
                    i6 = wf2Var2.C2() ? wf2Var2.getCommentButtonHeight() : an.M(41.3f);
                } else {
                    i6 = 0;
                }
                int i12 = -i6;
                if (wf2Var2.W5.d6()) {
                    wf2Var2.Q3();
                    h2 = wf2Var2.e2(1.0f, 1);
                } else {
                    h2 = wf2Var2.h2("paintChatTimeBackground");
                }
                int alpha = h2.getAlpha();
                float f25 = f17;
                ord.N2.setAlpha((int) (wf2Var2.q4 * 255.0f * f25));
                vh7 vh7Var6 = wf2Var2.W5;
                if (vh7Var6 == null || vh7Var6.D != 4) {
                    f11 = f23;
                    f12 = f25;
                } else {
                    float f26 = kf2Var2.F() ? 1.0f : kf2Var2.l1;
                    if (!kf2Var2.D()) {
                        f26 = 0.0f;
                    }
                    f11 = f23;
                    f12 = an.V1(0.35f, 1.0f, f26);
                }
                vh7 vh7Var7 = wf2Var2.W5;
                if (vh7Var7 != null && vh7Var7.B0) {
                    nn nnVar = wf2Var2.p0;
                    f12 *= nnVar == null ? 0.0f : nnVar.e();
                }
                h2.setAlpha((int) ayb.C(alpha, wf2Var2.q4, f12, 0.6f));
                if (wf2Var2.z4()) {
                    int M4 = an.M(8.0f);
                    int i13 = pxa.U0;
                    if (i13 > 2) {
                        i13 -= 2;
                    }
                    M3 = Math.min(M4, an.M(i13));
                    z16 = pxa.U0 >= 10;
                    c = 2;
                } else {
                    byte b = wf2Var2.P1;
                    if (b != 7 && b != 6 && wf2Var2.W5.D != 19) {
                        int[] iArr = kf2Var2.a1;
                        c = 2;
                        M3 = Math.min(an.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z16 = pxa.U0 >= 10;
                    } else {
                        c = 2;
                        int M5 = an.M(4.0f);
                        vh7 vh7Var8 = wf2Var2.W5;
                        M3 = M5 + ((vh7Var8 == null || !vh7Var8.W2()) ? 0 : an.M(8.0f));
                        z16 = false;
                    }
                }
                vh7 vh7Var9 = wf2Var2.W5;
                float M6 = f11 + ((vh7Var9 == null || !vh7Var9.W2()) ? 0 : an.M(-6.0f));
                if (wf2Var2.m0 != 0) {
                    M6 -= an.M(18.0f);
                }
                float M7 = M6 - an.M(z16 ? 6.0f : 4.0f);
                vh7 vh7Var10 = wf2Var2.W5;
                float M8 = (vh7Var10 == null || !vh7Var10.W2()) ? 0.0f : an.M(2.0f);
                int i14 = M3;
                if (wf2Var2.P1 != 7 || ((vh7Var2 = wf2Var2.W5) != null && vh7Var2.r4())) {
                    photoBottom = wf2Var2.getPhotoBottom() + wf2Var2.z0;
                } else {
                    photoBottom = f21 - ((1.0f - wf2Var2.getVideoTranscriptionProgress()) * (km9Var2.i(dg2Var4.N1) + an.M(wf2Var2.M ? 4.0f : 5.0f)));
                }
                float f27 = photoBottom;
                float M9 = f27 - an.M(23.0f);
                float max = Math.max(an.M(17.0f), ord.N2.getTextSize() + an.M(5.0f));
                if (wf2Var2.P1 != 7 || wf2Var2.C2() || wf2Var2.getVideoTranscriptionProgress() != 0.0f || (((vh7Var = wf2Var2.W5) != null && vh7Var.r4()) || !km9Var2.p)) {
                    km9Var = km9Var2;
                    i7 = i14;
                } else {
                    max = an.M(18.0f);
                    km9Var = km9Var2;
                    canvas2.translate(Math.min(kf2Var2.q() + an.M(55.0f), (wf2Var2.l7 - an.M(18.0f)) - ((M8 * 2.0f) + (f3 + an.M((z16 ? 12 : 8) + (wf2Var2.W5.a4() ? 20 : 0))))) - M7, kf2Var2.w() - (M9 + max));
                    i7 = (int) (max / 2.0f);
                }
                float f28 = M7 - M8;
                float f29 = M8 + M7 + f3;
                int i15 = z16 ? 12 : 8;
                if (wf2Var2.W5.a4()) {
                    f13 = max;
                    i8 = (wf2Var2.W5.D == 19 ? 4 : 0) + 20;
                } else {
                    f13 = max;
                    i8 = 0;
                }
                rectF.set(f28, M9, f29 + an.M(i15 + i8), M9 + f13);
                jp5 jp5Var = wf2Var2.d6;
                if (jp5Var != null) {
                    jp5Var.c(canvas2, rectF, i7);
                } else if (!vh7.m4(wf2Var2.W5.k)) {
                    if (wf2Var2.W5.C2() && wf2Var2.W5.D != 5) {
                        wf2Var2.H4.rewind();
                        float f30 = i7;
                        wf2Var2.H4.addRoundRect(rectF, f30, f30, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(wf2Var2.H4);
                        ImageReceiver imageReceiver = wf2Var2.W5.A5() ? kf2Var2 : wf2Var2.Y0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.g(canvas2);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint h22 = wf2Var2.h2("paintChatTimeBackground");
                        int alpha3 = h22.getAlpha();
                        h22.setAlpha((int) (alpha3 * wf2Var2.r4 * 0.4f));
                        canvas2.drawRoundRect(rectF, f30, f30, h22);
                        h22.setAlpha(alpha3);
                    } else {
                        wf2Var2.Q3();
                        float f31 = i7;
                        canvas2.drawRoundRect(rectF, f31, f31, h2);
                    }
                }
                h2.setAlpha(alpha);
                float f32 = -staticLayout.getLineLeft(0);
                vh7 vh7Var11 = wf2Var2.W5;
                float M10 = f32 + ((vh7Var11 == null || !vh7Var11.W2()) ? 0 : an.M(-6.0f));
                if (wf2Var2.W5.c6()) {
                    km9Var.getClass();
                }
                if ((!yg2.T(wf2Var2.Ja) || wf2Var2.Ja.megagroup) && (wf2Var2.W5.k.flags & 1024) == 0 && wf2Var2.Fa == null && !wf2Var2.w6) {
                    i4 = i12;
                    dg2Var = dg2Var4;
                    str = "paintChatTimeBackground";
                    f21 = f21;
                    kf2Var = kf2Var2;
                    z17 = false;
                    c2 = 6;
                    f14 = M10;
                    f17 = f25;
                    c3 = 4;
                } else {
                    float lineWidth = (wf2Var2.V9 - staticLayout.getLineWidth(0)) + M10;
                    km9Var.getClass();
                    int b2 = dg2Var4.b();
                    int i16 = dg2Var4.d2;
                    if (i16 >= 0 && i16 != b2 && !wf2Var2.Sb) {
                        wf2Var2.C0(i16, b2, z);
                    }
                    boolean z22 = wf2Var2.Sb;
                    if (z22) {
                        b2 = wf2Var2.Pb;
                    }
                    boolean z23 = (b2 & 4) != 0;
                    boolean z24 = (b2 & 8) != 0;
                    if (z22) {
                        int i17 = wf2Var2.Qb;
                        if ((i17 & 4) != 0) {
                            i9 = i17;
                            z19 = true;
                        } else {
                            i9 = i17;
                            z19 = false;
                        }
                        if ((i9 & 8) != 0) {
                            z21 = false;
                            z20 = true;
                        } else {
                            z20 = false;
                            z21 = false;
                        }
                        float f33 = i12;
                        dg2Var3 = dg2Var4;
                        f15 = lineWidth;
                        str = "paintChatTimeBackground";
                        kf2Var = kf2Var2;
                        c2 = 6;
                        i4 = i12;
                        boolean z25 = z20;
                        z17 = z21;
                        float f34 = M6;
                        c3 = 4;
                        wf2Var2.U0(canvas2, z19, z25, f21, f25, f33, f34, 1.0f - wf2Var2.Rb, z2);
                        boolean z26 = z19;
                        boolean z27 = z23;
                        boolean z28 = z24;
                        wf2Var2.U0(canvas, z27, z28, f21, f25, f33, f34, wf2Var2.Rb, z2);
                        f21 = f21;
                        f16 = f34;
                        z18 = z27;
                        f17 = f25;
                        if (!wf2Var2.W5.a4()) {
                            if (!z26 && !z25) {
                                wf2Var2.G1(canvas, f17, f33, f16, 1.0f - wf2Var2.Rb, z2);
                            }
                            if (!z18 && !z28) {
                                wf2Var2.G1(canvas, f17, f33, f16, wf2Var2.Rb, z2);
                            }
                        }
                    } else {
                        dg2Var3 = dg2Var4;
                        float f35 = M6;
                        f15 = lineWidth;
                        boolean z29 = z23;
                        str = "paintChatTimeBackground";
                        boolean z30 = z24;
                        kf2Var = kf2Var2;
                        c2 = 6;
                        c3 = 4;
                        i4 = i12;
                        z17 = false;
                        if (!wf2Var2.W5.a4() && !z29 && !z30) {
                            wf2Var2.G1(canvas, f25, i4, f35, 1.0f, z2);
                        }
                        wf2Var2 = this;
                        wf2Var2.U0(canvas, z29, z30, f21, f25, i4, f35, 1.0f, z2);
                        f21 = f21;
                        f16 = f35;
                        z18 = z29;
                        f17 = f25;
                    }
                    if (wf2Var2.W5.a4()) {
                        canvas2 = canvas;
                        wf2Var2.G1(canvas2, f17, i4, f16, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    dg2Var = dg2Var3;
                    dg2Var.d2 = dg2Var3.b();
                    if (z18 && z && wf2Var2.getParent() != null) {
                        ((View) wf2Var2.getParent()).invalidate();
                    }
                    f14 = f15;
                }
                canvas2.save();
                float f36 = f24 + f14;
                wf2Var2.S9 = f36;
                float M11 = (f27 - an.M(7.3f)) - staticLayout.getHeight();
                wf2Var2.T9 = M11;
                canvas2.translate(f36, M11);
                p3(canvas);
                staticLayout.draw(canvas2);
                canvas2.restore();
                ord.N2.setAlpha(255);
                c6 = z17;
                z3 = z16;
            } else {
                dg2Var = dg2Var4;
                kf2Var = kf2Var2;
                str = "paintChatTimeBackground";
                c = 2;
                c2 = 6;
                c3 = 4;
                if (wf2Var2.W5.C4()) {
                    i3 = -an.M(48.0f);
                    if (wf2Var2.k7) {
                        i3 -= an.M(4.0f);
                    }
                } else {
                    if (wf2Var2.F7) {
                        i2 = wf2Var2.C2() ? wf2Var2.getCommentButtonHeight() : an.M(43.0f);
                    } else {
                        i2 = 0;
                    }
                    i3 = -i2;
                }
                i4 = i3;
                if (wf2Var2.H2()) {
                    M = wf2Var2.getCompactNameTimeY();
                } else if (wf2Var2.G2()) {
                    M = wf2Var2.getCompactAfterTextTimeY();
                } else {
                    M = ((f21 - an.M((wf2Var2.I || wf2Var2.H) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i4;
                }
                float f37 = -staticLayout.getLineLeft(0);
                if (wf2Var2.W5.c6()) {
                    km9Var2.getClass();
                }
                if ((!yg2.T(wf2Var2.Ja) || wf2Var2.Ja.megagroup) && (wf2Var2.W5.k.flags & 1024) == 0 && wf2Var2.Fa == null && !dg2Var.G && !wf2Var2.w6 && !dg2Var.C) {
                    c4 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f37;
                    km9Var2.getClass();
                    int b3 = dg2Var.b();
                    int i18 = dg2Var.d2;
                    if (i18 >= 0 && i18 != b3 && !wf2Var2.Sb) {
                        wf2Var2.C0(i18, b3, z);
                    }
                    boolean z31 = wf2Var2.Sb;
                    if (z31) {
                        b3 = wf2Var2.Pb;
                    }
                    boolean z32 = (b3 & 4) != 0;
                    boolean z33 = (b3 & 8) != 0;
                    if (z31) {
                        int i19 = wf2Var2.Qb;
                        boolean z34 = (i19 & 4) != 0;
                        if ((i19 & 8) != 0) {
                            f7 = M;
                            z5 = true;
                        } else {
                            f7 = M;
                            z5 = false;
                        }
                        float f38 = i4;
                        boolean z35 = z34;
                        float f39 = f17;
                        c5 = 0;
                        f5 = f7;
                        wf2Var2.U0(canvas2, z35, z5, f21, f39, f38, f23, 1.0f - wf2Var2.Rb, z2);
                        boolean z36 = z5;
                        boolean z37 = z32;
                        boolean z38 = z33;
                        wf2Var2.U0(canvas, z37, z38, f21, f39, f38, f23, wf2Var2.Rb, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z37;
                        f17 = f39;
                        if (!wf2Var2.W5.a4()) {
                            if (!z35 && !z36) {
                                wf2Var2.G1(canvas, f17, f38, f6, 1.0f - wf2Var2.Rb, z2);
                            }
                            if (!z4 && !z38) {
                                wf2Var2.G1(canvas, f17, f38, f6, wf2Var2.Rb, z2);
                            }
                        }
                    } else {
                        c5 = 0;
                        boolean z39 = z32;
                        boolean z40 = z33;
                        f5 = M;
                        if (!wf2Var2.W5.a4() && !z39 && !z40) {
                            wf2Var2.G1(canvas, f17, i4, f23, 1.0f, z2);
                        }
                        wf2Var2 = this;
                        float f40 = f17;
                        wf2Var2.U0(canvas, z39, z40, f21, f40, i4, f23, 1.0f, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z39;
                        f17 = f40;
                    }
                    if (wf2Var2.W5.a4()) {
                        canvas2 = canvas;
                        wf2Var2.G1(canvas2, f17, i4, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    dg2Var.d2 = dg2Var.b();
                    if (z4 && z && wf2Var2.getParent() != null) {
                        ((View) wf2Var2.getParent()).invalidate();
                    }
                    f37 = lineWidth2;
                    c4 = c5;
                }
                canvas2.save();
                if (dg2Var.U0 && dg2Var.N1 != 1.0f) {
                    if (dg2Var.V0 != null) {
                        canvas2.translate(f24 + f37, f5);
                        int alpha4 = ord.N2.getAlpha();
                        ord.N2.setAlpha((int) (alpha4 * dg2Var.N1));
                        dg2Var.V0.draw(canvas2);
                        ord.N2.setAlpha(alpha4);
                        dg2Var.W0.draw(canvas2);
                    } else {
                        int alpha5 = ord.N2.getAlpha();
                        canvas2.save();
                        canvas2.translate(dg2Var.j1 + f37, f5);
                        float f41 = alpha5;
                        ord.N2.setAlpha((int) ((1.0f - dg2Var.N1) * f41));
                        dg2Var.W0.draw(canvas2);
                        canvas2.restore();
                        canvas2.translate(f24 + f37, f5);
                        ord.N2.setAlpha((int) (f41 * dg2Var.N1));
                        staticLayout.draw(canvas2);
                        ord.N2.setAlpha(alpha5);
                    }
                } else {
                    float f42 = f24 + f37;
                    wf2Var2.S9 = f42;
                    wf2Var2.T9 = f5;
                    canvas2.translate(f42, f5);
                    p3(canvas);
                    staticLayout.draw(canvas2);
                }
                canvas2.restore();
                z3 = c4 == 1 ? 1 : 0;
                c6 = c4;
            }
            int i20 = i4;
            if (wf2Var2.W5.a4()) {
                int b4 = dg2Var.b();
                int i21 = dg2Var.d2;
                if (i21 >= 0 && i21 != b4 && !wf2Var2.Sb) {
                    wf2Var2.C0(i21, b4, z);
                }
                if (wf2Var2.Sb) {
                    b4 = wf2Var2.Pb;
                }
                boolean z41 = (b4 & 1) != 0 ? true : c6;
                boolean z42 = (b4 & 2) != 0 ? true : c6;
                if ((b4 & 4) != 0) {
                    i5 = b4;
                    z6 = true;
                } else {
                    i5 = b4;
                    z6 = c6;
                }
                if ((i5 & 8) != 0) {
                    z7 = z42;
                    f9 = f17;
                    z8 = z41;
                    z9 = true;
                } else {
                    z7 = z42;
                    f9 = f17;
                    z8 = z41;
                    z9 = c6;
                }
                if (wf2Var2.sd != 0.0f) {
                    canvas2.save();
                    f10 = 0.0f;
                    canvas2.translate(0.0f, wf2Var2.sd);
                    r15 = true;
                } else {
                    f10 = 0.0f;
                    r15 = c6;
                }
                if (wf2Var2.Sb) {
                    int i22 = wf2Var2.Qb;
                    if ((i22 & 1) != 0) {
                        z10 = z8;
                        z11 = true;
                    } else {
                        z10 = z8;
                        z11 = c6;
                    }
                    boolean z43 = (i22 & 2) != 0 ? true : c6;
                    if ((i22 & 4) != 0) {
                        z12 = z6;
                        z13 = true;
                    } else {
                        z12 = z6;
                        z13 = c6;
                    }
                    if ((i22 & 8) != 0) {
                        z14 = z9;
                        z15 = true;
                    } else {
                        z14 = z9;
                        z15 = c6;
                    }
                    if (!z13 && z43 && z7 && !z11 && z10) {
                        dg2Var2 = dg2Var;
                        f8 = f10;
                        z6 = z12;
                        c7 = 7;
                        c8 = 1;
                        wf2Var2.B1(canvas2, z10, z7, z6, z14, f9, z3, i20, f21, wf2Var2.Rb, true, z2);
                    } else {
                        f8 = f10;
                        dg2Var2 = dg2Var;
                        c7 = 7;
                        c8 = 1;
                        float f43 = i20;
                        wf2Var2.B1(canvas, z11, z43, z13, z15, f9, z3, f43, f21, 1.0f - wf2Var2.Rb, false, z2);
                        z6 = z12;
                        wf2Var2.B1(canvas, z10, z7, z6, z14, f9, z3, f43, f21, wf2Var2.Rb, false, z2);
                    }
                    wf2Var = this;
                    canvas2 = canvas;
                } else {
                    f8 = f10;
                    dg2Var2 = dg2Var;
                    c7 = 7;
                    c8 = 1;
                    canvas2 = canvas;
                    B1(canvas2, z8, z7, z6, z9, f9, z3, i20, f21, 1.0f, false, z2);
                    wf2Var = this;
                }
                if (r15 != false) {
                    canvas2.restore();
                }
                dg2Var2.d2 = dg2Var2.b();
                if (z && z6 && wf2Var.getParent() != null) {
                    ((View) wf2Var.getParent()).invalidate();
                }
            } else {
                wf2Var = wf2Var2;
                f8 = 0.0f;
                c7 = 7;
                c8 = 1;
            }
            canvas2.restore();
            if (wf2Var.wa != null) {
                if (wf2Var.ua == f8 || wf2Var.va == f8) {
                    wf2Var.w();
                }
                wf2Var.Aa.rewind();
                RectF rectF2 = an.P;
                kf2 kf2Var3 = kf2Var;
                rectF2.set(kf2Var3.O0, kf2Var3.P0, kf2Var3.v(), kf2Var3.w());
                int[] iArr2 = kf2Var3.a1;
                float f44 = iArr2[c6];
                float[] fArr = wf2Var.Ba;
                fArr[c8] = f44;
                fArr[c6] = f44;
                float f45 = iArr2[c8];
                fArr[3] = f45;
                fArr[c] = f45;
                float f46 = iArr2[c];
                fArr[5] = f46;
                fArr[c3] = f46;
                float f47 = iArr2[3];
                fArr[c7] = f47;
                fArr[c2] = f47;
                Path path = wf2Var.Aa;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF2, fArr, direction);
                canvas2.save();
                canvas2.clipPath(wf2Var.Aa);
                wf2Var.Aa.rewind();
                rectF2.set(wf2Var.ua - an.M(12.0f), wf2Var.va - an.M(8.0f), wf2Var.ua + ord.F3.getIntrinsicWidth() + an.M(14.0f) + wf2Var.wa.getWidth() + an.M(12.0f), wf2Var.va + wf2Var.wa.getHeight() + an.M(8.0f));
                wf2Var.Aa.addRoundRect(rectF2, an.M(32.0f), an.M(32.0f), direction);
                canvas2.clipPath(wf2Var.Aa, Region.Op.DIFFERENCE);
                if (wf2Var.pa == null) {
                    r8b r8bVar = wf2Var.za;
                    if (r8bVar == null) {
                        r8bVar = new r8b();
                        wf2Var.za = r8bVar;
                    }
                    r8bVar.h(gr2.p(-1, 82));
                    wf2Var.za.setBounds((int) kf2Var3.O0, (int) kf2Var3.P0, (int) kf2Var3.v(), (int) kf2Var3.w());
                    wf2Var.za.draw(canvas2);
                }
                wf2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, wf2Var.getWidth(), wf2Var.getHeight(), (int) (wf2Var.ta * 255.0f), 31);
                int alpha6 = ord.c2.getAlpha();
                ord.c2.setAlpha((int) (alpha6 * 0.7f));
                canvas.drawRoundRect(rectF2, an.M(32.0f), an.M(32.0f), ord.c2);
                ord.c2.setAlpha(alpha6);
                canvas.translate(wf2Var.ua + an.M(4.0f), wf2Var.va);
                Drawable drawable = ord.F3;
                char c10 = c6;
                drawable.setBounds(c10, c10, drawable.getIntrinsicWidth(), ord.F3.getIntrinsicHeight());
                ord.F3.draw(canvas);
                canvas.translate(ord.F3.getIntrinsicWidth() + an.M(6.0f), f8);
                wf2Var.wa.draw(canvas);
                canvas.restore();
                if (wf2Var.t2 != null && kf2Var3.U0 && wf2Var.D2 == 0) {
                    int i23 = pxa.U0;
                    if (i23 > c) {
                        M2 = an.M(i23 - c9);
                        z3 = pxa.U0 >= 10 ? c8 : c10;
                    } else {
                        M2 = an.M(i23);
                    }
                    int M12 = (int) (kf2Var3.O0 + an.M(9.0f));
                    int M13 = (int) (kf2Var3.P0 + an.M(6.0f));
                    float M14 = M12 - an.M(4.0f);
                    float M15 = M13 - an.M(1.5f);
                    int M16 = an.M(4.0f) + wf2Var.c2 + M12;
                    if (z3) {
                        f8 = 2.0f;
                    }
                    rectF.set(M14, M15, an.M(f8) + M16, an.M(1.5f) + wf2Var.t2.getHeight() + M13);
                    canvas.drawRoundRect(rectF, M2, M2, wf2Var.h2(str));
                    canvas.save();
                    canvas.translate(M12 + (z3 ? c9 : c10), M13);
                    wf2Var.t2.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean D2() {
        vh7 vh7Var = this.W5;
        if (vh7Var != null) {
            vh7Var.getClass();
            return pxa.B0;
        }
        return ord.h1(this.pc);
    }

    public final void D3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            lw7 lw7Var = this.kd;
            dg2 dg2Var = this.Hb;
            if (lw7Var != null && lw7Var.h) {
                this.sd = 0.0f;
            } else {
                float f = i2 + i4 + dg2Var.j0;
                this.sd = f - ((int) f);
            }
            drawable.setBounds((int) (i + dg2Var.h0), (int) (i2 + dg2Var.k0), (int) (i + i3 + dg2Var.i0), (int) (i2 + i4 + dg2Var.j0));
            if (drawable == this.T6) {
                this.Q8.set(drawable.getBounds());
            }
        }
    }

    public final boolean E(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.W5.D == 12) {
            xf2 xf2Var = this.z2;
            if (xf2Var == null) {
                xf2Var = new xf2(this);
                this.z2 = xf2Var;
            }
            wf2 wf2Var = xf2Var.a;
            vh7 vh7Var = wf2Var.W5;
            int[] iArr = wf2Var.Q2;
            Drawable[] drawableArr = wf2Var.M2;
            if (vh7Var.D == 12) {
                int x = (int) motionEvent.getX();
                int T1 = (int) wf2Var.T1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = xf2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < xf2Var.g.size(); i++) {
                            rf2 rf2Var = (rf2) xf2Var.g.get(i);
                            float f = x;
                            float f2 = T1;
                            if (rf2Var.e.contains(f, f2)) {
                                p71 p71Var = rf2Var.f;
                                if (p71Var == null) {
                                    p71Var = new p71(wf2Var);
                                    rf2Var.f = p71Var;
                                }
                                p71Var.c(true);
                                e4a e4aVar = rf2Var.g;
                                if (e4aVar != null) {
                                    e4aVar.setHotspot(f, f2);
                                    rf2Var.g.setState(iArr);
                                }
                                wf2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = T1;
                    if (wf2Var.y2.contains(f3, f4)) {
                        xf2Var.h = true;
                        wf2Var.fb.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        wf2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (xf2Var.h) {
                        if (wf2Var.rb != null) {
                            ArrayList arrayList2 = xf2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                wf2Var.rb.r1(wf2Var, ((rf2) xf2Var.g.get(0)).a);
                            } else {
                                wf2Var.rb.r1(wf2Var, 5);
                            }
                        }
                        wf2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        xf2Var.h = false;
                        wf2Var.fb.c(false);
                        wf2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = xf2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < xf2Var.g.size(); i2++) {
                            rf2 rf2Var2 = (rf2) xf2Var.g.get(i2);
                            p71 p71Var2 = rf2Var2.f;
                            if (p71Var2 != null && p71Var2.i) {
                                pf2 pf2Var = wf2Var.rb;
                                if (pf2Var != null) {
                                    pf2Var.r1(wf2Var, rf2Var2.a);
                                }
                                e4a e4aVar2 = rf2Var2.g;
                                if (e4aVar2 != null) {
                                    e4aVar2.setState(StateSet.NOTHING);
                                }
                                rf2Var2.f.c(false);
                                wf2Var.playSoundEffect(0);
                                wf2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (xf2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, T1);
                        return false;
                    }
                    ArrayList arrayList4 = xf2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= xf2Var.g.size()) {
                                break;
                            }
                            rf2 rf2Var3 = (rf2) xf2Var.g.get(i3);
                            p71 p71Var3 = rf2Var3.f;
                            if (p71Var3 != null && p71Var3.i) {
                                e4a e4aVar3 = rf2Var3.g;
                                if (e4aVar3 != null) {
                                    e4aVar3.setHotspot(x, T1);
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

    public final void E0(boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.E0(boolean):void");
    }

    public final void E1(float f, float f2, Canvas canvas, boolean z) {
        int i;
        float f3;
        vh7 vh7Var = this.W5;
        if (vh7Var == null) {
            return;
        }
        if (this.Yd == null) {
            this.Yd = new eod(qo6.M0(2131742955, null), 14.0f, an.o());
            this.be = new Paint(1);
            Paint paint = new Paint(1);
            this.ce = paint;
            paint.setColor(-16777216);
            this.ce.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            qj9 qj9Var = new qj9(2131624314, an.M(26.0f), an.M(26.0f));
            this.Zd = qj9Var;
            qj9Var.I(0);
            this.Zd.F(true);
            this.Zd.N(this);
        }
        if (vh7Var.a4()) {
            i = ord.Dc;
        } else {
            i = ord.lk;
        }
        int u0 = ord.u0(i, this.pc);
        if (this.ae != u0) {
            this.ae = u0;
            qj9 qj9Var2 = this.Zd;
            qj9Var2.d0 = true;
            qj9Var2.M(u0, "Artboard Outlines");
            this.Zd.j();
            this.Zd.R(0L);
        }
        float M = an.M(28.0f);
        float M2 = an.M(22.0f);
        float M3 = an.M(8.0f) + M2 + an.M(3.0f) + this.Yd.c + an.M(12.0f);
        float f4 = this.y3;
        th7 th7Var = this.s3;
        if (th7Var != null) {
            f3 = th7Var.c;
        } else {
            f3 = M3;
        }
        float max = (Math.max(M3, f3) / 2.0f) + f4;
        float f5 = M3 / 2.0f;
        float f6 = M / 2.0f;
        RectF rectF = this.Wd;
        rectF.set(max - f5, f - f6, f5 + max, f + f6);
        float a = this.de.a(0.04f);
        canvas.save();
        canvas.scale(a, a, max, f);
        if (z) {
            this.ce.setAlpha((int) (255.0f * f2));
            canvas.drawRoundRect(rectF, f6, f6, this.ce);
            canvas.restore();
            return;
        }
        this.be.setColor(ord.q1(0.156f * f2, u0));
        canvas.drawRoundRect(rectF, f6, f6, this.be);
        int M4 = (int) ((rectF.left + an.M(8.0f)) - an.M(2.0f));
        int M5 = (int) (f - an.M(13.0f));
        this.Zd.setBounds(M4, M5, an.M(26.0f) + M4, an.M(26.0f) + M5);
        this.Zd.setAlpha((int) (Color.alpha(u0) * f2));
        this.Zd.draw(canvas);
        this.Yd.c(rectF.left + an.M(8.0f) + M2 + an.M(3.0f), f, f2, u0, canvas);
        canvas.restore();
    }

    public final boolean E2() {
        vh7 vh7Var;
        int i;
        if (C2() && !this.H && (i = (vh7Var = this.W5).D) != 16 && i != 27 && !vh7Var.s3() && !this.W5.C4()) {
            vh7 vh7Var2 = this.W5;
            if (vh7Var2.G != null || vh7Var2.d1() != 0 || this.W5.k.post) {
                nh7 nh7Var = this.O;
                if (nh7Var == null || (nh7Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void E3() {
        this.E6 = true;
        this.F6 = 1000;
        this.H6 = System.currentTimeMillis();
        invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void F(boolean z) {
        boolean z2;
        byte b = this.P1;
        if (b != 3 && b != 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        i4(true, z2, false);
    }

    public final void F0() {
        int i;
        int i2;
        int i3 = this.d4;
        int i4 = this.g6;
        RadialProgress2 radialProgress2 = this.T0;
        if (i3 == 0) {
            this.d4 = 1;
            radialProgress2.n(false, 0.0f);
            vh7 vh7Var = this.W5;
            if (vh7Var != null && !vh7Var.W2()) {
                this.W5.P = true;
            }
            byte b = this.P1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    A0(this.Q1);
                    hk4 I = hk4.I(i4);
                    TLRPC.Document document = this.Q1;
                    vh7 vh7Var2 = this.W5;
                    if (vh7.f6(vh7Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    I.a0(document, vh7Var2, 2, i2);
                    this.W5.l1 = false;
                }
            } else {
                hk4 I2 = hk4.I(i4);
                TLRPC.Document document2 = this.Q1;
                vh7 vh7Var3 = this.W5;
                if (vh7.f6(vh7Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                I2.a0(document2, vh7Var3, 2, i);
                this.W5.l1 = false;
            }
            radialProgress2.j(getMiniIconForCurrentState(), false, true);
            invalidate();
        } else if (i3 == 1) {
            byte b2 = this.P1;
            if ((b2 == 3 || b2 == 5 || b2 == 7) && MediaController.x().H(this.W5)) {
                MediaController.x().l(true, true, false, false);
            }
            this.d4 = 0;
            this.W5.l1 = true;
            hk4.I(i4).g(this.Q1);
            radialProgress2.j(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void F1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.F1(android.graphics.Canvas, int):void");
    }

    public final boolean F2() {
        if (n2() && this.H && this.O == null && !this.E9 && this.Tc == 0) {
            return true;
        }
        return false;
    }

    public final void F3(byte[] bArr) {
        vh7 vh7Var = this.X5;
        if (vh7Var == null) {
            vh7Var = this.W5;
        }
        if (vh7Var == null) {
            this.u3 = null;
            return;
        }
        bj9 bj9Var = this.u3;
        if (bj9Var == null || !bj9Var.f || !Arrays.equals(bj9Var.g, bArr)) {
            this.u3 = new bj9(this, vh7Var.i1(), bArr);
        }
        this.E0 = true;
    }

    public final boolean G(MotionEvent motionEvent) {
        if (this.W5.K3()) {
            int x = (int) motionEvent.getX();
            int T1 = (int) T1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                float f2 = this.S9;
                if (f >= f2 && f <= f2 + this.V9) {
                    float f3 = T1;
                    float f4 = this.T9;
                    if (f3 >= f4 && f3 <= f4 + an.M(20.0f)) {
                        this.p4 = true;
                        invalidate();
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p4) {
                this.p4 = false;
                playSoundEffect(0);
                this.rb.S0();
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final void G0() {
        vh7 vh7Var = this.W5;
        if (vh7Var != null) {
            vh7Var.L0 = !vh7Var.L0;
            pf2 pf2Var = this.rb;
            if (pf2Var != null) {
                pf2Var.l1(this, true);
            }
        }
    }

    public final void G1(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        boolean z2;
        float f5;
        float f6;
        double d;
        boolean z3;
        boolean z4;
        boolean z5;
        Drawable g2;
        float f7;
        float f8;
        float f9;
        boolean z6;
        boolean z7;
        String str;
        Drawable g22;
        float m;
        float f10;
        String str2;
        Drawable g23;
        if (f4 != 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = (f4 * 0.5f) + 0.5f;
        float f12 = f * f4;
        this.R.getClass();
        int alpha = ord.N2.getAlpha();
        float i2 = i2(f2);
        StaticLayout staticLayout = this.Fa;
        dg2 dg2Var = this.Hb;
        float f13 = 0.0f;
        if (staticLayout == null && !dg2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = dg2Var.k1;
            if (z8) {
                f5 = this.X9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = dg2Var.G;
            d = 1.0d;
            if (z9 && dg2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && dg2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && dg2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Xb || !dg2Var.o1) && z8 && !z3) {
                float f15 = dg2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = dg2Var.N1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            qh7 qh7Var = this.N;
            if (qh7Var != null) {
                ph7 ph7Var = qh7Var.m;
                if (ph7Var.j) {
                    f14 += ph7Var.g;
                }
            }
            if (dg2Var.x0) {
                f14 += this.le;
            }
            boolean Z3 = Z3();
            vh7 vh7Var = this.W5;
            if (Z3) {
                if (vh7Var.d6()) {
                    g2 = g2("drawableMsgStickerReplies");
                } else {
                    g2 = ord.V3;
                }
            } else if (!vh7Var.a4()) {
                if (z) {
                    g2 = ord.L3;
                } else {
                    g2 = ord.K3;
                }
            } else {
                g2 = g2("drawableMsgOutReplies");
            }
            float m2 = ai0.m(g2, f14, i2, ord.N2.getTextSize());
            if (z3) {
                f7 = dg2Var.N1 * f12;
            } else if (z4) {
                f7 = (1.0f - dg2Var.N1) * f12;
            } else {
                f7 = f12;
            }
            g2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, kl4.x(an.M(3.0f) + m2, this.Ga, 2.0f, f14), g2.getBounds().centerY());
            }
            g2.draw(canvas);
            g2.setAlpha(255);
            if (dg2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = m2;
                    ord.N2.setAlpha((int) ((1.0d - dg2Var.N1) * alpha));
                    canvas.translate(f14 + f8 + an.M(3.0f), i2);
                    dg2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = m2;
                }
                ord.N2.setAlpha((int) (alpha * f7));
            } else {
                f8 = m2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + an.M(3.0f), i2);
            StaticLayout staticLayout2 = this.Fa;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = dg2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.Fa != null) {
                f13 = f8 + this.Ga + an.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (dg2Var.G) {
                ord.N2.setAlpha(alpha);
            }
            dg2Var.K = f14;
        }
        if (this.Ca != null) {
            boolean z10 = dg2Var.k1;
            if (z10) {
                f10 = this.X9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Xb || !dg2Var.o1) && z10) {
                float f18 = dg2Var.L;
                float f19 = dg2Var.N1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            qh7 qh7Var2 = this.N;
            if (qh7Var2 != null) {
                ph7 ph7Var2 = qh7Var2.m;
                if (ph7Var2.j) {
                    f17 += ph7Var2.g;
                }
            }
            if (dg2Var.x0) {
                f17 += this.le;
            }
            boolean Z32 = Z3();
            vh7 vh7Var2 = this.W5;
            if (Z32) {
                if (vh7Var2.d6()) {
                    g23 = g2("drawableMsgStickerViews");
                } else {
                    g23 = ord.U3;
                }
            } else if (!vh7Var2.a4()) {
                if (z) {
                    g23 = ord.H3;
                } else {
                    g23 = ord.G3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                g23 = g2(str2);
            }
            float m3 = ai0.m(g23, f17, an.M(1.5f) + i2, ord.N2.getTextSize() - an.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((an.M(3.0f) + g23.getIntrinsicWidth()) + this.Da) / 2.0f) + f17, g23.getBounds().centerY());
            }
            g23.setAlpha((int) (f12 * 255.0f));
            g23.draw(canvas);
            g23.setAlpha(255);
            if (dg2Var.g2 != null) {
                canvas.save();
                ord.N2.setAlpha((int) ((d - dg2Var.N1) * alpha));
                canvas.translate(f17 + m3 + an.M(3.0f), i2);
                dg2Var.g2.draw(canvas);
                canvas.restore();
                ord.N2.setAlpha((int) (alpha * dg2Var.N1));
            }
            canvas.save();
            canvas.translate(f17 + m3 + an.M(3.0f), i2);
            this.Ca.draw(canvas);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.Da + m3 + an.M(f6) + f13;
            if (dg2Var.g2 != null) {
                ord.N2.setAlpha(alpha);
            }
            dg2Var.M = f17;
        }
        boolean z11 = this.w6;
        if (!z11 && !dg2Var.C) {
            return;
        }
        boolean z12 = dg2Var.k1;
        if (z12) {
            f9 = this.X9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = dg2Var.C;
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
        if (!this.Xb && z12 && !z6) {
            float f21 = dg2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = dg2Var.N1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        qh7 qh7Var3 = this.N;
        if (qh7Var3 != null) {
            ph7 ph7Var3 = qh7Var3.m;
            if (ph7Var3.j) {
                f20 += ph7Var3.g;
            }
        }
        if (dg2Var.x0) {
            f20 += this.le;
        }
        boolean Z33 = Z3();
        vh7 vh7Var3 = this.W5;
        if (Z33) {
            if (vh7Var3.d6()) {
                g22 = g2("drawableMsgStickerPinned");
            } else {
                g22 = ord.T3;
            }
        } else if (!vh7Var3.a4()) {
            if (z) {
                g22 = ord.P3;
            } else {
                g22 = ord.O3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            g22 = g2(str);
        }
        if (dg2Var.C) {
            boolean z14 = this.w6;
            float f23 = dg2Var.N1;
            float f24 = f12 * 255.0f;
            if (z14) {
                g22.setAlpha((int) (f24 * f23));
                m = ai0.m(g22, f20, i2, ord.N2.getTextSize() + an.M(1.0f));
            } else {
                g22.setAlpha((int) ((1.0f - f23) * f24));
                m = ai0.m(g22, f20, i2, ord.N2.getTextSize() + an.M(1.0f));
            }
        } else {
            g22.setAlpha((int) (f12 * 255.0f));
            m = ai0.m(g22, f20, i2, ord.N2.getTextSize() + an.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (m / 2.0f) + f20, g22.getBounds().centerY());
        }
        g22.draw(canvas);
        g22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        dg2Var.D = f20;
    }

    public final boolean G2() {
        ArrayList arrayList;
        if (n2() && !E2() && this.N == null) {
            vh7 vh7Var = this.W5;
            int i = vh7Var.D;
            if ((i == 0 || i == 19) && !this.U1 && !this.W1 && !this.X1 && this.m0 == 0 && this.U9 != null && this.R.p && !vh7Var.x2 && (arrayList = vh7Var.C2) != null && !arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void G3(CharacterStyle characterStyle) {
        int i;
        int i2;
        int i3;
        int i4;
        vh7 vh7Var = this.X5;
        if (vh7Var == null) {
            vh7Var = this.W5;
        }
        this.E0 = false;
        ArrayList arrayList = this.D4;
        if (vh7Var != null && vh7Var.k.message != null && characterStyle != null) {
            if (this.s3 != null && !TextUtils.isEmpty(vh7Var.z)) {
                CharSequence charSequence = vh7Var.z;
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
                        for (int i6 = 0; i6 < this.s3.f.size(); i6++) {
                            sh7 sh7Var = (sh7) this.s3.f.get(i6);
                            if (i4 >= sh7Var.n && i4 < sh7Var.r) {
                                this.D0 = i6;
                                this.E0 = false;
                                w3();
                                try {
                                    fj6 q3 = q3();
                                    q3.d(sh7Var.e, i4, 0.0f);
                                    sh7Var.e.getSelectionPath(i4, i3, q3);
                                    if (i3 >= sh7Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.s3.f.size(); i7++) {
                                            sh7 sh7Var2 = (sh7) this.s3.f.get(i7);
                                            int i8 = sh7Var2.r - sh7Var2.n;
                                            fj6 q32 = q3();
                                            q32.d(sh7Var2.e, 0, sh7Var2.w);
                                            sh7Var2.e.getSelectionPath(0, i3 - sh7Var2.n, q32);
                                            if (i3 < (sh7Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = vh7Var.v;
            if ((charSequence2 instanceof Spanned) && vh7Var.C2 != null) {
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
                    for (int i10 = 0; i10 < vh7Var.C2.size(); i10++) {
                        sh7 sh7Var3 = (sh7) vh7Var.C2.get(i10);
                        if (i2 >= sh7Var3.n && i2 < sh7Var3.r) {
                            this.D0 = i10;
                            this.E0 = false;
                            w3();
                            try {
                                fj6 q33 = q3();
                                q33.d(sh7Var3.e, i2, 0.0f);
                                sh7Var3.e.getSelectionPath(i2, i, q33);
                                if (i >= sh7Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < vh7Var.C2.size(); i11++) {
                                        sh7 sh7Var4 = (sh7) vh7Var.C2.get(i11);
                                        int i12 = sh7Var4.r - sh7Var4.n;
                                        fj6 q34 = q3();
                                        q34.d(sh7Var4.e, 0, sh7Var4.w);
                                        sh7Var4.e.getSelectionPath(0, i - sh7Var4.n, q34);
                                        if (i < (sh7Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                mk4.g(e2, true);
                            }
                            invalidate();
                            return;
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.D0 = -1;
                this.E0 = false;
                w3();
                invalidate();
            }
        } else if (!arrayList.isEmpty()) {
            this.D0 = -1;
            this.E0 = false;
            w3();
            invalidate();
        }
    }

    public final boolean H(MotionEvent motionEvent) {
        float f;
        pf2 pf2Var;
        vh7 vh7Var = this.W5;
        if (vh7Var == null || vh7Var.Q0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.m0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - an.M(f);
        float f3 = this.V9;
        if (this.W5.B0) {
            f2 = 1.0f - this.q4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - an.M(2.0f);
        int timeY = ((int) getTimeY()) - an.M(2.0f);
        RectF rectF = an.P;
        rectF.set(M2, timeY, an.M(16.0f) + M2 + this.V9, an.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), T1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.o0 == null) {
                    this.o0 = new p71(this);
                }
                this.Hc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.Hc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.Hc && (pf2Var = this.rb) != null) {
                pf2Var.e2(this);
            }
            this.Hc = false;
        } else if (motionEvent.getAction() == 3) {
            this.Hc = false;
        }
        p71 p71Var = this.o0;
        if (p71Var != null) {
            p71Var.c(this.Hc);
        }
        return this.Hc;
    }

    @Override
    public final void H0(float f) {
        vh7 vh7Var = this.W5;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
        vh7Var.i0 = (int) (vh7Var.P0() * f);
        o4();
    }

    public final void H1(Canvas canvas, float f, Runnable runnable) {
        vg7 vg7Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.e5()) {
            RadialProgress2 radialProgress2 = this.T0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            sz6 sz6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((an.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * an.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((an.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * an.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = an.P;
            rectF3.set(rectF2);
            rectF3.inset(-an.M(1.0f), -an.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (K2()) {
                vg7Var = this.U6;
            } else {
                vg7Var = this.T6;
            }
            sz6Var.B = vg7Var;
            radialProgress2.j.B = vg7Var;
            radialProgress2.I = f;
            runnable.run();
            if (this.d1 == null) {
                Paint paint2 = new Paint(1);
                this.d1 = paint2;
                f2 = 1.0f;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            } else {
                f2 = 1.0f;
            }
            if (f < f2) {
                canvas2.save();
                float f3 = f2 - f;
                float f4 = 0.7f * f3;
                canvas2.scale(f4, f4, rectF2.centerX(), an.V1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.e1 == null) {
                    qj9 qj9Var = new qj9(2131624022, an.M(32.0f), an.M(32.0f), true, null);
                    this.e1 = qj9Var;
                    qj9Var.N(this);
                    this.e1.F(true);
                    this.e1.G(1);
                    this.e1.start();
                }
                this.e1.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (this.f1 == null) {
                    i = 1;
                    this.f1 = new Paint(1);
                } else {
                    i = 1;
                }
                if (this.g1 == null) {
                    Paint paint3 = new Paint(i);
                    this.g1 = paint3;
                    paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                if (this.h1 == null) {
                    Paint paint4 = new Paint(i);
                    this.h1 = paint4;
                    paint4.setStyle(Paint.Style.STROKE);
                }
                int i3 = radialProgress2.u;
                if (i3 >= 0) {
                    i2 = ord.u0(i3, this.pc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.f1.setColor(i2);
                this.h1.setColor(i2);
                sz6Var.a(false);
                this.f1.setShader(sz6Var.d.getShader());
                this.h1.setShader(sz6Var.d.getShader());
                rectF3.set(this.e1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.f1);
                this.e1.m(canvas2, this.g1, 0L);
                canvas2.restore();
                canvas2.restore();
                this.h1.setAlpha((int) (255.0f * f3));
                this.h1.setStrokeWidth(an.M(1.66f));
                RectF rectF4 = this.i4;
                rectF4.set(rectF2);
                rectF4.inset(an.M(3.0f), an.M(3.0f));
                yga ygaVar = this.K4;
                canvas2.drawArc(rectF4, -90.0f, (1.0f - ygaVar.K) * (-360.0f), false, this.h1);
                xwd xwdVar = this.s5;
                if (xwdVar == null) {
                    xwdVar = new xwd();
                    this.s5 = xwdVar;
                }
                xwdVar.a((1.0f - ygaVar.K) * (-360.0f), f3, canvas, this.h1, rectF4);
                canvas2 = canvas;
            } else {
                qj9 qj9Var2 = this.e1;
                if (qj9Var2 != null) {
                    qj9Var2.y(true);
                    this.e1 = null;
                    if (this.s5 != null) {
                        this.s5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, an.M((f * 1.5f) + 10.0f) * f, this.d1);
            canvas2.restore();
            if (this.c1 == null) {
                me1 me1Var = new me1(3);
                this.c1 = me1Var;
                z = false;
                me1Var.g(-1, 0, 0);
                me1 me1Var2 = this.c1;
                me1Var2.i = 14.0f;
                me1Var2.e(10.0f);
                this.c1.a.setStrokeWidth(an.O(1.5f));
                z2 = true;
                this.c1.f(1, false, false);
                this.c1.j = -an.O(0.33f);
                this.c1.k = an.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            me1 me1Var3 = this.c1;
            me1Var3.i = f * 14.0f;
            me1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - an.M(10.0f), sin - an.M(10.0f), an.M(10.0f) + cos, an.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, an.M(10.0f) * f, paint);
            me1 me1Var4 = this.c1;
            if (an.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            me1Var4.d(z2);
            me1 me1Var5 = this.c1;
            me1Var5.n = cos;
            me1Var5.o = sin;
            me1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean H2() {
        if (this.W5 != null && this.N == null && !this.H5 && E2() && S2()) {
            return true;
        }
        return false;
    }

    public final void H3(int i) {
        vh7 vh7Var = this.X5;
        if (vh7Var == null) {
            vh7Var = this.W5;
        }
        if (vh7Var == null) {
            this.u3 = null;
            return;
        }
        bj9 bj9Var = this.u3;
        if (bj9Var == null || !bj9Var.e || bj9Var.c != (-i)) {
            this.u3 = new bj9(this, vh7Var.i1(), i);
        }
        this.E0 = true;
    }

    public final boolean I(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.W1) {
            zf2 J1 = J1();
            wf2 wf2Var = J1.a;
            boolean z = wf2Var.W1;
            ArrayList arrayList = wf2Var.O5;
            mj6 mj6Var = wf2Var.A4;
            if (z) {
                int x = (int) motionEvent.getX();
                int T1 = (int) wf2Var.T1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (wf2Var.R1 && wf2Var.B1 && wf2Var.U3 != -1 && x >= (i2 = wf2Var.Q3) && x <= an.M(48.0f) + i2 && T1 >= (i3 = wf2Var.R3) && T1 <= an.M(48.0f) + i3 && wf2Var.T0.i.q != 4) {
                        wf2Var.V3 = true;
                        wf2Var.invalidate();
                        return true;
                    } else if (wf2Var.R1 && wf2Var.X0.G(x, T1)) {
                        J1.v = true;
                        return true;
                    } else if (wf2Var.s2 == null || T1 < wf2Var.b2) {
                        return false;
                    } else {
                        try {
                            int M = x - ((wf2Var.s0 + an.M(10.0f)) + wf2Var.d2);
                            int i4 = T1 - wf2Var.b2;
                            int lineForVertical = wf2Var.s2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = wf2Var.s2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = wf2Var.s2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + wf2Var.s2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) wf2Var.W5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof mce) && !mce.h) || an.E1()) {
                                return false;
                            }
                            qj6 qj6Var = wf2Var.x4;
                            if (qj6Var == null || qj6Var.i != clickableSpanArr[0]) {
                                mj6Var.l(qj6Var, true);
                                qj6 qj6Var2 = new qj6(clickableSpanArr[0], wf2Var.pc, f, i4, 0);
                                wf2Var.x4 = qj6Var2;
                                if (wf2Var.W5.a4()) {
                                    i = ord.xc;
                                } else {
                                    i = ord.we;
                                }
                                qj6Var2.d(ord.u0(i, wf2Var.pc));
                                wf2Var.B0 = -10;
                                wf2Var.B4 = 2;
                                try {
                                    fj6 b = wf2Var.x4.b();
                                    int[] d2 = d2(spannable, wf2Var.x4.i);
                                    b.d(wf2Var.s2, d2[0], 0.0f);
                                    wf2Var.s2.getSelectionPath(d2[0], d2[1], b);
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                }
                                mj6Var.a(wf2Var.x4, 2);
                            }
                            wf2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (wf2Var.B4 != 2 && !J1.v && !wf2Var.V3) {
                        wf2Var.v3(2);
                        return false;
                    } else if (wf2Var.V3) {
                        wf2Var.V3 = false;
                        wf2Var.playSoundEffect(0);
                        wf2Var.E0(false);
                        wf2Var.invalidate();
                        return false;
                    } else {
                        qj6 qj6Var3 = wf2Var.x4;
                        if (qj6Var3 != null) {
                            CharacterStyle characterStyle = qj6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                g31.u(wf2Var.getContext(), ((URLSpan) wf2Var.x4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(wf2Var);
                            }
                            wf2Var.v3(2);
                            return false;
                        }
                        J1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            qr0 qr0Var = (qr0) arrayList.get(i5);
                            if (erc.c(qr0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                wf2Var.playSoundEffect(0);
                                wf2Var.rb.I0(wf2Var, qr0Var.i);
                                wf2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        wf2Var.v3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void I0(Canvas canvas, float f) {
        ArrayList arrayList;
        float f2;
        float f3;
        if (this.s3 == null) {
            return;
        }
        float f4 = this.z3;
        float f5 = this.y3;
        dg2 dg2Var = this.Hb;
        if (dg2Var.x0) {
            if (dg2Var.D0) {
                f4 -= getTranslationY();
                f3 = dg2Var.h0;
            } else if (dg2Var.t0) {
                float f6 = dg2Var.N1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (dg2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * dg2Var.s0);
            } else if (!vh7.d5(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                f3 = dg2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (dg2Var.b1) {
            float f11 = dg2Var.N1;
            if (f11 != 1.0f) {
                th7 th7Var = dg2Var.e1;
                if (th7Var != null) {
                    arrayList = th7Var.f;
                } else {
                    arrayList = null;
                }
                wn wnVar = dg2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (th7Var != null) {
                    f2 = th7Var.e;
                } else {
                    f2 = 0.0f;
                }
                J0(f8, f9, canvas, arrayList, wnVar, false, f12, f2, true);
                th7 th7Var2 = this.s3;
                if (th7Var2 != null) {
                    arrayList2 = th7Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                wn wnVar2 = this.Za;
                float f13 = f * dg2Var.N1;
                if (th7Var2 != null) {
                    f10 = th7Var2.e;
                }
                J0(f8, f9, canvas, arrayList3, wnVar2, true, f13, f10, true);
                return;
            }
        }
        th7 th7Var3 = this.s3;
        if (th7Var3 != null) {
            arrayList2 = th7Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        wn wnVar3 = this.Za;
        if (th7Var3 != null) {
            f10 = th7Var3.e;
        }
        J0(f8, f9, canvas, arrayList4, wnVar3, true, f, f10, true);
    }

    public final df2 I1() {
        df2 df2Var = this.Q4;
        if (df2Var == null) {
            df2 df2Var2 = new df2(this);
            this.Q4 = df2Var2;
            return df2Var2;
        }
        return df2Var;
    }

    public final boolean I2(vh7 vh7Var) {
        int i = vh7.r1(this.W5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.g6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - vh7Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - vh7Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public final void I3(String str) {
        J3(false, -1, str, false);
    }

    public final void J() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.J():void");
    }

    public final void J0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.wn r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.J0(float, float, android.graphics.Canvas, java.util.ArrayList, wn, boolean, float, float, boolean):void");
    }

    public final zf2 J1() {
        zf2 zf2Var = this.b1;
        if (zf2Var == null) {
            zf2 zf2Var2 = new zf2(this);
            this.b1 = zf2Var2;
            return zf2Var2;
        }
        return zf2Var;
    }

    public final boolean J2() {
        krd krdVar = this.pc;
        if (krdVar != null) {
            return krdVar.a();
        }
        return ord.I.o();
    }

    public final boolean J3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.J3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final boolean K(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.K(android.view.MotionEvent):boolean");
    }

    public final void K0(Canvas canvas, float f) {
        lw7 lw7Var;
        vh7 vh7Var = this.W5;
        if (vh7Var != null && !vh7Var.C4()) {
            float f2 = this.x0;
            dg2 dg2Var = this.Hb;
            if (dg2Var.o2) {
                float f3 = dg2Var.q2;
                float f4 = dg2Var.N1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (dg2Var.N1 != 1.0f && dg2Var.H0 && ((lw7Var = this.kd) == null || !lw7Var.h)) {
                canvas.save();
                vg7 vg7Var = this.T6;
                if (vg7Var != null) {
                    Rect bounds = vg7Var.getBounds();
                    if (this.W5.a4() && !this.I6 && !this.I) {
                        canvas.clipRect(an.M(4.0f) + bounds.left, an.M(4.0f) + bounds.top, bounds.right - an.M(10.0f), bounds.bottom - an.M(4.0f));
                    } else {
                        canvas.clipRect(an.M(4.0f) + bounds.left, an.M(4.0f) + bounds.top, bounds.right - an.M(4.0f), bounds.bottom - an.M(4.0f));
                    }
                }
                J0(this.r0, f5, canvas, dg2Var.I0, dg2Var.P0, false, (1.0f - dg2Var.N1) * f, this.W5.y2, false);
                vh7 vh7Var2 = this.W5;
                J0(this.r0, f5, canvas, vh7Var2.C2, this.Za, true, f * dg2Var.N1, vh7Var2.y2, false);
                canvas.restore();
            } else {
                vh7 vh7Var3 = this.W5;
                J0(this.r0, f5, canvas, vh7Var3.C2, this.Za, true, f, vh7Var3.y2, false);
            }
        }
        if (X3()) {
            I0(canvas, f);
        }
    }

    public final boolean K1(sf2 sf2Var, fj6 fj6Var, Layout layout, int i) {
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
                } else if (characterStyleArr[i2] == this.G4) {
                    sf2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (sf2Var.b != i) {
            return false;
        }
        fj6Var.rewind();
        int spanStart = spanned.getSpanStart(this.G4);
        int spanEnd = spanned.getSpanEnd(this.G4);
        fj6Var.c = true;
        fj6Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, fj6Var);
        fj6Var.a();
        this.E4.l();
        return true;
    }

    public boolean K2() {
        if (((isPressed() && this.J6) || ((!this.J6 && this.C6) || this.D6)) && !d4() && !v2()) {
            vh7 vh7Var = this.W5;
            if (vh7Var == null || !vh7Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K3(float f, float f2, float f3, float f4) {
        kf2 kf2Var = this.X0;
        kf2Var.h0(f, f2, f3, f4);
        byte b = this.P1;
        if (b != 4 && b != 2) {
            return;
        }
        this.S3 = (int) (kf2Var.O0 + an.M(8.0f));
        int M = (int) (kf2Var.P0 + an.M(8.0f));
        this.T3 = M;
        int i = this.S3;
        int M2 = an.M(24.0f) + this.T3;
        this.U0.o(i, M, an.M(24.0f) + i, M2);
        this.Q3 = (int) xr1.x(kf2Var.Q0, an.M(48.0f), 2.0f, f);
        int x = (int) xr1.x(kf2Var.R0, an.M(48.0f), 2.0f, kf2Var.P0);
        this.R3 = x;
        int i2 = this.Q3;
        int i3 = this.R3;
        this.T0.o(i2, x, an.M(48.0f) + i2, an.M(48.0f) + i3);
    }

    public final boolean L(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.L(android.view.MotionEvent):boolean");
    }

    public final void L0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.L0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final boolean L1(sf2 sf2Var, fj6 fj6Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (K1(sf2Var, fj6Var, ((sh7) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean L2() {
        if (!this.n1 && !this.E6 && !this.D6) {
            return false;
        }
        return true;
    }

    public final void L3(defpackage.vh7 r111, defpackage.qh7 r112, boolean r113, boolean r114, boolean r115, boolean r116) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.L3(vh7, qh7, boolean, boolean, boolean, boolean):void");
    }

    public final int M() {
        return hk4.I(this.g6).l(getFilename());
    }

    public final boolean M0() {
        vh7 vh7Var;
        if (this.qc && (vh7Var = this.W5) != null && vh7Var.a4() && ord.u0(ord.ob, this.pc) != 0) {
            return true;
        }
        return false;
    }

    public final int M1(int[] iArr, float f, float f2) {
        th7 th7Var;
        int i = -1;
        if (this.s3 != null) {
            float f3 = this.y3;
            if (f >= f3) {
                float f4 = this.z3;
                if (f2 >= f4 && f <= f3 + th7Var.c) {
                    dg2 dg2Var = this.Hb;
                    if (f2 <= f4 + th7Var.c(dg2Var)) {
                        float voiceHeaderShift = getVoiceHeaderShift();
                        float f5 = 0.0f;
                        if (voiceHeaderShift > 0.0f && f2 < (this.z3 + voiceHeaderShift) - an.M(4.0f)) {
                            return -1;
                        }
                        float f6 = f2 - this.z3;
                        sh7 sh7Var = null;
                        int i2 = 0;
                        while (i2 < this.s3.f.size()) {
                            sh7 sh7Var2 = (sh7) this.s3.f.get(i2);
                            if (sh7Var != null && sh7Var2.r(this.s3.f, dg2Var) > f6) {
                                break;
                            }
                            i2++;
                            sh7Var = sh7Var2;
                        }
                        if (sh7Var != null && sh7Var.e != null) {
                            float f7 = this.y3;
                            if (sh7Var.n()) {
                                f5 = this.s3.e;
                            }
                            float f8 = f - (f7 - f5);
                            int lineForVertical = sh7Var.e.getLineForVertical((int) (f6 - (sh7Var.r(this.s3.f, dg2Var) + sh7Var.f)));
                            float lineLeft = sh7Var.e.getLineLeft(lineForVertical);
                            if (f8 >= lineLeft && f8 <= sh7Var.e.getLineWidth(lineForVertical) + lineLeft) {
                                int offsetForHorizontal = sh7Var.e.getOffsetForHorizontal(lineForVertical, f8) + sh7Var.n;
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

    public final boolean M2() {
        if (this.X5 != null) {
            return this.b6;
        }
        return this.J;
    }

    public void M3(vh7 vh7Var, qh7 qh7Var, boolean z, boolean z2, boolean z3) {
        N3(vh7Var, qh7Var, z, z2, z3, false);
    }

    public final boolean N0(android.graphics.Canvas r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.N0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final void N1() {
        vh7 vh7Var = this.X5;
        if (vh7Var == null) {
            vh7Var = this.W5;
        }
        vh7 vh7Var2 = vh7Var;
        this.W5 = null;
        M3(vh7Var2, this.N, this.I, this.H, this.J);
    }

    public final boolean N2() {
        TLRPC.Chat chat = this.Ta;
        if (chat != null) {
            return chat.verified;
        }
        TLRPC.User user = this.Ra;
        if (user != null && user.verified) {
            return true;
        }
        return false;
    }

    public void N3(vh7 vh7Var, qh7 qh7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.R0) {
            L3(vh7Var, qh7Var, z, z2, z3, z4);
            return;
        }
        this.X5 = vh7Var;
        this.Y5 = qh7Var;
        this.a6 = z;
        this.Z5 = z2;
        this.b6 = z3;
        this.c6 = z4;
    }

    public final boolean O(MotionEvent motionEvent) {
        e4a e4aVar;
        wf2 wf2Var;
        pf2 pf2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.E9 && this.p9 != null && (e4aVar = this.b3) != null && (this.Ia != null || this.Ja != null)) {
            boolean contains = e4aVar.getBounds().contains((int) motionEvent.getX(), (int) T1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.c3 = contains;
                if (contains) {
                    this.b3.setHotspot((int) motionEvent.getX(), (int) T1(motionEvent));
                    this.b3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.c3 && (pf2Var = this.rb) != null) {
                    if (this.a7) {
                        TLRPC.User user = this.Sa;
                        if (user != null && user.bot_inline_placeholder == null) {
                            pf2Var.t0(this, user.id);
                        } else {
                            String p = zfe.p(user);
                            pf2 pf2Var2 = this.rb;
                            if (p == null) {
                                p = this.W5.k.via_bot_name;
                            }
                            pf2Var2.f0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.Ia;
                        if (user2 != null) {
                            pf2Var.X(this, user2, motionEvent.getX(), T1(motionEvent));
                        } else {
                            TLRPC.Chat chat3 = this.Ja;
                            if (chat3 != null) {
                                TLRPC.MessageFwdHeader messageFwdHeader = this.W5.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    int i2 = messageFwdHeader.channel_post;
                                    chat = this.Ta;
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
                                wf2Var = this;
                                pf2Var.U1(wf2Var, chat2, i, this.k1, this.l1, false);
                                wf2Var.b3.setState(StateSet.NOTHING);
                                wf2Var.c3 = false;
                                return wf2Var.c3;
                            }
                        }
                    }
                }
                wf2Var = this;
                wf2Var.b3.setState(StateSet.NOTHING);
                wf2Var.c3 = false;
                return wf2Var.c3;
            }
            wf2Var = this;
            return wf2Var.c3;
        }
        this.c3 = false;
        return false;
    }

    public void O0(Canvas canvas) {
        if (!this.W5.O0 && this.la != 1.0f) {
            kf2 kf2Var = this.X0;
            int[] iArr = kf2Var.a1;
            float f = iArr[0];
            float[] fArr = this.ja;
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
            this.ia.rewind();
            RectF rectF = an.P;
            rectF.set(kf2Var.O0, kf2Var.P0, kf2Var.v(), kf2Var.w());
            Path path = this.ia;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, fArr, direction);
            canvas.save();
            canvas.clipPath(this.ia);
            if (this.la != 0.0f) {
                this.ia.rewind();
                this.ia.addCircle(this.ma, this.na, this.oa * this.la, direction);
                canvas.clipPath(this.ia, Region.Op.DIFFERENCE);
            }
            if (this.W5.A5()) {
                kf2Var.g(canvas);
            } else {
                float f5 = kf2Var.O0;
                float f6 = kf2Var.P0;
                float f7 = kf2Var.Q0;
                float f8 = kf2Var.R0;
                ImageReceiver imageReceiver = this.Y0;
                imageReceiver.h0(f5, f6, f7, f8);
                imageReceiver.r0(kf2Var.a1);
                imageReceiver.g(canvas);
            }
            P0(canvas);
            canvas.restore();
        }
    }

    public final boolean O2(float f) {
        if (this.T6 != null) {
            int i = this.V6;
            if (f >= i && f <= i + this.W6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void O3(int i) {
        this.h = i;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            invalidate();
            z2();
        }
    }

    public void P0(Canvas canvas) {
        if (this.pa == null) {
            return;
        }
        canvas.save();
        kf2 kf2Var = this.X0;
        canvas.translate(kf2Var.O0, kf2Var.P0);
        this.pa.c(canvas, this, (int) kf2Var.Q0, (int) kf2Var.R0, kf2Var.getAlpha(), this.rd);
        canvas.restore();
        invalidate();
    }

    public final ColorFilter P1(int i, int i2) {
        ColorFilter[] colorFilterArr = this.pe;
        if (colorFilterArr == null) {
            this.qe = new int[3];
            colorFilterArr = new ColorFilter[3];
            this.pe = colorFilterArr;
        }
        if (i2 != this.qe[i] || colorFilterArr[i] == null) {
            this.qe[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.pe[i];
    }

    public final void P3(int i, int i2) {
        vg7 vg7Var;
        this.O0 = i;
        this.P0 = i2;
        this.Bb = i2;
        if ((this.W5 != null && q2() && this.W5.d6()) || ((vg7Var = this.T6) != null && vg7Var.a != null)) {
            invalidate();
        }
    }

    public final boolean Q(MotionEvent motionEvent) {
        pf2 pf2Var;
        TLRPC.User user;
        TLRPC.Document document;
        if (this.E9 && this.p9 != null && this.b3 != null && ((this.Ia != null || this.Ja != null) && this.Ma != null && this.Pa != null)) {
            boolean contains = this.h3.getBounds().contains((int) motionEvent.getX(), (int) T1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.i3 = contains;
                if (contains) {
                    this.h3.setHotspot((int) motionEvent.getX(), (int) T1(motionEvent));
                    this.h3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.i3 && (pf2Var = this.rb) != null && (user = this.Ia) != null) {
                    Drawable drawable = this.Pa.f[0];
                    if (drawable instanceof pn) {
                        document = ((pn) drawable).e;
                    } else {
                        document = null;
                    }
                    pf2Var.A(this, user, document, this.Oa);
                    z2();
                }
                this.h3.setState(StateSet.NOTHING);
                this.i3 = false;
            }
            return this.i3;
        }
        this.i3 = false;
        return false;
    }

    public final boolean Q0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        vh7 vh7Var;
        pf2 pf2Var;
        String str;
        boolean c = erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.g6;
        if (!c && !erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (erc.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                wpa B = wpa.B(i2);
                vh7 vh7Var2 = this.W5;
                if (vh7Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(vh7.E0(vh7Var2.k));
                    sb.append("_");
                    sb.append(vh7Var2.i1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) erc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (pf2Var = this.rb) != null && pf2Var.k1(this, 3) && TextUtils.equals(this.rb.P0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            wpa B2 = wpa.B(i2);
            if (this.W5 != null && keyboardButtonProto != null) {
                if (erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(vh7.E0(vh7Var.k) + "_" + vh7Var.i1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final boolean Q2() {
        if (this.X5 != null) {
            return this.c6;
        }
        return this.K;
    }

    public final void Q3() {
        R3(getX(), this.Ab, getMeasuredWidth(), this.Bb);
    }

    public final boolean R(defpackage.vh7 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.R(vh7):boolean");
    }

    public final void R0(float f, Canvas canvas, boolean z) {
        th7 th7Var;
        wn wnVar = this.Za;
        dg2 dg2Var = this.Hb;
        if (wnVar != null && (this.s3 != null || dg2Var.e1 != null)) {
            wnVar.a();
        }
        if (dg2Var.c1 && dg2Var.N1 != 1.0f && (th7Var = this.s3) != null && dg2Var.e1 != null) {
            boolean z2 = this.Vd;
            boolean z3 = !z2;
            if (z2) {
                th7Var = dg2Var.e1;
            }
            S0(canvas, th7Var, z3, z, f);
        } else {
            if (dg2Var.b1) {
                float f2 = dg2Var.N1;
                if (f2 != 1.0f) {
                    S0(canvas, dg2Var.e1, false, z, (1.0f - f2) * f);
                    S0(canvas, this.s3, true, z, f * dg2Var.N1);
                }
            }
            S0(canvas, this.s3, true, z, f);
        }
        if (!z) {
            I0(canvas, f);
        }
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.k != null && vh7Var.f5()) {
            vh7 vh7Var2 = this.W5;
            if (!vh7Var2.k.voiceTranscriptionFinal && v6e.o(vh7Var2)) {
                invalidate();
            }
        }
    }

    public final boolean R2() {
        int i;
        vh7 vh7Var = this.W5;
        if (vh7Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && vh7Var.f5()) {
            pf2 pf2Var = this.rb;
            if (pf2Var != null) {
                i = pf2Var.v0();
            } else {
                i = 0;
            }
            if (i > 0 && getMeasuredHeight() >= i * 0.75f) {
                return true;
            }
        }
        return false;
    }

    public final void R3(float f, float f2, int i, int i2) {
        this.Q.c(i, i2, f, f2 + this.c0 + this.j0 + this.l0);
    }

    @Override
    public final void S(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.S(java.lang.String):void");
    }

    public final void S0(android.graphics.Canvas r45, defpackage.th7 r46, boolean r47, boolean r48, float r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.S0(android.graphics.Canvas, th7, boolean, boolean, float):void");
    }

    public final vg7 S1(boolean z) {
        boolean z2;
        if (z) {
            nh7 nh7Var = this.O;
            if (nh7Var != null && (nh7Var.l & 8) == 0 && this.N.i && !this.M) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean a4 = this.W5.a4();
            boolean z3 = this.I6;
            if (a4) {
                if (!z3 && !this.M && !z2) {
                    this.T6 = r3("drawableMsgOut");
                } else {
                    this.T6 = r3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.M && !z2) {
                this.T6 = (vg7) g2("drawableMsgIn");
            } else {
                this.T6 = (vg7) g2("drawableMsgInMedia");
            }
        }
        this.T6.f();
        return this.T6;
    }

    public final boolean S2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        vh7 vh7Var = this.W5;
        if (!vh7Var.m2) {
            if (vh7.E0(vh7Var.k) != 489000 || (message = this.W5.k) == null || message.fwd_from == null) {
                if (!this.W5.C4() && !this.W5.H3()) {
                    if (!this.m6 || this.B6) {
                        TLRPC.Message message2 = this.W5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || dm3.n(peer) != dm3.n(this.W5.k.peer_id)) {
                            if (!E2()) {
                                if (!this.B6 || this.W5.D != 0) {
                                    if (!this.H && this.D9 && this.l6) {
                                        if (this.W5.a4()) {
                                            if ((this.W5.L4() && this.W5.A3()) || this.W5.k2) {
                                                return true;
                                            }
                                        } else {
                                            return true;
                                        }
                                    }
                                    if (!this.W5.K3() || this.W5.k.fwd_from.from_id != null) {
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

    public final boolean T(MotionEvent motionEvent) {
        byte b;
        nh7 nh7Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!D2() || this.W5.D == 16) && (((b = this.P1) != 5 && b != 1) || (nh7Var = this.O) == null || (nh7Var.l & 4) != 0)) {
            int i3 = this.W5.D;
            if (i3 == 16) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (!z) {
                if ((b == 1 || i3 == 12 || b == 5 || b == 4 || b == 2 || i3 == 8) && !this.W1 && !this.X1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                int x = (int) motionEvent.getX();
                int T1 = (int) T1(motionEvent);
                int action = motionEvent.getAction();
                Drawable[] drawableArr = this.M2;
                if (action == 0) {
                    vh7 vh7Var = this.W5;
                    if (vh7Var.D == 16) {
                        boolean V4 = vh7Var.V4();
                        int i4 = this.Y3;
                        if (x >= i4) {
                            if (qo6.a0) {
                                M = 0;
                            } else {
                                M = this.j7 - an.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!V4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= an.M(i + 30) + i5 && T1 >= this.Z3 - an.M(14.0f)) {
                                if (T1 <= an.M(50.0f) + this.Z3) {
                                    this.f4 = true;
                                    this.O2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.Y3;
                                        if (qo6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.j7 - an.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!V4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = an.M(i2) + i7;
                                        Drawable[] drawableArr2 = ord.A4;
                                        int w = xr1.w(2, M3, drawableArr2[V4 ? 1 : 0]);
                                        int j = xr1.j(2, this.Z3, drawableArr2[V4 ? 1 : 0]);
                                        drawableArr[0].setBounds(w - an.M(20.0f), j - an.M(20.0f), an.M(20.0f) + w, an.M(20.0f) + j);
                                        drawableArr[0].setHotspot(x, T1);
                                        drawableArr[0].setState(this.Q2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.Y3 - an.M(20.0f)) {
                        if (x <= an.M(20.0f) + this.Y3 && T1 >= this.Z3 - an.M(4.0f)) {
                            if (T1 <= an.M(30.0f) + this.Z3) {
                                this.f4 = true;
                                invalidate();
                                return true;
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (this.f4) {
                        if (this.W5.D == 16 && (drawable2 = drawableArr[0]) != null) {
                            drawable2.setState(StateSet.NOTHING);
                        }
                        this.f4 = false;
                        playSoundEffect(0);
                        this.rb.c2(this, this.Y3, this.Z3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.W5.D == 16 && this.f4 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, T1);
                }
            }
        }
        return false;
    }

    public final void T0(Canvas canvas) {
        vh7 vh7Var;
        float f;
        vh7 vh7Var2 = this.W5;
        if ((vh7Var2 == null || !vh7Var2.C4()) && (vh7Var = this.W5) != null && !vh7Var.z4()) {
            vh7 vh7Var3 = this.W5;
            if (vh7Var3.D != 27 && !vh7Var3.y4() && this.p1 != null) {
                if (this.q1 || this.r1) {
                    nh7 nh7Var = this.O;
                    if (nh7Var != null) {
                        int i = nh7Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    qh7 qh7Var = this.N;
                    if (qh7Var != null && qh7Var.d.size() > 1) {
                        f = (getTop() + this.N.m.f) - getTranslationY();
                    } else {
                        f = y + this.Hb.k0;
                    }
                    canvas.translate(this.i7 - getCompactSideMenuShift(), f + this.sd);
                    this.p1.a(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final float T1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.c0) - this.j0) - this.l0;
    }

    public final boolean T2(vh7 vh7Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = vh7Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            pf2 pf2Var = this.rb;
            if (pf2Var == null || pf2Var.L()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void T3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.f != z) {
            this.f = z;
            J();
            if (z) {
                invalidate();
            }
        }
        kf2 kf2Var = this.X0;
        float f4 = f - kf2Var.P0;
        float measuredHeight = f2 - (getMeasuredHeight() - kf2Var.w());
        float f5 = kf2Var.R0;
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
        kf2Var.D1 = z2;
    }

    public final boolean U(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.U(android.view.MotionEvent):boolean");
    }

    public final void U0(Canvas canvas, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, boolean z3) {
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
        dg2 dg2Var = this.Hb;
        km9 km9Var = this.R;
        if (z) {
            if (!this.W5.a4()) {
                zv7 zv7Var = ord.y3;
                if (Z3()) {
                    u0 = ord.u0(ord.ed, this.pc);
                } else {
                    if (z3) {
                        i = ord.zb;
                    } else {
                        i = ord.ed;
                    }
                    u0 = ord.u0(i, this.pc);
                }
                zv7Var.a(u0);
                if (Z3()) {
                    f7 = (getPhotoBottom() + this.z0) - an.M(9.0f);
                } else {
                    if (!this.I && !this.H) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - an.M(f6)) + f3;
                    if (this.Xb && !C2()) {
                        if (this.M) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (km9Var.i(dg2Var.N1) + an.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.W5.r1) {
                    i2 = an.M(11.0f);
                }
                ai0.p(zv7Var, f4 + i2, f7 - an.M(12.0f));
                zv7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, zv7Var.getBounds().centerX(), zv7Var.getBounds().centerY());
                }
                zv7Var.draw(canvas);
                zv7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.W5.a4()) {
            if (!this.W5.r1) {
                i2 = an.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (Z3()) {
                M = (getPhotoBottom() + this.z0) - an.M(21.5f);
            } else {
                if (!this.I && !this.H) {
                    f12 = 20.5f;
                }
                M = (f - an.M(f12)) + f3;
                if (this.Xb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * km9Var.i(dg2Var.N1);
                }
            }
            RectF rectF = this.i4;
            rectF.set(f11, M, an.M(14.0f) + f11, an.M(14.0f) + M);
            int alpha = ord.Z1.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            ord.Z1.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, an.M(1.0f), an.M(1.0f), ord.Z1);
            ord.Z1.setAlpha(alpha);
            Drawable g2 = g2("drawableMsgError");
            ai0.p(g2, f11 + an.M(6.0f), M + an.M(2.0f));
            g2.setAlpha(i3);
            g2.draw(canvas);
            g2.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final String U1(vh7 vh7Var) {
        if (this.H5) {
            return qo6.N0("PsaMessage_" + vh7Var.k.fwd_from.psa_type);
        }
        return qo6.M0(2131750483, null);
    }

    public final boolean U2(defpackage.vh7 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.U2(vh7):boolean");
    }

    public final void U3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        m2a m2aVar;
        dg2 dg2Var;
        sh7 sh7Var;
        vh7 vh7Var;
        this.ad = i;
        this.cd = i2;
        this.dd = i3;
        this.O0 = i4;
        this.P0 = i5;
        this.fd = f2;
        this.ed = f;
        this.Bb = i5;
        this.Cb = i6;
        this.Db = i7;
        this.bd = i8;
        if ((!this.O5.isEmpty() || (this.s != null && (vh7Var = this.W5) != null && vh7Var.D == 27)) && this.Ab != f2) {
            invalidate();
        }
        this.Ab = f2;
        if (i3 != this.P0 || f != this.Q0) {
            this.Q0 = f;
            this.P0 = i3;
        }
        if (this.W5 != null && q2() && this.W5.d6()) {
            invalidate();
        }
        vh7 vh7Var2 = this.W5;
        if (vh7Var2 != null && vh7Var2.C2 != null) {
            int i11 = i - this.x0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.W5.C2.size();
                dg2Var = this.Hb;
                if (i12 >= size || ((sh7) this.W5.C2.get(i12)).r(this.W5.C2, dg2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.W5.C2.size()) {
                float r = ((sh7) this.W5.C2.get(i13)).r(this.W5.C2, dg2Var);
                float l = sh7Var.f + r + sh7Var.l(dg2Var) + sh7Var.h;
                float f3 = i11;
                if (y2(r, l, f3, i11 + i2)) {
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
            if (this.H0 == i16 && this.I0 == i15 && this.J0 == i14) {
                if (this.Za != null) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= this.Za.a.size()) {
                            break;
                        }
                        vn vnVar = (vn) this.Za.a.get(i17);
                        if (vnVar != null && vnVar.n) {
                            float y = (0.0f - getY()) - vnVar.r;
                            float y2 = (this.h - getY()) - vnVar.r;
                            Rect rect = vnVar.e;
                            if (rect.bottom >= y && rect.top <= y2) {
                                invalidate();
                                break;
                            }
                        }
                        i17++;
                    }
                }
            } else {
                this.H0 = i16;
                this.I0 = i15;
                this.J0 = i14;
                invalidate();
            }
        }
        vh7 vh7Var3 = this.W5;
        if (vh7Var3 != null && (m2aVar = vh7Var3.z2) != null) {
            ArrayList arrayList = m2aVar.g;
            int i18 = i - this.x0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                i1a i1aVar = (i1a) arrayList.get(i21);
                if (i1aVar.W || i1aVar.X) {
                    float f4 = i1aVar.S;
                    float f5 = i18 + i2;
                    if (y2(f4, i1aVar.J() + f4, i18, f5)) {
                        if (i19 == -1) {
                            i19 = i21;
                        }
                        i20 = i21;
                    } else if (f4 > f5) {
                        break;
                    }
                }
            }
            if (this.K0 != i19 || this.L0 != i20) {
                this.K0 = i19;
                this.L0 = i20;
                invalidate();
            }
        }
        ArrayList arrayList2 = this.W4;
        if (!arrayList2.isEmpty()) {
            int i22 = -1;
            int i23 = -1;
            for (int i24 = 0; i24 < arrayList2.size(); i24++) {
                uf2 uf2Var = (uf2) arrayList2.get(i24);
                int i25 = uf2Var.b + this.tb;
                if (y2(i25, i25 + uf2Var.c, this.ad, i10 + this.cd)) {
                    if (i23 == -1) {
                        i23 = i24;
                    }
                    i22 = i24;
                }
            }
            if (this.Z4 != i22 || this.Y4 != i23) {
                this.Z4 = i22;
                this.Y4 = i23;
                invalidate();
            }
        }
        float voiceHeaderShift = getVoiceHeaderShift();
        if (Math.abs(voiceHeaderShift - this.ee) >= 0.5f) {
            this.ee = voiceHeaderShift;
            invalidate();
        }
        if (this.d9) {
            if (Math.abs(this.o9 - Math.max(Math.min(an.M(4.0f) + (-this.bd), this.m9 - an.M(42.0f)), an.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        km9 km9Var = this.R;
        int i26 = km9Var.c;
        boolean y22 = y2(i26, i26 + km9Var.m, this.ad, i9 + this.cd);
        if (this.b5 != y22) {
            this.b5 = y22;
            invalidate();
        }
    }

    public final boolean V(MotionEvent motionEvent) {
        yu8 K1;
        pf2 pf2Var = this.rb;
        if (pf2Var == null) {
            K1 = null;
        } else {
            K1 = pf2Var.K1();
        }
        yu8 yu8Var = K1;
        int i = 0;
        if (this.W5 != null) {
            kf2 kf2Var = this.X0;
            if (kf2Var.D() && yu8Var != null && !this.W5.E4() && !this.W5.Q2() && ((!vh7.X4(this.W5.k) || this.N5) && !this.Xb && !this.W5.T2() && ((!this.W5.g3() || vh7.F3(this.W5.k)) && !this.W5.A5()))) {
                vh7 vh7Var = this.W5;
                q8b q8bVar = this.pa;
                if (q8bVar != null) {
                    Integer num = (Integer) q8bVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return yu8Var.b(motionEvent, this, kf2Var, vh7Var, i);
            }
        }
        return false;
    }

    public final void V0(Canvas canvas, float f) {
        int i;
        int i2;
        if (this.Z8 == 3) {
            int M = an.M(32.0f);
            if (this.v7 != null) {
                this.m9 -= an.M(18.0f);
                M += an.M(18.0f);
            }
            float f2 = this.l9;
            float f3 = this.m9 + M;
            RectF rectF = this.i4;
            rectF.set(f2, this.m9, an.M(32.0f) + f2, f3);
            Q3();
            float M2 = an.M(16.0f);
            float M3 = an.M(16.0f);
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i3 == 0 && this.c9) {
                i = 2;
            } else {
                i = 1;
            }
            canvas.drawRoundRect(rectF, M2, M3, e2(f, i));
            Drawable R0 = ord.R0("drawableCommentSticker");
            if (C2()) {
                Drawable drawable = this.ud;
                if (drawable == null) {
                    drawable = R0.getConstantState().newDrawable().mutate();
                    this.ud = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.Na, this.pc), PorterDuff.Mode.SRC_IN));
                R0 = this.ud;
            }
            ai0.p(R0, this.l9 + an.M(4.0f), this.m9 + an.M(4.0f));
            if (i3 != 0) {
                R0.setAlpha((int) (f * 255.0f));
                R0.draw(canvas);
                R0.setAlpha(255);
            } else {
                R0.draw(canvas);
            }
            if (this.v7 != null) {
                TextPaint textPaint = ord.y2;
                if (C2()) {
                    i2 = ord.Na;
                } else {
                    i2 = ord.Id;
                }
                textPaint.setColor(ord.u0(i2, this.pc));
                ord.y2.setAlpha((int) (f * 255.0f));
                dg2 dg2Var = this.Hb;
                if (dg2Var.V) {
                    if (dg2Var.W != null) {
                        canvas.save();
                        ord.y2.setAlpha((int) ((1.0d - dg2Var.N1) * 255.0d * f));
                        canvas.translate(this.l9 + ((an.M(32.0f) - dg2Var.Y) / 2), this.m9 + an.M(30.0f));
                        dg2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    ord.y2.setAlpha((int) (dg2Var.N1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.l9 + ((an.M(32.0f) - this.D7) / 2), this.m9 + an.M(30.0f));
                this.v7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float V1(boolean z) {
        float f;
        bj9 bj9Var;
        float f2;
        if (!this.n1 && this.E6) {
            int i = this.F6;
            if (i >= 300) {
                f2 = 1.0f;
            } else {
                f2 = i / 300.0f;
            }
            f = f2 * 1.0f;
        } else {
            f = 1.0f;
        }
        if (!z && (bj9Var = this.u3) != null) {
            return (1.0f - bj9Var.k.f(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean V2() {
        if (this.X5 != null) {
            return this.a6;
        }
        return this.I;
    }

    public final void V3(int r22, defpackage.vh7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.V3(int, vh7):void");
    }

    public final void W() {
        iy8 iy8Var;
        iy8 iy8Var2;
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.e4()) {
            cg2 cg2Var = this.A2;
            if (cg2Var != null && (iy8Var2 = cg2Var.n) != null) {
                iy8Var2.c();
            }
            cg2 cg2Var2 = this.A2;
            if (cg2Var2 != null && (iy8Var = cg2Var2.m) != null) {
                iy8Var.c();
            }
        }
    }

    public final void W0(android.graphics.Canvas r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.W0(android.graphics.Canvas, float):void");
    }

    public final boolean W2() {
        if (this.X5 != null) {
            return this.Z5;
        }
        return this.H;
    }

    public final void W3() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (this.W5.a4()) {
            TextPaint textPaint = ord.i2;
            int i6 = ord.Qc;
            textPaint.setColor(ord.u0(i6, this.pc));
            ord.r2.setColor(ord.u0(i6, this.pc));
            ord.j2.setColor(ord.u0(i6, this.pc));
            ord.k2.setColor(ord.u0(i6, this.pc));
            ord.l2.setColor(ord.u0(i6, this.pc));
            TextPaint textPaint2 = ord.r2;
            TextPaint textPaint3 = ord.T2;
            TextPaint textPaint4 = ord.U2;
            TextPaint textPaint5 = ord.i2;
            TextPaint textPaint6 = ord.j2;
            TextPaint textPaint7 = ord.k2;
            TextPaint textPaint8 = ord.l2;
            int u0 = ord.u0(ord.Sc, this.pc);
            textPaint8.linkColor = u0;
            textPaint7.linkColor = u0;
            textPaint6.linkColor = u0;
            textPaint5.linkColor = u0;
            textPaint4.linkColor = u0;
            textPaint3.linkColor = u0;
            textPaint2.linkColor = u0;
        } else {
            TextPaint textPaint9 = ord.i2;
            int i7 = ord.Pc;
            textPaint9.setColor(ord.u0(i7, this.pc));
            ord.r2.setColor(ord.u0(i7, this.pc));
            ord.j2.setColor(ord.u0(i7, this.pc));
            ord.k2.setColor(ord.u0(i7, this.pc));
            ord.l2.setColor(ord.u0(i7, this.pc));
            TextPaint textPaint10 = ord.r2;
            TextPaint textPaint11 = ord.T2;
            TextPaint textPaint12 = ord.U2;
            TextPaint textPaint13 = ord.i2;
            TextPaint textPaint14 = ord.j2;
            TextPaint textPaint15 = ord.k2;
            TextPaint textPaint16 = ord.l2;
            int u02 = ord.u0(ord.Rc, this.pc);
            textPaint16.linkColor = u02;
            textPaint15.linkColor = u02;
            textPaint14.linkColor = u02;
            textPaint13.linkColor = u02;
            textPaint12.linkColor = u02;
            textPaint11.linkColor = u02;
            textPaint10.linkColor = u02;
        }
        if (this.Q1 != null) {
            byte b = this.P1;
            lf2 lf2Var = this.J4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.W5.a4()) {
                        int u03 = ord.u0(ord.hc, this.pc);
                        int u04 = ord.u0(ord.ic, this.pc);
                        int i8 = ord.kc;
                        lf2Var.f(u03, u04, ord.u0(i8, this.pc), ord.u0(i8, this.pc), ord.u0(ord.jc, this.pc));
                    } else if (this.U1 && this.w8 != null) {
                        int b2 = ord.b(ord.u0(ord.fe, this.pc), this.w8.h());
                        int b3 = ord.b(ord.u0(ord.ge, this.pc), this.w8.h());
                        int i9 = ord.ie;
                        lf2Var.f(b2, b3, ord.b(ord.u0(i9, this.pc), this.w8.h()), ord.b(ord.u0(i9, this.pc), this.w8.h()), ord.b(ord.u0(ord.he, this.pc), this.w8.h()));
                    } else {
                        int u05 = ord.u0(ord.fe, this.pc);
                        int u06 = ord.u0(ord.ge, this.pc);
                        int i10 = ord.ie;
                        lf2Var.f(u05, u06, ord.u0(i10, this.pc), ord.u0(i10, this.pc), ord.u0(ord.he, this.pc));
                    }
                }
            } else {
                boolean a4 = this.W5.a4();
                yga ygaVar = this.K4;
                if (a4) {
                    ygaVar.e(ord.u0(ord.lc, this.pc), ord.u0(ord.nc, this.pc), ord.u0(ord.mc, this.pc));
                    int u07 = ord.u0(ord.hc, this.pc);
                    int u08 = ord.u0(ord.ic, this.pc);
                    int i11 = ord.kc;
                    lf2Var.f(u07, u08, ord.u0(i11, this.pc), ord.u0(i11, this.pc), ord.u0(ord.jc, this.pc));
                } else if (this.U1 && this.w8 != null) {
                    ygaVar.e(ord.b(ord.u0(ord.je, this.pc), this.w8.h()), ord.b(ord.u0(ord.le, this.pc), this.w8.h()), ord.b(ord.u0(ord.ke, this.pc), this.w8.h()));
                    int b4 = ord.b(ord.u0(ord.fe, this.pc), this.w8.h());
                    int b5 = ord.b(ord.u0(ord.ge, this.pc), this.w8.h());
                    int i12 = ord.ie;
                    lf2Var.f(b4, b5, ord.b(ord.u0(i12, this.pc), this.w8.h()), ord.b(ord.u0(i12, this.pc), this.w8.h()), ord.b(ord.u0(ord.he, this.pc), this.w8.h()));
                } else if (C2()) {
                    int u09 = ord.u0(ord.je, this.pc);
                    ygaVar.e(u09, ord.u0(ord.le, this.pc), ord.q1(2.2f, u09));
                    int u010 = ord.u0(ord.fe, this.pc);
                    int u011 = ord.u0(ord.ge, this.pc);
                    int i13 = ord.ie;
                    lf2Var.f(u010, u011, ord.u0(i13, this.pc), ord.u0(i13, this.pc), ord.u0(ord.he, this.pc));
                } else {
                    ygaVar.e(ord.u0(ord.je, this.pc), ord.u0(ord.le, this.pc), ord.u0(ord.ke, this.pc));
                    int u012 = ord.u0(ord.fe, this.pc);
                    int u013 = ord.u0(ord.ge, this.pc);
                    int i14 = ord.ie;
                    lf2Var.f(u012, u013, ord.u0(i14, this.pc), ord.u0(i14, this.pc), ord.u0(ord.he, this.pc));
                }
            }
        }
        vh7 vh7Var = this.W5;
        if (vh7Var.D == 5) {
            TextPaint textPaint17 = ord.N2;
            if (C2()) {
                if (this.W5.a4()) {
                    i4 = ord.dc;
                } else {
                    i4 = ord.Yd;
                }
            } else {
                i4 = ord.Tc;
            }
            int u014 = ord.u0(i4, this.pc);
            boolean K2 = K2();
            vh7 vh7Var2 = this.W5;
            if (K2) {
                if (vh7Var2.a4()) {
                    i5 = ord.Yb;
                } else {
                    i5 = ord.Zd;
                }
            } else if (vh7Var2.a4()) {
                i5 = ord.dc;
            } else {
                i5 = ord.Yd;
            }
            textPaint17.setColor(gr2.f(getVideoTranscriptionProgress(), u014, ord.u0(i5, this.pc)));
        } else if (this.I6) {
            if (vh7Var.d6()) {
                TextPaint textPaint18 = ord.N2;
                if (D2()) {
                    i3 = ord.za;
                } else {
                    i3 = ord.Tc;
                }
                textPaint18.setColor(ord.u0(i3, this.pc));
                return;
            }
            ord.N2.setColor(ord.u0(ord.Vd, this.pc));
        } else if (vh7Var.a4()) {
            TextPaint textPaint19 = ord.N2;
            if (K2()) {
                i2 = ord.Yb;
            } else {
                i2 = ord.dc;
            }
            textPaint19.setColor(ord.u0(i2, this.pc));
        } else {
            TextPaint textPaint20 = ord.N2;
            if (K2()) {
                i = ord.Zd;
            } else {
                i = ord.Yd;
            }
            textPaint20.setColor(ord.u0(i, this.pc));
        }
    }

    public final void X(boolean z) {
        vh7 vh7Var;
        boolean z2;
        vh7 vh7Var2;
        byte[] bArr;
        cg2 cg2Var = this.A2;
        if (cg2Var != null && cg2Var.k != null && (vh7Var = this.W5) != null && vh7Var.e4()) {
            TLRPC.MessageMedia q1 = vh7.q1(this.W5);
            boolean z3 = false;
            if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) q1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            wy8 wy8Var = this.A2.k;
            if (z2) {
                wpa B = wpa.B(this.g6);
                if (this.W5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + vh7Var2.H1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            bp0 bp0Var = wy8Var.f;
            if (bp0Var.f != z3) {
                bp0Var.a(z3, z);
            }
        }
    }

    public final void X0(Canvas canvas, float f, float f2, float f3) {
        this.we = false;
        if (n2() && E2() && this.p9 != null && f3 > 0.0f) {
            float M = an.M(40.0f);
            float compactAvatarColumnWidth = f - getCompactAvatarColumnWidth();
            float height = ((this.p9.getHeight() / 2.0f) + f2) - an.M(11.0f);
            this.ve.set(compactAvatarColumnWidth, height, compactAvatarColumnWidth + M, height + M);
            kf2 kf2Var = this.I7;
            float f4 = kf2Var.O0;
            float f5 = kf2Var.P0;
            float f6 = kf2Var.Q0;
            float f7 = kf2Var.R0;
            float alpha = kf2Var.getAlpha();
            boolean z = kf2Var.U0;
            kf2Var.u0(true, false);
            kf2Var.h0(compactAvatarColumnWidth, height, M, M);
            kf2Var.setAlpha(f3);
            kf2Var.g(canvas);
            kf2Var.h0(f4, f5, f6, f7);
            kf2Var.setAlpha(alpha);
            kf2Var.u0(z, false);
            this.we = true;
            float f8 = (M / 2.0f) + compactAvatarColumnWidth;
            if (this.Lc) {
                this.Lc = false;
                float f9 = this.Nc;
                vf2 vf2Var = this.Q6;
                if (vf2Var != null) {
                    vf2Var.f.set(f8, f9, this.Mc, height - an.M(4.0f));
                    vf2 vf2Var2 = this.Q6;
                    RectF rectF = vf2Var2.f;
                    Matrix matrix = vf2Var2.j;
                    canvas.getMatrix(matrix);
                    matrix.mapRect(rectF);
                    this.Q6.g = this.Jc.getColor();
                    if (this.P6 != 511) {
                        return;
                    }
                }
                Path path = this.Kc;
                float f10 = this.Mc;
                float M2 = an.M(7.0f);
                path.rewind();
                path.moveTo(f8, height - an.M(4.0f));
                path.lineTo(f8, f9 + M2);
                path.quadTo(f8, f9, M2 + f8, f9);
                path.lineTo(f10, f9);
                canvas.drawPath(this.Kc, this.Jc);
            }
        }
    }

    public final String X1(long j) {
        TLRPC.Chat O0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g6;
        if (i > 0) {
            TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(j));
            if (b2 != null) {
                return zfe.r(b2);
            }
            return null;
        } else if (i < 0 && (O0 = kq7.w1(i2).O0(Long.valueOf(-j))) != null) {
            return O0.title;
        } else {
            return null;
        }
    }

    public final boolean X2() {
        if (this.Xb && this.Yb) {
            return true;
        }
        return false;
    }

    public final boolean X3() {
        qh7 qh7Var;
        vh7 vh7Var = this.W5;
        if (vh7Var != null && !vh7Var.t1 && !vh7Var.C4()) {
            nh7 nh7Var = this.O;
            if ((nh7Var == null || ((qh7Var = this.N) != null && qh7Var.i && (nh7Var.l & 8) == 0)) && !this.Hb.x0) {
                if (!this.x || !vh7.d5(this.W5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void Y(float f) {
        vh7 vh7Var = this.W5;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
        MediaController.x().f0(this.W5, f);
        o4();
    }

    public final void Y0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.Y0(android.graphics.Canvas):void");
    }

    public final float Y1(boolean z) {
        int compactAvatarColumnDp;
        d93 d93Var;
        float f = this.ke;
        vh7 vh7Var = this.W5;
        if (vh7Var != null && !vh7Var.a4()) {
            if (z) {
                if (!this.q1) {
                    if (this.r1) {
                        d93Var = d93.i;
                    }
                } else {
                    d93Var = d93.g;
                }
                this.u1 = (int) Math.ceil(d93Var.getInterpolation(this.s1) * an.M(35.0f));
                if (this.W5.D == 36) {
                    if (an.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.u1 = 0;
                    }
                }
            }
            f += this.u1;
            if (C2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.f7 && this.O != null) {
                if (o3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                return (an.M(71 - compactAvatarColumnDp) * this.h7) + f;
            }
        }
        return f;
    }

    public final boolean Y2() {
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.e5()) {
            return false;
        }
        return true;
    }

    public final boolean Y3() {
        if (!D2()) {
            if ((this.N == null || (this.O.l & 4) != 0) && !this.U1) {
                vh7 vh7Var = this.W5;
                if (vh7Var != null) {
                    if (!vh7Var.k2 && !vh7Var.C4()) {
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

    public final boolean Z(MotionEvent motionEvent) {
        pf2 pf2Var;
        if (!this.g9) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 1 && action != 3) {
            if (action == 2 && (pf2Var = this.rb) != null) {
                pf2Var.f1(this, motionEvent.getX(), T1(motionEvent));
                return true;
            }
        } else {
            this.g9 = false;
            pf2 pf2Var2 = this.rb;
            if (pf2Var2 != null) {
                motionEvent.getX();
                T1(motionEvent);
                pf2Var2.W0(this);
            }
        }
        return true;
    }

    public final void Z0(Canvas canvas) {
        float f;
        float f2;
        wf2 wf2Var;
        Canvas canvas2;
        int i = 0;
        this.Lc = false;
        if (this.Rc || this.Sc) {
            nh7 nh7Var = this.O;
            if (nh7Var == null || (nh7Var.c == 0 && nh7Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                Fe.setColor(compactHeaderColor);
                Ge.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                float f3 = 10.0f;
                if (this.L) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float compactHeaderTextShrink = (getCompactHeaderTextShrink() * 0.6f) + an.M(f);
                if (n2() && this.H && !E2()) {
                    f2 = an.M(2.0f);
                } else {
                    float O = an.O(-0.5f);
                    if (n2()) {
                        i = an.M(1.0f);
                    }
                    f2 = i + O;
                }
                float M = (compactHeaderTextShrink - f2) - an.M(2.33f);
                if (this.Uc) {
                    if (this.L) {
                        f3 = 9.0f;
                    }
                    M = an.M(f3) + this.Vc;
                }
                float f4 = M;
                if (this.Rc) {
                    wf2Var = this;
                    canvas2 = canvas;
                    wf2Var.b1(canvas2, this.Oc, compactLeft, f4, compactHeaderColor);
                    f4 += an.M(24.0f);
                } else {
                    wf2Var = this;
                    canvas2 = canvas;
                }
                if (wf2Var.Sc) {
                    wf2Var.b1(canvas2, wf2Var.Pc, compactLeft, f4, compactHeaderColor);
                }
            }
        }
    }

    public final ImageReceiver Z1(int i) {
        TLRPC.PollAnswer pollAnswer;
        iy8 iy8Var;
        iy8 iy8Var2;
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.D == 17) {
            if (i == -2) {
                cg2 cg2Var = this.A2;
                if (cg2Var != null && (iy8Var2 = cg2Var.m) != null) {
                    return iy8Var2.b;
                }
                return null;
            } else if (i == -3) {
                cg2 cg2Var2 = this.A2;
                if (cg2Var2 != null && (iy8Var = cg2Var2.n) != null) {
                    return iy8Var.b;
                }
                return null;
            } else {
                ArrayList arrayList = this.W4;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        uf2 uf2Var = (uf2) obj;
                        gy8 gy8Var = uf2Var.x;
                        if (gy8Var != null && (pollAnswer = uf2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return gy8Var.c;
                        }
                    }
                }
            }
        }
        jp5 jp5Var = this.d6;
        if (jp5Var != null) {
            ArrayList arrayList2 = jp5Var.c;
            hp5 hp5Var = jp5Var.b;
            if (hp5Var != null && i >= 0 && i < hp5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) jp5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((ip5) arrayList2.get(i3)).J == messageExtendedMedia) {
                        return ((ip5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.X0;
    }

    public final boolean Z2() {
        vh7 vh7Var;
        if (this.g7 && (vh7Var = this.W5) != null && !vh7Var.a4() && this.O == null && !C2()) {
            return true;
        }
        return false;
    }

    public final boolean Z3() {
        vh7 vh7Var;
        vh7 vh7Var2;
        byte b = this.Ub;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!C2()) {
            if (!z4() && ((!this.I6 || ((this.s3 != null && !this.z1) || (!this.R.p && ((vh7Var2 = this.W5) == null || (!vh7Var2.W2() && !this.W5.s4()))))) && ((vh7Var = this.W5) == null || vh7Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    @Override
    public final boolean a() {
        qh7 qh7Var = this.N;
        if ((qh7Var == null || !qh7Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean a0(MotionEvent motionEvent) {
        qf2 qf2Var;
        qf2 qf2Var2;
        qf2 qf2Var3;
        qf2 qf2Var4;
        pf2 pf2Var;
        int i;
        wf2 wf2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.Rc && !this.Sc) {
            if (this.Y7 != null && (pf2Var = this.rb) != null && pf2Var.d0()) {
                float x = motionEvent.getX();
                float T1 = T1(motionEvent);
                boolean d6 = this.W5.d6();
                int i2 = this.c8;
                if (d6) {
                    i = Math.max(this.f8, this.h8) + i2;
                } else {
                    i = this.W6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.c8 && x <= i) {
                        float f = this.d8;
                        if (T1 >= f && T1 <= f + this.e8) {
                            this.m8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.q8 = x;
                            this.r8 = getY() + T1;
                            e4a e4aVar = this.jb;
                            if (e4aVar != null) {
                                e4aVar.setHotspot(x, T1);
                                this.n8 = false;
                                this.o8 = true;
                                postDelayed(new ef2(this, (byte) 4), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            p71 p71Var = this.eb;
                            if (p71Var != null) {
                                p71Var.c(true);
                                this.hb = x;
                                this.ib = T1;
                            }
                            q();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.m8) {
                            k();
                            this.m8 = false;
                            e4a e4aVar2 = this.jb;
                            if (e4aVar2 != null) {
                                if (!this.n8) {
                                    e4aVar2.setState(new int[]{16842919, 16842910});
                                    post(new ef2(this, (byte) 5));
                                } else {
                                    e4aVar2.setState(new int[0]);
                                }
                                this.n8 = false;
                                this.o8 = false;
                                invalidate();
                            }
                            p71 p71Var2 = this.eb;
                            if (p71Var2 != null) {
                                p71Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Wa;
                            pf2 pf2Var2 = this.rb;
                            if (z) {
                                if (pf2Var2 != null) {
                                    TLRPC.Chat chat = this.Ta;
                                    if (chat != null) {
                                        pf2Var2.U1(this, chat, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                                        wf2Var = this;
                                    } else {
                                        wf2Var = this;
                                        TLRPC.User user = wf2Var.Ra;
                                        if (user != null) {
                                            pf2Var2.X(wf2Var, user, wf2Var.k1, wf2Var.l1);
                                        } else if (wf2Var.Ua != null) {
                                            pf2Var2.Q0(wf2Var);
                                        }
                                    }
                                }
                            } else {
                                wf2Var = this;
                                if (pf2Var2 != null && (wf2Var.W5.L2() || wf2Var.W5.q4() || wf2Var.U7 || ((message = wf2Var.W5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    wf2Var.rb.H(wf2Var, wf2Var.W5.R1(), x, T1, false);
                                }
                            }
                        }
                    } else {
                        wf2Var = this;
                        if (motionEvent.getAction() == 3) {
                            wf2Var.m8 = false;
                            wf2Var.n8 = false;
                            e4a e4aVar3 = wf2Var.jb;
                            if (e4aVar3 != null) {
                                e4aVar3.setState(new int[0]);
                            }
                            wf2Var.invalidate();
                            p71 p71Var3 = wf2Var.eb;
                            if (p71Var3 != null) {
                                p71Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= wf2Var.c8 && x <= i) {
                                float f2 = wf2Var.d8;
                                if (T1 >= f2 && T1 <= f2 + wf2Var.e8) {
                                    if (wf2Var.jb != null && wf2Var.o8) {
                                        if (Math.sqrt(Math.pow((wf2Var.getY() + T1) - wf2Var.r8, 2.0d) + Math.pow(x - wf2Var.q8, 2.0d)) > 0.75d) {
                                            wf2Var.o8 = false;
                                        }
                                    }
                                }
                            }
                            wf2Var.m8 = false;
                            wf2Var.n8 = false;
                            wf2Var.o8 = false;
                            e4a e4aVar4 = wf2Var.jb;
                            if (e4aVar4 != null) {
                                e4aVar4.setState(new int[0]);
                            }
                            wf2Var.invalidate();
                            p71 p71Var4 = wf2Var.eb;
                            if (p71Var4 != null) {
                                p71Var4.c(false);
                            }
                        }
                    }
                    return wf2Var.m8;
                }
                wf2Var = this;
                return wf2Var.m8;
            }
        } else {
            float x2 = motionEvent.getX();
            float T12 = T1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.rb != null) {
                    if (this.Rc && (qf2Var4 = this.Oc) != null && P2(qf2Var4, x2, T12)) {
                        qf2Var2 = this.Oc;
                    } else if (this.Sc && (qf2Var3 = this.Pc) != null && P2(qf2Var3, x2, T12)) {
                        qf2Var2 = this.Pc;
                    } else {
                        qf2Var2 = null;
                    }
                    if (qf2Var2 != null && (qf2Var2.a || this.rb.d0())) {
                        this.Wc = qf2Var2;
                        qf2Var2.e.c(true);
                        e4a e4aVar5 = qf2Var2.s;
                        if (e4aVar5 != null) {
                            e4aVar5.setHotspot(x2, T12);
                            qf2Var2.s.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        q();
                        return true;
                    }
                }
            } else if (action == 1) {
                qf2 qf2Var5 = this.Wc;
                if (qf2Var5 != null) {
                    k();
                    t3();
                    playSoundEffect(0);
                    if (qf2Var5.a) {
                        TLRPC.Chat chat2 = this.Ta;
                        if (chat2 != null) {
                            this.rb.U1(this, chat2, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Ra;
                        pf2 pf2Var3 = this.rb;
                        if (user2 != null) {
                            pf2Var3.X(this, user2, this.k1, this.l1);
                            return true;
                        }
                        pf2Var3.Q0(this);
                        return true;
                    }
                    this.rb.H(this, this.W5.R1(), x2, T12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    t3();
                } else if (action == 2 && (qf2Var = this.Wc) != null && !P2(qf2Var, x2, T12)) {
                    k();
                    t3();
                }
                if (this.Wc != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final float a2(int i) {
        uf2 uf2Var;
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((uf2) arrayList.get(i)).b;
                int i3 = this.tb;
                float f = i2 + i3;
                dg2 dg2Var = this.Hb;
                if (dg2Var.w2) {
                    float f2 = dg2Var.N1;
                    f += ((1.0f - f2) * dg2Var.x2) + (i3 * f2);
                    if (this.W5.B5()) {
                        f -= this.tb;
                    }
                }
                if (dg2Var.x0) {
                    f += dg2Var.k0;
                }
                return f + uf2Var.c + an.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void a4(int i, boolean z, boolean z2) {
        float f;
        float f2 = 0.0f;
        if (i == -1 || i == 0) {
            if (this.x5 != z) {
                this.x5 = z;
                if (!z2) {
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    this.y5 = f;
                } else {
                    invalidate();
                }
            } else {
                return;
            }
        }
        if ((i != -1 && i != 1) || this.L5 == z) {
            return;
        }
        this.L5 = z;
        if (!z2) {
            if (z) {
                f2 = 1.0f;
            }
            this.M5 = f2;
            return;
        }
        setInvalidatesParent(true);
        invalidate();
    }

    @Override
    public final void b(boolean z, boolean z2) {
        this.Xa = z;
        if (z) {
            this.Ya = z2;
        } else {
            this.Ya = false;
        }
    }

    public final boolean b0(MotionEvent motionEvent) {
        vh7 vh7Var = this.W5;
        if (vh7Var == null || vh7Var.z2 == null || vh7Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.l0 + this.x0;
        motionEvent.offsetLocation(-this.r0, -topicSeparatorTopPadding);
        m2a m2aVar = this.W5.z2;
        pf2 pf2Var = this.rb;
        m2aVar.E = this;
        m2aVar.F = pf2Var;
        boolean L = m2aVar.L(motionEvent);
        motionEvent.offsetLocation(this.r0, topicSeparatorTopPadding);
        return L;
    }

    public final void b1(Canvas canvas, qf2 qf2Var, float f, float f2, int i) {
        boolean z;
        float f3;
        float f4;
        int i2;
        int q1;
        float f5;
        int intrinsicHeight;
        RectF rectF;
        float M;
        StaticLayout staticLayout;
        float centerX;
        StaticLayout staticLayout2;
        float lineLeft;
        StaticLayout staticLayout3;
        Paint.FontMetricsInt fontMetricsInt;
        int i3;
        Layout layout;
        float f6;
        vf2 vf2Var;
        boolean z2;
        StaticLayout staticLayout4;
        float f7 = f2;
        int M2 = an.M(16.0f);
        boolean z3 = qf2Var.a;
        ImageReceiver imageReceiver = qf2Var.b;
        RectF rectF2 = qf2Var.d;
        if (!z3 && !this.Uc && n2() && E2() && this.p9 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f7 -= an.M(1.0f);
            f4 = 4.0f;
            f3 = 1.0f;
            float f8 = M2;
            rectF2.set(f - an.M(4.0f), f7, (((f - an.M(4.0f)) + qf2Var.q) - f8) - an.M(6.0f), f8 + f7);
        } else {
            f3 = 1.0f;
            f4 = 4.0f;
            rectF2.set(f, f7, qf2Var.q + f, M2 + f7);
        }
        if (qf2Var.i != null && (staticLayout4 = qf2Var.h) != null) {
            rectF2.bottom += staticLayout4.getLineBaseline(1) - staticLayout4.getLineBaseline(0);
        }
        canvas.save();
        float a = qf2Var.e.a(0.02f);
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        if (!z3) {
            i2 = i;
        } else {
            i2 = qf2Var.p;
            if (i2 == 0) {
                i2 = ord.u0(ord.h8, this.pc);
            }
        }
        if (this.Q6 != null) {
            q1 = ord.q1(0.15f, i);
        } else if (z3) {
            if (J2()) {
                f5 = 0.16f;
            } else {
                f5 = 0.11f;
            }
            q1 = ord.q1(f5, i2);
        } else {
            q1 = ord.q1(0.83f, ord.u0(ord.sd, this.pc));
        }
        e4a e4aVar = qf2Var.s;
        if (e4aVar == null) {
            qf2Var.t = q1;
            e4a W = ord.W(q1, 12, 12);
            qf2Var.s = W;
            W.setCallback(this);
        } else if (qf2Var.t != q1) {
            qf2Var.t = q1;
            ord.G1(e4aVar, q1, true);
        }
        qf2Var.s.setBounds((int) (rectF2.left - an.M(8.0f)), (int) (rectF2.top - an.M(f4)), (int) (rectF2.right + an.M(8.0f)), (int) (rectF2.bottom + an.M(f4)));
        if (z3 || n3(2)) {
            qf2Var.s.draw(canvas);
        }
        if (!z3 && n3(2)) {
            pf2 pf2Var = this.rb;
            if (pf2Var != null && pf2Var.k1(this, 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1(canvas, qf2Var, i, z2);
        }
        Drawable drawable = this.Xc;
        if (drawable == null) {
            drawable = getContext().getResources().getDrawable(2131232347).mutate();
            this.Xc = drawable;
        }
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(i2, mode));
        int intrinsicWidth = this.Xc.getIntrinsicWidth();
        float f9 = M2;
        float f10 = f9 / 2.0f;
        float f11 = f + f10;
        int i4 = (int) (f11 - (intrinsicWidth / 2.0f));
        int i5 = (int) (((M2 - intrinsicHeight) / 2.0f) + f7);
        int i6 = i4 + intrinsicWidth;
        boolean z4 = z;
        int intrinsicHeight2 = i5 + this.Xc.getIntrinsicHeight();
        this.Xc.setBounds(i4, i5, i6, intrinsicHeight2);
        if (!z3 && (vf2Var = this.Q6) != null) {
            vf2Var.a.set(rectF2);
            vf2 vf2Var2 = this.Q6;
            rectF = rectF2;
            RectF rectF3 = vf2Var2.a;
            Matrix matrix = vf2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF3);
            if (!z4) {
                this.Q6.d.set(i4, i5, i6, intrinsicHeight2);
                vf2 vf2Var3 = this.Q6;
                RectF rectF4 = vf2Var3.d;
                Matrix matrix2 = vf2Var3.j;
                canvas.getMatrix(matrix2);
                matrix2.mapRect(rectF4);
            }
        } else {
            rectF = rectF2;
        }
        canvas.save();
        if (!z3) {
            float f12 = f3 / a;
            canvas.scale(f12, f12, rectF.centerX(), rectF.centerY());
            canvas.scale(-1.0f, f3, f11, f7 + f10);
            if (n3(16) && !z4) {
                this.Xc.draw(canvas);
            }
        } else {
            Drawable drawable2 = this.Ic;
            if (drawable2 == null) {
                drawable2 = getContext().getResources().getDrawable(2131231118).mutate();
                this.Ic = drawable2;
            }
            drawable2.setColorFilter(new PorterDuffColorFilter(i2, mode));
            int M3 = an.M(15.0f);
            int i7 = (int) (f11 - (M3 / 2.0f));
            int i8 = (int) (((M2 - M3) / 2.0f) + f7);
            this.Ic.setBounds(i7, i8, i7 + M3, M3 + i8);
            this.Ic.draw(canvas);
        }
        canvas.restore();
        if (z4) {
            float f13 = f7 + f10;
            if (this.Jc == null) {
                Paint paint = new Paint(1);
                this.Jc = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.Jc.setStrokeCap(Paint.Cap.ROUND);
                this.Jc.setStrokeJoin(Paint.Join.ROUND);
            }
            this.Jc.setStrokeWidth(an.M(2.0f));
            boolean J2 = J2();
            Paint paint2 = this.Jc;
            int u0 = ord.u0(ord.z6, this.pc);
            if (J2) {
                f6 = 0.45f;
            } else {
                f6 = 0.35f;
            }
            paint2.setColor(ord.q1(f6, u0));
            this.Lc = true;
            this.Mc = f - an.M(f4);
            this.Nc = f13;
        }
        if (z4) {
            M = f;
        } else {
            M = f + f9 + an.M(1.0f);
        }
        StaticLayout staticLayout5 = qf2Var.f;
        if (staticLayout5 != null) {
            staticLayout5.getPaint().setColor(i2);
            a1(canvas, qf2Var.f, M, f7);
            M += an.M(f4) + R1(qf2Var.f);
        }
        if (qf2Var.o) {
            imageReceiver.h0(M, f7, f9, f9);
            imageReceiver.setAlpha(1.0f);
            if (z3 || n3(4)) {
                imageReceiver.g(canvas);
            }
            M += an.M(f4) + M2;
        }
        if (qf2Var.g != null) {
            centerX = (R1(staticLayout) / 2.0f) + M;
        } else {
            centerX = rectF.centerX();
        }
        qf2Var.r = centerX;
        StaticLayout staticLayout6 = qf2Var.g;
        if (staticLayout6 != null) {
            if (z3) {
                staticLayout6.getPaint().setColor(i2);
            } else if (qf2Var.p != 0) {
                staticLayout6.getPaint().setColor(qf2Var.p);
            }
            if (!z3 && this.Q6 != null) {
                float height = ((M2 - qf2Var.g.getHeight()) / 2.0f) + f7;
                this.Q6.b.set(M, height, qf2Var.g.getLineWidth(0) + M, qf2Var.g.getHeight() + height);
                vf2 vf2Var4 = this.Q6;
                RectF rectF5 = vf2Var4.b;
                Matrix matrix3 = vf2Var4.j;
                canvas.getMatrix(matrix3);
                matrix3.mapRect(rectF5);
                this.Q6.h = qf2Var.g;
            }
            if (z3 || n3(4)) {
                a1(canvas, qf2Var.g, M, f7);
            }
            if (z3 || qf2Var.p != 0) {
                qf2Var.g.getPaint().setColor(i);
            }
            M += an.M(f4) + R1(qf2Var.g);
        }
        if (qf2Var.h != null) {
            if (!z3 && this.Q6 != null) {
                float height2 = ((M2 - staticLayout2.getHeight()) / 2.0f) + f7;
                this.Q6.c.set(M, height2, qf2Var.h.getLineWidth(0) + M, qf2Var.h.getHeight() + height2);
                vf2 vf2Var5 = this.Q6;
                RectF rectF6 = vf2Var5.c;
                Matrix matrix4 = vf2Var5.j;
                canvas.getMatrix(matrix4);
                matrix4.mapRect(rectF6);
            }
            canvas.save();
            if (qf2Var.j) {
                lineLeft = qf2Var.l;
            } else {
                lineLeft = qf2Var.h.getLineLeft(0);
            }
            canvas.translate(M - lineLeft, (((((M2 - fontMetricsInt.descent) + i3) / 2.0f) - qf2Var.h.getPaint().getFontMetricsInt().ascent) - staticLayout3.getLineBaseline(0)) + f7);
            if (z3) {
                int color = qf2Var.h.getPaint().getColor();
                qf2Var.h.getPaint().setColor(i2);
                qf2Var.h.draw(canvas);
                qf2Var.h.getPaint().setColor(color);
            } else if (n3(8)) {
                qf2Var.h.getPaint().setColor(i);
                boolean z5 = qf2Var.j;
                AtomicReference atomicReference = this.Yc;
                ArrayList arrayList = this.sc;
                if (z5 && qf2Var.h != null && qf2Var.m != null && !arrayList.isEmpty() && ((layout = (Layout) atomicReference.get()) == null || !layout.getText().toString().equals(qf2Var.h.getText().toString()) || layout.getWidth() != qf2Var.h.getWidth() || layout.getHeight() != qf2Var.h.getHeight())) {
                    CharSequence text = qf2Var.h.getText();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        int i9 = 0;
                        hqd[] hqdVarArr = (hqd[]) spanned.getSpans(0, spanned.length(), hqd.class);
                        int length = hqdVarArr.length;
                        int i10 = 0;
                        while (i10 < length) {
                            hqd hqdVar = hqdVarArr[i10];
                            if (hqdVar.b()) {
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i9), spanned.getSpanStart(hqdVar), spanned.getSpanEnd(hqdVar), spanned.getSpanFlags(hqdVar));
                                spannableStringBuilder.removeSpan(hqdVar);
                            }
                            i10++;
                            i9 = 0;
                        }
                    }
                    atomicReference.set(t(spannableStringBuilder, qf2Var.h.getPaint(), qf2Var.h.getWidth(), qf2Var.m, qf2Var.n));
                }
                r8b.g(this, this.q0, i, -an.M(2.0f), atomicReference, 0, qf2Var.h, arrayList, canvas, false);
                ao.drawAnimatedEmojis(canvas, qf2Var.h, this.ab, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, P1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final float b2(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((uf2) arrayList.get(i)).b;
                int i3 = this.tb;
                float f = i2 + i3;
                dg2 dg2Var = this.Hb;
                if (dg2Var.w2) {
                    float f2 = dg2Var.N1;
                    f += ((1.0f - f2) * dg2Var.x2) + (i3 * f2);
                    if (this.W5.B5()) {
                        f -= this.tb;
                    }
                }
                if (dg2Var.x0) {
                    f += dg2Var.k0;
                }
                return f - an.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final boolean b3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.b3():boolean");
    }

    public final void b4() {
        kf2 kf2Var = this.X0;
        c4((kf2Var.Q0 / 2.0f) + kf2Var.O0, (kf2Var.R0 / 2.0f) + kf2Var.P0);
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        pf2 pf2Var = this.rb;
        if (pf2Var != null) {
            pf2Var.U0(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(int i, MotionEvent motionEvent) {
        int i2;
        r8b r8bVar;
        int i3;
        int i4;
        th7 th7Var;
        th7 th7Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        qh7 qh7Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.W5.J2() && (qh7Var = this.N) != null && !qh7Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof wf2) {
                        wf2 wf2Var = (wf2) childAt;
                        qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
                        nh7 currentPosition = wf2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && wf2Var != this) {
                                motionEvent.offsetLocation(getLeft() - wf2Var.getLeft(), getTop() - wf2Var.getTop());
                                boolean c0 = wf2Var.c0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - wf2Var.getLeft()), -(getTop() - wf2Var.getTop()));
                                return c0;
                            }
                        }
                    }
                }
            }
            if (!this.V5) {
                int x = (int) motionEvent.getX();
                int T1 = (int) T1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                dg2 dg2Var = this.Hb;
                if (actionMasked == 0) {
                    int i11 = this.r0;
                    if (x >= i11 && T1 >= (i7 = this.x0)) {
                        vh7 vh7Var = this.W5;
                        if (x <= i11 + vh7Var.w2 && T1 <= vh7Var.k6(dg2Var) + i7) {
                            ArrayList arrayList = this.W5.C2;
                            for (int i12 = 0; i12 < arrayList.size() && ((sh7) arrayList.get(i12)).r(this.W5.C2, dg2Var) <= T1; i12++) {
                                sh7 sh7Var = (sh7) arrayList.get(i12);
                                if (sh7Var.n()) {
                                    i8 = (int) this.W5.y2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = sh7Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    r8b r8bVar2 = (r8b) obj;
                                    boolean z2 = z;
                                    if (r8bVar2.getBounds().contains((x - this.r0) + i8, (int) ((T1 - this.x0) - sh7Var.r(this.W5.C2, dg2Var)))) {
                                        this.U5 = r8bVar2;
                                        return z2;
                                    }
                                    z = z2;
                                }
                            }
                        }
                    }
                    boolean z3 = z;
                    if (this.s3 != null) {
                        float f = x;
                        float f2 = this.y3;
                        if (f >= f2) {
                            float f3 = T1;
                            float f4 = this.z3;
                            if (f3 >= f4 && f <= f2 + th7Var.c && f3 <= f4 + th7Var.c(dg2Var)) {
                                ArrayList arrayList3 = this.s3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((sh7) arrayList3.get(i14)).r(this.s3.f, dg2Var) <= f3; i14++) {
                                    sh7 sh7Var2 = (sh7) arrayList3.get(i14);
                                    if (sh7Var2.n()) {
                                        i6 = (int) this.s3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = sh7Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        r8b r8bVar3 = (r8b) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (r8bVar3.getBounds().contains((int) ((f - this.y3) + i6), (int) ((f3 - this.z3) - sh7Var2.r(this.s3.f, dg2Var)))) {
                                            this.U5 = r8bVar3;
                                            return z3;
                                        }
                                        arrayList3 = arrayList5;
                                        f = f5;
                                    }
                                }
                            }
                        }
                    }
                    if (this.w3 != null) {
                        float f6 = x;
                        float f7 = this.A5;
                        if (f6 >= f7) {
                            float f8 = T1;
                            float f9 = this.B5;
                            if (f8 > f9 && f6 <= f7 + th7Var2.c && f8 <= f9 + th7Var2.c(dg2Var)) {
                                ArrayList arrayList6 = this.w3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((sh7) arrayList6.get(i16)).r(this.w3.f, dg2Var) <= f8; i16++) {
                                    sh7 sh7Var3 = (sh7) arrayList6.get(i16);
                                    if (sh7Var3.n()) {
                                        i5 = (int) this.w3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = sh7Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        r8b r8bVar4 = (r8b) obj3;
                                        if (r8bVar4.getBounds().contains((int) ((f6 - this.A5) + i5), (int) ((f8 - this.B5) - sh7Var3.r(this.w3.f, dg2Var)))) {
                                            this.U5 = r8bVar4;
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
                } else if (actionMasked == 1 && this.U5 != null) {
                    playSoundEffect(0);
                    this.uc.rewind();
                    th7 th7Var3 = this.w3;
                    if (th7Var3 != null) {
                        ArrayList arrayList8 = th7Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            sh7 sh7Var4 = (sh7) obj4;
                            ArrayList arrayList9 = sh7Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((r8b) obj5).getBounds();
                                this.uc.addRect(bounds.left, sh7Var4.r(this.w3.f, dg2Var) + bounds.top, bounds.right, sh7Var4.r(this.w3.f, dg2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    th7 th7Var4 = this.s3;
                    if (th7Var4 != null) {
                        ArrayList arrayList10 = th7Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            sh7 sh7Var5 = (sh7) obj6;
                            ArrayList arrayList11 = sh7Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((r8b) obj7).getBounds();
                                this.uc.addRect(bounds2.left, sh7Var5.r(this.s3.f, dg2Var) + bounds2.top, bounds2.right, sh7Var5.r(this.s3.f, dg2Var) + bounds2.bottom, Path.Direction.CW);
                            }
                        }
                    } else {
                        ArrayList arrayList12 = this.W5.C2;
                        if (arrayList12 != null) {
                            int size8 = arrayList12.size();
                            int i22 = 0;
                            while (i22 < size8) {
                                Object obj8 = arrayList12.get(i22);
                                i22++;
                                sh7 sh7Var6 = (sh7) obj8;
                                ArrayList arrayList13 = sh7Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((r8b) obj9).getBounds();
                                    this.uc.addRect(bounds3.left, sh7Var6.r(this.W5.C2, dg2Var) + bounds3.top, bounds3.right, sh7Var6.r(this.W5.C2, dg2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.uc;
                    RectF rectF = this.i4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.V5 = true;
                    this.U5.q = new ef2(this, (byte) 11);
                    th7 th7Var5 = this.w3;
                    if (th7Var5 != null) {
                        ArrayList arrayList14 = th7Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            sh7 sh7Var7 = (sh7) obj10;
                            if (sh7Var7.n()) {
                                i4 = (int) this.w3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = sh7Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((r8b) obj11).j((x - this.A5) + i4, (T1 - sh7Var7.r(this.w3.f, dg2Var)) - this.B5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    th7 th7Var6 = this.s3;
                    if (th7Var6 != null) {
                        ArrayList arrayList16 = th7Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            sh7 sh7Var8 = (sh7) obj12;
                            if (sh7Var8.n()) {
                                i3 = (int) this.s3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = sh7Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((r8b) obj13).j((x - this.y3) + i3, (T1 - sh7Var8.r(this.s3.f, dg2Var)) - this.z3, sqrt, false);
                                x = x;
                            }
                        }
                    } else {
                        ArrayList arrayList18 = this.W5.C2;
                        if (arrayList18 != null) {
                            int size14 = arrayList18.size();
                            int i28 = 0;
                            while (i28 < size14) {
                                Object obj14 = arrayList18.get(i28);
                                i28++;
                                sh7 sh7Var9 = (sh7) obj14;
                                if (sh7Var9.n()) {
                                    i2 = (int) this.W5.y2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = sh7Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((r8b) obj15).j((x - this.r0) + i2, (T1 - sh7Var9.r(this.W5.C2, dg2Var)) - this.x0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof oo9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof wf2) {
                                wf2 wf2Var2 = (wf2) childAt2;
                                ArrayList arrayList20 = wf2Var2.sc;
                                if (wf2Var2.getMessageObject() != null && wf2Var2.getMessageObject().R1() == getMessageObject().i1() && !arrayList20.isEmpty()) {
                                    ((r8b) arrayList20.get(0)).q = new ce2(this, wf2Var2, (byte) 7);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((r8b) obj16).j(r8bVar.getBounds().centerX(), r8bVar.getBounds().centerY(), sqrt, false);
                                    }
                                }
                            }
                        }
                    }
                    this.U5 = null;
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final void c1(Canvas canvas, qf2 qf2Var, int i, boolean z) {
        wn6 wn6Var;
        wn6 wn6Var2;
        wn6 wn6Var3;
        if (!z) {
            if (qf2Var.v && (wn6Var3 = qf2Var.u) != null) {
                wn6Var3.a();
            }
        } else if (!qf2Var.v && (wn6Var = qf2Var.u) != null) {
            wn6Var.c = -1L;
            wn6Var.b = -1L;
        }
        qf2Var.v = z;
        float[] fArr = qf2Var.w;
        RectF rectF = qf2Var.d;
        if (!z && ((wn6Var2 = qf2Var.u) == null || !wn6Var2.d())) {
            wn6 wn6Var4 = qf2Var.u;
            if (wn6Var4 != null) {
                wn6Var4.b = -1L;
                return;
            }
            return;
        }
        wn6 wn6Var5 = qf2Var.u;
        if (wn6Var5 == null) {
            wn6Var5 = new wn6();
            qf2Var.u = wn6Var5;
            wn6Var5.D = true;
            wn6Var5.t = 3.5f;
            wn6Var5.u = 0.5f;
        }
        wn6Var5.h(ord.q1(0.1f, i), ord.q1(0.3f, i), ord.q1(0.3f, i), ord.q1(1.25f, i));
        Arrays.fill(fArr, an.M(12.0f));
        RectF rectF2 = an.P;
        rectF2.set(rectF.left - an.M(6.0f), rectF.top - an.M(4.0f), rectF.right + an.M(6.0f), rectF.bottom + an.M(4.0f));
        qf2Var.u.f(rectF2);
        qf2Var.u.j(fArr);
        qf2Var.u.x.setStrokeWidth(an.M(1.0f));
        qf2Var.u.draw(canvas);
        invalidate();
    }

    public final int c2(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((uf2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final boolean c3() {
        vh7 vh7Var = this.W5;
        m2a m2aVar = vh7Var.z2;
        if (vh7Var.D == 36 && m2aVar != null) {
            ArrayList arrayList = m2aVar.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof s3a)) {
                return true;
            }
        }
        return false;
    }

    public final void c4(float f, float f2) {
        wf2 wf2Var;
        kf2 kf2Var = this.X0;
        this.oa = (float) Math.sqrt(Math.pow(kf2Var.R0, 2.0d) + Math.pow(kf2Var.Q0, 2.0d));
        vh7 vh7Var = this.W5;
        if (!vh7Var.O0 && this.la == 0.0f) {
            if (vh7Var.D == 3) {
                vh7Var.M1 = true;
                vh7Var.Q0 = true;
                wf2Var = this;
                wf2Var.L3(vh7Var, this.N, this.I, this.H, this.J, this.K);
                vh7 vh7Var2 = wf2Var.W5;
                vh7Var2.Q0 = false;
                vh7Var2.M1 = false;
                if (wf2Var.N != null) {
                    wf2Var.T0.n(false, 0.0f);
                }
            } else {
                wf2Var = this;
            }
            wf2Var.ma = f;
            wf2Var.na = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(x0h.a(wf2Var.oa * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(d93.j);
            duration.addUpdateListener(new vu1(wf2Var, (byte) 10));
            duration.addListener(new if2(wf2Var, (byte) 0));
            duration.start();
        }
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        mm1 mm1Var = this.s;
        if (mm1Var != null) {
            mm1Var.b();
        }
    }

    @Override
    public final void d(RectF rectF) {
        RectF rectF2 = this.ne;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final boolean d0(MotionEvent motionEvent) {
        int[] spokenWords = getSpokenWords();
        if (spokenWords != null && this.s3 != null && !this.Vd && !this.q1 && !d4()) {
            float x = motionEvent.getX();
            float T1 = T1(motionEvent);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        this.Ec = -1;
                        return false;
                    }
                    if (this.Ec >= 0) {
                        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                        if (Math.abs(x - this.Fc) > scaledTouchSlop || Math.abs(T1 - this.Gc) > scaledTouchSlop) {
                            this.Ec = -1;
                            return false;
                        }
                        return true;
                    }
                    return false;
                }
                int i = this.Ec;
                if (i >= 0) {
                    this.Ec = -1;
                    if (M1(spokenWords, x, T1) == i) {
                        playSoundEffect(0);
                        vh7 vh7Var = this.W5;
                        if (vh7Var != null) {
                            long j = spokenWords[i + 2];
                            MediaController x2 = MediaController.x();
                            if (x2.H(vh7Var)) {
                                x2.g0(vh7Var, j);
                            } else if (this.U3 == 0) {
                                long j2 = vh7Var.f0;
                                if (j2 <= 0) {
                                    j2 = (long) (vh7Var.P0() * 1000.0d);
                                }
                                if (j2 > 0) {
                                    vh7Var.c0 = Utilities.l(((float) j) / ((float) j2));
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
            int M1 = M1(spokenWords, x, T1);
            this.Ec = M1;
            this.Fc = x;
            this.Gc = T1;
            if (M1 < 0) {
                return false;
            }
            return true;
        }
        this.Ec = -1;
        return false;
    }

    public final void d1(Canvas canvas, float f) {
        float f2;
        Paint paint;
        if (C2()) {
            f2 = Math.max(0.0f, f);
        } else {
            f2 = 0.0f;
        }
        this.Be = f2;
        if (C2() && this.W5 != null && f > 0.0f) {
            if (this.re == null) {
                this.re = new Paint(1);
            }
            RectF rectF = an.P;
            rectF.set(0.0f, getPaddingTop() - getCompactMessageSpacing(), getMeasuredWidth(), getMeasuredHeight());
            this.re.setColor(gr2.l(ord.q1(0.83f, ord.u0(ord.sd, this.pc)), ord.u0(ord.oa, this.pc)));
            this.re.setAlpha((int) (paint.getAlpha() * f));
            canvas.drawRect(rectF, this.re);
        }
    }

    public final boolean d3() {
        s3a y4 = y4();
        if (y4 != null) {
            long j = this.yc;
            long j2 = 0;
            if (j != 0) {
                g8f g8fVar = y4.j0;
                if (g8fVar != null) {
                    j2 = g8fVar.t;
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

    public final boolean d4() {
        pf2 pf2Var;
        if (getCurrentMessagesGroup() == null && (pf2Var = this.rb) != null && pf2Var.l2() != null && this.rb.l2().y(this.W5)) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vh7 vh7Var;
        if (i == e38.o1) {
            setSpoilersSuppressed(false);
        } else if (i == e38.n1) {
            setSpoilersSuppressed(true);
        } else if (i == e38.G0) {
            TLRPC.User user = this.Ia;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.W5);
            }
        } else if (i == e38.r4) {
            invalidate();
        } else if (i == e38.Z2 && (vh7Var = this.W5) != null) {
            TLRPC.MessageMedia messageMedia = vh7Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                M3(vh7Var, this.N, this.I, this.H, this.J);
            }
        }
    }

    @Override
    public final void e(Canvas canvas, float f) {
        if (this.ne == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.oe.rewind();
        this.oe.addRoundRect(this.ne, an.M(8.0f), an.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.oe);
        if (M0()) {
            canvas.save();
            canvas.translate(0.0f, getPaddingTop());
            N0(canvas, true, false);
            canvas.restore();
        }
        draw(canvas);
        canvas.restore();
    }

    public final void e1(android.graphics.Canvas r52, boolean r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.e1(android.graphics.Canvas, boolean):void");
    }

    public Paint e2(float f, int i) {
        return this.Q.b(f, i);
    }

    public final void e3(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        g6a g6aVar = this.ea;
        if (g6aVar == null) {
            return;
        }
        g6aVar.f(getRoundVideoTimeline(), Math.max(0, i));
        g6a g6aVar2 = this.ea;
        kf2 kf2Var = this.X0;
        g6aVar2.a(canvas, bitmap, bitmapShader, kf2Var.O0, kf2Var.P0, kf2Var.Q0, f, i2, i3);
    }

    @Override
    public final boolean f() {
        qh7 qh7Var = this.N;
        if (qh7Var != null && qh7Var.i) {
            nh7 nh7Var = this.O;
            if (nh7Var != null && (nh7Var.l & 4) != 0) {
                return this.H;
            }
            return true;
        }
        return this.H;
    }

    public final void f0() {
        byte b;
        vh7 vh7Var = this.W5;
        if (vh7Var != null) {
            TLRPC.MessageMedia r1 = vh7.r1(vh7Var.k);
            if ((r1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) r1).game_outcome != null && !this.U) {
                Drawable s = this.X0.s();
                if (s instanceof pj9) {
                    pj9 pj9Var = (pj9) s;
                    if ((pj9Var.o0 != null || pj9Var.a1) && !this.U && (b = pj9Var.N) != 1 && b == 2) {
                        if (!pj9Var.Z0) {
                            float p = pj9Var.p();
                            if (pj9Var.W0 != null) {
                                p = pj9Var.e0 / pj9Var.c1;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.U = true;
                        pf2 pf2Var = this.rb;
                        if (pf2Var != null) {
                            pf2Var.l1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void f1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.f1(android.graphics.Canvas):void");
    }

    public final int f2(int i) {
        return ord.u0(i, this.pc);
    }

    public final void f3(int i, int i2) {
        nh7 nh7Var = this.O;
        float f = nh7Var.p;
        float f2 = nh7Var.r;
        this.xe = f - f2;
        this.ye = f2;
        this.ze = (int) nh7Var.q;
        this.Ae = (int) ((i * nh7Var.s) / (i2 / 1000.0f));
    }

    public final boolean g0(MotionEvent motionEvent) {
        if (!this.A8 || this.E8 == null || this.gb == null || this.rb == null) {
            return false;
        }
        float x = motionEvent.getX();
        float T1 = T1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.mb;
        if (action == 0) {
            if (rectF.contains(x, T1)) {
                this.gb.c(true);
                e4a e4aVar = this.D8;
                if (e4aVar != null) {
                    e4aVar.setHotspot(x, T1);
                    this.D8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.gb.i && !rectF.contains(x, T1)) {
                this.gb.c(false);
                e4a e4aVar2 = this.D8;
                if (e4aVar2 != null) {
                    e4aVar2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.gb.i) {
                this.rb.F(this);
            }
            this.gb.c(false);
            e4a e4aVar3 = this.D8;
            if (e4aVar3 != null) {
                e4aVar3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.gb.c(false);
            e4a e4aVar4 = this.D8;
            if (e4aVar4 != null) {
                e4aVar4.setState(new int[0]);
            }
        }
        return this.gb.i;
    }

    public final void g1(Canvas canvas, float f) {
        if (!this.W5.C4() && !this.W5.S4() && !this.U1 && !this.W1 && !this.X1) {
            return;
        }
        J1().a(canvas, f);
    }

    public final Drawable g2(String str) {
        Drawable drawable;
        krd krdVar = this.pc;
        if (krdVar != null) {
            drawable = krdVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return ord.R0(str);
    }

    public final int g3(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.g3(int):int");
    }

    public final void g4(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                uf2 uf2Var = (uf2) arrayList.get(i);
                if (this.rb.h1(this, uf2Var.t, !uf2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long E0 = vh7.E0(this.W5.k);
                    int i2 = this.g6;
                    long M = yg2.M(kq7.w1(i2).O0(Long.valueOf(E0)), kq7.w1(i2).P0(E0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) vh7.q1(this.W5);
                    int i3 = this.g6;
                    vh7.n6(i3, M, tL_messageMediaToDo, uf2Var.t.id, !uf2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!uf2Var.i) {
                        TLObject f2 = kq7.w1(i2).f2(M);
                        uf2Var.y.k(f2);
                        uf2Var.z.T(f2, uf2Var.y, null);
                        uf2Var.q = new eod(dm3.l(f2), 12.0f, null);
                    }
                    this.n7[i].f(-1, !uf2Var.i, true);
                    if (this.E3 != null) {
                        if (!this.W5.a4() && vh7.E0(this.W5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.E3.t(qo6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(vh7.C0(tL_messageMediaToDo)), dm3.k(mfe.w0, this.W5.d1())), true, true);
                        } else {
                            this.E3.t(qo6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(vh7.C0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    uf2Var.i = !uf2Var.i;
                    invalidate();
                    return;
                }
                this.f5 = false;
            }
        }
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new bf2(this);
    }

    public int getAdditionalPaddingHeight() {
        return this.pd;
    }

    public CharSequence getAdminAccessibilityText() {
        StaticLayout staticLayout = this.u9;
        if (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.u9.getText());
        hp0[] hp0VarArr = (hp0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hp0.class);
        for (int length = hp0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(hp0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(hp0VarArr[length]);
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
        if (this.Fb) {
            return this.Gb;
        }
        return super.getAlpha();
    }

    public defpackage.ao[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.getAnimatedEmojiSpans():ao[]");
    }

    public float getAnimationOffsetX() {
        return this.le;
    }

    public ImageReceiver getAvatarImage() {
        if (this.M6) {
            return this.I7;
        }
        return null;
    }

    public og7 getBackgroundDrawable() {
        return this.sb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        nh7 nh7Var = this.O;
        int i2 = 0;
        if (nh7Var != null) {
            int i3 = 4;
            if ((nh7Var.l & 4) == 0) {
                i = an.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.O.l & 8) == 0) {
                vh7 vh7Var = this.W5;
                if (vh7Var != null && vh7Var.a4()) {
                    i3 = 3;
                }
                i += an.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.M;
        if (!z || !this.L) {
            if (z) {
                i2 = an.M(1.0f);
            } else {
                i2 = an.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.m7) - i2) + i;
        if (!this.I6) {
            if (this.L) {
                backgroundDrawableTop += an.M(1.0f);
            }
            if (this.M) {
                return an.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        vh7 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.a4()) {
            boolean z = this.Xb;
            int i3 = this.l7 - this.j7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * an.M(9.0f)));
            }
            if (this.I6) {
                i2 = an.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Xb) {
            if (!Z2()) {
                if ((this.l6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || vh7.E0(messageObject.k) == 489000)) && this.M6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = an.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * an.M(6.0f)));
        } else {
            if (!Z2()) {
                if ((this.l6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || vh7.E0(messageObject.k) == 489000)) && this.M6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = an.M(f2);
            if (!this.I6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + an.M(f) + M;
        }
        qh7 qh7Var = this.N;
        if (qh7Var != null && !qh7Var.i && (i = this.O.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Xb) {
            if (this.M) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * an.M(6.0f)));
            }
        } else if (!this.I6 && this.M) {
            return an.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        vh7 vh7Var;
        vh7 vh7Var2;
        int i2 = this.j7;
        if (this.Xb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * an.M(3.0f)));
            if (this.M && (vh7Var2 = this.W5) != null && vh7Var2.a4()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * an.M(6.0f)));
            }
            if (this.M && ((vh7Var = this.W5) == null || !vh7Var.a4())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * an.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.I6) {
                M = 0;
            } else {
                M = an.M(3.0f);
            }
            i = i2 - M;
            if (!this.I6 && this.M) {
                i -= an.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        nh7 nh7Var = this.O;
        int i2 = 0;
        if (nh7Var != null && (nh7Var.l & 4) == 0) {
            i = 0 - an.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.L) {
            i2 = an.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.I6 && this.L) {
            return i3 - an.M(1.0f);
        }
        return i3;
    }

    public int getBackgroundHeight() {
        return this.Bb;
    }

    public ImageReceiver getBlurredPhotoImage() {
        return this.Y0;
    }

    public int getBottomActionPadding() {
        dg2 dg2Var = this.Hb;
        if (dg2Var.E1) {
            return an.Y1(dg2Var.N1, dg2Var.D1, this.h0);
        }
        return this.h0;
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
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.a4()) {
            z = true;
        } else {
            z = false;
        }
        if (o3()) {
            if (this.O != null) {
                f2 = 73.0f;
            } else {
                vh7 vh7Var2 = this.W5;
                if (vh7Var2 != null && vh7Var2.k2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = an.M(f2);
        } else {
            i = 0;
        }
        if (z && (R(this.W5) || this.O4)) {
            i2 = an.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.O5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            vh7 vh7Var3 = this.W5;
            if (vh7Var3 != null && vh7Var3.a4()) {
                M = (getMeasuredWidth() - widthForButtons) - an.M(10.0f);
            } else {
                int i4 = this.V6;
                if (!this.I6 && !this.M) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + an.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((qr0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.W != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.W.j()) - an.M(18.0f))) / 2);
        }
        if (this.i0 != null) {
            backgroundDrawableLeft = Math.min(this.i7 - ((int) getCompactSideMenuShift()), backgroundDrawableLeft);
        }
        return Math.max(0, backgroundDrawableLeft);
    }

    @Override
    public int getBoundsRight() {
        int i;
        float f;
        int M;
        vh7 vh7Var = this.W5;
        if (vh7Var != null && !vh7Var.a4() && (R(this.W5) || this.O4)) {
            i = an.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.O5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            vh7 vh7Var2 = this.W5;
            if (vh7Var2 != null && vh7Var2.a4()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - an.M(10.0f);
            } else {
                int i2 = this.V6;
                if (!this.I6 && !this.M) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + an.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                qr0 qr0Var = (qr0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (qr0Var.c * f2)) + M + ((int) (qr0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.W != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.W.j() + getParentWidth()) + an.M(18.0f))) / 2);
        }
        if (this.i0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public th7 getCaptionLayout() {
        return this.s3;
    }

    public float getCaptionX() {
        dg2 dg2Var = this.Hb;
        if (dg2Var.x0) {
            if (dg2Var.D0) {
                this.y3 += dg2Var.h0;
            } else if (dg2Var.t0) {
                float f = this.y3;
                float f2 = dg2Var.N1;
                this.y3 = kl4.z(1.0f, f2, dg2Var.r0, f * f2);
            } else if (!vh7.d5(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                this.y3 += dg2Var.h0;
            }
        }
        return this.y3;
    }

    public float getCaptionY() {
        float f = this.z3;
        dg2 dg2Var = this.Hb;
        if (dg2Var.x0) {
            if (dg2Var.D0) {
                return f - getTranslationY();
            }
            if (dg2Var.t0) {
                float f2 = dg2Var.N1;
                return kl4.z(1.0f, f2, dg2Var.s0, f * f2);
            }
        }
        return f;
    }

    @Override
    public float getCheckBoxTranslation() {
        return this.u1;
    }

    public int getChecksX() {
        float f;
        int i = this.l7;
        if (pxa.U0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - an.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean d6 = this.W5.d6();
        float f = this.T9;
        if (d6) {
            intrinsicHeight = g2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = ord.z3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactAvatarColumnDp() {
        if (n2()) {
            return 52;
        }
        return 0;
    }

    public int getCompactAvatarColumnWidth() {
        if (n2()) {
            return an.M(52.0f);
        }
        return 0;
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (an.S1()) {
            parentWidth = an.S0();
        } else {
            parentWidth = getParentWidth();
        }
        return (((parentWidth - an.M(24.0f)) - getCompactSideMenuWidth()) - getCompactAvatarColumnWidth()) - (getCompactWideInset() << 1);
    }

    public float getCompactForwardHintTop() {
        float f;
        qf2 qf2Var;
        if (this.Rc && (qf2Var = this.Oc) != null) {
            f = qf2Var.d.top;
        } else if (this.we && n2() && E2() && this.p9 != null) {
            f = this.ve.top;
        } else {
            return Float.NaN;
        }
        return f + this.c0 + this.j0 + this.l0;
    }

    public int getCompactLeft() {
        return getCompactAvatarColumnWidth() + an.M(12.0f) + getCompactWideInset();
    }

    public int getCompactMessageSpacing() {
        nh7 nh7Var;
        int i;
        int i2;
        int i3;
        int i4 = 0;
        if (this.W5 == null || !D2() || ((nh7Var = this.O) != null && (nh7Var.l & 4) == 0)) {
            return 0;
        }
        if (!this.W5.a4() && !this.se) {
            i = an.M(-1.0f);
        } else {
            i = 0;
        }
        if (C2() && this.W5.a3() && !this.te) {
            i2 = an.M(8.0f);
        } else {
            i2 = 0;
        }
        if (C2() && !this.H && !this.se) {
            i3 = an.M(5.33f);
        } else {
            i3 = 0;
        }
        int i5 = i + i3;
        if (this.ue) {
            i2 /= 2;
        }
        int i6 = i5 + i2;
        if (this.W5.Z2()) {
            i4 = an.M(4.0f);
        }
        return i6 + i4;
    }

    public int getCompactRight() {
        return ((getMeasuredWidth() - an.M(12.0f)) - getCompactSideMenuWidth()) - getCompactWideInset();
    }

    public int getCurrentBackgroundLeft() {
        vg7 vg7Var = this.T6;
        if (vg7Var == null) {
            return 0;
        }
        int i = vg7Var.getBounds().left;
        if (!this.W5.a4() && this.Hb.A0 != 1.0f) {
            boolean z = this.Xb;
            if ((z || !this.I6) && !this.M) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * an.M(6.0f)));
                }
                return i - an.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        vg7 vg7Var = this.T6;
        if (vg7Var == null) {
            return getWidth();
        }
        int i = vg7Var.getBounds().right;
        if (this.W5.a4() && this.Hb.A0 != 1.0f && (((z = this.Xb) || !this.I6) && !this.M)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * an.M(6.0f)) + i);
            }
            return an.M(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.Ja;
    }

    public qh7 getCurrentMessagesGroup() {
        return this.N;
    }

    public nh7 getCurrentPosition() {
        return this.O;
    }

    public TLRPC.User getCurrentUser() {
        return this.Ia;
    }

    public pf2 getDelegate() {
        return this.rb;
    }

    @Override
    public float getDeltaBottom() {
        return this.Hb.j0;
    }

    public float getDeltaLeft() {
        return this.Hb.h0;
    }

    public float getDeltaRight() {
        return this.Hb.i0;
    }

    public float getDeltaTop() {
        return this.Hb.k0;
    }

    public float getDescriptionLayoutX() {
        int M;
        int extraTextX;
        float f;
        float M2;
        int i;
        int M3;
        int i2;
        boolean z = this.W1;
        float f2 = 0.0f;
        dg2 dg2Var = this.Hb;
        if (z) {
            Typeface typeface = an.a;
            M2 = this.s0 - an.M(10.0f);
        } else {
            if (this.X1) {
                Typeface typeface2 = an.a;
                i = this.s0;
                M3 = an.M(1.0f);
            } else if (this.W5.C4()) {
                Typeface typeface3 = an.a;
                i = this.s0;
                M3 = an.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.W5.a4()) {
                    f = getExtraTextX() + an.M(12.0f) + this.V6;
                    if (this.W5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.f8, this.h8) + f) + an.M(14.0f)) - an.q.x);
                    }
                } else {
                    boolean z2 = this.I6;
                    int i3 = this.V6;
                    if (z2) {
                        M = an.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.M) {
                            f3 = 18.0f;
                        }
                        M = an.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + dg2Var.h0) - an.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (dg2Var != null) {
            f2 = dg2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.W5.a4() && !this.I6 && !this.M) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - an.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + an.M(10.0f);
        if (Math.abs(this.f2) > 1) {
            i4 = ((M4 - an.M(20.0f)) - this.e2) - this.f2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.b2;
        dg2 dg2Var = this.Hb;
        if (!dg2Var.u2) {
            f = (-dg2Var.k0) + dg2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.s2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        vh7 vh7Var;
        nh7 nh7Var = this.O;
        if ((nh7Var == null || nh7Var.h) && (vh7Var = this.W5) != null) {
            return vh7Var.Q0();
        }
        return null;
    }

    public th7 getExplanationLayout() {
        return this.w3;
    }

    public float getExplanationX() {
        return this.A5;
    }

    public float getExplanationY() {
        return this.B5;
    }

    public int getExtraInsetHeight() {
        int i;
        int i2 = this.C3;
        boolean p2 = p2();
        km9 km9Var = this.R;
        if (p2) {
            if (km9Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += an.M(i + 2) + this.v0.r;
        }
        if (this.F7) {
            i2 += getCommentButtonHeight();
        }
        if (!km9Var.p) {
            this.W5.getClass();
            return i2 + km9Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = pxa.U0;
        if (i >= 15) {
            return an.M(2.0f);
        }
        if (i >= 11) {
            return an.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!C2()) {
            if (!this.W5.a4() && ((!this.I6 || this.s3 != null) && (i = pxa.U0) > 11)) {
                return an.M((i - 11) / 1.5f);
            }
            if (!this.W5.a4() && this.Yb && this.M6 && this.W5.D == 5) {
                return (int) ((an.g3(this.f7, D2()) - an.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        yf2 yf2Var = this.v0;
        if (yf2Var != null) {
            return yf2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        vh7 vh7Var = this.W5;
        if (vh7Var != null) {
            int i = vh7Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.k4;
                if (photoSize != null) {
                    return hk4.t(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.P1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return hk4.t(null, this.Q1);
                }
                TLRPC.PhotoSize photoSize2 = this.k4;
                if (photoSize2 != null) {
                    return hk4.t(null, photoSize2);
                }
            } else if (!vh7Var.E0) {
                if (vh7Var.y0 && !TextUtils.isEmpty(vh7Var.k.attachPath)) {
                    return this.W5.k.attachPath;
                }
                if (!this.W5.y4() || (b = this.P1) == 3 || b == 5) {
                    return this.W5.W0();
                }
            }
        }
        return null;
    }

    public int getForwardNameCenterX() {
        qf2 qf2Var;
        if (this.Rc && (qf2Var = this.Oc) != null) {
            return (int) qf2Var.r;
        }
        if (this.we && n2() && E2() && this.p9 != null) {
            return (int) this.ve.centerX();
        }
        TLRPC.User user = this.Ia;
        if (user != null && user.id == 0) {
            return (int) this.I7.q();
        }
        return (int) (this.O9 + this.M1);
    }

    public float getHighlightAlpha() {
        return V1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.getIconForCurrentState():int");
    }

    public float getLastTouchX() {
        return this.k1;
    }

    public float getLastTouchY() {
        return this.l1;
    }

    public int getLayoutHeight() {
        return this.m7;
    }

    public int getMaxNameWidth() {
        int min;
        int M;
        int i;
        int M2;
        vh7 vh7Var;
        vh7 vh7Var2;
        int i2;
        float f;
        int parentWidth;
        int compactAvatarColumnDp;
        nh7 nh7Var;
        if (C2() && this.N == null) {
            return getCompactContentWidth();
        }
        byte b = this.P1;
        if (b != 6 && b != 8 && (i2 = (vh7Var2 = this.W5).D) != 5) {
            qh7 qh7Var = this.N;
            int i3 = 0;
            if (qh7Var != null && !qh7Var.i) {
                if (an.S1()) {
                    parentWidth = an.S0();
                } else {
                    parentWidth = getParentWidth();
                }
                int i4 = 0;
                while (i3 < this.N.e.size()) {
                    if (((nh7) this.N.e.get(i3)).c != 0) {
                        break;
                    }
                    i4 = (int) (Math.ceil(((nh7Var.e + nh7Var.j) / 1000.0f) * parentWidth) + i4);
                    i3++;
                }
                if (this.f7) {
                    compactAvatarColumnDp = 71;
                } else if (o3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                return i4 - an.M(compactAvatarColumnDp + 31);
            } else if (i2 == 19) {
                int i5 = vh7Var2.w2;
                int M3 = an.q.x - an.M(52.0f);
                if (this.M6) {
                    i3 = an.M(48.0f);
                }
                return Math.max(i5, (int) ((M3 - i3) * 0.5f));
            } else {
                int i6 = this.j7;
                if (vh7Var2.o2 && vh7Var2.a4() && R(this.W5)) {
                    i6 -= an.M(25.0f);
                }
                if (this.I6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                return i6 - an.M(f);
            }
        }
        float f2 = 42.0f;
        if (an.S1()) {
            min = an.S0();
            if (this.f7) {
                f2 = 71.0f;
            } else if (!o3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = an.M(f2);
        } else {
            min = Math.min(getParentWidth(), an.q.y);
            if (this.f7) {
                f2 = 71.0f;
            } else if (!o3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = an.M(f2);
        }
        int i7 = min - M;
        vh7 vh7Var3 = this.W5;
        if (vh7Var3 != null && vh7Var3.o2 && vh7Var3.a4() && R(this.W5)) {
            i7 -= an.M(25.0f);
        }
        if (this.Yb && ((vh7Var = this.W5) == null || !vh7Var.f5())) {
            i = i7 - (this.j7 - (an.g3(this.f7, D2()) - an.u));
            M2 = an.M(57.0f);
        } else if (this.f7 && (this.W5.D == 5 || this.P1 == 6)) {
            return this.j7 - an.M(57.0f);
        } else {
            i = i7 - this.j7;
            M2 = an.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        dg2 dg2Var = this.Hb;
        if (dg2Var.c2) {
            return an.Y1(dg2Var.N1, dg2Var.b2, this.a2);
        }
        return this.a2;
    }

    @Override
    public vh7 getMessageObject() {
        vh7 vh7Var = this.X5;
        if (vh7Var != null) {
            return vh7Var;
        }
        return this.W5;
    }

    public int getMiniIconForCurrentState() {
        int i = this.d4;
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
        float f = this.B9 + this.A9;
        int i2 = this.Z6;
        if (i2 > 0) {
            i = i2 - an.M(32.0f);
        } else {
            i = this.q9;
        }
        return (int) (f + i + an.M(2.0f) + (an.M(20.0f) / 2));
    }

    public int getNameStatusY() {
        int height;
        float f = this.C9;
        StaticLayout staticLayout = this.p9;
        if (staticLayout == null) {
            height = 0;
        } else {
            height = staticLayout.getHeight();
        }
        return (int) (f + (height / 2));
    }

    public int getNoSoundIconCenterX() {
        return this.L1;
    }

    @Override
    public int getObserverTag() {
        return this.f6;
    }

    public float getPaddingTopAnimated() {
        return getTopicSeparatorTopPadding() + this.c0 + this.l0;
    }

    public int getParentWidth() {
        int i;
        vh7 vh7Var = this.W5;
        if (vh7Var == null) {
            vh7Var = this.X5;
        }
        if (vh7Var != null && vh7Var.t1 && (i = this.O0) > 0) {
            return i;
        }
        return an.q.x;
    }

    public float getPhotoBottom() {
        if (z4()) {
            float f = this.Ac;
            if (f > 0.0f) {
                return f;
            }
            return this.m7 - an.M(5.0f);
        }
        jp5 jp5Var = this.d6;
        if (jp5Var != null) {
            return jp5Var.e + jp5Var.h;
        }
        return this.X0.w();
    }

    public ImageReceiver getPhotoImage() {
        return this.X0;
    }

    public ArrayList<uf2> getPollButtons() {
        return this.W4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().a4()) {
            return (an.M(3.0f) + this.l7) - this.j7;
        }
        if (this.g7) {
            return an.M(82.0f);
        }
        if (o3()) {
            return an.M(59.0f);
        }
        return getCompactAvatarColumnWidth() + an.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.j7) - an.M(15.0f);
    }

    public vh7 getPrimaryMessageObject() {
        vh7 vh7Var;
        vh7 vh7Var2 = this.W5;
        if (vh7Var2 != null && this.N != null && vh7Var2.J2()) {
            vh7Var = this.N.c();
        } else {
            vh7Var = null;
        }
        if (vh7Var != null) {
            return vh7Var;
        }
        return this.W5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.T0;
    }

    public int getReactionHeight() {
        float f;
        if (C2()) {
            f = 30.0f;
        } else {
            f = 26.0f;
        }
        return an.M(f);
    }

    public km9 getReactionsLayout() {
        return this.R;
    }

    public int getRepliesCount() {
        qh7 qh7Var = this.N;
        if (qh7Var != null && !qh7Var.d.isEmpty()) {
            return ((vh7) this.N.d.get(0)).Q1();
        }
        return this.W5.Q1();
    }

    public krd getResourcesProvider() {
        return this.pc;
    }

    public RectF getScrimBlockBounds() {
        return this.ne;
    }

    public yga getSeekBarWaveform() {
        return this.K4;
    }

    public gra getServiceFill() {
        return this.Q;
    }

    public float getSideButtonStartX() {
        return this.l9;
    }

    public float getSideButtonStartY() {
        return this.m9;
    }

    @Override
    public float getSlidingOffsetX() {
        return this.ke;
    }

    public long getStarsPrice() {
        TLRPC.Message message;
        long j;
        TLRPC.Message message2;
        qh7 qh7Var = this.N;
        if (qh7Var != null) {
            ArrayList arrayList = qh7Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vh7 vh7Var = (vh7) obj;
                if (vh7Var != null && (message2 = vh7Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        vh7 vh7Var2 = this.W5;
        if (vh7Var2 == null || (message = vh7Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        dg2 dg2Var = this.Hb;
        if (dg2Var.B1) {
            return an.Y1(dg2Var.N1, dg2Var.A1, this.c0);
        }
        return this.c0;
    }

    public TLRPC.Document getStreamingMedia() {
        byte b = this.P1;
        if (b != 4 && b != 7 && b != 2) {
            return null;
        }
        return this.Q1;
    }

    public int getTextX() {
        return this.r0;
    }

    public int getTextY() {
        return this.x0;
    }

    public float getTimeAlpha() {
        return this.q4;
    }

    public float getTimeX() {
        int i;
        dg2 dg2Var = this.Hb;
        if (dg2Var.k1) {
            i = an.Y1(dg2Var.N1, dg2Var.j1, this.X9);
        } else {
            i = this.X9;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (Z3()) {
            if (this.F7) {
                i2 = C2() ? getCommentButtonHeight() : an.M(41.3f);
            }
        } else if (this.W5.C4()) {
            i = -an.M(48.0f);
            if (this.k7) {
                i -= an.M(4.0f);
            }
            return i2(i);
        } else if (this.F7) {
            i2 = C2() ? getCommentButtonHeight() : an.M(43.0f);
        }
        i = -i2;
        return i2(i);
    }

    public int getTopMediaOffset() {
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.D == 14) {
            return this.a2 + this.tb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        dg2 dg2Var = this.Hb;
        if (dg2Var.x1) {
            return an.Y1(dg2Var.N1, dg2Var.w1, this.j0);
        }
        return this.j0;
    }

    public dg2 getTransitionParams() {
        return this.Hb;
    }

    public float getVideoTranscriptionProgress() {
        vh7 vh7Var;
        dg2 dg2Var = this.Hb;
        if (dg2Var != null && (vh7Var = this.W5) != null && vh7Var.s4()) {
            boolean z = dg2Var.o1;
            boolean z2 = this.O6;
            if (z) {
                float f = dg2Var.N1;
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
        return this.Ab;
    }

    public float getVoiceHeaderTop() {
        return this.R3 - an.M(10.0f);
    }

    public int getWidthForButtons() {
        dg2 dg2Var = this.Hb;
        if (dg2Var.Q1) {
            return an.Y1(dg2Var.N1, dg2Var.R1, this.Q5);
        }
        return this.Q5;
    }

    @Override
    public final boolean h() {
        return this.Ya;
    }

    public final boolean h0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.h0(android.view.MotionEvent):boolean");
    }

    public final void h1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.h1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final Paint h2(String str) {
        Paint paint;
        krd krdVar = this.pc;
        if (krdVar != null) {
            paint = krdVar.c(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return ord.W0(str);
    }

    public final void h3(boolean z) {
        int currentBackgroundLeft;
        float f;
        int M;
        int extraTextX;
        int i;
        float f2;
        int M2;
        int currentBackgroundLeft2;
        boolean a4 = this.W5.a4();
        int i2 = 0;
        dg2 dg2Var = this.Hb;
        if (a4) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.V6 + dg2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + an.M(11.0f) + currentBackgroundLeft2;
            this.r0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.V6 + dg2Var.h0);
            } else {
                currentBackgroundLeft = getCurrentBackgroundLeft();
            }
            if (this.W5.D == 19) {
                M = 0;
            } else {
                if (!this.I6 && this.M) {
                    f = 11.0f;
                } else {
                    f = 17.0f;
                }
                M = an.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.r0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.W1) {
            this.r0 = an.M(11.0f) + extraTextX;
            int M3 = an.M(14.0f) + this.tb;
            this.x0 = M3;
            StaticLayout staticLayout = this.j2;
            if (staticLayout != null) {
                this.x0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.X1) {
            int M4 = an.M(14.0f) + this.tb;
            this.x0 = M4;
            StaticLayout staticLayout2 = this.j2;
            if (staticLayout2 != null) {
                this.x0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.W5.D == 19) {
            this.x0 = an.M(6.0f) + this.tb;
            if (!this.W5.Z3()) {
                this.r0 = getCurrentBackgroundLeft();
            } else {
                this.r0 -= an.M(4.0f);
            }
        } else {
            int M5 = an.M(8.0f) + this.tb;
            this.x0 = M5;
            vh7 vh7Var = this.W5;
            float f4 = 2.0f;
            if (vh7Var.D == 36) {
                if (this.z1 && this.s3 != null && c3()) {
                    this.x0 = de9.v(7.0f, this.s3.b(), this.x0);
                } else {
                    m2a m2aVar = this.W5.z2;
                    if (m2aVar != null && m2aVar.X()) {
                        int i3 = this.x0;
                        if (this.tb <= 0) {
                            f4 = -3.0f;
                        }
                        this.x0 = an.M(f4) + i3;
                    }
                }
            } else {
                if (vh7Var.F2 && (i = pxa.U0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += an.M(f4);
                    this.x0 = M5;
                }
                if (this.W5.F2 && this.tb > 0) {
                    this.x0 = an.M(5.0f) + M5;
                }
            }
        }
        if (this.W5.C4()) {
            this.t0 = an.M(14.0f) + this.x0;
        } else {
            boolean z2 = this.y1;
            int i4 = this.x0;
            if (z2) {
                this.t0 = an.M(10.0f) + i4;
                this.x0 = de9.v(13.0f, this.Z1, this.x0);
                if (this.x2 && !this.X1 && !this.W5.H3()) {
                    this.x0 = an.M(44.0f) + this.x0;
                }
            } else {
                this.t0 = an.M(10.0f) + this.W5.k6(dg2Var) + i4;
            }
        }
        if (this.y1) {
            M2 = an.M(10.0f) + this.W5.k6(dg2Var) + this.x0;
        } else {
            int i5 = this.t0 + this.Z1;
            if (this.x2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = an.M(f2) + i5;
            if (this.Z1 <= 0) {
                f3 = -8.0f;
            }
            M2 = an.M(f3) + M6;
        }
        this.u0 = M2;
        this.s0 = this.r0;
        if (this.W5.y2 != 0.0f && this.Y7 != null) {
            int M7 = this.j7 - an.M(31.0f);
            vh7 vh7Var2 = this.W5;
            int i6 = M7 - vh7Var2.w2;
            if (!this.k7) {
                int i7 = this.V9;
                if (vh7Var2.a4()) {
                    i2 = 20;
                }
                i6 = g19.C(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.r0 = (i6 - getExtraTimeX()) + this.r0;
            }
        }
    }

    public final void h4() {
        vh7 vh7Var;
        int i;
        boolean z;
        m2a m2aVar;
        ArrayList arrayList;
        if (this.id && (vh7Var = this.W5) != null) {
            boolean z2 = false;
            if (vh7Var.Y1) {
                i = pn.f();
            } else {
                i = 0;
            }
            th7 th7Var = this.s3;
            if (th7Var != null && (arrayList = th7Var.f) != null) {
                this.Za = ao.update(i, (View) this, false, this.Za, (ArrayList<sh7>) arrayList);
            } else {
                pf2 pf2Var = this.rb;
                if (pf2Var != null && pf2Var.i()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Za = ao.update(i, this, z, this.Za, this.W5.C2);
            }
            vh7 vh7Var2 = this.W5;
            if (vh7Var2.D == 36 && (m2aVar = vh7Var2.z2) != null) {
                pf2 pf2Var2 = this.rb;
                if (pf2Var2 == null || !pf2Var2.i()) {
                    z2 = true;
                }
                m2aVar.v = z2;
                this.W5.z2.a0(i);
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
        this.W5.H0 = j;
        z0(j, j2);
        if (this.C1) {
            this.U0.n(true, min);
        } else {
            this.T0.n(true, min);
        }
        byte b = this.P1;
        if (b != 3 && b != 5) {
            if (this.c4 != 0) {
                if (this.d4 != 1) {
                    i4(false, false, false);
                }
            } else if (this.U3 != 1) {
                i4(false, false, false);
            }
        } else if (this.c4 != 0) {
            if (this.d4 != 1) {
                i4(false, false, false);
            }
        } else if (this.U3 != 4) {
            i4(false, false, false);
        }
    }

    public final boolean i0(MotionEvent motionEvent) {
        rpd l2;
        boolean z;
        boolean z2;
        int M;
        int i;
        yf2 yf2Var;
        int M2;
        int extraTextX;
        int i2;
        qh7 qh7Var;
        pf2 pf2Var = this.rb;
        if (pf2Var != null && (l2 = pf2Var.l2()) != null && (l2.a() || l2.d())) {
            ArrayList arrayList = this.W5.C2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            m2a m2aVar = this.W5.z2;
            if (m2aVar != null && !m2aVar.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || m2() || z2) && ((this.n1 || this.N != null) && (this.N == null || this.rb.J()))) {
                if (this.W5.J2() && (qh7Var = this.N) != null && !qh7Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof wf2) {
                                wf2 wf2Var = (wf2) childAt;
                                qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
                                nh7 currentPosition = wf2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a && (currentPosition.l & x()) != 0 && (currentPosition.l & 1) != 0) {
                                    l2.c = (int) wf2Var.y3;
                                    l2.d = (int) wf2Var.z3;
                                    l2.a0(wf2Var);
                                    if (wf2Var == this) {
                                        return l2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - wf2Var.getLeft(), getTop() - wf2Var.getTop());
                                    boolean L = l2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - wf2Var.getLeft()), -(getTop() - wf2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    vh7 vh7Var = this.W5;
                    if (vh7Var != null && !vh7Var.t1 && (yf2Var = this.v0) != null && yf2Var.g != null && T1(motionEvent) >= this.u0) {
                        l2.r0 = false;
                        l2.t0 = true;
                        l2.v0 = false;
                        qh7 qh7Var2 = this.N;
                        if (qh7Var2 != null && !qh7Var2.i) {
                            i2 = (int) this.y3;
                        } else {
                            float f = 12.0f;
                            if (this.W5.a4()) {
                                int extraTextX2 = getExtraTextX() + an.M(12.0f) + this.V6;
                                if (this.W5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (an.M(14.0f) + (Math.max(this.f8, this.h8) + extraTextX2)) - an.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.I6;
                                int i4 = this.V6;
                                if (z3) {
                                    M2 = an.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.M) {
                                        f = 18.0f;
                                    }
                                    M2 = an.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.Hb.h0)) - an.M(1.33f);
                        int i5 = this.u0;
                        l2.c = (an.M(10.0f) + M3) - this.v0.o;
                        l2.d = an.M(22.0f) + i5;
                    } else {
                        if (z2 && c3()) {
                            if (T1(motionEvent) < this.W5.z2.t() + this.x0) {
                                l2.r0 = false;
                                l2.t0 = false;
                                l2.v0 = true;
                                int i6 = this.r0;
                                int i7 = this.x0;
                                l2.c = i6;
                                l2.d = i7;
                            }
                        }
                        if (m2()) {
                            l2.r0 = false;
                            l2.t0 = false;
                            l2.v0 = false;
                            l2.c = (int) this.y3;
                            l2.d = (int) this.z3;
                        } else {
                            vh7 vh7Var2 = this.W5;
                            if (vh7Var2 != null && !vh7Var2.t1 && this.s2 != null && (!this.y1 ? T1(motionEvent) > this.b2 : T1(motionEvent) < this.x0)) {
                                l2.r0 = true;
                                l2.t0 = false;
                                l2.v0 = false;
                                if (this.W1) {
                                    i = this.s0 - an.M(10.0f);
                                } else {
                                    boolean z4 = this.X1;
                                    int i8 = this.s0;
                                    if (z4) {
                                        M = an.M(1.0f);
                                    } else {
                                        M = an.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = an.M(10.0f) + i + this.d2;
                                int i9 = this.b2;
                                l2.c = M4;
                                l2.d = i9;
                            } else if (z2) {
                                l2.r0 = false;
                                l2.t0 = false;
                                l2.v0 = true;
                                int i10 = this.r0;
                                int i11 = this.x0;
                                l2.c = i10;
                                l2.d = i11;
                            } else {
                                l2.r0 = false;
                                l2.t0 = false;
                                l2.v0 = false;
                                int i12 = this.r0;
                                int i13 = this.x0;
                                l2.c = i12;
                                l2.d = i13;
                            }
                        }
                    }
                    l2.a0(this);
                    return l2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public final void i1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        vh7 vh7Var = this.W5;
        if (vh7Var != null && !vh7Var.C4()) {
            float f3 = this.x0;
            dg2 dg2Var = this.Hb;
            if (dg2Var.o2) {
                float f4 = dg2Var.q2;
                float f5 = dg2Var.N1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (dg2Var.N1 != 1.0f && dg2Var.H0) {
                canvas.save();
                vg7 vg7Var = this.T6;
                if (vg7Var != null) {
                    Rect bounds = vg7Var.getBounds();
                    if (this.W5.a4() && !this.I6 && !this.I) {
                        canvas.clipRect(an.M(4.0f) + bounds.left, an.M(4.0f) + bounds.top, bounds.right - an.M(10.0f), bounds.bottom - an.M(4.0f));
                    } else {
                        canvas.clipRect(an.M(4.0f) + bounds.left, an.M(4.0f) + bounds.top, bounds.right - an.M(4.0f), bounds.bottom - an.M(4.0f));
                    }
                }
                lw7 lw7Var = this.kd;
                if (lw7Var != null && lw7Var.h) {
                    vh7 vh7Var2 = this.W5;
                    h1(this.r0, f, canvas, vh7Var2.C2, vh7Var2.y2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    h1(this.r0, f, canvas, dg2Var.I0, dg2Var.O0, false, 1.0f - dg2Var.N1, true, false, false, false);
                    vh7 vh7Var3 = this.W5;
                    h1(this.r0, f, canvas, vh7Var3.C2, vh7Var3.y2, true, dg2Var.N1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = dg2Var.G1;
            if (z && this.T6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.y1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float z2 = kl4.z(1.0f, dg2Var.N1, this.W5.k6(dg2Var) * i2, f3);
                    float f6 = dg2Var.q2;
                    if (this.y1) {
                        i3 = 1;
                    }
                    f2 = z2;
                    f = f6 - ((this.W5.k6(dg2Var) * i3) * dg2Var.N1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = an.P;
                rectF.set(this.T6.getBounds());
                if (this.W5.a4() && !this.I6 && !this.I) {
                    rectF.left += an.M(4.0f);
                    M = rectF.right - an.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += an.M(4.0f);
                    M = rectF.right - an.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = dg2Var.q2;
                canvas.clipRect(f7, f8, M, this.W5.k6(dg2Var) + f8 + an.M(4.0f));
                vh7 vh7Var4 = this.W5;
                h1(this.r0, f, canvas, vh7Var4.C2, vh7Var4.y2, false, 1.0f - dg2Var.N1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.T6.getBounds());
                if (this.W5.a4() && !this.I6 && !this.I) {
                    rectF.left += an.M(4.0f);
                    M2 = rectF.right - an.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += an.M(4.0f);
                    M2 = rectF.right - an.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.x0, M2, an.M(4.0f) + this.W5.k6(dg2Var) + i);
                vh7 vh7Var5 = this.W5;
                h1(this.r0, f2, canvas, vh7Var5.C2, vh7Var5.y2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            vh7 vh7Var6 = this.W5;
            h1(this.r0, f, canvas, vh7Var6.C2, vh7Var6.y2, true, 1.0f, true, false, false, false);
        }
    }

    public final float i2(float f) {
        float f2;
        float f3;
        if (H2() && this.U9 != null) {
            return getCompactNameTimeY();
        }
        if (G2() && this.U9 != null) {
            return getCompactAfterTextTimeY();
        }
        if (Z3() && this.P1 != 7) {
            return ((getPhotoBottom() + this.z0) - an.M(7.3f)) - this.U9.getHeight();
        }
        int i = this.m7;
        if (!this.I && !this.H) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - an.M(f2)) - this.U9.getHeight()) + f;
        boolean z = this.Xb;
        dg2 dg2Var = this.Hb;
        if (z && !C2()) {
            if (this.M) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.R.i(dg2Var.N1) + an.M(f3));
        }
        qh7 qh7Var = this.N;
        if (qh7Var != null) {
            ph7 ph7Var = qh7Var.m;
            float f4 = M + ph7Var.h;
            if (ph7Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (dg2Var.j0 - dg2Var.k0) + M;
    }

    public final void i4(boolean r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.i4(boolean, boolean, boolean):void");
    }

    @Override
    public void invalidate() {
        vh7 vh7Var;
        if (this.W5 != null) {
            Runnable runnable = this.nd;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.od;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate();
            if (!this.h6) {
                if (this.N != null) {
                    if (this.A4.a <= 0 && this.R.p && ((vh7Var = this.W5) == null || !vh7Var.t1)) {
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
        if (this.N != null) {
            A2();
        }
    }

    @Override
    public final boolean j() {
        qh7 qh7Var = this.N;
        if (qh7Var != null && qh7Var.i) {
            nh7 nh7Var = this.O;
            if (nh7Var != null && (nh7Var.l & 8) != 0) {
                return this.I;
            }
            return true;
        }
        return this.I;
    }

    public final boolean j0(MotionEvent motionEvent) {
        if (this.W5.C4() && this.W5.b1) {
            int x = (int) motionEvent.getX();
            int T1 = (int) T1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.n2 - an.M(6.0f) && f <= this.n2 + this.l2 + an.M(6.0f)) {
                    float f2 = T1;
                    if (f2 >= this.o2 - an.M(2.0f) && f2 <= this.o2 + this.m2 + an.M(2.0f)) {
                        p71 p71Var = this.q2;
                        if (p71Var != null) {
                            p71Var.c(true);
                        }
                        this.p2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p2) {
                pf2 pf2Var = this.rb;
                if (pf2Var != null) {
                    pf2Var.A1();
                }
                p71 p71Var2 = this.q2;
                if (p71Var2 != null) {
                    p71Var2.c(false);
                }
                playSoundEffect(0);
                this.p2 = false;
            }
        }
        return false;
    }

    public final void j1(android.graphics.Canvas r59, float r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.j1(android.graphics.Canvas, float):void");
    }

    public final int j2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i2 < arrayList.size()) {
                q9c q9cVar = ((uf2) arrayList.get(i2)).t;
                if (q9cVar != null && q9cVar.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void j4() {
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
        vh7 vh7Var = this.W5;
        int i9 = vh7Var.D;
        float f5 = 0.0f;
        dg2 dg2Var = this.Hb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.P1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.V1) {
                int i11 = this.V6;
                if (!vh7Var.a4()) {
                    f7 = 17.0f;
                }
                this.y3 = an.M(f7) + i11 + this.x3;
                int i12 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - an.M(f6)) - this.Z1) - an.M(17.0f);
                if (this.F7 && this.Z8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.z3 = an.V1(M, an.M(9.0f) + this.tb, m3());
            } else {
                if (this.Xb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.W5.a4()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.y3 = an.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.V6;
                    if (!vh7Var.a4() && !this.I6 && !this.M) {
                        f7 = 17.0f;
                    }
                    this.y3 = an.M(f7) + i13 + this.x3;
                }
                int i14 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M3 = i14 - an.M(f6);
                if (this.F7 && this.Z8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                km9 km9Var = this.R;
                if (!km9Var.p) {
                    i6 = km9Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.z3 = an.V1(M, an.M(9.0f) + this.tb, m3());
            }
        } else {
            if (dg2Var.g0) {
                f2 = dg2Var.n0;
                f3 = dg2Var.o0;
                f = dg2Var.q0;
            } else {
                kf2 kf2Var = this.X0;
                float f8 = kf2Var.O0;
                float f9 = kf2Var.P0;
                f = kf2Var.R0;
                f2 = f8;
                f3 = f9;
            }
            this.y3 = f2 + an.M(5.0f) + this.x3;
            if (C2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (B2()) {
                    f4 = this.ye;
                } else if (this.N != null && this.O != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.y3 = compactLeft - f4;
            }
            M = f3 + f + an.M(6.0f);
            float M4 = f + an.M(6.0f);
            th7 th7Var = this.s3;
            if (th7Var == null) {
                i = 0;
            } else {
                i = -th7Var.b();
            }
            this.z3 = an.V1(M4, i - an.M(4.0f), m3()) + f3;
            z = false;
        }
        this.y3 += getExtraTextX();
        vh7 vh7Var2 = this.W5;
        if (vh7Var2 != null && (i2 = vh7Var2.D) != 0 && i2 != 24 && !vh7Var2.H3() && !this.W5.C4()) {
            if (z && p2()) {
                this.z3 -= (1.0f - m3()) * (an.M(16.0f) + this.v0.r);
            }
            if (z) {
                yf2 yf2Var = this.v0;
                if (yf2Var != null) {
                    i4 = yf2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = an.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            th7 th7Var2 = this.s3;
            if (th7Var2 != null) {
                i10 = an.M(4.0f) + th7Var2.c(dg2Var);
            }
            this.u0 = (int) ((f10 + an.Y1(m3(), i10, an.M(6.0f))) - dg2Var.k0);
        }
        vh7 vh7Var3 = this.W5;
        if (vh7Var3 != null && vh7Var3.D == 17) {
            float f11 = this.z3;
            cg2 cg2Var = this.A2;
            if (cg2Var != null) {
                f5 = cg2Var.q;
            }
            this.z3 = f11 + f5;
        }
    }

    public final boolean k0(MotionEvent motionEvent) {
        cf2 cf2Var;
        e4a e4aVar;
        if (this.O4 && ((!this.Yb || getVideoTranscriptionProgress() > 0.0f || this.W2) && (cf2Var = this.P4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float T1 = T1(motionEvent);
            if (action != 1 && action != 3) {
                if (cf2Var.v.contains((int) x, (int) T1)) {
                    if (action == 0) {
                        cf2Var.A = true;
                    }
                    if (cf2Var.A && (e4aVar = cf2Var.q) != null) {
                        e4aVar.setHotspot(x, T1);
                        cf2Var.q.setState(v6e.P);
                        cf2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (cf2Var.A && action == 1) {
                cf2Var.t();
                return true;
            } else {
                cf2Var.A = false;
            }
        }
        return false;
    }

    public final void k1(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.k1(android.graphics.Canvas):void");
    }

    public final int k2(int i) {
        if (C2() && this.P1 == 3 && getMeasuredWidth() != 0) {
            return an.M(77.0f) + (getCompactRight() - i);
        }
        return Integer.MAX_VALUE;
    }

    public q8b k3() {
        return q8b.e(this);
    }

    @Override
    public final boolean l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.l():boolean");
    }

    public final boolean l0(MotionEvent motionEvent) {
        boolean z;
        vh7 vh7Var;
        TLRPC.Message message;
        boolean z2 = this.Vd;
        p71 p71Var = this.de;
        if (z2 && this.s3 != null) {
            RectF rectF = this.Wd;
            if (!rectF.isEmpty() && this.W5 != null && !this.q1 && !d4()) {
                float x = motionEvent.getX();
                float T1 = T1(motionEvent);
                if (x >= rectF.left - an.M(6.0f) && x <= rectF.right + an.M(6.0f) && T1 >= rectF.top - an.M(8.0f) && T1 <= rectF.bottom + an.M(8.0f)) {
                    z = true;
                } else {
                    z = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (z) {
                        this.Xd = true;
                        p71Var.c(true);
                        return true;
                    }
                } else if (this.Xd) {
                    if (motionEvent.getAction() == 2) {
                        if (!z) {
                            this.Xd = false;
                            p71Var.c(false);
                            return true;
                        }
                    } else {
                        this.Xd = false;
                        p71Var.c(false);
                        if (motionEvent.getAction() == 1 && z && (message = (vh7Var = this.W5).k) != null) {
                            message.voiceTranscriptionExpanded = true;
                            int i = this.g6;
                            at7.b0(i).i2(vh7.E0(vh7Var.k), vh7Var.i1(), vh7Var.k);
                            e38 f = e38.f(i);
                            Boolean bool = Boolean.TRUE;
                            f.k(e38.C1, vh7Var, null, null, bool, bool);
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        if (this.Xd) {
            this.Xd = false;
            p71Var.c(false);
        }
        return false;
    }

    public void l1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.l1(android.graphics.Canvas):void");
    }

    public final boolean l2() {
        if (!this.r9) {
            if (!this.t9 || !C2()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void l3(vh7 vh7Var) {
        long j;
        TLRPC.User b2;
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
        qlc qlcVar;
        TLRPC.Message message;
        boolean z4;
        qh7 qh7Var;
        TLRPC.Chat O0;
        vh7 primaryMessageObject = getPrimaryMessageObject();
        long d1 = vh7Var.d1();
        boolean z5 = vh7Var.r1;
        int i4 = this.g6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User b22 = kq7.w1(vh7Var.K1).b2(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (b22 == null) {
                    replace = null;
                } else {
                    replace = zfe.r(b22);
                }
            } else {
                TLRPC.Message message2 = vh7Var.k;
                if (message2.post_author != null) {
                    if (this.q6 && vh7Var.d1() == vh7.E0(vh7Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = vh7Var.k.post_author.replace("\n", "");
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
                                replace = qo6.M0(2131748862, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", qo6.D0().B0().format(date), qo6.D0().o0().format(date));
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + qo6.M0(2131748862, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!vh7Var.a4() && d1 > 0 && vh7Var.k.post && (b2 = kq7.w1(i4).b2(Long.valueOf(d1))) != null) {
                        replace = b03.m(0, b2.first_name, b2.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (vh7.E0(vh7Var.k) < j && (O0 = kq7.w1(i4).O0(Long.valueOf(-vh7.E0(vh7Var.k)))) != null && O0.signature_profiles && (vh7Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.W5.B3()) {
            kq7.w1(i4).b2(Long.valueOf(d1));
        }
        boolean G2 = vh7Var.G2();
        if (!vh7Var.r1 && !vh7Var.k.edit_hide) {
            if (this.O != null && (qh7Var = this.N) != null && !qh7Var.d.isEmpty()) {
                this.Ib = false;
                G2 = ((vh7) this.N.d.get(0)).G2();
                if (!((vh7) this.N.d.get(0)).k.edit_hide) {
                    int size = this.N.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        vh7 vh7Var2 = (vh7) this.N.d.get(i6);
                        if ((vh7Var2.k.flags & 32768) != 0 || vh7Var2.k3()) {
                            this.Ib = true;
                            break;
                        }
                    }
                }
            } else {
                if ((vh7Var.k.flags & 32768) == 0 && !vh7Var.k3()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.Ib = z4;
            }
        } else {
            this.Ib = false;
        }
        vh7 vh7Var3 = this.W5;
        boolean z6 = this.Ib;
        qh7 qh7Var2 = this.N;
        if (qh7Var2 != null) {
            ArrayList arrayList = qh7Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                vh7 vh7Var4 = (vh7) arrayList.get(i7);
                if (vh7Var4 != null && (message = vh7Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = vh7Var.k.edit_date;
        }
        String e4 = e4(vh7Var3, vh7Var, z6, i);
        if (this.W5.k.video_processing_pending) {
            e4 = qo6.a0(null, null, 2131745408, e4);
        }
        if (replace != null) {
            TLRPC.Message message3 = vh7Var.k;
            if (message3.via_business_bot_id != j) {
                this.Z9 = kl4.q(e4, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.Z9 = w50.i(" ", e4);
                } else {
                    this.Z9 = w50.i(", ", e4);
                }
            }
        } else {
            this.Z9 = e4;
        }
        TLRPC.MessageMedia r1 = vh7.r1(this.W5.k);
        if ((r1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) r1).game_outcome != null) {
            TLRPC.MessageMedia r12 = vh7.r1(this.W5.k);
            if ((r12 instanceof TLRPC.TL_messageMediaDice) && (qlcVar = ((TLRPC.TL_messageMediaDice) r12).game_outcome) != null) {
                j5 = qlcVar.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", wib.S0(j5), "  ", this.Z9);
            this.Z9 = concat;
            f = -0.33f;
            this.Z9 = wib.a1(concat, 0.55f, an.M(-0.33f), 1.05f);
        } else {
            f = -0.33f;
        }
        if (vh7.E0(this.W5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            this.Z9 = TextUtils.concat("⭐️", an.p0((int) j2, 0), "  ", this.Z9);
            hr2[] hr2VarArr = new hr2[1];
            boolean D2 = D2();
            CharSequence charSequence2 = this.Z9;
            if (D2) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            this.Z9 = wib.g1(false, charSequence2, 0.8f, hr2VarArr, f2, an.M(f) - (D2 ? 1 : 0), 0.94f);
            if (hr2VarArr[0] != null && D2() && !J2()) {
                hr2VarArr[0].x = 0.9f;
            }
        }
        TLRPC.Message message4 = this.W5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.Z9 = TextUtils.concat(qo6.M0(2131748133, null), ", ", this.Z9);
            } else if (i3 == 15724800) {
                this.Z9 = TextUtils.concat(qo6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.Z9);
            } else if (i3 == 7862400) {
                this.Z9 = TextUtils.concat(qo6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.Z9);
            } else if (i3 == 2592000) {
                this.Z9 = TextUtils.concat(qo6.M0(2131748149, null), ", ", this.Z9);
            } else if (i3 == 1209600) {
                this.Z9 = TextUtils.concat(qo6.M0(2131748165, null), ", ", this.Z9);
            } else if (i3 == 604800) {
                this.Z9 = TextUtils.concat(qo6.M0(2131748134, null), ", ", this.Z9);
            } else if (i3 == 86400) {
                this.Z9 = TextUtils.concat(qo6.M0(2131748164, null), ", ", this.Z9);
            } else {
                this.Z9 = TextUtils.concat(qo6.a0(null, null, 2131748135, Integer.valueOf(i3)), ", ", this.Z9);
            }
        }
        TextPaint textPaint = ord.N2;
        CharSequence charSequence3 = this.Z9;
        if (charSequence3 == null) {
            length = 0;
        } else {
            length = charSequence3.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence3, 0, length));
        this.V9 = ceil;
        this.W9 = ceil;
        vh7 vh7Var5 = this.W5;
        if ((vh7Var5.r1 && vh7Var5.k.date == 2147483646) || vh7Var5.w1) {
            this.V9 = ceil - an.M(8.0f);
        }
        pf2 pf2Var = this.rb;
        if (pf2Var != null && pf2Var.O() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = vh7Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.Ea = qo6.S(null, Math.max(1, message5.views));
            this.Da = (int) Math.ceil(ord.N2.measureText(S2));
            this.V9 = (int) (this.Da + (((ord.N2.getTextSize() - an.M(2.0f)) * ord.G3.getIntrinsicWidth()) / ord.G3.getIntrinsicHeight()) + an.M(10.0f) + this.V9);
        }
        if (vh7Var.D == 20) {
            qo6 D0 = qo6.D0();
            TLRPC.MessageMedia messageMedia = vh7Var.k.media;
            String a0 = qo6.a0(null, null, 2131746976, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.ya = a0;
            this.xa = (int) Math.ceil(ord.p2.measureText(a0));
        }
        if (this.l6 && this.q6 && ((!this.u6 || this.s6) && G2 && !C2())) {
            this.Ha = qo6.S(null, getRepliesCount());
            this.Ga = (int) Math.ceil(ord.N2.measureText(S));
            this.V9 = (int) (this.Ga + (((ord.N2.getTextSize() - an.M(2.0f)) * ord.K3.getIntrinsicWidth()) / ord.K3.getIntrinsicHeight()) + an.M(10.0f) + this.V9);
        } else {
            this.Ha = null;
        }
        if (this.w6) {
            this.V9 = de9.v(3.0f, ord.O3.getIntrinsicWidth(), this.V9);
        }
        if (vh7Var.r1) {
            if (vh7Var.y4()) {
                this.V9 = an.M(18.0f) + this.V9;
            } else if (vh7Var.z4() && vh7Var.k.peer_id.channel_id != j && !vh7Var.L4()) {
                this.V9 = an.M(18.0f) + this.V9;
            }
        }
        if (this.W5.c6()) {
            this.R.getClass();
        }
        TLRPC.TL_availableEffect effect = getEffect();
        long j6 = this.m0;
        if (effect != null) {
            j3 = effect.id;
        } else {
            j3 = j;
        }
        if (j6 != j3) {
            if (this.p0 == null) {
                pf2 pf2Var2 = this.rb;
                if (pf2Var2 != null && pf2Var2.i()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.p0 = new nn(an.M(14.0f), 23, this, z3);
            }
            if (this.n0 == this.W5.i1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.p0.g(p24.g(effect.emoticon), z2);
                } else if ((effect.flags & 1) != 0) {
                    this.p0.j(effect.static_icon_id, z2);
                }
            } else {
                this.p0.g(null, z2);
            }
            if (effect != null) {
                j4 = effect.id;
            } else {
                j4 = j;
            }
            this.m0 = j4;
            this.n0 = this.W5.i1();
        }
        if (this.m0 != j && !this.W5.w1) {
            this.V9 = an.M(18.0f) + this.V9;
        }
        if (replace != null) {
            int i8 = this.d7;
            if (i8 == 0) {
                i8 = an.M(1000.0f);
                this.d7 = i8;
            }
            int i9 = i8 - this.V9;
            if (C2() && (i9 = Math.min(i9, Math.min(an.M(72.0f), (getCompactContentWidth() - this.V9) - an.M(160.0f)))) < an.M(40.0f)) {
                int indexOf = TextUtils.indexOf(this.Z9, w50.i(", ", e4));
                if (indexOf >= 0) {
                    int ceil2 = (int) Math.ceil(ord.N2.measureText(", "));
                    this.Z9 = new SpannableStringBuilder(this.Z9).delete(indexOf, indexOf + 2);
                    this.W9 -= ceil2;
                    this.V9 -= ceil2;
                }
                i9 = 0;
            }
            if (vh7Var.a4()) {
                if (vh7Var.D == 5) {
                    M = an.M(20.0f);
                } else {
                    M = an.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = p24.m(replace, ord.N2.getFontMetricsInt(), false, null, 0);
            int ceil3 = (int) Math.ceil(ord.N2.measureText(m, 0, m.length()));
            this.Y9 = Math.min(ceil3, i9);
            if (ceil3 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, ord.N2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil3;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (vh7Var.k.via_business_bot_id != j) {
                spannableStringBuilder.append(this.Z9);
                spannableStringBuilder.append(charSequence);
            } else {
                spannableStringBuilder.append(charSequence);
                spannableStringBuilder.append(this.Z9);
            }
            this.Z9 = spannableStringBuilder;
            this.W9 += i2;
            this.V9 += i2;
            return;
        }
        this.Y9 = 0;
    }

    public final void l4() {
        TLRPC.Chat chat;
        if (this.W5 != null) {
            int i = this.g6;
            kq7 w1 = kq7.w1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.W5.k.fwd_from;
            long e = mfe.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (vh7.E0(this.W5.k) == e || vh7.E0(this.W5.k) == 1271266957)) {
                this.Ja = kq7.w1(i).O0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (vh7.E0(this.W5.k) == 489000) {
                    long n = dm3.n(messageFwdHeader.from_id);
                    if (n >= 0) {
                        this.Ia = w1.b2(Long.valueOf(n));
                        return;
                    } else {
                        this.Ja = w1.O0(Long.valueOf(-n));
                        return;
                    }
                }
                TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                if (peer != null) {
                    long j = peer.user_id;
                    if (j != 0) {
                        if (!this.n6) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 instanceof TLRPC.TL_peerUser) {
                                this.Ia = w1.b2(Long.valueOf(peer2.user_id));
                                return;
                            }
                        }
                        this.Ia = w1.b2(Long.valueOf(j));
                        return;
                    } else if (peer.channel_id != 0) {
                        if (this.W5.v4()) {
                            TLRPC.Peer peer3 = messageFwdHeader.from_id;
                            if (peer3 instanceof TLRPC.TL_peerUser) {
                                this.Ia = w1.b2(Long.valueOf(peer3.user_id));
                                return;
                            }
                        }
                        this.Ja = w1.O0(Long.valueOf(messageFwdHeader.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = peer.chat_id;
                        if (j2 != 0) {
                            TLRPC.Peer peer4 = messageFwdHeader.from_id;
                            if (peer4 instanceof TLRPC.TL_peerUser) {
                                this.Ia = w1.b2(Long.valueOf(peer4.user_id));
                                return;
                            } else {
                                this.Ja = w1.O0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || vh7.E0(this.W5.k) == e)) {
                    this.Ia = w1.b2(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || vh7.E0(this.W5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.Ia = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || vh7.E0(this.W5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.Ia = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long E0 = vh7.E0(this.W5.k);
                long d1 = this.W5.d1();
                TLRPC.Chat chat2 = null;
                if (dm3.y(d1)) {
                    chat = w1.O0(Long.valueOf(-d1));
                } else {
                    chat = null;
                }
                if (dm3.y(E0)) {
                    chat2 = w1.O0(Long.valueOf(-E0));
                }
                if (dm3.B(vh7.E0(this.W5.k))) {
                    if (this.W5.a4()) {
                        this.Ia = mfe.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat c1 = w1.c1(Integer.valueOf((int) (vh7.E0(this.W5.k) & 4294967295L)));
                    if (c1 != null) {
                        this.Ia = w1.b2(Long.valueOf(c1.user_id));
                    }
                } else if (dm3.D(d1) && (!this.W5.k.post || (chat != null && chat.signature_profiles))) {
                    this.Ia = w1.b2(Long.valueOf(d1));
                } else if (this.W5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.Ja = chat2;
                } else if (dm3.y(d1)) {
                    this.Ja = chat;
                } else {
                    TLRPC.Message message = this.W5.k;
                    if (message.post) {
                        this.Ja = w1.O0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
    }

    public final boolean m0() {
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.D == 17) {
            TLRPC.MessageMedia r1 = vh7.r1(vh7Var.k);
            if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) r1).results.has_unread_votes;
            }
        }
        return false;
    }

    public final void m1(Canvas canvas, RectF rectF) {
        float f;
        this.H4.rewind();
        this.H4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.H4);
        kf2 kf2Var = this.X0;
        float alpha = kf2Var.getAlpha();
        if (this.W5.r4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        kf2Var.setAlpha(f * alpha);
        kf2Var.g(canvas);
        kf2Var.setAlpha(alpha);
        canvas.restore();
        Paint h2 = h2("paintChatTimeBackground");
        int alpha2 = h2.getAlpha();
        h2.setAlpha((int) (alpha2 * this.r4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, h2);
        h2.setAlpha(alpha2);
    }

    public final boolean m2() {
        if (this.s3 != null) {
            return true;
        }
        return false;
    }

    public final float m3() {
        dg2 dg2Var = this.Hb;
        boolean z = dg2Var.I1;
        boolean z2 = this.z1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return an.V1(f2, f, dg2Var.N1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public final void m4() {
        Window window;
        if (this.Mb == null) {
            Activity X = an.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                x94 x94Var = new x94(window, new hf2(this));
                this.Mb = x94Var;
                if (this.R0) {
                    x94Var.a();
                }
            }
        }
        x94 x94Var2 = this.Mb;
        if (x94Var2 != null) {
            x94Var2.j();
        }
    }

    @Override
    public final void n(long j, long j2) {
        float min;
        int i;
        TLRPC.Message message;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.W5.H0 = j;
        RadialProgress2 radialProgress2 = this.T0;
        radialProgress2.n(true, min);
        if (j == j2 && ((this.O != null || ((message = this.W5.k) != null && message.paid_message_stars > 0)) && wpa.B(this.g6).I(this.W5.i1()) && ((i = this.U3) == 1 || (i == 4 && this.P1 == 5)))) {
            this.V0 = true;
            getIconForCurrentState();
            radialProgress2.setIcon(6, false, true);
        }
        long j3 = this.D1;
        if (j3 > 0 && Math.abs(j3 - j2) > 1048576) {
            this.D1 = j2;
        }
        z0(j, j2);
    }

    public final boolean n0(float f, int i) {
        km9 km9Var = this.R;
        if (!km9Var.H) {
            return false;
        }
        float y = getY() + km9Var.c;
        if (y <= f || (y + km9Var.m) - an.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public boolean n1(Canvas canvas) {
        hf2 hf2Var;
        vh7 vh7Var;
        int i;
        fo l;
        int i2;
        boolean z;
        fo l2;
        File file;
        g6a r4 = r4();
        if (r4 != null) {
            hf2Var = this.ha;
        } else {
            hf2Var = null;
        }
        kf2 kf2Var = this.X0;
        kf2Var.H1 = hf2Var;
        if (r4 != null && (l2 = kf2Var.l()) != null && (file = l2.K) != null) {
            f7a.b(this.W5.I0().id, file, new ef2(this, (byte) 6));
        }
        vh7 vh7Var2 = this.W5;
        boolean z2 = false;
        if (vh7Var2 != null && vh7Var2.P3() && (l = kf2Var.l()) != null && (i2 = l.d[4]) > 0) {
            float l3 = 1.0f - Utilities.l(((i2 - 90) - l.o()) / 500.0f);
            if (l3 > 0.0f) {
                if (l3 < 1.0f) {
                    z = kf2Var.g(canvas);
                } else {
                    z = true;
                }
                kf2Var.X0 = true;
                float alpha = kf2Var.getAlpha();
                kf2Var.setAlpha(l3 * alpha);
                kf2Var.g(canvas);
                kf2Var.setAlpha(alpha);
                kf2Var.X0 = false;
                return z;
            }
        }
        boolean g = kf2Var.g(canvas);
        if (this.P1 == 4 && this.N5 && (vh7Var = this.W5) != null && vh7.X4(vh7Var.k) && !this.Xb && !vh7.F3(this.W5.k) && !this.W5.P3() && !this.W5.A5() && !PhotoViewer.O0(this.W5)) {
            fo l4 = kf2Var.l();
            if (l4 != null) {
                CharSequence charSequence = this.W5.z;
                if (charSequence != null && charSequence.length() > 0) {
                    z2 = true;
                }
                vh7 vh7Var3 = this.W5;
                if (z2) {
                    i = 10;
                } else {
                    i = 30;
                }
                nb2.a(this, canvas, this.g6, vh7Var3, l4, kf2Var, i);
                return g;
            }
            nb2.e(this);
            return g;
        }
        nb2.e(this);
        return g;
    }

    public final boolean n2() {
        if (C2() && this.W5.x2()) {
            return true;
        }
        return false;
    }

    public final boolean n3(int i) {
        if ((this.P6 & i) != 0) {
            return true;
        }
        return false;
    }

    public final void n4(vh7 vh7Var) {
        boolean z;
        boolean z2;
        String D;
        int i = 0;
        this.J8 = false;
        if (vh7Var.D == 9 && this.P1 == 1 && !this.R1 && this.N == null && this.O == null) {
            TLRPC.Document I0 = vh7Var.I0();
            int i2 = this.g6;
            kv3 kv3Var = qv8.a;
            if (!kq7.w1(i2).r4.M0.f && I0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(I0.mime_type) || ((D = hk4.D(I0)) != null && D.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = I0.size;
                    if (j > 0 && j <= 2097152 && !qv8.c.containsKey(Long.valueOf(I0.id))) {
                        if (this.I8 == null) {
                            this.I8 = new ov8();
                        }
                        this.P8 = this.j7 - an.M(11.0f);
                        lv8 lv8Var = (lv8) qv8.b.get(Long.valueOf(I0.id));
                        if (lv8Var != null) {
                            try {
                                this.N8 = this.I8.f(lv8Var, this.P8);
                                z = true;
                            } catch (Throwable th) {
                                mk4.g(th, true);
                                long j2 = I0.id;
                                qv8.b.remove(Long.valueOf(j2));
                                qv8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.P8;
                            Paint paint = ov8.B;
                            this.N8 = Math.round((i3 * 7.0f) / 5.0f);
                            qv8.b(this.g6, vh7Var, new ce2(this, vh7Var, (byte) 5));
                            z = false;
                        }
                        this.L8 = z;
                        if (this.tb == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.K8 = z2;
                        if (!z2) {
                            i = an.M(6.0f);
                        }
                        this.tb += this.N8 + i;
                        this.J8 = true;
                    }
                }
            }
        }
    }

    public final int o0() {
        return hk4.I(this.g6).n(getFilename());
    }

    public final void o1(Canvas canvas) {
        if (this.J8 && this.I8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                p1(canvas);
            } catch (Throwable th) {
                mk4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.J8 = false;
                long j = this.W5.I0().id;
                qv8.b.remove(Long.valueOf(j));
                qv8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.rb != null) {
                    an.h3(new ef2(this, (byte) 9));
                }
            }
        }
    }

    public final boolean o2() {
        if (C2()) {
            vh7 vh7Var = this.W5;
            if (vh7Var.D != 27 && !vh7Var.C4() && !n2()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o3() {
        vh7 vh7Var;
        if (!C2()) {
            if (!this.l6 || this.o6 || ((this.N6 && !this.r6) || (vh7Var = this.W5) == null || vh7Var.a4() || !this.W5.y5())) {
                vh7 vh7Var2 = this.W5;
                if (vh7Var2 == null || vh7.E0(vh7Var2.k) != 489000) {
                    vh7 vh7Var3 = this.W5;
                    if (vh7Var3 != null) {
                        if (vh7Var3.m2 || vh7Var3.k.guestchat_via_from != null) {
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

    public final void o4() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        iy8 iy8Var;
        iy8 iy8Var2;
        vh7 vh7Var = this.W5;
        if (vh7Var != null) {
            nf2 nf2Var = this.oc;
            if (nf2Var != null && nf2Var.rewindCount != 0 && nf2Var.rewindByBackSeek) {
                vh7Var.b0 = nf2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.W5.e4()) {
                cg2 cg2Var = this.A2;
                if (cg2Var != null && (iy8Var2 = cg2Var.m) != null) {
                    iy8Var2.m(true);
                }
                cg2 cg2Var2 = this.A2;
                if (cg2Var2 != null && (iy8Var = cg2Var2.n) != null) {
                    iy8Var.m(true);
                }
            }
            byte b = this.P1;
            lf2 lf2Var = this.J4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (lf2Var != null) {
                    lf2Var.a();
                }
                if (this.D3 != null) {
                    if (!PhotoViewer.O0(this.W5)) {
                        if (MediaController.x().z0 == this.W5) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                fo l = this.X0.l();
                if (l != null) {
                    vh7 vh7Var2 = this.W5;
                    int i2 = l.d[4] / 1000;
                    vh7Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = vh7Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !vh7Var2.A5() && vh7.X4(this.W5.k) && l.s()) {
                        this.rb.e0(this.W5);
                    }
                } else {
                    d3 = 0.0d;
                }
                if (d3 == 0.0d) {
                    d3 = this.W5.P0();
                }
                if (MediaController.x().H(this.W5)) {
                    d3 -= this.W5.b0 * d3;
                } else if (l != null) {
                    if (d3 != 0.0d) {
                        d3 = Math.max(0.0d, d3 - (l.o() / 1000));
                    }
                    if (this.rb != null && l.o() >= 3000) {
                        this.rb.q0();
                    }
                }
                if (this.S4 != d3) {
                    String h0 = an.h0((int) d3, false, false);
                    this.I3 = (int) Math.ceil(ord.w2.measureText(h0));
                    this.D3 = new StaticLayout(h0, ord.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.S4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Xb;
            yga ygaVar = this.K4;
            if (z3) {
                if (this.I4) {
                    if (!ygaVar.f) {
                        ygaVar.g(true, this.W5.b0);
                    }
                } else {
                    if (!lf2Var.e) {
                        lf2Var.g(this.W5.b0);
                        lf2Var.q = this.W5.g0;
                    }
                    lf2Var.a();
                }
                TLRPC.Document I0 = this.W5.I0();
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
                long j = this.Zc;
                if (j >= 0) {
                    d2 = j;
                } else if (MediaController.x().H(this.W5)) {
                    d2 = Math.max(0.0d, d2 - this.W5.i0);
                }
                if (this.S4 != d2) {
                    this.S4 = d2;
                    String h02 = an.h0((int) d2, true, false);
                    this.T4 = (int) Math.ceil(ord.N2.measureText(h02));
                    this.R4 = new StaticLayout(h02, ord.N2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                float f = this.W5.b0;
                if (f != 0.0f) {
                    this.jc = f;
                    if (f > 0.9f) {
                        this.jc = 1.0f;
                    }
                }
                invalidate();
            } else if (this.Q1 != null) {
                if (this.I4) {
                    if (!ygaVar.f) {
                        ygaVar.g(true, this.W5.b0);
                    }
                    z = true;
                } else {
                    if (!lf2Var.e) {
                        lf2Var.g(this.W5.b0);
                        lf2Var.q = this.W5.g0;
                    }
                    lf2Var.i(this.W5);
                    z = false;
                }
                byte b2 = this.P1;
                if (b2 == 5) {
                    z = true;
                }
                if (b2 == 3) {
                    long j2 = this.Zc;
                    if (j2 >= 0) {
                        d = j2;
                    } else if (!MediaController.x().H(this.W5)) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= this.Q1.attributes.size()) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute2 = this.Q1.attributes.get(i4);
                            if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                                d4 = documentAttribute2.duration;
                                break;
                            }
                            i4++;
                        }
                        d = d4;
                    } else {
                        d = this.W5.i0;
                    }
                    if (this.S4 != d) {
                        this.S4 = d;
                        String h03 = an.h0((int) d, true, false);
                        this.T4 = (int) Math.ceil(ord.H2.measureText(h03));
                        this.R4 = new StaticLayout(h03, ord.H2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double P0 = this.W5.P0();
                    if (MediaController.x().H(this.W5)) {
                        i = this.W5.i0;
                    }
                    double d5 = i;
                    if (this.S4 != d5) {
                        this.S4 = d5;
                        this.R4 = new StaticLayout(an.l0(i, (int) P0), ord.H2, (int) Math.ceil(ord.H2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
    public final void onAttachedToWindow() {
        wf2 wf2Var;
        float f;
        Integer num;
        float f2;
        iy8 iy8Var;
        iy8 iy8Var2;
        af0 af0Var;
        super.onAttachedToWindow();
        t5f t5fVar = this.hd;
        if (t5fVar != null) {
            t5fVar.a();
            this.hd = null;
        }
        t5f t5fVar2 = new t5f(e38.f(this.g6), this);
        t5fVar2.b(e38.G0);
        t5fVar2.c(e38.o1);
        t5fVar2.c(e38.n1);
        t5fVar2.c(e38.r4);
        t5fVar2.c(e38.Z2);
        this.hd = t5fVar2;
        vh7 vh7Var = this.W5;
        if (vh7Var != null) {
            vh7Var.k1 = false;
            m2a m2aVar = vh7Var.z2;
            if (m2aVar != null) {
                m2aVar.b(this);
            }
        }
        m2a m2aVar2 = this.Hb.M0;
        if (m2aVar2 != null) {
            m2aVar2.b(this);
        }
        bg2 bg2Var = this.o3;
        if (bg2Var != null && (af0Var = bg2Var.b) != null) {
            af0Var.e();
        }
        cg2 cg2Var = this.A2;
        if (cg2Var != null && (iy8Var2 = cg2Var.m) != null) {
            iy8Var2.a();
        }
        cg2 cg2Var2 = this.A2;
        if (cg2Var2 != null && (iy8Var = cg2Var2.n) != null) {
            iy8Var.a();
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((uf2) obj).a();
        }
        vh7 vh7Var2 = this.X5;
        if (vh7Var2 != null) {
            vh7Var2.k1 = false;
            wf2Var = this;
            wf2Var.L3(vh7Var2, this.Y5, this.a6, this.Z5, this.b6, this.c6);
            wf2Var.X5 = null;
            wf2Var.Y5 = null;
        } else {
            wf2Var = this;
        }
        CheckBoxBase checkBoxBase = wf2Var.p1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = wf2Var.o1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        f2e f2eVar = wf2Var.i0;
        if (f2eVar != null) {
            f2eVar.a();
        }
        CheckBoxBase checkBoxBase3 = wf2Var.X7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (wf2Var.n7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = wf2Var.n7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        wf2Var.R0 = true;
        float f3 = 0.0f;
        wf2Var.le = 0.0f;
        wf2Var.ke = 0.0f;
        wf2Var.u1 = 0;
        wf2Var.w4();
        kf2 kf2Var = wf2Var.I7;
        kf2Var.o0((View) wf2Var.getParent());
        kf2Var.H();
        qf2 qf2Var = wf2Var.Oc;
        if (qf2Var != null) {
            qf2Var.b.H();
        }
        qf2 qf2Var2 = wf2Var.Pc;
        if (qf2Var2 != null) {
            qf2Var2.b.H();
        }
        wf2Var.J();
        vh7 vh7Var3 = wf2Var.W5;
        if (vh7Var3 != null) {
            wf2Var.setAvatar(vh7Var3);
        }
        byte b = wf2Var.P1;
        if (b == 4 && wf2Var.N5) {
            boolean H = MediaController.x().H(wf2Var.W5);
            wf2Var.I1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            wf2Var.K1 = f2;
            wf2Var.J1 = (byte) 0;
        } else {
            wf2Var.I1 = false;
            wf2Var.K1 = 0.0f;
            if ((b == 4 || b == 2) && wf2Var.E1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            wf2Var.H1 = f;
        }
        if (wf2Var.getDelegate() != null && wf2Var.getDelegate().l2() != null) {
            rpd l2 = wf2Var.getDelegate().l2();
            l2.getClass();
            if (wf2Var.getMessageObject() != null && wf2Var.getMessageObject().i1() == l2.w) {
                l2.W = wf2Var;
            }
        }
        if (wf2Var.P1 == 5) {
            boolean H2 = MediaController.x().H(wf2Var.W5);
            df2 I1 = wf2Var.I1();
            if (H2) {
                f3 = 1.0f;
            }
            I1.h = f3;
        }
        km9 km9Var = wf2Var.R;
        ArrayList arrayList2 = km9Var.s;
        km9Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((hm9) arrayList2.get(i3)).a();
        }
        x94 x94Var = wf2Var.Mb;
        if (x94Var != null) {
            x94Var.a();
        }
        jp5 jp5Var = wf2Var.d6;
        if (jp5Var != null) {
            ArrayList arrayList3 = jp5Var.c;
            if (!jp5Var.C) {
                jp5Var.C = true;
                q8b q8bVar = jp5Var.l;
                if (q8bVar != null) {
                    q8bVar.b(jp5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    ip5 ip5Var = (ip5) arrayList3.get(i4);
                    if (!ip5Var.R) {
                        ip5Var.R = true;
                        ip5Var.f.H();
                    }
                }
            }
        }
        wf2Var.m4();
        vh7 vh7Var4 = wf2Var.W5;
        if (vh7Var4 != null && vh7Var4.D == 20 && wf2Var.wa != null) {
            wf2Var.invalidate();
        }
        nn nnVar = wf2Var.Pa;
        if (nnVar != null) {
            nnVar.a();
        }
        nn nnVar2 = wf2Var.Qa;
        if (nnVar2 != null) {
            nnVar2.a();
        }
        q8b q8bVar2 = wf2Var.pa;
        if (q8bVar2 != null) {
            if (q8bVar2.i) {
                q8b k3 = wf2Var.k3();
                wf2Var.pa = k3;
                Integer num2 = wf2Var.qa;
                if (num2 != null) {
                    k3.k.put(wf2Var, num2);
                }
            } else {
                q8bVar2.a(wf2Var);
            }
        } else {
            vh7 vh7Var5 = wf2Var.W5;
            if (vh7Var5 != null && vh7Var5.C2()) {
                q8b k32 = wf2Var.k3();
                wf2Var.pa = k32;
                if (k32 != null && (num = wf2Var.qa) != null) {
                    k32.k.put(wf2Var, num);
                }
            }
        }
        mm1 mm1Var = wf2Var.s;
        if (mm1Var != null) {
            ArrayList arrayList4 = mm1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((lm1) arrayList4.get(i5)).a();
            }
        }
        bnb bnbVar = wf2Var.i1;
        if (bnbVar != null) {
            for (int i6 = 0; i6 < bnbVar.b; i6++) {
                bnbVar.c[i6].b(wf2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ag2 ag2Var;
        af0 af0Var;
        r23 r23Var;
        iy8 iy8Var;
        iy8 iy8Var2;
        super.onDetachedFromWindow();
        nb2.e(this);
        t5f t5fVar = this.hd;
        if (t5fVar != null) {
            t5fVar.a();
            this.hd = null;
        }
        AnimatorSet animatorSet = this.e6;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e6 = null;
            setScaleX(1.0f);
            setScaleY(1.0f);
            setRotation(0.0f);
        }
        CheckBoxBase checkBoxBase = this.p1;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        cg2 cg2Var = this.A2;
        if (cg2Var != null && (iy8Var2 = cg2Var.m) != null) {
            iy8Var2.b.J();
            iy8Var2.y.e();
        }
        cg2 cg2Var2 = this.A2;
        if (cg2Var2 != null && (iy8Var = cg2Var2.n) != null) {
            iy8Var.b.J();
            iy8Var.y.e();
        }
        cg2 cg2Var3 = this.A2;
        if (cg2Var3 != null && (r23Var = cg2Var3.j) != null) {
            r23Var.b();
            this.A2.j = null;
        }
        m2a m2aVar = this.W5.z2;
        if (m2aVar != null) {
            m2aVar.f(this);
        }
        dg2 dg2Var = this.Hb;
        m2a m2aVar2 = dg2Var.M0;
        if (m2aVar2 != null) {
            m2aVar2.f(this);
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((uf2) obj).b();
        }
        bg2 bg2Var = this.o3;
        if (bg2Var != null && (af0Var = bg2Var.b) != null) {
            af0Var.f();
        }
        CheckBoxBase checkBoxBase2 = this.o1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = false;
        }
        if (this.n7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = this.n7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = false;
                i2++;
            }
        }
        CheckBoxBase checkBoxBase3 = this.X7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = false;
        }
        this.R0 = false;
        jp5 jp5Var = this.d6;
        if (jp5Var != null) {
            jp5Var.f();
        }
        this.I7.J();
        qf2 qf2Var = this.Oc;
        if (qf2Var != null) {
            qf2Var.b.J();
        }
        qf2 qf2Var2 = this.Pc;
        if (qf2Var2 != null) {
            qf2Var2.b.J();
        }
        f2e f2eVar = this.i0;
        if (f2eVar != null) {
            f2eVar.b();
        }
        J();
        if (this.M3 && (ag2Var = this.w0) != null && ag2Var.d != null && ag2Var.e != null) {
            nz5 z = nz5.z();
            String str = this.w0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.M3 = false;
        }
        bnb bnbVar = this.i1;
        if (bnbVar != null) {
            bnbVar.a(this);
        }
        cx3.q(this.g6).v(this);
        if (getDelegate() != null && getDelegate().l2() != null) {
            rpd l2 = getDelegate().l2();
            l2.getClass();
            if (getMessageObject() != null && getMessageObject().i1() == l2.w) {
                l2.W = null;
            }
        }
        dg2Var.w0 = false;
        if (MediaController.x().H(this.W5)) {
            g70 g70Var = ord.X4;
            if (g70Var == null) {
                g70Var = new g70();
                ord.X4 = g70Var;
            }
            g70Var.i = null;
        }
        ValueAnimator valueAnimator = this.Tb;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Tb.cancel();
        }
        this.R.p();
        this.Sb = false;
        x94 x94Var = this.Mb;
        if (x94Var != null) {
            x94Var.h();
        }
        nn nnVar = this.Pa;
        if (nnVar != null) {
            nnVar.b();
        }
        nn nnVar2 = this.Qa;
        if (nnVar2 != null) {
            nnVar2.b();
        }
        q8b q8bVar = this.pa;
        if (q8bVar != null) {
            q8bVar.b(this);
        }
        mm1 mm1Var = this.s;
        if (mm1Var != null) {
            ArrayList arrayList2 = mm1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                lm1 lm1Var = (lm1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = lm1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].J();
                        i4++;
                    }
                }
            }
        }
        ql2.e().h(this.md);
    }

    @Override
    public void onDraw(Canvas canvas) {
        f1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        s3a y4 = y4();
        int i = 0;
        if (y4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.l0 + this.x0;
            motionEvent.offsetLocation(-this.r0, -topicSeparatorTopPadding);
            Rect rect = y4.b;
            if (y4.j0 != null && y4.k0) {
                motionEvent.offsetLocation((-rect.left) + y4.p0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < y4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < y4.o0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y4.j0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - y4.p0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.r0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int T1 = (int) T1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.Wb;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, T1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.kc) {
                        this.kc = keyAt;
                        y3(keyAt, 32768, null);
                    }
                    return true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 10) {
            this.kc = 0;
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean r28, int r29, int r30, int r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        wf2 wf2Var;
        int i3;
        vh7 vh7Var = this.W5;
        boolean z = true;
        if (vh7Var != null && (vh7Var.J() || this.b4 != an.q.y)) {
            this.F0 = true;
            vh7 vh7Var2 = this.W5;
            this.W5 = null;
            wf2Var = this;
            wf2Var.M3(vh7Var2, this.N, this.I, this.H, this.J);
            wf2Var.F0 = false;
        } else {
            wf2Var = this;
        }
        wf2Var.u4();
        int M = (((((wf2Var.c0 + wf2Var.j0) + wf2Var.l0) + wf2Var.y0) + wf2Var.A0) + wf2Var.h0) - an.M(wf2Var.getCompactReactionsTrimDp());
        by1 draftMessageMeasureController = wf2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null) {
            vh7 vh7Var3 = wf2Var.W5;
            int compactMessageSpacing = wf2Var.getCompactMessageSpacing();
            if (draftMessageMeasureController.a(vh7Var3)) {
                int height = (draftMessageMeasureController.a.getHeight() - draftMessageMeasureController.a.getPaddingTop()) - draftMessageMeasureController.a.getPaddingBottom();
                int i4 = draftMessageMeasureController.e;
                int i5 = height - i4;
                if (i4 <= 0) {
                    compactMessageSpacing = 0;
                }
                int max = Math.max(0, (i5 - compactMessageSpacing) - M);
                if (max <= 0) {
                    z = false;
                }
                draftMessageMeasureController.f = z;
                if (draftMessageMeasureController.b > 0 && !z) {
                    draftMessageMeasureController.b(0, 0L);
                }
                i3 = max + M;
                wf2Var.pd = Math.max(0, i3 - M);
                wf2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
            }
        }
        i3 = M;
        wf2Var.pd = Math.max(0, i3 - M);
        wf2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.S6) {
            vh7 vh7Var = this.W5;
            if (vh7Var != null && (charSequence2 = vh7Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.W5.v);
                return;
            }
            vh7 vh7Var2 = this.W5;
            if (vh7Var2 != null && (charSequence = vh7Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.W5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p0(Bitmap bitmap, boolean z) {
        boolean X4 = vh7.X4(this.W5.k);
        kf2 kf2Var = this.X0;
        if (X4) {
            if (MediaController.x().H(this.W5)) {
                kf2Var.x0 = false;
                kf2Var.w0();
                return;
            }
            kf2Var.x0 = true;
            kf2Var.v0(false);
            return;
        }
        if (z) {
            vh7 vh7Var = MediaController.x().y0;
            if (vh7Var != null && vh7Var.s4()) {
                z = false;
            } else {
                z = true;
            }
        }
        kf2Var.x0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            kf2Var.c0 = null;
            kf2Var.e0 = null;
            kf2Var.f0 = null;
            kf2Var.g0 = null;
            kf2Var.d1.setShader(null);
            kf2Var.t0(bitmapDrawable);
            kf2Var.p1 = true;
            kf2Var.l1 = 0.0f;
            kf2Var.x0(kf2Var.q0);
        }
        if (z) {
            kf2Var.v0(false);
        } else {
            kf2Var.w0();
        }
    }

    public final void p1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.p1(android.graphics.Canvas):void");
    }

    public final boolean p2() {
        yf2 yf2Var = this.v0;
        if (yf2Var != null && yf2Var.b) {
            return true;
        }
        return false;
    }

    public final void p3(Canvas canvas) {
        vf2 vf2Var = this.Q6;
        if (vf2Var != null && this.U9 != null) {
            vf2Var.e.set(-an.M(4.0f), -an.M(4.0f), an.M(4.0f) + this.V9, an.M(6.0f) + this.U9.getHeight());
            vf2 vf2Var2 = this.Q6;
            RectF rectF = vf2Var2.e;
            Matrix matrix = vf2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF);
        }
    }

    public final void p4() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.V0) {
            return;
        }
        boolean z4 = true;
        if ((!this.D6 && !this.C6 && !isPressed()) || (this.R1 && this.X0.A())) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !this.V3) {
            z2 = false;
        } else {
            z2 = true;
        }
        RadialProgress2 radialProgress2 = this.T0;
        radialProgress2.m(z2, false);
        if (this.c4 != 0) {
            if (!z && !this.X3) {
                z3 = false;
            } else {
                z3 = true;
            }
            radialProgress2.m(z3, true);
        }
        if (!z && !this.W3) {
            z4 = false;
        }
        this.U0.m(z4, false);
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        wf2 wf2Var;
        ArrayList arrayList;
        pf2 pf2Var = this.rb;
        int i2 = 0;
        if (pf2Var != null && pf2Var.i2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                E0(false);
                return true;
            } else if (this.W5.D == 16) {
                this.rb.c2(this, this.Y3, this.Z3);
                return true;
            } else {
                D0();
                return true;
            }
        }
        if (i == 2131296267) {
            F0();
        } else if (i == 2131296264) {
            pf2 pf2Var2 = this.rb;
            if (pf2Var2 != null) {
                if (this.W5.D == 16) {
                    pf2Var2.w(this, 0.0f, 0.0f);
                } else {
                    pf2Var2.c2(this, this.Y3, this.Z3);
                }
            }
        } else {
            if (i == 2131296265) {
                pf2 pf2Var3 = this.rb;
                if (pf2Var3 != null) {
                    TLRPC.Chat chat = this.Ta;
                    if (chat != null) {
                        wf2Var = this;
                        pf2Var3.U1(wf2Var, chat, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                    } else {
                        wf2Var = this;
                        TLRPC.User user = wf2Var.Ra;
                        if (user != null) {
                            pf2Var3.X(wf2Var, user, wf2Var.k1, wf2Var.l1);
                        } else if (wf2Var.Ua != null) {
                            pf2Var3.Q0(wf2Var);
                        }
                    }
                }
            } else {
                wf2Var = this;
                if (i == 2131296270) {
                    pf2 pf2Var4 = wf2Var.rb;
                    if (pf2Var4 != null) {
                        pf2Var4.F(wf2Var);
                    }
                } else if (i == 2131296263 && wf2Var.rb != null && (arrayList = wf2Var.W5.C2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        sh7 sh7Var = (sh7) obj;
                        if (sh7Var.R) {
                            wf2Var.rb.m1(sh7Var);
                            break;
                        }
                    }
                }
            }
            if ((!vh7.d5(wf2Var.W5.k) || wf2Var.W5.s4() || (wf2Var.W5.U3() && MediaController.x().H(wf2Var.W5))) && wf2Var.L4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        wf2Var = this;
        if (!vh7.d5(wf2Var.W5.k)) {
        }
        return true;
    }

    public final void q1(Canvas canvas, int i) {
        int i2;
        th7 th7Var;
        vh7 vh7Var;
        pf2 pf2Var = this.rb;
        int i3 = 0;
        if (pf2Var != null) {
            if (!pf2Var.k1(this, 1)) {
                this.G4 = null;
                ArrayList arrayList = this.F4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.F4.size(); i4++) {
                        sf2 sf2Var = (sf2) this.F4.get(i4);
                        if (!sf2Var.a.d()) {
                            sf2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle b0 = this.rb.b0(this);
                if (b0 != this.G4) {
                    this.G4 = b0;
                    wn6 wn6Var = this.E4;
                    if (wn6Var != null) {
                        wn6Var.a();
                        this.E4 = null;
                    }
                    wn6 wn6Var2 = new wn6();
                    this.E4 = wn6Var2;
                    wn6Var2.D = true;
                    fj6 fj6Var = new fj6(true);
                    this.E4.m(fj6Var);
                    this.E4.k(5.0f);
                    ?? obj = new Object();
                    obj.a = this.E4;
                    obj.b = -3;
                    ArrayList arrayList2 = this.F4;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        this.F4 = arrayList2;
                    }
                    arrayList2.add(obj);
                    if (this.G4 != null && !K1(obj, fj6Var, this.s2, -2) && (((th7Var = this.s3) == null || !L1(obj, fj6Var, th7Var.f)) && (vh7Var = this.W5) != null)) {
                        L1(obj, fj6Var, vh7Var.C2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.F4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            vh7 vh7Var2 = this.W5;
            if (vh7Var2 != null && vh7Var2.a4()) {
                i2 = ord.xc;
            } else {
                i2 = ord.we;
            }
            int u0 = ord.u0(i2, this.pc);
            while (i3 < this.F4.size()) {
                sf2 sf2Var2 = (sf2) this.F4.get(i3);
                if (sf2Var2.b == i) {
                    wn6 wn6Var3 = sf2Var2.a;
                    wn6Var3.h(ord.q1(0.85f, u0), ord.q1(2.0f, u0), ord.q1(3.5f, u0), ord.q1(6.0f, u0));
                    wn6Var3.draw(canvas);
                    invalidate();
                    if (wn6Var3.c()) {
                        this.F4.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
        }
    }

    public final boolean q2() {
        krd krdVar = this.pc;
        if (krdVar != null) {
            return krdVar.g();
        }
        return ord.X.e();
    }

    public final fj6 q3() {
        fj6 fj6Var;
        ArrayList arrayList = this.C4;
        if (!arrayList.isEmpty()) {
            fj6Var = (fj6) arrayList.get(0);
            arrayList.remove(0);
        } else {
            fj6Var = new fj6(true);
        }
        fj6Var.reset();
        this.D4.add(fj6Var);
        return fj6Var;
    }

    public final void q4() {
        vh7 vh7Var;
        int i;
        float f;
        int compactAvatarColumnDp;
        float f2;
        int i2;
        if (!this.W5.c6()) {
            return;
        }
        km9 km9Var = this.R;
        if (!km9Var.p) {
            nh7 nh7Var = this.O;
            if (nh7Var != null) {
                int i3 = nh7Var.l;
                if ((i3 & 8) == 0 || (i3 & 1) == 0) {
                    return;
                }
            }
            vh7 vh7Var2 = this.W5;
            int i4 = 0;
            if (vh7Var2.D != 19 && !vh7Var2.Q2() && !this.W5.W2()) {
                float f3 = 11.0f;
                if (this.W5.a4()) {
                    km9Var.b = an.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Xb) {
                    int M = an.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.M) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    int M2 = an.M(an.Y1(getVideoTranscriptionProgress(), 0, i2)) + M;
                    km9Var.b = M2;
                    km9Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * an.M(9.0f)));
                } else {
                    int M3 = an.M((this.I6 || !this.M) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    km9Var.b = M3;
                    if (this.I6) {
                        km9Var.b = M3 - an.M(9.0f);
                    }
                }
            } else if (this.W5.a4()) {
                km9Var.b = (getMeasuredWidth() - km9Var.o) - an.M(16.0f);
            } else {
                km9Var.b = getCurrentBackgroundLeft();
            }
            if (C2()) {
                float compactLeft = getCompactLeft();
                if (B2()) {
                    f2 = this.ye;
                } else if (this.N != null && this.O != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                km9Var.b = (int) (compactLeft - f2);
            }
            if (!this.W5.a4() && this.O != null && !C2()) {
                float f4 = km9Var.b;
                if (o3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                km9Var.b = (int) (f4 - (an.M(64 - compactAvatarColumnDp) * this.h7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - an.M(10 - getCompactReactionsTrimDp())) - km9Var.m;
            km9Var.c = backgroundDrawableBottom;
            if (this.F7) {
                if (C2()) {
                    i4 = getCommentButtonHeight();
                } else {
                    if (this.W5.D == 29 && m2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i4 = an.M(f);
                }
            }
            int i5 = backgroundDrawableBottom - i4;
            km9Var.c = i5;
            if (this.k7 && (!this.N9 || !this.U1 || this.P1 != 3)) {
                km9Var.c = i5 - an.M(16.0f);
            }
            if (this.W5.D != 9 && !c3() && this.s3 != null && (((i = (vh7Var = this.W5).D) != 2 && i != 17 && (!vh7Var.Z3() || !this.N9 || this.R1)) || ((this.O != null && this.N != null) || this.W5.D == 29))) {
                km9Var.c -= an.M(14.0f);
            }
            km9Var.c += km9Var.k;
            if (C2()) {
                km9Var.c -= an.M(4.0f);
            }
        }
    }

    public final boolean r() {
        if (this.W5.C2() && !this.W5.O0 && this.la == 0.0f && this.Y0.m() != null) {
            return false;
        }
        return true;
    }

    public final int r0(vh7 vh7Var, qh7 qh7Var, boolean z) {
        qh7 qh7Var2 = qh7Var;
        kf2 kf2Var = this.X0;
        kf2Var.s0 = true;
        kf2 kf2Var2 = this.I7;
        kf2Var2.s0 = true;
        ImageReceiver imageReceiver = this.b8;
        imageReceiver.s0 = true;
        ImageReceiver imageReceiver2 = this.N7;
        imageReceiver2.s0 = true;
        int i = 0;
        if (qh7Var2 != null) {
            ArrayList arrayList = qh7Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != qh7Var2.f.size()) {
                    qh7Var2.a();
                }
                this.ie = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    vh7 vh7Var2 = (vh7) arrayList.get(i);
                    nh7 e = qh7Var2.e(vh7Var2);
                    if (e != null && (e.l & 1) != 0) {
                        L3(vh7Var2, qh7Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.v3)) {
                            j4();
                            this.ie = (int) (i2 + this.z3);
                            this.je = this.s3;
                        }
                        i2 = this.y0 + this.A0 + i2;
                    }
                    i++;
                    qh7Var2 = qh7Var;
                }
                return i2;
            }
        }
        L3(vh7Var, qh7Var, false, false, false, false);
        kf2Var.s0 = false;
        kf2Var2.s0 = false;
        imageReceiver.s0 = false;
        imageReceiver2.s0 = false;
        j4();
        return this.y0 + this.A0;
    }

    public final void r1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.r1(android.graphics.Canvas):void");
    }

    public final boolean r2() {
        vh7 vh7Var = this.W5;
        if ((vh7Var != null && vh7Var.B2()) || this.S5) {
            return true;
        }
        return false;
    }

    public final vg7 r3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        vg7 vg7Var = (vg7) g2(str);
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.a4() && c3()) {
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
            krd krdVar = this.pc;
            int i5 = m8f.c[0];
            if (krdVar != null) {
                i2 = krdVar.j(i5);
            } else {
                i2 = ord.dm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (krdVar != null) {
                    o = krdVar.a();
                } else {
                    o = ord.I.o();
                }
                int b = m8f.b(krdVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int s = ord.s(i3, b);
                if (r1 != 0) {
                    s = ord.s(s, ord.u0(ord.Mc, krdVar));
                }
                valueOf = Integer.valueOf(s);
            }
            if (valueOf != null) {
                vg7[] vg7VarArr = this.Bc;
                if (vg7VarArr == null) {
                    vg7VarArr = new vg7[4];
                    this.Bc = vg7VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (vg7VarArr[i6] == null) {
                    vg7VarArr[i6] = new vg7(i, true, r1, this.pc);
                }
                vg7 vg7Var2 = this.Bc[i6];
                vg7Var2.w = valueOf;
                return vg7Var2;
            }
        }
        return vg7Var;
    }

    public final g6a r4() {
        g7a roundVideoTimeline;
        long j;
        int i;
        gz gzVar;
        if (!this.Xb || (roundVideoTimeline = getRoundVideoTimeline()) == null) {
            return null;
        }
        if (this.ea == null) {
            this.ea = new g6a();
        }
        if (MediaController.x().H(this.W5) && (gzVar = MediaController.x().P0) != null && gzVar.d && (!this.W5.f5() || this.Lb.c >= 1.0f)) {
            j = MediaController.x().A(this.W5);
        } else {
            j = -1;
        }
        if (j < 0) {
            fo l = this.X0.l();
            if (l != null) {
                bo boVar = l.n;
                if (boVar != null) {
                    i = boVar.e;
                } else {
                    i = -1;
                }
                j = i;
            } else {
                j = 0;
            }
        }
        this.ea.f(roundVideoTimeline, Math.max(0L, j));
        return this.ea;
    }

    @Override
    public final void requestLayout() {
        if (this.F0) {
            return;
        }
        super.requestLayout();
    }

    public final void s() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.s():void");
    }

    public final void s0(wf2 wf2Var) {
        if (wf2Var == null) {
            return;
        }
        wf2Var.l6 = this.l6;
        wf2Var.y6 = this.y6;
        wf2Var.n6 = this.n6;
        wf2Var.o6 = this.o6;
        wf2Var.p6 = this.p6;
        wf2Var.q6 = this.q6;
        wf2Var.r6 = this.r6;
        wf2Var.s6 = this.s6;
        wf2Var.t6 = this.t6;
        wf2Var.u6 = this.u6;
        wf2Var.v6 = this.v6;
        wf2Var.w6 = this.w6;
        wf2Var.z6 = this.z6;
        wf2Var.A6 = this.A6;
        wf2Var.B6 = this.B6;
        wf2Var.e7 = this.e7;
        wf2Var.f7 = this.f7;
        wf2Var.g7 = this.g7;
        wf2Var.h7 = this.h7;
        wf2Var.i7 = this.i7;
    }

    public void s1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Xb;
        float f2 = 1.0f;
        km9 km9Var = this.R;
        if (z2) {
            km9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.b5 && u2()) {
            if (km9Var.a > 0.0f) {
                Q3();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (km9Var.a > 0.0f ? 1 : (km9Var.a == 0.0f ? 0 : -1));
            dg2 dg2Var = this.Hb;
            if (i <= 0 && dg2Var.x0 && this.O == null && !this.Xb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + dg2Var.j0);
                km9Var.A = 0.0f;
                km9Var.B = false;
                if (dg2Var.h) {
                    f2 = dg2Var.N1;
                }
                km9Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                km9Var.A = 0.0f;
                km9Var.B = false;
                if (dg2Var.h) {
                    f2 = dg2Var.N1;
                }
                km9Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final boolean s2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.s2():boolean");
    }

    public final void s3() {
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.C2 != null) {
            for (int i = 0; i < this.W5.C2.size(); i++) {
                sh7 sh7Var = (sh7) this.W5.C2.get(i);
                e4a e4aVar = sh7Var.W;
                if (e4aVar != null) {
                    e4aVar.setCallback(this);
                    sh7Var.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.s3 != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                sh7 sh7Var2 = (sh7) this.s3.f.get(i2);
                e4a e4aVar2 = sh7Var2.W;
                if (e4aVar2 != null) {
                    e4aVar2.setCallback(this);
                    sh7Var2.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (C2()) {
            invalidate();
        }
    }

    public final void s4(vh7 vh7Var) {
        String str;
        CharSequence concat;
        int i;
        if (vh7Var != null && vh7Var.A5()) {
            int i2 = 0;
            if (!vh7Var.w4()) {
                concat = null;
            } else {
                TLRPC.Message message = vh7Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (vh7Var.d3 == null) {
                        vh7Var.d3 = new SpannableString("v");
                        hr2 hr2Var = new hr2(2131231993, 0);
                        hr2Var.r = -an.M(3.0f);
                        hr2Var.I = an.M(13.0f);
                        SpannableString spannableString = vh7Var.d3;
                        spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(vh7Var.d3, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(vh7Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = xr1.o(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (vh7Var.e3 == null) {
                        vh7Var.e3 = new SpannableString("p");
                        hr2 hr2Var2 = new hr2(2131232580, 0);
                        hr2Var2.r = an.M(1.0f);
                        hr2Var2.I = an.M(13.0f);
                        SpannableString spannableString2 = vh7Var.e3;
                        spannableString2.setSpan(hr2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(vh7Var.e3, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(ord.w2.measureText((String) charSequence));
                    this.I3 = ceil;
                    this.D3 = new StaticLayout(TextUtils.ellipsize(charSequence, ord.w2, ceil, TextUtils.TruncateAt.END), ord.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = ord.x2;
                    if (getMeasuredWidth() > 0) {
                        i = getMeasuredWidth();
                    } else {
                        i = 9999;
                    }
                    StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.D3 = staticLayout;
                    if (staticLayout.getLineCount() > 0) {
                        i2 = (int) this.D3.getLineWidth(0);
                    }
                    this.I3 = i2;
                }
                invalidate();
            }
        }
    }

    public void setAllowAssistant(boolean z) {
        this.S6 = z;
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
        if (this.Fb) {
            this.Gb = f;
            invalidate();
        } else {
            super.setAlpha(f);
        }
        nh7 nh7Var = this.O;
        if ((nh7Var != null && (nh7Var.c != 0 || nh7Var.a != 0)) || ((this.x && !vh7.d5(this.W5.k)) || this.Y7 == null || this.Z7 == null)) {
            nh7 nh7Var2 = this.O;
            if (nh7Var2 != null) {
                int i = nh7Var2.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return;
                }
            }
            this.R.getClass();
        }
        invalidate();
    }

    public void setAnimationOffsetX(float f) {
        if (this.le != f) {
            this.le = f;
            w4();
        }
    }

    public void setAvatar(vh7 vh7Var) {
        if (vh7Var != null) {
            if (!this.M6 && !o2() && !n2()) {
                this.Ka = null;
                return;
            }
            Drawable drawable = vh7Var.n2;
            kf2 kf2Var = this.I7;
            if (drawable != null) {
                kf2Var.f0(drawable);
                return;
            }
            TLRPC.User user = this.Ia;
            je0 je0Var = this.J7;
            if (user != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (userProfilePhoto != null) {
                    this.Ka = userProfilePhoto.photo_small;
                } else {
                    this.Ka = null;
                }
                je0Var.q(user);
                kf2Var.U(this.Ia, je0Var, null, il6.e(360928), 1, false);
                return;
            }
            TLRPC.Chat chat = this.Ja;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    this.Ka = chatPhoto.photo_small;
                } else {
                    this.Ka = null;
                }
                if (chat.signature_profiles && vh7.E0(vh7Var.k) != 1271266957) {
                    long n = dm3.n(vh7Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = vh7Var.K1;
                    if (i >= 0) {
                        TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(n));
                        je0Var.q(b2);
                        kf2Var.T(b2, je0Var, null);
                        return;
                    }
                    TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-n));
                    je0Var.p(O0);
                    kf2Var.T(O0, je0Var, null);
                    return;
                }
                je0Var.p(this.Ja);
                kf2Var.T(this.Ja, je0Var, null);
            } else if (vh7Var.C4()) {
                TLRPC.Photo photo = vh7Var.V0;
                if (photo != null) {
                    kf2Var.c0(oz5.i(hk4.y(photo.sizes, an.M(50.0f), false, null, true), vh7Var.V0), "50_50", je0Var, null, null, 0);
                }
            } else {
                this.Ka = null;
                je0Var.j(vh7Var.d1(), null, null, null);
                kf2Var.c0(null, null, je0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.setBackgroundTopY(boolean):void");
    }

    public void setCompactAfterOwn(boolean z) {
        this.se = z;
    }

    public void setCompactAfterService(boolean z) {
        this.te = z;
    }

    public void setCompactAfterUnread(boolean z) {
        this.ue = z;
    }

    public void setDelegate(pf2 pf2Var) {
        this.rb = pf2Var;
    }

    public void setDrawSelectionBackground(boolean z) {
        if (this.n1 != z) {
            this.n1 = z;
            invalidate();
        }
    }

    public void setEnterTransitionInProgress(boolean z) {
        this.x = z;
        invalidate();
    }

    public void setFullyDraw(boolean z) {
        this.N0 = z;
    }

    public void setHideSideButtonByQuickShare(boolean z) {
        if (this.Y8 != z) {
            this.Y8 = z;
            boolean z2 = this.h6;
            this.h6 = true;
            invalidate();
            this.h6 = z2;
        }
    }

    public void setHighlighted(boolean z) {
        if (this.D6 != z) {
            this.D6 = z;
            if (z) {
                this.u3 = null;
                this.E6 = false;
                this.F6 = 0;
            } else {
                this.H6 = System.currentTimeMillis();
                this.E6 = true;
                this.F6 = 300;
            }
            p4();
            if (this.I4) {
                this.K4.o = K2();
            } else {
                this.J4.p = K2();
            }
            invalidate();
            if (getParent() != null) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setImageCoords(RectF rectF) {
        K3(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public void setInstantButtonPressed(boolean z) {
        p71 p71Var = this.K2;
        if (p71Var == null) {
            p71Var = new p71(this);
            this.K2 = p71Var;
        }
        this.J2 = z;
        p71Var.c(z);
    }

    public void setInvalidateListener(Runnable runnable) {
        this.od = runnable;
    }

    public void setInvalidateSpoilersParent(boolean z) {
        this.q0 = z;
    }

    public void setInvalidatesParent(boolean z) {
        this.h6 = z;
    }

    public void setIsUpdating(boolean z) {
        this.S0 = true;
    }

    public void setMessageObjectInternal(defpackage.vh7 r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.setMessageObjectInternal(vh7):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.nd = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        p4();
        if (this.I4) {
            this.K4.o = K2();
        } else {
            this.J4.p = K2();
        }
        invalidate();
    }

    public void setResourcesProvider(krd krdVar) {
        this.pc = krdVar;
        this.Q.b = krdVar;
        RadialProgress2 radialProgress2 = this.T0;
        if (radialProgress2 != null) {
            radialProgress2.F = krdVar;
        }
        RadialProgress2 radialProgress22 = this.U0;
        if (radialProgress22 != null) {
            radialProgress22.F = krdVar;
        }
        y5a y5aVar = this.j3;
        if (y5aVar != null) {
            y5aVar.n = krdVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.ne = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        kl4.b(this, z);
    }

    public void setScrimReaction(Integer num) {
        this.R.z = num;
    }

    public void setSelectedBackgroundProgress(float f) {
        this.yb = f;
        invalidate();
    }

    public void setShowTopic(boolean z) {
        if (this.vd != z) {
            this.vd = z;
            z2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.ke != f) {
            this.ke = f;
            w4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.sc;
            if (i >= arrayList.size()) {
                break;
            }
            ((r8b) arrayList.get(i)).invalidateSelf();
            i++;
        }
        th7 th7Var = this.s3;
        if (th7Var != null && th7Var.f != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                sh7 sh7Var = (sh7) this.s3.f.get(i2);
                for (int i3 = 0; i3 < sh7Var.y.size(); i3++) {
                    ((r8b) sh7Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            for (int i4 = 0; i4 < getMessageObject().C2.size(); i4++) {
                sh7 sh7Var2 = (sh7) getMessageObject().C2.get(i4);
                for (int i5 = 0; i5 < sh7Var2.y.size(); i5++) {
                    ((r8b) sh7Var2.y.get(i5)).invalidateSelf();
                }
            }
        }
    }

    public void setTimeAlpha(float f) {
        this.q4 = f;
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
    }

    public final void t0(wf2 wf2Var) {
        q8b q8bVar;
        if (wf2Var != null && (q8bVar = wf2Var.pa) != null) {
            int i = (Integer) q8bVar.k.get(wf2Var);
            if (i == null) {
                i = 0;
            }
            this.qa = i;
            q8b q8bVar2 = this.pa;
            if (q8bVar2 != null) {
                q8bVar2.k.put(this, i);
            }
        }
    }

    public final boolean t1(Canvas canvas) {
        boolean z = this.Xb;
        float f = 1.0f;
        km9 km9Var = this.R;
        if (z) {
            km9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.b5 || !u2()) {
            return false;
        }
        if (km9Var.a > 0.0f) {
            Q3();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (km9Var.a > 0.0f ? 1 : (km9Var.a == 0.0f ? 0 : -1));
        dg2 dg2Var = this.Hb;
        if (i <= 0 && dg2Var.x0 && this.O == null && !this.Xb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + dg2Var.j0);
            if (dg2Var.h) {
                f = dg2Var.N1;
            }
            km9Var.e(canvas, f);
            canvas.restore();
        } else {
            if (dg2Var.h) {
                f = dg2Var.N1;
            }
            km9Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final boolean t2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.t2():boolean");
    }

    public final void t3() {
        qf2 qf2Var = this.Wc;
        if (qf2Var != null) {
            e4a e4aVar = qf2Var.s;
            if (e4aVar != null) {
                e4aVar.setState(StateSet.NOTHING);
            }
            this.Wc.e.c(false);
            this.Wc = null;
            invalidate();
        }
    }

    public final void t4() {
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
        if (this.U1) {
            i = 10;
        } else {
            i = 0;
        }
        int i10 = -an.M(i + 92);
        int k2 = k2(this.M4);
        dg2 dg2Var = this.Hb;
        boolean z = dg2Var.x0;
        lf2 lf2Var = this.J4;
        yga ygaVar = this.K4;
        float f2 = 10.0f;
        if (z && ((b = this.P1) == 3 || b == 7)) {
            int min = Math.min(k2, this.j7);
            int min2 = Math.min(k2, (int) ((this.j7 - dg2Var.l0) + dg2Var.m0));
            int min3 = Math.min(k2, (int) ((this.j7 - dg2Var.h0) + dg2Var.i0));
            if (this.Xb && !this.O6) {
                min3 = (int) ((getVideoTranscriptionProgress() * an.M(8.0f)) + min3);
                min2 += an.M(8.0f);
            }
            if (dg2Var.l0 == 0.0f && dg2Var.m0 == 0.0f) {
                min2 = min3;
            }
            if (ygaVar != null) {
                if (dg2Var.q1) {
                    int M = (min3 + i10) - ((int) (an.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.U1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - an.M(f2);
                    int M3 = an.M(30.0f);
                    int i11 = min + i10;
                    if (!this.O4) {
                        i8 = -an.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i12 = i11 + i8;
                    int i13 = min2 + i10;
                    if (this.O4) {
                        i9 = -an.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    ygaVar.h(M2, M3, i12, i13 + i9);
                } else {
                    int M4 = (min3 + i10) - ((int) (an.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.U1) {
                        f2 = 0.0f;
                    }
                    ygaVar.h(M4 - an.M(f2), an.M(30.0f), (min + i10) - ((int) (an.M(34.0f) * getUseTranscribeButtonProgress())), (min2 + i10) - ((int) (an.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (lf2Var != null) {
                int useTranscribeButtonProgress = min3 - ((int) (getUseTranscribeButtonProgress() * an.M(34.0f)));
                if (this.P1 == 5) {
                    i6 = 65;
                } else {
                    i6 = 72;
                }
                if (this.U1) {
                    i7 = 20;
                } else {
                    i7 = 0;
                }
                lf2Var.h(useTranscribeButtonProgress - an.M(i6 + i7), an.M(30.0f));
                return;
            }
            return;
        }
        int min4 = Math.min(k2, this.j7);
        if (ygaVar != null) {
            int i14 = i10 + min4;
            if (dg2Var.q1) {
                int M5 = i14 - ((int) (an.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.U1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - an.M(f);
                int M7 = an.M(30.0f);
                if (!this.O4) {
                    i4 = -an.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i15 = i4 + i14;
                if (!this.U1) {
                    f2 = 0.0f;
                }
                int M8 = i15 - an.M(f2);
                if (this.O4) {
                    i5 = -an.M(34.0f);
                } else {
                    i5 = 0;
                }
                ygaVar.h(M6, M7, M8, i14 + i5);
            } else {
                int M9 = i14 - ((int) (an.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.U1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - an.M(f2);
                ygaVar.h(M10, an.M(30.0f), M10, M10);
            }
        }
        if (lf2Var != null) {
            int useTranscribeButtonProgress2 = min4 - ((int) (getUseTranscribeButtonProgress() * an.M(34.0f)));
            if (this.P1 == 5) {
                i2 = 65;
            } else {
                i2 = 72;
            }
            if (this.U1) {
                i3 = 20;
            } else {
                i3 = 0;
            }
            lf2Var.h(useTranscribeButtonProgress2 - an.M(i2 + i3), an.M(30.0f));
        }
    }

    public final void u(int i, int i2, int i3) {
        int o1;
        boolean z;
        int i4;
        boolean z2;
        m2a m2aVar;
        boolean z3;
        if (this.W5.C4()) {
            this.j7 = an.M(31.0f) + i3;
        } else if (z4()) {
            this.j7 = an.M(31.0f) + i3;
        } else {
            km9 km9Var = this.R;
            if (!km9Var.p) {
                o1 = km9Var.r;
            } else {
                o1 = this.W5.o1();
            }
            boolean z4 = false;
            if (!km9Var.p) {
                if (i - o1 >= i2 && !this.W5.x2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.X1) {
                    this.y0 = an.M(14.0f) + this.y0;
                }
            } else if ((this.y1 || ((!this.U1 || this.W5.C4()) && !p2() && !this.V1 && !this.W1 && !this.X1)) && i - o1 >= i2 && !this.W5.x2) {
                z = false;
            } else {
                z = true;
            }
            if (this.W5.S4()) {
                z = true;
            }
            if (km9Var.p && (m2aVar = this.W5.z2) != null) {
                ArrayList arrayList = m2aVar.h;
                ArrayList arrayList2 = m2aVar.g;
                if (!arrayList2.isEmpty() && !m2aVar.d && !m2aVar.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((f1a) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((i1a) w50.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            vh7 vh7Var = this.W5;
            if ((vh7Var.G2 && km9Var.p) || ((vh7Var.K2 && km9Var.p) || vh7Var.H3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (km9Var.p && c3() && !TextUtils.isEmpty(this.W5.z) && !this.z1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!H2() && (!n2() || !this.H || E2())) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.y0 = an.M(i4) + this.y0;
                    this.k7 = true;
                }
                int M = an.M(31.0f) + Math.max(i3, o1);
                this.j7 = M;
                boolean a4 = this.W5.a4();
                int i6 = this.V9;
                if (a4) {
                    i6 += an.M(17.0f);
                }
                this.j7 = qz6.d(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - o1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.j7 = an.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.j7 = an.M(31.0f) + Math.max(i3, o1 + i2);
                }
            }
            if (C2()) {
                this.j7 = an.M(31.0f) + i;
            }
        }
    }

    public final void u0(wf2 wf2Var) {
        wf2Var.U3(this.ad, this.cd, this.dd, this.ed, this.fd, this.O0, this.P0, this.Cb, this.Db, this.bd);
    }

    public final void u1(Canvas canvas, m2a m2aVar, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (m2aVar != null && f > 0.0f && m2aVar.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.r0, this.x0);
            m2aVar.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean u2() {
        vh7 vh7Var = this.W5;
        if (vh7Var != null && vh7Var.c6()) {
            nh7 nh7Var = this.O;
            if (nh7Var != null) {
                int i = nh7Var.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return false;
                }
            }
            this.R.getClass();
            return true;
        }
        return false;
    }

    public final void u3() {
        xf2 xf2Var = this.z2;
        if (xf2Var != null) {
            xf2Var.h = false;
        }
        p71 p71Var = this.fb;
        if (p71Var != null) {
            p71Var.c(false);
        }
        Drawable drawable = this.M2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        xf2 xf2Var2 = this.z2;
        if (xf2Var2 != null && xf2Var2.g != null) {
            for (int i = 0; i < this.z2.g.size(); i++) {
                rf2 rf2Var = (rf2) this.z2.g.get(i);
                p71 p71Var2 = rf2Var.f;
                if (p71Var2 != null) {
                    p71Var2.c(false);
                }
                e4a e4aVar = rf2Var.g;
                if (e4aVar != null) {
                    e4aVar.setState(StateSet.NOTHING);
                }
            }
        }
    }

    public final void u4() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().l2() != null && getDelegate().l2().y(this.W5)) {
            rpd l2 = getDelegate().l2();
            int i3 = 0;
            if (l2.q0) {
                c = 2;
            } else if (l2.s0) {
                c = 3;
            } else if (l2.u0) {
                c = 4;
            } else if (m2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.W1) {
                    i2 = this.s0 - an.M(10.0f);
                } else {
                    boolean z = this.X1;
                    int i4 = this.s0;
                    if (z) {
                        M2 = an.M(1.0f);
                    } else {
                        M2 = an.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().l2().b0(an.M(10.0f) + i2 + this.d2, this.b2);
            } else if (c == 1) {
                j4();
                getDelegate().l2().b0((int) this.y3, (int) this.z3);
            } else if (c == 3) {
                qh7 qh7Var = this.N;
                if (qh7Var != null && !qh7Var.i) {
                    i = (int) this.y3;
                } else {
                    float f = 12.0f;
                    if (this.W5.a4()) {
                        i = getExtraTextX() + an.M(12.0f) + this.V6;
                        if (this.W5.D == 19) {
                            i -= Math.max(0, (an.M(14.0f) + (Math.max(this.f8, this.h8) + i)) - an.q.x);
                        }
                    } else {
                        boolean z2 = this.I6;
                        int i5 = this.V6;
                        if (z2) {
                            M = an.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.M) {
                                f = 18.0f;
                            }
                            M = an.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.Hb.h0)) - an.M(1.33f);
                int i6 = this.u0;
                j4();
                rpd l22 = getDelegate().l2();
                int M4 = an.M(10.0f) + M3;
                yf2 yf2Var = this.v0;
                if (yf2Var != null) {
                    i3 = yf2Var.o;
                }
                l22.b0(M4 - i3, an.M(22.0f) + i6);
            } else {
                getDelegate().l2().b0(this.r0, this.x0);
            }
        }
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
        vh7 vh7Var = this.W5;
        if (vh7Var != null && imageReceiver == this.X0 && vh7Var.T2()) {
            this.rb.U(this.W5);
        }
    }

    public final void v0() {
        if (this.s7 == null) {
            this.s7 = new ImageReceiver[3];
            this.t7 = new je0[3];
            this.u7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.s7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.s7[i].p0(an.M(12.0f));
                    this.t7[i] = new je0((krd) null);
                    this.t7[i].s(an.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v1(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        float f3;
        char c;
        char c2;
        float f4;
        float f5;
        float f6;
        float f7;
        int alpha;
        float f8;
        float f9;
        float f10;
        float f11;
        kf2 kf2Var;
        float f12;
        Path path;
        bsh bshVar;
        if (this.Yb) {
            f = an.M(4.0f);
        } else {
            f = 0.0f;
        }
        if (MediaController.x().H(this.W5) && MediaController.x().G()) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.gc) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f13 = this.ac;
        if (z) {
            if (f13 != 1.0f) {
                float f14 = f13 + 0.07272727f;
                this.ac = f14;
                if (f14 > 1.0f) {
                    this.ac = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f13 != 0.0f) {
            float f15 = f13 - 0.10666667f;
            this.ac = f15;
            if (f15 < 0.0f) {
                this.ac = 0.0f;
            } else {
                invalidate();
            }
        }
        float f16 = this.bc;
        if (z2) {
            if (f16 != 1.0f) {
                float f17 = f16 + 0.10666667f;
                this.bc = f17;
                if (f17 > 1.0f) {
                    this.bc = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f16 != 0.0f) {
            float f18 = f16 - 0.10666667f;
            this.bc = f18;
            if (f18 < 0.0f) {
                this.bc = 0.0f;
            } else {
                invalidate();
            }
        }
        if (z) {
            f2 = an.H.getInterpolation(this.ac);
        } else {
            f2 = this.ac;
        }
        dg2 dg2Var = this.Hb;
        if (dg2Var.n2) {
            boolean z3 = this.Yb;
            float f19 = dg2Var.N1;
            if (!z3) {
                f19 = 1.0f - f19;
            }
            f = an.M(4.0f) * f19;
        }
        float M = (an.M(16.0f) * f2) + f;
        g6a r4 = r4();
        float O = an.O(1.5f) + M;
        int i = (this.ac > 0.0f ? 1 : (this.ac == 0.0f ? 0 : -1));
        kf2 kf2Var2 = this.X0;
        if (i > 0) {
            float f20 = kf2Var2.Q0;
            float f21 = f20 / 2.0f;
            if (r4 != null) {
                c2 = 1;
                path = r4.e(kf2Var2.O0, kf2Var2.P0, f20);
            } else {
                c2 = 1;
                path = null;
            }
            bsh bshVar2 = ord.mm;
            if (bshVar2 == null) {
                ?? obj = new Object();
                f4 = 1.5f;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, gr2.p(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                obj.b = radialGradient;
                Paint paint = new Paint();
                obj.c = paint;
                c = 0;
                obj.d = new Matrix();
                paint.setShader(radialGradient);
                ord.mm = obj;
                bshVar = obj;
            } else {
                c = 0;
                f4 = 1.5f;
                bshVar = bshVar2;
            }
            float q = kf2Var2.q();
            float r = kf2Var2.r();
            float f22 = this.ac;
            f5 = 0.10666667f;
            Paint paint2 = (Paint) bshVar.c;
            f7 = 2.0f;
            Matrix matrix = (Matrix) bshVar.d;
            f3 = 0.0f;
            f6 = 1.0f;
            int i2 = ((int) q) + (((int) r) << 12) + (((int) f21) << 24);
            if (i2 != bshVar.a) {
                bshVar.a = i2;
                matrix.reset();
                float f23 = f21 / 100.0f;
                matrix.setTranslate(q, r);
                matrix.preScale(f23, f23);
                ((RadialGradient) bshVar.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f22 * 255.0f));
            if (path != null) {
                canvas.drawPath(path, paint2);
            } else {
                canvas.drawCircle(q, r, f21, paint2);
            }
        } else {
            f3 = 0.0f;
            c = 0;
            c2 = 1;
            f4 = 1.5f;
            f5 = 0.10666667f;
            f6 = 1.0f;
            f7 = 2.0f;
        }
        float O2 = an.O(f4) + kf2Var2.O0 + M;
        float O3 = an.O(f4) + kf2Var2.P0 + M;
        float v = (kf2Var2.v() - an.O(f4)) - M;
        float w = (kf2Var2.w() - an.O(f4)) - M;
        RectF rectF = this.i4;
        rectF.set(O2, O3, v, w);
        if (this.Zb == f6 && (this.U1 || getVideoTranscriptionProgress() <= f3)) {
            alpha = -1;
        } else {
            alpha = ord.e2.getAlpha();
            Paint paint3 = ord.e2;
            float f24 = this.Zb;
            if (!this.U1) {
                f8 = f6 - getVideoTranscriptionProgress();
            } else {
                f8 = f6;
            }
            paint3.setAlpha((int) (f24 * f8 * alpha));
        }
        yje yjeVar = this.nc;
        if (yjeVar != null && yjeVar.j) {
            float f25 = kf2Var2.O0;
            float f26 = kf2Var2.P0;
            yjeVar.setBounds((int) f25, (int) f26, (int) (f25 + kf2Var2.Q0), (int) (f26 + kf2Var2.R0));
            this.nc.draw(canvas);
        }
        int alpha2 = ord.e2.getAlpha();
        float strokeWidth = ord.e2.getStrokeWidth();
        if (this.Zb == f6) {
            f9 = this.W5.b0;
        } else {
            f9 = this.jc;
        }
        if (f2 > f3) {
            float width = rectF.width() / f7;
            ord.e2.setStrokeWidth((0.5f * strokeWidth * this.ac) + strokeWidth);
            ord.e2.setAlpha((int) (alpha2 * this.ac * 0.3f));
            if (r4 != null) {
                float f27 = kf2Var2.O0;
                float f28 = kf2Var2.P0;
                float f29 = kf2Var2.Q0;
                f6a f6aVar = r4.k;
                kf2Var = kf2Var2;
                f6aVar.a(r4.a.a, f27, f28, f29, O);
                canvas.drawPath(f6aVar.a, ord.e2);
            } else {
                kf2Var = kf2Var2;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, ord.e2);
            }
            ord.e2.setAlpha(alpha2);
            if (r4 != null) {
                f6a f6aVar2 = r4.k;
                f6aVar2.a(r4.a.a, kf2Var.O0, kf2Var.P0, kf2Var.Q0, O);
                f10 = O;
                float[] fArr = f6aVar2.b;
                float floor = (f9 - ((float) Math.floor(f9))) * 512.0f;
                int i3 = (int) floor;
                float f30 = floor - i3;
                int i4 = (i3 + 384) % 512;
                int i5 = i4 << 1;
                float f31 = fArr[i5];
                int i6 = ((i4 + 1) % 512) << 1;
                float z4 = kl4.z(fArr[i6], f31, f30, f31);
                float[] fArr2 = this.ga;
                fArr2[c] = z4;
                float f32 = fArr[i5 + 1];
                float z5 = kl4.z(fArr[i6 + 1], f32, f30, f32);
                fArr2[c2] = z5;
                this.ec = z4;
                this.fc = z5;
            } else {
                f10 = O;
                double d = ((-360.0f) * f9) + 180.0f;
                double d2 = width;
                this.ec = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
                this.fc = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            }
            ord.g2.setColor(-1);
            Paint paint4 = ord.g2;
            float f33 = f6;
            float min = Math.min(f33, f2) * 255.0f;
            if (!this.U1) {
                f12 = f33 - getVideoTranscriptionProgress();
            } else {
                f12 = 1.0f;
            }
            paint4.setAlpha((int) (min * f12));
            canvas.drawCircle(this.ec, this.fc, (an.M(3.0f) * this.bc) + (an.M(5.0f) * f2) + an.M(3.0f), ord.g2);
        } else {
            f10 = O;
        }
        float f34 = this.ic;
        if (f34 != f3) {
            float f35 = f34 - f5;
            this.ic = f35;
            if (f35 < f3) {
                f11 = f3;
                this.ic = f11;
            } else {
                f11 = f3;
                invalidate();
            }
        } else {
            f11 = f3;
        }
        if (this.ic != f11) {
            if (alpha == -1) {
                alpha = ord.e2.getAlpha();
            }
            float f36 = alpha2;
            ord.e2.setAlpha((int) ((1.0f - this.ic) * f36));
            w1(canvas, r4, f10, f9);
            ord.e2.setAlpha((int) (f36 * this.ic));
            w1(canvas, r4, f10, this.hc);
        } else {
            w1(canvas, r4, f10, f9);
        }
        if (alpha != -1) {
            ord.e2.setAlpha(alpha);
        }
        ord.e2.setStrokeWidth(strokeWidth);
    }

    public final boolean v2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final void v3(int i) {
        mj6 mj6Var;
        mj6 mj6Var2 = this.A4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < mj6Var2.a; i2++) {
                if (((Pair) ((ArrayList) mj6Var2.e).get(i2)).second == valueOf) {
                    mj6Var2.k(i2);
                }
            }
        } else {
            mj6Var2.e(true);
        }
        yf2 yf2Var = this.v0;
        if (yf2Var != null && (mj6Var = yf2Var.i) != null) {
            mj6Var.e(true);
        }
        this.w4 = null;
        yf2 yf2Var2 = this.v0;
        if (yf2Var2 != null) {
            yf2Var2.j = null;
        }
        if (this.x4 != null) {
            if (this.B4 == i || i == -1) {
                this.x4 = null;
                this.B4 = -1;
                this.Cc = false;
                this.Dc = false;
                invalidate();
            }
        }
    }

    public final void v4(int i, int i2) {
        ArrayList arrayList;
        th7 th7Var = this.s3;
        dg2 dg2Var = this.Hb;
        if (th7Var != null && (arrayList = th7Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                sh7 sh7Var = (sh7) obj;
                ArrayList arrayList2 = sh7Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((r8b) obj2).i((i - sh7Var.r(this.s3.f, dg2Var)) - this.y3, getWidth(), (i2 - sh7Var.r(this.s3.f, dg2Var)) - this.z3);
                }
            }
        }
        StaticLayout staticLayout = this.Z7;
        if (staticLayout != null) {
            float height = (-this.d8) - staticLayout.getHeight();
            ArrayList arrayList3 = this.sc;
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                ((r8b) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            ArrayList arrayList4 = getMessageObject().C2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                sh7 sh7Var2 = (sh7) obj4;
                ArrayList arrayList5 = sh7Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((r8b) obj5).i((i - sh7Var2.r(getMessageObject().C2, dg2Var)) - this.x0, getWidth(), (i2 - sh7Var2.r(getMessageObject().C2, dg2Var)) - this.x0);
                }
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        e4a e4aVar;
        gy8 gy8Var;
        sx8 sx8Var;
        qf2 qf2Var;
        qf2 qf2Var2;
        qf2 qf2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.M2;
            if (drawable != drawableArr[0] && drawable != this.E3 && drawable != drawableArr[1]) {
                zf2 zf2Var = this.b1;
                if (zf2Var != null) {
                    e4aVar = zf2Var.x;
                } else {
                    e4aVar = null;
                }
                if (drawable == e4aVar || drawable == this.b3 || drawable == this.jb || ((drawable != null && (((qf2Var = this.Oc) != null && drawable == qf2Var.s) || (((qf2Var2 = this.Pc) != null && drawable == qf2Var2.s) || ((qf2Var3 = this.yd) != null && drawable == qf2Var3.s)))) || ((this.R != null && (drawable instanceof hp)) || (drawable instanceof wn6)))) {
                    return true;
                }
                cg2 cg2Var = this.A2;
                if (cg2Var == null || (sx8Var = cg2Var.l) == null || (drawable != sx8Var && drawable != sx8Var.a)) {
                    ArrayList arrayList = this.W4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        uf2 uf2Var = (uf2) obj;
                        if (uf2Var.w != drawable && ((gy8Var = uf2Var.x) == null || (drawable != gy8Var && drawable != gy8Var.a && drawable != gy8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void w() {
        StaticLayout staticLayout;
        if (this.W5.D == 20 && (staticLayout = this.wa) != null) {
            kf2 kf2Var = this.X0;
            this.ua = xr1.x(kf2Var.Q0, staticLayout.getWidth(), 2.0f, this.V6);
            this.va = xr1.x(kf2Var.R0, this.wa.getHeight(), 2.0f, this.X6 + kf2Var.P0);
        }
    }

    public final int w0(int i, vh7 vh7Var) {
        TLRPC.Document I0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        df2 df2Var;
        df2 df2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = vh7Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            I0 = messageMedia.document;
            this.Q1 = I0;
        } else if (vh7Var.D == 0) {
            TLRPC.MessageMedia r1 = vh7.r1(vh7Var.k);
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
            this.Q1 = I0;
        } else {
            I0 = vh7Var.I0();
            this.Q1 = I0;
        }
        int i4 = 0;
        if (I0 != null) {
            double d = 0.0d;
            if (vh7.c5(I0)) {
                I1();
                this.P1 = (byte) 3;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.Q1.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = this.Q1.attributes.get(i5);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                        d = documentAttribute.duration;
                        break;
                    }
                    i5++;
                }
                Typeface typeface = an.a;
                ord.H2.measureText("00:00");
                this.d7 = i3 - an.M(18.0f);
                l3(vh7Var);
                int M = an.M(174.0f) + this.V9;
                if (!this.U1) {
                    this.j7 = Math.min(i3, M + ((int) Math.ceil(ord.H2.measureText(an.h0((int) d, true, false)))));
                }
                this.K4.m = vh7Var;
                return 0;
            } else if (vh7.W4(this.Q1)) {
                this.P1 = (byte) 4;
                if (!vh7Var.A5()) {
                    o4();
                    String j0 = an.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(ord.w2.measureText(j0));
                    this.k3 = new StaticLayout(j0, ord.w2, this.l3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (vh7.V3(this.Q1)) {
                I1();
                this.P1 = (byte) 5;
                int M2 = i3 - an.M(92.0f);
                if (M2 < 0) {
                    M2 = an.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(vh7Var.C1(true).replace('\n', ' '), ord.I2, i6 - an.M(12.0f), truncateAt);
                df2 df2Var3 = this.Q4;
                TextPaint textPaint = ord.I2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                df2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.d.getLineCount() > 0) {
                    this.Q4.e = -((int) Math.ceil(df2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.Q4.d.getLineWidth(0);
                    if (an.M(104.0f) + lineWidth > this.j7) {
                        this.j7 = an.M(104.0f) + lineWidth;
                    }
                }
                this.Q4.f = new StaticLayout(TextUtils.ellipsize(vh7Var.A1(true).replace('\n', ' '), ord.J2, i6, truncateAt), ord.J2, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.f.getLineCount() > 0) {
                    this.Q4.g = -((int) Math.ceil(df2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.Q4.f.getLineWidth(0);
                    if (an.M(104.0f) + lineWidth2 > this.j7) {
                        this.j7 = an.M(104.0f) + lineWidth2;
                    }
                }
                while (true) {
                    if (i4 >= this.Q1.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute2 = this.Q1.attributes.get(i4);
                    if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                        d = documentAttribute2.duration;
                        break;
                    }
                    i4++;
                }
                int i7 = (int) d;
                int ceil = (int) Math.ceil(ord.H2.measureText(an.l0(i7, i7)));
                this.d7 = this.j7 - an.M(28.0f);
                return ceil;
            } else if (vh7.E3(this.Q1, vh7Var.J2())) {
                this.P1 = (byte) 2;
                if (!vh7Var.A5()) {
                    String M0 = qo6.M0(2131753924, "AttachGif");
                    this.I3 = (int) Math.ceil(ord.w2.measureText(M0));
                    TextPaint textPaint2 = ord.w2;
                    int i8 = this.I3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.D3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = an.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(ord.w2.measureText(j02));
                    this.k3 = new StaticLayout(j02, ord.w2, this.l3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.Q1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.Q1.mime_type.toLowerCase().startsWith("video/mp4"))) || vh7.i3(this.Q1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.R1 = z;
                if (!z) {
                    i3 += an.M(30.0f);
                }
                int i9 = i3;
                this.P1 = (byte) 1;
                String D = hk4.D(this.Q1);
                if (D.length() == 0) {
                    D = qo6.M0(2131753928, "AttachDocument");
                }
                StaticLayout c = xjb.c(D, ord.A2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
                this.k3 = c;
                this.m3 = Integer.MIN_VALUE;
                if (c != null && c.getLineCount() > 0) {
                    int i10 = 0;
                    for (int i11 = 0; i11 < this.k3.getLineCount(); i11++) {
                        i10 = Math.max(i10, (int) Math.ceil(this.k3.getLineWidth(i11)));
                        this.m3 = Math.max(this.m3, (int) Math.ceil(-this.k3.getLineLeft(i11)));
                    }
                    i2 = Math.min(i9, i10);
                } else {
                    this.m3 = 0;
                    i2 = i9;
                }
                int min = Math.min(i9 - an.M(30.0f), (int) Math.ceil(ord.w2.measureText("000.0 mm / ".concat(an.j0(this.Q1.size, false, false)))));
                this.I3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(an.j0(this.Q1.size, false, false) + " " + hk4.C(this.Q1), ord.w2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.I3 < 0) {
                        this.I3 = an.M(10.0f);
                    }
                    this.D3 = new StaticLayout(ellipsize2, ord.w2, this.I3 + an.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                if (this.R1) {
                    this.k4 = hk4.y(vh7Var.p0, 320, false, null, false);
                    this.l4 = hk4.y(vh7Var.p0, 40, false, null, false);
                    if (this.W5.J3() || (cx3.q(this.g6).l() & 1) == 0) {
                        this.k4 = null;
                    }
                    TLRPC.PhotoSize photoSize2 = this.k4;
                    kf2 kf2Var = this.X0;
                    if (photoSize2 != null && photoSize2 != this.l4) {
                        BitmapDrawable bitmapDrawable = this.W5.I1;
                        if (bitmapDrawable != null) {
                            this.l4 = null;
                            this.m4 = bitmapDrawable;
                        }
                        photoSize = photoSize2;
                    } else {
                        this.k4 = null;
                        kf2Var.J0 = true;
                        kf2Var.K0 = true;
                    }
                    this.n4 = "86_86_b";
                    kf2Var.Y(oz5.f(photoSize, vh7Var.n0), "86_86", oz5.f(this.l4, vh7Var.n0), this.n4, this.m4, 0L, null, vh7Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void w1(Canvas canvas, g6a g6aVar, float f, float f2) {
        if (g6aVar == null) {
            Paint paint = ord.e2;
            canvas.drawArc(this.i4, -90.0f, f2 * 360.0f, false, paint);
            return;
        }
        Path path = this.fa;
        if (path == null) {
            path = new Path();
            this.fa = path;
        }
        Path path2 = path;
        kf2 kf2Var = this.X0;
        g6aVar.h(kf2Var.O0, kf2Var.P0, kf2Var.Q0, f, f2, path2);
        canvas.drawPath(this.fa, ord.e2);
    }

    public final boolean w2() {
        ArrayList arrayList;
        th7 th7Var = this.s3;
        if (th7Var != null && (arrayList = th7Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((sh7) obj).y.isEmpty()) {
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
                if (!((sh7) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void w3() {
        if (this.u3 != null) {
            this.u3 = null;
        }
        ArrayList arrayList = this.D4;
        if (arrayList.isEmpty()) {
            return;
        }
        this.C4.addAll(arrayList);
        arrayList.clear();
    }

    public void w4() {
        int compactAvatarColumnDp;
        vh7 vh7Var = this.W5;
        if (vh7Var == null) {
            return;
        }
        float f = this.ke + this.le;
        if (!vh7Var.a4() || this.W5.E2) {
            f += this.u1;
        }
        if (C2()) {
            f += getCompactSideMenuShift();
        } else if (this.f7 && !this.W5.a4() && this.O != null) {
            if (o3()) {
                compactAvatarColumnDp = 48;
            } else {
                compactAvatarColumnDp = getCompactAvatarColumnDp();
            }
            f += an.M(71 - compactAvatarColumnDp) * this.h7;
        }
        setTranslationX(f);
    }

    public final int x() {
        if (this.z1) {
            return 4;
        }
        return 8;
    }

    public final void x1(Canvas canvas, Integer num, float f, boolean z) {
        nh7 nh7Var = this.O;
        if (nh7Var != null) {
            int i = nh7Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        km9 km9Var = this.R;
        km9Var.getClass();
        km9Var.A = f;
        km9Var.B = z;
        km9Var.d(canvas, this.Hb.N1, num);
    }

    public final void x2(int i, int i2, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                break;
            }
            sh7 sh7Var = (sh7) arrayList.get(i4);
            if (i >= sh7Var.n && i < sh7Var.r) {
                this.D0 = i4;
                w3();
                try {
                    fj6 q3 = q3();
                    q3.c = true;
                    q3.d(sh7Var.e, i, 0.0f);
                    sh7Var.e.getSelectionPath(i, i2, q3);
                    q3.a();
                    float f = sh7Var.w + sh7Var.h;
                    if (i2 >= sh7Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            sh7 sh7Var2 = (sh7) arrayList.get(i5);
                            int i6 = sh7Var2.r - sh7Var2.n;
                            fj6 q32 = q3();
                            q32.c = true;
                            float f2 = f + sh7Var2.f;
                            q32.d(sh7Var2.e, 0, f2);
                            f = f2 + sh7Var2.w + sh7Var2.h;
                            sh7Var2.e.getSelectionPath(0, i2 - sh7Var2.n, q32);
                            q32.a();
                            if (i2 < (sh7Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.E0) {
                        this.E6 = true;
                        this.F6 = 2500;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.p3 = -1;
        this.q3 = -1;
    }

    public final void x3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        ef2 ef2Var = this.wc;
        e09 e09Var = this.w;
        e09Var.a(ef2Var);
        ef2 ef2Var2 = this.xc;
        e09Var.a(ef2Var2);
        vh7 vh7Var = this.W5;
        if (vh7Var != null) {
            boolean isEmpty = TextUtils.isEmpty(vh7Var.z);
            vh7 vh7Var2 = this.W5;
            if (!isEmpty) {
                charSequence = vh7Var2.z;
            } else {
                charSequence = vh7Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = fx4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    fx4[] fx4VarArr = (fx4[]) spanned.getSpans(0, spanned.length(), fx4.class);
                    for (fx4 fx4Var : fx4VarArr) {
                        if (fx4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(fx4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(fx4Var.b.date));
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
                        e09Var.a(ef2Var2);
                        wi8 wi8Var = new wi8(e09Var, ef2Var2, (byte) 23);
                        e09Var.a.put(ef2Var2, wi8Var);
                        if (j8 > 0) {
                            an.i3(wi8Var, j8);
                        } else {
                            an.h3(wi8Var);
                        }
                    }
                }
            }
        }
    }

    public final void x4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.x4():void");
    }

    @Override
    public final void y(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.y(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void y0() {
        float f;
        float f2;
        int i;
        int measureText;
        boolean z;
        if (this.x2) {
            B0(0);
        }
        if (this.x2 && this.u2 == null) {
            this.G2 = an.M(33.0f);
            CharSequence charSequence = this.C2;
            if (charSequence == null) {
                byte b = this.B2;
                if (b == 12) {
                    charSequence = qo6.M0(2131747373, null);
                } else if (b == 1) {
                    charSequence = qo6.M0(2131747377, null);
                } else if (b == 29) {
                    charSequence = qo6.M0(2131747374, null);
                } else if (b == 13) {
                    charSequence = qo6.M0(2131745157, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = qo6.M0(2131747351, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = qo6.M0(2131747381, null);
                } else if (b == 10) {
                    charSequence = qo6.M0(2131747378, null);
                } else if (b == 2) {
                    charSequence = qo6.M0(2131747365, null);
                } else if (b == 3) {
                    charSequence = qo6.M0(2131747352, null);
                } else if (b == 5) {
                    charSequence = qo6.M0(2131743002, null);
                } else if (b == 6) {
                    charSequence = qo6.M0(2131747379, null);
                } else if (b == 7) {
                    charSequence = qo6.M0(2131747349, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = qo6.M0(2131742812, null);
                    } else if (b == 14) {
                        charSequence = qo6.M0(2131743004, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = qo6.M0(2131752861, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = qo6.M0(2131747354, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = qo6.M0(2131742987, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = qo6.M0(2131753301, null);
                        } else if (b == 20) {
                            charSequence = qo6.M0(2131747369, null);
                        } else if (b == 21) {
                            charSequence = qo6.M0(2131754183, null);
                        } else if (b == 23) {
                            charSequence = qo6.M0(2131747350, null);
                        } else if (b == 24) {
                            charSequence = qo6.M0(2131747372, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.De;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.g6).getCurrentTime()) {
                                    charSequence = qo6.M0(2131747366, null);
                                    z = false;
                                } else {
                                    if (this.De.sold_out) {
                                        charSequence = qo6.M0(2131747367, null);
                                    } else {
                                        charSequence = qo6.M0(2131747368, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new hr2(2131231123, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = qo6.M0(2131747348, null);
                            }
                        } else if (b == 27) {
                            charSequence = qo6.M0(2131748722, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = qo6.M0(2131743003, null);
                        } else {
                            charSequence = qo6.M0(2131748835, null);
                        }
                    } else {
                        charSequence = qo6.M0(2131753571, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) vh7.r1(this.W5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = qo6.M0(2131742811, null);
                    } else {
                        charSequence = qo6.M0(2131742812, null);
                    }
                }
            }
            if (this.W5.C4() && this.j7 < (measureText = (int) (ord.G2.measureText(charSequence, 0, charSequence.length()) + an.M(75.0f)))) {
                this.j7 = measureText;
            }
            int M = this.j7 - an.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, ord.G2, M, TextUtils.TruncateAt.END), ord.G2, an.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.u2 = staticLayout;
            int lineCount = staticLayout.getLineCount();
            float f3 = 0.0f;
            if (lineCount > 0) {
                f = this.u2.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.v2 = f;
            if (this.u2.getLineCount() > 0) {
                f3 = this.u2.getLineLeft(0);
            }
            this.w2 = f3;
            int i2 = this.j7;
            byte b2 = this.B2;
            if (b2 != 82 && b2 != 81 && b2 != 80 && b2 != 84 && b2 != 83) {
                f2 = 34.0f;
            } else {
                f2 = 13.0f;
            }
            this.G2 = i2 - an.M(f2);
            int M2 = an.M(46.0f) + this.y0;
            this.y0 = M2;
            if (this.W5.D == 12) {
                this.y0 = an.M(14.0f) + M2;
            }
            if (this.W5.C4()) {
                this.y0 = an.M(2.0f) + this.y0;
            }
            StaticLayout staticLayout2 = this.u2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.G2 - Math.ceil(this.u2.getLineWidth(0)))) / 2;
                if (this.B2 == 0) {
                    i = an.M(8.0f);
                } else {
                    i = 0;
                }
                this.E2 = ceil + i;
                int lineLeft = (int) this.u2.getLineLeft(0);
                this.F2 = lineLeft;
                this.E2 += -lineLeft;
            }
        }
    }

    public final void y1(ew1 ew1Var, Canvas canvas, int i, Integer num, float f) {
        nh7 nh7Var = this.O;
        if (nh7Var != null) {
            int i2 = nh7Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        km9 km9Var = this.R;
        km9Var.getClass();
        km9Var.A = f;
        km9Var.f(ew1Var, canvas, i, num);
    }

    public final void y3(int i, int i2, String str) {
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

    public final s3a y4() {
        if (this.W5 != null && c3()) {
            return (s3a) this.W5.z2.g.get(0);
        }
        return null;
    }

    public final boolean z(MotionEvent motionEvent) {
        RectF rectF;
        pf2 pf2Var;
        e4a e4aVar;
        boolean z = false;
        if (this.u9 != null && (rectF = this.x9) != null && (this.Ia != null || this.Ja != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) T1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.u9.getText());
                hp0[] hp0VarArr = (hp0[]) spannableString.getSpans(0, spannableString.length(), hp0.class);
                if (contains && hp0VarArr != null && hp0VarArr.length > 0) {
                    z = true;
                }
                this.d3 = z;
                if (z && (e4aVar = this.f3) != null) {
                    e4aVar.setHotspot((int) motionEvent.getX(), (int) T1(motionEvent));
                    this.f3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.d3 && (pf2Var = this.rb) != null) {
                    pf2Var.n(this);
                }
                e4a e4aVar2 = this.f3;
                if (e4aVar2 != null) {
                    e4aVar2.setState(StateSet.NOTHING);
                }
                this.d3 = false;
            }
            return this.d3;
        }
        this.d3 = false;
        return false;
    }

    public final void z0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf2.z0(long, long):void");
    }

    public final void z1(Canvas canvas, boolean z) {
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
        qh7 qh7Var;
        if ((!this.Y8 || z) && this.Z8 != 0) {
            nh7 nh7Var = this.O;
            if (nh7Var == null || (qh7Var = this.N) == null || !qh7Var.i || nh7Var.h) {
                boolean a4 = this.W5.a4();
                dg2 dg2Var = this.Hb;
                if (a4) {
                    float M2 = dg2Var.l1 - an.M(40.0f);
                    this.l9 = M2;
                    qh7 qh7Var2 = this.N;
                    if (qh7Var2 != null) {
                        this.l9 = (qh7Var2.m.e - this.le) + M2;
                    }
                } else {
                    float M3 = an.M(8.0f) + dg2Var.m1;
                    this.l9 = M3;
                    qh7 qh7Var3 = this.N;
                    if (qh7Var3 != null) {
                        this.l9 = (qh7Var3.m.g - this.le) + M3;
                    }
                    if (C2()) {
                        this.l9 = Math.min(this.l9, getCompactRight() - an.M(32.0f));
                    }
                }
                float f7 = 0.0f;
                if (this.Z8 == 4) {
                    this.m9 = an.M(6.0f);
                } else {
                    float M4 = (this.m7 + dg2Var.j0) - an.M(41.0f);
                    this.m9 = M4;
                    vh7 vh7Var = this.W5;
                    if (vh7Var.D == 19 && vh7Var.w2 < this.W9) {
                        M4 -= an.M(22.0f);
                        this.m9 = M4;
                    }
                    qh7 qh7Var4 = this.N;
                    if (qh7Var4 != null) {
                        ph7 ph7Var = qh7Var4.m;
                        float f8 = M4 + ph7Var.h;
                        this.m9 = f8;
                        if (ph7Var.j) {
                            this.m9 = f8 - getTranslationY();
                        }
                    }
                    if (this.W5.c6()) {
                        km9 km9Var = this.R;
                        km9Var.getClass();
                        if (this.Xb) {
                            this.m9 -= (1.0f - getVideoTranscriptionProgress()) * km9Var.i(dg2Var.N1);
                        } else if (km9Var.a > 0.0f) {
                            this.m9 -= km9Var.i(dg2Var.N1);
                        }
                    }
                }
                if (this.Z8 != 4) {
                    float M5 = ((this.m7 + dg2Var.j0) - an.M(32.0f)) / 2.0f;
                    if (this.m9 < M5) {
                        this.m9 = M5;
                    }
                }
                if (this.W5.D == 19) {
                    if (this.Z8 == 3 && this.v7 != null) {
                        f6 = an.M(18.0f);
                        this.m9 = f6;
                    } else {
                        this.m9 = 0.0f;
                        f6 = 0.0f;
                    }
                    this.m9 = f6 + this.tb;
                }
                if (!this.W5.a4() && this.Xb && !this.U1) {
                    if (this.M6) {
                        M = (an.g3(this.f7, D2()) - an.u) * 0.7f;
                    } else {
                        M = an.M(50.0f);
                    }
                    if (this.Yb) {
                        f5 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f5 = 0.0f;
                    }
                    if (this.Yb) {
                        f7 = an.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (dg2Var.n2) {
                        boolean z2 = this.Yb;
                        float f9 = dg2Var.N1;
                        if (!z2) {
                            f9 = 1.0f - f9;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f9 * M;
                        boolean z3 = this.Yb;
                        float f10 = dg2Var.N1;
                        if (!z3) {
                            f10 = 1.0f - f10;
                        }
                        f7 = (1.0f - getVideoTranscriptionProgress()) * f10 * an.M(28.0f);
                    }
                    this.l9 -= f5;
                    this.m9 -= f7;
                    if (C2()) {
                        float compactRight = getCompactRight() - an.M(32.0f);
                        this.l9 = an.V1(Math.min(this.X0.v() + an.M(8.0f), compactRight), Math.min(this.l9 + f5, compactRight), getVideoTranscriptionProgress());
                    }
                }
                int i3 = 1;
                this.a9 = true;
                if (this.Z8 == 3) {
                    if (!this.x || vh7.d5(this.W5.k)) {
                        V0(canvas, 1.0f);
                        return;
                    }
                    return;
                }
                float f11 = this.l9;
                float f12 = this.m9;
                float M6 = an.M(32.0f) + f11;
                float f13 = this.m9;
                if (this.b9 == 5) {
                    f = 64.0f;
                } else {
                    f = 32.0f;
                }
                RectF rectF = this.i4;
                rectF.set(f11, f12, M6, f13 + an.M(f));
                if (rectF.right >= getMeasuredWidth()) {
                    this.a9 = false;
                    return;
                }
                int i4 = (int) ((1.0f - this.y.e) * 255.0f);
                if (i4 != 255) {
                    float f14 = this.l9;
                    f2 = 32.0f;
                    i = -1;
                    c = 0;
                    i2 = canvas.saveLayerAlpha(f14, this.m9, an.M(32.0f) + f14, this.m9 + an.M(64.0f), i4);
                } else {
                    c = 0;
                    f2 = 32.0f;
                    i = -1;
                    i2 = -1;
                }
                Q3();
                if (this.Z8 == 4 && this.b9 == 5 && this.c9) {
                    Path path = this.h9;
                    if (path == null) {
                        this.h9 = new Path();
                    } else {
                        path.rewind();
                    }
                    Path path2 = this.i9;
                    if (path2 == null) {
                        this.i9 = new Path();
                    } else {
                        path2.rewind();
                    }
                    if (this.j9 == null) {
                        float[] fArr = new float[8];
                        this.j9 = fArr;
                        float M7 = an.M(16.0f);
                        fArr[3] = M7;
                        fArr[2] = M7;
                        fArr[1] = M7;
                        fArr[c] = M7;
                    }
                    if (this.k9 == null) {
                        this.k9 = r2;
                        float M8 = an.M(16.0f);
                        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                    }
                    RectF rectF2 = an.P;
                    float f15 = this.l9;
                    f3 = 16.0f;
                    f4 = 2.0f;
                    rectF2.set(f15, this.m9, an.M(f2) + f15, this.m9 + an.M(f2));
                    Path path3 = this.h9;
                    float[] fArr3 = this.j9;
                    Path.Direction direction = Path.Direction.CW;
                    path3.addRoundRect(rectF2, fArr3, direction);
                    rectF2.set(this.l9, this.m9 + an.M(f2), this.l9 + an.M(f2), this.m9 + an.M(64.0f));
                    this.i9.addRoundRect(rectF2, this.k9, direction);
                    byte b = this.f9;
                    Path path4 = this.h9;
                    if (b == 4) {
                        canvas.drawPath(path4, e2(1.0f, 2));
                        canvas.drawPath(this.i9, e2(1.0f, 1));
                    } else {
                        canvas.drawPath(path4, e2(1.0f, 1));
                        canvas.drawPath(this.i9, e2(1.0f, 2));
                    }
                } else {
                    f3 = 16.0f;
                    f4 = 2.0f;
                    float M9 = an.M(16.0f);
                    float M10 = an.M(16.0f);
                    if (this.c9) {
                        i3 = 2;
                    }
                    canvas.drawRoundRect(rectF, M9, M10, e2(1.0f, i3));
                }
                byte b2 = this.Z8;
                if (b2 == 2) {
                    Drawable g2 = g2("drawableGoIcon");
                    ai0.p(g2, (this.l9 + an.M(f3)) - (g2.getIntrinsicWidth() / f4), (this.m9 + an.M(f3)) - (g2.getIntrinsicHeight() / f4));
                    g2.draw(canvas);
                } else {
                    float f16 = this.l9;
                    if (b2 == 4) {
                        int M11 = (int) (f16 + an.M(f3));
                        int M12 = (int) (this.m9 + an.M(f3));
                        Drawable g22 = g2("drawableCloseIcon");
                        int intrinsicWidth = g22.getIntrinsicWidth() / 2;
                        int intrinsicHeight = g22.getIntrinsicHeight() / 2;
                        g22.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                        ai0.p(g22, this.l9 + an.M(4.0f), this.m9 + an.M(4.0f));
                        canvas.save();
                        canvas.scale(0.65f, 0.65f, g22.getBounds().centerX(), g22.getBounds().centerY());
                        g22.draw(canvas);
                        canvas.restore();
                        if (this.b9 == 5) {
                            Drawable g23 = g2("drawableMoreIcon");
                            int intrinsicWidth2 = g23.getIntrinsicWidth() / 2;
                            int intrinsicHeight2 = g23.getIntrinsicHeight() / 2;
                            g23.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                            ai0.p(g23, this.l9 + an.M(4.0f), this.m9 + an.M(34.0f));
                            g23.draw(canvas);
                        }
                    } else {
                        int M13 = (int) (f16 + an.M(f3));
                        int M14 = (int) (this.m9 + an.M(f3));
                        Drawable g24 = g2("drawableShareIcon");
                        int intrinsicWidth3 = g24.getIntrinsicWidth() / 2;
                        int intrinsicHeight3 = g24.getIntrinsicHeight() / 2;
                        g24.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                        ai0.p(g24, this.l9 + an.M(4.0f), this.m9 + an.M(4.0f));
                        g24.draw(canvas);
                    }
                }
                if (i2 != i) {
                    canvas.restoreToCount(i2);
                }
            }
        }
    }

    public final void z2() {
        pf2 pf2Var = this.rb;
        if (pf2Var != null && pf2Var.i()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void z3(boolean z, boolean z2) {
        qh7 qh7Var;
        qh7 qh7Var2;
        int i;
        vh7 vh7Var;
        if (!z2 || (vh7Var = this.W5) == null || !vh7Var.a0) {
            if (z) {
                this.u3 = null;
                CheckBoxBase checkBoxBase = this.p1;
                krd krdVar = this.pc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, krdVar, this);
                    this.p1 = checkBoxBase2;
                    if (this.R0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.H != krdVar) {
                    checkBoxBase.H = krdVar;
                    checkBoxBase.b();
                }
                CheckBoxBase checkBoxBase3 = this.p1;
                if (D2()) {
                    i = ord.a7;
                } else {
                    i = -1;
                }
                checkBoxBase3.A = i;
            }
            if (z && (((qh7Var = this.N) != null && qh7Var.d.size() > 1) || ((qh7Var2 = this.Y5) != null && qh7Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase4 = this.o1;
                krd krdVar2 = this.pc;
                if (checkBoxBase4 == null) {
                    CheckBoxBase checkBoxBase5 = new CheckBoxBase(21, krdVar2, this);
                    this.o1 = checkBoxBase5;
                    if (!checkBoxBase5.y) {
                        checkBoxBase5.y = true;
                        checkBoxBase5.b();
                    }
                    if (this.R0) {
                        this.o1.l = true;
                    }
                } else if (checkBoxBase4.H != krdVar2) {
                    checkBoxBase4.H = krdVar2;
                    checkBoxBase4.b();
                }
            }
            float f = 0.0f;
            if (this.q1 == z) {
                if (z2 != this.r1 && !z2) {
                    if (z) {
                        f = 1.0f;
                    }
                    this.s1 = f;
                    invalidate();
                    return;
                }
                return;
            }
            this.r1 = z2;
            this.q1 = z;
            if (z2) {
                this.t1 = SystemClock.elapsedRealtime();
            } else {
                if (z) {
                    f = 1.0f;
                }
                this.s1 = f;
            }
            invalidate();
        }
    }

    public final boolean z4() {
        if (this.W5 != null && c3() && !C2()) {
            if ((TextUtils.isEmpty(this.W5.z) || this.z1) && this.R.p) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }

    @Override
    public final void e0(float f, int i) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        if (this.W5 != null) {
            Runnable runnable = this.nd;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.od;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate(i, i2, i3, i4);
            if (!this.h6 || getParent() == null) {
                return;
            }
            ((View) getParent()).invalidate(((int) getX()) + i, ((int) getY()) + i2, ((int) getX()) + i3, ((int) getY()) + i4);
        }
    }

    public void setBackgroundTopY(int i) {
        int i2;
        int i3;
        vg7 vg7Var = this.T6;
        int i4 = this.O0;
        int i5 = this.P0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = an.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.Q0;
                vg7Var.p((int) (i + f), i3, i2, (int) f, this.Cb, this.Db, this.H, (this.I && this.Hb.A0 == 1.0f) ? false : true);
                vg7Var.u = r2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.Q0;
        vg7Var.p((int) (i + f2), i3, i2, (int) f2, this.Cb, this.Db, this.H, (this.I && this.Hb.A0 == 1.0f) ? false : true);
        vg7Var.u = r2();
    }

    public wf2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
