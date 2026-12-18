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
import org.telegram.ui.Components.s;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
import org.telegram.ui.p;
public class zw1 extends e implements r18, vo3, ro6, z52, t12, us4, n26, df4 {
    public static int Td = 22;
    public static float Ud = 1.4f;
    public static int Vd = 10;
    public static Pattern Wd;
    public static Pattern Xd;
    public static Pattern Yd;
    public static final int[] Zd = {v18.x, v18.y, v18.z, v18.A, v18.b0, v18.E0, v18.v0, v18.Y0, v18.g1, v18.V1, v18.F, v18.s, v18.W, v18.G0, v18.H0, v18.E4, v18.j3, v18.u4, v18.K};
    public static boolean ae = false;
    public static final Rect be = new Rect();
    public ClippingImageView A0;
    public uf2 A1;
    public pr5 A2;
    public float A3;
    public boolean A4;
    public yg7 A5;
    public int A6;
    public boolean A7;
    public String A8;
    public ov1 A9;
    public float Aa;
    public boolean Ab;
    public int Ac;
    public jw1 Ad;
    public r5c B0;
    public e22 B1;
    public boolean B2;
    public boolean B3;
    public boolean B4;
    public ij7 B5;
    public int B6;
    public byte B7;
    public long B8;
    public View B9;
    public AnimatorSet Ba;
    public boolean Bb;
    public int Bc;
    public ddb Bd;
    public y2a C0;
    public boolean C1;
    public pr5 C2;
    public boolean C3;
    public boolean C4;
    public ug7 C5;
    public final ArrayList C6;
    public boolean C7;
    public String C8;
    public boolean C9;
    public final gr1 Ca;
    public boolean Cb;
    public int Cc;
    public boolean Cd;
    public xs1 D0;
    public int D1;
    public pr5 D2;
    public boolean D3;
    public int D4;
    public pg7 D5;
    public boolean D6;
    public boolean D7;
    public boolean D8;
    public boolean D9;
    public jh9 Da;
    public String Db;
    public CharacterStyle Dc;
    public boolean Dd;
    public zs1 E0;
    public int E1;
    public pr5 E2;
    public boolean E3;
    public int E4;
    public pg7 E5;
    public int E6;
    public int E7;
    public boolean E8;
    public boolean E9;
    public gh2 Ea;
    public String Eb;
    public String Ec;
    public float Ed;
    public at1 F0;
    public w41 F1;
    public pr5 F2;
    public boolean F3;
    public int F4;
    public ug7 F5;
    public int F6;
    public boolean F7;
    public String F8;
    public float F9;
    public zea Fa;
    public boolean Fb;
    public k21 Fc;
    public float Fd;
    public iv1 G0;
    public zt1 G1;
    public pr5 G2;
    public TLRPC.User G3;
    public xn1 G4;
    public ow1 G5;
    public int G6;
    public boolean G7;
    public String G8;
    public float G9;
    public boolean Ga;
    public final ko1 Gb;
    public boolean Gc;
    public final fo0 Gd;
    public ms1 H;
    public tt1 H0;
    public lt1 H1;
    public bf2 H2;
    public TLRPC.Chat H3;
    public final SparseArray H4;
    public boolean H5;
    public boolean H6;
    public boolean H7;
    public ug7 H8;
    public VelocityTracker H9;
    public yh2 Ha;
    public ug7 Hb;
    public d00 Hc;
    public final fo0 Hd;
    public final oo9 I;
    public boolean I0;
    public jt1 I1;
    public int I2;
    public vk9 I3;
    public final ArrayList I4;
    public ug7 I5;
    public final ArrayList I6;
    public int I7;
    public ug7 I8;
    public boolean I9;
    public xw1 Ia;
    public boolean Ib;
    public boolean Ic;
    public final fo0 Id;
    public final oo9 J;
    public mi6 J0;
    public byte J1;
    public int J2;
    public boolean J3;
    public int J4;
    public int J5;
    public final SparseArray[] J6;
    public int J7;
    public int J8;
    public boolean J9;
    public zw1 Ja;
    public boolean Jb;
    public boolean Jc;
    public final fo0 Jd;
    public final jw3 K;
    public TextView K0;
    public boolean K1;
    public pr5 K2;
    public boolean K3;
    public boolean K4;
    public ug7 K5;
    public final SparseArray K6;
    public boolean K7;
    public boolean K8;
    public ru1 K9;
    public xw1 Ka;
    public int Kb;
    public final RectF Kc;
    public final fo0 Kd;
    public final int L;
    public bz0 L0;
    public aq5 L1;
    public pr5 L2;
    public String L3;
    public boolean L4;
    public boolean L5;
    public final SparseArray L6;
    public ko1 L7;
    public boolean L8;
    public boolean L9;
    public y12 La;
    public int Lb;
    public ee Lc;
    public final fo0 Ld;
    public final ca5 M;
    public RadialProgressView M0;
    public ee M1;
    public pr5 M2;
    public String M3;
    public int M4;
    public boolean M5;
    public final HashMap M6;
    public String M7;
    public String M8;
    public float M9;
    public final lf2 Ma;
    public int Mb;
    public long Mc;
    public final fo0 Md;
    public final ca5 N;
    public int N0;
    public pr5 N1;
    public v7d N2;
    public int N3;
    public final ArrayList N4;
    public boolean N5;
    public final SparseArray N6;
    public boolean N7;
    public rt1 N8;
    public ht1 N9;
    public TLRPC.TL_channels_sendAsPeers Na;
    public boolean Nb;
    public final ko1 Nc;
    public final i6g Nd;
    public jn0 O;
    public int O0;
    public pr5 O1;
    public View O2;
    public int O3;
    public final HashMap O4;
    public boolean O5;
    public final cu6 O6;
    public boolean O7;
    public bf2 O8;
    public bf2 O9;
    public TL_account.resolvedBusinessChatLinks Oa;
    public q01 Ob;
    public int Oc;
    public final Rect Od;
    public jn0 P;
    public int P0;
    public pr5 P1;
    public lu1 P2;
    public int P3;
    public ug7 P4;
    public int P5;
    public final ArrayList P6;
    public int P7;
    public iy P8;
    public jr4 P9;
    public boolean Pa;
    public th4 Pb;
    public boolean Pc;
    public final List Pd;
    public final da5 Q;
    public int Q0;
    public pr5 Q1;
    public ea1 Q2;
    public UndoView Q3;
    public int Q4;
    public boolean Q5;
    public final SparseArray Q6;
    public int Q7;
    public a5a Q8;
    public boolean Q9;
    public boolean Qa;
    public zpa Qb;
    public Pattern Qc;
    public boolean Qd;
    public jn0 R;
    public int R0;
    public pr5 R1;
    public ut8 R2;
    public ku1 R3;
    public int R4;
    public TLRPC.PhotoSize R5;
    public final cu6 R6;
    public int R7;
    public TextureView R8;
    public boolean R9;
    public float Ra;
    public boolean Rb;
    public ug7 Rc;
    public lw8 Rd;
    public ee S;
    public Drawable S0;
    public pr5 S1;
    public boolean S2;
    public w41 S3;
    public final ArrayList S4;
    public TLRPC.PhotoSize S5;
    public final cu6 S6;
    public int S7;
    public boolean S8;
    public ValueAnimator S9;
    public final zt0 Sa;
    public int Sb;
    public ao1 Sc;
    public final Rect Sd;
    public boolean T;
    public Drawable T0;
    public xu1 T1;
    public final xf0[] T2;
    public boolean T3;
    public ko1 T4;
    public TLObject T5;
    public final int[] T6;
    public int T7;
    private Path T8;
    public ValueAnimator T9;
    public final du1 Ta;
    public int Tb;
    public ArrayList Tc;
    public FrameLayout U;
    public Drawable U0;
    public float U1;
    public final yw1[] U2;
    public int U3;
    public boolean U4;
    public int U5;
    public final int[] U6;
    public int U7;
    public final ko1 U8;
    public boolean U9;
    public int Ua;
    public boolean Ub;
    public final yk2 Uc;
    public dt1 V;
    public boolean V0;
    public TL_stories.TL_premium_boostsStatus V1;
    public final t3b[] V2;
    public boolean V3;
    public boolean V4;
    public boolean V5;
    public final int[] V6;
    public int V7;
    public final x95 V8;
    public float V9;
    public int Va;
    public boolean Vb;
    public final jx1 Vc;
    public rt1 W;
    public int W0;
    public cj1 W1;
    public final nw1[] W2;
    public w84 W3;
    public boolean W4;
    public boolean W5;
    public final int[] W6;
    public boolean W7;
    public jn0 W8;
    public float W9;
    public ko1 Wa;
    public cu6 Wb;
    public boolean Wc;
    public dd2 X;
    public final Set X0;
    public boolean X1;
    public NumberTextView X2;
    public boolean X3;
    public byte X4;
    public TLRPC.PhotoSize X5;
    public final boolean[] X6;
    public int X7;
    public Bitmap X8;
    public int X9;
    public boolean Xa;
    public cu6 Xb;
    public boolean Xc;
    public View Y;
    public final Set Y0;
    public d00 Y1;
    public int Y2;
    public ug7 Y3;
    public ArrayList Y4;
    public TLRPC.PhotoSize Y5;
    public final boolean[] Y6;
    public boolean Y7;
    public BitmapShader Y8;
    public int Y9;
    public boolean Ya;
    public boolean Yb;
    public boolean Yc;
    public FrameLayout Z;
    public AnimatorSet Z0;
    public ImageView Z1;
    public final AnimatorSet[] Z2;
    public boolean Z3;
    public int Z4;
    public TLObject Z5;
    public final boolean[] Z6;
    public int Z7;
    public Paint Z8;
    public float Z9;
    public long Za;
    public boolean Zb;
    public long Zc;
    public int a;
    public FrameLayout a0;
    public boolean a1;
    public gt1 a2;
    public boolean a3;
    public ug7 a4;
    public HashMap a5;
    public int a6;
    public boolean a7;
    public boolean a8;
    public Matrix a9;
    public float aa;
    public int ab;
    public Paint ac;
    public boolean ad;
    public boolean b;
    public final kgd b0;
    public pr5 b1;
    public f61 b2;
    public ImageView b3;
    public ug7 b4;
    public final SparseArray b5;
    public TLRPC.WebPage b6;
    public boolean b7;
    public boolean b8;
    public Paint b9;
    public boolean ba;
    public int bb;
    public long bc;
    public boolean bd;
    public boolean c;
    public s12 c0;
    public pr5 c1;
    public m7 c2;
    public RadialProgressView c3;
    public ld c4;
    public int c5;
    public ArrayList c6;
    public boolean c7;
    public boolean c8;
    public final Paint c9;
    public boolean ca;
    public wt1 cb;
    public fu1 cc;
    public boolean cd;
    public boolean d;
    public ot1 d0;
    public pr5 d1;
    public TextView d2;
    public ImageView d3;
    public ev d4;
    public final int[] d5;
    public String d6;
    public boolean d7;
    public int d8;
    public float d9;
    public int da;
    public yt1 db;
    public boolean dc;
    public boolean dd;
    public TLRPC.Chat e;
    public pt1 e0;
    public f22 e1;
    public boolean e2;
    public AnimatorSet e3;
    public ip7 e4;
    public int e5;
    public a15 e6;
    public int e7;
    public boolean e8;
    public boolean e9;
    public long ea;
    public boolean eb;
    public boolean ec;
    public boolean ed;
    public TLRPC.User f;
    public ld f0;
    public boolean f1;
    public TextView f2;
    public FrameLayout f3;
    public b22 f4;
    public boolean f5;
    public TLRPC.ChatInvite f6;
    public int f7;
    public ug7 f8;
    public View f9;
    public float fa;
    public float fb;
    public boolean fc;
    public TextView fd;
    public int g0;
    public st1 g1;
    public TextView g2;
    public gr1 g3;
    public int g4;
    public int g5;
    public jp1 g6;
    public long g7;
    public ug7 g8;
    public float g9;
    public float ga;
    public int gb;
    public ArrayList gc;
    public boolean gd;
    public TLRPC.EncryptedChat h;
    public r7 h0;
    public ax1 h1;
    public au1 h2;
    public TextView h3;
    public TL_account.TL_businessChatLink h4;
    public int h5;
    public final LongSparseIntArray h6;
    public boolean h7;
    public int h8;
    public float h9;
    public TLRPC.Document ha;
    public int hb;
    public ValueAnimator hc;
    public boolean hd;
    public ou2 i0;
    public FrameLayout i1;
    public TextView i2;
    public TextView i3;
    public String i4;
    public boolean i5;
    public boolean i6;
    public long i7;
    public boolean i8;
    public Integer i9;
    public boolean ia;
    public p97 ib;
    public boolean ic;
    public iz id;
    public r6 j0;
    public LinearLayout j1;
    public ekc j2;
    public rt1 j3;
    public int j4;
    public boolean j5;
    public boolean j6;
    public final ArrayList j7;
    public boolean j8;
    public int j9;
    public boolean ja;
    public ValueAnimator jb;
    public Boolean jc;
    public int jd;
    public r7 k0;
    public cd2 k1;
    public x51 k2;
    public ImageView k3;
    public int k4;
    public AnimatorSet k5;
    public long k6;
    public final Paint k7;
    public long k8;
    public boolean k9;
    public long ka;
    public float kb;
    public boolean kc;
    public TLRPC.DraftMessage kd;
    public r7 l0;
    public hn1 l1;
    public mi6 l2;
    public ImageView l3;
    public boolean l4;
    public final SparseIntArray l5;
    public boolean l6;
    public final Paint l7;
    public String l8;
    public AnimatorSet l9;
    public int la;
    public ju1 lb;
    public final int[] lc;
    public boolean ld;
    public t7 m0;
    public dh9 m1;
    public ImageView m2;
    public ko m3;
    public String m4;
    public final SparseIntArray m5;
    public boolean m6;
    public final ColorMatrix m7;
    public Integer m8;
    public o8 m9;
    public int ma;
    public final su1 mb;
    public bf2 mc;
    public ValueAnimator md;
    public boolean n;
    public t7 n0;
    public s61 n1;
    public mq0 n2;
    public ko n3;
    public byte[] n4;
    public boolean n5;
    public boolean n6;
    public final rf7 n7;
    public byte[] n8;
    public boolean n9;
    public int na;
    public final yu1 nb;
    public bf2 nc;
    public as1 nd;
    public t7 o0;
    public s3d o1;
    public TextView o2;
    public ko o3;
    public String o4;
    public boolean o5;
    public long o6;
    public final sf7 o7;
    public int o8;
    public int o9;
    public int oa;
    public ArrayList ob;
    public int oc;
    public boolean od;
    public t7 p0;
    public nv1 p1;
    public it1 p2;
    public ft1 p3;
    public ug7 p4;
    public boolean p5;
    public Long p6;
    public long p7;
    public int p8;
    public int p9;
    public boolean pa;
    public final pr1 pb;
    public boolean pc;
    public int pd;
    public fjc q0;
    public fb2 q1;
    public FrameLayout q2;
    public et1 q3;
    public ug7 q4;
    public boolean q5;
    public int q6;
    public int q7;
    public d00 q8;
    public c8[] q9;
    public boolean qa;
    public final vr1 qb;
    public int qc;
    public int qd;
    public long r;
    public r7 r0;
    public final ArrayList r1;
    public it1 r2;
    public hn1 r3;
    public boolean r4;
    public boolean r5;
    public final SparseArray[] r6;
    public int r7;
    public String r8;
    public c8 r9;
    public boolean ra;
    public final ls1 rb;
    public HashMap rc;
    public int rd;
    public final HashMap s;
    public t7 s0;
    public ss1 s1;
    public FrameLayout s2;
    public short s3;
    public ArrayList s4;
    public boolean s5;
    public final SparseArray[] s6;
    public final Matrix s7;
    public bg2 s8;
    public final mt1 s9;
    public uf7 sa;
    public final kw1 sb;
    public ko1 sc;
    public int sd;
    public r6 t0;
    public ko t1;
    public TextView t2;
    public s t3;
    public ug7 t4;
    public long t5;
    public final SparseArray[] t6;
    public LinearGradient t7;
    public boolean t8;
    public jv1 t9;
    public float ta;
    public final ko1 tb;
    public byte tc;
    public int td;
    public boolean u0;
    public wp1 u1;
    public js4 u2;
    public View u3;
    public TLRPC.TL_forumTopic u4;
    public boolean u5;
    public boolean u6;
    public int u7;
    public boolean u8;
    public ut1 u9;
    public float ua;
    public final ko1 ub;
    public ee uc;
    public boolean ud;
    public RadialProgressView v0;
    public gxb v1;
    public rkb v2;
    public boolean v3;
    public long v4;
    public boolean v5;
    public int v6;
    public int v7;
    public TLRPC.ChatFull v8;
    public int v9;
    public jg2 va;
    public boolean vb;
    public int vc;
    public long vd;
    public final ez w;
    public r7 w0;
    public r7 w1;
    public pr5 w2;
    public boolean w3;
    public int w4;
    public boolean w5;
    public int w6;
    public final Paint w7;
    public TLRPC.UserFull w8;
    public int w9;
    public Animator wa;
    public boolean wb;
    public int wc;
    public TLRPC.TL_messages_discussionMessage wd;
    public ms1 x;
    public r7 x0;
    public r7 x1;
    public pr5 x2;
    public boolean x3;
    public TLRPC.Chat x4;
    public ug7 x5;
    public int x6;
    public final Matrix x7;
    public t89 x8;
    public int x9;
    public boolean xa;
    public long xb;
    public boolean xc;
    public TLRPC.messages_Messages xd;
    public ms1 y;
    public r7 y0;
    public r7 y1;
    public pr5 y2;
    public AnimatorSet y3;
    public boolean y4;
    public ug7 y5;
    public int y6;
    public LinearGradient y7;
    public k89 y8;
    public boolean y9;
    public boolean ya;
    public k10 yb;
    public boolean yc;
    public boolean yd;
    public r7 z0;
    public r7 z1;
    public boolean z2;
    public ValueAnimator z3;
    public boolean z4;
    public pg7 z5;
    public int z6;
    public boolean z7;
    public final cu6 z8;
    public boolean z9;
    public zw1 za;
    public w41 zb;
    public boolean zc;
    public qw1 zd;

    public zw1(Bundle bundle) {
        super(bundle);
        jn0 jn0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new ez(this, new ko1(this, (byte) 4), (byte) 1);
        oo9 oo9Var = new oo9(0, false);
        this.I = oo9Var;
        oo9 oo9Var2 = new oo9(0, false);
        this.J = oo9Var2;
        this.b0 = new kgd();
        this.N0 = j6c.Bi;
        this.W0 = -1;
        this.X0 = Collections.newSetFromMap(new WeakHashMap());
        this.Y0 = Collections.newSetFromMap(new WeakHashMap());
        this.r1 = new ArrayList();
        this.T2 = new xf0[2];
        this.U2 = new yw1[2];
        this.V2 = new t3b[2];
        this.W2 = new nw1[2];
        this.Z2 = new AnimatorSet[2];
        this.a3 = false;
        this.s3 = (short) 500;
        this.h4 = null;
        this.k4 = -1;
        this.r4 = true;
        this.H4 = new SparseArray();
        this.I4 = new ArrayList();
        this.N4 = new ArrayList();
        this.O4 = new HashMap();
        this.Q4 = -1;
        this.R4 = 0;
        this.S4 = new ArrayList(10);
        this.Y4 = new ArrayList();
        this.a5 = new HashMap();
        this.b5 = new SparseArray();
        this.d5 = new int[1];
        this.l5 = new SparseIntArray();
        this.m5 = new SparseIntArray();
        this.u5 = true;
        this.w5 = true;
        this.L5 = true;
        this.O5 = true;
        this.h6 = new LongSparseIntArray();
        this.q6 = 1;
        this.r6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.s6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.t6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.C6 = new ArrayList();
        this.D6 = true;
        this.F6 = Integer.MIN_VALUE;
        this.I6 = new ArrayList();
        this.J6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.K6 = new SparseArray();
        this.L6 = new SparseArray();
        this.M6 = new HashMap();
        this.N6 = new SparseArray();
        this.O6 = new cu6();
        this.P6 = new ArrayList();
        this.Q6 = new SparseArray();
        this.R6 = new cu6();
        this.S6 = new cu6();
        this.T6 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.U6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.V6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.W6 = new int[2];
        this.X6 = new boolean[2];
        this.Y6 = new boolean[2];
        this.Z6 = new boolean[]{true, true};
        this.b7 = true;
        this.c7 = true;
        this.f7 = 0;
        this.j7 = new ArrayList();
        this.k7 = new Paint(1);
        this.l7 = new Paint(1);
        this.m7 = new ColorMatrix();
        this.n7 = new rf7();
        this.o7 = new sf7(0, false, false, new ae(this, (byte) 2));
        this.s7 = new Matrix();
        Paint paint = new Paint(1);
        this.w7 = paint;
        this.x7 = new Matrix();
        this.I7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(1.0f));
        this.T7 = Integer.MAX_VALUE;
        this.U7 = -1;
        this.c8 = true;
        this.h8 = Integer.MAX_VALUE;
        this.o8 = -1;
        this.p8 = -10000;
        this.z8 = new cu6();
        this.U8 = new ko1(this, (byte) 5);
        x95 x95Var = new x95();
        this.V8 = x95Var;
        this.W8 = new jn0(x95Var, x95Var, x95Var);
        this.c9 = new Paint(1);
        this.d9 = 0.0f;
        this.g9 = 1.0f;
        this.h9 = 0.0f;
        this.n9 = true;
        this.s9 = new mt1(this);
        this.Q9 = true;
        this.Ca = new gr1(this, (byte) 1);
        this.Ma = new lf2(this);
        this.Sa = new zt0(this, (byte) 2);
        this.Ta = new du1(this);
        this.Va = -1;
        this.mb = new su1(this);
        this.nb = new yu1(this);
        this.pb = new pr1(this);
        this.qb = new vr1(this);
        this.rb = new ls1(this);
        this.sb = new kw1(this);
        this.tb = new ko1(this, (byte) 12);
        this.ub = new ko1(this, (byte) 16);
        this.Gb = new ko1(this, (byte) 17);
        this.Lb = Integer.MIN_VALUE;
        this.lc = new int[2];
        this.Kc = new RectF();
        this.Nc = new ko1(this, (byte) 18);
        this.Uc = new yk2((byte) 10);
        this.Vc = new Object();
        this.od = false;
        i83 i83Var = i83.h;
        this.Gd = new fo0(0, this, i83Var, 320L, false);
        this.Hd = new fo0(1, this, i83.g, 420L, false);
        this.Id = new fo0(2, this, i83Var, 520L, false);
        this.Jd = new fo0(3, this, i83Var, 320L, false);
        this.Kd = new fo0(4, this, i83Var, 320L, false);
        this.Ld = new fo0(5, this, i83Var, 320L, false);
        this.Md = new fo0(6, this, i83Var, 320L, false);
        ko1 ko1Var = new ko1(this, (byte) 22);
        ?? obj = new Object();
        obj.b = new float[32];
        obj.a = 1;
        obj.d = new wq9(obj, wo.a, 240L);
        obj.c = ko1Var;
        this.Nd = obj;
        Rect rect = new Rect();
        this.Od = rect;
        this.Pd = Collections.singletonList(rect);
        this.Sd = new Rect();
        ?? obj2 = new Object();
        this.Q = obj2;
        if (Build.VERSION.SDK_INT >= 31 && hwa.f()) {
            jw3 jw3Var = new jw3(false);
            this.K = jw3Var;
            this.L = Math.max(0, cm.M(48.0f) - Math.min(cm.n, cm.m));
            ca5 ca5Var = new ca5(obj2);
            this.N = ca5Var;
            ca5Var.d = jw3Var;
            ca5Var.e = -3;
            ca5Var.f = obj2;
            jn0 jn0Var2 = new jn0(ca5Var, ca5Var, ca5Var);
            this.P = jn0Var2;
            jn0Var2.k = true;
            if (fk6.e(262144)) {
                ca5 ca5Var2 = new ca5(obj2);
                this.M = ca5Var2;
                ca5Var2.d = jw3Var;
                ca5Var2.e = -2;
                ca5Var2.f = obj2;
                jn0Var = new jn0(ca5Var2, ca5Var2, ca5Var2);
                this.O = jn0Var;
                jn0Var.k = true;
            } else {
                this.M = null;
                jn0Var = this.P;
                this.O = jn0Var;
            }
        } else {
            this.K = null;
            this.L = 0;
            this.M = null;
            this.N = null;
            jn0Var = new jn0(obj2, obj2, obj2);
            this.O = jn0Var;
            this.P = new jn0(obj2, obj2, obj2);
        }
        jn0 jn0Var3 = new jn0(obj2, obj2, obj2);
        this.R = jn0Var3;
        jn0Var3.g = oo9Var;
        jn0Var.g = oo9Var;
        this.P.g = oo9Var;
        this.W8.g = new oo9(0, false);
        this.R.f = oo9Var2;
        this.O.f = oo9Var2;
        this.P.f = oo9Var2;
        this.W8.f = oo9Var2;
    }

    public static void K6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, on6.M0(2131746046, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, on6.M0(2131744786, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131748772, null));
        spannableStringBuilder2.setSpan(new wqc(cm.q1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(on6.M0(2131748025, null));
            spannableStringBuilder3.setSpan(new wqc(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || cm.Y0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(on6.M0(2131743957, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new b5c(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(on6.M0(2131743411, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new b5c(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, on6.M0(2131751703, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, on6.M0(2131750544, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, on6.M0(2131745943, null));
    }

    public static Integer Q6(ArrayList arrayList, int i, int[] iArr) {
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

    public static TLRPC.TL_message U5(TLRPC.Message message) {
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

    public static void Ub(float f, int i, View view) {
        ug7 ug7Var;
        if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            bf2Var.Bb = i;
            if (bf2Var.Ab != f) {
                bf2Var.Ab = f;
                if (!bf2Var.O5.isEmpty() || (bf2Var.k2() && (ug7Var = bf2Var.W5) != null && ug7Var.W5())) {
                    bf2Var.invalidate();
                }
            }
        } else if (view instanceof hn1) {
            ((hn1) view).g0(f, i);
        } else if (view instanceof ge2) {
            ge2 ge2Var = (ge2) view;
            if (ge2Var.e != f) {
                ge2Var.invalidate();
            }
            ge2Var.e = f;
            ge2Var.f = i;
        } else if (view instanceof huc) {
            huc hucVar = (huc) view;
            if (Math.abs(hucVar.R - f) > 0.01f || i != hucVar.S) {
                hucVar.invalidate();
            }
            hucVar.S = i;
            hucVar.R = f;
        } else if (view instanceof nq0) {
            nq0 nq0Var = (nq0) view;
            nq0Var.d = i;
            nq0Var.e = f;
        }
    }

    public static boolean W7(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static ArrayList b6(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            moa moaVar = (moa) arrayList.get(i);
            String str = moaVar.c;
            if (str == null) {
                if (moaVar.a != null) {
                    try {
                        File r0 = cm.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(moaVar.a);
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
                        pj4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair O0 = cm.O0(str2);
                p07 p07Var = new p07(0, str2, ((Integer) O0.first).intValue(), moaVar.o, 0, 0);
                p07Var.m(O0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    p07Var.a = charSequence;
                }
                arrayList2.add(p07Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence c7(ug7 ug7Var, pg7 pg7Var, int[] iArr) {
        if (ug7Var != null) {
            String E1 = ep7.s1(ug7Var.K1).E1(ug7Var.k.restriction_reason);
            if (!TextUtils.isEmpty(E1)) {
                return E1;
            }
            if (ug7Var.Y4() && !nlc.o(ug7Var)) {
                return ug7Var.m2();
            }
            CharSequence charSequence = ug7Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (pg7Var != null) {
                ArrayList arrayList = pg7Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    ug7 ug7Var2 = (ug7) arrayList.get(i);
                    CharSequence charSequence3 = ug7Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = ug7Var2.f1();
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

    public static SpannableStringBuilder e7(long j, ug7 ug7Var, boolean z) {
        TLRPC.Chat M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long a1 = ug7Var.a1();
            int i = ug7Var.K1;
            if (j != a1) {
                int i2 = (a1 > 0L ? 1 : (a1 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(a1));
                    if (X1 != null) {
                        spannableStringBuilder.append((CharSequence) gz2.m(0, X1.first_name, X1.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (M0 = ep7.s1(i).M0(Long.valueOf(-a1))) != null) {
                    spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                }
            }
        }
        String E1 = ep7.s1(ug7Var.K1).E1(ug7Var.k.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            spannableStringBuilder.append((CharSequence) E1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = ug7Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(ug7Var.v);
        return spannableStringBuilder;
    }

    public static FrameLayout f6(Activity activity, f6c f6cVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(cm.M(48.0f));
        frameLayout.setPadding(cm.M(14.0f), cm.M(4.0f), cm.M(14.0f), cm.M(4.0f));
        ac acVar = new ac(activity, (byte) 17);
        int i2 = 3;
        acVar.setMaxLines(3);
        acVar.setGravity(3);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        m7c.X(acVar, j6c.y8, f6cVar);
        acVar.setTextSize(1, i);
        acVar.setMaxWidth(cm.M(170.0f));
        acVar.setText(charSequence);
        if (on6.a0) {
            i2 = 5;
        }
        frameLayout.addView(acVar, zdf.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static zw1 ja(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new zw1(bundle);
    }

    public static zw1 ka(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new zw1(bundle);
    }

    public final void A5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Mc > 1000) {
            z = true;
        }
        ko1 ko1Var = this.Nc;
        cm.r(ko1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        cm.g3(ko1Var, j);
    }

    public final void A6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.A6(java.lang.Object[]):void");
    }

    public final float A7(bf2 bf2Var, float f) {
        int[] iArr = this.lc;
        bf2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.p1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void A8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, kq1 kq1Var) {
        String str3;
        if (this.y5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            rmc.L0(getParentActivity(), this, inputPeer, iArr[0], this.y5.M2, strArr[0], str3, charSequence, z, kq1Var, new jp1(this, (byte) 21)).q0 = false;
            S5(false);
            SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).c4;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Hd(true);
            }
        }
    }

    public final void A9() {
        if (!w5(this.d0.getSendButton())) {
            if (getMediaController().H(this.y5)) {
                getMediaController().l(true, true, false, false);
            }
            TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = new TLRPC.TL_messages_sendScheduledMessages();
            tL_messages_sendScheduledMessages.peer = getMessagesController().j1(this.o6);
            if (this.z5 != null) {
                for (int i = 0; i < this.z5.d.size(); i++) {
                    tL_messages_sendScheduledMessages.id.add(Integer.valueOf(((ug7) this.z5.d.get(i)).f1()));
                }
            } else {
                tL_messages_sendScheduledMessages.id.add(Integer.valueOf(this.y5.f1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_sendScheduledMessages, new lm(this, tL_messages_sendScheduledMessages, (byte) 16));
        }
    }

    public final boolean Aa(bf2 bf2Var, ug7 ug7Var) {
        bf2 bf2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean l1;
        gn l;
        Bitmap m;
        if (bf2Var == null) {
            int childCount = this.D0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.D0.getChildAt(i);
                if (childAt instanceof bf2) {
                    bf2Var2 = (bf2) childAt;
                    if (bf2Var2.getMessageObject().T(ug7Var)) {
                        break;
                    }
                }
            }
        }
        bf2Var2 = bf2Var;
        if (ug7.Q4(ug7Var.k)) {
            Ib(ug7Var, true);
        }
        if (ug7.Q4(ug7Var.k) && !ug7Var.I2(true) && hwa.w0 && ug7Var.B() && !gl3.B(ug7.B0(ug7Var.k)) && !ug7Var.z0 && !ug7Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kj4 fileLoader = getFileLoader();
            TLRPC.Document F0 = ug7Var.F0();
            fileLoader.getClass();
            kj4.N.b(new l43(fileLoader, F0, ug7Var, (byte) 24));
        }
        PhotoViewer.q0().T1(null, this, this.Ka);
        ug7 ug7Var2 = MediaController.x().y0;
        if (bf2Var2 != null && ug7Var2 != null && ug7.Q4(ug7Var2.k)) {
            getFileLoader().e0(ug7Var2.F0(), false);
            if (ug7Var2.T(ug7Var) && (l = bf2Var2.getPhotoImage().l()) != null && this.R8 != null && this.N8.getTag() != null && (m = l.m()) != null) {
                try {
                    Bitmap bitmap = this.R8.getBitmap(m.getWidth(), m.getHeight());
                    new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
            }
            MediaController.x().l(true, true, false, ug7Var2.T(ug7Var));
        }
        if (this.j4 == 1 && (ug7.Q4(ug7Var.k) || ug7Var.D == 1)) {
            PhotoViewer.q0().n4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.P6.size();
            for (int i2 = 0; i2 < size; i2++) {
                ug7 ug7Var3 = (ug7) this.P6.get(i2);
                if (ug7.Q4(ug7Var3.k) || ug7Var3.D == 1) {
                    arrayList.add(0, ug7Var3);
                }
            }
            l1 = PhotoViewer.q0().n1(arrayList, arrayList.indexOf(ug7Var), this.o6, 0L, c(), this.mb);
        } else {
            PhotoViewer q0 = PhotoViewer.q0();
            if (ug7Var.D != 0) {
                j = this.o6;
                j2 = this.g7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            l1 = q0.l1(ug7Var, this, j, j2, j3, this.mb);
            if (!l1 && z) {
                getFileLoader().g(ug7Var.F0());
            }
        }
        K7(false);
        MediaController.x().z0 = null;
        return l1;
    }

    public final void Ab(View view, ug7 ug7Var, hk9 hk9Var, View view2, float f, float f2, vk9 vk9Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        vk9 vk9Var2;
        String str;
        TLRPC.Document e;
        ug7 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        ch0 ch0Var;
        ddb ddbVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!a8() && ug7Var != null) {
            if (getMessagesController().x2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (vk9Var != null && vk9Var.a) {
                S5(true);
                if (view == null) {
                    ch0Var = R6(ug7Var.f1(), true);
                } else {
                    ch0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (ch0Var != null) {
                        try {
                            ch0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = ug7Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -teb.b(ug7Var).a;
                    TLRPC.ChatFull N0 = getMessagesController().N0(j);
                    if (N0 != null && !N0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
                        d51 b0 = d51.b0(this);
                        if (M0 != null) {
                            str2 = M0.title;
                        }
                        b0.Q(2131624237, 36, cm.V2(on6.a0(null, null, 2131744556, str2))).k(true);
                        return;
                    }
                    yeb yebVar = afb.v(this.currentAccount, false).B;
                    if (yebVar != null) {
                        yebVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.o6;
                    if (N0 != null && !N0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    whb whbVar = new whb(parentActivity, i3, j2, this, ug7Var, arrayList, z6, false, 0L, this.Ka);
                    ug7Var.f1();
                    whbVar.O1 = this;
                    whbVar.P1 = ch0Var;
                    whbVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -teb.b(ug7Var).a;
                TLRPC.ChatFull N02 = getMessagesController().N0(j3);
                if (N02 != null && !N02.paid_reactions_available) {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j3));
                    d51 b02 = d51.b0(this);
                    if (M02 != null) {
                        str2 = M02.title;
                    }
                    b02.Q(2131624237, 36, cm.V2(on6.a0(null, null, 2131744556, str2))).k(true);
                    return;
                }
                yeb c0 = afb.v(this.currentAccount, false).c0(ug7Var, this, 1L, true, true, null);
                if (c0 != null && (ch0Var instanceof ch0)) {
                    if (this.Bd == null) {
                        this.Bd = new ddb(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        ddbVar = null;
                    } else {
                        ViewParent parent = this.Bd.getParent();
                        ddb ddbVar2 = this.Bd;
                        if (parent != layoutContainer) {
                            cm.E2(ddbVar2);
                            layoutContainer.addView(this.Bd, zdf.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(ddbVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.Bd.bringToFront();
                        }
                        ddbVar = this.Bd;
                    }
                    ddbVar.setMessageCell((ch0) ch0Var);
                    c0.o = ddbVar;
                    ddbVar.M = false;
                    ddbVar.b(1.0f, null);
                    ch0Var.getLocationInWindow(new int[2]);
                    ddbVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (ch0Var instanceof bf2) {
                        i = ((bf2) ch0Var).c0;
                    } else {
                        i = 0;
                    }
                    ddbVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = ug7Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new m09((e) this, 24, true).show();
            } else {
                if (ug7Var.A2() && vk9Var != null) {
                    for (int i4 = 0; i4 < ug7Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = ug7Var.k.reactions.results.get(i4);
                        if (vk9Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !dg2.V(chat) && !dg2.w(26, this.e)) {
                    xv2.v(null, 2131745189, d51.b0(this), 2131624007, 36);
                    return;
                }
                rk9.b(false);
                int size = ug7Var.y0().size();
                boolean O5 = ug7Var.O5(vk9Var, z2);
                int f1 = ug7Var.f1();
                long d1 = ug7Var.d1();
                cu6 cu6Var = this.S6;
                if (cu6Var.f(d1) != null && (b = ((pg7) cu6Var.f(ug7Var.d1())).b(9)) != null) {
                    f1 = b.f1();
                }
                int i5 = f1;
                if (O5) {
                    ch0 R6 = R6(i5, true);
                    if (!hwa.s1 && R6 != null && vk9Var != null && !getUserConfig().p() && size == 1) {
                        hwa.B(true);
                        long j4 = vk9Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i7).r.get(vk9Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = rm.e(i7, j4);
                        }
                        if (e != null) {
                            w41 q = d51.b0(this).q(e, on6.M0(2131752177, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (hk9Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        rk9.d(this, hk9Var, R6, view2, f, f2, vk9Var, i8, i2);
                    }
                }
                if (O5 && vk9Var != null && (str = vk9Var.f) != null) {
                    cm.j2(on6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(ug7Var.y0());
                noa sendMessagesHelper = getSendMessagesHelper();
                if (O5) {
                    vk9Var2 = vk9Var;
                } else {
                    vk9Var2 = null;
                }
                as1 as1Var = new as1(this, z4, z, i5, O5, hk9Var, f, f2, vk9Var, ug7Var);
                this.nd = as1Var;
                sendMessagesHelper.r0(ug7Var, arrayList2, vk9Var2, z2, z3, this, as1Var);
                if (z || z4) {
                    gd(ug7Var, true);
                    this.nd.run();
                }
                if (!z4) {
                    cm.g3(this.nd, 50L);
                }
            }
        }
    }

    public final void Ac() {
        String str;
        if (this.Lc != null) {
            return;
        }
        if (this.I5 != null) {
            str = getMessagesController().c1(this.I5.U1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = on6.M0(2131743333, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(on6.a0(null, null, 2131743334, str));
        alertDialog$Builder.j(on6.M0(2131751294, null), new jn1(this, (byte) 15));
        alertDialog$Builder.g(on6.M0(2131752564, null), new jn1(this, (byte) 16));
        eeVar.setOnDismissListener(new mn1(this, (byte) 7));
        this.Lc = alertDialog$Builder.o();
    }

    public final void Ad() {
        ot1 ot1Var;
        if (this.W != null) {
            this.K0.setBackground(null);
            this.K0.setOnClickListener(null);
            boolean z = true;
            if (this.j4 == 3 && k7() == 2666000) {
                this.K0.setText(on6.M0(2131753868, null));
                this.W.setVisibility(0);
                this.a2.setVisibility(8);
                this.a2.setTag(null);
                id();
                gxb gxbVar = this.v1;
                if (gxbVar != null) {
                    gxbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !dg2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!dg2.p(chat2) && !dg2.u(chat2) && !dg2.s(chat2) && !dg2.v(chat2) && !dg2.l(chat2) && !dg2.o(chat2) && !dg2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!dg2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (dg2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231132).mutate();
                                    int i = j6c.xi;
                                    mutate.setTint(getThemedColor(i));
                                    this.T0 = mutate;
                                    this.Q0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, cm.M(14.0f), cm.M(14.0f));
                                    pq2 pq2Var = new pq2(null, mutate, cm.M(-6.0f), cm.M(-6.0f));
                                    int M = cm.M(14.0f);
                                    int M2 = cm.M(14.0f);
                                    pq2Var.e = M;
                                    pq2Var.f = M2;
                                    int M3 = cm.M(14.0f);
                                    int M4 = cm.M(14.0f);
                                    pq2Var.h = M3;
                                    pq2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(on6.M0(2131753568, null)));
                                    spannableStringBuilder.setSpan(new bw4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(pq2Var, 1), 0, 1, 33);
                                    TextView textView = this.K0;
                                    int i2 = j6c.c6;
                                    m7c.R(textView, j6c.d0(0, j6c.v0(null, i2, false)), null, m7c.M(i2), null);
                                    this.K0.setText(spannableStringBuilder);
                                    this.K0.setOnClickListener(new pn1(this, (byte) 1));
                                } else {
                                    this.K0.setText(on6.M0(2131749236, null));
                                }
                            } else {
                                boolean E1 = cm.E1(chat4.banned_rights);
                                TextView textView2 = this.K0;
                                if (E1) {
                                    textView2.setText(on6.M0(2131745195, null));
                                } else {
                                    textView2.setText(on6.a0("SendMessageRestricted", null, 2131745196, on6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.W.setVisibility(0);
                            this.a2.setVisibility(8);
                            this.a2.setTag(null);
                            id();
                            gxb gxbVar2 = this.v1;
                            if (gxbVar2 != null) {
                                gxbVar2.f();
                            }
                        }
                    }
                }
                a6(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.q1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.K0.setText(on6.M0(2131751088, null));
                        this.W.setVisibility(0);
                        this.d0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        le9.r("AwaitingEncryption", null, 2131753743, new Object[]{y40.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.K0);
                        this.W.setVisibility(0);
                        this.d0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.K0.setText(on6.M0(2131751087, null));
                        this.W.setVisibility(0);
                        this.d0.setVisibility(4);
                        this.d0.setFieldText("");
                        getMediaDataController().F(this.o6, this.v4, false);
                    } else {
                        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                            this.W.setVisibility(4);
                            if (!this.inPreviewMode && !this.vb && this.j4 != 3) {
                                this.d0.setVisibility(0);
                            }
                        }
                        z = false;
                    }
                    o5();
                    X4(false);
                } else {
                    this.W.setVisibility(4);
                    if (this.v1 != null && (ot1Var = this.d0) != null && ot1Var.N0()) {
                        this.v1.e();
                        return;
                    }
                    return;
                }
            }
            if (this.inPreviewMode) {
                this.W.setVisibility(4);
            }
            if (z) {
                this.d0.P0(false);
                if (getParentActivity() != null) {
                    cm.w1(getParentActivity().getCurrentFocus());
                }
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

    public final void B5() {
        int x7 = (int) (x7(akc.c) + this.X.getInputBubbleHeight() + this.w.d() + cm.M(9.0f) + cm.M(7.0f));
        this.c0.setFadeZoneBottom(x7);
        int b = dff.b(cm.M(36.0f) + (this.p1.getMeasuredHeight() - x7), 0, this.p1.getMeasuredHeight());
        int measuredWidth = this.p1.getMeasuredWidth();
        Rect rect = be;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.gb, this.D0.getMeasuredWidth(), cm.M(36.0f) + ((this.D0.getMeasuredHeight() - this.hb) - x7));
    }

    public final void B6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        zw1 zw1Var;
        int i2;
        zw1 zw1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && zw1Var2.x5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    moa moaVar = (moa) arrayList3.get(i3);
                    if (moaVar.m == null && moaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((moa) arrayList3.get(0)).d)) {
                    loa b = loa.b(((moa) arrayList3.get(0)).d, zw1Var2.o6, zw1Var2.I5, zw1Var2.p4, null, false, ((moa) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = zw1Var2.d7();
                    noa.B(zw1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                moa moaVar2 = (moa) arrayList3.get(i4);
                if (moaVar2.m != null && moaVar2.k == null) {
                    k5 accountInstance = zw1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = moaVar2.m;
                    HashMap hashMap = moaVar2.n;
                    int i5 = i4;
                    noa.R(i, zw1Var2.o6, 0L, zw1Var2.p7(), accountInstance, zw1Var2.G5, zw1Var2.I5, zw1Var2.p4, zw1Var2.d7(), hashMap, botInlineResult, null, zw1Var2, z);
                    arrayList2 = arrayList;
                    zw1Var = zw1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    zw1Var = zw1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                zw1Var2 = zw1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            zw1 zw1Var3 = zw1Var2;
            if (!arrayList4.isEmpty()) {
                zw1Var3.L6(((moa) arrayList4.get(0)).d, ((moa) arrayList4.get(0)).i);
                noa.W(zw1Var3.getAccountInstance(), arrayList4, zw1Var3.o6, zw1Var3.I5, zw1Var3.p4, null, zw1Var3.G5, false, true, zw1Var3.K5, null, z, i, 0, ((moa) arrayList4.get(0)).t, null, zw1Var3.d7(), 0L, false, 0L, zw1Var3.p7(), zw1Var3.B5, null, false);
                K4();
                if (i != 0) {
                    int i6 = this.k4;
                    if (i6 == -1) {
                        this.k4 = 0;
                        i6 = 0;
                    }
                    this.k4 = arrayList.size() + i6;
                    ud(true);
                }
            }
        }
    }

    public final void B7(boolean z) {
        int i;
        int i2;
        if (this.j4 == 7) {
            hq5 a = hq5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.N3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            gq5 b = a.b(this.g4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                v18.f(a.a).k(v18.K0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((ug7) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        l47 mediaDataController = getMediaDataController();
        long j = this.o6;
        long j2 = this.g7;
        int i6 = this.classGuid;
        boolean z2 = this.wb;
        if (!z ? z2 : !z2) {
            i = 1;
        } else {
            i = 2;
        }
        mediaDataController.a2(null, j, j2, i6, i, this.v4, false, this.G3, this.H3, true, this.I3);
        tc(false);
    }

    public final void B8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (dg2.j(chat) && !this.e.monoforum) {
                    z = true;
                }
                z = false;
            } else {
                if (this.h == null && (userFull = this.w8) != null) {
                    z = userFull.can_pin_message;
                }
                z = false;
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ka, getParentActivity());
                String M0 = on6.M0(2131743364, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131743365, null);
                alertDialog$Builder.j(on6.M0(2131743366, null), new jn1(this, (byte) 24));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                showDialog(eeVar);
            } else if (!this.Y4.isEmpty()) {
                ep7.s1(this.currentAccount).c4.edit().putInt("pin_" + this.o6, ((Integer) this.Y4.get(0)).intValue()).commit();
                od(0, true);
            }
        }
    }

    public final void B9(pg7 pg7Var, ug7 ug7Var, int i, int i2) {
        if (pg7Var != null) {
            ArrayList arrayList = pg7Var.d;
            if (!arrayList.isEmpty()) {
                noa.B(this.currentAccount).t((ug7) arrayList.get(0), this, i, i2);
                return;
            }
        }
        noa.B(this.currentAccount).t(ug7Var, this, i, i2);
    }

    public final void Ba(boolean z) {
        aw5 aw5Var;
        int i;
        if (getParentActivity() != null && (aw5Var = this.parentLayout) != null && aw5Var.getLastFragment() == this && !this.Y4.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            zw1 zw1Var = new zw1(bundle);
            zw1Var.Y4 = new ArrayList(this.Y4);
            zw1Var.a5 = new HashMap(this.a5);
            int size = this.Y4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.Y4.get(i2);
                ug7 ug7Var = (ug7) this.a5.get(num);
                ug7 ug7Var2 = (ug7) this.J6[0].get(num.intValue());
                if (ug7Var == null) {
                    ug7Var = ug7Var2;
                } else if (ug7Var2 != null) {
                    ug7Var.z0 = ug7Var2.z0;
                    ug7Var.y0 = ug7Var2.y0;
                }
                if (ug7Var != null) {
                    zw1Var.a5.put(num, ug7Var);
                    zw1Var.pd();
                }
            }
            zw1Var.g5 = this.g5;
            if (this.A4) {
                i = this.Y4.size();
            } else {
                i = this.h5;
            }
            zw1Var.h5 = i;
            zw1Var.j5 = this.j5;
            zw1Var.w8 = this.w8;
            zw1Var.v8 = this.v8;
            zw1Var.t9 = new pu1(this, zw1Var);
            if (z) {
                presentFragmentAsPreview(zw1Var);
                v5();
                return;
            }
            presentFragment(zw1Var, false);
        }
    }

    public final void Bb() {
        p97[] p97VarArr;
        dx1 dx1Var;
        cx1 cx1Var;
        i4b i4bVar;
        lx1[] lx1VarArr;
        xw1 xw1Var = this.Ka;
        if (xw1Var != null) {
            xw1Var.t();
        }
        ms1 ms1Var = this.y;
        if (ms1Var != null) {
            ms1Var.d();
        }
        ms1 ms1Var2 = this.x;
        if (ms1Var2 != null) {
            ms1Var2.d();
        }
        ms1 ms1Var3 = this.H;
        if (ms1Var3 != null) {
            ms1Var3.d();
        }
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            ot1Var.updateColors();
        }
        f61 f61Var = this.b2;
        if (f61Var != null) {
            f61Var.N();
        }
        xs1 xs1Var = this.D0;
        if (xs1Var != null) {
            int childCount = xs1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.D0.getChildAt(i);
                if (childAt instanceof bf2) {
                    ((bf2) childAt).A0(0);
                } else if (childAt instanceof hn1) {
                    ((hn1) childAt).setInvalidateColors(true);
                }
            }
        }
        o8 o8Var = this.m9;
        if (o8Var != null && o8Var.getContentView() != null) {
            View contentView = this.m9.getContentView();
            int themedColor = getThemedColor(j6c.A8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        ut8 ut8Var = this.R2;
        if (ut8Var != null) {
            ut8Var.d();
        }
        pt1 pt1Var = this.e0;
        if (pt1Var != null && pt1Var.getEditView() != null) {
            for (lx1 lx1Var : this.e0.getEditView().a) {
                if (lx1Var != null) {
                    lx1Var.d();
                }
            }
        }
        t7 t7Var = this.m0;
        if (t7Var != null) {
            t7Var.V();
        }
        it1 it1Var = this.p2;
        if (it1Var != null) {
            it1Var.updateColors();
        }
        ss1 ss1Var = this.s1;
        if (ss1Var != null) {
            ss1Var.updateColors();
        }
        nv1 nv1Var = this.p1;
        if (nv1Var != null && (i4bVar = nv1Var.P) != null) {
            i4bVar.invalidate();
        }
        f22 f22Var = this.e1;
        if (f22Var != null) {
            hn0 hn0Var = f22Var.s;
            if (hn0Var != null) {
                hn0Var.updateColors();
            }
            j6c.v0(null, j6c.X5, false);
            f22Var.invalidate();
        }
        gxb gxbVar = this.v1;
        if (gxbVar != null) {
            gxbVar.updateColors();
        }
        ss1 ss1Var2 = this.s1;
        if (ss1Var2 != null && ss1Var2.getTimeItem() != null) {
            this.s1.getTimeItem().invalidate();
        }
        dd2 dd2Var = this.X;
        if (dd2Var != null) {
            dd2Var.updateColors();
        }
        e22 e22Var = this.B1;
        if (e22Var != null) {
            for (p97 p97Var : e22Var.e) {
                if (p97Var != null && (cx1Var = (dx1Var = (dx1) p97Var.b).b) != null) {
                    cx1Var.updateColors();
                    dx1Var.invalidate();
                }
            }
        }
        st1 st1Var = this.g1;
        if (st1Var != null) {
            st1Var.updateColors();
        }
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            ((hn0) it.next()).updateColors();
        }
        this.p1.invalidate();
        Iterator it2 = this.I.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void Bc(View view, CharSequence charSequence, boolean z) {
        pr5 pr5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((pr5Var = this.E2) != null && pr5Var.c0)) {
                this.E2.v(cm.V2(on6.a0("SlowModeHint", null, 2131744909, charSequence)));
                if (z) {
                    this.E2.z(view, true);
                }
            }
        }
    }

    public final void Bd() {
        boolean z;
        int i;
        int i2;
        mg7 mg7Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.r6;
        if (i3 == 0) {
            ArrayList<ug7> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    ug7 ug7Var = (ug7) sparseArrayArr[i4].valueAt(i5);
                    if (ug7Var.E2()) {
                        pg7 y7 = y7(ug7Var);
                        if (y7 != null) {
                            mg7Var = y7.d(ug7Var);
                        } else {
                            mg7Var = null;
                        }
                        if (mg7Var != null) {
                            if (!mg7Var.h) {
                            }
                        }
                    }
                    arrayList.add(ug7Var);
                }
            }
            fu1 fu1Var = this.cc;
            if (fu1Var != null) {
                fu1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.cc.getSelectedReactions().isEmpty();
                z = !isEmpty;
                fu1 fu1Var2 = this.cc;
                if (isEmpty) {
                    i2 = 2131745476;
                } else {
                    i2 = 2131745475;
                }
                fu1Var2.setHint(on6.M0(i2, null));
                cm.g3(new d00(this, (byte) 4), 120L);
            } else {
                z = !hk9.f(arrayList).isEmpty();
            }
            t7 i6 = this.actionBar.t(null).i(28);
            if (i6 != null) {
                if (z) {
                    i = 2131231910;
                } else {
                    i = 2131231912;
                }
                ei9 ei9Var = i6.y;
                if (ei9Var != null && i6.H != i) {
                    i6.H = i;
                    cm.O3(ei9Var, i);
                }
            }
        }
        if (this.Ea != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                arrayList2.add((ug7) sparseArray.valueAt(i7));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                arrayList2.add((ug7) sparseArray2.valueAt(i8));
            }
            this.Ea.setSelectedMessages(arrayList2);
        }
    }

    @Override
    public final boolean C(int[] iArr) {
        i12 i12Var;
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            RectF rectF = ot1Var.Q7;
            int[] iArr2 = ot1Var.U7;
            if (!ot1Var.y7 && (i12Var = ot1Var.d2) != null && i12Var.isShown() && ot1Var.d2.getWidth() > 0) {
                ot1Var.d2.getLocationInWindow(iArr2);
                iArr[0] = (int) ((ot1Var.d2.getWidth() / 2.0f) + iArr2[0]);
                iArr[1] = (int) ((ot1Var.d2.getHeight() / 2.0f) + iArr2[1]);
                return true;
            } else if (ot1Var.W2(!ot1Var.y7)) {
                ot1Var.getLocationInWindow(iArr2);
                iArr[0] = (int) (rectF.centerX() + iArr2[0]);
                iArr[1] = (int) (rectF.centerY() + iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final void C5() {
        int i;
        if (this.s1 != null) {
            float actionModeFactor = (1.0f - this.Ld.e) * (1.0f - this.actionBar.getActionModeFactor());
            float U1 = cm.U1(0.95f, 1.0f, actionModeFactor);
            this.s1.setScaleX(U1);
            this.s1.setScaleY(U1);
            this.s1.setAlpha(actionModeFactor);
            ss1 ss1Var = this.s1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            ss1Var.setVisibility(i);
        }
    }

    public final void C6(View view) {
        D6(view, false);
    }

    public final void C7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.C7():void");
    }

    public final void C8() {
        if (this.d2.getTag() != null && ((Integer) this.d2.getTag()).intValue() == 5) {
            if (!this.gd) {
                this.gd = true;
                ep7 messagesController = getMessagesController();
                long j = this.o6;
                tn1 tn1Var = new tn1(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_messages_reportNotSpam tL_messages_reportNotSpam = new TLRPC.TL_messages_reportNotSpam();
                TLRPC.InputPeer j1 = messagesController.j1(j);
                tL_messages_reportNotSpam.peer = j1;
                if (j1 instanceof TLRPC.TL_inputPeerEmpty) {
                    tn1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tL_messages_reportNotSpam, new vk7(messagesController, j, tn1Var, (byte) 9));
                    return;
                }
            }
            return;
        }
        int i = 0;
        if (this.e2) {
            getMessagesController().b(0, 0, this.o6);
            o6();
            this.Q3.j(23, this.o6, null);
            SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
            edit.putBoolean("dialog_bar_archived" + this.o6, false);
            edit.putBoolean("dialog_bar_block" + this.o6, false);
            edit.putBoolean("dialog_bar_report" + this.o6, false);
            edit.commit();
            Hd(false);
            t38 notificationsController = getNotificationsController();
            long j2 = this.o6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = t38.p(j2, c, false);
            SharedPreferences.Editor remove = edit2.remove("notify2_" + p);
            remove.remove("custom_" + p);
            notificationsController.getMessagesStorage().J1(j2, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) notificationsController.getMessagesController().W.f(j2);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
            edit2.commit();
            notificationsController.getNotificationsController().c0(j2, c, true);
        } else if (this.d2.getTag() != null && ((Integer) this.d2.getTag()).intValue() == 4) {
            TLRPC.ChatFull chatFull = this.v8;
            if (chatFull != null && chatFull.participants != null) {
                cu6 cu6Var = new cu6();
                while (true) {
                    int size = this.v8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.v8;
                    if (i < size) {
                        cu6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        c56 c56Var = new c56(getParentActivity(), this.currentAccount, cu6Var, this.v8.id, this, this.Ka);
                        c56Var.e2 = new jn1(this, (byte) 20);
                        c56Var.show();
                        return;
                    }
                }
            }
        } else if (this.d2.getTag() != null) {
            Zb(1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.f.id);
            bundle.putBoolean("addContact", true);
            yx2 yx2Var = new yx2(bundle);
            yx2Var.S = new jn1(this, (byte) 21);
            presentFragment(yx2Var);
        }
    }

    public final void C9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, o oVar) {
        try {
            cu6 cu6Var = new cu6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new ug7(this.currentAccount, tL_message, false, false));
            cu6Var.k(gl3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().O1().k.c(cu6Var, new bl1(cu6Var, oVar, (byte) 16), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void Ca(long j) {
        int i;
        boolean z;
        baa baaVar;
        if (j != k7()) {
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            ob();
            this.A5 = null;
            this.P7 = 0;
            this.I7 = -1;
            this.F7 = false;
            this.G7 = true;
            this.C6.clear();
            if (j != 0) {
                i = 3;
            } else {
                i = 0;
            }
            this.j4 = i;
            this.v4 = j;
            if (i == 3) {
                caa F1 = getMessagesController().F1();
                long c = c();
                ArrayList arrayList = F1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        baaVar = (baa) arrayList.get(i2);
                        if (baaVar.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        baaVar = null;
                        break;
                    }
                }
                if (baaVar != null && !baaVar.i) {
                    F1.f(c, null);
                }
            }
            T6();
            Ed(true);
            ss1 ss1Var = this.s1;
            if (ss1Var != null) {
                ss1Var.n(true);
                this.s1.b();
            }
            fjc fjcVar = this.q0;
            if (fjcVar != null) {
                fjcVar.setCurrentTopic(j);
                fjc fjcVar2 = this.q0;
                if (this.m0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                fjcVar2.setMenuAvailable(z);
            }
            Hd(true);
            Vc(true);
            I7(true);
            H7(true);
            ot1 ot1Var = this.d0;
            if (ot1Var != null) {
                ot1Var.P0(false);
                this.d0.z2(true);
            }
            N4(true, true);
            qw1 qw1Var = this.zd;
            if (qw1Var != null && this.actionBar.r0) {
                qw1Var.k(null);
            }
        }
    }

    public final void Cb(TLRPC.Document document) {
        String V;
        if (document == null || (V = ug7.V(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = V.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        loa b = loa.b(V, this.o6, this.I5, this.p4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = d7();
        noa.B(this.currentAccount).q0(b);
        K4();
    }

    public final void Cc(ij7 ij7Var) {
        if (this.K5 == null) {
            return;
        }
        new hj7(getParentActivity(), this.currentAccount, this.o6, ij7Var, this, getResourceProvider(), 0, new kn1(this, (byte) 9)).show();
    }

    public final void Cd() {
        e22 e22Var;
        r6 r6Var;
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            if (this.j4 != 1 && !this.y4 && !j8()) {
                e22Var = null;
            } else {
                e22Var = this.B1;
            }
            ot1Var.setSideButtonsForAttach(e22Var);
            boolean j8 = j8();
            if (this.Zb != j8) {
                this.Zb = j8;
                t7 t7Var = this.m0;
                if ((t7Var != null && t7Var.getVisibility() == 0) || ((r6Var = this.j0) != null && r6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.r0 && !aVar.B()) {
                        if (this.d0.N0() && TextUtils.isEmpty(this.d0.getSlowModeTimer()) && !j8()) {
                            r6 r6Var2 = this.j0;
                            if (r6Var2 != null) {
                                r6Var2.e(0);
                            }
                            t7 t7Var2 = this.m0;
                            if (t7Var2 != null) {
                                t7Var2.setVisibility(8);
                            }
                            ou2 ou2Var = this.i0;
                            if (ou2Var != null) {
                                ou2Var.b(true);
                            }
                        } else {
                            r6 r6Var3 = this.j0;
                            if (r6Var3 != null) {
                                r6Var3.e(8);
                            }
                            t7 t7Var3 = this.m0;
                            if (t7Var3 != null) {
                                t7Var3.setVisibility(0);
                            }
                            ou2 ou2Var2 = this.i0;
                            if (ou2Var2 != null) {
                                ou2Var2.b(false);
                            }
                        }
                        ss1 ss1Var = this.s1;
                        if (ss1Var != null) {
                            ss1Var.o0 = false;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final pr5 D4(float f, int i, int i2, boolean z) {
        long j;
        pr5 pr5Var = new pr5(getParentActivity(), i);
        pr5Var.r(true);
        pr5Var.h = cm.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        pr5Var.d = j;
        pr5Var.a0 = true;
        pr5Var.e = true;
        pr5Var.j(z);
        pr5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        pr5Var.y0 = cm.M(4.0f);
        pr5Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        pr5Var.l(this.O, null);
        FrameLayout.LayoutParams e = zdf.e(-1, 150, 55);
        nv1 nv1Var = this.p1;
        if (i2 >= 0) {
            nv1Var.addView(pr5Var, i2, e);
            return pr5Var;
        }
        nv1Var.addView(pr5Var, e);
        return pr5Var;
    }

    public final void D5() {
        boolean z;
        jt1 jt1Var;
        if (this.Ja != null) {
            return;
        }
        int i = 0;
        if (this.Kd.e >= 1.0f && ((jt1Var = this.I1) == null || jt1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        i4b i4bVar = this.p1.P;
        if (!z) {
            i = 4;
        }
        i4bVar.setVisibility(i);
    }

    public final void D6(View view, boolean z) {
        boolean z2;
        Tb(view);
        if (view != this.B1) {
            z2 = true;
        } else {
            z2 = false;
        }
        E6(z, z2, 0.2f);
    }

    public final boolean D7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.r6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    ug7 ug7Var = (ug7) sparseArrayArr[i].valueAt(i2);
                    if (ug7Var != null && (message = ug7Var.k) != null && message.noforwards) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void D8(Integer num, Boolean bool) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic2;
        zw1 zw1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic f;
        if (num.intValue() != c()) {
            this.yd = false;
            ao1 ao1Var = this.Sc;
            if (ao1Var != null) {
                cm.r(ao1Var);
                this.Sc.run();
                this.Sc = null;
            }
            jx1 jx1Var = this.Vc;
            if (jx1Var != null && num.intValue() == 0) {
                jx1Var.b(0, 0L);
            }
            ekc ekcVar = this.j2;
            long intValue = num.intValue();
            ArrayList l = ep7.s1(ekcVar.e).m4.l(-ekcVar.f);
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
            if (message == null && tL_forumTopic != null && (f = getMessagesController().m4.f(-a(), tL_forumTopic.id)) != null) {
                message = f.topicStartMessage;
                tL_forumTopic2 = f;
            } else {
                tL_forumTopic2 = tL_forumTopic;
            }
            if (message != null || num.intValue() == 0) {
                this.bc = SystemClock.uptimeMillis();
                this.K7 = bool.booleanValue();
                if (num.intValue() == 0) {
                    rb(c());
                } else if (c() == 0) {
                    rb(num.intValue());
                } else {
                    this.I7 = -1;
                }
                getConnectionsManager().cancelRequestsForGuid(this.classGuid);
                getMessagesStorage().k(this.classGuid);
                this.classGuid = ConnectionsManager.generateClassGuid();
                ob();
                this.A5 = null;
                this.P7 = 0;
                this.F7 = false;
                this.G7 = true;
                this.c8 = true;
                this.d8 = 0;
                this.f8 = null;
                this.C6.clear();
                this.c = false;
                if (message != null && num.intValue() != 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new ug7(getCurrentAccount(), message, false, false));
                    zw1Var = this;
                    zw1Var.Vb(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    zw1Var = this;
                    zw1Var.u4 = null;
                    zw1Var.s4 = null;
                    zw1Var.p4 = null;
                    zw1Var.I5 = null;
                    zw1Var.D4 = 0;
                    zw1Var.E4 = 0;
                    zw1Var.F4 = 0;
                    zw1Var.v4 = 0L;
                    zw1Var.w4 = 0;
                    zw1Var.x4 = null;
                    zw1Var.A4 = false;
                    zw1Var.y4 = false;
                }
                iv1 iv1Var = zw1Var.G0;
                if (iv1Var != null) {
                    if (iv1Var.M >= 0 && !iv1Var.I()) {
                        iv1 iv1Var2 = zw1Var.G0;
                        iv1Var2.s(iv1Var2.M);
                    } else {
                        iv1 iv1Var3 = zw1Var.G0;
                        if (iv1Var3.M < 0 && iv1Var3.I()) {
                            zw1Var.G0.i(0);
                        }
                    }
                    zw1Var.G0.O();
                }
                zw1Var.T6();
                zw1Var.Ed(true);
                zw1Var.s1.n(true);
                if (tL_forumTopic2 != null) {
                    zw1Var.Kd();
                } else {
                    zw1Var.s1.b();
                }
                zw1Var.j2.setCurrentTopic(zw1Var.c());
                zw1Var.Hd(true);
                zw1Var.Vc(true);
                zw1Var.getMessagesController().Y4(-zw1Var.a(), zw1Var.c());
                zw1Var.db();
                zw1Var.I7(true);
                zw1Var.H7(true);
                zw1Var.N4(true, true);
                if (zw1Var.d0 != null) {
                    if (!muc.w(zw1Var.f)) {
                        zw1Var.d0.P0(false);
                    }
                    zw1Var.d0.z2(true);
                }
                if (tL_forumTopic2 != null) {
                    zw1Var.getMessagesController().m4.k(zw1Var.o6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                zw1Var.D1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                zw1Var.E1 = i2;
                zw1Var.rd(false);
                zw1Var.qd(false);
                zw1Var.Id();
                qw1 qw1Var = zw1Var.zd;
                if (qw1Var != null && zw1Var.actionBar.r0) {
                    qw1Var.k(null);
                }
                if (muc.w(zw1Var.f)) {
                    zw1Var.getMediaDataController().L0(rr7.a(zw1Var.o6, num.intValue()), true);
                }
            }
        }
    }

    public final void D9() {
        ep7 messagesController = getMessagesController();
        long j = this.o6;
        long j2 = this.g7;
        int i = this.classGuid;
        int i2 = this.j4;
        long j3 = this.v4;
        int i3 = this.F4;
        int i4 = this.q6;
        this.q6 = i4 + 1;
        messagesController.g3(j, j2, false, 30, 0, 0, true, 0, i, 0, i2, j3, i3, i4, this.A4);
    }

    public final void Da(int i, boolean z) {
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && aw5Var.getLastFragment() == this) {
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
            zw1 zw1Var = new zw1(bundle);
            if (this.A4) {
                lw4.a(zw1Var, rr7.a(a(), c()));
            }
            zw1Var.t9 = new ts1(this);
            presentFragment(zw1Var, false);
        }
    }

    public final void Db(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        gt1 gt1Var = this.a2;
        if (gt1Var == null) {
            return;
        }
        TLRPC.User user = gt1Var.getAdapter().A0;
        if (user != null) {
            j2 = user.id;
        } else {
            j2 = 0;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("id", botInlineResult.id);
        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
        hashMap.put("bot", String.valueOf(j2));
        TLRPC.User user2 = this.a2.getAdapter().A0;
        if (user2 == null) {
            str = "";
        } else {
            str = user2.username;
        }
        hashMap.put("bot_name", str);
        k5 accountInstance = getAccountInstance();
        long j3 = this.o6;
        ug7 ug7Var = this.I5;
        ug7 ug7Var2 = this.p4;
        noa.R(i, j3, j, p7(), accountInstance, this.G5, ug7Var, ug7Var2, d7(), hashMap, botInlineResult, null, this, z);
        this.d0.setFieldText("");
        H7(false);
        getMediaDataController().w0(j2, false);
    }

    public final void Dc() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.cc == null) {
            fu1 fu1Var = new fu1(this, this, getParentActivity(), this.currentAccount, this.Ka);
            this.cc = fu1Var;
            fu1Var.setPadding(cm.M(4.0f), cm.M(24.0f), cm.M(4.0f), cm.M(0.0f));
            this.cc.setDelegate(new gu1(this));
            this.cc.setTop(true);
            int i2 = 0;
            this.cc.setClipChildren(false);
            this.cc.setClipToPadding(false);
            this.cc.setVisibility(0);
            fu1 fu1Var2 = this.cc;
            if (fu1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745476;
            } else {
                i = 2131745475;
            }
            fu1Var2.setHint(on6.M0(i, null));
            this.p1.addView(this.cc, zdf.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.cc.m(null, null, true);
            this.cc.setTranslationY(-cm.M(12.0f));
            this.cc.setScaleY(0.4f);
            this.cc.setScaleX(0.4f);
            this.cc.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(i83.h).start();
            Bd();
            fu1 fu1Var3 = this.cc;
            float f = this.Z9;
            zt1 zt1Var = this.G1;
            if (zt1Var != null) {
                i2 = zt1Var.getCurrentHeight();
            }
            fu1Var3.setTranslationY(f + i2);
        }
    }

    public final void Dd(boolean z, boolean z2) {
        boolean z3;
        ug7 ug7Var;
        boolean z4;
        float f;
        y9d y9dVar;
        if (this.fragmentView != null && !this.L5) {
            int childCount = this.D0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.D0.getChildAt(i);
                    if (childAt instanceof hn1) {
                        hn1 hn1Var = (hn1) childAt;
                        ug7 messageObject = hn1Var.getMessageObject();
                        if (this.h8 != Integer.MAX_VALUE && messageObject != null && messageObject.f1() == this.h8 && (hn1Var instanceof oj2)) {
                            oj2 oj2Var = (oj2) hn1Var;
                            if (oj2Var.l0()) {
                                aad aadVar = oj2Var.H0;
                                if (!aadVar.h0 && (aadVar.e0 == 0 || (y9dVar = aadVar.d0) == null || y9dVar.c())) {
                                    aadVar.n();
                                    y9d y9dVar2 = aadVar.d0;
                                    y9dVar2.v = 600L;
                                    y9dVar2.b = -1L;
                                    y9dVar2.c = -1L;
                                    aadVar.e0 = SystemClock.elapsedRealtime();
                                    aadVar.f0 = false;
                                    aadVar.a.invalidate();
                                }
                            }
                        }
                    }
                    if (childAt instanceof bf2) {
                        bf2 bf2Var = (bf2) childAt;
                        ug7 messageObject2 = bf2Var.getMessageObject();
                        if (this.N8 != null && ((messageObject2.l4() || ug7.Q4(messageObject2.k)) && !messageObject2.Y4() && MediaController.x().H(messageObject2))) {
                            ImageReceiver photoImage = bf2Var.getPhotoImage();
                            this.N8.setTranslationX(bf2Var.getX() + photoImage.O0);
                            this.N8.setTranslationY((this.D0.getY() + ((bf2Var.getY() + bf2Var.getPaddingTop()) + photoImage.P0)) - this.N8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N8.getLayoutParams();
                            boolean l4 = messageObject2.l4();
                            rt1 rt1Var = this.N8;
                            float f2 = 1.0f;
                            if (l4) {
                                rt1Var.setTag(2131296593, null);
                                if (layoutParams.width != cm.e3(i8(), X7()) || layoutParams.height != cm.e3(i8(), X7())) {
                                    int e3 = cm.e3(i8(), X7());
                                    layoutParams.height = e3;
                                    layoutParams.width = e3;
                                    this.P8.setResizeMode(0);
                                    this.N8.setLayoutParams(layoutParams);
                                }
                                float e32 = (cm.e3(i8(), X7()) + (cm.x << 1)) / cm.e3(i8(), X7());
                                float e33 = bf2Var.getPhotoImage().Q0 / cm.e3(i8(), X7());
                                if (this.N8.getScaleX() != e33) {
                                    this.N8.invalidate();
                                    this.fragmentView.invalidate();
                                }
                                this.N8.setPivotX(0.0f);
                                this.N8.setPivotY(0.0f);
                                this.N8.setScaleX(e33);
                                this.N8.setScaleY(e33);
                                TLRPC.Document F0 = messageObject2.F0();
                                if (F0 != null && messageObject2.R1(y5a.a(F0.id)) != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                this.N8.setClipToOutline(!z4);
                                TextureView textureView = this.R8;
                                if (z4) {
                                    f = 1.0f;
                                } else {
                                    f = e32;
                                }
                                textureView.setScaleX(f);
                                TextureView textureView2 = this.R8;
                                if (!z4) {
                                    f2 = e32;
                                }
                                textureView2.setScaleY(f2);
                            } else {
                                rt1Var.setClipToOutline(true);
                                this.N8.setTag(2131296593, photoImage);
                                if (layoutParams.width != photoImage.Q0 || layoutParams.height != photoImage.R0) {
                                    this.P8.setResizeMode(3);
                                    layoutParams.width = (int) photoImage.Q0;
                                    layoutParams.height = (int) photoImage.R0;
                                    this.N8.setLayoutParams(layoutParams);
                                }
                                this.R8.setScaleX(1.0f);
                                this.R8.setScaleY(1.0f);
                            }
                            this.fragmentView.invalidate();
                            this.N8.invalidate();
                            z3 = true;
                        }
                    }
                    i++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (z && this.N8 != null && (ug7Var = MediaController.x().y0) != null && ug7Var.T == 0) {
                if (!z3) {
                    if (this.E3 && ug7.Q4(ug7Var.k)) {
                        MediaController.x().l(true, true, false, false);
                        return;
                    }
                    this.N8.setTranslationY((-cm.e3(i8(), X7())) - 100);
                    this.fragmentView.invalidate();
                    if (ug7Var.l4() || ug7.Q4(ug7Var.k)) {
                        if (!this.E3 && MediaController.x().L0 == null) {
                            if (z2) {
                                l(ug7Var.f1(), 0, false, 0, true, 0);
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
                if (!ug7Var.l4() && !this.S8) {
                    this.D0.invalidate();
                }
            }
        }
    }

    public final void E4(ug7 ug7Var, Integer num) {
        ug7 ug7Var2 = ug7Var.C;
        if (ug7Var2 != null) {
            int f1 = ug7Var2.f1();
            SparseArray sparseArray = this.L6;
            ArrayList arrayList = (ArrayList) sparseArray.get(f1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(f1, arrayList);
            }
            int f12 = ug7Var.f1();
            if (!arrayList.contains(Integer.valueOf(f12))) {
                arrayList.add(Integer.valueOf(f12));
            }
            if (num.intValue() != 0) {
                arrayList.remove(num);
            }
        }
    }

    public final void E5() {
        float f;
        wz1 wz1Var;
        float inputBubbleHeight = this.X.getInputBubbleHeight() + cm.M(15.0f) + x7(akc.c) + this.w.d();
        ot1 ot1Var = this.d0;
        if (ot1Var != null && (wz1Var = ot1Var.q0) != null) {
            wz1Var.setTranslationY(-inputBubbleHeight);
        }
        gt1 gt1Var = this.a2;
        if (gt1Var != null) {
            if (gt1Var.g()) {
                f = cm.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            gt1Var.setTranslationY(f);
        }
    }

    public final void E6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        e22 e22Var;
        bf2 bf2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.f9;
        if (view instanceof bf2) {
            bf2 bf2Var2 = (bf2) view;
            bf2Var2.setInvalidatesParent(z3);
            if (z3) {
                mb(bf2Var2);
            }
        }
        this.p1.invalidate();
        this.D0.invalidate();
        AnimatorSet animatorSet = this.l9;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.l9.cancel();
        }
        this.l9 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float max = Math.max(this.d9, f);
        float f2 = 1.0f;
        if (z3) {
            this.g9 = 1.0f;
            this.h9 = 0.0f;
            ValueAnimator valueAnimator = this.md;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.e9 = true;
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
            if (z) {
                cba.d(new tn1(this, (byte) 1));
            }
        } else {
            float f3 = this.d9;
            this.h9 = f3 / max;
            this.e9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new to1(this, max, (byte) 0));
        if ((!z3 || z2) && (e22Var = this.B1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(e22Var, property, f2));
        }
        this.l9.playTogether(arrayList);
        this.l9.setInterpolator(i83.h);
        this.l9.setDuration(320L);
        View view2 = this.f9;
        if (view2 instanceof bf2) {
            bf2Var = (bf2) view2;
        } else {
            bf2Var = null;
        }
        this.l9.addListener(new px(this, z3, bf2Var, (byte) 1));
        if (this.f9 != null && this.g9 <= 0.0f) {
            Tb(null);
        }
        this.l9.start();
    }

    public final boolean E7() {
        ov1 ov1Var = this.A9;
        if (ov1Var != null && ov1Var.w()) {
            return true;
        }
        return false;
    }

    public final void E8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != c()) {
            this.bc = SystemClock.uptimeMillis();
            this.K7 = bool.booleanValue();
            if (l.longValue() == 0) {
                rb(c());
            } else if (c() == 0) {
                rb(l.longValue());
            } else {
                this.I7 = -1;
            }
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            ob();
            this.A5 = null;
            this.P7 = 0;
            this.F7 = false;
            this.G7 = true;
            this.c8 = true;
            this.d8 = 0;
            this.f8 = null;
            this.C6.clear();
            this.v4 = l.longValue();
            TLRPC.TL_forumTopic f = getMessagesController().m4.f(-a(), l.longValue());
            if (l.longValue() != 0 && f != null) {
                int i3 = f.read_inbox_max_id;
                this.D4 = i3;
                this.E4 = f.read_outbox_max_id;
                this.F4 = Math.max(1, i3);
                getMessagesController().m4.k(this.o6, gl3.n(f.from_id));
            } else {
                this.u4 = null;
                this.s4 = null;
                this.p4 = null;
                this.I5 = null;
                this.D4 = 0;
                this.E4 = 0;
                this.F4 = 0;
                this.v4 = 0L;
                this.w4 = 0;
                this.x4 = null;
                this.A4 = false;
                this.y4 = false;
            }
            T6();
            Ed(true);
            this.s1.n(true);
            this.s1.b();
            this.j2.setCurrentTopic(l.longValue());
            Hd(true);
            Vc(true);
            getMessagesController().Y4(-a(), c());
            J7(true);
            H7(true);
            ot1 ot1Var = this.d0;
            if (ot1Var != null) {
                ot1Var.P0(false);
                this.d0.z2(true);
            }
            N4(true, true);
            if (f != null) {
                i = f.unread_reactions_count;
            } else {
                i = 0;
            }
            this.D1 = i;
            if (f != null) {
                i2 = f.unread_poll_votes_count;
            } else {
                i2 = 0;
            }
            this.E1 = i2;
            rd(false);
            qd(false);
            Id();
            qw1 qw1Var = this.zd;
            if (qw1Var != null && this.actionBar.r0) {
                qw1Var.k(null);
            }
        }
    }

    public final void E9(int i, Boolean bool, TLRPC.WebPage webPage, TL_account.getWebPagePreview getwebpagepreview) {
        ug7 ug7Var;
        ug7 ug7Var2;
        if (this.qc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.b6 = webPage;
            String str = getwebpagepreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.b6 = null;
                yg7 yg7Var = this.A5;
                if (yg7Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.d0.getFieldText();
                    ug7 ug7Var3 = this.I5;
                    if (ug7Var3 == this.p4) {
                        ug7Var2 = null;
                    } else {
                        ug7Var2 = ug7Var3;
                    }
                    yg7Var.e(i2, null, fieldText, ug7Var2, this.G5, this.K5);
                }
                J6();
                return;
            }
            boolean z = webPage instanceof TLRPC.TL_webPagePending;
            if (z) {
                this.d6 = str;
            }
            if (this.h != null && z) {
                webPage.url = str;
            }
            yg7 yg7Var2 = this.A5;
            if (yg7Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.d0.getFieldText();
                ug7 ug7Var4 = this.I5;
                if (ug7Var4 == this.p4) {
                    ug7Var = null;
                } else {
                    ug7Var = ug7Var4;
                }
                yg7Var2.e(i3, null, fieldText2, ug7Var, this.G5, this.K5);
            }
            mc(true, this.b6, false);
            return;
        }
        this.b6 = null;
        J6();
    }

    public final void Ea(TLRPC.Chat chat) {
        boolean z;
        pr5 pr5Var = this.N1;
        if (pr5Var != null && pr5Var.c0) {
            pr5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        pr5 pr5Var2 = this.O1;
        if (pr5Var2 != null && pr5Var2.c0) {
            pr5Var2.f(true);
            z = true;
        }
        if (z) {
            cm.g3(new bl1(this, chat, (byte) 15), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Ld.a(true, true);
            t7 t7Var = this.m0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.j0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ou2 ou2Var = this.i0;
            if (ou2Var != null) {
                ou2Var.b(false);
            }
            t7 t7Var2 = this.n0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.s0;
            if (t7Var3 != null && this.qa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.t0;
            if (r6Var2 != null && this.ra) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.o0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.p0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.u0 = true;
            vd(0, 0, -1);
            Vc(false);
            ImageView imageView = this.k3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.l3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        t7 t7Var6 = this.n0;
        if (t7Var6 != null) {
            this.od = true;
            this.n5 = false;
            t7Var6.G(false);
            this.od = false;
        }
        zb(chat, null);
        od(0, true);
    }

    public final void Eb(ClipData clipData, boolean z, int i) {
        int i2 = 0;
        if (this.K5 != null) {
            while (i2 < clipData.getItemCount()) {
                Uri uri = clipData.getItemAt(i2).getUri();
                if (uri != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(uri);
                    Jb(i, arrayList, z);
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
        Jb(i, arrayList2, z);
    }

    public final void Ec(ug7 ug7Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().E2(ug7.B0(ug7Var.k))) {
            TLRPC.Message message = ug7Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = ug7Var.B2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = ug7Var.v;
                    if (ug7Var.B2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = ug7Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && hwa.I <= 2 && !this.L9 && this.M9 <= this.d0.getTop() - cm.M(60.0f)) {
                    this.L9 = true;
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    int i = hwa.I + 1;
                    hwa.I = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.K9 == null) {
                        ru1 ru1Var = new ru1(this, this.Ka, getParentActivity());
                        this.K9 = ru1Var;
                        this.p1.addView(ru1Var, zdf.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.K9.c();
                }
            }
        }
    }

    public final void Ed(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Ed(boolean):void");
    }

    public final void F4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.F4():void");
    }

    public final void F5() {
        float d;
        boolean z;
        if (this.D0 != null) {
            if (this.vb && this.Ja == null) {
                d = cm.n;
            } else {
                d = this.w.d() + x7(akc.c) + cm.M(16.0f) + this.hb + this.Ed;
            }
            int i = (int) this.V9;
            ekc ekcVar = this.j2;
            if (ekcVar != null) {
                ekcVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            y2a y2aVar = this.C0;
            if (!this.D0.Z1 && this.Kb == 0) {
                z = true;
            } else {
                z = false;
            }
            xs1 xs1Var = (xs1) y2aVar.b;
            int i2 = (int) d;
            int paddingTop = xs1Var.getPaddingTop();
            int paddingBottom = xs1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = xs1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = xs1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        cm.K(xs1Var, new ce(y2aVar, i3, (byte) 27));
                    }
                }
                xs1Var.setPadding(xs1Var.getPaddingLeft(), i, xs1Var.getPaddingRight(), i2);
            }
            b22 b22Var = this.f4;
            if (b22Var != null) {
                RectF rectF = b22Var.b;
                rectF.set(x7(akc.b), i - this.L, 0.0f, d - this.hb);
                b22Var.c.set(rectF.left, rectF.top, b22Var.getMeasuredWidth() - rectF.right, b22Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void F6(Runnable runnable) {
        v18.f(this.currentAccount).d(runnable);
    }

    public final void F7() {
        lz3 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.B()) {
                this.Nd.s(5, false, true);
                this.actionBar.A();
            } else {
                return;
            }
        }
        this.v6 = 0;
        this.y6 = 0;
        this.w6 = 0;
        this.A6 = 0;
        this.B6 = 0;
        this.z6 = 0;
        ot1 ot1Var = this.d0;
        if (ot1Var != null && (editField = ot1Var.getEditField()) != null) {
            if (this.d0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        ov1 ov1Var = this.A9;
        if (ov1Var != null) {
            ov1Var.e(true);
            SparseArray sparseArray = this.A9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        ru1 ru1Var = this.K9;
        if (ru1Var != null) {
            cm.r(ru1Var.L);
            ru1Var.a();
        }
        ot1 ot1Var2 = this.d0;
        if (ot1Var2 != null) {
            ot1Var2.e0 = false;
        }
        this.L9 = false;
        if (this.cc != null) {
            N7();
        }
    }

    public final void F8(int i) {
        this.actionBar.setSubtitle(on6.G(i, "messages", new Object[0]));
    }

    public final void F9(CharSequence charSequence, ep7 ep7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        frc[] frcVarArr;
        if (this.a6 != 0) {
            getConnectionsManager().cancelRequest(this.a6, true);
            this.a6 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = cm.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (frcVarArr = (frc[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), frc.class)) != null && frcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (frc frcVar : frcVarArr) {
                    arrayList.add(frcVar.getURL());
                }
            }
            if (arrayList != null && this.c6 != null && arrayList.size() == this.c6.size()) {
                boolean z3 = true;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (!TextUtils.equals((CharSequence) arrayList.get(i), (CharSequence) this.c6.get(i))) {
                        z3 = false;
                    }
                }
                if (z3 && !z2) {
                    return;
                }
            }
            this.c6 = arrayList;
        } catch (Exception e) {
            pj4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                cm.f3(new jp1(this, (byte) 6));
                return;
            }
        }
        if (arrayList == null) {
            cm.f3(new jp1(this, (byte) 5));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && ep7Var.E2 == 2) {
            cm.f3(new jo1(this, ep7Var, charSequence, z));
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
        TLRPC.WebPage webPage = this.b6;
        if (webPage == null || !charSequence2.equals(webPage.displayedText)) {
            int i2 = this.qc + 1;
            this.qc = i2;
            pp1 pp1Var = new pp1(this, i2, getwebpagepreview, (byte) 0);
            HashMap hashMap = this.rc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.rc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(getwebpagepreview.message);
            if (webPage2 != null) {
                pp1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            o oVar = new o(this, getwebpagepreview, pp1Var, (byte) 6);
            if (this.a6 != 0) {
                getConnectionsManager().cancelRequest(this.a6, true);
            }
            this.a6 = getConnectionsManager().sendRequestTyped(getwebpagepreview, new tc((byte) 0), new ai2(this, oVar, (byte) 5));
            getConnectionsManager().bindRequestToGuid(this.a6, this.classGuid);
        }
    }

    public final void Fa(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        t7 t7Var;
        int i2;
        pr5 pr5Var = this.N1;
        if (pr5Var != null && pr5Var.c0) {
            pr5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        pr5 pr5Var2 = this.O1;
        if (pr5Var2 != null && pr5Var2.c0) {
            pr5Var2.f(true);
            z = true;
        }
        if (z) {
            cm.g3(new ln1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Ld.a(true, true);
            t7 t7Var2 = this.m0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = this.j0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ou2 ou2Var = this.i0;
            if (ou2Var != null) {
                ou2Var.b(false);
            }
            if ((this.v4 == 0 || (i2 = this.j4) == 3 || i2 == 8) && (t7Var = this.n0) != null) {
                t7Var.setVisibility(0);
            }
            t7 t7Var3 = this.s0;
            if (t7Var3 != null && this.qa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.t0;
            if (r6Var2 != null && this.ra) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.o0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.p0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.u0 = true;
            vd(0, 0, -1);
            Vc(false);
        }
        if ((this.v4 == 0 || this.A4 || (i = this.j4) == 3 || i == 8) && !muc.B(this.f)) {
            if (str == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.n5 = z2;
            t7 t7Var6 = this.n0;
            if (t7Var6 != null) {
                t7Var6.G(z2);
            }
        }
        t7 t7Var7 = this.n0;
        if (t7Var7 != null) {
            t7Var7.P(str, false);
        }
        l47 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.L3 = str2;
        mediaDataController.a2(str2, this.o6, this.g7, this.classGuid, 0, this.v4, false, this.G3, this.H3, !TextUtils.isEmpty(str), this.I3);
        od(0, true);
    }

    public final void Fb(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (x5()) {
            if (!TextUtils.isEmpty(str)) {
                loa b = loa.b(str, this.o6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = d7();
                b.Q = j;
                b.L = z2;
                b.S = 0L;
                b.T = p7();
                b.V = this.B5;
                noa.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                loa g = loa.g((TLRPC.User) obj, this.o6, null, null, null, null, z, i, 0);
                g.K = d7();
                g.Q = j2;
                g.L = z2;
                g.S = 0L;
                g.T = p7();
                g.V = this.B5;
                getSendMessagesHelper().q0(g);
                j2 = 0;
            }
            K4();
        }
    }

    public final void Fc(boolean z, boolean z2) {
        ot1 ot1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.K2 != null) && this.j4 == 0 && (ot1Var = this.d0) != null && ot1Var.getAudioVideoButtonContainer() != null && this.d0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                pr5 pr5Var = this.K2;
                if (pr5Var == null) {
                    int indexOfChild = this.p1.indexOfChild(this.X);
                    if (indexOfChild != -1) {
                        pr5Var = D4(310.0f, 3, indexOfChild + 1, false);
                        this.K2 = pr5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    pr5Var.f(true);
                    return;
                }
                if (this.d0.W2) {
                    if (z2) {
                        i = 2131748975;
                    } else {
                        i = 2131748977;
                    }
                    pr5Var.v(on6.M0(i, null));
                } else {
                    pr5Var.v(on6.M0(2131748976, null));
                }
                this.K2.z(this.d0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void Fd() {
        Gd(false);
    }

    @Override
    public final l4b G() {
        return this.p1;
    }

    public final void G4(ug7 ug7Var, ug7 ug7Var2) {
        long E1 = ug7Var.E1();
        if (E1 != 0) {
            cu6 cu6Var = this.R6;
            ArrayList arrayList = (ArrayList) cu6Var.f(E1);
            if (arrayList == null) {
                arrayList = ny6.q(cu6Var, E1);
            }
            arrayList.add(ug7Var);
            if (ug7Var2 != null) {
                arrayList.remove(ug7Var2);
            }
        }
    }

    public final void G5() {
        FrameLayout frameLayout = this.i1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.X.getInputBubbleHeight() + c + cm.M(9.0f)) * (-0.5f));
        }
    }

    public final void G6(Canvas canvas) {
        float f;
        t7 t7 = t7();
        if (t7 == null) {
            return;
        }
        View view = (View) t7.getParent();
        float x = this.actionBar.getX();
        fjc fjcVar = this.q0;
        if (fjcVar != null) {
            f = fjcVar.getProgress() * this.q0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (t7.getX() + (view.getX() + (x - f))) - this.q0.getX();
        float y = (t7.getY() + (view.getY() + this.actionBar.getY())) - this.q0.getY();
        Paint paint = this.ac;
        if (paint == null) {
            paint = new Paint(1);
            this.ac = paint;
        }
        paint.setColor(j6c.p1(this.q0.getProgress(), getThemedColor(j6c.X5)));
        canvas.drawCircle((t7.getWidth() / 2.0f) + x2, (t7.getHeight() / 2.0f) + y, cm.M(23.0f), this.ac);
        canvas.save();
        canvas.translate(x2, y);
        t7.draw(canvas);
        canvas.restore();
    }

    public final void G7() {
        if (getUserConfig().p()) {
            d51.b0(this).c(on6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            eb(this.y5);
            gb(this.y5);
            return;
        }
        showDialog(new m09((e) this, 3, true));
    }

    public final void G8(int i) {
        if (i != 0) {
            cm.f3(new yn1(this, i, (byte) 6));
        } else {
            this.actionBar.setSubtitle(on6.M0(2131747802, null));
        }
    }

    public final void G9(int i, ug7 ug7Var) {
        if (i == 1) {
            TLRPC.TL_contacts_acceptContact tL_contacts_acceptContact = new TLRPC.TL_contacts_acceptContact();
            tL_contacts_acceptContact.id = getMessagesController().q1(this.f);
            getConnectionsManager().sendRequest(tL_contacts_acceptContact, new ap1(this, (byte) 2));
            return;
        }
        loa g = loa.g(getUserConfig().f(), this.o6, ug7Var, this.p4, null, null, true, 0, 0);
        g.K = d7();
        noa.B(this.currentAccount).q0(g);
        if (this.j4 == 0) {
            ha(false);
        }
        H7(false);
    }

    public final void Ga(TLRPC.User user) {
        boolean z;
        pr5 pr5Var = this.N1;
        if (pr5Var != null && pr5Var.c0) {
            pr5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        pr5 pr5Var2 = this.O1;
        if (pr5Var2 != null && pr5Var2.c0) {
            pr5Var2.f(true);
            z = true;
        }
        if (z) {
            cm.g3(new bq1(this, user, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Ld.a(true, true);
            t7 t7Var = this.m0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.j0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            ou2 ou2Var = this.i0;
            if (ou2Var != null) {
                ou2Var.b(false);
            }
            t7 t7Var2 = this.n0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.s0;
            if (t7Var3 != null && this.qa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.t0;
            if (r6Var2 != null && this.ra) {
                r6Var2.e(8);
            }
            t7 t7Var4 = this.o0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
            t7 t7Var5 = this.p0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(8);
            }
            this.u0 = true;
            vd(0, 0, -1);
            Vc(false);
            ImageView imageView = this.k3;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.l3;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        t7 t7Var6 = this.n0;
        if (t7Var6 != null) {
            this.od = true;
            this.n5 = false;
            t7Var6.G(false);
            this.od = false;
        }
        zb(null, user);
        od(0, true);
    }

    public final void Gb(int i, ArrayList arrayList, boolean z, boolean z2) {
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
                p07 p07Var = (p07) obj;
                ?? obj2 = new Object();
                if (!p07Var.b && (str2 = p07Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = p07Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = p07Var.c;
                obj2.f = p07Var.g;
                obj2.p = p07Var.d();
                obj2.o = p07Var.b;
                obj2.q = p07Var.i();
                obj2.z = p07Var.m;
                obj2.A = p07Var.P;
                CharSequence charSequence = p07Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = p07Var.n;
                obj2.j = p07Var.r;
                obj2.h = p07Var.x;
                obj2.k = p07Var.s;
                obj2.r = p07Var.L;
                obj2.x = p07Var.c();
                arrayList2.add(obj2);
                p07Var.e();
            }
            L6(((moa) arrayList2.get(0)).d, ((moa) arrayList2.get(0)).i);
            noa.W(getAccountInstance(), arrayList2, this.o6, this.I5, this.p4, null, this.G5, z2, true, null, null, z, i, 0, ((moa) arrayList2.get(0)).t, null, d7(), 0L, false, 0L, p7(), this.B5, null, false);
            K4();
            ot1 ot1Var = this.d0;
            if (ot1Var != null) {
                ot1Var.setFieldText("");
            }
        }
        if (i != 0) {
            int i4 = this.k4;
            if (i4 == -1) {
                this.k4 = 0;
            } else {
                i2 = i4;
            }
            this.k4 = arrayList.size() + i2;
            ud(true);
        }
    }

    public final boolean Gc(ug7 ug7Var) {
        if (this.j4 == 0 && ug7Var != null && ug7Var.g5()) {
            return true;
        }
        return false;
    }

    public final void Gd(boolean z) {
        Drawable mutate;
        Drawable drawable;
        r7 r7Var;
        if (this.s1 != null) {
            int i = this.j4;
            if (i == 0 || i == 8) {
                boolean p2 = getMessagesController().p2(this.o6, c(), null);
                if (z) {
                    p2 = !p2;
                }
                this.U0 = null;
                if (!dg2.e0(this.currentAccount, this.e) && !dg2.f0(this.currentAccount, this.f)) {
                    if (!muc.B(this.f) && ((!n8() || this.A4) && p2)) {
                        mutate = getThemedDrawable("drawableMuteIcon");
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231954).mutate();
                    int i2 = j6c.B6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.U0 = mutate;
                    this.R0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.s1.c(gl3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !muc.D(user)) {
                            drawable = this.s1.c(gl3.c(this.f));
                        } else {
                            drawable = null;
                        }
                    }
                }
                this.s1.j(drawable, mutate);
                if (!z && (r7Var = this.w1) != null) {
                    byte b = r7Var.m;
                    if (p2) {
                        if (b != 8) {
                            r7Var.m = (byte) 8;
                            View view = r7Var.j;
                            if (view instanceof c8) {
                                ((c8) view).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        this.w1.d(on6.M0(2131743371, null));
                        this.w1.b(2131232270);
                    } else {
                        if (b != 0) {
                            r7Var.m = (byte) 0;
                            View view2 = r7Var.j;
                            if (view2 instanceof c8) {
                                ((c8) view2).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        boolean q2 = getMessagesController().q2(this.o6, c());
                        r7 r7Var2 = this.w1;
                        if (q2) {
                            r7Var2.d(on6.M0(2131747989, null));
                            this.w1.b(2131232426);
                        } else {
                            r7Var2.d(on6.M0(2131747989, null));
                            this.w1.b(2131232380);
                        }
                    }
                }
                uf2 uf2Var = this.A1;
                if (uf2Var != null) {
                    uf2Var.e(this.o6, c(), null);
                }
            }
        }
    }

    @Override
    public final List H() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (dg2.T(this.e)) {
            arrayList.add(new ts4(on6.M0(2131751571, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = on6.M0(2131751568, null);
                } else {
                    M0 = on6.M0(2131751569, null);
                }
            } else {
                M0 = on6.M0(2131751570, null);
            }
            arrayList.add(new ts4(on6.a0(null, null, 2131751567, M0), new jp1(this, (byte) 7)));
            arrayList.add(new ts4(on6.M0(2131751566, null), new jp1(this, (byte) 8)));
        }
        if (this.f == null) {
            arrayList.add(new ts4(on6.M0(2131751576, null)));
            arrayList.add(new ts4(on6.M0(2131751575, null), 0.0f, 255.0f, new qn("", (byte) 6)));
            arrayList.add(new ts4(on6.M0(2131751574, null), 1.0f, 10.0f, new m30(this)));
        }
        return arrayList;
    }

    public final void H4() {
        if (getParentLayout() == null) {
            return;
        }
        ze0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.o6, this.bb, this.ab);
    }

    public final void H5() {
        int i;
        float f = this.Md.e;
        aq5 aq5Var = this.L1;
        int i2 = 8;
        if (aq5Var != null) {
            aq5Var.setAlpha(f);
            aq5 aq5Var2 = this.L1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            aq5Var2.setVisibility(i);
        }
        ev evVar = this.d4;
        if (evVar != null) {
            float f2 = 1.0f - f;
            evVar.setAlpha(f2);
            ev evVar2 = this.d4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            evVar2.setVisibility(i2);
        }
    }

    public final void H6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        ug7 ug7Var = this.K5;
        if (ug7Var != null && (message = ug7Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final void H7(boolean z) {
        hc(false, null, null, null, null, true, 0, null, false, 0L, null, z);
    }

    public final void H8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLRPC.TL_messages_getHistory tL_messages_getHistory = new TLRPC.TL_messages_getHistory();
                tL_messages_getHistory.peer = getMessagesController().j1(this.o6);
                tL_messages_getHistory.offset_date = this.R7 + 86400;
                tL_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tL_messages_getHistory, new lm(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(on6.M0(2131747802, null));
        }
    }

    public final void H9() {
        this.Ha = null;
        this.D0.setOnInterceptTouchListener(null);
        Nb(this.p1, true);
        ki2.e(this.currentAccount).a.clear();
    }

    public final void Ha(y56 y56Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) y56Var.H;
        uf2 uf2Var = new uf2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new yk2(this, y56Var, false, (byte) 14), getResourceProvider());
        uf2Var.e(this.o6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(uf2Var.f);
        y56Var.G0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final ei2 Hb(ug7 ug7Var) {
        if (ug7Var != null && !ug7Var.S3() && ug7Var.p4() && ug7Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(ug7Var.f1(), this.o6);
            ug7Var.I0 = true;
            if (ug7Var.T3() || (!ug7Var.k4() && !ug7Var.X4())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ug7Var);
                jd(arrayList, true);
            }
            return new ei2(this, T, ug7Var, (byte) 14);
        }
        return null;
    }

    public final void Hc(float f) {
        View view = this.B9;
        if (view instanceof bf2) {
            ((bf2) view).setSlidingOffset(f);
        } else if (view instanceof oj2) {
            ((oj2) view).setWalletSlidingOffset(f);
        }
    }

    public final void Hd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Hd(boolean):void");
    }

    @Override
    public final boolean I() {
        return false;
    }

    public final void I4(ug7 ug7Var, boolean z) {
        J4(ug7Var, z, true);
    }

    public final void I5() {
        if (this.p1 == null) {
            return;
        }
        this.Ed = Q4(false);
        this.Fd = Q4(true);
        this.X.setInputBubbleHeight(this.Ed);
        md();
        Uc();
        E5();
        B5();
        G5();
        F5();
    }

    public final fjc I6() {
        long c;
        boolean z;
        if (this.q0 == null && getParentActivity() != null && this.p1 != null) {
            fjc fjcVar = new fjc(getParentActivity(), this.currentAccount, a(), this.Ka, new cu1(this));
            this.q0 = fjcVar;
            this.p1.addView(fjcVar, zdf.c(-1.0f, -1));
        }
        fjc fjcVar2 = this.q0;
        if (fjcVar2 != null) {
            if (g8()) {
                c = k7();
            } else {
                c = c();
            }
            fjcVar2.setCurrentTopic(c);
            fjc fjcVar3 = this.q0;
            if (this.m0 != null) {
                z = true;
            } else {
                z = false;
            }
            fjcVar3.setMenuAvailable(z);
        }
        return this.q0;
    }

    public final void I7(boolean z) {
        if (this.p3.getTag() != null && !this.v3) {
            if (!this.B3 || this.x3) {
                this.p3.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.y3 = animatorSet;
                    animatorSet.setDuration(150L);
                    this.y3.playTogether(ObjectAnimator.ofFloat(this.p3, View.ALPHA, 0.0f));
                    this.y3.addListener(new bs1(this, (byte) 5));
                    this.y3.setStartDelay(this.s3);
                    this.y3.start();
                } else {
                    AnimatorSet animatorSet2 = this.y3;
                    if (animatorSet2 != null) {
                        animatorSet2.cancel();
                        this.y3 = null;
                    }
                    this.p3.setAlpha(0.0f);
                }
                this.s3 = (short) 500;
            }
        }
    }

    public final sf2 I8(Context context) {
        uf2 uf2Var = new uf2(context, this.currentAccount, this.m0.getPopupLayout().getSwipeBack(), false, new us1(this), getResourceProvider());
        this.A1 = uf2Var;
        uf2Var.e(this.o6, c(), null);
        return this.A1.f;
    }

    public final void I9() {
        TLRPC.ChatFull chatFull = this.v8;
        if (chatFull != null && !this.L5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).c4;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = g31.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    jn1 jn1Var = new jn1(this, (byte) 13);
                    jn1 jn1Var2 = new jn1(this, (byte) 14);
                    Pattern pattern = ek.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String y2 = cm.y2(null, 2131624053);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new tj((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(pyb.e(cm.M(320.0f), cm.M(127.17949f), y2)));
                    frameLayout.addView(view, zdf.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.Z = frameLayout;
                    eeVar.P0 = 0.3974359f;
                    eeVar.V = on6.M0(2131749266, null);
                    eeVar.X = cm.V2(on6.M0(2131749267, null));
                    alertDialog$Builder.j(on6.M0(2131749268, null), jn1Var);
                    alertDialog$Builder.g(on6.M0(2131752564, null), jn1Var2);
                    showDialog(eeVar);
                }
            }
        }
    }

    public final void Ia(long j) {
        int i = 0;
        if (j < 0) {
            if (j == a()) {
                this.s1.e(true, false);
            } else if (getMessagesController().n2(j)) {
                showDialog(new ns2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new zw1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.s1.e(true, false);
                return;
            }
            e m0 = nt0.m0(this.currentAccount, j);
            if (m0 != null) {
                presentFragment(m0);
                return;
            }
            Bundle i2 = ny6.i(j, "user_id");
            if (this.h != null && j == this.f.id) {
                i2.putLong("dialog_id", this.o6);
            }
            ProfileActivity profileActivity = new ProfileActivity(i2, null);
            TLRPC.User user = this.f;
            if (user != null && user.id == j) {
                i = 1;
            }
            profileActivity.Q3(i);
            presentFragment(profileActivity);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", j);
            bundle2.putBoolean("my_profile", true);
            presentFragment(new ProfileActivity(bundle2, null));
        }
    }

    public final io1 Ib(ug7 ug7Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (ug7Var != null && !ug7Var.S3() && ug7Var.p4()) {
            TLRPC.Message message = ug7Var.k;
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
                        getMessagesController().x3(this.o6, i2, ug7Var.k.random_id);
                        return null;
                    }
                    getMessagesController().y3(this.o6, ug7Var.f1(), null, i2, 0L, z2);
                    return null;
                }
                return new io1(this, ug7Var, (byte) 7);
            }
        }
        return null;
    }

    public final void Ic(ug7 ug7Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (ug7Var != null && getParentActivity() != null) {
            gh2 gh2Var = this.Ea;
            if (gh2Var != null && gh2Var.d()) {
                this.Ea.setHiddenByScroll(true);
            }
            if (this.n0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.r0) {
                    aVar.r(true);
                    this.d0.R1();
                }
            }
            TLRPC.Message message = ug7Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                tw9 tw9Var = new tw9(richMessage);
                tw9Var.N = this;
                tw9Var.r = ug7Var;
                presentFragment(tw9Var);
                return;
            }
            this.a2.getAdapter().j0 = false;
            this.d0.setVisibility(0);
            hc(true, null, ug7Var, null, null, true, 0, null, false, 0L, null, true);
            Vc(false);
            if (!z) {
                f5();
            } else {
                this.B5 = ij7.b(ug7Var.k.suggested_post);
            }
            this.d0.I1(false, false, true);
            od(0, true);
            Od(false);
            if (!z && !ug7Var.r1 && !ug7.f4(ug7Var.k) && this.j4 != 9) {
                TLRPC.TL_messages_getMessageEditData tL_messages_getMessageEditData = new TLRPC.TL_messages_getMessageEditData();
                tL_messages_getMessageEditData.peer = getMessagesController().j1(this.o6);
                tL_messages_getMessageEditData.id = ug7Var.f1();
                this.J5 = getConnectionsManager().sendRequest(tL_messages_getMessageEditData, new ap1(this, (byte) 1));
                return;
            }
            ot1 ot1Var = this.d0;
            gz1 gz1Var = ot1Var.x2;
            if (gz1Var != null) {
                gz1Var.setEnabled(true);
                ot1Var.x2.h(false);
            }
        }
    }

    public final void Id() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        r7 r7Var = this.z0;
        if (r7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && dg2.i(this.currentAccount, chat, this.u4) && (tL_forumTopic = this.u4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            r7Var.e(i);
        }
    }

    public final void J4(defpackage.ug7 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.J4(ug7, boolean, boolean):void");
    }

    public final void J5() {
        int i;
        zw1 zw1Var = this.Ja;
        if (zw1Var != null) {
            zw1Var.J5();
        }
        int M = cm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cm.m + ((int) w7(cm.M(7.0f)));
        zt1 zt1Var = this.G1;
        if (zt1Var != null) {
            i = cm.M(zt1Var.I * 35.0f);
        } else {
            i = 0;
        }
        int M2 = cm.M(a7() * 43.0f) + M + i;
        int M3 = cm.M(60.0f) + ((int) this.w.d());
        ev evVar = this.d4;
        if (evVar != null) {
            evVar.setPadding(0, M2, 0, M3);
        }
        aq5 aq5Var = this.L1;
        if (aq5Var != null) {
            aq5Var.e.setPadding(0, M2, 0, M3);
            aq5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        ld ldVar = this.c4;
        if (ldVar != null) {
            s12 s12Var = (s12) ldVar.b;
            s12Var.setFadeZoneTop(M2);
            s12Var.setFadeZoneBottom(M3);
        }
        js4 js4Var = this.u2;
        if (js4Var != null) {
            js4Var.setTranslationY(M2);
        }
        rkb rkbVar = this.v2;
        if (rkbVar != null) {
            rkbVar.a.setTranslationY(((M2 - M3) / 2.0f) + cm.M(32.0f));
        }
    }

    public final void J6() {
        wg7 wg7Var;
        ij7 ij7Var = this.B5;
        if (ij7Var != null) {
            lc(ij7Var);
            return;
        }
        TLRPC.WebPage webPage = this.b6;
        if (webPage != null) {
            mc(true, webPage, false);
            return;
        }
        ow1 ow1Var = this.G5;
        ug7 ug7Var = this.I5;
        if (ow1Var != null) {
            kc(ug7Var, ow1Var);
        } else if (ug7Var != null && ug7Var != this.p4) {
            jc(ug7Var);
        } else {
            yg7 yg7Var = this.A5;
            if (yg7Var != null && (wg7Var = yg7Var.b) != null) {
                ic(wg7Var.e);
                return;
            }
            ug7 ug7Var2 = this.K5;
            if (ug7Var2 != null) {
                hc(true, null, ug7Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                mc(false, null, true);
            }
        }
    }

    public final void J7(boolean z) {
        if (this.q3.getTag() != null && !this.w3) {
            if (!this.C3 || this.x3) {
                this.q3.setTag(null);
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.A3, 0.0f);
                    this.z3 = ofFloat;
                    ofFloat.setDuration(150L);
                    this.z3.addUpdateListener(new un1(this, (byte) 0));
                    this.z3.addListener(new bs1(this, (byte) 7));
                    this.z3.setStartDelay(this.s3);
                    this.z3.start();
                } else {
                    ValueAnimator valueAnimator = this.z3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.z3 = null;
                    }
                    this.A3 = 0.0f;
                    bd();
                }
                this.s3 = (short) 500;
            }
        }
    }

    public final void J8() {
        if (ep7.s1(this.currentAccount).p2(this.o6, c(), null)) {
            Gd(true);
            cm.g3(new d00(this, (byte) 13), 150L);
            this.m0.U(null, null);
            if (getParentActivity() != null) {
                d51.z(this, 4, 0, this.Ka).j();
                return;
            }
            return;
        }
        View view = this.w1.j;
        if (view instanceof c8) {
            ((c8) view).b();
        }
    }

    public final void J9(TLRPC.TL_game tL_game, ug7 ug7Var, String str, long j) {
        uc(tL_game, ug7Var, str, false, j);
        SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Ja(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = noa.q(1, str);
            PhotoViewer.q0().T1(null, this, this.Ka);
            ArrayList arrayList = new ArrayList();
            p07 p07Var = new p07(0, str, 0, true, 0, 0);
            p07Var.a = charSequence;
            arrayList.add(p07Var);
            if (PhotoViewer.q0().V0()) {
                PhotoViewer.q0().A(false, false);
            }
            PhotoViewer.q0().o1(arrayList, 0, 0, false, new tu1(this, q, arrayList), this);
            return;
        }
        L6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.o6;
        ug7 ug7Var = this.I5;
        ug7 ug7Var2 = this.p4;
        noa.a0(0, 0, j, 0L, 0L, p7(), accountInstance, this.G5, ug7Var, ug7Var2, this.K5, this.B5, d7(), null, null, str, null, null, null, null, true, false, false);
        K4();
    }

    public final void Jb(int i, ArrayList arrayList, boolean z) {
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
                    pj4.g(e, true);
                }
            }
            if (!g31.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String U0 = cm.U0(uri);
                if (U0 == null) {
                    String uri3 = uri.toString();
                    String o = MediaController.o(-1L, uri, "file");
                    if (o == null) {
                        bc();
                    } else {
                        str = uri3;
                        U0 = o;
                    }
                } else {
                    str = U0;
                }
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    arrayList3 = new ArrayList();
                }
                ArrayList arrayList6 = arrayList2;
                ArrayList arrayList7 = arrayList3;
                arrayList6.add(U0);
                arrayList7.add(str);
                arrayList2 = arrayList6;
                arrayList3 = arrayList7;
            }
        }
        if (arrayList2 == null && arrayList4 == null) {
            return;
        }
        M6();
        noa.U(i, this.o6, 0L, 0L, 0L, getAccountInstance(), this.G5, null, this.I5, this.p4, this.K5, null, null, d7(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        H7(false);
    }

    public final void Jc() {
        jr4 jr4Var = this.P9;
        if (jr4Var != null && !jr4Var.c) {
            jr4Var.c(false);
            try {
                this.P9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Jd() {
        TLRPC.TL_forumTopic tL_forumTopic;
        ss1 ss1Var = this.s1;
        if (ss1Var != null && (tL_forumTopic = this.u4) != null) {
            ss1Var.setTitle(tL_forumTopic.title);
        }
        Kd();
    }

    @Override
    public final void K(final p07 p07Var, final byc bycVar, final boolean z, final int i, final boolean z2, long j) {
        if (p07Var == null) {
            return;
        }
        this.Hd.a(false, true);
        ug7 ug7Var = this.K5;
        if (ug7Var != null && ug7Var.w5() && !dg2.z(this.currentAccount, 24, ug7.B0(this.K5.k))) {
            ij7 ij7Var = this.B5;
            if (ij7Var == null) {
                ij7Var = ij7.b(this.K5.k.suggested_post);
            }
            if (!afb.R(this.currentAccount, ij7Var.a)) {
                Cc(ij7Var);
                return;
            }
        }
        if (bycVar != null && bycVar.s) {
            ko1 ko1Var = new ko1(this, (byte) 15);
            this.L7 = ko1Var;
            cm.g3(ko1Var, 3000L);
        }
        L6(p07Var.a, p07Var.n);
        ek.Y(this.currentAccount, a(), 1, new yvc() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                zw1 zw1Var = zw1.this;
                ug7 ug7Var2 = zw1Var.K5;
                p07 p07Var2 = p07Var;
                byc bycVar2 = bycVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (ug7Var2 != null && ug7Var2.w5()) {
                    ij7 ij7Var2 = zw1Var.B5;
                    if (ij7Var2 == null) {
                        ij7Var2 = ij7.b(zw1Var.K5.k.suggested_post);
                    }
                    ij7 ij7Var3 = ij7Var2;
                    if (p07Var2.b) {
                        k5 accountInstance = zw1Var.getAccountInstance();
                        String str = p07Var2.I;
                        String str2 = p07Var2.g;
                        TLRPC.Photo photo = p07Var2.e;
                        long j2 = zw1Var.o6;
                        ug7 ug7Var3 = zw1Var.K5;
                        ug7 ug7Var4 = zw1Var.p4;
                        ow1 ow1Var = zw1Var.G5;
                        ArrayList arrayList = p07Var2.n;
                        int i3 = p07Var2.x;
                        boolean z5 = p07Var2.M;
                        CharSequence charSequence = p07Var2.a;
                        noa.a0(i3, i2, j2, p07Var2.y, l.longValue(), zw1Var.p7(), accountInstance, ow1Var, ug7Var3, ug7Var4, null, ij7Var3, zw1Var.d7(), bycVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (p07Var2.h != null) {
                        noa.Y(zw1Var.getAccountInstance(), p07Var2.h, p07Var2.c, null, zw1Var.o6, zw1Var.K5, zw1Var.p4, zw1Var.G5, p07Var2.n, p07Var2.r, null, p07Var2.x, null, bycVar2, z3, i2, z4, p07Var2.a, zw1Var.d7(), p07Var2.y, l.longValue(), zw1Var.p7(), ij7Var3);
                    } else if (p07Var2.I != null) {
                        noa.Y(zw1Var.getAccountInstance(), p07Var2.I, p07Var2.c, null, zw1Var.o6, zw1Var.K5, zw1Var.p4, zw1Var.G5, p07Var2.n, p07Var2.r, null, p07Var2.x, null, bycVar2, z3, i2, z4, p07Var2.a, zw1Var.d7(), p07Var2.y, l.longValue(), zw1Var.p7(), ij7Var3);
                    }
                } else if (p07Var2.b) {
                    k5 accountInstance2 = zw1Var.getAccountInstance();
                    String str3 = p07Var2.I;
                    String str4 = p07Var2.g;
                    TLRPC.Photo photo2 = p07Var2.e;
                    long j3 = zw1Var.o6;
                    ug7 ug7Var5 = zw1Var.I5;
                    ug7 ug7Var6 = zw1Var.p4;
                    ow1 ow1Var2 = zw1Var.G5;
                    ArrayList arrayList2 = p07Var2.n;
                    int i4 = p07Var2.x;
                    ug7 ug7Var7 = zw1Var.K5;
                    boolean z6 = p07Var2.M;
                    CharSequence charSequence2 = p07Var2.a;
                    noa.a0(i4, i2, j3, p07Var2.y, l.longValue(), zw1Var.p7(), accountInstance2, ow1Var2, ug7Var5, ug7Var6, ug7Var7, zw1Var.B5, zw1Var.d7(), bycVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (p07Var2.h != null) {
                    noa.Y(zw1Var.getAccountInstance(), p07Var2.h, p07Var2.c, null, zw1Var.o6, zw1Var.I5, zw1Var.p4, zw1Var.G5, p07Var2.n, p07Var2.r, null, p07Var2.x, zw1Var.K5, bycVar2, z3, i2, z4, p07Var2.a, zw1Var.d7(), p07Var2.y, l.longValue(), zw1Var.p7(), zw1Var.B5);
                } else if (p07Var2.I != null) {
                    noa.Y(zw1Var.getAccountInstance(), p07Var2.I, p07Var2.c, null, zw1Var.o6, zw1Var.I5, zw1Var.p4, zw1Var.G5, p07Var2.n, p07Var2.r, null, p07Var2.x, zw1Var.K5, bycVar2, z3, i2, z4, p07Var2.a, zw1Var.d7(), p07Var2.y, l.longValue(), zw1Var.p7(), zw1Var.B5);
                }
                zw1Var.K4();
            }
        }, j);
    }

    public final void K4() {
        this.B5 = null;
        if (this.v4 == 0 || this.A4) {
            if (this.A4) {
                this.I5 = this.p4;
            } else {
                this.I5 = null;
            }
            this.G5 = null;
            ot1 ot1Var = this.d0;
            if (ot1Var != null) {
                ot1Var.a2(null, null, null);
            }
        }
        H7(false);
        if (this.j4 == 0) {
            getMediaDataController().F(this.o6, this.v4, true);
        }
    }

    public final void K5() {
        int i;
        float f = (1.0f - this.Kd.e) * (1.0f - this.Id.e);
        this.B1.setTranslationX((1.0f - f) * cm.M(80.0f));
        this.B1.setAlpha(f);
        e22 e22Var = this.B1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        e22Var.setVisibility(i);
    }

    public final void K7(boolean z) {
        if (!z) {
            pr5 pr5Var = this.E2;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            pr5 pr5Var2 = this.y2;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
            }
            pr5 pr5Var3 = this.A2;
            if (pr5Var3 != null) {
                pr5Var3.f(true);
            }
        }
        pr5 pr5Var4 = this.D2;
        if (pr5Var4 != null) {
            pr5Var4.f(true);
        }
        pr5 pr5Var5 = this.C2;
        if (pr5Var5 != null) {
            pr5Var5.f(true);
        }
        pr5 pr5Var6 = this.L2;
        if (pr5Var6 != null) {
            pr5Var6.f(true);
        }
        pr5 pr5Var7 = this.M2;
        if (pr5Var7 != null) {
            pr5Var7.f(true);
        }
        pr5 pr5Var8 = this.F2;
        if (pr5Var8 != null) {
            pr5Var8.f(true);
        }
        pr5 pr5Var9 = this.G2;
        if (pr5Var9 != null) {
            pr5Var9.f(true);
        }
        v7d v7dVar = this.N2;
        if (v7dVar != null) {
            v7dVar.f(true);
        }
        pr5 pr5Var10 = this.b1;
        if (pr5Var10 != null) {
            pr5Var10.f(true);
        }
        pr5 pr5Var11 = this.d1;
        if (pr5Var11 != null) {
            pr5Var11.f(true);
        }
        pr5 pr5Var12 = this.c1;
        if (pr5Var12 != null) {
            pr5Var12.f(true);
        }
    }

    public final void K8() {
        if (this.p3.getAlpha() != 0.0f && !this.actionBar.B() && !f8()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.p3.getCustomDate() * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            calendar.clear();
            calendar.set(i, i2, i3);
            p8((int) (calendar.getTime().getTime() / 1000));
        }
    }

    public final void K9(int i) {
        this.actionBar.getActionBarMenuOnItemClick().b(i);
    }

    public final void Ka() {
        this.j6 = true;
        this.fragmentBeginToShow = true;
        this.Ba = null;
        this.p1.invalidate();
        this.p1.setSkipBackgroundDrawing(false);
        this.ya = false;
        this.fragmentView.setAlpha(1.0f);
        this.s1.setTranslationY(0.0f);
        this.s1.getAvatarImageView().setScaleX(1.0f);
        this.s1.getAvatarImageView().setScaleY(1.0f);
        this.s1.getAvatarImageView().setAlpha(1.0f);
    }

    public final void Kb(ug7 ug7Var, bf2 bf2Var, int i, boolean z) {
        boolean z2;
        pg7 y7 = y7(ug7Var);
        boolean z3 = false;
        if (y7 != null) {
            ArrayList arrayList = y7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.r6[i].indexOfKey(((ug7) arrayList.get(i2)).f1()) < 0) {
                        break;
                    }
                    i2++;
                } else {
                    y7 = null;
                    break;
                }
            }
        }
        if (y7 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        bf2Var.setDrawSelectionBackground(z2);
        if (y7 == null) {
            z3 = true;
        }
        bf2Var.s3(true, z3, z);
    }

    public final void Kc() {
        long j;
        d00 d00Var = this.q8;
        if (d00Var != null) {
            cm.r(d00Var);
        }
        d00 d00Var2 = new d00(this, (byte) 7);
        this.q8 = d00Var2;
        if (this.l8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        cm.g3(d00Var2, j);
    }

    public final void Kd() {
        ss1 ss1Var;
        ss1 ss1Var2;
        if (muc.w(this.f) && (ss1Var2 = this.s1) != null) {
            ss1Var2.getAvatarImageView().setVisibility(0);
            this.s1.b();
        } else if (this.u4 != null && (ss1Var = this.s1) != null) {
            ss1Var.getAvatarImageView().setVisibility(0);
            lw4.p(this.s1.getAvatarImageView(), this.u4, true, true, this.Ka);
        }
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        boolean z;
        int i2;
        int i3;
        s12 s12Var;
        if (i == 0) {
            la();
            return;
        }
        int i4 = 2;
        int i5 = 4;
        boolean z2 = true;
        int i6 = 0;
        if (i == 1) {
            View view = this.Y;
            if (view != null) {
                view.setAlpha(f);
                View view2 = this.Y;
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
            xs1 xs1Var = this.D0;
            if (xs1Var != null && xs1Var.getLayerType() != i4) {
                this.D0.setLayerType(i4, null);
            }
            if (Build.VERSION.SDK_INT < 28 && (s12Var = this.c0) != null && s12Var.getLayerType() != i4) {
                this.c0.setLayerType(i4, null);
            }
        } else if (i == 2) {
            la();
            K5();
            lw8 lw8Var = this.Rd;
            if (lw8Var != null) {
                lw8Var.setAnimatedVisibility(this.Id.e);
            }
        } else {
            int i7 = 8;
            if (i == 3) {
                fo0 fo0Var = this.Jd;
                float f3 = 1.0f - fo0Var.e;
                this.e1.setAlpha(f3);
                f22 f22Var = this.e1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                f22Var.setVisibility(i3);
                float f4 = 1.0f - fo0Var.e;
                ekc ekcVar = this.j2;
                if (ekcVar != null) {
                    ekcVar.setAlpha(f4);
                    ekc ekcVar2 = this.j2;
                    if (f4 <= 0.0f) {
                        i6 = 8;
                    }
                    ekcVar2.setVisibility(i6);
                }
            } else if (i == 4) {
                ld ldVar = this.c4;
                fo0 fo0Var2 = this.Kd;
                if (ldVar != null) {
                    float f5 = fo0Var2.e;
                    ldVar.setAlpha(f5);
                    ld ldVar2 = this.c4;
                    if (f5 > 0.0f) {
                        i7 = 0;
                    }
                    ldVar2.setVisibility(i7);
                }
                if (fo0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                s12 s12Var2 = this.c0;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                s12Var2.setVisibility(i2);
                D5();
                if (fo0Var2.e >= 1.0f) {
                    z2 = false;
                }
                xs1 xs1Var2 = this.D0;
                if (z2) {
                    i5 = 0;
                }
                xs1Var2.setVisibility(i5);
                K5();
                N5();
                M5();
                this.glassEngine.g();
            } else if (i == 5) {
                C5();
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.setSearchFactor(f);
                }
            } else if (i == 6) {
                H5();
            }
        }
    }

    public final void L4(ug7 ug7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ka, getParentActivity());
        String M0 = on6.M0(2131689472, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        if (ug7Var.D == 3) {
            eeVar.X = on6.M0(2131747788, null);
        } else {
            eeVar.X = on6.a0("NoHandleAppInstalled", null, 2131747815, ug7Var.F0().mime_type);
        }
        showDialog(eeVar);
    }

    public final void L5() {
        zw1 zw1Var = this.Ja;
        if (zw1Var != null) {
            zw1Var.L5();
        }
        float f = 0.0f;
        if (!this.vb) {
            f = cm.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float w7 = w7(cm.M(7.0f)) + f;
        if (this.j2 != null) {
            w7 += x7(akc.a);
        }
        if (this.G1 != null) {
            w7 += cm.M(35.0f) * this.G1.I;
        }
        this.c0.setFadeZoneTop((int) ((a7() * cm.M(43.0f)) + w7));
    }

    public final void L6(CharSequence charSequence, ArrayList arrayList) {
        if (this.K5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            ug7 ug7Var = this.K5;
            if (!isEmpty) {
                ug7Var.y1 = charSequence;
                ug7Var.z1 = arrayList;
            } else if (ug7Var.K3()) {
                ug7 ug7Var2 = this.K5;
                ug7Var2.y1 = "";
                ug7Var2.z1 = new ArrayList();
            } else {
                ot1 ot1Var = this.d0;
                if (ot1Var != null) {
                    this.K5.y1 = ot1Var.getFieldText();
                    ug7 ug7Var3 = this.K5;
                    if (ug7Var3.y1 == null && !TextUtils.isEmpty(ug7Var3.k.message)) {
                        this.K5.y1 = "";
                    }
                }
            }
        }
    }

    public final void L7() {
        ValueAnimator valueAnimator = this.hc;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        hn1 hn1Var = this.r3;
        if (hn1Var != null && hn1Var.getTag() != null) {
            this.r3.setTag(null);
            hn1 hn1Var2 = this.r3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new qn1(this, hn1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, hn1Var2, (byte) 8));
            ofFloat.setDuration(150L);
            this.hc = ofFloat;
            ofFloat.start();
        }
    }

    public final void L8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        noa.B(this.currentAccount).t0(tL_document, str, this.o6, this.I5, this.p4, null, this.G5, null, z, i, 0, false, obj, d7(), 0L, p7(), this.B5);
    }

    public final void L9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.o6;
        xw1 xw1Var = this.Ka;
        int i4 = cd2.M;
        jz0 jz0Var = new jz0(1, (f6c) xw1Var, (Context) parentActivity, false);
        jz0Var.G(j6c.b5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624095, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cm.M(80.0f);
        int i5 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.u0(i5, xw1Var));
        i7c M2 = m7c.M(i5);
        imageView.setBackground(H);
        m7c.j(imageView, H, M2, null, xw1Var);
        linearLayout.addView((View) imageView, zdf.t(80, 80, 1, 0, 16, 0, 16));
        boolean N3 = ep7.s1(i3).N3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        int i6 = j6c.d5;
        m7c.X(textView, i6, xw1Var);
        textView.setTextSize(1, 20.0f);
        if (N3) {
            i = 2131746644;
        } else {
            i = 2131746645;
        }
        textView.setText(on6.M0(i, null));
        linearLayout.addView(textView, zdf.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        m7c.X(textView2, i6, xw1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = muc.k(ep7.s1(i3).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (N3) {
            i2 = 2131746642;
        } else {
            i2 = 2131746643;
        }
        le9.r(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, zdf.t(-1, -2, 1, 12, 9, 12, 19));
        if (!N3) {
            d09 d09Var = new d09(xw1Var, parentActivity, true);
            d09Var.setOnClickListener(new mh(jz0Var, (byte) 4));
            d09Var.c(on6.M0(2131746646, null), false, false);
            linearLayout.addView(d09Var, zdf.t(-1, 48, 1, 0, 0, 0, 4));
        }
        jz0Var.Q = linearLayout;
        jz0Var.show();
    }

    public final void La(long j, boolean z) {
        if (this.j2 != null && muc.w(this.f)) {
            this.j2.setAllTopicsHidden(true);
        }
        this.h6.put(j, 1);
        o6();
        UndoView undoView = this.Q3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.o6, 0, new vp1(this, j, z), new wp0(this, j, (byte) 2));
        this.G0.J(false);
    }

    public final void Lb(SpannableStringBuilder spannableStringBuilder, String str) {
        boolean z;
        float f;
        String str2 = this.Db;
        if (str2 != null && !str2.equals(str) && this.H0.isAttachedToWindow() && this.H0.getMeasuredWidth() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.Eb = this.Db;
        this.Db = str;
        tt1 tt1Var = this.H0;
        if (z) {
            i83 i83Var = i83.h;
            tt1Var.R = (short) 320;
            tt1Var.S = i83Var;
            tt1Var.T = 12.0f;
            tt1Var.setRollChangedWords(!"add_chats".equals(str));
            tt1 tt1Var2 = this.H0;
            if ("add_chats".equals(this.Eb)) {
                f = 0.6f;
            } else {
                f = 1.0f;
            }
            tt1Var2.setReplaceOutEnd(f);
            this.H0.a(spannableStringBuilder, true);
            this.H0.setRollChangedWords(false);
            return;
        }
        tt1Var.setText(spannableStringBuilder);
    }

    public final void Lc(int i) {
        int i2;
        boolean z;
        if (!this.vb && (i2 = i - this.G0.N) >= 0) {
            ArrayList arrayList = this.P6;
            if (i2 < arrayList.size()) {
                ug7 ug7Var = (ug7) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.r6;
                if (sparseArrayArr[0].get(ug7Var.f1(), null) == null && sparseArrayArr[1].get(ug7Var.f1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (ug7) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (ug7) sparseArrayArr[1].valueAt(i4));
                }
                bn9 bn9Var = this.D0;
                w84 w84Var = new w84(this, z, sparseArray);
                if (!bn9Var.f2) {
                    bn9Var.o2 = new int[2];
                    bn9Var.v1(bn9Var, true);
                    bn9Var.j2 = w84Var;
                    bn9Var.f2 = true;
                    bn9Var.i2 = i;
                    bn9Var.h2 = i;
                }
            }
        }
    }

    public final void Ld() {
        boolean z;
        int i;
        float f;
        org.telegram.ui.ActionBar.a aVar;
        if (this.p0 == null) {
            return;
        }
        int i2 = 0;
        if (o8() && !this.u0 && ((aVar = this.actionBar) == null || !aVar.B())) {
            z = true;
        } else {
            z = false;
        }
        t7 t7Var = this.p0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        t7Var.setVisibility(i);
        t7 t7Var2 = this.m0;
        if (t7Var2 != null && (t7Var2.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = this.m0.getLayoutParams();
            if (!z) {
                i2 = cm.M(48.0f);
            }
            if (layoutParams.width != i2) {
                layoutParams.width = i2;
                this.m0.setLayoutParams(layoutParams);
            }
            t7 t7Var3 = this.m0;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            t7Var3.setAlpha(f);
            this.m0.setClickable(!z);
        }
        Cd();
    }

    public final void M4() {
        long j;
        jg2 jg2Var = this.va;
        if (jg2Var != null) {
            if (this.A4) {
                if (jg2Var.L != null) {
                    if (getParentLayout() != null) {
                        ze0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.u4, this.o6, this.bb, this.ab);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.va.L;
                    long j2 = this.o6;
                    int i = this.ab;
                    int i2 = this.bb;
                    if (getParentLayout() != null) {
                        ze0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.va.a);
                    bundle.putInt("dialog_filter_id", this.va.b);
                    bundle.putBoolean("pulled", true);
                    zw1 g = lw4.g(this, -this.o6, this.va.L, 0, bundle);
                    g.xa = true;
                    ae = true;
                    presentFragment(g, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = jg2Var.K;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                H4();
                jg2 jg2Var2 = this.va;
                TLRPC.Chat chat3 = jg2Var2.K;
                long j4 = jg2Var2.d0;
                int i3 = jg2Var2.a;
                int i4 = jg2Var2.b;
                if (getParentLayout() != null) {
                    ze0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
                }
                Bundle bundle2 = new Bundle();
                TLRPC.Chat chat4 = this.va.K;
                if (chat4 != null) {
                    j3 = chat4.id;
                }
                bundle2.putLong("chat_id", j3);
                bundle2.putInt("dialog_folder_id", this.va.a);
                bundle2.putInt("dialog_filter_id", this.va.b);
                bundle2.putBoolean("pulled", true);
                ep7.s1(this.currentAccount).c4.edit().remove("diditem" + this.va.d0).apply();
                zw1 zw1Var = new zw1(bundle2);
                ArrayList arrayList = this.gc;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.gc;
                    zw1Var.gc = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                zw1Var.xa = true;
                ae = true;
                presentFragment(zw1Var, true);
            }
        }
    }

    public final void M5() {
        if (this.e1 != null) {
            this.e1.setPadding(cm.M(7.0f) + ((int) ((1.0f - a7()) * (1.0f - this.Kd.e) * s7())), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
        }
    }

    public final void M6() {
        CharSequence charSequence;
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            charSequence = ot1Var.getFieldText();
        } else {
            charSequence = null;
        }
        L6(charSequence, null);
    }

    public final boolean M7(boolean z) {
        lu1 lu1Var;
        lu1 lu1Var2 = this.P2;
        if (lu1Var2 == null || lu1Var2.getTag() != null) {
            return false;
        }
        f22 f22Var = this.e1;
        if (f22Var != null && (lu1Var = this.P2) != null) {
            f22Var.j(lu1Var, false, z);
        }
        int i = 0;
        while (true) {
            AnimatorSet[] animatorSetArr = this.Z2;
            if (i < animatorSetArr.length) {
                AnimatorSet animatorSet = animatorSetArr[i];
                if (animatorSet != null) {
                    animatorSet.cancel();
                    animatorSetArr[i] = null;
                }
                i++;
            } else {
                this.S2 = false;
                this.P2.setTag(1);
                return true;
            }
        }
    }

    public final void M8(int i, View view) {
        cn cnVar;
        TLRPC.User user;
        char c;
        rt1 rt1Var;
        rt1 rt1Var2;
        if (i != 0) {
            pd7 adapter = this.a2.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.a2.getAdapter().J(i2);
            int i3 = this.a2.getAdapter().b0;
            int i4 = this.a2.getAdapter().c0;
            if (this.a2.getAdapter().J != null && i2 == 1) {
                this.d0.A1(i3, i4, this.a2.getAdapter().J + "@" + dg2.K(this.e, false) + " ", false);
            } else if (this.a2.getAdapter().J != null && i2 == 0) {
                this.d0.A1(i3, i4, y40.k(new StringBuilder(), this.a2.getAdapter().J, " "), false);
            } else if (J instanceof ah9) {
                if (!getUserConfig().p()) {
                    showDialog(new m09(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                ah9 ah9Var = (ah9) J;
                ek.X(this.currentAccount, this.o6, Math.max(1, ah9Var.a()), new x0(this, ah9Var, (byte) 19));
            } else {
                qg7 qg7Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.j4 != 0 || !w5(view)) {
                        if (view instanceof mkb) {
                            qg7Var = ((mkb) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        ek.X(this.currentAccount, a(), 1, new ew0(this, tL_document, ug7.U(tL_document), this.a2.getAdapter().L(i2), qg7Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.F3 && (rt1Var2 = this.j3) != null && rt1Var2.getVisibility() == 0) {
                        zb(chat, null);
                        return;
                    }
                    String K = dg2.K(chat, false);
                    if (K != null) {
                        this.d0.A1(i3, i4, ny6.m("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.F3 && (rt1Var = this.j3) != null && rt1Var.getVisibility() == 0) {
                        zb(null, user2);
                    } else if (muc.p(user2) != null) {
                        this.d0.A1(i3, i4, "@" + muc.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(nk4.q(muc.k(user2, false), " "));
                        spannableString.setSpan(new grc(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.d0.A1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof md7) {
                    if (this.a2.getAdapter().N != null && this.j4 != 1) {
                        md7 md7Var = (md7) J;
                        loa b = loa.b(md7Var.a, this.o6, this.I5, this.p4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = d7();
                        b.Z = md7Var.b;
                        b.T = p7();
                        b.V = this.B5;
                        getSendMessagesHelper().q0(b);
                        this.d0.setFieldText("");
                        H7(false);
                    }
                } else if (J instanceof String) {
                    if (this.a2.getAdapter().N != null) {
                        if (this.j4 == 1) {
                            ek.I(getParentActivity(), this.o6, new g21(this, (String) J, (byte) 12), this.Ka);
                            return;
                        } else if (!w5(view)) {
                            ek.X(this.currentAccount, this.o6, 1, new x0(this, (String) J, (byte) 20));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.d0.A1(i3, i4, J + " ", false);
                } else if (J instanceof TLRPC.BotInlineResult) {
                    if (this.d0.getFieldText() != null) {
                        if (this.j4 == 1 || !w5(view)) {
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
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ka, getParentActivity());
                                    String M0 = on6.M0(2131745194, null);
                                    ee eeVar = alertDialog$Builder.a;
                                    eeVar.V = M0;
                                    if (c == 1) {
                                        eeVar.X = on6.M0(2131750402, null);
                                    } else {
                                        eeVar.X = on6.M0(2131748788, null);
                                    }
                                    alertDialog$Builder.g(on6.M0(2131747437, null), null);
                                    showDialog(eeVar);
                                    return;
                                }
                            }
                            if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                                ArrayList arrayList = new ArrayList(this.a2.getAdapter().V);
                                this.ob = arrayList;
                                PhotoViewer.q0().T1(null, this, this.Ka);
                                PhotoViewer.q0().o1(arrayList, this.a2.getAdapter().M(i2), 3, false, this.pb, this);
                                return;
                            }
                            ek.X(this.currentAccount, a(), 1, new x0(this, botInlineResult, (byte) 21));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    bl1 bl1Var = new bl1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 8);
                    if (this.kc) {
                        bl1Var.run();
                    } else {
                        qid.a(getParentActivity(), new x0(this, bl1Var, (byte) 24), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    gt1 gt1Var = this.a2;
                    if (gt1Var != null && (user = gt1Var.getAdapter().A0) != null) {
                        this.d0.setFieldText("");
                        long j = this.o6;
                        if (j == user.id) {
                            this.B8 = j;
                            getMessagesController().N4(tL_inlineBotSwitchPM.start_param, this.f);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        bundle.putString("inline_query", tL_inlineBotSwitchPM.start_param);
                        bundle.putLong("inline_return", this.o6);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new zw1(bundle));
                        }
                    }
                } else if (J instanceof h47) {
                    String str = ((h47) J).a;
                    ot1 ot1Var = this.d0;
                    ot1Var.a0();
                    ot1Var.Y0.d(str);
                    if (str != null && str.startsWith("animated_")) {
                        try {
                            try {
                                fontMetricsInt = this.d0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                pj4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = rm.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(ug7.U(e2));
                            if (e2 != null) {
                                cnVar = new cn(e2, fontMetricsInt);
                            } else {
                                cnVar = new cn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(cnVar, 0, spannableString2.length(), 33);
                            this.d0.A1(i3, i4, spannableString2, false);
                        } catch (Exception unused) {
                            this.d0.A1(i3, i4, str, true);
                        }
                    } else {
                        this.d0.A1(i3, i4, str, true);
                    }
                    this.a2.o(false);
                }
            }
        }
    }

    public final void M9(long j) {
        if (afb.v(this.currentAccount, false).m().amount < j) {
            new ugb(getParentActivity(), getResourceProvider(), j, 13, gl3.s(a()), new jp1(this, (byte) 3), a()).show();
        } else {
            new vgb(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Ma() {
        if (this.Y4.size() != 1 || this.q4 == null || ((Integer) this.Y4.get(0)).intValue() != this.q4.f1()) {
            return false;
        }
        return true;
    }

    public final void Mb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Ka != null && this.Ia == null) {
            r7c c = r7c.c(chatTheme);
            ki2 e = ki2.e(this.currentAccount);
            e.q(this.o6, r7c.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                a54 g = e.g(c);
                if (g == null) {
                    g = new a54(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.k();
                    g.m(this.currentAccount);
                }
                a54 a54Var = g;
                xw1 xw1Var = this.Ka;
                TLRPC.WallPaper wallPaper = xw1Var.g;
                if (this.k6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xw1Var.r(a54Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                jn1 jn1Var = new jn1(this, (byte) 22);
                String str = c.b;
                if (c.b()) {
                    jn1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    a54 a54Var2 = (a54) e.e.get(str);
                    if (a54Var2 != null) {
                        a54Var2.k();
                        jn1Var.onComplete(a54Var2);
                    } else {
                        jn1Var.onComplete(null);
                    }
                } else {
                    e.o(new ii2(c, jn1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.o6);
            xw1 xw1Var2 = this.Ka;
            a54 a54Var3 = xw1Var2.f;
            if (this.k6 != 0) {
                z = true;
            } else {
                z = false;
            }
            xw1Var2.r(a54Var3, c2, z, null, false);
        }
    }

    public final void Mc() {
        cm.e0(this.D0, new va((byte) 2, this, V7()));
    }

    public final void Md() {
        int i;
        r7 r7Var = this.r0;
        if (r7Var == null) {
            return;
        }
        if (getMessagesController().o4.z(a()) && getMessagesController().o4.t(a())) {
            i = 0;
        } else {
            i = 8;
        }
        r7Var.e(i);
    }

    public final void N4(boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.N4(boolean, boolean):void");
    }

    public final void N5() {
        float f = this.Z9;
        zt1 zt1Var = this.G1;
        if (zt1Var != null) {
            zt1Var.setTranslationY(f);
            f += cm.M(35.0f) * this.G1.I;
        }
        lt1 lt1Var = this.H1;
        if (lt1Var != null) {
            lt1Var.setTranslationY(f);
        }
        float a7 = (a7() * cm.M(43.0f)) + f;
        ekc ekcVar = this.j2;
        akc akcVar = akc.a;
        if (ekcVar != null) {
            ekcVar.setSideMenuBackgroundMarginTop((a7() * w7(cm.M(7.0f))) + a7);
            float x7 = x7(akcVar);
            float a = l7f.a(this.Kd.e);
            float a72 = a7();
            a7 += l7f.a(Math.min(dff.a(l7f.a(a), 0.0f, 1.0f), dff.a(l7f.a(a72), 0.0f, 1.0f))) * x7;
        }
        f22 f22Var = this.e1;
        if (f22Var != null) {
            f22Var.setTranslationY((a7 - cm.M(5.0f)) - (a7() * x7(akcVar)));
        }
    }

    public final void N6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.v8 != null && !dg2.r0(chat) && !this.e.creator) {
            TLRPC.ChatFull chatFull = this.v8;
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
                int size = this.v8.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant2 = this.v8.participants.participants.get(i);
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

    public final void N7() {
        fu1 fu1Var = this.cc;
        if (fu1Var == null) {
            return;
        }
        this.cc = null;
        fu1Var.b();
        if (fu1Var.getReactionsWindow() != null && fu1Var.getReactionsWindow().a != null) {
            fu1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        fu1Var.animate().alpha(0.01f).translationY(-cm.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new bl1(this, fu1Var, (byte) 19)).setDuration(180L).start();
    }

    public final void N8(int i) {
        if (this.j4 == 7) {
            Object E = this.e4.E(i);
            if (i == 0) {
                this.e4.getClass();
            }
            if (E instanceof ug7) {
                ya((ug7) E);
            }
        } else if (this.I3 != null) {
            if (i >= 0 && i < getMediaDataController().c1.size()) {
                ug7 ug7Var = (ug7) getMediaDataController().c1.get(i);
                this.J3 = false;
                Qb(false, true, false);
                l47 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.c1.size()) {
                        mediaDataController.i1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                vd(getMediaDataController().e0(), getMediaDataController().i1, getMediaDataController().k0());
                cm.f3(new io1(this, ug7Var, (byte) 1));
            }
        } else {
            l47 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.c1;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.i1 = i;
                ug7 ug7Var2 = (ug7) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(v18.J0, Integer.valueOf(i2), Integer.valueOf(ug7Var2.f1()), Integer.valueOf(mediaDataController2.e0()), Long.valueOf(ug7.B0(ug7Var2.k)), Integer.valueOf(mediaDataController2.i1), Integer.valueOf(mediaDataController2.k0()), Boolean.TRUE);
            }
            tc(false);
        }
    }

    public final void N9(long j) {
        if (afb.v(this.currentAccount, false).m().amount < j) {
            new ugb(getParentActivity(), getResourceProvider(), j, 13, gl3.s(a()), new jp1(this, (byte) 3), a()).show();
        } else {
            new vgb(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Na() {
        bf2 bf2Var;
        this.Id.a(false, true);
        lw8 lw8Var = this.Rd;
        if (lw8Var != null && (bf2Var = lw8Var.n) != null && bf2Var.getDelegate() != null) {
            lw8Var.n.getDelegate().k1(lw8Var.n, false);
        }
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            ot1Var.I1(true, true, false);
            this.d0.G8 = null;
        }
    }

    public final void Nb(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Nb(viewGroup.getChildAt(i), z);
            }
        }
        if (view != this.D0 && view != this.p1) {
            view.setEnabled(z);
        }
    }

    public final void Nc(boolean z) {
        if (!getMessagesController().p2(this.o6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.o6, c(), true);
                return;
            }
            jz0 C = ek.C(this.o6, c(), this.Ka, this);
            boolean b8 = b8();
            C.j0 = b8;
            C.h = b8;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.o6, c(), false);
        if (!z) {
            d51.z(this, 4, 0, this.Ka).j();
        }
    }

    public final void Nd(zvc zvcVar) {
        int i;
        int i2;
        xs1 xs1Var = this.D0;
        if (xs1Var != null) {
            if (!this.U4 && this.f8 != null) {
                int childCount = xs1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.D0.getChildAt(i3);
                    if (childAt instanceof bf2) {
                        ug7 messageObject = ((bf2) childAt).getMessageObject();
                        ug7 ug7Var = this.f8;
                        if (messageObject == ug7Var) {
                            ArrayList arrayList = this.P6;
                            if (arrayList.indexOf(ug7Var) >= 0) {
                                i = arrayList.indexOf(this.f8) + this.G0.N;
                                i2 = n7(childAt);
                            }
                        }
                    }
                    i3++;
                }
            }
            i = -1;
            i2 = 0;
            int childCount2 = this.D0.getChildCount();
            ot1 ot1Var = this.d0;
            if (ot1Var != null) {
                ot1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.D0.getChildAt(i4);
                if (childAt2 instanceof bf2) {
                    bf2 bf2Var = (bf2) childAt2;
                    ug7 messageObject2 = bf2Var.getMessageObject();
                    if (((Boolean) zvcVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        bf2Var.D3(messageObject2, bf2Var.getCurrentMessagesGroup(), bf2Var.M2(), bf2Var.N2(), bf2Var.D2(), bf2Var.H2());
                        iv1 iv1Var = this.G0;
                        this.D0.getClass();
                        iv1Var.L(RecyclerView.U(bf2Var));
                    }
                }
            }
            if (i != -1) {
                this.F0.g1(i, i2);
            }
        }
    }

    @Override
    public final boolean O() {
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            if (!ot1Var.y7) {
                i12 i12Var = ot1Var.d2;
                if (i12Var != null && i12Var.isShown()) {
                    return true;
                }
                return false;
            }
            ot1Var.m8 = SystemClock.uptimeMillis();
            ot1Var.n8 = true;
            if (SystemClock.uptimeMillis() - ot1Var.p8 > 500) {
                ot1Var.e3();
            }
            ei9 ei9Var = ot1Var.k1;
            if (ei9Var != null) {
                ei9Var.setAlpha(0.0f);
            }
            dd2 H0 = ot1Var.H0();
            if (H0 != null) {
                H0.setInputBubbleExtraAlpha(1.0f);
            }
            ot1Var.Z7 = 1.0f;
            ValueAnimator valueAnimator = ot1Var.a8;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (ot1Var.J7 != null) {
                ot1Var.f3(1000L);
            }
            try {
                ot1Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            ot1Var.invalidate();
            return true;
        }
        return false;
    }

    public final boolean O4() {
        if (!dg2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!muc.w(user) || !user.bot_forum_sidebar) {
                if (!muc.w(this.f) && !dg2.a(this.e)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void O5() {
        ArrayList arrayList;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i;
        ug7 ug7Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.Q6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            cu6 cu6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.P6;
                if (i3 >= size) {
                    break;
                }
                ug7 ug7Var2 = (ug7) sparseArray.valueAt(i3);
                if (ug7Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(ug7Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = ug7Var2.C.k.fwd_from) != null && ug7.C1(messageFwdHeader.saved_from_peer) == this.o6 && (i = ug7Var2.C.k.fwd_from.channel_post) != 0 && (ug7Var = (ug7) this.J6[i2].get(i)) != null && (messageReplies = ug7Var.k.replies) != null) {
                        messageReplies.replies++;
                        ug7Var.k1 = true;
                        TLRPC.Message message = ug7Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (ug7.C1(ug7Var.k.replies.recent_repliers.get(i4)) == ug7.C1(peer)) {
                                ug7Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        ug7Var.k.replies.recent_repliers.add(i2, peer);
                        if (!ug7Var2.S3()) {
                            ug7Var.k.replies.max_id = ug7Var2.f1();
                        }
                        sr7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int f1 = ug7Var.f1();
                        TLRPC.MessageReplies messageReplies2 = ug7Var.k.replies;
                        messagesStorage.a.b(new pp7(messagesStorage, f1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (ug7Var.E2()) {
                            pg7 pg7Var = (pg7) this.S6.f(ug7Var.d1());
                            if (pg7Var != null) {
                                ArrayList arrayList4 = pg7Var.d;
                                if (cu6Var == null) {
                                    cu6Var = new cu6();
                                }
                                cu6Var.k(pg7Var.a, pg7Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((ug7) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.G0 != null && (indexOf = arrayList.indexOf(ug7Var)) >= 0) {
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(Integer.valueOf(indexOf + this.G0.N));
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
            if (this.G0 != null) {
                if (cu6Var != null) {
                    int m = cu6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        pg7 pg7Var2 = (pg7) cu6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((ug7) y40.g(1, pg7Var2.d));
                        if (indexOf2 >= 0) {
                            iv1 iv1Var = this.G0;
                            if (!iv1Var.R) {
                                iv1Var.m(indexOf2 + iv1Var.N, pg7Var2.d.size());
                            }
                        }
                    }
                }
                if (arrayList3 != null && !this.G0.R) {
                    int size5 = arrayList3.size();
                    for (int i8 = 0; i8 < size5; i8++) {
                        this.G0.g(((Integer) arrayList3.get(i8)).intValue());
                    }
                }
            }
        }
    }

    public final void O6(defpackage.ug7 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.O6(ug7, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void O7() {
        UndoView undoView = this.Q3;
        if (undoView != null) {
            undoView.d(0, true);
        }
        w41 w41Var = this.S3;
        if (w41Var != null) {
            w41Var.c(0L, false);
        }
        ku1 ku1Var = this.R3;
        if (ku1Var != null) {
            ku1Var.d(0, true);
        }
    }

    public final void O8(boolean[] zArr, Context context) {
        ug7 ug7Var;
        ug7 ug7Var2 = this.I5;
        if (ug7Var2 == null || !ug7.h3(ug7Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.tc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.o6;
                ij7 ij7Var = this.B5;
                if (ij7Var == null) {
                    ij7Var = ij7.a();
                }
                new hj7(context, i, j, ij7Var, this, getResourceProvider(), 0, new kn1(this, (byte) 2)).show();
            } else if (b == 1 && (ug7Var = this.K5) != null) {
                if (ug7Var.w5() && !z) {
                    ij7 ij7Var2 = this.B5;
                    if (ij7Var2 == null) {
                        ij7Var2 = ij7.a();
                    }
                    Cc(ij7Var2);
                } else if (this.K5.t() && this.J5 == 0) {
                    if (this.b2 == null) {
                        Y5();
                    }
                    this.b2.U0(-1, this.K5);
                    qa();
                } else {
                    l(this.K5.f1(), 0, true, 0, true, 0);
                }
            } else if (this.A5 != null) {
                if (b == 2) {
                    if (!gl3.B(this.o6) && !this.A5.u && this.j4 != 5) {
                        boolean z2 = hwa.a;
                        SharedPreferences.Editor edit = ep7.e1().edit();
                        hwa.P = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        va(0);
                        return;
                    }
                    ug7 ug7Var3 = this.I5;
                    if (ug7Var3 != null) {
                        l(ug7Var3.f1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = hwa.a;
                    SharedPreferences.Editor edit2 = ep7.e1().edit();
                    hwa.O = true;
                    edit2.putBoolean("forwardingOptionsHintShown", true);
                    edit2.apply();
                    va(1);
                } else if (b == 4) {
                    va(2);
                }
            }
        }
    }

    public final void O9(String str) {
        Uri parse = Uri.parse(str);
        um5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Oa(bf2 bf2Var) {
        lw8 lw8Var;
        if (this.Id.f && (lw8Var = this.Rd) != null && lw8Var.n == bf2Var) {
            Editable text = lw8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().q4.W.f()) {
                noa B = noa.B(this.currentAccount);
                ug7 messageObject = bf2Var.getMessageObject();
                nw8 attachedMedia = this.Rd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia n1 = ug7.n1(messageObject);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        long B0 = ug7.B0(messageObject.k);
                        messageObject.f1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) n1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Y(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof rw8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((rw8) attachedMedia).c);
                            noa.W(B.getAccountInstance(), arrayList, B0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof xw8) {
                            xw8 xw8Var = (xw8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) xw8Var.b, null, null, null, false, false, xw8Var.c);
                        } else if (attachedMedia instanceof uw8) {
                            tL_inputPollAnswer.input_media = vbc.h(((uw8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof sw8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((sw8) attachedMedia).b;
                            tL_inputMediaWebPage.optional = true;
                            tL_inputPollAnswer.input_media = tL_inputMediaWebPage;
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else {
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        }
                    }
                }
                Na();
                return;
            }
            cm.C3(this.Rd.a);
        }
    }

    public final void Ob(int i, View view) {
        view.setBackground(j6c.e0(i, view, this.p1, this.Ka));
        this.o1.d(view, this.p1, new pn0((byte) 26), false);
    }

    public final void Oc(r7 r7Var, boolean z) {
        Set set;
        if (r7Var != null) {
            if (z) {
                set = this.Y0;
            } else {
                set = this.X0;
            }
            set.add(r7Var);
        }
    }

    public final void Od(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Od(boolean):void");
    }

    @Override
    public final boolean P() {
        return this.E8;
    }

    public final int P4(int i) {
        ug7 messageObject;
        int i2;
        int height = this.D0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View a1 = this.D0.a1(i);
            if (a1 == null) {
                break;
            }
            if (a1 instanceof bf2) {
                bf2 bf2Var = (bf2) a1;
                messageObject = bf2Var.getMessageObject();
                i2 = bf2Var.getAdditionalPaddingHeight();
            } else if (a1 instanceof hn1) {
                messageObject = ((hn1) a1).getMessageObject();
                i2 = 0;
            } else {
                continue;
                i++;
            }
            if (messageObject != null) {
                long d1 = messageObject.d1();
                boolean S3 = messageObject.S3();
                if (j != 0 && j != d1) {
                    break;
                }
                height = Math.min(height, a1.getTop());
                i3 = Math.max(i3, a1.getBottom() - i2);
                if (!S3) {
                    continue;
                } else if (d1 == 0) {
                    break;
                } else {
                    j = d1;
                }
            } else {
                continue;
            }
            i++;
        }
        return Math.max(0, i3 - height);
    }

    public final void P5(boolean z) {
        boolean z2;
        cb();
        if (this.Ib) {
            this.Ib = false;
            this.Jb = false;
            at1 at1Var = this.F0;
            if (at1Var != null) {
                at1Var.G = true;
            }
        }
        this.P6.clear();
        this.M6.clear();
        this.N6.clear();
        this.C6.clear();
        this.S6.b();
        this.B4 = false;
        iv1 iv1Var = this.G0;
        if (iv1Var != null) {
            if (iv1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            yc(z2);
        }
        xs1 xs1Var = this.D0;
        if (xs1Var != null) {
            xs1Var.setEmptyView(null);
        }
        for (int i = 0; i < 2; i++) {
            this.J6[i].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr = this.U6;
            int[] iArr2 = this.T6;
            if (encryptedChat == null) {
                iArr2[i] = Integer.MAX_VALUE;
                iArr[i] = Integer.MIN_VALUE;
            } else {
                iArr2[i] = Integer.MIN_VALUE;
                iArr[i] = Integer.MAX_VALUE;
            }
            this.V6[i] = Integer.MIN_VALUE;
            this.W6[i] = 0;
            this.X6[i] = false;
            this.Y6[i] = false;
            this.Z6[i] = true;
        }
        if (z) {
            this.c8 = true;
            this.c7 = true;
            this.b7 = true;
            this.e8 = false;
        }
        this.o5 = false;
        this.P7 = 0;
        this.O7 = false;
        this.f7 = 0;
        this.f8 = null;
        this.Z7 = 0;
        this.a8 = false;
        this.W7 = false;
        iv1 iv1Var2 = this.G0;
        if (iv1Var2 != null && !iv1Var2.R) {
            iv1Var2.J(false);
        }
    }

    public final int P6() {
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
        ArrayList arrayList3 = this.P6;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int indexOf = arrayList3.indexOf(this.f8);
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
            ug7 ug7Var = (ug7) arrayList3.get(i12);
            Integer num = ug7Var.b3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = ug7Var.D;
                if (i16 == 0) {
                    int e6 = ug7Var.e6();
                    if ((ug7.o1(ug7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (ug7.o1(ug7Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = cm.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = e6 + i11;
                    if (ug7Var.i4()) {
                        i10 = cm.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = cm.a1(z);
                    } else if (i16 == 2) {
                        i10 = cm.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = cm.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = cm.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = cm.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = cm.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = cm.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = cm.u;
                                } else if (i16 == 19) {
                                    i6 = cm.M(30.0f) + ug7Var.e6();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (cm.R1()) {
                                        min = cm.R0() * 0.7f;
                                    } else {
                                        Point point = cm.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = cm.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > cm.a1(z2)) {
                                        i17 = cm.a1(z2);
                                    }
                                    if (M2 > cm.a1(z2)) {
                                        M2 = cm.a1(z2);
                                    }
                                    ArrayList arrayList8 = ug7Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) ug7Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = cm.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < cm.M(120.0f)) {
                                                M2 = cm.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = cm.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = cm.q;
                                    float f2 = point2.y * 0.4f;
                                    if (cm.R1()) {
                                        i7 = cm.R0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document F0 = ug7Var.F0();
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
                                        i9 = cm.M(100.0f) + i8;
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
                                    i6 = cm.M(14.0f) + i8;
                                    ug7Var.b3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = cm.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = cm.M(30.0f);
                        }
                        i6 = M;
                        ug7Var.b3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                ug7Var.b3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (ug7Var.v4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (ug7Var.F2()) {
                if (!hashSet.contains(Long.valueOf(ug7Var.d1()))) {
                    hashSet.add(Long.valueOf(ug7Var.d1()));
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
            ug7 ug7Var2 = (ug7) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (ug7Var2.F2()) {
                if (!hashSet.contains(Long.valueOf(ug7Var2.d1()))) {
                    hashSet.add(Long.valueOf(ug7Var2.d1()));
                }
                if (ug7Var2.v4() && !ug7Var2.F2() && ug7Var2 != this.f8) {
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
                        if (Math.abs(i24 - indexOf) > this.Oc + 1 && Math.abs(i25 - i3) > this.Oc + 1 && Math.abs(i26 - (i15 + i30)) > cm.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Oc + 1 && Math.abs(i28 - i3) > this.Oc + 1 && Math.abs(i27 - i15) > cm.q.y)) {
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
            if (ug7Var2.v4()) {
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
            ug7 ug7Var3 = (ug7) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!ug7Var3.F2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(ug7Var3.d1()))) {
                hashSet.add(Long.valueOf(ug7Var3.d1()));
                i32++;
            }
            if (!ug7Var3.v4() && !ug7Var3.F2() && ug7Var3 != this.f8) {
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
                    if (Math.abs(i39 - i34) >= this.Oc + 1 && Math.abs(i40 - i32) >= this.Oc + 1 && Math.abs(i41 - (intValue3 + i33)) > cm.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Oc + 1 && Math.abs(i38 - i32) >= this.Oc + 1 && Math.abs(i37 - i33) > cm.q.y)) {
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

    public final void P7() {
        boolean z;
        vd(0, 0, -1);
        getMediaDataController().a2(this.L3, this.o6, this.g7, this.classGuid, 0, this.v4, false, this.G3, this.H3, true, this.I3);
        if (TextUtils.isEmpty(this.L3) && this.I3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.K3 = z;
        this.u0 = z;
        Vc(false);
        yd();
    }

    public final void P8() {
        ug7 ug7Var;
        ug7 ug7Var2;
        wg7 wg7Var;
        ArrayList arrayList;
        String a0;
        this.B5 = null;
        byte b = this.tc;
        if (b == 2) {
            this.G5 = null;
            this.I5 = null;
            yg7 yg7Var = this.A5;
            if (yg7Var != null) {
                yg7Var.f(null, null, this.o6, null);
            }
            J6();
        } else if (b == 3) {
            yg7 yg7Var2 = this.A5;
            if (yg7Var2 != null && !yg7Var2.c() && (wg7Var = this.A5.b) != null && (arrayList = wg7Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    ug7 ug7Var3 = (ug7) this.A5.b.e.get(i);
                    if (j == 0) {
                        j2 = ug7.B0(ug7Var3.k);
                        j = ug7Var3.a1();
                    } else if (j != ug7Var3.a1()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ka, getParentActivity());
                ee eeVar = alertDialog$Builder.a;
                eeVar.J0 = true;
                if (j2 > 0) {
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                    if (X1 != null) {
                        a0 = on6.a0("CancelForwardPrivate", null, 2131752558, on6.G(this.A5.b.e.size(), "MessagesBold", new Object[0]), gz2.m(0, X1.first_name, X1.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j2));
                    if (M0 != null) {
                        a0 = on6.a0("CancelForwardChat", null, 2131752559, on6.G(this.A5.b.e.size(), "MessagesBold", new Object[0]), M0.title);
                    } else {
                        return;
                    }
                }
                eeVar.X = cm.V2(a0);
                eeVar.V = on6.G(this.A5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(on6.M0(2131752557, null), new jn1(this, (byte) 0));
                alertDialog$Builder.g(on6.M0(2131744941, null), new jn1(this, (byte) 1));
                showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.b6 = null;
            yg7 yg7Var3 = this.A5;
            if (yg7Var3 != null) {
                int i2 = this.currentAccount;
                ug7 ug7Var4 = this.I5;
                if (ug7Var4 == this.p4) {
                    ug7Var2 = null;
                } else {
                    ug7Var2 = ug7Var4;
                }
                yg7Var3.e(i2, null, null, ug7Var2, this.G5, this.K5);
            }
            ot1 ot1Var = this.d0;
            ot1Var.P3 = null;
            ot1Var.Q3 = false;
            H6();
            J6();
        } else {
            if (dg2.c0(this.e) && !this.A4 && (ug7Var = this.I5) != null) {
                long e2 = ug7.e2(this.currentAccount, ug7Var.k, true, false);
                if (e2 != 0) {
                    getMediaDataController().F(this.o6, e2, false);
                }
            }
            hc(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void P9(y56 y56Var) {
        if (this.Rc == null) {
            return;
        }
        y56Var.v();
        ca(this.Rc, false, true);
        l21.t(getParentActivity(), Uri.parse(this.Rc.T0), true, false, false, null, null, false, ep7.s1(this.currentAccount).q4.K2.f, false, false);
    }

    public final void Pa(bf2 bf2Var) {
        kw8 kw8Var;
        int i;
        if (this.d0 != null) {
            fo0 fo0Var = this.Id;
            if (!fo0Var.f && bf2Var.getMessageObject() != null) {
                nv1 nv1Var = this.p1;
                RectF rectF = cm.P;
                s3d.c(bf2Var, nv1Var, rectF);
                Rect rect = cm.Q;
                hf2 hf2Var = bf2Var.A2;
                if (hf2Var != null && (kw8Var = hf2Var.l) != null && hf2Var.s) {
                    rect.set(kw8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.p1.getMeasuredHeight() - this.D0.getPaddingBottom()) + this.Ed) - cm.M(2.0f)));
                    ug7 messageObject = bf2Var.getMessageObject();
                    if (this.Rd == null) {
                        this.Rd = new lw8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.p1.indexOfChild(this.D0);
                        nv1 nv1Var2 = this.p1;
                        lw8 lw8Var = this.Rd;
                        if (indexOfChild >= 0) {
                            nv1Var2.addView(lw8Var, indexOfChild + 1, zdf.g());
                        } else {
                            nv1Var2.addView(lw8Var, zdf.g());
                        }
                    }
                    if (messageObject.T3()) {
                        if (bf2Var.B2()) {
                            i = j6c.Yb;
                        } else {
                            i = j6c.dc;
                        }
                        this.W0 = i;
                    } else {
                        if (bf2Var.B2()) {
                            i = j6c.Zd;
                        } else {
                            i = j6c.Yd;
                        }
                        this.W0 = i;
                    }
                    this.Rd.setColor(getThemedColor(i));
                    this.Rd.setCellToWatch(bf2Var);
                    ((fo0) this.Rd.b.b).a(false, false);
                    this.Rd.setAnimatedVisibility(fo0Var.e);
                    this.Rd.b.setOnClickListener(new k67(new jp1(this, (byte) 11), (byte) 24));
                    lw8 lw8Var2 = this.Rd;
                    lw8Var2.s = new jp1(this, (byte) 12);
                    g00 g00Var = lw8Var2.a;
                    g00Var.setOnKeyListener(new y6(this, (byte) 1));
                    g00Var.setOnEditorActionListener(new t6(this, (byte) 5));
                    this.d0.G8 = g00Var;
                    cm.g3(new ir7(this, measuredHeight, g00Var, (byte) 12), 100L);
                    fo0Var.a(true, true);
                }
            }
        }
    }

    public final void Pb(boolean z) {
        Qb(z, false, true);
    }

    public final void Pc(ug7 ug7Var) {
        if (ug7Var == null) {
            return;
        }
        w41 w41Var = this.S3;
        if (w41Var != null) {
            w41Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.y5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(ug7Var.f1()));
        int i = this.h5;
        getNotificationCenter().k(v18.v0, Long.valueOf(this.o6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.h5 - 1), Boolean.valueOf(this.j5));
        this.S3 = d51.B(this, false, new i17(this, arrayList2, arrayList, i, (byte) 11), new io1(this, ug7Var, (byte) 2), this.Ka).j();
    }

    public final float Q4(boolean z) {
        float f;
        float f2;
        float f3;
        ot1 ot1Var = this.d0;
        float f4 = 0.0f;
        if (ot1Var != null) {
            if (z) {
                f = ot1Var.b9;
            } else {
                f = ot1Var.a9;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, cm.M(44.0f));
        float M = cm.M(44.0f);
        fo0 fo0Var = this.Id;
        i6g i6gVar = this.Nd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(i6gVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(i6gVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (fo0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) i6gVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = fo0Var.e;
            f3 = f5;
        }
        if (!this.vb && !isInPreviewMode()) {
            return cm.U1(Math.max(cm.U1(M, max, f3) * f2, cm.M(44.0f)), -cm.M(7.0f), f4);
        }
        return cm.U1(M, max, f3) * f2;
    }

    public final void Q5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.U6;
        if (z) {
            if (g31.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.c7);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                y40.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i = dialog.top_message;
            int i2 = iArr[0];
            if (i > i2) {
                this.Z7 = Math.max(i2 + 1, dialog.read_inbox_max_id);
            }
            this.Z6[0] = false;
            this.a7 = false;
            iv1 iv1Var = this.G0;
            if (iv1Var != null && iv1Var.J < 0) {
                iv1Var.i(0);
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i3 = dialog2.unread_count;
            this.E6 = i3;
            this.G6 = dialog2.unread_mentions_count;
            if (this.F6 != i3) {
                e22 e22Var = this.B1;
                if (e22Var != null) {
                    e22Var.c(1, i3, this.i6);
                }
                this.F6 = this.E6;
                ld();
            }
            int i4 = this.G6;
            int i5 = tL_updates_channelDifferenceTooLong.dialog.unread_mentions_count;
            if (i4 != i5) {
                this.G6 = i5;
                if (i5 <= 0) {
                    this.G6 = 0;
                    this.H6 = true;
                    sc(false);
                } else {
                    e22 e22Var2 = this.B1;
                    if (e22Var2 != null) {
                        e22Var2.c(2, i5, true);
                    }
                    sc(true);
                }
            }
            s5(false);
            return;
        }
        this.P6.clear();
        this.C6.clear();
        this.M6.clear();
        this.N6.clear();
        this.S6.b();
        this.B4 = false;
        for (int i6 = 1; i6 >= 0; i6--) {
            this.J6[i6].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr2 = this.T6;
            if (encryptedChat == null) {
                iArr2[i6] = Integer.MAX_VALUE;
                iArr[i6] = Integer.MIN_VALUE;
            } else {
                iArr2[i6] = Integer.MIN_VALUE;
                iArr[i6] = Integer.MAX_VALUE;
            }
            this.V6[i6] = Integer.MIN_VALUE;
            this.W6[i6] = 0;
            this.r6[i6].clear();
            this.s6[i6].clear();
            this.t6[i6].clear();
        }
        F7();
        od(0, true);
        if (this.H8 != null) {
            this.H8 = null;
            ot1 ot1Var = this.d0;
            if (ot1Var != null) {
                ot1Var.M1(null, true, false);
            }
        }
        if (this.U != null) {
            yc(false);
            a6(false);
            this.D0.setEmptyView(this.i1);
        }
        iv1 iv1Var2 = this.G0;
        if (iv1Var2 != null) {
            iv1Var2.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.A8 == null) {
            this.A8 = "";
            Vc(false);
        }
    }

    public final void Q7(int i) {
        jw3 jw3Var;
        if (Build.VERSION.SDK_INT >= 31 && (jw3Var = this.K) != null) {
            if (dfe.a(i, 4)) {
                l95 e = this.glassEngine.e();
                float M = cm.M(48.0f);
                float M2 = cm.M(48.0f);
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
                e.b(this.D0.getY(), this.D0.getWidth(), this.D0.getY() + this.D0.getHeight());
                jw3Var.h(e);
            }
            nv1 nv1Var = this.p1;
            jw3Var.e(nv1Var.k0, nv1Var.getWidth(), this.p1.getHeight());
        }
    }

    public final void Q8(defpackage.qt1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Q8(qt1, boolean[]):void");
    }

    public final boolean Q9() {
        ug7 ug7Var = this.Rc;
        if (ug7Var == null) {
            return false;
        }
        if (cm.g(ug7Var.T0)) {
            new d51(p31.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Qa(ch0 ch0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        boolean z;
        boolean z2;
        TLRPC.Message message;
        vk9 d = vk9.d(reactionCount.reaction);
        if (bie.c(ch0Var)) {
            ug7 b = bie.b(ch0Var);
            Ab(ch0Var, b, null, null, f, f2, d, false, false, false, false);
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
                boolean z3 = this.G0.R;
                if (z3) {
                    ug7 ug7Var = (ug7) this.J6[0].get(b.f1());
                    if (ug7Var != null && (message = ug7Var.k) != null) {
                        message.reactions = b.k.reactions;
                    }
                } else if (!z3 && this.I3 != null) {
                    Zc(false);
                }
            }
            if (this.G0.R && !b.z2(this.I3)) {
                pg7 y7 = y7(b);
                if (y7 != null) {
                    ArrayList arrayList = y7.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        getMediaDataController().Q1(((ug7) arrayList.get(i)).f1());
                    }
                } else {
                    getMediaDataController().Q1(b.f1());
                }
                ip7 ip7Var = this.e4;
                if (ip7Var != null) {
                    ip7Var.f();
                }
                Zc(true);
            }
        }
    }

    public final void Qb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Qb(boolean, boolean, boolean):void");
    }

    public final void Qc() {
        boolean f8 = f8();
        SparseArray[] sparseArrayArr = this.r6;
        if (!f8) {
            if (this.actionBar.B() && this.t1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.t1.c(on6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        tt1 tt1Var = this.H0;
        if (size == 0) {
            tt1Var.setText(on6.M0(2131745817, null));
            this.H0.setAlpha(0.5f);
            this.H0.setEnabled(false);
            return;
        }
        tt1Var.setText(on6.a0(null, null, 2131745818, on6.G(size, "messages", new Object[0])));
        this.H0.setAlpha(1.0f);
        this.H0.setEnabled(true);
    }

    @Override
    public final long R() {
        return this.g7;
    }

    public final boolean R4(ug7 ug7Var) {
        if (!d8()) {
            TLRPC.Message message = ug7Var.k;
            if ((message == null || !message.noforwards) && !ug7Var.k4() && !ug7Var.X4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void R5(boolean z) {
        for (int i = 1; i >= 0; i--) {
            this.r6[i].clear();
            this.s6[i].clear();
            this.t6[i].clear();
        }
        F7();
        od(0, true);
        Od(z);
        Bd();
    }

    public final ch0 R6(int i, boolean z) {
        xs1 xs1Var = this.D0;
        if (xs1Var != null) {
            int childCount = xs1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.D0.getChildAt(i2);
                ug7 a = bie.a(childAt);
                if (a != null && a.f1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.V9 - this.X9) - cm.M(4.0f) || childAt.getY() > this.D0.getMeasuredHeight() - this.hb) {
                            return null;
                        }
                    }
                    return (ch0) childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final void R7() {
        if (!this.ja) {
            this.ja = true;
            nv1 nv1Var = this.p1;
            if (nv1Var != null) {
                nv1Var.invalidate();
            }
            xs1 xs1Var = this.D0;
            if (xs1Var != null) {
                xs1Var.invalidate();
            }
        }
        UndoView undoView = this.Q3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(x7(akc.c) + this.X.getInputBubbleHeight() + this.w.d() + cm.M(16.0f));
        }
        N5();
    }

    public final void R8() {
        rr5.h.a();
        showDialog(new u75(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void R9() {
        if (cm.g(this.Rc.W0)) {
            new d51(p31.a(getParentActivity()), this.resourceProvider).i(on6.M0(2131743714, null)).j();
        }
    }

    public final void Ra(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Ra(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Rb(int i, int i2, String str) {
        this.h8 = i;
        this.j8 = true;
        this.k8 = 0L;
        this.l8 = str;
        this.o8 = i2;
        this.i8 = true;
    }

    public final void Rc() {
        Drawable p0;
        nv1 nv1Var = this.p1;
        if (nv1Var != null && this.Ia == null) {
            if (this.Ka.h == null || nv1Var.getBackgroundImage() == null) {
                if (this.p1.getBackgroundImage() == null || cm.R1()) {
                    if (X7()) {
                        p0 = this.p1.getCompactBackground();
                    } else {
                        p0 = j6c.p0();
                    }
                    nv1 nv1Var2 = this.p1;
                    if (!X7()) {
                        int i = j6c.a;
                    }
                    nv1Var2.O(p0);
                }
            }
        }
    }

    public final boolean S4() {
        if (!e8() && !getMessagesController().B2(a())) {
            if ((!getMessagesController().v2(a()) || this.A4) && getMessagesController().M1(a()) <= 0 && this.h == null) {
                st1 st1Var = this.g1;
                if (st1Var == null || st1Var.getVisibility() != 0) {
                    if (!n8() || this.A4) {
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

    public final void S5(boolean z) {
        this.n9 = z;
        o8 o8Var = this.m9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.md;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.md.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.md = ofFloat;
            ofFloat.addUpdateListener(new un1(this, (byte) 4));
            this.md.setDuration(150L);
            this.md.start();
        }
    }

    public final oj2 S6(TL_wallet.walletTransaction wallettransaction) {
        if (this.D0 != null && this.G0 != null) {
            for (int i = 0; i < this.D0.getChildCount(); i++) {
                View childAt = this.D0.getChildAt(i);
                if (childAt instanceof oj2) {
                    oj2 oj2Var = (oj2) childAt;
                    if (oj2Var.H0 != null && c.T(oj2Var.getMessageObject(), wallettransaction)) {
                        return oj2Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.P6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.T((ug7) arrayList.get(i2), wallettransaction)) {
                    this.D0.I0();
                    this.F0.g1(this.G0.N + i2, 0);
                    return null;
                } else {
                    i2++;
                }
            }
        }
        return null;
    }

    public final void S7() {
        boolean z;
        Rect rect;
        if (this.p1 != null) {
            if (this.Sb <= 0 && this.Tb <= 0) {
                z = false;
            } else {
                z = true;
            }
            ez ezVar = this.w;
            float c = ezVar.c();
            jwc jwcVar = ezVar.b;
            int max = (int) Math.max(0.0f, (c * jwcVar.a) - cm.M(29.0f));
            nv1 nv1Var = this.p1;
            i4b i4bVar = nv1Var.P;
            Rect rect2 = this.Sd;
            if (i4bVar != null) {
                rect2.set(0, 0, nv1Var.getMeasuredWidth(), this.p1.getMeasuredHeight() - max);
                this.p1.P.setClipBounds(rect2);
            }
            if (this.D0 != null) {
                rect2.set(0, 0, this.p1.getMeasuredWidth(), this.p1.getMeasuredHeight() - max);
                rect2.offset(0, -this.D0.getTop());
                xs1 xs1Var = this.D0;
                if (xs1Var.e1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                xs1Var.setClipBounds(rect);
            }
            if (this.c0 != null) {
                rect2.set(0, 0, this.p1.getMeasuredWidth(), this.p1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(ezVar.w, ezVar.c() * jwcVar.a) - cm.M(29.0f))));
                s12 s12Var = this.c0;
                if (z) {
                    rect2 = null;
                }
                s12Var.setClipBounds(rect2);
            }
        }
    }

    public final void S8() {
        if (this.j4 == 0 && getMessagesController().q4.i3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void S9() {
        if (cm.g(this.Rc.X0)) {
            new d51(p31.a(getParentActivity()), this.resourceProvider).i(on6.M0(2131743714, null)).j();
        }
    }

    public final void Sa(int i, String str, CharacterStyle characterStyle, bf2 bf2Var, boolean z) {
        boolean z2;
        a5c a5cVar;
        boolean z3;
        boolean z4 = false;
        try {
            String K0 = cm.K0(str, false);
            if ((this.h == null || getMessagesController().E2 == 1) && getMessagesController().q4.L3.f.contains(K0)) {
                noa sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                tL_messages_requestUrlAuth.url = str;
                tL_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_requestUrlAuth, new tj2(sendMessagesHelper, tL_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (!z && !cm.G3(str)) {
            if (i == 0) {
                l21.s(getParentActivity(), Uri.parse(str), true, true, da(bf2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.B8 == 0) {
                    z4 = true;
                }
                l21.s(parentActivity, parse, z4, true, da(bf2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.B8 == 0) {
                    z4 = true;
                }
                l21.s(parentActivity2, parse2, z4, true, da(bf2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                ek.o0(this, str, true, true, false, false, da(bf2Var, characterStyle), null, this.Ka);
            }
        } else {
            if ((characterStyle instanceof frc) && (a5cVar = ((frc) characterStyle).a) != null && (a5cVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ek.o0(this, str, true, true, true, z2, da(bf2Var, characterStyle), null, this.Ka);
        }
    }

    public final void Sb(long j) {
        this.v4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new ug7(this.currentAccount, tL_message, false, false);
    }

    public final void Sc() {
        TLRPC.User user;
        boolean z;
        if (this.m0 != null && (user = this.f) != null && this.h == null && user.bot) {
            cu6 cu6Var = this.z8;
            boolean z2 = false;
            if (cu6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < cu6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) cu6Var.n(i);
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
            t7 t7Var = this.m0;
            if (z2) {
                t7Var.S(30);
            } else {
                t7Var.u(30);
            }
            t7 t7Var2 = this.m0;
            if (z) {
                t7Var2.S(31);
            } else {
                t7Var2.u(31);
            }
        }
    }

    @Override
    public final boolean T(int[] iArr) {
        ot1 ot1Var = this.d0;
        if (ot1Var != null && ot1Var.J0(iArr)) {
            return true;
        }
        return false;
    }

    public final boolean T4() {
        if (this.h == null) {
            st1 st1Var = this.g1;
            if (st1Var == null || st1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long T5(ug7 ug7Var) {
        if (this.j4 == 3) {
            return 0L;
        }
        if (dg2.c0(this.e) && !this.A4 && ug7Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = ug7Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return ug7.e2(this.currentAccount, ug7Var.k, dg2.c0(this.e), false);
        }
        return this.v4;
    }

    public final void T6() {
        TLRPC.User X1;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        ee eeVar;
        if (this.F7) {
            return;
        }
        this.F7 = true;
        d00 d00Var = new d00(this, (byte) 22);
        ep7 messagesController = getMessagesController();
        long j = this.o6;
        ko1 ko1Var = new ko1(this, (byte) 27);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(-j));
            if (M0 != null) {
                arrayList = M0.restriction_reason;
            }
            arrayList = null;
        } else {
            if (i >= 0 && (X1 = messagesController.X1(Long.valueOf(j))) != null) {
                arrayList = X1.restriction_reason;
            }
            arrayList = null;
        }
        if (messagesController.I2(arrayList) && !messagesController.S4.contains(Long.valueOf(j))) {
            Context parentActivity = getParentActivity();
            if (parentActivity == null) {
                parentActivity = cm.X(LaunchActivity.L1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.L1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                eeVar = null;
            } else {
                eeVar = new ee(3, null, parentActivity);
            }
            if (eeVar != null) {
                eeVar.r(200L);
            }
            messagesController.R0(new b46(messagesController, eeVar, this, ko1Var, j, d00Var));
            return;
        }
        d00Var.run();
    }

    public final void T7() {
        this.Xa = true;
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void T8(Context context, TLRPC.TL_error tL_error) {
        boolean z;
        ep7.s1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.o6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (dg2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = d86.s1;
            d86.y0(context, this, d51.b0(this), z);
        }
        dc(false, true);
    }

    public final void T9(final defpackage.bp5[] r20, final defpackage.y56 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.T9(bp5[], y56):void");
    }

    public final void Ta(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.ug7 r16, final org.telegram.tgnet.TLRPC.TL_messages_getDiscussionMessage r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.ug7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Ta(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, ug7, org.telegram.tgnet.TLRPC$TL_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, ug7):void");
    }

    public final void Tb(View view) {
        View view2 = this.f9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof hn1)) {
                ((hn1) view2).setInvalidateWithParent(null);
            }
            this.f9 = view;
            if (view instanceof hn1) {
                ((hn1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Tc(ds0 ds0Var) {
        String charSequence;
        if (ep7.s1(this.currentAccount).o4.s()) {
            CharSequence text = ds0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            tdf.b(charSequence, new df(this, ds0Var, text, (byte) 10), new wf1(ds0Var, (byte) 4), false);
            return;
        }
        ds0Var.setClickable(false);
    }

    public final boolean U4(ug7 ug7Var) {
        if (this.j4 != 8) {
            if (ug7Var != null) {
                if (dg2.c0(this.e)) {
                    TLRPC.TL_forumTopic f = getMessagesController().m4.f(this.e.id, ug7.e2(this.currentAccount, ug7Var.k, true, false));
                    if (this.j4 == 8 || (f != null && (!f.closed || dg2.i(this.currentAccount, this.e, f)))) {
                        return true;
                    }
                    return false;
                } else if (!dg2.p0(this.e) || !dg2.A(this.currentAccount, this.e, 24) || ug7.v1(ug7Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean U6() {
        boolean z;
        pg7 currentMessagesGroup;
        int childCount = this.D0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.D0.getChildAt(i);
            if ((childAt instanceof bf2) && (currentMessagesGroup = ((bf2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.P6.indexOf((ug7) y40.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        iv1 iv1Var = this.G0;
                        iv1Var.m(indexOf + iv1Var.N, currentMessagesGroup.d.size());
                        this.D0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!cm.R1()) {
            return true;
        }
        if (cm.Q1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new af0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && !aw5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new af0(z));
        return false;
    }

    public final void U7() {
        TLRPC.User user;
        boolean z;
        if (a() != getUserConfig().e() && !getUserConfig().p() && (user = this.f) != null && user.contact_require_premium) {
            boolean isEmpty = this.P6.isEmpty();
            if (getMessagesController().P2(a()) != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEmpty != z) {
                getMessagesController().k2(this.classGuid, a());
            }
        }
    }

    public final void U8(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        jn0 jn0Var;
        z95 z95Var;
        zm0 k;
        f22 f22Var;
        String str;
        if (getParentActivity() != null && this.ta == 0.0f) {
            if (this.j4 == 3) {
                Bundle bundle = new Bundle();
                long k7 = k7();
                if (k7 >= 0) {
                    bundle.putLong("user_id", k7);
                } else {
                    bundle.putLong("chat_id", -k7);
                }
                presentFragment(new zw1(bundle));
                return;
            }
            boolean z4 = false;
            if (f8()) {
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.r6;
                    if (i5 >= sparseArrayArr[0].size()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(sparseArrayArr[0].keyAt(i5)));
                    i5++;
                }
                dc(true, true);
                byte[] bArr = this.n4;
                String str2 = this.o4;
                kn1 kn1Var = new kn1(this, (byte) 0);
                int i6 = or9.u1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    or9.x0(currentAccount, parentActivity, a, false, false, arrayList, d51.b0(this), getResourceProvider(), bArr, str2, kn1Var);
                }
            } else if (this.j4 == 2) {
                finishFragment();
                jv1 jv1Var = this.t9;
                if (this.H0.getTag() == null) {
                    z4 = true;
                }
                jv1Var.q(true, z4);
            } else {
                TLRPC.User user = this.f;
                if (user != null) {
                    if (user.id == 489000) {
                        Nc(true);
                        return;
                    } else if (this.n) {
                        if (user.bot) {
                            String str3 = this.A8;
                            this.A8 = null;
                            getMessagesController().u5(new ln1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ka, getParentActivity());
                        String M0 = on6.M0(2131754050, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.X = M0;
                        alertDialog$Builder.j(on6.M0(2131747437, null), new jn1(this, (byte) 2));
                        eeVar.V = on6.M0(2131689472, null);
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        showDialog(eeVar);
                        return;
                    }
                }
                if (muc.B(user)) {
                    Nc(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.A8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().N4(this.A8, this.f);
                    } else {
                        getSendMessagesHelper().q0(loa.b("/start", this.o6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.A8 = null;
                    Vc(false);
                    return;
                }
                if (dg2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.Ab) {
                            if (dg2.r0(chat) && (!c8() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    dc(true, true);
                                    ep7.s1(this.currentAccount).j(this.e.id, ztc.h(this.currentAccount).f(), 0, null, null, true, new d00(this, (byte) 5), new g21(this, context, (byte) 11), null, c8());
                                    return;
                                }
                                jp1 jp1Var = this.g6;
                                if (jp1Var != null) {
                                    cm.r(jp1Var);
                                    this.g6 = null;
                                }
                                boolean c8 = c8();
                                dc(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new nn1(this, c8, (byte) 0), null, null, c8);
                                v18.e().k(v18.N4, new Object[0]);
                                m7 m7Var = this.c2;
                                if (m7Var != null && (f22Var = this.e1) != null && f22Var.e(m7Var) && this.f2.getVisibility() != 8 && this.f2.getTag(2131296587) != null) {
                                    ep7.s1(this.currentAccount).c4.edit().putInt("dialog_bar_vis3" + this.o6, 3).commit();
                                    getNotificationCenter().k(v18.S0, Long.valueOf(this.o6));
                                    return;
                                }
                                return;
                            } else if (c8() && this.Cb && this.e.in_news) {
                                this.Cb = false;
                                cm.r(this.Gb);
                                this.Fb = true;
                                V4(false, false, false);
                                return;
                            } else if (c8()) {
                                if (c8() && !this.Ab && getParentActivity() != null) {
                                    boolean z5 = this.e.in_news;
                                    boolean p2 = getMessagesController().p2(this.o6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(this.o6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    k10 k10Var = this.yb;
                                    if (k10Var == null || !((i3b) k10Var.d).e(k10Var)) {
                                        w41 w41Var = this.zb;
                                        if (w41Var != null) {
                                            if (w41Var.m) {
                                                w41Var.b();
                                            }
                                            this.zb = null;
                                        }
                                        k10 k10Var2 = this.yb;
                                        if (k10Var2 == null) {
                                            i3b simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                ca5 ca5Var = this.N;
                                                if (ca5Var != null) {
                                                    ca5 ca5Var2 = this.M;
                                                    if (ca5Var2 == null) {
                                                        ca5Var2 = ca5Var;
                                                    }
                                                    z95 z95Var2 = new z95(ca5Var2, ca5Var);
                                                    jn0Var = new jn0(z95Var2, z95Var2, z95Var2);
                                                    jn0Var.k = true;
                                                    jn0Var.j = Y6();
                                                    s3d s3dVar = this.o1;
                                                    zw1 zw1Var = this.Ja;
                                                    if (zw1Var == null) {
                                                        zw1Var = this;
                                                    }
                                                    nv1 nv1Var = zw1Var.p1;
                                                    jn0Var.h = s3dVar;
                                                    jn0Var.i = nv1Var;
                                                    jn0Var.g = this.I;
                                                    z95Var = z95Var2;
                                                } else {
                                                    jn0Var = this.P;
                                                    z95Var = null;
                                                }
                                                jn0 jn0Var2 = jn0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = pfe.k(this.Ka);
                                                }
                                                k10Var2 = new k10(this.g1, new xt1(this), simpleMenuOverlay, jn0Var2, z95Var, k, this.x, this.Ka);
                                                this.yb = k10Var2;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) k10Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z5) {
                                            if (p2) {
                                                i3 = 2131232276;
                                                i4 = 2131752305;
                                            } else {
                                                i3 = 2131231517;
                                                i4 = 2131752383;
                                            }
                                            k10Var2.d(i3, on6.M0(i4, null), false, new nn1(this, p2, (byte) 2));
                                        }
                                        if (z5) {
                                            k10Var2.d(2131232035, on6.M0(2131752498, null), false, new ko1(this, (byte) 6));
                                            k10Var2.d(2131232209, on6.M0(2131752277, null), true, new ko1(this, (byte) 7));
                                        } else {
                                            if (z3) {
                                                i = 2131232423;
                                                i2 = 2131743437;
                                            } else {
                                                i = 2131232065;
                                                i2 = 2131754157;
                                            }
                                            k10Var2.d(i, on6.M0(i2, null), false, new nn1(this, z3, (byte) 3));
                                            k10Var2.d(2131232104, on6.M0(2131752278, null), true, new ko1(this, (byte) 8));
                                        }
                                        st1 st1Var = (st1) k10Var2.b;
                                        i3b i3bVar = (i3b) k10Var2.d;
                                        if (!i3bVar.e(k10Var2) && st1Var.getContainer().isAttachedToWindow() && st1Var.getContainer().getWidth() != 0) {
                                            k10Var2.w = null;
                                            i3bVar.setOnClosed(new rt0(k10Var2, (byte) 27));
                                            i3bVar.f(k10Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Nc(true);
                                return;
                            }
                        }
                        return;
                    }
                }
                TLRPC.ChatFull chatFull = this.v8;
                if (chatFull != null && chatFull.can_delete_channel) {
                    z = true;
                } else {
                    z = false;
                }
                TLRPC.Chat chat2 = this.e;
                TLRPC.User user3 = this.f;
                if (this.h != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ek.r(this, false, chat2, user3, z2, true, false, z, new jn1(this, (byte) 3));
            }
        }
    }

    public final void U9() {
        if (this.Rc == null) {
            return;
        }
        bp5[] bp5VarArr = {bp5.U0(getParentActivity(), this, this.resourceProvider, new x0(this, bp5VarArr, (byte) 18))};
    }

    public final void Ua(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Ua(java.util.ArrayList, boolean):void");
    }

    public final void Uc() {
        if (this.j2 == null) {
            return;
        }
        float d = this.w.d();
        this.j2.setSideMenuBackgroundMarginBottom(((this.X.getInputBubbleHeight() + cm.M(9.0f)) - cm.M(5.0f)) + d);
    }

    public final void V4(final boolean z, final boolean z2, final boolean z3) {
        TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews;
        if (!this.Ab && c8()) {
            this.Ab = true;
            if (z2) {
                this.Bb = true;
            }
            this.H0.setEnabled(false);
            dc(true, true);
            final long j = this.e.id;
            if (z2) {
                TLRPC.TL_channels_leaveChannel tL_channels_leaveChannel = new TLRPC.TL_channels_leaveChannel();
                tL_channels_leaveChannel.channel = getMessagesController().h1(j);
                tL_channels_editChannelNews = tL_channels_leaveChannel;
            } else {
                TLRPC.TL_channels_editChannelNews tL_channels_editChannelNews2 = new TLRPC.TL_channels_editChannelNews();
                tL_channels_editChannelNews2.channel = getMessagesController().h1(j);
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
                    final zw1 zw1Var = zw1.this;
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
                        zw1Var.getMessagesController().Z3(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLObject tLObject2 = tL_channels_editChannelNews3;
                    cm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            zw1.this.s8(z8, tL_error, tLObject, j2, z9, z6, z10, tLObject2);
                        }
                    });
                }
            });
        }
    }

    public final void V5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.V5():void");
    }

    public final void V6(ArrayList arrayList, boolean z, boolean z2, boolean z3, int i, long j) {
        boolean z4;
        if (!arrayList.isEmpty() && x5()) {
            boolean z5 = false;
            if (i != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (this.j4 == 1) {
                z5 = true;
            }
            if (z4 == z5) {
                this.R9 = true;
                iv1 iv1Var = this.G0;
                if (iv1Var != null) {
                    iv1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.o6, z, z2, z3, i, 0, this.p4, -1, j, p7(), this.B5);
            ek.q0(p0, this.Ka, this);
            if (p0 != 0) {
                cm.f3(new ko1(this, (byte) 14));
            }
        }
    }

    public final boolean V7() {
        if (this.j2 != null && this.v4 == 0) {
            return true;
        }
        return false;
    }

    public final void V8(ArrayList arrayList, long j, cba cbaVar, boolean z, int i) {
        if (z) {
            noa.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            cm.g3(new wp0(this, j, (byte) 3), 400L);
            cbaVar.dismiss();
        }
    }

    public final void V9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        z09 z09Var = new z09(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            z09Var.x2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        xf0 xf0Var = new xf0(getParentActivity());
        pm pmVar = new pm(cm.M(160.0f), 4, xf0Var, false);
        xf0Var.setImageDrawable(pmVar);
        xf0Var.addOnAttachStateChangeListener(new kr1(pmVar, (byte) 0));
        pmVar.j(j, false);
        z09Var.y2 = true;
        z09Var.v2 = xf0Var;
        showDialog(z09Var);
    }

    public final void Va(View view, float f, float f2, boolean z) {
        ug7 ug7Var;
        int i;
        int i2;
        if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            ug7Var = bf2Var.getMessageObject();
            bf2Var.k1 = f;
            bf2Var.l1 = f2;
            kf7 kf7Var = bf2Var.sb;
            float f3 = bf2Var.l1;
            kf7Var.h = bf2Var.getTranslationX() + f;
            kf7Var.i = f3;
            kf7Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof hn1) {
            ug7Var = ((hn1) view).getMessageObject();
        } else {
            ug7Var = null;
        }
        int f7 = f7(ug7Var);
        if ((ug7Var == null || ((i2 = ug7Var.D) != 30 && i2 != 18 && i2 != 25)) && f7 >= 2 && f7 != 20 && f7 != 21) {
            if (ug7Var == null || ((i = ug7Var.D) != 27 && i != 30 && !ug7Var.c5() && !ug7Var.v4() && !ug7.h3(ug7Var.k))) {
                J4(ug7Var, z, true);
                Qc();
                Od(false);
            }
        }
    }

    public final void Vb(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.u4 = tL_forumTopic;
        this.s4 = arrayList;
        ug7 ug7Var = (ug7) y40.g(1, arrayList);
        this.p4 = ug7Var;
        this.I5 = ug7Var;
        this.D4 = i2;
        this.E4 = i3;
        this.F4 = Math.max(1, i2);
        this.v4 = this.p4.f1();
        this.w4 = i;
        this.x4 = chat;
        if (tL_forumTopic != null) {
            z = true;
        } else {
            z = false;
        }
        this.A4 = z;
        ug7 ug7Var2 = this.I5;
        TLRPC.MessageFwdHeader messageFwdHeader = ug7Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.y4 = z2;
        if (z) {
            ug7Var2.p = true;
        }
        pd();
        Hd(false);
        Vc(false);
    }

    public final void Vc(boolean r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Vc(boolean):void");
    }

    public final SpannableStringBuilder W4(boolean z) {
        int i;
        int i2;
        float f;
        if (!z) {
            i = 2131752496;
        } else if (this.e.in_news) {
            i = 2131752491;
        } else {
            i = 2131752493;
        }
        if (!z) {
            i2 = 2131232471;
        } else if (getMessagesController().p2(this.o6, 0L, null)) {
            i2 = 2131232470;
        } else {
            i2 = 2131232474;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!z || !this.e.in_news) {
            spannableStringBuilder.append((CharSequence) "￼ ");
            mq2 mq2Var = new mq2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            mq2Var.c(cm.M(f));
            spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) on6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            mq2 mq2Var2 = new mq2(2131232467, 2);
            mq2Var2.c(cm.M(18.0f));
            spannableStringBuilder.setSpan(mq2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void W5() {
        if (this.i2 == null && getParentActivity() != null) {
            l6();
            if (this.e1 != null) {
                TextView textView = new TextView(getParentActivity());
                this.i2 = textView;
                textView.setGravity(17);
                this.i2.setTextSize(1, 14.0f);
                this.i2.setTypeface(cm.o());
                TextView textView2 = this.i2;
                int i = j6c.xi;
                m7c.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new mq2(2131232507, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) on6.M0(2131745114, null));
                this.i2.setText(spannableStringBuilder);
                TextView textView3 = this.i2;
                int p1 = j6c.p1(0.1f, getThemedColor(i));
                int M = cm.M(3.0f);
                m7c.R(textView3, j6c.T(cm.M(15.0f), p1, M, M, M, M), null, m7c.K(0.1f, i), getResourceProvider());
                this.i2.setOnClickListener(new pn1(this, (byte) 15));
                nkf.b(this.i2, 0.04f, 1.5f);
                this.e1.addView(this.i2, zdf.r(-1, 36, 83));
                this.e1.i(12, this.i2);
                this.e1.h(this.i2);
            }
        }
    }

    public final cod W6(cod codVar) {
        f61 f61Var;
        snd ondVar;
        if (codVar != null && (f61Var = this.b2) != null && ((f61Var.isShowing() && !this.b2.Q) || this.b2.G1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                ondVar = new rnd(codVar);
            } else if (i >= 30) {
                ondVar = new qnd(codVar);
            } else if (i >= 29) {
                ondVar = new pnd(codVar);
            } else {
                ondVar = new ond(codVar);
            }
            ondVar.c(8, u16.e);
            ondVar.j(8, false);
            return ondVar.b();
        }
        return codVar;
    }

    public final void W8(lx0 lx0Var, String str) {
        if (ep7.s1(this.currentAccount).R2(true)) {
            lx0Var.run();
            l21.o(getParentActivity(), str, false, null);
            return;
        }
        ek.l0(getParentActivity(), this.Ka, str, true, new qp1((byte) 1, lx0Var, this, str));
    }

    public final void W9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        afb v = afb.v(this.currentAccount, false);
        if (l.longValue() > 0 && bool.booleanValue()) {
            z = true;
        }
        v.h0(j, j2, z, true);
    }

    public final void Wa(int i) {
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
                File r0 = cm.r0(null, false);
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
                    this.r8 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
                return;
            } catch (Exception e) {
                pj4.g(e, true);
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
                if (dg2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                fn8 fn8Var = new fn8(0, z, true, this);
                if (this.j4 == 9) {
                    fn8Var.M = (byte) 1;
                    fn8Var.N = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !dg2.N(chat) && this.e.slowmode_enabled) {
                        fn8Var.M = (byte) 10;
                        fn8Var.N = true;
                    } else {
                        if (this.K5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        fn8Var.M = b;
                        fn8Var.N = z2;
                    }
                }
                fn8Var.b0 = new y2a(this, (byte) 19);
                presentFragment(fn8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = cm.t0(false);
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
                        this.r8 = t0.getAbsolutePath();
                    }
                    startActivityForResult(intent2, 2);
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Wb(ViewGroup viewGroup) {
        if (this.m0 != null && !this.inPreviewMode && !this.vb && this.Ja == null && (this.fragmentView instanceof FrameLayout)) {
            ca5 ca5Var = this.N;
            if (ca5Var != null) {
                ca5 ca5Var2 = this.M;
                if (ca5Var2 == null) {
                    ca5Var2 = ca5Var;
                }
                z95 z95Var = new z95(ca5Var2, ca5Var);
                jn0 jn0Var = new jn0(z95Var, z95Var, z95Var);
                jn0Var.k = true;
                jn0Var.j = Y6();
                jn0Var.h = this.o1;
                jn0Var.i = viewGroup;
                jn0Var.g = this.I;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.a1 = jn0Var;
                aVar.b1 = z95Var;
            }
            this.actionBar.setMenuRise(cm.M(8.0f));
            this.m0.setSubMenuOverlayProvider(new on1(this, (byte) 0));
        }
    }

    public final void Wc() {
        Vc(false);
    }

    public final void X4(boolean z) {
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.j4 != 0 || this.v4 != 0 || (chatFull = this.v8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (muc.z(user) || (this.h == null && ((userFull = this.w8) == null || userFull.ttl_period == 0)))))) {
            r7 r7Var = this.h0;
            if (r7Var != null) {
                r7Var.e(8);
            }
            ss1 ss1Var = this.s1;
            if (ss1Var != null) {
                ss1Var.a.a(false, z);
            }
        } else {
            r7 r7Var2 = this.h0;
            if (r7Var2 != null) {
                r7Var2.e(0);
            }
            ss1 ss1Var2 = this.s1;
            if (ss1Var2 != null) {
                ss1Var2.a.a(true, z);
            }
        }
        r7 r7Var3 = this.y0;
        if (r7Var3 != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && chat.forum) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            r7Var3.e(i2);
        }
        ss1 ss1Var3 = this.s1;
        if (ss1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ss1Var3.setCommunityItemVisible(z2);
            final ss1 ss1Var4 = this.s1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = ss1Var4.I;
            ImageView imageView2 = ss1Var4.H;
            if (imageView2 != null && imageView != null) {
                ss1Var4.q0 = z3;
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
                                    ss1 ss1Var5 = ss1Var4;
                                    if (!z5) {
                                        ss1Var5.H.setVisibility(4);
                                        return;
                                    } else {
                                        ss1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    ss1 ss1Var6 = ss1Var4;
                                    if (!z6) {
                                        ss1Var6.I.setVisibility(4);
                                        return;
                                    } else {
                                        ss1Var6.getClass();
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
                                    ss1 ss1Var5 = ss1Var4;
                                    if (!z5) {
                                        ss1Var5.H.setVisibility(4);
                                        return;
                                    } else {
                                        ss1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    ss1 ss1Var6 = ss1Var4;
                                    if (!z6) {
                                        ss1Var6.I.setVisibility(4);
                                        return;
                                    } else {
                                        ss1Var6.getClass();
                                        return;
                                    }
                            }
                        }
                    }).start();
                }
            }
            TLRPC.EncryptedChat encryptedChat2 = this.h;
            if (encryptedChat2 != null) {
                this.s1.g(encryptedChat2.ttl, z);
            } else {
                TLRPC.UserFull userFull2 = this.w8;
                if (userFull2 != null) {
                    this.s1.g(userFull2.ttl_period, z);
                } else {
                    TLRPC.ChatFull chatFull3 = this.v8;
                    if (chatFull3 != null) {
                        this.s1.g(chatFull3.ttl_period, z);
                    }
                }
            }
        }
        if (this.x0 != null && (chatFull2 = this.v8) != null) {
            if (!chatFull2.can_delete_channel && dg2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || dg2.t0(chat4)) {
                    z4 = false;
                }
            }
            r7 r7Var4 = this.x0;
            if (z4) {
                i3 = 0;
            }
            r7Var4.e(i3);
        }
        s();
    }

    public final void X5() {
        if (this.e1 != null && this.n2 == null && getParentActivity() != null) {
            mq0 mq0Var = new mq0(getParentActivity(), this.Ka);
            this.n2 = mq0Var;
            this.e1.addView(mq0Var, zdf.o(-1, -2));
            this.e1.i(10, this.n2);
            this.e1.h(this.n2);
        }
    }

    public final ArrayList X6() {
        iv1 iv1Var = this.G0;
        if (iv1Var != null) {
            return iv1Var.T;
        }
        return null;
    }

    public final boolean X7() {
        if (!hwa.C0) {
            return false;
        }
        return true;
    }

    public final void X8(lx0 lx0Var, String str) {
        if (ep7.s1(this.currentAccount).R2(false)) {
            lx0Var.run();
            getParentActivity();
            l21.p(str);
            return;
        }
        ek.l0(getParentActivity(), this.Ka, str, false, new qp1((byte) 0, lx0Var, this, str));
    }

    public final void X9(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = on6.M0(2131745897, null);
        if (dg2.p0(this.e)) {
            i = 2131745901;
        } else {
            i = 2131745902;
        }
        SpannableStringBuilder V2 = cm.V2(on6.a0(null, null, i, gl3.s(j)));
        if (l.longValue() > 0) {
            str = on6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        ek.f0(parentActivity, M0, V2, str, on6.M0(2131751776, null), new xp1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void Xa(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Xa(int):void");
    }

    public final void Xb() {
        cm.D3(5.0f, this.D0, null);
        uy0.APP_ERROR.a();
        ot1 ot1Var = this.d0;
        for (int i = 0; i < ot1Var.getChildCount(); i++) {
            cm.D3(5.0f, ot1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            cm.D3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void Xc() {
        float f;
        int i;
        float f2;
        a41 a41Var;
        au1 au1Var;
        ot1 ot1Var;
        if (this.ja && this.D0 != null) {
            if (this.Va <= 0 || this.kb != 0.0f) {
                float w7 = w7(cm.M(7.0f));
                if (this.Nb) {
                    f = cm.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(w7, f);
                zt1 zt1Var = this.G1;
                if (zt1Var != null) {
                    i = cm.M(zt1Var.I * 35.0f);
                } else {
                    i = 0;
                }
                float a7 = (a7() * cm.M(43.0f)) + max + i;
                float f3 = this.V9;
                this.W9 = a7;
                this.V9 = x7(akc.a) + cm.M(4.0f) + this.Y9 + a7;
                if (this.actionBar.getVisibility() == 0 || this.Ja != null) {
                    this.V9 += this.actionBar.getMeasuredHeight();
                }
                this.X9 = 0;
                this.V9 = this.V9 + this.gb + this.Z9;
                if (this.kb != 0.0f && (ot1Var = this.d0) != null && ot1Var.getVisibility() == 0) {
                    float f4 = this.V9;
                    f2 = this.kb * (this.d0.getMeasuredHeight() - cm.M(44.0f));
                    this.V9 = f4 - f2;
                } else {
                    f2 = 0.0f;
                }
                hn1 hn1Var = this.r3;
                if (hn1Var != null) {
                    hn1Var.setTranslationY(((this.D0.getTranslationY() + this.V9) + this.ga) - cm.M(30.0f));
                    float f5 = this.V9;
                    float f6 = this.ga;
                    this.V9 = f5 + f6;
                    this.X9 = (int) (this.X9 + f6);
                }
                ft1 ft1Var = this.p3;
                if (ft1Var != null) {
                    ft1Var.setTranslationY((((this.D0.getTranslationY() - f2) + this.V9) + this.aa) - cm.M(4.0f));
                    ad();
                }
                bd();
                xs1 xs1Var = this.D0;
                if (xs1Var != null && this.F0 != null && this.G0 != null) {
                    int paddingTop = xs1Var.getPaddingTop();
                    int paddingBottom = this.D0.getPaddingBottom();
                    F5();
                    if (this.D0.getPaddingTop() != paddingTop || this.D0.getPaddingBottom() != paddingBottom) {
                        T7();
                    }
                    this.D0.setTopGlowOffset((int) ((this.V9 - this.X9) - cm.M(4.0f)));
                    if (this.da != 0) {
                        if (SystemClock.elapsedRealtime() > this.ea) {
                            this.da = 0;
                        } else if (this.V9 > f3) {
                            int childCount = this.D0.getChildCount();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= childCount) {
                                    break;
                                }
                                View childAt = this.D0.getChildAt(i2);
                                if (childAt instanceof bf2) {
                                    bf2 bf2Var = (bf2) childAt;
                                    if (bf2Var.getMessageObject() != null && bf2Var.getMessageObject().f1() == this.da) {
                                        float f7 = this.V9;
                                        float min = Math.min(f7 - f3, (f7 - childAt.getY()) - bf2Var.getVoiceHeaderTop());
                                        if (min > 0.0f) {
                                            this.D0.scrollBy(0, -((int) Math.ceil(min)));
                                        }
                                    }
                                }
                                i2++;
                            }
                        }
                    }
                    if (f3 != this.V9 && this.Kb == 0) {
                        int childCount2 = this.D0.getChildCount();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= childCount2) {
                                break;
                            }
                            View childAt2 = this.D0.getChildAt(i3);
                            this.D0.getClass();
                            if (RecyclerView.U(childAt2) == this.G0.b() - 1) {
                                float f8 = this.V9;
                                if (childAt2.getTop() > f8) {
                                    this.D0.scrollBy(0, (int) (childAt2.getTop() - f8));
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (!n8() && !this.U4 && this.Kb == 0 && this.f8 != null && this.D0 != null && ((au1Var = this.h2) == null || au1Var.getVisibility() != 0)) {
                        this.D0.scrollBy(0, (int) (f3 - this.V9));
                    }
                }
                this.ja = false;
                w41 w41Var = w41.x;
                if (w41Var != null && (a41Var = w41Var.e) != null) {
                    a41Var.updatePosition();
                }
                F5();
            }
        }
    }

    public final void Y4() {
        if (this.vb) {
            return;
        }
        if (f8()) {
            cm.X2(getParentActivity(), this.classGuid);
        } else {
            cm.Y2(getParentActivity(), this.classGuid);
        }
    }

    public final void Y5() {
        if (getParentActivity() != null && getParentActivity() != null && this.b2 == null) {
            f61 f61Var = new f61(this, getParentActivity(), this, this.Ka, (byte) 1);
            this.b2 = f61Var;
            f61Var.d1 = a();
            f61 f61Var2 = this.b2;
            f61Var2.r1 = true;
            f61Var2.g3 = new qu1(this);
        }
    }

    public final b95 Y6() {
        zw1 zw1Var = this.Ja;
        if (zw1Var != null) {
            return zw1Var.Y6();
        }
        return this.glassEngine;
    }

    public final boolean Y7() {
        if (!dg2.c0(this.e) || this.A4) {
            if (dg2.p0(this.e) && c() == 0 && !this.l4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void Y8(java.lang.String r9, defpackage.ug7 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Y8(java.lang.String, ug7, boolean):void");
    }

    public final void Y9(long j, long j2) {
        afb.v(this.currentAccount, false).z(j, j2, new ip1(this, j, j2, (byte) 0));
    }

    public final boolean Ya(TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline) {
        if (this.B8 != 0 && !tL_inlineButtonTypeSwitchInline.same_peer && this.parentLayout != null) {
            String str = "@" + this.f.username + " " + tL_inlineButtonTypeSwitchInline.query;
            if (this.B8 == this.o6) {
                this.B8 = 0L;
                this.d0.setFieldText(str);
                return true;
            }
            getMediaDataController().U1(this.B8, 0L, str, null, null, null, null, 0L, false, false, null);
            if (this.parentLayout.getFragmentStack().size() > 1) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if ((eVar instanceof zw1) && ((zw1) eVar).o6 == this.B8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = gl3.B(this.B8);
                long j = this.B8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = gl3.D(j);
                    long j2 = this.B8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                H4();
                presentFragment(new zw1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void Yb() {
        ug7 ug7Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.r6;
            if (ug7Var == null && sparseArrayArr[i].size() != 0) {
                ug7Var = (ug7) this.J6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.s6[i].clear();
            this.t6[i].clear();
        }
        if (getParentActivity() != null && ug7Var != null && ((ug7.W4(ug7Var.k) || ug7Var.l4()) && ug7Var.F0() != null)) {
            TLRPC.Document F0 = ug7Var.F0();
            kj4.H(this.currentAccount);
            File L = kj4.L(F0, null, false, true);
            TLRPC.Message message = ug7Var.k;
            if (message != null && message.attachPath != null && (L == null || !L.exists())) {
                L = new File(ug7Var.k.attachPath);
            }
            if (L != null && L.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!ug7.Q4(ug7Var.k) && !ug7Var.l4()) {
                    intent.setType(ug7Var.u1());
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
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, sb.toString(), L));
                        intent.setFlags(1);
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(L));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131745057, null)), 500);
            }
        }
        F7();
        od(0, true);
        Od(false);
        Bd();
    }

    public final void Yc() {
        FrameLayout frameLayout;
        ot1 ot1Var;
        vy1 vy1Var;
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29 && (frameLayout = this.Z) != null) {
            int width = frameLayout.getWidth();
            int height = this.Z.getHeight();
            Rect rect = this.Od;
            if (width > 0 && height > 0 && (ot1Var = this.d0) != null && ot1Var.getVisibility() == 0 && this.d0.getAlpha() > 0.0f && (vy1Var = this.d0.s2) != null && vy1Var.getVisibility() == 0) {
                View audioVideoButtonContainer = this.d0.getAudioVideoButtonContainer();
                View sendButtonInternal = this.d0.getSendButtonInternal();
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
                    FrameLayout frameLayout2 = this.d0.s2;
                    int i = 0;
                    while (frameLayout2 != null && frameLayout2 != this.Z) {
                        i += Math.round(frameLayout2.getTranslationY()) + frameLayout2.getTop();
                        ViewParent parent = frameLayout2.getParent();
                        if (parent instanceof View) {
                            frameLayout2 = (View) parent;
                        } else {
                            frameLayout2 = null;
                        }
                    }
                    if (frameLayout2 == this.Z) {
                        int M = cm.M(44.0f);
                        if (z2 && (sendButtonInternal instanceof j12)) {
                            M = Math.max(M, ((j12) sendButtonInternal).l());
                        }
                        int d = y40.d(4.0f, (width - (width - this.d0.getRight())) - M, 0);
                        int d2 = y40.d(4.0f, i, 0);
                        int min = Math.min(height, cm.M(4.0f) + this.d0.s2.getHeight() + i);
                        if (min > d2 && width > d) {
                            if (!this.Qd || rect.left != d || rect.top != d2 || rect.right != width || rect.bottom != min) {
                                rect.set(d, d2, width, min);
                                this.Z.setSystemGestureExclusionRects(this.Pd);
                                this.Qd = true;
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            if (this.Qd) {
                rect.setEmpty();
                this.Z.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
                this.Qd = false;
            }
        }
    }

    @Override
    public final void Z(ArrayList arrayList) {
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            ot1Var.Z2();
            ot1Var.g8 = arrayList;
            ot1Var.h8 = true;
            ot1Var.invalidate();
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

    public final void Z4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.Z4():void");
    }

    public final void Z5(ug7 ug7Var, pg7 pg7Var, boolean z) {
        ko1 ko1Var;
        if (ug7Var == null) {
            SparseArray[] sparseArrayArr = this.r6;
            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 0) {
                return;
            }
        }
        TLRPC.User user = this.f;
        TLRPC.Chat chat = this.e;
        TLRPC.EncryptedChat encryptedChat = this.h;
        TLRPC.ChatFull chatFull = this.v8;
        long j = this.g7;
        int c = (int) c();
        int i = this.j4;
        ko1 ko1Var2 = new ko1(this, (byte) 20);
        if (z) {
            ko1Var = new ko1(this, (byte) 21);
        } else {
            ko1Var = null;
        }
        ko1 ko1Var3 = ko1Var;
        ek.y(this, user, chat, encryptedChat, chatFull, j, ug7Var, this.r6, pg7Var, c, i, null, ko1Var2, ko1Var3, this.Ka);
    }

    public final pg7 Z6(long j) {
        return (pg7) this.S6.f(j);
    }

    public final boolean Z7() {
        return muc.w(this.f);
    }

    public final void Z8(String str) {
        o.c(str, this.currentAccount, this.p1, null, this.Ka);
    }

    public final void Z9(ArrayList arrayList) {
        ekc ekcVar;
        if (arrayList != null && (ekcVar = this.j2) != null && ekcVar.a0) {
            for (int i = 0; i < arrayList.size(); i++) {
                ug7 ug7Var = (ug7) arrayList.get(i);
                if (ug7Var != null && ug7Var.D == 36) {
                    TLRPC.MessageMedia o1 = ug7.o1(ug7Var.k);
                    ConcurrentHashMap concurrentHashMap = amd.a;
                    if (o1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!ug7Var.V2) {
                            ug7Var.V2 = true;
                            ug7Var.n0(null);
                        }
                    }
                }
                if (ug7Var != null && ug7Var.U2() && !ug7Var.T3() && ug7Var.d1() != 0 && !ug7Var.V2) {
                    ug7Var.V2 = true;
                    ug7Var.n0(null);
                }
            }
        }
    }

    public final void Za(int i, ug7 ug7Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = on6.u(ug7Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(ug7Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        ug7 ug7Var2 = new ug7(this.currentAccount, tL_message, false, false);
        ug7Var2.D = 10;
        ug7Var2.U = ed2.b;
        ug7Var2.l0 = true;
        ug7Var2.m1 = v7(ug7Var.X);
        this.G0.T.add(i, ug7Var2);
    }

    public final void Zb(int i, ug7 ug7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ka, getParentActivity());
        String M0 = on6.M0(2131745018, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                eeVar.X = on6.M0(2131754054, null);
            } else {
                String i2 = cyb.i(new StringBuilder("+"), getUserConfig().f().phone, om8.g());
                TLRPC.User user2 = this.f;
                eeVar.X = cm.V2(on6.a0("AreYouSureShareMyContactInfoUser", null, 2131754052, i2, gz2.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            eeVar.X = on6.M0(2131754055, null);
        }
        alertDialog$Builder.j(on6.M0(2131745059, null), new xf(this, i, ug7Var, (byte) 3));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        showDialog(eeVar);
    }

    public final void Zc(boolean z) {
        cu6 cu6Var;
        ArrayList arrayList;
        boolean z2;
        iv1 iv1Var;
        iv1 iv1Var2;
        pg7 pg7Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        ug7 ug7Var;
        ArrayList arrayList2 = new ArrayList(l47.d0(this.currentAccount).c1);
        if (this.Xb == null) {
            this.Xb = new cu6();
        }
        cu6 cu6Var2 = this.Wb;
        if (cu6Var2 == null) {
            this.Wb = new cu6();
        } else {
            cu6Var2.b();
        }
        this.G0.T.clear();
        this.Xb.b();
        cu6 cu6Var3 = null;
        cu6 cu6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            cu6Var = this.S6;
            arrayList = this.P6;
            z2 = true;
            if (i >= size) {
                break;
            }
            ug7 ug7Var2 = (ug7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    ug7Var = (ug7) arrayList.get(i2);
                    if (ug7.B0(ug7Var.k) == ug7.B0(ug7Var2.k) && ug7Var.f1() == ug7Var2.f1()) {
                        break;
                    }
                    i2++;
                } else {
                    ug7Var = null;
                    break;
                }
            }
            if (ug7Var2.m1 == 0) {
                if (ug7Var == null) {
                    ug7Var2.K(true);
                } else {
                    ug7Var2.z0 = ug7Var.z0;
                    ug7Var2.y0 = ug7Var.y0;
                }
            }
            if (ug7Var != null) {
                ug7Var2.n2 = ug7Var.n2;
                if (this.G0.R && ug7Var2.m1 != 0) {
                    ug7Var.N(ug7Var2);
                } else {
                    ug7Var2.N(ug7Var);
                }
            } else if (ug7Var2.m1 == 0) {
                int i3 = Vd;
                Vd = i3 + 1;
                ug7Var2.m1 = i3;
            }
            ug7Var2.X2 = null;
            TLRPC.Message message2 = ug7Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            ug7Var2.T3();
            if (ug7Var2.E2()) {
                pg7 pg7Var2 = (pg7) cu6Var.f(ug7Var2.e1());
                if (pg7Var2 == null) {
                    pg7Var2 = new pg7();
                    pg7Var2.n = this.wb;
                    long d1 = ug7Var2.d1();
                    pg7Var2.a = d1;
                    cu6Var.k(d1, pg7Var2);
                } else if (cu6Var3 == null || cu6Var3.h(ug7Var2.d1()) < 0) {
                    if (cu6Var4 == null) {
                        cu6Var4 = new cu6();
                    }
                    cu6Var4.k(ug7Var2.d1(), pg7Var2);
                }
                ArrayList arrayList3 = pg7Var2.d;
                if (cu6Var3 == null) {
                    cu6Var3 = new cu6();
                }
                cu6Var3.k(pg7Var2.a, pg7Var2);
                if (pg7Var2.d(ug7Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((ug7) arrayList3.get(i4)).f1() != ug7Var2.f1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(ug7Var2);
                            break;
                        }
                    }
                }
            } else if (ug7Var2.e1() != 0) {
                ug7Var2.k.grouped_id = 0L;
                ug7Var2.e = 0L;
            }
            this.G0.T.add(ug7Var2);
            this.Xb.k(ug7Var2.f1(), ug7Var2);
            i++;
        }
        if (cu6Var3 != null) {
            for (int i5 = 0; i5 < cu6Var3.m(); i5++) {
                pg7 pg7Var3 = (pg7) cu6Var3.n(i5);
                Collections.sort(pg7Var3.d, new wa((byte) 20));
                pg7Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.I3 != null && TextUtils.isEmpty(this.L3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ug7 ug7Var3 = (ug7) arrayList.get(i6);
                if (ug7Var3 != null && (message = ug7Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= ug7Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.I3.f(ug7Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(ug7Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            ug7 ug7Var4 = (ug7) arrayList4.get(i8);
            if (!this.Xb.d(ug7Var4.f1())) {
                ug7Var4.X2 = null;
                TLRPC.Message message3 = ug7Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.G0.T.add(ug7Var4);
                this.Xb.k(ug7Var4.f1(), ug7Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.G0.T.size();
            iv1Var = this.G0;
            if (i9 >= size2) {
                break;
            }
            ug7 ug7Var5 = (ug7) iv1Var.T.get(i9);
            if (ug7Var5.E2() && (pg7Var = (pg7) cu6Var.f(ug7Var5.d1())) != null) {
                ArrayList arrayList5 = pg7Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    ug7 ug7Var6 = (ug7) arrayList5.get(size3);
                    if (ug7Var6 != ug7Var5 && !this.Xb.d(ug7Var6.f1())) {
                        this.G0.T.add(i9, ug7Var6);
                        this.Xb.k(ug7Var6.f1(), ug7Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(iv1Var.T, new wa((byte) 21));
        ug7 ug7Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.G0.T.size();
            iv1Var2 = this.G0;
            if (i10 >= size4) {
                break;
            }
            ug7 ug7Var8 = (ug7) iv1Var2.T.get(i10);
            if (this.wb && ug7Var8 != null && i10 == 0) {
                Za(i10, ug7Var8);
                i10++;
            }
            if (!this.wb && ug7Var7 != null && ug7Var8.X != ug7Var7.X) {
                Za(i10, ug7Var7);
                i10++;
            }
            cu6 cu6Var5 = this.Wb;
            int i11 = ug7Var8.X;
            ArrayList arrayList6 = (ArrayList) cu6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = ny6.q(this.Wb, i11);
            }
            arrayList6.add(ug7Var8);
            if (this.wb && ug7Var7 != null && i11 != ug7Var7.X) {
                Za(i10, ug7Var8);
                i10++;
            }
            if (!this.wb && i10 >= this.G0.T.size() - 1) {
                Za(this.G0.T.size(), ug7Var8);
                i10++;
            }
            i10++;
            ug7Var7 = ug7Var8;
        }
        iv1Var2.S = l47.d0(this.currentAccount).Z1();
        if (z) {
            this.G0.O();
            this.G0.J(true);
            if (this.G0.R ? getMediaDataController().P0 == 0 || !this.G0.T.isEmpty() : !this.b7 || !arrayList.isEmpty() || this.G0.x >= 0) {
                z2 = false;
            }
            yc(z2);
            if (this.D0 != null) {
                a6(false);
                if (this.G0.R ? getMediaDataController().P0 != 0 || !this.G0.T.isEmpty() : this.b7 || !arrayList.isEmpty() || this.G0.x >= 0) {
                    this.i1.setVisibility(8);
                    this.D0.setEmptyView(null);
                    return;
                }
                this.D0.setEmptyView(this.i1);
                xs1 xs1Var = this.D0;
                xs1Var.Q0(xs1Var.D1());
            }
        }
    }

    public long a() {
        return this.o6;
    }

    public final void a5(int i, View view, boolean z) {
        int i2;
        if (view != null) {
            float f = ((float[]) this.Nd.b)[i];
            float f2 = (1.0f - this.Id.e) * (1.0f - this.Gd.e) * f;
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

    public final void a6(boolean z) {
        TLRPC.User user;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.User user2;
        TLRPC.Chat chat;
        int i;
        TL_account.TL_businessIntro tL_businessIntro2;
        if ((this.i1 == null || z) && getParentActivity() != null) {
            FrameLayout frameLayout = this.i1;
            if (frameLayout == null) {
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                this.i1 = frameLayout2;
                frameLayout2.setVisibility(4);
                this.p1.addView(this.i1, 3, zdf.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.i1.setTranslationX(s7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.G0.R) {
                TextView textView = new TextView(getParentActivity());
                this.t2 = textView;
                textView.setText(on6.M0(2131747820, null));
                this.t2.setTextSize(1, 14.0f);
                this.t2.setGravity(17);
                m7c.X(this.t2, j6c.Tc, getResourceProvider());
                Ob(cm.M(6.0f), this.t2);
                this.t2.setTypeface(cm.o());
                this.t2.setPadding(cm.M(10.0f), cm.M(2.0f), cm.M(10.0f), cm.M(3.0f));
                this.i1.addView(this.t2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (e8()) {
                dh9 dh9Var = new dh9(getParentActivity(), this.j4, this.v4, this.i4, getResourceProvider());
                this.m1 = dh9Var;
                Ob(cm.M(24.0f), dh9Var);
                this.i1.addView(this.m1, zdf.e(-2, -2, 17));
            } else if (this.j4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.h4;
                f6c resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i3 = j6c.Tc;
                j6c.u0(i3, resourceProvider);
                j6c.t0(i3);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231101);
                linearLayout.addView(imageView, zdf.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                m7c.X(textView2, i3, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(cm.M(208.0f));
                textView2.setText(cm.V2(on6.M0(2131752677, null)));
                linearLayout.addView(textView2, zdf.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                m7c.X(textView3, i3, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(cm.M(208.0f));
                String str2 = tL_businessChatLink.link;
                r61[] r61VarArr = r61.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(j6c.W(503316480, 503316480, 5, 5));
                textView3.setPadding(cm.M(7.0f), 0, cm.M(7.0f), 0);
                textView3.setOnClickListener(new s(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, zdf.t(-2, -2, 49, 17, 0, 17, 17));
                this.n1 = linearLayout;
                Ob(cm.M(24.0f), linearLayout);
                this.i1.addView(this.n1, zdf.e(-2, -2, 17));
            } else if ((this.ha != null && this.f != null && !this.n) || (this.w8 != null && a() != getUserConfig().e() && ((this.w8.contact_require_premium && !getUserConfig().p()) || this.w8.send_paid_messages_stars > afb.v(this.currentAccount, false).m().amount))) {
                cd2 cd2Var = new cd2(getParentActivity(), this.currentAccount, this.ha, this.Ka);
                this.k1 = cd2Var;
                Ob(cm.M(16.0f), cd2Var);
                dd();
                this.k1.setListener(new zq1(this, (byte) 4));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.j1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.j1.setGravity(17);
                this.j1.addView(this.k1, zdf.e(-2, -2, 17));
                this.i1.addView(this.j1, zdf.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.w8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.k1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.k1.setSticker(this.w8.business_intro.sticker);
                }
                cd();
            } else if (this.h == null) {
                if (this.A4 && this.j4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    nv1 nv1Var = this.p1;
                    xw1 xw1Var = this.Ka;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    linearLayout3.setBackground(j6c.e0(cm.M(18.0f), linearLayout3, nv1Var, xw1Var));
                    linearLayout3.setPadding(cm.M(16.0f), cm.M(12.0f), cm.M(16.0f), cm.M(12.0f));
                    linearLayout3.setOrientation(1);
                    xf0 xf0Var = new xf0(parentActivity2);
                    if (j6c.g1(xw1Var)) {
                        i = j6c.Da;
                    } else {
                        i = j6c.Tc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    wz8.w(textView4, 1, 15.0f);
                    m7c.X(textView4, i, xw1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(cm.M(210.0f));
                    textView4.setText(on6.M0(2131754257, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    m7c.X(textView5, i, xw1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(cm.M(160.0f));
                    textView5.setText(on6.M0(2131743543, null));
                    linearLayout3.addView(xf0Var, zdf.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, zdf.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, zdf.r(-2, -2, 1));
                    TLRPC.Document V = l47.d0(ztc.w0).V("🥳");
                    if (V != null) {
                        oyb d = av3.d(V.thumbs, j6c.W6, 0.2f, false);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        xf0Var.o(qy5.b(V), null, "tgs", d, null);
                    }
                    this.i1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!n8() && this.j4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !dg2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    nv1 nv1Var2 = this.p1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    fb2 fb2Var = new fb2(parentActivity3, nv1Var2, i2, this.Ka);
                    this.q1 = fb2Var;
                    this.i1.addView(fb2Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.q1.setStatusText(cm.V2(on6.M0(2131749123, null)));
                    }
                } else {
                    if (n8() && this.j4 == 0) {
                        str = this.y4 ? on6.M0(2131747836, null) : on6.M0(2131747778, null);
                    } else if (this.j4 == 1) {
                        str = on6.M0(2131747771, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && ep7.K2(user3)) {
                                str = on6.M0(2131749234, null);
                            }
                        }
                        if (this.j4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = on6.M0(2131747803, null);
                        }
                    }
                    if (str == null) {
                        cd2 cd2Var2 = new cd2(getParentActivity(), this.currentAccount, this.ha, this.Ka);
                        this.k1 = cd2Var2;
                        Ob(cm.M(16.0f), cd2Var2);
                        dd();
                        this.k1.setListener(new zq1(this, (byte) 5));
                        TLRPC.UserFull userFull2 = this.w8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.k1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.k1.setSticker(this.w8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.j1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.j1.setGravity(17);
                        this.j1.addView(this.k1, zdf.e(-2, -2, 17));
                        this.i1.addView(this.j1, zdf.e(-1, -2, 17));
                        cd();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.t2 = textView6;
                    textView6.setText(str);
                    this.t2.setTextSize(1, 14.0f);
                    this.t2.setGravity(17);
                    m7c.X(this.t2, j6c.Tc, getResourceProvider());
                    Ob(cm.M(30.0f), this.t2);
                    this.t2.setTypeface(cm.o());
                    this.t2.setPadding(cm.M(9.0f), cm.M(2.0f), cm.M(9.0f), cm.M(3.0f));
                    this.i1.addView(this.t2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.q1 = new fb2(getParentActivity(), this.p1, 0, this.Ka);
                int i4 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                fb2 fb2Var2 = this.q1;
                TLRPC.User user4 = this.f;
                if (i4 == 0) {
                    fb2Var2.setStatusText(on6.a0(null, null, 2131751092, muc.k(user4, true)));
                } else {
                    fb2Var2.setStatusText(on6.a0(null, null, 2131751093, muc.k(user4, true)));
                }
                this.i1.addView(this.q1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final float a7() {
        zw1 zw1Var = this.Ja;
        if (zw1Var != null) {
            this = zw1Var;
        }
        lt1 lt1Var = this.H1;
        if (lt1Var == null) {
            return 0.0f;
        }
        return lt1Var.b;
    }

    public final boolean a8() {
        if (this.j4 == 1) {
            return true;
        }
        return false;
    }

    public final void a9(String str) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", gz2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void aa() {
        this.U4 = true;
        if (this.H6) {
            sr7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new g50(messagesStorage, c(), this.o6, new fp1(this, (byte) 1), (byte) 11));
            return;
        }
        sr7 messagesStorage2 = getMessagesStorage();
        TLRPC.TL_messages_getUnreadMentions tL_messages_getUnreadMentions = new TLRPC.TL_messages_getUnreadMentions();
        tL_messages_getUnreadMentions.peer = getMessagesController().j1(this.o6);
        tL_messages_getUnreadMentions.limit = 1;
        if (this.A4) {
            tL_messages_getUnreadMentions.top_msg_id = (int) this.v4;
            tL_messages_getUnreadMentions.flags |= 1;
        }
        tL_messages_getUnreadMentions.add_offset = this.G6 - 1;
        getConnectionsManager().sendRequest(tL_messages_getUnreadMentions, new lm(this, messagesStorage2, (byte) 15));
    }

    public final void ab(Bundle bundle, ug7 ug7Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && dg2.V(chat) && !dg2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().M0(Long.valueOf(this.e.linked_monoforum_id)) != null && !dg2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                ep7 messagesController = getMessagesController();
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
        TLRPC.Message message = ug7Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = gl3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final boolean ac() {
        if (Y7() && this.I5 == null && this.K5 == null) {
            if (this.j4 != 8 && Y7() && this.e != null) {
                TLRPC.TL_forumTopic f = getMessagesController().m4.f(this.e.id, 1L);
                if (this.j4 != 8) {
                    if (f != null) {
                        if (f.closed && !dg2.i(this.currentAccount, this.e, f)) {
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

    public final void ad() {
        float q7 = q7(this.p3.getY()) - this.D0.getY();
        int backgroundSizeY = this.p1.getBackgroundSizeY();
        ft1 ft1Var = this.p3;
        float translationX = ft1Var.getTranslationX();
        if (ft1Var.U && ft1Var.R == q7 && ft1Var.S == translationX && ft1Var.T == backgroundSizeY) {
            return;
        }
        ft1 ft1Var2 = this.p3;
        ft1Var2.f0(q7, ft1Var2.getTranslationX(), 0.0f, backgroundSizeY);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.E5));
        hashSet.add(Integer.valueOf(j6c.u5));
        hashSet.add(Integer.valueOf(j6c.k5));
        hashSet.add(Integer.valueOf(j6c.c5));
        hashSet.add(Integer.valueOf(j6c.b5));
        hashSet.add(Integer.valueOf(j6c.R9));
        hashSet.add(Integer.valueOf(j6c.X9));
        hashSet.add(Integer.valueOf(j6c.ia));
        hashSet.add(Integer.valueOf(j6c.ca));
        hashSet.add(Integer.valueOf(j6c.ha));
        hashSet.add(Integer.valueOf(j6c.ga));
        hashSet.add(Integer.valueOf(j6c.fa));
        hashSet.add(Integer.valueOf(j6c.ea));
        hashSet.add(Integer.valueOf(j6c.da));
        hashSet.add(Integer.valueOf(j6c.Wc));
        hashSet.add(Integer.valueOf(j6c.ag));
        hashSet.add(Integer.valueOf(j6c.Ud));
        hashSet.add(Integer.valueOf(j6c.Td));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.sf));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.of));
        hashSet.add(Integer.valueOf(j6c.qf));
        hashSet.add(Integer.valueOf(j6c.pf));
        hashSet.add(Integer.valueOf(j6c.De));
        hashSet.add(Integer.valueOf(j6c.eg));
        hashSet.add(Integer.valueOf(j6c.Gl));
        hashSet.add(Integer.valueOf(j6c.gf));
        hashSet.add(Integer.valueOf(j6c.Pe));
        hashSet.add(Integer.valueOf(j6c.n7));
        hashSet.add(Integer.valueOf(j6c.q7));
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.pj));
        hashSet.add(Integer.valueOf(j6c.tf));
        hashSet.add(Integer.valueOf(j6c.Mf));
        hashSet.add(Integer.valueOf(j6c.Uf));
        hashSet.add(Integer.valueOf(j6c.Me));
        hashSet.add(Integer.valueOf(j6c.Nf));
        hashSet.add(Integer.valueOf(j6c.Je));
        hashSet.add(Integer.valueOf(j6c.He));
        hashSet.add(Integer.valueOf(j6c.Fe));
        hashSet.add(Integer.valueOf(j6c.Ee));
        hashSet.add(Integer.valueOf(j6c.p9));
        hashSet.add(Integer.valueOf(j6c.o9));
        hashSet.add(Integer.valueOf(j6c.k9));
        hashSet.add(Integer.valueOf(j6c.j9));
        hashSet.add(Integer.valueOf(j6c.i9));
        hashSet.add(Integer.valueOf(j6c.e9));
        hashSet.add(Integer.valueOf(j6c.g9));
        hashSet.add(Integer.valueOf(j6c.c9));
        hashSet.add(Integer.valueOf(j6c.d9));
        hashSet.add(Integer.valueOf(j6c.U8));
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.O8));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.Cb));
        hashSet.add(Integer.valueOf(j6c.id));
        hashSet.add(Integer.valueOf(j6c.Ib));
        hashSet.add(Integer.valueOf(j6c.vd));
        hashSet.add(Integer.valueOf(j6c.ba));
        hashSet.add(Integer.valueOf(j6c.aa));
        hashSet.add(Integer.valueOf(j6c.Z9));
        hashSet.add(Integer.valueOf(j6c.Y9));
        hashSet.add(Integer.valueOf(j6c.Ac));
        hashSet.add(Integer.valueOf(j6c.bf));
        hashSet.add(Integer.valueOf(j6c.Cc));
        hashSet.add(Integer.valueOf(j6c.Bc));
        hashSet.add(Integer.valueOf(j6c.df));
        hashSet.add(Integer.valueOf(j6c.cf));
        hashSet.add(Integer.valueOf(j6c.gd));
        hashSet.add(Integer.valueOf(j6c.Ue));
        hashSet.add(Integer.valueOf(j6c.fd));
        hashSet.add(Integer.valueOf(j6c.Te));
        hashSet.add(Integer.valueOf(j6c.Bb));
        hashSet.add(Integer.valueOf(j6c.zc));
        hashSet.add(Integer.valueOf(j6c.Ab));
        hashSet.add(Integer.valueOf(j6c.yc));
        hashSet.add(Integer.valueOf(j6c.Fd));
        hashSet.add(Integer.valueOf(j6c.Lb));
        hashSet.add(Integer.valueOf(j6c.we));
        hashSet.add(Integer.valueOf(j6c.ve));
        hashSet.add(Integer.valueOf(j6c.wc));
        hashSet.add(Integer.valueOf(j6c.ue));
        hashSet.add(Integer.valueOf(j6c.vc));
        hashSet.add(Integer.valueOf(j6c.te));
        hashSet.add(Integer.valueOf(j6c.uc));
        hashSet.add(Integer.valueOf(j6c.se));
        hashSet.add(Integer.valueOf(j6c.tc));
        hashSet.add(Integer.valueOf(j6c.re));
        hashSet.add(Integer.valueOf(j6c.sc));
        hashSet.add(Integer.valueOf(j6c.qe));
        hashSet.add(Integer.valueOf(j6c.rc));
        hashSet.add(Integer.valueOf(j6c.pe));
        hashSet.add(Integer.valueOf(j6c.qc));
        hashSet.add(Integer.valueOf(j6c.oe));
        hashSet.add(Integer.valueOf(j6c.pc));
        hashSet.add(Integer.valueOf(j6c.ne));
        hashSet.add(Integer.valueOf(j6c.oc));
        hashSet.add(Integer.valueOf(j6c.me));
        hashSet.add(Integer.valueOf(j6c.nc));
        hashSet.add(Integer.valueOf(j6c.le));
        hashSet.add(Integer.valueOf(j6c.mc));
        hashSet.add(Integer.valueOf(j6c.ke));
        hashSet.add(Integer.valueOf(j6c.lc));
        hashSet.add(Integer.valueOf(j6c.je));
        hashSet.add(Integer.valueOf(j6c.kc));
        hashSet.add(Integer.valueOf(j6c.ge));
        hashSet.add(Integer.valueOf(j6c.ie));
        hashSet.add(Integer.valueOf(j6c.he));
        hashSet.add(Integer.valueOf(j6c.fe));
        hashSet.add(Integer.valueOf(j6c.gc));
        hashSet.add(Integer.valueOf(j6c.ee));
        hashSet.add(Integer.valueOf(j6c.fc));
        hashSet.add(Integer.valueOf(j6c.de));
        hashSet.add(Integer.valueOf(j6c.ec));
        hashSet.add(Integer.valueOf(j6c.ce));
        hashSet.add(Integer.valueOf(j6c.Xb));
        hashSet.add(Integer.valueOf(j6c.Wb));
        hashSet.add(Integer.valueOf(j6c.be));
        hashSet.add(Integer.valueOf(j6c.ae));
        hashSet.add(Integer.valueOf(j6c.Yb));
        hashSet.add(Integer.valueOf(j6c.ac));
        hashSet.add(Integer.valueOf(j6c.Zb));
        hashSet.add(Integer.valueOf(j6c.Xd));
        hashSet.add(Integer.valueOf(j6c.Wd));
        hashSet.add(Integer.valueOf(j6c.Zd));
        hashSet.add(Integer.valueOf(j6c.dc));
        hashSet.add(Integer.valueOf(j6c.Yd));
        hashSet.add(Integer.valueOf(j6c.Vd));
        hashSet.add(Integer.valueOf(j6c.cc));
        hashSet.add(Integer.valueOf(j6c.bc));
        hashSet.add(Integer.valueOf(j6c.Sd));
        hashSet.add(Integer.valueOf(j6c.Rd));
        hashSet.add(Integer.valueOf(j6c.Sb));
        hashSet.add(Integer.valueOf(j6c.Od));
        hashSet.add(Integer.valueOf(j6c.Rb));
        hashSet.add(Integer.valueOf(j6c.Nd));
        hashSet.add(Integer.valueOf(j6c.Md));
        hashSet.add(Integer.valueOf(j6c.Qb));
        hashSet.add(Integer.valueOf(j6c.Ld));
        hashSet.add(Integer.valueOf(j6c.Pb));
        hashSet.add(Integer.valueOf(j6c.Kd));
        hashSet.add(Integer.valueOf(j6c.Ob));
        hashSet.add(Integer.valueOf(j6c.Jd));
        hashSet.add(Integer.valueOf(j6c.Id));
        hashSet.add(Integer.valueOf(j6c.Gd));
        hashSet.add(Integer.valueOf(j6c.Cd));
        hashSet.add(Integer.valueOf(j6c.Kb));
        hashSet.add(Integer.valueOf(j6c.Bd));
        hashSet.add(Integer.valueOf(j6c.Kc));
        hashSet.add(Integer.valueOf(j6c.Ad));
        hashSet.add(Integer.valueOf(j6c.Jb));
        hashSet.add(Integer.valueOf(j6c.zd));
        hashSet.add(Integer.valueOf(j6c.hd));
        hashSet.add(Integer.valueOf(j6c.yd));
        hashSet.add(Integer.valueOf(j6c.xd));
        hashSet.add(Integer.valueOf(j6c.wd));
        hashSet.add(Integer.valueOf(j6c.ud));
        hashSet.add(Integer.valueOf(j6c.td));
        hashSet.add(Integer.valueOf(j6c.sd));
        hashSet.add(Integer.valueOf(j6c.rd));
        hashSet.add(Integer.valueOf(j6c.qd));
        hashSet.add(Integer.valueOf(j6c.ka));
        hashSet.add(Integer.valueOf(j6c.l7));
        hashSet.add(Integer.valueOf(j6c.tb));
        hashSet.add(Integer.valueOf(j6c.pd));
        hashSet.add(Integer.valueOf(j6c.od));
        hashSet.add(Integer.valueOf(j6c.Gb));
        hashSet.add(Integer.valueOf(j6c.nd));
        hashSet.add(Integer.valueOf(j6c.md));
        hashSet.add(Integer.valueOf(j6c.ld));
        hashSet.add(Integer.valueOf(j6c.Fb));
        hashSet.add(Integer.valueOf(j6c.Eb));
        hashSet.add(Integer.valueOf(j6c.kd));
        hashSet.add(Integer.valueOf(j6c.jd));
        hashSet.add(Integer.valueOf(j6c.Db));
        hashSet.add(Integer.valueOf(j6c.ed));
        hashSet.add(Integer.valueOf(j6c.dd));
        hashSet.add(Integer.valueOf(j6c.zb));
        hashSet.add(Integer.valueOf(j6c.yb));
        hashSet.add(Integer.valueOf(j6c.xb));
        hashSet.add(Integer.valueOf(j6c.wb));
        hashSet.add(Integer.valueOf(j6c.vb));
        hashSet.add(Integer.valueOf(j6c.ub));
        hashSet.add(Integer.valueOf(j6c.Sc));
        hashSet.add(Integer.valueOf(j6c.Qc));
        hashSet.add(Integer.valueOf(j6c.Pc));
        hashSet.add(Integer.valueOf(j6c.Xc));
        hashSet.add(Integer.valueOf(j6c.Vc));
        hashSet.add(Integer.valueOf(j6c.Uc));
        hashSet.add(Integer.valueOf(j6c.mb));
        hashSet.add(Integer.valueOf(j6c.lb));
        hashSet.add(Integer.valueOf(j6c.Oc));
        hashSet.add(Integer.valueOf(j6c.la));
        hashSet.add(Integer.valueOf(j6c.i8));
        hashSet.add(Integer.valueOf(j6c.h8));
        hashSet.add(Integer.valueOf(j6c.g8));
        hashSet.add(Integer.valueOf(j6c.f8));
        hashSet.add(Integer.valueOf(j6c.e8));
        hashSet.add(Integer.valueOf(j6c.d8));
        hashSet.add(Integer.valueOf(j6c.c8));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.ad));
        hashSet.add(Integer.valueOf(j6c.Zc));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.ja));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.v8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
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
        loa d = loa.d(messageMedia, this.o6, this.I5, this.p4, null, null, z, i2);
        d.K = d7();
        d.S = j;
        d.T = p7();
        d.V = this.B5;
        getSendMessagesHelper().q0(d);
        if (this.j4 == 0) {
            ha(false);
        }
        if (i == 0 || i == 1) {
            K4();
        }
        if (this.L5) {
            this.l6 = true;
        }
    }

    public final boolean b5() {
        boolean z;
        TLRPC.ChatFull chatFull = this.v8;
        if (chatFull != null && chatFull.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            cm.w1(getParentActivity().getCurrentFocus());
            ig6.i1(this, this.V1, this.W1, this.o6, false);
        }
        return z;
    }

    public final int b7(ug7 ug7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        bf2 bf2Var = this.O9;
        if (bf2Var == null) {
            bf2 bf2Var2 = new bf2(getParentActivity(), this.currentAccount, true, this.ib, this.Ka);
            this.O9 = bf2Var2;
            bf2Var = bf2Var2;
        }
        if (this.e == null && !muc.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        bf2Var.l6 = z2;
        bf2 bf2Var3 = this.O9;
        int i = this.j4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        bf2Var3.n6 = z3;
        if (i == 3 && this.vb) {
            z4 = true;
        } else {
            z4 = false;
        }
        bf2Var3.o6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        bf2Var3.p6 = z5;
        if (dg2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        bf2Var3.q6 = z6;
        this.O9.e7 = V7();
        this.O9.f7 = i8();
        this.O9.g7 = h8();
        return this.O9.p0(ug7Var, (pg7) this.S6.f(ug7Var.d1()), z);
    }

    public boolean b8() {
        if (this.p1.getKeyboardHeight() > cm.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void b9(TLRPC.ReactionCount reactionCount) {
        S5(true);
        fda.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Ka);
    }

    public final void ba(boolean z) {
        TLRPC.Chat chat;
        if (this.Na == null && (chat = this.e) != null && dg2.k(chat) && this.d0 != null && !dg2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers L1 = getMessagesController().L1(this.o6, false);
            this.Na = L1;
            if (L1 != null) {
                this.d0.J2(false, z);
            }
        }
    }

    public final boolean bb(View view, RectF rectF) {
        if (rectF != null && this.D0 != null && view != null) {
            RectF rectF2 = this.Kc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void bc() {
        if (getParentActivity() == null) {
            return;
        }
        d51.b0(this).t(on6.M0(2131743355, null), this.Ka).j();
    }

    public final void bd() {
        int i;
        et1 et1Var = this.q3;
        if (et1Var == null) {
            return;
        }
        et1Var.setTranslationX(s7() / 2.0f);
        this.q3.setTranslationY((((this.D0.getTranslationY() + this.V9) + this.fa) - cm.M(4.0f)) + cm.M(28.0f));
        float i2 = Utilities.i(cm.A1(this.fa, -this.q3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.q3.setAlpha(this.A3 * i2);
        et1 et1Var2 = this.q3;
        if (this.A3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        et1Var2.setVisibility(i);
        float U1 = cm.U1(0.5f, 1.0f, i2);
        this.q3.setScaleX(U1);
        this.q3.setScaleY(U1);
    }

    @Override
    public final long c() {
        int i;
        if (!this.A4 && (i = this.j4) != 3 && i != 5 && i != 8) {
            return 0L;
        }
        return this.v4;
    }

    public final void c5() {
        bf2 bf2Var;
        xu1 xu1Var;
        int i;
        if (!this.Wc && this.X3 && this.D0.K && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.D0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.D0.getChildAt(childCount);
                    if (childAt instanceof bf2) {
                        bf2Var = (bf2) childAt;
                        if (bf2Var.getMessageObject() != null && bf2Var.getMessageObject().k != null && bf2Var.getMessageObject().k.video_processing_pending) {
                            if (bf2Var.getCurrentPosition() != null) {
                                if (bf2Var.getMessageObject() != null && (bf2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = bf2Var.getCurrentPosition().l;
                                    if (bf2Var.getMessageObject().T3()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            bf2Var.getLocationInWindow(iArr);
                            float timeY = bf2Var.getTimeY() + iArr[1];
                            if (timeY >= cm.M(240.0f) && timeY <= (cm.q.y - cm.M(25.0f)) - cm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    bf2Var = null;
                    break;
                }
            }
            if (bf2Var != null) {
                this.Wc = true;
                xu1 xu1Var2 = new xu1(this, getParentActivity());
                xu1Var2.r(true);
                xu1Var2.O = Layout.Alignment.ALIGN_CENTER;
                xu1Var2.d = 3500L;
                xu1Var2.a0 = true;
                xu1Var2.e = true;
                xu1Var2.h = cm.M(150.0f);
                xu1Var2.s(8.0f);
                this.T1 = xu1Var2;
                xu1Var2.v(on6.M0(2131743120, null));
                this.T1.l(this.O, null);
                this.p1.addView(this.T1, zdf.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                bf2Var.getLocationInWindow(iArr);
                this.U1 = bf2Var.getTimeY() + iArr[1];
                this.T1.setTranslationY(((-xu1Var.getTop()) - cm.M(120.0f)) + this.U1);
                this.T1.q(0.0f, (bf2Var.V9 / 2.0f) + (-cm.M(16.0f)) + iArr[0] + bf2Var.X9);
                this.T1.x();
                return;
            }
            cm.r(new d00(this, (byte) 12));
            cm.g3(new d00(this, (byte) 12), 2000L);
        }
    }

    public final void c6() {
        if (this.a4 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.j4;
        if (i == 3) {
            tL_message.message = on6.M0(2131745498, null);
        } else if (i == 9) {
            tL_message.message = on6.M0(2131742312, null);
        } else {
            tL_message.message = on6.M0(2131752646, null);
        }
        tL_message.id = 0;
        ug7 ug7Var = new ug7(this.currentAccount, tL_message, false, false);
        this.a4 = ug7Var;
        ug7Var.D = 10;
        ug7Var.U = ed2.b;
    }

    public final boolean c8() {
        if (dg2.V(this.e) && !n8() && this.j4 == 0 && getMessagesController().F3()) {
            return true;
        }
        return false;
    }

    public final void c9(bf2 bf2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        y56 L = y56.L(this, bf2Var);
        cba cbaVar = new cba(getParentActivity(), this.Ka);
        L.p = new go1(cbaVar, (byte) 0);
        if (z && getMessagesController().q4.x0.f) {
            L.b(2131231283, on6.M0(2131742512, null), new ln1(this, str, (byte) 4), false);
        }
        L.b(2131232117, on6.M0(2131742668, null), new po1(this, cbaVar, str, (byte) 1), false);
        if (z) {
            L.b(2131232368, on6.M0(2131742382, null), new ln1(this, str, (byte) 5), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new bl1(this, userArr, (byte) 7));
            } else {
                L.p(13, -1, on6.M0(2131742715, null));
            }
        }
        cbaVar.e(L);
        cbaVar.f(bf2Var, characterStyle, null, false);
        showDialog(cbaVar);
    }

    public final void ca(ug7 ug7Var, boolean z, boolean z2) {
        if (ug7Var != null && ug7Var.v4()) {
            TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
            tL_messages_clickSponsoredMessage.random_id = ug7Var.R0;
            tL_messages_clickSponsoredMessage.media = z;
            tL_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tL_messages_clickSponsoredMessage, null);
        }
    }

    @Override
    public final boolean canBeginSlide() {
        fjc fjcVar;
        jh9 jh9Var;
        vy1 vy1Var;
        if ((this.j4 != 5 || (!this.P6.isEmpty() && this.v4 != 0)) && (((fjcVar = this.q0) == null || (fjcVar.y <= 0.0f && !fjcVar.f0)) && !this.E9 && !this.Kd.f && this.Q9)) {
            ot1 ot1Var = this.d0;
            if (!ot1Var.x3 && ((!ot1Var.g1 || (vy1Var = ot1Var.i1) == null || vy1Var.getVisibility() != 0) && ((!ot1Var.M0() || !ot1Var.p0.w) && !e.hasSheets(ot1Var.H3) && this.ta == 0.0f && ((jh9Var = this.Da) == null || !jh9Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb() {
        at1 at1Var;
        if (this.Kb != 0 && !this.Ib && (at1Var = this.F0) != null) {
            at1Var.G = true;
        }
        if (this.Nb) {
            this.Nb = false;
            R7();
        }
        this.Kb = 0;
        this.Lb = Integer.MIN_VALUE;
    }

    public final void cc(bf2 bf2Var) {
        if (getParentActivity() != null && bf2Var != null && bf2Var.U9 != null && bf2Var.getPrimaryMessageObject() != null && bf2Var.getPrimaryMessageObject().k != null && bf2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().d4.getBoolean("bizbothint", false)) {
            getMessagesController().d4.edit().putBoolean("bizbothint", true).apply();
            if (!this.Vb) {
                this.Vb = true;
                if (this.R1 != null) {
                    return;
                }
                pr5 pr5Var = new pr5(getParentActivity(), 3);
                pr5Var.r(true);
                pr5Var.O = Layout.Alignment.ALIGN_NORMAL;
                pr5Var.d = -1L;
                pr5Var.a0 = true;
                pr5Var.e = true;
                pr5Var.j(true);
                pr5Var.s(8.0f);
                this.R1 = pr5Var;
                pr5Var.v(cm.V2(on6.M0(2131748280, null)));
                this.R1.l(this.O, null);
                pr5 pr5Var2 = this.R1;
                pr5Var2.h = pr5.a(pr5Var2.getText(), this.R1.getTextPaint());
                this.p1.addView(this.R1, zdf.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.p1.post(new bl1(this, bf2Var, (byte) 5));
            }
        }
    }

    public final void cd() {
        boolean z;
        int i;
        int indexOf;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.UserFull userFull;
        if (a() != getUserConfig().e() && (userFull = this.w8) != null && userFull.business_intro != null && ((!userFull.contact_require_premium || getUserConfig().p()) && this.w8.send_paid_messages_stars <= 0)) {
            z = true;
        } else {
            z = false;
        }
        if (this.j1 != null) {
            if (z && this.l1 == null) {
                hn1 hn1Var = new hn1(getResourceProvider(), getParentActivity(), false);
                this.l1 = hn1Var;
                this.o1.d(hn1Var, this.p1, new jn1(this, (byte) 10), false);
                nkf.b(this.l1, 0.02f, 1.2f);
                this.l1.setOnClickListener(new pn1(this, (byte) 14));
            }
            hn1 hn1Var2 = this.l1;
            if (hn1Var2 != null) {
                if (!z) {
                    hn1Var2.setVisibility(8);
                    return;
                }
                hn1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.w8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.w8.business_intro.title)) {
                    i = 2131749186;
                } else {
                    i = 2131749187;
                }
                String a0 = on6.a0(null, null, i, muc.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    f89 f89Var = new f89(a0.substring(indexOf2, indexOf));
                    if (f89Var.c != -1) {
                        f89Var.c = -1;
                        f89Var.invalidateSelf();
                    }
                    f89Var.a(503316480);
                    f89Var.setBounds(0, 0, f89Var.getIntrinsicWidth(), cm.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(f89Var), indexOf2, indexOf, 33);
                }
                this.l1.setCustomText(spannableStringBuilder);
                this.l1.setOverrideTextMaxWidth(pr5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.l1.getParent() != null && (!z || this.l1.getParent() != this.j1)) {
                    ((ViewGroup) this.l1.getParent()).removeView(this.l1);
                }
                if (z) {
                    ViewParent parent = this.l1.getParent();
                    LinearLayout linearLayout = this.j1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.l1, zdf.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r52) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.createView(android.content.Context):android.view.View");
    }

    public final void d5(boolean z) {
        if (this.i7 == 0) {
            if (z && !this.j7.isEmpty()) {
                this.i7 = System.currentTimeMillis();
            } else {
                this.i7 = 1L;
            }
            k8();
            xs1 xs1Var = this.D0;
            if (xs1Var != null) {
                xs1Var.invalidate();
            }
        }
    }

    public final void d6() {
        if (this.b4 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = on6.M0(2131742313, null);
        tL_message.id = 0;
        ug7 ug7Var = new ug7(this.currentAccount, tL_message, false, false);
        this.b4 = ug7Var;
        ug7Var.D = 10;
        ug7Var.U = ed2.b;
    }

    public final yla d7() {
        ?? obj = new Object();
        int i = this.j4;
        if (i == 9) {
            obj.b = this.Za;
        }
        if (i == 5) {
            String str = this.i4;
            int j7 = j7();
            obj.c = str;
            obj.a = j7;
        }
        return new yla(obj);
    }

    public final boolean d8() {
        if (this.e != null) {
            return getMessagesController().m2(this.e);
        }
        ep7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.w8;
        messagesController.getClass();
        return ep7.Q2(userFull);
    }

    public final void d9(Object[] objArr, lmb lmbVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                d51 d51Var = new d51(lmbVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744368;
                } else {
                    i = 2131744369;
                }
                w41 q = d51Var.q(document, on6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final es1 da(bf2 bf2Var, CharacterStyle characterStyle) {
        k21 k21Var = this.Fc;
        if (k21Var != null) {
            k21Var.a(true);
            this.Fc = null;
        }
        if (characterStyle != null && bf2Var != null && bf2Var.getMessageObject() != null) {
            es1 es1Var = new es1(this, bf2Var.getMessageObject().f1(), characterStyle, bf2Var, (byte) 0);
            this.Fc = es1Var;
            return es1Var;
        }
        this.Fc = null;
        return null;
    }

    public final void db() {
        int i;
        this.Y4.clear();
        this.a5.clear();
        this.c5 = 0;
        this.g5 = 0;
        this.h5 = 0;
        od(0, true);
        l47 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.v8;
        if (chatFull == null) {
            i = 0;
        } else {
            i = chatFull.pinned_msg_id;
        }
        mediaDataController.T0(0, i, a);
        this.i5 = true;
        pd();
    }

    public final void dc(boolean z, boolean z2) {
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
        if (this.M0 != null && c8()) {
            TLRPC.Chat chat = this.e;
            if (!chat.in_news && dg2.r0(chat)) {
                i3 = j6c.Bi;
            } else {
                i3 = j6c.xi;
            }
            this.N0 = i3;
            this.M0.setProgressColor(getThemedColor(i3));
        }
        Object tag = this.M0.getTag();
        if (z) {
            if (tag != null) {
                return;
            }
        } else if (tag == null) {
            return;
        }
        AnimatorSet animatorSet = this.Z0;
        Integer num = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Z0 = null;
        }
        RadialProgressView radialProgressView = this.M0;
        if (z) {
            num = 1;
        }
        radialProgressView.setTag(num);
        int i4 = 0;
        float f8 = 0.1f;
        if (z2) {
            this.Z0 = new AnimatorSet();
            if (z) {
                this.M0.setVisibility(0);
                AnimatorSet animatorSet2 = this.Z0;
                tt1 tt1Var = this.H0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tt1Var, property, 0.1f);
                tt1 tt1Var2 = this.H0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(tt1Var2, property2, 0.1f);
                tt1 tt1Var3 = this.H0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(tt1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.M0, property, 1.0f), ObjectAnimator.ofFloat(this.M0, property2, 1.0f), ObjectAnimator.ofFloat(this.M0, property3, 1.0f));
                this.Z0.setStartDelay(200L);
            } else {
                if (this.I0) {
                    view = this.J0;
                } else {
                    view = this.H0;
                }
                view.setVisibility(0);
                AnimatorSet animatorSet3 = this.Z0;
                RadialProgressView radialProgressView2 = this.M0;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(radialProgressView2, property4, 0.1f);
                RadialProgressView radialProgressView3 = this.M0;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(radialProgressView3, property5, 0.1f);
                RadialProgressView radialProgressView4 = this.M0;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(radialProgressView4, property6, 0.0f), ObjectAnimator.ofFloat(view, property4, 1.0f), ObjectAnimator.ofFloat(view, property5, 1.0f), ObjectAnimator.ofFloat(view, property6, 1.0f));
            }
            this.Z0.addListener(new a8((byte) 13, this, z));
            this.Z0.setDuration(150L);
            this.Z0.start();
            return;
        }
        RadialProgressView radialProgressView5 = this.M0;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        radialProgressView5.setVisibility(i);
        RadialProgressView radialProgressView6 = this.M0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.1f;
        }
        radialProgressView6.setScaleX(f);
        RadialProgressView radialProgressView7 = this.M0;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.1f;
        }
        radialProgressView7.setScaleY(f2);
        this.M0.setAlpha(1.0f);
        tt1 tt1Var4 = this.H0;
        if (!z && !this.I0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        tt1Var4.setVisibility(i2);
        mi6 mi6Var = this.J0;
        if (z || !this.I0) {
            i4 = 4;
        }
        mi6Var.setVisibility(i4);
        tt1 tt1Var5 = this.H0;
        if (!z && !this.I0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        tt1Var5.setScaleX(f3);
        mi6 mi6Var2 = this.J0;
        if (!z && this.I0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        mi6Var2.setScaleX(f4);
        tt1 tt1Var6 = this.H0;
        if (!z && !this.I0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        tt1Var6.setScaleY(f5);
        mi6 mi6Var3 = this.J0;
        if (!z && this.I0) {
            f8 = 1.0f;
        }
        mi6Var3.setScaleY(f8);
        tt1 tt1Var7 = this.H0;
        if (!z && !this.I0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        tt1Var7.setAlpha(f6);
        mi6 mi6Var4 = this.J0;
        if (!z && this.I0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        mi6Var4.setAlpha(f7);
    }

    public final void dd() {
        boolean z;
        int i;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        String a0;
        if (this.k1 == null) {
            return;
        }
        String str = null;
        if (dg2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().u1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !dg2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = on6.a0(null, null, 2131743869, gl3.s(-j2), on6.E(j, ','));
                } else {
                    a0 = on6.a0(null, null, 2131743852, gl3.s(-j2));
                }
                SpannableStringBuilder T2 = cm.T2(fhb.c1(a0, 1.0f, null));
                if (i2 > 0) {
                    str = on6.M0(2131748154, null);
                }
                this.k1.b(true, true, T2, str, new View.OnClickListener(this) {
                    public final zw1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        zw1 zw1Var = this.b;
                        switch (b) {
                            case 0:
                                zw1Var.M9(j3);
                                return;
                            default:
                                zw1Var.N9(j3);
                                return;
                        }
                    }
                });
                return;
            }
            this.k1.b(false, false, null, null, null);
        } else if (a() != getUserConfig().e()) {
            TLRPC.UserFull userFull = this.w8;
            if (userFull != null) {
                if (userFull.contact_require_premium) {
                    cd2 cd2Var = this.k1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().N3()) {
                        i = 2131748263;
                    } else {
                        i = 2131748264;
                    }
                    cd2Var.b(z2, false, cm.V2(on6.a0(null, null, i, gl3.s(this.o6))), on6.M0(2131748220, null), new p20((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    cd2 cd2Var2 = this.k1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cd2Var2.b(z, false, cm.T2(fhb.c1(on6.a0(null, null, 2131748262, gl3.s(this.o6), on6.E(this.w8.send_paid_messages_stars, ',')), 1.0f, null)), on6.M0(2131748154, null), new View.OnClickListener(this) {
                        public final zw1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            zw1 zw1Var = this.b;
                            switch (b) {
                                case 0:
                                    zw1Var.M9(j32);
                                    return;
                                default:
                                    zw1Var.N9(j32);
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
            this.k1.b(false, false, null, null, null);
        } else {
            this.k1.b(false, false, null, null, null);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        ug7 ug7Var;
        TLRPC.MessageReplies messageReplies;
        ug7 ug7Var2;
        aw5 aw5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull Y1;
        TLRPC.User X1;
        boolean z;
        TLRPC.User X12;
        ss1 ss1Var;
        ot1 ot1Var;
        TLRPC.Chat chat;
        lz3 editField;
        boolean z2;
        boolean z3;
        lmb lmbVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        ot1 ot1Var2;
        final zw1 zw1Var = this;
        if (i == v18.C) {
            zw1Var.A6(objArr);
            return;
        }
        if (i == v18.o4) {
            xs1 xs1Var = zw1Var.D0;
            if (xs1Var != null) {
                xs1Var.m1();
            }
            uf7 uf7Var = zw1Var.sa;
            if (uf7Var != null) {
                uf7Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == v18.H) {
                if (((Integer) objArr[0]).intValue() == zw1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        zw1Var.finishFragment();
                        i5.b(zw1Var.currentAccount);
                    }
                }
            } else if (i == v18.v3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                f61 f61Var = zw1Var.b2;
                if (f61Var != null && f61Var.isShowing()) {
                    zw1Var.b2.V(true);
                }
                if (z2 && (ot1Var2 = zw1Var.d0) != null && ot1Var2.W0()) {
                    zw1Var.d0.P0(true);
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
                        Dialog dialog = zw1Var.visibleDialog;
                        if ((dialog instanceof lmb) && (tL_messages_stickerSet = (lmbVar = (lmb) dialog).L1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            lmbVar.L1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (lmbVar.m1 != null) {
                                lmbVar.Q0();
                                lmbVar.O0();
                                lmbVar.m1.f();
                            }
                            lmbVar.N0();
                            l47.d0(lmbVar.a).s1(lmbVar.L1);
                            lmbVar.x0();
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
                                    d51 d51Var = new d51(lmbVar.c, zw1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744368;
                                    } else {
                                        i3 = 2131744369;
                                    }
                                    w41 q = d51Var.q(document, on6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final lmb lmbVar2 = new lmb(zw1Var.getParentActivity(), zw1Var, tL_inputStickerSetID, null, zw1Var.d0, zw1Var.Ka);
                            final boolean z6 = z3;
                            zw1Var = this;
                            lmbVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    zw1.this.d9(objArr, lmbVar2, z6, stickerSet2);
                                }
                            });
                            zw1Var.showDialog(lmbVar2);
                        }
                    }
                }
            } else if (i == v18.n4) {
                xs1 xs1Var2 = zw1Var.D0;
                if (xs1Var2 != null) {
                    xs1Var2.m1();
                }
                TextView textView = zw1Var.i3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    t3b t3bVar = zw1Var.V2[i5];
                    if (t3bVar != null) {
                        t3bVar.invalidate();
                    }
                }
                gt1 gt1Var = zw1Var.a2;
                if (gt1Var != null) {
                    gt1Var.getListView().m1();
                }
                ev evVar = zw1Var.d4;
                if (evVar != null) {
                    evVar.m1();
                }
                UndoView undoView = zw1Var.Q3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                ot1 ot1Var3 = zw1Var.d0;
                if (ot1Var3 != null && (editField = ot1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                nw1[] nw1VarArr = zw1Var.W2;
                nw1 nw1Var = nw1VarArr[0];
                if (nw1Var != null) {
                    nw1Var.invalidate();
                }
                nw1 nw1Var2 = nw1VarArr[1];
                if (nw1Var2 != null) {
                    nw1Var2.invalidate();
                }
            } else if (i == v18.V1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == v18.i1) {
                Long l = (Long) objArr[0];
                if (zw1Var.v8 != null && (chat = zw1Var.e) != null && chat.id == l.longValue()) {
                    zw1Var.v8.online_count = ((Integer) objArr[1]).intValue();
                    ss1 ss1Var2 = zw1Var.s1;
                    if (ss1Var2 != null) {
                        ss1Var2.m();
                        zw1Var.s1.n(false);
                    }
                }
            } else if (i == v18.F) {
                if (((Long) objArr[0]).longValue() == zw1Var.o6 && (ot1Var = zw1Var.d0) != null) {
                    ot1Var.J2(false, true);
                }
            } else if (i == v18.l3) {
                ot1 ot1Var4 = zw1Var.d0;
                if (ot1Var4 != null) {
                    ot1Var4.K2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = ep7.z5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (zw1Var.e != null) {
                        TLRPC.Chat M0 = zw1Var.getMessagesController().M0(Long.valueOf(zw1Var.e.id));
                        if (M0 != null) {
                            zw1Var.e = M0;
                        }
                    } else if (zw1Var.f != null && (X1 = zw1Var.getMessagesController().X1(Long.valueOf(zw1Var.f.id))) != null) {
                        zw1Var.f = X1;
                    }
                    zw1Var.Ed(true);
                }
                if (!zw1Var.n8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (zw1Var.e != null && (ss1Var = zw1Var.s1) != null) {
                        ss1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    zw1Var.s();
                    zw1Var.Od(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && zw1Var.e != null) {
                    zw1Var.d8();
                    TLRPC.Chat M02 = zw1Var.getMessagesController().M0(Long.valueOf(zw1Var.e.id));
                    if (M02 != null) {
                        zw1Var.e = M02;
                        zw1Var.d8();
                        z = !zw1Var.n8();
                        zw1Var.Vc(false);
                        ot1 ot1Var5 = zw1Var.d0;
                        if (ot1Var5 != null) {
                            ot1Var5.O1(zw1Var.currentAccount, zw1Var.o6);
                        }
                        w84 w84Var = zw1Var.W3;
                        if (w84Var != null) {
                            w84Var.j();
                        }
                    }
                }
                TLRPC.User user = zw1Var.f;
                if (user != null && muc.w(user) && (X12 = zw1Var.getMessagesController().X1(Long.valueOf(zw1Var.f.id))) != null) {
                    zw1Var.f = X12;
                }
                if (zw1Var.j2 != null) {
                    boolean O4 = zw1Var.O4();
                    ekc ekcVar = zw1Var.j2;
                    if (ekcVar.c != O4) {
                        ekcVar.setTabsEnabled(O4);
                        if (zw1Var.q0 != null && !zw1Var.o8()) {
                            zw1Var.q0.d();
                        }
                        zw1Var.Ld();
                    }
                }
                ss1 ss1Var3 = zw1Var.s1;
                if (ss1Var3 != null && z) {
                    ss1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    zw1Var.Hd(true);
                }
                t7 t7Var = zw1Var.m0;
                if (t7Var != null) {
                    if (dg2.T(zw1Var.e) && !dg2.p0(zw1Var.e)) {
                        long j2 = zw1Var.e.linked_monoforum_id;
                        if (j2 != 0 && dg2.z(zw1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    t7Var.Q(70, z4);
                }
            } else if (i == 1) {
                pj4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!zw1Var.vb) {
                    if (longValue == zw1Var.o6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = zw1Var.j4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !zw1Var.isPaused && LaunchActivity.S() == zw1Var && zw1Var.A5 == null && !arrayList.isEmpty() && ((ug7) arrayList.get(0)).f1() < 0) {
                                int f1 = ((ug7) arrayList.get(0)).f1();
                                if (((ug7) arrayList.get(0)).k != null && ((ug7) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                zw1Var.Da(f1, z5);
                            }
                            pj4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !zw1Var.Cd && zw1Var.f != null && zw1Var.a() != zw1Var.getUserConfig().e() && (Y1 = zw1Var.getMessagesController().Y1(zw1Var.f.id)) != null && Y1.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    ug7 ug7Var3 = (ug7) arrayList.get(i4);
                                    if (ug7Var3.f1() > 0 && !ug7Var3.S3() && !ug7Var3.v4()) {
                                        zw1Var.Cd = true;
                                        zw1Var.getMessagesController().f3(zw1Var.f, zw1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            zw1Var.Ua(arrayList, true);
                        }
                    } else if (dg2.T(zw1Var.e) && !zw1Var.e.megagroup && (chatFull = zw1Var.v8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            ug7 ug7Var4 = (ug7) arrayList.get(i9);
                            if (ug7Var4.i4()) {
                                zw1Var.Q6.put(ug7Var4.f1(), ug7Var4);
                            }
                        }
                        zw1Var.O5();
                    }
                    pj4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == v18.E) {
                zw1Var.ba(true);
            } else if (i == v18.D) {
                zw1Var.F4();
            } else if (i == v18.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == zw1Var.o6) {
                        zw1Var.finishFragment();
                    }
                } else if (cm.R1() && (aw5Var = zw1Var.parentLayout) != null && aw5Var.getFragmentStack().size() > 1) {
                    zw1Var.finishFragment();
                } else {
                    zw1Var.removeSelfFromStack(true);
                }
            } else if (i == v18.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == zw1Var.a() && (booleanValue2 || zw1Var.parentLayout.getLastFragment() != zw1Var)) {
                    if (zw1Var.parentLayout.getLastFragment() == zw1Var) {
                        zw1Var.finishFragment();
                    } else {
                        zw1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = v18.A;
                SparseArray[] sparseArrayArr = zw1Var.J6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = zw1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (ug7Var2 = (ug7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && ug7Var2.B2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (zw1Var.L5) {
                            xn1 xn1Var = zw1Var.G4;
                            if (xn1Var != null) {
                                cm.r(xn1Var);
                                zw1Var.G4 = null;
                            }
                            ug7Var2.k.replies.read_max_id = intValue3;
                        } else {
                            xn1 xn1Var2 = new xn1(zw1Var, ug7Var2, intValue3);
                            zw1Var.G4 = xn1Var2;
                            cm.g3(xn1Var2, 500L);
                        }
                    }
                } else if (i == v18.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = zw1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (ug7Var = (ug7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = ug7Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer y1 = zw1Var.getMessagesController().y1(dg2.M(zw1Var.e, zw1Var.getMessagesController().N0(zw1Var.e.id), false));
                            int size3 = ug7Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (ug7.C1(ug7Var.k.replies.recent_repliers.get(i11)) == ug7.C1(y1)) {
                                    ug7Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            ug7Var.k.replies.recent_repliers.add(0, y1);
                        }
                        TLRPC.MessageReplies messageReplies2 = ug7Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = v18.z;
                    int i13 = v18.y;
                    if ((i == i13 || i == i12) && zw1Var.o6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = zw1Var.v4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = zw1Var.D4;
                            ArrayList arrayList2 = zw1Var.P6;
                            if (intValue4 > i14) {
                                zw1Var.D4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    ug7 ug7Var5 = (ug7) arrayList2.get(i15);
                                    int f12 = ug7Var5.f1();
                                    if (!ug7Var5.S3() && f12 > 0 && f12 <= zw1Var.D4) {
                                        if (!ug7Var5.K4()) {
                                            break;
                                        }
                                        ug7Var5.P5();
                                        iv1 iv1Var = zw1Var.G0;
                                        if (iv1Var != null) {
                                            iv1Var.H(ug7Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > zw1Var.E4) {
                                zw1Var.E4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    ug7 ug7Var6 = (ug7) arrayList2.get(i16);
                                    int f13 = ug7Var6.f1();
                                    if (ug7Var6.S3() && f13 > 0 && f13 <= zw1Var.E4) {
                                        if (!ug7Var6.K4()) {
                                            break;
                                        }
                                        ug7Var6.P5();
                                        iv1 iv1Var2 = zw1Var.G0;
                                        if (iv1Var2 != null) {
                                            iv1Var2.M(ug7Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        zw1Var.v6(i, objArr);
        zw1Var.w6(i, objArr);
        zw1Var.x6(i, objArr);
        zw1Var.y6(i, objArr);
        zw1Var.z6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        f61 f61Var = this.b2;
        if (f61Var != null && this.visibleDialog == f61Var) {
            f61Var.s1.q0(false);
            this.b2.d();
            this.b2.s1.A0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.b2 && dialog != this.Ha && !(dialog instanceof ty0) && super.dismissDialogOnPause(dialog)) {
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

    public final void e5(CharSequence charSequence) {
        boolean z;
        TLRPC.WebPage webPage;
        ug7 ug7Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        ug7 ug7Var2 = this.K5;
        if (ug7Var2 != null && (message = ug7Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.A5 != null && ug7Var2 != null) {
            int i = ug7Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.b6) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            cm.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (yg7.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                }
                if (z) {
                    this.b6 = null;
                    ot1 ot1Var = this.d0;
                    if (ot1Var != null) {
                        ot1Var.P3 = null;
                        ot1Var.Q3 = true;
                    }
                    yg7 yg7Var = this.A5;
                    if (yg7Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = ot1Var.getFieldText();
                        ug7 ug7Var3 = this.I5;
                        if (ug7Var3 == this.p4) {
                            ug7Var = null;
                        } else {
                            ug7Var = ug7Var3;
                        }
                        yg7Var.e(i2, null, fieldText, ug7Var, this.G5, this.K5);
                    }
                    H6();
                    J6();
                }
            }
        }
    }

    public final boolean e6(android.view.View r91, boolean r92, boolean r93, float r94, float r95, boolean r96, boolean r97, boolean r98) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.e6(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final boolean e8() {
        int i = this.j4;
        if (i != 5 && i != 9) {
            return false;
        }
        return true;
    }

    public final void e9(int i) {
        aw5 aw5Var = this.parentLayout;
        if (aw5Var == null) {
            return;
        }
        e backgroundFragment = aw5Var.getBackgroundFragment();
        if (backgroundFragment instanceof zw1) {
            zw1 zw1Var = (zw1) backgroundFragment;
            if (zw1Var.a() == this.o6) {
                finishFragment();
                zw1Var.l(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(ja(i, this.o6));
    }

    public final void ea(ug7 ug7Var) {
        if (ug7Var != null && ug7Var.v4() && !ug7Var.u0) {
            ug7Var.u0 = true;
            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
            tL_messages_viewSponsoredMessage.random_id = ug7Var.R0;
            getConnectionsManager().sendRequest(tL_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void eb(ug7 ug7Var) {
        if (ug7Var == this.Rc) {
            this.Rc = null;
            Hd(true);
            return;
        }
        bp7 N1 = getMessagesController().N1(this.o6);
        if (N1 != null) {
            N1.a.remove(ug7Var);
        }
    }

    public final void ec(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = on6.M0(2131752688, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131752689, null);
        alertDialog$Builder.j(on6.M0(2131751365, null), new pe(runnable, (byte) 5));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, getResourceProvider());
        }
    }

    public final void ed(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.ed(boolean):void");
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.extendActionMode(android.view.Menu):boolean");
    }

    public final void f5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.f5():void");
    }

    public final int f7(defpackage.ug7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.f7(ug7):int");
    }

    public final boolean f8() {
        return !TextUtils.isEmpty(this.m4);
    }

    public final void f9(int i) {
        if (this.fragmentView != null) {
            ch0 R6 = R6(i, false);
            if (R6 instanceof bf2) {
                bf2 bf2Var = (bf2) R6;
                wk9 wk9Var = bf2Var.R;
                TLRPC.MessagePeerReaction L1 = bf2Var.getMessageObject().L1();
                if (L1 != null && (wk9Var.H || L1.big)) {
                    rk9.d(this, null, R6, null, 0.0f, 0.0f, vk9.d(L1.reaction), this.currentAccount, !L1.big ? 1 : 0);
                    rk9.f();
                }
                wk9Var.H = false;
                ug7 ug7Var = bf2Var.W5;
                if (ug7Var != null) {
                    ug7Var.o5();
                }
            } else if (R6 instanceof hn1) {
                hn1 hn1Var = (hn1) R6;
                wk9 wk9Var2 = hn1Var.d0;
                TLRPC.MessagePeerReaction L12 = hn1Var.getMessageObject().L1();
                if (L12 != null && (wk9Var2.H || L12.big)) {
                    rk9.d(this, null, R6, null, 0.0f, 0.0f, vk9.d(L12.reaction), this.currentAccount, !L12.big ? 1 : 0);
                    rk9.f();
                }
                wk9Var2.H = false;
                ug7 ug7Var2 = hn1Var.g0;
                if (ug7Var2 != null) {
                    ug7Var2.o5();
                }
            }
        }
    }

    public final boolean fa() {
        ug7 ug7Var;
        gn gnVar;
        ug7 ug7Var2;
        ImageReceiver photoImage;
        gn l;
        boolean z;
        bf2 bf2Var;
        boolean z2;
        if (this.D0 != null && ((ug7Var = MediaController.x().y0) == null || ug7.Q4(ug7Var.k))) {
            pr5 pr5Var = this.L2;
            ArrayList arrayList = null;
            if (pr5Var != null && pr5Var.c0 && (bf2Var = this.mc) != null) {
                ImageReceiver photoImage2 = bf2Var.getPhotoImage();
                gnVar = photoImage2.l();
                if (gnVar != null) {
                    ug7Var2 = bf2Var.getMessageObject();
                    if (photoImage2.w() + bf2Var.getTop() > this.D0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.S8 = z2;
                } else {
                    ug7Var2 = null;
                }
            } else {
                gnVar = null;
                ug7Var2 = null;
            }
            if (ug7Var2 == null) {
                int childCount = this.D0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.D0.getChildAt(i);
                    if (childAt instanceof bf2) {
                        bf2 bf2Var2 = (bf2) childAt;
                        ug7 messageObject = bf2Var2.getMessageObject();
                        boolean l4 = messageObject.l4();
                        if (!messageObject.k4() && !messageObject.X4() && ((ug7.Q4(messageObject.k) || l4) && messageObject.r0 == null && (l = (photoImage = bf2Var2.getPhotoImage()).l()) != null)) {
                            float top = childAt.getTop() + photoImage.P0;
                            float f = photoImage.R0 + top;
                            if (f >= 0.0f && top <= this.D0.getMeasuredHeight()) {
                                if (ug7Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.D0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.S8 = z;
                                if (top >= 0.0f && f <= this.D0.getMeasuredHeight()) {
                                    ug7Var2 = messageObject;
                                    gnVar = l;
                                    break;
                                }
                                ug7Var2 = messageObject;
                                gnVar = l;
                            }
                        }
                    }
                    i++;
                }
            }
            if (ug7Var2 != null && !MediaController.x().H(ug7Var2)) {
                K7(true);
                if (ug7Var2.l4()) {
                    boolean Q = MediaController.x().Q(ug7Var2);
                    MediaController x = MediaController.x();
                    if (Q) {
                        arrayList = p6(ug7Var2, false);
                    }
                    x.q0(arrayList, false);
                    return Q;
                }
                hwa.C(true);
                ug7Var2.b0 = gnVar.n();
                ug7Var2.d0 = gnVar.o();
                gnVar.stop();
                if (PhotoViewer.O0(ug7Var2)) {
                    PhotoViewer.p9.K();
                }
                return MediaController.x().Q(ug7Var2);
            }
        }
        return false;
    }

    public final void fb(ug7 ug7Var) {
        ArrayList arrayList = this.P6;
        int indexOf = arrayList.indexOf(ug7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            iv1 iv1Var = this.G0;
            if (iv1Var != null && !iv1Var.R) {
                iv1Var.s(iv1Var.N + indexOf);
            }
        }
    }

    public final void fc(int i) {
        int i2;
        int i3;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            le9.p(textPaint, cm.M(15.0f));
            SpannableStringBuilder V2 = cm.V2(on6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, cm.M(120.0f), TextUtils.TruncateAt.END)));
            if (i == 2131752427) {
                i2 = 2131623980;
            } else if (i == 2131752234) {
                i2 = 2131623984;
            } else if (i == 2131752382) {
                i2 = 2131624069;
            } else if (i == 2131752304) {
                i2 = 2131624075;
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                d51 b0 = d51.b0(this);
                b0.getClass();
                jt8 jt8Var = new jt8(b0.X(), b0.c, null, V2);
                jt8Var.c.f(i2, 24, 24, null);
                w41 b = b0.b(jt8Var, 1780);
                b.l = true;
                a41 a41Var = b.e;
                a41Var.pillStyle = true;
                a41Var.f();
                b.a = 1313167187;
                this.zb = b;
                b.j();
                return;
            }
            if (i == 2131752273) {
                i3 = 2131232473;
            } else if (i == 2131752490) {
                i3 = 2131232459;
            } else {
                i3 = 2131232462;
            }
            Drawable mutate = getParentActivity().getResources().getDrawable(i3).mutate();
            d51 b02 = d51.b0(this);
            b02.getClass();
            w41 b2 = b02.b(new jt8(b02.X(), b02.c, mutate, V2), 1780);
            a41 a41Var2 = b2.e;
            b2.l = true;
            a41Var2.pillStyle = true;
            a41Var2.f();
            b2.a = 1313167187;
            if (a41Var2 instanceof jt8) {
                jt8 jt8Var2 = (jt8) a41Var2;
                jt8Var2.x = true;
                jt8Var2.a.setPadding(cm.M(14.0f), 0, cm.M(16.0f), 0);
                ((LinearLayout.LayoutParams) jt8Var2.b.getLayoutParams()).leftMargin = cm.M(10.0f);
                jt8Var2.requestLayout();
            }
            this.zb = b2;
            b2.j();
        }
    }

    public final void fd() {
        ug7 ug7Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                xs1 xs1Var = this.D0;
                if (xs1Var != null) {
                    int childCount = xs1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.D0.getChildAt(i);
                        if (childAt instanceof bf2) {
                            ug7Var = ((bf2) childAt).getMessageObject();
                        } else {
                            ug7Var = null;
                        }
                        if (ug7Var != null && ug7Var.f1() < 0) {
                            long j = ug7Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.x();
                return;
            }
            ug7 ug7Var2 = SecretMediaViewer.d().j0;
            if (ug7Var2 != null && !ug7Var2.S3()) {
                MediaController.x();
                ug7Var2.f1();
            }
        }
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        o8 o8Var = this.m9;
        if (o8Var != null) {
            o8Var.e = false;
            S5(true);
        }
    }

    @Override
    public final float g() {
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            return ot1Var.getVmButtonSlide();
        }
        return 0.0f;
    }

    public final void g5(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        bg2 bg2Var = this.s8;
        if (bg2Var != null && (((str = this.C8) != null || this.D8) && this.i6)) {
            u5d.l(this.e, str, this.u8, Boolean.valueOf(!bg2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.C8 = null;
            this.D8 = false;
            return;
        }
        if (this.C8 != null && z && (chatFull = this.v8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            xv2.v(null, 2131748595, d51.b0(this), 2131624097, 36);
            this.C8 = null;
        }
        this.t8 = !this.i6;
    }

    public final mt8 g6(View view, rk1 rk1Var) {
        jn0 jn0Var;
        z95 z95Var;
        zm0 k;
        i3b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        ca5 ca5Var = this.N;
        if (ca5Var != null) {
            ca5 ca5Var2 = this.M;
            if (ca5Var2 == null) {
                ca5Var2 = ca5Var;
            }
            z95 z95Var2 = new z95(ca5Var2, ca5Var);
            jn0Var = new jn0(z95Var2, z95Var2, z95Var2);
            jn0Var.k = true;
            jn0Var.j = Y6();
            s3d s3dVar = this.o1;
            zw1 zw1Var = this.Ja;
            if (zw1Var == null) {
                zw1Var = this;
            }
            nv1 nv1Var = zw1Var.p1;
            jn0Var.h = s3dVar;
            jn0Var.i = nv1Var;
            jn0Var.g = this.I;
            z95Var = z95Var2;
        } else {
            jn0Var = this.P;
            z95Var = null;
        }
        jn0 jn0Var2 = jn0Var;
        if (jn0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = pfe.k(this.Ka);
        }
        return new mt8(getParentActivity(), view, rk1Var, simpleMenuOverlay, jn0Var2, z95Var, k, this.x, this.Ka);
    }

    public final int g7() {
        aw5 aw5Var = this.parentLayout;
        int i = 0;
        if (aw5Var == null || aw5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof zw1) && ((zw1) eVar).o6 == this.o6) {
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

    public final boolean g8() {
        int i = this.j4;
        if (((i == 0 && this.v4 == 0) || i == 3) && this.o6 == getUserConfig().e() && !f8()) {
            return true;
        }
        return false;
    }

    public final void g9(long j, boolean z, boolean z2) {
        if (!cm.F1(getParentActivity())) {
            return;
        }
        a2c.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void ga(ug7 ug7Var) {
        e eVar;
        zw1 zw1Var;
        aw5 aw5Var = this.parentLayout;
        if (aw5Var == null) {
            return;
        }
        long j = ug7Var.k.action.channel_id;
        if (aw5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        aw5 aw5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof zw1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = aw5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) aw5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof zw1) {
                    ((ActionBarLayout) aw5Var2).b(indexOf, new zw1(ny6.i(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) aw5Var2).b(indexOf, new ProfileActivity(ny6.i(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ic2) {
                    ((ActionBarLayout) aw5Var2).b(indexOf, new ic2(ny6.i(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof mj2) {
                    if (((mj2) eVar2).h1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) aw5Var2).b(indexOf, new mj2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            zw1Var = this;
        } else {
            zw1Var = this;
            cm.f3(new tl7(zw1Var, eVar, ug7Var, aw5Var2, (byte) 27));
        }
        cm.g3(new wp0(zw1Var, j, (byte) 1), 1000L);
    }

    public final void gb(ug7 ug7Var) {
        ArrayList arrayList = this.P6;
        int indexOf = arrayList.indexOf(ug7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            iv1 iv1Var = this.G0;
            if (iv1Var != null && !iv1Var.R) {
                iv1Var.K(iv1Var.N + indexOf, true);
            }
        }
    }

    public final void gc() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = dg2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (dg2.N(chat2)) {
                    jn5 jn5Var = new jn5(a());
                    jn5Var.p0 = this;
                    presentFragment(jn5Var);
                    return;
                }
                return;
            } else if (dg2.w(1, chat2)) {
                ck1 ck1Var = new ck1(a());
                ck1Var.p0 = this;
                presentFragment(ck1Var);
                return;
            } else {
                return;
            }
        }
        this.Ha = new yh2(this, this.Ka);
        this.D0.setOnInterceptTouchListener(new pn0((byte) 25));
        Nb(this.p1, false);
        showDialog(this.Ha, new mn1(this, (byte) 1));
    }

    public final void gd(ug7 ug7Var, boolean z) {
        if (this.G0 == null) {
            return;
        }
        getNotificationCenter().d(new hm7(this, ug7Var, z, (byte) 9));
    }

    @Override
    public final vv5 getBackButtonState() {
        return vv5.a;
    }

    @Override
    public final xy3 getEdgeToEdgeSupportMode() {
        return xy3.c;
    }

    @Override
    public final bg2 getGroupCall() {
        bg2 bg2Var;
        if (this.j4 == 0 && (bg2Var = this.s8) != null && (bg2Var.b instanceof TLRPC.TL_groupCall)) {
            return bg2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.j4 == 2) {
            ArrayList arrayList = this.P6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cm.M(80.0f) + b7((ug7) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public f6c getResourceProvider() {
        return this.Ka;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        t3b t3bVar;
        t3b t3bVar2;
        View view;
        i84 i84Var;
        i84 i84Var2;
        i84 i84Var3;
        i84 i84Var4;
        i84 i84Var5;
        i84 i84Var6;
        i84 i84Var7;
        i84 i84Var8;
        i84 i84Var9;
        i84 i84Var10;
        i84 i84Var11;
        i84 i84Var12;
        View view2;
        if (this.z7) {
            return null;
        }
        int i = 0;
        if (this.Ga) {
            this.Ga = false;
            return null;
        }
        l20 l20Var = new l20(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.ye));
        arrayList.add(new o7c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.ze));
        arrayList.add(new o7c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ae));
        arrayList.add(new o7c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Be));
        f8();
        arrayList.add(new o7c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.A8));
        arrayList.add(new o7c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.y8));
        arrayList.add(new o7c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.z8));
        ss1 ss1Var = this.s1;
        if (ss1Var != null) {
            t3bVar = ss1Var.getTitleTextView();
        } else {
            t3bVar = null;
        }
        arrayList.add(new o7c(t3bVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.u8));
        ss1 ss1Var2 = this.s1;
        if (ss1Var2 != null) {
            t3bVar2 = ss1Var2.getTitleTextView();
        } else {
            t3bVar2 = null;
        }
        int i2 = j6c.v8;
        arrayList.add(new o7c(t3bVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        ss1 ss1Var3 = this.s1;
        if (ss1Var3 != null) {
            view = ss1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new o7c(i2, view));
        arrayList.add(new o7c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.w8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = j6c.x8;
        arrayList.add(new o7c(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.r8));
        sf7 sf7Var = (sf7) getThemedDrawable("drawableMsgIn");
        sf7 sf7Var2 = (sf7) getThemedDrawable("drawableMsgInMedia");
        sf7 sf7Var3 = (sf7) getThemedDrawable("drawableMsgInSelected");
        sf7 sf7Var4 = (sf7) getThemedDrawable("drawableMsgInMediaSelected");
        sf7 sf7Var5 = (sf7) getThemedDrawable("drawableMsgOut");
        sf7 sf7Var6 = (sf7) getThemedDrawable("drawableMsgOutMedia");
        sf7 sf7Var7 = (sf7) getThemedDrawable("drawableMsgOutSelected");
        sf7 sf7Var8 = (sf7) getThemedDrawable("drawableMsgOutMediaSelected");
        if (sf7Var != null) {
            Drawable[] drawableArr = sf7Var.A;
            int i4 = j6c.na;
            arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, drawableArr, (n7c) null, i4));
            arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, sf7Var2.A, (n7c) null, i4));
            Drawable[] drawableArr2 = sf7Var5.A;
            int i5 = j6c.nb;
            arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, drawableArr2, (n7c) null, i5));
            arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, sf7Var6.A, (n7c) null, i5));
        }
        if (!this.Ka.q(false)) {
            arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, new Drawable[]{sf7Var5, sf7Var6}, (n7c) null, j6c.ob));
            arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, new Drawable[]{sf7Var5, sf7Var6}, (n7c) null, j6c.pb));
            arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, new Drawable[]{sf7Var5, sf7Var6}, (n7c) null, j6c.qb));
        }
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, new Drawable[]{sf7Var7, sf7Var8}, (n7c) null, j6c.Mc));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.bd));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.cd));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Hd));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Nb));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Pd));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Tb));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Qd));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ub));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Vb));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.hc));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.jc));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.ic));
        arrayList.add(new o7c(this.D0, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.af));
        this.Ka.getClass();
        rt1 rt1Var = this.j3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = j6c.De;
        arrayList.add(new o7c(rt1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (n7c) null, i6));
        arrayList.add(new o7c(this.W, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (n7c) null, i6));
        arrayList.add(new o7c(this.d0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (n7c) null, j6c.Gl));
        arrayList.add(new o7c(this.d0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ke));
        arrayList.add(new o7c(this.d0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Le));
        arrayList.add(new o7c(this.d0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (n7c) null, j6c.Vf));
        arrayList.add(new o7c(this.d0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Yf));
        ot1 ot1Var = this.d0;
        int i7 = j6c.Xf;
        arrayList.add(new o7c(ot1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i7));
        arrayList.add(new o7c(this.d0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i7));
        arrayList.add(new o7c(this.d0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (n7c) null, j6c.Zf));
        arrayList.add(new o7c(this.d0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (n7c) null, j6c.Of));
        arrayList.add(new o7c(this.d0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.Rf));
        ot1 ot1Var2 = this.d0;
        if (ot1Var2 != null) {
            i84Var = ot1Var2.getEmojiView();
        } else {
            i84Var = null;
        }
        arrayList.add(new o7c(i84Var, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.wf));
        ot1 ot1Var3 = this.d0;
        if (ot1Var3 != null) {
            i84Var2 = ot1Var3.getEmojiView();
        } else {
            i84Var2 = null;
        }
        arrayList.add(new o7c(i84Var2, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.xf));
        ot1 ot1Var4 = this.d0;
        if (ot1Var4 != null) {
            i84Var3 = ot1Var4.getEmojiView();
        } else {
            i84Var3 = null;
        }
        arrayList.add(new o7c(i84Var3, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.yf));
        ot1 ot1Var5 = this.d0;
        if (ot1Var5 != null) {
            i84Var4 = ot1Var5.getEmojiView();
        } else {
            i84Var4 = null;
        }
        arrayList.add(new o7c(i84Var4, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.Af));
        ot1 ot1Var6 = this.d0;
        if (ot1Var6 != null) {
            i84Var5 = ot1Var6.getEmojiView();
        } else {
            i84Var5 = null;
        }
        arrayList.add(new o7c(i84Var5, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.Bf));
        ot1 ot1Var7 = this.d0;
        if (ot1Var7 != null) {
            i84Var6 = ot1Var7.getEmojiView();
        } else {
            i84Var6 = null;
        }
        arrayList.add(new o7c(i84Var6, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.Df));
        ot1 ot1Var8 = this.d0;
        if (ot1Var8 != null) {
            i84Var7 = ot1Var8.getEmojiView();
        } else {
            i84Var7 = null;
        }
        arrayList.add(new o7c(i84Var7, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.Ef));
        ot1 ot1Var9 = this.d0;
        if (ot1Var9 != null) {
            i84Var8 = ot1Var9.getEmojiView();
        } else {
            i84Var8 = null;
        }
        arrayList.add(new o7c(i84Var8, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.If));
        ot1 ot1Var10 = this.d0;
        if (ot1Var10 != null) {
            i84Var9 = ot1Var10.getEmojiView();
        } else {
            i84Var9 = null;
        }
        arrayList.add(new o7c(i84Var9, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.zf));
        ot1 ot1Var11 = this.d0;
        if (ot1Var11 != null) {
            i84Var10 = ot1Var11.getEmojiView();
        } else {
            i84Var10 = null;
        }
        arrayList.add(new o7c(i84Var10, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.vf));
        ot1 ot1Var12 = this.d0;
        if (ot1Var12 != null) {
            i84Var11 = ot1Var12.getEmojiView();
        } else {
            i84Var11 = null;
        }
        arrayList.add(new o7c(i84Var11, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.Gf));
        ot1 ot1Var13 = this.d0;
        if (ot1Var13 != null) {
            i84Var12 = ot1Var13.getEmojiView();
        } else {
            i84Var12 = null;
        }
        arrayList.add(new o7c(i84Var12, 0, new Class[]{i84.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.Cf));
        ot1 ot1Var14 = this.d0;
        if (ot1Var14 != null) {
            qoc trendingStickersAlert = ot1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.N());
            }
            arrayList.add(new o7c((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.d0.getStickersArrowDrawable()}, (n7c) null, j6c.Fl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.Q3;
            } else {
                view2 = this.R3;
            }
            arrayList.add(new o7c(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.oj));
        }
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Jf));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Kf));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Lf));
        arrayList.add(new o7c(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (n7c) null, j6c.p7));
        arrayList.add(new o7c(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (n7c) null, j6c.o7));
        arrayList.add(new o7c(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (n7c) null, j6c.u7));
        arrayList.add(new o7c(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (n7c) null, j6c.s7));
        arrayList.add(new o7c(this.R2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.X5));
        NumberTextView numberTextView = this.X2;
        int i9 = j6c.Qe;
        arrayList.add(new o7c(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i9));
        ImageView imageView = this.k3;
        int i10 = j6c.t8;
        arrayList.add(new o7c(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i10));
        arrayList.add(new o7c(this.l3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i10));
        arrayList.add(new o7c(this.q1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Tc));
        arrayList.add(new o7c(this.D0, 131072, new Class[]{mi2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (n7c) null, j6c.rf));
        dt1 dt1Var = this.V;
        int i11 = j6c.Wc;
        arrayList.add(new o7c(dt1Var, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i11));
        arrayList.add(new o7c(this.t2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i11));
        arrayList.add(new o7c(this.q1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i11));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.E6));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.e6));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Gc));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.fg));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.gg));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ch));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Dh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Eh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Fh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Gh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Hh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ih));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Jh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Kh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Lh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Mh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Nh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Oh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Rh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Sh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Th));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ph));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Qh));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.U6));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Dc));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.lk));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.nk));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.mk));
        int i12 = j6c.ok;
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i12));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i12));
        y12 y12Var = this.La;
        if (y12Var != null) {
            arrayList.add(new o7c(y12Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i9));
            arrayList.add(new o7c(y12Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Oe));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((o7c) obj).n = this.Ka;
        }
        return arrayList;
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable = this.Ka.getDrawable(str);
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final Paint getThemedPaint(String str) {
        Paint c = this.Ka.c(str);
        if (c != null) {
            return c;
        }
        return j6c.U0(str);
    }

    public final void h5() {
        TLRPC.ChatFull N0;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        if (this.Q1 == null && dg2.n0(this.e) && (N0 = getMessagesController().N0(this.e.id)) != null && this.d0 != null && getParentActivity() != null && (stickerSet = N0.emojiset) != null) {
            st1 st1Var = this.g1;
            if (st1Var == null || st1Var.getVisibility() != 0) {
                rr5 rr5Var = rr5.n;
                if (rr5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (a0 = getMediaDataController().a0(stickerSet)) != null && !a0.documents.isEmpty()) {
                        j = a0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        rr5Var.b();
                        pr5 pr5Var = new pr5(getParentActivity(), 3);
                        this.Q1 = pr5Var;
                        pr5Var.j(true);
                        this.Q1.r(true);
                        pr5 pr5Var2 = this.Q1;
                        pr5Var2.O = Layout.Alignment.ALIGN_CENTER;
                        pr5Var2.s(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new cn(j, this.Q1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new wqc(cm.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.Q1.v(cm.J2(on6.M0(2131749127, null), spannableStringBuilder, "%s"));
                        pr5 pr5Var3 = this.Q1;
                        pr5Var3.h = pr5.a(pr5Var3.getText(), this.Q1.getTextPaint());
                        pr5 pr5Var4 = this.Q1;
                        pr5Var4.d = -1L;
                        pr5Var4.setPadding(cm.M(6.0f), 0, cm.M(6.0f), 0);
                        this.Q1.l(this.O, null);
                        cm.g3(new er1(this, (byte) 5), 300L);
                    }
                }
            }
        }
    }

    public final void h6() {
        if (this.h == null && this.P2 == null && getParentActivity() != null) {
            lu1 lu1Var = new lu1(this, getParentActivity());
            this.P2 = lu1Var;
            lu1Var.setTag(1);
            this.e1.addView(this.P2, zdf.o(-1, 48));
            this.e1.i(1, this.P2);
            this.e1.h(this.P2);
            this.P2.setOnClickListener(new pn1(this, (byte) 11));
            this.P2.setEnabled(!isInPreviewMode());
            this.P2.setBackground(j6c.K0(false));
            ut8 ut8Var = new ut8(getParentActivity(), this.Ka);
            this.R2 = ut8Var;
            this.P2.addView(ut8Var, zdf.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.P2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.X2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.X2.setTextColor(getThemedColor(j6c.Qe));
            this.X2.setTypeface(cm.o());
            this.P2.addView(this.X2, zdf.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                yw1 yw1Var = new yw1(this, getParentActivity());
                yw1[] yw1VarArr = this.U2;
                yw1VarArr[i] = yw1Var;
                yw1Var.setTextSize(14);
                m7c.W(yw1VarArr[i], j6c.Qe, getResourceProvider());
                yw1VarArr[i].setTypeface(cm.o());
                this.P2.addView(yw1VarArr[i], zdf.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                mu1 mu1Var = new mu1((byte) 0, getParentActivity(), this);
                t3b[] t3bVarArr = this.V2;
                t3bVarArr[i] = mu1Var;
                mu1Var.setTextSize(14);
                m7c.W(t3bVarArr[i], j6c.Re, getResourceProvider());
                this.P2.addView(t3bVarArr[i], zdf.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                nw1 nw1Var = new nw1(this, getParentActivity());
                nw1[] nw1VarArr = this.W2;
                nw1VarArr[i] = nw1Var;
                this.P2.addView(nw1Var, zdf.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                nu1 nu1Var = new nu1(getParentActivity());
                xf0[] xf0VarArr = this.T2;
                xf0VarArr[i] = nu1Var;
                nu1Var.setBlurAllowed(true);
                xf0VarArr[i].setRoundRadius(cm.M(2.0f));
                this.P2.addView(xf0VarArr[i], zdf.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    yw1VarArr[i].setVisibility(4);
                    nw1VarArr[i].setVisibility(4);
                    t3bVarArr[i].setVisibility(4);
                    xf0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.d3 = imageView;
            imageView.setImageResource(2131232311);
            ImageView imageView2 = this.d3;
            int i2 = j6c.Oe;
            f6c resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.d3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.d3.setContentDescription(on6.M0(2131754718, null));
            this.d3.setVisibility(4);
            this.d3.setAlpha(0.0f);
            this.d3.setScaleX(0.4f);
            this.d3.setScaleY(0.4f);
            ImageView imageView4 = this.d3;
            int i3 = j6c.r7;
            m7c.R(imageView4, j6c.c0(getThemedColor(i3) & 436207615, 1, -1), null, m7c.g(i3, 25), getResourceProvider());
            this.P2.addView(this.d3, zdf.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.d3.setOnClickListener(new pn1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.b3 = imageView5;
            imageView5.setImageResource(2131231996);
            m7c.s(this.b3, i2, getResourceProvider(), mode);
            this.b3.setScaleType(scaleType);
            this.b3.setVisibility(8);
            this.b3.setContentDescription(on6.M0(2131752000, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Ka);
            this.c3 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.c3.setSize(cm.M(16.0f));
            this.c3.setStrokeWidth(2.0f);
            this.c3.setProgressColor(getThemedColor(j6c.Pe));
            this.P2.addView(this.c3, zdf.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            m7c.R(this.b3, j6c.c0(getThemedColor(i3) & 436207615, 1, cm.M(14.0f)), null, m7c.g(i3, 25), getResourceProvider());
            this.P2.addView(this.b3, zdf.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.b3.setOnClickListener(new pn1(this, (byte) 13));
            nd(false);
        }
    }

    public final int h7() {
        return Math.max(this.g5, this.h5);
    }

    public final boolean h8() {
        ekc ekcVar = this.j2;
        if (ekcVar != null && ekcVar.a0 && ekcVar.a.f) {
            return true;
        }
        return false;
    }

    public final void h9() {
        a6(false);
        boolean z = this.fragmentBeginToShow;
        xs1 xs1Var = this.D0;
        if (!z) {
            xs1Var.a2 = false;
            xs1Var.b2 = false;
            xs1Var.setEmptyView(this.i1);
            xs1 xs1Var2 = this.D0;
            xs1Var2.a2 = true;
            xs1Var2.b2 = true;
            return;
        }
        xs1Var.setEmptyView(this.i1);
    }

    public final void ha(boolean z) {
        int i;
        if (this.D0 != null) {
            ArrayList arrayList = this.P6;
            if (!arrayList.isEmpty() && !this.cb.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((ug7) arrayList.get(i)).v4()) {
                        i++;
                    }
                } else {
                    i = 0;
                }
                this.F0.g1(i, 0);
                this.D0.I0();
            }
        }
    }

    public final void hb() {
        if (this.l8 == null && this.m8 == null && this.n8 == null) {
            d00 d00Var = this.q8;
            if (d00Var != null) {
                cm.r(d00Var);
                this.q8 = null;
            }
            this.h8 = Integer.MAX_VALUE;
            this.j8 = false;
            this.k8 = 0L;
            this.l8 = null;
            this.m8 = null;
            this.n8 = null;
        }
    }

    public final void hc(boolean r31, defpackage.ug7 r32, defpackage.ug7 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.ow1 r38, boolean r39, long r40, defpackage.ij7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.hc(boolean, ug7, ug7, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, ow1, boolean, long, ij7, boolean):void");
    }

    public final void hd(ug7 ug7Var, boolean z) {
        ug7 ug7Var2;
        if (this.G0 != null && this.fragmentView != null) {
            pg7 pg7Var = (pg7) this.S6.f(ug7Var.d1());
            if (pg7Var != null) {
                ArrayList arrayList = pg7Var.d;
                zs1 zs1Var = this.E0;
                if (zs1Var != null) {
                    zs1Var.U(pg7Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((ug7) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((ug7) arrayList.get(i)).H = true;
                    }
                }
                this.G0.J(true);
                return;
            }
            ug7 ug7Var3 = (ug7) this.J6[0].get(ug7Var.f1());
            if (z) {
                ug7Var.M1 = true;
                ug7Var.H = true;
            }
            if (this.G0.R) {
                cu6 cu6Var = this.Xb;
                if (cu6Var != null) {
                    ug7Var2 = (ug7) cu6Var.f(ug7Var.f1());
                } else {
                    ug7Var2 = null;
                }
                int indexOf = this.G0.T.indexOf(ug7Var2);
                if (ug7Var2 != null && z) {
                    ug7Var2.M1 = true;
                    ug7Var2.H = true;
                }
                if (indexOf >= 0) {
                    iv1 iv1Var = this.G0;
                    iv1Var.g(iv1Var.N + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.P6.indexOf(ug7Var3);
            if (indexOf2 >= 0) {
                iv1 iv1Var2 = this.G0;
                iv1Var2.g(iv1Var2.N + indexOf2);
            }
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        ug7 ug7Var = this.p4;
        if (ug7Var != null && ug7Var.N1() == 0 && dg2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public final void i5() {
        ArrayList arrayList;
        int i;
        if (this.wb) {
            int i2 = -1;
            int i3 = 0;
            long j = 0;
            while (true) {
                arrayList = this.P6;
                if (i3 >= arrayList.size()) {
                    break;
                }
                long e1 = ((ug7) arrayList.get(i3)).e1();
                if (j != e1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((ug7) arrayList.remove(i2));
                        }
                        Collections.sort(arrayList2, new wa((byte) 22));
                        arrayList.addAll(i2, arrayList2);
                    }
                    i2 = i3;
                    j = e1;
                }
                i3++;
            }
            if (i2 >= 0 && j != 0 && arrayList.size() - i2 > 1) {
                int size = arrayList.size() - i2;
                ArrayList arrayList3 = new ArrayList();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList3.add((ug7) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void i6() {
        int i;
        int i2;
        if (this.j3 == null && getParentActivity() != null) {
            rt1 rt1Var = new rt1(this, getParentActivity(), (byte) 1);
            this.j3 = rt1Var;
            rt1Var.setClickable(false);
            this.j3.setWillNotDraw(false);
            this.Nd.s(4, false, false);
            this.j3.setClipToPadding(false);
            ko koVar = new ko(getParentActivity(), true, true, true);
            this.m3 = koVar;
            i83 i83Var = i83.h;
            koVar.b(0.25f, 280L, i83Var);
            this.m3.setTextSize(cm.M(15.0f));
            this.m3.setTypeface(cm.o());
            m7c.U(this.m3, j6c.kf, getResourceProvider());
            this.m3.setGravity(3);
            this.j3.addView(this.m3, zdf.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.Z.addView(this.j3, zdf.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            ko koVar2 = new ko(getParentActivity(), true, false, true);
            this.n3 = koVar2;
            koVar2.b(0.0f, 420L, i83Var);
            this.n3.setScaleProperty(0.7f);
            this.n3.setTextSize(cm.M(15.0f));
            this.n3.setGravity(5);
            this.n3.setTypeface(cm.o());
            m7c.U(this.n3, j6c.i6, getResourceProvider());
            ko koVar3 = this.n3;
            if (this.Kd.f) {
                i = 2131745422;
            } else {
                i = 2131745421;
            }
            koVar3.setText(on6.M0(i, null));
            ko koVar4 = this.n3;
            koVar4.n = false;
            koVar4.setPadding(cm.M(15.33f), 0, cm.M(15.33f), 0);
            this.n3.setOnClickListener(new pn1(this, (byte) 2));
            this.n3.setAlpha(0.5f);
            this.n3.setClickable(false);
            this.j3.addView(this.n3, zdf.e(-2, -1, 117));
            ko koVar5 = new ko(getParentActivity(), true, true, true);
            this.o3 = koVar5;
            koVar5.setGravity(17);
            this.o3.setTypeface(cm.o());
            m7c.U(this.o3, j6c.mf, getResourceProvider());
            this.o3.setTextSize(cm.M(15.0f));
            ko koVar6 = this.o3;
            int i3 = j6c.X5;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = j6c.c6;
            m7c.R(koVar6, j6c.d0(themedColor, j6c.s(themedColor2, getThemedColor(i4))), m7c.M(i3), m7c.p(i3, i4), getResourceProvider());
            ko koVar7 = this.o3;
            if (this.G0.R) {
                i2 = 2131745487;
            } else {
                i2 = 2131745470;
            }
            koVar7.setText(on6.M0(i2, null));
            this.o3.setOnClickListener(new pn1(this, (byte) 3));
            this.o3.setVisibility(8);
            this.o3.setAlpha(0.0f);
            this.j3.addView(this.o3, zdf.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!dg2.T(chat) || this.e.megagroup) && this.j4 != 7 && !dg2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.l3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.l3.setImageResource(2131232431);
                m7c.s(this.l3, j6c.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.l3;
                int i5 = j6c.t8;
                m7c.R(imageView2, j6c.c0(getThemedColor(i5), 1, -1), null, m7c.M(i5), getResourceProvider());
                this.j3.addView(this.l3, zdf.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.l3.setOnClickListener(new pn1(this, (byte) 4));
                this.l3.setContentDescription(on6.M0(2131754775, null));
            }
            if (this.j4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.k3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.k3.setImageResource(2131232090);
                m7c.s(this.k3, j6c.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.k3;
                int i6 = j6c.t8;
                m7c.R(imageView4, j6c.c0(getThemedColor(i6), 1, -1), null, m7c.M(i6), getResourceProvider());
                this.j3.addView(this.k3, zdf.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.k3.setOnClickListener(new pn1(this, (byte) 5));
                this.k3.setContentDescription(on6.M0(2131748750, null));
            }
        }
    }

    public final defpackage.qs8 i7(defpackage.ug7 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.i7(ug7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):qs8");
    }

    public final boolean i8() {
        ekc ekcVar = this.j2;
        if (ekcVar != null) {
            return ekcVar.c;
        }
        if (dg2.c0(this.e) && O4()) {
            return true;
        }
        return false;
    }

    public final void i9() {
        long j;
        Integer valueOf = Integer.valueOf(this.q6);
        ArrayList arrayList = this.C6;
        arrayList.add(valueOf);
        if (this.j4 == 7) {
            hq5 a = hq5.a(this.currentAccount);
            String str = this.M3;
            int i = this.classGuid;
            int i2 = this.g4;
            int i3 = this.q6;
            this.q6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.R7 != 0) {
            ep7 messagesController = getMessagesController();
            long j2 = this.o6;
            long j3 = this.g7;
            int i4 = this.R7;
            int i5 = this.classGuid;
            int i6 = this.j4;
            long j4 = this.v4;
            int i7 = this.F4;
            int i8 = this.q6;
            this.q6 = i8 + 1;
            messagesController.g3(j2, j3, false, 30, 0, i4, true, 0, i5, 4, i6, j4, i7, i8, this.A4);
        } else if (this.P7 != 0 && (!n8() || this.P7 == this.h8 || this.A4)) {
            this.S7 = this.P7;
            int i9 = this.E7;
            if (i9 != 0) {
                this.g7 = i9;
                ep7 messagesController2 = getMessagesController();
                long j5 = this.g7;
                boolean z = this.C7;
                byte b = this.B7;
                int i10 = this.P7;
                int i11 = this.classGuid;
                int i12 = this.j4;
                long j6 = this.v4;
                int i13 = this.F4;
                int i14 = this.q6;
                this.q6 = i14 + 1;
                messagesController2.g3(j5, 0L, z, b, i10, 0, true, 0, i11, 3, i12, j6, i13, i14, this.A4);
            } else {
                ep7 messagesController3 = getMessagesController();
                long j7 = this.o6;
                long j8 = this.g7;
                boolean z2 = this.C7;
                byte b2 = this.B7;
                int i15 = this.P7;
                int i16 = this.classGuid;
                int i17 = this.j4;
                long j9 = this.v4;
                int i18 = this.F4;
                int i19 = this.q6;
                this.q6 = i19 + 1;
                messagesController3.g3(j7, j8, z2, b2, i15, 0, true, 0, i16, 3, i17, j9, i18, i19, this.A4);
            }
        } else if (this.D7) {
            this.q6++;
        } else {
            ep7 messagesController4 = getMessagesController();
            long j10 = this.o6;
            long j11 = this.g7;
            boolean z3 = this.C7;
            byte b3 = this.B7;
            int i20 = this.P7;
            int i21 = this.classGuid;
            int i22 = this.j4;
            long j12 = this.v4;
            int i23 = this.F4;
            int i24 = this.q6;
            this.q6 = i24 + 1;
            messagesController4.g3(j10, j11, z3, b3, i20, 0, true, 0, i21, 2, i22, j12, i23, i24, this.A4);
        }
        int i25 = this.j4;
        if (i25 == 0 || (i25 == 3 && k7() == getUserConfig().e())) {
            if (n8() && !this.A4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.q6));
            ep7 messagesController5 = getMessagesController();
            long j13 = this.o6;
            long j14 = this.g7;
            int i26 = this.classGuid;
            if (this.j4 == 3) {
                j = 0;
            } else {
                j = this.v4;
            }
            long j15 = j;
            int i27 = this.F4;
            int i28 = this.q6;
            this.q6 = i28 + 1;
            messagesController5.g3(j13, j14, false, 1, 0, 0, true, 0, i26, 2, 1, j15, i27, i28, this.A4);
        }
    }

    public final boolean ia() {
        ot1 ot1Var = this.d0;
        boolean z = ot1Var.r3;
        if (z) {
            ot1Var.j2();
            this.V3 = true;
        }
        cm.j3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void ib(boolean z) {
        ug7 ug7Var = this.f8;
        if (ug7Var != null) {
            if (z) {
                boolean[] zArr = this.Z6;
                zArr[1] = true;
                zArr[0] = true;
                this.d8 = 0;
                this.f7 = 0;
            }
            this.Z7 = 0;
            this.a8 = false;
            fb(ug7Var);
            this.f8 = null;
        }
    }

    public final void ic(ArrayList arrayList) {
        hc(true, null, null, arrayList, null, true, 0, null, false, 0L, null, true);
    }

    public final void id() {
        o8 o8Var;
        int i;
        if (this.h != null) {
            return;
        }
        xs1 xs1Var = this.D0;
        gt1 gt1Var = this.a2;
        if ((gt1Var != null && gt1Var.N) || ((o8Var = this.m9) != null && o8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        xs1Var.setImportantForAccessibility(i);
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int v0;
        if (f8()) {
            f6c resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                v0 = resourceProvider.f(j6c.q8);
            } else {
                v0 = j6c.v0(null, j6c.q8, true);
            }
            if (lq2.h(v0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = j6c.I.o();
        } else {
            z = this.Ic;
        }
        return !z;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        fjc fjcVar;
        ju1 ju1Var;
        jh9 jh9Var;
        if ((this.j4 == 5 && (this.P6.isEmpty() || this.v4 == 0)) || (((fjcVar = this.q0) != null && (fjcVar.y > 0.0f || fjcVar.f0)) || this.E9 || this.Kd.f || !this.Q9 || (((ju1Var = this.lb) != null && ju1Var.s) || ((jh9Var = this.Da) != null && jh9Var.a())))) {
            return false;
        }
        return true;
    }

    public TLRPC.User j() {
        return this.f;
    }

    public final void j5(boolean z) {
        ip7 ip7Var;
        if (this.g4 == 2 && (ip7Var = this.e4) != null) {
            String str = this.M3;
            vf7 vf7Var = ip7Var.I;
            if (!TextUtils.equals(ip7Var.y, str)) {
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
                cm.r(vf7Var);
                jnb jnbVar = ip7Var.H;
                if (jnbVar != null && jnbVar.I != 0) {
                    ConnectionsManager.getInstance(jnbVar.c).cancelRequest(jnbVar.I, true);
                    jnbVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    ip7Var.y = str;
                    ip7Var.H = new jnb(ip7Var.r, str2, trim);
                    if (z) {
                        vf7Var.run();
                    } else {
                        cm.g3(vf7Var, 1000L);
                    }
                }
                jnb jnbVar2 = ip7Var.H;
                if (jnbVar2 != null && jnbVar2.J > 0) {
                    ip7Var.f();
                }
            }
        }
    }

    public final void j6() {
        if (this.v2 == null && this.L1 == null) {
            js4 js4Var = new js4(getParentActivity(), this.Ka);
            this.u2 = js4Var;
            js4Var.setViewType(7);
            rkb rkbVar = new rkb(getParentActivity(), this.u2, 1, null);
            this.v2 = rkbVar;
            rkbVar.setClickable(true);
            this.v2.d.setText(on6.M0(2131747777, null));
            this.v2.setVisibility(8);
            this.v2.addView(this.u2, 0);
            this.v2.e(true, false);
            this.c4.addView(this.v2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            aq5 aq5Var = new aq5(this.currentAccount, this.resourceProvider, parentActivity);
            this.L1 = aq5Var;
            aq5Var.setOnHashtagClickListener(new kn1(this, (byte) 1));
            this.L1.setOnScrollListener(new x(this, (byte) 15));
            this.L1.setVisibility(8);
            this.c4.addView(this.L1, -1, -1);
            J5();
            H5();
        }
    }

    public final int j7() {
        if (this.j4 == 5) {
            return (int) this.v4;
        }
        return 0;
    }

    public final boolean j8() {
        if (this.p0 != null && o8()) {
            return true;
        }
        return false;
    }

    public final void j9(View view, boolean[] zArr, o8 o8Var, View view2) {
        int i;
        int i2;
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets != null) {
            i = rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        } else {
            i = 0;
        }
        if (i > 0 && !zArr[0] && o8Var == this.m9 && o8Var.isShowing() && view2.isLaidOut()) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int height = (view2.getHeight() + iArr[1]) - (view.getHeight() - i);
            int i3 = cm.m;
            int i4 = this.p9;
            if (height > 0) {
                i2 = cm.M(8.0f) + height;
            } else {
                i2 = 0;
            }
            int max = Math.max(i3, i4 - i2);
            if (max != this.p9) {
                zArr[0] = true;
                int i5 = this.o9;
                this.p9 = max;
                o8Var.update(i5, max, -1, -1);
            }
        }
    }

    public final void jb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.jb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void jc(ug7 ug7Var) {
        hc(true, ug7Var, null, null, null, true, 0, null, false, 0L, null, true);
    }

    public final void jd(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.G0.M((ug7) arrayList.get(i), false, z);
        }
    }

    public final void k5() {
        this.X.d();
        md();
        Uc();
        E5();
        B5();
        G5();
        F5();
        J5();
        S7();
        boolean z = true;
        if (this.w.s == 1) {
            z = false;
        }
        if (this.Ub != z) {
            this.Ub = z;
            checkSystemBarColors();
        }
    }

    public final TextureView k6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        cm.r(this.U8);
        if (this.N8 == null) {
            rt1 rt1Var = new rt1(this, getParentActivity(), (byte) 2);
            this.N8 = rt1Var;
            rt1Var.setOutlineProvider(new bn0(this, (byte) 3));
            this.N8.setClipToOutline(true);
            this.N8.setWillNotDraw(false);
            iy iyVar = new iy(getParentActivity());
            this.P8 = iyVar;
            iyVar.setBackgroundColor(0);
            if (z) {
                this.N8.addView(this.P8, zdf.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.R8 = textureView;
            textureView.setOpaque(false);
            this.P8.addView(this.R8, zdf.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.N8.getParent();
        if (viewGroup != null && viewGroup != this.p1) {
            viewGroup.removeView(this.N8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            nv1 nv1Var = this.p1;
            nv1Var.addView(this.N8, nv1Var.getIndexAboveBackground(), new FrameLayout.LayoutParams(cm.e3(i8(), X7()), cm.e3(i8(), X7())));
        }
        this.N8.setTag(null);
        this.P8.setDrawingReady(false);
        return this.R8;
    }

    public final long k7() {
        if (this.j4 == 3) {
            return this.v4;
        }
        return 0L;
    }

    public final boolean k8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.D0 != null && hwa.c()) {
            Boolean bool = this.jc;
            if (bool == null) {
                bool = Boolean.valueOf(fk6.e(360928));
                this.jc = bool;
            }
            if (bool.booleanValue()) {
                int i = Integer.MAX_VALUE;
                int i2 = 0;
                for (int i3 = 0; i3 < this.D0.getChildCount(); i3++) {
                    i2 += this.D0.getChildAt(i3).getHeight();
                    int top = this.D0.getChildAt(i3).getTop();
                    if (top < i) {
                        i = top;
                    }
                }
                float f2 = i;
                if (f2 <= this.V9) {
                    d5(this.fragmentBeginToShow);
                }
                boolean[] zArr = this.X6;
                boolean z3 = zArr[0];
                ArrayList arrayList = this.P6;
                if ((!z3 || ((this.g7 != 0 && !zArr[1]) || arrayList.isEmpty())) && this.b7 && f2 > this.V9 && (!arrayList.isEmpty() ? i2 != 0 : this.ic)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !this.inTransitionAnimation || (frameLayout = this.i1) == null || frameLayout.getVisibility() != 0 || this.i1.getChildCount() <= 0) {
                    if (!z && this.i7 == 0) {
                        d5(this.fragmentBeginToShow);
                    }
                    if (hwa.o() != 0 && !this.xa && this.fragmentBeginToShow) {
                        if (z && this.i7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable m = this.Ka.m();
                        nv1 nv1Var = this.p1;
                        if (nv1Var != null) {
                            m = nv1Var.getBackgroundImage();
                        }
                        if (m instanceof rt7) {
                            rt7 rt7Var = (rt7) m;
                            if (rt7Var.F != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    rt7Var.d();
                                    if (rt7Var.F) {
                                        rt7Var.f = 1.0f - ((rt7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        rt7Var.d = true;
                                    }
                                }
                                rt7Var.F = z2;
                                rt7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                rt7Var.E = f3;
                                rt7Var.A();
                            } else if (z2) {
                                rt7Var.A();
                            }
                        }
                    }
                    if (z || (this.i7 != 0 && System.currentTimeMillis() - this.i7 <= 200)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void k9(long j) {
        getMediaDataController().J0(j, j, true, this.classGuid, null);
    }

    public final void kb() {
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.classGuid = ConnectionsManager.generateClassGuid();
        this.P7 = 0;
        this.F7 = false;
        this.G7 = true;
        this.C6.clear();
    }

    public final void kc(ug7 ug7Var, ow1 ow1Var) {
        hc(true, ug7Var, null, null, null, true, 0, ow1Var, false, 0L, null, true);
    }

    public final void kd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.kd():void");
    }

    @Override
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
        xb(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final void l5() {
        TLRPC.Chat M0;
        long j = getArguments().getInt("search_from_user_id", 0);
        if (j != 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                Fa("");
                ImageView imageView = this.l3;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                zb(null, X1);
                return;
            }
            return;
        }
        long j2 = getArguments().getInt("search_from_chat_id", 0);
        if (j2 != 0 && (M0 = getMessagesController().M0(Long.valueOf(j2))) != null) {
            Fa("");
            ImageView imageView2 = this.l3;
            if (imageView2 != null) {
                imageView2.callOnClick();
            }
            zb(M0, null);
        }
    }

    public final void l6() {
        if (this.p1 != null && this.c2 == null && getParentActivity() != null) {
            this.c2 = new m7((byte) 1, getParentActivity(), this);
            R7();
            TextView textView = new TextView(getParentActivity());
            this.fd = textView;
            int i = j6c.Re;
            m7c.X(textView, i, getResourceProvider());
            this.fd.setTextSize(1, 14.0f);
            this.fd.setGravity(17);
            this.fd.setPadding(cm.M(16.0f), cm.M(10.0f), cm.M(16.0f), cm.M(10.0f));
            this.fd.setText(on6.M0(2131744871, null));
            this.e1.addView(this.fd, zdf.o(-1, -2));
            this.e1.i(2, this.fd);
            this.e1.h(this.fd);
            this.e1.j(this.fd, false, false);
            this.c2.setClickable(true);
            this.e1.addView(this.c2, zdf.o(-1, 44));
            this.e1.i(2, this.c2);
            this.e1.h(this.c2);
            TextView textView2 = new TextView(getParentActivity());
            this.f2 = textView2;
            int i2 = j6c.k7;
            m7c.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.f2;
            float M = cm.M(18.0f);
            int M2 = cm.M(4.0f);
            m7c.R(textView3, j6c.T(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, m7c.g(i2, 25), getResourceProvider());
            this.f2.setTag(Integer.valueOf(i2));
            this.f2.setTextSize(1, 14.0f);
            this.f2.setTypeface(cm.o());
            this.f2.setSingleLine(true);
            this.f2.setMaxLines(1);
            this.f2.setGravity(17);
            this.c2.addView(this.f2, zdf.e(-1, -1, 51));
            this.f2.setOnClickListener(new pn1(this, (byte) 7));
            mi6 mi6Var = new mi6(getParentActivity(), this.Ka);
            this.l2 = mi6Var;
            m7c.X(mi6Var, i, getResourceProvider());
            this.l2.setTextSize(1, 13.3f);
            this.l2.setDisablePaddingsOffset(true);
            m7c.G(this.l2, j6c.Rl, getResourceProvider());
            this.l2.setGravity(17);
            this.l2.setPadding(0, cm.M(9.0f), 0, cm.M(9.0f));
            this.e1.addView(this.l2, zdf.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.e1.i(8, this.l2);
            this.e1.h(this.l2);
            TextView textView4 = new TextView(getParentActivity());
            this.d2 = textView4;
            int i3 = j6c.Se;
            m7c.X(textView4, i3, getResourceProvider());
            this.d2.setVisibility(8);
            this.d2.setTextSize(1, 14.0f);
            this.d2.setTypeface(cm.o());
            this.d2.setSingleLine(true);
            this.d2.setMaxLines(1);
            this.d2.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
            this.d2.setGravity(17);
            TextView textView5 = this.d2;
            float M3 = cm.M(18.0f);
            int M4 = cm.M(4.0f);
            m7c.R(textView5, j6c.T(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, m7c.g(i3, 25), getResourceProvider());
            this.c2.addView(this.d2, zdf.e(-1, -1, 51));
            this.d2.setOnClickListener(new pn1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.g2 = textView6;
            m7c.X(textView6, i3, getResourceProvider());
            this.g2.setVisibility(8);
            this.g2.setTextSize(1, 14.0f);
            this.g2.setTypeface(cm.o());
            this.g2.setSingleLine(true);
            this.g2.setMaxLines(1);
            this.g2.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
            this.g2.setGravity(17);
            this.g2.setText(on6.M0(2131745687, null));
            m7c.R(this.g2, j6c.c0(getThemedColor(i3) & 436207615, 3, -1), null, m7c.g(i3, 25), getResourceProvider());
            this.e1.addView(this.g2, zdf.o(-1, 48));
            this.e1.i(4, this.g2);
            this.e1.h(this.g2);
            this.g2.setOnClickListener(new pn1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.m2 = imageView;
            imageView.setImageResource(2131231996);
            this.m2.setContentDescription(on6.M0(2131752000, null));
            ImageView imageView2 = this.m2;
            int i4 = j6c.c6;
            m7c.R(imageView2, j6c.K(getThemedColor(i4), 0, 0), null, m7c.M(i4), getResourceProvider());
            m7c.s(this.m2, j6c.Oe, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.m2.setScaleType(ImageView.ScaleType.CENTER);
            this.c2.addView(this.m2, zdf.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.m2.setOnClickListener(new pn1(this, (byte) 10));
        }
    }

    public final int l7(int i) {
        return (int) xv2.C((((this.D0.getMeasuredHeight() - this.hb) - this.V9) - this.w.e()) - cm.M(53.0f), i, 2.0f, -cm.M(2.0f));
    }

    public final boolean l8() {
        if (this.f != null && this.h == null && this.j4 == 0 && getMessagesController().r2(this.f.id)) {
            return true;
        }
        return false;
    }

    public final void l9() {
        if (this.r5) {
            this.r5 = false;
            MediaController x = MediaController.x();
            if (x.I() && !x.J() && x.i1 == this.classGuid) {
                x.B0(false);
            }
        }
    }

    public final void la() {
        a5(5, this.h1, true);
        a5(1, this.d0, false);
        a5(4, this.j3, true);
        a5(3, this.g1, false);
        a5(2, this.W, false);
        float f = this.Id.e;
        i6g i6gVar = this.Nd;
        float e = le9.e(1.0f, f, 1.0f - ((float[]) i6gVar.b)[5], 1.0f);
        ax1 ax1Var = this.h1;
        if (ax1Var != null) {
            ax1Var.setTotalVisibilityFactor(e);
        }
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            ot1Var.setTranslationY(cm.M(54.0f) * e);
        }
        rt1 rt1Var = this.j3;
        if (rt1Var != null) {
            rt1Var.setTranslationY(cm.M(54.0f) * e);
        }
        st1 st1Var = this.g1;
        if (st1Var != null) {
            st1Var.setTranslationY(cm.M(54.0f) * e);
        }
        rt1 rt1Var2 = this.W;
        if (rt1Var2 != null) {
            rt1Var2.setTranslationY(cm.M(54.0f) * e);
        }
        dd2 dd2Var = this.X;
        if (dd2Var != null) {
            dd2Var.setInputBubbleAlpha((int) ((1.0f - e) * 255.0f));
            this.X.setInputBubbleTranslationY(cm.M(54.0f) * e);
        }
        Yc();
        st1 st1Var2 = this.g1;
        fo0 fo0Var = this.Gd;
        if (st1Var2 != null) {
            st1Var2.setTotalVisibilityFactor((1.0f - fo0Var.e) * ((float[]) i6gVar.b)[3]);
        }
        jg2 jg2Var = this.va;
        if (jg2Var != null) {
            float f2 = fo0Var.e;
            if (jg2Var.W != f2) {
                jg2Var.W = f2;
                this.fragmentView.invalidate();
            }
        }
        I5();
    }

    public final void lb() {
        this.Dc = null;
        this.Bc = 0;
        this.Cc = -1;
        this.Ec = null;
        this.Fc = null;
        this.B1.d(false);
    }

    public final void lc(ij7 ij7Var) {
        hc(true, null, null, null, null, true, 0, null, false, 0L, ij7Var, true);
    }

    public final void ld() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.B1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.J9 && !E7() && !this.d0.Z0() && !this.vb && (!this.K3 || getMediaDataController().c1.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.k6 != 0 && SystemClock.elapsedRealtime() >= this.k6 + 150) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.C1 = false;
        } else {
            this.X7 = 0;
            this.E6 = 0;
            z2 = true;
        }
        ot1 ot1Var = this.d0;
        if (ot1Var != null && ot1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        e22 e22Var = this.B1;
        if (z && !z3) {
            z4 = true;
        }
        e22Var.e(1, z4, z2);
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        L6(str, null);
        if (x5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                loa b = loa.b(str, this.o6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = d7();
                z3 = z2;
                b.L = z3;
                b.S = j2;
                b.T = p7();
                b.V = this.B5;
                noa.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.o6, false, false, true, 0, 0, null, -1, j2, p7(), this.B5);
            k5 accountInstance = getAccountInstance();
            noa.U(i, this.o6, j, j2, p7(), accountInstance, this.G5, null, this.I5, this.p4, this.K5, this.B5, null, d7(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            K4();
        }
    }

    public final void m5() {
        ug7 ug7Var;
        if (!this.U4 && (ug7Var = this.f8) != null) {
            if (this.P6.indexOf(ug7Var) >= 0) {
                this.V4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.T4 != null) {
        } else {
            ko1 ko1Var = new ko1(this, (byte) 13);
            this.T4 = ko1Var;
            cm.f3(ko1Var);
        }
    }

    public final void m6() {
        int i;
        if (this.j2 == null && getParentActivity() != null) {
            if (this.P2 == null) {
                h6();
            }
            ekc ekcVar = new ekc(getParentActivity(), this, this.currentAccount, a(), O4(), getResourceProvider());
            this.j2 = ekcVar;
            ekcVar.V = new er1(this, (byte) 3);
            ekcVar.setSideMenuBackgroundDrawable(this.O.c(ekcVar, pfe.o(this.Ka), false));
            ekc ekcVar2 = this.j2;
            ekcVar2.setTopMenuBackgroundDrawable(this.O.c(ekcVar2, pfe.o(this.Ka), false));
            this.j2.setCurrentTopic(c());
            this.j2.setOnNewTopicSelected(new er1(this, (byte) 4));
            this.j2.setOnTopicSelected(new tn1(this, (byte) 3));
            this.j2.setOnDialogSelected(new tn1(this, (byte) 4));
            int indexOfChild = this.p1.indexOfChild(this.c0);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.p1.addView(this.j2, i, zdf.f(-1.0f, -1, 51, 0, -cm.M(5.0f), 0, 0));
            this.j2.m();
            Ld();
            gt1 gt1Var = this.a2;
            if (gt1Var != null) {
                gt1Var.bringToFront();
            }
        }
    }

    public final int m7(ug7 ug7Var) {
        return l7(b7(ug7Var, !TextUtils.isEmpty(this.l8))) - ub(ug7Var);
    }

    public final boolean m8() {
        if (getUserConfig().e() == a() && !getMessagesController().F1().b && getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void m9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        if (tL_error == null) {
            l47.d0(this.currentAccount).H0(false, true, null);
            pa(user.id, this.G8, false);
        }
    }

    public final void ma(boolean z, boolean z2) {
        if (this.V3) {
            cm.g3(new d00(this, (byte) 18), 200L);
            if (z2) {
                this.V3 = false;
            }
        }
        if (z && !this.vb) {
            cm.Y2(getParentActivity(), this.classGuid);
        }
    }

    public final void mb(defpackage.bf2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.mb(bf2):void");
    }

    public final void mc(boolean z, TLRPC.WebPage webPage, boolean z2) {
        hc(z, null, null, null, webPage, true, 0, null, z2, 0L, null, true);
    }

    public final void md() {
        e22 e22Var = this.B1;
        ez ezVar = this.w;
        if (e22Var != null) {
            this.B1.setTranslationY((((-ezVar.d()) - this.X.getInputBubbleHeight()) - x7(akc.c)) - cm.M(13.0f));
        }
        if (this.v1 != null) {
            this.v1.setTranslationY((-ezVar.d()) - cm.M(16.0f));
        }
    }

    public final void n5(boolean z) {
        if (this.I5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.P6;
                if (i < arrayList.size()) {
                    ug7 ug7Var = (ug7) arrayList.get(i);
                    if (ug7Var != null && ug7Var.f1() == this.I5.f1() && ug7.B0(ug7Var.k) == ug7.B0(this.I5.k)) {
                        this.I5 = ug7Var;
                        ow1 ow1Var = this.G5;
                        if (ow1Var != null) {
                            ow1Var.a(ug7Var);
                        }
                        if (z) {
                            yg7 yg7Var = this.A5;
                            if (yg7Var != null) {
                                ug7 ug7Var2 = this.I5;
                                pg7 pg7Var = this.E5;
                                if (pg7Var == null) {
                                    pg7Var = Z6(ug7Var2.d1());
                                }
                                yg7Var.f(ug7Var2, pg7Var, this.o6, this.G5);
                            }
                            J6();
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

    public final void n6() {
        if (this.h2 == null && getParentActivity() != null) {
            l6();
            if (this.e1 != null) {
                au1 au1Var = new au1(this, getParentActivity(), this, this.Ka);
                this.h2 = au1Var;
                this.e1.addView(au1Var, zdf.r(-1, 36, 83));
                this.e1.i(12, this.h2);
                this.e1.h(this.h2);
            }
        }
    }

    public final int n7(View view) {
        pj4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.D0.getMeasuredHeight() - view.getBottom()) - this.D0.getPaddingBottom()) + "} chatHeight=" + this.D0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.D0.getPaddingBottom());
        return (this.D0.getMeasuredHeight() - view.getBottom()) - this.D0.getPaddingBottom();
    }

    public final boolean n8() {
        if (this.p4 != null) {
            return true;
        }
        return false;
    }

    public final void n9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ep7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new qq1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void na() {
        this.U4 = true;
        ov1 ov1Var = this.A9;
        cm.r(ov1Var.f0);
        ov1Var.z = false;
        jp1 jp1Var = new jp1(this, (byte) 2);
        int i = this.Z7;
        if (i != 0) {
            xb(i, 0, false, this.Y7 ? 1 : 0, true, 0, null, null, jp1Var);
            return;
        }
        int i2 = this.X7;
        if (i2 > 0) {
            xb(i2, 0, true, this.Y7 ? 1 : 0, true, 0, null, null, jp1Var);
            return;
        }
        wb(!this.dc, jp1Var);
        this.dc = false;
        if (!this.Y4.isEmpty()) {
            this.f5 = true;
            this.e5 = ((Integer) this.Y4.get(0)).intValue();
        }
    }

    public final void nb() {
        rt7 k;
        xw1 xw1Var = this.Ka;
        if (xw1Var != null) {
            Drawable m = xw1Var.m();
            if (this.fragmentView != null) {
                m = this.p1.getBackgroundImage();
            }
            if (m instanceof eb2) {
                m = ((eb2) m).c(true);
            }
            if (m instanceof rt7) {
                ((rt7) m).y(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof sf7) && (k = ((sf7) themedDrawable).k()) != null) {
                k.y(false);
            }
        }
    }

    public final void nc(boolean z) {
        if (this.p3 != null && !e8() && !this.ba) {
            if (this.p3.getTag() == null) {
                AnimatorSet animatorSet = this.y3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.p3.setTag(1);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.y3 = animatorSet2;
                animatorSet2.setDuration(150L);
                this.y3.playTogether(ObjectAnimator.ofFloat(this.p3, View.ALPHA, 1.0f));
                this.y3.addListener(new bs1(this, (byte) 4));
                this.y3.start();
            }
            if (!z) {
                T7();
                this.s3 = (short) 1000;
            }
        }
    }

    public final void nd(boolean z) {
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
        if ((!n8() || this.A4) && this.d3 != null) {
            if (!this.j6) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (this.Y4.size() > 1 && !this.a3) {
                objArr = 1;
            } else {
                objArr = null;
            }
            if (this.d3.getTag() != null) {
                objArr2 = 1;
            } else {
                objArr2 = null;
            }
            if (this.c3.getTag() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.b3.getTag() != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (objArr == null && !this.Gc && !this.a3) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (objArr != null && !this.Gc && !this.a3) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.Gc && !this.a3) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (objArr2 == objArr && z3 == z7 && z4 == z5) {
                z8 = false;
            } else {
                AnimatorSet animatorSet = this.e3;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.e3 = null;
                }
                if (z2) {
                    if (objArr != null) {
                        this.d3.setVisibility(0);
                    } else if (z5) {
                        this.b3.setVisibility(0);
                    }
                    if (z7) {
                        this.c3.setVisibility(0);
                        this.c3.setAlpha(0.0f);
                        this.c3.setScaleX(0.4f);
                        this.c3.setScaleY(0.4f);
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.e3 = animatorSet2;
                    ImageView imageView = this.d3;
                    Property property = View.ALPHA;
                    if (z6) {
                        f10 = 1.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, property, f10);
                    ImageView imageView2 = this.d3;
                    Property property2 = View.SCALE_X;
                    if (z6) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.4f;
                    }
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property2, f11);
                    ImageView imageView3 = this.d3;
                    Property property3 = View.SCALE_Y;
                    if (z6) {
                        f12 = 1.0f;
                    } else {
                        f12 = 0.4f;
                    }
                    z8 = false;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView3, property3, f12);
                    ImageView imageView4 = this.b3;
                    if (z5) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    num = 1;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(imageView4, property, f13);
                    ImageView imageView5 = this.b3;
                    if (z5) {
                        f14 = 1.0f;
                    } else {
                        f14 = 0.4f;
                    }
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(imageView5, property2, f14);
                    ImageView imageView6 = this.b3;
                    if (z5) {
                        f15 = 1.0f;
                    } else {
                        f15 = 0.4f;
                    }
                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(imageView6, property3, f15);
                    RadialProgressView radialProgressView = this.c3;
                    if (!z7) {
                        f16 = 0.0f;
                    } else {
                        f16 = 1.0f;
                    }
                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(radialProgressView, property, f16);
                    RadialProgressView radialProgressView2 = this.c3;
                    if (!z7) {
                        f17 = 0.4f;
                    } else {
                        f17 = 1.0f;
                    }
                    ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(radialProgressView2, property2, f17);
                    RadialProgressView radialProgressView3 = this.c3;
                    if (!z7) {
                        f18 = 0.4f;
                    } else {
                        f18 = 1.0f;
                    }
                    animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(radialProgressView3, property3, f18));
                    this.e3.setInterpolator(i83.h);
                    this.e3.setDuration(360L);
                    this.e3.addListener(new hr1(this, z5, z6, z7));
                    this.e3.start();
                } else {
                    num = 1;
                    z8 = false;
                    ImageView imageView7 = this.b3;
                    if (z5) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    imageView7.setAlpha(f);
                    ImageView imageView8 = this.b3;
                    if (z5) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.4f;
                    }
                    imageView8.setScaleX(f2);
                    ImageView imageView9 = this.b3;
                    if (z5) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.4f;
                    }
                    imageView9.setScaleY(f3);
                    ImageView imageView10 = this.b3;
                    if (z5) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    imageView10.setVisibility(i);
                    ImageView imageView11 = this.d3;
                    if (z6) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    imageView11.setAlpha(f4);
                    ImageView imageView12 = this.d3;
                    if (z6) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.4f;
                    }
                    imageView12.setScaleX(f5);
                    ImageView imageView13 = this.d3;
                    if (z6) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.4f;
                    }
                    imageView13.setScaleY(f6);
                    ImageView imageView14 = this.d3;
                    if (z6) {
                        i2 = 0;
                    } else {
                        i2 = 4;
                    }
                    imageView14.setVisibility(i2);
                    RadialProgressView radialProgressView4 = this.c3;
                    if (z7) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    radialProgressView4.setAlpha(f7);
                    RadialProgressView radialProgressView5 = this.c3;
                    if (z7) {
                        f8 = 1.0f;
                    } else {
                        f8 = 0.4f;
                    }
                    radialProgressView5.setScaleX(f8);
                    RadialProgressView radialProgressView6 = this.c3;
                    if (z7) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.4f;
                    }
                    radialProgressView6.setScaleY(f9);
                    RadialProgressView radialProgressView7 = this.c3;
                    if (z7) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    radialProgressView7.setVisibility(i3);
                }
                ImageView imageView15 = this.b3;
                if (z5) {
                    num2 = num;
                } else {
                    num2 = null;
                }
                imageView15.setTag(num2);
                ImageView imageView16 = this.d3;
                if (objArr != null) {
                    num3 = num;
                } else {
                    num3 = null;
                }
                imageView16.setTag(num3);
                RadialProgressView radialProgressView8 = this.c3;
                if (z7) {
                    num4 = num;
                } else {
                    num4 = null;
                }
                radialProgressView8.setTag(num4);
            }
            if (this.R2 != null) {
                if (n8() && !this.A4) {
                    boolean z9 = z8;
                    this.R2.c(z9 ? 1 : 0, 1, z9);
                    return;
                }
                this.R2.c((this.Y4.size() - 1) - Collections.binarySearch(this.Y4, Integer.valueOf(this.c5), Comparator$CC.reverseOrder()), this.Y4.size(), z2);
            }
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.j4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof zw1) && ((zw1) eVar).b8()) {
                return false;
            }
        }
        if (this.c7 && !this.Ib) {
            return true;
        }
        return false;
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        L6(((moa) arrayList.get(0)).d, ((moa) arrayList.get(0)).i);
        noa.W(getAccountInstance(), arrayList, this.o6, this.I5, this.p4, null, this.G5, true, false, this.K5, null, z, i, 0, ((moa) arrayList.get(0)).t, null, d7(), 0L, false, j, p7(), this.B5, null, false);
        K4();
        if (i != 0) {
            int i2 = this.k4;
            if (i2 == -1) {
                this.k4 = 0;
                i2 = 0;
            }
            this.k4 = arrayList.size() + i2;
            ud(true);
        }
    }

    public final void o5() {
        st1 st1Var;
        rt1 rt1Var;
        rt1 rt1Var2;
        ot1 ot1Var = this.d0;
        if (ot1Var != null && ot1Var.r4) {
            MediaController.x().R = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !dg2.v(chat)) {
            MediaController.x().R = false;
        } else if (!a.x && (((st1Var = this.g1) == null || st1Var.getVisibility() != 0) && (((rt1Var = this.W) == null || rt1Var.getVisibility() != 0) && ((rt1Var2 = this.j3) == null || rt1Var2.getVisibility() != 0)))) {
            MediaController.x().R = true;
        } else {
            MediaController.x().R = false;
        }
    }

    public final void o6() {
        if (this.Q3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Ka);
            this.Q3 = undoView;
            undoView.setAdditionalTranslationY(cm.M(51.0f));
            this.p1.addView(this.Q3, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final qw1 o7() {
        qw1 qw1Var = this.zd;
        if (qw1Var == null) {
            qw1 qw1Var2 = new qw1(this);
            this.zd = qw1Var2;
            return qw1Var2;
        }
        return qw1Var;
    }

    public final boolean o8() {
        if (g8()) {
            return getMessagesController().F1().e();
        }
        ekc ekcVar = this.j2;
        if (ekcVar == null || !ekcVar.a.f) {
            return false;
        }
        if (!dg2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!muc.w(user) || !user.bot_forum_sidebar) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void o9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        if (tL_error == null) {
            tL_attachMenuBot.side_menu_disclaimer_needed = false;
            tL_attachMenuBot.inactive = false;
            l47.d0(this.currentAccount).H0(false, true, null);
            pa(user.id, this.G8, false);
        }
    }

    public final void ob() {
        boolean z;
        ug7 ug7Var;
        CharSequence charSequence;
        boolean z2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j;
        st1 st1Var;
        ot1 ot1Var = this.d0;
        if (ot1Var != null && ot1Var.v2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.p5 && ot1Var != null && (st1Var = this.g1) != null && st1Var.getVisibility() != 0) {
            ug7Var = this.I5;
            charSequence = cm.p1(this.d0.getDraftMessage());
            z = this.d0.Q3;
        } else {
            z = true;
            ug7Var = null;
            charSequence = null;
        }
        if (this.H5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        l47 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && cm.Y0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Y = mediaDataController.Y(charSequenceArr, z2, false);
        long T5 = T5(ug7Var);
        TLRPC.DraftMessage T = getMediaDataController().T(this.o6, T5);
        if (T != null) {
            richMessage = T.rich_message;
        } else {
            richMessage = null;
        }
        l47 mediaDataController2 = getMediaDataController();
        long j2 = this.o6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (ug7Var != null && !ug7Var.p && ug7Var.j1 == null && !this.H5) {
            message = ug7Var.k;
        } else {
            message = null;
        }
        ow1 ow1Var = this.G5;
        ij7 ij7Var = this.B5;
        if (ij7Var != null) {
            suggestedPost = ij7Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        ot1 ot1Var2 = this.d0;
        if (ot1Var2 != null) {
            j = ot1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.U1(j2, T5, charSequence2, Y, message, ow1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final void oc(boolean z) {
        if (this.q3 != null && !e8()) {
            if (this.q3.getTag() == null) {
                ValueAnimator valueAnimator = this.z3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.q3.setTag(1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.A3, 1.0f);
                this.z3 = ofFloat;
                ofFloat.setDuration(150L);
                this.z3.addUpdateListener(new un1(this, (byte) 3));
                this.z3.addListener(new bs1(this, (byte) 6));
                this.z3.start();
            }
            if (!z) {
                T7();
                this.s3 = (short) 1000;
            }
        }
    }

    public final void od(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.od(int, boolean):void");
    }

    @Override
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        N7();
        if (!getMessagesController().N3() && getMessagesController().M3 <= 0 && getMessagesController().g4 < 2 && !getUserConfig().p() && (arrayList = this.P6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ug7 ug7Var = (ug7) arrayList.get(i);
                if (ug7Var != null && !ug7Var.T3() && ((ug7.W4(ug7Var.k) || ug7Var.l4()) && !ug7Var.K4() && (ug7Var.k.media_unread || dg2.V(this.e)))) {
                    nlc.z(ug7Var, false);
                }
            }
        }
        this.X3 = false;
        O7();
        ArrayList arrayList2 = nlc.R;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        k21 k21Var = this.Fc;
        if (k21Var != null) {
            k21Var.a(false);
            this.Fc = null;
        }
        this.W3.h();
        super.onBecomeFullyHidden();
    }

    @Override
    public void onBecomeFullyVisible() {
        this.X3 = true;
        super.onBecomeFullyVisible();
        if (this.T) {
            showDialog(this.S);
        }
        if (this.fc) {
            ot1 ot1Var = this.d0;
            if (ot1Var != null) {
                ot1Var.r1();
                ot1 ot1Var2 = this.d0;
                ot1Var2.X0 = false;
                s02 s02Var = ot1Var2.Y0;
                if (s02Var != null) {
                    s02Var.s(false);
                }
            }
            this.fc = false;
        }
        if (this.N1 != null) {
            cm.g3(new er1(this, (byte) 0), 600L);
        }
        if (this.K4 && !this.L4) {
            this.L4 = true;
            w41 I = d51.b0(this).I(2131623993, on6.M0(2131743119, null), on6.M0(2131743121, null));
            I.j = 5000;
            I.w = new er1(this, (byte) 1);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        gh2 gh2Var = this.Ea;
        if (gh2Var != null && gh2Var.d()) {
            this.Ea.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        ug7 ug7Var;
        long j;
        long j2;
        long j3;
        ss1 ss1Var = this.s1;
        if (ss1Var != null) {
            ViewTreeObserver viewTreeObserver = ss1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new lr1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        S5(true);
        if (!cm.R1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.C0() || !PhotoViewer.q0().V0()) && (ug7Var = MediaController.x().y0) != null && ug7.Q4(ug7Var.k)) {
                    PhotoViewer.q0().T1(null, this, this.Ka);
                    getFileLoader().e0(ug7Var.F0(), false);
                    MediaController.x().l(true, true, false, true);
                    PhotoViewer q0 = PhotoViewer.q0();
                    if (ug7Var.D != 0) {
                        j = this.o6;
                        j2 = this.g7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (q0.m1(ug7Var, null, null, null, null, null, null, 0, this.mb, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.q0().n4 = this;
                    }
                    K7(false);
                    MediaController.x().z0 = null;
                }
            } else if (PhotoViewer.C0() && PhotoViewer.q0().p2) {
                PhotoViewer q02 = PhotoViewer.q0();
                if (q02.J2.c0()) {
                    if (q02.c3) {
                        q02.J2.r0(false);
                    }
                    MediaController x = MediaController.x();
                    b0d b0dVar = q02.J2;
                    ug7 ug7Var2 = q02.V4;
                    if (b0dVar != null && ug7Var2 != null) {
                        int i = ug7Var2.K1;
                        kj4.H(i).e0(ug7Var2.F0(), true);
                        x.J0 = false;
                        x.m();
                        x.I0 = b0dVar;
                        x.y0 = ug7Var2;
                        int i2 = x.q0 + 1;
                        x.q0 = i2;
                        b0dVar.N = new e07(x, i2, ug7Var2, (byte) 0);
                        x.T0 = false;
                        TextureView textureView = x.K0;
                        if (textureView != null) {
                            b0dVar.z0(textureView);
                        }
                        x.d(ug7Var2);
                        x.l0();
                        x.k0 = false;
                        ug7 ug7Var3 = x.y0;
                        x.y0 = ug7Var2;
                        if (!hwa.k(true)) {
                            x.v0(x.s);
                        }
                        x.u0(x.y0);
                        v18.f(i).k(v18.j2, ug7Var2, ug7Var3);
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
        gr1 gr1Var = this.Ca;
        float f = 0.0f;
        if (z && this.xa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof zw1) {
                this.U4 = true;
                zw1 zw1Var = (zw1) eVar;
                zw1Var.za = this;
                this.fragmentView.setAlpha(0.0f);
                this.p1.setSkipBackgroundDrawing(true);
                this.s1.setTranslationY(cm.M(8.0f));
                this.s1.getAvatarImageView().setAlpha(0.0f);
                this.s1.getAvatarImageView().setTranslationY(-cm.M(8.0f));
                this.ya = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ot1 ot1Var = this.d0;
                if (ot1Var != null) {
                    ot1Var.measure(View.MeasureSpec.makeMeasureSpec(cm.q.x, 1073741824), -2146483649);
                }
                rt1 rt1Var = this.W;
                if (rt1Var != null) {
                    rt1Var.measure(View.MeasureSpec.makeMeasureSpec(cm.q.x, 1073741824), -2146483649);
                }
                ot1 ot1Var2 = this.d0;
                if (ot1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = ot1Var2.getMeasuredHeight();
                }
                rt1 rt1Var2 = this.W;
                if (rt1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = rt1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                ot1 ot1Var3 = zw1Var.d0;
                if (ot1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = ot1Var3.getMeasuredHeight();
                }
                rt1 rt1Var3 = this.W;
                if (rt1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = rt1Var3.getMeasuredHeight();
                }
                this.ua = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new gl(this, zw1Var, (byte) 6));
                Xc();
                AnimatorSet animatorSet = new AnimatorSet();
                this.Ba = animatorSet;
                animatorSet.addListener(new gs1(this, zw1Var, runnable));
                this.Ba.setDuration(300L);
                this.Ba.setInterpolator(i83.f);
                this.Ba.playTogether(ofFloat2);
                cm.g3(gr1Var, 200L);
                return this.Ba;
            }
        }
        if (this.Pa && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof lic) {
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
                this.Ra = f;
                ofFloat.addUpdateListener(new wf0(this, (byte) 1));
                this.Qa = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                nv1 nv1Var = this.p1;
                if (nv1Var != null) {
                    nv1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Ba = animatorSet2;
                animatorSet2.addListener(new hs1(this, z, runnable));
                this.Ba.setDuration(150L);
                this.Ba.playTogether(ofFloat);
                if (z) {
                    cm.g3(gr1Var, 200L);
                } else {
                    this.Ba.start();
                }
                return this.Ba;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ee eeVar = this.S;
        if (eeVar != null && dialog == eeVar) {
            getMessagesController().V(0, this.o6, false);
            aw5 aw5Var = this.parentLayout;
            if (aw5Var != null && !aw5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        e0b e0bVar;
        cm.r(this.Gb);
        k10 k10Var = this.yb;
        if (k10Var != null) {
            k10Var.w = null;
            i3b i3bVar = (i3b) k10Var.d;
            if (i3bVar.e(k10Var)) {
                i3bVar.a(false);
            }
        }
        long j = this.o6;
        int[] iArr = nlc.O;
        ArrayList arrayList = new ArrayList(nlc.T.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ug7 ug7Var = (ug7) obj;
            if (ug7.B0(ug7Var.k) == j) {
                nlc.B(ug7Var);
            }
        }
        getMessagesController().J4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        b22 b22Var = this.f4;
        if (b22Var != null) {
            cm.r(b22Var.f);
            b22Var.L = false;
            ai4 ai4Var = b22Var.h;
            ai4Var.e &= ai4Var.d;
            ai4Var.b();
            ph4 ph4Var = b22Var.J;
            if (ph4Var != null) {
                ph4Var.a.b(false);
                ph4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = qh4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            ot1Var.i1();
        }
        ss1 ss1Var = this.s1;
        if (ss1Var != null && (e0bVar = ss1Var.g0) != null) {
            e0bVar.b(ss1Var.K);
        }
        gt1 gt1Var = this.a2;
        if (gt1Var != null && gt1Var.getAdapter() != null) {
            this.a2.getAdapter().P();
        }
        f61 f61Var = this.b2;
        if (f61Var != null) {
            f61Var.d();
        }
        s sVar = this.t3;
        if (sVar != null) {
            sVar.q();
        }
        n03 e = n03.e();
        if (e.l == this.N9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.la);
        v18.e().j(this.ma);
        getNotificationCenter().j(this.na);
        getNotificationCenter().j(this.oa);
        O7();
        jp1 jp1Var = this.g6;
        if (jp1Var != null) {
            cm.r(jp1Var);
            this.g6 = null;
        }
        v18 notificationCenter = getNotificationCenter();
        du1 du1Var = this.Ta;
        notificationCenter.getClass();
        boolean z2 = g31.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(du1Var)) {
                notificationCenter.o();
            }
            ep7 messagesController = getMessagesController();
            long j2 = this.o6;
            if (this.j4 == 1) {
                z = true;
            } else {
                z = false;
            }
            messagesController.Z4(j2, z, false);
            if (this.z4) {
                this.z4 = false;
                getMessagesController().m4(this.o6);
            }
            zpa zpaVar = this.Qb;
            if (zpaVar != null) {
                zpaVar.a();
                this.Qb = null;
            }
            getNotificationCenter().n(this, v18.s);
            if (this.j4 == 0 && cm.R1()) {
                getNotificationCenter().k(v18.j0, Long.valueOf(this.o6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController x = MediaController.x();
                if (x.J1 == null) {
                    x.J1 = new rw(x, (byte) 9);
                }
                a.d.postDelayed(x.J1, 5000L);
            }
            w84 w84Var = this.W3;
            if (w84Var != null) {
                w84Var.h();
            }
            if (this.f != null) {
                getMessagesController().m1.remove(Long.valueOf(this.f.id));
            }
            cm.B2(getParentActivity(), this.classGuid);
            f61 f61Var2 = this.b2;
            if (f61Var2 != null) {
                f61Var2.C0();
                this.b2 = null;
            }
            cm.N3(getParentActivity());
            if (dg2.T(this.e)) {
                getMessagesController().k5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.v8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().k5(getMessagesController().M0(Long.valueOf(this.v8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            ov1 ov1Var = this.A9;
            if (ov1Var != null) {
                ov1Var.e(false);
            }
            zs1 zs1Var = this.E0;
            if (zs1Var != null) {
                zs1Var.N();
            }
            wt1 wt1Var = this.cb;
            if (wt1Var != null) {
                wt1Var.c();
            }
            this.Ha = null;
            aw5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!ae ? 1 : 0);
                aw5 parentLayout2 = getParentLayout();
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
            ae = false;
            k21 k21Var = this.Fc;
            if (k21Var != null) {
                k21Var.a(false);
                this.Fc = null;
            }
            lf2 lf2Var = this.Ma;
            zw1 zw1Var = lf2Var.a;
            ArrayList arrayList2 = lf2Var.f;
            ArrayList arrayList3 = lf2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                zw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                zw1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            k89 k89Var = this.y8;
            if (k89Var != null) {
                k89Var.b(true);
                this.y8 = null;
            }
            ddb ddbVar = this.Bd;
            if (ddbVar != null) {
                ddbVar.setMessageCell(null);
                cm.E2(this.Bd);
                this.Bd = null;
                return;
            }
            return;
        }
        cq4.i("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.pc = true;
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null && ug7.Q4(ug7Var.k)) {
            MediaController.x().k(true, true);
        } else {
            MediaController.x().o0(this.R8, null, null, false);
        }
        ddb ddbVar = this.Bd;
        if (ddbVar != null) {
            ddbVar.setMessageCell(null);
            cm.E2(this.Bd);
            this.Bd = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        f61 f61Var;
        f61 f61Var2;
        boolean z;
        boolean z2;
        boolean z3;
        d42 d42Var;
        ot1 ot1Var = this.d0;
        boolean z4 = false;
        if (ot1Var != null && i == 2 && ot1Var.b4 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                noa.B(ot1Var.U).n0(ot1Var.a4, ot1Var.b4);
            }
            ot1Var.b4 = null;
            ot1Var.a4 = null;
        }
        gt1 gt1Var = this.a2;
        if (gt1Var != null && gt1Var.getAdapter() != null) {
            pd7 adapter = this.a2.getAdapter();
            if (i == 2) {
                TLRPC.User user = adapter.A0;
                if (user != null && user.bot_inline_geo) {
                    if (iArr.length > 0 && iArr[0] == 0) {
                        adapter.M0.n();
                    } else {
                        adapter.Q();
                    }
                }
            } else {
                adapter.getClass();
            }
        }
        if (i == 4) {
            f61 f61Var3 = this.b2;
            if (f61Var3 != null) {
                f61Var3.s1.o0();
            }
            yh2 yh2Var = this.Ha;
            if (yh2Var != null && (d42Var = yh2Var.Q1) != null) {
                d42Var.s1.o0();
            }
        } else if ((i == 5 || i == 30) && (f61Var = this.b2) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                f61Var.K0();
            }
        } else if ((i == 17 || i == 18) && (f61Var2 = this.b2) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f61Var2.s1;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.k0(z4);
            this.b2.s1.o0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ka, getParentActivity());
                String M0 = on6.M0(2131689472, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131746918, null);
                alertDialog$Builder.g(on6.M0(2131746906, null), new zq1(this, (byte) 3));
                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                alertDialog$Builder.o();
            }
        } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Wa(0);
        } else if (i == 20 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Wa(2);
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
                    u5d.l(this.e, null, this.u8, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                TLRPC.User user2 = this.f;
                if (i == 102) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                TLRPC.UserFull userFull = this.w8;
                if (userFull != null && userFull.video_calls_available) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                u5d.m(user2, z2, z3, getParentActivity(), getMessagesController().Y1(this.f.id), getAccountInstance());
                return;
            }
            u5d.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.onResume():void");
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
            ca5 ca5Var = this.M;
            if (ca5Var != null) {
                Iterator it = ca5Var.w.iterator();
                while (it.hasNext()) {
                    fn0 fn0Var = ((hn0) it.next()).m0;
                    if (fn0Var != null) {
                        fn0Var.h = true;
                    }
                }
            }
            ca5 ca5Var2 = this.N;
            if (ca5Var2 != null) {
                Iterator it2 = ca5Var2.w.iterator();
                while (it2.hasNext()) {
                    fn0 fn0Var2 = ((hn0) it2.next()).m0;
                    if (fn0Var2 != null) {
                        fn0Var2.h = true;
                    }
                }
            }
            Paint paint = this.c9;
            if (paint != null) {
                paint.setColor(getThemedColor(j6c.m8));
            }
            RadialProgressView radialProgressView = this.v0;
            if (radialProgressView != null) {
                if (X7()) {
                    i2 = j6c.Ea;
                } else {
                    i2 = j6c.Tc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            st1 st1Var = this.g1;
            if (st1Var != null) {
                st1Var.setAccentColor(getThemedColor(j6c.xi));
            }
            bz0 bz0Var = this.L0;
            if (bz0Var != null && bz0Var.getBackground() != null && ((themedColor4 = getThemedColor(j6c.xi)) != this.O0 || this.ec != j6c.I.o())) {
                this.O0 = themedColor4;
                this.ec = j6c.I.o();
                Drawable background = this.L0.getBackground();
                j6c.F1(background, themedColor4, false);
                j6c.F1(background, b6c.b(themedColor4), true);
            }
            Bb();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        Set<r7> set = this.Y0;
        Set<r7> set2 = this.X0;
        try {
            RadialProgressView radialProgressView2 = this.M0;
            if (radialProgressView2 != null) {
                radialProgressView2.setProgressColor(getThemedColor(this.N0));
            }
            NumberTextView numberTextView = this.X2;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(j6c.Qe));
            }
            RadialProgressView radialProgressView3 = this.c3;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(j6c.Pe));
            }
            mi6 mi6Var = this.l2;
            if (mi6Var != null && this.V0) {
                mi6Var.setEmojiColor(getThemedColor(j6c.Re));
            }
            if (this.S0 != null && (themedColor3 = getThemedColor(j6c.s6)) != this.P0) {
                this.P0 = themedColor3;
                this.S0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.T0 != null && (themedColor2 = getThemedColor(j6c.xi)) != this.Q0) {
                this.Q0 = themedColor2;
                this.T0.setTint(themedColor2);
            }
            if (this.U0 != null && (themedColor = getThemedColor(j6c.B6)) != this.R0) {
                this.R0 = themedColor;
                this.U0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            lw8 lw8Var = this.Rd;
            if (lw8Var != null && (i = this.W0) >= 0) {
                lw8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(j6c.j7);
                for (r7 r7Var : set2) {
                    if (r7Var != null) {
                        r7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int v0 = j6c.v0(null, j6c.j7, false);
                for (r7 r7Var2 : set) {
                    if (r7Var2 != null) {
                        r7Var2.a(v0, v0);
                    }
                }
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        ox1 ox1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = v18.r;
        int i2 = v18.L2;
        int i3 = v18.I0;
        int i4 = v18.s;
        if (z) {
            if (!this.j6) {
                this.j6 = true;
                kd();
            }
            iArr = this.la == 0 ? new int[]{i, i4, i3, i2, v18.C} : new int[]{i, i4, i3, i2};
            this.i6 = false;
            if (!z2) {
                this.k6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = muc.D(this.f) ? new int[]{i, i4, i3, i2, v18.X} : null;
            ot1 ot1Var = this.d0;
            if (ot1Var != null && (ox1Var = ot1Var.K2) != null) {
                cm.r(ox1Var);
                ot1Var.K2 = null;
            }
        }
        v5();
        this.la = getNotificationCenter().p(iArr, this.la, true);
    }

    @Override
    public final boolean p() {
        return this.U9;
    }

    public final boolean p5(boolean z, boolean z2) {
        ot1 ot1Var = this.d0;
        if (ot1Var == null || !ot1Var.Y0()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ka, getParentActivity());
            boolean z3 = this.d0.g1;
            ee eeVar = alertDialog$Builder.a;
            if (z3) {
                eeVar.V = on6.M0(2131751354, null);
                eeVar.X = on6.M0(2131751355, null);
            } else {
                eeVar.V = on6.M0(2131751351, null);
                eeVar.X = on6.M0(2131751352, null);
            }
            alertDialog$Builder.j(on6.M0(2131751353, null), new t61((byte) 2, this, z2));
            alertDialog$Builder.g(on6.M0(2131751730, null), null);
            showDialog(eeVar);
            return true;
        }
        return true;
    }

    public final ArrayList p6(ug7 ug7Var, boolean z) {
        ArrayList r = ny6.r(ug7Var);
        int f1 = ug7Var.f1();
        ug7Var.A0();
        if (f1 != 0) {
            ArrayList arrayList = this.P6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ug7 ug7Var2 = (ug7) arrayList.get(size);
                if ((ug7.B0(ug7Var2.k) != this.g7 || ug7.B0(ug7Var.k) == this.g7) && (((this.h == null && ug7Var2.f1() > f1) || (this.h != null && ug7Var2.f1() < f1)) && ((ug7.W4(ug7Var2.k) || ug7Var2.l4()) && !ug7Var2.X4() && !ug7Var2.k4() && (!z || (ug7Var2.k.media_unread && !ug7Var2.S3()))))) {
                    r.add(ug7Var2);
                }
            }
        }
        return r;
    }

    public final long p7() {
        ug7 ug7Var;
        TLRPC.Message message;
        ug7 ug7Var2;
        TLRPC.Message message2;
        if (!dg2.p0(this.e) || !dg2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.v4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (ug7Var2 = this.K5) != null && (message2 = ug7Var2.k) != null) {
            return gl3.n(message2.saved_peer_id);
        }
        if (i == 0 && (ug7Var = this.I5) != null && (message = ug7Var.k) != null) {
            return gl3.n(message.saved_peer_id);
        }
        return j;
    }

    public final void p8(int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        ArrayList arrayList = this.P6;
        if (!arrayList.isEmpty()) {
            int i4 = 1;
            ug7 ug7Var = (ug7) y40.g(1, arrayList);
            if ((((ug7) arrayList.get(0)).k.date >= i && ug7Var.k.date <= i) || (ug7Var.k.date >= i && this.X6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ug7 ug7Var2 = (ug7) arrayList.get(size);
                    if (ug7Var2.k.date >= i && ug7Var2.f1() != 0) {
                        int f1 = ug7Var2.f1();
                        if (ug7.B0(ug7Var2.k) != this.g7) {
                            i4 = 0;
                        }
                        l(f1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!gl3.B(this.o6)) {
                int M0 = this.F0.M0();
                int K0 = this.F0.K0();
                while (true) {
                    if (K0 <= M0) {
                        iv1 iv1Var = this.G0;
                        int i5 = iv1Var.N;
                        if (K0 >= i5 && K0 < iv1Var.O && (message = ((ug7) arrayList.get(K0 - i5)).k) != null) {
                            if (message.date < i) {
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
                this.u9.e(i2);
                ee eeVar = this.uc;
                if (eeVar != null) {
                    eeVar.dismiss();
                }
                nd(false);
                ee eeVar2 = new ee(3, this.Ka, getParentActivity());
                this.uc = eeVar2;
                eeVar2.setOnCancelListener(this.Sa);
                this.uc.r(1000L);
                int i6 = this.q6;
                this.w9 = i6;
                this.y9 = false;
                this.C6.add(Integer.valueOf(i6));
                this.x9 = 0;
                this.z9 = false;
                ep7 messagesController = getMessagesController();
                long j = this.o6;
                long j2 = this.g7;
                int i7 = this.classGuid;
                int i8 = this.j4;
                long j3 = this.v4;
                int i9 = this.F4;
                int i10 = this.q6;
                this.q6 = i10 + 1;
                messagesController.g3(j, j2, false, 30, 0, i, true, 0, i7, 4, i8, j3, i9, i10, this.A4);
                this.p3.setAlpha(0.0f);
                this.p3.setTag(null);
                this.A3 = 0.0f;
                bd();
                this.q3.setTag(null);
            }
        }
    }

    public final void p9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ep7.s1(this.currentAccount).o1(user.id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new qq1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void pa(long j, String str, boolean z) {
        qa();
        f61 f61Var = this.b2;
        if (f61Var != null) {
            f61Var.a1(j, str, z, false);
        }
    }

    public final void pb() {
        bf2 bf2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.D0.getChildCount()) {
                break;
            }
            View childAt = this.D0.getChildAt(i);
            if ((childAt instanceof mi2) && childAt.getBottom() > 0 && childAt.getTop() < this.D0.getHeight()) {
                bf2Var = childAt;
                break;
            }
            if (childAt instanceof bf2) {
                bf2 bf2Var2 = (bf2) childAt;
                int min = Math.min(bf2Var2.getBottom(), this.D0.getHeight()) - Math.max(0, bf2Var2.getTop());
                if (min > i2) {
                    bf2Var = bf2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (bf2Var != null) {
            at1 at1Var = this.F0;
            this.D0.getClass();
            at1Var.h1(RecyclerView.U(bf2Var), bf2Var.getTop() - ((int) this.V9), false);
        }
    }

    public final boolean pc() {
        ot1 ot1Var = this.d0;
        if (ot1Var != null && ot1Var.getVisibility() == 0) {
            SharedPreferences e1 = ep7.e1();
            if (!e1.getBoolean("gifhint", false)) {
                e1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.w2 == null) {
                    if (!this.w5) {
                        ot1 ot1Var2 = this.d0;
                        if (ot1Var2 != null) {
                            ot1Var2.a0();
                            l47.d0(ot1Var2.U).Y0(true, true, false, 0);
                            s02 s02Var = ot1Var2.Y0;
                            s02Var.J(false, false);
                            s02Var.P(false, false);
                            s02Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        nv1 nv1Var = this.p1;
                        int indexOfChild = nv1Var.indexOfChild(this.X);
                        if (indexOfChild != -1) {
                            ot1 ot1Var3 = this.d0;
                            ot1Var3.a0();
                            l47.d0(ot1Var3.U).Y0(true, true, false, 0);
                            s02 s02Var2 = ot1Var3.Y0;
                            s02Var2.J(false, false);
                            s02Var2.P(false, false);
                            s02Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.O2 = view;
                            view.setBackgroundResource(2131232704);
                            int i = indexOfChild + 1;
                            nv1Var.addView(this.O2, i, zdf.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            pr5 D4 = D4(310.0f, 3, i, false);
                            this.w2 = D4;
                            D4.d = 2300L;
                            D4.v(on6.M0(2131743788, null));
                            this.O2.setAlpha(0.0f);
                            this.O2.animate().alpha(1.0f).setDuration(300L).start();
                            View emojiButton = this.d0.getEmojiButton();
                            if (emojiButton != null) {
                                this.w2.z(emojiButton, true);
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void pd() {
        ug7 ug7Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.A4 && !this.a5.isEmpty() && this.Y4.size() == 1 && ((Integer) this.Y4.get(0)).intValue() == c() + 1) {
            ug7Var = (ug7) this.a5.get(this.Y4.get(0));
        } else {
            ug7Var = null;
        }
        this.q4 = ug7Var;
        if (this.A4 && ug7Var != null && (message = ug7Var.k) != null && (tL_forumTopic = this.u4) != null && !ug7.C5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.q4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (dg2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!dg2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.q4 = null;
        }
    }

    public final void q5() {
        if (!this.Xc) {
            this.Xc = true;
            if (!this.Yc && this.j4 == 0 && !getMessagesController().F1().b && getMessagesController().F1().c() > 2) {
                if (this.N1 != null && ep7.e1().getInt("savedhint", 0) < 1) {
                    this.N1.x();
                    this.Yc = true;
                    ep7.e1().edit().putInt("savedhint", ep7.e1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", ep7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.O1 != null && ep7.e1().getInt("savedsearchhint", 0) < 1) {
                    this.O1.x();
                    this.Yc = true;
                    ep7.e1().edit().putInt("savedsearchhint", ep7.e1().getInt("savedsearchhint", 0) + 1).apply();
                } else {
                    r5();
                }
            }
        }
    }

    public final void q6(int i, int i2, boolean z) {
        this.G0.Q.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.P6;
            if (i3 >= arrayList.size()) {
                break;
            }
            ug7 ug7Var = (ug7) arrayList.get(i3);
            int i4 = ug7Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.G0.Q.add(ug7Var);
            }
            i3++;
        }
        xs1 xs1Var = this.D0;
        if (xs1Var != null) {
            xs1Var.setEmptyView(null);
        }
        if (this.G0.Q.isEmpty()) {
            yc(true);
        }
        iv1 iv1Var = this.G0;
        iv1Var.P = true;
        iv1Var.J(true);
        o6();
        UndoView undoView = this.Q3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.o6, 81, new pq1(this, i, i2, z), new jp1(this, (byte) 20));
    }

    public final float q7(float f) {
        return (this.D0.getY() + f) - this.p1.getBackgroundTranslationY();
    }

    public final void q8(o8 o8Var) {
        if (Build.VERSION.SDK_INT >= 30 && o8Var != null && o8Var.isShowing()) {
            View contentView = o8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final nm7 nm7Var = new nm7(this, rootView, zArr, o8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(nm7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new xm1(nm7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void q9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            ep7.s1(this.currentAccount).k4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (j() != null) {
                tLObject2 = j();
            } else {
                tLObject2 = this.e;
            }
            if (!l47.v(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    cyb.v(null, 2131753091, d51.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    cyb.v(null, 2131753094, d51.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    cyb.v(null, 2131753090, d51.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !dg2.V(chat)) {
                        cyb.v(null, 2131753092, d51.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && dg2.V(chat2)) {
                        cyb.v(null, 2131753093, d51.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                pa(user.id, this.G8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                az azVar = new az(getParentActivity());
                azVar.setColor(j6c.v0(null, j6c.ca, false));
                m7c.h(j6c.F5, null, azVar);
                azVar.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                ee eeVar = alertDialog$Builder.a;
                eeVar.Z = azVar;
                eeVar.X = cm.V2(on6.a0("BotRequestAttachPermission", null, 2131752971, muc.r(user)));
                alertDialog$Builder.j(on6.M0(2131753140, null), new ou(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    gk2 gk2Var = new gk2(5, getResourceProvider(), getParentActivity());
                    gk2Var.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
                    gk2Var.setBackground(j6c.K0(false));
                    gk2Var.setMultiline(true);
                    gk2Var.e(cm.V2(on6.a0(null, null, 2131747386, muc.r(user))), "", true, false, false);
                    if (on6.a0) {
                        M = cm.M(16.0f);
                    } else {
                        M = cm.M(8.0f);
                    }
                    if (on6.a0) {
                        M2 = cm.M(8.0f);
                    } else {
                        M2 = cm.M(16.0f);
                    }
                    gk2Var.setPadding(M, 0, M2, 0);
                    gk2Var.setOnClickListener(new wd1(gk2Var, atomicBoolean, (byte) 7));
                    eeVar.K = (byte) 6;
                    alertDialog$Builder.n(gk2Var);
                }
                alertDialog$Builder.o();
            } else {
                qid.a(getParentActivity(), new sd(this, user, tL_attachMenuBot, (byte) 10), null);
            }
        }
    }

    public final void qa() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            ot1 ot1Var = this.d0;
            if (ot1Var == null || TextUtils.isEmpty(ot1Var.getSlowModeTimer())) {
                ot1 ot1Var2 = this.d0;
                if (ot1Var2 != null && ot1Var2.Z8.f) {
                    z = true;
                } else {
                    z = false;
                }
                Y5();
                f61 f61Var = this.b2;
                if (!z && this.j4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                f61Var.Y2 = z2;
                f61Var.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.B5 == null) && !z && this.j4 != 9) {
                    if (chat != null && !dg2.N(chat) && this.e.slowmode_enabled) {
                        this.b2.X0(10, true);
                    } else {
                        this.b2.X0(-1, true);
                    }
                } else {
                    this.b2.X0(1, true);
                }
                f61 f61Var2 = this.b2;
                f61Var2.e2 = true;
                f61Var2.E2.setVisibility(0);
                f61Var2.c2 = (byte) 0;
                f61Var2.J0 = false;
                f61Var2.K0 = false;
                f61Var2.r1 = true;
                f61Var2.N0 = null;
                t7 t7Var = f61Var2.z2;
                if (t7Var != null) {
                    f61Var2.y2.setTranslationY(0.0f);
                    t7Var.setVisibility(8);
                }
                this.b2.u0();
                this.b2.i0().setText(this.d0.getFieldText());
                f61 f61Var3 = this.b2;
                f61Var3.C0 = this.Ka;
                showDialog(f61Var3);
            }
        }
    }

    public final void qb(defpackage.ug7 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.qb(ug7):void");
    }

    public final void qc() {
        TLRPC.ChatFull chatFull = this.v8;
        if (chatFull != null && !this.L5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                cm.g3(new d00(this, (byte) 6), 1000L);
            }
        }
    }

    public final void qd(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.E1 > 0 && ((i = this.j4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.B1.e(4, z2, z);
        this.B1.c(4, this.E1, z);
    }

    @Override
    public final db2 r() {
        return this.s1;
    }

    public final void r5() {
        bf2 bf2Var;
        pr5 pr5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        pr5 pr5Var2 = this.P1;
        if (pr5Var2 != null && !pr5Var2.c0 && !this.ad && this.Xc && !this.Kd.f && System.currentTimeMillis() - this.Zc > 1800 && ep7.e1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.D0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.D0.getChildAt(childCount);
                    if (childAt instanceof bf2) {
                        bf2Var = (bf2) childAt;
                        wk9 wk9Var = bf2Var.R;
                        ug7 primaryMessageObject = bf2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !wk9Var.s.isEmpty()) {
                            bf2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + wk9Var.c;
                            if (f >= cm.M(240.0f) && f <= (cm.q.y - cm.M(25.0f)) - cm.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    bf2Var = null;
                    break;
                }
            }
            if (bf2Var != null) {
                wk9 wk9Var2 = bf2Var.R;
                this.ad = true;
                bf2Var.getLocationInWindow(iArr);
                this.P1.setTranslationY(((iArr[1] - pr5Var.getTop()) - cm.M(120.0f)) + wk9Var2.c);
                this.P1.q(0.0f, (((tk9) wk9Var2.s.get(0)).z / 2.0f) + (-cm.M(16.0f)) + iArr[0] + wk9Var2.b);
                this.P1.x();
                ep7.e1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            cm.r(new d00(this, (byte) 17));
            cm.g3(new d00(this, (byte) 17), 2000L);
        }
    }

    public final void r6(bf2 bf2Var, ug7 ug7Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        bf2 bf2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        ug7 ug7Var2 = ug7Var;
        final lx0 lx0Var = new lx0(this, ug7Var2, characterStyle, (byte) 23);
        y56 L = y56.L(this, bf2Var);
        cba cbaVar = new cba(getParentActivity(), this.Ka);
        L.p = new go1(cbaVar, (byte) 0);
        if (!str.startsWith("video?") && !l21.g(Uri.parse(str), false, null)) {
            z = true;
        } else {
            z = false;
        }
        boolean T2 = getMessagesController().T2(str);
        if (T2 && z) {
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
            i = 2131232279;
            z5 = z3;
            characterStyle2 = characterStyle;
            z6 = z2;
            bf2Var2 = bf2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231937;
            } else {
                i3 = 2131232279;
            }
            if (z2 && !z3) {
                i4 = 2131747397;
            } else {
                i4 = 2131747423;
            }
            String M0 = on6.M0(i4, null);
            z4 = z;
            i = 2131232279;
            str2 = "mailto:";
            km7 km7Var = new km7(this, str, characterStyle, ug7Var2, bf2Var, z2, z3, lx0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            ug7Var2 = ug7Var2;
            z6 = z2;
            bf2Var2 = bf2Var;
            L.b(i3, M0, km7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, on6.M0(2131747399, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    lx0 lx0Var2 = lx0Var;
                    zw1 zw1Var = this;
                    switch (b) {
                        case 0:
                            zw1Var.W8(lx0Var2, str3);
                            return;
                        default:
                            zw1Var.X8(lx0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !T2) {
            L.b(2131231937, on6.M0(2131747397, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    lx0 lx0Var2 = lx0Var;
                    zw1 zw1Var = this;
                    switch (b) {
                        case 0:
                            zw1Var.W8(lx0Var2, str3);
                            return;
                        default:
                            zw1Var.X8(lx0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia n1 = ug7.n1(ug7Var2);
        if ((n1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = n1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231846, on6.M0(2131747396, null), new io1(this, ug7Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751722;
        } else if (startsWith) {
            i2 = 2131751720;
        } else {
            i2 = 2131751721;
        }
        L.b(2131232117, on6.M0(i2, null), new gh(this, str, ug7Var2, startsWith, (byte) 5), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232534, on6.M0(2131742360, null), new ln1(this, str, (byte) 2), false);
        }
        cbaVar.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            cbaVar.f(bf2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof frc) {
            String d = l21.d(((frc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            cbaVar.f(bf2Var2, characterStyle2, spannableString2, false);
        } else {
            cbaVar.f(bf2Var2, characterStyle2, null, false);
        }
        showDialog(cbaVar);
    }

    public final float r7() {
        ekc ekcVar = this.j2;
        if (ekcVar != null) {
            return ekcVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final boolean r8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.r8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void r9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLRPC.TL_messages_getAttachMenuBot tL_messages_getAttachMenuBot = new TLRPC.TL_messages_getAttachMenuBot();
                    tL_messages_getAttachMenuBot.bot = ep7.s1(this.currentAccount).o1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getAttachMenuBot, new lm(this, user, (byte) 14));
                }
            }
        }
    }

    public final void ra() {
        n03.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        Y5();
        this.b2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.b2.X0(1, false);
        f61 f61Var = this.b2;
        f61Var.b3 = true;
        f61Var.a0(null);
        this.b2.u0();
        f61 f61Var2 = this.b2;
        f61Var2.C0 = this.Ka;
        if (this.visibleDialog != null) {
            f61Var2.show();
        } else {
            showDialog(f61Var2);
        }
    }

    public final void rb(long j) {
        at1 at1Var;
        ug7 messageObject;
        int n7;
        int abs;
        int i = -1;
        if (this.D0 != null && (at1Var = this.F0) != null && at1Var.y < 0) {
            int i2 = 0;
            if (this.Z6[0] && at1Var.K0() == 0) {
                this.I7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.D0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.D0.getChildAt(childCount);
                this.D0.getClass();
                if (RecyclerView.U(childAt) >= 0 && (childAt instanceof bf2) && (messageObject = ((bf2) childAt).getMessageObject()) != null && messageObject.b2() == j && (abs = Math.abs((n7 = n7(childAt)))) < i3) {
                    i = messageObject.f1();
                    i2 = n7;
                    i3 = abs;
                }
            }
            this.I7 = i;
            this.J7 = i2;
            return;
        }
        this.I7 = -1;
    }

    public final void rc(ug7 ug7Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        w41 G = d51.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new nn1(this, i);
        G.k(true);
        this.Y3 = ug7Var;
        this.Z3 = i;
    }

    public final void rd(boolean z) {
        boolean z2;
        int i;
        if (getParentActivity() == null) {
            return;
        }
        if (this.D1 > 0 && ((i = this.j4) == 0 || i == 8)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.B1.e(3, z2, z);
        this.B1.c(3, this.D1, z);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.r8 = bundle.getString("path");
    }

    @Override
    public final void s() {
        if (!this.A4) {
            if (this.f != null) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.f.id));
                if (X1 != null) {
                    this.f = X1;
                } else {
                    return;
                }
            } else if (this.e != null) {
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.e.id));
                if (M0 != null) {
                    this.e = M0;
                } else {
                    return;
                }
            }
            ss1 ss1Var = this.s1;
            if (ss1Var != null) {
                ss1Var.b();
            }
        }
    }

    public final void s5(boolean z) {
        int i;
        if (this.F0 != null && !this.L5 && !this.G0.P && !this.A7) {
            final int i2 = 0;
            int i3 = -1;
            final int i4 = -1;
            for (int i5 = 0; i5 < this.D0.getChildCount(); i5++) {
                int U = RecyclerView.U(this.D0.getChildAt(i5));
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
            iv1 iv1Var = this.G0;
            if (iv1Var.R) {
                int i6 = iv1Var.I;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().R0();
                    return;
                }
                return;
            }
            final int b = iv1Var.b();
            if (z) {
                i = 25;
            } else {
                i = 5;
            }
            final int i7 = i;
            if (this.j4 == 7) {
                if ((b - i4) - i2 <= i7 && !this.b7 && !this.X6[0]) {
                    this.b7 = true;
                    this.C6.add(Integer.valueOf(this.q6));
                    hq5 a = hq5.a(this.currentAccount);
                    String str = this.M3;
                    int i8 = this.classGuid;
                    int i9 = this.g4;
                    int i10 = this.q6;
                    this.q6 = i10 + 1;
                    a.e(i8, i9, i10, str);
                    return;
                }
                return;
            }
            cm.f3(new Runnable() {
                @Override
                public final void run() {
                    zw1.this.t8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void s6(CharacterStyle characterStyle, boolean z, ug7 ug7Var, bf2 bf2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        ug7 ug7Var2;
        ug7 ug7Var3;
        ug7 ug7Var4;
        TLRPC.WebPage webPage2;
        ug7 ug7Var5;
        bf2 bf2Var2;
        ug7 messageObject;
        ArrayList arrayList;
        pg7 pg7Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!d8() && (ug7Var == null || (message = ug7Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            bf2 bf2Var3 = null;
            if (characterStyle instanceof crc) {
                if (objArr == null || a() == 489000) {
                    ((crc) characterStyle).a();
                    o6();
                    UndoView undoView = this.Q3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && bf2Var != null) {
                    bf2Var.m3(-1);
                }
            } else if (characterStyle instanceof grc) {
                TLRPC.User X1 = getMessagesController().X1(Utilities.A(((grc) characterStyle).getURL()));
                if (X1 != null) {
                    ep7.s1(this.currentAccount).J3(X1, null, this, 0);
                }
                if (z && bf2Var != null) {
                    bf2Var.m3(-1);
                }
                ca(ug7Var, false, false);
            } else if (characterStyle instanceof hw4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((hw4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = bf2Var.getMessageObject()) == null) {
                    bf2Var2 = bf2Var;
                } else {
                    if (messageObject.d1() != 0 && (pg7Var = (pg7) this.S6.f(messageObject.d1())) != null) {
                        arrayList = pg7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = ny6.r(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = on6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    y56 L = y56.L(this, bf2Var);
                    cba cbaVar = new cba(getParentActivity(), this.Ka);
                    L.p = new go1(cbaVar, (byte) 0);
                    L.b(2131232117, on6.M0(2131745938, null), new po1(this, cbaVar, A, (byte) 0), false);
                    bf2Var2 = bf2Var;
                    L.b(2131232091, on6.M0(2131745939, null), new wm7(this, L, messageObject, bf2Var, A, tL_messageEntityFormattedDate, cbaVar, (byte) 5), false);
                    L.b(2131232276, on6.M0(2131745937, null), new qo1(this, L, e, tL_messageEntityFormattedDate, arrayList2, cbaVar, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    cbaVar.e(L);
                    cbaVar.f(bf2Var2, characterStyle, spannableString, false);
                    showDialog(cbaVar);
                }
                if (bf2Var2 != null) {
                    bf2Var2.m3(-1);
                }
            } else if (characterStyle instanceof drc) {
                String url = ((drc) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    t6(bf2Var, characterStyle, url.substring(4));
                    if (z && bf2Var != null) {
                        bf2Var.m3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.J6;
                if (ug7Var != null) {
                    if (url.startsWith("/")) {
                        if (arc.h) {
                            ot1 ot1Var = this.d0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            ot1Var.N1(ug7Var, url, z, z4);
                            if (!z && this.d0.getFieldText() == null) {
                                H7(false);
                            }
                        }
                        if (z && bf2Var != null) {
                            bf2Var.m3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (ug7Var.j5()) {
                            webPage2 = ug7Var.k.media.webpage;
                            ug7Var4 = ug7Var;
                        } else {
                            ug7 ug7Var6 = ug7Var.C;
                            if (ug7Var6 != null && ug7Var6.j5()) {
                                ug7Var4 = ug7Var.C;
                                webPage2 = ug7Var4.k.media.webpage;
                            } else {
                                ug7Var4 = ug7Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            f14.D0(this, ug7Var4, this.mb, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, b8());
                            return;
                        }
                        if (!ug7.Q4(ug7Var4.k) && (ug7Var5 = ug7Var4.C) != null) {
                            if (ug7.B0(ug7Var5.k) == this.o6) {
                                c = 0;
                            }
                            ug7 ug7Var7 = (ug7) sparseArrayArr[c].get(ug7Var4.C.f1());
                            if (ug7Var7 == null) {
                                ug7Var4 = ug7Var4.C;
                            } else {
                                ug7Var4 = ug7Var7;
                            }
                        } else {
                            bf2Var3 = bf2Var;
                        }
                        ug7Var4.c0 = intValue / ((float) ug7Var4.M0());
                        Aa(bf2Var3, ug7Var4);
                        return;
                    }
                }
                if (ug7Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!ug7Var.N3() && (ug7Var3 = ug7Var.C) != null) {
                        if (ug7.B0(ug7Var3.k) == this.o6) {
                            c2 = 0;
                        }
                        ug7Var2 = (ug7) sparseArrayArr[c2].get(ug7Var.C.f1());
                    } else {
                        ug7Var2 = ug7Var;
                    }
                    if (ug7Var2 != null) {
                        float f = intValue2;
                        float M0 = f / ((float) ug7Var2.M0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(ug7Var2)) {
                            ug7Var2.b0 = M0;
                            mediaController.f0(ug7Var2, M0);
                            if (mediaController.G()) {
                                mediaController.Q(ug7Var2);
                            }
                        } else {
                            ug7Var2.c0 = f / ((float) ug7Var2.M0());
                            mediaController.Q(ug7Var2);
                        }
                        if (z && bf2Var != null) {
                            bf2Var.m3(-1);
                        }
                        if (!ug7.W4(ug7Var2.k)) {
                            showDialog(new z30(getParentActivity(), this.Ka));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c D = c.D(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    una unaVar = new una(this, bf2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        es1 da = da(bf2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (da != null) {
                            da.b = new ro1(zArr, (byte) 0);
                            da.d();
                        }
                        D.m0(new so1(this, zArr, da, userArr, unaVar, (byte) 0), substring);
                    } else {
                        unaVar.run();
                    }
                    if (bf2Var != null) {
                        bf2Var.m3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    es1 da2 = da(bf2Var, characterStyle);
                    TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
                    tL_payments_getBankCardData.number = substring2;
                    da2.b = new yn1(this, getConnectionsManager().sendRequest(tL_payments_getBankCardData, new hp0(this, da2, bf2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().x3, 1, true), (byte) 4);
                    da2.d();
                    bf2Var.m3(-1);
                } else {
                    sa(characterStyle, url, z, bf2Var, ug7Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    t6(bf2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    r6(bf2Var, ug7Var, characterStyle, url2);
                    if (bf2Var != null) {
                        bf2Var.m3(-1);
                    }
                } else {
                    ca(ug7Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        l21.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof frc;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || cm.G3(url2)) {
                        if (ug7Var != null) {
                            i2 = ug7Var.f1();
                        } else {
                            i2 = 0;
                        }
                        if (xa(url2, bf2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (ug7Var != null) {
                            TLRPC.MessageMedia messageMedia = ug7Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = ug7Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || l21.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    qh4.g.x(url2);
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.L1.O().k(ug7Var) == null) {
                                        createArticleViewer(false).L(ug7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (ug7Var != null) {
                            i = ug7Var.f1();
                        } else {
                            i = 0;
                        }
                        if (!xa(url2, bf2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (l21.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Sa(2, url2, characterStyle, bf2Var, z2);
                }
            }
        }
    }

    public final int s7() {
        return (int) (r7() * cm.M(71.0f));
    }

    public final void s8(boolean z, TLRPC.TL_error tL_error, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLObject tLObject2) {
        int i;
        boolean z5;
        this.Ab = false;
        boolean z6 = true;
        if (!z && (tL_error != null || !(tLObject instanceof TLRPC.Updates))) {
            if (z3) {
                this.Bb = false;
            }
            if (tL_error != null) {
                ek.c0(this.currentAccount, tL_error, this, tLObject2, new Object[0]);
            }
        } else {
            if (tLObject instanceof TLRPC.Updates) {
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                getMessagesController().k4(updates.users, false);
                getMessagesController().d4(updates.chats, false);
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
            if (M0 != null) {
                if (z2 && !z3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                M0.in_news = z5;
                if (z3) {
                    M0.left = true;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(M0);
                getMessagesStorage().q1(null, arrayList, true, true);
                this.e = M0;
            }
            if (z3) {
                getMessagesController().V(3, -j, false);
            }
            getNotificationCenter().k(v18.Q, Long.valueOf(j));
            getMessagesController().i5(null);
            getNotificationCenter().k(v18.r, new Object[0]);
            v18 notificationCenter = getNotificationCenter();
            int i2 = ep7.z5;
            notificationCenter.k(2, 8192);
            if (z4 && z2 && !z3 && c8() && !isFinishing()) {
                this.Cb = true;
                ko1 ko1Var = this.Gb;
                cm.r(ko1Var);
                cm.g3(ko1Var, 3000L);
            }
            if (!isFinishing()) {
                if (z4) {
                    i = 2131752490;
                } else if (z3) {
                    i = 2131752273;
                } else if (z2) {
                    i = 2131752274;
                } else {
                    i = 2131752492;
                }
                fc(i);
            }
        }
        if (this.H0 != null) {
            dc(false, true);
            if (!this.Cb && !this.Fb) {
                z6 = false;
            }
            Vc(z6);
            this.Fb = false;
        }
    }

    public final void s9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.ug7 r11, defpackage.bf2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.s9(java.lang.String, android.text.style.CharacterStyle, ug7, bf2, int, int):void");
    }

    public final void sa(final CharacterStyle characterStyle, final String str, boolean z, final bf2 bf2Var, final ug7 ug7Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (bf2Var != null) {
                    bf2Var.m3(-1);
                }
                String substring = str.substring(1);
                es1 da = da(bf2Var, characterStyle);
                TLObject c2 = getMessagesController().c2(substring);
                so1 so1Var = new so1(this, da, bf2Var, substring, characterStyle);
                TL_account.checkUsername checkusername = new TL_account.checkUsername();
                checkusername.username = substring;
                da.b = new yn1(this, getConnectionsManager().sendRequest(checkusername, new hp0(this, c2, so1Var, substring, da, (byte) 4)), (byte) 7);
                da.d();
                return;
            } else if (characterStyle == null) {
                jz0 jz0Var = new jz0(1, (f6c) this.Ka, (Context) getParentActivity(), false);
                jz0Var.D();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    jz0Var.R = cm.h0(i2, false, false);
                    jz0Var.S = false;
                } else {
                    jz0Var.R = l21.d(str, true);
                    jz0Var.S = false;
                    jz0Var.T = true;
                }
                CharSequence[] charSequenceArr = (d8() || !(ug7Var == null || (message = ug7Var.k) == null || !message.noforwards)) ? new CharSequence[]{on6.M0(2131747423, null)} : new CharSequence[]{on6.M0(2131747423, null), on6.M0(2131751726, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        zw1.this.s9(str, characterStyle, ug7Var, bf2Var, i2, i3);
                    }
                };
                jz0Var.O = charSequenceArr;
                jz0Var.N = onClickListener;
                jz0Var.J0 = new n1(bf2Var, (byte) 12);
                showDialog(jz0Var);
                return;
            } else {
                if (bf2Var != null) {
                    bf2Var.m3(-1);
                }
                r6(bf2Var, ug7Var, characterStyle, str);
                return;
            }
        }
        ca(ug7Var, false, false);
        String c = l21.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!dg2.O(lowerCase, this.e) && !muc.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().I3(lowerCase, this, 0, da(bf2Var, characterStyle));
                    return;
                } else {
                    Sa(0, str, characterStyle, bf2Var, false);
                    return;
                }
            }
            ss1 ss1Var = this.s1;
            if (ss1Var != null) {
                ss1Var.e(false, false);
            } else {
                Xb();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Sa(0, str, characterStyle, bf2Var, false);
        } else {
            int i3 = this.j4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new yp5(str, this.resourceProvider));
                    return;
                } else {
                    wa(str, false);
                    return;
                }
            }
            this.t9.u(str);
            if (this.j4 != 7) {
                finishFragment();
            }
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        ko1 ko1Var = this.Wa;
        if (ko1Var != null) {
            cm.r(ko1Var);
        }
        ot1 ot1Var = this.d0;
        if (ot1Var != null && this.p1 != null && ot1Var.getAdjustPanLayoutHelper() != null && !this.d0.getAdjustPanLayoutHelper().f) {
            this.Va = this.p1.getKeyboardHeight();
        } else {
            this.Va = -1;
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.r8;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final void sb() {
        int i;
        int i2;
        xs1 xs1Var = this.D0;
        if (xs1Var != null && this.F0 != null) {
            for (int childCount = xs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.D0.getChildAt(childCount);
                this.D0.getClass();
                i2 = RecyclerView.U(childAt);
                if (i2 >= 0 && bie.d(childAt)) {
                    i = n7(childAt);
                    break;
                }
            }
        }
        i = 0;
        i2 = -1;
        if (i2 >= 0) {
            this.F0.g1(i2, i);
        }
    }

    public final void sc(boolean z) {
        boolean z2;
        e22 e22Var = this.B1;
        if (e22Var != null) {
            if (z && !dg2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            e22Var.e(2, z2, true);
            if (!z) {
                this.X7 = 0;
            }
        }
    }

    public final void sd(boolean z) {
        String M0;
        if (this.j4 != 3 && !muc.w(this.f)) {
            ss1 ss1Var = this.s1;
            if (ss1Var != null && this.v4 != 0) {
                if (this.A4) {
                    Jd();
                } else {
                    boolean z2 = this.y4;
                    ug7 ug7Var = this.p4;
                    if (z2) {
                        if (ug7Var != null && ug7Var.B2()) {
                            this.s1.setTitle(on6.G(this.p4.N1(), "Comments", new Object[0]));
                        } else {
                            this.s1.setTitle(on6.M0(2131751955, null));
                        }
                    } else if (ug7Var != null) {
                        ss1Var.setTitle(on6.G(ug7Var.N1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.t4 != null) {
                if (this.p4.N1() == 0) {
                    if (this.y4) {
                        M0 = on6.M0(2131747836, null);
                    } else {
                        M0 = on6.M0(2131747778, null);
                    }
                } else {
                    M0 = on6.M0(2131751334, null);
                }
                ug7 ug7Var2 = this.t4;
                ug7Var2.k.message = M0;
                ug7Var2.v = M0;
                if (z) {
                    this.G0.M(ug7Var2, true, false);
                }
            }
        }
    }

    @Override
    public final void setInMenuMode(boolean z) {
        int i;
        super.setInMenuMode(z);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            s6 w = aVar.w();
            if (this.inMenuMode) {
                i = 8;
            } else {
                i = 0;
            }
            w.setVisibility(i);
        }
    }

    @Override
    public final void setInPreviewMode(boolean z) {
        boolean z2;
        boolean z3;
        xs1 xs1Var;
        TLRPC.Message message;
        long j;
        af0 af0Var;
        float f;
        float f2;
        ot1 ot1Var;
        int i;
        float f3;
        super.setInPreviewMode(z);
        int i2 = 8;
        boolean z4 = true;
        if (this.f != null && this.t0 != null) {
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.f.id);
            if (Y1 != null && Y1.phone_calls_available) {
                this.ra = !this.inPreviewMode;
                this.t0.e(0);
            } else {
                this.ra = false;
                this.t0.e(8);
            }
        }
        ss1 ss1Var = this.s1;
        float f4 = 0.0f;
        if (ss1Var != null) {
            ss1Var.setOccupyStatusBar(!z);
            ss1 ss1Var2 = this.s1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            ss1Var2.setLayoutParams(zdf.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        ot1 ot1Var2 = this.d0;
        if (ot1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            ot1Var2.setVisibility(i);
        }
        gxb gxbVar = this.v1;
        if (gxbVar != null) {
            if (this.u5 && !z && ((ot1Var = this.d0) == null || !ot1Var.r4)) {
                i2 = 0;
            }
            gxbVar.setVisibility(i2);
        }
        gt1 gt1Var = this.a2;
        if (gt1Var != null) {
            ViewPropertyAnimator animate = gt1Var.animate();
            if (!this.d0.r4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(i83.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                af0Var = new af0(false);
            } else {
                af0Var = null;
            }
            aVar.setBackButtonDrawable(af0Var);
            t7 t7Var = this.m0;
            if (t7Var != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                t7Var.setAlpha(f);
            }
            r6 r6Var = this.j0;
            if (r6Var != null) {
                if (!z) {
                    f4 = 1.0f;
                }
                r6Var.i = f4;
                t7 t7Var2 = r6Var.m;
                if (t7Var2 != null) {
                    t7Var2.setAlpha(f4);
                }
            }
        }
        xs1 xs1Var2 = this.D0;
        if (xs1Var2 != null) {
            int childCount = xs1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                xs1Var = this.D0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = xs1Var.getChildAt(i3);
                ug7 a = bie.a(childAt);
                if (a != null && (message = a.k) != null && message.media_unread && message.mentioned) {
                    if (!ug7.W4(message) && !a.l4()) {
                        int i4 = this.G6 - 1;
                        this.G6 = i4;
                        if (i4 <= 0) {
                            this.G6 = 0;
                            this.H6 = true;
                            sc(false);
                        } else {
                            this.B1.c(2, i4, true);
                        }
                        ep7 messagesController = getMessagesController();
                        int f1 = a.f1();
                        if (dg2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.v3(j, f1, this.o6);
                        a.k.media_unread = false;
                    }
                    if (childAt instanceof bf2) {
                        bf2 bf2Var = (bf2) childAt;
                        bf2Var.setHighlighted(false);
                        bf2Var.v3();
                    }
                }
                i3++;
            }
            xs1Var.setItemAnimator(null);
        }
        Vc(false);
        Ad();
        it1 it1Var = this.p2;
        if (it1Var != null) {
            if (!z && !this.vb) {
                z3 = true;
            } else {
                z3 = false;
            }
            it1Var.setEnabled(z3);
        }
        it1 it1Var2 = this.r2;
        if (it1Var2 != null) {
            if (!z && !this.vb) {
                z2 = true;
            } else {
                z2 = false;
            }
            it1Var2.setEnabled(z2);
        }
        lu1 lu1Var = this.P2;
        if (lu1Var != null) {
            lu1Var.setEnabled(!isInPreviewMode());
        }
        nv1 nv1Var = this.p1;
        if (nv1Var != null) {
            if (this.inBubbleMode || this.vb || this.inPreviewMode) {
                z4 = false;
            }
            nv1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final boolean t(final defpackage.bp3 r24, final java.util.ArrayList r25, final java.lang.CharSequence r26, boolean r27, final boolean r28, final int r29, final int r30, defpackage.lic r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.t(bp3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, lic):boolean");
    }

    public final void t5(ug7 ug7Var) {
        if (ug7Var.D == 4 && !this.L8) {
            boolean z = hwa.a;
            if (!ep7.e1().contains("mapPreviewType")) {
                this.L8 = true;
                ek.p0(getParentActivity(), this.currentAccount, new ko1(this, (byte) 10), true, this.Ka);
            }
        }
    }

    public final void t6(bf2 bf2Var, CharacterStyle characterStyle, String str) {
        es1 da = da(bf2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().o0.get(om8.i(str, false));
        ew0 ew0Var = new ew0(this, bf2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                ew0Var.a(X1);
                return;
            } else {
                getMessagesStorage().a.b(new lx0(this, tL_contact, ew0Var, (byte) 24));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = om8.i(str, false);
        da.b = new yn1(this, getConnectionsManager().sendRequest(tL_contacts_resolvePhone, new ep0(this, da, ew0Var, (byte) 15)), (byte) 2);
        da.d();
    }

    public final t7 t7() {
        t7 t7Var = this.p0;
        if (t7Var != null && t7Var.getVisibility() == 0 && this.p0.getWidth() != 0 && this.actionBar != null && (this.p0.getParent() instanceof View)) {
            return this.p0;
        }
        return null;
    }

    public final void t8(int i, int i2, int i3, int i4) {
        char c;
        long j;
        int i5 = (i - i2) - i3;
        ArrayList arrayList = this.C6;
        if (i5 <= i4 && !this.b7) {
            boolean[] zArr = this.X6;
            boolean z = zArr[0];
            int[] iArr = this.T6;
            int[] iArr2 = this.W6;
            boolean[] zArr2 = this.Y6;
            if (!z) {
                this.b7 = true;
                arrayList.add(Integer.valueOf(this.q6));
                if (this.M6.size() != 0) {
                    ep7 messagesController = getMessagesController();
                    long j2 = this.o6;
                    j = 0;
                    long j3 = this.g7;
                    int i6 = iArr[0];
                    boolean z2 = !zArr2[0];
                    int i7 = iArr2[0];
                    int i8 = this.classGuid;
                    int i9 = this.j4;
                    long j4 = this.v4;
                    int i10 = this.F4;
                    int i11 = this.q6;
                    c = 0;
                    this.q6 = i11 + 1;
                    messagesController.g3(j2, j3, false, 50, i6, 0, z2, i7, i8, 0, i9, j4, i10, i11, this.A4);
                } else {
                    c = 0;
                    j = 0;
                    ep7 messagesController2 = getMessagesController();
                    long j5 = this.o6;
                    long j6 = this.g7;
                    boolean z3 = !zArr2[0];
                    int i12 = iArr2[0];
                    int i13 = this.classGuid;
                    int i14 = this.j4;
                    long j7 = this.v4;
                    int i15 = this.F4;
                    int i16 = this.q6;
                    this.q6 = i16 + 1;
                    messagesController2.g3(j5, j6, false, 50, 0, 0, z3, i12, i13, 0, i14, j7, i15, i16, this.A4);
                }
            } else {
                c = 0;
                j = 0;
                if (this.g7 != 0 && !zArr[1]) {
                    this.b7 = true;
                    arrayList.add(Integer.valueOf(this.q6));
                    ep7 messagesController3 = getMessagesController();
                    long j8 = this.g7;
                    int i17 = iArr[1];
                    boolean z4 = !zArr2[1];
                    int i18 = iArr2[1];
                    int i19 = this.classGuid;
                    int i20 = this.j4;
                    long j9 = this.v4;
                    int i21 = this.F4;
                    int i22 = this.q6;
                    this.q6 = i22 + 1;
                    messagesController3.g3(j8, 0L, false, 50, i17, 0, z4, i18, i19, 0, i20, j9, i21, i22, this.A4);
                }
            }
        } else {
            c = 0;
            j = 0;
        }
        if (i3 > 0 && !this.e8 && i2 <= 10) {
            int i23 = (this.g7 > j ? 1 : (this.g7 == j ? 0 : -1));
            int[] iArr3 = this.V6;
            int[] iArr4 = this.U6;
            boolean[] zArr3 = this.Z6;
            if (i23 != 0 && !zArr3[1]) {
                arrayList.add(Integer.valueOf(this.q6));
                ep7 messagesController4 = getMessagesController();
                long j10 = this.g7;
                int i24 = iArr4[1];
                int i25 = iArr3[1];
                int i26 = this.classGuid;
                int i27 = this.j4;
                long j11 = this.v4;
                int i28 = this.F4;
                int i29 = this.q6;
                this.q6 = i29 + 1;
                messagesController4.g3(j10, 0L, false, 50, i24, 0, true, i25, i26, 1, i27, j11, i28, i29, this.A4);
                this.e8 = true;
            } else if (!zArr3[c]) {
                arrayList.add(Integer.valueOf(this.q6));
                ep7 messagesController5 = getMessagesController();
                long j12 = this.o6;
                long j13 = this.g7;
                int i30 = iArr4[c];
                int i31 = iArr3[c];
                int i32 = this.classGuid;
                int i33 = this.j4;
                long j14 = this.v4;
                int i34 = this.F4;
                int i35 = this.q6;
                this.q6 = i35 + 1;
                messagesController5.g3(j12, j13, false, 50, i30, 0, true, i31, i32, 1, i33, j14, i34, i35, this.A4);
                this.e8 = true;
            }
        }
    }

    public final void t9(long j, boolean z) {
        if (!this.Y4.isEmpty()) {
            SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
            edit.putInt("pin_" + this.o6, ((Integer) this.Y4.get(0)).intValue()).commit();
            this.Y4.clear();
            this.a5.clear();
            this.c5 = 0;
            this.g5 = 0;
            this.h5 = 0;
            od(0, true);
        }
        if (dg2.p0(this.e) && dg2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                sr7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new xp7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().j1(-this.e.id));
                getMessagesController().m4.s(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.o6, z);
            sr7 messagesStorage2 = getMessagesStorage();
            long j2 = this.o6;
            messagesStorage2.getClass();
            messagesStorage2.J(new vq7(messagesStorage2, j2, (byte) 0));
            khc khcVar = getMessagesController().m4;
            khcVar.getClass();
            cm.f3(new ts2((Object) khcVar, -this.o6, true, (byte) 6));
        }
        this.h6.put(j, 0);
        ekc ekcVar = this.j2;
        if (ekcVar != null) {
            ekcVar.setAllTopicsHidden(false);
        }
        if (j == this.v4) {
            Q5(false, null);
            this.G0.J(false);
        }
    }

    public final void ta(long j, final ug7 ug7Var, int i, final long j2, final int i2, final int i3, final ug7 ug7Var2) {
        int i4 = i;
        final TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage = new TLRPC.TL_messages_getDiscussionMessage();
        tL_messages_getDiscussionMessage.peer = ep7.l1(M0);
        tL_messages_getDiscussionMessage.msg_id = i4;
        if (g31.a) {
            pj4.b("getDiscussionMessage chat = " + M0.id + " msg_id = " + i4);
        }
        this.td = 0;
        this.ud = false;
        this.wd = null;
        this.xd = null;
        xs1 xs1Var = this.D0;
        if (xs1Var != null) {
            xs1Var.m1();
        }
        if (this.sd != -1) {
            getConnectionsManager().cancelRequest(this.sd, false);
        }
        if (this.rd != -1) {
            getConnectionsManager().cancelRequest(this.rd, false);
        }
        if (ug7Var2 != null) {
            i4 = ug7Var2.f1();
        }
        this.td = i4;
        this.ud = false;
        this.vd = System.currentTimeMillis();
        xs1 xs1Var2 = this.D0;
        if (xs1Var2 != null) {
            xs1Var2.m1();
        }
        final int i5 = this.pd + 1;
        this.pd = i5;
        this.rd = getConnectionsManager().sendRequest(tL_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final zw1 zw1Var = zw1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final ug7 ug7Var3 = ug7Var2;
                final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage2 = tL_messages_getDiscussionMessage;
                final TLRPC.Chat chat = M0;
                final ug7 ug7Var4 = ug7Var;
                cm.f3(new bl1(zw1Var, new Runnable(i6, i7, j3, tLObject, i8, ug7Var3, tL_messages_getDiscussionMessage2, chat, ug7Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final ug7 f;
                    public final TLRPC.TL_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final ug7 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = ug7Var3;
                        this.h = tL_messages_getDiscussionMessage2;
                        this.n = chat;
                        this.r = ug7Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final zw1 zw1Var2 = zw1.this;
                        if (this.b != zw1Var2.pd) {
                            return;
                        }
                        zw1Var2.rd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            zw1Var2.wd = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            zw1Var2.getMessagesController().k4(zw1Var2.wd.users, false);
                            zw1Var2.getMessagesController().d4(zw1Var2.wd.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = zw1Var2.wd;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i10 = 0; i10 < zw1Var2.wd.messages.size(); i10++) {
                                TLRPC.Message message = zw1Var2.wd.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final ug7 ug7Var5 = this.f;
                        final TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage3 = this.h;
                        final TLRPC.Chat chat2 = this.n;
                        final ug7 ug7Var6 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            TLRPC.TL_messages_getReplies tL_messages_getReplies = new TLRPC.TL_messages_getReplies();
                            tL_messages_getReplies.peer = zw1Var2.getMessagesController().m1(message2.peer_id);
                            tL_messages_getReplies.msg_id = message2.id;
                            tL_messages_getReplies.offset_date = 0;
                            tL_messages_getReplies.limit = 30;
                            if (i12 > 0) {
                                tL_messages_getReplies.offset_id = i12;
                                tL_messages_getReplies.add_offset = -15;
                            } else {
                                if (i11 == 0) {
                                    i9 = 1;
                                } else {
                                    i9 = i11;
                                }
                                tL_messages_getReplies.offset_id = i9;
                                tL_messages_getReplies.add_offset = -20;
                            }
                            final int i13 = zw1Var2.qd + 1;
                            zw1Var2.qd = i13;
                            zw1Var2.sd = zw1Var2.getConnectionsManager().sendRequest(tL_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    cm.f3(new wq1(zw1.this, i13, tLObject3, tL_error2, i11, ug7Var5, tL_messages_getDiscussionMessage3, chat2, i12, ug7Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        zw1Var2.Ta(zw1Var2.wd, zw1Var2.xd, i11, ug7Var5, tL_messages_getDiscussionMessage3, chat2, i12, ug7Var6);
                    }
                }, (byte) 10));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.rd, this.classGuid);
    }

    public final boolean tb() {
        ot1 ot1Var = this.d0;
        if (ot1Var != null && ot1Var.Z0() && !this.d0.g1 && !MediaController.x().J()) {
            this.r5 = true;
            ot1 ot1Var2 = this.d0;
            this.s5 = ot1Var2.S;
            this.t5 = ot1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void tc(boolean z) {
        int i;
        if (this.c4 != null) {
            fo0 fo0Var = this.Kd;
            if (fo0Var.f != z) {
                fo0Var.a(z, true);
                if (!z && this.j4 == 7) {
                    ug6 ug6Var = (ug6) this.d4.getLayoutManager();
                    Object E = this.e4.E((ug6Var.M0() + ug6Var.K0()) / 2);
                    Object E2 = this.e4.E(ug6Var.K0());
                    Object E3 = this.e4.E(ug6Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.G0.G();
                        int K0 = this.F0.K0();
                        int M0 = this.F0.M0();
                        int i2 = ((ug7) E).k.id;
                        int i3 = ((ug7) E2).k.id;
                        int i4 = ((ug7) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((ug7) G.get(i6)).k.id == i3) {
                                int i7 = this.G0.N + i6;
                                if (K0 <= i7 && M0 >= i7) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    break;
                                }
                            }
                            if (((ug7) G.get(i6)).k.id == i4) {
                                int i8 = this.G0.N + i6;
                                if (K0 <= i8 && M0 >= i8) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    break;
                                }
                            }
                            if (((ug7) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.F0.g1(this.G0.N + i5, (this.D0.getHeight() - b7((ug7) G.get(i5), true)) / 2);
                        }
                    }
                }
                ko koVar = this.n3;
                if (koVar != null) {
                    if (fo0Var.f) {
                        i = 2131745422;
                    } else {
                        i = 2131745421;
                    }
                    koVar.c(on6.M0(i, null), !on6.a0, true);
                }
                pr5 pr5Var = this.P1;
                if (pr5Var != null && pr5Var.c0) {
                    pr5Var.f(true);
                }
                xu1 xu1Var = this.T1;
                if (xu1Var != null && xu1Var.c0) {
                    xu1Var.f(true);
                }
                ot1 ot1Var = this.d0;
                if (ot1Var != null) {
                    ot1Var.O0();
                }
                wd();
            }
        }
    }

    public final void td(int i, ug7 ug7Var) {
        ug7 ug7Var2;
        SparseArray sparseArray = this.L6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (ug7Var == null) {
            ug7Var2 = new ug7(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            ug7Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ug7 ug7Var3 = (ug7) this.J6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (ug7Var3 != null) {
                if (ug7Var == null) {
                    ug7Var3.C = ug7Var2;
                } else {
                    ug7Var3.C = ug7Var;
                }
                iv1 iv1Var = this.G0;
                if (iv1Var != null) {
                    iv1Var.M(ug7Var3, true, false);
                }
            }
        }
        if (ug7Var == null) {
            sparseArray.remove(i);
        }
    }

    @Override
    public final void u(Bitmap bitmap) {
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            ot1Var.Y7 = bitmap;
            if (ot1Var.y7 && ot1Var.z7) {
                ot1Var.T2(1.0f, Math.max(0L, 90 - (AnimationUtils.currentAnimationTimeMillis() - ot1Var.K7)), 200L);
            }
        }
    }

    public final void u5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.u5(boolean):void");
    }

    public final void u6(defpackage.ch0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.u6(ch0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final int u7(int i) {
        SparseIntArray sparseIntArray = this.m5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Vd;
            Vd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void u8(jk jkVar, Runnable runnable) {
        if (!this.isFinished) {
            if (jk.n(afb.u(this.currentAccount, jkVar.a).m()).b < jkVar.b) {
                kk kkVar = jkVar.a;
                if (kkVar == kk.a) {
                    new ugb(getParentActivity(), getResourceProvider(), jkVar.a(), 13, lw4.h(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (kkVar == kk.b) {
                    new b0c(getParentActivity(), getResourceProvider(), jkVar, null).show();
                    return;
                } else {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void u9(TLRPC.TL_inlineBotWebView tL_inlineBotWebView) {
        long j;
        TLRPC.User user = this.a2.getAdapter().A0;
        int i = this.currentAccount;
        TLRPC.User user2 = this.f;
        if (user2 != null) {
            j = user2.id;
        } else {
            j = this.e.id;
        }
        tkd b = tkd.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, p7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null && launchActivity.O() != null && LaunchActivity.L1.O().l(b) != null) {
            return;
        }
        String E1 = ep7.s1(this.currentAccount).E1(user.restriction_reason);
        if (!TextUtils.isEmpty(E1)) {
            ep7.s1(this.currentAccount);
            ep7.g5(E1, this);
            return;
        }
        ty0 ty0Var = new ty0(getParentActivity(), getResourceProvider());
        ty0Var.B(false);
        ty0Var.F0 = true;
        ty0Var.p0 = getParentActivity();
        ty0Var.x(this, b);
        ty0Var.show();
    }

    public final void ua(boolean z) {
        CharSequence M0;
        if (!d8() && !D7()) {
            int i = 0;
            boolean z2 = false;
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.r6;
                    if (i3 >= sparseArrayArr[i2].size()) {
                        break;
                    }
                    ug7 ug7Var = (ug7) sparseArrayArr[i2].valueAt(i3);
                    if (ug7Var.H4()) {
                        i = 3;
                    } else if (ug7Var.X3()) {
                        if (ug7Var.d4()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (ug7Var.E3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            gh2 gh2Var = this.Ea;
            if (gh2Var != null && gh2Var.d()) {
                this.Ea.setHiddenByScroll(true);
            }
            Bundle k = nk4.k(3, "onlySelect", "dialogsType", true);
            k.putInt("messagesCount", this.x6);
            k.putInt("hasPoll", i);
            k.putBoolean("hasInvoice", z2);
            k.putBoolean("canSelectTopics", true);
            bp3 bp3Var = new bp3(k);
            bp3Var.H2 = this;
            presentFragment(bp3Var);
            return;
        }
        if (d8()) {
            if (a() > 0) {
                M0 = on6.M0(2131750488, null);
            } else if (dg2.T(this.e) && !this.e.megagroup) {
                M0 = on6.M0(2131750490, null);
            } else {
                M0 = on6.M0(2131750489, null);
            }
        } else {
            M0 = on6.M0(2131750491, null);
        }
        if (z) {
            pr5 pr5Var = this.C2;
            if (pr5Var == null) {
                int indexOfChild = this.p1.indexOfChild(this.X);
                if (indexOfChild != -1) {
                    pr5Var = D4(310.0f, 1, indexOfChild + 1, false);
                    this.C2 = pr5Var;
                } else {
                    return;
                }
            }
            pr5Var.v(M0);
            this.C2.z(this.actionBar.getActionMode().i(11), true);
            return;
        }
        pr5 pr5Var2 = this.D2;
        if (pr5Var2 == null) {
            int indexOfChild2 = this.p1.indexOfChild(this.X);
            if (indexOfChild2 == -1) {
                return;
            }
            pr5Var2 = D4(310.0f, 3, indexOfChild2 + 1, false);
            this.D2 = pr5Var2;
        }
        pr5Var2.v(M0);
        this.D2.z(this.h1.getForwardButton(), true);
    }

    public final int ub(defpackage.ug7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.ub(ug7):int");
    }

    public final void uc(TLRPC.TL_game tL_game, ug7 ug7Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ka, getParentActivity());
            String M0 = on6.M0(2131689472, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            if (X1 != null) {
                str3 = gz2.m(0, X1.first_name, X1.last_name);
            }
            eeVar.X = on6.a0(null, null, 2131752993, str3);
            alertDialog$Builder.j(on6.M0(2131747437, null), new tq1(this, tL_game, ug7Var, str, j));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            showDialog(eeVar);
            return;
        }
        String p = muc.p(X1);
        if (!cm.R1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (X1 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new wkd(str, str2, tL_game.title, tL_game.short_name, ug7Var));
                    return;
                }
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        String str6 = tL_game.short_name;
        if (X1 != null && p != null) {
            str3 = p;
        }
        wkd.h0(str, ug7Var, parentActivity, str6, str3);
    }

    public final void ud(boolean z) {
        ot1 ot1Var = this.d0;
        if (ot1Var != null) {
            ot1Var.H2(z);
        }
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    public final void v5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.v5():void");
    }

    public final void v6(int r40, java.lang.Object... r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.v6(int, java.lang.Object[]):void");
    }

    public final int v7(int i) {
        SparseIntArray sparseIntArray = this.l5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Vd;
            Vd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void v8(TLRPC.Document document) {
        this.O4.put(document, 0);
        noa.B(this.currentAccount).t0(document, null, this.o6, null, null, null, this.G5, null, true, 0, 0, false, null, d7(), 0L, p7(), this.B5);
    }

    public final void v9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, final int i, ug7 ug7Var, int i2, int i3, ug7 ug7Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.ud = true;
            this.D0.m1();
            Bundle bundle = new Bundle();
            final long B0 = ug7.B0(((ug7) arrayList.get(0)).k);
            bundle.putLong("chat_id", -B0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            zw1 zw1Var = new zw1(bundle);
            zw1Var.Vb(arrayList, chat, tL_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                zw1Var.h8 = i;
            }
            if (ug7Var != null && (messageReplies = ug7Var.k.replies) != null && (messageReplies2 = zw1Var.p4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (ug7Var != null && (tL_messageReactions = ug7Var.k.reactions) != null) {
                zw1Var.p4.k.reactions = tL_messageReactions;
            }
            i17 i17Var = new i17(this, new boolean[]{false}, i2, zw1Var, (byte) 12);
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
                final int classGuid = zw1Var.getClassGuid();
                v18.f(this.currentAccount).a(new ds1(this, classGuid, i17Var, zw1Var), v18.C);
                final int i7 = i4;
                Utilities.d.b(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        zw1 zw1Var2 = zw1.this;
                        ep7 messagesController = zw1Var2.getMessagesController();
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
                        messagesController.V3(messages_messages2, size2, B0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((ug7) y40.g(1, arrayList)).f1(), 1, false, 0, true, zw1Var2.A4, null);
                    }
                });
                return;
            }
            i17Var.run();
            return;
        }
        this.td = 0;
        this.ud = false;
        this.D0.m1();
        if (ug7Var2 != null) {
            za(ug7Var2);
        } else if (getParentActivity() != null) {
            d51.b0(this).t(on6.M0(2131752294, null), this.Ka).j();
        }
    }

    public final void va(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        ug7 ug7Var;
        yg7 yg7Var = this.A5;
        if (yg7Var != null && this.lb == null) {
            TLRPC.Peer peer = null;
            if (yg7Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.b6;
                CharSequence fieldText = this.d0.getFieldText();
                ug7 ug7Var2 = this.I5;
                if (ug7Var2 == this.p4) {
                    ug7Var = null;
                } else {
                    ug7Var = ug7Var2;
                }
                yg7Var.e(i2, webPage, fieldText, ug7Var, this.G5, this.K5);
            }
            if (!this.A5.c()) {
                this.fc = this.d0.r3;
                Context context = this.p1.getContext();
                jn0 jn0Var = this.W8;
                yg7 yg7Var2 = this.A5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                xw1 xw1Var = this.Ka;
                ow1 ow1Var = this.G5;
                if (ow1Var != null && ow1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                ju1 ju1Var = new ju1(this, context, this, jn0Var, yg7Var2, user, chat, i3, xw1Var, i, z);
                this.lb = ju1Var;
                this.A5.x = ju1Var;
                TLRPC.ChatFull chatFull = this.v8;
                if (chatFull != null) {
                    peer = chatFull.default_send_as;
                }
                if (peer == null && (tL_channels_sendAsPeers = this.Na) != null && !tL_channels_sendAsPeers.peers.isEmpty()) {
                    peer = this.Na.peers.get(0).peer;
                }
                this.lb.setSendAsPeer(peer);
                v5();
                this.p1.addView(this.lb);
                if (this.fc) {
                    ot1 ot1Var = this.d0;
                    ot1Var.X0 = true;
                    s02 s02Var = ot1Var.Y0;
                    if (s02Var != null) {
                        s02Var.s(true);
                    }
                    this.d0.j2();
                    this.V3 = true;
                }
                cm.j3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void vb() {
        wb(false, null);
    }

    public final void vc(boolean z) {
        d00 d00Var = this.Hc;
        if (z) {
            if (d00Var == null) {
                d00 d00Var2 = new d00(this, (byte) 3);
                this.Hc = d00Var2;
                cm.g3(d00Var2, 100L);
                return;
            }
            return;
        }
        if (d00Var != null) {
            cm.r(d00Var);
        }
        this.Hc = null;
        this.Gc = false;
        nd(true);
    }

    public final void vd(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        e22 e22Var = this.B1;
        boolean z3 = false;
        if (e22Var != null) {
            int i5 = 2;
            if (this.wb) {
                i4 = 2;
            } else {
                i4 = 1;
            }
            if ((i4 & i) != 0) {
                z = true;
            } else {
                z = false;
            }
            e22Var.b(6).c = z;
            p97 p97Var = e22Var.e[6];
            if (p97Var != null) {
                ((dx1) p97Var.b).b(z, true);
            }
            e22 e22Var2 = this.B1;
            if (this.wb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            e22Var2.b(5).c = z2;
            p97 p97Var2 = e22Var2.e[5];
            if (p97Var2 != null) {
                ((dx1) p97Var2.b).b(z2, true);
            }
        }
        this.O3 = i3;
        this.P3 = i2;
        wd();
        ko koVar = this.n3;
        if (koVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            koVar.setClickable(z3);
            ViewPropertyAnimator animate = this.n3.animate();
            if (i3 > 0) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            animate.alpha(f).start();
        }
    }

    public final boolean w5(View view) {
        CharSequence slowModeTimer = this.d0.getSlowModeTimer();
        if (slowModeTimer != null) {
            Bc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void w6(int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.w6(int, java.lang.Object[]):void");
    }

    public final float w7(float f) {
        zw1 zw1Var = this.Ja;
        if (zw1Var != null) {
            this = zw1Var;
        }
        f22 f22Var = this.e1;
        if (f22Var == null) {
            return 0.0f;
        }
        return f22Var.c(f);
    }

    public final void w8(TLRPC.Document document) {
        this.O4.put(document, 0);
        noa.B(this.currentAccount).t0(document, null, this.o6, null, null, null, this.G5, null, true, 0, 0, false, null, d7(), 0L, p7(), this.B5);
    }

    public final void w9(long j, long j2) {
        vr0.b(this.currentAccount).i(j, j2, false);
        this.Sc = null;
    }

    public final void wa(String str, boolean z) {
        boolean z2;
        lt1 lt1Var;
        t7 t7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                j6();
                pr5 pr5Var = this.N1;
                if (pr5Var != null && pr5Var.c0) {
                    pr5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                pr5 pr5Var2 = this.O1;
                if (pr5Var2 != null && pr5Var2.c0) {
                    pr5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    cm.g3(new ln1(this, str, (byte) 3), 200L);
                    return;
                }
                this.M3 = str;
                this.L3 = str;
                boolean contains = str.contains("@");
                j5(true);
                if (!this.actionBar.r0) {
                    this.Ld.a(true, true);
                    t7 t7Var2 = this.m0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    r6 r6Var = this.j0;
                    if (r6Var != null) {
                        r6Var.e(8);
                    }
                    ou2 ou2Var = this.i0;
                    if (ou2Var != null) {
                        ou2Var.b(false);
                    }
                    if ((this.v4 == 0 || (i = this.j4) == 3 || i == 8) && (t7Var = this.n0) != null) {
                        t7Var.setVisibility(0);
                    }
                    t7 t7Var3 = this.s0;
                    if (t7Var3 != null && this.qa) {
                        t7Var3.setVisibility(8);
                    }
                    r6 r6Var2 = this.t0;
                    if (r6Var2 != null && this.ra) {
                        r6Var2.e(8);
                    }
                    t7 t7Var4 = this.o0;
                    if (t7Var4 != null) {
                        t7Var4.setVisibility(8);
                    }
                    t7 t7Var5 = this.p0;
                    if (t7Var5 != null) {
                        t7Var5.setVisibility(8);
                    }
                    this.u0 = true;
                    vd(0, 0, -1);
                    Vc(false);
                }
                zt1 zt1Var = this.G1;
                if (zt1Var != null && zt1Var.I > 0.5f) {
                    zt1Var.g(false);
                }
                ImageView imageView = this.l3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!dg2.V(this.e) || !dg2.t0(this.e) || this.M3 == null)) {
                    this.J1 = (byte) 0;
                } else {
                    this.J1 = (byte) 2;
                }
                this.n5 = false;
                int i2 = this.g4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    hq5.a(i3).b(3).a();
                } else {
                    hq5 a = hq5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                jt1 jt1Var = this.I1;
                if (jt1Var != null) {
                    jt1Var.h.clear();
                }
                t7 t7Var6 = this.n0;
                if (t7Var6 != null) {
                    this.od = true;
                    t7Var6.G(false);
                    this.od = false;
                }
                t7 t7Var7 = this.n0;
                if (t7Var7 != null) {
                    t7Var7.setSearchFieldCaption(null);
                    this.n0.P(str, false);
                    this.n0.setSearchFieldHint(on6.M0(2131745367, null));
                }
                getMediaDataController().a2(this.L3, this.o6, this.g7, this.classGuid, 0, this.v4, false, this.G3, this.H3, false, this.I3);
                od(0, true);
                this.v2.e(true, true);
                tc(true);
                lt1 lt1Var2 = this.H1;
                if (lt1Var2 != null) {
                    lt1Var2.b(!contains);
                    xd();
                }
                if ((contains || z) && this.M3 != null && (lt1Var = this.H1) != null) {
                    int currentPosition = lt1Var.a.getCurrentPosition();
                    byte b = this.J1;
                    if (currentPosition != b) {
                        this.H1.a.f(b, b);
                    }
                }
                hq5.a(this.currentAccount).c(this.M3);
                this.L1.f.O(true);
                View currentView = this.I1.getCurrentView();
                if (currentView instanceof ix1) {
                    ((ix1) currentView).a.zd(this.M3);
                }
            }
        }
    }

    public final void wb(boolean r12, defpackage.jp1 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.wb(boolean, jp1):void");
    }

    public final void wc(bf2 bf2Var, int i, int i2, int i3) {
        if (!this.F2.c0 || this.nc != bf2Var || this.oc != i3) {
            ug7 messageObject = bf2Var.getMessageObject();
            if (messageObject != null && (ug7.n1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) ug7.n1(messageObject);
                if (ug7.b5(tL_messageMediaPoll) && !ug7.Z4(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.F2.v(on6.M0(2131746765, null));
                        this.nc = bf2Var;
                        this.oc = i3;
                        this.F2.y(z7(bf2Var, i2), A7(bf2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.F2.v(on6.M0(2131746764, null));
                this.nc = bf2Var;
                this.oc = i3;
                this.F2.y(z7(bf2Var, i2), A7(bf2Var, i3), true);
            }
        }
    }

    public final void wd() {
        ko koVar = this.m3;
        if (koVar != null) {
            boolean z = !on6.a0;
            int i = this.O3;
            if (i < 0) {
                koVar.c("", z, true);
            } else if (i == 0) {
                koVar.c(on6.M0(2131747777, null), z, true);
            } else if (this.J3) {
                koVar.c(on6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.j4 != 7 && !this.Kd.f) {
                koVar.c(on6.a0(null, null, 2131747435, Integer.valueOf(this.P3 + 1), Integer.valueOf(this.O3)), z, true);
            } else {
                koVar.c(on6.G(i, "SearchMessagesResultCount", on6.E(i, ' ')), z, true);
            }
        }
    }

    public final boolean x5() {
        CharSequence slowModeTimer = this.d0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131744908, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(on6.a0("SlowModeHint", null, 2131744909, slowModeTimer));
        y40.v(null, 2131747437, alertDialog$Builder, null);
        return false;
    }

    public final void x6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.x6(int, java.lang.Object[]):void");
    }

    public final float x7(akc akcVar) {
        float f;
        ekc ekcVar = this.j2;
        if (ekcVar != null) {
            float M = cm.M(7.0f);
            float h = ekcVar.h(akcVar);
            if (akcVar == akc.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (cm.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void x8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            fhb.v1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void x9(ug7 ug7Var, Long l, Runnable runnable) {
        afb.v(this.currentAccount, false).k0(ug7Var, l.longValue(), runnable, false);
    }

    public final boolean xa(String str, bf2 bf2Var, CharacterStyle characterStyle, int i, int i2) {
        zw1 zw1Var;
        uo1 uo1Var;
        boolean z;
        zw1 zw1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic f;
        if (this.e == null || str == null || this.j4 != 0) {
            return false;
        }
        if (bf2Var != null && (characterStyle != null || i2 != 1)) {
            zw1Var = this;
            uo1Var = new uo1(zw1Var, i, i2, characterStyle, bf2Var);
        } else {
            zw1Var = this;
            uo1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (dg2.K(zw1Var.e, false) != null) {
                try {
                    if (Wd == null) {
                        Wd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        Xd = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = Wd.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (dg2.O(matcher.group(2), zw1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g = ww8.g(parse);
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
                                if (dg2.c0(zw1Var.e) && i3 != zw1Var.c()) {
                                    return false;
                                }
                                zw1Var.O7 = true;
                                if (zw1Var.j4 == 2) {
                                    zw1Var.t9.z(parseInt);
                                    zw1Var.finishFragment();
                                    return true;
                                }
                                int U = LaunchActivity.U(parse);
                                zw1Var.U7 = U;
                                if (U >= 0) {
                                    zw1Var.V7 = parseInt;
                                }
                                zw1Var.xb(parseInt, i, true, 0, false, 0, num, g, uo1Var);
                                return true;
                            }
                            zw1Var2 = zw1Var;
                        } catch (Exception e) {
                            e = e;
                            pj4.g(e, true);
                            return z;
                        }
                    } else {
                        zw1Var2 = zw1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = Xd.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (dg2.O(matcher2.group(2), zw1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        zw1Var2.C8 = queryParameter2;
                                        zw1Var2.g5(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (dg2.O(lowerCase, zw1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (zw1Var2.j4 == 2) {
                            zw1Var2.t9.z(intValue3);
                            zw1Var2.finishFragment();
                            return true;
                        }
                        zw1Var2.xb(intValue3, i, true, 0, false, 0, null, null, uo1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                zw1 zw1Var3 = zw1Var;
                try {
                    Pattern pattern = Yd;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        Yd = pattern;
                    }
                    Matcher matcher3 = pattern.matcher(str);
                    if (!matcher3.find(2) || !matcher3.find(3) || matcher3.group(4) != null) {
                        return false;
                    }
                    long parseLong = Long.parseLong(matcher3.group(2));
                    int parseInt2 = Integer.parseInt(matcher3.group(3));
                    if (parseLong != zw1Var3.e.id || parseInt2 == 0) {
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
                    byte[] g2 = ww8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (dg2.c0(zw1Var3.e) && (f = zw1Var3.getMessagesController().m4.f(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = zw1Var3.u4;
                        if (tL_forumTopic == null || tL_forumTopic.id != f.id) {
                            return false;
                        }
                        return true;
                    }
                    zw1Var3.O7 = true;
                    if (zw1Var3.j4 == 2) {
                        zw1Var3.t9.z(parseInt2);
                        zw1Var3.finishFragment();
                        return true;
                    }
                    zw1Var3.xb(parseInt2, i, true, 0, false, 0, num2, g2, uo1Var);
                    return true;
                } catch (Exception e4) {
                    pj4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.z(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.A(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.z(parse4.getQueryParameter("thread")).intValue();
            long j = zw1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                ta(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            zw1 zw1Var4 = zw1Var;
            zw1Var4.O7 = true;
            if (zw1Var4.j4 == 2) {
                zw1Var4.t9.z(intValue9);
                zw1Var4.finishFragment();
                return true;
            }
            zw1Var4.xb(intValue9, i, true, 0, false, 0, null, null, uo1Var);
            return true;
        }
    }

    public final void xb(int r28, int r29, boolean r30, int r31, boolean r32, int r33, java.lang.Integer r34, byte[] r35, java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.xb(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void xc(boolean z) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= ep7.s1(this.currentAccount).q4.t2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!ztc.h(this.currentAccount).p() && !ep7.s1(this.currentAccount).N3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = ep7.s1(i3).q4.z3.i;
                } else {
                    d = ep7.s1(i3).q4.A3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new wqc(cm.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    d51 b0 = d51.b0(this);
                    if (z) {
                        i = 2131743324;
                    } else {
                        i = 2131751307;
                    }
                    String M0 = on6.M0(i, null);
                    if (z) {
                        i2 = 2131743323;
                    } else {
                        i2 = 2131751306;
                    }
                    w41 I = b0.I(2131624221, M0, cm.J2(cm.Q2(on6.M0(i2, null), -1, 2, new nn1(this, z, (byte) 1), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void xd() {
        j6();
        String str = this.M3;
        if (str != null) {
            this.v2.e.setText(on6.a0(null, null, 2131749039, str));
            this.d4.setEmptyView(this.v2);
            return;
        }
        this.d4.setEmptyView(null);
        this.v2.setVisibility(8);
    }

    public final void y5(Runnable runnable, jk jkVar, boolean z) {
        if (jkVar != null && z) {
            lx0 lx0Var = new lx0(this, jkVar, runnable, (byte) 26);
            afb u = afb.u(this.currentAccount, jkVar.a);
            if (!u.e) {
                u.n(lx0Var, true, true);
                return;
            } else {
                lx0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void y6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.y6(int, java.lang.Object[]):void");
    }

    public final pg7 y7(ug7 ug7Var) {
        if (ug7Var.d1() != 0) {
            pg7 pg7Var = (pg7) this.S6.f(ug7Var.d1());
            if (pg7Var == null || (pg7Var.d.size() > 1 && pg7Var.d(ug7Var) != null)) {
                return pg7Var;
            }
            return null;
        }
        return null;
    }

    public final void y8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, kq1 kq1Var) {
        String str4;
        imc imcVar;
        if (this.y5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            jp1 jp1Var = new jp1(this, (byte) 17);
            String[] strArr = rmc.Q1;
            if (parentActivity == null) {
                imcVar = null;
            } else {
                imc imcVar2 = new imc(parentActivity, str, str4, inputPeer, i2, richMessage, jp1Var);
                imcVar2.J0(z);
                imcVar2.L1 = this;
                imcVar2.M1 = kq1Var;
                if (getParentActivity() != null) {
                    showDialog(imcVar2);
                }
                imcVar = imcVar2;
            }
            imcVar.q0 = false;
            S5(false);
            SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).c4;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                Hd(true);
            }
        }
    }

    public final void y9(TLRPC.TL_error tL_error, TLRPC.TL_messages_editMessage tL_messages_editMessage) {
        ek.c0(this.currentAccount, tL_error, this, tL_messages_editMessage, new Object[0]);
    }

    public final void ya(ug7 ug7Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = ug7Var.k.peer_id;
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
        bundle.putInt("message_id", ug7Var.M1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new zw1(bundle));
        }
    }

    public final void yb(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.yb(java.lang.CharSequence, boolean):void");
    }

    public final void yc(boolean z) {
        if (this.U != null) {
            if (!cm.R1() && !this.y4 && this.f == null) {
                Boolean bool = this.jc;
                if (bool == null) {
                    bool = Boolean.valueOf(fk6.e(360928));
                    this.jc = bool;
                }
                if (bool.booleanValue()) {
                    this.ic = z;
                    return;
                }
            }
            int i = 0;
            if (this.j6 && hwa.c()) {
                if (z == this.ic) {
                    return;
                }
                this.ic = z;
                FrameLayout frameLayout = this.U;
                if (z) {
                    if (frameLayout.getVisibility() != 0) {
                        this.U.setVisibility(0);
                        this.U.setAlpha(0.0f);
                        this.U.setScaleX(0.3f);
                        this.U.setScaleY(0.3f);
                    }
                    this.U.animate().setListener(null).cancel();
                    this.U.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    return;
                }
                frameLayout.animate().setListener(null).cancel();
                this.U.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new bs1(this, (byte) 3)).start();
                return;
            }
            this.ic = z;
            FrameLayout frameLayout2 = this.U;
            if (!z) {
                i = 4;
            }
            frameLayout2.setVisibility(i);
        }
    }

    public final void yd() {
        boolean z;
        if (this.B1 == null) {
            return;
        }
        if ((!getMediaDataController().c1.isEmpty() && this.K3 && !this.J3) || (this.j4 == 7 && this.g4 == 2 && !this.P6.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.B1.e(6, z, true);
        this.B1.e(5, z, true);
        if (z) {
            this.B1.e(1, false, true);
        } else {
            this.X7 = 0;
        }
        this.p1.invalidate();
    }

    @Override
    public final boolean z() {
        ot1 ot1Var = this.d0;
        if (ot1Var != null && ot1Var.Y0()) {
            return true;
        }
        return false;
    }

    @Override
    public final void z0(float f, int i) {
        if (i == 2 && f == 0.0f) {
            lw8 lw8Var = this.Rd;
            if (lw8Var != null) {
                this.p1.removeView(lw8Var);
                this.Rd = null;
            }
            ot1 ot1Var = this.d0;
            if (ot1Var != null) {
                ot1Var.q1();
            }
        }
    }

    public final void z5() {
        if (this.R3 != null) {
            return;
        }
        ku1 ku1Var = new ku1(this, getParentActivity(), this, this.Ka);
        this.R3 = ku1Var;
        this.p1.addView(ku1Var, 17, zdf.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void z6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw1.z6(int, java.lang.Object[]):void");
    }

    public final float z7(bf2 bf2Var, float f) {
        int[] iArr = this.lc;
        bf2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.p1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void z8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, kq1 kq1Var) {
        String str4;
        if (this.y5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            rmc.L0(getParentActivity(), this, inputPeer, iArr[0], this.y5.M2, str, str4, charSequence, z, kq1Var, new jp1(this, (byte) 16)).q0 = false;
            S5(false);
            SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).c4;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Hd(true);
            }
        }
    }

    public final void z9(TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages) {
        long j;
        v18 f = v18.f(this.currentAccount);
        ArrayList<Integer> arrayList = tL_messages_sendScheduledMessages.id;
        long e = getUserConfig().e();
        long j2 = this.o6;
        if (e == j2) {
            j = 0;
        } else {
            j = -j2;
        }
        Long valueOf = Long.valueOf(j);
        Boolean bool = Boolean.TRUE;
        f.k(v18.v, arrayList, valueOf, bool, bool);
    }

    public final void za(ug7 ug7Var) {
        if (muc.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = ug7Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                l(messageFwdHeader.saved_from_msg_id, ug7Var.f1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = ug7Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", ug7Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new zw1(bundle));
        }
    }

    public final void zb(TLRPC.Chat chat, TLRPC.User user) {
        String str;
        this.G3 = user;
        this.H3 = chat;
        if (this.n0 != null && this.a2 != null) {
            if (user == null) {
                if (chat != null) {
                    str = chat.title;
                } else {
                    return;
                }
            } else {
                str = user.first_name;
                if (TextUtils.isEmpty(str)) {
                    str = this.G3.last_name;
                }
            }
            if (str != null) {
                if (str.length() > 10) {
                    str = str.substring(0, 10);
                }
                this.F3 = false;
                String M0 = on6.M0(2131745370, null);
                SpannableString spannableString = new SpannableString(ny6.m(M0, " ", str));
                spannableString.setSpan(new bw4(j6c.v8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.n0.setSearchFieldCaption(spannableString);
                this.a2.getAdapter().U(null, 0, null, false, true);
                this.n0.setSearchFieldHint(null);
                this.n0.o();
                l47 mediaDataController = getMediaDataController();
                this.L3 = "";
                mediaDataController.a2("", this.o6, this.g7, this.classGuid, 0, this.v4, false, this.G3, this.H3, true, this.I3);
            }
        }
    }

    public final void zc() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = on6.M0(2131752632, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131752633, null);
        alertDialog$Builder.j(on6.M0(2131745927, null), new jn1(this, (byte) 4));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        showDialog(eeVar);
    }

    public final void zd(String str) {
        if (this.j4 == 7 && !TextUtils.equals(this.M3, str)) {
            j6();
            tc(true);
            this.M3 = str;
            this.L3 = str;
            j5(false);
            P5(true);
            this.i7 = 0L;
            this.F7 = false;
            hq5.a(this.currentAccount).b(this.g4).a();
            this.e4.f();
            this.d4.requestLayout();
            if (this.d4.getLayoutManager() != null) {
                this.d4.getLayoutManager().m0(0);
            }
            xd();
            this.v2.e(true, true);
            T6();
        }
    }

    @Override
    public final void Y() {
    }

    public void oa(boolean z) {
    }
}
