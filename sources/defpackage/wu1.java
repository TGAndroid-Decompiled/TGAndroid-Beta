package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ImageSpan;
import android.text.style.URLSpan;
import android.util.Pair;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Comparator$CC;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.l;
import org.telegram.ui.m;
public class wu1 extends e implements ss7, dl3, rg6, o32, lz1, kn4, pu5, ka4 {
    public static int Yd = 22;
    public static float Zd = 1.4f;
    public static int ae = 10;
    public static Pattern be;
    public static Pattern ce;
    public static Pattern de;
    public static final int[] ee = {ws7.x, ws7.y, ws7.z, ws7.A, ws7.b0, ws7.E0, ws7.v0, ws7.Y0, ws7.g1, ws7.V1, ws7.F, ws7.s, ws7.W, ws7.G0, ws7.H0, ws7.I4, ws7.m3, ws7.y4, ws7.K};
    public static boolean fe = false;
    public static final int[] ge = {1, 1, 1, 2, 2, 3, 4, 6};
    public static final int[] he = {3, 4, 5, 7, 9};
    public static final Rect ie = new Rect();
    public r7 A0;
    public r7 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public z77 A5;
    public int A6;
    public LinearGradient A7;
    public ux8 A8;
    public int A9;
    public boolean Aa;
    public long Ab;
    public int Ac;
    public long Ad;
    public ClippingImageView B0;
    public yc2 B1;
    public wj5 B2;
    public float B3;
    public boolean B4;
    public u77 B5;
    public int B6;
    public boolean B7;
    public lx8 B8;
    public boolean B9;
    public boolean Ba;
    public o10 Bb;
    public int Bc;
    public jmd Bd;
    public jue C0;
    public wz1 C1;
    public boolean C2;
    public boolean C3;
    public boolean C4;
    public d87 C5;
    public int C6;
    public boolean C7;
    public final bm6 C8;
    public boolean C9;
    public wu1 Ca;
    public c41 Cb;
    public boolean Cc;
    public pnd Cd;
    public jt2 D0;
    public boolean D1;
    public wj5 D2;
    public boolean D3;
    public boolean D4;
    public ha7 D5;
    public int D6;
    public byte D7;
    public String D8;
    public tt1 D9;
    public float Da;
    public boolean Db;
    public boolean Dc;
    public boolean Dd;
    public jr1 E0;
    public int E1;
    public wj5 E2;
    public boolean E3;
    public int E4;
    public z77 E5;
    public final ArrayList E6;
    public boolean E7;
    public long E8;
    public View E9;
    public AnimatorSet Ea;
    public boolean Eb;
    public boolean Ec;
    public pu1 Ed;
    public lr1 F0;
    public int F1;
    public wj5 F2;
    public boolean F3;
    public int F4;
    public u77 F5;
    public boolean F6;
    public boolean F7;
    public String F8;
    public boolean F9;
    public final xp1 Fa;
    public boolean Fb;
    public int Fc;
    public iu1 Fd;
    public mr1 G0;
    public c41 G1;
    public wj5 G2;
    public boolean G3;
    public int G4;
    public u77 G5;
    public int G6;
    public int G7;
    public boolean G8;
    public boolean G9;
    public e77 Ga;
    public String Gb;
    public int Gc;
    public nya Gd;
    public ar1 H;
    public nt1 H0;
    public gs1 H1;
    public wj5 H2;
    public s8d H3;
    public mm1 H4;
    public z77 H5;
    public int H6;
    public boolean H7;
    public boolean H8;
    public boolean H9;
    public ie2 Ha;
    public String Hb;
    public int Hc;
    public boolean Hd;
    public ar1 I;
    public bs1 I0;
    public vr1 I1;
    public hc2 I2;
    public iqb I3;
    public final SparseArray I4;
    public nu1 I5;
    public int I6;
    public boolean I7;
    public String I8;
    public float I9;
    public i2a Ia;
    public boolean Ib;
    public CharacterStyle Ic;
    public boolean Id;
    public final ed9 J;
    public boolean J0;
    public tr1 J1;
    public int J2;
    public p99 J3;
    public final ArrayList J4;
    public boolean J5;
    public boolean J6;
    public boolean J7;
    public String J8;
    public float J9;
    public boolean Ja;
    public final om1 Jb;
    public String Jc;
    public float Jd;
    public final ed9 K;
    public aa6 K0;
    public byte K1;
    public int K2;
    public boolean K3;
    public final ArrayList K4;
    public z77 K5;
    public final ArrayList K6;
    public int K7;
    public z77 K8;
    public VelocityTracker K9;
    public we2 Ka;
    public z77 Kb;
    public t11 Kc;
    public float Kd;
    public final ts3 L;
    public TextView L0;
    public boolean L1;
    public wj5 L2;
    public boolean L3;
    public int L4;
    public int L5;
    public final SparseArray[] L6;
    public int L7;
    public z77 L8;
    public boolean L9;
    public uu1 La;
    public boolean Lb;
    public boolean Lc;
    public final zn0 Ld;
    public final int M;
    public ky0 M0;
    public ji5 M1;
    public wj5 M2;
    public String M3;
    public boolean M4;
    public z77 M5;
    public final SparseArray M6;
    public boolean M7;
    public int M8;
    public boolean M9;
    public wu1 Ma;
    public boolean Mb;
    public i00 Mc;
    public final zn0 Md;
    public final k45 N;
    public RadialProgressView N0;
    public bf N1;
    public wj5 N2;
    public String N3;
    public boolean N4;
    public boolean N5;
    public final SparseArray N6;
    public om1 N7;
    public boolean N8;
    public xs1 N9;
    public uu1 Na;
    public int Nb;
    public boolean Nc;
    public final zn0 Nd;
    public final k45 O;
    public int O0;
    public wj5 O1;
    public xvf O2;
    public int O3;
    public int O4;
    public boolean O5;
    public final HashMap O6;
    public String O7;
    public boolean O8;
    public boolean O9;
    public qz1 Oa;
    public int Ob;
    public boolean Oc;
    public final zn0 Od;
    public en0 P;
    public int P0;
    public wj5 P1;
    public View P2;
    public int P3;
    public final ArrayList P4;
    public boolean P5;
    public final SparseArray P6;
    public boolean P7;
    public String P8;
    public float P9;
    public final sq Pa;
    public int Pb;
    public final RectF Pc;
    public final zn0 Pd;
    public en0 Q;
    public int Q0;
    public wj5 Q1;
    public ss1 Q2;
    public int Q3;
    public final HashMap Q4;
    public boolean Q5;
    public final bm6 Q6;
    public boolean Q7;
    public xq1 Q8;
    public rr1 Q9;
    public khd Qa;
    public boolean Qb;
    public bf Qc;
    public final zn0 Qd;
    public final l45 R;
    public int R0;
    public wj5 R1;
    public i91 R2;
    public UndoView R3;
    public z77 R4;
    public int R5;
    public final ArrayList R6;
    public int R7;
    public hc2 R8;
    public hc2 R9;
    public ved Ra;
    public yz0 Rb;
    public long Rc;
    public final zn0 Rd;
    public en0 S;
    public int S0;
    public wj5 S1;
    public qj8 S2;
    public rs1 S3;
    public int S4;
    public boolean S5;
    public final SparseArray S6;
    public int S7;
    public ny S8;
    public zl4 S9;
    public boolean Sa;
    public vc4 Sb;
    public final om1 Sc;
    public final nti Sd;
    public bf T;
    public Drawable T0;
    public wj5 T1;
    public boolean T2;
    public c41 T3;
    public int T4;
    public TLRPC.PhotoSize T5;
    public final bm6 T6;
    public int T7;
    public ts9 T8;
    public boolean T9;
    public boolean Ta;
    public r7g Tb;
    public int Tc;
    public final Rect Td;
    public boolean U;
    public Drawable U0;
    public dt1 U1;
    public final wf0[] U2;
    public boolean U3;
    public final ArrayList U4;
    public TLRPC.PhotoSize U5;
    public final bm6 U6;
    public int U7;
    public TextureView U8;
    public boolean U9;
    public float Ua;
    public boolean Ub;
    public boolean Uc;
    public final List Ud;
    public FrameLayout V;
    public Drawable V0;
    public float V1;
    public final vu1[] V2;
    public int V3;
    public om1 V4;
    public TLObject V5;
    public final int[] V6;
    public int V7;
    public boolean V8;
    public ValueAnimator V9;
    public final kt0 Va;
    public int Vb;
    public Pattern Vc;
    public boolean Vd;
    public bd W;
    public boolean W0;
    public osd W1;
    public final kpa[] W2;
    public boolean W3;
    public boolean W4;
    public int W5;
    public final int[] W6;
    public int W7;
    private Path W8;
    public ValueAnimator W9;
    public final js1 Wa;
    public int Wb;
    public z77 Wc;
    public hm8 Wd;
    public xq1 X;
    public int X0;
    public vh1 X1;
    public final mu1[] X2;
    public k44 X3;
    public boolean X4;
    public boolean X5;
    public final int[] X6;
    public int X7;
    public final om1 X8;
    public boolean X9;
    public int Xa;
    public boolean Xb;
    public qm1 Xc;
    public final Rect Xd;
    public ma2 Y;
    public final Set Y0;
    public boolean Y1;
    public NumberTextView Y2;
    public boolean Y3;
    public boolean Y4;
    public boolean Y5;
    public final int[] Y6;
    public int Y7;
    public final f45 Y8;
    public float Y9;
    public int Ya;
    public boolean Yb;
    public ArrayList Yc;
    public View Z;
    public final Set Z0;
    public i00 Z1;
    public int Z2;
    public z77 Z3;
    public byte Z4;
    public TLRPC.PhotoSize Z5;
    public final boolean[] Z6;
    public boolean Z7;
    public en0 Z8;
    public float Z9;
    public zn1 Za;
    public bm6 Zb;
    public final e17 Zc;
    public int a;
    public FrameLayout a0;
    public AnimatorSet a1;
    public ImageView a2;
    public final AnimatorSet[] a3;
    public boolean a4;
    public ArrayList a5;
    public TLRPC.PhotoSize a6;
    public final boolean[] a7;
    public int a8;
    public Bitmap a9;
    public int aa;
    public boolean ab;
    public bm6 ac;
    public final fv1 ad;
    public boolean b;
    public FrameLayout b0;
    public boolean b1;
    public qr1 b2;
    public boolean b3;
    public z77 b4;
    public int b5;
    public TLObject b6;
    public final boolean[] b7;
    public boolean b8;
    public BitmapShader b9;
    public int ba;
    public boolean bb;
    public boolean bc;
    public boolean bd;
    public boolean c;
    public final f4g c0;
    public wj5 c1;
    public l51 c2;
    public ImageView c3;
    public z77 c4;
    public HashMap c5;
    public int c6;
    public boolean c7;
    public int c8;
    public Paint c9;
    public float ca;
    public long cb;
    public boolean cc;
    public boolean cd;
    public boolean d;
    public kz1 d0;
    public wj5 d1;
    public m7 d2;
    public RadialProgressView d3;
    public ke d4;
    public final SparseArray d5;
    public tcd d6;
    public boolean d7;
    public boolean d8;
    public Matrix d9;
    public float da;
    public int db;
    public Paint dc;
    public boolean dd;
    public iqb e;
    public xr1 e0;
    public wj5 e1;
    public TextView e2;
    public ImageView e3;
    public pv e4;
    public int e5;
    public ArrayList e6;
    public boolean e7;
    public boolean e8;
    public Paint e9;
    public boolean ea;
    public int eb;
    public long ec;
    public long ed;
    public s8d f;
    public yr1 f0;
    public xz1 f1;
    public boolean f2;
    public AnimatorSet f3;
    public kg7 f4;
    public final int[] f5;
    public String f6;
    public boolean f7;
    public boolean f8;
    public final Paint f9;
    public boolean fa;
    public es1 fb;
    public ms1 fc;
    public boolean fd;
    public ke g0;
    public boolean g1;
    public TextView g2;
    public FrameLayout g3;
    public tz1 g4;
    public int g5;
    public kv4 g6;
    public int g7;
    public int g8;
    public float g9;
    public int ga;
    public fs1 gb;
    public boolean gc;
    public boolean gd;
    public TLRPC.EncryptedChat h;
    public int h0;
    public as1 h1;
    public TextView h2;
    public xp1 h3;
    public int h4;
    public boolean h5;
    public bsb h6;
    public int h7;
    public boolean h8;
    public boolean h9;
    public long ha;
    public boolean hb;
    public boolean hc;
    public boolean hd;
    public r7 i0;
    public xu1 i1;
    public hs1 i2;
    public TextView i3;
    public lnb i4;
    public int i5;
    public tp1 i6;
    public long i7;
    public z77 i8;
    public View i9;
    public float ia;
    public float ib;
    public boolean ic;
    public boolean id;
    public fr2 j0;
    public FrameLayout j1;
    public TextView j2;
    public TextView j3;
    public String j4;
    public int j5;
    public final LongSparseIntArray j6;
    public boolean j7;
    public z77 j8;
    public float j9;
    public float ja;
    public int jb;
    public ArrayList jc;
    public boolean jd;
    public s6 k0;
    public LinearLayout k1;
    public z7f k2;
    public xq1 k3;
    public int k4;
    public boolean k5;
    public boolean k6;
    public long k7;
    public int k8;
    public float k9;
    public TLRPC.Document ka;
    public int kb;
    public ValueAnimator kc;
    public TextView kd;
    public r7 l0;
    public la2 l1;
    public d51 l2;
    public ImageView l3;
    public int l4;
    public boolean l5;
    public boolean l6;
    public final ArrayList l7;
    public boolean l8;
    public Integer l9;
    public boolean la;
    public f17 lb;
    public boolean lc;
    public boolean ld;
    public r7 m0;
    public wl1 m1;
    public aa6 m2;
    public ImageView m3;
    public boolean m4;
    public AnimatorSet m5;
    public long m6;
    public final Paint m7;
    public boolean m8;
    public int m9;
    public boolean ma;
    public ValueAnimator mb;
    public Boolean mc;
    public boolean md;
    public boolean n;
    public t7 n0;
    public d69 n1;
    public ImageView n2;
    public xo n3;
    public String n4;
    public final SparseIntArray n5;
    public boolean n6;
    public final Paint n7;
    public long n8;
    public boolean n9;
    public long na;
    public float nb;
    public boolean nc;
    public pz nd;
    public t7 o0;
    public t1 o1;
    public bq0 o2;
    public xo o3;
    public byte[] o4;
    public final SparseIntArray o5;
    public boolean o6;
    public final ColorMatrix o7;
    public String o8;
    public AnimatorSet o9;
    public int oa;
    public qs1 ob;
    public final int[] oc;
    public int od;
    public t7 p0;
    public xrf p1;
    public TextView p2;
    public xo p3;
    public String p4;
    public boolean p5;
    public boolean p6;
    public final b77 p7;
    public Integer p8;
    public o8 p9;
    public int pa;
    public final ys1 pb;
    public hc2 pc;
    public svb pd;
    public t7 q0;
    public st1 q1;
    public sr1 q2;
    public pr1 q3;
    public z77 q4;
    public boolean q5;
    public long q6;
    public final c77 q7;
    public byte[] q8;
    public boolean q9;
    public int qa;
    public final et1 qb;
    public hc2 qc;
    public boolean qd;
    public long r;
    public b7f r0;
    public q82 r1;
    public FrameLayout r2;
    public or1 r3;
    public z77 r4;
    public boolean r5;
    public Long r6;
    public long r7;
    public int r8;
    public int r9;
    public int ra;
    public ArrayList rb;
    public int rc;
    public ValueAnimator rd;
    public final HashMap s;
    public r7 s0;
    public final ArrayList s1;
    public sr1 s2;
    public wl1 s3;
    public boolean s4;
    public boolean s5;
    public int s6;
    public int s7;
    public int s8;
    public int s9;
    public boolean sa;
    public final eq1 sb;
    public boolean sc;
    public qq1 sd;
    public t7 t0;
    public fr1 t1;
    public FrameLayout t2;
    public short t3;
    public ArrayList t4;
    public boolean t5;
    public final SparseArray[] t6;
    public int t7;
    public i00 t8;
    public c8[] t9;
    public boolean ta;
    public final lq1 tb;
    public int tc;
    public boolean td;
    public s6 u0;
    public xo u1;
    public TextView u2;
    public s u3;
    public z77 u4;
    public boolean u5;
    public final SparseArray[] u6;
    public final Matrix u7;
    public String u8;
    public c8 u9;
    public boolean ua;
    public final zq1 ub;
    public HashMap uc;
    public int ud;
    public boolean v0;
    public lo1 v1;
    public zm4 v2;
    public View v3;
    public fyb v4;
    public long v5;
    public final SparseArray[] v6;
    public LinearGradient v7;
    public ed2 v8;
    public final xp1 v9;
    public e77 va;
    public final ju1 vb;
    public om1 vc;
    public int vd;
    public final kz w;
    public RadialProgressView w0;
    public bib w1;
    public r5b w2;
    public boolean w3;
    public long w4;
    public boolean w5;
    public boolean w6;
    public int w7;
    public boolean w8;
    public ot1 w9;
    public float wa;
    public final om1 wb;
    public byte wc;
    public int wd;
    public ar1 x;
    public r7 x0;
    public r7 x1;
    public wj5 x2;
    public boolean x3;
    public int x4;
    public boolean x5;
    public int x6;
    public int x7;
    public boolean x8;
    public cs1 x9;
    public float xa;
    public final om1 xb;
    public dd xc;
    public int xd;
    public ar1 y;
    public r7 y0;
    public r7 y1;
    public wj5 y2;
    public boolean y3;
    public iqb y4;
    public boolean y5;
    public int y6;
    public final Paint y7;
    public lqb y8;
    public int y9;
    public md2 ya;
    public boolean yb;
    public hm2 yc;
    public int yd;
    public r7 z0;
    public r7 z1;
    public wj5 z2;
    public AnimatorSet z3;
    public boolean z4;
    public z77 z5;
    public int z6;
    public final Matrix z7;
    public t8d z8;
    public int z9;
    public Animator za;
    public boolean zb;
    public bf zc;
    public boolean zd;

    public wu1(Bundle bundle) {
        super(bundle);
        en0 en0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new kz(this, new om1(this, (byte) 5), (byte) 1);
        ed9 ed9Var = new ed9(0, false);
        this.J = ed9Var;
        ed9 ed9Var2 = new ed9(0, false);
        this.K = ed9Var2;
        this.c0 = new f4g();
        this.O0 = ave.Bi;
        this.X0 = -1;
        this.Y0 = Collections.newSetFromMap(new WeakHashMap());
        this.Z0 = Collections.newSetFromMap(new WeakHashMap());
        this.s1 = new ArrayList();
        this.U2 = new wf0[2];
        this.V2 = new vu1[2];
        this.W2 = new kpa[2];
        this.X2 = new mu1[2];
        this.a3 = new AnimatorSet[2];
        this.b3 = false;
        this.t3 = (short) 500;
        this.i4 = null;
        this.l4 = -1;
        this.s4 = true;
        this.I4 = new SparseArray();
        this.J4 = new ArrayList();
        this.K4 = new ArrayList();
        this.P4 = new ArrayList();
        this.Q4 = new HashMap();
        this.S4 = -1;
        this.T4 = 0;
        this.U4 = new ArrayList(10);
        this.a5 = new ArrayList();
        this.c5 = new HashMap();
        this.d5 = new SparseArray();
        this.f5 = new int[1];
        this.n5 = new SparseIntArray();
        this.o5 = new SparseIntArray();
        this.w5 = true;
        this.y5 = true;
        this.N5 = true;
        this.Q5 = true;
        this.j6 = new LongSparseIntArray();
        this.s6 = 1;
        this.t6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.u6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.v6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.E6 = new ArrayList();
        this.F6 = true;
        this.H6 = Integer.MIN_VALUE;
        this.K6 = new ArrayList();
        this.L6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.M6 = new SparseArray();
        this.N6 = new SparseArray();
        this.O6 = new HashMap();
        this.P6 = new SparseArray();
        this.Q6 = new bm6();
        this.R6 = new ArrayList();
        this.S6 = new SparseArray();
        this.T6 = new bm6();
        this.U6 = new bm6();
        this.V6 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.W6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.X6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.Y6 = new int[2];
        this.Z6 = new boolean[2];
        this.a7 = new boolean[2];
        this.b7 = new boolean[]{true, true};
        this.d7 = true;
        this.e7 = true;
        this.h7 = 0;
        this.l7 = new ArrayList();
        this.m7 = new Paint(1);
        this.n7 = new Paint(1);
        this.o7 = new ColorMatrix();
        this.p7 = new b77();
        this.q7 = new c77(0, false, false, new xe(this, (byte) 2));
        this.u7 = new Matrix();
        Paint paint = new Paint(1);
        this.y7 = paint;
        this.z7 = new Matrix();
        this.K7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(1.0f));
        this.W7 = Integer.MAX_VALUE;
        this.X7 = -1;
        this.f8 = true;
        this.k8 = Integer.MAX_VALUE;
        this.r8 = -1;
        this.s8 = -10000;
        this.C8 = new bm6();
        this.X8 = new om1(this, (byte) 11);
        f45 f45Var = new f45();
        this.Y8 = f45Var;
        this.Z8 = new en0(f45Var, f45Var, f45Var);
        this.f9 = new Paint(1);
        this.g9 = 0.0f;
        this.j9 = 1.0f;
        this.k9 = 0.0f;
        this.q9 = true;
        this.v9 = new xp1(this, (byte) 1);
        this.T9 = true;
        this.Fa = new xp1(this, (byte) 2);
        ?? obj = new Object();
        obj.b = new ArrayList(10);
        obj.c = new ArrayList(10);
        obj.d = new ArrayList(10);
        obj.e = new ArrayList();
        obj.f = new ArrayList();
        obj.a = this;
        this.Pa = obj;
        this.Va = new kt0(this, (byte) 2);
        this.Wa = new js1(this);
        this.Ya = -1;
        this.pb = new ys1(this);
        this.qb = new et1(this);
        this.sb = new eq1(this);
        this.tb = new lq1(this);
        this.ub = new zq1(this);
        this.vb = new ju1(this);
        this.wb = new om1(this, (byte) 13);
        this.xb = new om1(this, (byte) 17);
        this.Jb = new om1(this, (byte) 18);
        this.Ob = Integer.MIN_VALUE;
        this.oc = new int[2];
        this.Pc = new RectF();
        this.Sc = new om1(this, (byte) 19);
        this.Zc = new e17((byte) 9);
        this.ad = new Object();
        this.td = false;
        t43 t43Var = t43.h;
        this.Ld = new zn0(0, this, t43Var, 320L, false);
        this.Md = new zn0(1, this, t43.g, 420L, false);
        this.Nd = new zn0(2, this, t43Var, 520L, false);
        this.Od = new zn0(3, this, t43Var, 320L, false);
        this.Pd = new zn0(4, this, t43Var, 320L, false);
        this.Qd = new zn0(5, this, t43Var, 320L, false);
        this.Rd = new zn0(6, this, t43Var, 320L, false);
        om1 om1Var = new om1(this, (byte) 24);
        ?? obj2 = new Object();
        obj2.b = new float[32];
        obj2.a = 1;
        obj2.d = new lf9(obj2, jp.a, 240L);
        obj2.c = om1Var;
        this.Sd = obj2;
        Rect rect = new Rect();
        this.Td = rect;
        this.Ud = Collections.singletonList(rect);
        this.Xd = new Rect();
        ?? obj3 = new Object();
        this.R = obj3;
        if (Build.VERSION.SDK_INT >= 31 && oia.f()) {
            ts3 ts3Var = new ts3(false);
            this.L = ts3Var;
            this.M = Math.max(0, pm.M(48.0f) - Math.min(pm.n, pm.m));
            k45 k45Var = new k45(obj3);
            this.O = k45Var;
            k45Var.d = ts3Var;
            k45Var.e = -3;
            k45Var.f = obj3;
            en0 en0Var2 = new en0(k45Var, k45Var, k45Var);
            this.Q = en0Var2;
            en0Var2.k = true;
            if (a3i.e(262144)) {
                k45 k45Var2 = new k45(obj3);
                this.N = k45Var2;
                k45Var2.d = ts3Var;
                k45Var2.e = -2;
                k45Var2.f = obj3;
                en0Var = new en0(k45Var2, k45Var2, k45Var2);
                this.P = en0Var;
                en0Var.k = true;
            } else {
                this.N = null;
                en0Var = this.Q;
                this.P = en0Var;
            }
        } else {
            this.L = null;
            this.M = 0;
            this.N = null;
            this.O = null;
            en0Var = new en0(obj3, obj3, obj3);
            this.P = en0Var;
            this.Q = new en0(obj3, obj3, obj3);
        }
        en0 en0Var3 = new en0(obj3, obj3, obj3);
        this.S = en0Var3;
        en0Var3.g = ed9Var;
        en0Var.g = ed9Var;
        this.Q.g = ed9Var;
        this.Z8.g = new ed9(0, false);
        this.S.f = ed9Var2;
        this.P.f = ed9Var2;
        this.Q.f = ed9Var2;
        this.Z8.f = ed9Var2;
    }

    public static int M2(wu1 wu1Var) {
        return wu1Var.currentAccount;
    }

    public static void M6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, rf6.M0(2131745971, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, rf6.M0(2131744680, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new xef(pm.r1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(rf6.M0(2131747951, null));
            spannableStringBuilder3.setSpan(new xef(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || pm.Z0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(rf6.M0(2131743850, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new rte(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(rf6.M0(2131743302, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new rte(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, rf6.M0(2131751667, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, rf6.M0(2131750508, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, rf6.M0(2131745868, null));
    }

    public static Integer S6(ArrayList arrayList, int i, int[] iArr) {
        if (arrayList.isEmpty()) {
            return 0;
        }
        Integer num = (Integer) arrayList.get(0);
        if (i >= num.intValue()) {
            iArr[0] = 0;
            return num;
        }
        int size = arrayList.size();
        int i2 = size - 1;
        Integer num2 = (Integer) arrayList.get(i2);
        if (i <= num2.intValue()) {
            iArr[0] = i2;
            return num2;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            i4 = (i3 + size) / 2;
            Integer num3 = (Integer) arrayList.get(i4);
            if (num3.intValue() == i) {
                iArr[0] = i4;
                return num3;
            } else if (i < num3.intValue()) {
                if (i4 > 0) {
                    int i5 = i4 - 1;
                    Integer num4 = (Integer) arrayList.get(i5);
                    if (i > num4.intValue()) {
                        iArr[0] = i5;
                        return num4;
                    }
                }
                i3 = i4 + 1;
            } else if (i4 > 0 && i < ((Integer) arrayList.get(i4 - 1)).intValue()) {
                iArr[0] = i4;
                return num3;
            } else {
                size = i4;
            }
        }
        iArr[0] = i4;
        return (Integer) arrayList.get(i4);
    }

    public static thc V5(fac facVar) {
        ?? facVar2 = new fac();
        facVar2.id = facVar.id;
        facVar2.from_id = facVar.from_id;
        facVar2.from_boosts_applied = facVar.from_boosts_applied;
        facVar2.peer_id = facVar.peer_id;
        facVar2.saved_peer_id = facVar.saved_peer_id;
        facVar2.date = facVar.date;
        facVar2.expire_date = facVar.expire_date;
        facVar2.action = facVar.action;
        facVar2.message = facVar.message;
        facVar2.flags = facVar.flags;
        facVar2.flags2 = facVar.flags2;
        facVar2.mentioned = facVar.mentioned;
        facVar2.media_unread = facVar.media_unread;
        facVar2.out = facVar.out;
        facVar2.unread = facVar.unread;
        facVar2.entities = facVar.entities;
        facVar2.via_bot_name = facVar.via_bot_name;
        facVar2.reply_markup = facVar.reply_markup;
        facVar2.views = facVar.views;
        facVar2.forwards = facVar.forwards;
        facVar2.replies = facVar.replies;
        facVar2.edit_date = facVar.edit_date;
        facVar2.silent = facVar.silent;
        facVar2.post = facVar.post;
        facVar2.from_scheduled = facVar.from_scheduled;
        facVar2.legacy = facVar.legacy;
        facVar2.edit_hide = facVar.edit_hide;
        facVar2.pinned = facVar.pinned;
        facVar2.fwd_from = facVar.fwd_from;
        facVar2.via_bot_id = facVar.via_bot_id;
        facVar2.via_business_bot_id = facVar.via_business_bot_id;
        facVar2.reply_to = facVar.reply_to;
        facVar2.post_author = facVar.post_author;
        facVar2.grouped_id = facVar.grouped_id;
        facVar2.reactions = facVar.reactions;
        facVar2.restriction_reason = facVar.restriction_reason;
        facVar2.ttl_period = facVar.ttl_period;
        facVar2.quick_reply_shortcut_id = facVar.quick_reply_shortcut_id;
        facVar2.effect = facVar.effect;
        facVar2.noforwards = facVar.noforwards;
        facVar2.invert_media = facVar.invert_media;
        facVar2.offline = facVar.offline;
        facVar2.factcheck = facVar.factcheck;
        facVar2.send_state = facVar.send_state;
        facVar2.fwd_msg_id = facVar.fwd_msg_id;
        facVar2.params = facVar.params;
        facVar2.random_id = facVar.random_id;
        facVar2.local_id = facVar.local_id;
        facVar2.dialog_id = facVar.dialog_id;
        facVar2.ttl = facVar.ttl;
        facVar2.destroyTime = facVar.destroyTime;
        facVar2.destroyTimeMillis = facVar.destroyTimeMillis;
        facVar2.layer = facVar.layer;
        facVar2.seq_in = facVar.seq_in;
        facVar2.seq_out = facVar.seq_out;
        facVar2.with_my_score = facVar.with_my_score;
        facVar2.replyMessage = facVar.replyMessage;
        facVar2.reqId = facVar.reqId;
        facVar2.realId = facVar.realId;
        facVar2.stickerVerified = facVar.stickerVerified;
        facVar2.isThreadMessage = facVar.isThreadMessage;
        facVar2.voiceTranscription = facVar.voiceTranscription;
        facVar2.voiceTranscriptionOpen = facVar.voiceTranscriptionOpen;
        facVar2.voiceTranscriptionRated = facVar.voiceTranscriptionRated;
        facVar2.voiceTranscriptionFinal = facVar.voiceTranscriptionFinal;
        facVar2.voiceTranscriptionForce = facVar.voiceTranscriptionForce;
        facVar2.voiceTranscriptionId = facVar.voiceTranscriptionId;
        facVar2.premiumEffectWasPlayed = facVar.premiumEffectWasPlayed;
        facVar2.originalLanguage = facVar.originalLanguage;
        facVar2.translatedToLanguage = facVar.translatedToLanguage;
        facVar2.translatedText = facVar.translatedText;
        facVar2.replyStory = facVar.replyStory;
        facVar2.quick_reply_shortcut = facVar.quick_reply_shortcut;
        return facVar2;
    }

    public static boolean b8(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static void bc(float f, int i, View view) {
        z77 z77Var;
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            hc2Var.Pb = i;
            if (hc2Var.Ob != f) {
                hc2Var.Ob = f;
                if (!hc2Var.O5.isEmpty() || (hc2Var.s2() && (z77Var = hc2Var.W5) != null && z77Var.f6())) {
                    hc2Var.invalidate();
                }
            }
        } else if (view instanceof wl1) {
            ((wl1) view).f0(f, i);
        } else if (view instanceof kb2) {
            kb2 kb2Var = (kb2) view;
            if (kb2Var.e != f) {
                kb2Var.invalidate();
            }
            kb2Var.e = f;
            kb2Var.f = i;
        } else if (view instanceof gif) {
            gif gifVar = (gif) view;
            if (Math.abs(gifVar.R - f) > 0.01f || i != gifVar.S) {
                gifVar.invalidate();
            }
            gifVar.S = i;
            gifVar.R = f;
        } else if (view instanceof cq0) {
            cq0 cq0Var = (cq0) view;
            cq0Var.d = i;
            cq0Var.e = f;
        }
    }

    public static ArrayList c6(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            gba gbaVar = (gba) arrayList.get(i);
            String str = gbaVar.c;
            if (str == null) {
                if (gbaVar.a != null) {
                    try {
                        File r0 = pm.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(gbaVar.a);
                        FileOutputStream fileOutputStream = new FileOutputStream(r0);
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int read = openInputStream.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                            fileOutputStream.flush();
                        }
                        openInputStream.close();
                        fileOutputStream.close();
                        str = r0.getAbsolutePath();
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair P0 = pm.P0(str2);
                ds6 ds6Var = new ds6(0, str2, ((Integer) P0.first).intValue(), gbaVar.o, 0, 0);
                ds6Var.m(P0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    ds6Var.a = charSequence;
                }
                arrayList2.add(ds6Var);
            }
        }
        return arrayList2;
    }

    public static boolean c8(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject != null && oia.B0 && !messageObject.c4()) {
            return true;
        }
        return false;
    }

    public static FrameLayout g6(Activity activity, wue wueVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(pm.M(48.0f));
        frameLayout.setPadding(pm.M(14.0f), pm.M(4.0f), pm.M(14.0f), pm.M(4.0f));
        ac acVar = new ac(activity, (byte) 21);
        int i2 = 3;
        acVar.setMaxLines(3);
        acVar.setGravity(3);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        bwe.X(acVar, ave.y8, wueVar);
        acVar.setTextSize(1, i);
        acVar.setMaxWidth(pm.M(170.0f));
        acVar.setText(charSequence);
        if (rf6.a0) {
            i2 = 5;
        }
        frameLayout.addView(acVar, g2i.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static CharSequence g7(z77 z77Var, u77 u77Var, int[] iArr) {
        if (z77Var != null) {
            String I1 = gg7.w1(z77Var.K1).I1(z77Var.k.restriction_reason);
            if (!TextUtils.isEmpty(I1)) {
                return I1;
            }
            if (z77Var.h5() && !k9f.o(z77Var)) {
                return z77Var.s2();
            }
            CharSequence charSequence = z77Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (u77Var != null) {
                ArrayList arrayList = u77Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    z77 z77Var2 = (z77) arrayList.get(i);
                    CharSequence charSequence3 = z77Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = z77Var2.j1();
                            }
                            charSequence2 = charSequence3;
                        }
                    }
                }
                return charSequence2;
            }
        }
        return null;
    }

    public static SpannableStringBuilder i7(long j, z77 z77Var, boolean z) {
        iqb O0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long d1 = z77Var.d1();
            int i = z77Var.K1;
            if (j != d1) {
                int i2 = (d1 > 0L ? 1 : (d1 == 0L ? 0 : -1));
                if (i2 > 0) {
                    s8d b2 = gg7.w1(i).b2(Long.valueOf(d1));
                    if (b2 != null) {
                        spannableStringBuilder.append((CharSequence) uv2.m(0, b2.first_name, b2.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (O0 = gg7.w1(i).O0(Long.valueOf(-d1))) != null) {
                    spannableStringBuilder.append((CharSequence) O0.title).append((CharSequence) ":\n");
                }
            }
        }
        String I1 = gg7.w1(z77Var.K1).I1(z77Var.k.restriction_reason);
        if (!TextUtils.isEmpty(I1)) {
            spannableStringBuilder.append((CharSequence) I1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = z77Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(z77Var.v);
        return spannableStringBuilder;
    }

    public static wu1 qa(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new wu1(bundle);
    }

    public static wu1 ra(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new wu1(bundle);
    }

    public static long v7(z77 z77Var) {
        long j;
        return (z77Var.k.date + (TimeZone.getDefault().getOffset(1000 * j) / 1000)) / 60;
    }

    public final void A5() {
        if (this.S3 != null) {
            return;
        }
        rs1 rs1Var = new rs1(this, getParentActivity(), this, this.Na);
        this.S3 = rs1Var;
        this.q1.addView(rs1Var, 17, g2i.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void A6(int r30, java.lang.Object... r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.A6(int, java.lang.Object[]):void");
    }

    public final int A7(int i) {
        SparseIntArray sparseIntArray = this.n5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = ae;
            ae = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void A8(int i, int i2, int i3, int i4) {
        char c;
        long j;
        int i5 = (i - i2) - i3;
        ArrayList arrayList = this.E6;
        if (i5 <= i4 && !this.d7) {
            boolean[] zArr = this.Z6;
            boolean z = zArr[0];
            int[] iArr = this.V6;
            int[] iArr2 = this.Y6;
            boolean[] zArr2 = this.a7;
            if (!z) {
                this.d7 = true;
                arrayList.add(Integer.valueOf(this.s6));
                if (this.O6.size() != 0) {
                    gg7 messagesController = getMessagesController();
                    long j2 = this.q6;
                    j = 0;
                    long j3 = this.i7;
                    int i6 = iArr[0];
                    boolean z2 = !zArr2[0];
                    int i7 = iArr2[0];
                    int i8 = this.classGuid;
                    int i9 = this.k4;
                    long j4 = this.w4;
                    int i10 = this.G4;
                    int i11 = this.s6;
                    c = 0;
                    this.s6 = i11 + 1;
                    messagesController.j3(j2, j3, false, 50, i6, 0, z2, i7, i8, 0, i9, j4, i10, i11, this.B4);
                } else {
                    c = 0;
                    j = 0;
                    gg7 messagesController2 = getMessagesController();
                    long j5 = this.q6;
                    long j6 = this.i7;
                    boolean z3 = !zArr2[0];
                    int i12 = iArr2[0];
                    int i13 = this.classGuid;
                    int i14 = this.k4;
                    long j7 = this.w4;
                    int i15 = this.G4;
                    int i16 = this.s6;
                    this.s6 = i16 + 1;
                    messagesController2.j3(j5, j6, false, 50, 0, 0, z3, i12, i13, 0, i14, j7, i15, i16, this.B4);
                }
            } else {
                c = 0;
                j = 0;
                if (this.i7 != 0 && !zArr[1]) {
                    this.d7 = true;
                    arrayList.add(Integer.valueOf(this.s6));
                    gg7 messagesController3 = getMessagesController();
                    long j8 = this.i7;
                    int i17 = iArr[1];
                    boolean z4 = !zArr2[1];
                    int i18 = iArr2[1];
                    int i19 = this.classGuid;
                    int i20 = this.k4;
                    long j9 = this.w4;
                    int i21 = this.G4;
                    int i22 = this.s6;
                    this.s6 = i22 + 1;
                    messagesController3.j3(j8, 0L, false, 50, i17, 0, z4, i18, i19, 0, i20, j9, i21, i22, this.B4);
                }
            }
        } else {
            c = 0;
            j = 0;
        }
        if (i3 > 0 && !this.h8 && i2 <= 10) {
            int i23 = (this.i7 > j ? 1 : (this.i7 == j ? 0 : -1));
            int[] iArr3 = this.X6;
            int[] iArr4 = this.W6;
            boolean[] zArr3 = this.b7;
            if (i23 != 0 && !zArr3[1]) {
                arrayList.add(Integer.valueOf(this.s6));
                gg7 messagesController4 = getMessagesController();
                long j10 = this.i7;
                int i24 = iArr4[1];
                int i25 = iArr3[1];
                int i26 = this.classGuid;
                int i27 = this.k4;
                long j11 = this.w4;
                int i28 = this.G4;
                int i29 = this.s6;
                this.s6 = i29 + 1;
                messagesController4.j3(j10, 0L, false, 50, i24, 0, true, i25, i26, 1, i27, j11, i28, i29, this.B4);
                this.h8 = true;
            } else if (!zArr3[c]) {
                arrayList.add(Integer.valueOf(this.s6));
                gg7 messagesController5 = getMessagesController();
                long j12 = this.q6;
                long j13 = this.i7;
                int i30 = iArr4[c];
                int i31 = iArr3[c];
                int i32 = this.classGuid;
                int i33 = this.k4;
                long j14 = this.w4;
                int i34 = this.G4;
                int i35 = this.s6;
                this.s6 = i35 + 1;
                messagesController5.j3(j12, j13, false, 50, i30, 0, true, i31, i32, 1, i33, j14, i34, i35, this.B4);
                this.h8 = true;
            }
        }
    }

    public final void A9(long j, boolean z) {
        if (!this.a5.isEmpty()) {
            SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
            edit.putInt("pin_" + this.q6, ((Integer) this.a5.get(0)).intValue()).commit();
            this.a5.clear();
            this.c5.clear();
            this.e5 = 0;
            this.i5 = 0;
            this.j5 = 0;
            Bd(0, true);
        }
        if (gd2.p0(this.e) && gd2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                wi7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new zg7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().h0(j, 0, getMessagesController().n1(-this.e.id));
                getMessagesController().m4.t(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.q6, z);
            wi7 messagesStorage2 = getMessagesStorage();
            long j2 = this.q6;
            messagesStorage2.getClass();
            messagesStorage2.L(new yh7(messagesStorage2, j2, (byte) 0));
            r5f r5fVar = getMessagesController().m4;
            r5fVar.getClass();
            pm.h3(new lp2((Object) r5fVar, -this.q6, true, (byte) 6));
        }
        this.j6.put(j, 0);
        z7f z7fVar = this.k2;
        if (z7fVar != null) {
            z7fVar.setAllTopicsHidden(false);
        }
        if (j == this.w4) {
            R5(false, null);
            this.H0.J(false);
        }
    }

    public final void Aa(long j, final z77 z77Var, int i, final long j2, final int i2, final int i3, final z77 z77Var2) {
        int i4 = i;
        final iqb O0 = getMessagesController().O0(Long.valueOf(j));
        final ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.o1(O0);
        tLMethod.msg_id = i4;
        if (n21.a) {
            qe4.b("getDiscussionMessage chat = " + O0.id + " msg_id = " + i4);
        }
        this.yd = 0;
        this.zd = false;
        this.Bd = null;
        this.Cd = null;
        jr1 jr1Var = this.E0;
        if (jr1Var != null) {
            jr1Var.n1();
        }
        if (this.xd != -1) {
            getConnectionsManager().cancelRequest(this.xd, false);
        }
        if (this.wd != -1) {
            getConnectionsManager().cancelRequest(this.wd, false);
        }
        if (z77Var2 != null) {
            i4 = z77Var2.j1();
        }
        this.yd = i4;
        this.zd = false;
        this.Ad = System.currentTimeMillis();
        jr1 jr1Var2 = this.E0;
        if (jr1Var2 != null) {
            jr1Var2.n1();
        }
        final int i5 = this.ud + 1;
        this.ud = i5;
        this.wd = getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, jxb jxbVar) {
                final wu1 wu1Var = wu1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final z77 z77Var3 = z77Var2;
                final x9e x9eVar = tLMethod;
                final iqb iqbVar = O0;
                final z77 z77Var4 = z77Var;
                pm.h3(new xi1(wu1Var, new Runnable(i6, i7, j3, tLObject, i8, z77Var3, x9eVar, iqbVar, z77Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final z77 f;
                    public final x9e h;
                    public final iqb n;
                    public final z77 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = z77Var3;
                        this.h = x9eVar;
                        this.n = iqbVar;
                        this.r = z77Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final wu1 wu1Var2 = wu1.this;
                        if (this.b != wu1Var2.ud) {
                            return;
                        }
                        wu1Var2.wd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof jmd) {
                            wu1Var2.Bd = (jmd) tLObject2;
                            wu1Var2.getMessagesController().o4(wu1Var2.Bd.users, false);
                            wu1Var2.getMessagesController().h4(wu1Var2.Bd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        jmd jmdVar = wu1Var2.Bd;
                        if (jmdVar != null && jmdVar.messages != null) {
                            for (int i10 = 0; i10 < wu1Var2.Bd.messages.size(); i10++) {
                                fac facVar = wu1Var2.Bd.messages.get(i10);
                                if (!(facVar instanceof uhc)) {
                                    arrayList.add(facVar);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final z77 z77Var5 = this.f;
                        final x9e x9eVar2 = this.h;
                        final iqb iqbVar2 = this.n;
                        final z77 z77Var6 = this.r;
                        if (size > 0) {
                            fac facVar2 = (fac) arrayList.get(0);
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.peer = wu1Var2.getMessagesController().p1(facVar2.peer_id);
                            tLMethod2.msg_id = facVar2.id;
                            tLMethod2.offset_date = 0;
                            tLMethod2.limit = 30;
                            if (i12 > 0) {
                                tLMethod2.offset_id = i12;
                                tLMethod2.add_offset = -15;
                            } else {
                                if (i11 == 0) {
                                    i9 = 1;
                                } else {
                                    i9 = i11;
                                }
                                tLMethod2.offset_id = i9;
                                tLMethod2.add_offset = -20;
                            }
                            final int i13 = wu1Var2.vd + 1;
                            wu1Var2.vd = i13;
                            wu1Var2.xd = wu1Var2.getConnectionsManager().sendRequest(tLMethod2, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, jxb jxbVar2) {
                                    pm.h3(new kp1(wu1.this, i13, tLObject3, jxbVar2, i11, z77Var5, x9eVar2, iqbVar2, i12, z77Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        wu1Var2.ab(wu1Var2.Bd, wu1Var2.Cd, i11, z77Var5, x9eVar2, iqbVar2, i12, z77Var6);
                    }
                }, (byte) 14));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.wd, this.classGuid);
    }

    public final boolean Ab() {
        xr1 xr1Var = this.e0;
        if (xr1Var != null && xr1Var.d1() && !this.e0.g1 && !MediaController.x().J()) {
            this.t5 = true;
            xr1 xr1Var2 = this.e0;
            this.u5 = xr1Var2.S;
            this.v5 = xr1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final boolean Ac() {
        xr1 xr1Var = this.e0;
        if (xr1Var != null && xr1Var.getVisibility() == 0) {
            SharedPreferences g1 = gg7.g1();
            if (!g1.getBoolean("gifhint", false)) {
                g1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.x2 == null) {
                    if (!this.y5) {
                        xr1 xr1Var2 = this.e0;
                        if (xr1Var2 != null) {
                            xr1Var2.b0();
                            cw6.e0(xr1Var2.U).Z0(true, true, false, 0);
                            ny1 ny1Var = xr1Var2.Y0;
                            ny1Var.J(false, false);
                            ny1Var.O(false, false);
                            ny1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        st1 st1Var = this.q1;
                        int indexOfChild = st1Var.indexOfChild(this.Y);
                        if (indexOfChild != -1) {
                            xr1 xr1Var3 = this.e0;
                            xr1Var3.b0();
                            cw6.e0(xr1Var3.U).Z0(true, true, false, 0);
                            ny1 ny1Var2 = xr1Var3.Y0;
                            ny1Var2.J(false, false);
                            ny1Var2.O(false, false);
                            ny1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.P2 = view;
                            view.setBackgroundResource(2131232705);
                            int i = indexOfChild + 1;
                            st1Var.addView(this.P2, i, g2i.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            wj5 D4 = D4(310.0f, 3, i, false);
                            this.x2 = D4;
                            D4.d = 2300L;
                            D4.v(rf6.M0(2131743681, null));
                            this.P2.setAlpha(0.0f);
                            this.P2.animate().alpha(1.0f).setDuration(300L).start();
                            View emojiButton = this.e0.getEmojiButton();
                            if (emojiButton != null) {
                                this.x2.A(emojiButton, true);
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void Ad(boolean z) {
        boolean z2;
        Object[] objArr;
        Object[] objArr2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Integer num;
        boolean z8;
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        float f6;
        int i2;
        float f7;
        float f8;
        float f9;
        int i3;
        Integer num2;
        Integer num3;
        Integer num4;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        if ((!u8() || this.B4) && this.e3 != null) {
            if (!this.l6) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (this.a5.size() > 1 && !this.b3) {
                objArr = 1;
            } else {
                objArr = null;
            }
            if (this.e3.getTag() != null) {
                objArr2 = 1;
            } else {
                objArr2 = null;
            }
            if (this.d3.getTag() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.c3.getTag() != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (objArr == null && !this.Lc && !this.b3) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (objArr != null && !this.Lc && !this.b3) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.Lc && !this.b3) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (objArr2 == objArr && z3 == z7 && z4 == z5) {
                z8 = false;
            } else {
                AnimatorSet animatorSet = this.f3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.f3 = null;
                }
                if (z2) {
                    if (objArr != null) {
                        this.e3.setVisibility(0);
                    } else if (z5) {
                        this.c3.setVisibility(0);
                    }
                    if (z7) {
                        this.d3.setVisibility(0);
                        this.d3.setAlpha(0.0f);
                        this.d3.setScaleX(0.4f);
                        this.d3.setScaleY(0.4f);
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.f3 = animatorSet2;
                    ImageView imageView = this.e3;
                    Property property = View.ALPHA;
                    if (z6) {
                        f10 = 1.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, property, f10);
                    ImageView imageView2 = this.e3;
                    Property property2 = View.SCALE_X;
                    if (z6) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.4f;
                    }
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property2, f11);
                    ImageView imageView3 = this.e3;
                    Property property3 = View.SCALE_Y;
                    if (z6) {
                        f12 = 1.0f;
                    } else {
                        f12 = 0.4f;
                    }
                    z8 = false;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView3, property3, f12);
                    ImageView imageView4 = this.c3;
                    if (z5) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    num = 1;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView4, property, f13);
                    ImageView imageView5 = this.c3;
                    if (z5) {
                        f14 = 1.0f;
                    } else {
                        f14 = 0.4f;
                    }
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(imageView5, property2, f14);
                    ImageView imageView6 = this.c3;
                    if (z5) {
                        f15 = 1.0f;
                    } else {
                        f15 = 0.4f;
                    }
                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(imageView6, property3, f15);
                    RadialProgressView radialProgressView = this.d3;
                    if (!z7) {
                        f16 = 0.0f;
                    } else {
                        f16 = 1.0f;
                    }
                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(radialProgressView, property, f16);
                    RadialProgressView radialProgressView2 = this.d3;
                    if (!z7) {
                        f17 = 0.4f;
                    } else {
                        f17 = 1.0f;
                    }
                    ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(radialProgressView2, property2, f17);
                    RadialProgressView radialProgressView3 = this.d3;
                    if (!z7) {
                        f18 = 0.4f;
                    } else {
                        f18 = 1.0f;
                    }
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(radialProgressView3, property3, f18));
                    this.f3.setInterpolator(t43.h);
                    this.f3.setDuration(360L);
                    this.f3.addListener(new yp1(this, z5, z6, z7));
                    this.f3.start();
                } else {
                    num = 1;
                    z8 = false;
                    ImageView imageView7 = this.c3;
                    if (z5) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    imageView7.setAlpha(f);
                    ImageView imageView8 = this.c3;
                    if (z5) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.4f;
                    }
                    imageView8.setScaleX(f2);
                    ImageView imageView9 = this.c3;
                    if (z5) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.4f;
                    }
                    imageView9.setScaleY(f3);
                    ImageView imageView10 = this.c3;
                    if (z5) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    imageView10.setVisibility(i);
                    ImageView imageView11 = this.e3;
                    if (z6) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    imageView11.setAlpha(f4);
                    ImageView imageView12 = this.e3;
                    if (z6) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.4f;
                    }
                    imageView12.setScaleX(f5);
                    ImageView imageView13 = this.e3;
                    if (z6) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.4f;
                    }
                    imageView13.setScaleY(f6);
                    ImageView imageView14 = this.e3;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    imageView14.setVisibility(i2);
                    RadialProgressView radialProgressView4 = this.d3;
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    radialProgressView4.setAlpha(f7);
                    RadialProgressView radialProgressView5 = this.d3;
                    if (z7) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.4f;
                    }
                    radialProgressView5.setScaleX(f8);
                    RadialProgressView radialProgressView6 = this.d3;
                    if (z7) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.4f;
                    }
                    radialProgressView6.setScaleY(f9);
                    RadialProgressView radialProgressView7 = this.d3;
                    if (z7) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    radialProgressView7.setVisibility(i3);
                }
                ImageView imageView15 = this.c3;
                if (z5) {
                    num2 = num;
                } else {
                    num2 = null;
                }
                imageView15.setTag(num2);
                ImageView imageView16 = this.e3;
                if (objArr != null) {
                    num3 = num;
                } else {
                    num3 = null;
                }
                imageView16.setTag(num3);
                RadialProgressView radialProgressView8 = this.d3;
                if (z7) {
                    num4 = num;
                } else {
                    num4 = null;
                }
                radialProgressView8.setTag(num4);
            }
            if (this.S2 != null) {
                if (u8() && !this.B4) {
                    boolean z9 = z8;
                    this.S2.c(z9 ? 1 : 0, 1, z9);
                    return;
                }
                this.S2.c((this.a5.size() - 1) - Collections.binarySearch(this.a5, Integer.valueOf(this.e5), Comparator$CC.reverseOrder()), this.a5.size(), z2);
            }
        }
    }

    @Override
    public final boolean B() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void B5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Rc > 1000) {
            z = true;
        }
        om1 om1Var = this.Sc;
        pm.r(om1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        pm.i3(om1Var, j);
    }

    public final void B6(java.lang.Object... r90) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.B6(java.lang.Object[]):void");
    }

    public final float B7(float f) {
        wu1 wu1Var = this.Ma;
        if (wu1Var != null) {
            this = wu1Var;
        }
        xz1 xz1Var = this.f1;
        if (xz1Var == null) {
            return 0.0f;
        }
        return xz1Var.c(f);
    }

    public final void B8(wk wkVar, Runnable runnable) {
        if (!this.isFinished) {
            if (wk.n(l0b.u(this.currentAccount, wkVar.a).m()).b < wkVar.b) {
                xk xkVar = wkVar.a;
                if (xkVar == xk.a) {
                    new c2b(getParentActivity(), getResourceProvider(), wkVar.a(), 13, xq4.h(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (xkVar == xk.b) {
                    new yoe(getParentActivity(), getResourceProvider(), wkVar, null).show();
                    return;
                } else {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void B9(izb izbVar) {
        long j;
        s8d s8dVar = this.b2.getAdapter().A0;
        int i = this.currentAccount;
        s8d s8dVar2 = this.f;
        if (s8dVar2 != null) {
            j = s8dVar2.id;
        } else {
            j = this.e.id;
        }
        m8g b = m8g.b(i, j, s8dVar.id, izbVar.text, izbVar.url, 1, 0, t7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().m(b) != null) {
            return;
        }
        String I1 = gg7.w1(this.currentAccount).I1(s8dVar.restriction_reason);
        if (!TextUtils.isEmpty(I1)) {
            gg7.w1(this.currentAccount);
            gg7.k5(I1, this);
            return;
        }
        cy0 cy0Var = new cy0(getParentActivity(), getResourceProvider());
        cy0Var.B(false);
        cy0Var.F0 = true;
        cy0Var.p0 = getParentActivity();
        cy0Var.x(this, b);
        cy0Var.show();
    }

    public final void Ba(boolean z) {
        CharSequence M0;
        if (!i8() && !I7()) {
            int i = 0;
            boolean z2 = false;
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.t6;
                    if (i3 >= sparseArrayArr[i2].size()) {
                        break;
                    }
                    z77 z77Var = (z77) sparseArrayArr[i2].valueAt(i3);
                    if (z77Var.Q4()) {
                        i = 3;
                    } else if (z77Var.g4()) {
                        if (z77Var.m4()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (z77Var.N3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            ie2 ie2Var = this.Ha;
            if (ie2Var != null && ie2Var.d()) {
                this.Ha.setHiddenByScroll(true);
            }
            Bundle l = of4.l(3, "onlySelect", "dialogsType", true);
            l.putInt("messagesCount", this.z6);
            l.putInt("hasPoll", i);
            l.putBoolean("hasInvoice", z2);
            l.putBoolean("canSelectTopics", true);
            jl3 jl3Var = new jl3(l);
            jl3Var.H2 = this;
            presentFragment(jl3Var);
            return;
        }
        if (i8()) {
            if (a() > 0) {
                M0 = rf6.M0(2131750452, null);
            } else if (gd2.T(this.e) && !this.e.megagroup) {
                M0 = rf6.M0(2131750454, null);
            } else {
                M0 = rf6.M0(2131750453, null);
            }
        } else {
            M0 = rf6.M0(2131750455, null);
        }
        if (z) {
            wj5 wj5Var = this.D2;
            if (wj5Var == null) {
                int indexOfChild = this.q1.indexOfChild(this.Y);
                if (indexOfChild != -1) {
                    wj5Var = D4(310.0f, 1, indexOfChild + 1, false);
                    this.D2 = wj5Var;
                } else {
                    return;
                }
            }
            wj5Var.v(M0);
            this.D2.A(this.actionBar.getActionMode().i(11), true);
            return;
        }
        wj5 wj5Var2 = this.E2;
        if (wj5Var2 == null) {
            int indexOfChild2 = this.q1.indexOfChild(this.Y);
            if (indexOfChild2 == -1) {
                return;
            }
            wj5Var2 = D4(310.0f, 3, indexOfChild2 + 1, false);
            this.E2 = wj5Var2;
        }
        wj5Var2.v(M0);
        this.E2.A(this.i1.getForwardButton(), true);
    }

    public final int Bb(defpackage.z77 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.Bb(z77):int");
    }

    public final void Bc() {
        lqb lqbVar = this.y8;
        if (lqbVar != null && !this.N5) {
            iqb iqbVar = this.e;
            if (iqbVar.creator && iqbVar.megagroup && !iqbVar.gigagroup && lqbVar.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                pm.i3(new i00(this, (byte) 6), 1000L);
            }
        }
    }

    public final void Bd(int r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.Bd(int, boolean):void");
    }

    @Override
    public final boolean C(int[] iArr) {
        az1 az1Var;
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            RectF rectF = xr1Var.Y7;
            int[] iArr2 = xr1Var.c8;
            if (!xr1Var.G7 && (az1Var = xr1Var.d2) != null && az1Var.isShown() && xr1Var.d2.getWidth() > 0) {
                xr1Var.d2.getLocationInWindow(iArr2);
                iArr[0] = (int) ((xr1Var.d2.getWidth() / 2.0f) + iArr2[0]);
                iArr[1] = (int) ((xr1Var.d2.getHeight() / 2.0f) + iArr2[1]);
                return true;
            } else if (xr1Var.e3(!xr1Var.G7)) {
                xr1Var.getLocationInWindow(iArr2);
                iArr[0] = (int) (rectF.centerX() + iArr2[0]);
                iArr[1] = (int) (rectF.centerY() + iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final void C5() {
        int C7 = (int) (C7(v7f.c) + this.Y.getInputBubbleHeight() + this.w.d() + pm.M(9.0f) + pm.M(7.0f));
        this.d0.setFadeZoneBottom(C7);
        int b = o3i.b(pm.M(36.0f) + (this.q1.getMeasuredHeight() - C7), 0, this.q1.getMeasuredHeight());
        int measuredWidth = this.q1.getMeasuredWidth();
        Rect rect = ie;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.jb, this.E0.getMeasuredWidth(), pm.M(36.0f) + ((this.E0.getMeasuredHeight() - this.kb) - C7));
    }

    public final void C6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        wu1 wu1Var;
        int i2;
        wu1 wu1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && wu1Var2.y5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    gba gbaVar = (gba) arrayList3.get(i3);
                    if (gbaVar.m == null && gbaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((gba) arrayList3.get(0)).d)) {
                    fba d = fba.d(((gba) arrayList3.get(0)).d, wu1Var2.q6, wu1Var2.K5, wu1Var2.q4, null, false, ((gba) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    d.K = wu1Var2.h7();
                    hba.B(wu1Var2.currentAccount).q0(d);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                gba gbaVar2 = (gba) arrayList3.get(i4);
                if (gbaVar2.m != null && gbaVar2.k == null) {
                    l5 accountInstance = wu1Var2.getAccountInstance();
                    pmb pmbVar = gbaVar2.m;
                    HashMap hashMap = gbaVar2.n;
                    int i5 = i4;
                    hba.R(i, wu1Var2.q6, 0L, wu1Var2.t7(), accountInstance, wu1Var2.I5, wu1Var2.K5, wu1Var2.q4, wu1Var2.h7(), pmbVar, null, hashMap, wu1Var2, z);
                    arrayList2 = arrayList;
                    wu1Var = wu1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    wu1Var = wu1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                wu1Var2 = wu1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            wu1 wu1Var3 = wu1Var2;
            if (!arrayList4.isEmpty()) {
                wu1Var3.N6(((gba) arrayList4.get(0)).d, ((gba) arrayList4.get(0)).i);
                hba.W(wu1Var3.getAccountInstance(), arrayList4, wu1Var3.q6, wu1Var3.K5, wu1Var3.q4, null, wu1Var3.I5, false, true, wu1Var3.M5, null, z, i, 0, ((gba) arrayList4.get(0)).t, null, wu1Var3.h7(), 0L, false, 0L, wu1Var3.t7(), wu1Var3.D5, null, false);
                K4();
                if (i != 0) {
                    int i6 = this.l4;
                    if (i6 == -1) {
                        this.l4 = 0;
                        i6 = 0;
                    }
                    this.l4 = arrayList.size() + i6;
                    Hd(true);
                }
            }
        }
    }

    public final float C7(v7f v7fVar) {
        float f;
        z7f z7fVar = this.k2;
        if (z7fVar != null) {
            float M = pm.M(7.0f);
            float h = z7fVar.h(v7fVar);
            if (v7fVar == v7f.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (pm.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void C8(TLRPC.Document document) {
        this.Q4.put(document, 0);
        hba.B(this.currentAccount).t0(document, null, this.q6, null, null, null, this.I5, null, true, 0, 0, false, null, h7(), 0L, t7(), this.D5);
    }

    public final void C9(final ArrayList arrayList, jmd jmdVar, final pnd pndVar, iqb iqbVar, x9e x9eVar, final int i, z77 z77Var, int i2, int i3, z77 z77Var2) {
        boolean z;
        int i4;
        ygc ygcVar;
        fhc fhcVar;
        fhc fhcVar2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && jmdVar != null) {
            this.zd = true;
            this.E0.n1();
            Bundle bundle = new Bundle();
            final long E0 = z77.E0(((z77) arrayList.get(0)).k);
            bundle.putLong("chat_id", -E0);
            bundle.putInt("message_id", Math.max(1, jmdVar.read_inbox_max_id));
            bundle.putInt("unread_count", jmdVar.unread_count);
            if (pndVar != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            wu1 wu1Var = new wu1(bundle);
            wu1Var.cc(arrayList, iqbVar, x9eVar.msg_id, jmdVar.read_inbox_max_id, jmdVar.read_outbox_max_id, null);
            if (i != 0) {
                wu1Var.k8 = i;
            }
            if (z77Var != null && (fhcVar = z77Var.k.replies) != null && (fhcVar2 = wu1Var.q4.k.replies) != null) {
                fhcVar.replies = fhcVar2.replies;
            }
            if (z77Var != null && (ygcVar = z77Var.k.reactions) != null) {
                wu1Var.q4.k.reactions = ygcVar;
            }
            jt6 jt6Var = new jt6(this, new boolean[]{false}, i2, wu1Var, (byte) 12);
            if (pndVar != null) {
                if (!pndVar.messages.isEmpty()) {
                    for (int size = pndVar.messages.size() - 1; size >= 0; size--) {
                        fac facVar = pndVar.messages.get(size);
                        int i6 = facVar.id;
                        i4 = i3;
                        if (i6 > i4 && !facVar.out) {
                            i5 = i6;
                            break;
                        }
                    }
                }
                i4 = i3;
                final int classGuid = wu1Var.getClassGuid();
                ws7.f(this.currentAccount).a(new sq1(this, classGuid, jt6Var, wu1Var), ws7.C);
                final int i7 = i4;
                Utilities.d.b(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        wu1 wu1Var2 = wu1.this;
                        gg7 messagesController = wu1Var2.getMessagesController();
                        pnd pndVar2 = pndVar;
                        int size2 = pndVar2.messages.size();
                        int i10 = i;
                        if (i10 > 0) {
                            i8 = i10;
                        } else {
                            i8 = i7;
                        }
                        if (i10 > 0) {
                            i9 = 3;
                        } else {
                            i9 = 2;
                        }
                        int i11 = i9;
                        messagesController.Z3(pndVar2, size2, E0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((z77) c50.g(1, arrayList)).j1(), 1, false, 0, true, wu1Var2.B4, null);
                    }
                });
                return;
            }
            jt6Var.run();
            return;
        }
        this.yd = 0;
        this.zd = false;
        this.E0.n1();
        if (z77Var2 != null) {
            Ga(z77Var2);
        } else if (getParentActivity() != null) {
            j41.b0(this).t(rf6.M0(2131752259, null), this.Na).j();
        }
    }

    public final void Ca(int i) {
        boolean z;
        khd khdVar;
        z77 z77Var;
        d87 d87Var = this.C5;
        if (d87Var != null && this.ob == null) {
            bnc bncVar = null;
            if (d87Var.c != null) {
                int i2 = this.currentAccount;
                tcd tcdVar = this.d6;
                CharSequence fieldText = this.e0.getFieldText();
                z77 z77Var2 = this.K5;
                if (z77Var2 == this.q4) {
                    z77Var = null;
                } else {
                    z77Var = z77Var2;
                }
                d87Var.e(i2, tcdVar, fieldText, z77Var, this.I5, this.M5);
            }
            if (!this.C5.c()) {
                this.ic = this.e0.r3;
                Context context = this.q1.getContext();
                en0 en0Var = this.Z8;
                d87 d87Var2 = this.C5;
                s8d s8dVar = this.f;
                iqb iqbVar = this.e;
                int i3 = this.currentAccount;
                uu1 uu1Var = this.Na;
                nu1 nu1Var = this.I5;
                if (nu1Var != null && nu1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                qs1 qs1Var = new qs1(this, context, this, en0Var, d87Var2, s8dVar, iqbVar, i3, uu1Var, i, z);
                this.ob = qs1Var;
                this.C5.x = qs1Var;
                lqb lqbVar = this.y8;
                if (lqbVar != null) {
                    bncVar = lqbVar.default_send_as;
                }
                if (bncVar == null && (khdVar = this.Qa) != null && !khdVar.peers.isEmpty()) {
                    bncVar = this.Qa.peers.get(0).peer;
                }
                this.ob.setSendAsPeer(bncVar);
                w5();
                this.q1.addView(this.ob);
                if (this.ic) {
                    xr1 xr1Var = this.e0;
                    xr1Var.X0 = true;
                    ny1 ny1Var = xr1Var.Y0;
                    if (ny1Var != null) {
                        ny1Var.s(true);
                    }
                    this.e0.o2();
                    this.W3 = true;
                }
                pm.l3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void Cb() {
        Db(false, null);
    }

    public final void Cc(z77 z77Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        c41 G = j41.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new cm1(this, i);
        G.k(true);
        this.Z3 = z77Var;
        this.a4 = i;
    }

    public final void Cd() {
        z77 z77Var;
        fac facVar;
        fyb fybVar;
        if (this.B4 && !this.c5.isEmpty() && this.a5.size() == 1 && ((Integer) this.a5.get(0)).intValue() == b() + 1) {
            z77Var = (z77) this.c5.get(this.a5.get(0));
        } else {
            z77Var = null;
        }
        this.r4 = z77Var;
        if (this.B4 && z77Var != null && (facVar = z77Var.k) != null && (fybVar = this.v4) != null && !z77.L5(fybVar.from_id, facVar.from_id)) {
            iqb iqbVar = this.e;
            bnc bncVar = this.r4.k.from_id;
            if (iqbVar == null) {
                if (bncVar == null) {
                    return;
                }
            } else if (bncVar != null) {
                if (gd2.T(iqbVar) && (bncVar instanceof snc)) {
                    if (iqbVar.id == bncVar.channel_id) {
                        return;
                    }
                } else if (!gd2.T(iqbVar) && (bncVar instanceof unc) && iqbVar.id == bncVar.chat_id) {
                    return;
                }
            }
            this.r4 = null;
        }
    }

    public final wj5 D4(float f, int i, int i2, boolean z) {
        long j;
        wj5 wj5Var = new wj5(getParentActivity(), i);
        wj5Var.r(true);
        wj5Var.h = pm.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        wj5Var.d = j;
        wj5Var.a0 = true;
        wj5Var.e = true;
        wj5Var.j(z);
        wj5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        wj5Var.y0 = pm.M(4.0f);
        wj5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        wj5Var.l(this.P, null);
        FrameLayout.LayoutParams e = g2i.e(-1, 150, 55);
        st1 st1Var = this.q1;
        if (i2 >= 0) {
            st1Var.addView(wj5Var, i2, e);
            return wj5Var;
        }
        st1Var.addView(wj5Var, e);
        return wj5Var;
    }

    public final void D5() {
        int i;
        if (this.t1 != null) {
            float actionModeFactor = (1.0f - this.Qd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float V1 = pm.V1(0.95f, 1.0f, actionModeFactor);
            this.t1.setScaleX(V1);
            this.t1.setScaleY(V1);
            this.t1.setAlpha(actionModeFactor);
            fr1 fr1Var = this.t1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            fr1Var.setVisibility(i);
        }
    }

    public final void D6(View view) {
        E6(view, false);
    }

    public final u77 D7(z77 z77Var) {
        if (z77Var.h1() != 0) {
            u77 u77Var = (u77) this.U6.f(z77Var.h1());
            if (u77Var == null || (u77Var.d.size() > 1 && u77Var.e(z77Var) != null)) {
                return u77Var;
            }
            return null;
        }
        return null;
    }

    public final void D8(TLRPC.Document document) {
        this.Q4.put(document, 0);
        hba.B(this.currentAccount).t0(document, null, this.q6, null, null, null, this.I5, null, true, 0, 0, false, null, h7(), 0L, t7(), this.D5);
    }

    public final void D9(long j, long j2) {
        kr0.b(this.currentAccount).i(j, j2, false);
        this.Xc = null;
    }

    public final void Da(String str, boolean z) {
        boolean z2;
        vr1 vr1Var;
        t7 t7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                k6();
                wj5 wj5Var = this.O1;
                if (wj5Var != null && wj5Var.c0) {
                    wj5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                wj5 wj5Var2 = this.P1;
                if (wj5Var2 != null && wj5Var2.c0) {
                    wj5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    pm.i3(new am1(this, str, (byte) 3), 200L);
                    return;
                }
                this.N3 = str;
                this.M3 = str;
                boolean contains = str.contains("@");
                k5(true);
                if (!this.actionBar.r0) {
                    this.Qd.a(true, true);
                    t7 t7Var2 = this.n0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    s6 s6Var = this.k0;
                    if (s6Var != null) {
                        s6Var.e(8);
                    }
                    fr2 fr2Var = this.j0;
                    if (fr2Var != null) {
                        fr2Var.b(false);
                    }
                    if ((this.w4 == 0 || (i = this.k4) == 3 || i == 8) && (t7Var = this.o0) != null) {
                        t7Var.setVisibility(0);
                    }
                    t7 t7Var3 = this.t0;
                    if (t7Var3 != null && this.ta) {
                        t7Var3.setVisibility(8);
                    }
                    s6 s6Var2 = this.u0;
                    if (s6Var2 != null && this.ua) {
                        s6Var2.e(8);
                    }
                    t7 t7Var4 = this.p0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = this.q0;
                    if (t7Var5 != null) {
                        t7Var5.setVisibility(8);
                    }
                    this.v0 = true;
                    Id(0, 0, -1);
                    hd(false);
                }
                gs1 gs1Var = this.H1;
                if (gs1Var != null && gs1Var.I > 0.5f) {
                    gs1Var.g(false);
                }
                ImageView imageView = this.m3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!gd2.V(this.e) || !gd2.t0(this.e) || this.N3 == null)) {
                    this.K1 = (byte) 0;
                } else {
                    this.K1 = (byte) 2;
                }
                this.p5 = false;
                int i2 = this.h4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    qi5.a(i3).b(3).a();
                } else {
                    qi5 a = qi5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                tr1 tr1Var = this.J1;
                if (tr1Var != null) {
                    tr1Var.h.clear();
                }
                t7 t7Var6 = this.o0;
                if (t7Var6 != null) {
                    this.td = true;
                    t7Var6.H(false);
                    this.td = false;
                }
                t7 t7Var7 = this.o0;
                if (t7Var7 != null) {
                    t7Var7.setSearchFieldCaption(null);
                    this.o0.Q(str, false);
                    this.o0.setSearchFieldHint(rf6.M0(2131745292, null));
                }
                getMediaDataController().b2(this.M3, this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, false, this.J3);
                Bd(0, true);
                this.w2.e(true, true);
                Ec(true);
                vr1 vr1Var2 = this.I1;
                if (vr1Var2 != null) {
                    vr1Var2.b(!contains);
                    Kd();
                }
                if ((contains || z) && this.N3 != null && (vr1Var = this.I1) != null) {
                    int currentPosition = vr1Var.a.getCurrentPosition();
                    byte b = this.K1;
                    if (currentPosition != b) {
                        this.I1.a.f(b, b);
                    }
                }
                qi5.a(this.currentAccount).c(this.N3);
                this.M1.f.O(true);
                View currentView = this.J1.getCurrentView();
                if (currentView instanceof ev1) {
                    ((ev1) currentView).a.Md(this.N3);
                }
            }
        }
    }

    public final void Db(boolean z, zn1 zn1Var) {
        ArrayList arrayList;
        int i;
        if (this.E0.Z1) {
            return;
        }
        jb();
        this.g5 = 0;
        this.Ac = 0;
        this.h5 = false;
        this.x9.e(0);
        if (this.b7[0] && this.g8 == 0 && this.R7 == 0) {
            this.C1.d(false);
            if (this.G0.H0() == 0) {
                this.M9 = false;
                yd();
                ob();
                be(false);
                return;
            }
            this.H0.O();
            ju1 ju1Var = this.vb;
            ju1Var.a = null;
            int i2 = 0;
            while (true) {
                arrayList = this.R6;
                if (i2 >= arrayList.size() || !((z77) arrayList.get(i2)).E4()) {
                    break;
                }
                i2++;
                z = false;
            }
            if (z && arrayList != null && !arrayList.isEmpty() && arrayList.get(i2) != null) {
                long h1 = ((z77) arrayList.get(i2)).h1();
                while (h1 != 0 && (i = i2 + 1) < arrayList.size() && h1 == ((z77) arrayList.get(i)).h1()) {
                    i2 = i;
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                i2 = Math.min(i2, arrayList.size() - 1);
            }
            cs1 cs1Var = this.x9;
            ju1Var.b = i2;
            ju1Var.d = 0;
            boolean z2 = !z;
            ju1Var.c = z2;
            cs1Var.d(i2, 0, z2, true);
            this.M9 = false;
            yd();
            return;
        }
        bf bfVar = this.zc;
        if (bfVar != null) {
            bfVar.dismiss();
        }
        Ad(false);
        if (zn1Var != null) {
            zn1Var.run();
        } else {
            sb();
            bf bfVar2 = new bf(3, this.Na, getParentActivity());
            this.zc = bfVar2;
            bfVar2.setOnCancelListener(this.Va);
            this.zc.r(1000L);
        }
        this.z9 = this.s6;
        this.B9 = false;
        this.A9 = 0;
        this.C9 = false;
        ArrayList arrayList2 = this.E6;
        arrayList2.clear();
        arrayList2.add(Integer.valueOf(this.s6));
        pm.i3(new zn1(this, (byte) 2), 0L);
    }

    public final void Dc(boolean z) {
        boolean z2;
        wz1 wz1Var = this.C1;
        if (wz1Var != null) {
            if (z && !gd2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            wz1Var.e(2, z2, true);
            if (!z) {
                this.a8 = 0;
            }
        }
    }

    public final void Dd(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.F1 > 0 && ((i = this.k4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.C1.e(4, z2, z);
        this.C1.c(4, this.F1, z);
    }

    @Override
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void E4(z77 z77Var, Integer num) {
        z77 z77Var2 = z77Var.C;
        if (z77Var2 != null) {
            int j1 = z77Var2.j1();
            SparseArray sparseArray = this.N6;
            ArrayList arrayList = (ArrayList) sparseArray.get(j1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(j1, arrayList);
            }
            int j12 = z77Var.j1();
            if (!arrayList.contains(Integer.valueOf(j12))) {
                arrayList.add(Integer.valueOf(j12));
            }
            if (num.intValue() != 0) {
                arrayList.remove(num);
            }
        }
    }

    public final void E5() {
        boolean z;
        tr1 tr1Var;
        if (this.Ma != null) {
            return;
        }
        int i = 0;
        if (this.Pd.e >= 1.0f && ((tr1Var = this.J1) == null || tr1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        zpa zpaVar = this.q1.P;
        if (!z) {
            i = 4;
        }
        zpaVar.setVisibility(i);
    }

    public final void E6(View view, boolean z) {
        boolean z2;
        ac(view);
        if (view != this.C1) {
            z2 = true;
        } else {
            z2 = false;
        }
        F6(z, z2, 0.2f);
    }

    public final float E7(hc2 hc2Var, float f) {
        int[] iArr = this.oc;
        hc2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.q1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void E8(TLObject tLObject) {
        if (tLObject instanceof nqd) {
            n2b.v1(getParentActivity(), this.currentAccount, (nqd) tLObject, this.resourceProvider);
        } else if (tLObject instanceof lqd) {
            presentFragment(new m((lqd) tLObject));
        }
    }

    public final void E9(z77 z77Var, Long l, Runnable runnable) {
        l0b.v(this.currentAccount, false).k0(z77Var, l.longValue(), runnable, false);
    }

    public final boolean Ea(String str, hc2 hc2Var, CharacterStyle characterStyle, int i, int i2) {
        wu1 wu1Var;
        hn1 hn1Var;
        boolean z;
        wu1 wu1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        fyb g;
        if (this.e == null || str == null || this.k4 != 0) {
            return false;
        }
        if (hc2Var != null && (characterStyle != null || i2 != 1)) {
            wu1Var = this;
            hn1Var = new hn1(wu1Var, i, i2, characterStyle, hc2Var);
        } else {
            wu1Var = this;
            hn1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (gd2.K(false, wu1Var.e) != null) {
                try {
                    if (be == null) {
                        be = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        ce = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = be.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (gd2.O(wu1Var.e, matcher.group(2))) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.A(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.A(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.A(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g2 = sm8.g(parse);
                                if (intValue != 0 || intValue2 != 0) {
                                    return false;
                                }
                                if (matcher.group(4) != null) {
                                    i3 = Integer.parseInt(matcher.group(3));
                                    parseInt = Integer.parseInt(matcher.group(4));
                                } else {
                                    parseInt = Integer.parseInt(matcher.group(3));
                                    i3 = 0;
                                }
                                if (gd2.c0(wu1Var.e) && i3 != wu1Var.b()) {
                                    return false;
                                }
                                wu1Var.Q7 = true;
                                if (wu1Var.k4 == 2) {
                                    wu1Var.w9.I(parseInt);
                                    wu1Var.finishFragment();
                                    return true;
                                }
                                int V = LaunchActivity.V(parse);
                                wu1Var.X7 = V;
                                if (V >= 0) {
                                    wu1Var.Y7 = parseInt;
                                }
                                wu1Var.Eb(parseInt, i, true, 0, false, 0, num, g2, hn1Var);
                                return true;
                            }
                            wu1Var2 = wu1Var;
                        } catch (Exception e) {
                            e = e;
                            qe4.g(e, true);
                            return z;
                        }
                    } else {
                        wu1Var2 = wu1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = ce.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3) && gd2.O(wu1Var2.e, matcher2.group(2))) {
                                String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    wu1Var2.F8 = queryParameter2;
                                    wu1Var2.h5(true);
                                    return true;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.A(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.A(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.A(parse2.getQueryParameter("comment")).intValue();
                    if (gd2.O(wu1Var2.e, lowerCase) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (wu1Var2.k4 == 2) {
                            wu1Var2.w9.I(intValue3);
                            wu1Var2.finishFragment();
                            return true;
                        }
                        wu1Var2.Eb(intValue3, i, true, 0, false, 0, null, null, hn1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                wu1 wu1Var3 = wu1Var;
                try {
                    Pattern pattern = de;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        de = pattern;
                    }
                    Matcher matcher3 = pattern.matcher(str);
                    if (!matcher3.find(2) || !matcher3.find(3) || matcher3.group(4) != null) {
                        return false;
                    }
                    long parseLong = Long.parseLong(matcher3.group(2));
                    int parseInt2 = Integer.parseInt(matcher3.group(3));
                    if (parseLong != wu1Var3.e.id || parseInt2 == 0) {
                        return false;
                    }
                    Uri parse3 = Uri.parse(str);
                    int intValue6 = Utilities.A(parse3.getQueryParameter("thread")).intValue();
                    int intValue7 = Utilities.A(parse3.getQueryParameter("topic")).intValue();
                    int intValue8 = Utilities.A(parse3.getQueryParameter("comment")).intValue();
                    String queryParameter3 = parse3.getQueryParameter("task");
                    if (queryParameter3 != null) {
                        num2 = Utilities.A(queryParameter3);
                    } else {
                        num2 = null;
                    }
                    byte[] g3 = sm8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (gd2.c0(wu1Var3.e) && (g = wu1Var3.getMessagesController().m4.g(parseLong, parseInt2)) != null) {
                        fyb fybVar = wu1Var3.v4;
                        if (fybVar == null || fybVar.id != g.id) {
                            return false;
                        }
                        return true;
                    }
                    wu1Var3.Q7 = true;
                    if (wu1Var3.k4 == 2) {
                        wu1Var3.w9.I(parseInt2);
                        wu1Var3.finishFragment();
                        return true;
                    }
                    wu1Var3.Eb(parseInt2, i, true, 0, false, 0, num2, g3, hn1Var);
                    return true;
                } catch (Exception e4) {
                    qe4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.A(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.B(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.A(parse4.getQueryParameter("thread")).intValue();
            long j = wu1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                Aa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            wu1 wu1Var4 = wu1Var;
            wu1Var4.Q7 = true;
            if (wu1Var4.k4 == 2) {
                wu1Var4.w9.I(intValue9);
                wu1Var4.finishFragment();
                return true;
            }
            wu1Var4.Eb(intValue9, i, true, 0, false, 0, null, null, hn1Var);
            return true;
        }
    }

    public final void Eb(int r28, int r29, boolean r30, int r31, boolean r32, int r33, java.lang.Integer r34, byte[] r35, java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.Eb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void Ec(boolean z) {
        int i;
        if (this.d4 != null) {
            zn0 zn0Var = this.Pd;
            if (zn0Var.f != z) {
                zn0Var.a(z, true);
                if (!z && this.k4 == 7) {
                    l86 l86Var = (l86) this.e4.getLayoutManager();
                    Object E = this.f4.E((l86Var.M0() + l86Var.K0()) / 2);
                    Object E2 = this.f4.E(l86Var.K0());
                    Object E3 = this.f4.E(l86Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.H0.G();
                        int K0 = this.G0.K0();
                        int M0 = this.G0.M0();
                        int i2 = ((z77) E).k.id;
                        int i3 = ((z77) E2).k.id;
                        int i4 = ((z77) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((z77) G.get(i6)).k.id == i3) {
                                int i7 = this.H0.N + i6;
                                if (K0 <= i7 && M0 >= i7) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    break;
                                }
                            }
                            if (((z77) G.get(i6)).k.id == i4) {
                                int i8 = this.H0.N + i6;
                                if (K0 <= i8 && M0 >= i8) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    break;
                                }
                            }
                            if (((z77) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.G0.g1(this.H0.N + i5, (this.E0.getHeight() - f7((z77) G.get(i5), true)) / 2);
                        }
                    }
                }
                xo xoVar = this.o3;
                if (xoVar != null) {
                    if (zn0Var.f) {
                        i = 2131745347;
                    } else {
                        i = 2131745346;
                    }
                    xoVar.c(rf6.M0(i, null), !rf6.a0, true);
                }
                wj5 wj5Var = this.Q1;
                if (wj5Var != null && wj5Var.c0) {
                    wj5Var.f(true);
                }
                dt1 dt1Var = this.U1;
                if (dt1Var != null && dt1Var.c0) {
                    dt1Var.f(true);
                }
                xr1 xr1Var = this.e0;
                if (xr1Var != null) {
                    xr1Var.P0();
                }
                Jd();
            }
        }
    }

    public final void Ed(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.E1 > 0 && ((i = this.k4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.C1.e(3, z2, z);
        this.C1.c(3, this.E1, z);
    }

    public final void F4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.F4():void");
    }

    public final void F5() {
        float f;
        sx1 sx1Var;
        float inputBubbleHeight = this.Y.getInputBubbleHeight() + pm.M(15.0f) + C7(v7f.c) + this.w.d();
        xr1 xr1Var = this.e0;
        if (xr1Var != null && (sx1Var = xr1Var.q0) != null) {
            sx1Var.setTranslationY(-inputBubbleHeight);
        }
        qr1 qr1Var = this.b2;
        if (qr1Var != null) {
            if (qr1Var.g()) {
                f = pm.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            qr1Var.setTranslationY(f);
        }
    }

    public final void F6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        wz1 wz1Var;
        hc2 hc2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.i9;
        if (view instanceof hc2) {
            hc2 hc2Var2 = (hc2) view;
            hc2Var2.setInvalidatesParent(z3);
            if (z3) {
                tb(hc2Var2);
            }
        }
        this.q1.invalidate();
        this.E0.invalidate();
        AnimatorSet animatorSet = this.o9;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.o9.cancel();
        }
        this.o9 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float max = Math.max(this.g9, f);
        float f2 = 1.0f;
        if (z3) {
            this.j9 = 1.0f;
            this.k9 = 0.0f;
            ValueAnimator valueAnimator = this.rd;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.h9 = true;
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
            if (z) {
                ny9.d(new im1(this, (byte) 1));
            }
        } else {
            float f3 = this.g9;
            this.k9 = f3 / max;
            this.h9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new gn1(this, max, (byte) 0));
        if ((!z3 || z2) && (wz1Var = this.C1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(wz1Var, property, f2));
        }
        this.o9.playTogether(arrayList);
        this.o9.setInterpolator(t43.h);
        this.o9.setDuration(320L);
        View view2 = this.i9;
        if (view2 instanceof hc2) {
            hc2Var = (hc2) view2;
        } else {
            hc2Var = null;
        }
        this.o9.addListener(new ux(this, z3, hc2Var, (byte) 1));
        if (this.i9 != null && this.j9 <= 0.0f) {
            ac(null);
        }
        this.o9.start();
    }

    public final float F7(hc2 hc2Var, float f) {
        int[] iArr = this.oc;
        hc2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.q1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void F8(int i, ArrayList arrayList, String str, String str2, String str3, h4c h4cVar, int[] iArr, trc trcVar, boolean z, bp1 bp1Var) {
        String str4;
        paf pafVar;
        if (this.A5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            zn1 zn1Var = new zn1(this, (byte) 23);
            String[] strArr = paf.d2;
            if (parentActivity == null) {
                pafVar = null;
            } else {
                paf aafVar = new aaf(parentActivity, str, str4, h4cVar, i2, trcVar, zn1Var);
                aafVar.N0(z);
                aafVar.L1 = this;
                aafVar.M1 = bp1Var;
                if (getParentActivity() != null) {
                    showDialog(aafVar);
                }
                pafVar = aafVar;
            }
            dc(pafVar, this.A5);
            pafVar.q0 = false;
            T5(false);
            SharedPreferences sharedPreferences = gg7.w1(this.currentAccount).c4;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                Ud(true);
            }
        }
    }

    public final void F9(jxb jxbVar, y8e y8eVar) {
        sk.c0(this.currentAccount, jxbVar, this, y8eVar, new Object[0]);
    }

    public final void Fa(z77 z77Var) {
        Bundle bundle = new Bundle();
        bnc bncVar = z77Var.k.peer_id;
        long j = bncVar.channel_id;
        if (j != 0) {
            bundle.putLong("chat_id", j);
        } else {
            long j2 = bncVar.chat_id;
            if (j2 != 0) {
                bundle.putLong("chat_id", j2);
            } else {
                long j3 = bncVar.user_id;
                if (j3 != 0) {
                    bundle.putLong("user_id", j3);
                }
            }
        }
        bundle.putInt("message_id", z77Var.Q1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new wu1(bundle));
        }
    }

    public final void Fb(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.Fb(java.lang.CharSequence, boolean):void");
    }

    public final void Fc(kyb kybVar, z77 z77Var, String str, boolean z, long j) {
        String str2;
        s8d b2 = getMessagesController().b2(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
            String M0 = rf6.M0(2131689472, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            if (b2 != null) {
                str3 = uv2.m(0, b2.first_name, b2.last_name);
            }
            bfVar.X = rf6.a0(null, null, 2131752961, str3);
            alertDialog$Builder.j(rf6.M0(2131747363, null), new jp1(this, kybVar, z77Var, str, j));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            showDialog(bfVar);
            return;
        }
        String p = iif.p(b2);
        if (!pm.S1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (b2 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new o8g(str, str2, kybVar.title, kybVar.short_name, z77Var));
                    return;
                }
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        String str6 = kybVar.short_name;
        if (b2 != null && p != null) {
            str3 = p;
        }
        o8g.f0(str, z77Var, parentActivity, str6, str3);
    }

    public final void Fd(boolean z) {
        String M0;
        if (this.k4 != 3 && !iif.w(this.f)) {
            fr1 fr1Var = this.t1;
            if (fr1Var != null && this.w4 != 0) {
                if (this.B4) {
                    Wd();
                } else {
                    boolean z2 = this.z4;
                    z77 z77Var = this.q4;
                    if (z2) {
                        if (z77Var != null && z77Var.I2()) {
                            this.t1.setTitle(rf6.G(this.q4.R1(), "Comments", new Object[0]));
                        } else {
                            this.t1.setTitle(rf6.M0(2131751919, null));
                        }
                    } else if (z77Var != null) {
                        fr1Var.setTitle(rf6.G(z77Var.R1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.u4 != null) {
                if (this.q4.R1() == 0) {
                    if (this.z4) {
                        M0 = rf6.M0(2131747762, null);
                    } else {
                        M0 = rf6.M0(2131747704, null);
                    }
                } else {
                    M0 = rf6.M0(2131751298, null);
                }
                z77 z77Var2 = this.u4;
                z77Var2.k.message = M0;
                z77Var2.v = M0;
                if (z) {
                    this.H0.M(z77Var2, true, false);
                }
            }
        }
    }

    @Override
    public final void G0(float f, int i) {
        if (i == 2 && f == 0.0f) {
            hm8 hm8Var = this.Wd;
            if (hm8Var != null) {
                this.q1.removeView(hm8Var);
                this.Wd = null;
            }
            xr1 xr1Var = this.e0;
            if (xr1Var != null) {
                xr1Var.v1();
            }
        }
    }

    public final void G4(z77 z77Var, z77 z77Var2) {
        long I1 = z77Var.I1();
        if (I1 != 0) {
            bm6 bm6Var = this.T6;
            ArrayList arrayList = (ArrayList) bm6Var.f(I1);
            if (arrayList == null) {
                arrayList = zo6.s(bm6Var, I1);
            }
            arrayList.add(z77Var);
            if (z77Var2 != null) {
                arrayList.remove(z77Var2);
            }
        }
    }

    public final void G5() {
        float d;
        boolean z;
        if (this.E0 != null) {
            if (this.yb && this.Ma == null) {
                d = pm.n;
            } else {
                d = this.w.d() + C7(v7f.c) + pm.M(16.0f) + this.kb + this.Jd;
            }
            int i = (int) this.Y9;
            z7f z7fVar = this.k2;
            if (z7fVar != null) {
                z7fVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            jt2 jt2Var = this.D0;
            if (!this.E0.Z1 && this.Nb == 0) {
                z = true;
            } else {
                z = false;
            }
            jr1 jr1Var = (jr1) jt2Var.b;
            int i2 = (int) d;
            int paddingTop = jr1Var.getPaddingTop();
            int paddingBottom = jr1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = jr1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = jr1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        pm.K(jr1Var, new ze(jt2Var, i3, (byte) 27));
                    }
                }
                jr1Var.setPadding(jr1Var.getPaddingLeft(), i, jr1Var.getPaddingRight(), i2);
            }
            tz1 tz1Var = this.g4;
            if (tz1Var != null) {
                RectF rectF = tz1Var.b;
                rectF.set(C7(v7f.b), i - this.M, 0.0f, d - this.kb);
                tz1Var.c.set(rectF.left, rectF.top, tz1Var.getMeasuredWidth() - rectF.right, tz1Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void G6(Runnable runnable) {
        ws7.f(this.currentAccount).d(runnable);
    }

    public final void G7(boolean z) {
        int i;
        int i2;
        if (this.k4 == 7) {
            qi5 a = qi5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.O3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            pi5 b = a.b(this.h4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                ws7.f(a.a).k(ws7.K0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((z77) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        cw6 mediaDataController = getMediaDataController();
        long j = this.q6;
        long j2 = this.i7;
        int i6 = this.classGuid;
        boolean z2 = this.zb;
        if (!z ? z2 : !z2) {
            i = 1;
        } else {
            i = 2;
        }
        mediaDataController.b2(null, j, j2, i6, i, this.w4, false, this.H3, this.I3, true, this.J3);
        Ec(false);
    }

    public final void G8(int i, ArrayList arrayList, String str, String str2, String str3, h4c h4cVar, int[] iArr, CharSequence charSequence, boolean z, bp1 bp1Var) {
        String str4;
        ArrayList<fec> arrayList2;
        fac facVar;
        if (this.A5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            z77 z77Var = this.A5;
            if (z77Var != null && (facVar = z77Var.k) != null) {
                arrayList2 = facVar.entities;
            } else {
                arrayList2 = null;
            }
            aaf Q0 = paf.Q0(getParentActivity(), this, h4cVar, iArr[0], this.A5.N2, str, str4, charSequence, arrayList2, z, bp1Var, new zn1(this, (byte) 19));
            dc(Q0, this.A5);
            Q0.q0 = false;
            T5(false);
            SharedPreferences sharedPreferences = gg7.w1(this.currentAccount).c4;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Ud(true);
            }
        }
    }

    public final void G9(afe afeVar) {
        long j;
        ws7 f = ws7.f(this.currentAccount);
        ArrayList<Integer> arrayList = afeVar.id;
        long e = getUserConfig().e();
        long j2 = this.q6;
        if (e == j2) {
            j = 0;
        } else {
            j = -j2;
        }
        Long valueOf = Long.valueOf(j);
        Boolean bool = Boolean.TRUE;
        f.k(ws7.v, arrayList, valueOf, bool, bool);
    }

    public final void Ga(z77 z77Var) {
        if (iif.D(this.f)) {
            jfc jfcVar = z77Var.k.fwd_from;
            if (jfcVar.saved_from_peer.user_id == this.f.id) {
                k(jfcVar.saved_from_msg_id, z77Var.j1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        bnc bncVar = z77Var.k.fwd_from.saved_from_peer;
        long j = bncVar.channel_id;
        if (j != 0) {
            bundle.putLong("chat_id", j);
        } else {
            long j2 = bncVar.chat_id;
            if (j2 != 0) {
                bundle.putLong("chat_id", j2);
            } else {
                long j3 = bncVar.user_id;
                if (j3 != 0) {
                    bundle.putLong("user_id", j3);
                }
            }
        }
        bundle.putInt("message_id", z77Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new wu1(bundle));
        }
    }

    public final void Gb(iqb iqbVar, s8d s8dVar) {
        String str;
        this.H3 = s8dVar;
        this.I3 = iqbVar;
        if (this.o0 != null && this.b2 != null) {
            if (s8dVar == null) {
                if (iqbVar != null) {
                    str = iqbVar.title;
                } else {
                    return;
                }
            } else {
                str = s8dVar.first_name;
                if (TextUtils.isEmpty(str)) {
                    str = this.H3.last_name;
                }
            }
            if (str != null) {
                if (str.length() > 10) {
                    str = str.substring(0, 10);
                }
                this.G3 = false;
                String M0 = rf6.M0(2131745295, null);
                SpannableString spannableString = new SpannableString(zo6.o(M0, " ", str));
                spannableString.setSpan(new nq4(ave.v8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.o0.setSearchFieldCaption(spannableString);
                this.b2.getAdapter().U(null, 0, null, false, true);
                this.o0.setSearchFieldHint(null);
                this.o0.o();
                cw6 mediaDataController = getMediaDataController();
                this.M3 = "";
                mediaDataController.b2("", this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, true, this.J3);
            }
        }
    }

    public final void Gc(boolean z) {
        i00 i00Var = this.Mc;
        if (z) {
            if (i00Var == null) {
                i00 i00Var2 = new i00(this, (byte) 3);
                this.Mc = i00Var2;
                pm.i3(i00Var2, 100L);
                return;
            }
            return;
        }
        if (i00Var != null) {
            pm.r(i00Var);
        }
        this.Mc = null;
        this.Lc = false;
        Ad(true);
    }

    public final void Gd(int i, z77 z77Var) {
        z77 z77Var2;
        SparseArray sparseArray = this.N6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (z77Var == null) {
            z77Var2 = new z77(this.currentAccount, new fac(), false, false);
        } else {
            z77Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            z77 z77Var3 = (z77) this.L6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (z77Var3 != null) {
                if (z77Var == null) {
                    z77Var3.C = z77Var2;
                } else {
                    z77Var3.C = z77Var;
                }
                nt1 nt1Var = this.H0;
                if (nt1Var != null) {
                    nt1Var.M(z77Var3, true, false);
                }
            }
        }
        if (z77Var == null) {
            sparseArray.remove(i);
        }
    }

    @Override
    public final cqa H() {
        return this.q1;
    }

    public final void H4() {
        if (getParentLayout() == null) {
            return;
        }
        l2h.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.q6, this.eb, this.db);
    }

    public final void H5() {
        FrameLayout frameLayout = this.j1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.Y.getInputBubbleHeight() + c + pm.M(9.0f)) * (-0.5f));
        }
    }

    public final void H6(float f, float f2, float f3, Canvas canvas, boolean z) {
        float M = pm.M(5.0f);
        RectF rectF = pm.P;
        rectF.set(f, f2 - M, f3 + f, f2 + M);
        if (z) {
            canvas.drawRoundRect(rectF, M, M, this.n7);
        }
        canvas.drawRoundRect(rectF, M, M, this.m7);
        canvas.drawRoundRect(rectF, M, M, this.y7);
    }

    public final void H7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.H7():void");
    }

    public final void H8(int i, ArrayList arrayList, String[] strArr, String str, String str2, h4c h4cVar, int[] iArr, CharSequence charSequence, boolean z, bp1 bp1Var) {
        String str3;
        ArrayList<fec> arrayList2;
        fac facVar;
        if (this.A5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            z77 z77Var = this.A5;
            if (z77Var != null && (facVar = z77Var.k) != null) {
                arrayList2 = facVar.entities;
            } else {
                arrayList2 = null;
            }
            aaf Q0 = paf.Q0(getParentActivity(), this, h4cVar, iArr[0], this.A5.N2, strArr[0], str3, charSequence, arrayList2, z, bp1Var, new zn1(this, (byte) 18));
            dc(Q0, this.A5);
            Q0.q0 = false;
            T5(false);
            SharedPreferences sharedPreferences = gg7.w1(this.currentAccount).c4;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Ud(true);
            }
        }
    }

    public final void H9() {
        if (!x5(this.e0.getSendButton())) {
            if (getMediaController().H(this.A5)) {
                getMediaController().l(true, true, false, false);
            }
            ?? tLMethod = new TLMethod();
            tLMethod.id = new ArrayList<>();
            tLMethod.peer = getMessagesController().n1(this.q6);
            if (this.B5 != null) {
                for (int i = 0; i < this.B5.d.size(); i++) {
                    tLMethod.id.add(Integer.valueOf(((z77) this.B5.d.get(i)).j1()));
                }
            } else {
                tLMethod.id.add(Integer.valueOf(this.A5.j1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ym(this, tLMethod, (byte) 14));
        }
    }

    public final boolean Ha(hc2 hc2Var, z77 z77Var) {
        hc2 hc2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean m1;
        tn l;
        Bitmap m;
        if (hc2Var == null) {
            int childCount = this.E0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof hc2) {
                    hc2Var2 = (hc2) childAt;
                    if (hc2Var2.getMessageObject().U(z77Var)) {
                        break;
                    }
                }
            }
        }
        hc2Var2 = hc2Var;
        if (z77.Z4(z77Var.k)) {
            Pb(z77Var, true);
        }
        if (z77.Z4(z77Var.k) && !z77Var.P2(true) && oia.v0 && z77Var.B() && !nth.B(z77.E0(z77Var.k)) && !z77Var.z0 && !z77Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            le4 fileLoader = getFileLoader();
            TLRPC.Document I0 = z77Var.I0();
            fileLoader.getClass();
            le4.N.b(new ov2(fileLoader, I0, z77Var, (byte) 27));
        }
        PhotoViewer.q0().U1(null, this, this.Na);
        z77 z77Var2 = MediaController.x().y0;
        if (hc2Var2 != null && z77Var2 != null && z77.Z4(z77Var2.k)) {
            getFileLoader().f0(z77Var2.I0(), false);
            if (z77Var2.U(z77Var) && (l = hc2Var2.getPhotoImage().l()) != null && this.U8 != null && this.Q8.getTag() != null && (m = l.m()) != null) {
                try {
                    Bitmap bitmap = this.U8.getBitmap(m.getWidth(), m.getHeight());
                    new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
            MediaController.x().l(true, true, false, z77Var2.U(z77Var));
        }
        if (this.k4 == 1 && (z77.Z4(z77Var.k) || z77Var.D == 1)) {
            PhotoViewer.q0().n4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.R6.size();
            for (int i2 = 0; i2 < size; i2++) {
                z77 z77Var3 = (z77) this.R6.get(i2);
                if (z77.Z4(z77Var3.k) || z77Var3.D == 1) {
                    arrayList.add(0, z77Var3);
                }
            }
            m1 = PhotoViewer.q0().o1(arrayList, arrayList.indexOf(z77Var), this.q6, 0L, b(), this.pb);
        } else {
            PhotoViewer q0 = PhotoViewer.q0();
            if (z77Var.D != 0) {
                j = this.q6;
                j2 = this.i7;
                j3 = b();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            m1 = q0.m1(z77Var, this, j, j2, j3, this.pb);
            if (!m1 && z) {
                getFileLoader().g(z77Var.I0());
            }
        }
        P7(false);
        MediaController.x().z0 = null;
        return m1;
    }

    public final void Hb(View view, z77 z77Var, c99 c99Var, View view2, float f, float f2, p99 p99Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        p99 p99Var2;
        String str;
        TLRPC.Document e;
        z77 b;
        iqb iqbVar;
        fac facVar;
        ygc ygcVar;
        bh0 bh0Var;
        nya nyaVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<dhc> arrayList;
        boolean z6;
        ygc ygcVar2;
        if (!f8() && z77Var != null) {
            if (getMessagesController().B2()) {
                rzg.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (p99Var != null && p99Var.a) {
                T5(true);
                if (view == null) {
                    bh0Var = U6(z77Var.j1(), true);
                } else {
                    bh0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (bh0Var != null) {
                        try {
                            bh0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    fac facVar2 = z77Var.k;
                    if (facVar2 != null && (ygcVar2 = facVar2.reactions) != null) {
                        arrayList = ygcVar2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -e0b.b(z77Var).a;
                    lqb P0 = getMessagesController().P0(j);
                    if (P0 != null && !P0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        iqb O0 = getMessagesController().O0(Long.valueOf(j));
                        j41 b0 = j41.b0(this);
                        if (O0 != null) {
                            str2 = O0.title;
                        }
                        b0.Q(2131624238, 36, pm.X2(rf6.a0(null, null, 2131744450, str2))).k(true);
                        return;
                    }
                    j0b j0bVar = l0b.v(this.currentAccount, false).B;
                    if (j0bVar != null) {
                        j0bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.q6;
                    if (P0 != null && !P0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    e3b e3bVar = new e3b(parentActivity, i3, j2, this, z77Var, arrayList, z6, false, 0L, this.Na);
                    z77Var.j1();
                    e3bVar.O1 = this;
                    e3bVar.P1 = bh0Var;
                    e3bVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -e0b.b(z77Var).a;
                lqb P02 = getMessagesController().P0(j3);
                if (P02 != null && !P02.paid_reactions_available) {
                    iqb O02 = getMessagesController().O0(Long.valueOf(j3));
                    j41 b02 = j41.b0(this);
                    if (O02 != null) {
                        str2 = O02.title;
                    }
                    b02.Q(2131624238, 36, pm.X2(rf6.a0(null, null, 2131744450, str2))).k(true);
                    return;
                }
                j0b c0 = l0b.v(this.currentAccount, false).c0(z77Var, this, 1L, true, true, null);
                if (c0 != null && (bh0Var instanceof bh0)) {
                    if (this.Gd == null) {
                        this.Gd = new nya(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        nyaVar = null;
                    } else {
                        ViewParent parent = this.Gd.getParent();
                        nya nyaVar2 = this.Gd;
                        if (parent != layoutContainer) {
                            pm.F2(nyaVar2);
                            layoutContainer.addView(this.Gd, g2i.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(nyaVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.Gd.bringToFront();
                        }
                        nyaVar = this.Gd;
                    }
                    nyaVar.setMessageCell((bh0) bh0Var);
                    c0.o = nyaVar;
                    nyaVar.M = false;
                    nyaVar.b(1.0f, null);
                    bh0Var.getLocationInWindow(new int[2]);
                    nyaVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (bh0Var instanceof hc2) {
                        i = ((hc2) bh0Var).c0;
                    } else {
                        i = 0;
                    }
                    nyaVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (facVar = z77Var.k) != null && ((ygcVar = facVar.reactions) == null || ygcVar.reactions_as_tags || ygcVar.results.isEmpty())) {
                new gq8((e) this, 24, true).show();
            } else {
                if (z77Var.H2() && p99Var != null) {
                    for (int i4 = 0; i4 < z77Var.k.reactions.results.size(); i4++) {
                        rqc rqcVar = z77Var.k.reactions.results.get(i4);
                        if (p99Var.f(rqcVar.reaction)) {
                            z5 = rqcVar.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (iqbVar = this.e) != null && !gd2.V(iqbVar) && !gd2.w(26, this.e)) {
                    os2.v(null, 2131745114, j41.b0(this), 2131624007, 36);
                    return;
                }
                l99.b(false);
                int size = z77Var.z0().size();
                boolean X5 = z77Var.X5(p99Var, z2);
                int j1 = z77Var.j1();
                long h1 = z77Var.h1();
                bm6 bm6Var = this.U6;
                if (bm6Var.f(h1) != null && (b = ((u77) bm6Var.f(z77Var.h1())).b(9)) != null) {
                    j1 = b.j1();
                }
                int i5 = j1;
                if (X5) {
                    bh0 U6 = U6(i5, true);
                    if (!oia.s1 && U6 != null && p99Var != null && !getUserConfig().p() && size == 1) {
                        oia.D(true);
                        long j4 = p99Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            blb blbVar = (blb) cw6.e0(i7).r.get(p99Var.f);
                            if (blbVar != null) {
                                e = blbVar.center_icon;
                            }
                        } else {
                            e = en.e(i7, j4);
                        }
                        if (e != null) {
                            c41 q = j41.b0(this).q(e, rf6.M0(2131752142, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (c99Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        l99.d(this, c99Var, U6, view2, f, f2, p99Var, i8, i2);
                    }
                }
                if (X5 && p99Var != null && (str = p99Var.f) != null) {
                    pm.k2(rf6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(z77Var.z0());
                hba sendMessagesHelper = getSendMessagesHelper();
                if (X5) {
                    p99Var2 = p99Var;
                } else {
                    p99Var2 = null;
                }
                qq1 qq1Var = new qq1(this, z4, z, i5, X5, c99Var, f, f2, p99Var, z77Var);
                this.sd = qq1Var;
                sendMessagesHelper.r0(z77Var, arrayList2, p99Var2, z2, z3, this, qq1Var);
                if (z || z4) {
                    td(z77Var, true);
                    this.sd.run();
                }
                if (!z4) {
                    pm.i3(this.sd, 50L);
                }
            }
        }
    }

    public final void Hc(hc2 hc2Var, int i, int i2, int i3) {
        if (!this.G2.c0 || this.qc != hc2Var || this.rc != i3) {
            z77 messageObject = hc2Var.getMessageObject();
            if (messageObject != null && (z77.r1(messageObject) instanceof hgc)) {
                hgc hgcVar = (hgc) z77.r1(messageObject);
                if (z77.k5(hgcVar) && !z77.i5(hgcVar)) {
                    soc socVar = hgcVar.poll;
                    if (!socVar.closed && socVar.hide_results_until_close) {
                        this.G2.v(rf6.M0(2131746690, null));
                        this.qc = hc2Var;
                        this.rc = i3;
                        this.G2.z(E7(hc2Var, i2), F7(hc2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.G2.v(rf6.M0(2131746689, null));
                this.qc = hc2Var;
                this.rc = i3;
                this.G2.z(E7(hc2Var, i2), F7(hc2Var, i3), true);
            }
        }
    }

    public final void Hd(boolean z) {
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            xr1Var.O2(z);
        }
    }

    @Override
    public final List I() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (gd2.T(this.e)) {
            arrayList.add(new jn4(rf6.M0(2131751535, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = rf6.M0(2131751532, null);
                } else {
                    M0 = rf6.M0(2131751533, null);
                }
            } else {
                M0 = rf6.M0(2131751534, null);
            }
            arrayList.add(new jn4(rf6.a0(null, null, 2131751531, M0), new zn1(this, (byte) 8)));
            arrayList.add(new jn4(rf6.M0(2131751530, null), new zn1(this, (byte) 9)));
        }
        if (this.f == null) {
            arrayList.add(new jn4(rf6.M0(2131751540, null)));
            arrayList.add(new jn4(rf6.M0(2131751539, null), 0.0f, 255.0f, new eo("", (byte) 6)));
            arrayList.add(new jn4(rf6.M0(2131751538, null), 1.0f, 10.0f, new r30(this)));
        }
        return arrayList;
    }

    public final void I4(z77 z77Var, boolean z) {
        J4(z77Var, z, true);
    }

    public final void I5() {
        int i;
        float f = this.Rd.e;
        ji5 ji5Var = this.M1;
        int i2 = 8;
        if (ji5Var != null) {
            ji5Var.setAlpha(f);
            ji5 ji5Var2 = this.M1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            ji5Var2.setVisibility(i);
        }
        pv pvVar = this.e4;
        if (pvVar != null) {
            float f2 = 1.0f - f;
            pvVar.setAlpha(f2);
            pv pvVar2 = this.e4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            pvVar2.setVisibility(i2);
        }
    }

    public final void I6(Canvas canvas) {
        float f;
        t7 y7 = y7();
        if (y7 == null) {
            return;
        }
        View view = (View) y7.getParent();
        float x = this.actionBar.getX();
        b7f b7fVar = this.r0;
        if (b7fVar != null) {
            f = b7fVar.getProgress() * this.r0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (y7.getX() + (view.getX() + (x - f))) - this.r0.getX();
        float y = (y7.getY() + (view.getY() + this.actionBar.getY())) - this.r0.getY();
        Paint paint = this.dc;
        if (paint == null) {
            paint = new Paint(1);
            this.dc = paint;
        }
        paint.setColor(ave.q1(this.r0.getProgress(), getThemedColor(ave.X5)));
        canvas.drawCircle((y7.getWidth() / 2.0f) + x2, (y7.getHeight() / 2.0f) + y, pm.M(23.0f), this.dc);
        canvas.save();
        canvas.translate(x2, y);
        y7.draw(canvas);
        canvas.restore();
    }

    public final boolean I7() {
        fac facVar;
        SparseArray[] sparseArrayArr = this.t6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    z77 z77Var = (z77) sparseArrayArr[i].valueAt(i2);
                    if (z77Var != null && (facVar = z77Var.k) != null && facVar.noforwards) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void I8() {
        t8d t8dVar;
        boolean z;
        if (getParentActivity() != null) {
            iqb iqbVar = this.e;
            if (iqbVar != null) {
                if (gd2.j(iqbVar) && !this.e.monoforum) {
                    z = true;
                }
                z = false;
            } else {
                if (this.h == null && (t8dVar = this.z8) != null) {
                    z = t8dVar.can_pin_message;
                }
                z = false;
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                String M0 = rf6.M0(2131743255, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131743256, null);
                alertDialog$Builder.j(rf6.M0(2131743257, null), new xl1(this, (byte) 25));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar);
            } else if (!this.a5.isEmpty()) {
                gg7.w1(this.currentAccount).c4.edit().putInt("pin_" + this.q6, ((Integer) this.a5.get(0)).intValue()).commit();
                Bd(0, true);
            }
        }
    }

    public final void I9(u77 u77Var, z77 z77Var, int i, int i2) {
        if (u77Var != null) {
            ArrayList arrayList = u77Var.d;
            if (!arrayList.isEmpty()) {
                hba.B(this.currentAccount).t((z77) arrayList.get(0), this, i, i2);
                return;
            }
        }
        hba.B(this.currentAccount).t(z77Var, this, i, i2);
    }

    public final void Ia(boolean z) {
        fo5 fo5Var;
        int i;
        if (getParentActivity() != null && (fo5Var = this.parentLayout) != null && fo5Var.getLastFragment() == this && !this.a5.isEmpty()) {
            Bundle bundle = new Bundle();
            iqb iqbVar = this.e;
            if (iqbVar != null) {
                bundle.putLong("chat_id", iqbVar.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            wu1 wu1Var = new wu1(bundle);
            wu1Var.a5 = new ArrayList(this.a5);
            wu1Var.c5 = new HashMap(this.c5);
            int size = this.a5.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.a5.get(i2);
                z77 z77Var = (z77) this.c5.get(num);
                z77 z77Var2 = (z77) this.L6[0].get(num.intValue());
                if (z77Var == null) {
                    z77Var = z77Var2;
                } else if (z77Var2 != null) {
                    z77Var.z0 = z77Var2.z0;
                    z77Var.y0 = z77Var2.y0;
                }
                if (z77Var != null) {
                    wu1Var.c5.put(num, z77Var);
                    wu1Var.Cd();
                }
            }
            wu1Var.i5 = this.i5;
            if (this.B4) {
                i = this.a5.size();
            } else {
                i = this.j5;
            }
            wu1Var.j5 = i;
            wu1Var.l5 = this.l5;
            wu1Var.z8 = this.z8;
            wu1Var.y8 = this.y8;
            wu1Var.w9 = new e17(this, wu1Var, false, (byte) 14);
            if (z) {
                presentFragmentAsPreview(wu1Var);
                w5();
                return;
            }
            presentFragment(wu1Var, false);
        }
    }

    public final void Ib() {
        f17[] f17VarArr;
        av1 av1Var;
        zu1 zu1Var;
        zpa zpaVar;
        hv1[] hv1VarArr;
        uu1 uu1Var = this.Na;
        if (uu1Var != null) {
            uu1Var.u();
        }
        ar1 ar1Var = this.H;
        if (ar1Var != null) {
            ar1Var.d();
        }
        ar1 ar1Var2 = this.y;
        if (ar1Var2 != null) {
            ar1Var2.d();
        }
        ar1 ar1Var3 = this.x;
        if (ar1Var3 != null) {
            ar1Var3.d();
        }
        ar1 ar1Var4 = this.I;
        if (ar1Var4 != null) {
            ar1Var4.d();
        }
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            xr1Var.updateColors();
        }
        l51 l51Var = this.c2;
        if (l51Var != null) {
            l51Var.M();
        }
        jr1 jr1Var = this.E0;
        if (jr1Var != null) {
            int childCount = jr1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof hc2) {
                    ((hc2) childAt).B0(0);
                } else if (childAt instanceof wl1) {
                    ((wl1) childAt).setInvalidateColors(true);
                }
            }
        }
        o8 o8Var = this.p9;
        if (o8Var != null && o8Var.getContentView() != null) {
            View contentView = this.p9.getContentView();
            int themedColor = getThemedColor(ave.A8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        qj8 qj8Var = this.S2;
        if (qj8Var != null) {
            qj8Var.d();
        }
        yr1 yr1Var = this.f0;
        if (yr1Var != null && yr1Var.getEditView() != null) {
            for (hv1 hv1Var : this.f0.getEditView().a) {
                if (hv1Var != null) {
                    hv1Var.d();
                }
            }
        }
        t7 t7Var = this.n0;
        if (t7Var != null) {
            t7Var.W();
        }
        sr1 sr1Var = this.q2;
        if (sr1Var != null) {
            sr1Var.updateColors();
        }
        fr1 fr1Var = this.t1;
        if (fr1Var != null) {
            fr1Var.updateColors();
        }
        st1 st1Var = this.q1;
        if (st1Var != null && (zpaVar = st1Var.P) != null) {
            zpaVar.invalidate();
        }
        xz1 xz1Var = this.f1;
        if (xz1Var != null) {
            cn0 cn0Var = xz1Var.s;
            if (cn0Var != null) {
                cn0Var.updateColors();
            }
            ave.v0(null, ave.X5, false);
            xz1Var.invalidate();
        }
        bib bibVar = this.w1;
        if (bibVar != null) {
            bibVar.updateColors();
        }
        fr1 fr1Var2 = this.t1;
        if (fr1Var2 != null && fr1Var2.getTimeItem() != null) {
            this.t1.getTimeItem().invalidate();
        }
        ma2 ma2Var = this.Y;
        if (ma2Var != null) {
            ma2Var.updateColors();
        }
        wz1 wz1Var = this.C1;
        if (wz1Var != null) {
            for (f17 f17Var : wz1Var.e) {
                if (f17Var != null && (zu1Var = (av1Var = (av1) f17Var.b).b) != null) {
                    zu1Var.updateColors();
                    av1Var.invalidate();
                }
            }
        }
        as1 as1Var = this.h1;
        if (as1Var != null) {
            as1Var.updateColors();
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((cn0) it.next()).updateColors();
        }
        this.q1.invalidate();
        Iterator it2 = this.J.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void Ic(boolean z, boolean z2) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= gg7.w1(this.currentAccount).r4.B2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!zhf.h(this.currentAccount).p() && !gg7.w1(this.currentAccount).R3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = gg7.w1(i3).r4.H3.i;
                } else {
                    d = gg7.w1(i3).r4.I3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new xef(pm.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    j41 b0 = j41.b0(this);
                    if (z) {
                        i = 2131743215;
                    } else {
                        i = 2131751271;
                    }
                    String M0 = rf6.M0(i, null);
                    if (z) {
                        i2 = 2131743214;
                    } else {
                        i2 = 2131751270;
                    }
                    c41 I = b0.I(2131624222, M0, pm.L2(pm.S2(rf6.M0(i2, null), -1, 2, new i00(this, (byte) 24), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void Id(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        wz1 wz1Var = this.C1;
        boolean z3 = false;
        if (wz1Var != null) {
            int i5 = 2;
            if (this.zb) {
                i4 = 2;
            } else {
                i4 = 1;
            }
            if ((i4 & i) != 0) {
                z = true;
            } else {
                z = false;
            }
            wz1Var.b(6).c = z;
            f17 f17Var = wz1Var.e[6];
            if (f17Var != null) {
                ((av1) f17Var.b).b(z, true);
            }
            wz1 wz1Var2 = this.C1;
            if (this.zb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            wz1Var2.b(5).c = z2;
            f17 f17Var2 = wz1Var2.e[5];
            if (f17Var2 != null) {
                ((av1) f17Var2.b).b(z2, true);
            }
        }
        this.P3 = i3;
        this.Q3 = i2;
        Jd();
        xo xoVar = this.o3;
        if (xoVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            xoVar.setClickable(z3);
            ViewPropertyAnimator animate = this.o3.animate();
            if (i3 > 0) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            animate.alpha(f).start();
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    public final void J4(defpackage.z77 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.J4(z77, boolean, boolean):void");
    }

    public final void J5() {
        if (this.q1 == null) {
            return;
        }
        this.Jd = R4(false);
        this.Kd = R4(true);
        this.Y.setInputBubbleHeight(this.Jd);
        zd();
        gd();
        F5();
        C5();
        H5();
        G5();
    }

    public final void J6() {
        fac facVar;
        mfc mfcVar;
        z77 z77Var = this.M5;
        if (z77Var != null && (facVar = z77Var.k) != null && (mfcVar = facVar.media) != null) {
            mfcVar.manual = false;
        }
    }

    public final boolean J7() {
        tt1 tt1Var = this.D9;
        if (tt1Var != null && tt1Var.w()) {
            return true;
        }
        return false;
    }

    public final void J8() {
        if (this.e2.getTag() != null && ((Integer) this.e2.getTag()).intValue() == 5) {
            if (!this.ld) {
                this.ld = true;
                gg7 messagesController = getMessagesController();
                long j = this.q6;
                im1 im1Var = new im1(this, (byte) 2);
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                h4c n1 = messagesController.n1(j);
                tLMethod.peer = n1;
                if (n1 instanceof p4c) {
                    im1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tLMethod, new ec7(messagesController, j, im1Var, (byte) 10));
                    return;
                }
            }
            return;
        }
        int i = 0;
        if (this.f2) {
            getMessagesController().b(0, 0, this.q6);
            o6();
            this.R3.j(23, this.q6, null);
            SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
            edit.putBoolean("dialog_bar_archived" + this.q6, false);
            edit.putBoolean("dialog_bar_block" + this.q6, false);
            edit.putBoolean("dialog_bar_report" + this.q6, false);
            edit.commit();
            Ud(false);
            vu7 notificationsController = getNotificationsController();
            long j2 = this.q6;
            long b = b();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String r = vu7.r(j2, b, false);
            SharedPreferences.Editor remove = edit2.remove("notify2_" + r);
            remove.remove("custom_" + r);
            notificationsController.getMessagesStorage().L1(j2, 0L);
            qub qubVar = (qub) notificationsController.getMessagesController().W.f(j2);
            if (qubVar != null) {
                qubVar.notify_settings = new TLObject();
            }
            edit2.commit();
            notificationsController.getNotificationsController().g0(j2, b, true);
        } else if (this.e2.getTag() != null && ((Integer) this.e2.getTag()).intValue() == 4) {
            lqb lqbVar = this.y8;
            if (lqbVar != null && lqbVar.participants != null) {
                bm6 bm6Var = new bm6();
                while (true) {
                    int size = this.y8.participants.participants.size();
                    lqb lqbVar2 = this.y8;
                    if (i < size) {
                        bm6Var.k(lqbVar2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = lqbVar2.id;
                        zw5 zw5Var = new zw5(getParentActivity(), this.currentAccount, bm6Var, this.y8.id, this, this.Na);
                        zw5Var.e2 = new xl1(this, (byte) 22);
                        zw5Var.show();
                        return;
                    }
                }
            }
        } else if (this.e2.getTag() != null) {
            ic(1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.f.id);
            bundle.putBoolean("addContact", true);
            nu2 nu2Var = new nu2(bundle);
            nu2Var.S = new xl1(this, (byte) 23);
            presentFragment(nu2Var);
        }
    }

    public final void J9(ogc ogcVar, zcd zcdVar, p pVar) {
        try {
            bm6 bm6Var = new bm6();
            fac facVar = new fac();
            facVar.message = "";
            facVar.id = 0;
            facVar.media = ogcVar;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new z77(this.currentAccount, facVar, false, false));
            bm6Var.k(nth.n(zcdVar.peer), arrayList);
            getMessagesController().S1().k.c(bm6Var, new xi1(bm6Var, pVar, (byte) 17), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void Ja(long j) {
        int i;
        boolean z;
        ox9 ox9Var;
        if (j != o7()) {
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            vb();
            this.C5 = null;
            this.R7 = 0;
            this.K7 = -1;
            this.H7 = false;
            this.I7 = true;
            this.E6.clear();
            if (j != 0) {
                i = 3;
            } else {
                i = 0;
            }
            this.k4 = i;
            this.w4 = j;
            if (i == 3) {
                px9 J1 = getMessagesController().J1();
                long b = b();
                ArrayList arrayList = J1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        ox9Var = (ox9) arrayList.get(i2);
                        if (ox9Var.a == b) {
                            break;
                        }
                        i2++;
                    } else {
                        ox9Var = null;
                        break;
                    }
                }
                if (ox9Var != null && !ox9Var.i) {
                    J1.f(b, null);
                }
            }
            X6();
            Rd(true);
            fr1 fr1Var = this.t1;
            if (fr1Var != null) {
                fr1Var.n(true);
                this.t1.b();
            }
            b7f b7fVar = this.r0;
            if (b7fVar != null) {
                b7fVar.setCurrentTopic(j);
                b7f b7fVar2 = this.r0;
                if (this.n0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                b7fVar2.setMenuAvailable(z);
            }
            Ud(true);
            hd(true);
            N7(true);
            M7(true);
            xr1 xr1Var = this.e0;
            if (xr1Var != null) {
                xr1Var.R0(false);
                this.e0.G2(true);
            }
            N4(true, true);
            pu1 pu1Var = this.Ed;
            if (pu1Var != null && this.actionBar.r0) {
                pu1Var.k(null);
            }
        }
    }

    public final void Jb(TLRPC.Document document) {
        String W;
        if (document == null || (W = z77.W(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? tLObject = new TLObject();
        tLObject.document = document;
        tLObject.document_id = document.id;
        tLObject.offset = 0;
        tLObject.length = W.length();
        arrayList.add(tLObject);
        fba d = fba.d(W, this.q6, this.K5, this.q4, null, false, arrayList, null, null, true, 0, 0, null, false);
        d.K = h7();
        hba.B(this.currentAccount).q0(d);
        K4();
    }

    public final void Jc(boolean z) {
        if (this.V != null) {
            if (!pm.S1() && !this.z4 && this.f == null) {
                Boolean bool = this.mc;
                if (bool == null) {
                    bool = Boolean.valueOf(a3i.e(360928));
                    this.mc = bool;
                }
                if (bool.booleanValue()) {
                    this.lc = z;
                    return;
                }
            }
            int i = 4;
            if (this.l6 && oia.c()) {
                if (z == this.lc) {
                    return;
                }
                this.lc = z;
                FrameLayout frameLayout = this.V;
                if (z) {
                    if (frameLayout.getVisibility() != 0) {
                        this.V.setVisibility(0);
                        this.V.setAlpha(0.0f);
                        this.V.setScaleX(0.3f);
                        this.V.setScaleY(0.3f);
                    }
                    this.V.animate().setListener(null).cancel();
                    this.V.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    return;
                }
                frameLayout.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new wp1(this, (byte) 4)).start();
                return;
            }
            this.lc = z;
            FrameLayout frameLayout2 = this.V;
            if (z) {
                i = 0;
            }
            frameLayout2.setVisibility(i);
        }
    }

    public final void Jd() {
        xo xoVar = this.n3;
        if (xoVar != null) {
            boolean z = !rf6.a0;
            int i = this.P3;
            if (i < 0) {
                xoVar.c("", z, true);
            } else if (i == 0) {
                xoVar.c(rf6.M0(2131747703, null), z, true);
            } else if (this.K3) {
                xoVar.c(rf6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.k4 != 7 && !this.Pd.f) {
                xoVar.c(rf6.a0(null, null, 2131747361, Integer.valueOf(this.Q3 + 1), Integer.valueOf(this.P3)), z, true);
            } else {
                xoVar.c(rf6.G(i, "SearchMessagesResultCount", rf6.E(i, ' ')), z, true);
            }
        }
    }

    public final void K4() {
        this.D5 = null;
        if (this.w4 == 0 || this.B4) {
            if (this.B4) {
                this.K5 = this.q4;
            } else {
                this.K5 = null;
            }
            this.I5 = null;
            xr1 xr1Var = this.e0;
            if (xr1Var != null) {
                xr1Var.f2(null, null, null);
            }
        }
        M7(false);
        if (this.k4 == 0) {
            getMediaDataController().G(this.q6, this.w4, true);
        }
    }

    public final void K5() {
        int i;
        wu1 wu1Var = this.Ma;
        if (wu1Var != null) {
            wu1Var.K5();
        }
        int M = pm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.m + ((int) B7(pm.M(7.0f)));
        gs1 gs1Var = this.H1;
        if (gs1Var != null) {
            i = pm.M(gs1Var.I * 35.0f);
        } else {
            i = 0;
        }
        int M2 = pm.M(e7() * 43.0f) + M + i;
        int M3 = pm.M(60.0f) + ((int) this.w.d());
        pv pvVar = this.e4;
        if (pvVar != null) {
            pvVar.setPadding(0, M2, 0, M3);
        }
        ji5 ji5Var = this.M1;
        if (ji5Var != null) {
            ji5Var.e.setPadding(0, M2, 0, M3);
            ji5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        ke keVar = this.d4;
        if (keVar != null) {
            kz1 kz1Var = (kz1) keVar.b;
            kz1Var.setFadeZoneTop(M2);
            kz1Var.setFadeZoneBottom(M3);
        }
        zm4 zm4Var = this.v2;
        if (zm4Var != null) {
            zm4Var.setTranslationY(M2);
        }
        r5b r5bVar = this.w2;
        if (r5bVar != null) {
            r5bVar.a.setTranslationY(((M2 - M3) / 2.0f) + pm.M(32.0f));
        }
    }

    public final b7f K6() {
        long b;
        boolean z;
        if (this.r0 == null && getParentActivity() != null && this.q1 != null) {
            b7f b7fVar = new b7f(getParentActivity(), this.currentAccount, a(), this.Na, new gr1(this));
            this.r0 = b7fVar;
            this.q1.addView(b7fVar, g2i.c(-1.0f, -1));
        }
        b7f b7fVar2 = this.r0;
        if (b7fVar2 != null) {
            if (n8()) {
                b = o7();
            } else {
                b = b();
            }
            b7fVar2.setCurrentTopic(b);
            b7f b7fVar3 = this.r0;
            if (this.n0 != null) {
                z = true;
            } else {
                z = false;
            }
            b7fVar3.setMenuAvailable(z);
        }
        return this.r0;
    }

    public final void K7() {
        xv3 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.D()) {
                this.Sd.s(5, false, true);
                this.actionBar.C();
            } else {
                return;
            }
        }
        this.x6 = 0;
        this.A6 = 0;
        this.y6 = 0;
        this.C6 = 0;
        this.D6 = 0;
        this.B6 = 0;
        xr1 xr1Var = this.e0;
        if (xr1Var != null && (editField = xr1Var.getEditField()) != null) {
            if (this.e0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        tt1 tt1Var = this.D9;
        if (tt1Var != null) {
            tt1Var.e(true);
            SparseArray sparseArray = this.D9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        xs1 xs1Var = this.N9;
        if (xs1Var != null) {
            pm.r(xs1Var.L);
            xs1Var.a();
        }
        xr1 xr1Var2 = this.e0;
        if (xr1Var2 != null) {
            xr1Var2.e0 = false;
        }
        this.O9 = false;
        if (this.fc != null) {
            S7();
        }
    }

    public final void K8(Integer num, Boolean bool) {
        fyb fybVar;
        fac facVar;
        fyb fybVar2;
        wu1 wu1Var;
        int i;
        int i2;
        fyb g;
        if (num.intValue() != b()) {
            this.Dd = false;
            qm1 qm1Var = this.Xc;
            if (qm1Var != null) {
                pm.r(qm1Var);
                this.Xc.run();
                this.Xc = null;
            }
            fv1 fv1Var = this.ad;
            if (fv1Var != null && num.intValue() == 0) {
                fv1Var.b(0, 0L);
            }
            z7f z7fVar = this.k2;
            long intValue = num.intValue();
            ArrayList m = gg7.w1(z7fVar.e).m4.m(-z7fVar.f);
            if (m != null) {
                int size = m.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = m.get(i3);
                    i3++;
                    fybVar = (fyb) obj;
                    if (fybVar.id == intValue) {
                        break;
                    }
                }
            }
            fybVar = null;
            if (fybVar == null) {
                facVar = null;
            } else {
                facVar = fybVar.topicStartMessage;
            }
            if (facVar == null && fybVar != null && (g = getMessagesController().m4.g(-a(), fybVar.id)) != null) {
                facVar = g.topicStartMessage;
                fybVar2 = g;
            } else {
                fybVar2 = fybVar;
            }
            if (facVar != null || num.intValue() == 0) {
                this.ec = SystemClock.uptimeMillis();
                this.M7 = bool.booleanValue();
                if (num.intValue() == 0) {
                    yb(b());
                } else if (b() == 0) {
                    yb(num.intValue());
                } else {
                    this.K7 = -1;
                }
                getConnectionsManager().cancelRequestsForGuid(this.classGuid);
                getMessagesStorage().k(this.classGuid);
                this.classGuid = ConnectionsManager.generateClassGuid();
                vb();
                this.C5 = null;
                this.R7 = 0;
                this.H7 = false;
                this.I7 = true;
                this.f8 = true;
                this.g8 = 0;
                this.i8 = null;
                this.E6.clear();
                this.c = false;
                if (facVar != null && num.intValue() != 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new z77(getCurrentAccount(), facVar, false, false));
                    wu1Var = this;
                    wu1Var.cc(arrayList, this.e, fybVar2.id, fybVar2.read_inbox_max_id, fybVar2.read_outbox_max_id, fybVar2);
                } else {
                    wu1Var = this;
                    wu1Var.v4 = null;
                    wu1Var.t4 = null;
                    wu1Var.q4 = null;
                    wu1Var.K5 = null;
                    wu1Var.E4 = 0;
                    wu1Var.F4 = 0;
                    wu1Var.G4 = 0;
                    wu1Var.w4 = 0L;
                    wu1Var.x4 = 0;
                    wu1Var.y4 = null;
                    wu1Var.B4 = false;
                    wu1Var.z4 = false;
                }
                nt1 nt1Var = wu1Var.H0;
                if (nt1Var != null) {
                    if (nt1Var.M >= 0 && !nt1Var.I()) {
                        nt1 nt1Var2 = wu1Var.H0;
                        nt1Var2.s(nt1Var2.M);
                    } else {
                        nt1 nt1Var3 = wu1Var.H0;
                        if (nt1Var3.M < 0 && nt1Var3.I()) {
                            wu1Var.H0.i(0);
                        }
                    }
                    wu1Var.H0.O();
                }
                wu1Var.X6();
                wu1Var.Rd(true);
                wu1Var.t1.n(true);
                if (fybVar2 != null) {
                    wu1Var.Xd();
                } else {
                    wu1Var.t1.b();
                }
                wu1Var.k2.setCurrentTopic(wu1Var.b());
                wu1Var.Ud(true);
                wu1Var.hd(true);
                wu1Var.getMessagesController().c5(-wu1Var.a(), wu1Var.b());
                wu1Var.kb();
                wu1Var.N7(true);
                wu1Var.M7(true);
                wu1Var.N4(true, true);
                if (wu1Var.e0 != null) {
                    if (!iif.w(wu1Var.f)) {
                        wu1Var.e0.R0(false);
                    }
                    wu1Var.e0.G2(true);
                }
                if (fybVar2 != null) {
                    wu1Var.getMessagesController().m4.l(wu1Var.q6, fybVar2.id);
                    i = fybVar2.unread_reactions_count;
                } else {
                    i = 0;
                }
                wu1Var.E1 = i;
                if (fybVar2 != null) {
                    i2 = fybVar2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                wu1Var.F1 = i2;
                wu1Var.Ed(false);
                wu1Var.Dd(false);
                wu1Var.Vd();
                pu1 pu1Var = wu1Var.Ed;
                if (pu1Var != null && wu1Var.actionBar.r0) {
                    pu1Var.k(null);
                }
                if (iif.w(wu1Var.f)) {
                    wu1Var.getMediaDataController().M0(vi7.a(wu1Var.q6, num.intValue()), true);
                }
            }
        }
    }

    public final void K9() {
        gg7 messagesController = getMessagesController();
        long j = this.q6;
        long j2 = this.i7;
        int i = this.classGuid;
        int i2 = this.k4;
        long j3 = this.w4;
        int i3 = this.G4;
        int i4 = this.s6;
        this.s6 = i4 + 1;
        messagesController.j3(j, j2, false, 30, 0, 0, true, 0, i, 0, i2, j3, i3, i4, this.B4);
    }

    public final void Ka(int i, boolean z) {
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && fo5Var.getLastFragment() == this) {
            Bundle bundle = new Bundle();
            TLRPC.EncryptedChat encryptedChat = this.h;
            if (encryptedChat != null) {
                bundle.putInt("enc_id", encryptedChat.id);
            } else {
                iqb iqbVar = this.e;
                if (iqbVar != null) {
                    bundle.putLong("chat_id", iqbVar.id);
                } else {
                    bundle.putLong("user_id", this.f.id);
                }
            }
            bundle.putInt("chatMode", 1);
            if (z) {
                bundle.putInt("converting_toast_from", i);
                bundle.putBoolean("converting_toast", true);
            }
            wu1 wu1Var = new wu1(bundle);
            if (this.B4) {
                xq4.a(wu1Var, vi7.a(a(), b()));
            }
            wu1Var.w9 = new lq1(this);
            presentFragment(wu1Var, false);
        }
    }

    public final void Kb(pmb pmbVar, boolean z, int i, long j) {
        long j2;
        String str;
        qr1 qr1Var = this.b2;
        if (qr1Var == null) {
            return;
        }
        s8d s8dVar = qr1Var.getAdapter().A0;
        if (s8dVar != null) {
            j2 = s8dVar.id;
        } else {
            j2 = 0;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("id", pmbVar.id);
        hashMap.put("query_id", String.valueOf(pmbVar.query_id));
        hashMap.put("bot", String.valueOf(j2));
        s8d s8dVar2 = this.b2.getAdapter().A0;
        if (s8dVar2 == null) {
            str = "";
        } else {
            str = s8dVar2.username;
        }
        hashMap.put("bot_name", str);
        l5 accountInstance = getAccountInstance();
        long j3 = this.q6;
        z77 z77Var = this.K5;
        z77 z77Var2 = this.q4;
        hba.R(i, j3, j, t7(), accountInstance, this.I5, z77Var, z77Var2, h7(), pmbVar, null, hashMap, this, z);
        this.e0.setFieldText("");
        M7(false);
        getMediaDataController().x0(j2, false);
    }

    public final void Kc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = rf6.M0(2131752600, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131752601, null);
        alertDialog$Builder.j(rf6.M0(2131745852, null), new xl1(this, (byte) 5));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        showDialog(bfVar);
    }

    public final void Kd() {
        k6();
        String str = this.N3;
        if (str != null) {
            this.w2.e.setText(rf6.a0(null, null, 2131748996, str));
            this.e4.setEmptyView(this.w2);
            return;
        }
        this.e4.setEmptyView(null);
        this.w2.setVisibility(8);
    }

    @Override
    public final void L(final ds6 ds6Var, final bmf bmfVar, final boolean z, final int i, final boolean z2, long j) {
        if (ds6Var == null) {
            return;
        }
        this.Md.a(false, true);
        z77 z77Var = this.M5;
        if (z77Var != null && z77Var.F5() && !gd2.z(this.currentAccount, 24, z77.E0(this.M5.k))) {
            ha7 ha7Var = this.D5;
            if (ha7Var == null) {
                ha7Var = ha7.b(this.M5.k.suggested_post);
            }
            if (!l0b.R(this.currentAccount, ha7Var.a)) {
                Nc(ha7Var);
                return;
            }
        }
        if (bmfVar != null && bmfVar.s) {
            om1 om1Var = new om1(this, (byte) 16);
            this.N7 = om1Var;
            pm.i3(om1Var, 3000L);
        }
        N6(ds6Var.a, ds6Var.n);
        sk.Y(this.currentAccount, a(), 1, new yjf() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                wu1 wu1Var = wu1.this;
                z77 z77Var2 = wu1Var.M5;
                ds6 ds6Var2 = ds6Var;
                bmf bmfVar2 = bmfVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (z77Var2 != null && z77Var2.F5()) {
                    ha7 ha7Var2 = wu1Var.D5;
                    if (ha7Var2 == null) {
                        ha7Var2 = ha7.b(wu1Var.M5.k.suggested_post);
                    }
                    ha7 ha7Var3 = ha7Var2;
                    if (ds6Var2.b) {
                        l5 accountInstance = wu1Var.getAccountInstance();
                        String str = ds6Var2.I;
                        String str2 = ds6Var2.g;
                        TLRPC.Photo photo = ds6Var2.e;
                        long j2 = wu1Var.q6;
                        z77 z77Var3 = wu1Var.M5;
                        z77 z77Var4 = wu1Var.q4;
                        nu1 nu1Var = wu1Var.I5;
                        ArrayList arrayList = ds6Var2.n;
                        int i3 = ds6Var2.x;
                        boolean z5 = ds6Var2.M;
                        CharSequence charSequence = ds6Var2.a;
                        hba.a0(i3, i2, j2, ds6Var2.y, l.longValue(), wu1Var.t7(), accountInstance, nu1Var, z77Var3, z77Var4, null, ha7Var3, wu1Var.h7(), null, bmfVar2, charSequence, str, str2, arrayList, photo, z3, z4, z5);
                    } else if (ds6Var2.h != null) {
                        hba.Y(wu1Var.getAccountInstance(), ds6Var2.h, ds6Var2.c, null, wu1Var.q6, wu1Var.M5, wu1Var.q4, wu1Var.I5, ds6Var2.n, ds6Var2.r, null, ds6Var2.x, null, bmfVar2, z3, i2, z4, ds6Var2.a, wu1Var.h7(), ds6Var2.y, l.longValue(), wu1Var.t7(), ha7Var3);
                    } else if (ds6Var2.I != null) {
                        hba.Y(wu1Var.getAccountInstance(), ds6Var2.I, ds6Var2.c, null, wu1Var.q6, wu1Var.M5, wu1Var.q4, wu1Var.I5, ds6Var2.n, ds6Var2.r, null, ds6Var2.x, null, bmfVar2, z3, i2, z4, ds6Var2.a, wu1Var.h7(), ds6Var2.y, l.longValue(), wu1Var.t7(), ha7Var3);
                    }
                } else if (ds6Var2.b) {
                    l5 accountInstance2 = wu1Var.getAccountInstance();
                    String str3 = ds6Var2.I;
                    String str4 = ds6Var2.g;
                    TLRPC.Photo photo2 = ds6Var2.e;
                    long j3 = wu1Var.q6;
                    z77 z77Var5 = wu1Var.K5;
                    z77 z77Var6 = wu1Var.q4;
                    nu1 nu1Var2 = wu1Var.I5;
                    ArrayList arrayList2 = ds6Var2.n;
                    int i4 = ds6Var2.x;
                    z77 z77Var7 = wu1Var.M5;
                    boolean z6 = ds6Var2.M;
                    CharSequence charSequence2 = ds6Var2.a;
                    hba.a0(i4, i2, j3, ds6Var2.y, l.longValue(), wu1Var.t7(), accountInstance2, nu1Var2, z77Var5, z77Var6, z77Var7, wu1Var.D5, wu1Var.h7(), null, bmfVar2, charSequence2, str3, str4, arrayList2, photo2, z3, z4, z6);
                } else if (ds6Var2.h != null) {
                    hba.Y(wu1Var.getAccountInstance(), ds6Var2.h, ds6Var2.c, null, wu1Var.q6, wu1Var.K5, wu1Var.q4, wu1Var.I5, ds6Var2.n, ds6Var2.r, null, ds6Var2.x, wu1Var.M5, bmfVar2, z3, i2, z4, ds6Var2.a, wu1Var.h7(), ds6Var2.y, l.longValue(), wu1Var.t7(), wu1Var.D5);
                } else if (ds6Var2.I != null) {
                    hba.Y(wu1Var.getAccountInstance(), ds6Var2.I, ds6Var2.c, null, wu1Var.q6, wu1Var.K5, wu1Var.q4, wu1Var.I5, ds6Var2.n, ds6Var2.r, null, ds6Var2.x, wu1Var.M5, bmfVar2, z3, i2, z4, ds6Var2.a, wu1Var.h7(), ds6Var2.y, l.longValue(), wu1Var.t7(), wu1Var.D5);
                }
                wu1Var.K4();
            }
        }, j);
    }

    public final void L4(z77 z77Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
        String M0 = rf6.M0(2131689472, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        if (z77Var.D == 3) {
            bfVar.X = rf6.M0(2131747714, null);
        } else {
            bfVar.X = rf6.a0("NoHandleAppInstalled", null, 2131747741, z77Var.I0().mime_type);
        }
        showDialog(bfVar);
    }

    public final void L5() {
        int i;
        float f = (1.0f - this.Pd.e) * (1.0f - this.Nd.e);
        this.C1.setTranslationX((1.0f - f) * pm.M(80.0f));
        this.C1.setAlpha(f);
        wz1 wz1Var = this.C1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        wz1Var.setVisibility(i);
    }

    public final void L6() {
        b87 b87Var;
        ha7 ha7Var = this.D5;
        if (ha7Var != null) {
            wc(ha7Var);
            return;
        }
        tcd tcdVar = this.d6;
        if (tcdVar != null) {
            xc(true, tcdVar, false);
            return;
        }
        nu1 nu1Var = this.I5;
        z77 z77Var = this.K5;
        if (nu1Var != null) {
            vc(z77Var, nu1Var);
        } else if (z77Var != null && z77Var != this.q4) {
            uc(z77Var);
        } else {
            d87 d87Var = this.C5;
            if (d87Var != null && (b87Var = d87Var.b) != null) {
                tc(b87Var.e);
                return;
            }
            z77 z77Var2 = this.M5;
            if (z77Var2 != null) {
                rc(true, null, z77Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                xc(false, null, true);
            }
        }
    }

    public final void L7() {
        if (getUserConfig().p()) {
            j41.b0(this).c(rf6.M0(2131754481, null)).j();
            getMessagesController().o0(true);
            lb(this.A5);
            nb(this.A5);
            return;
        }
        showDialog(new gq8((e) this, 3, true));
    }

    public final void L8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != b()) {
            this.ec = SystemClock.uptimeMillis();
            this.M7 = bool.booleanValue();
            if (l.longValue() == 0) {
                yb(b());
            } else if (b() == 0) {
                yb(l.longValue());
            } else {
                this.K7 = -1;
            }
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            vb();
            this.C5 = null;
            this.R7 = 0;
            this.H7 = false;
            this.I7 = true;
            this.f8 = true;
            this.g8 = 0;
            this.i8 = null;
            this.E6.clear();
            this.w4 = l.longValue();
            fyb g = getMessagesController().m4.g(-a(), l.longValue());
            if (l.longValue() != 0 && g != null) {
                int i3 = g.read_inbox_max_id;
                this.E4 = i3;
                this.F4 = g.read_outbox_max_id;
                this.G4 = Math.max(1, i3);
                getMessagesController().m4.l(this.q6, nth.n(g.from_id));
            } else {
                this.v4 = null;
                this.t4 = null;
                this.q4 = null;
                this.K5 = null;
                this.E4 = 0;
                this.F4 = 0;
                this.G4 = 0;
                this.w4 = 0L;
                this.x4 = 0;
                this.y4 = null;
                this.B4 = false;
                this.z4 = false;
            }
            X6();
            Rd(true);
            this.t1.n(true);
            this.t1.b();
            this.k2.setCurrentTopic(l.longValue());
            Ud(true);
            hd(true);
            getMessagesController().c5(-a(), b());
            O7(true);
            M7(true);
            xr1 xr1Var = this.e0;
            if (xr1Var != null) {
                xr1Var.R0(false);
                this.e0.G2(true);
            }
            N4(true, true);
            if (g != null) {
                i = g.unread_reactions_count;
            } else {
                i = 0;
            }
            this.E1 = i;
            if (g != null) {
                i2 = g.unread_poll_votes_count;
            } else {
                i2 = 0;
            }
            this.F1 = i2;
            Ed(false);
            Dd(false);
            Vd();
            pu1 pu1Var = this.Ed;
            if (pu1Var != null && this.actionBar.r0) {
                pu1Var.k(null);
            }
        }
    }

    public final void L9(int i, Boolean bool, tcd tcdVar, pce pceVar) {
        z77 z77Var;
        z77 z77Var2;
        if (this.tc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.d6 = tcdVar;
            String str = pceVar.message;
            tcdVar.display_url = str;
            if (!(tcdVar instanceof edd) && !(tcdVar instanceof jdd)) {
                this.d6 = null;
                d87 d87Var = this.C5;
                if (d87Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.e0.getFieldText();
                    z77 z77Var3 = this.K5;
                    if (z77Var3 == this.q4) {
                        z77Var2 = null;
                    } else {
                        z77Var2 = z77Var3;
                    }
                    d87Var.e(i2, null, fieldText, z77Var2, this.I5, this.M5);
                }
                L6();
                return;
            }
            boolean z = tcdVar instanceof jdd;
            if (z) {
                this.f6 = str;
            }
            if (this.h != null && z) {
                tcdVar.url = str;
            }
            d87 d87Var2 = this.C5;
            if (d87Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.e0.getFieldText();
                z77 z77Var4 = this.K5;
                if (z77Var4 == this.q4) {
                    z77Var = null;
                } else {
                    z77Var = z77Var4;
                }
                d87Var2.e(i3, null, fieldText2, z77Var, this.I5, this.M5);
            }
            xc(true, this.d6, false);
            return;
        }
        this.d6 = null;
        L6();
    }

    public final void La(iqb iqbVar) {
        boolean z;
        wj5 wj5Var = this.O1;
        if (wj5Var != null && wj5Var.c0) {
            wj5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        wj5 wj5Var2 = this.P1;
        if (wj5Var2 != null && wj5Var2.c0) {
            wj5Var2.f(true);
            z = true;
        }
        if (z) {
            pm.i3(new xi1(this, iqbVar, (byte) 16), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Qd.a(true, true);
            t7 t7Var = this.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            s6 s6Var = this.k0;
            if (s6Var != null) {
                s6Var.e(8);
            }
            fr2 fr2Var = this.j0;
            if (fr2Var != null) {
                fr2Var.b(false);
            }
            t7 t7Var2 = this.o0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.t0;
            if (t7Var3 != null && this.ta) {
                t7Var3.setVisibility(8);
            }
            s6 s6Var2 = this.u0;
            if (s6Var2 != null && this.ua) {
                s6Var2.e(8);
            }
            t7 t7Var4 = this.p0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.q0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.v0 = true;
            Id(0, 0, -1);
            hd(false);
            ImageView imageView = this.l3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.m3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        t7 t7Var6 = this.o0;
        if (t7Var6 != null) {
            this.td = true;
            this.p5 = false;
            t7Var6.H(false);
            this.td = false;
        }
        Gb(iqbVar, null);
        Bd(0, true);
    }

    public final void Lb(ClipData clipData, boolean z, int i) {
        int i2 = 0;
        if (this.M5 != null) {
            while (i2 < clipData.getItemCount()) {
                Uri uri = clipData.getItemAt(i2).getUri();
                if (uri != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(uri);
                    Qb(i, arrayList, z);
                }
                i2++;
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        while (i2 < clipData.getItemCount()) {
            Uri uri2 = clipData.getItemAt(i2).getUri();
            if (uri2 != null) {
                arrayList2.add(uri2);
            }
            i2++;
        }
        Qb(i, arrayList2, z);
    }

    public final void Lc() {
        String str;
        if (this.Qc != null) {
            return;
        }
        if (this.K5 != null) {
            str = getMessagesController().e1(this.K5.Z1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = rf6.M0(2131743224, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(rf6.a0(null, null, 2131743225, str));
        alertDialog$Builder.j(rf6.M0(2131751258, null), new xl1(this, (byte) 17));
        alertDialog$Builder.g(rf6.M0(2131752532, null), new xl1(this, (byte) 18));
        bfVar.setOnDismissListener(new bm1(this, (byte) 7));
        this.Qc = alertDialog$Builder.o();
    }

    public final void Ld() {
        boolean z;
        if (this.C1 == null) {
            return;
        }
        if ((!getMediaDataController().c1.isEmpty() && this.L3 && !this.K3) || (this.k4 == 7 && this.h4 == 2 && !this.R6.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.C1.e(6, z, true);
        this.C1.e(5, z, true);
        if (z) {
            this.C1.e(1, false, true);
        } else {
            this.a8 = 0;
        }
        this.q1.invalidate();
    }

    public final void M4() {
        long j;
        md2 md2Var = this.ya;
        if (md2Var != null) {
            if (this.B4) {
                if (md2Var.L != null) {
                    if (getParentLayout() != null) {
                        l2h.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.v4, this.q6, this.eb, this.db);
                    }
                    iqb iqbVar = this.e;
                    fyb fybVar = this.ya.L;
                    long j2 = this.q6;
                    int i = this.db;
                    int i2 = this.eb;
                    if (getParentLayout() != null) {
                        l2h.a(this, getParentLayout().getFragmentStack().indexOf(this), iqbVar, null, fybVar, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.ya.a);
                    bundle.putInt("dialog_filter_id", this.ya.b);
                    bundle.putBoolean("pulled", true);
                    wu1 g = xq4.g(this, -this.q6, this.ya.L, 0, bundle);
                    g.Aa = true;
                    fe = true;
                    presentFragment(g, true);
                    return;
                }
                return;
            }
            iqb iqbVar2 = md2Var.K;
            long j3 = 0;
            if (iqbVar2 == null) {
                j = 0;
            } else {
                j = iqbVar2.id;
            }
            if (j != 0) {
                H4();
                md2 md2Var2 = this.ya;
                iqb iqbVar3 = md2Var2.K;
                long j4 = md2Var2.d0;
                int i3 = md2Var2.a;
                int i4 = md2Var2.b;
                if (getParentLayout() != null) {
                    l2h.a(this, getParentLayout().getFragmentStack().indexOf(this), iqbVar3, null, null, j4, i3, i4);
                }
                Bundle bundle2 = new Bundle();
                iqb iqbVar4 = this.ya.K;
                if (iqbVar4 != null) {
                    j3 = iqbVar4.id;
                }
                bundle2.putLong("chat_id", j3);
                bundle2.putInt("dialog_folder_id", this.ya.a);
                bundle2.putInt("dialog_filter_id", this.ya.b);
                bundle2.putBoolean("pulled", true);
                gg7.w1(this.currentAccount).c4.edit().remove("diditem" + this.ya.d0).apply();
                wu1 wu1Var = new wu1(bundle2);
                ArrayList arrayList = this.jc;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.jc;
                    wu1Var.jc = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                wu1Var.Aa = true;
                fe = true;
                presentFragment(wu1Var, true);
            }
        }
    }

    public final void M5() {
        wu1 wu1Var = this.Ma;
        if (wu1Var != null) {
            wu1Var.M5();
        }
        float f = 0.0f;
        if (!this.yb) {
            f = pm.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float B7 = B7(pm.M(7.0f)) + f;
        if (this.k2 != null) {
            B7 += C7(v7f.a);
        }
        if (this.H1 != null) {
            B7 += pm.M(35.0f) * this.H1.I;
        }
        this.d0.setFadeZoneTop((int) ((e7() * pm.M(43.0f)) + B7));
    }

    public final void M7(boolean z) {
        sc(false, null, null, null, true, 0, null, false, 0L, z);
    }

    public final void M8(int i) {
        this.actionBar.setSubtitle(rf6.G(i, "messages", new Object[0]));
    }

    public final void M9(CharSequence charSequence, gg7 gg7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        gff[] gffVarArr;
        if (this.c6 != 0) {
            getConnectionsManager().cancelRequest(this.c6, true);
            this.c6 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = pm.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (gffVarArr = (gff[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), gff.class)) != null && gffVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (gff gffVar : gffVarArr) {
                    arrayList.add(gffVar.getURL());
                }
            }
            if (arrayList != null && this.e6 != null && arrayList.size() == this.e6.size()) {
                boolean z3 = true;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (!TextUtils.equals((CharSequence) arrayList.get(i), (CharSequence) this.e6.get(i))) {
                        z3 = false;
                    }
                }
                if (z3 && !z2) {
                    return;
                }
            }
            this.e6 = arrayList;
        } catch (Exception e) {
            qe4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                pm.h3(new zn1(this, (byte) 6));
                return;
            }
        }
        if (arrayList == null) {
            pm.h3(new zn1(this, (byte) 5));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && gg7Var.E2 == 2) {
            pm.h3(new zm1(this, gg7Var, charSequence, z));
            return;
        }
        pce pceVar = new pce();
        if (str instanceof String) {
            charSequence2 = str;
            pceVar.message = charSequence2;
        } else {
            charSequence2 = str.toString();
            pceVar.message = charSequence2;
        }
        tcd tcdVar = this.d6;
        if (tcdVar == null || !charSequence2.equals(tcdVar.displayedText)) {
            int i2 = this.tc + 1;
            this.tc = i2;
            jo1 jo1Var = new jo1(this, i2, pceVar, (byte) 0);
            HashMap hashMap = this.uc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.uc = hashMap;
            }
            tcd tcdVar2 = (tcd) hashMap.get(pceVar.message);
            if (tcdVar2 != null) {
                jo1Var.a(Boolean.TRUE, tcdVar2);
                return;
            }
            p pVar = new p(this, pceVar, jo1Var, (byte) 6);
            if (this.c6 != 0) {
                getConnectionsManager().cancelRequest(this.c6, true);
            }
            this.c6 = getConnectionsManager().sendRequestTyped(pceVar, new mc((byte) 0), new ye2(this, pVar, (byte) 7));
            getConnectionsManager().bindRequestToGuid(this.c6, this.classGuid);
        }
    }

    public final void Ma(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        t7 t7Var;
        int i2;
        wj5 wj5Var = this.O1;
        if (wj5Var != null && wj5Var.c0) {
            wj5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        wj5 wj5Var2 = this.P1;
        if (wj5Var2 != null && wj5Var2.c0) {
            wj5Var2.f(true);
            z = true;
        }
        if (z) {
            pm.i3(new am1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Qd.a(true, true);
            t7 t7Var2 = this.n0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            s6 s6Var = this.k0;
            if (s6Var != null) {
                s6Var.e(8);
            }
            fr2 fr2Var = this.j0;
            if (fr2Var != null) {
                fr2Var.b(false);
            }
            if ((this.w4 == 0 || (i2 = this.k4) == 3 || i2 == 8) && (t7Var = this.o0) != null) {
                t7Var.setVisibility(0);
            }
            t7 t7Var3 = this.t0;
            if (t7Var3 != null && this.ta) {
                t7Var3.setVisibility(8);
            }
            s6 s6Var2 = this.u0;
            if (s6Var2 != null && this.ua) {
                s6Var2.e(8);
            }
            t7 t7Var4 = this.p0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.q0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.v0 = true;
            Id(0, 0, -1);
            hd(false);
        }
        if ((this.w4 == 0 || this.B4 || (i = this.k4) == 3 || i == 8) && !iif.B(this.f)) {
            if (str == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.p5 = z2;
            t7 t7Var6 = this.o0;
            if (t7Var6 != null) {
                t7Var6.H(z2);
            }
        }
        t7 t7Var7 = this.o0;
        if (t7Var7 != null) {
            t7Var7.Q(str, false);
        }
        cw6 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.M3 = str2;
        mediaDataController.b2(str2, this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, !TextUtils.isEmpty(str), this.J3);
        Bd(0, true);
    }

    public final void Mb(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (y5()) {
            if (!TextUtils.isEmpty(str)) {
                fba d = fba.d(str, this.q6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                d.K = h7();
                d.Q = j;
                d.L = z2;
                d.S = 0L;
                d.T = t7();
                d.V = this.D5;
                hba.B(this.currentAccount).q0(d);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                fba c = fba.c((s8d) obj, this.q6, null, null, null, null, z, i, 0);
                c.K = h7();
                c.Q = j2;
                c.L = z2;
                c.S = 0L;
                c.T = t7();
                c.V = this.D5;
                getSendMessagesHelper().q0(c);
                j2 = 0;
            }
            K4();
        }
    }

    public final void Mc(View view, CharSequence charSequence, boolean z) {
        wj5 wj5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((wj5Var = this.F2) != null && wj5Var.c0)) {
                this.F2.v(pm.X2(rf6.a0("SlowModeHint", null, 2131744803, charSequence)));
                if (z) {
                    this.F2.A(view, true);
                }
            }
        }
    }

    public final void Md(String str) {
        if (this.k4 == 7 && !TextUtils.equals(this.N3, str)) {
            k6();
            Ec(true);
            this.N3 = str;
            this.M3 = str;
            k5(false);
            Q5(true);
            this.k7 = 0L;
            this.H7 = false;
            qi5.a(this.currentAccount).b(this.h4).a();
            this.f4.f();
            this.e4.requestLayout();
            if (this.e4.getLayoutManager() != null) {
                this.e4.getLayoutManager().m0(0);
            }
            Kd();
            this.w2.e(true, true);
            X6();
        }
    }

    @Override
    public final boolean N() {
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            if (!xr1Var.G7) {
                az1 az1Var = xr1Var.d2;
                if (az1Var != null && az1Var.isShown()) {
                    return true;
                }
                return false;
            }
            xr1Var.u8 = SystemClock.uptimeMillis();
            xr1Var.v8 = true;
            if (SystemClock.uptimeMillis() - xr1Var.x8 > 500) {
                xr1Var.m3();
            }
            d79 d79Var = xr1Var.k1;
            if (d79Var != null) {
                d79Var.setAlpha(0.0f);
            }
            ma2 I0 = xr1Var.I0();
            if (I0 != null) {
                I0.setInputBubbleExtraAlpha(1.0f);
            }
            xr1Var.h8 = 1.0f;
            ValueAnimator valueAnimator = xr1Var.i8;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (xr1Var.R7 != null) {
                xr1Var.n3(1000L);
            }
            try {
                xr1Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            xr1Var.invalidate();
            return true;
        }
        return false;
    }

    public final void N4(boolean z, boolean z2) {
        long j;
        svb U;
        Long l;
        trc trcVar;
        fac facVar;
        long j2;
        z77 z77Var;
        fyb g;
        fac facVar2;
        z77 z77Var2;
        String str;
        int Z;
        b1d b1dVar;
        long j3;
        int i;
        long j4;
        Paint.FontMetricsInt fontMetricsInt;
        pn pnVar;
        l5c l5cVar;
        long j5;
        fac facVar3;
        Pair pair;
        Long l2;
        svb svbVar;
        if (this.e0 != null) {
            int i2 = this.k4;
            int i3 = 8;
            if (i2 == 0 || i2 == 8 || (i2 == 3 && getUserConfig().e() == o7())) {
                long j6 = 0;
                if (this.k4 == 8) {
                    if (gd2.p0(this.e)) {
                        if (this.w4 == 0 && gd2.A(this.currentAccount, this.e, 24)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                nu1 nu1Var = null;
                nu1 nu1Var2 = null;
                nu1Var = null;
                nu1Var = null;
                nu1Var = null;
                if (d8()) {
                    bm6 bm6Var = (bm6) getMediaDataController().x1.f(this.q6);
                    if (bm6Var != null && bm6Var.m() > 0) {
                        pair = new Pair(Long.valueOf(bm6Var.j(0)), bm6Var.n(0));
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        l2 = (Long) pair.first;
                        svbVar = (svb) pair.second;
                    } else {
                        l2 = null;
                        svbVar = null;
                    }
                    U = svbVar;
                    l = l2;
                } else {
                    cw6 mediaDataController = getMediaDataController();
                    long j7 = this.q6;
                    if (this.k4 == 3) {
                        j = 0;
                    } else {
                        j = this.w4;
                    }
                    U = mediaDataController.U(j7, j);
                    l = null;
                }
                xr1 xr1Var = this.e0;
                if (U != null) {
                    trcVar = U.rich_message;
                } else {
                    trcVar = null;
                }
                xr1Var.setRichDraftPreview(trcVar);
                xv6 V = cw6.e0(this.currentAccount).V(this.q6, b());
                if (U != null && (l5cVar = U.reply_to) != null && l5cVar.reply_to_msg_id != 0) {
                    cw6 mediaDataController2 = getMediaDataController();
                    long j8 = this.q6;
                    if (l != null) {
                        j5 = l.longValue();
                    } else {
                        j5 = this.w4;
                    }
                    bm6 bm6Var2 = (bm6) mediaDataController2.y1.f(j8);
                    if (bm6Var2 == null) {
                        facVar3 = null;
                    } else {
                        facVar3 = (fac) bm6Var2.f(j5);
                    }
                    facVar = facVar3;
                } else {
                    facVar = null;
                }
                if ((!z2 || U == null) && this.e0.getFieldText() != null && (this.k4 != 0 || getUserConfig().e() != a() || U == null || this.od >= U.date)) {
                    if (z && U == null) {
                        this.e0.setFieldText("");
                        this.e0.setEffectId(0L);
                        M7(true);
                    }
                } else if (V != null) {
                    this.e0.setVoiceDraft(V);
                } else if (U != null) {
                    this.od = U.date;
                    xr1 xr1Var2 = this.e0;
                    xr1Var2.P3 = null;
                    xr1Var2.Q3 = !U.no_webpage;
                    boolean isEmpty = U.entities.isEmpty();
                    ?? r11 = U.message;
                    if (!isEmpty) {
                        r11 = SpannableStringBuilder.valueOf(r11);
                        Collections.sort(U.entities, cw6.j2);
                        int i4 = 0;
                        while (i4 < U.entities.size()) {
                            fec fecVar = U.entities.get(i4);
                            if (!(fecVar instanceof gec)) {
                                if (fecVar instanceof wec) {
                                    j3 = j6;
                                    i = i3;
                                    j4 = ((wec) fecVar).user_id;
                                } else {
                                    j3 = j6;
                                    i = i3;
                                    if (!(fecVar instanceof mec) && !(fecVar instanceof yec)) {
                                        if (fecVar instanceof jec) {
                                            ?? obj = new Object();
                                            obj.a |= 1;
                                            rte rteVar = new rte(obj, 0);
                                            int i5 = fecVar.offset;
                                            cw6.f(rteVar, i5, fecVar.length + i5, r11, true);
                                        } else if (fecVar instanceof uec) {
                                            ?? obj2 = new Object();
                                            obj2.a |= 2;
                                            rte rteVar2 = new rte(obj2, 0);
                                            int i6 = fecVar.offset;
                                            cw6.f(rteVar2, i6, fecVar.length + i6, r11, true);
                                        } else if (fecVar instanceof afc) {
                                            ?? obj3 = new Object();
                                            obj3.a |= i;
                                            rte rteVar3 = new rte(obj3, 0);
                                            int i7 = fecVar.offset;
                                            cw6.f(rteVar3, i7, fecVar.length + i7, r11, true);
                                        } else if (fecVar instanceof dfc) {
                                            ?? obj4 = new Object();
                                            obj4.a |= 16;
                                            rte rteVar4 = new rte(obj4, 0);
                                            int i8 = fecVar.offset;
                                            cw6.f(rteVar4, i8, fecVar.length + i8, r11, true);
                                        } else if (fecVar instanceof bfc) {
                                            gff gffVar = new gff(fecVar.url, null);
                                            int i9 = fecVar.offset;
                                            r11.setSpan(gffVar, i9, fecVar.length + i9, 33);
                                        } else if (fecVar instanceof zec) {
                                            ?? obj5 = new Object();
                                            obj5.a |= 256;
                                            rte rteVar5 = new rte(obj5, 0);
                                            int i10 = fecVar.offset;
                                            cw6.f(rteVar5, i10, fecVar.length + i10, r11, true);
                                        } else if (fecVar instanceof iec) {
                                            int i11 = fecVar.offset;
                                            q69.e(r11, i11, fecVar.length + i11, fecVar.collapsed);
                                        } else if (fecVar instanceof nec) {
                                            try {
                                                fontMetricsInt = this.e0.getEditField().getPaint().getFontMetricsInt();
                                            } catch (Exception e) {
                                                qe4.g(e, false);
                                                fontMetricsInt = null;
                                            }
                                            nec necVar = (nec) fecVar;
                                            if (necVar.document != null) {
                                                pnVar = new pn(necVar.document, fontMetricsInt);
                                            } else {
                                                pnVar = new pn(necVar.document_id, fontMetricsInt);
                                            }
                                            int i12 = fecVar.offset;
                                            r11.setSpan(pnVar, i12, fecVar.length + i12, 33);
                                        }
                                    } else {
                                        ?? obj6 = new Object();
                                        obj6.a |= 4;
                                        rte rteVar6 = new rte(obj6, 0);
                                        int i13 = fecVar.offset;
                                        cw6.f(rteVar6, i13, fecVar.length + i13, r11, true);
                                    }
                                    i4++;
                                    i3 = i;
                                    j6 = j3;
                                }
                            } else {
                                j3 = j6;
                                i = i3;
                                j4 = ((gec) fecVar).user_id.user_id;
                            }
                            if (fecVar.offset + fecVar.length < r11.length() && r11.charAt(fecVar.offset + fecVar.length) == ' ') {
                                fecVar.length++;
                            }
                            hff hffVar = new hff(String.valueOf(j4), 3, null);
                            int i14 = fecVar.offset;
                            r11.setSpan(hffVar, i14, fecVar.length + i14, 33);
                            i4++;
                            i3 = i;
                            j6 = j3;
                        }
                    }
                    j2 = j6;
                    this.e0.X1(r11, true);
                    if (getArguments().getBoolean("hasUrl", false)) {
                        this.e0.setSelection(U.message.indexOf(10) + 1);
                        pm.i3(new tp1(this, (byte) 3), 700L);
                    }
                    this.e0.setEffectId(U.effect);
                    if (U != null && (b1dVar = U.suggested_post) != null) {
                        ha7 b = ha7.b(b1dVar);
                        this.D5 = b;
                        wc(b);
                    }
                    z77Var = this.K5;
                    if (z77Var != null || this.q4 == z77Var) {
                        if (facVar == null && ((z77Var2 = this.q4) == null || z77Var2.j1() != facVar.id)) {
                            z77 z77Var3 = new z77(this.currentAccount, facVar, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.K5 = z77Var3;
                            l5c l5cVar2 = U.reply_to;
                            if (l5cVar2 != null) {
                                int i15 = l5cVar2.flags;
                                if ((i15 & 4) != 0 || l5cVar2.quote_rich != null) {
                                    ArrayList<urc> arrayList = l5cVar2.quote_rich;
                                    int i16 = -1;
                                    if (arrayList != null) {
                                        int i17 = l5cVar2.quote_offset;
                                        if (!arrayList.isEmpty()) {
                                            z77.E0(z77Var3.k);
                                            ?? obj7 = new Object();
                                            obj7.a = z77Var3;
                                            obj7.b = -1;
                                            obj7.c = -1;
                                            obj7.d = -1;
                                            obj7.m = true;
                                            obj7.e(i17, arrayList);
                                            nu1Var2 = obj7;
                                        }
                                        this.I5 = nu1Var2;
                                    } else {
                                        String str2 = l5cVar2.quote_text;
                                        if ((i15 & 16) != 0) {
                                            i16 = l5cVar2.quote_offset;
                                        }
                                        fac facVar4 = z77Var3.k;
                                        if (facVar4 != null && (str = facVar4.message) != null && str2 != null && (Z = z77.Z(i16, str, str2)) >= 0) {
                                            z77.E0(z77Var3.k);
                                            nu1Var = new nu1(Z, str2.length() + Z, z77Var3);
                                        }
                                        this.I5 = nu1Var;
                                    }
                                }
                            }
                            o5(false);
                            nu1 nu1Var3 = this.I5;
                            z77 z77Var4 = this.K5;
                            if (nu1Var3 != null) {
                                vc(z77Var4, nu1Var3);
                            } else {
                                uc(z77Var4);
                            }
                            hd(false);
                            return;
                        } else if (l == null && l.longValue() != j2 && this.e != null && (g = getMessagesController().m4.g(this.e.id, l.longValue())) != null && (facVar2 = g.topicStartMessage) != null) {
                            z77 z77Var5 = new z77(this.currentAccount, facVar2, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.K5 = z77Var5;
                            z77Var5.j1 = g;
                            uc(z77Var5);
                            hd(false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                j2 = 0;
                if (U != null) {
                    ha7 b2 = ha7.b(b1dVar);
                    this.D5 = b2;
                    wc(b2);
                }
                z77Var = this.K5;
                if (z77Var != null) {
                }
                if (facVar == null) {
                }
                if (l == null) {
                }
            }
        }
    }

    public final void N5() {
        if (this.f1 != null) {
            this.f1.setPadding(pm.M(7.0f) + ((int) ((1.0f - e7()) * (1.0f - this.Pd.e) * x7())), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        }
    }

    public final void N6(CharSequence charSequence, ArrayList arrayList) {
        if (this.M5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            z77 z77Var = this.M5;
            if (!isEmpty) {
                z77Var.y1 = charSequence;
                z77Var.z1 = arrayList;
            } else if (z77Var.T3()) {
                z77 z77Var2 = this.M5;
                z77Var2.y1 = "";
                z77Var2.z1 = new ArrayList();
            } else {
                xr1 xr1Var = this.e0;
                if (xr1Var != null) {
                    this.M5.y1 = xr1Var.getFieldText();
                    z77 z77Var3 = this.M5;
                    if (z77Var3.y1 == null && !TextUtils.isEmpty(z77Var3.k.message)) {
                        this.M5.y1 = "";
                    }
                }
            }
        }
    }

    public final void N7(boolean z) {
        if (this.q3.getTag() != null && !this.w3) {
            if (!this.C3 || this.y3) {
                this.q3.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.z3 = animatorSet;
                    animatorSet.setDuration(150L);
                    this.z3.playTogether(ObjectAnimator.ofFloat(this.q3, View.ALPHA, 0.0f));
                    this.z3.addListener(new wp1(this, (byte) 6));
                    this.z3.setStartDelay(this.t3);
                    this.z3.start();
                } else {
                    AnimatorSet animatorSet2 = this.z3;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                        this.z3 = null;
                    }
                    this.q3.setAlpha(0.0f);
                }
                this.t3 = (short) 500;
            }
        }
    }

    public final void N8(int i) {
        if (i != 0) {
            pm.h3(new nm1(this, i, (byte) 6));
        } else {
            this.actionBar.setSubtitle(rf6.M0(2131747728, null));
        }
    }

    public final void N9(int i, z77 z77Var) {
        if (i == 1) {
            ?? tLMethod = new TLMethod();
            tLMethod.id = getMessagesController().u1(this.f);
            getConnectionsManager().sendRequest(tLMethod, new nn1(this, (byte) 2));
            return;
        }
        fba c = fba.c(getUserConfig().f(), this.q6, z77Var, this.q4, null, null, true, 0, 0);
        c.K = h7();
        hba.B(this.currentAccount).q0(c);
        if (this.k4 == 0) {
            oa(false);
        }
        M7(false);
    }

    public final void Na(s8d s8dVar) {
        boolean z;
        wj5 wj5Var = this.O1;
        if (wj5Var != null && wj5Var.c0) {
            wj5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        wj5 wj5Var2 = this.P1;
        if (wj5Var2 != null && wj5Var2.c0) {
            wj5Var2.f(true);
            z = true;
        }
        if (z) {
            pm.i3(new so1(this, s8dVar, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Qd.a(true, true);
            t7 t7Var = this.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            s6 s6Var = this.k0;
            if (s6Var != null) {
                s6Var.e(8);
            }
            fr2 fr2Var = this.j0;
            if (fr2Var != null) {
                fr2Var.b(false);
            }
            t7 t7Var2 = this.o0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.t0;
            if (t7Var3 != null && this.ta) {
                t7Var3.setVisibility(8);
            }
            s6 s6Var2 = this.u0;
            if (s6Var2 != null && this.ua) {
                s6Var2.e(8);
            }
            t7 t7Var4 = this.p0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.q0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.v0 = true;
            Id(0, 0, -1);
            hd(false);
            ImageView imageView = this.l3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.m3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        t7 t7Var6 = this.o0;
        if (t7Var6 != null) {
            this.td = true;
            this.p5 = false;
            t7Var6.H(false);
            this.td = false;
        }
        Gb(null, s8dVar);
        Bd(0, true);
    }

    public final void Nb(int i, ArrayList arrayList, boolean z, boolean z2) {
        String str;
        String str2;
        int i2 = 0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ds6 ds6Var = (ds6) obj;
                ?? obj2 = new Object();
                if (!ds6Var.b && (str2 = ds6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = ds6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = ds6Var.c;
                obj2.f = ds6Var.g;
                obj2.p = ds6Var.d();
                obj2.o = ds6Var.b;
                obj2.q = ds6Var.i();
                obj2.z = ds6Var.m;
                obj2.A = ds6Var.P;
                CharSequence charSequence = ds6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = ds6Var.n;
                obj2.j = ds6Var.r;
                obj2.h = ds6Var.x;
                obj2.k = ds6Var.s;
                obj2.r = ds6Var.L;
                obj2.x = ds6Var.c();
                arrayList2.add(obj2);
                ds6Var.e();
            }
            N6(((gba) arrayList2.get(0)).d, ((gba) arrayList2.get(0)).i);
            hba.W(getAccountInstance(), arrayList2, this.q6, this.K5, this.q4, null, this.I5, z2, true, null, null, z, i, 0, ((gba) arrayList2.get(0)).t, null, h7(), 0L, false, 0L, t7(), this.D5, null, false);
            K4();
            xr1 xr1Var = this.e0;
            if (xr1Var != null) {
                xr1Var.setFieldText("");
            }
        }
        if (i != 0) {
            int i4 = this.l4;
            if (i4 == -1) {
                this.l4 = 0;
            } else {
                i2 = i4;
            }
            this.l4 = arrayList.size() + i2;
            Hd(true);
        }
    }

    public final void Nc(ha7 ha7Var) {
        if (this.M5 == null) {
            return;
        }
        new ga7(getParentActivity(), this.currentAccount, this.q6, ha7Var, this, getResourceProvider(), 0, new zl1(this, (byte) 9)).show();
    }

    public final void Nd() {
        xr1 xr1Var;
        if (this.X != null) {
            this.L0.setBackground(null);
            this.L0.setOnClickListener(null);
            boolean z = true;
            if (this.k4 == 3 && o7() == 2666000) {
                this.L0.setText(rf6.M0(2131753836, null));
                this.X.setVisibility(0);
                this.b2.setVisibility(8);
                this.b2.setTag(null);
                vd();
                bib bibVar = this.w1;
                if (bibVar != null) {
                    bibVar.f();
                }
            } else {
                iqb iqbVar = this.e;
                if (iqbVar != null && !gd2.n(iqbVar)) {
                    iqb iqbVar2 = this.e;
                    if (!gd2.p(iqbVar2) && !gd2.u(iqbVar2) && !gd2.s(iqbVar2) && !gd2.v(iqbVar2) && !gd2.l(iqbVar2) && !gd2.o(iqbVar2) && !gd2.t(iqbVar2)) {
                        iqb iqbVar3 = this.e;
                        if (!iqbVar3.gigagroup && (!gd2.T(iqbVar3) || this.e.megagroup)) {
                            iqb iqbVar4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = iqbVar4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (gd2.s0(iqbVar4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231133).mutate();
                                    int i = ave.xi;
                                    mutate.setTint(getThemedColor(i));
                                    this.U0 = mutate;
                                    this.R0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, pm.M(14.0f), pm.M(14.0f));
                                    in2 in2Var = new in2(null, mutate, pm.M(-6.0f), pm.M(-6.0f));
                                    int M = pm.M(14.0f);
                                    int M2 = pm.M(14.0f);
                                    in2Var.e = M;
                                    in2Var.f = M2;
                                    int M3 = pm.M(14.0f);
                                    int M4 = pm.M(14.0f);
                                    in2Var.h = M3;
                                    in2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(rf6.M0(2131753536, null)));
                                    spannableStringBuilder.setSpan(new nq4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(in2Var, 1), 0, 1, 33);
                                    TextView textView = this.L0;
                                    int i2 = ave.c6;
                                    bwe.R(textView, ave.e0(0, ave.v0(null, i2, false)), null, bwe.M(i2), null);
                                    this.L0.setText(spannableStringBuilder);
                                    this.L0.setOnClickListener(new em1(this, (byte) 1));
                                } else {
                                    this.L0.setText(rf6.M0(2131749193, null));
                                }
                            } else {
                                boolean F1 = pm.F1(iqbVar4.banned_rights);
                                TextView textView2 = this.L0;
                                if (F1) {
                                    textView2.setText(rf6.M0(2131745120, null));
                                } else {
                                    textView2.setText(rf6.a0("SendMessageRestricted", null, 2131745121, rf6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.X.setVisibility(0);
                            this.b2.setVisibility(8);
                            this.b2.setTag(null);
                            vd();
                            bib bibVar2 = this.w1;
                            if (bibVar2 != null) {
                                bibVar2.f();
                            }
                        }
                    }
                }
                b6(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.r1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.L0.setText(rf6.M0(2131751052, null));
                        this.X.setVisibility(0);
                        this.e0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        dd8.p("AwaitingEncryption", null, 2131753711, new Object[]{c50.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.L0);
                        this.X.setVisibility(0);
                        this.e0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.L0.setText(rf6.M0(2131751051, null));
                        this.X.setVisibility(0);
                        this.e0.setVisibility(4);
                        this.e0.setFieldText("");
                        getMediaDataController().G(this.q6, this.w4, false);
                    } else {
                        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                            this.X.setVisibility(4);
                            if (!this.inPreviewMode && !this.yb && this.k4 != 3) {
                                this.e0.setVisibility(0);
                            }
                        }
                        z = false;
                    }
                    p5();
                    Y4(false);
                } else {
                    this.X.setVisibility(4);
                    if (this.w1 != null && (xr1Var = this.e0) != null && xr1Var.O0()) {
                        this.w1.e();
                        return;
                    }
                    return;
                }
            }
            if (this.inPreviewMode) {
                this.X.setVisibility(4);
            }
            if (z) {
                this.e0.R0(false);
                if (getParentActivity() != null) {
                    pm.x1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    @Override
    public final boolean O() {
        return this.H8;
    }

    public final boolean O4() {
        if (!gd2.u0(this.e)) {
            s8d s8dVar = this.f;
            if (!iif.w(s8dVar) || !s8dVar.bot_forum_sidebar) {
                if (!iif.w(this.f) && !gd2.a(this.e)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void O5() {
        float f = this.ca;
        gs1 gs1Var = this.H1;
        if (gs1Var != null) {
            gs1Var.setTranslationY(f);
            f += pm.M(35.0f) * this.H1.I;
        }
        vr1 vr1Var = this.I1;
        if (vr1Var != null) {
            vr1Var.setTranslationY(f);
        }
        float e7 = (e7() * pm.M(43.0f)) + f;
        z7f z7fVar = this.k2;
        v7f v7fVar = v7f.a;
        if (z7fVar != null) {
            z7fVar.setSideMenuBackgroundMarginTop((e7() * B7(pm.M(7.0f))) + e7);
            float C7 = C7(v7fVar);
            float a = qwh.a(this.Pd.e);
            float e72 = e7();
            e7 += qwh.a(Math.min(o3i.a(qwh.a(a), 0.0f, 1.0f), o3i.a(qwh.a(e72), 0.0f, 1.0f))) * C7;
        }
        xz1 xz1Var = this.f1;
        if (xz1Var != null) {
            xz1Var.setTranslationY((e7 - pm.M(5.0f)) - (e7() * C7(v7fVar)));
        }
    }

    public final void O6() {
        CharSequence charSequence;
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            charSequence = xr1Var.getFieldText();
        } else {
            charSequence = null;
        }
        N6(charSequence, null);
    }

    public final void O7(boolean z) {
        if (this.r3.getTag() != null && !this.x3) {
            if (!this.D3 || this.y3) {
                this.r3.setTag(null);
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B3, 0.0f);
                    this.A3 = ofFloat;
                    ofFloat.setDuration(150L);
                    this.A3.addUpdateListener(new jm1(this, (byte) 0));
                    this.A3.addListener(new wp1(this, (byte) 8));
                    this.A3.setStartDelay(this.t3);
                    this.A3.start();
                } else {
                    ValueAnimator valueAnimator = this.A3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.A3 = null;
                    }
                    this.B3 = 0.0f;
                    od();
                }
                this.t3 = (short) 500;
            }
        }
    }

    public final void O8(TLObject tLObject) {
        if (tLObject instanceof pnd) {
            if (!((pnd) tLObject).messages.isEmpty()) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = getMessagesController().n1(this.q6);
                tLMethod.offset_date = this.U7 + 86400;
                tLMethod.limit = 1;
                getConnectionsManager().sendRequest(tLMethod, new ym(this, tLObject, (byte) 16));
                return;
            }
            this.actionBar.setSubtitle(rf6.M0(2131747728, null));
        }
    }

    public final void O9() {
        this.Ka = null;
        this.E0.setOnInterceptTouchListener(null);
        Ub(this.q1, true);
        gf2.e(this.currentAccount).a.clear();
    }

    public final void Oa(wx5 wx5Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) wx5Var.H;
        yc2 yc2Var = new yc2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new uh2(this, wx5Var, (byte) 14), getResourceProvider());
        yc2Var.e(this.q6, b(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(yc2Var.f);
        wx5Var.J0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final bf2 Ob(z77 z77Var) {
        if (z77Var != null && !z77Var.b4() && z77Var.y4() && z77Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(z77Var.j1(), this.q6);
            z77Var.I0 = true;
            if (z77Var.c4() || (!z77Var.t4() && !z77Var.g5())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(z77Var);
                wd(arrayList, true);
            }
            return new bf2(this, T, z77Var, (byte) 14);
        }
        return null;
    }

    public final void Oc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.fc == null) {
            ms1 ms1Var = new ms1(this, this, getParentActivity(), this.currentAccount, this.Na);
            this.fc = ms1Var;
            ms1Var.setPadding(pm.M(4.0f), pm.M(24.0f), pm.M(4.0f), pm.M(0.0f));
            this.fc.setDelegate(new ns1(this));
            this.fc.setTop(true);
            int i2 = 0;
            this.fc.setClipChildren(false);
            this.fc.setClipToPadding(false);
            this.fc.setVisibility(0);
            ms1 ms1Var2 = this.fc;
            if (ms1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745401;
            } else {
                i = 2131745400;
            }
            ms1Var2.setHint(rf6.M0(i, null));
            this.q1.addView(this.fc, g2i.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.fc.m(null, null, true);
            this.fc.setTranslationY(-pm.M(12.0f));
            this.fc.setScaleY(0.4f);
            this.fc.setScaleX(0.4f);
            this.fc.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(t43.h).start();
            Od();
            ms1 ms1Var3 = this.fc;
            float f = this.ca;
            gs1 gs1Var = this.H1;
            if (gs1Var != null) {
                i2 = gs1Var.getCurrentHeight();
            }
            ms1Var3.setTranslationY(f + i2);
        }
    }

    public final void Od() {
        boolean z;
        int i;
        int i2;
        r77 r77Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.t6;
        if (i3 == 0) {
            ArrayList<z77> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    z77 z77Var = (z77) sparseArrayArr[i4].valueAt(i5);
                    if (z77Var.L2()) {
                        u77 D7 = D7(z77Var);
                        if (D7 != null) {
                            r77Var = D7.e(z77Var);
                        } else {
                            r77Var = null;
                        }
                        if (r77Var != null) {
                            if (!r77Var.h) {
                            }
                        }
                    }
                    arrayList.add(z77Var);
                }
            }
            ms1 ms1Var = this.fc;
            if (ms1Var != null) {
                ms1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.fc.getSelectedReactions().isEmpty();
                z = !isEmpty;
                ms1 ms1Var2 = this.fc;
                if (isEmpty) {
                    i2 = 2131745401;
                } else {
                    i2 = 2131745400;
                }
                ms1Var2.setHint(rf6.M0(i2, null));
                pm.i3(new i00(this, (byte) 4), 120L);
            } else {
                z = !c99.f(arrayList).isEmpty();
            }
            t7 i6 = this.actionBar.v(null).i(28);
            if (i6 != null) {
                if (z) {
                    i = 2131231911;
                } else {
                    i = 2131231913;
                }
                d79 d79Var = i6.y;
                if (d79Var != null && i6.H != i) {
                    i6.H = i;
                    pm.Q3(d79Var, i);
                }
            }
        }
        if (this.Ha != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                arrayList2.add((z77) sparseArray.valueAt(i7));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                arrayList2.add((z77) sparseArray2.valueAt(i8));
            }
            this.Ha.setSelectedMessages(arrayList2);
        }
    }

    public final ArrayList P4(ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        ArrayList arrayList2 = this.K4;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            z77 z77Var = (z77) arrayList.get(i2);
            if (i2 <= 0 || z77Var.h1() == 0 || z77Var.h1() != ((z77) arrayList.get(i2 - 1)).h1()) {
                while (i < arrayList2.size() && (((z77) arrayList2.get(i)).k.date < z77Var.k.date || (i > 0 && ((z77) arrayList2.get(i)).h1() != 0 && ((z77) arrayList2.get(i)).h1() == ((z77) arrayList2.get(i - 1)).h1()))) {
                    arrayList3.add((z77) arrayList2.get(i));
                    i++;
                }
            }
            arrayList3.add(z77Var);
        }
        if (z) {
            while (i < arrayList2.size()) {
                arrayList3.add((z77) arrayList2.get(i));
                i++;
            }
        }
        arrayList2.subList(0, i).clear();
        return arrayList3;
    }

    public final void P5() {
        ArrayList arrayList;
        jfc jfcVar;
        int i;
        z77 z77Var;
        fhc fhcVar;
        int indexOf;
        SparseArray sparseArray = this.S6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            bm6 bm6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.R6;
                if (i3 >= size) {
                    break;
                }
                z77 z77Var2 = (z77) sparseArray.valueAt(i3);
                if (z77Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(z77Var2.k.action instanceof scc) && (jfcVar = z77Var2.C.k.fwd_from) != null && z77.G1(jfcVar.saved_from_peer) == this.q6 && (i = z77Var2.C.k.fwd_from.channel_post) != 0 && (z77Var = (z77) this.L6[i2].get(i)) != null && (fhcVar = z77Var.k.replies) != null) {
                        fhcVar.replies++;
                        z77Var.k1 = true;
                        fac facVar = z77Var2.k;
                        bnc bncVar = facVar.from_id;
                        if (bncVar == null) {
                            bncVar = facVar.peer_id;
                        }
                        int size2 = fhcVar.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (z77.G1(z77Var.k.replies.recent_repliers.get(i4)) == z77.G1(bncVar)) {
                                z77Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        z77Var.k.replies.recent_repliers.add(i2, bncVar);
                        if (!z77Var2.b4()) {
                            z77Var.k.replies.max_id = z77Var2.j1();
                        }
                        wi7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int j1 = z77Var.j1();
                        fhc fhcVar2 = z77Var.k.replies;
                        messagesStorage.a.b(new qg7(messagesStorage, j1, j, 1, fhcVar2.recent_repliers, fhcVar2.max_id));
                        if (z77Var.L2()) {
                            u77 u77Var = (u77) this.U6.f(z77Var.h1());
                            if (u77Var != null) {
                                ArrayList arrayList4 = u77Var.d;
                                if (bm6Var == null) {
                                    bm6Var = new bm6();
                                }
                                bm6Var.k(u77Var.a, u77Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((z77) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.H0 != null && (indexOf = arrayList.indexOf(z77Var)) >= 0) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(Integer.valueOf(indexOf + this.H0.N));
                        }
                    }
                }
                i3++;
                i2 = 0;
            }
            if (arrayList2 != null) {
                int size4 = arrayList2.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    sparseArray.remove(((Integer) arrayList2.get(i6)).intValue());
                }
            }
            if (this.H0 != null) {
                if (bm6Var != null) {
                    int m = bm6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        u77 u77Var2 = (u77) bm6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((z77) c50.g(1, u77Var2.d));
                        if (indexOf2 >= 0) {
                            nt1 nt1Var = this.H0;
                            if (!nt1Var.R) {
                                nt1Var.m(indexOf2 + nt1Var.N, u77Var2.d.size());
                            }
                        }
                    }
                }
                if (arrayList3 != null && !this.H0.R) {
                    int size5 = arrayList3.size();
                    for (int i8 = 0; i8 < size5; i8++) {
                        this.H0.g(((Integer) arrayList3.get(i8)).intValue());
                    }
                }
            }
        }
    }

    public final void P6(boolean z) {
        iqb iqbVar = this.e;
        if (iqbVar != null && this.y8 != null && !gd2.r0(iqbVar) && !this.e.creator) {
            lqb lqbVar = this.y8;
            long j = lqbVar.inviterId;
            if (j != 0) {
                this.r = j;
                return;
            }
            rsb rsbVar = lqbVar.participants;
            if (rsbVar != null) {
                ksb ksbVar = rsbVar.self_participant;
                if (ksbVar != null) {
                    this.r = ksbVar.inviter_id;
                    return;
                }
                long e = getUserConfig().e();
                int size = this.y8.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    ksb ksbVar2 = this.y8.participants.participants.get(i);
                    if (ksbVar2.user_id == e) {
                        this.r = ksbVar2.inviter_id;
                        return;
                    }
                }
            }
            if (z && this.r == 0) {
                getMessagesController().E(this.e.id, false);
            }
        }
    }

    public final void P7(boolean z) {
        if (!z) {
            wj5 wj5Var = this.F2;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            wj5 wj5Var2 = this.z2;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
            }
            wj5 wj5Var3 = this.B2;
            if (wj5Var3 != null) {
                wj5Var3.f(true);
            }
        }
        wj5 wj5Var4 = this.E2;
        if (wj5Var4 != null) {
            wj5Var4.f(true);
        }
        wj5 wj5Var5 = this.D2;
        if (wj5Var5 != null) {
            wj5Var5.f(true);
        }
        wj5 wj5Var6 = this.M2;
        if (wj5Var6 != null) {
            wj5Var6.f(true);
        }
        wj5 wj5Var7 = this.N2;
        if (wj5Var7 != null) {
            wj5Var7.f(true);
        }
        wj5 wj5Var8 = this.G2;
        if (wj5Var8 != null) {
            wj5Var8.f(true);
        }
        wj5 wj5Var9 = this.H2;
        if (wj5Var9 != null) {
            wj5Var9.f(true);
        }
        xvf xvfVar = this.O2;
        if (xvfVar != null) {
            xvfVar.f(true);
        }
        wj5 wj5Var10 = this.c1;
        if (wj5Var10 != null) {
            wj5Var10.f(true);
        }
        wj5 wj5Var11 = this.e1;
        if (wj5Var11 != null) {
            wj5Var11.f(true);
        }
        wj5 wj5Var12 = this.d1;
        if (wj5Var12 != null) {
            wj5Var12.f(true);
        }
    }

    public final wc2 P8(Context context) {
        yc2 yc2Var = new yc2(context, this.currentAccount, this.n0.getPopupLayout().getSwipeBack(), false, new dq1(this, (byte) 1), getResourceProvider());
        this.B1 = yc2Var;
        yc2Var.e(this.q6, b(), null);
        return this.B1.f;
    }

    public final void P9() {
        lqb lqbVar = this.y8;
        if (lqbVar != null && !this.N5) {
            iqb iqbVar = this.e;
            if (iqbVar.creator && iqbVar.megagroup && !iqbVar.gigagroup && lqbVar.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = gg7.w1(this.currentAccount).c4;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = n21.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    xl1 xl1Var = new xl1(this, (byte) 14);
                    xl1 xl1Var2 = new xl1(this, (byte) 15);
                    Pattern pattern = sk.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String z2 = pm.z2(null, 2131624054);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new jk((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(jjb.e(pm.M(320.0f), pm.M(127.17949f), z2)));
                    frameLayout.addView(view, g2i.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.Z = frameLayout;
                    bfVar.P0 = 0.3974359f;
                    bfVar.V = rf6.M0(2131749223, null);
                    bfVar.X = pm.X2(rf6.M0(2131749224, null));
                    alertDialog$Builder.j(rf6.M0(2131749225, null), xl1Var);
                    alertDialog$Builder.g(rf6.M0(2131752532, null), xl1Var2);
                    showDialog(bfVar);
                }
            }
        }
    }

    public final void Pa(long j) {
        int i = 0;
        if (j < 0) {
            if (j == a()) {
                this.t1.e(true, false);
            } else if (getMessagesController().r2(j)) {
                showDialog(new fp2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new wu1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.t1.e(true, false);
                return;
            }
            e m0 = zs0.m0(this.currentAccount, j);
            if (m0 != null) {
                presentFragment(m0);
                return;
            }
            Bundle i2 = dd8.i(j, "user_id");
            if (this.h != null && j == this.f.id) {
                i2.putLong("dialog_id", this.q6);
            }
            ProfileActivity profileActivity = new ProfileActivity(i2, null);
            s8d s8dVar = this.f;
            if (s8dVar != null && s8dVar.id == j) {
                i = 1;
            }
            profileActivity.V3(i);
            presentFragment(profileActivity);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", j);
            bundle2.putBoolean("my_profile", true);
            presentFragment(new ProfileActivity(bundle2, null));
        }
    }

    public final ym1 Pb(z77 z77Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (z77Var != null && !z77Var.b4() && z77Var.y4()) {
            fac facVar = z77Var.k;
            if (facVar.destroyTime == 0 && (i = facVar.ttl) > 0) {
                if (z) {
                    if (i != Integer.MAX_VALUE) {
                        z2 = true;
                        i2 = i;
                    } else {
                        i2 = 0;
                        z2 = false;
                    }
                    facVar.destroyTime = getConnectionsManager().getCurrentTime() + i2;
                    if (this.h != null) {
                        getMessagesController().A3(this.q6, i2, z77Var.k.random_id);
                        return null;
                    }
                    getMessagesController().B3(this.q6, z77Var.j1(), null, i2, 0L, z2);
                    return null;
                }
                return new ym1(this, z77Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Pc(z77 z77Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().I2(z77.E0(z77Var.k))) {
            fac facVar = z77Var.k;
            if (facVar == null || !facVar.noforwards) {
                ArrayList arrayList = z77Var.C2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = z77Var.v;
                    if (z77Var.C2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = z77Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && oia.H <= 2 && !this.O9 && this.P9 <= this.e0.getTop() - pm.M(60.0f)) {
                    this.O9 = true;
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    int i = oia.H + 1;
                    oia.H = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.N9 == null) {
                        xs1 xs1Var = new xs1(this, this.Na, getParentActivity());
                        this.N9 = xs1Var;
                        this.q1.addView(xs1Var, g2i.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.N9.c();
                }
            }
        }
    }

    public final void Pd() {
        wz1 wz1Var;
        s6 s6Var;
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            if (this.k4 != 1 && !this.z4 && !q8()) {
                wz1Var = null;
            } else {
                wz1Var = this.C1;
            }
            xr1Var.setSideButtonsForAttach(wz1Var);
            boolean q8 = q8();
            if (this.cc != q8) {
                this.cc = q8;
                t7 t7Var = this.n0;
                if ((t7Var != null && t7Var.getVisibility() == 0) || ((s6Var = this.k0) != null && s6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.r0 && !aVar.D()) {
                        if (this.e0.O0() && TextUtils.isEmpty(this.e0.getSlowModeTimer()) && !q8()) {
                            s6 s6Var2 = this.k0;
                            if (s6Var2 != null) {
                                s6Var2.e(0);
                            }
                            t7 t7Var2 = this.n0;
                            if (t7Var2 != null) {
                                t7Var2.setVisibility(8);
                            }
                            fr2 fr2Var = this.j0;
                            if (fr2Var != null) {
                                fr2Var.b(true);
                            }
                        } else {
                            s6 s6Var3 = this.k0;
                            if (s6Var3 != null) {
                                s6Var3.e(8);
                            }
                            t7 t7Var3 = this.n0;
                            if (t7Var3 != null) {
                                t7Var3.setVisibility(0);
                            }
                            fr2 fr2Var2 = this.j0;
                            if (fr2Var2 != null) {
                                fr2Var2.b(false);
                            }
                        }
                        fr1 fr1Var = this.t1;
                        if (fr1Var != null) {
                            fr1Var.o0 = false;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        boolean z;
        int i2;
        int i3;
        kz1 kz1Var;
        if (i == 0) {
            sa();
            return;
        }
        int i4 = 2;
        int i5 = 4;
        boolean z2 = true;
        int i6 = 0;
        if (i == 1) {
            View view = this.Z;
            if (view != null) {
                view.setAlpha(f);
                View view2 = this.Z;
                if (f > 0.0f) {
                    i5 = 0;
                }
                view2.setVisibility(i5);
            }
            if (f < 1.0f) {
                z2 = false;
            }
            if (!z2) {
                i4 = 0;
            }
            jr1 jr1Var = this.E0;
            if (jr1Var != null && jr1Var.getLayerType() != i4) {
                this.E0.setLayerType(i4, null);
            }
            if (Build.VERSION.SDK_INT < 28 && (kz1Var = this.d0) != null && kz1Var.getLayerType() != i4) {
                this.d0.setLayerType(i4, null);
            }
        } else if (i == 2) {
            sa();
            L5();
            hm8 hm8Var = this.Wd;
            if (hm8Var != null) {
                hm8Var.setAnimatedVisibility(this.Nd.e);
            }
        } else {
            int i7 = 8;
            if (i == 3) {
                zn0 zn0Var = this.Od;
                float f3 = 1.0f - zn0Var.e;
                this.f1.setAlpha(f3);
                xz1 xz1Var = this.f1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                xz1Var.setVisibility(i3);
                float f4 = 1.0f - zn0Var.e;
                z7f z7fVar = this.k2;
                if (z7fVar != null) {
                    z7fVar.setAlpha(f4);
                    z7f z7fVar2 = this.k2;
                    if (f4 <= 0.0f) {
                        i6 = 8;
                    }
                    z7fVar2.setVisibility(i6);
                }
            } else if (i == 4) {
                ke keVar = this.d4;
                zn0 zn0Var2 = this.Pd;
                if (keVar != null) {
                    float f5 = zn0Var2.e;
                    keVar.setAlpha(f5);
                    ke keVar2 = this.d4;
                    if (f5 > 0.0f) {
                        i7 = 0;
                    }
                    keVar2.setVisibility(i7);
                }
                if (zn0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                kz1 kz1Var2 = this.d0;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                kz1Var2.setVisibility(i2);
                E5();
                if (zn0Var2.e >= 1.0f) {
                    z2 = false;
                }
                jr1 jr1Var2 = this.E0;
                if (z2) {
                    i5 = 0;
                }
                jr1Var2.setVisibility(i5);
                L5();
                O5();
                N5();
                this.glassEngine.g();
            } else if (i == 5) {
                D5();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.setSearchFactor(f);
                }
            } else if (i == 6) {
                I5();
            }
        }
    }

    public final int Q4(int i) {
        z77 messageObject;
        int i2;
        int height = this.E0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View b1 = this.E0.b1(i);
            if (b1 == null) {
                break;
            }
            if (b1 instanceof hc2) {
                hc2 hc2Var = (hc2) b1;
                messageObject = hc2Var.getMessageObject();
                i2 = hc2Var.getAdditionalPaddingHeight();
            } else if (b1 instanceof wl1) {
                messageObject = ((wl1) b1).getMessageObject();
                i2 = 0;
            } else {
                continue;
                i++;
            }
            if (messageObject != null) {
                long h1 = messageObject.h1();
                boolean b4 = messageObject.b4();
                if (j != 0 && j != h1) {
                    break;
                }
                height = Math.min(height, b1.getTop());
                i3 = Math.max(i3, b1.getBottom() - i2);
                if (!b4) {
                    continue;
                } else if (h1 == 0) {
                    break;
                } else {
                    j = h1;
                }
            } else {
                continue;
            }
            i++;
        }
        return Math.max(0, i3 - height);
    }

    public final void Q5(boolean z) {
        boolean z2;
        jb();
        if (this.Lb) {
            this.Lb = false;
            this.Mb = false;
            mr1 mr1Var = this.G0;
            if (mr1Var != null) {
                mr1Var.G = true;
            }
        }
        this.R6.clear();
        this.O6.clear();
        this.P6.clear();
        this.E6.clear();
        this.U6.b();
        this.K4.clear();
        this.C4 = false;
        nt1 nt1Var = this.H0;
        if (nt1Var != null) {
            if (nt1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            Jc(z2);
        }
        jr1 jr1Var = this.E0;
        if (jr1Var != null) {
            jr1Var.setEmptyView(null);
        }
        for (int i = 0; i < 2; i++) {
            this.L6[i].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr = this.W6;
            int[] iArr2 = this.V6;
            if (encryptedChat == null) {
                iArr2[i] = Integer.MAX_VALUE;
                iArr[i] = Integer.MIN_VALUE;
            } else {
                iArr2[i] = Integer.MIN_VALUE;
                iArr[i] = Integer.MAX_VALUE;
            }
            this.X6[i] = Integer.MIN_VALUE;
            this.Y6[i] = 0;
            this.Z6[i] = false;
            this.a7[i] = false;
            this.b7[i] = true;
        }
        if (z) {
            this.f8 = true;
            this.e7 = true;
            this.d7 = true;
            this.h8 = false;
        }
        this.q5 = false;
        this.R7 = 0;
        this.Q7 = false;
        this.h7 = 0;
        this.i8 = null;
        this.c8 = 0;
        this.d8 = false;
        this.Z7 = false;
        nt1 nt1Var2 = this.H0;
        if (nt1Var2 != null && !nt1Var2.R) {
            nt1Var2.J(false);
        }
    }

    public final void Q6(defpackage.z77 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.Q6(z77, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void Q7() {
        ValueAnimator valueAnimator = this.kc;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        wl1 wl1Var = this.s3;
        if (wl1Var != null && wl1Var.getTag() != null) {
            this.s3.setTag(null);
            wl1 wl1Var2 = this.s3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new fm1(this, wl1Var2, (byte) 1));
            ofFloat.addListener(new w5(this, wl1Var2, (byte) 8));
            ofFloat.setDuration(150L);
            this.kc = ofFloat;
            ofFloat.start();
        }
    }

    public final void Q8() {
        if (gg7.w1(this.currentAccount).t2(this.q6, b(), null)) {
            Td(true);
            pm.i3(new i00(this, (byte) 13), 150L);
            this.n0.V(null, null);
            if (getParentActivity() != null) {
                j41.z(this, 4, 0, this.Na).j();
                return;
            }
            return;
        }
        View view = this.x1.j;
        if (view instanceof c8) {
            ((c8) view).b();
        }
    }

    public final void Q9(kyb kybVar, z77 z77Var, String str, long j) {
        Fc(kybVar, z77Var, str, false, j);
        SharedPreferences.Editor edit = gg7.w1(this.currentAccount).c4.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Qa(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = hba.q(1, str);
            PhotoViewer.q0().U1(null, this, this.Na);
            ArrayList arrayList = new ArrayList();
            ds6 ds6Var = new ds6(0, str, 0, true, 0, 0);
            ds6Var.a = charSequence;
            arrayList.add(ds6Var);
            if (PhotoViewer.q0().W0()) {
                PhotoViewer.q0().A(false, false);
            }
            PhotoViewer.q0().p1(arrayList, 0, 0, false, new zs1(this, q, arrayList), this);
            return;
        }
        N6(charSequence, null);
        l5 accountInstance = getAccountInstance();
        long j = this.q6;
        z77 z77Var = this.K5;
        z77 z77Var2 = this.q4;
        hba.a0(0, 0, j, 0L, 0L, t7(), accountInstance, this.I5, z77Var, z77Var2, this.M5, this.D5, h7(), null, null, null, str, null, null, null, true, false, false);
        K4();
    }

    public final void Qb(int i, ArrayList arrayList, boolean z) {
        String str;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Uri uri = (Uri) arrayList.get(i2);
            String uri2 = uri.toString();
            if (uri2.contains("com.google.android.apps.photos.contentprovider")) {
                try {
                    String str2 = uri2.split("/1/")[1];
                    int indexOf = str2.indexOf("/ACTUAL");
                    if (indexOf != -1) {
                        uri = Uri.parse(URLDecoder.decode(str2.substring(0, indexOf), "UTF-8"));
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
            if (!n21.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String V0 = pm.V0(uri);
                if (V0 == null) {
                    String uri3 = uri.toString();
                    String o = MediaController.o(-1L, uri, "file");
                    if (o == null) {
                        lc();
                    } else {
                        str = uri3;
                        V0 = o;
                    }
                } else {
                    str = V0;
                }
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    arrayList3 = new ArrayList();
                }
                ArrayList arrayList6 = arrayList2;
                ArrayList arrayList7 = arrayList3;
                arrayList6.add(V0);
                arrayList7.add(str);
                arrayList2 = arrayList6;
                arrayList3 = arrayList7;
            }
        }
        if (arrayList2 == null && arrayList4 == null) {
            return;
        }
        O6();
        hba.U(i, this.q6, 0L, 0L, 0L, getAccountInstance(), this.I5, null, this.K5, this.q4, this.M5, null, null, h7(), null, null, null, arrayList2, arrayList3, arrayList4, null, null, null, z, false);
        M7(false);
    }

    public final void Qc(boolean z, boolean z2) {
        xr1 xr1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.L2 != null) && this.k4 == 0 && (xr1Var = this.e0) != null && xr1Var.getAudioVideoButtonContainer() != null && this.e0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                wj5 wj5Var = this.L2;
                boolean z3 = false;
                if (wj5Var == null) {
                    int indexOfChild = this.q1.indexOfChild(this.Y);
                    if (indexOfChild != -1) {
                        wj5Var = D4(310.0f, 3, indexOfChild + 1, false);
                        this.L2 = wj5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    wj5Var.f(true);
                    return;
                }
                xr1 xr1Var2 = this.e0;
                if (xr1Var2.W2 && !xr1Var2.W0()) {
                    z3 = true;
                }
                wj5 wj5Var2 = this.L2;
                if (z3) {
                    if (z2) {
                        i = 2131748932;
                    } else {
                        i = 2131748934;
                    }
                    wj5Var2.v(rf6.M0(i, null));
                } else {
                    wj5Var2.v(rf6.M0(2131748933, null));
                }
                this.L2.A(this.e0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void Qd(boolean z, boolean z2) {
        boolean z3;
        z77 z77Var;
        boolean z4;
        float f;
        byf byfVar;
        if (this.fragmentView != null && !this.N5) {
            int childCount = this.E0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.E0.getChildAt(i);
                    if (childAt instanceof wl1) {
                        wl1 wl1Var = (wl1) childAt;
                        z77 messageObject = wl1Var.getMessageObject();
                        if (this.k8 != Integer.MAX_VALUE && messageObject != null && messageObject.j1() == this.k8 && (wl1Var instanceof kg2)) {
                            kg2 kg2Var = (kg2) wl1Var;
                            if (kg2Var.k0()) {
                                dyf dyfVar = kg2Var.H0;
                                if (!dyfVar.h0 && (dyfVar.e0 == 0 || (byfVar = dyfVar.d0) == null || byfVar.c())) {
                                    dyfVar.n();
                                    byf byfVar2 = dyfVar.d0;
                                    byfVar2.v = 600L;
                                    byfVar2.b = -1L;
                                    byfVar2.c = -1L;
                                    dyfVar.e0 = SystemClock.elapsedRealtime();
                                    dyfVar.f0 = false;
                                    dyfVar.a.invalidate();
                                }
                            }
                        }
                    }
                    if (childAt instanceof hc2) {
                        hc2 hc2Var = (hc2) childAt;
                        z77 messageObject2 = hc2Var.getMessageObject();
                        if (this.Q8 != null && ((messageObject2.u4() || z77.Z4(messageObject2.k)) && !messageObject2.h5() && MediaController.x().H(messageObject2))) {
                            ImageReceiver photoImage = hc2Var.getPhotoImage();
                            this.Q8.setTranslationX(hc2Var.getX() + photoImage.O0);
                            this.Q8.setTranslationY((this.E0.getY() + ((hc2Var.getY() + hc2Var.getPaddingTop()) + photoImage.P0)) - this.Q8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q8.getLayoutParams();
                            boolean u4 = messageObject2.u4();
                            xq1 xq1Var = this.Q8;
                            float f2 = 1.0f;
                            if (u4) {
                                xq1Var.setTag(2131296593, null);
                                if (layoutParams.width != pm.g3(p8(), oia.B0) || layoutParams.height != pm.g3(p8(), oia.B0)) {
                                    int g3 = pm.g3(p8(), oia.B0);
                                    layoutParams.height = g3;
                                    layoutParams.width = g3;
                                    this.S8.setResizeMode(0);
                                    this.Q8.setLayoutParams(layoutParams);
                                }
                                float g32 = (pm.g3(p8(), oia.B0) + (pm.x << 1)) / pm.g3(p8(), oia.B0);
                                float g33 = hc2Var.getPhotoImage().Q0 / pm.g3(p8(), oia.B0);
                                if (this.Q8.getScaleX() != g33) {
                                    this.Q8.invalidate();
                                    this.fragmentView.invalidate();
                                }
                                this.Q8.setPivotX(0.0f);
                                this.Q8.setPivotY(0.0f);
                                this.Q8.setScaleX(g33);
                                this.Q8.setScaleY(g33);
                                TLRPC.Document I0 = messageObject2.I0();
                                if (I0 != null && messageObject2.W1(rt9.a(I0.id)) != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                this.Q8.setClipToOutline(!z4);
                                TextureView textureView = this.U8;
                                if (z4) {
                                    f = 1.0f;
                                } else {
                                    f = g32;
                                }
                                textureView.setScaleX(f);
                                TextureView textureView2 = this.U8;
                                if (!z4) {
                                    f2 = g32;
                                }
                                textureView2.setScaleY(f2);
                            } else {
                                xq1Var.setClipToOutline(true);
                                this.Q8.setTag(2131296593, photoImage);
                                if (layoutParams.width != photoImage.Q0 || layoutParams.height != photoImage.R0) {
                                    this.S8.setResizeMode(3);
                                    layoutParams.width = (int) photoImage.Q0;
                                    layoutParams.height = (int) photoImage.R0;
                                    this.Q8.setLayoutParams(layoutParams);
                                }
                                this.U8.setScaleX(1.0f);
                                this.U8.setScaleY(1.0f);
                            }
                            this.fragmentView.invalidate();
                            this.Q8.invalidate();
                            z3 = true;
                        }
                    }
                    i++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (z && this.Q8 != null && (z77Var = MediaController.x().y0) != null && z77Var.T == 0) {
                if (!z3) {
                    if (this.F3 && z77.Z4(z77Var.k)) {
                        MediaController.x().l(true, true, false, false);
                        return;
                    }
                    this.Q8.setTranslationY((-pm.g3(p8(), oia.B0)) - 100);
                    this.fragmentView.invalidate();
                    if (z77Var.u4() || z77.Z4(z77Var.k)) {
                        if (!this.F3 && MediaController.x().L0 == null) {
                            if (z2) {
                                k(z77Var.j1(), 0, false, 0, true, 0);
                                return;
                            }
                            return;
                        }
                        MediaController.x().i0(false);
                        return;
                    }
                    return;
                }
                MediaController.x().i0(true);
                if (!z77Var.u4() && !this.V8) {
                    this.E0.invalidate();
                }
            }
        }
    }

    @Override
    public final long R() {
        return this.i7;
    }

    public final float R4(boolean z) {
        float f;
        float f2;
        float f3;
        xr1 xr1Var = this.e0;
        float f4 = 0.0f;
        if (xr1Var != null) {
            if (z) {
                f = xr1Var.k9;
            } else {
                f = xr1Var.j9;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, pm.M(44.0f));
        float M = pm.M(44.0f);
        zn0 zn0Var = this.Nd;
        nti ntiVar = this.Sd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(ntiVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(ntiVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (zn0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) ntiVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = zn0Var.e;
            f3 = f5;
        }
        if (!this.yb && !isInPreviewMode()) {
            return pm.V1(Math.max(pm.V1(M, max, f3) * f2, pm.M(44.0f)), -pm.M(7.0f), f4);
        }
        return pm.V1(M, max, f3) * f2;
    }

    public final void R5(boolean z, ttd ttdVar) {
        s8d s8dVar;
        boolean z2;
        int i;
        ArrayList arrayList = this.K4;
        int[] iArr = this.X6;
        bm6 bm6Var = this.U6;
        SparseArray sparseArray = this.P6;
        SparseArray[] sparseArrayArr = this.L6;
        ArrayList arrayList2 = this.R6;
        HashMap hashMap = this.O6;
        int[] iArr2 = this.W6;
        char c = 0;
        if (z) {
            if (n21.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.e7);
                sb.append(" minMessage=");
                sb.append(iArr2[0]);
                sb.append(" topMessage=");
                c50.q(ttdVar.dialog.top_message, sb);
            }
            qub qubVar = ttdVar.dialog;
            int i2 = qubVar.top_message;
            int i3 = iArr2[0];
            if (i2 > i3) {
                this.c8 = Math.max(i3 + 1, qubVar.read_inbox_max_id);
            }
            this.b7[0] = false;
            this.c7 = false;
            nt1 nt1Var = this.H0;
            if (nt1Var != null && nt1Var.J < 0) {
                nt1Var.i(0);
            }
            if (this.k4 == 0 && this.h == null) {
                ArrayList arrayList3 = new ArrayList();
                int i4 = 0;
                while (true) {
                    if (i4 < arrayList2.size()) {
                        z77 z77Var = (z77) arrayList2.get(i4);
                        if (!z77Var.l0 && z77Var.j1() != 0) {
                            if (z77Var.j1() > 0) {
                                i = z77Var.k.date;
                                break;
                            } else if (!z77.t3(z77Var.j1())) {
                                arrayList3.add(0, z77Var);
                            }
                        }
                        i4++;
                    } else {
                        i = 0;
                        break;
                    }
                }
                if (!arrayList3.isEmpty() && i != 0) {
                    int i5 = 0;
                    while (i5 < arrayList3.size()) {
                        z77 z77Var2 = (z77) arrayList3.get(i5);
                        int indexOf = arrayList2.indexOf(z77Var2);
                        arrayList2.remove(indexOf);
                        SparseArray sparseArray2 = sparseArrayArr[c];
                        char c2 = c;
                        int j1 = z77Var2.j1();
                        int[] iArr3 = iArr;
                        String str = z77Var2.W;
                        sparseArray2.remove(j1);
                        this.P4.remove(z77Var2);
                        ArrayList arrayList4 = (ArrayList) hashMap.get(str);
                        if (arrayList4 != null) {
                            arrayList4.remove(z77Var2);
                            if (arrayList4.isEmpty()) {
                                hashMap.remove(str);
                                sparseArray.remove(z77Var2.X);
                                if (indexOf < arrayList2.size() && ((z77) arrayList2.get(indexOf)).l0) {
                                    arrayList2.remove(indexOf);
                                }
                            }
                        }
                        if (z77Var2.h1() != 0) {
                            bm6Var.l(z77Var2.h1());
                        }
                        i5++;
                        c = c2;
                        iArr = iArr3;
                    }
                    boolean z3 = c;
                    iArr[z3 ? 1 : 0] = i;
                    arrayList.addAll(arrayList3);
                    nt1 nt1Var2 = this.H0;
                    if (nt1Var2 != null) {
                        nt1Var2.J(z3);
                    }
                }
            }
            qub qubVar2 = ttdVar.dialog;
            int i6 = qubVar2.unread_count;
            this.G6 = i6;
            this.I6 = qubVar2.unread_mentions_count;
            if (this.H6 != i6) {
                wz1 wz1Var = this.C1;
                if (wz1Var != null) {
                    wz1Var.c(1, i6, this.k6);
                }
                this.H6 = this.G6;
                yd();
            }
            int i7 = this.I6;
            int i8 = ttdVar.dialog.unread_mentions_count;
            if (i7 != i8) {
                this.I6 = i8;
                z2 = false;
                if (i8 <= 0) {
                    this.I6 = 0;
                    this.J6 = true;
                    Dc(false);
                } else {
                    wz1 wz1Var2 = this.C1;
                    if (wz1Var2 != null) {
                        wz1Var2.c(2, i8, true);
                    }
                    Dc(true);
                }
            } else {
                z2 = false;
            }
            t5(z2);
            return;
        }
        arrayList2.clear();
        this.E6.clear();
        hashMap.clear();
        sparseArray.clear();
        bm6Var.b();
        arrayList.clear();
        this.C4 = false;
        for (int i9 = 1; i9 >= 0; i9--) {
            sparseArrayArr[i9].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr4 = this.V6;
            if (encryptedChat == null) {
                iArr4[i9] = Integer.MAX_VALUE;
                iArr2[i9] = Integer.MIN_VALUE;
            } else {
                iArr4[i9] = Integer.MIN_VALUE;
                iArr2[i9] = Integer.MAX_VALUE;
            }
            iArr[i9] = Integer.MIN_VALUE;
            this.Y6[i9] = 0;
            this.t6[i9].clear();
            this.u6[i9].clear();
            this.v6[i9].clear();
        }
        K7();
        Bd(0, true);
        if (this.K8 != null) {
            this.K8 = null;
            xr1 xr1Var = this.e0;
            if (xr1Var != null) {
                xr1Var.R1(null, true, false);
            }
        }
        if (this.V != null) {
            Jc(false);
            b6(false);
            this.E0.setEmptyView(this.j1);
        }
        nt1 nt1Var3 = this.H0;
        if (nt1Var3 != null) {
            nt1Var3.J(false);
        }
        if (this.h == null && (s8dVar = this.f) != null && s8dVar.bot && this.D8 == null) {
            this.D8 = "";
            hd(false);
        }
    }

    public final int R6() {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        int i3;
        int i4;
        int i5;
        int M;
        int i6;
        int i7;
        float f;
        int i8;
        int i9;
        float min;
        TLRPC.PhotoSize photoSize;
        int i10;
        int i11;
        ArrayList arrayList3 = this.R6;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int indexOf = arrayList3.indexOf(this.i8);
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        HashSet hashSet = new HashSet();
        boolean z = false;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = -1;
        while (i12 < arrayList3.size()) {
            z77 z77Var = (z77) arrayList3.get(i12);
            Integer num = z77Var.g3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = z77Var.D;
                if (i16 == 0) {
                    int n6 = z77Var.n6();
                    if ((z77.s1(z77Var.k) instanceof ogc) && (z77.s1(z77Var.k).webpage instanceof edd)) {
                        i11 = pm.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = n6 + i11;
                    if (z77Var.r4()) {
                        i10 = pm.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = pm.b1(z);
                    } else if (i16 == 2) {
                        i10 = pm.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = pm.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = pm.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = pm.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = pm.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = pm.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = pm.u;
                                } else if (i16 == 19) {
                                    i6 = pm.M(30.0f) + z77Var.n6();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (pm.S1()) {
                                        min = pm.S0() * 0.7f;
                                    } else {
                                        Point point = pm.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = pm.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > pm.b1(z2)) {
                                        i17 = pm.b1(z2);
                                    }
                                    if (M2 > pm.b1(z2)) {
                                        M2 = pm.b1(z2);
                                    }
                                    ArrayList arrayList8 = z77Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) z77Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = pm.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < pm.M(120.0f)) {
                                                M2 = pm.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = pm.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = pm.q;
                                    float f2 = point2.y * 0.4f;
                                    if (pm.S1()) {
                                        i7 = pm.S0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document I0 = z77Var.I0();
                                    if (I0 != null) {
                                        int size = I0.attributes.size();
                                        f = f3;
                                        int i19 = 0;
                                        while (true) {
                                            i5 = i14;
                                            if (i19 >= size) {
                                                break;
                                            }
                                            jvb jvbVar = I0.attributes.get(i19);
                                            int i20 = i19;
                                            if (jvbVar instanceof ovb) {
                                                i9 = jvbVar.w;
                                                i8 = jvbVar.h;
                                                break;
                                            }
                                            i19 = i20 + 1;
                                            i14 = i5;
                                        }
                                    } else {
                                        f = f3;
                                        i5 = i14;
                                    }
                                    i8 = 0;
                                    i9 = 0;
                                    if (i9 == 0) {
                                        i8 = (int) f2;
                                        i9 = pm.M(100.0f) + i8;
                                    }
                                    float f4 = i8;
                                    if (f4 > f2) {
                                        i9 = (int) ((f2 / f4) * i9);
                                        i8 = (int) f2;
                                    }
                                    float f5 = i9;
                                    if (f5 > f) {
                                        i8 = (int) ((f / f5) * i8);
                                    }
                                    i6 = pm.M(14.0f) + i8;
                                    z77Var.g3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = pm.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = pm.M(30.0f);
                        }
                        i6 = M;
                        z77Var.g3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                z77Var.g3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (z77Var.E4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (z77Var.M2()) {
                if (!hashSet.contains(Long.valueOf(z77Var.h1()))) {
                    hashSet.add(Long.valueOf(z77Var.h1()));
                } else {
                    i13 = i4;
                    i14 = i5;
                    i12++;
                    z = false;
                }
            }
            i14 = i5 + 1;
            i13 = i4 + i6;
            i12++;
            z = false;
        }
        int size2 = arrayList6.size();
        if (indexOf >= 0) {
            i = 1;
        } else {
            i = 0;
        }
        if (size2 - i <= 0) {
            return 0;
        }
        hashSet.clear();
        int i21 = 0;
        while (indexOf >= 0) {
            z77 z77Var2 = (z77) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (z77Var2.M2()) {
                if (!hashSet.contains(Long.valueOf(z77Var2.h1()))) {
                    hashSet.add(Long.valueOf(z77Var2.h1()));
                }
                if (z77Var2.E4() && !z77Var2.M2() && z77Var2 != this.i8) {
                    i3 = i21;
                    int i22 = 0;
                    int i23 = -1;
                    int i24 = -1;
                    int i25 = -1;
                    int i26 = -1;
                    int i27 = -1;
                    int i28 = -1;
                    while (i22 < arrayList6.size()) {
                        int intValue2 = ((Integer) arrayList6.get(i22)).intValue();
                        int i29 = intValue;
                        if (intValue2 >= indexOf && (i24 == -1 || i24 > intValue2)) {
                            i26 = ((Integer) arrayList5.get(i22)).intValue();
                            i25 = ((Integer) arrayList7.get(i22)).intValue();
                            i24 = intValue2;
                        }
                        if (intValue2 <= indexOf && (i23 == -1 || i23 < intValue2)) {
                            i27 = ((Integer) arrayList5.get(i22)).intValue();
                            i28 = ((Integer) arrayList7.get(i22)).intValue();
                            i23 = intValue2;
                        }
                        i22++;
                        intValue = i29;
                    }
                    int i30 = intValue;
                    int i31 = -1;
                    if (i24 != -1) {
                        if (Math.abs(i24 - indexOf) > this.Tc + 1 && Math.abs(i25 - i3) > this.Tc + 1 && Math.abs(i26 - (i15 + i30)) > pm.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Tc + 1 && Math.abs(i28 - i3) > this.Tc + 1 && Math.abs(i27 - i15) > pm.q.y)) {
                        return indexOf;
                    }
                } else {
                    i3 = i21;
                }
                indexOf--;
                i21 = i3;
            }
            i21--;
            i15 -= intValue;
            if (z77Var2.E4()) {
            }
            i3 = i21;
            indexOf--;
            i21 = i3;
        }
        hashSet.clear();
        int i32 = 0;
        int i33 = 0;
        int i34 = 0;
        while (i34 < arrayList3.size()) {
            z77 z77Var3 = (z77) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!z77Var3.M2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(z77Var3.h1()))) {
                hashSet.add(Long.valueOf(z77Var3.h1()));
                i32++;
            }
            if (!z77Var3.E4() && !z77Var3.M2() && z77Var3 != this.i8) {
                arrayList = arrayList4;
                int i35 = 0;
                int i36 = -1;
                int i37 = -1;
                int i38 = -1;
                int i39 = -1;
                int i40 = -1;
                int i41 = -1;
                while (i35 < arrayList6.size()) {
                    int intValue4 = ((Integer) arrayList6.get(i35)).intValue();
                    ArrayList arrayList9 = arrayList3;
                    if (intValue4 >= i34 && (i39 == -1 || i39 > intValue4)) {
                        i41 = ((Integer) arrayList5.get(i35)).intValue();
                        i40 = ((Integer) arrayList7.get(i35)).intValue();
                        i39 = intValue4;
                    }
                    if (intValue4 <= i34 && (i36 == -1 || i36 < intValue4)) {
                        i37 = ((Integer) arrayList5.get(i35)).intValue();
                        i38 = ((Integer) arrayList7.get(i35)).intValue();
                        i36 = intValue4;
                    }
                    i35++;
                    arrayList3 = arrayList9;
                }
                arrayList2 = arrayList3;
                if (i39 != -1) {
                    if (Math.abs(i39 - i34) >= this.Tc + 1 && Math.abs(i40 - i32) >= this.Tc + 1 && Math.abs(i41 - (intValue3 + i33)) > pm.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Tc + 1 && Math.abs(i38 - i32) >= this.Tc + 1 && Math.abs(i37 - i33) > pm.q.y)) {
                    return i34;
                }
            } else {
                arrayList = arrayList4;
                arrayList2 = arrayList3;
            }
            i34++;
            arrayList4 = arrayList;
            arrayList3 = arrayList2;
        }
        return -1;
    }

    public final boolean R7(boolean z) {
        ss1 ss1Var;
        ss1 ss1Var2 = this.Q2;
        if (ss1Var2 == null || ss1Var2.getTag() != null) {
            return false;
        }
        xz1 xz1Var = this.f1;
        if (xz1Var != null && (ss1Var = this.Q2) != null) {
            xz1Var.j(ss1Var, false, z);
        }
        int i = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = this.a3;
            if (i < animatorSetArr.length) {
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[i] = null;
                }
                i++;
            } else {
                this.T2 = false;
                this.Q2.setTag(1);
                return true;
            }
        }
    }

    public final void R8() {
        if (this.q3.getAlpha() != 0.0f && !this.actionBar.D() && !m8()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.q3.getCustomDate() * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            calendar.clear();
            calendar.set(i, i2, i3);
            w8((int) (calendar.getTime().getTime() / 1000));
        }
    }

    public final void R9(int i) {
        this.actionBar.getActionBarMenuOnItemClick().b(i);
    }

    public final void Ra() {
        this.l6 = true;
        this.fragmentBeginToShow = true;
        this.Ea = null;
        this.q1.invalidate();
        this.q1.setSkipBackgroundDrawing(false);
        this.Ba = false;
        this.fragmentView.setAlpha(1.0f);
        this.t1.setTranslationY(0.0f);
        this.t1.getAvatarImageView().setScaleX(1.0f);
        this.t1.getAvatarImageView().setScaleY(1.0f);
        this.t1.getAvatarImageView().setAlpha(1.0f);
    }

    public final void Rb(z77 z77Var, hc2 hc2Var, int i, boolean z) {
        boolean z2;
        u77 D7 = D7(z77Var);
        boolean z3 = false;
        if (D7 != null) {
            ArrayList arrayList = D7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.t6[i].indexOfKey(((z77) arrayList.get(i2)).j1()) < 0) {
                        break;
                    }
                    i2++;
                } else {
                    D7 = null;
                    break;
                }
            }
        }
        if (D7 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        hc2Var.setDrawSelectionBackground(z2);
        if (D7 == null) {
            z3 = true;
        }
        hc2Var.D3(true, z3, z);
    }

    public final boolean Rc(z77 z77Var) {
        if (this.k4 == 0 && z77Var != null && z77Var.p5()) {
            return true;
        }
        return false;
    }

    public final void Rd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.Rd(boolean):void");
    }

    public final boolean S4(z77 z77Var) {
        if (!i8()) {
            fac facVar = z77Var.k;
            if ((facVar == null || !facVar.noforwards) && !z77Var.t4() && !z77Var.g5()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void S5(boolean z) {
        for (int i = 1; i >= 0; i--) {
            this.t6[i].clear();
            this.u6[i].clear();
            this.v6[i].clear();
        }
        K7();
        Bd(0, true);
        be(z);
        Od();
    }

    public final void S7() {
        ms1 ms1Var = this.fc;
        if (ms1Var == null) {
            return;
        }
        this.fc = null;
        ms1Var.b();
        if (ms1Var.getReactionsWindow() != null && ms1Var.getReactionsWindow().a != null) {
            ms1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        ms1Var.animate().alpha(0.01f).translationY(-pm.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new xi1(this, ms1Var, (byte) 20)).setDuration(180L).start();
    }

    public final void S8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        hba.B(this.currentAccount).t0(tL_document, str, this.q6, this.K5, this.q4, null, this.I5, null, z, i, 0, false, obj, h7(), 0L, t7(), this.D5);
    }

    public final void S9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.q6;
        uu1 uu1Var = this.Na;
        int i4 = la2.M;
        sy0 sy0Var = new sy0(1, (wue) uu1Var, (Context) parentActivity, false);
        sy0Var.F(ave.b5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624096, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pm.M(80.0f);
        int i5 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i5, uu1Var));
        xve M2 = bwe.M(i5);
        imageView.setBackground(I);
        bwe.j(imageView, I, M2, null, uu1Var);
        linearLayout.addView((View) imageView, g2i.t(80, 80, 1, 0, 16, 0, 16));
        boolean R3 = gg7.w1(i3).R3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        int i6 = ave.d5;
        bwe.X(textView, i6, uu1Var);
        textView.setTextSize(1, 20.0f);
        if (R3) {
            i = 2131746569;
        } else {
            i = 2131746570;
        }
        textView.setText(rf6.M0(i, null));
        linearLayout.addView(textView, g2i.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        bwe.X(textView2, i6, uu1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = iif.k(gg7.w1(i3).b2(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (R3) {
            i2 = 2131746567;
        } else {
            i2 = 2131746568;
        }
        dd8.p(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, g2i.t(-1, -2, 1, 12, 9, 12, 19));
        if (!R3) {
            xp8 xp8Var = new xp8(uu1Var, parentActivity, true);
            xp8Var.setOnClickListener(new mi(sy0Var, (byte) 3));
            xp8Var.c(rf6.M0(2131746571, null), false, false);
            linearLayout.addView(xp8Var, g2i.t(-1, 48, 1, 0, 0, 0, 4));
        }
        sy0Var.Q = linearLayout;
        sy0Var.show();
    }

    public final void Sa(long j, boolean z) {
        if (this.k2 != null && iif.w(this.f)) {
            this.k2.setAllTopicsHidden(true);
        }
        this.j6.put(j, 1);
        o6();
        UndoView undoView = this.R3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.q6, 0, new mo1(this, j, z), new op0(this, j, (byte) 2));
        this.H0.J(false);
    }

    public final void Sb(SpannableStringBuilder spannableStringBuilder, String str) {
        boolean z;
        float f;
        String str2 = this.Gb;
        if (str2 != null && !str2.equals(str) && this.I0.isAttachedToWindow() && this.I0.getMeasuredWidth() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.Hb = this.Gb;
        this.Gb = str;
        bs1 bs1Var = this.I0;
        if (z) {
            t43 t43Var = t43.h;
            bs1Var.R = (short) 320;
            bs1Var.S = t43Var;
            bs1Var.T = 12.0f;
            bs1Var.setRollChangedWords(!"add_chats".equals(str));
            bs1 bs1Var2 = this.I0;
            if ("add_chats".equals(this.Hb)) {
                f = 0.6f;
            } else {
                f = 1.0f;
            }
            bs1Var2.setReplaceOutEnd(f);
            this.I0.a(spannableStringBuilder, true);
            this.I0.setRollChangedWords(false);
            return;
        }
        bs1Var.setText(spannableStringBuilder);
    }

    public final void Sc(float f) {
        View view = this.E9;
        if (view instanceof hc2) {
            ((hc2) view).setSlidingOffset(f);
        } else if (view instanceof kg2) {
            ((kg2) view).setWalletSlidingOffset(f);
        }
    }

    public final void Sd() {
        Td(false);
    }

    public final boolean T4() {
        if (!l8() && !getMessagesController().F2(a())) {
            if ((!getMessagesController().z2(a()) || this.B4) && getMessagesController().Q1(a()) <= 0 && this.h == null) {
                as1 as1Var = this.h1;
                if (as1Var == null || as1Var.getVisibility() != 0) {
                    if (!u8() || this.B4) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void T5(boolean z) {
        this.q9 = z;
        o8 o8Var = this.p9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.rd;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.rd.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.rd = ofFloat;
            ofFloat.addUpdateListener(new jm1(this, (byte) 4));
            this.rd.setDuration(150L);
            this.rd.start();
        }
    }

    public final z77 T6(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.K4;
            if (i2 < arrayList.size()) {
                if (((z77) arrayList.get(i2)).j1() == i) {
                    return (z77) arrayList.get(i2);
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final void T7() {
        UndoView undoView = this.R3;
        if (undoView != null) {
            undoView.d(true, 0);
        }
        c41 c41Var = this.T3;
        if (c41Var != null) {
            c41Var.c(0L, false);
        }
        rs1 rs1Var = this.S3;
        if (rs1Var != null) {
            rs1Var.d(true, 0);
        }
    }

    public final void T8(int i, View view) {
        pn pnVar;
        s8d s8dVar;
        char c;
        xq1 xq1Var;
        xq1 xq1Var2;
        if (i != 0) {
            d57 adapter = this.b2.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.b2.getAdapter().J(i2);
            int i3 = this.b2.getAdapter().b0;
            int i4 = this.b2.getAdapter().c0;
            if (this.b2.getAdapter().J != null && i2 == 1) {
                this.e0.F1(i3, i4, this.b2.getAdapter().J + "@" + gd2.K(false, this.e) + " ", false);
            } else if (this.b2.getAdapter().J != null && i2 == 0) {
                this.e0.F1(i3, i4, c50.k(new StringBuilder(), this.b2.getAdapter().J, " "), false);
            } else if (J instanceof b69) {
                if (!getUserConfig().p()) {
                    showDialog(new gq8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                b69 b69Var = (b69) J;
                sk.X(this.currentAccount, this.q6, Math.max(1, b69Var.a()), new x0(this, b69Var, (byte) 20));
            } else {
                v77 v77Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.k4 != 0 || !x5(view)) {
                        if (view instanceof m5b) {
                            v77Var = ((m5b) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        sk.X(this.currentAccount, a(), 1, new nv0(this, tL_document, z77.V(tL_document), this.b2.getAdapter().L(i2), v77Var, (byte) 4));
                    }
                } else if (J instanceof iqb) {
                    iqb iqbVar = (iqb) J;
                    if (this.G3 && (xq1Var2 = this.k3) != null && xq1Var2.getVisibility() == 0) {
                        Gb(iqbVar, null);
                        return;
                    }
                    String K = gd2.K(false, iqbVar);
                    if (K != null) {
                        this.e0.F1(i3, i4, zo6.o("@", K, " "), false);
                    }
                } else if (J instanceof s8d) {
                    s8d s8dVar2 = (s8d) J;
                    if (this.G3 && (xq1Var = this.k3) != null && xq1Var.getVisibility() == 0) {
                        Gb(null, s8dVar2);
                    } else if (iif.p(s8dVar2) != null) {
                        this.e0.F1(i3, i4, "@" + iif.p(s8dVar2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(of4.r(iif.k(s8dVar2, false), " "));
                        spannableString.setSpan(new hff(String.valueOf(s8dVar2.id), 3, null), 0, spannableString.length(), 33);
                        this.e0.F1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof a57) {
                    if (this.b2.getAdapter().N != null && this.k4 != 1) {
                        a57 a57Var = (a57) J;
                        fba d = fba.d(a57Var.a, this.q6, this.K5, this.q4, null, false, null, null, null, true, 0, 0, null, false);
                        d.K = h7();
                        d.Z = a57Var.b;
                        d.T = t7();
                        d.V = this.D5;
                        getSendMessagesHelper().q0(d);
                        this.e0.setFieldText("");
                        M7(false);
                    }
                } else if (J instanceof String) {
                    if (this.b2.getAdapter().N != null) {
                        if (this.k4 == 1) {
                            sk.I(getParentActivity(), this.q6, new o11(this, (String) J, (byte) 12), this.Na);
                            return;
                        } else if (!x5(view)) {
                            sk.X(this.currentAccount, this.q6, 1, new x0(this, (String) J, (byte) 21));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.e0.F1(i3, i4, J + " ", false);
                } else if (J instanceof pmb) {
                    if (this.e0.getFieldText() != null) {
                        if (this.k4 == 1 || !x5(view)) {
                            pmb pmbVar = (pmb) J;
                            if (this.h != null) {
                                if ((pmbVar.send_message instanceof bmb) && "game".equals(pmbVar.type)) {
                                    c = 1;
                                } else if (pmbVar.send_message instanceof imb) {
                                    c = 2;
                                } else {
                                    c = 0;
                                }
                                if (c != 0) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                                    String M0 = rf6.M0(2131745119, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M0;
                                    if (c == 1) {
                                        bfVar.X = rf6.M0(2131750355, null);
                                    } else {
                                        bfVar.X = rf6.M0(2131748745, null);
                                    }
                                    alertDialog$Builder.g(rf6.M0(2131747363, null), null);
                                    showDialog(bfVar);
                                    return;
                                }
                            }
                            if ((pmbVar.type.equals("photo") && (pmbVar.photo != null || pmbVar.content != null)) || ((pmbVar.type.equals("gif") && (pmbVar.document != null || pmbVar.content != null)) || (pmbVar.type.equals("video") && pmbVar.document != null))) {
                                ArrayList arrayList = new ArrayList(this.b2.getAdapter().V);
                                this.rb = arrayList;
                                PhotoViewer.q0().U1(null, this, this.Na);
                                PhotoViewer.q0().p1(arrayList, this.b2.getAdapter().M(i2), 3, false, this.sb, this);
                                return;
                            }
                            sk.X(this.currentAccount, a(), 1, new x0(this, pmbVar, (byte) 22));
                        }
                    }
                } else if (J instanceof izb) {
                    xi1 xi1Var = new xi1(this, (izb) J, (byte) 8);
                    if (this.nc) {
                        xi1Var.run();
                    } else {
                        qqf.c(getParentActivity(), new x0(this, xi1Var, (byte) 24), null);
                    }
                } else if (J instanceof hzb) {
                    hzb hzbVar = (hzb) J;
                    qr1 qr1Var = this.b2;
                    if (qr1Var != null && (s8dVar = qr1Var.getAdapter().A0) != null) {
                        this.e0.setFieldText("");
                        long j = this.q6;
                        if (j == s8dVar.id) {
                            this.E8 = j;
                            getMessagesController().R4(this.f, hzbVar.start_param);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", s8dVar.id);
                        bundle.putString("inline_query", hzbVar.start_param);
                        bundle.putLong("inline_return", this.q6);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new wu1(bundle));
                        }
                    }
                } else if (J instanceof yv6) {
                    String str = ((yv6) J).a;
                    xr1 xr1Var = this.e0;
                    xr1Var.b0();
                    xr1Var.Y0.d(str);
                    if (str != null && str.startsWith("animated_")) {
                        try {
                            try {
                                fontMetricsInt = this.e0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                qe4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = en.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(z77.V(e2));
                            if (e2 != null) {
                                pnVar = new pn(e2, fontMetricsInt);
                            } else {
                                pnVar = new pn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(pnVar, 0, spannableString2.length(), 33);
                            this.e0.F1(i3, i4, spannableString2, false);
                        } catch (Exception unused) {
                            this.e0.F1(i3, i4, str, true);
                        }
                    } else {
                        this.e0.F1(i3, i4, str, true);
                    }
                    this.b2.o(false);
                }
            }
        }
    }

    public final void T9(long j) {
        if (l0b.v(this.currentAccount, false).m().amount < j) {
            new c2b(getParentActivity(), getResourceProvider(), j, 13, nth.s(a()), new zn1(this, (byte) 7), a()).show();
        } else {
            new d2b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ta() {
        if (this.a5.size() != 1 || this.r4 == null || ((Integer) this.a5.get(0)).intValue() != this.r4.j1()) {
            return false;
        }
        return true;
    }

    public final void Tb(dtb dtbVar) {
        boolean z;
        boolean z2;
        if (this.Na != null && this.La == null) {
            gwe c = gwe.c(dtbVar);
            gf2 e = gf2.e(this.currentAccount);
            e.q(this.q6, gwe.c(dtbVar), dtbVar, false);
            if (dtbVar instanceof ftb) {
                e.n(dtbVar);
                e14 g = e.g(c);
                if (g == null) {
                    g = new e14(this.currentAccount, (ftb) dtbVar);
                    g.l();
                    g.n(this.currentAccount);
                }
                e14 e14Var = g;
                uu1 uu1Var = this.Na;
                ibd ibdVar = uu1Var.g;
                if (this.m6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                uu1Var.s(e14Var, ibdVar, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                xl1 xl1Var = new xl1(this, (byte) 21);
                String str = c.b;
                if (c.b()) {
                    xl1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    e14 e14Var2 = (e14) e.e.get(str);
                    if (e14Var2 != null) {
                        e14Var2.l();
                        xl1Var.onComplete(e14Var2);
                    } else {
                        xl1Var.onComplete(null);
                    }
                } else {
                    e.o(new uh2(c, xl1Var, false, (byte) 19), false);
                }
            }
            ibd c2 = e.c(this.q6);
            uu1 uu1Var2 = this.Na;
            e14 e14Var3 = uu1Var2.f;
            if (this.m6 != 0) {
                z = true;
            } else {
                z = false;
            }
            uu1Var2.s(e14Var3, c2, z, null, false);
        }
    }

    public final void Tc(z77 z77Var) {
        Uc(z77Var, false);
    }

    public final void Td(boolean z) {
        Drawable mutate;
        Drawable drawable;
        r7 r7Var;
        uu1 uu1Var;
        if (this.t1 != null) {
            int i = this.k4;
            if (i == 0 || i == 8) {
                boolean t2 = getMessagesController().t2(this.q6, b(), null);
                if (z) {
                    t2 = !t2;
                }
                this.V0 = null;
                if (!gd2.e0(this.currentAccount, this.e) && !gd2.f0(this.currentAccount, this.f)) {
                    if (!iif.B(this.f) && ((!u8() || this.B4) && t2)) {
                        if (oia.B0 && (uu1Var = this.Na) != null && uu1Var.a()) {
                            mutate = getParentActivity().getResources().getDrawable(2131231635).mutate();
                            mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(ave.v8), PorterDuff.Mode.SRC_IN));
                        } else {
                            mutate = getThemedDrawable("drawableMuteIcon");
                        }
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231955).mutate();
                    int i2 = ave.B6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.V0 = mutate;
                    this.S0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    iqb iqbVar = this.e;
                    if (iqbVar != null) {
                        drawable = this.t1.c(nth.c(iqbVar));
                    } else {
                        s8d s8dVar = this.f;
                        if (s8dVar != null && !iif.D(s8dVar)) {
                            drawable = this.t1.c(nth.c(this.f));
                        } else {
                            drawable = null;
                        }
                    }
                }
                this.t1.j(drawable, mutate);
                if (!z && (r7Var = this.x1) != null) {
                    byte b = r7Var.m;
                    if (t2) {
                        if (b != 8) {
                            r7Var.m = (byte) 8;
                            View view = r7Var.j;
                            if (view instanceof c8) {
                                ((c8) view).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        this.x1.d(rf6.M0(2131743262, null));
                        this.x1.b(2131232271);
                    } else {
                        if (b != 0) {
                            r7Var.m = (byte) 0;
                            View view2 = r7Var.j;
                            if (view2 instanceof c8) {
                                ((c8) view2).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        boolean u2 = getMessagesController().u2(this.q6, b());
                        r7 r7Var2 = this.x1;
                        if (u2) {
                            r7Var2.d(rf6.M0(2131747915, null));
                            this.x1.b(2131232427);
                        } else {
                            r7Var2.d(rf6.M0(2131747915, null));
                            this.x1.b(2131232381);
                        }
                    }
                }
                yc2 yc2Var = this.B1;
                if (yc2Var != null) {
                    yc2Var.e(this.q6, b(), null);
                }
            }
        }
    }

    @Override
    public final boolean U(int[] iArr) {
        xr1 xr1Var = this.e0;
        if (xr1Var != null && xr1Var.K0(iArr)) {
            return true;
        }
        return false;
    }

    public final boolean U4() {
        if (this.h == null) {
            as1 as1Var = this.h1;
            if (as1Var == null || as1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long U5(z77 z77Var) {
        if (this.k4 == 3) {
            return 0L;
        }
        if (gd2.c0(this.e) && !this.B4 && z77Var != null) {
            fyb fybVar = z77Var.j1;
            if (fybVar != null) {
                return fybVar.id;
            }
            return z77.j2(this.currentAccount, z77Var.k, gd2.c0(this.e), false);
        }
        return this.w4;
    }

    public final bh0 U6(int i, boolean z) {
        jr1 jr1Var = this.E0;
        if (jr1Var != null) {
            int childCount = jr1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.E0.getChildAt(i2);
                z77 a = mmh.a(childAt);
                if (a != null && a.j1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.Y9 - this.aa) - pm.M(4.0f) || childAt.getY() > this.E0.getMeasuredHeight() - this.kb) {
                            return null;
                        }
                    }
                    return (bh0) childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final void U7() {
        boolean z;
        Id(0, 0, -1);
        getMediaDataController().b2(this.M3, this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, true, this.J3);
        if (TextUtils.isEmpty(this.M3) && this.J3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.L3 = z;
        this.v0 = z;
        hd(false);
        Ld();
    }

    public final void U8(int i) {
        if (this.k4 == 7) {
            Object E = this.f4.E(i);
            if (i == 0) {
                this.f4.getClass();
            }
            if (E instanceof z77) {
                Fa((z77) E);
            }
        } else if (this.J3 != null) {
            if (i >= 0 && i < getMediaDataController().c1.size()) {
                z77 z77Var = (z77) getMediaDataController().c1.get(i);
                this.K3 = false;
                Xb(false, true, false);
                cw6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.c1.size()) {
                        mediaDataController.i1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                Id(getMediaDataController().f0(), getMediaDataController().i1, getMediaDataController().l0());
                pm.h3(new ym1(this, z77Var, (byte) 1));
            }
        } else {
            cw6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.c1;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.i1 = i;
                z77 z77Var2 = (z77) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(ws7.J0, Integer.valueOf(i2), Integer.valueOf(z77Var2.j1()), Integer.valueOf(mediaDataController2.f0()), Long.valueOf(z77.E0(z77Var2.k)), Integer.valueOf(mediaDataController2.i1), Integer.valueOf(mediaDataController2.l0()), Boolean.TRUE);
            }
            Ec(false);
        }
    }

    public final void U9(long j) {
        if (l0b.v(this.currentAccount, false).m().amount < j) {
            new c2b(getParentActivity(), getResourceProvider(), j, 13, nth.s(a()), new zn1(this, (byte) 7), a()).show();
        } else {
            new d2b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ua() {
        hc2 hc2Var;
        this.Nd.a(false, true);
        hm8 hm8Var = this.Wd;
        if (hm8Var != null && (hc2Var = hm8Var.n) != null && hc2Var.getDelegate() != null) {
            hm8Var.n.getDelegate().m1(hm8Var.n, false);
        }
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            xr1Var.N1(true, true, false);
            this.e0.P8 = null;
        }
    }

    public final void Ub(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Ub(viewGroup.getChildAt(i), z);
            }
        }
        if (view != this.E0 && view != this.q1) {
            view.setEnabled(z);
        }
    }

    public final void Uc(z77 z77Var, boolean z) {
        trc trcVar;
        if (z77Var != null && getParentActivity() != null) {
            ie2 ie2Var = this.Ha;
            if (ie2Var != null && ie2Var.d()) {
                this.Ha.setHiddenByScroll(true);
            }
            if (this.o0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.r0) {
                    aVar.t(true);
                    this.e0.W1();
                }
            }
            fac facVar = z77Var.k;
            if (facVar != null && (trcVar = facVar.rich_message) != null) {
                zk9 zk9Var = new zk9(trcVar);
                zk9Var.N = this;
                zk9Var.r = z77Var;
                presentFragment(zk9Var);
                return;
            }
            this.b2.getAdapter().j0 = false;
            this.e0.setVisibility(0);
            rc(true, null, z77Var, null, null, true, 0, null, false, 0L, null, true);
            hd(false);
            if (!z) {
                g5();
            } else {
                this.D5 = ha7.b(z77Var.k.suggested_post);
            }
            this.e0.N1(false, false, true);
            Bd(0, true);
            be(false);
            if (!z && !z77Var.r1 && !z77.o4(z77Var.k) && this.k4 != 9) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = getMessagesController().n1(this.q6);
                tLMethod.id = z77Var.j1();
                this.L5 = getConnectionsManager().sendRequest(tLMethod, new nn1(this, (byte) 1));
                return;
            }
            xr1 xr1Var = this.e0;
            cx1 cx1Var = xr1Var.x2;
            if (cx1Var != null) {
                cx1Var.setEnabled(true);
                xr1Var.x2.h(false);
            }
        }
    }

    public final void Ud(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.Ud(boolean):void");
    }

    public final boolean V4(z77 z77Var) {
        if (this.k4 != 8) {
            if (z77Var != null) {
                if (gd2.c0(this.e)) {
                    fyb g = getMessagesController().m4.g(this.e.id, z77.j2(this.currentAccount, z77Var.k, true, false));
                    if (this.k4 == 8 || (g != null && (!g.closed || gd2.i(this.currentAccount, this.e, g)))) {
                        return true;
                    }
                    return false;
                } else if (!gd2.p0(this.e) || !gd2.A(this.currentAccount, this.e, 24) || z77.z1(z77Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final hc2 V6() {
        hc2 hc2Var;
        z77 messageObject;
        int childCount = this.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.E0.getChildAt(i);
            if ((childAt instanceof hc2) && (messageObject = (hc2Var = (hc2) childAt).getMessageObject()) != null && messageObject.j1() == this.Nb && z77.E0(messageObject.k) == this.q6) {
                return hc2Var;
            }
        }
        return null;
    }

    public final void V7(int i) {
        ts3 ts3Var;
        if (Build.VERSION.SDK_INT >= 31 && (ts3Var = this.L) != null) {
            if (o3h.a(i, 4)) {
                t35 e = this.glassEngine.e();
                float M = pm.M(48.0f);
                float M2 = pm.M(48.0f);
                int i2 = 0;
                while (i2 < e.b) {
                    RectF rectF = (RectF) e.a.get(i2);
                    rectF.inset(-M, -M2);
                    if (rectF.isEmpty()) {
                        e.d(i2);
                    } else {
                        i2++;
                    }
                }
                e.b(this.E0.getY(), this.E0.getWidth(), this.E0.getY() + this.E0.getHeight());
                ts3Var.h(e);
            }
            st1 st1Var = this.q1;
            ts3Var.e(st1Var.k0, st1Var.getWidth(), this.q1.getHeight());
        }
    }

    public final void V8(boolean[] zArr, Context context) {
        z77 z77Var;
        z77 z77Var2 = this.K5;
        if (z77Var2 == null || !z77.q3(z77Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.wc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.q6;
                ha7 ha7Var = this.D5;
                if (ha7Var == null) {
                    ha7Var = ha7.a();
                }
                new ga7(context, i, j, ha7Var, this, getResourceProvider(), 0, new zl1(this, (byte) 2)).show();
            } else if (b == 1 && (z77Var = this.M5) != null) {
                if (z77Var.F5() && !z) {
                    ha7 ha7Var2 = this.D5;
                    if (ha7Var2 == null) {
                        ha7Var2 = ha7.a();
                    }
                    Nc(ha7Var2);
                } else if (this.M5.t() && this.L5 == 0) {
                    if (this.c2 == null) {
                        Z5();
                    }
                    this.c2.U0(-1, this.M5);
                    xa();
                } else {
                    k(this.M5.j1(), 0, true, 0, true, 0);
                }
            } else if (this.C5 != null) {
                if (b == 2) {
                    if (!nth.B(this.q6) && !this.C5.u && this.k4 != 5) {
                        boolean z2 = oia.a;
                        SharedPreferences.Editor edit = gg7.g1().edit();
                        oia.O = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        Ca(0);
                        return;
                    }
                    z77 z77Var3 = this.K5;
                    if (z77Var3 != null) {
                        k(z77Var3.j1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = oia.a;
                    SharedPreferences.Editor edit2 = gg7.g1().edit();
                    oia.N = true;
                    edit2.putBoolean("forwardingOptionsHintShown", true);
                    edit2.apply();
                    Ca(1);
                } else if (b == 4) {
                    Ca(2);
                }
            }
        }
    }

    public final void V9(String str) {
        Uri parse = Uri.parse(str);
        ej0.q(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Va(hc2 hc2Var) {
        hm8 hm8Var;
        if (this.Nd.f && (hm8Var = this.Wd) != null && hm8Var.n == hc2Var) {
            Editable text = hm8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().r4.a0.f()) {
                hba B = hba.B(this.currentAccount);
                z77 messageObject = hc2Var.getMessageObject();
                jm8 attachedMedia = this.Wd.getAttachedMedia();
                if (messageObject != null) {
                    mfc r1 = z77.r1(messageObject);
                    if (r1 instanceof hgc) {
                        long E0 = z77.E0(messageObject.k);
                        messageObject.j1();
                        ?? tocVar = new toc();
                        tocVar.text = new TLRPC.TL_textWithEntities();
                        tocVar.option = r9;
                        byte[] bArr = {(byte) (((hgc) r1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tocVar.text.entities = B.getMediaDataController().Z(charSequenceArr, true, true);
                        tocVar.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof nm8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((nm8) attachedMedia).c);
                            hba.W(B.getAccountInstance(), arrayList, E0, null, null, null, null, false, false, messageObject, tocVar, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof tm8) {
                            tm8 tm8Var = (tm8) attachedMedia;
                            B.s(messageObject, tocVar, null, null, (TLRPC.TL_document) tm8Var.b, null, null, null, false, false, tm8Var.c);
                        } else if (attachedMedia instanceof qm8) {
                            tocVar.input_media = d0f.h(((qm8) attachedMedia).b);
                            B.s(messageObject, tocVar, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof om8) {
                            ?? v2cVar = new v2c();
                            v2cVar.url = ((om8) attachedMedia).b;
                            v2cVar.optional = true;
                            tocVar.input_media = v2cVar;
                            B.s(messageObject, tocVar, null, null, null, null, null, null, false, false, null);
                        } else {
                            B.s(messageObject, tocVar, null, null, null, null, null, null, false, false, null);
                        }
                    }
                }
                Ua();
                return;
            }
            pm.E3(this.Wd.a);
        }
    }

    public final void Vb(int i, View view) {
        view.setBackground(ave.f0(i, view, this.q1, this.Na));
        this.p1.d(view, this.q1, new jn0((byte) 26), false);
    }

    public final void Vc() {
        zl4 zl4Var = this.S9;
        if (zl4Var != null && !zl4Var.c) {
            zl4Var.c(false);
            try {
                this.S9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Vd() {
        int i;
        fyb fybVar;
        r7 r7Var = this.A0;
        if (r7Var != null) {
            iqb iqbVar = this.e;
            if (iqbVar != null && gd2.i(this.currentAccount, iqbVar, this.v4) && (fybVar = this.v4) != null && !fybVar.closed) {
                i = 0;
            } else {
                i = 8;
            }
            r7Var.e(i);
        }
    }

    public final void W4(final boolean z, final boolean z2, final boolean z3) {
        TLMethod<?> tLMethod;
        if (!this.Db && h8()) {
            this.Db = true;
            if (z2) {
                this.Eb = true;
            }
            this.I0.setEnabled(false);
            nc(true, true);
            final long j = this.e.id;
            if (z2) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.channel = getMessagesController().j1(j);
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.channel = getMessagesController().j1(j);
                tLMethod3.news = z;
                tLMethod = tLMethod3;
            }
            final TLMethod<?> tLMethod4 = tLMethod;
            getConnectionsManager().sendRequest(tLMethod4, new RequestDelegate() {
                @Override
                public final void run(final TLObject tLObject, final jxb jxbVar) {
                    boolean z4;
                    boolean z5;
                    final boolean z6 = z2;
                    if (z6 && jxbVar != null && "USER_NOT_PARTICIPANT".equals(jxbVar.text)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z7 = tLObject instanceof g8d;
                    final wu1 wu1Var = wu1.this;
                    final boolean z8 = z4;
                    final long j2 = j;
                    final boolean z9 = z;
                    if (z7) {
                        g8d g8dVar = (g8d) tLObject;
                        ArrayList<iqb> arrayList = g8dVar.chats;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            iqb iqbVar = arrayList.get(i);
                            i++;
                            iqb iqbVar2 = iqbVar;
                            if (iqbVar2.id == j2) {
                                if (z9 && !z6) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iqbVar2.in_news = z5;
                                if (z6) {
                                    iqbVar2.left = true;
                                }
                            }
                        }
                        wu1Var.getMessagesController().d4(g8dVar, false);
                    }
                    final boolean z10 = z3;
                    final TLMethod tLMethod5 = tLMethod4;
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            wu1.this.z8(z8, jxbVar, tLObject, j2, z9, z6, z10, tLMethod5);
                        }
                    });
                }
            });
        }
    }

    public final void W5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.W5():void");
    }

    public final kg2 W6(TL_wallet.walletTransaction wallettransaction) {
        if (this.E0 != null && this.H0 != null) {
            for (int i = 0; i < this.E0.getChildCount(); i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof kg2) {
                    kg2 kg2Var = (kg2) childAt;
                    if (kg2Var.H0 != null && c.W(kg2Var.getMessageObject(), wallettransaction)) {
                        return kg2Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.R6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.W((z77) arrayList.get(i2), wallettransaction)) {
                    this.E0.I0();
                    this.G0.g1(this.H0.N + i2, 0);
                    return null;
                } else {
                    i2++;
                }
            }
        }
        return null;
    }

    public final void W7() {
        if (!this.ma) {
            this.ma = true;
            st1 st1Var = this.q1;
            if (st1Var != null) {
                st1Var.invalidate();
            }
            jr1 jr1Var = this.E0;
            if (jr1Var != null) {
                jr1Var.invalidate();
            }
        }
        UndoView undoView = this.R3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(C7(v7f.c) + this.Y.getInputBubbleHeight() + this.w.d() + pm.M(16.0f));
        }
        O5();
    }

    public final void W8() {
        z77 z77Var;
        z77 z77Var2;
        b87 b87Var;
        ArrayList arrayList;
        String a0;
        this.D5 = null;
        byte b = this.wc;
        if (b == 2) {
            this.I5 = null;
            this.K5 = null;
            d87 d87Var = this.C5;
            if (d87Var != null) {
                d87Var.f(null, null, this.q6, null);
            }
            L6();
        } else if (b == 3) {
            d87 d87Var2 = this.C5;
            if (d87Var2 != null && !d87Var2.c() && (b87Var = this.C5.b) != null && (arrayList = b87Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    z77 z77Var3 = (z77) this.C5.b.e.get(i);
                    if (j == 0) {
                        j2 = z77.E0(z77Var3.k);
                        j = z77Var3.d1();
                    } else if (j != z77Var3.d1()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                bf bfVar = alertDialog$Builder.a;
                bfVar.J0 = true;
                if (j2 > 0) {
                    s8d b2 = getMessagesController().b2(Long.valueOf(j2));
                    if (b2 != null) {
                        a0 = rf6.a0("CancelForwardPrivate", null, 2131752526, rf6.G(this.C5.b.e.size(), "MessagesBold", new Object[0]), uv2.m(0, b2.first_name, b2.last_name));
                    } else {
                        return;
                    }
                } else {
                    iqb O0 = getMessagesController().O0(Long.valueOf(-j2));
                    if (O0 != null) {
                        a0 = rf6.a0("CancelForwardChat", null, 2131752527, rf6.G(this.C5.b.e.size(), "MessagesBold", new Object[0]), O0.title);
                    } else {
                        return;
                    }
                }
                bfVar.X = pm.X2(a0);
                bfVar.V = rf6.G(this.C5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(rf6.M0(2131752525, null), new xl1(this, (byte) 1));
                alertDialog$Builder.g(rf6.M0(2131744866, null), new xl1(this, (byte) 2));
                showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.d6 = null;
            d87 d87Var3 = this.C5;
            if (d87Var3 != null) {
                int i2 = this.currentAccount;
                z77 z77Var4 = this.K5;
                if (z77Var4 == this.q4) {
                    z77Var2 = null;
                } else {
                    z77Var2 = z77Var4;
                }
                d87Var3.e(i2, null, null, z77Var2, this.I5, this.M5);
            }
            xr1 xr1Var = this.e0;
            xr1Var.P3 = null;
            xr1Var.Q3 = false;
            J6();
            L6();
        } else {
            if (gd2.c0(this.e) && !this.B4 && (z77Var = this.K5) != null) {
                long j22 = z77.j2(this.currentAccount, z77Var.k, true, false);
                if (j22 != 0) {
                    getMediaDataController().G(this.q6, j22, false);
                }
            }
            rc(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void W9(wx5 wx5Var) {
        if (this.Wc == null) {
            return;
        }
        wx5Var.v();
        ja(this.Wc, false, true);
        j4h.t(getParentActivity(), Uri.parse(this.Wc.T0), true, false, false, null, null, false, gg7.w1(this.currentAccount).r4.S2.f, false, false);
    }

    public final void Wa(hc2 hc2Var) {
        gm8 gm8Var;
        int i;
        if (this.e0 != null) {
            zn0 zn0Var = this.Nd;
            if (!zn0Var.f && hc2Var.getMessageObject() != null) {
                st1 st1Var = this.q1;
                RectF rectF = pm.P;
                xrf.c(hc2Var, st1Var, rectF);
                Rect rect = pm.Q;
                mc2 mc2Var = hc2Var.A2;
                if (mc2Var != null && (gm8Var = mc2Var.l) != null && mc2Var.s) {
                    rect.set(gm8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.q1.getMeasuredHeight() - this.E0.getPaddingBottom()) + this.Jd) - pm.M(2.0f)));
                    z77 messageObject = hc2Var.getMessageObject();
                    if (this.Wd == null) {
                        this.Wd = new hm8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.q1.indexOfChild(this.E0);
                        st1 st1Var2 = this.q1;
                        hm8 hm8Var = this.Wd;
                        if (indexOfChild >= 0) {
                            st1Var2.addView(hm8Var, indexOfChild + 1, g2i.g());
                        } else {
                            st1Var2.addView(hm8Var, g2i.g());
                        }
                    }
                    if (messageObject.c4()) {
                        if (hc2Var.M2()) {
                            i = ave.Yb;
                        } else {
                            i = ave.dc;
                        }
                        this.X0 = i;
                    } else {
                        if (hc2Var.M2()) {
                            i = ave.Zd;
                        } else {
                            i = ave.Yd;
                        }
                        this.X0 = i;
                    }
                    this.Wd.setColor(getThemedColor(i));
                    this.Wd.setCellToWatch(hc2Var);
                    ((zn0) this.Wd.b.b).a(false, false);
                    this.Wd.setAnimatedVisibility(zn0Var.e);
                    this.Wd.b.setOnClickListener(new ln6(new zn1(this, (byte) 12), (byte) 26));
                    hm8 hm8Var2 = this.Wd;
                    hm8Var2.s = new zn1(this, (byte) 13);
                    l00 l00Var = hm8Var2.a;
                    l00Var.setOnKeyListener(new z6(this, (byte) 1));
                    l00Var.setOnEditorActionListener(new u6(this, (byte) 6));
                    this.e0.P8 = l00Var;
                    pm.i3(new rg7(this, measuredHeight, l00Var, (byte) 12), 100L);
                    zn0Var.a(true, true);
                }
            }
        }
    }

    public final void Wb(boolean z) {
        Xb(z, false, true);
    }

    public final void Wc() {
        long j;
        i00 i00Var = this.t8;
        if (i00Var != null) {
            pm.r(i00Var);
        }
        i00 i00Var2 = new i00(this, (byte) 7);
        this.t8 = i00Var2;
        if (this.o8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        pm.i3(i00Var2, j);
    }

    public final void Wd() {
        fyb fybVar;
        fr1 fr1Var = this.t1;
        if (fr1Var != null && (fybVar = this.v4) != null) {
            fr1Var.setTitle(fybVar.title);
        }
        Xd();
    }

    public final SpannableStringBuilder X4(boolean z) {
        int i;
        int i2;
        float f;
        if (!z) {
            i = 2131752464;
        } else if (this.e.in_news) {
            i = 2131752459;
        } else {
            i = 2131752461;
        }
        if (!z) {
            i2 = 2131232472;
        } else if (getMessagesController().t2(this.q6, 0L, null)) {
            i2 = 2131232471;
        } else {
            i2 = 2131232475;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!z || !this.e.in_news) {
            spannableStringBuilder.append((CharSequence) "￼ ");
            fn2 fn2Var = new fn2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            fn2Var.c(pm.M(f));
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) rf6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            fn2 fn2Var2 = new fn2(2131232468, 2);
            fn2Var2.c(pm.M(18.0f));
            spannableStringBuilder.setSpan(fn2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void X5() {
        if (this.j2 == null && getParentActivity() != null) {
            m6();
            if (this.f1 != null) {
                TextView textView = new TextView(getParentActivity());
                this.j2 = textView;
                textView.setGravity(17);
                this.j2.setTextSize(1, 14.0f);
                this.j2.setTypeface(pm.o());
                TextView textView2 = this.j2;
                int i = ave.xi;
                bwe.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new fn2(2131232508, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) rf6.M0(2131745039, null));
                this.j2.setText(spannableStringBuilder);
                TextView textView3 = this.j2;
                int q1 = ave.q1(0.1f, getThemedColor(i));
                int M = pm.M(3.0f);
                bwe.R(textView3, ave.U(pm.M(15.0f), q1, M, M, M, M), null, bwe.K(0.1f, i), getResourceProvider());
                this.j2.setOnClickListener(new em1(this, (byte) 15));
                u8i.b(this.j2, 0.04f, 1.5f);
                this.f1.addView(this.j2, g2i.r(-1, 36, 83));
                this.f1.i(12, this.j2);
                this.f1.h(this.j2);
            }
        }
    }

    public final void X6() {
        s8d b2;
        ArrayList<rrc> arrayList;
        bf bfVar;
        if (this.H7) {
            return;
        }
        this.H7 = true;
        i00 i00Var = new i00(this, (byte) 25);
        gg7 messagesController = getMessagesController();
        long j = this.q6;
        om1 om1Var = new om1(this, (byte) 28);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            iqb O0 = messagesController.O0(Long.valueOf(-j));
            if (O0 != null) {
                arrayList = O0.restriction_reason;
            }
            arrayList = null;
        } else {
            if (i >= 0 && (b2 = messagesController.b2(Long.valueOf(j))) != null) {
                arrayList = b2.restriction_reason;
            }
            arrayList = null;
        }
        if (messagesController.M2(arrayList) && !messagesController.T4.contains(Long.valueOf(j))) {
            Context parentActivity = getParentActivity();
            if (parentActivity == null) {
                parentActivity = pm.X(LaunchActivity.N1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.N1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                bfVar = null;
            } else {
                bfVar = new bf(3, null, parentActivity);
            }
            if (bfVar != null) {
                bfVar.r(200L);
            }
            messagesController.T0(new ew5(messagesController, bfVar, this, om1Var, j, i00Var));
            return;
        }
        i00Var.run();
    }

    public final void X7() {
        boolean z;
        Rect rect;
        if (this.q1 != null) {
            if (this.Vb <= 0 && this.Wb <= 0) {
                z = false;
            } else {
                z = true;
            }
            kz kzVar = this.w;
            float c = kzVar.c();
            jkf jkfVar = kzVar.b;
            int max = (int) Math.max(0.0f, (c * jkfVar.a) - pm.M(29.0f));
            st1 st1Var = this.q1;
            zpa zpaVar = st1Var.P;
            Rect rect2 = this.Xd;
            if (zpaVar != null) {
                rect2.set(0, 0, st1Var.getMeasuredWidth(), this.q1.getMeasuredHeight() - max);
                this.q1.P.setClipBounds(rect2);
            }
            if (this.E0 != null) {
                rect2.set(0, 0, this.q1.getMeasuredWidth(), this.q1.getMeasuredHeight() - max);
                rect2.offset(0, -this.E0.getTop());
                jr1 jr1Var = this.E0;
                if (jr1Var.f1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                jr1Var.setClipBounds(rect);
            }
            if (this.d0 != null) {
                rect2.set(0, 0, this.q1.getMeasuredWidth(), this.q1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(kzVar.w, kzVar.c() * jkfVar.a) - pm.M(29.0f))));
                kz1 kz1Var = this.d0;
                if (z) {
                    rect2 = null;
                }
                kz1Var.setClipBounds(rect2);
            }
        }
    }

    public final void X8(defpackage.zr1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.X8(zr1, boolean[]):void");
    }

    public final boolean X9() {
        z77 z77Var = this.Wc;
        if (z77Var == null) {
            return false;
        }
        if (pm.g(z77Var.T0)) {
            new j41(w21.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Xa(bh0 bh0Var, rqc rqcVar, float f, float f2) {
        boolean z;
        boolean z2;
        fac facVar;
        p99 e = p99.e(rqcVar.reaction);
        if (mmh.c(bh0Var)) {
            z77 b = mmh.b(bh0Var);
            Hb(bh0Var, b, null, null, f, f2, e, false, false, false, false);
            if (b != null) {
                z = true;
            } else {
                z = false;
            }
            if (b.k != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z & z2) {
                boolean z3 = this.H0.R;
                if (z3) {
                    z77 z77Var = (z77) this.L6[0].get(b.j1());
                    if (z77Var != null && (facVar = z77Var.k) != null) {
                        facVar.reactions = b.k.reactions;
                    }
                } else if (!z3 && this.J3 != null) {
                    md(false);
                }
            }
            if (this.H0.R && !b.G2(this.J3)) {
                u77 D7 = D7(b);
                if (D7 != null) {
                    ArrayList arrayList = D7.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        getMediaDataController().R1(((z77) arrayList.get(i)).j1());
                    }
                } else {
                    getMediaDataController().R1(b.j1());
                }
                kg7 kg7Var = this.f4;
                if (kg7Var != null) {
                    kg7Var.f();
                }
                md(true);
            }
        }
    }

    public final void Xb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.Xb(boolean, boolean, boolean):void");
    }

    public final void Xc(int i) {
        int i2;
        boolean z;
        if (!this.yb && (i2 = i - this.H0.N) >= 0) {
            ArrayList arrayList = this.R6;
            if (i2 < arrayList.size()) {
                z77 z77Var = (z77) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.t6;
                if (sparseArrayArr[0].get(z77Var.j1(), null) == null && sparseArrayArr[1].get(z77Var.j1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (z77) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (z77) sparseArrayArr[1].valueAt(i4));
                }
                rb9 rb9Var = this.E0;
                k44 k44Var = new k44(this, z, sparseArray);
                if (!rb9Var.f2) {
                    rb9Var.o2 = new int[2];
                    rb9Var.w1(rb9Var, true);
                    rb9Var.j2 = k44Var;
                    rb9Var.f2 = true;
                    rb9Var.i2 = i;
                    rb9Var.h2 = i;
                }
            }
        }
    }

    public final void Xd() {
        fr1 fr1Var;
        fr1 fr1Var2;
        if (iif.w(this.f) && (fr1Var2 = this.t1) != null) {
            fr1Var2.getAvatarImageView().setVisibility(0);
            this.t1.b();
        } else if (this.v4 != null && (fr1Var = this.t1) != null) {
            fr1Var.getAvatarImageView().setVisibility(0);
            xq4.p(this.t1.getAvatarImageView(), this.v4, true, true, this.Na);
        }
    }

    public final void Y4(boolean z) {
        s8d s8dVar;
        t8d t8dVar;
        lqb lqbVar;
        lqb lqbVar2;
        s8d s8dVar2;
        boolean z2;
        final boolean z3;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        int i2;
        TLRPC.EncryptedChat encryptedChat = this.h;
        boolean z4 = true;
        int i3 = 8;
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.k4 != 0 || this.w4 != 0 || (lqbVar = this.y8) == null || lqbVar.ttl_period == 0)) || ((s8dVar = this.f) != null && (iif.z(s8dVar) || (this.h == null && ((t8dVar = this.z8) == null || t8dVar.ttl_period == 0)))))) {
            r7 r7Var = this.i0;
            if (r7Var != null) {
                r7Var.e(8);
            }
            fr1 fr1Var = this.t1;
            if (fr1Var != null) {
                fr1Var.a.a(false, z);
            }
        } else {
            r7 r7Var2 = this.i0;
            if (r7Var2 != null) {
                r7Var2.e(0);
            }
            fr1 fr1Var2 = this.t1;
            if (fr1Var2 != null) {
                fr1Var2.a.a(true, z);
            }
        }
        r7 r7Var3 = this.z0;
        if (r7Var3 != null) {
            iqb iqbVar = this.e;
            if (iqbVar != null && iqbVar.forum) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            r7Var3.e(i2);
        }
        fr1 fr1Var3 = this.t1;
        if (fr1Var3 != null) {
            iqb iqbVar2 = this.e;
            if ((iqbVar2 != null && iqbVar2.linked_community_id != 0) || ((s8dVar2 = this.f) != null && s8dVar2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            fr1Var3.setCommunityItemVisible(z2);
            final fr1 fr1Var4 = this.t1;
            iqb iqbVar3 = this.e;
            if (iqbVar3 != null && (iqbVar3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = fr1Var4.I;
            ImageView imageView2 = fr1Var4.H;
            if (imageView2 != null && imageView != null) {
                fr1Var4.q0 = z3;
                float f9 = 1.1f;
                float f10 = 1.0f;
                if (!z) {
                    int i4 = 4;
                    if (z3) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    imageView2.setVisibility(i);
                    if (z3) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    imageView2.setAlpha(f5);
                    if (z3) {
                        f6 = 1.1f;
                    } else {
                        f6 = 0.0f;
                    }
                    imageView2.setScaleX(f6);
                    if (!z3) {
                        f9 = 0.0f;
                    }
                    imageView2.setScaleY(f9);
                    if (z3) {
                        i4 = 0;
                    }
                    imageView.setVisibility(i4);
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    imageView.setAlpha(f7);
                    if (z3) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.0f;
                    }
                    imageView.setScaleX(f8);
                    if (!z3) {
                        f10 = 0.0f;
                    }
                    imageView.setScaleY(f10);
                } else {
                    if (z3) {
                        imageView2.setVisibility(0);
                        imageView.setVisibility(0);
                    }
                    ViewPropertyAnimator animate = imageView2.animate();
                    if (z3) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f);
                    if (z3) {
                        f2 = 1.1f;
                    } else {
                        f2 = 0.0f;
                    }
                    ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                    if (!z3) {
                        f9 = 0.0f;
                    }
                    scaleX.scaleY(f9).withEndAction(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r3) {
                                case 0:
                                    boolean z5 = z3;
                                    fr1 fr1Var5 = fr1Var4;
                                    if (!z5) {
                                        fr1Var5.H.setVisibility(4);
                                        return;
                                    } else {
                                        fr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    fr1 fr1Var6 = fr1Var4;
                                    if (!z6) {
                                        fr1Var6.I.setVisibility(4);
                                        return;
                                    } else {
                                        fr1Var6.getClass();
                                        return;
                                    }
                            }
                        }
                    }).start();
                    ViewPropertyAnimator animate2 = imageView.animate();
                    if (z3) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    ViewPropertyAnimator alpha2 = animate2.alpha(f3);
                    if (z3) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
                    if (!z3) {
                        f10 = 0.0f;
                    }
                    scaleX2.scaleY(f10).withEndAction(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r3) {
                                case 0:
                                    boolean z5 = z3;
                                    fr1 fr1Var5 = fr1Var4;
                                    if (!z5) {
                                        fr1Var5.H.setVisibility(4);
                                        return;
                                    } else {
                                        fr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    fr1 fr1Var6 = fr1Var4;
                                    if (!z6) {
                                        fr1Var6.I.setVisibility(4);
                                        return;
                                    } else {
                                        fr1Var6.getClass();
                                        return;
                                    }
                            }
                        }
                    }).start();
                }
            }
            TLRPC.EncryptedChat encryptedChat2 = this.h;
            if (encryptedChat2 != null) {
                this.t1.g(encryptedChat2.ttl, z);
            } else {
                t8d t8dVar2 = this.z8;
                if (t8dVar2 != null) {
                    this.t1.g(t8dVar2.ttl_period, z);
                } else {
                    lqb lqbVar3 = this.y8;
                    if (lqbVar3 != null) {
                        this.t1.g(lqbVar3.ttl_period, z);
                    }
                }
            }
        }
        if (this.y0 != null && (lqbVar2 = this.y8) != null) {
            if (!lqbVar2.can_delete_channel && gd2.T(this.e)) {
                iqb iqbVar4 = this.e;
                if (!iqbVar4.megagroup || gd2.t0(iqbVar4)) {
                    z4 = false;
                }
            }
            r7 r7Var4 = this.y0;
            if (z4) {
                i3 = 0;
            }
            r7Var4.e(i3);
        }
        s();
    }

    public final void Y5() {
        if (this.f1 != null && this.o2 == null && getParentActivity() != null) {
            bq0 bq0Var = new bq0(getParentActivity(), this.Na);
            this.o2 = bq0Var;
            this.f1.addView(bq0Var, g2i.o(-1, -2));
            this.f1.i(10, this.o2);
            this.f1.h(this.o2);
        }
    }

    public final boolean Y6() {
        boolean z;
        u77 currentMessagesGroup;
        int childCount = this.E0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.E0.getChildAt(i);
            if ((childAt instanceof hc2) && (currentMessagesGroup = ((hc2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.R6.indexOf((z77) c50.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        nt1 nt1Var = this.H0;
                        nt1Var.m(indexOf + nt1Var.N, currentMessagesGroup.d.size());
                        this.E0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!pm.S1()) {
            return true;
        }
        if (pm.R1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new ze0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && !fo5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new ze0(z));
        return false;
    }

    public final void Y7() {
        this.ab = true;
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void Y8() {
        yj5.h.a();
        showDialog(new d25(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void Y9() {
        if (pm.g(this.Wc.W0)) {
            new j41(w21.a(getParentActivity()), this.resourceProvider).i(rf6.M0(2131743607, null)).j();
        }
    }

    public final void Ya(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.Ya(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Yb(int i, int i2, String str) {
        this.k8 = i;
        this.m8 = true;
        this.n8 = 0L;
        this.o8 = str;
        this.r8 = i2;
        this.l8 = true;
    }

    public final void Yc() {
        pm.e0(this.E0, new va(this, a8(), (byte) 2));
    }

    public final void Yd() {
        boolean z;
        int i;
        float f;
        org.telegram.ui.ActionBar.a aVar;
        if (this.q0 == null) {
            return;
        }
        int i2 = 0;
        if (v8() && !this.v0 && ((aVar = this.actionBar) == null || !aVar.D())) {
            z = true;
        } else {
            z = false;
        }
        t7 t7Var = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        t7Var.setVisibility(i);
        t7 t7Var2 = this.n0;
        if (t7Var2 != null && (t7Var2.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = this.n0.getLayoutParams();
            if (!z) {
                i2 = pm.M(48.0f);
            }
            if (layoutParams.width != i2) {
                layoutParams.width = i2;
                this.n0.setLayoutParams(layoutParams);
            }
            t7 t7Var3 = this.n0;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            t7Var3.setAlpha(f);
            this.n0.setClickable(!z);
        }
        Pd();
    }

    public final void Z4() {
        if (this.yb) {
            return;
        }
        if (m8()) {
            pm.Z2(getParentActivity(), this.classGuid);
        } else {
            pm.a3(getParentActivity(), this.classGuid);
        }
    }

    public final void Z5() {
        if (getParentActivity() != null && getParentActivity() != null && this.c2 == null) {
            l51 l51Var = new l51(this, getParentActivity(), this, this.Na, (byte) 1);
            this.c2 = l51Var;
            l51Var.d1 = a();
            l51 l51Var2 = this.c2;
            l51Var2.r1 = true;
            l51Var2.g3 = new ws1(this);
        }
    }

    public final void Z6(ArrayList arrayList, boolean z, boolean z2, boolean z3, int i, long j) {
        boolean z4;
        if (!arrayList.isEmpty() && y5()) {
            boolean z5 = false;
            if (i != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (this.k4 == 1) {
                z5 = true;
            }
            if (z4 == z5) {
                this.U9 = true;
                nt1 nt1Var = this.H0;
                if (nt1Var != null) {
                    nt1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.q6, z, z2, z3, i, 0, this.q4, -1, j, t7(), this.D5);
            sk.q0(p0, this.Na, this);
            if (p0 != 0) {
                pm.h3(new om1(this, (byte) 15));
            }
        }
    }

    public final void Z7() {
        s8d s8dVar;
        boolean z;
        if (a() != getUserConfig().e() && !getUserConfig().p() && (s8dVar = this.f) != null && s8dVar.contact_require_premium) {
            boolean isEmpty = this.R6.isEmpty();
            if (getMessagesController().R2(a()) != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEmpty != z) {
                getMessagesController().o2(this.classGuid, a());
            }
        }
    }

    public final void Z8() {
        if (this.k4 == 0 && getMessagesController().r4.q3.f() > getConnectionsManager().getCurrentTime() && !rzg.a(this.currentAccount, this.f)) {
            rzg.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void Z9() {
        if (pm.g(this.Wc.X0)) {
            new j41(w21.a(getParentActivity()), this.resourceProvider).i(rf6.M0(2131743607, null)).j();
        }
    }

    public final void Za(int i, String str, CharacterStyle characterStyle, hc2 hc2Var, boolean z) {
        boolean z2;
        qte qteVar;
        boolean z3;
        boolean z4 = false;
        try {
            String L0 = pm.L0(str, false);
            if ((this.h == null || getMessagesController().E2 == 1) && ((Set) getMessagesController().r4.T3.g).contains(L0)) {
                hba sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.url = str;
                tLMethod.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod, new pg2(sendMessagesHelper, (fee) tLMethod, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (!z && !pm.I3(str)) {
            if (i == 0) {
                j4h.s(getParentActivity(), Uri.parse(str), true, true, ka(hc2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.E8 == 0) {
                    z4 = true;
                }
                j4h.s(parentActivity, parse, z4, true, ka(hc2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.E8 == 0) {
                    z4 = true;
                }
                j4h.s(parentActivity2, parse2, z4, true, ka(hc2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                sk.o0(this, str, true, true, false, false, ka(hc2Var, characterStyle), null, this.Na);
            }
        } else {
            if ((characterStyle instanceof gff) && (qteVar = ((gff) characterStyle).a) != null && (qteVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            sk.o0(this, str, true, true, true, z2, ka(hc2Var, characterStyle), null, this.Na);
        }
    }

    public final void Zb(long j) {
        this.w4 = j;
        fac facVar = new fac();
        facVar.id = (int) j;
        new z77(this.currentAccount, facVar, false, false);
    }

    public final void Zc(boolean z) {
        if (!getMessagesController().t2(this.q6, b(), null)) {
            if (z) {
                getNotificationsController().J(this.q6, b(), true);
                return;
            }
            sy0 C = sk.C(this.q6, b(), this.Na, this);
            boolean g8 = g8();
            C.j0 = g8;
            C.h = g8;
            showDialog(C);
            return;
        }
        getNotificationsController().J(this.q6, b(), false);
        if (!z) {
            j41.z(this, 4, 0, this.Na).j();
        }
    }

    public final void Zd() {
        int i;
        r7 r7Var = this.s0;
        if (r7Var == null) {
            return;
        }
        if (getMessagesController().o4.D(a()) && getMessagesController().o4.x(a())) {
            i = 0;
        } else {
            i = 8;
        }
        r7Var.e(i);
    }

    public long a() {
        return this.q6;
    }

    @Override
    public final void a0(ArrayList arrayList) {
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            xr1Var.h3();
            xr1Var.o8 = arrayList;
            xr1Var.p8 = true;
            xr1Var.invalidate();
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Bitmap) obj).recycle();
        }
    }

    public final void a5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.a5():void");
    }

    public final void a6(z77 z77Var, u77 u77Var, boolean z) {
        om1 om1Var;
        if (z77Var == null) {
            SparseArray[] sparseArrayArr = this.t6;
            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 0) {
                return;
            }
        }
        s8d s8dVar = this.f;
        iqb iqbVar = this.e;
        TLRPC.EncryptedChat encryptedChat = this.h;
        lqb lqbVar = this.y8;
        long j = this.i7;
        int b = (int) b();
        int i = this.k4;
        om1 om1Var2 = new om1(this, (byte) 21);
        if (z) {
            om1Var = new om1(this, (byte) 22);
        } else {
            om1Var = null;
        }
        om1 om1Var3 = om1Var;
        sk.y(this, s8dVar, iqbVar, encryptedChat, lqbVar, j, z77Var, this.t6, u77Var, b, i, null, om1Var2, om1Var3, this.Na);
    }

    public final qbg a7(qbg qbgVar) {
        l51 l51Var;
        gbg cbgVar;
        if (qbgVar != null && (l51Var = this.c2) != null && ((l51Var.isShowing() && !this.c2.Q) || this.c2.G1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                cbgVar = new fbg(qbgVar);
            } else if (i >= 30) {
                cbgVar = new ebg(qbgVar);
            } else if (i >= 29) {
                cbgVar = new dbg(qbgVar);
            } else {
                cbgVar = new cbg(qbgVar);
            }
            cbgVar.c(8, ut5.e);
            cbgVar.j(8, false);
            return cbgVar.b();
        }
        return qbgVar;
    }

    public final boolean a8() {
        if (this.k2 != null && this.w4 == 0) {
            return true;
        }
        return false;
    }

    public final void a9(Context context, jxb jxbVar) {
        boolean z;
        gg7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.q6, System.currentTimeMillis()).commit();
        if (jxbVar != null && "INVITE_REQUEST_SENT".equals(jxbVar.text)) {
            if (gd2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = wz5.s1;
            wz5.z0(context, this, j41.b0(this), z);
        }
        nc(false, true);
    }

    public final void aa(final defpackage.lh5[] r20, final defpackage.wx5 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.aa(lh5[], wx5):void");
    }

    public final void ab(final defpackage.jmd r13, defpackage.pnd r14, final int r15, final defpackage.z77 r16, final defpackage.x9e r17, final defpackage.iqb r18, final int r19, final defpackage.z77 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.ab(jmd, pnd, int, z77, x9e, iqb, int, z77):void");
    }

    public final void ac(View view) {
        View view2 = this.i9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof wl1)) {
                ((wl1) view2).setInvalidateWithParent(null);
            }
            this.i9 = view;
            if (view instanceof wl1) {
                ((wl1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void ad(r7 r7Var, boolean z) {
        Set set;
        if (r7Var != null) {
            if (z) {
                set = this.Z0;
            } else {
                set = this.Y0;
            }
            set.add(r7Var);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.E5));
        hashSet.add(Integer.valueOf(ave.u5));
        hashSet.add(Integer.valueOf(ave.k5));
        hashSet.add(Integer.valueOf(ave.c5));
        hashSet.add(Integer.valueOf(ave.b5));
        hashSet.add(Integer.valueOf(ave.R9));
        hashSet.add(Integer.valueOf(ave.X9));
        hashSet.add(Integer.valueOf(ave.ia));
        hashSet.add(Integer.valueOf(ave.ca));
        hashSet.add(Integer.valueOf(ave.ha));
        hashSet.add(Integer.valueOf(ave.ga));
        hashSet.add(Integer.valueOf(ave.fa));
        hashSet.add(Integer.valueOf(ave.ea));
        hashSet.add(Integer.valueOf(ave.da));
        hashSet.add(Integer.valueOf(ave.Wc));
        hashSet.add(Integer.valueOf(ave.ag));
        hashSet.add(Integer.valueOf(ave.Ud));
        hashSet.add(Integer.valueOf(ave.Td));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.sf));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.of));
        hashSet.add(Integer.valueOf(ave.qf));
        hashSet.add(Integer.valueOf(ave.pf));
        hashSet.add(Integer.valueOf(ave.De));
        hashSet.add(Integer.valueOf(ave.eg));
        hashSet.add(Integer.valueOf(ave.Gl));
        hashSet.add(Integer.valueOf(ave.gf));
        hashSet.add(Integer.valueOf(ave.Pe));
        hashSet.add(Integer.valueOf(ave.n7));
        hashSet.add(Integer.valueOf(ave.q7));
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.pj));
        hashSet.add(Integer.valueOf(ave.tf));
        hashSet.add(Integer.valueOf(ave.Mf));
        hashSet.add(Integer.valueOf(ave.Uf));
        hashSet.add(Integer.valueOf(ave.Me));
        hashSet.add(Integer.valueOf(ave.Nf));
        hashSet.add(Integer.valueOf(ave.Je));
        hashSet.add(Integer.valueOf(ave.He));
        hashSet.add(Integer.valueOf(ave.Fe));
        hashSet.add(Integer.valueOf(ave.Ee));
        hashSet.add(Integer.valueOf(ave.p9));
        hashSet.add(Integer.valueOf(ave.o9));
        hashSet.add(Integer.valueOf(ave.k9));
        hashSet.add(Integer.valueOf(ave.j9));
        hashSet.add(Integer.valueOf(ave.i9));
        hashSet.add(Integer.valueOf(ave.e9));
        hashSet.add(Integer.valueOf(ave.g9));
        hashSet.add(Integer.valueOf(ave.c9));
        hashSet.add(Integer.valueOf(ave.d9));
        hashSet.add(Integer.valueOf(ave.U8));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.O8));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.Cb));
        hashSet.add(Integer.valueOf(ave.id));
        hashSet.add(Integer.valueOf(ave.Ib));
        hashSet.add(Integer.valueOf(ave.vd));
        hashSet.add(Integer.valueOf(ave.ba));
        hashSet.add(Integer.valueOf(ave.aa));
        hashSet.add(Integer.valueOf(ave.Z9));
        hashSet.add(Integer.valueOf(ave.Y9));
        hashSet.add(Integer.valueOf(ave.Ac));
        hashSet.add(Integer.valueOf(ave.bf));
        hashSet.add(Integer.valueOf(ave.Cc));
        hashSet.add(Integer.valueOf(ave.Bc));
        hashSet.add(Integer.valueOf(ave.df));
        hashSet.add(Integer.valueOf(ave.cf));
        hashSet.add(Integer.valueOf(ave.gd));
        hashSet.add(Integer.valueOf(ave.Ue));
        hashSet.add(Integer.valueOf(ave.fd));
        hashSet.add(Integer.valueOf(ave.Te));
        hashSet.add(Integer.valueOf(ave.Bb));
        hashSet.add(Integer.valueOf(ave.zc));
        hashSet.add(Integer.valueOf(ave.Ab));
        hashSet.add(Integer.valueOf(ave.yc));
        hashSet.add(Integer.valueOf(ave.Fd));
        hashSet.add(Integer.valueOf(ave.Lb));
        hashSet.add(Integer.valueOf(ave.we));
        hashSet.add(Integer.valueOf(ave.ve));
        hashSet.add(Integer.valueOf(ave.wc));
        hashSet.add(Integer.valueOf(ave.ue));
        hashSet.add(Integer.valueOf(ave.vc));
        hashSet.add(Integer.valueOf(ave.te));
        hashSet.add(Integer.valueOf(ave.uc));
        hashSet.add(Integer.valueOf(ave.se));
        hashSet.add(Integer.valueOf(ave.tc));
        hashSet.add(Integer.valueOf(ave.re));
        hashSet.add(Integer.valueOf(ave.sc));
        hashSet.add(Integer.valueOf(ave.qe));
        hashSet.add(Integer.valueOf(ave.rc));
        hashSet.add(Integer.valueOf(ave.pe));
        hashSet.add(Integer.valueOf(ave.qc));
        hashSet.add(Integer.valueOf(ave.oe));
        hashSet.add(Integer.valueOf(ave.pc));
        hashSet.add(Integer.valueOf(ave.ne));
        hashSet.add(Integer.valueOf(ave.oc));
        hashSet.add(Integer.valueOf(ave.me));
        hashSet.add(Integer.valueOf(ave.nc));
        hashSet.add(Integer.valueOf(ave.le));
        hashSet.add(Integer.valueOf(ave.mc));
        hashSet.add(Integer.valueOf(ave.ke));
        hashSet.add(Integer.valueOf(ave.lc));
        hashSet.add(Integer.valueOf(ave.je));
        hashSet.add(Integer.valueOf(ave.kc));
        hashSet.add(Integer.valueOf(ave.ge));
        hashSet.add(Integer.valueOf(ave.ie));
        hashSet.add(Integer.valueOf(ave.he));
        hashSet.add(Integer.valueOf(ave.fe));
        hashSet.add(Integer.valueOf(ave.gc));
        hashSet.add(Integer.valueOf(ave.ee));
        hashSet.add(Integer.valueOf(ave.fc));
        hashSet.add(Integer.valueOf(ave.de));
        hashSet.add(Integer.valueOf(ave.ec));
        hashSet.add(Integer.valueOf(ave.ce));
        hashSet.add(Integer.valueOf(ave.Xb));
        hashSet.add(Integer.valueOf(ave.Wb));
        hashSet.add(Integer.valueOf(ave.be));
        hashSet.add(Integer.valueOf(ave.ae));
        hashSet.add(Integer.valueOf(ave.Yb));
        hashSet.add(Integer.valueOf(ave.ac));
        hashSet.add(Integer.valueOf(ave.Zb));
        hashSet.add(Integer.valueOf(ave.Xd));
        hashSet.add(Integer.valueOf(ave.Wd));
        hashSet.add(Integer.valueOf(ave.Zd));
        hashSet.add(Integer.valueOf(ave.dc));
        hashSet.add(Integer.valueOf(ave.Yd));
        hashSet.add(Integer.valueOf(ave.Vd));
        hashSet.add(Integer.valueOf(ave.cc));
        hashSet.add(Integer.valueOf(ave.bc));
        hashSet.add(Integer.valueOf(ave.Sd));
        hashSet.add(Integer.valueOf(ave.Rd));
        hashSet.add(Integer.valueOf(ave.Sb));
        hashSet.add(Integer.valueOf(ave.Od));
        hashSet.add(Integer.valueOf(ave.Rb));
        hashSet.add(Integer.valueOf(ave.Nd));
        hashSet.add(Integer.valueOf(ave.Md));
        hashSet.add(Integer.valueOf(ave.Qb));
        hashSet.add(Integer.valueOf(ave.Ld));
        hashSet.add(Integer.valueOf(ave.Pb));
        hashSet.add(Integer.valueOf(ave.Kd));
        hashSet.add(Integer.valueOf(ave.Ob));
        hashSet.add(Integer.valueOf(ave.Jd));
        hashSet.add(Integer.valueOf(ave.Id));
        hashSet.add(Integer.valueOf(ave.Gd));
        hashSet.add(Integer.valueOf(ave.Cd));
        hashSet.add(Integer.valueOf(ave.Kb));
        hashSet.add(Integer.valueOf(ave.Bd));
        hashSet.add(Integer.valueOf(ave.Kc));
        hashSet.add(Integer.valueOf(ave.Ad));
        hashSet.add(Integer.valueOf(ave.Jb));
        hashSet.add(Integer.valueOf(ave.zd));
        hashSet.add(Integer.valueOf(ave.hd));
        hashSet.add(Integer.valueOf(ave.yd));
        hashSet.add(Integer.valueOf(ave.xd));
        hashSet.add(Integer.valueOf(ave.wd));
        hashSet.add(Integer.valueOf(ave.ud));
        hashSet.add(Integer.valueOf(ave.td));
        hashSet.add(Integer.valueOf(ave.sd));
        hashSet.add(Integer.valueOf(ave.rd));
        hashSet.add(Integer.valueOf(ave.qd));
        hashSet.add(Integer.valueOf(ave.ka));
        hashSet.add(Integer.valueOf(ave.l7));
        hashSet.add(Integer.valueOf(ave.tb));
        hashSet.add(Integer.valueOf(ave.pd));
        hashSet.add(Integer.valueOf(ave.od));
        hashSet.add(Integer.valueOf(ave.Gb));
        hashSet.add(Integer.valueOf(ave.nd));
        hashSet.add(Integer.valueOf(ave.md));
        hashSet.add(Integer.valueOf(ave.ld));
        hashSet.add(Integer.valueOf(ave.Fb));
        hashSet.add(Integer.valueOf(ave.Eb));
        hashSet.add(Integer.valueOf(ave.kd));
        hashSet.add(Integer.valueOf(ave.jd));
        hashSet.add(Integer.valueOf(ave.Db));
        hashSet.add(Integer.valueOf(ave.ed));
        hashSet.add(Integer.valueOf(ave.dd));
        hashSet.add(Integer.valueOf(ave.zb));
        hashSet.add(Integer.valueOf(ave.yb));
        hashSet.add(Integer.valueOf(ave.xb));
        hashSet.add(Integer.valueOf(ave.wb));
        hashSet.add(Integer.valueOf(ave.vb));
        hashSet.add(Integer.valueOf(ave.ub));
        hashSet.add(Integer.valueOf(ave.Sc));
        hashSet.add(Integer.valueOf(ave.Qc));
        hashSet.add(Integer.valueOf(ave.Pc));
        hashSet.add(Integer.valueOf(ave.Xc));
        hashSet.add(Integer.valueOf(ave.Vc));
        hashSet.add(Integer.valueOf(ave.Uc));
        hashSet.add(Integer.valueOf(ave.mb));
        hashSet.add(Integer.valueOf(ave.lb));
        hashSet.add(Integer.valueOf(ave.Oc));
        hashSet.add(Integer.valueOf(ave.la));
        hashSet.add(Integer.valueOf(ave.i8));
        hashSet.add(Integer.valueOf(ave.h8));
        hashSet.add(Integer.valueOf(ave.g8));
        hashSet.add(Integer.valueOf(ave.f8));
        hashSet.add(Integer.valueOf(ave.e8));
        hashSet.add(Integer.valueOf(ave.d8));
        hashSet.add(Integer.valueOf(ave.c8));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.ad));
        hashSet.add(Integer.valueOf(ave.Zc));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.ja));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.v8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
    }

    public final void ae(zjf zjfVar) {
        int i;
        int i2;
        jr1 jr1Var = this.E0;
        if (jr1Var != null) {
            if (!this.W4 && this.i8 != null) {
                int childCount = jr1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.E0.getChildAt(i3);
                    if (childAt instanceof hc2) {
                        z77 messageObject = ((hc2) childAt).getMessageObject();
                        z77 z77Var = this.i8;
                        if (messageObject == z77Var) {
                            ArrayList arrayList = this.R6;
                            if (arrayList.indexOf(z77Var) >= 0) {
                                i = arrayList.indexOf(this.i8) + this.H0.N;
                                i2 = r7(childAt);
                            }
                        }
                    }
                    i3++;
                }
            }
            i = -1;
            i2 = 0;
            int childCount2 = this.E0.getChildCount();
            xr1 xr1Var = this.e0;
            if (xr1Var != null) {
                xr1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.E0.getChildAt(i4);
                if (childAt2 instanceof hc2) {
                    hc2 hc2Var = (hc2) childAt2;
                    z77 messageObject2 = hc2Var.getMessageObject();
                    if (((Boolean) zjfVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        hc2Var.P3(messageObject2, hc2Var.getCurrentMessagesGroup(), hc2Var.X2(), hc2Var.Y2(), hc2Var.O2(), hc2Var.S2());
                        nt1 nt1Var = this.H0;
                        this.E0.getClass();
                        nt1Var.L(RecyclerView.U(hc2Var));
                    }
                }
            }
            if (i != -1) {
                this.G0.g1(i, i2);
            }
        }
    }

    @Override
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return !this.inPreviewMode;
    }

    @Override
    public final boolean allowPresentFragment() {
        return !this.inPreviewMode;
    }

    @Override
    public final long b() {
        int i;
        if (!this.B4 && (i = this.k4) != 3 && i != 5 && i != 8) {
            return 0L;
        }
        return this.w4;
    }

    public final void b5(int i, View view, boolean z) {
        int i2;
        if (view != null) {
            float f = ((float[]) this.Sd.b)[i];
            float f2 = (1.0f - this.Nd.e) * (1.0f - this.Ld.e) * f;
            view.setAlpha(f2);
            if (z) {
                if (f2 > 0.0f) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                if (view.getVisibility() != i2) {
                    view.setVisibility(i2);
                }
            }
        }
    }

    public final void b6(boolean z) {
        s8d s8dVar;
        nnb nnbVar;
        s8d s8dVar2;
        iqb iqbVar;
        int i;
        nnb nnbVar2;
        if ((this.j1 == null || z) && getParentActivity() != null) {
            FrameLayout frameLayout = this.j1;
            if (frameLayout == null) {
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                this.j1 = frameLayout2;
                frameLayout2.setVisibility(4);
                this.q1.addView(this.j1, 3, g2i.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.j1.setTranslationX(x7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.H0.R) {
                TextView textView = new TextView(getParentActivity());
                this.u2 = textView;
                textView.setText(rf6.M0(2131747746, null));
                this.u2.setTextSize(1, 14.0f);
                this.u2.setGravity(17);
                bwe.X(this.u2, ave.Tc, getResourceProvider());
                Vb(pm.M(6.0f), this.u2);
                this.u2.setTypeface(pm.o());
                this.u2.setPadding(pm.M(10.0f), pm.M(2.0f), pm.M(10.0f), pm.M(3.0f));
                this.j1.addView(this.u2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (l8()) {
                d69 d69Var = new d69(getParentActivity(), this.k4, this.w4, this.j4, getResourceProvider());
                this.n1 = d69Var;
                Vb(pm.M(24.0f), d69Var);
                this.j1.addView(this.n1, g2i.e(-2, -2, 17));
            } else if (this.k4 == 6) {
                Activity parentActivity = getParentActivity();
                lnb lnbVar = this.i4;
                wue resourceProvider = getResourceProvider();
                t1 t1Var = new t1((byte) 3, parentActivity, false);
                t1Var.setOrientation(1);
                int i3 = ave.Tc;
                ave.u0(i3, resourceProvider);
                ave.t0(i3);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231102);
                t1Var.addView(imageView, g2i.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                bwe.X(textView2, i3, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(pm.M(208.0f));
                textView2.setText(pm.X2(rf6.M0(2131752645, null)));
                t1Var.addView(textView2, g2i.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                bwe.X(textView3, i3, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(pm.M(208.0f));
                String str2 = lnbVar.link;
                x51[] x51VarArr = x51.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(ave.X(503316480, 503316480, 5, 5));
                textView3.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
                textView3.setOnClickListener(new s(lnbVar, this, (byte) 26));
                t1Var.addView(textView3, g2i.t(-2, -2, 49, 17, 0, 17, 17));
                this.o1 = t1Var;
                Vb(pm.M(24.0f), t1Var);
                this.j1.addView(this.o1, g2i.e(-2, -2, 17));
            } else if ((this.ka != null && this.f != null && !this.n) || (this.z8 != null && a() != getUserConfig().e() && ((this.z8.contact_require_premium && !getUserConfig().p()) || this.z8.send_paid_messages_stars > l0b.v(this.currentAccount, false).m().amount))) {
                la2 la2Var = new la2(getParentActivity(), this.currentAccount, this.ka, this.Na);
                this.l1 = la2Var;
                Vb(pm.M(16.0f), la2Var);
                qd();
                this.l1.setListener(new pp1(this, (byte) 5));
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                this.k1 = linearLayout;
                linearLayout.setOrientation(1);
                this.k1.setGravity(17);
                this.k1.addView(this.l1, g2i.e(-2, -2, 17));
                this.j1.addView(this.k1, g2i.e(-1, -2, 17));
                t8d t8dVar = this.z8;
                if (t8dVar != null && (nnbVar2 = t8dVar.business_intro) != null) {
                    this.l1.c(nnbVar2.title, nnbVar2.description);
                    this.l1.setSticker(this.z8.business_intro.sticker);
                }
                pd();
            } else if (this.h == null) {
                if (this.B4 && this.k4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    st1 st1Var = this.q1;
                    uu1 uu1Var = this.Na;
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
                    linearLayout2.setBackground(ave.f0(pm.M(18.0f), linearLayout2, st1Var, uu1Var));
                    linearLayout2.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), pm.M(12.0f));
                    linearLayout2.setOrientation(1);
                    wf0 wf0Var = new wf0(parentActivity2);
                    if (ave.h1(uu1Var)) {
                        i = ave.Da;
                    } else {
                        i = ave.Tc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    qp8.w(textView4, 1, 15.0f);
                    bwe.X(textView4, i, uu1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(pm.M(210.0f));
                    textView4.setText(rf6.M0(2131754225, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    bwe.X(textView5, i, uu1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(pm.M(160.0f));
                    textView5.setText(rf6.M0(2131743434, null));
                    linearLayout2.addView(wf0Var, g2i.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout2.addView(textView4, g2i.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout2.addView(textView5, g2i.r(-2, -2, 1));
                    TLRPC.Document W = cw6.e0(zhf.w0).W("🥳");
                    if (W != null) {
                        ijb d = lr3.d(W.thumbs, ave.W6, 0.2f, false);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        wf0Var.o(tq5.c(W), null, "tgs", d, null);
                    }
                    this.j1.addView(linearLayout2, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!u8() && this.k4 == 0 && (((s8dVar2 = this.f) != null && s8dVar2.self) || ((iqbVar = this.e) != null && iqbVar.creator && !gd2.V(iqbVar)))) {
                    Activity parentActivity3 = getParentActivity();
                    st1 st1Var2 = this.q1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    q82 q82Var = new q82(parentActivity3, st1Var2, i2, this.Na);
                    this.r1 = q82Var;
                    this.j1.addView(q82Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.r1.setStatusText(pm.X2(rf6.M0(2131749080, null)));
                    }
                } else {
                    if (u8() && this.k4 == 0) {
                        str = this.z4 ? rf6.M0(2131747762, null) : rf6.M0(2131747704, null);
                    } else if (this.k4 == 1) {
                        str = rf6.M0(2131747697, null);
                    } else {
                        s8d s8dVar3 = this.f;
                        if (s8dVar3 != null) {
                            long j = s8dVar3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && gg7.O2(s8dVar3)) {
                                str = rf6.M0(2131749191, null);
                            }
                        }
                        if (this.k4 != 8 && ((s8dVar = this.f) == null || s8dVar.self || s8dVar.deleted || this.n)) {
                            str = rf6.M0(2131747729, null);
                        }
                    }
                    if (str == null) {
                        la2 la2Var2 = new la2(getParentActivity(), this.currentAccount, this.ka, this.Na);
                        this.l1 = la2Var2;
                        Vb(pm.M(16.0f), la2Var2);
                        qd();
                        this.l1.setListener(new xl1(this, (byte) 0));
                        t8d t8dVar2 = this.z8;
                        if (t8dVar2 != null && (nnbVar = t8dVar2.business_intro) != null) {
                            this.l1.c(nnbVar.title, nnbVar.description);
                            this.l1.setSticker(this.z8.business_intro.sticker);
                        }
                        LinearLayout linearLayout3 = new LinearLayout(getParentActivity());
                        this.k1 = linearLayout3;
                        linearLayout3.setOrientation(1);
                        this.k1.setGravity(17);
                        this.k1.addView(this.l1, g2i.e(-2, -2, 17));
                        this.j1.addView(this.k1, g2i.e(-1, -2, 17));
                        pd();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.u2 = textView6;
                    textView6.setText(str);
                    this.u2.setTextSize(1, 14.0f);
                    this.u2.setGravity(17);
                    bwe.X(this.u2, ave.Tc, getResourceProvider());
                    Vb(pm.M(30.0f), this.u2);
                    this.u2.setTypeface(pm.o());
                    this.u2.setPadding(pm.M(9.0f), pm.M(2.0f), pm.M(9.0f), pm.M(3.0f));
                    this.j1.addView(this.u2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.r1 = new q82(getParentActivity(), this.q1, 0, this.Na);
                int i4 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                q82 q82Var2 = this.r1;
                s8d s8dVar4 = this.f;
                if (i4 == 0) {
                    q82Var2.setStatusText(rf6.a0(null, null, 2131751056, iif.k(s8dVar4, true)));
                } else {
                    q82Var2.setStatusText(rf6.a0(null, null, 2131751057, iif.k(s8dVar4, true)));
                }
                this.j1.addView(this.r1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final ArrayList b7() {
        nt1 nt1Var = this.H0;
        if (nt1Var != null) {
            return nt1Var.T;
        }
        return null;
    }

    public final void b9(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        en0 en0Var;
        h45 h45Var;
        um0 k;
        xz1 xz1Var;
        String str;
        if (getParentActivity() != null && this.wa == 0.0f) {
            if (this.k4 == 3) {
                Bundle bundle = new Bundle();
                long o7 = o7();
                if (o7 >= 0) {
                    bundle.putLong("user_id", o7);
                } else {
                    bundle.putLong("chat_id", -o7);
                }
                presentFragment(new wu1(bundle));
                return;
            }
            boolean z4 = false;
            if (m8()) {
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.t6;
                    if (i5 >= sparseArrayArr[0].size()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(sparseArrayArr[0].keyAt(i5)));
                    i5++;
                }
                nc(true, true);
                byte[] bArr = this.o4;
                String str2 = this.p4;
                zl1 zl1Var = new zl1(this, (byte) 0);
                int i6 = bg9.u1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    bg9.y0(currentAccount, parentActivity, a, false, false, arrayList, j41.b0(this), getResourceProvider(), bArr, str2, zl1Var);
                }
            } else if (this.k4 == 2) {
                finishFragment();
                ot1 ot1Var = this.w9;
                if (this.I0.getTag() == null) {
                    z4 = true;
                }
                ot1Var.t(true, z4);
            } else {
                s8d s8dVar = this.f;
                if (s8dVar != null) {
                    if (s8dVar.id == 489000) {
                        Zc(true);
                        return;
                    } else if (this.n) {
                        if (s8dVar.bot) {
                            String str3 = this.D8;
                            this.D8 = null;
                            getMessagesController().y5(new am1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                        String M0 = rf6.M0(2131754018, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.X = M0;
                        alertDialog$Builder.j(rf6.M0(2131747363, null), new xl1(this, (byte) 3));
                        bfVar.V = rf6.M0(2131689472, null);
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        showDialog(bfVar);
                        return;
                    }
                }
                if (iif.B(s8dVar)) {
                    Zc(true);
                    return;
                }
                s8d s8dVar2 = this.f;
                if (s8dVar2 != null && s8dVar2.bot && (str = this.D8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().R4(this.f, this.D8);
                    } else {
                        getSendMessagesHelper().q0(fba.d("/start", this.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.D8 = null;
                    hd(false);
                    return;
                }
                if (gd2.T(this.e)) {
                    iqb iqbVar = this.e;
                    if (!(iqbVar instanceof htb)) {
                        if (!this.Db) {
                            if (gd2.r0(iqbVar) && (!h8() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    nc(true, true);
                                    gg7.w1(this.currentAccount).j(this.e.id, zhf.h(this.currentAccount).f(), 0, null, null, true, new i00(this, (byte) 5), new o11(this, context, (byte) 11), null, h8());
                                    return;
                                }
                                tp1 tp1Var = this.i6;
                                if (tp1Var != null) {
                                    pm.r(tp1Var);
                                    this.i6 = null;
                                }
                                boolean h8 = h8();
                                nc(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new cm1(this, h8, (byte) 0), null, null, h8);
                                ws7.e().k(ws7.R4, new Object[0]);
                                m7 m7Var = this.d2;
                                if (m7Var != null && (xz1Var = this.f1) != null && xz1Var.d(m7Var) && this.g2.getVisibility() != 8 && this.g2.getTag(2131296587) != null) {
                                    gg7.w1(this.currentAccount).c4.edit().putInt("dialog_bar_vis3" + this.q6, 3).commit();
                                    getNotificationCenter().k(ws7.S0, Long.valueOf(this.q6));
                                    return;
                                }
                                return;
                            } else if (h8() && this.Fb && this.e.in_news) {
                                this.Fb = false;
                                pm.r(this.Jb);
                                this.Ib = true;
                                W4(false, false, false);
                                return;
                            } else if (h8()) {
                                if (h8() && !this.Db && getParentActivity() != null) {
                                    boolean z5 = this.e.in_news;
                                    boolean t2 = getMessagesController().t2(this.q6, 0L, null);
                                    qub qubVar = (qub) getMessagesController().W.f(this.q6);
                                    if (qubVar != null && qubVar.folder_id == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    o10 o10Var = this.Bb;
                                    if (o10Var == null || !((yoa) o10Var.d).g(o10Var)) {
                                        c41 c41Var = this.Cb;
                                        if (c41Var != null) {
                                            if (c41Var.m) {
                                                c41Var.b();
                                            }
                                            this.Cb = null;
                                        }
                                        o10 o10Var2 = this.Bb;
                                        if (o10Var2 == null) {
                                            yoa simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                k45 k45Var = this.O;
                                                if (k45Var != null) {
                                                    k45 k45Var2 = this.N;
                                                    if (k45Var2 == null) {
                                                        k45Var2 = k45Var;
                                                    }
                                                    h45 h45Var2 = new h45(k45Var2, k45Var);
                                                    en0Var = new en0(h45Var2, h45Var2, h45Var2);
                                                    en0Var.k = true;
                                                    en0Var.j = c7();
                                                    xrf xrfVar = this.p1;
                                                    wu1 wu1Var = this.Ma;
                                                    if (wu1Var == null) {
                                                        wu1Var = this;
                                                    }
                                                    st1 st1Var = wu1Var.q1;
                                                    en0Var.h = xrfVar;
                                                    en0Var.i = st1Var;
                                                    en0Var.g = this.J;
                                                    h45Var = h45Var2;
                                                } else {
                                                    en0Var = this.Q;
                                                    h45Var = null;
                                                }
                                                en0 en0Var2 = en0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = u3h.k(this.Na);
                                                }
                                                o10Var2 = new o10(this.h1, new gr1(this), simpleMenuOverlay, en0Var2, h45Var, k, this.x, this.Na);
                                                this.Bb = o10Var2;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) o10Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z5) {
                                            if (t2) {
                                                i3 = 2131232277;
                                                i4 = 2131752270;
                                            } else {
                                                i3 = 2131231518;
                                                i4 = 2131752348;
                                            }
                                            o10Var2.e(i3, rf6.M0(i4, null), false, new cm1(this, t2, (byte) 1));
                                        }
                                        if (z5) {
                                            o10Var2.e(2131232036, rf6.M0(2131752466, null), false, new om1(this, (byte) 6));
                                            o10Var2.e(2131232210, rf6.M0(2131752242, null), true, new om1(this, (byte) 7));
                                        } else {
                                            if (z3) {
                                                i = 2131232424;
                                                i2 = 2131743328;
                                            } else {
                                                i = 2131232066;
                                                i2 = 2131754125;
                                            }
                                            o10Var2.e(i, rf6.M0(i2, null), false, new cm1(this, z3, (byte) 2));
                                            o10Var2.e(2131232105, rf6.M0(2131752243, null), true, new om1(this, (byte) 8));
                                        }
                                        as1 as1Var = (as1) o10Var2.b;
                                        yoa yoaVar = (yoa) o10Var2.d;
                                        if (!yoaVar.g(o10Var2) && as1Var.getContainer().isAttachedToWindow() && as1Var.getContainer().getWidth() != 0) {
                                            o10Var2.w = null;
                                            yoaVar.setOnClosed(new ct0(o10Var2, (byte) 29));
                                            yoaVar.h(o10Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Zc(true);
                                return;
                            }
                        }
                        return;
                    }
                }
                lqb lqbVar = this.y8;
                if (lqbVar != null && lqbVar.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                iqb iqbVar2 = this.e;
                s8d s8dVar3 = this.f;
                if (this.h != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sk.r(this, false, iqbVar2, s8dVar3, z2, true, false, z, new xl1(this, (byte) 4));
            }
        }
    }

    public final void ba() {
        if (this.Wc == null) {
            return;
        }
        lh5[] lh5VarArr = {lh5.V0(getParentActivity(), this, this.resourceProvider, new x0(this, lh5VarArr, (byte) 19))};
    }

    public final void bb(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.bb(java.util.ArrayList, boolean):void");
    }

    public final void bd(z77 z77Var) {
        if (z77Var == null) {
            return;
        }
        c41 c41Var = this.T3;
        if (c41Var != null) {
            c41Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.A5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(z77Var.j1()));
        int i = this.j5;
        getNotificationCenter().k(ws7.v0, Long.valueOf(this.q6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.j5 - 1), Boolean.valueOf(this.l5));
        this.T3 = j41.B(this, false, new jt6(this, arrayList2, arrayList, i, (byte) 11), new ym1(this, z77Var, (byte) 2), this.Na).j();
    }

    public final void be(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.be(boolean):void");
    }

    @Override
    public void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        fba b = fba.b(mfcVar, this.q6, this.K5, this.q4, null, null, z, i2);
        b.K = h7();
        b.S = j;
        b.T = t7();
        b.V = this.D5;
        getSendMessagesHelper().q0(b);
        if (this.k4 == 0) {
            oa(false);
        }
        if (i == 0 || i == 1) {
            K4();
        }
        if (this.N5) {
            this.n6 = true;
        }
    }

    public final boolean c5() {
        boolean z;
        lqb lqbVar = this.y8;
        if (lqbVar != null && lqbVar.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            pm.x1(getParentActivity().getCurrentFocus());
            z76.j1(this, this.W1, this.X1, this.q6, false);
        }
        return z;
    }

    public final j35 c7() {
        wu1 wu1Var = this.Ma;
        if (wu1Var != null) {
            return wu1Var.c7();
        }
        return this.glassEngine;
    }

    public final void c9(ArrayList arrayList, long j, ny9 ny9Var, boolean z, int i) {
        if (z) {
            hba.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            pm.i3(new op0(this, j, (byte) 3), 400L);
            ny9Var.dismiss();
        }
    }

    public final void ca(s8d s8dVar, rwb rwbVar) {
        long j;
        sq8 sq8Var = new sq8(this, this.currentAccount, s8dVar, null, null, getResourceProvider());
        if (rwbVar instanceof swb) {
            j = ((swb) rwbVar).document_id;
        } else if (rwbVar instanceof twb) {
            twb twbVar = (twb) rwbVar;
            j = twbVar.document_id;
            sq8Var.x2 = twbVar;
        } else {
            return;
        }
        wf0 wf0Var = new wf0(getParentActivity());
        cn cnVar = new cn(pm.M(160.0f), 4, wf0Var, false);
        wf0Var.setImageDrawable(cnVar);
        wf0Var.addOnAttachStateChangeListener(new bq1(cnVar, (byte) 0));
        cnVar.j(j, false);
        sq8Var.y2 = true;
        sq8Var.v2 = wf0Var;
        showDialog(sq8Var);
    }

    @Override
    public final boolean canBeginSlide() {
        b7f b7fVar;
        e77 e77Var;
        rw1 rw1Var;
        if ((this.k4 != 5 || (!this.R6.isEmpty() && this.w4 != 0)) && (((b7fVar = this.r0) == null || (b7fVar.y <= 0.0f && !b7fVar.f0)) && !this.H9 && !this.Pd.f && this.T9)) {
            xr1 xr1Var = this.e0;
            if (!xr1Var.x3 && ((!xr1Var.g1 || (rw1Var = xr1Var.i1) == null || rw1Var.getVisibility() != 0) && ((!xr1Var.N0() || !xr1Var.p0.w) && !e.hasSheets(xr1Var.H3) && this.wa == 0.0f && ((e77Var = this.Ga) == null || !e77Var.b())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb(View view, float f, float f2, boolean z) {
        z77 z77Var;
        int i;
        int i2;
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            z77Var = hc2Var.getMessageObject();
            hc2Var.k1 = f;
            hc2Var.l1 = f2;
            v67 v67Var = hc2Var.Fb;
            float f3 = hc2Var.l1;
            v67Var.h = hc2Var.getTranslationX() + f;
            v67Var.i = f3;
            v67Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof wl1) {
            z77Var = ((wl1) view).getMessageObject();
        } else {
            z77Var = null;
        }
        int j7 = j7(z77Var);
        if ((z77Var == null || ((i2 = z77Var.D) != 30 && i2 != 18 && i2 != 25)) && j7 >= 2 && j7 != 20 && j7 != 21) {
            if (z77Var == null || ((i = z77Var.D) != 27 && i != 30 && !z77Var.l5() && !z77Var.E4() && !z77.q3(z77Var.k))) {
                J4(z77Var, z, true);
                cd();
                be(false);
            }
        }
    }

    public final void cc(ArrayList arrayList, iqb iqbVar, int i, int i2, int i3, fyb fybVar) {
        boolean z;
        boolean z2;
        this.v4 = fybVar;
        this.t4 = arrayList;
        z77 z77Var = (z77) c50.g(1, arrayList);
        this.q4 = z77Var;
        this.K5 = z77Var;
        this.E4 = i2;
        this.F4 = i3;
        this.G4 = Math.max(1, i2);
        this.w4 = this.q4.j1();
        this.x4 = i;
        this.y4 = iqbVar;
        if (fybVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.B4 = z;
        z77 z77Var2 = this.K5;
        jfc jfcVar = z77Var2.k.fwd_from;
        if (jfcVar != null && jfcVar.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.z4 = z2;
        if (z) {
            z77Var2.p = true;
        }
        Cd();
        Ud(false);
        hd(false);
    }

    public final void cd() {
        boolean m8 = m8();
        SparseArray[] sparseArrayArr = this.t6;
        if (!m8) {
            if (this.actionBar.D() && this.u1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.u1.c(rf6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        bs1 bs1Var = this.I0;
        if (size == 0) {
            bs1Var.setText(rf6.M0(2131745742, null));
            this.I0.setAlpha(0.5f);
            this.I0.setEnabled(false);
            return;
        }
        bs1Var.setText(rf6.a0(null, null, 2131745743, rf6.G(size, "messages", new Object[0])));
        this.I0.setAlpha(1.0f);
        this.I0.setEnabled(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.createView(android.content.Context):android.view.View");
    }

    @Override
    public final float d() {
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            return xr1Var.getVmButtonSlide();
        }
        return 0.0f;
    }

    public final void d5() {
        hc2 hc2Var;
        dt1 dt1Var;
        int i;
        if (!this.bd && this.Y3 && this.E0.K && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.E0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.E0.getChildAt(childCount);
                    if (childAt instanceof hc2) {
                        hc2Var = (hc2) childAt;
                        if (hc2Var.getMessageObject() != null && hc2Var.getMessageObject().k != null && hc2Var.getMessageObject().k.video_processing_pending) {
                            if (hc2Var.getCurrentPosition() != null) {
                                if (hc2Var.getMessageObject() != null && (hc2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = hc2Var.getCurrentPosition().l;
                                    if (hc2Var.getMessageObject().c4()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            hc2Var.getLocationInWindow(iArr);
                            float timeY = hc2Var.getTimeY() + iArr[1];
                            if (timeY >= pm.M(240.0f) && timeY <= (pm.q.y - pm.M(25.0f)) - pm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    hc2Var = null;
                    break;
                }
            }
            if (hc2Var != null) {
                this.bd = true;
                dt1 dt1Var2 = new dt1(this, getParentActivity());
                dt1Var2.r(true);
                dt1Var2.O = Layout.Alignment.ALIGN_CENTER;
                dt1Var2.d = 3500L;
                dt1Var2.a0 = true;
                dt1Var2.e = true;
                dt1Var2.h = pm.M(150.0f);
                dt1Var2.s(8.0f);
                this.U1 = dt1Var2;
                dt1Var2.v(rf6.M0(2131743011, null));
                this.U1.l(this.P, null);
                this.q1.addView(this.U1, g2i.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                hc2Var.getLocationInWindow(iArr);
                this.V1 = hc2Var.getTimeY() + iArr[1];
                this.U1.setTranslationY(((-dt1Var.getTop()) - pm.M(120.0f)) + this.V1);
                this.U1.q(0.0f, (hc2Var.ia / 2.0f) + (-pm.M(16.0f)) + iArr[0] + hc2Var.ka);
                this.U1.y();
                return;
            }
            pm.r(new i00(this, (byte) 12));
            pm.i3(new i00(this, (byte) 12), 2000L);
        }
    }

    public final void d6() {
        if (this.b4 != null) {
            return;
        }
        fac facVar = new fac();
        int i = this.k4;
        if (i == 3) {
            facVar.message = rf6.M0(2131745423, null);
        } else if (i == 9) {
            facVar.message = rf6.M0(2131742202, null);
        } else {
            facVar.message = rf6.M0(2131752614, null);
        }
        facVar.id = 0;
        z77 z77Var = new z77(this.currentAccount, facVar, false, false);
        this.b4 = z77Var;
        z77Var.D = 10;
        z77Var.U = na2.b;
    }

    public final u77 d7(long j) {
        return (u77) this.U6.f(j);
    }

    public final boolean d8() {
        if (!gd2.c0(this.e) || this.B4) {
            if (gd2.p0(this.e) && b() == 0 && !this.m4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void d9(zv0 zv0Var, String str) {
        if (gg7.w1(this.currentAccount).T2(true)) {
            zv0Var.run();
            j4h.o(getParentActivity(), str, false, null);
            return;
        }
        sk.l0(getParentActivity(), this.Na, str, true, new co1((byte) 1, zv0Var, this, str));
    }

    public final void da(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        l0b v = l0b.v(this.currentAccount, false);
        if (l.longValue() > 0 && bool.booleanValue()) {
            z = true;
        }
        v.h0(j, j2, z, true);
    }

    public final void db(int i) {
        boolean z;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        boolean z2 = false;
        byte b = 1;
        if (i == 0) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                return;
            }
            try {
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File r0 = pm.r0(null, false);
                if (r0 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Activity parentActivity = getParentActivity();
                        a.d();
                        intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", r0));
                        intent.addFlags(2);
                        intent.addFlags(1);
                    } else {
                        intent.putExtra("output", Uri.fromFile(r0));
                    }
                    this.u8 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        try {
            if (i == 1) {
                Activity parentActivity2 = getParentActivity();
                if (Build.VERSION.SDK_INT >= 33) {
                    if (parentActivity2.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                        return;
                    }
                } else if (parentActivity2.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    return;
                }
                if (gd2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                ad8 ad8Var = new ad8(0, z, true, this);
                if (this.k4 == 9) {
                    ad8Var.M = (byte) 1;
                    ad8Var.N = true;
                } else {
                    iqb iqbVar = this.e;
                    if (iqbVar != null && !gd2.N(iqbVar) && this.e.slowmode_enabled) {
                        ad8Var.M = (byte) 10;
                        ad8Var.N = true;
                    } else {
                        if (this.M5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        ad8Var.M = b;
                        ad8Var.N = z2;
                    }
                }
                ad8Var.b0 = new zq1(this);
                presentFragment(ad8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = pm.t0(false);
                    if (t0 != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Activity parentActivity3 = getParentActivity();
                            a.d();
                            intent2.putExtra("output", FileProvider.c(parentActivity3, "org.telegram.messenger.beta.provider", t0));
                            intent2.addFlags(2);
                            intent2.addFlags(1);
                        } else {
                            intent2.putExtra("output", Uri.fromFile(t0));
                        }
                        intent2.putExtra("android.intent.extra.sizeLimit", 2097152000L);
                        this.u8 = t0.getAbsolutePath();
                    }
                    startActivityForResult(intent2, 2);
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void dc(paf pafVar, z77 z77Var) {
        ArrayList arrayList;
        if (pafVar != null && z77Var != null) {
            u77 D7 = D7(z77Var);
            if (D7 != null) {
                arrayList = D7.d;
            } else {
                arrayList = null;
            }
            rn1 rn1Var = new rn1(this, z77Var, (byte) 1);
            pafVar.X1 = z77Var;
            pafVar.Y1 = arrayList;
            pafVar.Z1 = rn1Var;
        }
    }

    public final void dd() {
        Drawable q0;
        st1 st1Var = this.q1;
        if (st1Var != null && this.La == null) {
            if (this.Na.h == null || st1Var.getBackgroundImage() == null) {
                if (this.q1.getBackgroundImage() == null || pm.S1()) {
                    if (oia.B0) {
                        q0 = this.q1.getCompactBackground();
                    } else {
                        q0 = ave.q0();
                    }
                    st1 st1Var2 = this.q1;
                    if (!oia.B0) {
                        int i = ave.a;
                    }
                    st1Var2.O(q0);
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        z77 z77Var;
        fhc fhcVar;
        z77 z77Var2;
        fo5 fo5Var;
        lqb lqbVar;
        t8d c2;
        s8d b2;
        boolean z;
        s8d b22;
        fr1 fr1Var;
        xr1 xr1Var;
        iqb iqbVar;
        xv3 editField;
        boolean z2;
        boolean z3;
        l7b l7bVar;
        dpd dpdVar;
        rzc rzcVar;
        int i3;
        xr1 xr1Var2;
        wu1 wu1Var = this;
        if (i == ws7.C) {
            wu1Var.B6(objArr);
            return;
        }
        if (i == ws7.s4) {
            jr1 jr1Var = wu1Var.E0;
            if (jr1Var != null) {
                jr1Var.n1();
            }
            e77 e77Var = wu1Var.va;
            if (e77Var != null) {
                e77Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == ws7.H) {
                if (((Integer) objArr[0]).intValue() == wu1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof jxb) && "FROZEN_METHOD_INVALID".equals(((jxb) obj).text)) {
                        wu1Var.finishFragment();
                        rzg.b(wu1Var.currentAccount);
                    }
                }
            } else if (i == ws7.y3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                l51 l51Var = wu1Var.c2;
                if (l51Var != null && l51Var.isShowing()) {
                    wu1Var.c2.V(true);
                }
                if (z2 && (xr1Var2 = wu1Var.e0) != null && xr1Var2.a1()) {
                    wu1Var.e0.R0(true);
                }
                if (objArr.length > 1) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof dpd) {
                        final rzc rzcVar2 = ((dpd) obj2).set;
                        ?? tLObject = new TLObject();
                        tLObject.access_hash = rzcVar2.access_hash;
                        tLObject.id = rzcVar2.id;
                        if (objArr.length > 4) {
                            z3 = ((Boolean) objArr[4]).booleanValue();
                        } else {
                            z3 = false;
                        }
                        Dialog dialog = wu1Var.visibleDialog;
                        if ((dialog instanceof l7b) && (dpdVar = (l7bVar = (l7b) dialog).L1) != null && (rzcVar = dpdVar.set) != null && rzcVar.id == rzcVar2.id) {
                            l7bVar.L1 = (dpd) objArr[1];
                            if (l7bVar.m1 != null) {
                                l7bVar.R0();
                                l7bVar.P0();
                                l7bVar.m1.f();
                            }
                            l7bVar.O0();
                            cw6.e0(l7bVar.a).t1(l7bVar.L1);
                            l7bVar.y0();
                            if (objArr.length > 2) {
                                Object obj3 = objArr[2];
                                if (obj3 instanceof TLRPC.Document) {
                                    TLRPC.Document document = (TLRPC.Document) obj3;
                                    if (objArr.length > 3) {
                                        Object obj4 = objArr[3];
                                        if (obj4 instanceof String) {
                                            document.localThumbPath = (String) obj4;
                                        }
                                    }
                                    j41 j41Var = new j41(l7bVar.c, wu1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744262;
                                    } else {
                                        i3 = 2131744263;
                                    }
                                    c41 q = j41Var.q(document, rf6.a0(null, null, i3, rzcVar2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final l7b l7bVar2 = new l7b(wu1Var.getParentActivity(), wu1Var, tLObject, null, wu1Var.e0, wu1Var.Na);
                            final boolean z6 = z3;
                            wu1Var = this;
                            l7bVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    wu1.this.k9(objArr, l7bVar2, z6, rzcVar2);
                                }
                            });
                            wu1Var.showDialog(l7bVar2);
                        }
                    }
                }
            } else if (i == ws7.r4) {
                jr1 jr1Var2 = wu1Var.E0;
                if (jr1Var2 != null) {
                    jr1Var2.n1();
                }
                TextView textView = wu1Var.j3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    kpa kpaVar = wu1Var.W2[i5];
                    if (kpaVar != null) {
                        kpaVar.invalidate();
                    }
                }
                qr1 qr1Var = wu1Var.b2;
                if (qr1Var != null) {
                    qr1Var.getListView().n1();
                }
                pv pvVar = wu1Var.e4;
                if (pvVar != null) {
                    pvVar.n1();
                }
                UndoView undoView = wu1Var.R3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                xr1 xr1Var3 = wu1Var.e0;
                if (xr1Var3 != null && (editField = xr1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                mu1[] mu1VarArr = wu1Var.X2;
                mu1 mu1Var = mu1VarArr[0];
                if (mu1Var != null) {
                    mu1Var.invalidate();
                }
                mu1 mu1Var2 = mu1VarArr[1];
                if (mu1Var2 != null) {
                    mu1Var2.invalidate();
                }
            } else if (i == ws7.V1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == ws7.i1) {
                Long l = (Long) objArr[0];
                if (wu1Var.y8 != null && (iqbVar = wu1Var.e) != null && iqbVar.id == l.longValue()) {
                    wu1Var.y8.online_count = ((Integer) objArr[1]).intValue();
                    fr1 fr1Var2 = wu1Var.t1;
                    if (fr1Var2 != null) {
                        fr1Var2.m();
                        wu1Var.t1.n(false);
                    }
                }
            } else if (i == ws7.F) {
                if (((Long) objArr[0]).longValue() == wu1Var.q6 && (xr1Var = wu1Var.e0) != null) {
                    xr1Var.R2(false, true);
                }
            } else if (i == ws7.o3) {
                xr1 xr1Var4 = wu1Var.e0;
                if (xr1Var4 != null) {
                    xr1Var4.S2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = gg7.A5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (wu1Var.e != null) {
                        iqb O0 = wu1Var.getMessagesController().O0(Long.valueOf(wu1Var.e.id));
                        if (O0 != null) {
                            wu1Var.e = O0;
                        }
                    } else if (wu1Var.f != null && (b2 = wu1Var.getMessagesController().b2(Long.valueOf(wu1Var.f.id))) != null) {
                        wu1Var.f = b2;
                    }
                    wu1Var.Rd(true);
                }
                if (!wu1Var.u8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (wu1Var.e != null && (fr1Var = wu1Var.t1) != null) {
                        fr1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    wu1Var.s();
                    wu1Var.be(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && wu1Var.e != null) {
                    wu1Var.i8();
                    iqb O02 = wu1Var.getMessagesController().O0(Long.valueOf(wu1Var.e.id));
                    if (O02 != null) {
                        wu1Var.e = O02;
                        wu1Var.i8();
                        z = !wu1Var.u8();
                        wu1Var.hd(false);
                        xr1 xr1Var5 = wu1Var.e0;
                        if (xr1Var5 != null) {
                            xr1Var5.T1(wu1Var.currentAccount, wu1Var.q6);
                        }
                        k44 k44Var = wu1Var.X3;
                        if (k44Var != null) {
                            k44Var.j();
                        }
                    }
                }
                s8d s8dVar = wu1Var.f;
                if (s8dVar != null && iif.w(s8dVar) && (b22 = wu1Var.getMessagesController().b2(Long.valueOf(wu1Var.f.id))) != null) {
                    wu1Var.f = b22;
                }
                if (wu1Var.k2 != null) {
                    boolean O4 = wu1Var.O4();
                    z7f z7fVar = wu1Var.k2;
                    if (z7fVar.c != O4) {
                        z7fVar.setTabsEnabled(O4);
                        if (wu1Var.r0 != null && !wu1Var.v8()) {
                            wu1Var.r0.d();
                        }
                        wu1Var.Yd();
                    }
                }
                fr1 fr1Var3 = wu1Var.t1;
                if (fr1Var3 != null && z) {
                    fr1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    wu1Var.Ud(true);
                }
                t7 t7Var = wu1Var.n0;
                if (t7Var != null) {
                    if (gd2.T(wu1Var.e) && !gd2.p0(wu1Var.e)) {
                        long j2 = wu1Var.e.linked_monoforum_id;
                        if (j2 != 0 && gd2.z(wu1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    t7Var.R(70, z4);
                }
            } else if (i == 1) {
                qe4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!wu1Var.yb) {
                    if (longValue == wu1Var.q6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = wu1Var.k4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !wu1Var.isPaused && LaunchActivity.T() == wu1Var && wu1Var.C5 == null && !arrayList.isEmpty() && ((z77) arrayList.get(0)).j1() < 0) {
                                int j1 = ((z77) arrayList.get(0)).j1();
                                if (((z77) arrayList.get(0)).k != null && ((z77) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                wu1Var.Ka(j1, z5);
                            }
                            qe4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !wu1Var.Hd && wu1Var.f != null && wu1Var.a() != wu1Var.getUserConfig().e() && (c2 = wu1Var.getMessagesController().c2(wu1Var.f.id)) != null && c2.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    z77 z77Var3 = (z77) arrayList.get(i4);
                                    if (z77Var3.j1() > 0 && !z77Var3.b4() && !z77Var3.E4()) {
                                        wu1Var.Hd = true;
                                        wu1Var.getMessagesController().i3(wu1Var.f, wu1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            wu1Var.bb(arrayList, true);
                        }
                    } else if (gd2.T(wu1Var.e) && !wu1Var.e.megagroup && (lqbVar = wu1Var.y8) != null && longValue == (-lqbVar.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            z77 z77Var4 = (z77) arrayList.get(i9);
                            if (z77Var4.r4()) {
                                wu1Var.S6.put(z77Var4.j1(), z77Var4);
                            }
                        }
                        wu1Var.P5();
                    }
                    qe4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == ws7.E) {
                wu1Var.ia(true);
            } else if (i == ws7.D) {
                wu1Var.F4();
            } else if (i == ws7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == wu1Var.q6) {
                        wu1Var.finishFragment();
                    }
                } else if (pm.S1() && (fo5Var = wu1Var.parentLayout) != null && fo5Var.getFragmentStack().size() > 1) {
                    wu1Var.finishFragment();
                } else {
                    wu1Var.removeSelfFromStack(true);
                }
            } else if (i == ws7.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == wu1Var.a() && (booleanValue2 || wu1Var.parentLayout.getLastFragment() != wu1Var)) {
                    if (wu1Var.parentLayout.getLastFragment() == wu1Var) {
                        wu1Var.finishFragment();
                    } else {
                        wu1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = ws7.A;
                SparseArray[] sparseArrayArr = wu1Var.L6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    iqb iqbVar2 = wu1Var.e;
                    if (iqbVar2 != null && iqbVar2.id == longValue3 && (z77Var2 = (z77) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && z77Var2.I2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (wu1Var.N5) {
                            mm1 mm1Var = wu1Var.H4;
                            if (mm1Var != null) {
                                pm.r(mm1Var);
                                wu1Var.H4 = null;
                            }
                            z77Var2.k.replies.read_max_id = intValue3;
                        } else {
                            mm1 mm1Var2 = new mm1(wu1Var, z77Var2, intValue3);
                            wu1Var.H4 = mm1Var2;
                            pm.i3(mm1Var2, 500L);
                        }
                    }
                } else if (i == ws7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    iqb iqbVar3 = wu1Var.e;
                    if (iqbVar3 != null && iqbVar3.id == longValue4 && (z77Var = (z77) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (fhcVar = z77Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        fhcVar.replies = num.intValue() + fhcVar.replies;
                        if (num.intValue() > 0) {
                            bnc C1 = wu1Var.getMessagesController().C1(gd2.M(wu1Var.e, wu1Var.getMessagesController().P0(wu1Var.e.id), false));
                            int size3 = z77Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (z77.G1(z77Var.k.replies.recent_repliers.get(i11)) == z77.G1(C1)) {
                                    z77Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            z77Var.k.replies.recent_repliers.add(0, C1);
                        }
                        fhc fhcVar2 = z77Var.k.replies;
                        if (fhcVar2.replies < 0) {
                            fhcVar2.replies = 0;
                        }
                    }
                } else {
                    int i12 = ws7.z;
                    int i13 = ws7.y;
                    if ((i == i13 || i == i12) && wu1Var.q6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = wu1Var.w4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = wu1Var.E4;
                            ArrayList arrayList2 = wu1Var.R6;
                            if (intValue4 > i14) {
                                wu1Var.E4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    z77 z77Var5 = (z77) arrayList2.get(i15);
                                    int j12 = z77Var5.j1();
                                    if (!z77Var5.b4() && j12 > 0 && j12 <= wu1Var.E4) {
                                        if (!z77Var5.T4()) {
                                            break;
                                        }
                                        z77Var5.Y5();
                                        nt1 nt1Var = wu1Var.H0;
                                        if (nt1Var != null) {
                                            nt1Var.H(z77Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > wu1Var.F4) {
                                wu1Var.F4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    z77 z77Var6 = (z77) arrayList2.get(i16);
                                    int j13 = z77Var6.j1();
                                    if (z77Var6.b4() && j13 > 0 && j13 <= wu1Var.F4) {
                                        if (!z77Var6.T4()) {
                                            break;
                                        }
                                        z77Var6.Y5();
                                        nt1 nt1Var2 = wu1Var.H0;
                                        if (nt1Var2 != null) {
                                            nt1Var2.M(z77Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        wu1Var.w6(i, objArr);
        wu1Var.x6(i, objArr);
        wu1Var.y6(i, objArr);
        wu1Var.z6(i, objArr);
        wu1Var.A6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        l51 l51Var = this.c2;
        if (l51Var != null && this.visibleDialog == l51Var) {
            l51Var.s1.q0(false);
            this.c2.d();
            this.c2.s1.z0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.c2 && dialog != this.Ka && !(dialog instanceof cy0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e5(boolean z) {
        if (this.k7 == 0) {
            if (z && !this.l7.isEmpty()) {
                this.k7 = System.currentTimeMillis();
            } else {
                this.k7 = 1L;
            }
            r8();
            jr1 jr1Var = this.E0;
            if (jr1Var != null) {
                jr1Var.invalidate();
            }
        }
    }

    public final void e6() {
        if (this.c4 != null) {
            return;
        }
        fac facVar = new fac();
        facVar.message = rf6.M0(2131742203, null);
        facVar.id = 0;
        z77 z77Var = new z77(this.currentAccount, facVar, false, false);
        this.c4 = z77Var;
        z77Var.D = 10;
        z77Var.U = na2.b;
    }

    public final float e7() {
        wu1 wu1Var = this.Ma;
        if (wu1Var != null) {
            this = wu1Var;
        }
        vr1 vr1Var = this.I1;
        if (vr1Var == null) {
            return 0.0f;
        }
        return vr1Var.b;
    }

    public final boolean e8() {
        return iif.w(this.f);
    }

    public final void e9(zv0 zv0Var, String str) {
        if (gg7.w1(this.currentAccount).T2(false)) {
            zv0Var.run();
            getParentActivity();
            j4h.p(str);
            return;
        }
        sk.l0(getParentActivity(), this.Na, str, false, new co1((byte) 0, zv0Var, this, str));
    }

    public final void ea(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = rf6.M0(2131745822, null);
        if (gd2.p0(this.e)) {
            i = 2131745826;
        } else {
            i = 2131745827;
        }
        SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, i, nth.s(j)));
        if (l.longValue() > 0) {
            str = rf6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        sk.f0(parentActivity, M0, X2, str, rf6.M0(2131751740, null), new no1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void eb(int r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.eb(int):void");
    }

    public final void ec(c8 c8Var, String str, String str2) {
        long j;
        String i = LocalTranslate.i(str);
        String i2 = LocalTranslate.i(str2);
        if (i != null && i2 != null && !i.equals(i2)) {
            j = cf6.m(cf6.o(i, i2));
        } else {
            j = 0;
        }
        if (j <= 0) {
            return;
        }
        c8Var.setSubtext(rlf.b(j));
        bwe.X(c8Var.b, ave.x6, this.Na);
    }

    public final void ed() {
        s8d s8dVar;
        boolean z;
        if (this.n0 != null && (s8dVar = this.f) != null && this.h == null && s8dVar.bot) {
            bm6 bm6Var = this.C8;
            boolean z2 = false;
            if (bm6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < bm6Var.m(); i++) {
                    qlb qlbVar = (qlb) bm6Var.n(i);
                    for (int i2 = 0; i2 < qlbVar.commands.size(); i2++) {
                        nlb nlbVar = qlbVar.commands.get(i2);
                        if (nlbVar.command.toLowerCase().equals("help")) {
                            z3 = true;
                        } else if (nlbVar.command.toLowerCase().equals("settings")) {
                            z = true;
                        }
                        if (!z || !z3) {
                        }
                    }
                }
                z2 = z3;
            } else {
                z = false;
            }
            t7 t7Var = this.n0;
            if (z2) {
                t7Var.T(30);
            } else {
                t7Var.u(30);
            }
            t7 t7Var2 = this.n0;
            if (z) {
                t7Var2.T(31);
            } else {
                t7Var2.u(31);
            }
        }
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.extendActionMode(android.view.Menu):boolean");
    }

    public final void f5(CharSequence charSequence) {
        boolean z;
        tcd tcdVar;
        z77 z77Var;
        fac facVar;
        mfc mfcVar;
        tcd tcdVar2;
        z77 z77Var2 = this.M5;
        if (z77Var2 != null && (facVar = z77Var2.k) != null && (mfcVar = facVar.media) != null && (tcdVar2 = mfcVar.webpage) != null && !(tcdVar2 instanceof fdd) && mfcVar.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.C5 != null && z77Var2 != null) {
            int i = z77Var2.D;
            if ((i == 0 || i == 19) && (tcdVar = this.d6) != null) {
                String str = tcdVar.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            pm.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (d87.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                    }
                }
                if (z) {
                    this.d6 = null;
                    xr1 xr1Var = this.e0;
                    if (xr1Var != null) {
                        xr1Var.P3 = null;
                        xr1Var.Q3 = true;
                    }
                    d87 d87Var = this.C5;
                    if (d87Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = xr1Var.getFieldText();
                        z77 z77Var3 = this.K5;
                        if (z77Var3 == this.q4) {
                            z77Var = null;
                        } else {
                            z77Var = z77Var3;
                        }
                        d87Var.e(i2, null, fieldText, z77Var, this.I5, this.M5);
                    }
                    J6();
                    L6();
                }
            }
        }
    }

    public final boolean f6(android.view.View r90, boolean r91, boolean r92, float r93, float r94, boolean r95, boolean r96, boolean r97) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.f6(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final int f7(z77 z77Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        hc2 hc2Var = this.R9;
        if (hc2Var == null) {
            hc2 hc2Var2 = new hc2(getParentActivity(), this.currentAccount, true, this.lb, this.Na);
            this.R9 = hc2Var2;
            hc2Var = hc2Var2;
        }
        if (this.e == null && !iif.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        hc2Var.l6 = z2;
        hc2 hc2Var3 = this.R9;
        int i = this.k4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        hc2Var3.n6 = z3;
        if (i == 3 && this.yb) {
            z4 = true;
        } else {
            z4 = false;
        }
        hc2Var3.o6 = z4;
        s8d s8dVar = this.f;
        if (s8dVar != null && s8dVar.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        hc2Var3.p6 = z5;
        if (gd2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        hc2Var3.q6 = z6;
        this.R9.e7 = a8();
        this.R9.f7 = p8();
        this.R9.g7 = o8();
        return this.R9.q0(z77Var, (u77) this.U6.f(z77Var.h1()), z);
    }

    public final boolean f8() {
        if (this.k4 == 1) {
            return true;
        }
        return false;
    }

    public final void f9(defpackage.z77 r9, java.lang.String r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.f9(z77, java.lang.String, boolean):void");
    }

    public final void fa(long j, long j2) {
        l0b.v(this.currentAccount, false).z(j, j2, new yn1(this, j, j2, (byte) 0));
    }

    public final boolean fb(TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline) {
        if (this.E8 != 0 && !tL_inlineButtonTypeSwitchInline.same_peer && this.parentLayout != null) {
            String str = "@" + this.f.username + " " + tL_inlineButtonTypeSwitchInline.query;
            if (this.E8 == this.q6) {
                this.E8 = 0L;
                this.e0.setFieldText(str);
                return true;
            }
            getMediaDataController().W1(this.E8, 0L, str, null, null, null, null, 0L, false, false, null);
            if (this.parentLayout.getFragmentStack().size() > 1) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if ((eVar instanceof wu1) && ((wu1) eVar).q6 == this.E8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = nth.B(this.E8);
                long j = this.E8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = nth.D(j);
                    long j2 = this.E8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                H4();
                presentFragment(new wu1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void fc(ViewGroup viewGroup) {
        if (this.n0 != null && !this.inPreviewMode && !this.yb && this.Ma == null && (this.fragmentView instanceof FrameLayout)) {
            k45 k45Var = this.O;
            if (k45Var != null) {
                k45 k45Var2 = this.N;
                if (k45Var2 == null) {
                    k45Var2 = k45Var;
                }
                h45 h45Var = new h45(k45Var2, k45Var);
                en0 en0Var = new en0(h45Var, h45Var, h45Var);
                en0Var.k = true;
                en0Var.j = c7();
                en0Var.h = this.p1;
                en0Var.i = viewGroup;
                en0Var.g = this.J;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.a1 = en0Var;
                aVar.b1 = h45Var;
            }
            this.actionBar.setMenuRise(pm.M(8.0f));
            this.n0.setSubMenuOverlayProvider(new dm1(this, (byte) 0));
        }
    }

    public final void fd(sr0 sr0Var) {
        String charSequence;
        if (gg7.w1(this.currentAccount).o4.w()) {
            Pattern pattern = t26.a;
            CharSequence text = sr0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            t26.b(charSequence, new cg(this, sr0Var, text, (byte) 10), new xc1(sr0Var, (byte) 6), false);
            return;
        }
        sr0Var.setClickable(false);
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        o8 o8Var = this.p9;
        if (o8Var != null) {
            o8Var.e = false;
            T5(true);
        }
    }

    @Override
    public final iqb g() {
        return this.e;
    }

    public final void g5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.g5():void");
    }

    public boolean g8() {
        if (this.q1.getKeyboardHeight() > pm.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void g9(String str) {
        l.c(str, this.currentAccount, this.q1, null, this.Na);
    }

    public final void ga(ArrayList arrayList) {
        z7f z7fVar;
        if (arrayList != null && (z7fVar = this.k2) != null && z7fVar.a0) {
            for (int i = 0; i < arrayList.size(); i++) {
                z77 z77Var = (z77) arrayList.get(i);
                if (z77Var != null && z77Var.D == 36) {
                    mfc s1 = z77.s1(z77Var.k);
                    ConcurrentHashMap concurrentHashMap = q9g.a;
                    if (s1 instanceof qgc) {
                        if (!z77Var.Y2) {
                            z77Var.Y2 = true;
                            z77Var.o0(null);
                        }
                    }
                }
                if (z77Var != null && oia.B0 && !z77Var.c4() && z77Var.h1() != 0 && !z77Var.Y2) {
                    z77Var.Y2 = true;
                    z77Var.o0(null);
                }
            }
        }
    }

    public final void gb(int i, z77 z77Var) {
        fac facVar = new fac();
        facVar.message = rf6.u(z77Var.k.date, false);
        facVar.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(z77Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        facVar.date = (int) (calendar.getTimeInMillis() / 1000);
        z77 z77Var2 = new z77(this.currentAccount, facVar, false, false);
        z77Var2.D = 10;
        z77Var2.U = na2.b;
        z77Var2.l0 = true;
        z77Var2.m1 = A7(z77Var.X);
        this.H0.T.add(i, z77Var2);
    }

    public final void gc() {
        pm.F3(5.0f, this.E0, null);
        dy0.APP_ERROR.a();
        xr1 xr1Var = this.e0;
        for (int i = 0; i < xr1Var.getChildCount(); i++) {
            pm.F3(5.0f, xr1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            pm.F3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void gd() {
        if (this.k2 == null) {
            return;
        }
        float d = this.w.d();
        this.k2.setSideMenuBackgroundMarginBottom(((this.Y.getInputBubbleHeight() + pm.M(9.0f)) - pm.M(5.0f)) + d);
    }

    @Override
    public final ao5 getBackButtonState() {
        return ao5.a;
    }

    @Override
    public final jv3 getEdgeToEdgeSupportMode() {
        return jv3.c;
    }

    @Override
    public final ed2 getGroupCall() {
        ed2 ed2Var;
        if (this.k4 == 0 && (ed2Var = this.v8) != null && (ed2Var.b instanceof dzb)) {
            return ed2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.k4 == 2) {
            ArrayList arrayList = this.R6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.M(80.0f) + f7((z77) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public wue getResourceProvider() {
        return this.Na;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        kpa kpaVar;
        kpa kpaVar2;
        View view;
        w34 w34Var;
        w34 w34Var2;
        w34 w34Var3;
        w34 w34Var4;
        w34 w34Var5;
        w34 w34Var6;
        w34 w34Var7;
        w34 w34Var8;
        w34 w34Var9;
        w34 w34Var10;
        w34 w34Var11;
        w34 w34Var12;
        View view2;
        if (this.B7) {
            return null;
        }
        int i = 0;
        if (this.Ja) {
            this.Ja = false;
            return null;
        }
        q20 q20Var = new q20(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.ye));
        arrayList.add(new dwe(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.ze));
        arrayList.add(new dwe(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ae));
        arrayList.add(new dwe(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Be));
        m8();
        arrayList.add(new dwe(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.A8));
        arrayList.add(new dwe(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.y8));
        arrayList.add(new dwe(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.z8));
        fr1 fr1Var = this.t1;
        if (fr1Var != null) {
            kpaVar = fr1Var.getTitleTextView();
        } else {
            kpaVar = null;
        }
        arrayList.add(new dwe(kpaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.u8));
        fr1 fr1Var2 = this.t1;
        if (fr1Var2 != null) {
            kpaVar2 = fr1Var2.getTitleTextView();
        } else {
            kpaVar2 = null;
        }
        int i2 = ave.v8;
        arrayList.add(new dwe(kpaVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        fr1 fr1Var3 = this.t1;
        if (fr1Var3 != null) {
            view = fr1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new dwe(i2, view));
        arrayList.add(new dwe(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.w8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = ave.x8;
        arrayList.add(new dwe(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.r8));
        c77 c77Var = (c77) getThemedDrawable("drawableMsgIn");
        c77 c77Var2 = (c77) getThemedDrawable("drawableMsgInMedia");
        c77 c77Var3 = (c77) getThemedDrawable("drawableMsgInSelected");
        c77 c77Var4 = (c77) getThemedDrawable("drawableMsgInMediaSelected");
        c77 c77Var5 = (c77) getThemedDrawable("drawableMsgOut");
        c77 c77Var6 = (c77) getThemedDrawable("drawableMsgOutMedia");
        c77 c77Var7 = (c77) getThemedDrawable("drawableMsgOutSelected");
        c77 c77Var8 = (c77) getThemedDrawable("drawableMsgOutMediaSelected");
        if (c77Var != null) {
            Drawable[] drawableArr = c77Var.A;
            int i4 = ave.na;
            arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, drawableArr, (cwe) null, i4));
            arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, c77Var2.A, (cwe) null, i4));
            Drawable[] drawableArr2 = c77Var5.A;
            int i5 = ave.nb;
            arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, drawableArr2, (cwe) null, i5));
            arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, c77Var6.A, (cwe) null, i5));
        }
        if (!this.Na.q(false)) {
            arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, new Drawable[]{c77Var5, c77Var6}, (cwe) null, ave.ob));
            arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, new Drawable[]{c77Var5, c77Var6}, (cwe) null, ave.pb));
            arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, new Drawable[]{c77Var5, c77Var6}, (cwe) null, ave.qb));
        }
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, new Drawable[]{c77Var7, c77Var8}, (cwe) null, ave.Mc));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.bd));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.cd));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hd));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Nb));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Pd));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Tb));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qd));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ub));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Vb));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.hc));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.jc));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.ic));
        arrayList.add(new dwe(this.E0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.af));
        this.Na.getClass();
        xq1 xq1Var = this.k3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = ave.De;
        arrayList.add(new dwe(xq1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (cwe) null, i6));
        arrayList.add(new dwe(this.X, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (cwe) null, i6));
        arrayList.add(new dwe(this.e0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (cwe) null, ave.Gl));
        arrayList.add(new dwe(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ke));
        arrayList.add(new dwe(this.e0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Le));
        arrayList.add(new dwe(this.e0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (cwe) null, ave.Vf));
        arrayList.add(new dwe(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Yf));
        xr1 xr1Var = this.e0;
        int i7 = ave.Xf;
        arrayList.add(new dwe(xr1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i7));
        arrayList.add(new dwe(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i7));
        arrayList.add(new dwe(this.e0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (cwe) null, ave.Zf));
        arrayList.add(new dwe(this.e0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (cwe) null, ave.Of));
        arrayList.add(new dwe(this.e0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, q20Var, ave.Rf));
        xr1 xr1Var2 = this.e0;
        if (xr1Var2 != null) {
            w34Var = xr1Var2.getEmojiView();
        } else {
            w34Var = null;
        }
        arrayList.add(new dwe(w34Var, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.wf));
        xr1 xr1Var3 = this.e0;
        if (xr1Var3 != null) {
            w34Var2 = xr1Var3.getEmojiView();
        } else {
            w34Var2 = null;
        }
        arrayList.add(new dwe(w34Var2, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.xf));
        xr1 xr1Var4 = this.e0;
        if (xr1Var4 != null) {
            w34Var3 = xr1Var4.getEmojiView();
        } else {
            w34Var3 = null;
        }
        arrayList.add(new dwe(w34Var3, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.yf));
        xr1 xr1Var5 = this.e0;
        if (xr1Var5 != null) {
            w34Var4 = xr1Var5.getEmojiView();
        } else {
            w34Var4 = null;
        }
        arrayList.add(new dwe(w34Var4, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.Af));
        xr1 xr1Var6 = this.e0;
        if (xr1Var6 != null) {
            w34Var5 = xr1Var6.getEmojiView();
        } else {
            w34Var5 = null;
        }
        arrayList.add(new dwe(w34Var5, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.Bf));
        xr1 xr1Var7 = this.e0;
        if (xr1Var7 != null) {
            w34Var6 = xr1Var7.getEmojiView();
        } else {
            w34Var6 = null;
        }
        arrayList.add(new dwe(w34Var6, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.Df));
        xr1 xr1Var8 = this.e0;
        if (xr1Var8 != null) {
            w34Var7 = xr1Var8.getEmojiView();
        } else {
            w34Var7 = null;
        }
        arrayList.add(new dwe(w34Var7, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.Ef));
        xr1 xr1Var9 = this.e0;
        if (xr1Var9 != null) {
            w34Var8 = xr1Var9.getEmojiView();
        } else {
            w34Var8 = null;
        }
        arrayList.add(new dwe(w34Var8, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.If));
        xr1 xr1Var10 = this.e0;
        if (xr1Var10 != null) {
            w34Var9 = xr1Var10.getEmojiView();
        } else {
            w34Var9 = null;
        }
        arrayList.add(new dwe(w34Var9, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.zf));
        xr1 xr1Var11 = this.e0;
        if (xr1Var11 != null) {
            w34Var10 = xr1Var11.getEmojiView();
        } else {
            w34Var10 = null;
        }
        arrayList.add(new dwe(w34Var10, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.vf));
        xr1 xr1Var12 = this.e0;
        if (xr1Var12 != null) {
            w34Var11 = xr1Var12.getEmojiView();
        } else {
            w34Var11 = null;
        }
        arrayList.add(new dwe(w34Var11, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.Gf));
        xr1 xr1Var13 = this.e0;
        if (xr1Var13 != null) {
            w34Var12 = xr1Var13.getEmojiView();
        } else {
            w34Var12 = null;
        }
        arrayList.add(new dwe(w34Var12, 0, new Class[]{w34.class}, (String[]) null, (Drawable[]) null, q20Var, ave.Cf));
        xr1 xr1Var14 = this.e0;
        if (xr1Var14 != null) {
            vcf trendingStickersAlert = xr1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.N());
            }
            arrayList.add(new dwe((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.e0.getStickersArrowDrawable()}, (cwe) null, ave.Fl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.R3;
            } else {
                view2 = this.S3;
            }
            arrayList.add(new dwe(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.oj));
        }
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Jf));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Kf));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Lf));
        arrayList.add(new dwe(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (cwe) null, ave.p7));
        arrayList.add(new dwe(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (cwe) null, ave.o7));
        arrayList.add(new dwe(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (cwe) null, ave.u7));
        arrayList.add(new dwe(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (cwe) null, ave.s7));
        arrayList.add(new dwe(this.S2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.X5));
        NumberTextView numberTextView = this.Y2;
        int i9 = ave.Qe;
        arrayList.add(new dwe(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i9));
        ImageView imageView = this.l3;
        int i10 = ave.t8;
        arrayList.add(new dwe(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i10));
        arrayList.add(new dwe(this.m3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i10));
        arrayList.add(new dwe(this.r1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Tc));
        arrayList.add(new dwe(this.E0, 131072, new Class[]{if2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (cwe) null, ave.rf));
        bd bdVar = this.W;
        int i11 = ave.Wc;
        arrayList.add(new dwe(bdVar, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i11));
        arrayList.add(new dwe(this.u2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i11));
        arrayList.add(new dwe(this.r1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i11));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.E6));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Gc));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.fg));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.gg));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ch));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Dh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Eh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Fh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Gh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ih));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Jh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Kh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Lh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Mh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Nh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Oh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Rh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Sh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Th));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ph));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qh));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.U6));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Dc));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.lk));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.nk));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.mk));
        int i12 = ave.ok;
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i12));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i12));
        qz1 qz1Var = this.Oa;
        if (qz1Var != null) {
            arrayList.add(new dwe((TextView) qz1Var.i, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i9));
            arrayList.add(new dwe((ImageView) qz1Var.j, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Oe));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dwe) obj).n = this.Na;
        }
        return arrayList;
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable = this.Na.getDrawable(str);
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final Paint getThemedPaint(String str) {
        Paint c = this.Na.c(str);
        if (c != null) {
            return c;
        }
        return ave.W0(str);
    }

    public s8d h() {
        return this.f;
    }

    public final void h5(boolean z) {
        lqb lqbVar;
        String str;
        ed2 ed2Var = this.v8;
        if (ed2Var != null && (((str = this.F8) != null || this.G8) && this.k6)) {
            pei.l(this.e, str, this.x8, Boolean.valueOf(!ed2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.F8 = null;
            this.G8 = false;
            return;
        }
        if (this.F8 != null && z && (lqbVar = this.y8) != null && lqbVar.call == null && this.fragmentView != null && getParentActivity() != null) {
            os2.v(null, 2131748549, j41.b0(this), 2131624098, 36);
            this.F8 = null;
        }
        this.w8 = !this.k6;
    }

    public final ij8 h6(View view, jj1 jj1Var) {
        en0 en0Var;
        h45 h45Var;
        um0 k;
        yoa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        k45 k45Var = this.O;
        if (k45Var != null) {
            k45 k45Var2 = this.N;
            if (k45Var2 == null) {
                k45Var2 = k45Var;
            }
            h45 h45Var2 = new h45(k45Var2, k45Var);
            en0Var = new en0(h45Var2, h45Var2, h45Var2);
            en0Var.k = true;
            en0Var.j = c7();
            xrf xrfVar = this.p1;
            wu1 wu1Var = this.Ma;
            if (wu1Var == null) {
                wu1Var = this;
            }
            st1 st1Var = wu1Var.q1;
            en0Var.h = xrfVar;
            en0Var.i = st1Var;
            en0Var.g = this.J;
            h45Var = h45Var2;
        } else {
            en0Var = this.Q;
            h45Var = null;
        }
        en0 en0Var2 = en0Var;
        if (en0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = u3h.k(this.Na);
        }
        return new ij8(getParentActivity(), view, jj1Var, simpleMenuOverlay, en0Var2, h45Var, k, this.x, this.Na);
    }

    public final v8a h7() {
        ?? obj = new Object();
        int i = this.k4;
        if (i == 9) {
            obj.b = this.cb;
        }
        if (i == 5) {
            String str = this.j4;
            int n7 = n7();
            obj.c = str;
            obj.a = n7;
        }
        return new v8a(obj);
    }

    public final boolean h8() {
        if (gd2.V(this.e) && !u8() && this.k4 == 0 && getMessagesController().I3()) {
            return true;
        }
        return false;
    }

    public final void h9(String str) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", uv2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void ha() {
        this.W4 = true;
        if (this.J6) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new k50(messagesStorage, b(), this.q6, new tn1(this, (byte) 1), (byte) 11));
            return;
        }
        wi7 messagesStorage2 = getMessagesStorage();
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(this.q6);
        tLMethod.limit = 1;
        if (this.B4) {
            tLMethod.top_msg_id = (int) this.w4;
            tLMethod.flags |= 1;
        }
        tLMethod.add_offset = this.I6 - 1;
        getConnectionsManager().sendRequest(tLMethod, new ym(this, messagesStorage2, (byte) 15));
    }

    public final void hb(Bundle bundle, z77 z77Var) {
        bnc bncVar;
        iqb iqbVar = this.e;
        if (iqbVar != null && gd2.V(iqbVar) && !gd2.p0(this.e)) {
            iqb iqbVar2 = this.e;
            if (iqbVar2.broadcast_messages_allowed && iqbVar2.linked_monoforum_id != 0 && getMessagesController().O0(Long.valueOf(this.e.linked_monoforum_id)) != null && !gd2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                gg7 messagesController = getMessagesController();
                iqb iqbVar3 = this.e;
                long j = iqbVar3.id;
                long j2 = iqbVar3.linked_monoforum_id;
                ConcurrentHashMap concurrentHashMap = messagesController.f;
                concurrentHashMap.put(Long.valueOf(j), Long.valueOf(j2));
                concurrentHashMap.put(Long.valueOf(j2), Long.valueOf(j));
                bundle.putLong("reply_to_channel_direct", -this.e.linked_monoforum_id);
                return;
            }
        }
        fac facVar = z77Var.k;
        if (facVar != null) {
            bncVar = facVar.from_id;
        } else {
            bncVar = null;
        }
        long n = nth.n(bncVar);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final void hc() {
        z77 z77Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.t6;
            if (z77Var == null && sparseArrayArr[i].size() != 0) {
                z77Var = (z77) this.L6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.u6[i].clear();
            this.v6[i].clear();
        }
        if (getParentActivity() != null && z77Var != null && ((z77.f5(z77Var.k) || z77Var.u4()) && z77Var.I0() != null)) {
            TLRPC.Document I0 = z77Var.I0();
            le4.I(this.currentAccount);
            File M = le4.M(I0, null, false, true);
            fac facVar = z77Var.k;
            if (facVar != null && facVar.attachPath != null && (M == null || !M.exists())) {
                M = new File(z77Var.k.attachPath);
            }
            if (M != null && M.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!z77.Z4(z77Var.k) && !z77Var.u4()) {
                    intent.setType(z77Var.y1());
                } else {
                    intent.setType("video/mp4");
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    try {
                        Activity parentActivity = getParentActivity();
                        StringBuilder sb = new StringBuilder();
                        a.d();
                        sb.append("org.telegram.messenger.beta");
                        sb.append(".provider");
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, sb.toString(), M));
                        intent.setFlags(1);
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(M));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744982, null)), 500);
            }
        }
        K7();
        Bd(0, true);
        be(false);
        Od();
    }

    public final void hd(boolean r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.hd(boolean):void");
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        z77 z77Var = this.q4;
        if (z77Var != null && z77Var.R1() == 0 && gd2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public final void i5() {
        lqb P0;
        rzc rzcVar;
        dpd b0;
        if (this.R1 == null && gd2.n0(this.e) && (P0 = getMessagesController().P0(this.e.id)) != null && this.e0 != null && getParentActivity() != null && (rzcVar = P0.emojiset) != null) {
            as1 as1Var = this.h1;
            if (as1Var == null || as1Var.getVisibility() != 0) {
                yj5 yj5Var = yj5.n;
                if (yj5Var.c()) {
                    long j = rzcVar.thumb_document_id;
                    if (j == 0 && (b0 = getMediaDataController().b0(rzcVar)) != null && !b0.documents.isEmpty()) {
                        j = b0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        yj5Var.b();
                        wj5 wj5Var = new wj5(getParentActivity(), 3);
                        this.R1 = wj5Var;
                        wj5Var.j(true);
                        this.R1.r(true);
                        wj5 wj5Var2 = this.R1;
                        wj5Var2.O = Layout.Alignment.ALIGN_CENTER;
                        wj5Var2.s(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new pn(j, this.R1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rzcVar.title);
                        spannableStringBuilder2.setSpan(new xef(pm.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.R1.v(pm.L2(rf6.M0(2131749084, null), spannableStringBuilder, "%s"));
                        wj5 wj5Var3 = this.R1;
                        wj5Var3.h = wj5.a(wj5Var3.getText(), this.R1.getTextPaint());
                        wj5 wj5Var4 = this.R1;
                        wj5Var4.d = -1L;
                        wj5Var4.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
                        this.R1.l(this.P, null);
                        pm.i3(new tp1(this, (byte) 6), 300L);
                    }
                }
            }
        }
    }

    public final void i6() {
        if (this.h == null && this.Q2 == null && getParentActivity() != null) {
            ss1 ss1Var = new ss1(this, getParentActivity());
            this.Q2 = ss1Var;
            ss1Var.setTag(1);
            this.f1.addView(this.Q2, g2i.o(-1, 48));
            this.f1.i(1, this.Q2);
            this.f1.h(this.Q2);
            this.Q2.setOnClickListener(new em1(this, (byte) 11));
            this.Q2.setEnabled(!isInPreviewMode());
            this.Q2.setBackground(ave.L0(false));
            qj8 qj8Var = new qj8(getParentActivity(), this.Na);
            this.S2 = qj8Var;
            this.Q2.addView(qj8Var, g2i.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.Q2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.Y2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.Y2.setTextColor(getThemedColor(ave.Qe));
            this.Y2.setTypeface(pm.o());
            this.Q2.addView(this.Y2, g2i.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                vu1 vu1Var = new vu1(this, getParentActivity());
                vu1[] vu1VarArr = this.V2;
                vu1VarArr[i] = vu1Var;
                vu1Var.setTextSize(14);
                bwe.W(vu1VarArr[i], ave.Qe, getResourceProvider());
                vu1VarArr[i].setTypeface(pm.o());
                this.Q2.addView(vu1VarArr[i], g2i.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                ts1 ts1Var = new ts1((byte) 0, getParentActivity(), this);
                kpa[] kpaVarArr = this.W2;
                kpaVarArr[i] = ts1Var;
                ts1Var.setTextSize(14);
                bwe.W(kpaVarArr[i], ave.Re, getResourceProvider());
                this.Q2.addView(kpaVarArr[i], g2i.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                mu1 mu1Var = new mu1(this, getParentActivity());
                mu1[] mu1VarArr = this.X2;
                mu1VarArr[i] = mu1Var;
                this.Q2.addView(mu1Var, g2i.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                us1 us1Var = new us1(getParentActivity());
                wf0[] wf0VarArr = this.U2;
                wf0VarArr[i] = us1Var;
                us1Var.setBlurAllowed(true);
                wf0VarArr[i].setRoundRadius(pm.M(2.0f));
                this.Q2.addView(wf0VarArr[i], g2i.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    vu1VarArr[i].setVisibility(4);
                    mu1VarArr[i].setVisibility(4);
                    kpaVarArr[i].setVisibility(4);
                    wf0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.e3 = imageView;
            imageView.setImageResource(2131232312);
            ImageView imageView2 = this.e3;
            int i2 = ave.Oe;
            wue resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.e3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.e3.setContentDescription(rf6.M0(2131754718, null));
            this.e3.setVisibility(4);
            this.e3.setAlpha(0.0f);
            this.e3.setScaleX(0.4f);
            this.e3.setScaleY(0.4f);
            ImageView imageView4 = this.e3;
            int i3 = ave.r7;
            bwe.R(imageView4, ave.d0(getThemedColor(i3) & 436207615, 1, -1), null, bwe.g(i3, 25), getResourceProvider());
            this.Q2.addView(this.e3, g2i.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.e3.setOnClickListener(new em1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.c3 = imageView5;
            imageView5.setImageResource(2131231997);
            bwe.s(this.c3, i2, getResourceProvider(), mode);
            this.c3.setScaleType(scaleType);
            this.c3.setVisibility(8);
            this.c3.setContentDescription(rf6.M0(2131751964, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Na);
            this.d3 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.d3.setSize(pm.M(16.0f));
            this.d3.setStrokeWidth(2.0f);
            this.d3.setProgressColor(getThemedColor(ave.Pe));
            this.Q2.addView(this.d3, g2i.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            bwe.R(this.c3, ave.d0(getThemedColor(i3) & 436207615, 1, pm.M(14.0f)), null, bwe.g(i3, 25), getResourceProvider());
            this.Q2.addView(this.c3, g2i.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.c3.setOnClickListener(new em1(this, (byte) 13));
            Ad(false);
        }
    }

    public final boolean i8() {
        if (this.e != null) {
            return getMessagesController().q2(this.e);
        }
        gg7 messagesController = getMessagesController();
        t8d t8dVar = this.z8;
        messagesController.getClass();
        return gg7.S2(t8dVar);
    }

    public final void i9(rqc rqcVar) {
        T5(true);
        n0a.c(getParentActivity(), this.currentAccount, rqcVar.reaction, this.Na);
    }

    public final void ia(boolean z) {
        iqb iqbVar;
        if (this.Qa == null && (iqbVar = this.e) != null && gd2.k(iqbVar) && this.e0 != null && !gd2.p0(this.e)) {
            khd P1 = getMessagesController().P1(this.q6, false);
            this.Qa = P1;
            if (P1 != null) {
                this.e0.R2(false, z);
            }
        }
    }

    public final boolean ib(View view, RectF rectF) {
        if (rectF != null && this.E0 != null && view != null) {
            RectF rectF2 = this.Pc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void ic(int i, z77 z77Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
        String M0 = rf6.M0(2131744943, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        s8d s8dVar = this.f;
        if (s8dVar != null) {
            if (s8dVar.bot) {
                bfVar.X = rf6.M0(2131754022, null);
            } else {
                String m = loa.m(new StringBuilder("+"), getUserConfig().f().phone, oc8.g());
                s8d s8dVar2 = this.f;
                bfVar.X = pm.X2(rf6.a0("AreYouSureShareMyContactInfoUser", null, 2131754020, m, uv2.m(0, s8dVar2.first_name, s8dVar2.last_name)));
            }
        } else {
            bfVar.X = rf6.M0(2131754023, null);
        }
        alertDialog$Builder.j(rf6.M0(2131744984, null), new ug(this, i, z77Var, (byte) 3));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        showDialog(bfVar);
    }

    public final void id() {
        hd(false);
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int v0;
        if (m8()) {
            wue resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                v0 = resourceProvider.f(ave.q8);
            } else {
                v0 = ave.v0(null, ave.q8, true);
            }
            if (en2.h(v0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = ave.I.o();
        } else {
            z = this.Nc;
        }
        return !z;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        b7f b7fVar;
        qs1 qs1Var;
        e77 e77Var;
        if ((this.k4 == 5 && (this.R6.isEmpty() || this.w4 == 0)) || (((b7fVar = this.r0) != null && (b7fVar.y > 0.0f || b7fVar.f0)) || this.H9 || this.Pd.f || !this.T9 || (((qs1Var = this.ob) != null && qs1Var.s) || ((e77Var = this.Ga) != null && e77Var.b())))) {
            return false;
        }
        return true;
    }

    public final void j5() {
        ArrayList arrayList;
        int i;
        if (this.zb) {
            int i2 = -1;
            int i3 = 0;
            long j = 0;
            while (true) {
                arrayList = this.R6;
                if (i3 >= arrayList.size()) {
                    break;
                }
                long i1 = ((z77) arrayList.get(i3)).i1();
                if (j != i1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((z77) arrayList.remove(i2));
                        }
                        Collections.sort(arrayList2, new wa((byte) 22));
                        arrayList.addAll(i2, arrayList2);
                    }
                    i2 = i3;
                    j = i1;
                }
                i3++;
            }
            if (i2 >= 0 && j != 0 && arrayList.size() - i2 > 1) {
                int size = arrayList.size() - i2;
                ArrayList arrayList3 = new ArrayList();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList3.add((z77) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void j6() {
        int i;
        int i2;
        if (this.k3 == null && getParentActivity() != null) {
            xq1 xq1Var = new xq1(this, getParentActivity(), (byte) 2);
            this.k3 = xq1Var;
            xq1Var.setClickable(false);
            this.k3.setWillNotDraw(false);
            this.Sd.s(4, false, false);
            this.k3.setClipToPadding(false);
            xo xoVar = new xo(getParentActivity(), true, true, true);
            this.n3 = xoVar;
            t43 t43Var = t43.h;
            xoVar.b(0.25f, 280L, t43Var);
            this.n3.setTextSize(pm.M(15.0f));
            this.n3.setTypeface(pm.o());
            bwe.U(this.n3, ave.kf, getResourceProvider());
            this.n3.setGravity(3);
            this.k3.addView(this.n3, g2i.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.a0.addView(this.k3, g2i.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            xo xoVar2 = new xo(getParentActivity(), true, false, true);
            this.o3 = xoVar2;
            xoVar2.b(0.0f, 420L, t43Var);
            this.o3.setScaleProperty(0.7f);
            this.o3.setTextSize(pm.M(15.0f));
            this.o3.setGravity(5);
            this.o3.setTypeface(pm.o());
            bwe.U(this.o3, ave.i6, getResourceProvider());
            xo xoVar3 = this.o3;
            if (this.Pd.f) {
                i = 2131745347;
            } else {
                i = 2131745346;
            }
            xoVar3.setText(rf6.M0(i, null));
            xo xoVar4 = this.o3;
            xoVar4.n = false;
            xoVar4.setPadding(pm.M(15.33f), 0, pm.M(15.33f), 0);
            this.o3.setOnClickListener(new em1(this, (byte) 2));
            this.o3.setAlpha(0.5f);
            this.o3.setClickable(false);
            this.k3.addView(this.o3, g2i.e(-2, -1, 117));
            xo xoVar5 = new xo(getParentActivity(), true, true, true);
            this.p3 = xoVar5;
            xoVar5.setGravity(17);
            this.p3.setTypeface(pm.o());
            bwe.U(this.p3, ave.mf, getResourceProvider());
            this.p3.setTextSize(pm.M(15.0f));
            xo xoVar6 = this.p3;
            int i3 = ave.X5;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = ave.c6;
            bwe.R(xoVar6, ave.e0(themedColor, ave.s(themedColor2, getThemedColor(i4))), bwe.M(i3), bwe.p(i3, i4), getResourceProvider());
            xo xoVar7 = this.p3;
            if (this.H0.R) {
                i2 = 2131745412;
            } else {
                i2 = 2131745395;
            }
            xoVar7.setText(rf6.M0(i2, null));
            this.p3.setOnClickListener(new em1(this, (byte) 3));
            this.p3.setVisibility(8);
            this.p3.setAlpha(0.0f);
            this.k3.addView(this.p3, g2i.e(-1, -1, 119));
            iqb iqbVar = this.e;
            if (iqbVar != null && ((!gd2.T(iqbVar) || this.e.megagroup) && this.k4 != 7 && !gd2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.m3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.m3.setImageResource(2131232432);
                bwe.s(this.m3, ave.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.m3;
                int i5 = ave.t8;
                bwe.R(imageView2, ave.d0(getThemedColor(i5), 1, -1), null, bwe.M(i5), getResourceProvider());
                this.k3.addView(this.m3, g2i.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.m3.setOnClickListener(new em1(this, (byte) 4));
                this.m3.setContentDescription(rf6.M0(2131754775, null));
            }
            if (this.k4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.l3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.l3.setImageResource(2131232091);
                bwe.s(this.l3, ave.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.l3;
                int i6 = ave.t8;
                bwe.R(imageView4, ave.d0(getThemedColor(i6), 1, -1), null, bwe.M(i6), getResourceProvider());
                this.k3.addView(this.l3, g2i.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.l3.setOnClickListener(new em1(this, (byte) 5));
                this.l3.setContentDescription(rf6.M0(2131748707, null));
            }
        }
    }

    public final int j7(defpackage.z77 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.j7(z77):int");
    }

    public final boolean j8(z77 z77Var, z77 z77Var2) {
        ihc ihcVar;
        if (oia.B0 && z77Var2 != null && z77Var2.k != null && !z77Var2.c4() && !o8() && z77Var2.z2()) {
            if ((z77Var == null || z77Var2.h1() == 0 || z77Var2.h1() != z77Var.h1()) && (ihcVar = z77Var2.k.reply_to) != null) {
                if (ihcVar.story_id == 0 && ihcVar.reply_from == null) {
                    if ((ihcVar.flags & 64) == 0 || ihcVar.quote_text == null) {
                        if (ihcVar.reply_to_msg_id != 0 || ihcVar.reply_to_random_id != 0) {
                            if (z77Var2.C == null || z77Var2.N2()) {
                                if (!ihcVar.forum_topic || ihcVar.reply_to_msg_id != ihcVar.reply_to_top_id) {
                                    boolean c0 = gd2.c0(this.e);
                                    boolean p0 = gd2.p0(this.e);
                                    if ((this.w4 != 0 || (c0 && this.B4)) && !p0 && !z77.o4(z77Var2.k) && this.k4 != 3 && z77Var2.U1(c0) == 0) {
                                        if (c0 && this.B4 && b() == 1) {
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
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j9(hc2 hc2Var, boolean z, String str, s8d[] s8dVarArr, CharacterStyle characterStyle) {
        wx5 L = wx5.L(this, hc2Var);
        ny9 ny9Var = new ny9(getParentActivity(), this.Na);
        L.p = new wm1(ny9Var, (byte) 0);
        if (z && getMessagesController().r4.D0.f) {
            L.b(2131231284, rf6.M0(2131742402, null), new am1(this, str, (byte) 4), false);
        }
        L.b(2131232118, rf6.M0(2131742558, null), new wn1(this, ny9Var, str, (byte) 1), false);
        if (z) {
            L.b(2131232369, rf6.M0(2131742272, null), new am1(this, str, (byte) 5), false);
            L.k();
            s8d s8dVar = s8dVarArr[0];
            if (s8dVar != null) {
                L.j(this.currentAccount, s8dVar.id, new xi1(this, s8dVarArr, (byte) 7));
            } else {
                L.p(13, -1, rf6.M0(2131742605, null));
            }
        }
        ny9Var.e(L);
        ny9Var.f(hc2Var, characterStyle, null, false);
        showDialog(ny9Var);
    }

    public final void ja(z77 z77Var, boolean z, boolean z2) {
        if (z77Var != null && z77Var.E4()) {
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = z77Var.R0;
            tLMethod.media = z;
            tLMethod.fullscreen = z2;
            getConnectionsManager().sendRequest(tLMethod, null);
        }
    }

    public final void jb() {
        mr1 mr1Var;
        if (this.Nb != 0 && !this.Lb && (mr1Var = this.G0) != null) {
            mr1Var.G = true;
        }
        if (this.Qb) {
            this.Qb = false;
            W7();
        }
        this.Nb = 0;
        this.Ob = Integer.MIN_VALUE;
    }

    public final boolean jc() {
        if (d8() && this.K5 == null && this.M5 == null) {
            if (this.k4 != 8 && d8() && this.e != null) {
                fyb g = getMessagesController().m4.g(this.e.id, 1L);
                if (this.k4 != 8) {
                    if (g != null) {
                        if (g.closed && !gd2.i(this.currentAccount, this.e, g)) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void jd() {
        float f;
        int i;
        float f2;
        h31 h31Var;
        hs1 hs1Var;
        xr1 xr1Var;
        if (this.ma && this.E0 != null) {
            if (this.Ya <= 0 || this.nb != 0.0f) {
                float B7 = B7(pm.M(7.0f));
                if (this.Qb) {
                    f = pm.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(B7, f);
                gs1 gs1Var = this.H1;
                if (gs1Var != null) {
                    i = pm.M(gs1Var.I * 35.0f);
                } else {
                    i = 0;
                }
                float e7 = (e7() * pm.M(43.0f)) + max + i;
                float f3 = this.Y9;
                this.Z9 = e7;
                this.Y9 = C7(v7f.a) + pm.M(4.0f) + this.ba + e7;
                if (this.actionBar.getVisibility() == 0 || this.Ma != null) {
                    this.Y9 += this.actionBar.getMeasuredHeight();
                }
                this.aa = 0;
                this.Y9 = this.Y9 + this.jb + this.ca;
                if (this.nb != 0.0f && (xr1Var = this.e0) != null && xr1Var.getVisibility() == 0) {
                    float f4 = this.Y9;
                    f2 = this.nb * (this.e0.getMeasuredHeight() - pm.M(44.0f));
                    this.Y9 = f4 - f2;
                } else {
                    f2 = 0.0f;
                }
                wl1 wl1Var = this.s3;
                if (wl1Var != null) {
                    wl1Var.setTranslationY(((this.E0.getTranslationY() + this.Y9) + this.ja) - pm.M(30.0f));
                    float f5 = this.Y9;
                    float f6 = this.ja;
                    this.Y9 = f5 + f6;
                    this.aa = (int) (this.aa + f6);
                }
                pr1 pr1Var = this.q3;
                if (pr1Var != null) {
                    pr1Var.setTranslationY((((this.E0.getTranslationY() - f2) + this.Y9) + this.da) - pm.M(4.0f));
                    nd();
                }
                od();
                jr1 jr1Var = this.E0;
                if (jr1Var != null && this.G0 != null && this.H0 != null) {
                    int paddingTop = jr1Var.getPaddingTop();
                    int paddingBottom = this.E0.getPaddingBottom();
                    G5();
                    if (this.E0.getPaddingTop() != paddingTop || this.E0.getPaddingBottom() != paddingBottom) {
                        Y7();
                    }
                    this.E0.setTopGlowOffset((int) ((this.Y9 - this.aa) - pm.M(4.0f)));
                    if (this.ga != 0) {
                        if (SystemClock.elapsedRealtime() > this.ha) {
                            this.ga = 0;
                        } else if (this.Y9 > f3) {
                            int childCount = this.E0.getChildCount();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= childCount) {
                                    break;
                                }
                                View childAt = this.E0.getChildAt(i2);
                                if (childAt instanceof hc2) {
                                    hc2 hc2Var = (hc2) childAt;
                                    if (hc2Var.getMessageObject() != null && hc2Var.getMessageObject().j1() == this.ga) {
                                        float f7 = this.Y9;
                                        float min = Math.min(f7 - f3, (f7 - childAt.getY()) - hc2Var.getVoiceHeaderTop());
                                        if (min > 0.0f) {
                                            this.E0.scrollBy(0, -((int) Math.ceil(min)));
                                        }
                                    }
                                }
                                i2++;
                            }
                        }
                    }
                    if (f3 != this.Y9 && this.Nb == 0) {
                        int childCount2 = this.E0.getChildCount();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= childCount2) {
                                break;
                            }
                            View childAt2 = this.E0.getChildAt(i3);
                            this.E0.getClass();
                            if (RecyclerView.U(childAt2) == this.H0.b() - 1) {
                                float f8 = this.Y9;
                                if (childAt2.getTop() > f8) {
                                    this.E0.scrollBy(0, (int) (childAt2.getTop() - f8));
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (!u8() && !this.W4 && this.Nb == 0 && this.i8 != null && this.E0 != null && ((hs1Var = this.i2) == null || hs1Var.getVisibility() != 0)) {
                        this.E0.scrollBy(0, (int) (f3 - this.Y9));
                    }
                }
                this.ma = false;
                c41 c41Var = c41.x;
                if (c41Var != null && (h31Var = c41Var.e) != null) {
                    h31Var.updatePosition();
                }
                G5();
            }
        }
    }

    @Override
    public final void k(int i, int i2, boolean z, int i3, boolean z2, int i4) {
        Eb(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final void k5(boolean z) {
        kg7 kg7Var;
        if (this.h4 == 2 && (kg7Var = this.f4) != null) {
            String str = this.N3;
            pt6 pt6Var = kg7Var.I;
            if (!TextUtils.equals(kg7Var.y, str)) {
                String trim = str.trim();
                String str2 = null;
                if (trim.charAt(0) != '$' && trim.charAt(0) != '#') {
                    trim = null;
                } else {
                    int indexOf = trim.indexOf(64);
                    if (indexOf >= 0) {
                        String substring = trim.substring(0, indexOf);
                        str2 = trim.substring(indexOf + 1);
                        trim = substring;
                    }
                }
                pm.r(pt6Var);
                g8b g8bVar = kg7Var.H;
                if (g8bVar != null && g8bVar.I != 0) {
                    ConnectionsManager.getInstance(g8bVar.c).cancelRequest(g8bVar.I, true);
                    g8bVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    kg7Var.y = str;
                    kg7Var.H = new g8b(kg7Var.r, str2, trim);
                    if (z) {
                        pt6Var.run();
                    } else {
                        pm.i3(pt6Var, 1000L);
                    }
                }
                g8b g8bVar2 = kg7Var.H;
                if (g8bVar2 != null && g8bVar2.J > 0) {
                    kg7Var.f();
                }
            }
        }
    }

    public final void k6() {
        if (this.w2 == null && this.M1 == null) {
            zm4 zm4Var = new zm4(getParentActivity(), this.Na);
            this.v2 = zm4Var;
            zm4Var.setViewType(7);
            r5b r5bVar = new r5b(getParentActivity(), this.v2, 1, null);
            this.w2 = r5bVar;
            r5bVar.setClickable(true);
            this.w2.d.setText(rf6.M0(2131747703, null));
            this.w2.setVisibility(8);
            this.w2.addView(this.v2, 0);
            this.w2.e(true, false);
            this.d4.addView(this.w2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            ji5 ji5Var = new ji5(this.currentAccount, this.resourceProvider, parentActivity);
            this.M1 = ji5Var;
            ji5Var.setOnHashtagClickListener(new zl1(this, (byte) 1));
            this.M1.setOnScrollListener(new x(this, (byte) 16));
            this.M1.setVisibility(8);
            this.d4.addView(this.M1, -1, -1);
            K5();
            I5();
        }
    }

    public final int k7() {
        fo5 fo5Var = this.parentLayout;
        int i = 0;
        if (fo5Var == null || fo5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof wu1) && ((wu1) eVar).q6 == this.q6) {
                    break;
                }
                i++;
            } else {
                i = indexOf;
                break;
            }
        }
        return i - indexOf;
    }

    public final boolean k8(int i, ArrayList arrayList) {
        int i2;
        int i3;
        if (i >= 0 && (i2 = i + 1) < arrayList.size()) {
            z77 z77Var = (z77) arrayList.get(i);
            z77 z77Var2 = (z77) arrayList.get(i2);
            if (!z77Var.c3() || (z77Var.h1() != 0 && z77Var.h1() == z77Var2.h1())) {
                long v7 = v7((z77) arrayList.get(i));
                if (Math.abs(v7 - v7((z77) arrayList.get(i2))) < 2) {
                    int i4 = 0;
                    while (i4 < 60 && (i3 = i2 + 1) < arrayList.size()) {
                        z77 z77Var3 = (z77) arrayList.get(i3);
                        z77 z77Var4 = (z77) arrayList.get(i2);
                        if (z77Var3 == null || z77Var4 == null || z77Var3.l0 || z77Var4.l0 || (z77Var3.k instanceof whc) || (z77Var4.k instanceof whc) || z77Var3.c4() != z77Var4.c4() || z77Var3.Z1() != z77Var4.Z1() || j8(z77Var3, z77Var4) || Math.abs(v7(z77Var4) - v7(z77Var3)) >= 2) {
                            break;
                        }
                        i4++;
                        i2 = i3;
                    }
                    long v72 = v7((z77) arrayList.get(i2));
                    for (int i5 = i2 - 1; i5 > i; i5--) {
                        long v73 = v7((z77) arrayList.get(i5));
                        if (v73 - v72 >= 5) {
                            v72 = v73;
                        }
                    }
                    if (v7 - v72 < 5) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void k9(Object[] objArr, l7b l7bVar, boolean z, rzc rzcVar) {
        int i;
        if (objArr.length > 2) {
            Object obj = objArr[2];
            if (obj instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) obj;
                if (objArr.length > 3) {
                    Object obj2 = objArr[3];
                    if (obj2 instanceof String) {
                        document.localThumbPath = (String) obj2;
                    }
                }
                j41 j41Var = new j41(l7bVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744262;
                } else {
                    i = 2131744263;
                }
                c41 q = j41Var.q(document, rf6.a0(null, null, i, rzcVar.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final tq1 ka(hc2 hc2Var, CharacterStyle characterStyle) {
        t11 t11Var = this.Kc;
        if (t11Var != null) {
            t11Var.a(true);
            this.Kc = null;
        }
        if (characterStyle != null && hc2Var != null && hc2Var.getMessageObject() != null) {
            tq1 tq1Var = new tq1(this, hc2Var.getMessageObject().j1(), characterStyle, hc2Var, (byte) 0);
            this.Kc = tq1Var;
            return tq1Var;
        }
        this.Kc = null;
        return null;
    }

    public final void kb() {
        int i;
        this.a5.clear();
        this.c5.clear();
        this.e5 = 0;
        this.i5 = 0;
        this.j5 = 0;
        Bd(0, true);
        cw6 mediaDataController = getMediaDataController();
        long a = a();
        lqb lqbVar = this.y8;
        if (lqbVar == null) {
            i = 0;
        } else {
            i = lqbVar.pinned_msg_id;
        }
        mediaDataController.U0(0, i, a);
        this.k5 = true;
        Cd();
    }

    public final void kc(View view) {
        String str;
        en0 en0Var;
        h45 h45Var;
        um0 k;
        if (getParentActivity() != null && this.e0 != null) {
            dd ddVar = this.xc;
            if (ddVar == null || !ddVar.c.g(ddVar)) {
                hm2 hm2Var = this.yc;
                if (hm2Var == null) {
                    yoa simpleMenuOverlay = getSimpleMenuOverlay();
                    if (simpleMenuOverlay != null) {
                        k45 k45Var = this.O;
                        if (k45Var != null) {
                            k45 k45Var2 = this.N;
                            if (k45Var2 == null) {
                                k45Var2 = k45Var;
                            }
                            h45 h45Var2 = new h45(k45Var2, k45Var);
                            en0Var = new en0(h45Var2, h45Var2, h45Var2);
                            en0Var.k = true;
                            en0Var.j = c7();
                            xrf xrfVar = this.p1;
                            wu1 wu1Var = this.Ma;
                            if (wu1Var == null) {
                                wu1Var = this;
                            }
                            st1 st1Var = wu1Var.q1;
                            en0Var.h = xrfVar;
                            en0Var.i = st1Var;
                            en0Var.g = this.J;
                            h45Var = h45Var2;
                        } else {
                            en0Var = this.Q;
                            h45Var = null;
                        }
                        en0 en0Var2 = en0Var;
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                            k = this.actionBar.getMenuGlassColorProvider();
                        } else {
                            k = u3h.k(this.Na);
                        }
                        hm2 hm2Var2 = new hm2(simpleMenuOverlay, en0Var2, h45Var, k, this.x, (byte) 1);
                        this.yc = hm2Var2;
                        hm2Var = hm2Var2;
                    } else {
                        return;
                    }
                }
                dd ddVar2 = this.xc;
                if (ddVar2 == null || ddVar2.b != view) {
                    ddVar2 = new dd(this.currentAccount, view, hm2Var, this.Na);
                    this.xc = ddVar2;
                }
                View view2 = ddVar2.b;
                yoa yoaVar = ddVar2.c;
                if (!yoaVar.g(ddVar2) && view2.isAttachedToWindow() && view2.getWidth() != 0) {
                    ArrayList arrayList = ddVar2.Q;
                    zc zcVar = ddVar2.H;
                    oc ocVar = ddVar2.y;
                    agd agdVar = (agd) ocVar.h;
                    if (agdVar != null && !TextUtils.isEmpty(agdVar.active_provider)) {
                        ddVar2.P = null;
                        if (!TextUtils.equals(ddVar2.I, agdVar.active_provider)) {
                            ddVar2.I = agdVar.active_provider;
                            arrayList.clear();
                            ddVar2.K = "";
                            zcVar.a.setText("");
                            ddVar2.o(true);
                        } else if (!TextUtils.isEmpty(ddVar2.K)) {
                            ddVar2.K = "";
                            zcVar.a.setText("");
                            ddVar2.o(true);
                        } else if (ddVar2.J.isEmpty() && !ddVar2.N) {
                            ddVar2.o(true);
                        }
                        ArrayList arrayList2 = ddVar2.T;
                        arrayList2.clear();
                        agd agdVar2 = (agd) ocVar.h;
                        ArrayList e = ocVar.e(ddVar2.I);
                        if (agdVar2 != null && !TextUtils.isEmpty(agdVar2.model)) {
                            tfd e2 = dd.e(agdVar2.model, arrayList);
                            ?? r10 = e2;
                            if (e2 == null) {
                                r10 = dd.e(agdVar2.model, e);
                            }
                            if (r10 == 0) {
                                r10 = new TLObject();
                                r10.id = agdVar2.model;
                                if (TextUtils.isEmpty(agdVar2.model_name)) {
                                    str = agdVar2.model;
                                } else {
                                    str = agdVar2.model_name;
                                }
                                r10.name = str;
                                r10.effort_supported = agdVar2.effort_supported;
                            }
                            arrayList2.add(r10);
                        }
                        int size = e.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = e.get(i);
                            i++;
                            tfd tfdVar = (tfd) obj;
                            if (arrayList2.size() >= 4) {
                                break;
                            } else if (dd.e(tfdVar.id, arrayList2) == null) {
                                arrayList2.add(tfdVar);
                            }
                        }
                        zcVar.c();
                        zcVar.d(false);
                        zcVar.b.B0(0);
                        yoaVar.setOnClosed(null);
                        yoaVar.h(ddVar2, null, ddVar2.f);
                    }
                }
            }
        }
    }

    public final void kd(hc2 hc2Var, int i) {
        z77 z77Var;
        boolean z;
        boolean z2;
        int i2;
        ArrayList G = this.H0.G();
        u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
        r77 currentPosition = hc2Var.getCurrentPosition();
        boolean z3 = false;
        if (i >= 0 && currentMessagesGroup != null && currentPosition != null && !currentMessagesGroup.n && !currentMessagesGroup.i && (currentPosition.l & 4) != 0) {
            i += Math.max(0, currentMessagesGroup.e.indexOf(currentPosition));
        }
        if (i >= 0 && (i2 = i + 1) < G.size()) {
            z77Var = (z77) G.get(i2);
        } else {
            z77Var = null;
        }
        if (z77Var != null && !z77Var.l0 && z77Var.c4()) {
            z = true;
        } else {
            z = false;
        }
        hc2Var.setCompactAfterOwn(z);
        if (z77Var != null && !z77Var.l0 && !(z77Var.k instanceof whc)) {
            z2 = false;
        } else {
            z2 = true;
        }
        hc2Var.setCompactAfterService(z2);
        if (z77Var != null && z77Var.D == 6) {
            z3 = true;
        }
        hc2Var.setCompactAfterUnread(z3);
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        N6(str, null);
        if (y5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                fba d = fba.d(str, this.q6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                d.K = h7();
                z3 = z2;
                d.L = z3;
                d.S = j2;
                d.T = t7();
                d.V = this.D5;
                hba.B(this.currentAccount).q0(d);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.q6, false, false, true, 0, 0, null, -1, j2, t7(), this.D5);
            l5 accountInstance = getAccountInstance();
            hba.U(i, this.q6, j, j2, t7(), accountInstance, this.I5, null, this.K5, this.q4, this.M5, this.D5, null, h7(), null, str2, null, arrayList, arrayList, null, arrayList2, null, null, z, z3);
            K4();
        }
    }

    public final void l5() {
        this.Y.d();
        zd();
        gd();
        F5();
        C5();
        H5();
        G5();
        K5();
        X7();
        boolean z = true;
        if (this.w.s == 1) {
            z = false;
        }
        if (this.Xb != z) {
            this.Xb = z;
            checkSystemBarColors();
        }
    }

    public final TextureView l6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        pm.r(this.X8);
        if (this.Q8 == null) {
            xq1 xq1Var = new xq1(this, getParentActivity(), (byte) 3);
            this.Q8 = xq1Var;
            xq1Var.setOutlineProvider(new wm0(this, (byte) 3));
            this.Q8.setClipToOutline(true);
            this.Q8.setWillNotDraw(false);
            ny nyVar = new ny(getParentActivity());
            this.S8 = nyVar;
            nyVar.setBackgroundColor(0);
            if (z) {
                this.Q8.addView(this.S8, g2i.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.U8 = textureView;
            textureView.setOpaque(false);
            this.S8.addView(this.U8, g2i.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.Q8.getParent();
        if (viewGroup != null && viewGroup != this.q1) {
            viewGroup.removeView(this.Q8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            st1 st1Var = this.q1;
            st1Var.addView(this.Q8, st1Var.getIndexAboveBackground(), new FrameLayout.LayoutParams(pm.g3(p8(), oia.B0), pm.g3(p8(), oia.B0)));
        }
        this.Q8.setTag(null);
        this.S8.setDrawingReady(false);
        return this.U8;
    }

    public final int l7() {
        return Math.max(this.i5, this.j5);
    }

    public final boolean l8() {
        int i = this.k4;
        if (i != 5 && i != 9) {
            return false;
        }
        return true;
    }

    public final void l9(int i) {
        fo5 fo5Var = this.parentLayout;
        if (fo5Var == null) {
            return;
        }
        e backgroundFragment = fo5Var.getBackgroundFragment();
        if (backgroundFragment instanceof wu1) {
            wu1 wu1Var = (wu1) backgroundFragment;
            if (wu1Var.a() == this.q6) {
                finishFragment();
                wu1Var.k(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(qa(i, this.q6));
    }

    public final void la(z77 z77Var) {
        if (z77Var != null && z77Var.E4() && !z77Var.u0) {
            z77Var.u0 = true;
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = z77Var.R0;
            getConnectionsManager().sendRequest(tLMethod, null);
            getMessagesController().getClass();
        }
    }

    public final void lb(z77 z77Var) {
        if (z77Var == this.Wc) {
            this.Wc = null;
            Ud(true);
            return;
        }
        dg7 R1 = getMessagesController().R1(this.q6);
        if (R1 != null) {
            R1.a.remove(z77Var);
        }
    }

    public final void lc() {
        if (getParentActivity() == null) {
            return;
        }
        j41.b0(this).t(rf6.M0(2131743246, null), this.Na).j();
    }

    public final void ld() {
        FrameLayout frameLayout;
        xr1 xr1Var;
        rw1 rw1Var;
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29 && (frameLayout = this.a0) != null) {
            int width = frameLayout.getWidth();
            int height = this.a0.getHeight();
            Rect rect = this.Td;
            if (width > 0 && height > 0 && (xr1Var = this.e0) != null && xr1Var.getVisibility() == 0 && this.e0.getAlpha() > 0.0f && (rw1Var = this.e0.s2) != null && rw1Var.getVisibility() == 0) {
                View audioVideoButtonContainer = this.e0.getAudioVideoButtonContainer();
                View sendButtonInternal = this.e0.getSendButtonInternal();
                if (audioVideoButtonContainer != null && audioVideoButtonContainer.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (sendButtonInternal != null && sendButtonInternal.getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z || z2) {
                    FrameLayout frameLayout2 = this.e0.s2;
                    int i = 0;
                    while (frameLayout2 != null && frameLayout2 != this.a0) {
                        i += Math.round(frameLayout2.getTranslationY()) + frameLayout2.getTop();
                        ViewParent parent = frameLayout2.getParent();
                        if (parent instanceof View) {
                            frameLayout2 = (View) parent;
                        } else {
                            frameLayout2 = null;
                        }
                    }
                    if (frameLayout2 == this.a0) {
                        int M = pm.M(44.0f);
                        if (z2 && (sendButtonInternal instanceof bz1)) {
                            M = Math.max(M, ((bz1) sendButtonInternal).l());
                        }
                        int d = c50.d(4.0f, (width - (width - this.e0.getRight())) - M, 0);
                        int d2 = c50.d(4.0f, i, 0);
                        int min = Math.min(height, pm.M(4.0f) + this.e0.s2.getHeight() + i);
                        if (min > d2 && width > d) {
                            if (!this.Vd || rect.left != d || rect.top != d2 || rect.right != width || rect.bottom != min) {
                                rect.set(d, d2, width, min);
                                this.a0.setSystemGestureExclusionRects(this.Ud);
                                this.Vd = true;
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            if (this.Vd) {
                rect.setEmpty();
                this.a0.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
                this.Vd = false;
            }
        }
    }

    public final void m5() {
        iqb O0;
        long j = getArguments().getInt("search_from_user_id", 0);
        if (j != 0) {
            s8d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                Ma("");
                ImageView imageView = this.m3;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                Gb(null, b2);
                return;
            }
            return;
        }
        long j2 = getArguments().getInt("search_from_chat_id", 0);
        if (j2 != 0 && (O0 = getMessagesController().O0(Long.valueOf(j2))) != null) {
            Ma("");
            ImageView imageView2 = this.m3;
            if (imageView2 != null) {
                imageView2.callOnClick();
            }
            Gb(O0, null);
        }
    }

    public final void m6() {
        if (this.q1 != null && this.d2 == null && getParentActivity() != null) {
            this.d2 = new m7((byte) 1, getParentActivity(), this);
            W7();
            TextView textView = new TextView(getParentActivity());
            this.kd = textView;
            int i = ave.Re;
            bwe.X(textView, i, getResourceProvider());
            this.kd.setTextSize(1, 14.0f);
            this.kd.setGravity(17);
            this.kd.setPadding(pm.M(16.0f), pm.M(10.0f), pm.M(16.0f), pm.M(10.0f));
            this.kd.setText(rf6.M0(2131744765, null));
            this.f1.addView(this.kd, g2i.o(-1, -2));
            this.f1.i(2, this.kd);
            this.f1.h(this.kd);
            this.f1.j(this.kd, false, false);
            this.d2.setClickable(true);
            this.f1.addView(this.d2, g2i.o(-1, 44));
            this.f1.i(2, this.d2);
            this.f1.h(this.d2);
            TextView textView2 = new TextView(getParentActivity());
            this.g2 = textView2;
            int i2 = ave.k7;
            bwe.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.g2;
            float M = pm.M(18.0f);
            int M2 = pm.M(4.0f);
            bwe.R(textView3, ave.U(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, bwe.g(i2, 25), getResourceProvider());
            this.g2.setTag(Integer.valueOf(i2));
            this.g2.setTextSize(1, 14.0f);
            this.g2.setTypeface(pm.o());
            this.g2.setSingleLine(true);
            this.g2.setMaxLines(1);
            this.g2.setGravity(17);
            this.d2.addView(this.g2, g2i.e(-1, -1, 51));
            this.g2.setOnClickListener(new em1(this, (byte) 7));
            aa6 aa6Var = new aa6(getParentActivity(), this.Na);
            this.m2 = aa6Var;
            bwe.X(aa6Var, i, getResourceProvider());
            this.m2.setTextSize(1, 13.3f);
            this.m2.setDisablePaddingsOffset(true);
            bwe.G(this.m2, ave.Rl, getResourceProvider());
            this.m2.setGravity(17);
            this.m2.setPadding(0, pm.M(9.0f), 0, pm.M(9.0f));
            this.f1.addView(this.m2, g2i.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.f1.i(8, this.m2);
            this.f1.h(this.m2);
            TextView textView4 = new TextView(getParentActivity());
            this.e2 = textView4;
            int i3 = ave.Se;
            bwe.X(textView4, i3, getResourceProvider());
            this.e2.setVisibility(8);
            this.e2.setTextSize(1, 14.0f);
            this.e2.setTypeface(pm.o());
            this.e2.setSingleLine(true);
            this.e2.setMaxLines(1);
            this.e2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            this.e2.setGravity(17);
            TextView textView5 = this.e2;
            float M3 = pm.M(18.0f);
            int M4 = pm.M(4.0f);
            bwe.R(textView5, ave.U(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, bwe.g(i3, 25), getResourceProvider());
            this.d2.addView(this.e2, g2i.e(-1, -1, 51));
            this.e2.setOnClickListener(new em1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.h2 = textView6;
            bwe.X(textView6, i3, getResourceProvider());
            this.h2.setVisibility(8);
            this.h2.setTextSize(1, 14.0f);
            this.h2.setTypeface(pm.o());
            this.h2.setSingleLine(true);
            this.h2.setMaxLines(1);
            this.h2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            this.h2.setGravity(17);
            this.h2.setText(rf6.M0(2131745612, null));
            bwe.R(this.h2, ave.d0(getThemedColor(i3) & 436207615, 3, -1), null, bwe.g(i3, 25), getResourceProvider());
            this.f1.addView(this.h2, g2i.o(-1, 48));
            this.f1.i(4, this.h2);
            this.f1.h(this.h2);
            this.h2.setOnClickListener(new em1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.n2 = imageView;
            imageView.setImageResource(2131231997);
            this.n2.setContentDescription(rf6.M0(2131751964, null));
            ImageView imageView2 = this.n2;
            int i4 = ave.c6;
            bwe.R(imageView2, ave.L(getThemedColor(i4), 0, 0), null, bwe.M(i4), getResourceProvider());
            bwe.s(this.n2, ave.Oe, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.n2.setScaleType(ImageView.ScaleType.CENTER);
            this.d2.addView(this.n2, g2i.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.n2.setOnClickListener(new em1(this, (byte) 10));
        }
    }

    public final defpackage.li8 m7(defpackage.z77 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.m7(z77, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):li8");
    }

    public final boolean m8() {
        return !TextUtils.isEmpty(this.n4);
    }

    public final void m9(int i) {
        if (this.fragmentView != null) {
            bh0 U6 = U6(i, false);
            if (U6 instanceof hc2) {
                hc2 hc2Var = (hc2) U6;
                q99 q99Var = hc2Var.R;
                rgc P1 = hc2Var.getMessageObject().P1();
                if (P1 != null && (q99Var.H || P1.big)) {
                    l99.d(this, null, U6, null, 0.0f, 0.0f, p99.e(P1.reaction), this.currentAccount, !P1.big ? 1 : 0);
                    l99.f();
                }
                q99Var.H = false;
                z77 z77Var = hc2Var.W5;
                if (z77Var != null) {
                    z77Var.x5();
                }
            } else if (U6 instanceof wl1) {
                wl1 wl1Var = (wl1) U6;
                q99 q99Var2 = wl1Var.d0;
                rgc P12 = wl1Var.getMessageObject().P1();
                if (P12 != null && (q99Var2.H || P12.big)) {
                    l99.d(this, null, U6, null, 0.0f, 0.0f, p99.e(P12.reaction), this.currentAccount, !P12.big ? 1 : 0);
                    l99.f();
                }
                q99Var2.H = false;
                z77 z77Var2 = wl1Var.g0;
                if (z77Var2 != null) {
                    z77Var2.x5();
                }
            }
        }
    }

    public final boolean ma() {
        z77 z77Var;
        tn tnVar;
        z77 z77Var2;
        ImageReceiver photoImage;
        tn l;
        boolean z;
        hc2 hc2Var;
        boolean z2;
        if (this.E0 != null && ((z77Var = MediaController.x().y0) == null || z77.Z4(z77Var.k))) {
            wj5 wj5Var = this.M2;
            ArrayList arrayList = null;
            if (wj5Var != null && wj5Var.c0 && (hc2Var = this.pc) != null) {
                ImageReceiver photoImage2 = hc2Var.getPhotoImage();
                tnVar = photoImage2.l();
                if (tnVar != null) {
                    z77Var2 = hc2Var.getMessageObject();
                    if (photoImage2.w() + hc2Var.getTop() > this.E0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.V8 = z2;
                } else {
                    z77Var2 = null;
                }
            } else {
                tnVar = null;
                z77Var2 = null;
            }
            if (z77Var2 == null) {
                int childCount = this.E0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.E0.getChildAt(i);
                    if (childAt instanceof hc2) {
                        hc2 hc2Var2 = (hc2) childAt;
                        z77 messageObject = hc2Var2.getMessageObject();
                        boolean u4 = messageObject.u4();
                        if (!messageObject.t4() && !messageObject.g5() && ((z77.Z4(messageObject.k) || u4) && messageObject.r0 == null && (l = (photoImage = hc2Var2.getPhotoImage()).l()) != null)) {
                            float top = childAt.getTop() + photoImage.P0;
                            float f = photoImage.R0 + top;
                            if (f >= 0.0f && top <= this.E0.getMeasuredHeight()) {
                                if (z77Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.E0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.V8 = z;
                                if (top >= 0.0f && f <= this.E0.getMeasuredHeight()) {
                                    z77Var2 = messageObject;
                                    tnVar = l;
                                    break;
                                }
                                z77Var2 = messageObject;
                                tnVar = l;
                            }
                        }
                    }
                    i++;
                }
            }
            if (z77Var2 != null && !MediaController.x().H(z77Var2)) {
                P7(true);
                if (z77Var2.u4()) {
                    boolean Q = MediaController.x().Q(z77Var2);
                    MediaController x = MediaController.x();
                    if (Q) {
                        arrayList = p6(z77Var2, false);
                    }
                    x.q0(arrayList, false);
                    return Q;
                }
                oia.E(true);
                z77Var2.b0 = tnVar.n();
                z77Var2.d0 = tnVar.o();
                tnVar.stop();
                if (PhotoViewer.O0(z77Var2)) {
                    PhotoViewer.t9.K();
                }
                return MediaController.x().Q(z77Var2);
            }
        }
        return false;
    }

    public final void mb(z77 z77Var) {
        ArrayList arrayList = this.R6;
        int indexOf = arrayList.indexOf(z77Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            nt1 nt1Var = this.H0;
            if (nt1Var != null && !nt1Var.R) {
                nt1Var.s(nt1Var.N + indexOf);
            }
        }
    }

    public final void mc(hc2 hc2Var) {
        if (getParentActivity() != null && hc2Var != null && hc2Var.ha != null && hc2Var.getPrimaryMessageObject() != null && hc2Var.getPrimaryMessageObject().k != null && hc2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().d4.getBoolean("bizbothint", false)) {
            getMessagesController().d4.edit().putBoolean("bizbothint", true).apply();
            if (!this.Yb) {
                this.Yb = true;
                if (this.S1 != null) {
                    return;
                }
                wj5 wj5Var = new wj5(getParentActivity(), 3);
                wj5Var.r(true);
                wj5Var.O = Layout.Alignment.ALIGN_NORMAL;
                wj5Var.d = -1L;
                wj5Var.a0 = true;
                wj5Var.e = true;
                wj5Var.j(true);
                wj5Var.s(8.0f);
                this.S1 = wj5Var;
                wj5Var.v(pm.X2(rf6.M0(2131748204, null)));
                this.S1.l(this.P, null);
                wj5 wj5Var2 = this.S1;
                wj5Var2.h = wj5.a(wj5Var2.getText(), this.S1.getTextPaint());
                this.q1.addView(this.S1, g2i.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.q1.post(new xi1(this, hc2Var, (byte) 6));
            }
        }
    }

    public final void md(boolean z) {
        bm6 bm6Var;
        ArrayList arrayList;
        boolean z2;
        nt1 nt1Var;
        nt1 nt1Var2;
        u77 u77Var;
        fac facVar;
        ygc ygcVar;
        z77 z77Var;
        ArrayList arrayList2 = new ArrayList(cw6.e0(this.currentAccount).c1);
        if (this.ac == null) {
            this.ac = new bm6();
        }
        bm6 bm6Var2 = this.Zb;
        if (bm6Var2 == null) {
            this.Zb = new bm6();
        } else {
            bm6Var2.b();
        }
        this.H0.T.clear();
        this.ac.b();
        bm6 bm6Var3 = null;
        bm6 bm6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            bm6Var = this.U6;
            arrayList = this.R6;
            z2 = true;
            if (i >= size) {
                break;
            }
            z77 z77Var2 = (z77) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    z77Var = (z77) arrayList.get(i2);
                    if (z77.E0(z77Var.k) == z77.E0(z77Var2.k) && z77Var.j1() == z77Var2.j1()) {
                        break;
                    }
                    i2++;
                } else {
                    z77Var = null;
                    break;
                }
            }
            if (z77Var2.m1 == 0) {
                if (z77Var == null) {
                    z77Var2.L(true);
                } else {
                    z77Var2.z0 = z77Var.z0;
                    z77Var2.y0 = z77Var.y0;
                }
            }
            if (z77Var != null) {
                z77Var2.o2 = z77Var.o2;
                if (this.H0.R && z77Var2.m1 != 0) {
                    z77Var.O(z77Var2);
                } else {
                    z77Var2.O(z77Var);
                }
            } else if (z77Var2.m1 == 0) {
                int i3 = ae;
                ae = i3 + 1;
                z77Var2.m1 = i3;
            }
            z77Var2.d3 = null;
            fac facVar2 = z77Var2.k;
            if (facVar2 != null) {
                facVar2.out = true;
            }
            z77Var2.c4();
            if (z77Var2.L2()) {
                u77 u77Var2 = (u77) bm6Var.f(z77Var2.i1());
                if (u77Var2 == null) {
                    u77Var2 = new u77();
                    u77Var2.n = this.zb;
                    long h1 = z77Var2.h1();
                    u77Var2.a = h1;
                    bm6Var.k(h1, u77Var2);
                } else if (bm6Var3 == null || bm6Var3.h(z77Var2.h1()) < 0) {
                    if (bm6Var4 == null) {
                        bm6Var4 = new bm6();
                    }
                    bm6Var4.k(z77Var2.h1(), u77Var2);
                }
                ArrayList arrayList3 = u77Var2.d;
                if (bm6Var3 == null) {
                    bm6Var3 = new bm6();
                }
                bm6Var3.k(u77Var2.a, u77Var2);
                if (u77Var2.e(z77Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((z77) arrayList3.get(i4)).j1() != z77Var2.j1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(z77Var2);
                            break;
                        }
                    }
                }
            } else if (z77Var2.i1() != 0) {
                z77Var2.k.grouped_id = 0L;
                z77Var2.e = 0L;
            }
            this.H0.T.add(z77Var2);
            this.ac.k(z77Var2.j1(), z77Var2);
            i++;
        }
        if (bm6Var3 != null) {
            for (int i5 = 0; i5 < bm6Var3.m(); i5++) {
                u77 u77Var3 = (u77) bm6Var3.n(i5);
                Collections.sort(u77Var3.d, new wa((byte) 20));
                u77Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.J3 != null && TextUtils.isEmpty(this.M3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                z77 z77Var3 = (z77) arrayList.get(i6);
                if (z77Var3 != null && (facVar = z77Var3.k) != null && (ygcVar = facVar.reactions) != null && ygcVar.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= z77Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.J3.f(z77Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(z77Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            z77 z77Var4 = (z77) arrayList4.get(i8);
            if (!this.ac.d(z77Var4.j1())) {
                z77Var4.d3 = null;
                fac facVar3 = z77Var4.k;
                if (facVar3 != null) {
                    facVar3.out = true;
                }
                this.H0.T.add(z77Var4);
                this.ac.k(z77Var4.j1(), z77Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.H0.T.size();
            nt1Var = this.H0;
            if (i9 >= size2) {
                break;
            }
            z77 z77Var5 = (z77) nt1Var.T.get(i9);
            if (z77Var5.L2() && (u77Var = (u77) bm6Var.f(z77Var5.h1())) != null) {
                ArrayList arrayList5 = u77Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    z77 z77Var6 = (z77) arrayList5.get(size3);
                    if (z77Var6 != z77Var5 && !this.ac.d(z77Var6.j1())) {
                        this.H0.T.add(i9, z77Var6);
                        this.ac.k(z77Var6.j1(), z77Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(nt1Var.T, new wa((byte) 21));
        z77 z77Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.H0.T.size();
            nt1Var2 = this.H0;
            if (i10 >= size4) {
                break;
            }
            z77 z77Var8 = (z77) nt1Var2.T.get(i10);
            if (this.zb && z77Var8 != null && i10 == 0) {
                gb(i10, z77Var8);
                i10++;
            }
            if (!this.zb && z77Var7 != null && z77Var8.X != z77Var7.X) {
                gb(i10, z77Var7);
                i10++;
            }
            bm6 bm6Var5 = this.Zb;
            int i11 = z77Var8.X;
            ArrayList arrayList6 = (ArrayList) bm6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = zo6.s(this.Zb, i11);
            }
            arrayList6.add(z77Var8);
            if (this.zb && z77Var7 != null && i11 != z77Var7.X) {
                gb(i10, z77Var8);
                i10++;
            }
            if (!this.zb && i10 >= this.H0.T.size() - 1) {
                gb(this.H0.T.size(), z77Var8);
                i10++;
            }
            i10++;
            z77Var7 = z77Var8;
        }
        nt1Var2.S = cw6.e0(this.currentAccount).a2();
        if (z) {
            this.H0.O();
            this.H0.J(true);
            if (this.H0.R ? getMediaDataController().P0 == 0 || !this.H0.T.isEmpty() : !this.d7 || !arrayList.isEmpty() || this.H0.x >= 0) {
                z2 = false;
            }
            Jc(z2);
            if (this.E0 != null) {
                b6(false);
                if (this.H0.R ? getMediaDataController().P0 != 0 || !this.H0.T.isEmpty() : this.d7 || !arrayList.isEmpty() || this.H0.x >= 0) {
                    this.j1.setVisibility(8);
                    this.E0.setEmptyView(null);
                    return;
                }
                this.E0.setEmptyView(this.j1);
                jr1 jr1Var = this.E0;
                jr1Var.R0(jr1Var.E1());
            }
        }
    }

    public final void n5() {
        z77 z77Var;
        if (!this.W4 && (z77Var = this.i8) != null) {
            if (this.R6.indexOf(z77Var) >= 0) {
                this.X4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.V4 != null) {
        } else {
            om1 om1Var = new om1(this, (byte) 14);
            this.V4 = om1Var;
            pm.h3(om1Var);
        }
    }

    public final void n6() {
        int i;
        if (this.k2 == null && getParentActivity() != null) {
            if (this.Q2 == null) {
                i6();
            }
            z7f z7fVar = new z7f(getParentActivity(), this, this.currentAccount, a(), O4(), getResourceProvider());
            this.k2 = z7fVar;
            z7fVar.V = new tp1(this, (byte) 4);
            z7fVar.setSideMenuBackgroundDrawable(this.P.c(z7fVar, u3h.p(this.Na), false));
            z7f z7fVar2 = this.k2;
            z7fVar2.setTopMenuBackgroundDrawable(this.P.c(z7fVar2, u3h.p(this.Na), false));
            this.k2.setCurrentTopic(b());
            this.k2.setOnNewTopicSelected(new tp1(this, (byte) 5));
            this.k2.setOnTopicSelected(new im1(this, (byte) 3));
            this.k2.setOnDialogSelected(new im1(this, (byte) 4));
            int indexOfChild = this.q1.indexOfChild(this.d0);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.q1.addView(this.k2, i, g2i.f(-1.0f, -1, 51, 0, -pm.M(5.0f), 0, 0));
            this.k2.m();
            Yd();
            qr1 qr1Var = this.b2;
            if (qr1Var != null) {
                qr1Var.bringToFront();
            }
        }
    }

    public final int n7() {
        if (this.k4 == 5) {
            return (int) this.w4;
        }
        return 0;
    }

    public final boolean n8() {
        int i = this.k4;
        if (((i == 0 && this.w4 == 0) || i == 3) && this.q6 == getUserConfig().e() && !m8()) {
            return true;
        }
        return false;
    }

    public final void n9(long j, boolean z, boolean z2) {
        if (!pm.G1(getParentActivity())) {
            return;
        }
        sqe.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void na(z77 z77Var) {
        e eVar;
        wu1 wu1Var;
        fo5 fo5Var = this.parentLayout;
        if (fo5Var == null) {
            return;
        }
        long j = z77Var.k.action.channel_id;
        if (fo5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        fo5 fo5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof wu1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = fo5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) fo5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof wu1) {
                    ((ActionBarLayout) fo5Var2).b(indexOf, new wu1(dd8.i(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) fo5Var2).b(indexOf, new ProfileActivity(dd8.i(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof u92) {
                    ((ActionBarLayout) fo5Var2).b(indexOf, new u92(dd8.i(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ig2) {
                    if (((ig2) eVar2).h1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) fo5Var2).b(indexOf, new ig2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            wu1Var = this;
        } else {
            wu1Var = this;
            pm.h3(new ic7(wu1Var, eVar, z77Var, fo5Var2, (byte) 27));
        }
        pm.i3(new op0(wu1Var, j, (byte) 1), 1000L);
    }

    public final void nb(z77 z77Var) {
        ArrayList arrayList = this.R6;
        int indexOf = arrayList.indexOf(z77Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            nt1 nt1Var = this.H0;
            if (nt1Var != null && !nt1Var.R) {
                nt1Var.K(nt1Var.N + indexOf, true);
            }
        }
    }

    public final void nc(boolean z, boolean z2) {
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        View view;
        int i3;
        if (this.N0 != null && h8()) {
            iqb iqbVar = this.e;
            if (!iqbVar.in_news && gd2.r0(iqbVar)) {
                i3 = ave.Bi;
            } else {
                i3 = ave.xi;
            }
            this.O0 = i3;
            this.N0.setProgressColor(getThemedColor(i3));
        }
        Object tag = this.N0.getTag();
        if (z) {
            if (tag != null) {
                return;
            }
        } else if (tag == null) {
            return;
        }
        AnimatorSet animatorSet = this.a1;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.a1 = null;
        }
        RadialProgressView radialProgressView = this.N0;
        if (z) {
            num = 1;
        }
        radialProgressView.setTag(num);
        int i4 = 0;
        float f8 = 0.1f;
        if (z2) {
            this.a1 = new AnimatorSet();
            if (z) {
                this.N0.setVisibility(0);
                AnimatorSet animatorSet2 = this.a1;
                bs1 bs1Var = this.I0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bs1Var, property, 0.1f);
                bs1 bs1Var2 = this.I0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bs1Var2, property2, 0.1f);
                bs1 bs1Var3 = this.I0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(bs1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.N0, property, 1.0f), ObjectAnimator.ofFloat(this.N0, property2, 1.0f), ObjectAnimator.ofFloat(this.N0, property3, 1.0f));
                this.a1.setStartDelay(200L);
            } else {
                if (this.J0) {
                    view = this.K0;
                } else {
                    view = this.I0;
                }
                view.setVisibility(0);
                AnimatorSet animatorSet3 = this.a1;
                RadialProgressView radialProgressView2 = this.N0;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(radialProgressView2, property4, 0.1f);
                RadialProgressView radialProgressView3 = this.N0;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(radialProgressView3, property5, 0.1f);
                RadialProgressView radialProgressView4 = this.N0;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(radialProgressView4, property6, 0.0f), ObjectAnimator.ofFloat(view, property4, 1.0f), ObjectAnimator.ofFloat(view, property5, 1.0f), ObjectAnimator.ofFloat(view, property6, 1.0f));
            }
            this.a1.addListener(new a8(this, z, (byte) 13));
            this.a1.setDuration(150L);
            this.a1.start();
            return;
        }
        RadialProgressView radialProgressView5 = this.N0;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        radialProgressView5.setVisibility(i);
        RadialProgressView radialProgressView6 = this.N0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.1f;
        }
        radialProgressView6.setScaleX(f);
        RadialProgressView radialProgressView7 = this.N0;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.1f;
        }
        radialProgressView7.setScaleY(f2);
        this.N0.setAlpha(1.0f);
        bs1 bs1Var4 = this.I0;
        if (!z && !this.J0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        bs1Var4.setVisibility(i2);
        aa6 aa6Var = this.K0;
        if (z || !this.J0) {
            i4 = 4;
        }
        aa6Var.setVisibility(i4);
        bs1 bs1Var5 = this.I0;
        if (!z && !this.J0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        bs1Var5.setScaleX(f3);
        aa6 aa6Var2 = this.K0;
        if (!z && this.J0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        aa6Var2.setScaleX(f4);
        bs1 bs1Var6 = this.I0;
        if (!z && !this.J0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        bs1Var6.setScaleY(f5);
        aa6 aa6Var3 = this.K0;
        if (!z && this.J0) {
            f8 = 1.0f;
        }
        aa6Var3.setScaleY(f8);
        bs1 bs1Var7 = this.I0;
        if (!z && !this.J0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        bs1Var7.setAlpha(f6);
        aa6 aa6Var4 = this.K0;
        if (!z && this.J0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        aa6Var4.setAlpha(f7);
    }

    public final void nd() {
        float u7 = u7(this.q3.getY()) - this.E0.getY();
        int backgroundSizeY = this.q1.getBackgroundSizeY();
        pr1 pr1Var = this.q3;
        float translationX = pr1Var.getTranslationX();
        if (pr1Var.U && pr1Var.R == u7 && pr1Var.S == translationX && pr1Var.T == backgroundSizeY) {
            return;
        }
        pr1 pr1Var2 = this.q3;
        pr1Var2.e0(u7, pr1Var2.getTranslationX(), 0.0f, backgroundSizeY);
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.k4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof wu1) && ((wu1) eVar).g8()) {
                return false;
            }
        }
        if (this.e7 && !this.Lb) {
            return true;
        }
        return false;
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        N6(((gba) arrayList.get(0)).d, ((gba) arrayList.get(0)).i);
        hba.W(getAccountInstance(), arrayList, this.q6, this.K5, this.q4, null, this.I5, true, false, this.M5, null, z, i, 0, ((gba) arrayList.get(0)).t, null, h7(), 0L, false, j, t7(), this.D5, null, false);
        K4();
        if (i != 0) {
            int i2 = this.l4;
            if (i2 == -1) {
                this.l4 = 0;
                i2 = 0;
            }
            this.l4 = arrayList.size() + i2;
            Hd(true);
        }
    }

    public final void o5(boolean z) {
        if (this.K5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.R6;
                if (i < arrayList.size()) {
                    z77 z77Var = (z77) arrayList.get(i);
                    if (z77Var != null && z77Var.j1() == this.K5.j1() && z77.E0(z77Var.k) == z77.E0(this.K5.k)) {
                        this.K5 = z77Var;
                        nu1 nu1Var = this.I5;
                        if (nu1Var != null) {
                            nu1Var.a(z77Var);
                        }
                        if (z) {
                            d87 d87Var = this.C5;
                            if (d87Var != null) {
                                z77 z77Var2 = this.K5;
                                u77 u77Var = this.G5;
                                if (u77Var == null) {
                                    u77Var = d7(z77Var2.h1());
                                }
                                d87Var.f(z77Var2, u77Var, this.q6, this.I5);
                            }
                            L6();
                            return;
                        }
                        return;
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void o6() {
        if (this.R3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Na);
            this.R3 = undoView;
            undoView.setAdditionalTranslationY(pm.M(51.0f));
            this.q1.addView(this.R3, g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final long o7() {
        if (this.k4 == 3) {
            return this.w4;
        }
        return 0L;
    }

    public final boolean o8() {
        z7f z7fVar = this.k2;
        if (z7fVar != null && z7fVar.a0 && z7fVar.a.f) {
            return true;
        }
        return false;
    }

    public final void o9() {
        b6(false);
        boolean z = this.fragmentBeginToShow;
        jr1 jr1Var = this.E0;
        if (!z) {
            jr1Var.a2 = false;
            jr1Var.b2 = false;
            jr1Var.setEmptyView(this.j1);
            jr1 jr1Var2 = this.E0;
            jr1Var2.a2 = true;
            jr1Var2.b2 = true;
            return;
        }
        jr1Var.setEmptyView(this.j1);
    }

    public final void oa(boolean z) {
        int i;
        if (this.E0 != null) {
            ArrayList arrayList = this.R6;
            if (!arrayList.isEmpty() && !this.fb.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((z77) arrayList.get(i)).E4()) {
                        i++;
                    }
                } else {
                    i = 0;
                }
                this.G0.g1(i, 0);
                this.E0.I0();
            }
        }
    }

    public final void ob() {
        if (this.o8 == null && this.p8 == null && this.q8 == null) {
            i00 i00Var = this.t8;
            if (i00Var != null) {
                pm.r(i00Var);
                this.t8 = null;
            }
            this.k8 = Integer.MAX_VALUE;
            this.m8 = false;
            this.n8 = 0L;
            this.o8 = null;
            this.p8 = null;
            this.q8 = null;
        }
    }

    public final void oc(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = rf6.M0(2131752656, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131752657, null);
        alertDialog$Builder.j(rf6.M0(2131751329, null), new eg(runnable, (byte) 5));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, getResourceProvider());
        }
    }

    public final void od() {
        int i;
        or1 or1Var = this.r3;
        if (or1Var == null) {
            return;
        }
        or1Var.setTranslationX(x7() / 2.0f);
        this.r3.setTranslationY((((this.E0.getTranslationY() + this.Y9) + this.ia) - pm.M(4.0f)) + pm.M(28.0f));
        float i2 = Utilities.i(pm.B1(this.ia, -this.r3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.r3.setAlpha(this.B3 * i2);
        or1 or1Var2 = this.r3;
        if (this.B3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        or1Var2.setVisibility(i);
        float V1 = pm.V1(0.5f, 1.0f, i2);
        this.r3.setScaleX(V1);
        this.r3.setScaleY(V1);
    }

    @Override
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        S7();
        if (!getMessagesController().R3() && getMessagesController().M3 <= 0 && getMessagesController().g4 < 2 && !getUserConfig().p() && (arrayList = this.R6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                z77 z77Var = (z77) arrayList.get(i);
                if (z77Var != null && !z77Var.c4() && ((z77.f5(z77Var.k) || z77Var.u4()) && !z77Var.T4() && (z77Var.k.media_unread || gd2.V(this.e)))) {
                    k9f.z(z77Var, false);
                }
            }
        }
        this.Y3 = false;
        T7();
        ArrayList arrayList2 = k9f.S;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        t11 t11Var = this.Kc;
        if (t11Var != null) {
            t11Var.a(false);
            this.Kc = null;
        }
        this.X3.g();
        super.onBecomeFullyHidden();
    }

    @Override
    public void onBecomeFullyVisible() {
        this.Y3 = true;
        super.onBecomeFullyVisible();
        if (this.U) {
            showDialog(this.T);
        }
        if (this.ic) {
            xr1 xr1Var = this.e0;
            if (xr1Var != null) {
                xr1Var.w1();
                xr1 xr1Var2 = this.e0;
                xr1Var2.X0 = false;
                ny1 ny1Var = xr1Var2.Y0;
                if (ny1Var != null) {
                    ny1Var.s(false);
                }
            }
            this.ic = false;
        }
        if (this.O1 != null) {
            pm.i3(new tp1(this, (byte) 1), 600L);
        }
        if (this.M4 && !this.N4) {
            this.N4 = true;
            c41 I = j41.b0(this).I(2131623993, rf6.M0(2131743010, null), rf6.M0(2131743012, null));
            I.j = 5000;
            I.w = new tp1(this, (byte) 2);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        ie2 ie2Var = this.Ha;
        if (ie2Var != null && ie2Var.d()) {
            this.Ha.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        z77 z77Var;
        long j;
        long j2;
        long j3;
        fr1 fr1Var = this.t1;
        if (fr1Var != null) {
            ViewTreeObserver viewTreeObserver = fr1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new cq1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        T5(true);
        if (!pm.S1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.B0() || !PhotoViewer.q0().W0()) && (z77Var = MediaController.x().y0) != null && z77.Z4(z77Var.k)) {
                    PhotoViewer.q0().U1(null, this, this.Na);
                    getFileLoader().f0(z77Var.I0(), false);
                    MediaController.x().l(true, true, false, true);
                    PhotoViewer q0 = PhotoViewer.q0();
                    if (z77Var.D != 0) {
                        j = this.q6;
                        j2 = this.i7;
                        j3 = b();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (q0.n1(z77Var, null, null, null, null, null, null, 0, this.pb, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.q0().n4 = this;
                    }
                    P7(false);
                    MediaController.x().z0 = null;
                }
            } else if (PhotoViewer.B0() && PhotoViewer.q0().p2) {
                PhotoViewer q02 = PhotoViewer.q0();
                if (q02.J2.c0()) {
                    if (q02.c3) {
                        q02.J2.r0(false);
                    }
                    MediaController x = MediaController.x();
                    bof bofVar = q02.J2;
                    z77 z77Var2 = q02.V4;
                    if (bofVar != null && z77Var2 != null) {
                        int i = z77Var2.K1;
                        le4.I(i).f0(z77Var2.I0(), true);
                        x.J0 = false;
                        x.m();
                        x.I0 = bofVar;
                        x.y0 = z77Var2;
                        int i2 = x.q0 + 1;
                        x.q0 = i2;
                        bofVar.N = new tr6(x, i2, z77Var2, (byte) 0);
                        x.T0 = false;
                        TextureView textureView = x.K0;
                        if (textureView != null) {
                            bofVar.z0(textureView);
                        }
                        x.d(z77Var2);
                        x.l0();
                        x.k0 = false;
                        z77 z77Var3 = x.y0;
                        x.y0 = z77Var2;
                        if (!oia.k(true)) {
                            x.v0(x.s);
                        }
                        x.u0(x.y0);
                        ws7.f(i).k(ws7.j2, z77Var2, z77Var3);
                    }
                    q02.J2 = null;
                }
                PhotoViewer.q0().A(false, true);
            }
        }
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        ValueAnimator ofFloat;
        int measuredHeight;
        int measuredHeight2;
        int measuredHeight3;
        int measuredHeight4;
        xp1 xp1Var = this.Fa;
        float f = 0.0f;
        if (z && this.Aa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof wu1) {
                this.W4 = true;
                wu1 wu1Var = (wu1) eVar;
                wu1Var.Ca = this;
                this.fragmentView.setAlpha(0.0f);
                this.q1.setSkipBackgroundDrawing(true);
                this.t1.setTranslationY(pm.M(8.0f));
                this.t1.getAvatarImageView().setAlpha(0.0f);
                this.t1.getAvatarImageView().setTranslationY(-pm.M(8.0f));
                this.Ba = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                xr1 xr1Var = this.e0;
                if (xr1Var != null) {
                    xr1Var.measure(View.MeasureSpec.makeMeasureSpec(pm.q.x, 1073741824), -2146483649);
                }
                xq1 xq1Var = this.X;
                if (xq1Var != null) {
                    xq1Var.measure(View.MeasureSpec.makeMeasureSpec(pm.q.x, 1073741824), -2146483649);
                }
                xr1 xr1Var2 = this.e0;
                if (xr1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = xr1Var2.getMeasuredHeight();
                }
                xq1 xq1Var2 = this.X;
                if (xq1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = xq1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                xr1 xr1Var3 = wu1Var.e0;
                if (xr1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = xr1Var3.getMeasuredHeight();
                }
                xq1 xq1Var3 = this.X;
                if (xq1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = xq1Var3.getMeasuredHeight();
                }
                this.xa = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new tl(this, wu1Var, (byte) 6));
                jd();
                AnimatorSet animatorSet = new AnimatorSet();
                this.Ea = animatorSet;
                animatorSet.addListener(new vq1(this, wu1Var, runnable));
                this.Ea.setDuration(300L);
                this.Ea.setInterpolator(t43.f);
                this.Ea.playTogether(ofFloat2);
                pm.i3(xp1Var, 200L);
                return this.Ea;
            }
        }
        if (this.Sa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof l6f) {
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                eVar2.getFragmentView().getWidth();
                if (!z) {
                    f = 1.0f;
                }
                this.Ua = f;
                ofFloat.addUpdateListener(new vf0(this, (byte) 1));
                this.Ta = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                st1 st1Var = this.q1;
                if (st1Var != null) {
                    st1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Ea = animatorSet2;
                animatorSet2.addListener(new wq1(this, z, runnable));
                this.Ea.setDuration(150L);
                this.Ea.playTogether(ofFloat);
                if (z) {
                    pm.i3(xp1Var, 200L);
                } else {
                    this.Ea.start();
                }
                return this.Ea;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        bf bfVar = this.T;
        if (bfVar != null && dialog == bfVar) {
            getMessagesController().V(0, this.q6, false);
            fo5 fo5Var = this.parentLayout;
            if (fo5Var != null && !fo5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        nla nlaVar;
        pm.r(this.Jb);
        o10 o10Var = this.Bb;
        if (o10Var != null) {
            o10Var.w = null;
            yoa yoaVar = (yoa) o10Var.d;
            if (yoaVar.g(o10Var)) {
                yoaVar.a(false);
            }
        }
        long j = this.q6;
        int[] iArr = k9f.P;
        ArrayList arrayList = new ArrayList(k9f.U.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z77 z77Var = (z77) obj;
            if (z77.E0(z77Var.k) == j) {
                k9f.B(z77Var);
            }
        }
        getMessagesController().K4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        tz1 tz1Var = this.g4;
        if (tz1Var != null) {
            pm.r(tz1Var.f);
            tz1Var.L = false;
            cd4 cd4Var = tz1Var.h;
            cd4Var.e &= cd4Var.d;
            cd4Var.b();
            mo6 mo6Var = tz1Var.J;
            if (mo6Var != null) {
                ((ad4) mo6Var.c).b(false);
                mo6Var.q();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = sc4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            xr1Var.n1();
        }
        fr1 fr1Var = this.t1;
        if (fr1Var != null && (nlaVar = fr1Var.g0) != null) {
            nlaVar.b(fr1Var.K);
        }
        qr1 qr1Var = this.b2;
        if (qr1Var != null && qr1Var.getAdapter() != null) {
            this.b2.getAdapter().P();
        }
        l51 l51Var = this.c2;
        if (l51Var != null) {
            l51Var.d();
        }
        s sVar = this.u3;
        if (sVar != null) {
            sVar.q();
        }
        zw2 e = zw2.e();
        if (e.l == this.Q9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.oa);
        ws7.e().j(this.pa);
        getNotificationCenter().j(this.qa);
        getNotificationCenter().j(this.ra);
        T7();
        tp1 tp1Var = this.i6;
        if (tp1Var != null) {
            pm.r(tp1Var);
            this.i6 = null;
        }
        ws7 notificationCenter = getNotificationCenter();
        js1 js1Var = this.Wa;
        notificationCenter.getClass();
        boolean z2 = n21.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(js1Var)) {
                notificationCenter.o();
            }
            gg7 messagesController = getMessagesController();
            long j2 = this.q6;
            if (this.k4 == 1) {
                z = true;
            } else {
                z = false;
            }
            messagesController.d5(j2, z, false);
            if (this.A4) {
                this.A4 = false;
                getMessagesController().q4(this.q6);
            }
            r7g r7gVar = this.Tb;
            if (r7gVar != null) {
                r7gVar.a();
                this.Tb = null;
            }
            getNotificationCenter().n(this, ws7.s);
            if (this.k4 == 0 && pm.S1()) {
                getNotificationCenter().k(ws7.j0, Long.valueOf(this.q6), Long.valueOf(b()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController x = MediaController.x();
                if (x.J1 == null) {
                    x.J1 = new yw(x, (byte) 9);
                }
                a.d.postDelayed(x.J1, 5000L);
            }
            k44 k44Var = this.X3;
            if (k44Var != null) {
                k44Var.g();
            }
            if (this.f != null) {
                getMessagesController().m1.remove(Long.valueOf(this.f.id));
            }
            pm.C2(getParentActivity(), this.classGuid);
            l51 l51Var2 = this.c2;
            if (l51Var2 != null) {
                l51Var2.B0();
                this.c2 = null;
            }
            pm.P3(getParentActivity());
            if (gd2.T(this.e)) {
                getMessagesController().o5(this.e, this.classGuid, true, null);
                lqb lqbVar = this.y8;
                if (lqbVar != null && lqbVar.linked_chat_id != 0) {
                    getMessagesController().o5(getMessagesController().O0(Long.valueOf(this.y8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            tt1 tt1Var = this.D9;
            if (tt1Var != null) {
                tt1Var.e(false);
            }
            lr1 lr1Var = this.F0;
            if (lr1Var != null) {
                lr1Var.N();
            }
            es1 es1Var = this.fb;
            if (es1Var != null) {
                es1Var.c();
            }
            this.Ka = null;
            fo5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!fe ? 1 : 0);
                fo5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((ye0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            fe = false;
            t11 t11Var = this.Kc;
            if (t11Var != null) {
                t11Var.a(false);
                this.Kc = null;
            }
            sq sqVar = this.Pa;
            wu1 wu1Var = (wu1) sqVar.a;
            ArrayList arrayList2 = (ArrayList) sqVar.f;
            ArrayList arrayList3 = (ArrayList) sqVar.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                wu1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                wu1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            lx8 lx8Var = this.B8;
            if (lx8Var != null) {
                lx8Var.b(true);
                this.B8 = null;
            }
            nya nyaVar = this.Gd;
            if (nyaVar != null) {
                nyaVar.setMessageCell(null);
                pm.F2(this.Gd);
                this.Gd = null;
                return;
            }
            return;
        }
        tk4.h("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.sc = true;
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null && z77.Z4(z77Var.k)) {
            MediaController.x().k(true, true);
        } else {
            MediaController.x().o0(this.U8, null, null, false);
        }
        nya nyaVar = this.Gd;
        if (nyaVar != null) {
            nyaVar.setMessageCell(null);
            pm.F2(this.Gd);
            this.Gd = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        l51 l51Var;
        l51 l51Var2;
        boolean z;
        boolean z2;
        boolean z3;
        s12 s12Var;
        xr1 xr1Var = this.e0;
        boolean z4 = false;
        if (xr1Var != null && i == 2 && xr1Var.b4 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                hba.B(xr1Var.U).n0(xr1Var.a4, xr1Var.b4);
            }
            xr1Var.b4 = null;
            xr1Var.a4 = null;
        }
        qr1 qr1Var = this.b2;
        if (qr1Var != null && qr1Var.getAdapter() != null) {
            d57 adapter = this.b2.getAdapter();
            if (i == 2) {
                s8d s8dVar = adapter.A0;
                if (s8dVar != null && s8dVar.bot_inline_geo) {
                    if (iArr.length > 0 && iArr[0] == 0) {
                        adapter.M0.q();
                    } else {
                        adapter.Q();
                    }
                }
            } else {
                adapter.getClass();
            }
        }
        if (i == 4) {
            l51 l51Var3 = this.c2;
            if (l51Var3 != null) {
                l51Var3.s1.o0();
            }
            we2 we2Var = this.Ka;
            if (we2Var != null && (s12Var = we2Var.Q1) != null) {
                s12Var.s1.o0();
            }
        } else if ((i == 5 || i == 30) && (l51Var = this.c2) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                l51Var.K0();
            }
        } else if ((i == 17 || i == 18) && (l51Var2 = this.c2) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = l51Var2.s1;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.k0(z4);
            this.c2.s1.o0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                String M0 = rf6.M0(2131689472, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131746844, null);
                alertDialog$Builder.g(rf6.M0(2131746832, null), new pp1(this, (byte) 4));
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                alertDialog$Builder.o();
            }
        } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            db(0);
        } else if (i == 20 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            db(2);
        } else if (((i != 101 && i != 102) || this.f == null) && (i != 103 || this.e == null)) {
        } else {
            int i2 = 0;
            while (true) {
                if (i2 < iArr.length) {
                    if (iArr[i2] != 0) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (iArr.length > 0 && z) {
                if (i == 103) {
                    pei.l(this.e, null, this.x8, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                s8d s8dVar2 = this.f;
                if (i == 102) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                t8d t8dVar = this.z8;
                if (t8dVar != null && t8dVar.video_calls_available) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                pei.m(s8dVar2, z2, z3, getParentActivity(), getMessagesController().c2(this.f.id), getAccountInstance());
                return;
            }
            pei.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.onResume():void");
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        int themedColor;
        int themedColor2;
        int themedColor3;
        int themedColor4;
        int i2;
        try {
            super.onThemeColorsChanged();
            k45 k45Var = this.N;
            if (k45Var != null) {
                Iterator it = k45Var.w.iterator();
                while (it.hasNext()) {
                    an0 an0Var = ((cn0) it.next()).k0;
                    if (an0Var != null) {
                        an0Var.h = true;
                    }
                }
            }
            k45 k45Var2 = this.O;
            if (k45Var2 != null) {
                Iterator it2 = k45Var2.w.iterator();
                while (it2.hasNext()) {
                    an0 an0Var2 = ((cn0) it2.next()).k0;
                    if (an0Var2 != null) {
                        an0Var2.h = true;
                    }
                }
            }
            Paint paint = this.f9;
            if (paint != null) {
                paint.setColor(getThemedColor(ave.m8));
            }
            RadialProgressView radialProgressView = this.w0;
            if (radialProgressView != null) {
                if (oia.B0) {
                    i2 = ave.Ea;
                } else {
                    i2 = ave.Tc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            as1 as1Var = this.h1;
            if (as1Var != null) {
                as1Var.setAccentColor(getThemedColor(ave.xi));
            }
            ky0 ky0Var = this.M0;
            if (ky0Var != null && ky0Var.getBackground() != null && ((themedColor4 = getThemedColor(ave.xi)) != this.P0 || this.hc != ave.I.o())) {
                this.P0 = themedColor4;
                this.hc = ave.I.o();
                Drawable background = this.M0.getBackground();
                ave.G1(background, themedColor4, false);
                ave.G1(background, sue.b(themedColor4), true);
            }
            Ib();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        Set<r7> set = this.Z0;
        Set<r7> set2 = this.Y0;
        try {
            RadialProgressView radialProgressView2 = this.N0;
            if (radialProgressView2 != null) {
                radialProgressView2.setProgressColor(getThemedColor(this.O0));
            }
            NumberTextView numberTextView = this.Y2;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(ave.Qe));
            }
            RadialProgressView radialProgressView3 = this.d3;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(ave.Pe));
            }
            aa6 aa6Var = this.m2;
            if (aa6Var != null && this.W0) {
                aa6Var.setEmojiColor(getThemedColor(ave.Re));
            }
            if (this.T0 != null && (themedColor3 = getThemedColor(ave.s6)) != this.Q0) {
                this.Q0 = themedColor3;
                this.T0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.U0 != null && (themedColor2 = getThemedColor(ave.xi)) != this.R0) {
                this.R0 = themedColor2;
                this.U0.setTint(themedColor2);
            }
            if (this.V0 != null && (themedColor = getThemedColor(ave.B6)) != this.S0) {
                this.S0 = themedColor;
                this.V0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            hm8 hm8Var = this.Wd;
            if (hm8Var != null && (i = this.X0) >= 0) {
                hm8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(ave.j7);
                for (r7 r7Var : set2) {
                    if (r7Var != null) {
                        r7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int v0 = ave.v0(null, ave.j7, false);
                for (r7 r7Var2 : set) {
                    if (r7Var2 != null) {
                        r7Var2.a(v0, v0);
                    }
                }
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        jv1 jv1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = ws7.r;
        int i2 = ws7.L2;
        int i3 = ws7.I0;
        int i4 = ws7.s;
        if (z) {
            if (!this.l6) {
                this.l6 = true;
                xd();
            }
            iArr = this.oa == 0 ? new int[]{i, i4, i3, i2, ws7.C} : new int[]{i, i4, i3, i2};
            this.k6 = false;
            if (!z2) {
                this.m6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = iif.D(this.f) ? new int[]{i, i4, i3, i2, ws7.X} : null;
            xr1 xr1Var = this.e0;
            if (xr1Var != null && (jv1Var = xr1Var.K2) != null) {
                pm.r(jv1Var);
                xr1Var.K2 = null;
            }
        }
        w5();
        this.oa = getNotificationCenter().p(iArr, this.oa, true);
    }

    @Override
    public final boolean p() {
        return this.X9;
    }

    public final void p5() {
        as1 as1Var;
        xq1 xq1Var;
        xq1 xq1Var2;
        xr1 xr1Var = this.e0;
        if (xr1Var != null && xr1Var.r4) {
            MediaController.x().R = false;
            return;
        }
        iqb iqbVar = this.e;
        if (iqbVar != null && !gd2.v(iqbVar)) {
            MediaController.x().R = false;
        } else if (!a.x && (((as1Var = this.h1) == null || as1Var.getVisibility() != 0) && (((xq1Var = this.X) == null || xq1Var.getVisibility() != 0) && ((xq1Var2 = this.k3) == null || xq1Var2.getVisibility() != 0)))) {
            MediaController.x().R = true;
        } else {
            MediaController.x().R = false;
        }
    }

    public final ArrayList p6(z77 z77Var, boolean z) {
        ArrayList t = zo6.t(z77Var);
        int j1 = z77Var.j1();
        z77Var.D0();
        if (j1 != 0) {
            ArrayList arrayList = this.R6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                z77 z77Var2 = (z77) arrayList.get(size);
                if ((z77.E0(z77Var2.k) != this.i7 || z77.E0(z77Var.k) == this.i7) && (((this.h == null && z77Var2.j1() > j1) || (this.h != null && z77Var2.j1() < j1)) && ((z77.f5(z77Var2.k) || z77Var2.u4()) && !z77Var2.g5() && !z77Var2.t4() && (!z || (z77Var2.k.media_unread && !z77Var2.b4()))))) {
                    t.add(z77Var2);
                }
            }
        }
        return t;
    }

    public final int p7(int i) {
        return (int) os2.C((((this.E0.getMeasuredHeight() - this.kb) - this.Y9) - this.w.e()) - pm.M(53.0f), i, 2.0f, -pm.M(2.0f));
    }

    public final boolean p8() {
        z7f z7fVar = this.k2;
        if (z7fVar != null) {
            return z7fVar.c;
        }
        if (gd2.c0(this.e) && O4()) {
            return true;
        }
        return false;
    }

    public final void p9() {
        long j;
        Integer valueOf = Integer.valueOf(this.s6);
        ArrayList arrayList = this.E6;
        arrayList.add(valueOf);
        if (this.k4 == 7) {
            qi5 a = qi5.a(this.currentAccount);
            String str = this.N3;
            int i = this.classGuid;
            int i2 = this.h4;
            int i3 = this.s6;
            this.s6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.U7 != 0) {
            gg7 messagesController = getMessagesController();
            long j2 = this.q6;
            long j3 = this.i7;
            int i4 = this.U7;
            int i5 = this.classGuid;
            int i6 = this.k4;
            long j4 = this.w4;
            int i7 = this.G4;
            int i8 = this.s6;
            this.s6 = i8 + 1;
            messagesController.j3(j2, j3, false, 30, 0, i4, true, 0, i5, 4, i6, j4, i7, i8, this.B4);
        } else if (this.R7 != 0 && (!u8() || this.R7 == this.k8 || this.B4)) {
            this.V7 = this.R7;
            int i9 = this.G7;
            if (i9 != 0) {
                this.i7 = i9;
                gg7 messagesController2 = getMessagesController();
                long j5 = this.i7;
                boolean z = this.E7;
                byte b = this.D7;
                int i10 = this.R7;
                int i11 = this.classGuid;
                int i12 = this.k4;
                long j6 = this.w4;
                int i13 = this.G4;
                int i14 = this.s6;
                this.s6 = i14 + 1;
                messagesController2.j3(j5, 0L, z, b, i10, 0, true, 0, i11, 3, i12, j6, i13, i14, this.B4);
            } else {
                gg7 messagesController3 = getMessagesController();
                long j7 = this.q6;
                long j8 = this.i7;
                boolean z2 = this.E7;
                byte b2 = this.D7;
                int i15 = this.R7;
                int i16 = this.classGuid;
                int i17 = this.k4;
                long j9 = this.w4;
                int i18 = this.G4;
                int i19 = this.s6;
                this.s6 = i19 + 1;
                messagesController3.j3(j7, j8, z2, b2, i15, 0, true, 0, i16, 3, i17, j9, i18, i19, this.B4);
            }
        } else if (this.F7) {
            this.s6++;
        } else {
            gg7 messagesController4 = getMessagesController();
            long j10 = this.q6;
            long j11 = this.i7;
            boolean z3 = this.E7;
            byte b3 = this.D7;
            int i20 = this.R7;
            int i21 = this.classGuid;
            int i22 = this.k4;
            long j12 = this.w4;
            int i23 = this.G4;
            int i24 = this.s6;
            this.s6 = i24 + 1;
            messagesController4.j3(j10, j11, z3, b3, i20, 0, true, 0, i21, 2, i22, j12, i23, i24, this.B4);
        }
        int i25 = this.k4;
        if (i25 == 0 || (i25 == 3 && o7() == getUserConfig().e())) {
            if (u8() && !this.B4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.s6));
            gg7 messagesController5 = getMessagesController();
            long j13 = this.q6;
            long j14 = this.i7;
            int i26 = this.classGuid;
            if (this.k4 == 3) {
                j = 0;
            } else {
                j = this.w4;
            }
            long j15 = j;
            int i27 = this.G4;
            int i28 = this.s6;
            this.s6 = i28 + 1;
            messagesController5.j3(j13, j14, false, 1, 0, 0, true, 0, i26, 2, 1, j15, i27, i28, this.B4);
        }
    }

    public final boolean pa() {
        xr1 xr1Var = this.e0;
        boolean z = xr1Var.r3;
        if (z) {
            xr1Var.o2();
            this.W3 = true;
        }
        pm.l3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void pb(boolean z) {
        z77 z77Var = this.i8;
        if (z77Var != null) {
            if (z) {
                boolean[] zArr = this.b7;
                zArr[1] = true;
                zArr[0] = true;
                this.g8 = 0;
                this.h7 = 0;
            }
            this.c8 = 0;
            this.d8 = false;
            mb(z77Var);
            this.i8 = null;
        }
    }

    public final void pc(int i) {
        int i2;
        int i3;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            dd8.n(textPaint, pm.M(15.0f));
            SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, pm.M(120.0f), TextUtils.TruncateAt.END)));
            if (i == 2131752395) {
                i2 = 2131623980;
            } else if (i == 2131752199) {
                i2 = 2131623984;
            } else if (i == 2131752347) {
                i2 = 2131624070;
            } else if (i == 2131752269) {
                i2 = 2131624076;
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                j41 b0 = j41.b0(this);
                b0.getClass();
                fj8 fj8Var = new fj8(b0.X(), b0.c, null, X2);
                fj8Var.c.f(i2, 24, 24, null);
                c41 b = b0.b(fj8Var, 1780);
                b.l = true;
                h31 h31Var = b.e;
                h31Var.pillStyle = true;
                h31Var.f();
                b.a = 1313167187;
                this.Cb = b;
                b.j();
                return;
            }
            if (i == 2131752238) {
                i3 = 2131232474;
            } else if (i == 2131752458) {
                i3 = 2131232460;
            } else {
                i3 = 2131232463;
            }
            Drawable mutate = getParentActivity().getResources().getDrawable(i3).mutate();
            j41 b02 = j41.b0(this);
            b02.getClass();
            c41 b2 = b02.b(new fj8(b02.X(), b02.c, mutate, X2), 1780);
            h31 h31Var2 = b2.e;
            b2.l = true;
            h31Var2.pillStyle = true;
            h31Var2.f();
            b2.a = 1313167187;
            if (h31Var2 instanceof fj8) {
                fj8 fj8Var2 = (fj8) h31Var2;
                fj8Var2.x = true;
                fj8Var2.a.setPadding(pm.M(14.0f), 0, pm.M(16.0f), 0);
                ((LinearLayout.LayoutParams) fj8Var2.b.getLayoutParams()).leftMargin = pm.M(10.0f);
                fj8Var2.requestLayout();
            }
            this.Cb = b2;
            b2.j();
        }
    }

    public final void pd() {
        boolean z;
        int i;
        int indexOf;
        nnb nnbVar;
        t8d t8dVar;
        if (a() != getUserConfig().e() && (t8dVar = this.z8) != null && t8dVar.business_intro != null && ((!t8dVar.contact_require_premium || getUserConfig().p()) && this.z8.send_paid_messages_stars <= 0)) {
            z = true;
        } else {
            z = false;
        }
        if (this.k1 != null) {
            if (z && this.m1 == null) {
                wl1 wl1Var = new wl1(getResourceProvider(), getParentActivity(), false);
                this.m1 = wl1Var;
                this.p1.d(wl1Var, this.q1, new xl1(this, (byte) 11), false);
                u8i.b(this.m1, 0.02f, 1.2f);
                this.m1.setOnClickListener(new em1(this, (byte) 14));
            }
            wl1 wl1Var2 = this.m1;
            if (wl1Var2 != null) {
                if (!z) {
                    wl1Var2.setVisibility(8);
                    return;
                }
                wl1Var2.setVisibility(0);
                t8d t8dVar2 = this.z8;
                if (t8dVar2 != null && (nnbVar = t8dVar2.business_intro) != null && TextUtils.isEmpty(nnbVar.title) && TextUtils.isEmpty(this.z8.business_intro.title)) {
                    i = 2131749143;
                } else {
                    i = 2131749144;
                }
                String a0 = rf6.a0(null, null, i, iif.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    hx8 hx8Var = new hx8(a0.substring(indexOf2, indexOf));
                    if (hx8Var.c != -1) {
                        hx8Var.c = -1;
                        hx8Var.invalidateSelf();
                    }
                    hx8Var.a(503316480);
                    hx8Var.setBounds(0, 0, hx8Var.getIntrinsicWidth(), pm.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(hx8Var), indexOf2, indexOf, 33);
                }
                this.m1.setCustomText(spannableStringBuilder);
                this.m1.setOverrideTextMaxWidth(wj5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.m1.getParent() != null && (!z || this.m1.getParent() != this.k1)) {
                    ((ViewGroup) this.m1.getParent()).removeView(this.m1);
                }
                if (z) {
                    ViewParent parent = this.m1.getParent();
                    LinearLayout linearLayout = this.k1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.m1, g2i.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    public final boolean q5(boolean z, boolean z2) {
        xr1 xr1Var = this.e0;
        if (xr1Var == null || !xr1Var.c1()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
            boolean z3 = this.e0.g1;
            bf bfVar = alertDialog$Builder.a;
            if (z3) {
                bfVar.V = rf6.M0(2131751318, null);
                bfVar.X = rf6.M0(2131751319, null);
            } else {
                bfVar.V = rf6.M0(2131751315, null);
                bfVar.X = rf6.M0(2131751316, null);
            }
            alertDialog$Builder.j(rf6.M0(2131751317, null), new y51(this, z2, (byte) 2));
            alertDialog$Builder.g(rf6.M0(2131751694, null), null);
            showDialog(bfVar);
            return true;
        }
        return true;
    }

    public final void q6(final int i, final int i2, final boolean z) {
        this.H0.Q.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.R6;
            if (i3 >= arrayList.size()) {
                break;
            }
            z77 z77Var = (z77) arrayList.get(i3);
            int i4 = z77Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.H0.Q.add(z77Var);
            }
            i3++;
        }
        jr1 jr1Var = this.E0;
        if (jr1Var != null) {
            jr1Var.setEmptyView(null);
        }
        if (this.H0.Q.isEmpty()) {
            Jc(true);
        }
        nt1 nt1Var = this.H0;
        nt1Var.P = true;
        nt1Var.J(true);
        o6();
        UndoView undoView = this.R3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.q6, 81, new Runnable() {
            @Override
            public final void run() {
                long j;
                wu1 wu1Var = wu1.this;
                gg7 messagesController = wu1Var.getMessagesController();
                long j2 = wu1Var.q6;
                if (gd2.T(wu1Var.e)) {
                    j = wu1Var.q6;
                } else {
                    j = 0;
                }
                messagesController.b0(j2, j, i, i2, z, new zn1(wu1Var, (byte) 25));
            }
        }, new zn1(this, (byte) 22));
    }

    public final int q7(z77 z77Var) {
        return p7(f7(z77Var, !TextUtils.isEmpty(this.o8))) - Bb(z77Var);
    }

    public final boolean q8() {
        if (this.q0 != null && v8()) {
            return true;
        }
        return false;
    }

    public final void q9(View view, boolean[] zArr, o8 o8Var, View view2) {
        int i;
        int i2;
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets != null) {
            i = rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        } else {
            i = 0;
        }
        if (i > 0 && !zArr[0] && o8Var == this.p9 && o8Var.isShowing() && view2.isLaidOut()) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int height = (view2.getHeight() + iArr[1]) - (view.getHeight() - i);
            int i3 = pm.m;
            int i4 = this.s9;
            if (height > 0) {
                i2 = pm.M(8.0f) + height;
            } else {
                i2 = 0;
            }
            int max = Math.max(i3, i4 - i2);
            if (max != this.s9) {
                zArr[0] = true;
                int i5 = this.r9;
                this.s9 = max;
                o8Var.update(i5, max, -1, -1);
            }
        }
    }

    public final void qb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.qb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void qc() {
        iqb iqbVar = this.e;
        if (iqbVar != null) {
            boolean n0 = gd2.n0(iqbVar);
            iqb iqbVar2 = this.e;
            if (n0) {
                if (gd2.N(iqbVar2)) {
                    zf5 zf5Var = new zf5(a());
                    zf5Var.p0 = this;
                    presentFragment(zf5Var);
                    return;
                }
                return;
            } else if (gd2.w(1, iqbVar2)) {
                ti1 ti1Var = new ti1(a());
                ti1Var.p0 = this;
                presentFragment(ti1Var);
                return;
            } else {
                return;
            }
        }
        this.Ka = new we2(this, this.Na);
        this.E0.setOnInterceptTouchListener(new jn0((byte) 25));
        Ub(this.q1, false);
        showDialog(this.Ka, new bm1(this, (byte) 1));
    }

    public final void qd() {
        boolean z;
        int i;
        iqb iqbVar;
        iqb iqbVar2;
        String a0;
        if (this.l1 == null) {
            return;
        }
        String str = null;
        if (gd2.p0(this.e)) {
            if (this.e != null) {
                iqbVar = getMessagesController().y1(this.e.id);
            } else {
                iqbVar = null;
            }
            if (iqbVar != null && (iqbVar2 = this.e) != null && !gd2.A(this.currentAccount, iqbVar2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = iqbVar.id;
                if (i2 > 0) {
                    a0 = rf6.a0(null, null, 2131743762, nth.s(-j2), rf6.E(j, ','));
                } else {
                    a0 = rf6.a0(null, null, 2131743745, nth.s(-j2));
                }
                SpannableStringBuilder V2 = pm.V2(n2b.d1(a0, 1.0f, null));
                if (i2 > 0) {
                    str = rf6.M0(2131748078, null);
                }
                this.l1.b(true, true, V2, str, new View.OnClickListener(this) {
                    public final wu1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        wu1 wu1Var = this.b;
                        switch (b) {
                            case 0:
                                wu1Var.T9(j3);
                                return;
                            default:
                                wu1Var.U9(j3);
                                return;
                        }
                    }
                });
                return;
            }
            this.l1.b(false, false, null, null, null);
        } else if (a() != getUserConfig().e()) {
            t8d t8dVar = this.z8;
            if (t8dVar != null) {
                if (t8dVar.contact_require_premium) {
                    la2 la2Var = this.l1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().R3()) {
                        i = 2131748187;
                    } else {
                        i = 2131748188;
                    }
                    la2Var.b(z2, false, pm.X2(rf6.a0(null, null, i, nth.s(this.q6))), rf6.M0(2131748144, null), new u20((byte) 2));
                    return;
                }
                final long j3 = t8dVar.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    la2 la2Var2 = this.l1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    la2Var2.b(z, false, pm.V2(n2b.d1(rf6.a0(null, null, 2131748186, nth.s(this.q6), rf6.E(this.z8.send_paid_messages_stars, ',')), 1.0f, null)), rf6.M0(2131748078, null), new View.OnClickListener(this) {
                        public final wu1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            wu1 wu1Var = this.b;
                            switch (b) {
                                case 0:
                                    wu1Var.T9(j32);
                                    return;
                                default:
                                    wu1Var.U9(j32);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
            this.l1.b(false, false, null, null, null);
        } else {
            this.l1.b(false, false, null, null, null);
        }
    }

    @Override
    public final o82 r() {
        return this.t1;
    }

    public final void r5() {
        if (!this.cd) {
            this.cd = true;
            if (!this.dd && this.k4 == 0 && !getMessagesController().J1().b && getMessagesController().J1().c() > 2) {
                if (this.O1 != null && gg7.g1().getInt("savedhint", 0) < 1) {
                    this.O1.y();
                    this.dd = true;
                    gg7.g1().edit().putInt("savedhint", gg7.g1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", gg7.g1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.P1 != null && gg7.g1().getInt("savedsearchhint", 0) < 1) {
                    this.P1.y();
                    this.dd = true;
                    gg7.g1().edit().putInt("savedsearchhint", gg7.g1().getInt("savedsearchhint", 0) + 1).apply();
                } else {
                    s5();
                }
            }
        }
    }

    public final ArrayList r6(ArrayList arrayList) {
        ArrayList arrayList2 = this.K4;
        arrayList2.clear();
        int i = this.h7;
        if (i != 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((z77) arrayList.get(i2)).j1() == i) {
                    return arrayList;
                }
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            z77 z77Var = (z77) arrayList.get(i4);
            if (z77Var.j1() > 0) {
                i3 = Math.max(i3, z77Var.k.date);
            }
        }
        if (i3 == 0) {
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            z77 z77Var2 = (z77) arrayList.get(i5);
            if (z77Var2.j1() < 0 && !z77.t3(z77Var2.j1()) && z77Var2.k.date > i3) {
                arrayList2.add(0, z77Var2);
            } else {
                arrayList3.add(z77Var2);
            }
        }
        return arrayList3;
    }

    public final int r7(View view) {
        qe4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.E0.getMeasuredHeight() - view.getBottom()) - this.E0.getPaddingBottom()) + "} chatHeight=" + this.E0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.E0.getPaddingBottom());
        return (this.E0.getMeasuredHeight() - view.getBottom()) - this.E0.getPaddingBottom();
    }

    public final boolean r8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.E0 != null && oia.c()) {
            Boolean bool = this.mc;
            if (bool == null) {
                bool = Boolean.valueOf(a3i.e(360928));
                this.mc = bool;
            }
            if (bool.booleanValue()) {
                int i = Integer.MAX_VALUE;
                int i2 = 0;
                for (int i3 = 0; i3 < this.E0.getChildCount(); i3++) {
                    i2 += this.E0.getChildAt(i3).getHeight();
                    int top = this.E0.getChildAt(i3).getTop();
                    if (top < i) {
                        i = top;
                    }
                }
                float f2 = i;
                if (f2 <= this.Y9) {
                    e5(this.fragmentBeginToShow);
                }
                boolean[] zArr = this.Z6;
                boolean z3 = zArr[0];
                ArrayList arrayList = this.R6;
                if ((!z3 || ((this.i7 != 0 && !zArr[1]) || arrayList.isEmpty())) && this.d7 && f2 > this.Y9 && (!arrayList.isEmpty() ? i2 != 0 : this.lc)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !this.inTransitionAnimation || (frameLayout = this.j1) == null || frameLayout.getVisibility() != 0 || this.j1.getChildCount() <= 0) {
                    if (!z && this.k7 == 0) {
                        e5(this.fragmentBeginToShow);
                    }
                    if (oia.o() != 0 && !this.Aa && this.fragmentBeginToShow) {
                        if (z && this.k7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable m = this.Na.m();
                        st1 st1Var = this.q1;
                        if (st1Var != null) {
                            m = st1Var.getBackgroundImage();
                        }
                        if (m instanceof vk7) {
                            vk7 vk7Var = (vk7) m;
                            if (vk7Var.F != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    vk7Var.d();
                                    if (vk7Var.F) {
                                        vk7Var.f = 1.0f - ((vk7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        vk7Var.d = true;
                                    }
                                }
                                vk7Var.F = z2;
                                vk7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                vk7Var.E = f3;
                                vk7Var.A();
                            } else if (z2) {
                                vk7Var.A();
                            }
                        }
                    }
                    if (z || (this.k7 != 0 && System.currentTimeMillis() - this.k7 <= 200)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void r9(long j) {
        getMediaDataController().K0(j, j, true, this.classGuid, null);
    }

    public final void rb() {
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.classGuid = ConnectionsManager.generateClassGuid();
        this.R7 = 0;
        this.H7 = false;
        this.I7 = true;
        this.E6.clear();
    }

    public final void rc(boolean r31, defpackage.z77 r32, defpackage.z77 r33, java.util.ArrayList r34, defpackage.tcd r35, boolean r36, int r37, defpackage.nu1 r38, boolean r39, long r40, defpackage.ha7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.rc(boolean, z77, z77, java.util.ArrayList, tcd, boolean, int, nu1, boolean, long, ha7, boolean):void");
    }

    public final void rd(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.rd(boolean):void");
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.u8 = bundle.getString("path");
    }

    @Override
    public final void s() {
        if (!this.B4) {
            if (this.f != null) {
                s8d b2 = getMessagesController().b2(Long.valueOf(this.f.id));
                if (b2 != null) {
                    this.f = b2;
                } else {
                    return;
                }
            } else if (this.e != null) {
                iqb O0 = getMessagesController().O0(Long.valueOf(this.e.id));
                if (O0 != null) {
                    this.e = O0;
                } else {
                    return;
                }
            }
            fr1 fr1Var = this.t1;
            if (fr1Var != null) {
                fr1Var.b();
            }
        }
    }

    public final void s5() {
        hc2 hc2Var;
        wj5 wj5Var;
        boolean z;
        fac facVar;
        ygc ygcVar;
        wj5 wj5Var2 = this.Q1;
        if (wj5Var2 != null && !wj5Var2.c0 && !this.fd && this.cd && !this.Pd.f && System.currentTimeMillis() - this.ed > 1800 && gg7.g1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.E0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.E0.getChildAt(childCount);
                    if (childAt instanceof hc2) {
                        hc2Var = (hc2) childAt;
                        q99 q99Var = hc2Var.R;
                        z77 primaryMessageObject = hc2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (facVar = primaryMessageObject.k) == null || (ygcVar = facVar.reactions) == null) {
                            z = false;
                        } else {
                            z = ygcVar.reactions_as_tags;
                        }
                        if (z && !q99Var.s.isEmpty()) {
                            hc2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + q99Var.c;
                            if (f >= pm.M(240.0f) && f <= (pm.q.y - pm.M(25.0f)) - pm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    hc2Var = null;
                    break;
                }
            }
            if (hc2Var != null) {
                q99 q99Var2 = hc2Var.R;
                this.fd = true;
                hc2Var.getLocationInWindow(iArr);
                this.Q1.setTranslationY(((iArr[1] - wj5Var.getTop()) - pm.M(120.0f)) + q99Var2.c);
                this.Q1.q(0.0f, (((n99) q99Var2.s.get(0)).z / 2.0f) + (-pm.M(16.0f)) + iArr[0] + q99Var2.b);
                this.Q1.y();
                gg7.g1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            pm.r(new i00(this, (byte) 17));
            pm.i3(new i00(this, (byte) 17), 2000L);
        }
    }

    public final void s6(hc2 hc2Var, z77 z77Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        hc2 hc2Var2;
        int i2;
        tcd tcdVar;
        int i3;
        int i4;
        z77 z77Var2 = z77Var;
        final zv0 zv0Var = new zv0(this, z77Var2, characterStyle, (byte) 24);
        wx5 L = wx5.L(this, hc2Var);
        ny9 ny9Var = new ny9(getParentActivity(), this.Na);
        L.p = new wm1(ny9Var, (byte) 0);
        if (!str.startsWith("video?") && !j4h.g(Uri.parse(str), false, null)) {
            z = true;
        } else {
            z = false;
        }
        boolean V2 = getMessagesController().V2(str);
        if (V2 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!str.startsWith("#") && !str.startsWith("$")) {
            z3 = false;
        } else {
            z3 = true;
        }
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            str2 = "mailto:";
            z4 = z;
            i = 2131232280;
            z5 = z3;
            characterStyle2 = characterStyle;
            z6 = z2;
            hc2Var2 = hc2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231938;
            } else {
                i3 = 2131232280;
            }
            if (z2 && !z3) {
                i4 = 2131747323;
            } else {
                i4 = 2131747349;
            }
            String M0 = rf6.M0(i4, null);
            z4 = z;
            i = 2131232280;
            str2 = "mailto:";
            ed7 ed7Var = new ed7(this, str, characterStyle, z77Var2, hc2Var, z2, z3, zv0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            z77Var2 = z77Var2;
            z6 = z2;
            hc2Var2 = hc2Var;
            L.b(i3, M0, ed7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, rf6.M0(2131747325, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    zv0 zv0Var2 = zv0Var;
                    wu1 wu1Var = this;
                    switch (b) {
                        case 0:
                            wu1Var.d9(zv0Var2, str3);
                            return;
                        default:
                            wu1Var.e9(zv0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !V2) {
            L.b(2131231938, rf6.M0(2131747323, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    zv0 zv0Var2 = zv0Var;
                    wu1 wu1Var = this;
                    switch (b) {
                        case 0:
                            wu1Var.d9(zv0Var2, str3);
                            return;
                        default:
                            wu1Var.e9(zv0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        mfc r1 = z77.r1(z77Var2);
        if ((r1 instanceof ogc) && (tcdVar = r1.webpage) != null && tcdVar.cached_page != null && TextUtils.equals(tcdVar.url, str)) {
            L.b(2131231847, rf6.M0(2131747322, null), new ym1(this, z77Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751686;
        } else if (startsWith) {
            i2 = 2131751684;
        } else {
            i2 = 2131751685;
        }
        L.b(2131232118, rf6.M0(i2, null), new gi(this, str, z77Var2, startsWith, (byte) 5), false);
        if (V2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232535, rf6.M0(2131742250, null), new am1(this, str, (byte) 2), false);
        }
        ny9Var.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            ny9Var.f(hc2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof gff) {
            String d = j4h.d(((gff) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            ny9Var.f(hc2Var2, characterStyle2, spannableString2, false);
        } else {
            ny9Var.f(hc2Var2, characterStyle2, null, false);
        }
        showDialog(ny9Var);
    }

    public final pu1 s7() {
        pu1 pu1Var = this.Ed;
        if (pu1Var == null) {
            pu1 pu1Var2 = new pu1(this);
            this.Ed = pu1Var2;
            return pu1Var2;
        }
        return pu1Var;
    }

    public final boolean s8() {
        if (this.f != null && this.h == null && this.k4 == 0 && getMessagesController().v2(this.f.id)) {
            return true;
        }
        return false;
    }

    public final void s9() {
        if (this.t5) {
            this.t5 = false;
            MediaController x = MediaController.x();
            if (x.I() && !x.J() && x.i1 == this.classGuid) {
                x.B0(false);
            }
        }
    }

    public final void sa() {
        b5(5, this.i1, true);
        b5(1, this.e0, false);
        b5(4, this.k3, true);
        b5(3, this.h1, false);
        b5(2, this.X, false);
        float f = this.Nd.e;
        nti ntiVar = this.Sd;
        float u = dd8.u(1.0f, f, 1.0f - ((float[]) ntiVar.b)[5], 1.0f);
        xu1 xu1Var = this.i1;
        if (xu1Var != null) {
            xu1Var.setTotalVisibilityFactor(u);
        }
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            xr1Var.setTranslationY(pm.M(54.0f) * u);
        }
        xq1 xq1Var = this.k3;
        if (xq1Var != null) {
            xq1Var.setTranslationY(pm.M(54.0f) * u);
        }
        as1 as1Var = this.h1;
        if (as1Var != null) {
            as1Var.setTranslationY(pm.M(54.0f) * u);
        }
        xq1 xq1Var2 = this.X;
        if (xq1Var2 != null) {
            xq1Var2.setTranslationY(pm.M(54.0f) * u);
        }
        ma2 ma2Var = this.Y;
        if (ma2Var != null) {
            ma2Var.setInputBubbleAlpha((int) ((1.0f - u) * 255.0f));
            this.Y.setInputBubbleTranslationY(pm.M(54.0f) * u);
        }
        ld();
        as1 as1Var2 = this.h1;
        zn0 zn0Var = this.Ld;
        if (as1Var2 != null) {
            as1Var2.setTotalVisibilityFactor((1.0f - zn0Var.e) * ((float[]) ntiVar.b)[3]);
        }
        md2 md2Var = this.ya;
        if (md2Var != null) {
            float f2 = zn0Var.e;
            if (md2Var.W != f2) {
                md2Var.W = f2;
                this.fragmentView.invalidate();
            }
        }
        J5();
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        zn1 zn1Var = this.Za;
        if (zn1Var != null) {
            pm.r(zn1Var);
        }
        xr1 xr1Var = this.e0;
        if (xr1Var != null && this.q1 != null && xr1Var.getAdjustPanLayoutHelper() != null && !this.e0.getAdjustPanLayoutHelper().f) {
            this.Ya = this.q1.getKeyboardHeight();
        } else {
            this.Ya = -1;
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.u8;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final void sb() {
        this.Ic = null;
        this.Gc = 0;
        this.Hc = -1;
        this.Jc = null;
        this.Kc = null;
        this.C1.d(false);
    }

    public final void sc(boolean z, z77 z77Var, ArrayList arrayList, tcd tcdVar, boolean z2, int i, nu1 nu1Var, boolean z3, long j, boolean z4) {
        rc(z, z77Var, null, arrayList, tcdVar, z2, i, nu1Var, z3, j, null, z4);
    }

    public final void sd() {
        z77 z77Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                jr1 jr1Var = this.E0;
                if (jr1Var != null) {
                    int childCount = jr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.E0.getChildAt(i);
                        if (childAt instanceof hc2) {
                            z77Var = ((hc2) childAt).getMessageObject();
                        } else {
                            z77Var = null;
                        }
                        if (z77Var != null && z77Var.j1() < 0) {
                            long j = z77Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.x();
                return;
            }
            z77 z77Var2 = SecretMediaViewer.d().j0;
            if (z77Var2 != null && !z77Var2.b4()) {
                MediaController.x();
                z77Var2.j1();
            }
        }
    }

    @Override
    public final void setInMenuMode(boolean z) {
        int i;
        super.setInMenuMode(z);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            t6 y = aVar.y();
            if (this.inMenuMode) {
                i = 8;
            } else {
                i = 0;
            }
            y.setVisibility(i);
        }
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        boolean z2;
        boolean z3;
        jr1 jr1Var;
        fac facVar;
        long j;
        ze0 ze0Var;
        float f;
        float f2;
        xr1 xr1Var;
        int i;
        float f3;
        super.setInPreviewMode(z);
        int i2 = 8;
        boolean z4 = true;
        if (this.f != null && this.u0 != null) {
            t8d c2 = getMessagesController().c2(this.f.id);
            if (c2 != null && c2.phone_calls_available) {
                this.ua = !this.inPreviewMode;
                this.u0.e(0);
            } else {
                this.ua = false;
                this.u0.e(8);
            }
        }
        fr1 fr1Var = this.t1;
        float f4 = 0.0f;
        if (fr1Var != null) {
            fr1Var.setOccupyStatusBar(!z);
            fr1 fr1Var2 = this.t1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            fr1Var2.setLayoutParams(g2i.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        xr1 xr1Var2 = this.e0;
        if (xr1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            xr1Var2.setVisibility(i);
        }
        bib bibVar = this.w1;
        if (bibVar != null) {
            if (this.w5 && !z && ((xr1Var = this.e0) == null || !xr1Var.r4)) {
                i2 = 0;
            }
            bibVar.setVisibility(i2);
        }
        qr1 qr1Var = this.b2;
        if (qr1Var != null) {
            ViewPropertyAnimator animate = qr1Var.animate();
            if (!this.e0.r4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(t43.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                ze0Var = new ze0(false);
            } else {
                ze0Var = null;
            }
            aVar.setBackButtonDrawable(ze0Var);
            t7 t7Var = this.n0;
            if (t7Var != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                t7Var.setAlpha(f);
            }
            s6 s6Var = this.k0;
            if (s6Var != null) {
                if (!z) {
                    f4 = 1.0f;
                }
                s6Var.i = f4;
                t7 t7Var2 = s6Var.m;
                if (t7Var2 != null) {
                    t7Var2.setAlpha(f4);
                }
            }
        }
        jr1 jr1Var2 = this.E0;
        if (jr1Var2 != null) {
            int childCount = jr1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                jr1Var = this.E0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = jr1Var.getChildAt(i3);
                z77 a = mmh.a(childAt);
                if (a != null && (facVar = a.k) != null && facVar.media_unread && facVar.mentioned) {
                    if (!z77.f5(facVar) && !a.u4()) {
                        int i4 = this.I6 - 1;
                        this.I6 = i4;
                        if (i4 <= 0) {
                            this.I6 = 0;
                            this.J6 = true;
                            Dc(false);
                        } else {
                            this.C1.c(2, i4, true);
                        }
                        gg7 messagesController = getMessagesController();
                        int j1 = a.j1();
                        if (gd2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.y3(j, j1, this.q6);
                        a.k.media_unread = false;
                    }
                    if (childAt instanceof hc2) {
                        hc2 hc2Var = (hc2) childAt;
                        hc2Var.setHighlighted(false);
                        hc2Var.G3();
                    }
                }
                i3++;
            }
            jr1Var.setItemAnimator(null);
        }
        hd(false);
        Nd();
        sr1 sr1Var = this.q2;
        if (sr1Var != null) {
            if (!z && !this.yb) {
                z3 = true;
            } else {
                z3 = false;
            }
            sr1Var.setEnabled(z3);
        }
        sr1 sr1Var2 = this.s2;
        if (sr1Var2 != null) {
            if (!z && !this.yb) {
                z2 = true;
            } else {
                z2 = false;
            }
            sr1Var2.setEnabled(z2);
        }
        ss1 ss1Var = this.Q2;
        if (ss1Var != null) {
            ss1Var.setEnabled(!isInPreviewMode());
        }
        st1 st1Var = this.q1;
        if (st1Var != null) {
            if (this.inBubbleMode || this.yb || this.inPreviewMode) {
                z4 = false;
            }
            st1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final boolean t(final defpackage.jl3 r24, final java.util.ArrayList r25, final java.lang.CharSequence r26, boolean r27, final boolean r28, final int r29, final int r30, defpackage.l6f r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.t(jl3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, l6f):boolean");
    }

    public final void t5(boolean z) {
        int i;
        if (this.G0 != null && !this.N5 && !this.H0.P && !this.C7) {
            final int i2 = 0;
            int i3 = -1;
            final int i4 = -1;
            for (int i5 = 0; i5 < this.E0.getChildCount(); i5++) {
                int U = RecyclerView.U(this.E0.getChildAt(i5));
                if (U != -1) {
                    if (i4 == -1 || U < i4) {
                        i4 = U;
                    }
                    if (i3 == -1 || U > i3) {
                        i3 = U;
                    }
                    i2++;
                }
            }
            nt1 nt1Var = this.H0;
            if (nt1Var.R) {
                int i6 = nt1Var.I;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().S0();
                    return;
                }
                return;
            }
            final int b = nt1Var.b();
            if (z) {
                i = 25;
            } else {
                i = 5;
            }
            final int i7 = i;
            if (this.k4 == 7) {
                if ((b - i4) - i2 <= i7 && !this.d7 && !this.Z6[0]) {
                    this.d7 = true;
                    this.E6.add(Integer.valueOf(this.s6));
                    qi5 a = qi5.a(this.currentAccount);
                    String str = this.N3;
                    int i8 = this.classGuid;
                    int i9 = this.h4;
                    int i10 = this.s6;
                    this.s6 = i10 + 1;
                    a.e(i8, i9, i10, str);
                    return;
                }
                return;
            }
            pm.h3(new Runnable() {
                @Override
                public final void run() {
                    wu1.this.A8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void t6(CharacterStyle characterStyle, boolean z, z77 z77Var, hc2 hc2Var) {
        Object[] objArr;
        int i;
        tcd tcdVar;
        boolean z2;
        int i2;
        z77 z77Var2;
        z77 z77Var3;
        z77 z77Var4;
        tcd tcdVar2;
        z77 z77Var5;
        hc2 hc2Var2;
        z77 messageObject;
        ArrayList arrayList;
        u77 u77Var;
        fac facVar;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!i8() && (z77Var == null || (facVar = z77Var.k) == null || !facVar.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            hc2 hc2Var3 = null;
            if (characterStyle instanceof dff) {
                if (objArr == null || a() == 489000) {
                    ((dff) characterStyle).a();
                    o6();
                    UndoView undoView = this.R3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && hc2Var != null) {
                    hc2Var.x3(-1);
                }
            } else if (characterStyle instanceof hff) {
                s8d b2 = getMessagesController().b2(Utilities.B(((hff) characterStyle).getURL()));
                if (b2 != null) {
                    gg7.w1(this.currentAccount).N3(b2, null, this, 0);
                }
                if (z && hc2Var != null) {
                    hc2Var.x3(-1);
                }
                ja(z77Var, false, false);
            } else if (characterStyle instanceof tq4) {
                sec secVar = ((tq4) characterStyle).b;
                if (secVar == null || (messageObject = hc2Var.getMessageObject()) == null) {
                    hc2Var2 = hc2Var;
                } else {
                    if (messageObject.h1() != 0 && (u77Var = (u77) this.U6.f(messageObject.h1())) != null) {
                        arrayList = u77Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = zo6.t(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = rf6.A(secVar, System.currentTimeMillis(), Locale.getDefault(), true);
                    wx5 L = wx5.L(this, hc2Var);
                    ny9 ny9Var = new ny9(getParentActivity(), this.Na);
                    L.p = new wm1(ny9Var, (byte) 0);
                    L.b(2131232118, rf6.M0(2131745863, null), new wn1(this, ny9Var, A, (byte) 0), false);
                    hc2Var2 = hc2Var;
                    L.b(2131232092, rf6.M0(2131745864, null), new yd7(this, L, messageObject, hc2Var, A, secVar, ny9Var, (byte) 5), false);
                    L.b(2131232277, rf6.M0(2131745862, null), new xn1(this, L, e, secVar, arrayList2, ny9Var, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    ny9Var.e(L);
                    ny9Var.f(hc2Var2, characterStyle, spannableString, false);
                    showDialog(ny9Var);
                }
                if (hc2Var2 != null) {
                    hc2Var2.x3(-1);
                }
            } else if (characterStyle instanceof eff) {
                String url = ((eff) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    u6(hc2Var, characterStyle, url.substring(4));
                    if (z && hc2Var != null) {
                        hc2Var.x3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.L6;
                if (z77Var != null) {
                    if (url.startsWith("/")) {
                        if (bff.h) {
                            xr1 xr1Var = this.e0;
                            iqb iqbVar = this.e;
                            if (iqbVar == null || !iqbVar.megagroup) {
                                z4 = false;
                            }
                            xr1Var.S1(z77Var, url, z, z4);
                            if (!z && this.e0.getFieldText() == null) {
                                M7(false);
                            }
                        }
                        if (z && hc2Var != null) {
                            hc2Var.x3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.A(url).intValue();
                        if (z77Var.s5()) {
                            tcdVar2 = z77Var.k.media.webpage;
                            z77Var4 = z77Var;
                        } else {
                            z77 z77Var6 = z77Var.C;
                            if (z77Var6 != null && z77Var6.s5()) {
                                z77Var4 = z77Var.C;
                                tcdVar2 = z77Var4.k.media.webpage;
                            } else {
                                z77Var4 = z77Var;
                                tcdVar2 = null;
                            }
                        }
                        if (tcdVar2 != null) {
                            px3.D0(this, z77Var4, this.pb, tcdVar2.site_name, tcdVar2.title, tcdVar2.url, tcdVar2.embed_url, tcdVar2.embed_width, tcdVar2.embed_height, intValue, g8());
                            return;
                        }
                        if (!z77.Z4(z77Var4.k) && (z77Var5 = z77Var4.C) != null) {
                            if (z77.E0(z77Var5.k) == this.q6) {
                                c = 0;
                            }
                            z77 z77Var7 = (z77) sparseArrayArr[c].get(z77Var4.C.j1());
                            if (z77Var7 == null) {
                                z77Var4 = z77Var4.C;
                            } else {
                                z77Var4 = z77Var7;
                            }
                        } else {
                            hc2Var3 = hc2Var;
                        }
                        z77Var4.c0 = intValue / ((float) z77Var4.P0());
                        Ha(hc2Var3, z77Var4);
                        return;
                    }
                }
                if (z77Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.A(url).intValue();
                    if (!z77Var.W3() && (z77Var3 = z77Var.C) != null) {
                        if (z77.E0(z77Var3.k) == this.q6) {
                            c2 = 0;
                        }
                        z77Var2 = (z77) sparseArrayArr[c2].get(z77Var.C.j1());
                    } else {
                        z77Var2 = z77Var;
                    }
                    if (z77Var2 != null) {
                        float f = intValue2;
                        float P0 = f / ((float) z77Var2.P0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(z77Var2)) {
                            z77Var2.b0 = P0;
                            mediaController.f0(z77Var2, P0);
                            if (mediaController.G()) {
                                mediaController.Q(z77Var2);
                            }
                        } else {
                            z77Var2.c0 = f / ((float) z77Var2.P0());
                            mediaController.Q(z77Var2);
                        }
                        if (z && hc2Var != null) {
                            hc2Var.x3(-1);
                        }
                        if (!z77.f5(z77Var2.k)) {
                            showDialog(new e40(getParentActivity(), this.Na));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c F = c.F(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    s8d[] s8dVarArr = new s8d[1];
                    oaa oaaVar = new oaa(this, hc2Var, isValidAddress, substring, s8dVarArr, characterStyle);
                    if (isValidAddress) {
                        tq1 ka = ka(hc2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (ka != null) {
                            ka.b = new an1(zArr, (byte) 0);
                            ka.d();
                        }
                        F.q0(new bn1(this, zArr, ka, s8dVarArr, oaaVar, (byte) 0), substring);
                    } else {
                        oaaVar.run();
                    }
                    if (hc2Var != null) {
                        hc2Var.x3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    tq1 ka2 = ka(hc2Var, characterStyle);
                    ?? tLMethod = new TLMethod();
                    tLMethod.number = substring2;
                    ka2.b = new nm1(this, getConnectionsManager().sendRequest(tLMethod, new zo0(this, ka2, hc2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().x3, 1, true), (byte) 5);
                    ka2.d();
                    hc2Var.x3(-1);
                } else {
                    za(characterStyle, url, z, hc2Var, z77Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    u6(hc2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    s6(hc2Var, z77Var, characterStyle, url2);
                    if (hc2Var != null) {
                        hc2Var.x3(-1);
                    }
                } else {
                    ja(z77Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        j4h.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof gff;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || pm.I3(url2)) {
                        if (z77Var != null) {
                            i2 = z77Var.j1();
                        } else {
                            i2 = 0;
                        }
                        if (Ea(url2, hc2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (z77Var != null) {
                            mfc mfcVar = z77Var.k.media;
                            if ((mfcVar instanceof ogc) && (tcdVar = mfcVar.webpage) != null && tcdVar.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = z77Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || j4h.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    sc4.h.r(url2);
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(z77Var) == null) {
                                        createArticleViewer(false).L(z77Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (z77Var != null) {
                            i = z77Var.j1();
                        } else {
                            i = 0;
                        }
                        if (!Ea(url2, hc2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (j4h.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Za(2, url2, characterStyle, hc2Var, z2);
                }
            }
        }
    }

    public final long t7() {
        z77 z77Var;
        fac facVar;
        z77 z77Var2;
        fac facVar2;
        if (!gd2.p0(this.e) || !gd2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.w4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (z77Var2 = this.M5) != null && (facVar2 = z77Var2.k) != null) {
            return nth.n(facVar2.saved_peer_id);
        }
        if (i == 0 && (z77Var = this.K5) != null && (facVar = z77Var.k) != null) {
            return nth.n(facVar.saved_peer_id);
        }
        return j;
    }

    public final boolean t8() {
        if (getUserConfig().e() == a() && !getMessagesController().J1().b && getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void t9(mkb mkbVar, jxb jxbVar, s8d s8dVar) {
        mkbVar.side_menu_disclaimer_needed = false;
        mkbVar.inactive = false;
        if (jxbVar == null) {
            cw6.e0(this.currentAccount).I0(false, true, null);
            wa(s8dVar.id, this.J8, false);
        }
    }

    public final void ta(boolean z, boolean z2) {
        if (this.W3) {
            pm.i3(new i00(this, (byte) 18), 200L);
            if (z2) {
                this.W3 = false;
            }
        }
        if (z && !this.yb) {
            pm.a3(getParentActivity(), this.classGuid);
        }
    }

    public final void tb(defpackage.hc2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.tb(hc2):void");
    }

    public final void tc(ArrayList arrayList) {
        sc(true, null, arrayList, null, true, 0, null, false, 0L, true);
    }

    public final void td(z77 z77Var, boolean z) {
        if (this.H0 == null) {
            return;
        }
        getNotificationCenter().d(new kd7(this, z77Var, z, (byte) 9));
    }

    @Override
    public final void u(Bitmap bitmap) {
        xr1 xr1Var = this.e0;
        if (xr1Var != null) {
            xr1Var.g8 = bitmap;
            if (xr1Var.G7 && xr1Var.H7) {
                xr1Var.b3(1.0f, Math.max(0L, 90 - (AnimationUtils.currentAnimationTimeMillis() - xr1Var.S7)), 200L);
            }
        }
    }

    public final void u5(z77 z77Var) {
        if (z77Var.D == 4 && !this.O8) {
            boolean z = oia.a;
            if (!gg7.g1().contains("mapPreviewType")) {
                this.O8 = true;
                sk.p0(getParentActivity(), this.currentAccount, new om1(this, (byte) 10), true, this.Na);
            }
        }
    }

    public final void u6(hc2 hc2Var, CharacterStyle characterStyle, String str) {
        tq1 ka = ka(hc2Var, characterStyle);
        jub jubVar = (jub) getContactsController().o0.get(oc8.i(str, false));
        nv0 nv0Var = new nv0(this, hc2Var, str, jubVar, characterStyle, (byte) 3);
        if (jubVar != null) {
            s8d b2 = getMessagesController().b2(Long.valueOf(jubVar.user_id));
            if (b2 != null) {
                nv0Var.a(b2);
                return;
            } else {
                getMessagesStorage().a.b(new zv0(this, jubVar, nv0Var, (byte) 25));
                return;
            }
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone = oc8.i(str, false);
        ka.b = new nm1(this, getConnectionsManager().sendRequest(tLMethod, new wo0(this, ka, nv0Var, (byte) 15)), (byte) 2);
        ka.d();
    }

    public final float u7(float f) {
        return (this.E0.getY() + f) - this.q1.getBackgroundTranslationY();
    }

    public final boolean u8() {
        if (this.q4 != null) {
            return true;
        }
        return false;
    }

    public final void u9(mkb mkbVar, s8d s8dVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = gg7.w1(this.currentAccount).s1(s8dVar.id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new gp1(this, mkbVar, s8dVar, (byte) 0), 66);
    }

    public final void ua() {
        this.W4 = true;
        tt1 tt1Var = this.D9;
        pm.r(tt1Var.f0);
        tt1Var.z = false;
        zn1 zn1Var = new zn1(this, (byte) 3);
        int i = this.c8;
        if (i != 0) {
            Eb(i, 0, false, this.b8 ? 1 : 0, true, 0, null, null, zn1Var);
            return;
        }
        int i2 = this.a8;
        if (i2 > 0) {
            Eb(i2, 0, true, this.b8 ? 1 : 0, true, 0, null, null, zn1Var);
            return;
        }
        Db(!this.gc, zn1Var);
        this.gc = false;
        if (!this.a5.isEmpty()) {
            this.h5 = true;
            this.g5 = ((Integer) this.a5.get(0)).intValue();
        }
    }

    public final void ub() {
        vk7 j;
        uu1 uu1Var = this.Na;
        if (uu1Var != null) {
            Drawable m = uu1Var.m();
            if (this.fragmentView != null) {
                m = this.q1.getBackgroundImage();
            }
            if (m instanceof p82) {
                m = ((p82) m).c(true);
            }
            if (m instanceof vk7) {
                ((vk7) m).y(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof c77) && (j = ((c77) themedDrawable).j()) != null) {
                j.y(false);
            }
        }
    }

    public final void uc(z77 z77Var) {
        sc(true, z77Var, null, null, true, 0, null, false, 0L, true);
    }

    public final void ud(z77 z77Var, boolean z) {
        z77 z77Var2;
        if (this.H0 != null && this.fragmentView != null) {
            u77 u77Var = (u77) this.U6.f(z77Var.h1());
            if (u77Var != null) {
                ArrayList arrayList = u77Var.d;
                lr1 lr1Var = this.F0;
                if (lr1Var != null) {
                    lr1Var.U(u77Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((z77) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((z77) arrayList.get(i)).H = true;
                    }
                }
                this.H0.J(true);
                return;
            }
            z77 z77Var3 = (z77) this.L6[0].get(z77Var.j1());
            if (z) {
                z77Var.M1 = true;
                z77Var.H = true;
            }
            if (this.H0.R) {
                bm6 bm6Var = this.ac;
                if (bm6Var != null) {
                    z77Var2 = (z77) bm6Var.f(z77Var.j1());
                } else {
                    z77Var2 = null;
                }
                int indexOf = this.H0.T.indexOf(z77Var2);
                if (z77Var2 != null && z) {
                    z77Var2.M1 = true;
                    z77Var2.H = true;
                }
                if (indexOf >= 0) {
                    nt1 nt1Var = this.H0;
                    nt1Var.g(nt1Var.N + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.R6.indexOf(z77Var3);
            if (indexOf2 >= 0) {
                nt1 nt1Var2 = this.H0;
                nt1Var2.g(nt1Var2.N + indexOf2);
            }
        }
    }

    public final void v5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.v5(boolean):void");
    }

    public final void v6(defpackage.bh0 r29, final defpackage.rqc r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.v6(bh0, rqc, boolean, float, float):void");
    }

    public final boolean v8() {
        if (n8()) {
            return getMessagesController().J1().e();
        }
        z7f z7fVar = this.k2;
        if (z7fVar == null || !z7fVar.a.f) {
            return false;
        }
        if (!gd2.u0(this.e)) {
            s8d s8dVar = this.f;
            if (!iif.w(s8dVar) || !s8dVar.bot_forum_sidebar) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void v9(mkb mkbVar, jxb jxbVar, s8d s8dVar) {
        if (jxbVar == null) {
            mkbVar.side_menu_disclaimer_needed = false;
            mkbVar.inactive = false;
            cw6.e0(this.currentAccount).I0(false, true, null);
            wa(s8dVar.id, this.J8, false);
        }
    }

    public final void vb() {
        boolean z;
        z77 z77Var;
        CharSequence charSequence;
        boolean z2;
        trc trcVar;
        fac facVar;
        long j;
        as1 as1Var;
        xr1 xr1Var = this.e0;
        if (xr1Var != null && xr1Var.v2) {
            return;
        }
        b1d b1dVar = null;
        if (!this.r5 && xr1Var != null && (as1Var = this.h1) != null && as1Var.getVisibility() != 0) {
            z77Var = this.K5;
            charSequence = pm.q1(this.e0.getDraftMessage());
            z = this.e0.Q3;
        } else {
            z = true;
            z77Var = null;
            charSequence = null;
        }
        if (this.J5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        cw6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && pm.Z0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Z = mediaDataController.Z(charSequenceArr, z2, false);
        long U5 = U5(z77Var);
        svb U = getMediaDataController().U(this.q6, U5);
        if (U != null) {
            trcVar = U.rich_message;
        } else {
            trcVar = null;
        }
        cw6 mediaDataController2 = getMediaDataController();
        long j2 = this.q6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (z77Var != null && !z77Var.p && z77Var.j1 == null && !this.J5) {
            facVar = z77Var.k;
        } else {
            facVar = null;
        }
        nu1 nu1Var = this.I5;
        ha7 ha7Var = this.D5;
        if (ha7Var != null) {
            b1dVar = ha7Var.c();
        }
        b1d b1dVar2 = b1dVar;
        xr1 xr1Var2 = this.e0;
        if (xr1Var2 != null) {
            j = xr1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.W1(j2, U5, charSequence2, Z, facVar, nu1Var, b1dVar2, j, !z, false, trcVar);
    }

    public final void vc(z77 z77Var, nu1 nu1Var) {
        sc(true, z77Var, null, null, true, 0, nu1Var, false, 0L, true);
    }

    public final void vd() {
        o8 o8Var;
        int i;
        if (this.h != null) {
            return;
        }
        jr1 jr1Var = this.E0;
        qr1 qr1Var = this.b2;
        if ((qr1Var != null && qr1Var.N) || ((o8Var = this.p9) != null && o8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        jr1Var.setImportantForAccessibility(i);
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    public final void w5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.w5():void");
    }

    public final void w6(int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.w6(int, java.lang.Object[]):void");
    }

    public final float w7() {
        z7f z7fVar = this.k2;
        if (z7fVar != null) {
            return z7fVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void w8(int i) {
        int i2;
        fac facVar;
        int i3;
        ArrayList arrayList = this.R6;
        if (!arrayList.isEmpty()) {
            int i4 = 1;
            z77 z77Var = (z77) c50.g(1, arrayList);
            if ((((z77) arrayList.get(0)).k.date >= i && z77Var.k.date <= i) || (z77Var.k.date >= i && this.Z6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    z77 z77Var2 = (z77) arrayList.get(size);
                    if (z77Var2.k.date >= i && z77Var2.j1() != 0) {
                        int j1 = z77Var2.j1();
                        if (z77.E0(z77Var2.k) != this.i7) {
                            i4 = 0;
                        }
                        k(j1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!nth.B(this.q6)) {
                int M0 = this.G0.M0();
                int K0 = this.G0.K0();
                while (true) {
                    if (K0 <= M0) {
                        nt1 nt1Var = this.H0;
                        int i5 = nt1Var.N;
                        if (K0 >= i5 && K0 < nt1Var.O && (facVar = ((z77) arrayList.get(K0 - i5)).k) != null) {
                            if (facVar.date < i) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            if (B()) {
                                i3 ^= 1;
                            }
                            i2 = i3 ^ 1;
                        } else {
                            K0++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                this.x9.e(i2);
                bf bfVar = this.zc;
                if (bfVar != null) {
                    bfVar.dismiss();
                }
                Ad(false);
                bf bfVar2 = new bf(3, this.Na, getParentActivity());
                this.zc = bfVar2;
                bfVar2.setOnCancelListener(this.Va);
                this.zc.r(1000L);
                int i6 = this.s6;
                this.z9 = i6;
                this.B9 = false;
                this.E6.add(Integer.valueOf(i6));
                this.A9 = 0;
                this.C9 = false;
                gg7 messagesController = getMessagesController();
                long j = this.q6;
                long j2 = this.i7;
                int i7 = this.classGuid;
                int i8 = this.k4;
                long j3 = this.w4;
                int i9 = this.G4;
                int i10 = this.s6;
                this.s6 = i10 + 1;
                messagesController.j3(j, j2, false, 30, 0, i, true, 0, i7, 4, i8, j3, i9, i10, this.B4);
                this.q3.setAlpha(0.0f);
                this.q3.setTag(null);
                this.B3 = 0.0f;
                od();
                this.r3.setTag(null);
            }
        }
    }

    public final void w9(s8d s8dVar, AtomicBoolean atomicBoolean, mkb mkbVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = gg7.w1(this.currentAccount).s1(s8dVar.id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new gp1(this, mkbVar, s8dVar, (byte) 1), 66);
    }

    public final void wa(long j, String str, boolean z) {
        xa();
        l51 l51Var = this.c2;
        if (l51Var != null) {
            l51Var.a1(j, str, z, false);
        }
    }

    public final void wb() {
        hc2 hc2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.E0.getChildCount()) {
                break;
            }
            View childAt = this.E0.getChildAt(i);
            if ((childAt instanceof if2) && childAt.getBottom() > 0 && childAt.getTop() < this.E0.getHeight()) {
                hc2Var = childAt;
                break;
            }
            if (childAt instanceof hc2) {
                hc2 hc2Var2 = (hc2) childAt;
                int min = Math.min(hc2Var2.getBottom(), this.E0.getHeight()) - Math.max(0, hc2Var2.getTop());
                if (min > i2) {
                    hc2Var = hc2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (hc2Var != null) {
            mr1 mr1Var = this.G0;
            this.E0.getClass();
            mr1Var.h1(RecyclerView.U(hc2Var), hc2Var.getTop() - ((int) this.Y9), false);
        }
    }

    public final void wc(ha7 ha7Var) {
        rc(true, null, null, null, null, true, 0, null, false, 0L, ha7Var, true);
    }

    public final void wd(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.H0.M((z77) arrayList.get(i), false, z);
        }
    }

    public final boolean x5(View view) {
        CharSequence slowModeTimer = this.e0.getSlowModeTimer();
        if (slowModeTimer != null) {
            Mc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void x6(int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.x6(int, java.lang.Object[]):void");
    }

    public final int x7() {
        return (int) (w7() * pm.M(71.0f));
    }

    public final void x8(o8 o8Var) {
        if (Build.VERSION.SDK_INT >= 30 && o8Var != null && o8Var.isShowing()) {
            View contentView = o8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final vd7 vd7Var = new vd7(this, rootView, zArr, o8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(vd7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new ml1(vd7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void x9(TLObject tLObject, s8d s8dVar) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof tkb) {
            tkb tkbVar = (tkb) tLObject;
            gg7.w1(this.currentAccount).o4(tkbVar.users, false);
            mkb mkbVar = tkbVar.bot;
            if (h() != null) {
                tLObject2 = h();
            } else {
                tLObject2 = this.e;
            }
            if (!cw6.w(mkbVar, tLObject2)) {
                s8d s8dVar2 = this.f;
                if (s8dVar2 != null && s8dVar2.bot && s8dVar.id == mkbVar.bot_id) {
                    loa.v(null, 2131753059, j41.b0(this), null);
                } else if (s8dVar2 != null && s8dVar2.bot && s8dVar.id != mkbVar.bot_id) {
                    loa.v(null, 2131753062, j41.b0(this), null);
                } else if (s8dVar2 != null && !s8dVar2.bot) {
                    loa.v(null, 2131753058, j41.b0(this), null);
                } else {
                    iqb iqbVar = this.e;
                    if (iqbVar != null && !gd2.V(iqbVar)) {
                        loa.v(null, 2131753060, j41.b0(this), null);
                        return;
                    }
                    iqb iqbVar2 = this.e;
                    if (iqbVar2 != null && gd2.V(iqbVar2)) {
                        loa.v(null, 2131753061, j41.b0(this), null);
                    }
                }
            } else if (!mkbVar.inactive) {
                wa(s8dVar.id, this.J8, false);
            } else if (!mkbVar.show_in_attach_menu && !mkbVar.show_in_side_menu) {
                gz gzVar = new gz(getParentActivity());
                gzVar.setColor(ave.v0(null, ave.ca, false));
                bwe.h(ave.F5, null, gzVar);
                gzVar.setAttachBot(mkbVar);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                bf bfVar = alertDialog$Builder.a;
                bfVar.Z = gzVar;
                bfVar.X = pm.X2(rf6.a0("BotRequestAttachPermission", null, 2131752939, iif.r(s8dVar)));
                alertDialog$Builder.j(rf6.M0(2131753108, null), new zu(this, s8dVar, atomicBoolean, mkbVar, (byte) 4));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                if (mkbVar.request_write_access) {
                    atomicBoolean.set(true);
                    bh2 bh2Var = new bh2(5, getResourceProvider(), getParentActivity());
                    bh2Var.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
                    bh2Var.setBackground(ave.L0(false));
                    bh2Var.setMultiline(true);
                    bh2Var.e(pm.X2(rf6.a0(null, null, 2131747312, iif.r(s8dVar))), "", true, false, false);
                    if (rf6.a0) {
                        M = pm.M(16.0f);
                    } else {
                        M = pm.M(8.0f);
                    }
                    if (rf6.a0) {
                        M2 = pm.M(8.0f);
                    } else {
                        M2 = pm.M(16.0f);
                    }
                    bh2Var.setPadding(M, 0, M2, 0);
                    bh2Var.setOnClickListener(new sc1(bh2Var, atomicBoolean, (byte) 6));
                    bfVar.K = (byte) 6;
                    alertDialog$Builder.n(bh2Var);
                }
                alertDialog$Builder.o();
            } else {
                qqf.c(getParentActivity(), new se7(this, s8dVar, mkbVar, (byte) 11), null);
            }
        }
    }

    public final void xa() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            xr1 xr1Var = this.e0;
            if (xr1Var == null || TextUtils.isEmpty(xr1Var.getSlowModeTimer())) {
                xr1 xr1Var2 = this.e0;
                if (xr1Var2 != null && xr1Var2.i9.f) {
                    z = true;
                } else {
                    z = false;
                }
                Z5();
                l51 l51Var = this.c2;
                if (!z && this.k4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                l51Var.Y2 = z2;
                l51Var.s1.getClass();
                ChatAttachAlertPhotoLayout.C0();
                iqb iqbVar = this.e;
                if ((iqbVar == null || this.D5 == null) && !z && this.k4 != 9) {
                    if (iqbVar != null && !gd2.N(iqbVar) && this.e.slowmode_enabled) {
                        this.c2.X0(10, true);
                    } else {
                        this.c2.X0(-1, true);
                    }
                } else {
                    this.c2.X0(1, true);
                }
                l51 l51Var2 = this.c2;
                l51Var2.e2 = true;
                l51Var2.E2.setVisibility(0);
                l51Var2.c2 = (byte) 0;
                l51Var2.J0 = false;
                l51Var2.K0 = false;
                l51Var2.r1 = true;
                l51Var2.N0 = null;
                t7 t7Var = l51Var2.z2;
                if (t7Var != null) {
                    l51Var2.y2.setTranslationY(0.0f);
                    t7Var.setVisibility(8);
                }
                this.c2.u0();
                this.c2.i0().setText(this.e0.getFieldText());
                l51 l51Var3 = this.c2;
                l51Var3.C0 = this.Na;
                showDialog(l51Var3);
            }
        }
    }

    public final void xb(defpackage.z77 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.xb(z77):void");
    }

    public final void xc(boolean z, tcd tcdVar, boolean z2) {
        sc(z, null, null, tcdVar, true, 0, null, z2, 0L, true);
    }

    public final void xd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.xd():void");
    }

    public final boolean y5() {
        CharSequence slowModeTimer = this.e0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131744802, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(rf6.a0("SlowModeHint", null, 2131744803, slowModeTimer));
        c50.v(null, 2131747363, alertDialog$Builder, null);
        return false;
    }

    public final void y6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.y6(int, java.lang.Object[]):void");
    }

    public final t7 y7() {
        t7 t7Var = this.q0;
        if (t7Var != null && t7Var.getVisibility() == 0 && this.q0.getWidth() != 0 && this.actionBar != null && (this.q0.getParent() instanceof View)) {
            return this.q0;
        }
        return null;
    }

    public final boolean y8(defpackage.fec r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.y8(fec):boolean");
    }

    public final void y9(TLObject tLObject) {
        if (tLObject != null) {
            hid hidVar = (hid) tLObject;
            if (!hidVar.users.isEmpty()) {
                s8d s8dVar = hidVar.users.get(0);
                if (s8dVar.bot && s8dVar.bot_attach_menu) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = gg7.w1(this.currentAccount).s1(s8dVar.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ym(this, s8dVar, (byte) 13));
                }
            }
        }
    }

    public final void ya() {
        zw2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        Z5();
        this.c2.s1.getClass();
        ChatAttachAlertPhotoLayout.C0();
        this.c2.X0(1, false);
        l51 l51Var = this.c2;
        l51Var.b3 = true;
        l51Var.a0(null);
        this.c2.u0();
        l51 l51Var2 = this.c2;
        l51Var2.C0 = this.Na;
        if (this.visibleDialog != null) {
            l51Var2.show();
        } else {
            showDialog(l51Var2);
        }
    }

    public final void yb(long j) {
        mr1 mr1Var;
        z77 messageObject;
        int r7;
        int abs;
        int i = -1;
        if (this.E0 != null && (mr1Var = this.G0) != null && mr1Var.y < 0) {
            int i2 = 0;
            if (this.b7[0] && mr1Var.K0() == 0) {
                this.K7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.E0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.E0.getChildAt(childCount);
                this.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && (childAt instanceof hc2) && (messageObject = ((hc2) childAt).getMessageObject()) != null && messageObject.g2() == j && (abs = Math.abs((r7 = r7(childAt)))) < i3) {
                    i = messageObject.j1();
                    i2 = r7;
                    i3 = abs;
                }
            }
            this.K7 = i;
            this.L7 = i2;
            return;
        }
        this.K7 = -1;
    }

    public final void yc(boolean z) {
        if (this.q3 != null && !l8() && !this.ea) {
            if (this.q3.getTag() == null) {
                AnimatorSet animatorSet = this.z3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.q3.setTag(1);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.z3 = animatorSet2;
                animatorSet2.setDuration(150L);
                this.z3.playTogether(ObjectAnimator.ofFloat(this.q3, View.ALPHA, 1.0f));
                this.z3.addListener(new wp1(this, (byte) 5));
                this.z3.start();
            }
            if (!z) {
                Y7();
                this.t3 = (short) 1000;
            }
        }
    }

    public final void yd() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.C1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.M9 && !J7() && !this.e0.d1() && !this.yb && (!this.L3 || getMediaDataController().c1.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.m6 != 0 && SystemClock.elapsedRealtime() >= this.m6 + 150) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.D1 = false;
        } else {
            this.a8 = 0;
            this.G6 = 0;
            z2 = true;
        }
        xr1 xr1Var = this.e0;
        if (xr1Var != null && xr1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        wz1 wz1Var = this.C1;
        if (z && !z3) {
            z4 = true;
        }
        wz1Var.e(1, z4, z2);
    }

    @Override
    public final boolean z() {
        xr1 xr1Var = this.e0;
        if (xr1Var != null && xr1Var.c1()) {
            return true;
        }
        return false;
    }

    public final void z5(Runnable runnable, wk wkVar, boolean z) {
        if (wkVar != null && z) {
            zv0 zv0Var = new zv0(this, wkVar, runnable, (byte) 27);
            l0b u = l0b.u(this.currentAccount, wkVar.a);
            if (!u.e) {
                u.n(zv0Var, true, true);
                return;
            } else {
                zv0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void z6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.z6(int, java.lang.Object[]):void");
    }

    public final int z7(int i) {
        SparseIntArray sparseIntArray = this.o5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = ae;
            ae = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void z8(boolean z, jxb jxbVar, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLMethod tLMethod) {
        int i;
        boolean z5;
        this.Db = false;
        boolean z6 = true;
        if (!z && (jxbVar != null || !(tLObject instanceof g8d))) {
            if (z3) {
                this.Eb = false;
            }
            if (jxbVar != null) {
                sk.c0(this.currentAccount, jxbVar, this, tLMethod, new Object[0]);
            }
        } else {
            if (tLObject instanceof g8d) {
                g8d g8dVar = (g8d) tLObject;
                getMessagesController().o4(g8dVar.users, false);
                getMessagesController().h4(g8dVar.chats, false);
            }
            iqb O0 = getMessagesController().O0(Long.valueOf(j));
            if (O0 != null) {
                if (z2 && !z3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                O0.in_news = z5;
                if (z3) {
                    O0.left = true;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(O0);
                getMessagesStorage().s1(null, arrayList, true, true);
                this.e = O0;
            }
            if (z3) {
                getMessagesController().V(3, -j, false);
            }
            getNotificationCenter().k(ws7.Q, Long.valueOf(j));
            getMessagesController().m5(null);
            getNotificationCenter().k(ws7.r, new Object[0]);
            ws7 notificationCenter = getNotificationCenter();
            int i2 = gg7.A5;
            notificationCenter.k(2, 8192);
            if (z4 && z2 && !z3 && h8() && !isFinishing()) {
                this.Fb = true;
                om1 om1Var = this.Jb;
                pm.r(om1Var);
                pm.i3(om1Var, 3000L);
            }
            if (!isFinishing()) {
                if (z4) {
                    i = 2131752458;
                } else if (z3) {
                    i = 2131752238;
                } else if (z2) {
                    i = 2131752239;
                } else {
                    i = 2131752460;
                }
                pc(i);
            }
        }
        if (this.I0 != null) {
            nc(false, true);
            if (!this.Fb && !this.Ib) {
                z6 = false;
            }
            hd(z6);
            this.Ib = false;
        }
    }

    public final void z9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.z77 r11, defpackage.hc2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu1.z9(java.lang.String, android.text.style.CharacterStyle, z77, hc2, int, int):void");
    }

    public final void za(final CharacterStyle characterStyle, final String str, boolean z, final hc2 hc2Var, final z77 z77Var) {
        fac facVar;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (hc2Var != null) {
                    hc2Var.x3(-1);
                }
                String substring = str.substring(1);
                tq1 ka = ka(hc2Var, characterStyle);
                TLObject g2 = getMessagesController().g2(substring);
                bn1 bn1Var = new bn1(this, ka, hc2Var, substring, characterStyle);
                ?? tLMethod = new TLMethod();
                tLMethod.username = substring;
                ka.b = new nm1(this, getConnectionsManager().sendRequest(tLMethod, new zo0(this, g2, bn1Var, substring, ka, (byte) 4)), (byte) 7);
                ka.d();
                return;
            } else if (characterStyle == null) {
                sy0 sy0Var = new sy0(1, (wue) this.Na, (Context) getParentActivity(), false);
                sy0Var.D();
                if (str.startsWith("video?")) {
                    i = Utilities.A(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    sy0Var.R = pm.h0(i2, false, false);
                    sy0Var.S = false;
                } else {
                    sy0Var.R = j4h.d(str, true);
                    sy0Var.S = false;
                    sy0Var.T = true;
                }
                CharSequence[] charSequenceArr = (i8() || !(z77Var == null || (facVar = z77Var.k) == null || !facVar.noforwards)) ? new CharSequence[]{rf6.M0(2131747349, null)} : new CharSequence[]{rf6.M0(2131747349, null), rf6.M0(2131751690, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        wu1.this.z9(str, characterStyle, z77Var, hc2Var, i2, i3);
                    }
                };
                sy0Var.O = charSequenceArr;
                sy0Var.N = onClickListener;
                sy0Var.J0 = new n1(hc2Var, (byte) 12);
                showDialog(sy0Var);
                return;
            } else {
                if (hc2Var != null) {
                    hc2Var.x3(-1);
                }
                s6(hc2Var, z77Var, characterStyle, str);
                return;
            }
        }
        ja(z77Var, false, false);
        String c = j4h.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!gd2.O(this.e, lowerCase) && !iif.t(this.f, lowerCase)) {
                if (str.startsWith("@")) {
                    getMessagesController().M3(lowerCase, this, 0, ka(hc2Var, characterStyle));
                    return;
                } else {
                    Za(0, str, characterStyle, hc2Var, false);
                    return;
                }
            }
            fr1 fr1Var = this.t1;
            if (fr1Var != null) {
                fr1Var.e(false, false);
            } else {
                gc();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Za(0, str, characterStyle, hc2Var, false);
        } else {
            int i3 = this.k4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new hi5(str, this.resourceProvider));
                    return;
                } else {
                    Da(str, false);
                    return;
                }
            }
            this.w9.w(str);
            if (this.k4 != 7) {
                finishFragment();
            }
        }
    }

    public final void zb() {
        int i;
        int i2;
        jr1 jr1Var = this.E0;
        if (jr1Var != null && this.G0 != null) {
            for (int childCount = jr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.E0.getChildAt(childCount);
                this.E0.getClass();
                i2 = RecyclerView.U(childAt);
                if (i2 >= 0 && mmh.d(childAt)) {
                    i = r7(childAt);
                    break;
                }
            }
        }
        i = 0;
        i2 = -1;
        if (i2 >= 0) {
            this.G0.g1(i2, i);
        }
    }

    public final void zc(boolean z) {
        if (this.r3 != null && !l8()) {
            if (this.r3.getTag() == null) {
                ValueAnimator valueAnimator = this.A3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.r3.setTag(1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B3, 1.0f);
                this.A3 = ofFloat;
                ofFloat.setDuration(150L);
                this.A3.addUpdateListener(new jm1(this, (byte) 3));
                this.A3.addListener(new wp1(this, (byte) 7));
                this.A3.start();
            }
            if (!z) {
                Y7();
                this.t3 = (short) 1000;
            }
        }
    }

    public final void zd() {
        wz1 wz1Var = this.C1;
        kz kzVar = this.w;
        if (wz1Var != null) {
            this.C1.setTranslationY((((-kzVar.d()) - this.Y.getInputBubbleHeight()) - C7(v7f.c)) - pm.M(13.0f));
        }
        if (this.w1 != null) {
            this.w1.setTranslationY((-kzVar.d()) - pm.M(16.0f));
        }
    }

    @Override
    public final void Z() {
    }

    public void va(boolean z) {
    }
}
