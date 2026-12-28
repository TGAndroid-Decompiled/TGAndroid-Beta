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
import org.telegram.tgnet.tl.TL_iv;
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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.l;
import org.telegram.ui.m;
public class yv1 extends e implements uv7, tm3, mj6, r42, o02, vp4, yx5, kc4 {
    public static int Yd = 22;
    public static float Zd = 1.4f;
    public static int ae = 10;
    public static Pattern be;
    public static Pattern ce;
    public static Pattern de;
    public static final int[] ee = {yv7.x, yv7.y, yv7.z, yv7.A, yv7.b0, yv7.E0, yv7.v0, yv7.Y0, yv7.g1, yv7.V1, yv7.F, yv7.s, yv7.W, yv7.G0, yv7.H0, yv7.I4, yv7.m3, yv7.y4, yv7.K};
    public static boolean fe = false;
    public static final int[] ge = {1, 1, 1, 2, 2, 3, 4, 6};
    public static final int[] he = {3, 4, 5, 7, 9};
    public static final Rect ie = new Rect();
    public p7 A0;
    public p7 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public xa7 A5;
    public int A6;
    public LinearGradient A7;
    public g19 A8;
    public int A9;
    public boolean Aa;
    public long Ab;
    public int Ac;
    public long Ad;
    public ClippingImageView B0;
    public he2 B1;
    public ym5 B2;
    public float B3;
    public boolean B4;
    public ra7 B5;
    public int B6;
    public boolean B7;
    public x09 B8;
    public boolean B9;
    public boolean Ba;
    public t10 Bb;
    public int Bc;
    public ibd Bd;
    public jie C0;
    public z02 C1;
    public boolean C2;
    public boolean C3;
    public boolean C4;
    public bb7 C5;
    public int C6;
    public boolean C7;
    public final xo6 C8;
    public boolean C9;
    public yv1 Ca;
    public n41 Cb;
    public boolean Cc;
    public pcd Cd;
    public pp6 D0;
    public boolean D1;
    public ym5 D2;
    public boolean D3;
    public boolean D4;
    public hd7 D5;
    public int D6;
    public byte D7;
    public String D8;
    public qu1 D9;
    public float Da;
    public boolean Db;
    public boolean Dc;
    public boolean Dd;
    public cs1 E0;
    public int E1;
    public ym5 E2;
    public boolean E3;
    public int E4;
    public xa7 E5;
    public final ArrayList E6;
    public boolean E7;
    public long E8;
    public View E9;
    public AnimatorSet Ea;
    public boolean Eb;
    public boolean Ec;
    public rv1 Ed;
    public es1 F0;
    public int F1;
    public ym5 F2;
    public boolean F3;
    public int F4;
    public ra7 F5;
    public boolean F6;
    public boolean F7;
    public String F8;
    public boolean F9;
    public final oq1 Fa;
    public boolean Fb;
    public int Fc;
    public kv1 Fd;
    public fs1 G0;
    public n41 G1;
    public ym5 G2;
    public boolean G3;
    public int G4;
    public ra7 G5;
    public int G6;
    public int G7;
    public boolean G8;
    public boolean G9;
    public x99 Ga;
    public String Gb;
    public int Gc;
    public q3b Gd;
    public sr1 H;
    public ku1 H0;
    public bt1 H1;
    public ym5 H2;
    public qzc H3;
    public en1 H4;
    public xa7 H5;
    public int H6;
    public boolean H7;
    public boolean H8;
    public boolean H9;
    public rf2 Ha;
    public String Hb;
    public int Hc;
    public boolean Hd;
    public sr1 I;
    public ws1 I0;
    public ps1 I1;
    public od2 I2;
    public tub I3;
    public final SparseArray I4;
    public pv1 I5;
    public int I6;
    public boolean I7;
    public String I8;
    public float I9;
    public n6a Ia;
    public boolean Ib;
    public CharacterStyle Ic;
    public boolean Id;
    public final wg9 J;
    public boolean J0;
    public ms1 J1;
    public int J2;
    public id9 J3;
    public final ArrayList J4;
    public boolean J5;
    public boolean J6;
    public boolean J7;
    public String J8;
    public float J9;
    public boolean Ja;
    public final gn1 Jb;
    public String Jc;
    public float Jd;
    public final wg9 K;
    public kd6 K0;
    public byte K1;
    public int K2;
    public boolean K3;
    public final ArrayList K4;
    public xa7 K5;
    public final ArrayList K6;
    public int K7;
    public xa7 K8;
    public VelocityTracker K9;
    public hg2 Ka;
    public xa7 Kb;
    public d21 Kc;
    public float Kd;
    public final iu3 L;
    public TextView L0;
    public boolean L1;
    public ym5 L2;
    public boolean L3;
    public int L4;
    public int L5;
    public final SparseArray[] L6;
    public int L7;
    public xa7 L8;
    public boolean L9;
    public wv1 La;
    public boolean Lb;
    public boolean Lc;
    public final fo0 Ld;
    public final int M;
    public vy0 M0;
    public kl5 M1;
    public ym5 M2;
    public String M3;
    public boolean M4;
    public xa7 M5;
    public final SparseArray M6;
    public boolean M7;
    public int M8;
    public boolean M9;
    public yv1 Ma;
    public boolean Mb;
    public m00 Mc;
    public final fo0 Md;
    public final d75 N;
    public RadialProgressView N0;
    public ze N1;
    public ym5 N2;
    public String N3;
    public boolean N4;
    public boolean N5;
    public final SparseArray N6;
    public gn1 N7;
    public boolean N8;
    public tt1 N9;
    public wv1 Na;
    public int Nb;
    public boolean Nc;
    public final fo0 Nd;
    public final d75 O;
    public int O0;
    public ym5 O1;
    public zjf O2;
    public int O3;
    public int O4;
    public boolean O5;
    public final HashMap O6;
    public String O7;
    public boolean O8;
    public boolean O9;
    public t02 Oa;
    public int Ob;
    public boolean Oc;
    public final fo0 Od;
    public kn0 P;
    public int P0;
    public ym5 P1;
    public View P2;
    public int P3;
    public final ArrayList P4;
    public boolean P5;
    public final SparseArray P6;
    public boolean P7;
    public String P8;
    public float P9;
    public final yd2 Pa;
    public int Pb;
    public final RectF Pc;
    public final fo0 Pd;
    public kn0 Q;
    public int Q0;
    public ym5 Q1;
    public ot1 Q2;
    public int Q3;
    public final HashMap Q4;
    public boolean Q5;
    public final xo6 Q6;
    public boolean Q7;
    public us1 Q8;
    public ks1 Q9;
    public o6d Qa;
    public boolean Qb;
    public ze Qc;
    public final fo0 Qd;
    public final e75 R;
    public int R0;
    public ym5 R1;
    public t91 R2;
    public UndoView R3;
    public xa7 R4;
    public int R5;
    public final ArrayList R6;
    public int R7;
    public od2 R8;
    public od2 R9;
    public z3d Ra;
    public j01 Rb;
    public long Rc;
    public final fo0 Rd;
    public kn0 S;
    public int S0;
    public ym5 S1;
    public sm8 S2;
    public nt1 S3;
    public int S4;
    public boolean S5;
    public final SparseArray S6;
    public int S7;
    public ry S8;
    public lo4 S9;
    public boolean Sa;
    public xe4 Sb;
    public final gn1 Sc;
    public final iii Sd;
    public ze T;
    public Drawable T0;
    public ym5 T1;
    public boolean T2;
    public n41 T3;
    public int T4;
    public TLRPC.PhotoSize T5;
    public final xo6 T6;
    public int T7;
    public yw9 T8;
    public boolean T9;
    public boolean Ta;
    public fha Tb;
    public int Tc;
    public final Rect Td;
    public boolean U;
    public Drawable U0;
    public zt1 U1;
    public final cg0[] U2;
    public boolean U3;
    public final ArrayList U4;
    public TLRPC.PhotoSize U5;
    public final xo6 U6;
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
    public final xv1[] V2;
    public int V3;
    public gn1 V4;
    public TLObject V5;
    public final int[] V6;
    public int V7;
    public boolean V8;
    public ValueAnimator V9;
    public final vt0 Va;
    public int Vb;
    public Pattern Vc;
    public boolean Vd;
    public zc W;
    public boolean W0;
    public ahd W1;
    public final hua[] W2;
    public boolean W3;
    public boolean W4;
    public int W5;
    public final int[] W6;
    public int W7;
    private Path W8;
    public ValueAnimator W9;
    public final et1 Wa;
    public int Wb;
    public xa7 Wc;
    public jp8 Wd;
    public us1 X;
    public int X0;
    public ji1 X1;
    public final ov1[] X2;
    public h64 X3;
    public boolean X4;
    public boolean X5;
    public final int[] X6;
    public int X7;
    public final gn1 X8;
    public boolean X9;
    public int Xa;
    public boolean Xb;
    public in1 Xc;
    public final Rect Xd;
    public tb2 Y;
    public final Set Y0;
    public boolean Y1;
    public NumberTextView Y2;
    public boolean Y3;
    public boolean Y4;
    public boolean Y5;
    public final int[] Y6;
    public int Y7;
    public final y65 Y8;
    public float Y9;
    public int Ya;
    public boolean Yb;
    public ArrayList Yc;
    public View Z;
    public final Set Z0;
    public m00 Z1;
    public int Z2;
    public xa7 Z3;
    public byte Z4;
    public TLRPC.PhotoSize Z5;
    public final boolean[] Z6;
    public boolean Z7;
    public kn0 Z8;
    public float Z9;
    public qo1 Za;
    public xo6 Zb;
    public final v37 Zc;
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
    public xo6 ac;
    public final hw1 ad;
    public boolean b;
    public FrameLayout b0;
    public boolean b1;
    public js1 b2;
    public boolean b3;
    public xa7 b4;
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
    public final rsf c0;
    public ym5 c1;
    public w51 c2;
    public ImageView c3;
    public xa7 c4;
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
    public n02 d0;
    public ym5 d1;
    public k7 d2;
    public RadialProgressView d3;
    public ie d4;
    public final SparseArray d5;
    public j2d d6;
    public boolean d7;
    public boolean d8;
    public Matrix d9;
    public float da;
    public int db;
    public Paint dc;
    public boolean dd;
    public tub e;
    public rs1 e0;
    public ym5 e1;
    public TextView e2;
    public ImageView e3;
    public ov e4;
    public int e5;
    public ArrayList e6;
    public boolean e7;
    public boolean e8;
    public Paint e9;
    public boolean ea;
    public int eb;
    public long ec;
    public long ed;
    public qzc f;
    public ss1 f0;
    public a12 f1;
    public boolean f2;
    public AnimatorSet f3;
    public kj7 f4;
    public final int[] f5;
    public String f6;
    public boolean f7;
    public boolean f8;
    public final Paint f9;
    public boolean fa;
    public zs1 fb;
    public it1 fc;
    public boolean fd;
    public ie g0;
    public boolean g1;
    public TextView g2;
    public FrameLayout g3;
    public w02 g4;
    public int g5;
    public zx4 g6;
    public int g7;
    public int g8;
    public float g9;
    public int ga;
    public at1 gb;
    public boolean gc;
    public boolean gd;
    public TLRPC.EncryptedChat h;
    public int h0;
    public vs1 h1;
    public TextView h2;
    public oq1 h3;
    public int h4;
    public boolean h5;
    public dwb h6;
    public int h7;
    public boolean h8;
    public boolean h9;
    public long ha;
    public boolean hb;
    public boolean hc;
    public boolean hd;
    public p7 i0;
    public zv1 i1;
    public ct1 i2;
    public TextView i3;
    public wrb i4;
    public int i5;
    public kq1 i6;
    public long i7;
    public xa7 i8;
    public View i9;
    public float ia;
    public float ib;
    public boolean ic;
    public boolean id;
    public us2 j0;
    public FrameLayout j1;
    public TextView j2;
    public TextView j3;
    public String j4;
    public int j5;
    public final LongSparseIntArray j6;
    public boolean j7;
    public xa7 j8;
    public float j9;
    public float ja;
    public int jb;
    public ArrayList jc;
    public boolean jd;
    public q6 k0;
    public LinearLayout k1;
    public nwe k2;
    public us1 k3;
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
    public p7 l0;
    public sb2 l1;
    public o51 l2;
    public ImageView l3;
    public int l4;
    public boolean l5;
    public boolean l6;
    public final ArrayList l7;
    public boolean l8;
    public Integer l9;
    public boolean la;
    public w37 lb;
    public boolean lc;
    public boolean ld;
    public p7 m0;
    public om1 m1;
    public kd6 m2;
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
    public r7 n0;
    public r99 n1;
    public ImageView n2;
    public vo n3;
    public String n4;
    public final SparseIntArray n5;
    public boolean n6;
    public final Paint n7;
    public long n8;
    public boolean n9;
    public long na;
    public float nb;
    public boolean nc;
    public tz nd;
    public r7 o0;
    public t1 o1;
    public jq0 o2;
    public vo o3;
    public byte[] o4;
    public final SparseIntArray o5;
    public boolean o6;
    public final ColorMatrix o7;
    public String o8;
    public AnimatorSet o9;
    public int oa;
    public mt1 ob;
    public final int[] oc;
    public int od;
    public r7 p0;
    public wff p1;
    public TextView p2;
    public vo p3;
    public String p4;
    public boolean p5;
    public boolean p6;
    public final w97 p7;
    public Integer p8;
    public m8 p9;
    public int pa;
    public final ut1 pb;
    public od2 pc;
    public myb pd;
    public r7 q0;
    public pu1 q1;
    public ls1 q2;
    public is1 q3;
    public xa7 q4;
    public boolean q5;
    public long q6;
    public final x97 q7;
    public byte[] q8;
    public boolean q9;
    public int qa;
    public final au1 qb;
    public od2 qc;
    public boolean qd;
    public long r;
    public nve r0;
    public w92 r1;
    public FrameLayout r2;
    public hs1 r3;
    public xa7 r4;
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
    public p7 s0;
    public final ArrayList s1;
    public ls1 s2;
    public om1 s3;
    public boolean s4;
    public boolean s5;
    public int s6;
    public int s7;
    public int s8;
    public int s9;
    public boolean sa;
    public final vq1 sb;
    public boolean sc;
    public hr1 sd;
    public r7 t0;
    public xr1 t1;
    public FrameLayout t2;
    public short t3;
    public ArrayList t4;
    public boolean t5;
    public final SparseArray[] t6;
    public int t7;
    public m00 t8;
    public a8[] t9;
    public boolean ta;
    public final cr1 tb;
    public int tc;
    public boolean td;
    public q6 u0;
    public vo u1;
    public TextView u2;
    public s u3;
    public xa7 u4;
    public boolean u5;
    public final SparseArray[] u6;
    public final Matrix u7;
    public String u8;
    public a8 u9;
    public boolean ua;
    public final rr1 ub;
    public HashMap uc;
    public int ud;
    public boolean v0;
    public cp1 v1;
    public kp4 v2;
    public View v3;
    public TLRPC.TL_forumTopic v4;
    public long v5;
    public final SparseArray[] v6;
    public LinearGradient v7;
    public ne2 v8;
    public final os1 v9;
    public z97 va;
    public final lv1 vb;
    public gn1 vc;
    public int vd;
    public final oz w;
    public RadialProgressView w0;
    public enb w1;
    public zab w2;
    public boolean w3;
    public long w4;
    public boolean w5;
    public boolean w6;
    public int w7;
    public boolean w8;
    public lu1 w9;
    public float wa;
    public final gn1 wb;
    public byte wc;
    public int wd;
    public sr1 x;
    public p7 x0;
    public p7 x1;
    public ym5 x2;
    public boolean x3;
    public int x4;
    public boolean x5;
    public int x6;
    public int x7;
    public boolean x8;
    public xs1 x9;
    public float xa;
    public final gn1 xb;
    public bd xc;
    public int xd;
    public sr1 y;
    public p7 y0;
    public p7 y1;
    public ym5 y2;
    public boolean y3;
    public tub y4;
    public boolean y5;
    public int y6;
    public final Paint y7;
    public vub y8;
    public int y9;
    public ve2 ya;
    public boolean yb;
    public un2 yc;
    public int yd;
    public p7 z0;
    public p7 z1;
    public ym5 z2;
    public AnimatorSet z3;
    public boolean z4;
    public xa7 z5;
    public int z6;
    public final Matrix z7;
    public rzc z8;
    public int z9;
    public Animator za;
    public boolean zb;
    public ze zc;
    public boolean zd;

    public yv1(Bundle bundle) {
        super(bundle);
        kn0 kn0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new oz(this, new gn1(this, (byte) 5), (byte) 1);
        wg9 wg9Var = new wg9(0, false);
        this.J = wg9Var;
        wg9 wg9Var2 = new wg9(0, false);
        this.K = wg9Var2;
        this.c0 = new rsf();
        this.O0 = aje.Bi;
        this.X0 = -1;
        this.Y0 = Collections.newSetFromMap(new WeakHashMap());
        this.Z0 = Collections.newSetFromMap(new WeakHashMap());
        this.s1 = new ArrayList();
        this.U2 = new cg0[2];
        this.V2 = new xv1[2];
        this.W2 = new hua[2];
        this.X2 = new ov1[2];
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
        this.Q6 = new xo6();
        this.R6 = new ArrayList();
        this.S6 = new SparseArray();
        this.T6 = new xo6();
        this.U6 = new xo6();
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
        this.p7 = new w97();
        this.q7 = new x97(0, false, false, new ve(this, (byte) 2));
        this.u7 = new Matrix();
        Paint paint = new Paint(1);
        this.y7 = paint;
        this.z7 = new Matrix();
        this.K7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(1.0f));
        this.W7 = Integer.MAX_VALUE;
        this.X7 = -1;
        this.f8 = true;
        this.k8 = Integer.MAX_VALUE;
        this.r8 = -1;
        this.s8 = -10000;
        this.C8 = new xo6();
        this.X8 = new gn1(this, (byte) 6);
        y65 y65Var = new y65();
        this.Y8 = y65Var;
        this.Z8 = new kn0(y65Var, y65Var, y65Var);
        this.f9 = new Paint(1);
        this.g9 = 0.0f;
        this.j9 = 1.0f;
        this.k9 = 0.0f;
        this.q9 = true;
        this.v9 = new os1(this);
        this.T9 = true;
        this.Fa = new oq1(this, (byte) 1);
        this.Pa = new yd2(this);
        this.Va = new vt0(this, (byte) 2);
        this.Wa = new et1(this);
        this.Ya = -1;
        this.pb = new ut1(this);
        this.qb = new au1(this);
        this.sb = new vq1(this);
        this.tb = new cr1(this);
        this.ub = new rr1(this);
        this.vb = new lv1(this);
        this.wb = new gn1(this, (byte) 13);
        this.xb = new gn1(this, (byte) 16);
        this.Jb = new gn1(this, (byte) 18);
        this.Ob = Integer.MIN_VALUE;
        this.oc = new int[2];
        this.Pc = new RectF();
        this.Sc = new gn1(this, (byte) 19);
        this.Zc = new v37((byte) 9);
        this.ad = new Object();
        this.td = false;
        h63 h63Var = h63.h;
        this.Ld = new fo0(0, this, h63Var, 320L, false);
        this.Md = new fo0(1, this, h63.g, 420L, false);
        this.Nd = new fo0(2, this, h63Var, 520L, false);
        this.Od = new fo0(3, this, h63Var, 320L, false);
        this.Pd = new fo0(4, this, h63Var, 320L, false);
        this.Qd = new fo0(5, this, h63Var, 320L, false);
        this.Rd = new fo0(6, this, h63Var, 320L, false);
        gn1 gn1Var = new gn1(this, (byte) 23);
        ?? obj = new Object();
        obj.b = new float[32];
        obj.a = 1;
        obj.d = new ej9(obj, hp.a, 240L);
        obj.c = gn1Var;
        this.Sd = obj;
        Rect rect = new Rect();
        this.Td = rect;
        this.Ud = Collections.singletonList(rect);
        this.Xd = new Rect();
        ?? obj2 = new Object();
        this.R = obj2;
        if (Build.VERSION.SDK_INT >= 31 && fna.f()) {
            iu3 iu3Var = new iu3(false);
            this.L = iu3Var;
            this.M = Math.max(0, nm.M(48.0f) - Math.min(nm.n, nm.m));
            d75 d75Var = new d75(obj2);
            this.O = d75Var;
            d75Var.d = iu3Var;
            d75Var.e = -3;
            d75Var.f = obj2;
            kn0 kn0Var2 = new kn0(d75Var, d75Var, d75Var);
            this.Q = kn0Var2;
            kn0Var2.k = true;
            if (crh.e(262144)) {
                d75 d75Var2 = new d75(obj2);
                this.N = d75Var2;
                d75Var2.d = iu3Var;
                d75Var2.e = -2;
                d75Var2.f = obj2;
                kn0Var = new kn0(d75Var2, d75Var2, d75Var2);
                this.P = kn0Var;
                kn0Var.k = true;
            } else {
                this.N = null;
                kn0Var = this.Q;
                this.P = kn0Var;
            }
        } else {
            this.L = null;
            this.M = 0;
            this.N = null;
            this.O = null;
            kn0Var = new kn0(obj2, obj2, obj2);
            this.P = kn0Var;
            this.Q = new kn0(obj2, obj2, obj2);
        }
        kn0 kn0Var3 = new kn0(obj2, obj2, obj2);
        this.S = kn0Var3;
        kn0Var3.g = wg9Var;
        kn0Var.g = wg9Var;
        this.Q.g = wg9Var;
        this.Z8.g = new wg9(0, false);
        this.S.f = wg9Var2;
        this.P.f = wg9Var2;
        this.Q.f = wg9Var2;
        this.Z8.f = wg9Var2;
    }

    public static void M6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, ki6.M0(2131746004, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, ki6.M0(2131744715, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new a3f(nm.r1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ki6.M0(2131747984, null));
            spannableStringBuilder3.setSpan(new a3f(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || nm.Z0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(ki6.M0(2131743886, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new the(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(ki6.M0(2131743338, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new the(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, ki6.M0(2131751667, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, ki6.M0(2131750508, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, ki6.M0(2131745901, null));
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

    public static TLRPC.TL_message V5(TLRPC.Message message) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = message.id;
        tL_message.from_id = message.from_id;
        tL_message.from_boosts_applied = message.from_boosts_applied;
        tL_message.peer_id = message.peer_id;
        tL_message.saved_peer_id = message.saved_peer_id;
        tL_message.date = message.date;
        tL_message.expire_date = message.expire_date;
        tL_message.action = message.action;
        tL_message.message = message.message;
        tL_message.flags = message.flags;
        tL_message.flags2 = message.flags2;
        tL_message.mentioned = message.mentioned;
        tL_message.media_unread = message.media_unread;
        tL_message.out = message.out;
        tL_message.unread = message.unread;
        tL_message.entities = message.entities;
        tL_message.via_bot_name = message.via_bot_name;
        tL_message.reply_markup = message.reply_markup;
        tL_message.views = message.views;
        tL_message.forwards = message.forwards;
        tL_message.replies = message.replies;
        tL_message.edit_date = message.edit_date;
        tL_message.silent = message.silent;
        tL_message.post = message.post;
        tL_message.from_scheduled = message.from_scheduled;
        tL_message.legacy = message.legacy;
        tL_message.edit_hide = message.edit_hide;
        tL_message.pinned = message.pinned;
        tL_message.fwd_from = message.fwd_from;
        tL_message.via_bot_id = message.via_bot_id;
        tL_message.via_business_bot_id = message.via_business_bot_id;
        tL_message.reply_to = message.reply_to;
        tL_message.post_author = message.post_author;
        tL_message.grouped_id = message.grouped_id;
        tL_message.reactions = message.reactions;
        tL_message.restriction_reason = message.restriction_reason;
        tL_message.ttl_period = message.ttl_period;
        tL_message.quick_reply_shortcut_id = message.quick_reply_shortcut_id;
        tL_message.effect = message.effect;
        tL_message.noforwards = message.noforwards;
        tL_message.invert_media = message.invert_media;
        tL_message.offline = message.offline;
        tL_message.factcheck = message.factcheck;
        tL_message.send_state = message.send_state;
        tL_message.fwd_msg_id = message.fwd_msg_id;
        tL_message.params = message.params;
        tL_message.random_id = message.random_id;
        tL_message.local_id = message.local_id;
        tL_message.dialog_id = message.dialog_id;
        tL_message.ttl = message.ttl;
        tL_message.destroyTime = message.destroyTime;
        tL_message.destroyTimeMillis = message.destroyTimeMillis;
        tL_message.layer = message.layer;
        tL_message.seq_in = message.seq_in;
        tL_message.seq_out = message.seq_out;
        tL_message.with_my_score = message.with_my_score;
        tL_message.replyMessage = message.replyMessage;
        tL_message.reqId = message.reqId;
        tL_message.realId = message.realId;
        tL_message.stickerVerified = message.stickerVerified;
        tL_message.isThreadMessage = message.isThreadMessage;
        tL_message.voiceTranscription = message.voiceTranscription;
        tL_message.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
        tL_message.voiceTranscriptionRated = message.voiceTranscriptionRated;
        tL_message.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
        tL_message.voiceTranscriptionForce = message.voiceTranscriptionForce;
        tL_message.voiceTranscriptionId = message.voiceTranscriptionId;
        tL_message.premiumEffectWasPlayed = message.premiumEffectWasPlayed;
        tL_message.originalLanguage = message.originalLanguage;
        tL_message.translatedToLanguage = message.translatedToLanguage;
        tL_message.translatedText = message.translatedText;
        tL_message.replyStory = message.replyStory;
        tL_message.quick_reply_shortcut = message.quick_reply_shortcut;
        return tL_message;
    }

    public static boolean b8(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static void bc(float f, int i, View view) {
        xa7 xa7Var;
        if (view instanceof od2) {
            od2 od2Var = (od2) view;
            od2Var.Bb = i;
            if (od2Var.Ab != f) {
                od2Var.Ab = f;
                if (!od2Var.O5.isEmpty() || (od2Var.q2() && (xa7Var = od2Var.W5) != null && xa7Var.e6())) {
                    od2Var.invalidate();
                }
            }
        } else if (view instanceof om1) {
            ((om1) view).h0(f, i);
        } else if (view instanceof rc2) {
            rc2 rc2Var = (rc2) view;
            if (rc2Var.e != f) {
                rc2Var.invalidate();
            }
            rc2Var.e = f;
            rc2Var.f = i;
        } else if (view instanceof j6f) {
            j6f j6fVar = (j6f) view;
            if (Math.abs(j6fVar.R - f) > 0.01f || i != j6fVar.S) {
                j6fVar.invalidate();
            }
            j6fVar.S = i;
            j6fVar.R = f;
        } else if (view instanceof kq0) {
            kq0 kq0Var = (kq0) view;
            kq0Var.d = i;
            kq0Var.e = f;
        }
    }

    public static ArrayList c6(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            ufa ufaVar = (ufa) arrayList.get(i);
            String str = ufaVar.c;
            if (str == null) {
                if (ufaVar.a != null) {
                    try {
                        File r0 = nm.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(ufaVar.a);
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
                        tg4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair P0 = nm.P0(str2);
                uu6 uu6Var = new uu6(0, str2, ((Integer) P0.first).intValue(), ufaVar.o, 0, 0);
                uu6Var.m(P0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    uu6Var.a = charSequence;
                }
                arrayList2.add(uu6Var);
            }
        }
        return arrayList2;
    }

    public static boolean c8(od2 od2Var) {
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject != null && fna.B0 && !messageObject.b4()) {
            return true;
        }
        return false;
    }

    public static FrameLayout g6(Activity activity, wie wieVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(nm.M(48.0f));
        frameLayout.setPadding(nm.M(14.0f), nm.M(4.0f), nm.M(14.0f), nm.M(4.0f));
        yb ybVar = new yb(activity, (byte) 21);
        int i2 = 3;
        ybVar.setMaxLines(3);
        ybVar.setGravity(3);
        ybVar.setEllipsize(TextUtils.TruncateAt.END);
        cke.X(ybVar, aje.y8, wieVar);
        ybVar.setTextSize(1, i);
        ybVar.setMaxWidth(nm.M(170.0f));
        ybVar.setText(charSequence);
        if (ki6.a0) {
            i2 = 5;
        }
        frameLayout.addView(ybVar, nqh.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static CharSequence g7(xa7 xa7Var, ra7 ra7Var, int[] iArr) {
        if (xa7Var != null) {
            String I1 = gj7.w1(xa7Var.K1).I1(xa7Var.k.restriction_reason);
            if (!TextUtils.isEmpty(I1)) {
                return I1;
            }
            if (xa7Var.g5() && !xxe.o(xa7Var)) {
                return xa7Var.r2();
            }
            CharSequence charSequence = xa7Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (ra7Var != null) {
                ArrayList arrayList = ra7Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    xa7 xa7Var2 = (xa7) arrayList.get(i);
                    CharSequence charSequence3 = xa7Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = xa7Var2.j1();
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

    public static SpannableStringBuilder i7(long j, xa7 xa7Var, boolean z) {
        tub O0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long d1 = xa7Var.d1();
            int i = xa7Var.K1;
            if (j != d1) {
                int i2 = (d1 > 0L ? 1 : (d1 == 0L ? 0 : -1));
                if (i2 > 0) {
                    qzc b2 = gj7.w1(i).b2(Long.valueOf(d1));
                    if (b2 != null) {
                        spannableStringBuilder.append((CharSequence) hx2.m(0, b2.first_name, b2.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (O0 = gj7.w1(i).O0(Long.valueOf(-d1))) != null) {
                    spannableStringBuilder.append((CharSequence) O0.title).append((CharSequence) ":\n");
                }
            }
        }
        String I1 = gj7.w1(xa7Var.K1).I1(xa7Var.k.restriction_reason);
        if (!TextUtils.isEmpty(I1)) {
            spannableStringBuilder.append((CharSequence) I1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = xa7Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(xa7Var.v);
        return spannableStringBuilder;
    }

    public static yv1 qa(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new yv1(bundle);
    }

    public static yv1 ra(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new yv1(bundle);
    }

    public static long v7(xa7 xa7Var) {
        long j;
        return (xa7Var.k.date + (TimeZone.getDefault().getOffset(1000 * j) / 1000)) / 60;
    }

    @Override
    public final boolean A() {
        rs1 rs1Var = this.e0;
        if (rs1Var != null && rs1Var.b1()) {
            return true;
        }
        return false;
    }

    public final void A5() {
        if (this.S3 != null) {
            return;
        }
        nt1 nt1Var = new nt1(this, getParentActivity(), this, this.Na);
        this.S3 = nt1Var;
        this.q1.addView(nt1Var, 17, nqh.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void A6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.A6(int, java.lang.Object[]):void");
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
                    gj7 messagesController = getMessagesController();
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
                    messagesController.l3(j2, j3, false, 50, i6, 0, z2, i7, i8, 0, i9, j4, i10, i11, this.B4);
                } else {
                    c = 0;
                    j = 0;
                    gj7 messagesController2 = getMessagesController();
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
                    messagesController2.l3(j5, j6, false, 50, 0, 0, z3, i12, i13, 0, i14, j7, i15, i16, this.B4);
                }
            } else {
                c = 0;
                j = 0;
                if (this.i7 != 0 && !zArr[1]) {
                    this.d7 = true;
                    arrayList.add(Integer.valueOf(this.s6));
                    gj7 messagesController3 = getMessagesController();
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
                    messagesController3.l3(j8, 0L, false, 50, i17, 0, z4, i18, i19, 0, i20, j9, i21, i22, this.B4);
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
                gj7 messagesController4 = getMessagesController();
                long j10 = this.i7;
                int i24 = iArr4[1];
                int i25 = iArr3[1];
                int i26 = this.classGuid;
                int i27 = this.k4;
                long j11 = this.w4;
                int i28 = this.G4;
                int i29 = this.s6;
                this.s6 = i29 + 1;
                messagesController4.l3(j10, 0L, false, 50, i24, 0, true, i25, i26, 1, i27, j11, i28, i29, this.B4);
                this.h8 = true;
            } else if (!zArr3[c]) {
                arrayList.add(Integer.valueOf(this.s6));
                gj7 messagesController5 = getMessagesController();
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
                messagesController5.l3(j12, j13, false, 50, i30, 0, true, i31, i32, 1, i33, j14, i34, i35, this.B4);
                this.h8 = true;
            }
        }
    }

    public final void A9(long j, boolean z) {
        if (!this.a5.isEmpty()) {
            SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
            edit.putInt("pin_" + this.q6, ((Integer) this.a5.get(0)).intValue()).commit();
            this.a5.clear();
            this.c5.clear();
            this.e5 = 0;
            this.i5 = 0;
            this.j5 = 0;
            zd(0, true);
        }
        if (pe2.p0(this.e) && pe2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                xl7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new xj7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().h0(j, 0, getMessagesController().n1(-this.e.id));
                getMessagesController().m4.t(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.q6, z);
            xl7 messagesStorage2 = getMessagesStorage();
            long j2 = this.q6;
            messagesStorage2.getClass();
            messagesStorage2.K(new wk7(messagesStorage2, j2, (byte) 0));
            tte tteVar = getMessagesController().m4;
            tteVar.getClass();
            nm.h3(new zq2((Object) tteVar, -this.q6, true, (byte) 6));
        }
        this.j6.put(j, 0);
        nwe nweVar = this.k2;
        if (nweVar != null) {
            nweVar.setAllTopicsHidden(false);
        }
        if (j == this.w4) {
            R5(false, null);
            this.H0.J(false);
        }
    }

    public final void Aa(long j, final xa7 xa7Var, int i, final long j2, final int i2, final int i3, final xa7 xa7Var2) {
        int i4 = i;
        final tub O0 = getMessagesController().O0(Long.valueOf(j));
        final ?? tLMethod = new TLMethod();
        tLMethod.peer = gj7.o1(O0);
        tLMethod.msg_id = i4;
        if (y21.a) {
            tg4.b("getDiscussionMessage chat = " + O0.id + " msg_id = " + i4);
        }
        this.yd = 0;
        this.zd = false;
        this.Bd = null;
        this.Cd = null;
        cs1 cs1Var = this.E0;
        if (cs1Var != null) {
            cs1Var.n1();
        }
        if (this.xd != -1) {
            getConnectionsManager().cancelRequest(this.xd, false);
        }
        if (this.wd != -1) {
            getConnectionsManager().cancelRequest(this.wd, false);
        }
        if (xa7Var2 != null) {
            i4 = xa7Var2.j1();
        }
        this.yd = i4;
        this.zd = false;
        this.Ad = System.currentTimeMillis();
        cs1 cs1Var2 = this.E0;
        if (cs1Var2 != null) {
            cs1Var2.n1();
        }
        final int i5 = this.ud + 1;
        this.ud = i5;
        this.wd = getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final yv1 yv1Var = yv1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final xa7 xa7Var3 = xa7Var2;
                final byd bydVar = tLMethod;
                final tub tubVar = O0;
                final xa7 xa7Var4 = xa7Var;
                nm.h3(new nj1(yv1Var, new Runnable(i6, i7, j3, tLObject, i8, xa7Var3, bydVar, tubVar, xa7Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final xa7 f;
                    public final byd h;
                    public final tub n;
                    public final xa7 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = xa7Var3;
                        this.h = bydVar;
                        this.n = tubVar;
                        this.r = xa7Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final yv1 yv1Var2 = yv1.this;
                        if (this.b != yv1Var2.ud) {
                            return;
                        }
                        yv1Var2.wd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof ibd) {
                            yv1Var2.Bd = (ibd) tLObject2;
                            yv1Var2.getMessagesController().q4(yv1Var2.Bd.users, false);
                            yv1Var2.getMessagesController().j4(yv1Var2.Bd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        ibd ibdVar = yv1Var2.Bd;
                        if (ibdVar != null && ibdVar.messages != null) {
                            for (int i10 = 0; i10 < yv1Var2.Bd.messages.size(); i10++) {
                                TLRPC.Message message = yv1Var2.Bd.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final xa7 xa7Var5 = this.f;
                        final byd bydVar2 = this.h;
                        final tub tubVar2 = this.n;
                        final xa7 xa7Var6 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.peer = yv1Var2.getMessagesController().p1(message2.peer_id);
                            tLMethod2.msg_id = message2.id;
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
                            final int i13 = yv1Var2.vd + 1;
                            yv1Var2.vd = i13;
                            yv1Var2.xd = yv1Var2.getConnectionsManager().sendRequest(tLMethod2, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    nm.h3(new bq1(yv1.this, i13, tLObject3, tL_error2, i11, xa7Var5, bydVar2, tubVar2, i12, xa7Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        yv1Var2.ab(yv1Var2.Bd, yv1Var2.Cd, i11, xa7Var5, bydVar2, tubVar2, i12, xa7Var6);
                    }
                }, (byte) 14));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.wd, this.classGuid);
    }

    public final boolean Ab() {
        rs1 rs1Var = this.e0;
        if (rs1Var != null && rs1Var.c1() && !this.e0.g1 && !MediaController.x().J()) {
            this.t5 = true;
            rs1 rs1Var2 = this.e0;
            this.u5 = rs1Var2.S;
            this.v5 = rs1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void Ac(xa7 xa7Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        n41 G = u41.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new um1(this, i);
        G.k(true);
        this.Z3 = xa7Var;
        this.a4 = i;
    }

    public final void Ad() {
        xa7 xa7Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.B4 && !this.c5.isEmpty() && this.a5.size() == 1 && ((Integer) this.a5.get(0)).intValue() == b() + 1) {
            xa7Var = (xa7) this.c5.get(this.a5.get(0));
        } else {
            xa7Var = null;
        }
        this.r4 = xa7Var;
        if (this.B4 && xa7Var != null && (message = xa7Var.k) != null && (tL_forumTopic = this.v4) != null && !xa7.K5(tL_forumTopic.from_id, message.from_id)) {
            tub tubVar = this.e;
            cic cicVar = this.r4.k.from_id;
            if (tubVar == null) {
                if (cicVar == null) {
                    return;
                }
            } else if (cicVar != null) {
                if (pe2.T(tubVar) && (cicVar instanceof pic)) {
                    if (tubVar.id == cicVar.channel_id) {
                        return;
                    }
                } else if (!pe2.T(tubVar) && (cicVar instanceof ric) && tubVar.id == cicVar.chat_id) {
                    return;
                }
            }
            this.r4 = null;
        }
    }

    public final void B5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Rc > 1000) {
            z = true;
        }
        gn1 gn1Var = this.Sc;
        nm.r(gn1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        nm.i3(gn1Var, j);
    }

    public final void B6(java.lang.Object... r90) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.B6(java.lang.Object[]):void");
    }

    public final float B7(float f) {
        yv1 yv1Var = this.Ma;
        if (yv1Var != null) {
            this = yv1Var;
        }
        a12 a12Var = this.f1;
        if (a12Var == null) {
            return 0.0f;
        }
        return a12Var.c(f);
    }

    public final void B8(uk ukVar, Runnable runnable) {
        if (!this.isFinished) {
            if (uk.n(o5b.u(this.currentAccount, ukVar.a).m()).b < ukVar.b) {
                vk vkVar = ukVar.a;
                if (vkVar == vk.a) {
                    new h7b(getParentActivity(), getResourceProvider(), ukVar.a(), 13, kt4.h(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (vkVar == vk.b) {
                    new zce(getParentActivity(), getResourceProvider(), ukVar, null).show();
                    return;
                } else {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void B9(o1c o1cVar) {
        long j;
        qzc qzcVar = this.b2.getAdapter().A0;
        int i = this.currentAccount;
        qzc qzcVar2 = this.f;
        if (qzcVar2 != null) {
            j = qzcVar2.id;
        } else {
            j = this.e.id;
        }
        zwf b = zwf.b(i, j, qzcVar.id, o1cVar.text, o1cVar.url, 1, 0, t7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().m(b) != null) {
            return;
        }
        String I1 = gj7.w1(this.currentAccount).I1(qzcVar.restriction_reason);
        if (!TextUtils.isEmpty(I1)) {
            gj7.w1(this.currentAccount);
            gj7.m5(I1, this);
            return;
        }
        ny0 ny0Var = new ny0(getParentActivity(), getResourceProvider());
        ny0Var.B(false);
        ny0Var.F0 = true;
        ny0Var.p0 = getParentActivity();
        ny0Var.x(this, b);
        ny0Var.show();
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
                    xa7 xa7Var = (xa7) sparseArrayArr[i2].valueAt(i3);
                    if (xa7Var.P4()) {
                        i = 3;
                    } else if (xa7Var.f4()) {
                        if (xa7Var.l4()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (xa7Var.M3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            rf2 rf2Var = this.Ha;
            if (rf2Var != null && rf2Var.d()) {
                this.Ha.setHiddenByScroll(true);
            }
            Bundle k = rh4.k(3, "onlySelect", "dialogsType", true);
            k.putInt("messagesCount", this.z6);
            k.putInt("hasPoll", i);
            k.putBoolean("hasInvoice", z2);
            k.putBoolean("canSelectTopics", true);
            zm3 zm3Var = new zm3(k);
            zm3Var.H2 = this;
            presentFragment(zm3Var);
            return;
        }
        if (i8()) {
            if (a() > 0) {
                M0 = ki6.M0(2131750452, null);
            } else if (pe2.T(this.e) && !this.e.megagroup) {
                M0 = ki6.M0(2131750454, null);
            } else {
                M0 = ki6.M0(2131750453, null);
            }
        } else {
            M0 = ki6.M0(2131750455, null);
        }
        if (z) {
            ym5 ym5Var = this.D2;
            if (ym5Var == null) {
                int indexOfChild = this.q1.indexOfChild(this.Y);
                if (indexOfChild != -1) {
                    ym5Var = D4(310.0f, 1, indexOfChild + 1, false);
                    this.D2 = ym5Var;
                } else {
                    return;
                }
            }
            ym5Var.v(M0);
            this.D2.A(this.actionBar.getActionMode().i(11), true);
            return;
        }
        ym5 ym5Var2 = this.E2;
        if (ym5Var2 == null) {
            int indexOfChild2 = this.q1.indexOfChild(this.Y);
            if (indexOfChild2 == -1) {
                return;
            }
            ym5Var2 = D4(310.0f, 3, indexOfChild2 + 1, false);
            this.E2 = ym5Var2;
        }
        ym5Var2.v(M0);
        this.E2.A(this.i1.getForwardButton(), true);
    }

    public final int Bb(defpackage.xa7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.Bb(xa7):int");
    }

    public final void Bc(boolean z) {
        boolean z2;
        z02 z02Var = this.C1;
        if (z02Var != null) {
            if (z && !pe2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            z02Var.e(2, z2, true);
            if (!z) {
                this.a8 = 0;
            }
        }
    }

    public final void Bd(boolean z) {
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
    public final boolean C() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final void C5() {
        int C7 = (int) (C7(jwe.c) + this.Y.getInputBubbleHeight() + this.w.d() + nm.M(9.0f) + nm.M(7.0f));
        this.d0.setFadeZoneBottom(C7);
        int b = trh.b(nm.M(36.0f) + (this.q1.getMeasuredHeight() - C7), 0, this.q1.getMeasuredHeight());
        int measuredWidth = this.q1.getMeasuredWidth();
        Rect rect = ie;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.jb, this.E0.getMeasuredWidth(), nm.M(36.0f) + ((this.E0.getMeasuredHeight() - this.kb) - C7));
    }

    public final void C6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        yv1 yv1Var;
        int i2;
        yv1 yv1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && yv1Var2.y5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    ufa ufaVar = (ufa) arrayList3.get(i3);
                    if (ufaVar.m == null && ufaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((ufa) arrayList3.get(0)).d)) {
                    tfa c = tfa.c(((ufa) arrayList3.get(0)).d, yv1Var2.q6, yv1Var2.K5, yv1Var2.q4, null, false, ((ufa) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    c.K = yv1Var2.h7();
                    vfa.B(yv1Var2.currentAccount).q0(c);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                ufa ufaVar2 = (ufa) arrayList3.get(i4);
                if (ufaVar2.m != null && ufaVar2.k == null) {
                    j5 accountInstance = yv1Var2.getAccountInstance();
                    frb frbVar = ufaVar2.m;
                    HashMap hashMap = ufaVar2.n;
                    int i5 = i4;
                    vfa.R(i, yv1Var2.q6, 0L, yv1Var2.t7(), accountInstance, yv1Var2.I5, yv1Var2.K5, yv1Var2.q4, yv1Var2.h7(), frbVar, hashMap, null, yv1Var2, z);
                    arrayList2 = arrayList;
                    yv1Var = yv1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    yv1Var = yv1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                yv1Var2 = yv1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            yv1 yv1Var3 = yv1Var2;
            if (!arrayList4.isEmpty()) {
                yv1Var3.N6(((ufa) arrayList4.get(0)).d, ((ufa) arrayList4.get(0)).i);
                vfa.W(yv1Var3.getAccountInstance(), arrayList4, yv1Var3.q6, yv1Var3.K5, yv1Var3.q4, null, yv1Var3.I5, false, true, yv1Var3.M5, null, z, i, 0, ((ufa) arrayList4.get(0)).t, null, yv1Var3.h7(), 0L, false, 0L, yv1Var3.t7(), yv1Var3.D5, null, false);
                K4();
                if (i != 0) {
                    int i6 = this.l4;
                    if (i6 == -1) {
                        this.l4 = 0;
                        i6 = 0;
                    }
                    this.l4 = arrayList.size() + i6;
                    Fd(true);
                }
            }
        }
    }

    public final float C7(jwe jweVar) {
        float f;
        nwe nweVar = this.k2;
        if (nweVar != null) {
            float M = nm.M(7.0f);
            float h = nweVar.h(jweVar);
            if (jweVar == jwe.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (nm.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void C8(TLRPC.Document document) {
        this.Q4.put(document, 0);
        vfa.B(this.currentAccount).t0(document, null, this.q6, null, null, null, this.I5, null, true, 0, 0, false, null, h7(), 0L, t7(), this.D5);
    }

    public final void C9(final ArrayList arrayList, ibd ibdVar, final pcd pcdVar, tub tubVar, byd bydVar, final int i, xa7 xa7Var, int i2, int i3, xa7 xa7Var2) {
        boolean z;
        int i4;
        qfc qfcVar;
        vfc vfcVar;
        vfc vfcVar2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && ibdVar != null) {
            this.zd = true;
            this.E0.n1();
            Bundle bundle = new Bundle();
            final long E0 = xa7.E0(((xa7) arrayList.get(0)).k);
            bundle.putLong("chat_id", -E0);
            bundle.putInt("message_id", Math.max(1, ibdVar.read_inbox_max_id));
            bundle.putInt("unread_count", ibdVar.unread_count);
            if (pcdVar != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            yv1 yv1Var = new yv1(bundle);
            yv1Var.cc(arrayList, tubVar, bydVar.msg_id, ibdVar.read_inbox_max_id, ibdVar.read_outbox_max_id, null);
            if (i != 0) {
                yv1Var.k8 = i;
            }
            if (xa7Var != null && (vfcVar = xa7Var.k.replies) != null && (vfcVar2 = yv1Var.q4.k.replies) != null) {
                vfcVar.replies = vfcVar2.replies;
            }
            if (xa7Var != null && (qfcVar = xa7Var.k.reactions) != null) {
                yv1Var.q4.k.reactions = qfcVar;
            }
            qv6 qv6Var = new qv6(this, new boolean[]{false}, i2, yv1Var, (byte) 12);
            if (pcdVar != null) {
                if (!pcdVar.messages.isEmpty()) {
                    for (int size = pcdVar.messages.size() - 1; size >= 0; size--) {
                        TLRPC.Message message = pcdVar.messages.get(size);
                        int i6 = message.id;
                        i4 = i3;
                        if (i6 > i4 && !message.out) {
                            i5 = i6;
                            break;
                        }
                    }
                }
                i4 = i3;
                final int classGuid = yv1Var.getClassGuid();
                yv7.f(this.currentAccount).a(new jr1(this, classGuid, qv6Var, yv1Var), yv7.C);
                final int i7 = i4;
                Utilities.d.b(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        yv1 yv1Var2 = yv1.this;
                        gj7 messagesController = yv1Var2.getMessagesController();
                        pcd pcdVar2 = pcdVar;
                        int size2 = pcdVar2.messages.size();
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
                        messagesController.b4(pcdVar2, size2, E0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((xa7) h50.g(1, arrayList)).j1(), 1, false, 0, true, yv1Var2.B4, null);
                    }
                });
                return;
            }
            qv6Var.run();
            return;
        }
        this.yd = 0;
        this.zd = false;
        this.E0.n1();
        if (xa7Var2 != null) {
            Ga(xa7Var2);
        } else if (getParentActivity() != null) {
            u41.b0(this).t(ki6.M0(2131752259, null), this.Na).j();
        }
    }

    public final void Ca(int i) {
        boolean z;
        o6d o6dVar;
        xa7 xa7Var;
        bb7 bb7Var = this.C5;
        if (bb7Var != null && this.ob == null) {
            cic cicVar = null;
            if (bb7Var.c != null) {
                int i2 = this.currentAccount;
                j2d j2dVar = this.d6;
                CharSequence fieldText = this.e0.getFieldText();
                xa7 xa7Var2 = this.K5;
                if (xa7Var2 == this.q4) {
                    xa7Var = null;
                } else {
                    xa7Var = xa7Var2;
                }
                bb7Var.e(i2, j2dVar, fieldText, xa7Var, this.I5, this.M5);
            }
            if (!this.C5.c()) {
                this.ic = this.e0.r3;
                Context context = this.q1.getContext();
                kn0 kn0Var = this.Z8;
                bb7 bb7Var2 = this.C5;
                qzc qzcVar = this.f;
                tub tubVar = this.e;
                int i3 = this.currentAccount;
                wv1 wv1Var = this.Na;
                pv1 pv1Var = this.I5;
                if (pv1Var != null && pv1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                mt1 mt1Var = new mt1(this, context, this, kn0Var, bb7Var2, qzcVar, tubVar, i3, wv1Var, i, z);
                this.ob = mt1Var;
                this.C5.x = mt1Var;
                vub vubVar = this.y8;
                if (vubVar != null) {
                    cicVar = vubVar.default_send_as;
                }
                if (cicVar == null && (o6dVar = this.Qa) != null && !o6dVar.peers.isEmpty()) {
                    cicVar = this.Qa.peers.get(0).peer;
                }
                this.ob.setSendAsPeer(cicVar);
                w5();
                this.q1.addView(this.ob);
                if (this.ic) {
                    rs1 rs1Var = this.e0;
                    rs1Var.X0 = true;
                    oz1 oz1Var = rs1Var.Y0;
                    if (oz1Var != null) {
                        oz1Var.s(true);
                    }
                    this.e0.n2();
                    this.W3 = true;
                }
                nm.l3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void Cb() {
        Db(false, null);
    }

    public final void Cc(boolean z) {
        int i;
        if (this.d4 != null) {
            fo0 fo0Var = this.Pd;
            if (fo0Var.f != z) {
                fo0Var.a(z, true);
                if (!z && this.k4 == 7) {
                    tb6 tb6Var = (tb6) this.e4.getLayoutManager();
                    Object E = this.f4.E((tb6Var.M0() + tb6Var.K0()) / 2);
                    Object E2 = this.f4.E(tb6Var.K0());
                    Object E3 = this.f4.E(tb6Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.H0.G();
                        int K0 = this.G0.K0();
                        int M0 = this.G0.M0();
                        int i2 = ((xa7) E).k.id;
                        int i3 = ((xa7) E2).k.id;
                        int i4 = ((xa7) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((xa7) G.get(i6)).k.id == i3) {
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
                            if (((xa7) G.get(i6)).k.id == i4) {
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
                            if (((xa7) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.G0.g1(this.H0.N + i5, (this.E0.getHeight() - f7((xa7) G.get(i5), true)) / 2);
                        }
                    }
                }
                vo voVar = this.o3;
                if (voVar != null) {
                    if (fo0Var.f) {
                        i = 2131745380;
                    } else {
                        i = 2131745379;
                    }
                    voVar.c(ki6.M0(i, null), !ki6.a0, true);
                }
                ym5 ym5Var = this.Q1;
                if (ym5Var != null && ym5Var.c0) {
                    ym5Var.f(true);
                }
                zt1 zt1Var = this.U1;
                if (zt1Var != null && zt1Var.c0) {
                    zt1Var.f(true);
                }
                rs1 rs1Var = this.e0;
                if (rs1Var != null) {
                    rs1Var.P0();
                }
                Hd();
            }
        }
    }

    public final void Cd(boolean z) {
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

    @Override
    public final boolean D(int[] iArr) {
        d02 d02Var;
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            RectF rectF = rs1Var.Y7;
            int[] iArr2 = rs1Var.c8;
            if (!rs1Var.G7 && (d02Var = rs1Var.d2) != null && d02Var.isShown() && rs1Var.d2.getWidth() > 0) {
                rs1Var.d2.getLocationInWindow(iArr2);
                iArr[0] = (int) ((rs1Var.d2.getWidth() / 2.0f) + iArr2[0]);
                iArr[1] = (int) ((rs1Var.d2.getHeight() / 2.0f) + iArr2[1]);
                return true;
            } else if (rs1Var.c3(!rs1Var.G7)) {
                rs1Var.getLocationInWindow(iArr2);
                iArr[0] = (int) (rectF.centerX() + iArr2[0]);
                iArr[1] = (int) (rectF.centerY() + iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final ym5 D4(float f, int i, int i2, boolean z) {
        long j;
        ym5 ym5Var = new ym5(getParentActivity(), i);
        ym5Var.r(true);
        ym5Var.h = nm.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        ym5Var.d = j;
        ym5Var.a0 = true;
        ym5Var.e = true;
        ym5Var.j(z);
        ym5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        ym5Var.y0 = nm.M(4.0f);
        ym5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        ym5Var.l(this.P, null);
        FrameLayout.LayoutParams e = nqh.e(-1, 150, 55);
        pu1 pu1Var = this.q1;
        if (i2 >= 0) {
            pu1Var.addView(ym5Var, i2, e);
            return ym5Var;
        }
        pu1Var.addView(ym5Var, e);
        return ym5Var;
    }

    public final void D5() {
        int i;
        if (this.t1 != null) {
            float actionModeFactor = (1.0f - this.Qd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float V1 = nm.V1(0.95f, 1.0f, actionModeFactor);
            this.t1.setScaleX(V1);
            this.t1.setScaleY(V1);
            this.t1.setAlpha(actionModeFactor);
            xr1 xr1Var = this.t1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            xr1Var.setVisibility(i);
        }
    }

    public final void D6(View view) {
        E6(view, false);
    }

    public final ra7 D7(xa7 xa7Var) {
        if (xa7Var.h1() != 0) {
            ra7 ra7Var = (ra7) this.U6.f(xa7Var.h1());
            if (ra7Var == null || (ra7Var.d.size() > 1 && ra7Var.e(xa7Var) != null)) {
                return ra7Var;
            }
            return null;
        }
        return null;
    }

    public final void D8(TLRPC.Document document) {
        this.Q4.put(document, 0);
        vfa.B(this.currentAccount).t0(document, null, this.q6, null, null, null, this.I5, null, true, 0, 0, false, null, h7(), 0L, t7(), this.D5);
    }

    public final void D9(long j, long j2) {
        sr0.b(this.currentAccount).i(j, j2, false);
        this.Xc = null;
    }

    public final void Da(String str, boolean z) {
        boolean z2;
        ps1 ps1Var;
        r7 r7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                k6();
                ym5 ym5Var = this.O1;
                if (ym5Var != null && ym5Var.c0) {
                    ym5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                ym5 ym5Var2 = this.P1;
                if (ym5Var2 != null && ym5Var2.c0) {
                    ym5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    nm.i3(new sm1(this, str, (byte) 3), 200L);
                    return;
                }
                this.N3 = str;
                this.M3 = str;
                boolean contains = str.contains("@");
                k5(true);
                if (!this.actionBar.r0) {
                    this.Qd.a(true, true);
                    r7 r7Var2 = this.n0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    q6 q6Var = this.k0;
                    if (q6Var != null) {
                        q6Var.e(8);
                    }
                    us2 us2Var = this.j0;
                    if (us2Var != null) {
                        us2Var.b(false);
                    }
                    if ((this.w4 == 0 || (i = this.k4) == 3 || i == 8) && (r7Var = this.o0) != null) {
                        r7Var.setVisibility(0);
                    }
                    r7 r7Var3 = this.t0;
                    if (r7Var3 != null && this.ta) {
                        r7Var3.setVisibility(8);
                    }
                    q6 q6Var2 = this.u0;
                    if (q6Var2 != null && this.ua) {
                        q6Var2.e(8);
                    }
                    r7 r7Var4 = this.p0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = this.q0;
                    if (r7Var5 != null) {
                        r7Var5.setVisibility(8);
                    }
                    this.v0 = true;
                    Gd(0, 0, -1);
                    fd(false);
                }
                bt1 bt1Var = this.H1;
                if (bt1Var != null && bt1Var.I > 0.5f) {
                    bt1Var.g(false);
                }
                ImageView imageView = this.m3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!pe2.V(this.e) || !pe2.t0(this.e) || this.N3 == null)) {
                    this.K1 = (byte) 0;
                } else {
                    this.K1 = (byte) 2;
                }
                this.p5 = false;
                int i2 = this.h4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    rl5.a(i3).b(3).a();
                } else {
                    rl5 a = rl5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                ms1 ms1Var = this.J1;
                if (ms1Var != null) {
                    ms1Var.h.clear();
                }
                r7 r7Var6 = this.o0;
                if (r7Var6 != null) {
                    this.td = true;
                    r7Var6.G(false);
                    this.td = false;
                }
                r7 r7Var7 = this.o0;
                if (r7Var7 != null) {
                    r7Var7.setSearchFieldCaption(null);
                    this.o0.P(str, false);
                    this.o0.setSearchFieldHint(ki6.M0(2131745325, null));
                }
                getMediaDataController().b2(this.M3, this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, false, this.J3);
                zd(0, true);
                this.w2.e(true, true);
                Cc(true);
                ps1 ps1Var2 = this.I1;
                if (ps1Var2 != null) {
                    ps1Var2.b(!contains);
                    Id();
                }
                if ((contains || z) && this.N3 != null && (ps1Var = this.I1) != null) {
                    int currentPosition = ps1Var.a.getCurrentPosition();
                    byte b = this.K1;
                    if (currentPosition != b) {
                        this.I1.a.f(b, b);
                    }
                }
                rl5.a(this.currentAccount).c(this.N3);
                this.M1.f.O(true);
                View currentView = this.J1.getCurrentView();
                if (currentView instanceof gw1) {
                    ((gw1) currentView).a.Kd(this.N3);
                }
            }
        }
    }

    public final void Db(boolean z, qo1 qo1Var) {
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
                wd();
                ob();
                Zd(false);
                return;
            }
            this.H0.O();
            lv1 lv1Var = this.vb;
            lv1Var.a = null;
            int i2 = 0;
            while (true) {
                arrayList = this.R6;
                if (i2 >= arrayList.size() || !((xa7) arrayList.get(i2)).D4()) {
                    break;
                }
                i2++;
                z = false;
            }
            if (z && arrayList != null && !arrayList.isEmpty() && arrayList.get(i2) != null) {
                long h1 = ((xa7) arrayList.get(i2)).h1();
                while (h1 != 0 && (i = i2 + 1) < arrayList.size() && h1 == ((xa7) arrayList.get(i)).h1()) {
                    i2 = i;
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                i2 = Math.min(i2, arrayList.size() - 1);
            }
            xs1 xs1Var = this.x9;
            lv1Var.b = i2;
            lv1Var.d = 0;
            boolean z2 = !z;
            lv1Var.c = z2;
            xs1Var.d(i2, 0, z2, true);
            this.M9 = false;
            wd();
            return;
        }
        ze zeVar = this.zc;
        if (zeVar != null) {
            zeVar.dismiss();
        }
        yd(false);
        if (qo1Var != null) {
            qo1Var.run();
        } else {
            sb();
            ze zeVar2 = new ze(3, this.Na, getParentActivity());
            this.zc = zeVar2;
            zeVar2.setOnCancelListener(this.Va);
            this.zc.r(1000L);
        }
        this.z9 = this.s6;
        this.B9 = false;
        this.A9 = 0;
        this.C9 = false;
        ArrayList arrayList2 = this.E6;
        arrayList2.clear();
        arrayList2.add(Integer.valueOf(this.s6));
        nm.i3(new qo1(this, (byte) 2), 0L);
    }

    public final void Dc(s0c s0cVar, xa7 xa7Var, String str, boolean z, long j) {
        String str2;
        qzc b2 = getMessagesController().b2(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
            String M0 = ki6.M0(2131689472, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (b2 != null) {
                str3 = hx2.m(0, b2.first_name, b2.last_name);
            }
            zeVar.X = ki6.a0(null, null, 2131752961, str3);
            alertDialog$Builder.j(ki6.M0(2131747396, null), new aq1(this, s0cVar, xa7Var, str, j));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            showDialog(zeVar);
            return;
        }
        String p = n6f.p(b2);
        if (!nm.S1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (b2 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new cxf(str, str2, s0cVar.title, s0cVar.short_name, xa7Var));
                    return;
                }
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        String str6 = s0cVar.short_name;
        if (b2 != null && p != null) {
            str3 = p;
        }
        cxf.i0(str, xa7Var, parentActivity, str6, str3);
    }

    public final void Dd(boolean z) {
        String M0;
        if (this.k4 != 3 && !n6f.w(this.f)) {
            xr1 xr1Var = this.t1;
            if (xr1Var != null && this.w4 != 0) {
                if (this.B4) {
                    Ud();
                } else {
                    boolean z2 = this.z4;
                    xa7 xa7Var = this.q4;
                    if (z2) {
                        if (xa7Var != null && xa7Var.H2()) {
                            this.t1.setTitle(ki6.G(this.q4.R1(), "Comments", new Object[0]));
                        } else {
                            this.t1.setTitle(ki6.M0(2131751919, null));
                        }
                    } else if (xa7Var != null) {
                        xr1Var.setTitle(ki6.G(xa7Var.R1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.u4 != null) {
                if (this.q4.R1() == 0) {
                    if (this.z4) {
                        M0 = ki6.M0(2131747795, null);
                    } else {
                        M0 = ki6.M0(2131747737, null);
                    }
                } else {
                    M0 = ki6.M0(2131751298, null);
                }
                xa7 xa7Var2 = this.u4;
                xa7Var2.k.message = M0;
                xa7Var2.v = M0;
                if (z) {
                    this.H0.M(xa7Var2, true, false);
                }
            }
        }
    }

    @Override
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void E4(xa7 xa7Var, Integer num) {
        xa7 xa7Var2 = xa7Var.C;
        if (xa7Var2 != null) {
            int j1 = xa7Var2.j1();
            SparseArray sparseArray = this.N6;
            ArrayList arrayList = (ArrayList) sparseArray.get(j1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(j1, arrayList);
            }
            int j12 = xa7Var.j1();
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
        ms1 ms1Var;
        if (this.Ma != null) {
            return;
        }
        int i = 0;
        if (this.Pd.e >= 1.0f && ((ms1Var = this.J1) == null || ms1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        wua wuaVar = this.q1.P;
        if (!z) {
            i = 4;
        }
        wuaVar.setVisibility(i);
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

    public final float E7(od2 od2Var, float f) {
        int[] iArr = this.oc;
        od2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.q1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void E8(TLObject tLObject) {
        if (tLObject instanceof efd) {
            s7b.v1(getParentActivity(), this.currentAccount, (efd) tLObject, this.resourceProvider);
        } else if (tLObject instanceof cfd) {
            presentFragment(new m((cfd) tLObject));
        }
    }

    public final void E9(xa7 xa7Var, Long l, Runnable runnable) {
        o5b.v(this.currentAccount, false).k0(xa7Var, l.longValue(), runnable, false);
    }

    public final boolean Ea(String str, od2 od2Var, CharacterStyle characterStyle, int i, int i2) {
        yv1 yv1Var;
        bo1 bo1Var;
        boolean z;
        yv1 yv1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic g;
        if (this.e == null || str == null || this.k4 != 0) {
            return false;
        }
        if (od2Var != null && (characterStyle != null || i2 != 1)) {
            yv1Var = this;
            bo1Var = new bo1(yv1Var, i, i2, characterStyle, od2Var);
        } else {
            yv1Var = this;
            bo1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (pe2.K(yv1Var.e, false) != null) {
                try {
                    if (be == null) {
                        be = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        ce = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = be.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (pe2.O(yv1Var.e, matcher.group(2))) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.A(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.A(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.A(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g2 = up8.g(parse);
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
                                if (pe2.c0(yv1Var.e) && i3 != yv1Var.b()) {
                                    return false;
                                }
                                yv1Var.Q7 = true;
                                if (yv1Var.k4 == 2) {
                                    yv1Var.w9.v(parseInt);
                                    yv1Var.finishFragment();
                                    return true;
                                }
                                int V = LaunchActivity.V(parse);
                                yv1Var.X7 = V;
                                if (V >= 0) {
                                    yv1Var.Y7 = parseInt;
                                }
                                yv1Var.Eb(parseInt, i, true, 0, false, 0, num, g2, bo1Var);
                                return true;
                            }
                            yv1Var2 = yv1Var;
                        } catch (Exception e) {
                            e = e;
                            tg4.g(e, true);
                            return z;
                        }
                    } else {
                        yv1Var2 = yv1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = ce.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3) && pe2.O(yv1Var2.e, matcher2.group(2))) {
                                String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    yv1Var2.F8 = queryParameter2;
                                    yv1Var2.h5(true);
                                    return true;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.A(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.A(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.A(parse2.getQueryParameter("comment")).intValue();
                    if (pe2.O(yv1Var2.e, lowerCase) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (yv1Var2.k4 == 2) {
                            yv1Var2.w9.v(intValue3);
                            yv1Var2.finishFragment();
                            return true;
                        }
                        yv1Var2.Eb(intValue3, i, true, 0, false, 0, null, null, bo1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                yv1 yv1Var3 = yv1Var;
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
                    if (parseLong != yv1Var3.e.id || parseInt2 == 0) {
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
                    byte[] g3 = up8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (pe2.c0(yv1Var3.e) && (g = yv1Var3.getMessagesController().m4.g(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = yv1Var3.v4;
                        if (tL_forumTopic == null || tL_forumTopic.id != g.id) {
                            return false;
                        }
                        return true;
                    }
                    yv1Var3.Q7 = true;
                    if (yv1Var3.k4 == 2) {
                        yv1Var3.w9.v(parseInt2);
                        yv1Var3.finishFragment();
                        return true;
                    }
                    yv1Var3.Eb(parseInt2, i, true, 0, false, 0, num2, g3, bo1Var);
                    return true;
                } catch (Exception e4) {
                    tg4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.A(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.B(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.A(parse4.getQueryParameter("thread")).intValue();
            long j = yv1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                Aa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            yv1 yv1Var4 = yv1Var;
            yv1Var4.Q7 = true;
            if (yv1Var4.k4 == 2) {
                yv1Var4.w9.v(intValue9);
                yv1Var4.finishFragment();
                return true;
            }
            yv1Var4.Eb(intValue9, i, true, 0, false, 0, null, null, bo1Var);
            return true;
        }
    }

    public final void Eb(int r28, int r29, boolean r30, int r31, boolean r32, int r33, java.lang.Integer r34, byte[] r35, java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.Eb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void Ec(boolean z) {
        m00 m00Var = this.Mc;
        if (z) {
            if (m00Var == null) {
                m00 m00Var2 = new m00(this, (byte) 3);
                this.Mc = m00Var2;
                nm.i3(m00Var2, 100L);
                return;
            }
            return;
        }
        if (m00Var != null) {
            nm.r(m00Var);
        }
        this.Mc = null;
        this.Lc = false;
        yd(true);
    }

    public final void Ed(int i, xa7 xa7Var) {
        xa7 xa7Var2;
        SparseArray sparseArray = this.N6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (xa7Var == null) {
            xa7Var2 = new xa7(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            xa7Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            xa7 xa7Var3 = (xa7) this.L6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (xa7Var3 != null) {
                if (xa7Var == null) {
                    xa7Var3.C = xa7Var2;
                } else {
                    xa7Var3.C = xa7Var;
                }
                ku1 ku1Var = this.H0;
                if (ku1Var != null) {
                    ku1Var.M(xa7Var3, true, false);
                }
            }
        }
        if (xa7Var == null) {
            sparseArray.remove(i);
        }
    }

    public final void F4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.F4():void");
    }

    public final void F5() {
        float f;
        sy1 sy1Var;
        float inputBubbleHeight = this.Y.getInputBubbleHeight() + nm.M(15.0f) + C7(jwe.c) + this.w.d();
        rs1 rs1Var = this.e0;
        if (rs1Var != null && (sy1Var = rs1Var.q0) != null) {
            sy1Var.setTranslationY(-inputBubbleHeight);
        }
        js1 js1Var = this.b2;
        if (js1Var != null) {
            if (js1Var.g()) {
                f = nm.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            js1Var.setTranslationY(f);
        }
    }

    public final void F6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        z02 z02Var;
        od2 od2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.i9;
        if (view instanceof od2) {
            od2 od2Var2 = (od2) view;
            od2Var2.setInvalidatesParent(z3);
            if (z3) {
                tb(od2Var2);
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
                q2a.d(new an1(this, (byte) 1));
            }
        } else {
            float f3 = this.g9;
            this.k9 = f3 / max;
            this.h9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new ao1(this, max, (byte) 0));
        if ((!z3 || z2) && (z02Var = this.C1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(z02Var, property, f2));
        }
        this.o9.playTogether(arrayList);
        this.o9.setInterpolator(h63.h);
        this.o9.setDuration(320L);
        View view2 = this.i9;
        if (view2 instanceof od2) {
            od2Var = (od2) view2;
        } else {
            od2Var = null;
        }
        this.o9.addListener(new yx(this, z3, od2Var, (byte) 1));
        if (this.i9 != null && this.j9 <= 0.0f) {
            ac(null);
        }
        this.o9.start();
    }

    public final float F7(od2 od2Var, float f) {
        int[] iArr = this.oc;
        od2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.q1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void F8(int i, ArrayList arrayList, String str, String str2, String str3, p5c p5cVar, int[] iArr, ylc ylcVar, boolean z, qp1 qp1Var) {
        String str4;
        qye qyeVar;
        if (this.A5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            qo1 qo1Var = new qo1(this, (byte) 21);
            String[] strArr = yye.Q1;
            if (parentActivity == null) {
                qyeVar = null;
            } else {
                qye qyeVar2 = new qye(parentActivity, str, str4, p5cVar, i2, ylcVar, qo1Var);
                qyeVar2.K0(z);
                qyeVar2.L1 = this;
                qyeVar2.M1 = qp1Var;
                if (getParentActivity() != null) {
                    showDialog(qyeVar2);
                }
                qyeVar = qyeVar2;
            }
            qyeVar.q0 = false;
            T5(false);
            SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).c4;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                Sd(true);
            }
        }
    }

    public final void F9(TLRPC.TL_error tL_error, cxd cxdVar) {
        qk.c0(this.currentAccount, tL_error, this, cxdVar, new Object[0]);
    }

    public final void Fa(xa7 xa7Var) {
        Bundle bundle = new Bundle();
        cic cicVar = xa7Var.k.peer_id;
        long j = cicVar.channel_id;
        if (j != 0) {
            bundle.putLong("chat_id", j);
        } else {
            long j2 = cicVar.chat_id;
            if (j2 != 0) {
                bundle.putLong("chat_id", j2);
            } else {
                long j3 = cicVar.user_id;
                if (j3 != 0) {
                    bundle.putLong("user_id", j3);
                }
            }
        }
        bundle.putInt("message_id", xa7Var.Q1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new yv1(bundle));
        }
    }

    public final void Fb(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.Fb(java.lang.CharSequence, boolean):void");
    }

    public final void Fc(od2 od2Var, int i, int i2, int i3) {
        if (!this.G2.c0 || this.qc != od2Var || this.rc != i3) {
            xa7 messageObject = od2Var.getMessageObject();
            if (messageObject != null && (xa7.r1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) xa7.r1(messageObject);
                if (xa7.j5(tL_messageMediaPoll) && !xa7.h5(tL_messageMediaPoll)) {
                    ojc ojcVar = tL_messageMediaPoll.poll;
                    if (!ojcVar.closed && ojcVar.hide_results_until_close) {
                        this.G2.v(ki6.M0(2131746723, null));
                        this.qc = od2Var;
                        this.rc = i3;
                        this.G2.z(E7(od2Var, i2), F7(od2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.G2.v(ki6.M0(2131746722, null));
                this.qc = od2Var;
                this.rc = i3;
                this.G2.z(E7(od2Var, i2), F7(od2Var, i3), true);
            }
        }
    }

    public final void Fd(boolean z) {
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            rs1Var.N2(z);
        }
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        boolean z;
        int i2;
        int i3;
        n02 n02Var;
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
            cs1 cs1Var = this.E0;
            if (cs1Var != null && cs1Var.getLayerType() != i4) {
                this.E0.setLayerType(i4, null);
            }
            if (Build.VERSION.SDK_INT < 28 && (n02Var = this.d0) != null && n02Var.getLayerType() != i4) {
                this.d0.setLayerType(i4, null);
            }
        } else if (i == 2) {
            sa();
            L5();
            jp8 jp8Var = this.Wd;
            if (jp8Var != null) {
                jp8Var.setAnimatedVisibility(this.Nd.e);
            }
        } else {
            int i7 = 8;
            if (i == 3) {
                fo0 fo0Var = this.Od;
                float f3 = 1.0f - fo0Var.e;
                this.f1.setAlpha(f3);
                a12 a12Var = this.f1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                a12Var.setVisibility(i3);
                float f4 = 1.0f - fo0Var.e;
                nwe nweVar = this.k2;
                if (nweVar != null) {
                    nweVar.setAlpha(f4);
                    nwe nweVar2 = this.k2;
                    if (f4 <= 0.0f) {
                        i6 = 8;
                    }
                    nweVar2.setVisibility(i6);
                }
            } else if (i == 4) {
                ie ieVar = this.d4;
                fo0 fo0Var2 = this.Pd;
                if (ieVar != null) {
                    float f5 = fo0Var2.e;
                    ieVar.setAlpha(f5);
                    ie ieVar2 = this.d4;
                    if (f5 > 0.0f) {
                        i7 = 0;
                    }
                    ieVar2.setVisibility(i7);
                }
                if (fo0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                n02 n02Var2 = this.d0;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                n02Var2.setVisibility(i2);
                E5();
                if (fo0Var2.e >= 1.0f) {
                    z2 = false;
                }
                cs1 cs1Var2 = this.E0;
                if (z2) {
                    i5 = 0;
                }
                cs1Var2.setVisibility(i5);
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

    public final void G4(xa7 xa7Var, xa7 xa7Var2) {
        long I1 = xa7Var.I1();
        if (I1 != 0) {
            xo6 xo6Var = this.T6;
            ArrayList arrayList = (ArrayList) xo6Var.f(I1);
            if (arrayList == null) {
                arrayList = ss6.s(xo6Var, I1);
            }
            arrayList.add(xa7Var);
            if (xa7Var2 != null) {
                arrayList.remove(xa7Var2);
            }
        }
    }

    public final void G5() {
        float d;
        boolean z;
        if (this.E0 != null) {
            if (this.yb && this.Ma == null) {
                d = nm.n;
            } else {
                d = this.w.d() + C7(jwe.c) + nm.M(16.0f) + this.kb + this.Jd;
            }
            int i = (int) this.Y9;
            nwe nweVar = this.k2;
            if (nweVar != null) {
                nweVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            pp6 pp6Var = this.D0;
            if (!this.E0.Z1 && this.Nb == 0) {
                z = true;
            } else {
                z = false;
            }
            cs1 cs1Var = (cs1) pp6Var.b;
            int i2 = (int) d;
            int paddingTop = cs1Var.getPaddingTop();
            int paddingBottom = cs1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = cs1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = cs1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        nm.K(cs1Var, new xe(pp6Var, i3, (byte) 27));
                    }
                }
                cs1Var.setPadding(cs1Var.getPaddingLeft(), i, cs1Var.getPaddingRight(), i2);
            }
            w02 w02Var = this.g4;
            if (w02Var != null) {
                RectF rectF = w02Var.b;
                rectF.set(C7(jwe.b), i - this.M, 0.0f, d - this.kb);
                w02Var.c.set(rectF.left, rectF.top, w02Var.getMeasuredWidth() - rectF.right, w02Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void G6(Runnable runnable) {
        yv7.f(this.currentAccount).d(runnable);
    }

    public final void G7(boolean z) {
        int i;
        int i2;
        if (this.k4 == 7) {
            rl5 a = rl5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.O3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            ql5 b = a.b(this.h4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                yv7.f(a.a).k(yv7.K0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((xa7) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        sy6 mediaDataController = getMediaDataController();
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
        Cc(false);
    }

    public final void G8(int i, ArrayList arrayList, String str, String str2, String str3, p5c p5cVar, int[] iArr, CharSequence charSequence, boolean z, qp1 qp1Var) {
        String str4;
        if (this.A5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            yye.M0(getParentActivity(), this, p5cVar, iArr[0], this.A5.N2, str, str4, charSequence, z, qp1Var, new qo1(this, (byte) 23)).q0 = false;
            T5(false);
            SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).c4;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Sd(true);
            }
        }
    }

    public final void G9(c3e c3eVar) {
        long j;
        yv7 f = yv7.f(this.currentAccount);
        ArrayList<Integer> arrayList = c3eVar.id;
        long e = getUserConfig().e();
        long j2 = this.q6;
        if (e == j2) {
            j = 0;
        } else {
            j = -j2;
        }
        Long valueOf = Long.valueOf(j);
        Boolean bool = Boolean.TRUE;
        f.k(yv7.v, arrayList, valueOf, bool, bool);
    }

    public final void Ga(xa7 xa7Var) {
        if (n6f.D(this.f)) {
            hfc hfcVar = xa7Var.k.fwd_from;
            if (hfcVar.saved_from_peer.user_id == this.f.id) {
                l(hfcVar.saved_from_msg_id, xa7Var.j1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        cic cicVar = xa7Var.k.fwd_from.saved_from_peer;
        long j = cicVar.channel_id;
        if (j != 0) {
            bundle.putLong("chat_id", j);
        } else {
            long j2 = cicVar.chat_id;
            if (j2 != 0) {
                bundle.putLong("chat_id", j2);
            } else {
                long j3 = cicVar.user_id;
                if (j3 != 0) {
                    bundle.putLong("user_id", j3);
                }
            }
        }
        bundle.putInt("message_id", xa7Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new yv1(bundle));
        }
    }

    public final void Gb(tub tubVar, qzc qzcVar) {
        String str;
        this.H3 = qzcVar;
        this.I3 = tubVar;
        if (this.o0 != null && this.b2 != null) {
            if (qzcVar == null) {
                if (tubVar != null) {
                    str = tubVar.title;
                } else {
                    return;
                }
            } else {
                str = qzcVar.first_name;
                if (TextUtils.isEmpty(str)) {
                    str = this.H3.last_name;
                }
            }
            if (str != null) {
                if (str.length() > 10) {
                    str = str.substring(0, 10);
                }
                this.G3 = false;
                String M0 = ki6.M0(2131745328, null);
                SpannableString spannableString = new SpannableString(ss6.o(M0, " ", str));
                spannableString.setSpan(new at4(aje.v8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.o0.setSearchFieldCaption(spannableString);
                this.b2.getAdapter().U(null, 0, null, false, true);
                this.o0.setSearchFieldHint(null);
                this.o0.o();
                sy6 mediaDataController = getMediaDataController();
                this.M3 = "";
                mediaDataController.b2("", this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, true, this.J3);
            }
        }
    }

    public final void Gc(boolean z, boolean z2) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= gj7.w1(this.currentAccount).r4.z2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!b6f.h(this.currentAccount).p() && !gj7.w1(this.currentAccount).T3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = gj7.w1(i3).r4.F3.i;
                } else {
                    d = gj7.w1(i3).r4.G3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new a3f(nm.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    u41 b0 = u41.b0(this);
                    if (z) {
                        i = 2131743251;
                    } else {
                        i = 2131751271;
                    }
                    String M0 = ki6.M0(i, null);
                    if (z) {
                        i2 = 2131743250;
                    } else {
                        i2 = 2131751270;
                    }
                    n41 I = b0.I(2131624222, M0, nm.L2(nm.S2(ki6.M0(i2, null), -1, 2, new m00(this, (byte) 24), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void Gd(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        z02 z02Var = this.C1;
        boolean z3 = false;
        if (z02Var != null) {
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
            z02Var.b(6).c = z;
            w37 w37Var = z02Var.e[6];
            if (w37Var != null) {
                ((cw1) w37Var.b).b(z, true);
            }
            z02 z02Var2 = this.C1;
            if (this.zb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            z02Var2.b(5).c = z2;
            w37 w37Var2 = z02Var2.e[5];
            if (w37Var2 != null) {
                ((cw1) w37Var2.b).b(z2, true);
            }
        }
        this.P3 = i3;
        this.Q3 = i2;
        Hd();
        vo voVar = this.o3;
        if (voVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            voVar.setClickable(z3);
            ViewPropertyAnimator animate = this.o3.animate();
            if (i3 > 0) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            animate.alpha(f).start();
        }
    }

    public final void H4() {
        if (getParentLayout() == null) {
            return;
        }
        ef0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.q6, this.eb, this.db);
    }

    public final void H5() {
        FrameLayout frameLayout = this.j1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.Y.getInputBubbleHeight() + c + nm.M(9.0f)) * (-0.5f));
        }
    }

    public final void H6(float f, float f2, float f3, Canvas canvas, boolean z) {
        float M = nm.M(5.0f);
        RectF rectF = nm.P;
        rectF.set(f, f2 - M, f3 + f, f2 + M);
        if (z) {
            canvas.drawRoundRect(rectF, M, M, this.n7);
        }
        canvas.drawRoundRect(rectF, M, M, this.m7);
        canvas.drawRoundRect(rectF, M, M, this.y7);
    }

    public final void H7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.H7():void");
    }

    public final void H8(int i, ArrayList arrayList, String[] strArr, String str, String str2, p5c p5cVar, int[] iArr, CharSequence charSequence, boolean z, qp1 qp1Var) {
        String str3;
        if (this.A5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            yye.M0(getParentActivity(), this, p5cVar, iArr[0], this.A5.N2, strArr[0], str3, charSequence, z, qp1Var, new qo1(this, (byte) 17)).q0 = false;
            T5(false);
            SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).c4;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Sd(true);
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
                    tLMethod.id.add(Integer.valueOf(((xa7) this.B5.d.get(i)).j1()));
                }
            } else {
                tLMethod.id.add(Integer.valueOf(this.A5.j1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new wm(this, tLMethod, (byte) 16));
        }
    }

    public final boolean Ha(od2 od2Var, xa7 xa7Var) {
        od2 od2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean m1;
        rn l;
        Bitmap m;
        if (od2Var == null) {
            int childCount = this.E0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof od2) {
                    od2Var2 = (od2) childAt;
                    if (od2Var2.getMessageObject().U(xa7Var)) {
                        break;
                    }
                }
            }
        }
        od2Var2 = od2Var;
        if (xa7.Y4(xa7Var.k)) {
            Pb(xa7Var, true);
        }
        if (xa7.Y4(xa7Var.k) && !xa7Var.O2(true) && fna.v0 && xa7Var.B() && !fj3.B(xa7.E0(xa7Var.k)) && !xa7Var.z0 && !xa7Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            og4 fileLoader = getFileLoader();
            TLRPC.Document I0 = xa7Var.I0();
            fileLoader.getClass();
            og4.N.b(new u03(fileLoader, I0, xa7Var, (byte) 26));
        }
        PhotoViewer.s0().U1(null, this, this.Na);
        xa7 xa7Var2 = MediaController.x().y0;
        if (od2Var2 != null && xa7Var2 != null && xa7.Y4(xa7Var2.k)) {
            getFileLoader().f0(xa7Var2.I0(), false);
            if (xa7Var2.U(xa7Var) && (l = od2Var2.getPhotoImage().l()) != null && this.U8 != null && this.Q8.getTag() != null && (m = l.m()) != null) {
                try {
                    Bitmap bitmap = this.U8.getBitmap(m.getWidth(), m.getHeight());
                    new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
            }
            MediaController.x().l(true, true, false, xa7Var2.U(xa7Var));
        }
        if (this.k4 == 1 && (xa7.Y4(xa7Var.k) || xa7Var.D == 1)) {
            PhotoViewer.s0().n4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.R6.size();
            for (int i2 = 0; i2 < size; i2++) {
                xa7 xa7Var3 = (xa7) this.R6.get(i2);
                if (xa7.Y4(xa7Var3.k) || xa7Var3.D == 1) {
                    arrayList.add(0, xa7Var3);
                }
            }
            m1 = PhotoViewer.s0().o1(arrayList, arrayList.indexOf(xa7Var), this.q6, 0L, b(), this.pb);
        } else {
            PhotoViewer s0 = PhotoViewer.s0();
            if (xa7Var.D != 0) {
                j = this.q6;
                j2 = this.i7;
                j3 = b();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            m1 = s0.m1(xa7Var, this, j, j2, j3, this.pb);
            if (!m1 && z) {
                getFileLoader().g(xa7Var.I0());
            }
        }
        P7(false);
        MediaController.x().z0 = null;
        return m1;
    }

    public final void Hb(View view, xa7 xa7Var, vc9 vc9Var, View view2, float f, float f2, id9 id9Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        id9 id9Var2;
        String str;
        TLRPC.Document e;
        xa7 b;
        tub tubVar;
        TLRPC.Message message;
        qfc qfcVar;
        hh0 hh0Var;
        q3b q3bVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<tfc> arrayList;
        boolean z6;
        qfc qfcVar2;
        if (!f8() && xa7Var != null) {
            if (getMessagesController().B2()) {
                jog.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (id9Var != null && id9Var.a) {
                T5(true);
                if (view == null) {
                    hh0Var = U6(xa7Var.j1(), true);
                } else {
                    hh0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (hh0Var != null) {
                        try {
                            hh0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = xa7Var.k;
                    if (message2 != null && (qfcVar2 = message2.reactions) != null) {
                        arrayList = qfcVar2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -h5b.b(xa7Var).a;
                    vub P0 = getMessagesController().P0(j);
                    if (P0 != null && !P0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        tub O0 = getMessagesController().O0(Long.valueOf(j));
                        u41 b0 = u41.b0(this);
                        if (O0 != null) {
                            str2 = O0.title;
                        }
                        b0.Q(2131624238, 36, nm.X2(ki6.a0(null, null, 2131744485, str2))).k(true);
                        return;
                    }
                    m5b m5bVar = o5b.v(this.currentAccount, false).B;
                    if (m5bVar != null) {
                        m5bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.q6;
                    if (P0 != null && !P0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    j8b j8bVar = new j8b(parentActivity, i3, j2, this, xa7Var, arrayList, z6, false, 0L, this.Na);
                    xa7Var.j1();
                    j8bVar.O1 = this;
                    j8bVar.P1 = hh0Var;
                    j8bVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -h5b.b(xa7Var).a;
                vub P02 = getMessagesController().P0(j3);
                if (P02 != null && !P02.paid_reactions_available) {
                    tub O02 = getMessagesController().O0(Long.valueOf(j3));
                    u41 b02 = u41.b0(this);
                    if (O02 != null) {
                        str2 = O02.title;
                    }
                    b02.Q(2131624238, 36, nm.X2(ki6.a0(null, null, 2131744485, str2))).k(true);
                    return;
                }
                m5b c0 = o5b.v(this.currentAccount, false).c0(xa7Var, this, 1L, true, true, null);
                if (c0 != null && (hh0Var instanceof hh0)) {
                    if (this.Gd == null) {
                        this.Gd = new q3b(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        q3bVar = null;
                    } else {
                        ViewParent parent = this.Gd.getParent();
                        q3b q3bVar2 = this.Gd;
                        if (parent != layoutContainer) {
                            nm.F2(q3bVar2);
                            layoutContainer.addView(this.Gd, nqh.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(q3bVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.Gd.bringToFront();
                        }
                        q3bVar = this.Gd;
                    }
                    q3bVar.setMessageCell((hh0) hh0Var);
                    c0.o = q3bVar;
                    q3bVar.M = false;
                    q3bVar.b(1.0f, null);
                    hh0Var.getLocationInWindow(new int[2]);
                    q3bVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (hh0Var instanceof od2) {
                        i = ((od2) hh0Var).c0;
                    } else {
                        i = 0;
                    }
                    q3bVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = xa7Var.k) != null && ((qfcVar = message.reactions) == null || qfcVar.reactions_as_tags || qfcVar.results.isEmpty())) {
                new lt8((e) this, 24, true).show();
            } else {
                if (xa7Var.G2() && id9Var != null) {
                    for (int i4 = 0; i4 < xa7Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = xa7Var.k.reactions.results.get(i4);
                        if (id9Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (tubVar = this.e) != null && !pe2.V(tubVar) && !pe2.w(26, this.e)) {
                    du2.v(null, 2131745147, u41.b0(this), 2131624007, 36);
                    return;
                }
                ed9.b(false);
                int size = xa7Var.z0().size();
                boolean W5 = xa7Var.W5(id9Var, z2);
                int j1 = xa7Var.j1();
                long h1 = xa7Var.h1();
                xo6 xo6Var = this.U6;
                if (xo6Var.f(h1) != null && (b = ((ra7) xo6Var.f(xa7Var.h1())).b(9)) != null) {
                    j1 = b.j1();
                }
                int i5 = j1;
                if (W5) {
                    hh0 U6 = U6(i5, true);
                    if (!fna.s1 && U6 != null && id9Var != null && !getUserConfig().p() && size == 1) {
                        fna.D(true);
                        long j4 = id9Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            dqb dqbVar = (dqb) sy6.e0(i7).r.get(id9Var.f);
                            if (dqbVar != null) {
                                e = dqbVar.center_icon;
                            }
                        } else {
                            e = cn.e(i7, j4);
                        }
                        if (e != null) {
                            n41 q = u41.b0(this).q(e, ki6.M0(2131752142, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (vc9Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        ed9.d(this, vc9Var, U6, view2, f, f2, id9Var, i8, i2);
                    }
                }
                if (W5 && id9Var != null && (str = id9Var.f) != null) {
                    nm.k2(ki6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(xa7Var.z0());
                vfa sendMessagesHelper = getSendMessagesHelper();
                if (W5) {
                    id9Var2 = id9Var;
                } else {
                    id9Var2 = null;
                }
                hr1 hr1Var = new hr1(this, z4, z, i5, W5, vc9Var, f, f2, id9Var, xa7Var);
                this.sd = hr1Var;
                sendMessagesHelper.r0(xa7Var, arrayList2, id9Var2, z2, z3, this, hr1Var);
                if (z || z4) {
                    rd(xa7Var, true);
                    this.sd.run();
                }
                if (!z4) {
                    nm.i3(this.sd, 50L);
                }
            }
        }
    }

    public final void Hc(boolean z) {
        if (this.V != null) {
            if (!nm.S1() && !this.z4 && this.f == null) {
                Boolean bool = this.mc;
                if (bool == null) {
                    bool = Boolean.valueOf(crh.e(360928));
                    this.mc = bool;
                }
                if (bool.booleanValue()) {
                    this.lc = z;
                    return;
                }
            }
            int i = 4;
            if (this.l6 && fna.c()) {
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
                this.V.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new nq1(this, (byte) 4)).start();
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

    public final void Hd() {
        vo voVar = this.n3;
        if (voVar != null) {
            boolean z = !ki6.a0;
            int i = this.P3;
            if (i < 0) {
                voVar.c("", z, true);
            } else if (i == 0) {
                voVar.c(ki6.M0(2131747736, null), z, true);
            } else if (this.K3) {
                voVar.c(ki6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.k4 != 7 && !this.Pd.f) {
                voVar.c(ki6.a0(null, null, 2131747394, Integer.valueOf(this.Q3 + 1), Integer.valueOf(this.P3)), z, true);
            } else {
                voVar.c(ki6.G(i, "SearchMessagesResultCount", ki6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final zua I() {
        return this.q1;
    }

    public final void I4(xa7 xa7Var, boolean z) {
        J4(xa7Var, z, true);
    }

    public final void I5() {
        int i;
        float f = this.Rd.e;
        kl5 kl5Var = this.M1;
        int i2 = 8;
        if (kl5Var != null) {
            kl5Var.setAlpha(f);
            kl5 kl5Var2 = this.M1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            kl5Var2.setVisibility(i);
        }
        ov ovVar = this.e4;
        if (ovVar != null) {
            float f2 = 1.0f - f;
            ovVar.setAlpha(f2);
            ov ovVar2 = this.e4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            ovVar2.setVisibility(i2);
        }
    }

    public final void I6(Canvas canvas) {
        float f;
        r7 y7 = y7();
        if (y7 == null) {
            return;
        }
        View view = (View) y7.getParent();
        float x = this.actionBar.getX();
        nve nveVar = this.r0;
        if (nveVar != null) {
            f = nveVar.getProgress() * this.r0.getContentWidth();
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
        paint.setColor(aje.q1(this.r0.getProgress(), getThemedColor(aje.X5)));
        canvas.drawCircle((y7.getWidth() / 2.0f) + x2, (y7.getHeight() / 2.0f) + y, nm.M(23.0f), this.dc);
        canvas.save();
        canvas.translate(x2, y);
        y7.draw(canvas);
        canvas.restore();
    }

    public final boolean I7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.t6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    xa7 xa7Var = (xa7) sparseArrayArr[i].valueAt(i2);
                    if (xa7Var != null && (message = xa7Var.k) != null && message.noforwards) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void I8() {
        rzc rzcVar;
        boolean z;
        if (getParentActivity() != null) {
            tub tubVar = this.e;
            if (tubVar != null) {
                if (pe2.j(tubVar) && !this.e.monoforum) {
                    z = true;
                }
                z = false;
            } else {
                if (this.h == null && (rzcVar = this.z8) != null) {
                    z = rzcVar.can_pin_message;
                }
                z = false;
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                String M0 = ki6.M0(2131743291, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131743292, null);
                alertDialog$Builder.j(ki6.M0(2131743293, null), new qm1(this, (byte) 24));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                showDialog(zeVar);
            } else if (!this.a5.isEmpty()) {
                gj7.w1(this.currentAccount).c4.edit().putInt("pin_" + this.q6, ((Integer) this.a5.get(0)).intValue()).commit();
                zd(0, true);
            }
        }
    }

    public final void I9(ra7 ra7Var, xa7 xa7Var, int i, int i2) {
        if (ra7Var != null) {
            ArrayList arrayList = ra7Var.d;
            if (!arrayList.isEmpty()) {
                vfa.B(this.currentAccount).t((xa7) arrayList.get(0), this, i, i2);
                return;
            }
        }
        vfa.B(this.currentAccount).t(xa7Var, this, i, i2);
    }

    public final void Ia(boolean z) {
        jr5 jr5Var;
        int i;
        if (getParentActivity() != null && (jr5Var = this.parentLayout) != null && jr5Var.getLastFragment() == this && !this.a5.isEmpty()) {
            Bundle bundle = new Bundle();
            tub tubVar = this.e;
            if (tubVar != null) {
                bundle.putLong("chat_id", tubVar.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            yv1 yv1Var = new yv1(bundle);
            yv1Var.a5 = new ArrayList(this.a5);
            yv1Var.c5 = new HashMap(this.c5);
            int size = this.a5.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.a5.get(i2);
                xa7 xa7Var = (xa7) this.c5.get(num);
                xa7 xa7Var2 = (xa7) this.L6[0].get(num.intValue());
                if (xa7Var == null) {
                    xa7Var = xa7Var2;
                } else if (xa7Var2 != null) {
                    xa7Var.z0 = xa7Var2.z0;
                    xa7Var.y0 = xa7Var2.y0;
                }
                if (xa7Var != null) {
                    yv1Var.c5.put(num, xa7Var);
                    yv1Var.Ad();
                }
            }
            yv1Var.i5 = this.i5;
            if (this.B4) {
                i = this.a5.size();
            } else {
                i = this.j5;
            }
            yv1Var.j5 = i;
            yv1Var.l5 = this.l5;
            yv1Var.z8 = this.z8;
            yv1Var.y8 = this.y8;
            yv1Var.w9 = new fj2(this, yv1Var, false, (byte) 15);
            if (z) {
                presentFragmentAsPreview(yv1Var);
                w5();
                return;
            }
            presentFragment(yv1Var, false);
        }
    }

    public final void Ib() {
        w37[] w37VarArr;
        cw1 cw1Var;
        bw1 bw1Var;
        wua wuaVar;
        jw1[] jw1VarArr;
        wv1 wv1Var = this.Na;
        if (wv1Var != null) {
            wv1Var.u();
        }
        sr1 sr1Var = this.H;
        if (sr1Var != null) {
            sr1Var.d();
        }
        sr1 sr1Var2 = this.y;
        if (sr1Var2 != null) {
            sr1Var2.d();
        }
        sr1 sr1Var3 = this.x;
        if (sr1Var3 != null) {
            sr1Var3.d();
        }
        sr1 sr1Var4 = this.I;
        if (sr1Var4 != null) {
            sr1Var4.d();
        }
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            rs1Var.updateColors();
        }
        w51 w51Var = this.c2;
        if (w51Var != null) {
            w51Var.N();
        }
        cs1 cs1Var = this.E0;
        if (cs1Var != null) {
            int childCount = cs1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof od2) {
                    ((od2) childAt).C0(0);
                } else if (childAt instanceof om1) {
                    ((om1) childAt).setInvalidateColors(true);
                }
            }
        }
        m8 m8Var = this.p9;
        if (m8Var != null && m8Var.getContentView() != null) {
            View contentView = this.p9.getContentView();
            int themedColor = getThemedColor(aje.A8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        sm8 sm8Var = this.S2;
        if (sm8Var != null) {
            sm8Var.d();
        }
        ss1 ss1Var = this.f0;
        if (ss1Var != null && ss1Var.getEditView() != null) {
            for (jw1 jw1Var : this.f0.getEditView().a) {
                if (jw1Var != null) {
                    jw1Var.d();
                }
            }
        }
        r7 r7Var = this.n0;
        if (r7Var != null) {
            r7Var.V();
        }
        ls1 ls1Var = this.q2;
        if (ls1Var != null) {
            ls1Var.updateColors();
        }
        xr1 xr1Var = this.t1;
        if (xr1Var != null) {
            xr1Var.updateColors();
        }
        pu1 pu1Var = this.q1;
        if (pu1Var != null && (wuaVar = pu1Var.P) != null) {
            wuaVar.invalidate();
        }
        a12 a12Var = this.f1;
        if (a12Var != null) {
            in0 in0Var = a12Var.s;
            if (in0Var != null) {
                in0Var.updateColors();
            }
            aje.v0(null, aje.X5, false);
            a12Var.invalidate();
        }
        enb enbVar = this.w1;
        if (enbVar != null) {
            enbVar.updateColors();
        }
        xr1 xr1Var2 = this.t1;
        if (xr1Var2 != null && xr1Var2.getTimeItem() != null) {
            this.t1.getTimeItem().invalidate();
        }
        tb2 tb2Var = this.Y;
        if (tb2Var != null) {
            tb2Var.updateColors();
        }
        z02 z02Var = this.C1;
        if (z02Var != null) {
            for (w37 w37Var : z02Var.e) {
                if (w37Var != null && (bw1Var = (cw1Var = (cw1) w37Var.b).b) != null) {
                    bw1Var.updateColors();
                    cw1Var.invalidate();
                }
            }
        }
        vs1 vs1Var = this.h1;
        if (vs1Var != null) {
            vs1Var.updateColors();
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((in0) it.next()).updateColors();
        }
        this.q1.invalidate();
        Iterator it2 = this.J.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void Ic() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = ki6.M0(2131752600, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131752601, null);
        alertDialog$Builder.j(ki6.M0(2131745885, null), new qm1(this, (byte) 4));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        showDialog(zeVar);
    }

    public final void Id() {
        k6();
        String str = this.N3;
        if (str != null) {
            this.w2.e.setText(ki6.a0(null, null, 2131748996, str));
            this.e4.setEmptyView(this.w2);
            return;
        }
        this.e4.setEmptyView(null);
        this.w2.setVisibility(8);
    }

    @Override
    public final List J() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (pe2.T(this.e)) {
            arrayList.add(new up4(ki6.M0(2131751535, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = ki6.M0(2131751532, null);
                } else {
                    M0 = ki6.M0(2131751533, null);
                }
            } else {
                M0 = ki6.M0(2131751534, null);
            }
            arrayList.add(new up4(ki6.a0(null, null, 2131751531, M0), new qo1(this, (byte) 8)));
            arrayList.add(new up4(ki6.M0(2131751530, null), new qo1(this, (byte) 9)));
        }
        if (this.f == null) {
            arrayList.add(new up4(ki6.M0(2131751540, null)));
            arrayList.add(new up4(ki6.M0(2131751539, null), 0.0f, 255.0f, new bo("", (byte) 6)));
            arrayList.add(new up4(ki6.M0(2131751538, null), 1.0f, 10.0f, new w30(this)));
        }
        return arrayList;
    }

    public final void J4(defpackage.xa7 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.J4(xa7, boolean, boolean):void");
    }

    public final void J5() {
        if (this.q1 == null) {
            return;
        }
        this.Jd = R4(false);
        this.Kd = R4(true);
        this.Y.setInputBubbleHeight(this.Jd);
        xd();
        ed();
        F5();
        C5();
        H5();
        G5();
    }

    public final void J6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        xa7 xa7Var = this.M5;
        if (xa7Var != null && (message = xa7Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final boolean J7() {
        qu1 qu1Var = this.D9;
        if (qu1Var != null && qu1Var.w()) {
            return true;
        }
        return false;
    }

    public final void J8() {
        if (this.e2.getTag() != null && ((Integer) this.e2.getTag()).intValue() == 5) {
            if (!this.ld) {
                this.ld = true;
                gj7 messagesController = getMessagesController();
                long j = this.q6;
                an1 an1Var = new an1(this, (byte) 2);
                messagesController.getClass();
                ?? tLMethod = new TLMethod();
                p5c n1 = messagesController.n1(j);
                tLMethod.peer = n1;
                if (n1 instanceof x5c) {
                    an1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tLMethod, new xe7(messagesController, j, an1Var, (byte) 10));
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
            SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
            edit.putBoolean("dialog_bar_archived" + this.q6, false);
            edit.putBoolean("dialog_bar_block" + this.q6, false);
            edit.putBoolean("dialog_bar_report" + this.q6, false);
            edit.commit();
            Sd(false);
            xx7 notificationsController = getNotificationsController();
            long j2 = this.q6;
            long b = b();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = xx7.p(j2, b, false);
            SharedPreferences.Editor remove = edit2.remove("notify2_" + p);
            remove.remove("custom_" + p);
            notificationsController.getMessagesStorage().K1(j2, 0L);
            yxb yxbVar = (yxb) notificationsController.getMessagesController().W.f(j2);
            if (yxbVar != null) {
                yxbVar.notify_settings = new TLObject();
            }
            edit2.commit();
            notificationsController.getNotificationsController().c0(j2, b, true);
        } else if (this.e2.getTag() != null && ((Integer) this.e2.getTag()).intValue() == 4) {
            vub vubVar = this.y8;
            if (vubVar != null && vubVar.participants != null) {
                xo6 xo6Var = new xo6();
                while (true) {
                    int size = this.y8.participants.participants.size();
                    vub vubVar2 = this.y8;
                    if (i < size) {
                        xo6Var.k(vubVar2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = vubVar2.id;
                        k06 k06Var = new k06(getParentActivity(), this.currentAccount, xo6Var, this.y8.id, this, this.Na);
                        k06Var.e2 = new qm1(this, (byte) 22);
                        k06Var.show();
                        return;
                    }
                }
            }
        } else if (this.e2.getTag() != null) {
            gc(1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.f.id);
            bundle.putBoolean("addContact", true);
            bw2 bw2Var = new bw2(bundle);
            bw2Var.S = new qm1(this, (byte) 23);
            presentFragment(bw2Var);
        }
    }

    public final void J9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            xo6 xo6Var = new xo6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new xa7(this.currentAccount, tL_message, false, false));
            xo6Var.k(fj3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().S1().k.c(xo6Var, new nj1(xo6Var, pVar, (byte) 17), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void Ja(long j) {
        int i;
        boolean z;
        r1a r1aVar;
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
                s1a J1 = getMessagesController().J1();
                long b = b();
                ArrayList arrayList = J1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        r1aVar = (r1a) arrayList.get(i2);
                        if (r1aVar.a == b) {
                            break;
                        }
                        i2++;
                    } else {
                        r1aVar = null;
                        break;
                    }
                }
                if (r1aVar != null && !r1aVar.i) {
                    J1.f(b, null);
                }
            }
            X6();
            Pd(true);
            xr1 xr1Var = this.t1;
            if (xr1Var != null) {
                xr1Var.n(true);
                this.t1.b();
            }
            nve nveVar = this.r0;
            if (nveVar != null) {
                nveVar.setCurrentTopic(j);
                nve nveVar2 = this.r0;
                if (this.n0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                nveVar2.setMenuAvailable(z);
            }
            Sd(true);
            fd(true);
            N7(true);
            M7(true);
            rs1 rs1Var = this.e0;
            if (rs1Var != null) {
                rs1Var.Q0(false);
                this.e0.F2(true);
            }
            N4(true, true);
            rv1 rv1Var = this.Ed;
            if (rv1Var != null && this.actionBar.r0) {
                rv1Var.k(null);
            }
        }
    }

    public final void Jb(TLRPC.Document document) {
        String W;
        if (document == null || (W = xa7.W(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = W.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        tfa c = tfa.c(W, this.q6, this.K5, this.q4, null, false, arrayList, null, null, true, 0, 0, null, false);
        c.K = h7();
        vfa.B(this.currentAccount).q0(c);
        K4();
    }

    public final void Jc() {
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
        String M0 = ki6.M0(2131743260, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.a0(null, null, 2131743261, str));
        alertDialog$Builder.j(ki6.M0(2131751258, null), new qm1(this, (byte) 15));
        alertDialog$Builder.g(ki6.M0(2131752532, null), new qm1(this, (byte) 16));
        zeVar.setOnDismissListener(new tm1(this, (byte) 7));
        this.Qc = alertDialog$Builder.o();
    }

    public final void Jd() {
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

    @Override
    public final boolean K() {
        return false;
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
            rs1 rs1Var = this.e0;
            if (rs1Var != null) {
                rs1Var.e2(null, null, null);
            }
        }
        M7(false);
        if (this.k4 == 0) {
            getMediaDataController().G(this.q6, this.w4, true);
        }
    }

    public final void K5() {
        int i;
        yv1 yv1Var = this.Ma;
        if (yv1Var != null) {
            yv1Var.K5();
        }
        int M = nm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + nm.m + ((int) B7(nm.M(7.0f)));
        bt1 bt1Var = this.H1;
        if (bt1Var != null) {
            i = nm.M(bt1Var.I * 35.0f);
        } else {
            i = 0;
        }
        int M2 = nm.M(e7() * 43.0f) + M + i;
        int M3 = nm.M(60.0f) + ((int) this.w.d());
        ov ovVar = this.e4;
        if (ovVar != null) {
            ovVar.setPadding(0, M2, 0, M3);
        }
        kl5 kl5Var = this.M1;
        if (kl5Var != null) {
            kl5Var.e.setPadding(0, M2, 0, M3);
            kl5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        ie ieVar = this.d4;
        if (ieVar != null) {
            n02 n02Var = (n02) ieVar.b;
            n02Var.setFadeZoneTop(M2);
            n02Var.setFadeZoneBottom(M3);
        }
        kp4 kp4Var = this.v2;
        if (kp4Var != null) {
            kp4Var.setTranslationY(M2);
        }
        zab zabVar = this.w2;
        if (zabVar != null) {
            zabVar.a.setTranslationY(((M2 - M3) / 2.0f) + nm.M(32.0f));
        }
    }

    public final nve K6() {
        long b;
        boolean z;
        if (this.r0 == null && getParentActivity() != null && this.q1 != null) {
            nve nveVar = new nve(getParentActivity(), this.currentAccount, a(), this.Na, new ft1(this));
            this.r0 = nveVar;
            this.q1.addView(nveVar, nqh.c(-1.0f, -1));
        }
        nve nveVar2 = this.r0;
        if (nveVar2 != null) {
            if (n8()) {
                b = o7();
            } else {
                b = b();
            }
            nveVar2.setCurrentTopic(b);
            nve nveVar3 = this.r0;
            if (this.n0 != null) {
                z = true;
            } else {
                z = false;
            }
            nveVar3.setMenuAvailable(z);
        }
        return this.r0;
    }

    public final void K7() {
        nx3 editField;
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
        rs1 rs1Var = this.e0;
        if (rs1Var != null && (editField = rs1Var.getEditField()) != null) {
            if (this.e0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        qu1 qu1Var = this.D9;
        if (qu1Var != null) {
            qu1Var.e(true);
            SparseArray sparseArray = this.D9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        tt1 tt1Var = this.N9;
        if (tt1Var != null) {
            nm.r(tt1Var.L);
            tt1Var.a();
        }
        rs1 rs1Var2 = this.e0;
        if (rs1Var2 != null) {
            rs1Var2.e0 = false;
        }
        this.O9 = false;
        if (this.fc != null) {
            S7();
        }
    }

    public final void K8(Integer num, Boolean bool) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic2;
        yv1 yv1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic g;
        if (num.intValue() != b()) {
            this.Dd = false;
            in1 in1Var = this.Xc;
            if (in1Var != null) {
                nm.r(in1Var);
                this.Xc.run();
                this.Xc = null;
            }
            hw1 hw1Var = this.ad;
            if (hw1Var != null && num.intValue() == 0) {
                hw1Var.b(0, 0L);
            }
            nwe nweVar = this.k2;
            long intValue = num.intValue();
            ArrayList m = gj7.w1(nweVar.e).m4.m(-nweVar.f);
            if (m != null) {
                int size = m.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = m.get(i3);
                    i3++;
                    tL_forumTopic = (TLRPC.TL_forumTopic) obj;
                    if (tL_forumTopic.id == intValue) {
                        break;
                    }
                }
            }
            tL_forumTopic = null;
            if (tL_forumTopic == null) {
                message = null;
            } else {
                message = tL_forumTopic.topicStartMessage;
            }
            if (message == null && tL_forumTopic != null && (g = getMessagesController().m4.g(-a(), tL_forumTopic.id)) != null) {
                message = g.topicStartMessage;
                tL_forumTopic2 = g;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null || num.intValue() == 0) {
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
                if (message != null && num.intValue() != 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new xa7(getCurrentAccount(), message, false, false));
                    yv1Var = this;
                    yv1Var.cc(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    yv1Var = this;
                    yv1Var.v4 = null;
                    yv1Var.t4 = null;
                    yv1Var.q4 = null;
                    yv1Var.K5 = null;
                    yv1Var.E4 = 0;
                    yv1Var.F4 = 0;
                    yv1Var.G4 = 0;
                    yv1Var.w4 = 0L;
                    yv1Var.x4 = 0;
                    yv1Var.y4 = null;
                    yv1Var.B4 = false;
                    yv1Var.z4 = false;
                }
                ku1 ku1Var = yv1Var.H0;
                if (ku1Var != null) {
                    if (ku1Var.M >= 0 && !ku1Var.I()) {
                        ku1 ku1Var2 = yv1Var.H0;
                        ku1Var2.s(ku1Var2.M);
                    } else {
                        ku1 ku1Var3 = yv1Var.H0;
                        if (ku1Var3.M < 0 && ku1Var3.I()) {
                            yv1Var.H0.i(0);
                        }
                    }
                    yv1Var.H0.O();
                }
                yv1Var.X6();
                yv1Var.Pd(true);
                yv1Var.t1.n(true);
                if (tL_forumTopic2 != null) {
                    yv1Var.Vd();
                } else {
                    yv1Var.t1.b();
                }
                yv1Var.k2.setCurrentTopic(yv1Var.b());
                yv1Var.Sd(true);
                yv1Var.fd(true);
                yv1Var.getMessagesController().e5(-yv1Var.a(), yv1Var.b());
                yv1Var.kb();
                yv1Var.N7(true);
                yv1Var.M7(true);
                yv1Var.N4(true, true);
                if (yv1Var.e0 != null) {
                    if (!n6f.w(yv1Var.f)) {
                        yv1Var.e0.Q0(false);
                    }
                    yv1Var.e0.F2(true);
                }
                if (tL_forumTopic2 != null) {
                    yv1Var.getMessagesController().m4.l(yv1Var.q6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                yv1Var.E1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                yv1Var.F1 = i2;
                yv1Var.Cd(false);
                yv1Var.Bd(false);
                yv1Var.Td();
                rv1 rv1Var = yv1Var.Ed;
                if (rv1Var != null && yv1Var.actionBar.r0) {
                    rv1Var.k(null);
                }
                if (n6f.w(yv1Var.f)) {
                    yv1Var.getMediaDataController().M0(wl7.a(yv1Var.q6, num.intValue()), true);
                }
            }
        }
    }

    public final void K9() {
        gj7 messagesController = getMessagesController();
        long j = this.q6;
        long j2 = this.i7;
        int i = this.classGuid;
        int i2 = this.k4;
        long j3 = this.w4;
        int i3 = this.G4;
        int i4 = this.s6;
        this.s6 = i4 + 1;
        messagesController.l3(j, j2, false, 30, 0, 0, true, 0, i, 0, i2, j3, i3, i4, this.B4);
    }

    public final void Ka(int i, boolean z) {
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && jr5Var.getLastFragment() == this) {
            Bundle bundle = new Bundle();
            TLRPC.EncryptedChat encryptedChat = this.h;
            if (encryptedChat != null) {
                bundle.putInt("enc_id", encryptedChat.id);
            } else {
                tub tubVar = this.e;
                if (tubVar != null) {
                    bundle.putLong("chat_id", tubVar.id);
                } else {
                    bundle.putLong("user_id", this.f.id);
                }
            }
            bundle.putInt("chatMode", 1);
            if (z) {
                bundle.putInt("converting_toast_from", i);
                bundle.putBoolean("converting_toast", true);
            }
            yv1 yv1Var = new yv1(bundle);
            if (this.B4) {
                kt4.a(yv1Var, wl7.a(a(), b()));
            }
            yv1Var.w9 = new zr1(this);
            presentFragment(yv1Var, false);
        }
    }

    public final void Kb(frb frbVar, boolean z, int i, long j) {
        long j2;
        String str;
        js1 js1Var = this.b2;
        if (js1Var == null) {
            return;
        }
        qzc qzcVar = js1Var.getAdapter().A0;
        if (qzcVar != null) {
            j2 = qzcVar.id;
        } else {
            j2 = 0;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("id", frbVar.id);
        hashMap.put("query_id", String.valueOf(frbVar.query_id));
        hashMap.put("bot", String.valueOf(j2));
        qzc qzcVar2 = this.b2.getAdapter().A0;
        if (qzcVar2 == null) {
            str = "";
        } else {
            str = qzcVar2.username;
        }
        hashMap.put("bot_name", str);
        j5 accountInstance = getAccountInstance();
        long j3 = this.q6;
        xa7 xa7Var = this.K5;
        xa7 xa7Var2 = this.q4;
        vfa.R(i, j3, j, t7(), accountInstance, this.I5, xa7Var, xa7Var2, h7(), frbVar, hashMap, null, this, z);
        this.e0.setFieldText("");
        M7(false);
        getMediaDataController().x0(j2, false);
    }

    public final void Kc(View view, CharSequence charSequence, boolean z) {
        ym5 ym5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((ym5Var = this.F2) != null && ym5Var.c0)) {
                this.F2.v(nm.X2(ki6.a0("SlowModeHint", null, 2131744838, charSequence)));
                if (z) {
                    this.F2.A(view, true);
                }
            }
        }
    }

    public final void Kd(String str) {
        if (this.k4 == 7 && !TextUtils.equals(this.N3, str)) {
            k6();
            Cc(true);
            this.N3 = str;
            this.M3 = str;
            k5(false);
            Q5(true);
            this.k7 = 0L;
            this.H7 = false;
            rl5.a(this.currentAccount).b(this.h4).a();
            this.f4.f();
            this.e4.requestLayout();
            if (this.e4.getLayoutManager() != null) {
                this.e4.getLayoutManager().m0(0);
            }
            Id();
            this.w2.e(true, true);
            X6();
        }
    }

    public final void L4(xa7 xa7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
        String M0 = ki6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        if (xa7Var.D == 3) {
            zeVar.X = ki6.M0(2131747747, null);
        } else {
            zeVar.X = ki6.a0("NoHandleAppInstalled", null, 2131747774, xa7Var.I0().mime_type);
        }
        showDialog(zeVar);
    }

    public final void L5() {
        int i;
        float f = (1.0f - this.Pd.e) * (1.0f - this.Nd.e);
        this.C1.setTranslationX((1.0f - f) * nm.M(80.0f));
        this.C1.setAlpha(f);
        z02 z02Var = this.C1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        z02Var.setVisibility(i);
    }

    public final void L6() {
        za7 za7Var;
        hd7 hd7Var = this.D5;
        if (hd7Var != null) {
            uc(hd7Var);
            return;
        }
        j2d j2dVar = this.d6;
        if (j2dVar != null) {
            qc(true, j2dVar, false, true);
            return;
        }
        pv1 pv1Var = this.I5;
        xa7 xa7Var = this.K5;
        if (pv1Var != null) {
            tc(xa7Var, pv1Var);
        } else if (xa7Var != null && xa7Var != this.q4) {
            sc(xa7Var);
        } else {
            bb7 bb7Var = this.C5;
            if (bb7Var != null && (za7Var = bb7Var.b) != null) {
                rc(za7Var.e);
                return;
            }
            xa7 xa7Var2 = this.M5;
            if (xa7Var2 != null) {
                pc(true, null, xa7Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                qc(false, null, true, true);
            }
        }
    }

    public final void L7() {
        if (getUserConfig().p()) {
            u41.b0(this).c(ki6.M0(2131754481, null)).j();
            getMessagesController().o0(true);
            lb(this.A5);
            nb(this.A5);
            return;
        }
        showDialog(new lt8((e) this, 3, true));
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
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(-a(), l.longValue());
            if (l.longValue() != 0 && g != null) {
                int i3 = g.read_inbox_max_id;
                this.E4 = i3;
                this.F4 = g.read_outbox_max_id;
                this.G4 = Math.max(1, i3);
                getMessagesController().m4.l(this.q6, fj3.n(g.from_id));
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
            Pd(true);
            this.t1.n(true);
            this.t1.b();
            this.k2.setCurrentTopic(l.longValue());
            Sd(true);
            fd(true);
            getMessagesController().e5(-a(), b());
            O7(true);
            M7(true);
            rs1 rs1Var = this.e0;
            if (rs1Var != null) {
                rs1Var.Q0(false);
                this.e0.F2(true);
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
            Cd(false);
            Bd(false);
            Td();
            rv1 rv1Var = this.Ed;
            if (rv1Var != null && this.actionBar.r0) {
                rv1Var.k(null);
            }
        }
    }

    public final void L9(int i, Boolean bool, j2d j2dVar, r0e r0eVar) {
        xa7 xa7Var;
        xa7 xa7Var2;
        if (this.tc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.d6 = j2dVar;
            String str = r0eVar.message;
            j2dVar.display_url = str;
            if (!(j2dVar instanceof k2d) && !(j2dVar instanceof p2d)) {
                this.d6 = null;
                bb7 bb7Var = this.C5;
                if (bb7Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.e0.getFieldText();
                    xa7 xa7Var3 = this.K5;
                    if (xa7Var3 == this.q4) {
                        xa7Var2 = null;
                    } else {
                        xa7Var2 = xa7Var3;
                    }
                    bb7Var.e(i2, null, fieldText, xa7Var2, this.I5, this.M5);
                }
                L6();
                return;
            }
            boolean z = j2dVar instanceof p2d;
            if (z) {
                this.f6 = str;
            }
            if (this.h != null && z) {
                j2dVar.url = str;
            }
            bb7 bb7Var2 = this.C5;
            if (bb7Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.e0.getFieldText();
                xa7 xa7Var4 = this.K5;
                if (xa7Var4 == this.q4) {
                    xa7Var = null;
                } else {
                    xa7Var = xa7Var4;
                }
                bb7Var2.e(i3, null, fieldText2, xa7Var, this.I5, this.M5);
            }
            qc(true, this.d6, false, true);
            return;
        }
        this.d6 = null;
        L6();
    }

    public final void La(tub tubVar) {
        boolean z;
        ym5 ym5Var = this.O1;
        if (ym5Var != null && ym5Var.c0) {
            ym5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ym5 ym5Var2 = this.P1;
        if (ym5Var2 != null && ym5Var2.c0) {
            ym5Var2.f(true);
            z = true;
        }
        if (z) {
            nm.i3(new nj1(this, tubVar, (byte) 16), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Qd.a(true, true);
            r7 r7Var = this.n0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = this.k0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            us2 us2Var = this.j0;
            if (us2Var != null) {
                us2Var.b(false);
            }
            r7 r7Var2 = this.o0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(0);
            }
            r7 r7Var3 = this.t0;
            if (r7Var3 != null && this.ta) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.u0;
            if (q6Var2 != null && this.ua) {
                q6Var2.e(8);
            }
            r7 r7Var4 = this.p0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = this.q0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
            this.v0 = true;
            Gd(0, 0, -1);
            fd(false);
            ImageView imageView = this.l3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.m3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        r7 r7Var6 = this.o0;
        if (r7Var6 != null) {
            this.td = true;
            this.p5 = false;
            r7Var6.G(false);
            this.td = false;
        }
        Gb(tubVar, null);
        zd(0, true);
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

    public final void Lc(hd7 hd7Var) {
        if (this.M5 == null) {
            return;
        }
        new gd7(getParentActivity(), this.currentAccount, this.q6, hd7Var, this, getResourceProvider(), 0, new rm1(this, (byte) 9)).show();
    }

    public final void Ld() {
        rs1 rs1Var;
        if (this.X != null) {
            this.L0.setBackground(null);
            this.L0.setOnClickListener(null);
            boolean z = true;
            if (this.k4 == 3 && o7() == 2666000) {
                this.L0.setText(ki6.M0(2131753836, null));
                this.X.setVisibility(0);
                this.b2.setVisibility(8);
                this.b2.setTag(null);
                td();
                enb enbVar = this.w1;
                if (enbVar != null) {
                    enbVar.f();
                }
            } else {
                tub tubVar = this.e;
                if (tubVar != null && !pe2.n(tubVar)) {
                    tub tubVar2 = this.e;
                    if (!pe2.p(tubVar2) && !pe2.u(tubVar2) && !pe2.s(tubVar2) && !pe2.v(tubVar2) && !pe2.l(tubVar2) && !pe2.o(tubVar2) && !pe2.t(tubVar2)) {
                        tub tubVar3 = this.e;
                        if (!tubVar3.gigagroup && (!pe2.T(tubVar3) || this.e.megagroup)) {
                            tub tubVar4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = tubVar4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (pe2.s0(tubVar4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231133).mutate();
                                    int i = aje.xi;
                                    mutate.setTint(getThemedColor(i));
                                    this.U0 = mutate;
                                    this.R0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, nm.M(14.0f), nm.M(14.0f));
                                    vo2 vo2Var = new vo2(null, mutate, nm.M(-6.0f), nm.M(-6.0f));
                                    int M = nm.M(14.0f);
                                    int M2 = nm.M(14.0f);
                                    vo2Var.e = M;
                                    vo2Var.f = M2;
                                    int M3 = nm.M(14.0f);
                                    int M4 = nm.M(14.0f);
                                    vo2Var.h = M3;
                                    vo2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(ki6.M0(2131753536, null)));
                                    spannableStringBuilder.setSpan(new at4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(vo2Var, 1), 0, 1, 33);
                                    TextView textView = this.L0;
                                    int i2 = aje.c6;
                                    cke.R(textView, aje.e0(0, aje.v0(null, i2, false)), null, cke.M(i2), null);
                                    this.L0.setText(spannableStringBuilder);
                                    this.L0.setOnClickListener(new wm1(this, (byte) 1));
                                } else {
                                    this.L0.setText(ki6.M0(2131749193, null));
                                }
                            } else {
                                boolean F1 = nm.F1(tubVar4.banned_rights);
                                TextView textView2 = this.L0;
                                if (F1) {
                                    textView2.setText(ki6.M0(2131745153, null));
                                } else {
                                    textView2.setText(ki6.a0("SendMessageRestricted", null, 2131745154, ki6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.X.setVisibility(0);
                            this.b2.setVisibility(8);
                            this.b2.setTag(null);
                            td();
                            enb enbVar2 = this.w1;
                            if (enbVar2 != null) {
                                enbVar2.f();
                            }
                        }
                    }
                }
                b6(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.r1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.L0.setText(ki6.M0(2131751052, null));
                        this.X.setVisibility(0);
                        this.e0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        g59.q("AwaitingEncryption", null, 2131753711, new Object[]{h50.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.L0);
                        this.X.setVisibility(0);
                        this.e0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.L0.setText(ki6.M0(2131751051, null));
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
                    if (this.w1 != null && (rs1Var = this.e0) != null && rs1Var.O0()) {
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
                this.e0.Q0(false);
                if (getParentActivity() != null) {
                    nm.x1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    @Override
    public final void M(final uu6 uu6Var, final daf dafVar, final boolean z, final int i, final boolean z2, long j) {
        if (uu6Var == null) {
            return;
        }
        this.Md.a(false, true);
        xa7 xa7Var = this.M5;
        if (xa7Var != null && xa7Var.E5() && !pe2.z(this.currentAccount, 24, xa7.E0(this.M5.k))) {
            hd7 hd7Var = this.D5;
            if (hd7Var == null) {
                hd7Var = hd7.b(this.M5.k.suggested_post);
            }
            if (!o5b.R(this.currentAccount, hd7Var.a)) {
                Lc(hd7Var);
                return;
            }
        }
        if (dafVar != null && dafVar.s) {
            gn1 gn1Var = new gn1(this, (byte) 17);
            this.N7 = gn1Var;
            nm.i3(gn1Var, 3000L);
        }
        N6(uu6Var.a, uu6Var.n);
        qk.Y(this.currentAccount, a(), 1, new d8f() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                yv1 yv1Var = yv1.this;
                xa7 xa7Var2 = yv1Var.M5;
                uu6 uu6Var2 = uu6Var;
                daf dafVar2 = dafVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (xa7Var2 != null && xa7Var2.E5()) {
                    hd7 hd7Var2 = yv1Var.D5;
                    if (hd7Var2 == null) {
                        hd7Var2 = hd7.b(yv1Var.M5.k.suggested_post);
                    }
                    hd7 hd7Var3 = hd7Var2;
                    if (uu6Var2.b) {
                        j5 accountInstance = yv1Var.getAccountInstance();
                        String str = uu6Var2.I;
                        String str2 = uu6Var2.g;
                        TLRPC.Photo photo = uu6Var2.e;
                        long j2 = yv1Var.q6;
                        xa7 xa7Var3 = yv1Var.M5;
                        xa7 xa7Var4 = yv1Var.q4;
                        pv1 pv1Var = yv1Var.I5;
                        ArrayList arrayList = uu6Var2.n;
                        int i3 = uu6Var2.x;
                        boolean z5 = uu6Var2.M;
                        CharSequence charSequence = uu6Var2.a;
                        vfa.a0(i3, i2, j2, uu6Var2.y, l.longValue(), yv1Var.t7(), accountInstance, pv1Var, xa7Var3, xa7Var4, null, hd7Var3, yv1Var.h7(), dafVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (uu6Var2.h != null) {
                        vfa.Y(yv1Var.getAccountInstance(), uu6Var2.h, uu6Var2.c, null, yv1Var.q6, yv1Var.M5, yv1Var.q4, yv1Var.I5, uu6Var2.n, uu6Var2.r, null, uu6Var2.x, null, dafVar2, z3, i2, z4, uu6Var2.a, yv1Var.h7(), uu6Var2.y, l.longValue(), yv1Var.t7(), hd7Var3);
                    } else if (uu6Var2.I != null) {
                        vfa.Y(yv1Var.getAccountInstance(), uu6Var2.I, uu6Var2.c, null, yv1Var.q6, yv1Var.M5, yv1Var.q4, yv1Var.I5, uu6Var2.n, uu6Var2.r, null, uu6Var2.x, null, dafVar2, z3, i2, z4, uu6Var2.a, yv1Var.h7(), uu6Var2.y, l.longValue(), yv1Var.t7(), hd7Var3);
                    }
                } else if (uu6Var2.b) {
                    j5 accountInstance2 = yv1Var.getAccountInstance();
                    String str3 = uu6Var2.I;
                    String str4 = uu6Var2.g;
                    TLRPC.Photo photo2 = uu6Var2.e;
                    long j3 = yv1Var.q6;
                    xa7 xa7Var5 = yv1Var.K5;
                    xa7 xa7Var6 = yv1Var.q4;
                    pv1 pv1Var2 = yv1Var.I5;
                    ArrayList arrayList2 = uu6Var2.n;
                    int i4 = uu6Var2.x;
                    xa7 xa7Var7 = yv1Var.M5;
                    boolean z6 = uu6Var2.M;
                    CharSequence charSequence2 = uu6Var2.a;
                    vfa.a0(i4, i2, j3, uu6Var2.y, l.longValue(), yv1Var.t7(), accountInstance2, pv1Var2, xa7Var5, xa7Var6, xa7Var7, yv1Var.D5, yv1Var.h7(), dafVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (uu6Var2.h != null) {
                    vfa.Y(yv1Var.getAccountInstance(), uu6Var2.h, uu6Var2.c, null, yv1Var.q6, yv1Var.K5, yv1Var.q4, yv1Var.I5, uu6Var2.n, uu6Var2.r, null, uu6Var2.x, yv1Var.M5, dafVar2, z3, i2, z4, uu6Var2.a, yv1Var.h7(), uu6Var2.y, l.longValue(), yv1Var.t7(), yv1Var.D5);
                } else if (uu6Var2.I != null) {
                    vfa.Y(yv1Var.getAccountInstance(), uu6Var2.I, uu6Var2.c, null, yv1Var.q6, yv1Var.K5, yv1Var.q4, yv1Var.I5, uu6Var2.n, uu6Var2.r, null, uu6Var2.x, yv1Var.M5, dafVar2, z3, i2, z4, uu6Var2.a, yv1Var.h7(), uu6Var2.y, l.longValue(), yv1Var.t7(), yv1Var.D5);
                }
                yv1Var.K4();
            }
        }, j);
    }

    public final void M4() {
        long j;
        ve2 ve2Var = this.ya;
        if (ve2Var != null) {
            if (this.B4) {
                if (ve2Var.L != null) {
                    if (getParentLayout() != null) {
                        ef0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.v4, this.q6, this.eb, this.db);
                    }
                    tub tubVar = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.ya.L;
                    long j2 = this.q6;
                    int i = this.db;
                    int i2 = this.eb;
                    if (getParentLayout() != null) {
                        ef0.a(this, getParentLayout().getFragmentStack().indexOf(this), tubVar, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.ya.a);
                    bundle.putInt("dialog_filter_id", this.ya.b);
                    bundle.putBoolean("pulled", true);
                    yv1 g = kt4.g(this, -this.q6, this.ya.L, 0, bundle);
                    g.Aa = true;
                    fe = true;
                    presentFragment(g, true);
                    return;
                }
                return;
            }
            tub tubVar2 = ve2Var.K;
            long j3 = 0;
            if (tubVar2 == null) {
                j = 0;
            } else {
                j = tubVar2.id;
            }
            if (j != 0) {
                H4();
                ve2 ve2Var2 = this.ya;
                tub tubVar3 = ve2Var2.K;
                long j4 = ve2Var2.d0;
                int i3 = ve2Var2.a;
                int i4 = ve2Var2.b;
                if (getParentLayout() != null) {
                    ef0.a(this, getParentLayout().getFragmentStack().indexOf(this), tubVar3, null, null, j4, i3, i4);
                }
                Bundle bundle2 = new Bundle();
                tub tubVar4 = this.ya.K;
                if (tubVar4 != null) {
                    j3 = tubVar4.id;
                }
                bundle2.putLong("chat_id", j3);
                bundle2.putInt("dialog_folder_id", this.ya.a);
                bundle2.putInt("dialog_filter_id", this.ya.b);
                bundle2.putBoolean("pulled", true);
                gj7.w1(this.currentAccount).c4.edit().remove("diditem" + this.ya.d0).apply();
                yv1 yv1Var = new yv1(bundle2);
                ArrayList arrayList = this.jc;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.jc;
                    yv1Var.jc = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                yv1Var.Aa = true;
                fe = true;
                presentFragment(yv1Var, true);
            }
        }
    }

    public final void M5() {
        yv1 yv1Var = this.Ma;
        if (yv1Var != null) {
            yv1Var.M5();
        }
        float f = 0.0f;
        if (!this.yb) {
            f = nm.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float B7 = B7(nm.M(7.0f)) + f;
        if (this.k2 != null) {
            B7 += C7(jwe.a);
        }
        if (this.H1 != null) {
            B7 += nm.M(35.0f) * this.H1.I;
        }
        this.d0.setFadeZoneTop((int) ((e7() * nm.M(43.0f)) + B7));
    }

    public final void M7(boolean z) {
        qc(false, null, false, z);
    }

    public final void M8(int i) {
        this.actionBar.setSubtitle(ki6.G(i, "messages", new Object[0]));
    }

    public final void M9(CharSequence charSequence, gj7 gj7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        j3f[] j3fVarArr;
        if (this.c6 != 0) {
            getConnectionsManager().cancelRequest(this.c6, true);
            this.c6 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = nm.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (j3fVarArr = (j3f[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), j3f.class)) != null && j3fVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (j3f j3fVar : j3fVarArr) {
                    arrayList.add(j3fVar.getURL());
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
            tg4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                nm.h3(new qo1(this, (byte) 7));
                return;
            }
        }
        if (arrayList == null) {
            nm.h3(new qo1(this, (byte) 6));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && gj7Var.E2 == 2) {
            nm.h3(new rn1(this, gj7Var, charSequence, z));
            return;
        }
        r0e r0eVar = new r0e();
        if (str instanceof String) {
            charSequence2 = str;
            r0eVar.message = charSequence2;
        } else {
            charSequence2 = str.toString();
            r0eVar.message = charSequence2;
        }
        j2d j2dVar = this.d6;
        if (j2dVar == null || !charSequence2.equals(j2dVar.displayedText)) {
            int i2 = this.tc + 1;
            this.tc = i2;
            wo1 wo1Var = new wo1(this, i2, r0eVar, (byte) 0);
            HashMap hashMap = this.uc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.uc = hashMap;
            }
            j2d j2dVar2 = (j2d) hashMap.get(r0eVar.message);
            if (j2dVar2 != null) {
                wo1Var.a(Boolean.TRUE, j2dVar2);
                return;
            }
            p pVar = new p(this, r0eVar, wo1Var, (byte) 6);
            if (this.c6 != 0) {
                getConnectionsManager().cancelRequest(this.c6, true);
            }
            this.c6 = getConnectionsManager().sendRequestTyped(r0eVar, new lc((byte) 0), new jg2(this, pVar, (byte) 7));
            getConnectionsManager().bindRequestToGuid(this.c6, this.classGuid);
        }
    }

    public final void Ma(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        r7 r7Var;
        int i2;
        ym5 ym5Var = this.O1;
        if (ym5Var != null && ym5Var.c0) {
            ym5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ym5 ym5Var2 = this.P1;
        if (ym5Var2 != null && ym5Var2.c0) {
            ym5Var2.f(true);
            z = true;
        }
        if (z) {
            nm.i3(new sm1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Qd.a(true, true);
            r7 r7Var2 = this.n0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            q6 q6Var = this.k0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            us2 us2Var = this.j0;
            if (us2Var != null) {
                us2Var.b(false);
            }
            if ((this.w4 == 0 || (i2 = this.k4) == 3 || i2 == 8) && (r7Var = this.o0) != null) {
                r7Var.setVisibility(0);
            }
            r7 r7Var3 = this.t0;
            if (r7Var3 != null && this.ta) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.u0;
            if (q6Var2 != null && this.ua) {
                q6Var2.e(8);
            }
            r7 r7Var4 = this.p0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = this.q0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
            this.v0 = true;
            Gd(0, 0, -1);
            fd(false);
        }
        if ((this.w4 == 0 || this.B4 || (i = this.k4) == 3 || i == 8) && !n6f.B(this.f)) {
            if (str == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.p5 = z2;
            r7 r7Var6 = this.o0;
            if (r7Var6 != null) {
                r7Var6.G(z2);
            }
        }
        r7 r7Var7 = this.o0;
        if (r7Var7 != null) {
            r7Var7.P(str, false);
        }
        sy6 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.M3 = str2;
        mediaDataController.b2(str2, this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, !TextUtils.isEmpty(str), this.J3);
        zd(0, true);
    }

    public final void Mb(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (y5()) {
            if (!TextUtils.isEmpty(str)) {
                tfa c = tfa.c(str, this.q6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                c.K = h7();
                c.Q = j;
                c.L = z2;
                c.S = 0L;
                c.T = t7();
                c.V = this.D5;
                vfa.B(this.currentAccount).q0(c);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                tfa b = tfa.b((qzc) obj, this.q6, null, null, null, null, z, i, 0);
                b.K = h7();
                b.Q = j2;
                b.L = z2;
                b.S = 0L;
                b.T = t7();
                b.V = this.D5;
                getSendMessagesHelper().q0(b);
                j2 = 0;
            }
            K4();
        }
    }

    public final void Mc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.fc == null) {
            it1 it1Var = new it1(this, this, getParentActivity(), this.currentAccount, this.Na);
            this.fc = it1Var;
            it1Var.setPadding(nm.M(4.0f), nm.M(24.0f), nm.M(4.0f), nm.M(0.0f));
            this.fc.setDelegate(new jt1(this));
            this.fc.setTop(true);
            int i2 = 0;
            this.fc.setClipChildren(false);
            this.fc.setClipToPadding(false);
            this.fc.setVisibility(0);
            it1 it1Var2 = this.fc;
            if (it1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745434;
            } else {
                i = 2131745433;
            }
            it1Var2.setHint(ki6.M0(i, null));
            this.q1.addView(this.fc, nqh.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.fc.m(null, null, true);
            this.fc.setTranslationY(-nm.M(12.0f));
            this.fc.setScaleY(0.4f);
            this.fc.setScaleX(0.4f);
            this.fc.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(h63.h).start();
            Md();
            it1 it1Var3 = this.fc;
            float f = this.ca;
            bt1 bt1Var = this.H1;
            if (bt1Var != null) {
                i2 = bt1Var.getCurrentHeight();
            }
            it1Var3.setTranslationY(f + i2);
        }
    }

    public final void Md() {
        boolean z;
        int i;
        int i2;
        oa7 oa7Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.t6;
        if (i3 == 0) {
            ArrayList<xa7> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    xa7 xa7Var = (xa7) sparseArrayArr[i4].valueAt(i5);
                    if (xa7Var.K2()) {
                        ra7 D7 = D7(xa7Var);
                        if (D7 != null) {
                            oa7Var = D7.e(xa7Var);
                        } else {
                            oa7Var = null;
                        }
                        if (oa7Var != null) {
                            if (!oa7Var.h) {
                            }
                        }
                    }
                    arrayList.add(xa7Var);
                }
            }
            it1 it1Var = this.fc;
            if (it1Var != null) {
                it1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.fc.getSelectedReactions().isEmpty();
                z = !isEmpty;
                it1 it1Var2 = this.fc;
                if (isEmpty) {
                    i2 = 2131745434;
                } else {
                    i2 = 2131745433;
                }
                it1Var2.setHint(ki6.M0(i2, null));
                nm.i3(new m00(this, (byte) 4), 120L);
            } else {
                z = !vc9.f(arrayList).isEmpty();
            }
            r7 i6 = this.actionBar.v(null).i(28);
            if (i6 != null) {
                if (z) {
                    i = 2131231911;
                } else {
                    i = 2131231913;
                }
                sa9 sa9Var = i6.y;
                if (sa9Var != null && i6.H != i) {
                    i6.H = i;
                    nm.Q3(sa9Var, i);
                }
            }
        }
        if (this.Ha != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                arrayList2.add((xa7) sparseArray.valueAt(i7));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                arrayList2.add((xa7) sparseArray2.valueAt(i8));
            }
            this.Ha.setSelectedMessages(arrayList2);
        }
    }

    public final void N4(boolean z, boolean z2) {
        long j;
        myb U;
        Long l;
        ylc ylcVar;
        TLRPC.Message message;
        long j2;
        xa7 xa7Var;
        TLRPC.TL_forumTopic g;
        TLRPC.Message message2;
        xa7 xa7Var2;
        String str;
        int Z;
        gsc gscVar;
        long j3;
        int i;
        long j4;
        Paint.FontMetricsInt fontMetricsInt;
        nn nnVar;
        t6c t6cVar;
        long j5;
        TLRPC.Message message3;
        Pair pair;
        Long l2;
        myb mybVar;
        if (this.e0 != null) {
            int i2 = this.k4;
            int i3 = 8;
            if (i2 == 0 || i2 == 8 || (i2 == 3 && getUserConfig().e() == o7())) {
                long j6 = 0;
                if (this.k4 == 8) {
                    if (pe2.p0(this.e)) {
                        if (this.w4 == 0 && pe2.A(this.currentAccount, this.e, 24)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                pv1 pv1Var = null;
                pv1 pv1Var2 = null;
                pv1Var = null;
                pv1Var = null;
                pv1Var = null;
                if (d8()) {
                    xo6 xo6Var = (xo6) getMediaDataController().x1.f(this.q6);
                    if (xo6Var != null && xo6Var.m() > 0) {
                        pair = new Pair(Long.valueOf(xo6Var.j(0)), xo6Var.n(0));
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        l2 = (Long) pair.first;
                        mybVar = (myb) pair.second;
                    } else {
                        l2 = null;
                        mybVar = null;
                    }
                    U = mybVar;
                    l = l2;
                } else {
                    sy6 mediaDataController = getMediaDataController();
                    long j7 = this.q6;
                    if (this.k4 == 3) {
                        j = 0;
                    } else {
                        j = this.w4;
                    }
                    U = mediaDataController.U(j7, j);
                    l = null;
                }
                rs1 rs1Var = this.e0;
                if (U != null) {
                    ylcVar = U.rich_message;
                } else {
                    ylcVar = null;
                }
                rs1Var.setRichDraftPreview(ylcVar);
                ny6 V = sy6.e0(this.currentAccount).V(this.q6, b());
                if (U != null && (t6cVar = U.reply_to) != null && t6cVar.reply_to_msg_id != 0) {
                    sy6 mediaDataController2 = getMediaDataController();
                    long j8 = this.q6;
                    if (l != null) {
                        j5 = l.longValue();
                    } else {
                        j5 = this.w4;
                    }
                    xo6 xo6Var2 = (xo6) mediaDataController2.y1.f(j8);
                    if (xo6Var2 == null) {
                        message3 = null;
                    } else {
                        message3 = (TLRPC.Message) xo6Var2.f(j5);
                    }
                    message = message3;
                } else {
                    message = null;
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
                    rs1 rs1Var2 = this.e0;
                    rs1Var2.P3 = null;
                    rs1Var2.Q3 = !U.no_webpage;
                    boolean isEmpty = U.entities.isEmpty();
                    ?? r11 = U.message;
                    if (!isEmpty) {
                        r11 = SpannableStringBuilder.valueOf(r11);
                        Collections.sort(U.entities, sy6.j2);
                        int i4 = 0;
                        while (i4 < U.entities.size()) {
                            TLRPC.MessageEntity messageEntity = U.entities.get(i4);
                            if (!(messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName)) {
                                if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                                    j3 = j6;
                                    i = i3;
                                    j4 = ((TLRPC.TL_messageEntityMentionName) messageEntity).user_id;
                                } else {
                                    j3 = j6;
                                    i = i3;
                                    if (!(messageEntity instanceof TLRPC.TL_messageEntityCode) && !(messageEntity instanceof TLRPC.TL_messageEntityPre)) {
                                        if (messageEntity instanceof TLRPC.TL_messageEntityBold) {
                                            ?? obj = new Object();
                                            obj.a |= 1;
                                            the theVar = new the(obj, 0);
                                            int i5 = messageEntity.offset;
                                            sy6.f(theVar, i5, messageEntity.length + i5, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                            ?? obj2 = new Object();
                                            obj2.a |= 2;
                                            the theVar2 = new the(obj2, 0);
                                            int i6 = messageEntity.offset;
                                            sy6.f(theVar2, i6, messageEntity.length + i6, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                            ?? obj3 = new Object();
                                            obj3.a |= i;
                                            the theVar3 = new the(obj3, 0);
                                            int i7 = messageEntity.offset;
                                            sy6.f(theVar3, i7, messageEntity.length + i7, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                            ?? obj4 = new Object();
                                            obj4.a |= 16;
                                            the theVar4 = new the(obj4, 0);
                                            int i8 = messageEntity.offset;
                                            sy6.f(theVar4, i8, messageEntity.length + i8, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                            j3f j3fVar = new j3f(messageEntity.url, null);
                                            int i9 = messageEntity.offset;
                                            r11.setSpan(j3fVar, i9, messageEntity.length + i9, 33);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                            ?? obj5 = new Object();
                                            obj5.a |= 256;
                                            the theVar5 = new the(obj5, 0);
                                            int i10 = messageEntity.offset;
                                            sy6.f(theVar5, i10, messageEntity.length + i10, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                                            int i11 = messageEntity.offset;
                                            fa9.e(r11, i11, messageEntity.length + i11, messageEntity.collapsed);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                            try {
                                                fontMetricsInt = this.e0.getEditField().getPaint().getFontMetricsInt();
                                            } catch (Exception e) {
                                                tg4.g(e, false);
                                                fontMetricsInt = null;
                                            }
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                            if (tL_messageEntityCustomEmoji.document != null) {
                                                nnVar = new nn(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                            } else {
                                                nnVar = new nn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                            }
                                            int i12 = messageEntity.offset;
                                            r11.setSpan(nnVar, i12, messageEntity.length + i12, 33);
                                        }
                                    } else {
                                        ?? obj6 = new Object();
                                        obj6.a |= 4;
                                        the theVar6 = new the(obj6, 0);
                                        int i13 = messageEntity.offset;
                                        sy6.f(theVar6, i13, messageEntity.length + i13, r11, true);
                                    }
                                    i4++;
                                    i3 = i;
                                    j6 = j3;
                                }
                            } else {
                                j3 = j6;
                                i = i3;
                                j4 = ((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id;
                            }
                            if (messageEntity.offset + messageEntity.length < r11.length() && r11.charAt(messageEntity.offset + messageEntity.length) == ' ') {
                                messageEntity.length++;
                            }
                            k3f k3fVar = new k3f(String.valueOf(j4), 3, null);
                            int i14 = messageEntity.offset;
                            r11.setSpan(k3fVar, i14, messageEntity.length + i14, 33);
                            i4++;
                            i3 = i;
                            j6 = j3;
                        }
                    }
                    j2 = j6;
                    this.e0.W1(r11, true);
                    if (getArguments().getBoolean("hasUrl", false)) {
                        this.e0.setSelection(U.message.indexOf(10) + 1);
                        nm.i3(new kq1(this, (byte) 3), 700L);
                    }
                    this.e0.setEffectId(U.effect);
                    if (U != null && (gscVar = U.suggested_post) != null) {
                        hd7 b = hd7.b(gscVar);
                        this.D5 = b;
                        uc(b);
                    }
                    xa7Var = this.K5;
                    if (xa7Var != null || this.q4 == xa7Var) {
                        if (message == null && ((xa7Var2 = this.q4) == null || xa7Var2.j1() != message.id)) {
                            xa7 xa7Var3 = new xa7(this.currentAccount, message, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.K5 = xa7Var3;
                            t6c t6cVar2 = U.reply_to;
                            if (t6cVar2 != null) {
                                int i15 = t6cVar2.flags;
                                if ((i15 & 4) != 0 || t6cVar2.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList = t6cVar2.quote_rich;
                                    int i16 = -1;
                                    if (arrayList != null) {
                                        int i17 = t6cVar2.quote_offset;
                                        if (!arrayList.isEmpty()) {
                                            xa7.E0(xa7Var3.k);
                                            ?? obj7 = new Object();
                                            obj7.a = xa7Var3;
                                            obj7.b = -1;
                                            obj7.c = -1;
                                            obj7.d = -1;
                                            obj7.m = true;
                                            obj7.e(i17, arrayList);
                                            pv1Var2 = obj7;
                                        }
                                        this.I5 = pv1Var2;
                                    } else {
                                        String str2 = t6cVar2.quote_text;
                                        if ((i15 & 16) != 0) {
                                            i16 = t6cVar2.quote_offset;
                                        }
                                        TLRPC.Message message4 = xa7Var3.k;
                                        if (message4 != null && (str = message4.message) != null && str2 != null && (Z = xa7.Z(i16, str, str2)) >= 0) {
                                            xa7.E0(xa7Var3.k);
                                            pv1Var = new pv1(Z, str2.length() + Z, xa7Var3);
                                        }
                                        this.I5 = pv1Var;
                                    }
                                }
                            }
                            o5(false);
                            pv1 pv1Var3 = this.I5;
                            xa7 xa7Var4 = this.K5;
                            if (pv1Var3 != null) {
                                tc(xa7Var4, pv1Var3);
                            } else {
                                sc(xa7Var4);
                            }
                            fd(false);
                            return;
                        } else if (l == null && l.longValue() != j2 && this.e != null && (g = getMessagesController().m4.g(this.e.id, l.longValue())) != null && (message2 = g.topicStartMessage) != null) {
                            xa7 xa7Var5 = new xa7(this.currentAccount, message2, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.K5 = xa7Var5;
                            xa7Var5.j1 = g;
                            sc(xa7Var5);
                            fd(false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                j2 = 0;
                if (U != null) {
                    hd7 b2 = hd7.b(gscVar);
                    this.D5 = b2;
                    uc(b2);
                }
                xa7Var = this.K5;
                if (xa7Var != null) {
                }
                if (message == null) {
                }
                if (l == null) {
                }
            }
        }
    }

    public final void N5() {
        if (this.f1 != null) {
            this.f1.setPadding(nm.M(7.0f) + ((int) ((1.0f - e7()) * (1.0f - this.Pd.e) * x7())), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        }
    }

    public final void N6(CharSequence charSequence, ArrayList arrayList) {
        if (this.M5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            xa7 xa7Var = this.M5;
            if (!isEmpty) {
                xa7Var.y1 = charSequence;
                xa7Var.z1 = arrayList;
            } else if (xa7Var.S3()) {
                xa7 xa7Var2 = this.M5;
                xa7Var2.y1 = "";
                xa7Var2.z1 = new ArrayList();
            } else {
                rs1 rs1Var = this.e0;
                if (rs1Var != null) {
                    this.M5.y1 = rs1Var.getFieldText();
                    xa7 xa7Var3 = this.M5;
                    if (xa7Var3.y1 == null && !TextUtils.isEmpty(xa7Var3.k.message)) {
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
                    this.z3.addListener(new nq1(this, (byte) 6));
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
            nm.h3(new fn1(this, i, (byte) 6));
        } else {
            this.actionBar.setSubtitle(ki6.M0(2131747761, null));
        }
    }

    public final void N9(int i, xa7 xa7Var) {
        if (i == 1) {
            ?? tLMethod = new TLMethod();
            tLMethod.id = getMessagesController().u1(this.f);
            getConnectionsManager().sendRequest(tLMethod, new ho1(this, (byte) 2));
            return;
        }
        tfa b = tfa.b(getUserConfig().f(), this.q6, xa7Var, this.q4, null, null, true, 0, 0);
        b.K = h7();
        vfa.B(this.currentAccount).q0(b);
        if (this.k4 == 0) {
            oa(false);
        }
        M7(false);
    }

    public final void Na(qzc qzcVar) {
        boolean z;
        ym5 ym5Var = this.O1;
        if (ym5Var != null && ym5Var.c0) {
            ym5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ym5 ym5Var2 = this.P1;
        if (ym5Var2 != null && ym5Var2.c0) {
            ym5Var2.f(true);
            z = true;
        }
        if (z) {
            nm.i3(new fp1(this, qzcVar, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Qd.a(true, true);
            r7 r7Var = this.n0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = this.k0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            us2 us2Var = this.j0;
            if (us2Var != null) {
                us2Var.b(false);
            }
            r7 r7Var2 = this.o0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(0);
            }
            r7 r7Var3 = this.t0;
            if (r7Var3 != null && this.ta) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.u0;
            if (q6Var2 != null && this.ua) {
                q6Var2.e(8);
            }
            r7 r7Var4 = this.p0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = this.q0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
            this.v0 = true;
            Gd(0, 0, -1);
            fd(false);
            ImageView imageView = this.l3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.m3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        r7 r7Var6 = this.o0;
        if (r7Var6 != null) {
            this.td = true;
            this.p5 = false;
            r7Var6.G(false);
            this.td = false;
        }
        Gb(null, qzcVar);
        zd(0, true);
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
                uu6 uu6Var = (uu6) obj;
                ?? obj2 = new Object();
                if (!uu6Var.b && (str2 = uu6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = uu6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = uu6Var.c;
                obj2.f = uu6Var.g;
                obj2.p = uu6Var.d();
                obj2.o = uu6Var.b;
                obj2.q = uu6Var.i();
                obj2.z = uu6Var.m;
                obj2.A = uu6Var.P;
                CharSequence charSequence = uu6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = uu6Var.n;
                obj2.j = uu6Var.r;
                obj2.h = uu6Var.x;
                obj2.k = uu6Var.s;
                obj2.r = uu6Var.L;
                obj2.x = uu6Var.c();
                arrayList2.add(obj2);
                uu6Var.e();
            }
            N6(((ufa) arrayList2.get(0)).d, ((ufa) arrayList2.get(0)).i);
            vfa.W(getAccountInstance(), arrayList2, this.q6, this.K5, this.q4, null, this.I5, z2, true, null, null, z, i, 0, ((ufa) arrayList2.get(0)).t, null, h7(), 0L, false, 0L, t7(), this.D5, null, false);
            K4();
            rs1 rs1Var = this.e0;
            if (rs1Var != null) {
                rs1Var.setFieldText("");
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
            Fd(true);
        }
    }

    public final void Nc(xa7 xa7Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().I2(xa7.E0(xa7Var.k))) {
            TLRPC.Message message = xa7Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = xa7Var.C2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = xa7Var.v;
                    if (xa7Var.C2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = xa7Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && fna.H <= 2 && !this.O9 && this.P9 <= this.e0.getTop() - nm.M(60.0f)) {
                    this.O9 = true;
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    int i = fna.H + 1;
                    fna.H = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.N9 == null) {
                        tt1 tt1Var = new tt1(this, this.Na, getParentActivity());
                        this.N9 = tt1Var;
                        this.q1.addView(tt1Var, nqh.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.N9.c();
                }
            }
        }
    }

    public final void Nd() {
        z02 z02Var;
        q6 q6Var;
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            if (this.k4 != 1 && !this.z4 && !q8()) {
                z02Var = null;
            } else {
                z02Var = this.C1;
            }
            rs1Var.setSideButtonsForAttach(z02Var);
            boolean q8 = q8();
            if (this.cc != q8) {
                this.cc = q8;
                r7 r7Var = this.n0;
                if ((r7Var != null && r7Var.getVisibility() == 0) || ((q6Var = this.k0) != null && q6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.r0 && !aVar.D()) {
                        if (this.e0.O0() && TextUtils.isEmpty(this.e0.getSlowModeTimer()) && !q8()) {
                            q6 q6Var2 = this.k0;
                            if (q6Var2 != null) {
                                q6Var2.e(0);
                            }
                            r7 r7Var2 = this.n0;
                            if (r7Var2 != null) {
                                r7Var2.setVisibility(8);
                            }
                            us2 us2Var = this.j0;
                            if (us2Var != null) {
                                us2Var.b(true);
                            }
                        } else {
                            q6 q6Var3 = this.k0;
                            if (q6Var3 != null) {
                                q6Var3.e(8);
                            }
                            r7 r7Var3 = this.n0;
                            if (r7Var3 != null) {
                                r7Var3.setVisibility(0);
                            }
                            us2 us2Var2 = this.j0;
                            if (us2Var2 != null) {
                                us2Var2.b(false);
                            }
                        }
                        xr1 xr1Var = this.t1;
                        if (xr1Var != null) {
                            xr1Var.o0 = false;
                        }
                    }
                }
            }
        }
    }

    public final boolean O4() {
        if (!pe2.u0(this.e)) {
            qzc qzcVar = this.f;
            if (!n6f.w(qzcVar) || !qzcVar.bot_forum_sidebar) {
                if (!n6f.w(this.f) && !pe2.a(this.e)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void O5() {
        float f = this.ca;
        bt1 bt1Var = this.H1;
        if (bt1Var != null) {
            bt1Var.setTranslationY(f);
            f += nm.M(35.0f) * this.H1.I;
        }
        ps1 ps1Var = this.I1;
        if (ps1Var != null) {
            ps1Var.setTranslationY(f);
        }
        float e7 = (e7() * nm.M(43.0f)) + f;
        nwe nweVar = this.k2;
        jwe jweVar = jwe.a;
        if (nweVar != null) {
            nweVar.setSideMenuBackgroundMarginTop((e7() * B7(nm.M(7.0f))) + e7);
            float C7 = C7(jweVar);
            float a = qkh.a(this.Pd.e);
            float e72 = e7();
            e7 += qkh.a(Math.min(trh.a(qkh.a(a), 0.0f, 1.0f), trh.a(qkh.a(e72), 0.0f, 1.0f))) * C7;
        }
        a12 a12Var = this.f1;
        if (a12Var != null) {
            a12Var.setTranslationY((e7 - nm.M(5.0f)) - (e7() * C7(jweVar)));
        }
    }

    public final void O6() {
        CharSequence charSequence;
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            charSequence = rs1Var.getFieldText();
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
                    this.A3.addUpdateListener(new bn1(this, (byte) 0));
                    this.A3.addListener(new nq1(this, (byte) 8));
                    this.A3.setStartDelay(this.t3);
                    this.A3.start();
                } else {
                    ValueAnimator valueAnimator = this.A3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.A3 = null;
                    }
                    this.B3 = 0.0f;
                    md();
                }
                this.t3 = (short) 500;
            }
        }
    }

    public final void O8(TLObject tLObject) {
        if (tLObject instanceof pcd) {
            if (!((pcd) tLObject).messages.isEmpty()) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = getMessagesController().n1(this.q6);
                tLMethod.offset_date = this.U7 + 86400;
                tLMethod.limit = 1;
                getConnectionsManager().sendRequest(tLMethod, new wm(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(ki6.M0(2131747761, null));
        }
    }

    public final void O9() {
        this.Ka = null;
        this.E0.setOnInterceptTouchListener(null);
        Ub(this.q1, true);
        sg2.e(this.currentAccount).a.clear();
    }

    public final void Oa(g16 g16Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) g16Var.H;
        he2 he2Var = new he2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new v37(this, g16Var, false, (byte) 13), getResourceProvider());
        he2Var.e(this.q6, b(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(he2Var.f);
        g16Var.J0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final ng2 Ob(xa7 xa7Var) {
        if (xa7Var != null && !xa7Var.a4() && xa7Var.x4() && xa7Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(xa7Var.j1(), this.q6);
            xa7Var.I0 = true;
            if (xa7Var.b4() || (!xa7Var.s4() && !xa7Var.f5())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(xa7Var);
                ud(arrayList, true);
            }
            return new ng2(this, T, xa7Var, (byte) 14);
        }
        return null;
    }

    public final void Oc(boolean z, boolean z2) {
        rs1 rs1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.L2 != null) && this.k4 == 0 && (rs1Var = this.e0) != null && rs1Var.getAudioVideoButtonContainer() != null && this.e0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                ym5 ym5Var = this.L2;
                boolean z3 = false;
                if (ym5Var == null) {
                    int indexOfChild = this.q1.indexOfChild(this.Y);
                    if (indexOfChild != -1) {
                        ym5Var = D4(310.0f, 3, indexOfChild + 1, false);
                        this.L2 = ym5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    ym5Var.f(true);
                    return;
                }
                rs1 rs1Var2 = this.e0;
                if (rs1Var2.W2 && !rs1Var2.V0()) {
                    z3 = true;
                }
                ym5 ym5Var2 = this.L2;
                if (z3) {
                    if (z2) {
                        i = 2131748932;
                    } else {
                        i = 2131748934;
                    }
                    ym5Var2.v(ki6.M0(i, null));
                } else {
                    ym5Var2.v(ki6.M0(2131748933, null));
                }
                this.L2.A(this.e0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void Od(boolean z, boolean z2) {
        boolean z3;
        xa7 xa7Var;
        boolean z4;
        float f;
        emf emfVar;
        if (this.fragmentView != null && !this.N5) {
            int childCount = this.E0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.E0.getChildAt(i);
                    if (childAt instanceof om1) {
                        om1 om1Var = (om1) childAt;
                        xa7 messageObject = om1Var.getMessageObject();
                        if (this.k8 != Integer.MAX_VALUE && messageObject != null && messageObject.j1() == this.k8 && (om1Var instanceof wh2)) {
                            wh2 wh2Var = (wh2) om1Var;
                            if (wh2Var.m0()) {
                                gmf gmfVar = wh2Var.H0;
                                if (!gmfVar.h0 && (gmfVar.e0 == 0 || (emfVar = gmfVar.d0) == null || emfVar.c())) {
                                    gmfVar.n();
                                    emf emfVar2 = gmfVar.d0;
                                    emfVar2.v = 600L;
                                    emfVar2.b = -1L;
                                    emfVar2.c = -1L;
                                    gmfVar.e0 = SystemClock.elapsedRealtime();
                                    gmfVar.f0 = false;
                                    gmfVar.a.invalidate();
                                }
                            }
                        }
                    }
                    if (childAt instanceof od2) {
                        od2 od2Var = (od2) childAt;
                        xa7 messageObject2 = od2Var.getMessageObject();
                        if (this.Q8 != null && ((messageObject2.t4() || xa7.Y4(messageObject2.k)) && !messageObject2.g5() && MediaController.x().H(messageObject2))) {
                            ImageReceiver photoImage = od2Var.getPhotoImage();
                            this.Q8.setTranslationX(od2Var.getX() + photoImage.O0);
                            this.Q8.setTranslationY((this.E0.getY() + ((od2Var.getY() + od2Var.getPaddingTop()) + photoImage.P0)) - this.Q8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q8.getLayoutParams();
                            boolean t4 = messageObject2.t4();
                            us1 us1Var = this.Q8;
                            float f2 = 1.0f;
                            if (t4) {
                                us1Var.setTag(2131296593, null);
                                if (layoutParams.width != nm.g3(p8(), fna.B0) || layoutParams.height != nm.g3(p8(), fna.B0)) {
                                    int g3 = nm.g3(p8(), fna.B0);
                                    layoutParams.height = g3;
                                    layoutParams.width = g3;
                                    this.S8.setResizeMode(0);
                                    this.Q8.setLayoutParams(layoutParams);
                                }
                                float g32 = (nm.g3(p8(), fna.B0) + (nm.x << 1)) / nm.g3(p8(), fna.B0);
                                float g33 = od2Var.getPhotoImage().Q0 / nm.g3(p8(), fna.B0);
                                if (this.Q8.getScaleX() != g33) {
                                    this.Q8.invalidate();
                                    this.fragmentView.invalidate();
                                }
                                this.Q8.setPivotX(0.0f);
                                this.Q8.setPivotY(0.0f);
                                this.Q8.setScaleX(g33);
                                this.Q8.setScaleY(g33);
                                TLRPC.Document I0 = messageObject2.I0();
                                if (I0 != null && messageObject2.W1(wx9.a(I0.id)) != null) {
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
                                us1Var.setClipToOutline(true);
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
            if (z && this.Q8 != null && (xa7Var = MediaController.x().y0) != null && xa7Var.T == 0) {
                if (!z3) {
                    if (this.F3 && xa7.Y4(xa7Var.k)) {
                        MediaController.x().l(true, true, false, false);
                        return;
                    }
                    this.Q8.setTranslationY((-nm.g3(p8(), fna.B0)) - 100);
                    this.fragmentView.invalidate();
                    if (xa7Var.t4() || xa7.Y4(xa7Var.k)) {
                        if (!this.F3 && MediaController.x().L0 == null) {
                            if (z2) {
                                l(xa7Var.j1(), 0, false, 0, true, 0);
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
                if (!xa7Var.t4() && !this.V8) {
                    this.E0.invalidate();
                }
            }
        }
    }

    @Override
    public final boolean P() {
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            if (!rs1Var.G7) {
                d02 d02Var = rs1Var.d2;
                if (d02Var != null && d02Var.isShown()) {
                    return true;
                }
                return false;
            }
            rs1Var.u8 = SystemClock.uptimeMillis();
            rs1Var.v8 = true;
            if (SystemClock.uptimeMillis() - rs1Var.x8 > 500) {
                rs1Var.k3();
            }
            sa9 sa9Var = rs1Var.k1;
            if (sa9Var != null) {
                sa9Var.setAlpha(0.0f);
            }
            tb2 I0 = rs1Var.I0();
            if (I0 != null) {
                I0.setInputBubbleExtraAlpha(1.0f);
            }
            rs1Var.h8 = 1.0f;
            ValueAnimator valueAnimator = rs1Var.i8;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (rs1Var.R7 != null) {
                rs1Var.l3(1000L);
            }
            try {
                rs1Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            rs1Var.invalidate();
            return true;
        }
        return false;
    }

    public final ArrayList P4(ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        ArrayList arrayList2 = this.K4;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xa7 xa7Var = (xa7) arrayList.get(i2);
            if (i2 <= 0 || xa7Var.h1() == 0 || xa7Var.h1() != ((xa7) arrayList.get(i2 - 1)).h1()) {
                while (i < arrayList2.size() && (((xa7) arrayList2.get(i)).k.date < xa7Var.k.date || (i > 0 && ((xa7) arrayList2.get(i)).h1() != 0 && ((xa7) arrayList2.get(i)).h1() == ((xa7) arrayList2.get(i - 1)).h1()))) {
                    arrayList3.add((xa7) arrayList2.get(i));
                    i++;
                }
            }
            arrayList3.add(xa7Var);
        }
        if (z) {
            while (i < arrayList2.size()) {
                arrayList3.add((xa7) arrayList2.get(i));
                i++;
            }
        }
        arrayList2.subList(0, i).clear();
        return arrayList3;
    }

    public final void P5() {
        ArrayList arrayList;
        hfc hfcVar;
        int i;
        xa7 xa7Var;
        vfc vfcVar;
        int indexOf;
        SparseArray sparseArray = this.S6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            xo6 xo6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.R6;
                if (i3 >= size) {
                    break;
                }
                xa7 xa7Var2 = (xa7) sparseArray.valueAt(i3);
                if (xa7Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(xa7Var2.k.action instanceof pdc) && (hfcVar = xa7Var2.C.k.fwd_from) != null && xa7.G1(hfcVar.saved_from_peer) == this.q6 && (i = xa7Var2.C.k.fwd_from.channel_post) != 0 && (xa7Var = (xa7) this.L6[i2].get(i)) != null && (vfcVar = xa7Var.k.replies) != null) {
                        vfcVar.replies++;
                        xa7Var.k1 = true;
                        TLRPC.Message message = xa7Var2.k;
                        cic cicVar = message.from_id;
                        if (cicVar == null) {
                            cicVar = message.peer_id;
                        }
                        int size2 = vfcVar.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (xa7.G1(xa7Var.k.replies.recent_repliers.get(i4)) == xa7.G1(cicVar)) {
                                xa7Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        xa7Var.k.replies.recent_repliers.add(i2, cicVar);
                        if (!xa7Var2.a4()) {
                            xa7Var.k.replies.max_id = xa7Var2.j1();
                        }
                        xl7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int j1 = xa7Var.j1();
                        vfc vfcVar2 = xa7Var.k.replies;
                        messagesStorage.a.b(new rj7(messagesStorage, j1, j, 1, vfcVar2.recent_repliers, vfcVar2.max_id));
                        if (xa7Var.K2()) {
                            ra7 ra7Var = (ra7) this.U6.f(xa7Var.h1());
                            if (ra7Var != null) {
                                ArrayList arrayList4 = ra7Var.d;
                                if (xo6Var == null) {
                                    xo6Var = new xo6();
                                }
                                xo6Var.k(ra7Var.a, ra7Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((xa7) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.H0 != null && (indexOf = arrayList.indexOf(xa7Var)) >= 0) {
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
                if (xo6Var != null) {
                    int m = xo6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        ra7 ra7Var2 = (ra7) xo6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((xa7) h50.g(1, ra7Var2.d));
                        if (indexOf2 >= 0) {
                            ku1 ku1Var = this.H0;
                            if (!ku1Var.R) {
                                ku1Var.m(indexOf2 + ku1Var.N, ra7Var2.d.size());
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
        tub tubVar = this.e;
        if (tubVar != null && this.y8 != null && !pe2.r0(tubVar) && !this.e.creator) {
            vub vubVar = this.y8;
            long j = vubVar.inviterId;
            if (j != 0) {
                this.r = j;
                return;
            }
            lwb lwbVar = vubVar.participants;
            if (lwbVar != null) {
                TLRPC.ChatParticipant chatParticipant = lwbVar.self_participant;
                if (chatParticipant != null) {
                    this.r = chatParticipant.inviter_id;
                    return;
                }
                long e = getUserConfig().e();
                int size = this.y8.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant2 = this.y8.participants.participants.get(i);
                    if (chatParticipant2.user_id == e) {
                        this.r = chatParticipant2.inviter_id;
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
            ym5 ym5Var = this.F2;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            ym5 ym5Var2 = this.z2;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
            }
            ym5 ym5Var3 = this.B2;
            if (ym5Var3 != null) {
                ym5Var3.f(true);
            }
        }
        ym5 ym5Var4 = this.E2;
        if (ym5Var4 != null) {
            ym5Var4.f(true);
        }
        ym5 ym5Var5 = this.D2;
        if (ym5Var5 != null) {
            ym5Var5.f(true);
        }
        ym5 ym5Var6 = this.M2;
        if (ym5Var6 != null) {
            ym5Var6.f(true);
        }
        ym5 ym5Var7 = this.N2;
        if (ym5Var7 != null) {
            ym5Var7.f(true);
        }
        ym5 ym5Var8 = this.G2;
        if (ym5Var8 != null) {
            ym5Var8.f(true);
        }
        ym5 ym5Var9 = this.H2;
        if (ym5Var9 != null) {
            ym5Var9.f(true);
        }
        zjf zjfVar = this.O2;
        if (zjfVar != null) {
            zjfVar.f(true);
        }
        ym5 ym5Var10 = this.c1;
        if (ym5Var10 != null) {
            ym5Var10.f(true);
        }
        ym5 ym5Var11 = this.e1;
        if (ym5Var11 != null) {
            ym5Var11.f(true);
        }
        ym5 ym5Var12 = this.d1;
        if (ym5Var12 != null) {
            ym5Var12.f(true);
        }
    }

    public final fe2 P8(Context context) {
        he2 he2Var = new he2(context, this.currentAccount, this.n0.getPopupLayout().getSwipeBack(), false, new zr1(this), getResourceProvider());
        this.B1 = he2Var;
        he2Var.e(this.q6, b(), null);
        return this.B1.f;
    }

    public final void P9() {
        vub vubVar = this.y8;
        if (vubVar != null && !this.N5) {
            tub tubVar = this.e;
            if (tubVar.creator && tubVar.megagroup && !tubVar.gigagroup && vubVar.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).c4;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = y21.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    qm1 qm1Var = new qm1(this, (byte) 13);
                    qm1 qm1Var2 = new qm1(this, (byte) 14);
                    Pattern pattern = qk.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String z2 = nm.z2(null, 2131624054);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new hk((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(mob.e(nm.M(320.0f), nm.M(127.17949f), z2)));
                    frameLayout.addView(view, nqh.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.Z = frameLayout;
                    zeVar.P0 = 0.3974359f;
                    zeVar.V = ki6.M0(2131749223, null);
                    zeVar.X = nm.X2(ki6.M0(2131749224, null));
                    alertDialog$Builder.j(ki6.M0(2131749225, null), qm1Var);
                    alertDialog$Builder.g(ki6.M0(2131752532, null), qm1Var2);
                    showDialog(zeVar);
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
                showDialog(new tq2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new yv1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.t1.e(true, false);
                return;
            }
            e n0 = kt0.n0(this.currentAccount, j);
            if (n0 != null) {
                presentFragment(n0);
                return;
            }
            Bundle k = ss6.k(j, "user_id");
            if (this.h != null && j == this.f.id) {
                k.putLong("dialog_id", this.q6);
            }
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            qzc qzcVar = this.f;
            if (qzcVar != null && qzcVar.id == j) {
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

    public final qn1 Pb(xa7 xa7Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (xa7Var != null && !xa7Var.a4() && xa7Var.x4()) {
            TLRPC.Message message = xa7Var.k;
            if (message.destroyTime == 0 && (i = message.ttl) > 0) {
                if (z) {
                    if (i != Integer.MAX_VALUE) {
                        z2 = true;
                        i2 = i;
                    } else {
                        i2 = 0;
                        z2 = false;
                    }
                    message.destroyTime = getConnectionsManager().getCurrentTime() + i2;
                    if (this.h != null) {
                        getMessagesController().C3(this.q6, i2, xa7Var.k.random_id);
                        return null;
                    }
                    getMessagesController().D3(this.q6, xa7Var.j1(), null, i2, 0L, z2);
                    return null;
                }
                return new qn1(this, xa7Var, (byte) 7);
            }
        }
        return null;
    }

    public final boolean Pc(xa7 xa7Var) {
        if (this.k4 == 0 && xa7Var != null && xa7Var.o5()) {
            return true;
        }
        return false;
    }

    public final void Pd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.Pd(boolean):void");
    }

    @Override
    public final boolean Q() {
        return this.H8;
    }

    public final int Q4(int i) {
        xa7 messageObject;
        int i2;
        int height = this.E0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View b1 = this.E0.b1(i);
            if (b1 == null) {
                break;
            }
            if (b1 instanceof od2) {
                od2 od2Var = (od2) b1;
                messageObject = od2Var.getMessageObject();
                i2 = od2Var.getAdditionalPaddingHeight();
            } else if (b1 instanceof om1) {
                messageObject = ((om1) b1).getMessageObject();
                i2 = 0;
            } else {
                continue;
                i++;
            }
            if (messageObject != null) {
                long h1 = messageObject.h1();
                boolean a4 = messageObject.a4();
                if (j != 0 && j != h1) {
                    break;
                }
                height = Math.min(height, b1.getTop());
                i3 = Math.max(i3, b1.getBottom() - i2);
                if (!a4) {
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
            fs1 fs1Var = this.G0;
            if (fs1Var != null) {
                fs1Var.G = true;
            }
        }
        this.R6.clear();
        this.O6.clear();
        this.P6.clear();
        this.E6.clear();
        this.U6.b();
        this.K4.clear();
        this.C4 = false;
        ku1 ku1Var = this.H0;
        if (ku1Var != null) {
            if (ku1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            Hc(z2);
        }
        cs1 cs1Var = this.E0;
        if (cs1Var != null) {
            cs1Var.setEmptyView(null);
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
        ku1 ku1Var2 = this.H0;
        if (ku1Var2 != null && !ku1Var2.R) {
            ku1Var2.J(false);
        }
    }

    public final void Q6(defpackage.xa7 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.Q6(xa7, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void Q7() {
        ValueAnimator valueAnimator = this.kc;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        om1 om1Var = this.s3;
        if (om1Var != null && om1Var.getTag() != null) {
            this.s3.setTag(null);
            om1 om1Var2 = this.s3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new xm1(this, om1Var2, (byte) 1));
            ofFloat.addListener(new u5(this, om1Var2, (byte) 8));
            ofFloat.setDuration(150L);
            this.kc = ofFloat;
            ofFloat.start();
        }
    }

    public final void Q8() {
        if (gj7.w1(this.currentAccount).t2(this.q6, b(), null)) {
            Rd(true);
            nm.i3(new m00(this, (byte) 13), 150L);
            this.n0.U(null, null);
            if (getParentActivity() != null) {
                u41.z(this, 4, 0, this.Na).j();
                return;
            }
            return;
        }
        View view = this.x1.j;
        if (view instanceof a8) {
            ((a8) view).b();
        }
    }

    public final void Q9(s0c s0cVar, xa7 xa7Var, String str, long j) {
        Dc(s0cVar, xa7Var, str, false, j);
        SharedPreferences.Editor edit = gj7.w1(this.currentAccount).c4.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Qa(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = vfa.q(1, str);
            PhotoViewer.s0().U1(null, this, this.Na);
            ArrayList arrayList = new ArrayList();
            uu6 uu6Var = new uu6(0, str, 0, true, 0, 0);
            uu6Var.a = charSequence;
            arrayList.add(uu6Var);
            if (PhotoViewer.s0().W0()) {
                PhotoViewer.s0().A(false, false);
            }
            PhotoViewer.s0().p1(arrayList, 0, 0, false, new vt1(this, q, arrayList), this);
            return;
        }
        N6(charSequence, null);
        j5 accountInstance = getAccountInstance();
        long j = this.q6;
        xa7 xa7Var = this.K5;
        xa7 xa7Var2 = this.q4;
        vfa.a0(0, 0, j, 0L, 0L, t7(), accountInstance, this.I5, xa7Var, xa7Var2, this.M5, this.D5, h7(), null, null, str, null, null, null, null, true, false, false);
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
                    tg4.g(e, true);
                }
            }
            if (!y21.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String V0 = nm.V0(uri);
                if (V0 == null) {
                    String uri3 = uri.toString();
                    String o = MediaController.o(-1L, uri, "file");
                    if (o == null) {
                        jc();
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
        vfa.U(i, this.q6, 0L, 0L, 0L, getAccountInstance(), this.I5, null, this.K5, this.q4, this.M5, null, null, h7(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        M7(false);
    }

    public final void Qc(float f) {
        View view = this.E9;
        if (view instanceof od2) {
            ((od2) view).setSlidingOffset(f);
        } else if (view instanceof wh2) {
            ((wh2) view).setWalletSlidingOffset(f);
        }
    }

    public final void Qd() {
        Rd(false);
    }

    public final float R4(boolean z) {
        float f;
        float f2;
        float f3;
        rs1 rs1Var = this.e0;
        float f4 = 0.0f;
        if (rs1Var != null) {
            if (z) {
                f = rs1Var.k9;
            } else {
                f = rs1Var.j9;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, nm.M(44.0f));
        float M = nm.M(44.0f);
        fo0 fo0Var = this.Nd;
        iii iiiVar = this.Sd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(iiiVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(iiiVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (fo0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) iiiVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = fo0Var.e;
            f3 = f5;
        }
        if (!this.yb && !isInPreviewMode()) {
            return nm.V1(Math.max(nm.V1(M, max, f3) * f2, nm.M(44.0f)), -nm.M(7.0f), f4);
        }
        return nm.V1(M, max, f3) * f2;
    }

    public final void R5(boolean z, eid eidVar) {
        qzc qzcVar;
        boolean z2;
        int i;
        ArrayList arrayList = this.K4;
        int[] iArr = this.X6;
        xo6 xo6Var = this.U6;
        SparseArray sparseArray = this.P6;
        SparseArray[] sparseArrayArr = this.L6;
        ArrayList arrayList2 = this.R6;
        HashMap hashMap = this.O6;
        int[] iArr2 = this.W6;
        char c = 0;
        if (z) {
            if (y21.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.e7);
                sb.append(" minMessage=");
                sb.append(iArr2[0]);
                sb.append(" topMessage=");
                h50.q(eidVar.dialog.top_message, sb);
            }
            yxb yxbVar = eidVar.dialog;
            int i2 = yxbVar.top_message;
            int i3 = iArr2[0];
            if (i2 > i3) {
                this.c8 = Math.max(i3 + 1, yxbVar.read_inbox_max_id);
            }
            this.b7[0] = false;
            this.c7 = false;
            ku1 ku1Var = this.H0;
            if (ku1Var != null && ku1Var.J < 0) {
                ku1Var.i(0);
            }
            if (this.k4 == 0 && this.h == null) {
                ArrayList arrayList3 = new ArrayList();
                int i4 = 0;
                while (true) {
                    if (i4 < arrayList2.size()) {
                        xa7 xa7Var = (xa7) arrayList2.get(i4);
                        if (!xa7Var.l0 && xa7Var.j1() != 0) {
                            if (xa7Var.j1() > 0) {
                                i = xa7Var.k.date;
                                break;
                            } else if (!xa7.s3(xa7Var.j1())) {
                                arrayList3.add(0, xa7Var);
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
                        xa7 xa7Var2 = (xa7) arrayList3.get(i5);
                        int indexOf = arrayList2.indexOf(xa7Var2);
                        arrayList2.remove(indexOf);
                        SparseArray sparseArray2 = sparseArrayArr[c];
                        char c2 = c;
                        int j1 = xa7Var2.j1();
                        int[] iArr3 = iArr;
                        String str = xa7Var2.W;
                        sparseArray2.remove(j1);
                        this.P4.remove(xa7Var2);
                        ArrayList arrayList4 = (ArrayList) hashMap.get(str);
                        if (arrayList4 != null) {
                            arrayList4.remove(xa7Var2);
                            if (arrayList4.isEmpty()) {
                                hashMap.remove(str);
                                sparseArray.remove(xa7Var2.X);
                                if (indexOf < arrayList2.size() && ((xa7) arrayList2.get(indexOf)).l0) {
                                    arrayList2.remove(indexOf);
                                }
                            }
                        }
                        if (xa7Var2.h1() != 0) {
                            xo6Var.l(xa7Var2.h1());
                        }
                        i5++;
                        c = c2;
                        iArr = iArr3;
                    }
                    boolean z3 = c;
                    iArr[z3 ? 1 : 0] = i;
                    arrayList.addAll(arrayList3);
                    ku1 ku1Var2 = this.H0;
                    if (ku1Var2 != null) {
                        ku1Var2.J(z3);
                    }
                }
            }
            yxb yxbVar2 = eidVar.dialog;
            int i6 = yxbVar2.unread_count;
            this.G6 = i6;
            this.I6 = yxbVar2.unread_mentions_count;
            if (this.H6 != i6) {
                z02 z02Var = this.C1;
                if (z02Var != null) {
                    z02Var.c(1, i6, this.k6);
                }
                this.H6 = this.G6;
                wd();
            }
            int i7 = this.I6;
            int i8 = eidVar.dialog.unread_mentions_count;
            if (i7 != i8) {
                this.I6 = i8;
                z2 = false;
                if (i8 <= 0) {
                    this.I6 = 0;
                    this.J6 = true;
                    Bc(false);
                } else {
                    z02 z02Var2 = this.C1;
                    if (z02Var2 != null) {
                        z02Var2.c(2, i8, true);
                    }
                    Bc(true);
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
        xo6Var.b();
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
        zd(0, true);
        if (this.K8 != null) {
            this.K8 = null;
            rs1 rs1Var = this.e0;
            if (rs1Var != null) {
                rs1Var.Q1(null, true, false);
            }
        }
        if (this.V != null) {
            Hc(false);
            b6(false);
            this.E0.setEmptyView(this.j1);
        }
        ku1 ku1Var3 = this.H0;
        if (ku1Var3 != null) {
            ku1Var3.J(false);
        }
        if (this.h == null && (qzcVar = this.f) != null && qzcVar.bot && this.D8 == null) {
            this.D8 = "";
            fd(false);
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
            xa7 xa7Var = (xa7) arrayList3.get(i12);
            Integer num = xa7Var.f3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = xa7Var.D;
                if (i16 == 0) {
                    int m6 = xa7Var.m6();
                    if ((xa7.s1(xa7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (xa7.s1(xa7Var.k).webpage instanceof k2d)) {
                        i11 = nm.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = m6 + i11;
                    if (xa7Var.q4()) {
                        i10 = nm.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = nm.b1(z);
                    } else if (i16 == 2) {
                        i10 = nm.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = nm.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = nm.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = nm.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = nm.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = nm.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = nm.u;
                                } else if (i16 == 19) {
                                    i6 = nm.M(30.0f) + xa7Var.m6();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (nm.S1()) {
                                        min = nm.S0() * 0.7f;
                                    } else {
                                        Point point = nm.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = nm.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > nm.b1(z2)) {
                                        i17 = nm.b1(z2);
                                    }
                                    if (M2 > nm.b1(z2)) {
                                        M2 = nm.b1(z2);
                                    }
                                    ArrayList arrayList8 = xa7Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) xa7Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = nm.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < nm.M(120.0f)) {
                                                M2 = nm.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = nm.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = nm.q;
                                    float f2 = point2.y * 0.4f;
                                    if (nm.S1()) {
                                        i7 = nm.S0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document I0 = xa7Var.I0();
                                    if (I0 != null) {
                                        int size = I0.attributes.size();
                                        f = f3;
                                        int i19 = 0;
                                        while (true) {
                                            i5 = i14;
                                            if (i19 >= size) {
                                                break;
                                            }
                                            TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i19);
                                            int i20 = i19;
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                i9 = documentAttribute.w;
                                                i8 = documentAttribute.h;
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
                                        i9 = nm.M(100.0f) + i8;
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
                                    i6 = nm.M(14.0f) + i8;
                                    xa7Var.f3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = nm.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = nm.M(30.0f);
                        }
                        i6 = M;
                        xa7Var.f3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                xa7Var.f3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (xa7Var.D4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (xa7Var.L2()) {
                if (!hashSet.contains(Long.valueOf(xa7Var.h1()))) {
                    hashSet.add(Long.valueOf(xa7Var.h1()));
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
            xa7 xa7Var2 = (xa7) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (xa7Var2.L2()) {
                if (!hashSet.contains(Long.valueOf(xa7Var2.h1()))) {
                    hashSet.add(Long.valueOf(xa7Var2.h1()));
                }
                if (xa7Var2.D4() && !xa7Var2.L2() && xa7Var2 != this.i8) {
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
                        if (Math.abs(i24 - indexOf) > this.Tc + 1 && Math.abs(i25 - i3) > this.Tc + 1 && Math.abs(i26 - (i15 + i30)) > nm.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Tc + 1 && Math.abs(i28 - i3) > this.Tc + 1 && Math.abs(i27 - i15) > nm.q.y)) {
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
            if (xa7Var2.D4()) {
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
            xa7 xa7Var3 = (xa7) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!xa7Var3.L2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(xa7Var3.h1()))) {
                hashSet.add(Long.valueOf(xa7Var3.h1()));
                i32++;
            }
            if (!xa7Var3.D4() && !xa7Var3.L2() && xa7Var3 != this.i8) {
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
                    if (Math.abs(i39 - i34) >= this.Tc + 1 && Math.abs(i40 - i32) >= this.Tc + 1 && Math.abs(i41 - (intValue3 + i33)) > nm.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Tc + 1 && Math.abs(i38 - i32) >= this.Tc + 1 && Math.abs(i37 - i33) > nm.q.y)) {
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
        ot1 ot1Var;
        ot1 ot1Var2 = this.Q2;
        if (ot1Var2 == null || ot1Var2.getTag() != null) {
            return false;
        }
        a12 a12Var = this.f1;
        if (a12Var != null && (ot1Var = this.Q2) != null) {
            a12Var.j(ot1Var, false, z);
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

    public final void Rb(xa7 xa7Var, od2 od2Var, int i, boolean z) {
        boolean z2;
        ra7 D7 = D7(xa7Var);
        boolean z3 = false;
        if (D7 != null) {
            ArrayList arrayList = D7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.t6[i].indexOfKey(((xa7) arrayList.get(i2)).j1()) < 0) {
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
        od2Var.setDrawSelectionBackground(z2);
        if (D7 == null) {
            z3 = true;
        }
        od2Var.B3(true, z3, z);
    }

    public final void Rc(xa7 xa7Var) {
        Sc(xa7Var, false);
    }

    public final void Rd(boolean z) {
        Drawable mutate;
        Drawable drawable;
        p7 p7Var;
        wv1 wv1Var;
        if (this.t1 != null) {
            int i = this.k4;
            if (i == 0 || i == 8) {
                boolean t2 = getMessagesController().t2(this.q6, b(), null);
                if (z) {
                    t2 = !t2;
                }
                this.V0 = null;
                if (!pe2.e0(this.currentAccount, this.e) && !pe2.f0(this.currentAccount, this.f)) {
                    if (!n6f.B(this.f) && ((!u8() || this.B4) && t2)) {
                        if (fna.B0 && (wv1Var = this.Na) != null && wv1Var.a()) {
                            mutate = getParentActivity().getResources().getDrawable(2131231635).mutate();
                            mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(aje.v8), PorterDuff.Mode.SRC_IN));
                        } else {
                            mutate = getThemedDrawable("drawableMuteIcon");
                        }
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231955).mutate();
                    int i2 = aje.B6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.V0 = mutate;
                    this.S0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    tub tubVar = this.e;
                    if (tubVar != null) {
                        drawable = this.t1.c(fj3.c(tubVar));
                    } else {
                        qzc qzcVar = this.f;
                        if (qzcVar != null && !n6f.D(qzcVar)) {
                            drawable = this.t1.c(fj3.c(this.f));
                        } else {
                            drawable = null;
                        }
                    }
                }
                this.t1.j(drawable, mutate);
                if (!z && (p7Var = this.x1) != null) {
                    byte b = p7Var.m;
                    if (t2) {
                        if (b != 8) {
                            p7Var.m = (byte) 8;
                            View view = p7Var.j;
                            if (view instanceof a8) {
                                ((a8) view).getRightIcon().setVisibility(p7Var.m);
                            }
                        }
                        this.x1.d(ki6.M0(2131743298, null));
                        this.x1.b(2131232271);
                    } else {
                        if (b != 0) {
                            p7Var.m = (byte) 0;
                            View view2 = p7Var.j;
                            if (view2 instanceof a8) {
                                ((a8) view2).getRightIcon().setVisibility(p7Var.m);
                            }
                        }
                        boolean u2 = getMessagesController().u2(this.q6, b());
                        p7 p7Var2 = this.x1;
                        if (u2) {
                            p7Var2.d(ki6.M0(2131747948, null));
                            this.x1.b(2131232427);
                        } else {
                            p7Var2.d(ki6.M0(2131747948, null));
                            this.x1.b(2131232381);
                        }
                    }
                }
                he2 he2Var = this.B1;
                if (he2Var != null) {
                    he2Var.e(this.q6, b(), null);
                }
            }
        }
    }

    @Override
    public final long S() {
        return this.i7;
    }

    public final boolean S4(xa7 xa7Var) {
        if (!i8()) {
            TLRPC.Message message = xa7Var.k;
            if ((message == null || !message.noforwards) && !xa7Var.s4() && !xa7Var.f5()) {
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
        zd(0, true);
        Zd(z);
        Md();
    }

    public final void S7() {
        it1 it1Var = this.fc;
        if (it1Var == null) {
            return;
        }
        this.fc = null;
        it1Var.b();
        if (it1Var.getReactionsWindow() != null && it1Var.getReactionsWindow().a != null) {
            it1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        it1Var.animate().alpha(0.01f).translationY(-nm.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new nj1(this, it1Var, (byte) 20)).setDuration(180L).start();
    }

    public final void S8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        vfa.B(this.currentAccount).t0(tL_document, str, this.q6, this.K5, this.q4, null, this.I5, null, z, i, 0, false, obj, h7(), 0L, t7(), this.D5);
    }

    public final void S9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.q6;
        wv1 wv1Var = this.Na;
        int i4 = sb2.M;
        dz0 dz0Var = new dz0(1, (wie) wv1Var, (Context) parentActivity, false);
        dz0Var.F(aje.b5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624096, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = nm.M(80.0f);
        int i5 = aje.xi;
        ShapeDrawable I = aje.I(M, aje.u0(i5, wv1Var));
        yje M2 = cke.M(i5);
        imageView.setBackground(I);
        cke.j(imageView, I, M2, null, wv1Var);
        linearLayout.addView((View) imageView, nqh.t(80, 80, 1, 0, 16, 0, 16));
        boolean T3 = gj7.w1(i3).T3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        int i6 = aje.d5;
        cke.X(textView, i6, wv1Var);
        textView.setTextSize(1, 20.0f);
        if (T3) {
            i = 2131746602;
        } else {
            i = 2131746603;
        }
        textView.setText(ki6.M0(i, null));
        linearLayout.addView(textView, nqh.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        cke.X(textView2, i6, wv1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = n6f.k(gj7.w1(i3).b2(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (T3) {
            i2 = 2131746600;
        } else {
            i2 = 2131746601;
        }
        g59.q(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, nqh.t(-1, -2, 1, 12, 9, 12, 19));
        if (!T3) {
            ct8 ct8Var = new ct8(wv1Var, parentActivity, true);
            ct8Var.setOnClickListener(new ki(dz0Var, (byte) 4));
            ct8Var.c(ki6.M0(2131746604, null), false, false);
            linearLayout.addView(ct8Var, nqh.t(-1, 48, 1, 0, 0, 0, 4));
        }
        dz0Var.Q = linearLayout;
        dz0Var.show();
    }

    public final void Sa(long j, boolean z) {
        if (this.k2 != null && n6f.w(this.f)) {
            this.k2.setAllTopicsHidden(true);
        }
        this.j6.put(j, 1);
        o6();
        UndoView undoView = this.R3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.q6, 0, new gp1(this, j, z), new vp0(this, j, (byte) 2));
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
        ws1 ws1Var = this.I0;
        if (z) {
            h63 h63Var = h63.h;
            ws1Var.R = (short) 320;
            ws1Var.S = h63Var;
            ws1Var.T = 12.0f;
            ws1Var.setRollChangedWords(!"add_chats".equals(str));
            ws1 ws1Var2 = this.I0;
            if ("add_chats".equals(this.Hb)) {
                f = 0.6f;
            } else {
                f = 1.0f;
            }
            ws1Var2.setReplaceOutEnd(f);
            this.I0.a(spannableStringBuilder, true);
            this.I0.setRollChangedWords(false);
            return;
        }
        ws1Var.setText(spannableStringBuilder);
    }

    public final void Sc(xa7 xa7Var, boolean z) {
        ylc ylcVar;
        if (xa7Var != null && getParentActivity() != null) {
            rf2 rf2Var = this.Ha;
            if (rf2Var != null && rf2Var.d()) {
                this.Ha.setHiddenByScroll(true);
            }
            if (this.o0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.r0) {
                    aVar.t(true);
                    this.e0.V1();
                }
            }
            TLRPC.Message message = xa7Var.k;
            if (message != null && (ylcVar = message.rich_message) != null) {
                xo9 xo9Var = new xo9(ylcVar);
                xo9Var.N = this;
                xo9Var.r = xa7Var;
                presentFragment(xo9Var);
                return;
            }
            this.b2.getAdapter().j0 = false;
            this.e0.setVisibility(0);
            pc(true, null, xa7Var, null, null, true, 0, null, false, 0L, null, true);
            fd(false);
            if (!z) {
                g5();
            } else {
                this.D5 = hd7.b(xa7Var.k.suggested_post);
            }
            this.e0.M1(false, false, true);
            zd(0, true);
            Zd(false);
            if (!z && !xa7Var.r1 && !xa7.n4(xa7Var.k) && this.k4 != 9) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = getMessagesController().n1(this.q6);
                tLMethod.id = xa7Var.j1();
                this.L5 = getConnectionsManager().sendRequest(tLMethod, new ho1(this, (byte) 1));
                return;
            }
            rs1 rs1Var = this.e0;
            cy1 cy1Var = rs1Var.x2;
            if (cy1Var != null) {
                cy1Var.setEnabled(true);
                rs1Var.x2.h(false);
            }
        }
    }

    public final void Sd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.Sd(boolean):void");
    }

    public final boolean T4() {
        if (!l8() && !getMessagesController().F2(a())) {
            if ((!getMessagesController().z2(a()) || this.B4) && getMessagesController().Q1(a()) <= 0 && this.h == null) {
                vs1 vs1Var = this.h1;
                if (vs1Var == null || vs1Var.getVisibility() != 0) {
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
        m8 m8Var = this.p9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.rd;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.rd.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.rd = ofFloat;
            ofFloat.addUpdateListener(new bn1(this, (byte) 4));
            this.rd.setDuration(150L);
            this.rd.start();
        }
    }

    public final xa7 T6(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.K4;
            if (i2 < arrayList.size()) {
                if (((xa7) arrayList.get(i2)).j1() == i) {
                    return (xa7) arrayList.get(i2);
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
            undoView.d(0, true);
        }
        n41 n41Var = this.T3;
        if (n41Var != null) {
            n41Var.c(0L, false);
        }
        nt1 nt1Var = this.S3;
        if (nt1Var != null) {
            nt1Var.d(0, true);
        }
    }

    public final void T8(int i, View view) {
        nn nnVar;
        qzc qzcVar;
        char c;
        us1 us1Var;
        us1 us1Var2;
        if (i != 0) {
            x77 adapter = this.b2.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.b2.getAdapter().J(i2);
            int i3 = this.b2.getAdapter().b0;
            int i4 = this.b2.getAdapter().c0;
            if (this.b2.getAdapter().J != null && i2 == 1) {
                this.e0.E1(i3, i4, this.b2.getAdapter().J + "@" + pe2.K(this.e, false) + " ", false);
            } else if (this.b2.getAdapter().J != null && i2 == 0) {
                this.e0.E1(i3, i4, h50.k(new StringBuilder(), this.b2.getAdapter().J, " "), false);
            } else if (J instanceof p99) {
                if (!getUserConfig().p()) {
                    showDialog(new lt8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                p99 p99Var = (p99) J;
                qk.X(this.currentAccount, this.q6, Math.max(1, p99Var.a()), new x0(this, p99Var, (byte) 20));
            } else {
                sa7 sa7Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.k4 != 0 || !x5(view)) {
                        if (view instanceof uab) {
                            sa7Var = ((uab) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        qk.X(this.currentAccount, a(), 1, new yv0(this, tL_document, xa7.V(tL_document), this.b2.getAdapter().L(i2), sa7Var, (byte) 4));
                    }
                } else if (J instanceof tub) {
                    tub tubVar = (tub) J;
                    if (this.G3 && (us1Var2 = this.k3) != null && us1Var2.getVisibility() == 0) {
                        Gb(tubVar, null);
                        return;
                    }
                    String K = pe2.K(tubVar, false);
                    if (K != null) {
                        this.e0.E1(i3, i4, ss6.o("@", K, " "), false);
                    }
                } else if (J instanceof qzc) {
                    qzc qzcVar2 = (qzc) J;
                    if (this.G3 && (us1Var = this.k3) != null && us1Var.getVisibility() == 0) {
                        Gb(null, qzcVar2);
                    } else if (n6f.p(qzcVar2) != null) {
                        this.e0.E1(i3, i4, "@" + n6f.p(qzcVar2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(rh4.q(n6f.k(qzcVar2, false), " "));
                        spannableString.setSpan(new k3f(String.valueOf(qzcVar2.id), 3, null), 0, spannableString.length(), 33);
                        this.e0.E1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof u77) {
                    if (this.b2.getAdapter().N != null && this.k4 != 1) {
                        u77 u77Var = (u77) J;
                        tfa c2 = tfa.c(u77Var.a, this.q6, this.K5, this.q4, null, false, null, null, null, true, 0, 0, null, false);
                        c2.K = h7();
                        c2.Z = u77Var.b;
                        c2.T = t7();
                        c2.V = this.D5;
                        getSendMessagesHelper().q0(c2);
                        this.e0.setFieldText("");
                        M7(false);
                    }
                } else if (J instanceof String) {
                    if (this.b2.getAdapter().N != null) {
                        if (this.k4 == 1) {
                            qk.I(getParentActivity(), this.q6, new y11(this, (String) J, (byte) 12), this.Na);
                            return;
                        } else if (!x5(view)) {
                            qk.X(this.currentAccount, this.q6, 1, new x0(this, (String) J, (byte) 21));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.e0.E1(i3, i4, J + " ", false);
                } else if (J instanceof frb) {
                    if (this.e0.getFieldText() != null) {
                        if (this.k4 == 1 || !x5(view)) {
                            frb frbVar = (frb) J;
                            if (this.h != null) {
                                if ((frbVar.send_message instanceof uqb) && "game".equals(frbVar.type)) {
                                    c = 1;
                                } else if (frbVar.send_message instanceof zqb) {
                                    c = 2;
                                } else {
                                    c = 0;
                                }
                                if (c != 0) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                                    String M0 = ki6.M0(2131745152, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.V = M0;
                                    if (c == 1) {
                                        zeVar.X = ki6.M0(2131750355, null);
                                    } else {
                                        zeVar.X = ki6.M0(2131748745, null);
                                    }
                                    alertDialog$Builder.g(ki6.M0(2131747396, null), null);
                                    showDialog(zeVar);
                                    return;
                                }
                            }
                            if ((frbVar.type.equals("photo") && (frbVar.photo != null || frbVar.content != null)) || ((frbVar.type.equals("gif") && (frbVar.document != null || frbVar.content != null)) || (frbVar.type.equals("video") && frbVar.document != null))) {
                                ArrayList arrayList = new ArrayList(this.b2.getAdapter().V);
                                this.rb = arrayList;
                                PhotoViewer.s0().U1(null, this, this.Na);
                                PhotoViewer.s0().p1(arrayList, this.b2.getAdapter().M(i2), 3, false, this.sb, this);
                                return;
                            }
                            qk.X(this.currentAccount, a(), 1, new x0(this, frbVar, (byte) 22));
                        }
                    }
                } else if (J instanceof o1c) {
                    nj1 nj1Var = new nj1(this, (o1c) J, (byte) 7);
                    if (this.nc) {
                        nj1Var.run();
                    } else {
                        wa7.U(getParentActivity(), new x0(this, nj1Var, (byte) 25), null);
                    }
                } else if (J instanceof n1c) {
                    n1c n1cVar = (n1c) J;
                    js1 js1Var = this.b2;
                    if (js1Var != null && (qzcVar = js1Var.getAdapter().A0) != null) {
                        this.e0.setFieldText("");
                        long j = this.q6;
                        if (j == qzcVar.id) {
                            this.E8 = j;
                            getMessagesController().T4(this.f, n1cVar.start_param);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", qzcVar.id);
                        bundle.putString("inline_query", n1cVar.start_param);
                        bundle.putLong("inline_return", this.q6);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new yv1(bundle));
                        }
                    }
                } else if (J instanceof oy6) {
                    String str = ((oy6) J).a;
                    rs1 rs1Var = this.e0;
                    rs1Var.c0();
                    rs1Var.Y0.d(str);
                    if (str != null) {
                        try {
                        } catch (Exception unused) {
                            this.e0.E1(i3, i4, str, true);
                        }
                        if (str.startsWith("animated_")) {
                            try {
                                fontMetricsInt = this.e0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                tg4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = cn.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(xa7.V(e2));
                            if (e2 != null) {
                                nnVar = new nn(e2, fontMetricsInt);
                            } else {
                                nnVar = new nn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(nnVar, 0, spannableString2.length(), 33);
                            this.e0.E1(i3, i4, spannableString2, false);
                            this.b2.o(false);
                        }
                    }
                    this.e0.E1(i3, i4, str, true);
                    this.b2.o(false);
                }
            }
        }
    }

    public final void T9(long j) {
        if (o5b.v(this.currentAccount, false).m().amount < j) {
            new h7b(getParentActivity(), getResourceProvider(), j, 13, fj3.s(a()), new qo1(this, (byte) 4), a()).show();
        } else {
            new i7b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ta() {
        if (this.a5.size() != 1 || this.r4 == null || ((Integer) this.a5.get(0)).intValue() != this.r4.j1()) {
            return false;
        }
        return true;
    }

    public final void Tb(uwb uwbVar) {
        boolean z;
        boolean z2;
        if (this.Na != null && this.La == null) {
            hke c = hke.c(uwbVar);
            sg2 e = sg2.e(this.currentAccount);
            e.q(this.q6, hke.c(uwbVar), uwbVar, false);
            if (uwbVar instanceof wwb) {
                e.n(uwbVar);
                x24 g = e.g(c);
                if (g == null) {
                    g = new x24(this.currentAccount, (wwb) uwbVar);
                    g.l();
                    g.n(this.currentAccount);
                }
                x24 x24Var = g;
                wv1 wv1Var = this.Na;
                s1d s1dVar = wv1Var.g;
                if (this.m6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wv1Var.s(x24Var, s1dVar, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                qm1 qm1Var = new qm1(this, (byte) 19);
                String str = c.b;
                if (c.b()) {
                    qm1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    x24 x24Var2 = (x24) e.e.get(str);
                    if (x24Var2 != null) {
                        x24Var2.l();
                        qm1Var.onComplete(x24Var2);
                    } else {
                        qm1Var.onComplete(null);
                    }
                } else {
                    e.o(new qg2(c, qm1Var), false);
                }
            }
            s1d c2 = e.c(this.q6);
            wv1 wv1Var2 = this.Na;
            x24 x24Var3 = wv1Var2.f;
            if (this.m6 != 0) {
                z = true;
            } else {
                z = false;
            }
            wv1Var2.s(x24Var3, c2, z, null, false);
        }
    }

    public final void Tc() {
        lo4 lo4Var = this.S9;
        if (lo4Var != null && !lo4Var.c) {
            lo4Var.c(false);
            try {
                this.S9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Td() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        p7 p7Var = this.A0;
        if (p7Var != null) {
            tub tubVar = this.e;
            if (tubVar != null && pe2.i(this.currentAccount, tubVar, this.v4) && (tL_forumTopic = this.v4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            p7Var.e(i);
        }
    }

    @Override
    public final boolean U(int[] iArr) {
        rs1 rs1Var = this.e0;
        if (rs1Var != null && rs1Var.K0(iArr)) {
            return true;
        }
        return false;
    }

    public final boolean U4() {
        if (this.h == null) {
            vs1 vs1Var = this.h1;
            if (vs1Var == null || vs1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long U5(xa7 xa7Var) {
        if (this.k4 == 3) {
            return 0L;
        }
        if (pe2.c0(this.e) && !this.B4 && xa7Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = xa7Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return xa7.j2(this.currentAccount, xa7Var.k, pe2.c0(this.e), false);
        }
        return this.w4;
    }

    public final hh0 U6(int i, boolean z) {
        cs1 cs1Var = this.E0;
        if (cs1Var != null) {
            int childCount = cs1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.E0.getChildAt(i2);
                xa7 a = hwg.a(childAt);
                if (a != null && a.j1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.Y9 - this.aa) - nm.M(4.0f) || childAt.getY() > this.E0.getMeasuredHeight() - this.kb) {
                            return null;
                        }
                    }
                    return (hh0) childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final void U7() {
        boolean z;
        Gd(0, 0, -1);
        getMediaDataController().b2(this.M3, this.q6, this.i7, this.classGuid, 0, this.w4, false, this.H3, this.I3, true, this.J3);
        if (TextUtils.isEmpty(this.M3) && this.J3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.L3 = z;
        this.v0 = z;
        fd(false);
        Jd();
    }

    public final void U8(int i) {
        if (this.k4 == 7) {
            Object E = this.f4.E(i);
            if (i == 0) {
                this.f4.getClass();
            }
            if (E instanceof xa7) {
                Fa((xa7) E);
            }
        } else if (this.J3 != null) {
            if (i >= 0 && i < getMediaDataController().c1.size()) {
                xa7 xa7Var = (xa7) getMediaDataController().c1.get(i);
                this.K3 = false;
                Xb(false, true, false);
                sy6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.c1.size()) {
                        mediaDataController.i1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                Gd(getMediaDataController().f0(), getMediaDataController().i1, getMediaDataController().l0());
                nm.h3(new qn1(this, xa7Var, (byte) 1));
            }
        } else {
            sy6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.c1;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.i1 = i;
                xa7 xa7Var2 = (xa7) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(yv7.J0, Integer.valueOf(i2), Integer.valueOf(xa7Var2.j1()), Integer.valueOf(mediaDataController2.f0()), Long.valueOf(xa7.E0(xa7Var2.k)), Integer.valueOf(mediaDataController2.i1), Integer.valueOf(mediaDataController2.l0()), Boolean.TRUE);
            }
            Cc(false);
        }
    }

    public final void U9(long j) {
        if (o5b.v(this.currentAccount, false).m().amount < j) {
            new h7b(getParentActivity(), getResourceProvider(), j, 13, fj3.s(a()), new qo1(this, (byte) 4), a()).show();
        } else {
            new i7b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ua() {
        od2 od2Var;
        this.Nd.a(false, true);
        jp8 jp8Var = this.Wd;
        if (jp8Var != null && (od2Var = jp8Var.n) != null && od2Var.getDelegate() != null) {
            jp8Var.n.getDelegate().s1(jp8Var.n, false);
        }
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            rs1Var.M1(true, true, false);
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

    public final void Uc() {
        long j;
        m00 m00Var = this.t8;
        if (m00Var != null) {
            nm.r(m00Var);
        }
        m00 m00Var2 = new m00(this, (byte) 7);
        this.t8 = m00Var2;
        if (this.o8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        nm.i3(m00Var2, j);
    }

    public final void Ud() {
        TLRPC.TL_forumTopic tL_forumTopic;
        xr1 xr1Var = this.t1;
        if (xr1Var != null && (tL_forumTopic = this.v4) != null) {
            xr1Var.setTitle(tL_forumTopic.title);
        }
        Vd();
    }

    public final boolean V4(xa7 xa7Var) {
        if (this.k4 != 8) {
            if (xa7Var != null) {
                if (pe2.c0(this.e)) {
                    TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.e.id, xa7.j2(this.currentAccount, xa7Var.k, true, false));
                    if (this.k4 == 8 || (g != null && (!g.closed || pe2.i(this.currentAccount, this.e, g)))) {
                        return true;
                    }
                    return false;
                } else if (!pe2.p0(this.e) || !pe2.A(this.currentAccount, this.e, 24) || xa7.z1(xa7Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final od2 V6() {
        od2 od2Var;
        xa7 messageObject;
        int childCount = this.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.E0.getChildAt(i);
            if ((childAt instanceof od2) && (messageObject = (od2Var = (od2) childAt).getMessageObject()) != null && messageObject.j1() == this.Nb && xa7.E0(messageObject.k) == this.q6) {
                return od2Var;
            }
        }
        return null;
    }

    public final void V7(int i) {
        iu3 iu3Var;
        if (Build.VERSION.SDK_INT >= 31 && (iu3Var = this.L) != null) {
            if (esg.a(i, 4)) {
                m65 e = this.glassEngine.e();
                float M = nm.M(48.0f);
                float M2 = nm.M(48.0f);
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
                iu3Var.h(e);
            }
            pu1 pu1Var = this.q1;
            iu3Var.e(pu1Var.k0, pu1Var.getWidth(), this.q1.getHeight());
        }
    }

    public final void V8(boolean[] zArr, Context context) {
        xa7 xa7Var;
        xa7 xa7Var2 = this.K5;
        if (xa7Var2 == null || !xa7.p3(xa7Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.wc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.q6;
                hd7 hd7Var = this.D5;
                if (hd7Var == null) {
                    hd7Var = hd7.a();
                }
                new gd7(context, i, j, hd7Var, this, getResourceProvider(), 0, new rm1(this, (byte) 2)).show();
            } else if (b == 1 && (xa7Var = this.M5) != null) {
                if (xa7Var.E5() && !z) {
                    hd7 hd7Var2 = this.D5;
                    if (hd7Var2 == null) {
                        hd7Var2 = hd7.a();
                    }
                    Lc(hd7Var2);
                } else if (this.M5.t() && this.L5 == 0) {
                    if (this.c2 == null) {
                        Z5();
                    }
                    this.c2.U0(-1, this.M5);
                    xa();
                } else {
                    l(this.M5.j1(), 0, true, 0, true, 0);
                }
            } else if (this.C5 != null) {
                if (b == 2) {
                    if (!fj3.B(this.q6) && !this.C5.u && this.k4 != 5) {
                        boolean z2 = fna.a;
                        SharedPreferences.Editor edit = gj7.g1().edit();
                        fna.O = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        Ca(0);
                        return;
                    }
                    xa7 xa7Var3 = this.K5;
                    if (xa7Var3 != null) {
                        l(xa7Var3.j1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = fna.a;
                    SharedPreferences.Editor edit2 = gj7.g1().edit();
                    fna.N = true;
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
        hi5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Va(od2 od2Var) {
        jp8 jp8Var;
        if (this.Nd.f && (jp8Var = this.Wd) != null && jp8Var.n == od2Var) {
            Editable text = jp8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().r4.Z.f()) {
                vfa B = vfa.B(this.currentAccount);
                xa7 messageObject = od2Var.getMessageObject();
                lp8 attachedMedia = this.Wd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia r1 = xa7.r1(messageObject);
                    if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                        long E0 = xa7.E0(messageObject.k);
                        messageObject.j1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) r1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Z(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof pp8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((pp8) attachedMedia).c);
                            vfa.W(B.getAccountInstance(), arrayList, E0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof vp8) {
                            vp8 vp8Var = (vp8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) vp8Var.b, null, null, null, false, false, vp8Var.c);
                        } else if (attachedMedia instanceof sp8) {
                            tL_inputPollAnswer.input_media = goe.h(((sp8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof qp8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((qp8) attachedMedia).b;
                            tL_inputMediaWebPage.optional = true;
                            tL_inputPollAnswer.input_media = tL_inputMediaWebPage;
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else {
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        }
                    }
                }
                Ua();
                return;
            }
            nm.E3(this.Wd.a);
        }
    }

    public final void Vb(int i, View view) {
        view.setBackground(aje.f0(i, view, this.q1, this.Na));
        this.p1.d(view, this.q1, new pn0((byte) 26), false);
    }

    public final void Vc(int i) {
        int i2;
        boolean z;
        if (!this.yb && (i2 = i - this.H0.N) >= 0) {
            ArrayList arrayList = this.R6;
            if (i2 < arrayList.size()) {
                xa7 xa7Var = (xa7) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.t6;
                if (sparseArrayArr[0].get(xa7Var.j1(), null) == null && sparseArrayArr[1].get(xa7Var.j1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (xa7) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (xa7) sparseArrayArr[1].valueAt(i4));
                }
                kf9 kf9Var = this.E0;
                h64 h64Var = new h64(this, z, sparseArray);
                if (!kf9Var.f2) {
                    kf9Var.o2 = new int[2];
                    kf9Var.w1(kf9Var, true);
                    kf9Var.j2 = h64Var;
                    kf9Var.f2 = true;
                    kf9Var.i2 = i;
                    kf9Var.h2 = i;
                }
            }
        }
    }

    public final void Vd() {
        xr1 xr1Var;
        xr1 xr1Var2;
        if (n6f.w(this.f) && (xr1Var2 = this.t1) != null) {
            xr1Var2.getAvatarImageView().setVisibility(0);
            this.t1.b();
        } else if (this.v4 != null && (xr1Var = this.t1) != null) {
            xr1Var.getAvatarImageView().setVisibility(0);
            kt4.p(this.t1.getAvatarImageView(), this.v4, true, true, this.Na);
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
            lc(true, true);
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
                public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                    boolean z4;
                    boolean z5;
                    final boolean z6 = z2;
                    if (z6 && tL_error != null && "USER_NOT_PARTICIPANT".equals(tL_error.text)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z7 = tLObject instanceof ezc;
                    final yv1 yv1Var = yv1.this;
                    final boolean z8 = z4;
                    final long j2 = j;
                    final boolean z9 = z;
                    if (z7) {
                        ezc ezcVar = (ezc) tLObject;
                        ArrayList<tub> arrayList = ezcVar.chats;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            tub tubVar = arrayList.get(i);
                            i++;
                            tub tubVar2 = tubVar;
                            if (tubVar2.id == j2) {
                                if (z9 && !z6) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                tubVar2.in_news = z5;
                                if (z6) {
                                    tubVar2.left = true;
                                }
                            }
                        }
                        yv1Var.getMessagesController().f4(ezcVar, false);
                    }
                    final boolean z10 = z3;
                    final TLMethod tLMethod5 = tLMethod4;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            yv1.this.z8(z8, tL_error, tLObject, j2, z9, z6, z10, tLMethod5);
                        }
                    });
                }
            });
        }
    }

    public final void W5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.W5():void");
    }

    public final wh2 W6(TL_wallet.walletTransaction wallettransaction) {
        if (this.E0 != null && this.H0 != null) {
            for (int i = 0; i < this.E0.getChildCount(); i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof wh2) {
                    wh2 wh2Var = (wh2) childAt;
                    if (wh2Var.H0 != null && c.W(wh2Var.getMessageObject(), wallettransaction)) {
                        return wh2Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.R6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.W((xa7) arrayList.get(i2), wallettransaction)) {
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
            pu1 pu1Var = this.q1;
            if (pu1Var != null) {
                pu1Var.invalidate();
            }
            cs1 cs1Var = this.E0;
            if (cs1Var != null) {
                cs1Var.invalidate();
            }
        }
        UndoView undoView = this.R3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(C7(jwe.c) + this.Y.getInputBubbleHeight() + this.w.d() + nm.M(16.0f));
        }
        O5();
    }

    public final void W8() {
        xa7 xa7Var;
        xa7 xa7Var2;
        za7 za7Var;
        ArrayList arrayList;
        String a0;
        this.D5 = null;
        byte b = this.wc;
        if (b == 2) {
            this.I5 = null;
            this.K5 = null;
            bb7 bb7Var = this.C5;
            if (bb7Var != null) {
                bb7Var.f(null, null, this.q6, null);
            }
            L6();
        } else if (b == 3) {
            bb7 bb7Var2 = this.C5;
            if (bb7Var2 != null && !bb7Var2.c() && (za7Var = this.C5.b) != null && (arrayList = za7Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    xa7 xa7Var3 = (xa7) this.C5.b.e.get(i);
                    if (j == 0) {
                        j2 = xa7.E0(xa7Var3.k);
                        j = xa7Var3.d1();
                    } else if (j != xa7Var3.d1()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                ze zeVar = alertDialog$Builder.a;
                zeVar.J0 = true;
                if (j2 > 0) {
                    qzc b2 = getMessagesController().b2(Long.valueOf(j2));
                    if (b2 != null) {
                        a0 = ki6.a0("CancelForwardPrivate", null, 2131752526, ki6.G(this.C5.b.e.size(), "MessagesBold", new Object[0]), hx2.m(0, b2.first_name, b2.last_name));
                    } else {
                        return;
                    }
                } else {
                    tub O0 = getMessagesController().O0(Long.valueOf(-j2));
                    if (O0 != null) {
                        a0 = ki6.a0("CancelForwardChat", null, 2131752527, ki6.G(this.C5.b.e.size(), "MessagesBold", new Object[0]), O0.title);
                    } else {
                        return;
                    }
                }
                zeVar.X = nm.X2(a0);
                zeVar.V = ki6.G(this.C5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(ki6.M0(2131752525, null), new qm1(this, (byte) 0));
                alertDialog$Builder.g(ki6.M0(2131744899, null), new qm1(this, (byte) 1));
                showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.d6 = null;
            bb7 bb7Var3 = this.C5;
            if (bb7Var3 != null) {
                int i2 = this.currentAccount;
                xa7 xa7Var4 = this.K5;
                if (xa7Var4 == this.q4) {
                    xa7Var2 = null;
                } else {
                    xa7Var2 = xa7Var4;
                }
                bb7Var3.e(i2, null, null, xa7Var2, this.I5, this.M5);
            }
            rs1 rs1Var = this.e0;
            rs1Var.P3 = null;
            rs1Var.Q3 = false;
            J6();
            L6();
        } else {
            if (pe2.c0(this.e) && !this.B4 && (xa7Var = this.K5) != null) {
                long j22 = xa7.j2(this.currentAccount, xa7Var.k, true, false);
                if (j22 != 0) {
                    getMediaDataController().G(this.q6, j22, false);
                }
            }
            pc(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void W9(g16 g16Var) {
        if (this.Wc == null) {
            return;
        }
        g16Var.v();
        ja(this.Wc, false, true);
        e21.t(getParentActivity(), Uri.parse(this.Wc.T0), true, false, false, null, null, false, gj7.w1(this.currentAccount).r4.Q2.f, false, false);
    }

    public final void Wa(od2 od2Var) {
        ip8 ip8Var;
        int i;
        if (this.e0 != null) {
            fo0 fo0Var = this.Nd;
            if (!fo0Var.f && od2Var.getMessageObject() != null) {
                pu1 pu1Var = this.q1;
                RectF rectF = nm.P;
                wff.c(od2Var, pu1Var, rectF);
                Rect rect = nm.Q;
                ud2 ud2Var = od2Var.A2;
                if (ud2Var != null && (ip8Var = ud2Var.l) != null && ud2Var.s) {
                    rect.set(ip8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.q1.getMeasuredHeight() - this.E0.getPaddingBottom()) + this.Jd) - nm.M(2.0f)));
                    xa7 messageObject = od2Var.getMessageObject();
                    if (this.Wd == null) {
                        this.Wd = new jp8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.q1.indexOfChild(this.E0);
                        pu1 pu1Var2 = this.q1;
                        jp8 jp8Var = this.Wd;
                        if (indexOfChild >= 0) {
                            pu1Var2.addView(jp8Var, indexOfChild + 1, nqh.g());
                        } else {
                            pu1Var2.addView(jp8Var, nqh.g());
                        }
                    }
                    if (messageObject.b4()) {
                        if (od2Var.K2()) {
                            i = aje.Yb;
                        } else {
                            i = aje.dc;
                        }
                        this.X0 = i;
                    } else {
                        if (od2Var.K2()) {
                            i = aje.Zd;
                        } else {
                            i = aje.Yd;
                        }
                        this.X0 = i;
                    }
                    this.Wd.setColor(getThemedColor(i));
                    this.Wd.setCellToWatch(od2Var);
                    ((fo0) this.Wd.b.c).a(false, false);
                    this.Wd.setAnimatedVisibility(fo0Var.e);
                    this.Wd.b.setOnClickListener(new hq6(new qo1(this, (byte) 12), (byte) 26));
                    jp8 jp8Var2 = this.Wd;
                    jp8Var2.s = new qo1(this, (byte) 13);
                    p00 p00Var = jp8Var2.a;
                    p00Var.setOnKeyListener(new x6(this, (byte) 1));
                    p00Var.setOnEditorActionListener(new s6(this, (byte) 6));
                    this.e0.P8 = p00Var;
                    nm.i3(new ll7(this, measuredHeight, p00Var, (byte) 12), 100L);
                    fo0Var.a(true, true);
                }
            }
        }
    }

    public final void Wb(boolean z) {
        Xb(z, false, true);
    }

    public final void Wc() {
        nm.e0(this.E0, new ta(this, a8(), (byte) 2));
    }

    public final void Wd() {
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
        r7 r7Var = this.q0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        r7Var.setVisibility(i);
        r7 r7Var2 = this.n0;
        if (r7Var2 != null && (r7Var2.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = this.n0.getLayoutParams();
            if (!z) {
                i2 = nm.M(48.0f);
            }
            if (layoutParams.width != i2) {
                layoutParams.width = i2;
                this.n0.setLayoutParams(layoutParams);
            }
            r7 r7Var3 = this.n0;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            r7Var3.setAlpha(f);
            this.n0.setClickable(!z);
        }
        Nd();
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
            so2 so2Var = new so2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            so2Var.c(nm.M(f));
            spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) ki6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            so2 so2Var2 = new so2(2131232468, 2);
            so2Var2.c(nm.M(18.0f));
            spannableStringBuilder.setSpan(so2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
                this.j2.setTypeface(nm.o());
                TextView textView2 = this.j2;
                int i = aje.xi;
                cke.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new so2(2131232508, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ki6.M0(2131745072, null));
                this.j2.setText(spannableStringBuilder);
                TextView textView3 = this.j2;
                int q1 = aje.q1(0.1f, getThemedColor(i));
                int M = nm.M(3.0f);
                cke.R(textView3, aje.U(nm.M(15.0f), q1, M, M, M, M), null, cke.K(0.1f, i), getResourceProvider());
                this.j2.setOnClickListener(new wm1(this, (byte) 15));
                cxh.b(this.j2, 0.04f, 1.5f);
                this.f1.addView(this.j2, nqh.r(-1, 36, 83));
                this.f1.i(12, this.j2);
                this.f1.h(this.j2);
            }
        }
    }

    public final void X6() {
        qzc b2;
        ArrayList<wlc> arrayList;
        ze zeVar;
        if (this.H7) {
            return;
        }
        this.H7 = true;
        m00 m00Var = new m00(this, (byte) 25);
        gj7 messagesController = getMessagesController();
        long j = this.q6;
        gn1 gn1Var = new gn1(this, (byte) 28);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            tub O0 = messagesController.O0(Long.valueOf(-j));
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
                parentActivity = nm.X(LaunchActivity.N1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.N1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                zeVar = null;
            } else {
                zeVar = new ze(3, null, parentActivity);
            }
            if (zeVar != null) {
                zeVar.r(200L);
            }
            messagesController.T0(new nz5(messagesController, zeVar, this, gn1Var, j, m00Var));
            return;
        }
        m00Var.run();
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
            oz ozVar = this.w;
            float c = ozVar.c();
            o8f o8fVar = ozVar.b;
            int max = (int) Math.max(0.0f, (c * o8fVar.a) - nm.M(29.0f));
            pu1 pu1Var = this.q1;
            wua wuaVar = pu1Var.P;
            Rect rect2 = this.Xd;
            if (wuaVar != null) {
                rect2.set(0, 0, pu1Var.getMeasuredWidth(), this.q1.getMeasuredHeight() - max);
                this.q1.P.setClipBounds(rect2);
            }
            if (this.E0 != null) {
                rect2.set(0, 0, this.q1.getMeasuredWidth(), this.q1.getMeasuredHeight() - max);
                rect2.offset(0, -this.E0.getTop());
                cs1 cs1Var = this.E0;
                if (cs1Var.f1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                cs1Var.setClipBounds(rect);
            }
            if (this.d0 != null) {
                rect2.set(0, 0, this.q1.getMeasuredWidth(), this.q1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(ozVar.w, ozVar.c() * o8fVar.a) - nm.M(29.0f))));
                n02 n02Var = this.d0;
                if (z) {
                    rect2 = null;
                }
                n02Var.setClipBounds(rect2);
            }
        }
    }

    public final void X8(defpackage.ts1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.X8(ts1, boolean[]):void");
    }

    public final boolean X9() {
        xa7 xa7Var = this.Wc;
        if (xa7Var == null) {
            return false;
        }
        if (nm.g(xa7Var.T0)) {
            new u41(h31.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Xa(hh0 hh0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        boolean z;
        boolean z2;
        TLRPC.Message message;
        id9 e = id9.e(reactionCount.reaction);
        if (hwg.c(hh0Var)) {
            xa7 b = hwg.b(hh0Var);
            Hb(hh0Var, b, null, null, f, f2, e, false, false, false, false);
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
                    xa7 xa7Var = (xa7) this.L6[0].get(b.j1());
                    if (xa7Var != null && (message = xa7Var.k) != null) {
                        message.reactions = b.k.reactions;
                    }
                } else if (!z3 && this.J3 != null) {
                    kd(false);
                }
            }
            if (this.H0.R && !b.F2(this.J3)) {
                ra7 D7 = D7(b);
                if (D7 != null) {
                    ArrayList arrayList = D7.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        getMediaDataController().R1(((xa7) arrayList.get(i)).j1());
                    }
                } else {
                    getMediaDataController().R1(b.j1());
                }
                kj7 kj7Var = this.f4;
                if (kj7Var != null) {
                    kj7Var.f();
                }
                kd(true);
            }
        }
    }

    public final void Xb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.Xb(boolean, boolean, boolean):void");
    }

    public final void Xc(boolean z) {
        if (!getMessagesController().t2(this.q6, b(), null)) {
            if (z) {
                getNotificationsController().G(this.q6, b(), true);
                return;
            }
            dz0 C = qk.C(this.q6, b(), this.Na, this);
            boolean g8 = g8();
            C.j0 = g8;
            C.h = g8;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.q6, b(), false);
        if (!z) {
            u41.z(this, 4, 0, this.Na).j();
        }
    }

    public final void Xd() {
        int i;
        p7 p7Var = this.s0;
        if (p7Var == null) {
            return;
        }
        if (getMessagesController().o4.A(a()) && getMessagesController().o4.u(a())) {
            i = 0;
        } else {
            i = 8;
        }
        p7Var.e(i);
    }

    public final void Y4(boolean z) {
        qzc qzcVar;
        rzc rzcVar;
        vub vubVar;
        vub vubVar2;
        qzc qzcVar2;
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.k4 != 0 || this.w4 != 0 || (vubVar = this.y8) == null || vubVar.ttl_period == 0)) || ((qzcVar = this.f) != null && (n6f.z(qzcVar) || (this.h == null && ((rzcVar = this.z8) == null || rzcVar.ttl_period == 0)))))) {
            p7 p7Var = this.i0;
            if (p7Var != null) {
                p7Var.e(8);
            }
            xr1 xr1Var = this.t1;
            if (xr1Var != null) {
                xr1Var.a.a(false, z);
            }
        } else {
            p7 p7Var2 = this.i0;
            if (p7Var2 != null) {
                p7Var2.e(0);
            }
            xr1 xr1Var2 = this.t1;
            if (xr1Var2 != null) {
                xr1Var2.a.a(true, z);
            }
        }
        p7 p7Var3 = this.z0;
        if (p7Var3 != null) {
            tub tubVar = this.e;
            if (tubVar != null && tubVar.forum) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            p7Var3.e(i2);
        }
        xr1 xr1Var3 = this.t1;
        if (xr1Var3 != null) {
            tub tubVar2 = this.e;
            if ((tubVar2 != null && tubVar2.linked_community_id != 0) || ((qzcVar2 = this.f) != null && qzcVar2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            xr1Var3.setCommunityItemVisible(z2);
            final xr1 xr1Var4 = this.t1;
            tub tubVar3 = this.e;
            if (tubVar3 != null && (tubVar3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = xr1Var4.I;
            ImageView imageView2 = xr1Var4.H;
            if (imageView2 != null && imageView != null) {
                xr1Var4.q0 = z3;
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
                                    xr1 xr1Var5 = xr1Var4;
                                    if (!z5) {
                                        xr1Var5.H.setVisibility(4);
                                        return;
                                    } else {
                                        xr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    xr1 xr1Var6 = xr1Var4;
                                    if (!z6) {
                                        xr1Var6.I.setVisibility(4);
                                        return;
                                    } else {
                                        xr1Var6.getClass();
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
                                    xr1 xr1Var5 = xr1Var4;
                                    if (!z5) {
                                        xr1Var5.H.setVisibility(4);
                                        return;
                                    } else {
                                        xr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    xr1 xr1Var6 = xr1Var4;
                                    if (!z6) {
                                        xr1Var6.I.setVisibility(4);
                                        return;
                                    } else {
                                        xr1Var6.getClass();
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
                rzc rzcVar2 = this.z8;
                if (rzcVar2 != null) {
                    this.t1.g(rzcVar2.ttl_period, z);
                } else {
                    vub vubVar3 = this.y8;
                    if (vubVar3 != null) {
                        this.t1.g(vubVar3.ttl_period, z);
                    }
                }
            }
        }
        if (this.y0 != null && (vubVar2 = this.y8) != null) {
            if (!vubVar2.can_delete_channel && pe2.T(this.e)) {
                tub tubVar4 = this.e;
                if (!tubVar4.megagroup || pe2.t0(tubVar4)) {
                    z4 = false;
                }
            }
            p7 p7Var4 = this.y0;
            if (z4) {
                i3 = 0;
            }
            p7Var4.e(i3);
        }
        u();
    }

    public final void Y5() {
        if (this.f1 != null && this.o2 == null && getParentActivity() != null) {
            jq0 jq0Var = new jq0(getParentActivity(), this.Na);
            this.o2 = jq0Var;
            this.f1.addView(jq0Var, nqh.o(-1, -2));
            this.f1.i(10, this.o2);
            this.f1.h(this.o2);
        }
    }

    public final boolean Y6() {
        boolean z;
        ra7 currentMessagesGroup;
        int childCount = this.E0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.E0.getChildAt(i);
            if ((childAt instanceof od2) && (currentMessagesGroup = ((od2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.R6.indexOf((xa7) h50.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        ku1 ku1Var = this.H0;
                        ku1Var.m(indexOf + ku1Var.N, currentMessagesGroup.d.size());
                        this.E0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!nm.S1()) {
            return true;
        }
        if (nm.R1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new ff0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && !jr5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new ff0(z));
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
        an5.h.a();
        showDialog(new w45(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void Y9() {
        if (nm.g(this.Wc.W0)) {
            new u41(h31.a(getParentActivity()), this.resourceProvider).i(ki6.M0(2131743643, null)).j();
        }
    }

    public final void Ya(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.Ya(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Yb(int i, int i2, String str) {
        this.k8 = i;
        this.m8 = true;
        this.n8 = 0L;
        this.o8 = str;
        this.r8 = i2;
        this.l8 = true;
    }

    public final void Yc(p7 p7Var, boolean z) {
        Set set;
        if (p7Var != null) {
            if (z) {
                set = this.Z0;
            } else {
                set = this.Y0;
            }
            set.add(p7Var);
        }
    }

    public final void Yd(e8f e8fVar) {
        int i;
        int i2;
        cs1 cs1Var = this.E0;
        if (cs1Var != null) {
            if (!this.W4 && this.i8 != null) {
                int childCount = cs1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.E0.getChildAt(i3);
                    if (childAt instanceof od2) {
                        xa7 messageObject = ((od2) childAt).getMessageObject();
                        xa7 xa7Var = this.i8;
                        if (messageObject == xa7Var) {
                            ArrayList arrayList = this.R6;
                            if (arrayList.indexOf(xa7Var) >= 0) {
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
            rs1 rs1Var = this.e0;
            if (rs1Var != null) {
                rs1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.E0.getChildAt(i4);
                if (childAt2 instanceof od2) {
                    od2 od2Var = (od2) childAt2;
                    xa7 messageObject2 = od2Var.getMessageObject();
                    if (((Boolean) e8fVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        od2Var.N3(messageObject2, od2Var.getCurrentMessagesGroup(), od2Var.V2(), od2Var.W2(), od2Var.M2(), od2Var.Q2());
                        ku1 ku1Var = this.H0;
                        this.E0.getClass();
                        ku1Var.L(RecyclerView.U(od2Var));
                    }
                }
            }
            if (i != -1) {
                this.G0.g1(i, i2);
            }
        }
    }

    public final void Z4() {
        if (this.yb) {
            return;
        }
        if (m8()) {
            nm.Z2(getParentActivity(), this.classGuid);
        } else {
            nm.a3(getParentActivity(), this.classGuid);
        }
    }

    public final void Z5() {
        if (getParentActivity() != null && getParentActivity() != null && this.c2 == null) {
            w51 w51Var = new w51(this, getParentActivity(), this, this.Na, (byte) 1);
            this.c2 = w51Var;
            w51Var.d1 = a();
            w51 w51Var2 = this.c2;
            w51Var2.r1 = true;
            w51Var2.g3 = new st1(this);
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
                ku1 ku1Var = this.H0;
                if (ku1Var != null) {
                    ku1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.q6, z, z2, z3, i, 0, this.q4, -1, j, t7(), this.D5);
            qk.q0(p0, this.Na, this);
            if (p0 != 0) {
                nm.h3(new gn1(this, (byte) 15));
            }
        }
    }

    public final void Z7() {
        qzc qzcVar;
        boolean z;
        if (a() != getUserConfig().e() && !getUserConfig().p() && (qzcVar = this.f) != null && qzcVar.contact_require_premium) {
            boolean isEmpty = this.R6.isEmpty();
            if (getMessagesController().T2(a()) != null) {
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
        if (this.k4 == 0 && getMessagesController().r4.o3.f() > getConnectionsManager().getCurrentTime() && !jog.a(this.currentAccount, this.f)) {
            jog.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void Z9() {
        if (nm.g(this.Wc.X0)) {
            new u41(h31.a(getParentActivity()), this.resourceProvider).i(ki6.M0(2131743643, null)).j();
        }
    }

    public final void Za(int i, String str, CharacterStyle characterStyle, od2 od2Var, boolean z) {
        boolean z2;
        she sheVar;
        boolean z3;
        boolean z4 = false;
        try {
            String L0 = nm.L0(str, false);
            if ((this.h == null || getMessagesController().E2 == 1) && ((Set) getMessagesController().r4.R3.g).contains(L0)) {
                vfa sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                ?? tLMethod = new TLMethod();
                tLMethod.url = str;
                tLMethod.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod, new bi2(sendMessagesHelper, (h2e) tLMethod, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (!z && !nm.I3(str)) {
            if (i == 0) {
                e21.s(getParentActivity(), Uri.parse(str), true, true, ka(od2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.E8 == 0) {
                    z4 = true;
                }
                e21.s(parentActivity, parse, z4, true, ka(od2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.E8 == 0) {
                    z4 = true;
                }
                e21.s(parentActivity2, parse2, z4, true, ka(od2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                qk.o0(this, str, true, true, false, false, ka(od2Var, characterStyle), null, this.Na);
            }
        } else {
            if ((characterStyle instanceof j3f) && (sheVar = ((j3f) characterStyle).a) != null && (sheVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qk.o0(this, str, true, true, true, z2, ka(od2Var, characterStyle), null, this.Na);
        }
    }

    public final void Zb(long j) {
        this.w4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new xa7(this.currentAccount, tL_message, false, false);
    }

    public final void Zc(xa7 xa7Var) {
        if (xa7Var == null) {
            return;
        }
        n41 n41Var = this.T3;
        if (n41Var != null) {
            n41Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.A5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(xa7Var.j1()));
        int i = this.j5;
        getNotificationCenter().k(yv7.v0, Long.valueOf(this.q6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.j5 - 1), Boolean.valueOf(this.l5));
        this.T3 = u41.B(this, false, new qv6(this, arrayList2, arrayList, i, (byte) 11), new qn1(this, xa7Var, (byte) 2), this.Na).j();
    }

    public final void Zd(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.Zd(boolean):void");
    }

    public long a() {
        return this.q6;
    }

    @Override
    public final void a0(float f, int i) {
        if (i == 2 && f == 0.0f) {
            jp8 jp8Var = this.Wd;
            if (jp8Var != null) {
                this.q1.removeView(jp8Var);
                this.Wd = null;
            }
            rs1 rs1Var = this.e0;
            if (rs1Var != null) {
                rs1Var.u1();
            }
        }
    }

    public final void a5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.a5():void");
    }

    public final void a6(xa7 xa7Var, ra7 ra7Var, boolean z) {
        gn1 gn1Var;
        if (xa7Var == null) {
            SparseArray[] sparseArrayArr = this.t6;
            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 0) {
                return;
            }
        }
        qzc qzcVar = this.f;
        tub tubVar = this.e;
        TLRPC.EncryptedChat encryptedChat = this.h;
        vub vubVar = this.y8;
        long j = this.i7;
        int b = (int) b();
        int i = this.k4;
        gn1 gn1Var2 = new gn1(this, (byte) 21);
        if (z) {
            gn1Var = new gn1(this, (byte) 22);
        } else {
            gn1Var = null;
        }
        gn1 gn1Var3 = gn1Var;
        qk.y(this, qzcVar, tubVar, encryptedChat, vubVar, j, xa7Var, this.t6, ra7Var, b, i, null, gn1Var2, gn1Var3, this.Na);
    }

    public final g0g a7(g0g g0gVar) {
        w51 w51Var;
        wzf szfVar;
        if (g0gVar != null && (w51Var = this.c2) != null && ((w51Var.isShowing() && !this.c2.Q) || this.c2.G1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                szfVar = new vzf(g0gVar);
            } else if (i >= 30) {
                szfVar = new uzf(g0gVar);
            } else if (i >= 29) {
                szfVar = new tzf(g0gVar);
            } else {
                szfVar = new szf(g0gVar);
            }
            szfVar.c(8, dx5.e);
            szfVar.j(8, false);
            return szfVar.b();
        }
        return g0gVar;
    }

    public final boolean a8() {
        if (this.k2 != null && this.w4 == 0) {
            return true;
        }
        return false;
    }

    public final void a9(Context context, TLRPC.TL_error tL_error) {
        boolean z;
        gj7.w1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.q6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (pe2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = g36.s1;
            g36.A0(context, this, u41.b0(this), z);
        }
        lc(false, true);
    }

    public final void aa(final defpackage.lk5[] r20, final defpackage.g16 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.aa(lk5[], g16):void");
    }

    public final void ab(final defpackage.ibd r13, defpackage.pcd r14, final int r15, final defpackage.xa7 r16, final defpackage.byd r17, final defpackage.tub r18, final int r19, final defpackage.xa7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.ab(ibd, pcd, int, xa7, byd, tub, int, xa7):void");
    }

    public final void ac(View view) {
        View view2 = this.i9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof om1)) {
                ((om1) view2).setInvalidateWithParent(null);
            }
            this.i9 = view;
            if (view instanceof om1) {
                ((om1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void ad() {
        boolean m8 = m8();
        SparseArray[] sparseArrayArr = this.t6;
        if (!m8) {
            if (this.actionBar.D() && this.u1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.u1.c(ki6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        ws1 ws1Var = this.I0;
        if (size == 0) {
            ws1Var.setText(ki6.M0(2131745775, null));
            this.I0.setAlpha(0.5f);
            this.I0.setEnabled(false);
            return;
        }
        ws1Var.setText(ki6.a0(null, null, 2131745776, ki6.G(size, "messages", new Object[0])));
        this.I0.setAlpha(1.0f);
        this.I0.setEnabled(true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.E5));
        hashSet.add(Integer.valueOf(aje.u5));
        hashSet.add(Integer.valueOf(aje.k5));
        hashSet.add(Integer.valueOf(aje.c5));
        hashSet.add(Integer.valueOf(aje.b5));
        hashSet.add(Integer.valueOf(aje.R9));
        hashSet.add(Integer.valueOf(aje.X9));
        hashSet.add(Integer.valueOf(aje.ia));
        hashSet.add(Integer.valueOf(aje.ca));
        hashSet.add(Integer.valueOf(aje.ha));
        hashSet.add(Integer.valueOf(aje.ga));
        hashSet.add(Integer.valueOf(aje.fa));
        hashSet.add(Integer.valueOf(aje.ea));
        hashSet.add(Integer.valueOf(aje.da));
        hashSet.add(Integer.valueOf(aje.Wc));
        hashSet.add(Integer.valueOf(aje.ag));
        hashSet.add(Integer.valueOf(aje.Ud));
        hashSet.add(Integer.valueOf(aje.Td));
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.sf));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.of));
        hashSet.add(Integer.valueOf(aje.qf));
        hashSet.add(Integer.valueOf(aje.pf));
        hashSet.add(Integer.valueOf(aje.De));
        hashSet.add(Integer.valueOf(aje.eg));
        hashSet.add(Integer.valueOf(aje.Gl));
        hashSet.add(Integer.valueOf(aje.gf));
        hashSet.add(Integer.valueOf(aje.Pe));
        hashSet.add(Integer.valueOf(aje.n7));
        hashSet.add(Integer.valueOf(aje.q7));
        hashSet.add(Integer.valueOf(aje.qj));
        hashSet.add(Integer.valueOf(aje.pj));
        hashSet.add(Integer.valueOf(aje.tf));
        hashSet.add(Integer.valueOf(aje.Mf));
        hashSet.add(Integer.valueOf(aje.Uf));
        hashSet.add(Integer.valueOf(aje.Me));
        hashSet.add(Integer.valueOf(aje.Nf));
        hashSet.add(Integer.valueOf(aje.Je));
        hashSet.add(Integer.valueOf(aje.He));
        hashSet.add(Integer.valueOf(aje.Fe));
        hashSet.add(Integer.valueOf(aje.Ee));
        hashSet.add(Integer.valueOf(aje.p9));
        hashSet.add(Integer.valueOf(aje.o9));
        hashSet.add(Integer.valueOf(aje.k9));
        hashSet.add(Integer.valueOf(aje.j9));
        hashSet.add(Integer.valueOf(aje.i9));
        hashSet.add(Integer.valueOf(aje.e9));
        hashSet.add(Integer.valueOf(aje.g9));
        hashSet.add(Integer.valueOf(aje.c9));
        hashSet.add(Integer.valueOf(aje.d9));
        hashSet.add(Integer.valueOf(aje.U8));
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.O8));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.Cb));
        hashSet.add(Integer.valueOf(aje.id));
        hashSet.add(Integer.valueOf(aje.Ib));
        hashSet.add(Integer.valueOf(aje.vd));
        hashSet.add(Integer.valueOf(aje.ba));
        hashSet.add(Integer.valueOf(aje.aa));
        hashSet.add(Integer.valueOf(aje.Z9));
        hashSet.add(Integer.valueOf(aje.Y9));
        hashSet.add(Integer.valueOf(aje.Ac));
        hashSet.add(Integer.valueOf(aje.bf));
        hashSet.add(Integer.valueOf(aje.Cc));
        hashSet.add(Integer.valueOf(aje.Bc));
        hashSet.add(Integer.valueOf(aje.df));
        hashSet.add(Integer.valueOf(aje.cf));
        hashSet.add(Integer.valueOf(aje.gd));
        hashSet.add(Integer.valueOf(aje.Ue));
        hashSet.add(Integer.valueOf(aje.fd));
        hashSet.add(Integer.valueOf(aje.Te));
        hashSet.add(Integer.valueOf(aje.Bb));
        hashSet.add(Integer.valueOf(aje.zc));
        hashSet.add(Integer.valueOf(aje.Ab));
        hashSet.add(Integer.valueOf(aje.yc));
        hashSet.add(Integer.valueOf(aje.Fd));
        hashSet.add(Integer.valueOf(aje.Lb));
        hashSet.add(Integer.valueOf(aje.we));
        hashSet.add(Integer.valueOf(aje.ve));
        hashSet.add(Integer.valueOf(aje.wc));
        hashSet.add(Integer.valueOf(aje.ue));
        hashSet.add(Integer.valueOf(aje.vc));
        hashSet.add(Integer.valueOf(aje.te));
        hashSet.add(Integer.valueOf(aje.uc));
        hashSet.add(Integer.valueOf(aje.se));
        hashSet.add(Integer.valueOf(aje.tc));
        hashSet.add(Integer.valueOf(aje.re));
        hashSet.add(Integer.valueOf(aje.sc));
        hashSet.add(Integer.valueOf(aje.qe));
        hashSet.add(Integer.valueOf(aje.rc));
        hashSet.add(Integer.valueOf(aje.pe));
        hashSet.add(Integer.valueOf(aje.qc));
        hashSet.add(Integer.valueOf(aje.oe));
        hashSet.add(Integer.valueOf(aje.pc));
        hashSet.add(Integer.valueOf(aje.ne));
        hashSet.add(Integer.valueOf(aje.oc));
        hashSet.add(Integer.valueOf(aje.me));
        hashSet.add(Integer.valueOf(aje.nc));
        hashSet.add(Integer.valueOf(aje.le));
        hashSet.add(Integer.valueOf(aje.mc));
        hashSet.add(Integer.valueOf(aje.ke));
        hashSet.add(Integer.valueOf(aje.lc));
        hashSet.add(Integer.valueOf(aje.je));
        hashSet.add(Integer.valueOf(aje.kc));
        hashSet.add(Integer.valueOf(aje.ge));
        hashSet.add(Integer.valueOf(aje.ie));
        hashSet.add(Integer.valueOf(aje.he));
        hashSet.add(Integer.valueOf(aje.fe));
        hashSet.add(Integer.valueOf(aje.gc));
        hashSet.add(Integer.valueOf(aje.ee));
        hashSet.add(Integer.valueOf(aje.fc));
        hashSet.add(Integer.valueOf(aje.de));
        hashSet.add(Integer.valueOf(aje.ec));
        hashSet.add(Integer.valueOf(aje.ce));
        hashSet.add(Integer.valueOf(aje.Xb));
        hashSet.add(Integer.valueOf(aje.Wb));
        hashSet.add(Integer.valueOf(aje.be));
        hashSet.add(Integer.valueOf(aje.ae));
        hashSet.add(Integer.valueOf(aje.Yb));
        hashSet.add(Integer.valueOf(aje.ac));
        hashSet.add(Integer.valueOf(aje.Zb));
        hashSet.add(Integer.valueOf(aje.Xd));
        hashSet.add(Integer.valueOf(aje.Wd));
        hashSet.add(Integer.valueOf(aje.Zd));
        hashSet.add(Integer.valueOf(aje.dc));
        hashSet.add(Integer.valueOf(aje.Yd));
        hashSet.add(Integer.valueOf(aje.Vd));
        hashSet.add(Integer.valueOf(aje.cc));
        hashSet.add(Integer.valueOf(aje.bc));
        hashSet.add(Integer.valueOf(aje.Sd));
        hashSet.add(Integer.valueOf(aje.Rd));
        hashSet.add(Integer.valueOf(aje.Sb));
        hashSet.add(Integer.valueOf(aje.Od));
        hashSet.add(Integer.valueOf(aje.Rb));
        hashSet.add(Integer.valueOf(aje.Nd));
        hashSet.add(Integer.valueOf(aje.Md));
        hashSet.add(Integer.valueOf(aje.Qb));
        hashSet.add(Integer.valueOf(aje.Ld));
        hashSet.add(Integer.valueOf(aje.Pb));
        hashSet.add(Integer.valueOf(aje.Kd));
        hashSet.add(Integer.valueOf(aje.Ob));
        hashSet.add(Integer.valueOf(aje.Jd));
        hashSet.add(Integer.valueOf(aje.Id));
        hashSet.add(Integer.valueOf(aje.Gd));
        hashSet.add(Integer.valueOf(aje.Cd));
        hashSet.add(Integer.valueOf(aje.Kb));
        hashSet.add(Integer.valueOf(aje.Bd));
        hashSet.add(Integer.valueOf(aje.Kc));
        hashSet.add(Integer.valueOf(aje.Ad));
        hashSet.add(Integer.valueOf(aje.Jb));
        hashSet.add(Integer.valueOf(aje.zd));
        hashSet.add(Integer.valueOf(aje.hd));
        hashSet.add(Integer.valueOf(aje.yd));
        hashSet.add(Integer.valueOf(aje.xd));
        hashSet.add(Integer.valueOf(aje.wd));
        hashSet.add(Integer.valueOf(aje.ud));
        hashSet.add(Integer.valueOf(aje.td));
        hashSet.add(Integer.valueOf(aje.sd));
        hashSet.add(Integer.valueOf(aje.rd));
        hashSet.add(Integer.valueOf(aje.qd));
        hashSet.add(Integer.valueOf(aje.ka));
        hashSet.add(Integer.valueOf(aje.l7));
        hashSet.add(Integer.valueOf(aje.tb));
        hashSet.add(Integer.valueOf(aje.pd));
        hashSet.add(Integer.valueOf(aje.od));
        hashSet.add(Integer.valueOf(aje.Gb));
        hashSet.add(Integer.valueOf(aje.nd));
        hashSet.add(Integer.valueOf(aje.md));
        hashSet.add(Integer.valueOf(aje.ld));
        hashSet.add(Integer.valueOf(aje.Fb));
        hashSet.add(Integer.valueOf(aje.Eb));
        hashSet.add(Integer.valueOf(aje.kd));
        hashSet.add(Integer.valueOf(aje.jd));
        hashSet.add(Integer.valueOf(aje.Db));
        hashSet.add(Integer.valueOf(aje.ed));
        hashSet.add(Integer.valueOf(aje.dd));
        hashSet.add(Integer.valueOf(aje.zb));
        hashSet.add(Integer.valueOf(aje.yb));
        hashSet.add(Integer.valueOf(aje.xb));
        hashSet.add(Integer.valueOf(aje.wb));
        hashSet.add(Integer.valueOf(aje.vb));
        hashSet.add(Integer.valueOf(aje.ub));
        hashSet.add(Integer.valueOf(aje.Sc));
        hashSet.add(Integer.valueOf(aje.Qc));
        hashSet.add(Integer.valueOf(aje.Pc));
        hashSet.add(Integer.valueOf(aje.Xc));
        hashSet.add(Integer.valueOf(aje.Vc));
        hashSet.add(Integer.valueOf(aje.Uc));
        hashSet.add(Integer.valueOf(aje.mb));
        hashSet.add(Integer.valueOf(aje.lb));
        hashSet.add(Integer.valueOf(aje.Oc));
        hashSet.add(Integer.valueOf(aje.la));
        hashSet.add(Integer.valueOf(aje.i8));
        hashSet.add(Integer.valueOf(aje.h8));
        hashSet.add(Integer.valueOf(aje.g8));
        hashSet.add(Integer.valueOf(aje.f8));
        hashSet.add(Integer.valueOf(aje.e8));
        hashSet.add(Integer.valueOf(aje.d8));
        hashSet.add(Integer.valueOf(aje.c8));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.ad));
        hashSet.add(Integer.valueOf(aje.Zc));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.ja));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.v8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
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

    @Override
    public final void b0(ArrayList arrayList) {
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            rs1Var.f3();
            rs1Var.o8 = arrayList;
            rs1Var.p8 = true;
            rs1Var.invalidate();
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
        qzc qzcVar;
        yrb yrbVar;
        qzc qzcVar2;
        tub tubVar;
        int i;
        yrb yrbVar2;
        if ((this.j1 == null || z) && getParentActivity() != null) {
            FrameLayout frameLayout = this.j1;
            if (frameLayout == null) {
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                this.j1 = frameLayout2;
                frameLayout2.setVisibility(4);
                this.q1.addView(this.j1, 3, nqh.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.j1.setTranslationX(x7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.H0.R) {
                TextView textView = new TextView(getParentActivity());
                this.u2 = textView;
                textView.setText(ki6.M0(2131747779, null));
                this.u2.setTextSize(1, 14.0f);
                this.u2.setGravity(17);
                cke.X(this.u2, aje.Tc, getResourceProvider());
                Vb(nm.M(6.0f), this.u2);
                this.u2.setTypeface(nm.o());
                this.u2.setPadding(nm.M(10.0f), nm.M(2.0f), nm.M(10.0f), nm.M(3.0f));
                this.j1.addView(this.u2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (l8()) {
                r99 r99Var = new r99(getParentActivity(), this.k4, this.w4, this.j4, getResourceProvider());
                this.n1 = r99Var;
                Vb(nm.M(24.0f), r99Var);
                this.j1.addView(this.n1, nqh.e(-2, -2, 17));
            } else if (this.k4 == 6) {
                Activity parentActivity = getParentActivity();
                wrb wrbVar = this.i4;
                wie resourceProvider = getResourceProvider();
                t1 t1Var = new t1((byte) 3, parentActivity, false);
                t1Var.setOrientation(1);
                int i3 = aje.Tc;
                aje.u0(i3, resourceProvider);
                aje.t0(i3);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231102);
                t1Var.addView(imageView, nqh.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                cke.X(textView2, i3, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(nm.M(208.0f));
                textView2.setText(nm.X2(ki6.M0(2131752645, null)));
                t1Var.addView(textView2, nqh.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                cke.X(textView3, i3, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(nm.M(208.0f));
                String str2 = wrbVar.link;
                i61[] i61VarArr = i61.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(aje.X(503316480, 503316480, 5, 5));
                textView3.setPadding(nm.M(7.0f), 0, nm.M(7.0f), 0);
                textView3.setOnClickListener(new s(wrbVar, this, (byte) 26));
                t1Var.addView(textView3, nqh.t(-2, -2, 49, 17, 0, 17, 17));
                this.o1 = t1Var;
                Vb(nm.M(24.0f), t1Var);
                this.j1.addView(this.o1, nqh.e(-2, -2, 17));
            } else if ((this.ka != null && this.f != null && !this.n) || (this.z8 != null && a() != getUserConfig().e() && ((this.z8.contact_require_premium && !getUserConfig().p()) || this.z8.send_paid_messages_stars > o5b.v(this.currentAccount, false).m().amount))) {
                sb2 sb2Var = new sb2(getParentActivity(), this.currentAccount, this.ka, this.Na);
                this.l1 = sb2Var;
                Vb(nm.M(16.0f), sb2Var);
                od();
                this.l1.setListener(new gq1(this, (byte) 4));
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                this.k1 = linearLayout;
                linearLayout.setOrientation(1);
                this.k1.setGravity(17);
                this.k1.addView(this.l1, nqh.e(-2, -2, 17));
                this.j1.addView(this.k1, nqh.e(-1, -2, 17));
                rzc rzcVar = this.z8;
                if (rzcVar != null && (yrbVar2 = rzcVar.business_intro) != null) {
                    this.l1.c(yrbVar2.title, yrbVar2.description);
                    this.l1.setSticker(this.z8.business_intro.sticker);
                }
                nd();
            } else if (this.h == null) {
                if (this.B4 && this.k4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    pu1 pu1Var = this.q1;
                    wv1 wv1Var = this.Na;
                    LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
                    linearLayout2.setBackground(aje.f0(nm.M(18.0f), linearLayout2, pu1Var, wv1Var));
                    linearLayout2.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(12.0f));
                    linearLayout2.setOrientation(1);
                    cg0 cg0Var = new cg0(parentActivity2);
                    if (aje.h1(wv1Var)) {
                        i = aje.Da;
                    } else {
                        i = aje.Tc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    vs8.w(textView4, 1, 15.0f);
                    cke.X(textView4, i, wv1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(nm.M(210.0f));
                    textView4.setText(ki6.M0(2131754225, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    cke.X(textView5, i, wv1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(nm.M(160.0f));
                    textView5.setText(ki6.M0(2131743470, null));
                    linearLayout2.addView(cg0Var, nqh.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout2.addView(textView4, nqh.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout2.addView(textView5, nqh.r(-2, -2, 1));
                    TLRPC.Document W = sy6.e0(b6f.w0).W("🥳");
                    if (W != null) {
                        lob d = at3.d(W.thumbs, aje.W6, 0.2f, false);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        cg0Var.o(yt5.b(W), null, "tgs", d, null);
                    }
                    this.j1.addView(linearLayout2, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!u8() && this.k4 == 0 && (((qzcVar2 = this.f) != null && qzcVar2.self) || ((tubVar = this.e) != null && tubVar.creator && !pe2.V(tubVar)))) {
                    Activity parentActivity3 = getParentActivity();
                    pu1 pu1Var2 = this.q1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    w92 w92Var = new w92(parentActivity3, pu1Var2, i2, this.Na);
                    this.r1 = w92Var;
                    this.j1.addView(w92Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.r1.setStatusText(nm.X2(ki6.M0(2131749080, null)));
                    }
                } else {
                    if (u8() && this.k4 == 0) {
                        str = this.z4 ? ki6.M0(2131747795, null) : ki6.M0(2131747737, null);
                    } else if (this.k4 == 1) {
                        str = ki6.M0(2131747730, null);
                    } else {
                        qzc qzcVar3 = this.f;
                        if (qzcVar3 != null) {
                            long j = qzcVar3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && gj7.O2(qzcVar3)) {
                                str = ki6.M0(2131749191, null);
                            }
                        }
                        if (this.k4 != 8 && ((qzcVar = this.f) == null || qzcVar.self || qzcVar.deleted || this.n)) {
                            str = ki6.M0(2131747762, null);
                        }
                    }
                    if (str == null) {
                        sb2 sb2Var2 = new sb2(getParentActivity(), this.currentAccount, this.ka, this.Na);
                        this.l1 = sb2Var2;
                        Vb(nm.M(16.0f), sb2Var2);
                        od();
                        this.l1.setListener(new gq1(this, (byte) 5));
                        rzc rzcVar2 = this.z8;
                        if (rzcVar2 != null && (yrbVar = rzcVar2.business_intro) != null) {
                            this.l1.c(yrbVar.title, yrbVar.description);
                            this.l1.setSticker(this.z8.business_intro.sticker);
                        }
                        LinearLayout linearLayout3 = new LinearLayout(getParentActivity());
                        this.k1 = linearLayout3;
                        linearLayout3.setOrientation(1);
                        this.k1.setGravity(17);
                        this.k1.addView(this.l1, nqh.e(-2, -2, 17));
                        this.j1.addView(this.k1, nqh.e(-1, -2, 17));
                        nd();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.u2 = textView6;
                    textView6.setText(str);
                    this.u2.setTextSize(1, 14.0f);
                    this.u2.setGravity(17);
                    cke.X(this.u2, aje.Tc, getResourceProvider());
                    Vb(nm.M(30.0f), this.u2);
                    this.u2.setTypeface(nm.o());
                    this.u2.setPadding(nm.M(9.0f), nm.M(2.0f), nm.M(9.0f), nm.M(3.0f));
                    this.j1.addView(this.u2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.r1 = new w92(getParentActivity(), this.q1, 0, this.Na);
                int i4 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                w92 w92Var2 = this.r1;
                qzc qzcVar4 = this.f;
                if (i4 == 0) {
                    w92Var2.setStatusText(ki6.a0(null, null, 2131751056, n6f.k(qzcVar4, true)));
                } else {
                    w92Var2.setStatusText(ki6.a0(null, null, 2131751057, n6f.k(qzcVar4, true)));
                }
                this.j1.addView(this.r1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final ArrayList b7() {
        ku1 ku1Var = this.H0;
        if (ku1Var != null) {
            return ku1Var.T;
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
        kn0 kn0Var;
        a75 a75Var;
        an0 k;
        a12 a12Var;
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
                presentFragment(new yv1(bundle));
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
                lc(true, true);
                byte[] bArr = this.o4;
                String str2 = this.p4;
                rm1 rm1Var = new rm1(this, (byte) 0);
                int i6 = uj9.u1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    uj9.z0(currentAccount, parentActivity, a, false, false, arrayList, u41.b0(this), getResourceProvider(), bArr, str2, rm1Var);
                }
            } else if (this.k4 == 2) {
                finishFragment();
                lu1 lu1Var = this.w9;
                if (this.I0.getTag() == null) {
                    z4 = true;
                }
                lu1Var.f(true, z4);
            } else {
                qzc qzcVar = this.f;
                if (qzcVar != null) {
                    if (qzcVar.id == 489000) {
                        Xc(true);
                        return;
                    } else if (this.n) {
                        if (qzcVar.bot) {
                            String str3 = this.D8;
                            this.D8 = null;
                            getMessagesController().A5(new sm1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                        String M0 = ki6.M0(2131754018, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = M0;
                        alertDialog$Builder.j(ki6.M0(2131747396, null), new qm1(this, (byte) 2));
                        zeVar.V = ki6.M0(2131689472, null);
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        showDialog(zeVar);
                        return;
                    }
                }
                if (n6f.B(qzcVar)) {
                    Xc(true);
                    return;
                }
                qzc qzcVar2 = this.f;
                if (qzcVar2 != null && qzcVar2.bot && (str = this.D8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().T4(this.f, this.D8);
                    } else {
                        getSendMessagesHelper().q0(tfa.c("/start", this.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.D8 = null;
                    fd(false);
                    return;
                }
                if (pe2.T(this.e)) {
                    tub tubVar = this.e;
                    if (!(tubVar instanceof ywb)) {
                        if (!this.Db) {
                            if (pe2.r0(tubVar) && (!h8() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    lc(true, true);
                                    gj7.w1(this.currentAccount).j(this.e.id, b6f.h(this.currentAccount).f(), 0, null, null, true, new m00(this, (byte) 5), new y11(this, context, (byte) 11), null, h8());
                                    return;
                                }
                                kq1 kq1Var = this.i6;
                                if (kq1Var != null) {
                                    nm.r(kq1Var);
                                    this.i6 = null;
                                }
                                boolean h8 = h8();
                                lc(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new um1(this, h8, (byte) 0), null, null, h8);
                                yv7.e().k(yv7.R4, new Object[0]);
                                k7 k7Var = this.d2;
                                if (k7Var != null && (a12Var = this.f1) != null && a12Var.d(k7Var) && this.g2.getVisibility() != 8 && this.g2.getTag(2131296587) != null) {
                                    gj7.w1(this.currentAccount).c4.edit().putInt("dialog_bar_vis3" + this.q6, 3).commit();
                                    getNotificationCenter().k(yv7.S0, Long.valueOf(this.q6));
                                    return;
                                }
                                return;
                            } else if (h8() && this.Fb && this.e.in_news) {
                                this.Fb = false;
                                nm.r(this.Jb);
                                this.Ib = true;
                                W4(false, false, false);
                                return;
                            } else if (h8()) {
                                if (h8() && !this.Db && getParentActivity() != null) {
                                    boolean z5 = this.e.in_news;
                                    boolean t2 = getMessagesController().t2(this.q6, 0L, null);
                                    yxb yxbVar = (yxb) getMessagesController().W.f(this.q6);
                                    if (yxbVar != null && yxbVar.folder_id == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    t10 t10Var = this.Bb;
                                    if (t10Var == null || !((vta) t10Var.d).g(t10Var)) {
                                        n41 n41Var = this.Cb;
                                        if (n41Var != null) {
                                            if (n41Var.m) {
                                                n41Var.b();
                                            }
                                            this.Cb = null;
                                        }
                                        t10 t10Var2 = this.Bb;
                                        if (t10Var2 == null) {
                                            vta simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                d75 d75Var = this.O;
                                                if (d75Var != null) {
                                                    d75 d75Var2 = this.N;
                                                    if (d75Var2 == null) {
                                                        d75Var2 = d75Var;
                                                    }
                                                    a75 a75Var2 = new a75(d75Var2, d75Var);
                                                    kn0Var = new kn0(a75Var2, a75Var2, a75Var2);
                                                    kn0Var.k = true;
                                                    kn0Var.j = c7();
                                                    wff wffVar = this.p1;
                                                    yv1 yv1Var = this.Ma;
                                                    if (yv1Var == null) {
                                                        yv1Var = this;
                                                    }
                                                    pu1 pu1Var = yv1Var.q1;
                                                    kn0Var.h = wffVar;
                                                    kn0Var.i = pu1Var;
                                                    kn0Var.g = this.J;
                                                    a75Var = a75Var2;
                                                } else {
                                                    kn0Var = this.Q;
                                                    a75Var = null;
                                                }
                                                kn0 kn0Var2 = kn0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = ksg.k(this.Na);
                                                }
                                                t10Var2 = new t10(this.h1, new uq1(this), simpleMenuOverlay, kn0Var2, a75Var, k, this.x, this.Na);
                                                this.Bb = t10Var2;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) t10Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z5) {
                                            if (t2) {
                                                i3 = 2131232277;
                                                i4 = 2131752270;
                                            } else {
                                                i3 = 2131231518;
                                                i4 = 2131752348;
                                            }
                                            t10Var2.e(i3, ki6.M0(i4, null), false, new um1(this, t2, (byte) 1));
                                        }
                                        if (z5) {
                                            t10Var2.e(2131232036, ki6.M0(2131752466, null), false, new gn1(this, (byte) 7));
                                            t10Var2.e(2131232210, ki6.M0(2131752242, null), true, new gn1(this, (byte) 8));
                                        } else {
                                            if (z3) {
                                                i = 2131232424;
                                                i2 = 2131743364;
                                            } else {
                                                i = 2131232066;
                                                i2 = 2131754125;
                                            }
                                            t10Var2.e(i, ki6.M0(i2, null), false, new um1(this, z3, (byte) 2));
                                            t10Var2.e(2131232105, ki6.M0(2131752243, null), true, new gn1(this, (byte) 9));
                                        }
                                        vs1 vs1Var = (vs1) t10Var2.b;
                                        vta vtaVar = (vta) t10Var2.d;
                                        if (!vtaVar.g(t10Var2) && vs1Var.getContainer().isAttachedToWindow() && vs1Var.getContainer().getWidth() != 0) {
                                            t10Var2.w = null;
                                            vtaVar.setOnClosed(new nt0(t10Var2, (byte) 29));
                                            vtaVar.h(t10Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Xc(true);
                                return;
                            }
                        }
                        return;
                    }
                }
                vub vubVar = this.y8;
                if (vubVar != null && vubVar.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                tub tubVar2 = this.e;
                qzc qzcVar3 = this.f;
                if (this.h != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qk.r(this, false, tubVar2, qzcVar3, z2, true, false, z, new qm1(this, (byte) 3));
            }
        }
    }

    public final void ba() {
        if (this.Wc == null) {
            return;
        }
        lk5[] lk5VarArr = {lk5.V0(getParentActivity(), this, this.resourceProvider, new x0(this, lk5VarArr, (byte) 19))};
    }

    public final void bb(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.bb(java.util.ArrayList, boolean):void");
    }

    public final void bd() {
        Drawable q0;
        pu1 pu1Var = this.q1;
        if (pu1Var != null && this.La == null) {
            if (this.Na.h == null || pu1Var.getBackgroundImage() == null) {
                if (this.q1.getBackgroundImage() == null || nm.S1()) {
                    if (fna.B0) {
                        q0 = this.q1.getCompactBackground();
                    } else {
                        q0 = aje.q0();
                    }
                    pu1 pu1Var2 = this.q1;
                    if (!fna.B0) {
                        int i = aje.a;
                    }
                    pu1Var2.O(q0);
                }
            }
        }
    }

    public void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        tfa e = tfa.e(messageMedia, this.q6, this.K5, this.q4, null, null, z, i2);
        e.K = h7();
        e.S = j;
        e.T = t7();
        e.V = this.D5;
        getSendMessagesHelper().q0(e);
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
        vub vubVar = this.y8;
        if (vubVar != null && vubVar.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            nm.x1(getParentActivity().getCurrentFocus());
            gb6.j1(this, this.W1, this.X1, this.q6, false);
        }
        return z;
    }

    public final c65 c7() {
        yv1 yv1Var = this.Ma;
        if (yv1Var != null) {
            return yv1Var.c7();
        }
        return this.glassEngine;
    }

    public final void c9(ArrayList arrayList, long j, q2a q2aVar, boolean z, int i) {
        if (z) {
            vfa.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            nm.i3(new vp0(this, j, (byte) 3), 400L);
            q2aVar.dismiss();
        }
    }

    public final void ca(qzc qzcVar, TLRPC.EmojiStatus emojiStatus) {
        long j;
        xt8 xt8Var = new xt8(this, this.currentAccount, qzcVar, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            xt8Var.x2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        cg0 cg0Var = new cg0(getParentActivity());
        an anVar = new an(nm.M(160.0f), 4, cg0Var, false);
        cg0Var.setImageDrawable(anVar);
        cg0Var.addOnAttachStateChangeListener(new sq1(anVar, (byte) 0));
        anVar.j(j, false);
        xt8Var.y2 = true;
        xt8Var.v2 = cg0Var;
        showDialog(xt8Var);
    }

    @Override
    public final boolean canBeginSlide() {
        nve nveVar;
        x99 x99Var;
        sx1 sx1Var;
        if ((this.k4 != 5 || (!this.R6.isEmpty() && this.w4 != 0)) && (((nveVar = this.r0) == null || (nveVar.y <= 0.0f && !nveVar.f0)) && !this.H9 && !this.Pd.f && this.T9)) {
            rs1 rs1Var = this.e0;
            if (!rs1Var.x3 && ((!rs1Var.g1 || (sx1Var = rs1Var.i1) == null || sx1Var.getVisibility() != 0) && ((!rs1Var.N0() || !rs1Var.p0.w) && !e.hasSheets(rs1Var.H3) && this.wa == 0.0f && ((x99Var = this.Ga) == null || !x99Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb(View view, float f, float f2, boolean z) {
        xa7 xa7Var;
        int i;
        int i2;
        if (view instanceof od2) {
            od2 od2Var = (od2) view;
            xa7Var = od2Var.getMessageObject();
            od2Var.k1 = f;
            od2Var.l1 = f2;
            q97 q97Var = od2Var.sb;
            float f3 = od2Var.l1;
            q97Var.h = od2Var.getTranslationX() + f;
            q97Var.i = f3;
            q97Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof om1) {
            xa7Var = ((om1) view).getMessageObject();
        } else {
            xa7Var = null;
        }
        int j7 = j7(xa7Var);
        if ((xa7Var == null || ((i2 = xa7Var.D) != 30 && i2 != 18 && i2 != 25)) && j7 >= 2 && j7 != 20 && j7 != 21) {
            if (xa7Var == null || ((i = xa7Var.D) != 27 && i != 30 && !xa7Var.k5() && !xa7Var.D4() && !xa7.p3(xa7Var.k))) {
                J4(xa7Var, z, true);
                ad();
                Zd(false);
            }
        }
    }

    public final void cc(ArrayList arrayList, tub tubVar, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.v4 = tL_forumTopic;
        this.t4 = arrayList;
        xa7 xa7Var = (xa7) h50.g(1, arrayList);
        this.q4 = xa7Var;
        this.K5 = xa7Var;
        this.E4 = i2;
        this.F4 = i3;
        this.G4 = Math.max(1, i2);
        this.w4 = this.q4.j1();
        this.x4 = i;
        this.y4 = tubVar;
        if (tL_forumTopic != null) {
            z = true;
        } else {
            z = false;
        }
        this.B4 = z;
        xa7 xa7Var2 = this.K5;
        hfc hfcVar = xa7Var2.k.fwd_from;
        if (hfcVar != null && hfcVar.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.z4 = z2;
        if (z) {
            xa7Var2.p = true;
        }
        Ad();
        Sd(false);
        fd(false);
    }

    public final void cd() {
        qzc qzcVar;
        boolean z;
        if (this.n0 != null && (qzcVar = this.f) != null && this.h == null && qzcVar.bot) {
            xo6 xo6Var = this.C8;
            boolean z2 = false;
            if (xo6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < xo6Var.m(); i++) {
                    oqb oqbVar = (oqb) xo6Var.n(i);
                    for (int i2 = 0; i2 < oqbVar.commands.size(); i2++) {
                        lqb lqbVar = oqbVar.commands.get(i2);
                        if (lqbVar.command.toLowerCase().equals("help")) {
                            z3 = true;
                        } else if (lqbVar.command.toLowerCase().equals("settings")) {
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
            r7 r7Var = this.n0;
            if (z2) {
                r7Var.S(30);
            } else {
                r7Var.u(30);
            }
            r7 r7Var2 = this.n0;
            if (z) {
                r7Var2.S(31);
            } else {
                r7Var2.u(31);
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.createView(android.content.Context):android.view.View");
    }

    public final void d5() {
        od2 od2Var;
        zt1 zt1Var;
        int i;
        if (!this.bd && this.Y3 && this.E0.K && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.E0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.E0.getChildAt(childCount);
                    if (childAt instanceof od2) {
                        od2Var = (od2) childAt;
                        if (od2Var.getMessageObject() != null && od2Var.getMessageObject().k != null && od2Var.getMessageObject().k.video_processing_pending) {
                            if (od2Var.getCurrentPosition() != null) {
                                if (od2Var.getMessageObject() != null && (od2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = od2Var.getCurrentPosition().l;
                                    if (od2Var.getMessageObject().b4()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            od2Var.getLocationInWindow(iArr);
                            float timeY = od2Var.getTimeY() + iArr[1];
                            if (timeY >= nm.M(240.0f) && timeY <= (nm.q.y - nm.M(25.0f)) - nm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    od2Var = null;
                    break;
                }
            }
            if (od2Var != null) {
                this.bd = true;
                zt1 zt1Var2 = new zt1(this, getParentActivity());
                zt1Var2.r(true);
                zt1Var2.O = Layout.Alignment.ALIGN_CENTER;
                zt1Var2.d = 3500L;
                zt1Var2.a0 = true;
                zt1Var2.e = true;
                zt1Var2.h = nm.M(150.0f);
                zt1Var2.s(8.0f);
                this.U1 = zt1Var2;
                zt1Var2.v(ki6.M0(2131743047, null));
                this.U1.l(this.P, null);
                this.q1.addView(this.U1, nqh.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                od2Var.getLocationInWindow(iArr);
                this.V1 = od2Var.getTimeY() + iArr[1];
                this.U1.setTranslationY(((-zt1Var.getTop()) - nm.M(120.0f)) + this.V1);
                this.U1.q(0.0f, (od2Var.V9 / 2.0f) + (-nm.M(16.0f)) + iArr[0] + od2Var.X9);
                this.U1.y();
                return;
            }
            nm.r(new m00(this, (byte) 12));
            nm.i3(new m00(this, (byte) 12), 2000L);
        }
    }

    public final void d6() {
        if (this.b4 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.k4;
        if (i == 3) {
            tL_message.message = ki6.M0(2131745456, null);
        } else if (i == 9) {
            tL_message.message = ki6.M0(2131742239, null);
        } else {
            tL_message.message = ki6.M0(2131752614, null);
        }
        tL_message.id = 0;
        xa7 xa7Var = new xa7(this.currentAccount, tL_message, false, false);
        this.b4 = xa7Var;
        xa7Var.D = 10;
        xa7Var.U = ub2.b;
    }

    public final ra7 d7(long j) {
        return (ra7) this.U6.f(j);
    }

    public final boolean d8() {
        if (!pe2.c0(this.e) || this.B4) {
            if (pe2.p0(this.e) && b() == 0 && !this.m4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void d9(fx0 fx0Var, String str) {
        if (gj7.w1(this.currentAccount).V2(true)) {
            fx0Var.run();
            e21.o(getParentActivity(), str, false, null);
            return;
        }
        qk.l0(getParentActivity(), this.Na, str, true, new xo1((byte) 1, fx0Var, this, str));
    }

    public final void da(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        o5b v = o5b.v(this.currentAccount, false);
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
                File r0 = nm.r0(null, false);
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
                tg4.g(e, true);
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
                if (pe2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                eg8 eg8Var = new eg8(0, z, true, this);
                if (this.k4 == 9) {
                    eg8Var.M = (byte) 1;
                    eg8Var.N = true;
                } else {
                    tub tubVar = this.e;
                    if (tubVar != null && !pe2.N(tubVar) && this.e.slowmode_enabled) {
                        eg8Var.M = (byte) 10;
                        eg8Var.N = true;
                    } else {
                        if (this.M5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        eg8Var.M = b;
                        eg8Var.N = z2;
                    }
                }
                eg8Var.b0 = new pp6(this, (byte) 17);
                presentFragment(eg8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = nm.t0(false);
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
                    tg4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void dc(ViewGroup viewGroup) {
        if (this.n0 != null && !this.inPreviewMode && !this.yb && this.Ma == null && (this.fragmentView instanceof FrameLayout)) {
            d75 d75Var = this.O;
            if (d75Var != null) {
                d75 d75Var2 = this.N;
                if (d75Var2 == null) {
                    d75Var2 = d75Var;
                }
                a75 a75Var = new a75(d75Var2, d75Var);
                kn0 kn0Var = new kn0(a75Var, a75Var, a75Var);
                kn0Var.k = true;
                kn0Var.j = c7();
                kn0Var.h = this.p1;
                kn0Var.i = viewGroup;
                kn0Var.g = this.J;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.a1 = kn0Var;
                aVar.b1 = a75Var;
            }
            this.actionBar.setMenuRise(nm.M(8.0f));
            this.n0.setSubMenuOverlayProvider(new vm1(this, (byte) 0));
        }
    }

    public final void dd(as0 as0Var) {
        String charSequence;
        if (gj7.w1(this.currentAccount).o4.t()) {
            CharSequence text = as0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            eqh.b(charSequence, new ag(this, as0Var, text, (byte) 10), new ld1(as0Var, (byte) 6), false);
            return;
        }
        as0Var.setClickable(false);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        xa7 xa7Var;
        vfc vfcVar;
        xa7 xa7Var2;
        jr5 jr5Var;
        vub vubVar;
        rzc c2;
        qzc b2;
        boolean z;
        qzc b22;
        xr1 xr1Var;
        rs1 rs1Var;
        tub tubVar;
        nx3 editField;
        boolean z2;
        boolean z3;
        tcb tcbVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        rs1 rs1Var2;
        final yv1 yv1Var = this;
        if (i == yv7.C) {
            yv1Var.B6(objArr);
            return;
        }
        if (i == yv7.s4) {
            cs1 cs1Var = yv1Var.E0;
            if (cs1Var != null) {
                cs1Var.n1();
            }
            z97 z97Var = yv1Var.va;
            if (z97Var != null) {
                z97Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == yv7.H) {
                if (((Integer) objArr[0]).intValue() == yv1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        yv1Var.finishFragment();
                        jog.b(yv1Var.currentAccount);
                    }
                }
            } else if (i == yv7.y3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                w51 w51Var = yv1Var.c2;
                if (w51Var != null && w51Var.isShowing()) {
                    yv1Var.c2.V(true);
                }
                if (z2 && (rs1Var2 = yv1Var.e0) != null && rs1Var2.Z0()) {
                    yv1Var.e0.Q0(true);
                }
                if (objArr.length > 1) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                        final TLRPC.StickerSet stickerSet2 = ((TLRPC.TL_messages_stickerSet) obj2).set;
                        ?? tLObject = new TLObject();
                        tLObject.access_hash = stickerSet2.access_hash;
                        tLObject.id = stickerSet2.id;
                        if (objArr.length > 4) {
                            z3 = ((Boolean) objArr[4]).booleanValue();
                        } else {
                            z3 = false;
                        }
                        Dialog dialog = yv1Var.visibleDialog;
                        if ((dialog instanceof tcb) && (tL_messages_stickerSet = (tcbVar = (tcb) dialog).L1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            tcbVar.L1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (tcbVar.m1 != null) {
                                tcbVar.R0();
                                tcbVar.P0();
                                tcbVar.m1.f();
                            }
                            tcbVar.O0();
                            sy6.e0(tcbVar.a).t1(tcbVar.L1);
                            tcbVar.z0();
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
                                    u41 u41Var = new u41(tcbVar.c, yv1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744297;
                                    } else {
                                        i3 = 2131744298;
                                    }
                                    n41 q = u41Var.q(document, ki6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final tcb tcbVar2 = new tcb(yv1Var.getParentActivity(), yv1Var, tLObject, null, yv1Var.e0, yv1Var.Na);
                            final boolean z6 = z3;
                            yv1Var = this;
                            tcbVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    yv1.this.k9(objArr, tcbVar2, z6, stickerSet2);
                                }
                            });
                            yv1Var.showDialog(tcbVar2);
                        }
                    }
                }
            } else if (i == yv7.r4) {
                cs1 cs1Var2 = yv1Var.E0;
                if (cs1Var2 != null) {
                    cs1Var2.n1();
                }
                TextView textView = yv1Var.j3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    hua huaVar = yv1Var.W2[i5];
                    if (huaVar != null) {
                        huaVar.invalidate();
                    }
                }
                js1 js1Var = yv1Var.b2;
                if (js1Var != null) {
                    js1Var.getListView().n1();
                }
                ov ovVar = yv1Var.e4;
                if (ovVar != null) {
                    ovVar.n1();
                }
                UndoView undoView = yv1Var.R3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                rs1 rs1Var3 = yv1Var.e0;
                if (rs1Var3 != null && (editField = rs1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                ov1[] ov1VarArr = yv1Var.X2;
                ov1 ov1Var = ov1VarArr[0];
                if (ov1Var != null) {
                    ov1Var.invalidate();
                }
                ov1 ov1Var2 = ov1VarArr[1];
                if (ov1Var2 != null) {
                    ov1Var2.invalidate();
                }
            } else if (i == yv7.V1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == yv7.i1) {
                Long l = (Long) objArr[0];
                if (yv1Var.y8 != null && (tubVar = yv1Var.e) != null && tubVar.id == l.longValue()) {
                    yv1Var.y8.online_count = ((Integer) objArr[1]).intValue();
                    xr1 xr1Var2 = yv1Var.t1;
                    if (xr1Var2 != null) {
                        xr1Var2.m();
                        yv1Var.t1.n(false);
                    }
                }
            } else if (i == yv7.F) {
                if (((Long) objArr[0]).longValue() == yv1Var.q6 && (rs1Var = yv1Var.e0) != null) {
                    rs1Var.P2(false, true);
                }
            } else if (i == yv7.o3) {
                rs1 rs1Var4 = yv1Var.e0;
                if (rs1Var4 != null) {
                    rs1Var4.Q2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = gj7.A5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (yv1Var.e != null) {
                        tub O0 = yv1Var.getMessagesController().O0(Long.valueOf(yv1Var.e.id));
                        if (O0 != null) {
                            yv1Var.e = O0;
                        }
                    } else if (yv1Var.f != null && (b2 = yv1Var.getMessagesController().b2(Long.valueOf(yv1Var.f.id))) != null) {
                        yv1Var.f = b2;
                    }
                    yv1Var.Pd(true);
                }
                if (!yv1Var.u8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (yv1Var.e != null && (xr1Var = yv1Var.t1) != null) {
                        xr1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    yv1Var.u();
                    yv1Var.Zd(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && yv1Var.e != null) {
                    yv1Var.i8();
                    tub O02 = yv1Var.getMessagesController().O0(Long.valueOf(yv1Var.e.id));
                    if (O02 != null) {
                        yv1Var.e = O02;
                        yv1Var.i8();
                        z = !yv1Var.u8();
                        yv1Var.fd(false);
                        rs1 rs1Var5 = yv1Var.e0;
                        if (rs1Var5 != null) {
                            rs1Var5.S1(yv1Var.currentAccount, yv1Var.q6);
                        }
                        h64 h64Var = yv1Var.X3;
                        if (h64Var != null) {
                            h64Var.k();
                        }
                    }
                }
                qzc qzcVar = yv1Var.f;
                if (qzcVar != null && n6f.w(qzcVar) && (b22 = yv1Var.getMessagesController().b2(Long.valueOf(yv1Var.f.id))) != null) {
                    yv1Var.f = b22;
                }
                if (yv1Var.k2 != null) {
                    boolean O4 = yv1Var.O4();
                    nwe nweVar = yv1Var.k2;
                    if (nweVar.c != O4) {
                        nweVar.setTabsEnabled(O4);
                        if (yv1Var.r0 != null && !yv1Var.v8()) {
                            yv1Var.r0.d();
                        }
                        yv1Var.Wd();
                    }
                }
                xr1 xr1Var3 = yv1Var.t1;
                if (xr1Var3 != null && z) {
                    xr1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    yv1Var.Sd(true);
                }
                r7 r7Var = yv1Var.n0;
                if (r7Var != null) {
                    if (pe2.T(yv1Var.e) && !pe2.p0(yv1Var.e)) {
                        long j2 = yv1Var.e.linked_monoforum_id;
                        if (j2 != 0 && pe2.z(yv1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    r7Var.Q(70, z4);
                }
            } else if (i == 1) {
                tg4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!yv1Var.yb) {
                    if (longValue == yv1Var.q6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = yv1Var.k4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !yv1Var.isPaused && LaunchActivity.T() == yv1Var && yv1Var.C5 == null && !arrayList.isEmpty() && ((xa7) arrayList.get(0)).j1() < 0) {
                                int j1 = ((xa7) arrayList.get(0)).j1();
                                if (((xa7) arrayList.get(0)).k != null && ((xa7) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                yv1Var.Ka(j1, z5);
                            }
                            tg4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !yv1Var.Hd && yv1Var.f != null && yv1Var.a() != yv1Var.getUserConfig().e() && (c2 = yv1Var.getMessagesController().c2(yv1Var.f.id)) != null && c2.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    xa7 xa7Var3 = (xa7) arrayList.get(i4);
                                    if (xa7Var3.j1() > 0 && !xa7Var3.a4() && !xa7Var3.D4()) {
                                        yv1Var.Hd = true;
                                        yv1Var.getMessagesController().k3(yv1Var.f, yv1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            yv1Var.bb(arrayList, true);
                        }
                    } else if (pe2.T(yv1Var.e) && !yv1Var.e.megagroup && (vubVar = yv1Var.y8) != null && longValue == (-vubVar.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            xa7 xa7Var4 = (xa7) arrayList.get(i9);
                            if (xa7Var4.q4()) {
                                yv1Var.S6.put(xa7Var4.j1(), xa7Var4);
                            }
                        }
                        yv1Var.P5();
                    }
                    tg4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == yv7.E) {
                yv1Var.ia(true);
            } else if (i == yv7.D) {
                yv1Var.F4();
            } else if (i == yv7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == yv1Var.q6) {
                        yv1Var.finishFragment();
                    }
                } else if (nm.S1() && (jr5Var = yv1Var.parentLayout) != null && jr5Var.getFragmentStack().size() > 1) {
                    yv1Var.finishFragment();
                } else {
                    yv1Var.removeSelfFromStack(true);
                }
            } else if (i == yv7.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == yv1Var.a() && (booleanValue2 || yv1Var.parentLayout.getLastFragment() != yv1Var)) {
                    if (yv1Var.parentLayout.getLastFragment() == yv1Var) {
                        yv1Var.finishFragment();
                    } else {
                        yv1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = yv7.A;
                SparseArray[] sparseArrayArr = yv1Var.L6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    tub tubVar2 = yv1Var.e;
                    if (tubVar2 != null && tubVar2.id == longValue3 && (xa7Var2 = (xa7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && xa7Var2.H2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (yv1Var.N5) {
                            en1 en1Var = yv1Var.H4;
                            if (en1Var != null) {
                                nm.r(en1Var);
                                yv1Var.H4 = null;
                            }
                            xa7Var2.k.replies.read_max_id = intValue3;
                        } else {
                            en1 en1Var2 = new en1(yv1Var, xa7Var2, intValue3);
                            yv1Var.H4 = en1Var2;
                            nm.i3(en1Var2, 500L);
                        }
                    }
                } else if (i == yv7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    tub tubVar3 = yv1Var.e;
                    if (tubVar3 != null && tubVar3.id == longValue4 && (xa7Var = (xa7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (vfcVar = xa7Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        vfcVar.replies = num.intValue() + vfcVar.replies;
                        if (num.intValue() > 0) {
                            cic C1 = yv1Var.getMessagesController().C1(pe2.M(yv1Var.e, yv1Var.getMessagesController().P0(yv1Var.e.id), false));
                            int size3 = xa7Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (xa7.G1(xa7Var.k.replies.recent_repliers.get(i11)) == xa7.G1(C1)) {
                                    xa7Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            xa7Var.k.replies.recent_repliers.add(0, C1);
                        }
                        vfc vfcVar2 = xa7Var.k.replies;
                        if (vfcVar2.replies < 0) {
                            vfcVar2.replies = 0;
                        }
                    }
                } else {
                    int i12 = yv7.z;
                    int i13 = yv7.y;
                    if ((i == i13 || i == i12) && yv1Var.q6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = yv1Var.w4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = yv1Var.E4;
                            ArrayList arrayList2 = yv1Var.R6;
                            if (intValue4 > i14) {
                                yv1Var.E4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    xa7 xa7Var5 = (xa7) arrayList2.get(i15);
                                    int j12 = xa7Var5.j1();
                                    if (!xa7Var5.a4() && j12 > 0 && j12 <= yv1Var.E4) {
                                        if (!xa7Var5.S4()) {
                                            break;
                                        }
                                        xa7Var5.X5();
                                        ku1 ku1Var = yv1Var.H0;
                                        if (ku1Var != null) {
                                            ku1Var.H(xa7Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > yv1Var.F4) {
                                yv1Var.F4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    xa7 xa7Var6 = (xa7) arrayList2.get(i16);
                                    int j13 = xa7Var6.j1();
                                    if (xa7Var6.a4() && j13 > 0 && j13 <= yv1Var.F4) {
                                        if (!xa7Var6.S4()) {
                                            break;
                                        }
                                        xa7Var6.X5();
                                        ku1 ku1Var2 = yv1Var.H0;
                                        if (ku1Var2 != null) {
                                            ku1Var2.M(xa7Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        yv1Var.w6(i, objArr);
        yv1Var.x6(i, objArr);
        yv1Var.y6(i, objArr);
        yv1Var.z6(i, objArr);
        yv1Var.A6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        w51 w51Var = this.c2;
        if (w51Var != null && this.visibleDialog == w51Var) {
            w51Var.s1.r0(false);
            this.c2.d();
            this.c2.s1.A0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.c2 && dialog != this.Ka && !(dialog instanceof ny0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final tub e() {
        return this.e;
    }

    public final void e5(boolean z) {
        if (this.k7 == 0) {
            if (z && !this.l7.isEmpty()) {
                this.k7 = System.currentTimeMillis();
            } else {
                this.k7 = 1L;
            }
            r8();
            cs1 cs1Var = this.E0;
            if (cs1Var != null) {
                cs1Var.invalidate();
            }
        }
    }

    public final void e6() {
        if (this.c4 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = ki6.M0(2131742240, null);
        tL_message.id = 0;
        xa7 xa7Var = new xa7(this.currentAccount, tL_message, false, false);
        this.c4 = xa7Var;
        xa7Var.D = 10;
        xa7Var.U = ub2.b;
    }

    public final float e7() {
        yv1 yv1Var = this.Ma;
        if (yv1Var != null) {
            this = yv1Var;
        }
        ps1 ps1Var = this.I1;
        if (ps1Var == null) {
            return 0.0f;
        }
        return ps1Var.b;
    }

    public final boolean e8() {
        return n6f.w(this.f);
    }

    public final void e9(fx0 fx0Var, String str) {
        if (gj7.w1(this.currentAccount).V2(false)) {
            fx0Var.run();
            getParentActivity();
            e21.p(str);
            return;
        }
        qk.l0(getParentActivity(), this.Na, str, false, new xo1((byte) 0, fx0Var, this, str));
    }

    public final void ea(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = ki6.M0(2131745855, null);
        if (pe2.p0(this.e)) {
            i = 2131745859;
        } else {
            i = 2131745860;
        }
        SpannableStringBuilder X2 = nm.X2(ki6.a0(null, null, i, fj3.s(j)));
        if (l.longValue() > 0) {
            str = ki6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        qk.f0(parentActivity, M0, X2, str, ki6.M0(2131751740, null), new hp1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void eb(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.eb(int):void");
    }

    public final void ec() {
        nm.F3(5.0f, this.E0, null);
        oy0.APP_ERROR.a();
        rs1 rs1Var = this.e0;
        for (int i = 0; i < rs1Var.getChildCount(); i++) {
            nm.F3(5.0f, rs1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            nm.F3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void ed() {
        if (this.k2 == null) {
            return;
        }
        float d = this.w.d();
        this.k2.setSideMenuBackgroundMarginBottom(((this.Y.getInputBubbleHeight() + nm.M(9.0f)) - nm.M(5.0f)) + d);
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.extendActionMode(android.view.Menu):boolean");
    }

    public final void f5(CharSequence charSequence) {
        boolean z;
        j2d j2dVar;
        xa7 xa7Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        j2d j2dVar2;
        xa7 xa7Var2 = this.M5;
        if (xa7Var2 != null && (message = xa7Var2.k) != null && (messageMedia = message.media) != null && (j2dVar2 = messageMedia.webpage) != null && !(j2dVar2 instanceof l2d) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.C5 != null && xa7Var2 != null) {
            int i = xa7Var2.D;
            if ((i == 0 || i == 19) && (j2dVar = this.d6) != null) {
                String str = j2dVar.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            nm.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (bb7.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                    }
                }
                if (z) {
                    this.d6 = null;
                    rs1 rs1Var = this.e0;
                    if (rs1Var != null) {
                        rs1Var.P3 = null;
                        rs1Var.Q3 = true;
                    }
                    bb7 bb7Var = this.C5;
                    if (bb7Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = rs1Var.getFieldText();
                        xa7 xa7Var3 = this.K5;
                        if (xa7Var3 == this.q4) {
                            xa7Var = null;
                        } else {
                            xa7Var = xa7Var3;
                        }
                        bb7Var.e(i2, null, fieldText, xa7Var, this.I5, this.M5);
                    }
                    J6();
                    L6();
                }
            }
        }
    }

    public final boolean f6(android.view.View r90, boolean r91, boolean r92, float r93, float r94, boolean r95, boolean r96, boolean r97) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.f6(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final int f7(xa7 xa7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        od2 od2Var = this.R9;
        if (od2Var == null) {
            od2 od2Var2 = new od2(getParentActivity(), this.currentAccount, true, this.lb, this.Na);
            this.R9 = od2Var2;
            od2Var = od2Var2;
        }
        if (this.e == null && !n6f.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        od2Var.l6 = z2;
        od2 od2Var3 = this.R9;
        int i = this.k4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        od2Var3.n6 = z3;
        if (i == 3 && this.yb) {
            z4 = true;
        } else {
            z4 = false;
        }
        od2Var3.o6 = z4;
        qzc qzcVar = this.f;
        if (qzcVar != null && qzcVar.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        od2Var3.p6 = z5;
        if (pe2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        od2Var3.q6 = z6;
        this.R9.e7 = a8();
        this.R9.f7 = p8();
        this.R9.g7 = o8();
        return this.R9.s0(xa7Var, (ra7) this.U6.f(xa7Var.h1()), z);
    }

    public final boolean f8() {
        if (this.k4 == 1) {
            return true;
        }
        return false;
    }

    public final void f9(java.lang.String r9, defpackage.xa7 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.f9(java.lang.String, xa7, boolean):void");
    }

    public final void fa(long j, long j2) {
        o5b.v(this.currentAccount, false).z(j, j2, new po1(this, j, j2, (byte) 0));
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
                if ((eVar instanceof yv1) && ((yv1) eVar).q6 == this.E8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = fj3.B(this.E8);
                long j = this.E8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = fj3.D(j);
                    long j2 = this.E8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                H4();
                presentFragment(new yv1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void fc() {
        xa7 xa7Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.t6;
            if (xa7Var == null && sparseArrayArr[i].size() != 0) {
                xa7Var = (xa7) this.L6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.u6[i].clear();
            this.v6[i].clear();
        }
        if (getParentActivity() != null && xa7Var != null && ((xa7.e5(xa7Var.k) || xa7Var.t4()) && xa7Var.I0() != null)) {
            TLRPC.Document I0 = xa7Var.I0();
            og4.I(this.currentAccount);
            File M = og4.M(I0, null, false, true);
            TLRPC.Message message = xa7Var.k;
            if (message != null && message.attachPath != null && (M == null || !M.exists())) {
                M = new File(xa7Var.k.attachPath);
            }
            if (M != null && M.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!xa7.Y4(xa7Var.k) && !xa7Var.t4()) {
                    intent.setType(xa7Var.y1());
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
                        tg4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(M));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131745015, null)), 500);
            }
        }
        K7();
        zd(0, true);
        Zd(false);
        Md();
    }

    public final void fd(boolean r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.fd(boolean):void");
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        m8 m8Var = this.p9;
        if (m8Var != null) {
            m8Var.e = false;
            T5(true);
        }
    }

    @Override
    public final float g() {
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            return rs1Var.getVmButtonSlide();
        }
        return 0.0f;
    }

    public final void g5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.g5():void");
    }

    public boolean g8() {
        if (this.q1.getKeyboardHeight() > nm.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void g9(String str) {
        l.c(str, this.currentAccount, this.q1, null, this.Na);
    }

    public final void ga(ArrayList arrayList) {
        nwe nweVar;
        if (arrayList != null && (nweVar = this.k2) != null && nweVar.a0) {
            for (int i = 0; i < arrayList.size(); i++) {
                xa7 xa7Var = (xa7) arrayList.get(i);
                if (xa7Var != null && xa7Var.D == 36) {
                    TLRPC.MessageMedia s1 = xa7.s1(xa7Var.k);
                    ConcurrentHashMap concurrentHashMap = fyf.a;
                    if (s1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!xa7Var.X2) {
                            xa7Var.X2 = true;
                            xa7Var.o0(null);
                        }
                    }
                }
                if (xa7Var != null && fna.B0 && !xa7Var.b4() && xa7Var.h1() != 0 && !xa7Var.X2) {
                    xa7Var.X2 = true;
                    xa7Var.o0(null);
                }
            }
        }
    }

    public final void gb(int i, xa7 xa7Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = ki6.u(xa7Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(xa7Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        xa7 xa7Var2 = new xa7(this.currentAccount, tL_message, false, false);
        xa7Var2.D = 10;
        xa7Var2.U = ub2.b;
        xa7Var2.l0 = true;
        xa7Var2.m1 = A7(xa7Var.X);
        this.H0.T.add(i, xa7Var2);
    }

    public final void gc(int i, xa7 xa7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
        String M0 = ki6.M0(2131744976, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        qzc qzcVar = this.f;
        if (qzcVar != null) {
            if (qzcVar.bot) {
                zeVar.X = ki6.M0(2131754022, null);
            } else {
                String l = emb.l(new StringBuilder("+"), getUserConfig().f().phone, sf8.g());
                qzc qzcVar2 = this.f;
                zeVar.X = nm.X2(ki6.a0("AreYouSureShareMyContactInfoUser", null, 2131754020, l, hx2.m(0, qzcVar2.first_name, qzcVar2.last_name)));
            }
        } else {
            zeVar.X = ki6.M0(2131754023, null);
        }
        alertDialog$Builder.j(ki6.M0(2131745017, null), new tg(this, i, xa7Var, (byte) 3));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        showDialog(zeVar);
    }

    public final void gd() {
        fd(false);
    }

    @Override
    public final er5 getBackButtonState() {
        return er5.a;
    }

    @Override
    public final yw3 getEdgeToEdgeSupportMode() {
        return yw3.c;
    }

    @Override
    public final ne2 getGroupCall() {
        ne2 ne2Var;
        if (this.k4 == 0 && (ne2Var = this.v8) != null && (ne2Var.b instanceof j1c)) {
            return ne2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.k4 == 2) {
            ArrayList arrayList = this.R6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + nm.M(80.0f) + f7((xa7) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public wie getResourceProvider() {
        return this.Na;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        hua huaVar;
        hua huaVar2;
        View view;
        t54 t54Var;
        t54 t54Var2;
        t54 t54Var3;
        t54 t54Var4;
        t54 t54Var5;
        t54 t54Var6;
        t54 t54Var7;
        t54 t54Var8;
        t54 t54Var9;
        t54 t54Var10;
        t54 t54Var11;
        t54 t54Var12;
        View view2;
        if (this.B7) {
            return null;
        }
        int i = 0;
        if (this.Ja) {
            this.Ja = false;
            return null;
        }
        v20 v20Var = new v20(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.ye));
        arrayList.add(new eke(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.ze));
        arrayList.add(new eke(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ae));
        arrayList.add(new eke(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Be));
        m8();
        arrayList.add(new eke(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.A8));
        arrayList.add(new eke(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.y8));
        arrayList.add(new eke(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.z8));
        xr1 xr1Var = this.t1;
        if (xr1Var != null) {
            huaVar = xr1Var.getTitleTextView();
        } else {
            huaVar = null;
        }
        arrayList.add(new eke(huaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.u8));
        xr1 xr1Var2 = this.t1;
        if (xr1Var2 != null) {
            huaVar2 = xr1Var2.getTitleTextView();
        } else {
            huaVar2 = null;
        }
        int i2 = aje.v8;
        arrayList.add(new eke(huaVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        xr1 xr1Var3 = this.t1;
        if (xr1Var3 != null) {
            view = xr1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new eke(i2, view));
        arrayList.add(new eke(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.w8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = aje.x8;
        arrayList.add(new eke(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.r8));
        x97 x97Var = (x97) getThemedDrawable("drawableMsgIn");
        x97 x97Var2 = (x97) getThemedDrawable("drawableMsgInMedia");
        x97 x97Var3 = (x97) getThemedDrawable("drawableMsgInSelected");
        x97 x97Var4 = (x97) getThemedDrawable("drawableMsgInMediaSelected");
        x97 x97Var5 = (x97) getThemedDrawable("drawableMsgOut");
        x97 x97Var6 = (x97) getThemedDrawable("drawableMsgOutMedia");
        x97 x97Var7 = (x97) getThemedDrawable("drawableMsgOutSelected");
        x97 x97Var8 = (x97) getThemedDrawable("drawableMsgOutMediaSelected");
        if (x97Var != null) {
            Drawable[] drawableArr = x97Var.A;
            int i4 = aje.na;
            arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, drawableArr, (dke) null, i4));
            arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, x97Var2.A, (dke) null, i4));
            Drawable[] drawableArr2 = x97Var5.A;
            int i5 = aje.nb;
            arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, drawableArr2, (dke) null, i5));
            arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, x97Var6.A, (dke) null, i5));
        }
        if (!this.Na.q(false)) {
            arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, new Drawable[]{x97Var5, x97Var6}, (dke) null, aje.ob));
            arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, new Drawable[]{x97Var5, x97Var6}, (dke) null, aje.pb));
            arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, new Drawable[]{x97Var5, x97Var6}, (dke) null, aje.qb));
        }
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, new Drawable[]{x97Var7, x97Var8}, (dke) null, aje.Mc));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.bd));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.cd));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Hd));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Nb));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Pd));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Tb));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Qd));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Ub));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Vb));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.hc));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.jc));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.ic));
        arrayList.add(new eke(this.E0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.af));
        this.Na.getClass();
        us1 us1Var = this.k3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = aje.De;
        arrayList.add(new eke(us1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (dke) null, i6));
        arrayList.add(new eke(this.X, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (dke) null, i6));
        arrayList.add(new eke(this.e0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (dke) null, aje.Gl));
        arrayList.add(new eke(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ke));
        arrayList.add(new eke(this.e0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Le));
        arrayList.add(new eke(this.e0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (dke) null, aje.Vf));
        arrayList.add(new eke(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Yf));
        rs1 rs1Var = this.e0;
        int i7 = aje.Xf;
        arrayList.add(new eke(rs1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i7));
        arrayList.add(new eke(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i7));
        arrayList.add(new eke(this.e0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (dke) null, aje.Zf));
        arrayList.add(new eke(this.e0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (dke) null, aje.Of));
        arrayList.add(new eke(this.e0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, v20Var, aje.Rf));
        rs1 rs1Var2 = this.e0;
        if (rs1Var2 != null) {
            t54Var = rs1Var2.getEmojiView();
        } else {
            t54Var = null;
        }
        arrayList.add(new eke(t54Var, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.wf));
        rs1 rs1Var3 = this.e0;
        if (rs1Var3 != null) {
            t54Var2 = rs1Var3.getEmojiView();
        } else {
            t54Var2 = null;
        }
        arrayList.add(new eke(t54Var2, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.xf));
        rs1 rs1Var4 = this.e0;
        if (rs1Var4 != null) {
            t54Var3 = rs1Var4.getEmojiView();
        } else {
            t54Var3 = null;
        }
        arrayList.add(new eke(t54Var3, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.yf));
        rs1 rs1Var5 = this.e0;
        if (rs1Var5 != null) {
            t54Var4 = rs1Var5.getEmojiView();
        } else {
            t54Var4 = null;
        }
        arrayList.add(new eke(t54Var4, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.Af));
        rs1 rs1Var6 = this.e0;
        if (rs1Var6 != null) {
            t54Var5 = rs1Var6.getEmojiView();
        } else {
            t54Var5 = null;
        }
        arrayList.add(new eke(t54Var5, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.Bf));
        rs1 rs1Var7 = this.e0;
        if (rs1Var7 != null) {
            t54Var6 = rs1Var7.getEmojiView();
        } else {
            t54Var6 = null;
        }
        arrayList.add(new eke(t54Var6, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.Df));
        rs1 rs1Var8 = this.e0;
        if (rs1Var8 != null) {
            t54Var7 = rs1Var8.getEmojiView();
        } else {
            t54Var7 = null;
        }
        arrayList.add(new eke(t54Var7, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.Ef));
        rs1 rs1Var9 = this.e0;
        if (rs1Var9 != null) {
            t54Var8 = rs1Var9.getEmojiView();
        } else {
            t54Var8 = null;
        }
        arrayList.add(new eke(t54Var8, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.If));
        rs1 rs1Var10 = this.e0;
        if (rs1Var10 != null) {
            t54Var9 = rs1Var10.getEmojiView();
        } else {
            t54Var9 = null;
        }
        arrayList.add(new eke(t54Var9, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.zf));
        rs1 rs1Var11 = this.e0;
        if (rs1Var11 != null) {
            t54Var10 = rs1Var11.getEmojiView();
        } else {
            t54Var10 = null;
        }
        arrayList.add(new eke(t54Var10, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.vf));
        rs1 rs1Var12 = this.e0;
        if (rs1Var12 != null) {
            t54Var11 = rs1Var12.getEmojiView();
        } else {
            t54Var11 = null;
        }
        arrayList.add(new eke(t54Var11, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.Gf));
        rs1 rs1Var13 = this.e0;
        if (rs1Var13 != null) {
            t54Var12 = rs1Var13.getEmojiView();
        } else {
            t54Var12 = null;
        }
        arrayList.add(new eke(t54Var12, 0, new Class[]{t54.class}, (String[]) null, (Drawable[]) null, v20Var, aje.Cf));
        rs1 rs1Var14 = this.e0;
        if (rs1Var14 != null) {
            w0f trendingStickersAlert = rs1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.O());
            }
            arrayList.add(new eke((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.e0.getStickersArrowDrawable()}, (dke) null, aje.Fl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.R3;
            } else {
                view2 = this.S3;
            }
            arrayList.add(new eke(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.oj));
        }
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Jf));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Kf));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Lf));
        arrayList.add(new eke(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dke) null, aje.p7));
        arrayList.add(new eke(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (dke) null, aje.o7));
        arrayList.add(new eke(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (dke) null, aje.u7));
        arrayList.add(new eke(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dke) null, aje.s7));
        arrayList.add(new eke(this.S2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.X5));
        NumberTextView numberTextView = this.Y2;
        int i9 = aje.Qe;
        arrayList.add(new eke(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i9));
        ImageView imageView = this.l3;
        int i10 = aje.t8;
        arrayList.add(new eke(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i10));
        arrayList.add(new eke(this.m3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i10));
        arrayList.add(new eke(this.r1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Tc));
        arrayList.add(new eke(this.E0, 131072, new Class[]{ug2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (dke) null, aje.rf));
        zc zcVar = this.W;
        int i11 = aje.Wc;
        arrayList.add(new eke(zcVar, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i11));
        arrayList.add(new eke(this.u2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i11));
        arrayList.add(new eke(this.r1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i11));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.E6));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Gc));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.fg));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.gg));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ch));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Dh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Eh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Fh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Gh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Hh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ih));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Jh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Kh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Lh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Mh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Nh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Oh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Rh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Sh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Th));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ph));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Qh));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.U6));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Dc));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.lk));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.nk));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.mk));
        int i12 = aje.ok;
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i12));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i12));
        t02 t02Var = this.Oa;
        if (t02Var != null) {
            arrayList.add(new eke((TextView) t02Var.i, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i9));
            arrayList.add(new eke((ImageView) t02Var.j, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Oe));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((eke) obj).n = this.Na;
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
        return aje.W0(str);
    }

    public final void h5(boolean z) {
        vub vubVar;
        String str;
        ne2 ne2Var = this.v8;
        if (ne2Var != null && (((str = this.F8) != null || this.G8) && this.k6)) {
            yhf.l(this.e, str, this.x8, Boolean.valueOf(!ne2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.F8 = null;
            this.G8 = false;
            return;
        }
        if (this.F8 != null && z && (vubVar = this.y8) != null && vubVar.call == null && this.fragmentView != null && getParentActivity() != null) {
            du2.v(null, 2131748552, u41.b0(this), 2131624098, 36);
            this.F8 = null;
        }
        this.w8 = !this.k6;
    }

    public final km8 h6(View view, zj1 zj1Var) {
        kn0 kn0Var;
        a75 a75Var;
        an0 k;
        vta simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        d75 d75Var = this.O;
        if (d75Var != null) {
            d75 d75Var2 = this.N;
            if (d75Var2 == null) {
                d75Var2 = d75Var;
            }
            a75 a75Var2 = new a75(d75Var2, d75Var);
            kn0Var = new kn0(a75Var2, a75Var2, a75Var2);
            kn0Var.k = true;
            kn0Var.j = c7();
            wff wffVar = this.p1;
            yv1 yv1Var = this.Ma;
            if (yv1Var == null) {
                yv1Var = this;
            }
            pu1 pu1Var = yv1Var.q1;
            kn0Var.h = wffVar;
            kn0Var.i = pu1Var;
            kn0Var.g = this.J;
            a75Var = a75Var2;
        } else {
            kn0Var = this.Q;
            a75Var = null;
        }
        kn0 kn0Var2 = kn0Var;
        if (kn0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = ksg.k(this.Na);
        }
        return new km8(getParentActivity(), view, zj1Var, simpleMenuOverlay, kn0Var2, a75Var, k, this.x, this.Na);
    }

    public final fda h7() {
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
        return new fda(obj);
    }

    public final boolean h8() {
        if (pe2.V(this.e) && !u8() && this.k4 == 0 && getMessagesController().K3()) {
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
            intent.putExtra("sms_body", hx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void ha() {
        this.W4 = true;
        if (this.J6) {
            xl7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new p50(messagesStorage, b(), this.q6, new mo1(this, (byte) 1), (byte) 11));
            return;
        }
        xl7 messagesStorage2 = getMessagesStorage();
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(this.q6);
        tLMethod.limit = 1;
        if (this.B4) {
            tLMethod.top_msg_id = (int) this.w4;
            tLMethod.flags |= 1;
        }
        tLMethod.add_offset = this.I6 - 1;
        getConnectionsManager().sendRequest(tLMethod, new wm(this, messagesStorage2, (byte) 15));
    }

    public final void hb(Bundle bundle, xa7 xa7Var) {
        cic cicVar;
        tub tubVar = this.e;
        if (tubVar != null && pe2.V(tubVar) && !pe2.p0(this.e)) {
            tub tubVar2 = this.e;
            if (tubVar2.broadcast_messages_allowed && tubVar2.linked_monoforum_id != 0 && getMessagesController().O0(Long.valueOf(this.e.linked_monoforum_id)) != null && !pe2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                gj7 messagesController = getMessagesController();
                tub tubVar3 = this.e;
                long j = tubVar3.id;
                long j2 = tubVar3.linked_monoforum_id;
                ConcurrentHashMap concurrentHashMap = messagesController.f;
                concurrentHashMap.put(Long.valueOf(j), Long.valueOf(j2));
                concurrentHashMap.put(Long.valueOf(j2), Long.valueOf(j));
                bundle.putLong("reply_to_channel_direct", -this.e.linked_monoforum_id);
                return;
            }
        }
        TLRPC.Message message = xa7Var.k;
        if (message != null) {
            cicVar = message.from_id;
        } else {
            cicVar = null;
        }
        long n = fj3.n(cicVar);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final boolean hc() {
        if (d8() && this.K5 == null && this.M5 == null) {
            if (this.k4 != 8 && d8() && this.e != null) {
                TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.e.id, 1L);
                if (this.k4 != 8) {
                    if (g != null) {
                        if (g.closed && !pe2.i(this.currentAccount, this.e, g)) {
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

    public final void hd() {
        float f;
        int i;
        float f2;
        s31 s31Var;
        ct1 ct1Var;
        rs1 rs1Var;
        if (this.ma && this.E0 != null) {
            if (this.Ya <= 0 || this.nb != 0.0f) {
                float B7 = B7(nm.M(7.0f));
                if (this.Qb) {
                    f = nm.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(B7, f);
                bt1 bt1Var = this.H1;
                if (bt1Var != null) {
                    i = nm.M(bt1Var.I * 35.0f);
                } else {
                    i = 0;
                }
                float e7 = (e7() * nm.M(43.0f)) + max + i;
                float f3 = this.Y9;
                this.Z9 = e7;
                this.Y9 = C7(jwe.a) + nm.M(4.0f) + this.ba + e7;
                if (this.actionBar.getVisibility() == 0 || this.Ma != null) {
                    this.Y9 += this.actionBar.getMeasuredHeight();
                }
                this.aa = 0;
                this.Y9 = this.Y9 + this.jb + this.ca;
                if (this.nb != 0.0f && (rs1Var = this.e0) != null && rs1Var.getVisibility() == 0) {
                    float f4 = this.Y9;
                    f2 = this.nb * (this.e0.getMeasuredHeight() - nm.M(44.0f));
                    this.Y9 = f4 - f2;
                } else {
                    f2 = 0.0f;
                }
                om1 om1Var = this.s3;
                if (om1Var != null) {
                    om1Var.setTranslationY(((this.E0.getTranslationY() + this.Y9) + this.ja) - nm.M(30.0f));
                    float f5 = this.Y9;
                    float f6 = this.ja;
                    this.Y9 = f5 + f6;
                    this.aa = (int) (this.aa + f6);
                }
                is1 is1Var = this.q3;
                if (is1Var != null) {
                    is1Var.setTranslationY((((this.E0.getTranslationY() - f2) + this.Y9) + this.da) - nm.M(4.0f));
                    ld();
                }
                md();
                cs1 cs1Var = this.E0;
                if (cs1Var != null && this.G0 != null && this.H0 != null) {
                    int paddingTop = cs1Var.getPaddingTop();
                    int paddingBottom = this.E0.getPaddingBottom();
                    G5();
                    if (this.E0.getPaddingTop() != paddingTop || this.E0.getPaddingBottom() != paddingBottom) {
                        Y7();
                    }
                    this.E0.setTopGlowOffset((int) ((this.Y9 - this.aa) - nm.M(4.0f)));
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
                                if (childAt instanceof od2) {
                                    od2 od2Var = (od2) childAt;
                                    if (od2Var.getMessageObject() != null && od2Var.getMessageObject().j1() == this.ga) {
                                        float f7 = this.Y9;
                                        float min = Math.min(f7 - f3, (f7 - childAt.getY()) - od2Var.getVoiceHeaderTop());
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
                    if (!u8() && !this.W4 && this.Nb == 0 && this.i8 != null && this.E0 != null && ((ct1Var = this.i2) == null || ct1Var.getVisibility() != 0)) {
                        this.E0.scrollBy(0, (int) (f3 - this.Y9));
                    }
                }
                this.ma = false;
                n41 n41Var = n41.x;
                if (n41Var != null && (s31Var = n41Var.e) != null) {
                    s31Var.updatePosition();
                }
                G5();
            }
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        xa7 xa7Var = this.q4;
        if (xa7Var != null && xa7Var.R1() == 0 && pe2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public qzc i() {
        return this.f;
    }

    public final void i5() {
        vub P0;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        if (this.R1 == null && pe2.n0(this.e) && (P0 = getMessagesController().P0(this.e.id)) != null && this.e0 != null && getParentActivity() != null && (stickerSet = P0.emojiset) != null) {
            vs1 vs1Var = this.h1;
            if (vs1Var == null || vs1Var.getVisibility() != 0) {
                an5 an5Var = an5.n;
                if (an5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (b0 = getMediaDataController().b0(stickerSet)) != null && !b0.documents.isEmpty()) {
                        j = b0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        an5Var.b();
                        ym5 ym5Var = new ym5(getParentActivity(), 3);
                        this.R1 = ym5Var;
                        ym5Var.j(true);
                        this.R1.r(true);
                        ym5 ym5Var2 = this.R1;
                        ym5Var2.O = Layout.Alignment.ALIGN_CENTER;
                        ym5Var2.s(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new nn(j, this.R1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new a3f(nm.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.R1.v(nm.L2(ki6.M0(2131749084, null), spannableStringBuilder, "%s"));
                        ym5 ym5Var3 = this.R1;
                        ym5Var3.h = ym5.a(ym5Var3.getText(), this.R1.getTextPaint());
                        ym5 ym5Var4 = this.R1;
                        ym5Var4.d = -1L;
                        ym5Var4.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
                        this.R1.l(this.P, null);
                        nm.i3(new kq1(this, (byte) 6), 300L);
                    }
                }
            }
        }
    }

    public final void i6() {
        if (this.h == null && this.Q2 == null && getParentActivity() != null) {
            ot1 ot1Var = new ot1(this, getParentActivity());
            this.Q2 = ot1Var;
            ot1Var.setTag(1);
            this.f1.addView(this.Q2, nqh.o(-1, 48));
            this.f1.i(1, this.Q2);
            this.f1.h(this.Q2);
            this.Q2.setOnClickListener(new wm1(this, (byte) 11));
            this.Q2.setEnabled(!isInPreviewMode());
            this.Q2.setBackground(aje.L0(false));
            sm8 sm8Var = new sm8(getParentActivity(), this.Na);
            this.S2 = sm8Var;
            this.Q2.addView(sm8Var, nqh.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.Q2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.Y2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.Y2.setTextColor(getThemedColor(aje.Qe));
            this.Y2.setTypeface(nm.o());
            this.Q2.addView(this.Y2, nqh.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                xv1 xv1Var = new xv1(this, getParentActivity());
                xv1[] xv1VarArr = this.V2;
                xv1VarArr[i] = xv1Var;
                xv1Var.setTextSize(14);
                cke.W(xv1VarArr[i], aje.Qe, getResourceProvider());
                xv1VarArr[i].setTypeface(nm.o());
                this.Q2.addView(xv1VarArr[i], nqh.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                pt1 pt1Var = new pt1((byte) 0, getParentActivity(), this);
                hua[] huaVarArr = this.W2;
                huaVarArr[i] = pt1Var;
                pt1Var.setTextSize(14);
                cke.W(huaVarArr[i], aje.Re, getResourceProvider());
                this.Q2.addView(huaVarArr[i], nqh.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                ov1 ov1Var = new ov1(this, getParentActivity());
                ov1[] ov1VarArr = this.X2;
                ov1VarArr[i] = ov1Var;
                this.Q2.addView(ov1Var, nqh.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                qt1 qt1Var = new qt1(getParentActivity());
                cg0[] cg0VarArr = this.U2;
                cg0VarArr[i] = qt1Var;
                qt1Var.setBlurAllowed(true);
                cg0VarArr[i].setRoundRadius(nm.M(2.0f));
                this.Q2.addView(cg0VarArr[i], nqh.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    xv1VarArr[i].setVisibility(4);
                    ov1VarArr[i].setVisibility(4);
                    huaVarArr[i].setVisibility(4);
                    cg0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.e3 = imageView;
            imageView.setImageResource(2131232312);
            ImageView imageView2 = this.e3;
            int i2 = aje.Oe;
            wie resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cke.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.e3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.e3.setContentDescription(ki6.M0(2131754718, null));
            this.e3.setVisibility(4);
            this.e3.setAlpha(0.0f);
            this.e3.setScaleX(0.4f);
            this.e3.setScaleY(0.4f);
            ImageView imageView4 = this.e3;
            int i3 = aje.r7;
            cke.R(imageView4, aje.d0(getThemedColor(i3) & 436207615, 1, -1), null, cke.g(i3, 25), getResourceProvider());
            this.Q2.addView(this.e3, nqh.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.e3.setOnClickListener(new wm1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.c3 = imageView5;
            imageView5.setImageResource(2131231997);
            cke.s(this.c3, i2, getResourceProvider(), mode);
            this.c3.setScaleType(scaleType);
            this.c3.setVisibility(8);
            this.c3.setContentDescription(ki6.M0(2131751964, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Na);
            this.d3 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.d3.setSize(nm.M(16.0f));
            this.d3.setStrokeWidth(2.0f);
            this.d3.setProgressColor(getThemedColor(aje.Pe));
            this.Q2.addView(this.d3, nqh.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            cke.R(this.c3, aje.d0(getThemedColor(i3) & 436207615, 1, nm.M(14.0f)), null, cke.g(i3, 25), getResourceProvider());
            this.Q2.addView(this.c3, nqh.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.c3.setOnClickListener(new wm1(this, (byte) 13));
            yd(false);
        }
    }

    public final boolean i8() {
        if (this.e != null) {
            return getMessagesController().q2(this.e);
        }
        gj7 messagesController = getMessagesController();
        rzc rzcVar = this.z8;
        messagesController.getClass();
        return gj7.U2(rzcVar);
    }

    public final void i9(TLRPC.ReactionCount reactionCount) {
        T5(true);
        r4a.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Na);
    }

    public final void ia(boolean z) {
        tub tubVar;
        if (this.Qa == null && (tubVar = this.e) != null && pe2.k(tubVar) && this.e0 != null && !pe2.p0(this.e)) {
            o6d P1 = getMessagesController().P1(this.q6, false);
            this.Qa = P1;
            if (P1 != null) {
                this.e0.P2(false, z);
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

    public final void ic(View view) {
        String str;
        kn0 kn0Var;
        a75 a75Var;
        an0 k;
        if (getParentActivity() != null && this.e0 != null) {
            bd bdVar = this.xc;
            if (bdVar == null || !bdVar.c.g(bdVar)) {
                un2 un2Var = this.yc;
                if (un2Var == null) {
                    vta simpleMenuOverlay = getSimpleMenuOverlay();
                    if (simpleMenuOverlay != null) {
                        d75 d75Var = this.O;
                        if (d75Var != null) {
                            d75 d75Var2 = this.N;
                            if (d75Var2 == null) {
                                d75Var2 = d75Var;
                            }
                            a75 a75Var2 = new a75(d75Var2, d75Var);
                            kn0Var = new kn0(a75Var2, a75Var2, a75Var2);
                            kn0Var.k = true;
                            kn0Var.j = c7();
                            wff wffVar = this.p1;
                            yv1 yv1Var = this.Ma;
                            if (yv1Var == null) {
                                yv1Var = this;
                            }
                            pu1 pu1Var = yv1Var.q1;
                            kn0Var.h = wffVar;
                            kn0Var.i = pu1Var;
                            kn0Var.g = this.J;
                            a75Var = a75Var2;
                        } else {
                            kn0Var = this.Q;
                            a75Var = null;
                        }
                        kn0 kn0Var2 = kn0Var;
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                            k = this.actionBar.getMenuGlassColorProvider();
                        } else {
                            k = ksg.k(this.Na);
                        }
                        un2 un2Var2 = new un2(simpleMenuOverlay, kn0Var2, a75Var, k, this.x, (byte) 1);
                        this.yc = un2Var2;
                        un2Var = un2Var2;
                    } else {
                        return;
                    }
                }
                bd bdVar2 = this.xc;
                if (bdVar2 == null || bdVar2.b != view) {
                    bdVar2 = new bd(this.currentAccount, view, un2Var, this.Na);
                    this.xc = bdVar2;
                }
                View view2 = bdVar2.b;
                vta vtaVar = bdVar2.c;
                if (!vtaVar.g(bdVar2) && view2.isAttachedToWindow() && view2.getWidth() != 0) {
                    ArrayList arrayList = bdVar2.Q;
                    xc xcVar = bdVar2.H;
                    nc ncVar = bdVar2.y;
                    e5d e5dVar = ncVar.d;
                    if (e5dVar != null && !TextUtils.isEmpty(e5dVar.active_provider)) {
                        bdVar2.P = null;
                        if (!TextUtils.equals(bdVar2.I, e5dVar.active_provider)) {
                            bdVar2.I = e5dVar.active_provider;
                            arrayList.clear();
                            bdVar2.K = "";
                            xcVar.a.setText("");
                            bdVar2.o(true);
                        } else if (!TextUtils.isEmpty(bdVar2.K)) {
                            bdVar2.K = "";
                            xcVar.a.setText("");
                            bdVar2.o(true);
                        } else if (bdVar2.J.isEmpty() && !bdVar2.N) {
                            bdVar2.o(true);
                        }
                        ArrayList arrayList2 = bdVar2.T;
                        arrayList2.clear();
                        e5d e5dVar2 = ncVar.d;
                        ArrayList e = ncVar.e(bdVar2.I);
                        if (e5dVar2 != null && !TextUtils.isEmpty(e5dVar2.model)) {
                            x4d e2 = bd.e(e5dVar2.model, arrayList);
                            ?? r10 = e2;
                            if (e2 == null) {
                                r10 = bd.e(e5dVar2.model, e);
                            }
                            if (r10 == 0) {
                                r10 = new TLObject();
                                r10.id = e5dVar2.model;
                                if (TextUtils.isEmpty(e5dVar2.model_name)) {
                                    str = e5dVar2.model;
                                } else {
                                    str = e5dVar2.model_name;
                                }
                                r10.name = str;
                                r10.effort_supported = e5dVar2.effort_supported;
                            }
                            arrayList2.add(r10);
                        }
                        int size = e.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = e.get(i);
                            i++;
                            x4d x4dVar = (x4d) obj;
                            if (arrayList2.size() >= 4) {
                                break;
                            } else if (bd.e(x4dVar.id, arrayList2) == null) {
                                arrayList2.add(x4dVar);
                            }
                        }
                        xcVar.c();
                        xcVar.d(false);
                        xcVar.b.B0(0);
                        vtaVar.setOnClosed(null);
                        vtaVar.h(bdVar2, null, bdVar2.f);
                    }
                }
            }
        }
    }

    public final void id(od2 od2Var, int i) {
        xa7 xa7Var;
        boolean z;
        boolean z2;
        int i2;
        ArrayList G = this.H0.G();
        ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
        oa7 currentPosition = od2Var.getCurrentPosition();
        boolean z3 = false;
        if (i >= 0 && currentMessagesGroup != null && currentPosition != null && !currentMessagesGroup.n && !currentMessagesGroup.i && (currentPosition.l & 4) != 0) {
            i += Math.max(0, currentMessagesGroup.e.indexOf(currentPosition));
        }
        if (i >= 0 && (i2 = i + 1) < G.size()) {
            xa7Var = (xa7) G.get(i2);
        } else {
            xa7Var = null;
        }
        if (xa7Var != null && !xa7Var.l0 && xa7Var.b4()) {
            z = true;
        } else {
            z = false;
        }
        od2Var.setCompactAfterOwn(z);
        if (xa7Var != null && !xa7Var.l0 && !(xa7Var.k instanceof TLRPC.TL_messageService)) {
            z2 = false;
        } else {
            z2 = true;
        }
        od2Var.setCompactAfterService(z2);
        if (xa7Var != null && xa7Var.D == 6) {
            z3 = true;
        }
        od2Var.setCompactAfterUnread(z3);
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int v0;
        if (m8()) {
            wie resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                v0 = resourceProvider.f(aje.q8);
            } else {
                v0 = aje.v0(null, aje.q8, true);
            }
            if (ro2.h(v0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = aje.I.o();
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
        nve nveVar;
        mt1 mt1Var;
        x99 x99Var;
        if ((this.k4 == 5 && (this.R6.isEmpty() || this.w4 == 0)) || (((nveVar = this.r0) != null && (nveVar.y > 0.0f || nveVar.f0)) || this.H9 || this.Pd.f || !this.T9 || (((mt1Var = this.ob) != null && mt1Var.s) || ((x99Var = this.Ga) != null && x99Var.a())))) {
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
                long i1 = ((xa7) arrayList.get(i3)).i1();
                if (j != i1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((xa7) arrayList.remove(i2));
                        }
                        Collections.sort(arrayList2, new ua((byte) 22));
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
                    arrayList3.add((xa7) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void j6() {
        int i;
        int i2;
        if (this.k3 == null && getParentActivity() != null) {
            us1 us1Var = new us1(this, getParentActivity(), (byte) 1);
            this.k3 = us1Var;
            us1Var.setClickable(false);
            this.k3.setWillNotDraw(false);
            this.Sd.s(4, false, false);
            this.k3.setClipToPadding(false);
            vo voVar = new vo(getParentActivity(), true, true, true);
            this.n3 = voVar;
            h63 h63Var = h63.h;
            voVar.b(0.25f, 280L, h63Var);
            this.n3.setTextSize(nm.M(15.0f));
            this.n3.setTypeface(nm.o());
            cke.U(this.n3, aje.kf, getResourceProvider());
            this.n3.setGravity(3);
            this.k3.addView(this.n3, nqh.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.a0.addView(this.k3, nqh.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            vo voVar2 = new vo(getParentActivity(), true, false, true);
            this.o3 = voVar2;
            voVar2.b(0.0f, 420L, h63Var);
            this.o3.setScaleProperty(0.7f);
            this.o3.setTextSize(nm.M(15.0f));
            this.o3.setGravity(5);
            this.o3.setTypeface(nm.o());
            cke.U(this.o3, aje.i6, getResourceProvider());
            vo voVar3 = this.o3;
            if (this.Pd.f) {
                i = 2131745380;
            } else {
                i = 2131745379;
            }
            voVar3.setText(ki6.M0(i, null));
            vo voVar4 = this.o3;
            voVar4.n = false;
            voVar4.setPadding(nm.M(15.33f), 0, nm.M(15.33f), 0);
            this.o3.setOnClickListener(new wm1(this, (byte) 2));
            this.o3.setAlpha(0.5f);
            this.o3.setClickable(false);
            this.k3.addView(this.o3, nqh.e(-2, -1, 117));
            vo voVar5 = new vo(getParentActivity(), true, true, true);
            this.p3 = voVar5;
            voVar5.setGravity(17);
            this.p3.setTypeface(nm.o());
            cke.U(this.p3, aje.mf, getResourceProvider());
            this.p3.setTextSize(nm.M(15.0f));
            vo voVar6 = this.p3;
            int i3 = aje.X5;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = aje.c6;
            cke.R(voVar6, aje.e0(themedColor, aje.s(themedColor2, getThemedColor(i4))), cke.M(i3), cke.p(i3, i4), getResourceProvider());
            vo voVar7 = this.p3;
            if (this.H0.R) {
                i2 = 2131745445;
            } else {
                i2 = 2131745428;
            }
            voVar7.setText(ki6.M0(i2, null));
            this.p3.setOnClickListener(new wm1(this, (byte) 3));
            this.p3.setVisibility(8);
            this.p3.setAlpha(0.0f);
            this.k3.addView(this.p3, nqh.e(-1, -1, 119));
            tub tubVar = this.e;
            if (tubVar != null && ((!pe2.T(tubVar) || this.e.megagroup) && this.k4 != 7 && !pe2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.m3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.m3.setImageResource(2131232432);
                cke.s(this.m3, aje.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.m3;
                int i5 = aje.t8;
                cke.R(imageView2, aje.d0(getThemedColor(i5), 1, -1), null, cke.M(i5), getResourceProvider());
                this.k3.addView(this.m3, nqh.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.m3.setOnClickListener(new wm1(this, (byte) 4));
                this.m3.setContentDescription(ki6.M0(2131754775, null));
            }
            if (this.k4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.l3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.l3.setImageResource(2131232091);
                cke.s(this.l3, aje.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.l3;
                int i6 = aje.t8;
                cke.R(imageView4, aje.d0(getThemedColor(i6), 1, -1), null, cke.M(i6), getResourceProvider());
                this.k3.addView(this.l3, nqh.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.l3.setOnClickListener(new wm1(this, (byte) 5));
                this.l3.setContentDescription(ki6.M0(2131748707, null));
            }
        }
    }

    public final int j7(defpackage.xa7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.j7(xa7):int");
    }

    public final boolean j8(xa7 xa7Var, xa7 xa7Var2) {
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (fna.B0 && xa7Var2 != null && xa7Var2.k != null && !xa7Var2.b4() && !o8() && xa7Var2.y2()) {
            if ((xa7Var == null || xa7Var2.h1() == 0 || xa7Var2.h1() != xa7Var.h1()) && (messageReplyHeader = xa7Var2.k.reply_to) != null) {
                if (messageReplyHeader.story_id == 0 && messageReplyHeader.reply_from == null) {
                    if ((messageReplyHeader.flags & 64) == 0 || messageReplyHeader.quote_text == null) {
                        if (messageReplyHeader.reply_to_msg_id != 0 || messageReplyHeader.reply_to_random_id != 0) {
                            if (xa7Var2.C == null || xa7Var2.M2()) {
                                if (!messageReplyHeader.forum_topic || messageReplyHeader.reply_to_msg_id != messageReplyHeader.reply_to_top_id) {
                                    boolean c0 = pe2.c0(this.e);
                                    boolean p0 = pe2.p0(this.e);
                                    if ((this.w4 != 0 || (c0 && this.B4)) && !p0 && !xa7.n4(xa7Var2.k) && this.k4 != 3 && xa7Var2.U1(c0) == 0) {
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

    public final void j9(od2 od2Var, boolean z, String str, qzc[] qzcVarArr, CharacterStyle characterStyle) {
        g16 L = g16.L(this, od2Var);
        q2a q2aVar = new q2a(getParentActivity(), this.Na);
        L.p = new on1(q2aVar, (byte) 0);
        if (z && getMessagesController().r4.C0.f) {
            L.b(2131231284, ki6.M0(2131742439, null), new sm1(this, str, (byte) 4), false);
        }
        L.b(2131232118, ki6.M0(2131742595, null), new wn1(this, q2aVar, str, (byte) 1), false);
        if (z) {
            L.b(2131232369, ki6.M0(2131742309, null), new sm1(this, str, (byte) 5), false);
            L.k();
            qzc qzcVar = qzcVarArr[0];
            if (qzcVar != null) {
                L.j(this.currentAccount, qzcVar.id, new nj1(this, qzcVarArr, (byte) 8));
            } else {
                L.p(13, -1, ki6.M0(2131742642, null));
            }
        }
        q2aVar.e(L);
        q2aVar.f(od2Var, characterStyle, null, false);
        showDialog(q2aVar);
    }

    public final void ja(xa7 xa7Var, boolean z, boolean z2) {
        if (xa7Var != null && xa7Var.D4()) {
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = xa7Var.R0;
            tLMethod.media = z;
            tLMethod.fullscreen = z2;
            getConnectionsManager().sendRequest(tLMethod, null);
        }
    }

    public final void jb() {
        fs1 fs1Var;
        if (this.Nb != 0 && !this.Lb && (fs1Var = this.G0) != null) {
            fs1Var.G = true;
        }
        if (this.Qb) {
            this.Qb = false;
            W7();
        }
        this.Nb = 0;
        this.Ob = Integer.MIN_VALUE;
    }

    public final void jc() {
        if (getParentActivity() == null) {
            return;
        }
        u41.b0(this).t(ki6.M0(2131743282, null), this.Na).j();
    }

    public final void jd() {
        FrameLayout frameLayout;
        rs1 rs1Var;
        sx1 sx1Var;
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29 && (frameLayout = this.a0) != null) {
            int width = frameLayout.getWidth();
            int height = this.a0.getHeight();
            Rect rect = this.Td;
            if (width > 0 && height > 0 && (rs1Var = this.e0) != null && rs1Var.getVisibility() == 0 && this.e0.getAlpha() > 0.0f && (sx1Var = this.e0.s2) != null && sx1Var.getVisibility() == 0) {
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
                        int M = nm.M(44.0f);
                        if (z2 && (sendButtonInternal instanceof e02)) {
                            M = Math.max(M, ((e02) sendButtonInternal).l());
                        }
                        int d = h50.d(4.0f, (width - (width - this.e0.getRight())) - M, 0);
                        int d2 = h50.d(4.0f, i, 0);
                        int min = Math.min(height, nm.M(4.0f) + this.e0.s2.getHeight() + i);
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

    public final void k5(boolean z) {
        kj7 kj7Var;
        if (this.h4 == 2 && (kj7Var = this.f4) != null) {
            String str = this.N3;
            av6 av6Var = kj7Var.I;
            if (!TextUtils.equals(kj7Var.y, str)) {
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
                nm.r(av6Var);
                rdb rdbVar = kj7Var.H;
                if (rdbVar != null && rdbVar.I != 0) {
                    ConnectionsManager.getInstance(rdbVar.c).cancelRequest(rdbVar.I, true);
                    rdbVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    kj7Var.y = str;
                    kj7Var.H = new rdb(kj7Var.r, str2, trim);
                    if (z) {
                        av6Var.run();
                    } else {
                        nm.i3(av6Var, 1000L);
                    }
                }
                rdb rdbVar2 = kj7Var.H;
                if (rdbVar2 != null && rdbVar2.J > 0) {
                    kj7Var.f();
                }
            }
        }
    }

    public final void k6() {
        if (this.w2 == null && this.M1 == null) {
            kp4 kp4Var = new kp4(getParentActivity(), this.Na);
            this.v2 = kp4Var;
            kp4Var.setViewType(7);
            zab zabVar = new zab(getParentActivity(), this.v2, 1, null);
            this.w2 = zabVar;
            zabVar.setClickable(true);
            this.w2.d.setText(ki6.M0(2131747736, null));
            this.w2.setVisibility(8);
            this.w2.addView(this.v2, 0);
            this.w2.e(true, false);
            this.d4.addView(this.w2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            kl5 kl5Var = new kl5(this.currentAccount, this.resourceProvider, parentActivity);
            this.M1 = kl5Var;
            kl5Var.setOnHashtagClickListener(new rm1(this, (byte) 1));
            this.M1.setOnScrollListener(new x(this, (byte) 16));
            this.M1.setVisibility(8);
            this.d4.addView(this.M1, -1, -1);
            K5();
            I5();
        }
    }

    public final int k7() {
        jr5 jr5Var = this.parentLayout;
        int i = 0;
        if (jr5Var == null || jr5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof yv1) && ((yv1) eVar).q6 == this.q6) {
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
            xa7 xa7Var = (xa7) arrayList.get(i);
            xa7 xa7Var2 = (xa7) arrayList.get(i2);
            if (!xa7Var.b3() || (xa7Var.h1() != 0 && xa7Var.h1() == xa7Var2.h1())) {
                long v7 = v7((xa7) arrayList.get(i));
                if (Math.abs(v7 - v7((xa7) arrayList.get(i2))) < 2) {
                    int i4 = 0;
                    while (i4 < 60 && (i3 = i2 + 1) < arrayList.size()) {
                        xa7 xa7Var3 = (xa7) arrayList.get(i3);
                        xa7 xa7Var4 = (xa7) arrayList.get(i2);
                        if (xa7Var3 == null || xa7Var4 == null || xa7Var3.l0 || xa7Var4.l0 || (xa7Var3.k instanceof TLRPC.TL_messageService) || (xa7Var4.k instanceof TLRPC.TL_messageService) || xa7Var3.b4() != xa7Var4.b4() || xa7Var3.Z1() != xa7Var4.Z1() || j8(xa7Var3, xa7Var4) || Math.abs(v7(xa7Var4) - v7(xa7Var3)) >= 2) {
                            break;
                        }
                        i4++;
                        i2 = i3;
                    }
                    long v72 = v7((xa7) arrayList.get(i2));
                    for (int i5 = i2 - 1; i5 > i; i5--) {
                        long v73 = v7((xa7) arrayList.get(i5));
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

    public final void k9(Object[] objArr, tcb tcbVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                u41 u41Var = new u41(tcbVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744297;
                } else {
                    i = 2131744298;
                }
                n41 q = u41Var.q(document, ki6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final kr1 ka(od2 od2Var, CharacterStyle characterStyle) {
        d21 d21Var = this.Kc;
        if (d21Var != null) {
            d21Var.a(true);
            this.Kc = null;
        }
        if (characterStyle != null && od2Var != null && od2Var.getMessageObject() != null) {
            kr1 kr1Var = new kr1(this, od2Var.getMessageObject().j1(), characterStyle, od2Var, (byte) 0);
            this.Kc = kr1Var;
            return kr1Var;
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
        zd(0, true);
        sy6 mediaDataController = getMediaDataController();
        long a = a();
        vub vubVar = this.y8;
        if (vubVar == null) {
            i = 0;
        } else {
            i = vubVar.pinned_msg_id;
        }
        mediaDataController.U0(0, i, a);
        this.k5 = true;
        Ad();
    }

    public final void kc(od2 od2Var) {
        if (getParentActivity() != null && od2Var != null && od2Var.U9 != null && od2Var.getPrimaryMessageObject() != null && od2Var.getPrimaryMessageObject().k != null && od2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().d4.getBoolean("bizbothint", false)) {
            getMessagesController().d4.edit().putBoolean("bizbothint", true).apply();
            if (!this.Yb) {
                this.Yb = true;
                if (this.S1 != null) {
                    return;
                }
                ym5 ym5Var = new ym5(getParentActivity(), 3);
                ym5Var.r(true);
                ym5Var.O = Layout.Alignment.ALIGN_NORMAL;
                ym5Var.d = -1L;
                ym5Var.a0 = true;
                ym5Var.e = true;
                ym5Var.j(true);
                ym5Var.s(8.0f);
                this.S1 = ym5Var;
                ym5Var.v(nm.X2(ki6.M0(2131748237, null)));
                this.S1.l(this.P, null);
                ym5 ym5Var2 = this.S1;
                ym5Var2.h = ym5.a(ym5Var2.getText(), this.S1.getTextPaint());
                this.q1.addView(this.S1, nqh.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.q1.post(new nj1(this, od2Var, (byte) 6));
            }
        }
    }

    public final void kd(boolean z) {
        xo6 xo6Var;
        ArrayList arrayList;
        boolean z2;
        ku1 ku1Var;
        ku1 ku1Var2;
        ra7 ra7Var;
        TLRPC.Message message;
        qfc qfcVar;
        xa7 xa7Var;
        ArrayList arrayList2 = new ArrayList(sy6.e0(this.currentAccount).c1);
        if (this.ac == null) {
            this.ac = new xo6();
        }
        xo6 xo6Var2 = this.Zb;
        if (xo6Var2 == null) {
            this.Zb = new xo6();
        } else {
            xo6Var2.b();
        }
        this.H0.T.clear();
        this.ac.b();
        xo6 xo6Var3 = null;
        xo6 xo6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            xo6Var = this.U6;
            arrayList = this.R6;
            z2 = true;
            if (i >= size) {
                break;
            }
            xa7 xa7Var2 = (xa7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    xa7Var = (xa7) arrayList.get(i2);
                    if (xa7.E0(xa7Var.k) == xa7.E0(xa7Var2.k) && xa7Var.j1() == xa7Var2.j1()) {
                        break;
                    }
                    i2++;
                } else {
                    xa7Var = null;
                    break;
                }
            }
            if (xa7Var2.m1 == 0) {
                if (xa7Var == null) {
                    xa7Var2.L(true);
                } else {
                    xa7Var2.z0 = xa7Var.z0;
                    xa7Var2.y0 = xa7Var.y0;
                }
            }
            if (xa7Var != null) {
                xa7Var2.o2 = xa7Var.o2;
                if (this.H0.R && xa7Var2.m1 != 0) {
                    xa7Var.O(xa7Var2);
                } else {
                    xa7Var2.O(xa7Var);
                }
            } else if (xa7Var2.m1 == 0) {
                int i3 = ae;
                ae = i3 + 1;
                xa7Var2.m1 = i3;
            }
            xa7Var2.c3 = null;
            TLRPC.Message message2 = xa7Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            xa7Var2.b4();
            if (xa7Var2.K2()) {
                ra7 ra7Var2 = (ra7) xo6Var.f(xa7Var2.i1());
                if (ra7Var2 == null) {
                    ra7Var2 = new ra7();
                    ra7Var2.n = this.zb;
                    long h1 = xa7Var2.h1();
                    ra7Var2.a = h1;
                    xo6Var.k(h1, ra7Var2);
                } else if (xo6Var3 == null || xo6Var3.h(xa7Var2.h1()) < 0) {
                    if (xo6Var4 == null) {
                        xo6Var4 = new xo6();
                    }
                    xo6Var4.k(xa7Var2.h1(), ra7Var2);
                }
                ArrayList arrayList3 = ra7Var2.d;
                if (xo6Var3 == null) {
                    xo6Var3 = new xo6();
                }
                xo6Var3.k(ra7Var2.a, ra7Var2);
                if (ra7Var2.e(xa7Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((xa7) arrayList3.get(i4)).j1() != xa7Var2.j1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(xa7Var2);
                            break;
                        }
                    }
                }
            } else if (xa7Var2.i1() != 0) {
                xa7Var2.k.grouped_id = 0L;
                xa7Var2.e = 0L;
            }
            this.H0.T.add(xa7Var2);
            this.ac.k(xa7Var2.j1(), xa7Var2);
            i++;
        }
        if (xo6Var3 != null) {
            for (int i5 = 0; i5 < xo6Var3.m(); i5++) {
                ra7 ra7Var3 = (ra7) xo6Var3.n(i5);
                Collections.sort(ra7Var3.d, new ua((byte) 20));
                ra7Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.J3 != null && TextUtils.isEmpty(this.M3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                xa7 xa7Var3 = (xa7) arrayList.get(i6);
                if (xa7Var3 != null && (message = xa7Var3.k) != null && (qfcVar = message.reactions) != null && qfcVar.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= xa7Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.J3.f(xa7Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(xa7Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            xa7 xa7Var4 = (xa7) arrayList4.get(i8);
            if (!this.ac.d(xa7Var4.j1())) {
                xa7Var4.c3 = null;
                TLRPC.Message message3 = xa7Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.H0.T.add(xa7Var4);
                this.ac.k(xa7Var4.j1(), xa7Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.H0.T.size();
            ku1Var = this.H0;
            if (i9 >= size2) {
                break;
            }
            xa7 xa7Var5 = (xa7) ku1Var.T.get(i9);
            if (xa7Var5.K2() && (ra7Var = (ra7) xo6Var.f(xa7Var5.h1())) != null) {
                ArrayList arrayList5 = ra7Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    xa7 xa7Var6 = (xa7) arrayList5.get(size3);
                    if (xa7Var6 != xa7Var5 && !this.ac.d(xa7Var6.j1())) {
                        this.H0.T.add(i9, xa7Var6);
                        this.ac.k(xa7Var6.j1(), xa7Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(ku1Var.T, new ua((byte) 21));
        xa7 xa7Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.H0.T.size();
            ku1Var2 = this.H0;
            if (i10 >= size4) {
                break;
            }
            xa7 xa7Var8 = (xa7) ku1Var2.T.get(i10);
            if (this.zb && xa7Var8 != null && i10 == 0) {
                gb(i10, xa7Var8);
                i10++;
            }
            if (!this.zb && xa7Var7 != null && xa7Var8.X != xa7Var7.X) {
                gb(i10, xa7Var7);
                i10++;
            }
            xo6 xo6Var5 = this.Zb;
            int i11 = xa7Var8.X;
            ArrayList arrayList6 = (ArrayList) xo6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = ss6.s(this.Zb, i11);
            }
            arrayList6.add(xa7Var8);
            if (this.zb && xa7Var7 != null && i11 != xa7Var7.X) {
                gb(i10, xa7Var8);
                i10++;
            }
            if (!this.zb && i10 >= this.H0.T.size() - 1) {
                gb(this.H0.T.size(), xa7Var8);
                i10++;
            }
            i10++;
            xa7Var7 = xa7Var8;
        }
        ku1Var2.S = sy6.e0(this.currentAccount).a2();
        if (z) {
            this.H0.O();
            this.H0.J(true);
            if (this.H0.R ? getMediaDataController().P0 == 0 || !this.H0.T.isEmpty() : !this.d7 || !arrayList.isEmpty() || this.H0.x >= 0) {
                z2 = false;
            }
            Hc(z2);
            if (this.E0 != null) {
                b6(false);
                if (this.H0.R ? getMediaDataController().P0 != 0 || !this.H0.T.isEmpty() : this.d7 || !arrayList.isEmpty() || this.H0.x >= 0) {
                    this.j1.setVisibility(8);
                    this.E0.setEmptyView(null);
                    return;
                }
                this.E0.setEmptyView(this.j1);
                cs1 cs1Var = this.E0;
                cs1Var.R0(cs1Var.E1());
            }
        }
    }

    @Override
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
        Eb(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final void l5() {
        this.Y.d();
        xd();
        ed();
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
        nm.r(this.X8);
        if (this.Q8 == null) {
            us1 us1Var = new us1(this, getParentActivity(), (byte) 2);
            this.Q8 = us1Var;
            us1Var.setOutlineProvider(new cn0(this, (byte) 3));
            this.Q8.setClipToOutline(true);
            this.Q8.setWillNotDraw(false);
            ry ryVar = new ry(getParentActivity());
            this.S8 = ryVar;
            ryVar.setBackgroundColor(0);
            if (z) {
                this.Q8.addView(this.S8, nqh.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.U8 = textureView;
            textureView.setOpaque(false);
            this.S8.addView(this.U8, nqh.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.Q8.getParent();
        if (viewGroup != null && viewGroup != this.q1) {
            viewGroup.removeView(this.Q8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            pu1 pu1Var = this.q1;
            pu1Var.addView(this.Q8, pu1Var.getIndexAboveBackground(), new FrameLayout.LayoutParams(nm.g3(p8(), fna.B0), nm.g3(p8(), fna.B0)));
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
        jr5 jr5Var = this.parentLayout;
        if (jr5Var == null) {
            return;
        }
        e backgroundFragment = jr5Var.getBackgroundFragment();
        if (backgroundFragment instanceof yv1) {
            yv1 yv1Var = (yv1) backgroundFragment;
            if (yv1Var.a() == this.q6) {
                finishFragment();
                yv1Var.l(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(qa(i, this.q6));
    }

    public final void la(xa7 xa7Var) {
        if (xa7Var != null && xa7Var.D4() && !xa7Var.u0) {
            xa7Var.u0 = true;
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = xa7Var.R0;
            getConnectionsManager().sendRequest(tLMethod, null);
            getMessagesController().getClass();
        }
    }

    public final void lb(xa7 xa7Var) {
        if (xa7Var == this.Wc) {
            this.Wc = null;
            Sd(true);
            return;
        }
        dj7 R1 = getMessagesController().R1(this.q6);
        if (R1 != null) {
            R1.a.remove(xa7Var);
        }
    }

    public final void lc(boolean z, boolean z2) {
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
            tub tubVar = this.e;
            if (!tubVar.in_news && pe2.r0(tubVar)) {
                i3 = aje.Bi;
            } else {
                i3 = aje.xi;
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
                ws1 ws1Var = this.I0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ws1Var, property, 0.1f);
                ws1 ws1Var2 = this.I0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ws1Var2, property2, 0.1f);
                ws1 ws1Var3 = this.I0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ws1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.N0, property, 1.0f), ObjectAnimator.ofFloat(this.N0, property2, 1.0f), ObjectAnimator.ofFloat(this.N0, property3, 1.0f));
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
            this.a1.addListener(new y7(this, z, (byte) 13));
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
        ws1 ws1Var4 = this.I0;
        if (!z && !this.J0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        ws1Var4.setVisibility(i2);
        kd6 kd6Var = this.K0;
        if (z || !this.J0) {
            i4 = 4;
        }
        kd6Var.setVisibility(i4);
        ws1 ws1Var5 = this.I0;
        if (!z && !this.J0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        ws1Var5.setScaleX(f3);
        kd6 kd6Var2 = this.K0;
        if (!z && this.J0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        kd6Var2.setScaleX(f4);
        ws1 ws1Var6 = this.I0;
        if (!z && !this.J0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        ws1Var6.setScaleY(f5);
        kd6 kd6Var3 = this.K0;
        if (!z && this.J0) {
            f8 = 1.0f;
        }
        kd6Var3.setScaleY(f8);
        ws1 ws1Var7 = this.I0;
        if (!z && !this.J0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        ws1Var7.setAlpha(f6);
        kd6 kd6Var4 = this.K0;
        if (!z && this.J0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        kd6Var4.setAlpha(f7);
    }

    public final void ld() {
        float u7 = u7(this.q3.getY()) - this.E0.getY();
        int backgroundSizeY = this.q1.getBackgroundSizeY();
        is1 is1Var = this.q3;
        float translationX = is1Var.getTranslationX();
        if (is1Var.U && is1Var.R == u7 && is1Var.S == translationX && is1Var.T == backgroundSizeY) {
            return;
        }
        is1 is1Var2 = this.q3;
        is1Var2.g0(u7, is1Var2.getTranslationX(), 0.0f, backgroundSizeY);
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        N6(str, null);
        if (y5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                tfa c = tfa.c(str, this.q6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                c.K = h7();
                z3 = z2;
                c.L = z3;
                c.S = j2;
                c.T = t7();
                c.V = this.D5;
                vfa.B(this.currentAccount).q0(c);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.q6, false, false, true, 0, 0, null, -1, j2, t7(), this.D5);
            j5 accountInstance = getAccountInstance();
            vfa.U(i, this.q6, j, j2, t7(), accountInstance, this.I5, null, this.K5, this.q4, this.M5, this.D5, null, h7(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            K4();
        }
    }

    public final void m5() {
        tub O0;
        long j = getArguments().getInt("search_from_user_id", 0);
        if (j != 0) {
            qzc b2 = getMessagesController().b2(Long.valueOf(j));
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
            this.d2 = new k7((byte) 1, getParentActivity(), this);
            W7();
            TextView textView = new TextView(getParentActivity());
            this.kd = textView;
            int i = aje.Re;
            cke.X(textView, i, getResourceProvider());
            this.kd.setTextSize(1, 14.0f);
            this.kd.setGravity(17);
            this.kd.setPadding(nm.M(16.0f), nm.M(10.0f), nm.M(16.0f), nm.M(10.0f));
            this.kd.setText(ki6.M0(2131744800, null));
            this.f1.addView(this.kd, nqh.o(-1, -2));
            this.f1.i(2, this.kd);
            this.f1.h(this.kd);
            this.f1.j(this.kd, false, false);
            this.d2.setClickable(true);
            this.f1.addView(this.d2, nqh.o(-1, 44));
            this.f1.i(2, this.d2);
            this.f1.h(this.d2);
            TextView textView2 = new TextView(getParentActivity());
            this.g2 = textView2;
            int i2 = aje.k7;
            cke.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.g2;
            float M = nm.M(18.0f);
            int M2 = nm.M(4.0f);
            cke.R(textView3, aje.U(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, cke.g(i2, 25), getResourceProvider());
            this.g2.setTag(Integer.valueOf(i2));
            this.g2.setTextSize(1, 14.0f);
            this.g2.setTypeface(nm.o());
            this.g2.setSingleLine(true);
            this.g2.setMaxLines(1);
            this.g2.setGravity(17);
            this.d2.addView(this.g2, nqh.e(-1, -1, 51));
            this.g2.setOnClickListener(new wm1(this, (byte) 7));
            kd6 kd6Var = new kd6(getParentActivity(), this.Na);
            this.m2 = kd6Var;
            cke.X(kd6Var, i, getResourceProvider());
            this.m2.setTextSize(1, 13.3f);
            this.m2.setDisablePaddingsOffset(true);
            cke.G(this.m2, aje.Rl, getResourceProvider());
            this.m2.setGravity(17);
            this.m2.setPadding(0, nm.M(9.0f), 0, nm.M(9.0f));
            this.f1.addView(this.m2, nqh.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.f1.i(8, this.m2);
            this.f1.h(this.m2);
            TextView textView4 = new TextView(getParentActivity());
            this.e2 = textView4;
            int i3 = aje.Se;
            cke.X(textView4, i3, getResourceProvider());
            this.e2.setVisibility(8);
            this.e2.setTextSize(1, 14.0f);
            this.e2.setTypeface(nm.o());
            this.e2.setSingleLine(true);
            this.e2.setMaxLines(1);
            this.e2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            this.e2.setGravity(17);
            TextView textView5 = this.e2;
            float M3 = nm.M(18.0f);
            int M4 = nm.M(4.0f);
            cke.R(textView5, aje.U(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, cke.g(i3, 25), getResourceProvider());
            this.d2.addView(this.e2, nqh.e(-1, -1, 51));
            this.e2.setOnClickListener(new wm1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.h2 = textView6;
            cke.X(textView6, i3, getResourceProvider());
            this.h2.setVisibility(8);
            this.h2.setTextSize(1, 14.0f);
            this.h2.setTypeface(nm.o());
            this.h2.setSingleLine(true);
            this.h2.setMaxLines(1);
            this.h2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            this.h2.setGravity(17);
            this.h2.setText(ki6.M0(2131745645, null));
            cke.R(this.h2, aje.d0(getThemedColor(i3) & 436207615, 3, -1), null, cke.g(i3, 25), getResourceProvider());
            this.f1.addView(this.h2, nqh.o(-1, 48));
            this.f1.i(4, this.h2);
            this.f1.h(this.h2);
            this.h2.setOnClickListener(new wm1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.n2 = imageView;
            imageView.setImageResource(2131231997);
            this.n2.setContentDescription(ki6.M0(2131751964, null));
            ImageView imageView2 = this.n2;
            int i4 = aje.c6;
            cke.R(imageView2, aje.L(getThemedColor(i4), 0, 0), null, cke.M(i4), getResourceProvider());
            cke.s(this.n2, aje.Oe, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.n2.setScaleType(ImageView.ScaleType.CENTER);
            this.d2.addView(this.n2, nqh.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.n2.setOnClickListener(new wm1(this, (byte) 10));
        }
    }

    public final defpackage.ol8 m7(defpackage.xa7 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.m7(xa7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ol8");
    }

    public final boolean m8() {
        return !TextUtils.isEmpty(this.n4);
    }

    public final void m9(int i) {
        if (this.fragmentView != null) {
            hh0 U6 = U6(i, false);
            if (U6 instanceof od2) {
                od2 od2Var = (od2) U6;
                jd9 jd9Var = od2Var.R;
                kfc P1 = od2Var.getMessageObject().P1();
                if (P1 != null && (jd9Var.H || P1.big)) {
                    ed9.d(this, null, U6, null, 0.0f, 0.0f, id9.e(P1.reaction), this.currentAccount, !P1.big ? 1 : 0);
                    ed9.f();
                }
                jd9Var.H = false;
                xa7 xa7Var = od2Var.W5;
                if (xa7Var != null) {
                    xa7Var.w5();
                }
            } else if (U6 instanceof om1) {
                om1 om1Var = (om1) U6;
                jd9 jd9Var2 = om1Var.d0;
                kfc P12 = om1Var.getMessageObject().P1();
                if (P12 != null && (jd9Var2.H || P12.big)) {
                    ed9.d(this, null, U6, null, 0.0f, 0.0f, id9.e(P12.reaction), this.currentAccount, !P12.big ? 1 : 0);
                    ed9.f();
                }
                jd9Var2.H = false;
                xa7 xa7Var2 = om1Var.g0;
                if (xa7Var2 != null) {
                    xa7Var2.w5();
                }
            }
        }
    }

    public final boolean ma() {
        xa7 xa7Var;
        rn rnVar;
        xa7 xa7Var2;
        ImageReceiver photoImage;
        rn l;
        boolean z;
        od2 od2Var;
        boolean z2;
        if (this.E0 != null && ((xa7Var = MediaController.x().y0) == null || xa7.Y4(xa7Var.k))) {
            ym5 ym5Var = this.M2;
            ArrayList arrayList = null;
            if (ym5Var != null && ym5Var.c0 && (od2Var = this.pc) != null) {
                ImageReceiver photoImage2 = od2Var.getPhotoImage();
                rnVar = photoImage2.l();
                if (rnVar != null) {
                    xa7Var2 = od2Var.getMessageObject();
                    if (photoImage2.w() + od2Var.getTop() > this.E0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.V8 = z2;
                } else {
                    xa7Var2 = null;
                }
            } else {
                rnVar = null;
                xa7Var2 = null;
            }
            if (xa7Var2 == null) {
                int childCount = this.E0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.E0.getChildAt(i);
                    if (childAt instanceof od2) {
                        od2 od2Var2 = (od2) childAt;
                        xa7 messageObject = od2Var2.getMessageObject();
                        boolean t4 = messageObject.t4();
                        if (!messageObject.s4() && !messageObject.f5() && ((xa7.Y4(messageObject.k) || t4) && messageObject.r0 == null && (l = (photoImage = od2Var2.getPhotoImage()).l()) != null)) {
                            float top = childAt.getTop() + photoImage.P0;
                            float f = photoImage.R0 + top;
                            if (f >= 0.0f && top <= this.E0.getMeasuredHeight()) {
                                if (xa7Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.E0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.V8 = z;
                                if (top >= 0.0f && f <= this.E0.getMeasuredHeight()) {
                                    xa7Var2 = messageObject;
                                    rnVar = l;
                                    break;
                                }
                                xa7Var2 = messageObject;
                                rnVar = l;
                            }
                        }
                    }
                    i++;
                }
            }
            if (xa7Var2 != null && !MediaController.x().H(xa7Var2)) {
                P7(true);
                if (xa7Var2.t4()) {
                    boolean Q = MediaController.x().Q(xa7Var2);
                    MediaController x = MediaController.x();
                    if (Q) {
                        arrayList = p6(xa7Var2, false);
                    }
                    x.q0(arrayList, false);
                    return Q;
                }
                fna.E(true);
                xa7Var2.b0 = rnVar.n();
                xa7Var2.d0 = rnVar.o();
                rnVar.stop();
                if (PhotoViewer.P0(xa7Var2)) {
                    PhotoViewer.p9.L();
                }
                return MediaController.x().Q(xa7Var2);
            }
        }
        return false;
    }

    public final void mb(xa7 xa7Var) {
        ArrayList arrayList = this.R6;
        int indexOf = arrayList.indexOf(xa7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            ku1 ku1Var = this.H0;
            if (ku1Var != null && !ku1Var.R) {
                ku1Var.s(ku1Var.N + indexOf);
            }
        }
    }

    public final void mc(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = ki6.M0(2131752656, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131752657, null);
        alertDialog$Builder.j(ki6.M0(2131751329, null), new cg(runnable, (byte) 5));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, getResourceProvider());
        }
    }

    public final void md() {
        int i;
        hs1 hs1Var = this.r3;
        if (hs1Var == null) {
            return;
        }
        hs1Var.setTranslationX(x7() / 2.0f);
        this.r3.setTranslationY((((this.E0.getTranslationY() + this.Y9) + this.ia) - nm.M(4.0f)) + nm.M(28.0f));
        float i2 = Utilities.i(nm.B1(this.ia, -this.r3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.r3.setAlpha(this.B3 * i2);
        hs1 hs1Var2 = this.r3;
        if (this.B3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        hs1Var2.setVisibility(i);
        float V1 = nm.V1(0.5f, 1.0f, i2);
        this.r3.setScaleX(V1);
        this.r3.setScaleY(V1);
    }

    public final void n5() {
        xa7 xa7Var;
        if (!this.W4 && (xa7Var = this.i8) != null) {
            if (this.R6.indexOf(xa7Var) >= 0) {
                this.X4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.V4 != null) {
        } else {
            gn1 gn1Var = new gn1(this, (byte) 14);
            this.V4 = gn1Var;
            nm.h3(gn1Var);
        }
    }

    public final void n6() {
        int i;
        if (this.k2 == null && getParentActivity() != null) {
            if (this.Q2 == null) {
                i6();
            }
            nwe nweVar = new nwe(getParentActivity(), this, this.currentAccount, a(), O4(), getResourceProvider());
            this.k2 = nweVar;
            nweVar.V = new kq1(this, (byte) 4);
            nweVar.setSideMenuBackgroundDrawable(this.P.c(nweVar, ksg.p(this.Na), false));
            nwe nweVar2 = this.k2;
            nweVar2.setTopMenuBackgroundDrawable(this.P.c(nweVar2, ksg.p(this.Na), false));
            this.k2.setCurrentTopic(b());
            this.k2.setOnNewTopicSelected(new kq1(this, (byte) 5));
            this.k2.setOnTopicSelected(new an1(this, (byte) 3));
            this.k2.setOnDialogSelected(new an1(this, (byte) 4));
            int indexOfChild = this.q1.indexOfChild(this.d0);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.q1.addView(this.k2, i, nqh.f(-1.0f, -1, 51, 0, -nm.M(5.0f), 0, 0));
            this.k2.m();
            Wd();
            js1 js1Var = this.b2;
            if (js1Var != null) {
                js1Var.bringToFront();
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
        if (!nm.G1(getParentActivity())) {
            return;
        }
        tee.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void na(xa7 xa7Var) {
        e eVar;
        yv1 yv1Var;
        jr5 jr5Var = this.parentLayout;
        if (jr5Var == null) {
            return;
        }
        long j = xa7Var.k.action.channel_id;
        if (jr5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        jr5 jr5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof yv1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = jr5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) jr5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof yv1) {
                    ((ActionBarLayout) jr5Var2).b(indexOf, new yv1(ss6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) jr5Var2).b(indexOf, new ProfileActivity(ss6.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ab2) {
                    ((ActionBarLayout) jr5Var2).b(indexOf, new ab2(ss6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof uh2) {
                    if (((uh2) eVar2).h1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) jr5Var2).b(indexOf, new uh2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            yv1Var = this;
        } else {
            yv1Var = this;
            nm.h3(new cf7(yv1Var, eVar, xa7Var, jr5Var2, (byte) 27));
        }
        nm.i3(new vp0(yv1Var, j, (byte) 1), 1000L);
    }

    public final void nb(xa7 xa7Var) {
        ArrayList arrayList = this.R6;
        int indexOf = arrayList.indexOf(xa7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            ku1 ku1Var = this.H0;
            if (ku1Var != null && !ku1Var.R) {
                ku1Var.K(ku1Var.N + indexOf, true);
            }
        }
    }

    public final void nc(int i) {
        int i2;
        int i3;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            g59.o(textPaint, nm.M(15.0f));
            SpannableStringBuilder X2 = nm.X2(ki6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, nm.M(120.0f), TextUtils.TruncateAt.END)));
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
                u41 b0 = u41.b0(this);
                b0.getClass();
                hm8 hm8Var = new hm8(b0.X(), b0.c, null, X2);
                hm8Var.c.f(i2, 24, 24, null);
                n41 b = b0.b(hm8Var, 1780);
                b.l = true;
                s31 s31Var = b.e;
                s31Var.pillStyle = true;
                s31Var.f();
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
            u41 b02 = u41.b0(this);
            b02.getClass();
            n41 b2 = b02.b(new hm8(b02.X(), b02.c, mutate, X2), 1780);
            s31 s31Var2 = b2.e;
            b2.l = true;
            s31Var2.pillStyle = true;
            s31Var2.f();
            b2.a = 1313167187;
            if (s31Var2 instanceof hm8) {
                hm8 hm8Var2 = (hm8) s31Var2;
                hm8Var2.x = true;
                hm8Var2.a.setPadding(nm.M(14.0f), 0, nm.M(16.0f), 0);
                ((LinearLayout.LayoutParams) hm8Var2.b.getLayoutParams()).leftMargin = nm.M(10.0f);
                hm8Var2.requestLayout();
            }
            this.Cb = b2;
            b2.j();
        }
    }

    public final void nd() {
        boolean z;
        int i;
        int indexOf;
        yrb yrbVar;
        rzc rzcVar;
        if (a() != getUserConfig().e() && (rzcVar = this.z8) != null && rzcVar.business_intro != null && ((!rzcVar.contact_require_premium || getUserConfig().p()) && this.z8.send_paid_messages_stars <= 0)) {
            z = true;
        } else {
            z = false;
        }
        if (this.k1 != null) {
            if (z && this.m1 == null) {
                om1 om1Var = new om1(getResourceProvider(), getParentActivity(), false);
                this.m1 = om1Var;
                this.p1.d(om1Var, this.q1, new qm1(this, (byte) 10), false);
                cxh.b(this.m1, 0.02f, 1.2f);
                this.m1.setOnClickListener(new wm1(this, (byte) 14));
            }
            om1 om1Var2 = this.m1;
            if (om1Var2 != null) {
                if (!z) {
                    om1Var2.setVisibility(8);
                    return;
                }
                om1Var2.setVisibility(0);
                rzc rzcVar2 = this.z8;
                if (rzcVar2 != null && (yrbVar = rzcVar2.business_intro) != null && TextUtils.isEmpty(yrbVar.title) && TextUtils.isEmpty(this.z8.business_intro.title)) {
                    i = 2131749143;
                } else {
                    i = 2131749144;
                }
                String a0 = ki6.a0(null, null, i, n6f.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    t09 t09Var = new t09(a0.substring(indexOf2, indexOf));
                    if (t09Var.c != -1) {
                        t09Var.c = -1;
                        t09Var.invalidateSelf();
                    }
                    t09Var.a(503316480);
                    t09Var.setBounds(0, 0, t09Var.getIntrinsicWidth(), nm.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(t09Var), indexOf2, indexOf, 33);
                }
                this.m1.setCustomText(spannableStringBuilder);
                this.m1.setOverrideTextMaxWidth(ym5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.m1.getParent() != null && (!z || this.m1.getParent() != this.k1)) {
                    ((ViewGroup) this.m1.getParent()).removeView(this.m1);
                }
                if (z) {
                    ViewParent parent = this.m1.getParent();
                    LinearLayout linearLayout = this.k1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.m1, nqh.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.k4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof yv1) && ((yv1) eVar).g8()) {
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
        N6(((ufa) arrayList.get(0)).d, ((ufa) arrayList.get(0)).i);
        vfa.W(getAccountInstance(), arrayList, this.q6, this.K5, this.q4, null, this.I5, true, false, this.M5, null, z, i, 0, ((ufa) arrayList.get(0)).t, null, h7(), 0L, false, j, t7(), this.D5, null, false);
        K4();
        if (i != 0) {
            int i2 = this.l4;
            if (i2 == -1) {
                this.l4 = 0;
                i2 = 0;
            }
            this.l4 = arrayList.size() + i2;
            Fd(true);
        }
    }

    public final void o5(boolean z) {
        if (this.K5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.R6;
                if (i < arrayList.size()) {
                    xa7 xa7Var = (xa7) arrayList.get(i);
                    if (xa7Var != null && xa7Var.j1() == this.K5.j1() && xa7.E0(xa7Var.k) == xa7.E0(this.K5.k)) {
                        this.K5 = xa7Var;
                        pv1 pv1Var = this.I5;
                        if (pv1Var != null) {
                            pv1Var.a(xa7Var);
                        }
                        if (z) {
                            bb7 bb7Var = this.C5;
                            if (bb7Var != null) {
                                xa7 xa7Var2 = this.K5;
                                ra7 ra7Var = this.G5;
                                if (ra7Var == null) {
                                    ra7Var = d7(xa7Var2.h1());
                                }
                                bb7Var.f(xa7Var2, ra7Var, this.q6, this.I5);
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
            undoView.setAdditionalTranslationY(nm.M(51.0f));
            this.q1.addView(this.R3, nqh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final long o7() {
        if (this.k4 == 3) {
            return this.w4;
        }
        return 0L;
    }

    public final boolean o8() {
        nwe nweVar = this.k2;
        if (nweVar != null && nweVar.a0 && nweVar.a.f) {
            return true;
        }
        return false;
    }

    public final void o9() {
        b6(false);
        boolean z = this.fragmentBeginToShow;
        cs1 cs1Var = this.E0;
        if (!z) {
            cs1Var.a2 = false;
            cs1Var.b2 = false;
            cs1Var.setEmptyView(this.j1);
            cs1 cs1Var2 = this.E0;
            cs1Var2.a2 = true;
            cs1Var2.b2 = true;
            return;
        }
        cs1Var.setEmptyView(this.j1);
    }

    public final void oa(boolean z) {
        int i;
        if (this.E0 != null) {
            ArrayList arrayList = this.R6;
            if (!arrayList.isEmpty() && !this.fb.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((xa7) arrayList.get(i)).D4()) {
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
            m00 m00Var = this.t8;
            if (m00Var != null) {
                nm.r(m00Var);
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

    public final void oc() {
        tub tubVar = this.e;
        if (tubVar != null) {
            boolean n0 = pe2.n0(tubVar);
            tub tubVar2 = this.e;
            if (n0) {
                if (pe2.N(tubVar2)) {
                    wi5 wi5Var = new wi5(a());
                    wi5Var.p0 = this;
                    presentFragment(wi5Var);
                    return;
                }
                return;
            } else if (pe2.w(1, tubVar2)) {
                jj1 jj1Var = new jj1(a());
                jj1Var.p0 = this;
                presentFragment(jj1Var);
                return;
            } else {
                return;
            }
        }
        this.Ka = new hg2(this, this.Na);
        this.E0.setOnInterceptTouchListener(new pn0((byte) 25));
        Ub(this.q1, false);
        showDialog(this.Ka, new tm1(this, (byte) 1));
    }

    public final void od() {
        boolean z;
        int i;
        tub tubVar;
        tub tubVar2;
        String a0;
        if (this.l1 == null) {
            return;
        }
        String str = null;
        if (pe2.p0(this.e)) {
            if (this.e != null) {
                tubVar = getMessagesController().y1(this.e.id);
            } else {
                tubVar = null;
            }
            if (tubVar != null && (tubVar2 = this.e) != null && !pe2.A(this.currentAccount, tubVar2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = tubVar.id;
                if (i2 > 0) {
                    a0 = ki6.a0(null, null, 2131743798, fj3.s(-j2), ki6.E(j, ','));
                } else {
                    a0 = ki6.a0(null, null, 2131743781, fj3.s(-j2));
                }
                SpannableStringBuilder V2 = nm.V2(s7b.c1(a0, 1.0f, null));
                if (i2 > 0) {
                    str = ki6.M0(2131748111, null);
                }
                this.l1.b(true, true, V2, str, new View.OnClickListener(this) {
                    public final yv1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        yv1 yv1Var = this.b;
                        switch (b) {
                            case 0:
                                yv1Var.T9(j3);
                                return;
                            default:
                                yv1Var.U9(j3);
                                return;
                        }
                    }
                });
                return;
            }
            this.l1.b(false, false, null, null, null);
        } else if (a() != getUserConfig().e()) {
            rzc rzcVar = this.z8;
            if (rzcVar != null) {
                if (rzcVar.contact_require_premium) {
                    sb2 sb2Var = this.l1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().T3()) {
                        i = 2131748220;
                    } else {
                        i = 2131748221;
                    }
                    sb2Var.b(z2, false, nm.X2(ki6.a0(null, null, i, fj3.s(this.q6))), ki6.M0(2131748177, null), new z20((byte) 2));
                    return;
                }
                final long j3 = rzcVar.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    sb2 sb2Var2 = this.l1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2Var2.b(z, false, nm.V2(s7b.c1(ki6.a0(null, null, 2131748219, fj3.s(this.q6), ki6.E(this.z8.send_paid_messages_stars, ',')), 1.0f, null)), ki6.M0(2131748111, null), new View.OnClickListener(this) {
                        public final yv1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            yv1 yv1Var = this.b;
                            switch (b) {
                                case 0:
                                    yv1Var.T9(j32);
                                    return;
                                default:
                                    yv1Var.U9(j32);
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
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        S7();
        if (!getMessagesController().T3() && getMessagesController().M3 <= 0 && getMessagesController().g4 < 2 && !getUserConfig().p() && (arrayList = this.R6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                xa7 xa7Var = (xa7) arrayList.get(i);
                if (xa7Var != null && !xa7Var.b4() && ((xa7.e5(xa7Var.k) || xa7Var.t4()) && !xa7Var.S4() && (xa7Var.k.media_unread || pe2.V(this.e)))) {
                    xxe.z(xa7Var, false);
                }
            }
        }
        this.Y3 = false;
        T7();
        ArrayList arrayList2 = xxe.S;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        d21 d21Var = this.Kc;
        if (d21Var != null) {
            d21Var.a(false);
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
            rs1 rs1Var = this.e0;
            if (rs1Var != null) {
                rs1Var.v1();
                rs1 rs1Var2 = this.e0;
                rs1Var2.X0 = false;
                oz1 oz1Var = rs1Var2.Y0;
                if (oz1Var != null) {
                    oz1Var.s(false);
                }
            }
            this.ic = false;
        }
        if (this.O1 != null) {
            nm.i3(new kq1(this, (byte) 1), 600L);
        }
        if (this.M4 && !this.N4) {
            this.N4 = true;
            n41 I = u41.b0(this).I(2131623993, ki6.M0(2131743046, null), ki6.M0(2131743048, null));
            I.j = 5000;
            I.w = new kq1(this, (byte) 2);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        rf2 rf2Var = this.Ha;
        if (rf2Var != null && rf2Var.d()) {
            this.Ha.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        xa7 xa7Var;
        long j;
        long j2;
        long j3;
        xr1 xr1Var = this.t1;
        if (xr1Var != null) {
            ViewTreeObserver viewTreeObserver = xr1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new tq1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        T5(true);
        if (!nm.S1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.D0() || !PhotoViewer.s0().W0()) && (xa7Var = MediaController.x().y0) != null && xa7.Y4(xa7Var.k)) {
                    PhotoViewer.s0().U1(null, this, this.Na);
                    getFileLoader().f0(xa7Var.I0(), false);
                    MediaController.x().l(true, true, false, true);
                    PhotoViewer s0 = PhotoViewer.s0();
                    if (xa7Var.D != 0) {
                        j = this.q6;
                        j2 = this.i7;
                        j3 = b();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (s0.n1(xa7Var, null, null, null, null, null, null, 0, this.pb, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.s0().n4 = this;
                    }
                    P7(false);
                    MediaController.x().z0 = null;
                }
            } else if (PhotoViewer.D0() && PhotoViewer.s0().p2) {
                PhotoViewer s02 = PhotoViewer.s0();
                if (s02.J2.c0()) {
                    if (s02.c3) {
                        s02.J2.r0(false);
                    }
                    MediaController x = MediaController.x();
                    ccf ccfVar = s02.J2;
                    xa7 xa7Var2 = s02.V4;
                    if (ccfVar != null && xa7Var2 != null) {
                        int i = xa7Var2.K1;
                        og4.I(i).f0(xa7Var2.I0(), true);
                        x.J0 = false;
                        x.m();
                        x.I0 = ccfVar;
                        x.y0 = xa7Var2;
                        int i2 = x.q0 + 1;
                        x.q0 = i2;
                        ccfVar.N = new ku6(x, i2, xa7Var2, (byte) 0);
                        x.T0 = false;
                        TextureView textureView = x.K0;
                        if (textureView != null) {
                            ccfVar.z0(textureView);
                        }
                        x.d(xa7Var2);
                        x.l0();
                        x.k0 = false;
                        xa7 xa7Var3 = x.y0;
                        x.y0 = xa7Var2;
                        if (!fna.k(true)) {
                            x.v0(x.s);
                        }
                        x.u0(x.y0);
                        yv7.f(i).k(yv7.j2, xa7Var2, xa7Var3);
                    }
                    s02.J2 = null;
                }
                PhotoViewer.s0().A(false, true);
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
        oq1 oq1Var = this.Fa;
        float f = 0.0f;
        if (z && this.Aa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof yv1) {
                this.W4 = true;
                yv1 yv1Var = (yv1) eVar;
                yv1Var.Ca = this;
                this.fragmentView.setAlpha(0.0f);
                this.q1.setSkipBackgroundDrawing(true);
                this.t1.setTranslationY(nm.M(8.0f));
                this.t1.getAvatarImageView().setAlpha(0.0f);
                this.t1.getAvatarImageView().setTranslationY(-nm.M(8.0f));
                this.Ba = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                rs1 rs1Var = this.e0;
                if (rs1Var != null) {
                    rs1Var.measure(View.MeasureSpec.makeMeasureSpec(nm.q.x, 1073741824), -2146483649);
                }
                us1 us1Var = this.X;
                if (us1Var != null) {
                    us1Var.measure(View.MeasureSpec.makeMeasureSpec(nm.q.x, 1073741824), -2146483649);
                }
                rs1 rs1Var2 = this.e0;
                if (rs1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = rs1Var2.getMeasuredHeight();
                }
                us1 us1Var2 = this.X;
                if (us1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = us1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                rs1 rs1Var3 = yv1Var.e0;
                if (rs1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = rs1Var3.getMeasuredHeight();
                }
                us1 us1Var3 = this.X;
                if (us1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = us1Var3.getMeasuredHeight();
                }
                this.xa = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new rl(this, yv1Var, (byte) 6));
                hd();
                AnimatorSet animatorSet = new AnimatorSet();
                this.Ea = animatorSet;
                animatorSet.addListener(new mr1(this, yv1Var, runnable));
                this.Ea.setDuration(300L);
                this.Ea.setInterpolator(h63.f);
                this.Ea.playTogether(ofFloat2);
                nm.i3(oq1Var, 200L);
                return this.Ea;
            }
        }
        if (this.Sa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof uue) {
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
                ofFloat.addUpdateListener(new bg0(this, (byte) 1));
                this.Ta = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                pu1 pu1Var = this.q1;
                if (pu1Var != null) {
                    pu1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Ea = animatorSet2;
                animatorSet2.addListener(new nr1(this, z, runnable));
                this.Ea.setDuration(150L);
                this.Ea.playTogether(ofFloat);
                if (z) {
                    nm.i3(oq1Var, 200L);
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
        ze zeVar = this.T;
        if (zeVar != null && dialog == zeVar) {
            getMessagesController().V(0, this.q6, false);
            jr5 jr5Var = this.parentLayout;
            if (jr5Var != null && !jr5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        nqa nqaVar;
        nm.r(this.Jb);
        t10 t10Var = this.Bb;
        if (t10Var != null) {
            t10Var.w = null;
            vta vtaVar = (vta) t10Var.d;
            if (vtaVar.g(t10Var)) {
                vtaVar.a(false);
            }
        }
        long j = this.q6;
        int[] iArr = xxe.P;
        ArrayList arrayList = new ArrayList(xxe.U.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xa7 xa7Var = (xa7) obj;
            if (xa7.E0(xa7Var.k) == j) {
                xxe.B(xa7Var);
            }
        }
        getMessagesController().K4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        w02 w02Var = this.g4;
        if (w02Var != null) {
            nm.r(w02Var.f);
            w02Var.L = false;
            ef4 ef4Var = w02Var.h;
            ef4Var.e &= ef4Var.d;
            ef4Var.b();
            te4 te4Var = w02Var.J;
            if (te4Var != null) {
                te4Var.a.b(false);
                te4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = ue4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            rs1Var.m1();
        }
        xr1 xr1Var = this.t1;
        if (xr1Var != null && (nqaVar = xr1Var.g0) != null) {
            nqaVar.b(xr1Var.K);
        }
        js1 js1Var = this.b2;
        if (js1Var != null && js1Var.getAdapter() != null) {
            this.b2.getAdapter().P();
        }
        w51 w51Var = this.c2;
        if (w51Var != null) {
            w51Var.d();
        }
        s sVar = this.u3;
        if (sVar != null) {
            sVar.q();
        }
        my2 e = my2.e();
        if (e.l == this.Q9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.oa);
        yv7.e().j(this.pa);
        getNotificationCenter().j(this.qa);
        getNotificationCenter().j(this.ra);
        T7();
        kq1 kq1Var = this.i6;
        if (kq1Var != null) {
            nm.r(kq1Var);
            this.i6 = null;
        }
        yv7 notificationCenter = getNotificationCenter();
        et1 et1Var = this.Wa;
        notificationCenter.getClass();
        boolean z2 = y21.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(et1Var)) {
                notificationCenter.o();
            }
            gj7 messagesController = getMessagesController();
            long j2 = this.q6;
            if (this.k4 == 1) {
                z = true;
            } else {
                z = false;
            }
            messagesController.f5(j2, z, false);
            if (this.A4) {
                this.A4 = false;
                getMessagesController().s4(this.q6);
            }
            fha fhaVar = this.Tb;
            if (fhaVar != null) {
                fhaVar.a();
                this.Tb = null;
            }
            getNotificationCenter().n(this, yv7.s);
            if (this.k4 == 0 && nm.S1()) {
                getNotificationCenter().k(yv7.j0, Long.valueOf(this.q6), Long.valueOf(b()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController x = MediaController.x();
                if (x.J1 == null) {
                    x.J1 = new bx(x, (byte) 9);
                }
                a.d.postDelayed(x.J1, 5000L);
            }
            h64 h64Var = this.X3;
            if (h64Var != null) {
                h64Var.g();
            }
            if (this.f != null) {
                getMessagesController().m1.remove(Long.valueOf(this.f.id));
            }
            nm.C2(getParentActivity(), this.classGuid);
            w51 w51Var2 = this.c2;
            if (w51Var2 != null) {
                w51Var2.C0();
                this.c2 = null;
            }
            nm.P3(getParentActivity());
            if (pe2.T(this.e)) {
                getMessagesController().q5(this.e, this.classGuid, true, null);
                vub vubVar = this.y8;
                if (vubVar != null && vubVar.linked_chat_id != 0) {
                    getMessagesController().q5(getMessagesController().O0(Long.valueOf(this.y8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            qu1 qu1Var = this.D9;
            if (qu1Var != null) {
                qu1Var.e(false);
            }
            es1 es1Var = this.F0;
            if (es1Var != null) {
                es1Var.N();
            }
            zs1 zs1Var = this.fb;
            if (zs1Var != null) {
                zs1Var.c();
            }
            this.Ka = null;
            jr5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!fe ? 1 : 0);
                jr5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((df0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            fe = false;
            d21 d21Var = this.Kc;
            if (d21Var != null) {
                d21Var.a(false);
                this.Kc = null;
            }
            yd2 yd2Var = this.Pa;
            yv1 yv1Var = yd2Var.a;
            ArrayList arrayList2 = yd2Var.f;
            ArrayList arrayList3 = yd2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                yv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                yv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            x09 x09Var = this.B8;
            if (x09Var != null) {
                x09Var.b(true);
                this.B8 = null;
            }
            q3b q3bVar = this.Gd;
            if (q3bVar != null) {
                q3bVar.setMessageCell(null);
                nm.F2(this.Gd);
                this.Gd = null;
                return;
            }
            return;
        }
        fn4.g("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.sc = true;
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null && xa7.Y4(xa7Var.k)) {
            MediaController.x().k(true, true);
        } else {
            MediaController.x().o0(this.U8, null, null, false);
        }
        q3b q3bVar = this.Gd;
        if (q3bVar != null) {
            q3bVar.setMessageCell(null);
            nm.F2(this.Gd);
            this.Gd = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        w51 w51Var;
        w51 w51Var2;
        boolean z;
        boolean z2;
        boolean z3;
        v22 v22Var;
        rs1 rs1Var = this.e0;
        boolean z4 = false;
        if (rs1Var != null && i == 2 && rs1Var.b4 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                vfa.B(rs1Var.U).n0(rs1Var.a4, rs1Var.b4);
            }
            rs1Var.b4 = null;
            rs1Var.a4 = null;
        }
        js1 js1Var = this.b2;
        if (js1Var != null && js1Var.getAdapter() != null) {
            x77 adapter = this.b2.getAdapter();
            if (i == 2) {
                qzc qzcVar = adapter.A0;
                if (qzcVar != null && qzcVar.bot_inline_geo) {
                    if (iArr.length > 0 && iArr[0] == 0) {
                        adapter.M0.p();
                    } else {
                        adapter.Q();
                    }
                }
            } else {
                adapter.getClass();
            }
        }
        if (i == 4) {
            w51 w51Var3 = this.c2;
            if (w51Var3 != null) {
                w51Var3.s1.p0();
            }
            hg2 hg2Var = this.Ka;
            if (hg2Var != null && (v22Var = hg2Var.Q1) != null) {
                v22Var.s1.p0();
            }
        } else if ((i == 5 || i == 30) && (w51Var = this.c2) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                w51Var.K0();
            }
        } else if ((i == 17 || i == 18) && (w51Var2 = this.c2) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w51Var2.s1;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.l0(z4);
            this.c2.s1.p0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
                String M0 = ki6.M0(2131689472, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131746877, null);
                alertDialog$Builder.g(ki6.M0(2131746865, null), new gq1(this, (byte) 3));
                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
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
                    yhf.l(this.e, null, this.x8, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                qzc qzcVar2 = this.f;
                if (i == 102) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rzc rzcVar = this.z8;
                if (rzcVar != null && rzcVar.video_calls_available) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yhf.m(qzcVar2, z2, z3, getParentActivity(), getMessagesController().c2(this.f.id), getAccountInstance());
                return;
            }
            yhf.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.onResume():void");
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
            d75 d75Var = this.N;
            if (d75Var != null) {
                Iterator it = d75Var.w.iterator();
                while (it.hasNext()) {
                    gn0 gn0Var = ((in0) it.next()).k0;
                    if (gn0Var != null) {
                        gn0Var.h = true;
                    }
                }
            }
            d75 d75Var2 = this.O;
            if (d75Var2 != null) {
                Iterator it2 = d75Var2.w.iterator();
                while (it2.hasNext()) {
                    gn0 gn0Var2 = ((in0) it2.next()).k0;
                    if (gn0Var2 != null) {
                        gn0Var2.h = true;
                    }
                }
            }
            Paint paint = this.f9;
            if (paint != null) {
                paint.setColor(getThemedColor(aje.m8));
            }
            RadialProgressView radialProgressView = this.w0;
            if (radialProgressView != null) {
                if (fna.B0) {
                    i2 = aje.Ea;
                } else {
                    i2 = aje.Tc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            vs1 vs1Var = this.h1;
            if (vs1Var != null) {
                vs1Var.setAccentColor(getThemedColor(aje.xi));
            }
            vy0 vy0Var = this.M0;
            if (vy0Var != null && vy0Var.getBackground() != null && ((themedColor4 = getThemedColor(aje.xi)) != this.P0 || this.hc != aje.I.o())) {
                this.P0 = themedColor4;
                this.hc = aje.I.o();
                Drawable background = this.M0.getBackground();
                aje.G1(background, themedColor4, false);
                aje.G1(background, sie.b(themedColor4), true);
            }
            Ib();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        Set<p7> set = this.Z0;
        Set<p7> set2 = this.Y0;
        try {
            RadialProgressView radialProgressView2 = this.N0;
            if (radialProgressView2 != null) {
                radialProgressView2.setProgressColor(getThemedColor(this.O0));
            }
            NumberTextView numberTextView = this.Y2;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(aje.Qe));
            }
            RadialProgressView radialProgressView3 = this.d3;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(aje.Pe));
            }
            kd6 kd6Var = this.m2;
            if (kd6Var != null && this.W0) {
                kd6Var.setEmojiColor(getThemedColor(aje.Re));
            }
            if (this.T0 != null && (themedColor3 = getThemedColor(aje.s6)) != this.Q0) {
                this.Q0 = themedColor3;
                this.T0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.U0 != null && (themedColor2 = getThemedColor(aje.xi)) != this.R0) {
                this.R0 = themedColor2;
                this.U0.setTint(themedColor2);
            }
            if (this.V0 != null && (themedColor = getThemedColor(aje.B6)) != this.S0) {
                this.S0 = themedColor;
                this.V0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            jp8 jp8Var = this.Wd;
            if (jp8Var != null && (i = this.X0) >= 0) {
                jp8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(aje.j7);
                for (p7 p7Var : set2) {
                    if (p7Var != null) {
                        p7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int v0 = aje.v0(null, aje.j7, false);
                for (p7 p7Var2 : set) {
                    if (p7Var2 != null) {
                        p7Var2.a(v0, v0);
                    }
                }
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        lw1 lw1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = yv7.r;
        int i2 = yv7.L2;
        int i3 = yv7.I0;
        int i4 = yv7.s;
        if (z) {
            if (!this.l6) {
                this.l6 = true;
                vd();
            }
            iArr = this.oa == 0 ? new int[]{i, i4, i3, i2, yv7.C} : new int[]{i, i4, i3, i2};
            this.k6 = false;
            if (!z2) {
                this.m6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = n6f.D(this.f) ? new int[]{i, i4, i3, i2, yv7.X} : null;
            rs1 rs1Var = this.e0;
            if (rs1Var != null && (lw1Var = rs1Var.K2) != null) {
                nm.r(lw1Var);
                rs1Var.K2 = null;
            }
        }
        w5();
        this.oa = getNotificationCenter().p(iArr, this.oa, true);
    }

    public final void p5() {
        vs1 vs1Var;
        us1 us1Var;
        us1 us1Var2;
        rs1 rs1Var = this.e0;
        if (rs1Var != null && rs1Var.r4) {
            MediaController.x().R = false;
            return;
        }
        tub tubVar = this.e;
        if (tubVar != null && !pe2.v(tubVar)) {
            MediaController.x().R = false;
        } else if (!a.x && (((vs1Var = this.h1) == null || vs1Var.getVisibility() != 0) && (((us1Var = this.X) == null || us1Var.getVisibility() != 0) && ((us1Var2 = this.k3) == null || us1Var2.getVisibility() != 0)))) {
            MediaController.x().R = true;
        } else {
            MediaController.x().R = false;
        }
    }

    public final ArrayList p6(xa7 xa7Var, boolean z) {
        ArrayList t = ss6.t(xa7Var);
        int j1 = xa7Var.j1();
        xa7Var.D0();
        if (j1 != 0) {
            ArrayList arrayList = this.R6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                xa7 xa7Var2 = (xa7) arrayList.get(size);
                if ((xa7.E0(xa7Var2.k) != this.i7 || xa7.E0(xa7Var.k) == this.i7) && (((this.h == null && xa7Var2.j1() > j1) || (this.h != null && xa7Var2.j1() < j1)) && ((xa7.e5(xa7Var2.k) || xa7Var2.t4()) && !xa7Var2.f5() && !xa7Var2.s4() && (!z || (xa7Var2.k.media_unread && !xa7Var2.a4()))))) {
                    t.add(xa7Var2);
                }
            }
        }
        return t;
    }

    public final int p7(int i) {
        return (int) du2.C((((this.E0.getMeasuredHeight() - this.kb) - this.Y9) - this.w.e()) - nm.M(53.0f), i, 2.0f, -nm.M(2.0f));
    }

    public final boolean p8() {
        nwe nweVar = this.k2;
        if (nweVar != null) {
            return nweVar.c;
        }
        if (pe2.c0(this.e) && O4()) {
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
            rl5 a = rl5.a(this.currentAccount);
            String str = this.N3;
            int i = this.classGuid;
            int i2 = this.h4;
            int i3 = this.s6;
            this.s6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.U7 != 0) {
            gj7 messagesController = getMessagesController();
            long j2 = this.q6;
            long j3 = this.i7;
            int i4 = this.U7;
            int i5 = this.classGuid;
            int i6 = this.k4;
            long j4 = this.w4;
            int i7 = this.G4;
            int i8 = this.s6;
            this.s6 = i8 + 1;
            messagesController.l3(j2, j3, false, 30, 0, i4, true, 0, i5, 4, i6, j4, i7, i8, this.B4);
        } else if (this.R7 != 0 && (!u8() || this.R7 == this.k8 || this.B4)) {
            this.V7 = this.R7;
            int i9 = this.G7;
            if (i9 != 0) {
                this.i7 = i9;
                gj7 messagesController2 = getMessagesController();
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
                messagesController2.l3(j5, 0L, z, b, i10, 0, true, 0, i11, 3, i12, j6, i13, i14, this.B4);
            } else {
                gj7 messagesController3 = getMessagesController();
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
                messagesController3.l3(j7, j8, z2, b2, i15, 0, true, 0, i16, 3, i17, j9, i18, i19, this.B4);
            }
        } else if (this.F7) {
            this.s6++;
        } else {
            gj7 messagesController4 = getMessagesController();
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
            messagesController4.l3(j10, j11, z3, b3, i20, 0, true, 0, i21, 2, i22, j12, i23, i24, this.B4);
        }
        int i25 = this.k4;
        if (i25 == 0 || (i25 == 3 && o7() == getUserConfig().e())) {
            if (u8() && !this.B4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.s6));
            gj7 messagesController5 = getMessagesController();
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
            messagesController5.l3(j13, j14, false, 1, 0, 0, true, 0, i26, 2, 1, j15, i27, i28, this.B4);
        }
    }

    public final boolean pa() {
        rs1 rs1Var = this.e0;
        boolean z = rs1Var.r3;
        if (z) {
            rs1Var.n2();
            this.W3 = true;
        }
        nm.l3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void pb(boolean z) {
        xa7 xa7Var = this.i8;
        if (xa7Var != null) {
            if (z) {
                boolean[] zArr = this.b7;
                zArr[1] = true;
                zArr[0] = true;
                this.g8 = 0;
                this.h7 = 0;
            }
            this.c8 = 0;
            this.d8 = false;
            mb(xa7Var);
            this.i8 = null;
        }
    }

    public final void pc(boolean r31, defpackage.xa7 r32, defpackage.xa7 r33, java.util.ArrayList r34, defpackage.j2d r35, boolean r36, int r37, defpackage.pv1 r38, boolean r39, long r40, defpackage.hd7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.pc(boolean, xa7, xa7, java.util.ArrayList, j2d, boolean, int, pv1, boolean, long, hd7, boolean):void");
    }

    public final void pd(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.pd(boolean):void");
    }

    @Override
    public final boolean q() {
        return this.X9;
    }

    public final boolean q5(boolean z, boolean z2) {
        rs1 rs1Var = this.e0;
        if (rs1Var == null || !rs1Var.b1()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Na, getParentActivity());
            boolean z3 = this.e0.g1;
            ze zeVar = alertDialog$Builder.a;
            if (z3) {
                zeVar.V = ki6.M0(2131751318, null);
                zeVar.X = ki6.M0(2131751319, null);
            } else {
                zeVar.V = ki6.M0(2131751315, null);
                zeVar.X = ki6.M0(2131751316, null);
            }
            alertDialog$Builder.j(ki6.M0(2131751317, null), new j61(this, z2, (byte) 2));
            alertDialog$Builder.g(ki6.M0(2131751694, null), null);
            showDialog(zeVar);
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
            xa7 xa7Var = (xa7) arrayList.get(i3);
            int i4 = xa7Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.H0.Q.add(xa7Var);
            }
            i3++;
        }
        cs1 cs1Var = this.E0;
        if (cs1Var != null) {
            cs1Var.setEmptyView(null);
        }
        if (this.H0.Q.isEmpty()) {
            Hc(true);
        }
        ku1 ku1Var = this.H0;
        ku1Var.P = true;
        ku1Var.J(true);
        o6();
        UndoView undoView = this.R3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.q6, 81, new Runnable() {
            @Override
            public final void run() {
                long j;
                yv1 yv1Var = yv1.this;
                gj7 messagesController = yv1Var.getMessagesController();
                long j2 = yv1Var.q6;
                if (pe2.T(yv1Var.e)) {
                    j = yv1Var.q6;
                } else {
                    j = 0;
                }
                messagesController.b0(j2, j, i, i2, z, new qo1(yv1Var, (byte) 25));
            }
        }, new qo1(this, (byte) 18));
    }

    public final int q7(xa7 xa7Var) {
        return p7(f7(xa7Var, !TextUtils.isEmpty(this.o8))) - Bb(xa7Var);
    }

    public final boolean q8() {
        if (this.q0 != null && v8()) {
            return true;
        }
        return false;
    }

    public final void q9(View view, boolean[] zArr, m8 m8Var, View view2) {
        int i;
        int i2;
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets != null) {
            i = rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        } else {
            i = 0;
        }
        if (i > 0 && !zArr[0] && m8Var == this.p9 && m8Var.isShowing() && view2.isLaidOut()) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int height = (view2.getHeight() + iArr[1]) - (view.getHeight() - i);
            int i3 = nm.m;
            int i4 = this.s9;
            if (height > 0) {
                i2 = nm.M(8.0f) + height;
            } else {
                i2 = 0;
            }
            int max = Math.max(i3, i4 - i2);
            if (max != this.s9) {
                zArr[0] = true;
                int i5 = this.r9;
                this.s9 = max;
                m8Var.update(i5, max, -1, -1);
            }
        }
    }

    public final void qb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.qb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void qc(boolean z, j2d j2dVar, boolean z2, boolean z3) {
        pc(z, null, null, null, j2dVar, true, 0, null, z2, 0L, null, z3);
    }

    public final void qd() {
        xa7 xa7Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                cs1 cs1Var = this.E0;
                if (cs1Var != null) {
                    int childCount = cs1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.E0.getChildAt(i);
                        if (childAt instanceof od2) {
                            xa7Var = ((od2) childAt).getMessageObject();
                        } else {
                            xa7Var = null;
                        }
                        if (xa7Var != null && xa7Var.j1() < 0) {
                            long j = xa7Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.x();
                return;
            }
            xa7 xa7Var2 = SecretMediaViewer.d().j0;
            if (xa7Var2 != null && !xa7Var2.a4()) {
                MediaController.x();
                xa7Var2.j1();
            }
        }
    }

    public final void r5() {
        if (!this.cd) {
            this.cd = true;
            if (!this.dd && this.k4 == 0 && !getMessagesController().J1().b && getMessagesController().J1().c() > 2) {
                if (this.O1 != null && gj7.g1().getInt("savedhint", 0) < 1) {
                    this.O1.y();
                    this.dd = true;
                    gj7.g1().edit().putInt("savedhint", gj7.g1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", gj7.g1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.P1 != null && gj7.g1().getInt("savedsearchhint", 0) < 1) {
                    this.P1.y();
                    this.dd = true;
                    gj7.g1().edit().putInt("savedsearchhint", gj7.g1().getInt("savedsearchhint", 0) + 1).apply();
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
                if (((xa7) arrayList.get(i2)).j1() == i) {
                    return arrayList;
                }
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            xa7 xa7Var = (xa7) arrayList.get(i4);
            if (xa7Var.j1() > 0) {
                i3 = Math.max(i3, xa7Var.k.date);
            }
        }
        if (i3 == 0) {
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            xa7 xa7Var2 = (xa7) arrayList.get(i5);
            if (xa7Var2.j1() < 0 && !xa7.s3(xa7Var2.j1()) && xa7Var2.k.date > i3) {
                arrayList2.add(0, xa7Var2);
            } else {
                arrayList3.add(xa7Var2);
            }
        }
        return arrayList3;
    }

    public final int r7(View view) {
        tg4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.E0.getMeasuredHeight() - view.getBottom()) - this.E0.getPaddingBottom()) + "} chatHeight=" + this.E0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.E0.getPaddingBottom());
        return (this.E0.getMeasuredHeight() - view.getBottom()) - this.E0.getPaddingBottom();
    }

    public final boolean r8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.E0 != null && fna.c()) {
            Boolean bool = this.mc;
            if (bool == null) {
                bool = Boolean.valueOf(crh.e(360928));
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
                    if (fna.o() != 0 && !this.Aa && this.fragmentBeginToShow) {
                        if (z && this.k7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable m = this.Na.m();
                        pu1 pu1Var = this.q1;
                        if (pu1Var != null) {
                            m = pu1Var.getBackgroundImage();
                        }
                        if (m instanceof wn7) {
                            wn7 wn7Var = (wn7) m;
                            if (wn7Var.F != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    wn7Var.d();
                                    if (wn7Var.F) {
                                        wn7Var.f = 1.0f - ((wn7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        wn7Var.d = true;
                                    }
                                }
                                wn7Var.F = z2;
                                wn7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                wn7Var.E = f3;
                                wn7Var.A();
                            } else if (z2) {
                                wn7Var.A();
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

    public final void rc(ArrayList arrayList) {
        pc(true, null, null, arrayList, null, true, 0, null, false, 0L, null, true);
    }

    public final void rd(xa7 xa7Var, boolean z) {
        if (this.H0 == null) {
            return;
        }
        getNotificationCenter().d(new eg7(this, xa7Var, z, (byte) 9));
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.u8 = bundle.getString("path");
    }

    @Override
    public final u92 s() {
        return this.t1;
    }

    public final void s5() {
        od2 od2Var;
        ym5 ym5Var;
        boolean z;
        TLRPC.Message message;
        qfc qfcVar;
        ym5 ym5Var2 = this.Q1;
        if (ym5Var2 != null && !ym5Var2.c0 && !this.fd && this.cd && !this.Pd.f && System.currentTimeMillis() - this.ed > 1800 && gj7.g1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.E0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.E0.getChildAt(childCount);
                    if (childAt instanceof od2) {
                        od2Var = (od2) childAt;
                        jd9 jd9Var = od2Var.R;
                        xa7 primaryMessageObject = od2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (qfcVar = message.reactions) == null) {
                            z = false;
                        } else {
                            z = qfcVar.reactions_as_tags;
                        }
                        if (z && !jd9Var.s.isEmpty()) {
                            od2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + jd9Var.c;
                            if (f >= nm.M(240.0f) && f <= (nm.q.y - nm.M(25.0f)) - nm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    od2Var = null;
                    break;
                }
            }
            if (od2Var != null) {
                jd9 jd9Var2 = od2Var.R;
                this.fd = true;
                od2Var.getLocationInWindow(iArr);
                this.Q1.setTranslationY(((iArr[1] - ym5Var.getTop()) - nm.M(120.0f)) + jd9Var2.c);
                this.Q1.q(0.0f, (((gd9) jd9Var2.s.get(0)).z / 2.0f) + (-nm.M(16.0f)) + iArr[0] + jd9Var2.b);
                this.Q1.y();
                gj7.g1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            nm.r(new m00(this, (byte) 17));
            nm.i3(new m00(this, (byte) 17), 2000L);
        }
    }

    public final void s6(od2 od2Var, xa7 xa7Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        od2 od2Var2;
        int i2;
        j2d j2dVar;
        int i3;
        int i4;
        xa7 xa7Var2 = xa7Var;
        final fx0 fx0Var = new fx0(this, xa7Var2, characterStyle, (byte) 23);
        g16 L = g16.L(this, od2Var);
        q2a q2aVar = new q2a(getParentActivity(), this.Na);
        L.p = new on1(q2aVar, (byte) 0);
        if (!str.startsWith("video?") && !e21.g(Uri.parse(str), false, null)) {
            z = true;
        } else {
            z = false;
        }
        boolean X2 = getMessagesController().X2(str);
        if (X2 && z) {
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
            od2Var2 = od2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231938;
            } else {
                i3 = 2131232280;
            }
            if (z2 && !z3) {
                i4 = 2131747356;
            } else {
                i4 = 2131747382;
            }
            String M0 = ki6.M0(i4, null);
            z4 = z;
            i = 2131232280;
            str2 = "mailto:";
            lg7 lg7Var = new lg7(this, str, characterStyle, xa7Var2, od2Var, z2, z3, fx0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            xa7Var2 = xa7Var2;
            z6 = z2;
            od2Var2 = od2Var;
            L.b(i3, M0, lg7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, ki6.M0(2131747358, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    fx0 fx0Var2 = fx0Var;
                    yv1 yv1Var = this;
                    switch (b) {
                        case 0:
                            yv1Var.d9(fx0Var2, str3);
                            return;
                        default:
                            yv1Var.e9(fx0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !X2) {
            L.b(2131231938, ki6.M0(2131747356, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    fx0 fx0Var2 = fx0Var;
                    yv1 yv1Var = this;
                    switch (b) {
                        case 0:
                            yv1Var.d9(fx0Var2, str3);
                            return;
                        default:
                            yv1Var.e9(fx0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia r1 = xa7.r1(xa7Var2);
        if ((r1 instanceof TLRPC.TL_messageMediaWebPage) && (j2dVar = r1.webpage) != null && j2dVar.cached_page != null && TextUtils.equals(j2dVar.url, str)) {
            L.b(2131231847, ki6.M0(2131747355, null), new qn1(this, xa7Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751686;
        } else if (startsWith) {
            i2 = 2131751684;
        } else {
            i2 = 2131751685;
        }
        L.b(2131232118, ki6.M0(i2, null), new di(this, str, xa7Var2, startsWith, (byte) 5), false);
        if (X2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232535, ki6.M0(2131742287, null), new sm1(this, str, (byte) 2), false);
        }
        q2aVar.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            q2aVar.f(od2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof j3f) {
            String d = e21.d(((j3f) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            q2aVar.f(od2Var2, characterStyle2, spannableString2, false);
        } else {
            q2aVar.f(od2Var2, characterStyle2, null, false);
        }
        showDialog(q2aVar);
    }

    public final rv1 s7() {
        rv1 rv1Var = this.Ed;
        if (rv1Var == null) {
            rv1 rv1Var2 = new rv1(this);
            this.Ed = rv1Var2;
            return rv1Var2;
        }
        return rv1Var;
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
        iii iiiVar = this.Sd;
        float d = g59.d(1.0f, f, 1.0f - ((float[]) iiiVar.b)[5], 1.0f);
        zv1 zv1Var = this.i1;
        if (zv1Var != null) {
            zv1Var.setTotalVisibilityFactor(d);
        }
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            rs1Var.setTranslationY(nm.M(54.0f) * d);
        }
        us1 us1Var = this.k3;
        if (us1Var != null) {
            us1Var.setTranslationY(nm.M(54.0f) * d);
        }
        vs1 vs1Var = this.h1;
        if (vs1Var != null) {
            vs1Var.setTranslationY(nm.M(54.0f) * d);
        }
        us1 us1Var2 = this.X;
        if (us1Var2 != null) {
            us1Var2.setTranslationY(nm.M(54.0f) * d);
        }
        tb2 tb2Var = this.Y;
        if (tb2Var != null) {
            tb2Var.setInputBubbleAlpha((int) ((1.0f - d) * 255.0f));
            this.Y.setInputBubbleTranslationY(nm.M(54.0f) * d);
        }
        jd();
        vs1 vs1Var2 = this.h1;
        fo0 fo0Var = this.Ld;
        if (vs1Var2 != null) {
            vs1Var2.setTotalVisibilityFactor((1.0f - fo0Var.e) * ((float[]) iiiVar.b)[3]);
        }
        ve2 ve2Var = this.ya;
        if (ve2Var != null) {
            float f2 = fo0Var.e;
            if (ve2Var.W != f2) {
                ve2Var.W = f2;
                this.fragmentView.invalidate();
            }
        }
        J5();
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        qo1 qo1Var = this.Za;
        if (qo1Var != null) {
            nm.r(qo1Var);
        }
        rs1 rs1Var = this.e0;
        if (rs1Var != null && this.q1 != null && rs1Var.getAdjustPanLayoutHelper() != null && !this.e0.getAdjustPanLayoutHelper().f) {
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

    public final void sc(xa7 xa7Var) {
        pc(true, xa7Var, null, null, null, true, 0, null, false, 0L, null, true);
    }

    public final void sd(xa7 xa7Var, boolean z) {
        xa7 xa7Var2;
        if (this.H0 != null && this.fragmentView != null) {
            ra7 ra7Var = (ra7) this.U6.f(xa7Var.h1());
            if (ra7Var != null) {
                ArrayList arrayList = ra7Var.d;
                es1 es1Var = this.F0;
                if (es1Var != null) {
                    es1Var.U(ra7Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((xa7) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((xa7) arrayList.get(i)).H = true;
                    }
                }
                this.H0.J(true);
                return;
            }
            xa7 xa7Var3 = (xa7) this.L6[0].get(xa7Var.j1());
            if (z) {
                xa7Var.M1 = true;
                xa7Var.H = true;
            }
            if (this.H0.R) {
                xo6 xo6Var = this.ac;
                if (xo6Var != null) {
                    xa7Var2 = (xa7) xo6Var.f(xa7Var.j1());
                } else {
                    xa7Var2 = null;
                }
                int indexOf = this.H0.T.indexOf(xa7Var2);
                if (xa7Var2 != null && z) {
                    xa7Var2.M1 = true;
                    xa7Var2.H = true;
                }
                if (indexOf >= 0) {
                    ku1 ku1Var = this.H0;
                    ku1Var.g(ku1Var.N + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.R6.indexOf(xa7Var3);
            if (indexOf2 >= 0) {
                ku1 ku1Var2 = this.H0;
                ku1Var2.g(ku1Var2.N + indexOf2);
            }
        }
    }

    @Override
    public final void setInMenuMode(boolean z) {
        int i;
        super.setInMenuMode(z);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            r6 y = aVar.y();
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
        cs1 cs1Var;
        TLRPC.Message message;
        long j;
        ff0 ff0Var;
        float f;
        float f2;
        rs1 rs1Var;
        int i;
        float f3;
        super.setInPreviewMode(z);
        int i2 = 8;
        boolean z4 = true;
        if (this.f != null && this.u0 != null) {
            rzc c2 = getMessagesController().c2(this.f.id);
            if (c2 != null && c2.phone_calls_available) {
                this.ua = !this.inPreviewMode;
                this.u0.e(0);
            } else {
                this.ua = false;
                this.u0.e(8);
            }
        }
        xr1 xr1Var = this.t1;
        float f4 = 0.0f;
        if (xr1Var != null) {
            xr1Var.setOccupyStatusBar(!z);
            xr1 xr1Var2 = this.t1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            xr1Var2.setLayoutParams(nqh.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        rs1 rs1Var2 = this.e0;
        if (rs1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            rs1Var2.setVisibility(i);
        }
        enb enbVar = this.w1;
        if (enbVar != null) {
            if (this.w5 && !z && ((rs1Var = this.e0) == null || !rs1Var.r4)) {
                i2 = 0;
            }
            enbVar.setVisibility(i2);
        }
        js1 js1Var = this.b2;
        if (js1Var != null) {
            ViewPropertyAnimator animate = js1Var.animate();
            if (!this.e0.r4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(h63.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                ff0Var = new ff0(false);
            } else {
                ff0Var = null;
            }
            aVar.setBackButtonDrawable(ff0Var);
            r7 r7Var = this.n0;
            if (r7Var != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                r7Var.setAlpha(f);
            }
            q6 q6Var = this.k0;
            if (q6Var != null) {
                if (!z) {
                    f4 = 1.0f;
                }
                q6Var.i = f4;
                r7 r7Var2 = q6Var.m;
                if (r7Var2 != null) {
                    r7Var2.setAlpha(f4);
                }
            }
        }
        cs1 cs1Var2 = this.E0;
        if (cs1Var2 != null) {
            int childCount = cs1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                cs1Var = this.E0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = cs1Var.getChildAt(i3);
                xa7 a = hwg.a(childAt);
                if (a != null && (message = a.k) != null && message.media_unread && message.mentioned) {
                    if (!xa7.e5(message) && !a.t4()) {
                        int i4 = this.I6 - 1;
                        this.I6 = i4;
                        if (i4 <= 0) {
                            this.I6 = 0;
                            this.J6 = true;
                            Bc(false);
                        } else {
                            this.C1.c(2, i4, true);
                        }
                        gj7 messagesController = getMessagesController();
                        int j1 = a.j1();
                        if (pe2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.A3(j, j1, this.q6);
                        a.k.media_unread = false;
                    }
                    if (childAt instanceof od2) {
                        od2 od2Var = (od2) childAt;
                        od2Var.setHighlighted(false);
                        od2Var.E3();
                    }
                }
                i3++;
            }
            cs1Var.setItemAnimator(null);
        }
        fd(false);
        Ld();
        ls1 ls1Var = this.q2;
        if (ls1Var != null) {
            if (!z && !this.yb) {
                z3 = true;
            } else {
                z3 = false;
            }
            ls1Var.setEnabled(z3);
        }
        ls1 ls1Var2 = this.s2;
        if (ls1Var2 != null) {
            if (!z && !this.yb) {
                z2 = true;
            } else {
                z2 = false;
            }
            ls1Var2.setEnabled(z2);
        }
        ot1 ot1Var = this.Q2;
        if (ot1Var != null) {
            ot1Var.setEnabled(!isInPreviewMode());
        }
        pu1 pu1Var = this.q1;
        if (pu1Var != null) {
            if (this.inBubbleMode || this.yb || this.inPreviewMode) {
                z4 = false;
            }
            pu1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final boolean t(final defpackage.zm3 r24, final java.util.ArrayList r25, final java.lang.CharSequence r26, boolean r27, final boolean r28, final int r29, final int r30, defpackage.uue r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.t(zm3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, uue):boolean");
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
            ku1 ku1Var = this.H0;
            if (ku1Var.R) {
                int i6 = ku1Var.I;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().S0();
                    return;
                }
                return;
            }
            final int b = ku1Var.b();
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
                    rl5 a = rl5.a(this.currentAccount);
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
            nm.h3(new Runnable() {
                @Override
                public final void run() {
                    yv1.this.A8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void t6(CharacterStyle characterStyle, boolean z, xa7 xa7Var, od2 od2Var) {
        Object[] objArr;
        int i;
        j2d j2dVar;
        boolean z2;
        int i2;
        xa7 xa7Var2;
        xa7 xa7Var3;
        xa7 xa7Var4;
        j2d j2dVar2;
        xa7 xa7Var5;
        od2 od2Var2;
        xa7 messageObject;
        ArrayList arrayList;
        ra7 ra7Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!i8() && (xa7Var == null || (message = xa7Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            od2 od2Var3 = null;
            if (characterStyle instanceof g3f) {
                if (objArr == null || a() == 489000) {
                    ((g3f) characterStyle).a();
                    o6();
                    UndoView undoView = this.R3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && od2Var != null) {
                    od2Var.v3(-1);
                }
            } else if (characterStyle instanceof k3f) {
                qzc b2 = getMessagesController().b2(Utilities.B(((k3f) characterStyle).getURL()));
                if (b2 != null) {
                    gj7.w1(this.currentAccount).P3(b2, null, this, 0);
                }
                if (z && od2Var != null) {
                    od2Var.v3(-1);
                }
                ja(xa7Var, false, false);
            } else if (characterStyle instanceof gt4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((gt4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = od2Var.getMessageObject()) == null) {
                    od2Var2 = od2Var;
                } else {
                    if (messageObject.h1() != 0 && (ra7Var = (ra7) this.U6.f(messageObject.h1())) != null) {
                        arrayList = ra7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = ss6.t(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = ki6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    g16 L = g16.L(this, od2Var);
                    q2a q2aVar = new q2a(getParentActivity(), this.Na);
                    L.p = new on1(q2aVar, (byte) 0);
                    L.b(2131232118, ki6.M0(2131745896, null), new wn1(this, q2aVar, A, (byte) 0), false);
                    od2Var2 = od2Var;
                    L.b(2131232092, ki6.M0(2131745897, null), new xg7(this, L, messageObject, od2Var, A, tL_messageEntityFormattedDate, q2aVar, (byte) 5), false);
                    L.b(2131232277, ki6.M0(2131745895, null), new xn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, q2aVar, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    q2aVar.e(L);
                    q2aVar.f(od2Var2, characterStyle, spannableString, false);
                    showDialog(q2aVar);
                }
                if (od2Var2 != null) {
                    od2Var2.v3(-1);
                }
            } else if (characterStyle instanceof h3f) {
                String url = ((h3f) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    u6(od2Var, characterStyle, url.substring(4));
                    if (z && od2Var != null) {
                        od2Var.v3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.L6;
                if (xa7Var != null) {
                    if (url.startsWith("/")) {
                        if (e3f.h) {
                            rs1 rs1Var = this.e0;
                            tub tubVar = this.e;
                            if (tubVar == null || !tubVar.megagroup) {
                                z4 = false;
                            }
                            rs1Var.R1(xa7Var, url, z, z4);
                            if (!z && this.e0.getFieldText() == null) {
                                M7(false);
                            }
                        }
                        if (z && od2Var != null) {
                            od2Var.v3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.A(url).intValue();
                        if (xa7Var.r5()) {
                            j2dVar2 = xa7Var.k.media.webpage;
                            xa7Var4 = xa7Var;
                        } else {
                            xa7 xa7Var6 = xa7Var.C;
                            if (xa7Var6 != null && xa7Var6.r5()) {
                                xa7Var4 = xa7Var.C;
                                j2dVar2 = xa7Var4.k.media.webpage;
                            } else {
                                xa7Var4 = xa7Var;
                                j2dVar2 = null;
                            }
                        }
                        if (j2dVar2 != null) {
                            gz3.E0(this, xa7Var4, this.pb, j2dVar2.site_name, j2dVar2.title, j2dVar2.url, j2dVar2.embed_url, j2dVar2.embed_width, j2dVar2.embed_height, intValue, g8());
                            return;
                        }
                        if (!xa7.Y4(xa7Var4.k) && (xa7Var5 = xa7Var4.C) != null) {
                            if (xa7.E0(xa7Var5.k) == this.q6) {
                                c = 0;
                            }
                            xa7 xa7Var7 = (xa7) sparseArrayArr[c].get(xa7Var4.C.j1());
                            if (xa7Var7 == null) {
                                xa7Var4 = xa7Var4.C;
                            } else {
                                xa7Var4 = xa7Var7;
                            }
                        } else {
                            od2Var3 = od2Var;
                        }
                        xa7Var4.c0 = intValue / ((float) xa7Var4.P0());
                        Ha(od2Var3, xa7Var4);
                        return;
                    }
                }
                if (xa7Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.A(url).intValue();
                    if (!xa7Var.V3() && (xa7Var3 = xa7Var.C) != null) {
                        if (xa7.E0(xa7Var3.k) == this.q6) {
                            c2 = 0;
                        }
                        xa7Var2 = (xa7) sparseArrayArr[c2].get(xa7Var.C.j1());
                    } else {
                        xa7Var2 = xa7Var;
                    }
                    if (xa7Var2 != null) {
                        float f = intValue2;
                        float P0 = f / ((float) xa7Var2.P0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(xa7Var2)) {
                            xa7Var2.b0 = P0;
                            mediaController.f0(xa7Var2, P0);
                            if (mediaController.G()) {
                                mediaController.Q(xa7Var2);
                            }
                        } else {
                            xa7Var2.c0 = f / ((float) xa7Var2.P0());
                            mediaController.Q(xa7Var2);
                        }
                        if (z && od2Var != null) {
                            od2Var.v3(-1);
                        }
                        if (!xa7.e5(xa7Var2.k)) {
                            showDialog(new j40(getParentActivity(), this.Na));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c F = c.F(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    qzc[] qzcVarArr = new qzc[1];
                    qea qeaVar = new qea(this, od2Var, isValidAddress, substring, qzcVarArr, characterStyle);
                    if (isValidAddress) {
                        kr1 ka = ka(od2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (ka != null) {
                            ka.b = new yn1(zArr, (byte) 0);
                            ka.d();
                        }
                        F.q0(new zn1(this, zArr, ka, qzcVarArr, qeaVar, (byte) 0), substring);
                    } else {
                        qeaVar.run();
                    }
                    if (od2Var != null) {
                        od2Var.v3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    kr1 ka2 = ka(od2Var, characterStyle);
                    ?? tLMethod = new TLMethod();
                    tLMethod.number = substring2;
                    ka2.b = new fn1(this, getConnectionsManager().sendRequest(tLMethod, new hp0(this, ka2, od2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().x3, 1, true), (byte) 4);
                    ka2.d();
                    od2Var.v3(-1);
                } else {
                    za(characterStyle, url, z, od2Var, xa7Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    u6(od2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    s6(od2Var, xa7Var, characterStyle, url2);
                    if (od2Var != null) {
                        od2Var.v3(-1);
                    }
                } else {
                    ja(xa7Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        e21.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof j3f;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || nm.I3(url2)) {
                        if (xa7Var != null) {
                            i2 = xa7Var.j1();
                        } else {
                            i2 = 0;
                        }
                        if (Ea(url2, od2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (xa7Var != null) {
                            TLRPC.MessageMedia messageMedia = xa7Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (j2dVar = messageMedia.webpage) != null && j2dVar.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = xa7Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || e21.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    ue4.h.A(url2);
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(xa7Var) == null) {
                                        createArticleViewer(false).L(xa7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (xa7Var != null) {
                            i = xa7Var.j1();
                        } else {
                            i = 0;
                        }
                        if (!Ea(url2, od2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (e21.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Za(2, url2, characterStyle, od2Var, z2);
                }
            }
        }
    }

    public final long t7() {
        xa7 xa7Var;
        TLRPC.Message message;
        xa7 xa7Var2;
        TLRPC.Message message2;
        if (!pe2.p0(this.e) || !pe2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.w4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (xa7Var2 = this.M5) != null && (message2 = xa7Var2.k) != null) {
            return fj3.n(message2.saved_peer_id);
        }
        if (i == 0 && (xa7Var = this.K5) != null && (message = xa7Var.k) != null) {
            return fj3.n(message.saved_peer_id);
        }
        return j;
    }

    public final boolean t8() {
        if (getUserConfig().e() == a() && !getMessagesController().J1().b && getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void t9(ppb ppbVar, qzc qzcVar, TLRPC.TL_error tL_error) {
        ppbVar.side_menu_disclaimer_needed = false;
        ppbVar.inactive = false;
        if (tL_error == null) {
            sy6.e0(this.currentAccount).I0(false, true, null);
            wa(qzcVar.id, this.J8, false);
        }
    }

    public final void ta(boolean z, boolean z2) {
        if (this.W3) {
            nm.i3(new m00(this, (byte) 18), 200L);
            if (z2) {
                this.W3 = false;
            }
        }
        if (z && !this.yb) {
            nm.a3(getParentActivity(), this.classGuid);
        }
    }

    public final void tb(defpackage.od2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.tb(od2):void");
    }

    public final void tc(xa7 xa7Var, pv1 pv1Var) {
        pc(true, xa7Var, null, null, null, true, 0, pv1Var, false, 0L, null, true);
    }

    public final void td() {
        m8 m8Var;
        int i;
        if (this.h != null) {
            return;
        }
        cs1 cs1Var = this.E0;
        js1 js1Var = this.b2;
        if ((js1Var != null && js1Var.N) || ((m8Var = this.p9) != null && m8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        cs1Var.setImportantForAccessibility(i);
    }

    @Override
    public final void u() {
        if (!this.B4) {
            if (this.f != null) {
                qzc b2 = getMessagesController().b2(Long.valueOf(this.f.id));
                if (b2 != null) {
                    this.f = b2;
                } else {
                    return;
                }
            } else if (this.e != null) {
                tub O0 = getMessagesController().O0(Long.valueOf(this.e.id));
                if (O0 != null) {
                    this.e = O0;
                } else {
                    return;
                }
            }
            xr1 xr1Var = this.t1;
            if (xr1Var != null) {
                xr1Var.b();
            }
        }
    }

    public final void u5(xa7 xa7Var) {
        if (xa7Var.D == 4 && !this.O8) {
            boolean z = fna.a;
            if (!gj7.g1().contains("mapPreviewType")) {
                this.O8 = true;
                qk.p0(getParentActivity(), this.currentAccount, new gn1(this, (byte) 11), true, this.Na);
            }
        }
    }

    public final void u6(od2 od2Var, CharacterStyle characterStyle, String str) {
        kr1 ka = ka(od2Var, characterStyle);
        rxb rxbVar = (rxb) getContactsController().o0.get(sf8.i(str, false));
        yv0 yv0Var = new yv0(this, od2Var, str, rxbVar, characterStyle, (byte) 3);
        if (rxbVar != null) {
            qzc b2 = getMessagesController().b2(Long.valueOf(rxbVar.user_id));
            if (b2 != null) {
                yv0Var.a(b2);
                return;
            } else {
                getMessagesStorage().a.b(new fx0(this, rxbVar, yv0Var, (byte) 24));
                return;
            }
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone = sf8.i(str, false);
        ka.b = new fn1(this, getConnectionsManager().sendRequest(tLMethod, new dp0(this, ka, yv0Var, (byte) 15)), (byte) 2);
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

    public final void u9(ppb ppbVar, qzc qzcVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = gj7.w1(this.currentAccount).s1(qzcVar.id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new xp1(this, ppbVar, qzcVar, (byte) 0), 66);
    }

    public final void ua() {
        this.W4 = true;
        qu1 qu1Var = this.D9;
        nm.r(qu1Var.f0);
        qu1Var.z = false;
        qo1 qo1Var = new qo1(this, (byte) 3);
        int i = this.c8;
        if (i != 0) {
            Eb(i, 0, false, this.b8 ? 1 : 0, true, 0, null, null, qo1Var);
            return;
        }
        int i2 = this.a8;
        if (i2 > 0) {
            Eb(i2, 0, true, this.b8 ? 1 : 0, true, 0, null, null, qo1Var);
            return;
        }
        Db(!this.gc, qo1Var);
        this.gc = false;
        if (!this.a5.isEmpty()) {
            this.h5 = true;
            this.g5 = ((Integer) this.a5.get(0)).intValue();
        }
    }

    public final void ub() {
        wn7 j;
        wv1 wv1Var = this.Na;
        if (wv1Var != null) {
            Drawable m = wv1Var.m();
            if (this.fragmentView != null) {
                m = this.q1.getBackgroundImage();
            }
            if (m instanceof v92) {
                m = ((v92) m).c(true);
            }
            if (m instanceof wn7) {
                ((wn7) m).y(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof x97) && (j = ((x97) themedDrawable).j()) != null) {
                j.y(false);
            }
        }
    }

    public final void uc(hd7 hd7Var) {
        pc(true, null, null, null, null, true, 0, null, false, 0L, hd7Var, true);
    }

    public final void ud(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.H0.M((xa7) arrayList.get(i), false, z);
        }
    }

    @Override
    public final void v(Bitmap bitmap) {
        rs1 rs1Var = this.e0;
        if (rs1Var != null) {
            rs1Var.g8 = bitmap;
            if (rs1Var.G7 && rs1Var.H7) {
                rs1Var.Z2(1.0f, Math.max(0L, 90 - (AnimationUtils.currentAnimationTimeMillis() - rs1Var.S7)), 200L);
            }
        }
    }

    public final void v5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.v5(boolean):void");
    }

    public final void v6(defpackage.hh0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.v6(hh0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final boolean v8() {
        if (n8()) {
            return getMessagesController().J1().e();
        }
        nwe nweVar = this.k2;
        if (nweVar == null || !nweVar.a.f) {
            return false;
        }
        if (!pe2.u0(this.e)) {
            qzc qzcVar = this.f;
            if (!n6f.w(qzcVar) || !qzcVar.bot_forum_sidebar) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void v9(ppb ppbVar, qzc qzcVar, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            ppbVar.side_menu_disclaimer_needed = false;
            ppbVar.inactive = false;
            sy6.e0(this.currentAccount).I0(false, true, null);
            wa(qzcVar.id, this.J8, false);
        }
    }

    public final void vb() {
        boolean z;
        xa7 xa7Var;
        CharSequence charSequence;
        boolean z2;
        ylc ylcVar;
        TLRPC.Message message;
        long j;
        vs1 vs1Var;
        rs1 rs1Var = this.e0;
        if (rs1Var != null && rs1Var.v2) {
            return;
        }
        gsc gscVar = null;
        if (!this.r5 && rs1Var != null && (vs1Var = this.h1) != null && vs1Var.getVisibility() != 0) {
            xa7Var = this.K5;
            charSequence = nm.q1(this.e0.getDraftMessage());
            z = this.e0.Q3;
        } else {
            z = true;
            xa7Var = null;
            charSequence = null;
        }
        if (this.J5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        sy6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && nm.Z0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Z = mediaDataController.Z(charSequenceArr, z2, false);
        long U5 = U5(xa7Var);
        myb U = getMediaDataController().U(this.q6, U5);
        if (U != null) {
            ylcVar = U.rich_message;
        } else {
            ylcVar = null;
        }
        sy6 mediaDataController2 = getMediaDataController();
        long j2 = this.q6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (xa7Var != null && !xa7Var.p && xa7Var.j1 == null && !this.J5) {
            message = xa7Var.k;
        } else {
            message = null;
        }
        pv1 pv1Var = this.I5;
        hd7 hd7Var = this.D5;
        if (hd7Var != null) {
            gscVar = hd7Var.c();
        }
        gsc gscVar2 = gscVar;
        rs1 rs1Var2 = this.e0;
        if (rs1Var2 != null) {
            j = rs1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.W1(j2, U5, charSequence2, Z, message, pv1Var, gscVar2, j, !z, false, ylcVar);
    }

    public final void vc(boolean z, j2d j2dVar, boolean z2) {
        qc(z, j2dVar, z2, true);
    }

    public final void vd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.vd():void");
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        return false;
    }

    public final void w5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.w5():void");
    }

    public final void w6(int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.w6(int, java.lang.Object[]):void");
    }

    public final float w7() {
        nwe nweVar = this.k2;
        if (nweVar != null) {
            return nweVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void w8(int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        ArrayList arrayList = this.R6;
        if (!arrayList.isEmpty()) {
            int i4 = 1;
            xa7 xa7Var = (xa7) h50.g(1, arrayList);
            if ((((xa7) arrayList.get(0)).k.date >= i && xa7Var.k.date <= i) || (xa7Var.k.date >= i && this.Z6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    xa7 xa7Var2 = (xa7) arrayList.get(size);
                    if (xa7Var2.k.date >= i && xa7Var2.j1() != 0) {
                        int j1 = xa7Var2.j1();
                        if (xa7.E0(xa7Var2.k) != this.i7) {
                            i4 = 0;
                        }
                        l(j1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!fj3.B(this.q6)) {
                int M0 = this.G0.M0();
                int K0 = this.G0.K0();
                while (true) {
                    if (K0 <= M0) {
                        ku1 ku1Var = this.H0;
                        int i5 = ku1Var.N;
                        if (K0 >= i5 && K0 < ku1Var.O && (message = ((xa7) arrayList.get(K0 - i5)).k) != null) {
                            if (message.date < i) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            if (C()) {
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
                ze zeVar = this.zc;
                if (zeVar != null) {
                    zeVar.dismiss();
                }
                yd(false);
                ze zeVar2 = new ze(3, this.Na, getParentActivity());
                this.zc = zeVar2;
                zeVar2.setOnCancelListener(this.Va);
                this.zc.r(1000L);
                int i6 = this.s6;
                this.z9 = i6;
                this.B9 = false;
                this.E6.add(Integer.valueOf(i6));
                this.A9 = 0;
                this.C9 = false;
                gj7 messagesController = getMessagesController();
                long j = this.q6;
                long j2 = this.i7;
                int i7 = this.classGuid;
                int i8 = this.k4;
                long j3 = this.w4;
                int i9 = this.G4;
                int i10 = this.s6;
                this.s6 = i10 + 1;
                messagesController.l3(j, j2, false, 30, 0, i, true, 0, i7, 4, i8, j3, i9, i10, this.B4);
                this.q3.setAlpha(0.0f);
                this.q3.setTag(null);
                this.B3 = 0.0f;
                md();
                this.r3.setTag(null);
            }
        }
    }

    public final void w9(qzc qzcVar, AtomicBoolean atomicBoolean, ppb ppbVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = gj7.w1(this.currentAccount).s1(qzcVar.id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new xp1(this, ppbVar, qzcVar, (byte) 1), 66);
    }

    public final void wa(long j, String str, boolean z) {
        xa();
        w51 w51Var = this.c2;
        if (w51Var != null) {
            w51Var.a1(j, str, z, false);
        }
    }

    public final void wb() {
        od2 od2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.E0.getChildCount()) {
                break;
            }
            View childAt = this.E0.getChildAt(i);
            if ((childAt instanceof ug2) && childAt.getBottom() > 0 && childAt.getTop() < this.E0.getHeight()) {
                od2Var = childAt;
                break;
            }
            if (childAt instanceof od2) {
                od2 od2Var2 = (od2) childAt;
                int min = Math.min(od2Var2.getBottom(), this.E0.getHeight()) - Math.max(0, od2Var2.getTop());
                if (min > i2) {
                    od2Var = od2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (od2Var != null) {
            fs1 fs1Var = this.G0;
            this.E0.getClass();
            fs1Var.h1(RecyclerView.U(od2Var), od2Var.getTop() - ((int) this.Y9), false);
        }
    }

    public final void wc(boolean z) {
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
                this.z3.addListener(new nq1(this, (byte) 5));
                this.z3.start();
            }
            if (!z) {
                Y7();
                this.t3 = (short) 1000;
            }
        }
    }

    public final void wd() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.C1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.M9 && !J7() && !this.e0.c1() && !this.yb && (!this.L3 || getMediaDataController().c1.isEmpty())) {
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
        rs1 rs1Var = this.e0;
        if (rs1Var != null && rs1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        z02 z02Var = this.C1;
        if (z && !z3) {
            z4 = true;
        }
        z02Var.e(1, z4, z2);
    }

    public final boolean x5(View view) {
        CharSequence slowModeTimer = this.e0.getSlowModeTimer();
        if (slowModeTimer != null) {
            Kc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void x6(int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.x6(int, java.lang.Object[]):void");
    }

    public final int x7() {
        return (int) (w7() * nm.M(71.0f));
    }

    public final void x8(m8 m8Var) {
        if (Build.VERSION.SDK_INT >= 30 && m8Var != null && m8Var.isShowing()) {
            View contentView = m8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final sg7 sg7Var = new sg7(this, rootView, zArr, m8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(sg7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new em1(sg7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void x9(TLObject tLObject, qzc qzcVar) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof vpb) {
            vpb vpbVar = (vpb) tLObject;
            gj7.w1(this.currentAccount).q4(vpbVar.users, false);
            ppb ppbVar = vpbVar.bot;
            if (i() != null) {
                tLObject2 = i();
            } else {
                tLObject2 = this.e;
            }
            if (!sy6.w(ppbVar, tLObject2)) {
                qzc qzcVar2 = this.f;
                if (qzcVar2 != null && qzcVar2.bot && qzcVar.id == ppbVar.bot_id) {
                    emb.w(null, 2131753059, u41.b0(this), null);
                } else if (qzcVar2 != null && qzcVar2.bot && qzcVar.id != ppbVar.bot_id) {
                    emb.w(null, 2131753062, u41.b0(this), null);
                } else if (qzcVar2 != null && !qzcVar2.bot) {
                    emb.w(null, 2131753058, u41.b0(this), null);
                } else {
                    tub tubVar = this.e;
                    if (tubVar != null && !pe2.V(tubVar)) {
                        emb.w(null, 2131753060, u41.b0(this), null);
                        return;
                    }
                    tub tubVar2 = this.e;
                    if (tubVar2 != null && pe2.V(tubVar2)) {
                        emb.w(null, 2131753061, u41.b0(this), null);
                    }
                }
            } else if (!ppbVar.inactive) {
                wa(qzcVar.id, this.J8, false);
            } else if (!ppbVar.show_in_attach_menu && !ppbVar.show_in_side_menu) {
                kz kzVar = new kz(getParentActivity());
                kzVar.setColor(aje.v0(null, aje.ca, false));
                cke.h(aje.F5, null, kzVar);
                kzVar.setAttachBot(ppbVar);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                ze zeVar = alertDialog$Builder.a;
                zeVar.Z = kzVar;
                zeVar.X = nm.X2(ki6.a0("BotRequestAttachPermission", null, 2131752939, n6f.r(qzcVar)));
                alertDialog$Builder.j(ki6.M0(2131753108, null), new yu(this, qzcVar, atomicBoolean, ppbVar, (byte) 4));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                if (ppbVar.request_write_access) {
                    atomicBoolean.set(true);
                    ni2 ni2Var = new ni2(5, getResourceProvider(), getParentActivity());
                    ni2Var.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
                    ni2Var.setBackground(aje.L0(false));
                    ni2Var.setMultiline(true);
                    ni2Var.e(nm.X2(ki6.a0(null, null, 2131747345, n6f.r(qzcVar))), "", true, false, false);
                    if (ki6.a0) {
                        M = nm.M(16.0f);
                    } else {
                        M = nm.M(8.0f);
                    }
                    if (ki6.a0) {
                        M2 = nm.M(8.0f);
                    } else {
                        M2 = nm.M(16.0f);
                    }
                    ni2Var.setPadding(M, 0, M2, 0);
                    ni2Var.setOnClickListener(new gd1(ni2Var, atomicBoolean, (byte) 7));
                    zeVar.K = (byte) 6;
                    alertDialog$Builder.n(ni2Var);
                }
                alertDialog$Builder.o();
            } else {
                wa7.U(getParentActivity(), new sh7(this, qzcVar, ppbVar, (byte) 11), null);
            }
        }
    }

    public final void xa() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            rs1 rs1Var = this.e0;
            if (rs1Var == null || TextUtils.isEmpty(rs1Var.getSlowModeTimer())) {
                rs1 rs1Var2 = this.e0;
                if (rs1Var2 != null && rs1Var2.i9.f) {
                    z = true;
                } else {
                    z = false;
                }
                Z5();
                w51 w51Var = this.c2;
                if (!z && this.k4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                w51Var.Y2 = z2;
                w51Var.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                tub tubVar = this.e;
                if ((tubVar == null || this.D5 == null) && !z && this.k4 != 9) {
                    if (tubVar != null && !pe2.N(tubVar) && this.e.slowmode_enabled) {
                        this.c2.X0(10, true);
                    } else {
                        this.c2.X0(-1, true);
                    }
                } else {
                    this.c2.X0(1, true);
                }
                w51 w51Var2 = this.c2;
                w51Var2.e2 = true;
                w51Var2.E2.setVisibility(0);
                w51Var2.c2 = (byte) 0;
                w51Var2.J0 = false;
                w51Var2.K0 = false;
                w51Var2.r1 = true;
                w51Var2.N0 = null;
                r7 r7Var = w51Var2.z2;
                if (r7Var != null) {
                    w51Var2.y2.setTranslationY(0.0f);
                    r7Var.setVisibility(8);
                }
                this.c2.v0();
                this.c2.j0().setText(this.e0.getFieldText());
                w51 w51Var3 = this.c2;
                w51Var3.C0 = this.Na;
                showDialog(w51Var3);
            }
        }
    }

    public final void xb(defpackage.xa7 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.xb(xa7):void");
    }

    public final void xc(boolean z) {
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
                this.A3.addUpdateListener(new bn1(this, (byte) 3));
                this.A3.addListener(new nq1(this, (byte) 7));
                this.A3.start();
            }
            if (!z) {
                Y7();
                this.t3 = (short) 1000;
            }
        }
    }

    public final void xd() {
        z02 z02Var = this.C1;
        oz ozVar = this.w;
        if (z02Var != null) {
            this.C1.setTranslationY((((-ozVar.d()) - this.Y.getInputBubbleHeight()) - C7(jwe.c)) - nm.M(13.0f));
        }
        if (this.w1 != null) {
            this.w1.setTranslationY((-ozVar.d()) - nm.M(16.0f));
        }
    }

    public final boolean y5() {
        CharSequence slowModeTimer = this.e0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131744837, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.a0("SlowModeHint", null, 2131744838, slowModeTimer));
        h50.v(null, 2131747396, alertDialog$Builder, null);
        return false;
    }

    public final void y6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.y6(int, java.lang.Object[]):void");
    }

    public final r7 y7() {
        r7 r7Var = this.q0;
        if (r7Var != null && r7Var.getVisibility() == 0 && this.q0.getWidth() != 0 && this.actionBar != null && (this.q0.getParent() instanceof View)) {
            return this.q0;
        }
        return null;
    }

    public final boolean y8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.y8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void y9(TLObject tLObject) {
        if (tLObject != null) {
            l7d l7dVar = (l7d) tLObject;
            if (!l7dVar.users.isEmpty()) {
                qzc qzcVar = l7dVar.users.get(0);
                if (qzcVar.bot && qzcVar.bot_attach_menu) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = gj7.w1(this.currentAccount).s1(qzcVar.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new wm(this, qzcVar, (byte) 14));
                }
            }
        }
    }

    public final void ya() {
        my2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        Z5();
        this.c2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.c2.X0(1, false);
        w51 w51Var = this.c2;
        w51Var.b3 = true;
        w51Var.b0(null);
        this.c2.v0();
        w51 w51Var2 = this.c2;
        w51Var2.C0 = this.Na;
        if (this.visibleDialog != null) {
            w51Var2.show();
        } else {
            showDialog(w51Var2);
        }
    }

    public final void yb(long j) {
        fs1 fs1Var;
        xa7 messageObject;
        int r7;
        int abs;
        int i = -1;
        if (this.E0 != null && (fs1Var = this.G0) != null && fs1Var.y < 0) {
            int i2 = 0;
            if (this.b7[0] && fs1Var.K0() == 0) {
                this.K7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.E0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.E0.getChildAt(childCount);
                this.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && (childAt instanceof od2) && (messageObject = ((od2) childAt).getMessageObject()) != null && messageObject.g2() == j && (abs = Math.abs((r7 = r7(childAt)))) < i3) {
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

    public final boolean yc() {
        rs1 rs1Var = this.e0;
        if (rs1Var != null && rs1Var.getVisibility() == 0) {
            SharedPreferences g1 = gj7.g1();
            if (!g1.getBoolean("gifhint", false)) {
                g1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.x2 == null) {
                    if (!this.y5) {
                        rs1 rs1Var2 = this.e0;
                        if (rs1Var2 != null) {
                            rs1Var2.c0();
                            sy6.e0(rs1Var2.U).Z0(true, true, false, 0);
                            oz1 oz1Var = rs1Var2.Y0;
                            oz1Var.K(false, false);
                            oz1Var.P(false, false);
                            oz1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        pu1 pu1Var = this.q1;
                        int indexOfChild = pu1Var.indexOfChild(this.Y);
                        if (indexOfChild != -1) {
                            rs1 rs1Var3 = this.e0;
                            rs1Var3.c0();
                            sy6.e0(rs1Var3.U).Z0(true, true, false, 0);
                            oz1 oz1Var2 = rs1Var3.Y0;
                            oz1Var2.K(false, false);
                            oz1Var2.P(false, false);
                            oz1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.P2 = view;
                            view.setBackgroundResource(2131232705);
                            int i = indexOfChild + 1;
                            pu1Var.addView(this.P2, i, nqh.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            ym5 D4 = D4(310.0f, 3, i, false);
                            this.x2 = D4;
                            D4.d = 2300L;
                            D4.v(ki6.M0(2131743717, null));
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

    public final void yd(boolean z) {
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
                    this.f3.setInterpolator(h63.h);
                    this.f3.setDuration(360L);
                    this.f3.addListener(new pq1(this, z5, z6, z7));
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

    public final void z5(Runnable runnable, uk ukVar, boolean z) {
        if (ukVar != null && z) {
            fx0 fx0Var = new fx0(this, ukVar, runnable, (byte) 27);
            o5b u = o5b.u(this.currentAccount, ukVar.a);
            if (!u.e) {
                u.n(fx0Var, true, true);
                return;
            } else {
                fx0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void z6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.z6(int, java.lang.Object[]):void");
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

    public final void z8(boolean z, TLRPC.TL_error tL_error, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLMethod tLMethod) {
        int i;
        boolean z5;
        this.Db = false;
        boolean z6 = true;
        if (!z && (tL_error != null || !(tLObject instanceof ezc))) {
            if (z3) {
                this.Eb = false;
            }
            if (tL_error != null) {
                qk.c0(this.currentAccount, tL_error, this, tLMethod, new Object[0]);
            }
        } else {
            if (tLObject instanceof ezc) {
                ezc ezcVar = (ezc) tLObject;
                getMessagesController().q4(ezcVar.users, false);
                getMessagesController().j4(ezcVar.chats, false);
            }
            tub O0 = getMessagesController().O0(Long.valueOf(j));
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
                getMessagesStorage().r1(null, arrayList, true, true);
                this.e = O0;
            }
            if (z3) {
                getMessagesController().V(3, -j, false);
            }
            getNotificationCenter().k(yv7.Q, Long.valueOf(j));
            getMessagesController().o5(null);
            getNotificationCenter().k(yv7.r, new Object[0]);
            yv7 notificationCenter = getNotificationCenter();
            int i2 = gj7.A5;
            notificationCenter.k(2, 8192);
            if (z4 && z2 && !z3 && h8() && !isFinishing()) {
                this.Fb = true;
                gn1 gn1Var = this.Jb;
                nm.r(gn1Var);
                nm.i3(gn1Var, 3000L);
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
                nc(i);
            }
        }
        if (this.I0 != null) {
            lc(false, true);
            if (!this.Fb && !this.Ib) {
                z6 = false;
            }
            fd(z6);
            this.Ib = false;
        }
    }

    public final void z9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.xa7 r11, defpackage.od2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.z9(java.lang.String, android.text.style.CharacterStyle, xa7, od2, int, int):void");
    }

    public final void za(final CharacterStyle characterStyle, final String str, boolean z, final od2 od2Var, final xa7 xa7Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (od2Var != null) {
                    od2Var.v3(-1);
                }
                String substring = str.substring(1);
                kr1 ka = ka(od2Var, characterStyle);
                TLObject g2 = getMessagesController().g2(substring);
                zn1 zn1Var = new zn1(this, ka, od2Var, substring, characterStyle);
                ?? tLMethod = new TLMethod();
                tLMethod.username = substring;
                ka.b = new fn1(this, getConnectionsManager().sendRequest(tLMethod, new hp0(this, g2, zn1Var, substring, ka, (byte) 4)), (byte) 7);
                ka.d();
                return;
            } else if (characterStyle == null) {
                dz0 dz0Var = new dz0(1, (wie) this.Na, (Context) getParentActivity(), false);
                dz0Var.D();
                if (str.startsWith("video?")) {
                    i = Utilities.A(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    dz0Var.R = nm.h0(i2, false, false);
                    dz0Var.S = false;
                } else {
                    dz0Var.R = e21.d(str, true);
                    dz0Var.S = false;
                    dz0Var.T = true;
                }
                CharSequence[] charSequenceArr = (i8() || !(xa7Var == null || (message = xa7Var.k) == null || !message.noforwards)) ? new CharSequence[]{ki6.M0(2131747382, null)} : new CharSequence[]{ki6.M0(2131747382, null), ki6.M0(2131751690, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        yv1.this.z9(str, characterStyle, xa7Var, od2Var, i2, i3);
                    }
                };
                dz0Var.O = charSequenceArr;
                dz0Var.N = onClickListener;
                dz0Var.J0 = new n1(od2Var, (byte) 12);
                showDialog(dz0Var);
                return;
            } else {
                if (od2Var != null) {
                    od2Var.v3(-1);
                }
                s6(od2Var, xa7Var, characterStyle, str);
                return;
            }
        }
        ja(xa7Var, false, false);
        String c = e21.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!pe2.O(this.e, lowerCase) && !n6f.t(this.f, lowerCase)) {
                if (str.startsWith("@")) {
                    getMessagesController().O3(lowerCase, this, 0, ka(od2Var, characterStyle));
                    return;
                } else {
                    Za(0, str, characterStyle, od2Var, false);
                    return;
                }
            }
            xr1 xr1Var = this.t1;
            if (xr1Var != null) {
                xr1Var.e(false, false);
            } else {
                ec();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Za(0, str, characterStyle, od2Var, false);
        } else {
            int i3 = this.k4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new il5(str, this.resourceProvider));
                    return;
                } else {
                    Da(str, false);
                    return;
                }
            }
            this.w9.u(str);
            if (this.k4 != 7) {
                finishFragment();
            }
        }
    }

    public final void zb() {
        int i;
        int i2;
        cs1 cs1Var = this.E0;
        if (cs1Var != null && this.G0 != null) {
            for (int childCount = cs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.E0.getChildAt(childCount);
                this.E0.getClass();
                i2 = RecyclerView.U(childAt);
                if (i2 >= 0 && hwg.d(childAt)) {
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

    public final void zc() {
        vub vubVar = this.y8;
        if (vubVar != null && !this.N5) {
            tub tubVar = this.e;
            if (tubVar.creator && tubVar.megagroup && !tubVar.gigagroup && vubVar.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                nm.i3(new m00(this, (byte) 6), 1000L);
            }
        }
    }

    public final void zd(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv1.zd(int, boolean):void");
    }

    @Override
    public final void Z() {
    }

    public void va(boolean z) {
    }
}
