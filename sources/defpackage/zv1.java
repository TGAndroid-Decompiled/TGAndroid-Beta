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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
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
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
import org.telegram.ui.p;
public class zv1 extends e implements kp7, vk3, pe6, l42, j02, im4, ts5, v94 {
    public static int Dd = 22;
    public static float Ed = 1.4f;
    public static int Fd = 10;
    public static Pattern Gd;
    public static Pattern Hd;
    public static Pattern Id;
    public static final int[] Jd = {op7.x, op7.y, op7.z, op7.A, op7.Z, op7.C0, op7.t0, op7.W0, op7.e1, op7.T1, op7.F, op7.s, op7.U, op7.E0, op7.F0, op7.C4, op7.h3, op7.s4, op7.K};
    public static boolean Kd = false;
    public static final Rect Ld = new Rect();
    public wr1 A0;
    public int A1;
    public ei5 A2;
    public boolean A3;
    public int A4;
    public n67 A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public float A9;
    public xv1 Aa;
    public kb4 Ab;
    public final hn1 Ac;
    public final hof Ad;
    public yr1 B0;
    public int B1;
    public ei5 B2;
    public boolean B3;
    public int B4;
    public n67 B5;
    public int B6;
    public int B7;
    public String B8;
    public float B9;
    public zv1 Ba;
    public nba Bb;
    public int Bc;
    public jj8 Bd;
    public zr1 C0;
    public v31 C1;
    public ei5 C2;
    public boolean C3;
    public int C4;
    public s67 C5;
    public int C6;
    public boolean C7;
    public String C8;
    public VelocityTracker C9;
    public xv1 Ca;
    public boolean Cb;
    public boolean Cc;
    public final Rect Cd;
    public iu1 D0;
    public zs1 D1;
    public ei5 D2;
    public TLRPC.User D3;
    public tm1 D4;
    public ov1 D5;
    public int D6;
    public boolean D7;
    public s67 D8;
    public boolean D9;
    public o02 Da;
    public int Db;
    public Pattern Dc;
    public kr1 E;
    public ss1 E0;
    public ks1 E1;
    public bd2 E2;
    public TLRPC.Chat E3;
    public final SparseArray E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public s67 E8;
    public boolean E9;
    public final ld2 Ea;
    public int Eb;
    public s67 Ec;
    public final jb9 F;
    public boolean F0;
    public is1 F1;
    public int F2;
    public l79 F3;
    public final ArrayList F4;
    public s67 F5;
    public final ArrayList F6;
    public int F7;
    public int F8;
    public st1 F9;
    public TLRPC.TL_channels_sendAsPeers Fa;
    public boolean Fb;
    public wm1 Fc;
    public final jb9 G;
    public n86 G0;
    public byte G1;
    public int G2;
    public boolean G3;
    public int G4;
    public int G5;
    public final SparseArray[] G6;
    public int G7;
    public boolean G8;
    public boolean G9;
    public TL_account.resolvedBusinessChatLinks Ga;
    public boolean Gb;
    public ArrayList Gc;
    public final as3 H;
    public TextView H0;
    public boolean H1;
    public ei5 H2;
    public boolean H3;
    public boolean H4;
    public s67 H5;
    public final SparseArray H6;
    public boolean H7;
    public boolean H8;
    public float H9;
    public boolean Ha;
    public zj6 Hb;
    public final nz6 Hc;
    public final int I;
    public ey0 I0;
    public pg5 I1;
    public ei5 I2;
    public String I3;
    public boolean I4;
    public boolean I5;
    public final SparseArray I6;
    public hn1 I7;
    public String I8;
    public gs1 I9;
    public boolean Ia;
    public zj6 Ib;
    public final iw1 Ic;
    public final k15 J;
    public RadialProgressView J0;
    public ie J1;
    public ei5 J2;
    public String J3;
    public int J4;
    public boolean J5;
    public final HashMap J6;
    public String J7;
    public qs1 J8;
    public bd2 J9;
    public float Ja;
    public boolean Jb;
    public boolean Jc;
    public final k15 K;
    public int K0;
    public ei5 K1;
    public aqc K2;
    public int K3;
    public final ArrayList K4;
    public boolean K5;
    public final SparseArray K6;
    public boolean K7;
    public bd2 K8;
    public xk4 K9;
    public final dt0 Ka;
    public boolean Kb;
    public boolean Kc;
    public lm0 L;
    public int L0;
    public ei5 L1;
    public View L2;
    public int L3;
    public final HashMap L4;
    public boolean L5;
    public final zj6 L6;
    public boolean L7;
    public jy L8;
    public boolean L9;
    public final dt1 La;
    public Paint Lb;
    public boolean Lc;
    public lm0 M;
    public int M0;
    public ei5 M1;
    public mt1 M2;
    public int M3;
    public s67 M4;
    public int M5;
    public final ArrayList M6;
    public int M7;
    public TextureView M8;
    public boolean M9;
    public int Ma;
    public long Mb;
    public long Mc;
    public final l15 N;
    public int N0;
    public ei5 N1;
    public b91 N2;
    public UndoView N3;
    public int N4;
    public boolean N5;
    public final SparseArray N6;
    public int N7;
    public boolean N8;
    public ValueAnimator N9;
    public int Na;
    public gt1 Nb;
    public boolean Nc;
    public lm0 O;
    public int O0;
    public ei5 O1;
    public sg8 O2;
    public lt1 O3;
    public int O4;
    public TLRPC.PhotoSize O5;
    public final zj6 O6;
    public int O7;
    private Path O8;
    public ValueAnimator O9;
    public hn1 Oa;
    public boolean Ob;
    public boolean Oc;
    public ie P;
    public Drawable P0;
    public ei5 P1;
    public boolean P2;
    public v31 P3;
    public final ArrayList P4;
    public TLRPC.PhotoSize P5;
    public final zj6 P6;
    public int P7;
    public final hn1 P8;
    public boolean P9;
    public boolean Pa;
    public boolean Pb;
    public boolean Pc;
    public boolean Q;
    public Drawable Q0;
    public yt1 Q1;
    public final df0[] Q2;
    public boolean Q3;
    public hn1 Q4;
    public TLObject Q5;
    public final int[] Q6;
    public int Q7;
    public final g15 Q8;
    public float Q9;
    public boolean Qa;
    public boolean Qb;
    public boolean Qc;
    public FrameLayout R;
    public Drawable R0;
    public float R1;
    public final yv1[] R2;
    public int R3;
    public boolean R4;
    public int R5;
    public final int[] R6;
    public int R7;
    public lm0 R8;
    public float R9;
    public long Ra;
    public ArrayList Rb;
    public boolean Rc;
    public b91 S;
    public boolean S0;
    public TL_stories.TL_premium_boostsStatus S1;
    public final yoa[] S2;
    public boolean S3;
    public boolean S4;
    public boolean S5;
    public final int[] S6;
    public boolean S7;
    public Bitmap S8;
    public int S9;
    public int Sa;
    public ValueAnimator Sb;
    public TextView Sc;
    public qs1 T;
    public int T0;
    public wh1 T1;
    public final nv1[] T2;
    public h44 T3;
    public boolean T4;
    public boolean T5;
    public final int[] T6;
    public int T7;
    public BitmapShader T8;
    public int T9;
    public int Ta;
    public boolean Tb;
    public boolean Tc;
    public db2 U;
    public final Set U0;
    public boolean U1;
    public NumberTextView U2;
    public boolean U3;
    public byte U4;
    public TLRPC.PhotoSize U5;
    public final boolean[] U6;
    public boolean U7;
    public Paint U8;
    public float U9;
    public ws1 Ua;
    public Boolean Ub;
    public boolean Uc;
    public View V;
    public final Set V0;
    public mz V1;
    public int V2;
    public s67 V3;
    public ArrayList V4;
    public TLRPC.PhotoSize V5;
    public final boolean[] V6;
    public int V7;
    public Matrix V8;
    public float V9;
    public ys1 Va;
    public boolean Vb;
    public s20 Vc;
    public FrameLayout W;
    public AnimatorSet W0;
    public ImageView W1;
    public final AnimatorSet[] W2;
    public boolean W3;
    public int W4;
    public TLObject W5;
    public final boolean[] W6;
    public boolean W7;
    public Paint W8;
    public float W9;
    public boolean Wa;
    public final int[] Wb;
    public int Wc;
    public FrameLayout X;
    public boolean X0;
    public fs1 X1;
    public boolean X2;
    public s67 X3;
    public HashMap X4;
    public int X5;
    public boolean X6;
    public boolean X7;
    public final Paint X8;
    public float X9;
    public float Xa;
    public bd2 Xb;
    public TLRPC.DraftMessage Xc;
    public final gyc Y;
    public ei5 Y0;
    public f51 Y1;
    public ImageView Y2;
    public s67 Y3;
    public final SparseArray Y4;
    public TLRPC.WebPage Y5;
    public boolean Y6;
    public boolean Y7;
    public float Y8;
    public float Y9;
    public int Ya;
    public bd2 Yb;
    public boolean Yc;
    public i02 Z;
    public ei5 Z0;
    public k7 Z1;
    public RadialProgressView Z2;
    public zd Z3;
    public int Z4;
    public ArrayList Z5;
    public boolean Z6;
    public int Z7;
    public boolean Z8;
    public TLRPC.Document Z9;
    public int Za;
    public int Zb;
    public ValueAnimator Zc;
    public int a;
    public ns1 a0;
    public ei5 a1;
    public TextView a2;
    public ImageView a3;
    public fv a4;
    public final int[] a5;
    public String a6;
    public boolean a7;
    public boolean a8;
    public View a9;
    public boolean aa;
    public oz6 ab;
    public boolean ac;
    public yq1 ad;
    public boolean b;
    public os1 b0;
    public v02 b1;
    public boolean b2;
    public AnimatorSet b3;
    public cf7 b4;
    public int b5;
    public zt4 b6;
    public int b7;
    public s67 b8;
    public float b9;
    public boolean ba;
    public ValueAnimator bb;
    public int bc;
    public boolean bd;
    public boolean c;
    public zd c0;
    public boolean c1;
    public TextView c2;
    public FrameLayout c3;
    public r02 c4;
    public boolean c5;
    public TLRPC.ChatInvite c6;
    public int c7;
    public s67 c8;
    public float c9;
    public long ca;
    public float cb;
    public HashMap cc;
    public int cd;
    public boolean d;
    public int d0;
    public rs1 d1;
    public TextView d2;
    public vs1 d3;
    public int d4;
    public int d5;
    public go1 d6;
    public long d7;
    public int d8;
    public Integer d9;
    public int da;
    public kt1 db;
    public hn1 dc;
    public int dd;
    public TLRPC.Chat e;
    public p7 e0;
    public aw1 e1;
    public at1 e2;
    public TextView e3;
    public TL_account.TL_businessChatLink e4;
    public int e5;
    public final LongSparseIntArray e6;
    public boolean e7;
    public boolean e8;
    public int e9;
    public int ea;
    public final tt1 eb;
    public byte ec;
    public int ed;
    public TLRPC.User f;
    public es2 f0;
    public FrameLayout f1;
    public TextView f2;
    public TextView f3;
    public String f4;
    public boolean f5;
    public boolean f6;
    public long f7;
    public boolean f8;
    public boolean f9;
    public int fa;
    public final zt1 fb;
    public bd fc;
    public int fd;
    public q6 g0;
    public LinearLayout g1;
    public m4c g2;
    public qs1 g3;
    public int g4;
    public boolean g5;
    public boolean g6;
    public final ArrayList g7;
    public long g8;
    public AnimatorSet g9;
    public int ga;
    public ArrayList gb;
    public hn2 gc;
    public int gd;
    public TLRPC.EncryptedChat h;
    public p7 h0;
    public cb2 h1;
    public x41 h2;
    public ImageView h3;
    public int h4;
    public AnimatorSet h5;
    public long h6;
    public final Paint h7;
    public String h8;
    public m8 h9;
    public boolean ha;
    public final lq1 hb;
    public ie hc;
    public boolean hd;
    public p7 i0;
    public wq1 i1;
    public n86 i2;
    public ImageView i3;
    public boolean i4;
    public final SparseIntArray i5;
    public boolean i6;
    public final Paint i7;
    public Integer i8;
    public boolean i9;
    public boolean ia;
    public final qq1 ib;
    public int ic;
    public long id;
    public r7 j0;
    public s39 j1;
    public ImageView j2;
    public jo j3;
    public String j4;
    public final SparseIntArray j5;
    public boolean j6;
    public final ColorMatrix j7;
    public byte[] j8;
    public int j9;
    public boolean ja;
    public final jr1 jb;
    public int jc;
    public TLRPC.TL_messages_discussionMessage jd;
    public r7 k0;
    public s51 k1;
    public np0 k2;
    public jo k3;
    public byte[] k4;
    public boolean k5;
    public boolean k6;
    public final r57 k7;
    public int k8;
    public int k9;
    public n22 ka;
    public final kv1 kb;
    public boolean kc;
    public TLRPC.messages_Messages kd;
    public r7 l0;
    public amc l1;
    public TextView l2;
    public jo l3;
    public String l4;
    public boolean l5;
    public long l6;
    public final s57 l7;
    public int l8;
    public a8[] l9;
    public float la;
    public final hn1 lb;
    public boolean lc;
    public boolean ld;
    public r7 m0;
    public nu1 m1;
    public hs1 m2;
    public es1 m3;
    public s67 m4;
    public boolean m5;
    public Long m6;
    public long m7;
    public mz m8;
    public a8 m9;
    public float ma;
    public final hn1 mb;
    public boolean mc;
    public qv1 md;
    public boolean n;
    public o3c n0;
    public k92 n1;
    public FrameLayout n2;
    public ds1 n3;
    public s67 n4;
    public boolean n5;
    public int n6;
    public int n7;
    public String n8;
    public final ls1 n9;
    public ge2 na;
    public boolean nb;
    public int nc;
    public jv1 nd;
    public p7 o0;
    public final ArrayList o1;
    public hs1 o2;
    public dm1 o3;
    public boolean o4;
    public boolean o5;
    public final SparseArray[] o6;
    public int o7;
    public be2 o8;
    public ju1 o9;
    public Animator oa;
    public boolean ob;
    public int oc;
    public gya od;
    public r7 p0;
    public qr1 p1;
    public FrameLayout p2;
    public short p3;
    public ArrayList p4;
    public boolean p5;
    public final SparseArray[] p6;
    public final Matrix p7;
    public boolean p8;
    public ts1 p9;
    public boolean pa;
    public long pb;
    public int pc;
    public boolean pd;
    public q6 q0;
    public jo q1;
    public TextView q2;
    public r q3;
    public s67 q4;
    public long q5;
    public final SparseArray[] q6;
    public LinearGradient q7;
    public boolean q8;
    public int q9;
    public boolean qa;
    public u00 qb;
    public CharacterStyle qc;
    public boolean qd;
    public long r;
    public boolean r0;
    public no1 r1;
    public xl4 r2;
    public View r3;
    public TLRPC.TL_forumTopic r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public TLRPC.ChatFull r8;
    public int r9;
    public zv1 ra;
    public boolean rb;
    public String rc;
    public float rd;
    public final HashMap s;
    public RadialProgressView s0;
    public aib s1;
    public v5b s2;
    public boolean s3;
    public long s4;
    public boolean s5;
    public int s6;
    public int s7;
    public TLRPC.UserFull s8;
    public int s9;
    public float sa;
    public boolean sb;
    public l11 sc;
    public float sd;
    public p7 t0;
    public p7 t1;
    public ei5 t2;
    public boolean t3;
    public int t4;
    public boolean t5;
    public int t6;
    public final Paint t7;
    public iv8 t8;
    public boolean t9;
    public AnimatorSet ta;
    public boolean tb;
    public boolean tc;
    public final fn0 td;
    public p7 u0;
    public p7 u1;
    public ei5 u2;
    public boolean u3;
    public TLRPC.Chat u4;
    public s67 u5;
    public int u6;
    public final Matrix u7;
    public zu8 u8;
    public boolean u9;
    public final vs1 ua;
    public s67 ub;
    public mz uc;
    public final fn0 ud;
    public p7 v0;
    public p7 v1;
    public ei5 v2;
    public AnimatorSet v3;
    public boolean v4;
    public s67 v5;
    public int v6;
    public LinearGradient v7;
    public final zj6 v8;
    public ou1 v9;
    public y39 va;
    public boolean vb;
    public boolean vc;
    public final fn0 vd;
    public final rr1 w;
    public p7 w0;
    public p7 w1;
    public boolean w2;
    public ValueAnimator w3;
    public boolean w4;
    public n67 w5;
    public int w6;
    public boolean w7;
    public String w8;
    public View w9;
    public cf2 wa;
    public boolean wb;
    public boolean wc;
    public final fn0 wd;
    public kr1 x;
    public ClippingImageView x0;
    public ud2 x1;
    public ei5 x2;
    public float x3;
    public boolean x4;
    public w67 x5;
    public int x6;
    public boolean x7;
    public long x8;
    public boolean x9;
    public d1a xa;
    public int xb;
    public final RectF xc;
    public final fn0 xd;
    public kr1 y;
    public iqb y0;
    public u02 y1;
    public boolean y2;
    public boolean y3;
    public boolean y4;
    public e97 y5;
    public int y6;
    public byte y7;
    public String y8;
    public boolean y9;
    public boolean ya;
    public int yb;
    public ie yc;
    public final fn0 yd;
    public tp9 z0;
    public boolean z1;
    public ei5 z2;
    public boolean z3;
    public boolean z4;
    public s67 z5;
    public final ArrayList z6;
    public boolean z7;
    public boolean z8;
    public boolean z9;
    public uf2 za;
    public tz0 zb;
    public long zc;
    public final fn0 zd;

    public zv1(Bundle bundle) {
        super(bundle);
        lm0 lm0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new rr1(this, new hn1(this, (byte) 4));
        jb9 jb9Var = new jb9(0, false);
        this.F = jb9Var;
        jb9 jb9Var2 = new jb9(0, false);
        this.G = jb9Var2;
        this.Y = new gyc();
        this.K0 = brb.Ji;
        this.T0 = -1;
        this.U0 = Collections.newSetFromMap(new WeakHashMap());
        this.V0 = Collections.newSetFromMap(new WeakHashMap());
        this.o1 = new ArrayList();
        this.Q2 = new df0[2];
        this.R2 = new yv1[2];
        this.S2 = new yoa[2];
        this.T2 = new nv1[2];
        this.W2 = new AnimatorSet[2];
        this.X2 = false;
        this.p3 = (short) 500;
        this.e4 = null;
        this.h4 = -1;
        this.o4 = true;
        this.E4 = new SparseArray();
        this.F4 = new ArrayList();
        this.K4 = new ArrayList();
        this.L4 = new HashMap();
        this.N4 = -1;
        this.O4 = 0;
        this.P4 = new ArrayList(10);
        this.V4 = new ArrayList();
        this.X4 = new HashMap();
        this.Y4 = new SparseArray();
        this.a5 = new int[1];
        this.i5 = new SparseIntArray();
        this.j5 = new SparseIntArray();
        this.r5 = true;
        this.t5 = true;
        this.I5 = true;
        this.L5 = true;
        this.e6 = new LongSparseIntArray();
        this.n6 = 1;
        this.o6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.p6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.q6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.z6 = new ArrayList();
        this.A6 = true;
        this.C6 = Integer.MIN_VALUE;
        this.F6 = new ArrayList();
        this.G6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.H6 = new SparseArray();
        this.I6 = new SparseArray();
        this.J6 = new HashMap();
        this.K6 = new SparseArray();
        this.L6 = new zj6();
        this.M6 = new ArrayList();
        this.N6 = new SparseArray();
        this.O6 = new zj6();
        this.P6 = new zj6();
        this.Q6 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.R6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.S6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.T6 = new int[2];
        this.U6 = new boolean[2];
        this.V6 = new boolean[2];
        this.W6 = new boolean[]{true, true};
        this.Y6 = true;
        this.Z6 = true;
        this.c7 = 0;
        this.g7 = new ArrayList();
        this.h7 = new Paint(1);
        this.i7 = new Paint(1);
        this.j7 = new ColorMatrix();
        this.k7 = new r57();
        this.l7 = new s57(0, false, false, new ge(this, (byte) 2));
        this.p7 = new Matrix();
        Paint paint = new Paint(1);
        this.t7 = paint;
        this.u7 = new Matrix();
        this.F7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(1.0f));
        this.P7 = Integer.MAX_VALUE;
        this.Q7 = -1;
        this.Y7 = true;
        this.d8 = Integer.MAX_VALUE;
        this.k8 = -1;
        this.l8 = -10000;
        this.v8 = new zj6();
        this.P8 = new hn1(this, (byte) 9);
        g15 g15Var = new g15();
        this.Q8 = g15Var;
        this.R8 = new lm0(g15Var, g15Var, g15Var);
        this.X8 = new Paint(1);
        this.Y8 = 0.0f;
        this.b9 = 1.0f;
        this.c9 = 0.0f;
        this.i9 = true;
        this.n9 = new ls1(this);
        this.L9 = true;
        this.ua = new vs1(this, (byte) 0);
        this.Ea = new ld2(this);
        this.Ka = new dt0(this, (byte) 2);
        this.La = new dt1(this);
        this.Na = -1;
        this.eb = new tt1(this);
        this.fb = new zt1(this);
        this.hb = new lq1(this);
        this.ib = new qq1(this);
        this.jb = new jr1(this);
        this.kb = new kv1(this);
        this.lb = new hn1(this, (byte) 14);
        this.mb = new hn1(this, (byte) 17);
        this.yb = Integer.MIN_VALUE;
        this.Wb = new int[2];
        this.xc = new RectF();
        this.Ac = new hn1(this, (byte) 18);
        this.Hc = new nz6((byte) 10);
        this.Ic = new Object();
        this.bd = false;
        r53 r53Var = r53.h;
        this.td = new fn0(0, this, r53Var, 320L, false);
        this.ud = new fn0(1, this, r53Var, 520L, false);
        this.vd = new fn0(2, this, r53Var, 520L, false);
        this.wd = new fn0(3, this, r53Var, 320L, false);
        this.xd = new fn0(4, this, r53Var, 320L, false);
        this.yd = new fn0(5, this, r53Var, 320L, false);
        this.zd = new fn0(6, this, r53Var, 320L, false);
        this.Ad = new hof(new hn1(this, (byte) 21));
        this.Cd = new Rect();
        ?? obj = new Object();
        this.N = obj;
        if (Build.VERSION.SDK_INT >= 31 && rha.f()) {
            as3 as3Var = new as3(false);
            this.H = as3Var;
            this.I = Math.max(0, hm.L(48.0f) - Math.min(hm.n, hm.m));
            k15 k15Var = new k15(obj);
            this.K = k15Var;
            k15Var.d = as3Var;
            k15Var.e = -3;
            k15Var.f = obj;
            lm0 lm0Var2 = new lm0(k15Var, k15Var, k15Var);
            this.M = lm0Var2;
            lm0Var2.k = true;
            if (ga6.e(262144)) {
                k15 k15Var2 = new k15(obj);
                this.J = k15Var2;
                k15Var2.d = as3Var;
                k15Var2.e = -2;
                k15Var2.f = obj;
                lm0Var = new lm0(k15Var2, k15Var2, k15Var2);
                this.L = lm0Var;
                lm0Var.k = true;
            } else {
                this.J = null;
                lm0Var = this.M;
                this.L = lm0Var;
            }
        } else {
            this.H = null;
            this.I = 0;
            this.J = null;
            this.K = null;
            lm0Var = new lm0(obj, obj, obj);
            this.L = lm0Var;
            this.M = new lm0(obj, obj, obj);
        }
        lm0 lm0Var3 = new lm0(obj, obj, obj);
        this.O = lm0Var3;
        lm0Var3.g = jb9Var;
        lm0Var.g = jb9Var;
        this.M.g = jb9Var;
        this.R8.g = new jb9(0, false);
        this.O.f = jb9Var2;
        this.L.f = jb9Var2;
        this.M.f = jb9Var2;
        this.R8.f = jb9Var2;
    }

    public static void E6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, nd6.M0(2131746135, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, nd6.M0(2131744887, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131753632, null));
        spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131748809, null));
        spannableStringBuilder2.setSpan(new bbc(hm.n1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(nd6.M0(2131748072, null));
            spannableStringBuilder3.setSpan(new bbc(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || hm.W0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(nd6.M0(2131744058, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new tpb(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(nd6.M0(2131743512, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new tpb(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, nd6.M0(2131751677, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, nd6.M0(2131750518, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, nd6.M0(2131746032, null));
    }

    public static int G2(zv1 zv1Var) {
        return zv1Var.currentAccount;
    }

    public static Integer K6(ArrayList arrayList, int i, int[] iArr) {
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

    public static TLRPC.TL_message O5(TLRPC.Message message) {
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

    public static boolean T7(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static ArrayList V5(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            iaa iaaVar = (iaa) arrayList.get(i);
            String str = iaaVar.c;
            if (str == null) {
                if (iaaVar.a != null) {
                    try {
                        File q0 = hm.q0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(iaaVar.a);
                        FileOutputStream fileOutputStream = new FileOutputStream(q0);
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
                        str = q0.getAbsolutePath();
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair N0 = hm.N0(str2);
                lq6 lq6Var = new lq6(0, str2, ((Integer) N0.first).intValue(), iaaVar.o, 0, 0);
                lq6Var.m(N0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    lq6Var.a = charSequence;
                }
                arrayList2.add(lq6Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence W6(s67 s67Var, n67 n67Var, int[] iArr) {
        if (s67Var != null) {
            String F1 = ye7.t1(s67Var.K1).F1(s67Var.k.restriction_reason);
            if (!TextUtils.isEmpty(F1)) {
                return F1;
            }
            if (s67Var.S4() && !v5c.m(s67Var)) {
                return s67Var.i2();
            }
            CharSequence charSequence = s67Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (n67Var != null) {
                ArrayList arrayList = n67Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    s67 s67Var2 = (s67) arrayList.get(i);
                    CharSequence charSequence3 = s67Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = s67Var2.e1();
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

    public static SpannableStringBuilder Y6(long j, s67 s67Var, boolean z) {
        TLRPC.Chat N0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long Z0 = s67Var.Z0();
            int i = s67Var.K1;
            if (j != Z0) {
                int i2 = (Z0 > 0L ? 1 : (Z0 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(Z0));
                    if (Y1 != null) {
                        spannableStringBuilder.append((CharSequence) rw2.m(0, Y1.first_name, Y1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (N0 = ye7.t1(i).N0(Long.valueOf(-Z0))) != null) {
                    spannableStringBuilder.append((CharSequence) N0.title).append((CharSequence) ":\n");
                }
            }
        }
        String F1 = ye7.t1(s67Var.K1).F1(s67Var.k.restriction_reason);
        if (!TextUtils.isEmpty(F1)) {
            spannableStringBuilder.append((CharSequence) F1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = s67Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(s67Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout Z5(Activity activity, wqb wqbVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(hm.L(48.0f));
        frameLayout.setPadding(hm.L(14.0f), hm.L(4.0f), hm.L(14.0f), hm.L(4.0f));
        xb xbVar = new xb(activity, (byte) 17);
        int i2 = 3;
        xbVar.setMaxLines(3);
        xbVar.setGravity(3);
        xbVar.setEllipsize(TextUtils.TruncateAt.END);
        asb.X(xbVar, brb.E8, wqbVar);
        xbVar.setTextSize(1, i);
        xbVar.setMaxWidth(hm.L(170.0f));
        xbVar.setText(charSequence);
        if (nd6.a0) {
            i2 = 5;
        }
        frameLayout.addView(xbVar, dve.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static int a7() {
        return hm.L(102.0f);
    }

    public static zv1 ga(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new zv1(bundle);
    }

    public static zv1 ha(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new zv1(bundle);
    }

    public final void A4(s67 s67Var, s67 s67Var2) {
        long D1 = s67Var.D1();
        if (D1 != 0) {
            zj6 zj6Var = this.O6;
            ArrayList arrayList = (ArrayList) zj6Var.f(D1);
            if (arrayList == null) {
                arrayList = te4.s(zj6Var, D1);
            }
            arrayList.add(s67Var);
            if (s67Var2 != null) {
                arrayList.remove(s67Var2);
            }
        }
    }

    public final void A5() {
        FrameLayout frameLayout = this.f1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.U.getInputBubbleHeight() + c + hm.L(9.0f)) * (-0.5f));
        }
    }

    public final void A6(Canvas canvas) {
        float f;
        r7 p7 = p7();
        if (p7 == null) {
            return;
        }
        View view = (View) p7.getParent();
        float x = this.actionBar.getX();
        o3c o3cVar = this.n0;
        if (o3cVar != null) {
            f = o3cVar.getProgress() * this.n0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (p7.getX() + (view.getX() + (x - f))) - this.n0.getX();
        float y = (p7.getY() + (view.getY() + this.actionBar.getY())) - this.n0.getY();
        Paint paint = this.Lb;
        if (paint == null) {
            paint = new Paint(1);
            this.Lb = paint;
        }
        paint.setColor(brb.p1(this.n0.getProgress(), getThemedColor(brb.d6)));
        canvas.drawCircle((p7.getWidth() / 2.0f) + x2, (p7.getHeight() / 2.0f) + y, hm.L(23.0f), this.Lb);
        canvas.save();
        canvas.translate(x2, y);
        p7.draw(canvas);
        canvas.restore();
    }

    public final boolean A7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.o6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    s67 s67Var = (s67) sparseArrayArr[i].valueAt(i2);
                    if (s67Var != null && (message = s67Var.k) != null && message.noforwards) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void A8(Integer num, Boolean bool) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic2;
        zv1 zv1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic f;
        if (num.intValue() != c()) {
            this.ld = false;
            wm1 wm1Var = this.Fc;
            if (wm1Var != null) {
                hm.r(wm1Var);
                this.Fc.run();
                this.Fc = null;
            }
            iw1 iw1Var = this.Ic;
            if (iw1Var != null && num.intValue() == 0) {
                iw1Var.b(0, 0L);
            }
            m4c m4cVar = this.g2;
            long intValue = num.intValue();
            ArrayList l = ye7.t1(m4cVar.e).h4.l(-m4cVar.f);
            if (l != null) {
                int size = l.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = l.get(i3);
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
            if (message == null && tL_forumTopic != null && (f = getMessagesController().h4.f(-a(), tL_forumTopic.id)) != null) {
                message = f.topicStartMessage;
                tL_forumTopic2 = f;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null || num.intValue() == 0) {
                this.Mb = SystemClock.uptimeMillis();
                this.H7 = bool.booleanValue();
                if (num.intValue() == 0) {
                    nb(c());
                } else if (c() == 0) {
                    nb(num.intValue());
                } else {
                    this.F7 = -1;
                }
                getConnectionsManager().cancelRequestsForGuid(this.classGuid);
                getMessagesStorage().k(this.classGuid);
                this.classGuid = ConnectionsManager.generateClassGuid();
                kb();
                this.x5 = null;
                this.M7 = 0;
                this.C7 = false;
                this.D7 = true;
                this.Y7 = true;
                this.Z7 = 0;
                this.b8 = null;
                this.z6.clear();
                this.c = false;
                if (message != null && num.intValue() != 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new s67(getCurrentAccount(), message, false, false));
                    zv1Var = this;
                    zv1Var.Ob(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    zv1Var = this;
                    zv1Var.r4 = null;
                    zv1Var.p4 = null;
                    zv1Var.m4 = null;
                    zv1Var.F5 = null;
                    zv1Var.A4 = 0;
                    zv1Var.B4 = 0;
                    zv1Var.C4 = 0;
                    zv1Var.s4 = 0L;
                    zv1Var.t4 = 0;
                    zv1Var.u4 = null;
                    zv1Var.x4 = false;
                    zv1Var.v4 = false;
                }
                iu1 iu1Var = zv1Var.D0;
                if (iu1Var != null) {
                    if (iu1Var.J >= 0 && !iu1Var.I()) {
                        iu1 iu1Var2 = zv1Var.D0;
                        iu1Var2.s(iu1Var2.J);
                    } else {
                        iu1 iu1Var3 = zv1Var.D0;
                        if (iu1Var3.J < 0 && iu1Var3.I()) {
                            zv1Var.D0.i(0);
                        }
                    }
                    zv1Var.D0.O();
                }
                zv1Var.N6();
                zv1Var.xd(true);
                zv1Var.p1.n(true);
                if (tL_forumTopic2 != null) {
                    zv1Var.Dd();
                } else {
                    zv1Var.p1.b();
                }
                zv1Var.g2.setCurrentTopic(zv1Var.c());
                zv1Var.Ad(true);
                zv1Var.Qc(true);
                zv1Var.getMessagesController().Y4(-zv1Var.a(), zv1Var.c());
                zv1Var.Za();
                zv1Var.F7(true);
                zv1Var.E7(true);
                zv1Var.H4(true, true);
                if (zv1Var.a0 != null) {
                    if (!nec.w(zv1Var.f)) {
                        zv1Var.a0.N0(false);
                    }
                    zv1Var.a0.C2(true);
                }
                if (tL_forumTopic2 != null) {
                    zv1Var.getMessagesController().h4.k(zv1Var.l6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                zv1Var.A1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                zv1Var.B1 = i2;
                zv1Var.kd(false);
                zv1Var.jd(false);
                zv1Var.Bd();
                qv1 qv1Var = zv1Var.md;
                if (qv1Var != null && zv1Var.actionBar.o0) {
                    qv1Var.k(null);
                }
                if (nec.w(zv1Var.f)) {
                    zv1Var.getMediaDataController().L0(mh7.a(zv1Var.l6, num.intValue()), true);
                }
            }
        }
    }

    public final void A9() {
        ye7 messagesController = getMessagesController();
        long j = this.l6;
        long j2 = this.d7;
        int i = this.classGuid;
        int i2 = this.g4;
        long j3 = this.s4;
        int i3 = this.C4;
        int i4 = this.n6;
        this.n6 = i4 + 1;
        messagesController.h3(j, j2, false, 30, 0, 0, true, 0, i, 0, i2, j3, i3, i4, this.x4);
    }

    public final void Aa(int i, boolean z) {
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && qm5Var.getLastFragment() == this) {
            Bundle bundle = new Bundle();
            TLRPC.EncryptedChat encryptedChat = this.h;
            if (encryptedChat != null) {
                bundle.putInt("enc_id", encryptedChat.id);
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null) {
                    bundle.putLong("chat_id", chat.id);
                } else {
                    bundle.putLong("user_id", this.f.id);
                }
            }
            bundle.putInt("chatMode", 1);
            if (z) {
                bundle.putInt("converting_toast_from", i);
                bundle.putBoolean("converting_toast", true);
            }
            zv1 zv1Var = new zv1(bundle);
            if (this.x4) {
                up4.a(zv1Var, mh7.a(a(), c()));
            }
            zv1Var.o9 = new sr1(this);
            presentFragment(zv1Var, false);
        }
    }

    public final void Ab(ClipData clipData, boolean z, int i) {
        int i2 = 0;
        if (this.H5 != null) {
            while (i2 < clipData.getItemCount()) {
                Uri uri = clipData.getItemAt(i2).getUri();
                if (uri != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(uri);
                    Fb(i, arrayList, z);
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
        Fb(i, arrayList2, z);
    }

    public final void Ac(boolean z, boolean z2) {
        ns1 ns1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.H2 != null) && this.g4 == 0 && (ns1Var = this.a0) != null && ns1Var.getAudioVideoButtonContainer() != null && this.a0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                ei5 ei5Var = this.H2;
                if (ei5Var == null) {
                    int indexOfChild = this.m1.indexOfChild(this.U);
                    if (indexOfChild != -1) {
                        ei5Var = x4(310.0f, 3, indexOfChild + 1, false);
                        this.H2 = ei5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    ei5Var.f(true);
                    return;
                }
                if (this.a0.T2) {
                    if (z2) {
                        i = 2131749012;
                    } else {
                        i = 2131749014;
                    }
                    ei5Var.u(nd6.M0(i, null));
                } else {
                    ei5Var.u(nd6.M0(2131749013, null));
                }
                this.H2.y(this.a0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void Ad(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Ad(boolean):void");
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        boolean z;
        int i2;
        int i3;
        if (i == 0) {
            ia();
            return;
        }
        boolean z2 = true;
        int i4 = 4;
        int i5 = 0;
        if (i == 1) {
            View view = this.V;
            if (view != null) {
                view.setAlpha(f);
                View view2 = this.V;
                if (f > 0.0f) {
                    i4 = 0;
                }
                view2.setVisibility(i4);
            }
        } else if (i == 2) {
            ia();
            E5();
            jj8 jj8Var = this.Bd;
            if (jj8Var != null) {
                jj8Var.setAnimatedVisibility(this.vd.e);
            }
        } else {
            int i6 = 8;
            if (i == 3) {
                fn0 fn0Var = this.wd;
                float f3 = 1.0f - fn0Var.e;
                this.b1.setAlpha(f3);
                v02 v02Var = this.b1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                v02Var.setVisibility(i3);
                float f4 = 1.0f - fn0Var.e;
                m4c m4cVar = this.g2;
                if (m4cVar != null) {
                    m4cVar.setAlpha(f4);
                    m4c m4cVar2 = this.g2;
                    if (f4 <= 0.0f) {
                        i5 = 8;
                    }
                    m4cVar2.setVisibility(i5);
                }
            } else if (i == 4) {
                zd zdVar = this.Z3;
                fn0 fn0Var2 = this.xd;
                if (zdVar != null) {
                    float f5 = fn0Var2.e;
                    zdVar.setAlpha(f5);
                    zd zdVar2 = this.Z3;
                    if (f5 > 0.0f) {
                        i6 = 0;
                    }
                    zdVar2.setVisibility(i6);
                }
                if (fn0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                i02 i02Var = this.Z;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                i02Var.setVisibility(i2);
                x5();
                if (fn0Var2.e >= 1.0f) {
                    z2 = false;
                }
                wr1 wr1Var = this.A0;
                if (z2) {
                    i4 = 0;
                }
                wr1Var.setVisibility(i4);
                E5();
                H5();
                G5();
                this.glassEngine.g();
            } else if (i == 5) {
                w5();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.setSearchFactor(f);
                }
            } else if (i == 6) {
                B5();
            }
        }
    }

    public final void B4() {
        if (getParentLayout() == null) {
            return;
        }
        fe0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.l6, this.Ta, this.Sa);
    }

    public final void B5() {
        int i;
        float f = this.zd.e;
        pg5 pg5Var = this.I1;
        int i2 = 8;
        if (pg5Var != null) {
            pg5Var.setAlpha(f);
            pg5 pg5Var2 = this.I1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            pg5Var2.setVisibility(i);
        }
        fv fvVar = this.a4;
        if (fvVar != null) {
            float f2 = 1.0f - f;
            fvVar.setAlpha(f2);
            fv fvVar2 = this.a4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            fvVar2.setVisibility(i2);
        }
    }

    public final void B6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        s67 s67Var = this.H5;
        if (s67Var != null && (message = s67Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final boolean B7() {
        ou1 ou1Var = this.v9;
        if (ou1Var != null && ou1Var.w()) {
            return true;
        }
        return false;
    }

    public final void B8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != c()) {
            this.Mb = SystemClock.uptimeMillis();
            this.H7 = bool.booleanValue();
            if (l.longValue() == 0) {
                nb(c());
            } else if (c() == 0) {
                nb(l.longValue());
            } else {
                this.F7 = -1;
            }
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            kb();
            this.x5 = null;
            this.M7 = 0;
            this.C7 = false;
            this.D7 = true;
            this.Y7 = true;
            this.Z7 = 0;
            this.b8 = null;
            this.z6.clear();
            this.s4 = l.longValue();
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(-a(), l.longValue());
            if (l.longValue() != 0 && f != null) {
                int i3 = f.read_inbox_max_id;
                this.A4 = i3;
                this.B4 = f.read_outbox_max_id;
                this.C4 = Math.max(1, i3);
                getMessagesController().h4.k(this.l6, fh3.n(f.from_id));
            } else {
                this.r4 = null;
                this.p4 = null;
                this.m4 = null;
                this.F5 = null;
                this.A4 = 0;
                this.B4 = 0;
                this.C4 = 0;
                this.s4 = 0L;
                this.t4 = 0;
                this.u4 = null;
                this.x4 = false;
                this.v4 = false;
            }
            N6();
            xd(true);
            this.p1.n(true);
            this.p1.b();
            this.g2.setCurrentTopic(l.longValue());
            Ad(true);
            Qc(true);
            getMessagesController().Y4(-a(), c());
            G7(true);
            E7(true);
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.N0(false);
                this.a0.C2(true);
            }
            H4(true, true);
            if (f != null) {
                i = f.unread_reactions_count;
            } else {
                i = 0;
            }
            this.A1 = i;
            if (f != null) {
                i2 = f.unread_poll_votes_count;
            } else {
                i2 = 0;
            }
            this.B1 = i2;
            kd(false);
            jd(false);
            Bd();
            qv1 qv1Var = this.md;
            if (qv1Var != null && this.actionBar.o0) {
                qv1Var.k(null);
            }
        }
    }

    public final void B9(int i, Boolean bool, TLRPC.WebPage webPage, TL_account.getWebPagePreview getwebpagepreview) {
        s67 s67Var;
        s67 s67Var2;
        if (this.bc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.Y5 = webPage;
            String str = getwebpagepreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.Y5 = null;
                w67 w67Var = this.x5;
                if (w67Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.a0.getFieldText();
                    s67 s67Var3 = this.F5;
                    if (s67Var3 == this.m4) {
                        s67Var2 = null;
                    } else {
                        s67Var2 = s67Var3;
                    }
                    w67Var.e(i2, null, fieldText, s67Var2, this.D5, this.H5);
                }
                D6();
                return;
            }
            boolean z = webPage instanceof TLRPC.TL_webPagePending;
            if (z) {
                this.a6 = str;
            }
            if (this.h != null && z) {
                webPage.url = str;
            }
            w67 w67Var2 = this.x5;
            if (w67Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.a0.getFieldText();
                s67 s67Var4 = this.F5;
                if (s67Var4 == this.m4) {
                    s67Var = null;
                } else {
                    s67Var = s67Var4;
                }
                w67Var2.e(i3, null, fieldText2, s67Var, this.D5, this.H5);
            }
            hc(true, this.Y5, false);
            return;
        }
        this.Y5 = null;
        D6();
    }

    public final void Ba(TLRPC.Chat chat) {
        boolean z;
        ei5 ei5Var = this.K1;
        if (ei5Var != null && ei5Var.W) {
            ei5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ei5 ei5Var2 = this.L1;
        if (ei5Var2 != null && ei5Var2.W) {
            ei5Var2.f(true);
            z = true;
        }
        if (z) {
            hm.d3(new vj1(this, chat, (byte) 16), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.yd.a(true, true);
            r7 r7Var = this.j0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = this.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            es2 es2Var = this.f0;
            if (es2Var != null) {
                es2Var.b(false);
            }
            r7 r7Var2 = this.k0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(0);
            }
            r7 r7Var3 = this.p0;
            if (r7Var3 != null && this.ia) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.q0;
            if (q6Var2 != null && this.ja) {
                q6Var2.e(8);
            }
            r7 r7Var4 = this.l0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = this.m0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
            this.r0 = true;
            od(0, 0, -1);
            Qc(false);
            ImageView imageView = this.h3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.i3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        r7 r7Var6 = this.k0;
        if (r7Var6 != null) {
            this.bd = true;
            this.k5 = false;
            r7Var6.G(false);
            this.bd = false;
        }
        vb(chat, null);
        hd(0, true);
    }

    public final void Bb(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (r5()) {
            if (!TextUtils.isEmpty(str)) {
                haa b = haa.b(str, this.l6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = X6();
                b.O = j;
                b.L = z2;
                b.Q = 0L;
                b.R = k7();
                b.T = this.y5;
                jaa.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                haa g = haa.g((TLRPC.User) obj, this.l6, null, null, null, null, z, i, 0);
                g.K = X6();
                g.O = j2;
                g.L = z2;
                g.Q = 0L;
                g.R = k7();
                g.T = this.y5;
                getSendMessagesHelper().q0(g);
                j2 = 0;
            }
            E4();
        }
    }

    public final boolean Bc(s67 s67Var) {
        if (this.g4 == 0 && s67Var != null && s67Var.a5()) {
            return true;
        }
        return false;
    }

    public final void Bd() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        p7 p7Var = this.w0;
        if (p7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && de2.i(this.currentAccount, chat, this.r4) && (tL_forumTopic = this.r4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            p7Var.e(i);
        }
    }

    @Override
    public final rpa C() {
        return this.m1;
    }

    public final void C4(s67 s67Var, boolean z) {
        D4(s67Var, z, true);
    }

    public final void C5() {
        if (this.m1 == null) {
            return;
        }
        this.rd = K4(false);
        this.sd = K4(true);
        this.U.setInputBubbleHeight(this.rd);
        fd();
        Pc();
        y5();
        v5();
        A5();
        z5();
    }

    public final o3c C6() {
        long c;
        boolean z;
        if (this.n0 == null && getParentActivity() != null && this.m1 != null) {
            o3c o3cVar = new o3c(getParentActivity(), this.currentAccount, a(), this.Ca, new ct1(this));
            this.n0 = o3cVar;
            this.m1.addView(o3cVar, dve.c(-1.0f, -1));
        }
        o3c o3cVar2 = this.n0;
        if (o3cVar2 != null) {
            if (d8()) {
                c = f7();
            } else {
                c = c();
            }
            o3cVar2.setCurrentTopic(c);
            o3c o3cVar3 = this.n0;
            if (this.j0 != null) {
                z = true;
            } else {
                z = false;
            }
            o3cVar3.setMenuAvailable(z);
        }
        return this.n0;
    }

    public final void C7() {
        gv3 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.z()) {
                this.Ad.s(5, false, true);
                this.actionBar.y();
            } else {
                return;
            }
        }
        this.s6 = 0;
        this.v6 = 0;
        this.t6 = 0;
        this.x6 = 0;
        this.y6 = 0;
        this.w6 = 0;
        ns1 ns1Var = this.a0;
        if (ns1Var != null && (editField = ns1Var.getEditField()) != null) {
            if (this.a0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        ou1 ou1Var = this.v9;
        if (ou1Var != null) {
            ou1Var.e(true);
            SparseArray sparseArray = this.v9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        st1 st1Var = this.F9;
        if (st1Var != null) {
            hm.r(st1Var.I);
            st1Var.a();
        }
        ns1 ns1Var2 = this.a0;
        if (ns1Var2 != null) {
            ns1Var2.b0 = false;
        }
        this.G9 = false;
        if (this.Nb != null) {
            K7();
        }
    }

    public final void C8(int i) {
        this.actionBar.setSubtitle(nd6.G(i, "messages", new Object[0]));
    }

    public final void C9(CharSequence charSequence, ye7 ye7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        kbc[] kbcVarArr;
        if (this.X5 != 0) {
            getConnectionsManager().cancelRequest(this.X5, true);
            this.X5 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = hm.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (kbcVarArr = (kbc[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), kbc.class)) != null && kbcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (kbc kbcVar : kbcVarArr) {
                    arrayList.add(kbcVar.getURL());
                }
            }
            if (arrayList != null && this.Z5 != null && arrayList.size() == this.Z5.size()) {
                boolean z3 = true;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (!TextUtils.equals((CharSequence) arrayList.get(i), (CharSequence) this.Z5.get(i))) {
                        z3 = false;
                    }
                }
                if (z3 && !z2) {
                    return;
                }
            }
            this.Z5 = arrayList;
        } catch (Exception e) {
            fd4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                hm.c3(new go1(this, (byte) 5));
                return;
            }
        }
        if (arrayList == null) {
            hm.c3(new go1(this, (byte) 4));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && ye7Var.z2 == 2) {
            hm.c3(new gn1(this, ye7Var, charSequence, z));
            return;
        }
        TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
        if (str instanceof String) {
            charSequence2 = str;
            getwebpagepreview.message = charSequence2;
        } else {
            charSequence2 = str.toString();
            getwebpagepreview.message = charSequence2;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage == null || !charSequence2.equals(webPage.displayedText)) {
            int i2 = this.bc + 1;
            this.bc = i2;
            po1 po1Var = new po1(this, i2, getwebpagepreview, (byte) 0);
            HashMap hashMap = this.cc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.cc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(getwebpagepreview.message);
            if (webPage2 != null) {
                po1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            p pVar = new p(this, getwebpagepreview, po1Var, (byte) 6);
            if (this.X5 != 0) {
                getConnectionsManager().cancelRequest(this.X5, true);
            }
            this.X5 = getConnectionsManager().sendRequestTyped(getwebpagepreview, new lc((byte) 0), new wf2(this, pVar, (byte) 8));
            getConnectionsManager().bindRequestToGuid(this.X5, this.classGuid);
        }
    }

    public final void Ca(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        r7 r7Var;
        int i2;
        ei5 ei5Var = this.K1;
        if (ei5Var != null && ei5Var.W) {
            ei5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ei5 ei5Var2 = this.L1;
        if (ei5Var2 != null && ei5Var2.W) {
            ei5Var2.f(true);
            z = true;
        }
        if (z) {
            hm.d3(new hm1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.yd.a(true, true);
            r7 r7Var2 = this.j0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            q6 q6Var = this.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            es2 es2Var = this.f0;
            if (es2Var != null) {
                es2Var.b(false);
            }
            if ((this.s4 == 0 || (i2 = this.g4) == 3 || i2 == 8) && (r7Var = this.k0) != null) {
                r7Var.setVisibility(0);
            }
            r7 r7Var3 = this.p0;
            if (r7Var3 != null && this.ia) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.q0;
            if (q6Var2 != null && this.ja) {
                q6Var2.e(8);
            }
            r7 r7Var4 = this.l0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = this.m0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
            this.r0 = true;
            od(0, 0, -1);
            Qc(false);
        }
        if ((this.s4 == 0 || this.x4 || (i = this.g4) == 3 || i == 8) && !nec.B(this.f)) {
            if (str == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.k5 = z2;
            r7 r7Var6 = this.k0;
            if (r7Var6 != null) {
                r7Var6.G(z2);
            }
        }
        r7 r7Var7 = this.k0;
        if (r7Var7 != null) {
            r7Var7.P(str, false);
        }
        iu6 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.I3 = str2;
        mediaDataController.a2(str2, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, !TextUtils.isEmpty(str), this.F3);
        hd(0, true);
    }

    public final void Cb(int i, ArrayList arrayList, boolean z, boolean z2) {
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
                lq6 lq6Var = (lq6) obj;
                ?? obj2 = new Object();
                if (!lq6Var.b && (str2 = lq6Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = lq6Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = lq6Var.c;
                obj2.f = lq6Var.g;
                obj2.p = lq6Var.d();
                obj2.o = lq6Var.b;
                obj2.q = lq6Var.i();
                obj2.z = lq6Var.m;
                obj2.A = lq6Var.P;
                CharSequence charSequence = lq6Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = lq6Var.n;
                obj2.j = lq6Var.r;
                obj2.h = lq6Var.x;
                obj2.k = lq6Var.s;
                obj2.r = lq6Var.L;
                obj2.x = lq6Var.c();
                arrayList2.add(obj2);
                lq6Var.e();
            }
            F6(((iaa) arrayList2.get(0)).d, ((iaa) arrayList2.get(0)).i);
            jaa.W(getAccountInstance(), arrayList2, this.l6, this.F5, this.m4, null, this.D5, z2, true, null, null, z, i, 0, ((iaa) arrayList2.get(0)).t, null, X6(), 0L, false, 0L, k7(), this.y5, null, false);
            E4();
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.setFieldText("");
            }
        }
        if (i != 0) {
            int i4 = this.h4;
            if (i4 == -1) {
                this.h4 = 0;
            } else {
                i2 = i4;
            }
            this.h4 = arrayList.size() + i2;
            nd(true);
        }
    }

    public final void Cc(float f) {
        View view = this.w9;
        if (view instanceof bd2) {
            ((bd2) view).setSlidingOffset(f);
        } else if (view instanceof dm1) {
            ((dm1) view).setWalletSlidingOffset(f);
        }
    }

    public final void Cd() {
        TLRPC.TL_forumTopic tL_forumTopic;
        qr1 qr1Var = this.p1;
        if (qr1Var != null && (tL_forumTopic = this.r4) != null) {
            qr1Var.setTitle(tL_forumTopic.title);
        }
        Dd();
    }

    @Override
    public final List D() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (de2.T(this.e)) {
            arrayList.add(new hm4(nd6.M0(2131751545, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = nd6.M0(2131751542, null);
                } else {
                    M0 = nd6.M0(2131751543, null);
                }
            } else {
                M0 = nd6.M0(2131751544, null);
            }
            arrayList.add(new hm4(nd6.a0(null, null, 2131751541, M0), new go1(this, (byte) 2)));
            arrayList.add(new hm4(nd6.M0(2131751540, null), new go1(this, (byte) 3)));
        }
        if (this.f == null) {
            arrayList.add(new hm4(nd6.M0(2131751550, null)));
            arrayList.add(new hm4(nd6.M0(2131751549, null), 0.0f, 255.0f, new qn("", (byte) 6)));
            arrayList.add(new hm4(nd6.M0(2131751548, null), 1.0f, 10.0f, new v20(this)));
        }
        return arrayList;
    }

    public final void D4(defpackage.s67 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.D4(s67, boolean, boolean):void");
    }

    public final void D5() {
        int i;
        zv1 zv1Var = this.Ba;
        if (zv1Var != null) {
            zv1Var.D5();
        }
        int L = hm.L(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hm.m + ((int) t7(hm.L(7.0f)));
        zs1 zs1Var = this.D1;
        if (zs1Var != null) {
            i = hm.L(zs1Var.F * 35.0f);
        } else {
            i = 0;
        }
        int L2 = hm.L(U6() * 43.0f) + L + i;
        int L3 = hm.L(60.0f) + ((int) this.w.d());
        fv fvVar = this.a4;
        if (fvVar != null) {
            fvVar.setPadding(0, L2, 0, L3);
        }
        pg5 pg5Var = this.I1;
        if (pg5Var != null) {
            pg5Var.e.setPadding(0, L2, 0, L3);
            pg5Var.d.setTranslationY((L2 - L3) / 2.0f);
        }
        zd zdVar = this.Z3;
        if (zdVar != null) {
            i02 i02Var = (i02) zdVar.b;
            i02Var.setFadeZoneTop(L2);
            i02Var.setFadeZoneBottom(L3);
        }
        xl4 xl4Var = this.r2;
        if (xl4Var != null) {
            xl4Var.setTranslationY(L2);
        }
        v5b v5bVar = this.s2;
        if (v5bVar != null) {
            v5bVar.a.setTranslationY(((L2 - L3) / 2.0f) + hm.L(32.0f));
        }
    }

    public final void D6() {
        u67 u67Var;
        e97 e97Var = this.y5;
        if (e97Var != null) {
            gc(e97Var);
            return;
        }
        TLRPC.WebPage webPage = this.Y5;
        if (webPage != null) {
            hc(true, webPage, false);
            return;
        }
        ov1 ov1Var = this.D5;
        s67 s67Var = this.F5;
        if (ov1Var != null) {
            fc(s67Var, ov1Var);
        } else if (s67Var != null && s67Var != this.m4) {
            ec(s67Var);
        } else {
            w67 w67Var = this.x5;
            if (w67Var != null && (u67Var = w67Var.b) != null) {
                dc(u67Var.e);
                return;
            }
            s67 s67Var2 = this.H5;
            if (s67Var2 != null) {
                bc(true, null, s67Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                hc(false, null, true);
            }
        }
    }

    public final void D7() {
        if (getUserConfig().p()) {
            d41.b0(this).c(nd6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            ab(this.v5);
            cb(this.v5);
            return;
        }
        showDialog(new jn8((e) this, 3, true));
    }

    public final void D8(int i) {
        if (i != 0) {
            hm.c3(new um1(this, i, (byte) 7));
        } else {
            this.actionBar.setSubtitle(nd6.M0(2131747891, null));
        }
    }

    public final void D9(int i, s67 s67Var) {
        if (i == 1) {
            TLRPC.TL_contacts_acceptContact tL_contacts_acceptContact = new TLRPC.TL_contacts_acceptContact();
            tL_contacts_acceptContact.id = getMessagesController().r1(this.f);
            getConnectionsManager().sendRequest(tL_contacts_acceptContact, new yn1(this, (byte) 2));
            return;
        }
        haa g = haa.g(getUserConfig().f(), this.l6, s67Var, this.m4, null, null, true, 0, 0);
        g.K = X6();
        jaa.B(this.currentAccount).q0(g);
        if (this.g4 == 0) {
            ea(false);
        }
        E7(false);
    }

    public final void Da(TLRPC.User user) {
        boolean z;
        ei5 ei5Var = this.K1;
        if (ei5Var != null && ei5Var.W) {
            ei5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ei5 ei5Var2 = this.L1;
        if (ei5Var2 != null && ei5Var2.W) {
            ei5Var2.f(true);
            z = true;
        }
        if (z) {
            hm.d3(new wo1(this, user, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.o0) {
            this.yd.a(true, true);
            r7 r7Var = this.j0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = this.g0;
            if (q6Var != null) {
                q6Var.e(8);
            }
            es2 es2Var = this.f0;
            if (es2Var != null) {
                es2Var.b(false);
            }
            r7 r7Var2 = this.k0;
            if (r7Var2 != null) {
                r7Var2.setVisibility(0);
            }
            r7 r7Var3 = this.p0;
            if (r7Var3 != null && this.ia) {
                r7Var3.setVisibility(8);
            }
            q6 q6Var2 = this.q0;
            if (q6Var2 != null && this.ja) {
                q6Var2.e(8);
            }
            r7 r7Var4 = this.l0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
            r7 r7Var5 = this.m0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(8);
            }
            this.r0 = true;
            od(0, 0, -1);
            Qc(false);
            ImageView imageView = this.h3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.i3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        r7 r7Var6 = this.k0;
        if (r7Var6 != null) {
            this.bd = true;
            this.k5 = false;
            r7Var6.G(false);
            this.bd = false;
        }
        vb(null, user);
        hd(0, true);
    }

    public final ag2 Db(s67 s67Var) {
        if (s67Var != null && !s67Var.N3() && s67Var.k4() && s67Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(s67Var.e1(), this.l6);
            s67Var.I0 = true;
            if (s67Var.O3() || (!s67Var.f4() && !s67Var.R4())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(s67Var);
                cd(arrayList, true);
            }
            return new ag2(this, T, s67Var, (byte) 14);
        }
        return null;
    }

    public final void Dc(s67 s67Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (s67Var != null && getParentActivity() != null) {
            cf2 cf2Var = this.wa;
            if (cf2Var != null && cf2Var.d()) {
                this.wa.setHiddenByScroll(true);
            }
            if (this.k0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.o0) {
                    aVar.p(true);
                    this.a0.R1();
                }
            }
            TLRPC.Message message = s67Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                qj9 qj9Var = new qj9(richMessage);
                qj9Var.K = this;
                qj9Var.r = s67Var;
                presentFragment(qj9Var);
                return;
            }
            this.X1.getAdapter().g0 = false;
            this.a0.setVisibility(0);
            bc(true, null, s67Var, null, null, true, 0, null, false, 0L, null, true);
            Qc(false);
            if (!z) {
                Z4();
            } else {
                this.y5 = e97.b(s67Var.k.suggested_post);
            }
            this.a0.I1(false, false, true);
            hd(0, true);
            Hd(false);
            if (!z && !s67Var.r1 && !s67.a4(s67Var.k) && this.g4 != 9) {
                TLRPC.TL_messages_getMessageEditData tL_messages_getMessageEditData = new TLRPC.TL_messages_getMessageEditData();
                tL_messages_getMessageEditData.peer = getMessagesController().k1(this.l6);
                tL_messages_getMessageEditData.id = s67Var.e1();
                this.G5 = getConnectionsManager().sendRequest(tL_messages_getMessageEditData, new yn1(this, (byte) 1));
                return;
            }
            ns1 ns1Var = this.a0;
            cy1 cy1Var = ns1Var.u2;
            if (cy1Var != null) {
                cy1Var.setEnabled(true);
                ns1Var.u2.h(false);
            }
        }
    }

    public final void Dd() {
        qr1 qr1Var;
        qr1 qr1Var2;
        if (nec.w(this.f) && (qr1Var2 = this.p1) != null) {
            qr1Var2.getAvatarImageView().setVisibility(0);
            this.p1.b();
        } else if (this.r4 != null && (qr1Var = this.p1) != null) {
            qr1Var.getAvatarImageView().setVisibility(0);
            up4.q(this.p1.getAvatarImageView(), this.r4, true, true, this.Ca);
        }
    }

    @Override
    public final boolean E() {
        return false;
    }

    public final void E4() {
        this.y5 = null;
        if (this.s4 == 0 || this.x4) {
            if (this.x4) {
                this.F5 = this.m4;
            } else {
                this.F5 = null;
            }
            this.D5 = null;
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.a2(null, null, null);
            }
        }
        E7(false);
        if (this.g4 == 0) {
            getMediaDataController().F(this.l6, this.s4, true);
        }
    }

    public final void E5() {
        int i;
        float f = (1.0f - this.xd.e) * (1.0f - this.vd.e);
        this.y1.setTranslationX((1.0f - f) * hm.L(80.0f));
        this.y1.setAlpha(f);
        u02 u02Var = this.y1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        u02Var.setVisibility(i);
    }

    public final void E7(boolean z) {
        cc(false, null, null, null, true, 0, null, false, 0L, z);
    }

    public final void E8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tL_messages_getHistory.peer = getMessagesController().k1(this.l6);
                tL_messages_getHistory.offset_date = this.O7 + 86400;
                tL_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getHistory, new qm(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(nd6.M0(2131747891, null));
        }
    }

    public final void E9() {
        this.za = null;
        this.A0.setOnInterceptTouchListener(null);
        Ib(this.m1, true);
        gg2.e(this.currentAccount).a.clear();
    }

    public final void Ea(bw5 bw5Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) bw5Var.A;
        ud2 ud2Var = new ud2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new si2(this, bw5Var, false, (byte) 15), getResourceProvider());
        ud2Var.e(this.l6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(ud2Var.f);
        bw5Var.t0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final fn1 Eb(s67 s67Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (s67Var != null && !s67Var.N3() && s67Var.k4()) {
            TLRPC.Message message = s67Var.k;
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
                        getMessagesController().y3(this.l6, i2, s67Var.k.random_id);
                        return null;
                    }
                    getMessagesController().z3(this.l6, s67Var.e1(), null, i2, 0L, z2);
                    return null;
                }
                return new fn1(this, s67Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Ec() {
        xk4 xk4Var = this.K9;
        if (xk4Var != null && !xk4Var.c) {
            xk4Var.c(false);
            try {
                this.K9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Ed() {
        boolean z;
        int i;
        float f;
        org.telegram.ui.ActionBar.a aVar;
        if (this.m0 == null) {
            return;
        }
        int i2 = 0;
        if (l8() && !this.r0 && ((aVar = this.actionBar) == null || !aVar.z())) {
            z = true;
        } else {
            z = false;
        }
        r7 r7Var = this.m0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        r7Var.setVisibility(i);
        r7 r7Var2 = this.j0;
        if (r7Var2 != null && (r7Var2.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = this.j0.getLayoutParams();
            if (!z) {
                i2 = hm.L(48.0f);
            }
            if (layoutParams.width != i2) {
                layoutParams.width = i2;
                this.j0.setLayoutParams(layoutParams);
            }
            r7 r7Var3 = this.j0;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            r7Var3.setAlpha(f);
            this.j0.setClickable(!z);
        }
        vd();
    }

    public final void F4(s67 s67Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
        String M0 = nd6.M0(2131689472, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        if (s67Var.D == 3) {
            ieVar.U = nd6.M0(2131747877, null);
        } else {
            ieVar.U = nd6.a0("NoHandleAppInstalled", null, 2131747904, s67Var.F0().mime_type);
        }
        showDialog(ieVar);
    }

    public final void F5() {
        zv1 zv1Var = this.Ba;
        if (zv1Var != null) {
            zv1Var.F5();
        }
        float f = 0.0f;
        if (!this.nb) {
            f = hm.L(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float t7 = t7(hm.L(7.0f)) + f;
        if (this.g2 != null) {
            t7 += u7(i4c.a);
        }
        if (this.D1 != null) {
            t7 += hm.L(35.0f) * this.D1.F;
        }
        this.Z.setFadeZoneTop((int) ((U6() * hm.L(43.0f)) + t7));
    }

    public final void F6(CharSequence charSequence, ArrayList arrayList) {
        if (this.H5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            s67 s67Var = this.H5;
            if (!isEmpty) {
                s67Var.y1 = charSequence;
                s67Var.z1 = arrayList;
            } else if (s67Var.F3()) {
                s67 s67Var2 = this.H5;
                s67Var2.y1 = "";
                s67Var2.z1 = new ArrayList();
            } else {
                ns1 ns1Var = this.a0;
                if (ns1Var != null) {
                    this.H5.y1 = ns1Var.getFieldText();
                    s67 s67Var3 = this.H5;
                    if (s67Var3.y1 == null && !TextUtils.isEmpty(s67Var3.k.message)) {
                        this.H5.y1 = "";
                    }
                }
            }
        }
    }

    public final void F7(boolean z) {
        if (this.m3.getTag() != null && !this.s3) {
            if (!this.y3 || this.u3) {
                this.m3.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.v3 = animatorSet;
                    animatorSet.setDuration(150L);
                    this.v3.playTogether(ObjectAnimator.ofFloat(this.m3, View.ALPHA, 0.0f));
                    this.v3.addListener(new zq1(this, (byte) 5));
                    this.v3.setStartDelay(this.p3);
                    this.v3.start();
                } else {
                    AnimatorSet animatorSet2 = this.v3;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                        this.v3 = null;
                    }
                    this.m3.setAlpha(0.0f);
                }
                this.p3 = (short) 500;
            }
        }
    }

    public final sd2 F8(Context context) {
        ud2 ud2Var = new ud2(context, this.currentAccount, this.j0.getPopupLayout().getSwipeBack(), false, new tr1(this), getResourceProvider());
        this.x1 = ud2Var;
        ud2Var.e(this.l6, c(), null);
        return this.x1.f;
    }

    public final void F9() {
        TLRPC.ChatFull chatFull = this.r8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = ye7.t1(this.currentAccount).X3;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = f21.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    em1 em1Var = new em1(this, (byte) 10);
                    em1 em1Var2 = new em1(this, (byte) 11);
                    Pattern pattern = jk.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String v2 = hm.v2(null, 2131624038);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new yj((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(hjb.e(hm.L(320.0f), hm.L(127.17949f), v2)));
                    frameLayout.addView(view, dve.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.W = frameLayout;
                    ieVar.P0 = 0.3974359f;
                    ieVar.S = nd6.M0(2131749303, null);
                    ieVar.U = hm.S2(nd6.M0(2131749304, null));
                    alertDialog$Builder.j(nd6.M0(2131749305, null), em1Var);
                    alertDialog$Builder.g(nd6.M0(2131752538, null), em1Var2);
                    showDialog(ieVar);
                }
            }
        }
    }

    public final void Fa(long j) {
        int i = 0;
        if (j < 0) {
            if (j == a()) {
                this.p1.e(true, false);
            } else if (getMessagesController().o2(j)) {
                showDialog(new dq2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new zv1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.p1.e(true, false);
                return;
            }
            e f0 = rs0.f0(this.currentAccount, j);
            if (f0 != null) {
                presentFragment(f0);
                return;
            }
            Bundle k = ow6.k(j, "user_id");
            if (this.h != null && j == this.f.id) {
                k.putLong("dialog_id", this.l6);
            }
            ProfileActivity profileActivity = new ProfileActivity(k, null);
            TLRPC.User user = this.f;
            if (user != null && user.id == j) {
                i = 1;
            }
            profileActivity.B3(i);
            presentFragment(profileActivity);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", j);
            bundle2.putBoolean("my_profile", true);
            presentFragment(new ProfileActivity(bundle2, null));
        }
    }

    public final void Fb(int i, ArrayList arrayList, boolean z) {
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
                    fd4.g(e, true);
                }
            }
            if (!f21.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String S0 = hm.S0(uri);
                if (S0 == null) {
                    String uri3 = uri.toString();
                    String q = MediaController.q(-1L, uri, "file");
                    if (q == null) {
                        Vb();
                    } else {
                        str = uri3;
                        S0 = q;
                    }
                } else {
                    str = S0;
                }
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    arrayList3 = new ArrayList();
                }
                ArrayList arrayList6 = arrayList2;
                ArrayList arrayList7 = arrayList3;
                arrayList6.add(S0);
                arrayList7.add(str);
                arrayList2 = arrayList6;
                arrayList3 = arrayList7;
            }
        }
        if (arrayList2 == null && arrayList4 == null) {
            return;
        }
        G6();
        jaa.U(i, this.l6, 0L, 0L, 0L, getAccountInstance(), this.D5, null, this.F5, this.m4, this.H5, null, null, X6(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        E7(false);
    }

    public final void Fc() {
        long j;
        mz mzVar = this.m8;
        if (mzVar != null) {
            hm.r(mzVar);
        }
        mz mzVar2 = new mz(this, (byte) 5);
        this.m8 = mzVar2;
        if (this.h8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        hm.d3(mzVar2, j);
    }

    public final void Fd() {
        int i;
        p7 p7Var = this.o0;
        if (p7Var == null) {
            return;
        }
        if (getMessagesController().j4.y(a()) && getMessagesController().j4.s(a())) {
            i = 0;
        } else {
            i = 8;
        }
        p7Var.e(i);
    }

    @Override
    public final void G(final lq6 lq6Var, final qhc qhcVar, final boolean z, final int i, final boolean z2, long j) {
        if (lq6Var == null) {
            return;
        }
        this.ud.a(false, true);
        s67 s67Var = this.H5;
        if (s67Var != null && s67Var.o5() && !de2.z(this.currentAccount, 24, s67.B0(this.H5.k))) {
            e97 e97Var = this.y5;
            if (e97Var == null) {
                e97Var = e97.b(this.H5.k.suggested_post);
            }
            if (!e0b.R(this.currentAccount, e97Var.a)) {
                xc(e97Var);
                return;
            }
        }
        if (qhcVar != null && qhcVar.s) {
            hn1 hn1Var = new hn1(this, (byte) 16);
            this.I7 = hn1Var;
            hm.d3(hn1Var, 3000L);
        }
        F6(lq6Var.a, lq6Var.n);
        jk.Y(this.currentAccount, a(), 1, new rfc() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                zv1 zv1Var = zv1.this;
                s67 s67Var2 = zv1Var.H5;
                lq6 lq6Var2 = lq6Var;
                qhc qhcVar2 = qhcVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (s67Var2 != null && s67Var2.o5()) {
                    e97 e97Var2 = zv1Var.y5;
                    if (e97Var2 == null) {
                        e97Var2 = e97.b(zv1Var.H5.k.suggested_post);
                    }
                    e97 e97Var3 = e97Var2;
                    if (lq6Var2.b) {
                        k5 accountInstance = zv1Var.getAccountInstance();
                        String str = lq6Var2.I;
                        String str2 = lq6Var2.g;
                        TLRPC.Photo photo = lq6Var2.e;
                        long j2 = zv1Var.l6;
                        s67 s67Var3 = zv1Var.H5;
                        s67 s67Var4 = zv1Var.m4;
                        ov1 ov1Var = zv1Var.D5;
                        ArrayList arrayList = lq6Var2.n;
                        int i3 = lq6Var2.x;
                        boolean z5 = lq6Var2.M;
                        CharSequence charSequence = lq6Var2.a;
                        jaa.a0(i3, i2, j2, lq6Var2.y, l.longValue(), zv1Var.k7(), accountInstance, ov1Var, s67Var3, s67Var4, null, e97Var3, zv1Var.X6(), qhcVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (lq6Var2.h != null) {
                        jaa.Y(zv1Var.getAccountInstance(), lq6Var2.h, lq6Var2.c, null, zv1Var.l6, zv1Var.H5, zv1Var.m4, zv1Var.D5, lq6Var2.n, lq6Var2.r, null, lq6Var2.x, null, qhcVar2, z3, i2, z4, lq6Var2.a, zv1Var.X6(), lq6Var2.y, l.longValue(), zv1Var.k7(), e97Var3);
                    } else if (lq6Var2.I != null) {
                        jaa.Y(zv1Var.getAccountInstance(), lq6Var2.I, lq6Var2.c, null, zv1Var.l6, zv1Var.H5, zv1Var.m4, zv1Var.D5, lq6Var2.n, lq6Var2.r, null, lq6Var2.x, null, qhcVar2, z3, i2, z4, lq6Var2.a, zv1Var.X6(), lq6Var2.y, l.longValue(), zv1Var.k7(), e97Var3);
                    }
                } else if (lq6Var2.b) {
                    k5 accountInstance2 = zv1Var.getAccountInstance();
                    String str3 = lq6Var2.I;
                    String str4 = lq6Var2.g;
                    TLRPC.Photo photo2 = lq6Var2.e;
                    long j3 = zv1Var.l6;
                    s67 s67Var5 = zv1Var.F5;
                    s67 s67Var6 = zv1Var.m4;
                    ov1 ov1Var2 = zv1Var.D5;
                    ArrayList arrayList2 = lq6Var2.n;
                    int i4 = lq6Var2.x;
                    s67 s67Var7 = zv1Var.H5;
                    boolean z6 = lq6Var2.M;
                    CharSequence charSequence2 = lq6Var2.a;
                    jaa.a0(i4, i2, j3, lq6Var2.y, l.longValue(), zv1Var.k7(), accountInstance2, ov1Var2, s67Var5, s67Var6, s67Var7, zv1Var.y5, zv1Var.X6(), qhcVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (lq6Var2.h != null) {
                    jaa.Y(zv1Var.getAccountInstance(), lq6Var2.h, lq6Var2.c, null, zv1Var.l6, zv1Var.F5, zv1Var.m4, zv1Var.D5, lq6Var2.n, lq6Var2.r, null, lq6Var2.x, zv1Var.H5, qhcVar2, z3, i2, z4, lq6Var2.a, zv1Var.X6(), lq6Var2.y, l.longValue(), zv1Var.k7(), zv1Var.y5);
                } else if (lq6Var2.I != null) {
                    jaa.Y(zv1Var.getAccountInstance(), lq6Var2.I, lq6Var2.c, null, zv1Var.l6, zv1Var.F5, zv1Var.m4, zv1Var.D5, lq6Var2.n, lq6Var2.r, null, lq6Var2.x, zv1Var.H5, qhcVar2, z3, i2, z4, lq6Var2.a, zv1Var.X6(), lq6Var2.y, l.longValue(), zv1Var.k7(), zv1Var.y5);
                }
                zv1Var.E4();
            }
        }, j);
    }

    public final void G4() {
        long j;
        ge2 ge2Var = this.na;
        if (ge2Var != null) {
            if (this.x4) {
                if (ge2Var.I != null) {
                    if (getParentLayout() != null) {
                        fe0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.r4, this.l6, this.Ta, this.Sa);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.na.I;
                    long j2 = this.l6;
                    int i = this.Sa;
                    int i2 = this.Ta;
                    if (getParentLayout() != null) {
                        fe0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.na.a);
                    bundle.putInt("dialog_filter_id", this.na.b);
                    bundle.putBoolean("pulled", true);
                    zv1 h = up4.h(this, -this.l6, this.na.I, 0, bundle);
                    h.pa = true;
                    Kd = true;
                    presentFragment(h, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = ge2Var.H;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                B4();
                ge2 ge2Var2 = this.na;
                TLRPC.Chat chat3 = ge2Var2.H;
                long j4 = ge2Var2.a0;
                int i3 = ge2Var2.a;
                int i4 = ge2Var2.b;
                if (getParentLayout() != null) {
                    fe0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
                }
                Bundle bundle2 = new Bundle();
                TLRPC.Chat chat4 = this.na.H;
                if (chat4 != null) {
                    j3 = chat4.id;
                }
                bundle2.putLong("chat_id", j3);
                bundle2.putInt("dialog_folder_id", this.na.a);
                bundle2.putInt("dialog_filter_id", this.na.b);
                bundle2.putBoolean("pulled", true);
                ye7.t1(this.currentAccount).X3.edit().remove("diditem" + this.na.a0).apply();
                zv1 zv1Var = new zv1(bundle2);
                ArrayList arrayList = this.Rb;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.Rb;
                    zv1Var.Rb = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                zv1Var.pa = true;
                Kd = true;
                presentFragment(zv1Var, true);
            }
        }
    }

    public final void G5() {
        if (this.b1 != null) {
            this.b1.setPadding(hm.L(7.0f) + ((int) ((1.0f - U6()) * (1.0f - this.xd.e) * o7())), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
        }
    }

    public final void G6() {
        CharSequence charSequence;
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            charSequence = ns1Var.getFieldText();
        } else {
            charSequence = null;
        }
        F6(charSequence, null);
    }

    public final void G7(boolean z) {
        if (this.n3.getTag() != null && !this.t3) {
            if (!this.z3 || this.u3) {
                this.n3.setTag(null);
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x3, 0.0f);
                    this.w3 = ofFloat;
                    ofFloat.setDuration(150L);
                    this.w3.addUpdateListener(new qm1(this, (byte) 0));
                    this.w3.addListener(new zq1(this, (byte) 7));
                    this.w3.setStartDelay(this.p3);
                    this.w3.start();
                } else {
                    ValueAnimator valueAnimator = this.w3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.w3 = null;
                    }
                    this.x3 = 0.0f;
                    Uc();
                }
                this.p3 = (short) 500;
            }
        }
    }

    public final void G8() {
        if (ye7.t1(this.currentAccount).q2(this.l6, c(), null)) {
            zd(true);
            hm.d3(new zp1(this, (byte) 4), 150L);
            this.j0.U(null, null);
            if (getParentActivity() != null) {
                d41.z(this, 4, 0, this.Ca).j();
                return;
            }
            return;
        }
        View view = this.t1.j;
        if (view instanceof a8) {
            ((a8) view).b();
        }
    }

    public final void G9(TLRPC.TL_game tL_game, s67 s67Var, String str, long j) {
        pc(tL_game, s67Var, str, false, j);
        SharedPreferences.Editor edit = ye7.t1(this.currentAccount).X3.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Ga(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = jaa.q(1, str);
            PhotoViewer.r0().T1(null, this, this.Ca);
            ArrayList arrayList = new ArrayList();
            lq6 lq6Var = new lq6(0, str, 0, true, 0, 0);
            lq6Var.a = charSequence;
            arrayList.add(lq6Var);
            if (PhotoViewer.r0().V0()) {
                PhotoViewer.r0().z(false, false);
            }
            PhotoViewer.r0().o1(arrayList, 0, 0, false, new ut1(this, q, arrayList), this);
            return;
        }
        F6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.l6;
        s67 s67Var = this.F5;
        s67 s67Var2 = this.m4;
        jaa.a0(0, 0, j, 0L, 0L, k7(), accountInstance, this.D5, s67Var, s67Var2, this.H5, this.y5, X6(), null, null, str, null, null, null, null, true, false, false);
        E4();
    }

    public final void Gb(s67 s67Var, bd2 bd2Var, int i, boolean z) {
        boolean z2;
        n67 v7 = v7(s67Var);
        boolean z3 = false;
        if (v7 != null) {
            ArrayList arrayList = v7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.o6[i].indexOfKey(((s67) arrayList.get(i2)).e1()) < 0) {
                        break;
                    }
                    i2++;
                } else {
                    v7 = null;
                    break;
                }
            }
        }
        if (v7 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        bd2Var.setDrawSelectionBackground(z2);
        if (v7 == null) {
            z3 = true;
        }
        bd2Var.o3(true, z3, z);
    }

    public final void Gc(int i) {
        int i2;
        boolean z;
        if (!this.nb && (i2 = i - this.D0.K) >= 0) {
            ArrayList arrayList = this.M6;
            if (i2 < arrayList.size()) {
                s67 s67Var = (s67) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.o6;
                if (sparseArrayArr[0].get(s67Var.e1(), null) == null && sparseArrayArr[1].get(s67Var.e1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (s67) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (s67) sparseArrayArr[1].valueAt(i4));
                }
                u99 u99Var = this.A0;
                ?? obj = new Object();
                obj.d = this;
                obj.b = z;
                obj.c = sparseArray;
                if (!u99Var.c2) {
                    u99Var.l2 = new int[2];
                    u99Var.q1(u99Var, true);
                    u99Var.g2 = obj;
                    u99Var.c2 = true;
                    u99Var.f2 = i;
                    u99Var.e2 = i;
                }
            }
        }
    }

    public final void Gd(sfc sfcVar) {
        int i;
        int i2;
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            if (!this.R4 && this.b8 != null) {
                int childCount = wr1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i3);
                    if (childAt instanceof bd2) {
                        s67 messageObject = ((bd2) childAt).getMessageObject();
                        s67 s67Var = this.b8;
                        if (messageObject == s67Var) {
                            ArrayList arrayList = this.M6;
                            if (arrayList.indexOf(s67Var) >= 0) {
                                i = arrayList.indexOf(this.b8) + this.D0.K;
                                i2 = i7(childAt);
                            }
                        }
                    }
                    i3++;
                }
            }
            i = -1;
            i2 = 0;
            int childCount2 = this.A0.getChildCount();
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.A0.getChildAt(i4);
                if (childAt2 instanceof bd2) {
                    bd2 bd2Var = (bd2) childAt2;
                    s67 messageObject2 = bd2Var.getMessageObject();
                    if (((Boolean) sfcVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        bd2Var.z3(messageObject2, bd2Var.getCurrentMessagesGroup(), bd2Var.K2(), bd2Var.L2(), bd2Var.C2(), bd2Var.G2());
                        iu1 iu1Var = this.D0;
                        this.A0.getClass();
                        iu1Var.L(RecyclerView.S(bd2Var));
                    }
                }
            }
            if (i != -1) {
                this.C0.g1(i, i2);
            }
        }
    }

    public final void H4(boolean z, boolean z2) {
        long j;
        TLRPC.DraftMessage T;
        Long l;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j2;
        s67 s67Var;
        TLRPC.TL_forumTopic f;
        TLRPC.Message message2;
        s67 s67Var2;
        String str;
        int Y;
        TLRPC.SuggestedPost suggestedPost;
        long j3;
        int i;
        long j4;
        Paint.FontMetricsInt fontMetricsInt;
        hn hnVar;
        TLRPC.InputReplyTo inputReplyTo;
        long j5;
        TLRPC.Message message3;
        Pair pair;
        Long l2;
        TLRPC.DraftMessage draftMessage;
        if (this.a0 != null) {
            int i2 = this.g4;
            int i3 = 8;
            if (i2 == 0 || i2 == 8 || (i2 == 3 && getUserConfig().e() == f7())) {
                long j6 = 0;
                if (this.g4 == 8) {
                    if (de2.p0(this.e)) {
                        if (this.s4 == 0 && de2.A(this.currentAccount, this.e, 24)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                ov1 ov1Var = null;
                ov1 ov1Var2 = null;
                ov1Var = null;
                ov1Var = null;
                ov1Var = null;
                if (V7()) {
                    zj6 zj6Var = (zj6) getMediaDataController().u1.f(this.l6);
                    if (zj6Var != null && zj6Var.m() > 0) {
                        pair = new Pair(Long.valueOf(zj6Var.j(0)), zj6Var.n(0));
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        l2 = (Long) pair.first;
                        draftMessage = (TLRPC.DraftMessage) pair.second;
                    } else {
                        l2 = null;
                        draftMessage = null;
                    }
                    T = draftMessage;
                    l = l2;
                } else {
                    iu6 mediaDataController = getMediaDataController();
                    long j7 = this.l6;
                    if (this.g4 == 3) {
                        j = 0;
                    } else {
                        j = this.s4;
                    }
                    T = mediaDataController.T(j7, j);
                    l = null;
                }
                ns1 ns1Var = this.a0;
                if (T != null) {
                    richMessage = T.rich_message;
                } else {
                    richMessage = null;
                }
                ns1Var.setRichDraftPreview(richMessage);
                du6 U = iu6.d0(this.currentAccount).U(this.l6, c());
                if (T != null && (inputReplyTo = T.reply_to) != null && inputReplyTo.reply_to_msg_id != 0) {
                    iu6 mediaDataController2 = getMediaDataController();
                    long j8 = this.l6;
                    if (l != null) {
                        j5 = l.longValue();
                    } else {
                        j5 = this.s4;
                    }
                    zj6 zj6Var2 = (zj6) mediaDataController2.v1.f(j8);
                    if (zj6Var2 == null) {
                        message3 = null;
                    } else {
                        message3 = (TLRPC.Message) zj6Var2.f(j5);
                    }
                    message = message3;
                } else {
                    message = null;
                }
                if ((!z2 || T == null) && this.a0.getFieldText() != null && (this.g4 != 0 || getUserConfig().e() != a() || T == null || this.Wc >= T.date)) {
                    if (z && T == null) {
                        this.a0.setFieldText("");
                        this.a0.setEffectId(0L);
                        E7(true);
                    }
                } else if (U != null) {
                    this.a0.setVoiceDraft(U);
                } else if (T != null) {
                    this.Wc = T.date;
                    ns1 ns1Var2 = this.a0;
                    ns1Var2.M3 = null;
                    ns1Var2.N3 = !T.no_webpage;
                    boolean isEmpty = T.entities.isEmpty();
                    ?? r11 = T.message;
                    if (!isEmpty) {
                        r11 = SpannableStringBuilder.valueOf(r11);
                        Collections.sort(T.entities, iu6.g2);
                        int i4 = 0;
                        while (i4 < T.entities.size()) {
                            TLRPC.MessageEntity messageEntity = T.entities.get(i4);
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
                                            tpb tpbVar = new tpb(obj, 0);
                                            int i5 = messageEntity.offset;
                                            iu6.f(tpbVar, i5, messageEntity.length + i5, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                            ?? obj2 = new Object();
                                            obj2.a |= 2;
                                            tpb tpbVar2 = new tpb(obj2, 0);
                                            int i6 = messageEntity.offset;
                                            iu6.f(tpbVar2, i6, messageEntity.length + i6, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                            ?? obj3 = new Object();
                                            obj3.a |= i;
                                            tpb tpbVar3 = new tpb(obj3, 0);
                                            int i7 = messageEntity.offset;
                                            iu6.f(tpbVar3, i7, messageEntity.length + i7, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                            ?? obj4 = new Object();
                                            obj4.a |= 16;
                                            tpb tpbVar4 = new tpb(obj4, 0);
                                            int i8 = messageEntity.offset;
                                            iu6.f(tpbVar4, i8, messageEntity.length + i8, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                            kbc kbcVar = new kbc(messageEntity.url, null);
                                            int i9 = messageEntity.offset;
                                            r11.setSpan(kbcVar, i9, messageEntity.length + i9, 33);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                            ?? obj5 = new Object();
                                            obj5.a |= 256;
                                            tpb tpbVar5 = new tpb(obj5, 0);
                                            int i10 = messageEntity.offset;
                                            iu6.f(tpbVar5, i10, messageEntity.length + i10, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                                            int i11 = messageEntity.offset;
                                            g49.e(r11, i11, messageEntity.length + i11, messageEntity.collapsed);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                            try {
                                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                                            } catch (Exception e) {
                                                fd4.g(e, false);
                                                fontMetricsInt = null;
                                            }
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                            if (tL_messageEntityCustomEmoji.document != null) {
                                                hnVar = new hn(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                            } else {
                                                hnVar = new hn(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                            }
                                            int i12 = messageEntity.offset;
                                            r11.setSpan(hnVar, i12, messageEntity.length + i12, 33);
                                        }
                                    } else {
                                        ?? obj6 = new Object();
                                        obj6.a |= 4;
                                        tpb tpbVar6 = new tpb(obj6, 0);
                                        int i13 = messageEntity.offset;
                                        iu6.f(tpbVar6, i13, messageEntity.length + i13, r11, true);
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
                            lbc lbcVar = new lbc(String.valueOf(j4), 3, null);
                            int i14 = messageEntity.offset;
                            r11.setSpan(lbcVar, i14, messageEntity.length + i14, 33);
                            i4++;
                            i3 = i;
                            j6 = j3;
                        }
                    }
                    j2 = j6;
                    this.a0.S1(r11, true);
                    if (getArguments().getBoolean("hasUrl", false)) {
                        this.a0.setSelection(T.message.indexOf(10) + 1);
                        hm.d3(new zp1(this, (byte) 1), 700L);
                    }
                    this.a0.setEffectId(T.effect);
                    if (T != null && (suggestedPost = T.suggested_post) != null) {
                        e97 b = e97.b(suggestedPost);
                        this.y5 = b;
                        gc(b);
                    }
                    s67Var = this.F5;
                    if (s67Var != null || this.m4 == s67Var) {
                        if (message == null && ((s67Var2 = this.m4) == null || s67Var2.e1() != message.id)) {
                            s67 s67Var3 = new s67(this.currentAccount, message, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = s67Var3;
                            TLRPC.InputReplyTo inputReplyTo2 = T.reply_to;
                            if (inputReplyTo2 != null) {
                                int i15 = inputReplyTo2.flags;
                                if ((i15 & 4) != 0 || inputReplyTo2.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList = inputReplyTo2.quote_rich;
                                    int i16 = -1;
                                    if (arrayList != null) {
                                        int i17 = inputReplyTo2.quote_offset;
                                        if (!arrayList.isEmpty()) {
                                            s67.B0(s67Var3.k);
                                            ?? obj7 = new Object();
                                            obj7.a = s67Var3;
                                            obj7.b = -1;
                                            obj7.c = -1;
                                            obj7.d = -1;
                                            obj7.m = true;
                                            obj7.e(i17, arrayList);
                                            ov1Var2 = obj7;
                                        }
                                        this.D5 = ov1Var2;
                                    } else {
                                        String str2 = inputReplyTo2.quote_text;
                                        if ((i15 & 16) != 0) {
                                            i16 = inputReplyTo2.quote_offset;
                                        }
                                        TLRPC.Message message4 = s67Var3.k;
                                        if (message4 != null && (str = message4.message) != null && str2 != null && (Y = s67.Y(i16, str, str2)) >= 0) {
                                            s67.B0(s67Var3.k);
                                            ov1Var = new ov1(Y, str2.length() + Y, s67Var3);
                                        }
                                        this.D5 = ov1Var;
                                    }
                                }
                            }
                            h5(false);
                            ov1 ov1Var3 = this.D5;
                            s67 s67Var4 = this.F5;
                            if (ov1Var3 != null) {
                                fc(s67Var4, ov1Var3);
                            } else {
                                ec(s67Var4);
                            }
                            Qc(false);
                            return;
                        } else if (l == null && l.longValue() != j2 && this.e != null && (f = getMessagesController().h4.f(this.e.id, l.longValue())) != null && (message2 = f.topicStartMessage) != null) {
                            s67 s67Var5 = new s67(this.currentAccount, message2, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.F5 = s67Var5;
                            s67Var5.j1 = f;
                            ec(s67Var5);
                            Qc(false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                j2 = 0;
                if (T != null) {
                    e97 b2 = e97.b(suggestedPost);
                    this.y5 = b2;
                    gc(b2);
                }
                s67Var = this.F5;
                if (s67Var != null) {
                }
                if (message == null) {
                }
                if (l == null) {
                }
            }
        }
    }

    public final void H5() {
        float f = this.U9;
        zs1 zs1Var = this.D1;
        if (zs1Var != null) {
            zs1Var.setTranslationY(f);
            f += hm.L(35.0f) * this.D1.F;
        }
        ks1 ks1Var = this.E1;
        if (ks1Var != null) {
            ks1Var.setTranslationY(f);
        }
        float U6 = (U6() * hm.L(43.0f)) + f;
        m4c m4cVar = this.g2;
        i4c i4cVar = i4c.a;
        if (m4cVar != null) {
            m4cVar.setSideMenuBackgroundMarginTop((U6() * t7(hm.L(7.0f))) + U6);
            float u7 = u7(i4cVar);
            float a = eoe.a(this.xd.e);
            float U62 = U6();
            U6 += eoe.a(Math.min(owe.a(eoe.a(a), 0.0f, 1.0f), owe.a(eoe.a(U62), 0.0f, 1.0f))) * u7;
        }
        v02 v02Var = this.b1;
        if (v02Var != null) {
            v02Var.setTranslationY((U6 - hm.L(5.0f)) - (U6() * u7(i4cVar)));
        }
    }

    public final void H6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.r8 != null && !de2.r0(chat) && !this.e.creator) {
            TLRPC.ChatFull chatFull = this.r8;
            long j = chatFull.inviterId;
            if (j != 0) {
                this.r = j;
                return;
            }
            TLRPC.ChatParticipants chatParticipants = chatFull.participants;
            if (chatParticipants != null) {
                TLRPC.ChatParticipant chatParticipant = chatParticipants.self_participant;
                if (chatParticipant != null) {
                    this.r = chatParticipant.inviter_id;
                    return;
                }
                long e = getUserConfig().e();
                int size = this.r8.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant2 = this.r8.participants.participants.get(i);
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

    public final void H7(boolean z) {
        if (!z) {
            ei5 ei5Var = this.B2;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            ei5 ei5Var2 = this.v2;
            if (ei5Var2 != null) {
                ei5Var2.f(true);
            }
            ei5 ei5Var3 = this.x2;
            if (ei5Var3 != null) {
                ei5Var3.f(true);
            }
        }
        ei5 ei5Var4 = this.A2;
        if (ei5Var4 != null) {
            ei5Var4.f(true);
        }
        ei5 ei5Var5 = this.z2;
        if (ei5Var5 != null) {
            ei5Var5.f(true);
        }
        ei5 ei5Var6 = this.I2;
        if (ei5Var6 != null) {
            ei5Var6.f(true);
        }
        ei5 ei5Var7 = this.J2;
        if (ei5Var7 != null) {
            ei5Var7.f(true);
        }
        ei5 ei5Var8 = this.C2;
        if (ei5Var8 != null) {
            ei5Var8.f(true);
        }
        ei5 ei5Var9 = this.D2;
        if (ei5Var9 != null) {
            ei5Var9.f(true);
        }
        aqc aqcVar = this.K2;
        if (aqcVar != null) {
            aqcVar.f(true);
        }
        ei5 ei5Var10 = this.Y0;
        if (ei5Var10 != null) {
            ei5Var10.f(true);
        }
        ei5 ei5Var11 = this.a1;
        if (ei5Var11 != null) {
            ei5Var11.f(true);
        }
        ei5 ei5Var12 = this.Z0;
        if (ei5Var12 != null) {
            ei5Var12.f(true);
        }
    }

    public final void H8() {
        if (this.m3.getAlpha() != 0.0f && !this.actionBar.z() && !c8()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.m3.getCustomDate() * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            calendar.clear();
            calendar.set(i, i2, i3);
            m8((int) (calendar.getTime().getTime() / 1000));
        }
    }

    public final void H9(int i) {
        this.actionBar.getActionBarMenuOnItemClick().b(i);
    }

    public final void Ha() {
        this.g6 = true;
        this.fragmentBeginToShow = true;
        this.ta = null;
        this.m1.invalidate();
        this.m1.setSkipBackgroundDrawing(false);
        this.qa = false;
        this.fragmentView.setAlpha(1.0f);
        this.p1.setTranslationY(0.0f);
        this.p1.getAvatarImageView().setScaleX(1.0f);
        this.p1.getAvatarImageView().setScaleY(1.0f);
        this.p1.getAvatarImageView().setAlpha(1.0f);
    }

    public final void Hb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Ca != null && this.Aa == null) {
            fsb c = fsb.c(chatTheme);
            gg2 e = gg2.e(this.currentAccount);
            e.q(this.l6, fsb.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                j04 g = e.g(c);
                if (g == null) {
                    g = new j04(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                j04 j04Var = g;
                xv1 xv1Var = this.Ca;
                TLRPC.WallPaper wallPaper = xv1Var.g;
                if (this.h6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xv1Var.q(j04Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                em1 em1Var = new em1(this, (byte) 20);
                String str = c.b;
                if (c.b()) {
                    em1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    j04 j04Var2 = (j04) e.e.get(str);
                    if (j04Var2 != null) {
                        j04Var2.k();
                        em1Var.onComplete(j04Var2);
                    } else {
                        em1Var.onComplete(null);
                    }
                } else {
                    e.o(new eg2(c, em1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.l6);
            xv1 xv1Var2 = this.Ca;
            j04 j04Var3 = xv1Var2.f;
            if (this.h6 != 0) {
                z = true;
            } else {
                z = false;
            }
            xv1Var2.q(j04Var3, c2, z, null, false);
        }
    }

    public final void Hc() {
        hm.d0(this.A0, new sa((byte) 2, this, S7()));
    }

    public final void Hd(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Hd(boolean):void");
    }

    public final boolean I4() {
        if (!de2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!nec.w(user) || !user.bot_forum_sidebar) {
                if (!nec.w(this.f) && !de2.a(this.e)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void I5() {
        ArrayList arrayList;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i;
        s67 s67Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.N6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            zj6 zj6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= size) {
                    break;
                }
                s67 s67Var2 = (s67) sparseArray.valueAt(i3);
                if (s67Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(s67Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = s67Var2.C.k.fwd_from) != null && s67.B1(messageFwdHeader.saved_from_peer) == this.l6 && (i = s67Var2.C.k.fwd_from.channel_post) != 0 && (s67Var = (s67) this.G6[i2].get(i)) != null && (messageReplies = s67Var.k.replies) != null) {
                        messageReplies.replies++;
                        s67Var.k1 = true;
                        TLRPC.Message message = s67Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (s67.B1(s67Var.k.replies.recent_repliers.get(i4)) == s67.B1(peer)) {
                                s67Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        s67Var.k.replies.recent_repliers.add(i2, peer);
                        if (!s67Var2.N3()) {
                            s67Var.k.replies.max_id = s67Var2.e1();
                        }
                        nh7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int e1 = s67Var.e1();
                        TLRPC.MessageReplies messageReplies2 = s67Var.k.replies;
                        messagesStorage.a.c(new jf7(messagesStorage, e1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (s67Var.z2()) {
                            n67 n67Var = (n67) this.P6.f(s67Var.c1());
                            if (n67Var != null) {
                                ArrayList arrayList4 = n67Var.d;
                                if (zj6Var == null) {
                                    zj6Var = new zj6();
                                }
                                zj6Var.k(n67Var.a, n67Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((s67) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.D0 != null && (indexOf = arrayList.indexOf(s67Var)) >= 0) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(Integer.valueOf(indexOf + this.D0.K));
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
            if (this.D0 != null) {
                if (zj6Var != null) {
                    int m = zj6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        n67 n67Var2 = (n67) zj6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((s67) b10.g(1, n67Var2.d));
                        if (indexOf2 >= 0) {
                            iu1 iu1Var = this.D0;
                            if (!iu1Var.O) {
                                iu1Var.l(indexOf2 + iu1Var.K, n67Var2.d.size());
                            }
                        }
                    }
                }
                if (arrayList3 != null && !this.D0.O) {
                    int size5 = arrayList3.size();
                    for (int i8 = 0; i8 < size5; i8++) {
                        this.D0.g(((Integer) arrayList3.get(i8)).intValue());
                    }
                }
            }
        }
    }

    public final void I6(defpackage.s67 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.I6(s67, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void I7() {
        ValueAnimator valueAnimator = this.Sb;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dm1 dm1Var = this.o3;
        if (dm1Var != null && dm1Var.getTag() != null) {
            this.o3.setTag(null);
            dm1 dm1Var2 = this.o3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new mm1(this, dm1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, dm1Var2, (byte) 7));
            ofFloat.setDuration(150L);
            this.Sb = ofFloat;
            ofFloat.start();
        }
    }

    public final void I8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        jaa.B(this.currentAccount).t0(tL_document, str, this.l6, this.F5, this.m4, null, this.D5, null, z, i, 0, false, obj, X6(), 0L, k7(), this.y5);
    }

    public final void I9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.l6;
        xv1 xv1Var = this.Ca;
        int i4 = cb2.M;
        my0 my0Var = new my0(1, (wqb) xv1Var, (Context) parentActivity, false);
        my0Var.L(brb.h5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624078, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int L = hm.L(80.0f);
        int i5 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i5, xv1Var));
        wrb M = asb.M(i5);
        imageView.setBackground(K);
        asb.j(imageView, K, M, null, xv1Var);
        linearLayout.addView((View) imageView, dve.t(80, 80, 1, 0, 16, 0, 16));
        boolean N3 = ye7.t1(i3).N3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        int i6 = brb.j5;
        asb.X(textView, i6, xv1Var);
        textView.setTextSize(1, 20.0f);
        if (N3) {
            i = 2131746733;
        } else {
            i = 2131746734;
        }
        textView.setText(nd6.M0(i, null));
        linearLayout.addView(textView, dve.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        asb.X(textView2, i6, xv1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = nec.k(ye7.t1(i3).Y1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (N3) {
            i2 = 2131746731;
        } else {
            i2 = 2131746732;
        }
        mk9.r(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, dve.t(-1, -2, 1, 12, 9, 12, 19));
        if (!N3) {
            an8 an8Var = new an8(xv1Var, parentActivity, true);
            an8Var.setOnClickListener(new rh(my0Var, (byte) 4));
            an8Var.c(nd6.M0(2131746735, null), false, false);
            linearLayout.addView(an8Var, dve.t(-1, 48, 1, 0, 0, 0, 4));
        }
        my0Var.O = linearLayout;
        my0Var.show();
    }

    public final void Ia(long j, boolean z) {
        if (this.g2 != null && nec.w(this.f)) {
            this.g2.setAllTopicsHidden(true);
        }
        this.e6.put(j, 1);
        i6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 0, new lo1(this, j, z), new xo0(this, j, (byte) 2));
        this.D0.J(false);
    }

    public final void Ib(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Ib(viewGroup.getChildAt(i), z);
            }
        }
        if (view != this.A0 && view != this.m1) {
            view.setEnabled(z);
        }
    }

    public final void Ic(boolean z) {
        if (!getMessagesController().q2(this.l6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.l6, c(), true);
                return;
            }
            my0 C = jk.C(this.l6, c(), this.Ca, this);
            boolean Y7 = Y7();
            C.i0 = Y7;
            C.n = Y7;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.l6, c(), false);
        if (!z) {
            d41.z(this, 4, 0, this.Ca).j();
        }
    }

    @Override
    public final void J(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        tb(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final int J4(int i) {
        s67 messageObject;
        int i2;
        int height = this.A0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View W0 = this.A0.W0(i);
            if (W0 == null) {
                break;
            }
            if (W0 instanceof bd2) {
                bd2 bd2Var = (bd2) W0;
                messageObject = bd2Var.getMessageObject();
                i2 = bd2Var.getAdditionalPaddingHeight();
            } else if (W0 instanceof dm1) {
                messageObject = ((dm1) W0).getMessageObject();
                i2 = 0;
            } else {
                continue;
                i++;
            }
            if (messageObject != null) {
                long c1 = messageObject.c1();
                boolean N3 = messageObject.N3();
                if (j != 0 && j != c1) {
                    break;
                }
                height = Math.min(height, W0.getTop());
                i3 = Math.max(i3, W0.getBottom() - i2);
                if (!N3) {
                    continue;
                } else if (c1 == 0) {
                    break;
                } else {
                    j = c1;
                }
            } else {
                continue;
            }
            i++;
        }
        return Math.max(0, i3 - height);
    }

    public final void J5(boolean z) {
        boolean z2;
        this.xb = 0;
        this.yb = Integer.MIN_VALUE;
        if (this.vb) {
            this.vb = false;
            this.wb = false;
            zr1 zr1Var = this.C0;
            if (zr1Var != null) {
                zr1Var.G = true;
            }
        }
        this.M6.clear();
        this.J6.clear();
        this.K6.clear();
        this.z6.clear();
        this.P6.b();
        this.y4 = false;
        iu1 iu1Var = this.D0;
        if (iu1Var != null) {
            if (iu1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tc(z2);
        }
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            wr1Var.setEmptyView(null);
        }
        for (int i = 0; i < 2; i++) {
            this.G6[i].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr = this.R6;
            int[] iArr2 = this.Q6;
            if (encryptedChat == null) {
                iArr2[i] = Integer.MAX_VALUE;
                iArr[i] = Integer.MIN_VALUE;
            } else {
                iArr2[i] = Integer.MIN_VALUE;
                iArr[i] = Integer.MAX_VALUE;
            }
            this.S6[i] = Integer.MIN_VALUE;
            this.T6[i] = 0;
            this.U6[i] = false;
            this.V6[i] = false;
            this.W6[i] = true;
        }
        if (z) {
            this.Y7 = true;
            this.Z6 = true;
            this.Y6 = true;
            this.a8 = false;
        }
        this.l5 = false;
        this.M7 = 0;
        this.L7 = false;
        this.c7 = 0;
        this.b8 = null;
        this.V7 = 0;
        this.W7 = false;
        this.S7 = false;
        iu1 iu1Var2 = this.D0;
        if (iu1Var2 != null && !iu1Var2.O) {
            iu1Var2.J(false);
        }
    }

    public final int J6() {
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        int i3;
        int i4;
        int i5;
        int L;
        int i6;
        int i7;
        float f;
        int i8;
        int i9;
        float min;
        TLRPC.PhotoSize photoSize;
        int i10;
        int i11;
        ArrayList arrayList3 = this.M6;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int indexOf = arrayList3.indexOf(this.b8);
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
            s67 s67Var = (s67) arrayList3.get(i12);
            Integer num = s67Var.a3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = s67Var.D;
                if (i16 == 0) {
                    int W5 = s67Var.W5();
                    if ((s67.n1(s67Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (s67.n1(s67Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = hm.L(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = W5 + i11;
                    if (s67Var.d4()) {
                        i10 = hm.L(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = hm.Y0(z);
                    } else if (i16 == 2) {
                        i10 = hm.L(72.0f);
                    } else if (i16 == 12) {
                        i10 = hm.L(71.0f);
                    } else if (i16 == 9) {
                        i10 = hm.L(100.0f);
                    } else if (i16 == 4) {
                        i10 = hm.L(114.0f);
                    } else if (i16 == 14) {
                        i10 = hm.L(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = hm.L(234.0f);
                                } else if (i16 == 5) {
                                    i10 = hm.u;
                                } else if (i16 == 19) {
                                    i6 = hm.L(30.0f) + s67Var.W5();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (hm.O1()) {
                                        min = hm.P0() * 0.7f;
                                    } else {
                                        Point point = hm.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int L2 = hm.L(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > hm.Y0(z2)) {
                                        i17 = hm.Y0(z2);
                                    }
                                    if (L2 > hm.Y0(z2)) {
                                        L2 = hm.Y0(z2);
                                    }
                                    ArrayList arrayList8 = s67Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) s67Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = hm.L(100.0f);
                                        }
                                        if (i18 <= L2) {
                                            if (i18 < hm.L(120.0f)) {
                                                L2 = hm.L(120.0f);
                                            } else {
                                                L2 = i18;
                                            }
                                        }
                                    }
                                    i6 = hm.L(14.0f) + L2;
                                } else {
                                    i4 = i13;
                                    Point point2 = hm.q;
                                    float f2 = point2.y * 0.4f;
                                    if (hm.O1()) {
                                        i7 = hm.P0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document F0 = s67Var.F0();
                                    if (F0 != null) {
                                        int size = F0.attributes.size();
                                        f = f3;
                                        int i19 = 0;
                                        while (true) {
                                            i5 = i14;
                                            if (i19 >= size) {
                                                break;
                                            }
                                            TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i19);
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
                                        i9 = hm.L(100.0f) + i8;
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
                                    i6 = hm.L(14.0f) + i8;
                                    s67Var.a3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                L = hm.L(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            L = hm.L(30.0f);
                        }
                        i6 = L;
                        s67Var.a3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                s67Var.a3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (s67Var.q4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (s67Var.A2()) {
                if (!hashSet.contains(Long.valueOf(s67Var.c1()))) {
                    hashSet.add(Long.valueOf(s67Var.c1()));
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
            s67 s67Var2 = (s67) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (s67Var2.A2()) {
                if (!hashSet.contains(Long.valueOf(s67Var2.c1()))) {
                    hashSet.add(Long.valueOf(s67Var2.c1()));
                }
                if (s67Var2.q4() && !s67Var2.A2() && s67Var2 != this.b8) {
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
                        if (Math.abs(i24 - indexOf) > this.Bc + 1 && Math.abs(i25 - i3) > this.Bc + 1 && Math.abs(i26 - (i15 + i30)) > hm.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Bc + 1 && Math.abs(i28 - i3) > this.Bc + 1 && Math.abs(i27 - i15) > hm.q.y)) {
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
            if (s67Var2.q4()) {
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
            s67 s67Var3 = (s67) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!s67Var3.A2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(s67Var3.c1()))) {
                hashSet.add(Long.valueOf(s67Var3.c1()));
                i32++;
            }
            if (!s67Var3.q4() && !s67Var3.A2() && s67Var3 != this.b8) {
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
                    if (Math.abs(i39 - i34) >= this.Bc + 1 && Math.abs(i40 - i32) >= this.Bc + 1 && Math.abs(i41 - (intValue3 + i33)) > hm.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Bc + 1 && Math.abs(i38 - i32) >= this.Bc + 1 && Math.abs(i37 - i33) > hm.q.y)) {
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

    public final boolean J7(boolean z) {
        mt1 mt1Var;
        mt1 mt1Var2 = this.M2;
        if (mt1Var2 == null || mt1Var2.getTag() != null) {
            return false;
        }
        v02 v02Var = this.b1;
        if (v02Var != null && (mt1Var = this.M2) != null) {
            v02Var.j(mt1Var, false, z);
        }
        int i = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = this.W2;
            if (i < animatorSetArr.length) {
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[i] = null;
                }
                i++;
            } else {
                this.P2 = false;
                this.M2.setTag(1);
                return true;
            }
        }
    }

    public final void J8(int i, View view) {
        hn hnVar;
        TLRPC.User user;
        char c;
        qs1 qs1Var;
        qs1 qs1Var2;
        if (i != 0) {
            p37 adapter = this.X1.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.X1.getAdapter().J(i2);
            int i3 = this.X1.getAdapter().Y;
            int i4 = this.X1.getAdapter().Z;
            if (this.X1.getAdapter().G != null && i2 == 1) {
                this.a0.A1(i3, i4, this.X1.getAdapter().G + "@" + de2.K(this.e, false) + " ", false);
            } else if (this.X1.getAdapter().G != null && i2 == 0) {
                this.a0.A1(i3, i4, b10.k(new StringBuilder(), this.X1.getAdapter().G, " "), false);
            } else if (J instanceof p39) {
                if (!getUserConfig().p()) {
                    showDialog(new jn8(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                p39 p39Var = (p39) J;
                jk.X(this.currentAccount, this.l6, Math.max(1, p39Var.a()), new y0(this, p39Var, (byte) 18));
            } else {
                o67 o67Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.g4 != 0 || !q5(view)) {
                        if (view instanceof q5b) {
                            o67Var = ((q5b) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        jk.X(this.currentAccount, a(), 1, new hv0(this, tL_document, s67.U(tL_document), this.X1.getAdapter().L(i2), o67Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.C3 && (qs1Var2 = this.g3) != null && qs1Var2.getVisibility() == 0) {
                        vb(chat, null);
                        return;
                    }
                    String K = de2.K(chat, false);
                    if (K != null) {
                        this.a0.A1(i3, i4, te4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.C3 && (qs1Var = this.g3) != null && qs1Var.getVisibility() == 0) {
                        vb(null, user2);
                    } else if (nec.p(user2) != null) {
                        this.a0.A1(i3, i4, "@" + nec.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(te4.o(nec.k(user2, false), " "));
                        spannableString.setSpan(new lbc(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.a0.A1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof m37) {
                    if (this.X1.getAdapter().K != null && this.g4 != 1) {
                        m37 m37Var = (m37) J;
                        haa b = haa.b(m37Var.a, this.l6, this.F5, this.m4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = X6();
                        b.X = m37Var.b;
                        b.R = k7();
                        b.T = this.y5;
                        getSendMessagesHelper().q0(b);
                        this.a0.setFieldText("");
                        E7(false);
                    }
                } else if (J instanceof String) {
                    if (this.X1.getAdapter().K != null) {
                        if (this.g4 == 1) {
                            jk.J(getParentActivity(), this.l6, new h11(this, (String) J, (byte) 12), this.Ca);
                            return;
                        } else if (!q5(view)) {
                            jk.X(this.currentAccount, this.l6, 1, new y0(this, (String) J, (byte) 19));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.a0.A1(i3, i4, J + " ", false);
                } else if (J instanceof TLRPC.BotInlineResult) {
                    if (this.a0.getFieldText() != null) {
                        if (this.g4 == 1 || !q5(view)) {
                            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                            if (this.h != null) {
                                if ((botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageMediaAuto) && "game".equals(botInlineResult.type)) {
                                    c = 1;
                                } else if (botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageMediaInvoice) {
                                    c = 2;
                                } else {
                                    c = 0;
                                }
                                if (c != 0) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
                                    String M0 = nd6.M0(2131745292, null);
                                    ie ieVar = alertDialog$Builder.a;
                                    ieVar.S = M0;
                                    if (c == 1) {
                                        ieVar.U = nd6.M0(2131750404, null);
                                    } else {
                                        ieVar.U = nd6.M0(2131748825, null);
                                    }
                                    alertDialog$Builder.g(nd6.M0(2131747526, null), null);
                                    showDialog(ieVar);
                                    return;
                                }
                            }
                            if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                                ArrayList arrayList = new ArrayList(this.X1.getAdapter().S);
                                this.gb = arrayList;
                                PhotoViewer.r0().T1(null, this, this.Ca);
                                PhotoViewer.r0().o1(arrayList, this.X1.getAdapter().M(i2), 3, false, this.hb, this);
                                return;
                            }
                            jk.X(this.currentAccount, a(), 1, new y0(this, botInlineResult, (byte) 20));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    vj1 vj1Var = new vj1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 8);
                    if (this.Vb) {
                        vj1Var.run();
                    } else {
                        m0d.a(getParentActivity(), new y0(this, vj1Var, (byte) 24), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    fs1 fs1Var = this.X1;
                    if (fs1Var != null && (user = fs1Var.getAdapter().x0) != null) {
                        this.a0.setFieldText("");
                        long j = this.l6;
                        if (j == user.id) {
                            this.x8 = j;
                            getMessagesController().N4(tL_inlineBotSwitchPM.start_param, this.f);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        bundle.putString("inline_query", tL_inlineBotSwitchPM.start_param);
                        bundle.putLong("inline_return", this.l6);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new zv1(bundle));
                        }
                    }
                } else if (J instanceof eu6) {
                    String str = ((eu6) J).a;
                    ns1 ns1Var = this.a0;
                    ns1Var.a0();
                    ns1Var.V0.d(str);
                    if (str != null && str.startsWith("animated_")) {
                        try {
                            try {
                                fontMetricsInt = this.a0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                fd4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = wm.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(s67.U(e2));
                            if (e2 != null) {
                                hnVar = new hn(e2, fontMetricsInt);
                            } else {
                                hnVar = new hn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(hnVar, 0, spannableString2.length(), 33);
                            this.a0.A1(i3, i4, spannableString2, false);
                        } catch (Exception unused) {
                            this.a0.A1(i3, i4, str, true);
                        }
                    } else {
                        this.a0.A1(i3, i4, str, true);
                    }
                    this.X1.o(false);
                }
            }
        }
    }

    public final void J9(long j) {
        if (e0b.v(this.currentAccount, false).m().amount < j) {
            new x1b(getParentActivity(), getResourceProvider(), j, 13, fh3.s(a()), new go1(this, (byte) 0), a()).show();
        } else {
            new y1b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ja() {
        if (this.V4.size() != 1 || this.n4 == null || ((Integer) this.V4.get(0)).intValue() != this.n4.e1()) {
            return false;
        }
        return true;
    }

    public final void Jb(boolean z) {
        Kb(z, false, true);
    }

    public final void Jc(p7 p7Var, boolean z) {
        Set set;
        if (p7Var != null) {
            if (z) {
                set = this.V0;
            } else {
                set = this.U0;
            }
            set.add(p7Var);
        }
    }

    @Override
    public final boolean K() {
        return this.A8;
    }

    public final float K4(boolean z) {
        float f;
        float f2;
        float f3;
        ns1 ns1Var = this.a0;
        float f4 = 0.0f;
        if (ns1Var != null) {
            if (z) {
                f = ns1Var.X7;
            } else {
                f = ns1Var.W7;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, hm.L(44.0f));
        float L = hm.L(44.0f);
        fn0 fn0Var = this.vd;
        hof hofVar = this.Ad;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(hofVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(hofVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (fn0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) hofVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = fn0Var.e;
            f3 = f5;
        }
        if (!this.nb && !isInPreviewMode()) {
            return hm.R1(Math.max(hm.R1(L, max, f3) * f2, hm.L(44.0f)), -hm.L(7.0f), f4);
        }
        return hm.R1(L, max, f3) * f2;
    }

    public final void K5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.R6;
        if (z) {
            if (f21.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.Z6);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                b10.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i = dialog.top_message;
            int i2 = iArr[0];
            if (i > i2) {
                this.V7 = Math.max(i2 + 1, dialog.read_inbox_max_id);
            }
            this.W6[0] = false;
            this.X6 = false;
            iu1 iu1Var = this.D0;
            if (iu1Var != null && iu1Var.G < 0) {
                iu1Var.i(0);
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i3 = dialog2.unread_count;
            this.B6 = i3;
            this.D6 = dialog2.unread_mentions_count;
            if (this.C6 != i3) {
                u02 u02Var = this.y1;
                if (u02Var != null) {
                    u02Var.c(1, i3, this.f6);
                }
                this.C6 = this.B6;
                ed();
            }
            int i4 = this.D6;
            int i5 = tL_updates_channelDifferenceTooLong.dialog.unread_mentions_count;
            if (i4 != i5) {
                this.D6 = i5;
                if (i5 <= 0) {
                    this.D6 = 0;
                    this.E6 = true;
                    nc(false);
                } else {
                    u02 u02Var2 = this.y1;
                    if (u02Var2 != null) {
                        u02Var2.c(2, i5, true);
                    }
                    nc(true);
                }
            }
            m5(false);
            return;
        }
        this.M6.clear();
        this.z6.clear();
        this.J6.clear();
        this.K6.clear();
        this.P6.b();
        this.y4 = false;
        for (int i6 = 1; i6 >= 0; i6--) {
            this.G6[i6].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr2 = this.Q6;
            if (encryptedChat == null) {
                iArr2[i6] = Integer.MAX_VALUE;
                iArr[i6] = Integer.MIN_VALUE;
            } else {
                iArr2[i6] = Integer.MIN_VALUE;
                iArr[i6] = Integer.MAX_VALUE;
            }
            this.S6[i6] = Integer.MIN_VALUE;
            this.T6[i6] = 0;
            this.o6[i6].clear();
            this.p6[i6].clear();
            this.q6[i6].clear();
        }
        C7();
        hd(0, true);
        if (this.D8 != null) {
            this.D8 = null;
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.M1(null, true, false);
            }
        }
        if (this.R != null) {
            tc(false);
            U5(false);
            this.A0.setEmptyView(this.f1);
        }
        iu1 iu1Var2 = this.D0;
        if (iu1Var2 != null) {
            iu1Var2.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.w8 == null) {
            this.w8 = "";
            Qc(false);
        }
    }

    public final void K7() {
        gt1 gt1Var = this.Nb;
        if (gt1Var == null) {
            return;
        }
        this.Nb = null;
        gt1Var.b();
        if (gt1Var.getReactionsWindow() != null && gt1Var.getReactionsWindow().a != null) {
            gt1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        gt1Var.animate().alpha(0.01f).translationY(-hm.L(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new vj1(this, gt1Var, (byte) 20)).setDuration(180L).start();
    }

    public final void K8(int i) {
        if (this.g4 == 7) {
            Object E = this.b4.E(i);
            if (i == 0) {
                this.b4.getClass();
            }
            if (E instanceof s67) {
                va((s67) E);
            }
        } else if (this.F3 != null) {
            if (i >= 0 && i < getMediaDataController().Z0.size()) {
                s67 s67Var = (s67) getMediaDataController().Z0.get(i);
                this.G3 = false;
                Kb(false, true, false);
                iu6 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.Z0.size()) {
                        mediaDataController.f1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                od(getMediaDataController().e0(), getMediaDataController().f1, getMediaDataController().k0());
                hm.c3(new fn1(this, s67Var, (byte) 1));
            }
        } else {
            iu6 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.Z0;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.f1 = i;
                s67 s67Var2 = (s67) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(op7.H0, Integer.valueOf(i2), Integer.valueOf(s67Var2.e1()), Integer.valueOf(mediaDataController2.e0()), Long.valueOf(s67.B0(s67Var2.k)), Integer.valueOf(mediaDataController2.f1), Integer.valueOf(mediaDataController2.k0()), Boolean.TRUE);
            }
            oc(false);
        }
    }

    public final void K9(long j) {
        if (e0b.v(this.currentAccount, false).m().amount < j) {
            new x1b(getParentActivity(), getResourceProvider(), j, 13, fh3.s(a()), new go1(this, (byte) 0), a()).show();
        } else {
            new y1b(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Ka() {
        bd2 bd2Var;
        this.vd.a(false, true);
        jj8 jj8Var = this.Bd;
        if (jj8Var != null && (bd2Var = jj8Var.n) != null && bd2Var.getDelegate() != null) {
            jj8Var.n.getDelegate().l1(jj8Var.n, false);
        }
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            ns1Var.I1(true, true, false);
            this.a0.E7 = null;
        }
    }

    public final void Kb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Kb(boolean, boolean, boolean):void");
    }

    public final void Kc(s67 s67Var) {
        if (s67Var == null) {
            return;
        }
        v31 v31Var = this.P3;
        if (v31Var != null) {
            v31Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.v5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(s67Var.e1()));
        int i = this.e5;
        getNotificationCenter().k(op7.t0, Long.valueOf(this.l6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.e5 - 1), Boolean.valueOf(this.g5));
        this.P3 = d41.B(this, false, new er6(this, arrayList2, arrayList, i, (byte) 11), new fn1(this, s67Var, (byte) 2), this.Ca).j();
    }

    public final boolean L4(s67 s67Var) {
        if (!a8()) {
            TLRPC.Message message = s67Var.k;
            if ((message == null || !message.noforwards) && !s67Var.f4() && !s67Var.R4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void L5(boolean z) {
        for (int i = 1; i >= 0; i--) {
            this.o6[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        C7();
        hd(0, true);
        Hd(z);
        ud();
    }

    public final jg0 L6(int i, boolean z) {
        s67 messageObject;
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            int childCount = wr1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.A0.getChildAt(i2);
                if (childAt instanceof bd2) {
                    messageObject = ((bd2) childAt).getMessageObject();
                } else if (childAt instanceof dm1) {
                    messageObject = ((dm1) childAt).getMessageObject();
                } else {
                    continue;
                }
                if (messageObject != null && messageObject.e1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.Q9 - this.S9) - hm.L(4.0f) || childAt.getY() > this.A0.getMeasuredHeight() - this.Za) {
                            return null;
                        }
                    }
                    return (jg0) childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final void L7() {
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.d(0, true);
        }
        v31 v31Var = this.P3;
        if (v31Var != null) {
            v31Var.c(0L, false);
        }
        lt1 lt1Var = this.O3;
        if (lt1Var != null) {
            lt1Var.d(0, true);
        }
    }

    public final void L8(boolean[] zArr, Context context) {
        s67 s67Var;
        s67 s67Var2 = this.F5;
        if (s67Var2 == null || !s67.c3(s67Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.ec;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.l6;
                e97 e97Var = this.y5;
                if (e97Var == null) {
                    e97Var = e97.a();
                }
                new d97(context, i, j, e97Var, this, getResourceProvider(), 0, new gm1(this, (byte) 8)).show();
            } else if (b == 1 && (s67Var = this.H5) != null) {
                if (s67Var.o5() && !z) {
                    e97 e97Var2 = this.y5;
                    if (e97Var2 == null) {
                        e97Var2 = e97.a();
                    }
                    xc(e97Var2);
                } else if (this.H5.t() && this.G5 == 0) {
                    if (this.Y1 == null) {
                        S5();
                    }
                    this.Y1.s1(-1, this.H5);
                    na();
                } else {
                    J(this.H5.e1(), 0, 0, 0, true, true);
                }
            } else if (this.x5 != null) {
                if (b == 2) {
                    if (!fh3.B(this.l6) && !this.x5.u && this.g4 != 5) {
                        boolean z2 = rha.a;
                        SharedPreferences.Editor edit = ye7.f1().edit();
                        rha.P = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        sa(0);
                        return;
                    }
                    s67 s67Var3 = this.F5;
                    if (s67Var3 != null) {
                        J(s67Var3.e1(), 0, 0, 0, true, true);
                    }
                } else if (b == 3) {
                    boolean z3 = rha.a;
                    SharedPreferences.Editor edit2 = ye7.f1().edit();
                    rha.O = true;
                    edit2.putBoolean("forwardingOptionsHintShown", true);
                    edit2.apply();
                    sa(1);
                } else if (b == 4) {
                    sa(2);
                }
            }
        }
    }

    public final void L9(String str) {
        Uri parse = Uri.parse(str);
        id5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void La(bd2 bd2Var) {
        jj8 jj8Var;
        if (this.vd.f && (jj8Var = this.Bd) != null && jj8Var.n == bd2Var) {
            Editable text = jj8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().m4.T.f()) {
                jaa B = jaa.B(this.currentAccount);
                s67 messageObject = bd2Var.getMessageObject();
                lj8 attachedMedia = this.Bd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia m1 = s67.m1(messageObject);
                    if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                        long B0 = s67.B0(messageObject.k);
                        messageObject.e1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) m1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Y(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof pj8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((pj8) attachedMedia).c);
                            jaa.W(B.getAccountInstance(), arrayList, B0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof vj8) {
                            vj8 vj8Var = (vj8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) vj8Var.b, null, null, null, false, false, vj8Var.c);
                        } else if (attachedMedia instanceof sj8) {
                            tL_inputPollAnswer.input_media = cwb.h(((sj8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof qj8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((qj8) attachedMedia).b;
                            tL_inputMediaWebPage.optional = true;
                            tL_inputPollAnswer.input_media = tL_inputMediaWebPage;
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else {
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        }
                    }
                }
                Ka();
                return;
            }
            hm.z3(this.Bd.a);
        }
    }

    public final void Lb(int i, int i2, String str) {
        this.d8 = i;
        this.f8 = true;
        this.g8 = 0L;
        this.h8 = str;
        this.k8 = i2;
        this.e8 = true;
    }

    public final void Lc() {
        boolean c8 = c8();
        SparseArray[] sparseArrayArr = this.o6;
        if (!c8) {
            if (this.actionBar.z() && this.q1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.q1.c(nd6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        ss1 ss1Var = this.E0;
        if (size == 0) {
            ss1Var.setText(nd6.M0(2131745908, null));
            this.E0.setAlpha(0.5f);
            this.E0.setEnabled(false);
            return;
        }
        ss1Var.setText(nd6.a0(null, null, 2131745909, nd6.G(size, "messages", new Object[0])));
        this.E0.setAlpha(1.0f);
        this.E0.setEnabled(true);
    }

    @Override
    public final long M() {
        return this.d7;
    }

    public final boolean M4() {
        if (!b8() && !getMessagesController().C2(a())) {
            if ((!getMessagesController().w2(a()) || this.x4) && getMessagesController().N1(a()) <= 0 && this.h == null) {
                rs1 rs1Var = this.d1;
                if (rs1Var == null || rs1Var.getVisibility() != 0) {
                    if (!k8() || this.x4) {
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

    public final void M5(boolean z) {
        this.i9 = z;
        m8 m8Var = this.h9;
        if (m8Var != null) {
            m8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.Zc;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.Zc.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.Zc = ofFloat;
            ofFloat.addUpdateListener(new qm1(this, (byte) 4));
            this.Zc.setDuration(150L);
            this.Zc.start();
        }
    }

    public final dm1 M6(TL_wallet.walletTransaction wallettransaction) {
        if (this.A0 != null && this.D0 != null) {
            for (int i = 0; i < this.A0.getChildCount(); i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof dm1) {
                    dm1 dm1Var = (dm1) childAt;
                    if (c.Q(dm1Var.getMessageObject(), wallettransaction)) {
                        return dm1Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.Q((s67) arrayList.get(i2), wallettransaction)) {
                    this.A0.E0();
                    this.C0.g1(this.D0.K + i2, 0);
                    return null;
                } else {
                    i2++;
                }
            }
        }
        return null;
    }

    public final void M7() {
        boolean z;
        od(0, 0, -1);
        getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
        if (TextUtils.isEmpty(this.I3) && this.F3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.H3 = z;
        this.r0 = z;
        Qc(false);
        rd();
    }

    public final void M8() {
        s67 s67Var;
        s67 s67Var2;
        u67 u67Var;
        ArrayList arrayList;
        String a0;
        this.y5 = null;
        byte b = this.ec;
        if (b == 2) {
            this.D5 = null;
            this.F5 = null;
            w67 w67Var = this.x5;
            if (w67Var != null) {
                w67Var.f(null, null, this.l6, null);
            }
            D6();
        } else if (b == 3) {
            w67 w67Var2 = this.x5;
            if (w67Var2 != null && !w67Var2.c() && (u67Var = this.x5.b) != null && (arrayList = u67Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    s67 s67Var3 = (s67) this.x5.b.e.get(i);
                    if (j == 0) {
                        j2 = s67.B0(s67Var3.k);
                        j = s67Var3.Z0();
                    } else if (j != s67Var3.Z0()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
                ie ieVar = alertDialog$Builder.a;
                ieVar.J0 = true;
                if (j2 > 0) {
                    TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j2));
                    if (Y1 != null) {
                        a0 = nd6.a0("CancelForwardPrivate", null, 2131752532, nd6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), rw2.m(0, Y1.first_name, Y1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j2));
                    if (N0 != null) {
                        a0 = nd6.a0("CancelForwardChat", null, 2131752533, nd6.G(this.x5.b.e.size(), "MessagesBold", new Object[0]), N0.title);
                    } else {
                        return;
                    }
                }
                ieVar.U = hm.S2(a0);
                ieVar.S = nd6.G(this.x5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(nd6.M0(2131752531, null), new em1(this, (byte) 2));
                alertDialog$Builder.g(nd6.M0(2131745039, null), new em1(this, (byte) 3));
                showDialog(ieVar);
                TextView textView = (TextView) ieVar.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.Y5 = null;
            w67 w67Var3 = this.x5;
            if (w67Var3 != null) {
                int i2 = this.currentAccount;
                s67 s67Var4 = this.F5;
                if (s67Var4 == this.m4) {
                    s67Var2 = null;
                } else {
                    s67Var2 = s67Var4;
                }
                w67Var3.e(i2, null, null, s67Var2, this.D5, this.H5);
            }
            ns1 ns1Var = this.a0;
            ns1Var.M3 = null;
            ns1Var.N3 = false;
            B6();
            D6();
        } else {
            if (de2.c0(this.e) && !this.x4 && (s67Var = this.F5) != null) {
                long b2 = s67.b2(this.currentAccount, s67Var.k, true, false);
                if (b2 != 0) {
                    getMediaDataController().F(this.l6, b2, false);
                }
            }
            bc(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void M9(bw5 bw5Var) {
        if (this.Ec == null) {
            return;
        }
        bw5Var.u();
        Z9(this.Ec, false, true);
        m11.t(getParentActivity(), Uri.parse(this.Ec.T0), true, false, false, null, null, false, ye7.t1(this.currentAccount).m4.I2.f, false, false);
    }

    public final void Ma(bd2 bd2Var) {
        ij8 ij8Var;
        int i;
        if (this.a0 != null) {
            fn0 fn0Var = this.vd;
            if (!fn0Var.f && bd2Var.getMessageObject() != null) {
                nu1 nu1Var = this.m1;
                RectF rectF = hm.P;
                amc.c(bd2Var, nu1Var, rectF);
                Rect rect = hm.Q;
                hd2 hd2Var = bd2Var.x2;
                if (hd2Var != null && (ij8Var = hd2Var.l) != null && hd2Var.s) {
                    rect.set(ij8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.m1.getMeasuredHeight() - this.A0.getPaddingBottom()) + this.rd) - hm.L(2.0f)));
                    s67 messageObject = bd2Var.getMessageObject();
                    if (this.Bd == null) {
                        this.Bd = new jj8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.m1.indexOfChild(this.A0);
                        nu1 nu1Var2 = this.m1;
                        jj8 jj8Var = this.Bd;
                        if (indexOfChild >= 0) {
                            nu1Var2.addView(jj8Var, indexOfChild + 1, dve.g());
                        } else {
                            nu1Var2.addView(jj8Var, dve.g());
                        }
                    }
                    if (messageObject.O3()) {
                        if (bd2Var.A2()) {
                            i = brb.ec;
                        } else {
                            i = brb.jc;
                        }
                        this.T0 = i;
                    } else {
                        if (bd2Var.A2()) {
                            i = brb.fe;
                        } else {
                            i = brb.ee;
                        }
                        this.T0 = i;
                    }
                    this.Bd.setColor(getThemedColor(i));
                    this.Bd.setCellToWatch(bd2Var);
                    ((fn0) this.Bd.b.b).a(false, false);
                    this.Bd.setAnimatedVisibility(fn0Var.e);
                    this.Bd.b.setOnClickListener(new b97(new go1(this, (byte) 10), (byte) 21));
                    jj8 jj8Var2 = this.Bd;
                    jj8Var2.s = new go1(this, (byte) 11);
                    pz pzVar = jj8Var2.a;
                    pzVar.setOnKeyListener(new w6(this, (byte) 1));
                    pzVar.setOnEditorActionListener(new j(this, (byte) 6));
                    this.a0.E7 = pzVar;
                    hm.d3(new eh7(this, measuredHeight, pzVar, (byte) 12), 100L);
                    fn0Var.a(true, true);
                }
            }
        }
    }

    public final void Mb(long j) {
        this.s4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new s67(this.currentAccount, tL_message, false, false);
    }

    public final void Mc() {
        Drawable r0;
        nu1 nu1Var = this.m1;
        if (nu1Var != null && this.Aa == null) {
            if (this.Ca.h == null || nu1Var.getBackgroundImage() == null) {
                if (this.m1.getBackgroundImage() == null || hm.O1()) {
                    if (U7()) {
                        r0 = this.m1.getCompactBackground();
                    } else {
                        r0 = brb.r0();
                    }
                    nu1 nu1Var2 = this.m1;
                    if (!U7()) {
                        int i = brb.a;
                    }
                    nu1Var2.U(r0);
                }
            }
        }
    }

    public final boolean N4() {
        if (this.h == null) {
            rs1 rs1Var = this.d1;
            if (rs1Var == null || rs1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long N5(s67 s67Var) {
        if (this.g4 == 3) {
            return 0L;
        }
        if (de2.c0(this.e) && !this.x4 && s67Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = s67Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return s67.b2(this.currentAccount, s67Var.k, de2.c0(this.e), false);
        }
        return this.s4;
    }

    public final void N6() {
        TLRPC.User Y1;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        ie ieVar;
        if (this.C7) {
            return;
        }
        this.C7 = true;
        mz mzVar = new mz(this, (byte) 20);
        ye7 messagesController = getMessagesController();
        long j = this.l6;
        go1 go1Var = new go1(this, (byte) 7);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            TLRPC.Chat N0 = messagesController.N0(Long.valueOf(-j));
            if (N0 != null) {
                arrayList = N0.restriction_reason;
            }
            arrayList = null;
        } else {
            if (i >= 0 && (Y1 = messagesController.Y1(Long.valueOf(j))) != null) {
                arrayList = Y1.restriction_reason;
            }
            arrayList = null;
        }
        if (messagesController.J2(arrayList) && !messagesController.M4.contains(Long.valueOf(j))) {
            Context parentActivity = getParentActivity();
            if (parentActivity == null) {
                parentActivity = hm.W(LaunchActivity.H1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.H1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                ieVar = null;
            } else {
                ieVar = new ie(3, null, parentActivity);
            }
            if (ieVar != null) {
                ieVar.q(200L);
            }
            messagesController.S0(new fu5(messagesController, ieVar, this, go1Var, j, mzVar));
            return;
        }
        mzVar.run();
    }

    public final void N7(int i) {
        as3 as3Var;
        if (Build.VERSION.SDK_INT >= 31 && (as3Var = this.H) != null) {
            if (nwd.a(i, 4)) {
                y05 e = this.glassEngine.e();
                float L = hm.L(48.0f);
                float L2 = hm.L(48.0f);
                int i2 = 0;
                while (i2 < e.b) {
                    RectF rectF = (RectF) e.a.get(i2);
                    rectF.inset(-L, -L2);
                    if (rectF.isEmpty()) {
                        e.d(i2);
                    } else {
                        i2++;
                    }
                }
                e.b(this.A0.getY(), this.A0.getWidth(), this.A0.getY() + this.A0.getHeight());
                as3Var.h(e);
            }
            nu1 nu1Var = this.m1;
            as3Var.e(nu1Var.w0, nu1Var.getWidth(), this.m1.getHeight());
        }
    }

    public final void N8(defpackage.ps1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.N8(ps1, boolean[]):void");
    }

    public final boolean N9() {
        s67 s67Var = this.Ec;
        if (s67Var == null) {
            return false;
        }
        if (hm.g(s67Var.T0)) {
            new d41(o21.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Na(jg0 jg0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        s67 messageObject;
        boolean z;
        boolean z2;
        TLRPC.Message message;
        l79 d = l79.d(reactionCount.reaction);
        if (jg0Var instanceof bd2) {
            messageObject = ((bd2) jg0Var).getPrimaryMessageObject();
        } else if (jg0Var instanceof dm1) {
            messageObject = ((dm1) jg0Var).getMessageObject();
        } else {
            return;
        }
        s67 s67Var = messageObject;
        wb(jg0Var, s67Var, null, null, f, f2, d, false, false, false, false);
        if (s67Var != null) {
            z = true;
        } else {
            z = false;
        }
        if (s67Var.k != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z & z2) {
            boolean z3 = this.D0.O;
            if (z3) {
                s67 s67Var2 = (s67) this.G6[0].get(s67Var.e1());
                if (s67Var2 != null && (message = s67Var2.k) != null) {
                    message.reactions = s67Var.k.reactions;
                }
            } else if (!z3 && this.F3 != null) {
                Tc(false);
            }
        }
        if (this.D0.O && !s67Var.v2(this.F3)) {
            n67 v7 = v7(s67Var);
            if (v7 != null) {
                ArrayList arrayList = v7.d;
                for (int i = 0; i < arrayList.size(); i++) {
                    getMediaDataController().Q1(((s67) arrayList.get(i)).e1());
                }
            } else {
                getMediaDataController().Q1(s67Var.e1());
            }
            cf7 cf7Var = this.b4;
            if (cf7Var != null) {
                cf7Var.f();
            }
            Tc(true);
        }
    }

    public final void Nb(View view) {
        View view2 = this.a9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof dm1)) {
                ((dm1) view2).setInvalidateWithParent(null);
            }
            this.a9 = view;
            if (view instanceof dm1) {
                ((dm1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Nc() {
        TLRPC.User user;
        boolean z;
        if (this.j0 != null && (user = this.f) != null && this.h == null && user.bot) {
            zj6 zj6Var = this.v8;
            boolean z2 = false;
            if (zj6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < zj6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) zj6Var.n(i);
                    for (int i2 = 0; i2 < botInfo.commands.size(); i2++) {
                        TLRPC.BotCommand botCommand = botInfo.commands.get(i2);
                        if (botCommand.command.toLowerCase().equals("help")) {
                            z3 = true;
                        } else if (botCommand.command.toLowerCase().equals("settings")) {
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
            r7 r7Var = this.j0;
            if (z2) {
                r7Var.S(30);
            } else {
                r7Var.u(30);
            }
            r7 r7Var2 = this.j0;
            if (z) {
                r7Var2.S(31);
            } else {
                r7Var2.u(31);
            }
        }
    }

    public final boolean O4(s67 s67Var) {
        if (this.g4 != 8) {
            if (s67Var != null) {
                if (de2.c0(this.e)) {
                    TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.e.id, s67.b2(this.currentAccount, s67Var.k, true, false));
                    if (this.g4 == 8 || (f != null && (!f.closed || de2.i(this.currentAccount, this.e, f)))) {
                        return true;
                    }
                    return false;
                } else if (!de2.p0(this.e) || !de2.A(this.currentAccount, this.e, 24) || s67.u1(s67Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean O6() {
        boolean z;
        n67 currentMessagesGroup;
        int childCount = this.A0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof bd2) && (currentMessagesGroup = ((bd2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.M6.indexOf((s67) b10.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        iu1 iu1Var = this.D0;
                        iu1Var.l(indexOf + iu1Var.K, currentMessagesGroup.d.size());
                        this.A0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!hm.O1()) {
            return true;
        }
        if (hm.N1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new ge0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && !qm5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new ge0(z));
        return false;
    }

    public final void O7() {
        if (!this.ba) {
            this.ba = true;
            nu1 nu1Var = this.m1;
            if (nu1Var != null) {
                nu1Var.invalidate();
            }
            wr1 wr1Var = this.A0;
            if (wr1Var != null) {
                wr1Var.invalidate();
            }
        }
        UndoView undoView = this.N3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(u7(i4c.c) + this.U.getInputBubbleHeight() + this.w.d() + hm.L(16.0f));
        }
        H5();
    }

    public final void O8() {
        gi5.h.a();
        showDialog(new rz4(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void O9() {
        if (hm.g(this.Ec.W0)) {
            new d41(o21.a(getParentActivity()), this.resourceProvider).i(nd6.M0(2131743815, null)).j();
        }
    }

    public final void Oa(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Oa(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Ob(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.r4 = tL_forumTopic;
        this.p4 = arrayList;
        s67 s67Var = (s67) b10.g(1, arrayList);
        this.m4 = s67Var;
        this.F5 = s67Var;
        this.A4 = i2;
        this.B4 = i3;
        this.C4 = Math.max(1, i2);
        this.s4 = this.m4.e1();
        this.t4 = i;
        this.u4 = chat;
        if (tL_forumTopic != null) {
            z = true;
        } else {
            z = false;
        }
        this.x4 = z;
        s67 s67Var2 = this.F5;
        TLRPC.MessageFwdHeader messageFwdHeader = s67Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v4 = z2;
        if (z) {
            s67Var2.p = true;
        }
        id();
        Ad(false);
        Qc(false);
    }

    public final void Oc(er0 er0Var) {
        String charSequence;
        if (ye7.t1(this.currentAccount).j4.r()) {
            CharSequence text = er0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            jue.b(charSequence, new jf(this, er0Var, text, (byte) 10), new yc1(er0Var, (byte) 7), false);
            return;
        }
        er0Var.setClickable(false);
    }

    public final void P4(final boolean z, final boolean z2, final boolean z3) {
        TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews;
        if (!this.sb && Z7()) {
            this.sb = true;
            if (z2) {
                this.tb = true;
            }
            this.E0.setEnabled(false);
            Xb(true, true);
            final long j = this.e.id;
            if (z2) {
                TLRPC.TL_channels_leaveChannel tL_channels_leaveChannel = new TLRPC.TL_channels_leaveChannel();
                tL_channels_leaveChannel.channel = getMessagesController().i1(j);
                tL_channels_editChannelNews = tL_channels_leaveChannel;
            } else {
                TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews2 = new TLRPC.TL_channels_editChannelNews();
                tL_channels_editChannelNews2.channel = getMessagesController().i1(j);
                tL_channels_editChannelNews2.news = z;
                tL_channels_editChannelNews = tL_channels_editChannelNews2;
            }
            final TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews3 = tL_channels_editChannelNews;
            getConnectionsManager().sendRequest(tL_channels_editChannelNews3, new RequestDelegate() {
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
                    boolean z7 = tLObject instanceof TLRPC.Updates;
                    final zv1 zv1Var = zv1.this;
                    final boolean z8 = z4;
                    final long j2 = j;
                    final boolean z9 = z;
                    if (z7) {
                        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                        ArrayList<TLRPC.Chat> arrayList = updates.chats;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            TLRPC.Chat chat = arrayList.get(i);
                            i++;
                            TLRPC.Chat chat2 = chat;
                            if (chat2.id == j2) {
                                if (z9 && !z6) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                chat2.in_news = z5;
                                if (z6) {
                                    chat2.left = true;
                                }
                            }
                        }
                        zv1Var.getMessagesController().Z3(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLObject tLObject2 = tL_channels_editChannelNews3;
                    hm.c3(new Runnable() {
                        @Override
                        public final void run() {
                            zv1.this.p8(z8, tL_error, tLObject, j2, z9, z6, z10, tLObject2);
                        }
                    });
                }
            });
        }
    }

    public final void P5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.P5():void");
    }

    public final void P6(ArrayList arrayList, boolean z, boolean z2, boolean z3, int i, long j) {
        boolean z4;
        if (!arrayList.isEmpty() && r5()) {
            boolean z5 = false;
            if (i != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (this.g4 == 1) {
                z5 = true;
            }
            if (z4 == z5) {
                this.M9 = true;
                iu1 iu1Var = this.D0;
                if (iu1Var != null) {
                    iu1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.l6, z, z2, z3, i, 0, this.m4, -1, j, k7(), this.y5);
            jk.q0(p0, this.Ca, this);
            if (p0 != 0) {
                hm.c3(new hn1(this, (byte) 15));
            }
        }
    }

    public final void P7() {
        boolean z;
        Rect rect;
        if (this.m1 != null) {
            if (this.Db <= 0 && this.Eb <= 0) {
                z = false;
            } else {
                z = true;
            }
            rr1 rr1Var = this.w;
            float c = rr1Var.c();
            cgc cgcVar = rr1Var.b;
            int max = (int) Math.max(0.0f, (c * cgcVar.a) - hm.L(29.0f));
            nu1 nu1Var = this.m1;
            fi9 fi9Var = nu1Var.M;
            Rect rect2 = this.Cd;
            if (fi9Var != null) {
                rect2.set(0, 0, nu1Var.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                this.m1.M.setClipBounds(rect2);
            }
            if (this.A0 != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - max);
                rect2.offset(0, -this.A0.getTop());
                wr1 wr1Var = this.A0;
                if (wr1Var.b1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                wr1Var.setClipBounds(rect);
            }
            if (this.Z != null) {
                rect2.set(0, 0, this.m1.getMeasuredWidth(), this.m1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(rr1Var.w, rr1Var.c() * cgcVar.a) - hm.L(29.0f))));
                i02 i02Var = this.Z;
                if (z) {
                    rect2 = null;
                }
                i02Var.setClipBounds(rect2);
            }
        }
    }

    public final void P8() {
        if (this.g4 == 0 && getMessagesController().m4.g3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void P9() {
        if (hm.g(this.Ec.X0)) {
            new d41(o21.a(getParentActivity()), this.resourceProvider).i(nd6.M0(2131743815, null)).j();
        }
    }

    public final void Pa(int i, String str, CharacterStyle characterStyle, bd2 bd2Var, boolean z) {
        boolean z2;
        spb spbVar;
        boolean z3;
        boolean z4 = false;
        try {
            String J0 = hm.J0(str, false);
            if ((this.h == null || getMessagesController().z2 == 1) && getMessagesController().m4.J3.f.contains(J0)) {
                jaa sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.url = str;
                tL_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, new mh2(sendMessagesHelper, tL_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (!z && !hm.D3(str)) {
            if (i == 0) {
                m11.s(getParentActivity(), Uri.parse(str), true, true, aa(bd2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.x8 == 0) {
                    z4 = true;
                }
                m11.s(parentActivity, parse, z4, true, aa(bd2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.x8 == 0) {
                    z4 = true;
                }
                m11.s(parentActivity2, parse2, z4, true, aa(bd2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                jk.o0(this, str, true, true, false, false, aa(bd2Var, characterStyle), null, this.Ca);
            }
        } else {
            if ((characterStyle instanceof kbc) && (spbVar = ((kbc) characterStyle).a) != null && (spbVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            jk.o0(this, str, true, true, true, z2, aa(bd2Var, characterStyle), null, this.Ca);
        }
    }

    public final void Pb(ViewGroup viewGroup) {
        if (this.j0 != null && !this.inPreviewMode && !this.nb && this.Ba == null && (this.fragmentView instanceof FrameLayout)) {
            k15 k15Var = this.K;
            if (k15Var != null) {
                k15 k15Var2 = this.J;
                if (k15Var2 == null) {
                    k15Var2 = k15Var;
                }
                i15 i15Var = new i15(k15Var2, k15Var);
                lm0 lm0Var = new lm0(i15Var, i15Var, i15Var);
                lm0Var.k = true;
                lm0Var.j = S6();
                lm0Var.h = this.l1;
                lm0Var.i = viewGroup;
                lm0Var.g = this.F;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.X0 = lm0Var;
                aVar.Y0 = i15Var;
            }
            this.actionBar.setMenuRise(hm.L(8.0f));
            this.j0.setSubMenuOverlayProvider(new fm1(this, (byte) 0));
        }
    }

    public final void Pc() {
        if (this.g2 == null) {
            return;
        }
        float d = this.w.d();
        this.g2.setSideMenuBackgroundMarginBottom(((this.U.getInputBubbleHeight() + hm.L(9.0f)) - hm.L(5.0f)) + d);
    }

    public final SpannableStringBuilder Q4(boolean z) {
        int i;
        int i2;
        float f;
        if (!z) {
            i = 2131752470;
        } else if (this.e.in_news) {
            i = 2131752465;
        } else {
            i = 2131752467;
        }
        if (!z) {
            i2 = 2131232458;
        } else if (getMessagesController().q2(this.l6, 0L, null)) {
            i2 = 2131232457;
        } else {
            i2 = 2131232461;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!z || !this.e.in_news) {
            spannableStringBuilder.append((CharSequence) "￼ ");
            do2 do2Var = new do2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            do2Var.c(hm.L(f));
            spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) nd6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            do2 do2Var2 = new do2(2131232455, 2);
            do2Var2.c(hm.L(18.0f));
            spannableStringBuilder.setSpan(do2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void Q5() {
        if (this.f2 == null && getParentActivity() != null) {
            f6();
            if (this.b1 != null) {
                TextView textView = new TextView(getParentActivity());
                this.f2 = textView;
                textView.setGravity(17);
                this.f2.setTextSize(1, 14.0f);
                this.f2.setTypeface(hm.o());
                TextView textView2 = this.f2;
                int i = brb.Fi;
                asb.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new do2(2131232494, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) nd6.M0(2131745212, null));
                this.f2.setText(spannableStringBuilder);
                TextView textView3 = this.f2;
                int p1 = brb.p1(0.1f, getThemedColor(i));
                int L = hm.L(3.0f);
                asb.R(textView3, brb.W(hm.L(15.0f), p1, L, L, L, L), null, asb.K(0.1f, i), getResourceProvider());
                this.f2.setOnClickListener(new lm1(this, (byte) 16));
                s1f.b(this.f2, 0.04f, 1.5f);
                this.b1.addView(this.f2, dve.r(-1, 36, 83));
                this.b1.i(12, this.f2);
                this.b1.h(this.f2);
            }
        }
    }

    public final t5d Q6(t5d t5dVar) {
        f51 f51Var;
        j5d f5dVar;
        if (t5dVar != null && (f51Var = this.Y1) != null && ((f51Var.isShowing() && !this.Y1.J) || this.Y1.r2)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                f5dVar = new i5d(t5dVar);
            } else if (i >= 30) {
                f5dVar = new h5d(t5dVar);
            } else if (i >= 29) {
                f5dVar = new g5d(t5dVar);
            } else {
                f5dVar = new f5d(t5dVar);
            }
            f5dVar.c(8, gs5.e);
            f5dVar.i(8, false);
            return f5dVar.b();
        }
        return t5dVar;
    }

    public final void Q7() {
        this.Pa = true;
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void Q8(Context context, TLRPC.TL_error tL_error) {
        boolean z;
        ye7.t1(this.currentAccount).X3.edit().putLong("dialog_join_requested_time_" + this.l6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (de2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = fy5.t1;
            fy5.F0(context, this, d41.b0(this), z);
        }
        Xb(false, true);
    }

    public final void Q9(final defpackage.kh9[] r20, final defpackage.bw5 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Q9(kh9[], bw5):void");
    }

    public final void Qa(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.s67 r16, final org.telegram.tgnet.TLRPC.TL_messages_getDiscussionMessage r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.s67 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Qa(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, s67, org.telegram.tgnet.TLRPC$TL_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, s67):void");
    }

    public final void Qb() {
        hm.A3(5.0f, this.A0, null);
        xx0.APP_ERROR.a();
        ns1 ns1Var = this.a0;
        for (int i = 0; i < ns1Var.getChildCount(); i++) {
            hm.A3(5.0f, ns1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            hm.A3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void Qc(boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Qc(boolean):void");
    }

    public final void R4(boolean z) {
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        TLRPC.User user2;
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.g4 != 0 || this.s4 != 0 || (chatFull = this.r8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (nec.z(user) || (this.h == null && ((userFull = this.s8) == null || userFull.ttl_period == 0)))))) {
            p7 p7Var = this.e0;
            if (p7Var != null) {
                p7Var.e(8);
            }
            qr1 qr1Var = this.p1;
            if (qr1Var != null) {
                qr1Var.a.a(false, z);
            }
        } else {
            p7 p7Var2 = this.e0;
            if (p7Var2 != null) {
                p7Var2.e(0);
            }
            qr1 qr1Var2 = this.p1;
            if (qr1Var2 != null) {
                qr1Var2.a.a(true, z);
            }
        }
        p7 p7Var3 = this.v0;
        if (p7Var3 != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && chat.forum) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            p7Var3.e(i2);
        }
        qr1 qr1Var3 = this.p1;
        if (qr1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            qr1Var3.setCommunityItemVisible(z2);
            final qr1 qr1Var4 = this.p1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = qr1Var4.F;
            ImageView imageView2 = qr1Var4.E;
            if (imageView2 != null && imageView != null) {
                qr1Var4.n0 = z3;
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
                                    qr1 qr1Var5 = qr1Var4;
                                    if (!z5) {
                                        qr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        qr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    qr1 qr1Var6 = qr1Var4;
                                    if (!z6) {
                                        qr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        qr1Var6.getClass();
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
                                    qr1 qr1Var5 = qr1Var4;
                                    if (!z5) {
                                        qr1Var5.E.setVisibility(4);
                                        return;
                                    } else {
                                        qr1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    qr1 qr1Var6 = qr1Var4;
                                    if (!z6) {
                                        qr1Var6.F.setVisibility(4);
                                        return;
                                    } else {
                                        qr1Var6.getClass();
                                        return;
                                    }
                            }
                        }
                    }).start();
                }
            }
            TLRPC.EncryptedChat encryptedChat2 = this.h;
            if (encryptedChat2 != null) {
                this.p1.g(encryptedChat2.ttl, z);
            } else {
                TLRPC.UserFull userFull2 = this.s8;
                if (userFull2 != null) {
                    this.p1.g(userFull2.ttl_period, z);
                } else {
                    TLRPC.ChatFull chatFull3 = this.r8;
                    if (chatFull3 != null) {
                        this.p1.g(chatFull3.ttl_period, z);
                    }
                }
            }
        }
        if (this.u0 != null && (chatFull2 = this.r8) != null) {
            if (!chatFull2.can_delete_channel && de2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || de2.t0(chat4)) {
                    z4 = false;
                }
            }
            p7 p7Var4 = this.u0;
            if (z4) {
                i3 = 0;
            }
            p7Var4.e(i3);
        }
        r();
    }

    public final void R5() {
        if (this.b1 != null && this.k2 == null && getParentActivity() != null) {
            np0 np0Var = new np0(getParentActivity(), this.Ca);
            this.k2 = np0Var;
            this.b1.addView(np0Var, dve.o(-1, -2));
            this.b1.i(10, this.k2);
            this.b1.h(this.k2);
        }
    }

    public final ArrayList R6() {
        iu1 iu1Var = this.D0;
        if (iu1Var != null) {
            return iu1Var.Q;
        }
        return null;
    }

    public final void R7() {
        TLRPC.User user;
        boolean z;
        if (a() != getUserConfig().e() && !getUserConfig().p() && (user = this.f) != null && user.contact_require_premium) {
            boolean isEmpty = this.M6.isEmpty();
            if (getMessagesController().Q2(a()) != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEmpty != z) {
                getMessagesController().l2(this.classGuid, a());
            }
        }
    }

    public final void R8(Context context) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        lm0 lm0Var;
        i15 i15Var;
        bm0 k;
        boolean z3;
        v02 v02Var;
        boolean z4;
        String str;
        if (getParentActivity() != null && this.la == 0.0f) {
            if (this.g4 == 3) {
                Bundle bundle = new Bundle();
                long f7 = f7();
                if (f7 >= 0) {
                    bundle.putLong("user_id", f7);
                } else {
                    bundle.putLong("chat_id", -f7);
                }
                presentFragment(new zv1(bundle));
                return;
            }
            boolean z5 = false;
            if (c8()) {
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.o6;
                    if (i5 >= sparseArrayArr[0].size()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(sparseArrayArr[0].keyAt(i5)));
                    i5++;
                }
                Xb(true, true);
                byte[] bArr = this.k4;
                String str2 = this.l4;
                gm1 gm1Var = new gm1(this, (byte) 0);
                int i6 = he9.v1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    he9.E0(currentAccount, parentActivity, a, false, false, arrayList, d41.b0(this), getResourceProvider(), bArr, str2, gm1Var);
                }
            } else if (this.g4 == 2) {
                finishFragment();
                ju1 ju1Var = this.o9;
                if (this.E0.getTag() == null) {
                    z5 = true;
                }
                ju1Var.E(true, z5);
            } else {
                TLRPC.User user = this.f;
                if (user != null) {
                    if (user.id == 489000) {
                        Ic(true);
                        return;
                    } else if (this.n) {
                        if (user.bot) {
                            String str3 = this.w8;
                            this.w8 = null;
                            getMessagesController().u5(new hm1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
                        String M0 = nd6.M0(2131754026, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.U = M0;
                        alertDialog$Builder.j(nd6.M0(2131747526, null), new em1(this, (byte) 4));
                        ieVar.S = nd6.M0(2131689472, null);
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        showDialog(ieVar);
                        return;
                    }
                }
                if (nec.B(user)) {
                    Ic(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.w8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().N4(this.w8, this.f);
                    } else {
                        getSendMessagesHelper().q0(haa.b("/start", this.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.w8 = null;
                    Qc(false);
                    return;
                }
                if (de2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.sb) {
                            if (de2.r0(chat) && (!Z7() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    Xb(true, true);
                                    ye7 t1 = ye7.t1(this.currentAccount);
                                    long j = this.e.id;
                                    TLRPC.User f = aec.h(this.currentAccount).f();
                                    mz mzVar = new mz(this, (byte) 7);
                                    h11 h11Var = new h11(this, context, (byte) 11);
                                    if (Z7() && this.rb) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    t1.j(j, f, 0, null, null, true, mzVar, h11Var, null, z4);
                                    return;
                                }
                                go1 go1Var = this.d6;
                                if (go1Var != null) {
                                    hm.r(go1Var);
                                    this.d6 = null;
                                }
                                if (Z7() && this.rb) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                Xb(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new im1(this, z3, (byte) 0), null, null, z3);
                                op7.e().k(op7.L4, new Object[0]);
                                k7 k7Var = this.Z1;
                                if (k7Var != null && (v02Var = this.b1) != null && v02Var.d(k7Var) && this.c2.getVisibility() != 8 && this.c2.getTag(2131296587) != null) {
                                    ye7.t1(this.currentAccount).X3.edit().putInt("dialog_bar_vis3" + this.l6, 3).commit();
                                    getNotificationCenter().k(op7.Q0, Long.valueOf(this.l6));
                                    return;
                                }
                                return;
                            } else if (Z7()) {
                                if (Z7() && !this.sb && getParentActivity() != null) {
                                    boolean z6 = this.e.in_news;
                                    boolean q2 = getMessagesController().q2(this.l6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().R.f(this.l6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    u00 u00Var = this.qb;
                                    if (u00Var == null || !((ooa) u00Var.d).d(u00Var)) {
                                        u00 u00Var2 = this.qb;
                                        if (u00Var2 == null) {
                                            ooa simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                k15 k15Var = this.K;
                                                if (k15Var != null) {
                                                    k15 k15Var2 = this.J;
                                                    if (k15Var2 == null) {
                                                        k15Var2 = k15Var;
                                                    }
                                                    i15 i15Var2 = new i15(k15Var2, k15Var);
                                                    lm0Var = new lm0(i15Var2, i15Var2, i15Var2);
                                                    lm0Var.k = true;
                                                    lm0Var.j = S6();
                                                    amc amcVar = this.l1;
                                                    zv1 zv1Var = this.Ba;
                                                    if (zv1Var == null) {
                                                        zv1Var = this;
                                                    }
                                                    nu1 nu1Var = zv1Var.m1;
                                                    lm0Var.h = amcVar;
                                                    lm0Var.i = nu1Var;
                                                    lm0Var.g = this.F;
                                                    i15Var = i15Var2;
                                                } else {
                                                    lm0Var = this.M;
                                                    i15Var = null;
                                                }
                                                lm0 lm0Var2 = lm0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = swd.k(this.Ca);
                                                }
                                                u00 u00Var3 = new u00(this.d1, new xs1(this), simpleMenuOverlay, lm0Var2, i15Var, k, this.x, this.Ca);
                                                this.qb = u00Var3;
                                                u00Var2 = u00Var3;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) u00Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z6) {
                                            if (q2) {
                                                i3 = 2131232268;
                                                i4 = 2131752279;
                                            } else {
                                                i3 = 2131231513;
                                                i4 = 2131752357;
                                            }
                                            u00Var2.f(i3, nd6.M0(i4, null), false, new im1(this, q2, (byte) 2));
                                        }
                                        if (z6) {
                                            u00Var2.f(2131232027, nd6.M0(2131752472, null), false, new hn1(this, (byte) 5));
                                            u00Var2.f(2131232201, nd6.M0(2131752251, null), true, new hn1(this, (byte) 6));
                                        } else {
                                            if (z2) {
                                                i = 2131232415;
                                                i2 = 2131743538;
                                            } else {
                                                i = 2131232057;
                                                i2 = 2131754133;
                                            }
                                            u00Var2.f(i, nd6.M0(i2, null), false, new im1(this, z2, (byte) 3));
                                            u00Var2.f(2131232096, nd6.M0(2131752252, null), true, new hn1(this, (byte) 7));
                                        }
                                        rs1 rs1Var = (rs1) u00Var2.b;
                                        ooa ooaVar = (ooa) u00Var2.d;
                                        if (!ooaVar.d(u00Var2) && rs1Var.getContainer().isAttachedToWindow() && rs1Var.getContainer().getWidth() != 0) {
                                            u00Var2.w = null;
                                            ooaVar.setOnClosed(new vs0(u00Var2, (byte) 28));
                                            ooaVar.e(u00Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Ic(true);
                                return;
                            }
                        }
                        return;
                    }
                }
                TLRPC.ChatFull chatFull = this.r8;
                if (chatFull != null && chatFull.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                TLRPC.Chat chat2 = this.e;
                TLRPC.User user3 = this.f;
                if (this.h != null) {
                    z5 = true;
                }
                jk.r(this, false, chat2, user3, z5, true, false, z, new em1(this, (byte) 5));
            }
        }
    }

    public final void R9() {
        if (this.Ec == null) {
            return;
        }
        kh9[] kh9VarArr = {kh9.Z0(getParentActivity(), this, true, this.resourceProvider, new y0(this, kh9VarArr, (byte) 21))};
    }

    public final void Ra(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Ra(java.util.ArrayList, boolean):void");
    }

    public final void Rb() {
        s67 s67Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.o6;
            if (s67Var == null && sparseArrayArr[i].size() != 0) {
                s67Var = (s67) this.G6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.p6[i].clear();
            this.q6[i].clear();
        }
        if (getParentActivity() != null && s67Var != null && ((s67.Q4(s67Var.k) || s67Var.g4()) && s67Var.F0() != null)) {
            TLRPC.Document F0 = s67Var.F0();
            ad4.G(this.currentAccount);
            File J = ad4.J(F0, null, false, true);
            TLRPC.Message message = s67Var.k;
            if (message != null && message.attachPath != null && (J == null || !J.exists())) {
                J = new File(s67Var.k.attachPath);
            }
            if (J != null && J.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!s67.K4(s67Var.k) && !s67Var.g4()) {
                    intent.setType(s67Var.t1());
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
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, sb.toString(), J));
                        intent.setFlags(1);
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(J));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, nd6.M0(2131745155, null)), 500);
            }
        }
        C7();
        hd(0, true);
        Hd(false);
        ud();
    }

    public final void Rc() {
        Qc(false);
    }

    public final void S4() {
        if (this.nb) {
            return;
        }
        if (c8()) {
            hm.U2(getParentActivity(), this.classGuid);
        } else {
            hm.V2(getParentActivity(), this.classGuid);
        }
    }

    public final void S5() {
        if (getParentActivity() != null && getParentActivity() != null && this.Y1 == null) {
            f51 f51Var = new f51(this, getParentActivity(), this, this.Ca, (byte) 1);
            this.Y1 = f51Var;
            f51Var.T1 = a();
            f51 f51Var2 = this.Y1;
            f51Var2.c2 = true;
            f51Var2.W3 = new rt1(this);
        }
    }

    public final o05 S6() {
        zv1 zv1Var = this.Ba;
        if (zv1Var != null) {
            return zv1Var.S6();
        }
        return this.glassEngine;
    }

    public final boolean S7() {
        if (this.g2 != null && this.s4 == 0) {
            return true;
        }
        return false;
    }

    public final void S8(ArrayList arrayList, long j, ex9 ex9Var, boolean z, int i) {
        if (z) {
            jaa.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            hm.d3(new xo0(this, j, (byte) 3), 400L);
            ex9Var.dismiss();
        }
    }

    public final void S9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        wn8 wn8Var = new wn8(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            wn8Var.y2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        df0 df0Var = new df0(getParentActivity());
        um umVar = new um(hm.L(160.0f), 4, df0Var, false);
        df0Var.setImageDrawable(umVar);
        df0Var.addOnAttachStateChangeListener(new fq1(umVar, (byte) 0));
        umVar.j(j, false);
        wn8Var.z2 = true;
        wn8Var.w2 = df0Var;
        showDialog(wn8Var);
    }

    public final void Sa(View view, float f, float f2, boolean z) {
        s67 s67Var;
        int i;
        int i2;
        if (view instanceof bd2) {
            bd2 bd2Var = (bd2) view;
            s67Var = bd2Var.getMessageObject();
            bd2Var.h1 = f;
            bd2Var.i1 = f2;
            k57 k57Var = bd2Var.gb;
            float f3 = bd2Var.i1;
            k57Var.h = bd2Var.getTranslationX() + f;
            k57Var.i = f3;
            k57Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof dm1) {
            s67Var = ((dm1) view).getMessageObject();
        } else {
            s67Var = null;
        }
        int Z6 = Z6(s67Var);
        if ((s67Var == null || ((i2 = s67Var.D) != 30 && i2 != 18 && i2 != 25)) && Z6 >= 2 && Z6 != 20 && Z6 != 21) {
            if (s67Var == null || ((i = s67Var.D) != 27 && i != 30 && !s67Var.W4() && !s67Var.q4() && !s67.c3(s67Var.k))) {
                D4(s67Var, z, true);
                Lc();
                Hd(false);
            }
        }
    }

    public final void Sb(int i, s67 s67Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
        String M0 = nd6.M0(2131745116, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                ieVar.U = nd6.M0(2131754030, null);
            } else {
                String k = yqb.k(new StringBuilder("+"), getUserConfig().f().phone, o98.f());
                TLRPC.User user2 = this.f;
                ieVar.U = hm.S2(nd6.a0("AreYouSureShareMyContactInfoUser", null, 2131754028, k, rw2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            ieVar.U = nd6.M0(2131754031, null);
        }
        alertDialog$Builder.j(nd6.M0(2131745157, null), new cg(this, i, s67Var, (byte) 3));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        showDialog(ieVar);
    }

    public final void Sc() {
        int i;
        z21 z21Var;
        at1 at1Var;
        ns1 ns1Var;
        if (this.ba && this.A0 != null) {
            float f = 0.0f;
            if (this.Na <= 0 || this.cb != 0.0f) {
                float t7 = t7(hm.L(7.0f));
                zs1 zs1Var = this.D1;
                if (zs1Var != null) {
                    i = hm.L(zs1Var.F * 35.0f);
                } else {
                    i = 0;
                }
                float U6 = (U6() * hm.L(43.0f)) + t7 + i;
                float f2 = this.Q9;
                this.R9 = U6;
                this.Q9 = u7(i4c.a) + hm.L(4.0f) + this.T9 + U6;
                if (this.actionBar.getVisibility() == 0 || this.Ba != null) {
                    this.Q9 += this.actionBar.getMeasuredHeight();
                }
                this.S9 = 0;
                this.Q9 = this.Q9 + this.Ya + this.U9;
                if (this.cb != 0.0f && (ns1Var = this.a0) != null && ns1Var.getVisibility() == 0) {
                    float f3 = this.Q9;
                    float measuredHeight = this.cb * (this.a0.getMeasuredHeight() - hm.L(44.0f));
                    this.Q9 = f3 - measuredHeight;
                    f = measuredHeight;
                }
                dm1 dm1Var = this.o3;
                if (dm1Var != null) {
                    dm1Var.setTranslationY(((this.A0.getTranslationY() + this.Q9) + this.Y9) - hm.L(30.0f));
                    float f4 = this.Q9;
                    float f5 = this.Y9;
                    this.Q9 = f4 + f5;
                    this.S9 = (int) (this.S9 + f5);
                }
                es1 es1Var = this.m3;
                if (es1Var != null) {
                    es1Var.setTranslationY((((this.A0.getTranslationY() - f) + this.Q9) + this.W9) - hm.L(4.0f));
                }
                Uc();
                wr1 wr1Var = this.A0;
                if (wr1Var != null && this.C0 != null && this.D0 != null) {
                    int paddingTop = wr1Var.getPaddingTop();
                    int paddingBottom = this.A0.getPaddingBottom();
                    z5();
                    if (this.A0.getPaddingTop() != paddingTop || this.A0.getPaddingBottom() != paddingBottom) {
                        Q7();
                    }
                    this.A0.setTopGlowOffset((int) ((this.Q9 - this.S9) - hm.L(4.0f)));
                    if (f2 != this.Q9 && this.xb == 0) {
                        int childCount = this.A0.getChildCount();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= childCount) {
                                break;
                            }
                            View childAt = this.A0.getChildAt(i2);
                            this.A0.getClass();
                            if (RecyclerView.S(childAt) == this.D0.b() - 1) {
                                float f6 = this.Q9;
                                if (childAt.getTop() > f6) {
                                    this.A0.scrollBy(0, (int) (childAt.getTop() - f6));
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (!k8() && !this.R4 && this.xb == 0 && this.b8 != null && this.A0 != null && ((at1Var = this.e2) == null || at1Var.getVisibility() != 0)) {
                        this.A0.scrollBy(0, (int) (f2 - this.Q9));
                    }
                }
                this.ba = false;
                v31 v31Var = v31.x;
                if (v31Var != null && (z21Var = v31Var.e) != null) {
                    z21Var.updatePosition();
                }
                z5();
            }
        }
    }

    public final void T4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.T4():void");
    }

    public final void T5(s67 s67Var, n67 n67Var, boolean z) {
        hn1 hn1Var;
        if (s67Var == null) {
            SparseArray[] sparseArrayArr = this.o6;
            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 0) {
                return;
            }
        }
        TLRPC.User user = this.f;
        TLRPC.Chat chat = this.e;
        TLRPC.EncryptedChat encryptedChat = this.h;
        TLRPC.ChatFull chatFull = this.r8;
        long j = this.d7;
        int c = (int) c();
        int i = this.g4;
        hn1 hn1Var2 = new hn1(this, (byte) 19);
        if (z) {
            hn1Var = new hn1(this, (byte) 20);
        } else {
            hn1Var = null;
        }
        hn1 hn1Var3 = hn1Var;
        jk.y(this, user, chat, encryptedChat, chatFull, j, s67Var, this.o6, n67Var, c, i, null, hn1Var2, hn1Var3, this.Ca);
    }

    public final n67 T6(long j) {
        return (n67) this.P6.f(j);
    }

    public final void T8(tv0 tv0Var, String str) {
        if (ye7.t1(this.currentAccount).S2(true)) {
            tv0Var.run();
            m11.o(getParentActivity(), str, false, null);
            return;
        }
        jk.l0(getParentActivity(), this.Ca, str, true, new ho1((byte) 0, tv0Var, this, str));
    }

    public final void T9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        e0b v = e0b.v(this.currentAccount, false);
        if (l.longValue() > 0 && bool.booleanValue()) {
            z = true;
        }
        v.h0(j, j2, z, true);
    }

    public final void Ta(int i) {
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
                File q0 = hm.q0(null, false);
                if (q0 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Activity parentActivity = getParentActivity();
                        a.d();
                        intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", q0));
                        intent.addFlags(2);
                        intent.addFlags(1);
                    } else {
                        intent.putExtra("output", Uri.fromFile(q0));
                    }
                    this.n8 = q0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
                return;
            } catch (Exception e) {
                fd4.g(e, true);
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
                if (de2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                fa8 fa8Var = new fa8(0, z, true, this);
                if (this.g4 == 9) {
                    fa8Var.J = (byte) 1;
                    fa8Var.K = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !de2.N(chat) && this.e.slowmode_enabled) {
                        fa8Var.J = (byte) 10;
                        fa8Var.K = true;
                    } else {
                        if (this.H5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        fa8Var.J = b;
                        fa8Var.K = z2;
                    }
                }
                fa8Var.Y = new tp9(this, (byte) 18);
                presentFragment(fa8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File s0 = hm.s0(false);
                    if (s0 != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Activity parentActivity3 = getParentActivity();
                            a.d();
                            intent2.putExtra("output", FileProvider.c(parentActivity3, "org.telegram.messenger.beta.provider", s0));
                            intent2.addFlags(2);
                            intent2.addFlags(1);
                        } else {
                            intent2.putExtra("output", Uri.fromFile(s0));
                        }
                        intent2.putExtra("android.intent.extra.sizeLimit", 2097152000L);
                        this.n8 = s0.getAbsolutePath();
                    }
                    startActivityForResult(intent2, 2);
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean Tb() {
        if (V7() && this.F5 == null && this.H5 == null) {
            if (this.g4 != 8 && V7() && this.e != null) {
                TLRPC.TL_forumTopic f = getMessagesController().h4.f(this.e.id, 1L);
                if (this.g4 != 8) {
                    if (f != null) {
                        if (f.closed && !de2.i(this.currentAccount, this.e, f)) {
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

    public final void Tc(boolean z) {
        zj6 zj6Var;
        ArrayList arrayList;
        boolean z2;
        iu1 iu1Var;
        iu1 iu1Var2;
        n67 n67Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        s67 s67Var;
        ArrayList arrayList2 = new ArrayList(iu6.d0(this.currentAccount).Z0);
        if (this.Ib == null) {
            this.Ib = new zj6();
        }
        zj6 zj6Var2 = this.Hb;
        if (zj6Var2 == null) {
            this.Hb = new zj6();
        } else {
            zj6Var2.b();
        }
        this.D0.Q.clear();
        this.Ib.b();
        zj6 zj6Var3 = null;
        zj6 zj6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            zj6Var = this.P6;
            arrayList = this.M6;
            z2 = true;
            if (i >= size) {
                break;
            }
            s67 s67Var2 = (s67) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    s67Var = (s67) arrayList.get(i2);
                    if (s67.B0(s67Var.k) == s67.B0(s67Var2.k) && s67Var.e1() == s67Var2.e1()) {
                        break;
                    }
                    i2++;
                } else {
                    s67Var = null;
                    break;
                }
            }
            if (s67Var2.m1 == 0) {
                if (s67Var == null) {
                    s67Var2.K(true);
                } else {
                    s67Var2.z0 = s67Var.z0;
                    s67Var2.y0 = s67Var.y0;
                }
            }
            if (s67Var != null) {
                s67Var2.n2 = s67Var.n2;
                if (this.D0.O && s67Var2.m1 != 0) {
                    s67Var.N(s67Var2);
                } else {
                    s67Var2.N(s67Var);
                }
            } else if (s67Var2.m1 == 0) {
                int i3 = Fd;
                Fd = i3 + 1;
                s67Var2.m1 = i3;
            }
            s67Var2.W2 = null;
            TLRPC.Message message2 = s67Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            s67Var2.O3();
            if (s67Var2.z2()) {
                n67 n67Var2 = (n67) zj6Var.f(s67Var2.d1());
                if (n67Var2 == null) {
                    n67Var2 = new n67();
                    n67Var2.n = this.ob;
                    long c1 = s67Var2.c1();
                    n67Var2.a = c1;
                    zj6Var.k(c1, n67Var2);
                } else if (zj6Var3 == null || zj6Var3.h(s67Var2.c1()) < 0) {
                    if (zj6Var4 == null) {
                        zj6Var4 = new zj6();
                    }
                    zj6Var4.k(s67Var2.c1(), n67Var2);
                }
                ArrayList arrayList3 = n67Var2.d;
                if (zj6Var3 == null) {
                    zj6Var3 = new zj6();
                }
                zj6Var3.k(n67Var2.a, n67Var2);
                if (n67Var2.d(s67Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((s67) arrayList3.get(i4)).e1() != s67Var2.e1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(s67Var2);
                            break;
                        }
                    }
                }
            } else if (s67Var2.d1() != 0) {
                s67Var2.k.grouped_id = 0L;
                s67Var2.e = 0L;
            }
            this.D0.Q.add(s67Var2);
            this.Ib.k(s67Var2.e1(), s67Var2);
            i++;
        }
        if (zj6Var3 != null) {
            for (int i5 = 0; i5 < zj6Var3.m(); i5++) {
                n67 n67Var3 = (n67) zj6Var3.n(i5);
                Collections.sort(n67Var3.d, new ta((byte) 20));
                n67Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.F3 != null && TextUtils.isEmpty(this.I3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                s67 s67Var3 = (s67) arrayList.get(i6);
                if (s67Var3 != null && (message = s67Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= s67Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.F3.f(s67Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(s67Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            s67 s67Var4 = (s67) arrayList4.get(i8);
            if (!this.Ib.d(s67Var4.e1())) {
                s67Var4.W2 = null;
                TLRPC.Message message3 = s67Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.D0.Q.add(s67Var4);
                this.Ib.k(s67Var4.e1(), s67Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.D0.Q.size();
            iu1Var = this.D0;
            if (i9 >= size2) {
                break;
            }
            s67 s67Var5 = (s67) iu1Var.Q.get(i9);
            if (s67Var5.z2() && (n67Var = (n67) zj6Var.f(s67Var5.c1())) != null) {
                ArrayList arrayList5 = n67Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    s67 s67Var6 = (s67) arrayList5.get(size3);
                    if (s67Var6 != s67Var5 && !this.Ib.d(s67Var6.e1())) {
                        this.D0.Q.add(i9, s67Var6);
                        this.Ib.k(s67Var6.e1(), s67Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(iu1Var.Q, new ta((byte) 21));
        s67 s67Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.D0.Q.size();
            iu1Var2 = this.D0;
            if (i10 >= size4) {
                break;
            }
            s67 s67Var8 = (s67) iu1Var2.Q.get(i10);
            if (this.ob && s67Var8 != null && i10 == 0) {
                Wa(i10, s67Var8);
                i10++;
            }
            if (!this.ob && s67Var7 != null && s67Var8.X != s67Var7.X) {
                Wa(i10, s67Var7);
                i10++;
            }
            zj6 zj6Var5 = this.Hb;
            int i11 = s67Var8.X;
            ArrayList arrayList6 = (ArrayList) zj6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = te4.s(this.Hb, i11);
            }
            arrayList6.add(s67Var8);
            if (this.ob && s67Var7 != null && i11 != s67Var7.X) {
                Wa(i10, s67Var8);
                i10++;
            }
            if (!this.ob && i10 >= this.D0.Q.size() - 1) {
                Wa(this.D0.Q.size(), s67Var8);
                i10++;
            }
            i10++;
            s67Var7 = s67Var8;
        }
        iu1Var2.P = iu6.d0(this.currentAccount).Z1();
        if (z) {
            this.D0.O();
            this.D0.J(true);
            if (this.D0.O ? getMediaDataController().M0 == 0 || !this.D0.Q.isEmpty() : !this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                z2 = false;
            }
            tc(z2);
            if (this.A0 != null) {
                U5(false);
                if (this.D0.O ? getMediaDataController().M0 != 0 || !this.D0.Q.isEmpty() : this.Y6 || !arrayList.isEmpty() || this.D0.x >= 0) {
                    this.f1.setVisibility(8);
                    this.A0.setEmptyView(null);
                    return;
                }
                this.A0.setEmptyView(this.f1);
                wr1 wr1Var = this.A0;
                wr1Var.M0(wr1Var.y1());
            }
        }
    }

    public final void U4(int i, View view, boolean z) {
        int i2;
        if (view != null) {
            float f = ((float[]) this.Ad.b)[i];
            float f2 = (1.0f - this.vd.e) * (1.0f - this.td.e) * f;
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

    public final void U5(boolean z) {
        TLRPC.User user;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.User user2;
        TLRPC.Chat chat;
        Paint paint;
        int i;
        TL_account.TL_businessIntro tL_businessIntro2;
        if ((this.f1 == null || z) && getParentActivity() != null) {
            FrameLayout frameLayout = this.f1;
            if (frameLayout == null) {
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                this.f1 = frameLayout2;
                frameLayout2.setVisibility(4);
                this.m1.addView(this.f1, 3, dve.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.f1.setTranslationX(o7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.D0.O) {
                TextView textView = new TextView(getParentActivity());
                this.q2 = textView;
                textView.setText(nd6.M0(2131747909, null));
                this.q2.setTextSize(1, 14.0f);
                this.q2.setGravity(17);
                asb.X(this.q2, brb.Zc, getResourceProvider());
                this.q2.setBackground(new qqb(this.q2, this.m1, hm.L(6.0f), getThemedPaint("paintChatActionBackground")));
                this.q2.setTypeface(hm.o());
                this.q2.setPadding(hm.L(10.0f), hm.L(2.0f), hm.L(10.0f), hm.L(3.0f));
                this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (b8()) {
                s39 s39Var = new s39(getParentActivity(), this.g4, this.s4, this.f4, getResourceProvider());
                this.j1 = s39Var;
                int L = hm.L(24.0f);
                s39 s39Var2 = this.j1;
                nu1 nu1Var = this.m1;
                Paint themedPaint = getThemedPaint("paintChatActionBackground");
                int i3 = brb.a;
                s39Var.setBackground(new qqb(s39Var2, nu1Var, L, themedPaint));
                this.f1.addView(this.j1, dve.e(-2, -2, 17));
                this.l1.d(this.j1, this.m1, new rn0((byte) 23), false);
            } else if (this.g4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.e4;
                wqb resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i4 = brb.Zc;
                brb.v0(i4, resourceProvider);
                brb.u0(i4);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231099);
                linearLayout.addView(imageView, dve.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                asb.X(textView2, i4, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(hm.L(208.0f));
                textView2.setText(hm.S2(nd6.M0(2131752651, null)));
                linearLayout.addView(textView2, dve.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                asb.X(textView3, i4, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(hm.L(208.0f));
                String str2 = tL_businessChatLink.link;
                r51[] r51VarArr = r51.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(brb.Z(503316480, 503316480, 5, 5));
                textView3.setPadding(hm.L(7.0f), 0, hm.L(7.0f), 0);
                textView3.setOnClickListener(new t(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, dve.t(-2, -2, 49, 17, 0, 17, 17));
                this.k1 = linearLayout;
                linearLayout.setBackground(new qqb(this.k1, this.m1, hm.L(24.0f), getThemedPaint("paintChatActionBackground")));
                this.f1.addView(this.k1, dve.e(-2, -2, 17));
            } else if ((this.Z9 != null && this.f != null && !this.n) || (this.s8 != null && a() != getUserConfig().e() && ((this.s8.contact_require_premium && !getUserConfig().p()) || this.s8.send_paid_messages_stars > e0b.v(this.currentAccount, false).m().amount))) {
                this.h1 = new uq1(this, getParentActivity(), this.currentAccount, this.Z9, this.Ca);
                Wc();
                this.h1.setListener(new em1(this, (byte) 0));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.g1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g1.setGravity(17);
                this.g1.addView(this.h1, dve.e(-2, -2, 17));
                this.f1.addView(this.g1, dve.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.s8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.h1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.h1.setSticker(this.s8.business_intro.sticker);
                }
                Vc();
            } else if (this.h == null) {
                if (this.x4 && this.g4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    nu1 nu1Var2 = this.m1;
                    xv1 xv1Var = this.Ca;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    int L2 = hm.L(18.0f);
                    if (xv1Var != null) {
                        paint = xv1Var.d("paintChatActionBackground");
                    } else {
                        paint = null;
                    }
                    if (paint == null) {
                        paint = brb.T0("paintChatActionBackground");
                    }
                    int i5 = brb.a;
                    linearLayout3.setBackground(new qqb(linearLayout3, nu1Var2, L2, paint));
                    linearLayout3.setPadding(hm.L(16.0f), hm.L(12.0f), hm.L(16.0f), hm.L(12.0f));
                    linearLayout3.setOrientation(1);
                    df0 df0Var = new df0(parentActivity2);
                    if (brb.g1(xv1Var)) {
                        i = brb.Ja;
                    } else {
                        i = brb.Zc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    um8.v(textView4, 1, 15.0f);
                    asb.X(textView4, i, xv1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(hm.L(210.0f));
                    textView4.setText(nd6.M0(2131754233, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    asb.X(textView5, i, xv1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(hm.L(160.0f));
                    textView5.setText(nd6.M0(2131743644, null));
                    linearLayout3.addView(df0Var, dve.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, dve.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, dve.r(-2, -2, 1));
                    TLRPC.Document V = iu6.d0(aec.t0).V("🥳");
                    if (V != null) {
                        gjb d = sq3.d(V.thumbs, brb.c7, 0.2f, false);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        df0Var.o(ep5.b(V), null, "tgs", d, null);
                    }
                    this.f1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!k8() && this.g4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !de2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    nu1 nu1Var3 = this.m1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    k92 k92Var = new k92(parentActivity3, nu1Var3, i2, this.Ca);
                    this.n1 = k92Var;
                    this.f1.addView(k92Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.n1.setStatusText(hm.S2(nd6.M0(2131749160, null)));
                    }
                } else {
                    if (k8() && this.g4 == 0) {
                        str = this.v4 ? nd6.M0(2131747925, null) : nd6.M0(2131747867, null);
                    } else if (this.g4 == 1) {
                        str = nd6.M0(2131747860, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && ye7.L2(user3)) {
                                str = nd6.M0(2131749271, null);
                            }
                        }
                        if (this.g4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = nd6.M0(2131747892, null);
                        }
                    }
                    if (str == null) {
                        this.h1 = new vq1(this, getParentActivity(), this.currentAccount, this.Z9, this.Ca);
                        Wc();
                        this.h1.setListener(new em1(this, (byte) 1));
                        TLRPC.UserFull userFull2 = this.s8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.h1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.h1.setSticker(this.s8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.g1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.g1.setGravity(17);
                        this.g1.addView(this.h1, dve.e(-2, -2, 17));
                        this.f1.addView(this.g1, dve.e(-1, -2, 17));
                        Vc();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.q2 = textView6;
                    textView6.setText(str);
                    this.q2.setTextSize(1, 14.0f);
                    this.q2.setGravity(17);
                    asb.X(this.q2, brb.Zc, getResourceProvider());
                    this.q2.setBackground(new qqb(this.q2, this.m1, hm.L(30.0f), getThemedPaint("paintChatActionBackground")));
                    this.q2.setTypeface(hm.o());
                    this.q2.setPadding(hm.L(9.0f), hm.L(2.0f), hm.L(9.0f), hm.L(3.0f));
                    this.f1.addView(this.q2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.n1 = new k92(getParentActivity(), this.m1, 0, this.Ca);
                int i6 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                k92 k92Var2 = this.n1;
                TLRPC.User user4 = this.f;
                if (i6 == 0) {
                    k92Var2.setStatusText(nd6.a0(null, null, 2131751066, nec.k(user4, true)));
                } else {
                    k92Var2.setStatusText(nd6.a0(null, null, 2131751067, nec.k(user4, true)));
                }
                this.f1.addView(this.n1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final float U6() {
        zv1 zv1Var = this.Ba;
        if (zv1Var != null) {
            this = zv1Var;
        }
        ks1 ks1Var = this.E1;
        if (ks1Var == null) {
            return 0.0f;
        }
        return ks1Var.b;
    }

    public final boolean U7() {
        if (!rha.D0 && !this.Jb) {
            return false;
        }
        return true;
    }

    public final void U8(tv0 tv0Var, String str) {
        if (ye7.t1(this.currentAccount).S2(false)) {
            tv0Var.run();
            getParentActivity();
            m11.p(str);
            return;
        }
        jk.l0(getParentActivity(), this.Ca, str, false, new ho1((byte) 1, tv0Var, this, str));
    }

    public final void U9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = nd6.M0(2131745986, null);
        if (de2.p0(this.e)) {
            i = 2131745990;
        } else {
            i = 2131745991;
        }
        SpannableStringBuilder S2 = hm.S2(nd6.a0(null, null, i, fh3.s(j)));
        if (l.longValue() > 0) {
            str = nd6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        jk.f0(parentActivity, M0, S2, str, nd6.M0(2131751750, null), new fo1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Ua(int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Ua(int):void");
    }

    public final void Ub(View view) {
        String str;
        lm0 lm0Var;
        i15 i15Var;
        bm0 k;
        if (getParentActivity() != null && this.a0 != null) {
            bd bdVar = this.fc;
            if (bdVar == null || !bdVar.c.d(bdVar)) {
                hn2 hn2Var = this.gc;
                if (hn2Var == null) {
                    ooa simpleMenuOverlay = getSimpleMenuOverlay();
                    if (simpleMenuOverlay != null) {
                        k15 k15Var = this.K;
                        if (k15Var != null) {
                            k15 k15Var2 = this.J;
                            if (k15Var2 == null) {
                                k15Var2 = k15Var;
                            }
                            i15 i15Var2 = new i15(k15Var2, k15Var);
                            lm0Var = new lm0(i15Var2, i15Var2, i15Var2);
                            lm0Var.k = true;
                            lm0Var.j = S6();
                            amc amcVar = this.l1;
                            zv1 zv1Var = this.Ba;
                            if (zv1Var == null) {
                                zv1Var = this;
                            }
                            nu1 nu1Var = zv1Var.m1;
                            lm0Var.h = amcVar;
                            lm0Var.i = nu1Var;
                            lm0Var.g = this.F;
                            i15Var = i15Var2;
                        } else {
                            lm0Var = this.M;
                            i15Var = null;
                        }
                        lm0 lm0Var2 = lm0Var;
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                            k = this.actionBar.getMenuGlassColorProvider();
                        } else {
                            k = swd.k(this.Ca);
                        }
                        hn2 hn2Var2 = new hn2(simpleMenuOverlay, lm0Var2, i15Var, k, this.x, (byte) 1);
                        this.gc = hn2Var2;
                        hn2Var = hn2Var2;
                    } else {
                        return;
                    }
                }
                bd bdVar2 = this.fc;
                if (bdVar2 == null || bdVar2.b != view) {
                    bdVar2 = new bd(this.currentAccount, view, hn2Var, this.Ca);
                    this.fc = bdVar2;
                }
                View view2 = bdVar2.b;
                ooa ooaVar = bdVar2.c;
                if (!ooaVar.d(bdVar2) && view2.isAttachedToWindow() && view2.getWidth() != 0) {
                    ArrayList arrayList = bdVar2.N;
                    xc xcVar = bdVar2.E;
                    nc ncVar = bdVar2.y;
                    TL_agent.settings settingsVar = ncVar.d;
                    if (settingsVar != null && !TextUtils.isEmpty(settingsVar.active_provider)) {
                        bdVar2.M = null;
                        if (!TextUtils.equals(bdVar2.F, settingsVar.active_provider)) {
                            bdVar2.F = settingsVar.active_provider;
                            arrayList.clear();
                            bdVar2.H = "";
                            xcVar.a.setText("");
                            bdVar2.k(true);
                        } else if (!TextUtils.isEmpty(bdVar2.H)) {
                            bdVar2.H = "";
                            xcVar.a.setText("");
                            bdVar2.k(true);
                        } else if (bdVar2.G.isEmpty() && !bdVar2.K) {
                            bdVar2.k(true);
                        }
                        ArrayList arrayList2 = bdVar2.Q;
                        arrayList2.clear();
                        TL_agent.settings settingsVar2 = ncVar.d;
                        ArrayList e = ncVar.e(bdVar2.F);
                        if (settingsVar2 != null && !TextUtils.isEmpty(settingsVar2.model)) {
                            TL_agent.agentModel f = bd.f(settingsVar2.model, arrayList);
                            if (f == null) {
                                f = bd.f(settingsVar2.model, e);
                            }
                            if (f == null) {
                                f = new TL_agent.agentModel();
                                f.id = settingsVar2.model;
                                if (TextUtils.isEmpty(settingsVar2.model_name)) {
                                    str = settingsVar2.model;
                                } else {
                                    str = settingsVar2.model_name;
                                }
                                f.name = str;
                                f.effort_supported = settingsVar2.effort_supported;
                            }
                            arrayList2.add(f);
                        }
                        int size = e.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = e.get(i);
                            i++;
                            TL_agent.agentModel agentmodel = (TL_agent.agentModel) obj;
                            if (arrayList2.size() >= 4) {
                                break;
                            } else if (bd.f(agentmodel.id, arrayList2) == null) {
                                arrayList2.add(agentmodel);
                            }
                        }
                        xcVar.c();
                        xcVar.d(false);
                        xcVar.b.x0(0);
                        ooaVar.setOnClosed(null);
                        ooaVar.e(bdVar2, null, bdVar2.f);
                    }
                }
            }
        }
    }

    public final void Uc() {
        int i;
        ds1 ds1Var = this.n3;
        if (ds1Var == null) {
            return;
        }
        ds1Var.setTranslationX(o7() / 2.0f);
        this.n3.setTranslationY((((this.A0.getTranslationY() + this.Q9) + this.X9) - hm.L(4.0f)) + hm.L(28.0f));
        float i2 = Utilities.i(hm.x1(this.X9, -this.n3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.n3.setAlpha(this.x3 * i2);
        ds1 ds1Var2 = this.n3;
        if (this.x3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        ds1Var2.setVisibility(i);
        float R1 = hm.R1(0.5f, 1.0f, i2);
        this.n3.setScaleX(R1);
        this.n3.setScaleY(R1);
    }

    public final boolean V4() {
        boolean z;
        TLRPC.ChatFull chatFull = this.r8;
        if (chatFull != null && chatFull.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            hm.t1(getParentActivity().getCurrentFocus());
            j66.o1(this, this.S1, this.T1, this.l6, false);
        }
        return z;
    }

    public final int V6(s67 s67Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        bd2 bd2Var = this.J9;
        if (bd2Var == null) {
            bd2 bd2Var2 = new bd2(getParentActivity(), this.currentAccount, true, this.ab, this.Ca);
            this.J9 = bd2Var2;
            bd2Var = bd2Var2;
        }
        if (this.e == null && !nec.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        bd2Var.f6 = z2;
        bd2 bd2Var3 = this.J9;
        int i = this.g4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        bd2Var3.h6 = z3;
        if (i == 3 && this.nb) {
            z4 = true;
        } else {
            z4 = false;
        }
        bd2Var3.i6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        bd2Var3.j6 = z5;
        if (de2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        bd2Var3.k6 = z6;
        this.J9.W6 = S7();
        this.J9.X6 = f8();
        this.J9.Y6 = e8();
        return this.J9.r0(s67Var, (n67) this.P6.f(s67Var.c1()), z);
    }

    public final boolean V7() {
        if (!de2.c0(this.e) || this.x4) {
            if (de2.p0(this.e) && c() == 0 && !this.i4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void V8(java.lang.String r9, defpackage.s67 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.V8(java.lang.String, s67, boolean):void");
    }

    public final void V9(long j, long j2) {
        e0b.v(this.currentAccount, false).z(j, j2, new sn1(this, j, j2, (byte) 0));
    }

    public final boolean Va(TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline) {
        if (this.x8 != 0 && !tL_inlineButtonTypeSwitchInline.same_peer && this.parentLayout != null) {
            String str = "@" + this.f.username + " " + tL_inlineButtonTypeSwitchInline.query;
            if (this.x8 == this.l6) {
                this.x8 = 0L;
                this.a0.setFieldText(str);
                return true;
            }
            getMediaDataController().U1(this.x8, 0L, str, null, null, null, null, 0L, false, false, null);
            if (this.parentLayout.getFragmentStack().size() > 1) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if ((eVar instanceof zv1) && ((zv1) eVar).l6 == this.x8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = fh3.B(this.x8);
                long j = this.x8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = fh3.D(j);
                    long j2 = this.x8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                B4();
                presentFragment(new zv1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void Vb() {
        if (getParentActivity() == null) {
            return;
        }
        d41.b0(this).t(nd6.M0(2131743456, null), this.Ca).j();
    }

    public final void Vc() {
        boolean z;
        int i;
        int indexOf;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.UserFull userFull;
        if (a() != getUserConfig().e() && (userFull = this.s8) != null && userFull.business_intro != null && ((!userFull.contact_require_premium || getUserConfig().p()) && this.s8.send_paid_messages_stars <= 0)) {
            z = true;
        } else {
            z = false;
        }
        if (this.g1 != null) {
            if (z && this.i1 == null) {
                wq1 wq1Var = new wq1(this, getResourceProvider(), getParentActivity());
                this.i1 = wq1Var;
                s1f.b(wq1Var, 0.02f, 1.2f);
                this.i1.setOnClickListener(new lm1(this, (byte) 14));
            }
            wq1 wq1Var2 = this.i1;
            if (wq1Var2 != null) {
                if (!z) {
                    wq1Var2.setVisibility(8);
                    return;
                }
                wq1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.s8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.s8.business_intro.title)) {
                    i = 2131749223;
                } else {
                    i = 2131749224;
                }
                String a0 = nd6.a0(null, null, i, nec.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    vu8 vu8Var = new vu8(a0.substring(indexOf2, indexOf));
                    if (vu8Var.c != -1) {
                        vu8Var.c = -1;
                        vu8Var.invalidateSelf();
                    }
                    vu8Var.a(503316480);
                    vu8Var.setBounds(0, 0, vu8Var.getIntrinsicWidth(), hm.L(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(vu8Var), indexOf2, indexOf, 33);
                }
                this.i1.setCustomText(spannableStringBuilder);
                this.i1.setOverrideTextMaxWidth(ei5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.i1.getParent() != null && (!z || this.i1.getParent() != this.g1)) {
                    ((ViewGroup) this.i1.getParent()).removeView(this.i1);
                }
                if (z) {
                    ViewParent parent = this.i1.getParent();
                    LinearLayout linearLayout = this.g1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.i1, dve.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    public final void W4() {
        bd2 bd2Var;
        yt1 yt1Var;
        int i;
        if (!this.Jc && this.U3 && this.A0.H && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof bd2) {
                        bd2Var = (bd2) childAt;
                        if (bd2Var.getMessageObject() != null && bd2Var.getMessageObject().k != null && bd2Var.getMessageObject().k.video_processing_pending) {
                            if (bd2Var.getCurrentPosition() != null) {
                                if (bd2Var.getMessageObject() != null && (bd2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = bd2Var.getCurrentPosition().l;
                                    if (bd2Var.getMessageObject().O3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            bd2Var.getLocationInWindow(iArr);
                            float timeY = bd2Var.getTimeY() + iArr[1];
                            if (timeY >= hm.L(240.0f) && timeY <= (hm.q.y - hm.L(25.0f)) - hm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    bd2Var = null;
                    break;
                }
            }
            if (bd2Var != null) {
                this.Jc = true;
                yt1 yt1Var2 = new yt1(this, getParentActivity());
                yt1Var2.q(true);
                yt1Var2.L = Layout.Alignment.ALIGN_CENTER;
                yt1Var2.d = 3500L;
                yt1Var2.U = true;
                yt1Var2.e = true;
                yt1Var2.h = hm.L(150.0f);
                yt1Var2.r(8.0f);
                this.Q1 = yt1Var2;
                yt1Var2.u(nd6.M0(2131743221, null));
                this.Q1.l(this.L);
                this.m1.addView(this.Q1, dve.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                bd2Var.getLocationInWindow(iArr);
                this.R1 = bd2Var.getTimeY() + iArr[1];
                this.Q1.setTranslationY(((-yt1Var.getTop()) - hm.L(120.0f)) + this.R1);
                this.Q1.p(0.0f, (bd2Var.N9 / 2.0f) + (-hm.L(16.0f)) + iArr[0] + bd2Var.P9);
                this.Q1.w();
                return;
            }
            hm.r(new mz(this, (byte) 11));
            hm.d3(new mz(this, (byte) 11), 2000L);
        }
    }

    public final void W5() {
        if (this.X3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.g4;
        if (i == 3) {
            tL_message.message = nd6.M0(2131745590, null);
        } else if (i == 9) {
            tL_message.message = nd6.M0(2131742492, null);
        } else {
            tL_message.message = nd6.M0(2131752620, null);
        }
        tL_message.id = 0;
        s67 s67Var = new s67(this.currentAccount, tL_message, false, false);
        this.X3 = s67Var;
        s67Var.D = 10;
        s67Var.U = 1;
    }

    public final boolean W7() {
        return nec.w(this.f);
    }

    public final void W8(String str) {
        o.c(str, this.currentAccount, this.m1, null, this.Ca);
    }

    public final void W9(ArrayList arrayList) {
        m4c m4cVar;
        if (arrayList != null && (m4cVar = this.g2) != null && m4cVar.U) {
            for (int i = 0; i < arrayList.size(); i++) {
                s67 s67Var = (s67) arrayList.get(i);
                if (s67Var != null && s67Var.D == 36) {
                    TLRPC.MessageMedia n1 = s67.n1(s67Var.k);
                    ConcurrentHashMap concurrentHashMap = r3d.a;
                    if (n1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!s67Var.U2) {
                            s67Var.U2 = true;
                            s67Var.n0(null);
                        }
                    }
                }
                if (s67Var != null && s67Var.P2() && !s67Var.O3() && s67Var.c1() != 0 && !s67Var.U2) {
                    s67Var.U2 = true;
                    s67Var.n0(null);
                }
            }
        }
    }

    public final void Wa(int i, s67 s67Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = nd6.u(s67Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(s67Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        s67 s67Var2 = new s67(this.currentAccount, tL_message, false, false);
        s67Var2.D = 10;
        s67Var2.U = 1;
        s67Var2.l0 = true;
        s67Var2.m1 = s7(s67Var.X);
        this.D0.Q.add(i, s67Var2);
    }

    public final void Wb(bd2 bd2Var) {
        if (getParentActivity() != null && bd2Var != null && bd2Var.M9 != null && bd2Var.getPrimaryMessageObject() != null && bd2Var.getPrimaryMessageObject().k != null && bd2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().Y3.getBoolean("bizbothint", false)) {
            getMessagesController().Y3.edit().putBoolean("bizbothint", true).apply();
            if (!this.Gb) {
                this.Gb = true;
                if (this.O1 != null) {
                    return;
                }
                ei5 ei5Var = new ei5(getParentActivity(), 3);
                ei5Var.q(true);
                ei5Var.L = Layout.Alignment.ALIGN_NORMAL;
                ei5Var.d = -1L;
                ei5Var.U = true;
                ei5Var.e = true;
                ei5Var.j(true);
                ei5Var.r(8.0f);
                this.O1 = ei5Var;
                ei5Var.u(hm.S2(nd6.M0(2131748320, null)));
                this.O1.l(this.L);
                ei5 ei5Var2 = this.O1;
                ei5Var2.h = ei5.a(ei5Var2.getText(), this.O1.getTextPaint());
                this.m1.addView(this.O1, dve.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.m1.post(new vj1(this, bd2Var, (byte) 6));
            }
        }
    }

    public final void Wc() {
        boolean z;
        int i;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        String a0;
        if (this.h1 == null) {
            return;
        }
        String str = null;
        if (de2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().v1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !de2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = nd6.a0(null, null, 2131743970, fh3.s(-j2), nd6.E(j, ','));
                } else {
                    a0 = nd6.a0(null, null, 2131743953, fh3.s(-j2));
                }
                SpannableStringBuilder Q2 = hm.Q2(h2b.U0(a0, 1.0f, null));
                if (i2 > 0) {
                    str = nd6.M0(2131748194, null);
                }
                this.h1.b(true, true, Q2, str, new View.OnClickListener(this) {
                    public final zv1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        zv1 zv1Var = this.b;
                        switch (b) {
                            case 0:
                                zv1Var.J9(j3);
                                return;
                            default:
                                zv1Var.K9(j3);
                                return;
                        }
                    }
                });
                return;
            }
            this.h1.b(false, false, null, null, null);
        } else if (a() != getUserConfig().e()) {
            TLRPC.UserFull userFull = this.s8;
            if (userFull != null) {
                if (userFull.contact_require_premium) {
                    cb2 cb2Var = this.h1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().N3()) {
                        i = 2131748303;
                    } else {
                        i = 2131748304;
                    }
                    cb2Var.b(z2, false, hm.S2(nd6.a0(null, null, i, fh3.s(this.l6))), nd6.M0(2131748260, null), new x10((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    cb2 cb2Var2 = this.h1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cb2Var2.b(z, false, hm.Q2(h2b.U0(nd6.a0(null, null, 2131748302, fh3.s(this.l6), nd6.E(this.s8.send_paid_messages_stars, ',')), 1.0f, null)), nd6.M0(2131748194, null), new View.OnClickListener(this) {
                        public final zv1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            zv1 zv1Var = this.b;
                            switch (b) {
                                case 0:
                                    zv1Var.J9(j32);
                                    return;
                                default:
                                    zv1Var.K9(j32);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
            this.h1.b(false, false, null, null, null);
        } else {
            this.h1.b(false, false, null, null, null);
        }
    }

    @Override
    public final void X(float f, int i) {
        if (i == 2 && f == 0.0f) {
            jj8 jj8Var = this.Bd;
            if (jj8Var != null) {
                this.m1.removeView(jj8Var);
                this.Bd = null;
            }
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.q1();
            }
        }
    }

    public final void X4(boolean z) {
        if (this.f7 == 0) {
            if (z && !this.g7.isEmpty()) {
                this.f7 = System.currentTimeMillis();
            } else {
                this.f7 = 1L;
            }
            h8();
            wr1 wr1Var = this.A0;
            if (wr1Var != null) {
                wr1Var.invalidate();
            }
        }
    }

    public final void X5() {
        if (this.Y3 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = nd6.M0(2131742493, null);
        tL_message.id = 0;
        s67 s67Var = new s67(this.currentAccount, tL_message, false, false);
        this.Y3 = s67Var;
        s67Var.D = 10;
        s67Var.U = 1;
    }

    public final u7a X6() {
        ?? obj = new Object();
        int i = this.g4;
        if (i == 9) {
            obj.b = this.Ra;
        }
        if (i == 5) {
            String str = this.f4;
            int e7 = e7();
            obj.c = str;
            obj.a = e7;
        }
        return new u7a(obj);
    }

    public final boolean X7() {
        if (this.g4 == 1) {
            return true;
        }
        return false;
    }

    public final void X8(String str) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", rw2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void X9() {
        this.R4 = true;
        if (this.E6) {
            nh7 messagesStorage = getMessagesStorage();
            messagesStorage.a.c(new n40(messagesStorage, c(), this.l6, new co1(this, (byte) 1), (byte) 11));
            return;
        }
        nh7 messagesStorage2 = getMessagesStorage();
        TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions = new TLRPC.TL_messages_getUnreadMentions();
        tL_messages_getUnreadMentions.peer = getMessagesController().k1(this.l6);
        tL_messages_getUnreadMentions.limit = 1;
        if (this.x4) {
            tL_messages_getUnreadMentions.top_msg_id = (int) this.s4;
            tL_messages_getUnreadMentions.flags |= 1;
        }
        tL_messages_getUnreadMentions.add_offset = this.D6 - 1;
        getConnectionsManager().sendRequest(tL_messages_getUnreadMentions, new qm(this, messagesStorage2, (byte) 15));
    }

    public final void Xa(Bundle bundle, s67 s67Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && de2.V(chat) && !de2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().N0(Long.valueOf(this.e.linked_monoforum_id)) != null && !de2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                ye7 messagesController = getMessagesController();
                TLRPC.Chat chat3 = this.e;
                long j = chat3.id;
                long j2 = chat3.linked_monoforum_id;
                ConcurrentHashMap concurrentHashMap = messagesController.f;
                concurrentHashMap.put(Long.valueOf(j), Long.valueOf(j2));
                concurrentHashMap.put(Long.valueOf(j2), Long.valueOf(j));
                bundle.putLong("reply_to_channel_direct", -this.e.linked_monoforum_id);
                return;
            }
        }
        TLRPC.Message message = s67Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = fh3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final void Xb(boolean z, boolean z2) {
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
        if (this.J0 != null && Z7()) {
            TLRPC.Chat chat = this.e;
            if (!chat.in_news && de2.r0(chat)) {
                i3 = brb.Ji;
            } else {
                i3 = brb.Fi;
            }
            this.K0 = i3;
            this.J0.setProgressColor(getThemedColor(i3));
        }
        Object tag = this.J0.getTag();
        if (z) {
            if (tag != null) {
                return;
            }
        } else if (tag == null) {
            return;
        }
        AnimatorSet animatorSet = this.W0;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.W0 = null;
        }
        RadialProgressView radialProgressView = this.J0;
        if (z) {
            num = 1;
        }
        radialProgressView.setTag(num);
        int i4 = 0;
        float f8 = 0.1f;
        if (z2) {
            this.W0 = new AnimatorSet();
            if (z) {
                this.J0.setVisibility(0);
                AnimatorSet animatorSet2 = this.W0;
                ss1 ss1Var = this.E0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ss1Var, property, 0.1f);
                ss1 ss1Var2 = this.E0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ss1Var2, property2, 0.1f);
                ss1 ss1Var3 = this.E0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ss1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.J0, property, 1.0f), ObjectAnimator.ofFloat(this.J0, property2, 1.0f), ObjectAnimator.ofFloat(this.J0, property3, 1.0f));
                this.W0.setStartDelay(200L);
            } else {
                if (this.F0) {
                    view = this.G0;
                } else {
                    view = this.E0;
                }
                view.setVisibility(0);
                AnimatorSet animatorSet3 = this.W0;
                RadialProgressView radialProgressView2 = this.J0;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(radialProgressView2, property4, 0.1f);
                RadialProgressView radialProgressView3 = this.J0;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(radialProgressView3, property5, 0.1f);
                RadialProgressView radialProgressView4 = this.J0;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(radialProgressView4, property6, 0.0f), ObjectAnimator.ofFloat(view, property4, 1.0f), ObjectAnimator.ofFloat(view, property5, 1.0f), ObjectAnimator.ofFloat(view, property6, 1.0f));
            }
            this.W0.addListener(new y7((byte) 14, this, z));
            this.W0.setDuration(150L);
            this.W0.start();
            return;
        }
        RadialProgressView radialProgressView5 = this.J0;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        radialProgressView5.setVisibility(i);
        RadialProgressView radialProgressView6 = this.J0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.1f;
        }
        radialProgressView6.setScaleX(f);
        RadialProgressView radialProgressView7 = this.J0;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.1f;
        }
        radialProgressView7.setScaleY(f2);
        this.J0.setAlpha(1.0f);
        ss1 ss1Var4 = this.E0;
        if (!z && !this.F0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        ss1Var4.setVisibility(i2);
        n86 n86Var = this.G0;
        if (z || !this.F0) {
            i4 = 4;
        }
        n86Var.setVisibility(i4);
        ss1 ss1Var5 = this.E0;
        if (!z && !this.F0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        ss1Var5.setScaleX(f3);
        n86 n86Var2 = this.G0;
        if (!z && this.F0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        n86Var2.setScaleX(f4);
        ss1 ss1Var6 = this.E0;
        if (!z && !this.F0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        ss1Var6.setScaleY(f5);
        n86 n86Var3 = this.G0;
        if (!z && this.F0) {
            f8 = 1.0f;
        }
        n86Var3.setScaleY(f8);
        ss1 ss1Var7 = this.E0;
        if (!z && !this.F0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        ss1Var7.setAlpha(f6);
        n86 n86Var4 = this.G0;
        if (!z && this.F0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        n86Var4.setAlpha(f7);
    }

    public final void Xc(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Xc(boolean):void");
    }

    public final void Y4(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        s67 s67Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        s67 s67Var2 = this.H5;
        if (s67Var2 != null && (message = s67Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.x5 != null && s67Var2 != null) {
            int i = s67Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.Y5) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            hm.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (w67.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                }
                if (z) {
                    this.Y5 = null;
                    ns1 ns1Var = this.a0;
                    if (ns1Var != null) {
                        ns1Var.M3 = null;
                        ns1Var.N3 = true;
                    }
                    w67 w67Var = this.x5;
                    if (w67Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = ns1Var.getFieldText();
                        s67 s67Var3 = this.F5;
                        if (s67Var3 == this.m4) {
                            s67Var = null;
                        } else {
                            s67Var = s67Var3;
                        }
                        w67Var.e(i2, null, fieldText, s67Var, this.D5, this.H5);
                    }
                    B6();
                    D6();
                }
            }
        }
    }

    public final boolean Y5(android.view.View r91, boolean r92, boolean r93, float r94, float r95, boolean r96, boolean r97, boolean r98) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Y5(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public boolean Y7() {
        if (this.m1.getKeyboardHeight() > hm.L(20.0f)) {
            return true;
        }
        return false;
    }

    public final void Y8(TLRPC.ReactionCount reactionCount) {
        M5(true);
        iz9.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Ca);
    }

    public final void Y9(boolean z) {
        TLRPC.Chat chat;
        if (this.Fa == null && (chat = this.e) != null && de2.k(chat) && this.a0 != null && !de2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers M1 = getMessagesController().M1(this.l6, false);
            this.Fa = M1;
            if (M1 != null) {
                this.a0.N2(false, z);
            }
        }
    }

    public final boolean Ya(View view, RectF rectF) {
        if (rectF != null && this.A0 != null && view != null) {
            RectF rectF2 = this.xc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void Yb(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = nd6.M0(2131752662, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131752663, null);
        alertDialog$Builder.j(nd6.M0(2131751339, null), new te(runnable, (byte) 5));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, getResourceProvider());
        }
    }

    public final void Yc() {
        s67 s67Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                wr1 wr1Var = this.A0;
                if (wr1Var != null) {
                    int childCount = wr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.A0.getChildAt(i);
                        if (childAt instanceof bd2) {
                            s67Var = ((bd2) childAt).getMessageObject();
                        } else {
                            s67Var = null;
                        }
                        if (s67Var != null && s67Var.e1() < 0) {
                            long j = s67Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.z();
                return;
            }
            s67 s67Var2 = SecretMediaViewer.d().g0;
            if (s67Var2 != null && !s67Var2.N3()) {
                MediaController.z();
                s67Var2.e1();
            }
        }
    }

    public final void Z4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Z4():void");
    }

    public final int Z6(defpackage.s67 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.Z6(s67):int");
    }

    public final boolean Z7() {
        if (de2.V(this.e) && !k8() && this.g4 == 0 && getMessagesController().F3()) {
            return true;
        }
        return false;
    }

    public final void Z8(bd2 bd2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        int i;
        bw5 J = bw5.J(this, bd2Var);
        ex9 ex9Var = new ex9(getParentActivity(), this.Ca);
        J.p = new dn1(ex9Var, (byte) 0);
        if (z && getMessagesController().m4.v0.f) {
            J.b(2131231279, nd6.M0(2131742616, null), new hm1(this, str, (byte) 4), false);
        }
        boolean z2 = true;
        J.b(2131232109, nd6.M0(2131742771, null), new mn1(this, ex9Var, str, (byte) 1), false);
        if (z) {
            J.b(2131232360, nd6.M0(2131742562, null), new hm1(this, str, (byte) 5), false);
            J.j();
            TLRPC.User user = userArr[0];
            if (user != null) {
                int i2 = this.currentAccount;
                long j = user.id;
                vj1 vj1Var = new vj1(this, userArr, (byte) 7);
                TLObject c2 = ye7.t1(i2).c2(j);
                boolean z3 = c2 instanceof TLRPC.User;
                if (!(c2 instanceof TLRPC.Chat) || !de2.V((TLRPC.Chat) c2)) {
                    z2 = false;
                }
                if (z3) {
                    i = 2131743166;
                } else if (z2) {
                    i = 2131743180;
                } else {
                    i = 2131743173;
                }
                J.m(c2, nd6.M0(i, null), vj1Var);
            } else {
                J.o(13, -1, nd6.M0(2131742817, null));
            }
        }
        ex9Var.e(J);
        ex9Var.f(bd2Var, characterStyle, null, false);
        showDialog(ex9Var);
    }

    public final void Z9(s67 s67Var, boolean z, boolean z2) {
        if (s67Var != null && s67Var.q4()) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = s67Var.R0;
            tL_messages_clickSponsoredMessage.media = z;
            tL_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tL_messages_clickSponsoredMessage, null);
        }
    }

    public final void Za() {
        int i;
        this.V4.clear();
        this.X4.clear();
        this.Z4 = 0;
        this.d5 = 0;
        this.e5 = 0;
        hd(0, true);
        iu6 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.r8;
        if (chatFull == null) {
            i = 0;
        } else {
            i = chatFull.pinned_msg_id;
        }
        mediaDataController.T0(0, i, a);
        this.f5 = true;
        id();
    }

    public final void Zb(int i) {
        int i2;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            mk9.p(textPaint, hm.L(15.0f));
            int i3 = 0;
            SpannableStringBuilder S2 = hm.S2(nd6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, hm.L(120.0f), TextUtils.TruncateAt.END)));
            if (i == 2131752401) {
                i3 = 2131623980;
            } else if (i == 2131752208) {
                i3 = 2131623984;
            } else if (i == 2131752356) {
                i3 = 2131624054;
            } else if (i == 2131752278) {
                i3 = 2131624060;
            }
            if (i3 != 0) {
                d41 b0 = d41.b0(this);
                b0.getClass();
                hg8 hg8Var = new hg8(b0.X(), b0.c, null, S2);
                hg8Var.c.f(i3, 24, 24, null);
                v31 b = b0.b(hg8Var, 1780);
                b.l = true;
                z21 z21Var = b.e;
                z21Var.pillStyle = true;
                z21Var.f();
                b.a = 1313167187;
                b.j();
                return;
            }
            if (i == 2131752247) {
                i2 = 2131232460;
            } else if (i == 2131752464) {
                i2 = 2131232451;
            } else {
                i2 = 2131232452;
            }
            Drawable mutate = getParentActivity().getResources().getDrawable(i2).mutate();
            d41 b02 = d41.b0(this);
            b02.getClass();
            v31 b2 = b02.b(new hg8(b02.X(), b02.c, mutate, S2), 1780);
            b2.l = true;
            z21 z21Var2 = b2.e;
            z21Var2.pillStyle = true;
            z21Var2.f();
            b2.a = 1313167187;
            b2.j();
        }
    }

    public final void Zc(s67 s67Var, boolean z) {
        if (this.D0 == null) {
            return;
        }
        getNotificationCenter().d(new ec7(this, s67Var, z, (byte) 9));
    }

    public long a() {
        return this.l6;
    }

    public final void a5(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        be2 be2Var = this.o8;
        if (be2Var != null && (((str = this.y8) != null || this.z8) && this.f6)) {
            aoc.l(this.e, str, this.q8, Boolean.valueOf(!be2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.y8 = null;
            this.z8 = false;
            return;
        }
        if (this.y8 != null && z && (chatFull = this.r8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            ht2.v(null, 2131748635, d41.b0(this), 2131624080, 36);
            this.y8 = null;
        }
        this.p8 = !this.f6;
    }

    public final kg8 a6(View view, lj1 lj1Var) {
        lm0 lm0Var;
        i15 i15Var;
        bm0 k;
        ooa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        k15 k15Var = this.K;
        if (k15Var != null) {
            k15 k15Var2 = this.J;
            if (k15Var2 == null) {
                k15Var2 = k15Var;
            }
            i15 i15Var2 = new i15(k15Var2, k15Var);
            lm0Var = new lm0(i15Var2, i15Var2, i15Var2);
            lm0Var.k = true;
            lm0Var.j = S6();
            amc amcVar = this.l1;
            zv1 zv1Var = this.Ba;
            if (zv1Var == null) {
                zv1Var = this;
            }
            nu1 nu1Var = zv1Var.m1;
            lm0Var.h = amcVar;
            lm0Var.i = nu1Var;
            lm0Var.g = this.F;
            i15Var = i15Var2;
        } else {
            lm0Var = this.M;
            i15Var = null;
        }
        lm0 lm0Var2 = lm0Var;
        if (lm0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = swd.k(this.Ca);
        }
        return new kg8(getParentActivity(), view, lj1Var, simpleMenuOverlay, lm0Var2, i15Var, k, this.x, this.Ca);
    }

    public final boolean a8() {
        if (this.e != null) {
            return getMessagesController().n2(this.e);
        }
        ye7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.s8;
        messagesController.getClass();
        return ye7.R2(userFull);
    }

    public final void a9(Object[] objArr, p7b p7bVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                d41 d41Var = new d41(p7bVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744469;
                } else {
                    i = 2131744470;
                }
                v31 q = d41Var.q(document, nd6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final cr1 aa(bd2 bd2Var, CharacterStyle characterStyle) {
        l11 l11Var = this.sc;
        if (l11Var != null) {
            l11Var.a(true);
            this.sc = null;
        }
        if (characterStyle != null && bd2Var != null && bd2Var.getMessageObject() != null) {
            cr1 cr1Var = new cr1(this, bd2Var.getMessageObject().e1(), characterStyle, bd2Var, (byte) 0);
            this.sc = cr1Var;
            return cr1Var;
        }
        this.sc = null;
        return null;
    }

    public final void ab(s67 s67Var) {
        if (s67Var == this.Ec) {
            this.Ec = null;
            Ad(true);
            return;
        }
        ve7 O1 = getMessagesController().O1(this.l6);
        if (O1 != null) {
            O1.a.remove(s67Var);
        }
    }

    public final void ac() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = de2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (de2.N(chat2)) {
                    xd5 xd5Var = new xd5(a());
                    xd5Var.m0 = this;
                    presentFragment(xd5Var);
                    return;
                }
                return;
            } else if (de2.w(1, chat2)) {
                wi1 wi1Var = new wi1(a());
                wi1Var.m0 = this;
                presentFragment(wi1Var);
                return;
            } else {
                return;
            }
        }
        this.za = new uf2(this, this.Ca);
        this.A0.setOnInterceptTouchListener(new rn0((byte) 24));
        Ib(this.m1, false);
        showDialog(this.za, new km1(this, (byte) 1));
    }

    public final void ad(s67 s67Var, boolean z) {
        s67 s67Var2;
        if (this.D0 != null && this.fragmentView != null) {
            n67 n67Var = (n67) this.P6.f(s67Var.c1());
            if (n67Var != null) {
                ArrayList arrayList = n67Var.d;
                yr1 yr1Var = this.B0;
                if (yr1Var != null) {
                    yr1Var.U(n67Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((s67) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((s67) arrayList.get(i)).H = true;
                    }
                }
                this.D0.J(true);
                return;
            }
            s67 s67Var3 = (s67) this.G6[0].get(s67Var.e1());
            if (z) {
                s67Var.M1 = true;
                s67Var.H = true;
            }
            if (this.D0.O) {
                zj6 zj6Var = this.Ib;
                if (zj6Var != null) {
                    s67Var2 = (s67) zj6Var.f(s67Var.e1());
                } else {
                    s67Var2 = null;
                }
                int indexOf = this.D0.Q.indexOf(s67Var2);
                if (s67Var2 != null && z) {
                    s67Var2.M1 = true;
                    s67Var2.H = true;
                }
                if (indexOf >= 0) {
                    iu1 iu1Var = this.D0;
                    iu1Var.g(iu1Var.K + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.M6.indexOf(s67Var3);
            if (indexOf2 >= 0) {
                iu1 iu1Var2 = this.D0;
                iu1Var2.g(iu1Var2.K + indexOf2);
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.og));
        hashSet.add(Integer.valueOf(brb.K5));
        hashSet.add(Integer.valueOf(brb.A5));
        hashSet.add(Integer.valueOf(brb.q5));
        hashSet.add(Integer.valueOf(brb.i5));
        hashSet.add(Integer.valueOf(brb.h5));
        hashSet.add(Integer.valueOf(brb.X9));
        hashSet.add(Integer.valueOf(brb.da));
        hashSet.add(Integer.valueOf(brb.oa));
        hashSet.add(Integer.valueOf(brb.ia));
        hashSet.add(Integer.valueOf(brb.na));
        hashSet.add(Integer.valueOf(brb.ma));
        hashSet.add(Integer.valueOf(brb.la));
        hashSet.add(Integer.valueOf(brb.ka));
        hashSet.add(Integer.valueOf(brb.ja));
        hashSet.add(Integer.valueOf(brb.cd));
        hashSet.add(Integer.valueOf(brb.gg));
        hashSet.add(Integer.valueOf(brb.ae));
        hashSet.add(Integer.valueOf(brb.Zd));
        hashSet.add(Integer.valueOf(brb.J6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.yf));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.uf));
        hashSet.add(Integer.valueOf(brb.wf));
        hashSet.add(Integer.valueOf(brb.vf));
        hashSet.add(Integer.valueOf(brb.Je));
        hashSet.add(Integer.valueOf(brb.kg));
        hashSet.add(Integer.valueOf(brb.Ol));
        hashSet.add(Integer.valueOf(brb.nf));
        hashSet.add(Integer.valueOf(brb.Ve));
        hashSet.add(Integer.valueOf(brb.t7));
        hashSet.add(Integer.valueOf(brb.w7));
        hashSet.add(Integer.valueOf(brb.yj));
        hashSet.add(Integer.valueOf(brb.xj));
        hashSet.add(Integer.valueOf(brb.zf));
        hashSet.add(Integer.valueOf(brb.Sf));
        hashSet.add(Integer.valueOf(brb.ag));
        hashSet.add(Integer.valueOf(brb.Se));
        hashSet.add(Integer.valueOf(brb.Tf));
        hashSet.add(Integer.valueOf(brb.Pe));
        hashSet.add(Integer.valueOf(brb.Ne));
        hashSet.add(Integer.valueOf(brb.Le));
        hashSet.add(Integer.valueOf(brb.Ke));
        hashSet.add(Integer.valueOf(brb.v9));
        hashSet.add(Integer.valueOf(brb.u9));
        hashSet.add(Integer.valueOf(brb.q9));
        hashSet.add(Integer.valueOf(brb.p9));
        hashSet.add(Integer.valueOf(brb.o9));
        hashSet.add(Integer.valueOf(brb.k9));
        hashSet.add(Integer.valueOf(brb.m9));
        hashSet.add(Integer.valueOf(brb.i9));
        hashSet.add(Integer.valueOf(brb.j9));
        hashSet.add(Integer.valueOf(brb.a9));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.U8));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.Ib));
        hashSet.add(Integer.valueOf(brb.od));
        hashSet.add(Integer.valueOf(brb.Ob));
        hashSet.add(Integer.valueOf(brb.Bd));
        hashSet.add(Integer.valueOf(brb.ha));
        hashSet.add(Integer.valueOf(brb.ga));
        hashSet.add(Integer.valueOf(brb.fa));
        hashSet.add(Integer.valueOf(brb.ea));
        hashSet.add(Integer.valueOf(brb.Gc));
        hashSet.add(Integer.valueOf(brb.hf));
        hashSet.add(Integer.valueOf(brb.Ic));
        hashSet.add(Integer.valueOf(brb.Hc));
        hashSet.add(Integer.valueOf(brb.kf));
        hashSet.add(Integer.valueOf(brb.jf));
        hashSet.add(Integer.valueOf(brb.md));
        hashSet.add(Integer.valueOf(brb.af));
        hashSet.add(Integer.valueOf(brb.ld));
        hashSet.add(Integer.valueOf(brb.Ze));
        hashSet.add(Integer.valueOf(brb.Hb));
        hashSet.add(Integer.valueOf(brb.Fc));
        hashSet.add(Integer.valueOf(brb.Gb));
        hashSet.add(Integer.valueOf(brb.Ec));
        hashSet.add(Integer.valueOf(brb.Ld));
        hashSet.add(Integer.valueOf(brb.Rb));
        hashSet.add(Integer.valueOf(brb.Ce));
        hashSet.add(Integer.valueOf(brb.Be));
        hashSet.add(Integer.valueOf(brb.Cc));
        hashSet.add(Integer.valueOf(brb.Ae));
        hashSet.add(Integer.valueOf(brb.Bc));
        hashSet.add(Integer.valueOf(brb.ze));
        hashSet.add(Integer.valueOf(brb.Ac));
        hashSet.add(Integer.valueOf(brb.ye));
        hashSet.add(Integer.valueOf(brb.zc));
        hashSet.add(Integer.valueOf(brb.xe));
        hashSet.add(Integer.valueOf(brb.yc));
        hashSet.add(Integer.valueOf(brb.we));
        hashSet.add(Integer.valueOf(brb.xc));
        hashSet.add(Integer.valueOf(brb.ve));
        hashSet.add(Integer.valueOf(brb.wc));
        hashSet.add(Integer.valueOf(brb.ue));
        hashSet.add(Integer.valueOf(brb.vc));
        hashSet.add(Integer.valueOf(brb.te));
        hashSet.add(Integer.valueOf(brb.uc));
        hashSet.add(Integer.valueOf(brb.se));
        hashSet.add(Integer.valueOf(brb.tc));
        hashSet.add(Integer.valueOf(brb.re));
        hashSet.add(Integer.valueOf(brb.sc));
        hashSet.add(Integer.valueOf(brb.qe));
        hashSet.add(Integer.valueOf(brb.rc));
        hashSet.add(Integer.valueOf(brb.pe));
        hashSet.add(Integer.valueOf(brb.qc));
        hashSet.add(Integer.valueOf(brb.me));
        hashSet.add(Integer.valueOf(brb.oe));
        hashSet.add(Integer.valueOf(brb.ne));
        hashSet.add(Integer.valueOf(brb.le));
        hashSet.add(Integer.valueOf(brb.mc));
        hashSet.add(Integer.valueOf(brb.ke));
        hashSet.add(Integer.valueOf(brb.lc));
        hashSet.add(Integer.valueOf(brb.je));
        hashSet.add(Integer.valueOf(brb.kc));
        hashSet.add(Integer.valueOf(brb.ie));
        hashSet.add(Integer.valueOf(brb.dc));
        hashSet.add(Integer.valueOf(brb.cc));
        hashSet.add(Integer.valueOf(brb.he));
        hashSet.add(Integer.valueOf(brb.ge));
        hashSet.add(Integer.valueOf(brb.ec));
        hashSet.add(Integer.valueOf(brb.gc));
        hashSet.add(Integer.valueOf(brb.fc));
        hashSet.add(Integer.valueOf(brb.de));
        hashSet.add(Integer.valueOf(brb.ce));
        hashSet.add(Integer.valueOf(brb.fe));
        hashSet.add(Integer.valueOf(brb.jc));
        hashSet.add(Integer.valueOf(brb.ee));
        hashSet.add(Integer.valueOf(brb.be));
        hashSet.add(Integer.valueOf(brb.ic));
        hashSet.add(Integer.valueOf(brb.hc));
        hashSet.add(Integer.valueOf(brb.Yd));
        hashSet.add(Integer.valueOf(brb.Xd));
        hashSet.add(Integer.valueOf(brb.Yb));
        hashSet.add(Integer.valueOf(brb.Ud));
        hashSet.add(Integer.valueOf(brb.Xb));
        hashSet.add(Integer.valueOf(brb.Td));
        hashSet.add(Integer.valueOf(brb.Sd));
        hashSet.add(Integer.valueOf(brb.Wb));
        hashSet.add(Integer.valueOf(brb.Rd));
        hashSet.add(Integer.valueOf(brb.Vb));
        hashSet.add(Integer.valueOf(brb.Qd));
        hashSet.add(Integer.valueOf(brb.Ub));
        hashSet.add(Integer.valueOf(brb.Pd));
        hashSet.add(Integer.valueOf(brb.Od));
        hashSet.add(Integer.valueOf(brb.Md));
        hashSet.add(Integer.valueOf(brb.Id));
        hashSet.add(Integer.valueOf(brb.Qb));
        hashSet.add(Integer.valueOf(brb.Hd));
        hashSet.add(Integer.valueOf(brb.Qc));
        hashSet.add(Integer.valueOf(brb.Gd));
        hashSet.add(Integer.valueOf(brb.Pb));
        hashSet.add(Integer.valueOf(brb.Fd));
        hashSet.add(Integer.valueOf(brb.nd));
        hashSet.add(Integer.valueOf(brb.Ed));
        hashSet.add(Integer.valueOf(brb.Dd));
        hashSet.add(Integer.valueOf(brb.Cd));
        hashSet.add(Integer.valueOf(brb.Ad));
        hashSet.add(Integer.valueOf(brb.zd));
        hashSet.add(Integer.valueOf(brb.yd));
        hashSet.add(Integer.valueOf(brb.xd));
        hashSet.add(Integer.valueOf(brb.wd));
        hashSet.add(Integer.valueOf(brb.qa));
        hashSet.add(Integer.valueOf(brb.r7));
        hashSet.add(Integer.valueOf(brb.zb));
        hashSet.add(Integer.valueOf(brb.vd));
        hashSet.add(Integer.valueOf(brb.ud));
        hashSet.add(Integer.valueOf(brb.Mb));
        hashSet.add(Integer.valueOf(brb.td));
        hashSet.add(Integer.valueOf(brb.sd));
        hashSet.add(Integer.valueOf(brb.rd));
        hashSet.add(Integer.valueOf(brb.Lb));
        hashSet.add(Integer.valueOf(brb.Kb));
        hashSet.add(Integer.valueOf(brb.qd));
        hashSet.add(Integer.valueOf(brb.pd));
        hashSet.add(Integer.valueOf(brb.Jb));
        hashSet.add(Integer.valueOf(brb.kd));
        hashSet.add(Integer.valueOf(brb.jd));
        hashSet.add(Integer.valueOf(brb.Fb));
        hashSet.add(Integer.valueOf(brb.Eb));
        hashSet.add(Integer.valueOf(brb.Db));
        hashSet.add(Integer.valueOf(brb.Cb));
        hashSet.add(Integer.valueOf(brb.Bb));
        hashSet.add(Integer.valueOf(brb.Ab));
        hashSet.add(Integer.valueOf(brb.Yc));
        hashSet.add(Integer.valueOf(brb.Wc));
        hashSet.add(Integer.valueOf(brb.Vc));
        hashSet.add(Integer.valueOf(brb.dd));
        hashSet.add(Integer.valueOf(brb.bd));
        hashSet.add(Integer.valueOf(brb.ad));
        hashSet.add(Integer.valueOf(brb.sb));
        hashSet.add(Integer.valueOf(brb.rb));
        hashSet.add(Integer.valueOf(brb.Uc));
        hashSet.add(Integer.valueOf(brb.ra));
        hashSet.add(Integer.valueOf(brb.o8));
        hashSet.add(Integer.valueOf(brb.n8));
        hashSet.add(Integer.valueOf(brb.m8));
        hashSet.add(Integer.valueOf(brb.l8));
        hashSet.add(Integer.valueOf(brb.k8));
        hashSet.add(Integer.valueOf(brb.j8));
        hashSet.add(Integer.valueOf(brb.i8));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.gd));
        hashSet.add(Integer.valueOf(brb.fd));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.pa));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.B8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
    }

    @Override
    public final boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return !this.inPreviewMode;
    }

    @Override
    public final boolean allowPresentFragment() {
        return !this.inPreviewMode;
    }

    public void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        haa d = haa.d(messageMedia, this.l6, this.F5, this.m4, null, null, z, i2);
        d.K = X6();
        d.Q = j;
        d.R = k7();
        d.T = this.y5;
        getSendMessagesHelper().q0(d);
        if (this.g4 == 0) {
            ea(false);
        }
        if (i == 0 || i == 1) {
            E4();
        }
        if (this.I5) {
            this.i6 = true;
        }
    }

    public final void b5() {
        TLRPC.ChatFull O0;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        if (this.N1 == null && de2.n0(this.e) && (O0 = getMessagesController().O0(this.e.id)) != null && this.a0 != null && getParentActivity() != null && (stickerSet = O0.emojiset) != null) {
            rs1 rs1Var = this.d1;
            if (rs1Var == null || rs1Var.getVisibility() != 0) {
                gi5 gi5Var = gi5.n;
                if (gi5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (a0 = getMediaDataController().a0(stickerSet)) != null && !a0.documents.isEmpty()) {
                        j = a0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        gi5Var.b();
                        ei5 ei5Var = new ei5(getParentActivity(), 3);
                        this.N1 = ei5Var;
                        ei5Var.j(true);
                        this.N1.q(true);
                        ei5 ei5Var2 = this.N1;
                        ei5Var2.L = Layout.Alignment.ALIGN_CENTER;
                        ei5Var2.r(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new hn(j, this.N1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new bbc(hm.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.N1.u(hm.G2(nd6.M0(2131749164, null), spannableStringBuilder, "%s"));
                        ei5 ei5Var3 = this.N1;
                        ei5Var3.h = ei5.a(ei5Var3.getText(), this.N1.getTextPaint());
                        ei5 ei5Var4 = this.N1;
                        ei5Var4.d = -1L;
                        ei5Var4.setPadding(hm.L(6.0f), 0, hm.L(6.0f), 0);
                        this.N1.l(this.L);
                        hm.d3(new mz(this, (byte) 6), 300L);
                    }
                }
            }
        }
    }

    public final void b6() {
        if (this.h == null && this.M2 == null && getParentActivity() != null) {
            mt1 mt1Var = new mt1(this, getParentActivity());
            this.M2 = mt1Var;
            mt1Var.setTag(1);
            this.b1.addView(this.M2, dve.o(-1, 48));
            this.b1.i(1, this.M2);
            this.b1.h(this.M2);
            this.M2.setOnClickListener(new lm1(this, (byte) 11));
            this.M2.setEnabled(!isInPreviewMode());
            this.M2.setBackground(brb.L0(false));
            sg8 sg8Var = new sg8(getParentActivity(), this.Ca);
            this.O2 = sg8Var;
            this.M2.addView(sg8Var, dve.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.M2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.U2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.U2.setTextColor(getThemedColor(brb.We));
            this.U2.setTypeface(hm.o());
            this.M2.addView(this.U2, dve.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                yv1 yv1Var = new yv1(this, getParentActivity());
                yv1[] yv1VarArr = this.R2;
                yv1VarArr[i] = yv1Var;
                yv1Var.setTextSize(14);
                asb.W(yv1VarArr[i], brb.We, getResourceProvider());
                yv1VarArr[i].setTypeface(hm.o());
                this.M2.addView(yv1VarArr[i], dve.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                nt1 nt1Var = new nt1((byte) 0, getParentActivity(), this);
                yoa[] yoaVarArr = this.S2;
                yoaVarArr[i] = nt1Var;
                nt1Var.setTextSize(14);
                asb.W(yoaVarArr[i], brb.Xe, getResourceProvider());
                this.M2.addView(yoaVarArr[i], dve.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                nv1 nv1Var = new nv1(this, getParentActivity());
                nv1[] nv1VarArr = this.T2;
                nv1VarArr[i] = nv1Var;
                this.M2.addView(nv1Var, dve.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                ot1 ot1Var = new ot1(getParentActivity());
                df0[] df0VarArr = this.Q2;
                df0VarArr[i] = ot1Var;
                ot1Var.setBlurAllowed(true);
                df0VarArr[i].setRoundRadius(hm.L(2.0f));
                this.M2.addView(df0VarArr[i], dve.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    yv1VarArr[i].setVisibility(4);
                    nv1VarArr[i].setVisibility(4);
                    yoaVarArr[i].setVisibility(4);
                    df0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.a3 = imageView;
            imageView.setImageResource(2131232303);
            ImageView imageView2 = this.a3;
            int i2 = brb.Ue;
            wqb resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.a3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.a3.setContentDescription(nd6.M0(2131754718, null));
            this.a3.setVisibility(4);
            this.a3.setAlpha(0.0f);
            this.a3.setScaleX(0.4f);
            this.a3.setScaleY(0.4f);
            ImageView imageView4 = this.a3;
            int i3 = brb.x7;
            asb.R(imageView4, brb.f0(getThemedColor(i3) & 436207615, 1, -1), null, asb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.a3, dve.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.a3.setOnClickListener(new lm1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.Y2 = imageView5;
            imageView5.setImageResource(2131231988);
            asb.s(this.Y2, i2, getResourceProvider(), mode);
            this.Y2.setScaleType(scaleType);
            this.Y2.setVisibility(8);
            this.Y2.setContentDescription(nd6.M0(2131751974, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Ca);
            this.Z2 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.Z2.setSize(hm.L(16.0f));
            this.Z2.setStrokeWidth(2.0f);
            this.Z2.setProgressColor(getThemedColor(brb.Ve));
            this.M2.addView(this.Z2, dve.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            asb.R(this.Y2, brb.f0(getThemedColor(i3) & 436207615, 1, hm.L(14.0f)), null, asb.g(i3, 25), getResourceProvider());
            this.M2.addView(this.Y2, dve.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.Y2.setOnClickListener(new lm1(this, (byte) 13));
            gd(false);
        }
    }

    public final int b7() {
        qm5 qm5Var = this.parentLayout;
        int i = 0;
        if (qm5Var == null || qm5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof zv1) && ((zv1) eVar).l6 == this.l6) {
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

    public final boolean b8() {
        int i = this.g4;
        if (i != 5 && i != 9) {
            return false;
        }
        return true;
    }

    public final void b9(int i) {
        qm5 qm5Var = this.parentLayout;
        if (qm5Var == null) {
            return;
        }
        e backgroundFragment = qm5Var.getBackgroundFragment();
        if (backgroundFragment instanceof zv1) {
            zv1 zv1Var = (zv1) backgroundFragment;
            if (zv1Var.a() == this.l6) {
                finishFragment();
                zv1Var.J(i, 0, 0, 0, true, true);
                return;
            }
        }
        presentFragment(ga(i, this.l6));
    }

    public final void ba(s67 s67Var) {
        if (s67Var != null && s67Var.q4() && !s67Var.u0) {
            s67Var.u0 = true;
            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
            tL_messages_viewSponsoredMessage.random_id = s67Var.R0;
            getConnectionsManager().sendRequest(tL_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void bb(s67 s67Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(s67Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            iu1 iu1Var = this.D0;
            if (iu1Var != null && !iu1Var.O) {
                iu1Var.s(iu1Var.K + indexOf);
            }
        }
    }

    public final void bc(boolean r31, defpackage.s67 r32, defpackage.s67 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.ov1 r38, boolean r39, long r40, defpackage.e97 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.bc(boolean, s67, s67, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, ov1, boolean, long, e97, boolean):void");
    }

    public final void bd() {
        m8 m8Var;
        int i;
        if (this.h != null) {
            return;
        }
        wr1 wr1Var = this.A0;
        fs1 fs1Var = this.X1;
        if ((fs1Var != null && fs1Var.K) || ((m8Var = this.h9) != null && m8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        wr1Var.setImportantForAccessibility(i);
    }

    @Override
    public final long c() {
        int i;
        if (!this.x4 && (i = this.g4) != 3 && i != 5 && i != 8) {
            return 0L;
        }
        return this.s4;
    }

    public final void c5() {
        ArrayList arrayList;
        int i;
        if (this.ob) {
            int i2 = -1;
            int i3 = 0;
            long j = 0;
            while (true) {
                arrayList = this.M6;
                if (i3 >= arrayList.size()) {
                    break;
                }
                long d1 = ((s67) arrayList.get(i3)).d1();
                if (j != d1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((s67) arrayList.remove(i2));
                        }
                        Collections.sort(arrayList2, new ta((byte) 22));
                        arrayList.addAll(i2, arrayList2);
                    }
                    i2 = i3;
                    j = d1;
                }
                i3++;
            }
            if (i2 >= 0 && j != 0 && arrayList.size() - i2 > 1) {
                int size = arrayList.size() - i2;
                ArrayList arrayList3 = new ArrayList();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList3.add((s67) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void c6() {
        int i;
        int i2;
        if (this.g3 == null && getParentActivity() != null) {
            qs1 qs1Var = new qs1(this, getParentActivity(), (byte) 1);
            this.g3 = qs1Var;
            qs1Var.setClickable(false);
            this.g3.setWillNotDraw(false);
            this.Ad.s(4, false, false);
            this.g3.setClipToPadding(false);
            jo joVar = new jo(getParentActivity(), true, true, true);
            this.j3 = joVar;
            r53 r53Var = r53.h;
            joVar.b(0.25f, 280L, r53Var);
            this.j3.setTextSize(hm.L(15.0f));
            this.j3.setTypeface(hm.o());
            asb.U(this.j3, brb.qf, getResourceProvider());
            this.j3.setGravity(3);
            this.g3.addView(this.j3, dve.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.W.addView(this.g3, dve.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            jo joVar2 = new jo(getParentActivity(), true, false, true);
            this.k3 = joVar2;
            joVar2.b(0.0f, 420L, r53Var);
            this.k3.setScaleProperty(0.7f);
            this.k3.setTextSize(hm.L(15.0f));
            this.k3.setGravity(5);
            this.k3.setTypeface(hm.o());
            asb.U(this.k3, brb.o6, getResourceProvider());
            jo joVar3 = this.k3;
            if (this.xd.f) {
                i = 2131745514;
            } else {
                i = 2131745513;
            }
            joVar3.setText(nd6.M0(i, null));
            jo joVar4 = this.k3;
            joVar4.n = false;
            joVar4.setPadding(hm.L(15.33f), 0, hm.L(15.33f), 0);
            this.k3.setOnClickListener(new lm1(this, (byte) 2));
            this.k3.setAlpha(0.5f);
            this.k3.setClickable(false);
            this.g3.addView(this.k3, dve.e(-2, -1, 117));
            jo joVar5 = new jo(getParentActivity(), true, true, true);
            this.l3 = joVar5;
            joVar5.setGravity(17);
            this.l3.setTypeface(hm.o());
            asb.U(this.l3, brb.sf, getResourceProvider());
            this.l3.setTextSize(hm.L(15.0f));
            jo joVar6 = this.l3;
            int i3 = brb.d6;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = brb.i6;
            asb.R(joVar6, brb.g0(themedColor, brb.v(themedColor2, getThemedColor(i4))), asb.M(i3), asb.p(i3, i4), getResourceProvider());
            jo joVar7 = this.l3;
            if (this.D0.O) {
                i2 = 2131745579;
            } else {
                i2 = 2131745562;
            }
            joVar7.setText(nd6.M0(i2, null));
            this.l3.setOnClickListener(new lm1(this, (byte) 3));
            this.l3.setVisibility(8);
            this.l3.setAlpha(0.0f);
            this.g3.addView(this.l3, dve.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!de2.T(chat) || this.e.megagroup) && this.g4 != 7 && !de2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.i3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.i3.setImageResource(2131232423);
                asb.s(this.i3, brb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.i3;
                int i5 = brb.z8;
                asb.R(imageView2, brb.f0(getThemedColor(i5), 1, -1), null, asb.M(i5), getResourceProvider());
                this.g3.addView(this.i3, dve.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.i3.setOnClickListener(new lm1(this, (byte) 4));
                this.i3.setContentDescription(nd6.M0(2131754775, null));
            }
            if (this.g4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.h3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.h3.setImageResource(2131232082);
                asb.s(this.h3, brb.pf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.h3;
                int i6 = brb.z8;
                asb.R(imageView4, brb.f0(getThemedColor(i6), 1, -1), null, asb.M(i6), getResourceProvider());
                this.g3.addView(this.h3, dve.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.h3.setOnClickListener(new lm1(this, (byte) 5));
                this.h3.setContentDescription(nd6.M0(2131748787, null));
            }
        }
    }

    public final int c7() {
        return Math.max(this.d5, this.e5);
    }

    public final boolean c8() {
        return !TextUtils.isEmpty(this.j4);
    }

    public final void c9(int i) {
        if (this.fragmentView != null) {
            jg0 L6 = L6(i, false);
            if (L6 instanceof bd2) {
                bd2 bd2Var = (bd2) L6;
                m79 m79Var = bd2Var.O;
                TLRPC.MessagePeerReaction K1 = bd2Var.getMessageObject().K1();
                if (K1 != null && (m79Var.H || K1.big)) {
                    h79.d(this, null, L6, null, 0.0f, 0.0f, l79.d(K1.reaction), this.currentAccount, !K1.big ? 1 : 0);
                    h79.f();
                }
                m79Var.H = false;
                s67 s67Var = bd2Var.Q5;
                if (s67Var != null) {
                    s67Var.g5();
                }
            } else if (L6 instanceof dm1) {
                dm1 dm1Var = (dm1) L6;
                m79 m79Var2 = dm1Var.F0;
                TLRPC.MessagePeerReaction K12 = dm1Var.getMessageObject().K1();
                if (K12 != null && (m79Var2.H || K12.big)) {
                    h79.d(this, null, L6, null, 0.0f, 0.0f, l79.d(K12.reaction), this.currentAccount, !K12.big ? 1 : 0);
                    h79.f();
                }
                m79Var2.H = false;
                s67 s67Var2 = dm1Var.Q0;
                if (s67Var2 != null) {
                    s67Var2.g5();
                }
            }
        }
    }

    public final boolean ca() {
        s67 s67Var;
        ln lnVar;
        s67 s67Var2;
        ImageReceiver photoImage;
        ln m;
        boolean z;
        bd2 bd2Var;
        boolean z2;
        if (this.A0 != null && ((s67Var = MediaController.z().v0) == null || s67.K4(s67Var.k))) {
            ei5 ei5Var = this.I2;
            ArrayList arrayList = null;
            if (ei5Var != null && ei5Var.W && (bd2Var = this.Xb) != null) {
                ImageReceiver photoImage2 = bd2Var.getPhotoImage();
                lnVar = photoImage2.m();
                if (lnVar != null) {
                    s67Var2 = bd2Var.getMessageObject();
                    if (photoImage2.x() + bd2Var.getTop() > this.A0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.N8 = z2;
                } else {
                    s67Var2 = null;
                }
            } else {
                lnVar = null;
                s67Var2 = null;
            }
            if (s67Var2 == null) {
                int childCount = this.A0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof bd2) {
                        bd2 bd2Var2 = (bd2) childAt;
                        s67 messageObject = bd2Var2.getMessageObject();
                        boolean g4 = messageObject.g4();
                        if (!messageObject.f4() && !messageObject.R4() && ((s67.K4(messageObject.k) || g4) && messageObject.r0 == null && (m = (photoImage = bd2Var2.getPhotoImage()).m()) != null)) {
                            float top = childAt.getTop() + photoImage.M0;
                            float f = photoImage.O0 + top;
                            if (f >= 0.0f && top <= this.A0.getMeasuredHeight()) {
                                if (s67Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.N8 = z;
                                if (top >= 0.0f && f <= this.A0.getMeasuredHeight()) {
                                    s67Var2 = messageObject;
                                    lnVar = m;
                                    break;
                                }
                                s67Var2 = messageObject;
                                lnVar = m;
                            }
                        }
                    }
                    i++;
                }
            }
            if (s67Var2 != null && !MediaController.z().H(s67Var2)) {
                H7(true);
                if (s67Var2.g4()) {
                    boolean V = MediaController.z().V(s67Var2);
                    MediaController z3 = MediaController.z();
                    if (V) {
                        arrayList = j6(s67Var2, false);
                    }
                    z3.u0(arrayList, false);
                    return V;
                }
                rha.C(true);
                s67Var2.b0 = lnVar.n();
                s67Var2.d0 = lnVar.o();
                lnVar.stop();
                if (PhotoViewer.O0(s67Var2)) {
                    PhotoViewer.l9.L();
                }
                return MediaController.z().V(s67Var2);
            }
        }
        return false;
    }

    @Override
    public final boolean canBeginSlide() {
        o3c o3cVar;
        y39 y39Var;
        sx1 sx1Var;
        if ((this.g4 != 5 || (!this.M6.isEmpty() && this.s4 != 0)) && (((o3cVar = this.n0) == null || (o3cVar.y <= 0.0f && !o3cVar.c0)) && !this.z9 && !this.xd.f && this.L9)) {
            ns1 ns1Var = this.a0;
            if (!ns1Var.u3 && ((!ns1Var.d1 || (sx1Var = ns1Var.f1) == null || sx1Var.getVisibility() != 0) && ((!ns1Var.K0() || !ns1Var.m0.w) && !e.hasSheets(ns1Var.E3) && this.la == 0.0f && ((y39Var = this.va) == null || !y39Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb(s67 s67Var) {
        ArrayList arrayList = this.M6;
        int indexOf = arrayList.indexOf(s67Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            iu1 iu1Var = this.D0;
            if (iu1Var != null && !iu1Var.O) {
                iu1Var.K(iu1Var.K + indexOf, true);
            }
        }
    }

    public final void cc(boolean z, s67 s67Var, ArrayList arrayList, TLRPC.WebPage webPage, boolean z2, int i, ov1 ov1Var, boolean z3, long j, boolean z4) {
        bc(z, s67Var, null, arrayList, webPage, z2, i, ov1Var, z3, j, null, z4);
    }

    public final void cd(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.D0.M((s67) arrayList.get(i), false, z);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.createView(android.content.Context):android.view.View");
    }

    public final void d5(boolean z) {
        cf7 cf7Var;
        if (this.d4 == 2 && (cf7Var = this.b4) != null) {
            String str = this.J3;
            c97 c97Var = cf7Var.F;
            if (!TextUtils.equals(cf7Var.y, str)) {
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
                hm.r(c97Var);
                n8b n8bVar = cf7Var.E;
                if (n8bVar != null && n8bVar.I != 0) {
                    ConnectionsManager.getInstance(n8bVar.c).cancelRequest(n8bVar.I, true);
                    n8bVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    cf7Var.y = str;
                    cf7Var.E = new n8b(cf7Var.r, str2, trim);
                    if (z) {
                        c97Var.run();
                    } else {
                        hm.d3(c97Var, 1000L);
                    }
                }
                n8b n8bVar2 = cf7Var.E;
                if (n8bVar2 != null && n8bVar2.J > 0) {
                    cf7Var.f();
                }
            }
        }
    }

    public final void d6() {
        if (this.s2 == null && this.I1 == null) {
            xl4 xl4Var = new xl4(getParentActivity(), this.Ca);
            this.r2 = xl4Var;
            xl4Var.setViewType(7);
            v5b v5bVar = new v5b(getParentActivity(), this.r2, 1, null);
            this.s2 = v5bVar;
            v5bVar.setClickable(true);
            this.s2.d.setText(nd6.M0(2131747866, null));
            this.s2.setVisibility(8);
            this.s2.addView(this.r2, 0);
            this.s2.e(true, false);
            this.Z3.addView(this.s2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            pg5 pg5Var = new pg5(this.currentAccount, this.resourceProvider, parentActivity);
            this.I1 = pg5Var;
            pg5Var.setOnHashtagClickListener(new gm1(this, (byte) 1));
            this.I1.setOnScrollListener(new y(this, (byte) 16));
            this.I1.setVisibility(8);
            this.Z3.addView(this.I1, -1, -1);
            D5();
            B5();
        }
    }

    public final defpackage.pf8 d7(defpackage.s67 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.d7(s67, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):pf8");
    }

    public final boolean d8() {
        int i = this.g4;
        if (((i == 0 && this.s4 == 0) || i == 3) && this.l6 == getUserConfig().e() && !c8()) {
            return true;
        }
        return false;
    }

    public final void d9(long j, boolean z, boolean z2) {
        if (!hm.C1(getParentActivity())) {
            return;
        }
        tmb.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void da(s67 s67Var) {
        e eVar;
        zv1 zv1Var;
        qm5 qm5Var = this.parentLayout;
        if (qm5Var == null) {
            return;
        }
        long j = s67Var.k.action.channel_id;
        if (qm5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        qm5 qm5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof zv1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = qm5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) qm5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof zv1) {
                    ((ActionBarLayout) qm5Var2).b(indexOf, new zv1(ow6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) qm5Var2).b(indexOf, new ProfileActivity(ow6.k(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ja2) {
                    ((ActionBarLayout) qm5Var2).b(indexOf, new ja2(ow6.k(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof hh2) {
                    if (((hh2) eVar2).e1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) qm5Var2).b(indexOf, new hh2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            zv1Var = this;
        } else {
            zv1Var = this;
            hm.c3(new rb7(zv1Var, eVar, s67Var, qm5Var2, (byte) 27));
        }
        hm.d3(new xo0(zv1Var, j, (byte) 1), 1000L);
    }

    public final void db() {
        if (this.h8 == null && this.i8 == null && this.j8 == null) {
            mz mzVar = this.m8;
            if (mzVar != null) {
                hm.r(mzVar);
                this.m8 = null;
            }
            this.d8 = Integer.MAX_VALUE;
            this.f8 = false;
            this.g8 = 0L;
            this.h8 = null;
            this.i8 = null;
            this.j8 = null;
        }
    }

    public final void dc(ArrayList arrayList) {
        cc(true, null, arrayList, null, true, 0, null, false, 0L, true);
    }

    public final void dd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.dd():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        s67 s67Var;
        TLRPC.MessageReplies messageReplies;
        s67 s67Var2;
        qm5 qm5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull Z1;
        TLRPC.User Y1;
        boolean z;
        TLRPC.User Y12;
        qr1 qr1Var;
        ns1 ns1Var;
        TLRPC.Chat chat;
        gv3 editField;
        boolean z2;
        boolean z3;
        p7b p7bVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        ns1 ns1Var2;
        zv1 zv1Var = this;
        if (i == op7.C) {
            zv1Var.u6(objArr);
            return;
        }
        if (i == op7.m4) {
            wr1 wr1Var = zv1Var.A0;
            if (wr1Var != null) {
                wr1Var.j1();
            }
            n22 n22Var = zv1Var.ka;
            if (n22Var != null) {
                n22Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == op7.H) {
                if (((Integer) objArr[0]).intValue() == zv1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        zv1Var.finishFragment();
                        i5.b(zv1Var.currentAccount);
                    }
                }
            } else if (i == op7.t3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                f51 f51Var = zv1Var.Y1;
                if (f51Var != null && f51Var.isShowing()) {
                    zv1Var.Y1.a(true);
                }
                if (z2 && (ns1Var2 = zv1Var.a0) != null && ns1Var2.V0()) {
                    zv1Var.a0.N0(true);
                }
                if (objArr.length > 1) {
                    Object obj2 = objArr[1];
                    if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                        final TLRPC.StickerSet stickerSet2 = ((TLRPC.TL_messages_stickerSet) obj2).set;
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        if (objArr.length > 4) {
                            z3 = ((Boolean) objArr[4]).booleanValue();
                        } else {
                            z3 = false;
                        }
                        Dialog dialog = zv1Var.visibleDialog;
                        if ((dialog instanceof p7b) && (tL_messages_stickerSet = (p7bVar = (p7b) dialog).M1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            p7bVar.M1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (p7bVar.n1 != null) {
                                p7bVar.W0();
                                p7bVar.U0();
                                p7bVar.n1.f();
                            }
                            p7bVar.T0();
                            iu6.d0(p7bVar.a).s1(p7bVar.M1);
                            p7bVar.E0();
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
                                    d41 d41Var = new d41(p7bVar.c, zv1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744469;
                                    } else {
                                        i3 = 2131744470;
                                    }
                                    v31 q = d41Var.q(document, nd6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final p7b p7bVar2 = new p7b(zv1Var.getParentActivity(), zv1Var, tL_inputStickerSetID, null, zv1Var.a0, zv1Var.Ca);
                            final boolean z6 = z3;
                            zv1Var = this;
                            p7bVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    zv1.this.a9(objArr, p7bVar2, z6, stickerSet2);
                                }
                            });
                            zv1Var.showDialog(p7bVar2);
                        }
                    }
                }
            } else if (i == op7.l4) {
                wr1 wr1Var2 = zv1Var.A0;
                if (wr1Var2 != null) {
                    wr1Var2.j1();
                }
                TextView textView = zv1Var.f3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    yoa yoaVar = zv1Var.S2[i5];
                    if (yoaVar != null) {
                        yoaVar.invalidate();
                    }
                }
                fs1 fs1Var = zv1Var.X1;
                if (fs1Var != null) {
                    fs1Var.getListView().j1();
                }
                fv fvVar = zv1Var.a4;
                if (fvVar != null) {
                    fvVar.j1();
                }
                UndoView undoView = zv1Var.N3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                ns1 ns1Var3 = zv1Var.a0;
                if (ns1Var3 != null && (editField = ns1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                nv1[] nv1VarArr = zv1Var.T2;
                nv1 nv1Var = nv1VarArr[0];
                if (nv1Var != null) {
                    nv1Var.invalidate();
                }
                nv1 nv1Var2 = nv1VarArr[1];
                if (nv1Var2 != null) {
                    nv1Var2.invalidate();
                }
            } else if (i == op7.T1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == op7.g1) {
                Long l = (Long) objArr[0];
                if (zv1Var.r8 != null && (chat = zv1Var.e) != null && chat.id == l.longValue()) {
                    zv1Var.r8.online_count = ((Integer) objArr[1]).intValue();
                    qr1 qr1Var2 = zv1Var.p1;
                    if (qr1Var2 != null) {
                        qr1Var2.m();
                        zv1Var.p1.n(false);
                    }
                }
            } else if (i == op7.F) {
                if (((Long) objArr[0]).longValue() == zv1Var.l6 && (ns1Var = zv1Var.a0) != null) {
                    ns1Var.N2(false, true);
                }
            } else if (i == op7.j3) {
                ns1 ns1Var4 = zv1Var.a0;
                if (ns1Var4 != null) {
                    ns1Var4.O2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = ye7.t5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (zv1Var.e != null) {
                        TLRPC.Chat N0 = zv1Var.getMessagesController().N0(Long.valueOf(zv1Var.e.id));
                        if (N0 != null) {
                            zv1Var.e = N0;
                        }
                    } else if (zv1Var.f != null && (Y1 = zv1Var.getMessagesController().Y1(Long.valueOf(zv1Var.f.id))) != null) {
                        zv1Var.f = Y1;
                    }
                    zv1Var.xd(true);
                }
                if (!zv1Var.k8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (zv1Var.e != null && (qr1Var = zv1Var.p1) != null) {
                        qr1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    zv1Var.r();
                    zv1Var.Hd(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && zv1Var.e != null) {
                    zv1Var.a8();
                    TLRPC.Chat N02 = zv1Var.getMessagesController().N0(Long.valueOf(zv1Var.e.id));
                    if (N02 != null) {
                        zv1Var.e = N02;
                        zv1Var.a8();
                        z = !zv1Var.k8();
                        zv1Var.Qc(false);
                        ns1 ns1Var5 = zv1Var.a0;
                        if (ns1Var5 != null) {
                            ns1Var5.O1(zv1Var.currentAccount, zv1Var.l6);
                        }
                        h44 h44Var = zv1Var.T3;
                        if (h44Var != null) {
                            h44Var.i();
                        }
                    }
                }
                TLRPC.User user = zv1Var.f;
                if (user != null && nec.w(user) && (Y12 = zv1Var.getMessagesController().Y1(Long.valueOf(zv1Var.f.id))) != null) {
                    zv1Var.f = Y12;
                }
                if (zv1Var.g2 != null) {
                    boolean I4 = zv1Var.I4();
                    m4c m4cVar = zv1Var.g2;
                    if (m4cVar.c != I4) {
                        m4cVar.setTabsEnabled(I4);
                        if (zv1Var.n0 != null && !zv1Var.l8()) {
                            zv1Var.n0.d();
                        }
                        zv1Var.Ed();
                    }
                }
                qr1 qr1Var3 = zv1Var.p1;
                if (qr1Var3 != null && z) {
                    qr1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    zv1Var.Ad(true);
                }
                r7 r7Var = zv1Var.j0;
                if (r7Var != null) {
                    if (de2.T(zv1Var.e) && !de2.p0(zv1Var.e)) {
                        long j2 = zv1Var.e.linked_monoforum_id;
                        if (j2 != 0 && de2.z(zv1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    r7Var.Q(70, z4);
                }
            } else if (i == 1) {
                fd4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!zv1Var.nb) {
                    if (longValue == zv1Var.l6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = zv1Var.g4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !zv1Var.isPaused && LaunchActivity.S() == zv1Var && zv1Var.x5 == null && !arrayList.isEmpty() && ((s67) arrayList.get(0)).e1() < 0) {
                                int e1 = ((s67) arrayList.get(0)).e1();
                                if (((s67) arrayList.get(0)).k != null && ((s67) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                zv1Var.Aa(e1, z5);
                            }
                            fd4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !zv1Var.pd && zv1Var.f != null && zv1Var.a() != zv1Var.getUserConfig().e() && (Z1 = zv1Var.getMessagesController().Z1(zv1Var.f.id)) != null && Z1.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    s67 s67Var3 = (s67) arrayList.get(i4);
                                    if (s67Var3.e1() > 0 && !s67Var3.N3() && !s67Var3.q4()) {
                                        zv1Var.pd = true;
                                        zv1Var.getMessagesController().g3(zv1Var.f, zv1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            zv1Var.Ra(arrayList, true);
                        }
                    } else if (de2.T(zv1Var.e) && !zv1Var.e.megagroup && (chatFull = zv1Var.r8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            s67 s67Var4 = (s67) arrayList.get(i9);
                            if (s67Var4.d4()) {
                                zv1Var.N6.put(s67Var4.e1(), s67Var4);
                            }
                        }
                        zv1Var.I5();
                    }
                    fd4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == op7.E) {
                zv1Var.Y9(true);
            } else if (i == op7.D) {
                zv1Var.z4();
            } else if (i == op7.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == zv1Var.l6) {
                        zv1Var.finishFragment();
                    }
                } else if (hm.O1() && (qm5Var = zv1Var.parentLayout) != null && qm5Var.getFragmentStack().size() > 1) {
                    zv1Var.finishFragment();
                } else {
                    zv1Var.removeSelfFromStack(true);
                }
            } else if (i == op7.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == zv1Var.a() && (booleanValue2 || zv1Var.parentLayout.getLastFragment() != zv1Var)) {
                    if (zv1Var.parentLayout.getLastFragment() == zv1Var) {
                        zv1Var.finishFragment();
                    } else {
                        zv1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = op7.A;
                SparseArray[] sparseArrayArr = zv1Var.G6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = zv1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (s67Var2 = (s67) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && s67Var2.x2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (zv1Var.I5) {
                            tm1 tm1Var = zv1Var.D4;
                            if (tm1Var != null) {
                                hm.r(tm1Var);
                                zv1Var.D4 = null;
                            }
                            s67Var2.k.replies.read_max_id = intValue3;
                        } else {
                            tm1 tm1Var2 = new tm1(zv1Var, s67Var2, intValue3);
                            zv1Var.D4 = tm1Var2;
                            hm.d3(tm1Var2, 500L);
                        }
                    }
                } else if (i == op7.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = zv1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (s67Var = (s67) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = s67Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer z1 = zv1Var.getMessagesController().z1(de2.M(zv1Var.e, zv1Var.getMessagesController().O0(zv1Var.e.id), false));
                            int size3 = s67Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (s67.B1(s67Var.k.replies.recent_repliers.get(i11)) == s67.B1(z1)) {
                                    s67Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            s67Var.k.replies.recent_repliers.add(0, z1);
                        }
                        TLRPC.MessageReplies messageReplies2 = s67Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = op7.z;
                    int i13 = op7.y;
                    if ((i == i13 || i == i12) && zv1Var.l6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = zv1Var.s4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = zv1Var.A4;
                            ArrayList arrayList2 = zv1Var.M6;
                            if (intValue4 > i14) {
                                zv1Var.A4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    s67 s67Var5 = (s67) arrayList2.get(i15);
                                    int e12 = s67Var5.e1();
                                    if (!s67Var5.N3() && e12 > 0 && e12 <= zv1Var.A4) {
                                        if (!s67Var5.E4()) {
                                            break;
                                        }
                                        s67Var5.H5();
                                        iu1 iu1Var = zv1Var.D0;
                                        if (iu1Var != null) {
                                            iu1Var.H(s67Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > zv1Var.B4) {
                                zv1Var.B4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    s67 s67Var6 = (s67) arrayList2.get(i16);
                                    int e13 = s67Var6.e1();
                                    if (s67Var6.N3() && e13 > 0 && e13 <= zv1Var.B4) {
                                        if (!s67Var6.E4()) {
                                            break;
                                        }
                                        s67Var6.H5();
                                        iu1 iu1Var2 = zv1Var.D0;
                                        if (iu1Var2 != null) {
                                            iu1Var2.M(s67Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        zv1Var.p6(i, objArr);
        zv1Var.q6(i, objArr);
        zv1Var.r6(i, objArr);
        zv1Var.s6(i, objArr);
        zv1Var.t6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        f51 f51Var = this.Y1;
        if (f51Var != null && this.visibleDialog == f51Var) {
            f51Var.d2.c0(false);
            this.Y1.H();
            this.Y1.d2.g0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.Y1 && dialog != this.za && !(dialog instanceof wx0) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final TLRPC.Chat e() {
        return this.e;
    }

    public final void e5() {
        this.U.d();
        fd();
        Pc();
        y5();
        v5();
        A5();
        z5();
        D5();
        P7();
        boolean z = true;
        if (this.w.s == 1) {
            z = false;
        }
        if (this.Fb != z) {
            this.Fb = z;
            checkSystemBarColors();
        }
    }

    public final TextureView e6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        hm.r(this.P8);
        if (this.J8 == null) {
            qs1 qs1Var = new qs1(this, getParentActivity(), (byte) 2);
            this.J8 = qs1Var;
            qs1Var.setOutlineProvider(new dm0(this, (byte) 3));
            this.J8.setClipToOutline(true);
            this.J8.setWillNotDraw(false);
            jy jyVar = new jy(getParentActivity());
            this.L8 = jyVar;
            jyVar.setBackgroundColor(0);
            if (z) {
                this.J8.addView(this.L8, dve.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.M8 = textureView;
            textureView.setOpaque(false);
            this.L8.addView(this.M8, dve.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.J8.getParent();
        if (viewGroup != null && viewGroup != this.m1) {
            viewGroup.removeView(this.J8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            this.m1.addView(this.J8, 1, new FrameLayout.LayoutParams(hm.b3(f8(), U7()), hm.b3(f8(), U7())));
        }
        this.J8.setTag(null);
        this.L8.setDrawingReady(false);
        return this.M8;
    }

    public final int e7() {
        if (this.g4 == 5) {
            return (int) this.s4;
        }
        return 0;
    }

    public final boolean e8() {
        m4c m4cVar = this.g2;
        if (m4cVar != null && m4cVar.U && m4cVar.a.f) {
            return true;
        }
        return false;
    }

    public final void e9() {
        U5(false);
        boolean z = this.fragmentBeginToShow;
        wr1 wr1Var = this.A0;
        if (!z) {
            wr1Var.X1 = false;
            wr1Var.Y1 = false;
            wr1Var.setEmptyView(this.f1);
            wr1 wr1Var2 = this.A0;
            wr1Var2.X1 = true;
            wr1Var2.Y1 = true;
            return;
        }
        wr1Var.setEmptyView(this.f1);
    }

    public final void ea(boolean z) {
        int i;
        if (this.A0 != null) {
            ArrayList arrayList = this.M6;
            if (!arrayList.isEmpty() && !this.Ua.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((s67) arrayList.get(i)).q4()) {
                        i++;
                    }
                } else {
                    i = 0;
                }
                this.C0.g1(i, 0);
                this.A0.E0();
            }
        }
    }

    public final void eb(boolean z) {
        s67 s67Var = this.b8;
        if (s67Var != null) {
            if (z) {
                boolean[] zArr = this.W6;
                zArr[1] = true;
                zArr[0] = true;
                this.Z7 = 0;
                this.c7 = 0;
            }
            this.V7 = 0;
            this.W7 = false;
            bb(s67Var);
            this.b8 = null;
        }
    }

    public final void ec(s67 s67Var) {
        cc(true, s67Var, null, null, true, 0, null, false, 0L, true);
    }

    public final void ed() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.y1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.E9 && !B7() && !this.a0.Y0() && !this.nb && (!this.H3 || getMediaDataController().Z0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.h6 != 0 && SystemClock.elapsedRealtime() >= this.h6 + 150) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.z1 = false;
        } else {
            this.T7 = 0;
            this.B6 = 0;
            z2 = true;
        }
        ns1 ns1Var = this.a0;
        if (ns1Var != null && ns1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        u02 u02Var = this.y1;
        if (z && !z3) {
            z4 = true;
        }
        u02Var.e(1, z4, z2);
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.extendActionMode(android.view.Menu):boolean");
    }

    public final void f5() {
        TLRPC.Chat N0;
        long j = getArguments().getInt("search_from_user_id", 0);
        if (j != 0) {
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j));
            if (Y1 != null) {
                Ca("");
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                vb(null, Y1);
                return;
            }
            return;
        }
        long j2 = getArguments().getInt("search_from_chat_id", 0);
        if (j2 != 0 && (N0 = getMessagesController().N0(Long.valueOf(j2))) != null) {
            Ca("");
            ImageView imageView2 = this.i3;
            if (imageView2 != null) {
                imageView2.callOnClick();
            }
            vb(N0, null);
        }
    }

    public final void f6() {
        if (this.m1 != null && this.Z1 == null && getParentActivity() != null) {
            this.Z1 = new k7((byte) 1, getParentActivity(), this);
            O7();
            TextView textView = new TextView(getParentActivity());
            this.Sc = textView;
            int i = brb.Xe;
            asb.X(textView, i, getResourceProvider());
            this.Sc.setTextSize(1, 14.0f);
            this.Sc.setGravity(17);
            this.Sc.setPadding(hm.L(16.0f), hm.L(10.0f), hm.L(16.0f), hm.L(10.0f));
            this.Sc.setText(nd6.M0(2131744969, null));
            this.b1.addView(this.Sc, dve.o(-1, -2));
            this.b1.i(2, this.Sc);
            this.b1.h(this.Sc);
            this.b1.j(this.Sc, false, false);
            this.Z1.setClickable(true);
            this.b1.addView(this.Z1, dve.o(-1, 44));
            this.b1.i(2, this.Z1);
            this.b1.h(this.Z1);
            TextView textView2 = new TextView(getParentActivity());
            this.c2 = textView2;
            int i2 = brb.q7;
            asb.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.c2;
            float L = hm.L(18.0f);
            int L2 = hm.L(4.0f);
            asb.R(textView3, brb.W(L, getThemedColor(i2) & 436207615, L2, L2, L2, L2), null, asb.g(i2, 25), getResourceProvider());
            this.c2.setTag(Integer.valueOf(i2));
            this.c2.setTextSize(1, 14.0f);
            this.c2.setTypeface(hm.o());
            this.c2.setSingleLine(true);
            this.c2.setMaxLines(1);
            this.c2.setGravity(17);
            this.Z1.addView(this.c2, dve.e(-1, -1, 51));
            this.c2.setOnClickListener(new lm1(this, (byte) 7));
            n86 n86Var = new n86(getParentActivity(), this.Ca);
            this.i2 = n86Var;
            asb.X(n86Var, i, getResourceProvider());
            this.i2.setTextSize(1, 13.3f);
            this.i2.setDisablePaddingsOffset(true);
            asb.G(this.i2, brb.Zl, getResourceProvider());
            this.i2.setGravity(17);
            this.i2.setPadding(0, hm.L(9.0f), 0, hm.L(9.0f));
            this.b1.addView(this.i2, dve.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.b1.i(8, this.i2);
            this.b1.h(this.i2);
            TextView textView4 = new TextView(getParentActivity());
            this.a2 = textView4;
            int i3 = brb.Ye;
            asb.X(textView4, i3, getResourceProvider());
            this.a2.setVisibility(8);
            this.a2.setTextSize(1, 14.0f);
            this.a2.setTypeface(hm.o());
            this.a2.setSingleLine(true);
            this.a2.setMaxLines(1);
            this.a2.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
            this.a2.setGravity(17);
            TextView textView5 = this.a2;
            float L3 = hm.L(18.0f);
            int L4 = hm.L(4.0f);
            asb.R(textView5, brb.W(L3, getThemedColor(i3) & 436207615, L4, L4, L4, L4), null, asb.g(i3, 25), getResourceProvider());
            this.Z1.addView(this.a2, dve.e(-1, -1, 51));
            this.a2.setOnClickListener(new lm1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.d2 = textView6;
            asb.X(textView6, i3, getResourceProvider());
            this.d2.setVisibility(8);
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(hm.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
            this.d2.setGravity(17);
            this.d2.setText(nd6.M0(2131745779, null));
            asb.R(this.d2, brb.f0(getThemedColor(i3) & 436207615, 3, -1), null, asb.g(i3, 25), getResourceProvider());
            this.b1.addView(this.d2, dve.o(-1, 48));
            this.b1.i(4, this.d2);
            this.b1.h(this.d2);
            this.d2.setOnClickListener(new lm1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.j2 = imageView;
            imageView.setImageResource(2131231988);
            this.j2.setContentDescription(nd6.M0(2131751974, null));
            ImageView imageView2 = this.j2;
            int i4 = brb.i6;
            asb.R(imageView2, brb.N(getThemedColor(i4), 0, 0), null, asb.M(i4), getResourceProvider());
            asb.s(this.j2, brb.Ue, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.j2.setScaleType(ImageView.ScaleType.CENTER);
            this.Z1.addView(this.j2, dve.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.j2.setOnClickListener(new lm1(this, (byte) 10));
        }
    }

    public final long f7() {
        if (this.g4 == 3) {
            return this.s4;
        }
        return 0L;
    }

    public final boolean f8() {
        m4c m4cVar = this.g2;
        if (m4cVar != null) {
            return m4cVar.c;
        }
        if (de2.c0(this.e) && I4()) {
            return true;
        }
        return false;
    }

    public final void f9() {
        long j;
        Integer valueOf = Integer.valueOf(this.n6);
        ArrayList arrayList = this.z6;
        arrayList.add(valueOf);
        if (this.g4 == 7) {
            wg5 a = wg5.a(this.currentAccount);
            String str = this.J3;
            int i = this.classGuid;
            int i2 = this.d4;
            int i3 = this.n6;
            this.n6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.O7 != 0) {
            ye7 messagesController = getMessagesController();
            long j2 = this.l6;
            long j3 = this.d7;
            int i4 = this.O7;
            int i5 = this.classGuid;
            int i6 = this.g4;
            long j4 = this.s4;
            int i7 = this.C4;
            int i8 = this.n6;
            this.n6 = i8 + 1;
            messagesController.h3(j2, j3, false, 30, 0, i4, true, 0, i5, 4, i6, j4, i7, i8, this.x4);
        } else if (this.M7 != 0 && (!k8() || this.M7 == this.d8 || this.x4)) {
            int i9 = this.B7;
            if (i9 != 0) {
                this.d7 = i9;
                ye7 messagesController2 = getMessagesController();
                long j5 = this.d7;
                boolean z = this.z7;
                byte b = this.y7;
                int i10 = this.M7;
                int i11 = this.classGuid;
                int i12 = this.g4;
                long j6 = this.s4;
                int i13 = this.C4;
                int i14 = this.n6;
                this.n6 = i14 + 1;
                messagesController2.h3(j5, 0L, z, b, i10, 0, true, 0, i11, 3, i12, j6, i13, i14, this.x4);
            } else {
                ye7 messagesController3 = getMessagesController();
                long j7 = this.l6;
                long j8 = this.d7;
                boolean z2 = this.z7;
                byte b2 = this.y7;
                int i15 = this.M7;
                int i16 = this.classGuid;
                int i17 = this.g4;
                long j9 = this.s4;
                int i18 = this.C4;
                int i19 = this.n6;
                this.n6 = i19 + 1;
                messagesController3.h3(j7, j8, z2, b2, i15, 0, true, 0, i16, 3, i17, j9, i18, i19, this.x4);
            }
        } else if (this.A7) {
            this.n6++;
        } else {
            ye7 messagesController4 = getMessagesController();
            long j10 = this.l6;
            long j11 = this.d7;
            boolean z3 = this.z7;
            byte b3 = this.y7;
            int i20 = this.M7;
            int i21 = this.classGuid;
            int i22 = this.g4;
            long j12 = this.s4;
            int i23 = this.C4;
            int i24 = this.n6;
            this.n6 = i24 + 1;
            messagesController4.h3(j10, j11, z3, b3, i20, 0, true, 0, i21, 2, i22, j12, i23, i24, this.x4);
        }
        int i25 = this.g4;
        if (i25 == 0 || (i25 == 3 && f7() == getUserConfig().e())) {
            if (k8() && !this.x4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.n6));
            ye7 messagesController5 = getMessagesController();
            long j13 = this.l6;
            long j14 = this.d7;
            int i26 = this.classGuid;
            if (this.g4 == 3) {
                j = 0;
            } else {
                j = this.s4;
            }
            long j15 = j;
            int i27 = this.C4;
            int i28 = this.n6;
            this.n6 = i28 + 1;
            messagesController5.h3(j13, j14, false, 1, 0, 0, true, 0, i26, 2, 1, j15, i27, i28, this.x4);
        }
    }

    public final boolean fa() {
        ns1 ns1Var = this.a0;
        boolean z = ns1Var.o3;
        if (z) {
            ns1Var.j2();
            this.S3 = true;
        }
        hm.g3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void fb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.fb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void fc(s67 s67Var, ov1 ov1Var) {
        cc(true, s67Var, null, null, true, 0, ov1Var, false, 0L, true);
    }

    public final void fd() {
        u02 u02Var = this.y1;
        rr1 rr1Var = this.w;
        if (u02Var != null) {
            this.y1.setTranslationY((((-rr1Var.d()) - this.U.getInputBubbleHeight()) - u7(i4c.c)) - hm.L(13.0f));
        }
        if (this.s1 != null) {
            this.s1.setTranslationY((-rr1Var.d()) - hm.L(16.0f));
        }
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        m8 m8Var = this.h9;
        if (m8Var != null) {
            m8Var.e = false;
            M5(true);
        }
    }

    public final void g5() {
        s67 s67Var;
        if (!this.R4 && (s67Var = this.b8) != null) {
            if (this.M6.indexOf(s67Var) >= 0) {
                this.S4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.Q4 != null) {
        } else {
            hn1 hn1Var = new hn1(this, (byte) 12);
            this.Q4 = hn1Var;
            hm.c3(hn1Var);
        }
    }

    public final void g6() {
        int i;
        if (this.g2 == null && getParentActivity() != null) {
            if (this.M2 == null) {
                b6();
            }
            m4c m4cVar = new m4c(getParentActivity(), this, this.currentAccount, a(), I4(), getResourceProvider());
            this.g2 = m4cVar;
            m4cVar.S = new zp1(this, (byte) 2);
            m4cVar.setSideMenuBackgroundDrawable(this.L.c(m4cVar, swd.o(this.Ca), false));
            m4c m4cVar2 = this.g2;
            m4cVar2.setTopMenuBackgroundDrawable(this.L.c(m4cVar2, swd.o(this.Ca), false));
            this.g2.setCurrentTopic(c());
            this.g2.setOnNewTopicSelected(new zp1(this, (byte) 3));
            this.g2.setOnTopicSelected(new pm1(this, (byte) 3));
            this.g2.setOnDialogSelected(new pm1(this, (byte) 4));
            int indexOfChild = this.m1.indexOfChild(this.Z);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.m1.addView(this.g2, i, dve.f(-1.0f, -1, 51, 0, -hm.L(5.0f), 0, 0));
            this.g2.m();
            Ed();
            fs1 fs1Var = this.X1;
            if (fs1Var != null) {
                fs1Var.bringToFront();
            }
        }
    }

    public final int g7(int i) {
        return (int) bq1.f((((this.A0.getMeasuredHeight() - this.Za) - this.Q9) - this.w.e()) - hm.L(53.0f), i, 2.0f, -hm.L(2.0f));
    }

    public final boolean g8() {
        if (this.m0 != null && l8()) {
            return true;
        }
        return false;
    }

    public final void g9(View view, boolean[] zArr, m8 m8Var, View view2) {
        int i;
        int i2;
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets != null) {
            i = rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        } else {
            i = 0;
        }
        if (i > 0 && !zArr[0] && m8Var == this.h9 && m8Var.isShowing() && view2.isLaidOut()) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int height = (view2.getHeight() + iArr[1]) - (view.getHeight() - i);
            int i3 = hm.m;
            int i4 = this.k9;
            if (height > 0) {
                i2 = hm.L(8.0f) + height;
            } else {
                i2 = 0;
            }
            int max = Math.max(i3, i4 - i2);
            if (max != this.k9) {
                zArr[0] = true;
                int i5 = this.j9;
                this.k9 = max;
                m8Var.update(i5, max, -1, -1);
            }
        }
    }

    public final void gb() {
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.classGuid = ConnectionsManager.generateClassGuid();
        this.M7 = 0;
        this.C7 = false;
        this.D7 = true;
        this.z6.clear();
    }

    public final void gc(e97 e97Var) {
        bc(true, null, null, null, null, true, 0, null, false, 0L, e97Var, true);
    }

    public final void gd(boolean z) {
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
        if ((!k8() || this.x4) && this.a3 != null) {
            if (!this.g6) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (this.V4.size() > 1 && !this.X2) {
                objArr = 1;
            } else {
                objArr = null;
            }
            if (this.a3.getTag() != null) {
                objArr2 = 1;
            } else {
                objArr2 = null;
            }
            if (this.Z2.getTag() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.Y2.getTag() != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (objArr == null && !this.tc && !this.X2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (objArr != null && !this.tc && !this.X2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.tc && !this.X2) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (objArr2 == objArr && z3 == z7 && z4 == z5) {
                z8 = false;
            } else {
                AnimatorSet animatorSet = this.b3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.b3 = null;
                }
                if (z2) {
                    if (objArr != null) {
                        this.a3.setVisibility(0);
                    } else if (z5) {
                        this.Y2.setVisibility(0);
                    }
                    if (z7) {
                        this.Z2.setVisibility(0);
                        this.Z2.setAlpha(0.0f);
                        this.Z2.setScaleX(0.4f);
                        this.Z2.setScaleY(0.4f);
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.b3 = animatorSet2;
                    ImageView imageView = this.a3;
                    Property property = View.ALPHA;
                    if (z6) {
                        f10 = 1.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, property, f10);
                    ImageView imageView2 = this.a3;
                    Property property2 = View.SCALE_X;
                    if (z6) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.4f;
                    }
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property2, f11);
                    ImageView imageView3 = this.a3;
                    Property property3 = View.SCALE_Y;
                    if (z6) {
                        f12 = 1.0f;
                    } else {
                        f12 = 0.4f;
                    }
                    z8 = false;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView3, property3, f12);
                    ImageView imageView4 = this.Y2;
                    if (z5) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    num = 1;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView4, property, f13);
                    ImageView imageView5 = this.Y2;
                    if (z5) {
                        f14 = 1.0f;
                    } else {
                        f14 = 0.4f;
                    }
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(imageView5, property2, f14);
                    ImageView imageView6 = this.Y2;
                    if (z5) {
                        f15 = 1.0f;
                    } else {
                        f15 = 0.4f;
                    }
                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(imageView6, property3, f15);
                    RadialProgressView radialProgressView = this.Z2;
                    if (!z7) {
                        f16 = 0.0f;
                    } else {
                        f16 = 1.0f;
                    }
                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(radialProgressView, property, f16);
                    RadialProgressView radialProgressView2 = this.Z2;
                    if (!z7) {
                        f17 = 0.4f;
                    } else {
                        f17 = 1.0f;
                    }
                    ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(radialProgressView2, property2, f17);
                    RadialProgressView radialProgressView3 = this.Z2;
                    if (!z7) {
                        f18 = 0.4f;
                    } else {
                        f18 = 1.0f;
                    }
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(radialProgressView3, property3, f18));
                    this.b3.setInterpolator(r53.h);
                    this.b3.setDuration(360L);
                    this.b3.addListener(new cq1(this, z5, z6, z7));
                    this.b3.start();
                } else {
                    num = 1;
                    z8 = false;
                    ImageView imageView7 = this.Y2;
                    if (z5) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    imageView7.setAlpha(f);
                    ImageView imageView8 = this.Y2;
                    if (z5) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.4f;
                    }
                    imageView8.setScaleX(f2);
                    ImageView imageView9 = this.Y2;
                    if (z5) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.4f;
                    }
                    imageView9.setScaleY(f3);
                    ImageView imageView10 = this.Y2;
                    if (z5) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    imageView10.setVisibility(i);
                    ImageView imageView11 = this.a3;
                    if (z6) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    imageView11.setAlpha(f4);
                    ImageView imageView12 = this.a3;
                    if (z6) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.4f;
                    }
                    imageView12.setScaleX(f5);
                    ImageView imageView13 = this.a3;
                    if (z6) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.4f;
                    }
                    imageView13.setScaleY(f6);
                    ImageView imageView14 = this.a3;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    imageView14.setVisibility(i2);
                    RadialProgressView radialProgressView4 = this.Z2;
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    radialProgressView4.setAlpha(f7);
                    RadialProgressView radialProgressView5 = this.Z2;
                    if (z7) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.4f;
                    }
                    radialProgressView5.setScaleX(f8);
                    RadialProgressView radialProgressView6 = this.Z2;
                    if (z7) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.4f;
                    }
                    radialProgressView6.setScaleY(f9);
                    RadialProgressView radialProgressView7 = this.Z2;
                    if (z7) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    radialProgressView7.setVisibility(i3);
                }
                ImageView imageView15 = this.Y2;
                if (z5) {
                    num2 = num;
                } else {
                    num2 = null;
                }
                imageView15.setTag(num2);
                ImageView imageView16 = this.a3;
                if (objArr != null) {
                    num3 = num;
                } else {
                    num3 = null;
                }
                imageView16.setTag(num3);
                RadialProgressView radialProgressView8 = this.Z2;
                if (z7) {
                    num4 = num;
                } else {
                    num4 = null;
                }
                radialProgressView8.setTag(num4);
            }
            if (this.O2 != null) {
                if (k8() && !this.x4) {
                    boolean z9 = z8;
                    this.O2.c(z9 ? 1 : 0, 1, z9);
                    return;
                }
                this.O2.c((this.V4.size() - 1) - Collections.binarySearch(this.V4, Integer.valueOf(this.Z4), Comparator$CC.reverseOrder()), this.V4.size(), z2);
            }
        }
    }

    @Override
    public final lm5 getBackButtonState() {
        return lm5.a;
    }

    @Override
    public final su3 getEdgeToEdgeSupportMode() {
        return su3.c;
    }

    @Override
    public final be2 getGroupCall() {
        be2 be2Var;
        if (this.g4 == 0 && (be2Var = this.o8) != null && (be2Var.b instanceof TLRPC.TL_groupCall)) {
            return be2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.g4 == 2) {
            ArrayList arrayList = this.M6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hm.L(80.0f) + V6((s67) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public wqb getResourceProvider() {
        return this.Ca;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        yoa yoaVar;
        yoa yoaVar2;
        View view;
        t34 t34Var;
        t34 t34Var2;
        t34 t34Var3;
        t34 t34Var4;
        t34 t34Var5;
        t34 t34Var6;
        t34 t34Var7;
        t34 t34Var8;
        t34 t34Var9;
        t34 t34Var10;
        t34 t34Var11;
        t34 t34Var12;
        View view2;
        if (this.w7) {
            return null;
        }
        int i = 0;
        if (this.ya) {
            this.ya = false;
            return null;
        }
        t10 t10Var = new t10(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ee));
        arrayList.add(new csb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Fe));
        arrayList.add(new csb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ge));
        arrayList.add(new csb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.He));
        c8();
        arrayList.add(new csb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.G8));
        arrayList.add(new csb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.E8));
        arrayList.add(new csb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.F8));
        qr1 qr1Var = this.p1;
        if (qr1Var != null) {
            yoaVar = qr1Var.getTitleTextView();
        } else {
            yoaVar = null;
        }
        arrayList.add(new csb(yoaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.A8));
        qr1 qr1Var2 = this.p1;
        if (qr1Var2 != null) {
            yoaVar2 = qr1Var2.getTitleTextView();
        } else {
            yoaVar2 = null;
        }
        int i2 = brb.B8;
        arrayList.add(new csb(yoaVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        qr1 qr1Var3 = this.p1;
        if (qr1Var3 != null) {
            view = qr1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new csb(i2, view));
        arrayList.add(new csb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.C8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = brb.D8;
        arrayList.add(new csb(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.x8));
        s57 s57Var = (s57) getThemedDrawable("drawableMsgIn");
        s57 s57Var2 = (s57) getThemedDrawable("drawableMsgInMedia");
        s57 s57Var3 = (s57) getThemedDrawable("drawableMsgInSelected");
        s57 s57Var4 = (s57) getThemedDrawable("drawableMsgInMediaSelected");
        s57 s57Var5 = (s57) getThemedDrawable("drawableMsgOut");
        s57 s57Var6 = (s57) getThemedDrawable("drawableMsgOutMedia");
        s57 s57Var7 = (s57) getThemedDrawable("drawableMsgOutSelected");
        s57 s57Var8 = (s57) getThemedDrawable("drawableMsgOutMediaSelected");
        if (s57Var != null) {
            Drawable[] drawableArr = s57Var.A;
            int i4 = brb.ta;
            arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, drawableArr, (bsb) null, i4));
            arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, s57Var2.A, (bsb) null, i4));
            Drawable[] drawableArr2 = s57Var5.A;
            int i5 = brb.tb;
            arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, drawableArr2, (bsb) null, i5));
            arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, s57Var6.A, (bsb) null, i5));
        }
        if (!this.Ca.p(false)) {
            arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, new Drawable[]{s57Var5, s57Var6}, (bsb) null, brb.ub));
            arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, new Drawable[]{s57Var5, s57Var6}, (bsb) null, brb.vb));
            arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, new Drawable[]{s57Var5, s57Var6}, (bsb) null, brb.wb));
        }
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, new Drawable[]{s57Var7, s57Var8}, (bsb) null, brb.Sc));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.hd));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.id));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nd));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Tb));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Vd));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Zb));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Wd));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.ac));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.bc));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.nc));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.pc));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.oc));
        arrayList.add(new csb(this.A0, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.gf));
        this.Ca.getClass();
        qs1 qs1Var = this.g3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = brb.Je;
        arrayList.add(new csb(qs1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (bsb) null, i6));
        arrayList.add(new csb(this.T, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (bsb) null, i6));
        arrayList.add(new csb(this.a0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (bsb) null, brb.Ol));
        arrayList.add(new csb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Qe));
        arrayList.add(new csb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Re));
        arrayList.add(new csb(this.a0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (bsb) null, brb.bg));
        arrayList.add(new csb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.eg));
        ns1 ns1Var = this.a0;
        int i7 = brb.dg;
        arrayList.add(new csb(ns1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i7));
        arrayList.add(new csb(this.a0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i7));
        arrayList.add(new csb(this.a0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (bsb) null, brb.fg));
        arrayList.add(new csb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (bsb) null, brb.Uf));
        arrayList.add(new csb(this.a0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Xf));
        ns1 ns1Var2 = this.a0;
        if (ns1Var2 != null) {
            t34Var = ns1Var2.getEmojiView();
        } else {
            t34Var = null;
        }
        arrayList.add(new csb(t34Var, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Cf));
        ns1 ns1Var3 = this.a0;
        if (ns1Var3 != null) {
            t34Var2 = ns1Var3.getEmojiView();
        } else {
            t34Var2 = null;
        }
        arrayList.add(new csb(t34Var2, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Df));
        ns1 ns1Var4 = this.a0;
        if (ns1Var4 != null) {
            t34Var3 = ns1Var4.getEmojiView();
        } else {
            t34Var3 = null;
        }
        arrayList.add(new csb(t34Var3, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Ef));
        ns1 ns1Var5 = this.a0;
        if (ns1Var5 != null) {
            t34Var4 = ns1Var5.getEmojiView();
        } else {
            t34Var4 = null;
        }
        arrayList.add(new csb(t34Var4, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Gf));
        ns1 ns1Var6 = this.a0;
        if (ns1Var6 != null) {
            t34Var5 = ns1Var6.getEmojiView();
        } else {
            t34Var5 = null;
        }
        arrayList.add(new csb(t34Var5, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Hf));
        ns1 ns1Var7 = this.a0;
        if (ns1Var7 != null) {
            t34Var6 = ns1Var7.getEmojiView();
        } else {
            t34Var6 = null;
        }
        arrayList.add(new csb(t34Var6, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Jf));
        ns1 ns1Var8 = this.a0;
        if (ns1Var8 != null) {
            t34Var7 = ns1Var8.getEmojiView();
        } else {
            t34Var7 = null;
        }
        arrayList.add(new csb(t34Var7, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Kf));
        ns1 ns1Var9 = this.a0;
        if (ns1Var9 != null) {
            t34Var8 = ns1Var9.getEmojiView();
        } else {
            t34Var8 = null;
        }
        arrayList.add(new csb(t34Var8, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Of));
        ns1 ns1Var10 = this.a0;
        if (ns1Var10 != null) {
            t34Var9 = ns1Var10.getEmojiView();
        } else {
            t34Var9 = null;
        }
        arrayList.add(new csb(t34Var9, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Ff));
        ns1 ns1Var11 = this.a0;
        if (ns1Var11 != null) {
            t34Var10 = ns1Var11.getEmojiView();
        } else {
            t34Var10 = null;
        }
        arrayList.add(new csb(t34Var10, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Bf));
        ns1 ns1Var12 = this.a0;
        if (ns1Var12 != null) {
            t34Var11 = ns1Var12.getEmojiView();
        } else {
            t34Var11 = null;
        }
        arrayList.add(new csb(t34Var11, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.Mf));
        ns1 ns1Var13 = this.a0;
        if (ns1Var13 != null) {
            t34Var12 = ns1Var13.getEmojiView();
        } else {
            t34Var12 = null;
        }
        arrayList.add(new csb(t34Var12, 0, new Class[]{t34.class}, (String[]) null, (Drawable[]) null, t10Var, brb.If));
        ns1 ns1Var14 = this.a0;
        if (ns1Var14 != null) {
            p8c trendingStickersAlert = ns1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.S());
            }
            arrayList.add(new csb((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.a0.getStickersArrowDrawable()}, (bsb) null, brb.Nl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.N3;
            } else {
                view2 = this.O3;
            }
            arrayList.add(new csb(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.wj));
        }
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Pf));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Qf));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Rf));
        arrayList.add(new csb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bsb) null, brb.v7));
        arrayList.add(new csb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bsb) null, brb.u7));
        arrayList.add(new csb(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bsb) null, brb.A7));
        arrayList.add(new csb(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bsb) null, brb.y7));
        arrayList.add(new csb(this.O2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.d6));
        NumberTextView numberTextView = this.U2;
        int i9 = brb.We;
        arrayList.add(new csb(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i9));
        ImageView imageView = this.h3;
        int i10 = brb.z8;
        arrayList.add(new csb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i10));
        arrayList.add(new csb(this.i3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i10));
        arrayList.add(new csb(this.n1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Zc));
        arrayList.add(new csb(this.A0, 131072, new Class[]{hg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (bsb) null, brb.xf));
        b91 b91Var = this.S;
        int i11 = brb.cd;
        arrayList.add(new csb(b91Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i11));
        arrayList.add(new csb(this.q2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i11));
        arrayList.add(new csb(this.n1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i11));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.K6));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.k6));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Mc));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.lg));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.mg));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Kh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Lh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Mh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Oh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ph));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Qh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Rh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Sh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Th));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Uh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Vh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Wh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Zh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.ai));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.bi));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Xh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Yh));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.a7));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Jc));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.tk));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.vk));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.uk));
        int i12 = brb.wk;
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i12));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i12));
        o02 o02Var = this.Da;
        if (o02Var != null) {
            arrayList.add(new csb(o02Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i9));
            arrayList.add(new csb(o02Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ue));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((csb) obj).n = this.Ca;
        }
        return arrayList;
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable = this.Ca.getDrawable(str);
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final Paint getThemedPaint(String str) {
        Paint d = this.Ca.d(str);
        if (d != null) {
            return d;
        }
        return brb.T0(str);
    }

    public final void h5(boolean z) {
        if (this.F5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.M6;
                if (i < arrayList.size()) {
                    s67 s67Var = (s67) arrayList.get(i);
                    if (s67Var != null && s67Var.e1() == this.F5.e1() && s67.B0(s67Var.k) == s67.B0(this.F5.k)) {
                        this.F5 = s67Var;
                        ov1 ov1Var = this.D5;
                        if (ov1Var != null) {
                            ov1Var.a(s67Var);
                        }
                        if (z) {
                            w67 w67Var = this.x5;
                            if (w67Var != null) {
                                s67 s67Var2 = this.F5;
                                n67 n67Var = this.B5;
                                if (n67Var == null) {
                                    n67Var = T6(s67Var2.c1());
                                }
                                w67Var.f(s67Var2, n67Var, this.l6, this.D5);
                            }
                            D6();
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

    public final void h6() {
        if (this.e2 == null && getParentActivity() != null) {
            f6();
            if (this.b1 != null) {
                at1 at1Var = new at1(this, getParentActivity(), this, this.Ca);
                this.e2 = at1Var;
                this.b1.addView(at1Var, dve.r(-1, 36, 83));
                this.b1.i(12, this.e2);
                this.b1.h(this.e2);
            }
        }
    }

    public final int h7(s67 s67Var) {
        return g7(V6(s67Var, !TextUtils.isEmpty(this.h8))) - qb(s67Var);
    }

    public final boolean h8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.A0 != null && rha.c()) {
            Boolean bool = this.Ub;
            if (bool == null) {
                bool = Boolean.valueOf(ga6.e(360928));
                this.Ub = bool;
            }
            if (bool.booleanValue()) {
                int i = Integer.MAX_VALUE;
                int i2 = 0;
                for (int i3 = 0; i3 < this.A0.getChildCount(); i3++) {
                    i2 += this.A0.getChildAt(i3).getHeight();
                    int top = this.A0.getChildAt(i3).getTop();
                    if (top < i) {
                        i = top;
                    }
                }
                float f2 = i;
                if (f2 <= this.Q9) {
                    X4(this.fragmentBeginToShow);
                }
                boolean[] zArr = this.U6;
                boolean z3 = zArr[0];
                ArrayList arrayList = this.M6;
                if ((!z3 || ((this.d7 != 0 && !zArr[1]) || arrayList.isEmpty())) && this.Y6 && f2 > this.Q9 && (!arrayList.isEmpty() ? i2 != 0 : this.Tb)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !this.inTransitionAnimation || (frameLayout = this.f1) == null || frameLayout.getVisibility() != 0 || this.f1.getChildCount() <= 0) {
                    if (!z && this.f7 == 0) {
                        X4(this.fragmentBeginToShow);
                    }
                    if (rha.o() != 0 && !this.pa && this.fragmentBeginToShow) {
                        if (z && this.f7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable l = this.Ca.l();
                        nu1 nu1Var = this.m1;
                        if (nu1Var != null) {
                            l = nu1Var.getBackgroundImage();
                        }
                        if (l instanceof lj7) {
                            lj7 lj7Var = (lj7) l;
                            if (lj7Var.M != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    lj7Var.d();
                                    if (lj7Var.M) {
                                        lj7Var.h = 1.0f - ((lj7Var.h - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        lj7Var.d = true;
                                    }
                                }
                                lj7Var.M = z2;
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                lj7Var.L = f3;
                                lj7Var.x();
                            } else if (z2) {
                                lj7Var.x();
                            }
                        }
                    }
                    if (z || (this.f7 != 0 && System.currentTimeMillis() - this.f7 <= 200)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void h9(long j) {
        getMediaDataController().J0(j, j, true, this.classGuid, null);
    }

    public final void hb() {
        this.qc = null;
        this.oc = 0;
        this.pc = -1;
        this.rc = null;
        this.sc = null;
        this.y1.d(false);
    }

    public final void hc(boolean z, TLRPC.WebPage webPage, boolean z2) {
        cc(z, null, null, webPage, true, 0, null, z2, 0L, true);
    }

    public final void hd(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.hd(int, boolean):void");
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        s67 s67Var = this.m4;
        if (s67Var != null && s67Var.M1() == 0 && de2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public TLRPC.User i() {
        return this.f;
    }

    public final void i5() {
        rs1 rs1Var;
        qs1 qs1Var;
        qs1 qs1Var2;
        ns1 ns1Var = this.a0;
        if (ns1Var != null && ns1Var.o4) {
            MediaController.z().O = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !de2.v(chat)) {
            MediaController.z().O = false;
        } else if (!a.x && (((rs1Var = this.d1) == null || rs1Var.getVisibility() != 0) && (((qs1Var = this.T) == null || qs1Var.getVisibility() != 0) && ((qs1Var2 = this.g3) == null || qs1Var2.getVisibility() != 0)))) {
            MediaController.z().O = true;
        } else {
            MediaController.z().O = false;
        }
    }

    public final void i6() {
        if (this.N3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Ca);
            this.N3 = undoView;
            undoView.setAdditionalTranslationY(hm.L(51.0f));
            this.m1.addView(this.N3, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final int i7(View view) {
        fd4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom()) + "} chatHeight=" + this.A0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.A0.getPaddingBottom());
        return (this.A0.getMeasuredHeight() - view.getBottom()) - this.A0.getPaddingBottom();
    }

    public final boolean i8() {
        if (this.f != null && this.h == null && this.g4 == 0 && getMessagesController().s2(this.f.id)) {
            return true;
        }
        return false;
    }

    public final void i9() {
        if (this.o5) {
            this.o5 = false;
            MediaController z = MediaController.z();
            if (z.I() && !z.J() && z.h1 == this.classGuid) {
                z.H0(false);
            }
        }
    }

    public final void ia() {
        U4(5, this.e1, true);
        U4(1, this.a0, false);
        U4(4, this.g3, true);
        U4(3, this.d1, false);
        U4(2, this.T, false);
        float f = this.vd.e;
        hof hofVar = this.Ad;
        float B = ow6.B(1.0f, f, 1.0f - ((float[]) hofVar.b)[5], 1.0f);
        aw1 aw1Var = this.e1;
        if (aw1Var != null) {
            aw1Var.setTotalVisibilityFactor(B);
        }
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            ns1Var.setTranslationY(hm.L(54.0f) * B);
        }
        qs1 qs1Var = this.g3;
        if (qs1Var != null) {
            qs1Var.setTranslationY(hm.L(54.0f) * B);
        }
        rs1 rs1Var = this.d1;
        if (rs1Var != null) {
            rs1Var.setTranslationY(hm.L(54.0f) * B);
        }
        qs1 qs1Var2 = this.T;
        if (qs1Var2 != null) {
            qs1Var2.setTranslationY(hm.L(54.0f) * B);
        }
        db2 db2Var = this.U;
        if (db2Var != null) {
            db2Var.setInputBubbleAlpha((int) ((1.0f - B) * 255.0f));
            this.U.setInputBubbleTranslationY(hm.L(54.0f) * B);
        }
        rs1 rs1Var2 = this.d1;
        fn0 fn0Var = this.td;
        if (rs1Var2 != null) {
            rs1Var2.setTotalVisibilityFactor((1.0f - fn0Var.e) * ((float[]) hofVar.b)[3]);
        }
        ge2 ge2Var = this.na;
        if (ge2Var != null) {
            float f2 = fn0Var.e;
            if (ge2Var.T != f2) {
                ge2Var.T = f2;
                this.fragmentView.invalidate();
            }
        }
        C5();
    }

    public final void ib(defpackage.bd2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.ib(bd2):void");
    }

    public final void ic(boolean z) {
        if (this.m3 != null && !b8()) {
            if (this.m3.getTag() == null) {
                AnimatorSet animatorSet = this.v3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.m3.setTag(1);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.v3 = animatorSet2;
                animatorSet2.setDuration(150L);
                this.v3.playTogether(ObjectAnimator.ofFloat(this.m3, View.ALPHA, 1.0f));
                this.v3.addListener(new zq1(this, (byte) 4));
                this.v3.start();
            }
            if (!z) {
                Q7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void id() {
        s67 s67Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.x4 && !this.X4.isEmpty() && this.V4.size() == 1 && ((Integer) this.V4.get(0)).intValue() == c() + 1) {
            s67Var = (s67) this.X4.get(this.V4.get(0));
        } else {
            s67Var = null;
        }
        this.n4 = s67Var;
        if (this.x4 && s67Var != null && (message = s67Var.k) != null && (tL_forumTopic = this.r4) != null && !s67.u5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.n4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (de2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!de2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.n4 = null;
        }
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int w0;
        if (c8()) {
            wqb resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                w0 = resourceProvider.f(brb.w8);
            } else {
                w0 = brb.w0(null, brb.w8, true);
            }
            if (co2.h(w0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = brb.I.o();
        } else {
            z = this.vc;
        }
        return !z;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        o3c o3cVar;
        kt1 kt1Var;
        y39 y39Var;
        if ((this.g4 == 5 && (this.M6.isEmpty() || this.s4 == 0)) || (((o3cVar = this.n0) != null && (o3cVar.y > 0.0f || o3cVar.c0)) || this.z9 || this.xd.f || !this.L9 || (((kt1Var = this.db) != null && kt1Var.s) || ((y39Var = this.va) != null && y39Var.a())))) {
            return false;
        }
        return true;
    }

    public final boolean j5(boolean z, boolean z2) {
        ns1 ns1Var = this.a0;
        if (ns1Var == null || !ns1Var.X0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
            boolean z3 = this.a0.d1;
            ie ieVar = alertDialog$Builder.a;
            if (z3) {
                ieVar.S = nd6.M0(2131751328, null);
                ieVar.U = nd6.M0(2131751329, null);
            } else {
                ieVar.S = nd6.M0(2131751325, null);
                ieVar.U = nd6.M0(2131751326, null);
            }
            alertDialog$Builder.j(nd6.M0(2131751327, null), new t51((byte) 2, this, z2));
            alertDialog$Builder.g(nd6.M0(2131751704, null), null);
            showDialog(ieVar);
            return true;
        }
        return true;
    }

    public final ArrayList j6(s67 s67Var, boolean z) {
        ArrayList t = te4.t(s67Var);
        int e1 = s67Var.e1();
        s67Var.A0();
        if (e1 != 0) {
            ArrayList arrayList = this.M6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                s67 s67Var2 = (s67) arrayList.get(size);
                if ((s67.B0(s67Var2.k) != this.d7 || s67.B0(s67Var.k) == this.d7) && (((this.h == null && s67Var2.e1() > e1) || (this.h != null && s67Var2.e1() < e1)) && ((s67.Q4(s67Var2.k) || s67Var2.g4()) && !s67Var2.R4() && !s67Var2.f4() && (!z || (s67Var2.k.media_unread && !s67Var2.N3()))))) {
                    t.add(s67Var2);
                }
            }
        }
        return t;
    }

    public final qv1 j7() {
        qv1 qv1Var = this.md;
        if (qv1Var == null) {
            qv1 qv1Var2 = new qv1(this);
            this.md = qv1Var2;
            return qv1Var2;
        }
        return qv1Var;
    }

    public final boolean j8() {
        if (getUserConfig().e() == a() && !getMessagesController().G1().b && getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void j9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        if (tL_error == null) {
            iu6.d0(this.currentAccount).H0(false, true, null);
            ma(user.id, this.C8, false);
        }
    }

    public final void ja(boolean z, boolean z2) {
        if (this.S3) {
            hm.d3(new mz(this, (byte) 17), 200L);
            if (z2) {
                this.S3 = false;
            }
        }
        if (z && !this.nb) {
            hm.V2(getParentActivity(), this.classGuid);
        }
    }

    public final void jb() {
        lj7 j;
        xv1 xv1Var = this.Ca;
        if (xv1Var != null) {
            Drawable l = xv1Var.l();
            if (this.fragmentView != null) {
                l = this.m1.getBackgroundImage();
            }
            if (l instanceof j92) {
                l = ((j92) l).c(true);
            }
            if (l instanceof lj7) {
                ((lj7) l).v(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof s57) && (j = ((s57) themedDrawable).j()) != null) {
                j.v(false);
            }
        }
    }

    public final void jc(boolean z) {
        if (this.n3 != null && !b8()) {
            if (this.n3.getTag() == null) {
                ValueAnimator valueAnimator = this.w3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.n3.setTag(1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x3, 1.0f);
                this.w3 = ofFloat;
                ofFloat.setDuration(150L);
                this.w3.addUpdateListener(new qm1(this, (byte) 3));
                this.w3.addListener(new zq1(this, (byte) 6));
                this.w3.start();
            }
            if (!z) {
                Q7();
                this.p3 = (short) 1000;
            }
        }
    }

    public final void jd(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.B1 > 0 && ((i = this.g4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.y1.e(4, z2, z);
        this.y1.c(4, this.B1, z);
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        F6(str, null);
        if (r5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                haa b = haa.b(str, this.l6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = X6();
                z3 = z2;
                b.L = z3;
                b.Q = j2;
                b.R = k7();
                b.T = this.y5;
                jaa.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.l6, false, false, true, 0, 0, null, -1, j2, k7(), this.y5);
            k5 accountInstance = getAccountInstance();
            jaa.U(i, this.l6, j, j2, k7(), accountInstance, this.D5, null, this.F5, this.m4, this.H5, this.y5, null, X6(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            E4();
        }
    }

    public final void k5() {
        if (!this.Kc) {
            this.Kc = true;
            if (!this.Lc && this.g4 == 0 && !getMessagesController().G1().b && getMessagesController().G1().c() > 2) {
                if (this.K1 != null && ye7.f1().getInt("savedhint", 0) < 1) {
                    this.K1.w();
                    this.Lc = true;
                    ye7.f1().edit().putInt("savedhint", ye7.f1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", ye7.f1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.L1 != null && ye7.f1().getInt("savedsearchhint", 0) < 1) {
                    this.L1.w();
                    this.Lc = true;
                    ye7.f1().edit().putInt("savedsearchhint", ye7.f1().getInt("savedsearchhint", 0) + 1).apply();
                } else {
                    l5();
                }
            }
        }
    }

    public final void k6(int i, int i2, boolean z) {
        this.D0.N.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.M6;
            if (i3 >= arrayList.size()) {
                break;
            }
            s67 s67Var = (s67) arrayList.get(i3);
            int i4 = s67Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.D0.N.add(s67Var);
            }
            i3++;
        }
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            wr1Var.setEmptyView(null);
        }
        if (this.D0.N.isEmpty()) {
            tc(true);
        }
        iu1 iu1Var = this.D0;
        iu1Var.M = true;
        iu1Var.J(true);
        i6();
        UndoView undoView = this.N3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.l6, 81, new np1(this, i, i2, z), new go1(this, (byte) 18));
    }

    public final long k7() {
        s67 s67Var;
        TLRPC.Message message;
        s67 s67Var2;
        TLRPC.Message message2;
        if (!de2.p0(this.e) || !de2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.s4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (s67Var2 = this.H5) != null && (message2 = s67Var2.k) != null) {
            return fh3.n(message2.saved_peer_id);
        }
        if (i == 0 && (s67Var = this.F5) != null && (message = s67Var.k) != null) {
            return fh3.n(message.saved_peer_id);
        }
        return j;
    }

    public final boolean k8() {
        if (this.m4 != null) {
            return true;
        }
        return false;
    }

    public final void k9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ye7.t1(this.currentAccount).p1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new kp1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void ka() {
        this.R4 = true;
        ou1 ou1Var = this.v9;
        hm.r(ou1Var.f0);
        ou1Var.z = false;
        hn1 hn1Var = new hn1(this, (byte) 29);
        int i = this.V7;
        if (i != 0) {
            tb(i, 0, false, this.U7 ? 1 : 0, true, 0, null, null, hn1Var);
            return;
        }
        int i2 = this.T7;
        if (i2 > 0) {
            tb(i2, 0, true, this.U7 ? 1 : 0, true, 0, null, null, hn1Var);
            return;
        }
        sb(!this.Ob, hn1Var);
        this.Ob = false;
        if (!this.V4.isEmpty()) {
            this.c5 = true;
            this.b5 = ((Integer) this.V4.get(0)).intValue();
        }
    }

    public final void kb() {
        boolean z;
        s67 s67Var;
        CharSequence charSequence;
        boolean z2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j;
        rs1 rs1Var;
        ns1 ns1Var = this.a0;
        if (ns1Var != null && ns1Var.s2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.m5 && ns1Var != null && (rs1Var = this.d1) != null && rs1Var.getVisibility() != 0) {
            s67Var = this.F5;
            charSequence = hm.m1(this.a0.getDraftMessage());
            z = this.a0.N3;
        } else {
            z = true;
            s67Var = null;
            charSequence = null;
        }
        if (this.E5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        iu6 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && hm.W0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Y = mediaDataController.Y(charSequenceArr, z2, false);
        long N5 = N5(s67Var);
        TLRPC.DraftMessage T = getMediaDataController().T(this.l6, N5);
        if (T != null) {
            richMessage = T.rich_message;
        } else {
            richMessage = null;
        }
        iu6 mediaDataController2 = getMediaDataController();
        long j2 = this.l6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (s67Var != null && !s67Var.p && s67Var.j1 == null && !this.E5) {
            message = s67Var.k;
        } else {
            message = null;
        }
        ov1 ov1Var = this.D5;
        e97 e97Var = this.y5;
        if (e97Var != null) {
            suggestedPost = e97Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        ns1 ns1Var2 = this.a0;
        if (ns1Var2 != null) {
            j = ns1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.U1(j2, N5, charSequence2, Y, message, ov1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final boolean kc() {
        ns1 ns1Var = this.a0;
        if (ns1Var != null && ns1Var.getVisibility() == 0) {
            SharedPreferences f1 = ye7.f1();
            if (!f1.getBoolean("gifhint", false)) {
                f1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.t2 == null) {
                    if (!this.t5) {
                        ns1 ns1Var2 = this.a0;
                        if (ns1Var2 != null) {
                            ns1Var2.a0();
                            iu6.d0(ns1Var2.R).Y0(true, true, false, 0);
                            mz1 mz1Var = ns1Var2.V0;
                            mz1Var.K(false, false);
                            mz1Var.P(false, false);
                            mz1Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        nu1 nu1Var = this.m1;
                        int indexOfChild = nu1Var.indexOfChild(this.U);
                        if (indexOfChild != -1) {
                            ns1 ns1Var3 = this.a0;
                            ns1Var3.a0();
                            iu6.d0(ns1Var3.R).Y0(true, true, false, 0);
                            mz1 mz1Var2 = ns1Var3.V0;
                            mz1Var2.K(false, false);
                            mz1Var2.P(false, false);
                            mz1Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.L2 = view;
                            view.setBackgroundResource(2131232691);
                            int i = indexOfChild + 1;
                            nu1Var.addView(this.L2, i, dve.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            ei5 x4 = x4(310.0f, 3, i, false);
                            this.t2 = x4;
                            x4.d = 2300L;
                            x4.u(nd6.M0(2131743889, null));
                            this.L2.setAlpha(0.0f);
                            this.L2.animate().alpha(1.0f).setDuration(300L).start();
                            View emojiButton = this.a0.getEmojiButton();
                            if (emojiButton != null) {
                                this.t2.y(emojiButton, true);
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void kd(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.A1 > 0 && ((i = this.g4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.y1.e(3, z2, z);
        this.y1.c(3, this.A1, z);
    }

    public final void l5() {
        bd2 bd2Var;
        ei5 ei5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        ei5 ei5Var2 = this.M1;
        if (ei5Var2 != null && !ei5Var2.W && !this.Nc && this.Kc && !this.xd.f && System.currentTimeMillis() - this.Mc > 1800 && ye7.f1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.A0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.A0.getChildAt(childCount);
                    if (childAt instanceof bd2) {
                        bd2Var = (bd2) childAt;
                        m79 m79Var = bd2Var.O;
                        s67 primaryMessageObject = bd2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !m79Var.s.isEmpty()) {
                            bd2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + m79Var.c;
                            if (f >= hm.L(240.0f) && f <= (hm.q.y - hm.L(25.0f)) - hm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    bd2Var = null;
                    break;
                }
            }
            if (bd2Var != null) {
                m79 m79Var2 = bd2Var.O;
                this.Nc = true;
                bd2Var.getLocationInWindow(iArr);
                this.M1.setTranslationY(((iArr[1] - ei5Var.getTop()) - hm.L(120.0f)) + m79Var2.c);
                this.M1.p(0.0f, (((j79) m79Var2.s.get(0)).z / 2.0f) + (-hm.L(16.0f)) + iArr[0] + m79Var2.b);
                this.M1.w();
                ye7.f1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            hm.r(new mz(this, (byte) 16));
            hm.d3(new mz(this, (byte) 16), 2000L);
        }
    }

    public final void l6(bd2 bd2Var, s67 s67Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        bd2 bd2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        s67 s67Var2 = s67Var;
        final tv0 tv0Var = new tv0(this, s67Var2, characterStyle, (byte) 26);
        bw5 J = bw5.J(this, bd2Var);
        ex9 ex9Var = new ex9(getParentActivity(), this.Ca);
        J.p = new dn1(ex9Var, (byte) 0);
        if (!str.startsWith("video?") && !m11.g(Uri.parse(str), false, null)) {
            z = true;
        } else {
            z = false;
        }
        boolean U2 = getMessagesController().U2(str);
        if (U2 && z) {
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
            i = 2131232271;
            z5 = z3;
            characterStyle2 = characterStyle;
            z6 = z2;
            bd2Var2 = bd2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231930;
            } else {
                i3 = 2131232271;
            }
            if (z2 && !z3) {
                i4 = 2131747486;
            } else {
                i4 = 2131747512;
            }
            String M0 = nd6.M0(i4, null);
            z4 = z;
            i = 2131232271;
            str2 = "mailto:";
            hc7 hc7Var = new hc7(this, str, characterStyle, s67Var2, bd2Var, z2, z3, tv0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            s67Var2 = s67Var2;
            z6 = z2;
            bd2Var2 = bd2Var;
            J.b(i3, M0, hc7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            J.b(i, nd6.M0(2131747488, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    tv0 tv0Var2 = tv0Var;
                    zv1 zv1Var = this;
                    switch (b) {
                        case 0:
                            zv1Var.T8(tv0Var2, str3);
                            return;
                        default:
                            zv1Var.U8(tv0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !U2) {
            J.b(2131231930, nd6.M0(2131747486, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    tv0 tv0Var2 = tv0Var;
                    zv1 zv1Var = this;
                    switch (b) {
                        case 0:
                            zv1Var.T8(tv0Var2, str3);
                            return;
                        default:
                            zv1Var.U8(tv0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia m1 = s67.m1(s67Var2);
        if ((m1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = m1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            J.b(2131231839, nd6.M0(2131747485, null), new fn1(this, s67Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751696;
        } else if (startsWith) {
            i2 = 2131751694;
        } else {
            i2 = 2131751695;
        }
        J.b(2131232109, nd6.M0(i2, null), new lh(this, str, s67Var2, startsWith, (byte) 5), false);
        if (U2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            J.b(2131232521, nd6.M0(2131742540, null), new hm1(this, str, (byte) 2), false);
        }
        ex9Var.e(J);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            ex9Var.f(bd2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof kbc) {
            String d = m11.d(((kbc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            ex9Var.f(bd2Var2, characterStyle2, spannableString2, false);
        } else {
            ex9Var.f(bd2Var2, characterStyle2, null, false);
        }
        showDialog(ex9Var);
    }

    public final int l7() {
        return this.m1.getBackgroundSizeY();
    }

    public final boolean l8() {
        if (d8()) {
            return getMessagesController().G1().e();
        }
        m4c m4cVar = this.g2;
        if (m4cVar == null || !m4cVar.a.f) {
            return false;
        }
        if (!de2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!nec.w(user) || !user.bot_forum_sidebar) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void l9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        if (tL_error == null) {
            tL_attachMenuBot.side_menu_disclaimer_needed = false;
            tL_attachMenuBot.inactive = false;
            iu6.d0(this.currentAccount).H0(false, true, null);
            ma(user.id, this.C8, false);
        }
    }

    public final void lb() {
        bd2 bd2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.A0.getChildCount()) {
                break;
            }
            View childAt = this.A0.getChildAt(i);
            if ((childAt instanceof hg2) && childAt.getBottom() > 0 && childAt.getTop() < this.A0.getHeight()) {
                bd2Var = childAt;
                break;
            }
            if (childAt instanceof bd2) {
                bd2 bd2Var2 = (bd2) childAt;
                int min = Math.min(bd2Var2.getBottom(), this.A0.getHeight()) - Math.max(0, bd2Var2.getTop());
                if (min > i2) {
                    bd2Var = bd2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (bd2Var != null) {
            zr1 zr1Var = this.C0;
            this.A0.getClass();
            zr1Var.h1(RecyclerView.S(bd2Var), bd2Var.getTop() - ((int) this.Q9), false);
        }
    }

    public final void lc() {
        TLRPC.ChatFull chatFull = this.r8;
        if (chatFull != null && !this.I5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                hm.d3(new mz(this, (byte) 4), 1000L);
            }
        }
    }

    public final void ld(boolean z) {
        String M0;
        if (this.g4 != 3 && !nec.w(this.f)) {
            qr1 qr1Var = this.p1;
            if (qr1Var != null && this.s4 != 0) {
                if (this.x4) {
                    Cd();
                } else {
                    boolean z2 = this.v4;
                    s67 s67Var = this.m4;
                    if (z2) {
                        if (s67Var != null && s67Var.x2()) {
                            this.p1.setTitle(nd6.G(this.m4.M1(), "Comments", new Object[0]));
                        } else {
                            this.p1.setTitle(nd6.M0(2131751929, null));
                        }
                    } else if (s67Var != null) {
                        qr1Var.setTitle(nd6.G(s67Var.M1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.q4 != null) {
                if (this.m4.M1() == 0) {
                    if (this.v4) {
                        M0 = nd6.M0(2131747925, null);
                    } else {
                        M0 = nd6.M0(2131747867, null);
                    }
                } else {
                    M0 = nd6.M0(2131751308, null);
                }
                s67 s67Var2 = this.q4;
                s67Var2.k.message = M0;
                s67Var2.v = M0;
                if (z) {
                    this.D0.M(s67Var2, true, false);
                }
            }
        }
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        F6(((iaa) arrayList.get(0)).d, ((iaa) arrayList.get(0)).i);
        jaa.W(getAccountInstance(), arrayList, this.l6, this.F5, this.m4, null, this.D5, true, false, this.H5, null, z, i, 0, ((iaa) arrayList.get(0)).t, null, X6(), 0L, false, j, k7(), this.y5, null, false);
        E4();
        if (i != 0) {
            int i2 = this.h4;
            if (i2 == -1) {
                this.h4 = 0;
                i2 = 0;
            }
            this.h4 = arrayList.size() + i2;
            nd(true);
        }
    }

    public final void m5(boolean z) {
        int i;
        if (this.C0 != null && !this.I5 && !this.D0.M && !this.x7) {
            final int i2 = 0;
            int i3 = -1;
            final int i4 = -1;
            for (int i5 = 0; i5 < this.A0.getChildCount(); i5++) {
                int S = RecyclerView.S(this.A0.getChildAt(i5));
                if (S != -1) {
                    if (i4 == -1 || S < i4) {
                        i4 = S;
                    }
                    if (i3 == -1 || S > i3) {
                        i3 = S;
                    }
                    i2++;
                }
            }
            iu1 iu1Var = this.D0;
            if (iu1Var.O) {
                int i6 = iu1Var.F;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().R0();
                    return;
                }
                return;
            }
            final int b = iu1Var.b();
            if (z) {
                i = 25;
            } else {
                i = 5;
            }
            final int i7 = i;
            if (this.g4 == 7) {
                if ((b - i4) - i2 <= i7 && !this.Y6 && !this.U6[0]) {
                    this.Y6 = true;
                    this.z6.add(Integer.valueOf(this.n6));
                    wg5 a = wg5.a(this.currentAccount);
                    String str = this.J3;
                    int i8 = this.classGuid;
                    int i9 = this.d4;
                    int i10 = this.n6;
                    this.n6 = i10 + 1;
                    a.e(i8, i9, i10, str);
                    return;
                }
                return;
            }
            hm.c3(new Runnable() {
                @Override
                public final void run() {
                    zv1.this.q8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void m6(CharacterStyle characterStyle, boolean z, s67 s67Var, bd2 bd2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        s67 s67Var2;
        s67 s67Var3;
        s67 s67Var4;
        TLRPC.WebPage webPage2;
        s67 s67Var5;
        bd2 bd2Var2;
        s67 messageObject;
        ArrayList arrayList;
        n67 n67Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!a8() && (s67Var == null || (message = s67Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            bd2 bd2Var3 = null;
            if (characterStyle instanceof hbc) {
                if (objArr == null || a() == 489000) {
                    hbc hbcVar = (hbc) characterStyle;
                    hm.g(hbcVar.a.subSequence(hbcVar.b, hbcVar.c).toString());
                    i6();
                    UndoView undoView = this.N3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && bd2Var != null) {
                    bd2Var.i3(-1);
                }
            } else if (characterStyle instanceof lbc) {
                TLRPC.User Y1 = getMessagesController().Y1(Utilities.A(((lbc) characterStyle).getURL()));
                if (Y1 != null) {
                    ye7.t1(this.currentAccount).J3(Y1, null, this, 0);
                }
                if (z && bd2Var != null) {
                    bd2Var.i3(-1);
                }
                Z9(s67Var, false, false);
            } else if (characterStyle instanceof qp4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((qp4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = bd2Var.getMessageObject()) == null) {
                    bd2Var2 = bd2Var;
                } else {
                    if (messageObject.c1() != 0 && (n67Var = (n67) this.P6.f(messageObject.c1())) != null) {
                        arrayList = n67Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = te4.t(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = nd6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    bw5 J = bw5.J(this, bd2Var);
                    ex9 ex9Var = new ex9(getParentActivity(), this.Ca);
                    J.p = new dn1(ex9Var, (byte) 0);
                    J.b(2131232109, nd6.M0(2131746027, null), new mn1(this, ex9Var, A, (byte) 0), false);
                    bd2Var2 = bd2Var;
                    J.b(2131232083, nd6.M0(2131746028, null), new vc7(this, J, messageObject, bd2Var, A, tL_messageEntityFormattedDate, ex9Var, (byte) 5), false);
                    J.b(2131232268, nd6.M0(2131746026, null), new nn1(this, J, e, tL_messageEntityFormattedDate, arrayList2, ex9Var, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    ex9Var.e(J);
                    ex9Var.f(bd2Var2, characterStyle, spannableString, false);
                    showDialog(ex9Var);
                }
                if (bd2Var2 != null) {
                    bd2Var2.i3(-1);
                }
            } else if (characterStyle instanceof ibc) {
                String url = ((ibc) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    n6(bd2Var, characterStyle, url.substring(4));
                    if (z && bd2Var != null) {
                        bd2Var.i3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.G6;
                if (s67Var != null) {
                    if (url.startsWith("/")) {
                        if (fbc.h) {
                            ns1 ns1Var = this.a0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            ns1Var.N1(s67Var, url, z, z4);
                            if (!z && this.a0.getFieldText() == null) {
                                E7(false);
                            }
                        }
                        if (z && bd2Var != null) {
                            bd2Var.i3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (s67Var.d5()) {
                            webPage2 = s67Var.k.media.webpage;
                            s67Var4 = s67Var;
                        } else {
                            s67 s67Var6 = s67Var.C;
                            if (s67Var6 != null && s67Var6.d5()) {
                                s67Var4 = s67Var.C;
                                webPage2 = s67Var4.k.media.webpage;
                            } else {
                                s67Var4 = s67Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            nw3.J0(this, s67Var4, this.eb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, Y7());
                            return;
                        }
                        if (!s67.K4(s67Var4.k) && (s67Var5 = s67Var4.C) != null) {
                            if (s67.B0(s67Var5.k) == this.l6) {
                                c = 0;
                            }
                            s67 s67Var7 = (s67) sparseArrayArr[c].get(s67Var4.C.e1());
                            if (s67Var7 == null) {
                                s67Var4 = s67Var4.C;
                            } else {
                                s67Var4 = s67Var7;
                            }
                        } else {
                            bd2Var3 = bd2Var;
                        }
                        s67Var4.c0 = intValue / ((float) s67Var4.L0());
                        xa(bd2Var3, s67Var4);
                        return;
                    }
                }
                if (s67Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!s67Var.I3() && (s67Var3 = s67Var.C) != null) {
                        if (s67.B0(s67Var3.k) == this.l6) {
                            c2 = 0;
                        }
                        s67Var2 = (s67) sparseArrayArr[c2].get(s67Var.C.e1());
                    } else {
                        s67Var2 = s67Var;
                    }
                    if (s67Var2 != null) {
                        float f = intValue2;
                        float L0 = f / ((float) s67Var2.L0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(s67Var2)) {
                            s67Var2.b0 = L0;
                            mediaController.k0(s67Var2, L0);
                            if (mediaController.G()) {
                                mediaController.V(s67Var2);
                            }
                        } else {
                            s67Var2.c0 = f / ((float) s67Var2.L0());
                            mediaController.V(s67Var2);
                        }
                        if (z && bd2Var != null) {
                            bd2Var.i3(-1);
                        }
                        if (!s67.Q4(s67Var2.k)) {
                            showDialog(new i30(getParentActivity(), this.Ca));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c C = c.C(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    q9a q9aVar = new q9a(this, bd2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        cr1 aa = aa(bd2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (aa != null) {
                            aa.b = new on1(zArr, (byte) 0);
                            aa.d();
                        }
                        C.j0(new pn1(this, zArr, aa, userArr, q9aVar, (byte) 0), substring);
                    } else {
                        q9aVar.run();
                    }
                    if (bd2Var != null) {
                        bd2Var.i3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    cr1 aa2 = aa(bd2Var, characterStyle);
                    TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
                    tL_payments_getBankCardData.number = substring2;
                    aa2.b = new um1(this, getConnectionsManager().sendRequest(tL_payments_getBankCardData, new io0(this, aa2, bd2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().s3, 1, true), (byte) 5);
                    aa2.d();
                    bd2Var.i3(-1);
                } else {
                    pa(characterStyle, url, z, bd2Var, s67Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    n6(bd2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    l6(bd2Var, s67Var, characterStyle, url2);
                    if (bd2Var != null) {
                        bd2Var.i3(-1);
                    }
                } else {
                    Z9(s67Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        m11.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof kbc;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || hm.D3(url2)) {
                        if (s67Var != null) {
                            i2 = s67Var.e1();
                        } else {
                            i2 = 0;
                        }
                        if (ua(url2, bd2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (s67Var != null) {
                            TLRPC.MessageMedia messageMedia = s67Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = s67Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || m11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    hb4.g.P(url2);
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(s67Var) == null) {
                                        createArticleViewer(false).L(s67Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (s67Var != null) {
                            i = s67Var.e1();
                        } else {
                            i = 0;
                        }
                        if (!ua(url2, bd2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (m11.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Pa(2, url2, characterStyle, bd2Var, z2);
                }
            }
        }
    }

    public final float m7(View view) {
        return ((view.getY() + this.actionBar.getMeasuredHeight()) - this.m1.getBackgroundTranslationY()) - ((1.0f - this.V9) * this.Q9);
    }

    public final void m8(int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        int i4;
        ArrayList arrayList = this.M6;
        if (!arrayList.isEmpty()) {
            s67 s67Var = (s67) b10.g(1, arrayList);
            if ((((s67) arrayList.get(0)).k.date >= i && s67Var.k.date <= i) || (s67Var.k.date >= i && this.U6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    s67 s67Var2 = (s67) arrayList.get(size);
                    if (s67Var2.k.date >= i && s67Var2.e1() != 0) {
                        int e1 = s67Var2.e1();
                        if (s67.B0(s67Var2.k) == this.d7) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                        J(e1, 0, i4, 0, false, true);
                        return;
                    }
                }
            } else if (!fh3.B(this.l6)) {
                int M0 = this.C0.M0();
                int K0 = this.C0.K0();
                while (true) {
                    if (K0 <= M0) {
                        iu1 iu1Var = this.D0;
                        int i5 = iu1Var.K;
                        if (K0 >= i5 && K0 < iu1Var.L && (message = ((s67) arrayList.get(K0 - i5)).k) != null) {
                            if (message.date < i) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            if (x()) {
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
                this.p9.n(i2);
                ie ieVar = this.hc;
                if (ieVar != null) {
                    ieVar.dismiss();
                }
                gd(false);
                ie ieVar2 = new ie(3, this.Ca, getParentActivity());
                this.hc = ieVar2;
                ieVar2.setOnCancelListener(this.Ka);
                this.hc.q(1000L);
                int i6 = this.n6;
                this.r9 = i6;
                this.t9 = false;
                this.z6.add(Integer.valueOf(i6));
                this.s9 = 0;
                this.u9 = false;
                ye7 messagesController = getMessagesController();
                long j = this.l6;
                long j2 = this.d7;
                int i7 = this.classGuid;
                int i8 = this.g4;
                long j3 = this.s4;
                int i9 = this.C4;
                int i10 = this.n6;
                this.n6 = i10 + 1;
                messagesController.h3(j, j2, false, 30, 0, i, true, 0, i7, 4, i8, j3, i9, i10, this.x4);
                this.m3.setAlpha(0.0f);
                this.m3.setTag(null);
                this.x3 = 0.0f;
                Uc();
                this.n3.setTag(null);
            }
        }
    }

    public final void m9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ye7.t1(this.currentAccount).p1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new kp1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void ma(long j, String str, boolean z) {
        na();
        f51 f51Var = this.Y1;
        if (f51Var != null) {
            f51Var.y1(j, str, z, false);
        }
    }

    public final void mb(defpackage.s67 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.mb(s67):void");
    }

    public final void mc(s67 s67Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        v31 G = d41.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new im1(this, i);
        G.k(true);
        this.V3 = s67Var;
        this.W3 = i;
    }

    public final void md(int i, s67 s67Var) {
        s67 s67Var2;
        SparseArray sparseArray = this.I6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (s67Var == null) {
            s67Var2 = new s67(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            s67Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            s67 s67Var3 = (s67) this.G6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (s67Var3 != null) {
                if (s67Var == null) {
                    s67Var3.C = s67Var2;
                } else {
                    s67Var3.C = s67Var;
                }
                iu1 iu1Var = this.D0;
                if (iu1Var != null) {
                    iu1Var.M(s67Var3, true, false);
                }
            }
        }
        if (s67Var == null) {
            sparseArray.remove(i);
        }
    }

    @Override
    public final boolean n() {
        return this.P9;
    }

    public final void n5(s67 s67Var) {
        if (s67Var.D == 4 && !this.H8) {
            boolean z = rha.a;
            if (!ye7.f1().contains("mapPreviewType")) {
                this.H8 = true;
                jk.p0(getParentActivity(), this.currentAccount, new hn1(this, (byte) 8), true, this.Ca);
            }
        }
    }

    public final void n6(bd2 bd2Var, CharacterStyle characterStyle, String str) {
        cr1 aa = aa(bd2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().l0.get(o98.h(str, false));
        hv0 hv0Var = new hv0(this, bd2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(tL_contact.user_id));
            if (Y1 != null) {
                hv0Var.a(Y1);
                return;
            } else {
                getMessagesStorage().a.c(new tv0(this, tL_contact, hv0Var, (byte) 27));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = o98.h(str, false);
        aa.b = new um1(this, getConnectionsManager().sendRequest(tL_contacts_resolvePhone, new fo0(this, aa, hv0Var, (byte) 15)), (byte) 2);
        aa.d();
    }

    public final float n7() {
        m4c m4cVar = this.g2;
        if (m4cVar != null) {
            return m4cVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void n8(m8 m8Var) {
        if (Build.VERSION.SDK_INT >= 30 && m8Var != null && m8Var.isShowing()) {
            View contentView = m8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final pc7 pc7Var = new pc7(this, rootView, zArr, m8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(pc7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new pl1(pc7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void n9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int L;
        int L2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            ye7.t1(this.currentAccount).k4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (i() != null) {
                tLObject2 = i();
            } else {
                tLObject2 = this.e;
            }
            if (!iu6.v(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    yqb.x(null, 2131753065, d41.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    yqb.x(null, 2131753068, d41.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    yqb.x(null, 2131753064, d41.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !de2.V(chat)) {
                        yqb.x(null, 2131753066, d41.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && de2.V(chat2)) {
                        yqb.x(null, 2131753067, d41.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                ma(user.id, this.C8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                yy yyVar = new yy(getParentActivity());
                yyVar.setColor(brb.w0(null, brb.ia, false));
                asb.h(brb.L5, null, yyVar);
                yyVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                ie ieVar = alertDialog$Builder.a;
                ieVar.W = yyVar;
                ieVar.U = hm.S2(nd6.a0("BotRequestAttachPermission", null, 2131752945, nec.r(user)));
                alertDialog$Builder.j(nd6.M0(2131753114, null), new ou(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    ai2 ai2Var = new ai2(5, getResourceProvider(), getParentActivity());
                    ai2Var.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
                    ai2Var.setBackground(brb.L0(false));
                    ai2Var.setMultiline(true);
                    ai2Var.e(hm.S2(nd6.a0(null, null, 2131747475, nec.r(user))), "", true, false, false);
                    if (nd6.a0) {
                        L = hm.L(16.0f);
                    } else {
                        L = hm.L(8.0f);
                    }
                    if (nd6.a0) {
                        L2 = hm.L(8.0f);
                    } else {
                        L2 = hm.L(16.0f);
                    }
                    ai2Var.setPadding(L, 0, L2, 0);
                    ai2Var.setOnClickListener(new tc1(ai2Var, atomicBoolean, (byte) 7));
                    ieVar.H = (byte) 6;
                    alertDialog$Builder.n(ai2Var);
                }
                alertDialog$Builder.o();
            } else {
                m0d.a(getParentActivity(), new gu(this, user, tL_attachMenuBot, (byte) 9), null);
            }
        }
    }

    public final void na() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            ns1 ns1Var = this.a0;
            if (ns1Var == null || TextUtils.isEmpty(ns1Var.getSlowModeTimer())) {
                ns1 ns1Var2 = this.a0;
                if (ns1Var2 != null && ns1Var2.V7.f) {
                    z = true;
                } else {
                    z = false;
                }
                S5();
                f51 f51Var = this.Y1;
                if (!z && this.g4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                f51Var.O3 = z2;
                f51Var.d2.getClass();
                ChatAttachAlertPhotoLayout.i0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.y5 == null) && !z && this.g4 != 9) {
                    if (chat != null && !de2.N(chat) && this.e.slowmode_enabled) {
                        this.Y1.u1(10, true);
                    } else {
                        this.Y1.u1(-1, true);
                    }
                } else {
                    this.Y1.u1(1, true);
                }
                f51 f51Var2 = this.Y1;
                f51Var2.P2 = true;
                f51Var2.u3.setVisibility(0);
                f51Var2.N2 = (byte) 0;
                f51Var2.z1 = false;
                f51Var2.A1 = false;
                f51Var2.c2 = true;
                f51Var2.D1 = null;
                r7 r7Var = f51Var2.h3;
                if (r7Var != null) {
                    f51Var2.g3.setTranslationY(0.0f);
                    r7Var.setVisibility(8);
                }
                this.Y1.a1();
                this.Y1.V0().setText(this.a0.getFieldText());
                f51 f51Var3 = this.Y1;
                f51Var3.s1 = this.Ca;
                showDialog(f51Var3);
            }
        }
    }

    public final void nb(long j) {
        zr1 zr1Var;
        s67 messageObject;
        int i7;
        int abs;
        int i = -1;
        if (this.A0 != null && (zr1Var = this.C0) != null && zr1Var.y < 0) {
            int i2 = 0;
            if (this.W6[0] && zr1Var.K0() == 0) {
                this.F7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                if (RecyclerView.S(childAt) >= 0 && (childAt instanceof bd2) && (messageObject = ((bd2) childAt).getMessageObject()) != null && messageObject.Y1() == j && (abs = Math.abs((i7 = i7(childAt)))) < i3) {
                    i = messageObject.e1();
                    i2 = i7;
                    i3 = abs;
                }
            }
            this.F7 = i;
            this.G7 = i2;
            return;
        }
        this.F7 = -1;
    }

    public final void nc(boolean z) {
        boolean z2;
        u02 u02Var = this.y1;
        if (u02Var != null) {
            if (z && !de2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            u02Var.e(2, z2, true);
            if (!z) {
                this.T7 = 0;
            }
        }
    }

    public final void nd(boolean z) {
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            ns1Var.K2(z);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.g4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof zv1) && ((zv1) eVar).Y7()) {
                return false;
            }
        }
        if (this.Z6 && !this.vb) {
            return true;
        }
        return false;
    }

    public final void o5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.o5(boolean):void");
    }

    public final void o6(defpackage.jg0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.o6(jg0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final int o7() {
        return (int) (n7() * hm.L(71.0f));
    }

    public final boolean o8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.o8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void o9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLRPC.TL_messages_getAttachMenuBot tL_messages_getAttachMenuBot = new TLRPC.TL_messages_getAttachMenuBot();
                    tL_messages_getAttachMenuBot.bot = ye7.t1(this.currentAccount).p1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getAttachMenuBot, new qm(this, user, (byte) 14));
                }
            }
        }
    }

    public final void oa() {
        xx2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        S5();
        this.Y1.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        this.Y1.u1(1, false);
        f51 f51Var = this.Y1;
        f51Var.R3 = true;
        f51Var.R0(null);
        this.Y1.a1();
        f51 f51Var2 = this.Y1;
        f51Var2.s1 = this.Ca;
        if (this.visibleDialog != null) {
            f51Var2.show();
        } else {
            showDialog(f51Var2);
        }
    }

    public final void ob() {
        int i;
        int i2;
        wr1 wr1Var = this.A0;
        if (wr1Var != null && this.C0 != null) {
            for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.A0.getChildAt(childCount);
                this.A0.getClass();
                i2 = RecyclerView.S(childAt);
                if (i2 >= 0) {
                    if (childAt instanceof bd2) {
                        if (((bd2) childAt).getCurrentMessagesGroup() == null) {
                            i = i7(childAt);
                            break;
                        }
                    } else if (childAt instanceof dm1) {
                        i = i7(childAt);
                        break;
                    }
                }
            }
        }
        i = 0;
        i2 = -1;
        if (i2 >= 0) {
            this.C0.g1(i2, i);
        }
    }

    public final void oc(boolean z) {
        int i;
        if (this.Z3 != null) {
            fn0 fn0Var = this.xd;
            if (fn0Var.f != z) {
                fn0Var.a(z, true);
                if (!z && this.g4 == 7) {
                    v66 v66Var = (v66) this.a4.getLayoutManager();
                    Object E = this.b4.E((v66Var.M0() + v66Var.K0()) / 2);
                    Object E2 = this.b4.E(v66Var.K0());
                    Object E3 = this.b4.E(v66Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.D0.G();
                        int K0 = this.C0.K0();
                        int M0 = this.C0.M0();
                        int i2 = ((s67) E).k.id;
                        int i3 = ((s67) E2).k.id;
                        int i4 = ((s67) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((s67) G.get(i6)).k.id == i3) {
                                int i7 = this.D0.K + i6;
                                if (K0 <= i7 && M0 >= i7) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    break;
                                }
                            }
                            if (((s67) G.get(i6)).k.id == i4) {
                                int i8 = this.D0.K + i6;
                                if (K0 <= i8 && M0 >= i8) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    break;
                                }
                            }
                            if (((s67) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.C0.g1(this.D0.K + i5, (this.A0.getHeight() - V6((s67) G.get(i5), true)) / 2);
                        }
                    }
                }
                jo joVar = this.k3;
                if (joVar != null) {
                    if (fn0Var.f) {
                        i = 2131745514;
                    } else {
                        i = 2131745513;
                    }
                    joVar.c(nd6.M0(i, null), !nd6.a0, true);
                }
                ei5 ei5Var = this.M1;
                if (ei5Var != null && ei5Var.W) {
                    ei5Var.f(true);
                }
                yt1 yt1Var = this.Q1;
                if (yt1Var != null && yt1Var.W) {
                    yt1Var.f(true);
                }
                ns1 ns1Var = this.a0;
                if (ns1Var != null) {
                    ns1Var.M0();
                }
                pd();
            }
        }
    }

    public final void od(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        u02 u02Var = this.y1;
        boolean z3 = false;
        if (u02Var != null) {
            int i5 = 2;
            if (this.ob) {
                i4 = 2;
            } else {
                i4 = 1;
            }
            if ((i4 & i) != 0) {
                z = true;
            } else {
                z = false;
            }
            u02Var.b(6).c = z;
            oz6 oz6Var = u02Var.e[6];
            if (oz6Var != null) {
                ((cw1) oz6Var.b).b(z, true);
            }
            u02 u02Var2 = this.y1;
            if (this.ob) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            u02Var2.b(5).c = z2;
            oz6 oz6Var2 = u02Var2.e[5];
            if (oz6Var2 != null) {
                ((cw1) oz6Var2.b).b(z2, true);
            }
        }
        this.L3 = i3;
        this.M3 = i2;
        pd();
        jo joVar = this.k3;
        if (joVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            joVar.setClickable(z3);
            ViewPropertyAnimator animate = this.k3.animate();
            if (i3 > 0) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            animate.alpha(f).start();
        }
    }

    @Override
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        K7();
        if (!getMessagesController().N3() && getMessagesController().H3 <= 0 && getMessagesController().b4 < 2 && !getUserConfig().p() && (arrayList = this.M6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                s67 s67Var = (s67) arrayList.get(i);
                if (s67Var != null && !s67Var.O3() && ((s67.Q4(s67Var.k) || s67Var.g4()) && !s67Var.E4() && (s67Var.k.media_unread || de2.V(this.e)))) {
                    v5c.w(s67Var, false);
                }
            }
        }
        this.U3 = false;
        L7();
        ArrayList arrayList2 = v5c.R;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        l11 l11Var = this.sc;
        if (l11Var != null) {
            l11Var.a(false);
            this.sc = null;
        }
        this.T3.g();
        super.onBecomeFullyHidden();
    }

    @Override
    public void onBecomeFullyVisible() {
        this.U3 = true;
        super.onBecomeFullyVisible();
        if (this.Q) {
            showDialog(this.P);
        }
        if (this.Qb) {
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.r1();
                ns1 ns1Var2 = this.a0;
                ns1Var2.U0 = false;
                mz1 mz1Var = ns1Var2.V0;
                if (mz1Var != null) {
                    mz1Var.s(false);
                }
            }
            this.Qb = false;
        }
        if (this.K1 != null) {
            hm.d3(new go1(this, (byte) 29), 600L);
        }
        if (this.H4 && !this.I4) {
            this.I4 = true;
            v31 I = d41.b0(this).I(2131623993, nd6.M0(2131743220, null), nd6.M0(2131743222, null));
            I.j = 5000;
            I.w = new zp1(this, (byte) 0);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        cf2 cf2Var = this.wa;
        if (cf2Var != null && cf2Var.d()) {
            this.wa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        s67 s67Var;
        long j;
        long j2;
        long j3;
        qr1 qr1Var = this.p1;
        if (qr1Var != null) {
            ViewTreeObserver viewTreeObserver = qr1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new gq1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        M5(true);
        if (!hm.O1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.C0() || !PhotoViewer.r0().V0()) && (s67Var = MediaController.z().v0) != null && s67.K4(s67Var.k)) {
                    PhotoViewer.r0().T1(null, this, this.Ca);
                    getFileLoader().c0(s67Var.F0(), false);
                    MediaController.z().m(true, true, false, true);
                    PhotoViewer r0 = PhotoViewer.r0();
                    if (s67Var.D != 0) {
                        j = this.l6;
                        j2 = this.d7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (r0.m1(s67Var, null, null, null, null, null, null, 0, this.eb, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.r0().k4 = this;
                    }
                    H7(false);
                    MediaController.z().w0 = null;
                }
            } else if (PhotoViewer.C0() && PhotoViewer.r0().m2) {
                PhotoViewer r02 = PhotoViewer.r0();
                if (r02.G2.c0()) {
                    if (r02.Z2) {
                        r02.G2.r0(false);
                    }
                    MediaController z = MediaController.z();
                    mic micVar = r02.G2;
                    s67 s67Var2 = r02.S4;
                    if (micVar != null && s67Var2 != null) {
                        int i = s67Var2.K1;
                        ad4.G(i).c0(s67Var2.F0(), true);
                        z.G0 = false;
                        z.n();
                        z.F0 = micVar;
                        z.v0 = s67Var2;
                        int i2 = z.n0 + 1;
                        z.n0 = i2;
                        micVar.K = new qp6(z, i2, s67Var2, (byte) 1);
                        z.Q0 = false;
                        TextureView textureView = z.H0;
                        if (textureView != null) {
                            micVar.z0(textureView);
                        }
                        z.e(s67Var2);
                        z.p0();
                        z.h0 = false;
                        s67 s67Var3 = z.v0;
                        z.v0 = s67Var2;
                        if (!rha.k(true)) {
                            z.A0(z.s);
                        }
                        z.z0(z.v0);
                        op7.f(i).k(op7.h2, s67Var2, s67Var3);
                    }
                    r02.G2 = null;
                }
                PhotoViewer.r0().z(false, true);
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
        vs1 vs1Var = this.ua;
        float f = 0.0f;
        if (z && this.pa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof zv1) {
                this.R4 = true;
                zv1 zv1Var = (zv1) eVar;
                zv1Var.ra = this;
                this.fragmentView.setAlpha(0.0f);
                this.m1.setSkipBackgroundDrawing(true);
                this.p1.setTranslationY(hm.L(8.0f));
                this.p1.getAvatarImageView().setAlpha(0.0f);
                this.p1.getAvatarImageView().setTranslationY(-hm.L(8.0f));
                this.qa = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ns1 ns1Var = this.a0;
                if (ns1Var != null) {
                    ns1Var.measure(View.MeasureSpec.makeMeasureSpec(hm.q.x, 1073741824), -2146483649);
                }
                qs1 qs1Var = this.T;
                if (qs1Var != null) {
                    qs1Var.measure(View.MeasureSpec.makeMeasureSpec(hm.q.x, 1073741824), -2146483649);
                }
                ns1 ns1Var2 = this.a0;
                if (ns1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = ns1Var2.getMeasuredHeight();
                }
                qs1 qs1Var2 = this.T;
                if (qs1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = qs1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                ns1 ns1Var3 = zv1Var.a0;
                if (ns1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = ns1Var3.getMeasuredHeight();
                }
                qs1 qs1Var3 = this.T;
                if (qs1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = qs1Var3.getMeasuredHeight();
                }
                this.ma = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new ll(this, zv1Var, (byte) 6));
                Sc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.ta = animatorSet;
                animatorSet.addListener(new er1(this, zv1Var, runnable));
                this.ta.setDuration(300L);
                this.ta.setInterpolator(r53.f);
                this.ta.playTogether(ofFloat2);
                hm.d3(vs1Var, 200L);
                return this.ta;
            }
        }
        if (this.Ha && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof u2c) {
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
                this.Ja = f;
                ofFloat.addUpdateListener(new cf0(this, (byte) 2));
                this.Ia = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                nu1 nu1Var = this.m1;
                if (nu1Var != null) {
                    nu1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.ta = animatorSet2;
                animatorSet2.addListener(new fr1(this, z, runnable));
                this.ta.setDuration(150L);
                this.ta.playTogether(ofFloat);
                if (z) {
                    hm.d3(vs1Var, 200L);
                } else {
                    this.ta.start();
                }
                return this.ta;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ie ieVar = this.P;
        if (ieVar != null && dialog == ieVar) {
            getMessagesController().V(0, this.l6, false);
            qm5 qm5Var = this.parentLayout;
            if (qm5Var != null && !qm5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        rla rlaVar;
        u00 u00Var = this.qb;
        if (u00Var != null) {
            u00Var.w = null;
            ooa ooaVar = (ooa) u00Var.d;
            if (ooaVar.d(u00Var)) {
                ooaVar.a(false);
            }
        }
        long j = this.l6;
        int[] iArr = v5c.O;
        ArrayList arrayList = new ArrayList(v5c.S.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s67 s67Var = (s67) obj;
            if (s67.B0(s67Var.k) == j) {
                v5c.y(s67Var);
            }
        }
        getMessagesController().D4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        r02 r02Var = this.c4;
        if (r02Var != null) {
            hm.r(r02Var.f);
            r02Var.I = false;
            qb4 qb4Var = r02Var.h;
            qb4Var.e &= qb4Var.d;
            qb4Var.b();
            gb4 gb4Var = r02Var.G;
            if (gb4Var != null) {
                gb4Var.a.b(false);
                gb4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = (HashMap) hb4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            ns1Var.i1();
        }
        qr1 qr1Var = this.p1;
        if (qr1Var != null && (rlaVar = qr1Var.d0) != null) {
            rlaVar.b(qr1Var.H);
        }
        fs1 fs1Var = this.X1;
        if (fs1Var != null && fs1Var.getAdapter() != null) {
            this.X1.getAdapter().P();
        }
        f51 f51Var = this.Y1;
        if (f51Var != null) {
            f51Var.H();
        }
        r rVar = this.q3;
        if (rVar != null) {
            rVar.j();
        }
        xx2 e = xx2.e();
        if (e.l == this.I9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.da);
        op7.e().j(this.ea);
        getNotificationCenter().j(this.fa);
        getNotificationCenter().j(this.ga);
        L7();
        go1 go1Var = this.d6;
        if (go1Var != null) {
            hm.r(go1Var);
            this.d6 = null;
        }
        op7 notificationCenter = getNotificationCenter();
        dt1 dt1Var = this.La;
        notificationCenter.getClass();
        boolean z2 = f21.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(dt1Var)) {
                notificationCenter.o();
            }
            ye7 messagesController = getMessagesController();
            long j2 = this.l6;
            if (this.g4 == 1) {
                z = true;
            } else {
                z = false;
            }
            messagesController.Z4(j2, z, false);
            if (this.w4) {
                this.w4 = false;
                getMessagesController().m4(this.l6);
            }
            nba nbaVar = this.Bb;
            if (nbaVar != null) {
                nbaVar.a();
                this.Bb = null;
            }
            getNotificationCenter().n(this, op7.s);
            if (this.g4 == 0 && hm.O1()) {
                getNotificationCenter().k(op7.h0, Long.valueOf(this.l6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController z3 = MediaController.z();
                if (z3.T1 == null) {
                    z3.T1 = new sw(z3, (byte) 9);
                }
                a.d.postDelayed(z3.T1, 5000L);
            }
            h44 h44Var = this.T3;
            if (h44Var != null) {
                h44Var.g();
            }
            if (this.f != null) {
                getMessagesController().h1.remove(Long.valueOf(this.f.id));
            }
            hm.y2(getParentActivity(), this.classGuid);
            f51 f51Var2 = this.Y1;
            if (f51Var2 != null) {
                f51Var2.f1();
                this.Y1 = null;
            }
            hm.K3(getParentActivity());
            if (de2.T(this.e)) {
                getMessagesController().k5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.r8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().k5(getMessagesController().N0(Long.valueOf(this.r8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            ou1 ou1Var = this.v9;
            if (ou1Var != null) {
                ou1Var.e(false);
            }
            yr1 yr1Var = this.B0;
            if (yr1Var != null) {
                yr1Var.N();
            }
            ws1 ws1Var = this.Ua;
            if (ws1Var != null) {
                ws1Var.c();
            }
            this.za = null;
            qm5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!Kd ? 1 : 0);
                qm5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((ee0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            Kd = false;
            l11 l11Var = this.sc;
            if (l11Var != null) {
                l11Var.a(false);
                this.sc = null;
            }
            ld2 ld2Var = this.Ea;
            zv1 zv1Var = ld2Var.a;
            ArrayList arrayList2 = ld2Var.f;
            ArrayList arrayList3 = ld2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                zv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                zv1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            zu8 zu8Var = this.u8;
            if (zu8Var != null) {
                zu8Var.b(true);
                this.u8 = null;
            }
            gya gyaVar = this.od;
            if (gyaVar != null) {
                gyaVar.setMessageCell(null);
                hm.B2(this.od);
                this.od = null;
                return;
            }
            return;
        }
        qj4.k("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.ac = true;
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null && s67.K4(s67Var.k)) {
            MediaController.z().m(true, true, false, false);
        } else {
            MediaController.z().s0(this.M8, null, null, false);
        }
        gya gyaVar = this.od;
        if (gyaVar != null) {
            gyaVar.setMessageCell(null);
            hm.B2(this.od);
            this.od = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        f51 f51Var;
        f51 f51Var2;
        boolean z;
        boolean z2;
        boolean z3;
        o22 o22Var;
        ns1 ns1Var = this.a0;
        boolean z4 = false;
        if (ns1Var != null && i == 2 && ns1Var.Y3 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                jaa.B(ns1Var.R).n0(ns1Var.X3, ns1Var.Y3);
            }
            ns1Var.Y3 = null;
            ns1Var.X3 = null;
        }
        fs1 fs1Var = this.X1;
        if (fs1Var != null && fs1Var.getAdapter() != null) {
            p37 adapter = this.X1.getAdapter();
            if (i == 2) {
                TLRPC.User user = adapter.x0;
                if (user != null && user.bot_inline_geo) {
                    if (iArr.length > 0 && iArr[0] == 0) {
                        adapter.J0.n();
                    } else {
                        adapter.Q();
                    }
                }
            } else {
                adapter.getClass();
            }
        }
        if (i == 4) {
            f51 f51Var3 = this.Y1;
            if (f51Var3 != null) {
                f51Var3.d2.a0();
            }
            uf2 uf2Var = this.za;
            if (uf2Var != null && (o22Var = uf2Var.R1) != null) {
                o22Var.d2.a0();
            }
        } else if ((i == 5 || i == 30) && (f51Var = this.Y1) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                f51Var.m1();
            }
        } else if ((i == 17 || i == 18) && (f51Var2 = this.Y1) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f51Var2.d2;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.V(z4);
            this.Y1.d2.a0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
                String M0 = nd6.M0(2131689472, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131747007, null);
                alertDialog$Builder.g(nd6.M0(2131746995, null), new up1(this, (byte) 2));
                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                alertDialog$Builder.o();
            }
        } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Ta(0);
        } else if (i == 20 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Ta(2);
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
                    aoc.l(this.e, null, this.q8, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                TLRPC.User user2 = this.f;
                if (i == 102) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                TLRPC.UserFull userFull = this.s8;
                if (userFull != null && userFull.video_calls_available) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                aoc.m(user2, z2, z3, getParentActivity(), getMessagesController().Z1(this.f.id), getAccountInstance());
                return;
            }
            aoc.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.onResume():void");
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
            k15 k15Var = this.J;
            if (k15Var != null) {
                Iterator it = k15Var.w.iterator();
                while (it.hasNext()) {
                    hm0 hm0Var = ((jm0) it.next()).h0;
                    if (hm0Var != null) {
                        hm0Var.h = true;
                    }
                }
            }
            k15 k15Var2 = this.K;
            if (k15Var2 != null) {
                Iterator it2 = k15Var2.w.iterator();
                while (it2.hasNext()) {
                    hm0 hm0Var2 = ((jm0) it2.next()).h0;
                    if (hm0Var2 != null) {
                        hm0Var2.h = true;
                    }
                }
            }
            Paint paint = this.X8;
            if (paint != null) {
                paint.setColor(getThemedColor(brb.s8));
            }
            RadialProgressView radialProgressView = this.s0;
            if (radialProgressView != null) {
                if (U7()) {
                    i2 = brb.Ka;
                } else {
                    i2 = brb.Zc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            rs1 rs1Var = this.d1;
            if (rs1Var != null) {
                rs1Var.setAccentColor(getThemedColor(brb.Fi));
            }
            ey0 ey0Var = this.I0;
            if (ey0Var != null && ey0Var.getBackground() != null && ((themedColor4 = getThemedColor(brb.Fi)) != this.L0 || this.Pb != brb.I.o())) {
                this.L0 = themedColor4;
                this.Pb = brb.I.o();
                Drawable background = this.I0.getBackground();
                brb.F1(background, themedColor4, false);
                brb.F1(background, sqb.b(themedColor4), true);
            }
            xb();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        Set<p7> set = this.V0;
        Set<p7> set2 = this.U0;
        try {
            RadialProgressView radialProgressView2 = this.J0;
            if (radialProgressView2 != null) {
                radialProgressView2.setProgressColor(getThemedColor(this.K0));
            }
            NumberTextView numberTextView = this.U2;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(brb.We));
            }
            RadialProgressView radialProgressView3 = this.Z2;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(brb.Ve));
            }
            n86 n86Var = this.i2;
            if (n86Var != null && this.S0) {
                n86Var.setEmojiColor(getThemedColor(brb.Xe));
            }
            if (this.P0 != null && (themedColor3 = getThemedColor(brb.y6)) != this.M0) {
                this.M0 = themedColor3;
                this.P0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.Q0 != null && (themedColor2 = getThemedColor(brb.Fi)) != this.N0) {
                this.N0 = themedColor2;
                this.Q0.setTint(themedColor2);
            }
            if (this.R0 != null && (themedColor = getThemedColor(brb.H6)) != this.O0) {
                this.O0 = themedColor;
                this.R0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            jj8 jj8Var = this.Bd;
            if (jj8Var != null && (i = this.T0) >= 0) {
                jj8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(brb.p7);
                for (p7 p7Var : set2) {
                    if (p7Var != null) {
                        p7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int w0 = brb.w0(null, brb.p7, false);
                for (p7 p7Var2 : set) {
                    if (p7Var2 != null) {
                        p7Var2.a(w0, w0);
                    }
                }
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        ow1 ow1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = op7.r;
        int i2 = op7.J2;
        int i3 = op7.G0;
        int i4 = op7.s;
        if (z) {
            if (!this.g6) {
                this.g6 = true;
                dd();
            }
            iArr = this.da == 0 ? new int[]{i, i4, i3, i2, op7.C} : new int[]{i, i4, i3, i2};
            this.f6 = false;
            if (!z2) {
                this.h6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = nec.D(this.f) ? new int[]{i, i4, i3, i2, op7.V} : null;
            ns1 ns1Var = this.a0;
            if (ns1Var != null && (ow1Var = ns1Var.H2) != null) {
                hm.r(ow1Var);
                ns1Var.H2 = null;
            }
        }
        p5();
        this.da = getNotificationCenter().p(iArr, this.da, true);
    }

    @Override
    public final i92 p() {
        return this.p1;
    }

    public final void p5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.p5():void");
    }

    public final void p6(int r35, java.lang.Object... r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.p6(int, java.lang.Object[]):void");
    }

    public final r7 p7() {
        r7 r7Var = this.m0;
        if (r7Var != null && r7Var.getVisibility() == 0 && this.m0.getWidth() != 0 && this.actionBar != null && (this.m0.getParent() instanceof View)) {
            return this.m0;
        }
        return null;
    }

    public final void p8(boolean z, TLRPC.TL_error tL_error, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLObject tLObject2) {
        int i;
        boolean z5;
        this.sb = false;
        if (!z && (tL_error != null || !(tLObject instanceof TLRPC.Updates))) {
            if (z3) {
                this.tb = false;
            }
            if (tL_error != null) {
                jk.c0(this.currentAccount, tL_error, this, tLObject2, new Object[0]);
            }
        } else {
            if (tLObject instanceof TLRPC.Updates) {
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                getMessagesController().k4(updates.users, false);
                getMessagesController().d4(updates.chats, false);
            }
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j));
            if (N0 != null) {
                if (z2 && !z3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                N0.in_news = z5;
                if (z3) {
                    N0.left = true;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(N0);
                getMessagesStorage().n1(null, arrayList, true, true);
                this.e = N0;
            }
            if (z3) {
                getMessagesController().V(3, -j, false);
            }
            getNotificationCenter().k(op7.Q, Long.valueOf(j));
            getMessagesController().i5(null);
            getNotificationCenter().k(op7.r, new Object[0]);
            op7 notificationCenter = getNotificationCenter();
            int i2 = ye7.t5;
            notificationCenter.k(2, 8192);
            if (!isFinishing()) {
                if (z4) {
                    i = 2131752464;
                } else if (z3) {
                    i = 2131752247;
                } else if (z2) {
                    i = 2131752248;
                } else {
                    i = 2131752466;
                }
                Zb(i);
            }
        }
        if (this.E0 != null) {
            Xb(false, true);
            Qc(false);
        }
    }

    public final void p9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.s67 r11, defpackage.bd2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.p9(java.lang.String, android.text.style.CharacterStyle, s67, bd2, int, int):void");
    }

    public final void pa(final CharacterStyle characterStyle, final String str, boolean z, final bd2 bd2Var, final s67 s67Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (bd2Var != null) {
                    bd2Var.i3(-1);
                }
                String substring = str.substring(1);
                cr1 aa = aa(bd2Var, characterStyle);
                TLObject d2 = getMessagesController().d2(substring);
                pn1 pn1Var = new pn1(this, aa, bd2Var, substring, characterStyle);
                TL_account.checkUsername checkusername = new TL_account.checkUsername();
                checkusername.username = substring;
                aa.b = new um1(this, getConnectionsManager().sendRequest(checkusername, new io0(this, d2, pn1Var, substring, aa, (byte) 4)), (byte) 6);
                aa.d();
                return;
            } else if (characterStyle == null) {
                my0 my0Var = new my0(1, (wqb) this.Ca, (Context) getParentActivity(), false);
                my0Var.J();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    my0Var.P = hm.g0(i2, false, false);
                    my0Var.Q = false;
                } else {
                    my0Var.P = m11.d(str, true);
                    my0Var.Q = false;
                    my0Var.R = true;
                }
                CharSequence[] charSequenceArr = (a8() || !(s67Var == null || (message = s67Var.k) == null || !message.noforwards)) ? new CharSequence[]{nd6.M0(2131747512, null)} : new CharSequence[]{nd6.M0(2131747512, null), nd6.M0(2131751700, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        zv1.this.p9(str, characterStyle, s67Var, bd2Var, i2, i3);
                    }
                };
                my0Var.M = charSequenceArr;
                my0Var.L = onClickListener;
                my0Var.I0 = new o1(bd2Var, (byte) 12);
                showDialog(my0Var);
                return;
            } else {
                if (bd2Var != null) {
                    bd2Var.i3(-1);
                }
                l6(bd2Var, s67Var, characterStyle, str);
                return;
            }
        }
        Z9(s67Var, false, false);
        String c = m11.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!de2.O(lowerCase, this.e) && !nec.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().I3(lowerCase, this, 0, aa(bd2Var, characterStyle));
                    return;
                } else {
                    Pa(0, str, characterStyle, bd2Var, false);
                    return;
                }
            }
            qr1 qr1Var = this.p1;
            if (qr1Var != null) {
                qr1Var.e(false, false);
            } else {
                Qb();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Pa(0, str, characterStyle, bd2Var, false);
        } else {
            int i3 = this.g4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new ng5(str, this.resourceProvider));
                    return;
                } else {
                    ta(str, false);
                    return;
                }
            }
            this.o9.N(str);
            if (this.g4 != 7) {
                finishFragment();
            }
        }
    }

    public final boolean pb() {
        ns1 ns1Var = this.a0;
        if (ns1Var != null && ns1Var.Y0() && !this.a0.d1 && !MediaController.z().J()) {
            this.o5 = true;
            ns1 ns1Var2 = this.a0;
            this.p5 = ns1Var2.P;
            this.q5 = ns1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void pc(TLRPC.TL_game tL_game, s67 s67Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
            String M0 = nd6.M0(2131689472, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            if (Y1 != null) {
                str3 = rw2.m(0, Y1.first_name, Y1.last_name);
            }
            ieVar.U = nd6.a0(null, null, 2131752967, str3);
            alertDialog$Builder.j(nd6.M0(2131747526, null), new op1(this, tL_game, s67Var, str, j));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            showDialog(ieVar);
            return;
        }
        String p = nec.p(Y1);
        if (!hm.O1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (Y1 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new q2d(str, str2, tL_game.title, tL_game.short_name, s67Var));
                    return;
                }
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        String str6 = tL_game.short_name;
        if (Y1 != null && p != null) {
            str3 = p;
        }
        q2d.a0(str, s67Var, parentActivity, str6, str3);
    }

    public final void pd() {
        jo joVar = this.j3;
        if (joVar != null) {
            boolean z = !nd6.a0;
            int i = this.L3;
            if (i < 0) {
                joVar.c("", z, true);
            } else if (i == 0) {
                joVar.c(nd6.M0(2131747866, null), z, true);
            } else if (this.G3) {
                joVar.c(nd6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.g4 != 7 && !this.xd.f) {
                joVar.c(nd6.a0(null, null, 2131747524, Integer.valueOf(this.M3 + 1), Integer.valueOf(this.L3)), z, true);
            } else {
                joVar.c(nd6.G(i, "SearchMessagesResultCount", nd6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final boolean q(final bl3 bl3Var, final ArrayList arrayList, final CharSequence charSequence, boolean z, final boolean z2, final int i, final int i2, u2c u2cVar) {
        int i3;
        ns1 ns1Var;
        boolean z3;
        ns1 ns1Var2;
        s67 s67Var;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z4;
        w67 w67Var = this.x5;
        SparseArray[] sparseArrayArr = this.o6;
        int i8 = 0;
        int i9 = 1;
        if (((w67Var == null && (!bl3Var.P0 || this.F5 == null)) || (bl3Var.P0 && this.F5 == null)) && this.z5 == null && sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
            return false;
        }
        final ArrayList arrayList2 = new ArrayList();
        s67 s67Var2 = this.z5;
        if (s67Var2 != null) {
            n67 n67Var = this.A5;
            if (n67Var != null) {
                arrayList2.addAll(n67Var.d);
            } else {
                arrayList2.add(s67Var2);
            }
        } else {
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList3 = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr[i10].size(); i11++) {
                    arrayList3.add(Integer.valueOf(sparseArrayArr[i10].keyAt(i11)));
                }
                Collections.sort(arrayList3);
                for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                    s67 s67Var3 = (s67) sparseArrayArr[i10].get(((Integer) arrayList3.get(i12)).intValue());
                    if (s67Var3 != null) {
                        arrayList2.add(s67Var3);
                    }
                }
            }
        }
        int i13 = 0;
        while (true) {
            int i14 = 8;
            if (i13 < arrayList.size()) {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-((mh7) arrayList.get(i13)).a));
                if (N0 != null) {
                    int i15 = i8;
                    while (i15 < arrayList2.size()) {
                        s67 s67Var4 = (s67) arrayList2.get(i15);
                        aq3 aq3Var = jaa.J;
                        boolean t = de2.t(N0);
                        boolean p = de2.p(N0);
                        boolean u = de2.u(N0);
                        boolean l = de2.l(N0);
                        de2.m(N0);
                        boolean r = de2.r(N0);
                        boolean s = de2.s(N0);
                        boolean v = de2.v(N0);
                        boolean o = de2.o(N0);
                        if (!s67Var4.s4() && !s67Var4.J2() && !s67.t3(s67Var4.k) && !(s67.n1(s67Var4.k) instanceof TLRPC.TL_messageMediaGame)) {
                            i4 = i8;
                        } else {
                            i4 = i9;
                        }
                        if (!t && i4 != 0) {
                            if (de2.P(i14, N0)) {
                                i6 = 4;
                                z4 = i8;
                            } else {
                                i7 = i8;
                                i6 = i9;
                                z4 = i7;
                            }
                        } else {
                            if (!p) {
                                TLRPC.Message message = s67Var4.k;
                                int i16 = i8;
                                i5 = i16;
                                if (message.media instanceof TLRPC.TL_messageMediaPhoto) {
                                    i5 = i16;
                                    i5 = i16;
                                    if (!s67.K4(message) && i4 == 0) {
                                        if (de2.P(16, N0)) {
                                            i6 = 10;
                                            z4 = i16;
                                        } else {
                                            i6 = 12;
                                            z4 = i16;
                                        }
                                    }
                                }
                            } else {
                                i5 = i8;
                            }
                            if (!o && s67Var4.I3()) {
                                if (de2.P(18, N0)) {
                                    i6 = 19;
                                    z4 = i5;
                                } else {
                                    i6 = 20;
                                    z4 = i5;
                                }
                            } else if (!u && s67.K4(s67Var4.k) && i4 == 0) {
                                if (de2.P(17, N0)) {
                                    i6 = 9;
                                    z4 = i5;
                                } else {
                                    i6 = 11;
                                    z4 = i5;
                                }
                            } else {
                                i9 = 21;
                                if (!r) {
                                    TLRPC.MessageMedia messageMedia = s67Var4.k.media;
                                    if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                        if (de2.P(10, N0)) {
                                            i6 = 6;
                                            z4 = i5;
                                        } else {
                                            i6 = 3;
                                            z4 = i5;
                                        }
                                    } else if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                        i7 = i5;
                                        if (!de2.P(10, N0)) {
                                            i6 = 22;
                                            z4 = i5;
                                        }
                                        i6 = i9;
                                        z4 = i7;
                                    }
                                }
                                if (!v && s67.Q4(s67Var4.k)) {
                                    if (de2.P(20, N0)) {
                                        i6 = 13;
                                        z4 = i5;
                                    } else {
                                        i6 = 14;
                                        z4 = i5;
                                    }
                                } else if (!s && s67.i4(s67Var4.k)) {
                                    if (de2.P(21, N0)) {
                                        i6 = 15;
                                        z4 = i5;
                                    } else {
                                        i6 = 16;
                                        z4 = i5;
                                    }
                                } else if (!l && (s67Var4.k.media instanceof TLRPC.TL_messageMediaDocument) && i4 == 0) {
                                    if (de2.P(19, N0)) {
                                        i6 = 17;
                                        z4 = i5;
                                    } else {
                                        i6 = 18;
                                        z4 = i5;
                                    }
                                } else {
                                    i6 = i5 == 1 ? 1 : 0;
                                    z4 = i5;
                                }
                            }
                        }
                        if (i6 != 0) {
                            jk.q0(i6, null, bl3Var);
                            return z4;
                        }
                        i15++;
                        i8 = z4;
                        i14 = 8;
                        i9 = 1;
                    }
                    continue;
                }
                i13++;
                i8 = i8;
                i9 = 1;
            } else {
                int i17 = i8;
                if (!bl3Var.P0 && (arrayList.size() > 1 || ((mh7) arrayList.get(i17)).a == getUserConfig().e() || charSequence != null || i != 0 || !z2)) {
                    int i18 = this.currentAccount;
                    int size = arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0);
                    rfc rfcVar = new rfc() {
                        @Override
                        public final void a(Object obj) {
                            ArrayList arrayList4;
                            ArrayList arrayList5;
                            Long l2;
                            int i19;
                            int i20;
                            boolean z5;
                            long longValue;
                            long longValue2;
                            HashMap hashMap = (HashMap) obj;
                            bl3 bl3Var2 = bl3Var;
                            if (bl3Var2.k2) {
                                bl3Var2.E2 = null;
                            }
                            zv1 zv1Var = zv1.this;
                            if (zv1Var.z5 != null) {
                                zv1Var.z5 = null;
                                zv1Var.A5 = null;
                            } else {
                                for (int i21 = 1; i21 >= 0; i21--) {
                                    zv1Var.p6[i21].clear();
                                    zv1Var.q6[i21].clear();
                                    zv1Var.o6[i21].clear();
                                }
                                zv1Var.C7();
                                zv1Var.hd(0, true);
                                zv1Var.Hd(false);
                            }
                            zv1Var.x5 = null;
                            zv1Var.E7(false);
                            int i22 = 0;
                            while (true) {
                                arrayList4 = arrayList;
                                int size2 = arrayList4.size();
                                arrayList5 = arrayList2;
                                if (i22 >= size2) {
                                    break;
                                }
                                long j = ((mh7) arrayList4.get(i22)).a;
                                if (hashMap == null) {
                                    l2 = 0L;
                                } else {
                                    l2 = (Long) hashMap.get(Long.valueOf(j));
                                }
                                CharSequence charSequence2 = charSequence;
                                boolean z6 = z2;
                                int i23 = i;
                                int i24 = i2;
                                if (charSequence2 != null) {
                                    z5 = z6;
                                    haa b = haa.b(charSequence2.toString(), j, null, null, null, true, null, null, null, z5, i23, i24, null, false);
                                    j = j;
                                    i20 = i23;
                                    i19 = i24;
                                    b.K = zv1Var.X6();
                                    if (l2 == null) {
                                        longValue2 = 0;
                                    } else {
                                        longValue2 = l2.longValue();
                                    }
                                    b.Q = longValue2;
                                    b.R = zv1Var.k7();
                                    b.T = zv1Var.y5;
                                    zv1Var.getSendMessagesHelper().q0(b);
                                } else {
                                    i19 = i24;
                                    i20 = i23;
                                    z5 = z6;
                                }
                                jaa sendMessagesHelper = zv1Var.getSendMessagesHelper();
                                if (l2 == null) {
                                    longValue = 0;
                                } else {
                                    longValue = l2.longValue();
                                }
                                sendMessagesHelper.p0(arrayList5, j, false, false, z5, i20, i19, null, -1, longValue, zv1Var.k7(), zv1Var.y5);
                                i22++;
                            }
                            bl3Var2.finishFragment();
                            zv1Var.i6();
                            if (zv1Var.N3 != null) {
                                if (arrayList4.size() == 1) {
                                    if (!d41.b0(zv1Var).h0(arrayList5.size(), ((mh7) arrayList4.get(0)).a)) {
                                        zv1Var.N3.m(((mh7) arrayList4.get(0)).a, Integer.valueOf(arrayList5.size()), 53);
                                        return;
                                    }
                                    return;
                                }
                                zv1Var.N3.k(0L, 53, Integer.valueOf(arrayList5.size()), Integer.valueOf(arrayList4.size()), null, null);
                            }
                        }
                    };
                    Pattern pattern = jk.a;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList.size();
                    int i19 = 0;
                    while (i19 < size2) {
                        Object obj = arrayList.get(i19);
                        i19++;
                        hashSet.add(Long.valueOf(((mh7) obj).a));
                    }
                    return !jk.Z(i18, new ArrayList(hashSet), size, rfcVar);
                }
                if (this.z5 != null) {
                    this.z5 = null;
                    this.A5 = null;
                    i3 = 0;
                } else {
                    for (int i20 = 1; i20 >= 0; i20--) {
                        this.p6[i20].clear();
                        this.q6[i20].clear();
                        sparseArrayArr[i20].clear();
                    }
                    C7();
                    i3 = 0;
                    hd(0, true);
                    Hd(false);
                }
                mh7 mh7Var = (mh7) arrayList.get(i3);
                long j = mh7Var.a;
                if (j == this.l6 && c() == mh7Var.b && this.g4 != 2) {
                    ArrayList arrayList4 = new ArrayList(getParentLayout().getFragmentStack());
                    if (!arrayList4.isEmpty() && b10.g(1, arrayList4) == bl3Var) {
                        bl3Var.finishFragment();
                    } else {
                        int indexOf = arrayList4.indexOf(bl3Var);
                        if (indexOf > 0) {
                            while (indexOf < arrayList4.size()) {
                                if (indexOf == arrayList4.size() - 1) {
                                    ((e) arrayList4.get(indexOf)).finishFragment();
                                } else {
                                    bl3Var.removeSelfFromStack();
                                }
                                indexOf++;
                            }
                        }
                    }
                    ea(false);
                    if (bl3Var.P0 && (s67Var = this.F5) != null) {
                        fc(s67Var, this.D5);
                    } else {
                        dc(arrayList2);
                    }
                    if (hm.O1()) {
                        C7();
                        z3 = false;
                        hd(0, true);
                    } else {
                        z3 = false;
                    }
                    Hd(z3);
                    if (this.Qb && (ns1Var2 = this.a0) != null) {
                        ns1Var2.r1();
                        ns1 ns1Var3 = this.a0;
                        ns1Var3.U0 = z3;
                        mz1 mz1Var = ns1Var3.V0;
                        if (mz1Var != null) {
                            mz1Var.s(z3);
                        }
                        this.Qb = z3;
                        return true;
                    }
                    return true;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", this.i6);
                if (fh3.B(j)) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    if (fh3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    if (!getMessagesController().C(bundle, bl3Var, null, null)) {
                        return true;
                    }
                }
                if (getMessagesController().C2(mh7Var.a)) {
                    bundle.putInt("chatMode", 8);
                    if (!getMessagesController().D2(mh7Var.a)) {
                        bundle.putBoolean("isSubscriberSuggestions", true);
                    }
                }
                bundle.putBoolean("historyPreloaded", false);
                B4();
                zv1 zv1Var = new zv1(bundle);
                if (mh7Var.b != 0 || u2cVar != null) {
                    up4.a(zv1Var, mh7Var);
                    bl3Var.removeSelfFromStack();
                }
                if (presentFragment(zv1Var, true)) {
                    if (bl3Var.P0 && this.F5 != null) {
                        ns1 ns1Var4 = this.a0;
                        if (ns1Var4 != null && (ns1Var = zv1Var.a0) != null) {
                            ns1Var.setFieldText(ns1Var4.getFieldText());
                        }
                        n67 n67Var2 = this.B5;
                        if (n67Var2 != null) {
                            zv1Var.B5 = n67Var2;
                        } else {
                            s67 s67Var5 = this.F5;
                            if (s67Var5 != null) {
                                zv1Var.B5 = T6(s67Var5.c1());
                            }
                        }
                        s67 s67Var6 = this.C5;
                        if (s67Var6 != null) {
                            zv1Var.C5 = s67Var6;
                        } else {
                            s67 s67Var7 = this.m4;
                            if (s67Var7 != null) {
                                zv1Var.C5 = s67Var7;
                            }
                        }
                        zv1Var.dc = new hn1(this, (byte) 22);
                        zv1Var.fc(this.F5, this.D5);
                    } else {
                        zv1Var.dc(arrayList2);
                    }
                    if (zv1Var.l6 == a() && !hm.O1()) {
                        removeSelfFromStack();
                        return true;
                    }
                    return true;
                }
                bl3Var.finishFragment();
                return true;
            }
        }
    }

    public final boolean q5(View view) {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer != null) {
            wc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void q6(int r29, java.lang.Object... r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.q6(int, java.lang.Object[]):void");
    }

    public final s67 q7() {
        View view = this.w9;
        if (view instanceof bd2) {
            return ((bd2) view).getMessageObject();
        }
        if (view instanceof dm1) {
            return ((dm1) view).getMessageObject();
        }
        return null;
    }

    public final void q8(int i, int i2, int i3, int i4) {
        char c;
        long j;
        int i5 = (i - i2) - i3;
        ArrayList arrayList = this.z6;
        if (i5 <= i4 && !this.Y6) {
            boolean[] zArr = this.U6;
            boolean z = zArr[0];
            int[] iArr = this.Q6;
            int[] iArr2 = this.T6;
            boolean[] zArr2 = this.V6;
            if (!z) {
                this.Y6 = true;
                arrayList.add(Integer.valueOf(this.n6));
                if (this.J6.size() != 0) {
                    ye7 messagesController = getMessagesController();
                    long j2 = this.l6;
                    j = 0;
                    long j3 = this.d7;
                    int i6 = iArr[0];
                    boolean z2 = !zArr2[0];
                    int i7 = iArr2[0];
                    int i8 = this.classGuid;
                    int i9 = this.g4;
                    long j4 = this.s4;
                    int i10 = this.C4;
                    int i11 = this.n6;
                    c = 0;
                    this.n6 = i11 + 1;
                    messagesController.h3(j2, j3, false, 50, i6, 0, z2, i7, i8, 0, i9, j4, i10, i11, this.x4);
                } else {
                    c = 0;
                    j = 0;
                    ye7 messagesController2 = getMessagesController();
                    long j5 = this.l6;
                    long j6 = this.d7;
                    boolean z3 = !zArr2[0];
                    int i12 = iArr2[0];
                    int i13 = this.classGuid;
                    int i14 = this.g4;
                    long j7 = this.s4;
                    int i15 = this.C4;
                    int i16 = this.n6;
                    this.n6 = i16 + 1;
                    messagesController2.h3(j5, j6, false, 50, 0, 0, z3, i12, i13, 0, i14, j7, i15, i16, this.x4);
                }
            } else {
                c = 0;
                j = 0;
                if (this.d7 != 0 && !zArr[1]) {
                    this.Y6 = true;
                    arrayList.add(Integer.valueOf(this.n6));
                    ye7 messagesController3 = getMessagesController();
                    long j8 = this.d7;
                    int i17 = iArr[1];
                    boolean z4 = !zArr2[1];
                    int i18 = iArr2[1];
                    int i19 = this.classGuid;
                    int i20 = this.g4;
                    long j9 = this.s4;
                    int i21 = this.C4;
                    int i22 = this.n6;
                    this.n6 = i22 + 1;
                    messagesController3.h3(j8, 0L, false, 50, i17, 0, z4, i18, i19, 0, i20, j9, i21, i22, this.x4);
                }
            }
        } else {
            c = 0;
            j = 0;
        }
        if (i3 > 0 && !this.a8 && i2 <= 10) {
            int i23 = (this.d7 > j ? 1 : (this.d7 == j ? 0 : -1));
            int[] iArr3 = this.S6;
            int[] iArr4 = this.R6;
            boolean[] zArr3 = this.W6;
            if (i23 != 0 && !zArr3[1]) {
                arrayList.add(Integer.valueOf(this.n6));
                ye7 messagesController4 = getMessagesController();
                long j10 = this.d7;
                int i24 = iArr4[1];
                int i25 = iArr3[1];
                int i26 = this.classGuid;
                int i27 = this.g4;
                long j11 = this.s4;
                int i28 = this.C4;
                int i29 = this.n6;
                this.n6 = i29 + 1;
                messagesController4.h3(j10, 0L, false, 50, i24, 0, true, i25, i26, 1, i27, j11, i28, i29, this.x4);
                this.a8 = true;
            } else if (!zArr3[c]) {
                arrayList.add(Integer.valueOf(this.n6));
                ye7 messagesController5 = getMessagesController();
                long j12 = this.l6;
                long j13 = this.d7;
                int i30 = iArr4[c];
                int i31 = iArr3[c];
                int i32 = this.classGuid;
                int i33 = this.g4;
                long j14 = this.s4;
                int i34 = this.C4;
                int i35 = this.n6;
                this.n6 = i35 + 1;
                messagesController5.h3(j12, j13, false, 50, i30, 0, true, i31, i32, 1, i33, j14, i34, i35, this.x4);
                this.a8 = true;
            }
        }
    }

    public final void q9(long j, boolean z) {
        if (!this.V4.isEmpty()) {
            SharedPreferences.Editor edit = ye7.t1(this.currentAccount).X3.edit();
            edit.putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
            this.V4.clear();
            this.X4.clear();
            this.Z4 = 0;
            this.d5 = 0;
            this.e5 = 0;
            hd(0, true);
        }
        if (de2.p0(this.e) && de2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                nh7 messagesStorage = getMessagesStorage();
                messagesStorage.a.c(new cg7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().k1(-this.e.id));
                getMessagesController().h4.s(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.l6, z);
            nh7 messagesStorage2 = getMessagesStorage();
            long j2 = this.l6;
            messagesStorage2.getClass();
            messagesStorage2.J(new pg7(messagesStorage2, j2, (byte) 0));
            s1c s1cVar = getMessagesController().h4;
            s1cVar.getClass();
            hm.c3(new jq2((Object) s1cVar, -this.l6, true, (byte) 4));
        }
        this.e6.put(j, 0);
        m4c m4cVar = this.g2;
        if (m4cVar != null) {
            m4cVar.setAllTopicsHidden(false);
        }
        if (j == this.s4) {
            K5(false, null);
            this.D0.J(false);
        }
    }

    public final void qa(long j, final s67 s67Var, int i, final long j2, final int i2, final int i3, final s67 s67Var2) {
        int i4 = i;
        final TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j));
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = ye7.m1(N0);
        tL_messages_getDiscussionMessage.msg_id = i4;
        if (f21.a) {
            fd4.b("getDiscussionMessage chat = " + N0.id + " msg_id = " + i4);
        }
        this.gd = 0;
        this.hd = false;
        this.jd = null;
        this.kd = null;
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            wr1Var.j1();
        }
        if (this.fd != -1) {
            getConnectionsManager().cancelRequest(this.fd, false);
        }
        if (this.ed != -1) {
            getConnectionsManager().cancelRequest(this.ed, false);
        }
        if (s67Var2 != null) {
            i4 = s67Var2.e1();
        }
        this.gd = i4;
        this.hd = false;
        this.id = System.currentTimeMillis();
        wr1 wr1Var2 = this.A0;
        if (wr1Var2 != null) {
            wr1Var2.j1();
        }
        final int i5 = this.cd + 1;
        this.cd = i5;
        this.ed = getConnectionsManager().sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                zv1 zv1Var = zv1.this;
                hm.c3(new vj1(zv1Var, new Runnable(i5, i2, j2, tLObject, i3, s67Var2, tL_messages_getDiscussionMessage, N0, s67Var) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final s67 f;
                    public final TLRPC.TL_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final s67 r;

                    {
                        this.d = tLObject;
                        this.e = r7;
                        this.f = r8;
                        this.h = r9;
                        this.n = r10;
                        this.r = r11;
                    }

                    @Override
                    public final void run() {
                        int i6;
                        final zv1 zv1Var2 = zv1.this;
                        if (this.b != zv1Var2.cd) {
                            return;
                        }
                        zv1Var2.ed = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            zv1Var2.jd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            zv1Var2.getMessagesController().k4(zv1Var2.jd.users, false);
                            zv1Var2.getMessagesController().d4(zv1Var2.jd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = zv1Var2.jd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i7 = 0; i7 < zv1Var2.jd.messages.size(); i7++) {
                                TLRPC.Message message = zv1Var2.jd.messages.get(i7);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i8 = this.c;
                        final int i9 = this.e;
                        final s67 s67Var3 = this.f;
                        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = this.h;
                        final TLRPC.Chat chat = this.n;
                        final s67 s67Var4 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            TLRPC.TL_messages_getReplies tL_messages_getReplies = new TLRPC.TL_messages_getReplies();
                            tL_messages_getReplies.peer = zv1Var2.getMessagesController().n1(message2.peer_id);
                            tL_messages_getReplies.msg_id = message2.id;
                            tL_messages_getReplies.offset_date = 0;
                            tL_messages_getReplies.limit = 30;
                            if (i9 > 0) {
                                tL_messages_getReplies.offset_id = i9;
                                tL_messages_getReplies.add_offset = -15;
                            } else {
                                if (i8 == 0) {
                                    i6 = 1;
                                } else {
                                    i6 = i8;
                                }
                                tL_messages_getReplies.offset_id = i6;
                                tL_messages_getReplies.add_offset = -20;
                            }
                            final int i10 = zv1Var2.dd + 1;
                            zv1Var2.dd = i10;
                            zv1Var2.fd = zv1Var2.getConnectionsManager().sendRequest(tL_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    hm.c3(new sp1(zv1.this, i10, tLObject3, tL_error2, i8, s67Var3, tL_messages_getDiscussionMessage2, chat, i9, s67Var4, (byte) 0));
                                }
                            });
                            return;
                        }
                        zv1Var2.Qa(zv1Var2.jd, zv1Var2.kd, i8, s67Var3, tL_messages_getDiscussionMessage2, chat, i9, s67Var4);
                    }
                }, (byte) 14));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.ed, this.classGuid);
    }

    public final int qb(defpackage.s67 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.qb(s67):int");
    }

    public final void qc(boolean z) {
        mz mzVar = this.uc;
        if (z) {
            if (mzVar == null) {
                mz mzVar2 = new mz(this, (byte) 2);
                this.uc = mzVar2;
                hm.d3(mzVar2, 100L);
                return;
            }
            return;
        }
        if (mzVar != null) {
            hm.r(mzVar);
        }
        this.uc = null;
        this.tc = false;
        gd(true);
    }

    public final void qd() {
        d6();
        String str = this.J3;
        if (str != null) {
            this.s2.e.setText(nd6.a0(null, null, 2131749076, str));
            this.a4.setEmptyView(this.s2);
            return;
        }
        this.a4.setEmptyView(null);
        this.s2.setVisibility(8);
    }

    @Override
    public final void r() {
        if (!this.x4) {
            if (this.f != null) {
                TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.f.id));
                if (Y1 != null) {
                    this.f = Y1;
                } else {
                    return;
                }
            } else if (this.e != null) {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.e.id));
                if (N0 != null) {
                    this.e = N0;
                } else {
                    return;
                }
            }
            qr1 qr1Var = this.p1;
            if (qr1Var != null) {
                qr1Var.b();
            }
        }
    }

    public final boolean r5() {
        CharSequence slowModeTimer = this.a0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = nd6.M0(2131745006, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(nd6.a0("SlowModeHint", null, 2131745007, slowModeTimer));
        b10.u(null, 2131747526, alertDialog$Builder, null);
        return false;
    }

    public final void r6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.r6(int, java.lang.Object[]):void");
    }

    public final int r7(int i) {
        SparseIntArray sparseIntArray = this.j5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Fd;
            Fd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void r8(ok okVar, Runnable runnable) {
        if (!this.isFinished) {
            if (ok.n(e0b.u(this.currentAccount, okVar.a).m()).b < okVar.b) {
                pk pkVar = okVar.a;
                if (pkVar == pk.a) {
                    new x1b(getParentActivity(), getResourceProvider(), okVar.a(), 13, up4.i(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (pkVar == pk.b) {
                    new skb(getParentActivity(), getResourceProvider(), okVar, null).show();
                    return;
                } else {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void r9(TLRPC.TL_inlineBotWebView tL_inlineBotWebView) {
        long j;
        TLRPC.User user = this.X1.getAdapter().x0;
        int i = this.currentAccount;
        TLRPC.User user2 = this.f;
        if (user2 != null) {
            j = user2.id;
        } else {
            j = this.e.id;
        }
        n2d b = n2d.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, k7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
            return;
        }
        String F1 = ye7.t1(this.currentAccount).F1(user.restriction_reason);
        if (!TextUtils.isEmpty(F1)) {
            ye7.t1(this.currentAccount);
            ye7.g5(F1, this);
            return;
        }
        wx0 wx0Var = new wx0(getParentActivity(), getResourceProvider());
        wx0Var.B(false);
        wx0Var.C0 = true;
        wx0Var.m0 = getParentActivity();
        wx0Var.x(this, b);
        wx0Var.show();
    }

    public final void ra(boolean z) {
        CharSequence M0;
        if (!a8() && !A7()) {
            int i = 0;
            boolean z2 = false;
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.o6;
                    if (i3 >= sparseArrayArr[i2].size()) {
                        break;
                    }
                    s67 s67Var = (s67) sparseArrayArr[i2].valueAt(i3);
                    if (s67Var.C4()) {
                        i = 3;
                    } else if (s67Var.S3()) {
                        if (s67Var.Y3()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (s67Var.z3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            cf2 cf2Var = this.wa;
            if (cf2Var != null && cf2Var.d()) {
                this.wa.setHiddenByScroll(true);
            }
            Bundle j = te4.j(3, "onlySelect", "dialogsType", true);
            j.putInt("messagesCount", this.u6);
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            j.putBoolean("canSelectTopics", true);
            bl3 bl3Var = new bl3(j);
            bl3Var.E2 = this;
            presentFragment(bl3Var);
            return;
        }
        if (a8()) {
            if (a() > 0) {
                M0 = nd6.M0(2131750462, null);
            } else if (de2.T(this.e) && !this.e.megagroup) {
                M0 = nd6.M0(2131750464, null);
            } else {
                M0 = nd6.M0(2131750463, null);
            }
        } else {
            M0 = nd6.M0(2131750465, null);
        }
        if (z) {
            ei5 ei5Var = this.z2;
            if (ei5Var == null) {
                int indexOfChild = this.m1.indexOfChild(this.U);
                if (indexOfChild != -1) {
                    ei5Var = x4(310.0f, 1, indexOfChild + 1, false);
                    this.z2 = ei5Var;
                } else {
                    return;
                }
            }
            ei5Var.u(M0);
            this.z2.y(this.actionBar.getActionMode().j(11), true);
            return;
        }
        ei5 ei5Var2 = this.A2;
        if (ei5Var2 == null) {
            int indexOfChild2 = this.m1.indexOfChild(this.U);
            if (indexOfChild2 == -1) {
                return;
            }
            ei5Var2 = x4(310.0f, 3, indexOfChild2 + 1, false);
            this.A2 = ei5Var2;
        }
        ei5Var2.u(M0);
        this.A2.y(this.e1.getForwardButton(), true);
    }

    public final void rb() {
        sb(false, null);
    }

    public final void rc(bd2 bd2Var, int i, int i2, int i3) {
        if (!this.C2.W || this.Yb != bd2Var || this.Zb != i3) {
            s67 messageObject = bd2Var.getMessageObject();
            if (messageObject != null && (s67.m1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) s67.m1(messageObject);
                if (s67.V4(tL_messageMediaPoll) && !s67.T4(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.C2.u(nd6.M0(2131746854, null));
                        this.Yb = bd2Var;
                        this.Zb = i3;
                        this.C2.x(w7(bd2Var, i2), x7(bd2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.C2.u(nd6.M0(2131746853, null));
                this.Yb = bd2Var;
                this.Zb = i3;
                this.C2.x(w7(bd2Var, i2), x7(bd2Var, i3), true);
            }
        }
    }

    public final void rd() {
        boolean z;
        if (this.y1 == null) {
            return;
        }
        if ((!getMediaDataController().Z0.isEmpty() && this.H3 && !this.G3) || (this.g4 == 7 && this.d4 == 2 && !this.M6.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.y1.e(6, z, true);
        this.y1.e(5, z, true);
        if (z) {
            this.y1.e(1, false, true);
        } else {
            this.T7 = 0;
        }
        this.m1.invalidate();
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.n8 = bundle.getString("path");
    }

    @Override
    public final boolean s(bl3 bl3Var) {
        return false;
    }

    public final void s5(Runnable runnable, ok okVar, boolean z) {
        if (okVar != null && z) {
            tv0 tv0Var = new tv0(this, okVar, runnable, (byte) 29);
            e0b u = e0b.u(this.currentAccount, okVar.a);
            if (!u.e) {
                u.n(tv0Var, true, true);
                return;
            } else {
                tv0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void s6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.s6(int, java.lang.Object[]):void");
    }

    public final int s7(int i) {
        SparseIntArray sparseIntArray = this.i5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Fd;
            Fd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void s8(TLRPC.Document document) {
        this.L4.put(document, 0);
        jaa.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, X6(), 0L, k7(), this.y5);
    }

    public final void s9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, final int i, s67 s67Var, int i2, int i3, s67 s67Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.hd = true;
            this.A0.j1();
            Bundle bundle = new Bundle();
            final long B0 = s67.B0(((s67) arrayList.get(0)).k);
            bundle.putLong("chat_id", -B0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            zv1 zv1Var = new zv1(bundle);
            zv1Var.Ob(arrayList, chat, tL_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                zv1Var.d8 = i;
            }
            if (s67Var != null && (messageReplies = s67Var.k.replies) != null && (messageReplies2 = zv1Var.m4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (s67Var != null && (tL_messageReactions = s67Var.k.reactions) != null) {
                zv1Var.m4.k.reactions = tL_messageReactions;
            }
            er6 er6Var = new er6(this, new boolean[]{false}, i2, zv1Var, (byte) 12);
            if (messages_messages != null) {
                if (!messages_messages.messages.isEmpty()) {
                    for (int size = messages_messages.messages.size() - 1; size >= 0; size--) {
                        TLRPC.Message message = messages_messages.messages.get(size);
                        int i6 = message.id;
                        i4 = i3;
                        if (i6 > i4 && !message.out) {
                            i5 = i6;
                            break;
                        }
                    }
                }
                i4 = i3;
                final int classGuid = zv1Var.getClassGuid();
                op7.f(this.currentAccount).a(new br1(this, classGuid, er6Var, zv1Var), op7.C);
                final int i7 = i4;
                Utilities.d.c(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        zv1 zv1Var2 = zv1.this;
                        ye7 messagesController = zv1Var2.getMessagesController();
                        TLRPC.messages_Messages messages_messages2 = messages_messages;
                        int size2 = messages_messages2.messages.size();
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
                        messagesController.V3(messages_messages2, size2, B0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((s67) b10.g(1, arrayList)).e1(), 1, false, 0, true, zv1Var2.x4, null);
                    }
                });
                return;
            }
            er6Var.run();
            return;
        }
        this.gd = 0;
        this.hd = false;
        this.A0.j1();
        if (s67Var2 != null) {
            wa(s67Var2);
        } else if (getParentActivity() != null) {
            d41.b0(this).t(nd6.M0(2131752268, null), this.Ca).j();
        }
    }

    public final void sa(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        s67 s67Var;
        w67 w67Var = this.x5;
        if (w67Var != null && this.db == null) {
            TLRPC.Peer peer = null;
            if (w67Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.Y5;
                CharSequence fieldText = this.a0.getFieldText();
                s67 s67Var2 = this.F5;
                if (s67Var2 == this.m4) {
                    s67Var = null;
                } else {
                    s67Var = s67Var2;
                }
                w67Var.e(i2, webPage, fieldText, s67Var, this.D5, this.H5);
            }
            if (!this.x5.c()) {
                this.Qb = this.a0.o3;
                Context context = this.m1.getContext();
                lm0 lm0Var = this.R8;
                w67 w67Var2 = this.x5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                xv1 xv1Var = this.Ca;
                ov1 ov1Var = this.D5;
                if (ov1Var != null && ov1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                kt1 kt1Var = new kt1(this, context, this, lm0Var, w67Var2, user, chat, i3, xv1Var, i, z);
                this.db = kt1Var;
                this.x5.x = kt1Var;
                TLRPC.ChatFull chatFull = this.r8;
                if (chatFull != null) {
                    peer = chatFull.default_send_as;
                }
                if (peer == null && (tL_channels_sendAsPeers = this.Fa) != null && !tL_channels_sendAsPeers.peers.isEmpty()) {
                    peer = this.Fa.peers.get(0).peer;
                }
                this.db.setSendAsPeer(peer);
                p5();
                this.m1.addView(this.db);
                if (this.Qb) {
                    ns1 ns1Var = this.a0;
                    ns1Var.U0 = true;
                    mz1 mz1Var = ns1Var.V0;
                    if (mz1Var != null) {
                        mz1Var.s(true);
                    }
                    this.a0.j2();
                    this.S3 = true;
                }
                hm.g3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        hn1 hn1Var = this.Oa;
        if (hn1Var != null) {
            hm.r(hn1Var);
        }
        ns1 ns1Var = this.a0;
        if (ns1Var != null && this.m1 != null && ns1Var.getAdjustPanLayoutHelper() != null && !this.a0.getAdjustPanLayoutHelper().f) {
            this.Na = this.m1.getKeyboardHeight();
        } else {
            this.Na = -1;
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.n8;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final void sb(boolean z, hn1 hn1Var) {
        ArrayList arrayList;
        int i;
        if (this.A0.W1) {
            return;
        }
        this.xb = 0;
        this.yb = Integer.MIN_VALUE;
        this.b5 = 0;
        this.ic = 0;
        this.c5 = false;
        this.p9.n(0);
        if (this.W6[0] && this.Z7 == 0 && this.M7 == 0) {
            this.y1.d(false);
            if (this.C0.H0() == 0) {
                this.E9 = false;
                ed();
                db();
                Hd(false);
                return;
            }
            this.D0.O();
            kv1 kv1Var = this.kb;
            kv1Var.a = null;
            int i2 = 0;
            while (true) {
                arrayList = this.M6;
                if (i2 >= arrayList.size() || !((s67) arrayList.get(i2)).q4()) {
                    break;
                }
                i2++;
                z = false;
            }
            if (z && arrayList != null && !arrayList.isEmpty() && arrayList.get(i2) != null) {
                long c1 = ((s67) arrayList.get(i2)).c1();
                while (c1 != 0 && (i = i2 + 1) < arrayList.size() && c1 == ((s67) arrayList.get(i)).c1()) {
                    i2 = i;
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                i2 = Math.min(i2, arrayList.size() - 1);
            }
            ts1 ts1Var = this.p9;
            kv1Var.b = i2;
            kv1Var.d = 0;
            boolean z2 = !z;
            kv1Var.c = z2;
            ts1Var.m(i2, 0, z2, true);
            this.E9 = false;
            ed();
            return;
        }
        ie ieVar = this.hc;
        if (ieVar != null) {
            ieVar.dismiss();
        }
        gd(false);
        if (hn1Var != null) {
            hn1Var.run();
        } else {
            hb();
            ie ieVar2 = new ie(3, this.Ca, getParentActivity());
            this.hc = ieVar2;
            ieVar2.setOnCancelListener(this.Ka);
            this.hc.q(1000L);
        }
        this.r9 = this.n6;
        this.t9 = false;
        this.s9 = 0;
        this.u9 = false;
        ArrayList arrayList2 = this.z6;
        arrayList2.clear();
        arrayList2.add(Integer.valueOf(this.n6));
        hm.d3(new hn1(this, (byte) 28), 0L);
    }

    public final void sc(boolean z) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= ye7.t1(this.currentAccount).m4.r2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!aec.h(this.currentAccount).p() && !ye7.t1(this.currentAccount).N3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = ye7.t1(i3).m4.x3.i;
                } else {
                    d = ye7.t1(i3).m4.y3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new bbc(hm.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    d41 b0 = d41.b0(this);
                    if (z) {
                        i = 2131743425;
                    } else {
                        i = 2131751281;
                    }
                    String M0 = nd6.M0(i, null);
                    if (z) {
                        i2 = 2131743424;
                    } else {
                        i2 = 2131751280;
                    }
                    v31 I = b0.I(2131624205, M0, hm.G2(hm.N2(nd6.M0(i2, null), -1, 2, new im1(this, z, (byte) 1), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void sd(String str) {
        if (this.g4 == 7 && !TextUtils.equals(this.J3, str)) {
            d6();
            oc(true);
            this.J3 = str;
            this.I3 = str;
            d5(false);
            J5(true);
            this.f7 = 0L;
            this.C7 = false;
            wg5.a(this.currentAccount).b(this.d4).a();
            this.b4.f();
            this.a4.requestLayout();
            if (this.a4.getLayoutManager() != null) {
                this.a4.getLayoutManager().m0(0);
            }
            qd();
            this.s2.e(true, true);
            N6();
        }
    }

    @Override
    public final void setInMenuMode(boolean z) {
        int i;
        super.setInMenuMode(z);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            r6 u = aVar.u();
            if (this.inMenuMode) {
                i = 8;
            } else {
                i = 0;
            }
            u.setVisibility(i);
        }
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        boolean z2;
        boolean z3;
        wr1 wr1Var;
        s67 s67Var;
        TLRPC.Message message;
        long j;
        ge0 ge0Var;
        float f;
        float f2;
        ns1 ns1Var;
        int i;
        float f3;
        super.setInPreviewMode(z);
        int i2 = 8;
        boolean z4 = true;
        if (this.f != null && this.q0 != null) {
            TLRPC.UserFull Z1 = getMessagesController().Z1(this.f.id);
            if (Z1 != null && Z1.phone_calls_available) {
                this.ja = !this.inPreviewMode;
                this.q0.e(0);
            } else {
                this.ja = false;
                this.q0.e(8);
            }
        }
        qr1 qr1Var = this.p1;
        float f4 = 0.0f;
        if (qr1Var != null) {
            qr1Var.setOccupyStatusBar(!z);
            qr1 qr1Var2 = this.p1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            qr1Var2.setLayoutParams(dve.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        ns1 ns1Var2 = this.a0;
        if (ns1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            ns1Var2.setVisibility(i);
        }
        aib aibVar = this.s1;
        if (aibVar != null) {
            if (this.r5 && !z && ((ns1Var = this.a0) == null || !ns1Var.o4)) {
                i2 = 0;
            }
            aibVar.setVisibility(i2);
        }
        fs1 fs1Var = this.X1;
        if (fs1Var != null) {
            ViewPropertyAnimator animate = fs1Var.animate();
            if (!this.a0.o4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(r53.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                ge0Var = new ge0(false);
            } else {
                ge0Var = null;
            }
            aVar.setBackButtonDrawable(ge0Var);
            r7 r7Var = this.j0;
            if (r7Var != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                r7Var.setAlpha(f);
            }
            q6 q6Var = this.g0;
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
        wr1 wr1Var2 = this.A0;
        if (wr1Var2 != null) {
            int childCount = wr1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                wr1Var = this.A0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = wr1Var.getChildAt(i3);
                boolean z5 = childAt instanceof bd2;
                if (z5) {
                    s67Var = ((bd2) childAt).getMessageObject();
                } else if (childAt instanceof dm1) {
                    s67Var = ((dm1) childAt).getMessageObject();
                } else {
                    s67Var = null;
                }
                if (s67Var != null && (message = s67Var.k) != null && message.media_unread && message.mentioned) {
                    if (!s67.Q4(message) && !s67Var.g4()) {
                        int i4 = this.D6 - 1;
                        this.D6 = i4;
                        if (i4 <= 0) {
                            this.D6 = 0;
                            this.E6 = true;
                            nc(false);
                        } else {
                            this.y1.c(2, i4, true);
                        }
                        ye7 messagesController = getMessagesController();
                        int e1 = s67Var.e1();
                        if (de2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.w3(j, e1, this.l6);
                        s67Var.k.media_unread = false;
                    }
                    if (z5) {
                        bd2 bd2Var = (bd2) childAt;
                        bd2Var.setHighlighted(false);
                        bd2Var.r3();
                    }
                }
                i3++;
            }
            wr1Var.setItemAnimator(null);
        }
        Qc(false);
        td();
        hs1 hs1Var = this.m2;
        if (hs1Var != null) {
            if (!z && !this.nb) {
                z3 = true;
            } else {
                z3 = false;
            }
            hs1Var.setEnabled(z3);
        }
        hs1 hs1Var2 = this.o2;
        if (hs1Var2 != null) {
            if (!z && !this.nb) {
                z2 = true;
            } else {
                z2 = false;
            }
            hs1Var2.setEnabled(z2);
        }
        mt1 mt1Var = this.M2;
        if (mt1Var != null) {
            mt1Var.setEnabled(!isInPreviewMode());
        }
        nu1 nu1Var = this.m1;
        if (nu1Var != null) {
            if (this.inBubbleMode || this.nb || this.inPreviewMode) {
                z4 = false;
            }
            nu1Var.setOccupyStatusBar(z4);
        }
    }

    public final void t5() {
        if (this.O3 != null) {
            return;
        }
        lt1 lt1Var = new lt1(this, getParentActivity(), this, this.Ca);
        this.O3 = lt1Var;
        this.m1.addView(lt1Var, 17, dve.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void t6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.t6(int, java.lang.Object[]):void");
    }

    public final float t7(float f) {
        zv1 zv1Var = this.Ba;
        if (zv1Var != null) {
            this = zv1Var;
        }
        v02 v02Var = this.b1;
        if (v02Var == null) {
            return 0.0f;
        }
        return v02Var.c(f);
    }

    public final void t8(TLRPC.Document document) {
        this.L4.put(document, 0);
        jaa.B(this.currentAccount).t0(document, null, this.l6, null, null, null, this.D5, null, true, 0, 0, false, null, X6(), 0L, k7(), this.y5);
    }

    public final void t9(long j, long j2) {
        wq0.b(this.currentAccount).h(j, j2, false);
        this.Fc = null;
    }

    public final void ta(String str, boolean z) {
        boolean z2;
        ks1 ks1Var;
        r7 r7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                d6();
                ei5 ei5Var = this.K1;
                if (ei5Var != null && ei5Var.W) {
                    ei5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                ei5 ei5Var2 = this.L1;
                if (ei5Var2 != null && ei5Var2.W) {
                    ei5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    hm.d3(new hm1(this, str, (byte) 3), 200L);
                    return;
                }
                this.J3 = str;
                this.I3 = str;
                boolean contains = str.contains("@");
                d5(true);
                if (!this.actionBar.o0) {
                    this.yd.a(true, true);
                    r7 r7Var2 = this.j0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                    q6 q6Var = this.g0;
                    if (q6Var != null) {
                        q6Var.e(8);
                    }
                    es2 es2Var = this.f0;
                    if (es2Var != null) {
                        es2Var.b(false);
                    }
                    if ((this.s4 == 0 || (i = this.g4) == 3 || i == 8) && (r7Var = this.k0) != null) {
                        r7Var.setVisibility(0);
                    }
                    r7 r7Var3 = this.p0;
                    if (r7Var3 != null && this.ia) {
                        r7Var3.setVisibility(8);
                    }
                    q6 q6Var2 = this.q0;
                    if (q6Var2 != null && this.ja) {
                        q6Var2.e(8);
                    }
                    r7 r7Var4 = this.l0;
                    if (r7Var4 != null) {
                        r7Var4.setVisibility(8);
                    }
                    r7 r7Var5 = this.m0;
                    if (r7Var5 != null) {
                        r7Var5.setVisibility(8);
                    }
                    this.r0 = true;
                    od(0, 0, -1);
                    Qc(false);
                }
                zs1 zs1Var = this.D1;
                if (zs1Var != null && zs1Var.F > 0.5f) {
                    zs1Var.g(false);
                }
                ImageView imageView = this.i3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!de2.V(this.e) || !de2.t0(this.e) || this.J3 == null)) {
                    this.G1 = (byte) 0;
                } else {
                    this.G1 = (byte) 2;
                }
                this.k5 = false;
                int i2 = this.d4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    wg5.a(i3).b(3).a();
                } else {
                    wg5 a = wg5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                is1 is1Var = this.F1;
                if (is1Var != null) {
                    is1Var.h.clear();
                }
                r7 r7Var6 = this.k0;
                if (r7Var6 != null) {
                    this.bd = true;
                    r7Var6.G(false);
                    this.bd = false;
                }
                r7 r7Var7 = this.k0;
                if (r7Var7 != null) {
                    r7Var7.setSearchFieldCaption(null);
                    this.k0.P(str, false);
                    this.k0.setSearchFieldHint(nd6.M0(2131745459, null));
                }
                getMediaDataController().a2(this.I3, this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, false, this.F3);
                hd(0, true);
                this.s2.e(true, true);
                oc(true);
                ks1 ks1Var2 = this.E1;
                if (ks1Var2 != null) {
                    ks1Var2.b(!contains);
                    qd();
                }
                if ((contains || z) && this.J3 != null && (ks1Var = this.E1) != null) {
                    int currentPosition = ks1Var.a.getCurrentPosition();
                    byte b = this.G1;
                    if (currentPosition != b) {
                        this.E1.a.e(b, b);
                    }
                }
                wg5.a(this.currentAccount).c(this.J3);
                this.I1.f.O(true);
                View currentView = this.F1.getCurrentView();
                if (currentView instanceof hw1) {
                    ((hw1) currentView).a.sd(this.J3);
                }
            }
        }
    }

    public final void tb(int r26, int r27, boolean r28, int r29, boolean r30, int r31, java.lang.Integer r32, byte[] r33, java.lang.Runnable r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.tb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void tc(boolean z) {
        if (this.R != null) {
            if (!hm.O1() && !this.v4 && this.f == null) {
                Boolean bool = this.Ub;
                if (bool == null) {
                    bool = Boolean.valueOf(ga6.e(360928));
                    this.Ub = bool;
                }
                if (bool.booleanValue()) {
                    this.Tb = z;
                    return;
                }
            }
            int i = 0;
            if (this.g6 && rha.c()) {
                if (z == this.Tb) {
                    return;
                }
                this.Tb = z;
                FrameLayout frameLayout = this.R;
                if (z) {
                    if (frameLayout.getVisibility() != 0) {
                        this.R.setVisibility(0);
                        this.R.setAlpha(0.0f);
                        this.R.setScaleX(0.3f);
                        this.R.setScaleY(0.3f);
                    }
                    this.R.animate().setListener(null).cancel();
                    this.R.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    return;
                }
                frameLayout.animate().setListener(null).cancel();
                this.R.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new zq1(this, (byte) 3)).start();
                return;
            }
            this.Tb = z;
            FrameLayout frameLayout2 = this.R;
            if (!z) {
                i = 4;
            }
            frameLayout2.setVisibility(i);
        }
    }

    public final void td() {
        ns1 ns1Var;
        if (this.T != null) {
            this.H0.setBackground(null);
            this.H0.setOnClickListener(null);
            boolean z = true;
            if (this.g4 == 3 && f7() == 2666000) {
                this.H0.setText(nd6.M0(2131753843, null));
                this.T.setVisibility(0);
                this.X1.setVisibility(8);
                this.X1.setTag(null);
                bd();
                aib aibVar = this.s1;
                if (aibVar != null) {
                    aibVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !de2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!de2.p(chat2) && !de2.u(chat2) && !de2.s(chat2) && !de2.v(chat2) && !de2.l(chat2) && !de2.o(chat2) && !de2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!de2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (de2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231130).mutate();
                                    int i = brb.Fi;
                                    mutate.setTint(getThemedColor(i));
                                    this.Q0 = mutate;
                                    this.N0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, hm.L(14.0f), hm.L(14.0f));
                                    go2 go2Var = new go2(null, mutate, hm.L(-6.0f), hm.L(-6.0f));
                                    int L = hm.L(14.0f);
                                    int L2 = hm.L(14.0f);
                                    go2Var.e = L;
                                    go2Var.f = L2;
                                    int L3 = hm.L(14.0f);
                                    int L4 = hm.L(14.0f);
                                    go2Var.h = L3;
                                    go2Var.n = L4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(nd6.M0(2131753542, null)));
                                    spannableStringBuilder.setSpan(new kp4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(go2Var, 1), 0, 1, 33);
                                    TextView textView = this.H0;
                                    int i2 = brb.i6;
                                    asb.R(textView, brb.g0(0, brb.w0(null, i2, false)), null, asb.M(i2), null);
                                    this.H0.setText(spannableStringBuilder);
                                    this.H0.setOnClickListener(new lm1(this, (byte) 1));
                                } else {
                                    this.H0.setText(nd6.M0(2131749273, null));
                                }
                            } else {
                                boolean B1 = hm.B1(chat4.banned_rights);
                                TextView textView2 = this.H0;
                                if (B1) {
                                    textView2.setText(nd6.M0(2131745293, null));
                                } else {
                                    textView2.setText(nd6.a0("SendMessageRestricted", null, 2131745294, nd6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.T.setVisibility(0);
                            this.X1.setVisibility(8);
                            this.X1.setTag(null);
                            bd();
                            aib aibVar2 = this.s1;
                            if (aibVar2 != null) {
                                aibVar2.f();
                            }
                        }
                    }
                }
                U5(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.n1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.H0.setText(nd6.M0(2131751062, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        mk9.r("AwaitingEncryption", null, 2131753718, new Object[]{b10.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.H0);
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.H0.setText(nd6.M0(2131751061, null));
                        this.T.setVisibility(0);
                        this.a0.setVisibility(4);
                        this.a0.setFieldText("");
                        getMediaDataController().F(this.l6, this.s4, false);
                    } else {
                        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                            this.T.setVisibility(4);
                            if (!this.inPreviewMode && !this.nb && this.g4 != 3) {
                                this.a0.setVisibility(0);
                            }
                        }
                        z = false;
                    }
                    i5();
                    R4(false);
                } else {
                    this.T.setVisibility(4);
                    if (this.s1 != null && (ns1Var = this.a0) != null && ns1Var.L0()) {
                        this.s1.e();
                        return;
                    }
                    return;
                }
            }
            if (this.inPreviewMode) {
                this.T.setVisibility(4);
            }
            if (z) {
                this.a0.N0(false);
                if (getParentActivity() != null) {
                    hm.t1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    public final void u5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.zc > 1000) {
            z = true;
        }
        hn1 hn1Var = this.Ac;
        hm.r(hn1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        hm.d3(hn1Var, j);
    }

    public final void u6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.u6(java.lang.Object[]):void");
    }

    public final float u7(i4c i4cVar) {
        float f;
        m4c m4cVar = this.g2;
        if (m4cVar != null) {
            float L = hm.L(7.0f);
            float h = m4cVar.h(i4cVar);
            if (i4cVar == i4c.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (hm.L(f) + L) * h;
        }
        return 0.0f;
    }

    public final void u8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            h2b.n1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void u9(s67 s67Var, Long l, Runnable runnable) {
        e0b.v(this.currentAccount, false).k0(s67Var, l.longValue(), runnable, false);
    }

    public final boolean ua(String str, bd2 bd2Var, CharacterStyle characterStyle, int i, int i2) {
        zv1 zv1Var;
        rn1 rn1Var;
        boolean z;
        zv1 zv1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic f;
        if (this.e == null || str == null || this.g4 != 0) {
            return false;
        }
        if (bd2Var != null && (characterStyle != null || i2 != 1)) {
            zv1Var = this;
            rn1Var = new rn1(zv1Var, i, i2, characterStyle, bd2Var);
        } else {
            zv1Var = this;
            rn1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (de2.K(zv1Var.e, false) != null) {
                try {
                    if (Gd == null) {
                        Gd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Hd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Gd.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (de2.O(matcher.group(2), zv1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g = uj8.g(parse);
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
                                if (de2.c0(zv1Var.e) && i3 != zv1Var.c()) {
                                    return false;
                                }
                                zv1Var.L7 = true;
                                if (zv1Var.g4 == 2) {
                                    zv1Var.o9.a0(parseInt);
                                    zv1Var.finishFragment();
                                    return true;
                                }
                                int U = LaunchActivity.U(parse);
                                zv1Var.Q7 = U;
                                if (U >= 0) {
                                    zv1Var.R7 = parseInt;
                                }
                                zv1Var.tb(parseInt, i, true, 0, false, 0, num, g, rn1Var);
                                return true;
                            }
                            zv1Var2 = zv1Var;
                        } catch (Exception e) {
                            e = e;
                            fd4.g(e, true);
                            return z;
                        }
                    } else {
                        zv1Var2 = zv1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Hd.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (de2.O(matcher2.group(2), zv1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        zv1Var2.y8 = queryParameter2;
                                        zv1Var2.a5(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (de2.O(lowerCase, zv1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (zv1Var2.g4 == 2) {
                            zv1Var2.o9.a0(intValue3);
                            zv1Var2.finishFragment();
                            return true;
                        }
                        zv1Var2.tb(intValue3, i, true, 0, false, 0, null, null, rn1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                zv1 zv1Var3 = zv1Var;
                try {
                    Pattern pattern = Id;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        Id = pattern;
                    }
                    Matcher matcher3 = pattern.matcher(str);
                    if (!matcher3.find(2) || !matcher3.find(3) || matcher3.group(4) != null) {
                        return false;
                    }
                    long parseLong = Long.parseLong(matcher3.group(2));
                    int parseInt2 = Integer.parseInt(matcher3.group(3));
                    if (parseLong != zv1Var3.e.id || parseInt2 == 0) {
                        return false;
                    }
                    Uri parse3 = Uri.parse(str);
                    int intValue6 = Utilities.z(parse3.getQueryParameter("thread")).intValue();
                    int intValue7 = Utilities.z(parse3.getQueryParameter("topic")).intValue();
                    int intValue8 = Utilities.z(parse3.getQueryParameter("comment")).intValue();
                    String queryParameter3 = parse3.getQueryParameter("task");
                    if (queryParameter3 != null) {
                        num2 = Utilities.z(queryParameter3);
                    } else {
                        num2 = null;
                    }
                    byte[] g2 = uj8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (de2.c0(zv1Var3.e) && (f = zv1Var3.getMessagesController().h4.f(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = zv1Var3.r4;
                        if (tL_forumTopic == null || tL_forumTopic.id != f.id) {
                            return false;
                        }
                        return true;
                    }
                    zv1Var3.L7 = true;
                    if (zv1Var3.g4 == 2) {
                        zv1Var3.o9.a0(parseInt2);
                        zv1Var3.finishFragment();
                        return true;
                    }
                    zv1Var3.tb(parseInt2, i, true, 0, false, 0, num2, g2, rn1Var);
                    return true;
                } catch (Exception e4) {
                    fd4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.z(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.A(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.z(parse4.getQueryParameter("thread")).intValue();
            long j = zv1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                qa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            zv1 zv1Var4 = zv1Var;
            zv1Var4.L7 = true;
            if (zv1Var4.g4 == 2) {
                zv1Var4.o9.a0(intValue9);
                zv1Var4.finishFragment();
                return true;
            }
            zv1Var4.tb(intValue9, i, true, 0, false, 0, null, null, rn1Var);
            return true;
        }
    }

    public final void ub(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.ub(java.lang.CharSequence, boolean):void");
    }

    public final void uc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = nd6.M0(2131752606, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131752607, null);
        alertDialog$Builder.j(nd6.M0(2131746016, null), new em1(this, (byte) 6));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        showDialog(ieVar);
    }

    public final void ud() {
        boolean z;
        int i;
        int i2;
        k67 k67Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.o6;
        if (i3 == 0) {
            ArrayList<s67> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    s67 s67Var = (s67) sparseArrayArr[i4].valueAt(i5);
                    if (s67Var.z2()) {
                        n67 v7 = v7(s67Var);
                        if (v7 != null) {
                            k67Var = v7.d(s67Var);
                        } else {
                            k67Var = null;
                        }
                        if (k67Var != null) {
                            if (!k67Var.h) {
                            }
                        }
                    }
                    arrayList.add(s67Var);
                }
            }
            gt1 gt1Var = this.Nb;
            if (gt1Var != null) {
                gt1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.Nb.getSelectedReactions().isEmpty();
                z = !isEmpty;
                gt1 gt1Var2 = this.Nb;
                if (isEmpty) {
                    i2 = 2131745568;
                } else {
                    i2 = 2131745567;
                }
                gt1Var2.setHint(nd6.M0(i2, null));
                hm.d3(new mz(this, (byte) 3), 120L);
            } else {
                z = !x69.f(arrayList).isEmpty();
            }
            r7 j = this.actionBar.r(null).j(28);
            if (j != null) {
                if (z) {
                    i = 2131231903;
                } else {
                    i = 2131231905;
                }
                t49 t49Var = j.y;
                if (t49Var != null && j.E != i) {
                    j.E = i;
                    hm.L3(t49Var, i);
                }
            }
        }
        if (this.wa != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                arrayList2.add((s67) sparseArray.valueAt(i6));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i7 = 0; i7 < sparseArray2.size(); i7++) {
                arrayList2.add((s67) sparseArray2.valueAt(i7));
            }
            this.wa.setSelectedMessages(arrayList2);
        }
    }

    public final void v5() {
        int u7 = (int) (u7(i4c.c) + this.U.getInputBubbleHeight() + this.w.d() + hm.L(9.0f) + hm.L(7.0f));
        this.Z.setFadeZoneBottom(u7);
        int b = owe.b(hm.L(36.0f) + (this.m1.getMeasuredHeight() - u7), 0, this.m1.getMeasuredHeight());
        int measuredWidth = this.m1.getMeasuredWidth();
        Rect rect = Ld;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.Ya, this.A0.getMeasuredWidth(), hm.L(36.0f) + ((this.A0.getMeasuredHeight() - this.Za) - u7));
    }

    public final void v6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        zv1 zv1Var;
        int i2;
        zv1 zv1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && zv1Var2.r5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    iaa iaaVar = (iaa) arrayList3.get(i3);
                    if (iaaVar.m == null && iaaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((iaa) arrayList3.get(0)).d)) {
                    haa b = haa.b(((iaa) arrayList3.get(0)).d, zv1Var2.l6, zv1Var2.F5, zv1Var2.m4, null, false, ((iaa) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = zv1Var2.X6();
                    jaa.B(zv1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                iaa iaaVar2 = (iaa) arrayList3.get(i4);
                if (iaaVar2.m != null && iaaVar2.k == null) {
                    k5 accountInstance = zv1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = iaaVar2.m;
                    HashMap hashMap = iaaVar2.n;
                    int i5 = i4;
                    jaa.R(i, zv1Var2.l6, 0L, zv1Var2.k7(), accountInstance, zv1Var2.D5, zv1Var2.F5, zv1Var2.m4, zv1Var2.X6(), hashMap, botInlineResult, null, zv1Var2, z);
                    arrayList2 = arrayList;
                    zv1Var = zv1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    zv1Var = zv1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                zv1Var2 = zv1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            zv1 zv1Var3 = zv1Var2;
            if (!arrayList4.isEmpty()) {
                zv1Var3.F6(((iaa) arrayList4.get(0)).d, ((iaa) arrayList4.get(0)).i);
                jaa.W(zv1Var3.getAccountInstance(), arrayList4, zv1Var3.l6, zv1Var3.F5, zv1Var3.m4, null, zv1Var3.D5, false, true, zv1Var3.H5, null, z, i, 0, ((iaa) arrayList4.get(0)).t, null, zv1Var3.X6(), 0L, false, 0L, zv1Var3.k7(), zv1Var3.y5, null, false);
                E4();
                if (i != 0) {
                    int i6 = this.h4;
                    if (i6 == -1) {
                        this.h4 = 0;
                        i6 = 0;
                    }
                    this.h4 = arrayList.size() + i6;
                    nd(true);
                }
            }
        }
    }

    public final n67 v7(s67 s67Var) {
        if (s67Var.c1() != 0) {
            n67 n67Var = (n67) this.P6.f(s67Var.c1());
            if (n67Var == null || (n67Var.d.size() > 1 && n67Var.d(s67Var) != null)) {
                return n67Var;
            }
            return null;
        }
        return null;
    }

    public final void v8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, ep1 ep1Var) {
        String str4;
        j6c j6cVar;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            go1 go1Var = new go1(this, (byte) 19);
            String[] strArr = s6c.R1;
            if (parentActivity == null) {
                j6cVar = null;
            } else {
                j6c j6cVar2 = new j6c(parentActivity, str, str4, inputPeer, i2, richMessage, go1Var);
                j6cVar2.O0(z);
                j6cVar2.M1 = this;
                j6cVar2.N1 = ep1Var;
                if (getParentActivity() != null) {
                    showDialog(j6cVar2);
                }
                j6cVar = j6cVar2;
            }
            j6cVar.p0 = false;
            M5(false);
            SharedPreferences sharedPreferences = ye7.t1(this.currentAccount).X3;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = ye7.t1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                Ad(true);
            }
        }
    }

    public final void v9(TLRPC.TL_error tL_error, TLRPC.TL_messages_editMessage tL_messages_editMessage) {
        jk.c0(this.currentAccount, tL_error, this, tL_messages_editMessage, new Object[0]);
    }

    public final void va(s67 s67Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = s67Var.k.peer_id;
        long j = peer.channel_id;
        if (j != 0) {
            bundle.putLong("chat_id", j);
        } else {
            long j2 = peer.chat_id;
            if (j2 != 0) {
                bundle.putLong("chat_id", j2);
            } else {
                long j3 = peer.user_id;
                if (j3 != 0) {
                    bundle.putLong("user_id", j3);
                }
            }
        }
        bundle.putInt("message_id", s67Var.L1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new zv1(bundle));
        }
    }

    public final void vb(TLRPC.Chat chat, TLRPC.User user) {
        String str;
        this.D3 = user;
        this.E3 = chat;
        if (this.k0 != null && this.X1 != null) {
            if (user == null) {
                if (chat != null) {
                    str = chat.title;
                } else {
                    return;
                }
            } else {
                str = user.first_name;
                if (TextUtils.isEmpty(str)) {
                    str = this.D3.last_name;
                }
            }
            if (str != null) {
                if (str.length() > 10) {
                    str = str.substring(0, 10);
                }
                this.C3 = false;
                String M0 = nd6.M0(2131745462, null);
                SpannableString spannableString = new SpannableString(te4.y(M0, " ", str));
                spannableString.setSpan(new kp4(brb.B8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.k0.setSearchFieldCaption(spannableString);
                this.X1.getAdapter().U(null, 0, null, false, true);
                this.k0.setSearchFieldHint(null);
                this.k0.o();
                iu6 mediaDataController = getMediaDataController();
                this.I3 = "";
                mediaDataController.a2("", this.l6, this.d7, this.classGuid, 0, this.s4, false, this.D3, this.E3, true, this.F3);
            }
        }
    }

    public final void vc() {
        String str;
        if (this.yc != null) {
            return;
        }
        if (this.F5 != null) {
            str = getMessagesController().d1(this.F5.R1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = nd6.M0(2131743434, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(nd6.a0(null, null, 2131743435, str));
        alertDialog$Builder.j(nd6.M0(2131751268, null), new em1(this, (byte) 15));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new em1(this, (byte) 16));
        ieVar.setOnDismissListener(new km1(this, (byte) 7));
        this.yc = alertDialog$Builder.o();
    }

    public final void vd() {
        u02 u02Var;
        q6 q6Var;
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            if (this.g4 != 1 && !this.v4 && !g8()) {
                u02Var = null;
            } else {
                u02Var = this.y1;
            }
            ns1Var.setSideButtonsForAttach(u02Var);
            boolean g8 = g8();
            if (this.Kb != g8) {
                this.Kb = g8;
                r7 r7Var = this.j0;
                if ((r7Var != null && r7Var.getVisibility() == 0) || ((q6Var = this.g0) != null && q6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.o0 && !aVar.z()) {
                        if (this.a0.L0() && TextUtils.isEmpty(this.a0.getSlowModeTimer()) && !g8()) {
                            q6 q6Var2 = this.g0;
                            if (q6Var2 != null) {
                                q6Var2.e(0);
                            }
                            r7 r7Var2 = this.j0;
                            if (r7Var2 != null) {
                                r7Var2.setVisibility(8);
                            }
                            es2 es2Var = this.f0;
                            if (es2Var != null) {
                                es2Var.b(true);
                            }
                        } else {
                            q6 q6Var3 = this.g0;
                            if (q6Var3 != null) {
                                q6Var3.e(8);
                            }
                            r7 r7Var3 = this.j0;
                            if (r7Var3 != null) {
                                r7Var3.setVisibility(0);
                            }
                            es2 es2Var2 = this.f0;
                            if (es2Var2 != null) {
                                es2Var2.b(false);
                            }
                        }
                        qr1 qr1Var = this.p1;
                        if (qr1Var != null) {
                            qr1Var.l0 = false;
                        }
                    }
                }
            }
        }
    }

    public final void w5() {
        int i;
        if (this.p1 != null) {
            float actionModeFactor = (1.0f - this.yd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float R1 = hm.R1(0.95f, 1.0f, actionModeFactor);
            this.p1.setScaleX(R1);
            this.p1.setScaleY(R1);
            this.p1.setAlpha(actionModeFactor);
            qr1 qr1Var = this.p1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            qr1Var.setVisibility(i);
        }
    }

    public final void w6(View view) {
        x6(view, false);
    }

    public final float w7(bd2 bd2Var, float f) {
        int[] iArr = this.Wb;
        bd2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void w8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, ep1 ep1Var) {
        String str4;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            s6c.Q0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, str, str4, charSequence, z, ep1Var, new go1(this, (byte) 20)).p0 = false;
            M5(false);
            SharedPreferences sharedPreferences = ye7.t1(this.currentAccount).X3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = ye7.t1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Ad(true);
            }
        }
    }

    public final void w9(TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages) {
        long j;
        op7 f = op7.f(this.currentAccount);
        ArrayList<Integer> arrayList = tL_messages_sendScheduledMessages.id;
        long e = getUserConfig().e();
        long j2 = this.l6;
        if (e == j2) {
            j = 0;
        } else {
            j = -j2;
        }
        Long valueOf = Long.valueOf(j);
        Boolean bool = Boolean.TRUE;
        f.k(op7.v, arrayList, valueOf, bool, bool);
    }

    public final void wa(s67 s67Var) {
        if (nec.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = s67Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                J(messageFwdHeader.saved_from_msg_id, s67Var.e1(), 0, 0, true, true);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = s67Var.k.fwd_from.saved_from_peer;
        long j = peer.channel_id;
        if (j != 0) {
            bundle.putLong("chat_id", j);
        } else {
            long j2 = peer.chat_id;
            if (j2 != 0) {
                bundle.putLong("chat_id", j2);
            } else {
                long j3 = peer.user_id;
                if (j3 != 0) {
                    bundle.putLong("user_id", j3);
                }
            }
        }
        bundle.putInt("message_id", s67Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new zv1(bundle));
        }
    }

    public final void wb(View view, s67 s67Var, x69 x69Var, View view2, float f, float f2, l79 l79Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        l79 l79Var2;
        String str;
        TLRPC.Document e;
        s67 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        jg0 jg0Var;
        gya gyaVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!X7() && s67Var != null) {
            if (getMessagesController().y2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (l79Var != null && l79Var.a) {
                M5(true);
                if (view == null) {
                    jg0Var = L6(s67Var.e1(), true);
                } else {
                    jg0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (jg0Var != null) {
                        try {
                            jg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = s67Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -xza.b(s67Var).a;
                    TLRPC.ChatFull O0 = getMessagesController().O0(j);
                    if (O0 != null && !O0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j));
                        d41 b0 = d41.b0(this);
                        if (N0 != null) {
                            str2 = N0.title;
                        }
                        b0.Q(2131624221, 36, hm.S2(nd6.a0(null, null, 2131744657, str2))).k(true);
                        return;
                    }
                    c0b c0bVar = e0b.v(this.currentAccount, false).B;
                    if (c0bVar != null) {
                        c0bVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.l6;
                    if (O0 != null && !O0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    y2b y2bVar = new y2b(parentActivity, i3, j2, this, s67Var, arrayList, z6, false, 0L, this.Ca);
                    s67Var.e1();
                    y2bVar.P1 = this;
                    y2bVar.Q1 = jg0Var;
                    y2bVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -xza.b(s67Var).a;
                TLRPC.ChatFull O02 = getMessagesController().O0(j3);
                if (O02 != null && !O02.paid_reactions_available) {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(j3));
                    d41 b02 = d41.b0(this);
                    if (N02 != null) {
                        str2 = N02.title;
                    }
                    b02.Q(2131624221, 36, hm.S2(nd6.a0(null, null, 2131744657, str2))).k(true);
                    return;
                }
                c0b c0 = e0b.v(this.currentAccount, false).c0(s67Var, this, 1L, true, true, null);
                if (c0 != null && (jg0Var instanceof jg0)) {
                    if (this.od == null) {
                        this.od = new gya(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        gyaVar = null;
                    } else {
                        ViewParent parent = this.od.getParent();
                        gya gyaVar2 = this.od;
                        if (parent != layoutContainer) {
                            hm.B2(gyaVar2);
                            layoutContainer.addView(this.od, dve.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(gyaVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.od.bringToFront();
                        }
                        gyaVar = this.od;
                    }
                    gyaVar.setMessageCell((jg0) jg0Var);
                    c0.o = gyaVar;
                    gyaVar.J = false;
                    gyaVar.b(1.0f, null);
                    jg0Var.getLocationInWindow(new int[2]);
                    gyaVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (jg0Var instanceof bd2) {
                        i = ((bd2) jg0Var).W;
                    } else {
                        i = 0;
                    }
                    gyaVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = s67Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new jn8((e) this, 24, true).show();
            } else {
                if (s67Var.w2() && l79Var != null) {
                    for (int i4 = 0; i4 < s67Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = s67Var.k.reactions.results.get(i4);
                        if (l79Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !de2.V(chat) && !de2.w(26, this.e)) {
                    ht2.v(null, 2131745287, d41.b0(this), 2131624007, 36);
                    return;
                }
                h79.b(false);
                int size = s67Var.y0().size();
                boolean G5 = s67Var.G5(l79Var, z2);
                int e1 = s67Var.e1();
                long c1 = s67Var.c1();
                zj6 zj6Var = this.P6;
                if (zj6Var.f(c1) != null && (b = ((n67) zj6Var.f(s67Var.c1())).b(9)) != null) {
                    e1 = b.e1();
                }
                int i5 = e1;
                if (G5) {
                    jg0 L6 = L6(i5, true);
                    if (!rha.s1 && L6 != null && l79Var != null && !getUserConfig().p() && size == 1) {
                        rha.B(true);
                        long j4 = l79Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i7).r.get(l79Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = wm.e(i7, j4);
                        }
                        if (e != null) {
                            v31 q = d41.b0(this).q(e, nd6.M0(2131752151, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (x69Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        h79.d(this, x69Var, L6, view2, f, f2, l79Var, i8, i2);
                    }
                }
                if (G5 && l79Var != null && (str = l79Var.f) != null) {
                    hm.g2(nd6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(s67Var.y0());
                jaa sendMessagesHelper = getSendMessagesHelper();
                if (G5) {
                    l79Var2 = l79Var;
                } else {
                    l79Var2 = null;
                }
                yq1 yq1Var = new yq1(this, z4, z, i5, G5, x69Var, f, f2, l79Var, s67Var);
                this.ad = yq1Var;
                sendMessagesHelper.r0(s67Var, arrayList2, l79Var2, z2, z3, this, yq1Var);
                if (z || z4) {
                    Zc(s67Var, true);
                    this.ad.run();
                }
                if (!z4) {
                    hm.d3(this.ad, 50L);
                }
            }
        }
    }

    public final void wc(View view, CharSequence charSequence, boolean z) {
        ei5 ei5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((ei5Var = this.B2) != null && ei5Var.W)) {
                this.B2.u(hm.S2(nd6.a0("SlowModeHint", null, 2131745007, charSequence)));
                if (z) {
                    this.B2.y(view, true);
                }
            }
        }
    }

    public final void wd(boolean z, boolean z2) {
        boolean z3;
        s67 s67Var;
        bsc bscVar;
        if (this.fragmentView != null && !this.I5) {
            int childCount = this.A0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.A0.getChildAt(i);
                    if (childAt instanceof dm1) {
                        dm1 dm1Var = (dm1) childAt;
                        s67 messageObject = dm1Var.getMessageObject();
                        if (this.d8 != Integer.MAX_VALUE && messageObject != null && messageObject.e1() == this.d8 && dm1Var.U()) {
                            dsc dscVar = dm1Var.J0;
                            if (!dscVar.h0 && (dscVar.e0 == 0 || (bscVar = dscVar.d0) == null || bscVar.c())) {
                                dscVar.e();
                                bsc bscVar2 = dscVar.d0;
                                bscVar2.v = 600L;
                                bscVar2.b = -1L;
                                bscVar2.c = -1L;
                                dscVar.e0 = SystemClock.elapsedRealtime();
                                dscVar.f0 = false;
                                dscVar.a.invalidate();
                            }
                        }
                    }
                    if (childAt instanceof bd2) {
                        bd2 bd2Var = (bd2) childAt;
                        s67 messageObject2 = bd2Var.getMessageObject();
                        if (this.J8 != null && ((messageObject2.g4() || s67.K4(messageObject2.k)) && !messageObject2.S4() && MediaController.z().H(messageObject2))) {
                            ImageReceiver photoImage = bd2Var.getPhotoImage();
                            this.J8.setTranslationX(bd2Var.getX() + photoImage.L0);
                            this.J8.setTranslationY((this.A0.getY() + ((bd2Var.getY() + bd2Var.getPaddingTop()) + photoImage.M0)) - this.J8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.J8.getLayoutParams();
                            boolean g4 = messageObject2.g4();
                            qs1 qs1Var = this.J8;
                            if (g4) {
                                qs1Var.setTag(2131296593, null);
                                if (layoutParams.width != hm.b3(f8(), U7()) || layoutParams.height != hm.b3(f8(), U7())) {
                                    int b3 = hm.b3(f8(), U7());
                                    layoutParams.height = b3;
                                    layoutParams.width = b3;
                                    this.L8.setResizeMode(0);
                                    this.J8.setLayoutParams(layoutParams);
                                }
                                float b32 = (hm.b3(f8(), U7()) + (hm.x << 1)) / hm.b3(f8(), U7());
                                float b33 = bd2Var.getPhotoImage().N0 / hm.b3(f8(), U7());
                                if (this.J8.getScaleX() != b33) {
                                    this.J8.invalidate();
                                    this.fragmentView.invalidate();
                                }
                                this.J8.setPivotX(0.0f);
                                this.J8.setPivotY(0.0f);
                                this.J8.setScaleX(b33);
                                this.J8.setScaleY(b33);
                                this.M8.setScaleX(b32);
                                this.M8.setScaleY(b32);
                            } else {
                                qs1Var.setTag(2131296593, photoImage);
                                if (layoutParams.width != photoImage.N0 || layoutParams.height != photoImage.O0) {
                                    this.L8.setResizeMode(3);
                                    layoutParams.width = (int) photoImage.N0;
                                    layoutParams.height = (int) photoImage.O0;
                                    this.J8.setLayoutParams(layoutParams);
                                }
                                this.M8.setScaleX(1.0f);
                                this.M8.setScaleY(1.0f);
                            }
                            this.fragmentView.invalidate();
                            this.J8.invalidate();
                            z3 = true;
                        }
                    }
                    i++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (z && this.J8 != null && (s67Var = MediaController.z().v0) != null && s67Var.T == 0) {
                if (!z3) {
                    if (this.B3 && s67.K4(s67Var.k)) {
                        MediaController.z().m(true, true, false, false);
                        return;
                    }
                    this.J8.setTranslationY((-hm.b3(f8(), U7())) - 100);
                    this.fragmentView.invalidate();
                    if (s67Var.g4() || s67.K4(s67Var.k)) {
                        if (!this.B3 && MediaController.z().I0 == null) {
                            if (z2) {
                                J(s67Var.e1(), 0, 0, 0, false, true);
                                return;
                            }
                            return;
                        }
                        MediaController.z().m0(false);
                        return;
                    }
                    return;
                }
                MediaController.z().m0(true);
                if (!s67Var.g4() && !this.N8) {
                    this.A0.invalidate();
                }
            }
        }
    }

    @Override
    public final boolean x() {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public final ei5 x4(float f, int i, int i2, boolean z) {
        long j;
        ei5 ei5Var = new ei5(getParentActivity(), i);
        ei5Var.q(true);
        ei5Var.h = hm.L(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        ei5Var.d = j;
        ei5Var.U = true;
        ei5Var.e = true;
        ei5Var.j(z);
        ei5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
        ei5Var.v0 = hm.L(4.0f);
        ei5Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        ei5Var.l(this.L);
        FrameLayout.LayoutParams e = dve.e(-1, 150, 55);
        nu1 nu1Var = this.m1;
        if (i2 >= 0) {
            nu1Var.addView(ei5Var, i2, e);
            return ei5Var;
        }
        nu1Var.addView(ei5Var, e);
        return ei5Var;
    }

    public final void x5() {
        boolean z;
        is1 is1Var;
        if (this.Ba != null) {
            return;
        }
        int i = 0;
        if (this.xd.e >= 1.0f && ((is1Var = this.F1) == null || is1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        fi9 fi9Var = this.m1.M;
        if (!z) {
            i = 4;
        }
        fi9Var.setVisibility(i);
    }

    public final void x6(View view, boolean z) {
        boolean z2;
        Nb(view);
        if (view != this.y1) {
            z2 = true;
        } else {
            z2 = false;
        }
        y6(z, z2, 0.2f);
    }

    public final float x7(bd2 bd2Var, float f) {
        int[] iArr = this.Wb;
        bd2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.m1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void x8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, ep1 ep1Var) {
        String str3;
        if (this.v5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            s6c.Q0(getParentActivity(), this, inputPeer, iArr[0], this.v5.M2, strArr[0], str3, charSequence, z, ep1Var, new go1(this, (byte) 15)).p0 = false;
            M5(false);
            SharedPreferences sharedPreferences = ye7.t1(this.currentAccount).X3;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = ye7.t1(this.currentAccount).X3.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Ad(true);
            }
        }
    }

    public final void x9() {
        if (!q5(this.a0.getSendButton())) {
            if (getMediaController().H(this.v5)) {
                getMediaController().m(true, true, false, false);
            }
            TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = new TLRPC.TL_messages_sendScheduledMessages();
            tL_messages_sendScheduledMessages.peer = getMessagesController().k1(this.l6);
            if (this.w5 != null) {
                for (int i = 0; i < this.w5.d.size(); i++) {
                    tL_messages_sendScheduledMessages.id.add(Integer.valueOf(((s67) this.w5.d.get(i)).e1()));
                }
            } else {
                tL_messages_sendScheduledMessages.id.add(Integer.valueOf(this.v5.e1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_sendScheduledMessages, new qm(this, tL_messages_sendScheduledMessages, (byte) 16));
        }
    }

    public final boolean xa(bd2 bd2Var, s67 s67Var) {
        bd2 bd2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean l1;
        ln m;
        Bitmap m2;
        if (bd2Var == null) {
            int childCount = this.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof bd2) {
                    bd2Var2 = (bd2) childAt;
                    if (bd2Var2.getMessageObject().T(s67Var)) {
                        break;
                    }
                }
            }
        }
        bd2Var2 = bd2Var;
        if (s67.K4(s67Var.k)) {
            Eb(s67Var, true);
        }
        if (s67.K4(s67Var.k) && !s67Var.D2(true) && rha.x0 && s67Var.B() && !fh3.B(s67.B0(s67Var.k)) && !s67Var.z0 && !s67Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ad4 fileLoader = getFileLoader();
            TLRPC.Document F0 = s67Var.F0();
            fileLoader.getClass();
            ad4.K.c(new iw2(fileLoader, F0, s67Var, (byte) 27));
        }
        PhotoViewer.r0().T1(null, this, this.Ca);
        s67 s67Var2 = MediaController.z().v0;
        if (bd2Var2 != null && s67Var2 != null && s67.K4(s67Var2.k)) {
            getFileLoader().c0(s67Var2.F0(), false);
            if (s67Var2.T(s67Var) && (m = bd2Var2.getPhotoImage().m()) != null && this.M8 != null && this.J8.getTag() != null && (m2 = m.m()) != null) {
                try {
                    Bitmap bitmap = this.M8.getBitmap(m2.getWidth(), m2.getHeight());
                    new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    fd4.g(th, true);
                }
            }
            MediaController.z().m(true, true, false, s67Var2.T(s67Var));
        }
        if (this.g4 == 1 && (s67.K4(s67Var.k) || s67Var.D == 1)) {
            PhotoViewer.r0().k4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.M6.size();
            for (int i2 = 0; i2 < size; i2++) {
                s67 s67Var3 = (s67) this.M6.get(i2);
                if (s67.K4(s67Var3.k) || s67Var3.D == 1) {
                    arrayList.add(0, s67Var3);
                }
            }
            l1 = PhotoViewer.r0().n1(arrayList, arrayList.indexOf(s67Var), this.l6, 0L, c(), this.eb);
        } else {
            PhotoViewer r0 = PhotoViewer.r0();
            if (s67Var.D != 0) {
                j = this.l6;
                j2 = this.d7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            l1 = r0.l1(s67Var, this, j, j2, j3, this.eb);
            if (!l1 && z) {
                getFileLoader().f(s67Var.F0());
            }
        }
        H7(false);
        MediaController.z().w0 = null;
        return l1;
    }

    public final void xb() {
        oz6[] oz6VarArr;
        cw1 cw1Var;
        bw1 bw1Var;
        kw1[] kw1VarArr;
        xv1 xv1Var = this.Ca;
        if (xv1Var != null) {
            xv1Var.s();
        }
        kr1 kr1Var = this.y;
        if (kr1Var != null) {
            kr1Var.d();
        }
        kr1 kr1Var2 = this.x;
        if (kr1Var2 != null) {
            kr1Var2.d();
        }
        kr1 kr1Var3 = this.E;
        if (kr1Var3 != null) {
            kr1Var3.d();
        }
        ns1 ns1Var = this.a0;
        if (ns1Var != null) {
            ns1Var.updateColors();
        }
        f51 f51Var = this.Y1;
        if (f51Var != null) {
            f51Var.I0();
        }
        wr1 wr1Var = this.A0;
        if (wr1Var != null) {
            int childCount = wr1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.A0.getChildAt(i);
                if (childAt instanceof bd2) {
                    ((bd2) childAt).B0(0);
                } else if (childAt instanceof dm1) {
                    ((dm1) childAt).setInvalidateColors(true);
                }
            }
        }
        m8 m8Var = this.h9;
        if (m8Var != null && m8Var.getContentView() != null) {
            View contentView = this.h9.getContentView();
            int themedColor = getThemedColor(brb.G8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        sg8 sg8Var = this.O2;
        if (sg8Var != null) {
            sg8Var.d();
        }
        os1 os1Var = this.b0;
        if (os1Var != null && os1Var.getEditView() != null) {
            for (kw1 kw1Var : this.b0.getEditView().a) {
                if (kw1Var != null) {
                    kw1Var.d();
                }
            }
        }
        r7 r7Var = this.j0;
        if (r7Var != null) {
            r7Var.V();
        }
        hs1 hs1Var = this.m2;
        if (hs1Var != null) {
            hs1Var.updateColors();
        }
        qr1 qr1Var = this.p1;
        if (qr1Var != null) {
            qr1Var.updateColors();
        }
        nu1 nu1Var = this.m1;
        if (nu1Var != null) {
            nu1Var.M();
            fi9 fi9Var = this.m1.M;
            if (fi9Var != null) {
                fi9Var.invalidate();
            }
        }
        v02 v02Var = this.b1;
        if (v02Var != null) {
            jm0 jm0Var = v02Var.s;
            if (jm0Var != null) {
                jm0Var.updateColors();
            }
            brb.w0(null, brb.d6, false);
            v02Var.invalidate();
        }
        aib aibVar = this.s1;
        if (aibVar != null) {
            aibVar.updateColors();
        }
        qr1 qr1Var2 = this.p1;
        if (qr1Var2 != null && qr1Var2.getTimeItem() != null) {
            this.p1.getTimeItem().invalidate();
        }
        db2 db2Var = this.U;
        if (db2Var != null) {
            db2Var.updateColors();
        }
        u02 u02Var = this.y1;
        if (u02Var != null) {
            for (oz6 oz6Var : u02Var.e) {
                if (oz6Var != null && (bw1Var = (cw1Var = (cw1) oz6Var.b).b) != null) {
                    bw1Var.updateColors();
                    cw1Var.invalidate();
                }
            }
        }
        rs1 rs1Var = this.d1;
        if (rs1Var != null) {
            rs1Var.updateColors();
        }
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((jm0) it.next()).updateColors();
        }
        this.m1.invalidate();
        Iterator it2 = this.F.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void xc(e97 e97Var) {
        if (this.H5 == null) {
            return;
        }
        new d97(getParentActivity(), this.currentAccount, this.l6, e97Var, this, getResourceProvider(), 0, new gm1(this, (byte) 7)).show();
    }

    public final void xd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.xd(boolean):void");
    }

    @Override
    public final void y() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void y4(s67 s67Var, Integer num) {
        s67 s67Var2 = s67Var.C;
        if (s67Var2 != null) {
            int e1 = s67Var2.e1();
            SparseArray sparseArray = this.I6;
            ArrayList arrayList = (ArrayList) sparseArray.get(e1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(e1, arrayList);
            }
            int e12 = s67Var.e1();
            if (!arrayList.contains(Integer.valueOf(e12))) {
                arrayList.add(Integer.valueOf(e12));
            }
            if (num.intValue() != 0) {
                arrayList.remove(num);
            }
        }
    }

    public final void y5() {
        float f;
        ry1 ry1Var;
        float inputBubbleHeight = this.U.getInputBubbleHeight() + hm.L(15.0f) + u7(i4c.c) + this.w.d();
        ns1 ns1Var = this.a0;
        if (ns1Var != null && (ry1Var = ns1Var.n0) != null) {
            ry1Var.setTranslationY(-inputBubbleHeight);
        }
        fs1 fs1Var = this.X1;
        if (fs1Var != null) {
            if (fs1Var.g()) {
                f = hm.L(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            fs1Var.setTranslationY(f);
        }
    }

    public final void y6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        u02 u02Var;
        bd2 bd2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.a9;
        if (view instanceof bd2) {
            bd2 bd2Var2 = (bd2) view;
            bd2Var2.setInvalidatesParent(z3);
            if (z3) {
                ib(bd2Var2);
            }
        }
        this.m1.invalidate();
        this.A0.invalidate();
        AnimatorSet animatorSet = this.g9;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.g9.cancel();
        }
        this.g9 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float max = Math.max(this.Y8, f);
        float f2 = 1.0f;
        if (z3) {
            this.b9 = 1.0f;
            this.c9 = 0.0f;
            ValueAnimator valueAnimator = this.Zc;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.Z8 = true;
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
            if (z) {
                ex9.d(new pm1(this, (byte) 1));
            }
        } else {
            float f3 = this.Y8;
            this.c9 = f3 / max;
            this.Z8 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new qn1(this, max, (byte) 0));
        if ((!z3 || z2) && (u02Var = this.y1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(u02Var, property, f2));
        }
        this.g9.playTogether(arrayList);
        this.g9.setInterpolator(r53.h);
        this.g9.setDuration(320L);
        View view2 = this.a9;
        if (view2 instanceof bd2) {
            bd2Var = (bd2) view2;
        } else {
            bd2Var = null;
        }
        this.g9.addListener(new qx(this, z3, bd2Var, (byte) 1));
        if (this.a9 != null && this.b9 <= 0.0f) {
            Nb(null);
        }
        this.g9.start();
    }

    public final void y7(boolean z) {
        int i;
        int i2;
        if (this.g4 == 7) {
            wg5 a = wg5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.K3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            vg5 b = a.b(this.d4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                op7.f(a.a).k(op7.I0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((s67) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        iu6 mediaDataController = getMediaDataController();
        long j = this.l6;
        long j2 = this.d7;
        int i6 = this.classGuid;
        boolean z2 = this.ob;
        if (!z ? z2 : !z2) {
            i = 1;
        } else {
            i = 2;
        }
        mediaDataController.a2(null, j, j2, i6, i, this.s4, false, this.D3, this.E3, true, this.F3);
        oc(false);
    }

    public final void y8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (de2.j(chat) && !this.e.monoforum) {
                    z = true;
                }
                z = false;
            } else {
                if (this.h == null && (userFull = this.s8) != null) {
                    z = userFull.can_pin_message;
                }
                z = false;
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ca, getParentActivity());
                String M0 = nd6.M0(2131743465, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131743466, null);
                alertDialog$Builder.j(nd6.M0(2131743467, null), new em1(this, (byte) 19));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                showDialog(ieVar);
            } else if (!this.V4.isEmpty()) {
                ye7.t1(this.currentAccount).X3.edit().putInt("pin_" + this.l6, ((Integer) this.V4.get(0)).intValue()).commit();
                hd(0, true);
            }
        }
    }

    public final void y9(n67 n67Var, s67 s67Var, int i, int i2) {
        if (n67Var != null) {
            ArrayList arrayList = n67Var.d;
            if (!arrayList.isEmpty()) {
                jaa.B(this.currentAccount).t((s67) arrayList.get(0), this, i, i2);
                return;
            }
        }
        jaa.B(this.currentAccount).t(s67Var, this, i, i2);
    }

    public final void ya(boolean z) {
        qm5 qm5Var;
        int i;
        if (getParentActivity() != null && (qm5Var = this.parentLayout) != null && qm5Var.getLastFragment() == this && !this.V4.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            zv1 zv1Var = new zv1(bundle);
            zv1Var.V4 = new ArrayList(this.V4);
            zv1Var.X4 = new HashMap(this.X4);
            int size = this.V4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.V4.get(i2);
                s67 s67Var = (s67) this.X4.get(num);
                s67 s67Var2 = (s67) this.G6[0].get(num.intValue());
                if (s67Var == null) {
                    s67Var = s67Var2;
                } else if (s67Var2 != null) {
                    s67Var.z0 = s67Var2.z0;
                    s67Var.y0 = s67Var2.y0;
                }
                if (s67Var != null) {
                    zv1Var.X4.put(num, s67Var);
                    zv1Var.id();
                }
            }
            zv1Var.d5 = this.d5;
            if (this.x4) {
                i = this.V4.size();
            } else {
                i = this.e5;
            }
            zv1Var.e5 = i;
            zv1Var.g5 = this.g5;
            zv1Var.s8 = this.s8;
            zv1Var.r8 = this.r8;
            zv1Var.o9 = new qt1(this, zv1Var);
            if (z) {
                presentFragmentAsPreview(zv1Var);
                p5();
                return;
            }
            presentFragment(zv1Var, false);
        }
    }

    public final void yb(TLRPC.Document document) {
        String V;
        if (document == null || (V = s67.V(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = V.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        haa b = haa.b(V, this.l6, this.F5, this.m4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = X6();
        jaa.B(this.currentAccount).q0(b);
        E4();
    }

    public final void yc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.Nb == null) {
            gt1 gt1Var = new gt1(this, this, getParentActivity(), this.currentAccount, this.Ca);
            this.Nb = gt1Var;
            gt1Var.setPadding(hm.L(4.0f), hm.L(24.0f), hm.L(4.0f), hm.L(0.0f));
            this.Nb.setDelegate(new ht1(this));
            this.Nb.setTop(true);
            int i2 = 0;
            this.Nb.setClipChildren(false);
            this.Nb.setClipToPadding(false);
            this.Nb.setVisibility(0);
            gt1 gt1Var2 = this.Nb;
            if (gt1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745568;
            } else {
                i = 2131745567;
            }
            gt1Var2.setHint(nd6.M0(i, null));
            this.m1.addView(this.Nb, dve.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.Nb.m(null, null, true);
            this.Nb.setTranslationY(-hm.L(12.0f));
            this.Nb.setScaleY(0.4f);
            this.Nb.setScaleX(0.4f);
            this.Nb.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(r53.h).start();
            ud();
            gt1 gt1Var3 = this.Nb;
            float f = this.U9;
            zs1 zs1Var = this.D1;
            if (zs1Var != null) {
                i2 = zs1Var.getCurrentHeight();
            }
            gt1Var3.setTranslationY(f + i2);
        }
    }

    public final void yd() {
        zd(false);
    }

    public final void z4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.z4():void");
    }

    public final void z5() {
        float d;
        boolean z;
        if (this.A0 != null) {
            if (this.nb && this.Ba == null) {
                d = hm.n;
            } else {
                d = this.w.d() + u7(i4c.c) + hm.L(16.0f) + this.Za + this.rd;
            }
            int i = (int) this.Q9;
            m4c m4cVar = this.g2;
            if (m4cVar != null) {
                m4cVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            tp9 tp9Var = this.z0;
            if (!this.A0.W1 && this.xb == 0) {
                z = true;
            } else {
                z = false;
            }
            wr1 wr1Var = (wr1) tp9Var.b;
            int i2 = (int) d;
            int paddingTop = wr1Var.getPaddingTop();
            int paddingBottom = wr1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = wr1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = wr1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        hm.J(wr1Var, new ze(tp9Var, i3, (byte) 26));
                    }
                }
                wr1Var.setPadding(wr1Var.getPaddingLeft(), i, wr1Var.getPaddingRight(), i2);
            }
            r02 r02Var = this.c4;
            if (r02Var != null) {
                RectF rectF = r02Var.b;
                rectF.set(u7(i4c.b), i - this.I, 0.0f, d - this.Za);
                r02Var.c.set(rectF.left, rectF.top, r02Var.getMeasuredWidth() - rectF.right, r02Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void z6(Runnable runnable) {
        op7.f(this.currentAccount).d(runnable);
    }

    public final void z7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.z7():void");
    }

    public final void z8() {
        if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 5) {
            if (!this.Tc) {
                this.Tc = true;
                ye7 messagesController = getMessagesController();
                long j = this.l6;
                pm1 pm1Var = new pm1(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_messages_reportNotSpam tL_messages_reportNotSpam = new TLRPC.TL_messages_reportNotSpam();
                TLRPC.InputPeer k1 = messagesController.k1(j);
                tL_messages_reportNotSpam.peer = k1;
                if (k1 instanceof TLRPC.TL_inputPeerEmpty) {
                    pm1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tL_messages_reportNotSpam, new ta7(messagesController, j, pm1Var, (byte) 9));
                    return;
                }
            }
            return;
        }
        int i = 0;
        if (this.b2) {
            getMessagesController().b(0, 0, this.l6);
            i6();
            this.N3.j(23, this.l6, null);
            SharedPreferences.Editor edit = ye7.t1(this.currentAccount).X3.edit();
            edit.putBoolean("dialog_bar_archived" + this.l6, false);
            edit.putBoolean("dialog_bar_block" + this.l6, false);
            edit.putBoolean("dialog_bar_report" + this.l6, false);
            edit.commit();
            Ad(false);
            nr7 notificationsController = getNotificationsController();
            long j2 = this.l6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = nr7.p(j2, c, false);
            SharedPreferences.Editor remove = edit2.remove("notify2_" + p);
            remove.remove("custom_" + p);
            notificationsController.getMessagesStorage().G1(j2, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) notificationsController.getMessagesController().R.f(j2);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
            edit2.commit();
            notificationsController.getNotificationsController().c0(j2, c, true);
        } else if (this.a2.getTag() != null && ((Integer) this.a2.getTag()).intValue() == 4) {
            TLRPC.ChatFull chatFull = this.r8;
            if (chatFull != null && chatFull.participants != null) {
                zj6 zj6Var = new zj6();
                while (true) {
                    int size = this.r8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.r8;
                    if (i < size) {
                        zj6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        gv5 gv5Var = new gv5(getParentActivity(), this.currentAccount, zj6Var, this.r8.id, this, this.Ca);
                        gv5Var.f2 = new em1(this, (byte) 23);
                        gv5Var.show();
                        return;
                    }
                }
            }
        } else if (this.a2.getTag() != null) {
            Sb(1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.f.id);
            bundle.putBoolean("addContact", true);
            hv2 hv2Var = new hv2(bundle);
            hv2Var.P = new em1(this, (byte) 24);
            presentFragment(hv2Var);
        }
    }

    public final void z9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, p pVar) {
        try {
            zj6 zj6Var = new zj6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new s67(this.currentAccount, tL_message, false, false));
            zj6Var.k(fh3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().P1().k.c(zj6Var, new vj1(zj6Var, pVar, (byte) 17), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void za(long j) {
        int i;
        boolean z;
        fw9 fw9Var;
        if (j != f7()) {
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            kb();
            this.x5 = null;
            this.M7 = 0;
            this.F7 = -1;
            this.C7 = false;
            this.D7 = true;
            this.z6.clear();
            if (j != 0) {
                i = 3;
            } else {
                i = 0;
            }
            this.g4 = i;
            this.s4 = j;
            if (i == 3) {
                gw9 G1 = getMessagesController().G1();
                long c = c();
                ArrayList arrayList = G1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        fw9Var = (fw9) arrayList.get(i2);
                        if (fw9Var.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        fw9Var = null;
                        break;
                    }
                }
                if (fw9Var != null && !fw9Var.i) {
                    G1.f(c, null);
                }
            }
            N6();
            xd(true);
            qr1 qr1Var = this.p1;
            if (qr1Var != null) {
                qr1Var.n(true);
                this.p1.b();
            }
            o3c o3cVar = this.n0;
            if (o3cVar != null) {
                o3cVar.setCurrentTopic(j);
                o3c o3cVar2 = this.n0;
                if (this.j0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                o3cVar2.setMenuAvailable(z);
            }
            Ad(true);
            Qc(true);
            F7(true);
            E7(true);
            ns1 ns1Var = this.a0;
            if (ns1Var != null) {
                ns1Var.N0(false);
                this.a0.C2(true);
            }
            H4(true, true);
            qv1 qv1Var = this.md;
            if (qv1Var != null && this.actionBar.o0) {
                qv1Var.k(null);
            }
        }
    }

    public final void zb(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        fs1 fs1Var = this.X1;
        if (fs1Var == null) {
            return;
        }
        TLRPC.User user = fs1Var.getAdapter().x0;
        if (user != null) {
            j2 = user.id;
        } else {
            j2 = 0;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("id", botInlineResult.id);
        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
        hashMap.put("bot", String.valueOf(j2));
        TLRPC.User user2 = this.X1.getAdapter().x0;
        if (user2 == null) {
            str = "";
        } else {
            str = user2.username;
        }
        hashMap.put("bot_name", str);
        k5 accountInstance = getAccountInstance();
        long j3 = this.l6;
        s67 s67Var = this.F5;
        s67 s67Var2 = this.m4;
        jaa.R(i, j3, j, k7(), accountInstance, this.D5, s67Var, s67Var2, X6(), hashMap, botInlineResult, null, this, z);
        this.a0.setFieldText("");
        E7(false);
        getMediaDataController().w0(j2, false);
    }

    public final void zc(s67 s67Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().F2(s67.B0(s67Var.k))) {
            TLRPC.Message message = s67Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = s67Var.B2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = s67Var.v;
                    if (s67Var.B2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = s67Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && rha.I <= 2 && !this.G9 && this.H9 <= this.a0.getTop() - hm.L(60.0f)) {
                    this.G9 = true;
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    int i = rha.I + 1;
                    rha.I = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.F9 == null) {
                        st1 st1Var = new st1(this, this.Ca, getParentActivity());
                        this.F9 = st1Var;
                        this.m1.addView(st1Var, dve.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.F9.c();
                }
            }
        }
    }

    public final void zd(boolean z) {
        Drawable mutate;
        Drawable drawable;
        p7 p7Var;
        if (this.p1 != null) {
            int i = this.g4;
            if (i == 0 || i == 8) {
                boolean q2 = getMessagesController().q2(this.l6, c(), null);
                if (z) {
                    q2 = !q2;
                }
                this.R0 = null;
                if (!de2.e0(this.currentAccount, this.e) && !de2.f0(this.currentAccount, this.f)) {
                    if (!nec.B(this.f) && ((!k8() || this.x4) && q2)) {
                        mutate = getThemedDrawable("drawableMuteIcon");
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231947).mutate();
                    int i2 = brb.H6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.R0 = mutate;
                    this.O0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.p1.c(fh3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !nec.D(user)) {
                            drawable = this.p1.c(fh3.c(this.f));
                        } else {
                            drawable = null;
                        }
                    }
                }
                this.p1.j(drawable, mutate);
                if (!z && (p7Var = this.t1) != null) {
                    byte b = p7Var.m;
                    if (q2) {
                        if (b != 8) {
                            p7Var.m = (byte) 8;
                            View view = p7Var.j;
                            if (view instanceof a8) {
                                ((a8) view).getRightIcon().setVisibility(p7Var.m);
                            }
                        }
                        this.t1.d(nd6.M0(2131743472, null));
                        this.t1.b(2131232262);
                    } else {
                        if (b != 0) {
                            p7Var.m = (byte) 0;
                            View view2 = p7Var.j;
                            if (view2 instanceof a8) {
                                ((a8) view2).getRightIcon().setVisibility(p7Var.m);
                            }
                        }
                        boolean r2 = getMessagesController().r2(this.l6, c());
                        p7 p7Var2 = this.t1;
                        if (r2) {
                            p7Var2.d(nd6.M0(2131748036, null));
                            this.t1.b(2131232418);
                        } else {
                            p7Var2.d(nd6.M0(2131748036, null));
                            this.t1.b(2131232372);
                        }
                    }
                }
                ud2 ud2Var = this.x1;
                if (ud2Var != null) {
                    ud2Var.e(this.l6, c(), null);
                }
            }
        }
    }

    @Override
    public final void S() {
    }

    public void la(boolean z) {
    }
}
