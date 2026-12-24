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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_checkUsername;
import org.telegram.tlgen.TLMethod_channels_editChannelNews;
import org.telegram.tlgen.TLMethod_channels_leaveChannel;
import org.telegram.tlgen.TLMethod_contacts_acceptContact;
import org.telegram.tlgen.TLMethod_contacts_resolvePhone;
import org.telegram.tlgen.TLMethod_messages_clickSponsoredMessage;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getAttachMenuBot;
import org.telegram.tlgen.TLMethod_messages_getDiscussionMessage;
import org.telegram.tlgen.TLMethod_messages_getHistory;
import org.telegram.tlgen.TLMethod_messages_getMessageEditData;
import org.telegram.tlgen.TLMethod_messages_getReplies;
import org.telegram.tlgen.TLMethod_messages_getUnreadMentions;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;
import org.telegram.tlgen.TLMethod_messages_reportNotSpam;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_messages_sendScheduledMessages;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.tlgen.TLMethod_messages_viewSponsoredMessage;
import org.telegram.tlgen.TLMethod_payments_getBankCardData;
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
public class yx1 extends e implements f38, aq3, aq6, w62, q22, au4, u36, hg4 {
    public static int Xd = 22;
    public static float Yd = 1.4f;
    public static int Zd = 10;
    public static Pattern ae;
    public static Pattern be;
    public static Pattern ce;
    public static final int[] de = {j38.x, j38.y, j38.z, j38.A, j38.b0, j38.E0, j38.v0, j38.Y0, j38.g1, j38.V1, j38.F, j38.s, j38.W, j38.G0, j38.H0, j38.I4, j38.m3, j38.y4, j38.K};
    public static boolean ee = false;
    public static final int[] fe = {1, 1, 1, 2, 2, 3, 4, 6};
    public static final int[] ge = {3, 4, 5, 7, 9};
    public static final Rect he = new Rect();
    public r7 A0;
    public r7 A1;
    public boolean A2;
    public ValueAnimator A3;
    public boolean A4;
    public ai7 A5;
    public int A6;
    public boolean A7;
    public v99 A8;
    public boolean A9;
    public boolean Aa;
    public k20 Ab;
    public int Ac;
    public TLRPC.TL_messages_discussionMessage Ad;
    public ClippingImageView B0;
    public yg2 B1;
    public ws5 B2;
    public float B3;
    public boolean B4;
    public ji7 B5;
    public int B6;
    public boolean B7;
    public final mv6 B8;
    public boolean B9;
    public yx1 Ba;
    public w51 Bb;
    public boolean Bc;
    public TLRPC.messages_Messages Bd;
    public t7c C0;
    public b32 C1;
    public boolean C2;
    public boolean C3;
    public boolean C4;
    public uk7 C5;
    public int C6;
    public byte C7;
    public String C8;
    public mw1 C9;
    public float Ca;
    public boolean Cb;
    public boolean Cc;
    public boolean Cd;
    public n4a D0;
    public boolean D1;
    public ws5 D2;
    public boolean D3;
    public boolean D4;
    public fi7 D5;
    public final ArrayList D6;
    public boolean D7;
    public long D8;
    public View D9;
    public AnimatorSet Da;
    public boolean Db;
    public boolean Dc;
    public px1 Dd;
    public vt1 E0;
    public int E1;
    public ws5 E2;
    public boolean E3;
    public int E4;
    public ai7 E5;
    public boolean E6;
    public boolean E7;
    public String E8;
    public boolean E9;
    public final fs1 Ea;
    public boolean Eb;
    public int Ec;
    public ix1 Ed;
    public xt1 F0;
    public int F1;
    public ws5 F2;
    public boolean F3;
    public int F4;
    public ai7 F5;
    public int F6;
    public int F7;
    public boolean F8;
    public boolean F9;
    public dj9 Fa;
    public String Fb;
    public int Fc;
    public afb Fd;
    public yt1 G0;
    public w51 G1;
    public ws5 G2;
    public boolean G3;
    public int G4;
    public fi7 G5;
    public int G6;
    public boolean G7;
    public boolean G8;
    public boolean G9;
    public ji2 Ga;
    public String Gb;
    public int Gc;
    public boolean Gd;
    public kt1 H;
    public gw1 H0;
    public wu1 H1;
    public ws5 H2;
    public TLRPC.User H3;
    public vo1 H4;
    public nx1 H5;
    public int H6;
    public boolean H7;
    public String H8;
    public float H9;
    public pga Ha;
    public boolean Hb;
    public CharacterStyle Hc;
    public boolean Hd;
    public kt1 I;
    public qu1 I0;
    public ju1 I1;
    public eg2 I2;
    public TLRPC.Chat I3;
    public final SparseArray I4;
    public boolean I5;
    public boolean I6;
    public boolean I7;
    public String I8;
    public float I9;
    public boolean Ia;
    public final xo1 Ib;
    public String Ic;
    public float Id;
    public final hq9 J;
    public boolean J0;
    public gu1 J1;
    public int J2;
    public pm9 J3;
    public final ArrayList J4;
    public fi7 J5;
    public final ArrayList J6;
    public int J7;
    public fi7 J8;
    public VelocityTracker J9;
    public cj2 Ja;
    public fi7 Jb;
    public l31 Jc;
    public float Jd;
    public final hq9 K;
    public vj6 K0;
    public byte K1;
    public int K2;
    public boolean K3;
    public int K4;
    public int K5;
    public final SparseArray[] K6;
    public int K7;
    public fi7 K8;
    public boolean K9;
    public wx1 Ka;
    public boolean Kb;
    public boolean Kc;
    public final fp0 Kd;
    public final qx3 L;
    public TextView L0;
    public boolean L1;
    public ws5 L2;
    public boolean L3;
    public boolean L4;
    public fi7 L5;
    public final SparseArray L6;
    public boolean L7;
    public int L8;
    public boolean L9;
    public yx1 La;
    public boolean Lb;
    public d10 Lc;
    public final fp0 Ld;
    public final int M;
    public a01 M0;
    public hr5 M1;
    public ws5 M2;
    public String M3;
    public boolean M4;
    public boolean M5;
    public final SparseArray M6;
    public xo1 M7;
    public boolean M8;
    public pv1 M9;
    public wx1 Ma;
    public int Mb;
    public boolean Mc;
    public final fp0 Md;
    public final lb5 N;
    public RadialProgressView N0;
    public ef N1;
    public ws5 N2;
    public String N3;
    public int N4;
    public boolean N5;
    public final HashMap N6;
    public String N7;
    public boolean N8;
    public boolean N9;
    public v22 Na;
    public int Nb;
    public boolean Nc;
    public final fp0 Nd;
    public final lb5 O;
    public int O0;
    public ws5 O1;
    public had O2;
    public int O3;
    public final ArrayList O4;
    public boolean O5;
    public final SparseArray O6;
    public boolean O7;
    public String O8;
    public float O9;
    public final pg2 Oa;
    public int Ob;
    public final RectF Oc;
    public final fp0 Od;
    public ko0 P;
    public int P0;
    public ws5 P1;
    public View P2;
    public int P3;
    public final HashMap P4;
    public boolean P5;
    public final mv6 P6;
    public boolean P7;
    public ou1 P8;
    public eu1 P9;
    public TLRPC.TL_channels_sendAsPeers Pa;
    public boolean Pb;
    public ef Pc;
    public final fp0 Pd;
    public ko0 Q;
    public int Q0;
    public ws5 Q1;
    public jv1 Q2;
    public int Q3;
    public fi7 Q4;
    public int Q5;
    public final ArrayList Q6;
    public int Q7;
    public eg2 Q8;
    public eg2 Q9;
    public TL_account.resolvedBusinessChatLinks Qa;
    public q11 Qb;
    public long Qc;
    public final fp0 Qd;
    public final mb5 R;
    public int R0;
    public ws5 R1;
    public eb1 R2;
    public UndoView R3;
    public int R4;
    public boolean R5;
    public final SparseArray R6;
    public int R7;
    public iz R8;
    public ps4 R9;
    public boolean Ra;
    public xi4 Rb;
    public final xo1 Rc;
    public final u8g Rd;
    public ko0 S;
    public int S0;
    public ws5 S1;
    public gv8 S2;
    public iv1 S3;
    public int S4;
    public TLRPC.PhotoSize S5;
    public final mv6 S6;
    public int S7;
    public p6a S8;
    public boolean S9;
    public boolean Sa;
    public qra Sb;
    public int Sc;
    public final Rect Sd;
    public ef T;
    public Drawable T0;
    public ws5 T1;
    public boolean T2;
    public w51 T3;
    public final ArrayList T4;
    public TLRPC.PhotoSize T5;
    public final mv6 T6;
    public int T7;
    public TextureView T8;
    public boolean T9;
    public float Ta;
    public boolean Tb;
    public boolean Tc;
    public final List Td;
    public boolean U;
    public Drawable U0;
    public vv1 U1;
    public final yg0[] U2;
    public boolean U3;
    public xo1 U4;
    public TLObject U5;
    public final int[] U6;
    public int U7;
    public boolean U8;
    public ValueAnimator U9;
    public final zu0 Ua;
    public int Ub;
    public Pattern Uc;
    public boolean Ud;
    public FrameLayout V;
    public Drawable V0;
    public float V1;
    public final xx1[] V2;
    public int V3;
    public boolean V4;
    public int V5;
    public final int[] V6;
    public int V7;
    private Path V8;
    public ValueAnimator V9;
    public final zu1 Va;
    public int Vb;
    public fi7 Vc;
    public yx8 Vd;
    public dd W;
    public boolean W0;
    public TL_stories.TL_premium_boostsStatus W1;
    public final p5b[] W2;
    public boolean W3;
    public boolean W4;
    public boolean W5;
    public final int[] W6;
    public int W7;
    public final xo1 W8;
    public boolean W9;
    public int Wa;
    public boolean Wb;
    public zo1 Wc;
    public final Rect Wd;
    public ou1 X;
    public int X0;
    public ak1 X1;
    public final mx1[] X2;
    public da4 X3;
    public boolean X4;
    public boolean X5;
    public final int[] X6;
    public int X7;
    public final gb5 X8;
    public float X9;
    public int Xa;
    public boolean Xb;
    public ArrayList Xc;
    public ee2 Y;
    public final Set Y0;
    public boolean Y1;
    public NumberTextView Y2;
    public boolean Y3;
    public byte Y4;
    public TLRPC.PhotoSize Y5;
    public final boolean[] Y6;
    public boolean Y7;
    public ko0 Y8;
    public float Y9;
    public hq1 Ya;
    public mv6 Yb;
    public final ab7 Yc;
    public View Z;
    public final Set Z0;
    public d10 Z1;
    public int Z2;
    public fi7 Z3;
    public ArrayList Z4;
    public TLRPC.PhotoSize Z5;
    public final boolean[] Z6;
    public int Z7;
    public Bitmap Z8;
    public int Z9;
    public boolean Za;
    public mv6 Zb;
    public final iy1 Zc;
    public int a;
    public FrameLayout a0;
    public AnimatorSet a1;
    public ImageView a2;
    public final AnimatorSet[] a3;
    public boolean a4;
    public int a5;
    public TLObject a6;
    public final boolean[] a7;
    public boolean a8;
    public BitmapShader a9;
    public int aa;
    public boolean ab;
    public boolean ac;
    public boolean ad;
    public boolean b;
    public FrameLayout b0;
    public boolean b1;
    public du1 b2;
    public boolean b3;
    public fi7 b4;
    public HashMap b5;
    public int b6;
    public boolean b7;
    public int b8;
    public Paint b9;
    public float ba;
    public long bb;
    public boolean bc;
    public boolean bd;
    public boolean c;
    public final zid c0;
    public ws5 c1;
    public f71 c2;
    public ImageView c3;
    public fi7 c4;
    public final SparseArray c5;
    public TLRPC.WebPage c6;
    public boolean c7;
    public boolean c8;
    public Matrix c9;
    public float ca;
    public int cb;
    public Paint cc;
    public boolean cd;
    public boolean d;
    public p22 d0;
    public ws5 d1;
    public m7 d2;
    public RadialProgressView d3;
    public me d4;
    public int d5;
    public ArrayList d6;
    public boolean d7;
    public boolean d8;
    public Paint d9;
    public boolean da;
    public int db;
    public long dc;
    public long dd;
    public TLRPC.Chat e;
    public lu1 e0;
    public ws5 e1;
    public TextView e2;
    public ImageView e3;
    public ew e4;
    public final int[] e5;
    public String e6;
    public boolean e7;
    public boolean e8;
    public final Paint e9;
    public boolean ea;
    public tu1 eb;
    public dv1 ec;
    public boolean ed;
    public TLRPC.User f;
    public mu1 f0;
    public c32 f1;
    public boolean f2;
    public AnimatorSet f3;
    public tq7 f4;
    public int f5;
    public f25 f6;
    public int f7;
    public int f8;
    public float f9;
    public int fa;
    public vu1 fb;
    public boolean fc;
    public boolean fd;
    public me g0;
    public boolean g1;
    public TextView g2;
    public FrameLayout g3;
    public y22 g4;
    public boolean g5;
    public TLRPC.ChatInvite g6;
    public int g7;
    public boolean g8;
    public boolean g9;
    public long ga;
    public boolean gb;
    public boolean gc;
    public boolean gd;
    public TLRPC.EncryptedChat h;
    public int h0;
    public pu1 h1;
    public TextView h2;
    public fs1 h3;
    public int h4;
    public int h5;
    public bs1 h6;
    public long h7;
    public fi7 h8;
    public View h9;
    public float ha;
    public float hb;
    public boolean hc;
    public boolean hd;
    public r7 i0;
    public zx1 i1;
    public xu1 i2;
    public TextView i3;
    public TL_account.TL_businessChatLink i4;
    public int i5;
    public final LongSparseIntArray i6;
    public boolean i7;
    public fi7 i8;
    public float i9;
    public float ia;
    public int ib;
    public ArrayList ic;
    public boolean id;
    public rv2 j0;
    public FrameLayout j1;
    public TextView j2;
    public TextView j3;
    public String j4;
    public boolean j5;
    public boolean j6;
    public long j7;
    public int j8;
    public float j9;
    public TLRPC.Document ja;
    public int jb;
    public ValueAnimator jc;
    public TextView jd;
    public r6 k0;
    public LinearLayout k1;
    public imc k2;
    public ou1 k3;
    public int k4;
    public boolean k5;
    public boolean k6;
    public final ArrayList k7;
    public boolean k8;
    public Integer k9;
    public boolean ka;
    public bb7 kb;
    public boolean kc;
    public boolean kd;
    public r7 l0;
    public de2 l1;
    public x61 l2;
    public ImageView l3;
    public int l4;
    public AnimatorSet l5;
    public long l6;
    public final Paint l7;
    public boolean l8;
    public int l9;
    public boolean la;
    public ValueAnimator lb;
    public Boolean lc;
    public boolean ld;
    public r7 m0;
    public fo1 m1;
    public vj6 m2;
    public ImageView m3;
    public boolean m4;
    public final SparseIntArray m5;
    public boolean m6;
    public final Paint m7;
    public long m8;
    public boolean m9;
    public long ma;
    public float mb;
    public boolean mc;
    public k00 md;
    public boolean n;
    public t7 n0;
    public xi9 n1;
    public ImageView n2;
    public kp n3;
    public String n4;
    public final SparseIntArray n5;
    public boolean n6;
    public final ColorMatrix n7;
    public String n8;
    public AnimatorSet n9;
    public int na;
    public hv1 nb;
    public final int[] nc;
    public int nd;
    public t7 o0;
    public s71 o1;
    public mr0 o2;
    public kp o3;
    public byte[] o4;
    public boolean o5;
    public boolean o6;
    public final eh7 o7;
    public Integer o8;
    public o8 o9;
    public int oa;
    public final qv1 ob;
    public eg2 oc;
    public TLRPC.DraftMessage od;
    public t7 p0;
    public c6d p1;
    public TextView p2;
    public kp p3;
    public String p4;
    public boolean p5;
    public long p6;
    public final fh7 p7;
    public byte[] p8;
    public boolean p9;
    public int pa;
    public final wv1 pb;
    public eg2 pc;
    public boolean pd;
    public t7 q0;
    public lw1 q1;
    public fu1 q2;
    public cu1 q3;
    public fi7 q4;
    public boolean q5;
    public Long q6;
    public long q7;
    public int q8;
    public int q9;
    public int qa;
    public ArrayList qb;
    public int qc;
    public ValueAnimator qd;
    public long r;
    public jlc r0;
    public gc2 r1;
    public FrameLayout r2;
    public bu1 r3;
    public fi7 r4;
    public boolean r5;
    public int r6;
    public int r7;
    public int r8;
    public int r9;
    public boolean ra;
    public final ms1 rb;
    public boolean rc;
    public zs1 rd;
    public final HashMap s;
    public r7 s0;
    public final ArrayList s1;
    public fu1 s2;
    public fo1 s3;
    public boolean s4;
    public boolean s5;
    public final SparseArray[] s6;
    public int s7;
    public d10 s8;
    public c8[] s9;
    public boolean sa;
    public final ts1 sb;
    public int sc;
    public boolean sd;
    public t7 t0;
    public qt1 t1;
    public FrameLayout t2;
    public short t3;
    public ArrayList t4;
    public boolean t5;
    public final SparseArray[] t6;
    public final Matrix t7;
    public String t8;
    public c8 t9;
    public boolean ta;
    public final jt1 tb;
    public HashMap tc;
    public int td;
    public r6 u0;
    public kp u1;
    public TextView u2;
    public s u3;
    public fi7 u4;
    public long u5;
    public final SparseArray[] u6;
    public LinearGradient u7;
    public fh2 u8;
    public final iu1 u9;
    public hh7 ua;
    public final jx1 ub;
    public xo1 uc;
    public int ud;
    public boolean v0;
    public tq1 v1;
    public pt4 v2;
    public View v3;
    public TLRPC.TL_forumTopic v4;
    public boolean v5;
    public boolean v6;
    public int v7;
    public boolean v8;
    public hw1 v9;
    public float va;
    public final xo1 vb;
    public byte vc;
    public int vd;
    public final f00 w;
    public RadialProgressView w0;
    public izb w1;
    public omb w2;
    public boolean w3;
    public long w4;
    public boolean w5;
    public int w6;
    public int w7;
    public boolean w8;
    public ru1 w9;
    public float wa;
    public final xo1 wb;
    public fd wc;
    public int wd;
    public kt1 x;
    public r7 x0;
    public r7 x1;
    public ws5 x2;
    public boolean x3;
    public int x4;
    public boolean x5;
    public int x6;
    public final Paint x7;
    public TLRPC.ChatFull x8;
    public int x9;
    public nh2 xa;
    public boolean xb;
    public rq2 xc;
    public int xd;
    public kt1 y;
    public r7 y0;
    public r7 y1;
    public ws5 y2;
    public boolean y3;
    public TLRPC.Chat y4;
    public fi7 y5;
    public int y6;
    public final Matrix y7;
    public TLRPC.UserFull y8;
    public int y9;
    public Animator ya;
    public boolean yb;
    public ef yc;
    public boolean yd;
    public r7 z0;
    public r7 z1;
    public ws5 z2;
    public AnimatorSet z3;
    public boolean z4;
    public fi7 z5;
    public int z6;
    public LinearGradient z7;
    public ea9 z8;
    public int z9;
    public boolean za;
    public long zb;
    public int zc;
    public long zd;

    public yx1(Bundle bundle) {
        super(bundle);
        ko0 ko0Var;
        this.a = 0;
        this.c = false;
        this.d = false;
        this.s = new HashMap();
        this.w = new f00(this, new xo1(this, (byte) 5), (byte) 1);
        hq9 hq9Var = new hq9(0, false);
        this.J = hq9Var;
        hq9 hq9Var2 = new hq9(0, false);
        this.K = hq9Var2;
        this.c0 = new zid();
        this.O0 = l8c.Bi;
        this.X0 = -1;
        this.Y0 = Collections.newSetFromMap(new WeakHashMap());
        this.Z0 = Collections.newSetFromMap(new WeakHashMap());
        this.s1 = new ArrayList();
        this.U2 = new yg0[2];
        this.V2 = new xx1[2];
        this.W2 = new p5b[2];
        this.X2 = new mx1[2];
        this.a3 = new AnimatorSet[2];
        this.b3 = false;
        this.t3 = (short) 500;
        this.i4 = null;
        this.l4 = -1;
        this.s4 = true;
        this.I4 = new SparseArray();
        this.J4 = new ArrayList();
        this.O4 = new ArrayList();
        this.P4 = new HashMap();
        this.R4 = -1;
        this.S4 = 0;
        this.T4 = new ArrayList(10);
        this.Z4 = new ArrayList();
        this.b5 = new HashMap();
        this.c5 = new SparseArray();
        this.e5 = new int[1];
        this.m5 = new SparseIntArray();
        this.n5 = new SparseIntArray();
        this.v5 = true;
        this.x5 = true;
        this.M5 = true;
        this.P5 = true;
        this.i6 = new LongSparseIntArray();
        this.r6 = 1;
        this.s6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.t6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.u6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.D6 = new ArrayList();
        this.E6 = true;
        this.G6 = Integer.MIN_VALUE;
        this.J6 = new ArrayList();
        this.K6 = new SparseArray[]{new SparseArray(), new SparseArray()};
        this.L6 = new SparseArray();
        this.M6 = new SparseArray();
        this.N6 = new HashMap();
        this.O6 = new SparseArray();
        this.P6 = new mv6();
        this.Q6 = new ArrayList();
        this.R6 = new SparseArray();
        this.S6 = new mv6();
        this.T6 = new mv6();
        this.U6 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.V6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.W6 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        this.X6 = new int[2];
        this.Y6 = new boolean[2];
        this.Z6 = new boolean[2];
        this.a7 = new boolean[]{true, true};
        this.c7 = true;
        this.d7 = true;
        this.g7 = 0;
        this.k7 = new ArrayList();
        this.l7 = new Paint(1);
        this.m7 = new Paint(1);
        this.n7 = new ColorMatrix();
        this.o7 = new eh7();
        this.p7 = new fh7(0, false, false, new af(this, (byte) 2));
        this.t7 = new Matrix();
        Paint paint = new Paint(1);
        this.x7 = paint;
        this.y7 = new Matrix();
        this.J7 = -1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(1.0f));
        this.V7 = Integer.MAX_VALUE;
        this.W7 = -1;
        this.e8 = true;
        this.j8 = Integer.MAX_VALUE;
        this.q8 = -1;
        this.r8 = -10000;
        this.B8 = new mv6();
        this.W8 = new xo1(this, (byte) 6);
        gb5 gb5Var = new gb5();
        this.X8 = gb5Var;
        this.Y8 = new ko0(gb5Var, gb5Var, gb5Var);
        this.e9 = new Paint(1);
        this.f9 = 0.0f;
        this.i9 = 1.0f;
        this.j9 = 0.0f;
        this.p9 = true;
        this.u9 = new iu1(this);
        this.S9 = true;
        this.Ea = new fs1(this, (byte) 1);
        this.Oa = new pg2(this);
        this.Ua = new zu0(this, (byte) 2);
        this.Va = new zu1(this);
        this.Xa = -1;
        this.ob = new qv1(this);
        this.pb = new wv1(this);
        this.rb = new ms1(this);
        this.sb = new ts1(this);
        this.tb = new jt1(this);
        this.ub = new jx1(this);
        this.vb = new xo1(this, (byte) 13);
        this.wb = new xo1(this, (byte) 17);
        this.Ib = new xo1(this, (byte) 18);
        this.Nb = Integer.MIN_VALUE;
        this.nc = new int[2];
        this.Oc = new RectF();
        this.Rc = new xo1(this, (byte) 19);
        this.Yc = new ab7((byte) 9);
        this.Zc = new Object();
        this.sd = false;
        m93 m93Var = m93.h;
        this.Kd = new fp0(0, this, m93Var, 320L, false);
        this.Ld = new fp0(1, this, m93.g, 420L, false);
        this.Md = new fp0(2, this, m93Var, 520L, false);
        this.Nd = new fp0(3, this, m93Var, 320L, false);
        this.Od = new fp0(4, this, m93Var, 320L, false);
        this.Pd = new fp0(5, this, m93Var, 320L, false);
        this.Qd = new fp0(6, this, m93Var, 320L, false);
        xo1 xo1Var = new xo1(this, (byte) 23);
        ?? obj = new Object();
        obj.b = new float[32];
        obj.a = 1;
        obj.d = new os9(obj, wp.a, 240L);
        obj.c = xo1Var;
        this.Rd = obj;
        Rect rect = new Rect();
        this.Sd = rect;
        this.Td = Collections.singletonList(rect);
        this.Wd = new Rect();
        ?? obj2 = new Object();
        this.R = obj2;
        if (Build.VERSION.SDK_INT >= 31 && yxa.f()) {
            qx3 qx3Var = new qx3(false);
            this.L = qx3Var;
            this.M = Math.max(0, cn.M(48.0f) - Math.min(cn.n, cn.m));
            lb5 lb5Var = new lb5(obj2);
            this.O = lb5Var;
            lb5Var.d = qx3Var;
            lb5Var.e = -3;
            lb5Var.f = obj2;
            ko0 ko0Var2 = new ko0(lb5Var, lb5Var, lb5Var);
            this.Q = ko0Var2;
            ko0Var2.k = true;
            if (ol6.e(262144)) {
                lb5 lb5Var2 = new lb5(obj2);
                this.N = lb5Var2;
                lb5Var2.d = qx3Var;
                lb5Var2.e = -2;
                lb5Var2.f = obj2;
                ko0Var = new ko0(lb5Var2, lb5Var2, lb5Var2);
                this.P = ko0Var;
                ko0Var.k = true;
            } else {
                this.N = null;
                ko0Var = this.Q;
                this.P = ko0Var;
            }
        } else {
            this.L = null;
            this.M = 0;
            this.N = null;
            this.O = null;
            ko0Var = new ko0(obj2, obj2, obj2);
            this.P = ko0Var;
            this.Q = new ko0(obj2, obj2, obj2);
        }
        ko0 ko0Var3 = new ko0(obj2, obj2, obj2);
        this.S = ko0Var3;
        ko0Var3.g = hq9Var;
        ko0Var.g = hq9Var;
        this.Q.g = hq9Var;
        this.Y8.g = new hq9(0, false);
        this.S.f = hq9Var2;
        this.P.f = hq9Var2;
        this.Q.f = hq9Var2;
        this.Y8.f = hq9Var2;
    }

    public static int E2(yx1 yx1Var) {
        return yx1Var.currentAccount;
    }

    public static void L6(Menu menu, TLRPC.EncryptedChat encryptedChat, boolean z, boolean z2, boolean z3, boolean z4) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        int i = 6;
        if (z) {
            menu.add(2131296498, 2131296504, 6, xo6.M0(2131746001, null));
            i = 7;
        }
        if (z4) {
            menu.add(2131296498, 2131296510, i, xo6.M0(2131744712, null));
            i++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, i, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131748726, null));
        spannableStringBuilder2.setSpan(new etc(cn.r1("fonts/ritalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        int i2 = i + 2;
        menu.add(2131296498, 2131296499, i + 1, spannableStringBuilder2);
        if (z3) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(xo6.M0(2131747981, null));
            spannableStringBuilder3.setSpan(new etc(Typeface.MONOSPACE), 0, spannableStringBuilder3.length(), 33);
            menu.add(2131296498, 2131296501, i2, spannableStringBuilder3);
            i2 = i + 3;
        }
        if (encryptedChat == null || cn.Z0(encryptedChat.layer) >= 101) {
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(xo6.M0(2131743883, null));
            ?? obj = new Object();
            obj.a |= 8;
            spannableStringBuilder4.setSpan(new d7c(obj, 0), 0, spannableStringBuilder4.length(), 33);
            int i3 = i2 + 1;
            menu.add(2131296498, 2131296511, i2, spannableStringBuilder4);
            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(xo6.M0(2131743335, null));
            ?? obj2 = new Object();
            obj2.a |= 16;
            spannableStringBuilder5.setSpan(new d7c(obj2, 0), 0, spannableStringBuilder5.length(), 33);
            i2 += 2;
            menu.add(2131296498, 2131296514, i3, spannableStringBuilder5);
        }
        if (z2) {
            menu.add(2131296498, 2131296500, i2, xo6.M0(2131751667, null));
            i2++;
        }
        if (z && encryptedChat == null) {
            menu.add(2131296498, 2131296495, i2, xo6.M0(2131750508, null));
            i2++;
        }
        menu.add(2131296498, 2131296505, i2, xo6.M0(2131745898, null));
    }

    public static Integer R6(ArrayList arrayList, int i, int[] iArr) {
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

    public static void Xb(float f, int i, View view) {
        fi7 fi7Var;
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            eg2Var.Bb = i;
            if (eg2Var.Ab != f) {
                eg2Var.Ab = f;
                if (!eg2Var.O5.isEmpty() || (eg2Var.p2() && (fi7Var = eg2Var.W5) != null && fi7Var.d6())) {
                    eg2Var.invalidate();
                }
            }
        } else if (view instanceof fo1) {
            ((fo1) view).f0(f, i);
        } else if (view instanceof hf2) {
            hf2 hf2Var = (hf2) view;
            if (hf2Var.e != f) {
                hf2Var.invalidate();
            }
            hf2Var.e = f;
            hf2Var.f = i;
        } else if (view instanceof pwc) {
            pwc pwcVar = (pwc) view;
            if (Math.abs(pwcVar.R - f) > 0.01f || i != pwcVar.S) {
                pwcVar.invalidate();
            }
            pwcVar.S = i;
            pwcVar.R = f;
        } else if (view instanceof nr0) {
            nr0 nr0Var = (nr0) view;
            nr0Var.d = i;
            nr0Var.e = f;
        }
    }

    public static boolean Y7(String str) {
        if (!str.startsWith("https://") && !str.startsWith("@") && !str.startsWith("#") && !str.startsWith("$") && !str.startsWith("video?")) {
            return false;
        }
        return true;
    }

    public static ArrayList b6(ArrayList arrayList, boolean z, CharSequence charSequence) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            dqa dqaVar = (dqa) arrayList.get(i);
            String str = dqaVar.c;
            if (str == null) {
                if (dqaVar.a != null) {
                    try {
                        File r0 = cn.r0("", z);
                        InputStream openInputStream = a.b.getContentResolver().openInputStream(dqaVar.a);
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
                        tk4.g(e, true);
                    }
                } else {
                    str = null;
                }
            }
            String str2 = str;
            if (str2 != null) {
                Pair P0 = cn.P0(str2);
                a27 a27Var = new a27(0, str2, ((Integer) P0.first).intValue(), dqaVar.o, 0, 0);
                a27Var.m(P0);
                if (i == arrayList.size() - 1 && charSequence != null) {
                    a27Var.a = charSequence;
                }
                arrayList2.add(a27Var);
            }
        }
        return arrayList2;
    }

    public static CharSequence d7(fi7 fi7Var, ai7 ai7Var, int[] iArr) {
        if (fi7Var != null) {
            String H1 = pq7.v1(fi7Var.K1).H1(fi7Var.k.restriction_reason);
            if (!TextUtils.isEmpty(H1)) {
                return H1;
            }
            if (fi7Var.f5() && !rnc.o(fi7Var)) {
                return fi7Var.q2();
            }
            CharSequence charSequence = fi7Var.z;
            if (charSequence != null) {
                return charSequence;
            }
            if (ai7Var != null) {
                ArrayList arrayList = ai7Var.d;
                int size = arrayList.size();
                CharSequence charSequence2 = null;
                for (int i = 0; i < size; i++) {
                    fi7 fi7Var2 = (fi7) arrayList.get(i);
                    CharSequence charSequence3 = fi7Var2.z;
                    if (charSequence3 != null) {
                        if (charSequence2 == null) {
                            if (iArr != null) {
                                iArr[0] = fi7Var2.i1();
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

    public static FrameLayout f6(Activity activity, h8c h8cVar, CharSequence charSequence, int i) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setMinimumHeight(cn.M(48.0f));
        frameLayout.setPadding(cn.M(14.0f), cn.M(4.0f), cn.M(14.0f), cn.M(4.0f));
        ac acVar = new ac(activity, (byte) 17);
        int i2 = 3;
        acVar.setMaxLines(3);
        acVar.setGravity(3);
        acVar.setEllipsize(TextUtils.TruncateAt.END);
        n9c.X(acVar, l8c.y8, h8cVar);
        acVar.setTextSize(1, i);
        acVar.setMaxWidth(cn.M(170.0f));
        acVar.setText(charSequence);
        if (xo6.a0) {
            i2 = 5;
        }
        frameLayout.addView(acVar, mgf.e(-1, -2, i2 | 16));
        return frameLayout;
    }

    public static SpannableStringBuilder f7(long j, fi7 fi7Var, boolean z) {
        TLRPC.Chat N0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            long d1 = fi7Var.d1();
            int i = fi7Var.K1;
            if (j != d1) {
                int i2 = (d1 > 0L ? 1 : (d1 == 0L ? 0 : -1));
                if (i2 > 0) {
                    TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(d1));
                    if (a2 != null) {
                        spannableStringBuilder.append((CharSequence) j03.m(0, a2.first_name, a2.last_name)).append((CharSequence) ":\n");
                    }
                } else if (i2 < 0 && (N0 = pq7.v1(i).N0(Long.valueOf(-d1))) != null) {
                    spannableStringBuilder.append((CharSequence) N0.title).append((CharSequence) ":\n");
                }
            }
        }
        String H1 = pq7.v1(fi7Var.K1).H1(fi7Var.k.restriction_reason);
        if (!TextUtils.isEmpty(H1)) {
            spannableStringBuilder.append((CharSequence) H1);
            return spannableStringBuilder;
        }
        CharSequence charSequence = fi7Var.z;
        if (charSequence != null) {
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        spannableStringBuilder.append(fi7Var.v);
        return spannableStringBuilder;
    }

    public static yx1 ma(int i, long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("message_id", i);
        return new yx1(bundle);
    }

    public static yx1 na(long j) {
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        return new yx1(bundle);
    }

    public static long s7(fi7 fi7Var) {
        long j;
        return (fi7Var.k.date + (TimeZone.getDefault().getOffset(1000 * j) / 1000)) / 60;
    }

    @Override
    public final boolean A() {
        lu1 lu1Var = this.e0;
        if (lu1Var != null && lu1Var.b1()) {
            return true;
        }
        return false;
    }

    public final void A5(boolean z) {
        long j;
        if (System.currentTimeMillis() - this.Qc > 1000) {
            z = true;
        }
        xo1 xo1Var = this.Rc;
        cn.r(xo1Var);
        if (z) {
            j = 0;
        } else {
            j = 150;
        }
        cn.h3(xo1Var, j);
    }

    public final void A6(java.lang.Object... r88) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.A6(java.lang.Object[]):void");
    }

    public final ai7 A7(fi7 fi7Var) {
        if (fi7Var.g1() != 0) {
            ai7 ai7Var = (ai7) this.T6.f(fi7Var.g1());
            if (ai7Var == null || (ai7Var.d.size() > 1 && ai7Var.e(fi7Var) != null)) {
                return ai7Var;
            }
            return null;
        }
        return null;
    }

    public final void A8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            djb.v1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.resourceProvider);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
        }
    }

    public final void A9(fi7 fi7Var, Long l, Runnable runnable) {
        ygb.v(this.currentAccount, false).k0(fi7Var, l.longValue(), runnable, false);
    }

    public final boolean Aa(String str, eg2 eg2Var, CharacterStyle characterStyle, int i, int i2) {
        yx1 yx1Var;
        sp1 sp1Var;
        boolean z;
        yx1 yx1Var2;
        Integer num;
        int parseInt;
        int i3;
        Integer num2;
        TLRPC.TL_forumTopic g;
        if (this.e == null || str == null || this.k4 != 0) {
            return false;
        }
        if (eg2Var != null && (characterStyle != null || i2 != 1)) {
            yx1Var = this;
            sp1Var = new sp1(yx1Var, i, i2, characterStyle, eg2Var);
        } else {
            yx1Var = this;
            sp1Var = null;
        }
        if (!str.startsWith("tg:privatepost") && !str.startsWith("tg://privatepost")) {
            if (hh2.K(yx1Var.e, false) != null) {
                try {
                    if (ae == null) {
                        ae = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)/([0-9]+)/?([0-9]+)?");
                        be = Pattern.compile("(https://)?t.me/([0-9a-zA-Z_]+)\\?(voicechat+)");
                    }
                    Matcher matcher = ae.matcher(str);
                    if (matcher.find(2) && matcher.find(3)) {
                        z = false;
                        try {
                            if (hh2.O(matcher.group(2), yx1Var.e)) {
                                Uri parse = Uri.parse(str);
                                int intValue = Utilities.z(parse.getQueryParameter("thread")).intValue();
                                int intValue2 = Utilities.z(parse.getQueryParameter("comment")).intValue();
                                String queryParameter = parse.getQueryParameter("task");
                                if (queryParameter != null) {
                                    num = Utilities.z(queryParameter);
                                } else {
                                    num = null;
                                }
                                byte[] g2 = jy8.g(parse);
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
                                if (hh2.c0(yx1Var.e) && i3 != yx1Var.c()) {
                                    return false;
                                }
                                yx1Var.P7 = true;
                                if (yx1Var.k4 == 2) {
                                    yx1Var.v9.A(parseInt);
                                    yx1Var.finishFragment();
                                    return true;
                                }
                                int V = LaunchActivity.V(parse);
                                yx1Var.W7 = V;
                                if (V >= 0) {
                                    yx1Var.X7 = parseInt;
                                }
                                yx1Var.Ab(parseInt, i, true, 0, false, 0, num, g2, sp1Var);
                                return true;
                            }
                            yx1Var2 = yx1Var;
                        } catch (Exception e) {
                            e = e;
                            tk4.g(e, true);
                            return z;
                        }
                    } else {
                        yx1Var2 = yx1Var;
                        z = false;
                    }
                    if (!str.startsWith("tg:resolve") && !str.startsWith("tg://resolve")) {
                        Matcher matcher2 = be.matcher(str);
                        try {
                            if (matcher2.find(2) && matcher2.find(3)) {
                                if (hh2.O(matcher2.group(2), yx1Var2.e)) {
                                    String queryParameter2 = Uri.parse(str).getQueryParameter("voicechat");
                                    if (!TextUtils.isEmpty(queryParameter2)) {
                                        yx1Var2.E8 = queryParameter2;
                                        yx1Var2.g5(true);
                                        return true;
                                    }
                                    return z;
                                }
                                return z;
                            }
                            return z;
                        } catch (Exception e2) {
                            tk4.g(e2, true);
                            return z;
                        }
                    }
                    Uri parse2 = Uri.parse(str.replace("tg:resolve", "tg://telegram.org").replace("tg://resolve", "tg://telegram.org"));
                    String lowerCase = parse2.getQueryParameter("domain").toLowerCase();
                    int intValue3 = Utilities.z(parse2.getQueryParameter("post")).intValue();
                    int intValue4 = Utilities.z(parse2.getQueryParameter("thread")).intValue();
                    int intValue5 = Utilities.z(parse2.getQueryParameter("comment")).intValue();
                    if (hh2.O(lowerCase, yx1Var2.e) && intValue3 != 0 && intValue4 == 0 && intValue5 == 0) {
                        if (yx1Var2.k4 == 2) {
                            yx1Var2.v9.A(intValue3);
                            yx1Var2.finishFragment();
                            return true;
                        }
                        yx1Var2.Ab(intValue3, i, true, 0, false, 0, null, null, sp1Var);
                        return true;
                    }
                    return z;
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                }
            } else {
                yx1 yx1Var3 = yx1Var;
                try {
                    Pattern pattern = ce;
                    if (pattern == null) {
                        pattern = Pattern.compile("(https://)?t.me/c/([0-9]+)/([0-9]+)/?([0-9]+)?");
                        ce = pattern;
                    }
                    Matcher matcher3 = pattern.matcher(str);
                    if (!matcher3.find(2) || !matcher3.find(3) || matcher3.group(4) != null) {
                        return false;
                    }
                    long parseLong = Long.parseLong(matcher3.group(2));
                    int parseInt2 = Integer.parseInt(matcher3.group(3));
                    if (parseLong != yx1Var3.e.id || parseInt2 == 0) {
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
                    byte[] g3 = jy8.g(parse3);
                    if (intValue6 != 0 || intValue7 != 0 || intValue8 != 0) {
                        return false;
                    }
                    if (hh2.c0(yx1Var3.e) && (g = yx1Var3.getMessagesController().m4.g(parseLong, parseInt2)) != null) {
                        TLRPC.TL_forumTopic tL_forumTopic = yx1Var3.v4;
                        if (tL_forumTopic == null || tL_forumTopic.id != g.id) {
                            return false;
                        }
                        return true;
                    }
                    yx1Var3.P7 = true;
                    if (yx1Var3.k4 == 2) {
                        yx1Var3.v9.A(parseInt2);
                        yx1Var3.finishFragment();
                        return true;
                    }
                    yx1Var3.Ab(parseInt2, i, true, 0, false, 0, num2, g3, sp1Var);
                    return true;
                } catch (Exception e4) {
                    tk4.g(e4, true);
                    return false;
                }
            }
        } else {
            Uri parse4 = Uri.parse(str.replace("tg:privatepost", "tg://telegram.org").replace("tg://privatepost", "tg://telegram.org"));
            int intValue9 = Utilities.z(parse4.getQueryParameter("post")).intValue();
            long longValue = Utilities.A(parse4.getQueryParameter("channel")).longValue();
            int intValue10 = Utilities.z(parse4.getQueryParameter("thread")).intValue();
            long j = yx1Var.e.id;
            if (longValue != j || intValue9 == 0) {
                return false;
            }
            if (intValue10 != 0) {
                wa(j, null, intValue10, 0L, -1, 0, null);
                return true;
            }
            yx1 yx1Var4 = yx1Var;
            yx1Var4.P7 = true;
            if (yx1Var4.k4 == 2) {
                yx1Var4.v9.A(intValue9);
                yx1Var4.finishFragment();
                return true;
            }
            yx1Var4.Ab(intValue9, i, true, 0, false, 0, null, null, sp1Var);
            return true;
        }
    }

    public final void Ab(int r28, int r29, boolean r30, int r31, boolean r32, int r33, java.lang.Integer r34, byte[] r35, java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.Ab(int, int, boolean, int, boolean, int, java.lang.Integer, byte[], java.lang.Runnable):void");
    }

    public final void Ac(boolean z) {
        d10 d10Var = this.Lc;
        if (z) {
            if (d10Var == null) {
                d10 d10Var2 = new d10(this, (byte) 3);
                this.Lc = d10Var2;
                cn.h3(d10Var2, 100L);
                return;
            }
            return;
        }
        if (d10Var != null) {
            cn.r(d10Var);
        }
        this.Lc = null;
        this.Kc = false;
        td(true);
    }

    public final void Ad(boolean z) {
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            lu1Var.N2(z);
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
        int z7 = (int) (z7(emc.c) + this.Y.getInputBubbleHeight() + this.w.d() + cn.M(9.0f) + cn.M(7.0f));
        this.d0.setFadeZoneBottom(z7);
        int b = qhf.b(cn.M(36.0f) + (this.q1.getMeasuredHeight() - z7), 0, this.q1.getMeasuredHeight());
        int measuredWidth = this.q1.getMeasuredWidth();
        Rect rect = he;
        rect.set(0, 0, measuredWidth, b);
        rect.set(0, this.ib, this.E0.getMeasuredWidth(), cn.M(36.0f) + ((this.E0.getMeasuredHeight() - this.jb) - z7));
    }

    public final void B6(int i, ArrayList arrayList, boolean z) {
        ArrayList arrayList2;
        yx1 yx1Var;
        int i2;
        yx1 yx1Var2 = this;
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty() && yx1Var2.x5()) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList3.size()) {
                    dqa dqaVar = (dqa) arrayList3.get(i3);
                    if (dqaVar.m == null && dqaVar.k == null) {
                        break;
                    }
                    i3++;
                } else if (!TextUtils.isEmpty(((dqa) arrayList3.get(0)).d)) {
                    cqa b = cqa.b(((dqa) arrayList3.get(0)).d, yx1Var2.p6, yx1Var2.J5, yx1Var2.q4, null, false, ((dqa) arrayList3.get(0)).i, null, null, z, i, 0, null, false);
                    b.K = yx1Var2.e7();
                    eqa.B(yx1Var2.currentAccount).q0(b);
                }
            }
            int i4 = 0;
            while (i4 < arrayList3.size()) {
                dqa dqaVar2 = (dqa) arrayList3.get(i4);
                if (dqaVar2.m != null && dqaVar2.k == null) {
                    k5 accountInstance = yx1Var2.getAccountInstance();
                    TLRPC.BotInlineResult botInlineResult = dqaVar2.m;
                    HashMap hashMap = dqaVar2.n;
                    int i5 = i4;
                    eqa.R(i, yx1Var2.p6, 0L, yx1Var2.q7(), accountInstance, yx1Var2.H5, yx1Var2.J5, yx1Var2.q4, yx1Var2.e7(), hashMap, botInlineResult, null, yx1Var2, z);
                    arrayList2 = arrayList;
                    yx1Var = yx1Var2;
                    arrayList2.remove(i5);
                    i2 = i5 - 1;
                } else {
                    arrayList2 = arrayList3;
                    yx1Var = yx1Var2;
                    i2 = i4;
                }
                i4 = i2 + 1;
                yx1Var2 = yx1Var;
                arrayList3 = arrayList2;
            }
            ArrayList arrayList4 = arrayList3;
            yx1 yx1Var3 = yx1Var2;
            if (!arrayList4.isEmpty()) {
                yx1Var3.M6(((dqa) arrayList4.get(0)).d, ((dqa) arrayList4.get(0)).i);
                eqa.W(yx1Var3.getAccountInstance(), arrayList4, yx1Var3.p6, yx1Var3.J5, yx1Var3.q4, null, yx1Var3.H5, false, true, yx1Var3.L5, null, z, i, 0, ((dqa) arrayList4.get(0)).t, null, yx1Var3.e7(), 0L, false, 0L, yx1Var3.q7(), yx1Var3.C5, null, false);
                K4();
                if (i != 0) {
                    int i6 = this.l4;
                    if (i6 == -1) {
                        this.l4 = 0;
                        i6 = 0;
                    }
                    this.l4 = arrayList.size() + i6;
                    Ad(true);
                }
            }
        }
    }

    public final float B7(eg2 eg2Var, float f) {
        int[] iArr = this.nc;
        eg2Var.getLocationInWindow(iArr);
        int i = iArr[0];
        this.q1.getLocationInWindow(iArr);
        return (i - iArr[0]) + f;
    }

    public final void B8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, TL_iv.RichMessage richMessage, boolean z, gr1 gr1Var) {
        String str4;
        moc mocVar;
        if (this.z5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            Activity parentActivity = getParentActivity();
            int i2 = iArr[0];
            hq1 hq1Var = new hq1(this, (byte) 18);
            String[] strArr = voc.Q1;
            if (parentActivity == null) {
                mocVar = null;
            } else {
                moc mocVar2 = new moc(parentActivity, str, str4, inputPeer, i2, richMessage, hq1Var);
                mocVar2.K0(z);
                mocVar2.L1 = this;
                mocVar2.M1 = gr1Var;
                if (getParentActivity() != null) {
                    showDialog(mocVar2);
                }
                mocVar = mocVar2;
            }
            mocVar.q0 = false;
            S5(false);
            SharedPreferences sharedPreferences = pq7.v1(this.currentAccount).c4;
            int i3 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i3 > 0) {
                SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i3 - 1).apply();
                Nd(true);
            }
        }
    }

    public final void B9(TLRPC.TL_error tL_error, TLMethod_messages_editMessage tLMethod_messages_editMessage) {
        el.c0(this.currentAccount, tL_error, this, tLMethod_messages_editMessage, new Object[0]);
    }

    public final void Ba(fi7 fi7Var) {
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = fi7Var.k.peer_id;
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
        bundle.putInt("message_id", fi7Var.P1());
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new yx1(bundle));
        }
    }

    public final void Bb(java.lang.CharSequence r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.Bb(java.lang.CharSequence, boolean):void");
    }

    public final void Bc(eg2 eg2Var, int i, int i2, int i3) {
        if (!this.G2.c0 || this.pc != eg2Var || this.qc != i3) {
            fi7 messageObject = eg2Var.getMessageObject();
            if (messageObject != null && (fi7.q1(messageObject) instanceof TLRPC.TL_messageMediaPoll)) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) fi7.q1(messageObject);
                if (fi7.i5(tL_messageMediaPoll) && !fi7.g5(tL_messageMediaPoll)) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    if (!poll.closed && poll.hide_results_until_close) {
                        this.G2.v(xo6.M0(2131746720, null));
                        this.pc = eg2Var;
                        this.qc = i3;
                        this.G2.z(B7(eg2Var, i2), C7(eg2Var, i3), true);
                    }
                }
            }
            if (i == -1) {
                this.G2.v(xo6.M0(2131746719, null));
                this.pc = eg2Var;
                this.qc = i3;
                this.G2.z(B7(eg2Var, i2), C7(eg2Var, i3), true);
            }
        }
    }

    public final void Bd(int i, int i2, int i3) {
        float f;
        int i4;
        boolean z;
        boolean z2;
        b32 b32Var = this.C1;
        boolean z3 = false;
        if (b32Var != null) {
            int i5 = 2;
            if (this.yb) {
                i4 = 2;
            } else {
                i4 = 1;
            }
            if ((i4 & i) != 0) {
                z = true;
            } else {
                z = false;
            }
            b32Var.b(6).c = z;
            bb7 bb7Var = b32Var.e[6];
            if (bb7Var != null) {
                ((cy1) bb7Var.b).b(z, true);
            }
            b32 b32Var2 = this.C1;
            if (this.yb) {
                i5 = 1;
            }
            if ((i & i5) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            b32Var2.b(5).c = z2;
            bb7 bb7Var2 = b32Var2.e[5];
            if (bb7Var2 != null) {
                ((cy1) bb7Var2.b).b(z2, true);
            }
        }
        this.P3 = i3;
        this.Q3 = i2;
        Cd();
        kp kpVar = this.o3;
        if (kpVar != null) {
            if (i3 > 0) {
                z3 = true;
            }
            kpVar.setClickable(z3);
            ViewPropertyAnimator animate = this.o3.animate();
            if (i3 > 0) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            animate.alpha(f).start();
        }
    }

    public final void C5() {
        int i;
        if (this.t1 != null) {
            float actionModeFactor = (1.0f - this.Pd.e) * (1.0f - this.actionBar.getActionModeFactor());
            float V1 = cn.V1(0.95f, 1.0f, actionModeFactor);
            this.t1.setScaleX(V1);
            this.t1.setScaleY(V1);
            this.t1.setAlpha(actionModeFactor);
            qt1 qt1Var = this.t1;
            if (actionModeFactor > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            qt1Var.setVisibility(i);
        }
    }

    public final void C6(View view) {
        D6(view, false);
    }

    public final float C7(eg2 eg2Var, float f) {
        int[] iArr = this.nc;
        eg2Var.getLocationInWindow(iArr);
        int i = iArr[1];
        this.q1.getLocationInWindow(iArr);
        return (i - iArr[1]) + f;
    }

    public final void C8(int i, ArrayList arrayList, String str, String str2, String str3, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, gr1 gr1Var) {
        String str4;
        if (this.z5 != null && i < arrayList.size() && getParentActivity() != null) {
            if (str != null && str.equals(str2)) {
                str4 = str3;
            } else {
                str4 = str2;
            }
            voc.M0(getParentActivity(), this, inputPeer, iArr[0], this.z5.N2, str, str4, charSequence, z, gr1Var, new hq1(this, (byte) 17)).q0 = false;
            S5(false);
            SharedPreferences sharedPreferences = pq7.v1(this.currentAccount).c4;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Nd(true);
            }
        }
    }

    public final void C9(TLMethod_messages_sendScheduledMessages tLMethod_messages_sendScheduledMessages) {
        long j;
        j38 f = j38.f(this.currentAccount);
        ArrayList<Integer> arrayList = tLMethod_messages_sendScheduledMessages.id;
        long e = getUserConfig().e();
        long j2 = this.p6;
        if (e == j2) {
            j = 0;
        } else {
            j = -j2;
        }
        Long valueOf = Long.valueOf(j);
        Boolean bool = Boolean.TRUE;
        f.k(j38.v, arrayList, valueOf, bool, bool);
    }

    public final void Ca(fi7 fi7Var) {
        if (uwc.D(this.f)) {
            TLRPC.MessageFwdHeader messageFwdHeader = fi7Var.k.fwd_from;
            if (messageFwdHeader.saved_from_peer.user_id == this.f.id) {
                l(messageFwdHeader.saved_from_msg_id, fi7Var.i1(), true, 0, true, 0);
                return;
            }
        }
        Bundle bundle = new Bundle();
        TLRPC.Peer peer = fi7Var.k.fwd_from.saved_from_peer;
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
        bundle.putInt("message_id", fi7Var.k.fwd_from.saved_from_msg_id);
        if (getMessagesController().C(bundle, this, null, null)) {
            presentFragment(new yx1(bundle));
        }
    }

    public final void Cb(TLRPC.Chat chat, TLRPC.User user) {
        String str;
        this.H3 = user;
        this.I3 = chat;
        if (this.o0 != null && this.b2 != null) {
            if (user == null) {
                if (chat != null) {
                    str = chat.title;
                } else {
                    return;
                }
            } else {
                str = user.first_name;
                if (TextUtils.isEmpty(str)) {
                    str = this.H3.last_name;
                }
            }
            if (str != null) {
                if (str.length() > 10) {
                    str = str.substring(0, 10);
                }
                this.G3 = false;
                String M0 = xo6.M0(2131745325, null);
                SpannableString spannableString = new SpannableString(yz6.m(M0, " ", str));
                spannableString.setSpan(new fx4(l8c.v8, getResourceProvider()), M0.length() + 1, spannableString.length(), 33);
                this.o0.setSearchFieldCaption(spannableString);
                this.b2.getAdapter().U(null, 0, null, false, true);
                this.o0.setSearchFieldHint(null);
                this.o0.o();
                x57 mediaDataController = getMediaDataController();
                this.M3 = "";
                mediaDataController.b2("", this.p6, this.h7, this.classGuid, 0, this.w4, false, this.H3, this.I3, true, this.J3);
            }
        }
    }

    public final void Cc(boolean z, boolean z2) {
        double d;
        int i;
        int i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= pq7.v1(this.currentAccount).r4.y2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (!hwc.h(this.currentAccount).p() && !pq7.v1(this.currentAccount).R3()) {
                int i3 = this.currentAccount;
                if (z) {
                    d = pq7.v1(i3).r4.E3.i;
                } else {
                    d = pq7.v1(i3).r4.F3.i;
                }
                SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                spannableString.setSpan(new etc(cn.o()), 0, spannableString.length(), 33);
                if (!hasStoryViewer()) {
                    d61 b0 = d61.b0(this);
                    if (z) {
                        i = 2131743248;
                    } else {
                        i = 2131751271;
                    }
                    String M0 = xo6.M0(i, null);
                    if (z) {
                        i2 = 2131743247;
                    } else {
                        i2 = 2131751270;
                    }
                    w51 I = b0.I(2131624222, M0, cn.K2(cn.R2(xo6.M0(i2, null), -1, 2, new d10(this, (byte) 22), null), spannableString, "%d"));
                    I.j = 8000;
                    I.k(true);
                }
            }
        }
    }

    public final void Cd() {
        kp kpVar = this.n3;
        if (kpVar != null) {
            boolean z = !xo6.a0;
            int i = this.P3;
            if (i < 0) {
                kpVar.c("", z, true);
            } else if (i == 0) {
                kpVar.c(xo6.M0(2131747733, null), z, true);
            } else if (this.K3) {
                kpVar.c(xo6.G(i, "TaggedMessages", new Object[0]), z, true);
            } else if (this.k4 != 7 && !this.Od.f) {
                kpVar.c(xo6.a0(null, null, 2131747391, Integer.valueOf(this.Q3 + 1), Integer.valueOf(this.P3)), z, true);
            } else {
                kpVar.c(xo6.G(i, "SearchMessagesResultCount", xo6.E(i, ' ')), z, true);
            }
        }
    }

    @Override
    public final boolean D(int[] iArr) {
        f22 f22Var;
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            RectF rectF = lu1Var.Y7;
            int[] iArr2 = lu1Var.c8;
            if (!lu1Var.G7 && (f22Var = lu1Var.d2) != null && f22Var.isShown() && lu1Var.d2.getWidth() > 0) {
                lu1Var.d2.getLocationInWindow(iArr2);
                iArr[0] = (int) ((lu1Var.d2.getWidth() / 2.0f) + iArr2[0]);
                iArr[1] = (int) ((lu1Var.d2.getHeight() / 2.0f) + iArr2[1]);
                return true;
            } else if (lu1Var.c3(!lu1Var.G7)) {
                lu1Var.getLocationInWindow(iArr2);
                iArr[0] = (int) (rectF.centerX() + iArr2[0]);
                iArr[1] = (int) (rectF.centerY() + iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final ws5 D4(float f, int i, int i2, boolean z) {
        long j;
        ws5 ws5Var = new ws5(getParentActivity(), i);
        ws5Var.r(true);
        ws5Var.h = cn.M(f);
        if (z) {
            j = -1;
        } else {
            j = 2300;
        }
        ws5Var.d = j;
        ws5Var.a0 = true;
        ws5Var.e = true;
        ws5Var.j(z);
        ws5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
        ws5Var.y0 = cn.M(4.0f);
        ws5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        ws5Var.l(this.P, null);
        FrameLayout.LayoutParams e = mgf.e(-1, 150, 55);
        lw1 lw1Var = this.q1;
        if (i2 >= 0) {
            lw1Var.addView(ws5Var, i2, e);
            return ws5Var;
        }
        lw1Var.addView(ws5Var, e);
        return ws5Var;
    }

    public final void D5() {
        boolean z;
        gu1 gu1Var;
        if (this.La != null) {
            return;
        }
        int i = 0;
        if (this.Od.e >= 1.0f && ((gu1Var = this.J1) == null || gu1Var.getPositionAnimated() <= 0.0f)) {
            z = false;
        } else {
            z = true;
        }
        f6b f6bVar = this.q1.P;
        if (!z) {
            i = 4;
        }
        f6bVar.setVisibility(i);
    }

    public final void D6(View view, boolean z) {
        boolean z2;
        Wb(view);
        if (view != this.C1) {
            z2 = true;
        } else {
            z2 = false;
        }
        E6(z, z2, 0.2f);
    }

    public final void D7(boolean z) {
        int i;
        int i2;
        if (this.k4 == 7) {
            or5 a = or5.a(this.currentAccount);
            int i3 = this.classGuid;
            int i4 = this.O3;
            if (z) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int i5 = i4 + i2;
            nr5 b = a.b(this.h4);
            ArrayList arrayList = b.a;
            if (i5 >= 0 && i5 < arrayList.size()) {
                b.l = i5;
                j38.f(a.a).k(j38.K0, Integer.valueOf(i3), Integer.valueOf(b.m), Boolean.valueOf(b.n), Integer.valueOf(b.b()), Integer.valueOf(b.l), Integer.valueOf(((fi7) arrayList.get(i5)).k.id));
                return;
            }
            return;
        }
        x57 mediaDataController = getMediaDataController();
        long j = this.p6;
        long j2 = this.h7;
        int i6 = this.classGuid;
        boolean z2 = this.yb;
        if (!z ? z2 : !z2) {
            i = 1;
        } else {
            i = 2;
        }
        mediaDataController.b2(null, j, j2, i6, i, this.w4, false, this.H3, this.I3, true, this.J3);
        yc(false);
    }

    public final void D8(int i, ArrayList arrayList, String[] strArr, String str, String str2, TLRPC.InputPeer inputPeer, int[] iArr, CharSequence charSequence, boolean z, gr1 gr1Var) {
        String str3;
        if (this.z5 != null && i < arrayList.size() && getParentActivity() != null) {
            String str4 = strArr[0];
            if (str4 != null && str4.equals(str)) {
                str3 = str2;
            } else {
                str3 = str;
            }
            voc.M0(getParentActivity(), this, inputPeer, iArr[0], this.z5.N2, strArr[0], str3, charSequence, z, gr1Var, new hq1(this, (byte) 22)).q0 = false;
            S5(false);
            SharedPreferences sharedPreferences = pq7.v1(this.currentAccount).c4;
            int i2 = sharedPreferences.getInt("dialog_show_translate_count" + a(), 5);
            if (i2 > 0) {
                SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
                edit.putInt("dialog_show_translate_count" + a(), i2 - 1).apply();
                Nd(true);
            }
        }
    }

    public final void D9() {
        if (!w5(this.e0.getSendButton())) {
            if (getMediaController().H(this.z5)) {
                getMediaController().l(true, true, false, false);
            }
            TLMethod_messages_sendScheduledMessages tLMethod_messages_sendScheduledMessages = new TLMethod_messages_sendScheduledMessages();
            tLMethod_messages_sendScheduledMessages.peer = getMessagesController().m1(this.p6);
            if (this.A5 != null) {
                for (int i = 0; i < this.A5.d.size(); i++) {
                    tLMethod_messages_sendScheduledMessages.id.add(Integer.valueOf(((fi7) this.A5.d.get(i)).i1()));
                }
            } else {
                tLMethod_messages_sendScheduledMessages.id.add(Integer.valueOf(this.z5.i1()));
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_sendScheduledMessages, new ln(this, tLMethod_messages_sendScheduledMessages, (byte) 16));
        }
    }

    public final boolean Da(eg2 eg2Var, fi7 fi7Var) {
        eg2 eg2Var2;
        boolean z;
        long j;
        long j2;
        long j3;
        boolean m1;
        ho l;
        Bitmap m;
        if (eg2Var == null) {
            int childCount = this.E0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof eg2) {
                    eg2Var2 = (eg2) childAt;
                    if (eg2Var2.getMessageObject().U(fi7Var)) {
                        break;
                    }
                }
            }
        }
        eg2Var2 = eg2Var;
        if (fi7.X4(fi7Var.k)) {
            Lb(fi7Var, true);
        }
        if (fi7.X4(fi7Var.k) && !fi7Var.N2(true) && yxa.v0 && fi7Var.B() && !km3.B(fi7.E0(fi7Var.k)) && !fi7Var.z0 && !fi7Var.y0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ok4 fileLoader = getFileLoader();
            TLRPC.Document I0 = fi7Var.I0();
            fileLoader.getClass();
            ok4.N.b(new x33(fileLoader, I0, fi7Var, (byte) 26));
        }
        PhotoViewer.r0().U1(null, this, this.Ma);
        fi7 fi7Var2 = MediaController.x().y0;
        if (eg2Var2 != null && fi7Var2 != null && fi7.X4(fi7Var2.k)) {
            getFileLoader().f0(fi7Var2.I0(), false);
            if (fi7Var2.U(fi7Var) && (l = eg2Var2.getPhotoImage().l()) != null && this.T8 != null && this.P8.getTag() != null && (m = l.m()) != null) {
                try {
                    Bitmap bitmap = this.T8.getBitmap(m.getWidth(), m.getHeight());
                    new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    bitmap.recycle();
                } catch (Throwable th) {
                    tk4.g(th, true);
                }
            }
            MediaController.x().l(true, true, false, fi7Var2.U(fi7Var));
        }
        if (this.k4 == 1 && (fi7.X4(fi7Var.k) || fi7Var.D == 1)) {
            PhotoViewer.r0().n4 = this;
            ArrayList arrayList = new ArrayList();
            int size = this.Q6.size();
            for (int i2 = 0; i2 < size; i2++) {
                fi7 fi7Var3 = (fi7) this.Q6.get(i2);
                if (fi7.X4(fi7Var3.k) || fi7Var3.D == 1) {
                    arrayList.add(0, fi7Var3);
                }
            }
            m1 = PhotoViewer.r0().o1(arrayList, arrayList.indexOf(fi7Var), this.p6, 0L, c(), this.ob);
        } else {
            PhotoViewer r0 = PhotoViewer.r0();
            if (fi7Var.D != 0) {
                j = this.p6;
                j2 = this.h7;
                j3 = c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            m1 = r0.m1(fi7Var, this, j, j2, j3, this.ob);
            if (!m1 && z) {
                getFileLoader().g(fi7Var.I0());
            }
        }
        M7(false);
        MediaController.x().z0 = null;
        return m1;
    }

    public final void Db(View view, fi7 fi7Var, bm9 bm9Var, View view2, float f, float f2, pm9 pm9Var, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        pm9 pm9Var2;
        String str;
        TLRPC.Document e;
        fi7 b;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        di0 di0Var;
        afb afbVar;
        int[] iArr;
        int[] iArr2;
        int i;
        ArrayList<TLRPC.MessageReactor> arrayList;
        boolean z6;
        TLRPC.TL_messageReactions tL_messageReactions2;
        if (!b8() && fi7Var != null) {
            if (getMessagesController().A2()) {
                i5.b(this.currentAccount);
                return;
            }
            int i2 = 2;
            if (pm9Var != null && pm9Var.a) {
                S5(true);
                if (view == null) {
                    di0Var = S6(fi7Var.i1(), true);
                } else {
                    di0Var = view;
                }
                String str2 = "";
                if (z2) {
                    if (di0Var != null) {
                        try {
                            di0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                    }
                    TLRPC.Message message2 = fi7Var.k;
                    if (message2 != null && (tL_messageReactions2 = message2.reactions) != null) {
                        arrayList = tL_messageReactions2.top_reactors;
                    } else {
                        arrayList = null;
                    }
                    long j = -rgb.b(fi7Var).a;
                    TLRPC.ChatFull O0 = getMessagesController().O0(j);
                    if (O0 != null && !O0.paid_reactions_available && (arrayList == null || arrayList.isEmpty())) {
                        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j));
                        d61 b0 = d61.b0(this);
                        if (N0 != null) {
                            str2 = N0.title;
                        }
                        b0.Q(2131624238, 36, cn.W2(xo6.a0(null, null, 2131744482, str2))).k(true);
                        return;
                    }
                    wgb wgbVar = ygb.v(this.currentAccount, false).B;
                    if (wgbVar != null) {
                        wgbVar.b();
                    }
                    Activity parentActivity = getParentActivity();
                    int i3 = this.currentAccount;
                    long j2 = this.p6;
                    if (O0 != null && !O0.paid_reactions_available) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    ujb ujbVar = new ujb(parentActivity, i3, j2, this, fi7Var, arrayList, z6, false, 0L, this.Ma);
                    fi7Var.i1();
                    ujbVar.O1 = this;
                    ujbVar.P1 = di0Var;
                    ujbVar.show();
                    return;
                }
                View view3 = this.fragmentView;
                if (view3 != null) {
                    try {
                        view3.performHapticFeedback(3, 1);
                    } catch (Exception unused2) {
                    }
                }
                long j3 = -rgb.b(fi7Var).a;
                TLRPC.ChatFull O02 = getMessagesController().O0(j3);
                if (O02 != null && !O02.paid_reactions_available) {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(j3));
                    d61 b02 = d61.b0(this);
                    if (N02 != null) {
                        str2 = N02.title;
                    }
                    b02.Q(2131624238, 36, cn.W2(xo6.a0(null, null, 2131744482, str2))).k(true);
                    return;
                }
                wgb c0 = ygb.v(this.currentAccount, false).c0(fi7Var, this, 1L, true, true, null);
                if (c0 != null && (di0Var instanceof di0)) {
                    if (this.Fd == null) {
                        this.Fd = new afb(this);
                    }
                    FrameLayout layoutContainer = getLayoutContainer();
                    if (layoutContainer == null) {
                        afbVar = null;
                    } else {
                        ViewParent parent = this.Fd.getParent();
                        afb afbVar2 = this.Fd;
                        if (parent != layoutContainer) {
                            cn.F2(afbVar2);
                            layoutContainer.addView(this.Fd, mgf.c(-1.0f, -1));
                        } else if (layoutContainer.indexOfChild(afbVar2) < layoutContainer.indexOfChild(this.fragmentView)) {
                            this.Fd.bringToFront();
                        }
                        afbVar = this.Fd;
                    }
                    afbVar.setMessageCell((di0) di0Var);
                    c0.o = afbVar;
                    afbVar.M = false;
                    afbVar.b(1.0f, null);
                    di0Var.getLocationInWindow(new int[2]);
                    afbVar.getLocationInWindow(new int[2]);
                    float f3 = (iArr[0] - iArr2[0]) + f;
                    float f4 = (iArr[1] - iArr2[1]) + f2;
                    if (di0Var instanceof eg2) {
                        i = ((eg2) di0Var).c0;
                    } else {
                        i = 0;
                    }
                    afbVar.d(f3, f4 + i, false);
                }
            } else if (a() == getUserConfig().e() && !getUserConfig().p() && (message = fi7Var.k) != null && ((tL_messageReactions = message.reactions) == null || tL_messageReactions.reactions_as_tags || tL_messageReactions.results.isEmpty())) {
                new z19((e) this, 24, true).show();
            } else {
                if (fi7Var.F2() && pm9Var != null) {
                    for (int i4 = 0; i4 < fi7Var.k.reactions.results.size(); i4++) {
                        TLRPC.ReactionCount reactionCount = fi7Var.k.reactions.results.get(i4);
                        if (pm9Var.f(reactionCount.reaction)) {
                            z5 = reactionCount.chosen;
                            break;
                        }
                    }
                }
                z5 = false;
                if (!z5 && (chat = this.e) != null && !hh2.V(chat) && !hh2.w(26, this.e)) {
                    ax2.v(null, 2131745144, d61.b0(this), 2131624007, 36);
                    return;
                }
                lm9.b(false);
                int size = fi7Var.z0().size();
                boolean V5 = fi7Var.V5(pm9Var, z2);
                int i1 = fi7Var.i1();
                long g1 = fi7Var.g1();
                mv6 mv6Var = this.T6;
                if (mv6Var.f(g1) != null && (b = ((ai7) mv6Var.f(fi7Var.g1())).b(9)) != null) {
                    i1 = b.i1();
                }
                int i5 = i1;
                if (V5) {
                    di0 S6 = S6(i5, true);
                    if (!yxa.s1 && S6 != null && pm9Var != null && !getUserConfig().p() && size == 1) {
                        yxa.D(true);
                        long j4 = pm9Var.g;
                        int i6 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                        int i7 = this.currentAccount;
                        if (i6 == 0) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(i7).r.get(pm9Var.f);
                            if (tL_availableReaction != null) {
                                e = tL_availableReaction.center_icon;
                            }
                        } else {
                            e = rn.e(i7, j4);
                        }
                        if (e != null) {
                            w51 q = d61.b0(this).q(e, xo6.M0(2131752142, null));
                            q.j = 5000;
                            q.j();
                        }
                    }
                    if (!z) {
                        int i8 = this.currentAccount;
                        if (bm9Var != null) {
                            if (z2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        lm9.d(this, bm9Var, S6, view2, f, f2, pm9Var, i8, i2);
                    }
                }
                if (V5 && pm9Var != null && (str = pm9Var.f) != null) {
                    cn.k2(xo6.a0(null, null, 2131754720, str));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(fi7Var.z0());
                eqa sendMessagesHelper = getSendMessagesHelper();
                if (V5) {
                    pm9Var2 = pm9Var;
                } else {
                    pm9Var2 = null;
                }
                zs1 zs1Var = new zs1(this, z4, z, i5, V5, bm9Var, f, f2, pm9Var, fi7Var);
                this.rd = zs1Var;
                sendMessagesHelper.r0(fi7Var, arrayList2, pm9Var2, z2, z3, this, zs1Var);
                if (z || z4) {
                    md(fi7Var, true);
                    this.rd.run();
                }
                if (!z4) {
                    cn.h3(this.rd, 50L);
                }
            }
        }
    }

    public final void Dc(boolean z) {
        if (this.V != null) {
            if (!cn.S1() && !this.z4 && this.f == null) {
                Boolean bool = this.lc;
                if (bool == null) {
                    bool = Boolean.valueOf(ol6.e(360928));
                    this.lc = bool;
                }
                if (bool.booleanValue()) {
                    this.kc = z;
                    return;
                }
            }
            int i = 4;
            if (this.k6 && yxa.c()) {
                if (z == this.kc) {
                    return;
                }
                this.kc = z;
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
                this.V.animate().alpha(0.0f).scaleX(0.3f).scaleY(0.3f).setDuration(150L).setListener(new es1(this, (byte) 4)).start();
                return;
            }
            this.kc = z;
            FrameLayout frameLayout2 = this.V;
            if (z) {
                i = 0;
            }
            frameLayout2.setVisibility(i);
        }
    }

    public final void Dd() {
        j6();
        String str = this.N3;
        if (str != null) {
            this.w2.e.setText(xo6.a0(null, null, 2131748993, str));
            this.e4.setEmptyView(this.w2);
            return;
        }
        this.e4.setEmptyView(null);
        this.w2.setVisibility(8);
    }

    @Override
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            startActivityForResult(intent, 21);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void E4(fi7 fi7Var, Integer num) {
        fi7 fi7Var2 = fi7Var.C;
        if (fi7Var2 != null) {
            int i1 = fi7Var2.i1();
            SparseArray sparseArray = this.M6;
            ArrayList arrayList = (ArrayList) sparseArray.get(i1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                sparseArray.put(i1, arrayList);
            }
            int i12 = fi7Var.i1();
            if (!arrayList.contains(Integer.valueOf(i12))) {
                arrayList.add(Integer.valueOf(i12));
            }
            if (num.intValue() != 0) {
                arrayList.remove(num);
            }
        }
    }

    public final void E5() {
        float f;
        u02 u02Var;
        float inputBubbleHeight = this.Y.getInputBubbleHeight() + cn.M(15.0f) + z7(emc.c) + this.w.d();
        lu1 lu1Var = this.e0;
        if (lu1Var != null && (u02Var = lu1Var.q0) != null) {
            u02Var.setTranslationY(-inputBubbleHeight);
        }
        du1 du1Var = this.b2;
        if (du1Var != null) {
            if (du1Var.g()) {
                f = cn.M(5.0f);
            } else {
                f = -inputBubbleHeight;
            }
            du1Var.setTranslationY(f);
        }
    }

    public final void E6(boolean z, boolean z2, float f) {
        boolean z3;
        ValueAnimator ofFloat;
        b32 b32Var;
        eg2 eg2Var;
        if (f > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        View view = this.h9;
        if (view instanceof eg2) {
            eg2 eg2Var2 = (eg2) view;
            eg2Var2.setInvalidatesParent(z3);
            if (z3) {
                pb(eg2Var2);
            }
        }
        this.q1.invalidate();
        this.E0.invalidate();
        AnimatorSet animatorSet = this.n9;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.n9.cancel();
        }
        this.n9 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float max = Math.max(this.f9, f);
        float f2 = 1.0f;
        if (z3) {
            this.i9 = 1.0f;
            this.j9 = 0.0f;
            ValueAnimator valueAnimator = this.qd;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g9 = true;
            ofFloat = ValueAnimator.ofFloat(0.0f, f);
            arrayList.add(ofFloat);
            if (z) {
                qca.d(new ro1(this, (byte) 1));
            }
        } else {
            float f3 = this.f9;
            this.j9 = f3 / max;
            this.g9 = false;
            ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
            arrayList.add(ofFloat);
        }
        ofFloat.addUpdateListener(new rp1(this, max, (byte) 0));
        if ((!z3 || z2) && (b32Var = this.C1) != null) {
            Property property = View.ALPHA;
            if (z3) {
                f2 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(b32Var, property, f2));
        }
        this.n9.playTogether(arrayList);
        this.n9.setInterpolator(m93.h);
        this.n9.setDuration(320L);
        View view2 = this.h9;
        if (view2 instanceof eg2) {
            eg2Var = (eg2) view2;
        } else {
            eg2Var = null;
        }
        this.n9.addListener(new qy(this, z3, eg2Var, (byte) 1));
        if (this.h9 != null && this.i9 <= 0.0f) {
            Wb(null);
        }
        this.n9.start();
    }

    public final void E7() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.E7():void");
    }

    public final void E8() {
        TLRPC.UserFull userFull;
        boolean z;
        if (getParentActivity() != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                if (hh2.j(chat) && !this.e.monoforum) {
                    z = true;
                }
                z = false;
            } else {
                if (this.h == null && (userFull = this.y8) != null) {
                    z = userFull.can_pin_message;
                }
                z = false;
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ma, getParentActivity());
                String M0 = xo6.M0(2131743288, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131743289, null);
                alertDialog$Builder.j(xo6.M0(2131743290, null), new ho1(this, (byte) 24));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                showDialog(efVar);
            } else if (!this.Z4.isEmpty()) {
                pq7.v1(this.currentAccount).c4.edit().putInt("pin_" + this.p6, ((Integer) this.Z4.get(0)).intValue()).commit();
                ud(0, true);
            }
        }
    }

    public final void E9(ai7 ai7Var, fi7 fi7Var, int i, int i2) {
        if (ai7Var != null) {
            ArrayList arrayList = ai7Var.d;
            if (!arrayList.isEmpty()) {
                eqa.B(this.currentAccount).t((fi7) arrayList.get(0), this, i, i2);
                return;
            }
        }
        eqa.B(this.currentAccount).t(fi7Var, this, i, i2);
    }

    public final void Ea(boolean z) {
        hx5 hx5Var;
        int i;
        if (getParentActivity() != null && (hx5Var = this.parentLayout) != null && hx5Var.getLastFragment() == this && !this.Z4.isEmpty()) {
            Bundle bundle = new Bundle();
            TLRPC.Chat chat = this.e;
            if (chat != null) {
                bundle.putLong("chat_id", chat.id);
            } else {
                bundle.putLong("user_id", this.f.id);
            }
            bundle.putInt("chatMode", 2);
            yx1 yx1Var = new yx1(bundle);
            yx1Var.Z4 = new ArrayList(this.Z4);
            yx1Var.b5 = new HashMap(this.b5);
            int size = this.Z4.size();
            for (int i2 = 0; i2 < size; i2++) {
                Integer num = (Integer) this.Z4.get(i2);
                fi7 fi7Var = (fi7) this.b5.get(num);
                fi7 fi7Var2 = (fi7) this.K6[0].get(num.intValue());
                if (fi7Var == null) {
                    fi7Var = fi7Var2;
                } else if (fi7Var2 != null) {
                    fi7Var.z0 = fi7Var2.z0;
                    fi7Var.y0 = fi7Var2.y0;
                }
                if (fi7Var != null) {
                    yx1Var.b5.put(num, fi7Var);
                    yx1Var.vd();
                }
            }
            yx1Var.h5 = this.h5;
            if (this.B4) {
                i = this.Z4.size();
            } else {
                i = this.i5;
            }
            yx1Var.i5 = i;
            yx1Var.k5 = this.k5;
            yx1Var.y8 = this.y8;
            yx1Var.x8 = this.x8;
            yx1Var.v9 = new nv1(this, yx1Var);
            if (z) {
                presentFragmentAsPreview(yx1Var);
                v5();
                return;
            }
            presentFragment(yx1Var, false);
        }
    }

    public final void Eb() {
        bb7[] bb7VarArr;
        cy1 cy1Var;
        by1 by1Var;
        f6b f6bVar;
        ky1[] ky1VarArr;
        wx1 wx1Var = this.Ma;
        if (wx1Var != null) {
            wx1Var.u();
        }
        kt1 kt1Var = this.H;
        if (kt1Var != null) {
            kt1Var.d();
        }
        kt1 kt1Var2 = this.y;
        if (kt1Var2 != null) {
            kt1Var2.d();
        }
        kt1 kt1Var3 = this.x;
        if (kt1Var3 != null) {
            kt1Var3.d();
        }
        kt1 kt1Var4 = this.I;
        if (kt1Var4 != null) {
            kt1Var4.d();
        }
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            lu1Var.updateColors();
        }
        f71 f71Var = this.c2;
        if (f71Var != null) {
            f71Var.N();
        }
        vt1 vt1Var = this.E0;
        if (vt1Var != null) {
            int childCount = vt1Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof eg2) {
                    ((eg2) childAt).B0(0);
                } else if (childAt instanceof fo1) {
                    ((fo1) childAt).setInvalidateColors(true);
                }
            }
        }
        o8 o8Var = this.o9;
        if (o8Var != null && o8Var.getContentView() != null) {
            View contentView = this.o9.getContentView();
            int themedColor = getThemedColor(l8c.A8);
            if (!(contentView.getBackground() instanceof ColorDrawable) || ((ColorDrawable) contentView.getBackground()).getColor() != themedColor) {
                contentView.setBackgroundColor(themedColor);
                contentView.invalidate();
            }
        }
        gv8 gv8Var = this.S2;
        if (gv8Var != null) {
            gv8Var.d();
        }
        mu1 mu1Var = this.f0;
        if (mu1Var != null && mu1Var.getEditView() != null) {
            for (ky1 ky1Var : this.f0.getEditView().a) {
                if (ky1Var != null) {
                    ky1Var.d();
                }
            }
        }
        t7 t7Var = this.n0;
        if (t7Var != null) {
            t7Var.V();
        }
        fu1 fu1Var = this.q2;
        if (fu1Var != null) {
            fu1Var.updateColors();
        }
        qt1 qt1Var = this.t1;
        if (qt1Var != null) {
            qt1Var.updateColors();
        }
        lw1 lw1Var = this.q1;
        if (lw1Var != null && (f6bVar = lw1Var.P) != null) {
            f6bVar.invalidate();
        }
        c32 c32Var = this.f1;
        if (c32Var != null) {
            io0 io0Var = c32Var.s;
            if (io0Var != null) {
                io0Var.updateColors();
            }
            l8c.v0(null, l8c.X5, false);
            c32Var.invalidate();
        }
        izb izbVar = this.w1;
        if (izbVar != null) {
            izbVar.updateColors();
        }
        qt1 qt1Var2 = this.t1;
        if (qt1Var2 != null && qt1Var2.getTimeItem() != null) {
            this.t1.getTimeItem().invalidate();
        }
        ee2 ee2Var = this.Y;
        if (ee2Var != null) {
            ee2Var.updateColors();
        }
        b32 b32Var = this.C1;
        if (b32Var != null) {
            for (bb7 bb7Var : b32Var.e) {
                if (bb7Var != null && (by1Var = (cy1Var = (cy1) bb7Var.b).b) != null) {
                    by1Var.updateColors();
                    cy1Var.invalidate();
                }
            }
        }
        pu1 pu1Var = this.h1;
        if (pu1Var != null) {
            pu1Var.updateColors();
        }
        Iterator it = this.K.iterator();
        while (it.hasNext()) {
            ((io0) it.next()).updateColors();
        }
        this.q1.invalidate();
        Iterator it2 = this.J.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).invalidate();
        }
    }

    public final void Ec() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = xo6.M0(2131752600, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131752601, null);
        alertDialog$Builder.j(xo6.M0(2131745882, null), new ho1(this, (byte) 4));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        showDialog(efVar);
    }

    public final void Ed() {
        boolean z;
        if (this.C1 == null) {
            return;
        }
        if ((!getMediaDataController().c1.isEmpty() && this.L3 && !this.K3) || (this.k4 == 7 && this.h4 == 2 && !this.Q6.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        this.C1.e(6, z, true);
        this.C1.e(5, z, true);
        if (z) {
            this.C1.e(1, false, true);
        } else {
            this.Z7 = 0;
        }
        this.q1.invalidate();
    }

    public final void F4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.F4():void");
    }

    public final void F5() {
        float d;
        boolean z;
        if (this.E0 != null) {
            if (this.xb && this.La == null) {
                d = cn.n;
            } else {
                d = this.w.d() + z7(emc.c) + cn.M(16.0f) + this.jb + this.Id;
            }
            int i = (int) this.X9;
            imc imcVar = this.k2;
            if (imcVar != null) {
                imcVar.setSideMenuBackgroundMarginTop(0.0f);
            }
            n4a n4aVar = this.D0;
            if (!this.E0.Z1 && this.Mb == 0) {
                z = true;
            } else {
                z = false;
            }
            vt1 vt1Var = (vt1) n4aVar.b;
            int i2 = (int) d;
            int paddingTop = vt1Var.getPaddingTop();
            int paddingBottom = vt1Var.getPaddingBottom();
            if (paddingTop != i || paddingBottom != i2) {
                int i3 = paddingTop - i;
                if (z && i3 != 0) {
                    boolean canScrollVertically = vt1Var.canScrollVertically(1);
                    boolean canScrollVertically2 = vt1Var.canScrollVertically(-1);
                    if ((i3 >= 0 || canScrollVertically) && (i3 <= 0 || canScrollVertically2)) {
                        cn.K(vt1Var, new cf(n4aVar, i3, (byte) 27));
                    }
                }
                vt1Var.setPadding(vt1Var.getPaddingLeft(), i, vt1Var.getPaddingRight(), i2);
            }
            y22 y22Var = this.g4;
            if (y22Var != null) {
                RectF rectF = y22Var.b;
                rectF.set(z7(emc.b), i - this.M, 0.0f, d - this.jb);
                y22Var.c.set(rectF.left, rectF.top, y22Var.getMeasuredWidth() - rectF.right, y22Var.getMeasuredHeight() - rectF.bottom);
            }
        }
    }

    public final void F6(Runnable runnable) {
        j38.f(this.currentAccount).d(runnable);
    }

    public final boolean F7() {
        TLRPC.Message message;
        SparseArray[] sparseArrayArr = this.s6;
        for (int i = 0; i < sparseArrayArr.length; i++) {
            try {
                for (int i2 = 0; i2 < sparseArrayArr[i].size(); i2++) {
                    fi7 fi7Var = (fi7) sparseArrayArr[i].valueAt(i2);
                    if (fi7Var != null && (message = fi7Var.k) != null && message.noforwards) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void F8() {
        if (this.e2.getTag() != null && ((Integer) this.e2.getTag()).intValue() == 5) {
            if (!this.kd) {
                this.kd = true;
                pq7 messagesController = getMessagesController();
                long j = this.p6;
                ro1 ro1Var = new ro1(this, (byte) 2);
                messagesController.getClass();
                TLMethod_messages_reportNotSpam tLMethod_messages_reportNotSpam = new TLMethod_messages_reportNotSpam();
                TLRPC.InputPeer m1 = messagesController.m1(j);
                tLMethod_messages_reportNotSpam.peer = m1;
                if (m1 instanceof TLRPC.TL_inputPeerEmpty) {
                    ro1Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    messagesController.getConnectionsManager().sendRequest(tLMethod_messages_reportNotSpam, new im7(messagesController, j, ro1Var, (byte) 9));
                    return;
                }
            }
            return;
        }
        int i = 0;
        if (this.f2) {
            getMessagesController().b(0, 0, this.p6);
            o6();
            this.R3.j(23, this.p6, null);
            SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
            edit.putBoolean("dialog_bar_archived" + this.p6, false);
            edit.putBoolean("dialog_bar_block" + this.p6, false);
            edit.putBoolean("dialog_bar_report" + this.p6, false);
            edit.commit();
            Nd(false);
            h58 notificationsController = getNotificationsController();
            long j2 = this.p6;
            long c = c();
            SharedPreferences.Editor edit2 = notificationsController.getAccountInstance().d().edit();
            String p = h58.p(j2, c, false);
            SharedPreferences.Editor remove = edit2.remove("notify2_" + p);
            remove.remove("custom_" + p);
            notificationsController.getMessagesStorage().J1(j2, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) notificationsController.getMessagesController().W.f(j2);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
            edit2.commit();
            notificationsController.getNotificationsController().c0(j2, c, true);
        } else if (this.e2.getTag() != null && ((Integer) this.e2.getTag()).intValue() == 4) {
            TLRPC.ChatFull chatFull = this.x8;
            if (chatFull != null && chatFull.participants != null) {
                mv6 mv6Var = new mv6();
                while (true) {
                    int size = this.x8.participants.participants.size();
                    TLRPC.ChatFull chatFull2 = this.x8;
                    if (i < size) {
                        mv6Var.k(chatFull2.participants.participants.get(i).user_id, null);
                        i++;
                    } else {
                        long j3 = chatFull2.id;
                        k66 k66Var = new k66(getParentActivity(), this.currentAccount, mv6Var, this.x8.id, this, this.Ma);
                        k66Var.e2 = new ho1(this, (byte) 20);
                        k66Var.show();
                        return;
                    }
                }
            }
        } else if (this.e2.getTag() != null) {
            cc(1, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.f.id);
            bundle.putBoolean("addContact", true);
            bz2 bz2Var = new bz2(bundle);
            bz2Var.S = new ho1(this, (byte) 21);
            presentFragment(bz2Var);
        }
    }

    public final void F9(TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage, TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory, o oVar) {
        try {
            mv6 mv6Var = new mv6();
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.message = "";
            tL_message.id = 0;
            tL_message.media = tL_messageMediaWebPage;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new fi7(this.currentAccount, tL_message, false, false));
            mv6Var.k(km3.n(tL_webPageAttributeStory.peer), arrayList);
            getMessagesController().R1().k.c(mv6Var, new dl1(mv6Var, oVar, (byte) 17), this.classGuid, false, null);
        } catch (Exception unused) {
        }
    }

    public final void Fa(long j) {
        int i;
        boolean z;
        pba pbaVar;
        if (j != l7()) {
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            rb();
            this.B5 = null;
            this.Q7 = 0;
            this.J7 = -1;
            this.G7 = false;
            this.H7 = true;
            this.D6.clear();
            if (j != 0) {
                i = 3;
            } else {
                i = 0;
            }
            this.k4 = i;
            this.w4 = j;
            if (i == 3) {
                qba I1 = getMessagesController().I1();
                long c = c();
                ArrayList arrayList = I1.j;
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList.size()) {
                        pbaVar = (pba) arrayList.get(i2);
                        if (pbaVar.a == c) {
                            break;
                        }
                        i2++;
                    } else {
                        pbaVar = null;
                        break;
                    }
                }
                if (pbaVar != null && !pbaVar.i) {
                    I1.f(c, null);
                }
            }
            U6();
            Kd(true);
            qt1 qt1Var = this.t1;
            if (qt1Var != null) {
                qt1Var.n(true);
                this.t1.b();
            }
            jlc jlcVar = this.r0;
            if (jlcVar != null) {
                jlcVar.setCurrentTopic(j);
                jlc jlcVar2 = this.r0;
                if (this.n0 != null) {
                    z = true;
                } else {
                    z = false;
                }
                jlcVar2.setMenuAvailable(z);
            }
            Nd(true);
            bd(true);
            K7(true);
            J7(true);
            lu1 lu1Var = this.e0;
            if (lu1Var != null) {
                lu1Var.Q0(false);
                this.e0.F2(true);
            }
            N4(true, true);
            px1 px1Var = this.Dd;
            if (px1Var != null && this.actionBar.r0) {
                px1Var.k(null);
            }
        }
    }

    public final void Fb(TLRPC.Document document) {
        String W;
        if (document == null || (W = fi7.W(document, null, null)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        tL_messageEntityCustomEmoji.document = document;
        tL_messageEntityCustomEmoji.document_id = document.id;
        tL_messageEntityCustomEmoji.offset = 0;
        tL_messageEntityCustomEmoji.length = W.length();
        arrayList.add(tL_messageEntityCustomEmoji);
        cqa b = cqa.b(W, this.p6, this.J5, this.q4, null, false, arrayList, null, null, true, 0, 0, null, false);
        b.K = e7();
        eqa.B(this.currentAccount).q0(b);
        K4();
    }

    public final void Fc() {
        String str;
        if (this.Pc != null) {
            return;
        }
        if (this.J5 != null) {
            str = getMessagesController().d1(this.J5.Y1());
        } else {
            str = "";
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = xo6.M0(2131743257, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(xo6.a0(null, null, 2131743258, str));
        alertDialog$Builder.j(xo6.M0(2131751258, null), new ho1(this, (byte) 15));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new ho1(this, (byte) 16));
        efVar.setOnDismissListener(new ko1(this, (byte) 7));
        this.Pc = alertDialog$Builder.o();
    }

    public final void Fd(String str) {
        if (this.k4 == 7 && !TextUtils.equals(this.N3, str)) {
            j6();
            yc(true);
            this.N3 = str;
            this.M3 = str;
            j5(false);
            P5(true);
            this.j7 = 0L;
            this.G7 = false;
            or5.a(this.currentAccount).b(this.h4).a();
            this.f4.f();
            this.e4.requestLayout();
            if (this.e4.getLayoutManager() != null) {
                this.e4.getLayoutManager().m0(0);
            }
            Dd();
            this.w2.e(true, true);
            U6();
        }
    }

    public final void G4(fi7 fi7Var, fi7 fi7Var2) {
        long H1 = fi7Var.H1();
        if (H1 != 0) {
            mv6 mv6Var = this.S6;
            ArrayList arrayList = (ArrayList) mv6Var.f(H1);
            if (arrayList == null) {
                arrayList = yz6.q(mv6Var, H1);
            }
            arrayList.add(fi7Var);
            if (fi7Var2 != null) {
                arrayList.remove(fi7Var2);
            }
        }
    }

    public final void G5() {
        FrameLayout frameLayout = this.j1;
        if (frameLayout != null) {
            float c = this.w.c();
            frameLayout.setTranslationY((this.Y.getInputBubbleHeight() + c + cn.M(9.0f)) * (-0.5f));
        }
    }

    public final void G6(float f, float f2, float f3, Canvas canvas, boolean z) {
        float M = cn.M(5.0f);
        RectF rectF = cn.P;
        rectF.set(f, f2 - M, f3 + f, f2 + M);
        if (z) {
            canvas.drawRoundRect(rectF, M, M, this.m7);
        }
        canvas.drawRoundRect(rectF, M, M, this.l7);
        canvas.drawRoundRect(rectF, M, M, this.x7);
    }

    public final boolean G7() {
        mw1 mw1Var = this.C9;
        if (mw1Var != null && mw1Var.w()) {
            return true;
        }
        return false;
    }

    public final void G8(Integer num, Boolean bool) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic2;
        yx1 yx1Var;
        int i;
        int i2;
        TLRPC.TL_forumTopic g;
        if (num.intValue() != c()) {
            this.Cd = false;
            zo1 zo1Var = this.Wc;
            if (zo1Var != null) {
                cn.r(zo1Var);
                this.Wc.run();
                this.Wc = null;
            }
            iy1 iy1Var = this.Zc;
            if (iy1Var != null && num.intValue() == 0) {
                iy1Var.b(0, 0L);
            }
            imc imcVar = this.k2;
            long intValue = num.intValue();
            ArrayList m = pq7.v1(imcVar.e).m4.m(-imcVar.f);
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
                this.dc = SystemClock.uptimeMillis();
                this.L7 = bool.booleanValue();
                if (num.intValue() == 0) {
                    ub(c());
                } else if (c() == 0) {
                    ub(num.intValue());
                } else {
                    this.J7 = -1;
                }
                getConnectionsManager().cancelRequestsForGuid(this.classGuid);
                getMessagesStorage().k(this.classGuid);
                this.classGuid = ConnectionsManager.generateClassGuid();
                rb();
                this.B5 = null;
                this.Q7 = 0;
                this.G7 = false;
                this.H7 = true;
                this.e8 = true;
                this.f8 = 0;
                this.h8 = null;
                this.D6.clear();
                this.c = false;
                if (message != null && num.intValue() != 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new fi7(getCurrentAccount(), message, false, false));
                    yx1Var = this;
                    yx1Var.Yb(arrayList, this.e, tL_forumTopic2.id, tL_forumTopic2.read_inbox_max_id, tL_forumTopic2.read_outbox_max_id, tL_forumTopic2);
                } else {
                    yx1Var = this;
                    yx1Var.v4 = null;
                    yx1Var.t4 = null;
                    yx1Var.q4 = null;
                    yx1Var.J5 = null;
                    yx1Var.E4 = 0;
                    yx1Var.F4 = 0;
                    yx1Var.G4 = 0;
                    yx1Var.w4 = 0L;
                    yx1Var.x4 = 0;
                    yx1Var.y4 = null;
                    yx1Var.B4 = false;
                    yx1Var.z4 = false;
                }
                gw1 gw1Var = yx1Var.H0;
                if (gw1Var != null) {
                    if (gw1Var.M >= 0 && !gw1Var.I()) {
                        gw1 gw1Var2 = yx1Var.H0;
                        gw1Var2.s(gw1Var2.M);
                    } else {
                        gw1 gw1Var3 = yx1Var.H0;
                        if (gw1Var3.M < 0 && gw1Var3.I()) {
                            yx1Var.H0.i(0);
                        }
                    }
                    yx1Var.H0.O();
                }
                yx1Var.U6();
                yx1Var.Kd(true);
                yx1Var.t1.n(true);
                if (tL_forumTopic2 != null) {
                    yx1Var.Qd();
                } else {
                    yx1Var.t1.b();
                }
                yx1Var.k2.setCurrentTopic(yx1Var.c());
                yx1Var.Nd(true);
                yx1Var.bd(true);
                yx1Var.getMessagesController().c5(-yx1Var.a(), yx1Var.c());
                yx1Var.gb();
                yx1Var.K7(true);
                yx1Var.J7(true);
                yx1Var.N4(true, true);
                if (yx1Var.e0 != null) {
                    if (!uwc.w(yx1Var.f)) {
                        yx1Var.e0.Q0(false);
                    }
                    yx1Var.e0.F2(true);
                }
                if (tL_forumTopic2 != null) {
                    yx1Var.getMessagesController().m4.l(yx1Var.p6, tL_forumTopic2.id);
                    i = tL_forumTopic2.unread_reactions_count;
                } else {
                    i = 0;
                }
                yx1Var.E1 = i;
                if (tL_forumTopic2 != null) {
                    i2 = tL_forumTopic2.unread_poll_votes_count;
                } else {
                    i2 = 0;
                }
                yx1Var.F1 = i2;
                yx1Var.xd(false);
                yx1Var.wd(false);
                yx1Var.Od();
                px1 px1Var = yx1Var.Dd;
                if (px1Var != null && yx1Var.actionBar.r0) {
                    px1Var.k(null);
                }
                if (uwc.w(yx1Var.f)) {
                    yx1Var.getMediaDataController().M0(dt7.a(yx1Var.p6, num.intValue()), true);
                }
            }
        }
    }

    public final void G9() {
        pq7 messagesController = getMessagesController();
        long j = this.p6;
        long j2 = this.h7;
        int i = this.classGuid;
        int i2 = this.k4;
        long j3 = this.w4;
        int i3 = this.G4;
        int i4 = this.r6;
        this.r6 = i4 + 1;
        messagesController.k3(j, j2, false, 30, 0, 0, true, 0, i, 0, i2, j3, i3, i4, this.B4);
    }

    public final void Ga(int i, boolean z) {
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && hx5Var.getLastFragment() == this) {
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
            yx1 yx1Var = new yx1(bundle);
            if (this.B4) {
                px4.a(yx1Var, dt7.a(a(), c()));
            }
            yx1Var.v9 = new rt1(this);
            presentFragment(yx1Var, false);
        }
    }

    public final void Gb(TLRPC.BotInlineResult botInlineResult, boolean z, int i, long j) {
        long j2;
        String str;
        du1 du1Var = this.b2;
        if (du1Var == null) {
            return;
        }
        TLRPC.User user = du1Var.getAdapter().A0;
        if (user != null) {
            j2 = user.id;
        } else {
            j2 = 0;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("id", botInlineResult.id);
        hashMap.put("query_id", String.valueOf(botInlineResult.query_id));
        hashMap.put("bot", String.valueOf(j2));
        TLRPC.User user2 = this.b2.getAdapter().A0;
        if (user2 == null) {
            str = "";
        } else {
            str = user2.username;
        }
        hashMap.put("bot_name", str);
        k5 accountInstance = getAccountInstance();
        long j3 = this.p6;
        fi7 fi7Var = this.J5;
        fi7 fi7Var2 = this.q4;
        eqa.R(i, j3, j, q7(), accountInstance, this.H5, fi7Var, fi7Var2, e7(), hashMap, botInlineResult, null, this, z);
        this.e0.setFieldText("");
        J7(false);
        getMediaDataController().x0(j2, false);
    }

    public final void Gc(View view, CharSequence charSequence, boolean z) {
        ws5 ws5Var;
        if (getParentActivity() != null && this.fragmentView != null) {
            if (z || ((ws5Var = this.F2) != null && ws5Var.c0)) {
                this.F2.v(cn.W2(xo6.a0("SlowModeHint", null, 2131744835, charSequence)));
                if (z) {
                    this.F2.A(view, true);
                }
            }
        }
    }

    public final void Gd() {
        lu1 lu1Var;
        if (this.X != null) {
            this.L0.setBackground(null);
            this.L0.setOnClickListener(null);
            boolean z = true;
            if (this.k4 == 3 && l7() == 2666000) {
                this.L0.setText(xo6.M0(2131753836, null));
                this.X.setVisibility(0);
                this.b2.setVisibility(8);
                this.b2.setTag(null);
                od();
                izb izbVar = this.w1;
                if (izbVar != null) {
                    izbVar.f();
                }
            } else {
                TLRPC.Chat chat = this.e;
                if (chat != null && !hh2.n(chat)) {
                    TLRPC.Chat chat2 = this.e;
                    if (!hh2.p(chat2) && !hh2.u(chat2) && !hh2.s(chat2) && !hh2.v(chat2) && !hh2.l(chat2) && !hh2.o(chat2) && !hh2.t(chat2)) {
                        TLRPC.Chat chat3 = this.e;
                        if (!chat3.gigagroup && (!hh2.T(chat3) || this.e.megagroup)) {
                            TLRPC.Chat chat4 = this.e;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights = chat4.default_banned_rights;
                            if (tL_chatBannedRights != null && tL_chatBannedRights.send_messages) {
                                if (hh2.s0(chat4)) {
                                    Drawable mutate = getParentActivity().getDrawable(2131231133).mutate();
                                    int i = l8c.xi;
                                    mutate.setTint(getThemedColor(i));
                                    this.U0 = mutate;
                                    this.R0 = getThemedColor(i);
                                    mutate.setBounds(0, 0, cn.M(14.0f), cn.M(14.0f));
                                    sr2 sr2Var = new sr2(null, mutate, cn.M(-6.0f), cn.M(-6.0f));
                                    int M = cn.M(14.0f);
                                    int M2 = cn.M(14.0f);
                                    sr2Var.e = M;
                                    sr2Var.f = M2;
                                    int M3 = cn.M(14.0f);
                                    int M4 = cn.M(14.0f);
                                    sr2Var.h = M3;
                                    sr2Var.n = M4;
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ".concat(xo6.M0(2131753536, null)));
                                    spannableStringBuilder.setSpan(new fx4(i, getResourceProvider()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.setSpan(new ImageSpan(sr2Var, 1), 0, 1, 33);
                                    TextView textView = this.L0;
                                    int i2 = l8c.c6;
                                    n9c.R(textView, l8c.e0(0, l8c.v0(null, i2, false)), null, n9c.M(i2), null);
                                    this.L0.setText(spannableStringBuilder);
                                    this.L0.setOnClickListener(new no1(this, (byte) 1));
                                } else {
                                    this.L0.setText(xo6.M0(2131749190, null));
                                }
                            } else {
                                boolean F1 = cn.F1(chat4.banned_rights);
                                TextView textView2 = this.L0;
                                if (F1) {
                                    textView2.setText(xo6.M0(2131745150, null));
                                } else {
                                    textView2.setText(xo6.a0("SendMessageRestricted", null, 2131745151, xo6.v(this.e.banned_rights.until_date)));
                                }
                            }
                            this.X.setVisibility(0);
                            this.b2.setVisibility(8);
                            this.b2.setTag(null);
                            od();
                            izb izbVar2 = this.w1;
                            if (izbVar2 != null) {
                                izbVar2.f();
                            }
                        }
                    }
                }
                a6(false);
                TLRPC.EncryptedChat encryptedChat = this.h;
                if (encryptedChat != null && this.r1 != null) {
                    if (encryptedChat instanceof TLRPC.TL_encryptedChatRequested) {
                        this.L0.setText(xo6.M0(2131751052, null));
                        this.X.setVisibility(0);
                        this.e0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatWaiting) {
                        dg9.r("AwaitingEncryption", null, 2131753711, new Object[]{y50.k(new StringBuilder("<b>"), this.f.first_name, "</b>")}, this.L0);
                        this.X.setVisibility(0);
                        this.e0.setVisibility(4);
                    } else if (encryptedChat instanceof TLRPC.TL_encryptedChatDiscarded) {
                        this.L0.setText(xo6.M0(2131751051, null));
                        this.X.setVisibility(0);
                        this.e0.setVisibility(4);
                        this.e0.setFieldText("");
                        getMediaDataController().G(this.p6, this.w4, false);
                    } else {
                        if (encryptedChat instanceof TLRPC.TL_encryptedChat) {
                            this.X.setVisibility(4);
                            if (!this.inPreviewMode && !this.xb && this.k4 != 3) {
                                this.e0.setVisibility(0);
                            }
                        }
                        z = false;
                    }
                    o5();
                    X4(false);
                } else {
                    this.X.setVisibility(4);
                    if (this.w1 != null && (lu1Var = this.e0) != null && lu1Var.O0()) {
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
                    cn.x1(getParentActivity().getCurrentFocus());
                }
            }
        }
    }

    @Override
    public final i6b H() {
        return this.q1;
    }

    public final void H4() {
        if (getParentLayout() == null) {
            return;
        }
        zf0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, null, this.p6, this.db, this.cb);
    }

    public final void H5() {
        int i;
        float f = this.Qd.e;
        hr5 hr5Var = this.M1;
        int i2 = 8;
        if (hr5Var != null) {
            hr5Var.setAlpha(f);
            hr5 hr5Var2 = this.M1;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            hr5Var2.setVisibility(i);
        }
        ew ewVar = this.e4;
        if (ewVar != null) {
            float f2 = 1.0f - f;
            ewVar.setAlpha(f2);
            ew ewVar2 = this.e4;
            if (f2 > 0.0f) {
                i2 = 0;
            }
            ewVar2.setVisibility(i2);
        }
    }

    public final void H6(Canvas canvas) {
        float f;
        t7 v7 = v7();
        if (v7 == null) {
            return;
        }
        View view = (View) v7.getParent();
        float x = this.actionBar.getX();
        jlc jlcVar = this.r0;
        if (jlcVar != null) {
            f = jlcVar.getProgress() * this.r0.getContentWidth();
        } else {
            f = 0.0f;
        }
        float x2 = (v7.getX() + (view.getX() + (x - f))) - this.r0.getX();
        float y = (v7.getY() + (view.getY() + this.actionBar.getY())) - this.r0.getY();
        Paint paint = this.cc;
        if (paint == null) {
            paint = new Paint(1);
            this.cc = paint;
        }
        paint.setColor(l8c.q1(this.r0.getProgress(), getThemedColor(l8c.X5)));
        canvas.drawCircle((v7.getWidth() / 2.0f) + x2, (v7.getHeight() / 2.0f) + y, cn.M(23.0f), this.cc);
        canvas.save();
        canvas.translate(x2, y);
        v7.draw(canvas);
        canvas.restore();
    }

    public final void H7() {
        t04 editField;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (aVar.D()) {
                this.Rd.s(5, false, true);
                this.actionBar.C();
            } else {
                return;
            }
        }
        this.w6 = 0;
        this.z6 = 0;
        this.x6 = 0;
        this.B6 = 0;
        this.C6 = 0;
        this.A6 = 0;
        lu1 lu1Var = this.e0;
        if (lu1Var != null && (editField = lu1Var.getEditField()) != null) {
            if (this.e0.getVisibility() == 0) {
                editField.requestFocus();
            }
            editField.setAllowDrawCursor(true);
        }
        mw1 mw1Var = this.C9;
        if (mw1Var != null) {
            mw1Var.e(true);
            SparseArray sparseArray = this.C9.p0;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            }
            sparseArray.clear();
        }
        pv1 pv1Var = this.M9;
        if (pv1Var != null) {
            cn.r(pv1Var.L);
            pv1Var.a();
        }
        lu1 lu1Var2 = this.e0;
        if (lu1Var2 != null) {
            lu1Var2.e0 = false;
        }
        this.N9 = false;
        if (this.ec != null) {
            P7();
        }
    }

    public final void H8(Long l, Boolean bool) {
        int i;
        int i2;
        if (l.longValue() != c()) {
            this.dc = SystemClock.uptimeMillis();
            this.L7 = bool.booleanValue();
            if (l.longValue() == 0) {
                ub(c());
            } else if (c() == 0) {
                ub(l.longValue());
            } else {
                this.J7 = -1;
            }
            getConnectionsManager().cancelRequestsForGuid(this.classGuid);
            getMessagesStorage().k(this.classGuid);
            this.classGuid = ConnectionsManager.generateClassGuid();
            rb();
            this.B5 = null;
            this.Q7 = 0;
            this.G7 = false;
            this.H7 = true;
            this.e8 = true;
            this.f8 = 0;
            this.h8 = null;
            this.D6.clear();
            this.w4 = l.longValue();
            TLRPC.TL_forumTopic g = getMessagesController().m4.g(-a(), l.longValue());
            if (l.longValue() != 0 && g != null) {
                int i3 = g.read_inbox_max_id;
                this.E4 = i3;
                this.F4 = g.read_outbox_max_id;
                this.G4 = Math.max(1, i3);
                getMessagesController().m4.l(this.p6, km3.n(g.from_id));
            } else {
                this.v4 = null;
                this.t4 = null;
                this.q4 = null;
                this.J5 = null;
                this.E4 = 0;
                this.F4 = 0;
                this.G4 = 0;
                this.w4 = 0L;
                this.x4 = 0;
                this.y4 = null;
                this.B4 = false;
                this.z4 = false;
            }
            U6();
            Kd(true);
            this.t1.n(true);
            this.t1.b();
            this.k2.setCurrentTopic(l.longValue());
            Nd(true);
            bd(true);
            getMessagesController().c5(-a(), c());
            L7(true);
            J7(true);
            lu1 lu1Var = this.e0;
            if (lu1Var != null) {
                lu1Var.Q0(false);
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
            xd(false);
            wd(false);
            Od();
            px1 px1Var = this.Dd;
            if (px1Var != null && this.actionBar.r0) {
                px1Var.k(null);
            }
        }
    }

    public final void H9(int i, Boolean bool, TLRPC.WebPage webPage, TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview) {
        fi7 fi7Var;
        fi7 fi7Var2;
        if (this.sc != i) {
            return;
        }
        if (bool.booleanValue()) {
            this.c6 = webPage;
            String str = tLMethod_messages_getWebPagePreview.message;
            webPage.display_url = str;
            if (!(webPage instanceof TLRPC.TL_webPage) && !(webPage instanceof TLRPC.TL_webPagePending)) {
                this.c6 = null;
                ji7 ji7Var = this.B5;
                if (ji7Var != null) {
                    int i2 = this.currentAccount;
                    CharSequence fieldText = this.e0.getFieldText();
                    fi7 fi7Var3 = this.J5;
                    if (fi7Var3 == this.q4) {
                        fi7Var2 = null;
                    } else {
                        fi7Var2 = fi7Var3;
                    }
                    ji7Var.e(i2, null, fieldText, fi7Var2, this.H5, this.L5);
                }
                K6();
                return;
            }
            boolean z = webPage instanceof TLRPC.TL_webPagePending;
            if (z) {
                this.e6 = str;
            }
            if (this.h != null && z) {
                webPage.url = str;
            }
            ji7 ji7Var2 = this.B5;
            if (ji7Var2 != null) {
                int i3 = this.currentAccount;
                CharSequence fieldText2 = this.e0.getFieldText();
                fi7 fi7Var4 = this.J5;
                if (fi7Var4 == this.q4) {
                    fi7Var = null;
                } else {
                    fi7Var = fi7Var4;
                }
                ji7Var2.e(i3, null, fieldText2, fi7Var, this.H5, this.L5);
            }
            rc(true, this.c6, false);
            return;
        }
        this.c6 = null;
        K6();
    }

    public final void Ha(TLRPC.Chat chat) {
        boolean z;
        ws5 ws5Var = this.O1;
        if (ws5Var != null && ws5Var.c0) {
            ws5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ws5 ws5Var2 = this.P1;
        if (ws5Var2 != null && ws5Var2.c0) {
            ws5Var2.f(true);
            z = true;
        }
        if (z) {
            cn.h3(new dl1(this, chat, (byte) 16), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Pd.a(true, true);
            t7 t7Var = this.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            rv2 rv2Var = this.j0;
            if (rv2Var != null) {
                rv2Var.b(false);
            }
            t7 t7Var2 = this.o0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.t0;
            if (t7Var3 != null && this.sa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.u0;
            if (r6Var2 != null && this.ta) {
                r6Var2.e(8);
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
            Bd(0, 0, -1);
            bd(false);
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
            this.sd = true;
            this.o5 = false;
            t7Var6.G(false);
            this.sd = false;
        }
        Cb(chat, null);
        ud(0, true);
    }

    public final void Hb(ClipData clipData, boolean z, int i) {
        int i2 = 0;
        if (this.L5 != null) {
            while (i2 < clipData.getItemCount()) {
                Uri uri = clipData.getItemAt(i2).getUri();
                if (uri != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(uri);
                    Mb(i, arrayList, z);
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
        Mb(i, arrayList2, z);
    }

    public final void Hc(uk7 uk7Var) {
        if (this.L5 == null) {
            return;
        }
        new tk7(getParentActivity(), this.currentAccount, this.p6, uk7Var, this, getResourceProvider(), 0, new io1(this, (byte) 9)).show();
    }

    public final void Hd() {
        boolean z;
        int i;
        int i2;
        xh7 xh7Var;
        int i3 = (a() > getUserConfig().e() ? 1 : (a() == getUserConfig().e() ? 0 : -1));
        SparseArray[] sparseArrayArr = this.s6;
        if (i3 == 0) {
            ArrayList<fi7> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < sparseArrayArr.length; i4++) {
                for (int i5 = 0; i5 < sparseArrayArr[i4].size(); i5++) {
                    fi7 fi7Var = (fi7) sparseArrayArr[i4].valueAt(i5);
                    if (fi7Var.J2()) {
                        ai7 A7 = A7(fi7Var);
                        if (A7 != null) {
                            xh7Var = A7.e(fi7Var);
                        } else {
                            xh7Var = null;
                        }
                        if (xh7Var != null) {
                            if (!xh7Var.h) {
                            }
                        }
                    }
                    arrayList.add(fi7Var);
                }
            }
            dv1 dv1Var = this.ec;
            if (dv1Var != null) {
                dv1Var.setSelectedReactionsInclusive(arrayList);
                boolean isEmpty = this.ec.getSelectedReactions().isEmpty();
                z = !isEmpty;
                dv1 dv1Var2 = this.ec;
                if (isEmpty) {
                    i2 = 2131745431;
                } else {
                    i2 = 2131745430;
                }
                dv1Var2.setHint(xo6.M0(i2, null));
                cn.h3(new d10(this, (byte) 4), 120L);
            } else {
                z = !bm9.f(arrayList).isEmpty();
            }
            t7 i6 = this.actionBar.u(null).i(28);
            if (i6 != null) {
                if (z) {
                    i = 2131231911;
                } else {
                    i = 2131231913;
                }
                yj9 yj9Var = i6.y;
                if (yj9Var != null && i6.H != i) {
                    i6.H = i;
                    cn.P3(yj9Var, i);
                }
            }
        }
        if (this.Ga != null) {
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = sparseArrayArr[0];
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                arrayList2.add((fi7) sparseArray.valueAt(i7));
            }
            SparseArray sparseArray2 = sparseArrayArr[1];
            for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                arrayList2.add((fi7) sparseArray2.valueAt(i8));
            }
            this.Ga.setSelectedMessages(arrayList2);
        }
    }

    @Override
    public final List I() {
        String M0;
        ArrayList arrayList = new ArrayList();
        if (hh2.T(this.e)) {
            arrayList.add(new zt4(xo6.M0(2131751535, null)));
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    M0 = xo6.M0(2131751532, null);
                } else {
                    M0 = xo6.M0(2131751533, null);
                }
            } else {
                M0 = xo6.M0(2131751534, null);
            }
            arrayList.add(new zt4(xo6.a0(null, null, 2131751531, M0), new hq1(this, (byte) 8)));
            arrayList.add(new zt4(xo6.M0(2131751530, null), new hq1(this, (byte) 9)));
        }
        if (this.f == null) {
            arrayList.add(new zt4(xo6.M0(2131751540, null)));
            arrayList.add(new zt4(xo6.M0(2131751539, null), 0.0f, 255.0f, new ro("", (byte) 6)));
            arrayList.add(new zt4(xo6.M0(2131751538, null), 1.0f, 10.0f, new n40(this)));
        }
        return arrayList;
    }

    public final void I4(fi7 fi7Var, boolean z) {
        J4(fi7Var, z, true);
    }

    public final void I5() {
        if (this.q1 == null) {
            return;
        }
        this.Id = Q4(false);
        this.Jd = Q4(true);
        this.Y.setInputBubbleHeight(this.Id);
        sd();
        ad();
        E5();
        B5();
        G5();
        F5();
    }

    public final void I6() {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        fi7 fi7Var = this.L5;
        if (fi7Var != null && (message = fi7Var.k) != null && (messageMedia = message.media) != null) {
            messageMedia.manual = false;
        }
    }

    public final void I7() {
        if (getUserConfig().p()) {
            d61.b0(this).c(xo6.M0(2131754481, null)).j();
            getMessagesController().n0(true);
            hb(this.z5);
            jb(this.z5);
            return;
        }
        showDialog(new z19((e) this, 3, true));
    }

    public final void I8(int i) {
        this.actionBar.setSubtitle(xo6.G(i, "messages", new Object[0]));
    }

    public final void I9(CharSequence charSequence, pq7 pq7Var, boolean z) {
        boolean z2;
        String str;
        String charSequence2;
        ntc[] ntcVarArr;
        if (this.b6 != 0) {
            getConnectionsManager().cancelRequest(this.b6, true);
            this.b6 = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = null;
        try {
            Matcher matcher = cn.S.matcher(charSequence);
            while (matcher.find()) {
                if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                }
            }
            if ((charSequence instanceof Spannable) && (ntcVarArr = (ntc[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), ntc.class)) != null && ntcVarArr.length > 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                for (ntc ntcVar : ntcVarArr) {
                    arrayList.add(ntcVar.getURL());
                }
            }
            if (arrayList != null && this.d6 != null && arrayList.size() == this.d6.size()) {
                boolean z3 = true;
                for (int i = 0; i < arrayList.size(); i++) {
                    if (!TextUtils.equals((CharSequence) arrayList.get(i), (CharSequence) this.d6.get(i))) {
                        z3 = false;
                    }
                }
                if (z3 && !z2) {
                    return;
                }
            }
            this.d6 = arrayList;
        } catch (Exception e) {
            tk4.g(e, true);
            String lowerCase = charSequence.toString().toLowerCase();
            if (charSequence.length() >= 13 && (lowerCase.contains("http://") || lowerCase.contains("https://"))) {
                str = charSequence;
            } else {
                cn.g3(new hq1(this, (byte) 7));
                return;
            }
        }
        if (arrayList == null) {
            cn.g3(new hq1(this, (byte) 6));
            return;
        }
        str = TextUtils.join(" ", arrayList);
        if (arrayList != null && !arrayList.isEmpty()) {
            ((CharSequence) arrayList.get(0)).toString();
        }
        if (this.h != null && pq7Var.E2 == 2) {
            cn.g3(new ip1(this, pq7Var, charSequence, z));
            return;
        }
        TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
        if (str instanceof String) {
            charSequence2 = str;
            tLMethod_messages_getWebPagePreview.message = charSequence2;
        } else {
            charSequence2 = str.toString();
            tLMethod_messages_getWebPagePreview.message = charSequence2;
        }
        TLRPC.WebPage webPage = this.c6;
        if (webPage == null || !charSequence2.equals(webPage.displayedText)) {
            int i2 = this.sc + 1;
            this.sc = i2;
            nq1 nq1Var = new nq1(this, i2, tLMethod_messages_getWebPagePreview, (byte) 0);
            HashMap hashMap = this.tc;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.tc = hashMap;
            }
            TLRPC.WebPage webPage2 = (TLRPC.WebPage) hashMap.get(tLMethod_messages_getWebPagePreview.message);
            if (webPage2 != null) {
                nq1Var.a(Boolean.TRUE, webPage2);
                return;
            }
            o oVar = new o(this, tLMethod_messages_getWebPagePreview, nq1Var, (byte) 6);
            if (this.b6 != 0) {
                getConnectionsManager().cancelRequest(this.b6, true);
            }
            this.b6 = getConnectionsManager().sendRequestTyped(tLMethod_messages_getWebPagePreview, new oc((byte) 0), new ej2(this, oVar, (byte) 7));
            getConnectionsManager().bindRequestToGuid(this.b6, this.classGuid);
        }
    }

    public final void Ia(String str) {
        boolean z;
        boolean z2;
        String str2;
        int i;
        t7 t7Var;
        int i2;
        ws5 ws5Var = this.O1;
        if (ws5Var != null && ws5Var.c0) {
            ws5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ws5 ws5Var2 = this.P1;
        if (ws5Var2 != null && ws5Var2.c0) {
            ws5Var2.f(true);
            z = true;
        }
        if (z) {
            cn.h3(new jo1(this, str, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Pd.a(true, true);
            t7 t7Var2 = this.n0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var = this.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            rv2 rv2Var = this.j0;
            if (rv2Var != null) {
                rv2Var.b(false);
            }
            if ((this.w4 == 0 || (i2 = this.k4) == 3 || i2 == 8) && (t7Var = this.o0) != null) {
                t7Var.setVisibility(0);
            }
            t7 t7Var3 = this.t0;
            if (t7Var3 != null && this.sa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.u0;
            if (r6Var2 != null && this.ta) {
                r6Var2.e(8);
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
            Bd(0, 0, -1);
            bd(false);
        }
        if ((this.w4 == 0 || this.B4 || (i = this.k4) == 3 || i == 8) && !uwc.B(this.f)) {
            if (str == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o5 = z2;
            t7 t7Var6 = this.o0;
            if (t7Var6 != null) {
                t7Var6.G(z2);
            }
        }
        t7 t7Var7 = this.o0;
        if (t7Var7 != null) {
            t7Var7.P(str, false);
        }
        x57 mediaDataController = getMediaDataController();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.M3 = str2;
        mediaDataController.b2(str2, this.p6, this.h7, this.classGuid, 0, this.w4, false, this.H3, this.I3, !TextUtils.isEmpty(str), this.J3);
        ud(0, true);
    }

    public final void Ib(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        long j2;
        if (x5()) {
            if (!TextUtils.isEmpty(str)) {
                cqa b = cqa.b(str, this.p6, null, null, null, true, null, null, null, true, 0, 0, null, false);
                b.K = e7();
                b.Q = j;
                b.L = z2;
                b.S = 0L;
                b.T = q7();
                b.V = this.C5;
                eqa.B(this.currentAccount).q0(b);
                j2 = 0;
            } else {
                j2 = j;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                cqa g = cqa.g((TLRPC.User) obj, this.p6, null, null, null, null, z, i, 0);
                g.K = e7();
                g.Q = j2;
                g.L = z2;
                g.S = 0L;
                g.T = q7();
                g.V = this.C5;
                getSendMessagesHelper().q0(g);
                j2 = 0;
            }
            K4();
        }
    }

    public final void Ic() {
        int i;
        if (a() == getUserConfig().e() && getUserConfig().p() && this.ec == null) {
            dv1 dv1Var = new dv1(this, this, getParentActivity(), this.currentAccount, this.Ma);
            this.ec = dv1Var;
            dv1Var.setPadding(cn.M(4.0f), cn.M(24.0f), cn.M(4.0f), cn.M(0.0f));
            this.ec.setDelegate(new ev1(this));
            this.ec.setTop(true);
            int i2 = 0;
            this.ec.setClipChildren(false);
            this.ec.setClipToPadding(false);
            this.ec.setVisibility(0);
            dv1 dv1Var2 = this.ec;
            if (dv1Var2.getSelectedReactions().isEmpty()) {
                i = 2131745431;
            } else {
                i = 2131745430;
            }
            dv1Var2.setHint(xo6.M0(i, null));
            this.q1.addView(this.ec, mgf.d(-2, 92.5f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
            this.ec.m(null, null, true);
            this.ec.setTranslationY(-cn.M(12.0f));
            this.ec.setScaleY(0.4f);
            this.ec.setScaleX(0.4f);
            this.ec.animate().scaleY(1.0f).scaleX(1.0f).translationY(0.0f).setDuration(420L).setInterpolator(m93.h).start();
            Hd();
            dv1 dv1Var3 = this.ec;
            float f = this.ba;
            wu1 wu1Var = this.H1;
            if (wu1Var != null) {
                i2 = wu1Var.getCurrentHeight();
            }
            dv1Var3.setTranslationY(f + i2);
        }
    }

    public final void Id() {
        b32 b32Var;
        r6 r6Var;
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            if (this.k4 != 1 && !this.z4 && !m8()) {
                b32Var = null;
            } else {
                b32Var = this.C1;
            }
            lu1Var.setSideButtonsForAttach(b32Var);
            boolean m8 = m8();
            if (this.bc != m8) {
                this.bc = m8;
                t7 t7Var = this.n0;
                if ((t7Var != null && t7Var.getVisibility() == 0) || ((r6Var = this.k0) != null && r6Var.l == 0)) {
                    org.telegram.ui.ActionBar.a aVar = this.actionBar;
                    if (!aVar.r0 && !aVar.D()) {
                        if (this.e0.O0() && TextUtils.isEmpty(this.e0.getSlowModeTimer()) && !m8()) {
                            r6 r6Var2 = this.k0;
                            if (r6Var2 != null) {
                                r6Var2.e(0);
                            }
                            t7 t7Var2 = this.n0;
                            if (t7Var2 != null) {
                                t7Var2.setVisibility(8);
                            }
                            rv2 rv2Var = this.j0;
                            if (rv2Var != null) {
                                rv2Var.b(true);
                            }
                        } else {
                            r6 r6Var3 = this.k0;
                            if (r6Var3 != null) {
                                r6Var3.e(8);
                            }
                            t7 t7Var3 = this.n0;
                            if (t7Var3 != null) {
                                t7Var3.setVisibility(0);
                            }
                            rv2 rv2Var2 = this.j0;
                            if (rv2Var2 != null) {
                                rv2Var2.b(false);
                            }
                        }
                        qt1 qt1Var = this.t1;
                        if (qt1Var != null) {
                            qt1Var.o0 = false;
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean J() {
        return false;
    }

    public final void J4(defpackage.fi7 r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.J4(fi7, boolean, boolean):void");
    }

    public final void J5() {
        int i;
        yx1 yx1Var = this.La;
        if (yx1Var != null) {
            yx1Var.J5();
        }
        int M = cn.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.m + ((int) y7(cn.M(7.0f)));
        wu1 wu1Var = this.H1;
        if (wu1Var != null) {
            i = cn.M(wu1Var.I * 35.0f);
        } else {
            i = 0;
        }
        int M2 = cn.M(b7() * 43.0f) + M + i;
        int M3 = cn.M(60.0f) + ((int) this.w.d());
        ew ewVar = this.e4;
        if (ewVar != null) {
            ewVar.setPadding(0, M2, 0, M3);
        }
        hr5 hr5Var = this.M1;
        if (hr5Var != null) {
            hr5Var.e.setPadding(0, M2, 0, M3);
            hr5Var.d.setTranslationY((M2 - M3) / 2.0f);
        }
        me meVar = this.d4;
        if (meVar != null) {
            p22 p22Var = (p22) meVar.b;
            p22Var.setFadeZoneTop(M2);
            p22Var.setFadeZoneBottom(M3);
        }
        pt4 pt4Var = this.v2;
        if (pt4Var != null) {
            pt4Var.setTranslationY(M2);
        }
        omb ombVar = this.w2;
        if (ombVar != null) {
            ombVar.a.setTranslationY(((M2 - M3) / 2.0f) + cn.M(32.0f));
        }
    }

    public final jlc J6() {
        long c;
        boolean z;
        if (this.r0 == null && getParentActivity() != null && this.q1 != null) {
            jlc jlcVar = new jlc(getParentActivity(), this.currentAccount, a(), this.Ma, new av1(this));
            this.r0 = jlcVar;
            this.q1.addView(jlcVar, mgf.c(-1.0f, -1));
        }
        jlc jlcVar2 = this.r0;
        if (jlcVar2 != null) {
            if (j8()) {
                c = l7();
            } else {
                c = c();
            }
            jlcVar2.setCurrentTopic(c);
            jlc jlcVar3 = this.r0;
            if (this.n0 != null) {
                z = true;
            } else {
                z = false;
            }
            jlcVar3.setMenuAvailable(z);
        }
        return this.r0;
    }

    public final void J7(boolean z) {
        mc(false, null, null, null, true, 0, null, false, 0L, z);
    }

    public final void J8(int i) {
        if (i != 0) {
            cn.g3(new wo1(this, i, (byte) 6));
        } else {
            this.actionBar.setSubtitle(xo6.M0(2131747758, null));
        }
    }

    public final void J9(int i, fi7 fi7Var) {
        if (i == 1) {
            TLMethod_contacts_acceptContact tLMethod_contacts_acceptContact = new TLMethod_contacts_acceptContact();
            tLMethod_contacts_acceptContact.id = getMessagesController().t1(this.f);
            getConnectionsManager().sendRequest(tLMethod_contacts_acceptContact, new yp1(this, (byte) 2));
            return;
        }
        cqa g = cqa.g(getUserConfig().f(), this.p6, fi7Var, this.q4, null, null, true, 0, 0);
        g.K = e7();
        eqa.B(this.currentAccount).q0(g);
        if (this.k4 == 0) {
            ka(false);
        }
        J7(false);
    }

    public final void Ja(TLRPC.User user) {
        boolean z;
        ws5 ws5Var = this.O1;
        if (ws5Var != null && ws5Var.c0) {
            ws5Var.f(true);
            z = true;
        } else {
            z = false;
        }
        ws5 ws5Var2 = this.P1;
        if (ws5Var2 != null && ws5Var2.c0) {
            ws5Var2.f(true);
            z = true;
        }
        if (z) {
            cn.h3(new ar1(this, user, (byte) 1), 200L);
            return;
        }
        if (!this.actionBar.r0) {
            this.Pd.a(true, true);
            t7 t7Var = this.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = this.k0;
            if (r6Var != null) {
                r6Var.e(8);
            }
            rv2 rv2Var = this.j0;
            if (rv2Var != null) {
                rv2Var.b(false);
            }
            t7 t7Var2 = this.o0;
            if (t7Var2 != null) {
                t7Var2.setVisibility(0);
            }
            t7 t7Var3 = this.t0;
            if (t7Var3 != null && this.sa) {
                t7Var3.setVisibility(8);
            }
            r6 r6Var2 = this.u0;
            if (r6Var2 != null && this.ta) {
                r6Var2.e(8);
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
            Bd(0, 0, -1);
            bd(false);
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
            this.sd = true;
            this.o5 = false;
            t7Var6.G(false);
            this.sd = false;
        }
        Cb(null, user);
        ud(0, true);
    }

    public final void Jb(int i, ArrayList arrayList, boolean z, boolean z2) {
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
                a27 a27Var = (a27) obj;
                ?? obj2 = new Object();
                if (!a27Var.b && (str2 = a27Var.h) != null) {
                    obj2.c = str2;
                } else {
                    String str3 = a27Var.I;
                    if (str3 != null) {
                        obj2.c = str3;
                    }
                }
                obj2.e = a27Var.c;
                obj2.f = a27Var.g;
                obj2.p = a27Var.d();
                obj2.o = a27Var.b;
                obj2.q = a27Var.i();
                obj2.z = a27Var.m;
                obj2.A = a27Var.P;
                CharSequence charSequence = a27Var.a;
                if (charSequence != null) {
                    str = charSequence.toString();
                } else {
                    str = null;
                }
                obj2.d = str;
                obj2.i = a27Var.n;
                obj2.j = a27Var.r;
                obj2.h = a27Var.x;
                obj2.k = a27Var.s;
                obj2.r = a27Var.L;
                obj2.x = a27Var.c();
                arrayList2.add(obj2);
                a27Var.e();
            }
            M6(((dqa) arrayList2.get(0)).d, ((dqa) arrayList2.get(0)).i);
            eqa.W(getAccountInstance(), arrayList2, this.p6, this.J5, this.q4, null, this.H5, z2, true, null, null, z, i, 0, ((dqa) arrayList2.get(0)).t, null, e7(), 0L, false, 0L, q7(), this.C5, null, false);
            K4();
            lu1 lu1Var = this.e0;
            if (lu1Var != null) {
                lu1Var.setFieldText("");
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
            Ad(true);
        }
    }

    public final void Jc(fi7 fi7Var) {
        CharSequence charSequence;
        if (getParentActivity() != null && !getMessagesController().H2(fi7.E0(fi7Var.k))) {
            TLRPC.Message message = fi7Var.k;
            if (message == null || !message.noforwards) {
                ArrayList arrayList = fi7Var.C2;
                boolean z = false;
                if (arrayList != null && !arrayList.isEmpty()) {
                    charSequence = fi7Var.v;
                    if (fi7Var.C2.size() > 1) {
                        z = true;
                    }
                } else {
                    charSequence = fi7Var.z;
                }
                if (!z && charSequence != null) {
                    z = true;
                }
                if (z && yxa.H <= 2 && !this.N9 && this.O9 <= this.e0.getTop() - cn.M(60.0f)) {
                    this.N9 = true;
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    int i = yxa.H + 1;
                    yxa.H = i;
                    edit.putInt("textSelectionHintShows", i);
                    edit.apply();
                    if (this.M9 == null) {
                        pv1 pv1Var = new pv1(this, this.Ma, getParentActivity());
                        this.M9 = pv1Var;
                        this.q1.addView(pv1Var, mgf.d(-2, 56.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
                    }
                    this.M9.c();
                }
            }
        }
    }

    public final void Jd(boolean z, boolean z2) {
        boolean z3;
        fi7 fi7Var;
        boolean z4;
        float f;
        kcd kcdVar;
        if (this.fragmentView != null && !this.M5) {
            int childCount = this.E0.getChildCount();
            int i = 0;
            while (true) {
                if (i < childCount) {
                    View childAt = this.E0.getChildAt(i);
                    if (childAt instanceof fo1) {
                        fo1 fo1Var = (fo1) childAt;
                        fi7 messageObject = fo1Var.getMessageObject();
                        if (this.j8 != Integer.MAX_VALUE && messageObject != null && messageObject.i1() == this.j8 && (fo1Var instanceof sk2)) {
                            sk2 sk2Var = (sk2) fo1Var;
                            if (sk2Var.k0()) {
                                mcd mcdVar = sk2Var.H0;
                                if (!mcdVar.h0 && (mcdVar.e0 == 0 || (kcdVar = mcdVar.d0) == null || kcdVar.c())) {
                                    mcdVar.n();
                                    kcd kcdVar2 = mcdVar.d0;
                                    kcdVar2.v = 600L;
                                    kcdVar2.b = -1L;
                                    kcdVar2.c = -1L;
                                    mcdVar.e0 = SystemClock.elapsedRealtime();
                                    mcdVar.f0 = false;
                                    mcdVar.a.invalidate();
                                }
                            }
                        }
                    }
                    if (childAt instanceof eg2) {
                        eg2 eg2Var = (eg2) childAt;
                        fi7 messageObject2 = eg2Var.getMessageObject();
                        if (this.P8 != null && ((messageObject2.s4() || fi7.X4(messageObject2.k)) && !messageObject2.f5() && MediaController.x().H(messageObject2))) {
                            ImageReceiver photoImage = eg2Var.getPhotoImage();
                            this.P8.setTranslationX(eg2Var.getX() + photoImage.O0);
                            this.P8.setTranslationY((this.E0.getY() + ((eg2Var.getY() + eg2Var.getPaddingTop()) + photoImage.P0)) - this.P8.getTop());
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P8.getLayoutParams();
                            boolean s4 = messageObject2.s4();
                            ou1 ou1Var = this.P8;
                            float f2 = 1.0f;
                            if (s4) {
                                ou1Var.setTag(2131296593, null);
                                if (layoutParams.width != cn.f3(l8(), yxa.B0) || layoutParams.height != cn.f3(l8(), yxa.B0)) {
                                    int f3 = cn.f3(l8(), yxa.B0);
                                    layoutParams.height = f3;
                                    layoutParams.width = f3;
                                    this.R8.setResizeMode(0);
                                    this.P8.setLayoutParams(layoutParams);
                                }
                                float f32 = (cn.f3(l8(), yxa.B0) + (cn.x << 1)) / cn.f3(l8(), yxa.B0);
                                float f33 = eg2Var.getPhotoImage().Q0 / cn.f3(l8(), yxa.B0);
                                if (this.P8.getScaleX() != f33) {
                                    this.P8.invalidate();
                                    this.fragmentView.invalidate();
                                }
                                this.P8.setPivotX(0.0f);
                                this.P8.setPivotY(0.0f);
                                this.P8.setScaleX(f33);
                                this.P8.setScaleY(f33);
                                TLRPC.Document I0 = messageObject2.I0();
                                if (I0 != null && messageObject2.V1(m7a.a(I0.id)) != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                this.P8.setClipToOutline(!z4);
                                TextureView textureView = this.T8;
                                if (z4) {
                                    f = 1.0f;
                                } else {
                                    f = f32;
                                }
                                textureView.setScaleX(f);
                                TextureView textureView2 = this.T8;
                                if (!z4) {
                                    f2 = f32;
                                }
                                textureView2.setScaleY(f2);
                            } else {
                                ou1Var.setClipToOutline(true);
                                this.P8.setTag(2131296593, photoImage);
                                if (layoutParams.width != photoImage.Q0 || layoutParams.height != photoImage.R0) {
                                    this.R8.setResizeMode(3);
                                    layoutParams.width = (int) photoImage.Q0;
                                    layoutParams.height = (int) photoImage.R0;
                                    this.P8.setLayoutParams(layoutParams);
                                }
                                this.T8.setScaleX(1.0f);
                                this.T8.setScaleY(1.0f);
                            }
                            this.fragmentView.invalidate();
                            this.P8.invalidate();
                            z3 = true;
                        }
                    }
                    i++;
                } else {
                    z3 = false;
                    break;
                }
            }
            if (z && this.P8 != null && (fi7Var = MediaController.x().y0) != null && fi7Var.T == 0) {
                if (!z3) {
                    if (this.F3 && fi7.X4(fi7Var.k)) {
                        MediaController.x().l(true, true, false, false);
                        return;
                    }
                    this.P8.setTranslationY((-cn.f3(l8(), yxa.B0)) - 100);
                    this.fragmentView.invalidate();
                    if (fi7Var.s4() || fi7.X4(fi7Var.k)) {
                        if (!this.F3 && MediaController.x().L0 == null) {
                            if (z2) {
                                l(fi7Var.i1(), 0, false, 0, true, 0);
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
                if (!fi7Var.s4() && !this.U8) {
                    this.E0.invalidate();
                }
            }
        }
    }

    public final void K4() {
        this.C5 = null;
        if (this.w4 == 0 || this.B4) {
            if (this.B4) {
                this.J5 = this.q4;
            } else {
                this.J5 = null;
            }
            this.H5 = null;
            lu1 lu1Var = this.e0;
            if (lu1Var != null) {
                lu1Var.e2(null, null, null);
            }
        }
        J7(false);
        if (this.k4 == 0) {
            getMediaDataController().G(this.p6, this.w4, true);
        }
    }

    public final void K5() {
        int i;
        float f = (1.0f - this.Od.e) * (1.0f - this.Md.e);
        this.C1.setTranslationX((1.0f - f) * cn.M(80.0f));
        this.C1.setAlpha(f);
        b32 b32Var = this.C1;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        b32Var.setVisibility(i);
    }

    public final void K6() {
        hi7 hi7Var;
        uk7 uk7Var = this.C5;
        if (uk7Var != null) {
            qc(uk7Var);
            return;
        }
        TLRPC.WebPage webPage = this.c6;
        if (webPage != null) {
            rc(true, webPage, false);
            return;
        }
        nx1 nx1Var = this.H5;
        fi7 fi7Var = this.J5;
        if (nx1Var != null) {
            pc(fi7Var, nx1Var);
        } else if (fi7Var != null && fi7Var != this.q4) {
            oc(fi7Var);
        } else {
            ji7 ji7Var = this.B5;
            if (ji7Var != null && (hi7Var = ji7Var.b) != null) {
                nc(hi7Var.e);
                return;
            }
            fi7 fi7Var2 = this.L5;
            if (fi7Var2 != null) {
                lc(true, null, fi7Var2, null, null, true, 0, null, false, 0L, null, true);
            } else {
                rc(false, null, true);
            }
        }
    }

    public final void K7(boolean z) {
        if (this.q3.getTag() != null && !this.w3) {
            if (!this.C3 || this.y3) {
                this.q3.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.z3 = animatorSet;
                    animatorSet.setDuration(150L);
                    this.z3.playTogether(ObjectAnimator.ofFloat(this.q3, View.ALPHA, 0.0f));
                    this.z3.addListener(new es1(this, (byte) 6));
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

    public final void K8(TLObject tLObject) {
        if (tLObject instanceof TLRPC.messages_Messages) {
            if (!((TLRPC.messages_Messages) tLObject).messages.isEmpty()) {
                TLMethod_messages_getHistory tLMethod_messages_getHistory = new TLMethod_messages_getHistory();
                tLMethod_messages_getHistory.peer = getMessagesController().m1(this.p6);
                tLMethod_messages_getHistory.offset_date = this.T7 + 86400;
                tLMethod_messages_getHistory.limit = 1;
                getConnectionsManager().sendRequest(tLMethod_messages_getHistory, new ln(this, tLObject, (byte) 13));
                return;
            }
            this.actionBar.setSubtitle(xo6.M0(2131747758, null));
        }
    }

    public final void K9() {
        this.Ja = null;
        this.E0.setOnInterceptTouchListener(null);
        Qb(this.q1, true);
        oj2.e(this.currentAccount).a.clear();
    }

    public final void Ka(g76 g76Var) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) g76Var.H;
        yg2 yg2Var = new yg2(getParentActivity(), this.currentAccount, actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack(), false, new ab7(this, g76Var, false, (byte) 13), getResourceProvider());
        yg2Var.e(this.p6, c(), null);
        int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(yg2Var.f);
        g76Var.G0 = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(b);
    }

    public final ij2 Kb(fi7 fi7Var) {
        if (fi7Var != null && !fi7Var.Z3() && fi7Var.w4() && fi7Var.k.ttl == Integer.MAX_VALUE) {
            long T = getMessagesController().T(fi7Var.i1(), this.p6);
            fi7Var.I0 = true;
            if (fi7Var.a4() || (!fi7Var.r4() && !fi7Var.e5())) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(fi7Var);
                pd(arrayList, true);
            }
            return new ij2(this, T, fi7Var, (byte) 14);
        }
        return null;
    }

    public final void Kc(boolean z, boolean z2) {
        lu1 lu1Var;
        int i;
        if (getParentActivity() != null && this.fragmentView != null) {
            if ((!z || this.L2 != null) && this.k4 == 0 && (lu1Var = this.e0) != null && lu1Var.getAudioVideoButtonContainer() != null && this.e0.getAudioVideoButtonContainer().getVisibility() == 0 && !isInPreviewMode()) {
                ws5 ws5Var = this.L2;
                boolean z3 = false;
                if (ws5Var == null) {
                    int indexOfChild = this.q1.indexOfChild(this.Y);
                    if (indexOfChild != -1) {
                        ws5Var = D4(310.0f, 3, indexOfChild + 1, false);
                        this.L2 = ws5Var;
                    } else {
                        return;
                    }
                }
                if (z) {
                    ws5Var.f(true);
                    return;
                }
                lu1 lu1Var2 = this.e0;
                if (lu1Var2.W2 && !lu1Var2.V0()) {
                    z3 = true;
                }
                ws5 ws5Var2 = this.L2;
                if (z3) {
                    if (z2) {
                        i = 2131748929;
                    } else {
                        i = 2131748931;
                    }
                    ws5Var2.v(xo6.M0(i, null));
                } else {
                    ws5Var2.v(xo6.M0(2131748930, null));
                }
                this.L2.A(this.e0.getAudioVideoButtonContainer(), true);
            }
        }
    }

    public final void Kd(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.Kd(boolean):void");
    }

    @Override
    public final void L(final a27 a27Var, final n0d n0dVar, final boolean z, final int i, final boolean z2, long j) {
        if (a27Var == null) {
            return;
        }
        this.Ld.a(false, true);
        fi7 fi7Var = this.L5;
        if (fi7Var != null && fi7Var.D5() && !hh2.z(this.currentAccount, 24, fi7.E0(this.L5.k))) {
            uk7 uk7Var = this.C5;
            if (uk7Var == null) {
                uk7Var = uk7.b(this.L5.k.suggested_post);
            }
            if (!ygb.R(this.currentAccount, uk7Var.a)) {
                Hc(uk7Var);
                return;
            }
        }
        if (n0dVar != null && n0dVar.s) {
            xo1 xo1Var = new xo1(this, (byte) 16);
            this.M7 = xo1Var;
            cn.h3(xo1Var, 3000L);
        }
        M6(a27Var.a, a27Var.n);
        el.Y(this.currentAccount, a(), 1, new kyc() {
            @Override
            public final void a(Object obj) {
                Long l = (Long) obj;
                yx1 yx1Var = yx1.this;
                fi7 fi7Var2 = yx1Var.L5;
                a27 a27Var2 = a27Var;
                n0d n0dVar2 = n0dVar;
                boolean z3 = z;
                int i2 = i;
                boolean z4 = z2;
                if (fi7Var2 != null && fi7Var2.D5()) {
                    uk7 uk7Var2 = yx1Var.C5;
                    if (uk7Var2 == null) {
                        uk7Var2 = uk7.b(yx1Var.L5.k.suggested_post);
                    }
                    uk7 uk7Var3 = uk7Var2;
                    if (a27Var2.b) {
                        k5 accountInstance = yx1Var.getAccountInstance();
                        String str = a27Var2.I;
                        String str2 = a27Var2.g;
                        TLRPC.Photo photo = a27Var2.e;
                        long j2 = yx1Var.p6;
                        fi7 fi7Var3 = yx1Var.L5;
                        fi7 fi7Var4 = yx1Var.q4;
                        nx1 nx1Var = yx1Var.H5;
                        ArrayList arrayList = a27Var2.n;
                        int i3 = a27Var2.x;
                        boolean z5 = a27Var2.M;
                        CharSequence charSequence = a27Var2.a;
                        eqa.a0(i3, i2, j2, a27Var2.y, l.longValue(), yx1Var.q7(), accountInstance, nx1Var, fi7Var3, fi7Var4, null, uk7Var3, yx1Var.e7(), n0dVar2, charSequence, str, str2, arrayList, photo, null, z3, z4, z5);
                    } else if (a27Var2.h != null) {
                        eqa.Y(yx1Var.getAccountInstance(), a27Var2.h, a27Var2.c, null, yx1Var.p6, yx1Var.L5, yx1Var.q4, yx1Var.H5, a27Var2.n, a27Var2.r, null, a27Var2.x, null, n0dVar2, z3, i2, z4, a27Var2.a, yx1Var.e7(), a27Var2.y, l.longValue(), yx1Var.q7(), uk7Var3);
                    } else if (a27Var2.I != null) {
                        eqa.Y(yx1Var.getAccountInstance(), a27Var2.I, a27Var2.c, null, yx1Var.p6, yx1Var.L5, yx1Var.q4, yx1Var.H5, a27Var2.n, a27Var2.r, null, a27Var2.x, null, n0dVar2, z3, i2, z4, a27Var2.a, yx1Var.e7(), a27Var2.y, l.longValue(), yx1Var.q7(), uk7Var3);
                    }
                } else if (a27Var2.b) {
                    k5 accountInstance2 = yx1Var.getAccountInstance();
                    String str3 = a27Var2.I;
                    String str4 = a27Var2.g;
                    TLRPC.Photo photo2 = a27Var2.e;
                    long j3 = yx1Var.p6;
                    fi7 fi7Var5 = yx1Var.J5;
                    fi7 fi7Var6 = yx1Var.q4;
                    nx1 nx1Var2 = yx1Var.H5;
                    ArrayList arrayList2 = a27Var2.n;
                    int i4 = a27Var2.x;
                    fi7 fi7Var7 = yx1Var.L5;
                    boolean z6 = a27Var2.M;
                    CharSequence charSequence2 = a27Var2.a;
                    eqa.a0(i4, i2, j3, a27Var2.y, l.longValue(), yx1Var.q7(), accountInstance2, nx1Var2, fi7Var5, fi7Var6, fi7Var7, yx1Var.C5, yx1Var.e7(), n0dVar2, charSequence2, str3, str4, arrayList2, photo2, null, z3, z4, z6);
                } else if (a27Var2.h != null) {
                    eqa.Y(yx1Var.getAccountInstance(), a27Var2.h, a27Var2.c, null, yx1Var.p6, yx1Var.J5, yx1Var.q4, yx1Var.H5, a27Var2.n, a27Var2.r, null, a27Var2.x, yx1Var.L5, n0dVar2, z3, i2, z4, a27Var2.a, yx1Var.e7(), a27Var2.y, l.longValue(), yx1Var.q7(), yx1Var.C5);
                } else if (a27Var2.I != null) {
                    eqa.Y(yx1Var.getAccountInstance(), a27Var2.I, a27Var2.c, null, yx1Var.p6, yx1Var.J5, yx1Var.q4, yx1Var.H5, a27Var2.n, a27Var2.r, null, a27Var2.x, yx1Var.L5, n0dVar2, z3, i2, z4, a27Var2.a, yx1Var.e7(), a27Var2.y, l.longValue(), yx1Var.q7(), yx1Var.C5);
                }
                yx1Var.K4();
            }
        }, j);
    }

    public final void L4(fi7 fi7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ma, getParentActivity());
        String M0 = xo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
        if (fi7Var.D == 3) {
            efVar.X = xo6.M0(2131747744, null);
        } else {
            efVar.X = xo6.a0("NoHandleAppInstalled", null, 2131747771, fi7Var.I0().mime_type);
        }
        showDialog(efVar);
    }

    public final void L5() {
        yx1 yx1Var = this.La;
        if (yx1Var != null) {
            yx1Var.L5();
        }
        float f = 0.0f;
        if (!this.xb) {
            f = cn.M(1.0f) + this.actionBar.getMeasuredHeight() + 0.0f;
        }
        float y7 = y7(cn.M(7.0f)) + f;
        if (this.k2 != null) {
            y7 += z7(emc.a);
        }
        if (this.H1 != null) {
            y7 += cn.M(35.0f) * this.H1.I;
        }
        this.d0.setFadeZoneTop((int) ((b7() * cn.M(43.0f)) + y7));
    }

    public final void L7(boolean z) {
        if (this.r3.getTag() != null && !this.x3) {
            if (!this.D3 || this.y3) {
                this.r3.setTag(null);
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B3, 0.0f);
                    this.A3 = ofFloat;
                    ofFloat.setDuration(150L);
                    this.A3.addUpdateListener(new so1(this, (byte) 0));
                    this.A3.addListener(new es1(this, (byte) 8));
                    this.A3.setStartDelay(this.t3);
                    this.A3.start();
                } else {
                    ValueAnimator valueAnimator = this.A3;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.A3 = null;
                    }
                    this.B3 = 0.0f;
                    hd();
                }
                this.t3 = (short) 500;
            }
        }
    }

    public final wg2 L8(Context context) {
        yg2 yg2Var = new yg2(context, this.currentAccount, this.n0.getPopupLayout().getSwipeBack(), false, new st1(this), getResourceProvider());
        this.B1 = yg2Var;
        yg2Var.e(this.p6, c(), null);
        return this.B1.f;
    }

    public final void L9() {
        TLRPC.ChatFull chatFull = this.x8;
        if (chatFull != null && !this.M5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                SharedPreferences sharedPreferences = pq7.v1(this.currentAccount).c4;
                int i = sharedPreferences.getInt("group_convert_time", 0);
                boolean z = g41.a;
                int currentTime = getConnectionsManager().getCurrentTime();
                if (Math.abs(currentTime - i) >= 604800 && this.visibleDialog == null && getParentActivity() != null) {
                    sharedPreferences.edit().putInt("group_convert_time", currentTime).commit();
                    Activity parentActivity = getParentActivity();
                    ho1 ho1Var = new ho1(this, (byte) 13);
                    ho1 ho1Var2 = new ho1(this, (byte) 14);
                    Pattern pattern = el.a;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                    String z2 = cn.z2(null, 2131624054);
                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                    frameLayout.setClipToOutline(true);
                    frameLayout.setOutlineProvider(new tk((byte) 0));
                    View view = new View(parentActivity);
                    view.setBackground(new BitmapDrawable(r0c.e(cn.M(320.0f), cn.M(127.17949f), z2)));
                    frameLayout.addView(view, mgf.d(-1, -1.0f, 0, -1.0f, -1.0f, -1.0f, -1.0f));
                    ef efVar = alertDialog$Builder.a;
                    efVar.Z = frameLayout;
                    efVar.P0 = 0.3974359f;
                    efVar.V = xo6.M0(2131749220, null);
                    efVar.X = cn.W2(xo6.M0(2131749221, null));
                    alertDialog$Builder.j(xo6.M0(2131749222, null), ho1Var);
                    alertDialog$Builder.g(xo6.M0(2131752532, null), ho1Var2);
                    showDialog(efVar);
                }
            }
        }
    }

    public final void La(long j) {
        int i = 0;
        if (j < 0) {
            if (j == a()) {
                this.t1.e(true, false);
            } else if (getMessagesController().q2(j)) {
                showDialog(new qt2(this, -j, null, null));
            } else {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", -j);
                if (getMessagesController().C(bundle, this, null, null)) {
                    presentFragment(new yx1(bundle));
                }
            }
        } else if (j != getUserConfig().e()) {
            if (j == a()) {
                this.t1.e(true, false);
                return;
            }
            e m0 = nu0.m0(this.currentAccount, j);
            if (m0 != null) {
                presentFragment(m0);
                return;
            }
            Bundle i2 = yz6.i(j, "user_id");
            if (this.h != null && j == this.f.id) {
                i2.putLong("dialog_id", this.p6);
            }
            ProfileActivity profileActivity = new ProfileActivity(i2, null);
            TLRPC.User user = this.f;
            if (user != null && user.id == j) {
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

    public final hp1 Lb(fi7 fi7Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        if (fi7Var != null && !fi7Var.Z3() && fi7Var.w4()) {
            TLRPC.Message message = fi7Var.k;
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
                        getMessagesController().B3(this.p6, i2, fi7Var.k.random_id);
                        return null;
                    }
                    getMessagesController().C3(this.p6, fi7Var.i1(), null, i2, 0L, z2);
                    return null;
                }
                return new hp1(this, fi7Var, (byte) 7);
            }
        }
        return null;
    }

    public final boolean Lc(fi7 fi7Var) {
        if (this.k4 == 0 && fi7Var != null && fi7Var.n5()) {
            return true;
        }
        return false;
    }

    public final void Ld() {
        Md(false);
    }

    public final void M4() {
        long j;
        nh2 nh2Var = this.xa;
        if (nh2Var != null) {
            if (this.B4) {
                if (nh2Var.L != null) {
                    if (getParentLayout() != null) {
                        zf0.a(this, getParentLayout().getFragmentStack().indexOf(this), this.e, this.f, this.v4, this.p6, this.db, this.cb);
                    }
                    TLRPC.Chat chat = this.e;
                    TLRPC.TL_forumTopic tL_forumTopic = this.xa.L;
                    long j2 = this.p6;
                    int i = this.cb;
                    int i2 = this.db;
                    if (getParentLayout() != null) {
                        zf0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat, null, tL_forumTopic, j2, i, i2);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("dialog_folder_id", this.xa.a);
                    bundle.putInt("dialog_filter_id", this.xa.b);
                    bundle.putBoolean("pulled", true);
                    yx1 g = px4.g(this, -this.p6, this.xa.L, 0, bundle);
                    g.za = true;
                    ee = true;
                    presentFragment(g, true);
                    return;
                }
                return;
            }
            TLRPC.Chat chat2 = nh2Var.K;
            long j3 = 0;
            if (chat2 == null) {
                j = 0;
            } else {
                j = chat2.id;
            }
            if (j != 0) {
                H4();
                nh2 nh2Var2 = this.xa;
                TLRPC.Chat chat3 = nh2Var2.K;
                long j4 = nh2Var2.d0;
                int i3 = nh2Var2.a;
                int i4 = nh2Var2.b;
                if (getParentLayout() != null) {
                    zf0.a(this, getParentLayout().getFragmentStack().indexOf(this), chat3, null, null, j4, i3, i4);
                }
                Bundle bundle2 = new Bundle();
                TLRPC.Chat chat4 = this.xa.K;
                if (chat4 != null) {
                    j3 = chat4.id;
                }
                bundle2.putLong("chat_id", j3);
                bundle2.putInt("dialog_folder_id", this.xa.a);
                bundle2.putInt("dialog_filter_id", this.xa.b);
                bundle2.putBoolean("pulled", true);
                pq7.v1(this.currentAccount).c4.edit().remove("diditem" + this.xa.d0).apply();
                yx1 yx1Var = new yx1(bundle2);
                ArrayList arrayList = this.ic;
                if (arrayList != null && arrayList.size() > 1) {
                    ArrayList arrayList2 = this.ic;
                    yx1Var.ic = new ArrayList(arrayList2.subList(1, arrayList2.size()));
                }
                yx1Var.za = true;
                ee = true;
                presentFragment(yx1Var, true);
            }
        }
    }

    public final void M5() {
        if (this.f1 != null) {
            this.f1.setPadding(cn.M(7.0f) + ((int) ((1.0f - b7()) * (1.0f - this.Od.e) * u7())), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        }
    }

    public final void M6(CharSequence charSequence, ArrayList arrayList) {
        if (this.L5 != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            fi7 fi7Var = this.L5;
            if (!isEmpty) {
                fi7Var.y1 = charSequence;
                fi7Var.z1 = arrayList;
            } else if (fi7Var.R3()) {
                fi7 fi7Var2 = this.L5;
                fi7Var2.y1 = "";
                fi7Var2.z1 = new ArrayList();
            } else {
                lu1 lu1Var = this.e0;
                if (lu1Var != null) {
                    this.L5.y1 = lu1Var.getFieldText();
                    fi7 fi7Var3 = this.L5;
                    if (fi7Var3.y1 == null && !TextUtils.isEmpty(fi7Var3.k.message)) {
                        this.L5.y1 = "";
                    }
                }
            }
        }
    }

    public final void M7(boolean z) {
        if (!z) {
            ws5 ws5Var = this.F2;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            ws5 ws5Var2 = this.z2;
            if (ws5Var2 != null) {
                ws5Var2.f(true);
            }
            ws5 ws5Var3 = this.B2;
            if (ws5Var3 != null) {
                ws5Var3.f(true);
            }
        }
        ws5 ws5Var4 = this.E2;
        if (ws5Var4 != null) {
            ws5Var4.f(true);
        }
        ws5 ws5Var5 = this.D2;
        if (ws5Var5 != null) {
            ws5Var5.f(true);
        }
        ws5 ws5Var6 = this.M2;
        if (ws5Var6 != null) {
            ws5Var6.f(true);
        }
        ws5 ws5Var7 = this.N2;
        if (ws5Var7 != null) {
            ws5Var7.f(true);
        }
        ws5 ws5Var8 = this.G2;
        if (ws5Var8 != null) {
            ws5Var8.f(true);
        }
        ws5 ws5Var9 = this.H2;
        if (ws5Var9 != null) {
            ws5Var9.f(true);
        }
        had hadVar = this.O2;
        if (hadVar != null) {
            hadVar.f(true);
        }
        ws5 ws5Var10 = this.c1;
        if (ws5Var10 != null) {
            ws5Var10.f(true);
        }
        ws5 ws5Var11 = this.e1;
        if (ws5Var11 != null) {
            ws5Var11.f(true);
        }
        ws5 ws5Var12 = this.d1;
        if (ws5Var12 != null) {
            ws5Var12.f(true);
        }
    }

    public final void M8() {
        if (pq7.v1(this.currentAccount).s2(this.p6, c(), null)) {
            Md(true);
            cn.h3(new d10(this, (byte) 13), 150L);
            this.n0.U(null, null);
            if (getParentActivity() != null) {
                d61.z(this, 4, 0, this.Ma).j();
                return;
            }
            return;
        }
        View view = this.x1.j;
        if (view instanceof c8) {
            ((c8) view).b();
        }
    }

    public final void M9(TLRPC.TL_game tL_game, fi7 fi7Var, String str, long j) {
        zc(tL_game, fi7Var, str, false, j);
        SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
        edit.putBoolean("askgame_" + j, false).commit();
    }

    public final void Ma(CharSequence charSequence, String str) {
        if (getParentActivity() != null) {
            Bitmap q = eqa.q(1, str);
            PhotoViewer.r0().U1(null, this, this.Ma);
            ArrayList arrayList = new ArrayList();
            a27 a27Var = new a27(0, str, 0, true, 0, 0);
            a27Var.a = charSequence;
            arrayList.add(a27Var);
            if (PhotoViewer.r0().W0()) {
                PhotoViewer.r0().C(false, false);
            }
            PhotoViewer.r0().p1(arrayList, 0, 0, false, new rv1(this, q, arrayList), this);
            return;
        }
        M6(charSequence, null);
        k5 accountInstance = getAccountInstance();
        long j = this.p6;
        fi7 fi7Var = this.J5;
        fi7 fi7Var2 = this.q4;
        eqa.a0(0, 0, j, 0L, 0L, q7(), accountInstance, this.H5, fi7Var, fi7Var2, this.L5, this.C5, e7(), null, null, str, null, null, null, null, true, false, false);
        K4();
    }

    public final void Mb(int i, ArrayList arrayList, boolean z) {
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
                    tk4.g(e, true);
                }
            }
            if (!g41.b) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(uri);
                arrayList4 = arrayList5;
            } else {
                String V0 = cn.V0(uri);
                if (V0 == null) {
                    String uri3 = uri.toString();
                    String o = MediaController.o(-1L, uri, "file");
                    if (o == null) {
                        fc();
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
        N6();
        eqa.U(i, this.p6, 0L, 0L, 0L, getAccountInstance(), this.H5, null, this.J5, this.q4, this.L5, null, null, e7(), null, null, arrayList2, arrayList3, arrayList4, null, null, null, null, z, false);
        J7(false);
    }

    public final void Mc(float f) {
        View view = this.D9;
        if (view instanceof eg2) {
            ((eg2) view).setSlidingOffset(f);
        } else if (view instanceof sk2) {
            ((sk2) view).setWalletSlidingOffset(f);
        }
    }

    public final void Md(boolean z) {
        Drawable mutate;
        Drawable drawable;
        r7 r7Var;
        wx1 wx1Var;
        if (this.t1 != null) {
            int i = this.k4;
            if (i == 0 || i == 8) {
                boolean s2 = getMessagesController().s2(this.p6, c(), null);
                if (z) {
                    s2 = !s2;
                }
                this.V0 = null;
                if (!hh2.e0(this.currentAccount, this.e) && !hh2.f0(this.currentAccount, this.f)) {
                    if (!uwc.B(this.f) && ((!q8() || this.B4) && s2)) {
                        if (yxa.B0 && (wx1Var = this.Ma) != null && wx1Var.a()) {
                            mutate = getParentActivity().getResources().getDrawable(2131231635).mutate();
                            mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(l8c.v8), PorterDuff.Mode.SRC_IN));
                        } else {
                            mutate = getThemedDrawable("drawableMuteIcon");
                        }
                    } else {
                        mutate = null;
                    }
                } else {
                    mutate = getParentActivity().getResources().getDrawable(2131231955).mutate();
                    int i2 = l8c.B6;
                    mutate.setColorFilter(new PorterDuffColorFilter(getThemedColor(i2), PorterDuff.Mode.SRC_IN));
                    this.V0 = mutate;
                    this.S0 = getThemedColor(i2);
                }
                if (this.h != null) {
                    drawable = getThemedDrawable("drawableLockIcon");
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null) {
                        drawable = this.t1.c(km3.c(chat));
                    } else {
                        TLRPC.User user = this.f;
                        if (user != null && !uwc.D(user)) {
                            drawable = this.t1.c(km3.c(this.f));
                        } else {
                            drawable = null;
                        }
                    }
                }
                this.t1.j(drawable, mutate);
                if (!z && (r7Var = this.x1) != null) {
                    byte b = r7Var.m;
                    if (s2) {
                        if (b != 8) {
                            r7Var.m = (byte) 8;
                            View view = r7Var.j;
                            if (view instanceof c8) {
                                ((c8) view).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        this.x1.d(xo6.M0(2131743295, null));
                        this.x1.b(2131232271);
                    } else {
                        if (b != 0) {
                            r7Var.m = (byte) 0;
                            View view2 = r7Var.j;
                            if (view2 instanceof c8) {
                                ((c8) view2).getRightIcon().setVisibility(r7Var.m);
                            }
                        }
                        boolean t2 = getMessagesController().t2(this.p6, c());
                        r7 r7Var2 = this.x1;
                        if (t2) {
                            r7Var2.d(xo6.M0(2131747945, null));
                            this.x1.b(2131232427);
                        } else {
                            r7Var2.d(xo6.M0(2131747945, null));
                            this.x1.b(2131232381);
                        }
                    }
                }
                yg2 yg2Var = this.B1;
                if (yg2Var != null) {
                    yg2Var.e(this.p6, c(), null);
                }
            }
        }
    }

    public final void N4(boolean z, boolean z2) {
        long j;
        TLRPC.DraftMessage U;
        Long l;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j2;
        fi7 fi7Var;
        TLRPC.TL_forumTopic g;
        TLRPC.Message message2;
        fi7 fi7Var2;
        String str;
        int Z;
        TLRPC.SuggestedPost suggestedPost;
        long j3;
        int i;
        long j4;
        Paint.FontMetricsInt fontMetricsInt;
        co coVar;
        TLRPC.InputReplyTo inputReplyTo;
        long j5;
        TLRPC.Message message3;
        Pair pair;
        Long l2;
        TLRPC.DraftMessage draftMessage;
        if (this.e0 != null) {
            int i2 = this.k4;
            int i3 = 8;
            if (i2 == 0 || i2 == 8 || (i2 == 3 && getUserConfig().e() == l7())) {
                long j6 = 0;
                if (this.k4 == 8) {
                    if (hh2.p0(this.e)) {
                        if (this.w4 == 0 && hh2.A(this.currentAccount, this.e, 24)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                nx1 nx1Var = null;
                nx1 nx1Var2 = null;
                nx1Var = null;
                nx1Var = null;
                nx1Var = null;
                if (Z7()) {
                    mv6 mv6Var = (mv6) getMediaDataController().x1.f(this.p6);
                    if (mv6Var != null && mv6Var.m() > 0) {
                        pair = new Pair(Long.valueOf(mv6Var.j(0)), mv6Var.n(0));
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
                    U = draftMessage;
                    l = l2;
                } else {
                    x57 mediaDataController = getMediaDataController();
                    long j7 = this.p6;
                    if (this.k4 == 3) {
                        j = 0;
                    } else {
                        j = this.w4;
                    }
                    U = mediaDataController.U(j7, j);
                    l = null;
                }
                lu1 lu1Var = this.e0;
                if (U != null) {
                    richMessage = U.rich_message;
                } else {
                    richMessage = null;
                }
                lu1Var.setRichDraftPreview(richMessage);
                s57 V = x57.e0(this.currentAccount).V(this.p6, c());
                if (U != null && (inputReplyTo = U.reply_to) != null && inputReplyTo.reply_to_msg_id != 0) {
                    x57 mediaDataController2 = getMediaDataController();
                    long j8 = this.p6;
                    if (l != null) {
                        j5 = l.longValue();
                    } else {
                        j5 = this.w4;
                    }
                    mv6 mv6Var2 = (mv6) mediaDataController2.y1.f(j8);
                    if (mv6Var2 == null) {
                        message3 = null;
                    } else {
                        message3 = (TLRPC.Message) mv6Var2.f(j5);
                    }
                    message = message3;
                } else {
                    message = null;
                }
                if ((!z2 || U == null) && this.e0.getFieldText() != null && (this.k4 != 0 || getUserConfig().e() != a() || U == null || this.nd >= U.date)) {
                    if (z && U == null) {
                        this.e0.setFieldText("");
                        this.e0.setEffectId(0L);
                        J7(true);
                    }
                } else if (V != null) {
                    this.e0.setVoiceDraft(V);
                } else if (U != null) {
                    this.nd = U.date;
                    lu1 lu1Var2 = this.e0;
                    lu1Var2.P3 = null;
                    lu1Var2.Q3 = !U.no_webpage;
                    boolean isEmpty = U.entities.isEmpty();
                    ?? r11 = U.message;
                    if (!isEmpty) {
                        r11 = SpannableStringBuilder.valueOf(r11);
                        Collections.sort(U.entities, x57.j2);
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
                                            d7c d7cVar = new d7c(obj, 0);
                                            int i5 = messageEntity.offset;
                                            x57.f(d7cVar, i5, messageEntity.length + i5, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityItalic) {
                                            ?? obj2 = new Object();
                                            obj2.a |= 2;
                                            d7c d7cVar2 = new d7c(obj2, 0);
                                            int i6 = messageEntity.offset;
                                            x57.f(d7cVar2, i6, messageEntity.length + i6, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityStrike) {
                                            ?? obj3 = new Object();
                                            obj3.a |= i;
                                            d7c d7cVar3 = new d7c(obj3, 0);
                                            int i7 = messageEntity.offset;
                                            x57.f(d7cVar3, i7, messageEntity.length + i7, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityUnderline) {
                                            ?? obj4 = new Object();
                                            obj4.a |= 16;
                                            d7c d7cVar4 = new d7c(obj4, 0);
                                            int i8 = messageEntity.offset;
                                            x57.f(d7cVar4, i8, messageEntity.length + i8, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                                            ntc ntcVar = new ntc(messageEntity.url, null);
                                            int i9 = messageEntity.offset;
                                            r11.setSpan(ntcVar, i9, messageEntity.length + i9, 33);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                                            ?? obj5 = new Object();
                                            obj5.a |= 256;
                                            d7c d7cVar5 = new d7c(obj5, 0);
                                            int i10 = messageEntity.offset;
                                            x57.f(d7cVar5, i10, messageEntity.length + i10, r11, true);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityBlockquote) {
                                            int i11 = messageEntity.offset;
                                            lj9.e(r11, i11, messageEntity.length + i11, messageEntity.collapsed);
                                        } else if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                            try {
                                                fontMetricsInt = this.e0.getEditField().getPaint().getFontMetricsInt();
                                            } catch (Exception e) {
                                                tk4.g(e, false);
                                                fontMetricsInt = null;
                                            }
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                            if (tL_messageEntityCustomEmoji.document != null) {
                                                coVar = new co(tL_messageEntityCustomEmoji.document, fontMetricsInt);
                                            } else {
                                                coVar = new co(tL_messageEntityCustomEmoji.document_id, fontMetricsInt);
                                            }
                                            int i12 = messageEntity.offset;
                                            r11.setSpan(coVar, i12, messageEntity.length + i12, 33);
                                        }
                                    } else {
                                        ?? obj6 = new Object();
                                        obj6.a |= 4;
                                        d7c d7cVar6 = new d7c(obj6, 0);
                                        int i13 = messageEntity.offset;
                                        x57.f(d7cVar6, i13, messageEntity.length + i13, r11, true);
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
                            otc otcVar = new otc(String.valueOf(j4), 3, null);
                            int i14 = messageEntity.offset;
                            r11.setSpan(otcVar, i14, messageEntity.length + i14, 33);
                            i4++;
                            i3 = i;
                            j6 = j3;
                        }
                    }
                    j2 = j6;
                    this.e0.W1(r11, true);
                    if (getArguments().getBoolean("hasUrl", false)) {
                        this.e0.setSelection(U.message.indexOf(10) + 1);
                        cn.h3(new bs1(this, (byte) 3), 700L);
                    }
                    this.e0.setEffectId(U.effect);
                    if (U != null && (suggestedPost = U.suggested_post) != null) {
                        uk7 b = uk7.b(suggestedPost);
                        this.C5 = b;
                        qc(b);
                    }
                    fi7Var = this.J5;
                    if (fi7Var != null || this.q4 == fi7Var) {
                        if (message == null && ((fi7Var2 = this.q4) == null || fi7Var2.i1() != message.id)) {
                            fi7 fi7Var3 = new fi7(this.currentAccount, message, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.J5 = fi7Var3;
                            TLRPC.InputReplyTo inputReplyTo2 = U.reply_to;
                            if (inputReplyTo2 != null) {
                                int i15 = inputReplyTo2.flags;
                                if ((i15 & 4) != 0 || inputReplyTo2.quote_rich != null) {
                                    ArrayList<TL_iv.RichText> arrayList = inputReplyTo2.quote_rich;
                                    int i16 = -1;
                                    if (arrayList != null) {
                                        int i17 = inputReplyTo2.quote_offset;
                                        if (!arrayList.isEmpty()) {
                                            fi7.E0(fi7Var3.k);
                                            ?? obj7 = new Object();
                                            obj7.a = fi7Var3;
                                            obj7.b = -1;
                                            obj7.c = -1;
                                            obj7.d = -1;
                                            obj7.m = true;
                                            obj7.e(i17, arrayList);
                                            nx1Var2 = obj7;
                                        }
                                        this.H5 = nx1Var2;
                                    } else {
                                        String str2 = inputReplyTo2.quote_text;
                                        if ((i15 & 16) != 0) {
                                            i16 = inputReplyTo2.quote_offset;
                                        }
                                        TLRPC.Message message4 = fi7Var3.k;
                                        if (message4 != null && (str = message4.message) != null && str2 != null && (Z = fi7.Z(i16, str, str2)) >= 0) {
                                            fi7.E0(fi7Var3.k);
                                            nx1Var = new nx1(Z, str2.length() + Z, fi7Var3);
                                        }
                                        this.H5 = nx1Var;
                                    }
                                }
                            }
                            n5(false);
                            nx1 nx1Var3 = this.H5;
                            fi7 fi7Var4 = this.J5;
                            if (nx1Var3 != null) {
                                pc(fi7Var4, nx1Var3);
                            } else {
                                oc(fi7Var4);
                            }
                            bd(false);
                            return;
                        } else if (l == null && l.longValue() != j2 && this.e != null && (g = getMessagesController().m4.g(this.e.id, l.longValue())) != null && (message2 = g.topicStartMessage) != null) {
                            fi7 fi7Var5 = new fi7(this.currentAccount, message2, (AbstractMap) getMessagesController().d, (AbstractMap) null, false, false);
                            this.J5 = fi7Var5;
                            fi7Var5.j1 = g;
                            oc(fi7Var5);
                            bd(false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                j2 = 0;
                if (U != null) {
                    uk7 b2 = uk7.b(suggestedPost);
                    this.C5 = b2;
                    qc(b2);
                }
                fi7Var = this.J5;
                if (fi7Var != null) {
                }
                if (message == null) {
                }
                if (l == null) {
                }
            }
        }
    }

    public final void N5() {
        float f = this.ba;
        wu1 wu1Var = this.H1;
        if (wu1Var != null) {
            wu1Var.setTranslationY(f);
            f += cn.M(35.0f) * this.H1.I;
        }
        ju1 ju1Var = this.I1;
        if (ju1Var != null) {
            ju1Var.setTranslationY(f);
        }
        float b7 = (b7() * cn.M(43.0f)) + f;
        imc imcVar = this.k2;
        emc emcVar = emc.a;
        if (imcVar != null) {
            imcVar.setSideMenuBackgroundMarginTop((b7() * y7(cn.M(7.0f))) + b7);
            float z7 = z7(emcVar);
            float a = y9f.a(this.Od.e);
            float b72 = b7();
            b7 += y9f.a(Math.min(qhf.a(y9f.a(a), 0.0f, 1.0f), qhf.a(y9f.a(b72), 0.0f, 1.0f))) * z7;
        }
        c32 c32Var = this.f1;
        if (c32Var != null) {
            c32Var.setTranslationY((b7 - cn.M(5.0f)) - (b7() * z7(emcVar)));
        }
    }

    public final void N6() {
        CharSequence charSequence;
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            charSequence = lu1Var.getFieldText();
        } else {
            charSequence = null;
        }
        M6(charSequence, null);
    }

    public final void N7() {
        ValueAnimator valueAnimator = this.jc;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        fo1 fo1Var = this.s3;
        if (fo1Var != null && fo1Var.getTag() != null) {
            this.s3.setTag(null);
            fo1 fo1Var2 = this.s3;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.addUpdateListener(new oo1(this, fo1Var2, (byte) 1));
            ofFloat.addListener(new v5(this, fo1Var2, (byte) 8));
            ofFloat.setDuration(150L);
            this.jc = ofFloat;
            ofFloat.start();
        }
    }

    public final void N8() {
        if (this.q3.getAlpha() != 0.0f && !this.actionBar.D() && !i8()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.q3.getCustomDate() * 1000);
            int i = calendar.get(1);
            int i2 = calendar.get(2);
            int i3 = calendar.get(5);
            calendar.clear();
            calendar.set(i, i2, i3);
            s8((int) (calendar.getTime().getTime() / 1000));
        }
    }

    public final void N9(int i) {
        this.actionBar.getActionBarMenuOnItemClick().b(i);
    }

    public final void Na() {
        this.k6 = true;
        this.fragmentBeginToShow = true;
        this.Da = null;
        this.q1.invalidate();
        this.q1.setSkipBackgroundDrawing(false);
        this.Aa = false;
        this.fragmentView.setAlpha(1.0f);
        this.t1.setTranslationY(0.0f);
        this.t1.getAvatarImageView().setScaleX(1.0f);
        this.t1.getAvatarImageView().setScaleY(1.0f);
        this.t1.getAvatarImageView().setAlpha(1.0f);
    }

    public final void Nb(fi7 fi7Var, eg2 eg2Var, int i, boolean z) {
        boolean z2;
        ai7 A7 = A7(fi7Var);
        boolean z3 = false;
        if (A7 != null) {
            ArrayList arrayList = A7.d;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    if (this.s6[i].indexOfKey(((fi7) arrayList.get(i2)).i1()) < 0) {
                        break;
                    }
                    i2++;
                } else {
                    A7 = null;
                    break;
                }
            }
        }
        if (A7 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        eg2Var.setDrawSelectionBackground(z2);
        if (A7 == null) {
            z3 = true;
        }
        eg2Var.A3(true, z3, z);
    }

    public final void Nc(fi7 fi7Var) {
        Oc(fi7Var, false);
    }

    public final void Nd(boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.Nd(boolean):void");
    }

    @Override
    public final boolean O() {
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            if (!lu1Var.G7) {
                f22 f22Var = lu1Var.d2;
                if (f22Var != null && f22Var.isShown()) {
                    return true;
                }
                return false;
            }
            lu1Var.u8 = SystemClock.uptimeMillis();
            lu1Var.v8 = true;
            if (SystemClock.uptimeMillis() - lu1Var.x8 > 500) {
                lu1Var.k3();
            }
            yj9 yj9Var = lu1Var.k1;
            if (yj9Var != null) {
                yj9Var.setAlpha(0.0f);
            }
            ee2 I0 = lu1Var.I0();
            if (I0 != null) {
                I0.setInputBubbleExtraAlpha(1.0f);
            }
            lu1Var.h8 = 1.0f;
            ValueAnimator valueAnimator = lu1Var.i8;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (lu1Var.R7 != null) {
                lu1Var.l3(1000L);
            }
            try {
                lu1Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            lu1Var.invalidate();
            return true;
        }
        return false;
    }

    public final boolean O4() {
        if (!hh2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!uwc.w(user) || !user.bot_forum_sidebar) {
                if (!uwc.w(this.f) && !hh2.a(this.e)) {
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
        fi7 fi7Var;
        TLRPC.MessageReplies messageReplies;
        int indexOf;
        SparseArray sparseArray = this.R6;
        if (sparseArray.size() != 0) {
            int size = sparseArray.size();
            ArrayList arrayList2 = null;
            int i2 = 0;
            mv6 mv6Var = null;
            ArrayList arrayList3 = null;
            int i3 = 0;
            while (true) {
                arrayList = this.Q6;
                if (i3 >= size) {
                    break;
                }
                fi7 fi7Var2 = (fi7) sparseArray.valueAt(i3);
                if (fi7Var2.C != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Integer.valueOf(sparseArray.keyAt(i3)));
                    if (!(fi7Var2.k.action instanceof TLRPC.TL_messageActionPinMessage) && (messageFwdHeader = fi7Var2.C.k.fwd_from) != null && fi7.F1(messageFwdHeader.saved_from_peer) == this.p6 && (i = fi7Var2.C.k.fwd_from.channel_post) != 0 && (fi7Var = (fi7) this.K6[i2].get(i)) != null && (messageReplies = fi7Var.k.replies) != null) {
                        messageReplies.replies++;
                        fi7Var.k1 = true;
                        TLRPC.Message message = fi7Var2.k;
                        TLRPC.Peer peer = message.from_id;
                        if (peer == null) {
                            peer = message.peer_id;
                        }
                        int size2 = messageReplies.recent_repliers.size();
                        int i4 = i2;
                        while (true) {
                            if (i4 >= size2) {
                                break;
                            } else if (fi7.F1(fi7Var.k.replies.recent_repliers.get(i4)) == fi7.F1(peer)) {
                                fi7Var.k.replies.recent_repliers.remove(i4);
                                break;
                            } else {
                                i4++;
                            }
                        }
                        fi7Var.k.replies.recent_repliers.add(i2, peer);
                        if (!fi7Var2.Z3()) {
                            fi7Var.k.replies.max_id = fi7Var2.i1();
                        }
                        et7 messagesStorage = getMessagesStorage();
                        long j = this.e.id;
                        int i1 = fi7Var.i1();
                        TLRPC.MessageReplies messageReplies2 = fi7Var.k.replies;
                        messagesStorage.a.b(new br7(messagesStorage, i1, j, 1, messageReplies2.recent_repliers, messageReplies2.max_id));
                        if (fi7Var.J2()) {
                            ai7 ai7Var = (ai7) this.T6.f(fi7Var.g1());
                            if (ai7Var != null) {
                                ArrayList arrayList4 = ai7Var.d;
                                if (mv6Var == null) {
                                    mv6Var = new mv6();
                                }
                                mv6Var.k(ai7Var.a, ai7Var);
                                int size3 = arrayList4.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    ((fi7) arrayList4.get(i5)).k1 = true;
                                }
                            }
                        } else if (this.H0 != null && (indexOf = arrayList.indexOf(fi7Var)) >= 0) {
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
                if (mv6Var != null) {
                    int m = mv6Var.m();
                    for (int i7 = 0; i7 < m; i7++) {
                        ai7 ai7Var2 = (ai7) mv6Var.n(i7);
                        int indexOf2 = arrayList.indexOf((fi7) y50.g(1, ai7Var2.d));
                        if (indexOf2 >= 0) {
                            gw1 gw1Var = this.H0;
                            if (!gw1Var.R) {
                                gw1Var.m(indexOf2 + gw1Var.N, ai7Var2.d.size());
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

    public final void O6(boolean z) {
        TLRPC.Chat chat = this.e;
        if (chat != null && this.x8 != null && !hh2.r0(chat) && !this.e.creator) {
            TLRPC.ChatFull chatFull = this.x8;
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
                int size = this.x8.participants.participants.size();
                for (int i = 0; i < size; i++) {
                    TLRPC.ChatParticipant chatParticipant2 = this.x8.participants.participants.get(i);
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

    public final boolean O7(boolean z) {
        jv1 jv1Var;
        jv1 jv1Var2 = this.Q2;
        if (jv1Var2 == null || jv1Var2.getTag() != null) {
            return false;
        }
        c32 c32Var = this.f1;
        if (c32Var != null && (jv1Var = this.Q2) != null) {
            c32Var.j(jv1Var, false, z);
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

    public final void O8(TLRPC.TL_document tL_document, String str, Object obj, boolean z, int i) {
        eqa.B(this.currentAccount).t0(tL_document, str, this.p6, this.J5, this.q4, null, this.H5, null, z, i, 0, false, obj, e7(), 0L, q7(), this.C5);
    }

    public final void O9() {
        int i;
        String str;
        int i2;
        Activity parentActivity = getParentActivity();
        int i3 = this.currentAccount;
        long j = this.p6;
        wx1 wx1Var = this.Ma;
        int i4 = de2.M;
        i01 i01Var = new i01(1, (h8c) wx1Var, (Context) parentActivity, false);
        i01Var.H(l8c.b5);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        ?? imageView = new ImageView(parentActivity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.f(2131624096, 80, 80, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cn.M(80.0f);
        int i5 = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.u0(i5, wx1Var));
        j9c M2 = n9c.M(i5);
        imageView.setBackground(I);
        n9c.j(imageView, I, M2, null, wx1Var);
        linearLayout.addView((View) imageView, mgf.t(80, 80, 1, 0, 16, 0, 16));
        boolean R3 = pq7.v1(i3).R3();
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        int i6 = l8c.d5;
        n9c.X(textView, i6, wx1Var);
        textView.setTextSize(1, 20.0f);
        if (R3) {
            i = 2131746599;
        } else {
            i = 2131746600;
        }
        textView.setText(xo6.M0(i, null));
        linearLayout.addView(textView, mgf.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(parentActivity);
        textView2.setGravity(17);
        n9c.X(textView2, i6, wx1Var);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = uwc.k(pq7.v1(i3).a2(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        if (R3) {
            i2 = 2131746597;
        } else {
            i2 = 2131746598;
        }
        dg9.r(null, null, i2, new Object[]{str, str}, textView2);
        linearLayout.addView(textView2, mgf.t(-1, -2, 1, 12, 9, 12, 19));
        if (!R3) {
            q19 q19Var = new q19(wx1Var, parentActivity, true);
            q19Var.setOnClickListener(new mi(i01Var, (byte) 4));
            q19Var.c(xo6.M0(2131746601, null), false, false);
            linearLayout.addView(q19Var, mgf.t(-1, 48, 1, 0, 0, 0, 4));
        }
        i01Var.Q = linearLayout;
        i01Var.show();
    }

    public final void Oa(long j, boolean z) {
        if (this.k2 != null && uwc.w(this.f)) {
            this.k2.setAllTopicsHidden(true);
        }
        this.i6.put(j, 1);
        o6();
        UndoView undoView = this.R3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.p6, 0, new sq1(this, j, z), new wq0(this, j, (byte) 2));
        this.H0.J(false);
    }

    public final void Ob(SpannableStringBuilder spannableStringBuilder, String str) {
        boolean z;
        float f;
        String str2 = this.Fb;
        if (str2 != null && !str2.equals(str) && this.I0.isAttachedToWindow() && this.I0.getMeasuredWidth() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.Gb = this.Fb;
        this.Fb = str;
        qu1 qu1Var = this.I0;
        if (z) {
            m93 m93Var = m93.h;
            qu1Var.R = (short) 320;
            qu1Var.S = m93Var;
            qu1Var.T = 12.0f;
            qu1Var.setRollChangedWords(!"add_chats".equals(str));
            qu1 qu1Var2 = this.I0;
            if ("add_chats".equals(this.Gb)) {
                f = 0.6f;
            } else {
                f = 1.0f;
            }
            qu1Var2.setReplaceOutEnd(f);
            this.I0.a(spannableStringBuilder, true);
            this.I0.setRollChangedWords(false);
            return;
        }
        qu1Var.setText(spannableStringBuilder);
    }

    public final void Oc(fi7 fi7Var, boolean z) {
        TL_iv.RichMessage richMessage;
        if (fi7Var != null && getParentActivity() != null) {
            ji2 ji2Var = this.Ga;
            if (ji2Var != null && ji2Var.d()) {
                this.Ga.setHiddenByScroll(true);
            }
            if (this.o0 != null) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar.r0) {
                    aVar.s(true);
                    this.e0.V1();
                }
            }
            TLRPC.Message message = fi7Var.k;
            if (message != null && (richMessage = message.rich_message) != null) {
                ly9 ly9Var = new ly9(richMessage);
                ly9Var.N = this;
                ly9Var.r = fi7Var;
                presentFragment(ly9Var);
                return;
            }
            this.b2.getAdapter().j0 = false;
            this.e0.setVisibility(0);
            lc(true, null, fi7Var, null, null, true, 0, null, false, 0L, null, true);
            bd(false);
            if (!z) {
                f5();
            } else {
                this.C5 = uk7.b(fi7Var.k.suggested_post);
            }
            this.e0.M1(false, false, true);
            ud(0, true);
            Ud(false);
            if (!z && !fi7Var.r1 && !fi7.m4(fi7Var.k) && this.k4 != 9) {
                TLMethod_messages_getMessageEditData tLMethod_messages_getMessageEditData = new TLMethod_messages_getMessageEditData();
                tLMethod_messages_getMessageEditData.peer = getMessagesController().m1(this.p6);
                tLMethod_messages_getMessageEditData.id = fi7Var.i1();
                this.K5 = getConnectionsManager().sendRequest(tLMethod_messages_getMessageEditData, new yp1(this, (byte) 1));
                return;
            }
            lu1 lu1Var = this.e0;
            e02 e02Var = lu1Var.x2;
            if (e02Var != null) {
                e02Var.setEnabled(true);
                lu1Var.x2.h(false);
            }
        }
    }

    public final void Od() {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        r7 r7Var = this.A0;
        if (r7Var != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && hh2.i(this.currentAccount, chat, this.v4) && (tL_forumTopic = this.v4) != null && !tL_forumTopic.closed) {
                i = 0;
            } else {
                i = 8;
            }
            r7Var.e(i);
        }
    }

    @Override
    public final boolean P() {
        return this.G8;
    }

    public final int P4(int i) {
        fi7 messageObject;
        int i2;
        int height = this.E0.getHeight();
        int i3 = 0;
        long j = 0;
        while (true) {
            View b1 = this.E0.b1(i);
            if (b1 == null) {
                break;
            }
            if (b1 instanceof eg2) {
                eg2 eg2Var = (eg2) b1;
                messageObject = eg2Var.getMessageObject();
                i2 = eg2Var.getAdditionalPaddingHeight();
            } else if (b1 instanceof fo1) {
                messageObject = ((fo1) b1).getMessageObject();
                i2 = 0;
            } else {
                continue;
                i++;
            }
            if (messageObject != null) {
                long g1 = messageObject.g1();
                boolean Z3 = messageObject.Z3();
                if (j != 0 && j != g1) {
                    break;
                }
                height = Math.min(height, b1.getTop());
                i3 = Math.max(i3, b1.getBottom() - i2);
                if (!Z3) {
                    continue;
                } else if (g1 == 0) {
                    break;
                } else {
                    j = g1;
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
        fb();
        if (this.Kb) {
            this.Kb = false;
            this.Lb = false;
            yt1 yt1Var = this.G0;
            if (yt1Var != null) {
                yt1Var.G = true;
            }
        }
        this.Q6.clear();
        this.N6.clear();
        this.O6.clear();
        this.D6.clear();
        this.T6.b();
        this.C4 = false;
        gw1 gw1Var = this.H0;
        if (gw1Var != null) {
            if (gw1Var.x < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            Dc(z2);
        }
        vt1 vt1Var = this.E0;
        if (vt1Var != null) {
            vt1Var.setEmptyView(null);
        }
        for (int i = 0; i < 2; i++) {
            this.K6[i].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr = this.V6;
            int[] iArr2 = this.U6;
            if (encryptedChat == null) {
                iArr2[i] = Integer.MAX_VALUE;
                iArr[i] = Integer.MIN_VALUE;
            } else {
                iArr2[i] = Integer.MIN_VALUE;
                iArr[i] = Integer.MAX_VALUE;
            }
            this.W6[i] = Integer.MIN_VALUE;
            this.X6[i] = 0;
            this.Y6[i] = false;
            this.Z6[i] = false;
            this.a7[i] = true;
        }
        if (z) {
            this.e8 = true;
            this.d7 = true;
            this.c7 = true;
            this.g8 = false;
        }
        this.p5 = false;
        this.Q7 = 0;
        this.P7 = false;
        this.g7 = 0;
        this.h8 = null;
        this.b8 = 0;
        this.c8 = false;
        this.Y7 = false;
        gw1 gw1Var2 = this.H0;
        if (gw1Var2 != null && !gw1Var2.R) {
            gw1Var2.J(false);
        }
    }

    public final void P6(defpackage.fi7 r78, java.util.ArrayList r79, java.util.ArrayList r80, java.util.ArrayList r81) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.P6(fi7, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void P7() {
        dv1 dv1Var = this.ec;
        if (dv1Var == null) {
            return;
        }
        this.ec = null;
        dv1Var.b();
        if (dv1Var.getReactionsWindow() != null && dv1Var.getReactionsWindow().a != null) {
            dv1Var.getReactionsWindow().a.animate().alpha(0.0f).setDuration(180L).start();
        }
        dv1Var.animate().alpha(0.01f).translationY(-cn.M(12.0f)).scaleX(0.7f).scaleY(0.7f).withEndAction(new dl1(this, dv1Var, (byte) 20)).setDuration(180L).start();
    }

    public final void P8(int i, View view) {
        co coVar;
        TLRPC.User user;
        char c;
        ou1 ou1Var;
        ou1 ou1Var2;
        if (i != 0) {
            cf7 adapter = this.b2.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = this.b2.getAdapter().J(i2);
            int i3 = this.b2.getAdapter().b0;
            int i4 = this.b2.getAdapter().c0;
            if (this.b2.getAdapter().J != null && i2 == 1) {
                this.e0.E1(i3, i4, this.b2.getAdapter().J + "@" + hh2.K(this.e, false) + " ", false);
            } else if (this.b2.getAdapter().J != null && i2 == 0) {
                this.e0.E1(i3, i4, y50.k(new StringBuilder(), this.b2.getAdapter().J, " "), false);
            } else if (J instanceof ui9) {
                if (!getUserConfig().p()) {
                    showDialog(new z19(this, getParentActivity(), this.currentAccount, true, 31, false, null));
                    return;
                }
                ui9 ui9Var = (ui9) J;
                el.X(this.currentAccount, this.p6, Math.max(1, ui9Var.a()), new x0(this, ui9Var, (byte) 20));
            } else {
                bi7 bi7Var = null;
                Paint.FontMetricsInt fontMetricsInt = null;
                if (J instanceof TLRPC.TL_document) {
                    if (this.k4 != 0 || !w5(view)) {
                        if (view instanceof jmb) {
                            bi7Var = ((jmb) view).getSendAnimationData();
                        }
                        TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                        el.X(this.currentAccount, a(), 1, new dx0(this, tL_document, fi7.V(tL_document), this.b2.getAdapter().L(i2), bi7Var, (byte) 4));
                    }
                } else if (J instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) J;
                    if (this.G3 && (ou1Var2 = this.k3) != null && ou1Var2.getVisibility() == 0) {
                        Cb(chat, null);
                        return;
                    }
                    String K = hh2.K(chat, false);
                    if (K != null) {
                        this.e0.E1(i3, i4, yz6.m("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) J;
                    if (this.G3 && (ou1Var = this.k3) != null && ou1Var.getVisibility() == 0) {
                        Cb(null, user2);
                    } else if (uwc.p(user2) != null) {
                        this.e0.E1(i3, i4, "@" + uwc.p(user2) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(rl4.q(uwc.k(user2, false), " "));
                        spannableString.setSpan(new otc(String.valueOf(user2.id), 3, null), 0, spannableString.length(), 33);
                        this.e0.E1(i3, i4, spannableString, false);
                    }
                } else if (J instanceof ze7) {
                    if (this.b2.getAdapter().N != null && this.k4 != 1) {
                        ze7 ze7Var = (ze7) J;
                        cqa b = cqa.b(ze7Var.a, this.p6, this.J5, this.q4, null, false, null, null, null, true, 0, 0, null, false);
                        b.K = e7();
                        b.Z = ze7Var.b;
                        b.T = q7();
                        b.V = this.C5;
                        getSendMessagesHelper().q0(b);
                        this.e0.setFieldText("");
                        J7(false);
                    }
                } else if (J instanceof String) {
                    if (this.b2.getAdapter().N != null) {
                        if (this.k4 == 1) {
                            el.I(getParentActivity(), this.p6, new g31(this, (String) J, (byte) 12), this.Ma);
                            return;
                        } else if (!w5(view)) {
                            el.X(this.currentAccount, this.p6, 1, new x0(this, (String) J, (byte) 21));
                            return;
                        } else {
                            return;
                        }
                    }
                    this.e0.E1(i3, i4, J + " ", false);
                } else if (J instanceof TLRPC.BotInlineResult) {
                    if (this.e0.getFieldText() != null) {
                        if (this.k4 == 1 || !w5(view)) {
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
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ma, getParentActivity());
                                    String M0 = xo6.M0(2131745149, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M0;
                                    if (c == 1) {
                                        efVar.X = xo6.M0(2131750356, null);
                                    } else {
                                        efVar.X = xo6.M0(2131748742, null);
                                    }
                                    alertDialog$Builder.g(xo6.M0(2131747393, null), null);
                                    showDialog(efVar);
                                    return;
                                }
                            }
                            if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                                ArrayList arrayList = new ArrayList(this.b2.getAdapter().V);
                                this.qb = arrayList;
                                PhotoViewer.r0().U1(null, this, this.Ma);
                                PhotoViewer.r0().p1(arrayList, this.b2.getAdapter().M(i2), 3, false, this.rb, this);
                                return;
                            }
                            el.X(this.currentAccount, a(), 1, new x0(this, botInlineResult, (byte) 22));
                        }
                    }
                } else if (J instanceof TLRPC.TL_inlineBotWebView) {
                    dl1 dl1Var = new dl1(this, (TLRPC.TL_inlineBotWebView) J, (byte) 9);
                    if (this.mc) {
                        dl1Var.run();
                    } else {
                        fld.a(getParentActivity(), new x0(this, dl1Var, (byte) 25), null);
                    }
                } else if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                    TLRPC.TL_inlineBotSwitchPM tL_inlineBotSwitchPM = (TLRPC.TL_inlineBotSwitchPM) J;
                    du1 du1Var = this.b2;
                    if (du1Var != null && (user = du1Var.getAdapter().A0) != null) {
                        this.e0.setFieldText("");
                        long j = this.p6;
                        if (j == user.id) {
                            this.D8 = j;
                            getMessagesController().R4(tL_inlineBotSwitchPM.start_param, this.f);
                            return;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putLong("user_id", user.id);
                        bundle.putString("inline_query", tL_inlineBotSwitchPM.start_param);
                        bundle.putLong("inline_return", this.p6);
                        if (getMessagesController().C(bundle, this, null, null)) {
                            presentFragment(new yx1(bundle));
                        }
                    }
                } else if (J instanceof t57) {
                    String str = ((t57) J).a;
                    lu1 lu1Var = this.e0;
                    lu1Var.b0();
                    lu1Var.Y0.d(str);
                    if (str != null) {
                        try {
                        } catch (Exception unused) {
                            this.e0.E1(i3, i4, str, true);
                        }
                        if (str.startsWith("animated_")) {
                            try {
                                fontMetricsInt = this.e0.getEditField().getPaint().getFontMetricsInt();
                            } catch (Exception e) {
                                tk4.g(e, false);
                            }
                            long parseLong = Long.parseLong(str.substring(9));
                            TLRPC.Document e2 = rn.e(this.currentAccount, parseLong);
                            SpannableString spannableString2 = new SpannableString(fi7.V(e2));
                            if (e2 != null) {
                                coVar = new co(e2, fontMetricsInt);
                            } else {
                                coVar = new co(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(coVar, 0, spannableString2.length(), 33);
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

    public final void P9(long j) {
        if (ygb.v(this.currentAccount, false).m().amount < j) {
            new sib(getParentActivity(), getResourceProvider(), j, 13, km3.s(a()), new hq1(this, (byte) 4), a()).show();
        } else {
            new tib(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final boolean Pa() {
        if (this.Z4.size() != 1 || this.r4 == null || ((Integer) this.Z4.get(0)).intValue() != this.r4.i1()) {
            return false;
        }
        return true;
    }

    public final void Pb(TLRPC.ChatTheme chatTheme) {
        boolean z;
        boolean z2;
        if (this.Ma != null && this.Ka == null) {
            s9c c = s9c.c(chatTheme);
            oj2 e = oj2.e(this.currentAccount);
            e.q(this.p6, s9c.c(chatTheme), chatTheme, false);
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                e.n(chatTheme);
                h64 g = e.g(c);
                if (g == null) {
                    g = new h64(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) chatTheme);
                    g.l();
                    g.n(this.currentAccount);
                }
                h64 h64Var = g;
                wx1 wx1Var = this.Ma;
                TLRPC.WallPaper wallPaper = wx1Var.g;
                if (this.l6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wx1Var.s(h64Var, wallPaper, z2, null, false);
                return;
            }
            if (c != null && !c.b()) {
                ho1 ho1Var = new ho1(this, (byte) 22);
                String str = c.b;
                if (c.b()) {
                    ho1Var.onComplete(null);
                } else if (!TextUtils.isEmpty(str)) {
                    h64 h64Var2 = (h64) e.e.get(str);
                    if (h64Var2 != null) {
                        h64Var2.l();
                        ho1Var.onComplete(h64Var2);
                    } else {
                        ho1Var.onComplete(null);
                    }
                } else {
                    e.o(new mj2(c, ho1Var), false);
                }
            }
            TLRPC.WallPaper c2 = e.c(this.p6);
            wx1 wx1Var2 = this.Ma;
            h64 h64Var3 = wx1Var2.f;
            if (this.l6 != 0) {
                z = true;
            } else {
                z = false;
            }
            wx1Var2.s(h64Var3, c2, z, null, false);
        }
    }

    public final void Pc() {
        ps4 ps4Var = this.R9;
        if (ps4Var != null && !ps4Var.c) {
            ps4Var.c(false);
            try {
                this.R9.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }

    public final void Pd() {
        TLRPC.TL_forumTopic tL_forumTopic;
        qt1 qt1Var = this.t1;
        if (qt1Var != null && (tL_forumTopic = this.v4) != null) {
            qt1Var.setTitle(tL_forumTopic.title);
        }
        Qd();
    }

    public final float Q4(boolean z) {
        float f;
        float f2;
        float f3;
        lu1 lu1Var = this.e0;
        float f4 = 0.0f;
        if (lu1Var != null) {
            if (z) {
                f = lu1Var.k9;
            } else {
                f = lu1Var.j9;
            }
        } else {
            f = 0.0f;
        }
        float max = Math.max(f, cn.M(44.0f));
        float M = cn.M(44.0f);
        fp0 fp0Var = this.Md;
        u8g u8gVar = this.Rd;
        if (z) {
            if (31 - Integer.numberOfLeadingZeros(u8gVar.a) == 1) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (31 - Integer.numberOfLeadingZeros(u8gVar.a) == 0) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            if (fp0Var.f) {
                f4 = 1.0f;
            }
        } else {
            float[] fArr = (float[]) u8gVar.b;
            float f5 = fArr[1];
            f2 = 1.0f - fArr[0];
            f4 = fp0Var.e;
            f3 = f5;
        }
        if (!this.xb && !isInPreviewMode()) {
            return cn.V1(Math.max(cn.V1(M, max, f3) * f2, cn.M(44.0f)), -cn.M(7.0f), f4);
        }
        return cn.V1(M, max, f3) * f2;
    }

    public final void Q5(boolean z, TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong) {
        TLRPC.User user;
        int[] iArr = this.V6;
        if (z) {
            if (g41.a) {
                StringBuilder sb = new StringBuilder("clear history by overwrite firstLoading=");
                sb.append(this.d7);
                sb.append(" minMessage=");
                sb.append(iArr[0]);
                sb.append(" topMessage=");
                y50.q(tL_updates_channelDifferenceTooLong.dialog.top_message, sb);
            }
            TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
            int i = dialog.top_message;
            int i2 = iArr[0];
            if (i > i2) {
                this.b8 = Math.max(i2 + 1, dialog.read_inbox_max_id);
            }
            this.a7[0] = false;
            this.b7 = false;
            gw1 gw1Var = this.H0;
            if (gw1Var != null && gw1Var.J < 0) {
                gw1Var.i(0);
            }
            TLRPC.Dialog dialog2 = tL_updates_channelDifferenceTooLong.dialog;
            int i3 = dialog2.unread_count;
            this.F6 = i3;
            this.H6 = dialog2.unread_mentions_count;
            if (this.G6 != i3) {
                b32 b32Var = this.C1;
                if (b32Var != null) {
                    b32Var.c(1, i3, this.j6);
                }
                this.G6 = this.F6;
                rd();
            }
            int i4 = this.H6;
            int i5 = tL_updates_channelDifferenceTooLong.dialog.unread_mentions_count;
            if (i4 != i5) {
                this.H6 = i5;
                if (i5 <= 0) {
                    this.H6 = 0;
                    this.I6 = true;
                    xc(false);
                } else {
                    b32 b32Var2 = this.C1;
                    if (b32Var2 != null) {
                        b32Var2.c(2, i5, true);
                    }
                    xc(true);
                }
            }
            s5(false);
            return;
        }
        this.Q6.clear();
        this.D6.clear();
        this.N6.clear();
        this.O6.clear();
        this.T6.b();
        this.C4 = false;
        for (int i6 = 1; i6 >= 0; i6--) {
            this.K6[i6].clear();
            TLRPC.EncryptedChat encryptedChat = this.h;
            int[] iArr2 = this.U6;
            if (encryptedChat == null) {
                iArr2[i6] = Integer.MAX_VALUE;
                iArr[i6] = Integer.MIN_VALUE;
            } else {
                iArr2[i6] = Integer.MIN_VALUE;
                iArr[i6] = Integer.MAX_VALUE;
            }
            this.W6[i6] = Integer.MIN_VALUE;
            this.X6[i6] = 0;
            this.s6[i6].clear();
            this.t6[i6].clear();
            this.u6[i6].clear();
        }
        H7();
        ud(0, true);
        if (this.J8 != null) {
            this.J8 = null;
            lu1 lu1Var = this.e0;
            if (lu1Var != null) {
                lu1Var.Q1(null, true, false);
            }
        }
        if (this.V != null) {
            Dc(false);
            a6(false);
            this.E0.setEmptyView(this.j1);
        }
        gw1 gw1Var2 = this.H0;
        if (gw1Var2 != null) {
            gw1Var2.J(false);
        }
        if (this.h == null && (user = this.f) != null && user.bot && this.C8 == null) {
            this.C8 = "";
            bd(false);
        }
    }

    public final int Q6() {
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
        ArrayList arrayList3 = this.Q6;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int indexOf = arrayList3.indexOf(this.h8);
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
            fi7 fi7Var = (fi7) arrayList3.get(i12);
            Integer num = fi7Var.f3;
            if (num != null) {
                i6 = num.intValue();
                i4 = i13;
                i5 = i14;
            } else {
                int i16 = fi7Var.D;
                if (i16 == 0) {
                    int l6 = fi7Var.l6();
                    if ((fi7.r1(fi7Var.k) instanceof TLRPC.TL_messageMediaWebPage) && (fi7.r1(fi7Var.k).webpage instanceof TLRPC.TL_webPage)) {
                        i11 = cn.M(100.0f);
                    } else {
                        i11 = z;
                    }
                    i6 = l6 + i11;
                    if (fi7Var.p4()) {
                        i10 = cn.M(42.0f) + i6;
                        i6 = i10;
                    }
                    i4 = i13;
                } else {
                    if (i16 == 20) {
                        i10 = cn.b1(z);
                    } else if (i16 == 2) {
                        i10 = cn.M(72.0f);
                    } else if (i16 == 12) {
                        i10 = cn.M(71.0f);
                    } else if (i16 == 9) {
                        i10 = cn.M(100.0f);
                    } else if (i16 == 4) {
                        i10 = cn.M(114.0f);
                    } else if (i16 == 14) {
                        i10 = cn.M(82.0f);
                    } else {
                        if (i16 != 10 && i16 != 35 && i16 != 33 && i16 != 34) {
                            if (i16 != 11 && i16 != 18 && i16 != 31 && i16 != 30 && i16 != 25 && i16 != 21) {
                                if (i16 == 32) {
                                    i10 = cn.M(234.0f);
                                } else if (i16 == 5) {
                                    i10 = cn.u;
                                } else if (i16 == 19) {
                                    i6 = cn.M(30.0f) + fi7Var.l6();
                                    i4 = i13;
                                } else if (i16 != 13 && i16 != 15) {
                                    if (cn.S1()) {
                                        min = cn.S0() * 0.7f;
                                    } else {
                                        Point point = cn.q;
                                        min = Math.min(point.x, point.y) * 0.7f;
                                    }
                                    int i17 = (int) min;
                                    int M2 = cn.M(100.0f) + i17;
                                    boolean z2 = z;
                                    if (i17 > cn.b1(z2)) {
                                        i17 = cn.b1(z2);
                                    }
                                    if (M2 > cn.b1(z2)) {
                                        M2 = cn.b1(z2);
                                    }
                                    ArrayList arrayList8 = fi7Var.p0;
                                    if (arrayList8 != null && !arrayList8.isEmpty()) {
                                        i4 = i13;
                                        photoSize = (TLRPC.PhotoSize) fi7Var.p0.get(z2 ? 1 : 0);
                                    } else {
                                        i4 = i13;
                                        photoSize = null;
                                    }
                                    if (photoSize != null) {
                                        int i18 = (int) (photoSize.h / (photoSize.w / i17));
                                        if (i18 == 0) {
                                            i18 = cn.M(100.0f);
                                        }
                                        if (i18 <= M2) {
                                            if (i18 < cn.M(120.0f)) {
                                                M2 = cn.M(120.0f);
                                            } else {
                                                M2 = i18;
                                            }
                                        }
                                    }
                                    i6 = cn.M(14.0f) + M2;
                                } else {
                                    i4 = i13;
                                    Point point2 = cn.q;
                                    float f2 = point2.y * 0.4f;
                                    if (cn.S1()) {
                                        i7 = cn.S0();
                                    } else {
                                        i7 = point2.x;
                                    }
                                    float f3 = i7 * 0.5f;
                                    TLRPC.Document I0 = fi7Var.I0();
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
                                        i9 = cn.M(100.0f) + i8;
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
                                    i6 = cn.M(14.0f) + i8;
                                    fi7Var.f3 = Integer.valueOf(i6);
                                }
                            } else {
                                i4 = i13;
                                i5 = i14;
                                M = cn.M(50.0f);
                            }
                        } else {
                            i4 = i13;
                            i5 = i14;
                            M = cn.M(30.0f);
                        }
                        i6 = M;
                        fi7Var.f3 = Integer.valueOf(i6);
                    }
                    i6 = i10;
                    i4 = i13;
                }
                i5 = i14;
                fi7Var.f3 = Integer.valueOf(i6);
            }
            arrayList4.add(Integer.valueOf(i6));
            if (fi7Var.C4() || i12 == indexOf) {
                if (i12 == indexOf) {
                    i15 = i4;
                }
                arrayList6.add(Integer.valueOf(i12));
                arrayList5.add(Integer.valueOf(i4));
                arrayList7.add(Integer.valueOf(i5));
            }
            if (fi7Var.K2()) {
                if (!hashSet.contains(Long.valueOf(fi7Var.g1()))) {
                    hashSet.add(Long.valueOf(fi7Var.g1()));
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
            fi7 fi7Var2 = (fi7) arrayList3.get(indexOf);
            int intValue = ((Integer) arrayList4.get(indexOf)).intValue();
            if (fi7Var2.K2()) {
                if (!hashSet.contains(Long.valueOf(fi7Var2.g1()))) {
                    hashSet.add(Long.valueOf(fi7Var2.g1()));
                }
                if (fi7Var2.C4() && !fi7Var2.K2() && fi7Var2 != this.h8) {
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
                        if (Math.abs(i24 - indexOf) > this.Sc + 1 && Math.abs(i25 - i3) > this.Sc + 1 && Math.abs(i26 - (i15 + i30)) > cn.q.y) {
                            i31 = -1;
                        }
                    }
                    if (i23 == i31 || (Math.abs(i23 - indexOf) > this.Sc + 1 && Math.abs(i28 - i3) > this.Sc + 1 && Math.abs(i27 - i15) > cn.q.y)) {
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
            if (fi7Var2.C4()) {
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
            fi7 fi7Var3 = (fi7) arrayList3.get(i34);
            int intValue3 = ((Integer) arrayList4.get(i34)).intValue();
            if (!fi7Var3.K2()) {
                i32++;
                i33 += intValue3;
            } else if (!hashSet.contains(Long.valueOf(fi7Var3.g1()))) {
                hashSet.add(Long.valueOf(fi7Var3.g1()));
                i32++;
            }
            if (!fi7Var3.C4() && !fi7Var3.K2() && fi7Var3 != this.h8) {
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
                    if (Math.abs(i39 - i34) >= this.Sc + 1 && Math.abs(i40 - i32) >= this.Sc + 1 && Math.abs(i41 - (intValue3 + i33)) > cn.q.y) {
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i36 == i2 || (Math.abs(i36 - i34) >= this.Sc + 1 && Math.abs(i38 - i32) >= this.Sc + 1 && Math.abs(i37 - i33) > cn.q.y)) {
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

    public final void Q7() {
        UndoView undoView = this.R3;
        if (undoView != null) {
            undoView.d(0, true);
        }
        w51 w51Var = this.T3;
        if (w51Var != null) {
            w51Var.c(0L, false);
        }
        iv1 iv1Var = this.S3;
        if (iv1Var != null) {
            iv1Var.d(0, true);
        }
    }

    public final void Q8(int i) {
        if (this.k4 == 7) {
            Object E = this.f4.E(i);
            if (i == 0) {
                this.f4.getClass();
            }
            if (E instanceof fi7) {
                Ba((fi7) E);
            }
        } else if (this.J3 != null) {
            if (i >= 0 && i < getMediaDataController().c1.size()) {
                fi7 fi7Var = (fi7) getMediaDataController().c1.get(i);
                this.K3 = false;
                Tb(false, true, false);
                x57 mediaDataController = getMediaDataController();
                if (i >= 0) {
                    if (i < mediaDataController.c1.size()) {
                        mediaDataController.i1 = i;
                    }
                } else {
                    mediaDataController.getClass();
                }
                Bd(getMediaDataController().f0(), getMediaDataController().i1, getMediaDataController().l0());
                cn.g3(new hp1(this, fi7Var, (byte) 1));
            }
        } else {
            x57 mediaDataController2 = getMediaDataController();
            int i2 = this.classGuid;
            ArrayList arrayList = mediaDataController2.c1;
            if (i >= 0 && i < arrayList.size()) {
                mediaDataController2.i1 = i;
                fi7 fi7Var2 = (fi7) arrayList.get(i);
                mediaDataController2.getNotificationCenter().k(j38.J0, Integer.valueOf(i2), Integer.valueOf(fi7Var2.i1()), Integer.valueOf(mediaDataController2.f0()), Long.valueOf(fi7.E0(fi7Var2.k)), Integer.valueOf(mediaDataController2.i1), Integer.valueOf(mediaDataController2.l0()), Boolean.TRUE);
            }
            yc(false);
        }
    }

    public final void Q9(long j) {
        if (ygb.v(this.currentAccount, false).m().amount < j) {
            new sib(getParentActivity(), getResourceProvider(), j, 13, km3.s(a()), new hq1(this, (byte) 4), a()).show();
        } else {
            new tib(getParentActivity(), this.resourceProvider).show();
        }
    }

    public final void Qa() {
        eg2 eg2Var;
        this.Md.a(false, true);
        yx8 yx8Var = this.Vd;
        if (yx8Var != null && (eg2Var = yx8Var.n) != null && eg2Var.getDelegate() != null) {
            yx8Var.n.getDelegate().h1(yx8Var.n, false);
        }
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            lu1Var.M1(true, true, false);
            this.e0.P8 = null;
        }
    }

    public final void Qb(View view, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                Qb(viewGroup.getChildAt(i), z);
            }
        }
        if (view != this.E0 && view != this.q1) {
            view.setEnabled(z);
        }
    }

    public final void Qc() {
        long j;
        d10 d10Var = this.s8;
        if (d10Var != null) {
            cn.r(d10Var);
        }
        d10 d10Var2 = new d10(this, (byte) 7);
        this.s8 = d10Var2;
        if (this.n8 != null) {
            j = 2500;
        } else {
            j = 1000;
        }
        cn.h3(d10Var2, j);
    }

    public final void Qd() {
        qt1 qt1Var;
        qt1 qt1Var2;
        if (uwc.w(this.f) && (qt1Var2 = this.t1) != null) {
            qt1Var2.getAvatarImageView().setVisibility(0);
            this.t1.b();
        } else if (this.v4 != null && (qt1Var = this.t1) != null) {
            qt1Var.getAvatarImageView().setVisibility(0);
            px4.p(this.t1.getAvatarImageView(), this.v4, true, true, this.Ma);
        }
    }

    @Override
    public final long R() {
        return this.h7;
    }

    public final boolean R4(fi7 fi7Var) {
        if (!e8()) {
            TLRPC.Message message = fi7Var.k;
            if ((message == null || !message.noforwards) && !fi7Var.r4() && !fi7Var.e5()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void R5(boolean z) {
        for (int i = 1; i >= 0; i--) {
            this.s6[i].clear();
            this.t6[i].clear();
            this.u6[i].clear();
        }
        H7();
        ud(0, true);
        Ud(z);
        Hd();
    }

    public final void R7() {
        boolean z;
        Bd(0, 0, -1);
        getMediaDataController().b2(this.M3, this.p6, this.h7, this.classGuid, 0, this.w4, false, this.H3, this.I3, true, this.J3);
        if (TextUtils.isEmpty(this.M3) && this.J3 == null) {
            z = false;
        } else {
            z = true;
        }
        this.L3 = z;
        this.v0 = z;
        bd(false);
        Ed();
    }

    public final void R8(boolean[] zArr, Context context) {
        fi7 fi7Var;
        fi7 fi7Var2 = this.J5;
        if (fi7Var2 == null || !fi7.o3(fi7Var2.k)) {
            boolean z = zArr[0];
            if (z) {
                zArr[0] = false;
            }
            byte b = this.vc;
            if (b == 5) {
                int i = this.currentAccount;
                long j = this.p6;
                uk7 uk7Var = this.C5;
                if (uk7Var == null) {
                    uk7Var = uk7.a();
                }
                new tk7(context, i, j, uk7Var, this, getResourceProvider(), 0, new io1(this, (byte) 2)).show();
            } else if (b == 1 && (fi7Var = this.L5) != null) {
                if (fi7Var.D5() && !z) {
                    uk7 uk7Var2 = this.C5;
                    if (uk7Var2 == null) {
                        uk7Var2 = uk7.a();
                    }
                    Hc(uk7Var2);
                } else if (this.L5.t() && this.K5 == 0) {
                    if (this.c2 == null) {
                        Y5();
                    }
                    this.c2.U0(-1, this.L5);
                    ta();
                } else {
                    l(this.L5.i1(), 0, true, 0, true, 0);
                }
            } else if (this.B5 != null) {
                if (b == 2) {
                    if (!km3.B(this.p6) && !this.B5.u && this.k4 != 5) {
                        boolean z2 = yxa.a;
                        SharedPreferences.Editor edit = pq7.f1().edit();
                        yxa.O = true;
                        edit.putBoolean("replyingOptionsHintShown", true);
                        edit.apply();
                        ya(0);
                        return;
                    }
                    fi7 fi7Var3 = this.J5;
                    if (fi7Var3 != null) {
                        l(fi7Var3.i1(), 0, true, 0, true, 0);
                    }
                } else if (b == 3) {
                    boolean z3 = yxa.a;
                    SharedPreferences.Editor edit2 = pq7.f1().edit();
                    yxa.N = true;
                    edit2.putBoolean("forwardingOptionsHintShown", true);
                    edit2.apply();
                    ya(1);
                } else if (b == 4) {
                    ya(2);
                }
            }
        }
    }

    public final void R9(String str) {
        Uri parse = Uri.parse(str);
        bo5.b(getParentActivity(), this.currentAccount, parse.getPathSegments().get(parse.getPathSegments().size() - 1), null);
    }

    public final void Ra(eg2 eg2Var) {
        yx8 yx8Var;
        if (this.Md.f && (yx8Var = this.Vd) != null && yx8Var.n == eg2Var) {
            Editable text = yx8Var.a.getText();
            int length = text.length();
            if (length != 0 && length <= getMessagesController().r4.a0.f()) {
                eqa B = eqa.B(this.currentAccount);
                fi7 messageObject = eg2Var.getMessageObject();
                ay8 attachedMedia = this.Vd.getAttachedMedia();
                if (messageObject != null) {
                    TLRPC.MessageMedia q1 = fi7.q1(messageObject);
                    if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                        long E0 = fi7.E0(messageObject.k);
                        messageObject.i1();
                        TLRPC.TL_inputPollAnswer tL_inputPollAnswer = new TLRPC.TL_inputPollAnswer();
                        tL_inputPollAnswer.text = new TLRPC.TL_textWithEntities();
                        tL_inputPollAnswer.option = r9;
                        byte[] bArr = {(byte) (((TLRPC.TL_messageMediaPoll) q1).poll.answers.size() + 48)};
                        CharSequence[] charSequenceArr = {text};
                        tL_inputPollAnswer.text.entities = B.getMediaDataController().Z(charSequenceArr, true, true);
                        tL_inputPollAnswer.text.text = charSequenceArr[0].toString();
                        if (attachedMedia instanceof ey8) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(((ey8) attachedMedia).c);
                            eqa.W(B.getAccountInstance(), arrayList, E0, null, null, null, null, false, false, messageObject, tL_inputPollAnswer, false, 0, 0, false, null, null, 0L, false, 0L, 0L, null, null, false);
                        } else if (attachedMedia instanceof ky8) {
                            ky8 ky8Var = (ky8) attachedMedia;
                            B.s(messageObject, tL_inputPollAnswer, null, null, (TLRPC.TL_document) ky8Var.b, null, null, null, false, false, ky8Var.c);
                        } else if (attachedMedia instanceof hy8) {
                            tL_inputPollAnswer.input_media = aec.h(((hy8) attachedMedia).b);
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else if (attachedMedia instanceof fy8) {
                            TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                            tL_inputMediaWebPage.url = ((fy8) attachedMedia).b;
                            tL_inputMediaWebPage.optional = true;
                            tL_inputPollAnswer.input_media = tL_inputMediaWebPage;
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        } else {
                            B.s(messageObject, tL_inputPollAnswer, null, null, null, null, null, null, false, false, null);
                        }
                    }
                }
                Qa();
                return;
            }
            cn.D3(this.Vd.a);
        }
    }

    public final void Rb(int i, View view) {
        view.setBackground(l8c.f0(i, view, this.q1, this.Ma));
        this.p1.d(view, this.q1, new po0((byte) 26), false);
    }

    public final void Rc(int i) {
        int i2;
        boolean z;
        if (!this.xb && (i2 = i - this.H0.N) >= 0) {
            ArrayList arrayList = this.Q6;
            if (i2 < arrayList.size()) {
                fi7 fi7Var = (fi7) arrayList.get(i2);
                SparseArray[] sparseArrayArr = this.s6;
                if (sparseArrayArr[0].get(fi7Var.i1(), null) == null && sparseArrayArr[1].get(fi7Var.i1(), null) == null) {
                    z = true;
                } else {
                    z = false;
                }
                SparseArray sparseArray = new SparseArray();
                for (int i3 = 0; i3 < sparseArrayArr[0].size(); i3++) {
                    sparseArray.put(sparseArrayArr[0].keyAt(i3), (fi7) sparseArrayArr[0].valueAt(i3));
                }
                for (int i4 = 0; i4 < sparseArrayArr[1].size(); i4++) {
                    sparseArray.put(sparseArrayArr[1].keyAt(i4), (fi7) sparseArrayArr[1].valueAt(i4));
                }
                uo9 uo9Var = this.E0;
                da4 da4Var = new da4(this, z, sparseArray);
                if (!uo9Var.f2) {
                    uo9Var.o2 = new int[2];
                    uo9Var.w1(uo9Var, true);
                    uo9Var.j2 = da4Var;
                    uo9Var.f2 = true;
                    uo9Var.i2 = i;
                    uo9Var.h2 = i;
                }
            }
        }
    }

    public final void Rd() {
        boolean z;
        int i;
        float f;
        org.telegram.ui.ActionBar.a aVar;
        if (this.q0 == null) {
            return;
        }
        int i2 = 0;
        if (r8() && !this.v0 && ((aVar = this.actionBar) == null || !aVar.D())) {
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
                i2 = cn.M(48.0f);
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
        Id();
    }

    public final boolean S4() {
        if (!h8() && !getMessagesController().E2(a())) {
            if ((!getMessagesController().y2(a()) || this.B4) && getMessagesController().P1(a()) <= 0 && this.h == null) {
                pu1 pu1Var = this.h1;
                if (pu1Var == null || pu1Var.getVisibility() != 0) {
                    if (!q8() || this.B4) {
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
        this.p9 = z;
        o8 o8Var = this.o9;
        if (o8Var != null) {
            o8Var.dismiss();
        }
        if (!z) {
            ValueAnimator valueAnimator = this.qd;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.qd.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.qd = ofFloat;
            ofFloat.addUpdateListener(new so1(this, (byte) 4));
            this.qd.setDuration(150L);
            this.qd.start();
        }
    }

    public final di0 S6(int i, boolean z) {
        vt1 vt1Var = this.E0;
        if (vt1Var != null) {
            int childCount = vt1Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.E0.getChildAt(i2);
                fi7 a = rke.a(childAt);
                if (a != null && a.i1() == i) {
                    if (z) {
                        if (childAt.getY() + childAt.getMeasuredHeight() < (this.X9 - this.Z9) - cn.M(4.0f) || childAt.getY() > this.E0.getMeasuredHeight() - this.jb) {
                            return null;
                        }
                    }
                    return (di0) childAt;
                }
            }
            return null;
        }
        return null;
    }

    public final void S7(int i) {
        qx3 qx3Var;
        if (Build.VERSION.SDK_INT >= 31 && (qx3Var = this.L) != null) {
            if (the.a(i, 4)) {
                ua5 e = this.glassEngine.e();
                float M = cn.M(48.0f);
                float M2 = cn.M(48.0f);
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
                qx3Var.h(e);
            }
            lw1 lw1Var = this.q1;
            qx3Var.e(lw1Var.k0, lw1Var.getWidth(), this.q1.getHeight());
        }
    }

    public final void S8() {
        fi7 fi7Var;
        fi7 fi7Var2;
        hi7 hi7Var;
        ArrayList arrayList;
        String a0;
        this.C5 = null;
        byte b = this.vc;
        if (b == 2) {
            this.H5 = null;
            this.J5 = null;
            ji7 ji7Var = this.B5;
            if (ji7Var != null) {
                ji7Var.f(null, null, this.p6, null);
            }
            K6();
        } else if (b == 3) {
            ji7 ji7Var2 = this.B5;
            if (ji7Var2 != null && !ji7Var2.c() && (hi7Var = this.B5.b) != null && (arrayList = hi7Var.e) != null) {
                int size = arrayList.size();
                long j = 0;
                long j2 = 0;
                for (int i = 0; i < size; i++) {
                    fi7 fi7Var3 = (fi7) this.B5.b.e.get(i);
                    if (j == 0) {
                        j2 = fi7.E0(fi7Var3.k);
                        j = fi7Var3.d1();
                    } else if (j != fi7Var3.d1()) {
                        break;
                    }
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ma, getParentActivity());
                ef efVar = alertDialog$Builder.a;
                efVar.J0 = true;
                if (j2 > 0) {
                    TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j2));
                    if (a2 != null) {
                        a0 = xo6.a0("CancelForwardPrivate", null, 2131752526, xo6.G(this.B5.b.e.size(), "MessagesBold", new Object[0]), j03.m(0, a2.first_name, a2.last_name));
                    } else {
                        return;
                    }
                } else {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j2));
                    if (N0 != null) {
                        a0 = xo6.a0("CancelForwardChat", null, 2131752527, xo6.G(this.B5.b.e.size(), "MessagesBold", new Object[0]), N0.title);
                    } else {
                        return;
                    }
                }
                efVar.X = cn.W2(a0);
                efVar.V = xo6.G(this.B5.b.e.size(), "messages", new Object[0]);
                alertDialog$Builder.j(xo6.M0(2131752525, null), new ho1(this, (byte) 0));
                alertDialog$Builder.g(xo6.M0(2131744896, null), new ho1(this, (byte) 1));
                showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, getResourceProvider());
                }
            }
        } else if (b == 4) {
            this.c6 = null;
            ji7 ji7Var3 = this.B5;
            if (ji7Var3 != null) {
                int i2 = this.currentAccount;
                fi7 fi7Var4 = this.J5;
                if (fi7Var4 == this.q4) {
                    fi7Var2 = null;
                } else {
                    fi7Var2 = fi7Var4;
                }
                ji7Var3.e(i2, null, null, fi7Var2, this.H5, this.L5);
            }
            lu1 lu1Var = this.e0;
            lu1Var.P3 = null;
            lu1Var.Q3 = false;
            I6();
            K6();
        } else {
            if (hh2.c0(this.e) && !this.B4 && (fi7Var = this.J5) != null) {
                long i22 = fi7.i2(this.currentAccount, fi7Var.k, true, false);
                if (i22 != 0) {
                    getMediaDataController().G(this.p6, i22, false);
                }
            }
            lc(false, null, null, null, null, true, 0, null, true, 0L, null, true);
        }
    }

    public final void S9(g76 g76Var) {
        if (this.Vc == null) {
            return;
        }
        g76Var.v();
        fa(this.Vc, false, true);
        m31.t(getParentActivity(), Uri.parse(this.Vc.T0), true, false, false, null, null, false, pq7.v1(this.currentAccount).r4.P2.f, false, false);
    }

    public final void Sa(eg2 eg2Var) {
        xx8 xx8Var;
        int i;
        if (this.e0 != null) {
            fp0 fp0Var = this.Md;
            if (!fp0Var.f && eg2Var.getMessageObject() != null) {
                lw1 lw1Var = this.q1;
                RectF rectF = cn.P;
                c6d.c(eg2Var, lw1Var, rectF);
                Rect rect = cn.Q;
                kg2 kg2Var = eg2Var.A2;
                if (kg2Var != null && (xx8Var = kg2Var.l) != null && kg2Var.s) {
                    rect.set(xx8Var.getBounds());
                    int measuredHeight = (int) (rectF.bottom - (((this.q1.getMeasuredHeight() - this.E0.getPaddingBottom()) + this.Id) - cn.M(2.0f)));
                    fi7 messageObject = eg2Var.getMessageObject();
                    if (this.Vd == null) {
                        this.Vd = new yx8(this, this.resourceProvider, getParentActivity());
                        int indexOfChild = this.q1.indexOfChild(this.E0);
                        lw1 lw1Var2 = this.q1;
                        yx8 yx8Var = this.Vd;
                        if (indexOfChild >= 0) {
                            lw1Var2.addView(yx8Var, indexOfChild + 1, mgf.g());
                        } else {
                            lw1Var2.addView(yx8Var, mgf.g());
                        }
                    }
                    if (messageObject.a4()) {
                        if (eg2Var.J2()) {
                            i = l8c.Yb;
                        } else {
                            i = l8c.dc;
                        }
                        this.X0 = i;
                    } else {
                        if (eg2Var.J2()) {
                            i = l8c.Zd;
                        } else {
                            i = l8c.Yd;
                        }
                        this.X0 = i;
                    }
                    this.Vd.setColor(getThemedColor(i));
                    this.Vd.setCellToWatch(eg2Var);
                    ((fp0) this.Vd.b.c).a(false, false);
                    this.Vd.setAnimatedVisibility(fp0Var.e);
                    this.Vd.b.setOnClickListener(new jx6(new hq1(this, (byte) 12), (byte) 25));
                    yx8 yx8Var2 = this.Vd;
                    yx8Var2.s = new hq1(this, (byte) 13);
                    g10 g10Var = yx8Var2.a;
                    g10Var.setOnKeyListener(new y6(this, (byte) 1));
                    g10Var.setOnEditorActionListener(new t6(this, (byte) 6));
                    this.e0.P8 = g10Var;
                    cn.h3(new us7(this, measuredHeight, g10Var, (byte) 12), 100L);
                    fp0Var.a(true, true);
                }
            }
        }
    }

    public final void Sb(boolean z) {
        Tb(z, false, true);
    }

    public final void Sc() {
        cn.e0(this.E0, new va((byte) 2, this, X7()));
    }

    public final void Sd() {
        int i;
        r7 r7Var = this.s0;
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

    @Override
    public final boolean T(int[] iArr) {
        lu1 lu1Var = this.e0;
        if (lu1Var != null && lu1Var.K0(iArr)) {
            return true;
        }
        return false;
    }

    public final boolean T4() {
        if (this.h == null) {
            pu1 pu1Var = this.h1;
            if (pu1Var == null || pu1Var.getVisibility() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final long T5(fi7 fi7Var) {
        if (this.k4 == 3) {
            return 0L;
        }
        if (hh2.c0(this.e) && !this.B4 && fi7Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = fi7Var.j1;
            if (tL_forumTopic != null) {
                return tL_forumTopic.id;
            }
            return fi7.i2(this.currentAccount, fi7Var.k, hh2.c0(this.e), false);
        }
        return this.w4;
    }

    public final sk2 T6(TL_wallet.walletTransaction wallettransaction) {
        if (this.E0 != null && this.H0 != null) {
            for (int i = 0; i < this.E0.getChildCount(); i++) {
                View childAt = this.E0.getChildAt(i);
                if (childAt instanceof sk2) {
                    sk2 sk2Var = (sk2) childAt;
                    if (sk2Var.H0 != null && c.W(sk2Var.getMessageObject(), wallettransaction)) {
                        return sk2Var;
                    }
                }
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.Q6;
                if (i2 >= arrayList.size()) {
                    break;
                } else if (c.W((fi7) arrayList.get(i2), wallettransaction)) {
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

    public final void T7() {
        if (!this.la) {
            this.la = true;
            lw1 lw1Var = this.q1;
            if (lw1Var != null) {
                lw1Var.invalidate();
            }
            vt1 vt1Var = this.E0;
            if (vt1Var != null) {
                vt1Var.invalidate();
            }
        }
        UndoView undoView = this.R3;
        if (undoView != null) {
            undoView.setAdditionalTranslationY(z7(emc.c) + this.Y.getInputBubbleHeight() + this.w.d() + cn.M(16.0f));
        }
        N5();
    }

    public final void T8(defpackage.nu1 r13, boolean[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.T8(nu1, boolean[]):void");
    }

    public final boolean T9() {
        fi7 fi7Var = this.Vc;
        if (fi7Var == null) {
            return false;
        }
        if (cn.g(fi7Var.T0)) {
            new d61(p41.a(getParentActivity()), this.resourceProvider).k(false).j();
            return true;
        }
        return true;
    }

    public final void Ta(di0 di0Var, TLRPC.ReactionCount reactionCount, float f, float f2) {
        boolean z;
        boolean z2;
        TLRPC.Message message;
        pm9 d = pm9.d(reactionCount.reaction);
        if (rke.c(di0Var)) {
            fi7 b = rke.b(di0Var);
            Db(di0Var, b, null, null, f, f2, d, false, false, false, false);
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
                    fi7 fi7Var = (fi7) this.K6[0].get(b.i1());
                    if (fi7Var != null && (message = fi7Var.k) != null) {
                        message.reactions = b.k.reactions;
                    }
                } else if (!z3 && this.J3 != null) {
                    fd(false);
                }
            }
            if (this.H0.R && !b.E2(this.J3)) {
                ai7 A7 = A7(b);
                if (A7 != null) {
                    ArrayList arrayList = A7.d;
                    for (int i = 0; i < arrayList.size(); i++) {
                        getMediaDataController().R1(((fi7) arrayList.get(i)).i1());
                    }
                } else {
                    getMediaDataController().R1(b.i1());
                }
                tq7 tq7Var = this.f4;
                if (tq7Var != null) {
                    tq7Var.f();
                }
                fd(true);
            }
        }
    }

    public final void Tb(boolean r26, boolean r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.Tb(boolean, boolean, boolean):void");
    }

    public final void Tc(boolean z) {
        if (!getMessagesController().s2(this.p6, c(), null)) {
            if (z) {
                getNotificationsController().G(this.p6, c(), true);
                return;
            }
            i01 C = el.C(this.p6, c(), this.Ma, this);
            boolean c8 = c8();
            C.j0 = c8;
            C.h = c8;
            showDialog(C);
            return;
        }
        getNotificationsController().G(this.p6, c(), false);
        if (!z) {
            d61.z(this, 4, 0, this.Ma).j();
        }
    }

    public final void Td(lyc lycVar) {
        int i;
        int i2;
        vt1 vt1Var = this.E0;
        if (vt1Var != null) {
            if (!this.V4 && this.h8 != null) {
                int childCount = vt1Var.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = this.E0.getChildAt(i3);
                    if (childAt instanceof eg2) {
                        fi7 messageObject = ((eg2) childAt).getMessageObject();
                        fi7 fi7Var = this.h8;
                        if (messageObject == fi7Var) {
                            ArrayList arrayList = this.Q6;
                            if (arrayList.indexOf(fi7Var) >= 0) {
                                i = arrayList.indexOf(this.h8) + this.H0.N;
                                i2 = o7(childAt);
                            }
                        }
                    }
                    i3++;
                }
            }
            i = -1;
            i2 = 0;
            int childCount2 = this.E0.getChildCount();
            lu1 lu1Var = this.e0;
            if (lu1Var != null) {
                lu1Var.getEditingMessageObject();
            }
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = this.E0.getChildAt(i4);
                if (childAt2 instanceof eg2) {
                    eg2 eg2Var = (eg2) childAt2;
                    fi7 messageObject2 = eg2Var.getMessageObject();
                    if (((Boolean) lycVar.a(messageObject2)).booleanValue()) {
                        messageObject2.M1 = true;
                        eg2Var.M3(messageObject2, eg2Var.getCurrentMessagesGroup(), eg2Var.U2(), eg2Var.V2(), eg2Var.L2(), eg2Var.P2());
                        gw1 gw1Var = this.H0;
                        this.E0.getClass();
                        gw1Var.L(RecyclerView.U(eg2Var));
                    }
                }
            }
            if (i != -1) {
                this.G0.g1(i, i2);
            }
        }
    }

    public final boolean U4(fi7 fi7Var) {
        if (this.k4 != 8) {
            if (fi7Var != null) {
                if (hh2.c0(this.e)) {
                    TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.e.id, fi7.i2(this.currentAccount, fi7Var.k, true, false));
                    if (this.k4 == 8 || (g != null && (!g.closed || hh2.i(this.currentAccount, this.e, g)))) {
                        return true;
                    }
                    return false;
                } else if (!hh2.p0(this.e) || !hh2.A(this.currentAccount, this.e, 24) || fi7.y1(fi7Var.k) == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public final void U6() {
        TLRPC.User a2;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        ef efVar;
        if (this.G7) {
            return;
        }
        this.G7 = true;
        d10 d10Var = new d10(this, (byte) 23);
        pq7 messagesController = getMessagesController();
        long j = this.p6;
        xo1 xo1Var = new xo1(this, (byte) 28);
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            TLRPC.Chat N0 = messagesController.N0(Long.valueOf(-j));
            if (N0 != null) {
                arrayList = N0.restriction_reason;
            }
            arrayList = null;
        } else {
            if (i >= 0 && (a2 = messagesController.a2(Long.valueOf(j))) != null) {
                arrayList = a2.restriction_reason;
            }
            arrayList = null;
        }
        if (messagesController.L2(arrayList) && !messagesController.T4.contains(Long.valueOf(j))) {
            Context parentActivity = getParentActivity();
            if (parentActivity == null) {
                parentActivity = cn.X(LaunchActivity.O1);
            }
            if (parentActivity == null) {
                parentActivity = LaunchActivity.O1;
            }
            if (parentActivity == null) {
                parentActivity = a.b;
            }
            if (parentActivity == null) {
                efVar = null;
            } else {
                efVar = new ef(3, null, parentActivity);
            }
            if (efVar != null) {
                efVar.r(200L);
            }
            messagesController.S0(new j56(messagesController, efVar, this, xo1Var, j, d10Var));
            return;
        }
        d10Var.run();
    }

    public final void U7() {
        boolean z;
        Rect rect;
        if (this.q1 != null) {
            if (this.Ub <= 0 && this.Vb <= 0) {
                z = false;
            } else {
                z = true;
            }
            f00 f00Var = this.w;
            float c = f00Var.c();
            vyc vycVar = f00Var.b;
            int max = (int) Math.max(0.0f, (c * vycVar.a) - cn.M(29.0f));
            lw1 lw1Var = this.q1;
            f6b f6bVar = lw1Var.P;
            Rect rect2 = this.Wd;
            if (f6bVar != null) {
                rect2.set(0, 0, lw1Var.getMeasuredWidth(), this.q1.getMeasuredHeight() - max);
                this.q1.P.setClipBounds(rect2);
            }
            if (this.E0 != null) {
                rect2.set(0, 0, this.q1.getMeasuredWidth(), this.q1.getMeasuredHeight() - max);
                rect2.offset(0, -this.E0.getTop());
                vt1 vt1Var = this.E0;
                if (vt1Var.f1()) {
                    rect = null;
                } else {
                    rect = rect2;
                }
                vt1Var.setClipBounds(rect);
            }
            if (this.d0 != null) {
                rect2.set(0, 0, this.q1.getMeasuredWidth(), this.q1.getMeasuredHeight() - ((int) Math.max(0.0f, Math.min(f00Var.w, f00Var.c() * vycVar.a) - cn.M(29.0f))));
                p22 p22Var = this.d0;
                if (z) {
                    rect2 = null;
                }
                p22Var.setClipBounds(rect2);
            }
        }
    }

    public final void U8() {
        ys5.h.a();
        showDialog(new c95(getParentActivity(), this.currentAccount, a(), null, null));
    }

    public final void U9() {
        if (cn.g(this.Vc.W0)) {
            new d61(p41.a(getParentActivity()), this.resourceProvider).i(xo6.M0(2131743640, null)).j();
        }
    }

    public final void Ua(java.util.ArrayList r44, long r45, boolean r47, boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.Ua(java.util.ArrayList, long, boolean, boolean):void");
    }

    public final void Ub(int i, int i2, String str) {
        this.j8 = i;
        this.l8 = true;
        this.m8 = 0L;
        this.n8 = str;
        this.q8 = i2;
        this.k8 = true;
    }

    public final void Uc(r7 r7Var, boolean z) {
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

    public final void Ud(boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.Ud(boolean):void");
    }

    public final void V4(final boolean z, final boolean z2, final boolean z3) {
        TLMethod_channels_editChannelNews tLMethod_channels_editChannelNews;
        if (!this.Cb && d8()) {
            this.Cb = true;
            if (z2) {
                this.Db = true;
            }
            this.I0.setEnabled(false);
            hc(true, true);
            final long j = this.e.id;
            if (z2) {
                TLMethod_channels_leaveChannel tLMethod_channels_leaveChannel = new TLMethod_channels_leaveChannel();
                tLMethod_channels_leaveChannel.channel = getMessagesController().i1(j);
                tLMethod_channels_editChannelNews = tLMethod_channels_leaveChannel;
            } else {
                TLMethod_channels_editChannelNews tLMethod_channels_editChannelNews2 = new TLMethod_channels_editChannelNews();
                tLMethod_channels_editChannelNews2.channel = getMessagesController().i1(j);
                tLMethod_channels_editChannelNews2.news = z;
                tLMethod_channels_editChannelNews = tLMethod_channels_editChannelNews2;
            }
            final TLMethod_channels_editChannelNews tLMethod_channels_editChannelNews3 = tLMethod_channels_editChannelNews;
            getConnectionsManager().sendRequest(tLMethod_channels_editChannelNews3, new RequestDelegate() {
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
                    final yx1 yx1Var = yx1.this;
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
                        yx1Var.getMessagesController().d4(updates, false);
                    }
                    final boolean z10 = z3;
                    final TLMethod tLMethod = tLMethod_channels_editChannelNews3;
                    cn.g3(new Runnable() {
                        @Override
                        public final void run() {
                            yx1.this.v8(z8, tL_error, tLObject, j2, z9, z6, z10, tLMethod);
                        }
                    });
                }
            });
        }
    }

    public final void V5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.V5():void");
    }

    public final boolean V6() {
        boolean z;
        ai7 currentMessagesGroup;
        int childCount = this.E0.getChildCount();
        HashMap hashMap = null;
        int i = 0;
        while (true) {
            z = true;
            if (i >= childCount) {
                break;
            }
            View childAt = this.E0.getChildAt(i);
            if ((childAt instanceof eg2) && (currentMessagesGroup = ((eg2) childAt).getCurrentMessagesGroup()) != null && currentMessagesGroup.b && !currentMessagesGroup.d.isEmpty()) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                if (!hashMap.containsKey(Long.valueOf(currentMessagesGroup.a))) {
                    hashMap.put(Long.valueOf(currentMessagesGroup.a), currentMessagesGroup);
                    int indexOf = this.Q6.indexOf((fi7) y50.g(1, currentMessagesGroup.d));
                    if (indexOf >= 0) {
                        gw1 gw1Var = this.H0;
                        gw1Var.m(indexOf + gw1Var.N, currentMessagesGroup.d.size());
                        this.E0.setItemAnimator(null);
                    }
                }
            }
            i++;
        }
        if (!cn.S1()) {
            return true;
        }
        if (cn.R1() && a.b.getResources().getConfiguration().orientation == 1) {
            this.actionBar.setBackButtonDrawable(new ag0(false));
            return false;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && !hx5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(0) != this && this.parentLayout.getFragmentStack().size() != 1) {
            z = false;
        }
        aVar.setBackButtonDrawable(new ag0(z));
        return false;
    }

    public final void V7() {
        this.Za = true;
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void V8() {
        if (this.k4 == 0 && getMessagesController().r4.n3.f() > getConnectionsManager().getCurrentTime() && !i5.a(this.currentAccount, this.f)) {
            i5.c(this.currentAccount, getResourceProvider(), getParentActivity());
        }
    }

    public final void V9() {
        if (cn.g(this.Vc.X0)) {
            new d61(p41.a(getParentActivity()), this.resourceProvider).i(xo6.M0(2131743640, null)).j();
        }
    }

    public final void Va(int i, String str, CharacterStyle characterStyle, eg2 eg2Var, boolean z) {
        boolean z2;
        c7c c7cVar;
        boolean z3;
        boolean z4 = false;
        try {
            String L0 = cn.L0(str, false);
            if ((this.h == null || getMessagesController().E2 == 1) && getMessagesController().r4.Q3.f.contains(L0)) {
                eqa sendMessagesHelper = getSendMessagesHelper();
                if (i != 0 && i != 2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                sendMessagesHelper.getClass();
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
                tLMethod_messages_requestUrlAuth.url = str;
                tLMethod_messages_requestUrlAuth.flags |= 4;
                sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod_messages_requestUrlAuth, new xk2(sendMessagesHelper, tLMethod_messages_requestUrlAuth, this, str, z3), 2);
                return;
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (!z && !cn.H3(str)) {
            if (i == 0) {
                m31.s(getParentActivity(), Uri.parse(str), true, true, ga(eg2Var, characterStyle));
            } else if (i == 1) {
                Activity parentActivity = getParentActivity();
                Uri parse = Uri.parse(str);
                if (this.D8 == 0) {
                    z4 = true;
                }
                m31.s(parentActivity, parse, z4, true, ga(eg2Var, characterStyle));
            } else if (i == 2) {
                Activity parentActivity2 = getParentActivity();
                Uri parse2 = Uri.parse(str);
                if (this.D8 == 0) {
                    z4 = true;
                }
                m31.s(parentActivity2, parse2, z4, true, ga(eg2Var, characterStyle));
            }
        } else if (i != 0 && i != 2) {
            if (i == 1) {
                el.o0(this, str, true, true, false, false, ga(eg2Var, characterStyle), null, this.Ma);
            }
        } else {
            if ((characterStyle instanceof ntc) && (c7cVar = ((ntc) characterStyle).a) != null && (c7cVar.a & 1024) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            el.o0(this, str, true, true, true, z2, ga(eg2Var, characterStyle), null, this.Ma);
        }
    }

    public final void Vb(long j) {
        this.w4 = j;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = (int) j;
        new fi7(this.currentAccount, tL_message, false, false);
    }

    public final void Vc(fi7 fi7Var) {
        if (fi7Var == null) {
            return;
        }
        w51 w51Var = this.T3;
        if (w51Var != null) {
            w51Var.c(0L, false);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.z5);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(fi7Var.i1()));
        int i = this.i5;
        getNotificationCenter().k(j38.v0, Long.valueOf(this.p6), arrayList2, Boolean.FALSE, 0, 0, 0, Integer.valueOf(this.i5 - 1), Boolean.valueOf(this.k5));
        this.T3 = d61.B(this, false, new u27(this, arrayList2, arrayList, i, (byte) 11), new hp1(this, fi7Var, (byte) 2), this.Ma).j();
    }

    public final SpannableStringBuilder W4(boolean z) {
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
        } else if (getMessagesController().s2(this.p6, 0L, null)) {
            i2 = 2131232471;
        } else {
            i2 = 2131232475;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (!z || !this.e.in_news) {
            spannableStringBuilder.append((CharSequence) "￼ ");
            pr2 pr2Var = new pr2(i2, 2);
            if (z) {
                f = 20.0f;
            } else {
                f = 24.0f;
            }
            pr2Var.c(cn.M(f));
            spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) xo6.M0(i, null));
        if (z) {
            spannableStringBuilder.append((CharSequence) " ￼");
            pr2 pr2Var2 = new pr2(2131232468, 2);
            pr2Var2.c(cn.M(18.0f));
            spannableStringBuilder.setSpan(pr2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void W5() {
        if (this.j2 == null && getParentActivity() != null) {
            l6();
            if (this.f1 != null) {
                TextView textView = new TextView(getParentActivity());
                this.j2 = textView;
                textView.setGravity(17);
                this.j2.setTextSize(1, 14.0f);
                this.j2.setTypeface(cn.o());
                TextView textView2 = this.j2;
                int i = l8c.xi;
                n9c.X(textView2, i, getResourceProvider());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "icon");
                spannableStringBuilder.setSpan(new pr2(2131232508, 0), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) xo6.M0(2131745069, null));
                this.j2.setText(spannableStringBuilder);
                TextView textView3 = this.j2;
                int q1 = l8c.q1(0.1f, getThemedColor(i));
                int M = cn.M(3.0f);
                n9c.R(textView3, l8c.U(cn.M(15.0f), q1, M, M, M, M), null, n9c.K(0.1f, i), getResourceProvider());
                this.j2.setOnClickListener(new no1(this, (byte) 15));
                anf.b(this.j2, 0.04f, 1.5f);
                this.f1.addView(this.j2, mgf.r(-1, 36, 83));
                this.f1.i(12, this.j2);
                this.f1.h(this.j2);
            }
        }
    }

    public final void W6(ArrayList arrayList, boolean z, boolean z2, boolean z3, int i, long j) {
        boolean z4;
        if (!arrayList.isEmpty() && x5()) {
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
                this.T9 = true;
                gw1 gw1Var = this.H0;
                if (gw1Var != null) {
                    gw1Var.F(true);
                }
            }
            int p0 = getSendMessagesHelper().p0(arrayList, this.p6, z, z2, z3, i, 0, this.q4, -1, j, q7(), this.C5);
            el.q0(p0, this.Ma, this);
            if (p0 != 0) {
                cn.g3(new xo1(this, (byte) 15));
            }
        }
    }

    public final void W7() {
        TLRPC.User user;
        boolean z;
        if (a() != getUserConfig().e() && !getUserConfig().p() && (user = this.f) != null && user.contact_require_premium) {
            boolean isEmpty = this.Q6.isEmpty();
            if (getMessagesController().S2(a()) != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEmpty != z) {
                getMessagesController().n2(this.classGuid, a());
            }
        }
    }

    public final void W8(Context context, TLRPC.TL_error tL_error) {
        boolean z;
        pq7.v1(this.currentAccount).c4.edit().putLong("dialog_join_requested_time_" + this.p6, System.currentTimeMillis()).commit();
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            if (hh2.T(this.e) && !this.e.megagroup) {
                z = true;
            } else {
                z = false;
            }
            int i = l96.s1;
            l96.A0(context, this, d61.b0(this), z);
        }
        hc(false, true);
    }

    public final void W9(final defpackage.iq5[] r20, final defpackage.g76 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.W9(iq5[], g76):void");
    }

    public final void Wa(final org.telegram.tgnet.TLRPC.TL_messages_discussionMessage r13, org.telegram.tgnet.TLRPC.messages_Messages r14, final int r15, final defpackage.fi7 r16, final org.telegram.tlgen.TLMethod_messages_getDiscussionMessage r17, final org.telegram.tgnet.TLRPC.Chat r18, final int r19, final defpackage.fi7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.Wa(org.telegram.tgnet.TLRPC$TL_messages_discussionMessage, org.telegram.tgnet.TLRPC$messages_Messages, int, fi7, org.telegram.tlgen.TLMethod_messages_getDiscussionMessage, org.telegram.tgnet.TLRPC$Chat, int, fi7):void");
    }

    public final void Wb(View view) {
        View view2 = this.h9;
        if (view2 != view) {
            if (view2 != null && (view2 instanceof fo1)) {
                ((fo1) view2).setInvalidateWithParent(null);
            }
            this.h9 = view;
            if (view instanceof fo1) {
                ((fo1) view).setInvalidateWithParent(this.fragmentView);
            }
        }
    }

    public final void Wc() {
        boolean i8 = i8();
        SparseArray[] sparseArrayArr = this.s6;
        if (!i8) {
            if (this.actionBar.D() && this.u1 != null) {
                if (sparseArrayArr[0].size() != 0 || sparseArrayArr[1].size() != 0) {
                    this.u1.c(xo6.G(sparseArrayArr[1].size() + sparseArrayArr[0].size(), "MessagesSelected", new Object[0]), true, true);
                    return;
                }
                return;
            }
            return;
        }
        int size = sparseArrayArr[1].size() + sparseArrayArr[0].size();
        qu1 qu1Var = this.I0;
        if (size == 0) {
            qu1Var.setText(xo6.M0(2131745772, null));
            this.I0.setAlpha(0.5f);
            this.I0.setEnabled(false);
            return;
        }
        qu1Var.setText(xo6.a0(null, null, 2131745773, xo6.G(size, "messages", new Object[0])));
        this.I0.setAlpha(1.0f);
        this.I0.setEnabled(true);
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
        if ((encryptedChat != null && !(encryptedChat instanceof TLRPC.TL_encryptedChat)) || ((this.e != null && (this.k4 != 0 || this.w4 != 0 || (chatFull = this.x8) == null || chatFull.ttl_period == 0)) || ((user = this.f) != null && (uwc.z(user) || (this.h == null && ((userFull = this.y8) == null || userFull.ttl_period == 0)))))) {
            r7 r7Var = this.i0;
            if (r7Var != null) {
                r7Var.e(8);
            }
            qt1 qt1Var = this.t1;
            if (qt1Var != null) {
                qt1Var.a.a(false, z);
            }
        } else {
            r7 r7Var2 = this.i0;
            if (r7Var2 != null) {
                r7Var2.e(0);
            }
            qt1 qt1Var2 = this.t1;
            if (qt1Var2 != null) {
                qt1Var2.a.a(true, z);
            }
        }
        r7 r7Var3 = this.z0;
        if (r7Var3 != null) {
            TLRPC.Chat chat = this.e;
            if (chat != null && chat.forum) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            r7Var3.e(i2);
        }
        qt1 qt1Var3 = this.t1;
        if (qt1Var3 != null) {
            TLRPC.Chat chat2 = this.e;
            if ((chat2 != null && chat2.linked_community_id != 0) || ((user2 = this.f) != null && user2.linked_community_id != 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            qt1Var3.setCommunityItemVisible(z2);
            final qt1 qt1Var4 = this.t1;
            TLRPC.Chat chat3 = this.e;
            if (chat3 != null && (chat3.flags2 & 2048) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ImageView imageView = qt1Var4.I;
            ImageView imageView2 = qt1Var4.H;
            if (imageView2 != null && imageView != null) {
                qt1Var4.q0 = z3;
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
                                    qt1 qt1Var5 = qt1Var4;
                                    if (!z5) {
                                        qt1Var5.H.setVisibility(4);
                                        return;
                                    } else {
                                        qt1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    qt1 qt1Var6 = qt1Var4;
                                    if (!z6) {
                                        qt1Var6.I.setVisibility(4);
                                        return;
                                    } else {
                                        qt1Var6.getClass();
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
                                    qt1 qt1Var5 = qt1Var4;
                                    if (!z5) {
                                        qt1Var5.H.setVisibility(4);
                                        return;
                                    } else {
                                        qt1Var5.getClass();
                                        return;
                                    }
                                default:
                                    boolean z6 = z3;
                                    qt1 qt1Var6 = qt1Var4;
                                    if (!z6) {
                                        qt1Var6.I.setVisibility(4);
                                        return;
                                    } else {
                                        qt1Var6.getClass();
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
                TLRPC.UserFull userFull2 = this.y8;
                if (userFull2 != null) {
                    this.t1.g(userFull2.ttl_period, z);
                } else {
                    TLRPC.ChatFull chatFull3 = this.x8;
                    if (chatFull3 != null) {
                        this.t1.g(chatFull3.ttl_period, z);
                    }
                }
            }
        }
        if (this.y0 != null && (chatFull2 = this.x8) != null) {
            if (!chatFull2.can_delete_channel && hh2.T(this.e)) {
                TLRPC.Chat chat4 = this.e;
                if (!chat4.megagroup || hh2.t0(chat4)) {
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

    public final void X5() {
        if (this.f1 != null && this.o2 == null && getParentActivity() != null) {
            mr0 mr0Var = new mr0(getParentActivity(), this.Ma);
            this.o2 = mr0Var;
            this.f1.addView(mr0Var, mgf.o(-1, -2));
            this.f1.i(10, this.o2);
            this.f1.h(this.o2);
        }
    }

    public final rqd X6(rqd rqdVar) {
        f71 f71Var;
        hqd dqdVar;
        if (rqdVar != null && (f71Var = this.c2) != null && ((f71Var.isShowing() && !this.c2.Q) || this.c2.G1)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                dqdVar = new gqd(rqdVar);
            } else if (i >= 30) {
                dqdVar = new fqd(rqdVar);
            } else if (i >= 29) {
                dqdVar = new eqd(rqdVar);
            } else {
                dqdVar = new dqd(rqdVar);
            }
            dqdVar.c(8, b36.e);
            dqdVar.j(8, false);
            return dqdVar.b();
        }
        return rqdVar;
    }

    public final boolean X7() {
        if (this.k2 != null && this.w4 == 0) {
            return true;
        }
        return false;
    }

    public final void X8(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3;
        int i4;
        ko0 ko0Var;
        ib5 ib5Var;
        ao0 k;
        c32 c32Var;
        String str;
        if (getParentActivity() != null && this.va == 0.0f) {
            if (this.k4 == 3) {
                Bundle bundle = new Bundle();
                long l7 = l7();
                if (l7 >= 0) {
                    bundle.putLong("user_id", l7);
                } else {
                    bundle.putLong("chat_id", -l7);
                }
                presentFragment(new yx1(bundle));
                return;
            }
            boolean z4 = false;
            if (i8()) {
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.s6;
                    if (i5 >= sparseArrayArr[0].size()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(sparseArrayArr[0].keyAt(i5)));
                    i5++;
                }
                hc(true, true);
                byte[] bArr = this.o4;
                String str2 = this.p4;
                io1 io1Var = new io1(this, (byte) 0);
                int i6 = gt9.u1;
                int currentAccount = getCurrentAccount();
                Activity parentActivity = getParentActivity();
                long a = a();
                if (parentActivity != null) {
                    gt9.z0(currentAccount, parentActivity, a, false, false, arrayList, d61.b0(this), getResourceProvider(), bArr, str2, io1Var);
                }
            } else if (this.k4 == 2) {
                finishFragment();
                hw1 hw1Var = this.v9;
                if (this.I0.getTag() == null) {
                    z4 = true;
                }
                hw1Var.m(true, z4);
            } else {
                TLRPC.User user = this.f;
                if (user != null) {
                    if (user.id == 489000) {
                        Tc(true);
                        return;
                    } else if (this.n) {
                        if (user.bot) {
                            String str3 = this.C8;
                            this.C8 = null;
                            getMessagesController().y5(new jo1(this, str3, (byte) 0), this.f.id);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ma, getParentActivity());
                        String M0 = xo6.M0(2131754018, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = M0;
                        alertDialog$Builder.j(xo6.M0(2131747393, null), new ho1(this, (byte) 2));
                        efVar.V = xo6.M0(2131689472, null);
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        showDialog(efVar);
                        return;
                    }
                }
                if (uwc.B(user)) {
                    Tc(true);
                    return;
                }
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && (str = this.C8) != null) {
                    if (str.length() != 0) {
                        getMessagesController().R4(this.C8, this.f);
                    } else {
                        getSendMessagesHelper().q0(cqa.b("/start", this.p6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    }
                    this.C8 = null;
                    bd(false);
                    return;
                }
                if (hh2.T(this.e)) {
                    TLRPC.Chat chat = this.e;
                    if (!(chat instanceof TLRPC.TL_channelForbidden)) {
                        if (!this.Cb) {
                            if (hh2.r0(chat) && (!d8() || !this.e.in_news)) {
                                if (this.e.join_request) {
                                    hc(true, true);
                                    pq7.v1(this.currentAccount).j(this.e.id, hwc.h(this.currentAccount).f(), 0, null, null, true, new d10(this, (byte) 5), new g31(this, context, (byte) 11), null, d8());
                                    return;
                                }
                                bs1 bs1Var = this.h6;
                                if (bs1Var != null) {
                                    cn.r(bs1Var);
                                    this.h6 = null;
                                }
                                boolean d8 = d8();
                                hc(true, true);
                                getMessagesController().j(this.e.id, getUserConfig().f(), 0, null, this, false, new lo1(this, d8, (byte) 0), null, null, d8);
                                j38.e().k(j38.R4, new Object[0]);
                                m7 m7Var = this.d2;
                                if (m7Var != null && (c32Var = this.f1) != null && c32Var.d(m7Var) && this.g2.getVisibility() != 8 && this.g2.getTag(2131296587) != null) {
                                    pq7.v1(this.currentAccount).c4.edit().putInt("dialog_bar_vis3" + this.p6, 3).commit();
                                    getNotificationCenter().k(j38.S0, Long.valueOf(this.p6));
                                    return;
                                }
                                return;
                            } else if (d8() && this.Eb && this.e.in_news) {
                                this.Eb = false;
                                cn.r(this.Ib);
                                this.Hb = true;
                                V4(false, false, false);
                                return;
                            } else if (d8()) {
                                if (d8() && !this.Cb && getParentActivity() != null) {
                                    boolean z5 = this.e.in_news;
                                    boolean s2 = getMessagesController().s2(this.p6, 0L, null);
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(this.p6);
                                    if (dialog != null && dialog.folder_id == 1) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    k20 k20Var = this.Ab;
                                    if (k20Var == null || !((e5b) k20Var.d).e(k20Var)) {
                                        w51 w51Var = this.Bb;
                                        if (w51Var != null) {
                                            if (w51Var.m) {
                                                w51Var.b();
                                            }
                                            this.Bb = null;
                                        }
                                        k20 k20Var2 = this.Ab;
                                        if (k20Var2 == null) {
                                            e5b simpleMenuOverlay = getSimpleMenuOverlay();
                                            if (simpleMenuOverlay != null) {
                                                lb5 lb5Var = this.O;
                                                if (lb5Var != null) {
                                                    lb5 lb5Var2 = this.N;
                                                    if (lb5Var2 == null) {
                                                        lb5Var2 = lb5Var;
                                                    }
                                                    ib5 ib5Var2 = new ib5(lb5Var2, lb5Var);
                                                    ko0Var = new ko0(ib5Var2, ib5Var2, ib5Var2);
                                                    ko0Var.k = true;
                                                    ko0Var.j = Z6();
                                                    c6d c6dVar = this.p1;
                                                    yx1 yx1Var = this.La;
                                                    if (yx1Var == null) {
                                                        yx1Var = this;
                                                    }
                                                    lw1 lw1Var = yx1Var.q1;
                                                    ko0Var.h = c6dVar;
                                                    ko0Var.i = lw1Var;
                                                    ko0Var.g = this.J;
                                                    ib5Var = ib5Var2;
                                                } else {
                                                    ko0Var = this.Q;
                                                    ib5Var = null;
                                                }
                                                ko0 ko0Var2 = ko0Var;
                                                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                                                if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                                                    k = this.actionBar.getMenuGlassColorProvider();
                                                } else {
                                                    k = fie.k(this.Ma);
                                                }
                                                k20Var2 = new k20(this.h1, new uu1(this), simpleMenuOverlay, ko0Var2, ib5Var, k, this.x, this.Ma);
                                                this.Ab = k20Var2;
                                            } else {
                                                return;
                                            }
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) k20Var2.s;
                                        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                                        if (!z5) {
                                            if (s2) {
                                                i3 = 2131232277;
                                                i4 = 2131752270;
                                            } else {
                                                i3 = 2131231518;
                                                i4 = 2131752348;
                                            }
                                            k20Var2.e(i3, xo6.M0(i4, null), false, new lo1(this, s2, (byte) 1));
                                        }
                                        if (z5) {
                                            k20Var2.e(2131232036, xo6.M0(2131752466, null), false, new xo1(this, (byte) 7));
                                            k20Var2.e(2131232210, xo6.M0(2131752242, null), true, new xo1(this, (byte) 8));
                                        } else {
                                            if (z3) {
                                                i = 2131232424;
                                                i2 = 2131743361;
                                            } else {
                                                i = 2131232066;
                                                i2 = 2131754125;
                                            }
                                            k20Var2.e(i, xo6.M0(i2, null), false, new lo1(this, z3, (byte) 2));
                                            k20Var2.e(2131232105, xo6.M0(2131752243, null), true, new xo1(this, (byte) 9));
                                        }
                                        pu1 pu1Var = (pu1) k20Var2.b;
                                        e5b e5bVar = (e5b) k20Var2.d;
                                        if (!e5bVar.e(k20Var2) && pu1Var.getContainer().isAttachedToWindow() && pu1Var.getContainer().getWidth() != 0) {
                                            k20Var2.w = null;
                                            e5bVar.setOnClosed(new qu0(k20Var2, (byte) 29));
                                            e5bVar.f(k20Var2, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } else {
                                Tc(true);
                                return;
                            }
                        }
                        return;
                    }
                }
                TLRPC.ChatFull chatFull = this.x8;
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
                el.r(this, false, chat2, user3, z2, true, false, z, new ho1(this, (byte) 3));
            }
        }
    }

    public final void X9() {
        if (this.Vc == null) {
            return;
        }
        iq5[] iq5VarArr = {iq5.V0(getParentActivity(), this, this.resourceProvider, new x0(this, iq5VarArr, (byte) 19))};
    }

    public final void Xa(java.util.ArrayList r48, boolean r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.Xa(java.util.ArrayList, boolean):void");
    }

    public final void Xc() {
        Drawable q0;
        lw1 lw1Var = this.q1;
        if (lw1Var != null && this.Ka == null) {
            if (this.Ma.h == null || lw1Var.getBackgroundImage() == null) {
                if (this.q1.getBackgroundImage() == null || cn.S1()) {
                    if (yxa.B0) {
                        q0 = this.q1.getCompactBackground();
                    } else {
                        q0 = l8c.q0();
                    }
                    lw1 lw1Var2 = this.q1;
                    if (!yxa.B0) {
                        int i = l8c.a;
                    }
                    lw1Var2.O(q0);
                }
            }
        }
    }

    public final void Y4() {
        if (this.xb) {
            return;
        }
        if (i8()) {
            cn.Y2(getParentActivity(), this.classGuid);
        } else {
            cn.Z2(getParentActivity(), this.classGuid);
        }
    }

    public final void Y5() {
        if (getParentActivity() != null && getParentActivity() != null && this.c2 == null) {
            f71 f71Var = new f71(this, getParentActivity(), this, this.Ma, (byte) 1);
            this.c2 = f71Var;
            f71Var.d1 = a();
            f71 f71Var2 = this.c2;
            f71Var2.r1 = true;
            f71Var2.g3 = new ov1(this);
        }
    }

    public final ArrayList Y6() {
        gw1 gw1Var = this.H0;
        if (gw1Var != null) {
            return gw1Var.T;
        }
        return null;
    }

    public final void Y8(ArrayList arrayList, long j, qca qcaVar, boolean z, int i) {
        if (z) {
            eqa.B(this.currentAccount).p0(arrayList, j, false, false, true, i, 0, null, -1, 0L, 0L, null);
            cn.h3(new wq0(this, j, (byte) 3), 400L);
            qcaVar.dismiss();
        }
    }

    public final void Y9(TLRPC.User user, TLRPC.EmojiStatus emojiStatus) {
        long j;
        n29 n29Var = new n29(this, this.currentAccount, user, null, null, getResourceProvider());
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            j = ((TLRPC.TL_emojiStatus) emojiStatus).document_id;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            j = tL_emojiStatusCollectible.document_id;
            n29Var.x2 = tL_emojiStatusCollectible;
        } else {
            return;
        }
        yg0 yg0Var = new yg0(getParentActivity());
        pn pnVar = new pn(cn.M(160.0f), 4, yg0Var, false);
        yg0Var.setImageDrawable(pnVar);
        yg0Var.addOnAttachStateChangeListener(new js1(pnVar, (byte) 0));
        pnVar.j(j, false);
        n29Var.y2 = true;
        n29Var.v2 = yg0Var;
        showDialog(n29Var);
    }

    public final void Ya(View view, float f, float f2, boolean z) {
        fi7 fi7Var;
        int i;
        int i2;
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            fi7Var = eg2Var.getMessageObject();
            eg2Var.k1 = f;
            eg2Var.l1 = f2;
            xg7 xg7Var = eg2Var.sb;
            float f3 = eg2Var.l1;
            xg7Var.h = eg2Var.getTranslationX() + f;
            xg7Var.i = f3;
            xg7Var.l = SystemClock.elapsedRealtime();
        } else if (view instanceof fo1) {
            fi7Var = ((fo1) view).getMessageObject();
        } else {
            fi7Var = null;
        }
        int g7 = g7(fi7Var);
        if ((fi7Var == null || ((i2 = fi7Var.D) != 30 && i2 != 18 && i2 != 25)) && g7 >= 2 && g7 != 20 && g7 != 21) {
            if (fi7Var == null || ((i = fi7Var.D) != 27 && i != 30 && !fi7Var.j5() && !fi7Var.C4() && !fi7.o3(fi7Var.k))) {
                J4(fi7Var, z, true);
                Wc();
                Ud(false);
            }
        }
    }

    public final void Yb(ArrayList arrayList, TLRPC.Chat chat, int i, int i2, int i3, TLRPC.TL_forumTopic tL_forumTopic) {
        boolean z;
        boolean z2;
        this.v4 = tL_forumTopic;
        this.t4 = arrayList;
        fi7 fi7Var = (fi7) y50.g(1, arrayList);
        this.q4 = fi7Var;
        this.J5 = fi7Var;
        this.E4 = i2;
        this.F4 = i3;
        this.G4 = Math.max(1, i2);
        this.w4 = this.q4.i1();
        this.x4 = i;
        this.y4 = chat;
        if (tL_forumTopic != null) {
            z = true;
        } else {
            z = false;
        }
        this.B4 = z;
        fi7 fi7Var2 = this.J5;
        TLRPC.MessageFwdHeader messageFwdHeader = fi7Var2.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.channel_post != 0 && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.z4 = z2;
        if (z) {
            fi7Var2.p = true;
        }
        vd();
        Nd(false);
        bd(false);
    }

    public final void Yc() {
        TLRPC.User user;
        boolean z;
        if (this.n0 != null && (user = this.f) != null && this.h == null && user.bot) {
            mv6 mv6Var = this.B8;
            boolean z2 = false;
            if (mv6Var.m() != 0) {
                boolean z3 = false;
                z = false;
                for (int i = 0; i < mv6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) mv6Var.n(i);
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
            t7 t7Var = this.n0;
            if (z2) {
                t7Var.S(30);
            } else {
                t7Var.u(30);
            }
            t7 t7Var2 = this.n0;
            if (z) {
                t7Var2.S(31);
            } else {
                t7Var2.u(31);
            }
        }
    }

    @Override
    public final void Z(ArrayList arrayList) {
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            lu1Var.f3();
            lu1Var.o8 = arrayList;
            lu1Var.p8 = true;
            lu1Var.invalidate();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.Z4():void");
    }

    public final void Z5(fi7 fi7Var, ai7 ai7Var, boolean z) {
        xo1 xo1Var;
        if (fi7Var == null) {
            SparseArray[] sparseArrayArr = this.s6;
            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 0) {
                return;
            }
        }
        TLRPC.User user = this.f;
        TLRPC.Chat chat = this.e;
        TLRPC.EncryptedChat encryptedChat = this.h;
        TLRPC.ChatFull chatFull = this.x8;
        long j = this.h7;
        int c = (int) c();
        int i = this.k4;
        xo1 xo1Var2 = new xo1(this, (byte) 21);
        if (z) {
            xo1Var = new xo1(this, (byte) 22);
        } else {
            xo1Var = null;
        }
        xo1 xo1Var3 = xo1Var;
        el.y(this, user, chat, encryptedChat, chatFull, j, fi7Var, this.s6, ai7Var, c, i, null, xo1Var2, xo1Var3, this.Ma);
    }

    public final ka5 Z6() {
        yx1 yx1Var = this.La;
        if (yx1Var != null) {
            return yx1Var.Z6();
        }
        return this.glassEngine;
    }

    public final boolean Z7() {
        if (!hh2.c0(this.e) || this.B4) {
            if (hh2.p0(this.e) && c() == 0 && !this.m4) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void Z8(ky0 ky0Var, String str) {
        if (pq7.v1(this.currentAccount).U2(true)) {
            ky0Var.run();
            m31.o(getParentActivity(), str, false, null);
            return;
        }
        el.l0(getParentActivity(), this.Ma, str, true, new oq1((byte) 1, ky0Var, this, str));
    }

    public final void Z9(long j, long j2, Long l, Boolean bool) {
        boolean z = false;
        ygb v = ygb.v(this.currentAccount, false);
        if (l.longValue() > 0 && bool.booleanValue()) {
            z = true;
        }
        v.h0(j, j2, z, true);
    }

    public final void Za(int i) {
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
                File r0 = cn.r0(null, false);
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
                    this.t8 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
                return;
            } catch (Exception e) {
                tk4.g(e, true);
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
                if (hh2.T(this.e) && (tL_chatBannedRights = this.e.banned_rights) != null && tL_chatBannedRights.send_gifs) {
                    z = false;
                } else {
                    z = true;
                }
                ro8 ro8Var = new ro8(0, z, true, this);
                if (this.k4 == 9) {
                    ro8Var.M = (byte) 1;
                    ro8Var.N = true;
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !hh2.N(chat) && this.e.slowmode_enabled) {
                        ro8Var.M = (byte) 10;
                        ro8Var.N = true;
                    } else {
                        if (this.L5 == null) {
                            b = 0;
                            z2 = true;
                        }
                        ro8Var.M = b;
                        ro8Var.N = z2;
                    }
                }
                ro8Var.b0 = new n4a(this, (byte) 19);
                presentFragment(ro8Var);
            } else if (i == 2) {
                if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                try {
                    Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                    File t0 = cn.t0(false);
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
                        this.t8 = t0.getAbsolutePath();
                    }
                    startActivityForResult(intent2, 2);
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Zb(ViewGroup viewGroup) {
        if (this.n0 != null && !this.inPreviewMode && !this.xb && this.La == null && (this.fragmentView instanceof FrameLayout)) {
            lb5 lb5Var = this.O;
            if (lb5Var != null) {
                lb5 lb5Var2 = this.N;
                if (lb5Var2 == null) {
                    lb5Var2 = lb5Var;
                }
                ib5 ib5Var = new ib5(lb5Var2, lb5Var);
                ko0 ko0Var = new ko0(ib5Var, ib5Var, ib5Var);
                ko0Var.k = true;
                ko0Var.j = Z6();
                ko0Var.h = this.p1;
                ko0Var.i = viewGroup;
                ko0Var.g = this.J;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                aVar.a1 = ko0Var;
                aVar.b1 = ib5Var;
            }
            this.actionBar.setMenuRise(cn.M(8.0f));
            this.n0.setSubMenuOverlayProvider(new mo1(this, (byte) 0));
        }
    }

    public final void Zc(dt0 dt0Var) {
        String charSequence;
        if (pq7.v1(this.currentAccount).o4.s()) {
            CharSequence text = dt0Var.getText();
            if (text == null) {
                charSequence = "";
            } else {
                charSequence = text.toString();
            }
            ggf.b(charSequence, new eg(this, dt0Var, text, (byte) 10), new af1(dt0Var, (byte) 6), false);
            return;
        }
        dt0Var.setClickable(false);
    }

    public long a() {
        return this.p6;
    }

    public final void a5(int i, View view, boolean z) {
        int i2;
        if (view != null) {
            float f = ((float[]) this.Rd.b)[i];
            float f2 = (1.0f - this.Md.e) * (1.0f - this.Kd.e) * f;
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
        if ((this.j1 == null || z) && getParentActivity() != null) {
            FrameLayout frameLayout = this.j1;
            if (frameLayout == null) {
                FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
                this.j1 = frameLayout2;
                frameLayout2.setVisibility(4);
                this.q1.addView(this.j1, 3, mgf.e(-1, -2, 17));
            } else {
                frameLayout.removeAllViews();
            }
            this.j1.setTranslationX(u7() / 2.0f);
            int i2 = 1;
            String str = null;
            if (this.H0.R) {
                TextView textView = new TextView(getParentActivity());
                this.u2 = textView;
                textView.setText(xo6.M0(2131747776, null));
                this.u2.setTextSize(1, 14.0f);
                this.u2.setGravity(17);
                n9c.X(this.u2, l8c.Tc, getResourceProvider());
                Rb(cn.M(6.0f), this.u2);
                this.u2.setTypeface(cn.o());
                this.u2.setPadding(cn.M(10.0f), cn.M(2.0f), cn.M(10.0f), cn.M(3.0f));
                this.j1.addView(this.u2, new FrameLayout.LayoutParams(-2, -2, 17));
            } else if (h8()) {
                xi9 xi9Var = new xi9(getParentActivity(), this.k4, this.w4, this.j4, getResourceProvider());
                this.n1 = xi9Var;
                Rb(cn.M(24.0f), xi9Var);
                this.j1.addView(this.n1, mgf.e(-2, -2, 17));
            } else if (this.k4 == 6) {
                Activity parentActivity = getParentActivity();
                TL_account.TL_businessChatLink tL_businessChatLink = this.i4;
                h8c resourceProvider = getResourceProvider();
                ?? linearLayout = new LinearLayout(parentActivity);
                linearLayout.setOrientation(1);
                int i3 = l8c.Tc;
                l8c.u0(i3, resourceProvider);
                l8c.t0(i3);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                imageView.setImageResource(2131231102);
                linearLayout.addView(imageView, mgf.t(78, 78, 49, 17, 17, 17, 9));
                TextView textView2 = new TextView(parentActivity);
                textView2.setTextAlignment(4);
                textView2.setTextSize(1, 13.0f);
                n9c.X(textView2, i3, resourceProvider);
                textView2.setGravity(1);
                textView2.setMaxWidth(cn.M(208.0f));
                textView2.setText(cn.W2(xo6.M0(2131752645, null)));
                linearLayout.addView(textView2, mgf.t(-2, -2, 49, 17, 0, 17, 9));
                TextView textView3 = new TextView(parentActivity);
                textView3.setTextAlignment(4);
                textView3.setTextSize(1, 13.0f);
                n9c.X(textView3, i3, resourceProvider);
                textView3.setTypeface(textView3.getTypeface(), 1);
                textView3.setGravity(1);
                textView3.setMaxWidth(cn.M(208.0f));
                String str2 = tL_businessChatLink.link;
                r71[] r71VarArr = r71.e;
                if (str2.startsWith("https://")) {
                    str2 = str2.substring(8);
                }
                textView3.setText(str2);
                textView3.setBackground(l8c.X(503316480, 503316480, 5, 5));
                textView3.setPadding(cn.M(7.0f), 0, cn.M(7.0f), 0);
                textView3.setOnClickListener(new s(tL_businessChatLink, this, (byte) 26));
                linearLayout.addView(textView3, mgf.t(-2, -2, 49, 17, 0, 17, 17));
                this.o1 = linearLayout;
                Rb(cn.M(24.0f), linearLayout);
                this.j1.addView(this.o1, mgf.e(-2, -2, 17));
            } else if ((this.ja != null && this.f != null && !this.n) || (this.y8 != null && a() != getUserConfig().e() && ((this.y8.contact_require_premium && !getUserConfig().p()) || this.y8.send_paid_messages_stars > ygb.v(this.currentAccount, false).m().amount))) {
                de2 de2Var = new de2(getParentActivity(), this.currentAccount, this.ja, this.Ma);
                this.l1 = de2Var;
                Rb(cn.M(16.0f), de2Var);
                jd();
                this.l1.setListener(new xr1(this, (byte) 4));
                LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
                this.k1 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.k1.setGravity(17);
                this.k1.addView(this.l1, mgf.e(-2, -2, 17));
                this.j1.addView(this.k1, mgf.e(-1, -2, 17));
                TLRPC.UserFull userFull = this.y8;
                if (userFull != null && (tL_businessIntro2 = userFull.business_intro) != null) {
                    this.l1.c(tL_businessIntro2.title, tL_businessIntro2.description);
                    this.l1.setSticker(this.y8.business_intro.sticker);
                }
                id();
            } else if (this.h == null) {
                if (this.B4 && this.k4 == 0) {
                    Activity parentActivity2 = getParentActivity();
                    lw1 lw1Var = this.q1;
                    wx1 wx1Var = this.Ma;
                    LinearLayout linearLayout3 = new LinearLayout(parentActivity2);
                    linearLayout3.setBackground(l8c.f0(cn.M(18.0f), linearLayout3, lw1Var, wx1Var));
                    linearLayout3.setPadding(cn.M(16.0f), cn.M(12.0f), cn.M(16.0f), cn.M(12.0f));
                    linearLayout3.setOrientation(1);
                    yg0 yg0Var = new yg0(parentActivity2);
                    if (l8c.h1(wx1Var)) {
                        i = l8c.Da;
                    } else {
                        i = l8c.Tc;
                    }
                    TextView textView4 = new TextView(parentActivity2);
                    j19.w(textView4, 1, 15.0f);
                    n9c.X(textView4, i, wx1Var);
                    textView4.setGravity(1);
                    textView4.setMaxWidth(cn.M(210.0f));
                    textView4.setText(xo6.M0(2131754225, null));
                    TextView textView5 = new TextView(parentActivity2);
                    textView5.setTextSize(1, 13.0f);
                    n9c.X(textView5, i, wx1Var);
                    textView5.setGravity(1);
                    textView5.setMaxWidth(cn.M(160.0f));
                    textView5.setText(xo6.M0(2131743467, null));
                    linearLayout3.addView(yg0Var, mgf.t(58, 58, 1, 0, 8, 0, 8));
                    linearLayout3.addView(textView4, mgf.t(-2, -2, 1, 0, 0, 2, 0));
                    linearLayout3.addView(textView5, mgf.r(-2, -2, 1));
                    TLRPC.Document W = x57.e0(hwc.w0).W("🥳");
                    if (W != null) {
                        q0c d = hw3.d(W.thumbs, l8c.W6, 0.2f, false);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        yg0Var.o(xz5.b(W), null, "tgs", d, null);
                    }
                    this.j1.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
                } else if (!q8() && this.k4 == 0 && (((user2 = this.f) != null && user2.self) || ((chat = this.e) != null && chat.creator && !hh2.V(chat)))) {
                    Activity parentActivity3 = getParentActivity();
                    lw1 lw1Var2 = this.q1;
                    if (this.e == null) {
                        i2 = 2;
                    }
                    gc2 gc2Var = new gc2(parentActivity3, lw1Var2, i2, this.Ma);
                    this.r1 = gc2Var;
                    this.j1.addView(gc2Var, new FrameLayout.LayoutParams(-2, -2, 17));
                    if (this.e != null) {
                        this.r1.setStatusText(cn.W2(xo6.M0(2131749077, null)));
                    }
                } else {
                    if (q8() && this.k4 == 0) {
                        str = this.z4 ? xo6.M0(2131747792, null) : xo6.M0(2131747734, null);
                    } else if (this.k4 == 1) {
                        str = xo6.M0(2131747727, null);
                    } else {
                        TLRPC.User user3 = this.f;
                        if (user3 != null) {
                            long j = user3.id;
                            if (j != 777000 && j != 429000 && j != 4244000 && pq7.N2(user3)) {
                                str = xo6.M0(2131749188, null);
                            }
                        }
                        if (this.k4 != 8 && ((user = this.f) == null || user.self || user.deleted || this.n)) {
                            str = xo6.M0(2131747759, null);
                        }
                    }
                    if (str == null) {
                        de2 de2Var2 = new de2(getParentActivity(), this.currentAccount, this.ja, this.Ma);
                        this.l1 = de2Var2;
                        Rb(cn.M(16.0f), de2Var2);
                        jd();
                        this.l1.setListener(new xr1(this, (byte) 5));
                        TLRPC.UserFull userFull2 = this.y8;
                        if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null) {
                            this.l1.c(tL_businessIntro.title, tL_businessIntro.description);
                            this.l1.setSticker(this.y8.business_intro.sticker);
                        }
                        LinearLayout linearLayout4 = new LinearLayout(getParentActivity());
                        this.k1 = linearLayout4;
                        linearLayout4.setOrientation(1);
                        this.k1.setGravity(17);
                        this.k1.addView(this.l1, mgf.e(-2, -2, 17));
                        this.j1.addView(this.k1, mgf.e(-1, -2, 17));
                        id();
                        return;
                    }
                    TextView textView6 = new TextView(getParentActivity());
                    this.u2 = textView6;
                    textView6.setText(str);
                    this.u2.setTextSize(1, 14.0f);
                    this.u2.setGravity(17);
                    n9c.X(this.u2, l8c.Tc, getResourceProvider());
                    Rb(cn.M(30.0f), this.u2);
                    this.u2.setTypeface(cn.o());
                    this.u2.setPadding(cn.M(9.0f), cn.M(2.0f), cn.M(9.0f), cn.M(3.0f));
                    this.j1.addView(this.u2, new FrameLayout.LayoutParams(-2, -2, 17));
                }
            } else {
                this.r1 = new gc2(getParentActivity(), this.q1, 0, this.Ma);
                int i4 = (this.h.admin_id > getUserConfig().e() ? 1 : (this.h.admin_id == getUserConfig().e() ? 0 : -1));
                gc2 gc2Var2 = this.r1;
                TLRPC.User user4 = this.f;
                if (i4 == 0) {
                    gc2Var2.setStatusText(xo6.a0(null, null, 2131751056, uwc.k(user4, true)));
                } else {
                    gc2Var2.setStatusText(xo6.a0(null, null, 2131751057, uwc.k(user4, true)));
                }
                this.j1.addView(this.r1, new FrameLayout.LayoutParams(-2, -2, 17));
            }
        }
    }

    public final ai7 a7(long j) {
        return (ai7) this.T6.f(j);
    }

    public final boolean a8() {
        return uwc.w(this.f);
    }

    public final void a9(ky0 ky0Var, String str) {
        if (pq7.v1(this.currentAccount).U2(false)) {
            ky0Var.run();
            getParentActivity();
            m31.p(str);
            return;
        }
        el.l0(getParentActivity(), this.Ma, str, false, new oq1((byte) 0, ky0Var, this, str));
    }

    public final void aa(long j, long j2, Long l) {
        int i;
        String str;
        if (getParentActivity() == null) {
            return;
        }
        Activity parentActivity = getParentActivity();
        String M0 = xo6.M0(2131745852, null);
        if (hh2.p0(this.e)) {
            i = 2131745856;
        } else {
            i = 2131745857;
        }
        SpannableStringBuilder W2 = cn.W2(xo6.a0(null, null, i, km3.s(j)));
        if (l.longValue() > 0) {
            str = xo6.H(',', "RemoveMessageFeeRefund", (int) l.longValue());
        } else {
            str = null;
        }
        el.f0(parentActivity, M0, W2, str, xo6.M0(2131751740, null), new uq1(this, j, j2, l, (byte) 0), this.resourceProvider, true);
    }

    public final void ab(int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.ab(int):void");
    }

    public final void ac() {
        cn.E3(5.0f, this.E0, null);
        tz0.APP_ERROR.a();
        lu1 lu1Var = this.e0;
        for (int i = 0; i < lu1Var.getChildCount(); i++) {
            cn.E3(5.0f, lu1Var.getChildAt(i), null);
        }
        org.telegram.ui.ActionBar.a actionBar = getActionBar();
        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
            cn.E3(5.0f, actionBar.getChildAt(i2), null);
        }
    }

    public final void ad() {
        if (this.k2 == null) {
            return;
        }
        float d = this.w.d();
        this.k2.setSideMenuBackgroundMarginBottom(((this.Y.getInputBubbleHeight() + cn.M(9.0f)) - cn.M(5.0f)) + d);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.E5));
        hashSet.add(Integer.valueOf(l8c.u5));
        hashSet.add(Integer.valueOf(l8c.k5));
        hashSet.add(Integer.valueOf(l8c.c5));
        hashSet.add(Integer.valueOf(l8c.b5));
        hashSet.add(Integer.valueOf(l8c.R9));
        hashSet.add(Integer.valueOf(l8c.X9));
        hashSet.add(Integer.valueOf(l8c.ia));
        hashSet.add(Integer.valueOf(l8c.ca));
        hashSet.add(Integer.valueOf(l8c.ha));
        hashSet.add(Integer.valueOf(l8c.ga));
        hashSet.add(Integer.valueOf(l8c.fa));
        hashSet.add(Integer.valueOf(l8c.ea));
        hashSet.add(Integer.valueOf(l8c.da));
        hashSet.add(Integer.valueOf(l8c.Wc));
        hashSet.add(Integer.valueOf(l8c.ag));
        hashSet.add(Integer.valueOf(l8c.Ud));
        hashSet.add(Integer.valueOf(l8c.Td));
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.sf));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.of));
        hashSet.add(Integer.valueOf(l8c.qf));
        hashSet.add(Integer.valueOf(l8c.pf));
        hashSet.add(Integer.valueOf(l8c.De));
        hashSet.add(Integer.valueOf(l8c.eg));
        hashSet.add(Integer.valueOf(l8c.Gl));
        hashSet.add(Integer.valueOf(l8c.gf));
        hashSet.add(Integer.valueOf(l8c.Pe));
        hashSet.add(Integer.valueOf(l8c.n7));
        hashSet.add(Integer.valueOf(l8c.q7));
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.pj));
        hashSet.add(Integer.valueOf(l8c.tf));
        hashSet.add(Integer.valueOf(l8c.Mf));
        hashSet.add(Integer.valueOf(l8c.Uf));
        hashSet.add(Integer.valueOf(l8c.Me));
        hashSet.add(Integer.valueOf(l8c.Nf));
        hashSet.add(Integer.valueOf(l8c.Je));
        hashSet.add(Integer.valueOf(l8c.He));
        hashSet.add(Integer.valueOf(l8c.Fe));
        hashSet.add(Integer.valueOf(l8c.Ee));
        hashSet.add(Integer.valueOf(l8c.p9));
        hashSet.add(Integer.valueOf(l8c.o9));
        hashSet.add(Integer.valueOf(l8c.k9));
        hashSet.add(Integer.valueOf(l8c.j9));
        hashSet.add(Integer.valueOf(l8c.i9));
        hashSet.add(Integer.valueOf(l8c.e9));
        hashSet.add(Integer.valueOf(l8c.g9));
        hashSet.add(Integer.valueOf(l8c.c9));
        hashSet.add(Integer.valueOf(l8c.d9));
        hashSet.add(Integer.valueOf(l8c.U8));
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.O8));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.Cb));
        hashSet.add(Integer.valueOf(l8c.id));
        hashSet.add(Integer.valueOf(l8c.Ib));
        hashSet.add(Integer.valueOf(l8c.vd));
        hashSet.add(Integer.valueOf(l8c.ba));
        hashSet.add(Integer.valueOf(l8c.aa));
        hashSet.add(Integer.valueOf(l8c.Z9));
        hashSet.add(Integer.valueOf(l8c.Y9));
        hashSet.add(Integer.valueOf(l8c.Ac));
        hashSet.add(Integer.valueOf(l8c.bf));
        hashSet.add(Integer.valueOf(l8c.Cc));
        hashSet.add(Integer.valueOf(l8c.Bc));
        hashSet.add(Integer.valueOf(l8c.df));
        hashSet.add(Integer.valueOf(l8c.cf));
        hashSet.add(Integer.valueOf(l8c.gd));
        hashSet.add(Integer.valueOf(l8c.Ue));
        hashSet.add(Integer.valueOf(l8c.fd));
        hashSet.add(Integer.valueOf(l8c.Te));
        hashSet.add(Integer.valueOf(l8c.Bb));
        hashSet.add(Integer.valueOf(l8c.zc));
        hashSet.add(Integer.valueOf(l8c.Ab));
        hashSet.add(Integer.valueOf(l8c.yc));
        hashSet.add(Integer.valueOf(l8c.Fd));
        hashSet.add(Integer.valueOf(l8c.Lb));
        hashSet.add(Integer.valueOf(l8c.we));
        hashSet.add(Integer.valueOf(l8c.ve));
        hashSet.add(Integer.valueOf(l8c.wc));
        hashSet.add(Integer.valueOf(l8c.ue));
        hashSet.add(Integer.valueOf(l8c.vc));
        hashSet.add(Integer.valueOf(l8c.te));
        hashSet.add(Integer.valueOf(l8c.uc));
        hashSet.add(Integer.valueOf(l8c.se));
        hashSet.add(Integer.valueOf(l8c.tc));
        hashSet.add(Integer.valueOf(l8c.re));
        hashSet.add(Integer.valueOf(l8c.sc));
        hashSet.add(Integer.valueOf(l8c.qe));
        hashSet.add(Integer.valueOf(l8c.rc));
        hashSet.add(Integer.valueOf(l8c.pe));
        hashSet.add(Integer.valueOf(l8c.qc));
        hashSet.add(Integer.valueOf(l8c.oe));
        hashSet.add(Integer.valueOf(l8c.pc));
        hashSet.add(Integer.valueOf(l8c.ne));
        hashSet.add(Integer.valueOf(l8c.oc));
        hashSet.add(Integer.valueOf(l8c.me));
        hashSet.add(Integer.valueOf(l8c.nc));
        hashSet.add(Integer.valueOf(l8c.le));
        hashSet.add(Integer.valueOf(l8c.mc));
        hashSet.add(Integer.valueOf(l8c.ke));
        hashSet.add(Integer.valueOf(l8c.lc));
        hashSet.add(Integer.valueOf(l8c.je));
        hashSet.add(Integer.valueOf(l8c.kc));
        hashSet.add(Integer.valueOf(l8c.ge));
        hashSet.add(Integer.valueOf(l8c.ie));
        hashSet.add(Integer.valueOf(l8c.he));
        hashSet.add(Integer.valueOf(l8c.fe));
        hashSet.add(Integer.valueOf(l8c.gc));
        hashSet.add(Integer.valueOf(l8c.ee));
        hashSet.add(Integer.valueOf(l8c.fc));
        hashSet.add(Integer.valueOf(l8c.de));
        hashSet.add(Integer.valueOf(l8c.ec));
        hashSet.add(Integer.valueOf(l8c.ce));
        hashSet.add(Integer.valueOf(l8c.Xb));
        hashSet.add(Integer.valueOf(l8c.Wb));
        hashSet.add(Integer.valueOf(l8c.be));
        hashSet.add(Integer.valueOf(l8c.ae));
        hashSet.add(Integer.valueOf(l8c.Yb));
        hashSet.add(Integer.valueOf(l8c.ac));
        hashSet.add(Integer.valueOf(l8c.Zb));
        hashSet.add(Integer.valueOf(l8c.Xd));
        hashSet.add(Integer.valueOf(l8c.Wd));
        hashSet.add(Integer.valueOf(l8c.Zd));
        hashSet.add(Integer.valueOf(l8c.dc));
        hashSet.add(Integer.valueOf(l8c.Yd));
        hashSet.add(Integer.valueOf(l8c.Vd));
        hashSet.add(Integer.valueOf(l8c.cc));
        hashSet.add(Integer.valueOf(l8c.bc));
        hashSet.add(Integer.valueOf(l8c.Sd));
        hashSet.add(Integer.valueOf(l8c.Rd));
        hashSet.add(Integer.valueOf(l8c.Sb));
        hashSet.add(Integer.valueOf(l8c.Od));
        hashSet.add(Integer.valueOf(l8c.Rb));
        hashSet.add(Integer.valueOf(l8c.Nd));
        hashSet.add(Integer.valueOf(l8c.Md));
        hashSet.add(Integer.valueOf(l8c.Qb));
        hashSet.add(Integer.valueOf(l8c.Ld));
        hashSet.add(Integer.valueOf(l8c.Pb));
        hashSet.add(Integer.valueOf(l8c.Kd));
        hashSet.add(Integer.valueOf(l8c.Ob));
        hashSet.add(Integer.valueOf(l8c.Jd));
        hashSet.add(Integer.valueOf(l8c.Id));
        hashSet.add(Integer.valueOf(l8c.Gd));
        hashSet.add(Integer.valueOf(l8c.Cd));
        hashSet.add(Integer.valueOf(l8c.Kb));
        hashSet.add(Integer.valueOf(l8c.Bd));
        hashSet.add(Integer.valueOf(l8c.Kc));
        hashSet.add(Integer.valueOf(l8c.Ad));
        hashSet.add(Integer.valueOf(l8c.Jb));
        hashSet.add(Integer.valueOf(l8c.zd));
        hashSet.add(Integer.valueOf(l8c.hd));
        hashSet.add(Integer.valueOf(l8c.yd));
        hashSet.add(Integer.valueOf(l8c.xd));
        hashSet.add(Integer.valueOf(l8c.wd));
        hashSet.add(Integer.valueOf(l8c.ud));
        hashSet.add(Integer.valueOf(l8c.td));
        hashSet.add(Integer.valueOf(l8c.sd));
        hashSet.add(Integer.valueOf(l8c.rd));
        hashSet.add(Integer.valueOf(l8c.qd));
        hashSet.add(Integer.valueOf(l8c.ka));
        hashSet.add(Integer.valueOf(l8c.l7));
        hashSet.add(Integer.valueOf(l8c.tb));
        hashSet.add(Integer.valueOf(l8c.pd));
        hashSet.add(Integer.valueOf(l8c.od));
        hashSet.add(Integer.valueOf(l8c.Gb));
        hashSet.add(Integer.valueOf(l8c.nd));
        hashSet.add(Integer.valueOf(l8c.md));
        hashSet.add(Integer.valueOf(l8c.ld));
        hashSet.add(Integer.valueOf(l8c.Fb));
        hashSet.add(Integer.valueOf(l8c.Eb));
        hashSet.add(Integer.valueOf(l8c.kd));
        hashSet.add(Integer.valueOf(l8c.jd));
        hashSet.add(Integer.valueOf(l8c.Db));
        hashSet.add(Integer.valueOf(l8c.ed));
        hashSet.add(Integer.valueOf(l8c.dd));
        hashSet.add(Integer.valueOf(l8c.zb));
        hashSet.add(Integer.valueOf(l8c.yb));
        hashSet.add(Integer.valueOf(l8c.xb));
        hashSet.add(Integer.valueOf(l8c.wb));
        hashSet.add(Integer.valueOf(l8c.vb));
        hashSet.add(Integer.valueOf(l8c.ub));
        hashSet.add(Integer.valueOf(l8c.Sc));
        hashSet.add(Integer.valueOf(l8c.Qc));
        hashSet.add(Integer.valueOf(l8c.Pc));
        hashSet.add(Integer.valueOf(l8c.Xc));
        hashSet.add(Integer.valueOf(l8c.Vc));
        hashSet.add(Integer.valueOf(l8c.Uc));
        hashSet.add(Integer.valueOf(l8c.mb));
        hashSet.add(Integer.valueOf(l8c.lb));
        hashSet.add(Integer.valueOf(l8c.Oc));
        hashSet.add(Integer.valueOf(l8c.la));
        hashSet.add(Integer.valueOf(l8c.i8));
        hashSet.add(Integer.valueOf(l8c.h8));
        hashSet.add(Integer.valueOf(l8c.g8));
        hashSet.add(Integer.valueOf(l8c.f8));
        hashSet.add(Integer.valueOf(l8c.e8));
        hashSet.add(Integer.valueOf(l8c.d8));
        hashSet.add(Integer.valueOf(l8c.c8));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.ad));
        hashSet.add(Integer.valueOf(l8c.Zc));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.ja));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.v8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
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
        cqa d = cqa.d(messageMedia, this.p6, this.J5, this.q4, null, null, z, i2);
        d.K = e7();
        d.S = j;
        d.T = q7();
        d.V = this.C5;
        getSendMessagesHelper().q0(d);
        if (this.k4 == 0) {
            ka(false);
        }
        if (i == 0 || i == 1) {
            K4();
        }
        if (this.M5) {
            this.m6 = true;
        }
    }

    public final boolean b5() {
        boolean z;
        TLRPC.ChatFull chatFull = this.x8;
        if (chatFull != null && chatFull.boosts_unrestrict > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            cn.x1(getParentActivity().getCurrentFocus());
            rh6.j1(this, this.W1, this.X1, this.p6, false);
        }
        return z;
    }

    public final float b7() {
        yx1 yx1Var = this.La;
        if (yx1Var != null) {
            this = yx1Var;
        }
        ju1 ju1Var = this.I1;
        if (ju1Var == null) {
            return 0.0f;
        }
        return ju1Var.b;
    }

    public final boolean b8() {
        if (this.k4 == 1) {
            return true;
        }
        return false;
    }

    public final void b9(java.lang.String r9, defpackage.fi7 r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.b9(java.lang.String, fi7, boolean):void");
    }

    public final void ba(long j, long j2) {
        ygb.v(this.currentAccount, false).z(j, j2, new gq1(this, j, j2, (byte) 0));
    }

    public final boolean bb(TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline) {
        if (this.D8 != 0 && !tL_inlineButtonTypeSwitchInline.same_peer && this.parentLayout != null) {
            String str = "@" + this.f.username + " " + tL_inlineButtonTypeSwitchInline.query;
            if (this.D8 == this.p6) {
                this.D8 = 0L;
                this.e0.setFieldText(str);
                return true;
            }
            getMediaDataController().V1(this.D8, 0L, str, null, null, null, null, 0L, false, false, null);
            if (this.parentLayout.getFragmentStack().size() > 1) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 2);
                if ((eVar instanceof yx1) && ((yx1) eVar).p6 == this.D8) {
                    finishFragment();
                    return true;
                }
                Bundle bundle = new Bundle();
                boolean B = km3.B(this.D8);
                long j = this.D8;
                if (B) {
                    bundle.putInt("enc_id", (int) (j & 4294967295L));
                } else {
                    boolean D = km3.D(j);
                    long j2 = this.D8;
                    if (D) {
                        bundle.putLong("user_id", j2);
                    } else {
                        bundle.putLong("chat_id", -j2);
                    }
                }
                H4();
                presentFragment(new yx1(bundle), true);
            }
            return true;
        }
        return false;
    }

    public final void bc() {
        fi7 fi7Var = null;
        for (int i = 1; i >= 0; i--) {
            SparseArray[] sparseArrayArr = this.s6;
            if (fi7Var == null && sparseArrayArr[i].size() != 0) {
                fi7Var = (fi7) this.K6[i].get(sparseArrayArr[i].keyAt(0));
            }
            sparseArrayArr[i].clear();
            this.t6[i].clear();
            this.u6[i].clear();
        }
        if (getParentActivity() != null && fi7Var != null && ((fi7.d5(fi7Var.k) || fi7Var.s4()) && fi7Var.I0() != null)) {
            TLRPC.Document I0 = fi7Var.I0();
            ok4.I(this.currentAccount);
            File M = ok4.M(I0, null, false, true);
            TLRPC.Message message = fi7Var.k;
            if (message != null && message.attachPath != null && (M == null || !M.exists())) {
                M = new File(fi7Var.k.attachPath);
            }
            if (M != null && M.exists()) {
                Intent intent = new Intent("android.intent.action.SEND");
                if (!fi7.X4(fi7Var.k) && !fi7Var.s4()) {
                    intent.setType(fi7Var.x1());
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
                        tk4.g(e, true);
                    }
                } else {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(M));
                }
                getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131745012, null)), 500);
            }
        }
        H7();
        ud(0, true);
        Ud(false);
        Hd();
    }

    public final void bd(boolean r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.bd(boolean):void");
    }

    @Override
    public final long c() {
        int i;
        if (!this.B4 && (i = this.k4) != 3 && i != 5 && i != 8) {
            return 0L;
        }
        return this.w4;
    }

    public final void c5() {
        eg2 eg2Var;
        vv1 vv1Var;
        int i;
        if (!this.ad && this.Y3 && this.E0.K && getParentActivity() != null) {
            int[] iArr = new int[2];
            int childCount = this.E0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.E0.getChildAt(childCount);
                    if (childAt instanceof eg2) {
                        eg2Var = (eg2) childAt;
                        if (eg2Var.getMessageObject() != null && eg2Var.getMessageObject().k != null && eg2Var.getMessageObject().k.video_processing_pending) {
                            if (eg2Var.getCurrentPosition() != null) {
                                if (eg2Var.getMessageObject() != null && (eg2Var.getCurrentPosition().l & 8) != 0) {
                                    int i2 = eg2Var.getCurrentPosition().l;
                                    if (eg2Var.getMessageObject().a4()) {
                                        i = 1;
                                    } else {
                                        i = 2;
                                    }
                                    if ((i2 & i) == 0) {
                                        continue;
                                    }
                                }
                            }
                            eg2Var.getLocationInWindow(iArr);
                            float timeY = eg2Var.getTimeY() + iArr[1];
                            if (timeY >= cn.M(240.0f) && timeY <= (cn.q.y - cn.M(25.0f)) - cn.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    eg2Var = null;
                    break;
                }
            }
            if (eg2Var != null) {
                this.ad = true;
                vv1 vv1Var2 = new vv1(this, getParentActivity());
                vv1Var2.r(true);
                vv1Var2.O = Layout.Alignment.ALIGN_CENTER;
                vv1Var2.d = 3500L;
                vv1Var2.a0 = true;
                vv1Var2.e = true;
                vv1Var2.h = cn.M(150.0f);
                vv1Var2.s(8.0f);
                this.U1 = vv1Var2;
                vv1Var2.v(xo6.M0(2131743044, null));
                this.U1.l(this.P, null);
                this.q1.addView(this.U1, mgf.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                eg2Var.getLocationInWindow(iArr);
                this.V1 = eg2Var.getTimeY() + iArr[1];
                this.U1.setTranslationY(((-vv1Var.getTop()) - cn.M(120.0f)) + this.V1);
                this.U1.q(0.0f, (eg2Var.V9 / 2.0f) + (-cn.M(16.0f)) + iArr[0] + eg2Var.X9);
                this.U1.y();
                return;
            }
            cn.r(new d10(this, (byte) 12));
            cn.h3(new d10(this, (byte) 12), 2000L);
        }
    }

    public final void c6() {
        if (this.b4 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i = this.k4;
        if (i == 3) {
            tL_message.message = xo6.M0(2131745453, null);
        } else if (i == 9) {
            tL_message.message = xo6.M0(2131742236, null);
        } else {
            tL_message.message = xo6.M0(2131752614, null);
        }
        tL_message.id = 0;
        fi7 fi7Var = new fi7(this.currentAccount, tL_message, false, false);
        this.b4 = fi7Var;
        fi7Var.D = 10;
        fi7Var.U = fe2.b;
    }

    public final int c7(fi7 fi7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (getParentActivity() == null) {
            return 0;
        }
        eg2 eg2Var = this.Q9;
        if (eg2Var == null) {
            eg2 eg2Var2 = new eg2(getParentActivity(), this.currentAccount, true, this.kb, this.Ma);
            this.Q9 = eg2Var2;
            eg2Var = eg2Var2;
        }
        if (this.e == null && !uwc.D(this.f)) {
            z2 = false;
        } else {
            z2 = true;
        }
        eg2Var.l6 = z2;
        eg2 eg2Var3 = this.Q9;
        int i = this.k4;
        if (i == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        eg2Var3.n6 = z3;
        if (i == 3 && this.xb) {
            z4 = true;
        } else {
            z4 = false;
        }
        eg2Var3.o6 = z4;
        TLRPC.User user = this.f;
        if (user != null && user.bot) {
            z5 = true;
        } else {
            z5 = false;
        }
        eg2Var3.p6 = z5;
        if (hh2.T(this.e) && this.e.megagroup) {
            z6 = true;
        }
        eg2Var3.q6 = z6;
        this.Q9.e7 = X7();
        this.Q9.f7 = l8();
        this.Q9.g7 = k8();
        return this.Q9.q0(fi7Var, (ai7) this.T6.f(fi7Var.g1()), z);
    }

    public boolean c8() {
        if (this.q1.getKeyboardHeight() > cn.M(20.0f)) {
            return true;
        }
        return false;
    }

    public final void c9(String str) {
        o.c(str, this.currentAccount, this.q1, null, this.Ma);
    }

    public final void ca(ArrayList arrayList) {
        imc imcVar;
        if (arrayList != null && (imcVar = this.k2) != null && imcVar.a0) {
            for (int i = 0; i < arrayList.size(); i++) {
                fi7 fi7Var = (fi7) arrayList.get(i);
                if (fi7Var != null && fi7Var.D == 36) {
                    TLRPC.MessageMedia r1 = fi7.r1(fi7Var.k);
                    ConcurrentHashMap concurrentHashMap = ood.a;
                    if (r1 instanceof TLRPC.TL_messageMediaWidget) {
                        if (!fi7Var.X2) {
                            fi7Var.X2 = true;
                            fi7Var.o0(null);
                        }
                    }
                }
                if (fi7Var != null && yxa.B0 && !fi7Var.a4() && fi7Var.g1() != 0 && !fi7Var.X2) {
                    fi7Var.X2 = true;
                    fi7Var.o0(null);
                }
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        jlc jlcVar;
        dj9 dj9Var;
        tz1 tz1Var;
        if ((this.k4 != 5 || (!this.Q6.isEmpty() && this.w4 != 0)) && (((jlcVar = this.r0) == null || (jlcVar.y <= 0.0f && !jlcVar.f0)) && !this.G9 && !this.Od.f && this.S9)) {
            lu1 lu1Var = this.e0;
            if (!lu1Var.x3 && ((!lu1Var.g1 || (tz1Var = lu1Var.i1) == null || tz1Var.getVisibility() != 0) && ((!lu1Var.N0() || !lu1Var.p0.w) && !e.hasSheets(lu1Var.H3) && this.va == 0.0f && ((dj9Var = this.Fa) == null || !dj9Var.a())))) {
                return true;
            }
        }
        return false;
    }

    public final void cb(int i, fi7 fi7Var) {
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = xo6.u(fi7Var.k.date, false);
        tL_message.id = 0;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(fi7Var.k.date * 1000);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        tL_message.date = (int) (calendar.getTimeInMillis() / 1000);
        fi7 fi7Var2 = new fi7(this.currentAccount, tL_message, false, false);
        fi7Var2.D = 10;
        fi7Var2.U = fe2.b;
        fi7Var2.l0 = true;
        fi7Var2.m1 = x7(fi7Var.X);
        this.H0.T.add(i, fi7Var2);
    }

    public final void cc(int i, fi7 fi7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ma, getParentActivity());
        String M0 = xo6.M0(2131744973, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        TLRPC.User user = this.f;
        if (user != null) {
            if (user.bot) {
                efVar.X = xo6.M0(2131754022, null);
            } else {
                String j = xyb.j(new StringBuilder("+"), getUserConfig().f().phone, ao8.g());
                TLRPC.User user2 = this.f;
                efVar.X = cn.W2(xo6.a0("AreYouSureShareMyContactInfoUser", null, 2131754020, j, j03.m(0, user2.first_name, user2.last_name)));
            }
        } else {
            efVar.X = xo6.M0(2131754023, null);
        }
        alertDialog$Builder.j(xo6.M0(2131745014, null), new xg(this, i, fi7Var, (byte) 3));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        showDialog(efVar);
    }

    public final void cd() {
        bd(false);
    }

    @Override
    public final android.view.View createView(android.content.Context r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.createView(android.content.Context):android.view.View");
    }

    public final void d5(boolean z) {
        if (this.j7 == 0) {
            if (z && !this.k7.isEmpty()) {
                this.j7 = System.currentTimeMillis();
            } else {
                this.j7 = 1L;
            }
            n8();
            vt1 vt1Var = this.E0;
            if (vt1Var != null) {
                vt1Var.invalidate();
            }
        }
    }

    public final void d6() {
        if (this.c4 != null) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.message = xo6.M0(2131742237, null);
        tL_message.id = 0;
        fi7 fi7Var = new fi7(this.currentAccount, tL_message, false, false);
        this.c4 = fi7Var;
        fi7Var.D = 10;
        fi7Var.U = fe2.b;
    }

    public final boolean d8() {
        if (hh2.V(this.e) && !q8() && this.k4 == 0 && getMessagesController().J3()) {
            return true;
        }
        return false;
    }

    public final void d9(String str) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", j03.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void da() {
        this.V4 = true;
        if (this.I6) {
            et7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new g60(messagesStorage, c(), this.p6, new dq1(this, (byte) 1), (byte) 11));
            return;
        }
        et7 messagesStorage2 = getMessagesStorage();
        TLMethod_messages_getUnreadMentions tLMethod_messages_getUnreadMentions = new TLMethod_messages_getUnreadMentions();
        tLMethod_messages_getUnreadMentions.peer = getMessagesController().m1(this.p6);
        tLMethod_messages_getUnreadMentions.limit = 1;
        if (this.B4) {
            tLMethod_messages_getUnreadMentions.top_msg_id = (int) this.w4;
            tLMethod_messages_getUnreadMentions.flags |= 1;
        }
        tLMethod_messages_getUnreadMentions.add_offset = this.H6 - 1;
        getConnectionsManager().sendRequest(tLMethod_messages_getUnreadMentions, new ln(this, messagesStorage2, (byte) 15));
    }

    public final void db(Bundle bundle, fi7 fi7Var) {
        TLRPC.Peer peer;
        TLRPC.Chat chat = this.e;
        if (chat != null && hh2.V(chat) && !hh2.p0(this.e)) {
            TLRPC.Chat chat2 = this.e;
            if (chat2.broadcast_messages_allowed && chat2.linked_monoforum_id != 0 && getMessagesController().N0(Long.valueOf(this.e.linked_monoforum_id)) != null && !hh2.z(this.currentAccount, 24, -this.e.linked_monoforum_id)) {
                pq7 messagesController = getMessagesController();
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
        TLRPC.Message message = fi7Var.k;
        if (message != null) {
            peer = message.from_id;
        } else {
            peer = null;
        }
        long n = km3.n(peer);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        if (i != 0 && n != a() && n != getUserConfig().e() && i > 0) {
            bundle.putLong("reply_to_author", n);
        }
    }

    public final boolean dc() {
        if (Z7() && this.J5 == null && this.L5 == null) {
            if (this.k4 != 8 && Z7() && this.e != null) {
                TLRPC.TL_forumTopic g = getMessagesController().m4.g(this.e.id, 1L);
                if (this.k4 != 8) {
                    if (g != null) {
                        if (g.closed && !hh2.i(this.currentAccount, this.e, g)) {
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

    public final void dd() {
        float f;
        int i;
        float f2;
        a51 a51Var;
        xu1 xu1Var;
        lu1 lu1Var;
        if (this.la && this.E0 != null) {
            if (this.Xa <= 0 || this.mb != 0.0f) {
                float y7 = y7(cn.M(7.0f));
                if (this.Pb) {
                    f = cn.M(55.0f);
                } else {
                    f = 0.0f;
                }
                float max = Math.max(y7, f);
                wu1 wu1Var = this.H1;
                if (wu1Var != null) {
                    i = cn.M(wu1Var.I * 35.0f);
                } else {
                    i = 0;
                }
                float b7 = (b7() * cn.M(43.0f)) + max + i;
                float f3 = this.X9;
                this.Y9 = b7;
                this.X9 = z7(emc.a) + cn.M(4.0f) + this.aa + b7;
                if (this.actionBar.getVisibility() == 0 || this.La != null) {
                    this.X9 += this.actionBar.getMeasuredHeight();
                }
                this.Z9 = 0;
                this.X9 = this.X9 + this.ib + this.ba;
                if (this.mb != 0.0f && (lu1Var = this.e0) != null && lu1Var.getVisibility() == 0) {
                    float f4 = this.X9;
                    f2 = this.mb * (this.e0.getMeasuredHeight() - cn.M(44.0f));
                    this.X9 = f4 - f2;
                } else {
                    f2 = 0.0f;
                }
                fo1 fo1Var = this.s3;
                if (fo1Var != null) {
                    fo1Var.setTranslationY(((this.E0.getTranslationY() + this.X9) + this.ia) - cn.M(30.0f));
                    float f5 = this.X9;
                    float f6 = this.ia;
                    this.X9 = f5 + f6;
                    this.Z9 = (int) (this.Z9 + f6);
                }
                cu1 cu1Var = this.q3;
                if (cu1Var != null) {
                    cu1Var.setTranslationY((((this.E0.getTranslationY() - f2) + this.X9) + this.ca) - cn.M(4.0f));
                    gd();
                }
                hd();
                vt1 vt1Var = this.E0;
                if (vt1Var != null && this.G0 != null && this.H0 != null) {
                    int paddingTop = vt1Var.getPaddingTop();
                    int paddingBottom = this.E0.getPaddingBottom();
                    F5();
                    if (this.E0.getPaddingTop() != paddingTop || this.E0.getPaddingBottom() != paddingBottom) {
                        V7();
                    }
                    this.E0.setTopGlowOffset((int) ((this.X9 - this.Z9) - cn.M(4.0f)));
                    if (this.fa != 0) {
                        if (SystemClock.elapsedRealtime() > this.ga) {
                            this.fa = 0;
                        } else if (this.X9 > f3) {
                            int childCount = this.E0.getChildCount();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= childCount) {
                                    break;
                                }
                                View childAt = this.E0.getChildAt(i2);
                                if (childAt instanceof eg2) {
                                    eg2 eg2Var = (eg2) childAt;
                                    if (eg2Var.getMessageObject() != null && eg2Var.getMessageObject().i1() == this.fa) {
                                        float f7 = this.X9;
                                        float min = Math.min(f7 - f3, (f7 - childAt.getY()) - eg2Var.getVoiceHeaderTop());
                                        if (min > 0.0f) {
                                            this.E0.scrollBy(0, -((int) Math.ceil(min)));
                                        }
                                    }
                                }
                                i2++;
                            }
                        }
                    }
                    if (f3 != this.X9 && this.Mb == 0) {
                        int childCount2 = this.E0.getChildCount();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= childCount2) {
                                break;
                            }
                            View childAt2 = this.E0.getChildAt(i3);
                            this.E0.getClass();
                            if (RecyclerView.U(childAt2) == this.H0.b() - 1) {
                                float f8 = this.X9;
                                if (childAt2.getTop() > f8) {
                                    this.E0.scrollBy(0, (int) (childAt2.getTop() - f8));
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                    if (!q8() && !this.V4 && this.Mb == 0 && this.h8 != null && this.E0 != null && ((xu1Var = this.i2) == null || xu1Var.getVisibility() != 0)) {
                        this.E0.scrollBy(0, (int) (f3 - this.X9));
                    }
                }
                this.la = false;
                w51 w51Var = w51.x;
                if (w51Var != null && (a51Var = w51Var.e) != null) {
                    a51Var.updatePosition();
                }
                F5();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, final Object... objArr) {
        long j;
        fi7 fi7Var;
        TLRPC.MessageReplies messageReplies;
        fi7 fi7Var2;
        hx5 hx5Var;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull b2;
        TLRPC.User a2;
        boolean z;
        TLRPC.User a22;
        qt1 qt1Var;
        lu1 lu1Var;
        TLRPC.Chat chat;
        t04 editField;
        boolean z2;
        boolean z3;
        iob iobVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        int i3;
        lu1 lu1Var2;
        yx1 yx1Var = this;
        if (i == j38.C) {
            yx1Var.A6(objArr);
            return;
        }
        if (i == j38.s4) {
            vt1 vt1Var = yx1Var.E0;
            if (vt1Var != null) {
                vt1Var.n1();
            }
            hh7 hh7Var = yx1Var.ua;
            if (hh7Var != null) {
                hh7Var.invalidate();
            }
        } else {
            r2 = false;
            r2 = false;
            r2 = false;
            boolean z4 = false;
            r2 = false;
            boolean z5 = false;
            int i4 = 0;
            if (i == j38.H) {
                if (((Integer) objArr[0]).intValue() == yx1Var.classGuid) {
                    Object obj = objArr[2];
                    if ((obj instanceof TLRPC.TL_error) && "FROZEN_METHOD_INVALID".equals(((TLRPC.TL_error) obj).text)) {
                        yx1Var.finishFragment();
                        i5.b(yx1Var.currentAccount);
                    }
                }
            } else if (i == j38.y3) {
                if (objArr.length > 0) {
                    z2 = ((Boolean) objArr[0]).booleanValue();
                } else {
                    z2 = false;
                }
                f71 f71Var = yx1Var.c2;
                if (f71Var != null && f71Var.isShowing()) {
                    yx1Var.c2.V(true);
                }
                if (z2 && (lu1Var2 = yx1Var.e0) != null && lu1Var2.Z0()) {
                    yx1Var.e0.Q0(true);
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
                        Dialog dialog = yx1Var.visibleDialog;
                        if ((dialog instanceof iob) && (tL_messages_stickerSet = (iobVar = (iob) dialog).L1) != null && (stickerSet = tL_messages_stickerSet.set) != null && stickerSet.id == stickerSet2.id) {
                            iobVar.L1 = (TLRPC.TL_messages_stickerSet) objArr[1];
                            if (iobVar.m1 != null) {
                                iobVar.R0();
                                iobVar.P0();
                                iobVar.m1.f();
                            }
                            iobVar.O0();
                            x57.e0(iobVar.a).t1(iobVar.L1);
                            iobVar.z0();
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
                                    d61 d61Var = new d61(iobVar.c, yx1Var.resourceProvider);
                                    if (z3) {
                                        i3 = 2131744294;
                                    } else {
                                        i3 = 2131744295;
                                    }
                                    w51 q = d61Var.q(document, xo6.a0(null, null, i3, stickerSet2.title));
                                    q.j = 2750;
                                    q.k(true);
                                }
                            }
                        } else {
                            final iob iobVar2 = new iob(yx1Var.getParentActivity(), yx1Var, tL_inputStickerSetID, null, yx1Var.e0, yx1Var.Ma);
                            final boolean z6 = z3;
                            yx1Var = this;
                            iobVar2.setOnShowListener(new DialogInterface.OnShowListener() {
                                @Override
                                public final void onShow(DialogInterface dialogInterface) {
                                    yx1.this.g9(objArr, iobVar2, z6, stickerSet2);
                                }
                            });
                            yx1Var.showDialog(iobVar2);
                        }
                    }
                }
            } else if (i == j38.r4) {
                vt1 vt1Var2 = yx1Var.E0;
                if (vt1Var2 != null) {
                    vt1Var2.n1();
                }
                TextView textView = yx1Var.j3;
                if (textView != null) {
                    textView.invalidate();
                }
                for (int i5 = 0; i5 < 2; i5++) {
                    p5b p5bVar = yx1Var.W2[i5];
                    if (p5bVar != null) {
                        p5bVar.invalidate();
                    }
                }
                du1 du1Var = yx1Var.b2;
                if (du1Var != null) {
                    du1Var.getListView().n1();
                }
                ew ewVar = yx1Var.e4;
                if (ewVar != null) {
                    ewVar.n1();
                }
                UndoView undoView = yx1Var.R3;
                if (undoView != null) {
                    undoView.invalidate();
                }
                lu1 lu1Var3 = yx1Var.e0;
                if (lu1Var3 != null && (editField = lu1Var3.getEditField()) != null) {
                    int currentTextColor = editField.getCurrentTextColor();
                    editField.setTextColor(-1);
                    editField.setTextColor(currentTextColor);
                }
                mx1[] mx1VarArr = yx1Var.X2;
                mx1 mx1Var = mx1VarArr[0];
                if (mx1Var != null) {
                    mx1Var.invalidate();
                }
                mx1 mx1Var2 = mx1VarArr[1];
                if (mx1Var2 != null) {
                    mx1Var2.invalidate();
                }
            } else if (i == j38.V1) {
                ConnectionsManager.getInstance(i2).getConnectionState();
            } else if (i == j38.i1) {
                Long l = (Long) objArr[0];
                if (yx1Var.x8 != null && (chat = yx1Var.e) != null && chat.id == l.longValue()) {
                    yx1Var.x8.online_count = ((Integer) objArr[1]).intValue();
                    qt1 qt1Var2 = yx1Var.t1;
                    if (qt1Var2 != null) {
                        qt1Var2.m();
                        yx1Var.t1.n(false);
                    }
                }
            } else if (i == j38.F) {
                if (((Long) objArr[0]).longValue() == yx1Var.p6 && (lu1Var = yx1Var.e0) != null) {
                    lu1Var.P2(false, true);
                }
            } else if (i == j38.o3) {
                lu1 lu1Var4 = yx1Var.e0;
                if (lu1Var4 != null) {
                    lu1Var4.Q2();
                }
            } else if (i == 2) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i6 = pq7.A5;
                int i7 = intValue & 1;
                if (i7 != 0 || (intValue & 16) != 0 || (524288 & intValue) != 0) {
                    if (yx1Var.e != null) {
                        TLRPC.Chat N0 = yx1Var.getMessagesController().N0(Long.valueOf(yx1Var.e.id));
                        if (N0 != null) {
                            yx1Var.e = N0;
                        }
                    } else if (yx1Var.f != null && (a2 = yx1Var.getMessagesController().a2(Long.valueOf(yx1Var.f.id))) != null) {
                        yx1Var.f = a2;
                    }
                    yx1Var.Kd(true);
                }
                if (!yx1Var.q8() && ((intValue & 32) != 0 || (intValue & 4) != 0)) {
                    if (yx1Var.e != null && (qt1Var = yx1Var.t1) != null) {
                        qt1Var.m();
                    }
                    z = true;
                } else {
                    z = false;
                }
                if ((intValue & 2) != 0 || (intValue & 8) != 0 || i7 != 0) {
                    yx1Var.s();
                    yx1Var.Ud(false);
                }
                if ((intValue & 64) != 0) {
                    z = true;
                }
                if ((intValue & 8192) != 0 && yx1Var.e != null) {
                    yx1Var.e8();
                    TLRPC.Chat N02 = yx1Var.getMessagesController().N0(Long.valueOf(yx1Var.e.id));
                    if (N02 != null) {
                        yx1Var.e = N02;
                        yx1Var.e8();
                        z = !yx1Var.q8();
                        yx1Var.bd(false);
                        lu1 lu1Var5 = yx1Var.e0;
                        if (lu1Var5 != null) {
                            lu1Var5.S1(yx1Var.currentAccount, yx1Var.p6);
                        }
                        da4 da4Var = yx1Var.X3;
                        if (da4Var != null) {
                            da4Var.j();
                        }
                    }
                }
                TLRPC.User user = yx1Var.f;
                if (user != null && uwc.w(user) && (a22 = yx1Var.getMessagesController().a2(Long.valueOf(yx1Var.f.id))) != null) {
                    yx1Var.f = a22;
                }
                if (yx1Var.k2 != null) {
                    boolean O4 = yx1Var.O4();
                    imc imcVar = yx1Var.k2;
                    if (imcVar.c != O4) {
                        imcVar.setTabsEnabled(O4);
                        if (yx1Var.r0 != null && !yx1Var.r8()) {
                            yx1Var.r0.d();
                        }
                        yx1Var.Rd();
                    }
                }
                qt1 qt1Var3 = yx1Var.t1;
                if (qt1Var3 != null && z) {
                    qt1Var3.n(true);
                }
                if ((intValue & 130) != 0) {
                    yx1Var.Nd(true);
                }
                t7 t7Var = yx1Var.n0;
                if (t7Var != null) {
                    if (hh2.T(yx1Var.e) && !hh2.p0(yx1Var.e)) {
                        long j2 = yx1Var.e.linked_monoforum_id;
                        if (j2 != 0 && hh2.z(yx1Var.currentAccount, 24, -j2)) {
                            z4 = true;
                        }
                    }
                    t7Var.Q(70, z4);
                }
            } else if (i == 1) {
                tk4.b("ChatActivity didReceiveNewMessages start");
                long longValue = ((Long) objArr[0]).longValue();
                ArrayList arrayList = (ArrayList) objArr[1];
                if (!yx1Var.xb) {
                    if (longValue == yx1Var.p6) {
                        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
                        int intValue2 = ((Integer) objArr[3]).intValue();
                        int i8 = yx1Var.k4;
                        if (intValue2 != i8 && i8 != 3 && i8 != 8) {
                            if (i8 != 1 && intValue2 == 1 && !yx1Var.isPaused && LaunchActivity.T() == yx1Var && yx1Var.B5 == null && !arrayList.isEmpty() && ((fi7) arrayList.get(0)).i1() < 0) {
                                int i1 = ((fi7) arrayList.get(0)).i1();
                                if (((fi7) arrayList.get(0)).k != null && ((fi7) arrayList.get(0)).k.video_processing_pending) {
                                    z5 = true;
                                }
                                yx1Var.Ga(i1, z5);
                            }
                            tk4.b("ChatActivity didReceiveNewMessages return: opened scheduled messages");
                        } else {
                            if (!booleanValue && !yx1Var.Gd && yx1Var.f != null && yx1Var.a() != yx1Var.getUserConfig().e() && (b2 = yx1Var.getMessagesController().b2(yx1Var.f.id)) != null && b2.send_paid_messages_stars > 0) {
                                int size = arrayList.size();
                                while (true) {
                                    if (i4 >= size) {
                                        break;
                                    }
                                    fi7 fi7Var3 = (fi7) arrayList.get(i4);
                                    if (fi7Var3.i1() > 0 && !fi7Var3.Z3() && !fi7Var3.C4()) {
                                        yx1Var.Gd = true;
                                        yx1Var.getMessagesController().j3(yx1Var.f, yx1Var.classGuid, true, null);
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            yx1Var.Xa(arrayList, true);
                        }
                    } else if (hh2.T(yx1Var.e) && !yx1Var.e.megagroup && (chatFull = yx1Var.x8) != null && longValue == (-chatFull.linked_chat_id)) {
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            fi7 fi7Var4 = (fi7) arrayList.get(i9);
                            if (fi7Var4.p4()) {
                                yx1Var.R6.put(fi7Var4.i1(), fi7Var4);
                            }
                        }
                        yx1Var.O5();
                    }
                    tk4.b("ChatActivity didReceiveNewMessages return: done");
                }
            } else if (i == j38.E) {
                yx1Var.ea(true);
            } else if (i == j38.D) {
                yx1Var.F4();
            } else if (i == j38.s) {
                if (objArr != null && objArr.length > 0) {
                    if (((Long) objArr[0]).longValue() == yx1Var.p6) {
                        yx1Var.finishFragment();
                    }
                } else if (cn.S1() && (hx5Var = yx1Var.parentLayout) != null && hx5Var.getFragmentStack().size() > 1) {
                    yx1Var.finishFragment();
                } else {
                    yx1Var.removeSelfFromStack(true);
                }
            } else if (i == j38.t) {
                long longValue2 = ((Long) objArr[0]).longValue();
                boolean booleanValue2 = ((Boolean) objArr[1]).booleanValue();
                if (longValue2 == yx1Var.a() && (booleanValue2 || yx1Var.parentLayout.getLastFragment() != yx1Var)) {
                    if (yx1Var.parentLayout.getLastFragment() == yx1Var) {
                        yx1Var.finishFragment();
                    } else {
                        yx1Var.removeSelfFromStack(true);
                    }
                }
            } else {
                int i10 = j38.A;
                SparseArray[] sparseArrayArr = yx1Var.K6;
                if (i == i10) {
                    long longValue3 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat2 = yx1Var.e;
                    if (chat2 != null && chat2.id == longValue3 && (fi7Var2 = (fi7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && fi7Var2.G2()) {
                        int intValue3 = ((Integer) objArr[2]).intValue();
                        if (yx1Var.M5) {
                            vo1 vo1Var = yx1Var.H4;
                            if (vo1Var != null) {
                                cn.r(vo1Var);
                                yx1Var.H4 = null;
                            }
                            fi7Var2.k.replies.read_max_id = intValue3;
                        } else {
                            vo1 vo1Var2 = new vo1(yx1Var, fi7Var2, intValue3);
                            yx1Var.H4 = vo1Var2;
                            cn.h3(vo1Var2, 500L);
                        }
                    }
                } else if (i == j38.B) {
                    long longValue4 = ((Long) objArr[0]).longValue();
                    TLRPC.Chat chat3 = yx1Var.e;
                    if (chat3 != null && chat3.id == longValue4 && (fi7Var = (fi7) sparseArrayArr[0].get(((Integer) objArr[1]).intValue())) != null && (messageReplies = fi7Var.k.replies) != null) {
                        Integer num = (Integer) objArr[2];
                        messageReplies.replies = num.intValue() + messageReplies.replies;
                        if (num.intValue() > 0) {
                            TLRPC.Peer B1 = yx1Var.getMessagesController().B1(hh2.M(yx1Var.e, yx1Var.getMessagesController().O0(yx1Var.e.id), false));
                            int size3 = fi7Var.k.replies.recent_repliers.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size3) {
                                    break;
                                } else if (fi7.F1(fi7Var.k.replies.recent_repliers.get(i11)) == fi7.F1(B1)) {
                                    fi7Var.k.replies.recent_repliers.remove(i11);
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                            fi7Var.k.replies.recent_repliers.add(0, B1);
                        }
                        TLRPC.MessageReplies messageReplies2 = fi7Var.k.replies;
                        if (messageReplies2.replies < 0) {
                            messageReplies2.replies = 0;
                        }
                    }
                } else {
                    int i12 = j38.z;
                    int i13 = j38.y;
                    if ((i == i13 || i == i12) && yx1Var.p6 == ((Long) objArr[0]).longValue()) {
                        if (i == i13) {
                            j = ((Integer) objArr[1]).intValue();
                        } else if (i == i12) {
                            j = ((Long) objArr[1]).longValue();
                        } else {
                            j = 0;
                        }
                        long j3 = yx1Var.w4;
                        if (j == j3 || j3 == 0) {
                            int intValue4 = ((Integer) objArr[2]).intValue();
                            int intValue5 = ((Integer) objArr[3]).intValue();
                            int i14 = yx1Var.E4;
                            ArrayList arrayList2 = yx1Var.Q6;
                            if (intValue4 > i14) {
                                yx1Var.E4 = intValue4;
                                int size4 = arrayList2.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    fi7 fi7Var5 = (fi7) arrayList2.get(i15);
                                    int i16 = fi7Var5.i1();
                                    if (!fi7Var5.Z3() && i16 > 0 && i16 <= yx1Var.E4) {
                                        if (!fi7Var5.R4()) {
                                            break;
                                        }
                                        fi7Var5.W5();
                                        gw1 gw1Var = yx1Var.H0;
                                        if (gw1Var != null) {
                                            gw1Var.H(fi7Var5);
                                        }
                                    }
                                }
                            }
                            if (intValue5 > yx1Var.F4) {
                                yx1Var.F4 = intValue5;
                                int size5 = arrayList2.size();
                                for (int i17 = 0; i17 < size5; i17++) {
                                    fi7 fi7Var6 = (fi7) arrayList2.get(i17);
                                    int i18 = fi7Var6.i1();
                                    if (fi7Var6.Z3() && i18 > 0 && i18 <= yx1Var.F4) {
                                        if (!fi7Var6.R4()) {
                                            break;
                                        }
                                        fi7Var6.W5();
                                        gw1 gw1Var2 = yx1Var.H0;
                                        if (gw1Var2 != null) {
                                            gw1Var2.M(fi7Var6, false, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        yx1Var.v6(i, objArr);
        yx1Var.w6(i, objArr);
        yx1Var.x6(i, objArr);
        yx1Var.y6(i, objArr);
        yx1Var.z6(i, objArr);
    }

    @Override
    public final void dismissCurrentDialog() {
        f71 f71Var = this.c2;
        if (f71Var != null && this.visibleDialog == f71Var) {
            f71Var.s1.q0(false);
            this.c2.d();
            this.c2.s1.A0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.c2 && dialog != this.Ja && !(dialog instanceof sz0) && super.dismissDialogOnPause(dialog)) {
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
        fi7 fi7Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage2;
        fi7 fi7Var2 = this.L5;
        if (fi7Var2 != null && (message = fi7Var2.k) != null && (messageMedia = message.media) != null && (webPage2 = messageMedia.webpage) != null && !(webPage2 instanceof TLRPC.TL_webPageEmpty) && messageMedia.manual) {
            z = true;
        } else {
            z = false;
        }
        if (this.B5 != null && fi7Var2 != null) {
            int i = fi7Var2.D;
            if ((i == 0 || i == 19) && (webPage = this.c6) != null) {
                String str = webPage.url;
                if (str != null) {
                    try {
                        SpannableString valueOf = SpannableString.valueOf(charSequence);
                        try {
                            cn.c(valueOf, 1, false, true);
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        for (URLSpan uRLSpan : (URLSpan[]) valueOf.getSpans(0, valueOf.length(), URLSpan.class)) {
                            if (ji7.a(uRLSpan.getURL(), str)) {
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                    }
                }
                if (z) {
                    this.c6 = null;
                    lu1 lu1Var = this.e0;
                    if (lu1Var != null) {
                        lu1Var.P3 = null;
                        lu1Var.Q3 = true;
                    }
                    ji7 ji7Var = this.B5;
                    if (ji7Var != null) {
                        int i2 = this.currentAccount;
                        CharSequence fieldText = lu1Var.getFieldText();
                        fi7 fi7Var3 = this.J5;
                        if (fi7Var3 == this.q4) {
                            fi7Var = null;
                        } else {
                            fi7Var = fi7Var3;
                        }
                        ji7Var.e(i2, null, fieldText, fi7Var, this.H5, this.L5);
                    }
                    I6();
                    K6();
                }
            }
        }
    }

    public final boolean e6(android.view.View r90, boolean r91, boolean r92, float r93, float r94, boolean r95, boolean r96, boolean r97) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.e6(android.view.View, boolean, boolean, float, float, boolean, boolean, boolean):boolean");
    }

    public final pna e7() {
        ?? obj = new Object();
        int i = this.k4;
        if (i == 9) {
            obj.b = this.bb;
        }
        if (i == 5) {
            String str = this.j4;
            int k7 = k7();
            obj.c = str;
            obj.a = k7;
        }
        return new pna(obj);
    }

    public final boolean e8() {
        if (this.e != null) {
            return getMessagesController().p2(this.e);
        }
        pq7 messagesController = getMessagesController();
        TLRPC.UserFull userFull = this.y8;
        messagesController.getClass();
        return pq7.T2(userFull);
    }

    public final void e9(TLRPC.ReactionCount reactionCount) {
        S5(true);
        uea.c(getParentActivity(), this.currentAccount, reactionCount.reaction, this.Ma);
    }

    public final void ea(boolean z) {
        TLRPC.Chat chat;
        if (this.Pa == null && (chat = this.e) != null && hh2.k(chat) && this.e0 != null && !hh2.p0(this.e)) {
            TLRPC.TL_channels_sendAsPeers O1 = getMessagesController().O1(this.p6, false);
            this.Pa = O1;
            if (O1 != null) {
                this.e0.P2(false, z);
            }
        }
    }

    public final boolean eb(View view, RectF rectF) {
        if (rectF != null && this.E0 != null && view != null) {
            RectF rectF2 = this.Oc;
            rectF2.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
            return !rectF2.intersect(rectF);
        }
        return false;
    }

    public final void ec(View view) {
        String str;
        ko0 ko0Var;
        ib5 ib5Var;
        ao0 k;
        if (getParentActivity() != null && this.e0 != null) {
            fd fdVar = this.wc;
            if (fdVar == null || !fdVar.c.e(fdVar)) {
                rq2 rq2Var = this.xc;
                if (rq2Var == null) {
                    e5b simpleMenuOverlay = getSimpleMenuOverlay();
                    if (simpleMenuOverlay != null) {
                        lb5 lb5Var = this.O;
                        if (lb5Var != null) {
                            lb5 lb5Var2 = this.N;
                            if (lb5Var2 == null) {
                                lb5Var2 = lb5Var;
                            }
                            ib5 ib5Var2 = new ib5(lb5Var2, lb5Var);
                            ko0Var = new ko0(ib5Var2, ib5Var2, ib5Var2);
                            ko0Var.k = true;
                            ko0Var.j = Z6();
                            c6d c6dVar = this.p1;
                            yx1 yx1Var = this.La;
                            if (yx1Var == null) {
                                yx1Var = this;
                            }
                            lw1 lw1Var = yx1Var.q1;
                            ko0Var.h = c6dVar;
                            ko0Var.i = lw1Var;
                            ko0Var.g = this.J;
                            ib5Var = ib5Var2;
                        } else {
                            ko0Var = this.Q;
                            ib5Var = null;
                        }
                        ko0 ko0Var2 = ko0Var;
                        org.telegram.ui.ActionBar.a aVar = this.actionBar;
                        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
                            k = this.actionBar.getMenuGlassColorProvider();
                        } else {
                            k = fie.k(this.Ma);
                        }
                        rq2 rq2Var2 = new rq2(simpleMenuOverlay, ko0Var2, ib5Var, k, this.x, (byte) 1);
                        this.xc = rq2Var2;
                        rq2Var = rq2Var2;
                    } else {
                        return;
                    }
                }
                fd fdVar2 = this.wc;
                if (fdVar2 == null || fdVar2.b != view) {
                    fdVar2 = new fd(this.currentAccount, view, rq2Var, this.Ma);
                    this.wc = fdVar2;
                }
                View view2 = fdVar2.b;
                e5b e5bVar = fdVar2.c;
                if (!e5bVar.e(fdVar2) && view2.isAttachedToWindow() && view2.getWidth() != 0) {
                    ArrayList arrayList = fdVar2.Q;
                    bd bdVar = fdVar2.H;
                    qc qcVar = fdVar2.y;
                    TL_agent.settings settingsVar = qcVar.d;
                    if (settingsVar != null && !TextUtils.isEmpty(settingsVar.active_provider)) {
                        fdVar2.P = null;
                        if (!TextUtils.equals(fdVar2.I, settingsVar.active_provider)) {
                            fdVar2.I = settingsVar.active_provider;
                            arrayList.clear();
                            fdVar2.K = "";
                            bdVar.a.setText("");
                            fdVar2.n(true);
                        } else if (!TextUtils.isEmpty(fdVar2.K)) {
                            fdVar2.K = "";
                            bdVar.a.setText("");
                            fdVar2.n(true);
                        } else if (fdVar2.J.isEmpty() && !fdVar2.N) {
                            fdVar2.n(true);
                        }
                        ArrayList arrayList2 = fdVar2.T;
                        arrayList2.clear();
                        TL_agent.settings settingsVar2 = qcVar.d;
                        ArrayList e = qcVar.e(fdVar2.I);
                        if (settingsVar2 != null && !TextUtils.isEmpty(settingsVar2.model)) {
                            TL_agent.agentModel e2 = fd.e(settingsVar2.model, arrayList);
                            if (e2 == null) {
                                e2 = fd.e(settingsVar2.model, e);
                            }
                            if (e2 == null) {
                                e2 = new TL_agent.agentModel();
                                e2.id = settingsVar2.model;
                                if (TextUtils.isEmpty(settingsVar2.model_name)) {
                                    str = settingsVar2.model;
                                } else {
                                    str = settingsVar2.model_name;
                                }
                                e2.name = str;
                                e2.effort_supported = settingsVar2.effort_supported;
                            }
                            arrayList2.add(e2);
                        }
                        int size = e.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = e.get(i);
                            i++;
                            TL_agent.agentModel agentmodel = (TL_agent.agentModel) obj;
                            if (arrayList2.size() >= 4) {
                                break;
                            } else if (fd.e(agentmodel.id, arrayList2) == null) {
                                arrayList2.add(agentmodel);
                            }
                        }
                        bdVar.c();
                        bdVar.d(false);
                        bdVar.b.B0(0);
                        e5bVar.setOnClosed(null);
                        e5bVar.f(fdVar2, null, fdVar2.f);
                    }
                }
            }
        }
    }

    public final void ed() {
        FrameLayout frameLayout;
        lu1 lu1Var;
        tz1 tz1Var;
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 29 && (frameLayout = this.a0) != null) {
            int width = frameLayout.getWidth();
            int height = this.a0.getHeight();
            Rect rect = this.Sd;
            if (width > 0 && height > 0 && (lu1Var = this.e0) != null && lu1Var.getVisibility() == 0 && this.e0.getAlpha() > 0.0f && (tz1Var = this.e0.s2) != null && tz1Var.getVisibility() == 0) {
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
                        int M = cn.M(44.0f);
                        if (z2 && (sendButtonInternal instanceof g22)) {
                            M = Math.max(M, ((g22) sendButtonInternal).l());
                        }
                        int d = y50.d(4.0f, (width - (width - this.e0.getRight())) - M, 0);
                        int d2 = y50.d(4.0f, i, 0);
                        int min = Math.min(height, cn.M(4.0f) + this.e0.s2.getHeight() + i);
                        if (min > d2 && width > d) {
                            if (!this.Ud || rect.left != d || rect.top != d2 || rect.right != width || rect.bottom != min) {
                                rect.set(d, d2, width, min);
                                this.a0.setSystemGestureExclusionRects(this.Td);
                                this.Ud = true;
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            if (this.Ud) {
                rect.setEmpty();
                this.a0.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
                this.Ud = false;
            }
        }
    }

    @Override
    public final boolean extendActionMode(android.view.Menu r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.extendActionMode(android.view.Menu):boolean");
    }

    public final void f5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.f5():void");
    }

    public final boolean f8(fi7 fi7Var, fi7 fi7Var2) {
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (yxa.B0 && fi7Var2 != null && fi7Var2.k != null && !fi7Var2.a4() && !k8() && !fi7Var2.b3()) {
            if ((fi7Var == null || fi7Var2.g1() == 0 || fi7Var2.g1() != fi7Var.g1()) && (messageReplyHeader = fi7Var2.k.reply_to) != null) {
                if (messageReplyHeader.story_id == 0 && messageReplyHeader.reply_from == null) {
                    if ((messageReplyHeader.flags & 64) == 0 || messageReplyHeader.quote_text == null) {
                        if (messageReplyHeader.reply_to_msg_id != 0 || messageReplyHeader.reply_to_random_id != 0) {
                            if (fi7Var2.C == null || fi7Var2.L2()) {
                                if (!messageReplyHeader.forum_topic || messageReplyHeader.reply_to_msg_id != messageReplyHeader.reply_to_top_id) {
                                    boolean c0 = hh2.c0(this.e);
                                    boolean p0 = hh2.p0(this.e);
                                    if ((this.w4 != 0 || (c0 && this.B4)) && !p0 && !fi7.m4(fi7Var2.k) && this.k4 != 3 && fi7Var2.T1(c0) == 0) {
                                        if (c0 && this.B4 && c() == 1) {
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

    public final void f9(eg2 eg2Var, boolean z, String str, TLRPC.User[] userArr, CharacterStyle characterStyle) {
        g76 L = g76.L(this, eg2Var);
        qca qcaVar = new qca(getParentActivity(), this.Ma);
        L.p = new fp1(qcaVar, (byte) 0);
        if (z && getMessagesController().r4.B0.f) {
            L.b(2131231284, xo6.M0(2131742436, null), new jo1(this, str, (byte) 4), false);
        }
        L.b(2131232118, xo6.M0(2131742592, null), new np1(this, qcaVar, str, (byte) 1), false);
        if (z) {
            L.b(2131232369, xo6.M0(2131742306, null), new jo1(this, str, (byte) 5), false);
            L.k();
            TLRPC.User user = userArr[0];
            if (user != null) {
                L.j(this.currentAccount, user.id, new dl1(this, userArr, (byte) 8));
            } else {
                L.p(13, -1, xo6.M0(2131742639, null));
            }
        }
        qcaVar.e(L);
        qcaVar.f(eg2Var, characterStyle, null, false);
        showDialog(qcaVar);
    }

    public final void fa(fi7 fi7Var, boolean z, boolean z2) {
        if (fi7Var != null && fi7Var.C4()) {
            TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
            tLMethod_messages_clickSponsoredMessage.random_id = fi7Var.R0;
            tLMethod_messages_clickSponsoredMessage.media = z;
            tLMethod_messages_clickSponsoredMessage.fullscreen = z2;
            getConnectionsManager().sendRequest(tLMethod_messages_clickSponsoredMessage, null);
        }
    }

    public final void fb() {
        yt1 yt1Var;
        if (this.Mb != 0 && !this.Kb && (yt1Var = this.G0) != null) {
            yt1Var.G = true;
        }
        if (this.Pb) {
            this.Pb = false;
            T7();
        }
        this.Mb = 0;
        this.Nb = Integer.MIN_VALUE;
    }

    public final void fc() {
        if (getParentActivity() == null) {
            return;
        }
        d61.b0(this).t(xo6.M0(2131743279, null), this.Ma).j();
    }

    public final void fd(boolean z) {
        mv6 mv6Var;
        ArrayList arrayList;
        boolean z2;
        gw1 gw1Var;
        gw1 gw1Var2;
        ai7 ai7Var;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        fi7 fi7Var;
        ArrayList arrayList2 = new ArrayList(x57.e0(this.currentAccount).c1);
        if (this.Zb == null) {
            this.Zb = new mv6();
        }
        mv6 mv6Var2 = this.Yb;
        if (mv6Var2 == null) {
            this.Yb = new mv6();
        } else {
            mv6Var2.b();
        }
        this.H0.T.clear();
        this.Zb.b();
        mv6 mv6Var3 = null;
        mv6 mv6Var4 = null;
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            mv6Var = this.T6;
            arrayList = this.Q6;
            z2 = true;
            if (i >= size) {
                break;
            }
            fi7 fi7Var2 = (fi7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    fi7Var = (fi7) arrayList.get(i2);
                    if (fi7.E0(fi7Var.k) == fi7.E0(fi7Var2.k) && fi7Var.i1() == fi7Var2.i1()) {
                        break;
                    }
                    i2++;
                } else {
                    fi7Var = null;
                    break;
                }
            }
            if (fi7Var2.m1 == 0) {
                if (fi7Var == null) {
                    fi7Var2.L(true);
                } else {
                    fi7Var2.z0 = fi7Var.z0;
                    fi7Var2.y0 = fi7Var.y0;
                }
            }
            if (fi7Var != null) {
                fi7Var2.o2 = fi7Var.o2;
                if (this.H0.R && fi7Var2.m1 != 0) {
                    fi7Var.O(fi7Var2);
                } else {
                    fi7Var2.O(fi7Var);
                }
            } else if (fi7Var2.m1 == 0) {
                int i3 = Zd;
                Zd = i3 + 1;
                fi7Var2.m1 = i3;
            }
            fi7Var2.c3 = null;
            TLRPC.Message message2 = fi7Var2.k;
            if (message2 != null) {
                message2.out = true;
            }
            fi7Var2.a4();
            if (fi7Var2.J2()) {
                ai7 ai7Var2 = (ai7) mv6Var.f(fi7Var2.h1());
                if (ai7Var2 == null) {
                    ai7Var2 = new ai7();
                    ai7Var2.n = this.yb;
                    long g1 = fi7Var2.g1();
                    ai7Var2.a = g1;
                    mv6Var.k(g1, ai7Var2);
                } else if (mv6Var3 == null || mv6Var3.h(fi7Var2.g1()) < 0) {
                    if (mv6Var4 == null) {
                        mv6Var4 = new mv6();
                    }
                    mv6Var4.k(fi7Var2.g1(), ai7Var2);
                }
                ArrayList arrayList3 = ai7Var2.d;
                if (mv6Var3 == null) {
                    mv6Var3 = new mv6();
                }
                mv6Var3.k(ai7Var2.a, ai7Var2);
                if (ai7Var2.e(fi7Var2) == null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList3.size()) {
                            if (((fi7) arrayList3.get(i4)).i1() != fi7Var2.i1()) {
                                i4++;
                            }
                        } else {
                            arrayList3.add(fi7Var2);
                            break;
                        }
                    }
                }
            } else if (fi7Var2.h1() != 0) {
                fi7Var2.k.grouped_id = 0L;
                fi7Var2.e = 0L;
            }
            this.H0.T.add(fi7Var2);
            this.Zb.k(fi7Var2.i1(), fi7Var2);
            i++;
        }
        if (mv6Var3 != null) {
            for (int i5 = 0; i5 < mv6Var3.m(); i5++) {
                ai7 ai7Var3 = (ai7) mv6Var3.n(i5);
                Collections.sort(ai7Var3.d, new wa((byte) 20));
                ai7Var3.a();
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (this.J3 != null && TextUtils.isEmpty(this.M3)) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                fi7 fi7Var3 = (fi7) arrayList.get(i6);
                if (fi7Var3 != null && (message = fi7Var3.k) != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= fi7Var3.k.reactions.results.size()) {
                            break;
                        } else if (this.J3.f(fi7Var3.k.reactions.results.get(i7).reaction)) {
                            arrayList4.add(fi7Var3);
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < arrayList4.size(); i8++) {
            fi7 fi7Var4 = (fi7) arrayList4.get(i8);
            if (!this.Zb.d(fi7Var4.i1())) {
                fi7Var4.c3 = null;
                TLRPC.Message message3 = fi7Var4.k;
                if (message3 != null) {
                    message3.out = true;
                }
                this.H0.T.add(fi7Var4);
                this.Zb.k(fi7Var4.i1(), fi7Var4);
            }
        }
        int i9 = 0;
        while (true) {
            int size2 = this.H0.T.size();
            gw1Var = this.H0;
            if (i9 >= size2) {
                break;
            }
            fi7 fi7Var5 = (fi7) gw1Var.T.get(i9);
            if (fi7Var5.J2() && (ai7Var = (ai7) mv6Var.f(fi7Var5.g1())) != null) {
                ArrayList arrayList5 = ai7Var.d;
                for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
                    fi7 fi7Var6 = (fi7) arrayList5.get(size3);
                    if (fi7Var6 != fi7Var5 && !this.Zb.d(fi7Var6.i1())) {
                        this.H0.T.add(i9, fi7Var6);
                        this.Zb.k(fi7Var6.i1(), fi7Var6);
                        i9++;
                    }
                }
            }
            i9++;
        }
        Collections.sort(gw1Var.T, new wa((byte) 21));
        fi7 fi7Var7 = null;
        int i10 = 0;
        while (true) {
            int size4 = this.H0.T.size();
            gw1Var2 = this.H0;
            if (i10 >= size4) {
                break;
            }
            fi7 fi7Var8 = (fi7) gw1Var2.T.get(i10);
            if (this.yb && fi7Var8 != null && i10 == 0) {
                cb(i10, fi7Var8);
                i10++;
            }
            if (!this.yb && fi7Var7 != null && fi7Var8.X != fi7Var7.X) {
                cb(i10, fi7Var7);
                i10++;
            }
            mv6 mv6Var5 = this.Yb;
            int i11 = fi7Var8.X;
            ArrayList arrayList6 = (ArrayList) mv6Var5.f(i11);
            if (arrayList6 == null) {
                arrayList6 = yz6.q(this.Yb, i11);
            }
            arrayList6.add(fi7Var8);
            if (this.yb && fi7Var7 != null && i11 != fi7Var7.X) {
                cb(i10, fi7Var8);
                i10++;
            }
            if (!this.yb && i10 >= this.H0.T.size() - 1) {
                cb(this.H0.T.size(), fi7Var8);
                i10++;
            }
            i10++;
            fi7Var7 = fi7Var8;
        }
        gw1Var2.S = x57.e0(this.currentAccount).a2();
        if (z) {
            this.H0.O();
            this.H0.J(true);
            if (this.H0.R ? getMediaDataController().P0 == 0 || !this.H0.T.isEmpty() : !this.c7 || !arrayList.isEmpty() || this.H0.x >= 0) {
                z2 = false;
            }
            Dc(z2);
            if (this.E0 != null) {
                a6(false);
                if (this.H0.R ? getMediaDataController().P0 != 0 || !this.H0.T.isEmpty() : this.c7 || !arrayList.isEmpty() || this.H0.x >= 0) {
                    this.j1.setVisibility(8);
                    this.E0.setEmptyView(null);
                    return;
                }
                this.E0.setEmptyView(this.j1);
                vt1 vt1Var = this.E0;
                vt1Var.R0(vt1Var.E1());
            }
        }
    }

    @Override
    public final void finishFragment() {
        super.finishFragment();
        o8 o8Var = this.o9;
        if (o8Var != null) {
            o8Var.e = false;
            S5(true);
        }
    }

    @Override
    public final float g() {
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            return lu1Var.getVmButtonSlide();
        }
        return 0.0f;
    }

    public final void g5(boolean z) {
        TLRPC.ChatFull chatFull;
        String str;
        fh2 fh2Var = this.u8;
        if (fh2Var != null && (((str = this.E8) != null || this.F8) && this.j6)) {
            d8d.l(this.e, str, this.w8, Boolean.valueOf(!fh2Var.b.rtmp_stream), getParentActivity(), this, getAccountInstance());
            this.E8 = null;
            this.F8 = false;
            return;
        }
        if (this.E8 != null && z && (chatFull = this.x8) != null && chatFull.call == null && this.fragmentView != null && getParentActivity() != null) {
            ax2.v(null, 2131748549, d61.b0(this), 2131624098, 36);
            this.E8 = null;
        }
        this.v8 = !this.j6;
    }

    public final yu8 g6(View view, ql1 ql1Var) {
        ko0 ko0Var;
        ib5 ib5Var;
        ao0 k;
        e5b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null || getParentActivity() == null) {
            return null;
        }
        lb5 lb5Var = this.O;
        if (lb5Var != null) {
            lb5 lb5Var2 = this.N;
            if (lb5Var2 == null) {
                lb5Var2 = lb5Var;
            }
            ib5 ib5Var2 = new ib5(lb5Var2, lb5Var);
            ko0Var = new ko0(ib5Var2, ib5Var2, ib5Var2);
            ko0Var.k = true;
            ko0Var.j = Z6();
            c6d c6dVar = this.p1;
            yx1 yx1Var = this.La;
            if (yx1Var == null) {
                yx1Var = this;
            }
            lw1 lw1Var = yx1Var.q1;
            ko0Var.h = c6dVar;
            ko0Var.i = lw1Var;
            ko0Var.g = this.J;
            ib5Var = ib5Var2;
        } else {
            ko0Var = this.Q;
            ib5Var = null;
        }
        ko0 ko0Var2 = ko0Var;
        if (ko0Var2 == null) {
            return null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getMenuGlassColorProvider() != null) {
            k = this.actionBar.getMenuGlassColorProvider();
        } else {
            k = fie.k(this.Ma);
        }
        return new yu8(getParentActivity(), view, ql1Var, simpleMenuOverlay, ko0Var2, ib5Var, k, this.x, this.Ma);
    }

    public final int g7(defpackage.fi7 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.g7(fi7):int");
    }

    public final boolean g8(int i, ArrayList arrayList) {
        int i2;
        int i3;
        if (i >= 0 && (i2 = i + 1) < arrayList.size()) {
            fi7 fi7Var = (fi7) arrayList.get(i);
            fi7 fi7Var2 = (fi7) arrayList.get(i2);
            if (!fi7Var.a3() || (fi7Var.g1() != 0 && fi7Var.g1() == fi7Var2.g1())) {
                long s7 = s7((fi7) arrayList.get(i));
                if (Math.abs(s7 - s7((fi7) arrayList.get(i2))) < 2) {
                    int i4 = 0;
                    while (i4 < 60 && (i3 = i2 + 1) < arrayList.size()) {
                        fi7 fi7Var3 = (fi7) arrayList.get(i3);
                        fi7 fi7Var4 = (fi7) arrayList.get(i2);
                        if (fi7Var3 == null || fi7Var4 == null || fi7Var3.l0 || fi7Var4.l0 || (fi7Var3.k instanceof TLRPC.TL_messageService) || (fi7Var4.k instanceof TLRPC.TL_messageService) || fi7Var3.a4() != fi7Var4.a4() || fi7Var3.Y1() != fi7Var4.Y1() || f8(fi7Var3, fi7Var4) || Math.abs(s7(fi7Var4) - s7(fi7Var3)) >= 2) {
                            break;
                        }
                        i4++;
                        i2 = i3;
                    }
                    long s72 = s7((fi7) arrayList.get(i2));
                    for (int i5 = i2 - 1; i5 > i; i5--) {
                        long s73 = s7((fi7) arrayList.get(i5));
                        if (s73 - s72 >= 5) {
                            s72 = s73;
                        }
                    }
                    if (s7 - s72 < 5) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void g9(Object[] objArr, iob iobVar, boolean z, TLRPC.StickerSet stickerSet) {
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
                d61 d61Var = new d61(iobVar.c, this.resourceProvider);
                if (z) {
                    i = 2131744294;
                } else {
                    i = 2131744295;
                }
                w51 q = d61Var.q(document, xo6.a0(null, null, i, stickerSet.title));
                q.j = 2750;
                q.k(true);
            }
        }
    }

    public final ct1 ga(eg2 eg2Var, CharacterStyle characterStyle) {
        l31 l31Var = this.Jc;
        if (l31Var != null) {
            l31Var.a(true);
            this.Jc = null;
        }
        if (characterStyle != null && eg2Var != null && eg2Var.getMessageObject() != null) {
            ct1 ct1Var = new ct1(this, eg2Var.getMessageObject().i1(), characterStyle, eg2Var, (byte) 0);
            this.Jc = ct1Var;
            return ct1Var;
        }
        this.Jc = null;
        return null;
    }

    public final void gb() {
        int i;
        this.Z4.clear();
        this.b5.clear();
        this.d5 = 0;
        this.h5 = 0;
        this.i5 = 0;
        ud(0, true);
        x57 mediaDataController = getMediaDataController();
        long a = a();
        TLRPC.ChatFull chatFull = this.x8;
        if (chatFull == null) {
            i = 0;
        } else {
            i = chatFull.pinned_msg_id;
        }
        mediaDataController.U0(0, i, a);
        this.j5 = true;
        vd();
    }

    public final void gc(eg2 eg2Var) {
        if (getParentActivity() != null && eg2Var != null && eg2Var.U9 != null && eg2Var.getPrimaryMessageObject() != null && eg2Var.getPrimaryMessageObject().k != null && eg2Var.getPrimaryMessageObject().k.via_business_bot_id != 0 && !getMessagesController().d4.getBoolean("bizbothint", false)) {
            getMessagesController().d4.edit().putBoolean("bizbothint", true).apply();
            if (!this.Xb) {
                this.Xb = true;
                if (this.S1 != null) {
                    return;
                }
                ws5 ws5Var = new ws5(getParentActivity(), 3);
                ws5Var.r(true);
                ws5Var.O = Layout.Alignment.ALIGN_NORMAL;
                ws5Var.d = -1L;
                ws5Var.a0 = true;
                ws5Var.e = true;
                ws5Var.j(true);
                ws5Var.s(8.0f);
                this.S1 = ws5Var;
                ws5Var.v(cn.W2(xo6.M0(2131748234, null)));
                this.S1.l(this.P, null);
                ws5 ws5Var2 = this.S1;
                ws5Var2.h = ws5.a(ws5Var2.getText(), this.S1.getTextPaint());
                this.q1.addView(this.S1, mgf.d(-1, 120.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
                this.q1.post(new dl1(this, eg2Var, (byte) 6));
            }
        }
    }

    public final void gd() {
        float r7 = r7(this.q3.getY()) - this.E0.getY();
        int backgroundSizeY = this.q1.getBackgroundSizeY();
        cu1 cu1Var = this.q3;
        float translationX = cu1Var.getTranslationX();
        if (cu1Var.U && cu1Var.R == r7 && cu1Var.S == translationX && cu1Var.T == backgroundSizeY) {
            return;
        }
        cu1 cu1Var2 = this.q3;
        cu1Var2.e0(r7, cu1Var2.getTranslationX(), 0.0f, backgroundSizeY);
    }

    @Override
    public final cx5 getBackButtonState() {
        return cx5.a;
    }

    @Override
    public final f04 getEdgeToEdgeSupportMode() {
        return f04.c;
    }

    @Override
    public final fh2 getGroupCall() {
        fh2 fh2Var;
        if (this.k4 == 0 && (fh2Var = this.u8) != null && (fh2Var.b instanceof TLRPC.TL_groupCall)) {
            return fh2Var;
        }
        return null;
    }

    @Override
    public final int getPreviewHeight() {
        if (this.k4 == 2) {
            ArrayList arrayList = this.Q6;
            if (arrayList.size() == 2) {
                return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.M(80.0f) + c7((fi7) arrayList.get(0), false);
            }
        }
        return super.getPreviewHeight();
    }

    @Override
    public h8c getResourceProvider() {
        return this.Ma;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        p5b p5bVar;
        p5b p5bVar2;
        View view;
        p94 p94Var;
        p94 p94Var2;
        p94 p94Var3;
        p94 p94Var4;
        p94 p94Var5;
        p94 p94Var6;
        p94 p94Var7;
        p94 p94Var8;
        p94 p94Var9;
        p94 p94Var10;
        p94 p94Var11;
        p94 p94Var12;
        View view2;
        if (this.A7) {
            return null;
        }
        int i = 0;
        if (this.Ia) {
            this.Ia = false;
            return null;
        }
        m30 m30Var = new m30(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.ye));
        arrayList.add(new p9c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.ze));
        arrayList.add(new p9c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ae));
        arrayList.add(new p9c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Be));
        i8();
        arrayList.add(new p9c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.A8));
        arrayList.add(new p9c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.y8));
        arrayList.add(new p9c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.z8));
        qt1 qt1Var = this.t1;
        if (qt1Var != null) {
            p5bVar = qt1Var.getTitleTextView();
        } else {
            p5bVar = null;
        }
        arrayList.add(new p9c(p5bVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.u8));
        qt1 qt1Var2 = this.t1;
        if (qt1Var2 != null) {
            p5bVar2 = qt1Var2.getTitleTextView();
        } else {
            p5bVar2 = null;
        }
        int i2 = l8c.v8;
        arrayList.add(new p9c(p5bVar2, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        qt1 qt1Var3 = this.t1;
        if (qt1Var3 != null) {
            view = qt1Var3.getSubtitleTextView();
        } else {
            view = null;
        }
        arrayList.add(new p9c(i2, view));
        arrayList.add(new p9c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.w8));
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i3 = l8c.x8;
        arrayList.add(new p9c(aVar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.actionBar, 2097152, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.r8));
        fh7 fh7Var = (fh7) getThemedDrawable("drawableMsgIn");
        fh7 fh7Var2 = (fh7) getThemedDrawable("drawableMsgInMedia");
        fh7 fh7Var3 = (fh7) getThemedDrawable("drawableMsgInSelected");
        fh7 fh7Var4 = (fh7) getThemedDrawable("drawableMsgInMediaSelected");
        fh7 fh7Var5 = (fh7) getThemedDrawable("drawableMsgOut");
        fh7 fh7Var6 = (fh7) getThemedDrawable("drawableMsgOutMedia");
        fh7 fh7Var7 = (fh7) getThemedDrawable("drawableMsgOutSelected");
        fh7 fh7Var8 = (fh7) getThemedDrawable("drawableMsgOutMediaSelected");
        if (fh7Var != null) {
            Drawable[] drawableArr = fh7Var.A;
            int i4 = l8c.na;
            arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, drawableArr, (o9c) null, i4));
            arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, fh7Var2.A, (o9c) null, i4));
            Drawable[] drawableArr2 = fh7Var5.A;
            int i5 = l8c.nb;
            arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, drawableArr2, (o9c) null, i5));
            arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, fh7Var6.A, (o9c) null, i5));
        }
        if (!this.Ma.q(false)) {
            arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, new Drawable[]{fh7Var5, fh7Var6}, (o9c) null, l8c.ob));
            arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, new Drawable[]{fh7Var5, fh7Var6}, (o9c) null, l8c.pb));
            arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, new Drawable[]{fh7Var5, fh7Var6}, (o9c) null, l8c.qb));
        }
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, new Drawable[]{fh7Var7, fh7Var8}, (o9c) null, l8c.Mc));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.bd));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.cd));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Hd));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Nb));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Pd));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Tb));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Qd));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ub));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Vb));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.hc));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.jc));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.ic));
        arrayList.add(new p9c(this.E0, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.af));
        this.Ma.getClass();
        ou1 ou1Var = this.k3;
        Paint themedPaint = getThemedPaint("paintChatComposeBackground");
        int i6 = l8c.De;
        arrayList.add(new p9c(ou1Var, 0, (Class[]) null, themedPaint, (Drawable[]) null, (o9c) null, i6));
        arrayList.add(new p9c(this.X, 0, (Class[]) null, getThemedPaint("paintChatComposeBackground"), (Drawable[]) null, (o9c) null, i6));
        arrayList.add(new p9c(this.e0, 8388608, new Class[]{ChatActivityEnterView.class}, new String[]{"messageEditText"}, (Drawable[]) null, (o9c) null, l8c.Gl));
        arrayList.add(new p9c(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ke));
        arrayList.add(new p9c(this.e0, 0, new Class[]{ChatActivityEnterView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Le));
        arrayList.add(new p9c(this.e0, 32, new Class[]{ChatActivityEnterView.class}, new String[]{"recordedAudioBackground"}, (Drawable[]) null, (o9c) null, l8c.Vf));
        arrayList.add(new p9c(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Yf));
        lu1 lu1Var = this.e0;
        int i7 = l8c.Xf;
        arrayList.add(new p9c(lu1Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i7));
        arrayList.add(new p9c(this.e0, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i7));
        arrayList.add(new p9c(this.e0, 8, new Class[]{ChatActivityEnterView.class}, new String[]{"cancelBotButton"}, (Drawable[]) null, (o9c) null, l8c.Zf));
        arrayList.add(new p9c(this.e0, 0, new Class[]{ChatActivityEnterView.class}, new String[]{"paint"}, (Drawable[]) null, (o9c) null, l8c.Of));
        arrayList.add(new p9c(this.e0, 0, new Class[]{ChatActivityEnterView.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.Rf));
        lu1 lu1Var2 = this.e0;
        if (lu1Var2 != null) {
            p94Var = lu1Var2.getEmojiView();
        } else {
            p94Var = null;
        }
        arrayList.add(new p9c(p94Var, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.wf));
        lu1 lu1Var3 = this.e0;
        if (lu1Var3 != null) {
            p94Var2 = lu1Var3.getEmojiView();
        } else {
            p94Var2 = null;
        }
        arrayList.add(new p9c(p94Var2, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.xf));
        lu1 lu1Var4 = this.e0;
        if (lu1Var4 != null) {
            p94Var3 = lu1Var4.getEmojiView();
        } else {
            p94Var3 = null;
        }
        arrayList.add(new p9c(p94Var3, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.yf));
        lu1 lu1Var5 = this.e0;
        if (lu1Var5 != null) {
            p94Var4 = lu1Var5.getEmojiView();
        } else {
            p94Var4 = null;
        }
        arrayList.add(new p9c(p94Var4, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.Af));
        lu1 lu1Var6 = this.e0;
        if (lu1Var6 != null) {
            p94Var5 = lu1Var6.getEmojiView();
        } else {
            p94Var5 = null;
        }
        arrayList.add(new p9c(p94Var5, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.Bf));
        lu1 lu1Var7 = this.e0;
        if (lu1Var7 != null) {
            p94Var6 = lu1Var7.getEmojiView();
        } else {
            p94Var6 = null;
        }
        arrayList.add(new p9c(p94Var6, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.Df));
        lu1 lu1Var8 = this.e0;
        if (lu1Var8 != null) {
            p94Var7 = lu1Var8.getEmojiView();
        } else {
            p94Var7 = null;
        }
        arrayList.add(new p9c(p94Var7, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.Ef));
        lu1 lu1Var9 = this.e0;
        if (lu1Var9 != null) {
            p94Var8 = lu1Var9.getEmojiView();
        } else {
            p94Var8 = null;
        }
        arrayList.add(new p9c(p94Var8, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.If));
        lu1 lu1Var10 = this.e0;
        if (lu1Var10 != null) {
            p94Var9 = lu1Var10.getEmojiView();
        } else {
            p94Var9 = null;
        }
        arrayList.add(new p9c(p94Var9, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.zf));
        lu1 lu1Var11 = this.e0;
        if (lu1Var11 != null) {
            p94Var10 = lu1Var11.getEmojiView();
        } else {
            p94Var10 = null;
        }
        arrayList.add(new p9c(p94Var10, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.vf));
        lu1 lu1Var12 = this.e0;
        if (lu1Var12 != null) {
            p94Var11 = lu1Var12.getEmojiView();
        } else {
            p94Var11 = null;
        }
        arrayList.add(new p9c(p94Var11, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.Gf));
        lu1 lu1Var13 = this.e0;
        if (lu1Var13 != null) {
            p94Var12 = lu1Var13.getEmojiView();
        } else {
            p94Var12 = null;
        }
        arrayList.add(new p9c(p94Var12, 0, new Class[]{p94.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.Cf));
        lu1 lu1Var14 = this.e0;
        if (lu1Var14 != null) {
            vqc trendingStickersAlert = lu1Var14.getTrendingStickersAlert();
            if (trendingStickersAlert != null) {
                arrayList.addAll(trendingStickersAlert.O());
            }
            arrayList.add(new p9c((View) null, 0, (Class[]) null, (String[]) null, new Drawable[]{this.e0.getStickersArrowDrawable()}, (o9c) null, l8c.Fl));
        }
        for (int i8 = 0; i8 < 2; i8++) {
            if (i8 == 0) {
                view2 = this.R3;
            } else {
                view2 = this.S3;
            }
            arrayList.add(new p9c(view2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.oj));
        }
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Jf));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Kf));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Lf));
        arrayList.add(new p9c(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (o9c) null, l8c.p7));
        arrayList.add(new p9c(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (o9c) null, l8c.o7));
        arrayList.add(new p9c(this.fragmentView, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (o9c) null, l8c.u7));
        arrayList.add(new p9c(this.fragmentView, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (o9c) null, l8c.s7));
        arrayList.add(new p9c(this.S2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.X5));
        NumberTextView numberTextView = this.Y2;
        int i9 = l8c.Qe;
        arrayList.add(new p9c(numberTextView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i9));
        ImageView imageView = this.l3;
        int i10 = l8c.t8;
        arrayList.add(new p9c(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i10));
        arrayList.add(new p9c(this.m3, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i10));
        arrayList.add(new p9c(this.r1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Tc));
        arrayList.add(new p9c(this.E0, 131072, new Class[]{qj2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (o9c) null, l8c.rf));
        dd ddVar = this.W;
        int i11 = l8c.Wc;
        arrayList.add(new p9c(ddVar, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i11));
        arrayList.add(new p9c(this.u2, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i11));
        arrayList.add(new p9c(this.r1, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i11));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.E6));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e6));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Gc));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.fg));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.gg));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ch));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Dh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Eh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Fh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Gh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Hh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ih));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Jh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Kh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Lh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Mh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Nh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Oh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Rh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Sh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Th));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ph));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Qh));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.U6));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Dc));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.lk));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.nk));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.mk));
        int i12 = l8c.ok;
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i12));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i12));
        v22 v22Var = this.Na;
        if (v22Var != null) {
            arrayList.add(new p9c(v22Var.g, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i9));
            arrayList.add(new p9c(v22Var.h, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Oe));
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p9c) obj).n = this.Ma;
        }
        return arrayList;
    }

    @Override
    public final Drawable getThemedDrawable(String str) {
        Drawable drawable = this.Ma.getDrawable(str);
        if (drawable != null) {
            return drawable;
        }
        return super.getThemedDrawable(str);
    }

    @Override
    public final Paint getThemedPaint(String str) {
        Paint c = this.Ma.c(str);
        if (c != null) {
            return c;
        }
        return l8c.W0(str);
    }

    public final void h5() {
        TLRPC.ChatFull O0;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        if (this.R1 == null && hh2.n0(this.e) && (O0 = getMessagesController().O0(this.e.id)) != null && this.e0 != null && getParentActivity() != null && (stickerSet = O0.emojiset) != null) {
            pu1 pu1Var = this.h1;
            if (pu1Var == null || pu1Var.getVisibility() != 0) {
                ys5 ys5Var = ys5.n;
                if (ys5Var.c()) {
                    long j = stickerSet.thumb_document_id;
                    if (j == 0 && (b0 = getMediaDataController().b0(stickerSet)) != null && !b0.documents.isEmpty()) {
                        j = b0.documents.get(0).id;
                    }
                    if (j != 0 && getParentActivity() != null) {
                        ys5Var.b();
                        ws5 ws5Var = new ws5(getParentActivity(), 3);
                        this.R1 = ws5Var;
                        ws5Var.j(true);
                        this.R1.r(true);
                        ws5 ws5Var2 = this.R1;
                        ws5Var2.O = Layout.Alignment.ALIGN_CENTER;
                        ws5Var2.s(12.0f);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
                        spannableStringBuilder.setSpan(new co(j, this.R1.getTextPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(stickerSet.title);
                        spannableStringBuilder2.setSpan(new etc(cn.o()), 0, spannableStringBuilder2.length(), 34);
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                        this.R1.v(cn.K2(xo6.M0(2131749081, null), spannableStringBuilder, "%s"));
                        ws5 ws5Var3 = this.R1;
                        ws5Var3.h = ws5.a(ws5Var3.getText(), this.R1.getTextPaint());
                        ws5 ws5Var4 = this.R1;
                        ws5Var4.d = -1L;
                        ws5Var4.setPadding(cn.M(6.0f), 0, cn.M(6.0f), 0);
                        this.R1.l(this.P, null);
                        cn.h3(new bs1(this, (byte) 6), 300L);
                    }
                }
            }
        }
    }

    public final void h6() {
        if (this.h == null && this.Q2 == null && getParentActivity() != null) {
            jv1 jv1Var = new jv1(this, getParentActivity());
            this.Q2 = jv1Var;
            jv1Var.setTag(1);
            this.f1.addView(this.Q2, mgf.o(-1, 48));
            this.f1.i(1, this.Q2);
            this.f1.h(this.Q2);
            this.Q2.setOnClickListener(new no1(this, (byte) 11));
            this.Q2.setEnabled(!isInPreviewMode());
            this.Q2.setBackground(l8c.L0(false));
            gv8 gv8Var = new gv8(getParentActivity(), this.Ma);
            this.S2 = gv8Var;
            this.Q2.addView(gv8Var, mgf.d(3, 48.0f, 51, 13.0f, 0.0f, 0.0f, 0.0f));
            this.Q2.setClipChildren(false);
            NumberTextView numberTextView = new NumberTextView(getParentActivity());
            this.Y2 = numberTextView;
            numberTextView.h = true;
            numberTextView.setTextSize(14);
            this.Y2.setTextColor(getThemedColor(l8c.Qe));
            this.Y2.setTypeface(cn.o());
            this.Q2.addView(this.Y2, mgf.d(-1, 18.0f, 51, 23.0f, 7.0f, 44.0f, 0.0f));
            for (int i = 0; i < 2; i++) {
                xx1 xx1Var = new xx1(this, getParentActivity());
                xx1[] xx1VarArr = this.V2;
                xx1VarArr[i] = xx1Var;
                xx1Var.setTextSize(14);
                n9c.W(xx1VarArr[i], l8c.Qe, getResourceProvider());
                xx1VarArr[i].setTypeface(cn.o());
                this.Q2.addView(xx1VarArr[i], mgf.d(-1, 18.0f, 51, 23.0f, 7.3f, 44.0f, 0.0f));
                kv1 kv1Var = new kv1((byte) 0, getParentActivity(), this);
                p5b[] p5bVarArr = this.W2;
                p5bVarArr[i] = kv1Var;
                kv1Var.setTextSize(14);
                n9c.W(p5bVarArr[i], l8c.Re, getResourceProvider());
                this.Q2.addView(p5bVarArr[i], mgf.d(-1, 18.0f, 51, 23.0f, 25.3f, 44.0f, 0.0f));
                mx1 mx1Var = new mx1(this, getParentActivity());
                mx1[] mx1VarArr = this.X2;
                mx1VarArr[i] = mx1Var;
                this.Q2.addView(mx1Var, mgf.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
                lv1 lv1Var = new lv1(getParentActivity());
                yg0[] yg0VarArr = this.U2;
                yg0VarArr[i] = lv1Var;
                lv1Var.setBlurAllowed(true);
                yg0VarArr[i].setRoundRadius(cn.M(2.0f));
                this.Q2.addView(yg0VarArr[i], mgf.d(32, 32.0f, 51, 22.0f, 8.0f, 0.0f, 0.0f));
                if (i == 1) {
                    xx1VarArr[i].setVisibility(4);
                    mx1VarArr[i].setVisibility(4);
                    p5bVarArr[i].setVisibility(4);
                    yg0VarArr[i].setVisibility(4);
                }
            }
            ImageView imageView = new ImageView(getParentActivity());
            this.e3 = imageView;
            imageView.setImageResource(2131232312);
            ImageView imageView2 = this.e3;
            int i2 = l8c.Oe;
            h8c resourceProvider = getResourceProvider();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            n9c.s(imageView2, i2, resourceProvider, mode);
            ImageView imageView3 = this.e3;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView3.setScaleType(scaleType);
            this.e3.setContentDescription(xo6.M0(2131754718, null));
            this.e3.setVisibility(4);
            this.e3.setAlpha(0.0f);
            this.e3.setScaleX(0.4f);
            this.e3.setScaleY(0.4f);
            ImageView imageView4 = this.e3;
            int i3 = l8c.r7;
            n9c.R(imageView4, l8c.d0(getThemedColor(i3) & 436207615, 1, -1), null, n9c.g(i3, 25), getResourceProvider());
            this.Q2.addView(this.e3, mgf.d(36, 48.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
            this.e3.setOnClickListener(new no1(this, (byte) 12));
            ImageView imageView5 = new ImageView(getParentActivity());
            this.c3 = imageView5;
            imageView5.setImageResource(2131231997);
            n9c.s(this.c3, i2, getResourceProvider(), mode);
            this.c3.setScaleType(scaleType);
            this.c3.setVisibility(8);
            this.c3.setContentDescription(xo6.M0(2131751964, null));
            RadialProgressView radialProgressView = new RadialProgressView(getParentActivity(), this.Ma);
            this.d3 = radialProgressView;
            radialProgressView.setVisibility(8);
            this.d3.setSize(cn.M(16.0f));
            this.d3.setStrokeWidth(2.0f);
            this.d3.setProgressColor(getThemedColor(l8c.Pe));
            this.Q2.addView(this.d3, mgf.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            n9c.R(this.c3, l8c.d0(getThemedColor(i3) & 436207615, 1, cn.M(14.0f)), null, n9c.g(i3, 25), getResourceProvider());
            this.Q2.addView(this.c3, mgf.d(36, 48.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
            this.c3.setOnClickListener(new no1(this, (byte) 13));
            td(false);
        }
    }

    public final int h7() {
        hx5 hx5Var = this.parentLayout;
        int i = 0;
        if (hx5Var == null || hx5Var.getFragmentStack() == null) {
            return 0;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        if (indexOf == -1) {
            indexOf = this.parentLayout.getFragmentStack().size();
        }
        while (true) {
            if (i < this.parentLayout.getFragmentStack().size()) {
                e eVar = (e) this.parentLayout.getFragmentStack().get(i);
                if (eVar != this && (eVar instanceof yx1) && ((yx1) eVar).p6 == this.p6) {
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

    public final boolean h8() {
        int i = this.k4;
        if (i != 5 && i != 9) {
            return false;
        }
        return true;
    }

    public final void h9(int i) {
        hx5 hx5Var = this.parentLayout;
        if (hx5Var == null) {
            return;
        }
        e backgroundFragment = hx5Var.getBackgroundFragment();
        if (backgroundFragment instanceof yx1) {
            yx1 yx1Var = (yx1) backgroundFragment;
            if (yx1Var.a() == this.p6) {
                finishFragment();
                yx1Var.l(i, 0, true, 0, true, 0);
                return;
            }
        }
        presentFragment(ma(i, this.p6));
    }

    public final void ha(fi7 fi7Var) {
        if (fi7Var != null && fi7Var.C4() && !fi7Var.u0) {
            fi7Var.u0 = true;
            TLMethod_messages_viewSponsoredMessage tLMethod_messages_viewSponsoredMessage = new TLMethod_messages_viewSponsoredMessage();
            tLMethod_messages_viewSponsoredMessage.random_id = fi7Var.R0;
            getConnectionsManager().sendRequest(tLMethod_messages_viewSponsoredMessage, null);
            getMessagesController().getClass();
        }
    }

    public final void hb(fi7 fi7Var) {
        if (fi7Var == this.Vc) {
            this.Vc = null;
            Nd(true);
            return;
        }
        mq7 Q1 = getMessagesController().Q1(this.p6);
        if (Q1 != null) {
            Q1.a.remove(fi7Var);
        }
    }

    public final void hc(boolean z, boolean z2) {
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
        if (this.N0 != null && d8()) {
            TLRPC.Chat chat = this.e;
            if (!chat.in_news && hh2.r0(chat)) {
                i3 = l8c.Bi;
            } else {
                i3 = l8c.xi;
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
                qu1 qu1Var = this.I0;
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qu1Var, property, 0.1f);
                qu1 qu1Var2 = this.I0;
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qu1Var2, property2, 0.1f);
                qu1 qu1Var3 = this.I0;
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(qu1Var3, property3, 0.0f), ObjectAnimator.ofFloat(this.N0, property, 1.0f), ObjectAnimator.ofFloat(this.N0, property2, 1.0f), ObjectAnimator.ofFloat(this.N0, property3, 1.0f));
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
            this.a1.addListener(new a8((byte) 13, this, z));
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
        qu1 qu1Var4 = this.I0;
        if (!z && !this.J0) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        qu1Var4.setVisibility(i2);
        vj6 vj6Var = this.K0;
        if (z || !this.J0) {
            i4 = 4;
        }
        vj6Var.setVisibility(i4);
        qu1 qu1Var5 = this.I0;
        if (!z && !this.J0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        qu1Var5.setScaleX(f3);
        vj6 vj6Var2 = this.K0;
        if (!z && this.J0) {
            f4 = 1.0f;
        } else {
            f4 = 0.1f;
        }
        vj6Var2.setScaleX(f4);
        qu1 qu1Var6 = this.I0;
        if (!z && !this.J0) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        qu1Var6.setScaleY(f5);
        vj6 vj6Var3 = this.K0;
        if (!z && this.J0) {
            f8 = 1.0f;
        }
        vj6Var3.setScaleY(f8);
        qu1 qu1Var7 = this.I0;
        if (!z && !this.J0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        qu1Var7.setAlpha(f6);
        vj6 vj6Var4 = this.K0;
        if (!z && this.J0) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        vj6Var4.setAlpha(f7);
    }

    public final void hd() {
        int i;
        bu1 bu1Var = this.r3;
        if (bu1Var == null) {
            return;
        }
        bu1Var.setTranslationX(u7() / 2.0f);
        this.r3.setTranslationY((((this.E0.getTranslationY() + this.X9) + this.ha) - cn.M(4.0f)) + cn.M(28.0f));
        float i2 = Utilities.i(cn.B1(this.ha, -this.r3.getHeight(), 0.0f), 1.0f, 0.0f);
        this.r3.setAlpha(this.B3 * i2);
        bu1 bu1Var2 = this.r3;
        if (this.B3 * i2 > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        bu1Var2.setVisibility(i);
        float V1 = cn.V1(0.5f, 1.0f, i2);
        this.r3.setScaleX(V1);
        this.r3.setScaleY(V1);
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        fi7 fi7Var = this.q4;
        if (fi7Var != null && fi7Var.Q1() == 0 && hh2.n(this.e)) {
            return false;
        }
        return super.hideKeyboardOnShow();
    }

    public final void i5() {
        ArrayList arrayList;
        int i;
        if (this.yb) {
            int i2 = -1;
            int i3 = 0;
            long j = 0;
            while (true) {
                arrayList = this.Q6;
                if (i3 >= arrayList.size()) {
                    break;
                }
                long h1 = ((fi7) arrayList.get(i3)).h1();
                if (j != h1) {
                    if (i2 >= 0 && j != 0 && (i = i3 - i2) > 1) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i4 = 0; i4 < i; i4++) {
                            arrayList2.add((fi7) arrayList.remove(i2));
                        }
                        Collections.sort(arrayList2, new wa((byte) 22));
                        arrayList.addAll(i2, arrayList2);
                    }
                    i2 = i3;
                    j = h1;
                }
                i3++;
            }
            if (i2 >= 0 && j != 0 && arrayList.size() - i2 > 1) {
                int size = arrayList.size() - i2;
                ArrayList arrayList3 = new ArrayList();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList3.add((fi7) arrayList.remove(i2));
                }
                arrayList.addAll(i2, arrayList3);
            }
        }
    }

    public final void i6() {
        int i;
        int i2;
        if (this.k3 == null && getParentActivity() != null) {
            ou1 ou1Var = new ou1(this, getParentActivity(), (byte) 1);
            this.k3 = ou1Var;
            ou1Var.setClickable(false);
            this.k3.setWillNotDraw(false);
            this.Rd.s(4, false, false);
            this.k3.setClipToPadding(false);
            kp kpVar = new kp(getParentActivity(), true, true, true);
            this.n3 = kpVar;
            m93 m93Var = m93.h;
            kpVar.b(0.25f, 280L, m93Var);
            this.n3.setTextSize(cn.M(15.0f));
            this.n3.setTypeface(cn.o());
            n9c.U(this.n3, l8c.kf, getResourceProvider());
            this.n3.setGravity(3);
            this.k3.addView(this.n3, mgf.d(-2, 30.0f, 16, 0.0f, -1.0f, 97.33f, 0.0f));
            this.a0.addView(this.k3, mgf.d(-1, 44.0f, 80, 7.0f, 0.0f, 7.0f, 0.0f));
            kp kpVar2 = new kp(getParentActivity(), true, false, true);
            this.o3 = kpVar2;
            kpVar2.b(0.0f, 420L, m93Var);
            this.o3.setScaleProperty(0.7f);
            this.o3.setTextSize(cn.M(15.0f));
            this.o3.setGravity(5);
            this.o3.setTypeface(cn.o());
            n9c.U(this.o3, l8c.i6, getResourceProvider());
            kp kpVar3 = this.o3;
            if (this.Od.f) {
                i = 2131745377;
            } else {
                i = 2131745376;
            }
            kpVar3.setText(xo6.M0(i, null));
            kp kpVar4 = this.o3;
            kpVar4.n = false;
            kpVar4.setPadding(cn.M(15.33f), 0, cn.M(15.33f), 0);
            this.o3.setOnClickListener(new no1(this, (byte) 2));
            this.o3.setAlpha(0.5f);
            this.o3.setClickable(false);
            this.k3.addView(this.o3, mgf.e(-2, -1, 117));
            kp kpVar5 = new kp(getParentActivity(), true, true, true);
            this.p3 = kpVar5;
            kpVar5.setGravity(17);
            this.p3.setTypeface(cn.o());
            n9c.U(this.p3, l8c.mf, getResourceProvider());
            this.p3.setTextSize(cn.M(15.0f));
            kp kpVar6 = this.p3;
            int i3 = l8c.X5;
            int themedColor = getThemedColor(i3);
            int themedColor2 = getThemedColor(i3);
            int i4 = l8c.c6;
            n9c.R(kpVar6, l8c.e0(themedColor, l8c.s(themedColor2, getThemedColor(i4))), n9c.M(i3), n9c.p(i3, i4), getResourceProvider());
            kp kpVar7 = this.p3;
            if (this.H0.R) {
                i2 = 2131745442;
            } else {
                i2 = 2131745425;
            }
            kpVar7.setText(xo6.M0(i2, null));
            this.p3.setOnClickListener(new no1(this, (byte) 3));
            this.p3.setVisibility(8);
            this.p3.setAlpha(0.0f);
            this.k3.addView(this.p3, mgf.e(-1, -1, 119));
            TLRPC.Chat chat = this.e;
            if (chat != null && ((!hh2.T(chat) || this.e.megagroup) && this.k4 != 7 && !hh2.p0(this.e))) {
                ImageView imageView = new ImageView(getParentActivity());
                this.m3 = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.m3.setImageResource(2131232432);
                n9c.s(this.m3, l8c.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView2 = this.m3;
                int i5 = l8c.t8;
                n9c.R(imageView2, l8c.d0(getThemedColor(i5), 1, -1), null, n9c.M(i5), getResourceProvider());
                this.k3.addView(this.m3, mgf.d(44, 44.0f, 51, 48.0f, 0.0f, 0.0f, 0.0f));
                this.m3.setOnClickListener(new no1(this, (byte) 4));
                this.m3.setContentDescription(xo6.M0(2131754775, null));
            }
            if (this.k4 != 7) {
                ImageView imageView3 = new ImageView(getParentActivity());
                this.l3 = imageView3;
                imageView3.setScaleType(ImageView.ScaleType.CENTER);
                this.l3.setImageResource(2131232091);
                n9c.s(this.l3, l8c.jf, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                ImageView imageView4 = this.l3;
                int i6 = l8c.t8;
                n9c.R(imageView4, l8c.d0(getThemedColor(i6), 1, -1), null, n9c.M(i6), getResourceProvider());
                this.k3.addView(this.l3, mgf.d(44, 44.0f, 51, 2.66f, 0.0f, 0.0f, 0.0f));
                this.l3.setOnClickListener(new no1(this, (byte) 5));
                this.l3.setContentDescription(xo6.M0(2131748704, null));
            }
        }
    }

    public final int i7() {
        return Math.max(this.h5, this.i5);
    }

    public final boolean i8() {
        return !TextUtils.isEmpty(this.n4);
    }

    public final void i9(int i) {
        if (this.fragmentView != null) {
            di0 S6 = S6(i, false);
            if (S6 instanceof eg2) {
                eg2 eg2Var = (eg2) S6;
                qm9 qm9Var = eg2Var.R;
                TLRPC.MessagePeerReaction O1 = eg2Var.getMessageObject().O1();
                if (O1 != null && (qm9Var.H || O1.big)) {
                    lm9.d(this, null, S6, null, 0.0f, 0.0f, pm9.d(O1.reaction), this.currentAccount, !O1.big ? 1 : 0);
                    lm9.f();
                }
                qm9Var.H = false;
                fi7 fi7Var = eg2Var.W5;
                if (fi7Var != null) {
                    fi7Var.v5();
                }
            } else if (S6 instanceof fo1) {
                fo1 fo1Var = (fo1) S6;
                qm9 qm9Var2 = fo1Var.d0;
                TLRPC.MessagePeerReaction O12 = fo1Var.getMessageObject().O1();
                if (O12 != null && (qm9Var2.H || O12.big)) {
                    lm9.d(this, null, S6, null, 0.0f, 0.0f, pm9.d(O12.reaction), this.currentAccount, !O12.big ? 1 : 0);
                    lm9.f();
                }
                qm9Var2.H = false;
                fi7 fi7Var2 = fo1Var.g0;
                if (fi7Var2 != null) {
                    fi7Var2.v5();
                }
            }
        }
    }

    public final boolean ia() {
        fi7 fi7Var;
        ho hoVar;
        fi7 fi7Var2;
        ImageReceiver photoImage;
        ho l;
        boolean z;
        eg2 eg2Var;
        boolean z2;
        if (this.E0 != null && ((fi7Var = MediaController.x().y0) == null || fi7.X4(fi7Var.k))) {
            ws5 ws5Var = this.M2;
            ArrayList arrayList = null;
            if (ws5Var != null && ws5Var.c0 && (eg2Var = this.oc) != null) {
                ImageReceiver photoImage2 = eg2Var.getPhotoImage();
                hoVar = photoImage2.l();
                if (hoVar != null) {
                    fi7Var2 = eg2Var.getMessageObject();
                    if (photoImage2.w() + eg2Var.getTop() > this.E0.getMeasuredHeight()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.U8 = z2;
                } else {
                    fi7Var2 = null;
                }
            } else {
                hoVar = null;
                fi7Var2 = null;
            }
            if (fi7Var2 == null) {
                int childCount = this.E0.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = this.E0.getChildAt(i);
                    if (childAt instanceof eg2) {
                        eg2 eg2Var2 = (eg2) childAt;
                        fi7 messageObject = eg2Var2.getMessageObject();
                        boolean s4 = messageObject.s4();
                        if (!messageObject.r4() && !messageObject.e5() && ((fi7.X4(messageObject.k) || s4) && messageObject.r0 == null && (l = (photoImage = eg2Var2.getPhotoImage()).l()) != null)) {
                            float top = childAt.getTop() + photoImage.P0;
                            float f = photoImage.R0 + top;
                            if (f >= 0.0f && top <= this.E0.getMeasuredHeight()) {
                                if (fi7Var2 != null && top < 0.0f) {
                                    break;
                                }
                                if (top >= 0.0f && f <= this.E0.getMeasuredHeight()) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                this.U8 = z;
                                if (top >= 0.0f && f <= this.E0.getMeasuredHeight()) {
                                    fi7Var2 = messageObject;
                                    hoVar = l;
                                    break;
                                }
                                fi7Var2 = messageObject;
                                hoVar = l;
                            }
                        }
                    }
                    i++;
                }
            }
            if (fi7Var2 != null && !MediaController.x().H(fi7Var2)) {
                M7(true);
                if (fi7Var2.s4()) {
                    boolean Q = MediaController.x().Q(fi7Var2);
                    MediaController x = MediaController.x();
                    if (Q) {
                        arrayList = p6(fi7Var2, false);
                    }
                    x.q0(arrayList, false);
                    return Q;
                }
                yxa.E(true);
                fi7Var2.b0 = hoVar.n();
                fi7Var2.d0 = hoVar.o();
                hoVar.stop();
                if (PhotoViewer.P0(fi7Var2)) {
                    PhotoViewer.p9.M();
                }
                return MediaController.x().Q(fi7Var2);
            }
        }
        return false;
    }

    public final void ib(fi7 fi7Var) {
        ArrayList arrayList = this.Q6;
        int indexOf = arrayList.indexOf(fi7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            gw1 gw1Var = this.H0;
            if (gw1Var != null && !gw1Var.R) {
                gw1Var.s(gw1Var.N + indexOf);
            }
        }
    }

    public final void ic(Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = xo6.M0(2131752656, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131752657, null);
        alertDialog$Builder.j(xo6.M0(2131751329, null), new qf(runnable, (byte) 5));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, getResourceProvider());
        }
    }

    public final void id() {
        boolean z;
        int i;
        int indexOf;
        TL_account.TL_businessIntro tL_businessIntro;
        TLRPC.UserFull userFull;
        if (a() != getUserConfig().e() && (userFull = this.y8) != null && userFull.business_intro != null && ((!userFull.contact_require_premium || getUserConfig().p()) && this.y8.send_paid_messages_stars <= 0)) {
            z = true;
        } else {
            z = false;
        }
        if (this.k1 != null) {
            if (z && this.m1 == null) {
                fo1 fo1Var = new fo1(getResourceProvider(), getParentActivity(), false);
                this.m1 = fo1Var;
                this.p1.d(fo1Var, this.q1, new ho1(this, (byte) 10), false);
                anf.b(this.m1, 0.02f, 1.2f);
                this.m1.setOnClickListener(new no1(this, (byte) 14));
            }
            fo1 fo1Var2 = this.m1;
            if (fo1Var2 != null) {
                if (!z) {
                    fo1Var2.setVisibility(8);
                    return;
                }
                fo1Var2.setVisibility(0);
                TLRPC.UserFull userFull2 = this.y8;
                if (userFull2 != null && (tL_businessIntro = userFull2.business_intro) != null && TextUtils.isEmpty(tL_businessIntro.title) && TextUtils.isEmpty(this.y8.business_intro.title)) {
                    i = 2131749140;
                } else {
                    i = 2131749141;
                }
                String a0 = xo6.a0(null, null, i, uwc.k(this.f, true));
                int indexOf2 = a0.indexOf("**");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                if (indexOf2 > 0 && (indexOf = (a0 = a0.substring(0, indexOf2).concat(a0.substring(indexOf2 + 2))).indexOf("**")) > 0) {
                    a0 = a0.substring(0, indexOf).concat(a0.substring(indexOf + 2));
                    spannableStringBuilder = new SpannableStringBuilder(a0);
                    r99 r99Var = new r99(a0.substring(indexOf2, indexOf));
                    if (r99Var.c != -1) {
                        r99Var.c = -1;
                        r99Var.invalidateSelf();
                    }
                    r99Var.a(503316480);
                    r99Var.setBounds(0, 0, r99Var.getIntrinsicWidth(), cn.M(17.33f));
                    spannableStringBuilder.setSpan(new ImageSpan(r99Var), indexOf2, indexOf, 33);
                }
                this.m1.setCustomText(spannableStringBuilder);
                this.m1.setOverrideTextMaxWidth(ws5.a(a0, (TextPaint) getThemedPaint("paintChatActionText")));
                if (this.m1.getParent() != null && (!z || this.m1.getParent() != this.k1)) {
                    ((ViewGroup) this.m1.getParent()).removeView(this.m1);
                }
                if (z) {
                    ViewParent parent = this.m1.getParent();
                    LinearLayout linearLayout = this.k1;
                    if (parent != linearLayout) {
                        linearLayout.addView(this.m1, mgf.t(-1, -2, 80, 0, 10, 0, 0));
                    }
                }
            }
        }
    }

    @Override
    public boolean isLightStatusBar() {
        boolean z;
        int v0;
        if (i8()) {
            h8c resourceProvider = getResourceProvider();
            if (resourceProvider != null) {
                v0 = resourceProvider.f(l8c.q8);
            } else {
                v0 = l8c.v0(null, l8c.q8, true);
            }
            if (or2.h(v0) > 0.699999988079071d) {
                return true;
            }
            return false;
        }
        if (this.actionBar == null) {
            z = l8c.I.o();
        } else {
            z = this.Mc;
        }
        return !z;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        jlc jlcVar;
        hv1 hv1Var;
        dj9 dj9Var;
        if ((this.k4 == 5 && (this.Q6.isEmpty() || this.w4 == 0)) || (((jlcVar = this.r0) != null && (jlcVar.y > 0.0f || jlcVar.f0)) || this.G9 || this.Od.f || !this.S9 || (((hv1Var = this.nb) != null && hv1Var.s) || ((dj9Var = this.Fa) != null && dj9Var.a())))) {
            return false;
        }
        return true;
    }

    public TLRPC.User j() {
        return this.f;
    }

    public final void j5(boolean z) {
        tq7 tq7Var;
        if (this.h4 == 2 && (tq7Var = this.f4) != null) {
            String str = this.N3;
            j57 j57Var = tq7Var.I;
            if (!TextUtils.equals(tq7Var.y, str)) {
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
                cn.r(j57Var);
                hpb hpbVar = tq7Var.H;
                if (hpbVar != null && hpbVar.I != 0) {
                    ConnectionsManager.getInstance(hpbVar.c).cancelRequest(hpbVar.I, true);
                    hpbVar.I = 0;
                }
                if (!TextUtils.isEmpty(trim)) {
                    tq7Var.y = str;
                    tq7Var.H = new hpb(tq7Var.r, str2, trim);
                    if (z) {
                        j57Var.run();
                    } else {
                        cn.h3(j57Var, 1000L);
                    }
                }
                hpb hpbVar2 = tq7Var.H;
                if (hpbVar2 != null && hpbVar2.J > 0) {
                    tq7Var.f();
                }
            }
        }
    }

    public final void j6() {
        if (this.w2 == null && this.M1 == null) {
            pt4 pt4Var = new pt4(getParentActivity(), this.Ma);
            this.v2 = pt4Var;
            pt4Var.setViewType(7);
            omb ombVar = new omb(getParentActivity(), this.v2, 1, null);
            this.w2 = ombVar;
            ombVar.setClickable(true);
            this.w2.d.setText(xo6.M0(2131747733, null));
            this.w2.setVisibility(8);
            this.w2.addView(this.v2, 0);
            this.w2.e(true, false);
            this.d4.addView(this.w2, new FrameLayout.LayoutParams(-1, -1, 17));
            Activity parentActivity = getParentActivity();
            hr5 hr5Var = new hr5(this.currentAccount, this.resourceProvider, parentActivity);
            this.M1 = hr5Var;
            hr5Var.setOnHashtagClickListener(new io1(this, (byte) 1));
            this.M1.setOnScrollListener(new x(this, (byte) 16));
            this.M1.setVisibility(8);
            this.d4.addView(this.M1, -1, -1);
            J5();
            H5();
        }
    }

    public final defpackage.du8 j7(defpackage.fi7 r15, org.telegram.tgnet.TLRPC.FileLocation r16, int r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.j7(fi7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):du8");
    }

    public final boolean j8() {
        int i = this.k4;
        if (((i == 0 && this.w4 == 0) || i == 3) && this.p6 == getUserConfig().e() && !i8()) {
            return true;
        }
        return false;
    }

    public final void j9(long j, boolean z, boolean z2) {
        if (!cn.G1(getParentActivity())) {
            return;
        }
        b4c.c(getParentActivity(), this.currentAccount, -j, getUserConfig().f(), null, z, z2, getResourceProvider());
    }

    public final void ja(fi7 fi7Var) {
        e eVar;
        yx1 yx1Var;
        hx5 hx5Var = this.parentLayout;
        if (hx5Var == null) {
            return;
        }
        long j = fi7Var.k.action.channel_id;
        if (hx5Var.getFragmentStack().size() > 0) {
            eVar = (e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
        hx5 hx5Var2 = this.parentLayout;
        if (indexOf > 0 && !(eVar instanceof yx1) && !(eVar instanceof ProfileActivity) && this.e.creator) {
            int size = hx5Var2.getFragmentStack().size() - 1;
            while (indexOf < size) {
                e eVar2 = (e) hx5Var2.getFragmentStack().get(indexOf);
                if (eVar2 instanceof yx1) {
                    ((ActionBarLayout) hx5Var2).b(indexOf, new yx1(yz6.i(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) hx5Var2).b(indexOf, new ProfileActivity(yz6.i(j, "chat_id"), null));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof jd2) {
                    ((ActionBarLayout) hx5Var2).b(indexOf, new jd2(yz6.i(j, "chat_id")));
                    eVar2.removeSelfFromStack();
                } else if (eVar2 instanceof qk2) {
                    if (((qk2) eVar2).h1 == 0) {
                        Bundle arguments = eVar2.getArguments();
                        arguments.putLong("chat_id", j);
                        ((ActionBarLayout) hx5Var2).b(indexOf, new qk2(arguments));
                    }
                    eVar2.removeSelfFromStack();
                }
                indexOf++;
            }
            yx1Var = this;
        } else {
            yx1Var = this;
            cn.g3(new om7(yx1Var, eVar, fi7Var, hx5Var2, (byte) 27));
        }
        cn.h3(new wq0(yx1Var, j, (byte) 1), 1000L);
    }

    public final void jb(fi7 fi7Var) {
        ArrayList arrayList = this.Q6;
        int indexOf = arrayList.indexOf(fi7Var);
        if (indexOf != -1) {
            arrayList.remove(indexOf);
            gw1 gw1Var = this.H0;
            if (gw1Var != null && !gw1Var.R) {
                gw1Var.K(gw1Var.N + indexOf, true);
            }
        }
    }

    public final void jc(int i) {
        int i2;
        int i3;
        if (getParentActivity() != null && this.e != null) {
            TextPaint textPaint = new TextPaint(1);
            dg9.p(textPaint, cn.M(15.0f));
            SpannableStringBuilder W2 = cn.W2(xo6.a0(null, null, i, TextUtils.ellipsize(this.e.title, textPaint, cn.M(120.0f), TextUtils.TruncateAt.END)));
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
                d61 b0 = d61.b0(this);
                b0.getClass();
                vu8 vu8Var = new vu8(b0.X(), b0.c, null, W2);
                vu8Var.c.f(i2, 24, 24, null);
                w51 b = b0.b(vu8Var, 1780);
                b.l = true;
                a51 a51Var = b.e;
                a51Var.pillStyle = true;
                a51Var.f();
                b.a = 1313167187;
                this.Bb = b;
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
            d61 b02 = d61.b0(this);
            b02.getClass();
            w51 b2 = b02.b(new vu8(b02.X(), b02.c, mutate, W2), 1780);
            a51 a51Var2 = b2.e;
            b2.l = true;
            a51Var2.pillStyle = true;
            a51Var2.f();
            b2.a = 1313167187;
            if (a51Var2 instanceof vu8) {
                vu8 vu8Var2 = (vu8) a51Var2;
                vu8Var2.x = true;
                vu8Var2.a.setPadding(cn.M(14.0f), 0, cn.M(16.0f), 0);
                ((LinearLayout.LayoutParams) vu8Var2.b.getLayoutParams()).leftMargin = cn.M(10.0f);
                vu8Var2.requestLayout();
            }
            this.Bb = b2;
            b2.j();
        }
    }

    public final void jd() {
        boolean z;
        int i;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        String a0;
        if (this.l1 == null) {
            return;
        }
        String str = null;
        if (hh2.p0(this.e)) {
            if (this.e != null) {
                chat = getMessagesController().x1(this.e.id);
            } else {
                chat = null;
            }
            if (chat != null && (chat2 = this.e) != null && !hh2.A(this.currentAccount, chat2, 24)) {
                final long j = this.e.send_paid_messages_stars;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                long j2 = chat.id;
                if (i2 > 0) {
                    a0 = xo6.a0(null, null, 2131743795, km3.s(-j2), xo6.E(j, ','));
                } else {
                    a0 = xo6.a0(null, null, 2131743778, km3.s(-j2));
                }
                SpannableStringBuilder U2 = cn.U2(djb.c1(a0, 1.0f, null));
                if (i2 > 0) {
                    str = xo6.M0(2131748108, null);
                }
                this.l1.b(true, true, U2, str, new View.OnClickListener(this) {
                    public final yx1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r4;
                        long j3 = j;
                        yx1 yx1Var = this.b;
                        switch (b) {
                            case 0:
                                yx1Var.P9(j3);
                                return;
                            default:
                                yx1Var.Q9(j3);
                                return;
                        }
                    }
                });
                return;
            }
            this.l1.b(false, false, null, null, null);
        } else if (a() != getUserConfig().e()) {
            TLRPC.UserFull userFull = this.y8;
            if (userFull != null) {
                if (userFull.contact_require_premium) {
                    de2 de2Var = this.l1;
                    boolean z2 = !getUserConfig().p();
                    if (getMessagesController().R3()) {
                        i = 2131748217;
                    } else {
                        i = 2131748218;
                    }
                    de2Var.b(z2, false, cn.W2(xo6.a0(null, null, i, km3.s(this.p6))), xo6.M0(2131748174, null), new q30((byte) 2));
                    return;
                }
                final long j3 = userFull.send_paid_messages_stars;
                int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                if (i3 > 0) {
                    de2 de2Var2 = this.l1;
                    if (i3 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    de2Var2.b(z, false, cn.U2(djb.c1(xo6.a0(null, null, 2131748216, km3.s(this.p6), xo6.E(this.y8.send_paid_messages_stars, ',')), 1.0f, null)), xo6.M0(2131748108, null), new View.OnClickListener(this) {
                        public final yx1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r4;
                            long j32 = j3;
                            yx1 yx1Var = this.b;
                            switch (b) {
                                case 0:
                                    yx1Var.P9(j32);
                                    return;
                                default:
                                    yx1Var.Q9(j32);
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

    public final void k5() {
        this.Y.d();
        sd();
        ad();
        E5();
        B5();
        G5();
        F5();
        J5();
        U7();
        boolean z = true;
        if (this.w.s == 1) {
            z = false;
        }
        if (this.Wb != z) {
            this.Wb = z;
            checkSystemBarColors();
        }
    }

    public final TextureView k6(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        cn.r(this.W8);
        if (this.P8 == null) {
            ou1 ou1Var = new ou1(this, getParentActivity(), (byte) 2);
            this.P8 = ou1Var;
            ou1Var.setOutlineProvider(new co0(this, (byte) 3));
            this.P8.setClipToOutline(true);
            this.P8.setWillNotDraw(false);
            iz izVar = new iz(getParentActivity());
            this.R8 = izVar;
            izVar.setBackgroundColor(0);
            if (z) {
                this.P8.addView(this.R8, mgf.e(-1, -1, 17));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.T8 = textureView;
            textureView.setOpaque(false);
            this.R8.addView(this.T8, mgf.c(-1.0f, -1));
        }
        ViewGroup viewGroup = (ViewGroup) this.P8.getParent();
        if (viewGroup != null && viewGroup != this.q1) {
            viewGroup.removeView(this.P8);
            viewGroup = null;
        }
        if (viewGroup == null) {
            lw1 lw1Var = this.q1;
            lw1Var.addView(this.P8, lw1Var.getIndexAboveBackground(), new FrameLayout.LayoutParams(cn.f3(l8(), yxa.B0), cn.f3(l8(), yxa.B0)));
        }
        this.P8.setTag(null);
        this.R8.setDrawingReady(false);
        return this.T8;
    }

    public final int k7() {
        if (this.k4 == 5) {
            return (int) this.w4;
        }
        return 0;
    }

    public final boolean k8() {
        imc imcVar = this.k2;
        if (imcVar != null && imcVar.a0 && imcVar.a.f) {
            return true;
        }
        return false;
    }

    public final void k9() {
        a6(false);
        boolean z = this.fragmentBeginToShow;
        vt1 vt1Var = this.E0;
        if (!z) {
            vt1Var.a2 = false;
            vt1Var.b2 = false;
            vt1Var.setEmptyView(this.j1);
            vt1 vt1Var2 = this.E0;
            vt1Var2.a2 = true;
            vt1Var2.b2 = true;
            return;
        }
        vt1Var.setEmptyView(this.j1);
    }

    public final void ka(boolean z) {
        int i;
        if (this.E0 != null) {
            ArrayList arrayList = this.Q6;
            if (!arrayList.isEmpty() && !this.eb.n) {
                if (z) {
                    i = 0;
                    while (i < arrayList.size() && ((fi7) arrayList.get(i)).C4()) {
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

    public final void kb() {
        if (this.n8 == null && this.o8 == null && this.p8 == null) {
            d10 d10Var = this.s8;
            if (d10Var != null) {
                cn.r(d10Var);
                this.s8 = null;
            }
            this.j8 = Integer.MAX_VALUE;
            this.l8 = false;
            this.m8 = 0L;
            this.n8 = null;
            this.o8 = null;
            this.p8 = null;
        }
    }

    public final void kc() {
        TLRPC.Chat chat = this.e;
        if (chat != null) {
            boolean n0 = hh2.n0(chat);
            TLRPC.Chat chat2 = this.e;
            if (n0) {
                if (hh2.N(chat2)) {
                    qo5 qo5Var = new qo5(a());
                    qo5Var.p0 = this;
                    presentFragment(qo5Var);
                    return;
                }
                return;
            } else if (hh2.w(1, chat2)) {
                al1 al1Var = new al1(a());
                al1Var.p0 = this;
                presentFragment(al1Var);
                return;
            } else {
                return;
            }
        }
        this.Ja = new cj2(this, this.Ma);
        this.E0.setOnInterceptTouchListener(new po0((byte) 25));
        Qb(this.q1, false);
        showDialog(this.Ja, new ko1(this, (byte) 1));
    }

    public final void kd(boolean r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.kd(boolean):void");
    }

    @Override
    public final void l(int i, int i2, boolean z, int i3, boolean z2, int i4) {
        Ab(i, i2, z, i3, z2, i4, null, null, null);
    }

    public final void l5() {
        TLRPC.Chat N0;
        long j = getArguments().getInt("search_from_user_id", 0);
        if (j != 0) {
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j));
            if (a2 != null) {
                Ia("");
                ImageView imageView = this.m3;
                if (imageView != null) {
                    imageView.callOnClick();
                }
                Cb(null, a2);
                return;
            }
            return;
        }
        long j2 = getArguments().getInt("search_from_chat_id", 0);
        if (j2 != 0 && (N0 = getMessagesController().N0(Long.valueOf(j2))) != null) {
            Ia("");
            ImageView imageView2 = this.m3;
            if (imageView2 != null) {
                imageView2.callOnClick();
            }
            Cb(N0, null);
        }
    }

    public final void l6() {
        if (this.q1 != null && this.d2 == null && getParentActivity() != null) {
            this.d2 = new m7((byte) 1, getParentActivity(), this);
            T7();
            TextView textView = new TextView(getParentActivity());
            this.jd = textView;
            int i = l8c.Re;
            n9c.X(textView, i, getResourceProvider());
            this.jd.setTextSize(1, 14.0f);
            this.jd.setGravity(17);
            this.jd.setPadding(cn.M(16.0f), cn.M(10.0f), cn.M(16.0f), cn.M(10.0f));
            this.jd.setText(xo6.M0(2131744797, null));
            this.f1.addView(this.jd, mgf.o(-1, -2));
            this.f1.i(2, this.jd);
            this.f1.h(this.jd);
            this.f1.j(this.jd, false, false);
            this.d2.setClickable(true);
            this.f1.addView(this.d2, mgf.o(-1, 44));
            this.f1.i(2, this.d2);
            this.f1.h(this.d2);
            TextView textView2 = new TextView(getParentActivity());
            this.g2 = textView2;
            int i2 = l8c.k7;
            n9c.X(textView2, i2, getResourceProvider());
            TextView textView3 = this.g2;
            float M = cn.M(18.0f);
            int M2 = cn.M(4.0f);
            n9c.R(textView3, l8c.U(M, getThemedColor(i2) & 436207615, M2, M2, M2, M2), null, n9c.g(i2, 25), getResourceProvider());
            this.g2.setTag(Integer.valueOf(i2));
            this.g2.setTextSize(1, 14.0f);
            this.g2.setTypeface(cn.o());
            this.g2.setSingleLine(true);
            this.g2.setMaxLines(1);
            this.g2.setGravity(17);
            this.d2.addView(this.g2, mgf.e(-1, -1, 51));
            this.g2.setOnClickListener(new no1(this, (byte) 7));
            vj6 vj6Var = new vj6(getParentActivity(), this.Ma);
            this.m2 = vj6Var;
            n9c.X(vj6Var, i, getResourceProvider());
            this.m2.setTextSize(1, 13.3f);
            this.m2.setDisablePaddingsOffset(true);
            n9c.G(this.m2, l8c.Rl, getResourceProvider());
            this.m2.setGravity(17);
            this.m2.setPadding(0, cn.M(9.0f), 0, cn.M(9.0f));
            this.f1.addView(this.m2, mgf.k(25.0f, 0.0f, 25.0f, 0.0f, -1, -2));
            this.f1.i(8, this.m2);
            this.f1.h(this.m2);
            TextView textView4 = new TextView(getParentActivity());
            this.e2 = textView4;
            int i3 = l8c.Se;
            n9c.X(textView4, i3, getResourceProvider());
            this.e2.setVisibility(8);
            this.e2.setTextSize(1, 14.0f);
            this.e2.setTypeface(cn.o());
            this.e2.setSingleLine(true);
            this.e2.setMaxLines(1);
            this.e2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            this.e2.setGravity(17);
            TextView textView5 = this.e2;
            float M3 = cn.M(18.0f);
            int M4 = cn.M(4.0f);
            n9c.R(textView5, l8c.U(M3, getThemedColor(i3) & 436207615, M4, M4, M4, M4), null, n9c.g(i3, 25), getResourceProvider());
            this.d2.addView(this.e2, mgf.e(-1, -1, 51));
            this.e2.setOnClickListener(new no1(this, (byte) 8));
            TextView textView6 = new TextView(getParentActivity());
            this.h2 = textView6;
            n9c.X(textView6, i3, getResourceProvider());
            this.h2.setVisibility(8);
            this.h2.setTextSize(1, 14.0f);
            this.h2.setTypeface(cn.o());
            this.h2.setSingleLine(true);
            this.h2.setMaxLines(1);
            this.h2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            this.h2.setGravity(17);
            this.h2.setText(xo6.M0(2131745642, null));
            n9c.R(this.h2, l8c.d0(getThemedColor(i3) & 436207615, 3, -1), null, n9c.g(i3, 25), getResourceProvider());
            this.f1.addView(this.h2, mgf.o(-1, 48));
            this.f1.i(4, this.h2);
            this.f1.h(this.h2);
            this.h2.setOnClickListener(new no1(this, (byte) 9));
            ImageView imageView = new ImageView(getParentActivity());
            this.n2 = imageView;
            imageView.setImageResource(2131231997);
            this.n2.setContentDescription(xo6.M0(2131751964, null));
            ImageView imageView2 = this.n2;
            int i4 = l8c.c6;
            n9c.R(imageView2, l8c.L(getThemedColor(i4), 0, 0), null, n9c.M(i4), getResourceProvider());
            n9c.s(this.n2, l8c.Oe, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            this.n2.setScaleType(ImageView.ScaleType.CENTER);
            this.d2.addView(this.n2, mgf.d(34, 34.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
            this.n2.setOnClickListener(new no1(this, (byte) 10));
        }
    }

    public final long l7() {
        if (this.k4 == 3) {
            return this.w4;
        }
        return 0L;
    }

    public final boolean l8() {
        imc imcVar = this.k2;
        if (imcVar != null) {
            return imcVar.c;
        }
        if (hh2.c0(this.e) && O4()) {
            return true;
        }
        return false;
    }

    public final void l9() {
        long j;
        Integer valueOf = Integer.valueOf(this.r6);
        ArrayList arrayList = this.D6;
        arrayList.add(valueOf);
        if (this.k4 == 7) {
            or5 a = or5.a(this.currentAccount);
            String str = this.N3;
            int i = this.classGuid;
            int i2 = this.h4;
            int i3 = this.r6;
            this.r6 = i3 + 1;
            a.e(i, i2, i3, str);
        } else if (this.T7 != 0) {
            pq7 messagesController = getMessagesController();
            long j2 = this.p6;
            long j3 = this.h7;
            int i4 = this.T7;
            int i5 = this.classGuid;
            int i6 = this.k4;
            long j4 = this.w4;
            int i7 = this.G4;
            int i8 = this.r6;
            this.r6 = i8 + 1;
            messagesController.k3(j2, j3, false, 30, 0, i4, true, 0, i5, 4, i6, j4, i7, i8, this.B4);
        } else if (this.Q7 != 0 && (!q8() || this.Q7 == this.j8 || this.B4)) {
            this.U7 = this.Q7;
            int i9 = this.F7;
            if (i9 != 0) {
                this.h7 = i9;
                pq7 messagesController2 = getMessagesController();
                long j5 = this.h7;
                boolean z = this.D7;
                byte b = this.C7;
                int i10 = this.Q7;
                int i11 = this.classGuid;
                int i12 = this.k4;
                long j6 = this.w4;
                int i13 = this.G4;
                int i14 = this.r6;
                this.r6 = i14 + 1;
                messagesController2.k3(j5, 0L, z, b, i10, 0, true, 0, i11, 3, i12, j6, i13, i14, this.B4);
            } else {
                pq7 messagesController3 = getMessagesController();
                long j7 = this.p6;
                long j8 = this.h7;
                boolean z2 = this.D7;
                byte b2 = this.C7;
                int i15 = this.Q7;
                int i16 = this.classGuid;
                int i17 = this.k4;
                long j9 = this.w4;
                int i18 = this.G4;
                int i19 = this.r6;
                this.r6 = i19 + 1;
                messagesController3.k3(j7, j8, z2, b2, i15, 0, true, 0, i16, 3, i17, j9, i18, i19, this.B4);
            }
        } else if (this.E7) {
            this.r6++;
        } else {
            pq7 messagesController4 = getMessagesController();
            long j10 = this.p6;
            long j11 = this.h7;
            boolean z3 = this.D7;
            byte b3 = this.C7;
            int i20 = this.Q7;
            int i21 = this.classGuid;
            int i22 = this.k4;
            long j12 = this.w4;
            int i23 = this.G4;
            int i24 = this.r6;
            this.r6 = i24 + 1;
            messagesController4.k3(j10, j11, z3, b3, i20, 0, true, 0, i21, 2, i22, j12, i23, i24, this.B4);
        }
        int i25 = this.k4;
        if (i25 == 0 || (i25 == 3 && l7() == getUserConfig().e())) {
            if (q8() && !this.B4) {
                return;
            }
            arrayList.add(Integer.valueOf(this.r6));
            pq7 messagesController5 = getMessagesController();
            long j13 = this.p6;
            long j14 = this.h7;
            int i26 = this.classGuid;
            if (this.k4 == 3) {
                j = 0;
            } else {
                j = this.w4;
            }
            long j15 = j;
            int i27 = this.G4;
            int i28 = this.r6;
            this.r6 = i28 + 1;
            messagesController5.k3(j13, j14, false, 1, 0, 0, true, 0, i26, 2, 1, j15, i27, i28, this.B4);
        }
    }

    public final boolean la() {
        lu1 lu1Var = this.e0;
        boolean z = lu1Var.r3;
        if (z) {
            lu1Var.n2();
            this.W3 = true;
        }
        cn.k3(getParentActivity(), this.classGuid);
        this.fragmentView.requestLayout();
        return z;
    }

    public final void lb(boolean z) {
        fi7 fi7Var = this.h8;
        if (fi7Var != null) {
            if (z) {
                boolean[] zArr = this.a7;
                zArr[1] = true;
                zArr[0] = true;
                this.f8 = 0;
                this.g7 = 0;
            }
            this.b8 = 0;
            this.c8 = false;
            ib(fi7Var);
            this.h8 = null;
        }
    }

    public final void lc(boolean r31, defpackage.fi7 r32, defpackage.fi7 r33, java.util.ArrayList r34, org.telegram.tgnet.TLRPC.WebPage r35, boolean r36, int r37, defpackage.nx1 r38, boolean r39, long r40, defpackage.uk7 r42, boolean r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.lc(boolean, fi7, fi7, java.util.ArrayList, org.telegram.tgnet.TLRPC$WebPage, boolean, int, nx1, boolean, long, uk7, boolean):void");
    }

    public final void ld() {
        fi7 fi7Var;
        if (this.f != null) {
            if (this.h != null) {
                ArrayList arrayList = new ArrayList();
                vt1 vt1Var = this.E0;
                if (vt1Var != null) {
                    int childCount = vt1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = this.E0.getChildAt(i);
                        if (childAt instanceof eg2) {
                            fi7Var = ((eg2) childAt).getMessageObject();
                        } else {
                            fi7Var = null;
                        }
                        if (fi7Var != null && fi7Var.i1() < 0) {
                            long j = fi7Var.k.random_id;
                            if (j != 0) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                }
                MediaController.x();
                return;
            }
            fi7 fi7Var2 = SecretMediaViewer.d().j0;
            if (fi7Var2 != null && !fi7Var2.Z3()) {
                MediaController.x();
                fi7Var2.i1();
            }
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean z3;
        String str2;
        M6(str, null);
        if (x5()) {
            if (!arrayList3.isEmpty() && !TextUtils.isEmpty(str)) {
                cqa b = cqa.b(str, this.p6, null, null, null, true, arrayList2, null, null, true, 0, 0, null, false);
                b.K = e7();
                z3 = z2;
                b.L = z3;
                b.S = j2;
                b.T = q7();
                b.V = this.C5;
                eqa.B(this.currentAccount).q0(b);
                str2 = null;
            } else {
                z3 = z2;
                str2 = str;
            }
            getSendMessagesHelper().p0(arrayList3, this.p6, false, false, true, 0, 0, null, -1, j2, q7(), this.C5);
            k5 accountInstance = getAccountInstance();
            eqa.U(i, this.p6, j, j2, q7(), accountInstance, this.H5, null, this.J5, this.q4, this.L5, this.C5, null, e7(), str2, null, arrayList, arrayList, null, arrayList2, null, null, null, z, z3);
            K4();
        }
    }

    public final void m5() {
        fi7 fi7Var;
        if (!this.V4 && (fi7Var = this.h8) != null) {
            if (this.Q6.indexOf(fi7Var) >= 0) {
                this.W4 = true;
                View view = this.fragmentView;
                if (view != null) {
                    view.requestLayout();
                }
            }
        } else if (this.U4 != null) {
        } else {
            xo1 xo1Var = new xo1(this, (byte) 14);
            this.U4 = xo1Var;
            cn.g3(xo1Var);
        }
    }

    public final void m6() {
        int i;
        if (this.k2 == null && getParentActivity() != null) {
            if (this.Q2 == null) {
                h6();
            }
            imc imcVar = new imc(getParentActivity(), this, this.currentAccount, a(), O4(), getResourceProvider());
            this.k2 = imcVar;
            imcVar.V = new bs1(this, (byte) 4);
            imcVar.setSideMenuBackgroundDrawable(this.P.c(imcVar, fie.p(this.Ma), false));
            imc imcVar2 = this.k2;
            imcVar2.setTopMenuBackgroundDrawable(this.P.c(imcVar2, fie.p(this.Ma), false));
            this.k2.setCurrentTopic(c());
            this.k2.setOnNewTopicSelected(new bs1(this, (byte) 5));
            this.k2.setOnTopicSelected(new ro1(this, (byte) 3));
            this.k2.setOnDialogSelected(new ro1(this, (byte) 4));
            int indexOfChild = this.q1.indexOfChild(this.d0);
            if (indexOfChild >= 0) {
                i = indexOfChild + 1;
            } else {
                i = 8;
            }
            this.q1.addView(this.k2, i, mgf.f(-1.0f, -1, 51, 0, -cn.M(5.0f), 0, 0));
            this.k2.m();
            Rd();
            du1 du1Var = this.b2;
            if (du1Var != null) {
                du1Var.bringToFront();
            }
        }
    }

    public final int m7(int i) {
        return (int) ax2.C((((this.E0.getMeasuredHeight() - this.jb) - this.X9) - this.w.e()) - cn.M(53.0f), i, 2.0f, -cn.M(2.0f));
    }

    public final boolean m8() {
        if (this.q0 != null && r8()) {
            return true;
        }
        return false;
    }

    public final void m9(View view, boolean[] zArr, o8 o8Var, View view2) {
        int i;
        int i2;
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets != null) {
            i = rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        } else {
            i = 0;
        }
        if (i > 0 && !zArr[0] && o8Var == this.o9 && o8Var.isShowing() && view2.isLaidOut()) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int height = (view2.getHeight() + iArr[1]) - (view.getHeight() - i);
            int i3 = cn.m;
            int i4 = this.r9;
            if (height > 0) {
                i2 = cn.M(8.0f) + height;
            } else {
                i2 = 0;
            }
            int max = Math.max(i3, i4 - i2);
            if (max != this.r9) {
                zArr[0] = true;
                int i5 = this.q9;
                this.r9 = max;
                o8Var.update(i5, max, -1, -1);
            }
        }
    }

    public final void mb(int r23, java.util.ArrayList r24, boolean r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.mb(int, java.util.ArrayList, boolean, boolean):void");
    }

    public final void mc(boolean z, fi7 fi7Var, ArrayList arrayList, TLRPC.WebPage webPage, boolean z2, int i, nx1 nx1Var, boolean z3, long j, boolean z4) {
        lc(z, fi7Var, null, arrayList, webPage, z2, i, nx1Var, z3, j, null, z4);
    }

    public final void md(fi7 fi7Var, boolean z) {
        if (this.H0 == null) {
            return;
        }
        getNotificationCenter().d(new xn7(this, fi7Var, z, (byte) 9));
    }

    public final void n5(boolean z) {
        if (this.J5 != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.Q6;
                if (i < arrayList.size()) {
                    fi7 fi7Var = (fi7) arrayList.get(i);
                    if (fi7Var != null && fi7Var.i1() == this.J5.i1() && fi7.E0(fi7Var.k) == fi7.E0(this.J5.k)) {
                        this.J5 = fi7Var;
                        nx1 nx1Var = this.H5;
                        if (nx1Var != null) {
                            nx1Var.a(fi7Var);
                        }
                        if (z) {
                            ji7 ji7Var = this.B5;
                            if (ji7Var != null) {
                                fi7 fi7Var2 = this.J5;
                                ai7 ai7Var = this.F5;
                                if (ai7Var == null) {
                                    ai7Var = a7(fi7Var2.g1());
                                }
                                ji7Var.f(fi7Var2, ai7Var, this.p6, this.H5);
                            }
                            K6();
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
        if (this.i2 == null && getParentActivity() != null) {
            l6();
            if (this.f1 != null) {
                xu1 xu1Var = new xu1(this, getParentActivity(), this, this.Ma);
                this.i2 = xu1Var;
                this.f1.addView(xu1Var, mgf.r(-1, 36, 83));
                this.f1.i(12, this.i2);
                this.f1.h(this.i2);
            }
        }
    }

    public final int n7(fi7 fi7Var) {
        return m7(c7(fi7Var, !TextUtils.isEmpty(this.n8))) - xb(fi7Var);
    }

    public final boolean n8() {
        boolean z;
        boolean z2;
        float f;
        FrameLayout frameLayout;
        if (!this.c && !this.d && this.f == null && this.E0 != null && yxa.c()) {
            Boolean bool = this.lc;
            if (bool == null) {
                bool = Boolean.valueOf(ol6.e(360928));
                this.lc = bool;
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
                if (f2 <= this.X9) {
                    d5(this.fragmentBeginToShow);
                }
                boolean[] zArr = this.Y6;
                boolean z3 = zArr[0];
                ArrayList arrayList = this.Q6;
                if ((!z3 || ((this.h7 != 0 && !zArr[1]) || arrayList.isEmpty())) && this.c7 && f2 > this.X9 && (!arrayList.isEmpty() ? i2 != 0 : this.kc)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || !this.inTransitionAnimation || (frameLayout = this.j1) == null || frameLayout.getVisibility() != 0 || this.j1.getChildCount() <= 0) {
                    if (!z && this.j7 == 0) {
                        d5(this.fragmentBeginToShow);
                    }
                    if (yxa.o() != 0 && !this.za && this.fragmentBeginToShow) {
                        if (z && this.j7 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Drawable m = this.Ma.m();
                        lw1 lw1Var = this.q1;
                        if (lw1Var != null) {
                            m = lw1Var.getBackgroundImage();
                        }
                        if (m instanceof dv7) {
                            dv7 dv7Var = (dv7) m;
                            if (dv7Var.F != z2) {
                                float f3 = 1.0f;
                                if (!z2) {
                                    dv7Var.d();
                                    if (dv7Var.F) {
                                        dv7Var.f = 1.0f - ((dv7Var.f - (((int) (f / 0.125f)) * 0.125f)) / 0.125f);
                                        dv7Var.d = true;
                                    }
                                }
                                dv7Var.F = z2;
                                dv7Var.a();
                                if (z2) {
                                    f3 = 1.5f;
                                }
                                dv7Var.E = f3;
                                dv7Var.A();
                            } else if (z2) {
                                dv7Var.A();
                            }
                        }
                    }
                    if (z || (this.j7 != 0 && System.currentTimeMillis() - this.j7 <= 200)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void n9(long j) {
        getMediaDataController().K0(j, j, true, this.classGuid, null);
    }

    public final void nb() {
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.classGuid = ConnectionsManager.generateClassGuid();
        this.Q7 = 0;
        this.G7 = false;
        this.H7 = true;
        this.D6.clear();
    }

    public final void nc(ArrayList arrayList) {
        mc(true, null, arrayList, null, true, 0, null, false, 0L, true);
    }

    public final void nd(fi7 fi7Var, boolean z) {
        fi7 fi7Var2;
        if (this.H0 != null && this.fragmentView != null) {
            ai7 ai7Var = (ai7) this.T6.f(fi7Var.g1());
            if (ai7Var != null) {
                ArrayList arrayList = ai7Var.d;
                xt1 xt1Var = this.F0;
                if (xt1Var != null) {
                    xt1Var.U(ai7Var);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((fi7) arrayList.get(i)).M1 = true;
                    if (z) {
                        ((fi7) arrayList.get(i)).H = true;
                    }
                }
                this.H0.J(true);
                return;
            }
            fi7 fi7Var3 = (fi7) this.K6[0].get(fi7Var.i1());
            if (z) {
                fi7Var.M1 = true;
                fi7Var.H = true;
            }
            if (this.H0.R) {
                mv6 mv6Var = this.Zb;
                if (mv6Var != null) {
                    fi7Var2 = (fi7) mv6Var.f(fi7Var.i1());
                } else {
                    fi7Var2 = null;
                }
                int indexOf = this.H0.T.indexOf(fi7Var2);
                if (fi7Var2 != null && z) {
                    fi7Var2.M1 = true;
                    fi7Var2.H = true;
                }
                if (indexOf >= 0) {
                    gw1 gw1Var = this.H0;
                    gw1Var.g(gw1Var.N + indexOf);
                    return;
                }
                return;
            }
            int indexOf2 = this.Q6.indexOf(fi7Var3);
            if (indexOf2 >= 0) {
                gw1 gw1Var2 = this.H0;
                gw1Var2.g(gw1Var2.N + indexOf2);
            }
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        if (this.k4 != 1 && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if ((eVar instanceof yx1) && ((yx1) eVar).c8()) {
                return false;
            }
        }
        if (this.d7 && !this.Kb) {
            return true;
        }
        return false;
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        M6(((dqa) arrayList.get(0)).d, ((dqa) arrayList.get(0)).i);
        eqa.W(getAccountInstance(), arrayList, this.p6, this.J5, this.q4, null, this.H5, true, false, this.L5, null, z, i, 0, ((dqa) arrayList.get(0)).t, null, e7(), 0L, false, j, q7(), this.C5, null, false);
        K4();
        if (i != 0) {
            int i2 = this.l4;
            if (i2 == -1) {
                this.l4 = 0;
                i2 = 0;
            }
            this.l4 = arrayList.size() + i2;
            Ad(true);
        }
    }

    public final void o5() {
        pu1 pu1Var;
        ou1 ou1Var;
        ou1 ou1Var2;
        lu1 lu1Var = this.e0;
        if (lu1Var != null && lu1Var.r4) {
            MediaController.x().R = false;
            return;
        }
        TLRPC.Chat chat = this.e;
        if (chat != null && !hh2.v(chat)) {
            MediaController.x().R = false;
        } else if (!a.x && (((pu1Var = this.h1) == null || pu1Var.getVisibility() != 0) && (((ou1Var = this.X) == null || ou1Var.getVisibility() != 0) && ((ou1Var2 = this.k3) == null || ou1Var2.getVisibility() != 0)))) {
            MediaController.x().R = true;
        } else {
            MediaController.x().R = false;
        }
    }

    public final void o6() {
        if (this.R3 == null && getParentActivity() != null) {
            UndoView undoView = new UndoView(getParentActivity(), this, false, this.Ma);
            this.R3 = undoView;
            undoView.setAdditionalTranslationY(cn.M(51.0f));
            this.q1.addView(this.R3, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
    }

    public final int o7(View view) {
        tk4.b("getScrollingOffsetForView view=" + view + " results in {" + ((this.E0.getMeasuredHeight() - view.getBottom()) - this.E0.getPaddingBottom()) + "} chatHeight=" + this.E0.getMeasuredHeight() + " bottom=" + view.getBottom() + " paddingBottom=" + this.E0.getPaddingBottom());
        return (this.E0.getMeasuredHeight() - view.getBottom()) - this.E0.getPaddingBottom();
    }

    public final boolean o8() {
        if (this.f != null && this.h == null && this.k4 == 0 && getMessagesController().u2(this.f.id)) {
            return true;
        }
        return false;
    }

    public final void o9() {
        if (this.s5) {
            this.s5 = false;
            MediaController x = MediaController.x();
            if (x.I() && !x.J() && x.i1 == this.classGuid) {
                x.B0(false);
            }
        }
    }

    public final void oa() {
        a5(5, this.i1, true);
        a5(1, this.e0, false);
        a5(4, this.k3, true);
        a5(3, this.h1, false);
        a5(2, this.X, false);
        float f = this.Md.e;
        u8g u8gVar = this.Rd;
        float d = dg9.d(1.0f, f, 1.0f - ((float[]) u8gVar.b)[5], 1.0f);
        zx1 zx1Var = this.i1;
        if (zx1Var != null) {
            zx1Var.setTotalVisibilityFactor(d);
        }
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            lu1Var.setTranslationY(cn.M(54.0f) * d);
        }
        ou1 ou1Var = this.k3;
        if (ou1Var != null) {
            ou1Var.setTranslationY(cn.M(54.0f) * d);
        }
        pu1 pu1Var = this.h1;
        if (pu1Var != null) {
            pu1Var.setTranslationY(cn.M(54.0f) * d);
        }
        ou1 ou1Var2 = this.X;
        if (ou1Var2 != null) {
            ou1Var2.setTranslationY(cn.M(54.0f) * d);
        }
        ee2 ee2Var = this.Y;
        if (ee2Var != null) {
            ee2Var.setInputBubbleAlpha((int) ((1.0f - d) * 255.0f));
            this.Y.setInputBubbleTranslationY(cn.M(54.0f) * d);
        }
        ed();
        pu1 pu1Var2 = this.h1;
        fp0 fp0Var = this.Kd;
        if (pu1Var2 != null) {
            pu1Var2.setTotalVisibilityFactor((1.0f - fp0Var.e) * ((float[]) u8gVar.b)[3]);
        }
        nh2 nh2Var = this.xa;
        if (nh2Var != null) {
            float f2 = fp0Var.e;
            if (nh2Var.W != f2) {
                nh2Var.W = f2;
                this.fragmentView.invalidate();
            }
        }
        I5();
    }

    public final void ob() {
        this.Hc = null;
        this.Fc = 0;
        this.Gc = -1;
        this.Ic = null;
        this.Jc = null;
        this.C1.d(false);
    }

    public final void oc(fi7 fi7Var) {
        lc(true, fi7Var, null, null, null, true, 0, null, false, 0L, null, true);
    }

    public final void od() {
        o8 o8Var;
        int i;
        if (this.h != null) {
            return;
        }
        vt1 vt1Var = this.E0;
        du1 du1Var = this.b2;
        if ((du1Var != null && du1Var.N) || ((o8Var = this.o9) != null && o8Var.isShowing())) {
            i = 4;
        } else {
            i = 0;
        }
        vt1Var.setImportantForAccessibility(i);
    }

    @Override
    public final void onActivityResultFragment(int r12, int r13, final android.content.Intent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.onActivityResultFragment(int, int, android.content.Intent):void");
    }

    @Override
    public final boolean onBackPressed(boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.onBackPressed(boolean):boolean");
    }

    @Override
    public final void onBecomeFullyHidden() {
        ArrayList arrayList;
        P7();
        if (!getMessagesController().R3() && getMessagesController().M3 <= 0 && getMessagesController().g4 < 2 && !getUserConfig().p() && (arrayList = this.Q6) != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                fi7 fi7Var = (fi7) arrayList.get(i);
                if (fi7Var != null && !fi7Var.a4() && ((fi7.d5(fi7Var.k) || fi7Var.s4()) && !fi7Var.R4() && (fi7Var.k.media_unread || hh2.V(this.e)))) {
                    rnc.z(fi7Var, false);
                }
            }
        }
        this.Y3 = false;
        Q7();
        ArrayList arrayList2 = rnc.S;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        l31 l31Var = this.Jc;
        if (l31Var != null) {
            l31Var.a(false);
            this.Jc = null;
        }
        this.X3.h();
        super.onBecomeFullyHidden();
    }

    @Override
    public void onBecomeFullyVisible() {
        this.Y3 = true;
        super.onBecomeFullyVisible();
        if (this.U) {
            showDialog(this.T);
        }
        if (this.hc) {
            lu1 lu1Var = this.e0;
            if (lu1Var != null) {
                lu1Var.v1();
                lu1 lu1Var2 = this.e0;
                lu1Var2.X0 = false;
                q12 q12Var = lu1Var2.Y0;
                if (q12Var != null) {
                    q12Var.s(false);
                }
            }
            this.hc = false;
        }
        if (this.O1 != null) {
            cn.h3(new bs1(this, (byte) 1), 600L);
        }
        if (this.L4 && !this.M4) {
            this.M4 = true;
            w51 I = d61.b0(this).I(2131623993, xo6.M0(2131743043, null), xo6.M0(2131743045, null));
            I.j = 5000;
            I.w = new bs1(this, (byte) 2);
            I.k(true);
        }
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        ji2 ji2Var = this.Ga;
        if (ji2Var != null && ji2Var.d()) {
            this.Ga.setHiddenByScroll(true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        fi7 fi7Var;
        long j;
        long j2;
        long j3;
        qt1 qt1Var = this.t1;
        if (qt1Var != null) {
            ViewTreeObserver viewTreeObserver = qt1Var.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(new ks1(this, viewTreeObserver));
        }
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
        S5(true);
        if (!cn.S1()) {
            if (configuration.orientation == 2) {
                if ((!PhotoViewer.D0() || !PhotoViewer.r0().W0()) && (fi7Var = MediaController.x().y0) != null && fi7.X4(fi7Var.k)) {
                    PhotoViewer.r0().U1(null, this, this.Ma);
                    getFileLoader().f0(fi7Var.I0(), false);
                    MediaController.x().l(true, true, false, true);
                    PhotoViewer r0 = PhotoViewer.r0();
                    if (fi7Var.D != 0) {
                        j = this.p6;
                        j2 = this.h7;
                        j3 = c();
                    } else {
                        j = 0;
                        j2 = 0;
                        j3 = 0;
                    }
                    if (r0.n1(fi7Var, null, null, null, null, null, null, 0, this.ob, null, j, j2, j3, false, null, null)) {
                        PhotoViewer.r0().n4 = this;
                    }
                    M7(false);
                    MediaController.x().z0 = null;
                }
            } else if (PhotoViewer.D0() && PhotoViewer.r0().p2) {
                PhotoViewer r02 = PhotoViewer.r0();
                if (r02.J2.c0()) {
                    if (r02.c3) {
                        r02.J2.r0(false);
                    }
                    MediaController x = MediaController.x();
                    m2d m2dVar = r02.J2;
                    fi7 fi7Var2 = r02.V4;
                    if (m2dVar != null && fi7Var2 != null) {
                        int i = fi7Var2.K1;
                        ok4.I(i).f0(fi7Var2.I0(), true);
                        x.J0 = false;
                        x.m();
                        x.I0 = m2dVar;
                        x.y0 = fi7Var2;
                        int i2 = x.q0 + 1;
                        x.q0 = i2;
                        m2dVar.N = new p17(x, i2, fi7Var2, (byte) 0);
                        x.T0 = false;
                        TextureView textureView = x.K0;
                        if (textureView != null) {
                            m2dVar.z0(textureView);
                        }
                        x.d(fi7Var2);
                        x.l0();
                        x.k0 = false;
                        fi7 fi7Var3 = x.y0;
                        x.y0 = fi7Var2;
                        if (!yxa.k(true)) {
                            x.v0(x.s);
                        }
                        x.u0(x.y0);
                        j38.f(i).k(j38.j2, fi7Var2, fi7Var3);
                    }
                    r02.J2 = null;
                }
                PhotoViewer.r0().C(false, true);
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
        fs1 fs1Var = this.Ea;
        float f = 0.0f;
        if (z && this.za && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar instanceof yx1) {
                this.V4 = true;
                yx1 yx1Var = (yx1) eVar;
                yx1Var.Ba = this;
                this.fragmentView.setAlpha(0.0f);
                this.q1.setSkipBackgroundDrawing(true);
                this.t1.setTranslationY(cn.M(8.0f));
                this.t1.getAvatarImageView().setAlpha(0.0f);
                this.t1.getAvatarImageView().setTranslationY(-cn.M(8.0f));
                this.Aa = true;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                lu1 lu1Var = this.e0;
                if (lu1Var != null) {
                    lu1Var.measure(View.MeasureSpec.makeMeasureSpec(cn.q.x, 1073741824), -2146483649);
                }
                ou1 ou1Var = this.X;
                if (ou1Var != null) {
                    ou1Var.measure(View.MeasureSpec.makeMeasureSpec(cn.q.x, 1073741824), -2146483649);
                }
                lu1 lu1Var2 = this.e0;
                if (lu1Var2 == null) {
                    measuredHeight = 0;
                } else {
                    measuredHeight = lu1Var2.getMeasuredHeight();
                }
                ou1 ou1Var2 = this.X;
                if (ou1Var2 == null) {
                    measuredHeight2 = 0;
                } else {
                    measuredHeight2 = ou1Var2.getMeasuredHeight();
                }
                int max = Math.max(measuredHeight, measuredHeight2);
                lu1 lu1Var3 = yx1Var.e0;
                if (lu1Var3 == null) {
                    measuredHeight3 = 0;
                } else {
                    measuredHeight3 = lu1Var3.getMeasuredHeight();
                }
                ou1 ou1Var3 = this.X;
                if (ou1Var3 == null) {
                    measuredHeight4 = 0;
                } else {
                    measuredHeight4 = ou1Var3.getMeasuredHeight();
                }
                this.wa = -(Math.max(measuredHeight3, measuredHeight4) - max);
                ofFloat2.addUpdateListener(new gm(this, yx1Var, (byte) 6));
                dd();
                AnimatorSet animatorSet = new AnimatorSet();
                this.Da = animatorSet;
                animatorSet.addListener(new et1(this, yx1Var, runnable));
                this.Da.setDuration(300L);
                this.Da.setInterpolator(m93.f);
                this.Da.playTogether(ofFloat2);
                cn.h3(fs1Var, 200L);
                return this.Da;
            }
        }
        if (this.Ra && getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
            e eVar2 = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
            if (eVar2 instanceof qkc) {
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
                this.Ta = f;
                ofFloat.addUpdateListener(new xg0(this, (byte) 1));
                this.Sa = true;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    aVar.invalidate();
                }
                lw1 lw1Var = this.q1;
                if (lw1Var != null) {
                    lw1Var.invalidate();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Da = animatorSet2;
                animatorSet2.addListener(new ft1(this, z, runnable));
                this.Da.setDuration(150L);
                this.Da.playTogether(ofFloat);
                if (z) {
                    cn.h3(fs1Var, 200L);
                } else {
                    this.Da.start();
                }
                return this.Da;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        ef efVar = this.T;
        if (efVar != null && dialog == efVar) {
            getMessagesController().V(0, this.p6, false);
            hx5 hx5Var = this.parentLayout;
            if (hx5Var != null && !hx5Var.getFragmentStack().isEmpty() && this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) != this) {
                removeSelfFromStack();
                ((e) this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1)).finishFragment();
                return;
            }
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.onFragmentCreate():boolean");
    }

    @Override
    public void onFragmentDestroy() {
        boolean z;
        s1b s1bVar;
        cn.r(this.Ib);
        k20 k20Var = this.Ab;
        if (k20Var != null) {
            k20Var.w = null;
            e5b e5bVar = (e5b) k20Var.d;
            if (e5bVar.e(k20Var)) {
                e5bVar.a(false);
            }
        }
        long j = this.p6;
        int[] iArr = rnc.P;
        ArrayList arrayList = new ArrayList(rnc.U.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fi7 fi7Var = (fi7) obj;
            if (fi7.E0(fi7Var.k) == j) {
                rnc.B(fi7Var);
            }
        }
        getMessagesController().K4.remove(Integer.valueOf(this.classGuid));
        super.onFragmentDestroy();
        y22 y22Var = this.g4;
        if (y22Var != null) {
            cn.r(y22Var.f);
            y22Var.L = false;
            ej4 ej4Var = y22Var.h;
            ej4Var.e &= ej4Var.d;
            ej4Var.b();
            ti4 ti4Var = y22Var.J;
            if (ti4Var != null) {
                ti4Var.a.b(false);
                ti4Var.a();
            }
        }
        int i2 = this.currentAccount;
        HashMap hashMap = (HashMap) ui4.a.a;
        if (hashMap.get(Integer.valueOf(i2)) == this) {
            hashMap.remove(Integer.valueOf(i2));
        }
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            lu1Var.m1();
        }
        qt1 qt1Var = this.t1;
        if (qt1Var != null && (s1bVar = qt1Var.g0) != null) {
            s1bVar.b(qt1Var.K);
        }
        du1 du1Var = this.b2;
        if (du1Var != null && du1Var.getAdapter() != null) {
            this.b2.getAdapter().P();
        }
        f71 f71Var = this.c2;
        if (f71Var != null) {
            f71Var.d();
        }
        s sVar = this.u3;
        if (sVar != null) {
            sVar.q();
        }
        p13 e = p13.e();
        if (e.l == this.P9) {
            e.W = null;
            e.a0 = null;
            e.Y = null;
            e.l = null;
            e.c0 = null;
            e.k();
        }
        getNotificationCenter().j(this.na);
        j38.e().j(this.oa);
        getNotificationCenter().j(this.pa);
        getNotificationCenter().j(this.qa);
        Q7();
        bs1 bs1Var = this.h6;
        if (bs1Var != null) {
            cn.r(bs1Var);
            this.h6 = null;
        }
        j38 notificationCenter = getNotificationCenter();
        zu1 zu1Var = this.Va;
        notificationCenter.getClass();
        boolean z2 = g41.a;
        if (Thread.currentThread() == a.d.getLooper().getThread()) {
            if (notificationCenter.h.remove(zu1Var)) {
                notificationCenter.o();
            }
            pq7 messagesController = getMessagesController();
            long j2 = this.p6;
            if (this.k4 == 1) {
                z = true;
            } else {
                z = false;
            }
            messagesController.d5(j2, z, false);
            if (this.A4) {
                this.A4 = false;
                getMessagesController().q4(this.p6);
            }
            qra qraVar = this.Sb;
            if (qraVar != null) {
                qraVar.a();
                this.Sb = null;
            }
            getNotificationCenter().n(this, j38.s);
            if (this.k4 == 0 && cn.S1()) {
                getNotificationCenter().k(j38.j0, Long.valueOf(this.p6), Long.valueOf(c()), Boolean.TRUE);
            }
            if (this.f != null) {
                MediaController x = MediaController.x();
                if (x.J1 == null) {
                    x.J1 = new rx(x, (byte) 9);
                }
                a.d.postDelayed(x.J1, 5000L);
            }
            da4 da4Var = this.X3;
            if (da4Var != null) {
                da4Var.h();
            }
            if (this.f != null) {
                getMessagesController().m1.remove(Long.valueOf(this.f.id));
            }
            cn.C2(getParentActivity(), this.classGuid);
            f71 f71Var2 = this.c2;
            if (f71Var2 != null) {
                f71Var2.C0();
                this.c2 = null;
            }
            cn.O3(getParentActivity());
            if (hh2.T(this.e)) {
                getMessagesController().o5(this.e, this.classGuid, true, null);
                TLRPC.ChatFull chatFull = this.x8;
                if (chatFull != null && chatFull.linked_chat_id != 0) {
                    getMessagesController().o5(getMessagesController().N0(Long.valueOf(this.x8.linked_chat_id)), this.classGuid, true, null);
                }
            }
            mw1 mw1Var = this.C9;
            if (mw1Var != null) {
                mw1Var.e(false);
            }
            xt1 xt1Var = this.F0;
            if (xt1Var != null) {
                xt1Var.N();
            }
            tu1 tu1Var = this.eb;
            if (tu1Var != null) {
                tu1Var.c();
            }
            this.Ja = null;
            hx5 parentLayout = getParentLayout();
            if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                int indexOf = parentLayout.getFragmentStack().indexOf(this) - (!ee ? 1 : 0);
                hx5 parentLayout2 = getParentLayout();
                if (parentLayout2 != null && parentLayout2.getPulledDialogs() != null) {
                    int i3 = 0;
                    while (i3 < parentLayout2.getPulledDialogs().size()) {
                        if (((yf0) parentLayout2.getPulledDialogs().get(i3)).b > indexOf) {
                            parentLayout2.getPulledDialogs().remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                }
            }
            ee = false;
            l31 l31Var = this.Jc;
            if (l31Var != null) {
                l31Var.a(false);
                this.Jc = null;
            }
            pg2 pg2Var = this.Oa;
            yx1 yx1Var = pg2Var.a;
            ArrayList arrayList2 = pg2Var.f;
            ArrayList arrayList3 = pg2Var.e;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                yx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList3.get(i4)).intValue(), false);
            }
            arrayList3.clear();
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                yx1Var.getConnectionsManager().cancelRequest(((Integer) arrayList2.get(i5)).intValue(), false);
            }
            arrayList2.clear();
            v99 v99Var = this.A8;
            if (v99Var != null) {
                v99Var.b(true);
                this.A8 = null;
            }
            afb afbVar = this.Fd;
            if (afbVar != null) {
                afbVar.setMessageCell(null);
                cn.F2(this.Fd);
                this.Fd = null;
                return;
            }
            return;
        }
        jr4.h("removePostponeNotificationsCallback allowed only from MAIN thread");
    }

    @Override
    public final void onPause() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.onPause():void");
    }

    @Override
    public final void onRemoveFromParent() {
        this.rc = true;
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null && fi7.X4(fi7Var.k)) {
            MediaController.x().k(true, true);
        } else {
            MediaController.x().o0(this.T8, null, null, false);
        }
        afb afbVar = this.Fd;
        if (afbVar != null) {
            afbVar.setMessageCell(null);
            cn.F2(this.Fd);
            this.Fd = null;
        }
        super.onRemoveFromParent();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        f71 f71Var;
        f71 f71Var2;
        boolean z;
        boolean z2;
        boolean z3;
        a52 a52Var;
        lu1 lu1Var = this.e0;
        boolean z4 = false;
        if (lu1Var != null && i == 2 && lu1Var.b4 != null) {
            if (iArr.length > 0 && iArr[0] == 0) {
                eqa.B(lu1Var.U).n0(lu1Var.a4, lu1Var.b4);
            }
            lu1Var.b4 = null;
            lu1Var.a4 = null;
        }
        du1 du1Var = this.b2;
        if (du1Var != null && du1Var.getAdapter() != null) {
            cf7 adapter = this.b2.getAdapter();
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
            f71 f71Var3 = this.c2;
            if (f71Var3 != null) {
                f71Var3.s1.o0();
            }
            cj2 cj2Var = this.Ja;
            if (cj2Var != null && (a52Var = cj2Var.Q1) != null) {
                a52Var.s1.o0();
            }
        } else if ((i == 5 || i == 30) && (f71Var = this.c2) != null) {
            if (i == 5 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                f71Var.K0();
            }
        } else if ((i == 17 || i == 18) && (f71Var2 = this.c2) != null) {
            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f71Var2.s1;
            if (iArr.length > 0 && iArr[0] == 0) {
                z4 = true;
            }
            chatAttachAlertPhotoLayout.k0(z4);
            this.c2.s1.o0();
        } else if (i == 21) {
            if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ma, getParentActivity());
                String M0 = xo6.M0(2131689472, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131746874, null);
                alertDialog$Builder.g(xo6.M0(2131746862, null), new xr1(this, (byte) 3));
                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                alertDialog$Builder.o();
            }
        } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Za(0);
        } else if (i == 20 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Za(2);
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
                    d8d.l(this.e, null, this.w8, null, getParentActivity(), this, getAccountInstance());
                    return;
                }
                TLRPC.User user2 = this.f;
                if (i == 102) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                TLRPC.UserFull userFull = this.y8;
                if (userFull != null && userFull.video_calls_available) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d8d.m(user2, z2, z3, getParentActivity(), getMessagesController().b2(this.f.id), getAccountInstance());
                return;
            }
            d8d.h(getParentActivity(), null, i);
        }
    }

    @Override
    public final void onResume() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.onResume():void");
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
            lb5 lb5Var = this.N;
            if (lb5Var != null) {
                Iterator it = lb5Var.w.iterator();
                while (it.hasNext()) {
                    go0 go0Var = ((io0) it.next()).k0;
                    if (go0Var != null) {
                        go0Var.h = true;
                    }
                }
            }
            lb5 lb5Var2 = this.O;
            if (lb5Var2 != null) {
                Iterator it2 = lb5Var2.w.iterator();
                while (it2.hasNext()) {
                    go0 go0Var2 = ((io0) it2.next()).k0;
                    if (go0Var2 != null) {
                        go0Var2.h = true;
                    }
                }
            }
            Paint paint = this.e9;
            if (paint != null) {
                paint.setColor(getThemedColor(l8c.m8));
            }
            RadialProgressView radialProgressView = this.w0;
            if (radialProgressView != null) {
                if (yxa.B0) {
                    i2 = l8c.Ea;
                } else {
                    i2 = l8c.Tc;
                }
                radialProgressView.setProgressColor(getThemedColor(i2));
            }
            pu1 pu1Var = this.h1;
            if (pu1Var != null) {
                pu1Var.setAccentColor(getThemedColor(l8c.xi));
            }
            a01 a01Var = this.M0;
            if (a01Var != null && a01Var.getBackground() != null && ((themedColor4 = getThemedColor(l8c.xi)) != this.P0 || this.gc != l8c.I.o())) {
                this.P0 = themedColor4;
                this.gc = l8c.I.o();
                Drawable background = this.M0.getBackground();
                l8c.G1(background, themedColor4, false);
                l8c.G1(background, d8c.b(themedColor4), true);
            }
            Eb();
        } catch (Exception e) {
            tk4.g(e, true);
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
                numberTextView.setTextColor(getThemedColor(l8c.Qe));
            }
            RadialProgressView radialProgressView3 = this.d3;
            if (radialProgressView3 != null) {
                radialProgressView3.setProgressColor(getThemedColor(l8c.Pe));
            }
            vj6 vj6Var = this.m2;
            if (vj6Var != null && this.W0) {
                vj6Var.setEmojiColor(getThemedColor(l8c.Re));
            }
            if (this.T0 != null && (themedColor3 = getThemedColor(l8c.s6)) != this.Q0) {
                this.Q0 = themedColor3;
                this.T0.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
            }
            if (this.U0 != null && (themedColor2 = getThemedColor(l8c.xi)) != this.R0) {
                this.R0 = themedColor2;
                this.U0.setTint(themedColor2);
            }
            if (this.V0 != null && (themedColor = getThemedColor(l8c.B6)) != this.S0) {
                this.S0 = themedColor;
                this.V0.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            yx8 yx8Var = this.Vd;
            if (yx8Var != null && (i = this.X0) >= 0) {
                yx8Var.setColor(getThemedColor(i));
            }
            if (!set2.isEmpty()) {
                int themedColor5 = getThemedColor(l8c.j7);
                for (r7 r7Var : set2) {
                    if (r7Var != null) {
                        r7Var.a(themedColor5, themedColor5);
                    }
                }
            }
            if (!set.isEmpty()) {
                int v0 = l8c.v0(null, l8c.j7, false);
                for (r7 r7Var2 : set) {
                    if (r7Var2 != null) {
                        r7Var2.a(v0, v0);
                    }
                }
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public void onTransitionAnimationEnd(boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.onTransitionAnimationEnd(boolean, boolean):void");
    }

    @Override
    public void onTransitionAnimationStart(boolean z, boolean z2) {
        int[] iArr;
        my1 my1Var;
        super.onTransitionAnimationStart(z, z2);
        System.currentTimeMillis();
        int i = j38.r;
        int i2 = j38.L2;
        int i3 = j38.I0;
        int i4 = j38.s;
        if (z) {
            if (!this.k6) {
                this.k6 = true;
                qd();
            }
            iArr = this.na == 0 ? new int[]{i, i4, i3, i2, j38.C} : new int[]{i, i4, i3, i2};
            this.j6 = false;
            if (!z2) {
                this.l6 = SystemClock.elapsedRealtime();
            }
        } else {
            iArr = uwc.D(this.f) ? new int[]{i, i4, i3, i2, j38.X} : null;
            lu1 lu1Var = this.e0;
            if (lu1Var != null && (my1Var = lu1Var.K2) != null) {
                cn.r(my1Var);
                lu1Var.K2 = null;
            }
        }
        v5();
        this.na = getNotificationCenter().p(iArr, this.na, true);
    }

    @Override
    public final boolean p() {
        return this.W9;
    }

    public final boolean p5(boolean z, boolean z2) {
        lu1 lu1Var = this.e0;
        if (lu1Var == null || !lu1Var.b1()) {
            return false;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ma, getParentActivity());
            boolean z3 = this.e0.g1;
            ef efVar = alertDialog$Builder.a;
            if (z3) {
                efVar.V = xo6.M0(2131751318, null);
                efVar.X = xo6.M0(2131751319, null);
            } else {
                efVar.V = xo6.M0(2131751315, null);
                efVar.X = xo6.M0(2131751316, null);
            }
            alertDialog$Builder.j(xo6.M0(2131751317, null), new t71((byte) 2, this, z2));
            alertDialog$Builder.g(xo6.M0(2131751694, null), null);
            showDialog(efVar);
            return true;
        }
        return true;
    }

    public final ArrayList p6(fi7 fi7Var, boolean z) {
        ArrayList r = yz6.r(fi7Var);
        int i1 = fi7Var.i1();
        fi7Var.D0();
        if (i1 != 0) {
            ArrayList arrayList = this.Q6;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                fi7 fi7Var2 = (fi7) arrayList.get(size);
                if ((fi7.E0(fi7Var2.k) != this.h7 || fi7.E0(fi7Var.k) == this.h7) && (((this.h == null && fi7Var2.i1() > i1) || (this.h != null && fi7Var2.i1() < i1)) && ((fi7.d5(fi7Var2.k) || fi7Var2.s4()) && !fi7Var2.e5() && !fi7Var2.r4() && (!z || (fi7Var2.k.media_unread && !fi7Var2.Z3()))))) {
                    r.add(fi7Var2);
                }
            }
        }
        return r;
    }

    public final px1 p7() {
        px1 px1Var = this.Dd;
        if (px1Var == null) {
            px1 px1Var2 = new px1(this);
            this.Dd = px1Var2;
            return px1Var2;
        }
        return px1Var;
    }

    public final boolean p8() {
        if (getUserConfig().e() == a() && !getMessagesController().I1().b && getUserConfig().p()) {
            return true;
        }
        return false;
    }

    public final void p9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        if (tL_error == null) {
            x57.e0(this.currentAccount).I0(false, true, null);
            sa(user.id, this.I8, false);
        }
    }

    public final void pa(boolean z, boolean z2) {
        if (this.W3) {
            cn.h3(new d10(this, (byte) 18), 200L);
            if (z2) {
                this.W3 = false;
            }
        }
        if (z && !this.xb) {
            cn.Z2(getParentActivity(), this.classGuid);
        }
    }

    public final void pb(defpackage.eg2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.pb(eg2):void");
    }

    public final void pc(fi7 fi7Var, nx1 nx1Var) {
        mc(true, fi7Var, null, null, true, 0, nx1Var, false, 0L, true);
    }

    public final void pd(ArrayList arrayList, boolean z) {
        for (int i = 0; i < arrayList.size(); i++) {
            this.H0.M((fi7) arrayList.get(i), false, z);
        }
    }

    public final void q5() {
        if (!this.bd) {
            this.bd = true;
            if (!this.cd && this.k4 == 0 && !getMessagesController().I1().b && getMessagesController().I1().c() > 2) {
                if (this.O1 != null && pq7.f1().getInt("savedhint", 0) < 1) {
                    this.O1.y();
                    this.cd = true;
                    pq7.f1().edit().putInt("savedhint", pq7.f1().getInt("savedhint", 0) + 1).putInt("savedsearchhint", pq7.f1().getInt("savedsearchhint", 0) + 1).apply();
                } else if (this.P1 != null && pq7.f1().getInt("savedsearchhint", 0) < 1) {
                    this.P1.y();
                    this.cd = true;
                    pq7.f1().edit().putInt("savedsearchhint", pq7.f1().getInt("savedsearchhint", 0) + 1).apply();
                } else {
                    r5();
                }
            }
        }
    }

    public final void q6(final int i, final int i2, final boolean z) {
        this.H0.Q.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.Q6;
            if (i3 >= arrayList.size()) {
                break;
            }
            fi7 fi7Var = (fi7) arrayList.get(i3);
            int i4 = fi7Var.k.date;
            if (i4 <= i || i4 >= i2) {
                this.H0.Q.add(fi7Var);
            }
            i3++;
        }
        vt1 vt1Var = this.E0;
        if (vt1Var != null) {
            vt1Var.setEmptyView(null);
        }
        if (this.H0.Q.isEmpty()) {
            Dc(true);
        }
        gw1 gw1Var = this.H0;
        gw1Var.P = true;
        gw1Var.J(true);
        o6();
        UndoView undoView = this.R3;
        if (undoView == null) {
            return;
        }
        undoView.l(this.p6, 81, new Runnable() {
            @Override
            public final void run() {
                long j;
                yx1 yx1Var = yx1.this;
                pq7 messagesController = yx1Var.getMessagesController();
                long j2 = yx1Var.p6;
                if (hh2.T(yx1Var.e)) {
                    j = yx1Var.p6;
                } else {
                    j = 0;
                }
                messagesController.b0(j2, j, i, i2, z, new hq1(yx1Var, (byte) 25));
            }
        }, new hq1(this, (byte) 21));
    }

    public final long q7() {
        fi7 fi7Var;
        TLRPC.Message message;
        fi7 fi7Var2;
        TLRPC.Message message2;
        if (!hh2.p0(this.e) || !hh2.A(this.currentAccount, this.e, 24)) {
            return 0L;
        }
        long j = this.w4;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && (fi7Var2 = this.L5) != null && (message2 = fi7Var2.k) != null) {
            return km3.n(message2.saved_peer_id);
        }
        if (i == 0 && (fi7Var = this.J5) != null && (message = fi7Var.k) != null) {
            return km3.n(message.saved_peer_id);
        }
        return j;
    }

    public final boolean q8() {
        if (this.q4 != null) {
            return true;
        }
        return false;
    }

    public final void q9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user) {
        TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
        tLMethod_messages_toggleBotInAttachMenu.bot = pq7.v1(this.currentAccount).r1(user.id);
        tLMethod_messages_toggleBotInAttachMenu.enabled = true;
        tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new or1(this, tL_attachMenuBot, user, (byte) 1), 66);
    }

    public final void qa() {
        this.V4 = true;
        mw1 mw1Var = this.C9;
        cn.r(mw1Var.f0);
        mw1Var.z = false;
        hq1 hq1Var = new hq1(this, (byte) 3);
        int i = this.b8;
        if (i != 0) {
            Ab(i, 0, false, this.a8 ? 1 : 0, true, 0, null, null, hq1Var);
            return;
        }
        int i2 = this.Z7;
        if (i2 > 0) {
            Ab(i2, 0, true, this.a8 ? 1 : 0, true, 0, null, null, hq1Var);
            return;
        }
        zb(!this.fc, hq1Var);
        this.fc = false;
        if (!this.Z4.isEmpty()) {
            this.g5 = true;
            this.f5 = ((Integer) this.Z4.get(0)).intValue();
        }
    }

    public final void qb() {
        dv7 j;
        wx1 wx1Var = this.Ma;
        if (wx1Var != null) {
            Drawable m = wx1Var.m();
            if (this.fragmentView != null) {
                m = this.q1.getBackgroundImage();
            }
            if (m instanceof fc2) {
                m = ((fc2) m).c(true);
            }
            if (m instanceof dv7) {
                ((dv7) m).y(false);
            }
            Drawable themedDrawable = getThemedDrawable("drawableMsgOut");
            if ((themedDrawable instanceof fh7) && (j = ((fh7) themedDrawable).j()) != null) {
                j.y(false);
            }
        }
    }

    public final void qc(uk7 uk7Var) {
        lc(true, null, null, null, null, true, 0, null, false, 0L, uk7Var, true);
    }

    public final void qd() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.qd():void");
    }

    @Override
    public final ec2 r() {
        return this.t1;
    }

    public final void r5() {
        eg2 eg2Var;
        ws5 ws5Var;
        boolean z;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions;
        ws5 ws5Var2 = this.Q1;
        if (ws5Var2 != null && !ws5Var2.c0 && !this.ed && this.bd && !this.Od.f && System.currentTimeMillis() - this.dd > 1800 && pq7.f1().getInt("savedsearchtaghint", 0) < 1) {
            int[] iArr = new int[2];
            int childCount = this.E0.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = this.E0.getChildAt(childCount);
                    if (childAt instanceof eg2) {
                        eg2Var = (eg2) childAt;
                        qm9 qm9Var = eg2Var.R;
                        fi7 primaryMessageObject = eg2Var.getPrimaryMessageObject();
                        if (primaryMessageObject == null || (message = primaryMessageObject.k) == null || (tL_messageReactions = message.reactions) == null) {
                            z = false;
                        } else {
                            z = tL_messageReactions.reactions_as_tags;
                        }
                        if (z && !qm9Var.s.isEmpty()) {
                            eg2Var.getLocationInWindow(iArr);
                            float f = iArr[1] + qm9Var.c;
                            if (f >= cn.M(240.0f) && f <= (cn.q.y - cn.M(25.0f)) - cn.n) {
                                break;
                            }
                        }
                    }
                    childCount--;
                } else {
                    eg2Var = null;
                    break;
                }
            }
            if (eg2Var != null) {
                qm9 qm9Var2 = eg2Var.R;
                this.ed = true;
                eg2Var.getLocationInWindow(iArr);
                this.Q1.setTranslationY(((iArr[1] - ws5Var.getTop()) - cn.M(120.0f)) + qm9Var2.c);
                this.Q1.q(0.0f, (((nm9) qm9Var2.s.get(0)).z / 2.0f) + (-cn.M(16.0f)) + iArr[0] + qm9Var2.b);
                this.Q1.y();
                pq7.f1().edit().putInt("savedsearchtaghint", 1).apply();
                return;
            }
            cn.r(new d10(this, (byte) 17));
            cn.h3(new d10(this, (byte) 17), 2000L);
        }
    }

    public final void r6(eg2 eg2Var, fi7 fi7Var, CharacterStyle characterStyle, final String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        int i;
        boolean z5;
        CharacterStyle characterStyle2;
        boolean z6;
        eg2 eg2Var2;
        int i2;
        TLRPC.WebPage webPage;
        int i3;
        int i4;
        fi7 fi7Var2 = fi7Var;
        final ky0 ky0Var = new ky0(this, fi7Var2, characterStyle, (byte) 23);
        g76 L = g76.L(this, eg2Var);
        qca qcaVar = new qca(getParentActivity(), this.Ma);
        L.p = new fp1(qcaVar, (byte) 0);
        if (!str.startsWith("video?") && !m31.g(Uri.parse(str), false, null)) {
            z = true;
        } else {
            z = false;
        }
        boolean W2 = getMessagesController().W2(str);
        if (W2 && z) {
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
            eg2Var2 = eg2Var;
        } else {
            if (z2 && !z3) {
                i3 = 2131231938;
            } else {
                i3 = 2131232280;
            }
            if (z2 && !z3) {
                i4 = 2131747353;
            } else {
                i4 = 2131747379;
            }
            String M0 = xo6.M0(i4, null);
            z4 = z;
            i = 2131232280;
            str2 = "mailto:";
            rn7 rn7Var = new rn7(this, str, characterStyle, fi7Var2, eg2Var, z2, z3, ky0Var, (byte) 1);
            z5 = z3;
            characterStyle2 = characterStyle;
            fi7Var2 = fi7Var2;
            z6 = z2;
            eg2Var2 = eg2Var;
            L.b(i3, M0, rn7Var, false);
        }
        if ((z6 && !z5) || startsWith) {
            L.b(i, xo6.M0(2131747355, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    ky0 ky0Var2 = ky0Var;
                    yx1 yx1Var = this;
                    switch (b) {
                        case 0:
                            yx1Var.Z8(ky0Var2, str3);
                            return;
                        default:
                            yx1Var.a9(ky0Var2, str3);
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z5 && !z6 && z4 && !W2) {
            L.b(2131231938, xo6.M0(2131747353, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r1;
                    String str3 = str;
                    ky0 ky0Var2 = ky0Var;
                    yx1 yx1Var = this;
                    switch (b) {
                        case 0:
                            yx1Var.Z8(ky0Var2, str3);
                            return;
                        default:
                            yx1Var.a9(ky0Var2, str3);
                            return;
                    }
                }
            }, false);
        }
        TLRPC.MessageMedia q1 = fi7.q1(fi7Var2);
        if ((q1 instanceof TLRPC.TL_messageMediaWebPage) && (webPage = q1.webpage) != null && webPage.cached_page != null && TextUtils.equals(webPage.url, str)) {
            L.b(2131231847, xo6.M0(2131747352, null), new hp1(this, fi7Var2, (byte) 0), false);
        }
        if (z5) {
            i2 = 2131751686;
        } else if (startsWith) {
            i2 = 2131751684;
        } else {
            i2 = 2131751685;
        }
        L.b(2131232118, xo6.M0(i2, null), new gi(this, str, fi7Var2, startsWith, (byte) 5), false);
        if (W2 && !z5 && !startsWith && !str.startsWith("tg:")) {
            L.b(2131232535, xo6.M0(2131742284, null), new jo1(this, str, (byte) 2), false);
        }
        qcaVar.e(L);
        if (str.startsWith(str2)) {
            SpannableString spannableString = new SpannableString(str.substring(7));
            spannableString.setSpan(characterStyle2, 0, spannableString.length(), 33);
            qcaVar.f(eg2Var2, characterStyle2, spannableString, false);
        } else if (characterStyle2 instanceof ntc) {
            String d = m31.d(((ntc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            SpannableString spannableString2 = new SpannableString(d);
            spannableString2.setSpan(characterStyle2, 0, spannableString2.length(), 33);
            qcaVar.f(eg2Var2, characterStyle2, spannableString2, false);
        } else {
            qcaVar.f(eg2Var2, characterStyle2, null, false);
        }
        showDialog(qcaVar);
    }

    public final float r7(float f) {
        return (this.E0.getY() + f) - this.q1.getBackgroundTranslationY();
    }

    public final boolean r8() {
        if (j8()) {
            return getMessagesController().I1().e();
        }
        imc imcVar = this.k2;
        if (imcVar == null || !imcVar.a.f) {
            return false;
        }
        if (!hh2.u0(this.e)) {
            TLRPC.User user = this.f;
            if (!uwc.w(user) || !user.bot_forum_sidebar) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void r9(TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLRPC.User user) {
        if (tL_error == null) {
            tL_attachMenuBot.side_menu_disclaimer_needed = false;
            tL_attachMenuBot.inactive = false;
            x57.e0(this.currentAccount).I0(false, true, null);
            sa(user.id, this.I8, false);
        }
    }

    public final void rb() {
        boolean z;
        fi7 fi7Var;
        CharSequence charSequence;
        boolean z2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        long j;
        pu1 pu1Var;
        lu1 lu1Var = this.e0;
        if (lu1Var != null && lu1Var.v2) {
            return;
        }
        TLRPC.SuggestedPost suggestedPost = null;
        if (!this.q5 && lu1Var != null && (pu1Var = this.h1) != null && pu1Var.getVisibility() != 0) {
            fi7Var = this.J5;
            charSequence = cn.q1(this.e0.getDraftMessage());
            z = this.e0.Q3;
        } else {
            z = true;
            fi7Var = null;
            charSequence = null;
        }
        if (this.I5) {
            charSequence = null;
        }
        CharSequence[] charSequenceArr = {charSequence};
        x57 mediaDataController = getMediaDataController();
        TLRPC.EncryptedChat encryptedChat = this.h;
        if (encryptedChat != null && cn.Z0(encryptedChat.layer) < 101) {
            z2 = false;
        } else {
            z2 = true;
        }
        ArrayList Z = mediaDataController.Z(charSequenceArr, z2, false);
        long T5 = T5(fi7Var);
        TLRPC.DraftMessage U = getMediaDataController().U(this.p6, T5);
        if (U != null) {
            richMessage = U.rich_message;
        } else {
            richMessage = null;
        }
        x57 mediaDataController2 = getMediaDataController();
        long j2 = this.p6;
        CharSequence charSequence2 = charSequenceArr[0];
        if (fi7Var != null && !fi7Var.p && fi7Var.j1 == null && !this.I5) {
            message = fi7Var.k;
        } else {
            message = null;
        }
        nx1 nx1Var = this.H5;
        uk7 uk7Var = this.C5;
        if (uk7Var != null) {
            suggestedPost = uk7Var.c();
        }
        TLRPC.SuggestedPost suggestedPost2 = suggestedPost;
        lu1 lu1Var2 = this.e0;
        if (lu1Var2 != null) {
            j = lu1Var2.getEffectId();
        } else {
            j = 0;
        }
        mediaDataController2.V1(j2, T5, charSequence2, Z, message, nx1Var, suggestedPost2, j, !z, false, richMessage);
    }

    public final void rc(boolean z, TLRPC.WebPage webPage, boolean z2) {
        mc(z, null, null, webPage, true, 0, null, z2, 0L, true);
    }

    public final void rd() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.C1 == null) {
            return;
        }
        boolean z4 = false;
        if (this.L9 && !G7() && !this.e0.c1() && !this.xb && (!this.L3 || getMediaDataController().c1.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.l6 != 0 && SystemClock.elapsedRealtime() >= this.l6 + 150) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.D1 = false;
        } else {
            this.Z7 = 0;
            this.F6 = 0;
            z2 = true;
        }
        lu1 lu1Var = this.e0;
        if (lu1Var != null && lu1Var.a()) {
            z3 = true;
        } else {
            z3 = false;
        }
        b32 b32Var = this.C1;
        if (z && !z3) {
            z4 = true;
        }
        b32Var.e(1, z4, z2);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.t8 = bundle.getString("path");
    }

    @Override
    public final void s() {
        if (!this.B4) {
            if (this.f != null) {
                TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.f.id));
                if (a2 != null) {
                    this.f = a2;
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
            qt1 qt1Var = this.t1;
            if (qt1Var != null) {
                qt1Var.b();
            }
        }
    }

    public final void s5(boolean z) {
        int i;
        if (this.G0 != null && !this.M5 && !this.H0.P && !this.B7) {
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
            gw1 gw1Var = this.H0;
            if (gw1Var.R) {
                int i6 = gw1Var.I;
                if (i6 >= 0 && i4 >= 0 && i6 >= i4 && i6 <= i3) {
                    getMediaDataController().S0();
                    return;
                }
                return;
            }
            final int b = gw1Var.b();
            if (z) {
                i = 25;
            } else {
                i = 5;
            }
            final int i7 = i;
            if (this.k4 == 7) {
                if ((b - i4) - i2 <= i7 && !this.c7 && !this.Y6[0]) {
                    this.c7 = true;
                    this.D6.add(Integer.valueOf(this.r6));
                    or5 a = or5.a(this.currentAccount);
                    String str = this.N3;
                    int i8 = this.classGuid;
                    int i9 = this.h4;
                    int i10 = this.r6;
                    this.r6 = i10 + 1;
                    a.e(i8, i9, i10, str);
                    return;
                }
                return;
            }
            cn.g3(new Runnable() {
                @Override
                public final void run() {
                    yx1.this.w8(b, i4, i2, i7);
                }
            });
        }
    }

    public final void s6(CharacterStyle characterStyle, boolean z, fi7 fi7Var, eg2 eg2Var) {
        Object[] objArr;
        int i;
        TLRPC.WebPage webPage;
        boolean z2;
        int i2;
        fi7 fi7Var2;
        fi7 fi7Var3;
        fi7 fi7Var4;
        TLRPC.WebPage webPage2;
        fi7 fi7Var5;
        eg2 eg2Var2;
        fi7 messageObject;
        ArrayList arrayList;
        ai7 ai7Var;
        TLRPC.Message message;
        if (characterStyle != null && getParentActivity() != null) {
            boolean z3 = true;
            boolean z4 = true;
            char c = 1;
            char c2 = 1;
            if (!e8() && (fi7Var == null || (message = fi7Var.k) == null || !message.noforwards)) {
                objArr = null;
            } else {
                objArr = 1;
            }
            eg2 eg2Var3 = null;
            if (characterStyle instanceof ktc) {
                if (objArr == null || a() == 489000) {
                    ((ktc) characterStyle).a();
                    o6();
                    UndoView undoView = this.R3;
                    if (undoView != null) {
                        undoView.j(58, 0L, null);
                    }
                }
                if (z && eg2Var != null) {
                    eg2Var.u3(-1);
                }
            } else if (characterStyle instanceof otc) {
                TLRPC.User a2 = getMessagesController().a2(Utilities.A(((otc) characterStyle).getURL()));
                if (a2 != null) {
                    pq7.v1(this.currentAccount).N3(a2, null, this, 0);
                }
                if (z && eg2Var != null) {
                    eg2Var.u3(-1);
                }
                fa(fi7Var, false, false);
            } else if (characterStyle instanceof lx4) {
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = ((lx4) characterStyle).b;
                if (tL_messageEntityFormattedDate == null || (messageObject = eg2Var.getMessageObject()) == null) {
                    eg2Var2 = eg2Var;
                } else {
                    if (messageObject.g1() != 0 && (ai7Var = (ai7) this.T6.f(messageObject.g1())) != null) {
                        arrayList = ai7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = yz6.r(messageObject);
                    }
                    ArrayList arrayList2 = arrayList;
                    long e = getUserConfig().e();
                    String A = xo6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
                    g76 L = g76.L(this, eg2Var);
                    qca qcaVar = new qca(getParentActivity(), this.Ma);
                    L.p = new fp1(qcaVar, (byte) 0);
                    L.b(2131232118, xo6.M0(2131745893, null), new np1(this, qcaVar, A, (byte) 0), false);
                    eg2Var2 = eg2Var;
                    L.b(2131232092, xo6.M0(2131745894, null), new lo7(this, L, messageObject, eg2Var, A, tL_messageEntityFormattedDate, qcaVar, (byte) 5), false);
                    L.b(2131232277, xo6.M0(2131745892, null), new op1(this, L, e, tL_messageEntityFormattedDate, arrayList2, qcaVar, (byte) 0), false);
                    SpannableString spannableString = new SpannableString(A);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    qcaVar.e(L);
                    qcaVar.f(eg2Var2, characterStyle, spannableString, false);
                    showDialog(qcaVar);
                }
                if (eg2Var2 != null) {
                    eg2Var2.u3(-1);
                }
            } else if (characterStyle instanceof ltc) {
                String url = ((ltc) characterStyle).getURL();
                if (url != null && url.startsWith("tel:")) {
                    t6(eg2Var, characterStyle, url.substring(4));
                    if (z && eg2Var != null) {
                        eg2Var.u3(-1);
                        return;
                    }
                    return;
                }
                SparseArray[] sparseArrayArr = this.K6;
                if (fi7Var != null) {
                    if (url.startsWith("/")) {
                        if (itc.h) {
                            lu1 lu1Var = this.e0;
                            TLRPC.Chat chat = this.e;
                            if (chat == null || !chat.megagroup) {
                                z4 = false;
                            }
                            lu1Var.R1(fi7Var, url, z, z4);
                            if (!z && this.e0.getFieldText() == null) {
                                J7(false);
                            }
                        }
                        if (z && eg2Var != null) {
                            eg2Var.u3(-1);
                            return;
                        }
                        return;
                    } else if (url.startsWith("video") && !z) {
                        int intValue = Utilities.z(url).intValue();
                        if (fi7Var.q5()) {
                            webPage2 = fi7Var.k.media.webpage;
                            fi7Var4 = fi7Var;
                        } else {
                            fi7 fi7Var6 = fi7Var.C;
                            if (fi7Var6 != null && fi7Var6.q5()) {
                                fi7Var4 = fi7Var.C;
                                webPage2 = fi7Var4.k.media.webpage;
                            } else {
                                fi7Var4 = fi7Var;
                                webPage2 = null;
                            }
                        }
                        if (webPage2 != null) {
                            n24.E0(this, fi7Var4, this.ob, webPage2.site_name, webPage2.title, webPage2.url, webPage2.embed_url, webPage2.embed_width, webPage2.embed_height, intValue, c8());
                            return;
                        }
                        if (!fi7.X4(fi7Var4.k) && (fi7Var5 = fi7Var4.C) != null) {
                            if (fi7.E0(fi7Var5.k) == this.p6) {
                                c = 0;
                            }
                            fi7 fi7Var7 = (fi7) sparseArrayArr[c].get(fi7Var4.C.i1());
                            if (fi7Var7 == null) {
                                fi7Var4 = fi7Var4.C;
                            } else {
                                fi7Var4 = fi7Var7;
                            }
                        } else {
                            eg2Var3 = eg2Var;
                        }
                        fi7Var4.c0 = intValue / ((float) fi7Var4.P0());
                        Da(eg2Var3, fi7Var4);
                        return;
                    }
                }
                if (fi7Var != null && url.startsWith("audio")) {
                    int intValue2 = Utilities.z(url).intValue();
                    if (!fi7Var.U3() && (fi7Var3 = fi7Var.C) != null) {
                        if (fi7.E0(fi7Var3.k) == this.p6) {
                            c2 = 0;
                        }
                        fi7Var2 = (fi7) sparseArrayArr[c2].get(fi7Var.C.i1());
                    } else {
                        fi7Var2 = fi7Var;
                    }
                    if (fi7Var2 != null) {
                        float f = intValue2;
                        float P0 = f / ((float) fi7Var2.P0());
                        MediaController mediaController = getMediaController();
                        if (mediaController.H(fi7Var2)) {
                            fi7Var2.b0 = P0;
                            mediaController.f0(fi7Var2, P0);
                            if (mediaController.G()) {
                                mediaController.Q(fi7Var2);
                            }
                        } else {
                            fi7Var2.c0 = f / ((float) fi7Var2.P0());
                            mediaController.Q(fi7Var2);
                        }
                        if (z && eg2Var != null) {
                            eg2Var.u3(-1);
                        }
                        if (!fi7.d5(fi7Var2.k)) {
                            showDialog(new a50(getParentActivity(), this.Ma));
                        }
                    }
                } else if (url.startsWith("tonaddress:")) {
                    String substring = url.substring(11);
                    c F = c.F(this.currentAccount);
                    boolean isValidAddress = WalletEngine2.isValidAddress(substring);
                    TLRPC.User[] userArr = new TLRPC.User[1];
                    zoa zoaVar = new zoa(this, eg2Var, isValidAddress, substring, userArr, characterStyle);
                    if (isValidAddress) {
                        ct1 ga = ga(eg2Var, characterStyle);
                        boolean[] zArr = {false};
                        if (ga != null) {
                            ga.b = new pp1(zArr, (byte) 0);
                            ga.d();
                        }
                        F.p0(new qp1(this, zArr, ga, userArr, zoaVar, (byte) 0), substring);
                    } else {
                        zoaVar.run();
                    }
                    if (eg2Var != null) {
                        eg2Var.u3(-1);
                    }
                } else if (url.startsWith("card:")) {
                    String substring2 = url.substring(5);
                    ct1 ga2 = ga(eg2Var, characterStyle);
                    TLMethod_payments_getBankCardData tLMethod_payments_getBankCardData = new TLMethod_payments_getBankCardData();
                    tLMethod_payments_getBankCardData.number = substring2;
                    ga2.b = new wo1(this, getConnectionsManager().sendRequest(tLMethod_payments_getBankCardData, new hq0(this, ga2, eg2Var, substring2, characterStyle, (byte) 3), null, null, 0, getMessagesController().x3, 1, true), (byte) 4);
                    ga2.d();
                    eg2Var.u3(-1);
                } else {
                    va(characterStyle, url, z, eg2Var, fi7Var);
                }
            } else {
                String url2 = ((URLSpan) characterStyle).getURL();
                if (url2 != null && url2.startsWith("tel:")) {
                    t6(eg2Var, characterStyle, url2.substring(4));
                } else if (z) {
                    r6(eg2Var, fi7Var, characterStyle, url2);
                    if (eg2Var != null) {
                        eg2Var.u3(-1);
                    }
                } else {
                    fa(fi7Var, false, false);
                    if (url2 != null && url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                        Activity parentActivity = getParentActivity();
                        if (!url2.contains("://")) {
                            url2 = "https://".concat(url2);
                        }
                        m31.u(parentActivity, url2);
                        return;
                    }
                    boolean z5 = characterStyle instanceof ntc;
                    if ((z5 && (url2 == null || !url2.startsWith("mailto:"))) || cn.H3(url2)) {
                        if (fi7Var != null) {
                            i2 = fi7Var.i1();
                        } else {
                            i2 = 0;
                        }
                        if (Aa(url2, eg2Var, characterStyle, i2, 1)) {
                            return;
                        }
                    } else {
                        if (fi7Var != null) {
                            TLRPC.MessageMedia messageMedia = fi7Var.k.media;
                            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                                String lowerCase = url2.toLowerCase();
                                String lowerCase2 = fi7Var.k.media.webpage.url.toLowerCase();
                                if ((lowerCase.contains("telegram.org/blog") || m31.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                                    ui4.h.r(url2);
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.O1.P().k(fi7Var) == null) {
                                        createArticleViewer(false).L(fi7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        if (fi7Var != null) {
                            i = fi7Var.i1();
                        } else {
                            i = 0;
                        }
                        if (!Aa(url2, eg2Var, characterStyle, i, 1)) {
                            z3 = z5;
                        } else {
                            return;
                        }
                    }
                    if (m31.A(url2)) {
                        z2 = false;
                    } else {
                        z2 = z3;
                    }
                    Va(2, url2, characterStyle, eg2Var, z2);
                }
            }
        }
    }

    public final void s8(int i) {
        int i2;
        TLRPC.Message message;
        int i3;
        ArrayList arrayList = this.Q6;
        if (!arrayList.isEmpty()) {
            int i4 = 1;
            fi7 fi7Var = (fi7) y50.g(1, arrayList);
            if ((((fi7) arrayList.get(0)).k.date >= i && fi7Var.k.date <= i) || (fi7Var.k.date >= i && this.Y6[0])) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    fi7 fi7Var2 = (fi7) arrayList.get(size);
                    if (fi7Var2.k.date >= i && fi7Var2.i1() != 0) {
                        int i1 = fi7Var2.i1();
                        if (fi7.E0(fi7Var2.k) != this.h7) {
                            i4 = 0;
                        }
                        l(i1, 0, false, i4, true, 0);
                        return;
                    }
                }
            } else if (!km3.B(this.p6)) {
                int M0 = this.G0.M0();
                int K0 = this.G0.K0();
                while (true) {
                    if (K0 <= M0) {
                        gw1 gw1Var = this.H0;
                        int i5 = gw1Var.N;
                        if (K0 >= i5 && K0 < gw1Var.O && (message = ((fi7) arrayList.get(K0 - i5)).k) != null) {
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
                this.w9.e(i2);
                ef efVar = this.yc;
                if (efVar != null) {
                    efVar.dismiss();
                }
                td(false);
                ef efVar2 = new ef(3, this.Ma, getParentActivity());
                this.yc = efVar2;
                efVar2.setOnCancelListener(this.Ua);
                this.yc.r(1000L);
                int i6 = this.r6;
                this.y9 = i6;
                this.A9 = false;
                this.D6.add(Integer.valueOf(i6));
                this.z9 = 0;
                this.B9 = false;
                pq7 messagesController = getMessagesController();
                long j = this.p6;
                long j2 = this.h7;
                int i7 = this.classGuid;
                int i8 = this.k4;
                long j3 = this.w4;
                int i9 = this.G4;
                int i10 = this.r6;
                this.r6 = i10 + 1;
                messagesController.k3(j, j2, false, 30, 0, i, true, 0, i7, 4, i8, j3, i9, i10, this.B4);
                this.q3.setAlpha(0.0f);
                this.q3.setTag(null);
                this.B3 = 0.0f;
                hd();
                this.r3.setTag(null);
            }
        }
    }

    public final void s9(TLRPC.User user, AtomicBoolean atomicBoolean, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
        tLMethod_messages_toggleBotInAttachMenu.bot = pq7.v1(this.currentAccount).r1(user.id);
        tLMethod_messages_toggleBotInAttachMenu.enabled = true;
        tLMethod_messages_toggleBotInAttachMenu.write_allowed = atomicBoolean.get();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new or1(this, tL_attachMenuBot, user, (byte) 0), 66);
    }

    public final void sa(long j, String str, boolean z) {
        ta();
        f71 f71Var = this.c2;
        if (f71Var != null) {
            f71Var.a1(j, str, z, false);
        }
    }

    @Override
    public final void saveKeyboardPositionBeforeTransition() {
        hq1 hq1Var = this.Ya;
        if (hq1Var != null) {
            cn.r(hq1Var);
        }
        lu1 lu1Var = this.e0;
        if (lu1Var != null && this.q1 != null && lu1Var.getAdjustPanLayoutHelper() != null && !this.e0.getAdjustPanLayoutHelper().f) {
            this.Xa = this.q1.getKeyboardHeight();
        } else {
            this.Xa = -1;
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.t8;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final void sb() {
        eg2 eg2Var = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= this.E0.getChildCount()) {
                break;
            }
            View childAt = this.E0.getChildAt(i);
            if ((childAt instanceof qj2) && childAt.getBottom() > 0 && childAt.getTop() < this.E0.getHeight()) {
                eg2Var = childAt;
                break;
            }
            if (childAt instanceof eg2) {
                eg2 eg2Var2 = (eg2) childAt;
                int min = Math.min(eg2Var2.getBottom(), this.E0.getHeight()) - Math.max(0, eg2Var2.getTop());
                if (min > i2) {
                    eg2Var = eg2Var2;
                    i2 = min;
                }
            }
            i++;
        }
        if (eg2Var != null) {
            yt1 yt1Var = this.G0;
            this.E0.getClass();
            yt1Var.h1(RecyclerView.U(eg2Var), eg2Var.getTop() - ((int) this.X9), false);
        }
    }

    public final void sc(boolean z) {
        if (this.q3 != null && !h8() && !this.da) {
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
                this.z3.addListener(new es1(this, (byte) 5));
                this.z3.start();
            }
            if (!z) {
                V7();
                this.t3 = (short) 1000;
            }
        }
    }

    public final void sd() {
        b32 b32Var = this.C1;
        f00 f00Var = this.w;
        if (b32Var != null) {
            this.C1.setTranslationY((((-f00Var.d()) - this.Y.getInputBubbleHeight()) - z7(emc.c)) - cn.M(13.0f));
        }
        if (this.w1 != null) {
            this.w1.setTranslationY((-f00Var.d()) - cn.M(16.0f));
        }
    }

    @Override
    public final void setInMenuMode(boolean z) {
        int i;
        super.setInMenuMode(z);
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            s6 y = aVar.y();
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
        vt1 vt1Var;
        TLRPC.Message message;
        long j;
        ag0 ag0Var;
        float f;
        float f2;
        lu1 lu1Var;
        int i;
        float f3;
        super.setInPreviewMode(z);
        int i2 = 8;
        boolean z4 = true;
        if (this.f != null && this.u0 != null) {
            TLRPC.UserFull b2 = getMessagesController().b2(this.f.id);
            if (b2 != null && b2.phone_calls_available) {
                this.ta = !this.inPreviewMode;
                this.u0.e(0);
            } else {
                this.ta = false;
                this.u0.e(8);
            }
        }
        qt1 qt1Var = this.t1;
        float f4 = 0.0f;
        if (qt1Var != null) {
            qt1Var.setOccupyStatusBar(!z);
            qt1 qt1Var2 = this.t1;
            if (!this.inPreviewMode) {
                f3 = 52.0f;
            } else {
                f3 = 0.0f;
            }
            qt1Var2.setLayoutParams(mgf.d(-2, -1.0f, 51, f3, 0.0f, 52.0f, 0.0f));
        }
        lu1 lu1Var2 = this.e0;
        if (lu1Var2 != null) {
            if (!z) {
                i = 0;
            } else {
                i = 4;
            }
            lu1Var2.setVisibility(i);
        }
        izb izbVar = this.w1;
        if (izbVar != null) {
            if (this.v5 && !z && ((lu1Var = this.e0) == null || !lu1Var.r4)) {
                i2 = 0;
            }
            izbVar.setVisibility(i2);
        }
        du1 du1Var = this.b2;
        if (du1Var != null) {
            ViewPropertyAnimator animate = du1Var.animate();
            if (!this.e0.r4 && !isInPreviewMode()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.alpha(f2).setInterpolator(m93.f).start();
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            if (!z) {
                ag0Var = new ag0(false);
            } else {
                ag0Var = null;
            }
            aVar.setBackButtonDrawable(ag0Var);
            t7 t7Var = this.n0;
            if (t7Var != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                t7Var.setAlpha(f);
            }
            r6 r6Var = this.k0;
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
        vt1 vt1Var2 = this.E0;
        if (vt1Var2 != null) {
            int childCount = vt1Var2.getChildCount();
            int i3 = 0;
            while (true) {
                vt1Var = this.E0;
                if (i3 >= childCount) {
                    break;
                }
                View childAt = vt1Var.getChildAt(i3);
                fi7 a = rke.a(childAt);
                if (a != null && (message = a.k) != null && message.media_unread && message.mentioned) {
                    if (!fi7.d5(message) && !a.s4()) {
                        int i4 = this.H6 - 1;
                        this.H6 = i4;
                        if (i4 <= 0) {
                            this.H6 = 0;
                            this.I6 = true;
                            xc(false);
                        } else {
                            this.C1.c(2, i4, true);
                        }
                        pq7 messagesController = getMessagesController();
                        int i1 = a.i1();
                        if (hh2.T(this.e)) {
                            j = this.e.id;
                        } else {
                            j = 0;
                        }
                        messagesController.z3(j, i1, this.p6);
                        a.k.media_unread = false;
                    }
                    if (childAt instanceof eg2) {
                        eg2 eg2Var = (eg2) childAt;
                        eg2Var.setHighlighted(false);
                        eg2Var.D3();
                    }
                }
                i3++;
            }
            vt1Var.setItemAnimator(null);
        }
        bd(false);
        Gd();
        fu1 fu1Var = this.q2;
        if (fu1Var != null) {
            if (!z && !this.xb) {
                z3 = true;
            } else {
                z3 = false;
            }
            fu1Var.setEnabled(z3);
        }
        fu1 fu1Var2 = this.s2;
        if (fu1Var2 != null) {
            if (!z && !this.xb) {
                z2 = true;
            } else {
                z2 = false;
            }
            fu1Var2.setEnabled(z2);
        }
        jv1 jv1Var = this.Q2;
        if (jv1Var != null) {
            jv1Var.setEnabled(!isInPreviewMode());
        }
        lw1 lw1Var = this.q1;
        if (lw1Var != null) {
            if (this.inBubbleMode || this.xb || this.inPreviewMode) {
                z4 = false;
            }
            lw1Var.setOccupyStatusBar(z4);
        }
    }

    @Override
    public final boolean t(final defpackage.gq3 r24, final java.util.ArrayList r25, final java.lang.CharSequence r26, boolean r27, final boolean r28, final int r29, final int r30, defpackage.qkc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.t(gq3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, qkc):boolean");
    }

    public final void t5(fi7 fi7Var) {
        if (fi7Var.D == 4 && !this.N8) {
            boolean z = yxa.a;
            if (!pq7.f1().contains("mapPreviewType")) {
                this.N8 = true;
                el.p0(getParentActivity(), this.currentAccount, new xo1(this, (byte) 11), true, this.Ma);
            }
        }
    }

    public final void t6(eg2 eg2Var, CharacterStyle characterStyle, String str) {
        ct1 ga = ga(eg2Var, characterStyle);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) getContactsController().o0.get(ao8.i(str, false));
        dx0 dx0Var = new dx0(this, eg2Var, str, tL_contact, characterStyle, (byte) 3);
        if (tL_contact != null) {
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(tL_contact.user_id));
            if (a2 != null) {
                dx0Var.a(a2);
                return;
            } else {
                getMessagesStorage().a.b(new ky0(this, tL_contact, dx0Var, (byte) 24));
                return;
            }
        }
        TLMethod_contacts_resolvePhone tLMethod_contacts_resolvePhone = new TLMethod_contacts_resolvePhone();
        tLMethod_contacts_resolvePhone.phone = ao8.i(str, false);
        ga.b = new wo1(this, getConnectionsManager().sendRequest(tLMethod_contacts_resolvePhone, new eq0(this, ga, dx0Var, (byte) 15)), (byte) 2);
        ga.d();
    }

    public final float t7() {
        imc imcVar = this.k2;
        if (imcVar != null) {
            return imcVar.getSideMenuT();
        }
        return 0.0f;
    }

    public final void t8(o8 o8Var) {
        if (Build.VERSION.SDK_INT >= 30 && o8Var != null && o8Var.isShowing()) {
            View contentView = o8Var.getContentView();
            View rootView = contentView.getRootView();
            final boolean[] zArr = new boolean[1];
            final fo7 fo7Var = new fo7(this, rootView, zArr, o8Var, contentView, (byte) 17);
            rootView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                @Override
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    zArr[0] = false;
                    view.post(fo7Var);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
            rootView.addOnLayoutChangeListener(new vn1(fo7Var, (byte) 1));
            rootView.requestApplyInsets();
        }
    }

    public final void t9(TLObject tLObject, TLRPC.User user) {
        TLObject tLObject2;
        int M;
        int M2;
        if (tLObject instanceof TLRPC.TL_attachMenuBotsBot) {
            TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject;
            pq7.v1(this.currentAccount).o4(tL_attachMenuBotsBot.users, false);
            TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
            if (j() != null) {
                tLObject2 = j();
            } else {
                tLObject2 = this.e;
            }
            if (!x57.w(tL_attachMenuBot, tLObject2)) {
                TLRPC.User user2 = this.f;
                if (user2 != null && user2.bot && user.id == tL_attachMenuBot.bot_id) {
                    xyb.v(null, 2131753059, d61.b0(this), null);
                } else if (user2 != null && user2.bot && user.id != tL_attachMenuBot.bot_id) {
                    xyb.v(null, 2131753062, d61.b0(this), null);
                } else if (user2 != null && !user2.bot) {
                    xyb.v(null, 2131753058, d61.b0(this), null);
                } else {
                    TLRPC.Chat chat = this.e;
                    if (chat != null && !hh2.V(chat)) {
                        xyb.v(null, 2131753060, d61.b0(this), null);
                        return;
                    }
                    TLRPC.Chat chat2 = this.e;
                    if (chat2 != null && hh2.V(chat2)) {
                        xyb.v(null, 2131753061, d61.b0(this), null);
                    }
                }
            } else if (!tL_attachMenuBot.inactive) {
                sa(user.id, this.I8, false);
            } else if (!tL_attachMenuBot.show_in_attach_menu && !tL_attachMenuBot.show_in_side_menu) {
                b00 b00Var = new b00(getParentActivity());
                b00Var.setColor(l8c.v0(null, l8c.ca, false));
                n9c.h(l8c.F5, null, b00Var);
                b00Var.setAttachBot(tL_attachMenuBot);
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                ef efVar = alertDialog$Builder.a;
                efVar.Z = b00Var;
                efVar.X = cn.W2(xo6.a0("BotRequestAttachPermission", null, 2131752939, uwc.r(user)));
                alertDialog$Builder.j(xo6.M0(2131753108, null), new ov(this, user, atomicBoolean, tL_attachMenuBot, (byte) 4));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                if (tL_attachMenuBot.request_write_access) {
                    atomicBoolean.set(true);
                    jl2 jl2Var = new jl2(5, getResourceProvider(), getParentActivity());
                    jl2Var.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
                    jl2Var.setBackground(l8c.L0(false));
                    jl2Var.setMultiline(true);
                    jl2Var.e(cn.W2(xo6.a0(null, null, 2131747342, uwc.r(user))), "", true, false, false);
                    if (xo6.a0) {
                        M = cn.M(16.0f);
                    } else {
                        M = cn.M(8.0f);
                    }
                    if (xo6.a0) {
                        M2 = cn.M(8.0f);
                    } else {
                        M2 = cn.M(16.0f);
                    }
                    jl2Var.setPadding(M, 0, M2, 0);
                    jl2Var.setOnClickListener(new ve1(jl2Var, atomicBoolean, (byte) 7));
                    efVar.K = (byte) 6;
                    alertDialog$Builder.n(jl2Var);
                }
                alertDialog$Builder.o();
            } else {
                fld.a(getParentActivity(), new se(this, user, tL_attachMenuBot, (byte) 10), null);
            }
        }
    }

    public final void ta() {
        boolean z;
        boolean z2;
        if (getParentActivity() != null) {
            lu1 lu1Var = this.e0;
            if (lu1Var == null || TextUtils.isEmpty(lu1Var.getSlowModeTimer())) {
                lu1 lu1Var2 = this.e0;
                if (lu1Var2 != null && lu1Var2.i9.f) {
                    z = true;
                } else {
                    z = false;
                }
                Y5();
                f71 f71Var = this.c2;
                if (!z && this.k4 != 9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                f71Var.Y2 = z2;
                f71Var.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                TLRPC.Chat chat = this.e;
                if ((chat == null || this.C5 == null) && !z && this.k4 != 9) {
                    if (chat != null && !hh2.N(chat) && this.e.slowmode_enabled) {
                        this.c2.X0(10, true);
                    } else {
                        this.c2.X0(-1, true);
                    }
                } else {
                    this.c2.X0(1, true);
                }
                f71 f71Var2 = this.c2;
                f71Var2.e2 = true;
                f71Var2.E2.setVisibility(0);
                f71Var2.c2 = (byte) 0;
                f71Var2.J0 = false;
                f71Var2.K0 = false;
                f71Var2.r1 = true;
                f71Var2.N0 = null;
                t7 t7Var = f71Var2.z2;
                if (t7Var != null) {
                    f71Var2.y2.setTranslationY(0.0f);
                    t7Var.setVisibility(8);
                }
                this.c2.u0();
                this.c2.i0().setText(this.e0.getFieldText());
                f71 f71Var3 = this.c2;
                f71Var3.C0 = this.Ma;
                showDialog(f71Var3);
            }
        }
    }

    public final void tb(defpackage.fi7 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.tb(fi7):void");
    }

    public final void tc(boolean z) {
        if (this.r3 != null && !h8()) {
            if (this.r3.getTag() == null) {
                ValueAnimator valueAnimator = this.A3;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.r3.setTag(1);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B3, 1.0f);
                this.A3 = ofFloat;
                ofFloat.setDuration(150L);
                this.A3.addUpdateListener(new so1(this, (byte) 3));
                this.A3.addListener(new es1(this, (byte) 7));
                this.A3.start();
            }
            if (!z) {
                V7();
                this.t3 = (short) 1000;
            }
        }
    }

    public final void td(boolean z) {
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
        if ((!q8() || this.B4) && this.e3 != null) {
            if (!this.k6) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (this.Z4.size() > 1 && !this.b3) {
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
            if (objArr == null && !this.Kc && !this.b3) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (objArr != null && !this.Kc && !this.b3) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.Kc && !this.b3) {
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
                    this.f3.setInterpolator(m93.h);
                    this.f3.setDuration(360L);
                    this.f3.addListener(new gs1(this, z5, z6, z7));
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
                if (q8() && !this.B4) {
                    boolean z9 = z8;
                    this.S2.c(z9 ? 1 : 0, 1, z9);
                    return;
                }
                this.S2.c((this.Z4.size() - 1) - Collections.binarySearch(this.Z4, Integer.valueOf(this.d5), Comparator$CC.reverseOrder()), this.Z4.size(), z2);
            }
        }
    }

    @Override
    public final void u(Bitmap bitmap) {
        lu1 lu1Var = this.e0;
        if (lu1Var != null) {
            lu1Var.g8 = bitmap;
            if (lu1Var.G7 && lu1Var.H7) {
                lu1Var.Z2(1.0f, Math.max(0L, 90 - (AnimationUtils.currentAnimationTimeMillis() - lu1Var.S7)), 200L);
            }
        }
    }

    public final void u5(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.u5(boolean):void");
    }

    public final void u6(defpackage.di0 r29, final org.telegram.tgnet.TLRPC.ReactionCount r30, boolean r31, float r32, float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.u6(di0, org.telegram.tgnet.TLRPC$ReactionCount, boolean, float, float):void");
    }

    public final int u7() {
        return (int) (t7() * cn.M(71.0f));
    }

    public final boolean u8(org.telegram.tgnet.TLRPC.MessageEntity r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.u8(org.telegram.tgnet.TLRPC$MessageEntity):boolean");
    }

    public final void u9(TLObject tLObject) {
        if (tLObject != null) {
            TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
            if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                TLRPC.User user = tL_contacts_resolvedPeer.users.get(0);
                if (user.bot && user.bot_attach_menu) {
                    TLMethod_messages_getAttachMenuBot tLMethod_messages_getAttachMenuBot = new TLMethod_messages_getAttachMenuBot();
                    tLMethod_messages_getAttachMenuBot.bot = pq7.v1(this.currentAccount).r1(user.id);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getAttachMenuBot, new ln(this, user, (byte) 14));
                }
            }
        }
    }

    public final void ua() {
        p13.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        Y5();
        this.c2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.c2.X0(1, false);
        f71 f71Var = this.c2;
        f71Var.b3 = true;
        f71Var.a0(null);
        this.c2.u0();
        f71 f71Var2 = this.c2;
        f71Var2.C0 = this.Ma;
        if (this.visibleDialog != null) {
            f71Var2.show();
        } else {
            showDialog(f71Var2);
        }
    }

    public final void ub(long j) {
        yt1 yt1Var;
        fi7 messageObject;
        int o7;
        int abs;
        int i = -1;
        if (this.E0 != null && (yt1Var = this.G0) != null && yt1Var.y < 0) {
            int i2 = 0;
            if (this.a7[0] && yt1Var.K0() == 0) {
                this.J7 = -1;
                return;
            }
            int i3 = Integer.MAX_VALUE;
            for (int childCount = this.E0.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.E0.getChildAt(childCount);
                this.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && (childAt instanceof eg2) && (messageObject = ((eg2) childAt).getMessageObject()) != null && messageObject.f2() == j && (abs = Math.abs((o7 = o7(childAt)))) < i3) {
                    i = messageObject.i1();
                    i2 = o7;
                    i3 = abs;
                }
            }
            this.J7 = i;
            this.K7 = i2;
            return;
        }
        this.J7 = -1;
    }

    public final boolean uc() {
        lu1 lu1Var = this.e0;
        if (lu1Var != null && lu1Var.getVisibility() == 0) {
            SharedPreferences f1 = pq7.f1();
            if (!f1.getBoolean("gifhint", false)) {
                f1.edit().putBoolean("gifhint", true).commit();
                if (getParentActivity() != null && this.fragmentView != null && this.x2 == null) {
                    if (!this.x5) {
                        lu1 lu1Var2 = this.e0;
                        if (lu1Var2 != null) {
                            lu1Var2.b0();
                            x57.e0(lu1Var2.U).Z0(true, true, false, 0);
                            q12 q12Var = lu1Var2.Y0;
                            q12Var.K(false, false);
                            q12Var.P(false, false);
                            q12Var.h.x(1, false);
                            return false;
                        }
                    } else {
                        lw1 lw1Var = this.q1;
                        int indexOfChild = lw1Var.indexOfChild(this.Y);
                        if (indexOfChild != -1) {
                            lu1 lu1Var3 = this.e0;
                            lu1Var3.b0();
                            x57.e0(lu1Var3.U).Z0(true, true, false, 0);
                            q12 q12Var2 = lu1Var3.Y0;
                            q12Var2.K(false, false);
                            q12Var2.P(false, false);
                            q12Var2.h.x(1, false);
                            View view = new View(getParentActivity());
                            this.P2 = view;
                            view.setBackgroundResource(2131232705);
                            int i = indexOfChild + 1;
                            lw1Var.addView(this.P2, i, mgf.d(10, 10.0f, 83, 37.0f, 0.0f, 0.0f, 27.0f));
                            ws5 D4 = D4(310.0f, 3, i, false);
                            this.x2 = D4;
                            D4.d = 2300L;
                            D4.v(xo6.M0(2131743714, null));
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

    public final void ud(int r43, boolean r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.ud(int, boolean):void");
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        return false;
    }

    @Override
    public final void v0(float f, int i) {
        if (i == 2 && f == 0.0f) {
            yx8 yx8Var = this.Vd;
            if (yx8Var != null) {
                this.q1.removeView(yx8Var);
                this.Vd = null;
            }
            lu1 lu1Var = this.e0;
            if (lu1Var != null) {
                lu1Var.u1();
            }
        }
    }

    public final void v5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.v5():void");
    }

    public final void v6(int r40, java.lang.Object... r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.v6(int, java.lang.Object[]):void");
    }

    public final t7 v7() {
        t7 t7Var = this.q0;
        if (t7Var != null && t7Var.getVisibility() == 0 && this.q0.getWidth() != 0 && this.actionBar != null && (this.q0.getParent() instanceof View)) {
            return this.q0;
        }
        return null;
    }

    public final void v8(boolean z, TLRPC.TL_error tL_error, TLObject tLObject, long j, boolean z2, boolean z3, boolean z4, TLMethod tLMethod) {
        int i;
        boolean z5;
        this.Cb = false;
        boolean z6 = true;
        if (!z && (tL_error != null || !(tLObject instanceof TLRPC.Updates))) {
            if (z3) {
                this.Db = false;
            }
            if (tL_error != null) {
                el.c0(this.currentAccount, tL_error, this, tLMethod, new Object[0]);
            }
        } else {
            if (tLObject instanceof TLRPC.Updates) {
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                getMessagesController().o4(updates.users, false);
                getMessagesController().h4(updates.chats, false);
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
                getMessagesStorage().q1(null, arrayList, true, true);
                this.e = N0;
            }
            if (z3) {
                getMessagesController().V(3, -j, false);
            }
            getNotificationCenter().k(j38.Q, Long.valueOf(j));
            getMessagesController().m5(null);
            getNotificationCenter().k(j38.r, new Object[0]);
            j38 notificationCenter = getNotificationCenter();
            int i2 = pq7.A5;
            notificationCenter.k(2, 8192);
            if (z4 && z2 && !z3 && d8() && !isFinishing()) {
                this.Eb = true;
                xo1 xo1Var = this.Ib;
                cn.r(xo1Var);
                cn.h3(xo1Var, 3000L);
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
                jc(i);
            }
        }
        if (this.I0 != null) {
            hc(false, true);
            if (!this.Eb && !this.Hb) {
                z6 = false;
            }
            bd(z6);
            this.Hb = false;
        }
    }

    public final void v9(java.lang.String r9, android.text.style.CharacterStyle r10, defpackage.fi7 r11, defpackage.eg2 r12, int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.v9(java.lang.String, android.text.style.CharacterStyle, fi7, eg2, int, int):void");
    }

    public final void va(final CharacterStyle characterStyle, final String str, boolean z, final eg2 eg2Var, final fi7 fi7Var) {
        TLRPC.Message message;
        if (z) {
            int i = -1;
            if (str.startsWith("@")) {
                if (eg2Var != null) {
                    eg2Var.u3(-1);
                }
                String substring = str.substring(1);
                ct1 ga = ga(eg2Var, characterStyle);
                TLObject f2 = getMessagesController().f2(substring);
                qp1 qp1Var = new qp1(this, ga, eg2Var, substring, characterStyle);
                TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                tLMethod_account_checkUsername.username = substring;
                ga.b = new wo1(this, getConnectionsManager().sendRequest(tLMethod_account_checkUsername, new hq0(this, f2, qp1Var, substring, ga, (byte) 4)), (byte) 7);
                ga.d();
                return;
            } else if (characterStyle == null) {
                i01 i01Var = new i01(1, (h8c) this.Ma, (Context) getParentActivity(), false);
                i01Var.E();
                if (str.startsWith("video?")) {
                    i = Utilities.z(str).intValue();
                }
                final int i2 = i;
                if (i2 >= 0) {
                    i01Var.R = cn.h0(i2, false, false);
                    i01Var.S = false;
                } else {
                    i01Var.R = m31.d(str, true);
                    i01Var.S = false;
                    i01Var.T = true;
                }
                CharSequence[] charSequenceArr = (e8() || !(fi7Var == null || (message = fi7Var.k) == null || !message.noforwards)) ? new CharSequence[]{xo6.M0(2131747379, null)} : new CharSequence[]{xo6.M0(2131747379, null), xo6.M0(2131751690, null)};
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                    @Override
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        yx1.this.v9(str, characterStyle, fi7Var, eg2Var, i2, i3);
                    }
                };
                i01Var.O = charSequenceArr;
                i01Var.N = onClickListener;
                i01Var.J0 = new n1(eg2Var, (byte) 12);
                showDialog(i01Var);
                return;
            } else {
                if (eg2Var != null) {
                    eg2Var.u3(-1);
                }
                r6(eg2Var, fi7Var, characterStyle, str);
                return;
            }
        }
        fa(fi7Var, false, false);
        String c = m31.c(str);
        if (c != null) {
            String lowerCase = c.toLowerCase();
            if (!hh2.O(lowerCase, this.e) && !uwc.t(lowerCase, this.f)) {
                if (str.startsWith("@")) {
                    getMessagesController().M3(lowerCase, this, 0, ga(eg2Var, characterStyle));
                    return;
                } else {
                    Va(0, str, characterStyle, eg2Var, false);
                    return;
                }
            }
            qt1 qt1Var = this.t1;
            if (qt1Var != null) {
                qt1Var.e(false, false);
            } else {
                ac();
            }
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            Va(0, str, characterStyle, eg2Var, false);
        } else {
            int i3 = this.k4;
            if (i3 != 1 && i3 != 2 && i3 != 7) {
                if (str.contains("@")) {
                    presentFragment(new fr5(str, this.resourceProvider));
                    return;
                } else {
                    za(str, false);
                    return;
                }
            }
            this.v9.u(str);
            if (this.k4 != 7) {
                finishFragment();
            }
        }
    }

    public final void vb() {
        int i;
        int i2;
        vt1 vt1Var = this.E0;
        if (vt1Var != null && this.G0 != null) {
            for (int childCount = vt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = this.E0.getChildAt(childCount);
                this.E0.getClass();
                i2 = RecyclerView.U(childAt);
                if (i2 >= 0 && rke.d(childAt)) {
                    i = o7(childAt);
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

    public final void vc() {
        TLRPC.ChatFull chatFull = this.x8;
        if (chatFull != null && !this.M5) {
            TLRPC.Chat chat = this.e;
            if (chat.creator && chat.megagroup && !chat.gigagroup && chatFull.pending_suggestions.contains("CONVERT_GIGAGROUP") && this.visibleDialog == null) {
                cn.h3(new d10(this, (byte) 6), 1000L);
            }
        }
    }

    public final void vd() {
        fi7 fi7Var;
        TLRPC.Message message;
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this.B4 && !this.b5.isEmpty() && this.Z4.size() == 1 && ((Integer) this.Z4.get(0)).intValue() == c() + 1) {
            fi7Var = (fi7) this.b5.get(this.Z4.get(0));
        } else {
            fi7Var = null;
        }
        this.r4 = fi7Var;
        if (this.B4 && fi7Var != null && (message = fi7Var.k) != null && (tL_forumTopic = this.v4) != null && !fi7.J5(tL_forumTopic.from_id, message.from_id)) {
            TLRPC.Chat chat = this.e;
            TLRPC.Peer peer = this.r4.k.from_id;
            if (chat == null) {
                if (peer == null) {
                    return;
                }
            } else if (peer != null) {
                if (hh2.T(chat) && (peer instanceof TLRPC.TL_peerChannel)) {
                    if (chat.id == peer.channel_id) {
                        return;
                    }
                } else if (!hh2.T(chat) && (peer instanceof TLRPC.TL_peerChat) && chat.id == peer.chat_id) {
                    return;
                }
            }
            this.r4 = null;
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        boolean z;
        int i2;
        int i3;
        p22 p22Var;
        if (i == 0) {
            oa();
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
            vt1 vt1Var = this.E0;
            if (vt1Var != null && vt1Var.getLayerType() != i4) {
                this.E0.setLayerType(i4, null);
            }
            if (Build.VERSION.SDK_INT < 28 && (p22Var = this.d0) != null && p22Var.getLayerType() != i4) {
                this.d0.setLayerType(i4, null);
            }
        } else if (i == 2) {
            oa();
            K5();
            yx8 yx8Var = this.Vd;
            if (yx8Var != null) {
                yx8Var.setAnimatedVisibility(this.Md.e);
            }
        } else {
            int i7 = 8;
            if (i == 3) {
                fp0 fp0Var = this.Nd;
                float f3 = 1.0f - fp0Var.e;
                this.f1.setAlpha(f3);
                c32 c32Var = this.f1;
                if (f3 > 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                c32Var.setVisibility(i3);
                float f4 = 1.0f - fp0Var.e;
                imc imcVar = this.k2;
                if (imcVar != null) {
                    imcVar.setAlpha(f4);
                    imc imcVar2 = this.k2;
                    if (f4 <= 0.0f) {
                        i6 = 8;
                    }
                    imcVar2.setVisibility(i6);
                }
            } else if (i == 4) {
                me meVar = this.d4;
                fp0 fp0Var2 = this.Od;
                if (meVar != null) {
                    float f5 = fp0Var2.e;
                    meVar.setAlpha(f5);
                    me meVar2 = this.d4;
                    if (f5 > 0.0f) {
                        i7 = 0;
                    }
                    meVar2.setVisibility(i7);
                }
                if (fp0Var2.e < 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                p22 p22Var2 = this.d0;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                p22Var2.setVisibility(i2);
                D5();
                if (fp0Var2.e >= 1.0f) {
                    z2 = false;
                }
                vt1 vt1Var2 = this.E0;
                if (z2) {
                    i5 = 0;
                }
                vt1Var2.setVisibility(i5);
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

    public final boolean w5(View view) {
        CharSequence slowModeTimer = this.e0.getSlowModeTimer();
        if (slowModeTimer != null) {
            Gc(view, slowModeTimer, true);
            return true;
        }
        return false;
    }

    public final void w6(int r29, java.lang.Object... r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.w6(int, java.lang.Object[]):void");
    }

    public final int w7(int i) {
        SparseIntArray sparseIntArray = this.n5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Zd;
            Zd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void w8(int i, int i2, int i3, int i4) {
        char c;
        long j;
        int i5 = (i - i2) - i3;
        ArrayList arrayList = this.D6;
        if (i5 <= i4 && !this.c7) {
            boolean[] zArr = this.Y6;
            boolean z = zArr[0];
            int[] iArr = this.U6;
            int[] iArr2 = this.X6;
            boolean[] zArr2 = this.Z6;
            if (!z) {
                this.c7 = true;
                arrayList.add(Integer.valueOf(this.r6));
                if (this.N6.size() != 0) {
                    pq7 messagesController = getMessagesController();
                    long j2 = this.p6;
                    j = 0;
                    long j3 = this.h7;
                    int i6 = iArr[0];
                    boolean z2 = !zArr2[0];
                    int i7 = iArr2[0];
                    int i8 = this.classGuid;
                    int i9 = this.k4;
                    long j4 = this.w4;
                    int i10 = this.G4;
                    int i11 = this.r6;
                    c = 0;
                    this.r6 = i11 + 1;
                    messagesController.k3(j2, j3, false, 50, i6, 0, z2, i7, i8, 0, i9, j4, i10, i11, this.B4);
                } else {
                    c = 0;
                    j = 0;
                    pq7 messagesController2 = getMessagesController();
                    long j5 = this.p6;
                    long j6 = this.h7;
                    boolean z3 = !zArr2[0];
                    int i12 = iArr2[0];
                    int i13 = this.classGuid;
                    int i14 = this.k4;
                    long j7 = this.w4;
                    int i15 = this.G4;
                    int i16 = this.r6;
                    this.r6 = i16 + 1;
                    messagesController2.k3(j5, j6, false, 50, 0, 0, z3, i12, i13, 0, i14, j7, i15, i16, this.B4);
                }
            } else {
                c = 0;
                j = 0;
                if (this.h7 != 0 && !zArr[1]) {
                    this.c7 = true;
                    arrayList.add(Integer.valueOf(this.r6));
                    pq7 messagesController3 = getMessagesController();
                    long j8 = this.h7;
                    int i17 = iArr[1];
                    boolean z4 = !zArr2[1];
                    int i18 = iArr2[1];
                    int i19 = this.classGuid;
                    int i20 = this.k4;
                    long j9 = this.w4;
                    int i21 = this.G4;
                    int i22 = this.r6;
                    this.r6 = i22 + 1;
                    messagesController3.k3(j8, 0L, false, 50, i17, 0, z4, i18, i19, 0, i20, j9, i21, i22, this.B4);
                }
            }
        } else {
            c = 0;
            j = 0;
        }
        if (i3 > 0 && !this.g8 && i2 <= 10) {
            int i23 = (this.h7 > j ? 1 : (this.h7 == j ? 0 : -1));
            int[] iArr3 = this.W6;
            int[] iArr4 = this.V6;
            boolean[] zArr3 = this.a7;
            if (i23 != 0 && !zArr3[1]) {
                arrayList.add(Integer.valueOf(this.r6));
                pq7 messagesController4 = getMessagesController();
                long j10 = this.h7;
                int i24 = iArr4[1];
                int i25 = iArr3[1];
                int i26 = this.classGuid;
                int i27 = this.k4;
                long j11 = this.w4;
                int i28 = this.G4;
                int i29 = this.r6;
                this.r6 = i29 + 1;
                messagesController4.k3(j10, 0L, false, 50, i24, 0, true, i25, i26, 1, i27, j11, i28, i29, this.B4);
                this.g8 = true;
            } else if (!zArr3[c]) {
                arrayList.add(Integer.valueOf(this.r6));
                pq7 messagesController5 = getMessagesController();
                long j12 = this.p6;
                long j13 = this.h7;
                int i30 = iArr4[c];
                int i31 = iArr3[c];
                int i32 = this.classGuid;
                int i33 = this.k4;
                long j14 = this.w4;
                int i34 = this.G4;
                int i35 = this.r6;
                this.r6 = i35 + 1;
                messagesController5.k3(j12, j13, false, 50, i30, 0, true, i31, i32, 1, i33, j14, i34, i35, this.B4);
                this.g8 = true;
            }
        }
    }

    public final void w9(long j, boolean z) {
        if (!this.Z4.isEmpty()) {
            SharedPreferences.Editor edit = pq7.v1(this.currentAccount).c4.edit();
            edit.putInt("pin_" + this.p6, ((Integer) this.Z4.get(0)).intValue()).commit();
            this.Z4.clear();
            this.b5.clear();
            this.d5 = 0;
            this.h5 = 0;
            this.i5 = 0;
            ud(0, true);
        }
        if (hh2.p0(this.e) && hh2.A(this.currentAccount, this.e, 24)) {
            if (j != 0) {
                et7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new jr7(messagesStorage, -this.e.id, j, (byte) 2));
                getMessagesController().g0(j, 0, getMessagesController().m1(-this.e.id));
                getMessagesController().m4.t(this.e.id, j);
            }
        } else {
            getMessagesController().V(1, this.p6, z);
            et7 messagesStorage2 = getMessagesStorage();
            long j2 = this.p6;
            messagesStorage2.getClass();
            messagesStorage2.J(new hs7(messagesStorage2, j2, (byte) 0));
            qjc qjcVar = getMessagesController().m4;
            qjcVar.getClass();
            cn.g3(new wt2((Object) qjcVar, -this.p6, true, (byte) 6));
        }
        this.i6.put(j, 0);
        imc imcVar = this.k2;
        if (imcVar != null) {
            imcVar.setAllTopicsHidden(false);
        }
        if (j == this.w4) {
            Q5(false, null);
            this.H0.J(false);
        }
    }

    public final void wa(long j, final fi7 fi7Var, int i, final long j2, final int i2, final int i3, final fi7 fi7Var2) {
        int i4 = i;
        final TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(j));
        final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage = new TLMethod_messages_getDiscussionMessage();
        tLMethod_messages_getDiscussionMessage.peer = pq7.o1(N0);
        tLMethod_messages_getDiscussionMessage.msg_id = i4;
        if (g41.a) {
            tk4.b("getDiscussionMessage chat = " + N0.id + " msg_id = " + i4);
        }
        this.xd = 0;
        this.yd = false;
        this.Ad = null;
        this.Bd = null;
        vt1 vt1Var = this.E0;
        if (vt1Var != null) {
            vt1Var.n1();
        }
        if (this.wd != -1) {
            getConnectionsManager().cancelRequest(this.wd, false);
        }
        if (this.vd != -1) {
            getConnectionsManager().cancelRequest(this.vd, false);
        }
        if (fi7Var2 != null) {
            i4 = fi7Var2.i1();
        }
        this.xd = i4;
        this.yd = false;
        this.zd = System.currentTimeMillis();
        vt1 vt1Var2 = this.E0;
        if (vt1Var2 != null) {
            vt1Var2.n1();
        }
        final int i5 = this.td + 1;
        this.td = i5;
        this.vd = getConnectionsManager().sendRequest(tLMethod_messages_getDiscussionMessage, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final yx1 yx1Var = yx1.this;
                final int i6 = i5;
                final int i7 = i2;
                final long j3 = j2;
                final int i8 = i3;
                final fi7 fi7Var3 = fi7Var2;
                final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage2 = tLMethod_messages_getDiscussionMessage;
                final TLRPC.Chat chat = N0;
                final fi7 fi7Var4 = fi7Var;
                cn.g3(new dl1(yx1Var, new Runnable(i6, i7, j3, tLObject, i8, fi7Var3, tLMethod_messages_getDiscussionMessage2, chat, fi7Var4) {
                    public final int b;
                    public final int c;
                    public final TLObject d;
                    public final int e;
                    public final fi7 f;
                    public final TLMethod_messages_getDiscussionMessage h;
                    public final TLRPC.Chat n;
                    public final fi7 r;

                    {
                        this.d = tLObject;
                        this.e = i8;
                        this.f = fi7Var3;
                        this.h = tLMethod_messages_getDiscussionMessage2;
                        this.n = chat;
                        this.r = fi7Var4;
                    }

                    @Override
                    public final void run() {
                        int i9;
                        final yx1 yx1Var2 = yx1.this;
                        if (this.b != yx1Var2.td) {
                            return;
                        }
                        yx1Var2.vd = -1;
                        TLObject tLObject2 = this.d;
                        if (tLObject2 instanceof TLRPC.TL_messages_discussionMessage) {
                            yx1Var2.Ad = (TLRPC.TL_messages_discussionMessage) tLObject2;
                            yx1Var2.getMessagesController().o4(yx1Var2.Ad.users, false);
                            yx1Var2.getMessagesController().h4(yx1Var2.Ad.chats, false);
                        }
                        ArrayList arrayList = new ArrayList();
                        TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage = yx1Var2.Ad;
                        if (tL_messages_discussionMessage != null && tL_messages_discussionMessage.messages != null) {
                            for (int i10 = 0; i10 < yx1Var2.Ad.messages.size(); i10++) {
                                TLRPC.Message message = yx1Var2.Ad.messages.get(i10);
                                if (!(message instanceof TLRPC.TL_messageEmpty)) {
                                    arrayList.add(message);
                                }
                            }
                        }
                        int size = arrayList.size();
                        final int i11 = this.c;
                        final int i12 = this.e;
                        final fi7 fi7Var5 = this.f;
                        final TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage3 = this.h;
                        final TLRPC.Chat chat2 = this.n;
                        final fi7 fi7Var6 = this.r;
                        if (size > 0) {
                            TLRPC.Message message2 = (TLRPC.Message) arrayList.get(0);
                            TLMethod_messages_getReplies tLMethod_messages_getReplies = new TLMethod_messages_getReplies();
                            tLMethod_messages_getReplies.peer = yx1Var2.getMessagesController().p1(message2.peer_id);
                            tLMethod_messages_getReplies.msg_id = message2.id;
                            tLMethod_messages_getReplies.offset_date = 0;
                            tLMethod_messages_getReplies.limit = 30;
                            if (i12 > 0) {
                                tLMethod_messages_getReplies.offset_id = i12;
                                tLMethod_messages_getReplies.add_offset = -15;
                            } else {
                                if (i11 == 0) {
                                    i9 = 1;
                                } else {
                                    i9 = i11;
                                }
                                tLMethod_messages_getReplies.offset_id = i9;
                                tLMethod_messages_getReplies.add_offset = -20;
                            }
                            final int i13 = yx1Var2.ud + 1;
                            yx1Var2.ud = i13;
                            yx1Var2.wd = yx1Var2.getConnectionsManager().sendRequest(tLMethod_messages_getReplies, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject3, TLRPC.TL_error tL_error2) {
                                    cn.g3(new tr1(yx1.this, i13, tLObject3, tL_error2, i11, fi7Var5, tLMethod_messages_getDiscussionMessage3, chat2, i12, fi7Var6, (byte) 0));
                                }
                            });
                            return;
                        }
                        yx1Var2.Wa(yx1Var2.Ad, yx1Var2.Bd, i11, fi7Var5, tLMethod_messages_getDiscussionMessage3, chat2, i12, fi7Var6);
                    }
                }, (byte) 15));
            }
        });
        getConnectionsManager().bindRequestToGuid(this.vd, this.classGuid);
    }

    public final boolean wb() {
        lu1 lu1Var = this.e0;
        if (lu1Var != null && lu1Var.c1() && !this.e0.g1 && !MediaController.x().J()) {
            this.s5 = true;
            lu1 lu1Var2 = this.e0;
            this.t5 = lu1Var2.S;
            this.u5 = lu1Var2.getRecordTimerStartTime();
            return true;
        }
        return false;
    }

    public final void wc(fi7 fi7Var, CharSequence charSequence, int i) {
        int length;
        if (charSequence == null) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        int max = Math.max(4000, Math.min((length / 50) * 1600, 10000));
        w51 G = d61.b0(this).G(2131623982, 9999, charSequence);
        G.j = max;
        G.w = new lo1(this, i);
        G.k(true);
        this.Z3 = fi7Var;
        this.a4 = i;
    }

    public final void wd(boolean z) {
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

    public final boolean x5() {
        CharSequence slowModeTimer = this.e0.getSlowModeTimer();
        if (slowModeTimer == null) {
            return true;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xo6.M0(2131744834, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(xo6.a0("SlowModeHint", null, 2131744835, slowModeTimer));
        y50.v(null, 2131747393, alertDialog$Builder, null);
        return false;
    }

    public final void x6(int r33, final java.lang.Object... r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.x6(int, java.lang.Object[]):void");
    }

    public final int x7(int i) {
        SparseIntArray sparseIntArray = this.m5;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 == -1) {
            int i3 = Zd;
            Zd = i3 + 1;
            sparseIntArray.put(i, i3);
            return i3;
        }
        return i2;
    }

    public final void x8(jl jlVar, Runnable runnable) {
        if (!this.isFinished) {
            if (jl.n(ygb.u(this.currentAccount, jlVar.a).m()).b < jlVar.b) {
                kl klVar = jlVar.a;
                if (klVar == kl.a) {
                    new sib(getParentActivity(), getResourceProvider(), jlVar.a(), 13, px4.h(this.currentAccount, a()), null, a()).show();
                    return;
                } else if (klVar == kl.b) {
                    new c2c(getParentActivity(), getResourceProvider(), jlVar, null).show();
                    return;
                } else {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void x9(TLRPC.TL_inlineBotWebView tL_inlineBotWebView) {
        long j;
        TLRPC.User user = this.b2.getAdapter().A0;
        int i = this.currentAccount;
        TLRPC.User user2 = this.f;
        if (user2 != null) {
            j = user2.id;
        } else {
            j = this.e.id;
        }
        ind b = ind.b(i, j, user.id, tL_inlineBotWebView.text, tL_inlineBotWebView.url, 1, 0, q7(), null, false, null, null, 1, false, false);
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null && launchActivity.P() != null && LaunchActivity.O1.P().l(b) != null) {
            return;
        }
        String H1 = pq7.v1(this.currentAccount).H1(user.restriction_reason);
        if (!TextUtils.isEmpty(H1)) {
            pq7.v1(this.currentAccount);
            pq7.k5(H1, this);
            return;
        }
        sz0 sz0Var = new sz0(getParentActivity(), getResourceProvider());
        sz0Var.B(false);
        sz0Var.F0 = true;
        sz0Var.p0 = getParentActivity();
        sz0Var.x(this, b);
        sz0Var.show();
    }

    public final void xa(boolean z) {
        CharSequence M0;
        if (!e8() && !F7()) {
            int i = 0;
            boolean z2 = false;
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = 0;
                while (true) {
                    SparseArray[] sparseArrayArr = this.s6;
                    if (i3 >= sparseArrayArr[i2].size()) {
                        break;
                    }
                    fi7 fi7Var = (fi7) sparseArrayArr[i2].valueAt(i3);
                    if (fi7Var.O4()) {
                        i = 3;
                    } else if (fi7Var.e4()) {
                        if (fi7Var.k4()) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        if (i == 2) {
                            break;
                        }
                    } else if (fi7Var.L3()) {
                        z2 = true;
                    }
                    i3++;
                }
                if (i == 2) {
                    break;
                }
            }
            ji2 ji2Var = this.Ga;
            if (ji2Var != null && ji2Var.d()) {
                this.Ga.setHiddenByScroll(true);
            }
            Bundle k = rl4.k(3, "onlySelect", "dialogsType", true);
            k.putInt("messagesCount", this.y6);
            k.putInt("hasPoll", i);
            k.putBoolean("hasInvoice", z2);
            k.putBoolean("canSelectTopics", true);
            gq3 gq3Var = new gq3(k);
            gq3Var.H2 = this;
            presentFragment(gq3Var);
            return;
        }
        if (e8()) {
            if (a() > 0) {
                M0 = xo6.M0(2131750452, null);
            } else if (hh2.T(this.e) && !this.e.megagroup) {
                M0 = xo6.M0(2131750454, null);
            } else {
                M0 = xo6.M0(2131750453, null);
            }
        } else {
            M0 = xo6.M0(2131750455, null);
        }
        if (z) {
            ws5 ws5Var = this.D2;
            if (ws5Var == null) {
                int indexOfChild = this.q1.indexOfChild(this.Y);
                if (indexOfChild != -1) {
                    ws5Var = D4(310.0f, 1, indexOfChild + 1, false);
                    this.D2 = ws5Var;
                } else {
                    return;
                }
            }
            ws5Var.v(M0);
            this.D2.A(this.actionBar.getActionMode().i(11), true);
            return;
        }
        ws5 ws5Var2 = this.E2;
        if (ws5Var2 == null) {
            int indexOfChild2 = this.q1.indexOfChild(this.Y);
            if (indexOfChild2 == -1) {
                return;
            }
            ws5Var2 = D4(310.0f, 3, indexOfChild2 + 1, false);
            this.E2 = ws5Var2;
        }
        ws5Var2.v(M0);
        this.E2.A(this.i1.getForwardButton(), true);
    }

    public final int xb(defpackage.fi7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.xb(fi7):int");
    }

    public final void xc(boolean z) {
        boolean z2;
        b32 b32Var = this.C1;
        if (b32Var != null) {
            if (z && !hh2.p0(this.e)) {
                z2 = true;
            } else {
                z2 = false;
            }
            b32Var.e(2, z2, true);
            if (!z) {
                this.Z7 = 0;
            }
        }
    }

    public final void xd(boolean z) {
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

    public final void y5(Runnable runnable, jl jlVar, boolean z) {
        if (jlVar != null && z) {
            ky0 ky0Var = new ky0(this, jlVar, runnable, (byte) 26);
            ygb u = ygb.u(this.currentAccount, jlVar.a);
            if (!u.e) {
                u.n(ky0Var, true, true);
                return;
            } else {
                ky0Var.run();
                return;
            }
        }
        runnable.run();
    }

    public final void y6(int r22, java.lang.Object... r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.y6(int, java.lang.Object[]):void");
    }

    public final float y7(float f) {
        yx1 yx1Var = this.La;
        if (yx1Var != null) {
            this = yx1Var;
        }
        c32 c32Var = this.f1;
        if (c32Var == null) {
            return 0.0f;
        }
        return c32Var.c(f);
    }

    public final void y8(TLRPC.Document document) {
        this.P4.put(document, 0);
        eqa.B(this.currentAccount).t0(document, null, this.p6, null, null, null, this.H5, null, true, 0, 0, false, null, e7(), 0L, q7(), this.C5);
    }

    public final void y9(final ArrayList arrayList, TLRPC.TL_messages_discussionMessage tL_messages_discussionMessage, final TLRPC.messages_Messages messages_messages, TLRPC.Chat chat, TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage, final int i, fi7 fi7Var, int i2, int i3, fi7 fi7Var2) {
        boolean z;
        int i4;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.MessageReplies messageReplies;
        TLRPC.MessageReplies messageReplies2;
        final int i5 = 0;
        if (!arrayList.isEmpty() && tL_messages_discussionMessage != null) {
            this.yd = true;
            this.E0.n1();
            Bundle bundle = new Bundle();
            final long E0 = fi7.E0(((fi7) arrayList.get(0)).k);
            bundle.putLong("chat_id", -E0);
            bundle.putInt("message_id", Math.max(1, tL_messages_discussionMessage.read_inbox_max_id));
            bundle.putInt("unread_count", tL_messages_discussionMessage.unread_count);
            if (messages_messages != null) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("historyPreloaded", z);
            yx1 yx1Var = new yx1(bundle);
            yx1Var.Yb(arrayList, chat, tLMethod_messages_getDiscussionMessage.msg_id, tL_messages_discussionMessage.read_inbox_max_id, tL_messages_discussionMessage.read_outbox_max_id, null);
            if (i != 0) {
                yx1Var.j8 = i;
            }
            if (fi7Var != null && (messageReplies = fi7Var.k.replies) != null && (messageReplies2 = yx1Var.q4.k.replies) != null) {
                messageReplies.replies = messageReplies2.replies;
            }
            if (fi7Var != null && (tL_messageReactions = fi7Var.k.reactions) != null) {
                yx1Var.q4.k.reactions = tL_messageReactions;
            }
            u27 u27Var = new u27(this, new boolean[]{false}, i2, yx1Var, (byte) 12);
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
                final int classGuid = yx1Var.getClassGuid();
                j38.f(this.currentAccount).a(new bt1(this, classGuid, u27Var, yx1Var), j38.C);
                final int i7 = i4;
                Utilities.d.b(new Runnable() {
                    @Override
                    public final void run() {
                        int i8;
                        int i9;
                        yx1 yx1Var2 = yx1.this;
                        pq7 messagesController = yx1Var2.getMessagesController();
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
                        messagesController.Z3(messages_messages2, size2, E0, 0L, 30, i8, 0, false, classGuid, i5, 0, 0, 0, i11, true, 0, ((fi7) y50.g(1, arrayList)).i1(), 1, false, 0, true, yx1Var2.B4, null);
                    }
                });
                return;
            }
            u27Var.run();
            return;
        }
        this.xd = 0;
        this.yd = false;
        this.E0.n1();
        if (fi7Var2 != null) {
            Ca(fi7Var2);
        } else if (getParentActivity() != null) {
            d61.b0(this).t(xo6.M0(2131752259, null), this.Ma).j();
        }
    }

    public final void ya(int i) {
        boolean z;
        TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers;
        fi7 fi7Var;
        ji7 ji7Var = this.B5;
        if (ji7Var != null && this.nb == null) {
            TLRPC.Peer peer = null;
            if (ji7Var.c != null) {
                int i2 = this.currentAccount;
                TLRPC.WebPage webPage = this.c6;
                CharSequence fieldText = this.e0.getFieldText();
                fi7 fi7Var2 = this.J5;
                if (fi7Var2 == this.q4) {
                    fi7Var = null;
                } else {
                    fi7Var = fi7Var2;
                }
                ji7Var.e(i2, webPage, fieldText, fi7Var, this.H5, this.L5);
            }
            if (!this.B5.c()) {
                this.hc = this.e0.r3;
                Context context = this.q1.getContext();
                ko0 ko0Var = this.Y8;
                ji7 ji7Var2 = this.B5;
                TLRPC.User user = this.f;
                TLRPC.Chat chat = this.e;
                int i3 = this.currentAccount;
                wx1 wx1Var = this.Ma;
                nx1 nx1Var = this.H5;
                if (nx1Var != null && nx1Var.f) {
                    z = true;
                } else {
                    z = false;
                }
                hv1 hv1Var = new hv1(this, context, this, ko0Var, ji7Var2, user, chat, i3, wx1Var, i, z);
                this.nb = hv1Var;
                this.B5.x = hv1Var;
                TLRPC.ChatFull chatFull = this.x8;
                if (chatFull != null) {
                    peer = chatFull.default_send_as;
                }
                if (peer == null && (tL_channels_sendAsPeers = this.Pa) != null && !tL_channels_sendAsPeers.peers.isEmpty()) {
                    peer = this.Pa.peers.get(0).peer;
                }
                this.nb.setSendAsPeer(peer);
                v5();
                this.q1.addView(this.nb);
                if (this.hc) {
                    lu1 lu1Var = this.e0;
                    lu1Var.X0 = true;
                    q12 q12Var = lu1Var.Y0;
                    if (q12Var != null) {
                        q12Var.s(true);
                    }
                    this.e0.n2();
                    this.W3 = true;
                }
                cn.k3(getParentActivity(), this.classGuid);
                this.fragmentView.requestLayout();
            }
        }
    }

    public final void yb() {
        zb(false, null);
    }

    public final void yc(boolean z) {
        int i;
        if (this.d4 != null) {
            fp0 fp0Var = this.Od;
            if (fp0Var.f != z) {
                fp0Var.a(z, true);
                if (!z && this.k4 == 7) {
                    di6 di6Var = (di6) this.e4.getLayoutManager();
                    Object E = this.f4.E((di6Var.M0() + di6Var.K0()) / 2);
                    Object E2 = this.f4.E(di6Var.K0());
                    Object E3 = this.f4.E(di6Var.M0());
                    if (E != null && E2 != null && E3 != null) {
                        ArrayList G = this.H0.G();
                        int K0 = this.G0.K0();
                        int M0 = this.G0.M0();
                        int i2 = ((fi7) E).k.id;
                        int i3 = ((fi7) E2).k.id;
                        int i4 = ((fi7) E3).k.id;
                        int i5 = -1;
                        boolean z2 = false;
                        boolean z3 = false;
                        for (int i6 = 0; i6 < G.size(); i6++) {
                            if (((fi7) G.get(i6)).k.id == i3) {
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
                            if (((fi7) G.get(i6)).k.id == i4) {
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
                            if (((fi7) G.get(i6)).k.id == i2) {
                                i5 = i6;
                            }
                        }
                        if (!z2 && !z3 && i5 != -1) {
                            this.G0.g1(this.H0.N + i5, (this.E0.getHeight() - c7((fi7) G.get(i5), true)) / 2);
                        }
                    }
                }
                kp kpVar = this.o3;
                if (kpVar != null) {
                    if (fp0Var.f) {
                        i = 2131745377;
                    } else {
                        i = 2131745376;
                    }
                    kpVar.c(xo6.M0(i, null), !xo6.a0, true);
                }
                ws5 ws5Var = this.Q1;
                if (ws5Var != null && ws5Var.c0) {
                    ws5Var.f(true);
                }
                vv1 vv1Var = this.U1;
                if (vv1Var != null && vv1Var.c0) {
                    vv1Var.f(true);
                }
                lu1 lu1Var = this.e0;
                if (lu1Var != null) {
                    lu1Var.P0();
                }
                Cd();
            }
        }
    }

    public final void yd(boolean z) {
        String M0;
        if (this.k4 != 3 && !uwc.w(this.f)) {
            qt1 qt1Var = this.t1;
            if (qt1Var != null && this.w4 != 0) {
                if (this.B4) {
                    Pd();
                } else {
                    boolean z2 = this.z4;
                    fi7 fi7Var = this.q4;
                    if (z2) {
                        if (fi7Var != null && fi7Var.G2()) {
                            this.t1.setTitle(xo6.G(this.q4.Q1(), "Comments", new Object[0]));
                        } else {
                            this.t1.setTitle(xo6.M0(2131751919, null));
                        }
                    } else if (fi7Var != null) {
                        qt1Var.setTitle(xo6.G(fi7Var.Q1(), "Replies", new Object[0]));
                    }
                }
            }
            if (this.u4 != null) {
                if (this.q4.Q1() == 0) {
                    if (this.z4) {
                        M0 = xo6.M0(2131747792, null);
                    } else {
                        M0 = xo6.M0(2131747734, null);
                    }
                } else {
                    M0 = xo6.M0(2131751298, null);
                }
                fi7 fi7Var2 = this.u4;
                fi7Var2.k.message = M0;
                fi7Var2.v = M0;
                if (z) {
                    this.H0.M(fi7Var2, true, false);
                }
            }
        }
    }

    public final void z5() {
        if (this.S3 != null) {
            return;
        }
        iv1 iv1Var = new iv1(this, getParentActivity(), this, this.Ma);
        this.S3 = iv1Var;
        this.q1.addView(iv1Var, 17, mgf.d(-1, -2.0f, 51, 8.0f, 8.0f, 8.0f, 0.0f));
    }

    public final void z6(int r31, java.lang.Object... r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.z6(int, java.lang.Object[]):void");
    }

    public final float z7(emc emcVar) {
        float f;
        imc imcVar = this.k2;
        if (imcVar != null) {
            float M = cn.M(7.0f);
            float h = imcVar.h(emcVar);
            if (emcVar == emc.b) {
                f = 64.0f;
            } else {
                f = 36.0f;
            }
            return (cn.M(f) + M) * h;
        }
        return 0.0f;
    }

    public final void z8(TLRPC.Document document) {
        this.P4.put(document, 0);
        eqa.B(this.currentAccount).t0(document, null, this.p6, null, null, null, this.H5, null, true, 0, 0, false, null, e7(), 0L, q7(), this.C5);
    }

    public final void z9(long j, long j2) {
        vs0.b(this.currentAccount).i(j, j2, false);
        this.Wc = null;
    }

    public final void za(String str, boolean z) {
        boolean z2;
        ju1 ju1Var;
        t7 t7Var;
        int i;
        if (!str.isEmpty()) {
            if (str.startsWith("#") || str.startsWith("$")) {
                j6();
                ws5 ws5Var = this.O1;
                if (ws5Var != null && ws5Var.c0) {
                    ws5Var.f(true);
                    z2 = true;
                } else {
                    z2 = false;
                }
                ws5 ws5Var2 = this.P1;
                if (ws5Var2 != null && ws5Var2.c0) {
                    ws5Var2.f(true);
                    z2 = true;
                }
                if (z2) {
                    cn.h3(new jo1(this, str, (byte) 3), 200L);
                    return;
                }
                this.N3 = str;
                this.M3 = str;
                boolean contains = str.contains("@");
                j5(true);
                if (!this.actionBar.r0) {
                    this.Pd.a(true, true);
                    t7 t7Var2 = this.n0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                    r6 r6Var = this.k0;
                    if (r6Var != null) {
                        r6Var.e(8);
                    }
                    rv2 rv2Var = this.j0;
                    if (rv2Var != null) {
                        rv2Var.b(false);
                    }
                    if ((this.w4 == 0 || (i = this.k4) == 3 || i == 8) && (t7Var = this.o0) != null) {
                        t7Var.setVisibility(0);
                    }
                    t7 t7Var3 = this.t0;
                    if (t7Var3 != null && this.sa) {
                        t7Var3.setVisibility(8);
                    }
                    r6 r6Var2 = this.u0;
                    if (r6Var2 != null && this.ta) {
                        r6Var2.e(8);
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
                    Bd(0, 0, -1);
                    bd(false);
                }
                wu1 wu1Var = this.H1;
                if (wu1Var != null && wu1Var.I > 0.5f) {
                    wu1Var.g(false);
                }
                ImageView imageView = this.m3;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (!contains && !z && (!hh2.V(this.e) || !hh2.t0(this.e) || this.N3 == null)) {
                    this.K1 = (byte) 0;
                } else {
                    this.K1 = (byte) 2;
                }
                this.o5 = false;
                int i2 = this.h4;
                int i3 = this.currentAccount;
                if (i2 == 3) {
                    or5.a(i3).b(3).a();
                } else {
                    or5 a = or5.a(i3);
                    a.b.a();
                    a.c.a();
                }
                gu1 gu1Var = this.J1;
                if (gu1Var != null) {
                    gu1Var.h.clear();
                }
                t7 t7Var6 = this.o0;
                if (t7Var6 != null) {
                    this.sd = true;
                    t7Var6.G(false);
                    this.sd = false;
                }
                t7 t7Var7 = this.o0;
                if (t7Var7 != null) {
                    t7Var7.setSearchFieldCaption(null);
                    this.o0.P(str, false);
                    this.o0.setSearchFieldHint(xo6.M0(2131745322, null));
                }
                getMediaDataController().b2(this.M3, this.p6, this.h7, this.classGuid, 0, this.w4, false, this.H3, this.I3, false, this.J3);
                ud(0, true);
                this.w2.e(true, true);
                yc(true);
                ju1 ju1Var2 = this.I1;
                if (ju1Var2 != null) {
                    ju1Var2.b(!contains);
                    Dd();
                }
                if ((contains || z) && this.N3 != null && (ju1Var = this.I1) != null) {
                    int currentPosition = ju1Var.a.getCurrentPosition();
                    byte b = this.K1;
                    if (currentPosition != b) {
                        this.I1.a.f(b, b);
                    }
                }
                or5.a(this.currentAccount).c(this.N3);
                this.M1.f.O(true);
                View currentView = this.J1.getCurrentView();
                if (currentView instanceof hy1) {
                    ((hy1) currentView).a.Fd(this.N3);
                }
            }
        }
    }

    public final void zb(boolean z, hq1 hq1Var) {
        ArrayList arrayList;
        int i;
        if (this.E0.Z1) {
            return;
        }
        fb();
        this.f5 = 0;
        this.zc = 0;
        this.g5 = false;
        this.w9.e(0);
        if (this.a7[0] && this.f8 == 0 && this.Q7 == 0) {
            this.C1.d(false);
            if (this.G0.H0() == 0) {
                this.L9 = false;
                rd();
                kb();
                Ud(false);
                return;
            }
            this.H0.O();
            jx1 jx1Var = this.ub;
            jx1Var.a = null;
            int i2 = 0;
            while (true) {
                arrayList = this.Q6;
                if (i2 >= arrayList.size() || !((fi7) arrayList.get(i2)).C4()) {
                    break;
                }
                i2++;
                z = false;
            }
            if (z && arrayList != null && !arrayList.isEmpty() && arrayList.get(i2) != null) {
                long g1 = ((fi7) arrayList.get(i2)).g1();
                while (g1 != 0 && (i = i2 + 1) < arrayList.size() && g1 == ((fi7) arrayList.get(i)).g1()) {
                    i2 = i;
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                i2 = Math.min(i2, arrayList.size() - 1);
            }
            ru1 ru1Var = this.w9;
            jx1Var.b = i2;
            jx1Var.d = 0;
            boolean z2 = !z;
            jx1Var.c = z2;
            ru1Var.d(i2, 0, z2, true);
            this.L9 = false;
            rd();
            return;
        }
        ef efVar = this.yc;
        if (efVar != null) {
            efVar.dismiss();
        }
        td(false);
        if (hq1Var != null) {
            hq1Var.run();
        } else {
            ob();
            ef efVar2 = new ef(3, this.Ma, getParentActivity());
            this.yc = efVar2;
            efVar2.setOnCancelListener(this.Ua);
            this.yc.r(1000L);
        }
        this.y9 = this.r6;
        this.A9 = false;
        this.z9 = 0;
        this.B9 = false;
        ArrayList arrayList2 = this.D6;
        arrayList2.clear();
        arrayList2.add(Integer.valueOf(this.r6));
        cn.h3(new hq1(this, (byte) 2), 0L);
    }

    public final void zc(TLRPC.TL_game tL_game, fi7 fi7Var, String str, boolean z, long j) {
        String str2;
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j));
        String str3 = "";
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.Ma, getParentActivity());
            String M0 = xo6.M0(2131689472, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (a2 != null) {
                str3 = j03.m(0, a2.first_name, a2.last_name);
            }
            efVar.X = xo6.a0(null, null, 2131752961, str3);
            alertDialog$Builder.j(xo6.M0(2131747393, null), new rr1(this, tL_game, fi7Var, str, j));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            showDialog(efVar);
            return;
        }
        String p = uwc.p(a2);
        if (!cn.S1()) {
            String str4 = Build.MANUFACTURER;
            String str5 = Build.MODEL;
            if (!"samsung".equals(str4) || !"GT-I9500".equals(str5)) {
                if (this.parentLayout.getFragmentStack().get(this.parentLayout.getFragmentStack().size() - 1) == this) {
                    if (a2 == null || TextUtils.isEmpty(p)) {
                        str2 = "";
                    } else {
                        str2 = p;
                    }
                    presentFragment(new lnd(str, str2, tL_game.title, tL_game.short_name, fi7Var));
                    return;
                }
                return;
            }
        }
        Activity parentActivity = getParentActivity();
        String str6 = tL_game.short_name;
        if (a2 != null && p != null) {
            str3 = p;
        }
        lnd.h0(str, fi7Var, parentActivity, str6, str3);
    }

    public final void zd(int i, fi7 fi7Var) {
        fi7 fi7Var2;
        SparseArray sparseArray = this.M6;
        ArrayList arrayList = (ArrayList) sparseArray.get(i);
        if (arrayList == null) {
            return;
        }
        if (fi7Var == null) {
            fi7Var2 = new fi7(this.currentAccount, new TLRPC.TL_messageEmpty(), false, false);
        } else {
            fi7Var2 = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fi7 fi7Var3 = (fi7) this.K6[0].get(((Integer) arrayList.get(i2)).intValue());
            if (fi7Var3 != null) {
                if (fi7Var == null) {
                    fi7Var3.C = fi7Var2;
                } else {
                    fi7Var3.C = fi7Var;
                }
                gw1 gw1Var = this.H0;
                if (gw1Var != null) {
                    gw1Var.M(fi7Var3, true, false);
                }
            }
        }
        if (fi7Var == null) {
            sparseArray.remove(i);
        }
    }

    @Override
    public final void Y() {
    }

    public void ra(boolean z) {
    }
}
